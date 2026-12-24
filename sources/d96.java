// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallJoinAs;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d96 extends i01 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public b96 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ve2 n1;
    public z86 o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public TLRPC.Peer v1;
    public TLRPC.Peer w1;
    public TLRPC.InputPeer x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, b96 b96Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    B0(context, j, B1, eVar, i, peer, b96Var);
                    return;
                } else {
                    b96Var.a(pq7.v1(i3).m1(fi7.F1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                }
            }
            ef efVar = new ef(3, null, context);
            TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
            tLMethod_phone_getGroupCallJoinAs.peer = pq7.v1(i3).m1(j);
            efVar.setOnCancelListener(new w86(k5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallJoinAs, new md5(efVar, k5Var, b96Var, j, context, eVar, i, peer)), b));
            try {
                efVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, b96 b96Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog h63Var = new h63(eVar, arrayList, j, b96Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(h63Var);
                return;
            } else {
                h63Var.show();
                return;
            }
        }
        d96 d96Var = new d96(context, false);
        d96Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        d96Var.r1 = arrayList2;
        d96Var.A1 = b96Var;
        d96Var.u1 = i;
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        d96Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) d96Var.r1.get(i3);
                    if (fi7.F1(peer2) == selfId) {
                        d96Var.w1 = peer2;
                        d96Var.v1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long F1 = fi7.F1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) d96Var.r1.get(i4);
                    if (fi7.F1(peer3) == F1) {
                        d96Var.w1 = peer3;
                        d96Var.v1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                d96Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = d96Var.k1;
            i2 = l8c.v0(null, l8c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = l8c.v0(null, l8c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            d96Var.l1 = true;
            d96Var.m1 = v0;
            d96Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        d96Var.F(i2);
        if (d96Var.u1 == 0) {
            x86 x86Var = new x86(d96Var, context);
            x86Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(x86Var);
            d96Var.Q = nestedScrollView;
            viewGroup = x86Var;
        } else {
            y86 y86Var = new y86(d96Var, context);
            d96Var.b = y86Var;
            y86Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = d96Var.b;
            int i5 = d96Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = y86Var;
        }
        TLRPC.Chat N0 = pq7.v1(d96Var.a).N0(Long.valueOf(-j));
        z86 z86Var = new z86(d96Var, context);
        d96Var.o1 = z86Var;
        d96Var.getContext();
        z86Var.setLayoutManager(new di6(d96Var.u1 == 0 ? 0 : 1, false));
        z86Var.setAdapter(new c96(d96Var, context));
        z86Var.setVerticalScrollBarEnabled(false);
        z86Var.setClipToPadding(false);
        z86Var.setEnabled(true);
        z86Var.setSelectorDrawableColor(0);
        n9c.l(z86Var, 21, l8c.u5, null);
        z86Var.setOnScrollListener(new a96(d96Var));
        z86Var.setOnItemClickListener(new k0(d96Var, N0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(z86Var, mgf.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            z86Var.setSelectorDrawableColor(0);
            z86Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            yj9 yj9Var = new yj9(context);
            yj9Var.setAutoRepeat(true);
            yj9Var.f(R.raw.utyan_schedule, j38.E1, j38.E1, null);
            yj9Var.d();
            viewGroup.addView(yj9Var, mgf.t(j38.p2, j38.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        d96Var.p1 = textView;
        j19.w(textView, 1, 20.0f);
        if (i == 2) {
            n9c.X(textView, l8c.Wg, null);
        } else {
            n9c.X(textView, l8c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (hh2.W(N0)) {
                textView.setText(xo6.M0(2131744353, null));
            } else {
                textView.setText(xo6.M0(2131744350, null));
            }
            viewGroup.addView(textView, mgf.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(xo6.M0(2131742828, null));
            } else if (hh2.W(N0)) {
                textView.setText(xo6.M0(2131742918, null));
            } else {
                textView.setText(xo6.M0(2131742810, null));
            }
            viewGroup.addView(textView, mgf.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(d96Var.getContext());
        d96Var.q1 = textView2;
        if (i == 2) {
            n9c.X(textView2, l8c.Xg, null);
        } else {
            n9c.X(textView2, l8c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = d96Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long F12 = fi7.F1((TLRPC.Peer) d96Var.r1.get(i6));
            if (F12 < 0) {
                TLRPC.Chat N02 = pq7.v1(d96Var.a).N0(Long.valueOf(-F12));
                if (!hh2.T(N02) || N02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        d96Var.q1.setMovementMethod(new ym((byte) 0));
        n9c.G(d96Var.q1, l8c.e5, null);
        byte b = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!hh2.T(N0) || N0.megagroup) {
                sb.append(xo6.M0(2131742775, null));
            } else {
                sb.append(xo6.M0(2131742900, null));
            }
            if (d96Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(xo6.M0(2131742885, null));
            } else {
                d96Var.o1.setVisibility(8);
            }
            d96Var.q1.setText(sb);
            d96Var.q1.setGravity(49);
            viewGroup.addView(d96Var.q1, mgf.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = d96Var.q1;
            if (z) {
                textView3.setText(xo6.M0(2131742773, null));
            } else {
                textView3.setText(xo6.M0(2131742774, null));
            }
            d96Var.q1.setGravity((xo6.a0 ? 5 : 3) | 48);
            viewGroup.addView(d96Var.q1, mgf.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(d96Var.o1, mgf.t(d96Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ve2 ve2Var = new ve2(d96Var, context, false);
        d96Var.n1 = ve2Var;
        ((View) ve2Var.d).setOnClickListener(new r46(d96Var, b96Var, b));
        if (d96Var.u1 == 0) {
            viewGroup.addView(ve2Var, mgf.t(-1, 50, 51, 0, 0, 0, 0));
            ve2 ve2Var2 = new ve2(d96Var, context, true);
            if (hh2.W(N0)) {
                ve2Var2.a(xo6.M0(2131742904, null), false);
            } else {
                ve2Var2.a(xo6.M0(2131742783, null), false);
            }
            ((View) ve2Var2.d).setOnClickListener(new e95(d96Var, (byte) 17));
            viewGroup.addView(ve2Var2, mgf.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(ve2Var, mgf.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        d96Var.C0(N0, false);
        if (eVar == null) {
            d96Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(d96Var);
        }
    }

    public static void z0(Activity activity, long j, k5 k5Var, vs7 vs7Var) {
        int i = E1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            vs7Var.p(B1.size() == 1);
            return;
        }
        ef efVar = new ef(3, null, activity);
        TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
        tLMethod_phone_getGroupCallJoinAs.peer = pq7.v1(i2).m1(j);
        efVar.setOnCancelListener(new w86(k5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallJoinAs, new bw0(efVar, j, k5Var, vs7Var)), c == true ? 1 : 0));
        try {
            efVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        ve2 ve2Var = this.n1;
        if (this.u1 == 0) {
            if (hh2.W(chat)) {
                ve2Var.a(xo6.a0("VoipChannelStartVoiceChat", null, 2131742897, new Object[0]), z);
                return;
            } else {
                ve2Var.a(xo6.a0("VoipGroupStartVoiceChat", null, 2131742766, new Object[0]), z);
                return;
            }
        }
        long F1 = fi7.F1(this.v1);
        boolean D = km3.D(F1);
        int i = this.a;
        if (D) {
            ve2Var.a(xo6.a0("VoipGroupContinueAs", null, 2131742833, uwc.k(pq7.v1(i).a2(Long.valueOf(F1)), true)), z);
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-F1));
            ve2Var.a(xo6.a0("VoipGroupContinueAs", null, 2131742833, N0 != null ? N0.title : ""), z);
        }
    }

    @Override // i01
    public final void D() {
        super.D();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            this.A1.a(inputPeer, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void D0() {
        z86 z86Var = this.o1;
        if (this.u1 != 0) {
            if (z86Var.getChildCount() <= 0) {
                int paddingTop = z86Var.getPaddingTop();
                this.t1 = paddingTop;
                z86Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = z86Var.getChildAt(0);
            eo9 eo9Var = (eo9) z86Var.J(childAt);
            int top = childAt.getTop() - cn.M(9.0f);
            if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(cn.M(19.0f) + top);
                this.q1.setTranslationY(cn.M(56.0f) + top);
                this.t1 = i;
                z86Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // i01
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = l8c.v0(null, l8c.b5, false);
            if (!this.l1 || (drawable = this.k1) == null || v0 == this.m1) {
                return;
            }
            this.m1 = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
