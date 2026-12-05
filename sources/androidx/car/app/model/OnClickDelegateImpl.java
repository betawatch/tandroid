package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements fy7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final gy7 mOnClickListener;

        public OnClickListenerStub(gy7 gy7Var) {
            this.mOnClickListener = gy7Var;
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

    private OnClickDelegateImpl(gy7 gy7Var, boolean z) {
        this.mListener = new OnClickListenerStub(gy7Var);
        this.mIsParkedOnly = z;
    }

    public static fy7 create(gy7 gy7Var) {
        return new OnClickDelegateImpl(gy7Var, gy7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // fy7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(jy7 jy7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            xob.d(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
