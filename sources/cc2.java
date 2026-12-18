// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic2 b;

    public /* synthetic */ cc2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                ic2Var.s0();
                break;
            case 1:
                ic2Var.r0();
                break;
            case 2:
                ic2Var.b.dismiss();
                ic2Var.finishFragment();
                break;
            case 3:
                ic2Var.Q.setChecked(ic2Var.A0.autotranslation);
                break;
            default:
                ic2Var.e.setImageDrawable(ic2Var.r);
                ic2Var.f0.o(R.drawable.msg_addphoto, on6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ic2Var.G0;
                if (user != null) {
                    user.photo = null;
                    ic2Var.getMessagesController().j4(ic2Var.G0, true, false);
                }
                ic2Var.S0 = true;
                if (ic2Var.V0 == null) {
                    ic2Var.V0 = new bi9(R.raw.camera_outline, cm.M(50.0f), cm.M(50.0f), false, null);
                }
                ic2Var.f0.e.setTranslationX(-cm.M(8.0f));
                ic2Var.f0.e.setAnimation(ic2Var.V0);
                break;
        }
    }
}
