// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf b;

    public /* synthetic */ sc4(jf jfVar, byte b) {
        this.a = b;
        this.b = jfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jf jfVar = this.b;
        switch (b) {
            case 0:
                ((ad4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                break;
            case 1:
                ((ad4) jfVar.c).a(jfVar.b, -3, (ArrayList) jfVar.d);
                break;
            default:
                ((ad4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                break;
        }
    }
}
