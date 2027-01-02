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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class gza extends FrameLayout implements xue {
    public final Window a;
    public final gh0 b;
    public final gh0 c;
    public final gl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final eg8 h;
    public final ArrayList n;
    public hza r;
    public final int s;

    public gza(Context context, int i, fh0 fh0Var, ave aveVar) {
        super(context);
        gh0 gh0Var;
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
        LinearLayout j = s98.j(context, 1);
        this.h = new eg8(context, (byte) 17);
        gl1 gl1Var = new gl1(getContext(), aveVar);
        this.d = gl1Var;
        j79 j79Var = new j79();
        TextView textView = gl1Var.d;
        textView.setOnTouchListener(j79Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: cza
            public final /* synthetic */ gza b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                gza gzaVar = this.b;
                switch (b3) {
                    case 0:
                        gzaVar.h(true);
                        break;
                    case 1:
                        gzaVar.c();
                        break;
                    default:
                        gzaVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new jq3(getContext(), aveVar);
            gh0 jq3Var = new jq3(getContext(), aveVar);
            this.c = jq3Var;
            jq3Var.x0.H = true;
            gh0Var = jq3Var;
        } else if (i == 2) {
            this.b = new ooa(getContext(), aveVar);
            gh0 ooaVar = new ooa(getContext(), aveVar);
            this.c = ooaVar;
            ooaVar.x0.H = true;
            gh0Var = ooaVar;
        } else if (i == 3) {
            dg0 dg0Var = new dg0(getContext(), null);
            dg0Var.A0 = true;
            dg0Var.B0 = true;
            this.b = dg0Var;
            gh0 a66Var = new a66(getContext(), null);
            this.c = a66Var;
            a66Var.x0.H = true;
            gh0Var = a66Var;
        } else if (i == 4) {
            soa soaVar = new soa(getContext());
            this.b = soaVar;
            soaVar.x0.I = true;
            hg8 hg8Var = new hg8(getContext());
            hg8Var.Q1 = -1;
            hg8Var.R1 = new RectF();
            hg8Var.T1 = pm.M(9.0f);
            hg8Var.U1 = pm.M(13.0f);
            hg8Var.V1 = new String[101];
            hg8Var.X1 = 1.0f;
            hg8Var.Y1 = 0;
            hg8Var.Z1 = -1;
            hg8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                hg8Var.V1[i2] = op1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            hg8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            hg8Var.l1 = true;
            this.c = hg8Var;
            gh0Var = hg8Var;
        } else if (i != 5) {
            this.b = new a66(getContext(), null);
            gh0 a66Var2 = new a66(getContext(), null);
            this.c = a66Var2;
            a66Var2.x0.H = true;
            gh0Var = a66Var2;
        } else {
            this.b = new y56(getContext(), null);
            gh0 y56Var = new y56(getContext(), null);
            this.c = y56Var;
            y56Var.x0.H = true;
            gh0Var = y56Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = fh0Var;
        gh0Var.a = fh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(gh0Var);
        frameLayout.addView(gh0Var.x0, -2, -2);
        frameLayout.addView(radialProgressView, f2i.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, f2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        fwe.X(textView2, eve.m5, aveVar);
        this.b.setDateSelectionListener(new mr9(this, (byte) 23));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new j79());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: cza
            public final /* synthetic */ gza b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                gza gzaVar = this.b;
                switch (b32) {
                    case 0:
                        gzaVar.h(true);
                        break;
                    case 1:
                        gzaVar.c();
                        break;
                    default:
                        gzaVar.c.c(false);
                        break;
                }
            }
        });
        gh0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: cza
            public final /* synthetic */ gza b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                gza gzaVar = this.b;
                switch (b32) {
                    case 0:
                        gzaVar.h(true);
                        break;
                    case 1:
                        gzaVar.c();
                        break;
                    default:
                        gzaVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        gh0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, f2i.c(52.0f, -1));
        j.addView(frameLayout, f2i.c(-2.0f, -1));
        j.addView(this.h, f2i.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        gh0 gh0Var = this.b;
        gh0Var.N = false;
        gh0 gh0Var2 = this.c;
        gh0Var2.N = false;
        gh0Var.C0 = (byte) 2;
        gh0Var2.C0 = (byte) 1;
        final y9f y9fVar = new y9f();
        kl1 kl1Var = gh0Var.k0;
        y9fVar.b = kl1Var.l;
        y9fVar.a = kl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        y9fVar.c = this.r.d.b[binarySearch];
        gh0Var2.setVisibility(0);
        gh0Var2.D0 = y9fVar;
        gh0Var.D0 = y9fVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((dl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((dl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((dl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((dl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = gh0Var.x;
        final float f3 = (f - f2) / (gh0Var.w - f2);
        gh0Var.q(y9fVar);
        gh0Var2.q(y9fVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dza
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                gza gzaVar = gza.this;
                gh0 gh0Var3 = gzaVar.b;
                float f6 = gh0Var3.J0;
                kl1 kl1Var2 = gh0Var3.k0;
                float f7 = kl1Var2.l;
                float f8 = kl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - gh0.o1;
                RectF rectF = gh0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                y9f y9fVar2 = y9fVar;
                y9fVar2.e = height;
                y9fVar2.d = (gh0Var3.K0 * y9fVar2.c) - f9;
                y9fVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh0 gh0Var4 = gzaVar.c;
                gh0Var4.invalidate();
                gh0Var4.q(y9fVar2);
                gh0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new x84((byte) 1));
        return ofFloat;
    }

    public final void d() {
        el1 el1Var;
        ArrayList arrayList;
        int i;
        gh0 gh0Var = this.b;
        gh0Var.G();
        gh0Var.invalidate();
        gh0 gh0Var2 = this.c;
        gh0Var2.G();
        gh0Var2.invalidate();
        gl1 gl1Var = this.d;
        gl1Var.a();
        gl1Var.invalidate();
        hza hzaVar = this.r;
        if (hzaVar != null && (el1Var = hzaVar.d) != null && (arrayList = el1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((dl1) this.r.d.d.get(i2)).g < 0 || !eve.e1(((dl1) this.r.d.d.get(i2)).g)) {
                    double h = im2.h(eve.v0(null, eve.X5, false));
                    hza hzaVar2 = this.r;
                    i = h < 0.5d ? ((dl1) hzaVar2.d.d.get(i2)).i : ((dl1) hzaVar2.d.d.get(i2)).h;
                } else {
                    i = eve.v0(null, ((dl1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    el4 el4Var = ((fza) arrayList2.get(i2)).a;
                    el4Var.getClass();
                    el4Var.r = eve.v0(null, eve.X5, false);
                    el4Var.w = -1;
                    el4Var.s = i;
                    el4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(eve.v0(null, eve.b6, false));
        this.f.setTextColor(eve.v0(null, eve.m5, false));
    }

    public final void e(hza hzaVar, boolean z) {
        if (hzaVar != null) {
            String str = hzaVar.j;
            gl1 gl1Var = this.d;
            gl1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            gh0 gh0Var = this.b;
            gh0Var.setLandscape(z2);
            ArrayList arrayList = gh0Var.d;
            kl1 kl1Var = gh0Var.k0;
            gh0 gh0Var2 = this.c;
            gh0Var2.setLandscape(z2);
            this.r = hzaVar;
            boolean z3 = hzaVar.l;
            ArrayList arrayList2 = this.n;
            eg8 eg8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || hzaVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = hzaVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                eg8Var.removeAllViews();
                arrayList2.clear();
                gh0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            z36 z36Var = gh0Var.x0;
            boolean z4 = hzaVar.n;
            z36Var.a = z4;
            gl1Var.c(!z4);
            if (hzaVar.d == null && hzaVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(hzaVar);
                gh0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (gh0Var.D(hzaVar.d) && hzaVar.h) {
                kl1Var.k = 0.0f;
                kl1Var.l = 1.0f;
                kl1Var.a.A(true, false, false);
            }
            gl1Var.setUseWeekInterval(hzaVar.o);
            gh0Var.x0.setUseWeek(hzaVar.o);
            z36 z36Var2 = gh0Var.x0;
            z36Var2.J = this.r.g != null || this.s == 4;
            gh0Var2.x0.J = false;
            z36Var2.setEnabled(z36Var2.J);
            z36 z36Var3 = gh0Var2.x0;
            z36Var3.setEnabled(z36Var3.J);
            int size = arrayList.size();
            eg8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    x56 x56Var = (x56) arrayList.get(i);
                    fza fzaVar = new fza(this, i);
                    fzaVar.b = x56Var;
                    String str3 = x56Var.a.d;
                    el4 el4Var = fzaVar.a;
                    el4Var.setText(str3);
                    el4Var.a(x56Var.n, false);
                    el4Var.setOnTouchListener(new j79());
                    el4Var.setOnClickListener(new pr8(fzaVar, x56Var, (byte) 24));
                    el4Var.setOnLongClickListener(new u0(fzaVar, x56Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                gh0Var.w0 = Arrays.binarySearch(gh0Var.l0.a, j);
                gh0Var.y0 = true;
                gh0Var.x0.setVisibility(0);
                gh0Var.z0 = 1.0f;
                gh0Var.x((gh0Var.K0 * kl1Var.k) - gh0.o1);
                try {
                    gh0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                gh0Var.invalidate();
            }
            d();
            if (z) {
                gh0Var.C0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                y9f y9fVar = new y9f();
                gh0Var.D0 = y9fVar;
                y9fVar.f = 0.0f;
                ofFloat.addUpdateListener(new vx9(this, (byte) 23));
                ofFloat.addListener(new eza(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        gh0 gh0Var = this.b;
        long selectedDate = gh0Var.getSelectedDate();
        el1 el1Var = this.r.e;
        gh0 gh0Var2 = this.c;
        if (!z || gh0Var2.getVisibility() != 0) {
            gh0Var2.J(el1Var, selectedDate);
        }
        gh0Var2.D(el1Var);
        ArrayList arrayList2 = gh0Var2.d;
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
                    if (i3 >= el1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((dl1) el1Var.d.get(i3)).c.equals(((dl1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((fza) arrayList.get(i)).a.b;
                        ((x56) arrayList2.get(i3)).n = z2;
                        ((x56) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((fza) arrayList.get(i)).a.c = true;
                        ((fza) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((fza) arrayList.get(i)).a.c = false;
                    ((fza) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((fza) arrayList.get(i4)).a.c = true;
                    ((fza) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        gh0Var.x0.setAlpha(0.0f);
        gh0Var.z0 = 0.0f;
        gh0Var.y0 = false;
        gh0Var.m1 = false;
        gh0Var2.G();
        gl1 gl1Var = this.d;
        if (!z) {
            gh0Var2.d();
            gl1Var.d(selectedDate, true);
        }
        gh0Var2.setHeader(gl1Var);
        gh0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new eza(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        gh0Var.setVisibility(4);
        gh0Var2.setVisibility(0);
        gh0Var.C0 = (byte) 0;
        gh0Var2.C0 = (byte) 0;
        gh0Var.N = false;
        gh0Var2.N = true;
        gl1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        el1 el1Var;
        hza hzaVar = this.r;
        if (hzaVar == null || (el1Var = hzaVar.d) == null || el1Var.a == null) {
            return;
        }
        gl1 gl1Var = this.d;
        TextView textView = gl1Var.d;
        gh0 gh0Var = this.b;
        gl1Var.b(gh0Var.getStartDate(), gh0Var.getEndDate());
        TextView textView2 = gl1Var.a;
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
        gh0Var.x0.f.setAlpha(1.0f);
        gh0 gh0Var2 = this.c;
        gh0Var2.setHeader(null);
        long selectedDate = gh0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        gh0Var.setVisibility(0);
        gh0Var2.d();
        gh0Var2.setHeader(null);
        gh0Var.setHeader(gl1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new eza(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fza fzaVar = (fza) obj;
                fzaVar.a.animate().alpha(1.0f).start();
                fzaVar.a.c = true;
            }
            a.start();
            return;
        }
        gh0Var2.setVisibility(4);
        gh0Var.N = true;
        gh0Var2.N = false;
        gh0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            fza fzaVar2 = (fza) obj2;
            fzaVar2.a.setAlpha(1.0f);
            fzaVar2.a.c = true;
        }
    }

    @Override // xue
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(hza hzaVar) {
    }
}
