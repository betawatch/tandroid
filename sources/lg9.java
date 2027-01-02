// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;
    public final /* synthetic */ em0 c;

    public /* synthetic */ lg9(ch9 ch9Var, em0 em0Var, byte b) {
        this.a = b;
        this.b = ch9Var;
        this.c = em0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        em0 em0Var = this.c;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                View L1 = ch9Var.T.L1(em0Var);
                boolean z = L1 instanceof cj9;
                ni9 ni9Var = ch9Var.T;
                if (!z) {
                    ni9Var.j3.O(false);
                    break;
                } else {
                    ((cj9) L1).h(em0Var, ni9Var.getMapDelegate());
                    break;
                }
            case 1:
                ni9 ni9Var2 = ch9Var.T;
                ArrayList arrayList = ni9.D4;
                ekc ekcVar = new ekc();
                ekcVar.caption_text = new fsc();
                ni9Var2.g5(this.c, ekcVar, 0, 0, false, false);
                break;
            case 2:
                ch9Var.T.h5(em0Var, new dkc());
                break;
            case 3:
                ch9Var.T.h5(em0Var, new ljc());
                break;
            case 4:
                ch9Var.T.h5(em0Var, new akc());
                break;
            case 5:
                ni9 ni9Var3 = ch9Var.T;
                ArrayList arrayList2 = ni9.D4;
                vic vicVar = new vic();
                vicVar.caption_text = new fsc();
                ni9Var3.g5(this.c, vicVar, 0, 0, false, false);
                break;
            case 6:
                ch9Var.T.i5(em0Var, 0);
                break;
            case 7:
                ch9Var.T.i5(em0Var, 1);
                break;
            case 8:
                ch9Var.T.i5(em0Var, 2);
                break;
            default:
                ch9Var.T.i5(em0Var, 3);
                break;
        }
    }
}
