// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n92 b;

    public /* synthetic */ i92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                n92Var.k0();
                break;
            case 1:
                n92Var.j0();
                break;
            case 2:
                n92Var.b.dismiss();
                n92Var.finishFragment();
                break;
            case 3:
                n92Var.N.setChecked(n92Var.x0.autotranslation);
                break;
            default:
                n92Var.e.setImageDrawable(n92Var.r);
                n92Var.c0.o(R.drawable.msg_addphoto, xd6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = n92Var.D0;
                if (user != null) {
                    user.photo = null;
                    n92Var.getMessagesController().i4(n92Var.D0, true, false);
                }
                n92Var.P0 = true;
                if (n92Var.S0 == null) {
                    n92Var.S0 = new p59(R.raw.camera_outline, hl.M(50.0f), hl.M(50.0f), false, null);
                }
                n92Var.c0.e.setTranslationX(-hl.M(8.0f));
                n92Var.c0.e.setAnimation(n92Var.S0);
                break;
        }
    }
}
