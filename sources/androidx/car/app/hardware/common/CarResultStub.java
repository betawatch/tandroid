package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final h61 mBundle;
    private final xf1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<g88, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, h61 h61Var, boolean z, T t, xf1 xf1Var) {
        Objects.requireNonNull(xf1Var);
        this.mHostDispatcher = xf1Var;
        this.mResultType = i;
        this.mBundle = h61Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(h61 h61Var) {
        return (T) h61Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, h61 h61Var) {
        notifyResults(z, h61Var);
        return null;
    }

    private void notifyResults(boolean z, h61 h61Var) {
        T convertAndRecast = z ? convertAndRecast(h61Var) : this.mUnsupportedValue;
        for (Map.Entry<g88, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new h31(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, g88 g88Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(g88Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, h61 h61Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new wi((Object) this, z, (Object) h61Var, (byte) 3));
    }

    public boolean removeListener(g88 g88Var) {
        Map<g88, Executor> map = this.mListeners;
        Objects.requireNonNull(g88Var);
        map.remove(g88Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        xf1 xf1Var = this.mHostDispatcher;
        int i = this.mResultType;
        h61 h61Var = this.mBundle;
        xf1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new po0(xf1Var, i, h61Var));
        return true;
    }
}
