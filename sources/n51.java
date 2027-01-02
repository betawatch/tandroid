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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n51 extends lgf implements fq7 {
    public static bf f;
    public final /* synthetic */ byte e;

    public /* synthetic */ n51(byte b) {
        this.e = b;
    }

    public static int j0(ArrayList arrayList) {
        char c = 65535;
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            hpc hpcVar = (hpc) arrayList.get(i);
            if (!(hpcVar instanceof kpc)) {
                if (!(hpcVar instanceof rpc)) {
                    if (!(hpcVar instanceof opc)) {
                        if (!(hpcVar instanceof tpc)) {
                            if (!(hpcVar instanceof npc) && c == 65535) {
                                c = hpcVar instanceof ipc ? (char) 0 : hpcVar instanceof ppc ? (char) 1 : (char) 2;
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
    public static void n0(Activity activity, int i, cib cibVar, ave aveVar) {
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof gla) && ((gla) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        ?? gfVar = z ? new gf(0, aveVar, activity) : new AlertDialog$Builder(0, aveVar, activity);
        String M0 = md6.M0(2131752642, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        k51 k51Var = new k51(activity, aveVar, (byte) 0);
        ut6.e0(i).P(pm.H0(), true);
        k51Var.setInputType(49153);
        k51Var.setTextSize(1, 18.0f);
        k51Var.setText(cibVar.title);
        int i2 = eve.d5;
        fwe.X(k51Var, i2, aveVar);
        fwe.l(k51Var, 34, eve.Gi, aveVar);
        fwe.l(k51Var, 30, eve.He, null);
        k51Var.setHintText(md6.M0(2131752644, null));
        k51Var.setSingleLine(true);
        k51Var.setFocusable(true);
        fwe.F(k51Var, eve.e6, eve.f6, eve.j7, aveVar);
        k51Var.setImeOptions(6);
        k51Var.setBackgroundDrawable(null);
        k51Var.setPadding(0, 0, pm.M(42.0f), 0);
        LinearLayout n = vd4.n(activity, 1);
        TextView textView = new TextView(activity);
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131752643, null));
        n.addView(textView, f2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        n.addView(k51Var, f2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.n(n);
        bfVar.a = pm.M(292.0f);
        k51Var.setOnEditorActionListener(new wg(k51Var, i, cibVar, bfVarArr, currentFocus, (byte) 1));
        gfVar.j(md6.M0(2131751277, null), new xg(k51Var, i, cibVar, b));
        gfVar.g(md6.M0(2131752532, null), new gn0((byte) 16));
        if (z) {
            f = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new i51(currentFocus, b2));
            f.setOnShowListener(new gi(k51Var, (byte) 2));
            f.r(250L);
        } else {
            bfVar.S = new x0(currentFocus, k51Var, (byte) 13);
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new n1(k51Var, (byte) 9));
            bfVarArr[0].setOnShowListener(new j51(currentFocus, k51Var, b2));
            bfVarArr[0].show();
        }
        bfVarArr[0].n0 = false;
        k51Var.setSelection(k51Var.getText().length());
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.e) {
            case 0:
                setHasOwnBackground(true);
                super.createView(context);
                this.simpleActionBar.setTitle(md6.M0(2131752653, null));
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        za zaVar;
        switch (this.e) {
            case 0:
                if (i != 128 && i != 50) {
                    if (i != 129) {
                        if (i == 130) {
                            r51.d(this.currentAccount).a(this, ((cib) objArr[0]).link);
                            break;
                        }
                    } else {
                        cib cibVar = (cib) objArr[0];
                        Bundle h = s98.h(6, "chatMode");
                        h.putString("business_link", cibVar.link);
                        presentFragment(new ku1(h));
                        break;
                    }
                } else {
                    za zaVar2 = this.a;
                    if (zaVar2 != null && (jgfVar = zaVar2.j3) != null) {
                        jgfVar.O(true);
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

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        ute uteVar = null;
        int i = 0;
        switch (this.e) {
            case 0:
                String M0 = md6.M0(2131752653, null);
                String M02 = md6.M0(2131752646, null);
                zef zefVar = new zef(2);
                zefVar.m = M0;
                zefVar.p = M02;
                zefVar.k = R.raw.biz_links;
                arrayList.add(zefVar);
                jgfVar.V();
                r51 d = r51.d(this.currentAccount);
                if (d.b.size() < rd7.w1(d.a).r4.E2.f()) {
                    zef c = zef.c(1, R.drawable.menu_link_create, md6.M0(2131752652, null));
                    c.r = true;
                    arrayList.add(c);
                }
                ArrayList arrayList2 = r51.d(this.currentAccount).b;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    m51 m51Var = new m51();
                    m51Var.a = (cib) obj;
                    zef zefVar2 = new zef(29);
                    zefVar2.H = m51Var;
                    arrayList.add(zefVar2);
                }
                jgfVar.U();
                w8d f2 = yhf.h(this.currentAccount).f();
                String k = b50.k(new StringBuilder(), rd7.w1(this.currentAccount).S2, "/");
                ArrayList arrayList3 = new ArrayList(2);
                String p = hif.p(f2);
                if (p != null) {
                    arrayList3.add(k.concat(p));
                }
                ArrayList v = wu2.r(this.currentAccount).v(6);
                ArrayList v2 = wu2.r(this.currentAccount).v(7);
                if (!TextUtils.isEmpty(f2.phone) && v != null && v2 != null && (j0(v) != 1 || j0(v2) != 2)) {
                    StringBuilder l = b50.l(k, "+");
                    l.append(f2.phone);
                    arrayList3.add(l.toString());
                }
                if (!arrayList3.isEmpty()) {
                    String a0 = arrayList3.size() == 2 ? md6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : md6.a0(null, null, 2131752648, arrayList3.get(0));
                    SpannableString spannableString = new SpannableString(a0);
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        String str = (String) obj2;
                        int indexOf = a0.indexOf(str);
                        if (indexOf > -1) {
                            lj ljVar = new lj(b50.i("https://", str), uteVar);
                            ljVar.f = this;
                            spannableString.setSpan(ljVar, indexOf, str.length() + indexOf, 33);
                        }
                    }
                    arrayList.add(zef.E(spannableString));
                    break;
                }
                break;
            default:
                e85 e85Var = c.F(this.currentAccount).g;
                if (!e85Var.d.isEmpty()) {
                    arrayList.add(zef.v(md6.M0(2131742551, null)));
                }
                ArrayList arrayList4 = e85Var.d;
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    int i3 = v3g.b;
                    zef M = zef.M(v3g.class);
                    M.H = (y1d) obj3;
                    arrayList.add(M);
                }
                arrayList.add(zef.E(md6.M0(2131742499, null)));
                break;
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        switch (this.e) {
            case 0:
                return md6.M0(2131752653, null);
            default:
                return md6.M0(2131742500, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        switch (this.e) {
            case 0:
                return this.a;
            default:
                return super.getListViewForSimpleGlass();
        }
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        scd scdVar;
        byte b = 1;
        switch (this.e) {
            case 0:
                if (zefVar.d != 1) {
                    if (zefVar.a == 29) {
                        Object obj = zefVar.H;
                        if (obj instanceof m51) {
                            Bundle h = s98.h(6, "chatMode");
                            h.putString("business_link", ((m51) obj).a.link);
                            presentFragment(new ku1(h));
                            break;
                        }
                    }
                } else {
                    r51 d = r51.d(this.currentAccount);
                    cwd cwdVar = new cwd();
                    dyb dybVar = new dyb();
                    cwdVar.link = dybVar;
                    dybVar.message = "";
                    ConnectionsManager.getInstance(d.a).sendRequest(cwdVar, new p51(d, b));
                    break;
                }
                break;
            default:
                Object obj2 = zefVar.H;
                if (obj2 instanceof y1d) {
                    y1d y1dVar = (y1d) obj2;
                    Activity parentActivity = getParentActivity();
                    ave resourceProvider = getResourceProvider();
                    x1g x1gVar = new x1g(this, y1dVar, (byte) 3);
                    LinearLayout n = vd4.n(parentActivity, 1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setImageResource(R.drawable.ic_ab_close);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i = eve.c6;
                    km9 d0 = eve.d0(eve.u0(i, resourceProvider), 1, -1);
                    bwe M = fwe.M(i);
                    imageView.setBackground(d0);
                    fwe.j(imageView, d0, null, M, resourceProvider);
                    int i2 = eve.A6;
                    fwe.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
                    bai.a(imageView);
                    frameLayout.addView(imageView, f2i.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
                    vf0 vf0Var = new vf0(parentActivity);
                    vf0Var.setRoundRadius(pm.M(38.0f));
                    v1d v1dVar = y1dVar.manifest;
                    if (v1dVar != null && (scdVar = v1dVar.icon) != null) {
                        vf0Var.q(vo5.p(k6g.c(scdVar)), "76_76", null, y1dVar.manifest);
                    }
                    frameLayout.addView(vf0Var, f2i.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                    n.addView(frameLayout, f2i.o(-1, -2));
                    TextView textView = new TextView(parentActivity);
                    textView.setTypeface(pm.o());
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(17);
                    v1d v1dVar2 = y1dVar.manifest;
                    textView.setText(v1dVar2 != null ? v1dVar2.name : md6.M0(2131742502, null));
                    fwe.X(textView, i2, resourceProvider);
                    n.addView(textView, f2i.t(-2, -2, 49, 36, 16, 36, 0));
                    v1d v1dVar3 = y1dVar.manifest;
                    String L0 = pm.L0(v1dVar3 != null ? v1dVar3.url : null, false);
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(parentActivity);
                        qm8.w(textView2, 1, 14.0f);
                        fwe.X(textView2, eve.xi, resourceProvider);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) L0);
                        textView2.setText(spannableStringBuilder);
                        n.addView(textView2, f2i.t(-2, -2, 49, 36, 6, 36, 0));
                    }
                    TextView textView3 = new TextView(parentActivity);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(17);
                    textView3.setText(md6.M0(2131742501, null));
                    fwe.X(textView3, i2, resourceProvider);
                    n.addView(textView3, f2i.t(-2, -2, 49, 36, 16, 36, 28));
                    e61 e61Var = new e61(resourceProvider, parentActivity, true);
                    e61Var.setRoundRadius(24);
                    e61Var.setText(md6.M0(2131742474, null));
                    int i3 = eve.k7;
                    e61Var.setColor(eve.u0(i3, resourceProvider));
                    if (e61Var.getBackground() != null) {
                        Drawable background = e61Var.getBackground();
                        bwe M2 = fwe.M(i3);
                        e61Var.setBackground(background);
                        fwe.j(e61Var, background, M2, null, resourceProvider);
                    }
                    n.addView(e61Var, f2i.t(-1, 44, 1, 16, 0, 16, 16));
                    qm7 qm7Var = new qm7(parentActivity, n, resourceProvider);
                    qm7Var.show();
                    imageView.setOnClickListener(new i75(qm7Var, b));
                    e61Var.setOnClickListener(new xh((Object) e61Var, (Object) x1gVar, (Object) qm7Var, (Object) resourceProvider, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        final byte b = 0;
        switch (this.e) {
            case 0:
                if (zefVar.a != 29) {
                    return false;
                }
                Object obj = zefVar.H;
                if (!(obj instanceof m51)) {
                    return false;
                }
                final cib cibVar = ((m51) obj).a;
                uv5 K = uv5.K(this, view);
                K.b(R.drawable.msg_copy, md6.M0(2131751690, null), new zs0(cibVar, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, md6.M0(2131748561, null), new Runnable(this) { // from class: h51
                    public final /* synthetic */ n51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        cib cibVar2 = cibVar;
                        n51 n51Var = this.b;
                        switch (b3) {
                            case 0:
                                n51Var.l0(cibVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = md6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131752651, null);
                                alertDialog$Builder.j(md6.M0(2131745852, null), new j11(n51Var, cibVar2, (byte) 2));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                n51Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, n51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", cibVar2.link);
                                n51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, md6.M0(2131745809, null), new Runnable(this) { // from class: h51
                    public final /* synthetic */ n51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        cib cibVar2 = cibVar;
                        n51 n51Var = this.b;
                        switch (b3) {
                            case 0:
                                n51Var.l0(cibVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = md6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131752651, null);
                                alertDialog$Builder.j(md6.M0(2131745852, null), new j11(n51Var, cibVar2, (byte) 2));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                n51Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, n51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", cibVar2.link);
                                n51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, md6.M0(2131751521, null), new Runnable(this) { // from class: h51
                    public final /* synthetic */ n51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        cib cibVar2 = cibVar;
                        n51 n51Var = this.b;
                        switch (b32) {
                            case 0:
                                n51Var.l0(cibVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = md6.M0(2131752650, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131752651, null);
                                alertDialog$Builder.j(md6.M0(2131745852, null), new j11(n51Var, cibVar2, (byte) 2));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                n51Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, n51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", cibVar2.link);
                                n51Var.startActivityForResult(intent, 500);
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.e;
        return true;
    }

    public final void k0(y1d y1dVar, xjf xjfVar) {
        e85 e85Var = c.F(this.currentAccount).g;
        e85Var.getClass();
        pm.h3(new pf4((Object) e85Var, (Object) y1dVar, (Object) xjfVar, (byte) 15));
    }

    public final void l0(cib cibVar) {
        n0(getParentActivity(), this.currentAccount, cibVar, this.resourceProvider);
    }

    public final /* synthetic */ void m0(cib cibVar) {
        r51.d(this.currentAccount).a(this, cibVar.link);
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
                getNotificationCenter().b(this, jq7.M1);
                getNotificationCenter().b(this, jq7.N1);
                getNotificationCenter().b(this, 50);
                r51 d = r51.d(this.currentAccount);
                if (d.d) {
                    d.e(false, true);
                } else {
                    d.e(true, true);
                }
                wu2.r(this.currentAccount).D(false);
                break;
            default:
                getNotificationCenter().b(this, jq7.i4);
                break;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.e) {
            case 0:
                getNotificationCenter().n(this, 128);
                getNotificationCenter().n(this, jq7.M1);
                getNotificationCenter().n(this, jq7.N1);
                getNotificationCenter().n(this, 50);
                w31.e();
                super.onFragmentDestroy();
                break;
            default:
                getNotificationCenter().n(this, jq7.i4);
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
