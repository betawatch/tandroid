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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class f6b extends FrameLayout implements vsb {
    public final Window a;
    public final zf0 b;
    public final zf0 c;
    public final el1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final aw8 h;
    public final ArrayList n;
    public h6b r;
    public final int s;

    public f6b(Context context, int i, yf0 yf0Var, ysb ysbVar) {
        super(context);
        zf0 zf0Var;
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
        LinearLayout i2 = mm9.i(context, 1);
        byte b3 = 12;
        this.h = new aw8(context, (byte) 12);
        el1 el1Var = new el1(getContext(), ysbVar);
        this.d = el1Var;
        cb9 cb9Var = new cb9();
        TextView textView = el1Var.d;
        textView.setOnTouchListener(cb9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: b6b
            public final /* synthetic */ f6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                f6b f6bVar = this.b;
                switch (b4) {
                    case 0:
                        f6bVar.h(true);
                        break;
                    case 1:
                        f6bVar.c();
                        break;
                    default:
                        f6bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b4 = 2;
        if (i == 1) {
            this.b = new br3(getContext(), ysbVar);
            zf0 br3Var = new br3(getContext(), ysbVar);
            this.c = br3Var;
            br3Var.u0.E = true;
            zf0Var = br3Var;
        } else if (i == 2) {
            this.b = new dva(getContext(), ysbVar);
            zf0 dvaVar = new dva(getContext(), ysbVar);
            this.c = dvaVar;
            dvaVar.u0.E = true;
            zf0Var = dvaVar;
        } else if (i == 3) {
            ve0 ve0Var = new ve0(getContext(), null);
            ve0Var.x0 = true;
            ve0Var.y0 = true;
            this.b = ve0Var;
            zf0 u76Var = new u76(getContext(), null);
            this.c = u76Var;
            u76Var.u0.E = true;
            zf0Var = u76Var;
        } else if (i == 4) {
            hva hvaVar = new hva(getContext());
            this.b = hvaVar;
            hvaVar.u0.F = true;
            fi8 fi8Var = new fi8(getContext());
            fi8Var.N1 = -1;
            fi8Var.O1 = new RectF();
            fi8Var.Q1 = gl.M(9.0f);
            fi8Var.R1 = gl.M(13.0f);
            fi8Var.S1 = new String[101];
            fi8Var.U1 = 1.0f;
            fi8Var.V1 = 0;
            fi8Var.W1 = -1;
            fi8Var.X1 = -1;
            for (int i3 = 1; i3 <= 100; i3++) {
                fi8Var.S1[i3] = pp1.n(i3, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            fi8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            fi8Var.i1 = true;
            this.c = fi8Var;
            zf0Var = fi8Var;
        } else if (i != 5) {
            this.b = new u76(getContext(), null);
            zf0 u76Var2 = new u76(getContext(), null);
            this.c = u76Var2;
            u76Var2.u0.E = true;
            zf0Var = u76Var2;
        } else {
            this.b = new t76(getContext(), null);
            zf0 t76Var = new t76(getContext(), null);
            this.c = t76Var;
            t76Var.u0.E = true;
            zf0Var = t76Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = yf0Var;
        zf0Var.a = yf0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(zf0Var);
        frameLayout.addView(zf0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, uxe.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, uxe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        aub.X(textView2, ctb.s5, ysbVar);
        this.b.setDateSelectionListener(new cla(this, b3));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new cb9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: b6b
            public final /* synthetic */ f6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b2;
                f6b f6bVar = this.b;
                switch (b42) {
                    case 0:
                        f6bVar.h(true);
                        break;
                    case 1:
                        f6bVar.c();
                        break;
                    default:
                        f6bVar.c.c(false);
                        break;
                }
            }
        });
        zf0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: b6b
            public final /* synthetic */ f6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                f6b f6bVar = this.b;
                switch (b42) {
                    case 0:
                        f6bVar.h(true);
                        break;
                    case 1:
                        f6bVar.c();
                        break;
                    default:
                        f6bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        zf0Var.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, uxe.c(52.0f, -1));
        i2.addView(frameLayout, uxe.c(-2.0f, -1));
        i2.addView(this.h, uxe.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        zf0 zf0Var = this.b;
        zf0Var.K = false;
        zf0 zf0Var2 = this.c;
        zf0Var2.K = false;
        zf0Var.z0 = (byte) 2;
        zf0Var2.z0 = (byte) 1;
        final c8c c8cVar = new c8c();
        il1 il1Var = zf0Var.h0;
        c8cVar.b = il1Var.l;
        c8cVar.a = il1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        c8cVar.c = this.r.d.b[binarySearch];
        zf0Var2.setVisibility(0);
        zf0Var2.A0 = c8cVar;
        zf0Var.A0 = c8cVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((bl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((bl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((bl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((bl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = zf0Var.x;
        final float f3 = (f - f2) / (zf0Var.w - f2);
        zf0Var.q(c8cVar);
        zf0Var2.q(c8cVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c6b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f6b f6bVar = f6b.this;
                zf0 zf0Var3 = f6bVar.b;
                float f6 = zf0Var3.G0;
                il1 il1Var2 = zf0Var3.h0;
                float f7 = il1Var2.l;
                float f8 = il1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - zf0.l1;
                RectF rectF = zf0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                c8c c8cVar2 = c8cVar;
                c8cVar2.e = height;
                c8cVar2.d = (zf0Var3.H0 * c8cVar2.c) - f9;
                c8cVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0 zf0Var4 = f6bVar.c;
                zf0Var4.invalidate();
                zf0Var4.q(c8cVar2);
                zf0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new ea4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        cl1 cl1Var;
        ArrayList arrayList;
        int i;
        zf0 zf0Var = this.b;
        zf0Var.G();
        zf0Var.invalidate();
        zf0 zf0Var2 = this.c;
        zf0Var2.G();
        zf0Var2.invalidate();
        el1 el1Var = this.d;
        el1Var.a();
        el1Var.invalidate();
        h6b h6bVar = this.r;
        if (h6bVar != null && (cl1Var = h6bVar.d) != null && (arrayList = cl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((bl1) this.r.d.d.get(i2)).g < 0 || !ctb.d1(((bl1) this.r.d.d.get(i2)).g)) {
                    double h = yn2.h(ctb.w0(null, ctb.d6, false));
                    h6b h6bVar2 = this.r;
                    i = h < 0.5d ? ((bl1) h6bVar2.d.d.get(i2)).i : ((bl1) h6bVar2.d.d.get(i2)).h;
                } else {
                    i = ctb.w0(null, ((bl1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    rm4 rm4Var = ((e6b) arrayList2.get(i2)).a;
                    rm4Var.getClass();
                    rm4Var.r = ctb.w0(null, ctb.d6, false);
                    rm4Var.w = -1;
                    rm4Var.s = i;
                    rm4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(ctb.w0(null, ctb.h6, false));
        this.f.setTextColor(ctb.w0(null, ctb.s5, false));
    }

    public final void e(h6b h6bVar, boolean z) {
        if (h6bVar != null) {
            String str = h6bVar.j;
            el1 el1Var = this.d;
            el1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            zf0 zf0Var = this.b;
            zf0Var.setLandscape(z2);
            ArrayList arrayList = zf0Var.d;
            il1 il1Var = zf0Var.h0;
            zf0 zf0Var2 = this.c;
            zf0Var2.setLandscape(z2);
            this.r = h6bVar;
            boolean z3 = h6bVar.l;
            ArrayList arrayList2 = this.n;
            aw8 aw8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            byte b = 8;
            TextView textView = this.f;
            if (z3 || h6bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = h6bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                aw8Var.removeAllViews();
                arrayList2.clear();
                zf0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            t56 t56Var = zf0Var.u0;
            boolean z4 = h6bVar.n;
            t56Var.a = z4;
            el1Var.c(!z4);
            if (h6bVar.d == null && h6bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(h6bVar);
                zf0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (zf0Var.D(h6bVar.d) && h6bVar.h) {
                il1Var.k = 0.0f;
                il1Var.l = 1.0f;
                il1Var.a.A(true, false, false);
            }
            el1Var.setUseWeekInterval(h6bVar.o);
            zf0Var.u0.setUseWeek(h6bVar.o);
            t56 t56Var2 = zf0Var.u0;
            t56Var2.G = this.r.g != null || this.s == 4;
            zf0Var2.u0.G = false;
            t56Var2.setEnabled(t56Var2.G);
            t56 t56Var3 = zf0Var2.u0;
            t56Var3.setEnabled(t56Var3.G);
            int size = arrayList.size();
            aw8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    s76 s76Var = (s76) arrayList.get(i);
                    e6b e6bVar = new e6b(this, i);
                    e6bVar.b = s76Var;
                    String str3 = s76Var.a.d;
                    rm4 rm4Var = e6bVar.a;
                    rm4Var.setText(str3);
                    rm4Var.a(s76Var.n, false);
                    rm4Var.setOnTouchListener(new cb9());
                    rm4Var.setOnClickListener(new e29(e6bVar, s76Var, (byte) 24));
                    rm4Var.setOnLongClickListener(new v0(e6bVar, s76Var, b));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                zf0Var.t0 = Arrays.binarySearch(zf0Var.i0.a, j);
                zf0Var.v0 = true;
                zf0Var.u0.setVisibility(0);
                zf0Var.w0 = 1.0f;
                zf0Var.x((zf0Var.H0 * il1Var.k) - zf0.l1);
                try {
                    zf0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                zf0Var.invalidate();
            }
            d();
            if (z) {
                zf0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                c8c c8cVar = new c8c();
                zf0Var.A0 = c8cVar;
                c8cVar.f = 0.0f;
                ofFloat.addUpdateListener(new mia(this, (byte) 13));
                ofFloat.addListener(new d6b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        zf0 zf0Var = this.b;
        long selectedDate = zf0Var.getSelectedDate();
        cl1 cl1Var = this.r.e;
        zf0 zf0Var2 = this.c;
        if (!z || zf0Var2.getVisibility() != 0) {
            zf0Var2.J(cl1Var, selectedDate);
        }
        zf0Var2.D(cl1Var);
        ArrayList arrayList2 = zf0Var2.d;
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
                    if (i3 >= cl1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((bl1) cl1Var.d.get(i3)).c.equals(((bl1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((e6b) arrayList.get(i)).a.b;
                        ((s76) arrayList2.get(i3)).n = z2;
                        ((s76) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((e6b) arrayList.get(i)).a.c = true;
                        ((e6b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((e6b) arrayList.get(i)).a.c = false;
                    ((e6b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((e6b) arrayList.get(i4)).a.c = true;
                    ((e6b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        zf0Var.u0.setAlpha(0.0f);
        zf0Var.w0 = 0.0f;
        zf0Var.v0 = false;
        zf0Var.j1 = false;
        zf0Var2.G();
        el1 el1Var = this.d;
        if (!z) {
            zf0Var2.d();
            el1Var.d(selectedDate, true);
        }
        zf0Var2.setHeader(el1Var);
        zf0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new d6b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        zf0Var.setVisibility(4);
        zf0Var2.setVisibility(0);
        zf0Var.z0 = (byte) 0;
        zf0Var2.z0 = (byte) 0;
        zf0Var.K = false;
        zf0Var2.K = true;
        el1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        cl1 cl1Var;
        h6b h6bVar = this.r;
        if (h6bVar == null || (cl1Var = h6bVar.d) == null || cl1Var.a == null) {
            return;
        }
        el1 el1Var = this.d;
        TextView textView = el1Var.d;
        zf0 zf0Var = this.b;
        el1Var.b(zf0Var.getStartDate(), zf0Var.getEndDate());
        TextView textView2 = el1Var.a;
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
            textView.setPivotY(gl.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        zf0Var.u0.f.setAlpha(1.0f);
        zf0 zf0Var2 = this.c;
        zf0Var2.setHeader(null);
        long selectedDate = zf0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        zf0Var.setVisibility(0);
        zf0Var2.d();
        zf0Var2.setHeader(null);
        zf0Var.setHeader(el1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new d6b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e6b e6bVar = (e6b) obj;
                e6bVar.a.animate().alpha(1.0f).start();
                e6bVar.a.c = true;
            }
            a.start();
            return;
        }
        zf0Var2.setVisibility(4);
        zf0Var.K = true;
        zf0Var2.K = false;
        zf0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            e6b e6bVar2 = (e6b) obj2;
            e6bVar2.a.setAlpha(1.0f);
            e6bVar2.a.c = true;
        }
    }

    @Override // vsb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(h6b h6bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
