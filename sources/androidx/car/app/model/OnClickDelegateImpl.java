package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements du7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final eu7 mOnClickListener;

        public OnClickListenerStub(eu7 eu7Var) {
            this.mOnClickListener = eu7Var;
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

    private OnClickDelegateImpl(eu7 eu7Var, boolean z) {
        this.mListener = new OnClickListenerStub(eu7Var);
        this.mIsParkedOnly = z;
    }

    public static du7 create(eu7 eu7Var) {
        return new OnClickDelegateImpl(eu7Var, eu7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // du7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(hu7 hu7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            okb.i(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
