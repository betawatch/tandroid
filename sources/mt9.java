// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mt9 extends nt9 {
    public final ik9 f;
    public final dw8 h;

    public mt9(ix4 ix4Var, b16 b16Var, wha whaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ix4Var, b16Var, whaVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((sj0) b16Var.get(0)).a);
        long j = whaVar.e;
        ik9 ik9Var = j <= 0 ? null : new ik9(whaVar.d, j, null);
        this.f = ik9Var;
        this.h = ik9Var == null ? new dw8(new ik9(0L, -1L, null), (byte) 19) : null;
    }

    @Override // nt9
    public final String a() {
        return null;
    }

    @Override // nt9
    public final ob3 b() {
        return this.h;
    }

    @Override // nt9
    public final ik9 c() {
        return this.f;
    }
}
