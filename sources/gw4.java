// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gw4 extends to9 {
    public final /* synthetic */ nw4 c;

    public gw4(nw4 nw4Var) {
        this.c = nw4Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 2) {
            return false;
        }
        int b = vp9Var.b();
        nw4 nw4Var = this.c;
        return b >= nw4Var.l2 && vp9Var.b() <= nw4Var.m2;
    }

    @Override // zo9
    public final int b() {
        return this.c.i2;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        nw4 nw4Var = this.c;
        if (i == nw4Var.j2 || i == nw4Var.n2 || i == nw4Var.r2) {
            return 1;
        }
        return (i == nw4Var.k2 || i == nw4Var.o2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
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
        nw4 nw4Var = this.c;
        ArrayList arrayList2 = nw4Var.a2;
        e eVar = nw4Var.q1;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                kw4 kw4Var = (kw4) view;
                if (i == nw4Var.o2) {
                    kw4Var.b(xo6.M0(2131750580, null), false);
                    kw4Var.a("", null);
                    return;
                } else {
                    nw4Var.s2 = kw4Var;
                    nw4Var.Z0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    nw4Var.h2 = (mw4) view;
                    nw4Var.Y0(false);
                    return;
                }
                return;
            }
            s5c s5cVar = (s5c) view;
            s5cVar.setForeground(l8c.Y0(nw4Var.getContext(), R.drawable.greydivider, l8c.V6));
            if (i == nw4Var.r2 || i == nw4Var.j2 || arrayList2 == null || arrayList2.isEmpty()) {
                s5cVar.setFixedSize(12);
                s5cVar.setText("");
                return;
            }
            s5cVar.setFixedSize(0);
            if (nw4Var.V1) {
                s5cVar.setText(xo6.M0(2131750572, null));
                return;
            } else {
                s5cVar.setText(xo6.M0(2131750573, null));
                return;
            }
        }
        mp5 mp5Var = (mp5) view;
        int i3 = nw4Var.l2;
        if (i < i3 || i > nw4Var.m2) {
            int i4 = nw4Var.p2;
            if (i >= i4 && i <= nw4Var.q2 && (arrayList = nw4Var.d2) != null) {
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
                    chat3 = eVar.getMessagesController().N0(Long.valueOf(peer.chat_id));
                } else if (peer instanceof TLRPC.TL_peerChannel) {
                    j = -peer.channel_id;
                    chat3 = eVar.getMessagesController().N0(Long.valueOf(peer.channel_id));
                }
                str = null;
                chat = chat3;
                str2 = str;
                chat2 = chat;
                if (chat2 instanceof TLRPC.Chat) {
                }
                mp5Var.setTag(Long.valueOf(j));
                checkBoxBase = mp5Var.getCheckBox().getCheckBoxBase();
                if (nw4Var.b2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                mp5Var.c(nw4Var.c2.contains(Long.valueOf(j)), false);
                mp5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User a2 = eVar.getMessagesController().a2(Long.valueOf(peer.user_id));
            str = uwc.r(a2);
            if (a2 == null || !a2.bot) {
                str2 = xo6.M0(2131750662, null);
                chat2 = a2;
            } else {
                str2 = xo6.M0(2131750694, null);
                chat2 = a2;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = hh2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? xo6.H(',', "Subscribers", i5) : xo6.H(',', "Members", i5);
                } else {
                    M0 = hh2.V(chat4) ? xo6.M0(2131752247, null) : xo6.M0(2131748274, null);
                }
                str2 = M0;
                str = str3;
            }
            mp5Var.setTag(Long.valueOf(j));
            checkBoxBase = mp5Var.getCheckBox().getCheckBoxBase();
            f = nw4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            mp5Var.c(nw4Var.c2.contains(Long.valueOf(j)), false);
            mp5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        mp5Var.setTag(Long.valueOf(j));
        checkBoxBase = mp5Var.getCheckBox().getCheckBoxBase();
        if (nw4Var.b2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        mp5Var.c(nw4Var.c2.contains(Long.valueOf(j)), false);
        mp5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, kw4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, mp5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, s5c] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        mw4 mw4Var;
        mw4 mw4Var2;
        nw4 nw4Var = this.c;
        if (i == 0) {
            mw4Var = new mw4(nw4Var, nw4Var.getContext(), (nw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || nw4Var.U1 != null, nw4Var.Z1, nw4Var.X1, nw4Var.Y1);
            nw4Var.h2 = mw4Var;
        } else {
            mw4Var = null;
            if (i == 1) {
                ?? s5cVar = new s5c(nw4Var.getContext());
                n9c.h(l8c.U6, null, s5cVar);
                mw4Var2 = s5cVar;
            } else if (i == 2) {
                ?? mp5Var = new mp5(nw4Var.getContext(), 1, 0, false);
                n9c.h(l8c.X5, null, mp5Var);
                mw4Var2 = mp5Var;
            } else if (i == 3) {
                ?? kw4Var = new kw4(nw4Var.getContext());
                n9c.h(l8c.X5, null, kw4Var);
                mw4Var2 = kw4Var;
            }
            mw4Var = mw4Var2;
        }
        return new eo9(mw4Var);
    }
}
