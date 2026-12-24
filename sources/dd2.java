// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd2 b;

    public /* synthetic */ dd2(jd2 jd2Var, byte b) {
        this.a = b;
        this.b = jd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 0:
                jd2Var.s0();
                break;
            case 1:
                jd2Var.b.dismiss();
                jd2Var.finishFragment();
                break;
            case 2:
                jd2Var.r0();
                break;
            case 3:
                jd2Var.e.setImageDrawable(jd2Var.r);
                jd2Var.g0.o(R.drawable.msg_addphoto, xo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = jd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    jd2Var.getMessagesController().n4(jd2Var.H0, true, false);
                }
                jd2Var.T0 = true;
                if (jd2Var.W0 == null) {
                    jd2Var.W0 = new vj9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
                }
                jd2Var.g0.e.setTranslationX(-cn.M(8.0f));
                jd2Var.g0.e.setAnimation(jd2Var.W0);
                break;
            default:
                jd2Var.R.setChecked(jd2Var.B0.autotranslation);
                break;
        }
    }
}
