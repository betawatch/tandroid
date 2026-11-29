// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mn9 extends vm9 {
    public static Paint n0;
    public static Paint o0;
    public final boolean X;
    public final ArrayList Y;
    public final int Z;
    public final int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public int h0;
    public int i0;
    public int j0;
    public VelocityTracker k0;
    public ValueAnimator l0;
    private final Path m0;

    public mn9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockSlideshow pageblockslideshow, boolean z) {
        super(zn9Var, rect, i);
        this.Y = new ArrayList();
        this.m0 = new Path();
        this.X = z;
        for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
            TL_iv.PageBlock pageBlock = pageblockslideshow.items.get(i2);
            pm9 pm9Var = pageBlock instanceof TL_iv.pageBlockPhoto ? new pm9(zn9Var, (TL_iv.pageBlockPhoto) pageBlock) : pageBlock instanceof TL_iv.pageBlockVideo ? new pm9(zn9Var, (TL_iv.pageBlockVideo) pageBlock) : null;
            if (pm9Var != null) {
                this.Y.add(pm9Var);
            }
        }
        ArrayList arrayList = this.Y;
        if (arrayList.isEmpty()) {
            this.a0 = 0;
            this.Z = 0;
            return;
        }
        this.Z = this.c;
        int size = arrayList.size();
        int i3 = 0;
        float f = 0.0f;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            float f2 = ((pm9) obj).F;
            if (f2 <= 0.0f) {
                f2 = 1.0f;
            }
            f += f2;
        }
        int max = (int) (this.Z / Math.max(0.5f, f / arrayList.size()));
        Point point = hm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        this.a0 = max > max2 ? max2 : max;
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            ((pm9) obj2).m(0, 0, this.Z, this.a0);
        }
    }

    @Override // vm9
    public final int B() {
        return !this.Y.isEmpty() ? 1 : 0;
    }

    @Override // vm9
    public final CharSequence D(int i) {
        ArrayList arrayList = this.Y;
        if (arrayList.isEmpty()) {
            return null;
        }
        int max = Math.max(0, Math.min(this.b0, arrayList.size() - 1));
        return TextUtils.concat(((pm9) arrayList.get(max)).f(), ", ", nd6.a0(null, null, 2131747524, Integer.valueOf(max + 1), Integer.valueOf(arrayList.size())));
    }

    @Override // vm9
    public final int H() {
        return this.a0;
    }

    @Override // vm9
    public final int I() {
        return J();
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override // vm9
    public final boolean P() {
        if (this.d0) {
            return true;
        }
        ValueAnimator valueAnimator = this.l0;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // vm9
    public final void S() {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pm9 pm9Var = (pm9) obj;
            View view = this.W;
            pm9Var.T = view;
            ImageReceiver imageReceiver = pm9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = pm9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            pm9Var.d(view);
            pm9Var.n(view, false);
        }
    }

    @Override // vm9
    public final boolean T(int i, View view) {
        ArrayList arrayList = this.Y;
        if (arrayList.isEmpty()) {
            return false;
        }
        return ((pm9) arrayList.get(Math.max(0, Math.min(this.b0, arrayList.size() - 1)))).j(view);
    }

    @Override // vm9
    public final void U() {
        int i = 0;
        Z(false);
        this.d0 = false;
        this.e0 = false;
        VelocityTracker velocityTracker = this.k0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.k0 = null;
        }
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pm9 pm9Var = (pm9) obj;
            pm9Var.c.K();
            pm9Var.d.K();
            pm9Var.e = null;
            sr3.q(pm9Var.a.a).v(pm9Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017d  */
    @Override // vm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int L;
        int i6;
        int i7;
        int size;
        int i8;
        float i9;
        int i10;
        ArrayList arrayList;
        int i11;
        int i12;
        float f3;
        float f4;
        pm9 pm9Var;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = this.Y;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (o0 == null) {
            Paint paint = new Paint(1);
            o0 = paint;
            paint.setColor(251658240);
        }
        boolean Q = Q();
        int L2 = hm.L(2.0f);
        zn9 zn9Var = this.a;
        int i13 = (Q || zn9Var.C()) ? 0 : zn9Var.S - L2;
        int i14 = (Q || zn9Var.C()) ? 0 : zn9Var.T - L2;
        int i15 = this.Z;
        int i16 = i15 + i13 + i14;
        canvas2.save();
        int i17 = this.a0;
        if (Q) {
            L = hm.L(8.0f);
            this.m0.rewind();
            f = 2.0f;
            f2 = 3.0f;
            float f5 = L;
            this.m0.addRoundRect(0.0f, 0.0f, i15, i17, f5, f5, Path.Direction.CW);
            canvas2.clipPath(this.m0);
        } else {
            f = 2.0f;
            f2 = 3.0f;
            if (!zn9Var.C()) {
                if (this.X) {
                    int i18 = rha.U0;
                    int L3 = i18 > 2 ? hm.L(i18 - 2) : hm.L(i18);
                    int min = Math.min(hm.L(3.0f), L3);
                    i3 = ((zn9Var.D() || !zn9Var.F()) && !zn9Var.A()) ? L3 : min;
                    if ((zn9Var.D() && zn9Var.F()) || zn9Var.A()) {
                        L3 = min;
                    }
                    float f6 = i3;
                    float f7 = L3;
                    i = 1;
                    float f8 = min;
                    this.m0.rewind();
                    this.m0.addRoundRect(-i13, 0.0f, i15 + i14, i17, new float[]{f6, f6, f7, f7, f8, f8, f8, f8}, Path.Direction.CW);
                    canvas2.clipPath(this.m0);
                    i2 = L3;
                    i4 = min;
                    i5 = i4;
                } else {
                    i = 1;
                    canvas2.clipRect(-i13, 0, zn9Var.C + i14, i17);
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                }
                i6 = this.b0;
                float f9 = 0.0f;
                if ((i6 == 0 && this.c0 < 0.0f) || (i6 == arrayList2.size() - 1 && this.c0 > 0.0f)) {
                    canvas2.drawColor(brb.p1(0.2f, brb.v0(zn9Var.D() ? brb.Tb : brb.Nd, zn9Var.D)));
                }
                float f10 = i16;
                float f11 = (-this.c0) * f10;
                i7 = this.b0 - 1;
                while (i7 <= this.b0 + 1) {
                    if (i7 < 0 || i7 >= arrayList2.size()) {
                        i10 = i7;
                        arrayList = arrayList2;
                        i11 = i2;
                        i12 = i3;
                        f3 = f9;
                        f4 = f10;
                    } else {
                        pm9 pm9Var2 = (pm9) arrayList2.get(i7);
                        canvas2.save();
                        canvas2.translate(((i7 - this.b0) * i16) + f11, f9);
                        ImageReceiver imageReceiver = pm9Var2.c;
                        ImageReceiver imageReceiver2 = pm9Var2.c;
                        arrayList = arrayList2;
                        i11 = i2;
                        i12 = i3;
                        imageReceiver.r0(i7 == 0 ? i3 : 0, i7 == arrayList2.size() + (-1) ? i2 : 0, i7 == arrayList.size() + (-1) ? i4 : 0, i7 == 0 ? i5 : 0);
                        pm9Var2.d.r0(i7 == 0 ? i12 : 0, i7 == arrayList.size() + (-1) ? i11 : 0, i7 == arrayList.size() + (-1) ? i4 : 0, i7 == 0 ? i5 : 0);
                        float f12 = -i13;
                        f3 = 0.0f;
                        imageReceiver2.i0(f12, 0.0f, f10, i17);
                        if (imageReceiver2.B() && imageReceiver2.i1 == 1.0f) {
                            canvas2 = canvas;
                            i10 = i7;
                            f4 = f10;
                            pm9Var = pm9Var2;
                        } else {
                            pm9Var = pm9Var2;
                            f4 = f10;
                            i10 = i7;
                            canvas2 = canvas;
                            canvas2.drawRect(f12, 0.0f, i16 + i14, i17, o0);
                        }
                        pm9Var.c(canvas2);
                        canvas2.restore();
                    }
                    i7 = i10 + 1;
                    f9 = f3;
                    f10 = f4;
                    i3 = i12;
                    arrayList2 = arrayList;
                    i2 = i11;
                }
                ArrayList arrayList3 = arrayList2;
                float f13 = f9;
                canvas2.restore();
                size = arrayList3.size();
                i8 = i;
                if (size > i8) {
                    if (n0 == null) {
                        Paint paint2 = new Paint(i8);
                        n0 = paint2;
                        paint2.setColor(-1);
                        n0.setShadowLayer(hm.N(f2), f13, hm.N(1.0f), TLObject.FLAG_31);
                    }
                    float L4 = hm.L(5.0f) + (i17 - hm.L(23.0f));
                    int L5 = hm.L(4.0f) + mk9.y(6.0f, size - 1, hm.L(7.0f) * size);
                    float f14 = this.b0 + this.c0;
                    if (L5 < i16) {
                        i9 = (i16 - L5) / f;
                    } else {
                        float L6 = hm.L(4.0f);
                        int L7 = hm.L(13.0f);
                        i9 = L6 - (Utilities.i(f14 - (((i16 - hm.L(8.0f)) / 2) / L7), Math.max(0, (size - (r10 << 1)) - 1), f13) * L7);
                    }
                    canvas2.save();
                    canvas2.clipRect(0, i17 - hm.L(23.0f), i16, i17);
                    for (int i19 = 0; i19 < size; i19++) {
                        float max = Math.max(f13, 1.0f - Math.abs(i19 - f14));
                        n0.setAlpha((int) ((max * 95.0f) + 160.0f));
                        canvas2.drawCircle(hm.L(4.0f) + i9 + (hm.L(13.0f) * i19), L4, (hm.L(1.0f) * max) + hm.L(f), n0);
                    }
                    canvas2.restore();
                    return;
                }
                return;
            }
            L = hm.L(12.0f);
            this.m0.rewind();
            float f15 = L;
            this.m0.addRoundRect(0.0f, 0.0f, i15, i17, f15, f15, Path.Direction.CW);
            canvas2.clipPath(this.m0);
        }
        i3 = L;
        i4 = i3;
        i5 = i4;
        i = 1;
        i2 = i5;
        i6 = this.b0;
        float f92 = 0.0f;
        if (i6 == 0) {
            canvas2.drawColor(brb.p1(0.2f, brb.v0(zn9Var.D() ? brb.Tb : brb.Nd, zn9Var.D)));
            float f102 = i16;
            float f112 = (-this.c0) * f102;
            i7 = this.b0 - 1;
            while (i7 <= this.b0 + 1) {
            }
            ArrayList arrayList32 = arrayList2;
            float f132 = f92;
            canvas2.restore();
            size = arrayList32.size();
            i8 = i;
            if (size > i8) {
            }
        }
        canvas2.drawColor(brb.p1(0.2f, brb.v0(zn9Var.D() ? brb.Tb : brb.Nd, zn9Var.D)));
        float f1022 = i16;
        float f1122 = (-this.c0) * f1022;
        i7 = this.b0 - 1;
        while (i7 <= this.b0 + 1) {
        }
        ArrayList arrayList322 = arrayList2;
        float f1322 = f92;
        canvas2.restore();
        size = arrayList322.size();
        i8 = i;
        if (size > i8) {
        }
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        boolean k;
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        ArrayList arrayList = this.Y;
        try {
            if (actionMasked == 0) {
                if (this.h0 == 0 && (view = this.W) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.h0 = viewConfiguration.getScaledTouchSlop();
                    this.i0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.j0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                this.f0 = motionEvent.getX();
                this.g0 = motionEvent.getY();
                this.d0 = false;
                this.e0 = false;
                VelocityTracker velocityTracker2 = this.k0;
                if (velocityTracker2 == null) {
                    this.k0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.k0.addMovement(motionEvent);
                Z(true);
                ValueAnimator valueAnimator = this.l0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.l0 = null;
                }
                int i = this.b0;
                if (i >= 0 && i < arrayList.size()) {
                    ((pm9) arrayList.get(this.b0)).k(this.W, motionEvent);
                }
            } else {
                float f = 0.0f;
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.e0;
                        this.e0 = false;
                        if (!z && actionMasked == 1 && (velocityTracker = this.k0) != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.k0.computeCurrentVelocity(1000, this.j0);
                            float xVelocity = this.k0.getXVelocity();
                            float yVelocity = this.k0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.i0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                        VelocityTracker velocityTracker3 = this.k0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.k0 = null;
                        }
                        Z(false);
                        if (!z) {
                            if (this.d0) {
                                this.d0 = false;
                                h0(f);
                            } else {
                                int i2 = this.b0;
                                if (i2 >= 0 && i2 < arrayList.size()) {
                                    k = ((pm9) arrayList.get(this.b0)).k(this.W, motionEvent);
                                    return k;
                                }
                            }
                        }
                    }
                    return false;
                }
                if (!this.e0) {
                    VelocityTracker velocityTracker4 = this.k0;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - this.f0;
                    float y = motionEvent.getY() - this.g0;
                    if (this.d0 || Math.abs(y) <= this.h0 || Math.abs(y) <= Math.abs(x)) {
                        if (!this.d0 && Math.abs(x) > this.h0 && Math.abs(x) > Math.abs(y)) {
                            this.d0 = true;
                            int i3 = this.b0;
                            if (i3 >= 0 && i3 < arrayList.size()) {
                                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                                obtain.setAction(3);
                                ((pm9) arrayList.get(this.b0)).k(this.W, obtain);
                                obtain.recycle();
                            }
                        }
                        if (!this.d0) {
                            int i4 = this.b0;
                            if (i4 >= 0 && i4 < arrayList.size()) {
                                k = ((pm9) arrayList.get(this.b0)).k(this.W, motionEvent);
                                return k;
                            }
                            return false;
                        }
                        float f2 = (-x) / this.Z;
                        int i5 = this.b0;
                        if (i5 == 0 && f2 < 0.0f) {
                            f2 *= 0.3f;
                        }
                        if (i5 == arrayList.size() - 1 && f2 > 0.0f) {
                            f2 *= 0.3f;
                        }
                        this.c0 = f2;
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                    } else {
                        this.e0 = true;
                        int i6 = this.b0;
                        if (i6 >= 0 && i6 < arrayList.size()) {
                            MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                            obtain2.setAction(3);
                            ((pm9) arrayList.get(this.b0)).k(this.W, obtain2);
                            obtain2.recycle();
                        }
                        Z(false);
                    }
                }
            }
            return true;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    public final void h0(float f) {
        int i;
        ArrayList arrayList = this.Y;
        if (f >= 0.0f || this.b0 >= arrayList.size() - 1) {
            i = -1;
            if (f <= 0.0f || this.b0 <= 0) {
                if (this.c0 <= 0.5f || this.b0 >= arrayList.size() - 1) {
                    if (this.c0 >= -0.5f || this.b0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i2 = i + this.b0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, i2 - r7);
            this.l0 = ofFloat;
            ofFloat.setDuration(420L);
            this.l0.setInterpolator(r53.h);
            this.l0.addUpdateListener(new o69(this, (byte) 6));
            this.l0.addListener(new eo(this, i2, (byte) 11));
            this.l0.start();
        }
        i = 1;
        int i22 = i + this.b0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.c0, i22 - r7);
        this.l0 = ofFloat2;
        ofFloat2.setDuration(420L);
        this.l0.setInterpolator(r53.h);
        this.l0.addUpdateListener(new o69(this, (byte) 6));
        this.l0.addListener(new eo(this, i22, (byte) 11));
        this.l0.start();
    }

    @Override // vm9
    public final void z(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = rect2.left;
        int i3 = ((int) this.N) + rect2.top;
        rect.set(i2, i3, this.Z + i2, this.a0 + i3);
    }
}
