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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class b36 extends ry0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public qc2 k1;
    public x26 l1;
    public TextView m1;
    public TextView n1;
    public ArrayList o1;
    public boolean p1;
    public int q1;
    public int r1;
    public TLRPC.Peer s1;
    public TLRPC.Peer t1;
    public TLRPC.InputPeer u1;
    public boolean v1;
    public boolean w1;
    public z26 x1;

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, z26 z26Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() != 1 || i == 0) {
                    B0(context, j, y1, eVar, i, peer, z26Var);
                    return;
                } else {
                    z26Var.a(pk7.u1(i3).l1(fc7.F1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                }
            }
            de deVar = new de(3, null, context);
            TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
            tLMethod_phone_getGroupCallJoinAs.peer = pk7.u1(i3).l1(j);
            deVar.setOnCancelListener(new u26(k5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallJoinAs, new x75(deVar, k5Var, z26Var, j, context, eVar, i, peer)), b));
            try {
                deVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, z26 z26Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog w33Var = new w33(eVar, arrayList, j, z26Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(w33Var);
                return;
            } else {
                w33Var.show();
                return;
            }
        }
        b36 b36Var = new b36(context, false);
        b36Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        b36Var.o1 = arrayList2;
        b36Var.x1 = z26Var;
        b36Var.r1 = i;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        b36Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) b36Var.o1.get(i3);
                    if (fc7.F1(peer2) == selfId) {
                        b36Var.t1 = peer2;
                        b36Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long F1 = fc7.F1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) b36Var.o1.get(i4);
                    if (fc7.F1(peer3) == F1) {
                        b36Var.t1 = peer3;
                        b36Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                b36Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = b36Var.h1;
            i2 = p0c.v0(null, p0c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = p0c.v0(null, p0c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            b36Var.i1 = true;
            b36Var.j1 = v0;
            b36Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        b36Var.G(i2);
        if (b36Var.r1 == 0) {
            v26 v26Var = new v26(b36Var, context);
            v26Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(v26Var);
            b36Var.N = nestedScrollView;
            viewGroup = v26Var;
        } else {
            w26 w26Var = new w26(b36Var, context);
            b36Var.b = w26Var;
            w26Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = b36Var.b;
            int i5 = b36Var.s0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = w26Var;
        }
        TLRPC.Chat M0 = pk7.u1(b36Var.a).M0(Long.valueOf(-j));
        x26 x26Var = new x26(b36Var, context);
        b36Var.l1 = x26Var;
        b36Var.getContext();
        x26Var.setLayoutManager(new cc6(b36Var.r1 == 0 ? 0 : 1, false));
        x26Var.setAdapter(new a36(b36Var, context));
        x26Var.setVerticalScrollBarEnabled(false);
        x26Var.setClipToPadding(false);
        x26Var.setEnabled(true);
        x26Var.setSelectorDrawableColor(0);
        r1c.l(x26Var, 21, p0c.u5, null);
        x26Var.setOnScrollListener(new y26(b36Var));
        x26Var.setOnItemClickListener(new l0(b36Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(x26Var, n6f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            x26Var.setSelectorDrawableColor(0);
            x26Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            fd9 fd9Var = new fd9(context);
            fd9Var.setAutoRepeat(true);
            fd9Var.f(R.raw.utyan_schedule, xw7.E1, xw7.E1, null);
            fd9Var.d();
            viewGroup.addView(fd9Var, n6f.t(xw7.p2, xw7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        b36Var.m1 = textView;
        vu8.w(textView, 1, 20.0f);
        if (i == 2) {
            r1c.X(textView, p0c.Wg, null);
        } else {
            r1c.X(textView, p0c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (bf2.W(M0)) {
                textView.setText(wi6.M0(2131744384, null));
            } else {
                textView.setText(wi6.M0(2131744381, null));
            }
            viewGroup.addView(textView, n6f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(wi6.M0(2131742859, null));
            } else if (bf2.W(M0)) {
                textView.setText(wi6.M0(2131742949, null));
            } else {
                textView.setText(wi6.M0(2131742841, null));
            }
            viewGroup.addView(textView, n6f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(b36Var.getContext());
        b36Var.n1 = textView2;
        if (i == 2) {
            r1c.X(textView2, p0c.Xg, null);
        } else {
            r1c.X(textView2, p0c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = b36Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long F12 = fc7.F1((TLRPC.Peer) b36Var.o1.get(i6));
            if (F12 < 0) {
                TLRPC.Chat M02 = pk7.u1(b36Var.a).M0(Long.valueOf(-F12));
                if (!bf2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        b36Var.n1.setMovementMethod(new xl((byte) 0));
        r1c.G(b36Var.n1, p0c.e5, null);
        byte b = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!bf2.T(M0) || M0.megagroup) {
                sb.append(wi6.M0(2131742806, null));
            } else {
                sb.append(wi6.M0(2131742931, null));
            }
            if (b36Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(wi6.M0(2131742916, null));
            } else {
                b36Var.l1.setVisibility(8);
            }
            b36Var.n1.setText(sb);
            b36Var.n1.setGravity(49);
            viewGroup.addView(b36Var.n1, n6f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = b36Var.n1;
            if (z) {
                textView3.setText(wi6.M0(2131742804, null));
            } else {
                textView3.setText(wi6.M0(2131742805, null));
            }
            b36Var.n1.setGravity((wi6.a0 ? 5 : 3) | 48);
            viewGroup.addView(b36Var.n1, n6f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(b36Var.l1, n6f.t(b36Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        qc2 qc2Var = new qc2(b36Var, context, false);
        b36Var.k1 = qc2Var;
        ((View) qc2Var.d).setOnClickListener(new sy5(b36Var, z26Var, b));
        if (b36Var.r1 == 0) {
            viewGroup.addView(qc2Var, n6f.t(-1, 50, 51, 0, 0, 0, 0));
            qc2 qc2Var2 = new qc2(b36Var, context, true);
            if (bf2.W(M0)) {
                qc2Var2.a(wi6.M0(2131742935, null), false);
            } else {
                qc2Var2.a(wi6.M0(2131742814, null), false);
            }
            ((View) qc2Var2.d).setOnClickListener(new uf5(b36Var, (byte) 16));
            viewGroup.addView(qc2Var2, n6f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(qc2Var, n6f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        b36Var.C0(M0, false);
        if (eVar == null) {
            b36Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(b36Var);
        }
    }

    public static void z0(Activity activity, long j, k5 k5Var, vm7 vm7Var) {
        int i = B1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            vm7Var.p(y1.size() == 1);
            return;
        }
        de deVar = new de(3, null, activity);
        TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
        tLMethod_phone_getGroupCallJoinAs.peer = pk7.u1(i2).l1(j);
        deVar.setOnCancelListener(new u26(k5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallJoinAs, new ku0(deVar, j, k5Var, vm7Var)), c == true ? 1 : 0));
        try {
            deVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        qc2 qc2Var = this.k1;
        if (this.r1 == 0) {
            if (bf2.W(chat)) {
                qc2Var.a(wi6.a0("VoipChannelStartVoiceChat", null, 2131742928, new Object[0]), z);
                return;
            } else {
                qc2Var.a(wi6.a0("VoipGroupStartVoiceChat", null, 2131742797, new Object[0]), z);
                return;
            }
        }
        long F1 = fc7.F1(this.s1);
        boolean D = qi3.D(F1);
        int i = this.a;
        if (D) {
            qc2Var.a(wi6.a0("VoipGroupContinueAs", null, 2131742864, moc.k(pk7.u1(i).Z1(Long.valueOf(F1)), true)), z);
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-F1));
            qc2Var.a(wi6.a0("VoipGroupContinueAs", null, 2131742864, M0 != null ? M0.title : ""), z);
        }
    }

    public final void D0() {
        x26 x26Var = this.l1;
        if (this.r1 != 0) {
            if (x26Var.getChildCount() <= 0) {
                int paddingTop = x26Var.getPaddingTop();
                this.q1 = paddingTop;
                x26Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = x26Var.getChildAt(0);
            lh9 lh9Var = (lh9) x26Var.J(childAt);
            int top = childAt.getTop() - bm.M(9.0f);
            if (top > 0 && lh9Var != null && lh9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(bm.M(19.0f) + top);
                this.n1.setTranslationY(bm.M(56.0f) + top);
                this.q1 = i;
                x26Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // ry0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            this.x1.a(inputPeer, this.o1.size() > 1, this.v1, false);
        }
    }

    @Override // ry0
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = p0c.v0(null, p0c.b5, false);
            if (!this.i1 || (drawable = this.h1) == null || v0 == this.j1) {
                return;
            }
            this.j1 = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
