// default package

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lre extends FrameLayout {
    public aa6 a;
    public kre b;
    public okd c;
    public ScrollView d;
    public int e;

    public final void a() {
        kre kreVar = this.b;
        int i = this.e;
        lh3 lh3Var = (lh3) kreVar;
        lh3Var.getClass();
        zhf.h(i).d0 = null;
        zhf.h(i).u(false);
        LaunchActivity launchActivity = (LaunchActivity) lh3Var.b;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) c50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(pm.G).withEndAction(new zv5(lh3Var, (byte) 5)).start();
        p6e p6eVar = new p6e();
        p6eVar.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(p6eVar, new mf1((byte) 2));
    }

    public void setDelegate(kre kreVar) {
        this.b = kreVar;
    }
}
