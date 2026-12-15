// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class r96 {
    protected final v96 mLifecycleFragment;

    public r96(v96 v96Var) {
        this.mLifecycleFragment = v96Var;
    }

    public static v96 getFragment(q96 q96Var) {
        ekd ekdVar;
        e3e e3eVar;
        Activity activity = q96Var.a;
        if (!(activity instanceof gt4)) {
            WeakHashMap weakHashMap = ekd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (ekdVar = (ekd) weakReference.get()) != null) {
                return ekdVar;
            }
            try {
                ekd ekdVar2 = (ekd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (ekdVar2 == null || ekdVar2.isRemoving()) {
                    ekdVar2 = new ekd();
                    activity.getFragmentManager().beginTransaction().add(ekdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(ekdVar2));
                return ekdVar2;
            } catch (ClassCastException e) {
                vu3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        gt4 gt4Var = (gt4) activity;
        WeakHashMap weakHashMap2 = e3e.m0;
        iu4 t = gt4Var.t();
        WeakHashMap weakHashMap3 = e3e.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(gt4Var);
        if (weakReference2 != null && (e3eVar = (e3e) weakReference2.get()) != null) {
            return e3eVar;
        }
        try {
            e3e e3eVar2 = (e3e) t.D("SLifecycleFragmentImpl");
            if (e3eVar2 == null || e3eVar2.x) {
                e3eVar2 = new e3e();
                te0 te0Var = new te0(t);
                te0Var.f(0, e3eVar2, "SLifecycleFragmentImpl");
                te0Var.e(true, true);
            }
            weakHashMap3.put(gt4Var, new WeakReference(e3eVar2));
            return e3eVar2;
        } catch (ClassCastException e2) {
            vu3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        j7f.h(e);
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

    public static v96 getFragment(Activity activity) {
        return getFragment(new q96(activity));
    }

    public static v96 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
