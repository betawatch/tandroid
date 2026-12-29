// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d49 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i49 b;
    public final /* synthetic */ voc c;

    public /* synthetic */ d49(i49 i49Var, voc vocVar, byte b) {
        this.a = b;
        this.b = i49Var;
        this.c = vocVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        voc vocVar = this.c;
        i49 i49Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                i49Var.a.e.b(new d49(i49Var, vocVar, b2), (String) obj);
                break;
            default:
                atc atcVar = (atc) obj;
                eqa eqaVar = i49Var.a;
                x6b x6bVar = eqaVar.e;
                int i = atcVar.collection_id;
                x6bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(vocVar);
                x6bVar.a(i, arrayList);
                eqaVar.f(true);
                pjf pjfVar = eqaVar.n;
                int i2 = atcVar.collection_id;
                pjfVar.f(i2, eqaVar.e.f(i2) + 1);
                e eVar = eqaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                eqaVar.r();
                v41.b0(eVar).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131750273, v4b.s1(vocVar.gift), atcVar.title))).j();
                break;
        }
    }
}
