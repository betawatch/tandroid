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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ncb extends FrameLayout implements hqb {
    public boolean E;
    private Path F;
    public Paint G;
    public final kqb a;
    public final rb0 b;
    public final de0 c;
    public final qoa d;
    public final qoa e;
    public final xg2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public ncb(Context context, kqb kqbVar) {
        super(context);
        rb0 rb0Var = new rb0((kqb) null);
        this.b = rb0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = kqbVar;
        rb0Var.r = gl.M(40.0f);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(20.0f));
        addView(de0Var);
        qoa qoaVar = new qoa(context);
        this.d = qoaVar;
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        int i = pqb.j5;
        nrb.W(qoaVar, i, kqbVar);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        ep7.i(qoaVar);
        addView(qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.e = qoaVar2;
        qoaVar2.setTextSize(14);
        nrb.W(qoaVar2, i, kqbVar);
        qoaVar2.setGravity(sc6.a0 ? 5 : 3);
        ep7.i(qoaVar2);
        addView(qoaVar2);
        xg2 xg2Var = new xg2(21, kqbVar, context);
        this.f = xg2Var;
        int i2 = pqb.B5;
        int i3 = pqb.j7;
        xg2Var.b(i2, i3, pqb.C5);
        xg2Var.setDrawUnchecked(true);
        xg2Var.setDrawBackgroundAsArc(10);
        addView(xg2Var);
        xg2Var.a(false, false);
        xg2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(gl.M(20.0f));
        nrb.O(radioButton, i3, pqb.E5, kqbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        qoa qoaVar = this.e;
        qoa qoaVar2 = this.d;
        if (charSequence == null) {
            qoaVar2.setTranslationY(0.0f);
            qoaVar.setVisibility(8);
        } else {
            qoaVar2.setTranslationY(gl.M(-9.0f));
            qoaVar.setTranslationY(gl.M(12.0f));
            qoaVar.l(charSequence, false);
            qoaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        rb0 rb0Var = this.b;
        rb0Var.p(chat);
        int M = gl.M(fd2.c0(chat) ? 12.0f : 20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(chat, rb0Var);
        String str = chat.title;
        qoa qoaVar = this.d;
        qoaVar.l(b00.f(qoaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = fd2.V(chat);
            if (i >= 1) {
                H = sc6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = sc6.M0(V ? 2131751347 : 2131754872, null);
            }
        } else {
            H = (!fd2.T(chat) || chat.megagroup) ? i >= 1 ? sc6.H(',', "Members", i - 1) : chat.has_geo ? sc6.M0(2131748388, null) : !fd2.t0(chat) ? sc6.M0(2131748387, null).toLowerCase() : sc6.M0(2131748384, null).toLowerCase() : i >= 1 ? sc6.H(',', "Subscribers", i - 1) : !fd2.t0(chat) ? sc6.M0(2131752291, null).toLowerCase() : sc6.M0(2131752280, null).toLowerCase();
        }
        setSubtitle(H);
        nrb.W(this.e, zArr[0] ? pqb.n5 : pqb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        xg2 xg2Var = this.f;
        if (!z) {
            xg2Var.animate().cancel();
            xg2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(xg2Var.getAlpha() - f) > 0.1d) {
            xg2Var.animate().cancel();
            xg2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.f;
        if (xg2Var.getVisibility() == 0) {
            xg2Var.a(z, z2);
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
        kqb kqbVar = this.a;
        qoa qoaVar = this.d;
        qoa qoaVar2 = this.e;
        rb0 rb0Var = this.b;
        if (i == 4) {
            qoaVar.l(sc6.M0(2131744174, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(qoaVar2, sc6.a0(null, null, 2131744170, cec.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(sc6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(sc6.M0(2131744175, null)));
            }
            nrb.W(qoaVar2, pqb.n5, kqbVar);
            rb0Var.f(7);
            rb0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            qoaVar.l(sc6.M0(2131744176, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(qoaVar2, sc6.a0(null, null, 2131744170, cec.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(sc6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(sc6.M0(2131744175, null)));
            }
            nrb.W(qoaVar2, pqb.n5, kqbVar);
            rb0Var.f(4);
            rb0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            qoaVar.l(sc6.M0(2131744178, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(qoaVar2, cec.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(sc6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(sc6.M0(2131744177, null)));
            }
            nrb.W(qoaVar2, pqb.n5, kqbVar);
            rb0Var.f(15);
            rb0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            qoaVar.l(sc6.M0(2131744166, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b00.f(qoaVar2, cec.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(sc6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(sc6.M0(2131744165, null)));
            }
            nrb.W(qoaVar2, pqb.n5, kqbVar);
            rb0Var.f(6);
            rb0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        de0 de0Var = this.c;
        de0Var.setImageDrawable(rb0Var);
        de0Var.setRoundRadius(gl.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (sc6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(que.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = sc6.a0;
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
        this.d.setLayoutParams(que.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = sc6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(que.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(que.d(22, 22.0f, (sc6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        fn2 fn2Var = new fn2(2, drawable);
        drawable.setBounds(0, gl.M(1.0f), gl.M(11.0f), gl.M(12.0f));
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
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
            int v0 = pqb.v0(pqb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (sc6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(gl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        xg2 xg2Var = this.f;
        if (xg2Var != null) {
            try {
                if (xg2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? xg2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? xg2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = sc6.a0 ? gl.M(31.0f) : getMeasuredWidth() - gl.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = sc6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - gl.M(6.0f));
        this.F.lineTo((f * gl.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + gl.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(gl.O(1.86f));
        this.G.setColor(pqb.p1(0.3f, pqb.v0(pqb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        qoa qoaVar = this.d;
        if (z) {
            qoaVar.setTypeface(gl.o());
            qoaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            qoaVar.setTypeface(gl.o());
            qoaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            qoaVar.setTypeface(null);
            qoaVar.setTranslationX((-gl.M(52.0f)) * (sc6.a0 ? -1 : 1));
            qoaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? pqb.nk : pqb.B5, pqb.j7, pqb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        rb0 rb0Var = this.b;
        rb0Var.q(user);
        int M = gl.M(20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(user, rb0Var);
        String r = cec.r(user);
        qoa qoaVar = this.d;
        qoaVar.l(b00.f(qoaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        kqb kqbVar = this.a;
        qoa qoaVar2 = this.e;
        if (z) {
            setSubtitle(sc6.M0(2131742993, null));
            nrb.W(qoaVar2, pqb.r5, kqbVar);
        } else {
            setSubtitle(sc6.d0(pdc.t0, user, zArr, null));
            nrb.W(qoaVar2, zArr[0] ? pqb.n5 : pqb.r5, kqbVar);
        }
        int i = this.s ? 0 : 8;
        xg2 xg2Var = this.f;
        xg2Var.setVisibility(i);
        xg2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(pqb.p1(0.3f, pqb.v0(pqb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
