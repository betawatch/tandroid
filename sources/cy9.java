// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class cy9 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey9 b;

    public /* synthetic */ cy9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                dy9 dy9Var = (dy9) obj;
                ey9Var.L = null;
                ey9Var.I = dy9Var;
                ey9Var.H = dy9Var != null;
                ey9Var.a();
                ey9Var.invalidate();
                xcb xcbVar = ey9Var.b;
                if (xcbVar != null) {
                    xcbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                dy9 dy9Var2 = ey9Var.I;
                if (dy9Var2 != null || eVar == null) {
                    switch (dy9Var2.b) {
                        case 0:
                            s8d s8dVar = (s8d) dy9Var2.c;
                            if (s8dVar.id != zhf.h(zhf.w0).e()) {
                                eVar.presentFragment(ProfileActivity.m3(s8dVar.id));
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", s8dVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                break;
                            }
                        default:
                            eVar.presentFragment(wu1.ra(-((iqb) dy9Var2.c).id));
                            break;
                    }
                }
        }
    }
}
