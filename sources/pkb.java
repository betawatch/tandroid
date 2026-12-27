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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class pkb extends FrameLayout implements hrd {
    public final Window a;
    public final gi0 b;
    public final gi0 c;
    public final qn1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final k79 h;
    public final ArrayList n;
    public rkb r;
    public final int s;

    public pkb(Context context, int i, fi0 fi0Var, krd krdVar) {
        super(context);
        gi0 gi0Var;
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
        LinearLayout j = de9.j(context, 1);
        this.h = new k79(context, (byte) 12);
        qn1 qn1Var = new qn1(getContext(), krdVar);
        this.d = qn1Var;
        xn9 xn9Var = new xn9();
        TextView textView = qn1Var.d;
        textView.setOnTouchListener(xn9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: lkb
            public final /* synthetic */ pkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pkb pkbVar = this.b;
                switch (b3) {
                    case 0:
                        pkbVar.h(true);
                        break;
                    case 1:
                        pkbVar.c();
                        break;
                    default:
                        pkbVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new kw3(getContext(), krdVar);
            gi0 kw3Var = new kw3(getContext(), krdVar);
            this.c = kw3Var;
            kw3Var.x0.H = true;
            gi0Var = kw3Var;
        } else if (i == 2) {
            this.b = new j9b(getContext(), krdVar);
            gi0 j9bVar = new j9b(getContext(), krdVar);
            this.c = j9bVar;
            j9bVar.x0.H = true;
            gi0Var = j9bVar;
        } else if (i == 3) {
            dh0 dh0Var = new dh0(getContext(), null);
            dh0Var.A0 = true;
            dh0Var.B0 = true;
            this.b = dh0Var;
            gi0 qh6Var = new qh6(getContext(), null);
            this.c = qh6Var;
            qh6Var.x0.H = true;
            gi0Var = qh6Var;
        } else if (i == 4) {
            n9b n9bVar = new n9b(getContext());
            this.b = n9bVar;
            n9bVar.x0.I = true;
            nu8 nu8Var = new nu8(getContext());
            nu8Var.Q1 = -1;
            nu8Var.R1 = new RectF();
            nu8Var.T1 = an.M(9.0f);
            nu8Var.U1 = an.M(13.0f);
            nu8Var.V1 = new String[101];
            nu8Var.X1 = 1.0f;
            nu8Var.Y1 = 0;
            nu8Var.Z1 = -1;
            nu8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                nu8Var.V1[i2] = xr1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            nu8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            nu8Var.l1 = true;
            this.c = nu8Var;
            gi0Var = nu8Var;
        } else if (i != 5) {
            this.b = new qh6(getContext(), null);
            gi0 qh6Var2 = new qh6(getContext(), null);
            this.c = qh6Var2;
            qh6Var2.x0.H = true;
            gi0Var = qh6Var2;
        } else {
            this.b = new oh6(getContext(), null);
            gi0 oh6Var = new oh6(getContext(), null);
            this.c = oh6Var;
            oh6Var.x0.H = true;
            gi0Var = oh6Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = fi0Var;
        gi0Var.a = fi0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(gi0Var);
        frameLayout.addView(gi0Var.x0, -2, -2);
        frameLayout.addView(radialProgressView, tzg.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, tzg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        qsd.X(textView2, ord.m5, krdVar);
        this.b.setDateSelectionListener(new qha(this, (byte) 19));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new xn9());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: lkb
            public final /* synthetic */ pkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                pkb pkbVar = this.b;
                switch (b32) {
                    case 0:
                        pkbVar.h(true);
                        break;
                    case 1:
                        pkbVar.c();
                        break;
                    default:
                        pkbVar.c.c(false);
                        break;
                }
            }
        });
        gi0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: lkb
            public final /* synthetic */ pkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                pkb pkbVar = this.b;
                switch (b32) {
                    case 0:
                        pkbVar.h(true);
                        break;
                    case 1:
                        pkbVar.c();
                        break;
                    default:
                        pkbVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        gi0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, tzg.c(52.0f, -1));
        j.addView(frameLayout, tzg.c(-2.0f, -1));
        j.addView(this.h, tzg.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            j.setClipChildren(false);
            j.setClipToPadding(false);
        }
        addView(j);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        gi0 gi0Var = this.b;
        gi0Var.N = false;
        gi0 gi0Var2 = this.c;
        gi0Var2.N = false;
        gi0Var.C0 = (byte) 2;
        gi0Var2.C0 = (byte) 1;
        final h7e h7eVar = new h7e();
        un1 un1Var = gi0Var.k0;
        h7eVar.b = un1Var.l;
        h7eVar.a = un1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        h7eVar.c = this.r.d.b[binarySearch];
        gi0Var2.setVisibility(0);
        gi0Var2.D0 = h7eVar;
        gi0Var.D0 = h7eVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((nn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((nn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((nn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((nn1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = gi0Var.x;
        final float f3 = (f - f2) / (gi0Var.w - f2);
        gi0Var.q(h7eVar);
        gi0Var2.q(h7eVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mkb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                pkb pkbVar = pkb.this;
                gi0 gi0Var3 = pkbVar.b;
                float f6 = gi0Var3.J0;
                un1 un1Var2 = gi0Var3.k0;
                float f7 = un1Var2.l;
                float f8 = un1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - gi0.o1;
                RectF rectF = gi0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                h7e h7eVar2 = h7eVar;
                h7eVar2.e = height;
                h7eVar2.d = (gi0Var3.K0 * h7eVar2.c) - f9;
                h7eVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0 gi0Var4 = pkbVar.c;
                gi0Var4.invalidate();
                gi0Var4.q(h7eVar2);
                gi0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new fg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        on1 on1Var;
        ArrayList arrayList;
        int i;
        gi0 gi0Var = this.b;
        gi0Var.G();
        gi0Var.invalidate();
        gi0 gi0Var2 = this.c;
        gi0Var2.G();
        gi0Var2.invalidate();
        qn1 qn1Var = this.d;
        qn1Var.a();
        qn1Var.invalidate();
        rkb rkbVar = this.r;
        if (rkbVar != null && (on1Var = rkbVar.d) != null && (arrayList = on1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((nn1) this.r.d.d.get(i2)).g < 0 || !ord.e1(((nn1) this.r.d.d.get(i2)).g)) {
                    double h = gr2.h(ord.v0(null, ord.X5, false));
                    rkb rkbVar2 = this.r;
                    i = h < 0.5d ? ((nn1) rkbVar2.d.d.get(i2)).i : ((nn1) rkbVar2.d.d.get(i2)).h;
                } else {
                    i = ord.v0(null, ((nn1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ht4 ht4Var = ((okb) arrayList2.get(i2)).a;
                    ht4Var.getClass();
                    ht4Var.r = ord.v0(null, ord.X5, false);
                    ht4Var.w = -1;
                    ht4Var.s = i;
                    ht4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(ord.v0(null, ord.b6, false));
        this.f.setTextColor(ord.v0(null, ord.m5, false));
    }

    public final void e(rkb rkbVar, boolean z) {
        if (rkbVar != null) {
            String str = rkbVar.j;
            qn1 qn1Var = this.d;
            qn1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            gi0 gi0Var = this.b;
            gi0Var.setLandscape(z2);
            ArrayList arrayList = gi0Var.d;
            un1 un1Var = gi0Var.k0;
            gi0 gi0Var2 = this.c;
            gi0Var2.setLandscape(z2);
            this.r = rkbVar;
            boolean z3 = rkbVar.l;
            ArrayList arrayList2 = this.n;
            k79 k79Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || rkbVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = rkbVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                k79Var.removeAllViews();
                arrayList2.clear();
                gi0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            nf6 nf6Var = gi0Var.x0;
            boolean z4 = rkbVar.n;
            nf6Var.a = z4;
            qn1Var.c(!z4);
            if (rkbVar.d == null && rkbVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(rkbVar);
                gi0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (gi0Var.D(rkbVar.d) && rkbVar.h) {
                un1Var.k = 0.0f;
                un1Var.l = 1.0f;
                un1Var.a.A(true, false, false);
            }
            qn1Var.setUseWeekInterval(rkbVar.o);
            gi0Var.x0.setUseWeek(rkbVar.o);
            nf6 nf6Var2 = gi0Var.x0;
            nf6Var2.J = this.r.g != null || this.s == 4;
            gi0Var2.x0.J = false;
            nf6Var2.setEnabled(nf6Var2.J);
            nf6 nf6Var3 = gi0Var2.x0;
            nf6Var3.setEnabled(nf6Var3.J);
            int size = arrayList.size();
            k79Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    nh6 nh6Var = (nh6) arrayList.get(i);
                    okb okbVar = new okb(this, i);
                    okbVar.b = nh6Var;
                    String str3 = nh6Var.a.d;
                    ht4 ht4Var = okbVar.a;
                    ht4Var.setText(str3);
                    ht4Var.a(nh6Var.n, false);
                    ht4Var.setOnTouchListener(new xn9());
                    ht4Var.setOnClickListener(new n69(okbVar, nh6Var, (byte) 25));
                    ht4Var.setOnLongClickListener(new u0(okbVar, nh6Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                gi0Var.w0 = Arrays.binarySearch(gi0Var.l0.a, j);
                gi0Var.y0 = true;
                gi0Var.x0.setVisibility(0);
                gi0Var.z0 = 1.0f;
                gi0Var.x((gi0Var.K0 * un1Var.k) - gi0.o1);
                try {
                    gi0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                gi0Var.invalidate();
            }
            d();
            if (z) {
                gi0Var.C0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                h7e h7eVar = new h7e();
                gi0Var.D0 = h7eVar;
                h7eVar.f = 0.0f;
                ofFloat.addUpdateListener(new fga(this, (byte) 23));
                ofFloat.addListener(new nkb(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        gi0 gi0Var = this.b;
        long selectedDate = gi0Var.getSelectedDate();
        on1 on1Var = this.r.e;
        gi0 gi0Var2 = this.c;
        if (!z || gi0Var2.getVisibility() != 0) {
            gi0Var2.J(on1Var, selectedDate);
        }
        gi0Var2.D(on1Var);
        ArrayList arrayList2 = gi0Var2.d;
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
                    if (i3 >= on1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((nn1) on1Var.d.get(i3)).c.equals(((nn1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((okb) arrayList.get(i)).a.b;
                        ((nh6) arrayList2.get(i3)).n = z2;
                        ((nh6) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((okb) arrayList.get(i)).a.c = true;
                        ((okb) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((okb) arrayList.get(i)).a.c = false;
                    ((okb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((okb) arrayList.get(i4)).a.c = true;
                    ((okb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        gi0Var.x0.setAlpha(0.0f);
        gi0Var.z0 = 0.0f;
        gi0Var.y0 = false;
        gi0Var.m1 = false;
        gi0Var2.G();
        qn1 qn1Var = this.d;
        if (!z) {
            gi0Var2.d();
            qn1Var.d(selectedDate, true);
        }
        gi0Var2.setHeader(qn1Var);
        gi0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new nkb(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        gi0Var.setVisibility(4);
        gi0Var2.setVisibility(0);
        gi0Var.C0 = (byte) 0;
        gi0Var2.C0 = (byte) 0;
        gi0Var.N = false;
        gi0Var2.N = true;
        qn1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        on1 on1Var;
        rkb rkbVar = this.r;
        if (rkbVar == null || (on1Var = rkbVar.d) == null || on1Var.a == null) {
            return;
        }
        qn1 qn1Var = this.d;
        TextView textView = qn1Var.d;
        gi0 gi0Var = this.b;
        qn1Var.b(gi0Var.getStartDate(), gi0Var.getEndDate());
        TextView textView2 = qn1Var.a;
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
            textView.setPivotY(an.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        gi0Var.x0.f.setAlpha(1.0f);
        gi0 gi0Var2 = this.c;
        gi0Var2.setHeader(null);
        long selectedDate = gi0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        gi0Var.setVisibility(0);
        gi0Var2.d();
        gi0Var2.setHeader(null);
        gi0Var.setHeader(qn1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new nkb(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                okb okbVar = (okb) obj;
                okbVar.a.animate().alpha(1.0f).start();
                okbVar.a.c = true;
            }
            a.start();
            return;
        }
        gi0Var2.setVisibility(4);
        gi0Var.N = true;
        gi0Var2.N = false;
        gi0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            okb okbVar2 = (okb) obj2;
            okbVar2.a.setAlpha(1.0f);
            okbVar2.a.c = true;
        }
    }

    @Override // hrd
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(rkb rkbVar) {
    }
}
