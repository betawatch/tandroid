// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oja implements te, ui7 {
    public final /* synthetic */ tla a;
    public final /* synthetic */ e0d b;

    public /* synthetic */ oja(tla tlaVar, e0d e0dVar) {
        this.a = tlaVar;
        this.b = e0dVar;
    }

    @Override // ui7
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        tla tlaVar = this.a;
        e eVar = tlaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, tlaVar.c1);
        j41.b0(eVar).Q(R.raw.ic_delete, 36, rf6.G(1, "StoriesDeleted", new Object[0])).j();
        tlaVar.E(false);
    }
}
