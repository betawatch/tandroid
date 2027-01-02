// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cga b;
    public final /* synthetic */ String c;

    public /* synthetic */ bga(cga cgaVar, String str, byte b) {
        this.a = b;
        this.b = cgaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                cga cgaVar = this.b;
                String str = this.c;
                cgaVar.getClass();
                pm.h3(new bga(cgaVar, str, b));
                break;
            default:
                cga cgaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                cgaVar2.f = null;
                if (!lc2.T(cgaVar2.n) && cgaVar2.s.W0 != null) {
                    arrayList = new ArrayList(cgaVar2.s.W0.participants.participants);
                }
                cgaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new y9a(cgaVar2, str2, arrayList, (byte) 5));
                } else {
                    cgaVar2.r = 1;
                }
                cgaVar2.e.g(str2, false, false, true, false, lc2.T(cgaVar2.n) ? cgaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
