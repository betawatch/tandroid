package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final g41 mBundle;
    private final td1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<uw7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, g41 g41Var, boolean z, T t, td1 td1Var) {
        Objects.requireNonNull(td1Var);
        this.mHostDispatcher = td1Var;
        this.mResultType = i;
        this.mBundle = g41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(g41 g41Var) {
        return (T) g41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, g41 g41Var) {
        notifyResults(z, g41Var);
        return null;
    }

    private void notifyResults(boolean z, g41 g41Var) {
        T convertAndRecast = z ? convertAndRecast(g41Var) : this.mUnsupportedValue;
        for (Map.Entry<uw7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new y31(entry, convertAndRecast, (byte) 16));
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
    public void onCarHardwareResult(int i, boolean z, g41 g41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new jh((Object) this, z, (Object) g41Var, (byte) 3));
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
        td1 td1Var = this.mHostDispatcher;
        int i = this.mResultType;
        g41 g41Var = this.mBundle;
        td1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new pn0(td1Var, i, g41Var));
        return true;
    }
}
