package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements g08 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final h08 mOnClickListener;

        public OnClickListenerStub(h08 h08Var) {
            this.mOnClickListener = h08Var;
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

    private OnClickDelegateImpl(h08 h08Var, boolean z) {
        this.mListener = new OnClickListenerStub(h08Var);
        this.mIsParkedOnly = z;
    }

    public static g08 create(h08 h08Var) {
        return new OnClickDelegateImpl(h08Var, h08Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // g08
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(k08 k08Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            prb.c(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
