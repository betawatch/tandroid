// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t51 extends mgf implements ss7 {
    public static bf f;
    public final /* synthetic */ byte e;

    public /* synthetic */ t51(byte b) {
        this.e = b;
    }

    public static int k0(ArrayList arrayList) {
        char c = 65535;
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            ypc ypcVar = (ypc) arrayList.get(i);
            if (!(ypcVar instanceof bqc)) {
                if (!(ypcVar instanceof iqc)) {
                    if (!(ypcVar instanceof fqc)) {
                        if (!(ypcVar instanceof kqc)) {
                            if (!(ypcVar instanceof eqc) && c == 65535) {
                                c = ypcVar instanceof zpc ? (char) 0 : ypcVar instanceof gqc ? (char) 1 : (char) 2;
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (c == 0 || (c == 65535 && z)) {
            return 0;
        }
        return c == 2 ? 2 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public static void o0(Activity activity, int i, lnb lnbVar, wue wueVar) {
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof cqa) && ((cqa) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        ?? gfVar = z ? new gf(0, wueVar, activity) : new AlertDialog$Builder(0, wueVar, activity);
        String M0 = rf6.M0(2131752642, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        q51 q51Var = new q51(activity, wueVar, (byte) 0);
        cw6.e0(i).P(pm.H0(), true);
        q51Var.setInputType(49153);
        q51Var.setTextSize(1, 18.0f);
        q51Var.setText(lnbVar.title);
        int i2 = ave.d5;
        bwe.X(q51Var, i2, wueVar);
        bwe.l(q51Var, 34, ave.Gi, wueVar);
        bwe.l(q51Var, 30, ave.He, null);
        q51Var.setHintText(rf6.M0(2131752644, null));
        q51Var.setSingleLine(true);
        q51Var.setFocusable(true);
        bwe.F(q51Var, ave.e6, ave.f6, ave.j7, wueVar);
        q51Var.setImeOptions(6);
        q51Var.setBackgroundDrawable(null);
        q51Var.setPadding(0, 0, pm.M(42.0f), 0);
        LinearLayout n = of4.n(activity, 1);
        TextView textView = new TextView(activity);
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131752643, null));
        n.addView(textView, g2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        n.addView(q51Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.n(n);
        bfVar.a = pm.M(292.0f);
        q51Var.setOnEditorActionListener(new tg(q51Var, i, lnbVar, bfVarArr, currentFocus, (byte) 1));
        gfVar.j(rf6.M0(2131751277, null), new ug(q51Var, i, lnbVar, b));
        gfVar.g(rf6.M0(2131752532, null), new jn0((byte) 16));
        if (z) {
            f = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new o51(currentFocus, b2));
            f.setOnShowListener(new fi(q51Var, (byte) 2));
            f.r(250L);
        } else {
            bfVar.S = new x0(currentFocus, q51Var, (byte) 13);
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new n1(q51Var, (byte) 9));
            bfVarArr[0].setOnShowListener(new p51(currentFocus, q51Var, b2));
            bfVarArr[0].show();
        }
        bfVarArr[0].n0 = false;
        q51Var.setSelection(q51Var.getText().length());
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.e) {
            case 0:
                setHasOwnBackground(true);
                super.createView(context);
                this.simpleActionBar.setTitle(rf6.M0(2131752653, null));
                this.b.setBackground(null);
                this.a.z1();
                this.a.setSectionsDrawBackground(true);
                this.a.j3.r = false;
                break;
            default:
                this.fragmentView = super.createView(context);
                this.actionBar.setAdaptiveBackground(this.a);
                this.a.z1();
                this.a.setClipToPadding(false);
                break;
        }
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        za zaVar;
        switch (this.e) {
            case 0:
                if (i != 128 && i != 50) {
                    if (i != 129) {
                        if (i == 130) {
                            x51.d(this.currentAccount).a(this, ((lnb) objArr[0]).link);
                            break;
                        }
                    } else {
                        lnb lnbVar = (lnb) objArr[0];
                        Bundle h = dd8.h(6, "chatMode");
                        h.putString("business_link", lnbVar.link);
                        presentFragment(new wu1(h));
                        break;
                    }
                } else {
                    za zaVar2 = this.a;
                    if (zaVar2 != null && (kgfVar = zaVar2.j3) != null) {
                        kgfVar.O(true);
                        break;
                    }
                }
                break;
            default:
                if (i == 260 && (zaVar = this.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        qte qteVar = null;
        int i = 0;
        switch (this.e) {
            case 0:
                String M0 = rf6.M0(2131752653, null);
                String M02 = rf6.M0(2131752646, null);
                aff affVar = new aff(2);
                affVar.m = M0;
                affVar.p = M02;
                affVar.k = R.raw.biz_links;
                arrayList.add(affVar);
                kgfVar.V();
                x51 d = x51.d(this.currentAccount);
                if (d.b.size() < gg7.w1(d.a).r4.E2.f()) {
                    aff c = aff.c(1, R.drawable.menu_link_create, rf6.M0(2131752652, null));
                    c.r = true;
                    arrayList.add(c);
                }
                ArrayList arrayList2 = x51.d(this.currentAccount).b;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    s51 s51Var = new s51();
                    s51Var.a = (lnb) obj;
                    aff affVar2 = new aff(29);
                    affVar2.H = s51Var;
                    arrayList.add(affVar2);
                }
                kgfVar.U();
                s8d f2 = zhf.h(this.currentAccount).f();
                String k = c50.k(new StringBuilder(), gg7.w1(this.currentAccount).S2, "/");
                ArrayList arrayList3 = new ArrayList(2);
                String p = iif.p(f2);
                if (p != null) {
                    arrayList3.add(k.concat(p));
                }
                ArrayList v = uv2.r(this.currentAccount).v(6);
                ArrayList v2 = uv2.r(this.currentAccount).v(7);
                if (!TextUtils.isEmpty(f2.phone) && v != null && v2 != null && (k0(v) != 1 || k0(v2) != 2)) {
                    StringBuilder l = c50.l(k, "+");
                    l.append(f2.phone);
                    arrayList3.add(l.toString());
                }
                if (!arrayList3.isEmpty()) {
                    String a0 = arrayList3.size() == 2 ? rf6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : rf6.a0(null, null, 2131752648, arrayList3.get(0));
                    SpannableString spannableString = new SpannableString(a0);
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        String str = (String) obj2;
                        int indexOf = a0.indexOf(str);
                        if (indexOf > -1) {
                            lj ljVar = new lj(c50.i("https://", str), qteVar);
                            ljVar.f = this;
                            spannableString.setSpan(ljVar, indexOf, str.length() + indexOf, 33);
                        }
                    }
                    arrayList.add(aff.E(spannableString));
                    break;
                }
                break;
            default:
                aa5 aa5Var = c.F(this.currentAccount).g;
                if (!aa5Var.d.isEmpty()) {
                    arrayList.add(aff.v(rf6.M0(2131742613, null)));
                }
                ArrayList arrayList4 = aa5Var.d;
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    int i3 = y3g.b;
                    aff M = aff.M(y3g.class);
                    M.H = (u1d) obj3;
                    arrayList.add(M);
                }
                arrayList.add(aff.E(rf6.M0(2131742561, null)));
                break;
        }
    }

    @Override // mgf
    public final CharSequence f0() {
        switch (this.e) {
            case 0:
                return rf6.M0(2131752653, null);
            default:
                return rf6.M0(2131742562, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        switch (this.e) {
            case 0:
                return this.a;
            default:
                return super.getListViewForSimpleGlass();
        }
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        ocd ocdVar;
        byte b = 1;
        switch (this.e) {
            case 0:
                if (affVar.d != 1) {
                    if (affVar.a == 29) {
                        Object obj = affVar.H;
                        if (obj instanceof s51) {
                            Bundle h = dd8.h(6, "chatMode");
                            h.putString("business_link", ((s51) obj).a.link);
                            presentFragment(new wu1(h));
                            break;
                        }
                    }
                } else {
                    x51 d = x51.d(this.currentAccount);
                    xvd xvdVar = new xvd();
                    yzb yzbVar = new yzb();
                    xvdVar.link = yzbVar;
                    yzbVar.message = "";
                    ConnectionsManager.getInstance(d.a).sendRequest(xvdVar, new v51(d, b));
                    break;
                }
                break;
            default:
                Object obj2 = affVar.H;
                if (obj2 instanceof u1d) {
                    u1d u1dVar = (u1d) obj2;
                    Activity parentActivity = getParentActivity();
                    wue resourceProvider = getResourceProvider();
                    b2g b2gVar = new b2g(this, u1dVar, (byte) 3);
                    LinearLayout n = of4.n(parentActivity, 1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setImageResource(R.drawable.ic_ab_close);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i = ave.c6;
                    rq9 d0 = ave.d0(ave.u0(i, resourceProvider), 1, -1);
                    xve M = bwe.M(i);
                    imageView.setBackground(d0);
                    bwe.j(imageView, d0, null, M, resourceProvider);
                    int i2 = ave.A6;
                    bwe.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
                    u8i.a(imageView);
                    frameLayout.addView(imageView, g2i.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
                    wf0 wf0Var = new wf0(parentActivity);
                    wf0Var.setRoundRadius(pm.M(38.0f));
                    r1d r1dVar = u1dVar.manifest;
                    if (r1dVar != null && (ocdVar = r1dVar.icon) != null) {
                        wf0Var.q(tq5.p(o6g.c(ocdVar)), "76_76", null, u1dVar.manifest);
                    }
                    frameLayout.addView(wf0Var, g2i.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                    n.addView(frameLayout, g2i.o(-1, -2));
                    TextView textView = new TextView(parentActivity);
                    textView.setTypeface(pm.o());
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(17);
                    r1d r1dVar2 = u1dVar.manifest;
                    textView.setText(r1dVar2 != null ? r1dVar2.name : rf6.M0(2131742564, null));
                    bwe.X(textView, i2, resourceProvider);
                    n.addView(textView, g2i.t(-2, -2, 49, 36, 16, 36, 0));
                    r1d r1dVar3 = u1dVar.manifest;
                    String L0 = pm.L0(r1dVar3 != null ? r1dVar3.url : null, false);
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(parentActivity);
                        qp8.w(textView2, 1, 14.0f);
                        bwe.X(textView2, ave.xi, resourceProvider);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) L0);
                        textView2.setText(spannableStringBuilder);
                        n.addView(textView2, g2i.t(-2, -2, 49, 36, 6, 36, 0));
                    }
                    TextView textView3 = new TextView(parentActivity);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(17);
                    textView3.setText(rf6.M0(2131742563, null));
                    bwe.X(textView3, i2, resourceProvider);
                    n.addView(textView3, g2i.t(-2, -2, 49, 36, 16, 36, 28));
                    k61 k61Var = new k61(resourceProvider, parentActivity, true);
                    k61Var.setRoundRadius(24);
                    k61Var.setText(rf6.M0(2131742536, null));
                    int i3 = ave.k7;
                    k61Var.setColor(ave.u0(i3, resourceProvider));
                    if (k61Var.getBackground() != null) {
                        Drawable background = k61Var.getBackground();
                        xve M2 = bwe.M(i3);
                        k61Var.setBackground(background);
                        bwe.j(k61Var, background, M2, null, resourceProvider);
                    }
                    n.addView(k61Var, g2i.t(-1, 44, 1, 16, 0, 16, 16));
                    ep7 ep7Var = new ep7(parentActivity, n, resourceProvider);
                    ep7Var.show();
                    imageView.setOnClickListener(new e95(ep7Var, b));
                    k61Var.setOnClickListener(new vh((Object) k61Var, (Object) b2gVar, (Object) ep7Var, (Object) resourceProvider, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.e;
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        final byte b = 0;
        switch (this.e) {
            case 0:
                if (affVar.a != 29) {
                    return false;
                }
                Object obj = affVar.H;
                if (!(obj instanceof s51)) {
                    return false;
                }
                final lnb lnbVar = ((s51) obj).a;
                wx5 K = wx5.K(this, view);
                K.b(R.drawable.msg_copy, rf6.M0(2131751690, null), new ct0(lnbVar, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, rf6.M0(2131748561, null), new Runnable(this) { // from class: n51
                    public final /* synthetic */ t51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        lnb lnbVar2 = lnbVar;
                        t51 t51Var = this.b;
                        switch (b3) {
                            case 0:
                                t51Var.m0(lnbVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t51Var.getResourceProvider(), t51Var.getParentActivity());
                                String M0 = rf6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = rf6.M0(2131752651, null);
                                alertDialog$Builder.j(rf6.M0(2131745852, null), new o11(t51Var, lnbVar2, (byte) 2));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                t51Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, t51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(t51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", lnbVar2.link);
                                t51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, rf6.M0(2131745809, null), new Runnable(this) { // from class: n51
                    public final /* synthetic */ t51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        lnb lnbVar2 = lnbVar;
                        t51 t51Var = this.b;
                        switch (b3) {
                            case 0:
                                t51Var.m0(lnbVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t51Var.getResourceProvider(), t51Var.getParentActivity());
                                String M0 = rf6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = rf6.M0(2131752651, null);
                                alertDialog$Builder.j(rf6.M0(2131745852, null), new o11(t51Var, lnbVar2, (byte) 2));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                t51Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, t51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(t51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", lnbVar2.link);
                                t51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new Runnable(this) { // from class: n51
                    public final /* synthetic */ t51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        lnb lnbVar2 = lnbVar;
                        t51 t51Var = this.b;
                        switch (b32) {
                            case 0:
                                t51Var.m0(lnbVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t51Var.getResourceProvider(), t51Var.getParentActivity());
                                String M0 = rf6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = rf6.M0(2131752651, null);
                                alertDialog$Builder.j(rf6.M0(2131745852, null), new o11(t51Var, lnbVar2, (byte) 2));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                t51Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, t51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(t51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", lnbVar2.link);
                                t51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                K.Z(this.a.c1(view, false));
                K.c0();
                return true;
            default:
                return false;
        }
    }

    public final void l0(u1d u1dVar, yjf yjfVar) {
        aa5 aa5Var = c.F(this.currentAccount).g;
        aa5Var.getClass();
        pm.h3(new ih4((Object) aa5Var, (Object) u1dVar, (Object) yjfVar, (byte) 15));
    }

    public final void m0(lnb lnbVar) {
        o0(getParentActivity(), this.currentAccount, lnbVar, this.resourceProvider);
    }

    public final /* synthetic */ void n0(lnb lnbVar) {
        x51.d(this.currentAccount).a(this, lnbVar.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        switch (this.e) {
            case 0:
                bf bfVar = f;
                if (bfVar != null && bfVar.isShowing()) {
                    if (z) {
                        f.dismiss();
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        switch (this.e) {
            case 0:
                getNotificationCenter().b(this, 128);
                getNotificationCenter().b(this, ws7.M1);
                getNotificationCenter().b(this, ws7.N1);
                getNotificationCenter().b(this, 50);
                x51 d = x51.d(this.currentAccount);
                if (d.d) {
                    d.e(false, true);
                } else {
                    d.e(true, true);
                }
                uv2.r(this.currentAccount).D(false);
                break;
            default:
                getNotificationCenter().b(this, ws7.i4);
                break;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.e) {
            case 0:
                getNotificationCenter().n(this, 128);
                getNotificationCenter().n(this, ws7.M1);
                getNotificationCenter().n(this, ws7.N1);
                getNotificationCenter().n(this, 50);
                c41.e();
                super.onFragmentDestroy();
                break;
            default:
                getNotificationCenter().n(this, ws7.i4);
                super.onFragmentDestroy();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        switch (this.e) {
            case 1:
                this.a.setPadding(0, 0, 0, i4);
                this.a.setClipToPadding(false);
                break;
            default:
                super.onInsets(i, i2, i3, i4);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        switch (this.e) {
            case 0:
                return true;
            default:
                return super.useSimpleActionBar();
        }
    }
}
