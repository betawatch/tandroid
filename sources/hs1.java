// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hs1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ bw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(bw1 bw1Var, Context context, bw1 bw1Var2, stb stbVar, byte b) {
        super(context, bw1Var2, null, true, stbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bw1Var;
                super(context, bw1Var2, null, false, stbVar);
                break;
            default:
                this.Y0 = bw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        bw1 bw1Var = this.Y0;
        switch (b) {
            case 0:
                bw1Var.b1.j(bw1Var.p2, i == 0, true);
                break;
            default:
                bw1Var.b1.j(bw1Var.n2, i == 0, true);
                break;
        }
    }
}
