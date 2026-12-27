package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements d88 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final e88 mOnClickListener;

        public OnClickListenerStub(e88 e88Var) {
            this.mOnClickListener = e88Var;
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

    private OnClickDelegateImpl(e88 e88Var, boolean z) {
        this.mListener = new OnClickListenerStub(e88Var);
        this.mIsParkedOnly = z;
    }

    public static d88 create(e88 e88Var) {
        return new OnClickDelegateImpl(e88Var, e88Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // d88
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(h88 h88Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            zwd.j(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
