// default package

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tpb extends FrameLayout {
    public TextView a;
    public spb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        spb spbVar = this.b;
        int i = this.d;
        t46 t46Var = (t46) spbVar;
        t46Var.getClass();
        dgc.h(i).a0 = null;
        byte b = 0;
        dgc.h(i).u(false);
        LaunchActivity launchActivity = t46Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) m00.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(gl.G).withEndAction(new tb5(t46Var, (byte) 27)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new ag2(b));
    }

    public void setDelegate(spb spbVar) {
        this.b = spbVar;
    }
}
