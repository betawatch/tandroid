// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class uh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh6 b;
    public final /* synthetic */ yh6 c;

    public /* synthetic */ uh6(zh6 zh6Var, yh6 yh6Var, byte b) {
        this.a = b;
        this.b = zh6Var;
        this.c = yh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh6 yh6Var = this.c;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zh6Var.J;
                arrayList.remove(yh6Var);
                zh6Var.K.l(yh6Var.a);
                if (arrayList.isEmpty()) {
                    zh6.s();
                }
                yt7.e().k(yt7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = zh6Var.J;
                arrayList2.remove(yh6Var);
                zh6Var.K.l(yh6Var.a);
                if (arrayList2.isEmpty()) {
                    zh6.s();
                }
                yt7.e().k(yt7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = zh6Var.J;
                arrayList3.remove(yh6Var);
                zh6Var.K.l(yh6Var.a);
                if (arrayList3.isEmpty()) {
                    zh6.s();
                }
                yt7.e().k(yt7.I4, new Object[0]);
                break;
        }
    }
}
