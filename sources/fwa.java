// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwa b;

    public /* synthetic */ fwa(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ya yaVar;
        hhc hhcVar;
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(jwaVar.n, DictationAsr.P()) && jwaVar.getParentActivity() != null && jwaVar.a != null) {
                    jwaVar.e0(jwaVar.getParentActivity());
                    jwaVar.a.h3.O(true);
                    jwaVar.f0();
                    jwaVar.g0();
                    break;
                } else if (jwaVar.x != DictationAsr.m() && (yaVar = jwaVar.a) != null && (hhcVar = yaVar.h3) != null) {
                    hhcVar.O(true);
                    jwaVar.g0();
                    break;
                } else {
                    jwaVar.i0();
                    break;
                }
                break;
            case 1:
                jwaVar.showDialog(new tr8((e) jwaVar, 8, true));
                break;
            default:
                jwaVar.i0();
                break;
        }
    }
}
