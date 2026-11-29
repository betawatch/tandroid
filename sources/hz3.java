// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hz3 extends ns3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final /* synthetic */ iz3 Q;

    public hz3(iz3 iz3Var) {
        this.Q = iz3Var;
    }

    @Override // ns3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 3 || rha.o() == 0;
        if (!z2) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                jz3 jz3Var = (jz3) this.O.get(i3);
                if (jz3Var.e != 0.0f || jz3Var.d != null || jz3Var.getTranslationX() != 0.0f || jz3Var.getTranslationY() != 0.0f || jz3Var.getAlpha() != 1.0f) {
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
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                return;
            }
            jz3 jz3Var = (jz3) arrayList.get(i);
            jz3Var.b.h(canvas, jz3Var.a[this.L]);
            i++;
        }
    }

    @Override // ns3
    public final void d(Canvas canvas, float f) {
        wm wmVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                jz3 jz3Var = (jz3) this.O.get(i);
                hn hnVar = jz3Var.c;
                if (hnVar != null && (wmVar = (wm) this.Q.E.l1.get(hnVar.getDocumentId())) != null && wmVar.k != null && jz3Var.b != null) {
                    wmVar.setAlpha((int) (jz3Var.getAlpha() * 255.0f * f));
                    float width = ((jz3Var.getWidth() - jz3Var.getPaddingLeft()) - jz3Var.getPaddingRight()) / 2.0f;
                    float height = ((jz3Var.getHeight() - jz3Var.getPaddingTop()) - jz3Var.getPaddingBottom()) / 2.0f;
                    float right = (jz3Var.getRight() + jz3Var.getLeft()) / 2.0f;
                    float paddingTop = jz3Var.getPaddingTop() + height;
                    float f2 = jz3Var.e;
                    float f3 = f2 != 0.0f ? 1.0f * (((1.0f - f2) * 0.2f) + 0.8f) : 1.0f;
                    wmVar.setBounds((int) (right - ((jz3Var.getScaleX() * width) * f3)), (int) (paddingTop - ((jz3Var.getScaleY() * height) * f3)), (int) ((jz3Var.getScaleX() * width * f3) + right), (int) ((jz3Var.getScaleY() * height * f3) + paddingTop));
                    wmVar.draw(canvas);
                }
            }
        }
    }

    @Override // ns3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                qz3 qz3Var = this.Q.E;
                Pattern pattern = qz3.P1;
                qz3Var.b.invalidate();
                return;
            }
            ((jz3) arrayList.get(i)).a[this.L].c();
            i++;
        }
    }

    @Override // ns3
    public final void i(long j) {
        wm wmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        qz3 qz3Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            jz3 jz3Var = (jz3) this.O.get(i);
            hn hnVar = jz3Var.c;
            gp5[] gp5VarArr = jz3Var.a;
            if (hnVar != null && (wmVar = (wm) qz3Var.l1.get(hnVar.getDocumentId())) != null && wmVar.k != null) {
                wmVar.s(j);
                nm nmVar = wmVar.k;
                int i2 = this.L;
                gp5 Q = nmVar.Q(gp5VarArr[i2], i2);
                gp5VarArr[i2] = Q;
                Q.c = j;
                wmVar.setAlpha(op7.d4);
                Rect rect = hm.Q;
                rect.set(jz3Var.getPaddingLeft() + jz3Var.getLeft(), jz3Var.getPaddingTop(), jz3Var.getRight() - jz3Var.getPaddingRight(), jz3Var.getMeasuredHeight() - jz3Var.getPaddingBottom());
                gp5VarArr[i2].d(rect);
                int v0 = brb.v0(brb.G6, qz3Var.J0);
                if (v0 != qz3Var.O1 || (porterDuffColorFilter = qz3Var.N1) == null) {
                    qz3Var.O1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    qz3Var.N1 = porterDuffColorFilter;
                }
                wmVar.setColorFilter(porterDuffColorFilter);
                jz3Var.b = wmVar.k;
                arrayList.add(jz3Var);
            }
        }
    }
}
