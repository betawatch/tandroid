// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sub extends FrameLayout {
    public TextView a;
    public rub b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        rub rubVar = this.b;
        int i = this.d;
        g86 g86Var = (g86) rubVar;
        g86Var.getClass();
        dlc.h(i).a0 = null;
        byte b = 0;
        dlc.h(i).u(false);
        LaunchActivity launchActivity = g86Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) o40.h(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(bm.G).withEndAction(new f86(g86Var, b)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new eh2(b));
    }

    public void setDelegate(rub rubVar) {
        this.b = rubVar;
    }
}
