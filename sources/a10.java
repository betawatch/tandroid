// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a10(Object obj, long j, byte b) {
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
                i10 i10Var = (i10) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!zfe.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == mfe.h(i10Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = i10Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                i10Var.dismiss();
                break;
            case 1:
                zp3 zp3Var = (zp3) obj;
                kq7 messagesController = zp3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    zp3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    zp3Var.getNotificationsController().T(j2, 3, 0L);
                }
                x51.A(zp3Var, !t2, null).j();
                zp3Var.finishPreviewFragment();
                break;
            case 2:
                x85 x85Var = (x85) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    x85Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                d96 d96Var = (d96) obj;
                d96Var.dismiss();
                x8d x8dVar = new x8d();
                x8dVar.hash = d96Var.l1;
                ConnectionsManager.getInstance(d96Var.a).sendRequestTyped(x8dVar, null, new b55((Object) d96Var, this.b, (Object) x8dVar, (byte) 1), 2);
                break;
            case 4:
                fn8 fn8Var = (fn8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                fn8Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((dn9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
