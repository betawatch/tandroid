// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dnb extends FrameLayout {
    public TextView a;
    public cnb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        cnb cnbVar = this.b;
        int i = this.d;
        t26 t26Var = (t26) cnbVar;
        t26Var.getClass();
        pdc.h(i).a0 = null;
        byte b = 0;
        pdc.h(i).u(false);
        LaunchActivity launchActivity = t26Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) b00.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(gl.G).withEndAction(new ib5(t26Var, (byte) 22)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new gf2(b));
    }

    public void setDelegate(cnb cnbVar) {
        this.b = cnbVar;
    }
}
