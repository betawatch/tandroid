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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tq4 extends rz0 {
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
    public pq4 c2;
    public View d2;
    public sq4 e2;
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
    public qq4 p2;
    public int q2;
    public boolean r2;
    public mkc s2;
    public int t2;
    public long u2;
    public long v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        wg7 wg7Var;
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
                if (((wg7) arrayList3.get(i2)).a == i) {
                    wg7Var = (wg7) arrayList3.get(i2);
                    break;
                }
            }
        }
        wg7Var = null;
        if (wg7Var != null) {
            this.T1 = wg7Var.b;
            this.U1 = wg7Var.c;
            this.V1 = wg7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < wg7Var.h.size(); i4++) {
                Long l = (Long) wg7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !se2.r0(M0))) {
                        this.X1.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, mkc mkcVar) {
        wg7 wg7Var;
        ArrayList arrayList = eVar.getMessagesController().I0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((wg7) arrayList.get(i2)).a == i) {
                    wg7Var = (wg7) arrayList.get(i2);
                    break;
                }
            }
        }
        wg7Var = null;
        wj7 wj7Var = new wj7(i, (Object) eVar, (Object) mkcVar, (byte) 27);
        if (wg7Var == null || !wg7Var.e()) {
            wj7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = fg6.M0(2131750748, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131750746, null);
        alertDialog$Builder.g(fg6.M0(2131752563, null), new y72(mkcVar, (byte) 1));
        alertDialog$Builder.j(fg6.M0(2131751556, null), new ow3(wj7Var, (byte) 23));
        eVar.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        return new mq4(this);
    }

    @Override // rz0
    public final CharSequence E0() {
        if (this.S1) {
            return fg6.M0(2131750586, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return fg6.M0(2131750589, null);
        }
        ArrayList arrayList = this.X1;
        return (arrayList == null || arrayList.isEmpty()) ? fg6.M0(2131750587, null) : fg6.M0(2131750588, null);
    }

    @Override // rz0
    public final void K0(kua kuaVar) {
        ce9 ce9Var = this.j1;
        byte b = 2;
        ce9Var.setOverScrollMode(2);
        ce9Var.setPadding(ul.M(6.0f), 0, ul.M(6.0f), ul.M(this.c2 != null ? 68.0f : 0.0f));
        ce9Var.setOnItemClickListener(new hk4(this, b));
    }

    public final void T0(boolean z) {
        String str;
        String G = fg6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.p2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.p2.b.getText());
        }
        ul.i2(G.concat(str));
    }

    public final void U0(qq4 qq4Var, boolean z) {
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = ai3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        qq4Var.a(fg6.M0(z ? 2131745343 : 2131751415, null), new we7((Object) this, (Object) qq4Var, z, (byte) 20));
        T0(true);
        while (true) {
            ce9 ce9Var = this.j1;
            if (i >= ce9Var.getChildCount()) {
                return;
            }
            View childAt = ce9Var.getChildAt(i);
            if (childAt instanceof jh5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((jh5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.W1 = ul.I2(this.T1, "✱", "*");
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
                            r0 = se2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = se2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        pq4 pq4Var = new pq4(context);
        n63 n63Var = n63.h;
        pq4Var.e = new zm(350L, n63Var);
        pq4Var.n = 0.0f;
        pq4Var.w = 1.0f;
        pq4Var.E = 1.0f;
        pq4Var.F = true;
        pq4Var.J = svb.I.o();
        View view = new View(context);
        pq4Var.f = view;
        int i8 = svb.Di;
        view.setBackground(jvb.d(0, jvb.b(svb.x0(null, i8, false)), 8.0f));
        pq4Var.addView(view, n0f.c(-1.0f, -1));
        ShapeDrawable b0 = svb.b0(ul.M(8.0f), svb.x0(null, i8, false));
        pq4Var.h = b0;
        pq4Var.setBackground(b0);
        Paint paint = new Paint(1);
        pq4Var.a = paint;
        int i9 = svb.Hi;
        paint.setColor(svb.x0(null, i9, false));
        zn znVar = new zn(true, true, false);
        pq4Var.b = znVar;
        znVar.n(0.3f, 250L, n63Var);
        znVar.setCallback(pq4Var);
        znVar.w(ul.M(14.0f));
        znVar.x(ul.o());
        znVar.u(svb.x0(null, i9, false));
        znVar.t("", true, true);
        znVar.b = 1;
        zn znVar2 = new zn(false, false, true);
        pq4Var.c = znVar2;
        znVar2.n(0.3f, 250L, n63Var);
        znVar2.setCallback(pq4Var);
        znVar2.w(ul.M(12.0f));
        znVar2.x(ul.o());
        znVar2.u(svb.x0(null, i8, false));
        znVar2.t("", true, true);
        znVar2.b = 1;
        pq4Var.setWillNotDraw(false);
        this.c2 = pq4Var;
        pq4Var.setOnClickListener(new qj3(this, (byte) 19));
        this.b.addView(this.c2, n0f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        qwb.h(svb.a7, null, view2);
        this.b.addView(this.d2, n0f.d(-1, 1.0f / ul.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.j1.setPadding(ul.M(6.0f), 0, ul.M(6.0f), ul.M(this.c2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b2 = frameLayout;
        this.b.addView(frameLayout, n0f.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        G(svb.x0(null, svb.h5, false));
        X0(false);
        this.k1.setTitle(E0());
    }

    public final void X0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        int size = this.Z1.size();
        pq4 pq4Var = this.c2;
        if (pq4Var != null) {
            if (this.S1) {
                pq4Var.b(fg6.M0(size > 0 ? 2131750622 : 2131750623, null), z);
            } else {
                ArrayList arrayList = this.X1;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.c2.b(fg6.M0(2131747506, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(fg6.V(null, null, 2131750628, k97.C5(yx3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        this.c2.b.p = this.V1 ? 26 : 0;
                    } else {
                        this.c2.b(size > 0 ? fg6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : fg6.M0(2131750624, null), z);
                    }
                }
            }
            pq4 pq4Var2 = this.c2;
            zn znVar = pq4Var2.c;
            if (z) {
                znVar.a();
                int i = pq4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = pq4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        pq4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    pq4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new nq4(pq4Var2, (byte) 1));
                    pq4Var2.x.addListener(new ji2(pq4Var2, (byte) 28));
                    f10.o(2.0f, pq4Var2.x);
                    pq4Var2.x.setDuration(200L);
                    pq4Var2.x.start();
                }
            }
            pq4Var2.y = size;
            pq4Var2.d = size != 0 ? 1.0f : 0.0f;
            znVar.t(String.valueOf(size), z, true);
            pq4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!r1.isEmpty());
            }
        }
        sq4 sq4Var = this.e2;
        if (sq4Var != null) {
            sq4Var.a();
        }
    }

    public final void Y0() {
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        qq4 qq4Var = this.p2;
        if (qq4Var == null) {
            return;
        }
        if (this.S1) {
            qq4Var.b(fg6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            qq4Var.b(fg6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.p2.a("", null);
        } else {
            boolean z = this.Z1.size() >= arrayList2.size() - arrayList.size();
            this.p2.a(fg6.M0(z ? 2131751415 : 2131745343, null), new tic((byte) 20, this, z));
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        mkc mkcVar = this.s2;
        if (mkcVar != null) {
            mkcVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            int x0 = svb.x0(null, svb.h5, false);
            if (this.F0 != x0) {
                G(x0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
