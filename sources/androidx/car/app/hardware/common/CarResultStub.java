package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final n41 mBundle;
    private final ud1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<ux7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, n41 n41Var, boolean z, T t, ud1 ud1Var) {
        Objects.requireNonNull(ud1Var);
        this.mHostDispatcher = ud1Var;
        this.mResultType = i;
        this.mBundle = n41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(n41 n41Var) {
        return (T) n41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, n41 n41Var) {
        notifyResults(z, n41Var);
        return null;
    }

    private void notifyResults(boolean z, n41 n41Var) {
        T convertAndRecast = z ? convertAndRecast(n41Var) : this.mUnsupportedValue;
        for (Map.Entry<ux7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new p11(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, ux7 ux7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(ux7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, n41 n41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new li((Object) this, z, (Object) n41Var, (byte) 3));
    }

    public boolean removeListener(ux7 ux7Var) {
        Map<ux7, Executor> map = this.mListeners;
        Objects.requireNonNull(ux7Var);
        map.remove(ux7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        ud1 ud1Var = this.mHostDispatcher;
        int i = this.mResultType;
        n41 n41Var = this.mBundle;
        ud1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new jn0(ud1Var, i, n41Var));
        return true;
    }
}
