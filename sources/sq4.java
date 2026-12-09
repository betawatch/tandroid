// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sq4 extends gf9 {
    public final /* synthetic */ zq4 c;

    public sq4(zq4 zq4Var) {
        this.c = zq4Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 2) {
            return false;
        }
        int b = ig9Var.b();
        zq4 zq4Var = this.c;
        return b >= zq4Var.i2 && ig9Var.b() <= zq4Var.j2;
    }

    @Override // mf9
    public final int b() {
        return this.c.f2;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        zq4 zq4Var = this.c;
        if (i == zq4Var.g2 || i == zq4Var.k2 || i == zq4Var.o2) {
            return 1;
        }
        return (i == zq4Var.h2 || i == zq4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        zq4 zq4Var = this.c;
        ArrayList arrayList2 = zq4Var.X1;
        e eVar = zq4Var.n1;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                wq4 wq4Var = (wq4) view;
                if (i == zq4Var.l2) {
                    wq4Var.b(kh6.M0(2131750615, null), false);
                    wq4Var.a("", null);
                    return;
                } else {
                    zq4Var.p2 = wq4Var;
                    zq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    zq4Var.e2 = (yq4) view;
                    zq4Var.X0(false);
                    return;
                }
                return;
            }
            wtb wtbVar = (wtb) view;
            wtbVar.setForeground(nwb.X0(zq4Var.getContext(), R.drawable.greydivider, nwb.b7));
            if (i == zq4Var.o2 || i == zq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                wtbVar.setFixedSize(12);
                wtbVar.setText("");
                return;
            }
            wtbVar.setFixedSize(0);
            if (zq4Var.S1) {
                wtbVar.setText(kh6.M0(2131750607, null));
                return;
            } else {
                wtbVar.setText(kh6.M0(2131750608, null));
                return;
            }
        }
        ni5 ni5Var = (ni5) view;
        int i3 = zq4Var.i2;
        if (i < i3 || i > zq4Var.j2) {
            int i4 = zq4Var.m2;
            if (i >= i4 && i <= zq4Var.n2 && (arrayList = zq4Var.a2) != null) {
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
                ni5Var.setTag(Long.valueOf(j));
                checkBoxBase = ni5Var.getCheckBox().getCheckBoxBase();
                if (zq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                ni5Var.c(zq4Var.Z1.contains(Long.valueOf(j)), false);
                ni5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = bkc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = kh6.M0(2131750697, null);
                chat2 = X1;
            } else {
                str2 = kh6.M0(2131750729, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = we2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? kh6.H(',', "Subscribers", i5) : kh6.H(',', "Members", i5);
                } else {
                    M0 = we2.V(chat4) ? kh6.M0(2131752281, null) : kh6.M0(2131748373, null);
                }
                str2 = M0;
                str = str3;
            }
            ni5Var.setTag(Long.valueOf(j));
            checkBoxBase = ni5Var.getCheckBox().getCheckBoxBase();
            f = zq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            ni5Var.c(zq4Var.Z1.contains(Long.valueOf(j)), false);
            ni5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        ni5Var.setTag(Long.valueOf(j));
        checkBoxBase = ni5Var.getCheckBox().getCheckBoxBase();
        if (zq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        ni5Var.c(zq4Var.Z1.contains(Long.valueOf(j)), false);
        ni5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, wq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, ni5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, wtb] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        yq4 yq4Var;
        yq4 yq4Var2;
        zq4 zq4Var = this.c;
        if (i == 0) {
            yq4Var = new yq4(zq4Var, zq4Var.getContext(), (zq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || zq4Var.R1 != null, zq4Var.W1, zq4Var.U1, zq4Var.V1);
            zq4Var.e2 = yq4Var;
        } else {
            yq4Var = null;
            if (i == 1) {
                ?? wtbVar = new wtb(zq4Var.getContext());
                lxb.h(nwb.a7, null, wtbVar);
                yq4Var2 = wtbVar;
            } else if (i == 2) {
                ?? ni5Var = new ni5(zq4Var.getContext(), 1, 0, false);
                lxb.h(nwb.d6, null, ni5Var);
                yq4Var2 = ni5Var;
            } else if (i == 3) {
                ?? wq4Var = new wq4(zq4Var.getContext());
                lxb.h(nwb.d6, null, wq4Var);
                yq4Var2 = wq4Var;
            }
            yq4Var = yq4Var2;
        }
        return new re9(yq4Var);
    }
}
