// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class eh9 extends fh9 {
    public final x79 f;
    public final yt8 h;

    public eh9(dr4 dr4Var, js5 js5Var, x4a x4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(dr4Var, js5Var, x4aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((uh0) js5Var.get(0)).a);
        long j = x4aVar.e;
        x79 x79Var = j <= 0 ? null : new x79(x4aVar.d, j, null);
        this.f = x79Var;
        this.h = x79Var == null ? new yt8(new x79(0L, -1L, null), (byte) 17) : null;
    }

    @Override // fh9
    public final String a() {
        return null;
    }

    @Override // fh9
    public final i83 b() {
        return this.h;
    }

    @Override // fh9
    public final x79 c() {
        return this.f;
    }
}
