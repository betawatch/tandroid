// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fr4 extends cg9 {
    public final /* synthetic */ mr4 c;

    public fr4(mr4 mr4Var) {
        this.c = mr4Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f != 2) {
            return false;
        }
        int b = eh9Var.b();
        mr4 mr4Var = this.c;
        return b >= mr4Var.i2 && eh9Var.b() <= mr4Var.j2;
    }

    @Override // ig9
    public final int b() {
        return this.c.f2;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        mr4 mr4Var = this.c;
        if (i == mr4Var.g2 || i == mr4Var.k2 || i == mr4Var.o2) {
            return 1;
        }
        return (i == mr4Var.h2 || i == mr4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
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
        mr4 mr4Var = this.c;
        ArrayList arrayList2 = mr4Var.X1;
        e eVar = mr4Var.n1;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                jr4 jr4Var = (jr4) view;
                if (i == mr4Var.l2) {
                    jr4Var.b(hi6.M0(2131750616, null), false);
                    jr4Var.a("", null);
                    return;
                } else {
                    mr4Var.p2 = jr4Var;
                    mr4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    mr4Var.e2 = (lr4) view;
                    mr4Var.X0(false);
                    return;
                }
                return;
            }
            mvb mvbVar = (mvb) view;
            mvbVar.setForeground(cyb.W0(mr4Var.getContext(), R.drawable.greydivider, cyb.V6));
            if (i == mr4Var.o2 || i == mr4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                mvbVar.setFixedSize(12);
                mvbVar.setText("");
                return;
            }
            mvbVar.setFixedSize(0);
            if (mr4Var.S1) {
                mvbVar.setText(hi6.M0(2131750608, null));
                return;
            } else {
                mvbVar.setText(hi6.M0(2131750609, null));
                return;
            }
        }
        jj5 jj5Var = (jj5) view;
        int i3 = mr4Var.i2;
        if (i < i3 || i > mr4Var.j2) {
            int i4 = mr4Var.m2;
            if (i >= i4 && i <= mr4Var.n2 && (arrayList = mr4Var.a2) != null) {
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
                jj5Var.setTag(Long.valueOf(j));
                checkBoxBase = jj5Var.getCheckBox().getCheckBoxBase();
                if (mr4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                jj5Var.c(mr4Var.Z1.contains(Long.valueOf(j)), false);
                jj5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = rlc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = hi6.M0(2131750698, null);
                chat2 = X1;
            } else {
                str2 = hi6.M0(2131750730, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = bf2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? hi6.H(',', "Subscribers", i5) : hi6.H(',', "Members", i5);
                } else {
                    M0 = bf2.V(chat4) ? hi6.M0(2131752282, null) : hi6.M0(2131748356, null);
                }
                str2 = M0;
                str = str3;
            }
            jj5Var.setTag(Long.valueOf(j));
            checkBoxBase = jj5Var.getCheckBox().getCheckBoxBase();
            f = mr4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            jj5Var.c(mr4Var.Z1.contains(Long.valueOf(j)), false);
            jj5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        jj5Var.setTag(Long.valueOf(j));
        checkBoxBase = jj5Var.getCheckBox().getCheckBoxBase();
        if (mr4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        jj5Var.c(mr4Var.Z1.contains(Long.valueOf(j)), false);
        jj5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, jr4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, jj5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, mvb] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        lr4 lr4Var;
        lr4 lr4Var2;
        mr4 mr4Var = this.c;
        if (i == 0) {
            lr4Var = new lr4(mr4Var, mr4Var.getContext(), (mr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || mr4Var.R1 != null, mr4Var.W1, mr4Var.U1, mr4Var.V1);
            mr4Var.e2 = lr4Var;
        } else {
            lr4Var = null;
            if (i == 1) {
                ?? mvbVar = new mvb(mr4Var.getContext());
                ezb.h(cyb.U6, null, mvbVar);
                lr4Var2 = mvbVar;
            } else if (i == 2) {
                ?? jj5Var = new jj5(mr4Var.getContext(), 1, 0, false);
                ezb.h(cyb.X5, null, jj5Var);
                lr4Var2 = jj5Var;
            } else if (i == 3) {
                ?? jr4Var = new jr4(mr4Var.getContext());
                ezb.h(cyb.X5, null, jr4Var);
                lr4Var2 = jr4Var;
            }
            lr4Var = lr4Var2;
        }
        return new nf9(lr4Var);
    }
}
