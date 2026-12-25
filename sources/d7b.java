// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7b b;

    public /* synthetic */ d7b(h7b h7bVar, byte b) {
        this.a = b;
        this.b = h7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        jtc jtcVar;
        byte b = this.a;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(h7bVar.f, DictationAsr.c0()) && h7bVar.getParentActivity() != null && h7bVar.a != null) {
                    h7bVar.m0(h7bVar.getParentActivity());
                    h7bVar.a.j3.O(true);
                    h7bVar.n0();
                    h7bVar.o0();
                    break;
                } else if (h7bVar.y != DictationAsr.s() && (zaVar = h7bVar.a) != null && (jtcVar = zaVar.j3) != null) {
                    jtcVar.O(true);
                    h7bVar.o0();
                    break;
                } else {
                    h7bVar.q0();
                    break;
                }
                break;
            case 1:
                h7bVar.showDialog(new a19((e) h7bVar, 8, true));
                break;
            default:
                h7bVar.q0();
                break;
        }
    }
}
