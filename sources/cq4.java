// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cq4 extends lc9 {
    public final /* synthetic */ jq4 c;

    public cq4(jq4 jq4Var) {
        this.c = jq4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 2) {
            return false;
        }
        int b = pd9Var.b();
        jq4 jq4Var = this.c;
        return b >= jq4Var.i2 && pd9Var.b() <= jq4Var.j2;
    }

    @Override // sc9
    public final int b() {
        return this.c.f2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        jq4 jq4Var = this.c;
        if (i == jq4Var.g2 || i == jq4Var.k2 || i == jq4Var.o2) {
            return 1;
        }
        return (i == jq4Var.h2 || i == jq4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        jq4 jq4Var = this.c;
        ArrayList arrayList2 = jq4Var.X1;
        e eVar = jq4Var.n1;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                gq4 gq4Var = (gq4) view;
                if (i == jq4Var.l2) {
                    gq4Var.b(qf6.M0(2131750614, null), false);
                    gq4Var.a("", null);
                    return;
                } else {
                    jq4Var.p2 = gq4Var;
                    jq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    jq4Var.e2 = (iq4) view;
                    jq4Var.X0(false);
                    return;
                }
                return;
            }
            grb grbVar = (grb) view;
            grbVar.setForeground(wtb.W0(jq4Var.getContext(), R.drawable.greydivider, wtb.b7));
            if (i == jq4Var.o2 || i == jq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
            grbVar.setFixedSize(0);
            if (jq4Var.S1) {
                grbVar.setText(qf6.M0(2131750606, null));
                return;
            } else {
                grbVar.setText(qf6.M0(2131750607, null));
                return;
            }
        }
        wg5 wg5Var = (wg5) view;
        int i3 = jq4Var.i2;
        if (i < i3 || i > jq4Var.j2) {
            int i4 = jq4Var.m2;
            if (i >= i4 && i <= jq4Var.n2 && (arrayList = jq4Var.a2) != null) {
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
                wg5Var.setTag(Long.valueOf(j));
                checkBoxBase = wg5Var.getCheckBox().getCheckBoxBase();
                if (jq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                wg5Var.c(jq4Var.Z1.contains(Long.valueOf(j)), false);
                wg5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = mhc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = qf6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = qf6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = oe2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? qf6.H(',', "Subscribers", i5) : qf6.H(',', "Members", i5);
                } else {
                    M0 = oe2.V(chat4) ? qf6.M0(2131752280, null) : qf6.M0(2131748381, null);
                }
                str2 = M0;
                str = str3;
            }
            wg5Var.setTag(Long.valueOf(j));
            checkBoxBase = wg5Var.getCheckBox().getCheckBoxBase();
            f = jq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            wg5Var.c(jq4Var.Z1.contains(Long.valueOf(j)), false);
            wg5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        wg5Var.setTag(Long.valueOf(j));
        checkBoxBase = wg5Var.getCheckBox().getCheckBoxBase();
        if (jq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        wg5Var.c(jq4Var.Z1.contains(Long.valueOf(j)), false);
        wg5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, gq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, wg5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, grb] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        iq4 iq4Var;
        iq4 iq4Var2;
        jq4 jq4Var = this.c;
        if (i == 0) {
            iq4Var = new iq4(jq4Var, jq4Var.getContext(), (jq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || jq4Var.R1 != null, jq4Var.W1, jq4Var.U1, jq4Var.V1);
            jq4Var.e2 = iq4Var;
        } else {
            iq4Var = null;
            if (i == 1) {
                ?? grbVar = new grb(jq4Var.getContext());
                uub.h(wtb.a7, null, grbVar);
                iq4Var2 = grbVar;
            } else if (i == 2) {
                ?? wg5Var = new wg5(jq4Var.getContext(), 1, 0, false);
                uub.h(wtb.d6, null, wg5Var);
                iq4Var2 = wg5Var;
            } else if (i == 3) {
                ?? gq4Var = new gq4(jq4Var.getContext());
                uub.h(wtb.d6, null, gq4Var);
                iq4Var2 = gq4Var;
            }
            iq4Var = iq4Var2;
        }
        return new wb9(iq4Var);
    }
}
