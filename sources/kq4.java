// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kq4 extends sd9 {
    public final /* synthetic */ rq4 c;

    public kq4(rq4 rq4Var) {
        this.c = rq4Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f != 2) {
            return false;
        }
        int b = ue9Var.b();
        rq4 rq4Var = this.c;
        return b >= rq4Var.i2 && ue9Var.b() <= rq4Var.j2;
    }

    @Override // yd9
    public final int b() {
        return this.c.f2;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        rq4 rq4Var = this.c;
        if (i == rq4Var.g2 || i == rq4Var.k2 || i == rq4Var.o2) {
            return 1;
        }
        return (i == rq4Var.h2 || i == rq4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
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
        rq4 rq4Var = this.c;
        ArrayList arrayList2 = rq4Var.X1;
        e eVar = rq4Var.n1;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                oq4 oq4Var = (oq4) view;
                if (i == rq4Var.l2) {
                    oq4Var.b(ag6.M0(2131750614, null), false);
                    oq4Var.a("", null);
                    return;
                } else {
                    rq4Var.p2 = oq4Var;
                    rq4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    rq4Var.e2 = (qq4) view;
                    rq4Var.X0(false);
                    return;
                }
                return;
            }
            tsb tsbVar = (tsb) view;
            tsbVar.setForeground(lvb.W0(rq4Var.getContext(), R.drawable.greydivider, lvb.b7));
            if (i == rq4Var.o2 || i == rq4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                tsbVar.setFixedSize(12);
                tsbVar.setText("");
                return;
            }
            tsbVar.setFixedSize(0);
            if (rq4Var.S1) {
                tsbVar.setText(ag6.M0(2131750606, null));
                return;
            } else {
                tsbVar.setText(ag6.M0(2131750607, null));
                return;
            }
        }
        dh5 dh5Var = (dh5) view;
        int i3 = rq4Var.i2;
        if (i < i3 || i > rq4Var.j2) {
            int i4 = rq4Var.m2;
            if (i >= i4 && i <= rq4Var.n2 && (arrayList = rq4Var.a2) != null) {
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
                dh5Var.setTag(Long.valueOf(j));
                checkBoxBase = dh5Var.getCheckBox().getCheckBoxBase();
                if (rq4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                dh5Var.c(rq4Var.Z1.contains(Long.valueOf(j)), false);
                dh5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = bjc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = ag6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = ag6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = ne2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? ag6.H(',', "Subscribers", i5) : ag6.H(',', "Members", i5);
                } else {
                    M0 = ne2.V(chat4) ? ag6.M0(2131752280, null) : ag6.M0(2131748381, null);
                }
                str2 = M0;
                str = str3;
            }
            dh5Var.setTag(Long.valueOf(j));
            checkBoxBase = dh5Var.getCheckBox().getCheckBoxBase();
            f = rq4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            dh5Var.c(rq4Var.Z1.contains(Long.valueOf(j)), false);
            dh5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        dh5Var.setTag(Long.valueOf(j));
        checkBoxBase = dh5Var.getCheckBox().getCheckBoxBase();
        if (rq4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        dh5Var.c(rq4Var.Z1.contains(Long.valueOf(j)), false);
        dh5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, oq4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, dh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, tsb] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        qq4 qq4Var;
        qq4 qq4Var2;
        rq4 rq4Var = this.c;
        if (i == 0) {
            qq4Var = new qq4(rq4Var, rq4Var.getContext(), (rq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || rq4Var.R1 != null, rq4Var.W1, rq4Var.U1, rq4Var.V1);
            rq4Var.e2 = qq4Var;
        } else {
            qq4Var = null;
            if (i == 1) {
                ?? tsbVar = new tsb(rq4Var.getContext());
                jwb.h(lvb.a7, null, tsbVar);
                qq4Var2 = tsbVar;
            } else if (i == 2) {
                ?? dh5Var = new dh5(rq4Var.getContext(), 1, 0, false);
                jwb.h(lvb.d6, null, dh5Var);
                qq4Var2 = dh5Var;
            } else if (i == 3) {
                ?? oq4Var = new oq4(rq4Var.getContext());
                jwb.h(lvb.d6, null, oq4Var);
                qq4Var2 = oq4Var;
            }
            qq4Var = qq4Var2;
        }
        return new dd9(qq4Var);
    }
}
