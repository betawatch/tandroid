// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lo4 extends t99 {
    public final /* synthetic */ so4 c;

    public lo4(so4 so4Var) {
        this.c = so4Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 2) {
            return false;
        }
        int b = xa9Var.b();
        so4 so4Var = this.c;
        return b >= so4Var.m2 && xa9Var.b() <= so4Var.n2;
    }

    @Override // aa9
    public final int b() {
        return this.c.j2;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        so4 so4Var = this.c;
        if (i == so4Var.k2 || i == so4Var.o2 || i == so4Var.s2) {
            return 1;
        }
        return (i == so4Var.l2 || i == so4Var.p2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        so4 so4Var = this.c;
        ArrayList arrayList2 = so4Var.b2;
        e eVar = so4Var.r1;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                po4 po4Var = (po4) view;
                if (i == so4Var.p2) {
                    po4Var.b(nd6.M0(2131750590, null), false);
                    po4Var.a("", null);
                    return;
                } else {
                    so4Var.t2 = po4Var;
                    so4Var.e1();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    so4Var.i2 = (ro4) view;
                    so4Var.d1(false);
                    return;
                }
                return;
            }
            job jobVar = (job) view;
            jobVar.setForeground(brb.W0(so4Var.getContext(), R.drawable.greydivider, brb.b7));
            if (i == so4Var.s2 || i == so4Var.k2 || arrayList2 == null || arrayList2.isEmpty()) {
                jobVar.setFixedSize(12);
                jobVar.setText("");
                return;
            }
            jobVar.setFixedSize(0);
            if (so4Var.W1) {
                jobVar.setText(nd6.M0(2131750582, null));
                return;
            } else {
                jobVar.setText(nd6.M0(2131750583, null));
                return;
            }
        }
        ue5 ue5Var = (ue5) view;
        int i3 = so4Var.m2;
        if (i < i3 || i > so4Var.n2) {
            int i4 = so4Var.q2;
            if (i >= i4 && i <= so4Var.r2 && (arrayList = so4Var.e2) != null) {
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
                    chat3 = eVar.getMessagesController().N0(Long.valueOf(peer.chat_id));
                } else if (peer instanceof TLRPC.TL_peerChannel) {
                    j = -peer.channel_id;
                    chat3 = eVar.getMessagesController().N0(Long.valueOf(peer.channel_id));
                }
                str = null;
                chat = chat3;
                str2 = str;
                chat2 = chat;
                if (chat2 instanceof TLRPC.Chat) {
                }
                ue5Var.setTag(Long.valueOf(j));
                checkBoxBase = ue5Var.getCheckBox().getCheckBoxBase();
                if (so4Var.c2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                ue5Var.c(so4Var.d2.contains(Long.valueOf(j)), false);
                ue5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User Y1 = eVar.getMessagesController().Y1(Long.valueOf(peer.user_id));
            str = nec.r(Y1);
            if (Y1 == null || !Y1.bot) {
                str2 = nd6.M0(2131750672, null);
                chat2 = Y1;
            } else {
                str2 = nd6.M0(2131750704, null);
                chat2 = Y1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = de2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? nd6.H(',', "Subscribers", i5) : nd6.H(',', "Members", i5);
                } else {
                    M0 = de2.V(chat4) ? nd6.M0(2131752256, null) : nd6.M0(2131748360, null);
                }
                str2 = M0;
                str = str3;
            }
            ue5Var.setTag(Long.valueOf(j));
            checkBoxBase = ue5Var.getCheckBox().getCheckBoxBase();
            f = so4Var.c2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            ue5Var.c(so4Var.d2.contains(Long.valueOf(j)), false);
            ue5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        ue5Var.setTag(Long.valueOf(j));
        checkBoxBase = ue5Var.getCheckBox().getCheckBoxBase();
        if (so4Var.c2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        ue5Var.c(so4Var.d2.contains(Long.valueOf(j)), false);
        ue5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, po4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, ue5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, job] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        ro4 ro4Var;
        ro4 ro4Var2;
        so4 so4Var = this.c;
        if (i == 0) {
            ro4Var = new ro4(so4Var, so4Var.getContext(), (so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || so4Var.V1 != null, so4Var.a2, so4Var.Y1, so4Var.Z1);
            so4Var.i2 = ro4Var;
        } else {
            ro4Var = null;
            if (i == 1) {
                ?? jobVar = new job(so4Var.getContext());
                asb.h(brb.a7, null, jobVar);
                ro4Var2 = jobVar;
            } else if (i == 2) {
                ?? ue5Var = new ue5(so4Var.getContext(), 1, 0, false);
                asb.h(brb.d6, null, ue5Var);
                ro4Var2 = ue5Var;
            } else if (i == 3) {
                ?? po4Var = new po4(so4Var.getContext());
                asb.h(brb.d6, null, po4Var);
                ro4Var2 = po4Var;
            }
            ro4Var = ro4Var2;
        }
        return new e99(ro4Var);
    }
}
