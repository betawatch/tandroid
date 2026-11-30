// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ly3 extends pr3 {
    public int N;
    public ArrayList O;
    public final ArrayList P = new ArrayList();
    public final /* synthetic */ my3 Q;

    public ly3(my3 my3Var) {
        this.Q = my3Var;
    }

    @Override // pr3
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return;
        }
        boolean z = true;
        boolean z2 = arrayList.size() <= 3 || kha.o() == 0;
        if (!z2) {
            for (int i3 = 0; i3 < this.O.size(); i3++) {
                ny3 ny3Var = (ny3) this.O.get(i3);
                if (ny3Var.e != 0.0f || ny3Var.d != null || ny3Var.getTranslationX() != 0.0f || ny3Var.getTranslationY() != 0.0f || ny3Var.getAlpha() != 1.0f) {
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
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                return;
            }
            ny3 ny3Var = (ny3) arrayList.get(i);
            ny3Var.b.h(canvas, ny3Var.a[this.L]);
            i++;
        }
    }

    @Override // pr3
    public final void d(Canvas canvas, float f) {
        vl vlVar;
        if (this.O != null) {
            for (int i = 0; i < this.O.size(); i++) {
                ny3 ny3Var = (ny3) this.O.get(i);
                gm gmVar = ny3Var.c;
                if (gmVar != null && (vlVar = (vl) this.Q.E.l1.get(gmVar.getDocumentId())) != null && vlVar.k != null && ny3Var.b != null) {
                    vlVar.setAlpha((int) (ny3Var.getAlpha() * 255.0f * f));
                    float width = ((ny3Var.getWidth() - ny3Var.getPaddingLeft()) - ny3Var.getPaddingRight()) / 2.0f;
                    float height = ((ny3Var.getHeight() - ny3Var.getPaddingTop()) - ny3Var.getPaddingBottom()) / 2.0f;
                    float right = (ny3Var.getRight() + ny3Var.getLeft()) / 2.0f;
                    float paddingTop = ny3Var.getPaddingTop() + height;
                    float f2 = ny3Var.e;
                    float f3 = f2 != 0.0f ? 1.0f * (((1.0f - f2) * 0.2f) + 0.8f) : 1.0f;
                    vlVar.setBounds((int) (right - ((ny3Var.getScaleX() * width) * f3)), (int) (paddingTop - ((ny3Var.getScaleY() * height) * f3)), (int) ((ny3Var.getScaleX() * width * f3) + right), (int) ((ny3Var.getScaleY() * height * f3) + paddingTop));
                    vlVar.draw(canvas);
                }
            }
        }
    }

    @Override // pr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                uy3 uy3Var = this.Q.E;
                Pattern pattern = uy3.P1;
                uy3Var.b.invalidate();
                return;
            }
            ((ny3) arrayList.get(i)).a[this.L].c();
            i++;
        }
    }

    @Override // pr3
    public final void i(long j) {
        vl vlVar;
        PorterDuffColorFilter porterDuffColorFilter;
        uy3 uy3Var = this.Q.E;
        ArrayList arrayList = this.P;
        arrayList.clear();
        for (int i = 0; i < this.O.size(); i++) {
            ny3 ny3Var = (ny3) this.O.get(i);
            gm gmVar = ny3Var.c;
            ko5[] ko5VarArr = ny3Var.a;
            if (gmVar != null && (vlVar = (vl) uy3Var.l1.get(gmVar.getDocumentId())) != null && vlVar.k != null) {
                vlVar.s(j);
                ml mlVar = vlVar.k;
                int i2 = this.L;
                ko5 Q = mlVar.Q(ko5VarArr[i2], i2);
                ko5VarArr[i2] = Q;
                Q.c = j;
                vlVar.setAlpha(ep7.d4);
                Rect rect = gl.Q;
                rect.set(ny3Var.getPaddingLeft() + ny3Var.getLeft(), ny3Var.getPaddingTop(), ny3Var.getRight() - ny3Var.getPaddingRight(), ny3Var.getMeasuredHeight() - ny3Var.getPaddingBottom());
                ko5VarArr[i2].d(rect);
                int v0 = pqb.v0(pqb.G6, uy3Var.J0);
                if (v0 != uy3Var.O1 || (porterDuffColorFilter = uy3Var.N1) == null) {
                    uy3Var.O1 = v0;
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
                    uy3Var.N1 = porterDuffColorFilter;
                }
                vlVar.setColorFilter(porterDuffColorFilter);
                ny3Var.b = vlVar.k;
                arrayList.add(ny3Var);
            }
        }
    }
}
