// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kbd b;

    public /* synthetic */ jbd(kbd kbdVar, byte b) {
        this.a = b;
        this.b = kbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kbd kbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = kbdVar.e;
                if (zVar != null) {
                    zVar.f(kbdVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = kbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(kbdVar.w);
                    break;
                }
                break;
        }
    }
}
