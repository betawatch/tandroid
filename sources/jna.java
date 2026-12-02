// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jna extends lc9 {
    public final Context c;
    public final /* synthetic */ uoa d;

    public jna(uoa uoaVar, Context context) {
        this.d = uoaVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        joa[] joaVarArr = this.d.w1;
        return joaVarArr[5].a.size() != 0 || joaVarArr[5].g;
    }

    @Override // sc9
    public final int b() {
        joa[] joaVarArr = this.d.w1;
        if (joaVarArr[5].a.size() != 0 || joaVarArr[5].g) {
            return joaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // sc9
    public final long c(int i) {
        return i;
    }

    @Override // sc9
    public final int d(int i) {
        joa[] joaVarArr = this.d.w1;
        return (joaVarArr[5].a.size() != 0 || joaVarArr[5].g) ? 12 : 11;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 12) {
            uoa uoaVar = this.d;
            t87 t87Var = (t87) uoaVar.w1[5].a.get(i);
            TLRPC.Document F0 = t87Var.F0();
            if (F0 != null) {
                View view = pd9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(t87Var.k.date, t87Var, F0);
                    if (uoaVar.F1) {
                        sy2Var.c(uoaVar.c1[(t87.B0(t87Var.k) > uoaVar.m1 ? 1 : (t87.B0(t87Var.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(t87Var.e1()) >= 0, !uoaVar.e1);
                    } else {
                        sy2Var.c(false, !uoaVar.e1);
                    }
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.d;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ji G = uoa.G(5, uoaVar.m1, stbVar, context);
            G.setLayoutParams(new bd9(-1, -1));
            return new wb9(G);
        }
        sy2 sy2Var = new sy2(stbVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new wb9(sy2Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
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
