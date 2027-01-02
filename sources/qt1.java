// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt1 b;
    public final /* synthetic */ jlb c;

    public /* synthetic */ qt1(wt1 wt1Var, jlb jlbVar, byte b) {
        this.a = b;
        this.b = wt1Var;
        this.c = jlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jlb jlbVar = this.c;
        wt1 wt1Var = this.b;
        switch (b) {
            case 0:
                d41.b0(wt1Var.a).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131742083, jlbVar.title)).k(true);
                break;
            case 1:
                wt1Var.i(jlbVar);
                break;
            case 2:
                wt1Var.a(jlbVar);
                break;
            default:
                wt1Var.a.La(jlbVar);
                break;
        }
    }
}
