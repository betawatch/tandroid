// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d14 extends fu3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final /* synthetic */ e14 Q;

    public d14(e14 e14Var) {
        this.Q = e14Var;
    }

    @Override // fu3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 3 || hoa.o() == 0;
        if (!z2) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                f14 f14Var = (f14) this.O.get(i3);
                if (f14Var.e != 0.0f || f14Var.d != null || f14Var.getTranslationX() != 0.0f || f14Var.getTranslationY() != 0.0f || f14Var.getAlpha() != 1.0f) {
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

    @Override // fu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                return;
            }
            f14 f14Var = (f14) arrayList.get(i);
            f14Var.b.h(canvas, f14Var.a[this.L]);
            i++;
        }
    }

    @Override // fu3
    public final void d(Canvas canvas, float f) {
        qm qmVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                f14 f14Var = (f14) this.O.get(i);
                bn bnVar = f14Var.c;
                if (bnVar != null && (qmVar = (qm) this.Q.E.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null && f14Var.b != null) {
                    qmVar.setAlpha((int) (f14Var.getAlpha() * 255.0f * f));
                    float width = ((f14Var.getWidth() - f14Var.getPaddingLeft()) - f14Var.getPaddingRight()) / 2.0f;
                    float height = ((f14Var.getHeight() - f14Var.getPaddingTop()) - f14Var.getPaddingBottom()) / 2.0f;
                    float right = (f14Var.getRight() + f14Var.getLeft()) / 2.0f;
                    float paddingTop = f14Var.getPaddingTop() + height;
                    float f2 = f14Var.e;
                    float f3 = f2 != 0.0f ? 1.0f * (((1.0f - f2) * 0.2f) + 0.8f) : 1.0f;
                    qmVar.setBounds((int) (right - ((f14Var.getScaleX() * width) * f3)), (int) (paddingTop - ((f14Var.getScaleY() * height) * f3)), (int) ((f14Var.getScaleX() * width * f3) + right), (int) ((f14Var.getScaleY() * height * f3) + paddingTop));
                    qmVar.draw(canvas);
                }
            }
        }
    }

    @Override // fu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                m14 m14Var = this.Q.E;
                Pattern pattern = m14.L1;
                m14Var.b.invalidate();
                return;
            }
            ((f14) arrayList.get(i)).a[this.L].c();
            i++;
        }
    }

    @Override // fu3
    public final void i(long j) {
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        m14 m14Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            f14 f14Var = (f14) this.O.get(i);
            bn bnVar = f14Var.c;
            vt5[] vt5VarArr = f14Var.a;
            if (bnVar != null && (qmVar = (qm) m14Var.h1.get(bnVar.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                vt5 Q = hmVar.Q(vt5VarArr[i2], i2);
                vt5VarArr[i2] = Q;
                Q.c = j;
                qmVar.setAlpha(sv7.d4);
                Rect rect = bm.Q;
                rect.set(f14Var.getPaddingLeft() + f14Var.getLeft(), f14Var.getPaddingTop(), f14Var.getRight() - f14Var.getPaddingRight(), f14Var.getMeasuredHeight() - f14Var.getPaddingBottom());
                vt5VarArr[i2].d(rect);
                int u0 = eyb.u0(eyb.A6, m14Var.H0);
                if (u0 != m14Var.K1 || (porterDuffColorFilter = m14Var.J1) == null) {
                    m14Var.K1 = u0;
                    porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
                    m14Var.J1 = porterDuffColorFilter;
                }
                qmVar.setColorFilter(porterDuffColorFilter);
                f14Var.b = qmVar.k;
                arrayList.add(f14Var);
            }
        }
    }
}
