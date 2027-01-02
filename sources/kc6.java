// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kc6(oc6 oc6Var, String str, byte b) {
        this.a = b;
        this.b = oc6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                oc6 oc6Var = this.b;
                String str = this.c;
                int i = LocalTranslate.a;
                if (!oc6Var.f) {
                    oc6Var.e.b(str);
                    break;
                }
                break;
            default:
                oc6 oc6Var2 = this.b;
                String str2 = this.c;
                int i2 = LocalTranslate.a;
                if (!oc6Var2.f) {
                    oc6Var2.e.a(str2);
                    break;
                }
                break;
        }
    }
}
