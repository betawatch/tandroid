// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j8a implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;
    public final /* synthetic */ db1 c;

    public /* synthetic */ j8a(db1 db1Var, qfb qfbVar, byte b) {
        this.a = b;
        this.c = db1Var;
        this.b = qfbVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        qfb qfbVar = this.b;
        db1 db1Var = this.c;
        switch (b) {
            case 0:
                db1Var.z0(qfbVar.country);
                break;
            default:
                db1Var.z0(qfbVar.country);
                break;
        }
        return true;
    }
}
