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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class no4 extends oy0 {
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
    public jo4 g2;
    public View h2;
    public mo4 i2;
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
    public ko4 t2;
    public int u2;
    public boolean v2;
    public gfc w2;
    public int x2;
    public long y2;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        id7 id7Var;
        TLRPC.Chat M0;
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
                if (((id7) arrayList3.get(i2)).a == i) {
                    id7Var = (id7) arrayList3.get(i2);
                    break;
                }
            }
        }
        id7Var = null;
        if (id7Var != null) {
            this.X1 = id7Var.b;
            this.Y1 = id7Var.c;
            this.Z1 = id7Var.n;
            for (int i3 = 0; i3 < this.d2.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.d2.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.b2.add(y1);
                }
            }
            for (int i4 = 0; i4 < id7Var.h.size(); i4++) {
                Long l = (Long) id7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.d2.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !fd2.r0(M0))) {
                        this.b2.add(y12);
                    }
                }
            }
        }
        b1();
    }

    public static void c1(e eVar, int i, gfc gfcVar) {
        id7 id7Var;
        ArrayList arrayList = eVar.getMessagesController().G0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((id7) arrayList.get(i2)).a == i) {
                    id7Var = (id7) arrayList.get(i2);
                    break;
                }
            }
        }
        id7Var = null;
        ig7 ig7Var = new ig7(i, (Object) eVar, (Object) gfcVar, (byte) 27);
        if (id7Var == null || !id7Var.e()) {
            ig7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = sc6.M0(2131750747, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131750745, null);
        alertDialog$Builder.g(sc6.M0(2131752562, null), new l62(gfcVar, (byte) 1));
        alertDialog$Builder.j(sc6.M0(2131751555, null), new ou3(ig7Var, (byte) 23));
        eVar.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        return new go4(this);
    }

    @Override // oy0
    public final CharSequence K0() {
        if (this.W1) {
            return sc6.M0(2131750585, null);
        }
        if (this.U1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return sc6.M0(2131750588, null);
        }
        ArrayList arrayList = this.b2;
        return (arrayList == null || arrayList.isEmpty()) ? sc6.M0(2131750586, null) : sc6.M0(2131750587, null);
    }

    @Override // oy0
    public final void Q0(jpa jpaVar) {
        l99 l99Var = this.n1;
        byte b = 2;
        l99Var.setOverScrollMode(2);
        l99Var.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(this.g2 != null ? 68.0f : 0.0f));
        l99Var.setOnItemClickListener(new wh4(this, b));
    }

    public final void Z0(boolean z) {
        String str;
        String G = sc6.G(this.d2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.t2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.t2.b.getText());
        }
        gl.h2(G.concat(str));
    }

    public final void a1(ko4 ko4Var, boolean z) {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.d2;
        arrayList2.clear();
        arrayList2.addAll(this.c2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = fg3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        d1(true);
        ko4Var.a(sc6.M0(z ? 2131745390 : 2131751414, null), new hb7((Object) this, (Object) ko4Var, z, (byte) 20));
        Z0(true);
        while (true) {
            l99 l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                return;
            }
            View childAt = l99Var.getChildAt(i);
            if (childAt instanceof zd5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((zd5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.a2 = gl.H2(this.X1, "✱", "*");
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
                            r0 = fd2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = fd2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        jo4 jo4Var = new jo4(context);
        t43 t43Var = t43.h;
        jo4Var.e = new lm(350L, t43Var);
        jo4Var.n = 0.0f;
        jo4Var.w = 1.0f;
        jo4Var.E = 1.0f;
        jo4Var.F = true;
        jo4Var.J = pqb.I.o();
        View view = new View(context);
        jo4Var.f = view;
        int i8 = pqb.Fi;
        view.setBackground(gqb.d(0, gqb.b(pqb.w0(null, i8, false)), 8.0f));
        jo4Var.addView(view, que.c(-1.0f, -1));
        ShapeDrawable b0 = pqb.b0(gl.M(8.0f), pqb.w0(null, i8, false));
        jo4Var.h = b0;
        jo4Var.setBackground(b0);
        Paint paint = new Paint(1);
        jo4Var.a = paint;
        int i9 = pqb.Ji;
        paint.setColor(pqb.w0(null, i9, false));
        gn gnVar = new gn(true, true, false);
        jo4Var.b = gnVar;
        gnVar.n(0.3f, 250L, t43Var);
        gnVar.setCallback(jo4Var);
        gnVar.w(gl.M(14.0f));
        gnVar.x(gl.o());
        gnVar.u(pqb.w0(null, i9, false));
        gnVar.t("", true, true);
        gnVar.b = 1;
        gn gnVar2 = new gn(false, false, true);
        jo4Var.c = gnVar2;
        gnVar2.n(0.3f, 250L, t43Var);
        gnVar2.setCallback(jo4Var);
        gnVar2.w(gl.M(12.0f));
        gnVar2.x(gl.o());
        gnVar2.u(pqb.w0(null, i8, false));
        gnVar2.t("", true, true);
        gnVar2.b = 1;
        jo4Var.setWillNotDraw(false);
        this.g2 = jo4Var;
        jo4Var.setOnClickListener(new vh3(this, (byte) 19));
        this.b.addView(this.g2, que.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.h2 = view2;
        nrb.h(pqb.a7, null, view2);
        this.b.addView(this.h2, que.d(-1, 1.0f / gl.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.n1.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(this.g2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f2 = frameLayout;
        this.b.addView(frameLayout, que.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        K(pqb.w0(null, pqb.h5, false));
        d1(false);
        this.o1.setTitle(K0());
    }

    public final void d1(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.U1;
        int size = this.d2.size();
        jo4 jo4Var = this.g2;
        if (jo4Var != null) {
            if (this.W1) {
                jo4Var.b(sc6.M0(size > 0 ? 2131750621 : 2131750622, null), z);
            } else {
                ArrayList arrayList = this.b2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.g2.b(sc6.M0(2131747550, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.g2.b(sc6.V(null, null, 2131750627, y57.A5(yv3.m(this.X1, this.g2.b.a.getFontMetricsInt(), false, null, 0), this.Y1, this.g2.b.a.getFontMetricsInt(), false)), z);
                        this.g2.b.p = this.Z1 ? 26 : 0;
                    } else {
                        this.g2.b(size > 0 ? sc6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : sc6.M0(2131750623, null), z);
                    }
                }
            }
            jo4 jo4Var2 = this.g2;
            gn gnVar = jo4Var2.c;
            if (z) {
                gnVar.a();
                int i = jo4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = jo4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jo4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jo4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new ho4(jo4Var2, (byte) 1));
                    jo4Var2.x.addListener(new ln2(jo4Var2, (byte) 22));
                    b00.o(2.0f, jo4Var2.x);
                    jo4Var2.x.setDuration(200L);
                    jo4Var2.x.start();
                }
            }
            jo4Var2.y = size;
            jo4Var2.d = size != 0 ? 1.0f : 0.0f;
            gnVar.t(String.valueOf(size), z, true);
            jo4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.g2.setEnabled(!r1.isEmpty());
            }
        }
        mo4 mo4Var = this.i2;
        if (mo4Var != null) {
            mo4Var.a();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        if (this.u2 >= 0) {
            this.r1.getConnectionsManager().cancelRequest(this.u2, true);
        }
        gfc gfcVar = this.w2;
        if (gfcVar != null) {
            gfcVar.a(Boolean.valueOf(this.v2));
            this.w2 = null;
        }
    }

    public final void e1() {
        ArrayList arrayList = this.c2;
        ArrayList arrayList2 = this.b2;
        ko4 ko4Var = this.t2;
        if (ko4Var == null) {
            return;
        }
        if (this.W1) {
            ko4Var.b(sc6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            ko4Var.b(sc6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.t2.a("", null);
        } else {
            boolean z = this.d2.size() >= arrayList2.size() - arrayList.size();
            this.t2.a(sc6.M0(z ? 2131751414 : 2131745390, null), new odc((byte) 20, this, z));
        }
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        try {
            int w0 = pqb.w0(null, pqb.h5, false);
            if (this.H0 != w0) {
                K(w0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
