// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ira extends fg9 {
    public final Context c;
    public final /* synthetic */ tsa d;

    public ira(tsa tsaVar, Context context) {
        this.d = tsaVar;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        isa[] isaVarArr = this.d.w1;
        return isaVarArr[5].a.size() != 0 || isaVarArr[5].g;
    }

    @Override // lg9
    public final int b() {
        isa[] isaVarArr = this.d.w1;
        if (isaVarArr[5].a.size() != 0 || isaVarArr[5].g) {
            return isaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // lg9
    public final long c(int i) {
        return i;
    }

    @Override // lg9
    public final int d(int i) {
        isa[] isaVarArr = this.d.w1;
        return (isaVarArr[5].a.size() != 0 || isaVarArr[5].g) ? 12 : 11;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        if (hh9Var.f == 12) {
            tsa tsaVar = this.d;
            db7 db7Var = (db7) tsaVar.w1[5].a.get(i);
            TLRPC.Document F0 = db7Var.F0();
            if (F0 != null) {
                View view = hh9Var.a;
                if (view instanceof mz2) {
                    mz2 mz2Var = (mz2) view;
                    mz2Var.d(db7Var.k.date, db7Var, F0);
                    if (tsaVar.F1) {
                        mz2Var.c(tsaVar.c1[(db7.B0(db7Var.k) > tsaVar.m1 ? 1 : (db7.B0(db7Var.k) == tsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) >= 0, !tsaVar.e1);
                    } else {
                        mz2Var.c(false, !tsaVar.e1);
                    }
                }
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.d;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = tsa.H(5, tsaVar.m1, cybVar, context);
            H.setLayoutParams(new tg9(-1, -1));
            return new qf9(H);
        }
        mz2 mz2Var = new mz2(cybVar, context, true);
        mz2Var.setCanPreviewGif(true);
        return new qf9(mz2Var);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        View view = hh9Var.a;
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
