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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j62 extends ViewGroup {
    public long H;
    public i62 I;
    public h62 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final g62 R;
    public int S;
    public final /* synthetic */ k62 T;
    public final wl1 a;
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
    public j62(k62 k62Var, Context context) {
        super(context);
        this.T = k62Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = pm.M(16.0f);
        this.r = pm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 19);
        this.R = new g62(this);
        this.S = 0;
        setWillNotDraw(false);
        wl1 wl1Var = new wl1(k62Var.M, context, true);
        this.a = wl1Var;
        wl1Var.setCustomText(rf6.M0(2131753913, null));
        addView(wl1Var);
    }

    public final void a() {
        String str;
        this.d = this.T.h0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((i62) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ds6 ds6Var = (ds6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ds6Var)) {
                        Object obj = hashMap.get(ds6Var);
                        this.f.put(obj, ds6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ds6Var) {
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
                                        if ((value2 instanceof ds6) && (str = ((ds6) value2).I) != null && ds6Var != null && str.equals(ds6Var.I)) {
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
        k62 k62Var = this.T;
        h62 h62Var = k62Var.b0;
        PointF pointF = this.O;
        if (h62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (k62Var.c0) {
            RectF e = h62Var.e(h62Var.c());
            RectF e2 = k62Var.b0.e(1.0f);
            pointF.x = pm.V1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = pm.V1((e.height() / 2.0f) + k62Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = h62Var.e(h62Var.c());
        RectF e4 = k62Var.b0.e(1.0f);
        pointF.x = pm.V1((e3.width() / 2.0f) + e4.left, k62Var.S - ((k62Var.V - 0.5f) * k62Var.W), this.K);
        pointF.y = pm.V1((e3.height() / 2.0f) + k62Var.b0.a.a + e4.top, (k62Var.T - ((k62Var.U - 0.5f) * k62Var.a0)) + k62Var.e0, this.K);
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
            ArrayList arrayList2 = ((i62) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                h62 h62Var = (h62) arrayList2.get(i2);
                rsa rsaVar = h62Var.s;
                if (rsaVar != null) {
                    rsaVar.b(h62Var.O.z);
                    h62Var.s = null;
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
            arrayList3.add((ds6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                i62 i62Var = new i62(this);
                i62Var.b(new e62(this.T, arrayList3), false);
                arrayList.add(i62Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((i62) arrayList.get(i)).a() + f;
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
            i = (int) (((i62) arrayList.get(i2)).a() + i);
        }
        wl1 wl1Var = this.a;
        if (wl1Var.getMeasuredHeight() <= 0) {
            wl1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return wl1Var.getMeasuredHeight() + i;
    }

    public final void f(i62 i62Var, ds6 ds6Var, int i) {
        ArrayList arrayList = (ArrayList) i62Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ds6Var);
        if (((ArrayList) i62Var.k.f).size() == 11) {
            ds6 ds6Var2 = (ds6) ((ArrayList) i62Var.k.f).get(10);
            ((ArrayList) i62Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(i62Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                i62 i62Var2 = i2 == arrayList2.size() ? null : (i62) arrayList2.get(i2);
                if (i62Var2 == null) {
                    i62 i62Var3 = new i62(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ds6Var2);
                    i62Var3.b(new e62(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(i62Var2, ds6Var2, 0);
                }
            }
        }
        i62Var.b(i62Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i62 i62Var = (i62) arrayList.get(i2);
            float a = i62Var.a();
            i62Var.a = f;
            i62Var.b = i;
            f += a;
            i += ((ArrayList) i62Var.k.f).size();
        }
    }

    public final void h() {
        k62 k62Var = this.T;
        ValueAnimator valueAnimator = k62Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        k62Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        k62Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new f62(this, (byte) 0));
        k62Var.d0.addListener(new hz0(this, (byte) 21));
        k62Var.d0.setDuration(200L);
        k62Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof id8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = c62Var.f;
                    boolean z3 = c62Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    id8 id8Var = (id8) childAt;
                    if (s12Var.c2 != 0 || s12Var.L0) {
                        id8Var.getCheckBox().setVisibility(8);
                    }
                    ds6 w0 = chatAttachAlertPhotoLayout.w0(U);
                    if (w0 != null) {
                        int i2 = w0.C;
                        id8Var.h(w0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == c62Var.b() - 1, s12Var.r1);
                        if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
                            id8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            id8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.T.d.m1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int e = e();
        s12 s12Var = this.T.d;
        int d = c50.d(45.0f, s12Var.k0 - s12Var.N0(), e);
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
            i62 i62Var = (i62) arrayList.get(i);
            if (((ArrayList) i62Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) i62Var.k.f).size();
                i62 i62Var2 = (i62) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) i62Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ds6) ((ArrayList) i62Var2.k.f).remove(0));
                }
                ((ArrayList) i62Var.k.f).addAll(arrayList2);
                i62Var.b(i62Var.k, true);
                i62Var2.b(i62Var2.k, true);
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
        h62 h62Var;
        float f3 = this.n;
        k62 k62Var = this.T;
        int computeVerticalScrollOffset = k62Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - k62Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - k62Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            i62 i62Var = (i62) arrayList2.get(i4);
            float a = i62Var.a();
            i62Var.a = f4;
            i62Var.b = i5;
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
                    i5 = ((ArrayList) i62Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = i62Var.h;
            int i6 = i62Var.l;
            c77 c77Var = i62Var.x;
            j62 j62Var = i62Var.z;
            arrayList = arrayList2;
            float interpolation = i62Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - i62Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            k62 k62Var2 = j62Var.T;
            groupHeightUnit = k62Var2.getGroupHeightUnit();
            float previewScale = k62Var2.getPreviewScale() * pm.V1(i62Var.f, i62Var.d, interpolation) * j62Var.getWidth();
            boolean z2 = z;
            float previewScale2 = k62Var2.getPreviewScale() * pm.V1(i62Var.g, i62Var.e, interpolation) * groupHeightUnit;
            if (c77Var != null) {
                f2 = 2.0f;
                i62Var.p = 0.0f;
                float width = j62Var.getWidth();
                float f7 = i6;
                i62Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                i62Var.o = (Math.max(f7, previewScale) + j62Var.getWidth()) / 2.0f;
                i62Var.q = Math.max(i6 << 1, previewScale2);
                i62Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                c77Var.setBounds((int) i62Var.n, (int) i62Var.p, (int) i62Var.o, (int) i62Var.q);
                c77Var.setAlpha((int) ((i62Var.d <= 0.0f ? 1.0f - interpolation : i62Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                c77Var.d(canvas, i62Var.y, null);
                i62Var.p += f7;
                i62Var.n += f7;
                i62Var.q -= f7;
                i62Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            i62Var.r = i62Var.o - i62Var.n;
            i62Var.s = i62Var.q - i62Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                h62 h62Var2 = (h62) arrayList3.get(i7);
                if (h62Var2 != null && (((h62Var = k62Var2.b0) == null || h62Var.b != h62Var2.b) && h62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = i62Var.w;
            RectF rectF = i62Var.t;
            long j = i62Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (i62Var.u == null || i62Var.v != j) {
                    i62Var.v = j;
                    i62Var.u = new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pm.o());
                }
                float M = pm.M(28.0f) + i62Var.u.c;
                float M2 = pm.M(32.0f);
                float f8 = i62Var.n;
                float f9 = i62Var.r;
                float f10 = f2;
                float x = vp1.x(f9, M, f10, f8);
                i = size;
                float f11 = i62Var.p;
                i2 = i4;
                float f12 = i62Var.s;
                i3 = i5;
                rectF.set(x, vp1.x(f12, M2, f10, f11), of4.y(f9, M, f10, f8), of4.y(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                ore oreVar = i62Var.u;
                float M3 = pm.M(14.0f) + (((i62Var.r / f10) + i62Var.n) - (M / f10));
                float f14 = i62Var.p + (i62Var.s / f10);
                f = a;
                oreVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) i62Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        wl1 wl1Var = this.a;
        wl1Var.f0(f4, wl1Var.getMeasuredHeight());
        if (wl1Var.U()) {
            wl1Var.B(canvas, true);
            wl1Var.H(canvas, true);
        }
        wl1Var.draw(canvas);
        canvas.restore();
        if (k62Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (k62Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wl1 wl1Var = this.a;
        wl1Var.layout(0, 0, wl1Var.getMeasuredWidth(), wl1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            s12 s12Var = this.T.d;
            this.s = c50.d(45.0f, s12Var.k0 - s12Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:118|(1:120)|(4:122|(1:124)|125|(3:127|(1:(2:129|(1:131)(1:132))(2:151|152))|(10:134|(1:136)|137|(1:139)(1:150)|140|(1:142)(1:149)|143|144|145|146)))|153|144|145|146) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05dd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i62 i62Var;
        h62 h62Var;
        float f;
        i62 i62Var2;
        h62 h62Var2;
        int action;
        boolean z;
        int i;
        h62 h62Var3;
        int i2;
        wu1 wu1Var;
        h62 h62Var4;
        e62 e62Var;
        ArrayList arrayList;
        int i3;
        int i4;
        h62 h62Var5;
        ValueAnimator valueAnimator;
        e62 e62Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        k62 k62Var = this.T;
        s12 s12Var = k62Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                i62Var = null;
                break;
            }
            i62Var = (i62) arrayList2.get(i8);
            float a = i62Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (i62Var != null) {
            ArrayList arrayList3 = i62Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                h62Var = (h62) arrayList3.get(i9);
                if (h62Var != null && h62Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        h62Var = null;
        h62 h62Var6 = k62Var.b0;
        if (h62Var6 != null) {
            RectF e = h62Var6.e(h62Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            i62Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                i62 i62Var3 = (i62) arrayList2.get(i10);
                float a2 = i62Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            i62Var2 = i62Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (i62Var2 != null) {
                ArrayList arrayList4 = i62Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                h62Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    h62 h62Var7 = (h62) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (h62Var7 == null || h62Var7 == k62Var.b0) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) i62Var2.k.f).contains(h62Var7.b)) {
                            RectF b2 = h62Var7.b();
                            int i13 = h62Var7.i;
                            if ((i13 & 4) > 0) {
                                i7 = i13;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i7 = i13;
                                f2 = 0.0f;
                            }
                            if ((i7 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i7 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((h62Var7.i & 8) > 0) {
                                b2.bottom = i62Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    h62Var2 = h62Var7;
                                }
                                i12 = i6 + 1;
                                arrayList4 = arrayList5;
                                size3 = i5;
                            }
                        }
                    }
                    i6 = i12;
                    i12 = i6 + 1;
                    arrayList4 = arrayList5;
                    size3 = i5;
                }
                action = motionEvent.getAction();
                o1 o1Var = this.Q;
                if (action == 0 || k62Var.b0 != null || k62Var.N.M1 || (((valueAnimator = k62Var.d0) != null && valueAnimator.isRunning()) || i62Var == null || h62Var == null || (e62Var2 = i62Var.k) == null || !((ArrayList) e62Var2.f).contains(h62Var.b))) {
                    if (action == 2 || k62Var.b0 == null || k62Var.c0) {
                        if (action == 1) {
                            h62 h62Var8 = k62Var.b0;
                            if (h62Var8 != null) {
                                if (i62Var == null || h62Var == null || h62Var == h62Var8) {
                                    if (i62Var2 == null || h62Var2 == null || h62Var2 == h62Var8 || h62Var2.b == h62Var8.b) {
                                        i62Var = null;
                                        h62Var = null;
                                    } else {
                                        i62Var = i62Var2;
                                        h62Var = h62Var2;
                                    }
                                }
                                if (i62Var != null) {
                                    ArrayList arrayList6 = i62Var.h;
                                    if (h62Var != null && h62Var != h62Var8) {
                                        int indexOf = ((ArrayList) h62Var8.a.k.f).indexOf(h62Var8.b);
                                        int indexOf2 = ((ArrayList) i62Var.k.f).indexOf(h62Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) k62Var.b0.a.k.f).remove(indexOf);
                                            i62 i62Var4 = k62Var.b0.a;
                                            i62Var4.b(i62Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(i62Var) > arrayList2.indexOf(k62Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(i62Var, k62Var.b0.b, indexOf2);
                                            if (k62Var.b0.a != i62Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        h62Var5 = null;
                                                        break;
                                                    }
                                                    h62Var5 = (h62) arrayList6.get(i14);
                                                    if (h62Var5.b == k62Var.b0.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (h62Var5 != null) {
                                                    g();
                                                    h62 h62Var9 = k62Var.b0;
                                                    i62 i62Var5 = h62Var5.O;
                                                    float f10 = h62Var9.j;
                                                    RectF rectF2 = h62Var9.g;
                                                    h62Var5.j = pm.V1(f10, h62Var9.k, h62Var9.c());
                                                    if (h62Var5.f == null) {
                                                        h62Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = h62Var5.f;
                                                    RectF rectF5 = h62Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        pm.Z1(h62Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = h62Var9.f;
                                                    if (rectF6 != null) {
                                                        pm.Z1(h62Var9.c(), rectF6, rectF2, h62Var5.f);
                                                        h62Var5.f.set(rectF3.centerX() - (((h62Var5.f.width() / f) * h62Var9.a.r) / i62Var5.r), rectF3.centerY() - (((h62Var5.f.height() / f) * h62Var9.a.s) / i62Var5.s), (((h62Var5.f.width() / f) * h62Var9.a.r) / i62Var5.r) + rectF3.centerX(), (((h62Var5.f.height() / f) * h62Var9.a.s) / i62Var5.s) + rectF3.centerY());
                                                    } else {
                                                        h62Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * h62Var9.a.r) / i62Var5.r), rectF3.centerY() - (((rectF2.height() / f) * h62Var9.a.s) / i62Var5.s), (((rectF2.width() / f) * h62Var9.a.r) / i62Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * h62Var9.a.s) / i62Var5.s) + rectF3.centerY());
                                                    }
                                                    h62Var5.j = pm.V1(h62Var5.j, h62Var5.k, h62Var5.c());
                                                    h62Var5.h = SystemClock.elapsedRealtime();
                                                    k62Var.b0 = h62Var5;
                                                    h62Var5.a = i62Var;
                                                    h62Var5.j = 1.0f;
                                                    h62Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    k62Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(k62Var.h0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        k62Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(k62Var.h0, false);
                                    }
                                }
                                h();
                            } else if (h62Var8 == null && (h62Var3 = this.J) != null && this.I != null) {
                                if (h62Var3.e && h62Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    h62Var3.m = x2;
                                    h62Var3.n = y2;
                                    RectF b3 = h62Var3.b();
                                    h62Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) o3i.a(h62Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(t43.j);
                                    duration.addUpdateListener(new ls1(h62Var3, (byte) 7));
                                    duration.addListener(new hz0(h62Var3, (byte) 22));
                                    duration.start();
                                } else {
                                    RectF b4 = h62Var3.b();
                                    RectF rectF7 = pm.P;
                                    float M = b4.right - pm.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, pm.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            i62 i62Var6 = (i62) arrayList2.get(i15);
                                            if (i62Var6 != null && (e62Var = i62Var6.k) != null && (arrayList = (ArrayList) e62Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = s12Var.c2;
                                        e eVar = s12Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof wu1) {
                                            wu1Var = (wu1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.R();
                                            }
                                            if (!s12Var.g3.Z()) {
                                                pm.x1(eVar.getFragmentView().findFocus());
                                                s12Var.j(s12Var.b.findFocus());
                                            }
                                            PhotoViewer.q0().U1(null, eVar, k62Var.c);
                                            PhotoViewer.q0().V1(s12Var);
                                            PhotoViewer q0 = PhotoViewer.q0();
                                            int i16 = s12Var.Z2;
                                            boolean z2 = s12Var.a3;
                                            q0.h = i16;
                                            q0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.q0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, wu1Var);
                                            k62Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.j0()) {
                                                PhotoViewer q02 = PhotoViewer.q0();
                                                Editable text = s12Var.i0().getText();
                                                q02.D7 = true;
                                                q02.E7 = text;
                                                h62Var4 = null;
                                                q02.K1(null, text, false, false);
                                                q02.F2(null);
                                                this.J = h62Var4;
                                                this.H = 0L;
                                                k62Var.b0 = h62Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        wu1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!s12Var.g3.Z()) {
                                        }
                                        PhotoViewer.q0().U1(null, eVar, k62Var.c);
                                        PhotoViewer.q0().V1(s12Var);
                                        PhotoViewer q03 = PhotoViewer.q0();
                                        int i162 = s12Var.Z2;
                                        boolean z22 = s12Var.a3;
                                        q03.h = i162;
                                        q03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.q0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, wu1Var);
                                        k62Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.j0()) {
                                        }
                                    } else if (k62Var.getSelectedItemsCount() > 1) {
                                        ds6 ds6Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(ds6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = k62Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == ds6Var) {
                                                        this.c.put(ds6Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            i62 i62Var7 = this.I;
                                            ((ArrayList) i62Var7.k.f).remove(indexOf4);
                                            i62Var7.b(i62Var7.k, true);
                                            j();
                                            i(k62Var.h0, false);
                                            int i18 = this.S + 1;
                                            this.S = i18;
                                            k62Var.Q.k(0L, 82, ds6Var, null, null, new jt6((Object) this, (Object) i62Var7, (Object) ds6Var, indexOf4, (byte) 15));
                                            postDelayed(new ze((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = k62Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    h62Var4 = null;
                                    this.J = h62Var4;
                                    this.H = 0L;
                                    k62Var.b0 = h62Var4;
                                    this.K = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.H = 0L;
                                removeCallbacks(o1Var);
                                this.P = false;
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
                        this.H = 0L;
                        removeCallbacks(o1Var);
                        this.P = false;
                        if (!z) {
                        }
                        return z;
                    }
                    k62Var.S = x;
                    k62Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = i62Var;
                    this.J = h62Var;
                    k62Var.S = x;
                    k62Var.T = y;
                    k62Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    pm.i3(new bf2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.H = 0L;
                removeCallbacks(o1Var);
                this.P = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            i62Var2 = null;
        }
        h62Var2 = null;
        action = motionEvent.getAction();
        o1 o1Var2 = this.Q;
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
        this.H = 0L;
        removeCallbacks(o1Var2);
        this.P = false;
        if (!z) {
        }
        return z;
    }
}
