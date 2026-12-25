// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t0a extends o0a {
    public static Paint h0;
    public final boolean c0;
    public final ArrayList d0;
    public final int[] e0;
    public final int f0;
    public i0a g0;

    public t0a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(s1aVar, rect, i);
        float f;
        int round;
        float f2;
        int i2;
        this.d0 = new ArrayList();
        this.c0 = z;
        int i3 = 0;
        for (int i4 = 0; i4 < pageblockcollage.items.size(); i4++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i4);
            i0a i0aVar = pageBlock instanceof TL_iv.pageBlockPhoto ? new i0a(s1aVar, (TL_iv.pageBlockPhoto) pageBlock) : pageBlock instanceof TL_iv.pageBlockVideo ? new i0a(s1aVar, (TL_iv.pageBlockVideo) pageBlock) : null;
            if (i0aVar != null) {
                this.d0.add(i0aVar);
            }
        }
        int i5 = this.c;
        ArrayList arrayList = this.d0;
        this.e0 = new int[arrayList.size()];
        if (arrayList.isEmpty()) {
            this.f0 = 0;
            return;
        }
        int i6 = 1;
        if (arrayList.size() == 1) {
            i0a i0aVar2 = (i0a) arrayList.get(0);
            float f3 = i0aVar2.I;
            f3 = f3 <= 0.0f ? 1.0f : f3;
            int i7 = (int) (i5 / f3);
            Point point = cn.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i7 > max) {
                i5 = (int) (max * f3);
                i7 = max;
            }
            i0aVar2.l(0, 0, i5, i7);
            this.e0[0] = 15;
            this.f0 = i7;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            fArr[i8] = ((i0a) arrayList.get(i8)).I;
        }
        ih7[] e = s1a.e(fArr);
        int i9 = 0;
        for (ih7 ih7Var : e) {
            i9 = Math.max(i9, (int) ih7Var.d);
        }
        int i10 = i9 + 1;
        float[] fArr2 = new float[i10];
        for (ih7 ih7Var2 : e) {
            byte b = ih7Var2.c;
            if (b == ih7Var2.d) {
                fArr2[b] = Math.max(fArr2[b], ih7Var2.f);
            }
        }
        int length = e.length;
        int i11 = 0;
        while (i11 < length) {
            ih7 ih7Var3 = e[i11];
            int i12 = ih7Var3.c;
            byte b2 = ih7Var3.d;
            if (i12 != b2) {
                int i13 = (b2 - i12) + i6;
                float[] fArr3 = ih7Var3.m;
                if (fArr3 == null || fArr3.length != i13) {
                    i2 = i6;
                    float f4 = ih7Var3.f / i13;
                    while (i12 <= ih7Var3.d) {
                        fArr2[i12] = Math.max(fArr2[i12], f4);
                        i12++;
                    }
                    i11++;
                    i6 = i2;
                } else {
                    int i14 = 0;
                    while (i14 < i13) {
                        int i15 = ih7Var3.c + i14;
                        fArr2[i15] = Math.max(fArr2[i15], ih7Var3.m[i14]);
                        i14++;
                        i6 = i6;
                    }
                }
            }
            i2 = i6;
            i11++;
            i6 = i2;
        }
        Point point2 = cn.q;
        float max2 = Math.max(point2.x, point2.y) * 0.5f;
        int[] iArr = new int[i9 + 2];
        float f5 = 0.0f;
        for (int i16 = 0; i16 <= i9; i16++) {
            iArr[i16] = Math.round(f5 * max2);
            f5 += fArr2[i16];
        }
        iArr[i10] = Math.round(f5 * max2);
        int M = cn.M(this.a.C() ? 3.0f : 2.0f);
        int i17 = 0;
        while (i17 < e.length) {
            ih7 ih7Var4 = e[i17];
            int i18 = iArr[ih7Var4.c];
            int i19 = iArr[ih7Var4.d + 1] - i18;
            float f6 = 1000.0f;
            if (ih7Var4.j > 0) {
                round = Math.round((r12 * i5) / 1000.0f);
                f = 1000.0f;
            } else {
                int i20 = i3;
                int i21 = i20;
                while (i20 < e.length) {
                    if (i20 == i17) {
                        f2 = f6;
                    } else {
                        ih7 ih7Var5 = e[i20];
                        f2 = f6;
                        byte b3 = ih7Var5.c;
                        byte b4 = ih7Var4.c;
                        if (b3 <= b4 && ih7Var5.d >= b4 && ih7Var5.a < ih7Var4.a) {
                            i21 += ih7Var5.e;
                        }
                    }
                    i20++;
                    f6 = f2;
                }
                f = f6;
                round = Math.round((i21 * i5) / f);
            }
            int round2 = (ih7Var4.l & 2) != 0 ? i5 - round : Math.round((ih7Var4.e * i5) / f) - M;
            if ((ih7Var4.l & 8) == 0) {
                i19 -= M;
            }
            ((i0a) arrayList.get(i17)).l(round, i18, Math.max(0, round2), Math.max(0, i19));
            this.e0[i17] = ih7Var4.l;
            i17++;
            i3 = 0;
        }
        this.f0 = iArr[i10];
    }

    @Override // o0a
    public final void B(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.d0;
            if (i < arrayList.size()) {
                i0a i0aVar = (i0a) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + i0aVar.J;
                int i3 = ((int) this.S) + rect2.top + i0aVar.K;
                rect.set(i2, i3, i0aVar.L + i2, i0aVar.M + i3);
            }
        }
    }

    @Override // o0a
    public final int C() {
        return this.d0.size();
    }

    @Override // o0a
    public final CharSequence E(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.d0;
        if (i < arrayList.size()) {
            return ((i0a) arrayList.get(i)).f();
        }
        return null;
    }

    @Override // o0a
    public final int J() {
        return this.f0;
    }

    @Override // o0a
    public final int K() {
        return L();
    }

    @Override // o0a
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override // o0a
    public final void U() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i0a i0aVar = (i0a) obj;
            View view = this.b0;
            i0aVar.W = view;
            ImageReceiver imageReceiver = i0aVar.c;
            imageReceiver.o0(view);
            imageReceiver.H();
            ImageReceiver imageReceiver2 = i0aVar.d;
            imageReceiver2.o0(view);
            imageReceiver2.H();
            i0aVar.d(view);
            i0aVar.m(view, false);
        }
    }

    @Override // o0a
    public final boolean V(int i, View view) {
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.d0;
        if (i < arrayList.size()) {
            return ((i0a) arrayList.get(i)).j(view);
        }
        return false;
    }

    @Override // o0a
    public final void W() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i0a i0aVar = (i0a) obj;
            i0aVar.c.J();
            i0aVar.d.J();
            i0aVar.e = null;
            gx3.q(i0aVar.a.a).v(i0aVar);
        }
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        float f;
        t0a t0aVar = this;
        boolean z = true;
        if (h0 == null) {
            Paint paint = new Paint(1);
            h0 = paint;
            paint.setColor(251658240);
        }
        boolean R = t0aVar.R();
        int M = cn.M(2.0f);
        s1a s1aVar = t0aVar.a;
        int i = (R || s1aVar.C()) ? 0 : s1aVar.S - M;
        int i2 = (R || s1aVar.C()) ? 0 : s1aVar.T - M;
        int i3 = t0aVar.c;
        float f2 = (i3 <= 0 || (i <= 0 && i2 <= 0)) ? 1.0f : ((i3 + i) + i2) / i3;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = t0aVar.d0;
            if (i4 >= arrayList.size()) {
                return;
            }
            i0a i0aVar = (i0a) arrayList.get(i4);
            int i5 = i0aVar.J;
            ImageReceiver imageReceiver = i0aVar.c;
            int round = Math.round(i5 * f2) - i;
            int round2 = Math.round(i0aVar.L * f2);
            int[] iArr = t0aVar.e0;
            int i6 = (iArr == null || i4 >= iArr.length) ? 0 : iArr[i4];
            boolean z2 = (i6 & 4) != 0 ? z : false;
            boolean z3 = (i6 & 8) != 0 ? z : false;
            boolean z4 = (i6 & 1) != 0 ? z : false;
            boolean z5 = (i6 & 2) != 0 ? z : false;
            if (R) {
                int M2 = cn.M(8.0f);
                imageReceiver.q0((z2 && z4) ? M2 : 0, (z2 && z5) ? M2 : 0, (z3 && z5) ? M2 : 0, (z3 && z4) ? M2 : 0);
                f = 1.0f;
            } else {
                int i7 = xwa.U0;
                f = 1.0f;
                int M3 = i7 > 2 ? cn.M(i7 - 2) : cn.M(i7);
                int min = Math.min(cn.M(3.0f), M3);
                if (s1aVar.C()) {
                    imageReceiver.p0(cn.M(12.0f));
                } else {
                    boolean z6 = t0aVar.c0;
                    int i8 = (z2 && z4) ? (!z6 || s1aVar.A() || (!s1aVar.D() && s1aVar.F())) ? min : M3 : 0;
                    if (!z2 || !z5) {
                        M3 = 0;
                    } else if (!z6 || s1aVar.A() || (s1aVar.D() && s1aVar.F())) {
                        M3 = min;
                    }
                    int i9 = (z3 && z5) ? min : 0;
                    if (!z3 || !z4) {
                        min = 0;
                    }
                    imageReceiver.q0(i8, M3, i9, min);
                }
            }
            float f3 = round;
            imageReceiver.h0(f3, i0aVar.K, round2, i0aVar.M);
            if (!imageReceiver.A() || imageReceiver.l1 != f) {
                canvas.drawRect(f3, i0aVar.K, round + round2, r2 + i0aVar.M, h0);
            }
            i0aVar.c(canvas);
            i4++;
            z = true;
            t0aVar = this;
        }
    }

    @Override // o0a
    public final boolean Z(MotionEvent motionEvent) {
        ArrayList arrayList = this.d0;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (actionMasked == 0) {
                this.g0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    i0a i0aVar = (i0a) arrayList.get(i);
                    if (i0aVar.g(motionEvent.getX(), motionEvent.getY()) && i0aVar.k(this.b0, motionEvent)) {
                        this.g0 = i0aVar;
                        return true;
                    }
                }
            } else {
                i0a i0aVar2 = this.g0;
                if (i0aVar2 != null) {
                    boolean k = i0aVar2.k(this.b0, motionEvent);
                    if (actionMasked == 1 || actionMasked == 3) {
                        this.g0 = null;
                    }
                    return k;
                }
            }
            return false;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }
}
