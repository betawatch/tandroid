package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements i88 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final j88 mOnClickListener;

        public OnClickListenerStub(j88 j88Var) {
            this.mOnClickListener = j88Var;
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

    private OnClickDelegateImpl(j88 j88Var, boolean z) {
        this.mListener = new OnClickListenerStub(j88Var);
        this.mIsParkedOnly = z;
    }

    public static i88 create(j88 j88Var) {
        return new OnClickDelegateImpl(j88Var, j88Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // i88
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(m88 m88Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            w5c.m(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
