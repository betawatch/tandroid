package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements l78 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final m78 mOnClickListener;

        public OnClickListenerStub(m78 m78Var) {
            this.mOnClickListener = m78Var;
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

    private OnClickDelegateImpl(m78 m78Var, boolean z) {
        this.mListener = new OnClickListenerStub(m78Var);
        this.mIsParkedOnly = z;
    }

    public static l78 create(m78 m78Var) {
        return new OnClickDelegateImpl(m78Var, m78Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // l78
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(p78 p78Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            qac.k(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
