// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e24 extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ g24 S;

    public e24(g24 g24Var) {
        this.S = g24Var;
    }

    @Override // ns3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        g24 g24Var = this.S;
        t34 t34Var = g24Var.o3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || rha.o() == 0 || !ga6.e(16388);
        if (!z2) {
            boolean z3 = t34Var.v2 > 0 && SystemClock.elapsedRealtime() - t34Var.v2 < g24Var.B1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                c34 c34Var = (c34) this.P.get(i4);
                if (c34Var.h != 0.0f || c34Var.n != null || ((i3 = c34Var.a) > t34Var.t2 && i3 < t34Var.u2 && z3)) {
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
            c34 c34Var = (c34) arrayList.get(i);
            wm wmVar = c34Var.b;
            if (wmVar != null) {
                gp5 gp5Var = c34Var.f[this.L];
                nm nmVar = wmVar.k;
                if (nmVar != null) {
                    nmVar.setAlpha(wmVar.l);
                    wmVar.k.h(canvas, gp5Var);
                }
            }
            i++;
        }
    }

    @Override // ns3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        wm wmVar;
        g24 g24Var = this.S;
        t34 t34Var = g24Var.o3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                c34 c34Var = (c34) this.P.get(i2);
                if (c34Var.getSpan() == null || (wmVar = (wm) t34Var.e2.get(c34Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (c34Var.getHeight() * 0.03f);
                    Rect rect = hm.Q;
                    rect.set(c34Var.getPaddingLeft() + c34Var.getLeft(), height, c34Var.getRight() - c34Var.getPaddingRight(), ((c34Var.getMeasuredHeight() + height) - c34Var.getPaddingBottom()) - c34Var.getPaddingTop());
                    float f5 = c34Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (t34Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - t34Var.v2 < g24Var.B1() && t34Var.t2 >= 0 && t34Var.u2 >= 0 && t34Var.v2 > 0) {
                            int S = RecyclerView.S(c34Var);
                            int i3 = t34Var.t2;
                            int i4 = S - i3;
                            int i5 = t34Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - t34Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = r53.g.getInterpolation(owe.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = hm.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(hm.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    wmVar.setAlpha((int) (255.0f * f4));
                    wmVar.setBounds(rect);
                    wmVar.setColorFilter(t34Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        wmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        wmVar.draw(canvas);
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
            gp5[] gp5VarArr = ((c34) arrayList.get(i)).f;
            if (gp5VarArr != null) {
                gp5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // ns3
    public final void i(long j) {
        wm wmVar;
        t34 t34Var = this.S.o3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            c34 c34Var = (c34) this.P.get(i);
            hn span = c34Var.getSpan();
            gp5[] gp5VarArr = c34Var.f;
            if (span != null && (wmVar = (wm) t34Var.e2.get(c34Var.d.getDocumentId())) != null && wmVar.k != null) {
                wmVar.s(j);
                nm nmVar = wmVar.k;
                int i2 = this.L;
                gp5 Q = nmVar.Q(gp5VarArr[i2], i2);
                gp5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                wmVar.setAlpha(op7.d4);
                int height = (int) (c34Var.getHeight() * 0.03f);
                Rect rect = hm.Q;
                rect.set((c34Var.getPaddingLeft() + c34Var.getLeft()) - this.O, height, (c34Var.getRight() - c34Var.getPaddingRight()) - this.O, ((c34Var.getMeasuredHeight() + height) - c34Var.getPaddingTop()) - c34Var.getPaddingBottom());
                gp5VarArr[i2].d(rect);
                c34Var.b = wmVar;
                gp5VarArr[i2].z = wmVar.c() ? t34Var.f2 : null;
                arrayList.add(c34Var);
            }
        }
    }
}
