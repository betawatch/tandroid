// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qq4 extends xe9 {
    public final /* synthetic */ xq4 c;

    public qq4(xq4 xq4Var) {
        this.c = xq4Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f != 2) {
            return false;
        }
        int b = zf9Var.b();
        xq4 xq4Var = this.c;
        return b >= xq4Var.i2 && zf9Var.b() <= xq4Var.j2;
    }

    @Override // df9
    public final int b() {
        return this.c.f2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        xq4 xq4Var = this.c;
        if (i == xq4Var.g2 || i == xq4Var.k2 || i == xq4Var.o2) {
            return 1;
        }
        return (i == xq4Var.h2 || i == xq4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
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
        xq4 xq4Var = this.c;
        ArrayList arrayList2 = xq4Var.X1;
        e eVar = xq4Var.n1;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                uq4 uq4Var = (uq4) view;
                if (i == xq4Var.l2) {
                    uq4Var.b(jh6.M0(2131750616, null), false);
                    uq4Var.a("", null);
                    return;
                } else {
                    xq4Var.p2 = uq4Var;
                    xq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    xq4Var.e2 = (wq4) view;
                    xq4Var.X0(false);
                    return;
                }
                return;
            }
            rtb rtbVar = (rtb) view;
            rtbVar.setForeground(jwb.X0(xq4Var.getContext(), R.drawable.greydivider, jwb.b7));
            if (i == xq4Var.o2 || i == xq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                rtbVar.setFixedSize(12);
                rtbVar.setText("");
                return;
            }
            rtbVar.setFixedSize(0);
            if (xq4Var.S1) {
                rtbVar.setText(jh6.M0(2131750608, null));
                return;
            } else {
                rtbVar.setText(jh6.M0(2131750609, null));
                return;
            }
        }
        mi5 mi5Var = (mi5) view;
        int i3 = xq4Var.i2;
        if (i < i3 || i > xq4Var.j2) {
            int i4 = xq4Var.m2;
            if (i >= i4 && i <= xq4Var.n2 && (arrayList = xq4Var.a2) != null) {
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
                mi5Var.setTag(Long.valueOf(j));
                checkBoxBase = mi5Var.getCheckBox().getCheckBoxBase();
                if (xq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                mi5Var.c(xq4Var.Z1.contains(Long.valueOf(j)), false);
                mi5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = rjc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = jh6.M0(2131750698, null);
                chat2 = X1;
            } else {
                str2 = jh6.M0(2131750730, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = ve2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? jh6.H(',', "Subscribers", i5) : jh6.H(',', "Members", i5);
                } else {
                    M0 = ve2.V(chat4) ? jh6.M0(2131752282, null) : jh6.M0(2131748365, null);
                }
                str2 = M0;
                str = str3;
            }
            mi5Var.setTag(Long.valueOf(j));
            checkBoxBase = mi5Var.getCheckBox().getCheckBoxBase();
            f = xq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            mi5Var.c(xq4Var.Z1.contains(Long.valueOf(j)), false);
            mi5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        mi5Var.setTag(Long.valueOf(j));
        checkBoxBase = mi5Var.getCheckBox().getCheckBoxBase();
        if (xq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        mi5Var.c(xq4Var.Z1.contains(Long.valueOf(j)), false);
        mi5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, uq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, mi5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, rtb] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        wq4 wq4Var;
        wq4 wq4Var2;
        xq4 xq4Var = this.c;
        if (i == 0) {
            wq4Var = new wq4(xq4Var, xq4Var.getContext(), (xq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || xq4Var.R1 != null, xq4Var.W1, xq4Var.U1, xq4Var.V1);
            xq4Var.e2 = wq4Var;
        } else {
            wq4Var = null;
            if (i == 1) {
                ?? rtbVar = new rtb(xq4Var.getContext());
                hxb.h(jwb.a7, null, rtbVar);
                wq4Var2 = rtbVar;
            } else if (i == 2) {
                ?? mi5Var = new mi5(xq4Var.getContext(), 1, 0, false);
                hxb.h(jwb.d6, null, mi5Var);
                wq4Var2 = mi5Var;
            } else if (i == 3) {
                ?? uq4Var = new uq4(xq4Var.getContext());
                hxb.h(jwb.d6, null, uq4Var);
                wq4Var2 = uq4Var;
            }
            wq4Var = wq4Var2;
        }
        return new ie9(wq4Var);
    }
}
