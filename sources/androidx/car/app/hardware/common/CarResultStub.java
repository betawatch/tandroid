package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final f61 mBundle;
    private final vf1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<j78, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, f61 f61Var, boolean z, T t, vf1 vf1Var) {
        Objects.requireNonNull(vf1Var);
        this.mHostDispatcher = vf1Var;
        this.mResultType = i;
        this.mBundle = f61Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(f61 f61Var) {
        return (T) f61Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, f61 f61Var) {
        notifyResults(z, f61Var);
        return null;
    }

    private void notifyResults(boolean z, f61 f61Var) {
        T convertAndRecast = z ? convertAndRecast(f61Var) : this.mUnsupportedValue;
        for (Map.Entry<j78, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new f31(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, j78 j78Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(j78Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, f61 f61Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new wi((Object) this, z, (Object) f61Var, (byte) 3));
    }

    public boolean removeListener(j78 j78Var) {
        Map<j78, Executor> map = this.mListeners;
        Objects.requireNonNull(j78Var);
        map.remove(j78Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        vf1 vf1Var = this.mHostDispatcher;
        int i = this.mResultType;
        f61 f61Var = this.mBundle;
        vf1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new oo0(vf1Var, i, f61Var));
        return true;
    }
}
