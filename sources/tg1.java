// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg1 implements xjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ tg1(int i, long j, ny0 ny0Var, opb opbVar, ave aveVar, Context context) {
        this.d = i;
        this.f = opbVar;
        this.g = ny0Var;
        this.c = context;
        this.b = j;
        this.e = aveVar;
    }

    @Override // xjf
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
                opb opbVar = (opb) obj5;
                ny0 ny0Var = (ny0) obj4;
                Context context = (Context) obj3;
                ave aveVar = (ave) obj2;
                opb opbVar2 = (opb) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (opbVar2 != null) {
                    ny0Var.dismiss();
                    gh1.S0(context, i2, opbVar2, j2, aveVar);
                    break;
                } else {
                    w8d b2 = rd7.w1(i2).b2(Long.valueOf(opbVar.bot_id));
                    if (b2 != null) {
                        rd7.w1(i2).i3(b2, 0, true, new rg1(ny0Var, context, i2, j2, aveVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                uv7 uv7Var = (uv7) obj5;
                Context context2 = (Context) obj3;
                ave aveVar2 = (ave) obj2;
                d41 d41Var = (d41) obj4;
                String str = (String) obj;
                if (str != null) {
                    ew7.g(j);
                    uv7Var.run();
                    ww7.w(context2, this.d, aveVar2, d41Var, str, null);
                    break;
                }
                break;
            case 2:
                bta btaVar = (bta) obj5;
                kxc kxcVar = (kxc) obj3;
                rq6 rq6Var = (rq6) obj2;
                Boolean bool = (Boolean) obj;
                ((lo2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    d41 U0 = btaVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(kxcVar.title);
                    sb.append(" #");
                    U0.Q(R.raw.error, 36, md6.a0(null, null, 2131749484, tm6.n(kxcVar.num, ',', sb))).j();
                    rq6Var.a(Boolean.FALSE);
                    break;
                } else {
                    int i3 = this.d;
                    nva.v(i3, false).M(j);
                    ww7.z(i3, kxcVar.slug, false, new lo2(btaVar, rq6Var, i3, kxcVar, (byte) 8));
                    break;
                }
            default:
                qnd qndVar = (qnd) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                qnd qndVar2 = (qnd) obj;
                n6f n6fVar = (n6f) ((wq1) obj5).c;
                if (qndVar2 != null) {
                    qndVar.missing_invitees.addAll(qndVar2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (!qndVar.missing_invitees.isEmpty()) {
                        jlb O0 = n6fVar.getMessagesController().O0(Long.valueOf(j));
                        i = ((e) n6fVar).currentAccount;
                        sk.f(i, O0, qndVar);
                        break;
                    } else {
                        d41 b0 = d41.b0(n6fVar);
                        jlb O02 = n6fVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            X2 = null;
                        } else if (arrayList.size() != 1) {
                            X2 = lc2.V(O02) ? pm.X2(md6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : pm.X2(md6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (lc2.V(O02)) {
                            X2 = pm.X2(md6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + hif.k((w8d) arrayList.get(0), true) + "**"));
                        } else {
                            X2 = pm.X2(md6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + hif.k((w8d) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, X2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tg1(long j, uv7 uv7Var, Context context, int i, ave aveVar, d41 d41Var) {
        this.b = j;
        this.f = uv7Var;
        this.c = context;
        this.d = i;
        this.e = aveVar;
        this.g = d41Var;
    }

    public /* synthetic */ tg1(wq1 wq1Var, qnd qndVar, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = wq1Var;
        this.g = qndVar;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }

    public /* synthetic */ tg1(bta btaVar, lo2 lo2Var, kxc kxcVar, rq6 rq6Var, int i, long j) {
        this.f = btaVar;
        this.g = lo2Var;
        this.c = kxcVar;
        this.e = rq6Var;
        this.d = i;
        this.b = j;
    }
}
