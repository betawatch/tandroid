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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o72 extends ViewGroup {
    public long E;
    public n72 F;
    public m72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final l72 O;
    public int P;
    public final /* synthetic */ p72 Q;
    public final em1 a;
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
    public o72(p72 p72Var, Context context) {
        super(context);
        this.Q = p72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = ol.M(16.0f);
        this.r = ol.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new l72(this);
        this.P = 0;
        setWillNotDraw(false);
        em1 em1Var = new em1(p72Var.J, context, true);
        this.a = em1Var;
        em1Var.setCustomText(of6.M0(2131753945, null));
        addView(em1Var);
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
            ArrayList arrayList2 = (ArrayList) ((n72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ks6 ks6Var = (ks6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ks6Var)) {
                        Object obj = hashMap.get(ks6Var);
                        this.f.put(obj, ks6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ks6Var) {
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
                                        if ((value2 instanceof ks6) && (str = ((ks6) value2).I) != null && ks6Var != null && str.equals(ks6Var.I)) {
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
        p72 p72Var = this.Q;
        m72 m72Var = p72Var.V;
        PointF pointF = this.L;
        if (m72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (p72Var.W) {
            RectF e = m72Var.e(m72Var.c());
            RectF e2 = p72Var.V.e(1.0f);
            pointF.x = ol.S1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = ol.S1((e.height() / 2.0f) + p72Var.V.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = m72Var.e(m72Var.c());
        RectF e4 = p72Var.V.e(1.0f);
        pointF.x = ol.S1((e3.width() / 2.0f) + e4.left, p72Var.P - ((p72Var.S - 0.5f) * p72Var.T), this.H);
        pointF.y = ol.S1((e3.height() / 2.0f) + p72Var.V.a.a + e4.top, (p72Var.Q - ((p72Var.R - 0.5f) * p72Var.U)) + p72Var.b0, this.H);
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
            ArrayList arrayList2 = ((n72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                m72 m72Var = (m72) arrayList2.get(i2);
                dva dvaVar = m72Var.s;
                if (dvaVar != null) {
                    dvaVar.b(m72Var.O.z);
                    m72Var.s = null;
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
            arrayList3.add((ks6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                n72 n72Var = new n72(this);
                n72Var.b(new j72(this.Q, arrayList3), false);
                arrayList.add(n72Var);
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
            float a = ((n72) arrayList.get(i)).a() + f;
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
            i = (int) (((n72) arrayList.get(i2)).a() + i);
        }
        em1 em1Var = this.a;
        if (em1Var.getMeasuredHeight() <= 0) {
            em1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, TLObject.FLAG_30), -2147473649);
        }
        return em1Var.getMeasuredHeight() + i;
    }

    public final void f(n72 n72Var, ks6 ks6Var, int i) {
        ArrayList arrayList = (ArrayList) n72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ks6Var);
        if (((ArrayList) n72Var.k.f).size() == 11) {
            ks6 ks6Var2 = (ks6) ((ArrayList) n72Var.k.f).get(10);
            ((ArrayList) n72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(n72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                n72 n72Var2 = i2 == arrayList2.size() ? null : (n72) arrayList2.get(i2);
                if (n72Var2 == null) {
                    n72 n72Var3 = new n72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ks6Var2);
                    n72Var3.b(new j72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(n72Var2, ks6Var2, 0);
                }
            }
        }
        n72Var.b(n72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            n72 n72Var = (n72) arrayList.get(i2);
            float a = n72Var.a();
            n72Var.a = f;
            n72Var.b = i;
            f += a;
            i += ((ArrayList) n72Var.k.f).size();
        }
    }

    public final void h() {
        p72 p72Var = this.Q;
        ValueAnimator valueAnimator = p72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        p72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        p72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new k72(this, (byte) 0));
        p72Var.a0.addListener(new z81((Object) this, (byte) 19));
        p72Var.a0.setDuration(200L);
        p72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = s62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof cd8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = h72Var.f;
                    boolean z3 = h72Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    cd8 cd8Var = (cd8) childAt;
                    if (w22Var.Z1 != 0 || w22Var.I0) {
                        cd8Var.getCheckBox().setVisibility(8);
                    }
                    ks6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        cd8Var.e(t0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, S == h72Var.b() - 1, w22Var.o1);
                        if ((w22Var.k1 instanceof bw1) && w22Var.X2) {
                            cd8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            cd8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        w22 w22Var = this.Q.d;
        int d = z00.d(45.0f, w22Var.h0 - w22Var.N0(), e);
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
            n72 n72Var = (n72) arrayList.get(i);
            if (((ArrayList) n72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) n72Var.k.f).size();
                n72 n72Var2 = (n72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) n72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ks6) ((ArrayList) n72Var2.k.f).remove(0));
                }
                ((ArrayList) n72Var.k.f).addAll(arrayList2);
                n72Var.b(n72Var.k, true);
                n72Var2.b(n72Var2.k, true);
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
        m72 m72Var;
        float f3 = this.n;
        p72 p72Var = this.Q;
        int computeVerticalScrollOffset = p72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - p72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            n72 n72Var = (n72) arrayList2.get(i4);
            float a = n72Var.a();
            n72Var.a = f4;
            n72Var.b = i5;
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
                    i5 = ((ArrayList) n72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = n72Var.h;
            int i6 = n72Var.l;
            r77 r77Var = n72Var.x;
            o72 o72Var = n72Var.z;
            arrayList = arrayList2;
            float interpolation = n72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - n72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            p72 p72Var2 = o72Var.Q;
            groupHeightUnit = p72Var2.getGroupHeightUnit();
            float previewScale = p72Var2.getPreviewScale() * ol.S1(n72Var.f, n72Var.d, interpolation) * o72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = p72Var2.getPreviewScale() * ol.S1(n72Var.g, n72Var.e, interpolation) * groupHeightUnit;
            if (r77Var != null) {
                f2 = 2.0f;
                n72Var.p = 0.0f;
                float width = o72Var.getWidth();
                float f7 = i6;
                n72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                n72Var.o = (Math.max(f7, previewScale) + o72Var.getWidth()) / 2.0f;
                n72Var.q = Math.max(i6 << 1, previewScale2);
                n72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                r77Var.setBounds((int) n72Var.n, (int) n72Var.p, (int) n72Var.o, (int) n72Var.q);
                r77Var.setAlpha((int) ((n72Var.d <= 0.0f ? 1.0f - interpolation : n72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                r77Var.d(canvas, n72Var.y, null);
                n72Var.p += f7;
                n72Var.n += f7;
                n72Var.q -= f7;
                n72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            n72Var.r = n72Var.o - n72Var.n;
            n72Var.s = n72Var.q - n72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                m72 m72Var2 = (m72) arrayList3.get(i7);
                if (m72Var2 != null && (((m72Var = p72Var2.V) == null || m72Var.b != m72Var2.b) && m72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = n72Var.w;
            RectF rectF = n72Var.t;
            long j = n72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (n72Var.u == null || n72Var.v != j) {
                    n72Var.v = j;
                    n72Var.u = new mqb(e5b.b1(false, of6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, ol.o());
                }
                float M = ol.M(28.0f) + n72Var.u.c;
                float M2 = ol.M(32.0f);
                float f8 = n72Var.n;
                float f9 = n72Var.r;
                float f10 = f2;
                float z3 = cq1.z(f9, M, f10, f8);
                i = size;
                float f11 = n72Var.p;
                i2 = i4;
                float f12 = n72Var.s;
                i3 = i5;
                rectF.set(z3, cq1.z(f12, M2, f10, f11), ig4.e(f9, M, f10, f8), ig4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                mqb mqbVar = n72Var.u;
                float M3 = ol.M(14.0f) + (((n72Var.r / f10) + n72Var.n) - (M / f10));
                float f14 = n72Var.p + (n72Var.s / f10);
                f = a;
                mqbVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) n72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        em1 em1Var = this.a;
        em1Var.k0(f4, em1Var.getMeasuredHeight());
        if (em1Var.T()) {
            em1Var.J(canvas, true);
            em1Var.M(canvas, true);
        }
        em1Var.draw(canvas);
        canvas.restore();
        if (p72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (p72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        em1 em1Var = this.a;
        em1Var.layout(0, 0, em1Var.getMeasuredWidth(), em1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            w22 w22Var = this.Q.d;
            this.s = z00.d(45.0f, w22Var.h0 - w22Var.N0(), e);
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
        n72 n72Var;
        m72 m72Var;
        float f;
        n72 n72Var2;
        m72 m72Var2;
        int action;
        boolean z;
        int i;
        m72 m72Var3;
        int i2;
        bw1 bw1Var;
        m72 m72Var4;
        j72 j72Var;
        ArrayList arrayList;
        m72 m72Var5;
        ValueAnimator valueAnimator;
        j72 j72Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        p72 p72Var = this.Q;
        w22 w22Var = p72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                n72Var = null;
                break;
            }
            n72Var = (n72) arrayList2.get(i6);
            float a = n72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (n72Var != null) {
            ArrayList arrayList3 = n72Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                m72Var = (m72) arrayList3.get(i7);
                if (m72Var != null && m72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        m72Var = null;
        m72 m72Var6 = p72Var.V;
        if (m72Var6 != null) {
            RectF e = m72Var6.e(m72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            n72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                n72 n72Var3 = (n72) arrayList2.get(i8);
                float a2 = n72Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            n72Var2 = n72Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (n72Var2 != null) {
                ArrayList arrayList4 = n72Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                m72Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    m72 m72Var7 = (m72) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (m72Var7 == null || m72Var7 == p72Var.V) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) n72Var2.k.f).contains(m72Var7.b)) {
                            RectF b2 = m72Var7.b();
                            int i11 = m72Var7.i;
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
                            if ((m72Var7.i & 8) > 0) {
                                b2.bottom = n72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    m72Var2 = m72Var7;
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
                if (action == 0 || p72Var.V != null || p72Var.K.J1 || (((valueAnimator = p72Var.a0) != null && valueAnimator.isRunning()) || n72Var == null || m72Var == null || (j72Var2 = n72Var.k) == null || !((ArrayList) j72Var2.f).contains(m72Var.b))) {
                    if (action == 2 || p72Var.V == null || p72Var.W) {
                        if (action == 1) {
                            m72 m72Var8 = p72Var.V;
                            if (m72Var8 != null) {
                                if (n72Var == null || m72Var == null || m72Var == m72Var8) {
                                    if (n72Var2 == null || m72Var2 == null || m72Var2 == m72Var8 || m72Var2.b == m72Var8.b) {
                                        n72Var = null;
                                        m72Var = null;
                                    } else {
                                        n72Var = n72Var2;
                                        m72Var = m72Var2;
                                    }
                                }
                                if (n72Var != null) {
                                    ArrayList arrayList6 = n72Var.h;
                                    if (m72Var != null && m72Var != m72Var8) {
                                        int indexOf = ((ArrayList) m72Var8.a.k.f).indexOf(m72Var8.b);
                                        int indexOf2 = ((ArrayList) n72Var.k.f).indexOf(m72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) p72Var.V.a.k.f).remove(indexOf);
                                            n72 n72Var4 = p72Var.V.a;
                                            n72Var4.b(n72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(n72Var) > arrayList2.indexOf(p72Var.V.a)) {
                                                indexOf2++;
                                            }
                                            f(n72Var, p72Var.V.b, indexOf2);
                                            if (p72Var.V.a != n72Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        m72Var5 = null;
                                                        break;
                                                    }
                                                    m72Var5 = (m72) arrayList6.get(i12);
                                                    if (m72Var5.b == p72Var.V.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (m72Var5 != null) {
                                                    g();
                                                    m72 m72Var9 = p72Var.V;
                                                    n72 n72Var5 = m72Var5.O;
                                                    float f10 = m72Var9.j;
                                                    RectF rectF2 = m72Var9.g;
                                                    m72Var5.j = ol.S1(f10, m72Var9.k, m72Var9.c());
                                                    if (m72Var5.f == null) {
                                                        m72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = m72Var5.f;
                                                    RectF rectF5 = m72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        ol.W1(m72Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = m72Var9.f;
                                                    if (rectF6 != null) {
                                                        ol.W1(m72Var9.c(), rectF6, rectF2, m72Var5.f);
                                                        m72Var5.f.set(rectF3.centerX() - (((m72Var5.f.width() / f) * m72Var9.a.r) / n72Var5.r), rectF3.centerY() - (((m72Var5.f.height() / f) * m72Var9.a.s) / n72Var5.s), (((m72Var5.f.width() / f) * m72Var9.a.r) / n72Var5.r) + rectF3.centerX(), (((m72Var5.f.height() / f) * m72Var9.a.s) / n72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        m72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * m72Var9.a.r) / n72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * m72Var9.a.s) / n72Var5.s), (((rectF2.width() / f) * m72Var9.a.r) / n72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * m72Var9.a.s) / n72Var5.s) + rectF3.centerY());
                                                    }
                                                    m72Var5.j = ol.S1(m72Var5.j, m72Var5.k, m72Var5.c());
                                                    m72Var5.h = SystemClock.elapsedRealtime();
                                                    p72Var.V = m72Var5;
                                                    m72Var5.a = n72Var;
                                                    m72Var5.j = 1.0f;
                                                    m72Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            p72Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(p72Var.e0, false);
                                    }
                                }
                                h();
                            } else if (m72Var8 == null && (m72Var3 = this.G) != null && this.F != null) {
                                if (m72Var3.e && m72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    m72Var3.m = x2;
                                    m72Var3.n = y2;
                                    RectF b3 = m72Var3.b();
                                    m72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) yze.a(m72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(j63.j);
                                    duration.addUpdateListener(new gt1(m72Var3, (byte) 6));
                                    duration.addListener(new z81((Object) m72Var3, (byte) 20));
                                    duration.start();
                                } else {
                                    RectF b4 = m72Var3.b();
                                    RectF rectF7 = ol.P;
                                    float M = b4.right - ol.M(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(M, f11, b4.right, ol.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            n72 n72Var6 = (n72) arrayList2.get(i13);
                                            if (n72Var6 != null && (j72Var = n72Var6.k) != null && (arrayList = (ArrayList) j72Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b5 = w22Var.Z1;
                                        e eVar = w22Var.k1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof bw1) {
                                            bw1Var = (bw1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!w22Var.d3.x()) {
                                                ol.u1(eVar.getFragmentView().findFocus());
                                                w22Var.j(w22Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, p72Var.c);
                                            PhotoViewer.r0().U1(w22Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = w22Var.W2;
                                            boolean z2 = w22Var.X2;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, bw1Var);
                                            p72Var.e0.getClass();
                                            if (ChatAttachAlertPhotoLayout.i0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = w22Var.j0().getText();
                                                r02.v7 = true;
                                                r02.w7 = text;
                                                m72Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = m72Var4;
                                                this.E = 0L;
                                                p72Var.V = m72Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        bw1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!w22Var.d3.x()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, p72Var.c);
                                        PhotoViewer.r0().U1(w22Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = w22Var.W2;
                                        boolean z22 = w22Var.X2;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, bw1Var);
                                        p72Var.e0.getClass();
                                        if (ChatAttachAlertPhotoLayout.i0()) {
                                        }
                                    } else if (p72Var.getSelectedItemsCount() > 1) {
                                        ks6 ks6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(ks6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p72Var.e0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == ks6Var) {
                                                        this.c.put(ks6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            n72 n72Var7 = this.F;
                                            ((ArrayList) n72Var7.k.f).remove(indexOf4);
                                            n72Var7.b(n72Var7.k, true);
                                            j();
                                            i(p72Var.e0, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            p72Var.N.k(0L, 82, ks6Var, null, null, new dt6((Object) this, (Object) n72Var7, (Object) ks6Var, indexOf4, (byte) 15));
                                            postDelayed(new ge((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = p72Var.a0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    m72Var4 = null;
                                    this.G = m72Var4;
                                    this.E = 0L;
                                    p72Var.V = m72Var4;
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
                    p72Var.P = x;
                    p72Var.Q = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = n72Var;
                    this.G = m72Var;
                    p72Var.P = x;
                    p72Var.Q = y;
                    p72Var.V = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    ol.e3(new kg2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            n72Var2 = null;
        }
        m72Var2 = null;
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
