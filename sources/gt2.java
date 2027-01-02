// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt2 b;
    public final /* synthetic */ w8d c;

    public /* synthetic */ gt2(pt2 pt2Var, w8d w8dVar, byte b) {
        this.a = b;
        this.b = pt2Var;
        this.c = w8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        w8d w8dVar = this.c;
        pt2 pt2Var = this.b;
        switch (b) {
            case 0:
                if (w8dVar != null && pt2Var.Q == null && pt2Var.R == null) {
                    if (w8dVar.phone == null && (str = pt2Var.P) != null) {
                        w8dVar.phone = x98.i(str, false);
                    }
                    pt2Var.b.setText(w8dVar.first_name);
                    pu3 pu3Var = pt2Var.b.d;
                    pu3Var.setSelection(pu3Var.length());
                    pt2Var.c.setText(w8dVar.last_name);
                }
                x8d c2 = pt2Var.getMessagesController().c2(pt2Var.L);
                if (c2 != null) {
                    h1d h1dVar = c2.note;
                    qu3 qu3Var = pt2Var.d;
                    if (h1dVar != null) {
                        qu3Var.setText(h1dVar);
                    } else {
                        qu3Var.setText("");
                    }
                }
                if (pt2Var.N) {
                    pt2Var.d.d.requestFocus();
                    pm.J3(pt2Var.d.d);
                    break;
                }
                break;
            default:
                pt2Var.j0(w8dVar);
                break;
        }
    }
}
