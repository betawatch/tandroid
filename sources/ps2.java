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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ps2 extends os2 implements kqc, ck5, s1a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final zy2 b;
    public final xo3 c;
    public final d96 d;
    public final oy e;
    public jqc f;
    public t1a h;
    public oz7 n;
    public final ns2 r;
    public final oy s;
    public final AtomicInteger w;
    public final js2 x;
    public final CopyOnWriteArrayList y;

    public ps2() {
        zy2 zy2Var = new zy2();
        this.b = zy2Var;
        this.c = new xo3(new ab2(this, (byte) 13));
        d96 d96Var = new d96(this);
        this.d = d96Var;
        oy oyVar = new oy(this);
        this.e = oyVar;
        this.n = null;
        ns2 ns2Var = new ns2(this);
        this.r = ns2Var;
        byte b = 0;
        this.s = new oy(ns2Var, new gs2(this, b));
        this.w = new AtomicInteger();
        this.x = new js2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        d96Var.a(new ks2(this, b));
        d96Var.a(new ks2(this, (byte) 1));
        d96Var.a(new ks2(this, (byte) 2));
        oyVar.f();
        rqd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            ks2 ks2Var = new ks2();
            ks2Var.b = this;
            d96Var.a(ks2Var);
        }
        ((np) oyVar.d).f("android:support:activity-result", new hs2(this, b));
        is2 is2Var = new is2(this, b);
        if (((ps2) zy2Var.c) != null) {
            is2Var.a();
        }
        ((CopyOnWriteArraySet) zy2Var.b).add(is2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // ck5
    public final iqc c() {
        t1a t1aVar = this.h;
        if (t1aVar == null) {
            t1aVar = new t1a(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = t1aVar;
        }
        return t1aVar;
    }

    @Override // ck5
    public final op7 d() {
        op7 op7Var = new op7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) op7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(hqc.I, getApplication());
        }
        linkedHashMap.put(rqd.a, this);
        linkedHashMap.put(rqd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(rqd.c, getIntent().getExtras());
        }
        return op7Var;
    }

    @Override // kqc
    public final jqc f() {
        if (getApplication() == null) {
            bqb.d("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        jqc jqcVar = this.f;
        if (jqcVar != null) {
            return jqcVar;
        }
        ms2 ms2Var = (ms2) getLastNonConfigurationInstance();
        if (ms2Var != null) {
            this.f = ms2Var.a;
        }
        jqc jqcVar2 = this.f;
        if (jqcVar2 != null) {
            return jqcVar2;
        }
        jqc jqcVar3 = new jqc();
        this.f = jqcVar3;
        return jqcVar3;
    }

    @Override // s1a
    public final np g() {
        return (np) this.e.d;
    }

    @Override // b96
    public final d96 m() {
        return this.d;
    }

    public final void o(vv2 vv2Var) {
        this.y.add(vv2Var);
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
            ((vv2) it.next()).accept(configuration);
        }
    }

    @Override // os2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        zy2 zy2Var = this.b;
        zy2Var.getClass();
        zy2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) zy2Var.b).iterator();
        while (it.hasNext()) {
            ((is2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = wj9.b;
        uj9.b(this);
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
            ((nt4) it.next()).a.k();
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
                if (((nt4) it.next()).a.p()) {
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
                vv2 vv2Var = (vv2) it.next();
                configuration.getClass();
                vv2Var.accept(new bp7(z));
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
            ((vv2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((nt4) it.next()).a.q();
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
                vv2 vv2Var = (vv2) it.next();
                configuration.getClass();
                vv2Var.accept(new rl8(z));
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
            ((nt4) it.next()).a.t();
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
        ms2 ms2Var;
        jqc jqcVar = this.f;
        if (jqcVar == null && (ms2Var = (ms2) getLastNonConfigurationInstance()) != null) {
            jqcVar = ms2Var.a;
        }
        if (jqcVar == null) {
            return null;
        }
        ms2 ms2Var2 = new ms2();
        ms2Var2.a = jqcVar;
        return ms2Var2;
    }

    @Override // os2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        d96 d96Var = this.d;
        if (d96Var != null) {
            d96Var.d("setCurrentState");
            d96Var.f(s86.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((vv2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final oz7 p() {
        if (this.n == null) {
            this.n = new oz7(new p1(this, (byte) 20));
            this.d.a(new ks2(this, (byte) 3));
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
            if (zaf.b()) {
                zaf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            oy oyVar = this.s;
            synchronized (oyVar.c) {
                oyVar.b = true;
                ArrayList arrayList = (ArrayList) oyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((dv4) obj).invoke();
                }
                ((ArrayList) oyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final x9 s(t9 t9Var, v9 v9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        js2 js2Var = this.x;
        HashMap hashMap = js2Var.c;
        d96 d96Var = this.d;
        if (d96Var.b.compareTo(s86.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            s86 s86Var = d96Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(s86Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        js2Var.d(str);
        z9 z9Var = (z9) hashMap.get(str);
        if (z9Var == null) {
            z9Var = new z9(d96Var);
        }
        w9 w9Var = new w9(js2Var, str, t9Var, v9Var);
        z9Var.a.a(w9Var);
        z9Var.b.add(w9Var);
        hashMap.put(str, z9Var);
        return new x9(js2Var, str, v9Var, (byte) 0);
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
            ((vv2) it.next()).accept(new bp7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((vv2) it.next()).accept(new rl8(z));
        }
    }
}
