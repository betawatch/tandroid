// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ r29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mpa mpaVar = (mpa) frameLayout;
                if (mpaVar.e.h() && mpaVar.h.getCurrentPosition() != 0) {
                    mpaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        u25.a1(false, zk0.a(i).b());
                        break;
                    } else {
                        q35 q35Var = new q35(mpaVar.getContext(), i, mpaVar.c, null, null);
                        q35Var.V0(zk0.a(i).c(mpaVar.c));
                        q35Var.show();
                        break;
                    }
                }
                break;
            default:
                rsa rsaVar = (rsa) frameLayout;
                e eVar = rsaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    xlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    rsaVar.Y0(this.c, rsaVar.m1, eVar);
                    break;
                }
        }
    }
}
