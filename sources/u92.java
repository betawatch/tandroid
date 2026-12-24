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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u92 extends ViewGroup {
    public long H;
    public t92 I;
    public s92 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final r92 R;
    public int S;
    public final /* synthetic */ v92 T;
    public final fo1 a;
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
    public u92(v92 v92Var, Context context) {
        super(context);
        this.T = v92Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = cn.M(16.0f);
        this.r = cn.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 18);
        this.R = new r92(this);
        this.S = 0;
        setWillNotDraw(false);
        fo1 fo1Var = new fo1(v92Var.M, context, true);
        this.a = fo1Var;
        fo1Var.setCustomText(xo6.M0(2131753913, null));
        addView(fo1Var);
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
            ArrayList arrayList2 = (ArrayList) ((t92) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    a27 a27Var = (a27) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(a27Var)) {
                        Object obj = hashMap.get(a27Var);
                        this.f.put(obj, a27Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == a27Var) {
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
                                        if ((value2 instanceof a27) && (str = ((a27) value2).I) != null && a27Var != null && str.equals(a27Var.I)) {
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
        v92 v92Var = this.T;
        s92 s92Var = v92Var.b0;
        PointF pointF = this.O;
        if (s92Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (v92Var.c0) {
            RectF e = s92Var.e(s92Var.c());
            RectF e2 = v92Var.b0.e(1.0f);
            pointF.x = cn.V1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = cn.V1((e.height() / 2.0f) + v92Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = s92Var.e(s92Var.c());
        RectF e4 = v92Var.b0.e(1.0f);
        pointF.x = cn.V1((e3.width() / 2.0f) + e4.left, v92Var.S - ((v92Var.V - 0.5f) * v92Var.W), this.K);
        pointF.y = cn.V1((e3.height() / 2.0f) + v92Var.b0.a.a + e4.top, (v92Var.T - ((v92Var.U - 0.5f) * v92Var.a0)) + v92Var.e0, this.K);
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
            ArrayList arrayList2 = ((t92) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                s92 s92Var = (s92) arrayList2.get(i2);
                x8b x8bVar = s92Var.s;
                if (x8bVar != null) {
                    x8bVar.b(s92Var.O.z);
                    s92Var.s = null;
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
            arrayList3.add((a27) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                t92 t92Var = new t92(this);
                t92Var.b(new p92(this.T, arrayList3), false);
                arrayList.add(t92Var);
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
            float a = ((t92) arrayList.get(i)).a() + f;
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
            i = (int) (((t92) arrayList.get(i2)).a() + i);
        }
        fo1 fo1Var = this.a;
        if (fo1Var.getMeasuredHeight() <= 0) {
            fo1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return fo1Var.getMeasuredHeight() + i;
    }

    public final void f(t92 t92Var, a27 a27Var, int i) {
        ArrayList arrayList = (ArrayList) t92Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), a27Var);
        if (((ArrayList) t92Var.k.f).size() == 11) {
            a27 a27Var2 = (a27) ((ArrayList) t92Var.k.f).get(10);
            ((ArrayList) t92Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(t92Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                t92 t92Var2 = i2 == arrayList2.size() ? null : (t92) arrayList2.get(i2);
                if (t92Var2 == null) {
                    t92 t92Var3 = new t92(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(a27Var2);
                    t92Var3.b(new p92(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(t92Var2, a27Var2, 0);
                }
            }
        }
        t92Var.b(t92Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t92 t92Var = (t92) arrayList.get(i2);
            float a = t92Var.a();
            t92Var.a = f;
            t92Var.b = i;
            f += a;
            i += ((ArrayList) t92Var.k.f).size();
        }
    }

    public final void h() {
        v92 v92Var = this.T;
        ValueAnimator valueAnimator = v92Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        v92Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        v92Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new q92(this, (byte) 0));
        v92Var.d0.addListener(new q01(this, (byte) 22));
        v92Var.d0.setDuration(200L);
        v92Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = x82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = n92Var.f;
                    boolean z3 = n92Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    yo8 yo8Var = (yo8) childAt;
                    if (a52Var.c2 != 0 || a52Var.L0) {
                        yo8Var.getCheckBox().setVisibility(8);
                    }
                    a27 x0 = chatAttachAlertPhotoLayout.x0(U);
                    if (x0 != null) {
                        int i2 = x0.C;
                        yo8Var.h(x0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == n92Var.b() - 1, a52Var.r1);
                        if ((a52Var.n1 instanceof yx1) && a52Var.a3) {
                            yo8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            yo8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        a52 a52Var = this.T.d;
        int d = y50.d(45.0f, a52Var.k0 - a52Var.N0(), e);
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
            t92 t92Var = (t92) arrayList.get(i);
            if (((ArrayList) t92Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) t92Var.k.f).size();
                t92 t92Var2 = (t92) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) t92Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((a27) ((ArrayList) t92Var2.k.f).remove(0));
                }
                ((ArrayList) t92Var.k.f).addAll(arrayList2);
                t92Var.b(t92Var.k, true);
                t92Var2.b(t92Var2.k, true);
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
        s92 s92Var;
        float f3 = this.n;
        v92 v92Var = this.T;
        int computeVerticalScrollOffset = v92Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - v92Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - v92Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            t92 t92Var = (t92) arrayList2.get(i4);
            float a = t92Var.a();
            t92Var.a = f4;
            t92Var.b = i5;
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
                    i5 = ((ArrayList) t92Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = t92Var.h;
            int i6 = t92Var.l;
            fh7 fh7Var = t92Var.x;
            u92 u92Var = t92Var.z;
            arrayList = arrayList2;
            float interpolation = t92Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - t92Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            v92 v92Var2 = u92Var.T;
            groupHeightUnit = v92Var2.getGroupHeightUnit();
            float previewScale = v92Var2.getPreviewScale() * cn.V1(t92Var.f, t92Var.d, interpolation) * u92Var.getWidth();
            boolean z2 = z;
            float previewScale2 = v92Var2.getPreviewScale() * cn.V1(t92Var.g, t92Var.e, interpolation) * groupHeightUnit;
            if (fh7Var != null) {
                f2 = 2.0f;
                t92Var.p = 0.0f;
                float width = u92Var.getWidth();
                float f7 = i6;
                t92Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                t92Var.o = (Math.max(f7, previewScale) + u92Var.getWidth()) / 2.0f;
                t92Var.q = Math.max(i6 << 1, previewScale2);
                t92Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                fh7Var.setBounds((int) t92Var.n, (int) t92Var.p, (int) t92Var.o, (int) t92Var.q);
                fh7Var.setAlpha((int) ((t92Var.d <= 0.0f ? 1.0f - interpolation : t92Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                fh7Var.d(canvas, t92Var.y, null);
                t92Var.p += f7;
                t92Var.n += f7;
                t92Var.q -= f7;
                t92Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            t92Var.r = t92Var.o - t92Var.n;
            t92Var.s = t92Var.q - t92Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                s92 s92Var2 = (s92) arrayList3.get(i7);
                if (s92Var2 != null && (((s92Var = v92Var2.b0) == null || s92Var.b != s92Var2.b) && s92Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = t92Var.w;
            RectF rectF = t92Var.t;
            long j = t92Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (t92Var.u == null || t92Var.v != j) {
                    t92Var.v = j;
                    t92Var.u = new z4c(djb.j1(false, xo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cn.o());
                }
                float M = cn.M(28.0f) + t92Var.u.c;
                float M2 = cn.M(32.0f);
                float f8 = t92Var.n;
                float f9 = t92Var.r;
                float f10 = f2;
                float x = ds1.x(f9, M, f10, f8);
                i = size;
                float f11 = t92Var.p;
                i2 = i4;
                float f12 = t92Var.s;
                i3 = i5;
                rectF.set(x, ds1.x(f12, M2, f10, f11), rl4.x(f9, M, f10, f8), rl4.x(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                z4c z4cVar = t92Var.u;
                float M3 = cn.M(14.0f) + (((t92Var.r / f10) + t92Var.n) - (M / f10));
                float f14 = t92Var.p + (t92Var.s / f10);
                f = a;
                z4cVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) t92Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fo1 fo1Var = this.a;
        fo1Var.f0(f4, fo1Var.getMeasuredHeight());
        if (fo1Var.T()) {
            fo1Var.D(canvas, true);
            fo1Var.J(canvas, true);
        }
        fo1Var.draw(canvas);
        canvas.restore();
        if (v92Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (v92Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fo1 fo1Var = this.a;
        fo1Var.layout(0, 0, fo1Var.getMeasuredWidth(), fo1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            a52 a52Var = this.T.d;
            this.s = y50.d(45.0f, a52Var.k0 - a52Var.N0(), e);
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
        t92 t92Var;
        s92 s92Var;
        float f;
        t92 t92Var2;
        s92 s92Var2;
        int action;
        boolean z;
        int i;
        s92 s92Var3;
        int i2;
        yx1 yx1Var;
        s92 s92Var4;
        p92 p92Var;
        ArrayList arrayList;
        int i3;
        int i4;
        s92 s92Var5;
        ValueAnimator valueAnimator;
        p92 p92Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        v92 v92Var = this.T;
        a52 a52Var = v92Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                t92Var = null;
                break;
            }
            t92Var = (t92) arrayList2.get(i8);
            float a = t92Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (t92Var != null) {
            ArrayList arrayList3 = t92Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                s92Var = (s92) arrayList3.get(i9);
                if (s92Var != null && s92Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        s92Var = null;
        s92 s92Var6 = v92Var.b0;
        if (s92Var6 != null) {
            RectF e = s92Var6.e(s92Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            t92Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                t92 t92Var3 = (t92) arrayList2.get(i10);
                float a2 = t92Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            t92Var2 = t92Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (t92Var2 != null) {
                ArrayList arrayList4 = t92Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                s92Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    s92 s92Var7 = (s92) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (s92Var7 == null || s92Var7 == v92Var.b0) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) t92Var2.k.f).contains(s92Var7.b)) {
                            RectF b2 = s92Var7.b();
                            int i13 = s92Var7.i;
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
                            if ((s92Var7.i & 8) > 0) {
                                b2.bottom = t92Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    s92Var2 = s92Var7;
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
                if (action == 0 || v92Var.b0 != null || v92Var.N.M1 || (((valueAnimator = v92Var.d0) != null && valueAnimator.isRunning()) || t92Var == null || s92Var == null || (p92Var2 = t92Var.k) == null || !((ArrayList) p92Var2.f).contains(s92Var.b))) {
                    if (action == 2 || v92Var.b0 == null || v92Var.c0) {
                        if (action == 1) {
                            s92 s92Var8 = v92Var.b0;
                            if (s92Var8 != null) {
                                if (t92Var == null || s92Var == null || s92Var == s92Var8) {
                                    if (t92Var2 == null || s92Var2 == null || s92Var2 == s92Var8 || s92Var2.b == s92Var8.b) {
                                        t92Var = null;
                                        s92Var = null;
                                    } else {
                                        t92Var = t92Var2;
                                        s92Var = s92Var2;
                                    }
                                }
                                if (t92Var != null) {
                                    ArrayList arrayList6 = t92Var.h;
                                    if (s92Var != null && s92Var != s92Var8) {
                                        int indexOf = ((ArrayList) s92Var8.a.k.f).indexOf(s92Var8.b);
                                        int indexOf2 = ((ArrayList) t92Var.k.f).indexOf(s92Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) v92Var.b0.a.k.f).remove(indexOf);
                                            t92 t92Var4 = v92Var.b0.a;
                                            t92Var4.b(t92Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(t92Var) > arrayList2.indexOf(v92Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(t92Var, v92Var.b0.b, indexOf2);
                                            if (v92Var.b0.a != t92Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        s92Var5 = null;
                                                        break;
                                                    }
                                                    s92Var5 = (s92) arrayList6.get(i14);
                                                    if (s92Var5.b == v92Var.b0.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (s92Var5 != null) {
                                                    g();
                                                    s92 s92Var9 = v92Var.b0;
                                                    t92 t92Var5 = s92Var5.O;
                                                    float f10 = s92Var9.j;
                                                    RectF rectF2 = s92Var9.g;
                                                    s92Var5.j = cn.V1(f10, s92Var9.k, s92Var9.c());
                                                    if (s92Var5.f == null) {
                                                        s92Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = s92Var5.f;
                                                    RectF rectF5 = s92Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        cn.Z1(s92Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = s92Var9.f;
                                                    if (rectF6 != null) {
                                                        cn.Z1(s92Var9.c(), rectF6, rectF2, s92Var5.f);
                                                        s92Var5.f.set(rectF3.centerX() - (((s92Var5.f.width() / f) * s92Var9.a.r) / t92Var5.r), rectF3.centerY() - (((s92Var5.f.height() / f) * s92Var9.a.s) / t92Var5.s), (((s92Var5.f.width() / f) * s92Var9.a.r) / t92Var5.r) + rectF3.centerX(), (((s92Var5.f.height() / f) * s92Var9.a.s) / t92Var5.s) + rectF3.centerY());
                                                    } else {
                                                        s92Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * s92Var9.a.r) / t92Var5.r), rectF3.centerY() - (((rectF2.height() / f) * s92Var9.a.s) / t92Var5.s), (((rectF2.width() / f) * s92Var9.a.r) / t92Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * s92Var9.a.s) / t92Var5.s) + rectF3.centerY());
                                                    }
                                                    s92Var5.j = cn.V1(s92Var5.j, s92Var5.k, s92Var5.c());
                                                    s92Var5.h = SystemClock.elapsedRealtime();
                                                    v92Var.b0 = s92Var5;
                                                    s92Var5.a = t92Var;
                                                    s92Var5.j = 1.0f;
                                                    s92Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    v92Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(v92Var.h0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        v92Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(v92Var.h0, false);
                                    }
                                }
                                h();
                            } else if (s92Var8 == null && (s92Var3 = this.J) != null && this.I != null) {
                                if (s92Var3.e && s92Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    s92Var3.m = x2;
                                    s92Var3.n = y2;
                                    RectF b3 = s92Var3.b();
                                    s92Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) qhf.a(s92Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(m93.j);
                                    duration.addUpdateListener(new cv1(s92Var3, (byte) 7));
                                    duration.addListener(new q01(s92Var3, (byte) 23));
                                    duration.start();
                                } else {
                                    RectF b4 = s92Var3.b();
                                    RectF rectF7 = cn.P;
                                    float M = b4.right - cn.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, cn.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            t92 t92Var6 = (t92) arrayList2.get(i15);
                                            if (t92Var6 != null && (p92Var = t92Var6.k) != null && (arrayList = (ArrayList) p92Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = a52Var.c2;
                                        e eVar = a52Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof yx1) {
                                            yx1Var = (yx1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.R();
                                            }
                                            if (!a52Var.g3.K()) {
                                                cn.x1(eVar.getFragmentView().findFocus());
                                                a52Var.j(a52Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().U1(null, eVar, v92Var.c);
                                            PhotoViewer.r0().V1(a52Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i16 = a52Var.Z2;
                                            boolean z2 = a52Var.a3;
                                            r0.h = i16;
                                            r0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.r0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, yx1Var);
                                            v92Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.j0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = a52Var.i0().getText();
                                                r02.z7 = true;
                                                r02.A7 = text;
                                                s92Var4 = null;
                                                r02.K1(null, text, false, false);
                                                r02.F2(null);
                                                this.J = s92Var4;
                                                this.H = 0L;
                                                v92Var.b0 = s92Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        yx1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!a52Var.g3.K()) {
                                        }
                                        PhotoViewer.r0().U1(null, eVar, v92Var.c);
                                        PhotoViewer.r0().V1(a52Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i162 = a52Var.Z2;
                                        boolean z22 = a52Var.a3;
                                        r03.h = i162;
                                        r03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.r0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, yx1Var);
                                        v92Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.j0()) {
                                        }
                                    } else if (v92Var.getSelectedItemsCount() > 1) {
                                        a27 a27Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(a27Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v92Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == a27Var) {
                                                        this.c.put(a27Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            t92 t92Var7 = this.I;
                                            ((ArrayList) t92Var7.k.f).remove(indexOf4);
                                            t92Var7.b(t92Var7.k, true);
                                            j();
                                            i(v92Var.h0, false);
                                            int i18 = this.S + 1;
                                            this.S = i18;
                                            v92Var.Q.k(0L, 82, a27Var, null, null, new u27((Object) this, (Object) t92Var7, (Object) a27Var, indexOf4, (byte) 15));
                                            postDelayed(new cf((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = v92Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    s92Var4 = null;
                                    this.J = s92Var4;
                                    this.H = 0L;
                                    v92Var.b0 = s92Var4;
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
                    v92Var.S = x;
                    v92Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = t92Var;
                    this.J = s92Var;
                    v92Var.S = x;
                    v92Var.T = y;
                    v92Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    cn.h3(new ij2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            t92Var2 = null;
        }
        s92Var2 = null;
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
