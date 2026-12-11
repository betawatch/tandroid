package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements ez7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final fz7 mOnClickListener;

        public OnClickListenerStub(fz7 fz7Var) {
            this.mOnClickListener = fz7Var;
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

    private OnClickDelegateImpl(fz7 fz7Var, boolean z) {
        this.mListener = new OnClickListenerStub(fz7Var);
        this.mIsParkedOnly = z;
    }

    public static ez7 create(fz7 fz7Var) {
        return new OnClickDelegateImpl(fz7Var, fz7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // ez7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(iz7 iz7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            xpb.f(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
