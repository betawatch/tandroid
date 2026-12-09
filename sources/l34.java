// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l34 extends qt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ n34 S;

    public l34(n34 n34Var) {
        this.S = n34Var;
    }

    @Override // qt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        n34 n34Var = this.S;
        a54 a54Var = n34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || bna.o() == 0 || !be6.e(16388);
        if (!z2) {
            boolean z3 = a54Var.v2 > 0 && SystemClock.elapsedRealtime() - a54Var.v2 < n34Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                j44 j44Var = (j44) this.P.get(i4);
                if (j44Var.h != 0.0f || j44Var.n != null || ((i3 = j44Var.a) > a54Var.t2 && i3 < a54Var.u2 && z3)) {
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

    @Override // qt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            j44 j44Var = (j44) arrayList.get(i);
            qm qmVar = j44Var.b;
            if (qmVar != null) {
                ys5 ys5Var = j44Var.f[this.L];
                hm hmVar = qmVar.k;
                if (hmVar != null) {
                    hmVar.setAlpha(qmVar.l);
                    qmVar.k.h(canvas, ys5Var);
                }
            }
            i++;
        }
    }

    @Override // qt3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        qm qmVar;
        n34 n34Var = this.S;
        a54 a54Var = n34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                j44 j44Var = (j44) this.P.get(i2);
                if (j44Var.getSpan() == null || (qmVar = (qm) a54Var.e2.get(j44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (j44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(j44Var.getPaddingLeft() + j44Var.getLeft(), height, j44Var.getRight() - j44Var.getPaddingRight(), ((j44Var.getMeasuredHeight() + height) - j44Var.getPaddingBottom()) - j44Var.getPaddingTop());
                    float f5 = j44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (a54Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - a54Var.v2 < n34Var.G1() && a54Var.t2 >= 0 && a54Var.u2 >= 0 && a54Var.v2 > 0) {
                            int S = RecyclerView.S(j44Var);
                            int i3 = a54Var.t2;
                            int i4 = S - i3;
                            int i5 = a54Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - a54Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = t63.g.getInterpolation(r2f.a(elapsedRealtime, 0.0f, 1.0f));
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
                    qmVar.setColorFilter(a54Var.f2);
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

    @Override // qt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.p3.Q.invalidate();
                return;
            }
            ys5[] ys5VarArr = ((j44) arrayList.get(i)).f;
            if (ys5VarArr != null) {
                ys5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // qt3
    public final void i(long j) {
        qm qmVar;
        a54 a54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            j44 j44Var = (j44) this.P.get(i);
            bn span = j44Var.getSpan();
            ys5[] ys5VarArr = j44Var.f;
            if (span != null && (qmVar = (qm) a54Var.e2.get(j44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                ys5 Q = hmVar.Q(ys5VarArr[i2], i2);
                ys5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(dv7.d4);
                int height = (int) (j44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((j44Var.getPaddingLeft() + j44Var.getLeft()) - this.O, height, (j44Var.getRight() - j44Var.getPaddingRight()) - this.O, ((j44Var.getMeasuredHeight() + height) - j44Var.getPaddingTop()) - j44Var.getPaddingBottom());
                ys5VarArr[i2].d(rect);
                j44Var.b = qmVar;
                ys5VarArr[i2].z = qmVar.c() ? a54Var.f2 : null;
                arrayList.add(j44Var);
            }
        }
    }
}
