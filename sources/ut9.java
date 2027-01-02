// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ut9 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt9 b;

    public /* synthetic */ ut9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                vt9 vt9Var = (vt9) obj;
                wt9Var.L = null;
                wt9Var.I = vt9Var;
                wt9Var.H = vt9Var != null;
                wt9Var.a();
                wt9Var.invalidate();
                n7b n7bVar = wt9Var.b;
                if (n7bVar != null) {
                    n7bVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                vt9 vt9Var2 = wt9Var.I;
                if (vt9Var2 != null || eVar == null) {
                    switch (vt9Var2.b) {
                        case 0:
                            w8d w8dVar = (w8d) vt9Var2.c;
                            if (w8dVar.id != yhf.h(yhf.w0).e()) {
                                eVar.presentFragment(ProfileActivity.m3(w8dVar.id));
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", w8dVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                break;
                            }
                        default:
                            eVar.presentFragment(ku1.ra(-((jlb) vt9Var2.c).id));
                            break;
                    }
                }
        }
    }
}
