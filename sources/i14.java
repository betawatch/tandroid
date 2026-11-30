// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i14 extends pr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ k14 S;

    public i14(k14 k14Var) {
        this.S = k14Var;
    }

    @Override // pr3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        k14 k14Var = this.S;
        x24 x24Var = k14Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || kha.o() == 0 || !l96.e(16388);
        if (!z2) {
            boolean z3 = x24Var.v2 > 0 && SystemClock.elapsedRealtime() - x24Var.v2 < k14Var.C1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                g24 g24Var = (g24) this.P.get(i4);
                if (g24Var.h != 0.0f || g24Var.n != null || ((i3 = g24Var.a) > x24Var.t2 && i3 < x24Var.u2 && z3)) {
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

    @Override // pr3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            g24 g24Var = (g24) arrayList.get(i);
            vl vlVar = g24Var.b;
            if (vlVar != null) {
                ko5 ko5Var = g24Var.f[this.L];
                ml mlVar = vlVar.k;
                if (mlVar != null) {
                    mlVar.setAlpha(vlVar.l);
                    vlVar.k.h(canvas, ko5Var);
                }
            }
            i++;
        }
    }

    @Override // pr3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        vl vlVar;
        k14 k14Var = this.S;
        x24 x24Var = k14Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                g24 g24Var = (g24) this.P.get(i2);
                if (g24Var.getSpan() == null || (vlVar = (vl) x24Var.e2.get(g24Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (g24Var.getHeight() * 0.03f);
                    Rect rect = gl.Q;
                    rect.set(g24Var.getPaddingLeft() + g24Var.getLeft(), height, g24Var.getRight() - g24Var.getPaddingRight(), ((g24Var.getMeasuredHeight() + height) - g24Var.getPaddingBottom()) - g24Var.getPaddingTop());
                    float f5 = g24Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (x24Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - x24Var.v2 < k14Var.C1() && x24Var.t2 >= 0 && x24Var.u2 >= 0 && x24Var.v2 > 0) {
                            int S = RecyclerView.S(g24Var);
                            int i3 = x24Var.t2;
                            int i4 = S - i3;
                            int i5 = x24Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - x24Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = t43.g.getInterpolation(bwe.a(elapsedRealtime, 0.0f, 1.0f));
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
                    vlVar.setColorFilter(x24Var.f2);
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

    @Override // pr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.o3.Q.invalidate();
                return;
            }
            ko5[] ko5VarArr = ((g24) arrayList.get(i)).f;
            if (ko5VarArr != null) {
                ko5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // pr3
    public final void i(long j) {
        vl vlVar;
        x24 x24Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            g24 g24Var = (g24) this.P.get(i);
            gm span = g24Var.getSpan();
            ko5[] ko5VarArr = g24Var.f;
            if (span != null && (vlVar = (vl) x24Var.e2.get(g24Var.d.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                ko5 Q = mlVar.Q(ko5VarArr[i2], i2);
                ko5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                vlVar.setAlpha(ep7.d4);
                int height = (int) (g24Var.getHeight() * 0.03f);
                Rect rect = gl.Q;
                rect.set((g24Var.getPaddingLeft() + g24Var.getLeft()) - this.O, height, (g24Var.getRight() - g24Var.getPaddingRight()) - this.O, ((g24Var.getMeasuredHeight() + height) - g24Var.getPaddingTop()) - g24Var.getPaddingBottom());
                ko5VarArr[i2].d(rect);
                g24Var.b = vlVar;
                ko5VarArr[i2].z = vlVar.c() ? x24Var.f2 : null;
                arrayList.add(g24Var);
            }
        }
    }
}
