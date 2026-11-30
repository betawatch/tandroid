// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ h92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                m92Var.j0();
                break;
            case 1:
                m92Var.i0();
                break;
            case 2:
                m92Var.b.dismiss();
                m92Var.finishFragment();
                break;
            case 3:
                m92Var.N.setChecked(m92Var.x0.autotranslation);
                break;
            default:
                m92Var.e.setImageDrawable(m92Var.r);
                m92Var.c0.o(R.drawable.msg_addphoto, sc6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = m92Var.D0;
                if (user != null) {
                    user.photo = null;
                    m92Var.getMessagesController().i4(m92Var.D0, true, false);
                }
                m92Var.P0 = true;
                if (m92Var.S0 == null) {
                    m92Var.S0 = new j49(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
                }
                m92Var.c0.e.setTranslationX(-gl.M(8.0f));
                m92Var.c0.e.setAnimation(m92Var.S0);
                break;
        }
    }
}
