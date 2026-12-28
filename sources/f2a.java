// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f2a implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2a b;

    public /* synthetic */ f2a(h2a h2aVar, byte b) {
        this.a = b;
        this.b = h2aVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        h2a h2aVar = this.b;
        switch (b) {
            case 0:
                g2a g2aVar = (g2a) obj;
                h2aVar.L = null;
                h2aVar.I = g2aVar;
                h2aVar.H = g2aVar != null;
                h2aVar.a();
                h2aVar.invalidate();
                gib gibVar = h2aVar.b;
                if (gibVar != null) {
                    gibVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                g2a g2aVar2 = h2aVar.I;
                if (g2aVar2 != null || eVar == null) {
                    switch (g2aVar2.b) {
                        case 0:
                            qzc qzcVar = (qzc) g2aVar2.c;
                            if (qzcVar.id != b6f.h(b6f.w0).e()) {
                                eVar.presentFragment(ProfileActivity.m3(qzcVar.id));
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", qzcVar.id);
                                bundle.putBoolean("my_profile", true);
                                eVar.presentFragment(new ProfileActivity(bundle, null));
                                break;
                            }
                        default:
                            eVar.presentFragment(yv1.ra(-((tub) g2aVar2.c).id));
                            break;
                    }
                }
        }
    }
}
