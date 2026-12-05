// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class m8b extends FrameLayout implements evb {
    public final Window a;
    public final ng0 b;
    public final ng0 c;
    public final rl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final yx8 h;
    public final ArrayList n;
    public o8b r;
    public final int s;

    public m8b(Context context, int i, mg0 mg0Var, hvb hvbVar) {
        super(context);
        ng0 ng0Var;
        this.n = new ArrayList();
        final byte b = 0;
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        final byte b2 = 1;
        LinearLayout i2 = io9.i(context, 1);
        this.h = new yx8(context, (byte) 12);
        rl1 rl1Var = new rl1(getContext(), hvbVar);
        this.d = rl1Var;
        cd9 cd9Var = new cd9();
        TextView textView = rl1Var.d;
        textView.setOnTouchListener(cd9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: i8b
            public final /* synthetic */ m8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m8b m8bVar = this.b;
                switch (b3) {
                    case 0:
                        m8bVar.h(true);
                        break;
                    case 1:
                        m8bVar.c();
                        break;
                    default:
                        m8bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new wr3(getContext(), hvbVar);
            ng0 wr3Var = new wr3(getContext(), hvbVar);
            this.c = wr3Var;
            wr3Var.u0.E = true;
            ng0Var = wr3Var;
        } else if (i == 2) {
            this.b = new kxa(getContext(), hvbVar);
            ng0 kxaVar = new kxa(getContext(), hvbVar);
            this.c = kxaVar;
            kxaVar.u0.E = true;
            ng0Var = kxaVar;
        } else if (i == 3) {
            jf0 jf0Var = new jf0(getContext(), null);
            jf0Var.x0 = true;
            jf0Var.y0 = true;
            this.b = jf0Var;
            ng0 z86Var = new z86(getContext(), null);
            this.c = z86Var;
            z86Var.u0.E = true;
            ng0Var = z86Var;
        } else if (i == 4) {
            oxa oxaVar = new oxa(getContext());
            this.b = oxaVar;
            oxaVar.u0.F = true;
            ek8 ek8Var = new ek8(getContext());
            ek8Var.N1 = -1;
            ek8Var.O1 = new RectF();
            ek8Var.Q1 = pl.M(9.0f);
            ek8Var.R1 = pl.M(13.0f);
            ek8Var.S1 = new String[101];
            ek8Var.U1 = 1.0f;
            ek8Var.V1 = 0;
            ek8Var.W1 = -1;
            ek8Var.X1 = -1;
            for (int i3 = 1; i3 <= 100; i3++) {
                ek8Var.S1[i3] = cq1.o(i3, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            ek8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            ek8Var.i1 = true;
            this.c = ek8Var;
            ng0Var = ek8Var;
        } else if (i != 5) {
            this.b = new z86(getContext(), null);
            ng0 z86Var2 = new z86(getContext(), null);
            this.c = z86Var2;
            z86Var2.u0.E = true;
            ng0Var = z86Var2;
        } else {
            this.b = new y86(getContext(), null);
            ng0 y86Var = new y86(getContext(), null);
            this.c = y86Var;
            y86Var.u0.E = true;
            ng0Var = y86Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = mg0Var;
        ng0Var.a = mg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(ng0Var);
        frameLayout.addView(ng0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, j0f.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, j0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        jwb.X(textView2, lvb.s5, hvbVar);
        this.b.setDateSelectionListener(new eqa(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new cd9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: i8b
            public final /* synthetic */ m8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                m8b m8bVar = this.b;
                switch (b32) {
                    case 0:
                        m8bVar.h(true);
                        break;
                    case 1:
                        m8bVar.c();
                        break;
                    default:
                        m8bVar.c.c(false);
                        break;
                }
            }
        });
        ng0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: i8b
            public final /* synthetic */ m8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                m8b m8bVar = this.b;
                switch (b32) {
                    case 0:
                        m8bVar.h(true);
                        break;
                    case 1:
                        m8bVar.c();
                        break;
                    default:
                        m8bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        ng0Var.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, j0f.c(52.0f, -1));
        i2.addView(frameLayout, j0f.c(-2.0f, -1));
        i2.addView(this.h, j0f.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
        }
        addView(i2);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        ng0 ng0Var = this.b;
        ng0Var.K = false;
        ng0 ng0Var2 = this.c;
        ng0Var2.K = false;
        ng0Var.z0 = (byte) 2;
        ng0Var2.z0 = (byte) 1;
        final lac lacVar = new lac();
        vl1 vl1Var = ng0Var.h0;
        lacVar.b = vl1Var.l;
        lacVar.a = vl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        lacVar.c = this.r.d.b[binarySearch];
        ng0Var2.setVisibility(0);
        ng0Var2.A0 = lacVar;
        ng0Var.A0 = lacVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((ol1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((ol1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((ol1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((ol1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = ng0Var.x;
        final float f3 = (f - f2) / (ng0Var.w - f2);
        ng0Var.q(lacVar);
        ng0Var2.q(lacVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j8b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                m8b m8bVar = m8b.this;
                ng0 ng0Var3 = m8bVar.b;
                float f6 = ng0Var3.G0;
                vl1 vl1Var2 = ng0Var3.h0;
                float f7 = vl1Var2.l;
                float f8 = vl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ng0.l1;
                RectF rectF = ng0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                lac lacVar2 = lacVar;
                lacVar2.e = height;
                lacVar2.d = (ng0Var3.H0 * lacVar2.c) - f9;
                lacVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ng0 ng0Var4 = m8bVar.c;
                ng0Var4.invalidate();
                ng0Var4.q(lacVar2);
                ng0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new xa4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        pl1 pl1Var;
        ArrayList arrayList;
        int i;
        ng0 ng0Var = this.b;
        ng0Var.G();
        ng0Var.invalidate();
        ng0 ng0Var2 = this.c;
        ng0Var2.G();
        ng0Var2.invalidate();
        rl1 rl1Var = this.d;
        rl1Var.a();
        rl1Var.invalidate();
        o8b o8bVar = this.r;
        if (o8bVar != null && (pl1Var = o8bVar.d) != null && (arrayList = pl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((ol1) this.r.d.d.get(i2)).g < 0 || !lvb.d1(((ol1) this.r.d.d.get(i2)).g)) {
                    double h = mo2.h(lvb.w0(null, lvb.d6, false));
                    o8b o8bVar2 = this.r;
                    i = h < 0.5d ? ((ol1) o8bVar2.d.d.get(i2)).i : ((ol1) o8bVar2.d.d.get(i2)).h;
                } else {
                    i = lvb.w0(null, ((ol1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    un4 un4Var = ((l8b) arrayList2.get(i2)).a;
                    un4Var.getClass();
                    un4Var.r = lvb.w0(null, lvb.d6, false);
                    un4Var.w = -1;
                    un4Var.s = i;
                    un4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(lvb.w0(null, lvb.h6, false));
        this.f.setTextColor(lvb.w0(null, lvb.s5, false));
    }

    public final void e(o8b o8bVar, boolean z) {
        if (o8bVar != null) {
            String str = o8bVar.j;
            rl1 rl1Var = this.d;
            rl1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            ng0 ng0Var = this.b;
            ng0Var.setLandscape(z2);
            ArrayList arrayList = ng0Var.d;
            vl1 vl1Var = ng0Var.h0;
            ng0 ng0Var2 = this.c;
            ng0Var2.setLandscape(z2);
            this.r = o8bVar;
            boolean z3 = o8bVar.l;
            ArrayList arrayList2 = this.n;
            yx8 yx8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            byte b = 8;
            TextView textView = this.f;
            if (z3 || o8bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = o8bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                yx8Var.removeAllViews();
                arrayList2.clear();
                ng0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            x66 x66Var = ng0Var.u0;
            boolean z4 = o8bVar.n;
            x66Var.a = z4;
            rl1Var.c(!z4);
            if (o8bVar.d == null && o8bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(o8bVar);
                ng0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (ng0Var.D(o8bVar.d) && o8bVar.h) {
                vl1Var.k = 0.0f;
                vl1Var.l = 1.0f;
                vl1Var.a.A(true, false, false);
            }
            rl1Var.setUseWeekInterval(o8bVar.o);
            ng0Var.u0.setUseWeek(o8bVar.o);
            x66 x66Var2 = ng0Var.u0;
            x66Var2.G = this.r.g != null || this.s == 4;
            ng0Var2.u0.G = false;
            x66Var2.setEnabled(x66Var2.G);
            x66 x66Var3 = ng0Var2.u0;
            x66Var3.setEnabled(x66Var3.G);
            int size = arrayList.size();
            yx8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    x86 x86Var = (x86) arrayList.get(i);
                    l8b l8bVar = new l8b(this, i);
                    l8bVar.b = x86Var;
                    String str3 = x86Var.a.d;
                    un4 un4Var = l8bVar.a;
                    un4Var.setText(str3);
                    un4Var.a(x86Var.n, false);
                    un4Var.setOnTouchListener(new cd9());
                    un4Var.setOnClickListener(new o39(l8bVar, x86Var, (byte) 25));
                    un4Var.setOnLongClickListener(new v0(l8bVar, x86Var, b));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                ng0Var.t0 = Arrays.binarySearch(ng0Var.i0.a, j);
                ng0Var.v0 = true;
                ng0Var.u0.setVisibility(0);
                ng0Var.w0 = 1.0f;
                ng0Var.x((ng0Var.H0 * vl1Var.k) - ng0.l1);
                try {
                    ng0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                ng0Var.invalidate();
            }
            d();
            if (z) {
                ng0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                lac lacVar = new lac();
                ng0Var.A0 = lacVar;
                lacVar.f = 0.0f;
                ofFloat.addUpdateListener(new saa(this, (byte) 17));
                ofFloat.addListener(new k8b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        ng0 ng0Var = this.b;
        long selectedDate = ng0Var.getSelectedDate();
        pl1 pl1Var = this.r.e;
        ng0 ng0Var2 = this.c;
        if (!z || ng0Var2.getVisibility() != 0) {
            ng0Var2.J(pl1Var, selectedDate);
        }
        ng0Var2.D(pl1Var);
        ArrayList arrayList2 = ng0Var2.d;
        Object[] objArr2 = 0;
        if (this.r.d.d.size() > 1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int size = this.r.d.d.size();
                arrayList = this.n;
                if (i >= size) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= pl1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((ol1) pl1Var.d.get(i3)).c.equals(((ol1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((l8b) arrayList.get(i)).a.b;
                        ((x86) arrayList2.get(i3)).n = z2;
                        ((x86) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((l8b) arrayList.get(i)).a.c = true;
                        ((l8b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((l8b) arrayList.get(i)).a.c = false;
                    ((l8b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((l8b) arrayList.get(i4)).a.c = true;
                    ((l8b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        ng0Var.u0.setAlpha(0.0f);
        ng0Var.w0 = 0.0f;
        ng0Var.v0 = false;
        ng0Var.j1 = false;
        ng0Var2.G();
        rl1 rl1Var = this.d;
        if (!z) {
            ng0Var2.d();
            rl1Var.d(selectedDate, true);
        }
        ng0Var2.setHeader(rl1Var);
        ng0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new k8b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        ng0Var.setVisibility(4);
        ng0Var2.setVisibility(0);
        ng0Var.z0 = (byte) 0;
        ng0Var2.z0 = (byte) 0;
        ng0Var.K = false;
        ng0Var2.K = true;
        rl1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        pl1 pl1Var;
        o8b o8bVar = this.r;
        if (o8bVar == null || (pl1Var = o8bVar.d) == null || pl1Var.a == null) {
            return;
        }
        rl1 rl1Var = this.d;
        TextView textView = rl1Var.d;
        ng0 ng0Var = this.b;
        rl1Var.b(ng0Var.getStartDate(), ng0Var.getEndDate());
        TextView textView2 = rl1Var.a;
        if (z) {
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.3f);
            textView2.setScaleY(0.3f);
            textView2.setPivotX(0.0f);
            textView2.setPivotY(0.0f);
            textView2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).start();
            textView.setAlpha(1.0f);
            textView.setTranslationX(0.0f);
            textView.setTranslationY(0.0f);
            textView.setScaleX(1.0f);
            textView.setScaleY(1.0f);
            textView.setPivotY(pl.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        ng0Var.u0.f.setAlpha(1.0f);
        ng0 ng0Var2 = this.c;
        ng0Var2.setHeader(null);
        long selectedDate = ng0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        ng0Var.setVisibility(0);
        ng0Var2.d();
        ng0Var2.setHeader(null);
        ng0Var.setHeader(rl1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new k8b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l8b l8bVar = (l8b) obj;
                l8bVar.a.animate().alpha(1.0f).start();
                l8bVar.a.c = true;
            }
            a.start();
            return;
        }
        ng0Var2.setVisibility(4);
        ng0Var.K = true;
        ng0Var2.K = false;
        ng0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            l8b l8bVar2 = (l8b) obj2;
            l8bVar2.a.setAlpha(1.0f);
            l8bVar2.a.c = true;
        }
    }

    @Override // evb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(o8b o8bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
