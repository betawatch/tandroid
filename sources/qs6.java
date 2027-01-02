// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ qs6(rt6 rt6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = rt6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        rt6 rt6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new qs6(rt6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                rt6Var.c(str, arrayList);
                break;
            default:
                rt6Var.c(str, arrayList);
                break;
        }
    }
}
