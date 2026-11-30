// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class era implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ira b;

    public /* synthetic */ era(ira iraVar, byte b) {
        this.a = b;
        this.b = iraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        va vaVar;
        ccc cccVar;
        byte b = this.a;
        ira iraVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(iraVar.n, DictationAsr.I()) && iraVar.getParentActivity() != null && iraVar.a != null) {
                    iraVar.c0(iraVar.getParentActivity());
                    iraVar.a.g3.O(true);
                    break;
                } else if (iraVar.s != DictationAsr.l() && (vaVar = iraVar.a) != null && (cccVar = vaVar.g3) != null) {
                    cccVar.O(true);
                    break;
                } else {
                    iraVar.e0();
                    break;
                }
            default:
                iraVar.showDialog(new an8((e) iraVar, 8, true));
                break;
        }
    }
}
