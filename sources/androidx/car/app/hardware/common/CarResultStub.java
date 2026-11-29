package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final h41 mBundle;
    private final ud1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<bu7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, h41 h41Var, boolean z, T t, ud1 ud1Var) {
        Objects.requireNonNull(ud1Var);
        this.mHostDispatcher = ud1Var;
        this.mResultType = i;
        this.mBundle = h41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(h41 h41Var) {
        return (T) h41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, h41 h41Var) {
        notifyResults(z, h41Var);
        return null;
    }

    private void notifyResults(boolean z, h41 h41Var) {
        T convertAndRecast = z ? convertAndRecast(h41Var) : this.mUnsupportedValue;
        for (Map.Entry<bu7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new z31(entry, convertAndRecast, (byte) 17));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, bu7 bu7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(bu7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, h41 h41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new bi((Object) this, z, (Object) h41Var, (byte) 3));
    }

    public boolean removeListener(bu7 bu7Var) {
        Map<bu7, Executor> map = this.mListeners;
        Objects.requireNonNull(bu7Var);
        map.remove(bu7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        ud1 ud1Var = this.mHostDispatcher;
        int i = this.mResultType;
        h41 h41Var = this.mBundle;
        ud1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new rn0(ud1Var, i, h41Var));
        return true;
    }
}
