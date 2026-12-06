// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gsb extends FrameLayout {
    public TextView a;
    public fsb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        fsb fsbVar = this.b;
        int i = this.d;
        d66 d66Var = (d66) fsbVar;
        d66Var.getClass();
        uic.h(i).a0 = null;
        byte b = 0;
        uic.h(i).u(false);
        LaunchActivity launchActivity = d66Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) f10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(ul.G).withEndAction(new dd5(d66Var, (byte) 27)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new sg2(b));
    }

    public void setDelegate(fsb fsbVar) {
        this.b = fsbVar;
    }
}
