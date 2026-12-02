// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b72 extends ViewGroup {
    public long E;
    public a72 F;
    public z62 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final y62 O;
    public int P;
    public final /* synthetic */ c72 Q;
    public final rl1 a;
    public final ArrayList b;
    public final HashMap c;
    public HashMap d;
    public ArrayList e;
    public HashMap f;
    public ArrayList h;
    public final int n;
    public final int r;
    public int s;
    public float w;
    public float x;
    public boolean[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b72(c72 c72Var, Context context) {
        super(context);
        this.Q = c72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = gl.M(16.0f);
        this.r = gl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new y62(this);
        this.P = 0;
        setWillNotDraw(false);
        rl1 rl1Var = new rl1(c72Var.J, context, true);
        this.a = rl1Var;
        rl1Var.setCustomText(ue6.M0(2131753945, null));
        addView(rl1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.e0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((a72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    rr6 rr6Var = (rr6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(rr6Var)) {
                        Object obj = hashMap.get(rr6Var);
                        this.f.put(obj, rr6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == rr6Var) {
                                    Object key = entry.getKey();
                                    this.f.put(key, value);
                                    this.h.add(key);
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < this.e.size()) {
                                        Map.Entry entry2 = (Map.Entry) this.e.get(i4);
                                        Object value2 = entry2.getValue();
                                        if ((value2 instanceof rr6) && (str = ((rr6) value2).I) != null && rr6Var != null && str.equals(rr6Var.I)) {
                                            Object key2 = entry2.getKey();
                                            this.f.put(key2, value2);
                                            this.h.add(key2);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final PointF b() {
        c72 c72Var = this.Q;
        z62 z62Var = c72Var.V;
        PointF pointF = this.L;
        if (z62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (c72Var.W) {
            RectF e = z62Var.e(z62Var.c());
            RectF e2 = c72Var.V.e(1.0f);
            pointF.x = gl.S1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = gl.S1((e.height() / 2.0f) + c72Var.V.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = z62Var.e(z62Var.c());
        RectF e4 = c72Var.V.e(1.0f);
        pointF.x = gl.S1((e3.width() / 2.0f) + e4.left, c72Var.P - ((c72Var.S - 0.5f) * c72Var.T), this.H);
        pointF.y = gl.S1((e3.height() / 2.0f) + c72Var.V.a.a + e4.top, (c72Var.Q - ((c72Var.R - 0.5f) * c72Var.U)) + c72Var.b0, this.H);
        return pointF;
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ArrayList arrayList2 = ((a72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                z62 z62Var = (z62) arrayList2.get(i2);
                lua luaVar = z62Var.s;
                if (luaVar != null) {
                    luaVar.b(z62Var.O.z);
                    z62Var.s = null;
                }
            }
            i++;
        }
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        int size = this.h.size();
        int i3 = size - 1;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) this.h.get(i4);
            num.getClass();
            arrayList3.add((rr6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                a72 a72Var = new a72(this);
                a72Var.b(new w62(this.Q, arrayList3), false);
                arrayList.add(a72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((a72) arrayList.get(i)).a() + f;
            float f2 = this.w;
            zArr[i] = (f >= f2 && f <= this.x) || (a >= f2 && a <= this.x) || (f <= f2 && a >= this.x);
            i++;
            f = a;
        }
        return zArr;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final int e() {
        int i = this.n + this.r;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = (int) (((a72) arrayList.get(i2)).a() + i);
        }
        rl1 rl1Var = this.a;
        if (rl1Var.getMeasuredHeight() <= 0) {
            rl1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, TLObject.FLAG_30), -2147473649);
        }
        return rl1Var.getMeasuredHeight() + i;
    }

    public final void f(a72 a72Var, rr6 rr6Var, int i) {
        ArrayList arrayList = (ArrayList) a72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), rr6Var);
        if (((ArrayList) a72Var.k.f).size() == 11) {
            rr6 rr6Var2 = (rr6) ((ArrayList) a72Var.k.f).get(10);
            ((ArrayList) a72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(a72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                a72 a72Var2 = i2 == arrayList2.size() ? null : (a72) arrayList2.get(i2);
                if (a72Var2 == null) {
                    a72 a72Var3 = new a72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rr6Var2);
                    a72Var3.b(new w62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(a72Var2, rr6Var2, 0);
                }
            }
        }
        a72Var.b(a72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            a72 a72Var = (a72) arrayList.get(i2);
            float a = a72Var.a();
            a72Var.a = f;
            a72Var.b = i;
            f += a;
            i += ((ArrayList) a72Var.k.f).size();
        }
    }

    public final void h() {
        c72 c72Var = this.Q;
        ValueAnimator valueAnimator = c72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        c72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        c72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new x62(this, (byte) 0));
        c72Var.a0.addListener(new n81((Object) this, (byte) 19));
        c72Var.a0.setDuration(200L);
        c72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        f62 f62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = f62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = u62Var.f;
                    boolean z3 = u62Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    nc8 nc8Var = (nc8) childAt;
                    if (j22Var.Z1 != 0 || j22Var.I0) {
                        nc8Var.getCheckBox().setVisibility(8);
                    }
                    rr6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        nc8Var.e(t0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, S == u62Var.b() - 1, j22Var.o1);
                        if ((j22Var.k1 instanceof ov1) && j22Var.X2) {
                            nc8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            nc8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.d.m1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int e = e();
        j22 j22Var = this.Q.d;
        int d = m00.d(45.0f, j22Var.h0 - j22Var.N0(), e);
        if (this.s != d) {
            this.s = d;
            requestLayout();
        }
        super.invalidate();
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a72 a72Var = (a72) arrayList.get(i);
            if (((ArrayList) a72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) a72Var.k.f).size();
                a72 a72Var2 = (a72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) a72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((rr6) ((ArrayList) a72Var2.k.f).remove(0));
                }
                ((ArrayList) a72Var.k.f).addAll(arrayList2);
                a72Var.b(a72Var.k, true);
                a72Var2.b(a72Var2.k, true);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        float groupHeightUnit;
        float f2;
        z62 z62Var;
        float f3 = this.n;
        c72 c72Var = this.Q;
        int computeVerticalScrollOffset = c72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - c72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - c72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            a72 a72Var = (a72) arrayList2.get(i4);
            float a = a72Var.a();
            a72Var.a = f4;
            a72Var.b = i5;
            float f5 = this.w;
            if (f4 < f5 || f4 > this.x) {
                float f6 = f4 + a;
                if ((f6 < f5 || f6 > this.x) && (f4 > f5 || f6 < this.x)) {
                    f = a;
                    arrayList = arrayList2;
                    i = size;
                    i2 = i4;
                    i3 = i5;
                    canvas.translate(0.0f, f);
                    f4 += f;
                    i5 = ((ArrayList) a72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = a72Var.h;
            int i6 = a72Var.l;
            y67 y67Var = a72Var.x;
            b72 b72Var = a72Var.z;
            arrayList = arrayList2;
            float interpolation = a72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - a72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            c72 c72Var2 = b72Var.Q;
            groupHeightUnit = c72Var2.getGroupHeightUnit();
            float previewScale = c72Var2.getPreviewScale() * gl.S1(a72Var.f, a72Var.d, interpolation) * b72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = c72Var2.getPreviewScale() * gl.S1(a72Var.g, a72Var.e, interpolation) * groupHeightUnit;
            if (y67Var != null) {
                f2 = 2.0f;
                a72Var.p = 0.0f;
                float width = b72Var.getWidth();
                float f7 = i6;
                a72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                a72Var.o = (Math.max(f7, previewScale) + b72Var.getWidth()) / 2.0f;
                a72Var.q = Math.max(i6 << 1, previewScale2);
                a72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                y67Var.setBounds((int) a72Var.n, (int) a72Var.p, (int) a72Var.o, (int) a72Var.q);
                y67Var.setAlpha((int) ((a72Var.d <= 0.0f ? 1.0f - interpolation : a72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                y67Var.d(canvas, a72Var.y, null);
                a72Var.p += f7;
                a72Var.n += f7;
                a72Var.q -= f7;
                a72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            a72Var.r = a72Var.o - a72Var.n;
            a72Var.s = a72Var.q - a72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                z62 z62Var2 = (z62) arrayList3.get(i7);
                if (z62Var2 != null && (((z62Var = c72Var2.V) == null || z62Var.b != z62Var2.b) && z62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = a72Var.w;
            RectF rectF = a72Var.t;
            long j = a72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (a72Var.u == null || a72Var.v != j) {
                    a72Var.v = j;
                    a72Var.u = new upb(m4b.b1(false, ue6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o());
                }
                float M = gl.M(28.0f) + a72Var.u.c;
                float M2 = gl.M(32.0f);
                float f8 = a72Var.n;
                float f9 = a72Var.r;
                float f10 = f2;
                float z3 = pp1.z(f9, M, f10, f8);
                i = size;
                float f11 = a72Var.p;
                i2 = i4;
                float f12 = a72Var.s;
                i3 = i5;
                rectF.set(z3, pp1.z(f12, M2, f10, f11), nf4.e(f9, M, f10, f8), nf4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                upb upbVar = a72Var.u;
                float M3 = gl.M(14.0f) + (((a72Var.r / f10) + a72Var.n) - (M / f10));
                float f14 = a72Var.p + (a72Var.s / f10);
                f = a;
                upbVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) a72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        rl1 rl1Var = this.a;
        rl1Var.j0(f4, rl1Var.getMeasuredHeight());
        if (rl1Var.R()) {
            rl1Var.G(canvas, true);
            rl1Var.J(canvas, true);
        }
        rl1Var.draw(canvas);
        canvas.restore();
        if (c72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (c72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        rl1 rl1Var = this.a;
        rl1Var.layout(0, 0, rl1Var.getMeasuredWidth(), rl1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            j22 j22Var = this.Q.d;
            this.s = m00.d(45.0f, j22Var.h0 - j22Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05da  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a72 a72Var;
        z62 z62Var;
        float f;
        a72 a72Var2;
        z62 z62Var2;
        int action;
        boolean z;
        int i;
        z62 z62Var3;
        int i2;
        ov1 ov1Var;
        z62 z62Var4;
        w62 w62Var;
        ArrayList arrayList;
        z62 z62Var5;
        ValueAnimator valueAnimator;
        w62 w62Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        c72 c72Var = this.Q;
        j22 j22Var = c72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                a72Var = null;
                break;
            }
            a72Var = (a72) arrayList2.get(i6);
            float a = a72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (a72Var != null) {
            ArrayList arrayList3 = a72Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                z62Var = (z62) arrayList3.get(i7);
                if (z62Var != null && z62Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        z62Var = null;
        z62 z62Var6 = c72Var.V;
        if (z62Var6 != null) {
            RectF e = z62Var6.e(z62Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            a72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                a72 a72Var3 = (a72) arrayList2.get(i8);
                float a2 = a72Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            a72Var2 = a72Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (a72Var2 != null) {
                ArrayList arrayList4 = a72Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                z62Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    z62 z62Var7 = (z62) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (z62Var7 == null || z62Var7 == c72Var.V) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) a72Var2.k.f).contains(z62Var7.b)) {
                            RectF b2 = z62Var7.b();
                            int i11 = z62Var7.i;
                            if ((i11 & 4) > 0) {
                                i5 = i11;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i5 = i11;
                                f2 = 0.0f;
                            }
                            if ((i5 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i5 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((z62Var7.i & 8) > 0) {
                                b2.bottom = a72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    z62Var2 = z62Var7;
                                }
                                i10 = i4 + 1;
                                arrayList4 = arrayList5;
                                size3 = i3;
                            }
                        }
                    }
                    i4 = i10;
                    i10 = i4 + 1;
                    arrayList4 = arrayList5;
                    size3 = i3;
                }
                action = motionEvent.getAction();
                p1 p1Var = this.N;
                if (action == 0 || c72Var.V != null || c72Var.K.J1 || (((valueAnimator = c72Var.a0) != null && valueAnimator.isRunning()) || a72Var == null || z62Var == null || (w62Var2 = a72Var.k) == null || !((ArrayList) w62Var2.f).contains(z62Var.b))) {
                    if (action == 2 || c72Var.V == null || c72Var.W) {
                        if (action == 1) {
                            z62 z62Var8 = c72Var.V;
                            if (z62Var8 != null) {
                                if (a72Var == null || z62Var == null || z62Var == z62Var8) {
                                    if (a72Var2 == null || z62Var2 == null || z62Var2 == z62Var8 || z62Var2.b == z62Var8.b) {
                                        a72Var = null;
                                        z62Var = null;
                                    } else {
                                        a72Var = a72Var2;
                                        z62Var = z62Var2;
                                    }
                                }
                                if (a72Var != null) {
                                    ArrayList arrayList6 = a72Var.h;
                                    if (z62Var != null && z62Var != z62Var8) {
                                        int indexOf = ((ArrayList) z62Var8.a.k.f).indexOf(z62Var8.b);
                                        int indexOf2 = ((ArrayList) a72Var.k.f).indexOf(z62Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) c72Var.V.a.k.f).remove(indexOf);
                                            a72 a72Var4 = c72Var.V.a;
                                            a72Var4.b(a72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(a72Var) > arrayList2.indexOf(c72Var.V.a)) {
                                                indexOf2++;
                                            }
                                            f(a72Var, c72Var.V.b, indexOf2);
                                            if (c72Var.V.a != a72Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        z62Var5 = null;
                                                        break;
                                                    }
                                                    z62Var5 = (z62) arrayList6.get(i12);
                                                    if (z62Var5.b == c72Var.V.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (z62Var5 != null) {
                                                    g();
                                                    z62 z62Var9 = c72Var.V;
                                                    a72 a72Var5 = z62Var5.O;
                                                    float f10 = z62Var9.j;
                                                    RectF rectF2 = z62Var9.g;
                                                    z62Var5.j = gl.S1(f10, z62Var9.k, z62Var9.c());
                                                    if (z62Var5.f == null) {
                                                        z62Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = z62Var5.f;
                                                    RectF rectF5 = z62Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        gl.W1(z62Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = z62Var9.f;
                                                    if (rectF6 != null) {
                                                        gl.W1(z62Var9.c(), rectF6, rectF2, z62Var5.f);
                                                        z62Var5.f.set(rectF3.centerX() - (((z62Var5.f.width() / f) * z62Var9.a.r) / a72Var5.r), rectF3.centerY() - (((z62Var5.f.height() / f) * z62Var9.a.s) / a72Var5.s), (((z62Var5.f.width() / f) * z62Var9.a.r) / a72Var5.r) + rectF3.centerX(), (((z62Var5.f.height() / f) * z62Var9.a.s) / a72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        z62Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * z62Var9.a.r) / a72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * z62Var9.a.s) / a72Var5.s), (((rectF2.width() / f) * z62Var9.a.r) / a72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * z62Var9.a.s) / a72Var5.s) + rectF3.centerY());
                                                    }
                                                    z62Var5.j = gl.S1(z62Var5.j, z62Var5.k, z62Var5.c());
                                                    z62Var5.h = SystemClock.elapsedRealtime();
                                                    c72Var.V = z62Var5;
                                                    z62Var5.a = a72Var;
                                                    z62Var5.j = 1.0f;
                                                    z62Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            c72Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(c72Var.e0, false);
                                    }
                                }
                                h();
                            } else if (z62Var8 == null && (z62Var3 = this.G) != null && this.F != null) {
                                if (z62Var3.e && z62Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    z62Var3.m = x2;
                                    z62Var3.n = y2;
                                    RectF b3 = z62Var3.b();
                                    z62Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) bze.a(z62Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(q53.j);
                                    duration.addUpdateListener(new ts1(z62Var3, (byte) 6));
                                    duration.addListener(new n81((Object) z62Var3, (byte) 20));
                                    duration.start();
                                } else {
                                    RectF b4 = z62Var3.b();
                                    RectF rectF7 = gl.P;
                                    float M = b4.right - gl.M(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(M, f11, b4.right, gl.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            a72 a72Var6 = (a72) arrayList2.get(i13);
                                            if (a72Var6 != null && (w62Var = a72Var6.k) != null && (arrayList = (ArrayList) w62Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b5 = j22Var.Z1;
                                        e eVar = j22Var.k1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof ov1) {
                                            ov1Var = (ov1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!j22Var.d3.x()) {
                                                gl.u1(eVar.getFragmentView().findFocus());
                                                j22Var.j(j22Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, c72Var.c);
                                            PhotoViewer.r0().U1(j22Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = j22Var.W2;
                                            boolean z2 = j22Var.X2;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, ov1Var);
                                            c72Var.e0.getClass();
                                            if (ChatAttachAlertPhotoLayout.i0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = j22Var.j0().getText();
                                                r02.v7 = true;
                                                r02.w7 = text;
                                                z62Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = z62Var4;
                                                this.E = 0L;
                                                c72Var.V = z62Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        ov1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!j22Var.d3.x()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, c72Var.c);
                                        PhotoViewer.r0().U1(j22Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = j22Var.W2;
                                        boolean z22 = j22Var.X2;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, ov1Var);
                                        c72Var.e0.getClass();
                                        if (ChatAttachAlertPhotoLayout.i0()) {
                                        }
                                    } else if (c72Var.getSelectedItemsCount() > 1) {
                                        rr6 rr6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(rr6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = c72Var.e0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == rr6Var) {
                                                        this.c.put(rr6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            a72 a72Var7 = this.F;
                                            ((ArrayList) a72Var7.k.f).remove(indexOf4);
                                            a72Var7.b(a72Var7.k, true);
                                            j();
                                            i(c72Var.e0, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            c72Var.N.k(0L, 82, rr6Var, null, null, new ks6((Object) this, (Object) a72Var7, (Object) rr6Var, indexOf4, (byte) 15));
                                            postDelayed(new yd((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = c72Var.a0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    z62Var4 = null;
                                    this.G = z62Var4;
                                    this.E = 0L;
                                    c72Var.V = z62Var4;
                                    this.H = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.E = 0L;
                                removeCallbacks(p1Var);
                                this.M = false;
                                if (!z) {
                                    h();
                                    return i;
                                }
                            }
                            return z;
                        }
                        z = false;
                        i = 1;
                        if (action != i) {
                        }
                        this.E = 0L;
                        removeCallbacks(p1Var);
                        this.M = false;
                        if (!z) {
                        }
                        return z;
                    }
                    c72Var.P = x;
                    c72Var.Q = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = a72Var;
                    this.G = z62Var;
                    c72Var.P = x;
                    c72Var.Q = y;
                    c72Var.V = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    gl.e3(new xf2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.E = 0L;
                removeCallbacks(p1Var);
                this.M = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            a72Var2 = null;
        }
        z62Var2 = null;
        action = motionEvent.getAction();
        p1 p1Var2 = this.N;
        if (action == 0) {
        }
        if (action == 2) {
        }
        if (action == 1) {
        }
        z = false;
        i = 1;
        if (action != i) {
        }
        this.E = 0L;
        removeCallbacks(p1Var2);
        this.M = false;
        if (!z) {
        }
        return z;
    }
}
