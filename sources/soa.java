// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class soa extends sd9 {
    public final Context c;
    public final /* synthetic */ bqa d;

    public soa(bqa bqaVar, Context context) {
        this.d = bqaVar;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        qpa[] qpaVarArr = this.d.w1;
        return qpaVarArr[5].a.size() != 0 || qpaVarArr[5].g;
    }

    @Override // yd9
    public final int b() {
        qpa[] qpaVarArr = this.d.w1;
        if (qpaVarArr[5].a.size() != 0 || qpaVarArr[5].g) {
            return qpaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // yd9
    public final long c(int i) {
        return i;
    }

    @Override // yd9
    public final int d(int i) {
        qpa[] qpaVarArr = this.d.w1;
        return (qpaVarArr[5].a.size() != 0 || qpaVarArr[5].g) ? 12 : 11;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 12) {
            bqa bqaVar = this.d;
            e97 e97Var = (e97) bqaVar.w1[5].a.get(i);
            TLRPC.Document F0 = e97Var.F0();
            if (F0 != null) {
                View view = ue9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(e97Var.k.date, e97Var, F0);
                    if (bqaVar.F1) {
                        sy2Var.c(bqaVar.c1[(e97.B0(e97Var.k) > bqaVar.m1 ? 1 : (e97.B0(e97Var.k) == bqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var.f1()) >= 0, !bqaVar.e1);
                    } else {
                        sy2Var.c(false, !bqaVar.e1);
                    }
                }
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        bqa bqaVar = this.d;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ki H = bqa.H(5, bqaVar.m1, hvbVar, context);
            H.setLayoutParams(new ge9(-1, -1));
            return new dd9(H);
        }
        sy2 sy2Var = new sy2(hvbVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new dd9(sy2Var);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        View view = ue9Var.a;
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
