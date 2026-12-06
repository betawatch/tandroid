// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ds8 extends t04 {
    public final /* synthetic */ gs8 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds8(gs8 gs8Var, uv0 uv0Var, Context context, nvb nvbVar, ArrayList arrayList) {
        super(uv0Var, context, nvbVar, arrayList);
        this.M1 = gs8Var;
    }

    @Override // t04
    public final void B0() {
        this.M1.dismiss();
    }
}
