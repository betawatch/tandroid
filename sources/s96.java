// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class s96 {
    protected final w96 mLifecycleFragment;

    public s96(w96 w96Var) {
        this.mLifecycleFragment = w96Var;
    }

    public static w96 getFragment(r96 r96Var) {
        gkd gkdVar;
        g3e g3eVar;
        Activity activity = r96Var.a;
        if (!(activity instanceof ht4)) {
            WeakHashMap weakHashMap = gkd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (gkdVar = (gkd) weakReference.get()) != null) {
                return gkdVar;
            }
            try {
                gkd gkdVar2 = (gkd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (gkdVar2 == null || gkdVar2.isRemoving()) {
                    gkdVar2 = new gkd();
                    activity.getFragmentManager().beginTransaction().add(gkdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(gkdVar2));
                return gkdVar2;
            } catch (ClassCastException e) {
                wu3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        ht4 ht4Var = (ht4) activity;
        WeakHashMap weakHashMap2 = g3e.m0;
        ju4 t = ht4Var.t();
        WeakHashMap weakHashMap3 = g3e.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(ht4Var);
        if (weakReference2 != null && (g3eVar = (g3e) weakReference2.get()) != null) {
            return g3eVar;
        }
        try {
            g3e g3eVar2 = (g3e) t.D("SLifecycleFragmentImpl");
            if (g3eVar2 == null || g3eVar2.x) {
                g3eVar2 = new g3e();
                te0 te0Var = new te0(t);
                te0Var.f(0, g3eVar2, "SLifecycleFragmentImpl");
                te0Var.e(true, true);
            }
            weakHashMap3.put(ht4Var, new WeakReference(g3eVar2));
            return g3eVar2;
        } catch (ClassCastException e2) {
            wu3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        l7f.h(e);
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

    public static w96 getFragment(Activity activity) {
        return getFragment(new r96(activity));
    }

    public static w96 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
