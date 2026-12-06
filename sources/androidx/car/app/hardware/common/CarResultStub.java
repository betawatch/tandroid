package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final l41 mBundle;
    private final yd1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<ky7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, l41 l41Var, boolean z, T t, yd1 yd1Var) {
        Objects.requireNonNull(yd1Var);
        this.mHostDispatcher = yd1Var;
        this.mResultType = i;
        this.mBundle = l41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(l41 l41Var) {
        return (T) l41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, l41 l41Var) {
        notifyResults(z, l41Var);
        return null;
    }

    private void notifyResults(boolean z, l41 l41Var) {
        T convertAndRecast = z ? convertAndRecast(l41Var) : this.mUnsupportedValue;
        for (Map.Entry<ky7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new d41(entry, convertAndRecast, (byte) 16));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, ky7 ky7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(ky7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, l41 l41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ph((Object) this, z, (Object) l41Var, (byte) 3));
    }

    public boolean removeListener(ky7 ky7Var) {
        Map<ky7, Executor> map = this.mListeners;
        Objects.requireNonNull(ky7Var);
        map.remove(ky7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        yd1 yd1Var = this.mHostDispatcher;
        int i = this.mResultType;
        l41 l41Var = this.mBundle;
        yd1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new un0(yd1Var, i, l41Var));
        return true;
    }
}
