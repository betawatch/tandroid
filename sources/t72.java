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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t72 extends ViewGroup {
    public long E;
    public s72 F;
    public r72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final q72 O;
    public int P;
    public final /* synthetic */ u72 Q;
    public final km1 a;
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
    public t72(u72 u72Var, Context context) {
        super(context);
        this.Q = u72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = ul.M(16.0f);
        this.r = ul.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new q72(this);
        this.P = 0;
        setWillNotDraw(false);
        km1 km1Var = new km1(u72Var.J, context, true);
        this.a = km1Var;
        km1Var.setCustomText(fg6.M0(2131753945, null));
        addView(km1Var);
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
            ArrayList arrayList2 = (ArrayList) ((s72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ct6 ct6Var = (ct6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ct6Var)) {
                        Object obj = hashMap.get(ct6Var);
                        this.f.put(obj, ct6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ct6Var) {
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
                                        if ((value2 instanceof ct6) && (str = ((ct6) value2).I) != null && ct6Var != null && str.equals(ct6Var.I)) {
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
        u72 u72Var = this.Q;
        r72 r72Var = u72Var.V;
        PointF pointF = this.L;
        if (r72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (u72Var.W) {
            RectF e = r72Var.e(r72Var.c());
            RectF e2 = u72Var.V.e(1.0f);
            pointF.x = ul.T1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = ul.T1((e.height() / 2.0f) + u72Var.V.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = r72Var.e(r72Var.c());
        RectF e4 = u72Var.V.e(1.0f);
        pointF.x = ul.T1((e3.width() / 2.0f) + e4.left, u72Var.P - ((u72Var.S - 0.5f) * u72Var.T), this.H);
        pointF.y = ul.T1((e3.height() / 2.0f) + u72Var.V.a.a + e4.top, (u72Var.Q - ((u72Var.R - 0.5f) * u72Var.U)) + u72Var.b0, this.H);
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
            ArrayList arrayList2 = ((s72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                r72 r72Var = (r72) arrayList2.get(i2);
                zwa zwaVar = r72Var.s;
                if (zwaVar != null) {
                    zwaVar.b(r72Var.O.z);
                    r72Var.s = null;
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
            arrayList3.add((ct6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                s72 s72Var = new s72(this);
                s72Var.b(new o72(this.Q, arrayList3), false);
                arrayList.add(s72Var);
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
            float a = ((s72) arrayList.get(i)).a() + f;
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
            i = (int) (((s72) arrayList.get(i2)).a() + i);
        }
        km1 km1Var = this.a;
        if (km1Var.getMeasuredHeight() <= 0) {
            km1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, TLObject.FLAG_30), -2147473649);
        }
        return km1Var.getMeasuredHeight() + i;
    }

    public final void f(s72 s72Var, ct6 ct6Var, int i) {
        ArrayList arrayList = (ArrayList) s72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ct6Var);
        if (((ArrayList) s72Var.k.f).size() == 11) {
            ct6 ct6Var2 = (ct6) ((ArrayList) s72Var.k.f).get(10);
            ((ArrayList) s72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(s72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                s72 s72Var2 = i2 == arrayList2.size() ? null : (s72) arrayList2.get(i2);
                if (s72Var2 == null) {
                    s72 s72Var3 = new s72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ct6Var2);
                    s72Var3.b(new o72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(s72Var2, ct6Var2, 0);
                }
            }
        }
        s72Var.b(s72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            s72 s72Var = (s72) arrayList.get(i2);
            float a = s72Var.a();
            s72Var.a = f;
            s72Var.b = i;
            f += a;
            i += ((ArrayList) s72Var.k.f).size();
        }
    }

    public final void h() {
        u72 u72Var = this.Q;
        ValueAnimator valueAnimator = u72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        u72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        u72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new p72(this, (byte) 0));
        u72Var.a0.addListener(new f91((Object) this, (byte) 19));
        u72Var.a0.setDuration(200L);
        u72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        x62 x62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = x62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x62Var.getChildAt(i);
                if (childAt instanceof se8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = m72Var.f;
                    boolean z3 = m72Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    se8 se8Var = (se8) childAt;
                    if (b32Var.Z1 != 0 || b32Var.I0) {
                        se8Var.getCheckBox().setVisibility(8);
                    }
                    ct6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        se8Var.e(t0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, S == m72Var.b() - 1, b32Var.o1);
                        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
                            se8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            se8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        int d = f10.d(45.0f, b32Var.h0 - b32Var.N0(), e);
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
            s72 s72Var = (s72) arrayList.get(i);
            if (((ArrayList) s72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) s72Var.k.f).size();
                s72 s72Var2 = (s72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) s72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ct6) ((ArrayList) s72Var2.k.f).remove(0));
                }
                ((ArrayList) s72Var.k.f).addAll(arrayList2);
                s72Var.b(s72Var.k, true);
                s72Var2.b(s72Var2.k, true);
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
        r72 r72Var;
        float f3 = this.n;
        u72 u72Var = this.Q;
        int computeVerticalScrollOffset = u72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - u72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - u72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            s72 s72Var = (s72) arrayList2.get(i4);
            float a = s72Var.a();
            s72Var.a = f4;
            s72Var.b = i5;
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
                    i5 = ((ArrayList) s72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = s72Var.h;
            int i6 = s72Var.l;
            j87 j87Var = s72Var.x;
            t72 t72Var = s72Var.z;
            arrayList = arrayList2;
            float interpolation = s72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - s72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            u72 u72Var2 = t72Var.Q;
            groupHeightUnit = u72Var2.getGroupHeightUnit();
            float previewScale = u72Var2.getPreviewScale() * ul.T1(s72Var.f, s72Var.d, interpolation) * t72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = u72Var2.getPreviewScale() * ul.T1(s72Var.g, s72Var.e, interpolation) * groupHeightUnit;
            if (j87Var != null) {
                f2 = 2.0f;
                s72Var.p = 0.0f;
                float width = t72Var.getWidth();
                float f7 = i6;
                s72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                s72Var.o = (Math.max(f7, previewScale) + t72Var.getWidth()) / 2.0f;
                s72Var.q = Math.max(i6 << 1, previewScale2);
                s72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                j87Var.setBounds((int) s72Var.n, (int) s72Var.p, (int) s72Var.o, (int) s72Var.q);
                j87Var.setAlpha((int) ((s72Var.d <= 0.0f ? 1.0f - interpolation : s72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                j87Var.d(canvas, s72Var.y, null);
                s72Var.p += f7;
                s72Var.n += f7;
                s72Var.q -= f7;
                s72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            s72Var.r = s72Var.o - s72Var.n;
            s72Var.s = s72Var.q - s72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                r72 r72Var2 = (r72) arrayList3.get(i7);
                if (r72Var2 != null && (((r72Var = u72Var2.V) == null || r72Var.b != r72Var2.b) && r72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = s72Var.w;
            RectF rectF = s72Var.t;
            long j = s72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (s72Var.u == null || s72Var.v != j) {
                    s72Var.v = j;
                    s72Var.u = new hsb(c7b.b1(false, fg6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, ul.o());
                }
                float M = ul.M(28.0f) + s72Var.u.c;
                float M2 = ul.M(32.0f);
                float f8 = s72Var.n;
                float f9 = s72Var.r;
                float f10 = f2;
                float y = iq1.y(f9, M, f10, f8);
                i = size;
                float f11 = s72Var.p;
                i2 = i4;
                float f12 = s72Var.s;
                i3 = i5;
                rectF.set(y, iq1.y(f12, M2, f10, f11), xg4.e(f9, M, f10, f8), xg4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                hsb hsbVar = s72Var.u;
                float M3 = ul.M(14.0f) + (((s72Var.r / f10) + s72Var.n) - (M / f10));
                float f14 = s72Var.p + (s72Var.s / f10);
                f = a;
                hsbVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) s72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        km1 km1Var = this.a;
        km1Var.j0(f4, km1Var.getMeasuredHeight());
        if (km1Var.S()) {
            km1Var.H(canvas, true);
            km1Var.L(canvas, true);
        }
        km1Var.draw(canvas);
        canvas.restore();
        if (u72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (u72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        km1 km1Var = this.a;
        km1Var.layout(0, 0, km1Var.getMeasuredWidth(), km1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            b32 b32Var = this.Q.d;
            this.s = f10.d(45.0f, b32Var.h0 - b32Var.N0(), e);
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
        s72 s72Var;
        r72 r72Var;
        float f;
        s72 s72Var2;
        r72 r72Var2;
        int action;
        boolean z;
        int i;
        r72 r72Var3;
        int i2;
        gw1 gw1Var;
        r72 r72Var4;
        o72 o72Var;
        ArrayList arrayList;
        r72 r72Var5;
        ValueAnimator valueAnimator;
        o72 o72Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        u72 u72Var = this.Q;
        b32 b32Var = u72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                s72Var = null;
                break;
            }
            s72Var = (s72) arrayList2.get(i6);
            float a = s72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (s72Var != null) {
            ArrayList arrayList3 = s72Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                r72Var = (r72) arrayList3.get(i7);
                if (r72Var != null && r72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        r72Var = null;
        r72 r72Var6 = u72Var.V;
        if (r72Var6 != null) {
            RectF e = r72Var6.e(r72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            s72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                s72 s72Var3 = (s72) arrayList2.get(i8);
                float a2 = s72Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            s72Var2 = s72Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (s72Var2 != null) {
                ArrayList arrayList4 = s72Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                r72Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    r72 r72Var7 = (r72) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (r72Var7 == null || r72Var7 == u72Var.V) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) s72Var2.k.f).contains(r72Var7.b)) {
                            RectF b2 = r72Var7.b();
                            int i11 = r72Var7.i;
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
                            if ((r72Var7.i & 8) > 0) {
                                b2.bottom = s72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    r72Var2 = r72Var7;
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
                if (action == 0 || u72Var.V != null || u72Var.K.J1 || (((valueAnimator = u72Var.a0) != null && valueAnimator.isRunning()) || s72Var == null || r72Var == null || (o72Var2 = s72Var.k) == null || !((ArrayList) o72Var2.f).contains(r72Var.b))) {
                    if (action == 2 || u72Var.V == null || u72Var.W) {
                        if (action == 1) {
                            r72 r72Var8 = u72Var.V;
                            if (r72Var8 != null) {
                                if (s72Var == null || r72Var == null || r72Var == r72Var8) {
                                    if (s72Var2 == null || r72Var2 == null || r72Var2 == r72Var8 || r72Var2.b == r72Var8.b) {
                                        s72Var = null;
                                        r72Var = null;
                                    } else {
                                        s72Var = s72Var2;
                                        r72Var = r72Var2;
                                    }
                                }
                                if (s72Var != null) {
                                    ArrayList arrayList6 = s72Var.h;
                                    if (r72Var != null && r72Var != r72Var8) {
                                        int indexOf = ((ArrayList) r72Var8.a.k.f).indexOf(r72Var8.b);
                                        int indexOf2 = ((ArrayList) s72Var.k.f).indexOf(r72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) u72Var.V.a.k.f).remove(indexOf);
                                            s72 s72Var4 = u72Var.V.a;
                                            s72Var4.b(s72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(s72Var) > arrayList2.indexOf(u72Var.V.a)) {
                                                indexOf2++;
                                            }
                                            f(s72Var, u72Var.V.b, indexOf2);
                                            if (u72Var.V.a != s72Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        r72Var5 = null;
                                                        break;
                                                    }
                                                    r72Var5 = (r72) arrayList6.get(i12);
                                                    if (r72Var5.b == u72Var.V.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (r72Var5 != null) {
                                                    g();
                                                    r72 r72Var9 = u72Var.V;
                                                    s72 s72Var5 = r72Var5.O;
                                                    float f10 = r72Var9.j;
                                                    RectF rectF2 = r72Var9.g;
                                                    r72Var5.j = ul.T1(f10, r72Var9.k, r72Var9.c());
                                                    if (r72Var5.f == null) {
                                                        r72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = r72Var5.f;
                                                    RectF rectF5 = r72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        ul.X1(r72Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = r72Var9.f;
                                                    if (rectF6 != null) {
                                                        ul.X1(r72Var9.c(), rectF6, rectF2, r72Var5.f);
                                                        r72Var5.f.set(rectF3.centerX() - (((r72Var5.f.width() / f) * r72Var9.a.r) / s72Var5.r), rectF3.centerY() - (((r72Var5.f.height() / f) * r72Var9.a.s) / s72Var5.s), (((r72Var5.f.width() / f) * r72Var9.a.r) / s72Var5.r) + rectF3.centerX(), (((r72Var5.f.height() / f) * r72Var9.a.s) / s72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        r72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * r72Var9.a.r) / s72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * r72Var9.a.s) / s72Var5.s), (((rectF2.width() / f) * r72Var9.a.r) / s72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * r72Var9.a.s) / s72Var5.s) + rectF3.centerY());
                                                    }
                                                    r72Var5.j = ul.T1(r72Var5.j, r72Var5.k, r72Var5.c());
                                                    r72Var5.h = SystemClock.elapsedRealtime();
                                                    u72Var.V = r72Var5;
                                                    r72Var5.a = s72Var;
                                                    r72Var5.j = 1.0f;
                                                    r72Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            u72Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(u72Var.e0, false);
                                    }
                                }
                                h();
                            } else if (r72Var8 == null && (r72Var3 = this.G) != null && this.F != null) {
                                if (r72Var3.e && r72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    r72Var3.m = x2;
                                    r72Var3.n = y2;
                                    RectF b3 = r72Var3.b();
                                    r72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) t1f.a(r72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(n63.j);
                                    duration.addUpdateListener(new lt1(r72Var3, (byte) 6));
                                    duration.addListener(new f91((Object) r72Var3, (byte) 20));
                                    duration.start();
                                } else {
                                    RectF b4 = r72Var3.b();
                                    RectF rectF7 = ul.P;
                                    float M = b4.right - ul.M(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(M, f11, b4.right, ul.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            s72 s72Var6 = (s72) arrayList2.get(i13);
                                            if (s72Var6 != null && (o72Var = s72Var6.k) != null && (arrayList = (ArrayList) o72Var.f) != null) {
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
                                            if (!b32Var.d3.x()) {
                                                ul.v1(eVar.getFragmentView().findFocus());
                                                b32Var.j(b32Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, u72Var.c);
                                            PhotoViewer.r0().U1(b32Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = b32Var.W2;
                                            boolean z2 = b32Var.X2;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, gw1Var);
                                            u72Var.e0.getClass();
                                            if (ChatAttachAlertPhotoLayout.i0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = b32Var.j0().getText();
                                                r02.v7 = true;
                                                r02.w7 = text;
                                                r72Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = r72Var4;
                                                this.E = 0L;
                                                u72Var.V = r72Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        gw1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!b32Var.d3.x()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, u72Var.c);
                                        PhotoViewer.r0().U1(b32Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = b32Var.W2;
                                        boolean z22 = b32Var.X2;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, gw1Var);
                                        u72Var.e0.getClass();
                                        if (ChatAttachAlertPhotoLayout.i0()) {
                                        }
                                    } else if (u72Var.getSelectedItemsCount() > 1) {
                                        ct6 ct6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(ct6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u72Var.e0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == ct6Var) {
                                                        this.c.put(ct6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            s72 s72Var7 = this.F;
                                            ((ArrayList) s72Var7.k.f).remove(indexOf4);
                                            s72Var7.b(s72Var7.k, true);
                                            j();
                                            i(u72Var.e0, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            u72Var.N.k(0L, 82, ct6Var, null, null, new vt6((Object) this, (Object) s72Var7, (Object) ct6Var, indexOf4, (byte) 15));
                                            postDelayed(new ne((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = u72Var.a0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    r72Var4 = null;
                                    this.G = r72Var4;
                                    this.E = 0L;
                                    u72Var.V = r72Var4;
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
                    u72Var.P = x;
                    u72Var.Q = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = s72Var;
                    this.G = r72Var;
                    u72Var.P = x;
                    u72Var.Q = y;
                    u72Var.V = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    ul.f3(new pg2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            s72Var2 = null;
        }
        r72Var2 = null;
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
