// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g16 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ y06 h;

    public /* synthetic */ g16(LaunchActivity launchActivity, bvb bvbVar, TLObject tLObject, int i, String str, y06 y06Var) {
        this.b = launchActivity;
        this.c = bvbVar;
        this.d = tLObject;
        this.e = i;
        this.f = str;
        this.h = y06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d41 b0;
        int i;
        int i2;
        byte b = this.a;
        y06 y06Var = this.h;
        String str = this.f;
        TLObject tLObject = this.d;
        bvb bvbVar = this.c;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                boolean z = tLObject instanceof w8d;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    w8d w8dVar = (w8d) tLObject;
                    rd7.w1(this.e).n4(w8dVar, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", w8dVar.id);
                    launchActivity.u0(new ku1(bundle));
                } else {
                    StringBuilder p = qm8.p("cant import contact token. token=", str, " err=");
                    p.append(bvbVar == null ? null : bvbVar.text);
                    xc4.d(p.toString());
                    dja.u(null, 2131747670, d41.b0((e) b50.g(1, launchActivity.h0)), null);
                }
                try {
                    y06Var.run();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                if (bvbVar != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(bvbVar.text)) {
                            b0 = d41.b0(T);
                            i = R.raw.fire_on;
                            i2 = 2131743231;
                        } else {
                            b0 = d41.b0(T);
                            i = R.raw.error;
                            i2 = 2131743232;
                        }
                        sr2.u(null, i2, b0, i, 36);
                    }
                } else if (tLObject instanceof csd) {
                    csd csdVar = (csd) tLObject;
                    LaunchActivity launchActivity2 = this.b;
                    rd7.w1(launchActivity2.S).o4(csdVar.users, false);
                    rd7.w1(launchActivity2.S).h4(csdVar.chats, false);
                    e T2 = LaunchActivity.T();
                    cwc cwcVar = csdVar.gift;
                    if (cwcVar instanceof kxc) {
                        bta btaVar = new bta(launchActivity2, this.e, 0L, null, null);
                        btaVar.p2(str, (kxc) cwcVar, null);
                        if (T2 == null) {
                            btaVar.show();
                        } else if (T2.getLastStoryViewer() == null || !T2.getLastStoryViewer().N0) {
                            T2.showDialog(btaVar);
                        } else {
                            T2.getLastStoryViewer().t(btaVar);
                        }
                    }
                }
                try {
                    y06Var.run();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
        }
    }

    public /* synthetic */ g16(LaunchActivity launchActivity, TLObject tLObject, int i, String str, bvb bvbVar, y06 y06Var) {
        this.b = launchActivity;
        this.d = tLObject;
        this.e = i;
        this.f = str;
        this.c = bvbVar;
        this.h = y06Var;
    }
}
