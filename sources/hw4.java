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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hw4 extends e11 {
    public static final /* synthetic */ int z2 = 0;
    public String R1;
    public int S1;
    public TL_chatlists.chatlist_ChatlistInvite T1;
    public vic U1;
    public final boolean V1;
    public String W1;
    public ArrayList X1;
    public boolean Y1;
    public CharSequence Z1;
    public ArrayList a2;
    public ArrayList b2;
    public ArrayList c2;
    public ArrayList d2;
    public FrameLayout e2;
    public dw4 f2;
    public View g2;
    public gw4 h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public int p2;
    public int q2;
    public int r2;
    public ew4 s2;
    public int t2;
    public boolean u2;
    public qhe v2;
    public int w2;
    public long x2;
    public long y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        qp7 qp7Var;
        TLRPC.Chat O0;
        this.S1 = -1;
        this.W1 = "";
        this.X1 = new ArrayList();
        this.Z1 = "";
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.t2 = -1;
        this.w2 = -5;
        this.S1 = i;
        this.V1 = true;
        this.a2 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().L0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((qp7) arrayList3.get(i2)).a == i) {
                    qp7Var = (qp7) arrayList3.get(i2);
                    break;
                }
            }
        }
        qp7Var = null;
        if (qp7Var != null) {
            this.W1 = qp7Var.b;
            this.X1 = qp7Var.c;
            this.Y1 = qp7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof TLRPC.TL_peerChat) || (C1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < qp7Var.h.size(); i4++) {
                Long l = (Long) qp7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof TLRPC.TL_peerChat) || (C12 instanceof TLRPC.TL_peerChannel)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !yg2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, qhe qheVar) {
        qp7 qp7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((qp7) arrayList.get(i2)).a == i) {
                    qp7Var = (qp7) arrayList.get(i2);
                    break;
                }
            }
        }
        qp7Var = null;
        ps7 ps7Var = new ps7(i, (Object) eVar, (Object) qheVar, (byte) 28);
        if (qp7Var == null || !qp7Var.e()) {
            ps7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = qo6.M0(2131750713, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131750711, null);
        alertDialog$Builder.g(qo6.M0(2131752532, null), new s92(qheVar, (byte) 1));
        alertDialog$Builder.j(qo6.M0(2131751521, null), new ux3(ps7Var, (byte) 26));
        eVar.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        return new aw4(this);
    }

    @Override // e11
    public final CharSequence F0() {
        if (this.V1) {
            return qo6.M0(2131750551, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return qo6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        return (arrayList == null || arrayList.isEmpty()) ? qo6.M0(2131750552, null) : qo6.M0(2131750553, null);
    }

    @Override // e11
    public final void L0(b6b b6bVar) {
        oo9 oo9Var = this.m1;
        oo9Var.setOverScrollMode(2);
        oo9Var.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(this.f2 != null ? 68.0f : 0.0f));
        oo9Var.setOnItemClickListener(new uo4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = qo6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.s2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.s2.b.getText());
        }
        an.k2(G.concat(str));
    }

    public final void V0(ew4 ew4Var, boolean z) {
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = dm3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        ew4Var.a(qo6.M0(z ? 2131745226 : 2131751380, null), new pn7((Object) this, (Object) ew4Var, z, (byte) 21));
        U0(true);
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                return;
            }
            View childAt = oo9Var.getChildAt(i);
            if (childAt instanceof dp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((dp5) childAt).c(arrayList2.contains((Long) tag), true);
                }
            }
            i++;
        }
    }

    public final void W0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.d2;
        this.Z1 = an.L2(this.W1, "✱", "*");
        ArrayList arrayList2 = this.a2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.Peer peer = (TLRPC.Peer) arrayList2.get(i);
                if (peer != null) {
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j = peer.user_id;
                        z = false;
                    } else {
                        boolean z3 = peer instanceof TLRPC.TL_peerChat;
                        e eVar = this.q1;
                        if (z3) {
                            j = -peer.chat_id;
                            r0 = yg2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = yg2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.V1) {
                        if (z) {
                            this.b2.add(Long.valueOf(j));
                        }
                        this.c2.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.i2 = 1;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.j2 = -1;
            this.k2 = -1;
            this.l2 = -1;
            this.m2 = -1;
        } else {
            int i2 = this.i2;
            int i3 = i2 + 1;
            this.j2 = i2;
            int i4 = i2 + 2;
            this.i2 = i4;
            this.k2 = i3;
            this.l2 = i4;
            int size = arrayList2.size() + i4;
            this.i2 = size;
            this.m2 = size;
        }
        int i5 = this.i2;
        this.i2 = i5 + 1;
        this.n2 = i5;
        if (arrayList == null || arrayList.isEmpty()) {
            this.o2 = -1;
            this.p2 = -1;
            this.q2 = -1;
            this.r2 = -1;
        } else {
            int i6 = this.i2;
            int i7 = i6 + 1;
            this.i2 = i7;
            this.o2 = i6;
            this.p2 = i7;
            int size2 = arrayList.size() + i7;
            this.q2 = size2;
            this.i2 = size2 + 1;
            this.r2 = size2;
        }
        Context context = getContext();
        dw4 dw4Var = new dw4(context);
        d93 d93Var = d93.h;
        dw4Var.e = new go(350L, d93Var);
        dw4Var.n = 0.0f;
        dw4Var.w = 1.0f;
        dw4Var.H = 1.0f;
        dw4Var.I = true;
        dw4Var.M = ord.I.o();
        View view = new View(context);
        dw4Var.f = view;
        int i8 = ord.xi;
        view.setBackground(grd.d(0, grd.b(ord.v0(null, i8, false)), 8.0f));
        dw4Var.addView(view, tzg.c(-1.0f, -1));
        ShapeDrawable Z = ord.Z(an.M(8.0f), ord.v0(null, i8, false));
        dw4Var.h = Z;
        dw4Var.setBackground(Z);
        Paint paint = new Paint(1);
        dw4Var.a = paint;
        int i9 = ord.Bi;
        paint.setColor(ord.v0(null, i9, false));
        hp hpVar = new hp(true, true, false);
        dw4Var.b = hpVar;
        hpVar.n(0.3f, 250L, d93Var);
        hpVar.setCallback(dw4Var);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        hpVar.u(ord.v0(null, i9, false));
        hpVar.t("", true, true);
        hpVar.b = 1;
        hp hpVar2 = new hp(false, false, true);
        dw4Var.c = hpVar2;
        hpVar2.n(0.3f, 250L, d93Var);
        hpVar2.setCallback(dw4Var);
        hpVar2.w(an.M(12.0f));
        hpVar2.x(an.o());
        hpVar2.u(ord.v0(null, i8, false));
        hpVar2.t("", true, true);
        hpVar2.b = 1;
        dw4Var.setWillNotDraw(false);
        this.f2 = dw4Var;
        dw4Var.setOnClickListener(new pk3(this, (byte) 21));
        this.b.addView(this.f2, tzg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        qsd.h(ord.U6, null, view2);
        this.b.addView(this.g2, tzg.d(-1, 1.0f / an.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.m1.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(this.f2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e2 = frameLayout;
        this.b.addView(frameLayout, tzg.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(ord.v0(null, ord.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.T1;
        int size = this.c2.size();
        dw4 dw4Var = this.f2;
        if (dw4Var != null) {
            byte b = 1;
            if (this.V1) {
                dw4Var.b(qo6.M0(size > 0 ? 2131750587 : 2131750588, null), z);
            } else {
                ArrayList arrayList = this.a2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f2.b(qo6.M0(2131747396, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(qo6.V(null, null, 2131750593, vh7.O5(p24.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        this.f2.b.p = this.Y1 ? 26 : 0;
                    } else {
                        this.f2.b(size > 0 ? qo6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : qo6.M0(2131750589, null), z);
                    }
                }
            }
            dw4 dw4Var2 = this.f2;
            hp hpVar = dw4Var2.c;
            if (z) {
                hpVar.a();
                int i = dw4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = dw4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        dw4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dw4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new bw4(dw4Var2, (byte) 1));
                    dw4Var2.x.addListener(new jo4(dw4Var2, b));
                    w50.p(2.0f, dw4Var2.x);
                    dw4Var2.x.setDuration(200L);
                    dw4Var2.x.start();
                }
            }
            dw4Var2.y = size;
            dw4Var2.d = size != 0 ? 1.0f : 0.0f;
            hpVar.t(String.valueOf(size), z, true);
            dw4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!r1.isEmpty());
            }
        }
        gw4 gw4Var = this.h2;
        if (gw4Var != null) {
            gw4Var.a();
        }
    }

    public final void Z0() {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        ew4 ew4Var = this.s2;
        if (ew4Var == null) {
            return;
        }
        if (this.V1) {
            ew4Var.b(qo6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            ew4Var.b(qo6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.s2.a("", null);
        } else {
            boolean z = this.c2.size() >= arrayList2.size() - arrayList.size();
            this.s2.a(qo6.M0(z ? 2131751380 : 2131745226, null), new lfe((byte) 20, this, z));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        qhe qheVar = this.v2;
        if (qheVar != null) {
            qheVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int v0 = ord.v0(null, ord.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
