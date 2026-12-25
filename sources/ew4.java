// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ew4 extends tn9 {
    public final /* synthetic */ lw4 c;

    public ew4(lw4 lw4Var) {
        this.c = lw4Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f != 2) {
            return false;
        }
        int b = vo9Var.b();
        lw4 lw4Var = this.c;
        return b >= lw4Var.l2 && vo9Var.b() <= lw4Var.m2;
    }

    @Override // zn9
    public final int b() {
        return this.c.i2;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        lw4 lw4Var = this.c;
        if (i == lw4Var.j2 || i == lw4Var.n2 || i == lw4Var.r2) {
            return 1;
        }
        return (i == lw4Var.k2 || i == lw4Var.o2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
        lw4 lw4Var = this.c;
        ArrayList arrayList2 = lw4Var.a2;
        e eVar = lw4Var.q1;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                iw4 iw4Var = (iw4) view;
                if (i == lw4Var.o2) {
                    iw4Var.b(uo6.M0(2131750580, null), false);
                    iw4Var.a("", null);
                    return;
                } else {
                    lw4Var.s2 = iw4Var;
                    lw4Var.Z0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    lw4Var.h2 = (kw4) view;
                    lw4Var.Y0(false);
                    return;
                }
                return;
            }
            m4c m4cVar = (m4c) view;
            m4cVar.setForeground(d7c.Y0(lw4Var.getContext(), R.drawable.greydivider, d7c.V6));
            if (i == lw4Var.r2 || i == lw4Var.j2 || arrayList2 == null || arrayList2.isEmpty()) {
                m4cVar.setFixedSize(12);
                m4cVar.setText("");
                return;
            }
            m4cVar.setFixedSize(0);
            if (lw4Var.V1) {
                m4cVar.setText(uo6.M0(2131750572, null));
                return;
            } else {
                m4cVar.setText(uo6.M0(2131750573, null));
                return;
            }
        }
        ip5 ip5Var = (ip5) view;
        int i3 = lw4Var.l2;
        if (i < i3 || i > lw4Var.m2) {
            int i4 = lw4Var.p2;
            if (i >= i4 && i <= lw4Var.q2 && (arrayList = lw4Var.d2) != null) {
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
                ip5Var.setTag(Long.valueOf(j));
                checkBoxBase = ip5Var.getCheckBox().getCheckBoxBase();
                if (lw4Var.b2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                ip5Var.c(lw4Var.c2.contains(Long.valueOf(j)), false);
                ip5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(peer.user_id));
            str = lvc.r(b2);
            if (b2 == null || !b2.bot) {
                str2 = uo6.M0(2131750662, null);
                chat2 = b2;
            } else {
                str2 = uo6.M0(2131750694, null);
                chat2 = b2;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = fh2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? uo6.H(',', "Subscribers", i5) : uo6.H(',', "Members", i5);
                } else {
                    M0 = fh2.V(chat4) ? uo6.M0(2131752247, null) : uo6.M0(2131748277, null);
                }
                str2 = M0;
                str = str3;
            }
            ip5Var.setTag(Long.valueOf(j));
            checkBoxBase = ip5Var.getCheckBox().getCheckBoxBase();
            f = lw4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            ip5Var.c(lw4Var.c2.contains(Long.valueOf(j)), false);
            ip5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        ip5Var.setTag(Long.valueOf(j));
        checkBoxBase = ip5Var.getCheckBox().getCheckBoxBase();
        if (lw4Var.b2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        ip5Var.c(lw4Var.c2.contains(Long.valueOf(j)), false);
        ip5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, iw4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, ip5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, m4c] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        kw4 kw4Var;
        kw4 kw4Var2;
        lw4 lw4Var = this.c;
        if (i == 0) {
            kw4Var = new kw4(lw4Var, lw4Var.getContext(), (lw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || lw4Var.U1 != null, lw4Var.Z1, lw4Var.X1, lw4Var.Y1);
            lw4Var.h2 = kw4Var;
        } else {
            kw4Var = null;
            if (i == 1) {
                ?? m4cVar = new m4c(lw4Var.getContext());
                f8c.h(d7c.U6, null, m4cVar);
                kw4Var2 = m4cVar;
            } else if (i == 2) {
                ?? ip5Var = new ip5(lw4Var.getContext(), 1, 0, false);
                f8c.h(d7c.X5, null, ip5Var);
                kw4Var2 = ip5Var;
            } else if (i == 3) {
                ?? iw4Var = new iw4(lw4Var.getContext());
                f8c.h(d7c.X5, null, iw4Var);
                kw4Var2 = iw4Var;
            }
            kw4Var = kw4Var2;
        }
        return new en9(kw4Var);
    }
}
