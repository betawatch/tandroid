package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements wx7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final xx7 mOnClickListener;

        public OnClickListenerStub(xx7 xx7Var) {
            this.mOnClickListener = xx7Var;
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

    private OnClickDelegateImpl(xx7 xx7Var, boolean z) {
        this.mListener = new OnClickListenerStub(xx7Var);
        this.mIsParkedOnly = z;
    }

    public static wx7 create(xx7 xx7Var) {
        return new OnClickDelegateImpl(xx7Var, xx7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // wx7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(ay7 ay7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            une.c(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
