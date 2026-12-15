// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lya b;

    public /* synthetic */ hya(lya lyaVar, byte b) {
        this.a = b;
        this.b = lyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        rjc rjcVar;
        byte b = this.a;
        lya lyaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(lyaVar.f, DictationAsr.R()) && lyaVar.getParentActivity() != null && lyaVar.a != null) {
                    lyaVar.g0(lyaVar.getParentActivity());
                    lyaVar.a.h3.O(true);
                    lyaVar.h0();
                    lyaVar.i0();
                    break;
                } else if (lyaVar.y != DictationAsr.m() && (zaVar = lyaVar.a) != null && (rjcVar = zaVar.h3) != null) {
                    rjcVar.O(true);
                    lyaVar.i0();
                    break;
                } else {
                    lyaVar.k0();
                    break;
                }
                break;
            case 1:
                lyaVar.showDialog(new rt8((e) lyaVar, 8, true));
                break;
            default:
                lyaVar.k0();
                break;
        }
    }
}
