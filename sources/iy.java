// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty b;

    public /* synthetic */ iy(ty tyVar, byte b) {
        this.a = b;
        this.b = tyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ty tyVar = this.b;
        switch (b) {
            case 0:
                tyVar.dismiss();
                break;
            case 1:
                int value = tyVar.X1.getValue();
                int e = (int) tyVar.g2.e();
                if (value >= e) {
                    tyVar.c1(value);
                    break;
                } else {
                    gl.A3(tyVar.V1);
                    b00.v(sc6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new e31(tyVar.c, tyVar.J0), R.raw.info, 36);
                    break;
                }
            default:
                tyVar.X1.setValueAnimated((int) tyVar.g2.e());
                break;
        }
    }
}
