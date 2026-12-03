// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oua b;

    public /* synthetic */ kua(oua ouaVar, byte b) {
        this.a = b;
        this.b = ouaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wa waVar;
        lfc lfcVar;
        byte b = this.a;
        oua ouaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(ouaVar.n, DictationAsr.M()) && ouaVar.getParentActivity() != null && ouaVar.a != null) {
                    ouaVar.e0(ouaVar.getParentActivity());
                    ouaVar.a.g3.O(true);
                    ouaVar.f0();
                    ouaVar.g0();
                    break;
                } else if (ouaVar.x != DictationAsr.l() && (waVar = ouaVar.a) != null && (lfcVar = waVar.g3) != null) {
                    lfcVar.O(true);
                    ouaVar.g0();
                    break;
                } else {
                    ouaVar.i0();
                    break;
                }
                break;
            case 1:
                ouaVar.showDialog(new dq8((e) ouaVar, 8, true));
                break;
            default:
                ouaVar.i0();
                break;
        }
    }
}
