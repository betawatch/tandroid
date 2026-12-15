// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fra extends cg9 {
    public final Context c;
    public final /* synthetic */ qsa d;

    public fra(qsa qsaVar, Context context) {
        this.d = qsaVar;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        fsa[] fsaVarArr = this.d.w1;
        return fsaVarArr[5].a.size() != 0 || fsaVarArr[5].g;
    }

    @Override // ig9
    public final int b() {
        fsa[] fsaVarArr = this.d.w1;
        if (fsaVarArr[5].a.size() != 0 || fsaVarArr[5].g) {
            return fsaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // ig9
    public final long c(int i) {
        return i;
    }

    @Override // ig9
    public final int d(int i) {
        fsa[] fsaVarArr = this.d.w1;
        return (fsaVarArr[5].a.size() != 0 || fsaVarArr[5].g) ? 12 : 11;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 12) {
            qsa qsaVar = this.d;
            ab7 ab7Var = (ab7) qsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = ab7Var.F0();
            if (F0 != null) {
                View view = eh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(ab7Var.k.date, ab7Var, F0);
                    if (qsaVar.F1) {
                        mz2Var.c(qsaVar.c1[(ab7.B0(ab7Var.k) > qsaVar.m1 ? 1 : (ab7.B0(ab7Var.k) == qsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ab7Var.f1()) >= 0, !qsaVar.e1);
                    } else {
                        mz2Var.c(false, !qsaVar.e1);
                    }
                }
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.d;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = qsa.H(5, qsaVar.m1, yxbVar, context);
            H.setLayoutParams(new qg9(-1, -1));
            return new nf9(H);
        }
        mz2 mz2Var = new mz2(yxbVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new nf9(mz2Var);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof mz2) {
            ImageReceiver photoImage = ((mz2) view).getPhotoImage();
            if (this.d.n0[0].F == 5) {
                photoImage.u0 = true;
                photoImage.w0(false);
            } else {
                photoImage.u0 = false;
                photoImage.x0();
            }
        }
    }
}
