// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class sqf extends q4f implements uv7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout q0(Activity activity, wie wieVar, int i, String str) {
        LinearLayout m = rh4.m(activity, 0);
        m.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = aje.A6;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, nqh.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        cke.X(textView, i2, wieVar);
        textView.setText(nm.X2(str));
        m.addView(textView, nqh.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout r0(int i, int i2, wie wieVar, Context context, ArrayList arrayList) {
        LinearLayout j = g59.j(context, 1);
        int i3 = i;
        while (i3 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            cke.X(textView, aje.t6, wieVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = g59.l(linearLayout, textView, nqh.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(nm.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            cke.X(l, aje.A6, wieVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, nqh.o(-2, -2));
            j.addView(linearLayout, nqh.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void s0(Activity activity, ArrayList arrayList, wie wieVar, qkf qkfVar) {
        dz0 dz0Var;
        dz0 j = vs8.j(activity, false, 1, wieVar);
        LinearLayout m = rh4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, nm.M(24.0f), 0, 0);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(cg0Var, nqh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        vs8.y(textView, aje.A6, wieVar, null, 2131742301);
        linearLayout.addView(textView, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        vs8.y(textView2, aje.t6, wieVar, null, 2131742459);
        textView2.setMaxWidth(nm.M(330.0f));
        textView2.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, nqh.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout r0 = r0(0, size, wieVar, activity, arrayList);
        LinearLayout r02 = r0(size, arrayList.size(), wieVar, activity, arrayList);
        linearLayout3.addView(r0, nqh.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), nqh.o(10, 0));
        linearLayout3.addView(r02, nqh.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, nqh.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, nqh.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, nqh.o(-1, -2));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        m.addView(v61Var, nqh.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.D();
        if (qkfVar != null) {
            int i = aje.k7;
            v61Var.setColor(aje.u0(i, wieVar));
            if (v61Var.getBackground() != null) {
                Drawable background = v61Var.getBackground();
                yje M = cke.M(i);
                v61Var.setBackground(background);
                cke.j(v61Var, background, M, null, wieVar);
            }
            v61Var.setText(ki6.M0(2131742585, null));
            dz0Var = j;
            v61Var.setOnClickListener(new th((Object) activity, (Object) wieVar, (Object) qkfVar, (Object) dz0Var, (byte) 19));
        } else {
            dz0Var = j;
            v61Var.setText(ki6.M0(2131742571, null));
            v61Var.setOnClickListener(new ki(dz0Var, (byte) 8));
        }
        dz0Var.show();
    }

    public static void t0(Activity activity, wie wieVar, d8f d8fVar) {
        dz0 j = vs8.j(activity, false, 1, wieVar);
        LinearLayout m = rh4.m(activity, 1);
        m.setPadding(0, 0, 0, nm.M(8.0f));
        LinearLayout m2 = rh4.m(activity, 1);
        m2.setPadding(nm.M(36.0f), 0, nm.M(36.0f), 0);
        sse sseVar = new sse(activity, wieVar);
        sseVar.setPadding(nm.M(0.0f), nm.M(24.0f), nm.M(0.0f), nm.M(4.0f));
        sseVar.setEmojiSize(100);
        cg0 cg0Var = sseVar.b;
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(sseVar, nqh.r(-1, -2, 7));
        String M0 = ki6.M0(2131742456, null);
        kd6 kd6Var = sseVar.c;
        CharSequence m3 = nz3.m(M0, kd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ki6.M0(2131742457, null);
        kd6 kd6Var2 = sseVar.d;
        sseVar.a(m3, nz3.m(M02, kd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        cke.X(kd6Var, aje.A6, wieVar);
        cke.X(kd6Var2, aje.t6, wieVar);
        yv7.i(kd6Var);
        yv7.i(kd6Var2);
        m2.addView(q0(activity, wieVar, R.drawable.wallet_learn_hidden, ki6.M0(2131742455, null)));
        m2.addView(q0(activity, wieVar, R.drawable.wallet_learn_warn, ki6.M0(2131742460, null)));
        m2.addView(q0(activity, wieVar, R.drawable.wallet_learn_protected, ki6.M0(2131742454, null)));
        m.addView(m2, nqh.o(-1, -2));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131742458, null), false, true);
        m.addView(v61Var, nqh.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.D();
        v61Var.setOnClickListener(new th((Object) v61Var, (Object) d8fVar, (Object) j, (Object) wieVar, (byte) 20));
        j.show();
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa xaVar;
        if (i != yv7.i4 || (xaVar = this.a) == null) {
            return;
        }
        xaVar.j3.O(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r0.f(r10.public_key) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0024, code lost:
    
        if (r8.f() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0.f(r10.public_key) == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // q4f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        List<na5> list;
        c F = c.F(this.currentAccount);
        a2d a2dVar = F.e;
        boolean z = true;
        if (a2dVar instanceof b2d) {
            b2d b2dVar = (b2d) a2dVar;
            if (!b2dVar.can_export_phrase) {
                db5 db5Var = F.c;
                if (db5Var != null) {
                }
            }
            arrayList.add(d3f.v(ki6.M0(2131742456, null)));
            d3f e = d3f.e(1, ki6.M0(2131742458, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(d3f.E(ki6.M0(2131742453, null)));
            a2d a2dVar2 = F.e;
            if (!(!(a2dVar2 instanceof b2d) ? false : ((b2d) a2dVar2).backup_enabled)) {
                if (a2dVar2 instanceof b2d) {
                    b2d b2dVar2 = (b2d) a2dVar2;
                    if (b2dVar2.can_enable_backup) {
                        db5 db5Var2 = F.c;
                        if (db5Var2 != null) {
                        }
                    }
                }
                d3f e2 = d3f.e(4, ki6.M0(2131742583, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (na5 na5Var : list) {
                        if (na5Var.e) {
                            boolean z2 = y21.a;
                        } else {
                            if (z) {
                                arrayList.add(d3f.E(null));
                                arrayList.add(d3f.v(ki6.M0(2131742472, null)));
                                z = false;
                            }
                            String str = na5Var.a;
                            long j = na5Var.c;
                            int i = na5Var.b;
                            boolean z3 = na5Var.e;
                            int i2 = qqf.b;
                            d3f M = d3f.M(qqf.class);
                            M.m = str;
                            M.C = j;
                            M.A = i;
                            M.r = z3;
                            arrayList.add(M);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(d3f.E(ki6.M0(2131742471, null)));
                    return;
                }
                return;
            }
            arrayList.add(d3f.v(ki6.M0(2131742569, null)));
            a2d a2dVar3 = F.e;
            if (!(a2dVar3 instanceof b2d) ? false : ((b2d) a2dVar3).backup_enabled) {
                d3f e3 = d3f.e(3, ki6.M0(2131742578, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(d3f.E(ki6.M0(2131742631, null)));
            } else {
                d3f e4 = d3f.e(2, ki6.M0(2131742570, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(d3f.E(ki6.M0(2131742634, null)));
            }
            d3f e22 = d3f.e(4, ki6.M0(2131742583, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(2131742522, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        byte b = 1;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (!F.f()) {
                t0(getParentActivity(), getResourceProvider(), new mqf(this, (byte) 0));
                return;
            }
            lqf lqfVar = new lqf();
            lqfVar.s = F.G();
            presentFragment(lqfVar);
            return;
        }
        if (i == 3) {
            c F2 = c.F(this.currentAccount);
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.r(500L);
            oqf oqfVar = new oqf(this, zeVar, F2);
            c.V("emulate disable backup: when ready");
            mj4 mj4Var = new mj4(F2, oqfVar, (byte) 28);
            if (!F2.R() || F2.f == null) {
                F2.y.add(new WeakReference(mj4Var));
                return;
            } else {
                mj4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c F3 = c.F(this.currentAccount);
            mqf mqfVar = new mqf(this, b);
            c.V("enable backup: when ready...");
            F3.H0(new mj4(F3, mqfVar, (byte) 26));
            return;
        }
        if (i != 4) {
            if (d3fVar.J(qqf.class)) {
                String charSequence = d3fVar.m.toString();
                t0(getParentActivity(), getResourceProvider(), new bw0((Object) this, (Object) c.F(this.currentAccount), (Object) charSequence, (Object) new db5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = ki6.M0(2131742581, null);
        String M02 = ki6.M0(2131742582, null);
        boolean z = y21.a;
        ze f0 = qk.f0(parentActivity, M0, M02, null, ki6.M0(2131742584, null), new mqf(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, f0.m1);
        }
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void l0() {
        cof.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void m0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = y21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = ki6.M0(2131742452, null);
        alertDialog$Builder.j(ki6.M0(2131742594, null), new bd8((Object) this, (Object) bool, (Object) F, (byte) 22));
        alertDialog$Builder.g(ki6.M0(2131742534, null), new vhf(this, bool, (byte) 1));
        alertDialog$Builder.o();
    }

    public final void n0(d8f d8fVar, db5 db5Var, oa5 oa5Var) {
        if (oa5Var == null) {
            d8fVar.a("STORAGE_FAILED");
            return;
        }
        d8fVar.a(null);
        ArrayList i = oa5Var.i();
        Activity parentActivity = getParentActivity();
        wie wieVar = this.resourceProvider;
        boolean z = y21.a;
        s0(parentActivity, i, wieVar, new qkf(this, db5Var, (byte) 19));
    }

    public final void o0(d8f d8fVar, oa5 oa5Var, String str) {
        if (str != null) {
            d8fVar.a(str);
        } else if (oa5Var == null) {
            d8fVar.a("WORDS_NULL");
        } else {
            d8fVar.a(null);
            s0(getParentActivity(), oa5Var.i(), this.resourceProvider, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((la5) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }

    public final void p0(d8f d8fVar) {
        c.F(this.currentAccount).H(true, false, false, new yf7(this, d8fVar, (byte) 21));
    }
}
