// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz b;

    public /* synthetic */ uy(fz fzVar, byte b) {
        this.a = b;
        this.b = fzVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fz fzVar = this.b;
        switch (b) {
            case 0:
                fzVar.dismiss();
                break;
            case 1:
                int value = fzVar.T1.getValue();
                int e = (int) fzVar.c2.e();
                if (value >= e) {
                    fzVar.W0(value);
                    break;
                } else {
                    gl.A3(fzVar.R1);
                    m00.v(ue6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new p31(fzVar.c, fzVar.H0), R.raw.info, 36);
                    break;
                }
            default:
                fzVar.T1.setValueAnimated((int) fzVar.c2.e());
                break;
        }
    }
}
