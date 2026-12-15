// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class p96 {
    protected final t96 mLifecycleFragment;

    public p96(t96 t96Var) {
        this.mLifecycleFragment = t96Var;
    }

    public static t96 getFragment(o96 o96Var) {
        vjd vjdVar;
        u2e u2eVar;
        Activity activity = o96Var.a;
        if (!(activity instanceof et4)) {
            WeakHashMap weakHashMap = vjd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (vjdVar = (vjd) weakReference.get()) != null) {
                return vjdVar;
            }
            try {
                vjd vjdVar2 = (vjd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (vjdVar2 == null || vjdVar2.isRemoving()) {
                    vjdVar2 = new vjd();
                    activity.getFragmentManager().beginTransaction().add(vjdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(vjdVar2));
                return vjdVar2;
            } catch (ClassCastException e) {
                tu3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        et4 et4Var = (et4) activity;
        WeakHashMap weakHashMap2 = u2e.m0;
        gu4 t = et4Var.t();
        WeakHashMap weakHashMap3 = u2e.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(et4Var);
        if (weakReference2 != null && (u2eVar = (u2e) weakReference2.get()) != null) {
            return u2eVar;
        }
        try {
            u2e u2eVar2 = (u2e) t.D("SLifecycleFragmentImpl");
            if (u2eVar2 == null || u2eVar2.x) {
                u2eVar2 = new u2e();
                te0 te0Var = new te0(t);
                te0Var.f(0, u2eVar2, "SLifecycleFragmentImpl");
                te0Var.e(true, true);
            }
            weakHashMap3.put(et4Var, new WeakReference(u2eVar2));
            return u2eVar2;
        } catch (ClassCastException e2) {
            tu3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        z6f.h(e);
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

    public static t96 getFragment(Activity activity) {
        return getFragment(new o96(activity));
    }

    public static t96 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
