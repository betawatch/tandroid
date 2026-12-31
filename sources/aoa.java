// default package

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aoa extends e implements ss7 {
    public d79 a;
    public TextView b;
    public TextView c;
    public k61 d;
    public k61 e;
    public k61 f;
    public boolean h;

    public static k61 e0(LinearLayout linearLayout, String str, Runnable runnable) {
        k61 k61Var = new k61(null, linearLayout.getContext(), false);
        k61Var.setRoundRadius(24);
        k61Var.i(str, false, true);
        k61Var.setOnClickListener(new sm3(runnable, (byte) 9));
        linearLayout.addView(k61Var, g2i.o(-1, 48));
        return k61Var;
    }

    public static Dialog j0(e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        hoa n = hoa.n(eVar.getCurrentAccount());
        s8d f = zhf.h(eVar.getCurrentAccount()).f();
        String m = (f == null || TextUtils.isEmpty(f.phone)) ? "" : loa.m(new StringBuilder("+"), f.phone, oc8.g());
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.V = rf6.M0(2131744837, null);
        alertDialog$Builder.a.X = pm.X2(rf6.a0(null, null, 2131744838, m));
        alertDialog$Builder.j(rf6.M0(2131744819, null), new j6(eVar, (byte) 6));
        alertDialog$Builder.g(rf6.M0(2131744839, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new coa(n, (byte) 12));
        }
        return showDialog;
    }

    public static void l0(e eVar, Runnable runnable) {
        l6c l6cVar;
        hoa n = hoa.n(eVar.getCurrentAccount());
        if (n.getMessagesController().r4.D.f && v4.j(a.b)) {
            t41 m = v4.m(n.d, a.b, n.a());
            if (!m.b && (l6cVar = (l6c) m.c) != null && l6cVar.status == bwc.a && !l6cVar.ambiguous) {
                if (((l6cVar == null || (l6cVar.flags & 2) == 0) ? -1 : l6cVar.matched_subscription_id) > 0) {
                    n.getConnectionsManager().sendRequest(new ewd((byte) 13), new boa(n, new pk9(new li9(runnable, eVar, (byte) 12), (byte) 9), (byte) 1), 2);
                    return;
                }
            }
        }
        m0(eVar, runnable, false);
    }

    public static void m0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final s8d f = zhf.h(currentAccount).f();
        if (f == null || TextUtils.isEmpty(f.phone)) {
            runnable.run();
            return;
        }
        final pxd pxdVar = new pxd();
        dub dubVar = new dub();
        pxdVar.settings = dubVar;
        dubVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (pxdVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z2 = n21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences.edit().remove("sms_hash").apply();
        }
        SmsReceiver.a = -1;
        SmsReceiver.d = false;
        final Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + f.phone);
        bundle.putString("phoneFormated", f.phone);
        ConnectionsManager.getInstance(currentAccount).sendRequest(pxdVar, new RequestDelegate() { // from class: yna
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new ei7(runnable, tLObject, f, bundle, eVar, z, jxbVar, currentAccount, pxdVar));
            }
        }, 2);
    }

    public static void o0(e eVar) {
        hoa n = hoa.n(eVar.getCurrentAccount());
        if (!n.r()) {
            l0(eVar, new ud((byte) 10));
        } else {
            Utilities.d.b(new s2a((Object) n, (Object) new m15(eVar, (byte) 2), (byte) 22));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        org.telegram.ui.ActionBar.a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        createActionBar.setCastShadows(false);
        return createActionBar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(ave.v0(null, ave.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(32.0f), pm.M(32.0f) + pm.m, pm.M(32.0f), pm.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, g2i.l(1.0f, -1, -2));
        LinearLayout j = dd8.j(context, 1);
        linearLayout.addView(j, g2i.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        d79 d79Var = new d79(context);
        this.a = d79Var;
        d79Var.setAutoRepeat(true);
        this.a.f(R.raw.utyan_change_number, ws7.p2, ws7.p2, null);
        this.a.d();
        linearLayout2.addView(this.a, g2i.t(ws7.p2, ws7.p2, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(ave.v0(null, ave.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(pm.o());
        this.b.setGravity(17);
        TextView l = dd8.l(linearLayout2, this.b, g2i.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = l;
        l.setTextColor(ave.v0(null, ave.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, g2i.t(-2, -2, 1, 0, 0, 0, 28));
        k61 i = loa.i(24, null, context, true);
        this.d = i;
        i.i(rf6.M0(2131744819, null), false, true);
        this.d.setOnClickListener(new nea(this, (byte) 5));
        linearLayout2.addView(this.d, g2i.o(-1, 48));
        this.e = e0(j, rf6.M0(2131744840, null), new zna(this, (byte) 0));
        e0(j, rf6.M0(2131751378, null), new zna(this, (byte) 1));
        this.f = e0(j, rf6.M0(2131744822, null), new zna(this, (byte) 2));
        e0(j, rf6.M0(2131748349, null), new zna(this, (byte) 3)).setTextColor(ave.v0(null, ave.j7, false));
        this.fragmentView = frameLayout;
        n0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.h3) {
            n0();
        }
    }

    public final void f0() {
        if (this.h) {
            return;
        }
        hoa n = hoa.n(this.currentAccount);
        if (!n.r()) {
            k0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new s2a((Object) n, (Object) new pk9(this, (byte) 8), (byte) 22));
    }

    public final ArrayList i0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && zhf.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0() {
        s8d f;
        if (this.h || getParentActivity() == null || (f = getUserConfig().f()) == null || TextUtils.isEmpty(f.phone)) {
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        l0(this, new zna(this, (byte) 4));
    }

    public final void n0() {
        if (this.fragmentView == null) {
            return;
        }
        hoa n = hoa.n(this.currentAccount);
        boolean z = w4.q(a.b).b == 1;
        s8d f = getUserConfig().f();
        String m = (f == null || TextUtils.isEmpty(f.phone)) ? "" : loa.m(new StringBuilder("+"), f.phone, oc8.g());
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(rf6.M0(2131744829, null));
            dd8.p(null, null, 2131744830, new Object[]{m}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(z ? 0 : 8);
        } else if (z) {
            textView.setText(rf6.M0(2131744820, null));
            dd8.p(null, null, 2131744821, new Object[]{m}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(rf6.M0(2131744820, null));
            dd8.p(null, null, 2131744836, new Object[]{m}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        this.f.setVisibility(i0().isEmpty() ? 8 : 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ws7.h3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.h3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n0();
        Utilities.d.b(new coa(hoa.n(this.currentAccount), (byte) 12));
    }
}
