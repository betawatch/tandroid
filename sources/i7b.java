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
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i7b extends FrameLayout implements xue {
    public boolean H;
    private Path I;
    public Paint J;
    public final ave a;
    public final md0 b;
    public final vf0 c;
    public final nka d;
    public final nka e;
    public final cg2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public i7b(Context context, ave aveVar) {
        super(context);
        md0 md0Var = new md0((ave) null);
        this.b = md0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = aveVar;
        md0Var.r = pm.M(40.0f);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(20.0f));
        addView(vf0Var);
        nka nkaVar = new nka(context);
        this.d = nkaVar;
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(16);
        int i = eve.d5;
        fwe.W(nkaVar, i, aveVar);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        jq7.i(nkaVar);
        addView(nkaVar);
        nka nkaVar2 = new nka(context);
        this.e = nkaVar2;
        nkaVar2.setTextSize(14);
        fwe.W(nkaVar2, i, aveVar);
        nkaVar2.setGravity(md6.a0 ? 5 : 3);
        jq7.i(nkaVar2);
        addView(nkaVar2);
        cg2 cg2Var = new cg2(21, aveVar, context);
        this.f = cg2Var;
        int i2 = eve.v5;
        int i3 = eve.d7;
        cg2Var.b(i2, i3, eve.w5);
        cg2Var.setDrawUnchecked(true);
        cg2Var.setDrawBackgroundAsArc(10);
        addView(cg2Var);
        cg2Var.a(false, false);
        cg2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(pm.M(20.0f));
        fwe.O(radioButton, i3, eve.y5, aveVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        nka nkaVar = this.e;
        nka nkaVar2 = this.d;
        if (charSequence == null) {
            nkaVar2.setTranslationY(0.0f);
            nkaVar.setVisibility(8);
        } else {
            nkaVar2.setTranslationY(pm.M(-9.0f));
            nkaVar.setTranslationY(pm.M(12.0f));
            nkaVar.l(charSequence, false);
            nkaVar.setVisibility(0);
        }
    }

    public final void a(int i, jlb jlbVar) {
        String H;
        this.y = jlbVar == null ? 0L : -jlbVar.id;
        md0 md0Var = this.b;
        md0Var.o(jlbVar);
        int M = pm.M(lc2.c0(jlbVar) ? 12.0f : 20.0f);
        vf0 vf0Var = this.c;
        vf0Var.setRoundRadius(M);
        vf0Var.h(jlbVar, md0Var);
        String str = jlbVar.title;
        nka nkaVar = this.d;
        nkaVar.l(b50.f(nkaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = jlbVar.participants_count;
            }
            boolean V = lc2.V(jlbVar);
            if (i >= 1) {
                H = md6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = md6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!lc2.T(jlbVar) || jlbVar.megagroup) ? i >= 1 ? md6.H(',', "Members", i - 1) : jlbVar.has_geo ? md6.M0(2131748248, null) : !lc2.t0(jlbVar) ? md6.M0(2131748247, null).toLowerCase() : md6.M0(2131748244, null).toLowerCase() : i >= 1 ? md6.H(',', "Subscribers", i - 1) : !lc2.t0(jlbVar) ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        fwe.W(this.e, zArr[0] ? eve.h5 : eve.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        cg2 cg2Var = this.f;
        if (!z) {
            cg2Var.animate().cancel();
            cg2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(cg2Var.getAlpha() - f) > 0.1d) {
            cg2Var.animate().cancel();
            cg2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.f;
        if (cg2Var.getVisibility() == 0) {
            cg2Var.a(z, z2);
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
        setWillNotDraw(!this.H && (this.s || !this.r));
    }

    public final void e(int i, int i2, w8d w8dVar) {
        ave aveVar = this.a;
        nka nkaVar = this.d;
        nka nkaVar2 = this.e;
        md0 md0Var = this.b;
        if (i == 4) {
            nkaVar.l(md6.M0(2131743889, null), false);
            if (i2 == 1 && w8dVar != null) {
                setSubtitle(g(b50.f(nkaVar2, md6.a0(null, null, 2131743885, hif.r(w8dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(md6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(md6.M0(2131743890, null)));
            }
            fwe.W(nkaVar2, eve.h5, aveVar);
            md0Var.f(7);
            md0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            nkaVar.l(md6.M0(2131743891, null), false);
            if (i2 == 1 && w8dVar != null) {
                setSubtitle(g(b50.f(nkaVar2, md6.a0(null, null, 2131743885, hif.r(w8dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(md6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(md6.M0(2131743890, null)));
            }
            fwe.W(nkaVar2, eve.h5, aveVar);
            md0Var.f(4);
            md0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            nkaVar.l(md6.M0(2131743893, null), false);
            if (i2 == 1 && w8dVar != null) {
                setSubtitle(g(b50.f(nkaVar2, hif.r(w8dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(md6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(md6.M0(2131743892, null)));
            }
            fwe.W(nkaVar2, eve.h5, aveVar);
            md0Var.f(15);
            md0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            nkaVar.l(md6.M0(2131743881, null), false);
            if (i2 == 1 && w8dVar != null) {
                setSubtitle(g(b50.f(nkaVar2, hif.r(w8dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(md6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(md6.M0(2131743880, null)));
            }
            fwe.W(nkaVar2, eve.h5, aveVar);
            md0Var.f(6);
            md0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        vf0 vf0Var = this.c;
        vf0Var.setImageDrawable(md0Var);
        vf0Var.setRoundRadius(pm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (md6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(f2i.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = md6.a0;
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
        this.d.setLayoutParams(f2i.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = md6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(f2i.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(f2i.d(22, 22.0f, (md6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        jm2 jm2Var = new jm2(2, drawable);
        drawable.setBounds(0, pm.M(1.0f), pm.M(11.0f), pm.M(12.0f));
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.H) {
            int u0 = eve.u0(eve.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (md6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(pm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.I;
        if (path == null || (paint = this.J) == null || this.s || !this.r || !this.w) {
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
        cg2 cg2Var = this.f;
        if (cg2Var != null) {
            try {
                if (cg2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? cg2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? cg2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        float M = md6.a0 ? pm.M(31.0f) : getMeasuredWidth() - pm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = md6.a0 ? -1.0f : 1.0f;
        this.I.moveTo(M, measuredHeight - pm.M(6.0f));
        this.I.lineTo((f * pm.M(6.0f)) + M, measuredHeight);
        this.I.lineTo(M, measuredHeight + pm.M(6.0f));
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.J.setStrokeCap(Paint.Cap.ROUND);
        }
        this.J.setStrokeWidth(pm.O(1.86f));
        this.J.setColor(eve.q1(0.3f, eve.u0(eve.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof w8d;
        nka nkaVar = this.d;
        if (z) {
            nkaVar.setTypeface(pm.o());
            nkaVar.setTranslationX(0.0f);
            setUser((w8d) obj);
        } else if (obj instanceof jlb) {
            nkaVar.setTypeface(pm.o());
            nkaVar.setTranslationX(0.0f);
            a(0, (jlb) obj);
        } else if (obj instanceof String) {
            nkaVar.setTypeface(null);
            nkaVar.setTranslationX((-pm.M(52.0f)) * (md6.a0 ? -1 : 1));
            nkaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? eve.fk : eve.v5, eve.d7, eve.w5);
    }

    public void setUser(w8d w8dVar) {
        this.y = w8dVar == null ? 0L : w8dVar.id;
        md0 md0Var = this.b;
        md0Var.p(w8dVar);
        int M = pm.M(20.0f);
        vf0 vf0Var = this.c;
        vf0Var.setRoundRadius(M);
        vf0Var.h(w8dVar, md0Var);
        String r = hif.r(w8dVar);
        nka nkaVar = this.d;
        nkaVar.l(b50.f(nkaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        ave aveVar = this.a;
        nka nkaVar2 = this.e;
        if (z) {
            setSubtitle(md6.M0(2131742695, null));
            fwe.W(nkaVar2, eve.l5, aveVar);
        } else {
            setSubtitle(md6.d0(yhf.w0, w8dVar, zArr, null));
            fwe.W(nkaVar2, zArr[0] ? eve.h5 : eve.l5, aveVar);
        }
        int i = this.s ? 0 : 8;
        cg2 cg2Var = this.f;
        cg2Var.setVisibility(i);
        cg2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // xue
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(eve.q1(0.3f, eve.u0(eve.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
