// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ hx9(jx9 jx9Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jx9Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    n57 n57Var = new n57(jx9Var.currentAccount, (a9c) arrayList.get(i), false, true);
                    n57Var.C0 = true;
                    jx9Var.getSendMessagesHelper().j0(0L, n57Var, true);
                }
                break;
            default:
                jx9Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    n57 n57Var2 = (n57) jx9Var.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (n57Var2 != null) {
                        n57Var2.Z = true;
                    }
                }
                break;
        }
    }
}
