// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tpa extends xe9 {
    public final Context c;
    public final /* synthetic */ era d;

    public tpa(era eraVar, Context context) {
        this.d = eraVar;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        tqa[] tqaVarArr = this.d.w1;
        return tqaVarArr[5].a.size() != 0 || tqaVarArr[5].g;
    }

    @Override // df9
    public final int b() {
        tqa[] tqaVarArr = this.d.w1;
        if (tqaVarArr[5].a.size() != 0 || tqaVarArr[5].g) {
            return tqaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // df9
    public final long c(int i) {
        return i;
    }

    @Override // df9
    public final int d(int i) {
        tqa[] tqaVarArr = this.d.w1;
        return (tqaVarArr[5].a.size() != 0 || tqaVarArr[5].g) ? 12 : 11;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (zf9Var.f == 12) {
            era eraVar = this.d;
            ca7 ca7Var = (ca7) eraVar.w1[5].a.get(i);
            TLRPC.Document F0 = ca7Var.F0();
            if (F0 != null) {
                View view = zf9Var.a;
                if (view instanceof zy2) {
                    zy2 zy2Var = (zy2) view;
                    zy2Var.d(ca7Var.k.date, ca7Var, F0);
                    if (eraVar.F1) {
                        zy2Var.c(eraVar.c1[(ca7.B0(ca7Var.k) > eraVar.m1 ? 1 : (ca7.B0(ca7Var.k) == eraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) >= 0, !eraVar.e1);
                    } else {
                        zy2Var.c(false, !eraVar.e1);
                    }
                }
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.d;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i == 11) {
            vi H = era.H(5, eraVar.m1, ewbVar, context);
            H.setLayoutParams(new lf9(-1, -1));
            return new ie9(H);
        }
        zy2 zy2Var = new zy2(ewbVar, context, true);
        zy2Var.setCanPreviewGif(true);
        return new ie9(zy2Var);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof zy2) {
            ImageReceiver photoImage = ((zy2) view).getPhotoImage();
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
