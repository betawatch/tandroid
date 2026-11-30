// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lka b;
    public final /* synthetic */ String c;

    public /* synthetic */ kka(lka lkaVar, String str, byte b) {
        this.a = b;
        this.b = lkaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                lka lkaVar = this.b;
                String str = this.c;
                lkaVar.getClass();
                gl.d3(new kka(lkaVar, str, b));
                break;
            default:
                lka lkaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                lkaVar2.f = null;
                if (!fd2.T(lkaVar2.n) && lkaVar2.s.g1 != null) {
                    arrayList = new ArrayList(lkaVar2.s.g1.participants.participants);
                }
                lkaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new hp9(lkaVar2, str2, arrayList, (byte) 22));
                } else {
                    lkaVar2.r = 1;
                }
                lkaVar2.e.g(str2, false, false, true, false, fd2.T(lkaVar2.n) ? lkaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
