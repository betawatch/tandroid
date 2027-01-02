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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mx5 extends ny0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public lx5 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public da2 n1;
    public pv o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public ylc v1;
    public ylc w1;
    public r2c x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, l5 l5Var, e eVar, int i, ylc ylcVar, lx5 lx5Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = l5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    B0(context, j, B1, eVar, i, ylcVar, lx5Var);
                    return;
                } else {
                    lx5Var.a(rd7.w1(i3).n1(n57.G1((ylc) B1.get(0))), false, false, false);
                    return;
                }
            }
            bf bfVar = new bf(3, null, context);
            gke gkeVar = new gke();
            gkeVar.peer = rd7.w1(i3).n1(j);
            bfVar.setOnCancelListener(new kx5(l5Var, ConnectionsManager.getInstance(i3).sendRequest(gkeVar, new n45(bfVar, l5Var, lx5Var, j, context, eVar, i, ylcVar)), b));
            try {
                bfVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, ylc ylcVar, lx5 lx5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog m03Var = new m03(eVar, arrayList, j, lx5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(m03Var);
                return;
            } else {
                m03Var.show();
                return;
            }
        }
        mx5 mx5Var = new mx5(context, false);
        mx5Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        mx5Var.r1 = arrayList2;
        mx5Var.A1 = lx5Var;
        mx5Var.u1 = i;
        Drawable e = b50.e(context, R.drawable.sheet_shadow_round);
        mx5Var.k1 = e;
        byte b = 2;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    ylc ylcVar2 = (ylc) mx5Var.r1.get(i3);
                    if (n57.G1(ylcVar2) == selfId) {
                        mx5Var.w1 = ylcVar2;
                        mx5Var.v1 = ylcVar2;
                        break;
                    }
                    i3++;
                }
            } else if (ylcVar != null) {
                long G1 = n57.G1(ylcVar);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    ylc ylcVar3 = (ylc) mx5Var.r1.get(i4);
                    if (n57.G1(ylcVar3) == G1) {
                        mx5Var.w1 = ylcVar3;
                        mx5Var.v1 = ylcVar3;
                        break;
                    }
                    i4++;
                }
            } else {
                mx5Var.v1 = (ylc) arrayList2.get(0);
            }
            Drawable drawable = mx5Var.k1;
            i2 = eve.v0(null, eve.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = eve.v0(null, eve.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            mx5Var.l1 = true;
            mx5Var.m1 = v0;
            mx5Var.v1 = (ylc) arrayList2.get(0);
            i2 = v0;
        }
        mx5Var.E(i2);
        if (mx5Var.u1 == 0) {
            dk dkVar = new dk(mx5Var, context);
            dkVar.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(dkVar);
            mx5Var.Q = nestedScrollView;
            viewGroup = dkVar;
        } else {
            ks5 ks5Var = new ks5(b, context, mx5Var);
            mx5Var.b = ks5Var;
            ks5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = mx5Var.b;
            int i5 = mx5Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = ks5Var;
        }
        jlb O0 = rd7.w1(mx5Var.a).O0(Long.valueOf(-j));
        byte b2 = 26;
        pv pvVar = new pv(b2, context, mx5Var);
        mx5Var.o1 = pvVar;
        mx5Var.getContext();
        pvVar.setLayoutManager(new h66(mx5Var.u1 == 0 ? 0 : 1, false));
        pvVar.setAdapter(new st((byte) 12, context, (Object) mx5Var));
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        pvVar.setEnabled(true);
        pvVar.setSelectorDrawableColor(0);
        fwe.l(pvVar, 21, eve.u5, null);
        pvVar.setOnScrollListener(new un2(mx5Var, b2));
        pvVar.setOnItemClickListener(new k0(mx5Var, O0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(pvVar, f2i.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            pvVar.setSelectorDrawableColor(0);
            pvVar.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            p39 p39Var = new p39(context);
            p39Var.setAutoRepeat(true);
            p39Var.f(R.raw.utyan_schedule, jq7.E1, jq7.E1, null);
            p39Var.d();
            viewGroup.addView(p39Var, f2i.t(jq7.p2, jq7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        mx5Var.p1 = textView;
        qm8.w(textView, 1, 20.0f);
        if (i == 2) {
            fwe.X(textView, eve.Wg, null);
        } else {
            fwe.X(textView, eve.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (lc2.W(O0)) {
                textView.setText(md6.M0(2131744311, null));
            } else {
                textView.setText(md6.M0(2131744308, null));
            }
            viewGroup.addView(textView, f2i.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(md6.M0(2131742732, null));
            } else if (lc2.W(O0)) {
                textView.setText(md6.M0(2131742822, null));
            } else {
                textView.setText(md6.M0(2131742714, null));
            }
            viewGroup.addView(textView, f2i.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(mx5Var.getContext());
        mx5Var.q1 = textView2;
        if (i == 2) {
            fwe.X(textView2, eve.Xg, null);
        } else {
            fwe.X(textView2, eve.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = mx5Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long G12 = n57.G1((ylc) mx5Var.r1.get(i6));
            if (G12 < 0) {
                jlb O02 = rd7.w1(mx5Var.a).O0(Long.valueOf(-G12));
                if (!lc2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        mx5Var.q1.setMovementMethod(new lm((byte) 0));
        fwe.G(mx5Var.q1, eve.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!lc2.T(O0) || O0.megagroup) {
                sb.append(md6.M0(2131742679, null));
            } else {
                sb.append(md6.M0(2131742804, null));
            }
            if (mx5Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(md6.M0(2131742789, null));
            } else {
                mx5Var.o1.setVisibility(8);
            }
            mx5Var.q1.setText(sb);
            mx5Var.q1.setGravity(49);
            viewGroup.addView(mx5Var.q1, f2i.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = mx5Var.q1;
            if (z) {
                textView3.setText(md6.M0(2131742677, null));
            } else {
                textView3.setText(md6.M0(2131742678, null));
            }
            mx5Var.q1.setGravity((md6.a0 ? 5 : 3) | 48);
            viewGroup.addView(mx5Var.q1, f2i.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(mx5Var.o1, f2i.t(mx5Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        da2 da2Var = new da2(mx5Var, context, false);
        mx5Var.n1 = da2Var;
        ((View) da2Var.d).setOnClickListener(new iv5(mx5Var, lx5Var, b));
        if (mx5Var.u1 == 0) {
            viewGroup.addView(da2Var, f2i.t(-1, 50, 51, 0, 0, 0, 0));
            da2 da2Var2 = new da2(mx5Var, context, true);
            if (lc2.W(O0)) {
                da2Var2.a(md6.M0(2131742808, null), false);
            } else {
                da2Var2.a(md6.M0(2131742687, null), false);
            }
            ((View) da2Var2.d).setOnClickListener(new gz4(mx5Var, (byte) 18));
            viewGroup.addView(da2Var2, f2i.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(da2Var, f2i.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        mx5Var.C0(false, O0);
        if (eVar == null) {
            mx5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(mx5Var);
        }
    }

    public static void z0(Activity activity, long j, l5 l5Var, yf7 yf7Var) {
        int i = E1;
        int i2 = l5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            yf7Var.o(B1.size() == 1);
            return;
        }
        bf bfVar = new bf(3, null, activity);
        gke gkeVar = new gke();
        gkeVar.peer = rd7.w1(i2).n1(j);
        bfVar.setOnCancelListener(new kx5(l5Var, ConnectionsManager.getInstance(i2).sendRequest(gkeVar, new iu0(bfVar, j, l5Var, yf7Var)), c == true ? 1 : 0));
        try {
            bfVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override // ny0
    public final void C() {
        super.C();
        r2c r2cVar = this.x1;
        if (r2cVar != null) {
            this.A1.a(r2cVar, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void C0(boolean z, jlb jlbVar) {
        da2 da2Var = this.n1;
        if (this.u1 == 0) {
            if (lc2.W(jlbVar)) {
                da2Var.a(md6.a0("VoipChannelStartVoiceChat", null, 2131742801, new Object[0]), z);
                return;
            } else {
                da2Var.a(md6.a0("VoipGroupStartVoiceChat", null, 2131742670, new Object[0]), z);
                return;
            }
        }
        long G1 = n57.G1(this.v1);
        boolean D = pth.D(G1);
        int i = this.a;
        if (D) {
            da2Var.a(md6.a0("VoipGroupContinueAs", null, 2131742737, hif.k(rd7.w1(i).b2(Long.valueOf(G1)), true)), z);
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-G1));
            da2Var.a(md6.a0("VoipGroupContinueAs", null, 2131742737, O0 != null ? O0.title : ""), z);
        }
    }

    public final void D0() {
        pv pvVar = this.o1;
        if (this.u1 != 0) {
            if (pvVar.getChildCount() <= 0) {
                int paddingTop = pvVar.getPaddingTop();
                this.t1 = paddingTop;
                pvVar.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = pvVar.getChildAt(0);
            k79 k79Var = (k79) pvVar.J(childAt);
            int top = childAt.getTop() - pm.M(9.0f);
            if (top > 0 && k79Var != null && k79Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(pm.M(19.0f) + top);
                this.q1.setTranslationY(pm.M(56.0f) + top);
                this.t1 = i;
                pvVar.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // ny0
    public final void m0() {
        Drawable drawable;
        super.m0();
        try {
            int v0 = eve.v0(null, eve.b5, false);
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
            xc4.g(e, true);
        }
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}
