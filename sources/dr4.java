// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dr4 extends zf9 {
    public final /* synthetic */ kr4 c;

    public dr4(kr4 kr4Var) {
        this.c = kr4Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f != 2) {
            return false;
        }
        int b = bh9Var.b();
        kr4 kr4Var = this.c;
        return b >= kr4Var.i2 && bh9Var.b() <= kr4Var.j2;
    }

    @Override // fg9
    public final int b() {
        return this.c.f2;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        kr4 kr4Var = this.c;
        if (i == kr4Var.g2 || i == kr4Var.k2 || i == kr4Var.o2) {
            return 1;
        }
        return (i == kr4Var.h2 || i == kr4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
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
        kr4 kr4Var = this.c;
        ArrayList arrayList2 = kr4Var.X1;
        e eVar = kr4Var.n1;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                hr4 hr4Var = (hr4) view;
                if (i == kr4Var.l2) {
                    hr4Var.b(fi6.M0(2131750616, null), false);
                    hr4Var.a("", null);
                    return;
                } else {
                    kr4Var.p2 = hr4Var;
                    kr4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    kr4Var.e2 = (jr4) view;
                    kr4Var.X0(false);
                    return;
                }
                return;
            }
            fvb fvbVar = (fvb) view;
            fvbVar.setForeground(vxb.W0(kr4Var.getContext(), R.drawable.greydivider, vxb.V6));
            if (i == kr4Var.o2 || i == kr4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                fvbVar.setFixedSize(12);
                fvbVar.setText("");
                return;
            }
            fvbVar.setFixedSize(0);
            if (kr4Var.S1) {
                fvbVar.setText(fi6.M0(2131750608, null));
                return;
            } else {
                fvbVar.setText(fi6.M0(2131750609, null));
                return;
            }
        }
        hj5 hj5Var = (hj5) view;
        int i3 = kr4Var.i2;
        if (i < i3 || i > kr4Var.j2) {
            int i4 = kr4Var.m2;
            if (i >= i4 && i <= kr4Var.n2 && (arrayList = kr4Var.a2) != null) {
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
                hj5Var.setTag(Long.valueOf(j));
                checkBoxBase = hj5Var.getCheckBox().getCheckBoxBase();
                if (kr4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                hj5Var.c(kr4Var.Z1.contains(Long.valueOf(j)), false);
                hj5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = klc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = fi6.M0(2131750698, null);
                chat2 = X1;
            } else {
                str2 = fi6.M0(2131750730, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = bf2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? fi6.H(',', "Subscribers", i5) : fi6.H(',', "Members", i5);
                } else {
                    M0 = bf2.V(chat4) ? fi6.M0(2131752282, null) : fi6.M0(2131748356, null);
                }
                str2 = M0;
                str = str3;
            }
            hj5Var.setTag(Long.valueOf(j));
            checkBoxBase = hj5Var.getCheckBox().getCheckBoxBase();
            f = kr4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            hj5Var.c(kr4Var.Z1.contains(Long.valueOf(j)), false);
            hj5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        hj5Var.setTag(Long.valueOf(j));
        checkBoxBase = hj5Var.getCheckBox().getCheckBoxBase();
        if (kr4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        hj5Var.c(kr4Var.Z1.contains(Long.valueOf(j)), false);
        hj5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, hr4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, hj5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, fvb] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        jr4 jr4Var;
        jr4 jr4Var2;
        kr4 kr4Var = this.c;
        if (i == 0) {
            jr4Var = new jr4(kr4Var, kr4Var.getContext(), (kr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || kr4Var.R1 != null, kr4Var.W1, kr4Var.U1, kr4Var.V1);
            kr4Var.e2 = jr4Var;
        } else {
            jr4Var = null;
            if (i == 1) {
                ?? fvbVar = new fvb(kr4Var.getContext());
                xyb.h(vxb.U6, null, fvbVar);
                jr4Var2 = fvbVar;
            } else if (i == 2) {
                ?? hj5Var = new hj5(kr4Var.getContext(), 1, 0, false);
                xyb.h(vxb.X5, null, hj5Var);
                jr4Var2 = hj5Var;
            } else if (i == 3) {
                ?? hr4Var = new hr4(kr4Var.getContext());
                xyb.h(vxb.X5, null, hr4Var);
                jr4Var2 = hr4Var;
            }
            jr4Var = jr4Var2;
        }
        return new kf9(jr4Var);
    }
}
