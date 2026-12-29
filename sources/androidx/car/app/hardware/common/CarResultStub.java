package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final z41 mBundle;
    private final je1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<c28, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, z41 z41Var, boolean z, T t, je1 je1Var) {
        Objects.requireNonNull(je1Var);
        this.mHostDispatcher = je1Var;
        this.mResultType = i;
        this.mBundle = z41Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(z41 z41Var) {
        return (T) z41Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, z41 z41Var) {
        notifyResults(z, z41Var);
        return null;
    }

    private void notifyResults(boolean z, z41 z41Var) {
        T convertAndRecast = z ? convertAndRecast(z41Var) : this.mUnsupportedValue;
        for (Map.Entry<c28, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new a21(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, c28 c28Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(c28Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, z41 z41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ii((Object) this, z, (Object) z41Var, (byte) 3));
    }

    public boolean removeListener(c28 c28Var) {
        Map<c28, Executor> map = this.mListeners;
        Objects.requireNonNull(c28Var);
        map.remove(c28Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        je1 je1Var = this.mHostDispatcher;
        int i = this.mResultType;
        z41 z41Var = this.mBundle;
        je1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new pn0(je1Var, i, z41Var));
        return true;
    }
}
