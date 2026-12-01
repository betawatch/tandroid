// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lz3 extends ns3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final /* synthetic */ mz3 Q;

    public lz3(mz3 mz3Var) {
        this.Q = mz3Var;
    }

    @Override // ns3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 3 || vja.o() == 0;
        if (!z2) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                nz3 nz3Var = (nz3) this.O.get(i3);
                if (nz3Var.e != 0.0f || nz3Var.d != null || nz3Var.getTranslationX() != 0.0f || nz3Var.getTranslationY() != 0.0f || nz3Var.getAlpha() != 1.0f) {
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
            nz3 nz3Var = (nz3) arrayList.get(i);
            nz3Var.b.h(canvas, nz3Var.a[this.L]);
            i++;
        }
    }

    @Override // ns3
    public final void d(Canvas canvas, float f) {
        vl vlVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                nz3 nz3Var = (nz3) this.O.get(i);
                gm gmVar = nz3Var.c;
                if (gmVar != null && (vlVar = (vl) this.Q.E.h1.get(gmVar.getDocumentId())) != null && vlVar.k != null && nz3Var.b != null) {
                    vlVar.setAlpha((int) (nz3Var.getAlpha() * 255.0f * f));
                    float width = ((nz3Var.getWidth() - nz3Var.getPaddingLeft()) - nz3Var.getPaddingRight()) / 2.0f;
                    float height = ((nz3Var.getHeight() - nz3Var.getPaddingTop()) - nz3Var.getPaddingBottom()) / 2.0f;
                    float right = (nz3Var.getRight() + nz3Var.getLeft()) / 2.0f;
                    float paddingTop = nz3Var.getPaddingTop() + height;
                    float f2 = nz3Var.e;
                    float f3 = f2 != 0.0f ? 1.0f * (((1.0f - f2) * 0.2f) + 0.8f) : 1.0f;
                    vlVar.setBounds((int) (right - ((nz3Var.getScaleX() * width) * f3)), (int) (paddingTop - ((nz3Var.getScaleY() * height) * f3)), (int) ((nz3Var.getScaleX() * width * f3) + right), (int) ((nz3Var.getScaleY() * height * f3) + paddingTop));
                    vlVar.draw(canvas);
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
                uz3 uz3Var = this.Q.E;
                Pattern pattern = uz3.L1;
                uz3Var.b.invalidate();
                return;
            }
            ((nz3) arrayList.get(i)).a[this.L].c();
            i++;
        }
    }

    @Override // ns3
    public final void i(long j) {
        vl vlVar;
        PorterDuffColorFilter porterDuffColorFilter;
        uz3 uz3Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            nz3 nz3Var = (nz3) this.O.get(i);
            gm gmVar = nz3Var.c;
            lq5[] lq5VarArr = nz3Var.a;
            if (gmVar != null && (vlVar = (vl) uz3Var.h1.get(gmVar.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                lq5 Q = mlVar.Q(lq5VarArr[i2], i2);
                lq5VarArr[i2] = Q;
                Q.c = j;
                vlVar.setAlpha(nr7.d4);
                Rect rect = gl.Q;
                rect.set(nz3Var.getPaddingLeft() + nz3Var.getLeft(), nz3Var.getPaddingTop(), nz3Var.getRight() - nz3Var.getPaddingRight(), nz3Var.getMeasuredHeight() - nz3Var.getPaddingBottom());
                lq5VarArr[i2].d(rect);
                int v0 = ctb.v0(ctb.G6, uz3Var.H0);
                if (v0 != uz3Var.K1 || (porterDuffColorFilter = uz3Var.J1) == null) {
                    uz3Var.K1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    uz3Var.J1 = porterDuffColorFilter;
                }
                vlVar.setColorFilter(porterDuffColorFilter);
                nz3Var.b = vlVar.k;
                arrayList.add(nz3Var);
            }
        }
    }
}
