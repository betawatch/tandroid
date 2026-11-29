// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lz(Object obj, long j, byte b) {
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
                tz tzVar = (tz) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!nec.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == aec.h(tzVar.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = tzVar.i2;
                if (runnable != null) {
                    runnable.run();
                }
                tzVar.dismiss();
                break;
            case 1:
                bl3 bl3Var = (bl3) obj;
                ye7 messagesController = bl3Var.getMessagesController();
                long j2 = this.b;
                boolean q2 = messagesController.q2(j2, 0L, null);
                if (q2) {
                    bl3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    bl3Var.getNotificationsController().T(j2, 3, 0L);
                }
                d41.A(bl3Var, !q2, null).j();
                bl3Var.finishPreviewFragment();
                break;
            case 2:
                rz4 rz4Var = (rz4) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    rz4Var.dismiss();
                    S2.presentFragment(ProfileActivity.S2(j));
                    break;
                }
                break;
            case 3:
                fy5 fy5Var = (fy5) obj;
                fy5Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = fy5Var.m1;
                ConnectionsManager.getInstance(fy5Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new ax4((Object) fy5Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                x88 x88Var = (x88) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                x88Var.z0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((f89) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
