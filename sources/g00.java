// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g00(Object obj, long j, byte b) {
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
                o00 o00Var = (o00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!hif.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == yhf.h(o00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = o00Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                o00Var.dismiss();
                break;
            case 1:
                dk3 dk3Var = (dk3) obj;
                rd7 messagesController = dk3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    dk3Var.getNotificationsController().Y(j2, 4, 0L);
                } else {
                    dk3Var.getNotificationsController().Y(j2, 3, 0L);
                }
                d41.A(dk3Var, !t2, null).j();
                dk3Var.finishPreviewFragment();
                break;
            case 2:
                h05 h05Var = (h05) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    h05Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                ux5 ux5Var = (ux5) obj;
                ux5Var.dismiss();
                zce zceVar = new zce();
                zceVar.hash = ux5Var.l1;
                ConnectionsManager.getInstance(ux5Var.a).sendRequestTyped(zceVar, null, new rw4((Object) ux5Var, this.b, (Object) zceVar, (byte) 1), 2);
                break;
            case 4:
                f98 f98Var = (f98) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                f98Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((q69) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
