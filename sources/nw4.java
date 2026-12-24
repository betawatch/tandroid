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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nw4 extends k11 {
    public static final /* synthetic */ int z2 = 0;
    public String R1;
    public int S1;
    public TL_chatlists.chatlist_ChatlistInvite T1;
    public TL_chatlists.TL_chatlists_chatlistUpdates U1;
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
    public jw4 f2;
    public View g2;
    public mw4 h2;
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
    public kw4 s2;
    public int t2;
    public boolean u2;
    public kyc v2;
    public int w2;
    public long x2;
    public long y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        vp7 vp7Var;
        TLRPC.Chat N0;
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
                if (((vp7) arrayList3.get(i2)).a == i) {
                    vp7Var = (vp7) arrayList3.get(i2);
                    break;
                }
            }
        }
        vp7Var = null;
        if (vp7Var != null) {
            this.W1 = vp7Var.b;
            this.X1 = vp7Var.c;
            this.Y1 = vp7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer B1 = eVar.getMessagesController().B1(((Long) this.c2.get(i3)).longValue());
                if ((B1 instanceof TLRPC.TL_peerChat) || (B1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(B1);
                }
            }
            for (int i4 = 0; i4 < vp7Var.h.size(); i4++) {
                Long l = (Long) vp7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer B12 = eVar.getMessagesController().B1(longValue);
                    if (((B12 instanceof TLRPC.TL_peerChat) || (B12 instanceof TLRPC.TL_peerChannel)) && ((N0 = eVar.getMessagesController().N0(Long.valueOf(-longValue))) == null || !hh2.r0(N0))) {
                        this.a2.add(B12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, kyc kycVar) {
        vp7 vp7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((vp7) arrayList.get(i2)).a == i) {
                    vp7Var = (vp7) arrayList.get(i2);
                    break;
                }
            }
        }
        vp7Var = null;
        us7 us7Var = new us7(i, (Object) eVar, (Object) kycVar, (byte) 28);
        if (vp7Var == null || !vp7Var.e()) {
            us7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = xo6.M0(2131750713, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131750711, null);
        alertDialog$Builder.g(xo6.M0(2131752532, null), new z92(kycVar, (byte) 1));
        alertDialog$Builder.j(xo6.M0(2131751521, null), new ay3(us7Var, (byte) 26));
        eVar.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        return new gw4(this);
    }

    @Override // k11
    public final CharSequence F0() {
        if (this.V1) {
            return xo6.M0(2131750551, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return xo6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        return (arrayList == null || arrayList.isEmpty()) ? xo6.M0(2131750552, null) : xo6.M0(2131750553, null);
    }

    @Override // k11
    public final void L0(i6b i6bVar) {
        uo9 uo9Var = this.m1;
        uo9Var.setOverScrollMode(2);
        uo9Var.setPadding(cn.M(6.0f), 0, cn.M(6.0f), cn.M(this.f2 != null ? 68.0f : 0.0f));
        uo9Var.setOnItemClickListener(new ep4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = xo6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.s2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.s2.b.getText());
        }
        cn.k2(G.concat(str));
    }

    public final void V0(kw4 kw4Var, boolean z) {
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = km3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        kw4Var.a(xo6.M0(z ? 2131745223 : 2131751380, null), new xn7((Object) this, (Object) kw4Var, z, (byte) 21));
        U0(true);
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                return;
            }
            View childAt = uo9Var.getChildAt(i);
            if (childAt instanceof mp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((mp5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.Z1 = cn.K2(this.W1, "✱", "*");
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
                            r0 = hh2.r0(eVar.getMessagesController().N0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = hh2.r0(eVar.getMessagesController().N0(Long.valueOf(-j)));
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
        jw4 jw4Var = new jw4(context);
        m93 m93Var = m93.h;
        jw4Var.e = new io(350L, m93Var);
        jw4Var.n = 0.0f;
        jw4Var.w = 1.0f;
        jw4Var.H = 1.0f;
        jw4Var.I = true;
        jw4Var.M = l8c.I.o();
        View view = new View(context);
        jw4Var.f = view;
        int i8 = l8c.xi;
        view.setBackground(d8c.d(0, d8c.b(l8c.v0(null, i8, false)), 8.0f));
        jw4Var.addView(view, mgf.c(-1.0f, -1));
        ShapeDrawable Z = l8c.Z(cn.M(8.0f), l8c.v0(null, i8, false));
        jw4Var.h = Z;
        jw4Var.setBackground(Z);
        Paint paint = new Paint(1);
        jw4Var.a = paint;
        int i9 = l8c.Bi;
        paint.setColor(l8c.v0(null, i9, false));
        jp jpVar = new jp(true, true, false);
        jw4Var.b = jpVar;
        jpVar.n(0.3f, 250L, m93Var);
        jpVar.setCallback(jw4Var);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        jpVar.u(l8c.v0(null, i9, false));
        jpVar.t("", true, true);
        jpVar.b = 1;
        jp jpVar2 = new jp(false, false, true);
        jw4Var.c = jpVar2;
        jpVar2.n(0.3f, 250L, m93Var);
        jpVar2.setCallback(jw4Var);
        jpVar2.w(cn.M(12.0f));
        jpVar2.x(cn.o());
        jpVar2.u(l8c.v0(null, i8, false));
        jpVar2.t("", true, true);
        jpVar2.b = 1;
        jw4Var.setWillNotDraw(false);
        this.f2 = jw4Var;
        jw4Var.setOnClickListener(new xk3(this, (byte) 21));
        this.b.addView(this.f2, mgf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        n9c.h(l8c.U6, null, view2);
        this.b.addView(this.g2, mgf.d(-1, 1.0f / cn.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.m1.setPadding(cn.M(6.0f), 0, cn.M(6.0f), cn.M(this.f2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e2 = frameLayout;
        this.b.addView(frameLayout, mgf.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        F(l8c.v0(null, l8c.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.T1;
        int size = this.c2.size();
        jw4 jw4Var = this.f2;
        if (jw4Var != null) {
            byte b = 1;
            if (this.V1) {
                jw4Var.b(xo6.M0(size > 0 ? 2131750587 : 2131750588, null), z);
            } else {
                ArrayList arrayList = this.a2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f2.b(xo6.M0(2131747393, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(xo6.V(null, null, 2131750593, fi7.O5(u24.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        this.f2.b.p = this.Y1 ? 26 : 0;
                    } else {
                        this.f2.b(size > 0 ? xo6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : xo6.M0(2131750589, null), z);
                    }
                }
            }
            jw4 jw4Var2 = this.f2;
            jp jpVar = jw4Var2.c;
            if (z) {
                jpVar.a();
                int i = jw4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = jw4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jw4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jw4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new hw4(jw4Var2, (byte) 1));
                    jw4Var2.x.addListener(new so4(jw4Var2, b));
                    y50.p(2.0f, jw4Var2.x);
                    jw4Var2.x.setDuration(200L);
                    jw4Var2.x.start();
                }
            }
            jw4Var2.y = size;
            jw4Var2.d = size != 0 ? 1.0f : 0.0f;
            jpVar.t(String.valueOf(size), z, true);
            jw4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!r1.isEmpty());
            }
        }
        mw4 mw4Var = this.h2;
        if (mw4Var != null) {
            mw4Var.a();
        }
    }

    public final void Z0() {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        kw4 kw4Var = this.s2;
        if (kw4Var == null) {
            return;
        }
        if (this.V1) {
            kw4Var.b(xo6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            kw4Var.b(xo6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.s2.a("", null);
        } else {
            boolean z = this.c2.size() >= arrayList2.size() - arrayList.size();
            this.s2.a(xo6.M0(z ? 2131751380 : 2131745223, null), new gwc((byte) 20, this, z));
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        kyc kycVar = this.v2;
        if (kycVar != null) {
            kycVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override // i01
    public final void l0() {
        super.l0();
        try {
            int v0 = l8c.v0(null, l8c.b5, false);
            if (this.I0 != v0) {
                F(v0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
