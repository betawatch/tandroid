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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class g6b extends FrameLayout implements xsb {
    public final Window a;
    public final zf0 b;
    public final zf0 c;
    public final el1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final bw8 h;
    public final ArrayList n;
    public i6b r;
    public final int s;

    public g6b(Context context, int i, yf0 yf0Var, atb atbVar) {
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
        LinearLayout i2 = nm9.i(context, 1);
        this.h = new bw8(context, (byte) 12);
        el1 el1Var = new el1(getContext(), atbVar);
        this.d = el1Var;
        db9 db9Var = new db9();
        TextView textView = el1Var.d;
        textView.setOnTouchListener(db9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: c6b
            public final /* synthetic */ g6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                g6b g6bVar = this.b;
                switch (b3) {
                    case 0:
                        g6bVar.h(true);
                        break;
                    case 1:
                        g6bVar.c();
                        break;
                    default:
                        g6bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new ar3(getContext(), atbVar);
            zf0 ar3Var = new ar3(getContext(), atbVar);
            this.c = ar3Var;
            ar3Var.u0.E = true;
            zf0Var = ar3Var;
        } else if (i == 2) {
            this.b = new eva(getContext(), atbVar);
            zf0 evaVar = new eva(getContext(), atbVar);
            this.c = evaVar;
            evaVar.u0.E = true;
            zf0Var = evaVar;
        } else if (i == 3) {
            ve0 ve0Var = new ve0(getContext(), null);
            ve0Var.x0 = true;
            ve0Var.y0 = true;
            this.b = ve0Var;
            zf0 t76Var = new t76(getContext(), null);
            this.c = t76Var;
            t76Var.u0.E = true;
            zf0Var = t76Var;
        } else if (i == 4) {
            iva ivaVar = new iva(getContext());
            this.b = ivaVar;
            ivaVar.u0.F = true;
            gi8 gi8Var = new gi8(getContext());
            gi8Var.N1 = -1;
            gi8Var.O1 = new RectF();
            gi8Var.Q1 = gl.M(9.0f);
            gi8Var.R1 = gl.M(13.0f);
            gi8Var.S1 = new String[101];
            gi8Var.U1 = 1.0f;
            gi8Var.V1 = 0;
            gi8Var.W1 = -1;
            gi8Var.X1 = -1;
            for (int i3 = 1; i3 <= 100; i3++) {
                gi8Var.S1[i3] = pp1.n(i3, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            gi8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            gi8Var.i1 = true;
            this.c = gi8Var;
            zf0Var = gi8Var;
        } else if (i != 5) {
            this.b = new t76(getContext(), null);
            zf0 t76Var2 = new t76(getContext(), null);
            this.c = t76Var2;
            t76Var2.u0.E = true;
            zf0Var = t76Var2;
        } else {
            this.b = new s76(getContext(), null);
            zf0 s76Var = new s76(getContext(), null);
            this.c = s76Var;
            s76Var.u0.E = true;
            zf0Var = s76Var;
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
        frameLayout.addView(radialProgressView, vxe.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, vxe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        cub.X(textView2, etb.s5, atbVar);
        this.b.setDateSelectionListener(new ioa(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new db9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: c6b
            public final /* synthetic */ g6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                g6b g6bVar = this.b;
                switch (b32) {
                    case 0:
                        g6bVar.h(true);
                        break;
                    case 1:
                        g6bVar.c();
                        break;
                    default:
                        g6bVar.c.c(false);
                        break;
                }
            }
        });
        zf0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: c6b
            public final /* synthetic */ g6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                g6b g6bVar = this.b;
                switch (b32) {
                    case 0:
                        g6bVar.h(true);
                        break;
                    case 1:
                        g6bVar.c();
                        break;
                    default:
                        g6bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        zf0Var.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, vxe.c(52.0f, -1));
        i2.addView(frameLayout, vxe.c(-2.0f, -1));
        i2.addView(this.h, vxe.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        final e8c e8cVar = new e8c();
        il1 il1Var = zf0Var.h0;
        e8cVar.b = il1Var.l;
        e8cVar.a = il1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        e8cVar.c = this.r.d.b[binarySearch];
        zf0Var2.setVisibility(0);
        zf0Var2.A0 = e8cVar;
        zf0Var.A0 = e8cVar;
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
        zf0Var.q(e8cVar);
        zf0Var2.q(e8cVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d6b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g6b g6bVar = g6b.this;
                zf0 zf0Var3 = g6bVar.b;
                float f6 = zf0Var3.G0;
                il1 il1Var2 = zf0Var3.h0;
                float f7 = il1Var2.l;
                float f8 = il1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - zf0.l1;
                RectF rectF = zf0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                e8c e8cVar2 = e8cVar;
                e8cVar2.e = height;
                e8cVar2.d = (zf0Var3.H0 * e8cVar2.c) - f9;
                e8cVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0 zf0Var4 = g6bVar.c;
                zf0Var4.invalidate();
                zf0Var4.q(e8cVar2);
                zf0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new da4((byte) 1));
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
        i6b i6bVar = this.r;
        if (i6bVar != null && (cl1Var = i6bVar.d) != null && (arrayList = cl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((bl1) this.r.d.d.get(i2)).g < 0 || !etb.d1(((bl1) this.r.d.d.get(i2)).g)) {
                    double h = yn2.h(etb.w0(null, etb.d6, false));
                    i6b i6bVar2 = this.r;
                    i = h < 0.5d ? ((bl1) i6bVar2.d.d.get(i2)).i : ((bl1) i6bVar2.d.d.get(i2)).h;
                } else {
                    i = etb.w0(null, ((bl1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    qm4 qm4Var = ((f6b) arrayList2.get(i2)).a;
                    qm4Var.getClass();
                    qm4Var.r = etb.w0(null, etb.d6, false);
                    qm4Var.w = -1;
                    qm4Var.s = i;
                    qm4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(etb.w0(null, etb.h6, false));
        this.f.setTextColor(etb.w0(null, etb.s5, false));
    }

    public final void e(i6b i6bVar, boolean z) {
        if (i6bVar != null) {
            String str = i6bVar.j;
            el1 el1Var = this.d;
            el1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            zf0 zf0Var = this.b;
            zf0Var.setLandscape(z2);
            ArrayList arrayList = zf0Var.d;
            il1 il1Var = zf0Var.h0;
            zf0 zf0Var2 = this.c;
            zf0Var2.setLandscape(z2);
            this.r = i6bVar;
            boolean z3 = i6bVar.l;
            ArrayList arrayList2 = this.n;
            bw8 bw8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            byte b = 8;
            TextView textView = this.f;
            if (z3 || i6bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = i6bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                bw8Var.removeAllViews();
                arrayList2.clear();
                zf0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            s56 s56Var = zf0Var.u0;
            boolean z4 = i6bVar.n;
            s56Var.a = z4;
            el1Var.c(!z4);
            if (i6bVar.d == null && i6bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(i6bVar);
                zf0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (zf0Var.D(i6bVar.d) && i6bVar.h) {
                il1Var.k = 0.0f;
                il1Var.l = 1.0f;
                il1Var.a.A(true, false, false);
            }
            el1Var.setUseWeekInterval(i6bVar.o);
            zf0Var.u0.setUseWeek(i6bVar.o);
            s56 s56Var2 = zf0Var.u0;
            s56Var2.G = this.r.g != null || this.s == 4;
            zf0Var2.u0.G = false;
            s56Var2.setEnabled(s56Var2.G);
            s56 s56Var3 = zf0Var2.u0;
            s56Var3.setEnabled(s56Var3.G);
            int size = arrayList.size();
            bw8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    r76 r76Var = (r76) arrayList.get(i);
                    f6b f6bVar = new f6b(this, i);
                    f6bVar.b = r76Var;
                    String str3 = r76Var.a.d;
                    qm4 qm4Var = f6bVar.a;
                    qm4Var.setText(str3);
                    qm4Var.a(r76Var.n, false);
                    qm4Var.setOnTouchListener(new db9());
                    qm4Var.setOnClickListener(new f29(f6bVar, r76Var, (byte) 24));
                    qm4Var.setOnLongClickListener(new v0(f6bVar, r76Var, b));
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
                e8c e8cVar = new e8c();
                zf0Var.A0 = e8cVar;
                e8cVar.f = 0.0f;
                ofFloat.addUpdateListener(new nia(this, (byte) 13));
                ofFloat.addListener(new e6b(this, (byte) 2));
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
                        boolean z2 = ((f6b) arrayList.get(i)).a.b;
                        ((r76) arrayList2.get(i3)).n = z2;
                        ((r76) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((f6b) arrayList.get(i)).a.c = true;
                        ((f6b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((f6b) arrayList.get(i)).a.c = false;
                    ((f6b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((f6b) arrayList.get(i4)).a.c = true;
                    ((f6b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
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
            a.addListener(new e6b(this, objArr2 == true ? 1 : 0));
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
        i6b i6bVar = this.r;
        if (i6bVar == null || (cl1Var = i6bVar.d) == null || cl1Var.a == null) {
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
            a.addListener(new e6b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f6b f6bVar = (f6b) obj;
                f6bVar.a.animate().alpha(1.0f).start();
                f6bVar.a.c = true;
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
            f6b f6bVar2 = (f6b) obj2;
            f6bVar2.a.setAlpha(1.0f);
            f6bVar2.a.c = true;
        }
    }

    @Override // xsb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(i6b i6bVar) {
    }
}
