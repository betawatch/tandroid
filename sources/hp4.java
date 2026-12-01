// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hp4 extends tb9 {
    public final /* synthetic */ op4 c;

    public hp4(op4 op4Var) {
        this.c = op4Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f != 2) {
            return false;
        }
        int b = zc9Var.b();
        op4 op4Var = this.c;
        return b >= op4Var.i2 && zc9Var.b() <= op4Var.j2;
    }

    @Override // cc9
    public final int b() {
        return this.c.f2;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        op4 op4Var = this.c;
        if (i == op4Var.g2 || i == op4Var.k2 || i == op4Var.o2) {
            return 1;
        }
        return (i == op4Var.h2 || i == op4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        ArrayList arrayList;
        TLRPC.Peer peer;
        long j;
        TLRPC.Chat chat;
        String str;
        String str2;
        TLRPC.Chat chat2;
        CheckBoxBase checkBoxBase;
        float f;
        String M0;
        TLRPC.Chat chat3;
        op4 op4Var = this.c;
        ArrayList arrayList2 = op4Var.X1;
        e eVar = op4Var.n1;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                lp4 lp4Var = (lp4) view;
                if (i == op4Var.l2) {
                    lp4Var.b(ue6.M0(2131750614, null), false);
                    lp4Var.a("", null);
                    return;
                } else {
                    op4Var.p2 = lp4Var;
                    op4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    op4Var.e2 = (np4) view;
                    op4Var.X0(false);
                    return;
                }
                return;
            }
            nqb nqbVar = (nqb) view;
            nqbVar.setForeground(etb.W0(op4Var.getContext(), R.drawable.greydivider, etb.b7));
            if (i == op4Var.o2 || i == op4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                nqbVar.setFixedSize(12);
                nqbVar.setText("");
                return;
            }
            nqbVar.setFixedSize(0);
            if (op4Var.S1) {
                nqbVar.setText(ue6.M0(2131750606, null));
                return;
            } else {
                nqbVar.setText(ue6.M0(2131750607, null));
                return;
            }
        }
        ag5 ag5Var = (ag5) view;
        int i3 = op4Var.i2;
        if (i < i3 || i > op4Var.j2) {
            int i4 = op4Var.m2;
            if (i >= i4 && i <= op4Var.n2 && (arrayList = op4Var.a2) != null) {
                peer = (TLRPC.Peer) arrayList.get(i - i4);
            }
            peer = null;
        } else {
            if (arrayList2 != null) {
                peer = (TLRPC.Peer) arrayList2.get(i - i3);
            }
            peer = null;
        }
        if (peer != null) {
            if (!(peer instanceof TLRPC.TL_peerUser)) {
                if (peer instanceof TLRPC.TL_peerChat) {
                    j = -peer.chat_id;
                    chat3 = eVar.getMessagesController().M0(Long.valueOf(peer.chat_id));
                } else if (peer instanceof TLRPC.TL_peerChannel) {
                    j = -peer.channel_id;
                    chat3 = eVar.getMessagesController().M0(Long.valueOf(peer.channel_id));
                }
                str = null;
                chat = chat3;
                str2 = str;
                chat2 = chat;
                if (chat2 instanceof TLRPC.Chat) {
                }
                ag5Var.setTag(Long.valueOf(j));
                checkBoxBase = ag5Var.getCheckBox().getCheckBoxBase();
                if (op4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                ag5Var.c(op4Var.Z1.contains(Long.valueOf(j)), false);
                ag5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = rgc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = ue6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = ue6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = ae2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? ue6.H(',', "Subscribers", i5) : ue6.H(',', "Members", i5);
                } else {
                    M0 = ae2.V(chat4) ? ue6.M0(2131752280, null) : ue6.M0(2131748384, null);
                }
                str2 = M0;
                str = str3;
            }
            ag5Var.setTag(Long.valueOf(j));
            checkBoxBase = ag5Var.getCheckBox().getCheckBoxBase();
            f = op4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            ag5Var.c(op4Var.Z1.contains(Long.valueOf(j)), false);
            ag5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        ag5Var.setTag(Long.valueOf(j));
        checkBoxBase = ag5Var.getCheckBox().getCheckBoxBase();
        if (op4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        ag5Var.c(op4Var.Z1.contains(Long.valueOf(j)), false);
        ag5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, lp4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [ag5, android.view.View] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, nqb] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        np4 np4Var;
        np4 np4Var2;
        op4 op4Var = this.c;
        if (i == 0) {
            np4Var = new np4(op4Var, op4Var.getContext(), (op4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || op4Var.R1 != null, op4Var.W1, op4Var.U1, op4Var.V1);
            op4Var.e2 = np4Var;
        } else {
            np4Var = null;
            if (i == 1) {
                ?? nqbVar = new nqb(op4Var.getContext());
                cub.h(etb.a7, null, nqbVar);
                np4Var2 = nqbVar;
            } else if (i == 2) {
                ?? ag5Var = new ag5(op4Var.getContext(), 1, 0, false);
                cub.h(etb.d6, null, ag5Var);
                np4Var2 = ag5Var;
            } else if (i == 3) {
                ?? lp4Var = new lp4(op4Var.getContext());
                cub.h(etb.d6, null, lp4Var);
                np4Var2 = lp4Var;
            }
            np4Var = np4Var2;
        }
        return new eb9(np4Var);
    }
}
