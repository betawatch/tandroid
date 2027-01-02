// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class in3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ in3(on3 on3Var, String str, byte b) {
        this.a = b;
        this.b = on3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                on3Var.E(str);
                break;
            default:
                on3Var.O = str;
                jm3 jm3Var = new jm3(qaf.B0(qaf.H0(str, null, null)), 0L, null, false);
                jm3Var.e = str;
                jm3Var.f = R.drawable.outline_ai_translate2;
                on3Var.c(jm3Var);
                break;
        }
    }
}
