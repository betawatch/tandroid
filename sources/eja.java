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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eja extends e implements fq7 {
    public p39 a;
    public TextView b;
    public TextView c;
    public e61 d;
    public e61 e;
    public e61 f;
    public boolean h;

    public static e61 e0(LinearLayout linearLayout, String str, Runnable runnable) {
        e61 e61Var = new e61(null, linearLayout.getContext(), false);
        e61Var.setRoundRadius(24);
        e61Var.i(str, false, true);
        e61Var.setOnClickListener(new ll3(runnable, (byte) 9));
        linearLayout.addView(e61Var, f2i.o(-1, 48));
        return e61Var;
    }

    public static Dialog i0(e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        lja n = lja.n(eVar.getCurrentAccount());
        w8d f = yhf.h(eVar.getCurrentAccount()).f();
        String l = (f == null || TextUtils.isEmpty(f.phone)) ? "" : dja.l(new StringBuilder("+"), f.phone, x98.g());
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.V = md6.M0(2131744837, null);
        alertDialog$Builder.a.X = pm.X2(md6.a0(null, null, 2131744838, l));
        alertDialog$Builder.j(md6.M0(2131744819, null), new j6(eVar, (byte) 6));
        alertDialog$Builder.g(md6.M0(2131744839, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new gja(n, (byte) 12));
        }
        return showDialog;
    }

    public static void k0(e eVar, Runnable runnable) {
        v4c v4cVar;
        lja n = lja.n(eVar.getCurrentAccount());
        if (n.getMessagesController().r4.D.f && v4.j(a.b)) {
            n41 m = v4.m(n.d, a.b, n.a());
            if (!m.b && (v4cVar = (v4c) m.c) != null && v4cVar.status == yvc.a && !v4cVar.ambiguous) {
                if (((v4cVar == null || (v4cVar.flags & 2) == 0) ? -1 : v4cVar.matched_subscription_id) > 0) {
                    n.getConnectionsManager().sendRequest(new jwd((byte) 13), new fja(n, new tg9(new qe9(runnable, eVar, (byte) 12), (byte) 9), (byte) 1), 2);
                    return;
                }
            }
        }
        l0(eVar, runnable, false);
    }

    public static void l0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final w8d f = yhf.h(currentAccount).f();
        if (f == null || TextUtils.isEmpty(f.phone)) {
            runnable.run();
            return;
        }
        final uxd uxdVar = new uxd();
        jpb jpbVar = new jpb();
        uxdVar.settings = jpbVar;
        jpbVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (uxdVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z2 = i21.a;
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
        ConnectionsManager.getInstance(currentAccount).sendRequest(uxdVar, new RequestDelegate() { // from class: bja
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                pm.h3(new pf7(runnable, tLObject, f, bundle, eVar, z, bvbVar, currentAccount, uxdVar));
            }
        }, 2);
    }

    public static void n0(e eVar) {
        lja n = lja.n(eVar.getCurrentAccount());
        if (!n.r()) {
            k0(eVar, new ud((byte) 10));
        } else {
            Utilities.d.b(new iy9((Object) n, (Object) new qz4(eVar, (byte) 2), (byte) 22));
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
        frameLayout.setBackgroundColor(eve.v0(null, eve.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, f2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(32.0f), pm.M(32.0f) + pm.m, pm.M(32.0f), pm.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, f2i.l(1.0f, -1, -2));
        LinearLayout j = s98.j(context, 1);
        linearLayout.addView(j, f2i.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        p39 p39Var = new p39(context);
        this.a = p39Var;
        p39Var.setAutoRepeat(true);
        this.a.f(R.raw.utyan_change_number, jq7.p2, jq7.p2, null);
        this.a.d();
        linearLayout2.addView(this.a, f2i.t(jq7.p2, jq7.p2, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(eve.v0(null, eve.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(pm.o());
        this.b.setGravity(17);
        TextView i = dja.i(linearLayout2, this.b, f2i.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = i;
        i.setTextColor(eve.v0(null, eve.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(pm.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, f2i.t(-2, -2, 1, 0, 0, 0, 28));
        e61 g = dja.g(24, null, context, true);
        this.d = g;
        g.i(md6.M0(2131744819, null), false, true);
        this.d.setOnClickListener(new baa(this, (byte) 5));
        linearLayout2.addView(this.d, f2i.o(-1, 48));
        this.e = e0(j, md6.M0(2131744840, null), new cja(this, (byte) 0));
        e0(j, md6.M0(2131751378, null), new cja(this, (byte) 1));
        this.f = e0(j, md6.M0(2131744822, null), new cja(this, (byte) 2));
        e0(j, md6.M0(2131748349, null), new cja(this, (byte) 3)).setTextColor(eve.v0(null, eve.j7, false));
        this.fragmentView = frameLayout;
        m0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.h3) {
            m0();
        }
    }

    public final void g0() {
        if (this.h) {
            return;
        }
        lja n = lja.n(this.currentAccount);
        if (!n.r()) {
            j0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new iy9((Object) n, (Object) new tg9(this, (byte) 8), (byte) 22));
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && yhf.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0() {
        w8d f;
        if (this.h || getParentActivity() == null || (f = getUserConfig().f()) == null || TextUtils.isEmpty(f.phone)) {
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        k0(this, new cja(this, (byte) 4));
    }

    public final void m0() {
        if (this.fragmentView == null) {
            return;
        }
        lja n = lja.n(this.currentAccount);
        boolean z = w4.q(a.b).b == 1;
        w8d f = getUserConfig().f();
        String l = (f == null || TextUtils.isEmpty(f.phone)) ? "" : dja.l(new StringBuilder("+"), f.phone, x98.g());
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(md6.M0(2131744829, null));
            s98.p(null, null, 2131744830, new Object[]{l}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(z ? 0 : 8);
        } else if (z) {
            textView.setText(md6.M0(2131744820, null));
            s98.p(null, null, 2131744821, new Object[]{l}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(md6.M0(2131744820, null));
            s98.p(null, null, 2131744836, new Object[]{l}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        this.f.setVisibility(h0().isEmpty() ? 8 : 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, jq7.h3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.h3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m0();
        Utilities.d.b(new gja(lja.n(this.currentAccount), (byte) 12));
    }
}
