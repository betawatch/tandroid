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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class sr2 extends rr2 implements vmc, ph5, oy9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final wx2 b;
    public final vn3 c;
    public final n66 d;
    public final px e;
    public umc f;
    public py9 h;
    public cw7 n;
    public final qr2 r;
    public final px s;
    public final AtomicInteger w;
    public final mr2 x;
    public final CopyOnWriteArrayList y;

    public sr2() {
        wx2 wx2Var = new wx2();
        this.b = wx2Var;
        this.c = new vn3(new od2(this, (byte) 11));
        n66 n66Var = new n66(this);
        this.d = n66Var;
        px pxVar = new px(this);
        this.e = pxVar;
        this.n = null;
        qr2 qr2Var = new qr2(this);
        this.r = qr2Var;
        byte b = 0;
        this.s = new px(qr2Var, new jr2(this, b));
        this.w = new AtomicInteger();
        this.x = new mr2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        n66Var.a(new nr2(this, b));
        n66Var.a(new nr2(this, (byte) 1));
        n66Var.a(new nr2(this, (byte) 2));
        pxVar.f();
        end.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            nr2 nr2Var = new nr2();
            nr2Var.b = this;
            n66Var.a(nr2Var);
        }
        ((no) pxVar.d).f("android:support:activity-result", new kr2(this, b));
        lr2 lr2Var = new lr2(this, b);
        if (((sr2) wx2Var.c) != null) {
            lr2Var.a();
        }
        ((CopyOnWriteArraySet) wx2Var.b).add(lr2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // ph5
    public final tmc c() {
        py9 py9Var = this.h;
        if (py9Var == null) {
            py9Var = new py9(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = py9Var;
        }
        return py9Var;
    }

    @Override // ph5
    public final an7 d() {
        an7 an7Var = new an7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) an7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(smc.I, getApplication());
        }
        linkedHashMap.put(end.a, this);
        linkedHashMap.put(end.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(end.c, getIntent().getExtras());
        }
        return an7Var;
    }

    @Override // vmc
    public final umc f() {
        if (getApplication() == null) {
            qmb.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        umc umcVar = this.f;
        if (umcVar != null) {
            return umcVar;
        }
        pr2 pr2Var = (pr2) getLastNonConfigurationInstance();
        if (pr2Var != null) {
            this.f = pr2Var.a;
        }
        umc umcVar2 = this.f;
        if (umcVar2 != null) {
            return umcVar2;
        }
        umc umcVar3 = new umc();
        this.f = umcVar3;
        return umcVar3;
    }

    @Override // oy9
    public final no g() {
        return (no) this.e.d;
    }

    @Override // l66
    public final n66 m() {
        return this.d;
    }

    public final void o(su2 su2Var) {
        this.y.add(su2Var);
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
            ((su2) it.next()).accept(configuration);
        }
    }

    @Override // rr2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        wx2 wx2Var = this.b;
        wx2Var.getClass();
        wx2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) wx2Var.b).iterator();
        while (it.hasNext()) {
            ((lr2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = lg9.b;
        jg9.b(this);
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
            ((cs4) it.next()).a.k();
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
                if (((cs4) it.next()).a.p()) {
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
                su2 su2Var = (su2) it.next();
                configuration.getClass();
                su2Var.accept(new nm7(z));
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
            ((su2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((cs4) it.next()).a.q();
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
                su2 su2Var = (su2) it.next();
                configuration.getClass();
                su2Var.accept(new ei8(z));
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
            ((cs4) it.next()).a.t();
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
        pr2 pr2Var;
        umc umcVar = this.f;
        if (umcVar == null && (pr2Var = (pr2) getLastNonConfigurationInstance()) != null) {
            umcVar = pr2Var.a;
        }
        if (umcVar == null) {
            return null;
        }
        pr2 pr2Var2 = new pr2();
        pr2Var2.a = umcVar;
        return pr2Var2;
    }

    @Override // rr2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        n66 n66Var = this.d;
        if (n66Var != null) {
            n66Var.d("setCurrentState");
            n66Var.f(c66.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final cw7 p() {
        if (this.n == null) {
            this.n = new cw7(new p1(this, (byte) 20));
            this.d.a(new nr2(this, (byte) 3));
        }
        return this.n;
    }

    public final void r() {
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
            if (d7f.b()) {
                d7f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            px pxVar = this.s;
            synchronized (pxVar.c) {
                pxVar.b = true;
                ArrayList arrayList = (ArrayList) pxVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((rt4) obj).invoke();
                }
                ((ArrayList) pxVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    public final u9 t(r9 r9Var, s9 s9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        mr2 mr2Var = this.x;
        HashMap hashMap = mr2Var.c;
        n66 n66Var = this.d;
        if (n66Var.b.compareTo(c66.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            c66 c66Var = n66Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(c66Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        mr2Var.d(str);
        w9 w9Var = (w9) hashMap.get(str);
        if (w9Var == null) {
            w9Var = new w9(n66Var);
        }
        t9 t9Var = new t9(mr2Var, str, r9Var, s9Var);
        w9Var.a.a(t9Var);
        w9Var.b.add(t9Var);
        hashMap.put(str, w9Var);
        return new u9(mr2Var, str, s9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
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
            ((su2) it.next()).accept(new nm7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((su2) it.next()).accept(new ei8(z));
        }
    }
}
