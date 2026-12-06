// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hpa b;
    public final /* synthetic */ String c;

    public /* synthetic */ gpa(hpa hpaVar, String str, byte b) {
        this.a = b;
        this.b = hpaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                hpa hpaVar = this.b;
                String str = this.c;
                hpaVar.getClass();
                ul.e3(new gpa(hpaVar, str, b));
                break;
            default:
                hpa hpaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                hpaVar2.f = null;
                if (!se2.T(hpaVar2.n) && hpaVar2.s.g1 != null) {
                    arrayList = new ArrayList(hpaVar2.s.g1.participants.participants);
                }
                hpaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new et9(hpaVar2, str2, arrayList, (byte) 23));
                } else {
                    hpaVar2.r = 1;
                }
                hpaVar2.e.g(str2, false, false, true, false, se2.T(hpaVar2.n) ? hpaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
