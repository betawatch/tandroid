// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rca extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lda b;

    public /* synthetic */ rca(lda ldaVar, byte b) {
        this.a = b;
        this.b = ldaVar;
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        c31 c31Var;
        byte b = this.a;
        lda ldaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    ldaVar.Q0();
                    ldaVar.k2 = ldaVar.j2;
                }
                w31 w31Var = w31.x;
                if (w31Var != null && (c31Var = w31Var.e) != null && (c31Var.getParent() instanceof View) && ((View) w31.x.e.getParent()).getParent() == ldaVar.v1) {
                    w31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    ldaVar.Q0();
                    ldaVar.k2 = ldaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    ldaVar.Q0();
                    ldaVar.k2 = ldaVar.j2;
                    break;
                }
                break;
        }
    }
}
