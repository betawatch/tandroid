package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements vw7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final ww7 mOnClickListener;

        public OnClickListenerStub(ww7 ww7Var) {
            this.mOnClickListener = ww7Var;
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

    private OnClickDelegateImpl(ww7 ww7Var, boolean z) {
        this.mListener = new OnClickListenerStub(ww7Var);
        this.mIsParkedOnly = z;
    }

    public static vw7 create(ww7 ww7Var) {
        return new OnClickDelegateImpl(ww7Var, ww7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // vw7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(zw7 zw7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            jnb.h(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
