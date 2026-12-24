// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i49 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ i49(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mra mraVar = (mra) frameLayout;
                if (mraVar.e.h() && mraVar.h.getCurrentPosition() != 0) {
                    mraVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        e35.c1(false, yk0.a(i).b());
                        break;
                    } else {
                        a45 a45Var = new a45(mraVar.getContext(), i, mraVar.c, null, null);
                        a45Var.W0(yk0.a(i).c(mraVar.c));
                        a45Var.show();
                        break;
                    }
                }
                break;
            default:
                kua kuaVar = (kua) frameLayout;
                e eVar = kuaVar.h1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    xnb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    kuaVar.a1(this.c, kuaVar.Z0, eVar);
                    break;
                }
        }
    }
}
