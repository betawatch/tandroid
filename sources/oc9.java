// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oc9 extends pc9 {
    public final z39 f;
    public final vm7 h;

    public oc9(wo4 wo4Var, xp5 xp5Var, ez9 ez9Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(wo4Var, xp5Var, ez9Var, arrayList, arrayList2, arrayList3);
        Uri.parse(((pi0) xp5Var.get(0)).a);
        long j = ez9Var.e;
        z39 z39Var = j <= 0 ? null : new z39(ez9Var.d, j, null);
        this.f = z39Var;
        this.h = z39Var == null ? new vm7(new z39(0L, -1L, null), (byte) 26) : null;
    }

    @Override // pc9
    public final String a() {
        return null;
    }

    @Override // pc9
    public final r53 b() {
        return this.h;
    }

    @Override // pc9
    public final z39 d() {
        return this.f;
    }
}
