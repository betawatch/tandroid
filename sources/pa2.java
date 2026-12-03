// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ua2Var.c0.o(R.drawable.msg_addphoto, pf6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ua2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ua2Var.getMessagesController().h4(ua2Var.D0, true, false);
                }
                ua2Var.P0 = true;
                if (ua2Var.S0 == null) {
                    ua2Var.S0 = new l79(R.raw.camera_outline, ol.M(50.0f), ol.M(50.0f), false, null);
                }
                ua2Var.c0.e.setTranslationX(-ol.M(8.0f));
                ua2Var.c0.e.setAnimation(ua2Var.S0);
                break;
        }
    }
}
