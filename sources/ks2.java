// default package

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ks2 extends js2 implements qpc, yi5, x0a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final uy2 b;
    public final uo3 c;
    public final w76 d;
    public final jy e;
    public ppc f;
    public y0a h;
    public jy7 n;
    public final is2 r;
    public final jy s;
    public final AtomicInteger w;
    public final es2 x;
    public final CopyOnWriteArrayList y;

    public ks2() {
        uy2 uy2Var = new uy2();
        this.b = uy2Var;
        this.c = new uo3(new ge2(this, (byte) 11));
        w76 w76Var = new w76(this);
        this.d = w76Var;
        jy jyVar = new jy(this);
        this.e = jyVar;
        this.n = null;
        is2 is2Var = new is2(this);
        this.r = is2Var;
        byte b = 0;
        this.s = new jy(is2Var, new bs2(this, b));
        this.w = new AtomicInteger();
        this.x = new es2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        w76Var.a(new fs2(this, b));
        w76Var.a(new fs2(this, (byte) 1));
        w76Var.a(new fs2(this, (byte) 2));
        jyVar.f();
        ypd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            fs2 fs2Var = new fs2();
            fs2Var.b = this;
            w76Var.a(fs2Var);
        }
        ((gp) jyVar.d).f("android:support:activity-result", new cs2(this, b));
        ds2 ds2Var = new ds2(this, b);
        if (((ks2) uy2Var.c) != null) {
            ds2Var.a();
        }
        ((CopyOnWriteArraySet) uy2Var.b).add(ds2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // yi5
    public final opc c() {
        y0a y0aVar = this.h;
        if (y0aVar == null) {
            y0aVar = new y0a(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = y0aVar;
        }
        return y0aVar;
    }

    @Override // yi5
    public final ho7 d() {
        ho7 ho7Var = new ho7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) ho7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(npc.I, getApplication());
        }
        linkedHashMap.put(ypd.a, this);
        linkedHashMap.put(ypd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(ypd.c, getIntent().getExtras());
        }
        return ho7Var;
    }

    @Override // qpc
    public final ppc f() {
        if (getApplication() == null) {
            fpb.c("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ppc ppcVar = this.f;
        if (ppcVar != null) {
            return ppcVar;
        }
        hs2 hs2Var = (hs2) getLastNonConfigurationInstance();
        if (hs2Var != null) {
            this.f = hs2Var.a;
        }
        ppc ppcVar2 = this.f;
        if (ppcVar2 != null) {
            return ppcVar2;
        }
        ppc ppcVar3 = new ppc();
        this.f = ppcVar3;
        return ppcVar3;
    }

    @Override // x0a
    public final gp g() {
        return (gp) this.e.d;
    }

    @Override // u76
    public final w76 m() {
        return this.d;
    }

    public final void o(pv2 pv2Var) {
        this.y.add(pv2Var);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.x.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        p().a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(configuration);
        }
    }

    @Override // js2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        uy2 uy2Var = this.b;
        uy2Var.getClass();
        uy2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) uy2Var.b).iterator();
        while (it.hasNext()) {
            ((ds2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = ri9.b;
        pi9.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((ht4) it.next()).a.k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                if (((ht4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.I = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.I = false;
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                pv2 pv2Var = (pv2) it.next();
                configuration.getClass();
                pv2Var.accept(new un7(z));
            }
        } catch (Throwable th) {
            this.I = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((ht4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.J = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.J = false;
            Iterator it = this.H.iterator();
            while (it.hasNext()) {
                pv2 pv2Var = (pv2) it.next();
                configuration.getClass();
                pv2Var.accept(new lk8(z));
            }
        } catch (Throwable th) {
            this.J = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((ht4) it.next()).a.t();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.x.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        hs2 hs2Var;
        ppc ppcVar = this.f;
        if (ppcVar == null && (hs2Var = (hs2) getLastNonConfigurationInstance()) != null) {
            ppcVar = hs2Var.a;
        }
        if (ppcVar == null) {
            return null;
        }
        hs2 hs2Var2 = new hs2();
        hs2Var2.a = ppcVar;
        return hs2Var2;
    }

    @Override // js2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        w76 w76Var = this.d;
        if (w76Var != null) {
            w76Var.d("setCurrentState");
            w76Var.f(l76.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final jy7 p() {
        if (this.n == null) {
            this.n = new jy7(new p1(this, (byte) 20));
            this.d.a(new fs2(this, (byte) 3));
        }
        return this.n;
    }

    public final void q() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final x9 r(t9 t9Var, v9 v9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        es2 es2Var = this.x;
        HashMap hashMap = es2Var.c;
        w76 w76Var = this.d;
        if (w76Var.b.compareTo(l76.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            l76 l76Var = w76Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(l76Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        es2Var.d(str);
        z9 z9Var = (z9) hashMap.get(str);
        if (z9Var == null) {
            z9Var = new z9(w76Var);
        }
        w9 w9Var = new w9(es2Var, str, t9Var, v9Var);
        z9Var.a.a(w9Var);
        z9Var.b.add(w9Var);
        hashMap.put(str, z9Var);
        return new x9(es2Var, str, v9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (caf.b()) {
                caf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            jy jyVar = this.s;
            synchronized (jyVar.c) {
                jyVar.b = true;
                ArrayList arrayList = (ArrayList) jyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yu4) obj).invoke();
                }
                ((ArrayList) jyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.I) {
            return;
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(new un7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((pv2) it.next()).accept(new lk8(z));
        }
    }
}
