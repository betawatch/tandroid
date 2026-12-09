// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fxa b;

    public /* synthetic */ bxa(fxa fxaVar, byte b) {
        this.a = b;
        this.b = fxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        bic bicVar;
        byte b = this.a;
        fxa fxaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(fxaVar.n, DictationAsr.P()) && fxaVar.getParentActivity() != null && fxaVar.a != null) {
                    fxaVar.e0(fxaVar.getParentActivity());
                    fxaVar.a.h3.O(true);
                    fxaVar.f0();
                    fxaVar.g0();
                    break;
                } else if (fxaVar.x != DictationAsr.m() && (zaVar = fxaVar.a) != null && (bicVar = zaVar.h3) != null) {
                    bicVar.O(true);
                    fxaVar.g0();
                    break;
                } else {
                    fxaVar.i0();
                    break;
                }
                break;
            case 1:
                fxaVar.showDialog(new ys8((e) fxaVar, 8, true));
                break;
            default:
                fxaVar.i0();
                break;
        }
    }
}
