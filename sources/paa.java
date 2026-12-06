// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class paa extends e3a {
    public b4a f;
    public final /* synthetic */ cba h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public paa(cba cbaVar, Context context, b83 b83Var) {
        super(context, 13.0f, b83Var);
        this.h = cbaVar;
    }

    @Override // e3a
    public final void a(String str) {
        b4a b4aVar = this.f;
        if (b4aVar != null) {
            ul.r(b4aVar);
        }
        this.f = new b4a(this, str, (byte) 8);
        boolean isEmpty = TextUtils.isEmpty(str);
        b4a b4aVar2 = this.f;
        if (isEmpty) {
            b4aVar2.run();
        } else {
            ul.f3(b4aVar2, 300L);
        }
        if (this.f != null) {
            cba cbaVar = this.h;
            if (cbaVar.R) {
                return;
            }
            cbaVar.R = true;
            cbaVar.x.E();
            cbaVar.y.g1(0, -cbaVar.r.getPaddingTop());
        }
    }
}
