// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class go4 extends k99 {
    public final /* synthetic */ no4 c;

    public go4(no4 no4Var) {
        this.c = no4Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 2) {
            return false;
        }
        int b = na9Var.b();
        no4 no4Var = this.c;
        return b >= no4Var.m2 && na9Var.b() <= no4Var.n2;
    }

    @Override // r99
    public final int b() {
        return this.c.j2;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        no4 no4Var = this.c;
        if (i == no4Var.k2 || i == no4Var.o2 || i == no4Var.s2) {
            return 1;
        }
        return (i == no4Var.l2 || i == no4Var.p2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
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
        no4 no4Var = this.c;
        ArrayList arrayList2 = no4Var.b2;
        e eVar = no4Var.r1;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ko4 ko4Var = (ko4) view;
                if (i == no4Var.p2) {
                    ko4Var.b(sc6.M0(2131750614, null), false);
                    ko4Var.a("", null);
                    return;
                } else {
                    no4Var.t2 = ko4Var;
                    no4Var.e1();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    no4Var.i2 = (mo4) view;
                    no4Var.d1(false);
                    return;
                }
                return;
            }
            xnb xnbVar = (xnb) view;
            xnbVar.setForeground(pqb.W0(no4Var.getContext(), R.drawable.greydivider, pqb.b7));
            if (i == no4Var.s2 || i == no4Var.k2 || arrayList2 == null || arrayList2.isEmpty()) {
                xnbVar.setFixedSize(12);
                xnbVar.setText("");
                return;
            }
            xnbVar.setFixedSize(0);
            if (no4Var.W1) {
                xnbVar.setText(sc6.M0(2131750606, null));
                return;
            } else {
                xnbVar.setText(sc6.M0(2131750607, null));
                return;
            }
        }
        zd5 zd5Var = (zd5) view;
        int i3 = no4Var.m2;
        if (i < i3 || i > no4Var.n2) {
            int i4 = no4Var.q2;
            if (i >= i4 && i <= no4Var.r2 && (arrayList = no4Var.e2) != null) {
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
                zd5Var.setTag(Long.valueOf(j));
                checkBoxBase = zd5Var.getCheckBox().getCheckBoxBase();
                if (no4Var.c2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                zd5Var.c(no4Var.d2.contains(Long.valueOf(j)), false);
                zd5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = cec.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = sc6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = sc6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = fd2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? sc6.H(',', "Subscribers", i5) : sc6.H(',', "Members", i5);
                } else {
                    M0 = fd2.V(chat4) ? sc6.M0(2131752280, null) : sc6.M0(2131748384, null);
                }
                str2 = M0;
                str = str3;
            }
            zd5Var.setTag(Long.valueOf(j));
            checkBoxBase = zd5Var.getCheckBox().getCheckBoxBase();
            f = no4Var.c2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            zd5Var.c(no4Var.d2.contains(Long.valueOf(j)), false);
            zd5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        zd5Var.setTag(Long.valueOf(j));
        checkBoxBase = zd5Var.getCheckBox().getCheckBoxBase();
        if (no4Var.c2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        zd5Var.c(no4Var.d2.contains(Long.valueOf(j)), false);
        zd5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, ko4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, zd5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, xnb] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        mo4 mo4Var;
        mo4 mo4Var2;
        no4 no4Var = this.c;
        if (i == 0) {
            mo4Var = new mo4(no4Var, no4Var.getContext(), (no4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || no4Var.V1 != null, no4Var.a2, no4Var.Y1, no4Var.Z1);
            no4Var.i2 = mo4Var;
        } else {
            mo4Var = null;
            if (i == 1) {
                ?? xnbVar = new xnb(no4Var.getContext());
                nrb.h(pqb.a7, null, xnbVar);
                mo4Var2 = xnbVar;
            } else if (i == 2) {
                ?? zd5Var = new zd5(no4Var.getContext(), 1, 0, false);
                nrb.h(pqb.d6, null, zd5Var);
                mo4Var2 = zd5Var;
            } else if (i == 3) {
                ?? ko4Var = new ko4(no4Var.getContext());
                nrb.h(pqb.d6, null, ko4Var);
                mo4Var2 = ko4Var;
            }
            mo4Var = mo4Var2;
        }
        return new v89(mo4Var);
    }
}
