package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements fw7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final gw7 mOnClickListener;

        public OnClickListenerStub(gw7 gw7Var) {
            this.mOnClickListener = gw7Var;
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

    private OnClickDelegateImpl(gw7 gw7Var, boolean z) {
        this.mListener = new OnClickListenerStub(gw7Var);
        this.mIsParkedOnly = z;
    }

    public static fw7 create(gw7 gw7Var) {
        return new OnClickDelegateImpl(gw7Var, gw7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // fw7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(jw7 jw7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            qmb.h(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
