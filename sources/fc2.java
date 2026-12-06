// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fc2(gc2 gc2Var, String str, byte b) {
        this.a = b;
        this.b = gc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gc2 gc2Var = this.b;
                String str = this.c;
                gc2Var.getClass();
                ul.e3(new fc2(gc2Var, str, (byte) 1));
                break;
            default:
                gc2 gc2Var2 = this.b;
                String str2 = this.c;
                gc2Var2.f = null;
                Utilities.g.b(new to1(gc2Var2, str2, new ArrayList(gc2Var2.h.w), (byte) 17));
                break;
        }
    }
}
