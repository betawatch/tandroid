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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class f4b extends FrameLayout implements tue {
    public final Window a;
    public final hh0 b;
    public final hh0 c;
    public final nl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final yi8 h;
    public final ArrayList n;
    public g4b r;
    public final int s;

    public f4b(Context context, int i, gh0 gh0Var, wue wueVar) {
        super(context);
        hh0 hh0Var;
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
        LinearLayout j = dd8.j(context, 1);
        this.h = new yi8(context, (byte) 17);
        nl1 nl1Var = new nl1(getContext(), wueVar);
        this.d = nl1Var;
        ab9 ab9Var = new ab9();
        TextView textView = nl1Var.d;
        textView.setOnTouchListener(ab9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: b4b
            public final /* synthetic */ f4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                f4b f4bVar = this.b;
                switch (b3) {
                    case 0:
                        f4bVar.h(true);
                        break;
                    case 1:
                        f4bVar.c();
                        break;
                    default:
                        f4bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new tr3(getContext(), wueVar);
            hh0 tr3Var = new tr3(getContext(), wueVar);
            this.c = tr3Var;
            tr3Var.x0.H = true;
            hh0Var = tr3Var;
        } else if (i == 2) {
            this.b = new kta(getContext(), wueVar);
            hh0 ktaVar = new kta(getContext(), wueVar);
            this.c = ktaVar;
            ktaVar.x0.H = true;
            hh0Var = ktaVar;
        } else if (i == 3) {
            eg0 eg0Var = new eg0(getContext(), null);
            eg0Var.A0 = true;
            eg0Var.B0 = true;
            this.b = eg0Var;
            hh0 e86Var = new e86(getContext(), null);
            this.c = e86Var;
            e86Var.x0.H = true;
            hh0Var = e86Var;
        } else if (i == 4) {
            ota otaVar = new ota(getContext());
            this.b = otaVar;
            otaVar.x0.I = true;
            bj8 bj8Var = new bj8(getContext());
            bj8Var.Q1 = -1;
            bj8Var.R1 = new RectF();
            bj8Var.T1 = pm.M(9.0f);
            bj8Var.U1 = pm.M(13.0f);
            bj8Var.V1 = new String[101];
            bj8Var.X1 = 1.0f;
            bj8Var.Y1 = 0;
            bj8Var.Z1 = -1;
            bj8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                bj8Var.V1[i2] = vp1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            bj8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            bj8Var.l1 = true;
            this.c = bj8Var;
            hh0Var = bj8Var;
        } else if (i != 5) {
            this.b = new e86(getContext(), null);
            hh0 e86Var2 = new e86(getContext(), null);
            this.c = e86Var2;
            e86Var2.x0.H = true;
            hh0Var = e86Var2;
        } else {
            this.b = new d86(getContext(), null);
            hh0 d86Var = new d86(getContext(), null);
            this.c = d86Var;
            d86Var.x0.H = true;
            hh0Var = d86Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = gh0Var;
        hh0Var.a = gh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(hh0Var);
        frameLayout.addView(hh0Var.x0, -2, -2);
        frameLayout.addView(radialProgressView, g2i.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, g2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        bwe.X(textView2, ave.m5, wueVar);
        this.b.setDateSelectionListener(new uv9(this, (byte) 23));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new ab9());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: b4b
            public final /* synthetic */ f4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                f4b f4bVar = this.b;
                switch (b32) {
                    case 0:
                        f4bVar.h(true);
                        break;
                    case 1:
                        f4bVar.c();
                        break;
                    default:
                        f4bVar.c.c(false);
                        break;
                }
            }
        });
        hh0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: b4b
            public final /* synthetic */ f4b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                f4b f4bVar = this.b;
                switch (b32) {
                    case 0:
                        f4bVar.h(true);
                        break;
                    case 1:
                        f4bVar.c();
                        break;
                    default:
                        f4bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        hh0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, g2i.c(52.0f, -1));
        j.addView(frameLayout, g2i.c(-2.0f, -1));
        j.addView(this.h, g2i.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        hh0 hh0Var = this.b;
        hh0Var.N = false;
        hh0 hh0Var2 = this.c;
        hh0Var2.N = false;
        hh0Var.C0 = (byte) 2;
        hh0Var2.C0 = (byte) 1;
        final w9f w9fVar = new w9f();
        rl1 rl1Var = hh0Var.k0;
        w9fVar.b = rl1Var.l;
        w9fVar.a = rl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        w9fVar.c = this.r.d.b[binarySearch];
        hh0Var2.setVisibility(0);
        hh0Var2.D0 = w9fVar;
        hh0Var.D0 = w9fVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((kl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((kl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((kl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((kl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = hh0Var.x;
        final float f3 = (f - f2) / (hh0Var.w - f2);
        hh0Var.q(w9fVar);
        hh0Var2.q(w9fVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c4b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f4b f4bVar = f4b.this;
                hh0 hh0Var3 = f4bVar.b;
                float f6 = hh0Var3.J0;
                rl1 rl1Var2 = hh0Var3.k0;
                float f7 = rl1Var2.l;
                float f8 = rl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - hh0.o1;
                RectF rectF = hh0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                w9f w9fVar2 = w9fVar;
                w9fVar2.e = height;
                w9fVar2.d = (hh0Var3.K0 * w9fVar2.c) - f9;
                w9fVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0 hh0Var4 = f4bVar.c;
                hh0Var4.invalidate();
                hh0Var4.q(w9fVar2);
                hh0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new pa4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        ll1 ll1Var;
        ArrayList arrayList;
        int i;
        hh0 hh0Var = this.b;
        hh0Var.G();
        hh0Var.invalidate();
        hh0 hh0Var2 = this.c;
        hh0Var2.G();
        hh0Var2.invalidate();
        nl1 nl1Var = this.d;
        nl1Var.a();
        nl1Var.invalidate();
        g4b g4bVar = this.r;
        if (g4bVar != null && (ll1Var = g4bVar.d) != null && (arrayList = ll1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((kl1) this.r.d.d.get(i2)).g < 0 || !ave.e1(((kl1) this.r.d.d.get(i2)).g)) {
                    double h = en2.h(ave.v0(null, ave.X5, false));
                    g4b g4bVar2 = this.r;
                    i = h < 0.5d ? ((kl1) g4bVar2.d.d.get(i2)).i : ((kl1) g4bVar2.d.d.get(i2)).h;
                } else {
                    i = ave.v0(null, ((kl1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ym4 ym4Var = ((e4b) arrayList2.get(i2)).a;
                    ym4Var.getClass();
                    ym4Var.r = ave.v0(null, ave.X5, false);
                    ym4Var.w = -1;
                    ym4Var.s = i;
                    ym4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(ave.v0(null, ave.b6, false));
        this.f.setTextColor(ave.v0(null, ave.m5, false));
    }

    public final void e(g4b g4bVar, boolean z) {
        if (g4bVar != null) {
            String str = g4bVar.j;
            nl1 nl1Var = this.d;
            nl1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            hh0 hh0Var = this.b;
            hh0Var.setLandscape(z2);
            ArrayList arrayList = hh0Var.d;
            rl1 rl1Var = hh0Var.k0;
            hh0 hh0Var2 = this.c;
            hh0Var2.setLandscape(z2);
            this.r = g4bVar;
            boolean z3 = g4bVar.l;
            ArrayList arrayList2 = this.n;
            yi8 yi8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || g4bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = g4bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                yi8Var.removeAllViews();
                arrayList2.clear();
                hh0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            e66 e66Var = hh0Var.x0;
            boolean z4 = g4bVar.n;
            e66Var.a = z4;
            nl1Var.c(!z4);
            if (g4bVar.d == null && g4bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(g4bVar);
                hh0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (hh0Var.D(g4bVar.d) && g4bVar.h) {
                rl1Var.k = 0.0f;
                rl1Var.l = 1.0f;
                rl1Var.a.A(true, false, false);
            }
            nl1Var.setUseWeekInterval(g4bVar.o);
            hh0Var.x0.setUseWeek(g4bVar.o);
            e66 e66Var2 = hh0Var.x0;
            e66Var2.J = this.r.g != null || this.s == 4;
            hh0Var2.x0.J = false;
            e66Var2.setEnabled(e66Var2.J);
            e66 e66Var3 = hh0Var2.x0;
            e66Var3.setEnabled(e66Var3.J);
            int size = arrayList.size();
            yi8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    c86 c86Var = (c86) arrayList.get(i);
                    e4b e4bVar = new e4b(this, i);
                    e4bVar.b = c86Var;
                    String str3 = c86Var.a.d;
                    ym4 ym4Var = e4bVar.a;
                    ym4Var.setText(str3);
                    ym4Var.a(c86Var.n, false);
                    ym4Var.setOnTouchListener(new ab9());
                    ym4Var.setOnClickListener(new su8(e4bVar, c86Var, (byte) 24));
                    ym4Var.setOnLongClickListener(new u0(e4bVar, c86Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                hh0Var.w0 = Arrays.binarySearch(hh0Var.l0.a, j);
                hh0Var.y0 = true;
                hh0Var.x0.setVisibility(0);
                hh0Var.z0 = 1.0f;
                hh0Var.x((hh0Var.K0 * rl1Var.k) - hh0.o1);
                try {
                    hh0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                hh0Var.invalidate();
            }
            d();
            if (z) {
                hh0Var.C0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                w9f w9fVar = new w9f();
                hh0Var.D0 = w9fVar;
                w9fVar.f = 0.0f;
                ofFloat.addUpdateListener(new f2a(this, (byte) 23));
                ofFloat.addListener(new d4b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        hh0 hh0Var = this.b;
        long selectedDate = hh0Var.getSelectedDate();
        ll1 ll1Var = this.r.e;
        hh0 hh0Var2 = this.c;
        if (!z || hh0Var2.getVisibility() != 0) {
            hh0Var2.J(ll1Var, selectedDate);
        }
        hh0Var2.D(ll1Var);
        ArrayList arrayList2 = hh0Var2.d;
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
                    if (i3 >= ll1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((kl1) ll1Var.d.get(i3)).c.equals(((kl1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((e4b) arrayList.get(i)).a.b;
                        ((c86) arrayList2.get(i3)).n = z2;
                        ((c86) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((e4b) arrayList.get(i)).a.c = true;
                        ((e4b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((e4b) arrayList.get(i)).a.c = false;
                    ((e4b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((e4b) arrayList.get(i4)).a.c = true;
                    ((e4b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        hh0Var.x0.setAlpha(0.0f);
        hh0Var.z0 = 0.0f;
        hh0Var.y0 = false;
        hh0Var.m1 = false;
        hh0Var2.G();
        nl1 nl1Var = this.d;
        if (!z) {
            hh0Var2.d();
            nl1Var.d(selectedDate, true);
        }
        hh0Var2.setHeader(nl1Var);
        hh0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new d4b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        hh0Var.setVisibility(4);
        hh0Var2.setVisibility(0);
        hh0Var.C0 = (byte) 0;
        hh0Var2.C0 = (byte) 0;
        hh0Var.N = false;
        hh0Var2.N = true;
        nl1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        ll1 ll1Var;
        g4b g4bVar = this.r;
        if (g4bVar == null || (ll1Var = g4bVar.d) == null || ll1Var.a == null) {
            return;
        }
        nl1 nl1Var = this.d;
        TextView textView = nl1Var.d;
        hh0 hh0Var = this.b;
        nl1Var.b(hh0Var.getStartDate(), hh0Var.getEndDate());
        TextView textView2 = nl1Var.a;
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
            textView.setPivotY(pm.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        hh0Var.x0.f.setAlpha(1.0f);
        hh0 hh0Var2 = this.c;
        hh0Var2.setHeader(null);
        long selectedDate = hh0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        hh0Var.setVisibility(0);
        hh0Var2.d();
        hh0Var2.setHeader(null);
        hh0Var.setHeader(nl1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new d4b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e4b e4bVar = (e4b) obj;
                e4bVar.a.animate().alpha(1.0f).start();
                e4bVar.a.c = true;
            }
            a.start();
            return;
        }
        hh0Var2.setVisibility(4);
        hh0Var.N = true;
        hh0Var2.N = false;
        hh0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            e4b e4bVar2 = (e4b) obj2;
            e4bVar2.a.setAlpha(1.0f);
            e4bVar2.a.c = true;
        }
    }

    @Override // tue
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(g4b g4bVar) {
    }
}
