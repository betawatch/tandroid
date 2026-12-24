// default package

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_acceptTermsOfService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cxb extends FrameLayout {
    public ud6 a;
    public bxb b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        bxb bxbVar = this.b;
        int i = this.e;
        w86 w86Var = (w86) bxbVar;
        w86Var.getClass();
        znc.h(i).a0 = null;
        byte b = 0;
        znc.h(i).u(false);
        LaunchActivity launchActivity = w86Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) o40.h(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(bm.G).withEndAction(new v86(w86Var, b)).start();
        TLMethod_help_acceptTermsOfService tLMethod_help_acceptTermsOfService = new TLMethod_help_acceptTermsOfService();
        tLMethod_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_help_acceptTermsOfService, new eh2(b));
    }

    public void setDelegate(bxb bxbVar) {
        this.b = bxbVar;
    }
}
