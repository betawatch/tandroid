// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ uy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                rla rlaVar = (rla) frameLayout;
                if (rlaVar.e.h() && rlaVar.h.getCurrentPosition() != 0) {
                    rlaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        k05.a1(false, nk0.a(i).b());
                        break;
                    } else {
                        h15 h15Var = new h15(rlaVar.getContext(), i, rlaVar.c, null, null);
                        h15Var.V0(nk0.a(i).c(rlaVar.c));
                        h15Var.show();
                        break;
                    }
                }
                break;
            default:
                uoa uoaVar = (uoa) frameLayout;
                e eVar = uoaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    uoaVar.U0(this.c, uoaVar.m1, eVar);
                    break;
                }
        }
    }
}
