// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class kd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf b;

    public /* synthetic */ kd4(vf vfVar, byte b) {
        this.a = b;
        this.b = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf vfVar = this.b;
        switch (b) {
            case 0:
                ((sd4) vfVar.c).a(vfVar.b, -4, (ArrayList) vfVar.d);
                break;
            case 1:
                ((sd4) vfVar.c).a(vfVar.b, -3, (ArrayList) vfVar.d);
                break;
            default:
                ((sd4) vfVar.c).a(vfVar.b, -4, (ArrayList) vfVar.d);
                break;
        }
    }
}
