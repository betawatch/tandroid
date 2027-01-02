// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ gv8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                cfa cfaVar = (cfa) frameLayout;
                if (cfaVar.e.h() && cfaVar.h.getCurrentPosition() != 0) {
                    cfaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        mz4.c1(false, el0.a(i).b());
                        break;
                    } else {
                        h05 h05Var = new h05(cfaVar.getContext(), i, cfaVar.c, null, null);
                        h05Var.W0(el0.a(i).c(cfaVar.c));
                        h05Var.show();
                        break;
                    }
                }
                break;
            default:
                yga ygaVar = (yga) frameLayout;
                e eVar = ygaVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    e9b.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    ygaVar.b1(this.c, ygaVar.c1, eVar);
                    break;
                }
        }
    }
}
