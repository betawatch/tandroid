// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ mo3(no3 no3Var, View view, byte b) {
        this.a = b;
        this.b = no3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        no3 no3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof vm3) {
                    no3Var.S0.I0.i((vm3) view, false);
                    if (z) {
                        an.i3(new wd((byte) 27), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof vm3) {
                    no3Var.S0.I0.i((vm3) view, false);
                    if (z) {
                        an.i3(new wd((byte) 27), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
