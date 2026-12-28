// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu4 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ uv7 c;

    public /* synthetic */ gu4(uv7 uv7Var, float f, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.b = f;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) uv7Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                nm.h3(new pu6((ru6) uv7Var, (int) h50.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
