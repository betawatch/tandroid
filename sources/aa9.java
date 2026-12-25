// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ aa9(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                dya dyaVar = (dya) frameLayout;
                if (dyaVar.e.h() && dyaVar.h.getCurrentPosition() != 0) {
                    dyaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        e85.c1(false, km0.a(i).b());
                        break;
                    } else {
                        b95 b95Var = new b95(dyaVar.getContext(), i, dyaVar.c, null, null);
                        b95Var.W0(km0.a(i).c(dyaVar.c));
                        b95Var.show();
                        break;
                    }
                }
                break;
            default:
                a1b a1bVar = (a1b) frameLayout;
                e eVar = a1bVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    uub.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    a1bVar.a1(this.c, a1bVar.c1, eVar);
                    break;
                }
        }
    }
}
