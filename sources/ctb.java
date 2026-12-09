// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ctb extends FrameLayout {
    public TextView a;
    public btb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        btb btbVar = this.b;
        int i = this.d;
        l76 l76Var = (l76) btbVar;
        l76Var.getClass();
        njc.h(i).a0 = null;
        byte b = 0;
        njc.h(i).u(false);
        LaunchActivity launchActivity = l76Var.a;
        ArrayList arrayList = launchActivity.e0;
        byte b2 = 1;
        if (!arrayList.isEmpty()) {
            ((e) k10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(bm.G).withEndAction(new l66(l76Var, b2)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new wg2(b));
    }

    public void setDelegate(btb btbVar) {
        this.b = btbVar;
    }
}
