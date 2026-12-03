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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class fs2 extends es2 implements unc, ji5, fz9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final py2 b;
    public final no3 c;
    public final h76 d;
    public final dy e;
    public tnc f;
    public gz9 h;
    public tw7 n;
    public final ds2 r;
    public final dy s;
    public final AtomicInteger w;
    public final zr2 x;
    public final CopyOnWriteArrayList y;

    public fs2() {
        py2 py2Var = new py2();
        this.b = py2Var;
        this.c = new no3(new be2(this, (byte) 11));
        h76 h76Var = new h76(this);
        this.d = h76Var;
        dy dyVar = new dy(this);
        this.e = dyVar;
        this.n = null;
        ds2 ds2Var = new ds2(this);
        this.r = ds2Var;
        byte b = 0;
        this.s = new dy(ds2Var, new wr2(this, b));
        this.w = new AtomicInteger();
        this.x = new zr2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        h76Var.a(new as2(this, b));
        h76Var.a(new as2(this, (byte) 1));
        h76Var.a(new as2(this, (byte) 2));
        dyVar.f();
        fod.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            as2 as2Var = new as2();
            as2Var.b = this;
            h76Var.a(as2Var);
        }
        ((ap) dyVar.d).f("android:support:activity-result", new xr2(this, b));
        yr2 yr2Var = new yr2(this, b);
        if (((fs2) py2Var.c) != null) {
            yr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(yr2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // ji5
    public final snc c() {
        gz9 gz9Var = this.h;
        if (gz9Var == null) {
            gz9Var = new gz9(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = gz9Var;
        }
        return gz9Var;
    }

    @Override // ji5
    public final qn7 d() {
        qn7 qn7Var = new qn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) qn7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(rnc.I, getApplication());
        }
        linkedHashMap.put(fod.a, this);
        linkedHashMap.put(fod.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(fod.c, getIntent().getExtras());
        }
        return qn7Var;
    }

    @Override // unc
    public final tnc f() {
        if (getApplication() == null) {
            knb.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        tnc tncVar = this.f;
        if (tncVar != null) {
            return tncVar;
        }
        cs2 cs2Var = (cs2) getLastNonConfigurationInstance();
        if (cs2Var != null) {
            this.f = cs2Var.a;
        }
        tnc tncVar2 = this.f;
        if (tncVar2 != null) {
            return tncVar2;
        }
        tnc tncVar3 = new tnc();
        this.f = tncVar3;
        return tncVar3;
    }

    @Override // fz9
    public final ap g() {
        return (ap) this.e.d;
    }

    @Override // f76
    public final h76 m() {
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

    @Override // es2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        py2 py2Var = this.b;
        py2Var.getClass();
        py2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) py2Var.b).iterator();
        while (it.hasNext()) {
            ((yr2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = bh9.b;
        zg9.b(this);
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
            ((vs4) it.next()).a.k();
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
                if (((vs4) it.next()).a.p()) {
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
                lv2Var.accept(new dn7(z));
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
            ((vs4) it.next()).a.q();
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
                lv2Var.accept(new vi8(z));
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
            ((vs4) it.next()).a.t();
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
        cs2 cs2Var;
        tnc tncVar = this.f;
        if (tncVar == null && (cs2Var = (cs2) getLastNonConfigurationInstance()) != null) {
            tncVar = cs2Var.a;
        }
        if (tncVar == null) {
            return null;
        }
        cs2 cs2Var2 = new cs2();
        cs2Var2.a = tncVar;
        return cs2Var2;
    }

    @Override // es2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        h76 h76Var = this.d;
        if (h76Var != null) {
            h76Var.d("setCurrentState");
            h76Var.f(w66.c);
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

    public final tw7 p() {
        if (this.n == null) {
            this.n = new tw7(new p1(this, (byte) 20));
            this.d.a(new as2(this, (byte) 3));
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
            if (d8f.b()) {
                d8f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            dy dyVar = this.s;
            synchronized (dyVar.c) {
                dyVar.b = true;
                ArrayList arrayList = (ArrayList) dyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ku4) obj).invoke();
                }
                ((ArrayList) dyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final v9 s(r9 r9Var, t9 t9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        zr2 zr2Var = this.x;
        HashMap hashMap = zr2Var.c;
        h76 h76Var = this.d;
        if (h76Var.b.compareTo(w66.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            w66 w66Var = h76Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(w66Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        zr2Var.d(str);
        x9 x9Var = (x9) hashMap.get(str);
        if (x9Var == null) {
            x9Var = new x9(h76Var);
        }
        u9 u9Var = new u9(zr2Var, str, r9Var, t9Var);
        x9Var.a.a(u9Var);
        x9Var.b.add(u9Var);
        hashMap.put(str, x9Var);
        return new v9(zr2Var, str, t9Var, (byte) 0);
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
            ((lv2) it.next()).accept(new dn7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((lv2) it.next()).accept(new vi8(z));
        }
    }
}
