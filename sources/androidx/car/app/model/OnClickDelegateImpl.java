package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements gw7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
