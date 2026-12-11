// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qj9 extends rj9 {
    public final la9 f;
    public final q79 h;

    public qj9(sr4 sr4Var, bu5 bu5Var, d7a d7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(sr4Var, bu5Var, d7aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((gi0) bu5Var.get(0)).a);
        long j = d7aVar.e;
        la9 la9Var = j <= 0 ? null : new la9(d7aVar.d, j, null);
        this.f = la9Var;
        this.h = la9Var == null ? new q79(new la9(0L, -1L, null), (byte) 14) : null;
    }

    @Override // rj9
    public final String a() {
        return null;
    }

    @Override // rj9
    public final q83 b() {
        return this.h;
    }

    @Override // rj9
    public final la9 c() {
        return this.f;
    }
}
