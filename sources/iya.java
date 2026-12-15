// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mya b;

    public /* synthetic */ iya(mya myaVar, byte b) {
        this.a = b;
        this.b = myaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        tjc tjcVar;
        byte b = this.a;
        mya myaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(myaVar.f, DictationAsr.S()) && myaVar.getParentActivity() != null && myaVar.a != null) {
                    myaVar.g0(myaVar.getParentActivity());
                    myaVar.a.h3.O(true);
                    myaVar.h0();
                    myaVar.i0();
                    break;
                } else if (myaVar.y != DictationAsr.m() && (zaVar = myaVar.a) != null && (tjcVar = zaVar.h3) != null) {
                    tjcVar.O(true);
                    myaVar.i0();
                    break;
                } else {
                    myaVar.k0();
                    break;
                }
                break;
            case 1:
                myaVar.showDialog(new st8((e) myaVar, 8, true));
                break;
            default:
                myaVar.k0();
                break;
        }
    }
}
