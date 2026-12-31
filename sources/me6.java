// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class me6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ me6(re6 re6Var, String str, byte b) {
        this.a = b;
        this.b = re6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                re6 re6Var = this.b;
                String str = this.c;
                int i = LocalTranslate.a;
                if (!re6Var.f) {
                    re6Var.e.b(str);
                    break;
                }
                break;
            default:
                re6 re6Var2 = this.b;
                String str2 = this.c;
                int i2 = LocalTranslate.a;
                if (!re6Var2.f) {
                    re6Var2.e.a(str2);
                    break;
                }
                break;
        }
    }
}
