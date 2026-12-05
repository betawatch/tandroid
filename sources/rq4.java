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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rq4 extends mz0 {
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
    public nq4 c2;
    public View d2;
    public qq4 e2;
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
    public oq4 p2;
    public int q2;
    public boolean r2;
    public fkc s2;
    public int t2;
    public long u2;
    public long v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        qg7 qg7Var;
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
                if (((qg7) arrayList3.get(i2)).a == i) {
                    qg7Var = (qg7) arrayList3.get(i2);
                    break;
                }
            }
        }
        qg7Var = null;
        if (qg7Var != null) {
            this.T1 = qg7Var.b;
            this.U1 = qg7Var.c;
            this.V1 = qg7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < qg7Var.h.size(); i4++) {
                Long l = (Long) qg7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !ne2.r0(M0))) {
                        this.X1.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, fkc fkcVar) {
        qg7 qg7Var;
        ArrayList arrayList = eVar.getMessagesController().I0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((qg7) arrayList.get(i2)).a == i) {
                    qg7Var = (qg7) arrayList.get(i2);
                    break;
                }
            }
        }
        qg7Var = null;
        qj7 qj7Var = new qj7(i, (Object) eVar, (Object) fkcVar, (byte) 27);
        if (qg7Var == null || !qg7Var.e()) {
            qj7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = ag6.M0(2131750747, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131750745, null);
        alertDialog$Builder.g(ag6.M0(2131752562, null), new t72(fkcVar, (byte) 1));
        alertDialog$Builder.j(ag6.M0(2131751555, null), new kw3(qj7Var, (byte) 23));
        eVar.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, null);
        }
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        return new kq4(this);
    }

    @Override // mz0
    public final CharSequence E0() {
        if (this.S1) {
            return ag6.M0(2131750585, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return ag6.M0(2131750588, null);
        }
        ArrayList arrayList = this.X1;
        return (arrayList == null || arrayList.isEmpty()) ? ag6.M0(2131750586, null) : ag6.M0(2131750587, null);
    }

    @Override // mz0
    public final void K0(bua buaVar) {
        td9 td9Var = this.j1;
        byte b = 2;
        td9Var.setOverScrollMode(2);
        td9Var.setPadding(pl.M(6.0f), 0, pl.M(6.0f), pl.M(this.c2 != null ? 68.0f : 0.0f));
        td9Var.setOnItemClickListener(new fk4(this, b));
    }

    public final void T0(boolean z) {
        String str;
        String G = ag6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.p2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.p2.b.getText());
        }
        pl.i2(G.concat(str));
    }

    public final void U0(oq4 oq4Var, boolean z) {
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = uh3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        oq4Var.a(ag6.M0(z ? 2131745342 : 2131751414, null), new re7((Object) this, (Object) oq4Var, z, (byte) 20));
        T0(true);
        while (true) {
            td9 td9Var = this.j1;
            if (i >= td9Var.getChildCount()) {
                return;
            }
            View childAt = td9Var.getChildAt(i);
            if (childAt instanceof dh5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((dh5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.W1 = pl.I2(this.T1, "✱", "*");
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
                            r0 = ne2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = ne2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        nq4 nq4Var = new nq4(context);
        j63 j63Var = j63.h;
        nq4Var.e = new um(350L, j63Var);
        nq4Var.n = 0.0f;
        nq4Var.w = 1.0f;
        nq4Var.E = 1.0f;
        nq4Var.F = true;
        nq4Var.J = lvb.I.o();
        View view = new View(context);
        nq4Var.f = view;
        int i8 = lvb.Fi;
        view.setBackground(dvb.d(0, dvb.b(lvb.w0(null, i8, false)), 8.0f));
        nq4Var.addView(view, j0f.c(-1.0f, -1));
        ShapeDrawable b0 = lvb.b0(pl.M(8.0f), lvb.w0(null, i8, false));
        nq4Var.h = b0;
        nq4Var.setBackground(b0);
        Paint paint = new Paint(1);
        nq4Var.a = paint;
        int i9 = lvb.Ji;
        paint.setColor(lvb.w0(null, i9, false));
        un unVar = new un(true, true, false);
        nq4Var.b = unVar;
        unVar.n(0.3f, 250L, j63Var);
        unVar.setCallback(nq4Var);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        unVar.u(lvb.w0(null, i9, false));
        unVar.t("", true, true);
        unVar.b = 1;
        un unVar2 = new un(false, false, true);
        nq4Var.c = unVar2;
        unVar2.n(0.3f, 250L, j63Var);
        unVar2.setCallback(nq4Var);
        unVar2.w(pl.M(12.0f));
        unVar2.x(pl.o());
        unVar2.u(lvb.w0(null, i8, false));
        unVar2.t("", true, true);
        unVar2.b = 1;
        nq4Var.setWillNotDraw(false);
        this.c2 = nq4Var;
        nq4Var.setOnClickListener(new kj3(this, (byte) 19));
        this.b.addView(this.c2, j0f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        jwb.h(lvb.a7, null, view2);
        this.b.addView(this.d2, j0f.d(-1, 1.0f / pl.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.j1.setPadding(pl.M(6.0f), 0, pl.M(6.0f), pl.M(this.c2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b2 = frameLayout;
        this.b.addView(frameLayout, j0f.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        G(lvb.w0(null, lvb.h5, false));
        X0(false);
        this.k1.setTitle(E0());
    }

    public final void X0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        int size = this.Z1.size();
        nq4 nq4Var = this.c2;
        if (nq4Var != null) {
            if (this.S1) {
                nq4Var.b(ag6.M0(size > 0 ? 2131750621 : 2131750622, null), z);
            } else {
                ArrayList arrayList = this.X1;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.c2.b(ag6.M0(2131747505, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(ag6.V(null, null, 2131750627, e97.C5(ux3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        this.c2.b.p = this.V1 ? 26 : 0;
                    } else {
                        this.c2.b(size > 0 ? ag6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : ag6.M0(2131750623, null), z);
                    }
                }
            }
            nq4 nq4Var2 = this.c2;
            un unVar = nq4Var2.c;
            if (z) {
                unVar.a();
                int i = nq4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = nq4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        nq4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nq4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new lq4(nq4Var2, (byte) 1));
                    nq4Var2.x.addListener(new ei2(nq4Var2, (byte) 28));
                    a10.o(2.0f, nq4Var2.x);
                    nq4Var2.x.setDuration(200L);
                    nq4Var2.x.start();
                }
            }
            nq4Var2.y = size;
            nq4Var2.d = size != 0 ? 1.0f : 0.0f;
            unVar.t(String.valueOf(size), z, true);
            nq4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!r1.isEmpty());
            }
        }
        qq4 qq4Var = this.e2;
        if (qq4Var != null) {
            qq4Var.a();
        }
    }

    public final void Y0() {
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        oq4 oq4Var = this.p2;
        if (oq4Var == null) {
            return;
        }
        if (this.S1) {
            oq4Var.b(ag6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            oq4Var.b(ag6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.p2.a("", null);
        } else {
            boolean z = this.Z1.size() >= arrayList2.size() - arrayList.size();
            this.p2.a(ag6.M0(z ? 2131751414 : 2131745342, null), new mic((byte) 20, this, z));
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        fkc fkcVar = this.s2;
        if (fkcVar != null) {
            fkcVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            int w0 = lvb.w0(null, lvb.h5, false);
            if (this.F0 != w0) {
                G(w0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
