// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class be4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf b;

    public /* synthetic */ be4(wf wfVar, byte b) {
        this.a = b;
        this.b = wfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf wfVar = this.b;
        switch (b) {
            case 0:
                ((je4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                break;
            case 1:
                ((je4) wfVar.c).a(wfVar.b, -3, (ArrayList) wfVar.d);
                break;
            default:
                ((je4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                break;
        }
    }
}
