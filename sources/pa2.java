// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;

    public /* synthetic */ pa2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                ua2Var.l0();
                break;
            case 1:
                ua2Var.k0();
                break;
            case 2:
                ua2Var.b.dismiss();
                ua2Var.finishFragment();
                break;
            case 3:
                ua2Var.N.setChecked(ua2Var.x0.autotranslation);
                break;
            default:
                ua2Var.e.setImageDrawable(ua2Var.r);
                ua2Var.c0.o(R.drawable.msg_addphoto, of6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ua2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ua2Var.getMessagesController().h4(ua2Var.D0, true, false);
                }
                ua2Var.P0 = true;
                if (ua2Var.S0 == null) {
                    ua2Var.S0 = new k79(R.raw.camera_outline, ol.M(50.0f), ol.M(50.0f), false, null);
                }
                ua2Var.c0.e.setTranslationX(-ol.M(8.0f));
                ua2Var.c0.e.setAnimation(ua2Var.S0);
                break;
        }
    }
}
