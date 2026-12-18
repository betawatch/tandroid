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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jv4 extends k01 {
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
    public fv4 f2;
    public View g2;
    public iv4 h2;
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
    public gv4 s2;
    public int t2;
    public boolean u2;
    public yvc v2;
    public int w2;
    public long x2;
    public long y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ko7 ko7Var;
        TLRPC.Chat M0;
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
                if (((ko7) arrayList3.get(i2)).a == i) {
                    ko7Var = (ko7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ko7Var = null;
        if (ko7Var != null) {
            this.W1 = ko7Var.b;
            this.X1 = ko7Var.c;
            this.Y1 = ko7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.c2.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(y1);
                }
            }
            for (int i4 = 0; i4 < ko7Var.h.size(); i4++) {
                Long l = (Long) ko7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !dg2.r0(M0))) {
                        this.a2.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, yvc yvcVar) {
        ko7 ko7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ko7) arrayList.get(i2)).a == i) {
                    ko7Var = (ko7) arrayList.get(i2);
                    break;
                }
            }
        }
        ko7Var = null;
        ir7 ir7Var = new ir7(i, (Object) eVar, (Object) yvcVar, (byte) 27);
        if (ko7Var == null || !ko7Var.e()) {
            ir7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = on6.M0(2131750749, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131750747, null);
        alertDialog$Builder.g(on6.M0(2131752564, null), new c92(yvcVar, (byte) 1));
        alertDialog$Builder.j(on6.M0(2131751557, null), new b04(ir7Var, (byte) 23));
        eVar.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        return new cv4(this);
    }

    @Override // k01
    public final CharSequence E0() {
        if (this.V1) {
            return on6.M0(2131750587, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return on6.M0(2131750590, null);
        }
        ArrayList arrayList = this.a2;
        return (arrayList == null || arrayList.isEmpty()) ? on6.M0(2131750588, null) : on6.M0(2131750589, null);
    }

    @Override // k01
    public final void K0(l4b l4bVar) {
        bn9 bn9Var = this.m1;
        byte b = 2;
        bn9Var.setOverScrollMode(2);
        bn9Var.setPadding(cm.M(6.0f), 0, cm.M(6.0f), cm.M(this.f2 != null ? 68.0f : 0.0f));
        bn9Var.setOnItemClickListener(new qo4(this, b));
    }

    public final void T0(boolean z) {
        String str;
        String G = on6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.s2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.s2.b.getText());
        }
        cm.j2(G.concat(str));
    }

    public final void U0(gv4 gv4Var, boolean z) {
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = gl3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        gv4Var.a(on6.M0(z ? 2131745268 : 2131751416, null), new hm7((Object) this, (Object) gv4Var, z, (byte) 21));
        T0(true);
        while (true) {
            bn9 bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                return;
            }
            View childAt = bn9Var.getChildAt(i);
            if (childAt instanceof fo5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((fo5) childAt).c(arrayList2.contains((Long) tag), true);
                }
            }
            i++;
        }
    }

    public final void V0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.d2;
        this.Z1 = cm.J2(this.W1, "✱", "*");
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
                            r0 = dg2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = dg2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        fv4 fv4Var = new fv4(context);
        i83 i83Var = i83.h;
        fv4Var.e = new hn(350L, i83Var);
        fv4Var.n = 0.0f;
        fv4Var.w = 1.0f;
        fv4Var.H = 1.0f;
        fv4Var.I = true;
        fv4Var.M = j6c.I.o();
        View view = new View(context);
        fv4Var.f = view;
        int i8 = j6c.xi;
        view.setBackground(b6c.d(0, b6c.b(j6c.v0(null, i8, false)), 8.0f));
        fv4Var.addView(view, zdf.c(-1.0f, -1));
        ShapeDrawable Y = j6c.Y(cm.M(8.0f), j6c.v0(null, i8, false));
        fv4Var.h = Y;
        fv4Var.setBackground(Y);
        Paint paint = new Paint(1);
        fv4Var.a = paint;
        int i9 = j6c.Bi;
        paint.setColor(j6c.v0(null, i9, false));
        jo joVar = new jo(true, true, false);
        fv4Var.b = joVar;
        joVar.n(0.3f, 250L, i83Var);
        joVar.setCallback(fv4Var);
        joVar.w(cm.M(14.0f));
        joVar.x(cm.o());
        joVar.u(j6c.v0(null, i9, false));
        joVar.t("", true, true);
        joVar.b = 1;
        jo joVar2 = new jo(false, false, true);
        fv4Var.c = joVar2;
        joVar2.n(0.3f, 250L, i83Var);
        joVar2.setCallback(fv4Var);
        joVar2.w(cm.M(12.0f));
        joVar2.x(cm.o());
        joVar2.u(j6c.v0(null, i8, false));
        joVar2.t("", true, true);
        joVar2.b = 1;
        fv4Var.setWillNotDraw(false);
        this.f2 = fv4Var;
        fv4Var.setOnClickListener(new kk3(this, (byte) 20));
        this.b.addView(this.f2, zdf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        m7c.h(j6c.U6, null, view2);
        this.b.addView(this.g2, zdf.d(-1, 1.0f / cm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.m1.setPadding(cm.M(6.0f), 0, cm.M(6.0f), cm.M(this.f2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e2 = frameLayout;
        this.b.addView(frameLayout, zdf.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(j6c.v0(null, j6c.b5, false));
        X0(false);
        this.n1.setTitle(E0());
    }

    public final void X0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.T1;
        int size = this.c2.size();
        fv4 fv4Var = this.f2;
        if (fv4Var != null) {
            if (this.V1) {
                fv4Var.b(on6.M0(size > 0 ? 2131750623 : 2131750624, null), z);
            } else {
                ArrayList arrayList = this.a2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f2.b(on6.M0(2131747437, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(on6.V(null, null, 2131750629, ug7.H5(m14.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        this.f2.b.p = this.Y1 ? 26 : 0;
                    } else {
                        this.f2.b(size > 0 ? on6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : on6.M0(2131750625, null), z);
                    }
                }
            }
            fv4 fv4Var2 = this.f2;
            jo joVar = fv4Var2.c;
            if (z) {
                joVar.a();
                int i = fv4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = fv4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fv4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fv4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new dv4(fv4Var2, (byte) 1));
                    fv4Var2.x.addListener(new bk2(fv4Var2, (byte) 29));
                    y40.p(2.0f, fv4Var2.x);
                    fv4Var2.x.setDuration(200L);
                    fv4Var2.x.start();
                }
            }
            fv4Var2.y = size;
            fv4Var2.d = size != 0 ? 1.0f : 0.0f;
            joVar.t(String.valueOf(size), z, true);
            fv4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!r1.isEmpty());
            }
        }
        iv4 iv4Var = this.h2;
        if (iv4Var != null) {
            iv4Var.a();
        }
    }

    public final void Y0() {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        gv4 gv4Var = this.s2;
        if (gv4Var == null) {
            return;
        }
        if (this.V1) {
            gv4Var.b(on6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            gv4Var.b(on6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.s2.a("", null);
        } else {
            boolean z = this.c2.size() >= arrayList2.size() - arrayList.size();
            this.s2.a(on6.M0(z ? 2131751416 : 2131745268, null), new ytc((byte) 20, this, z));
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        yvc yvcVar = this.v2;
        if (yvcVar != null) {
            yvcVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        try {
            int v0 = j6c.v0(null, j6c.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
