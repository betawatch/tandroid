// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class buc extends wn7 {
    public final /* synthetic */ ViewGroup W1;
    public final /* synthetic */ View[] X1;
    public final /* synthetic */ Context Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public buc(Context context, ViewGroup viewGroup, trb trbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, trbVar);
        this.W1 = viewGroup2;
        this.X1 = viewArr;
        this.Y1 = context2;
    }

    @Override // wn7, oy0
    public final void P0(float f) {
        super.P0(f);
        if (this.W1 instanceof umc) {
            this.s0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // oy0
    public final boolean V0() {
        return !(this.W1 instanceof umc);
    }

    @Override // wn7
    public final int Z0() {
        return xrb.v0(xrb.d6, this.J0);
    }

    @Override // wn7, nx0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.W1 instanceof umc) {
            View[] viewArr = this.X1;
            if (viewArr[0] == null) {
                f8a f8aVar = new f8a(this, this.Y1);
                viewArr[0] = f8aVar;
                this.b.addView(f8aVar, 0, rwe.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.n1.setPadding(0, 0, 0, 0);
        }
    }
}
