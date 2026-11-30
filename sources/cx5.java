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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cx5 extends nx0 {
    public static ArrayList C1;
    public static long D1;
    public static long E1;
    public static int F1;
    public boolean A1;
    public ax5 B1;
    public Drawable l1;
    public boolean m1;
    public int n1;
    public wa2 o1;
    public yw5 p1;
    public TextView q1;
    public TextView r1;
    public ArrayList s1;
    public boolean t1;
    public int u1;
    public int v1;
    public TLRPC.Peer w1;
    public TLRPC.Peer x1;
    public TLRPC.InputPeer y1;
    public boolean z1;

    public static void E0(Activity activity, long j, k5 k5Var, jg7 jg7Var) {
        int i = F1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 240000) {
            jg7Var.A(C1.size() == 1);
            return;
        }
        hd hdVar = new hd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ce7.s1(i2).j1(j);
        hdVar.setOnCancelListener(new uw5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new ft0(hdVar, j, k5Var, jg7Var)), c == true ? 1 : 0));
        try {
            hdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void F0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, ax5 ax5Var) {
        if (context != null) {
            int i2 = F1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 300000) {
                if (C1.size() != 1 || i == 0) {
                    G0(context, j, C1, eVar, i, peer, ax5Var);
                    return;
                } else {
                    ax5Var.a(ce7.s1(i3).j1(y57.B1((TLRPC.Peer) C1.get(0))), false, false, false);
                    return;
                }
            }
            hd hdVar = new hd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ce7.s1(i3).j1(j);
            hdVar.setOnCancelListener(new uw5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new n25(hdVar, k5Var, ax5Var, j, context, eVar, i, peer)), b));
            try {
                hdVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void G0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, ax5 ax5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog q13Var = new q13(eVar, arrayList, j, ax5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(q13Var);
                return;
            } else {
                q13Var.show();
                return;
            }
        }
        byte b = 0;
        cx5 cx5Var = new cx5(context, false);
        cx5Var.w0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        cx5Var.s1 = arrayList2;
        cx5Var.B1 = ax5Var;
        cx5Var.v1 = i;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        cx5Var.l1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) cx5Var.s1.get(i3);
                    if (y57.B1(peer2) == selfId) {
                        cx5Var.x1 = peer2;
                        cx5Var.w1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B1 = y57.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) cx5Var.s1.get(i4);
                    if (y57.B1(peer3) == B1) {
                        cx5Var.x1 = peer3;
                        cx5Var.w1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                cx5Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = cx5Var.l1;
            i2 = pqb.w0(null, pqb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = pqb.w0(null, pqb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            cx5Var.m1 = true;
            cx5Var.n1 = w0;
            cx5Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        cx5Var.K(i2);
        if (cx5Var.v1 == 0) {
            ww5 ww5Var = new ww5(cx5Var, context);
            ww5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(ww5Var);
            cx5Var.O = nestedScrollView;
            viewGroup = ww5Var;
        } else {
            xw5 xw5Var = new xw5(cx5Var, context);
            cx5Var.b = xw5Var;
            xw5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = cx5Var.b;
            int i5 = cx5Var.u0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = xw5Var;
        }
        TLRPC.Chat M0 = ce7.s1(cx5Var.a).M0(Long.valueOf(-j));
        yw5 yw5Var = new yw5(cx5Var, context);
        cx5Var.p1 = yw5Var;
        cx5Var.getContext();
        yw5Var.setLayoutManager(new a66(cx5Var.v1 == 0 ? 0 : 1, false));
        yw5Var.setAdapter(new bx5(cx5Var, context));
        yw5Var.setVerticalScrollBarEnabled(false);
        yw5Var.setClipToPadding(false);
        yw5Var.setEnabled(true);
        yw5Var.setSelectorDrawableColor(0);
        nrb.l(yw5Var, 21, pqb.A5, null);
        yw5Var.setOnScrollListener(new zw5(cx5Var));
        yw5Var.setOnItemClickListener(new l0(cx5Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(yw5Var, que.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            yw5Var.setSelectorDrawableColor(0);
            yw5Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            m49 m49Var = new m49(context);
            m49Var.setAutoRepeat(true);
            m49Var.f(R.raw.utyan_schedule, ep7.E1, ep7.E1, null);
            m49Var.d();
            viewGroup.addView(m49Var, que.t(ep7.p2, ep7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        cx5Var.q1 = textView;
        km8.v(textView, 1, 20.0f);
        if (i == 2) {
            nrb.X(textView, pqb.eh, null);
        } else {
            nrb.X(textView, pqb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (fd2.W(M0)) {
                textView.setText(sc6.M0(2131744552, null));
            } else {
                textView.setText(sc6.M0(2131744549, null));
            }
            viewGroup.addView(textView, que.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(sc6.M0(2131743030, null));
            } else if (fd2.W(M0)) {
                textView.setText(sc6.M0(2131743120, null));
            } else {
                textView.setText(sc6.M0(2131743012, null));
            }
            viewGroup.addView(textView, que.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(cx5Var.getContext());
        cx5Var.r1 = textView2;
        if (i == 2) {
            nrb.X(textView2, pqb.fh, null);
        } else {
            nrb.X(textView2, pqb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = cx5Var.s1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B12 = y57.B1((TLRPC.Peer) cx5Var.s1.get(i6));
            if (B12 < 0) {
                TLRPC.Chat M02 = ce7.s1(cx5Var.a).M0(Long.valueOf(-B12));
                if (!fd2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        cx5Var.r1.setMovementMethod(new cl((byte) 0));
        nrb.G(cx5Var.r1, pqb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!fd2.T(M0) || M0.megagroup) {
                sb.append(sc6.M0(2131742977, null));
            } else {
                sb.append(sc6.M0(2131743102, null));
            }
            if (cx5Var.s1.size() > 1) {
                sb.append("\n\n");
                sb.append(sc6.M0(2131743087, null));
            } else {
                cx5Var.p1.setVisibility(8);
            }
            cx5Var.r1.setText(sb);
            cx5Var.r1.setGravity(49);
            viewGroup.addView(cx5Var.r1, que.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = cx5Var.r1;
            if (z) {
                textView3.setText(sc6.M0(2131742975, null));
            } else {
                textView3.setText(sc6.M0(2131742976, null));
            }
            cx5Var.r1.setGravity((sc6.a0 ? 5 : 3) | 48);
            viewGroup.addView(cx5Var.r1, que.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(cx5Var.p1, que.t(cx5Var.s1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        wa2 wa2Var = new wa2(cx5Var, context, false);
        cx5Var.o1 = wa2Var;
        ((View) wa2Var.d).setOnClickListener(new vw5(cx5Var, ax5Var, b));
        if (cx5Var.v1 == 0) {
            viewGroup.addView(wa2Var, que.t(-1, 50, 51, 0, 0, 0, 0));
            wa2 wa2Var2 = new wa2(cx5Var, context, true);
            if (fd2.W(M0)) {
                wa2Var2.a(sc6.M0(2131743106, null), false);
            } else {
                wa2Var2.a(sc6.M0(2131742985, null), false);
            }
            ((View) wa2Var2.d).setOnClickListener(new qb5(cx5Var, (byte) 12));
            viewGroup.addView(wa2Var2, que.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(wa2Var, que.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        cx5Var.H0(M0, false);
        if (eVar == null) {
            cx5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(cx5Var);
        }
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    @Override // nx0
    public final void H() {
        super.H();
        TLRPC.InputPeer inputPeer = this.y1;
        if (inputPeer != null) {
            this.B1.a(inputPeer, this.s1.size() > 1, this.z1, false);
        }
    }

    public final void H0(TLRPC.Chat chat, boolean z) {
        wa2 wa2Var = this.o1;
        if (this.v1 == 0) {
            if (fd2.W(chat)) {
                wa2Var.a(sc6.a0("VoipChannelStartVoiceChat", null, 2131743099, new Object[0]), z);
                return;
            } else {
                wa2Var.a(sc6.a0("VoipGroupStartVoiceChat", null, 2131742968, new Object[0]), z);
                return;
            }
        }
        long B1 = y57.B1(this.w1);
        boolean D = fg3.D(B1);
        int i = this.a;
        if (D) {
            wa2Var.a(sc6.a0("VoipGroupContinueAs", null, 2131743035, cec.k(ce7.s1(i).X1(Long.valueOf(B1)), true)), z);
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-B1));
            wa2Var.a(sc6.a0("VoipGroupContinueAs", null, 2131743035, M0 != null ? M0.title : ""), z);
        }
    }

    public final void I0() {
        yw5 yw5Var = this.p1;
        if (this.v1 != 0) {
            if (yw5Var.getChildCount() <= 0) {
                int paddingTop = yw5Var.getPaddingTop();
                this.u1 = paddingTop;
                yw5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = yw5Var.getChildAt(0);
            v89 v89Var = (v89) yw5Var.H(childAt);
            int top = childAt.getTop() - gl.M(9.0f);
            if (top > 0 && v89Var != null && v89Var.b() == 0) {
                i = top;
            }
            if (this.u1 != i) {
                this.q1.setTranslationY(gl.M(19.0f) + top);
                this.r1.setTranslationY(gl.M(56.0f) + top);
                this.u1 = i;
                yw5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // nx0
    public final void p0() {
        Drawable drawable;
        super.p0();
        try {
            int w0 = pqb.w0(null, pqb.h5, false);
            if (!this.m1 || (drawable = this.l1) == null || w0 == this.n1) {
                return;
            }
            this.n1 = w0;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
