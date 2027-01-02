// default package

import android.location.Location;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e42 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k42 b;

    public /* synthetic */ e42(k42 k42Var, byte b) {
        this.a = b;
        this.b = k42Var;
    }

    @Override // dt2
    public final void accept(Object obj) {
        byte b = this.a;
        k42 k42Var = this.b;
        switch (b) {
            case 0:
                k42Var.i0((t35) obj);
                break;
            default:
                k42Var.p0((Location) obj);
                break;
        }
    }
}
