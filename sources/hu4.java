// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu4 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ax7 c;

    public /* synthetic */ hu4(ax7 ax7Var, float f, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.b = f;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) ax7Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                nm.h3(new vv6((xv6) ax7Var, (int) h50.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
