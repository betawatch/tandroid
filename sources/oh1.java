// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements ubf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ oh1(int i, long j, dz0 dz0Var, yzb yzbVar, ule uleVar, Context context) {
        this.d = i;
        this.f = yzbVar;
        this.g = dz0Var;
        this.c = context;
        this.b = j;
        this.e = uleVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder X2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                yzb yzbVar = (yzb) obj5;
                dz0 dz0Var = (dz0) obj4;
                Context context = (Context) obj3;
                ule uleVar = (ule) obj2;
                yzb yzbVar2 = (yzb) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (yzbVar2 != null) {
                    dz0Var.dismiss();
                    bi1.S0(context, i2, yzbVar2, j2, uleVar);
                    break;
                } else {
                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(yzbVar.bot_id));
                    if (b2 != null) {
                        mk7.w1(i2).i3(b2, 0, true, new mh1(dz0Var, context, i2, j2, uleVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                s28 s28Var = (s28) obj5;
                Context context2 = (Context) obj3;
                ule uleVar2 = (ule) obj2;
                v41 v41Var = (v41) obj4;
                String str = (String) obj;
                if (str != null) {
                    d38.g(j);
                    s28Var.run();
                    v38.v(context2, this.d, uleVar2, v41Var, str, null);
                    break;
                }
                break;
            case 2:
                v4b v4bVar = (v4b) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                wy6 wy6Var = (wy6) obj2;
                Boolean bool = (Boolean) obj;
                ((wq2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    v41 U0 = v4bVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(R.raw.error, 36, fj6.a0(null, null, 2131749484, zt6.m(tL_starGiftUnique.num, ',', sb))).j();
                    wy6Var.a(Boolean.FALSE);
                    break;
                } else {
                    int i3 = this.d;
                    h7b.v(i3, false).M(j);
                    v38.z(i3, tL_starGiftUnique.slug, false, new wq2(v4bVar, wy6Var, i3, tL_starGiftUnique, (byte) 7));
                    break;
                }
            default:
                efd efdVar = (efd) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                efd efdVar2 = (efd) obj;
                xxe xxeVar = ((jxe) obj5).b;
                if (efdVar2 != null) {
                    efdVar.missing_invitees.addAll(efdVar2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (!efdVar.missing_invitees.isEmpty()) {
                        bxb O0 = xxeVar.getMessagesController().O0(Long.valueOf(j));
                        i = ((e) xxeVar).currentAccount;
                        qk.f(i, O0, efdVar);
                        break;
                    } else {
                        v41 b0 = v41.b0(xxeVar);
                        bxb O02 = xxeVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            X2 = null;
                        } else if (arrayList.size() != 1) {
                            X2 = qe2.V(O02) ? nm.X2(fj6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : nm.X2(fj6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (qe2.V(O02)) {
                            X2 = nm.X2(fj6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + faf.k((k2d) arrayList.get(0), true) + "**"));
                        } else {
                            X2 = nm.X2(fj6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + faf.k((k2d) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, X2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oh1(long j, s28 s28Var, Context context, int i, ule uleVar, v41 v41Var) {
        this.b = j;
        this.f = s28Var;
        this.c = context;
        this.d = i;
        this.e = uleVar;
        this.g = v41Var;
    }

    public /* synthetic */ oh1(v4b v4bVar, wq2 wq2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, wy6 wy6Var, int i, long j) {
        this.f = v4bVar;
        this.g = wq2Var;
        this.c = tL_starGiftUnique;
        this.e = wy6Var;
        this.d = i;
        this.b = j;
    }

    public /* synthetic */ oh1(jxe jxeVar, efd efdVar, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = jxeVar;
        this.g = efdVar;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
