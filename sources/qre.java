// default package

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qre extends FrameLayout {
    public x76 a;
    public pre b;
    public skd c;
    public ScrollView d;
    public int e;

    public final void a() {
        pre preVar = this.b;
        int i = this.e;
        o53 o53Var = (o53) preVar;
        o53Var.getClass();
        yhf.h(i).d0 = null;
        yhf.h(i).u(false);
        LaunchActivity launchActivity = (LaunchActivity) o53Var.b;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) b50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(pm.G).withEndAction(new rw5(o53Var, (byte) 4)).start();
        u6e u6eVar = new u6e();
        u6eVar.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(u6eVar, new gf1((byte) 2));
    }

    public void setDelegate(pre preVar) {
        this.b = preVar;
    }
}
