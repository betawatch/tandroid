// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;

    public /* synthetic */ msa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wa waVar;
        jdc jdcVar;
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(qsaVar.n, DictationAsr.I()) && qsaVar.getParentActivity() != null && qsaVar.a != null) {
                    qsaVar.d0(qsaVar.getParentActivity());
                    qsaVar.a.g3.O(true);
                    break;
                } else if (qsaVar.s != DictationAsr.l() && (waVar = qsaVar.a) != null && (jdcVar = waVar.g3) != null) {
                    jdcVar.O(true);
                    break;
                } else {
                    qsaVar.f0();
                    break;
                }
            default:
                qsaVar.showDialog(new io8((e) qsaVar, 8, true));
                break;
        }
    }
}
