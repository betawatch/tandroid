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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r16 extends vy0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public oc2 k1;
    public n16 l1;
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
    public p16 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, p16 p16Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog p33Var = new p33(eVar, arrayList, j, p16Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(p33Var);
                return;
            } else {
                p33Var.show();
                return;
            }
        }
        r16 r16Var = new r16(context, false);
        r16Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        r16Var.o1 = arrayList2;
        r16Var.x1 = p16Var;
        r16Var.r1 = i;
        Drawable e = k10.e(context, R.drawable.sheet_shadow_round);
        r16Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) r16Var.o1.get(i3);
                    if (pa7.C1(peer2) == selfId) {
                        r16Var.t1 = peer2;
                        r16Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C1 = pa7.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) r16Var.o1.get(i4);
                    if (pa7.C1(peer3) == C1) {
                        r16Var.t1 = peer3;
                        r16Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                r16Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = r16Var.h1;
            i2 = nwb.x0(null, nwb.Ug, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int x0 = nwb.x0(null, nwb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
            r16Var.i1 = true;
            r16Var.j1 = x0;
            r16Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = x0;
        }
        r16Var.H(i2);
        if (r16Var.r1 == 0) {
            l16 l16Var = new l16(r16Var, context);
            l16Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(l16Var);
            r16Var.N = nestedScrollView;
            viewGroup = l16Var;
        } else {
            m16 m16Var = new m16(r16Var, context);
            r16Var.b = m16Var;
            m16Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = r16Var.b;
            int i5 = r16Var.s0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = m16Var;
        }
        TLRPC.Chat M0 = xi7.s1(r16Var.a).M0(Long.valueOf(-j));
        n16 n16Var = new n16(r16Var, context);
        r16Var.l1 = n16Var;
        r16Var.getContext();
        n16Var.setLayoutManager(new ra6(r16Var.r1 == 0 ? 0 : 1, false));
        n16Var.setAdapter(new q16(r16Var, context));
        n16Var.setVerticalScrollBarEnabled(false);
        n16Var.setClipToPadding(false);
        n16Var.setEnabled(true);
        n16Var.setSelectorDrawableColor(0);
        lxb.l(n16Var, 21, nwb.A5, null);
        n16Var.setOnScrollListener(new o16(r16Var));
        byte b = 14;
        n16Var.setOnItemClickListener(new l0(r16Var, M0, b));
        if (i != 0) {
            viewGroup.addView(n16Var, k1f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            n16Var.setSelectorDrawableColor(0);
            n16Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            la9 la9Var = new la9(context);
            la9Var.setAutoRepeat(true);
            la9Var.f(R.raw.utyan_schedule, dv7.E1, dv7.E1, null);
            la9Var.d();
            viewGroup.addView(la9Var, k1f.t(dv7.p2, dv7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        r16Var.m1 = textView;
        js8.v(textView, 1, 20.0f);
        if (i == 2) {
            lxb.X(textView, nwb.ch, null);
        } else {
            lxb.X(textView, nwb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (we2.W(M0)) {
                textView.setText(kh6.M0(2131744493, null));
            } else {
                textView.setText(kh6.M0(2131744490, null));
            }
            viewGroup.addView(textView, k1f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(kh6.M0(2131742971, null));
            } else if (we2.W(M0)) {
                textView.setText(kh6.M0(2131743061, null));
            } else {
                textView.setText(kh6.M0(2131742953, null));
            }
            viewGroup.addView(textView, k1f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(r16Var.getContext());
        r16Var.n1 = textView2;
        if (i == 2) {
            lxb.X(textView2, nwb.dh, null);
        } else {
            lxb.X(textView2, nwb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = r16Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C12 = pa7.C1((TLRPC.Peer) r16Var.o1.get(i6));
            if (C12 < 0) {
                TLRPC.Chat M02 = xi7.s1(r16Var.a).M0(Long.valueOf(-C12));
                if (!we2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        r16Var.n1.setMovementMethod(new xl((byte) 0));
        lxb.G(r16Var.n1, nwb.k5, null);
        byte b2 = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!we2.T(M0) || M0.megagroup) {
                sb.append(kh6.M0(2131742918, null));
            } else {
                sb.append(kh6.M0(2131743043, null));
            }
            if (r16Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(kh6.M0(2131743028, null));
            } else {
                r16Var.l1.setVisibility(8);
            }
            r16Var.n1.setText(sb);
            r16Var.n1.setGravity(49);
            viewGroup.addView(r16Var.n1, k1f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = r16Var.n1;
            if (z) {
                textView3.setText(kh6.M0(2131742916, null));
            } else {
                textView3.setText(kh6.M0(2131742917, null));
            }
            r16Var.n1.setGravity((kh6.a0 ? 5 : 3) | 48);
            viewGroup.addView(r16Var.n1, k1f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(r16Var.l1, k1f.t(r16Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        oc2 oc2Var = new oc2(r16Var, context, false);
        r16Var.k1 = oc2Var;
        ((View) oc2Var.d).setOnClickListener(new ix5(r16Var, p16Var, b2));
        if (r16Var.r1 == 0) {
            viewGroup.addView(oc2Var, k1f.t(-1, 50, 51, 0, 0, 0, 0));
            oc2 oc2Var2 = new oc2(r16Var, context, true);
            if (we2.W(M0)) {
                oc2Var2.a(kh6.M0(2131743047, null), false);
            } else {
                oc2Var2.a(kh6.M0(2131742926, null), false);
            }
            ((View) oc2Var2.d).setOnClickListener(new tf5(r16Var, b));
            viewGroup.addView(oc2Var2, k1f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(oc2Var, k1f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        r16Var.B0(M0, false);
        if (eVar == null) {
            r16Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(r16Var);
        }
    }

    public static void y0(Activity activity, long j, k5 k5Var, dl7 dl7Var) {
        int i = B1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            dl7Var.g(y1.size() == 1);
            return;
        }
        de deVar = new de(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = xi7.s1(i2).j1(j);
        deVar.setOnCancelListener(new k16(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new ou0(deVar, j, k5Var, dl7Var)), c == true ? 1 : 0));
        try {
            deVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, p16 p16Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() != 1 || i == 0) {
                    A0(context, j, y1, eVar, i, peer, p16Var);
                    return;
                } else {
                    p16Var.a(xi7.s1(i3).j1(pa7.C1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                }
            }
            de deVar = new de(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = xi7.s1(i3).j1(j);
            deVar.setOnCancelListener(new k16(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new t65(deVar, k5Var, p16Var, j, context, eVar, i, peer)), b));
            try {
                deVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        oc2 oc2Var = this.k1;
        if (this.r1 == 0) {
            if (we2.W(chat)) {
                oc2Var.a(kh6.a0("VoipChannelStartVoiceChat", null, 2131743040, new Object[0]), z);
                return;
            } else {
                oc2Var.a(kh6.a0("VoipGroupStartVoiceChat", null, 2131742909, new Object[0]), z);
                return;
            }
        }
        long C1 = pa7.C1(this.s1);
        boolean D = gi3.D(C1);
        int i = this.a;
        if (D) {
            oc2Var.a(kh6.a0("VoipGroupContinueAs", null, 2131742976, bkc.k(xi7.s1(i).X1(Long.valueOf(C1)), true)), z);
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-C1));
            oc2Var.a(kh6.a0("VoipGroupContinueAs", null, 2131742976, M0 != null ? M0.title : ""), z);
        }
    }

    public final void C0() {
        n16 n16Var = this.l1;
        if (this.r1 != 0) {
            if (n16Var.getChildCount() <= 0) {
                int paddingTop = n16Var.getPaddingTop();
                this.q1 = paddingTop;
                n16Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = n16Var.getChildAt(0);
            re9 re9Var = (re9) n16Var.H(childAt);
            int top = childAt.getTop() - bm.M(9.0f);
            if (top > 0 && re9Var != null && re9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(bm.M(19.0f) + top);
                this.n1.setTranslationY(bm.M(56.0f) + top);
                this.q1 = i;
                n16Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // vy0
    public final void F() {
        super.F();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            this.x1.a(inputPeer, this.o1.size() > 1, this.v1, false);
        }
    }

    @Override // vy0
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int x0 = nwb.x0(null, nwb.h5, false);
            if (!this.i1 || (drawable = this.h1) == null || x0 == this.j1) {
                return;
            }
            this.j1 = x0;
            drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
