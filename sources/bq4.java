// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bq4 extends lc9 {
    public final /* synthetic */ iq4 c;

    public bq4(iq4 iq4Var) {
        this.c = iq4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 2) {
            return false;
        }
        int b = pd9Var.b();
        iq4 iq4Var = this.c;
        return b >= iq4Var.i2 && pd9Var.b() <= iq4Var.j2;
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
        iq4 iq4Var = this.c;
        if (i == iq4Var.g2 || i == iq4Var.k2 || i == iq4Var.o2) {
            return 1;
        }
        return (i == iq4Var.h2 || i == iq4Var.l2) ? 3 : 2;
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
        iq4 iq4Var = this.c;
        ArrayList arrayList2 = iq4Var.X1;
        e eVar = iq4Var.n1;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                fq4 fq4Var = (fq4) view;
                if (i == iq4Var.l2) {
                    fq4Var.b(pf6.M0(2131750614, null), false);
                    fq4Var.a("", null);
                    return;
                } else {
                    iq4Var.p2 = fq4Var;
                    iq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    iq4Var.e2 = (hq4) view;
                    iq4Var.X0(false);
                    return;
                }
                return;
            }
            grb grbVar = (grb) view;
            grbVar.setForeground(xtb.W0(iq4Var.getContext(), R.drawable.greydivider, xtb.b7));
            if (i == iq4Var.o2 || i == iq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
            grbVar.setFixedSize(0);
            if (iq4Var.S1) {
                grbVar.setText(pf6.M0(2131750606, null));
                return;
            } else {
                grbVar.setText(pf6.M0(2131750607, null));
                return;
            }
        }
        vg5 vg5Var = (vg5) view;
        int i3 = iq4Var.i2;
        if (i < i3 || i > iq4Var.j2) {
            int i4 = iq4Var.m2;
            if (i >= i4 && i <= iq4Var.n2 && (arrayList = iq4Var.a2) != null) {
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
                vg5Var.setTag(Long.valueOf(j));
                checkBoxBase = vg5Var.getCheckBox().getCheckBoxBase();
                if (iq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                vg5Var.c(iq4Var.Z1.contains(Long.valueOf(j)), false);
                vg5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = mhc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = pf6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = pf6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = ne2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? pf6.H(',', "Subscribers", i5) : pf6.H(',', "Members", i5);
                } else {
                    M0 = ne2.V(chat4) ? pf6.M0(2131752280, null) : pf6.M0(2131748381, null);
                }
                str2 = M0;
                str = str3;
            }
            vg5Var.setTag(Long.valueOf(j));
            checkBoxBase = vg5Var.getCheckBox().getCheckBoxBase();
            f = iq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            vg5Var.c(iq4Var.Z1.contains(Long.valueOf(j)), false);
            vg5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        vg5Var.setTag(Long.valueOf(j));
        checkBoxBase = vg5Var.getCheckBox().getCheckBoxBase();
        if (iq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        vg5Var.c(iq4Var.Z1.contains(Long.valueOf(j)), false);
        vg5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, fq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, vg5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, grb] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        hq4 hq4Var;
        hq4 hq4Var2;
        iq4 iq4Var = this.c;
        if (i == 0) {
            hq4Var = new hq4(iq4Var, iq4Var.getContext(), (iq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || iq4Var.R1 != null, iq4Var.W1, iq4Var.U1, iq4Var.V1);
            iq4Var.e2 = hq4Var;
        } else {
            hq4Var = null;
            if (i == 1) {
                ?? grbVar = new grb(iq4Var.getContext());
                vub.h(xtb.a7, null, grbVar);
                hq4Var2 = grbVar;
            } else if (i == 2) {
                ?? vg5Var = new vg5(iq4Var.getContext(), 1, 0, false);
                vub.h(xtb.d6, null, vg5Var);
                hq4Var2 = vg5Var;
            } else if (i == 3) {
                ?? fq4Var = new fq4(iq4Var.getContext());
                vub.h(xtb.d6, null, fq4Var);
                hq4Var2 = fq4Var;
            }
            hq4Var = hq4Var2;
        }
        return new wb9(hq4Var);
    }
}
