// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c34 extends gt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ e34 S;

    public c34(e34 e34Var) {
        this.S = e34Var;
    }

    @Override // gt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        e34 e34Var = this.S;
        r44 r44Var = e34Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || lka.o() == 0 || !fc6.e(16388);
        if (!z2) {
            boolean z3 = r44Var.v2 > 0 && SystemClock.elapsedRealtime() - r44Var.v2 < e34Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                a44 a44Var = (a44) this.P.get(i4);
                if (a44Var.h != 0.0f || a44Var.n != null || ((i3 = a44Var.a) > r44Var.t2 && i3 < r44Var.u2 && z3)) {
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

    @Override // gt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            a44 a44Var = (a44) arrayList.get(i);
            dm dmVar = a44Var.b;
            if (dmVar != null) {
                er5 er5Var = a44Var.f[this.L];
                ul ulVar = dmVar.k;
                if (ulVar != null) {
                    ulVar.setAlpha(dmVar.l);
                    dmVar.k.h(canvas, er5Var);
                }
            }
            i++;
        }
    }

    @Override // gt3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        dm dmVar;
        e34 e34Var = this.S;
        r44 r44Var = e34Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                a44 a44Var = (a44) this.P.get(i2);
                if (a44Var.getSpan() == null || (dmVar = (dm) r44Var.e2.get(a44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (a44Var.getHeight() * 0.03f);
                    Rect rect = ol.Q;
                    rect.set(a44Var.getPaddingLeft() + a44Var.getLeft(), height, a44Var.getRight() - a44Var.getPaddingRight(), ((a44Var.getMeasuredHeight() + height) - a44Var.getPaddingBottom()) - a44Var.getPaddingTop());
                    float f5 = a44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (r44Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - r44Var.v2 < e34Var.G1() && r44Var.t2 >= 0 && r44Var.u2 >= 0 && r44Var.v2 > 0) {
                            int S = RecyclerView.S(a44Var);
                            int i3 = r44Var.t2;
                            int i4 = S - i3;
                            int i5 = r44Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - r44Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = j63.g.getInterpolation(yze.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = ol.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(ol.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    dmVar.setAlpha((int) (255.0f * f4));
                    dmVar.setBounds(rect);
                    dmVar.setColorFilter(r44Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        dmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        dmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // gt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.o3.Q.invalidate();
                return;
            }
            er5[] er5VarArr = ((a44) arrayList.get(i)).f;
            if (er5VarArr != null) {
                er5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // gt3
    public final void i(long j) {
        dm dmVar;
        r44 r44Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            a44 a44Var = (a44) this.P.get(i);
            om span = a44Var.getSpan();
            er5[] er5VarArr = a44Var.f;
            if (span != null && (dmVar = (dm) r44Var.e2.get(a44Var.d.getDocumentId())) != null && dmVar.k != null) {
                dmVar.s(j);
                ul ulVar = dmVar.k;
                int i2 = this.L;
                er5 Q = ulVar.Q(er5VarArr[i2], i2);
                er5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                dmVar.setAlpha(ds7.d4);
                int height = (int) (a44Var.getHeight() * 0.03f);
                Rect rect = ol.Q;
                rect.set((a44Var.getPaddingLeft() + a44Var.getLeft()) - this.O, height, (a44Var.getRight() - a44Var.getPaddingRight()) - this.O, ((a44Var.getMeasuredHeight() + height) - a44Var.getPaddingTop()) - a44Var.getPaddingBottom());
                er5VarArr[i2].d(rect);
                a44Var.b = dmVar;
                er5VarArr[i2].z = dmVar.c() ? r44Var.f2 : null;
                arrayList.add(a44Var);
            }
        }
    }
}
