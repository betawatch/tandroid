// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gra extends dg9 {
    public final Context c;
    public final /* synthetic */ rsa d;

    public gra(rsa rsaVar, Context context) {
        this.d = rsaVar;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        gsa[] gsaVarArr = this.d.w1;
        return gsaVarArr[5].a.size() != 0 || gsaVarArr[5].g;
    }

    @Override // jg9
    public final int b() {
        gsa[] gsaVarArr = this.d.w1;
        if (gsaVarArr[5].a.size() != 0 || gsaVarArr[5].g) {
            return gsaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // jg9
    public final long c(int i) {
        return i;
    }

    @Override // jg9
    public final int d(int i) {
        gsa[] gsaVarArr = this.d.w1;
        return (gsaVarArr[5].a.size() != 0 || gsaVarArr[5].g) ? 12 : 11;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        if (fh9Var.f == 12) {
            rsa rsaVar = this.d;
            bb7 bb7Var = (bb7) rsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = bb7Var.F0();
            if (F0 != null) {
                View view = fh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(bb7Var.k.date, bb7Var, F0);
                    if (rsaVar.F1) {
                        mz2Var.c(rsaVar.c1[(bb7.B0(bb7Var.k) > rsaVar.m1 ? 1 : (bb7.B0(bb7Var.k) == rsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var.f1()) >= 0, !rsaVar.e1);
                    } else {
                        mz2Var.c(false, !rsaVar.e1);
                    }
                }
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.d;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = rsa.H(5, rsaVar.m1, aybVar, context);
            H.setLayoutParams(new rg9(-1, -1));
            return new of9(H);
        }
        mz2 mz2Var = new mz2(aybVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new of9(mz2Var);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        View view = fh9Var.a;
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
