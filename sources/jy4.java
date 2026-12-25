// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy4 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r28 c;

    public /* synthetic */ jy4(r28 r28Var, float f, byte b) {
        this.a = b;
        this.c = r28Var;
        this.b = f;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        float f = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                FragmentContextView fragmentContextView = (FragmentContextView) r28Var;
                float[] fArr = FragmentContextView.Z0;
                if (!((Boolean) obj).booleanValue()) {
                    fragmentContextView.l(f, MediaController.x().y(fragmentContextView.c0), false);
                    break;
                }
                break;
            default:
                cn.g3(new f17((h17) r28Var, (int) y50.B(((Float) obj).floatValue(), r3.c.size(), 100.0f, f), (byte) 1));
                break;
        }
    }
}
