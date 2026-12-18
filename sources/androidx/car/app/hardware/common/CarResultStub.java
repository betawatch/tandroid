package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final h51 mBundle;
    private final xe1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<r68, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, h51 h51Var, boolean z, T t, xe1 xe1Var) {
        Objects.requireNonNull(xe1Var);
        this.mHostDispatcher = xe1Var;
        this.mResultType = i;
        this.mBundle = h51Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(h51 h51Var) {
        return (T) h51Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, h51 h51Var) {
        notifyResults(z, h51Var);
        return null;
    }

    private void notifyResults(boolean z, h51 h51Var) {
        T convertAndRecast = z ? convertAndRecast(h51Var) : this.mUnsupportedValue;
        for (Map.Entry<r68, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new m21(entry, convertAndRecast, (byte) 18));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, r68 r68Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(r68Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, h51 h51Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new wh((Object) this, z, (Object) h51Var, (byte) 3));
    }

    public boolean removeListener(r68 r68Var) {
        Map<r68, Executor> map = this.mListeners;
        Objects.requireNonNull(r68Var);
        map.remove(r68Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        xe1 xe1Var = this.mHostDispatcher;
        int i = this.mResultType;
        h51 h51Var = this.mBundle;
        xe1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new pn0(xe1Var, i, h51Var));
        return true;
    }
}
