// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class so4 extends nz0 {
    public static final /* synthetic */ int A2 = 0;
    public String S1;
    public int T1;
    public TL_chatlists.chatlist_ChatlistInvite U1;
    public TL_chatlists.TL_chatlists_chatlistUpdates V1;
    public final boolean W1;
    public String X1;
    public ArrayList Y1;
    public boolean Z1;
    public CharSequence a2;
    public ArrayList b2;
    public ArrayList c2;
    public ArrayList d2;
    public ArrayList e2;
    public FrameLayout f2;
    public oo4 g2;
    public View h2;
    public ro4 i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public int p2;
    public int q2;
    public int r2;
    public int s2;
    public po4 t2;
    public int u2;
    public boolean v2;
    public rfc w2;
    public int x2;
    public long y2;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ee7 ee7Var;
        TLRPC.Chat N0;
        this.T1 = -1;
        this.X1 = "";
        this.Y1 = new ArrayList();
        this.a2 = "";
        this.c2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        this.u2 = -1;
        this.x2 = -5;
        this.T1 = i;
        this.W1 = true;
        this.b2 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().G0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((ee7) arrayList3.get(i2)).a == i) {
                    ee7Var = (ee7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ee7Var = null;
        if (ee7Var != null) {
            this.X1 = ee7Var.b;
            this.Y1 = ee7Var.c;
            this.Z1 = ee7Var.n;
            for (int i3 = 0; i3 < this.d2.size(); i3++) {
                TLRPC.Peer z1 = eVar.getMessagesController().z1(((Long) this.d2.get(i3)).longValue());
                if ((z1 instanceof TLRPC.TL_peerChat) || (z1 instanceof TLRPC.TL_peerChannel)) {
                    this.b2.add(z1);
                }
            }
            for (int i4 = 0; i4 < ee7Var.h.size(); i4++) {
                Long l = (Long) ee7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.d2.contains(l)) {
                    TLRPC.Peer z12 = eVar.getMessagesController().z1(longValue);
                    if (((z12 instanceof TLRPC.TL_peerChat) || (z12 instanceof TLRPC.TL_peerChannel)) && ((N0 = eVar.getMessagesController().N0(Long.valueOf(-longValue))) == null || !de2.r0(N0))) {
                        this.b2.add(z12);
                    }
                }
            }
        }
        b1();
    }

    public static void c1(e eVar, int i, rfc rfcVar) {
        ee7 ee7Var;
        ArrayList arrayList = eVar.getMessagesController().G0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ee7) arrayList.get(i2)).a == i) {
                    ee7Var = (ee7) arrayList.get(i2);
                    break;
                }
            }
        }
        ee7Var = null;
        eh7 eh7Var = new eh7(i, (Object) eVar, (Object) rfcVar, (byte) 27);
        if (ee7Var == null || !ee7Var.e()) {
            eh7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = nd6.M0(2131750723, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131750721, null);
        alertDialog$Builder.g(nd6.M0(2131752538, null), new i72(rfcVar, (byte) 1));
        alertDialog$Builder.j(nd6.M0(2131751531, null), new ks3(eh7Var, (byte) 26));
        eVar.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        return new lo4(this);
    }

    @Override // nz0
    public final CharSequence K0() {
        if (this.W1) {
            return nd6.M0(2131750561, null);
        }
        if (this.U1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return nd6.M0(2131750564, null);
        }
        ArrayList arrayList = this.b2;
        return (arrayList == null || arrayList.isEmpty()) ? nd6.M0(2131750562, null) : nd6.M0(2131750563, null);
    }

    @Override // nz0
    public final void Q0(rpa rpaVar) {
        u99 u99Var = this.n1;
        u99Var.setOverScrollMode(2);
        u99Var.setPadding(hm.L(6.0f), 0, hm.L(6.0f), hm.L(this.g2 != null ? 68.0f : 0.0f));
        u99Var.setOnItemClickListener(new mh4(this, (byte) 3));
    }

    public final void Z0(boolean z) {
        String str;
        String G = nd6.G(this.d2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.t2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.t2.b.getText());
        }
        hm.g2(G.concat(str));
    }

    public final void a1(po4 po4Var, boolean z) {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.d2;
        arrayList2.clear();
        arrayList2.addAll(this.c2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = fh3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        d1(true);
        po4Var.a(nd6.M0(z ? 2131745366 : 2131751390, null), new ec7((Object) this, (Object) po4Var, z, (byte) 20));
        Z0(true);
        while (true) {
            u99 u99Var = this.n1;
            if (i >= u99Var.getChildCount()) {
                return;
            }
            View childAt = u99Var.getChildAt(i);
            if (childAt instanceof ue5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ue5) childAt).c(arrayList2.contains((Long) tag), true);
                }
            }
            i++;
        }
    }

    public final void b1() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.e2;
        this.a2 = hm.G2(this.X1, "✱", "*");
        ArrayList arrayList2 = this.b2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.Peer peer = (TLRPC.Peer) arrayList2.get(i);
                if (peer != null) {
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j = peer.user_id;
                        z = false;
                    } else {
                        boolean z2 = peer instanceof TLRPC.TL_peerChat;
                        e eVar = this.r1;
                        if (z2) {
                            j = -peer.chat_id;
                            r0 = de2.r0(eVar.getMessagesController().N0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = de2.r0(eVar.getMessagesController().N0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.W1) {
                        if (z) {
                            this.c2.add(Long.valueOf(j));
                        }
                        this.d2.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.j2 = 1;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.k2 = -1;
            this.l2 = -1;
            this.m2 = -1;
            this.n2 = -1;
        } else {
            int i2 = this.j2;
            int i3 = i2 + 1;
            this.k2 = i2;
            int i4 = i2 + 2;
            this.j2 = i4;
            this.l2 = i3;
            this.m2 = i4;
            int size = arrayList2.size() + i4;
            this.j2 = size;
            this.n2 = size;
        }
        int i5 = this.j2;
        this.j2 = i5 + 1;
        this.o2 = i5;
        if (arrayList == null || arrayList.isEmpty()) {
            this.p2 = -1;
            this.q2 = -1;
            this.r2 = -1;
            this.s2 = -1;
        } else {
            int i6 = this.j2;
            int i7 = i6 + 1;
            this.j2 = i7;
            this.p2 = i6;
            this.q2 = i7;
            int size2 = arrayList.size() + i7;
            this.r2 = size2;
            this.j2 = size2 + 1;
            this.s2 = size2;
        }
        Context context = getContext();
        oo4 oo4Var = new oo4(context);
        r53 r53Var = r53.h;
        oo4Var.e = new mn(350L, r53Var);
        oo4Var.n = 0.0f;
        oo4Var.w = 1.0f;
        oo4Var.E = 1.0f;
        oo4Var.F = true;
        oo4Var.J = brb.I.o();
        View view = new View(context);
        oo4Var.f = view;
        int i8 = brb.Fi;
        view.setBackground(sqb.d(0, sqb.b(brb.w0(null, i8, false)), 8.0f));
        oo4Var.addView(view, dve.c(-1.0f, -1));
        ShapeDrawable b0 = brb.b0(hm.L(8.0f), brb.w0(null, i8, false));
        oo4Var.h = b0;
        oo4Var.setBackground(b0);
        Paint paint = new Paint(1);
        oo4Var.a = paint;
        int i9 = brb.Ji;
        paint.setColor(brb.w0(null, i9, false));
        io ioVar = new io(true, true, false);
        oo4Var.b = ioVar;
        ioVar.n(0.3f, 250L, r53Var);
        ioVar.setCallback(oo4Var);
        ioVar.w(hm.L(14.0f));
        ioVar.x(hm.o());
        ioVar.u(brb.w0(null, i9, false));
        ioVar.t("", true, true);
        ioVar.b = 1;
        io ioVar2 = new io(false, false, true);
        oo4Var.c = ioVar2;
        ioVar2.n(0.3f, 250L, r53Var);
        ioVar2.setCallback(oo4Var);
        ioVar2.w(hm.L(12.0f));
        ioVar2.x(hm.o());
        ioVar2.u(brb.w0(null, i8, false));
        ioVar2.t("", true, true);
        ioVar2.b = 1;
        oo4Var.setWillNotDraw(false);
        this.g2 = oo4Var;
        oo4Var.setOnClickListener(new jg3(this, (byte) 20));
        this.b.addView(this.g2, dve.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.h2 = view2;
        asb.h(brb.a7, null, view2);
        this.b.addView(this.h2, dve.d(-1, 1.0f / hm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.n1.setPadding(hm.L(6.0f), 0, hm.L(6.0f), hm.L(this.g2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f2 = frameLayout;
        this.b.addView(frameLayout, dve.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        K(brb.w0(null, brb.h5, false));
        d1(false);
        this.o1.setTitle(K0());
    }

    public final void d1(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.U1;
        int size = this.d2.size();
        oo4 oo4Var = this.g2;
        if (oo4Var != null) {
            if (this.W1) {
                oo4Var.b(nd6.M0(size > 0 ? 2131750597 : 2131750598, null), z);
            } else {
                ArrayList arrayList = this.b2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.g2.b(nd6.M0(2131747526, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.g2.b(nd6.V(null, null, 2131750603, s67.A5(uw3.m(this.X1, this.g2.b.a.getFontMetricsInt(), false, null, 0), this.Y1, this.g2.b.a.getFontMetricsInt(), false)), z);
                        this.g2.b.p = this.Z1 ? 26 : 0;
                    } else {
                        this.g2.b(size > 0 ? nd6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : nd6.M0(2131750599, null), z);
                    }
                }
            }
            oo4 oo4Var2 = this.g2;
            io ioVar = oo4Var2.c;
            if (z) {
                ioVar.a();
                int i = oo4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = oo4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        oo4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    oo4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new mo4(oo4Var2, (byte) 1));
                    oo4Var2.x.addListener(new wh2(oo4Var2, (byte) 24));
                    b10.o(2.0f, oo4Var2.x);
                    oo4Var2.x.setDuration(200L);
                    oo4Var2.x.start();
                }
            }
            oo4Var2.y = size;
            oo4Var2.d = size != 0 ? 1.0f : 0.0f;
            ioVar.t(String.valueOf(size), z, true);
            oo4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.g2.setEnabled(!r1.isEmpty());
            }
        }
        ro4 ro4Var = this.i2;
        if (ro4Var != null) {
            ro4Var.a();
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        if (this.u2 >= 0) {
            this.r1.getConnectionsManager().cancelRequest(this.u2, true);
        }
        rfc rfcVar = this.w2;
        if (rfcVar != null) {
            rfcVar.a(Boolean.valueOf(this.v2));
            this.w2 = null;
        }
    }

    public final void e1() {
        ArrayList arrayList = this.c2;
        ArrayList arrayList2 = this.b2;
        po4 po4Var = this.t2;
        if (po4Var == null) {
            return;
        }
        if (this.W1) {
            po4Var.b(nd6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            po4Var.b(nd6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.t2.a("", null);
        } else {
            boolean z = this.d2.size() >= arrayList2.size() - arrayList.size();
            this.t2.a(nd6.M0(z ? 2131751390 : 2131745366, null), new zdc((byte) 20, this, z));
        }
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            int w0 = brb.w0(null, brb.h5, false);
            if (this.H0 != w0) {
                K(w0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
