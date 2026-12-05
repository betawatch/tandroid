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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class gs2 extends fs2 implements jpc, si5, m0a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final py2 b;
    public final oo3 c;
    public final r76 d;
    public final ey e;
    public ipc f;
    public n0a h;
    public cy7 n;
    public final es2 r;
    public final ey s;
    public final AtomicInteger w;
    public final as2 x;
    public final CopyOnWriteArrayList y;

    public gs2() {
        py2 py2Var = new py2();
        this.b = py2Var;
        this.c = new oo3(new be2(this, (byte) 11));
        r76 r76Var = new r76(this);
        this.d = r76Var;
        ey eyVar = new ey(this);
        this.e = eyVar;
        this.n = null;
        es2 es2Var = new es2(this);
        this.r = es2Var;
        byte b = 0;
        this.s = new ey(es2Var, new xr2(this, b));
        this.w = new AtomicInteger();
        this.x = new as2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        r76Var.a(new bs2(this, b));
        r76Var.a(new bs2(this, (byte) 1));
        r76Var.a(new bs2(this, (byte) 2));
        eyVar.f();
        upd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            bs2 bs2Var = new bs2();
            bs2Var.b = this;
            r76Var.a(bs2Var);
        }
        ((bp) eyVar.d).f("android:support:activity-result", new yr2(this, b));
        zr2 zr2Var = new zr2(this, b);
        if (((gs2) py2Var.c) != null) {
            zr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(zr2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // si5
    public final hpc c() {
        n0a n0aVar = this.h;
        if (n0aVar == null) {
            n0aVar = new n0a(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = n0aVar;
        }
        return n0aVar;
    }

    @Override // si5
    public final bo7 d() {
        bo7 bo7Var = new bo7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bo7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(gpc.I, getApplication());
        }
        linkedHashMap.put(upd.a, this);
        linkedHashMap.put(upd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(upd.c, getIntent().getExtras());
        }
        return bo7Var;
    }

    @Override // jpc
    public final ipc f() {
        if (getApplication() == null) {
            xob.c("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ipc ipcVar = this.f;
        if (ipcVar != null) {
            return ipcVar;
        }
        ds2 ds2Var = (ds2) getLastNonConfigurationInstance();
        if (ds2Var != null) {
            this.f = ds2Var.a;
        }
        ipc ipcVar2 = this.f;
        if (ipcVar2 != null) {
            return ipcVar2;
        }
        ipc ipcVar3 = new ipc();
        this.f = ipcVar3;
        return ipcVar3;
    }

    @Override // m0a
    public final bp g() {
        return (bp) this.e.d;
    }

    @Override // p76
    public final r76 m() {
        return this.d;
    }

    public final void o(lv2 lv2Var) {
        this.y.add(lv2Var);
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
            ((lv2) it.next()).accept(configuration);
        }
    }

    @Override // fs2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        py2 py2Var = this.b;
        py2Var.getClass();
        py2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) py2Var.b).iterator();
        while (it.hasNext()) {
            ((zr2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = gi9.b;
        ei9.b(this);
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
            ((et4) it.next()).a.k();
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
                if (((et4) it.next()).a.p()) {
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
                lv2 lv2Var = (lv2) it.next();
                configuration.getClass();
                lv2Var.accept(new on7(z));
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
            ((lv2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((et4) it.next()).a.q();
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
                lv2 lv2Var = (lv2) it.next();
                configuration.getClass();
                lv2Var.accept(new dk8(z));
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
            ((et4) it.next()).a.t();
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
        ds2 ds2Var;
        ipc ipcVar = this.f;
        if (ipcVar == null && (ds2Var = (ds2) getLastNonConfigurationInstance()) != null) {
            ipcVar = ds2Var.a;
        }
        if (ipcVar == null) {
            return null;
        }
        ds2 ds2Var2 = new ds2();
        ds2Var2.a = ipcVar;
        return ds2Var2;
    }

    @Override // fs2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        r76 r76Var = this.d;
        if (r76Var != null) {
            r76Var.d("setCurrentState");
            r76Var.f(g76.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((lv2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final cy7 p() {
        if (this.n == null) {
            this.n = new cy7(new p1(this, (byte) 20));
            this.d.a(new bs2(this, (byte) 3));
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

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (x9f.b()) {
                x9f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ey eyVar = this.s;
            synchronized (eyVar.c) {
                eyVar.b = true;
                ArrayList arrayList = (ArrayList) eyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((tu4) obj).invoke();
                }
                ((ArrayList) eyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final v9 s(s9 s9Var, t9 t9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        as2 as2Var = this.x;
        HashMap hashMap = as2Var.c;
        r76 r76Var = this.d;
        if (r76Var.b.compareTo(g76.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            g76 g76Var = r76Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(g76Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        as2Var.d(str);
        x9 x9Var = (x9) hashMap.get(str);
        if (x9Var == null) {
            x9Var = new x9(r76Var);
        }
        u9 u9Var = new u9(as2Var, str, s9Var, t9Var);
        x9Var.a.a(u9Var);
        x9Var.b.add(u9Var);
        hashMap.put(str, x9Var);
        return new v9(as2Var, str, t9Var, (byte) 0);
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
            ((lv2) it.next()).accept(new on7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((lv2) it.next()).accept(new dk8(z));
        }
    }
}
