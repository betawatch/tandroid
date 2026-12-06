// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gkb extends ci6 {
    public final /* synthetic */ hkb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gkb(hkb hkbVar, Context context, float f) {
        super(context, f);
        this.S = hkbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
