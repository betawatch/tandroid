// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bra extends zf9 {
    public final Context c;
    public final /* synthetic */ nsa d;

    public bra(nsa nsaVar, Context context) {
        this.d = nsaVar;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        csa[] csaVarArr = this.d.w1;
        return csaVarArr[5].a.size() != 0 || csaVarArr[5].g;
    }

    @Override // fg9
    public final int b() {
        csa[] csaVarArr = this.d.w1;
        if (csaVarArr[5].a.size() != 0 || csaVarArr[5].g) {
            return csaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // fg9
    public final long c(int i) {
        return i;
    }

    @Override // fg9
    public final int d(int i) {
        csa[] csaVarArr = this.d.w1;
        return (csaVarArr[5].a.size() != 0 || csaVarArr[5].g) ? 12 : 11;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (bh9Var.f == 12) {
            nsa nsaVar = this.d;
            xa7 xa7Var = (xa7) nsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = xa7Var.F0();
            if (F0 != null) {
                View view = bh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(xa7Var.k.date, xa7Var, F0);
                    if (nsaVar.F1) {
                        mz2Var.c(nsaVar.c1[(xa7.B0(xa7Var.k) > nsaVar.m1 ? 1 : (xa7.B0(xa7Var.k) == nsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.f1()) >= 0, !nsaVar.e1);
                    } else {
                        mz2Var.c(false, !nsaVar.e1);
                    }
                }
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.d;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = nsa.H(5, nsaVar.m1, rxbVar, context);
            H.setLayoutParams(new ng9(-1, -1));
            return new kf9(H);
        }
        mz2 mz2Var = new mz2(rxbVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new kf9(mz2Var);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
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
