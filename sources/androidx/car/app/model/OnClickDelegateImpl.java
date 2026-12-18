package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements t68 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final u68 mOnClickListener;

        public OnClickListenerStub(u68 u68Var) {
            this.mOnClickListener = u68Var;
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

    private OnClickDelegateImpl(u68 u68Var, boolean z) {
        this.mListener = new OnClickListenerStub(u68Var);
        this.mIsParkedOnly = z;
    }

    public static t68 create(u68 u68Var) {
        return new OnClickDelegateImpl(u68Var, u68Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // t68
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(x68 x68Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            nhc.n(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
