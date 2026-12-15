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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kr4 extends wz0 {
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
    public gr4 c2;
    public View d2;
    public jr4 e2;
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
    public hr4 p2;
    public int q2;
    public boolean r2;
    public qmc s2;
    public int t2;
    public long u2;
    public long v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ni7 ni7Var;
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
                if (((ni7) arrayList3.get(i2)).a == i) {
                    ni7Var = (ni7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ni7Var = null;
        if (ni7Var != null) {
            this.T1 = ni7Var.b;
            this.U1 = ni7Var.c;
            this.V1 = ni7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < ni7Var.h.size(); i4++) {
                Long l = (Long) ni7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !bf2.r0(M0))) {
                        this.X1.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, qmc qmcVar) {
        ni7 ni7Var;
        ArrayList arrayList = eVar.getMessagesController().I0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ni7) arrayList.get(i2)).a == i) {
                    ni7Var = (ni7) arrayList.get(i2);
                    break;
                }
            }
        }
        ni7Var = null;
        ml7 ml7Var = new ml7(i, (Object) eVar, (Object) qmcVar, (byte) 27);
        if (ni7Var == null || !ni7Var.e()) {
            ml7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = fi6.M0(2131750749, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131750747, null);
        alertDialog$Builder.g(fi6.M0(2131752564, null), new z72(qmcVar, (byte) 1));
        alertDialog$Builder.j(fi6.M0(2131751557, null), new ex3(ml7Var, (byte) 23));
        eVar.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
        }
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        return new dr4(this);
    }

    @Override // wz0
    public final CharSequence E0() {
        if (this.S1) {
            return fi6.M0(2131750587, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return fi6.M0(2131750590, null);
        }
        ArrayList arrayList = this.X1;
        return (arrayList == null || arrayList.isEmpty()) ? fi6.M0(2131750588, null) : fi6.M0(2131750589, null);
    }

    @Override // wz0
    public final void K0(jwa jwaVar) {
        ag9 ag9Var = this.j1;
        byte b = 2;
        ag9Var.setOverScrollMode(2);
        ag9Var.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(this.c2 != null ? 68.0f : 0.0f));
        ag9Var.setOnItemClickListener(new xk4(this, b));
    }

    public final void T0(boolean z) {
        String str;
        String G = fi6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.p2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.p2.b.getText());
        }
        bm.j2(G.concat(str));
    }

    public final void U0(hr4 hr4Var, boolean z) {
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = ri3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        hr4Var.a(fi6.M0(z ? 2131745304 : 2131751416, null), new mg7((Object) this, (Object) hr4Var, z, (byte) 20));
        T0(true);
        while (true) {
            ag9 ag9Var = this.j1;
            if (i >= ag9Var.getChildCount()) {
                return;
            }
            View childAt = ag9Var.getChildAt(i);
            if (childAt instanceof hj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((hj5) childAt).c(arrayList2.contains((Long) tag), true);
                }
            }
            i++;
        }
    }

    public final void V0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.a2;
        this.W1 = bm.J2(this.T1, "✱", "*");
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
        gr4 gr4Var = new gr4(context);
        f73 f73Var = f73.h;
        gr4Var.e = new gn(350L, f73Var);
        gr4Var.n = 0.0f;
        gr4Var.w = 1.0f;
        gr4Var.E = 1.0f;
        gr4Var.F = true;
        gr4Var.J = vxb.I.o();
        View view = new View(context);
        gr4Var.f = view;
        int i8 = vxb.xi;
        view.setBackground(nxb.d(0, nxb.b(vxb.v0(null, i8, false)), 8.0f));
        gr4Var.addView(view, x2f.c(-1.0f, -1));
        ShapeDrawable Y = vxb.Y(bm.M(8.0f), vxb.v0(null, i8, false));
        gr4Var.h = Y;
        gr4Var.setBackground(Y);
        Paint paint = new Paint(1);
        gr4Var.a = paint;
        int i9 = vxb.Bi;
        paint.setColor(vxb.v0(null, i9, false));
        io ioVar = new io(true, true, false);
        gr4Var.b = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.setCallback(gr4Var);
        ioVar.w(bm.M(14.0f));
        ioVar.x(bm.o());
        ioVar.u(vxb.v0(null, i9, false));
        ioVar.t("", true, true);
        ioVar.b = 1;
        io ioVar2 = new io(false, false, true);
        gr4Var.c = ioVar2;
        ioVar2.n(0.3f, 250L, f73Var);
        ioVar2.setCallback(gr4Var);
        ioVar2.w(bm.M(12.0f));
        ioVar2.x(bm.o());
        ioVar2.u(vxb.v0(null, i8, false));
        ioVar2.t("", true, true);
        ioVar2.b = 1;
        gr4Var.setWillNotDraw(false);
        this.c2 = gr4Var;
        gr4Var.setOnClickListener(new vh3(this, (byte) 20));
        this.b.addView(this.c2, x2f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        xyb.h(vxb.U6, null, view2);
        this.b.addView(this.d2, x2f.d(-1, 1.0f / bm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(this.c2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b2 = frameLayout;
        this.b.addView(frameLayout, x2f.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        H(vxb.v0(null, vxb.b5, false));
        X0(false);
        this.k1.setTitle(E0());
    }

    public final void X0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        int size = this.Z1.size();
        gr4 gr4Var = this.c2;
        if (gr4Var != null) {
            if (this.S1) {
                gr4Var.b(fi6.M0(size > 0 ? 2131750623 : 2131750624, null), z);
            } else {
                ArrayList arrayList = this.X1;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.c2.b(fi6.M0(2131747473, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(fi6.V(null, null, 2131750629, xa7.E5(oy3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        this.c2.b.p = this.V1 ? 26 : 0;
                    } else {
                        this.c2.b(size > 0 ? fi6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : fi6.M0(2131750625, null), z);
                    }
                }
            }
            gr4 gr4Var2 = this.c2;
            io ioVar = gr4Var2.c;
            if (z) {
                ioVar.a();
                int i = gr4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = gr4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        gr4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gr4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new er4(gr4Var2, (byte) 1));
                    gr4Var2.x.addListener(new zi2(gr4Var2, (byte) 28));
                    o40.p(2.0f, gr4Var2.x);
                    gr4Var2.x.setDuration(200L);
                    gr4Var2.x.start();
                }
            }
            gr4Var2.y = size;
            gr4Var2.d = size != 0 ? 1.0f : 0.0f;
            ioVar.t(String.valueOf(size), z, true);
            gr4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!r1.isEmpty());
            }
        }
        jr4 jr4Var = this.e2;
        if (jr4Var != null) {
            jr4Var.a();
        }
    }

    public final void Y0() {
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        hr4 hr4Var = this.p2;
        if (hr4Var == null) {
            return;
        }
        if (this.S1) {
            hr4Var.b(fi6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            hr4Var.b(fi6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.p2.a("", null);
        } else {
            boolean z = this.Z1.size() >= arrayList2.size() - arrayList.size();
            this.p2.a(fi6.M0(z ? 2131751416 : 2131745304, null), new vkc((byte) 20, this, z));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        qmc qmcVar = this.s2;
        if (qmcVar != null) {
            qmcVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            int v0 = vxb.v0(null, vxb.b5, false);
            if (this.F0 != v0) {
                H(v0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
