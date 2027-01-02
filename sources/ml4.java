// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ml4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol4 b;

    public /* synthetic */ ml4(ol4 ol4Var, byte b) {
        this.a = b;
        this.b = ol4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ol4 ol4Var = this.b;
        switch (b) {
            case 0:
                View view = ol4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    nl4 nl4Var = ol4Var.s;
                    nl4Var.getClass();
                    System.currentTimeMillis();
                    nl4Var.c = false;
                    ol4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = ol4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    nl4 nl4Var2 = ol4Var.s;
                    nl4Var2.b = false;
                    nl4Var2.a();
                    break;
                }
                break;
        }
    }
}
