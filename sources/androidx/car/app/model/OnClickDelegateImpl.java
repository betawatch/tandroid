package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements rz7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final sz7 mOnClickListener;

        public OnClickListenerStub(sz7 sz7Var) {
            this.mOnClickListener = sz7Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onClick$0() {
            this.mOnClickListener.onClick();
            return null;
        }

        @Override // androidx.car.app.model.IOnClickListener
        public void onClick(IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.e.c(iOnDoneCallback, "onClick", new a(this, (byte) 1));
        }
    }

    private OnClickDelegateImpl(sz7 sz7Var, boolean z) {
        this.mListener = new OnClickListenerStub(sz7Var);
        this.mIsParkedOnly = z;
    }

    public static rz7 create(sz7 sz7Var) {
        return new OnClickDelegateImpl(sz7Var, sz7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // rz7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(vz7 vz7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            bqb.f(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
