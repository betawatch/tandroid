// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aq4 extends kc9 {
    public final /* synthetic */ hq4 c;

    public aq4(hq4 hq4Var) {
        this.c = hq4Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        if (od9Var.f != 2) {
            return false;
        }
        int b = od9Var.b();
        hq4 hq4Var = this.c;
        return b >= hq4Var.i2 && od9Var.b() <= hq4Var.j2;
    }

    @Override // rc9
    public final int b() {
        return this.c.f2;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        hq4 hq4Var = this.c;
        if (i == hq4Var.g2 || i == hq4Var.k2 || i == hq4Var.o2) {
            return 1;
        }
        return (i == hq4Var.h2 || i == hq4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
        hq4 hq4Var = this.c;
        ArrayList arrayList2 = hq4Var.X1;
        e eVar = hq4Var.n1;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                eq4 eq4Var = (eq4) view;
                if (i == hq4Var.l2) {
                    eq4Var.b(of6.M0(2131750614, null), false);
                    eq4Var.a("", null);
                    return;
                } else {
                    hq4Var.p2 = eq4Var;
                    hq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    hq4Var.e2 = (gq4) view;
                    hq4Var.X0(false);
                    return;
                }
                return;
            }
            frb frbVar = (frb) view;
            frbVar.setForeground(wtb.W0(hq4Var.getContext(), R.drawable.greydivider, wtb.b7));
            if (i == hq4Var.o2 || i == hq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                frbVar.setFixedSize(12);
                frbVar.setText("");
                return;
            }
            frbVar.setFixedSize(0);
            if (hq4Var.S1) {
                frbVar.setText(of6.M0(2131750606, null));
                return;
            } else {
                frbVar.setText(of6.M0(2131750607, null));
                return;
            }
        }
        ug5 ug5Var = (ug5) view;
        int i3 = hq4Var.i2;
        if (i < i3 || i > hq4Var.j2) {
            int i4 = hq4Var.m2;
            if (i >= i4 && i <= hq4Var.n2 && (arrayList = hq4Var.a2) != null) {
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
                ug5Var.setTag(Long.valueOf(j));
                checkBoxBase = ug5Var.getCheckBox().getCheckBoxBase();
                if (hq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                ug5Var.c(hq4Var.Z1.contains(Long.valueOf(j)), false);
                ug5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = lhc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = of6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = of6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = ne2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? of6.H(',', "Subscribers", i5) : of6.H(',', "Members", i5);
                } else {
                    M0 = ne2.V(chat4) ? of6.M0(2131752280, null) : of6.M0(2131748381, null);
                }
                str2 = M0;
                str = str3;
            }
            ug5Var.setTag(Long.valueOf(j));
            checkBoxBase = ug5Var.getCheckBox().getCheckBoxBase();
            f = hq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            ug5Var.c(hq4Var.Z1.contains(Long.valueOf(j)), false);
            ug5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        ug5Var.setTag(Long.valueOf(j));
        checkBoxBase = ug5Var.getCheckBox().getCheckBoxBase();
        if (hq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        ug5Var.c(hq4Var.Z1.contains(Long.valueOf(j)), false);
        ug5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, eq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, ug5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, frb] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        gq4 gq4Var;
        gq4 gq4Var2;
        hq4 hq4Var = this.c;
        if (i == 0) {
            gq4Var = new gq4(hq4Var, hq4Var.getContext(), (hq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || hq4Var.R1 != null, hq4Var.W1, hq4Var.U1, hq4Var.V1);
            hq4Var.e2 = gq4Var;
        } else {
            gq4Var = null;
            if (i == 1) {
                ?? frbVar = new frb(hq4Var.getContext());
                uub.h(wtb.a7, null, frbVar);
                gq4Var2 = frbVar;
            } else if (i == 2) {
                ?? ug5Var = new ug5(hq4Var.getContext(), 1, 0, false);
                uub.h(wtb.d6, null, ug5Var);
                gq4Var2 = ug5Var;
            } else if (i == 3) {
                ?? eq4Var = new eq4(hq4Var.getContext());
                uub.h(wtb.d6, null, eq4Var);
                gq4Var2 = eq4Var;
            }
            gq4Var = gq4Var2;
        }
        return new vb9(gq4Var);
    }
}
