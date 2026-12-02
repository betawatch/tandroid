// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                if (!Arrays.equals(ouaVar.n, DictationAsr.L()) && ouaVar.getParentActivity() != null && ouaVar.a != null) {
                    ouaVar.e0(ouaVar.getParentActivity());
                    ouaVar.a.g3.O(true);
                    ouaVar.f0();
                    break;
                } else if (ouaVar.w != DictationAsr.l() && (waVar = ouaVar.a) != null && (lfcVar = waVar.g3) != null) {
                    lfcVar.O(true);
                    break;
                } else {
                    ouaVar.h0();
                    break;
                }
                break;
            case 1:
                ouaVar.showDialog(new dq8((e) ouaVar, 8, true));
                break;
            default:
                ouaVar.h0();
                break;
        }
    }
}
