// default package

import android.text.style.URLSpan;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ n57 c;

    public /* synthetic */ kn1(ku1 ku1Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = n57Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        n57 n57Var = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                g1d c = ((s77) obj).c();
                if (n57Var != null && n57Var.k != null) {
                    ku1Var.getMessagesController().e(n57Var, c);
                    break;
                }
                break;
            default:
                ku1Var.t6((URLSpan) obj, true, n57Var, null);
                break;
        }
    }
}
