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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class p72 extends ViewGroup {
    public long E;
    public o72 F;
    public n72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final m72 O;
    public int P;
    public final /* synthetic */ q72 Q;
    public final fm1 a;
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
    public p72(q72 q72Var, Context context) {
        super(context);
        this.Q = q72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = pl.M(16.0f);
        this.r = pl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new m72(this);
        this.P = 0;
        setWillNotDraw(false);
        fm1 fm1Var = new fm1(q72Var.J, context, true);
        this.a = fm1Var;
        fm1Var.setCustomText(qf6.M0(2131753945, null));
        addView(fm1Var);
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
            ArrayList arrayList2 = (ArrayList) ((o72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ms6 ms6Var = (ms6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ms6Var)) {
                        Object obj = hashMap.get(ms6Var);
                        this.f.put(obj, ms6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ms6Var) {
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
                                        if ((value2 instanceof ms6) && (str = ((ms6) value2).I) != null && ms6Var != null && str.equals(ms6Var.I)) {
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
        q72 q72Var = this.Q;
        n72 n72Var = q72Var.V;
        PointF pointF = this.L;
        if (n72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (q72Var.W) {
            RectF e = n72Var.e(n72Var.c());
            RectF e2 = q72Var.V.e(1.0f);
            pointF.x = pl.T1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = pl.T1((e.height() / 2.0f) + q72Var.V.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = n72Var.e(n72Var.c());
        RectF e4 = q72Var.V.e(1.0f);
        pointF.x = pl.T1((e3.width() / 2.0f) + e4.left, q72Var.P - ((q72Var.S - 0.5f) * q72Var.T), this.H);
        pointF.y = pl.T1((e3.height() / 2.0f) + q72Var.V.a.a + e4.top, (q72Var.Q - ((q72Var.R - 0.5f) * q72Var.U)) + q72Var.b0, this.H);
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
            ArrayList arrayList2 = ((o72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                n72 n72Var = (n72) arrayList2.get(i2);
                eva evaVar = n72Var.s;
                if (evaVar != null) {
                    evaVar.b(n72Var.O.z);
                    n72Var.s = null;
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
            arrayList3.add((ms6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                o72 o72Var = new o72(this);
                o72Var.b(new k72(this.Q, arrayList3), false);
                arrayList.add(o72Var);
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
            float a = ((o72) arrayList.get(i)).a() + f;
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
            i = (int) (((o72) arrayList.get(i2)).a() + i);
        }
        fm1 fm1Var = this.a;
        if (fm1Var.getMeasuredHeight() <= 0) {
            fm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, TLObject.FLAG_30), -2147473649);
        }
        return fm1Var.getMeasuredHeight() + i;
    }

    public final void f(o72 o72Var, ms6 ms6Var, int i) {
        ArrayList arrayList = (ArrayList) o72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ms6Var);
        if (((ArrayList) o72Var.k.f).size() == 11) {
            ms6 ms6Var2 = (ms6) ((ArrayList) o72Var.k.f).get(10);
            ((ArrayList) o72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(o72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                o72 o72Var2 = i2 == arrayList2.size() ? null : (o72) arrayList2.get(i2);
                if (o72Var2 == null) {
                    o72 o72Var3 = new o72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ms6Var2);
                    o72Var3.b(new k72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(o72Var2, ms6Var2, 0);
                }
            }
        }
        o72Var.b(o72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            o72 o72Var = (o72) arrayList.get(i2);
            float a = o72Var.a();
            o72Var.a = f;
            o72Var.b = i;
            f += a;
            i += ((ArrayList) o72Var.k.f).size();
        }
    }

    public final void h() {
        q72 q72Var = this.Q;
        ValueAnimator valueAnimator = q72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        q72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        q72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new l72(this, (byte) 0));
        q72Var.a0.addListener(new a91((Object) this, (byte) 19));
        q72Var.a0.setDuration(200L);
        q72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        t62 t62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = t62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = i72Var.f;
                    boolean z3 = i72Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    dd8 dd8Var = (dd8) childAt;
                    if (x22Var.Z1 != 0 || x22Var.I0) {
                        dd8Var.getCheckBox().setVisibility(8);
                    }
                    ms6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        dd8Var.e(t0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, S == i72Var.b() - 1, x22Var.o1);
                        if ((x22Var.k1 instanceof cw1) && x22Var.X2) {
                            dd8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            dd8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        x22 x22Var = this.Q.d;
        int d = a10.d(45.0f, x22Var.h0 - x22Var.N0(), e);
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
            o72 o72Var = (o72) arrayList.get(i);
            if (((ArrayList) o72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) o72Var.k.f).size();
                o72 o72Var2 = (o72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) o72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ms6) ((ArrayList) o72Var2.k.f).remove(0));
                }
                ((ArrayList) o72Var.k.f).addAll(arrayList2);
                o72Var.b(o72Var.k, true);
                o72Var2.b(o72Var2.k, true);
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
        n72 n72Var;
        float f3 = this.n;
        q72 q72Var = this.Q;
        int computeVerticalScrollOffset = q72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - q72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - q72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            o72 o72Var = (o72) arrayList2.get(i4);
            float a = o72Var.a();
            o72Var.a = f4;
            o72Var.b = i5;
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
                    i5 = ((ArrayList) o72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = o72Var.h;
            int i6 = o72Var.l;
            t77 t77Var = o72Var.x;
            p72 p72Var = o72Var.z;
            arrayList = arrayList2;
            float interpolation = o72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - o72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            q72 q72Var2 = p72Var.Q;
            groupHeightUnit = q72Var2.getGroupHeightUnit();
            float previewScale = q72Var2.getPreviewScale() * pl.T1(o72Var.f, o72Var.d, interpolation) * p72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = q72Var2.getPreviewScale() * pl.T1(o72Var.g, o72Var.e, interpolation) * groupHeightUnit;
            if (t77Var != null) {
                f2 = 2.0f;
                o72Var.p = 0.0f;
                float width = p72Var.getWidth();
                float f7 = i6;
                o72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                o72Var.o = (Math.max(f7, previewScale) + p72Var.getWidth()) / 2.0f;
                o72Var.q = Math.max(i6 << 1, previewScale2);
                o72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                t77Var.setBounds((int) o72Var.n, (int) o72Var.p, (int) o72Var.o, (int) o72Var.q);
                t77Var.setAlpha((int) ((o72Var.d <= 0.0f ? 1.0f - interpolation : o72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                t77Var.d(canvas, o72Var.y, null);
                o72Var.p += f7;
                o72Var.n += f7;
                o72Var.q -= f7;
                o72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            o72Var.r = o72Var.o - o72Var.n;
            o72Var.s = o72Var.q - o72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n72 n72Var2 = (n72) arrayList3.get(i7);
                if (n72Var2 != null && (((n72Var = q72Var2.V) == null || n72Var.b != n72Var2.b) && n72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = o72Var.w;
            RectF rectF = o72Var.t;
            long j = o72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (o72Var.u == null || o72Var.v != j) {
                    o72Var.v = j;
                    o72Var.u = new nqb(f5b.b1(false, qf6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pl.o());
                }
                float M = pl.M(28.0f) + o72Var.u.c;
                float M2 = pl.M(32.0f);
                float f8 = o72Var.n;
                float f9 = o72Var.r;
                float f10 = f2;
                float z3 = dq1.z(f9, M, f10, f8);
                i = size;
                float f11 = o72Var.p;
                i2 = i4;
                float f12 = o72Var.s;
                i3 = i5;
                rectF.set(z3, dq1.z(f12, M2, f10, f11), en4.e(f9, M, f10, f8), en4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                nqb nqbVar = o72Var.u;
                float M3 = pl.M(14.0f) + (((o72Var.r / f10) + o72Var.n) - (M / f10));
                float f14 = o72Var.p + (o72Var.s / f10);
                f = a;
                nqbVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) o72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fm1 fm1Var = this.a;
        fm1Var.k0(f4, fm1Var.getMeasuredHeight());
        if (fm1Var.T()) {
            fm1Var.J(canvas, true);
            fm1Var.M(canvas, true);
        }
        fm1Var.draw(canvas);
        canvas.restore();
        if (q72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (q72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fm1 fm1Var = this.a;
        fm1Var.layout(0, 0, fm1Var.getMeasuredWidth(), fm1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            x22 x22Var = this.Q.d;
            this.s = a10.d(45.0f, x22Var.h0 - x22Var.N0(), e);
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
        o72 o72Var;
        n72 n72Var;
        float f;
        o72 o72Var2;
        n72 n72Var2;
        int action;
        boolean z;
        int i;
        n72 n72Var3;
        int i2;
        cw1 cw1Var;
        n72 n72Var4;
        k72 k72Var;
        ArrayList arrayList;
        n72 n72Var5;
        ValueAnimator valueAnimator;
        k72 k72Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        q72 q72Var = this.Q;
        x22 x22Var = q72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                o72Var = null;
                break;
            }
            o72Var = (o72) arrayList2.get(i6);
            float a = o72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (o72Var != null) {
            ArrayList arrayList3 = o72Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n72Var = (n72) arrayList3.get(i7);
                if (n72Var != null && n72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        n72Var = null;
        n72 n72Var6 = q72Var.V;
        if (n72Var6 != null) {
            RectF e = n72Var6.e(n72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            o72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                o72 o72Var3 = (o72) arrayList2.get(i8);
                float a2 = o72Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            o72Var2 = o72Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (o72Var2 != null) {
                ArrayList arrayList4 = o72Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                n72Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    n72 n72Var7 = (n72) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (n72Var7 == null || n72Var7 == q72Var.V) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) o72Var2.k.f).contains(n72Var7.b)) {
                            RectF b2 = n72Var7.b();
                            int i11 = n72Var7.i;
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
                            if ((n72Var7.i & 8) > 0) {
                                b2.bottom = o72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    n72Var2 = n72Var7;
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
                if (action == 0 || q72Var.V != null || q72Var.K.J1 || (((valueAnimator = q72Var.a0) != null && valueAnimator.isRunning()) || o72Var == null || n72Var == null || (k72Var2 = o72Var.k) == null || !((ArrayList) k72Var2.f).contains(n72Var.b))) {
                    if (action == 2 || q72Var.V == null || q72Var.W) {
                        if (action == 1) {
                            n72 n72Var8 = q72Var.V;
                            if (n72Var8 != null) {
                                if (o72Var == null || n72Var == null || n72Var == n72Var8) {
                                    if (o72Var2 == null || n72Var2 == null || n72Var2 == n72Var8 || n72Var2.b == n72Var8.b) {
                                        o72Var = null;
                                        n72Var = null;
                                    } else {
                                        o72Var = o72Var2;
                                        n72Var = n72Var2;
                                    }
                                }
                                if (o72Var != null) {
                                    ArrayList arrayList6 = o72Var.h;
                                    if (n72Var != null && n72Var != n72Var8) {
                                        int indexOf = ((ArrayList) n72Var8.a.k.f).indexOf(n72Var8.b);
                                        int indexOf2 = ((ArrayList) o72Var.k.f).indexOf(n72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) q72Var.V.a.k.f).remove(indexOf);
                                            o72 o72Var4 = q72Var.V.a;
                                            o72Var4.b(o72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(o72Var) > arrayList2.indexOf(q72Var.V.a)) {
                                                indexOf2++;
                                            }
                                            f(o72Var, q72Var.V.b, indexOf2);
                                            if (q72Var.V.a != o72Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        n72Var5 = null;
                                                        break;
                                                    }
                                                    n72Var5 = (n72) arrayList6.get(i12);
                                                    if (n72Var5.b == q72Var.V.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (n72Var5 != null) {
                                                    g();
                                                    n72 n72Var9 = q72Var.V;
                                                    o72 o72Var5 = n72Var5.O;
                                                    float f10 = n72Var9.j;
                                                    RectF rectF2 = n72Var9.g;
                                                    n72Var5.j = pl.T1(f10, n72Var9.k, n72Var9.c());
                                                    if (n72Var5.f == null) {
                                                        n72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = n72Var5.f;
                                                    RectF rectF5 = n72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        pl.X1(n72Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = n72Var9.f;
                                                    if (rectF6 != null) {
                                                        pl.X1(n72Var9.c(), rectF6, rectF2, n72Var5.f);
                                                        n72Var5.f.set(rectF3.centerX() - (((n72Var5.f.width() / f) * n72Var9.a.r) / o72Var5.r), rectF3.centerY() - (((n72Var5.f.height() / f) * n72Var9.a.s) / o72Var5.s), (((n72Var5.f.width() / f) * n72Var9.a.r) / o72Var5.r) + rectF3.centerX(), (((n72Var5.f.height() / f) * n72Var9.a.s) / o72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        n72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * n72Var9.a.r) / o72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * n72Var9.a.s) / o72Var5.s), (((rectF2.width() / f) * n72Var9.a.r) / o72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * n72Var9.a.s) / o72Var5.s) + rectF3.centerY());
                                                    }
                                                    n72Var5.j = pl.T1(n72Var5.j, n72Var5.k, n72Var5.c());
                                                    n72Var5.h = SystemClock.elapsedRealtime();
                                                    q72Var.V = n72Var5;
                                                    n72Var5.a = o72Var;
                                                    n72Var5.j = 1.0f;
                                                    n72Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            q72Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(q72Var.e0, false);
                                    }
                                }
                                h();
                            } else if (n72Var8 == null && (n72Var3 = this.G) != null && this.F != null) {
                                if (n72Var3.e && n72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    n72Var3.m = x2;
                                    n72Var3.n = y2;
                                    RectF b3 = n72Var3.b();
                                    n72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) yze.a(n72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(k63.j);
                                    duration.addUpdateListener(new ht1(n72Var3, (byte) 6));
                                    duration.addListener(new a91((Object) n72Var3, (byte) 20));
                                    duration.start();
                                } else {
                                    RectF b4 = n72Var3.b();
                                    RectF rectF7 = pl.P;
                                    float M = b4.right - pl.M(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(M, f11, b4.right, pl.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            o72 o72Var6 = (o72) arrayList2.get(i13);
                                            if (o72Var6 != null && (k72Var = o72Var6.k) != null && (arrayList = (ArrayList) k72Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b5 = x22Var.Z1;
                                        e eVar = x22Var.k1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof cw1) {
                                            cw1Var = (cw1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!x22Var.d3.x()) {
                                                pl.v1(eVar.getFragmentView().findFocus());
                                                x22Var.j(x22Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, q72Var.c);
                                            PhotoViewer.r0().U1(x22Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i14 = x22Var.W2;
                                            boolean z2 = x22Var.X2;
                                            r0.h = i14;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, cw1Var);
                                            q72Var.e0.getClass();
                                            if (ChatAttachAlertPhotoLayout.i0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = x22Var.j0().getText();
                                                r02.v7 = true;
                                                r02.w7 = text;
                                                n72Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = n72Var4;
                                                this.E = 0L;
                                                q72Var.V = n72Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        cw1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!x22Var.d3.x()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, q72Var.c);
                                        PhotoViewer.r0().U1(x22Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i142 = x22Var.W2;
                                        boolean z22 = x22Var.X2;
                                        r03.h = i142;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, cw1Var);
                                        q72Var.e0.getClass();
                                        if (ChatAttachAlertPhotoLayout.i0()) {
                                        }
                                    } else if (q72Var.getSelectedItemsCount() > 1) {
                                        ms6 ms6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(ms6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q72Var.e0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == ms6Var) {
                                                        this.c.put(ms6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            o72 o72Var7 = this.F;
                                            ((ArrayList) o72Var7.k.f).remove(indexOf4);
                                            o72Var7.b(o72Var7.k, true);
                                            j();
                                            i(q72Var.e0, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            q72Var.N.k(0L, 82, ms6Var, null, null, new ft6((Object) this, (Object) o72Var7, (Object) ms6Var, indexOf4, (byte) 15));
                                            postDelayed(new he((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = q72Var.a0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    n72Var4 = null;
                                    this.G = n72Var4;
                                    this.E = 0L;
                                    q72Var.V = n72Var4;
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
                    q72Var.P = x;
                    q72Var.Q = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = o72Var;
                    this.G = n72Var;
                    q72Var.P = x;
                    q72Var.Q = y;
                    q72Var.V = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    pl.f3(new lg2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            o72Var2 = null;
        }
        n72Var2 = null;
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
