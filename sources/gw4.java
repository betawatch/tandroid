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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gw4 extends e11 {
    public static final /* synthetic */ int z2 = 0;
    public String R1;
    public int S1;
    public TL_chatlists.chatlist_ChatlistInvite T1;
    public nhc U1;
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
    public cw4 f2;
    public View g2;
    public fw4 h2;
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
    public dw4 s2;
    public int t2;
    public boolean u2;
    public ege v2;
    public int w2;
    public long x2;
    public long y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        cp7 cp7Var;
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
                if (((cp7) arrayList3.get(i2)).a == i) {
                    cp7Var = (cp7) arrayList3.get(i2);
                    break;
                }
            }
        }
        cp7Var = null;
        if (cp7Var != null) {
            this.W1 = cp7Var.b;
            this.X1 = cp7Var.c;
            this.Y1 = cp7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof TLRPC.TL_peerChat) || (C1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < cp7Var.h.size(); i4++) {
                Long l = (Long) cp7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof TLRPC.TL_peerChat) || (C12 instanceof TLRPC.TL_peerChannel)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !xg2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, ege egeVar) {
        cp7 cp7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((cp7) arrayList.get(i2)).a == i) {
                    cp7Var = (cp7) arrayList.get(i2);
                    break;
                }
            }
        }
        cp7Var = null;
        bs7 bs7Var = new bs7(i, (Object) eVar, (Object) egeVar, (byte) 28);
        if (cp7Var == null || !cp7Var.e()) {
            bs7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = oo6.M0(2131750713, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131750711, null);
        alertDialog$Builder.g(oo6.M0(2131752532, null), new r92(egeVar, (byte) 1));
        alertDialog$Builder.j(oo6.M0(2131751521, null), new tx3(bs7Var, (byte) 26));
        eVar.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        return new zv4(this);
    }

    @Override // e11
    public final CharSequence F0() {
        if (this.V1) {
            return oo6.M0(2131750551, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return oo6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        return (arrayList == null || arrayList.isEmpty()) ? oo6.M0(2131750552, null) : oo6.M0(2131750553, null);
    }

    @Override // e11
    public final void L0(c5b c5bVar) {
        pn9 pn9Var = this.m1;
        pn9Var.setOverScrollMode(2);
        pn9Var.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(this.f2 != null ? 68.0f : 0.0f));
        pn9Var.setOnItemClickListener(new to4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = oo6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.s2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.s2.b.getText());
        }
        an.k2(G.concat(str));
    }

    public final void V0(dw4 dw4Var, boolean z) {
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = cm3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        dw4Var.a(oo6.M0(z ? 2131745226 : 2131751380, null), new an7((Object) this, (Object) dw4Var, z, (byte) 21));
        U0(true);
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                return;
            }
            View childAt = pn9Var.getChildAt(i);
            if (childAt instanceof bp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((bp5) childAt).c(arrayList2.contains((Long) tag), true);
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
                            r0 = xg2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = xg2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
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
        cw4 cw4Var = new cw4(context);
        c93 c93Var = c93.h;
        cw4Var.e = new go(350L, c93Var);
        cw4Var.n = 0.0f;
        cw4Var.w = 1.0f;
        cw4Var.H = 1.0f;
        cw4Var.I = true;
        cw4Var.M = fqd.I.o();
        View view = new View(context);
        cw4Var.f = view;
        int i8 = fqd.xi;
        view.setBackground(xpd.d(0, xpd.b(fqd.v0(null, i8, false)), 8.0f));
        cw4Var.addView(view, hyg.c(-1.0f, -1));
        ShapeDrawable Z = fqd.Z(an.M(8.0f), fqd.v0(null, i8, false));
        cw4Var.h = Z;
        cw4Var.setBackground(Z);
        Paint paint = new Paint(1);
        cw4Var.a = paint;
        int i9 = fqd.Bi;
        paint.setColor(fqd.v0(null, i9, false));
        hp hpVar = new hp(true, true, false);
        cw4Var.b = hpVar;
        hpVar.n(0.3f, 250L, c93Var);
        hpVar.setCallback(cw4Var);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        hpVar.u(fqd.v0(null, i9, false));
        hpVar.t("", true, true);
        hpVar.b = 1;
        hp hpVar2 = new hp(false, false, true);
        cw4Var.c = hpVar2;
        hpVar2.n(0.3f, 250L, c93Var);
        hpVar2.setCallback(cw4Var);
        hpVar2.w(an.M(12.0f));
        hpVar2.x(an.o());
        hpVar2.u(fqd.v0(null, i8, false));
        hpVar2.t("", true, true);
        hpVar2.b = 1;
        cw4Var.setWillNotDraw(false);
        this.f2 = cw4Var;
        cw4Var.setOnClickListener(new ok3(this, (byte) 21));
        this.b.addView(this.f2, hyg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        hrd.h(fqd.U6, null, view2);
        this.b.addView(this.g2, hyg.d(-1, 1.0f / an.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.m1.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(this.f2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e2 = frameLayout;
        this.b.addView(frameLayout, hyg.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(fqd.v0(null, fqd.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.T1;
        int size = this.c2.size();
        cw4 cw4Var = this.f2;
        if (cw4Var != null) {
            byte b = 1;
            if (this.V1) {
                cw4Var.b(oo6.M0(size > 0 ? 2131750587 : 2131750588, null), z);
            } else {
                ArrayList arrayList = this.a2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f2.b(oo6.M0(2131747396, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(oo6.V(null, null, 2131750593, hh7.O5(o24.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        this.f2.b.p = this.Y1 ? 26 : 0;
                    } else {
                        this.f2.b(size > 0 ? oo6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : oo6.M0(2131750589, null), z);
                    }
                }
            }
            cw4 cw4Var2 = this.f2;
            hp hpVar = cw4Var2.c;
            if (z) {
                hpVar.a();
                int i = cw4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = cw4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        cw4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    cw4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new aw4(cw4Var2, (byte) 1));
                    cw4Var2.x.addListener(new io4(cw4Var2, b));
                    w50.p(2.0f, cw4Var2.x);
                    cw4Var2.x.setDuration(200L);
                    cw4Var2.x.start();
                }
            }
            cw4Var2.y = size;
            cw4Var2.d = size != 0 ? 1.0f : 0.0f;
            hpVar.t(String.valueOf(size), z, true);
            cw4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!r1.isEmpty());
            }
        }
        fw4 fw4Var = this.h2;
        if (fw4Var != null) {
            fw4Var.a();
        }
    }

    public final void Z0() {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        dw4 dw4Var = this.s2;
        if (dw4Var == null) {
            return;
        }
        if (this.V1) {
            dw4Var.b(oo6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            dw4Var.b(oo6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.s2.a("", null);
        } else {
            boolean z = this.c2.size() >= arrayList2.size() - arrayList.size();
            this.s2.a(oo6.M0(z ? 2131751380 : 2131745226, null), new zde((byte) 20, this, z));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        ege egeVar = this.v2;
        if (egeVar != null) {
            egeVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int v0 = fqd.v0(null, fqd.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
