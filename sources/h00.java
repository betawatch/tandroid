// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                p00 p00Var = (p00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!iif.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == zhf.h(p00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = p00Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                p00Var.dismiss();
                break;
            case 1:
                jl3 jl3Var = (jl3) obj;
                gg7 messagesController = jl3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    jl3Var.getNotificationsController().W(j2, 4, 0L);
                } else {
                    jl3Var.getNotificationsController().W(j2, 3, 0L);
                }
                j41.A(jl3Var, !t2, null).j();
                jl3Var.finishPreviewFragment();
                break;
            case 2:
                d25 d25Var = (d25) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    d25Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                wz5 wz5Var = (wz5) obj;
                wz5Var.dismiss();
                tce tceVar = new tce();
                tceVar.hash = wz5Var.l1;
                ConnectionsManager.getInstance(wz5Var.a).sendRequestTyped(tceVar, null, new ly4((Object) wz5Var, this.b, (Object) tceVar, (byte) 1), 2);
                break;
            case 4:
                xb8 xb8Var = (xb8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                xb8Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((ga9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
