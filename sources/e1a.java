// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e1a implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1a b;

    public /* synthetic */ e1a(h1a h1aVar, byte b) {
        this.a = b;
        this.b = h1aVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jgf jgfVar = (jgf) obj2;
                h1a h1aVar = this.b;
                md7 md7Var = h1aVar.Y1;
                jgfVar.J = true;
                int M = pm.M(64.0f);
                arrayList.add(zef.F(pm.M(64.0f)));
                if (h1aVar.T1 || h1aVar.b2) {
                    M += h1aVar.U0(true, arrayList, md6.M0(2131753859, null), h1aVar.V1, false, false, -1);
                }
                if (!h1aVar.T1) {
                    if (TextUtils.isEmpty(h1aVar.k2) && !h1aVar.b2) {
                        jgfVar.V();
                        zef c = zef.c(1, R.drawable.msg2_folder, md6.M0(2131743988, null));
                        c.r = true;
                        arrayList.add(c);
                        jgfVar.U();
                        M += pm.M(50.0f);
                    }
                    if (!h1aVar.b2 && md7Var != null) {
                        M += h1aVar.U0(true, arrayList, md6.M0(2131753858, null), md7Var.c, md7Var.f, !md7Var.e, 2);
                    }
                    M = M + h1aVar.U0(false, arrayList, md6.M0(2131753861, null), h1aVar.W1, h1aVar.o2 || h1aVar.n2, h1aVar.m2, 3) + h1aVar.U0(false, arrayList, md6.M0(2131753860, null), h1aVar.X1, h1aVar.v2 || h1aVar.u2, h1aVar.t2, 4);
                }
                if (arrayList.size() <= ((h1aVar.T1 || !TextUtils.isEmpty(h1aVar.k2) || h1aVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(h1aVar.k2)) {
                        arrayList.add(n12.i(md6.M0(2131747780, null), md6.M0(2131747779, null)));
                    } else {
                        arrayList.add(n12.i(pm.X2(md6.a0(null, null, h1aVar.k2.length() >= 3 ? 2131747777 : 2131747778, h1aVar.k2)), md6.M0(2131747779, null)));
                    }
                }
                arrayList.add(zef.E(null));
                arrayList.add(zef.F(Math.max(0, pm.M(24.0f) + (((pm.q.y - (pm.M(12.0f) + M)) - pm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                old oldVar = (old) obj;
                h1a h1aVar2 = this.b;
                ArrayList arrayList2 = h1aVar2.X1;
                h1aVar2.u2 = false;
                h1aVar2.v2 = false;
                if (oldVar == null) {
                    h1aVar2.i2.O(true);
                    break;
                } else {
                    rd7.w1(h1aVar2.a).o4(oldVar.users, false);
                    ArrayList<ghb> arrayList3 = oldVar.results;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        ghb ghbVar = arrayList3.get(i);
                        i++;
                        ghb ghbVar2 = ghbVar;
                        if (ghbVar2 instanceof hhb) {
                            hhb hhbVar = (hhb) ghbVar2;
                            if (hhbVar.document != null) {
                                lgc lgcVar = new lgc();
                                lgcVar.out = true;
                                int i2 = h1aVar2.B2;
                                h1aVar2.B2 = i2 - 1;
                                lgcVar.id = i2;
                                lgcVar.peer_id = new umc();
                                umc umcVar = new umc();
                                lgcVar.from_id = umcVar;
                                ylc ylcVar = lgcVar.peer_id;
                                long e = yhf.h(h1aVar2.a).e();
                                umcVar.user_id = e;
                                ylcVar.user_id = e;
                                lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                lgcVar.message = "";
                                kec kecVar = new kec();
                                lgcVar.media = kecVar;
                                kecVar.flags |= 3;
                                kecVar.document = hhbVar.document;
                                lgcVar.flags |= 768;
                                arrayList2.add(new n57(h1aVar2.a, lgcVar, false, true));
                            }
                        }
                    }
                    h1aVar2.s2 = oldVar.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(h1aVar2.s2)) {
                        z = true;
                    }
                    h1aVar2.t2 = z;
                    h1aVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
