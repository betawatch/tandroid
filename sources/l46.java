// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class l46 {
    protected final p46 mLifecycleFragment;

    public l46(p46 p46Var) {
        this.mLifecycleFragment = p46Var;
    }

    public static p46 getFragment(k46 k46Var) {
        cig cigVar;
        t0h t0hVar;
        Activity activity = k46Var.a;
        if (!(activity instanceof vp4)) {
            WeakHashMap weakHashMap = cig.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (cigVar = (cig) weakReference.get()) != null) {
                return cigVar;
            }
            try {
                cig cigVar2 = (cig) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (cigVar2 == null || cigVar2.isRemoving()) {
                    cigVar2 = new cig();
                    activity.getFragmentManager().beginTransaction().add(cigVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(cigVar2));
                return cigVar2;
            } catch (ClassCastException e) {
                cp3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        vp4 vp4Var = (vp4) activity;
        WeakHashMap weakHashMap2 = t0h.p0;
        vq4 t = vp4Var.t();
        WeakHashMap weakHashMap3 = t0h.p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(vp4Var);
        if (weakReference2 != null && (t0hVar = (t0h) weakReference2.get()) != null) {
            return t0hVar;
        }
        try {
            t0h t0hVar2 = (t0h) t.D("SLifecycleFragmentImpl");
            if (t0hVar2 == null || t0hVar2.x) {
                t0hVar2 = new t0h();
                cf0 cf0Var = new cf0(t);
                cf0Var.f(0, t0hVar2, "SLifecycleFragmentImpl");
                cf0Var.e(true, true);
            }
            weakHashMap3.put(vp4Var, new WeakReference(t0hVar2));
            return t0hVar2;
        } catch (ClassCastException e2) {
            cp3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        c7i.h(e);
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

    public static p46 getFragment(Activity activity) {
        return getFragment(new k46(activity));
    }

    public static p46 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
