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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s92 extends ViewGroup {
    public long H;
    public r92 I;
    public q92 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final p92 R;
    public int S;
    public final /* synthetic */ t92 T;
    public final do1 a;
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
    public s92(t92 t92Var, Context context) {
        super(context);
        this.T = t92Var;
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
        this.R = new p92(this);
        this.S = 0;
        setWillNotDraw(false);
        do1 do1Var = new do1(t92Var.M, context, true);
        this.a = do1Var;
        do1Var.setCustomText(uo6.M0(2131753913, null));
        addView(do1Var);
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
            ArrayList arrayList2 = (ArrayList) ((r92) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    l17 l17Var = (l17) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(l17Var)) {
                        Object obj = hashMap.get(l17Var);
                        this.f.put(obj, l17Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == l17Var) {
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
                                        if ((value2 instanceof l17) && (str = ((l17) value2).I) != null && l17Var != null && str.equals(l17Var.I)) {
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
        t92 t92Var = this.T;
        q92 q92Var = t92Var.b0;
        PointF pointF = this.O;
        if (q92Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (t92Var.c0) {
            RectF e = q92Var.e(q92Var.c());
            RectF e2 = t92Var.b0.e(1.0f);
            pointF.x = cn.V1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = cn.V1((e.height() / 2.0f) + t92Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = q92Var.e(q92Var.c());
        RectF e4 = t92Var.b0.e(1.0f);
        pointF.x = cn.V1((e3.width() / 2.0f) + e4.left, t92Var.S - ((t92Var.V - 0.5f) * t92Var.W), this.K);
        pointF.y = cn.V1((e3.height() / 2.0f) + t92Var.b0.a.a + e4.top, (t92Var.T - ((t92Var.U - 0.5f) * t92Var.a0)) + t92Var.e0, this.K);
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
            ArrayList arrayList2 = ((r92) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                q92 q92Var = (q92) arrayList2.get(i2);
                y7b y7bVar = q92Var.s;
                if (y7bVar != null) {
                    y7bVar.b(q92Var.O.z);
                    q92Var.s = null;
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
            arrayList3.add((l17) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                r92 r92Var = new r92(this);
                r92Var.b(new n92(this.T, arrayList3), false);
                arrayList.add(r92Var);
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
            float a = ((r92) arrayList.get(i)).a() + f;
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
            i = (int) (((r92) arrayList.get(i2)).a() + i);
        }
        do1 do1Var = this.a;
        if (do1Var.getMeasuredHeight() <= 0) {
            do1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return do1Var.getMeasuredHeight() + i;
    }

    public final void f(r92 r92Var, l17 l17Var, int i) {
        ArrayList arrayList = (ArrayList) r92Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), l17Var);
        if (((ArrayList) r92Var.k.f).size() == 11) {
            l17 l17Var2 = (l17) ((ArrayList) r92Var.k.f).get(10);
            ((ArrayList) r92Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(r92Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                r92 r92Var2 = i2 == arrayList2.size() ? null : (r92) arrayList2.get(i2);
                if (r92Var2 == null) {
                    r92 r92Var3 = new r92(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(l17Var2);
                    r92Var3.b(new n92(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(r92Var2, l17Var2, 0);
                }
            }
        }
        r92Var.b(r92Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            r92 r92Var = (r92) arrayList.get(i2);
            float a = r92Var.a();
            r92Var.a = f;
            r92Var.b = i;
            f += a;
            i += ((ArrayList) r92Var.k.f).size();
        }
    }

    public final void h() {
        t92 t92Var = this.T;
        ValueAnimator valueAnimator = t92Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        t92Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        t92Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new o92(this, (byte) 0));
        t92Var.d0.addListener(new p01(this, (byte) 22));
        t92Var.d0.setDuration(200L);
        t92Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = v82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = v82Var.getChildAt(i);
                if (childAt instanceof yn8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = l92Var.f;
                    boolean z3 = l92Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    yn8 yn8Var = (yn8) childAt;
                    if (y42Var.c2 != 0 || y42Var.L0) {
                        yn8Var.getCheckBox().setVisibility(8);
                    }
                    l17 x0 = chatAttachAlertPhotoLayout.x0(U);
                    if (x0 != null) {
                        int i2 = x0.C;
                        yn8Var.h(x0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == l92Var.b() - 1, y42Var.r1);
                        if ((y42Var.n1 instanceof wx1) && y42Var.a3) {
                            yn8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            yn8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        y42 y42Var = this.T.d;
        int d = y50.d(45.0f, y42Var.k0 - y42Var.N0(), e);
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
            r92 r92Var = (r92) arrayList.get(i);
            if (((ArrayList) r92Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) r92Var.k.f).size();
                r92 r92Var2 = (r92) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) r92Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((l17) ((ArrayList) r92Var2.k.f).remove(0));
                }
                ((ArrayList) r92Var.k.f).addAll(arrayList2);
                r92Var.b(r92Var.k, true);
                r92Var2.b(r92Var2.k, true);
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
        q92 q92Var;
        float f3 = this.n;
        t92 t92Var = this.T;
        int computeVerticalScrollOffset = t92Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - t92Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - t92Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            r92 r92Var = (r92) arrayList2.get(i4);
            float a = r92Var.a();
            r92Var.a = f4;
            r92Var.b = i5;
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
                    i5 = ((ArrayList) r92Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = r92Var.h;
            int i6 = r92Var.l;
            qg7 qg7Var = r92Var.x;
            s92 s92Var = r92Var.z;
            arrayList = arrayList2;
            float interpolation = r92Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - r92Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            t92 t92Var2 = s92Var.T;
            groupHeightUnit = t92Var2.getGroupHeightUnit();
            float previewScale = t92Var2.getPreviewScale() * cn.V1(r92Var.f, r92Var.d, interpolation) * s92Var.getWidth();
            boolean z2 = z;
            float previewScale2 = t92Var2.getPreviewScale() * cn.V1(r92Var.g, r92Var.e, interpolation) * groupHeightUnit;
            if (qg7Var != null) {
                f2 = 2.0f;
                r92Var.p = 0.0f;
                float width = s92Var.getWidth();
                float f7 = i6;
                r92Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                r92Var.o = (Math.max(f7, previewScale) + s92Var.getWidth()) / 2.0f;
                r92Var.q = Math.max(i6 << 1, previewScale2);
                r92Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                qg7Var.setBounds((int) r92Var.n, (int) r92Var.p, (int) r92Var.o, (int) r92Var.q);
                qg7Var.setAlpha((int) ((r92Var.d <= 0.0f ? 1.0f - interpolation : r92Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                qg7Var.d(canvas, r92Var.y, null);
                r92Var.p += f7;
                r92Var.n += f7;
                r92Var.q -= f7;
                r92Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            r92Var.r = r92Var.o - r92Var.n;
            r92Var.s = r92Var.q - r92Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                q92 q92Var2 = (q92) arrayList3.get(i7);
                if (q92Var2 != null && (((q92Var = t92Var2.b0) == null || q92Var.b != q92Var2.b) && q92Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = r92Var.w;
            RectF rectF = r92Var.t;
            long j = r92Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (r92Var.u == null || r92Var.v != j) {
                    r92Var.v = j;
                    r92Var.u = new t3c(eib.j1(false, uo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cn.o());
                }
                float M = cn.M(28.0f) + r92Var.u.c;
                float M2 = cn.M(32.0f);
                float f8 = r92Var.n;
                float f9 = r92Var.r;
                float f10 = f2;
                float x = bs1.x(f9, M, f10, f8);
                i = size;
                float f11 = r92Var.p;
                i2 = i4;
                float f12 = r92Var.s;
                i3 = i5;
                rectF.set(x, bs1.x(f12, M2, f10, f11), pl4.x(f9, M, f10, f8), pl4.x(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                t3c t3cVar = r92Var.u;
                float M3 = cn.M(14.0f) + (((r92Var.r / f10) + r92Var.n) - (M / f10));
                float f14 = r92Var.p + (r92Var.s / f10);
                f = a;
                t3cVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) r92Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        do1 do1Var = this.a;
        do1Var.f0(f4, do1Var.getMeasuredHeight());
        if (do1Var.T()) {
            do1Var.D(canvas, true);
            do1Var.J(canvas, true);
        }
        do1Var.draw(canvas);
        canvas.restore();
        if (t92Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (t92Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        do1 do1Var = this.a;
        do1Var.layout(0, 0, do1Var.getMeasuredWidth(), do1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            y42 y42Var = this.T.d;
            this.s = y50.d(45.0f, y42Var.k0 - y42Var.N0(), e);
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
        r92 r92Var;
        q92 q92Var;
        float f;
        r92 r92Var2;
        q92 q92Var2;
        int action;
        boolean z;
        int i;
        q92 q92Var3;
        int i2;
        wx1 wx1Var;
        q92 q92Var4;
        n92 n92Var;
        ArrayList arrayList;
        int i3;
        int i4;
        q92 q92Var5;
        ValueAnimator valueAnimator;
        n92 n92Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        t92 t92Var = this.T;
        y42 y42Var = t92Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                r92Var = null;
                break;
            }
            r92Var = (r92) arrayList2.get(i8);
            float a = r92Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (r92Var != null) {
            ArrayList arrayList3 = r92Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                q92Var = (q92) arrayList3.get(i9);
                if (q92Var != null && q92Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        q92Var = null;
        q92 q92Var6 = t92Var.b0;
        if (q92Var6 != null) {
            RectF e = q92Var6.e(q92Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            r92Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                r92 r92Var3 = (r92) arrayList2.get(i10);
                float a2 = r92Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            r92Var2 = r92Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (r92Var2 != null) {
                ArrayList arrayList4 = r92Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                q92Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    q92 q92Var7 = (q92) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (q92Var7 == null || q92Var7 == t92Var.b0) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) r92Var2.k.f).contains(q92Var7.b)) {
                            RectF b2 = q92Var7.b();
                            int i13 = q92Var7.i;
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
                            if ((q92Var7.i & 8) > 0) {
                                b2.bottom = r92Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    q92Var2 = q92Var7;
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
                if (action == 0 || t92Var.b0 != null || t92Var.N.M1 || (((valueAnimator = t92Var.d0) != null && valueAnimator.isRunning()) || r92Var == null || q92Var == null || (n92Var2 = r92Var.k) == null || !((ArrayList) n92Var2.f).contains(q92Var.b))) {
                    if (action == 2 || t92Var.b0 == null || t92Var.c0) {
                        if (action == 1) {
                            q92 q92Var8 = t92Var.b0;
                            if (q92Var8 != null) {
                                if (r92Var == null || q92Var == null || q92Var == q92Var8) {
                                    if (r92Var2 == null || q92Var2 == null || q92Var2 == q92Var8 || q92Var2.b == q92Var8.b) {
                                        r92Var = null;
                                        q92Var = null;
                                    } else {
                                        r92Var = r92Var2;
                                        q92Var = q92Var2;
                                    }
                                }
                                if (r92Var != null) {
                                    ArrayList arrayList6 = r92Var.h;
                                    if (q92Var != null && q92Var != q92Var8) {
                                        int indexOf = ((ArrayList) q92Var8.a.k.f).indexOf(q92Var8.b);
                                        int indexOf2 = ((ArrayList) r92Var.k.f).indexOf(q92Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) t92Var.b0.a.k.f).remove(indexOf);
                                            r92 r92Var4 = t92Var.b0.a;
                                            r92Var4.b(r92Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(r92Var) > arrayList2.indexOf(t92Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(r92Var, t92Var.b0.b, indexOf2);
                                            if (t92Var.b0.a != r92Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        q92Var5 = null;
                                                        break;
                                                    }
                                                    q92Var5 = (q92) arrayList6.get(i14);
                                                    if (q92Var5.b == t92Var.b0.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (q92Var5 != null) {
                                                    g();
                                                    q92 q92Var9 = t92Var.b0;
                                                    r92 r92Var5 = q92Var5.O;
                                                    float f10 = q92Var9.j;
                                                    RectF rectF2 = q92Var9.g;
                                                    q92Var5.j = cn.V1(f10, q92Var9.k, q92Var9.c());
                                                    if (q92Var5.f == null) {
                                                        q92Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = q92Var5.f;
                                                    RectF rectF5 = q92Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        cn.Z1(q92Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = q92Var9.f;
                                                    if (rectF6 != null) {
                                                        cn.Z1(q92Var9.c(), rectF6, rectF2, q92Var5.f);
                                                        q92Var5.f.set(rectF3.centerX() - (((q92Var5.f.width() / f) * q92Var9.a.r) / r92Var5.r), rectF3.centerY() - (((q92Var5.f.height() / f) * q92Var9.a.s) / r92Var5.s), (((q92Var5.f.width() / f) * q92Var9.a.r) / r92Var5.r) + rectF3.centerX(), (((q92Var5.f.height() / f) * q92Var9.a.s) / r92Var5.s) + rectF3.centerY());
                                                    } else {
                                                        q92Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * q92Var9.a.r) / r92Var5.r), rectF3.centerY() - (((rectF2.height() / f) * q92Var9.a.s) / r92Var5.s), (((rectF2.width() / f) * q92Var9.a.r) / r92Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * q92Var9.a.s) / r92Var5.s) + rectF3.centerY());
                                                    }
                                                    q92Var5.j = cn.V1(q92Var5.j, q92Var5.k, q92Var5.c());
                                                    q92Var5.h = SystemClock.elapsedRealtime();
                                                    t92Var.b0 = q92Var5;
                                                    q92Var5.a = r92Var;
                                                    q92Var5.j = 1.0f;
                                                    q92Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    t92Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(t92Var.h0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        t92Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(t92Var.h0, false);
                                    }
                                }
                                h();
                            } else if (q92Var8 == null && (q92Var3 = this.J) != null && this.I != null) {
                                if (q92Var3.e && q92Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    q92Var3.m = x2;
                                    q92Var3.n = y2;
                                    RectF b3 = q92Var3.b();
                                    q92Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) igf.a(q92Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(k93.j);
                                    duration.addUpdateListener(new av1(q92Var3, (byte) 7));
                                    duration.addListener(new p01(q92Var3, (byte) 23));
                                    duration.start();
                                } else {
                                    RectF b4 = q92Var3.b();
                                    RectF rectF7 = cn.P;
                                    float M = b4.right - cn.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, cn.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            r92 r92Var6 = (r92) arrayList2.get(i15);
                                            if (r92Var6 != null && (n92Var = r92Var6.k) != null && (arrayList = (ArrayList) n92Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = y42Var.c2;
                                        e eVar = y42Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof wx1) {
                                            wx1Var = (wx1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.R();
                                            }
                                            if (!y42Var.g3.K()) {
                                                cn.x1(eVar.getFragmentView().findFocus());
                                                y42Var.j(y42Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().U1(null, eVar, t92Var.c);
                                            PhotoViewer.r0().V1(y42Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i16 = y42Var.Z2;
                                            boolean z2 = y42Var.a3;
                                            r0.h = i16;
                                            r0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.r0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, wx1Var);
                                            t92Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.j0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = y42Var.i0().getText();
                                                r02.z7 = true;
                                                r02.A7 = text;
                                                q92Var4 = null;
                                                r02.K1(null, text, false, false);
                                                r02.F2(null);
                                                this.J = q92Var4;
                                                this.H = 0L;
                                                t92Var.b0 = q92Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        wx1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!y42Var.g3.K()) {
                                        }
                                        PhotoViewer.r0().U1(null, eVar, t92Var.c);
                                        PhotoViewer.r0().V1(y42Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i162 = y42Var.Z2;
                                        boolean z22 = y42Var.a3;
                                        r03.h = i162;
                                        r03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.r0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, wx1Var);
                                        t92Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.j0()) {
                                        }
                                    } else if (t92Var.getSelectedItemsCount() > 1) {
                                        l17 l17Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(l17Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t92Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == l17Var) {
                                                        this.c.put(l17Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            r92 r92Var7 = this.I;
                                            ((ArrayList) r92Var7.k.f).remove(indexOf4);
                                            r92Var7.b(r92Var7.k, true);
                                            j();
                                            i(t92Var.h0, false);
                                            int i18 = this.S + 1;
                                            this.S = i18;
                                            t92Var.Q.k(0L, 82, l17Var, null, null, new g27((Object) this, (Object) r92Var7, (Object) l17Var, indexOf4, (byte) 15));
                                            postDelayed(new cf((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = t92Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    q92Var4 = null;
                                    this.J = q92Var4;
                                    this.H = 0L;
                                    t92Var.b0 = q92Var4;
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
                    t92Var.S = x;
                    t92Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = r92Var;
                    this.J = q92Var;
                    t92Var.S = x;
                    t92Var.T = y;
                    t92Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    cn.h3(new gj2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            r92Var2 = null;
        }
        q92Var2 = null;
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
