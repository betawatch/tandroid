// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ oya(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xa xaVar;
        f8f f8fVar;
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(syaVar.f, DictationAsr.c0()) && syaVar.getParentActivity() != null && syaVar.a != null) {
                    syaVar.n0(syaVar.getParentActivity());
                    syaVar.a.j3.O(true);
                    syaVar.o0();
                    syaVar.p0();
                    break;
                } else if (syaVar.y != DictationAsr.s() && (xaVar = syaVar.a) != null && (f8fVar = xaVar.j3) != null) {
                    f8fVar.O(true);
                    syaVar.p0();
                    break;
                } else {
                    syaVar.r0();
                    break;
                }
                break;
            case 1:
                syaVar.showDialog(new dv8((e) syaVar, 8, true));
                break;
            default:
                syaVar.r0();
                break;
        }
    }
}
