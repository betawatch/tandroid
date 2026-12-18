// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6b b;

    public /* synthetic */ g6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        ksc kscVar;
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(k6bVar.f, DictationAsr.S()) && k6bVar.getParentActivity() != null && k6bVar.a != null) {
                    k6bVar.m0(k6bVar.getParentActivity());
                    k6bVar.a.k3.O(true);
                    k6bVar.n0();
                    k6bVar.o0();
                    break;
                } else if (k6bVar.y != DictationAsr.m() && (zaVar = k6bVar.a) != null && (kscVar = zaVar.k3) != null) {
                    kscVar.O(true);
                    k6bVar.o0();
                    break;
                } else {
                    k6bVar.q0();
                    break;
                }
                break;
            case 1:
                k6bVar.showDialog(new m09((e) k6bVar, 8, true));
                break;
            default:
                k6bVar.q0();
                break;
        }
    }
}
