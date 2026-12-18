// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l99 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ l99(FrameLayout frameLayout, boolean z, int i, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.b = z;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                mxa mxaVar = (mxa) frameLayout;
                if (mxaVar.e.h() && mxaVar.h.getCurrentPosition() != 0) {
                    mxaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        y65.b1(false, kl0.a(i).b());
                        break;
                    } else {
                        u75 u75Var = new u75(mxaVar.getContext(), i, mxaVar.c, null, null);
                        u75Var.V0(kl0.a(i).c(mxaVar.c));
                        u75Var.show();
                        break;
                    }
                }
                break;
            default:
                m0b m0bVar = (m0b) frameLayout;
                e eVar = m0bVar.i1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    qtb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    m0bVar.Z0(this.c, m0bVar.a1, eVar);
                    break;
                }
        }
    }
}
