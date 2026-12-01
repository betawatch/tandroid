package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final t31 mBundle;
    private final gd1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<dw7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, t31 t31Var, boolean z, T t, gd1 gd1Var) {
        Objects.requireNonNull(gd1Var);
        this.mHostDispatcher = gd1Var;
        this.mResultType = i;
        this.mBundle = t31Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(t31 t31Var) {
        return (T) t31Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, t31 t31Var) {
        notifyResults(z, t31Var);
        return null;
    }

    private void notifyResults(boolean z, t31 t31Var) {
        T convertAndRecast = z ? convertAndRecast(t31Var) : this.mUnsupportedValue;
        for (Map.Entry<dw7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new l31(entry, convertAndRecast, (byte) 16));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, dw7 dw7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(dw7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, t31 t31Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ah((Object) this, z, (Object) t31Var, (byte) 3));
    }

    public boolean removeListener(dw7 dw7Var) {
        Map<dw7, Executor> map = this.mListeners;
        Objects.requireNonNull(dw7Var);
        map.remove(dw7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        gd1 gd1Var = this.mHostDispatcher;
        int i = this.mResultType;
        t31 t31Var = this.mBundle;
        gd1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new cn0(gd1Var, i, t31Var));
        return true;
    }
}
