// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b92 b;

    public /* synthetic */ u82(b92 b92Var, byte b) {
        this.a = b;
        this.b = b92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b92 b92Var = this.b;
        switch (b) {
            case 0:
                b92Var.t0();
                break;
            case 1:
                b92Var.s0();
                break;
            case 2:
                b92Var.b.dismiss();
                b92Var.finishFragment();
                break;
            case 3:
                b92Var.e.setImageDrawable(b92Var.r);
                b92Var.g0.o(R.drawable.msg_addphoto, md6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                w8d w8dVar = b92Var.H0;
                if (w8dVar != null) {
                    w8dVar.photo = null;
                    b92Var.getMessagesController().n4(b92Var.H0, true, false);
                }
                b92Var.T0 = true;
                if (b92Var.W0 == null) {
                    b92Var.W0 = new n39(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
                }
                b92Var.g0.e.setTranslationX(-pm.M(8.0f));
                b92Var.g0.e.setAnimation(b92Var.W0);
                break;
            default:
                b92Var.R.setChecked(b92Var.B0.autotranslation);
                break;
        }
    }
}
