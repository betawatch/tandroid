// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ai6(fi6 fi6Var, String str, byte b) {
        this.a = b;
        this.b = fi6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fi6 fi6Var = this.b;
                String str = this.c;
                int i = LocalTranslate.a;
                if (!fi6Var.f) {
                    fi6Var.e.b(str);
                    break;
                }
                break;
            default:
                fi6 fi6Var2 = this.b;
                String str2 = this.c;
                int i2 = LocalTranslate.a;
                if (!fi6Var2.f) {
                    fi6Var2.e.a(str2);
                    break;
                }
                break;
        }
    }
}
