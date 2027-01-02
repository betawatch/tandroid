package androidx.car.app.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.model.IOnClickListener;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class OnClickDelegateImpl implements gv7 {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    static class OnClickListenerStub extends IOnClickListener.Stub {
        private final hv7 mOnClickListener;

        public OnClickListenerStub(hv7 hv7Var) {
            this.mOnClickListener = hv7Var;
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

    private OnClickDelegateImpl(hv7 hv7Var, boolean z) {
        this.mListener = new OnClickListenerStub(hv7Var);
        this.mIsParkedOnly = z;
    }

    public static gv7 create(hv7 hv7Var) {
        return new OnClickDelegateImpl(hv7Var, hv7Var instanceof ParkedOnlyOnClickListener);
    }

    @Override // gv7
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(kv7 kv7Var) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(androidx.car.app.utils.e.a());
        } catch (RemoteException e) {
            o7f.i(e);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
