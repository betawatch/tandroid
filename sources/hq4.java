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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hq4 extends lz0 {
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
    public dq4 c2;
    public View d2;
    public gq4 e2;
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
    public eq4 p2;
    public int q2;
    public boolean r2;
    public pic s2;
    public int t2;
    public long u2;
    public long v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        eg7 eg7Var;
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
        ArrayList arrayList3 = eVar.getMessagesController().G0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((eg7) arrayList3.get(i2)).a == i) {
                    eg7Var = (eg7) arrayList3.get(i2);
                    break;
                }
            }
        }
        eg7Var = null;
        if (eg7Var != null) {
            this.T1 = eg7Var.b;
            this.U1 = eg7Var.c;
            this.V1 = eg7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < eg7Var.h.size(); i4++) {
                Long l = (Long) eg7Var.h.get(i4);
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

    public static void W0(e eVar, int i, pic picVar) {
        eg7 eg7Var;
        ArrayList arrayList = eVar.getMessagesController().G0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((eg7) arrayList.get(i2)).a == i) {
                    eg7Var = (eg7) arrayList.get(i2);
                    break;
                }
            }
        }
        eg7Var = null;
        ej7 ej7Var = new ej7(i, (Object) eVar, (Object) picVar, (byte) 27);
        if (eg7Var == null || !eg7Var.e()) {
            ej7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = of6.M0(2131750747, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131750745, null);
        alertDialog$Builder.g(of6.M0(2131752562, null), new t72(picVar, (byte) 1));
        alertDialog$Builder.j(of6.M0(2131751555, null), new iw3(ej7Var, (byte) 23));
        eVar.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        return new aq4(this);
    }

    @Override // lz0
    public final CharSequence E0() {
        if (this.S1) {
            return of6.M0(2131750585, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return of6.M0(2131750588, null);
        }
        ArrayList arrayList = this.X1;
        return (arrayList == null || arrayList.isEmpty()) ? of6.M0(2131750586, null) : of6.M0(2131750587, null);
    }

    @Override // lz0
    public final void K0(osa osaVar) {
        lc9 lc9Var = this.j1;
        byte b = 2;
        lc9Var.setOverScrollMode(2);
        lc9Var.setPadding(ol.M(6.0f), 0, ol.M(6.0f), ol.M(this.c2 != null ? 68.0f : 0.0f));
        lc9Var.setOnItemClickListener(new uj4(this, b));
    }

    public final void T0(boolean z) {
        String str;
        String G = of6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.p2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.p2.b.getText());
        }
        ol.h2(G.concat(str));
    }

    public final void U0(eq4 eq4Var, boolean z) {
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
        eq4Var.a(of6.M0(z ? 2131745385 : 2131751414, null), new ce7((Object) this, (Object) eq4Var, z, (byte) 20));
        T0(true);
        while (true) {
            lc9 lc9Var = this.j1;
            if (i >= lc9Var.getChildCount()) {
                return;
            }
            View childAt = lc9Var.getChildAt(i);
            if (childAt instanceof ug5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ug5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.W1 = ol.H2(this.T1, "✱", "*");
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
        dq4 dq4Var = new dq4(context);
        j63 j63Var = j63.h;
        dq4Var.e = new tm(350L, j63Var);
        dq4Var.n = 0.0f;
        dq4Var.w = 1.0f;
        dq4Var.E = 1.0f;
        dq4Var.F = true;
        dq4Var.J = wtb.I.o();
        View view = new View(context);
        dq4Var.f = view;
        int i8 = wtb.Fi;
        view.setBackground(ntb.d(0, ntb.b(wtb.w0(null, i8, false)), 8.0f));
        dq4Var.addView(view, sye.c(-1.0f, -1));
        ShapeDrawable b0 = wtb.b0(ol.M(8.0f), wtb.w0(null, i8, false));
        dq4Var.h = b0;
        dq4Var.setBackground(b0);
        Paint paint = new Paint(1);
        dq4Var.a = paint;
        int i9 = wtb.Ji;
        paint.setColor(wtb.w0(null, i9, false));
        tn tnVar = new tn(true, true, false);
        dq4Var.b = tnVar;
        tnVar.n(0.3f, 250L, j63Var);
        tnVar.setCallback(dq4Var);
        tnVar.w(ol.M(14.0f));
        tnVar.x(ol.o());
        tnVar.u(wtb.w0(null, i9, false));
        tnVar.t("", true, true);
        tnVar.b = 1;
        tn tnVar2 = new tn(false, false, true);
        dq4Var.c = tnVar2;
        tnVar2.n(0.3f, 250L, j63Var);
        tnVar2.setCallback(dq4Var);
        tnVar2.w(ol.M(12.0f));
        tnVar2.x(ol.o());
        tnVar2.u(wtb.w0(null, i8, false));
        tnVar2.t("", true, true);
        tnVar2.b = 1;
        dq4Var.setWillNotDraw(false);
        this.c2 = dq4Var;
        dq4Var.setOnClickListener(new kj3(this, (byte) 19));
        this.b.addView(this.c2, sye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        uub.h(wtb.a7, null, view2);
        this.b.addView(this.d2, sye.d(-1, 1.0f / ol.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.j1.setPadding(ol.M(6.0f), 0, ol.M(6.0f), ol.M(this.c2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b2 = frameLayout;
        this.b.addView(frameLayout, sye.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        H(wtb.w0(null, wtb.h5, false));
        X0(false);
        this.k1.setTitle(E0());
    }

    public final void X0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        int size = this.Z1.size();
        dq4 dq4Var = this.c2;
        if (dq4Var != null) {
            if (this.S1) {
                dq4Var.b(of6.M0(size > 0 ? 2131750621 : 2131750622, null), z);
            } else {
                ArrayList arrayList = this.X1;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.c2.b(of6.M0(2131747545, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(of6.V(null, null, 2131750627, s87.B5(sx3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        this.c2.b.p = this.V1 ? 26 : 0;
                    } else {
                        this.c2.b(size > 0 ? of6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : of6.M0(2131750623, null), z);
                    }
                }
            }
            dq4 dq4Var2 = this.c2;
            tn tnVar = dq4Var2.c;
            if (z) {
                tnVar.a();
                int i = dq4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = dq4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        dq4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dq4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new bq4(dq4Var2, (byte) 1));
                    dq4Var2.x.addListener(new ei2(dq4Var2, (byte) 24));
                    z00.o(2.0f, dq4Var2.x);
                    dq4Var2.x.setDuration(200L);
                    dq4Var2.x.start();
                }
            }
            dq4Var2.y = size;
            dq4Var2.d = size != 0 ? 1.0f : 0.0f;
            tnVar.t(String.valueOf(size), z, true);
            dq4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!r1.isEmpty());
            }
        }
        gq4 gq4Var = this.e2;
        if (gq4Var != null) {
            gq4Var.a();
        }
    }

    public final void Y0() {
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        eq4 eq4Var = this.p2;
        if (eq4Var == null) {
            return;
        }
        if (this.S1) {
            eq4Var.b(of6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            eq4Var.b(of6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.p2.a("", null);
        } else {
            boolean z = this.Z1.size() >= arrayList2.size() - arrayList.size();
            this.p2.a(of6.M0(z ? 2131751414 : 2131745385, null), new wgc((byte) 20, this, z));
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        pic picVar = this.s2;
        if (picVar != null) {
            picVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            int w0 = wtb.w0(null, wtb.h5, false);
            if (this.F0 != w0) {
                H(w0);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
