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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class fu2 extends eu2 implements n2d, tp5, kaa {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final o03 b;
    public final re3 c;
    public final gf6 d;
    public final ty e;
    public m2d f;
    public laa h;
    public q68 n;
    public final du2 r;
    public final ty s;
    public final AtomicInteger w;
    public final zt2 x;
    public final CopyOnWriteArrayList y;

    public fu2() {
        o03 o03Var = new o03();
        this.b = o03Var;
        this.c = new re3(new og2(this, (byte) 10));
        gf6 gf6Var = new gf6(this);
        this.d = gf6Var;
        ty tyVar = new ty(this);
        this.e = tyVar;
        this.n = null;
        du2 du2Var = new du2(this);
        this.r = du2Var;
        byte b = 0;
        this.s = new ty(du2Var, new wt2(this, b));
        this.w = new AtomicInteger();
        this.x = new zt2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        gf6Var.a(new au2(this, b));
        gf6Var.a(new au2(this, (byte) 1));
        gf6Var.a(new au2(this, (byte) 2));
        tyVar.f();
        a3e.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            au2 au2Var = new au2();
            au2Var.b = this;
            gf6Var.a(au2Var);
        }
        ((pp) tyVar.d).f("android:support:activity-result", new xt2(this, b));
        yt2 yt2Var = new yt2(this, b);
        if (((fu2) o03Var.c) != null) {
            yt2Var.a();
        }
        ((CopyOnWriteArraySet) o03Var.b).add(yt2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // tp5
    public final k2d c() {
        laa laaVar = this.h;
        if (laaVar == null) {
            laaVar = new laa(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = laaVar;
        }
        return laaVar;
    }

    @Override // tp5
    public final cw7 d() {
        cw7 cw7Var = new cw7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) cw7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(j2d.e, getApplication());
        }
        linkedHashMap.put(a3e.a, this);
        linkedHashMap.put(a3e.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(a3e.c, getIntent().getExtras());
        }
        return cw7Var;
    }

    @Override // n2d
    public final m2d f() {
        if (getApplication() == null) {
            wzb.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        m2d m2dVar = this.f;
        if (m2dVar != null) {
            return m2dVar;
        }
        cu2 cu2Var = (cu2) getLastNonConfigurationInstance();
        if (cu2Var != null) {
            this.f = cu2Var.a;
        }
        m2d m2dVar2 = this.f;
        if (m2dVar2 != null) {
            return m2dVar2;
        }
        m2d m2dVar3 = new m2d();
        this.f = m2dVar3;
        return m2dVar3;
    }

    @Override // kaa
    public final pp g() {
        return (pp) this.e.d;
    }

    @Override // ef6
    public final gf6 m() {
        return this.d;
    }

    public final void o(lx2 lx2Var) {
        this.y.add(lx2Var);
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
            ((lx2) it.next()).accept(configuration);
        }
    }

    @Override // eu2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        o03 o03Var = this.b;
        o03Var.getClass();
        o03Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) o03Var.b).iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = rr9.b;
        pr9.b(this);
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
            ((wx4) it.next()).a.k();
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
                if (((wx4) it.next()).a.p()) {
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
                lx2 lx2Var = (lx2) it.next();
                configuration.getClass();
                lx2Var.accept(new lv7(z));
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
            ((lx2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((wx4) it.next()).a.q();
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
                lx2 lx2Var = (lx2) it.next();
                configuration.getClass();
                lx2Var.accept(new dt8(z));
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
            ((wx4) it.next()).a.t();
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
        cu2 cu2Var;
        m2d m2dVar = this.f;
        if (m2dVar == null && (cu2Var = (cu2) getLastNonConfigurationInstance()) != null) {
            m2dVar = cu2Var.a;
        }
        if (m2dVar == null) {
            return null;
        }
        cu2 cu2Var2 = new cu2();
        cu2Var2.a = m2dVar;
        return cu2Var2;
    }

    @Override // eu2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        gf6 gf6Var = this.d;
        if (gf6Var != null) {
            gf6Var.d("setCurrentState");
            gf6Var.f(ve6.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((lx2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final q68 p() {
        if (this.n == null) {
            this.n = new q68(new o1(this, (byte) 20));
            this.d.a(new au2(this, (byte) 3));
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
        zt2 zt2Var = this.x;
        HashMap hashMap = zt2Var.c;
        gf6 gf6Var = this.d;
        if (gf6Var.b.compareTo(ve6.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            ve6 ve6Var = gf6Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(ve6Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        zt2Var.d(str);
        aa aaVar = (aa) hashMap.get(str);
        if (aaVar == null) {
            aaVar = new aa(gf6Var);
        }
        x9 x9Var = new x9(zt2Var, str, u9Var, w9Var);
        aaVar.a.a(x9Var);
        aaVar.b.add(x9Var);
        hashMap.put(str, aaVar);
        return new y9(zt2Var, str, w9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (vnf.b()) {
                vnf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ty tyVar = this.s;
            synchronized (tyVar.c) {
                tyVar.b = true;
                ArrayList arrayList = (ArrayList) tyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vz4) obj).invoke();
                }
                ((ArrayList) tyVar.d).clear();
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
            ((lx2) it.next()).accept(new lv7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((lx2) it.next()).accept(new dt8(z));
        }
    }
}
