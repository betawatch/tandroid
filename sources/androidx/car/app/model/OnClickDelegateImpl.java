package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements w18 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final x18 mOnClickListener;

        public OnClickListenerStub(x18 x18Var) {
            this.mOnClickListener = x18Var;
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

    private OnClickDelegateImpl(x18 x18Var, boolean z) {
        this.mListener = new OnClickListenerStub(x18Var);
        this.mIsParkedOnly = z;
    }

    public static w18 create(x18 x18Var) {
        return new OnClickDelegateImpl(x18Var, x18Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // w18
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(a28 a28Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            cub.c(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
