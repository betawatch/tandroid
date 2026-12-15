// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iya b;

    public /* synthetic */ eya(iya iyaVar, byte b) {
        this.a = b;
        this.b = iyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        kjc kjcVar;
        byte b = this.a;
        iya iyaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(iyaVar.n, DictationAsr.Q()) && iyaVar.getParentActivity() != null && iyaVar.a != null) {
                    iyaVar.f0(iyaVar.getParentActivity());
                    iyaVar.a.h3.O(true);
                    iyaVar.g0();
                    iyaVar.h0();
                    break;
                } else if (iyaVar.x != DictationAsr.m() && (zaVar = iyaVar.a) != null && (kjcVar = zaVar.h3) != null) {
                    kjcVar.O(true);
                    iyaVar.h0();
                    break;
                } else {
                    iyaVar.j0();
                    break;
                }
                break;
            case 1:
                iyaVar.showDialog(new ot8((e) iyaVar, 8, true));
                break;
            default:
                iyaVar.j0();
                break;
        }
    }
}
