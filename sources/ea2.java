// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja2 b;

    public /* synthetic */ ea2(ja2 ja2Var, byte b) {
        this.a = b;
        this.b = ja2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ja2 ja2Var = this.b;
        switch (b) {
            case 0:
                ja2Var.l0();
                break;
            case 1:
                ja2Var.k0();
                break;
            case 2:
                ja2Var.b.dismiss();
                ja2Var.finishFragment();
                break;
            case 3:
                ja2Var.N.setChecked(ja2Var.x0.autotranslation);
                break;
            default:
                ja2Var.e.setImageDrawable(ja2Var.r);
                ja2Var.c0.o(R.drawable.msg_addphoto, nd6.M0(2131752145, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ja2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ja2Var.getMessagesController().j4(ja2Var.D0, true, false);
                }
                ja2Var.P0 = true;
                if (ja2Var.S0 == null) {
                    ja2Var.S0 = new q49(R.raw.camera_outline, hm.L(50.0f), hm.L(50.0f), false, null);
                }
                ja2Var.c0.e.setTranslationX(-hm.L(8.0f));
                ja2Var.c0.e.setAnimation(ja2Var.S0);
                break;
        }
    }
}
