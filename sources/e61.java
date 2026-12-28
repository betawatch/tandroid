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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e61 extends q4f implements uv7 {
    public static ze f;
    public final /* synthetic */ byte e;

    public /* synthetic */ e61(byte b) {
        this.e = b;
    }

    public static int l0(ArrayList arrayList) {
        char c = 65535;
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            kkc kkcVar = (kkc) arrayList.get(i);
            if (!(kkcVar instanceof nkc)) {
                if (!(kkcVar instanceof ukc)) {
                    if (!(kkcVar instanceof rkc)) {
                        if (!(kkcVar instanceof wkc)) {
                            if (!(kkcVar instanceof qkc) && c == 65535) {
                                c = kkcVar instanceof lkc ? (char) 0 : kkcVar instanceof skc ? (char) 1 : (char) 2;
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
    public static void p0(Activity activity, int i, wrb wrbVar, wie wieVar) {
        e R = LaunchActivity.R();
        Activity X = nm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof zua) && ((zua) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        ?? efVar = z ? new ef(0, wieVar, activity) : new AlertDialog$Builder(0, wieVar, activity);
        String M0 = ki6.M0(2131752642, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        b61 b61Var = new b61(activity, wieVar, (byte) 0);
        sy6.e0(i).P(nm.H0(), true);
        b61Var.setInputType(49153);
        b61Var.setTextSize(1, 18.0f);
        b61Var.setText(wrbVar.title);
        int i2 = aje.d5;
        cke.X(b61Var, i2, wieVar);
        cke.l(b61Var, 34, aje.Gi, wieVar);
        cke.l(b61Var, 30, aje.He, null);
        b61Var.setHintText(ki6.M0(2131752644, null));
        b61Var.setSingleLine(true);
        b61Var.setFocusable(true);
        cke.F(b61Var, aje.e6, aje.f6, aje.j7, wieVar);
        b61Var.setImeOptions(6);
        b61Var.setBackgroundDrawable(null);
        b61Var.setPadding(0, 0, nm.M(42.0f), 0);
        LinearLayout m = rh4.m(activity, 1);
        TextView textView = new TextView(activity);
        cke.X(textView, i2, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131752643, null));
        m.addView(textView, nqh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(b61Var, nqh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.n(m);
        zeVar.a = nm.M(292.0f);
        b61Var.setOnEditorActionListener(new sg(b61Var, i, wrbVar, zeVarArr, currentFocus, (byte) 1));
        efVar.j(ki6.M0(2131751277, null), new tg(b61Var, i, wrbVar, b));
        efVar.g(ki6.M0(2131752532, null), new pn0((byte) 16));
        if (z) {
            f = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new z51(currentFocus, b2));
            f.setOnShowListener(new ci(b61Var, (byte) 2));
            f.r(250L);
        } else {
            zeVar.S = new x0(currentFocus, b61Var, (byte) 13);
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new n1(b61Var, (byte) 9));
            zeVarArr[0].setOnShowListener(new a61(currentFocus, b61Var, b2));
            zeVarArr[0].show();
        }
        zeVarArr[0].n0 = false;
        b61Var.setSelection(b61Var.getText().length());
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.e) {
            case 0:
                setHasOwnBackground(true);
                super.createView(context);
                this.simpleActionBar.setTitle(ki6.M0(2131752653, null));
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        xa xaVar;
        switch (this.e) {
            case 0:
                if (i != 128 && i != 50) {
                    if (i != 129) {
                        if (i == 130) {
                            i61.d(this.currentAccount).a(this, ((wrb) objArr[0]).link);
                            break;
                        }
                    } else {
                        wrb wrbVar = (wrb) objArr[0];
                        Bundle i3 = g59.i(6, "chatMode");
                        i3.putString("business_link", wrbVar.link);
                        presentFragment(new yv1(i3));
                        break;
                    }
                } else {
                    xa xaVar2 = this.a;
                    if (xaVar2 != null && (o4fVar = xaVar2.j3) != null) {
                        o4fVar.O(true);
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
    public final kf9 getListViewForSimpleGlass() {
        switch (this.e) {
            case 0:
                return this.a;
            default:
                return super.getListViewForSimpleGlass();
        }
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        she sheVar = null;
        int i = 0;
        switch (this.e) {
            case 0:
                String M0 = ki6.M0(2131752653, null);
                String M02 = ki6.M0(2131752646, null);
                d3f d3fVar = new d3f(2);
                d3fVar.m = M0;
                d3fVar.p = M02;
                d3fVar.k = R.raw.biz_links;
                arrayList.add(d3fVar);
                o4fVar.V();
                i61 d = i61.d(this.currentAccount);
                if (d.b.size() < gj7.w1(d.a).r4.C2.f()) {
                    d3f c = d3f.c(1, R.drawable.menu_link_create, ki6.M0(2131752652, null));
                    c.r = true;
                    arrayList.add(c);
                }
                ArrayList arrayList2 = i61.d(this.currentAccount).b;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    d61 d61Var = new d61();
                    d61Var.a = (wrb) obj;
                    d3f d3fVar2 = new d3f(29);
                    d3fVar2.H = d61Var;
                    arrayList.add(d3fVar2);
                }
                o4fVar.U();
                qzc f2 = b6f.h(this.currentAccount).f();
                String k = h50.k(new StringBuilder(), gj7.w1(this.currentAccount).S2, "/");
                ArrayList arrayList3 = new ArrayList(2);
                String p = n6f.p(f2);
                if (p != null) {
                    arrayList3.add(k.concat(p));
                }
                ArrayList v = hx2.r(this.currentAccount).v(6);
                ArrayList v2 = hx2.r(this.currentAccount).v(7);
                if (!TextUtils.isEmpty(f2.phone) && v != null && v2 != null && (l0(v) != 1 || l0(v2) != 2)) {
                    StringBuilder l = h50.l(k, "+");
                    l.append(f2.phone);
                    arrayList3.add(l.toString());
                }
                if (!arrayList3.isEmpty()) {
                    String a0 = arrayList3.size() == 2 ? ki6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : ki6.a0(null, null, 2131752648, arrayList3.get(0));
                    SpannableString spannableString = new SpannableString(a0);
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        String str = (String) obj2;
                        int indexOf = a0.indexOf(str);
                        if (indexOf > -1) {
                            jj jjVar = new jj(h50.i("https://", str), sheVar);
                            jjVar.f = this;
                            spannableString.setSpan(jjVar, indexOf, str.length() + indexOf, 33);
                        }
                    }
                    arrayList.add(d3f.E(spannableString));
                    break;
                }
                break;
            default:
                sc5 sc5Var = c.F(this.currentAccount).g;
                if (!sc5Var.d.isEmpty()) {
                    arrayList.add(d3f.v(ki6.M0(2131742650, null)));
                }
                ArrayList arrayList4 = sc5Var.d;
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    int i3 = ksf.b;
                    d3f M = d3f.M(ksf.class);
                    M.H = (ssc) obj3;
                    arrayList.add(M);
                }
                arrayList.add(d3f.E(ki6.M0(2131742598, null)));
                break;
        }
    }

    @Override // q4f
    public final CharSequence i0() {
        switch (this.e) {
            case 0:
                return ki6.M0(2131752653, null);
            default:
                return ki6.M0(2131742599, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.e;
        return true;
    }

    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        f2d f2dVar;
        byte b = 1;
        switch (this.e) {
            case 0:
                if (d3fVar.d != 1) {
                    if (d3fVar.a == 29) {
                        Object obj = d3fVar.H;
                        if (obj instanceof d61) {
                            Bundle i = g59.i(6, "chatMode");
                            i.putString("business_link", ((d61) obj).a.link);
                            presentFragment(new yv1(i));
                            break;
                        }
                    }
                } else {
                    i61 d = i61.d(this.currentAccount);
                    akd akdVar = new akd();
                    d2c d2cVar = new d2c();
                    akdVar.link = d2cVar;
                    d2cVar.message = "";
                    ConnectionsManager.getInstance(d.a).sendRequest(akdVar, new g61(d, b));
                    break;
                }
                break;
            default:
                Object obj2 = d3fVar.H;
                if (obj2 instanceof ssc) {
                    ssc sscVar = (ssc) obj2;
                    Activity parentActivity = getParentActivity();
                    wie resourceProvider = getResourceProvider();
                    kqf kqfVar = new kqf(this, sscVar, (byte) 3);
                    LinearLayout m = rh4.m(parentActivity, 1);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setImageResource(R.drawable.ic_ab_close);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i2 = aje.c6;
                    wu9 d0 = aje.d0(aje.u0(i2, resourceProvider), 1, -1);
                    yje M = cke.M(i2);
                    imageView.setBackground(d0);
                    cke.j(imageView, d0, null, M, resourceProvider);
                    int i3 = aje.A6;
                    cke.s(imageView, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
                    cxh.a(imageView);
                    frameLayout.addView(imageView, nqh.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
                    cg0 cg0Var = new cg0(parentActivity);
                    cg0Var.setRoundRadius(nm.M(38.0f));
                    psc pscVar = sscVar.manifest;
                    if (pscVar != null && (f2dVar = pscVar.icon) != null) {
                        cg0Var.q(yt5.p(zuf.c(f2dVar)), "76_76", null, sscVar.manifest);
                    }
                    frameLayout.addView(cg0Var, nqh.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
                    m.addView(frameLayout, nqh.o(-1, -2));
                    TextView textView = new TextView(parentActivity);
                    textView.setTypeface(nm.o());
                    textView.setTextSize(1, 20.0f);
                    textView.setGravity(17);
                    psc pscVar2 = sscVar.manifest;
                    textView.setText(pscVar2 != null ? pscVar2.name : ki6.M0(2131742601, null));
                    cke.X(textView, i3, resourceProvider);
                    m.addView(textView, nqh.t(-2, -2, 49, 36, 16, 36, 0));
                    psc pscVar3 = sscVar.manifest;
                    String L0 = nm.L0(pscVar3 != null ? pscVar3.url : null, false);
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(parentActivity);
                        vs8.w(textView2, 1, 14.0f);
                        cke.X(textView2, aje.xi, resourceProvider);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) L0);
                        textView2.setText(spannableStringBuilder);
                        m.addView(textView2, nqh.t(-2, -2, 49, 36, 6, 36, 0));
                    }
                    TextView textView3 = new TextView(parentActivity);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(17);
                    textView3.setText(ki6.M0(2131742600, null));
                    cke.X(textView3, i3, resourceProvider);
                    m.addView(textView3, nqh.t(-2, -2, 49, 36, 16, 36, 28));
                    v61 v61Var = new v61(resourceProvider, parentActivity, true);
                    v61Var.setRoundRadius(24);
                    v61Var.setText(ki6.M0(2131742573, null));
                    int i4 = aje.k7;
                    v61Var.setColor(aje.u0(i4, resourceProvider));
                    if (v61Var.getBackground() != null) {
                        Drawable background = v61Var.getBackground();
                        yje M2 = cke.M(i4);
                        v61Var.setBackground(background);
                        cke.j(v61Var, background, M2, null, resourceProvider);
                    }
                    m.addView(v61Var, nqh.t(-1, 44, 1, 16, 0, 16, 16));
                    fs7 fs7Var = new fs7(parentActivity, m, resourceProvider);
                    fs7Var.show();
                    imageView.setOnClickListener(new wb5(fs7Var, b));
                    v61Var.setOnClickListener(new th((Object) v61Var, (Object) kqfVar, (Object) fs7Var, (Object) resourceProvider, (byte) 22));
                    break;
                }
                break;
        }
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        final byte b = 0;
        switch (this.e) {
            case 0:
                if (d3fVar.a != 29) {
                    return false;
                }
                Object obj = d3fVar.H;
                if (!(obj instanceof d61)) {
                    return false;
                }
                final wrb wrbVar = ((d61) obj).a;
                g16 K = g16.K(this, view);
                K.b(R.drawable.msg_copy, ki6.M0(2131751690, null), new nt0(wrbVar, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, ki6.M0(2131748564, null), new Runnable(this) { // from class: y51
                    public final /* synthetic */ e61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        wrb wrbVar2 = wrbVar;
                        e61 e61Var = this.b;
                        switch (b3) {
                            case 0:
                                e61Var.n0(wrbVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e61Var.getResourceProvider(), e61Var.getParentActivity());
                                String M0 = ki6.M0(2131752650, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = ki6.M0(2131752651, null);
                                alertDialog$Builder.j(ki6.M0(2131745885, null), new y11(e61Var, wrbVar2, (byte) 2));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                e61Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, e61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(e61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", wrbVar2.link);
                                e61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, ki6.M0(2131745842, null), new Runnable(this) { // from class: y51
                    public final /* synthetic */ e61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        wrb wrbVar2 = wrbVar;
                        e61 e61Var = this.b;
                        switch (b3) {
                            case 0:
                                e61Var.n0(wrbVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e61Var.getResourceProvider(), e61Var.getParentActivity());
                                String M0 = ki6.M0(2131752650, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = ki6.M0(2131752651, null);
                                alertDialog$Builder.j(ki6.M0(2131745885, null), new y11(e61Var, wrbVar2, (byte) 2));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                e61Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, e61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(e61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", wrbVar2.link);
                                e61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, ki6.M0(2131751521, null), new Runnable(this) { // from class: y51
                    public final /* synthetic */ e61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        wrb wrbVar2 = wrbVar;
                        e61 e61Var = this.b;
                        switch (b32) {
                            case 0:
                                e61Var.n0(wrbVar2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e61Var.getResourceProvider(), e61Var.getParentActivity());
                                String M0 = ki6.M0(2131752650, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = ki6.M0(2131752651, null);
                                alertDialog$Builder.j(ki6.M0(2131745885, null), new y11(e61Var, wrbVar2, (byte) 2));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                e61Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, e61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(e61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", wrbVar2.link);
                                e61Var.startActivityForResult(intent, 500);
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

    public final void m0(ssc sscVar, d8f d8fVar) {
        sc5 sc5Var = c.F(this.currentAccount).g;
        sc5Var.getClass();
        nm.h3(new rj4((Object) sc5Var, (Object) sscVar, (Object) d8fVar, (byte) 14));
    }

    public final void n0(wrb wrbVar) {
        p0(getParentActivity(), this.currentAccount, wrbVar, this.resourceProvider);
    }

    public final /* synthetic */ void o0(wrb wrbVar) {
        i61.d(this.currentAccount).a(this, wrbVar.link);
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
                getNotificationCenter().b(this, yv7.M1);
                getNotificationCenter().b(this, yv7.N1);
                getNotificationCenter().b(this, 50);
                i61 d = i61.d(this.currentAccount);
                if (d.d) {
                    d.e(false, true);
                } else {
                    d.e(true, true);
                }
                hx2.r(this.currentAccount).D(false);
                break;
            default:
                getNotificationCenter().b(this, yv7.i4);
                break;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.e) {
            case 0:
                getNotificationCenter().n(this, 128);
                getNotificationCenter().n(this, yv7.M1);
                getNotificationCenter().n(this, yv7.N1);
                getNotificationCenter().n(this, 50);
                n41.e();
                super.onFragmentDestroy();
                break;
            default:
                getNotificationCenter().n(this, yv7.i4);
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
