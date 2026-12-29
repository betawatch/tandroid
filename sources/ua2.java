// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb2 b;

    public /* synthetic */ ua2(bb2 bb2Var, byte b) {
        this.a = b;
        this.b = bb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bb2 bb2Var = this.b;
        switch (b) {
            case 0:
                bb2Var.t0();
                break;
            case 1:
                bb2Var.b.dismiss();
                bb2Var.finishFragment();
                break;
            case 2:
                bb2Var.s0();
                break;
            case 3:
                bb2Var.e.setImageDrawable(bb2Var.r);
                bb2Var.g0.o(R.drawable.msg_addphoto, fj6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                k2d k2dVar = bb2Var.H0;
                if (k2dVar != null) {
                    k2dVar.photo = null;
                    bb2Var.getMessagesController().n4(bb2Var.H0, true, false);
                }
                bb2Var.T0 = true;
                if (bb2Var.W0 == null) {
                    bb2Var.W0 = new ic9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                }
                bb2Var.g0.e.setTranslationX(-nm.M(8.0f));
                bb2Var.g0.e.setAnimation(bb2Var.W0);
                break;
            default:
                bb2Var.R.setChecked(bb2Var.B0.autotranslation);
                break;
        }
    }
}
