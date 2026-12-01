// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ip4 extends sb9 {
    public final /* synthetic */ pp4 c;

    public ip4(pp4 pp4Var) {
        this.c = pp4Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f != 2) {
            return false;
        }
        int b = yc9Var.b();
        pp4 pp4Var = this.c;
        return b >= pp4Var.i2 && yc9Var.b() <= pp4Var.j2;
    }

    @Override // bc9
    public final int b() {
        return this.c.f2;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        pp4 pp4Var = this.c;
        if (i == pp4Var.g2 || i == pp4Var.k2 || i == pp4Var.o2) {
            return 1;
        }
        return (i == pp4Var.h2 || i == pp4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
        pp4 pp4Var = this.c;
        ArrayList arrayList2 = pp4Var.X1;
        e eVar = pp4Var.n1;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                mp4 mp4Var = (mp4) view;
                if (i == pp4Var.l2) {
                    mp4Var.b(ve6.M0(2131750614, null), false);
                    mp4Var.a("", null);
                    return;
                } else {
                    pp4Var.p2 = mp4Var;
                    pp4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    pp4Var.e2 = (op4) view;
                    pp4Var.X0(false);
                    return;
                }
                return;
            }
            lqb lqbVar = (lqb) view;
            lqbVar.setForeground(ctb.W0(pp4Var.getContext(), R.drawable.greydivider, ctb.b7));
            if (i == pp4Var.o2 || i == pp4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                lqbVar.setFixedSize(12);
                lqbVar.setText("");
                return;
            }
            lqbVar.setFixedSize(0);
            if (pp4Var.S1) {
                lqbVar.setText(ve6.M0(2131750606, null));
                return;
            } else {
                lqbVar.setText(ve6.M0(2131750607, null));
                return;
            }
        }
        bg5 bg5Var = (bg5) view;
        int i3 = pp4Var.i2;
        if (i < i3 || i > pp4Var.j2) {
            int i4 = pp4Var.m2;
            if (i >= i4 && i <= pp4Var.n2 && (arrayList = pp4Var.a2) != null) {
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
                bg5Var.setTag(Long.valueOf(j));
                checkBoxBase = bg5Var.getCheckBox().getCheckBoxBase();
                if (pp4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                bg5Var.c(pp4Var.Z1.contains(Long.valueOf(j)), false);
                bg5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = ogc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = ve6.M0(2131750696, null);
                chat2 = X1;
            } else {
                str2 = ve6.M0(2131750728, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = ae2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? ve6.H(',', "Subscribers", i5) : ve6.H(',', "Members", i5);
                } else {
                    M0 = ae2.V(chat4) ? ve6.M0(2131752280, null) : ve6.M0(2131748384, null);
                }
                str2 = M0;
                str = str3;
            }
            bg5Var.setTag(Long.valueOf(j));
            checkBoxBase = bg5Var.getCheckBox().getCheckBoxBase();
            f = pp4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            bg5Var.c(pp4Var.Z1.contains(Long.valueOf(j)), false);
            bg5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        bg5Var.setTag(Long.valueOf(j));
        checkBoxBase = bg5Var.getCheckBox().getCheckBoxBase();
        if (pp4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        bg5Var.c(pp4Var.Z1.contains(Long.valueOf(j)), false);
        bg5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, mp4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, bg5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, lqb] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        op4 op4Var;
        op4 op4Var2;
        pp4 pp4Var = this.c;
        if (i == 0) {
            op4Var = new op4(pp4Var, pp4Var.getContext(), (pp4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || pp4Var.R1 != null, pp4Var.W1, pp4Var.U1, pp4Var.V1);
            pp4Var.e2 = op4Var;
        } else {
            op4Var = null;
            if (i == 1) {
                ?? lqbVar = new lqb(pp4Var.getContext());
                aub.h(ctb.a7, null, lqbVar);
                op4Var2 = lqbVar;
            } else if (i == 2) {
                ?? bg5Var = new bg5(pp4Var.getContext(), 1, 0, false);
                aub.h(ctb.d6, null, bg5Var);
                op4Var2 = bg5Var;
            } else if (i == 3) {
                ?? mp4Var = new mp4(pp4Var.getContext());
                aub.h(ctb.d6, null, mp4Var);
                op4Var2 = mp4Var;
            }
            op4Var = op4Var2;
        }
        return new db9(op4Var);
    }
}
