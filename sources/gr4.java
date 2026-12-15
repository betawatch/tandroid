// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gr4 extends dg9 {
    public final /* synthetic */ nr4 c;

    public gr4(nr4 nr4Var) {
        this.c = nr4Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f != 2) {
            return false;
        }
        int b = fh9Var.b();
        nr4 nr4Var = this.c;
        return b >= nr4Var.i2 && fh9Var.b() <= nr4Var.j2;
    }

    @Override // jg9
    public final int b() {
        return this.c.f2;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        nr4 nr4Var = this.c;
        if (i == nr4Var.g2 || i == nr4Var.k2 || i == nr4Var.o2) {
            return 1;
        }
        return (i == nr4Var.h2 || i == nr4Var.l2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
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
        nr4 nr4Var = this.c;
        ArrayList arrayList2 = nr4Var.X1;
        e eVar = nr4Var.n1;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                kr4 kr4Var = (kr4) view;
                if (i == nr4Var.l2) {
                    kr4Var.b(ii6.M0(2131750616, null), false);
                    kr4Var.a("", null);
                    return;
                } else {
                    nr4Var.p2 = kr4Var;
                    nr4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    nr4Var.e2 = (mr4) view;
                    nr4Var.X0(false);
                    return;
                }
                return;
            }
            ovb ovbVar = (ovb) view;
            ovbVar.setForeground(eyb.W0(nr4Var.getContext(), R.drawable.greydivider, eyb.V6));
            if (i == nr4Var.o2 || i == nr4Var.g2 || arrayList2 == null || arrayList2.isEmpty()) {
                ovbVar.setFixedSize(12);
                ovbVar.setText("");
                return;
            }
            ovbVar.setFixedSize(0);
            if (nr4Var.S1) {
                ovbVar.setText(ii6.M0(2131750608, null));
                return;
            } else {
                ovbVar.setText(ii6.M0(2131750609, null));
                return;
            }
        }
        kj5 kj5Var = (kj5) view;
        int i3 = nr4Var.i2;
        if (i < i3 || i > nr4Var.j2) {
            int i4 = nr4Var.m2;
            if (i >= i4 && i <= nr4Var.n2 && (arrayList = nr4Var.a2) != null) {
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
                kj5Var.setTag(Long.valueOf(j));
                checkBoxBase = kj5Var.getCheckBox().getCheckBoxBase();
                if (nr4Var.Y1.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                kj5Var.c(nr4Var.Z1.contains(Long.valueOf(j)), false);
                kj5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = tlc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = ii6.M0(2131750698, null);
                chat2 = X1;
            } else {
                str2 = ii6.M0(2131750730, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = bf2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? ii6.H(',', "Subscribers", i5) : ii6.H(',', "Members", i5);
                } else {
                    M0 = bf2.V(chat4) ? ii6.M0(2131752282, null) : ii6.M0(2131748356, null);
                }
                str2 = M0;
                str = str3;
            }
            kj5Var.setTag(Long.valueOf(j));
            checkBoxBase = kj5Var.getCheckBox().getCheckBoxBase();
            f = nr4Var.Y1.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            kj5Var.c(nr4Var.Z1.contains(Long.valueOf(j)), false);
            kj5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        kj5Var.setTag(Long.valueOf(j));
        checkBoxBase = kj5Var.getCheckBox().getCheckBoxBase();
        if (nr4Var.Y1.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        kj5Var.c(nr4Var.Z1.contains(Long.valueOf(j)), false);
        kj5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, kr4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, kj5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, ovb] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        mr4 mr4Var;
        mr4 mr4Var2;
        nr4 nr4Var = this.c;
        if (i == 0) {
            mr4Var = new mr4(nr4Var, nr4Var.getContext(), (nr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || nr4Var.R1 != null, nr4Var.W1, nr4Var.U1, nr4Var.V1);
            nr4Var.e2 = mr4Var;
        } else {
            mr4Var = null;
            if (i == 1) {
                ?? ovbVar = new ovb(nr4Var.getContext());
                gzb.h(eyb.U6, null, ovbVar);
                mr4Var2 = ovbVar;
            } else if (i == 2) {
                ?? kj5Var = new kj5(nr4Var.getContext(), 1, 0, false);
                gzb.h(eyb.X5, null, kj5Var);
                mr4Var2 = kj5Var;
            } else if (i == 3) {
                ?? kr4Var = new kr4(nr4Var.getContext());
                gzb.h(eyb.X5, null, kr4Var);
                mr4Var2 = kr4Var;
            }
            mr4Var = mr4Var2;
        }
        return new of9(mr4Var);
    }
}
