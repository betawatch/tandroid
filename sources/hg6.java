// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class hg6 {
    protected final lg6 mLifecycleFragment;

    public hg6(lg6 lg6Var) {
        this.mLifecycleFragment = lg6Var;
    }

    public static lg6 getFragment(gg6 gg6Var) {
        kxd kxdVar;
        ege egeVar;
        Activity activity = gg6Var.a;
        if (!(activity instanceof hy4)) {
            WeakHashMap weakHashMap = kxd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (kxdVar = (kxd) weakReference.get()) != null) {
                return kxdVar;
            }
            try {
                kxd kxdVar2 = (kxd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (kxdVar2 == null || kxdVar2.isRemoving()) {
                    kxdVar2 = new kxd();
                    activity.getFragmentManager().beginTransaction().add(kxdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(kxdVar2));
                return kxdVar2;
            } catch (ClassCastException e) {
                hv3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        hy4 hy4Var = (hy4) activity;
        WeakHashMap weakHashMap2 = ege.p0;
        iz4 s = hy4Var.s();
        WeakHashMap weakHashMap3 = ege.p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(hy4Var);
        if (weakReference2 != null && (egeVar = (ege) weakReference2.get()) != null) {
            return egeVar;
        }
        try {
            ege egeVar2 = (ege) s.D("SLifecycleFragmentImpl");
            if (egeVar2 == null || egeVar2.x) {
                egeVar2 = new ege();
                eg0 eg0Var = new eg0(s);
                eg0Var.f(0, egeVar2, "SLifecycleFragmentImpl");
                eg0Var.e(true, true);
            }
            weakHashMap3.put(hy4Var, new WeakReference(egeVar2));
            return egeVar2;
        } catch (ClassCastException e2) {
            hv3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        zkf.h(e);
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

    public static lg6 getFragment(Activity activity) {
        return getFragment(new gg6(activity));
    }

    public static lg6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
