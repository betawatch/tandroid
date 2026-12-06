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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nhb extends FrameLayout implements kvb {
    public boolean E;
    private Path F;
    public Paint G;
    public final nvb a;
    public final uc0 b;
    public final gf0 c;
    public final tta d;
    public final tta e;
    public final ii2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public nhb(Context context, nvb nvbVar) {
        super(context);
        uc0 uc0Var = new uc0((nvb) null);
        this.b = uc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = nvbVar;
        uc0Var.r = ul.M(40.0f);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var);
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        int i = svb.j5;
        qwb.W(ttaVar, i, nvbVar);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        yt7.i(ttaVar);
        addView(ttaVar);
        tta ttaVar2 = new tta(context);
        this.e = ttaVar2;
        ttaVar2.setTextSize(14);
        qwb.W(ttaVar2, i, nvbVar);
        ttaVar2.setGravity(fg6.a0 ? 5 : 3);
        yt7.i(ttaVar2);
        addView(ttaVar2);
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.f = ii2Var;
        int i2 = svb.B5;
        int i3 = svb.j7;
        ii2Var.b(i2, i3, svb.C5);
        ii2Var.setDrawUnchecked(true);
        ii2Var.setDrawBackgroundAsArc(10);
        addView(ii2Var);
        ii2Var.a(false, false);
        ii2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(ul.M(20.0f));
        qwb.O(radioButton, i3, svb.E5, nvbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        tta ttaVar = this.e;
        tta ttaVar2 = this.d;
        if (charSequence == null) {
            ttaVar2.setTranslationY(0.0f);
            ttaVar.setVisibility(8);
        } else {
            ttaVar2.setTranslationY(ul.M(-9.0f));
            ttaVar.setTranslationY(ul.M(12.0f));
            ttaVar.l(charSequence, false);
            ttaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        uc0 uc0Var = this.b;
        uc0Var.p(chat);
        int M = ul.M(se2.c0(chat) ? 12.0f : 20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(chat, uc0Var);
        String str = chat.title;
        tta ttaVar = this.d;
        ttaVar.l(f10.f(ttaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = se2.V(chat);
            if (i >= 1) {
                H = fg6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = fg6.M0(V ? 2131751348 : 2131754872, null);
            }
        } else {
            H = (!se2.T(chat) || chat.megagroup) ? i >= 1 ? fg6.H(',', "Members", i - 1) : chat.has_geo ? fg6.M0(2131748386, null) : !se2.t0(chat) ? fg6.M0(2131748385, null).toLowerCase() : fg6.M0(2131748382, null).toLowerCase() : i >= 1 ? fg6.H(',', "Subscribers", i - 1) : !se2.t0(chat) ? fg6.M0(2131752292, null).toLowerCase() : fg6.M0(2131752281, null).toLowerCase();
        }
        setSubtitle(H);
        qwb.W(this.e, zArr[0] ? svb.n5 : svb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ii2 ii2Var = this.f;
        if (!z) {
            ii2Var.animate().cancel();
            ii2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(ii2Var.getAlpha() - f) > 0.1d) {
            ii2Var.animate().cancel();
            ii2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.f;
        if (ii2Var.getVisibility() == 0) {
            ii2Var.a(z, z2);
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
        nvb nvbVar = this.a;
        tta ttaVar = this.d;
        tta ttaVar2 = this.e;
        uc0 uc0Var = this.b;
        if (i == 4) {
            ttaVar.l(fg6.M0(2131744124, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, fg6.a0(null, null, 2131744120, ijc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744125, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(7);
            uc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            ttaVar.l(fg6.M0(2131744126, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, fg6.a0(null, null, 2131744120, ijc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744125, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(4);
            uc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            ttaVar.l(fg6.M0(2131744128, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, ijc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744127, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(15);
            uc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            ttaVar.l(fg6.M0(2131744116, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(f10.f(ttaVar2, ijc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fg6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fg6.M0(2131744115, null)));
            }
            qwb.W(ttaVar2, svb.n5, nvbVar);
            uc0Var.f(6);
            uc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        gf0 gf0Var = this.c;
        gf0Var.setImageDrawable(uc0Var);
        gf0Var.setRoundRadius(ul.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (fg6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(n0f.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = fg6.a0;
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
        this.d.setLayoutParams(n0f.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = fg6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(n0f.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(n0f.d(22, 22.0f, (fg6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        ro2 ro2Var = new ro2(2, drawable);
        drawable.setBounds(0, ul.M(1.0f), ul.M(11.0f), ul.M(12.0f));
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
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
            int w0 = svb.w0(svb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(w0);
            if (fg6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - ul.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(ul.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        ii2 ii2Var = this.f;
        if (ii2Var != null) {
            try {
                if (ii2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? ii2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? ii2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = fg6.a0 ? ul.M(31.0f) : getMeasuredWidth() - ul.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = fg6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - ul.M(6.0f));
        this.F.lineTo((f * ul.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + ul.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(ul.O(1.86f));
        this.G.setColor(svb.r1(0.3f, svb.w0(svb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        tta ttaVar = this.d;
        if (z) {
            ttaVar.setTypeface(ul.o());
            ttaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            ttaVar.setTypeface(ul.o());
            ttaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            ttaVar.setTypeface(null);
            ttaVar.setTranslationX((-ul.M(52.0f)) * (fg6.a0 ? -1 : 1));
            ttaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? svb.lk : svb.B5, svb.j7, svb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        uc0 uc0Var = this.b;
        uc0Var.q(user);
        int M = ul.M(20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(user, uc0Var);
        String r = ijc.r(user);
        tta ttaVar = this.d;
        ttaVar.l(f10.f(ttaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        nvb nvbVar = this.a;
        tta ttaVar2 = this.e;
        if (z) {
            setSubtitle(fg6.M0(2131742943, null));
            qwb.W(ttaVar2, svb.r5, nvbVar);
        } else {
            setSubtitle(fg6.d0(uic.t0, user, zArr, null));
            qwb.W(ttaVar2, zArr[0] ? svb.n5 : svb.r5, nvbVar);
        }
        int i = this.s ? 0 : 8;
        ii2 ii2Var = this.f;
        ii2Var.setVisibility(i);
        ii2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(svb.r1(0.3f, svb.w0(svb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
