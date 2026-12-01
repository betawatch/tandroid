// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uta b;

    public /* synthetic */ qta(uta utaVar, byte b) {
        this.a = b;
        this.b = utaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        va vaVar;
        oec oecVar;
        byte b = this.a;
        uta utaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(utaVar.n, DictationAsr.I()) && utaVar.getParentActivity() != null && utaVar.a != null) {
                    utaVar.d0(utaVar.getParentActivity());
                    utaVar.a.g3.O(true);
                    break;
                } else if (utaVar.s != DictationAsr.l() && (vaVar = utaVar.a) != null && (oecVar = vaVar.g3) != null) {
                    oecVar.O(true);
                    break;
                } else {
                    utaVar.f0();
                    break;
                }
            default:
                utaVar.showDialog(new np8((e) utaVar, 8, true));
                break;
        }
    }
}
