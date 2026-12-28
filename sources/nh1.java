// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh1 implements d8f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ nh1(int i, long j, dz0 dz0Var, qxb qxbVar, wie wieVar, Context context) {
        this.d = i;
        this.f = qxbVar;
        this.g = dz0Var;
        this.c = context;
        this.b = j;
        this.e = wieVar;
    }

    @Override // d8f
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
                qxb qxbVar = (qxb) obj5;
                dz0 dz0Var = (dz0) obj4;
                Context context = (Context) obj3;
                wie wieVar = (wie) obj2;
                qxb qxbVar2 = (qxb) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (qxbVar2 != null) {
                    dz0Var.dismiss();
                    ai1.S0(context, i2, qxbVar2, j2, wieVar);
                    break;
                } else {
                    qzc b2 = gj7.w1(i2).b2(Long.valueOf(qxbVar.bot_id));
                    if (b2 != null) {
                        gj7.w1(i2).k3(b2, 0, true, new lh1(dz0Var, context, i2, j2, wieVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                jg7 jg7Var = (jg7) obj5;
                Context context2 = (Context) obj3;
                wie wieVar2 = (wie) obj2;
                u41 u41Var = (u41) obj4;
                String str = (String) obj;
                if (str != null) {
                    l18.g(j);
                    jg7Var.run();
                    d28.v(context2, this.d, wieVar2, u41Var, str, null);
                    break;
                }
                break;
            case 2:
                c3b c3bVar = (c3b) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                bg7 bg7Var = (bg7) obj2;
                Boolean bool = (Boolean) obj;
                ((vq2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    u41 U0 = c3bVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(R.raw.error, 36, ki6.a0(null, null, 2131749484, ss6.m(tL_starGiftUnique.num, ',', sb))).j();
                    bg7Var.a(Boolean.FALSE);
                    break;
                } else {
                    int i3 = this.d;
                    o5b.v(i3, false).M(j);
                    d28.z(i3, tL_starGiftUnique.slug, false, new vq2(c3bVar, bg7Var, i3, tL_starGiftUnique, (byte) 7));
                    break;
                }
            default:
                kcd kcdVar = (kcd) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                kcd kcdVar2 = (kcd) obj;
                uue uueVar = ((gue) obj5).b;
                if (kcdVar2 != null) {
                    kcdVar.missing_invitees.addAll(kcdVar2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (!kcdVar.missing_invitees.isEmpty()) {
                        tub O0 = uueVar.getMessagesController().O0(Long.valueOf(j));
                        i = ((e) uueVar).currentAccount;
                        qk.f(i, O0, kcdVar);
                        break;
                    } else {
                        u41 b0 = u41.b0(uueVar);
                        tub O02 = uueVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            X2 = null;
                        } else if (arrayList.size() != 1) {
                            X2 = pe2.V(O02) ? nm.X2(ki6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : nm.X2(ki6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (pe2.V(O02)) {
                            X2 = nm.X2(ki6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + n6f.k((qzc) arrayList.get(0), true) + "**"));
                        } else {
                            X2 = nm.X2(ki6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + n6f.k((qzc) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, X2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ nh1(long j, jg7 jg7Var, Context context, int i, wie wieVar, u41 u41Var) {
        this.b = j;
        this.f = jg7Var;
        this.c = context;
        this.d = i;
        this.e = wieVar;
        this.g = u41Var;
    }

    public /* synthetic */ nh1(c3b c3bVar, vq2 vq2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, bg7 bg7Var, int i, long j) {
        this.f = c3bVar;
        this.g = vq2Var;
        this.c = tL_starGiftUnique;
        this.e = bg7Var;
        this.d = i;
        this.b = j;
    }

    public /* synthetic */ nh1(gue gueVar, kcd kcdVar, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = gueVar;
        this.g = kcdVar;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
