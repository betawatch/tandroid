// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ina extends kc9 {
    public final Context c;
    public final /* synthetic */ toa d;

    public ina(toa toaVar, Context context) {
        this.d = toaVar;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        ioa[] ioaVarArr = this.d.w1;
        return ioaVarArr[5].a.size() != 0 || ioaVarArr[5].g;
    }

    @Override // rc9
    public final int b() {
        ioa[] ioaVarArr = this.d.w1;
        if (ioaVarArr[5].a.size() != 0 || ioaVarArr[5].g) {
            return ioaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // rc9
    public final long c(int i) {
        return i;
    }

    @Override // rc9
    public final int d(int i) {
        ioa[] ioaVarArr = this.d.w1;
        return (ioaVarArr[5].a.size() != 0 || ioaVarArr[5].g) ? 12 : 11;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (od9Var.f == 12) {
            toa toaVar = this.d;
            s87 s87Var = (s87) toaVar.w1[5].a.get(i);
            TLRPC.Document F0 = s87Var.F0();
            if (F0 != null) {
                View view = od9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(s87Var.k.date, s87Var, F0);
                    if (toaVar.F1) {
                        sy2Var.c(toaVar.c1[(s87.B0(s87Var.k) > toaVar.m1 ? 1 : (s87.B0(s87Var.k) == toaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var.e1()) >= 0, !toaVar.e1);
                    } else {
                        sy2Var.c(false, !toaVar.e1);
                    }
                }
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        toa toaVar = this.d;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ji G = toa.G(5, toaVar.m1, rtbVar, context);
            G.setLayoutParams(new ad9(-1, -1));
            return new vb9(G);
        }
        sy2 sy2Var = new sy2(rtbVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new vb9(sy2Var);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof sy2) {
            ImageReceiver photoImage = ((sy2) view).getPhotoImage();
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
