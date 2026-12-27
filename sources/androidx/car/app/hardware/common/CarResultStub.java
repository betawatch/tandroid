package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final b61 mBundle;
    private final rf1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<b88, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, b61 b61Var, boolean z, T t, rf1 rf1Var) {
        Objects.requireNonNull(rf1Var);
        this.mHostDispatcher = rf1Var;
        this.mResultType = i;
        this.mBundle = b61Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(b61 b61Var) {
        return (T) b61Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, b61 b61Var) {
        notifyResults(z, b61Var);
        return null;
    }

    private void notifyResults(boolean z, b61 b61Var) {
        T convertAndRecast = z ? convertAndRecast(b61Var) : this.mUnsupportedValue;
        for (Map.Entry<b88, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new b31(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, b88 b88Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(b88Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, b61 b61Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new vi((Object) this, z, (Object) b61Var, (byte) 3));
    }

    public boolean removeListener(b88 b88Var) {
        Map<b88, Executor> map = this.mListeners;
        Objects.requireNonNull(b88Var);
        map.remove(b88Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        rf1 rf1Var = this.mHostDispatcher;
        int i = this.mResultType;
        b61 b61Var = this.mBundle;
        rf1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new lo0(rf1Var, i, b61Var));
        return true;
    }
}
