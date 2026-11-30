// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mb8 extends FrameLayout {
    public kb8[] a;
    public hp6[] b;
    public int c;
    public lb8 d;
    public Paint e;

    public final void a(int i, hp6 hp6Var) {
        String str;
        this.b[i] = hp6Var;
        kb8[] kb8VarArr = this.a;
        if (hp6Var == null) {
            kb8VarArr[i].setVisibility(4);
            return;
        }
        rp6 rp6Var = hp6Var.d;
        kb8 kb8Var = kb8VarArr[i];
        de0 de0Var = kb8Var.a;
        de0Var.r();
        if (rp6Var == null || (str = rp6Var.I) == null) {
            de0Var.setImageDrawable(pqb.R4);
        } else {
            de0Var.s(rp6Var.J, rp6Var.K, true);
            boolean z = rp6Var.b;
            int i2 = rp6Var.C;
            if (z) {
                de0Var.p(a2f.d("vthumb://", i2, ":", str), null, pqb.R4);
            } else {
                de0Var.p(a2f.d("thumb://", i2, ":", str), null, pqb.R4);
            }
        }
        kb8Var.b.setText(hp6Var.c);
        kb8Var.c.setText(String.format("%d", Integer.valueOf(hp6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = gl.P1() ? ((gl.M(490.0f) - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c : ((gl.q.x - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = gl.M(4.0f);
            layoutParams.leftMargin = (gl.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, km8.E(4.0f, M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            kb8[] kb8VarArr = this.a;
            if (i2 >= kb8VarArr.length) {
                this.c = i;
                return;
            } else {
                kb8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(lb8 lb8Var) {
        this.d = lb8Var;
    }
}
