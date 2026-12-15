// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a44 extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ c44 S;

    public a44(c44 c44Var) {
        this.S = c44Var;
    }

    @Override // fu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        c44 c44Var = this.S;
        p54 p54Var = c44Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || joa.o() == 0 || !bf6.e(16388);
        if (!z2) {
            boolean z3 = p54Var.v2 > 0 && SystemClock.elapsedRealtime() - p54Var.v2 < c44Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                y44 y44Var = (y44) this.P.get(i4);
                if (y44Var.h != 0.0f || y44Var.n != null || ((i3 = y44Var.a) > p54Var.t2 && i3 < p54Var.u2 && z3)) {
                    break;
                }
            }
        }
        z = z2;
        if (!z) {
            super.a(canvas, j, i, i2, 1.0f);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, 1.0f);
        k();
    }

    @Override // fu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            y44 y44Var = (y44) arrayList.get(i);
            qm qmVar = y44Var.b;
            if (qmVar != null) {
                xt5 xt5Var = y44Var.f[this.L];
                hm hmVar = qmVar.k;
                if (hmVar != null) {
                    hmVar.setAlpha(qmVar.l);
                    qmVar.k.h(canvas, xt5Var);
                }
            }
            i++;
        }
    }

    @Override // fu3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        qm qmVar;
        c44 c44Var = this.S;
        p54 p54Var = c44Var.p3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                y44 y44Var = (y44) this.P.get(i2);
                if (y44Var.getSpan() == null || (qmVar = (qm) p54Var.e2.get(y44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (y44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(y44Var.getPaddingLeft() + y44Var.getLeft(), height, y44Var.getRight() - y44Var.getPaddingRight(), ((y44Var.getMeasuredHeight() + height) - y44Var.getPaddingBottom()) - y44Var.getPaddingTop());
                    float f5 = y44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (p54Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - p54Var.v2 < c44Var.G1() && p54Var.t2 >= 0 && p54Var.u2 >= 0 && p54Var.v2 > 0) {
                            int T = RecyclerView.T(y44Var);
                            int i3 = p54Var.t2;
                            int i4 = T - i3;
                            int i5 = p54Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - p54Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = f73.g.getInterpolation(q4f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = bm.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(bm.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    qmVar.setAlpha((int) (255.0f * f4));
                    qmVar.setBounds(rect);
                    qmVar.setColorFilter(p54Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        qmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        qmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // fu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.p3.Q.invalidate();
                return;
            }
            xt5[] xt5VarArr = ((y44) arrayList.get(i)).f;
            if (xt5VarArr != null) {
                xt5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // fu3
    public final void i(long j) {
        qm qmVar;
        p54 p54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            y44 y44Var = (y44) this.P.get(i);
            bn span = y44Var.getSpan();
            xt5[] xt5VarArr = y44Var.f;
            if (span != null && (qmVar = (qm) p54Var.e2.get(y44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                xt5 Q = hmVar.Q(xt5VarArr[i2], i2);
                xt5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(uv7.d4);
                int height = (int) (y44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((y44Var.getPaddingLeft() + y44Var.getLeft()) - this.O, height, (y44Var.getRight() - y44Var.getPaddingRight()) - this.O, ((y44Var.getMeasuredHeight() + height) - y44Var.getPaddingTop()) - y44Var.getPaddingBottom());
                xt5VarArr[i2].d(rect);
                y44Var.b = qmVar;
                xt5VarArr[i2].z = qmVar.c() ? p54Var.f2 : null;
                arrayList.add(y44Var);
            }
        }
    }
}
