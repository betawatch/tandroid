// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class t86 {
    protected final x86 mLifecycleFragment;

    public t86(x86 x86Var) {
        this.mLifecycleFragment = x86Var;
    }

    public static x86 getFragment(s86 s86Var) {
        bid bidVar;
        c1e c1eVar;
        Activity activity = s86Var.a;
        if (!(activity instanceof rs4)) {
            WeakHashMap weakHashMap = bid.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (bidVar = (bid) weakReference.get()) != null) {
                return bidVar;
            }
            try {
                bid bidVar2 = (bid) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (bidVar2 == null || bidVar2.isRemoving()) {
                    bidVar2 = new bid();
                    activity.getFragmentManager().beginTransaction().add(bidVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(bidVar2));
                return bidVar2;
            } catch (ClassCastException e) {
                fu3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        rs4 rs4Var = (rs4) activity;
        WeakHashMap weakHashMap2 = c1e.m0;
        tt4 s = rs4Var.s();
        WeakHashMap weakHashMap3 = c1e.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(rs4Var);
        if (weakReference2 != null && (c1eVar = (c1e) weakReference2.get()) != null) {
            return c1eVar;
        }
        try {
            c1e c1eVar2 = (c1e) s.D("SLifecycleFragmentImpl");
            if (c1eVar2 == null || c1eVar2.x) {
                c1eVar2 = new c1e();
                se0 se0Var = new se0(s);
                se0Var.f(0, c1eVar2, "SLifecycleFragmentImpl");
                se0Var.e(true, true);
            }
            weakHashMap3.put(rs4Var, new WeakReference(c1eVar2));
            return c1eVar2;
        } catch (ClassCastException e2) {
            fu3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        f5f.h(e);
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

    public static x86 getFragment(Activity activity) {
        return getFragment(new s86(activity));
    }

    public static x86 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
