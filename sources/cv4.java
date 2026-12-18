// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cv4 extends an9 {
    public final /* synthetic */ jv4 c;

    public cv4(jv4 jv4Var) {
        this.c = jv4Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 2) {
            return false;
        }
        int b = co9Var.b();
        jv4 jv4Var = this.c;
        return b >= jv4Var.l2 && co9Var.b() <= jv4Var.m2;
    }

    @Override // gn9
    public final int b() {
        return this.c.i2;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        jv4 jv4Var = this.c;
        if (i == jv4Var.j2 || i == jv4Var.n2 || i == jv4Var.r2) {
            return 1;
        }
        return (i == jv4Var.k2 || i == jv4Var.o2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
        jv4 jv4Var = this.c;
        ArrayList arrayList2 = jv4Var.a2;
        e eVar = jv4Var.q1;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                gv4 gv4Var = (gv4) view;
                if (i == jv4Var.o2) {
                    gv4Var.b(on6.M0(2131750616, null), false);
                    gv4Var.a("", null);
                    return;
                } else {
                    jv4Var.s2 = gv4Var;
                    jv4Var.Y0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    jv4Var.h2 = (iv4) view;
                    jv4Var.X0(false);
                    return;
                }
                return;
            }
            r3c r3cVar = (r3c) view;
            r3cVar.setForeground(j6c.W0(jv4Var.getContext(), R.drawable.greydivider, j6c.V6));
            if (i == jv4Var.r2 || i == jv4Var.j2 || arrayList2 == null || arrayList2.isEmpty()) {
                r3cVar.setFixedSize(12);
                r3cVar.setText("");
                return;
            }
            r3cVar.setFixedSize(0);
            if (jv4Var.V1) {
                r3cVar.setText(on6.M0(2131750608, null));
                return;
            } else {
                r3cVar.setText(on6.M0(2131750609, null));
                return;
            }
        }
        fo5 fo5Var = (fo5) view;
        int i3 = jv4Var.l2;
        if (i < i3 || i > jv4Var.m2) {
            int i4 = jv4Var.p2;
            if (i >= i4 && i <= jv4Var.q2 && (arrayList = jv4Var.d2) != null) {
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
                fo5Var.setTag(Long.valueOf(j));
                checkBoxBase = fo5Var.getCheckBox().getCheckBoxBase();
                if (jv4Var.b2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                fo5Var.c(jv4Var.c2.contains(Long.valueOf(j)), false);
                fo5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(peer.user_id));
            str = muc.r(X1);
            if (X1 == null || !X1.bot) {
                str2 = on6.M0(2131750698, null);
                chat2 = X1;
            } else {
                str2 = on6.M0(2131750730, null);
                chat2 = X1;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = dg2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? on6.H(',', "Subscribers", i5) : on6.H(',', "Members", i5);
                } else {
                    M0 = dg2.V(chat4) ? on6.M0(2131752282, null) : on6.M0(2131748320, null);
                }
                str2 = M0;
                str = str3;
            }
            fo5Var.setTag(Long.valueOf(j));
            checkBoxBase = fo5Var.getCheckBox().getCheckBoxBase();
            f = jv4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            fo5Var.c(jv4Var.c2.contains(Long.valueOf(j)), false);
            fo5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        fo5Var.setTag(Long.valueOf(j));
        checkBoxBase = fo5Var.getCheckBox().getCheckBoxBase();
        if (jv4Var.b2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        fo5Var.c(jv4Var.c2.contains(Long.valueOf(j)), false);
        fo5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, gv4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, fo5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, r3c] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        iv4 iv4Var;
        iv4 iv4Var2;
        jv4 jv4Var = this.c;
        if (i == 0) {
            iv4Var = new iv4(jv4Var, jv4Var.getContext(), (jv4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || jv4Var.U1 != null, jv4Var.Z1, jv4Var.X1, jv4Var.Y1);
            jv4Var.h2 = iv4Var;
        } else {
            iv4Var = null;
            if (i == 1) {
                ?? r3cVar = new r3c(jv4Var.getContext());
                m7c.h(j6c.U6, null, r3cVar);
                iv4Var2 = r3cVar;
            } else if (i == 2) {
                ?? fo5Var = new fo5(jv4Var.getContext(), 1, 0, false);
                m7c.h(j6c.X5, null, fo5Var);
                iv4Var2 = fo5Var;
            } else if (i == 3) {
                ?? gv4Var = new gv4(jv4Var.getContext());
                m7c.h(j6c.X5, null, gv4Var);
                iv4Var2 = gv4Var;
            }
            iv4Var = iv4Var2;
        }
        return new lm9(iv4Var);
    }
}
