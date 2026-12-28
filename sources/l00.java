// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l00(Object obj, long j, byte b) {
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
                t00 t00Var = (t00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!n6f.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == b6f.h(t00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = t00Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                t00Var.dismiss();
                break;
            case 1:
                zm3 zm3Var = (zm3) obj;
                gj7 messagesController = zm3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    zm3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    zm3Var.getNotificationsController().T(j2, 3, 0L);
                }
                u41.A(zm3Var, !t2, null).j();
                zm3Var.finishPreviewFragment();
                break;
            case 2:
                w45 w45Var = (w45) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    w45Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                g36 g36Var = (g36) obj;
                g36Var.dismiss();
                v0e v0eVar = new v0e();
                v0eVar.hash = g36Var.l1;
                ConnectionsManager.getInstance(g36Var.a).sendRequestTyped(v0eVar, null, new a15((Object) g36Var, this.b, (Object) v0eVar, (byte) 1), 2);
                break;
            case 4:
                bf8 bf8Var = (bf8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                bf8Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((zd9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
