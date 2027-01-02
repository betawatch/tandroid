// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0111  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        btc btcVar;
        boolean z;
        jlb O0;
        w8d b2;
        byte b = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ku1 ku1Var = (ku1) this.c;
                uv5 uv5Var = (uv5) this.d;
                long j = this.b;
                kdc kdcVar = (kdc) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                fu9 fu9Var = (fu9) this.h;
                uv5Var.J0 = true;
                Activity parentActivity = ku1Var.getParentActivity();
                long j2 = kdcVar.date;
                un1 un1Var = new un1((Object) ku1Var, (Object) arrayList, j, (Object) fu9Var, (byte) 0);
                pm1 pm1Var = new pm1(fu9Var, b3);
                Pattern pattern = sk.a;
                sk.H(parentActivity, j, j2, 0, true, un1Var, pm1Var, new pk(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$6((RequestDelegate) this.d, (TLObject) this.e, (bvb) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                xc7 xc7Var = (xc7) this.e;
                bvb bvbVar = (bvb) this.f;
                sh4 sh4Var = (sh4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof zhd) {
                        zhd zhdVar = (zhd) tLObject;
                        eVar.getMessagesController().h4(zhdVar.chats, false);
                        eVar.getMessagesController().o4(zhdVar.users, false);
                        new wf4(eVar, xc7Var, zhdVar.invites).show();
                    } else if (bvbVar == null || !"FILTER_ID_INVALID".equals(bvbVar.text) || xc7Var.d()) {
                        dja.u(null, 2131743230, d41.b0(eVar), null);
                    } else {
                        new wf4(eVar, xc7Var, null).show();
                    }
                    if (sh4Var != null) {
                        pm.i3(sh4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                m7g m7gVar = (m7g) this.c;
                uv5 uv5Var2 = (uv5) this.d;
                long j4 = this.b;
                kdc kdcVar2 = (kdc) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                fu9 fu9Var2 = (fu9) this.h;
                uv5Var2.J0 = true;
                Context context = ((e) m7gVar.b).getContext();
                long j5 = kdcVar2.date;
                un1 un1Var2 = new un1((Object) m7gVar, (Object) arrayList2, j4, (Object) fu9Var2, (byte) 5);
                pm1 pm1Var2 = new pm1(fu9Var2, b3);
                Pattern pattern2 = sk.a;
                sk.H(context, j4, j5, 0, true, un1Var2, pm1Var2, new pk(null), null);
                break;
            case 4:
                bta btaVar = (bta) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                i4c i4cVar = (i4c) this.f;
                bvb bvbVar2 = (bvb) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof uqd)) {
                    if (bvbVar2 != null && "BALANCE_TOO_LOW".equals(bvbVar2.text)) {
                        if (!rd7.w1(btaVar.a).n5()) {
                            btaVar.e2.setLoading(false);
                            nva.d0(btaVar.getContext(), btaVar.K0);
                            break;
                        } else {
                            nva v = nva.v(btaVar.a, false);
                            rpa rpaVar = new rpa(btaVar, j6, (byte) 6);
                            v.e = false;
                            v.n(rpaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        btaVar.j().f0(bvbVar2, false);
                        break;
                    }
                } else {
                    uqd uqdVar = (uqd) tLObject2;
                    rd7.w1(btaVar.a).o4(uqdVar.updates.users, false);
                    rd7.w1(btaVar.a).h4(uqdVar.updates.chats, false);
                    nva.v(btaVar.a, false).Q(false);
                    nva.v(btaVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (btcVar = btaVar.C2) != null) {
                        btcVar.flags &= -65537;
                        btcVar.prepaid_upgrade_hash = null;
                    }
                    btaVar.o2 = true;
                    btaVar.w3 = null;
                    btaVar.Z0(i4cVar, uqdVar.updates, new xpa(btaVar, str, (byte) 7));
                    Utilities.d.b(new bra(btaVar, uqdVar, b));
                    break;
                }
                break;
            case 5:
                nva nvaVar = (nva) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                h1d h1dVar = (h1d) this.f;
                qjf qjfVar = (qjf) this.h;
                zArr[0] = true;
                nvaVar.e(j7, tLObject3, h1dVar, qjfVar);
                break;
            case 6:
                pe peVar = (pe) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                a4b a4bVar = (a4b) this.f;
                rd7 rd7Var = (rd7) this.h;
                if (tLObject4 != null) {
                    mtd mtdVar = (mtd) tLObject4;
                    rd7.w1(peVar.b).o4(mtdVar.users, false);
                    rd7.w1(peVar.b).h4(mtdVar.chats, false);
                    nmc nmcVar = mtdVar.stories;
                    if (!nmcVar.stories.isEmpty()) {
                        rd7.w1(peVar.b).S1().c0(j8, nmcVar);
                        c4b.n(nmcVar, new n29((Object) peVar, (Object) view, j8, (Object) a4bVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = rd7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            hg7.c0(peVar.b).s1(Collections.singletonList(b2), null, false, true);
                            rd7Var.n4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = rd7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            hg7.c0(peVar.b).s1(null, Collections.singletonList(O0), false, true);
                            rd7Var.f4(false, O0);
                        }
                        if (!z) {
                            view.invalidate();
                            rd7.w1(peVar.b).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    hg7.c0(peVar.b).s1(Collections.singletonList(b2), null, false, true);
                    rd7Var.n4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    hg7.c0(peVar.b).s1(null, Collections.singletonList(O0), false, true);
                    rd7Var.f4(false, O0);
                }
                if (!z) {
                }
                break;
            default:
                t5f t5fVar = (t5f) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                gnd gndVar = (gnd) this.e;
                xj6 xj6Var = (xj6) this.f;
                j50 j50Var = (j50) this.h;
                gnd gndVar2 = (gnd) tLObject5;
                t5fVar.getMessagesController().o4(gndVar2.users, false);
                t5fVar.getMessagesController().h4(gndVar2.chats, false);
                t5fVar.v(j9, gndVar.topics, xj6Var, false, 2, -1);
                t5fVar.getMessagesStorage().I1(t5fVar.getConnectionsManager().getCurrentTime(), -j9, (List) t5fVar.a.f(j9), true);
                t5fVar.getMessagesStorage().p1(gndVar.messages, false, true, false, 0, false, 0, 0L);
                if (j50Var != null) {
                    j50Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
