// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oya b;

    public /* synthetic */ kya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        vjc vjcVar;
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(oyaVar.f, DictationAsr.S()) && oyaVar.getParentActivity() != null && oyaVar.a != null) {
                    oyaVar.g0(oyaVar.getParentActivity());
                    oyaVar.a.h3.O(true);
                    oyaVar.h0();
                    oyaVar.i0();
                    break;
                } else if (oyaVar.y != DictationAsr.m() && (zaVar = oyaVar.a) != null && (vjcVar = zaVar.h3) != null) {
                    vjcVar.O(true);
                    oyaVar.i0();
                    break;
                } else {
                    oyaVar.k0();
                    break;
                }
                break;
            case 1:
                oyaVar.showDialog(new ut8((e) oyaVar, 8, true));
                break;
            default:
                oyaVar.k0();
                break;
        }
    }
}
