package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final t31 mBundle;
    private final gd1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<ew7, Executor> mListeners = new HashMap();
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
        for (Map.Entry<ew7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new l31(entry, convertAndRecast, (byte) 16));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, ew7 ew7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(ew7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, t31 t31Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ah((Object) this, z, (Object) t31Var, (byte) 3));
    }

    public boolean removeListener(ew7 ew7Var) {
        Map<ew7, Executor> map = this.mListeners;
        Objects.requireNonNull(ew7Var);
        map.remove(ew7Var);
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
