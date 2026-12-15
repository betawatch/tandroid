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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u72 extends ViewGroup {
    public long E;
    public t72 F;
    public s72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final r72 O;
    public int P;
    public final /* synthetic */ v72 Q;
    public final lm1 a;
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
    public u72(v72 v72Var, Context context) {
        super(context);
        this.Q = v72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = bm.M(16.0f);
        this.r = bm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new r72(this);
        this.P = 0;
        setWillNotDraw(false);
        lm1 lm1Var = new lm1(v72Var.J, context, true);
        this.a = lm1Var;
        lm1Var.setCustomText(ii6.M0(2131753945, null));
        addView(lm1Var);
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
            ArrayList arrayList2 = (ArrayList) ((t72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    uu6 uu6Var = (uu6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(uu6Var)) {
                        Object obj = hashMap.get(uu6Var);
                        this.f.put(obj, uu6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == uu6Var) {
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
                                        if ((value2 instanceof uu6) && (str = ((uu6) value2).I) != null && uu6Var != null && str.equals(uu6Var.I)) {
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
        v72 v72Var = this.Q;
        s72 s72Var = v72Var.V;
        PointF pointF = this.L;
        if (s72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (v72Var.W) {
            RectF e = s72Var.e(s72Var.c());
            RectF e2 = v72Var.V.e(1.0f);
            pointF.x = bm.U1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = bm.U1((e.height() / 2.0f) + v72Var.V.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = s72Var.e(s72Var.c());
        RectF e4 = v72Var.V.e(1.0f);
        pointF.x = bm.U1((e3.width() / 2.0f) + e4.left, v72Var.P - ((v72Var.S - 0.5f) * v72Var.T), this.H);
        pointF.y = bm.U1((e3.height() / 2.0f) + v72Var.V.a.a + e4.top, (v72Var.Q - ((v72Var.R - 0.5f) * v72Var.U)) + v72Var.b0, this.H);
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
            ArrayList arrayList2 = ((t72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                s72 s72Var = (s72) arrayList2.get(i2);
                cza czaVar = s72Var.s;
                if (czaVar != null) {
                    czaVar.b(s72Var.O.z);
                    s72Var.s = null;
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
            arrayList3.add((uu6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                t72 t72Var = new t72(this);
                t72Var.b(new p72(this.Q, arrayList3), false);
                arrayList.add(t72Var);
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
            float a = ((t72) arrayList.get(i)).a() + f;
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
            i = (int) (((t72) arrayList.get(i2)).a() + i);
        }
        lm1 lm1Var = this.a;
        if (lm1Var.getMeasuredHeight() <= 0) {
            lm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, TLObject.FLAG_30), -2147473649);
        }
        return lm1Var.getMeasuredHeight() + i;
    }

    public final void f(t72 t72Var, uu6 uu6Var, int i) {
        ArrayList arrayList = (ArrayList) t72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), uu6Var);
        if (((ArrayList) t72Var.k.f).size() == 11) {
            uu6 uu6Var2 = (uu6) ((ArrayList) t72Var.k.f).get(10);
            ((ArrayList) t72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(t72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                t72 t72Var2 = i2 == arrayList2.size() ? null : (t72) arrayList2.get(i2);
                if (t72Var2 == null) {
                    t72 t72Var3 = new t72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(uu6Var2);
                    t72Var3.b(new p72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(t72Var2, uu6Var2, 0);
                }
            }
        }
        t72Var.b(t72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t72 t72Var = (t72) arrayList.get(i2);
            float a = t72Var.a();
            t72Var.a = f;
            t72Var.b = i;
            f += a;
            i += ((ArrayList) t72Var.k.f).size();
        }
    }

    public final void h() {
        v72 v72Var = this.Q;
        ValueAnimator valueAnimator = v72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        v72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        v72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new q72(this, (byte) 0));
        v72Var.a0.addListener(new o91((Object) this, (byte) 19));
        v72Var.a0.setDuration(200L);
        v72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.Y1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.Z1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.b1(false);
            chatAttachAlertPhotoLayout.Z0();
            int childCount = x20Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof ug8) {
                    int T = RecyclerView.T(childAt);
                    boolean z2 = n72Var.f;
                    boolean z3 = n72Var.d;
                    if (z2 && T > chatAttachAlertPhotoLayout.X0) {
                        T--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
                        T--;
                    }
                    ug8 ug8Var = (ug8) childAt;
                    if (b32Var.Z1 != 0 || b32Var.I0) {
                        ug8Var.getCheckBox().setVisibility(8);
                    }
                    uu6 y0 = chatAttachAlertPhotoLayout.y0(T);
                    if (y0 != null) {
                        int i2 = y0.C;
                        ug8Var.g(y0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1, T == n72Var.b() - 1, b32Var.o1);
                        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
                            ug8Var.d(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ug8Var.d(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        b32 b32Var = this.Q.d;
        int d = o40.d(45.0f, b32Var.h0 - b32Var.N0(), e);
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
            t72 t72Var = (t72) arrayList.get(i);
            if (((ArrayList) t72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) t72Var.k.f).size();
                t72 t72Var2 = (t72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) t72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((uu6) ((ArrayList) t72Var2.k.f).remove(0));
                }
                ((ArrayList) t72Var.k.f).addAll(arrayList2);
                t72Var.b(t72Var.k, true);
                t72Var2.b(t72Var2.k, true);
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
        s72 s72Var;
        float f3 = this.n;
        v72 v72Var = this.Q;
        int computeVerticalScrollOffset = v72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - v72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            t72 t72Var = (t72) arrayList2.get(i4);
            float a = t72Var.a();
            t72Var.a = f4;
            t72Var.b = i5;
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
                    i5 = ((ArrayList) t72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = t72Var.h;
            int i6 = t72Var.l;
            aa7 aa7Var = t72Var.x;
            u72 u72Var = t72Var.z;
            arrayList = arrayList2;
            float interpolation = t72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - t72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            v72 v72Var2 = u72Var.Q;
            groupHeightUnit = v72Var2.getGroupHeightUnit();
            float previewScale = v72Var2.getPreviewScale() * bm.U1(t72Var.f, t72Var.d, interpolation) * u72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = v72Var2.getPreviewScale() * bm.U1(t72Var.g, t72Var.e, interpolation) * groupHeightUnit;
            if (aa7Var != null) {
                f2 = 2.0f;
                t72Var.p = 0.0f;
                float width = u72Var.getWidth();
                float f7 = i6;
                t72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                t72Var.o = (Math.max(f7, previewScale) + u72Var.getWidth()) / 2.0f;
                t72Var.q = Math.max(i6 << 1, previewScale2);
                t72Var.x.q(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                aa7Var.setBounds((int) t72Var.n, (int) t72Var.p, (int) t72Var.o, (int) t72Var.q);
                aa7Var.setAlpha((int) ((t72Var.d <= 0.0f ? 1.0f - interpolation : t72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                aa7Var.e(canvas, t72Var.y, null);
                t72Var.p += f7;
                t72Var.n += f7;
                t72Var.q -= f7;
                t72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            t72Var.r = t72Var.o - t72Var.n;
            t72Var.s = t72Var.q - t72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                s72 s72Var2 = (s72) arrayList3.get(i7);
                if (s72Var2 != null && (((s72Var = v72Var2.V) == null || s72Var.b != s72Var2.b) && s72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = t72Var.w;
            RectF rectF = t72Var.t;
            long j = t72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (t72Var.u == null || t72Var.v != j) {
                    t72Var.v = j;
                    t72Var.u = new vub(k9b.c1(false, ii6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
                }
                float M = bm.M(28.0f) + t72Var.u.c;
                float M2 = bm.M(32.0f);
                float f8 = t72Var.n;
                float f9 = t72Var.r;
                float f10 = f2;
                float y = ds1.y(f9, M, f10, f8);
                i = size;
                float f11 = t72Var.p;
                i2 = i4;
                float f12 = t72Var.s;
                i3 = i5;
                rectF.set(y, ds1.y(f12, M2, f10, f11), jo4.f(f9, M, f10, f8), jo4.f(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                vub vubVar = t72Var.u;
                float M3 = bm.M(14.0f) + (((t72Var.r / f10) + t72Var.n) - (M / f10));
                float f14 = t72Var.p + (t72Var.s / f10);
                f = a;
                vubVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) t72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        lm1 lm1Var = this.a;
        lm1Var.g0(f4, lm1Var.getMeasuredHeight());
        if (lm1Var.W()) {
            lm1Var.H(canvas, true);
            lm1Var.M(canvas, true);
        }
        lm1Var.draw(canvas);
        canvas.restore();
        if (v72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (v72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lm1 lm1Var = this.a;
        lm1Var.layout(0, 0, lm1Var.getMeasuredWidth(), lm1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            b32 b32Var = this.Q.d;
            this.s = o40.d(45.0f, b32Var.h0 - b32Var.N0(), e);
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
        t72 t72Var;
        s72 s72Var;
        float f;
        t72 t72Var2;
        s72 s72Var2;
        int action;
        boolean z;
        int i;
        s72 s72Var3;
        int i2;
        gw1 gw1Var;
        s72 s72Var4;
        p72 p72Var;
        ArrayList arrayList;
        s72 s72Var5;
        ValueAnimator valueAnimator;
        p72 p72Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        v72 v72Var = this.Q;
        b32 b32Var = v72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                t72Var = null;
                break;
            }
            t72Var = (t72) arrayList2.get(i6);
            float a = t72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (t72Var != null) {
            ArrayList arrayList3 = t72Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                s72Var = (s72) arrayList3.get(i7);
                if (s72Var != null && s72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        s72Var = null;
        s72 s72Var6 = v72Var.V;
        if (s72Var6 != null) {
            RectF e = s72Var6.e(s72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            t72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                t72 t72Var3 = (t72) arrayList2.get(i8);
                float a2 = t72Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            t72Var2 = t72Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (t72Var2 != null) {
                ArrayList arrayList4 = t72Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                s72Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    s72 s72Var7 = (s72) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (s72Var7 == null || s72Var7 == v72Var.V) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) t72Var2.k.f).contains(s72Var7.b)) {
                            RectF b2 = s72Var7.b();
                            int i11 = s72Var7.i;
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
                            if ((s72Var7.i & 8) > 0) {
                                b2.bottom = t72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    s72Var2 = s72Var7;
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
                if (action == 0 || v72Var.V != null || v72Var.K.J1 || (((valueAnimator = v72Var.a0) != null && valueAnimator.isRunning()) || t72Var == null || s72Var == null || (p72Var2 = t72Var.k) == null || !((ArrayList) p72Var2.f).contains(s72Var.b))) {
                    if (action == 2 || v72Var.V == null || v72Var.W) {
                        if (action == 1) {
                            s72 s72Var8 = v72Var.V;
                            if (s72Var8 != null) {
                                if (t72Var == null || s72Var == null || s72Var == s72Var8) {
                                    if (t72Var2 == null || s72Var2 == null || s72Var2 == s72Var8 || s72Var2.b == s72Var8.b) {
                                        t72Var = null;
                                        s72Var = null;
                                    } else {
                                        t72Var = t72Var2;
                                        s72Var = s72Var2;
                                    }
                                }
                                if (t72Var != null) {
                                    ArrayList arrayList6 = t72Var.h;
                                    if (s72Var != null && s72Var != s72Var8) {
                                        int indexOf = ((ArrayList) s72Var8.a.k.f).indexOf(s72Var8.b);
                                        int indexOf2 = ((ArrayList) t72Var.k.f).indexOf(s72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) v72Var.V.a.k.f).remove(indexOf);
                                            t72 t72Var4 = v72Var.V.a;
                                            t72Var4.b(t72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(t72Var) > arrayList2.indexOf(v72Var.V.a)) {
                                                indexOf2++;
                                            }
                                            f(t72Var, v72Var.V.b, indexOf2);
                                            if (v72Var.V.a != t72Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        s72Var5 = null;
                                                        break;
                                                    }
                                                    s72Var5 = (s72) arrayList6.get(i12);
                                                    if (s72Var5.b == v72Var.V.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (s72Var5 != null) {
                                                    g();
                                                    s72 s72Var9 = v72Var.V;
                                                    t72 t72Var5 = s72Var5.O;
                                                    float f10 = s72Var9.j;
                                                    RectF rectF2 = s72Var9.g;
                                                    s72Var5.j = bm.U1(f10, s72Var9.k, s72Var9.c());
                                                    if (s72Var5.f == null) {
                                                        s72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = s72Var5.f;
                                                    RectF rectF5 = s72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        bm.Y1(s72Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = s72Var9.f;
                                                    if (rectF6 != null) {
                                                        bm.Y1(s72Var9.c(), rectF6, rectF2, s72Var5.f);
                                                        s72Var5.f.set(rectF3.centerX() - (((s72Var5.f.width() / f) * s72Var9.a.r) / t72Var5.r), rectF3.centerY() - (((s72Var5.f.height() / f) * s72Var9.a.s) / t72Var5.s), (((s72Var5.f.width() / f) * s72Var9.a.r) / t72Var5.r) + rectF3.centerX(), (((s72Var5.f.height() / f) * s72Var9.a.s) / t72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        s72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * s72Var9.a.r) / t72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * s72Var9.a.s) / t72Var5.s), (((rectF2.width() / f) * s72Var9.a.r) / t72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * s72Var9.a.s) / t72Var5.s) + rectF3.centerY());
                                                    }
                                                    s72Var5.j = bm.U1(s72Var5.j, s72Var5.k, s72Var5.c());
                                                    s72Var5.h = SystemClock.elapsedRealtime();
                                                    v72Var.V = s72Var5;
                                                    s72Var5.a = t72Var;
                                                    s72Var5.j = 1.0f;
                                                    s72Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            v72Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(v72Var.e0, false);
                                    }
                                }
                                h();
                            } else if (s72Var8 == null && (s72Var3 = this.G) != null && this.F != null) {
                                if (s72Var3.e && s72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    s72Var3.m = x2;
                                    s72Var3.n = y2;
                                    RectF b3 = s72Var3.b();
                                    s72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) o4f.a(s72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(f73.j);
                                    duration.addUpdateListener(new h02(s72Var3, (byte) 5));
                                    duration.addListener(new o91((Object) s72Var3, (byte) 20));
                                    duration.start();
                                } else {
                                    RectF b4 = s72Var3.b();
                                    RectF rectF7 = bm.P;
                                    float M = b4.right - bm.M(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(M, f11, b4.right, bm.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            t72 t72Var6 = (t72) arrayList2.get(i13);
                                            if (t72Var6 != null && (p72Var = t72Var6.k) != null && (arrayList = (ArrayList) p72Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b5 = b32Var.Z1;
                                        e eVar = b32Var.k1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof gw1) {
                                            gw1Var = (gw1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!b32Var.d3.V()) {
                                                bm.w1(eVar.getFragmentView().findFocus());
                                                b32Var.j(b32Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, v72Var.c);
                                            PhotoViewer.r0().U1(b32Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = b32Var.W2;
                                            boolean z2 = b32Var.X2;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, gw1Var);
                                            v72Var.e0.getClass();
                                            if (ChatAttachAlertPhotoLayout.k0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = b32Var.j0().getText();
                                                r02.w7 = true;
                                                r02.x7 = text;
                                                s72Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = s72Var4;
                                                this.E = 0L;
                                                v72Var.V = s72Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        gw1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!b32Var.d3.V()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, v72Var.c);
                                        PhotoViewer.r0().U1(b32Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = b32Var.W2;
                                        boolean z22 = b32Var.X2;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, gw1Var);
                                        v72Var.e0.getClass();
                                        if (ChatAttachAlertPhotoLayout.k0()) {
                                        }
                                    } else if (v72Var.getSelectedItemsCount() > 1) {
                                        uu6 uu6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(uu6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v72Var.e0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == uu6Var) {
                                                        this.c.put(uu6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            t72 t72Var7 = this.F;
                                            ((ArrayList) t72Var7.k.f).remove(indexOf4);
                                            t72Var7.b(t72Var7.k, true);
                                            j();
                                            i(v72Var.e0, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            v72Var.N.k(0L, 82, uu6Var, null, null, new nv6((Object) this, (Object) t72Var7, (Object) uu6Var, indexOf4, (byte) 15));
                                            postDelayed(new be((Object) this, i16, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = v72Var.a0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    s72Var4 = null;
                                    this.G = s72Var4;
                                    this.E = 0L;
                                    v72Var.V = s72Var4;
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
                    v72Var.P = x;
                    v72Var.Q = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = t72Var;
                    this.G = s72Var;
                    v72Var.P = x;
                    v72Var.Q = y;
                    v72Var.V = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    bm.g3(new bh2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            t72Var2 = null;
        }
        s72Var2 = null;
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
