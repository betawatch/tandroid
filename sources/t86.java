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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t86 extends d01 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public r86 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public me2 n1;
    public p86 o1;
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

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, r86 r86Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    B0(context, j, B1, eVar, i, peer, r86Var);
                    return;
                } else {
                    r86Var.a(wp7.w1(i3).n1(hh7.F1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                }
            }
            df dfVar = new df(3, null, context);
            sed sedVar = new sed();
            sedVar.peer = wp7.w1(i3).n1(j);
            dfVar.setOnCancelListener(new m86(k5Var, ConnectionsManager.getInstance(i3).sendRequest(sedVar, new fd5(dfVar, k5Var, r86Var, j, context, eVar, i, peer)), b));
            try {
                dfVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, r86 r86Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog y53Var = new y53(eVar, arrayList, j, r86Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(y53Var);
                return;
            } else {
                y53Var.show();
                return;
            }
        }
        t86 t86Var = new t86(context, false);
        t86Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        t86Var.r1 = arrayList2;
        t86Var.A1 = r86Var;
        t86Var.u1 = i;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        t86Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) t86Var.r1.get(i3);
                    if (hh7.F1(peer2) == selfId) {
                        t86Var.w1 = peer2;
                        t86Var.v1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long F1 = hh7.F1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) t86Var.r1.get(i4);
                    if (hh7.F1(peer3) == F1) {
                        t86Var.w1 = peer3;
                        t86Var.v1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                t86Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = t86Var.k1;
            i2 = fqd.v0(null, fqd.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = fqd.v0(null, fqd.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            t86Var.l1 = true;
            t86Var.m1 = v0;
            t86Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        t86Var.E(i2);
        if (t86Var.u1 == 0) {
            n86 n86Var = new n86(t86Var, context);
            n86Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(n86Var);
            t86Var.Q = nestedScrollView;
            viewGroup = n86Var;
        } else {
            o86 o86Var = new o86(t86Var, context);
            t86Var.b = o86Var;
            o86Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = t86Var.b;
            int i5 = t86Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = o86Var;
        }
        TLRPC.Chat O0 = wp7.w1(t86Var.a).O0(Long.valueOf(-j));
        p86 p86Var = new p86(t86Var, context);
        t86Var.o1 = p86Var;
        t86Var.getContext();
        p86Var.setLayoutManager(new vh6(t86Var.u1 == 0 ? 0 : 1, false));
        p86Var.setAdapter(new s86(t86Var, context));
        p86Var.setVerticalScrollBarEnabled(false);
        p86Var.setClipToPadding(false);
        p86Var.setEnabled(true);
        p86Var.setSelectorDrawableColor(0);
        hrd.l(p86Var, 21, fqd.u5, null);
        p86Var.setOnScrollListener(new q86(t86Var));
        p86Var.setOnItemClickListener(new k0(t86Var, O0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(p86Var, hyg.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            p86Var.setSelectorDrawableColor(0);
            p86Var.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            ti9 ti9Var = new ti9(context);
            ti9Var.setAutoRepeat(true);
            ti9Var.f(R.raw.utyan_schedule, q28.E1, q28.E1, null);
            ti9Var.d();
            viewGroup.addView(ti9Var, hyg.t(q28.p2, q28.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        t86Var.p1 = textView;
        g09.w(textView, 1, 20.0f);
        if (i == 2) {
            hrd.X(textView, fqd.Wg, null);
        } else {
            hrd.X(textView, fqd.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (xg2.W(O0)) {
                textView.setText(oo6.M0(2131744356, null));
            } else {
                textView.setText(oo6.M0(2131744353, null));
            }
            viewGroup.addView(textView, hyg.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(oo6.M0(2131742831, null));
            } else if (xg2.W(O0)) {
                textView.setText(oo6.M0(2131742921, null));
            } else {
                textView.setText(oo6.M0(2131742813, null));
            }
            viewGroup.addView(textView, hyg.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(t86Var.getContext());
        t86Var.q1 = textView2;
        if (i == 2) {
            hrd.X(textView2, fqd.Xg, null);
        } else {
            hrd.X(textView2, fqd.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = t86Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long F12 = hh7.F1((TLRPC.Peer) t86Var.r1.get(i6));
            if (F12 < 0) {
                TLRPC.Chat O02 = wp7.w1(t86Var.a).O0(Long.valueOf(-F12));
                if (!xg2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        t86Var.q1.setMovementMethod(new wm((byte) 0));
        hrd.G(t86Var.q1, fqd.e5, null);
        byte b = 3;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!xg2.T(O0) || O0.megagroup) {
                sb.append(oo6.M0(2131742778, null));
            } else {
                sb.append(oo6.M0(2131742903, null));
            }
            if (t86Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(oo6.M0(2131742888, null));
            } else {
                t86Var.o1.setVisibility(8);
            }
            t86Var.q1.setText(sb);
            t86Var.q1.setGravity(49);
            viewGroup.addView(t86Var.q1, hyg.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = t86Var.q1;
            if (z) {
                textView3.setText(oo6.M0(2131742776, null));
            } else {
                textView3.setText(oo6.M0(2131742777, null));
            }
            t86Var.q1.setGravity((oo6.a0 ? 5 : 3) | 48);
            viewGroup.addView(t86Var.q1, hyg.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(t86Var.o1, hyg.t(t86Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        me2 me2Var = new me2(t86Var, context, false);
        t86Var.n1 = me2Var;
        ((View) me2Var.d).setOnClickListener(new h46(t86Var, r86Var, b));
        if (t86Var.u1 == 0) {
            viewGroup.addView(me2Var, hyg.t(-1, 50, 51, 0, 0, 0, 0));
            me2 me2Var2 = new me2(t86Var, context, true);
            if (xg2.W(O0)) {
                me2Var2.a(oo6.M0(2131742907, null), false);
            } else {
                me2Var2.a(oo6.M0(2131742786, null), false);
            }
            ((View) me2Var2.d).setOnClickListener(new s75(t86Var, (byte) 18));
            viewGroup.addView(me2Var2, hyg.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(me2Var, hyg.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        t86Var.C0(O0, false);
        if (eVar == null) {
            t86Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(t86Var);
        }
    }

    public static void z0(Activity activity, long j, k5 k5Var, ds7 ds7Var) {
        int i = E1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            ds7Var.p(B1.size() == 1);
            return;
        }
        df dfVar = new df(3, null, activity);
        sed sedVar = new sed();
        sedVar.peer = wp7.w1(i2).n1(j);
        dfVar.setOnCancelListener(new m86(k5Var, ConnectionsManager.getInstance(i2).sendRequest(sedVar, new wv0(dfVar, j, k5Var, ds7Var)), c == true ? 1 : 0));
        try {
            dfVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            this.A1.a(inputPeer, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        me2 me2Var = this.n1;
        if (this.u1 == 0) {
            if (xg2.W(chat)) {
                me2Var.a(oo6.a0("VoipChannelStartVoiceChat", null, 2131742900, new Object[0]), z);
                return;
            } else {
                me2Var.a(oo6.a0("VoipGroupStartVoiceChat", null, 2131742769, new Object[0]), z);
                return;
            }
        }
        long F1 = hh7.F1(this.v1);
        boolean D = cm3.D(F1);
        int i = this.a;
        if (D) {
            me2Var.a(oo6.a0("VoipGroupContinueAs", null, 2131742836, nee.k(wp7.w1(i).b2(Long.valueOf(F1)), true)), z);
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-F1));
            me2Var.a(oo6.a0("VoipGroupContinueAs", null, 2131742836, O0 != null ? O0.title : ""), z);
        }
    }

    public final void D0() {
        p86 p86Var = this.o1;
        if (this.u1 != 0) {
            if (p86Var.getChildCount() <= 0) {
                int paddingTop = p86Var.getPaddingTop();
                this.t1 = paddingTop;
                p86Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = p86Var.getChildAt(0);
            zm9 zm9Var = (zm9) p86Var.J(childAt);
            int top = childAt.getTop() - an.M(9.0f);
            if (top > 0 && zm9Var != null && zm9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(an.M(19.0f) + top);
                this.q1.setTranslationY(an.M(56.0f) + top);
                this.t1 = i;
                p86Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // d01
    public final void m0() {
        Drawable drawable;
        super.m0();
        try {
            int v0 = fqd.v0(null, fqd.b5, false);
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
            lk4.g(e, true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
