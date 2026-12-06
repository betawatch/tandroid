// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h34 extends mt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final /* synthetic */ j34 S;

    public h34(j34 j34Var) {
        this.S = j34Var;
    }

    @Override // mt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        int i3;
        j34 j34Var = this.S;
        w44 w44Var = j34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 4 || fma.o() == 0 || !wc6.e(16388);
        if (!z2) {
            boolean z3 = w44Var.v2 > 0 && SystemClock.elapsedRealtime() - w44Var.v2 < j34Var.G1();
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                f44 f44Var = (f44) this.P.get(i4);
                if (f44Var.h != 0.0f || f44Var.n != null || ((i3 = f44Var.a) > w44Var.t2 && i3 < w44Var.u2 && z3)) {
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

    @Override // mt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            f44 f44Var = (f44) arrayList.get(i);
            jm jmVar = f44Var.b;
            if (jmVar != null) {
                ur5 ur5Var = f44Var.f[this.L];
                am amVar = jmVar.k;
                if (amVar != null) {
                    amVar.setAlpha(jmVar.l);
                    jmVar.k.h(canvas, ur5Var);
                }
            }
            i++;
        }
    }

    @Override // mt3
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        jm jmVar;
        j34 j34Var = this.S;
        w44 w44Var = j34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f3 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f4 = f;
            while (i2 < this.P.size()) {
                f44 f44Var = (f44) this.P.get(i2);
                if (f44Var.getSpan() == null || (jmVar = (jm) w44Var.e2.get(f44Var.d.getDocumentId())) == null) {
                    i = i2;
                    f2 = f3;
                } else {
                    int height = (int) (f44Var.getHeight() * 0.03f);
                    Rect rect = ul.Q;
                    rect.set(f44Var.getPaddingLeft() + f44Var.getLeft(), height, f44Var.getRight() - f44Var.getPaddingRight(), ((f44Var.getMeasuredHeight() + height) - f44Var.getPaddingBottom()) - f44Var.getPaddingTop());
                    float f5 = f44Var.h;
                    float f6 = f5 != f3 ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                    if (w44Var.v2 > 0) {
                        i = i2;
                        if (SystemClock.elapsedRealtime() - w44Var.v2 < j34Var.G1() && w44Var.t2 >= 0 && w44Var.u2 >= 0 && w44Var.v2 > 0) {
                            int S = RecyclerView.S(f44Var);
                            int i3 = w44Var.t2;
                            int i4 = S - i3;
                            int i5 = w44Var.u2 - i3;
                            if (i4 >= 0 && i4 < i5) {
                                float max = Math.max(600L, Math.min(55, r7 - i3) * 40);
                                SystemClock.elapsedRealtime();
                                float elapsedRealtime = (SystemClock.elapsedRealtime() - w44Var.v2) / max;
                                f2 = 0.0f;
                                float interpolation = n63.g.getInterpolation(t1f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i5;
                                float f8 = f7 / 4.0f;
                                float s = ul.s(interpolation, i4, f7, f8);
                                int i6 = i5 / 4;
                                f6 *= (this.R.getInterpolation(ul.s(interpolation, i4 + i6, i5 + i6, f8)) * 0.5f) + 0.5f;
                                f4 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i2;
                        f2 = f3;
                    }
                    jmVar.setAlpha((int) (255.0f * f4));
                    jmVar.setBounds(rect);
                    jmVar.setColorFilter(w44Var.f2);
                    if (f6 != 1.0f) {
                        canvas.save();
                        canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                        jmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        jmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i2 = i + 1;
                f3 = f9;
            }
            canvas.restore();
        }
    }

    @Override // mt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.S.p3.Q.invalidate();
                return;
            }
            ur5[] ur5VarArr = ((f44) arrayList.get(i)).f;
            if (ur5VarArr != null) {
                ur5VarArr[this.L].c();
            }
            i++;
        }
    }

    @Override // mt3
    public final void i(long j) {
        jm jmVar;
        w44 w44Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            f44 f44Var = (f44) this.P.get(i);
            um span = f44Var.getSpan();
            ur5[] ur5VarArr = f44Var.f;
            if (span != null && (jmVar = (jm) w44Var.e2.get(f44Var.d.getDocumentId())) != null && jmVar.k != null) {
                jmVar.s(j);
                am amVar = jmVar.k;
                int i2 = this.L;
                ur5 Q = amVar.Q(ur5VarArr[i2], i2);
                ur5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                jmVar.setAlpha(yt7.d4);
                int height = (int) (f44Var.getHeight() * 0.03f);
                Rect rect = ul.Q;
                rect.set((f44Var.getPaddingLeft() + f44Var.getLeft()) - this.O, height, (f44Var.getRight() - f44Var.getPaddingRight()) - this.O, ((f44Var.getMeasuredHeight() + height) - f44Var.getPaddingTop()) - f44Var.getPaddingBottom());
                ur5VarArr[i2].d(rect);
                f44Var.b = jmVar;
                ur5VarArr[i2].z = jmVar.c() ? w44Var.f2 : null;
                arrayList.add(f44Var);
            }
        }
    }
}
