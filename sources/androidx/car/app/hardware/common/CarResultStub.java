package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final a61 mBundle;
    private final qf1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<e78, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, a61 a61Var, boolean z, T t, qf1 qf1Var) {
        Objects.requireNonNull(qf1Var);
        this.mHostDispatcher = qf1Var;
        this.mResultType = i;
        this.mBundle = a61Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(a61 a61Var) {
        return (T) a61Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, a61 a61Var) {
        notifyResults(z, a61Var);
        return null;
    }

    private void notifyResults(boolean z, a61 a61Var) {
        T convertAndRecast = z ? convertAndRecast(a61Var) : this.mUnsupportedValue;
        for (Map.Entry<e78, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new a31(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, e78 e78Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(e78Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, a61 a61Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new vi((Object) this, z, (Object) a61Var, (byte) 3));
    }

    public boolean removeListener(e78 e78Var) {
        Map<e78, Executor> map = this.mListeners;
        Objects.requireNonNull(e78Var);
        map.remove(e78Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        qf1 qf1Var = this.mHostDispatcher;
        int i = this.mResultType;
        a61 a61Var = this.mBundle;
        qf1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new lo0(qf1Var, i, a61Var));
        return true;
    }
}
