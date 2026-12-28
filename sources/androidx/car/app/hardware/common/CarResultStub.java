package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final y41 mBundle;
    private final ie1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<l08, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, y41 y41Var, boolean z, T t, ie1 ie1Var) {
        Objects.requireNonNull(ie1Var);
        this.mHostDispatcher = ie1Var;
        this.mResultType = i;
        this.mBundle = y41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(y41 y41Var) {
        return (T) y41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, y41 y41Var) {
        notifyResults(z, y41Var);
        return null;
    }

    private void notifyResults(boolean z, y41 y41Var) {
        T convertAndRecast = z ? convertAndRecast(y41Var) : this.mUnsupportedValue;
        for (Map.Entry<l08, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new z11(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, l08 l08Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(l08Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, y41 y41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ii((Object) this, z, (Object) y41Var, (byte) 3));
    }

    public boolean removeListener(l08 l08Var) {
        Map<l08, Executor> map = this.mListeners;
        Objects.requireNonNull(l08Var);
        map.remove(l08Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        ie1 ie1Var = this.mHostDispatcher;
        int i = this.mResultType;
        y41 y41Var = this.mBundle;
        ie1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new pn0(ie1Var, i, y41Var));
        return true;
    }
}
