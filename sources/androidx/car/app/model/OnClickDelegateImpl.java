package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements my7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final ny7 mOnClickListener;

        public OnClickListenerStub(ny7 ny7Var) {
            this.mOnClickListener = ny7Var;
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

    private OnClickDelegateImpl(ny7 ny7Var, boolean z) {
        this.mListener = new OnClickListenerStub(ny7Var);
        this.mIsParkedOnly = z;
    }

    public static my7 create(ny7 ny7Var) {
        return new OnClickDelegateImpl(ny7Var, ny7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // my7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(qy7 qy7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            fpb.d(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
