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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class scb extends FrameLayout implements tue {
    public boolean H;
    private Path I;
    public Paint J;
    public final wue a;
    public final nd0 b;
    public final wf0 c;
    public final kpa d;
    public final kpa e;
    public final xg2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public scb(Context context, wue wueVar) {
        super(context);
        nd0 nd0Var = new nd0((wue) null);
        this.b = nd0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = wueVar;
        nd0Var.r = pm.M(40.0f);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var);
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        int i = ave.d5;
        bwe.W(kpaVar, i, wueVar);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        ws7.i(kpaVar);
        addView(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.e = kpaVar2;
        kpaVar2.setTextSize(14);
        bwe.W(kpaVar2, i, wueVar);
        kpaVar2.setGravity(rf6.a0 ? 5 : 3);
        ws7.i(kpaVar2);
        addView(kpaVar2);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.f = xg2Var;
        int i2 = ave.v5;
        int i3 = ave.d7;
        xg2Var.b(i2, i3, ave.w5);
        xg2Var.setDrawUnchecked(true);
        xg2Var.setDrawBackgroundAsArc(10);
        addView(xg2Var);
        xg2Var.a(false, false);
        xg2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, i3, ave.y5, wueVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        kpa kpaVar = this.e;
        kpa kpaVar2 = this.d;
        if (charSequence == null) {
            kpaVar2.setTranslationY(0.0f);
            kpaVar.setVisibility(8);
        } else {
            kpaVar2.setTranslationY(pm.M(-9.0f));
            kpaVar.setTranslationY(pm.M(12.0f));
            kpaVar.l(charSequence, false);
            kpaVar.setVisibility(0);
        }
    }

    public final void a(int i, iqb iqbVar) {
        String H;
        this.y = iqbVar == null ? 0L : -iqbVar.id;
        nd0 nd0Var = this.b;
        nd0Var.o(iqbVar);
        int M = pm.M(gd2.c0(iqbVar) ? 12.0f : 20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(iqbVar, nd0Var);
        String str = iqbVar.title;
        kpa kpaVar = this.d;
        kpaVar.l(c50.f(kpaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = iqbVar.participants_count;
            }
            boolean V = gd2.V(iqbVar);
            if (i >= 1) {
                H = rf6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = rf6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!gd2.T(iqbVar) || iqbVar.megagroup) ? i >= 1 ? rf6.H(',', "Members", i - 1) : iqbVar.has_geo ? rf6.M0(2131748248, null) : !gd2.t0(iqbVar) ? rf6.M0(2131748247, null).toLowerCase() : rf6.M0(2131748244, null).toLowerCase() : i >= 1 ? rf6.H(',', "Subscribers", i - 1) : !gd2.t0(iqbVar) ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        bwe.W(this.e, zArr[0] ? ave.h5 : ave.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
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
        setWillNotDraw(!this.H && (this.s || !this.r));
    }

    public final void e(int i, int i2, s8d s8dVar) {
        wue wueVar = this.a;
        kpa kpaVar = this.d;
        kpa kpaVar2 = this.e;
        nd0 nd0Var = this.b;
        if (i == 4) {
            kpaVar.l(rf6.M0(2131743942, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, rf6.a0(null, null, 2131743938, iif.r(s8dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743943, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(7);
            nd0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            kpaVar.l(rf6.M0(2131743944, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, rf6.a0(null, null, 2131743938, iif.r(s8dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743943, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(4);
            nd0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            kpaVar.l(rf6.M0(2131743946, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, iif.r(s8dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743945, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(15);
            nd0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            kpaVar.l(rf6.M0(2131743934, null), false);
            if (i2 == 1 && s8dVar != null) {
                setSubtitle(g(c50.f(kpaVar2, iif.r(s8dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(rf6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(rf6.M0(2131743933, null)));
            }
            bwe.W(kpaVar2, ave.h5, wueVar);
            nd0Var.f(6);
            nd0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        wf0 wf0Var = this.c;
        wf0Var.setImageDrawable(nd0Var);
        wf0Var.setRoundRadius(pm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (rf6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(g2i.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = rf6.a0;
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
        this.d.setLayoutParams(g2i.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = rf6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(g2i.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(g2i.d(22, 22.0f, (rf6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        fn2 fn2Var = new fn2(2, drawable);
        drawable.setBounds(0, pm.M(1.0f), pm.M(11.0f), pm.M(12.0f));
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
        if (this.H) {
            int u0 = ave.u0(ave.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (rf6.a0) {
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
        float M = rf6.a0 ? pm.M(31.0f) : getMeasuredWidth() - pm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = rf6.a0 ? -1.0f : 1.0f;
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
        this.J.setColor(ave.q1(0.3f, ave.u0(ave.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof s8d;
        kpa kpaVar = this.d;
        if (z) {
            kpaVar.setTypeface(pm.o());
            kpaVar.setTranslationX(0.0f);
            setUser((s8d) obj);
        } else if (obj instanceof iqb) {
            kpaVar.setTypeface(pm.o());
            kpaVar.setTranslationX(0.0f);
            a(0, (iqb) obj);
        } else if (obj instanceof String) {
            kpaVar.setTypeface(null);
            kpaVar.setTranslationX((-pm.M(52.0f)) * (rf6.a0 ? -1 : 1));
            kpaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? ave.fk : ave.v5, ave.d7, ave.w5);
    }

    public void setUser(s8d s8dVar) {
        this.y = s8dVar == null ? 0L : s8dVar.id;
        nd0 nd0Var = this.b;
        nd0Var.p(s8dVar);
        int M = pm.M(20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(s8dVar, nd0Var);
        String r = iif.r(s8dVar);
        kpa kpaVar = this.d;
        kpaVar.l(c50.f(kpaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        wue wueVar = this.a;
        kpa kpaVar2 = this.e;
        if (z) {
            setSubtitle(rf6.M0(2131742757, null));
            bwe.W(kpaVar2, ave.l5, wueVar);
        } else {
            setSubtitle(rf6.d0(zhf.w0, s8dVar, zArr, null));
            bwe.W(kpaVar2, zArr[0] ? ave.h5 : ave.l5, wueVar);
        }
        int i = this.s ? 0 : 8;
        xg2 xg2Var = this.f;
        xg2Var.setVisibility(i);
        xg2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // tue
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(ave.q1(0.3f, ave.u0(ave.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
