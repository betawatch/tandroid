package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements e28 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final f28 mOnClickListener;

        public OnClickListenerStub(f28 f28Var) {
            this.mOnClickListener = f28Var;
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

    private OnClickDelegateImpl(f28 f28Var, boolean z) {
        this.mListener = new OnClickListenerStub(f28Var);
        this.mIsParkedOnly = z;
    }

    public static e28 create(f28 f28Var) {
        return new OnClickDelegateImpl(f28Var, f28Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // e28
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(i28 i28Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            cze.i(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
