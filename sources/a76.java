// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class a76 {
    protected final e76 mLifecycleFragment;

    public a76(e76 e76Var) {
        this.mLifecycleFragment = e76Var;
    }

    public static e76 getFragment(z66 z66Var) {
        vfd vfdVar;
        wyd wydVar;
        Activity activity = z66Var.a;
        if (!(activity instanceof ds4)) {
            WeakHashMap weakHashMap = vfd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (vfdVar = (vfd) weakReference.get()) != null) {
                return vfdVar;
            }
            try {
                vfd vfdVar2 = (vfd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (vfdVar2 == null || vfdVar2.isRemoving()) {
                    vfdVar2 = new vfd();
                    activity.getFragmentManager().beginTransaction().add(vfdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(vfdVar2));
                return vfdVar2;
            } catch (ClassCastException e) {
                yt3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        ds4 ds4Var = (ds4) activity;
        WeakHashMap weakHashMap2 = wyd.m0;
        et4 u = ds4Var.u();
        WeakHashMap weakHashMap3 = wyd.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(ds4Var);
        if (weakReference2 != null && (wydVar = (wyd) weakReference2.get()) != null) {
            return wydVar;
        }
        try {
            wyd wydVar2 = (wyd) u.D("SLifecycleFragmentImpl");
            if (wydVar2 == null || wydVar2.x) {
                wydVar2 = new wyd();
                ie0 ie0Var = new ie0(u);
                ie0Var.f(0, wydVar2, "SLifecycleFragmentImpl");
                ie0Var.e(true, true);
            }
            weakHashMap3.put(ds4Var, new WeakReference(wydVar2));
            return wydVar2;
        } catch (ClassCastException e2) {
            yt3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        u2f.h(e);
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

    public static e76 getFragment(Activity activity) {
        return getFragment(new z66(activity));
    }

    public static e76 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
