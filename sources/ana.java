// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ana implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ena b;

    public /* synthetic */ ana(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        jgf jgfVar;
        byte b = this.a;
        ena enaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(enaVar.f, DictationAsr.b0()) && enaVar.getParentActivity() != null && enaVar.a != null) {
                    enaVar.l0(enaVar.getParentActivity());
                    enaVar.a.j3.O(true);
                    enaVar.m0();
                    enaVar.n0();
                    break;
                } else if (enaVar.y != DictationAsr.s() && (zaVar = enaVar.a) != null && (jgfVar = zaVar.j3) != null) {
                    jgfVar.O(true);
                    enaVar.n0();
                    break;
                } else {
                    enaVar.r0();
                    break;
                }
                break;
            case 1:
                enaVar.showDialog(new gn8((e) enaVar, 8, true));
                break;
            default:
                enaVar.r0();
                break;
        }
    }
}
