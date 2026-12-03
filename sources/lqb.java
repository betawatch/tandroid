// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lqb extends FrameLayout {
    public TextView a;
    public kqb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        kqb kqbVar = this.b;
        int i = this.d;
        n56 n56Var = (n56) kqbVar;
        n56Var.getClass();
        xgc.h(i).a0 = null;
        byte b = 0;
        xgc.h(i).u(false);
        LaunchActivity launchActivity = n56Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) z00.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(ol.G).withEndAction(new qc5(n56Var, (byte) 26)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new ng2(b));
    }

    public void setDelegate(kqb kqbVar) {
        this.b = kqbVar;
    }
}
