// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class tdb extends FrameLayout implements qrb {
    public boolean E;
    private Path F;
    public Paint G;
    public final trb a;
    public final rb0 b;
    public final de0 c;
    public final xpa d;
    public final xpa e;
    public final yg2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public tdb(Context context, trb trbVar) {
        super(context);
        rb0 rb0Var = new rb0((trb) null);
        this.b = rb0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = trbVar;
        rb0Var.r = hl.M(40.0f);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(20.0f));
        addView(de0Var);
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        int i = xrb.j5;
        vsb.W(xpaVar, i, trbVar);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        lq7.i(xpaVar);
        addView(xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.e = xpaVar2;
        xpaVar2.setTextSize(14);
        vsb.W(xpaVar2, i, trbVar);
        xpaVar2.setGravity(xd6.a0 ? 5 : 3);
        lq7.i(xpaVar2);
        addView(xpaVar2);
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.f = yg2Var;
        int i2 = xrb.B5;
        int i3 = xrb.j7;
        yg2Var.b(i2, i3, xrb.C5);
        yg2Var.setDrawUnchecked(true);
        yg2Var.setDrawBackgroundAsArc(10);
        addView(yg2Var);
        yg2Var.a(false, false);
        yg2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(hl.M(20.0f));
        vsb.O(radioButton, i3, xrb.E5, trbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        xpa xpaVar = this.e;
        xpa xpaVar2 = this.d;
        if (charSequence == null) {
            xpaVar2.setTranslationY(0.0f);
            xpaVar.setVisibility(8);
        } else {
            xpaVar2.setTranslationY(hl.M(-9.0f));
            xpaVar.setTranslationY(hl.M(12.0f));
            xpaVar.l(charSequence, false);
            xpaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        rb0 rb0Var = this.b;
        rb0Var.p(chat);
        int M = hl.M(gd2.c0(chat) ? 12.0f : 20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(chat, rb0Var);
        String str = chat.title;
        xpa xpaVar = this.d;
        xpaVar.l(b00.f(xpaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = gd2.V(chat);
            if (i >= 1) {
                H = xd6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = xd6.M0(V ? 2131751347 : 2131754872, null);
            }
        } else {
            H = (!gd2.T(chat) || chat.megagroup) ? i >= 1 ? xd6.H(',', "Members", i - 1) : chat.has_geo ? xd6.M0(2131748388, null) : !gd2.t0(chat) ? xd6.M0(2131748387, null).toLowerCase() : xd6.M0(2131748384, null).toLowerCase() : i >= 1 ? xd6.H(',', "Subscribers", i - 1) : !gd2.t0(chat) ? xd6.M0(2131752291, null).toLowerCase() : xd6.M0(2131752280, null).toLowerCase();
        }
        setSubtitle(H);
        vsb.W(this.e, zArr[0] ? xrb.n5 : xrb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        yg2 yg2Var = this.f;
        if (!z) {
            yg2Var.animate().cancel();
            yg2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(yg2Var.getAlpha() - f) > 0.1d) {
            yg2Var.animate().cancel();
            yg2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        yg2 yg2Var = this.f;
        if (yg2Var.getVisibility() == 0) {
            yg2Var.a(z, z2);
        }
        RadioButton radioButton = this.h;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, z2);
        }
    }

    public final void d(boolean z, boolean z2) {
        this.r = z;
        if (z2 != this.s) {
            this.s = z2;
            f();
        }
        if (!this.s) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
        }
        setWillNotDraw(!this.E && (this.s || !this.r));
    }

    public final void e(int i, int i2, TLRPC.User user) {
        trb trbVar = this.a;
        xpa xpaVar = this.d;
        xpa xpaVar2 = this.e;
        rb0 rb0Var = this.b;
        if (i == 4) {
            xpaVar.l(xd6.M0(2131744174, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, xd6.a0(null, null, 2131744170, jfc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744175, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(7);
            rb0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            xpaVar.l(xd6.M0(2131744176, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, xd6.a0(null, null, 2131744170, jfc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744175, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(4);
            rb0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            xpaVar.l(xd6.M0(2131744178, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, jfc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744177, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(15);
            rb0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            xpaVar.l(xd6.M0(2131744166, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(xpaVar2, jfc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(xd6.M0(2131744165, null)));
            }
            vsb.W(xpaVar2, xrb.n5, trbVar);
            rb0Var.f(6);
            rb0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        de0 de0Var = this.c;
        de0Var.setImageDrawable(rb0Var);
        de0Var.setRoundRadius(hl.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (xd6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(rwe.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = xd6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        float f4 = 20.0f;
        if (z2) {
            f = 20.0f;
        } else {
            f = this.s ? 105 : 68;
        }
        if (z2) {
            f2 = this.s ? 105 : 68;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(rwe.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = xd6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(rwe.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(rwe.d(22, 22.0f, (xd6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        gn2 gn2Var = new gn2(2, drawable);
        drawable.setBounds(0, hl.M(1.0f), hl.M(11.0f), hl.M(12.0f));
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.E) {
            int v0 = xrb.v0(xrb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (xd6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - hl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(hl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.F;
        if (path == null || (paint = this.G) == null || this.s || !this.r || !this.w) {
            return;
        }
        canvas2.drawPath(path, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002b A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        RadioButton radioButton;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        boolean z2 = false;
        yg2 yg2Var = this.f;
        if (yg2Var != null) {
            try {
                if (yg2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? yg2Var.a.q : radioButton.f);
                        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        z = false;
        radioButton = this.h;
        if (radioButton != null) {
            z2 = true;
        }
        if (z) {
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(!z ? yg2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = xd6.a0 ? hl.M(31.0f) : getMeasuredWidth() - hl.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = xd6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - hl.M(6.0f));
        this.F.lineTo((f * hl.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + hl.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(hl.O(1.86f));
        this.G.setColor(xrb.p1(0.3f, xrb.v0(xrb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        xpa xpaVar = this.d;
        if (z) {
            xpaVar.setTypeface(hl.o());
            xpaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            xpaVar.setTypeface(hl.o());
            xpaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            xpaVar.setTypeface(null);
            xpaVar.setTranslationX((-hl.M(52.0f)) * (xd6.a0 ? -1 : 1));
            xpaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? xrb.nk : xrb.B5, xrb.j7, xrb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        rb0 rb0Var = this.b;
        rb0Var.q(user);
        int M = hl.M(20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(user, rb0Var);
        String r = jfc.r(user);
        xpa xpaVar = this.d;
        xpaVar.l(b00.f(xpaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        trb trbVar = this.a;
        xpa xpaVar2 = this.e;
        if (z) {
            setSubtitle(xd6.M0(2131742993, null));
            vsb.W(xpaVar2, xrb.r5, trbVar);
        } else {
            setSubtitle(xd6.d0(wec.t0, user, zArr, null));
            vsb.W(xpaVar2, zArr[0] ? xrb.n5 : xrb.r5, trbVar);
        }
        int i = this.s ? 0 : 8;
        yg2 yg2Var = this.f;
        yg2Var.setVisibility(i);
        yg2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(xrb.p1(0.3f, xrb.v0(xrb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
