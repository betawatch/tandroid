// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qz(Object obj, long j, byte b) {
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
                yz yzVar = (yz) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!ijc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == uic.h(yzVar.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = yzVar.e2;
                if (runnable != null) {
                    runnable.run();
                }
                yzVar.dismiss();
                break;
            case 1:
                xl3 xl3Var = (xl3) obj;
                qh7 messagesController = xl3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (p2) {
                    xl3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    xl3Var.getNotificationsController().T(j2, 3, 0L);
                }
                h41.A(xl3Var, !p2, null).j();
                xl3Var.finishPreviewFragment();
                break;
            case 2:
                w15 w15Var = (w15) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    w15Var.dismiss();
                    S2.presentFragment(ProfileActivity.a3(j));
                    break;
                }
                break;
            case 3:
                v06 v06Var = (v06) obj;
                v06Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = v06Var.i1;
                ConnectionsManager.getInstance(v06Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new gz4((Object) v06Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                dd8 dd8Var = (dd8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                dd8Var.j0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((qc9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
