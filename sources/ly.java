// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ly(Object obj, long j, byte b) {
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
                ty tyVar = (ty) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!cec.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == pdc.h(tyVar.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = tyVar.i2;
                if (runnable != null) {
                    runnable.run();
                }
                tyVar.dismiss();
                break;
            case 1:
                dk3 dk3Var = (dk3) obj;
                ce7 messagesController = dk3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (p2) {
                    dk3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    dk3Var.getNotificationsController().T(j2, 3, 0L);
                }
                e31.A(dk3Var, !p2, null).j();
                dk3Var.finishPreviewFragment();
                break;
            case 2:
                vy4 vy4Var = (vy4) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    vy4Var.dismiss();
                    S2.presentFragment(ProfileActivity.P2(j));
                    break;
                }
                break;
            case 3:
                kx5 kx5Var = (kx5) obj;
                kx5Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = kx5Var.m1;
                ConnectionsManager.getInstance(kx5Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new fw4((Object) kx5Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                m88 m88Var = (m88) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                m88Var.t0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((y79) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
