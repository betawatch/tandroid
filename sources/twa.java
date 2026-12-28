// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class twa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwa b;

    public /* synthetic */ twa(xwa xwaVar, byte b) {
        this.a = b;
        this.b = xwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xa xaVar;
        o4f o4fVar;
        byte b = this.a;
        xwa xwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(xwaVar.f, DictationAsr.c0()) && xwaVar.getParentActivity() != null && xwaVar.a != null) {
                    xwaVar.n0(xwaVar.getParentActivity());
                    xwaVar.a.j3.O(true);
                    xwaVar.o0();
                    xwaVar.p0();
                    break;
                } else if (xwaVar.y != DictationAsr.s() && (xaVar = xwaVar.a) != null && (o4fVar = xaVar.j3) != null) {
                    o4fVar.O(true);
                    xwaVar.p0();
                    break;
                } else {
                    xwaVar.r0();
                    break;
                }
                break;
            case 1:
                xwaVar.showDialog(new lt8((e) xwaVar, 8, true));
                break;
            default:
                xwaVar.r0();
                break;
        }
    }
}
