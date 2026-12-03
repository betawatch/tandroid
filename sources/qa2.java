// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;

    public /* synthetic */ qa2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.l0();
                break;
            case 1:
                va2Var.k0();
                break;
            case 2:
                va2Var.b.dismiss();
                va2Var.finishFragment();
                break;
            case 3:
                va2Var.N.setChecked(va2Var.x0.autotranslation);
                break;
            default:
                va2Var.e.setImageDrawable(va2Var.r);
                va2Var.c0.o(R.drawable.msg_addphoto, qf6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = va2Var.D0;
                if (user != null) {
                    user.photo = null;
                    va2Var.getMessagesController().j4(va2Var.D0, true, false);
                }
                va2Var.P0 = true;
                if (va2Var.S0 == null) {
                    va2Var.S0 = new l79(R.raw.camera_outline, pl.M(50.0f), pl.M(50.0f), false, null);
                }
                va2Var.c0.e.setTranslationX(-pl.M(8.0f));
                va2Var.c0.e.setAnimation(va2Var.S0);
                break;
        }
    }
}
