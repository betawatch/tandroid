// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class btc extends pn7 {
    public final /* synthetic */ ViewGroup W1;
    public final /* synthetic */ View[] X1;
    public final /* synthetic */ Context Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btc(Context context, ViewGroup viewGroup, wqb wqbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, wqbVar);
        this.W1 = viewGroup2;
        this.X1 = viewArr;
        this.Y1 = context2;
    }

    @Override // pn7, nz0
    public final void P0(float f) {
        super.P0(f);
        if (this.W1 instanceof xlc) {
            this.s0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // nz0
    public final boolean V0() {
        return !(this.W1 instanceof xlc);
    }

    @Override // pn7
    public final int Z0() {
        return brb.v0(brb.d6, this.J0);
    }

    @Override // pn7, my0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.W1 instanceof xlc) {
            View[] viewArr = this.X1;
            if (viewArr[0] == null) {
                f7a f7aVar = new f7a(this, this.Y1);
                viewArr[0] = f7aVar;
                this.b.addView(f7aVar, 0, dve.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.n1.setPadding(0, 0, 0, 0);
        }
    }
}
