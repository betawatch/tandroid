// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class a4a implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;

    public /* synthetic */ a4a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                b4a b4aVar = (b4a) obj;
                c4aVar.L = null;
                c4aVar.I = b4aVar;
                c4aVar.H = b4aVar != null;
                c4aVar.a();
                c4aVar.invalidate();
                bkb bkbVar = c4aVar.b;
                if (bkbVar != null) {
                    bkbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                b4a b4aVar2 = c4aVar.I;
                if (b4aVar2 != null || eVar == null) {
                    switch (b4aVar2.b) {
                        case 0:
                            k2d k2dVar = (k2d) b4aVar2.c;
                            if (k2dVar.id != t9f.h(t9f.w0).e()) {
                                eVar.presentFragment(ProfileActivity.m3(k2dVar.id));
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", k2dVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                break;
                            }
                        default:
                            eVar.presentFragment(yv1.ra(-((bxb) b4aVar2.c).id));
                            break;
                    }
                }
        }
    }
}
