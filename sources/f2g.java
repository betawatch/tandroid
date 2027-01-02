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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f2g extends lgf implements fq7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout p0(Activity activity, ave aveVar, int i, String str) {
        LinearLayout n = vd4.n(activity, 0);
        n.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = eve.A6;
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        n.addView(imageView, f2i.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, i2, aveVar);
        textView.setText(pm.X2(str));
        n.addView(textView, f2i.p(-1, -2, 1.0f, 16));
        return n;
    }

    public static LinearLayout r0(int i, int i2, ave aveVar, Context context, ArrayList arrayList) {
        LinearLayout j = s98.j(context, 1);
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
            fwe.X(textView, eve.t6, aveVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView i5 = dja.i(linearLayout, textView, f2i.t(26, -2, 8388613, 0, 0, 6, 0), context);
            i5.setTextSize(1, 15.0f);
            i5.setTypeface(pm.o());
            i5.setIncludeFontPadding(false);
            i5.setLineSpacing(0.0f, 1.0f);
            fwe.X(i5, eve.A6, aveVar);
            i5.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(i5, f2i.o(-2, -2));
            j.addView(linearLayout, f2i.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void s0(Activity activity, ArrayList arrayList, ave aveVar, nsf nsfVar) {
        ny0 ny0Var;
        ny0 j = qm8.j(activity, false, 1, aveVar);
        LinearLayout n = vd4.n(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pm.M(24.0f), 0, 0);
        vf0 vf0Var = new vf0(activity);
        vf0Var.setAspectFit(true);
        vf0Var.getImageReceiver().d = pm.u0();
        ut6.e0(pm.u0()).g2(vf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(vf0Var, f2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        qm8.y(textView, eve.A6, aveVar, null, 2131742202);
        linearLayout.addView(textView, f2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        qm8.y(textView2, eve.t6, aveVar, null, 2131742360);
        textView2.setMaxWidth(pm.M(330.0f));
        textView2.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, f2i.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout r0 = r0(0, size, aveVar, activity, arrayList);
        LinearLayout r02 = r0(size, arrayList.size(), aveVar, activity, arrayList);
        linearLayout3.addView(r0, f2i.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), f2i.o(10, 0));
        linearLayout3.addView(r02, f2i.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, f2i.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, f2i.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        n.addView(linearLayout, f2i.o(-1, -2));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        n.addView(e61Var, f2i.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = n;
        j.D();
        if (nsfVar != null) {
            int i = eve.k7;
            e61Var.setColor(eve.u0(i, aveVar));
            if (e61Var.getBackground() != null) {
                Drawable background = e61Var.getBackground();
                bwe M = fwe.M(i);
                e61Var.setBackground(background);
                fwe.j(e61Var, background, M, null, aveVar);
            }
            e61Var.setText(md6.M0(2131742486, null));
            ny0Var = j;
            e61Var.setOnClickListener(new xh((Object) activity, (Object) aveVar, (Object) nsfVar, (Object) ny0Var, (byte) 20));
        } else {
            ny0Var = j;
            e61Var.setText(md6.M0(2131742472, null));
            e61Var.setOnClickListener(new ni(ny0Var, (byte) 7));
        }
        ny0Var.show();
    }

    public static void t0(Activity activity, ave aveVar, xjf xjfVar) {
        ny0 j = qm8.j(activity, false, 1, aveVar);
        LinearLayout n = vd4.n(activity, 1);
        n.setPadding(0, 0, 0, pm.M(8.0f));
        LinearLayout n2 = vd4.n(activity, 1);
        n2.setPadding(pm.M(36.0f), 0, pm.M(36.0f), 0);
        u4f u4fVar = new u4f(activity, aveVar);
        u4fVar.setPadding(pm.M(0.0f), pm.M(24.0f), pm.M(0.0f), pm.M(4.0f));
        u4fVar.setEmojiSize(100);
        vf0 vf0Var = u4fVar.b;
        vf0Var.getImageReceiver().d = pm.u0();
        ut6.e0(pm.u0()).g2(vf0Var, "RestrictedEmoji", "📝", "100_100");
        n2.addView(u4fVar, f2i.r(-1, -2, 7));
        String M0 = md6.M0(2131742357, null);
        x76 x76Var = u4fVar.c;
        CharSequence m = lw3.m(M0, x76Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = md6.M0(2131742358, null);
        x76 x76Var2 = u4fVar.d;
        u4fVar.a(m, lw3.m(M02, x76Var2.getPaint().getFontMetricsInt(), false, null, 0));
        fwe.X(x76Var, eve.A6, aveVar);
        fwe.X(x76Var2, eve.t6, aveVar);
        jq7.i(x76Var);
        jq7.i(x76Var2);
        n2.addView(p0(activity, aveVar, R.drawable.wallet_learn_hidden, md6.M0(2131742356, null)));
        n2.addView(p0(activity, aveVar, R.drawable.wallet_learn_warn, md6.M0(2131742361, null)));
        n2.addView(p0(activity, aveVar, R.drawable.wallet_learn_protected, md6.M0(2131742355, null)));
        n.addView(n2, f2i.o(-1, -2));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        e61Var.i(md6.M0(2131742359, null), false, true);
        n.addView(e61Var, f2i.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = n;
        j.D();
        e61Var.setOnClickListener(new xh((Object) e61Var, (Object) xjfVar, (Object) j, (Object) aveVar, (byte) 21));
        j.show();
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != jq7.i4 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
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
    @Override // lgf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        List<y55> list;
        c F = c.F(this.currentAccount);
        ecd ecdVar = F.e;
        boolean z = true;
        if (ecdVar instanceof fcd) {
            fcd fcdVar = (fcd) ecdVar;
            if (!fcdVar.can_export_phrase) {
                p65 p65Var = F.c;
                if (p65Var != null) {
                }
            }
            arrayList.add(zef.v(md6.M0(2131742357, null)));
            zef e = zef.e(1, md6.M0(2131742359, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(zef.E(md6.M0(2131742354, null)));
            ecd ecdVar2 = F.e;
            if (!(!(ecdVar2 instanceof fcd) ? false : ((fcd) ecdVar2).backup_enabled)) {
                if (ecdVar2 instanceof fcd) {
                    fcd fcdVar2 = (fcd) ecdVar2;
                    if (fcdVar2.can_enable_backup) {
                        p65 p65Var2 = F.c;
                        if (p65Var2 != null) {
                        }
                    }
                }
                zef e2 = zef.e(4, md6.M0(2131742484, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (y55 y55Var : list) {
                        if (y55Var.e) {
                            boolean z2 = i21.a;
                        } else {
                            if (z) {
                                arrayList.add(zef.E(null));
                                arrayList.add(zef.v(md6.M0(2131742373, null)));
                                z = false;
                            }
                            String str = y55Var.a;
                            long j = y55Var.c;
                            int i = y55Var.b;
                            boolean z3 = y55Var.e;
                            int i2 = d2g.b;
                            zef M = zef.M(d2g.class);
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
                    arrayList.add(zef.E(md6.M0(2131742372, null)));
                    return;
                }
                return;
            }
            arrayList.add(zef.v(md6.M0(2131742470, null)));
            ecd ecdVar3 = F.e;
            if (!(ecdVar3 instanceof fcd) ? false : ((fcd) ecdVar3).backup_enabled) {
                zef e3 = zef.e(3, md6.M0(2131742479, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(zef.E(md6.M0(2131742532, null)));
            } else {
                zef e4 = zef.e(2, md6.M0(2131742471, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(zef.E(md6.M0(2131742535, null)));
            }
            zef e22 = zef.e(4, md6.M0(2131742484, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131742423, null);
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        byte b = 1;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (!F.f()) {
                t0(getParentActivity(), getResourceProvider(), new z1g(this, (byte) 0));
                return;
            }
            y1g y1gVar = new y1g();
            y1gVar.s = F.G();
            presentFragment(y1gVar);
            return;
        }
        if (i == 3) {
            c F2 = c.F(this.currentAccount);
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(500L);
            b2g b2gVar = new b2g(this, bfVar, F2);
            c.V("emulate disable backup: when ready");
            of4 of4Var = new of4(F2, b2gVar, (byte) 28);
            if (!F2.R() || F2.f == null) {
                F2.y.add(new WeakReference(of4Var));
                return;
            } else {
                of4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c F3 = c.F(this.currentAccount);
            z1g z1gVar = new z1g(this, b);
            c.V("enable backup: when ready...");
            F3.H0(new of4(F3, z1gVar, (byte) 26));
            return;
        }
        if (i != 4) {
            if (zefVar.J(d2g.class)) {
                String charSequence = zefVar.m.toString();
                t0(getParentActivity(), getResourceProvider(), new mv0((Object) this, (Object) c.F(this.currentAccount), (Object) charSequence, (Object) new p65(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = md6.M0(2131742482, null);
        String M02 = md6.M0(2131742483, null);
        boolean z = i21.a;
        bf f0 = sk.f0(parentActivity, M0, M02, null, md6.M0(2131742485, null), new z1g(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, f0.m1);
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        szf.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void k0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = i21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = md6.M0(2131742353, null);
        alertDialog$Builder.j(md6.M0(2131742495, null), new k78((Object) this, (Object) bool, (Object) F, (byte) 22));
        alertDialog$Builder.g(md6.M0(2131742435, null), new ttf(this, bool, (byte) 1));
        alertDialog$Builder.o();
    }

    public final void l0(xjf xjfVar, p65 p65Var, z55 z55Var) {
        if (z55Var == null) {
            xjfVar.a("STORAGE_FAILED");
            return;
        }
        xjfVar.a(null);
        ArrayList i = z55Var.i();
        Activity parentActivity = getParentActivity();
        ave aveVar = this.resourceProvider;
        boolean z = i21.a;
        s0(parentActivity, i, aveVar, new nsf(this, p65Var, (byte) 28));
    }

    public final void m0(xjf xjfVar, z55 z55Var, String str) {
        if (str != null) {
            xjfVar.a(str);
        } else if (z55Var == null) {
            xjfVar.a("WORDS_NULL");
        } else {
            xjfVar.a(null);
            s0(getParentActivity(), z55Var.i(), this.resourceProvider, null);
        }
    }

    public final void n0(xjf xjfVar) {
        c.F(this.currentAccount).H(true, false, false, new pa7(this, xjfVar, (byte) 22));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((w55) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
