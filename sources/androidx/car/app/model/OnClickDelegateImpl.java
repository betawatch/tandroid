package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements j08 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final k08 mOnClickListener;

        public OnClickListenerStub(k08 k08Var) {
            this.mOnClickListener = k08Var;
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

    private OnClickDelegateImpl(k08 k08Var, boolean z) {
        this.mListener = new OnClickListenerStub(k08Var);
        this.mIsParkedOnly = z;
    }

    public static j08 create(k08 k08Var) {
        return new OnClickDelegateImpl(k08Var, k08Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // j08
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(n08 n08Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            vrb.c(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
