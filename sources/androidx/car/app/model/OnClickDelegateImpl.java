package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements ww7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final xw7 mOnClickListener;

        public OnClickListenerStub(xw7 xw7Var) {
            this.mOnClickListener = xw7Var;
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

    private OnClickDelegateImpl(xw7 xw7Var, boolean z) {
        this.mListener = new OnClickListenerStub(xw7Var);
        this.mIsParkedOnly = z;
    }

    public static ww7 create(xw7 xw7Var) {
        return new OnClickDelegateImpl(xw7Var, xw7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // ww7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(ax7 ax7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            knb.h(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
