// default package

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class po implements uo, uj0, te, yf7, ct2, ip5, wz8, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ po(int i, ws1 ws1Var, hm5 hm5Var, jp5 jp5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = ws1Var;
        this.b = hm5Var;
        this.e = jp5Var;
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void N(final qzb qzbVar, final qzb qzbVar2, final double d, String str, final qnc qncVar, final qnc qncVar2, boolean z, final hbd hbdVar) {
        final ws1 ws1Var = (ws1) this.d;
        final hm5 hm5Var = (hm5) this.b;
        final jp5 jp5Var = (jp5) this.e;
        final int i = this.c;
        pm.h3(new Runnable() { // from class: fc8
            @Override // java.lang.Runnable
            public final void run() {
                kle kleVar = new kle();
                qzb qzbVar3 = qzb.this;
                if (qzbVar3 != null) {
                    kleVar.file = qzbVar3;
                }
                qzb qzbVar4 = qzbVar2;
                if (qzbVar4 != null) {
                    kleVar.video = qzbVar4;
                    kleVar.video_start_ts = d;
                    kleVar.flags |= 4;
                }
                hbd hbdVar2 = hbdVar;
                if (hbdVar2 != null) {
                    kleVar.video_emoji_markup = hbdVar2;
                }
                int i2 = i;
                ConnectionsManager.getInstance(i2).sendRequest(kleVar, new gv0(i2, qncVar2, qncVar, ws1Var, hm5Var, (byte) 9));
                jp5Var.i();
            }
        });
    }

    @Override // wz8
    public final void a(yj0 yj0Var, List list) {
        pm.h3(new ug((Object) yj0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // ct2
    public final void accept(Object obj) {
        yq yqVar = (yq) this.d;
        ((g17) obj).O(yqVar.b, (c17) yqVar.c, (sb6) this.b, (tu6) this.e, this.c);
    }

    @Override // uo
    public final void b(CharSequence charSequence) {
        wo woVar = (wo) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = woVar.j(this.c - ((int) Math.ceil(Math.min(woVar.d, woVar.j))), charSequence);
        to toVar = new to(woVar, j, woVar.d, arrayList.size());
        to toVar2 = new to(woVar, j, woVar.j, arrayList2.size());
        arrayList2.add(toVar);
        arrayList.add(toVar2);
        float f = woVar.d;
        float f2 = toVar.f;
        woVar.d = f + f2;
        woVar.j += f2;
        woVar.f(toVar);
        woVar.g(toVar2);
    }

    @Override // uj0
    public final void d(yj0 yj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        jlb jlbVar = (jlb) this.d;
        xjf xjfVar = (xjf) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wq8 wq8Var = (wq8) it.next();
            tq8 a = wq8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zoc zocVar = (zoc) obj;
                    String str = zocVar.store_product;
                    if (str != null && str.equals(wq8Var.c)) {
                        zocVar.amount = (long) (Math.pow(10.0d, vj0.h().g(zocVar.currency)) * (a.b / 1000000.0d));
                        zocVar.currency = a.c;
                        break;
                    }
                }
            }
        }
        pm.h3(new vo0(jlbVar, this.c, arrayList, xjfVar, (byte) 0));
    }

    @Override // q79
    public final boolean f(int i, View view) {
        dw9 dw9Var = (dw9) this.d;
        e eVar = (e) this.b;
        ave aveVar = (ave) this.e;
        ArrayList arrayList = dw9Var.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (yhf.h(i2).p()) {
                if (!yhf.h(i2).p()) {
                    new gn8(eVar, 24, true).show();
                    return true;
                }
                bw9 bw9Var = ((cw9) view).a;
                if (bw9Var != null) {
                    bw9Var.q();
                }
                aw9 aw9Var = (aw9) arrayList.get(i);
                uv5 K = uv5.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, md6.M0(TextUtils.isEmpty(aw9Var.c) ? 2131745410 : 2131745398, null), new g56((Object) dw9Var, i2, (Object) aw9Var, (Object) aveVar, (byte) 27), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // yf7
    public final void o(boolean z) {
        dk3 dk3Var = (dk3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = dk3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new qh3(dk3Var, i, arrayList2, z, hashSet), null);
        }
        dk3Var.H3(i == 103);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        a2e a2eVar;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                kf1 kf1Var = (kf1) obj3;
                wad wadVar = (wad) obj2;
                View view = (View) obj;
                boolean z = wadVar.active;
                String str = wadVar.username;
                boolean z2 = !z;
                sf1 sf1Var = (sf1) kf1Var.b;
                long j = sf1Var.y;
                if (j == 0) {
                    xyd xydVar = new xyd();
                    xydVar.username = str;
                    xydVar.active = z2;
                    a2eVar = xydVar;
                } else {
                    a2e a2eVar2 = new a2e();
                    i2 = ((e) sf1Var).currentAccount;
                    a2eVar2.bot = rd7.w1(i2).s1(j);
                    a2eVar2.username = str;
                    a2eVar2.active = z2;
                    a2eVar = a2eVar2;
                }
                sf1Var.getConnectionsManager().sendRequest(a2eVar, new if1(kf1Var, str, this.c, z2, wadVar, z));
                sf1Var.x.add(wadVar.username);
                ((of1) view).setLoading(true);
                break;
            case 3:
                d13 d13Var = (d13) obj3;
                e61 e61Var = (e61) obj2;
                jke jkeVar = (jke) obj;
                if (!e61Var.U) {
                    e61Var.setLoading(true);
                    jkeVar.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(jkeVar, new b13(d13Var, e61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                yga ygaVar = (yga) obj3;
                n57 n57Var = (n57) obj;
                bf[] bfVarArr = {new bf(3, (ave) obj2, ygaVar.getContext())};
                d9e d9eVar = new d9e();
                bfc bfcVar = (bfc) n57Var.k.media;
                r1c r1cVar = new r1c();
                poc pocVar = new poc();
                r1cVar.poll = pocVar;
                aoc aocVar = bfcVar.poll;
                pocVar.id = aocVar.id;
                pocVar.question = aocVar.question;
                pocVar.answers = aocVar.answers;
                pocVar.closed = true;
                d9eVar.media = r1cVar;
                int i4 = this.c;
                d9eVar.peer = rd7.w1(i4).n1(ygaVar.c1);
                d9eVar.id = n57Var.j1();
                pm.i3(new afa(bfVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(d9eVar, new wi((Object) ygaVar, (Object) bfVarArr, i4, (Object) d9eVar, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).i0((qlc) obj2, (String) obj, i3);
                break;
        }
    }

    public /* synthetic */ po(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ po(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ po(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ po(ArrayList arrayList, jlb jlbVar, int i, xjf xjfVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = jlbVar;
        this.c = i;
        this.e = xjfVar;
    }

    @Override // ip5
    public final void b0() {
    }

    @Override // ip5
    public final void M(float f) {
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
    }
}
