// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ m28 c;

    public /* synthetic */ ey4(m28 m28Var, float f, byte b) {
        this.a = b;
        this.c = m28Var;
        this.b = f;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) m28Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                an.h3(new z07((b17) m28Var, (int) w50.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
