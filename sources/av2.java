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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class av2 extends zu2 implements doe, rq5, qba {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final i13 b;
    public final t63 c;
    public final hg6 d;
    public final rz e;
    public coe f;
    public rba h;
    public a88 n;
    public final yu2 r;
    public final rz s;
    public final AtomicInteger w;
    public final uu2 x;
    public final CopyOnWriteArrayList y;

    public av2() {
        i13 i13Var = new i13();
        this.b = i13Var;
        this.c = new t63(new xc2(this, (byte) 13));
        hg6 hg6Var = new hg6(this);
        this.d = hg6Var;
        rz rzVar = new rz(this);
        this.e = rzVar;
        this.n = null;
        yu2 yu2Var = new yu2(this);
        this.r = yu2Var;
        byte b = 0;
        this.s = new rz(yu2Var, new ru2(this, b));
        this.w = new AtomicInteger();
        this.x = new uu2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        hg6Var.a(new vu2(this, b));
        hg6Var.a(new vu2(this, (byte) 1));
        hg6Var.a(new vu2(this, (byte) 2));
        rzVar.f();
        xof.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            vu2 vu2Var = new vu2();
            vu2Var.b = this;
            hg6Var.a(vu2Var);
        }
        ((nq) rzVar.d).f("android:support:activity-result", new su2(this, b));
        tu2 tu2Var = new tu2(this, b);
        if (((av2) i13Var.c) != null) {
            tu2Var.a();
        }
        ((CopyOnWriteArraySet) i13Var.b).add(tu2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // rq5
    public final aoe c() {
        rba rbaVar = this.h;
        if (rbaVar == null) {
            rbaVar = new rba(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = rbaVar;
        }
        return rbaVar;
    }

    @Override // rq5
    public final jx7 d() {
        jx7 jx7Var = new jx7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) jx7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(zne.e, getApplication());
        }
        linkedHashMap.put(xof.a, this);
        linkedHashMap.put(xof.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(xof.c, getIntent().getExtras());
        }
        return jx7Var;
    }

    @Override // doe
    public final coe f() {
        if (getApplication() == null) {
            dld.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        coe coeVar = this.f;
        if (coeVar != null) {
            return coeVar;
        }
        xu2 xu2Var = (xu2) getLastNonConfigurationInstance();
        if (xu2Var != null) {
            this.f = xu2Var.a;
        }
        coe coeVar2 = this.f;
        if (coeVar2 != null) {
            return coeVar2;
        }
        coe coeVar3 = new coe();
        this.f = coeVar3;
        return coeVar3;
    }

    @Override // qba
    public final nq g() {
        return (nq) this.e.d;
    }

    @Override // fg6
    public final hg6 m() {
        return this.d;
    }

    public final void o(gy2 gy2Var) {
        this.y.add(gy2Var);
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
            ((gy2) it.next()).accept(configuration);
        }
    }

    @Override // zu2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        i13 i13Var = this.b;
        i13Var.getClass();
        i13Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) i13Var.b).iterator();
        while (it.hasNext()) {
            ((tu2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = ct9.b;
        at9.b(this);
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
            ((uy4) it.next()).a.k();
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
                if (((uy4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.L = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.L = false;
            Iterator it = this.J.iterator();
            while (it.hasNext()) {
                gy2 gy2Var = (gy2) it.next();
                configuration.getClass();
                gy2Var.accept(new sw7(z));
            }
        } catch (Throwable th) {
            this.L = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            ((gy2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((uy4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.M = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.M = false;
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                gy2 gy2Var = (gy2) it.next();
                configuration.getClass();
                gy2Var.accept(new mu8(z));
            }
        } catch (Throwable th) {
            this.M = false;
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
            ((uy4) it.next()).a.t();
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
        xu2 xu2Var;
        coe coeVar = this.f;
        if (coeVar == null && (xu2Var = (xu2) getLastNonConfigurationInstance()) != null) {
            coeVar = xu2Var.a;
        }
        if (coeVar == null) {
            return null;
        }
        xu2 xu2Var2 = new xu2();
        xu2Var2.a = coeVar;
        return xu2Var2;
    }

    @Override // zu2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        hg6 hg6Var = this.d;
        if (hg6Var != null) {
            hg6Var.d("setCurrentState");
            hg6Var.f(wf6.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((gy2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final a88 p() {
        if (this.n == null) {
            this.n = new a88(new o1(this, (byte) 20));
            this.d.a(new vu2(this, (byte) 3));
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

    public final y9 r(u9 u9Var, w9 w9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        uu2 uu2Var = this.x;
        HashMap hashMap = uu2Var.c;
        hg6 hg6Var = this.d;
        if (hg6Var.b.compareTo(wf6.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            wf6 wf6Var = hg6Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(wf6Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        uu2Var.d(str);
        aa aaVar = (aa) hashMap.get(str);
        if (aaVar == null) {
            aaVar = new aa(hg6Var);
        }
        x9 x9Var = new x9(uu2Var, str, u9Var, w9Var);
        aaVar.a.a(x9Var);
        aaVar.b.add(x9Var);
        hashMap.put(str, aaVar);
        return new y9(uu2Var, str, w9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (v9h.b()) {
                v9h.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            rz rzVar = this.s;
            synchronized (rzVar.c) {
                rzVar.b = true;
                ArrayList arrayList = (ArrayList) rzVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((u05) obj).invoke();
                }
                ((ArrayList) rzVar.d).clear();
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
        if (this.L) {
            return;
        }
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            ((gy2) it.next()).accept(new sw7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((gy2) it.next()).accept(new mu8(z));
        }
    }
}
