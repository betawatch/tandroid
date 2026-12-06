// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mq4 extends be9 {
    public final /* synthetic */ tq4 c;

    public mq4(tq4 tq4Var) {
        this.c = tq4Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f != 2) {
            return false;
        }
        int b = ef9Var.b();
        tq4 tq4Var = this.c;
        return b >= tq4Var.i2 && ef9Var.b() <= tq4Var.j2;
    }

    @Override // ie9
    public final int b() {
        return this.c.f2;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        tq4 tq4Var = this.c;
        if (i == tq4Var.g2 || i == tq4Var.k2 || i == tq4Var.o2) {
            return 1;
        }
        return (i == tq4Var.h2 || i == tq4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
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
        tq4 tq4Var = this.c;
        ArrayList arrayList2 = tq4Var.X1;
        e eVar = tq4Var.n1;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                qq4 qq4Var = (qq4) view;
                if (i == tq4Var.l2) {
                    qq4Var.b(fg6.M0(2131750615, null), false);
                    qq4Var.a("", null);
                    return;
                } else {
                    tq4Var.p2 = qq4Var;
                    tq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    tq4Var.e2 = (sq4) view;
                    tq4Var.X0(false);
                    return;
                }
                return;
            }
            atb atbVar = (atb) view;
            atbVar.setForeground(svb.X0(tq4Var.getContext(), R.drawable.greydivider, svb.b7));
            if (i == tq4Var.o2 || i == tq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                atbVar.setFixedSize(12);
                atbVar.setText("");
                return;
            }
            atbVar.setFixedSize(0);
            if (tq4Var.S1) {
                atbVar.setText(fg6.M0(2131750607, null));
                return;
            } else {
                atbVar.setText(fg6.M0(2131750608, null));
                return;
            }
        }
        jh5 jh5Var = (jh5) view;
        int i3 = tq4Var.i2;
        if (i < i3 || i > tq4Var.j2) {
            int i4 = tq4Var.m2;
            if (i >= i4 && i <= tq4Var.n2 && (arrayList = tq4Var.a2) != null) {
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
                jh5Var.setTag(Long.valueOf(j));
                checkBoxBase = jh5Var.getCheckBox().getCheckBoxBase();
                if (tq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                jh5Var.c(tq4Var.Z1.contains(Long.valueOf(j)), false);
                jh5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = ijc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = fg6.M0(2131750697, null);
                chat2 = X1;
            } else {
                str2 = fg6.M0(2131750729, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = se2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? fg6.H(',', "Subscribers", i5) : fg6.H(',', "Members", i5);
                } else {
                    M0 = se2.V(chat4) ? fg6.M0(2131752281, null) : fg6.M0(2131748382, null);
                }
                str2 = M0;
                str = str3;
            }
            jh5Var.setTag(Long.valueOf(j));
            checkBoxBase = jh5Var.getCheckBox().getCheckBoxBase();
            f = tq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            jh5Var.c(tq4Var.Z1.contains(Long.valueOf(j)), false);
            jh5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        jh5Var.setTag(Long.valueOf(j));
        checkBoxBase = jh5Var.getCheckBox().getCheckBoxBase();
        if (tq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        jh5Var.c(tq4Var.Z1.contains(Long.valueOf(j)), false);
        jh5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, qq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, jh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, atb] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        sq4 sq4Var;
        sq4 sq4Var2;
        tq4 tq4Var = this.c;
        if (i == 0) {
            sq4Var = new sq4(tq4Var, tq4Var.getContext(), (tq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || tq4Var.R1 != null, tq4Var.W1, tq4Var.U1, tq4Var.V1);
            tq4Var.e2 = sq4Var;
        } else {
            sq4Var = null;
            if (i == 1) {
                ?? atbVar = new atb(tq4Var.getContext());
                qwb.h(svb.a7, null, atbVar);
                sq4Var2 = atbVar;
            } else if (i == 2) {
                ?? jh5Var = new jh5(tq4Var.getContext(), 1, 0, false);
                qwb.h(svb.d6, null, jh5Var);
                sq4Var2 = jh5Var;
            } else if (i == 3) {
                ?? qq4Var = new qq4(tq4Var.getContext());
                qwb.h(svb.d6, null, qq4Var);
                sq4Var2 = qq4Var;
            }
            sq4Var = sq4Var2;
        }
        return new md9(sq4Var);
    }
}
