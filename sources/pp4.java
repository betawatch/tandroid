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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pp4 extends zy0 {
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
    public lp4 c2;
    public View d2;
    public op4 e2;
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
    public mp4 p2;
    public int q2;
    public boolean r2;
    public shc s2;
    public int t2;
    public long u2;
    public long v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        lf7 lf7Var;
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
                if (((lf7) arrayList3.get(i2)).a == i) {
                    lf7Var = (lf7) arrayList3.get(i2);
                    break;
                }
            }
        }
        lf7Var = null;
        if (lf7Var != null) {
            this.T1 = lf7Var.b;
            this.U1 = lf7Var.c;
            this.V1 = lf7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < lf7Var.h.size(); i4++) {
                Long l = (Long) lf7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !ae2.r0(M0))) {
                        this.X1.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, shc shcVar) {
        lf7 lf7Var;
        ArrayList arrayList = eVar.getMessagesController().G0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((lf7) arrayList.get(i2)).a == i) {
                    lf7Var = (lf7) arrayList.get(i2);
                    break;
                }
            }
        }
        lf7Var = null;
        mi7 mi7Var = new mi7(i, (Object) eVar, (Object) shcVar, (byte) 27);
        if (lf7Var == null || !lf7Var.e()) {
            mi7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = ve6.M0(2131750747, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131750745, null);
        alertDialog$Builder.g(ve6.M0(2131752562, null), new g72(shcVar, (byte) 1));
        alertDialog$Builder.j(ve6.M0(2131751555, null), new pv3(mi7Var, (byte) 23));
        eVar.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        return new ip4(this);
    }

    @Override // zy0
    public final CharSequence E0() {
        if (this.S1) {
            return ve6.M0(2131750585, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return ve6.M0(2131750588, null);
        }
        ArrayList arrayList = this.X1;
        return (arrayList == null || arrayList.isEmpty()) ? ve6.M0(2131750586, null) : ve6.M0(2131750587, null);
    }

    @Override // zy0
    public final void K0(vra vraVar) {
        tb9 tb9Var = this.j1;
        byte b = 2;
        tb9Var.setOverScrollMode(2);
        tb9Var.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(this.c2 != null ? 68.0f : 0.0f));
        tb9Var.setOnItemClickListener(new bj4(this, b));
    }

    public final void T0(boolean z) {
        String str;
        String G = ve6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.p2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.p2.b.getText());
        }
        gl.h2(G.concat(str));
    }

    public final void U0(mp4 mp4Var, boolean z) {
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = bh3.n((TLRPC.Peer) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        mp4Var.a(ve6.M0(z ? 2131745390 : 2131751414, null), new kd7((Object) this, (Object) mp4Var, z, (byte) 20));
        T0(true);
        while (true) {
            tb9 tb9Var = this.j1;
            if (i >= tb9Var.getChildCount()) {
                return;
            }
            View childAt = tb9Var.getChildAt(i);
            if (childAt instanceof bg5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((bg5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.W1 = gl.H2(this.T1, "✱", "*");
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
                            r0 = ae2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = ae2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        lp4 lp4Var = new lp4(context);
        q53 q53Var = q53.h;
        lp4Var.e = new lm(350L, q53Var);
        lp4Var.n = 0.0f;
        lp4Var.w = 1.0f;
        lp4Var.E = 1.0f;
        lp4Var.F = true;
        lp4Var.J = ctb.I.o();
        View view = new View(context);
        lp4Var.f = view;
        int i8 = ctb.Fi;
        view.setBackground(usb.d(0, usb.b(ctb.w0(null, i8, false)), 8.0f));
        lp4Var.addView(view, uxe.c(-1.0f, -1));
        ShapeDrawable b0 = ctb.b0(gl.M(8.0f), ctb.w0(null, i8, false));
        lp4Var.h = b0;
        lp4Var.setBackground(b0);
        Paint paint = new Paint(1);
        lp4Var.a = paint;
        int i9 = ctb.Ji;
        paint.setColor(ctb.w0(null, i9, false));
        gn gnVar = new gn(true, true, false);
        lp4Var.b = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.setCallback(lp4Var);
        gnVar.w(gl.M(14.0f));
        gnVar.x(gl.o());
        gnVar.u(ctb.w0(null, i9, false));
        gnVar.t("", true, true);
        gnVar.b = 1;
        gn gnVar2 = new gn(false, false, true);
        lp4Var.c = gnVar2;
        gnVar2.n(0.3f, 250L, q53Var);
        gnVar2.setCallback(lp4Var);
        gnVar2.w(gl.M(12.0f));
        gnVar2.x(gl.o());
        gnVar2.u(ctb.w0(null, i8, false));
        gnVar2.t("", true, true);
        gnVar2.b = 1;
        lp4Var.setWillNotDraw(false);
        this.c2 = lp4Var;
        lp4Var.setOnClickListener(new ri3(this, (byte) 19));
        this.b.addView(this.c2, uxe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        aub.h(ctb.a7, null, view2);
        this.b.addView(this.d2, uxe.d(-1, 1.0f / gl.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.j1.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(this.c2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b2 = frameLayout;
        this.b.addView(frameLayout, uxe.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        H(ctb.w0(null, ctb.h5, false));
        X0(false);
        this.k1.setTitle(E0());
    }

    public final void X0(boolean z) {
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        int size = this.Z1.size();
        lp4 lp4Var = this.c2;
        if (lp4Var != null) {
            if (this.S1) {
                lp4Var.b(ve6.M0(size > 0 ? 2131750621 : 2131750622, null), z);
            } else {
                ArrayList arrayList = this.X1;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.c2.b(ve6.M0(2131747550, null), z);
                } else {
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(ve6.V(null, null, 2131750627, a87.A5(zw3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        this.c2.b.p = this.V1 ? 26 : 0;
                    } else {
                        this.c2.b(size > 0 ? ve6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : ve6.M0(2131750623, null), z);
                    }
                }
            }
            lp4 lp4Var2 = this.c2;
            gn gnVar = lp4Var2.c;
            if (z) {
                gnVar.a();
                int i = lp4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = lp4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        lp4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    lp4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new jp4(lp4Var2, (byte) 1));
                    lp4Var2.x.addListener(new rh2(lp4Var2, (byte) 24));
                    m00.o(2.0f, lp4Var2.x);
                    lp4Var2.x.setDuration(200L);
                    lp4Var2.x.start();
                }
            }
            lp4Var2.y = size;
            lp4Var2.d = size != 0 ? 1.0f : 0.0f;
            gnVar.t(String.valueOf(size), z, true);
            lp4Var2.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!r1.isEmpty());
            }
        }
        op4 op4Var = this.e2;
        if (op4Var != null) {
            op4Var.a();
        }
    }

    public final void Y0() {
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        mp4 mp4Var = this.p2;
        if (mp4Var == null) {
            return;
        }
        if (this.S1) {
            mp4Var.b(ve6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            mp4Var.b(ve6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.p2.a("", null);
        } else {
            boolean z = this.Z1.size() >= arrayList2.size() - arrayList.size();
            this.p2.a(ve6.M0(z ? 2131751414 : 2131745390, null), new agc((byte) 20, this, z));
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        shc shcVar = this.s2;
        if (shcVar != null) {
            shcVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override // yx0
    public final void l0() {
        super.l0();
        try {
            int w0 = ctb.w0(null, ctb.h5, false);
            if (this.F0 != w0) {
                H(w0);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
