// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i24 extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ k24 S;

    public i24(k24 k24Var) {
        this.S = k24Var;
    }

    @Override // ns3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        k24 k24Var = this.S;
        x34 x34Var = k24Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || vja.o() == 0 || !mb6.e(16388);
        if (!z2) {
            boolean z3 = x34Var.v2 > 0 && SystemClock.elapsedRealtime() - x34Var.v2 < k24Var.F1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                g34 g34Var = (g34) this.P.get(i4);
                if (g34Var.h != 0.0f || g34Var.n != null || ((i3 = g34Var.a) > x34Var.t2 && i3 < x34Var.u2 && z3)) {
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

    @Override // ns3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            g34 g34Var = (g34) arrayList.get(i);
            vl vlVar = g34Var.b;
            if (vlVar != null) {
                lq5 lq5Var = g34Var.f[this.L];
                ml mlVar = vlVar.k;
                if (mlVar != null) {
                    mlVar.setAlpha(vlVar.l);
                    vlVar.k.h(canvas, lq5Var);
                }
            }
            i++;
        }
    }

    @Override // ns3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        vl vlVar;
        k24 k24Var = this.S;
        x34 x34Var = k24Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                g34 g34Var = (g34) this.P.get(i2);
                if (g34Var.getSpan() == null || (vlVar = (vl) x34Var.e2.get(g34Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (g34Var.getHeight() * 0.03f);
                    Rect rect = gl.Q;
                    rect.set(g34Var.getPaddingLeft() + g34Var.getLeft(), height, g34Var.getRight() - g34Var.getPaddingRight(), ((g34Var.getMeasuredHeight() + height) - g34Var.getPaddingBottom()) - g34Var.getPaddingTop());
                    float f5 = g34Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (x34Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - x34Var.v2 < k24Var.F1() && x34Var.t2 >= 0 && x34Var.u2 >= 0 && x34Var.v2 > 0) {
                            int S = RecyclerView.S(g34Var);
                            int i3 = x34Var.t2;
                            int i4 = S - i3;
                            int i5 = x34Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - x34Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = q53.g.getInterpolation(aze.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = gl.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(gl.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    vlVar.setAlpha((int) (255.0f * f4));
                    vlVar.setBounds(rect);
                    vlVar.setColorFilter(x34Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        vlVar.draw(canvas);
                        canvas.restore();
                    } else {
                        vlVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // ns3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.o3.Q.invalidate();
                return;
            }
            lq5[] lq5VarArr = ((g34) arrayList.get(i)).f;
            if (lq5VarArr != null) {
                lq5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // ns3
    public final void i(long j) {
        vl vlVar;
        x34 x34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            g34 g34Var = (g34) this.P.get(i);
            gm span = g34Var.getSpan();
            lq5[] lq5VarArr = g34Var.f;
            if (span != null && (vlVar = (vl) x34Var.e2.get(g34Var.d.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                lq5 Q = mlVar.Q(lq5VarArr[i2], i2);
                lq5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                vlVar.setAlpha(nr7.d4);
                int height = (int) (g34Var.getHeight() * 0.03f);
                Rect rect = gl.Q;
                rect.set((g34Var.getPaddingLeft() + g34Var.getLeft()) - this.O, height, (g34Var.getRight() - g34Var.getPaddingRight()) - this.O, ((g34Var.getMeasuredHeight() + height) - g34Var.getPaddingTop()) - g34Var.getPaddingBottom());
                lq5VarArr[i2].d(rect);
                g34Var.b = vlVar;
                lq5VarArr[i2].z = vlVar.c() ? x34Var.f2 : null;
                arrayList.add(g34Var);
            }
        }
    }
}
