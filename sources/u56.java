// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u56 implements la8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ica b;

    public /* synthetic */ u56(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override // la8
    public final void d(int i) {
        byte b = this.a;
        ica icaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    icaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    icaVar.run();
                    break;
                }
                break;
        }
    }
}
