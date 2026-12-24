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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mr4 extends sz0 {
    public static final /* synthetic */ int w2 = 0;
    public String O1;
    public int P1;
    public TL_chatlists.chatlist_ChatlistInvite Q1;
    public TL_chatlists.TL_chatlists_chatlistUpdates R1;
    public final boolean S1;
    public String T1;
    public ArrayList U1;
    public boolean V1;
    public CharSequence W1;
    public ArrayList X1;
    public ArrayList Y1;
    public ArrayList Z1;
    public ArrayList a2;
    public FrameLayout b2;
    public ir4 c2;
    public View d2;
    public lr4 e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public jr4 p2;
    public int q2;
    public boolean r2;
    public cqc s2;
    public int t2;
    public long u2;
    public long v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        vj7 vj7Var;
        TLRPC.Chat M0;
        this.P1 = -1;
        this.T1 = "";
        this.U1 = new ArrayList();
        this.W1 = "";
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.q2 = -1;
        this.t2 = -5;
        this.P1 = i;
        this.S1 = true;
        this.X1 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().I0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((vj7) arrayList3.get(i2)).a == i) {
                    vj7Var = (vj7) arrayList3.get(i2);
                    break;
                }
            }
        }
        vj7Var = null;
        if (vj7Var != null) {
            this.T1 = vj7Var.b;
            this.U1 = vj7Var.c;
            this.V1 = vj7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer A1 = eVar.getMessagesController().A1(((Long) this.Z1.get(i3)).longValue());
                if ((A1 instanceof TLRPC.TL_peerChat) || (A1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(A1);
                }
            }
            for (int i4 = 0; i4 < vj7Var.h.size(); i4++) {
                Long l = (Long) vj7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer A12 = eVar.getMessagesController().A1(longValue);
                    if (((A12 instanceof TLRPC.TL_peerChat) || (A12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !bf2.r0(M0))) {
                        this.X1.add(A12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, cqc cqcVar) {
        vj7 vj7Var;
        ArrayList arrayList = eVar.getMessagesController().I0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((vj7) arrayList.get(i2)).a == i) {
                    vj7Var = (vj7) arrayList.get(i2);
                    break;
                }
            }
        }
        vj7Var = null;
        um7 um7Var = new um7(i, (Object) eVar, (Object) cqcVar, (byte) 28);
        if (vj7Var == null || !vj7Var.e()) {
            um7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = wi6.M0(2131750746, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131750744, null);
        alertDialog$Builder.g(wi6.M0(2131752564, null), new u72(cqcVar, (byte) 1));
        alertDialog$Builder.j(wi6.M0(2131751554, null), new dx3(um7Var, (byte) 24));
        eVar.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        return new fr4(this);
    }

    @Override // sz0
    public final CharSequence F0() {
        if (this.S1) {
            return wi6.M0(2131750584, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return wi6.M0(2131750587, null);
        }
        ArrayList arrayList = this.X1;
        return (arrayList == null || arrayList.isEmpty()) ? wi6.M0(2131750585, null) : wi6.M0(2131750586, null);
    }

    @Override // sz0
    public final void L0(oya oyaVar) {
        bi9 bi9Var = this.j1;
        byte b = 2;
        bi9Var.setOverScrollMode(2);
        bi9Var.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(this.c2 != null ? 68.0f : 0.0f));
        bi9Var.setOnItemClickListener(new wk4(this, b));
    }

    public final void U0(boolean z) {
        String str;
        String G = wi6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.p2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.p2.b.getText());
        }
        bm.k2(G.concat(str));
    }

    public final void V0(jr4 jr4Var, boolean z) {
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = qi3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        jr4Var.a(wi6.M0(z ? 2131745254 : 2131751413, null), new vh7((Object) this, (Object) jr4Var, z, (byte) 20));
        U0(true);
        while (true) {
            bi9 bi9Var = this.j1;
            if (i >= bi9Var.getChildCount()) {
                return;
            }
            View childAt = bi9Var.getChildAt(i);
            if (childAt instanceof xj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((xj5) childAt).c(arrayList2.contains((Long) tag), true);
                }
            }
            i++;
        }
    }

    public final void W0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.a2;
        this.W1 = bm.K2(this.T1, "✱", "*");
        ArrayList arrayList2 = this.X1;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.Peer peer = (TLRPC.Peer) arrayList2.get(i);
                if (peer != null) {
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j = peer.user_id;
                        z = false;
                    } else {
                        boolean z2 = peer instanceof TLRPC.TL_peerChat;
                        e eVar = this.n1;
                        if (z2) {
                            j = -peer.chat_id;
                            r0 = bf2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = bf2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.S1) {
                        if (z) {
                            this.Y1.add(Long.valueOf(j));
                        }
                        this.Z1.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.f2 = 1;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.g2 = -1;
            this.h2 = -1;
            this.i2 = -1;
            this.j2 = -1;
        } else {
            int i2 = this.f2;
            int i3 = i2 + 1;
            this.g2 = i2;
            int i4 = i2 + 2;
            this.f2 = i4;
            this.h2 = i3;
            this.i2 = i4;
            int size = arrayList2.size() + i4;
            this.f2 = size;
            this.j2 = size;
        }
        int i5 = this.f2;
        this.f2 = i5 + 1;
        this.k2 = i5;
        if (arrayList == null || arrayList.isEmpty()) {
            this.l2 = -1;
            this.m2 = -1;
            this.n2 = -1;
            this.o2 = -1;
        } else {
            int i6 = this.f2;
            int i7 = i6 + 1;
            this.f2 = i7;
            this.l2 = i6;
            this.m2 = i7;
            int size2 = arrayList.size() + i7;
            this.n2 = size2;
            this.f2 = size2 + 1;
            this.o2 = size2;
        }
        Context context = getContext();
        ir4 ir4Var = new ir4(context);
        a73 a73Var = a73.h;
        ir4Var.e = new gn(350L, a73Var);
        ir4Var.n = 0.0f;
        ir4Var.w = 1.0f;
        ir4Var.E = 1.0f;
        ir4Var.F = true;
        ir4Var.J = p0c.I.o();
        View view = new View(context);
        ir4Var.f = view;
        int i8 = p0c.xi;
        view.setBackground(g0c.d(0, g0c.b(p0c.v0(null, i8, false)), 8.0f));
        ir4Var.addView(view, n6f.c(-1.0f, -1));
        ShapeDrawable Z = p0c.Z(bm.M(8.0f), p0c.v0(null, i8, false));
        ir4Var.h = Z;
        ir4Var.setBackground(Z);
        Paint paint = new Paint(1);
        ir4Var.a = paint;
        int i9 = p0c.Bi;
        paint.setColor(p0c.v0(null, i9, false));
        io ioVar = new io(true, true, false);
        ir4Var.b = ioVar;
        ioVar.n(0.3f, 250L, a73Var);
        ioVar.setCallback(ir4Var);
        ioVar.w(bm.M(14.0f));
        ioVar.x(bm.o());
        ioVar.u(p0c.v0(null, i9, false));
        ioVar.t("", true, true);
        ioVar.b = 1;
        io ioVar2 = new io(false, false, true);
        ir4Var.c = ioVar2;
        ioVar2.n(0.3f, 250L, a73Var);
        ioVar2.setCallback(ir4Var);
        ioVar2.w(bm.M(12.0f));
        ioVar2.x(bm.o());
        ioVar2.u(p0c.v0(null, i8, false));
        ioVar2.t("", true, true);
        ioVar2.b = 1;
        ir4Var.setWillNotDraw(false);
        this.c2 = ir4Var;
        ir4Var.setOnClickListener(new th3(this, (byte) 20));
        this.b.addView(this.c2, n6f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        r1c.h(p0c.U6, null, view2);
        this.b.addView(this.d2, n6f.d(-1, 1.0f / bm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(this.c2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b2 = frameLayout;
        this.b.addView(frameLayout, n6f.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        G(p0c.v0(null, p0c.b5, false));
        Y0(false);
        this.k1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        int size = this.Z1.size();
        ir4 ir4Var = this.c2;
        if (ir4Var != null) {
            if (this.S1) {
                ir4Var.b(wi6.M0(size > 0 ? 2131750620 : 2131750621, null), z);
            } else {
                ArrayList arrayList = this.X1;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.c2.b(wi6.M0(2131747424, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(wi6.V(null, null, 2131750626, fc7.M5(sy3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        this.c2.b.p = this.V1 ? 26 : 0;
                    } else {
                        this.c2.b(size > 0 ? wi6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : wi6.M0(2131750622, null), z);
                    }
                }
            }
            ir4 ir4Var2 = this.c2;
            io ioVar = ir4Var2.c;
            if (z) {
                ioVar.a();
                int i = ir4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = ir4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ir4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ir4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new gr4(ir4Var2, (byte) 1));
                    ir4Var2.x.addListener(new zi2(ir4Var2, (byte) 28));
                    o40.p(2.0f, ir4Var2.x);
                    ir4Var2.x.setDuration(200L);
                    ir4Var2.x.start();
                }
            }
            ir4Var2.y = size;
            ir4Var2.d = size != 0 ? 1.0f : 0.0f;
            ioVar.t(String.valueOf(size), z, true);
            ir4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!r1.isEmpty());
            }
        }
        lr4 lr4Var = this.e2;
        if (lr4Var != null) {
            lr4Var.a();
        }
    }

    public final void Z0() {
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        jr4 jr4Var = this.p2;
        if (jr4Var == null) {
            return;
        }
        if (this.S1) {
            jr4Var.b(wi6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            jr4Var.b(wi6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.p2.a("", null);
        } else {
            boolean z = this.Z1.size() >= arrayList2.size() - arrayList.size();
            this.p2.a(wi6.M0(z ? 2131751413 : 2131745254, null), new ync((byte) 20, this, z));
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        cqc cqcVar = this.s2;
        if (cqcVar != null) {
            cqcVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            int v0 = p0c.v0(null, p0c.b5, false);
            if (this.F0 != v0) {
                G(v0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
