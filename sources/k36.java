// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k36 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b36 h;

    public /* synthetic */ k36(LaunchActivity launchActivity, jxb jxbVar, TLObject tLObject, int i, String str, b36 b36Var) {
        this.b = launchActivity;
        this.c = jxbVar;
        this.d = tLObject;
        this.e = i;
        this.f = str;
        this.h = b36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j41 b0;
        int i;
        int i2;
        byte b = this.a;
        b36 b36Var = this.h;
        String str = this.f;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                boolean z = tLObject instanceof s8d;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    s8d s8dVar = (s8d) tLObject;
                    gg7.w1(this.e).n4(s8dVar, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s8dVar.id);
                    launchActivity.u0(new wu1(bundle));
                } else {
                    StringBuilder p = qp8.p("cant import contact token. token=", str, " err=");
                    p.append(jxbVar == null ? null : jxbVar.text);
                    qe4.d(p.toString());
                    loa.v(null, 2131747670, j41.b0((e) c50.g(1, launchActivity.h0)), null);
                }
                try {
                    b36Var.run();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                if (jxbVar != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(jxbVar.text)) {
                            b0 = j41.b0(T);
                            i = R.raw.fire_on;
                            i2 = 2131743293;
                        } else {
                            b0 = j41.b0(T);
                            i = R.raw.error;
                            i2 = 2131743294;
                        }
                        os2.v(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof xrd) {
                    xrd xrdVar = (xrd) tLObject;
                    LaunchActivity launchActivity2 = this.b;
                    gg7.w1(launchActivity2.S).o4(xrdVar.users, false);
                    gg7.w1(launchActivity2.S).h4(xrdVar.chats, false);
                    e T2 = LaunchActivity.T();
                    fwc fwcVar = xrdVar.gift;
                    if (fwcVar instanceof nxc) {
                        zxa zxaVar = new zxa(launchActivity2, this.e, 0L, null, null);
                        zxaVar.p2(str, (nxc) fwcVar, null);
                        if (T2 == null) {
                            zxaVar.show();
                        } else if (T2.getLastStoryViewer() == null || !T2.getLastStoryViewer().N0) {
                            T2.showDialog(zxaVar);
                        } else {
                            T2.getLastStoryViewer().t(zxaVar);
                        }
                    }
                }
                try {
                    b36Var.run();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
        }
    }

    public /* synthetic */ k36(LaunchActivity launchActivity, TLObject tLObject, int i, String str, jxb jxbVar, b36 b36Var) {
        this.b = launchActivity;
        this.d = tLObject;
        this.e = i;
        this.f = str;
        this.c = jxbVar;
        this.h = b36Var;
    }
}
