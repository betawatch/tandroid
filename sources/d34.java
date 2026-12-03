// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d34 extends ht3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ f34 S;

    public d34(f34 f34Var) {
        this.S = f34Var;
    }

    @Override // ht3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        f34 f34Var = this.S;
        s44 s44Var = f34Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || mka.o() == 0 || !hc6.e(16388);
        if (!z2) {
            boolean z3 = s44Var.v2 > 0 && SystemClock.elapsedRealtime() - s44Var.v2 < f34Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                b44 b44Var = (b44) this.P.get(i4);
                if (b44Var.h != 0.0f || b44Var.n != null || ((i3 = b44Var.a) > s44Var.t2 && i3 < s44Var.u2 && z3)) {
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

    @Override // ht3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            b44 b44Var = (b44) arrayList.get(i);
            em emVar = b44Var.b;
            if (emVar != null) {
                gr5 gr5Var = b44Var.f[this.L];
                vl vlVar = emVar.k;
                if (vlVar != null) {
                    vlVar.setAlpha(emVar.l);
                    emVar.k.h(canvas, gr5Var);
                }
            }
            i++;
        }
    }

    @Override // ht3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        em emVar;
        f34 f34Var = this.S;
        s44 s44Var = f34Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                b44 b44Var = (b44) this.P.get(i2);
                if (b44Var.getSpan() == null || (emVar = (em) s44Var.e2.get(b44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (b44Var.getHeight() * 0.03f);
                    Rect rect = pl.Q;
                    rect.set(b44Var.getPaddingLeft() + b44Var.getLeft(), height, b44Var.getRight() - b44Var.getPaddingRight(), ((b44Var.getMeasuredHeight() + height) - b44Var.getPaddingBottom()) - b44Var.getPaddingTop());
                    float f5 = b44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (s44Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - s44Var.v2 < f34Var.G1() && s44Var.t2 >= 0 && s44Var.u2 >= 0 && s44Var.v2 > 0) {
                            int S = RecyclerView.S(b44Var);
                            int i3 = s44Var.t2;
                            int i4 = S - i3;
                            int i5 = s44Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - s44Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = k63.g.getInterpolation(yze.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = pl.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(pl.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    emVar.setAlpha((int) (255.0f * f4));
                    emVar.setBounds(rect);
                    emVar.setColorFilter(s44Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        emVar.draw(canvas);
                        canvas.restore();
                    } else {
                        emVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // ht3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.o3.Q.invalidate();
                return;
            }
            gr5[] gr5VarArr = ((b44) arrayList.get(i)).f;
            if (gr5VarArr != null) {
                gr5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // ht3
    public final void i(long j) {
        em emVar;
        s44 s44Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            b44 b44Var = (b44) this.P.get(i);
            pm span = b44Var.getSpan();
            gr5[] gr5VarArr = b44Var.f;
            if (span != null && (emVar = (em) s44Var.e2.get(b44Var.d.getDocumentId())) != null && emVar.k != null) {
                emVar.s(j);
                vl vlVar = emVar.k;
                int i2 = this.L;
                gr5 Q = vlVar.Q(gr5VarArr[i2], i2);
                gr5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                emVar.setAlpha(es7.d4);
                int height = (int) (b44Var.getHeight() * 0.03f);
                Rect rect = pl.Q;
                rect.set((b44Var.getPaddingLeft() + b44Var.getLeft()) - this.O, height, (b44Var.getRight() - b44Var.getPaddingRight()) - this.O, ((b44Var.getMeasuredHeight() + height) - b44Var.getPaddingTop()) - b44Var.getPaddingBottom());
                gr5VarArr[i2].d(rect);
                b44Var.b = emVar;
                gr5VarArr[i2].z = emVar.c() ? s44Var.f2 : null;
                arrayList.add(b44Var);
            }
        }
    }
}
