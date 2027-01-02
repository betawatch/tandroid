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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class aq2 extends zp2 implements rqf, hg5, pt9 {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final bw2 b;
    public final lu6 c;
    public final t46 d;
    public final xy e;
    public qqf f;
    public qt9 h;
    public dv7 n;
    public final yp2 r;
    public final xy s;
    public final AtomicInteger w;
    public final up2 x;
    public final CopyOnWriteArrayList y;

    public aq2() {
        bw2 bw2Var = new bw2();
        this.b = bw2Var;
        this.c = new lu6(new w82(this, (byte) 13));
        t46 t46Var = new t46(this);
        this.d = t46Var;
        xy xyVar = new xy(this);
        this.e = xyVar;
        this.n = null;
        yp2 yp2Var = new yp2(this);
        this.r = yp2Var;
        byte b = 0;
        this.s = new xy(yp2Var, new rp2(this, b));
        this.w = new AtomicInteger();
        this.x = new up2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        t46Var.a(new vp2(this, b));
        t46Var.a(new vp2(this, (byte) 1));
        t46Var.a(new vp2(this, (byte) 2));
        xyVar.f();
        iqg.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            vp2 vp2Var = new vp2();
            vp2Var.b = this;
            t46Var.a(vp2Var);
        }
        ((cq) xyVar.d).f("android:support:activity-result", new sp2(this, b));
        tp2 tp2Var = new tp2(this, b);
        if (((aq2) bw2Var.c) != null) {
            tp2Var.a();
        }
        ((CopyOnWriteArraySet) bw2Var.b).add(tp2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // hg5
    public final nqf c() {
        qt9 qt9Var = this.h;
        if (qt9Var == null) {
            qt9Var = new qt9(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = qt9Var;
        }
        return qt9Var;
    }

    @Override // hg5
    public final qk7 d() {
        qk7 qk7Var = new qk7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) qk7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(mqf.e, getApplication());
        }
        linkedHashMap.put(iqg.a, this);
        linkedHashMap.put(iqg.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(iqg.c, getIntent().getExtras());
        }
        return qk7Var;
    }

    @Override // rqf
    public final qqf f() {
        if (getApplication() == null) {
            fce.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        qqf qqfVar = this.f;
        if (qqfVar != null) {
            return qqfVar;
        }
        xp2 xp2Var = (xp2) getLastNonConfigurationInstance();
        if (xp2Var != null) {
            this.f = xp2Var.a;
        }
        qqf qqfVar2 = this.f;
        if (qqfVar2 != null) {
            return qqfVar2;
        }
        qqf qqfVar3 = new qqf();
        this.f = qqfVar3;
        return qqfVar3;
    }

    @Override // pt9
    public final cq g() {
        return (cq) this.e.d;
    }

    @Override // r46
    public final t46 m() {
        return this.d;
    }

    public final void o(dt2 dt2Var) {
        this.y.add(dt2Var);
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
            ((dt2) it.next()).accept(configuration);
        }
    }

    @Override // zp2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        bw2 bw2Var = this.b;
        bw2Var.getClass();
        bw2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) bw2Var.b).iterator();
        while (it.hasNext()) {
            ((tp2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = lc9.b;
        jc9.b(this);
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
            ((nq4) it.next()).a.k();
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
                if (((nq4) it.next()).a.p()) {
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
                dt2 dt2Var = (dt2) it.next();
                configuration.getClass();
                dt2Var.accept(new yj7(z));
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
            ((dt2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((nq4) it.next()).a.q();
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
                dt2 dt2Var = (dt2) it.next();
                configuration.getClass();
                dt2Var.accept(new gg8(z));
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
            ((nq4) it.next()).a.t();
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
        xp2 xp2Var;
        qqf qqfVar = this.f;
        if (qqfVar == null && (xp2Var = (xp2) getLastNonConfigurationInstance()) != null) {
            qqfVar = xp2Var.a;
        }
        if (qqfVar == null) {
            return null;
        }
        xp2 xp2Var2 = new xp2();
        xp2Var2.a = qqfVar;
        return xp2Var2;
    }

    @Override // zp2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        t46 t46Var = this.d;
        if (t46Var != null) {
            t46Var.d("setCurrentState");
            t46Var.f(i46.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((dt2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final dv7 p() {
        if (this.n == null) {
            this.n = new dv7(new o1(this, (byte) 22));
            this.d.a(new vp2(this, (byte) 3));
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
        up2 up2Var = this.x;
        HashMap hashMap = up2Var.c;
        t46 t46Var = this.d;
        if (t46Var.b.compareTo(i46.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            i46 i46Var = t46Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(i46Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        up2Var.d(str);
        aa aaVar = (aa) hashMap.get(str);
        if (aaVar == null) {
            aaVar = new aa(t46Var);
        }
        x9 x9Var = new x9(up2Var, str, u9Var, w9Var);
        aaVar.a.a(x9Var);
        aaVar.b.add(x9Var);
        hashMap.put(str, aaVar);
        return new y9(up2Var, str, w9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (lei.b()) {
                lei.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            xy xyVar = this.s;
            synchronized (xyVar.c) {
                xyVar.b = true;
                ArrayList arrayList = (ArrayList) xyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ls4) obj).invoke();
                }
                ((ArrayList) xyVar.d).clear();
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
            ((dt2) it.next()).accept(new yj7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((dt2) it.next()).accept(new gg8(z));
        }
    }
}
