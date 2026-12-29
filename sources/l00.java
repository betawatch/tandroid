// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                    if (!faf.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == t9f.h(t00Var.a).e()) {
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
                an3 an3Var = (an3) obj;
                mk7 messagesController = an3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    an3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    an3Var.getNotificationsController().T(j2, 3, 0L);
                }
                v41.A(an3Var, !t2, null).j();
                an3Var.finishPreviewFragment();
                break;
            case 2:
                x45 x45Var = (x45) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    x45Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                h36 h36Var = (h36) obj;
                h36Var.dismiss();
                s3e s3eVar = new s3e();
                s3eVar.hash = h36Var.l1;
                ConnectionsManager.getInstance(h36Var.a).sendRequestTyped(s3eVar, null, new b15((Object) h36Var, this.b, (Object) s3eVar, (byte) 1), 2);
                break;
            case 4:
                tg8 tg8Var = (tg8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                tg8Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((rf9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
