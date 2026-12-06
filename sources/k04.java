// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k04 extends mt3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final /* synthetic */ l04 Q;

    public k04(l04 l04Var) {
        this.Q = l04Var;
    }

    @Override // mt3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 3 || fma.o() == 0;
        if (!z2) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                m04 m04Var = (m04) this.O.get(i3);
                if (m04Var.e != 0.0f || m04Var.d != null || m04Var.getTranslationX() != 0.0f || m04Var.getTranslationY() != 0.0f || m04Var.getAlpha() != 1.0f) {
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
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                return;
            }
            m04 m04Var = (m04) arrayList.get(i);
            m04Var.b.h(canvas, m04Var.a[this.L]);
            i++;
        }
    }

    @Override // mt3
    public final void d(Canvas canvas, float f) {
        jm jmVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                m04 m04Var = (m04) this.O.get(i);
                um umVar = m04Var.c;
                if (umVar != null && (jmVar = (jm) this.Q.E.h1.get(umVar.getDocumentId())) != null && jmVar.k != null && m04Var.b != null) {
                    jmVar.setAlpha((int) (m04Var.getAlpha() * 255.0f * f));
                    float width = ((m04Var.getWidth() - m04Var.getPaddingLeft()) - m04Var.getPaddingRight()) / 2.0f;
                    float height = ((m04Var.getHeight() - m04Var.getPaddingTop()) - m04Var.getPaddingBottom()) / 2.0f;
                    float right = (m04Var.getRight() + m04Var.getLeft()) / 2.0f;
                    float paddingTop = m04Var.getPaddingTop() + height;
                    float f2 = m04Var.e;
                    float f3 = f2 != 0.0f ? 1.0f * (((1.0f - f2) * 0.2f) + 0.8f) : 1.0f;
                    jmVar.setBounds((int) (right - ((m04Var.getScaleX() * width) * f3)), (int) (paddingTop - ((m04Var.getScaleY() * height) * f3)), (int) ((m04Var.getScaleX() * width * f3) + right), (int) ((m04Var.getScaleY() * height * f3) + paddingTop));
                    jmVar.draw(canvas);
                }
            }
        }
    }

    @Override // mt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                t04 t04Var = this.Q.E;
                Pattern pattern = t04.L1;
                t04Var.b.invalidate();
                return;
            }
            ((m04) arrayList.get(i)).a[this.L].c();
            i++;
        }
    }

    @Override // mt3
    public final void i(long j) {
        jm jmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        t04 t04Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            m04 m04Var = (m04) this.O.get(i);
            um umVar = m04Var.c;
            ur5[] ur5VarArr = m04Var.a;
            if (umVar != null && (jmVar = (jm) t04Var.h1.get(umVar.getDocumentId())) != null && jmVar.k != null) {
                jmVar.s(j);
                am amVar = jmVar.k;
                int i2 = this.L;
                ur5 Q = amVar.Q(ur5VarArr[i2], i2);
                ur5VarArr[i2] = Q;
                Q.c = j;
                jmVar.setAlpha(yt7.d4);
                Rect rect = ul.Q;
                rect.set(m04Var.getPaddingLeft() + m04Var.getLeft(), m04Var.getPaddingTop(), m04Var.getRight() - m04Var.getPaddingRight(), m04Var.getMeasuredHeight() - m04Var.getPaddingBottom());
                ur5VarArr[i2].d(rect);
                int w0 = svb.w0(svb.G6, t04Var.H0);
                if (w0 != t04Var.K1 || (porterDuffColorFilter = t04Var.J1) == null) {
                    t04Var.K1 = w0;
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN);
                    t04Var.J1 = porterDuffColorFilter;
                }
                jmVar.setColorFilter(porterDuffColorFilter);
                m04Var.b = jmVar.k;
                arrayList.add(m04Var);
            }
        }
    }
}
