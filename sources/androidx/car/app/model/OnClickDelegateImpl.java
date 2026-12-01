package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements gw7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final hw7 mOnClickListener;

        public OnClickListenerStub(hw7 hw7Var) {
            this.mOnClickListener = hw7Var;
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

    private OnClickDelegateImpl(hw7 hw7Var, boolean z) {
        this.mListener = new OnClickListenerStub(hw7Var);
        this.mIsParkedOnly = z;
    }

    public static gw7 create(hw7 hw7Var) {
        return new OnClickDelegateImpl(hw7Var, hw7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // gw7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(kw7 kw7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            rmb.h(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
