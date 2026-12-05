// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c09 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ c09(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                ana anaVar = (ana) frameLayout;
                if (anaVar.e.h() && anaVar.h.getCurrentPosition() != 0) {
                    anaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        t05.a1(false, ok0.a(i).b());
                        break;
                    } else {
                        q15 q15Var = new q15(anaVar.getContext(), i, anaVar.c, null, null);
                        q15Var.V0(ok0.a(i).c(anaVar.c));
                        q15Var.show();
                        break;
                    }
                }
                break;
            default:
                bqa bqaVar = (bqa) frameLayout;
                e eVar = bqaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    bjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    bqaVar.Y0(this.c, bqaVar.m1, eVar);
                    break;
                }
        }
    }
}
