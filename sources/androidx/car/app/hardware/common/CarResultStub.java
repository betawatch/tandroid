package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final i31 mBundle;
    private final vc1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<zu7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, i31 i31Var, boolean z, T t, vc1 vc1Var) {
        Objects.requireNonNull(vc1Var);
        this.mHostDispatcher = vc1Var;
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
        for (Map.Entry<zu7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new a31(entry, convertAndRecast, (byte) 16));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, zu7 zu7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(zu7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, i31 i31Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new bh((Object) this, z, (Object) i31Var, (byte) 3));
    }

    public boolean removeListener(zu7 zu7Var) {
        Map<zu7, Executor> map = this.mListeners;
        Objects.requireNonNull(zu7Var);
        map.remove(zu7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        vc1 vc1Var = this.mHostDispatcher;
        int i = this.mResultType;
        i31 i31Var = this.mBundle;
        vc1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new rm0(vc1Var, i, i31Var));
        return true;
    }
}
