// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j34 extends ot3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ l34 S;

    public j34(l34 l34Var) {
        this.S = l34Var;
    }

    @Override // ot3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        l34 l34Var = this.S;
        y44 y44Var = l34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || uma.o() == 0 || !ae6.e(16388);
        if (!z2) {
            boolean z3 = y44Var.v2 > 0 && SystemClock.elapsedRealtime() - y44Var.v2 < l34Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                h44 h44Var = (h44) this.P.get(i4);
                if (h44Var.h != 0.0f || h44Var.n != null || ((i3 = h44Var.a) > y44Var.t2 && i3 < y44Var.u2 && z3)) {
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

    @Override // ot3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            h44 h44Var = (h44) arrayList.get(i);
            pm pmVar = h44Var.b;
            if (pmVar != null) {
                xs5 xs5Var = h44Var.f[this.L];
                gm gmVar = pmVar.k;
                if (gmVar != null) {
                    gmVar.setAlpha(pmVar.l);
                    pmVar.k.h(canvas, xs5Var);
                }
            }
            i++;
        }
    }

    @Override // ot3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        pm pmVar;
        l34 l34Var = this.S;
        y44 y44Var = l34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                h44 h44Var = (h44) this.P.get(i2);
                if (h44Var.getSpan() == null || (pmVar = (pm) y44Var.e2.get(h44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (h44Var.getHeight() * 0.03f);
                    Rect rect = am.Q;
                    rect.set(h44Var.getPaddingLeft() + h44Var.getLeft(), height, h44Var.getRight() - h44Var.getPaddingRight(), ((h44Var.getMeasuredHeight() + height) - h44Var.getPaddingBottom()) - h44Var.getPaddingTop());
                    float f5 = h44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (y44Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - y44Var.v2 < l34Var.G1() && y44Var.t2 >= 0 && y44Var.u2 >= 0 && y44Var.v2 > 0) {
                            int S = RecyclerView.S(h44Var);
                            int i3 = y44Var.t2;
                            int i4 = S - i3;
                            int i5 = y44Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - y44Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = r63.g.getInterpolation(i2f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = am.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(am.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    pmVar.setAlpha((int) (255.0f * f4));
                    pmVar.setBounds(rect);
                    pmVar.setColorFilter(y44Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        pmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        pmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // ot3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.p3.Q.invalidate();
                return;
            }
            xs5[] xs5VarArr = ((h44) arrayList.get(i)).f;
            if (xs5VarArr != null) {
                xs5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // ot3
    public final void i(long j) {
        pm pmVar;
        y44 y44Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            h44 h44Var = (h44) this.P.get(i);
            an span = h44Var.getSpan();
            xs5[] xs5VarArr = h44Var.f;
            if (span != null && (pmVar = (pm) y44Var.e2.get(h44Var.d.getDocumentId())) != null && pmVar.k != null) {
                pmVar.s(j);
                gm gmVar = pmVar.k;
                int i2 = this.L;
                xs5 Q = gmVar.Q(xs5VarArr[i2], i2);
                xs5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                pmVar.setAlpha(ru7.d4);
                int height = (int) (h44Var.getHeight() * 0.03f);
                Rect rect = am.Q;
                rect.set((h44Var.getPaddingLeft() + h44Var.getLeft()) - this.O, height, (h44Var.getRight() - h44Var.getPaddingRight()) - this.O, ((h44Var.getMeasuredHeight() + height) - h44Var.getPaddingTop()) - h44Var.getPaddingBottom());
                xs5VarArr[i2].d(rect);
                h44Var.b = pmVar;
                xs5VarArr[i2].z = pmVar.c() ? y44Var.f2 : null;
                arrayList.add(h44Var);
            }
        }
    }
}
