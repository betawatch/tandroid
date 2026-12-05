// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class rxc extends xp7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxc(Context context, ViewGroup viewGroup, hvb hvbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, hvbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // xp7, mz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof mqc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // mz0
    public final boolean P0() {
        return !(this.S1 instanceof mqc);
    }

    @Override // xp7
    public final int T0() {
        return lvb.v0(lvb.d6, this.H0);
    }

    @Override // xp7, ly0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof mqc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                gba gbaVar = new gba(this, this.U1);
                viewArr[0] = gbaVar;
                this.b.addView(gbaVar, 0, j0f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
