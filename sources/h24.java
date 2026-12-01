// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class h24 extends ms3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ j24 S;

    public h24(j24 j24Var) {
        this.S = j24Var;
    }

    @Override // ms3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        j24 j24Var = this.S;
        w34 w34Var = j24Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || wja.o() == 0 || !mb6.e(16388);
        if (!z2) {
            boolean z3 = w34Var.v2 > 0 && SystemClock.elapsedRealtime() - w34Var.v2 < j24Var.F1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                f34 f34Var = (f34) this.P.get(i4);
                if (f34Var.h != 0.0f || f34Var.n != null || ((i3 = f34Var.a) > w34Var.t2 && i3 < w34Var.u2 && z3)) {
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

    @Override // ms3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            f34 f34Var = (f34) arrayList.get(i);
            vl vlVar = f34Var.b;
            if (vlVar != null) {
                kq5 kq5Var = f34Var.f[this.L];
                ml mlVar = vlVar.k;
                if (mlVar != null) {
                    mlVar.setAlpha(vlVar.l);
                    vlVar.k.h(canvas, kq5Var);
                }
            }
            i++;
        }
    }

    @Override // ms3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        vl vlVar;
        j24 j24Var = this.S;
        w34 w34Var = j24Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                f34 f34Var = (f34) this.P.get(i2);
                if (f34Var.getSpan() == null || (vlVar = (vl) w34Var.e2.get(f34Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (f34Var.getHeight() * 0.03f);
                    Rect rect = gl.Q;
                    rect.set(f34Var.getPaddingLeft() + f34Var.getLeft(), height, f34Var.getRight() - f34Var.getPaddingRight(), ((f34Var.getMeasuredHeight() + height) - f34Var.getPaddingBottom()) - f34Var.getPaddingTop());
                    float f5 = f34Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (w34Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - w34Var.v2 < j24Var.F1() && w34Var.t2 >= 0 && w34Var.u2 >= 0 && w34Var.v2 > 0) {
                            int S = RecyclerView.S(f34Var);
                            int i3 = w34Var.t2;
                            int i4 = S - i3;
                            int i5 = w34Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - w34Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = q53.g.getInterpolation(bze.a(elapsedRealtime, 0.0f, 1.0f));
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
                    vlVar.setColorFilter(w34Var.f2);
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

    @Override // ms3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.o3.Q.invalidate();
                return;
            }
            kq5[] kq5VarArr = ((f34) arrayList.get(i)).f;
            if (kq5VarArr != null) {
                kq5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // ms3
    public final void i(long j) {
        vl vlVar;
        w34 w34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            f34 f34Var = (f34) this.P.get(i);
            gm span = f34Var.getSpan();
            kq5[] kq5VarArr = f34Var.f;
            if (span != null && (vlVar = (vl) w34Var.e2.get(f34Var.d.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                kq5 Q = mlVar.Q(kq5VarArr[i2], i2);
                kq5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                vlVar.setAlpha(or7.d4);
                int height = (int) (f34Var.getHeight() * 0.03f);
                Rect rect = gl.Q;
                rect.set((f34Var.getPaddingLeft() + f34Var.getLeft()) - this.O, height, (f34Var.getRight() - f34Var.getPaddingRight()) - this.O, ((f34Var.getMeasuredHeight() + height) - f34Var.getPaddingTop()) - f34Var.getPaddingBottom());
                kq5VarArr[i2].d(rect);
                f34Var.b = vlVar;
                kq5VarArr[i2].z = vlVar.c() ? w34Var.f2 : null;
                arrayList.add(f34Var);
            }
        }
    }
}
