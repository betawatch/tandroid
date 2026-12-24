package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final n41 mBundle;
    private final de1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<u18, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, n41 n41Var, boolean z, T t, de1 de1Var) {
        Objects.requireNonNull(de1Var);
        this.mHostDispatcher = de1Var;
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
        for (Map.Entry<u18, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new f41(entry, convertAndRecast, (byte) 17));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, u18 u18Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(u18Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, n41 n41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new vh((Object) this, z, (Object) n41Var, (byte) 3));
    }

    public boolean removeListener(u18 u18Var) {
        Map<u18, Executor> map = this.mListeners;
        Objects.requireNonNull(u18Var);
        map.remove(u18Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        de1 de1Var = this.mHostDispatcher;
        int i = this.mResultType;
        n41 n41Var = this.mBundle;
        de1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new yn0(de1Var, i, n41Var));
        return true;
    }
}
