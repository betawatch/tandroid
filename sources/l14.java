// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l14 extends sr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ n14 S;

    public l14(n14 n14Var) {
        this.S = n14Var;
    }

    @Override // sr3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        n14 n14Var = this.S;
        a34 a34Var = n14Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || qia.o() == 0 || !oa6.e(16388);
        if (!z2) {
            boolean z3 = a34Var.v2 > 0 && SystemClock.elapsedRealtime() - a34Var.v2 < n14Var.C1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                j24 j24Var = (j24) this.P.get(i4);
                if (j24Var.h != 0.0f || j24Var.n != null || ((i3 = j24Var.a) > a34Var.t2 && i3 < a34Var.u2 && z3)) {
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

    @Override // sr3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            j24 j24Var = (j24) arrayList.get(i);
            wl wlVar = j24Var.b;
            if (wlVar != null) {
                op5 op5Var = j24Var.f[this.L];
                nl nlVar = wlVar.k;
                if (nlVar != null) {
                    nlVar.setAlpha(wlVar.l);
                    wlVar.k.h(canvas, op5Var);
                }
            }
            i++;
        }
    }

    @Override // sr3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        wl wlVar;
        n14 n14Var = this.S;
        a34 a34Var = n14Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                j24 j24Var = (j24) this.P.get(i2);
                if (j24Var.getSpan() == null || (wlVar = (wl) a34Var.e2.get(j24Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (j24Var.getHeight() * 0.03f);
                    Rect rect = hl.Q;
                    rect.set(j24Var.getPaddingLeft() + j24Var.getLeft(), height, j24Var.getRight() - j24Var.getPaddingRight(), ((j24Var.getMeasuredHeight() + height) - j24Var.getPaddingBottom()) - j24Var.getPaddingTop());
                    float f5 = j24Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (a34Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - a34Var.v2 < n14Var.C1() && a34Var.t2 >= 0 && a34Var.u2 >= 0 && a34Var.v2 > 0) {
                            int S = RecyclerView.S(j24Var);
                            int i3 = a34Var.t2;
                            int i4 = S - i3;
                            int i5 = a34Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - a34Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = v43.g.getInterpolation(xxe.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = hl.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(hl.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    wlVar.setAlpha((int) (255.0f * f4));
                    wlVar.setBounds(rect);
                    wlVar.setColorFilter(a34Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        wlVar.draw(canvas);
                        canvas.restore();
                    } else {
                        wlVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // sr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.o3.Q.invalidate();
                return;
            }
            op5[] op5VarArr = ((j24) arrayList.get(i)).f;
            if (op5VarArr != null) {
                op5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // sr3
    public final void i(long j) {
        wl wlVar;
        a34 a34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            j24 j24Var = (j24) this.P.get(i);
            hm span = j24Var.getSpan();
            op5[] op5VarArr = j24Var.f;
            if (span != null && (wlVar = (wl) a34Var.e2.get(j24Var.d.getDocumentId())) != null && wlVar.k != null) {
                wlVar.s(j);
                nl nlVar = wlVar.k;
                int i2 = this.L;
                op5 Q = nlVar.Q(op5VarArr[i2], i2);
                op5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                wlVar.setAlpha(lq7.d4);
                int height = (int) (j24Var.getHeight() * 0.03f);
                Rect rect = hl.Q;
                rect.set((j24Var.getPaddingLeft() + j24Var.getLeft()) - this.O, height, (j24Var.getRight() - j24Var.getPaddingRight()) - this.O, ((j24Var.getMeasuredHeight() + height) - j24Var.getPaddingTop()) - j24Var.getPaddingBottom());
                op5VarArr[i2].d(rect);
                j24Var.b = wlVar;
                op5VarArr[i2].z = wlVar.c() ? a34Var.f2 : null;
                arrayList.add(j24Var);
            }
        }
    }
}
