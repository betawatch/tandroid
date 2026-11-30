// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rsc extends um7 {
    public final /* synthetic */ ViewGroup W1;
    public final /* synthetic */ View[] X1;
    public final /* synthetic */ Context Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsc(Context context, ViewGroup viewGroup, kqb kqbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, kqbVar);
        this.W1 = viewGroup2;
        this.X1 = viewArr;
        this.Y1 = context2;
    }

    @Override // um7, oy0
    public final void P0(float f) {
        super.P0(f);
        if (this.W1 instanceof mlc) {
            this.s0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // oy0
    public final boolean V0() {
        return !(this.W1 instanceof mlc);
    }

    @Override // um7
    public final int Z0() {
        return pqb.v0(pqb.d6, this.J0);
    }

    @Override // um7, nx0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.W1 instanceof mlc) {
            View[] viewArr = this.X1;
            if (viewArr[0] == null) {
                y6a y6aVar = new y6a(this, this.Y1);
                viewArr[0] = y6aVar;
                this.b.addView(y6aVar, 0, que.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.n1.setPadding(0, 0, 0, 0);
        }
    }
}
