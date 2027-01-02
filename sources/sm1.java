// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ rd7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ sm1(ku1 ku1Var, rd7 rd7Var, CharSequence charSequence, boolean z) {
        this.b = ku1Var;
        this.c = rd7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.M9(this.d, this.c, this.e);
                break;
            default:
                ku1 ku1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var.Na, ku1Var.getParentActivity());
                String M0 = md6.M0(R.string.AppName, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                String M02 = md6.M0(2131747363, null);
                rd7 rd7Var = this.c;
                alertDialog$Builder.j(M02, new vh((e) ku1Var, (fq7) rd7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                bfVar.X = md6.M0(2131745214, null);
                ku1Var.showDialog(bfVar);
                rd7Var.E2 = 0;
                rd7.g1().edit().putInt("secretWebpage2", rd7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ sm1(ku1 ku1Var, CharSequence charSequence, rd7 rd7Var, boolean z) {
        this.b = ku1Var;
        this.d = charSequence;
        this.c = rd7Var;
        this.e = z;
    }
}
