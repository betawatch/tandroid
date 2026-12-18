// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx4 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r18 c;

    public /* synthetic */ hx4(r18 r18Var, float f, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = f;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) r18Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                cm.f3(new j07((l07) r18Var, (int) y40.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
