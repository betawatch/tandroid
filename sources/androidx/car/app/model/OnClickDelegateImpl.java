package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements tt7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final ut7 mOnClickListener;

        public OnClickListenerStub(ut7 ut7Var) {
            this.mOnClickListener = ut7Var;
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

    private OnClickDelegateImpl(ut7 ut7Var, boolean z) {
        this.mListener = new OnClickListenerStub(ut7Var);
        this.mIsParkedOnly = z;
    }

    public static tt7 create(ut7 ut7Var) {
        return new OnClickDelegateImpl(ut7Var, ut7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // tt7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(xt7 xt7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            wtb.m(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
