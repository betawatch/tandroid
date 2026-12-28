// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab2 b;

    public /* synthetic */ ta2(ab2 ab2Var, byte b) {
        this.a = b;
        this.b = ab2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ab2 ab2Var = this.b;
        switch (b) {
            case 0:
                ab2Var.t0();
                break;
            case 1:
                ab2Var.b.dismiss();
                ab2Var.finishFragment();
                break;
            case 2:
                ab2Var.s0();
                break;
            case 3:
                ab2Var.e.setImageDrawable(ab2Var.r);
                ab2Var.g0.o(R.drawable.msg_addphoto, ki6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                qzc qzcVar = ab2Var.H0;
                if (qzcVar != null) {
                    qzcVar.photo = null;
                    ab2Var.getMessagesController().p4(ab2Var.H0, true, false);
                }
                ab2Var.T0 = true;
                if (ab2Var.W0 == null) {
                    ab2Var.W0 = new pa9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                }
                ab2Var.g0.e.setTranslationX(-nm.M(8.0f));
                ab2Var.g0.e.setAnimation(ab2Var.W0);
                break;
            default:
                ab2Var.R.setChecked(ab2Var.B0.autotranslation);
                break;
        }
    }
}
