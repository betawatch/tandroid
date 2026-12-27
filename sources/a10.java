// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    if (!nee.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == aee.h(i10Var.a).e()) {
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
                yp3 yp3Var = (yp3) obj;
                wp7 messagesController = yp3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    yp3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    yp3Var.getNotificationsController().T(j2, 3, 0L);
                }
                w51.A(yp3Var, !t2, null).j();
                yp3Var.finishPreviewFragment();
                break;
            case 2:
                w85 w85Var = (w85) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    w85Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                b96 b96Var = (b96) obj;
                b96Var.dismiss();
                n7d n7dVar = new n7d();
                n7dVar.hash = b96Var.l1;
                ConnectionsManager.getInstance(b96Var.a).sendRequestTyped(n7dVar, null, new a55((Object) b96Var, this.b, (Object) n7dVar, (byte) 1), 2);
                break;
            case 4:
                fm8 fm8Var = (fm8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                fm8Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((em9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
