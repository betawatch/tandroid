// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                    if (!bjc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == nic.h(tzVar.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = tzVar.e2;
                if (runnable != null) {
                    runnable.run();
                }
                tzVar.dismiss();
                break;
            case 1:
                rl3 rl3Var = (rl3) obj;
                kh7 messagesController = rl3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (p2) {
                    rl3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    rl3Var.getNotificationsController().T(j2, 3, 0L);
                }
                c41.A(rl3Var, !p2, null).j();
                rl3Var.finishPreviewFragment();
                break;
            case 2:
                q15 q15Var = (q15) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    q15Var.dismiss();
                    S2.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 3:
                q06 q06Var = (q06) obj;
                q06Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = q06Var.i1;
                ConnectionsManager.getInstance(q06Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new az4((Object) q06Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                wc8 wc8Var = (wc8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                wc8Var.D0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((hc9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
