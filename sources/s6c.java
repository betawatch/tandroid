// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s6c implements View.OnClickListener {
    public final /* synthetic */ l7c a;

    public s6c(l7c l7cVar) {
        this.a = l7cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l7c l7cVar = this.a;
        if (l7cVar.N) {
            xj.g0(l7cVar, -l7cVar.a, null, l7cVar.f(), null, false, l7cVar.K, new gg1(this, (byte) 7), l7cVar.getResourceProvider());
            return;
        }
        l7cVar.getMessagesController().k(l7cVar.a, l7cVar.getUserConfig().f(), null, l7cVar, false, new tr4(l7cVar, (byte) 3), new n6c(l7cVar));
        yt7.e().k(yt7.N4, new Object[0]);
        l7cVar.S0(false);
    }
}
