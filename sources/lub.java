// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lub extends FrameLayout {
    public TextView a;
    public kub b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        kub kubVar = this.b;
        int i = this.d;
        e86 e86Var = (e86) kubVar;
        e86Var.getClass();
        wkc.h(i).a0 = null;
        byte b = 0;
        wkc.h(i).u(false);
        LaunchActivity launchActivity = e86Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) o40.h(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(bm.G).withEndAction(new d86(e86Var, b)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new eh2(b));
    }

    public void setDelegate(kub kubVar) {
        this.b = kubVar;
    }
}
