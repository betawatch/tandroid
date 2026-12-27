// default package

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bod extends FrameLayout {
    public pj6 a;
    public aod b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        aod aodVar = this.b;
        int i = this.e;
        oe6 oe6Var = (oe6) aodVar;
        oe6Var.getClass();
        mfe.h(i).d0 = null;
        byte b = 0;
        mfe.h(i).u(false);
        LaunchActivity launchActivity = oe6Var.a;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) w50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(an.G).withEndAction(new m46(oe6Var, (byte) 6)).start();
        p2d p2dVar = new p2d();
        p2dVar.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(p2dVar, new cj2(b));
    }

    public void setDelegate(aod aodVar) {
        this.b = aodVar;
    }
}
