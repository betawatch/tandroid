package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements g78 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final h78 mOnClickListener;

        public OnClickListenerStub(h78 h78Var) {
            this.mOnClickListener = h78Var;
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

    private OnClickDelegateImpl(h78 h78Var, boolean z) {
        this.mListener = new OnClickListenerStub(h78Var);
        this.mIsParkedOnly = z;
    }

    public static g78 create(h78 h78Var) {
        return new OnClickDelegateImpl(h78Var, h78Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // g78
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(k78 k78Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            mvd.j(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
