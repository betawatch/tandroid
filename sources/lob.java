// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lob extends FrameLayout {
    public TextView a;
    public kob b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        kob kobVar = this.b;
        int i = this.d;
        w36 w36Var = (w36) kobVar;
        w36Var.getClass();
        wec.h(i).a0 = null;
        byte b = 0;
        wec.h(i).u(false);
        LaunchActivity launchActivity = w36Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) b00.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(hl.G).withEndAction(new ub5(w36Var, (byte) 24)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new hf2(b));
    }

    public void setDelegate(kob kobVar) {
        this.b = kobVar;
    }
}
