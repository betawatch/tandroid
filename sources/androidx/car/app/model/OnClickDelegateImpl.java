package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements h08 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final i08 mOnClickListener;

        public OnClickListenerStub(i08 i08Var) {
            this.mOnClickListener = i08Var;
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

    private OnClickDelegateImpl(i08 i08Var, boolean z) {
        this.mListener = new OnClickListenerStub(i08Var);
        this.mIsParkedOnly = z;
    }

    public static h08 create(i08 i08Var) {
        return new OnClickDelegateImpl(i08Var, i08Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // h08
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(l08 l08Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            trb.c(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
