// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ga6 {
    protected final ka6 mLifecycleFragment;

    public ga6(ka6 ka6Var) {
        this.mLifecycleFragment = ka6Var;
    }

    public static ka6 getFragment(fa6 fa6Var) {
        qnd qndVar;
        r6e r6eVar;
        Activity activity = fa6Var.a;
        if (!(activity instanceof ht4)) {
            WeakHashMap weakHashMap = qnd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (qndVar = (qnd) weakReference.get()) != null) {
                return qndVar;
            }
            try {
                qnd qndVar2 = (qnd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (qndVar2 == null || qndVar2.isRemoving()) {
                    qndVar2 = new qnd();
                    activity.getFragmentManager().beginTransaction().add(qndVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(qndVar2));
                return qndVar2;
            } catch (ClassCastException e) {
                xu3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        ht4 ht4Var = (ht4) activity;
        WeakHashMap weakHashMap2 = r6e.m0;
        iu4 u = ht4Var.u();
        WeakHashMap weakHashMap3 = r6e.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(ht4Var);
        if (weakReference2 != null && (r6eVar = (r6e) weakReference2.get()) != null) {
            return r6eVar;
        }
        try {
            r6e r6eVar2 = (r6e) u.D("SLifecycleFragmentImpl");
            if (r6eVar2 == null || r6eVar2.x) {
                r6eVar2 = new r6e();
                te0 te0Var = new te0(u);
                te0Var.f(0, r6eVar2, "SLifecycleFragmentImpl");
                te0Var.e(true, true);
            }
            weakHashMap3.put(ht4Var, new WeakReference(r6eVar2));
            return r6eVar2;
        } catch (ClassCastException e2) {
            xu3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        raf.h(e);
        return e;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static ka6 getFragment(Activity activity) {
        return getFragment(new fa6(activity));
    }

    public static ka6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
