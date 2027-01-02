package androidx.car.app.hardware.common;

import android.os.IBinder;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.hardware.ICarHardwareResult;
import androidx.car.app.utils.e;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class CarResultStub<T> extends ICarHardwareResult.Stub {
    private final h41 mBundle;
    private final od1 mHostDispatcher;
    private final boolean mIsSingleShot;
    private final Map<ev7, Executor> mListeners = new HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, h41 h41Var, boolean z, T t, od1 od1Var) {
        Objects.requireNonNull(od1Var);
        this.mHostDispatcher = od1Var;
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
        for (Map.Entry<ev7, Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new k11(entry, convertAndRecast, (byte) 19));
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    public void addListener(Executor executor, ev7 ev7Var) {
        this.mListeners.isEmpty();
        Objects.requireNonNull(ev7Var);
        throw new ClassCastException();
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, boolean z, h41 h41Var, IBinder iBinder) {
        e.c(IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new mi((Object) this, z, (Object) h41Var, (byte) 3));
    }

    public boolean removeListener(ev7 ev7Var) {
        Map<ev7, Executor> map = this.mListeners;
        Objects.requireNonNull(ev7Var);
        map.remove(ev7Var);
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        od1 od1Var = this.mHostDispatcher;
        int i = this.mResultType;
        h41 h41Var = this.mBundle;
        od1Var.getClass();
        e.d("unsubscribeCarHardwareResult", new gn0(od1Var, i, h41Var));
        return true;
    }
}
