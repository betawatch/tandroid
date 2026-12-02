package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final f41 mBundle;
    private final sd1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<uw7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, f41 f41Var, boolean z, T t, sd1 sd1Var) {
        Objects.requireNonNull(sd1Var);
        this.mHostDispatcher = sd1Var;
        this.mResultType = i;
        this.mBundle = f41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(f41 f41Var) {
        return (T) f41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, f41 f41Var) {
        notifyResults(z, f41Var);
        return null;
    }

    private void notifyResults(boolean z, f41 f41Var) {
        T convertAndRecast = z ? convertAndRecast(f41Var) : this.mUnsupportedValue;
        for (Map.Entry<uw7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new x31(entry, convertAndRecast, (byte) 16));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, uw7 uw7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(uw7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, f41 f41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ih((Object) this, z, (Object) f41Var, (byte) 3));
    }

    public boolean removeListener(uw7 uw7Var) {
        Map<uw7, Executor> map = this.mListeners;
        Objects.requireNonNull(uw7Var);
        map.remove(uw7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        sd1 sd1Var = this.mHostDispatcher;
        int i = this.mResultType;
        f41 f41Var = this.mBundle;
        sd1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new on0(sd1Var, i, f41Var));
        return true;
    }
}
