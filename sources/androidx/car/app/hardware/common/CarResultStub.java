package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final q41 mBundle;
    private final de1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<cz7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, q41 q41Var, boolean z, T t, de1 de1Var) {
        Objects.requireNonNull(de1Var);
        this.mHostDispatcher = de1Var;
        this.mResultType = i;
        this.mBundle = q41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(q41 q41Var) {
        return (T) q41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, q41 q41Var) {
        notifyResults(z, q41Var);
        return null;
    }

    private void notifyResults(boolean z, q41 q41Var) {
        T convertAndRecast = z ? convertAndRecast(q41Var) : this.mUnsupportedValue;
        for (Map.Entry<cz7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new i41(entry, convertAndRecast, (byte) 17));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, cz7 cz7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(cz7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, q41 q41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new uh((Object) this, z, (Object) q41Var, (byte) 3));
    }

    public boolean removeListener(cz7 cz7Var) {
        Map<cz7, Executor> map = this.mListeners;
        Objects.requireNonNull(cz7Var);
        map.remove(cz7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        de1 de1Var = this.mHostDispatcher;
        int i = this.mResultType;
        q41 q41Var = this.mBundle;
        de1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new ao0(de1Var, i, q41Var));
        return true;
    }
}
