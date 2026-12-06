// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za2 b;

    public /* synthetic */ ua2(za2 za2Var, byte b) {
        this.a = b;
        this.b = za2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        za2 za2Var = this.b;
        switch (b) {
            case 0:
                za2Var.l0();
                break;
            case 1:
                za2Var.k0();
                break;
            case 2:
                za2Var.b.dismiss();
                za2Var.finishFragment();
                break;
            case 3:
                za2Var.N.setChecked(za2Var.x0.autotranslation);
                break;
            default:
                za2Var.e.setImageDrawable(za2Var.r);
                za2Var.c0.o(R.drawable.msg_addphoto, fg6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = za2Var.D0;
                if (user != null) {
                    user.photo = null;
                    za2Var.getMessagesController().j4(za2Var.D0, true, false);
                }
                za2Var.P0 = true;
                if (za2Var.S0 == null) {
                    za2Var.S0 = new d99(R.raw.camera_outline, ul.M(50.0f), ul.M(50.0f), false, null);
                }
                za2Var.c0.e.setTranslationX(-ul.M(8.0f));
                za2Var.c0.e.setAnimation(za2Var.S0);
                break;
        }
    }
}
