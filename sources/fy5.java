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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fy5 extends nx0 {
    public static ArrayList C1;
    public static long D1;
    public static long E1;
    public static int F1;
    public boolean A1;
    public dy5 B1;
    public Drawable l1;
    public boolean m1;
    public int n1;
    public xa2 o1;
    public by5 p1;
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

    public static void E0(Activity activity, long j, k5 k5Var, mh7 mh7Var) {
        int i = F1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 240000) {
            mh7Var.A(C1.size() == 1);
            return;
        }
        id idVar = new id(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ef7.s1(i2).j1(j);
        idVar.setOnCancelListener(new xx5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new ft0(idVar, j, k5Var, mh7Var)), c == true ? 1 : 0));
        try {
            idVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void F0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, dy5 dy5Var) {
        if (context != null) {
            int i2 = F1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && E1 == j && C1 != null && SystemClock.elapsedRealtime() - D1 < 300000) {
                if (C1.size() != 1 || i == 0) {
                    G0(context, j, C1, eVar, i, peer, dy5Var);
                    return;
                } else {
                    dy5Var.a(ef7.s1(i3).j1(a77.B1((TLRPC.Peer) C1.get(0))), false, false, false);
                    return;
                }
            }
            id idVar = new id(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ef7.s1(i3).j1(j);
            idVar.setOnCancelListener(new xx5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new i35(idVar, k5Var, dy5Var, j, context, eVar, i, peer)), b));
            try {
                idVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void G0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, dy5 dy5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog r13Var = new r13(eVar, arrayList, j, dy5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(r13Var);
                return;
            } else {
                r13Var.show();
                return;
            }
        }
        byte b = 0;
        fy5 fy5Var = new fy5(context, false);
        fy5Var.w0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        fy5Var.s1 = arrayList2;
        fy5Var.B1 = dy5Var;
        fy5Var.v1 = i;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        fy5Var.l1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) fy5Var.s1.get(i3);
                    if (a77.B1(peer2) == selfId) {
                        fy5Var.x1 = peer2;
                        fy5Var.w1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B1 = a77.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) fy5Var.s1.get(i4);
                    if (a77.B1(peer3) == B1) {
                        fy5Var.x1 = peer3;
                        fy5Var.w1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                fy5Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = fy5Var.l1;
            i2 = xrb.w0(null, xrb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = xrb.w0(null, xrb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            fy5Var.m1 = true;
            fy5Var.n1 = w0;
            fy5Var.w1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        fy5Var.K(i2);
        if (fy5Var.v1 == 0) {
            zx5 zx5Var = new zx5(fy5Var, context);
            zx5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(zx5Var);
            fy5Var.O = nestedScrollView;
            viewGroup = zx5Var;
        } else {
            ay5 ay5Var = new ay5(fy5Var, context);
            fy5Var.b = ay5Var;
            ay5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = fy5Var.b;
            int i5 = fy5Var.u0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = ay5Var;
        }
        TLRPC.Chat M0 = ef7.s1(fy5Var.a).M0(Long.valueOf(-j));
        by5 by5Var = new by5(fy5Var, context);
        fy5Var.p1 = by5Var;
        fy5Var.getContext();
        by5Var.setLayoutManager(new e76(fy5Var.v1 == 0 ? 0 : 1, false));
        by5Var.setAdapter(new ey5(fy5Var, context));
        by5Var.setVerticalScrollBarEnabled(false);
        by5Var.setClipToPadding(false);
        by5Var.setEnabled(true);
        by5Var.setSelectorDrawableColor(0);
        vsb.l(by5Var, 21, xrb.A5, null);
        by5Var.setOnScrollListener(new cy5(fy5Var));
        by5Var.setOnItemClickListener(new l0(fy5Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(by5Var, rwe.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            by5Var.setSelectorDrawableColor(0);
            by5Var.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
            s59 s59Var = new s59(context);
            s59Var.setAutoRepeat(true);
            s59Var.f(R.raw.utyan_schedule, lq7.E1, lq7.E1, null);
            s59Var.d();
            viewGroup.addView(s59Var, rwe.t(lq7.p2, lq7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        fy5Var.q1 = textView;
        tn8.v(textView, 1, 20.0f);
        if (i == 2) {
            vsb.X(textView, xrb.eh, null);
        } else {
            vsb.X(textView, xrb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (gd2.W(M0)) {
                textView.setText(xd6.M0(2131744552, null));
            } else {
                textView.setText(xd6.M0(2131744549, null));
            }
            viewGroup.addView(textView, rwe.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(xd6.M0(2131743030, null));
            } else if (gd2.W(M0)) {
                textView.setText(xd6.M0(2131743120, null));
            } else {
                textView.setText(xd6.M0(2131743012, null));
            }
            viewGroup.addView(textView, rwe.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(fy5Var.getContext());
        fy5Var.r1 = textView2;
        if (i == 2) {
            vsb.X(textView2, xrb.fh, null);
        } else {
            vsb.X(textView2, xrb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = fy5Var.s1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B12 = a77.B1((TLRPC.Peer) fy5Var.s1.get(i6));
            if (B12 < 0) {
                TLRPC.Chat M02 = ef7.s1(fy5Var.a).M0(Long.valueOf(-B12));
                if (!gd2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        fy5Var.r1.setMovementMethod(new dl((byte) 0));
        vsb.G(fy5Var.r1, xrb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!gd2.T(M0) || M0.megagroup) {
                sb.append(xd6.M0(2131742977, null));
            } else {
                sb.append(xd6.M0(2131743102, null));
            }
            if (fy5Var.s1.size() > 1) {
                sb.append("\n\n");
                sb.append(xd6.M0(2131743087, null));
            } else {
                fy5Var.p1.setVisibility(8);
            }
            fy5Var.r1.setText(sb);
            fy5Var.r1.setGravity(49);
            viewGroup.addView(fy5Var.r1, rwe.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = fy5Var.r1;
            if (z) {
                textView3.setText(xd6.M0(2131742975, null));
            } else {
                textView3.setText(xd6.M0(2131742976, null));
            }
            fy5Var.r1.setGravity((xd6.a0 ? 5 : 3) | 48);
            viewGroup.addView(fy5Var.r1, rwe.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(fy5Var.p1, rwe.t(fy5Var.s1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        xa2 xa2Var = new xa2(fy5Var, context, false);
        fy5Var.o1 = xa2Var;
        ((View) xa2Var.d).setOnClickListener(new yx5(fy5Var, dy5Var, b));
        if (fy5Var.v1 == 0) {
            viewGroup.addView(xa2Var, rwe.t(-1, 50, 51, 0, 0, 0, 0));
            xa2 xa2Var2 = new xa2(fy5Var, context, true);
            if (gd2.W(M0)) {
                xa2Var2.a(xd6.M0(2131743106, null), false);
            } else {
                xa2Var2.a(xd6.M0(2131742985, null), false);
            }
            ((View) xa2Var2.d).setOnClickListener(new uc5(fy5Var, (byte) 12));
            viewGroup.addView(xa2Var2, rwe.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(xa2Var, rwe.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        fy5Var.H0(M0, false);
        if (eVar == null) {
            fy5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(fy5Var);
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
        xa2 xa2Var = this.o1;
        if (this.v1 == 0) {
            if (gd2.W(chat)) {
                xa2Var.a(xd6.a0("VoipChannelStartVoiceChat", null, 2131743099, new Object[0]), z);
                return;
            } else {
                xa2Var.a(xd6.a0("VoipGroupStartVoiceChat", null, 2131742968, new Object[0]), z);
                return;
            }
        }
        long B1 = a77.B1(this.w1);
        boolean D = ig3.D(B1);
        int i = this.a;
        if (D) {
            xa2Var.a(xd6.a0("VoipGroupContinueAs", null, 2131743035, jfc.k(ef7.s1(i).X1(Long.valueOf(B1)), true)), z);
        } else {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-B1));
            xa2Var.a(xd6.a0("VoipGroupContinueAs", null, 2131743035, M0 != null ? M0.title : ""), z);
        }
    }

    public final void I0() {
        by5 by5Var = this.p1;
        if (this.v1 != 0) {
            if (by5Var.getChildCount() <= 0) {
                int paddingTop = by5Var.getPaddingTop();
                this.u1 = paddingTop;
                by5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = by5Var.getChildAt(0);
            ba9 ba9Var = (ba9) by5Var.H(childAt);
            int top = childAt.getTop() - hl.M(9.0f);
            if (top > 0 && ba9Var != null && ba9Var.b() == 0) {
                i = top;
            }
            if (this.u1 != i) {
                this.q1.setTranslationY(hl.M(19.0f) + top);
                this.r1.setTranslationY(hl.M(56.0f) + top);
                this.u1 = i;
                by5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // nx0
    public final void q0() {
        Drawable drawable;
        super.q0();
        try {
            int w0 = xrb.w0(null, xrb.h5, false);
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
            ed4.g(e, true);
        }
    }
}
