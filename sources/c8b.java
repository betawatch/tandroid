// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g8b b;

    public /* synthetic */ c8b(g8b g8bVar, byte b) {
        this.a = b;
        this.b = g8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        suc sucVar;
        byte b = this.a;
        g8b g8bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(g8bVar.f, DictationAsr.c0()) && g8bVar.getParentActivity() != null && g8bVar.a != null) {
                    g8bVar.m0(g8bVar.getParentActivity());
                    g8bVar.a.j3.O(true);
                    g8bVar.n0();
                    g8bVar.o0();
                    break;
                } else if (g8bVar.y != DictationAsr.s() && (zaVar = g8bVar.a) != null && (sucVar = zaVar.j3) != null) {
                    sucVar.O(true);
                    g8bVar.o0();
                    break;
                } else {
                    g8bVar.q0();
                    break;
                }
                break;
            case 1:
                g8bVar.showDialog(new z19((e) g8bVar, 8, true));
                break;
            default:
                g8bVar.q0();
                break;
        }
    }
}
