// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c10(Object obj, long j, byte b) {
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
                k10 k10Var = (k10) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!lvc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == yuc.h(k10Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = k10Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                k10Var.dismiss();
                break;
            case 1:
                eq3 eq3Var = (eq3) obj;
                cq7 messagesController = eq3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (t2) {
                    eq3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    eq3Var.getNotificationsController().T(j2, 3, 0L);
                }
                b61.A(eq3Var, !t2, null).j();
                eq3Var.finishPreviewFragment();
                break;
            case 2:
                b95 b95Var = (b95) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    b95Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                i96 i96Var = (i96) obj;
                i96Var.dismiss();
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                tLMethod_messages_importChatInvite.hash = i96Var.l1;
                ConnectionsManager.getInstance(i96Var.a).sendRequestTyped(tLMethod_messages_importChatInvite, null, new e55((Object) i96Var, this.b, (Object) tLMethod_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                jm8 jm8Var = (jm8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                jm8Var.n0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((jm9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
