// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aw4 extends no9 {
    public final /* synthetic */ hw4 c;

    public aw4(hw4 hw4Var) {
        this.c = hw4Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f != 2) {
            return false;
        }
        int b = pp9Var.b();
        hw4 hw4Var = this.c;
        return b >= hw4Var.l2 && pp9Var.b() <= hw4Var.m2;
    }

    @Override // to9
    public final int b() {
        return this.c.i2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        hw4 hw4Var = this.c;
        if (i == hw4Var.j2 || i == hw4Var.n2 || i == hw4Var.r2) {
            return 1;
        }
        return (i == hw4Var.k2 || i == hw4Var.o2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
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
        hw4 hw4Var = this.c;
        ArrayList arrayList2 = hw4Var.a2;
        e eVar = hw4Var.q1;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ew4 ew4Var = (ew4) view;
                if (i == hw4Var.o2) {
                    ew4Var.b(qo6.M0(2131750580, null), false);
                    ew4Var.a("", null);
                    return;
                } else {
                    hw4Var.s2 = ew4Var;
                    hw4Var.Z0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    hw4Var.h2 = (gw4) view;
                    hw4Var.Y0(false);
                    return;
                }
                return;
            }
            xod xodVar = (xod) view;
            xodVar.setForeground(ord.Y0(hw4Var.getContext(), R.drawable.greydivider, ord.V6));
            if (i == hw4Var.r2 || i == hw4Var.j2 || arrayList2 == null || arrayList2.isEmpty()) {
                xodVar.setFixedSize(12);
                xodVar.setText("");
                return;
            }
            xodVar.setFixedSize(0);
            if (hw4Var.V1) {
                xodVar.setText(qo6.M0(2131750572, null));
                return;
            } else {
                xodVar.setText(qo6.M0(2131750573, null));
                return;
            }
        }
        dp5 dp5Var = (dp5) view;
        int i3 = hw4Var.l2;
        if (i < i3 || i > hw4Var.m2) {
            int i4 = hw4Var.p2;
            if (i >= i4 && i <= hw4Var.q2 && (arrayList = hw4Var.d2) != null) {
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
                    chat3 = eVar.getMessagesController().O0(Long.valueOf(peer.chat_id));
                } else if (peer instanceof TLRPC.TL_peerChannel) {
                    j = -peer.channel_id;
                    chat3 = eVar.getMessagesController().O0(Long.valueOf(peer.channel_id));
                }
                str = null;
                chat = chat3;
                str2 = str;
                chat2 = chat;
                if (chat2 instanceof TLRPC.Chat) {
                }
                dp5Var.setTag(Long.valueOf(j));
                checkBoxBase = dp5Var.getCheckBox().getCheckBoxBase();
                if (hw4Var.b2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                dp5Var.c(hw4Var.c2.contains(Long.valueOf(j)), false);
                dp5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(peer.user_id));
            str = zfe.r(b2);
            if (b2 == null || !b2.bot) {
                str2 = qo6.M0(2131750662, null);
                chat2 = b2;
            } else {
                str2 = qo6.M0(2131750694, null);
                chat2 = b2;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = yg2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? qo6.H(',', "Subscribers", i5) : qo6.H(',', "Members", i5);
                } else {
                    M0 = yg2.V(chat4) ? qo6.M0(2131752247, null) : qo6.M0(2131748277, null);
                }
                str2 = M0;
                str = str3;
            }
            dp5Var.setTag(Long.valueOf(j));
            checkBoxBase = dp5Var.getCheckBox().getCheckBoxBase();
            f = hw4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            dp5Var.c(hw4Var.c2.contains(Long.valueOf(j)), false);
            dp5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        dp5Var.setTag(Long.valueOf(j));
        checkBoxBase = dp5Var.getCheckBox().getCheckBoxBase();
        if (hw4Var.b2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        dp5Var.c(hw4Var.c2.contains(Long.valueOf(j)), false);
        dp5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, ew4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, dp5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, xod] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        gw4 gw4Var;
        gw4 gw4Var2;
        hw4 hw4Var = this.c;
        if (i == 0) {
            gw4Var = new gw4(hw4Var, hw4Var.getContext(), (hw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || hw4Var.U1 != null, hw4Var.Z1, hw4Var.X1, hw4Var.Y1);
            hw4Var.h2 = gw4Var;
        } else {
            gw4Var = null;
            if (i == 1) {
                ?? xodVar = new xod(hw4Var.getContext());
                qsd.h(ord.U6, null, xodVar);
                gw4Var2 = xodVar;
            } else if (i == 2) {
                ?? dp5Var = new dp5(hw4Var.getContext(), 1, 0, false);
                qsd.h(ord.X5, null, dp5Var);
                gw4Var2 = dp5Var;
            } else if (i == 3) {
                ?? ew4Var = new ew4(hw4Var.getContext());
                qsd.h(ord.X5, null, ew4Var);
                gw4Var2 = ew4Var;
            }
            gw4Var = gw4Var2;
        }
        return new yn9(gw4Var);
    }
}
