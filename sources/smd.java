// default package

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class smd extends FrameLayout {
    public nj6 a;
    public rmd b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        rmd rmdVar = this.b;
        int i = this.e;
        me6 me6Var = (me6) rmdVar;
        me6Var.getClass();
        aee.h(i).d0 = null;
        byte b = 0;
        aee.h(i).u(false);
        LaunchActivity launchActivity = me6Var.a;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) w50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(an.G).withEndAction(new k46(me6Var, (byte) 6)).start();
        h1d h1dVar = new h1d();
        h1dVar.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(h1dVar, new bj2(b));
    }

    public void setDelegate(rmd rmdVar) {
        this.b = rmdVar;
    }
}
