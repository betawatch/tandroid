// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy4 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ a38 c;

    public /* synthetic */ fy4(a38 a38Var, float f, byte b) {
        this.a = b;
        this.c = a38Var;
        this.b = f;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) a38Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                an.h3(new n17((p17) a38Var, (int) w50.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
