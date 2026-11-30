package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final i31 mBundle;
    private final uc1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<rt7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, i31 i31Var, boolean z, T t, uc1 uc1Var) {
        Objects.requireNonNull(uc1Var);
        this.mHostDispatcher = uc1Var;
        this.mResultType = i;
        this.mBundle = i31Var;
        this.mIsSingleShot = z;
        Objects.requireNonNull(t);
        this.mUnsupportedValue = t;
    }

    private T convertAndRecast(i31 i31Var) {
        return (T) i31Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyResults$1(Map.Entry entry, Object obj) {
        entry.getKey().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCarHardwareResult$0(boolean z, i31 i31Var) {
        notifyResults(z, i31Var);
        return null;
    }

    private void notifyResults(boolean z, i31 i31Var) {
        T convertAndRecast = z ? convertAndRecast(i31Var) : this.mUnsupportedValue;
        for (Map.Entry<rt7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new a31(entry, convertAndRecast, (byte) 16));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, rt7 rt7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(rt7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, i31 i31Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new ah((Object) this, z, (Object) i31Var, (byte) 3));
    }

    public boolean removeListener(rt7 rt7Var) {
        Map<rt7, Executor> map = this.mListeners;
        Objects.requireNonNull(rt7Var);
        map.remove(rt7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        uc1 uc1Var = this.mHostDispatcher;
        int i = this.mResultType;
        i31 i31Var = this.mBundle;
        uc1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new rm0(uc1Var, i, i31Var));
        return true;
    }
}
