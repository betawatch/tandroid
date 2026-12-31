// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ld5 extends xd5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ qb9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld5(of5 of5Var, Context context) {
        super(context, true);
        this.n = of5Var;
    }

    @Override // xd5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        qb9 qb9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                rd5 rd5Var = ((md5) qb9Var).Q;
                if (rd5Var.I1.getVisibility() == 0 && rd5Var.E4) {
                    rd5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                of5 of5Var = (of5) qb9Var;
                if (of5Var.r && getParticipant() != null) {
                    of5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // xd5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        qb9 qb9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                rd5 rd5Var = ((md5) qb9Var).Q;
                rd5 rd5Var2 = rd5.r5;
                rd5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((of5) qb9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld5(md5 md5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = md5Var;
    }
}
