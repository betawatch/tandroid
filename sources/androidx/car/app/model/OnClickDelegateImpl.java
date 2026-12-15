package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements d08 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final e08 mOnClickListener;

        public OnClickListenerStub(e08 e08Var) {
            this.mOnClickListener = e08Var;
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

    private OnClickDelegateImpl(e08 e08Var, boolean z) {
        this.mListener = new OnClickListenerStub(e08Var);
        this.mIsParkedOnly = z;
    }

    public static d08 create(e08 e08Var) {
        return new OnClickDelegateImpl(e08Var, e08Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // d08
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(h08 h08Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            irb.c(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
