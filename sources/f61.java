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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f61 extends i8f implements ax7 {
    public static ze f;
    public final /* synthetic */ byte e;

    public /* synthetic */ f61(byte b) {
        this.e = b;
    }

    public static int l0(ArrayList arrayList) {
        char c = 65535;
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            cnc cncVar = (cnc) arrayList.get(i);
            if (!(cncVar instanceof fnc)) {
                if (!(cncVar instanceof mnc)) {
                    if (!(cncVar instanceof jnc)) {
                        if (!(cncVar instanceof onc)) {
                            if (!(cncVar instanceof inc) && c == 65535) {
                                c = cncVar instanceof dnc ? (char) 0 : cncVar instanceof knc ? (char) 1 : (char) 2;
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
    public static void p0(Activity activity, int i, eub eubVar, ule uleVar) {
        e R = LaunchActivity.R();
        Activity X = nm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof uwa) && ((uwa) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        ?? efVar = z ? new ef(0, uleVar, activity) : new AlertDialog$Builder(0, uleVar, activity);
        String M0 = fj6.M0(2131752642, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        c61 c61Var = new c61(activity, uleVar, (byte) 0);
        zz6.e0(i).P(nm.H0(), true);
        c61Var.setInputType(49153);
        c61Var.setTextSize(1, 18.0f);
        c61Var.setText(eubVar.title);
        int i2 = yle.d5;
        ane.X(c61Var, i2, uleVar);
        ane.l(c61Var, 34, yle.Gi, uleVar);
        ane.l(c61Var, 30, yle.He, null);
        c61Var.setHintText(fj6.M0(2131752644, null));
        c61Var.setSingleLine(true);
        c61Var.setFocusable(true);
        ane.F(c61Var, yle.e6, yle.f6, yle.j7, uleVar);
        c61Var.setImeOptions(6);
        c61Var.setBackgroundDrawable(null);
        c61Var.setPadding(0, 0, nm.M(42.0f), 0);
        LinearLayout m = sh4.m(activity, 1);
        TextView textView = new TextView(activity);
        ane.X(textView, i2, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131752643, null));
        m.addView(textView, euh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(c61Var, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.n(m);
        zeVar.a = nm.M(292.0f);
        c61Var.setOnEditorActionListener(new sg(c61Var, i, eubVar, zeVarArr, currentFocus, (byte) 1));
        efVar.j(fj6.M0(2131751277, null), new tg(c61Var, i, eubVar, b));
        efVar.g(fj6.M0(2131752532, null), new pn0((byte) 16));
        if (z) {
            f = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new a61(currentFocus, b2));
            f.setOnShowListener(new ci(c61Var, (byte) 2));
            f.r(250L);
        } else {
            zeVar.S = new x0(currentFocus, c61Var, (byte) 13);
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new n1(c61Var, (byte) 9));
            zeVarArr[0].setOnShowListener(new b61(currentFocus, c61Var, b2));
            zeVarArr[0].show();
        }
        zeVarArr[0].n0 = false;
        c61Var.setSelection(c61Var.getText().length());
    }

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.e) {
            case 0:
                setHasOwnBackground(true);
                super.createView(context);
                this.simpleActionBar.setTitle(fj6.M0(2131752653, null));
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        xa xaVar;
        switch (this.e) {
            case 0:
                if (i != 128 && i != 50) {
                    if (i != 129) {
                        if (i == 130) {
                            j61.d(this.currentAccount).a(this, ((eub) objArr[0]).link);
                            break;
                        }
                    } else {
                        eub eubVar = (eub) objArr[0];
                        Bundle i3 = y69.i(6, "chatMode");
                        i3.putString("business_link", eubVar.link);
                        presentFragment(new yv1(i3));
                        break;
                    }
                } else {
                    xa xaVar2 = this.a;
                    if (xaVar2 != null && (f8fVar = xaVar2.j3) != null) {
                        f8fVar.O(true);
                        break;
                    }
                }
                break;
            default:
                if (i == 260 && (xaVar = this.a) != null) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        switch (this.e) {
            case 0:
                return this.a;
            default:
                return super.getListViewForSimpleGlass();
        }
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        oke okeVar = null;
        int i = 0;
        switch (this.e) {
            case 0:
                String M0 = fj6.M0(2131752653, null);
                String M02 = fj6.M0(2131752646, null);
                v6f v6fVar = new v6f(2);
                v6fVar.m = M0;
                v6fVar.p = M02;
                v6fVar.k = R.raw.biz_links;
                arrayList.add(v6fVar);
                f8fVar.V();
                j61 d = j61.d(this.currentAccount);
                if (d.b.size() < mk7.w1(d.a).r4.E2.f()) {
                    v6f c = v6f.c(1, R.drawable.menu_link_create, fj6.M0(2131752652, null));
                    c.r = true;
                    arrayList.add(c);
                }
                ArrayList arrayList2 = j61.d(this.currentAccount).b;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    e61 e61Var = new e61();
                    e61Var.a = (eub) obj;
                    v6f v6fVar2 = new v6f(29);
                    v6fVar2.H = e61Var;
                    arrayList.add(v6fVar2);
                }
                f8fVar.U();
                k2d f2 = t9f.h(this.currentAccount).f();
                String k = h50.k(new StringBuilder(), mk7.w1(this.currentAccount).S2, "/");
                ArrayList arrayList3 = new ArrayList(2);
                String p = faf.p(f2);
                if (p != null) {
                    arrayList3.add(k.concat(p));
                }
                ArrayList v = jx2.r(this.currentAccount).v(6);
                ArrayList v2 = jx2.r(this.currentAccount).v(7);
                if (!TextUtils.isEmpty(f2.phone) && v != null && v2 != null && (l0(v) != 1 || l0(v2) != 2)) {
                    StringBuilder l = h50.l(k, "+");
                    l.append(f2.phone);
                    arrayList3.add(l.toString());
                }
                if (!arrayList3.isEmpty()) {
                    String a0 = arrayList3.size() == 2 ? fj6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : fj6.a0(null, null, 2131752648, arrayList3.get(0));
                    SpannableString spannableString = new SpannableString(a0);
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        String str = (String) obj2;
                        int indexOf = a0.indexOf(str);
                        if (indexOf > -1) {
                            jj jjVar = new jj(h50.i("https://", str), okeVar);
                            jjVar.f = this;
                            spannableString.setSpan(jjVar, indexOf, str.length() + indexOf, 33);
                        }
                    }
                    arrayList.add(v6f.E(spannableString));
                    break;
                }
                break;
            default:
                uc5 uc5Var = c.F(this.currentAccount).g;
                if (!uc5Var.d.isEmpty()) {
                    arrayList.add(v6f.v(fj6.M0(2131742615, null)));
                }
                ArrayList arrayList4 = uc5Var.d;
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    int i3 = ewf.b;
                    v6f M = v6f.M(ewf.class);
                    M.H = (lvc) obj3;
                    arrayList.add(M);
                }
                arrayList.add(v6f.E(fj6.M0(2131742563, null)));
                break;
        }
    }

    @Override // i8f
    public final CharSequence i0() {
        switch (this.e) {
            case 0:
                return fj6.M0(2131752653, null);
            default:
                return fj6.M0(2131742564, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.e;
        return true;
    }

    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        z4d z4dVar;
        byte b = 1;
        switch (this.e) {
            case 0:
                if (v6fVar.d != 1) {
                    if (v6fVar.a == 29) {
                        Object obj = v6fVar.H;
                        if (obj instanceof e61) {
                            Bundle i = y69.i(6, "chatMode");
                            i.putString("business_link", ((e61) obj).a.link);
                            presentFragment(new yv1(i));
                            break;
                        }
                    }
                } else {
                    j61 d = j61.d(this.currentAccount);
                    vmd vmdVar = new vmd();
                    u4c u4cVar = new u4c();
                    vmdVar.link = u4cVar;
                    u4cVar.message = "";
                    ConnectionsManager.getInstance(d.a).sendRequest(vmdVar, new h61(d, b));
                    break;
                }
                break;
            default:
                Object obj2 = v6fVar.H;
                if (obj2 instanceof lvc) {
                    lvc lvcVar = (lvc) obj2;
                    Activity parentActivity = getParentActivity();
                    ule resourceProvider = getResourceProvider();
                    duf dufVar = new duf(this, lvcVar, (byte) 3);
                    LinearLayout m = sh4.m(parentActivity, 1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setImageResource(R.drawable.ic_ab_close);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i2 = yle.c6;
                    qw9 d0 = yle.d0(yle.u0(i2, resourceProvider), 1, -1);
                    wme M = ane.M(i2);
                    imageView.setBackground(d0);
                    ane.j(imageView, d0, null, M, resourceProvider);
                    int i3 = yle.A6;
                    ane.s(imageView, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
                    u0i.a(imageView);
                    frameLayout.addView(imageView, euh.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
                    cg0 cg0Var = new cg0(parentActivity);
                    cg0Var.setRoundRadius(nm.M(38.0f));
                    ivc ivcVar = lvcVar.manifest;
                    if (ivcVar != null && (z4dVar = ivcVar.icon) != null) {
                        cg0Var.q(au5.p(wyf.c(z4dVar)), "76_76", null, lvcVar.manifest);
                    }
                    frameLayout.addView(cg0Var, euh.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                    m.addView(frameLayout, euh.o(-1, -2));
                    TextView textView = new TextView(parentActivity);
                    textView.setTypeface(nm.o());
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(17);
                    ivc ivcVar2 = lvcVar.manifest;
                    textView.setText(ivcVar2 != null ? ivcVar2.name : fj6.M0(2131742566, null));
                    ane.X(textView, i3, resourceProvider);
                    m.addView(textView, euh.t(-2, -2, 49, 36, 16, 36, 0));
                    ivc ivcVar3 = lvcVar.manifest;
                    String L0 = nm.L0(ivcVar3 != null ? ivcVar3.url : null, false);
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(parentActivity);
                        nu8.w(textView2, 1, 14.0f);
                        ane.X(textView2, yle.xi, resourceProvider);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) L0);
                        textView2.setText(spannableStringBuilder);
                        m.addView(textView2, euh.t(-2, -2, 49, 36, 6, 36, 0));
                    }
                    TextView textView3 = new TextView(parentActivity);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(17);
                    textView3.setText(fj6.M0(2131742565, null));
                    ane.X(textView3, i3, resourceProvider);
                    m.addView(textView3, euh.t(-2, -2, 49, 36, 16, 36, 28));
                    w61 w61Var = new w61(resourceProvider, parentActivity, true);
                    w61Var.setRoundRadius(24);
                    w61Var.setText(fj6.M0(2131742538, null));
                    int i4 = yle.k7;
                    w61Var.setColor(yle.u0(i4, resourceProvider));
                    if (w61Var.getBackground() != null) {
                        Drawable background = w61Var.getBackground();
                        wme M2 = ane.M(i4);
                        w61Var.setBackground(background);
                        ane.j(w61Var, background, M2, null, resourceProvider);
                    }
                    m.addView(w61Var, euh.t(-1, 44, 1, 16, 0, 16, 16));
                    kt7 kt7Var = new kt7(parentActivity, m, resourceProvider);
                    kt7Var.show();
                    imageView.setOnClickListener(new yb5(kt7Var, b));
                    w61Var.setOnClickListener(new th((Object) w61Var, (Object) dufVar, (Object) kt7Var, (Object) resourceProvider, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
        final byte b = 0;
        switch (this.e) {
            case 0:
                if (v6fVar.a != 29) {
                    return false;
                }
                Object obj = v6fVar.H;
                if (!(obj instanceof e61)) {
                    return false;
                }
                final eub eubVar = ((e61) obj).a;
                h16 K = h16.K(this, view);
                K.b(R.drawable.msg_copy, fj6.M0(2131751690, null), new nt0(eubVar, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, fj6.M0(2131748561, null), new Runnable(this) { // from class: z51
                    public final /* synthetic */ f61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        eub eubVar2 = eubVar;
                        f61 f61Var = this.b;
                        switch (b3) {
                            case 0:
                                f61Var.n0(eubVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f61Var.getResourceProvider(), f61Var.getParentActivity());
                                String M0 = fj6.M0(2131752650, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131752651, null);
                                alertDialog$Builder.j(fj6.M0(2131745852, null), new z11(f61Var, eubVar2, (byte) 2));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                f61Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, f61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(f61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", eubVar2.link);
                                f61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, fj6.M0(2131745809, null), new Runnable(this) { // from class: z51
                    public final /* synthetic */ f61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        eub eubVar2 = eubVar;
                        f61 f61Var = this.b;
                        switch (b3) {
                            case 0:
                                f61Var.n0(eubVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f61Var.getResourceProvider(), f61Var.getParentActivity());
                                String M0 = fj6.M0(2131752650, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131752651, null);
                                alertDialog$Builder.j(fj6.M0(2131745852, null), new z11(f61Var, eubVar2, (byte) 2));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                f61Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, f61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(f61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", eubVar2.link);
                                f61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, fj6.M0(2131751521, null), new Runnable(this) { // from class: z51
                    public final /* synthetic */ f61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        eub eubVar2 = eubVar;
                        f61 f61Var = this.b;
                        switch (b32) {
                            case 0:
                                f61Var.n0(eubVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f61Var.getResourceProvider(), f61Var.getParentActivity());
                                String M0 = fj6.M0(2131752650, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131752651, null);
                                alertDialog$Builder.j(fj6.M0(2131745852, null), new z11(f61Var, eubVar2, (byte) 2));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                f61Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, f61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(f61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", eubVar2.link);
                                f61Var.startActivityForResult(intent, 500);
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

    public final void m0(lvc lvcVar, ubf ubfVar) {
        uc5 uc5Var = c.F(this.currentAccount).g;
        uc5Var.getClass();
        nm.h3(new oj4((Object) uc5Var, (Object) lvcVar, (Object) ubfVar, (byte) 15));
    }

    public final void n0(eub eubVar) {
        p0(getParentActivity(), this.currentAccount, eubVar, this.resourceProvider);
    }

    public final /* synthetic */ void o0(eub eubVar) {
        j61.d(this.currentAccount).a(this, eubVar.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        switch (this.e) {
            case 0:
                ze zeVar = f;
                if (zeVar != null && zeVar.isShowing()) {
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
                getNotificationCenter().b(this, ex7.M1);
                getNotificationCenter().b(this, ex7.N1);
                getNotificationCenter().b(this, 50);
                j61 d = j61.d(this.currentAccount);
                if (d.d) {
                    d.e(false, true);
                } else {
                    d.e(true, true);
                }
                jx2.r(this.currentAccount).D(false);
                break;
            default:
                getNotificationCenter().b(this, ex7.i4);
                break;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.e) {
            case 0:
                getNotificationCenter().n(this, 128);
                getNotificationCenter().n(this, ex7.M1);
                getNotificationCenter().n(this, ex7.N1);
                getNotificationCenter().n(this, 50);
                o41.e();
                super.onFragmentDestroy();
                break;
            default:
                getNotificationCenter().n(this, ex7.i4);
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
