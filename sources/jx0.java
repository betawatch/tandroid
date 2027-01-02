// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx0 implements ft3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ep) obj).e();
                break;
            case 1:
                w31 w31Var = (w31) obj;
                if (w31Var.d == eoaVar) {
                    w31Var.d = null;
                    break;
                }
                break;
            case 2:
                n21 n21Var = (n21) obj;
                if (!z) {
                    n21Var.run();
                    break;
                }
                break;
            case 3:
                hb1 hb1Var = (hb1) obj;
                eoa eoaVar2 = hb1Var.I;
                if (eoaVar2 != null) {
                    eoaVar2.d();
                    hb1Var.I = null;
                    break;
                }
                break;
            case 4:
                f12 f12Var = (f12) obj;
                if (f12Var.U3 == eoaVar && (animatorSet = f12Var.y) != null && !animatorSet.isRunning()) {
                    jo1 jo1Var = f12Var.W3;
                    f12Var.W3 = null;
                    if (jo1Var != null) {
                        jo1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                w32 w32Var = (w32) obj;
                w32Var.A0 = null;
                w32Var.B0 = 1.0f;
                w32Var.B0();
                break;
            case 6:
                bo7 bo7Var = (bo7) obj;
                if (bo7Var.e) {
                    f = bo7Var.b;
                }
                bo7Var.a = f;
                bo7Var.e = false;
                bo7Var.g.C1();
                break;
            case 7:
                z58 z58Var = (z58) obj;
                if (eoaVar == z58Var.c) {
                    z58Var.c = null;
                    break;
                }
                break;
            case 8:
                ((gf8) obj).E();
                break;
            case 9:
                c7a c7aVar = (c7a) obj;
                c7aVar.r = false;
                c7aVar.dismiss();
                break;
            case 10:
                f7a f7aVar = (f7a) obj;
                f7aVar.s = false;
                f7aVar.r = false;
                if (!z) {
                    eoaVar.d();
                }
                if (eoaVar == f7aVar.f) {
                    f7aVar.f = null;
                    break;
                }
                break;
            case 11:
                lda ldaVar = (lda) obj;
                ldaVar.y1.setVisibility(8);
                ldaVar.t2.setVisibility(8);
                jda jdaVar = ldaVar.F1;
                jdaVar.f = null;
                jdaVar.f();
                ldaVar.v2 = null;
                ldaVar.G2 = false;
                break;
            case 12:
                lda ldaVar2 = ((uca) obj).d;
                ldaVar2.z1.setVisibility(8);
                ldaVar2.A1.setVisibility(8);
                ldaVar2.s2.setVisibility(8);
                ldaVar2.v2 = null;
                break;
            case 13:
                ((oda) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((x0g) obj).f(z, f);
                break;
            default:
                b3g b3gVar = (b3g) obj;
                b3gVar.e0 = null;
                b3gVar.f0 = 1.0f;
                b3gVar.O0();
                break;
        }
    }
}
