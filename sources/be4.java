// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
