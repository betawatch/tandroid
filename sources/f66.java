// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class f66 {
    protected final j66 mLifecycleFragment;

    public f66(j66 j66Var) {
        this.mLifecycleFragment = j66Var;
    }

    public static j66 getFragment(e66 e66Var) {
        ved vedVar;
        wxd wxdVar;
        Activity activity = e66Var.a;
        if (!(activity instanceof jr4)) {
            WeakHashMap weakHashMap = ved.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (vedVar = (ved) weakReference.get()) != null) {
                return vedVar;
            }
            try {
                ved vedVar2 = (ved) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (vedVar2 == null || vedVar2.isRemoving()) {
                    vedVar2 = new ved();
                    activity.getFragmentManager().beginTransaction().add(vedVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(vedVar2));
                return vedVar2;
            } catch (ClassCastException e) {
                et3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        jr4 jr4Var = (jr4) activity;
        WeakHashMap weakHashMap2 = wxd.m0;
        ks4 u = jr4Var.u();
        WeakHashMap weakHashMap3 = wxd.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(jr4Var);
        if (weakReference2 != null && (wxdVar = (wxd) weakReference2.get()) != null) {
            return wxdVar;
        }
        try {
            wxd wxdVar2 = (wxd) u.D("SLifecycleFragmentImpl");
            if (wxdVar2 == null || wxdVar2.x) {
                wxdVar2 = new wxd();
                ud0 ud0Var = new ud0(u);
                ud0Var.f(0, wxdVar2, "SLifecycleFragmentImpl");
                ud0Var.e(true, true);
            }
            weakHashMap3.put(jr4Var, new WeakReference(wxdVar2));
            return wxdVar2;
        } catch (ClassCastException e2) {
            et3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        w1f.h(e);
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

    public static j66 getFragment(Activity activity) {
        return getFragment(new e66(activity));
    }

    public static j66 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
