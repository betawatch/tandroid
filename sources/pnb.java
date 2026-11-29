// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pnb extends FrameLayout {
    public TextView a;
    public onb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        onb onbVar = this.b;
        int i = this.d;
        o36 o36Var = (o36) onbVar;
        o36Var.getClass();
        aec.h(i).a0 = null;
        byte b = 0;
        aec.h(i).u(false);
        LaunchActivity launchActivity = o36Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) b10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(hm.G).withEndAction(new na5(o36Var, (byte) 27)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new dg2(b));
    }

    public void setDelegate(onb onbVar) {
        this.b = onbVar;
    }
}
