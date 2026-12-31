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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oz5 extends sy0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public nz5 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ya2 n1;
    public pv o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public bnc v1;
    public bnc w1;
    public h4c x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, bnc bncVar, nz5 nz5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog p13Var = new p13(eVar, arrayList, j, nz5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(p13Var);
                return;
            } else {
                p13Var.show();
                return;
            }
        }
        oz5 oz5Var = new oz5(context, false);
        oz5Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        oz5Var.r1 = arrayList2;
        oz5Var.A1 = nz5Var;
        oz5Var.u1 = i;
        Drawable e = c50.e(context, R.drawable.sheet_shadow_round);
        oz5Var.k1 = e;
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
                    bnc bncVar2 = (bnc) oz5Var.r1.get(i3);
                    if (z77.G1(bncVar2) == selfId) {
                        oz5Var.w1 = bncVar2;
                        oz5Var.v1 = bncVar2;
                        break;
                    }
                    i3++;
                }
            } else if (bncVar != null) {
                long G1 = z77.G1(bncVar);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    bnc bncVar3 = (bnc) oz5Var.r1.get(i4);
                    if (z77.G1(bncVar3) == G1) {
                        oz5Var.w1 = bncVar3;
                        oz5Var.v1 = bncVar3;
                        break;
                    }
                    i4++;
                }
            } else {
                oz5Var.v1 = (bnc) arrayList2.get(0);
            }
            Drawable drawable = oz5Var.k1;
            i2 = ave.v0(null, ave.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = ave.v0(null, ave.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            oz5Var.l1 = true;
            oz5Var.m1 = v0;
            oz5Var.v1 = (bnc) arrayList2.get(0);
            i2 = v0;
        }
        oz5Var.E(i2);
        if (oz5Var.u1 == 0) {
            dk dkVar = new dk(oz5Var, context);
            dkVar.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(dkVar);
            oz5Var.Q = nestedScrollView;
            viewGroup = dkVar;
        } else {
            ju5 ju5Var = new ju5(b, context, oz5Var);
            oz5Var.b = ju5Var;
            ju5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = oz5Var.b;
            int i5 = oz5Var.v0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = ju5Var;
        }
        iqb O0 = gg7.w1(oz5Var.a).O0(Long.valueOf(-j));
        byte b2 = 26;
        pv pvVar = new pv(b2, context, oz5Var);
        oz5Var.o1 = pvVar;
        oz5Var.getContext();
        pvVar.setLayoutManager(new l86(oz5Var.u1 == 0 ? 0 : 1, false));
        pvVar.setAdapter(new st((byte) 12, context, (Object) oz5Var));
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        pvVar.setEnabled(true);
        pvVar.setSelectorDrawableColor(0);
        bwe.l(pvVar, 21, ave.u5, null);
        pvVar.setOnScrollListener(new qo2(oz5Var, b2));
        pvVar.setOnItemClickListener(new k0(oz5Var, O0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(pvVar, g2i.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            pvVar.setSelectorDrawableColor(0);
            pvVar.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            d79 d79Var = new d79(context);
            d79Var.setAutoRepeat(true);
            d79Var.f(R.raw.utyan_schedule, ws7.E1, ws7.E1, null);
            d79Var.d();
            viewGroup.addView(d79Var, g2i.t(ws7.p2, ws7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        oz5Var.p1 = textView;
        qp8.w(textView, 1, 20.0f);
        if (i == 2) {
            bwe.X(textView, ave.Wg, null);
        } else {
            bwe.X(textView, ave.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (gd2.W(O0)) {
                textView.setText(rf6.M0(2131744321, null));
            } else {
                textView.setText(rf6.M0(2131744318, null));
            }
            viewGroup.addView(textView, g2i.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(rf6.M0(2131742794, null));
            } else if (gd2.W(O0)) {
                textView.setText(rf6.M0(2131742884, null));
            } else {
                textView.setText(rf6.M0(2131742776, null));
            }
            viewGroup.addView(textView, g2i.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(oz5Var.getContext());
        oz5Var.q1 = textView2;
        if (i == 2) {
            bwe.X(textView2, ave.Xg, null);
        } else {
            bwe.X(textView2, ave.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = oz5Var.r1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long G12 = z77.G1((bnc) oz5Var.r1.get(i6));
            if (G12 < 0) {
                iqb O02 = gg7.w1(oz5Var.a).O0(Long.valueOf(-G12));
                if (!gd2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        oz5Var.q1.setMovementMethod(new lm((byte) 0));
        bwe.G(oz5Var.q1, ave.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!gd2.T(O0) || O0.megagroup) {
                sb.append(rf6.M0(2131742741, null));
            } else {
                sb.append(rf6.M0(2131742866, null));
            }
            if (oz5Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(rf6.M0(2131742851, null));
            } else {
                oz5Var.o1.setVisibility(8);
            }
            oz5Var.q1.setText(sb);
            oz5Var.q1.setGravity(49);
            viewGroup.addView(oz5Var.q1, g2i.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = oz5Var.q1;
            if (z) {
                textView3.setText(rf6.M0(2131742739, null));
            } else {
                textView3.setText(rf6.M0(2131742740, null));
            }
            oz5Var.q1.setGravity((rf6.a0 ? 5 : 3) | 48);
            viewGroup.addView(oz5Var.q1, g2i.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(oz5Var.o1, g2i.t(oz5Var.r1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ya2 ya2Var = new ya2(oz5Var, context, false);
        oz5Var.n1 = ya2Var;
        ((View) ya2Var.d).setOnClickListener(new kx5(oz5Var, nz5Var, b));
        if (oz5Var.u1 == 0) {
            viewGroup.addView(ya2Var, g2i.t(-1, 50, 51, 0, 0, 0, 0));
            ya2 ya2Var2 = new ya2(oz5Var, context, true);
            if (gd2.W(O0)) {
                ya2Var2.a(rf6.M0(2131742870, null), false);
            } else {
                ya2Var2.a(rf6.M0(2131742749, null), false);
            }
            ((View) ya2Var2.d).setOnClickListener(new c15(oz5Var, (byte) 18));
            viewGroup.addView(ya2Var2, g2i.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(ya2Var, g2i.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        oz5Var.B0(false, O0);
        if (eVar == null) {
            oz5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(oz5Var);
        }
    }

    public static void y0(Activity activity, long j, l5 l5Var, ni7 ni7Var) {
        int i = E1;
        int i2 = l5Var.a;
        char c = 1;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            ni7Var.s(B1.size() == 1);
            return;
        }
        bf bfVar = new bf(3, null, activity);
        yje yjeVar = new yje();
        yjeVar.peer = gg7.w1(i2).n1(j);
        bfVar.setOnCancelListener(new mz5(l5Var, ConnectionsManager.getInstance(i2).sendRequest(yjeVar, new lu0(bfVar, j, l5Var, ni7Var)), c == true ? 1 : 0));
        try {
            bfVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, l5 l5Var, e eVar, int i, bnc bncVar, nz5 nz5Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = l5Var.a;
            byte b = 0;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() != 1 || i == 0) {
                    A0(context, j, B1, eVar, i, bncVar, nz5Var);
                    return;
                } else {
                    nz5Var.a(gg7.w1(i3).n1(z77.G1((bnc) B1.get(0))), false, false, false);
                    return;
                }
            }
            bf bfVar = new bf(3, null, context);
            yje yjeVar = new yje();
            yjeVar.peer = gg7.w1(i3).n1(j);
            bfVar.setOnCancelListener(new mz5(l5Var, ConnectionsManager.getInstance(i3).sendRequest(yjeVar, new j65(bfVar, l5Var, nz5Var, j, context, eVar, i, bncVar)), b));
            try {
                bfVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(boolean z, iqb iqbVar) {
        ya2 ya2Var = this.n1;
        if (this.u1 == 0) {
            if (gd2.W(iqbVar)) {
                ya2Var.a(rf6.a0("VoipChannelStartVoiceChat", null, 2131742863, new Object[0]), z);
                return;
            } else {
                ya2Var.a(rf6.a0("VoipGroupStartVoiceChat", null, 2131742732, new Object[0]), z);
                return;
            }
        }
        long G1 = z77.G1(this.v1);
        boolean D = nth.D(G1);
        int i = this.a;
        if (D) {
            ya2Var.a(rf6.a0("VoipGroupContinueAs", null, 2131742799, iif.k(gg7.w1(i).b2(Long.valueOf(G1)), true)), z);
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-G1));
            ya2Var.a(rf6.a0("VoipGroupContinueAs", null, 2131742799, O0 != null ? O0.title : ""), z);
        }
    }

    @Override // sy0
    public final void C() {
        super.C();
        h4c h4cVar = this.x1;
        if (h4cVar != null) {
            this.A1.a(h4cVar, this.r1.size() > 1, this.y1, false);
        }
    }

    public final void C0() {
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
            bb9 bb9Var = (bb9) pvVar.J(childAt);
            int top = childAt.getTop() - pm.M(9.0f);
            if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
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

    @Override // sy0
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = ave.v0(null, ave.b5, false);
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
            qe4.g(e, true);
        }
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }
}
