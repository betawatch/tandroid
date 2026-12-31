// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rg(k61 k61Var, TLObject tLObject, sy0[] sy0VarArr, wue wueVar, int i, m7e m7eVar) {
        this.a = (byte) 12;
        this.c = k61Var;
        this.d = tLObject;
        this.e = sy0VarArr;
        this.h = wueVar;
        this.b = i;
        this.f = m7eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0233, code lost:
    
        if (r14.b.size() != r4.b.size()) goto L86;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 16;
        byte b2 = 2;
        int i = 0;
        r7 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                new y5a((Activity) this.c, (iqb) this.d, (s8d) this.e, new ze(this.b, (ni7) this.f, b2), (wue) this.h).show();
                return;
            case 1:
                gm5 gm5Var = (gm5) this.c;
                iy iyVar = (iy) this.d;
                jxb jxbVar = (jxb) this.e;
                TLObject tLObject = (TLObject) this.f;
                int i2 = this.b;
                ov ovVar = (ov) this.h;
                gm5Var.r = false;
                if (iyVar.e.isEmpty()) {
                    return;
                }
                if (jxbVar != null) {
                    ovVar.a(4, false);
                    return;
                }
                hid hidVar = (hid) tLObject;
                if (hidVar.chats.isEmpty()) {
                    ovVar.a(4, false);
                    return;
                }
                gg7.w1(i2).o4(hidVar.users, false);
                gg7.w1(i2).h4(hidVar.chats, false);
                wi7.c0(i2).s1(hidVar.users, hidVar.chats, false, true);
                iqb iqbVar = hidVar.chats.get(0);
                gm5Var.n = iqbVar;
                if (!iqbVar.left || iqbVar.kicked) {
                    ovVar.a(4, false);
                    return;
                } else {
                    ovVar.a(0, false);
                    return;
                }
            case 2:
                ((qf0) this.c).e((Runnable[]) this.d, (Bitmap) this.e, (cv5) this.f, this.b, (p2h[]) this.h);
                return;
            case 3:
                ww0 ww0Var = (ww0) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i3 = this.b;
                sw0 sw0Var = (sw0) this.e;
                uw0 uw0Var = (uw0) this.f;
                jxb jxbVar2 = (jxb) this.h;
                if (loa.d(flb.b, tLObject2)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        ww0.t(i3, sw0Var, uw0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                if (jxbVar2 != null) {
                    ww0Var.Y(jxbVar2.text);
                    return;
                }
                String[] strArr = {"cancelled"};
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ww0Var.getContext());
                alertDialog$Builder.a.V = rf6.M0(2131752841, null);
                alertDialog$Builder.a.X = rf6.M0(2131752842, null);
                alertDialog$Builder.j(rf6.M0(2131752852, null), new n(ww0Var, strArr, (byte) 25));
                alertDialog$Builder.g(rf6.M0(2131752847, null), new jn0((byte) 9));
                ww0Var.W(3, alertDialog$Builder.a, new mv0(strArr, i3, sw0Var, uw0Var, (byte) 1));
                return;
            case 4:
                TLObject tLObject3 = (TLObject) this.c;
                int i4 = this.b;
                bf bfVar = (bf) this.d;
                Context context = (Context) this.e;
                wue wueVar = (wue) this.h;
                cg5 cg5Var = (cg5) this.f;
                if (!(tLObject3 instanceof g8d)) {
                    if (!(tLObject3 instanceof csd)) {
                        bfVar.dismiss();
                        pm.h3(cg5Var);
                        return;
                    }
                    csd csdVar = (csd) tLObject3;
                    gg7.w1(i4).o4(csdVar.users, false);
                    gg7.w1(i4).h4(csdVar.chats, false);
                    vje vjeVar = new vje();
                    d2c d2cVar = new d2c();
                    vjeVar.call = d2cVar;
                    tyb tybVar = csdVar.call;
                    d2cVar.id = tybVar.id;
                    d2cVar.access_hash = tybVar.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(vjeVar, new bv(bfVar, context, i4, vjeVar, wueVar, cg5Var));
                    return;
                }
                g8d g8dVar = (g8d) tLObject3;
                gg7.w1(i4).o4(g8dVar.users, false);
                gg7.w1(i4).h4(g8dVar.chats, false);
                ArrayList A0 = gg7.A0(g8dVar, i4d.class);
                int size = A0.size();
                tyb tybVar2 = null;
                while (i < size) {
                    Object obj = A0.get(i);
                    i++;
                    tybVar2 = ((i4d) obj).call;
                }
                bfVar.dismiss();
                if (tybVar2 != null) {
                    d2c d2cVar2 = new d2c();
                    d2cVar2.id = tybVar2.id;
                    d2cVar2.access_hash = tybVar2.access_hash;
                    la1.t0(context, i4, d2cVar2, tybVar2.invite_link, wueVar, true, true);
                    pm.h3(cg5Var);
                    return;
                }
                return;
            case 5:
                ed2 ed2Var = (ed2) this.c;
                int i5 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                wt0 wt0Var = (wt0) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                HashSet hashSet2 = ed2Var.n;
                ArrayList arrayList2 = ed2Var.e;
                if (ed2Var.G.remove(Integer.valueOf(i5))) {
                    if (tLObject4 != null) {
                        gsd gsdVar = (gsd) tLObject4;
                        gg7.w1(ed2Var.C.a).o4(gsdVar.users, false);
                        gg7.w1(ed2Var.C.a).h4(gsdVar.chats, false);
                        int size2 = gsdVar.participants.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            xyb xybVar = gsdVar.participants.get(i6);
                            long G1 = z77.G1(xybVar.peer);
                            byte b3 = b2;
                            xyb xybVar2 = (xyb) ed2Var.d.f(G1);
                            if (xybVar2 != null) {
                                arrayList2.remove(xybVar2);
                                ed2Var.o(xybVar2, false);
                            }
                            ed2Var.d.k(G1, xybVar);
                            arrayList2.add(xybVar);
                            ed2Var.o(xybVar, true);
                            if (hashSet2.contains(Long.valueOf(G1))) {
                                Long valueOf = Long.valueOf(G1);
                                hashSet2.remove(valueOf);
                                ed2Var.j.remove(valueOf);
                            }
                            i6++;
                            b2 = b3;
                        }
                        byte b4 = b2;
                        if (ed2Var.b.participants_count < ed2Var.d.m()) {
                            ed2Var.b.participants_count = ed2Var.d.m();
                        }
                        ed2Var.B();
                        ws7 f = ws7.f(ed2Var.C.a);
                        Long valueOf2 = Long.valueOf(ed2Var.c);
                        Long valueOf3 = Long.valueOf(ed2Var.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf2;
                        objArr[1] = valueOf3;
                        objArr[b4] = Boolean.FALSE;
                        f.k(ws7.x2, objArr);
                        if (wt0Var != null) {
                            ((VoIPService) wt0Var.c).lambda$createGroupInstance$73(wt0Var.b, (int[]) wt0Var.d, arrayList);
                        } else {
                            ed2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                ud3 ud3Var = (ud3) this.c;
                int[] iArr = (int[]) this.d;
                int i7 = this.b;
                TLMethod tLMethod = (TLMethod) this.e;
                ug ugVar = (ug) this.f;
                int k = sc4.k(ud3Var.a, i7, tLMethod, new sy3(ugVar, (ArrayList) this.h, r8), 0);
                iArr[0] = k;
                if (k == 0) {
                    sc4.e.postRunnable(new rc4(ugVar, (byte) 2), 0L);
                    return;
                }
                return;
            case 7:
                i37 i37Var = (i37) this.c;
                IBinder iBinder = (IBinder) this.d;
                zca zcaVar = (zca) this.e;
                String str = zcaVar.b;
                n17 n17Var = (n17) this.f;
                int i8 = this.b;
                pn5 pn5Var = (pn5) this.h;
                oh2 oh2Var = i37Var.b;
                l07 u = oh2Var.u(iBinder);
                if (u == null || !oh2Var.B(u)) {
                    return;
                }
                try {
                    kn2 c = kn2.c(zcaVar);
                    Object obj2 = c.g;
                    int i9 = c.b;
                    if (!c.a()) {
                        log.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                        i37.W(n17Var, u, i8, new yda(-6));
                        return;
                    }
                    zca zcaVar2 = c.a;
                    if (zcaVar2 != null) {
                        a7i.q(zcaVar2.a == 40010);
                        i37Var.d(pn5Var, i8, null, 40010, new x27(new a37(c), r8));
                        return;
                    }
                    n17Var.t();
                    yl8 yl8Var = n17Var.t;
                    if (i9 == 1) {
                        if (obj2 != null) {
                            z = ((Boolean) obj2).booleanValue();
                        } else if (!yl8Var.s()) {
                            z = true;
                        }
                    }
                    if (z) {
                        i37Var.Q(u, i8);
                    } else if (i9 == 31) {
                        obj2.getClass();
                        i37Var.S(u, i8, 31, new x27(new jk6(new q56((ww6) obj2, b), new u27((byte) 15), (byte) 8), r8));
                    } else {
                        i37Var.S(u, i8, i9, i37.X(new a37(c)));
                    }
                    oh2Var.q(u);
                    return;
                } catch (RuntimeException e2) {
                    log.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                    i37.W(n17Var, u, i8, new yda(-3));
                    return;
                }
            case 8:
                r8d r8dVar = (r8d) this.c;
                String[] strArr2 = (String[]) this.d;
                Context context2 = (Context) this.e;
                int i10 = this.b;
                fw7 fw7Var = (fw7) this.f;
                e eVar = (e) this.h;
                if (r8dVar.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    fw7Var.run();
                    return;
                } else {
                    gw7.c(context2, i10, r8dVar.match_codes, r8dVar.domain, new i75(strArr2, fw7Var, b), true, new ud((byte) 10), eVar.getResourceProvider());
                    return;
                }
            case 9:
                TLObject tLObject5 = (TLObject) this.c;
                int i11 = this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.d;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.e;
                ft1 ft1Var = (ft1) this.f;
                fo5 fo5Var = (fo5) this.h;
                if (tLObject5 instanceof jsd) {
                    jsd jsdVar = (jsd) tLObject5;
                    gg7.w1(i11).o4(jsdVar.users, false);
                    s8d b22 = gg7.w1(i11).b2(Long.valueOf(zhf.h(i11).n));
                    TLRPC.Photo photo = jsdVar.photo;
                    if (!(photo instanceof TLRPC.TL_photo) || b22 == null) {
                        return;
                    }
                    TLRPC.PhotoSize y = le4.y(photo.sizes, 100, false, null, false);
                    TLRPC.PhotoSize y2 = le4.y(jsdVar.photo.sizes, 1000, false, null, false);
                    if (y != null && photoSize != null && photoSize.location != null) {
                        le4.I(i11);
                        File M = le4.M(y, null, true, true);
                        le4.I(i11);
                        le4.M(photoSize.location, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(photoSize.location.volume_id);
                        sb.append("_");
                        String l = loa.l(sb, photoSize.location.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.l(i11, 1, b22));
                    }
                    if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                        le4.I(i11);
                        File M2 = le4.M(y2, null, true, true);
                        le4.I(i11);
                        le4.M(photoSize2.location, null, true, true).renameTo(M2);
                    }
                    ze8.a(jsdVar.photo, b22, false);
                    zhf.h(i11).v(b22);
                    zhf.h(i11).u(true);
                    ft1Var.run();
                    j41.b0(fo5Var.getLastFragment()).V(Collections.singletonList(b22), pm.X2(rf6.M0(2131754172, null)), pm.S2(rf6.M0(2131754173, null), -1, 0, new uh7(i11, (Object) fo5Var, (byte) 8), null), null).j();
                    return;
                }
                return;
            case 10:
                do8 do8Var = (do8) this.c;
                Integer[] numArr = (Integer[]) this.d;
                int i12 = this.b;
                TLObject tLObject6 = (TLObject) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                uoc uocVar = (uoc) this.h;
                zn8 zn8Var = do8Var.l1;
                ArrayList arrayList4 = do8Var.v1;
                xn8 xn8Var = do8Var.k1;
                ArrayList arrayList5 = do8Var.y1;
                arrayList5.remove(numArr[i12]);
                if (tLObject6 == null) {
                    do8Var.dismiss();
                    return;
                }
                rpd rpdVar = (rpd) tLObject6;
                gg7.w1(do8Var.a).o4(rpdVar.users, false);
                if (!rpdVar.votes.isEmpty()) {
                    arrayList3.add(new co8(rpdVar, uocVar.option));
                }
                if (arrayList5.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i13 = 0;
                    boolean z2 = false;
                    while (i13 < size3) {
                        co8 co8Var = (co8) arrayList3.get(i13);
                        int size4 = arrayList4.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 < size4) {
                                co8 co8Var2 = (co8) arrayList4.get(i14);
                                if (Arrays.equals(co8Var.d, co8Var2.d)) {
                                    co8Var2.c = co8Var.c;
                                    if (co8Var2.a == co8Var.a) {
                                        z2 = z2;
                                        break;
                                    }
                                    z2 = true;
                                    co8Var2.a = co8Var.a;
                                    co8Var2.b = co8Var.b;
                                } else {
                                    i14++;
                                }
                            }
                        }
                        i13++;
                        z2 = z2;
                    }
                    do8Var.E1 = false;
                    if (xn8Var != null) {
                        if (do8Var.C0 != 0 || do8Var.J != null || z2) {
                            if (z2) {
                                do8Var.A0();
                            }
                            zn8Var.X(false);
                            return;
                        }
                        int childCount = xn8Var.getChildCount();
                        ArrayList arrayList6 = new ArrayList();
                        for (int i15 = 0; i15 < childCount; i15++) {
                            View childAt = xn8Var.getChildAt(i15);
                            if (childAt instanceof PollVotesAlert$UserCell) {
                                View I = xn8Var.I(childAt);
                                rc9 W = I == null ? null : xn8Var.W(I);
                                if (W != null) {
                                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                    pollVotesAlert$UserCell.H = arrayList6;
                                    pollVotesAlert$UserCell.setEnabled(true);
                                    zn8Var.y(W);
                                    pollVotesAlert$UserCell.H = null;
                                }
                            }
                        }
                        if (!arrayList6.isEmpty()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(arrayList6);
                            animatorSet.setDuration(180L);
                            animatorSet.start();
                        }
                        do8Var.E1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 11:
                zj0 zj0Var = (zj0) this.c;
                e eVar2 = (e) this.d;
                List<Purchase> list = (List) this.e;
                int i16 = this.b;
                ctg ctgVar = (ctg) this.f;
                br8 br8Var = (br8) this.h;
                if (zj0Var.a == 0) {
                    rh0 rh0Var = new rh0(eVar2, (byte) 6);
                    if (list != null && !list.isEmpty() && !zhf.h(i16).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                nge ngeVar = new nge();
                                nub nubVar = new nub();
                                ngeVar.receipt = nubVar;
                                nubVar.data = purchase.a;
                                m7c m7cVar = new m7c();
                                m7cVar.restore = true;
                                if (ctgVar != null) {
                                    m7cVar.upgrade = true;
                                }
                                ngeVar.purpose = m7cVar;
                                ConnectionsManager.getInstance(i16).sendRequest(ngeVar, new xi(i16, rh0Var, eVar2, ngeVar), 66);
                                return;
                            }
                        }
                    }
                    wj0.h().c("telegram_premium", new lx(rh0Var, (byte) 12));
                    pge pgeVar = new pge();
                    m7c m7cVar2 = new m7c();
                    if (ctgVar != null) {
                        m7cVar2.upgrade = true;
                    }
                    pgeVar.purpose = m7cVar2;
                    ConnectionsManager.getInstance(i16).sendRequest(pgeVar, new bv(eVar2, m7cVar2, br8Var, ctgVar, i16, pgeVar));
                    return;
                }
                return;
            case 12:
                k61 k61Var = (k61) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                sy0[] sy0VarArr = (sy0[]) this.e;
                wue wueVar2 = (wue) this.h;
                final int i17 = this.b;
                m7e m7eVar = (m7e) this.f;
                k61Var.setLoading(false);
                if (!(tLObject7 instanceof bsb)) {
                    new j41(sy0VarArr[0].H, wueVar2).t(rf6.M0(2131748549, null), null).k(false);
                    return;
                }
                bsb bsbVar = (bsb) tLObject7;
                gyc gycVar = bsbVar.subscription_pricing;
                if (gycVar == null) {
                    new j41(sy0VarArr[0].H, wueVar2).t(rf6.M0(2131743292, null), null).k(false);
                    return;
                } else {
                    final long j = gycVar.amount;
                    l0b.v(i17, false).i0(m7eVar.hash, bsbVar, new rjf() { // from class: n0b
                        @Override // rjf
                        public final void a(Object obj3, Object obj4) {
                            Long l2 = (Long) obj4;
                            if (!"paid".equals((String) obj3) || l2.longValue() == 0) {
                                return;
                            }
                            pm.h3(new gy1((Object) l2, i17, j, (byte) 7));
                        }
                    });
                    return;
                }
            case 13:
                ((tab) this.c).c((TLObject) this.d, this.e, (ArrayList) this.f, (boolean[]) this.h, this.b);
                return;
            case 14:
                ecf ecfVar = (ecf) this.c;
                boolean[] zArr = (boolean[]) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                HashSet hashSet3 = (HashSet) this.f;
                int i18 = this.b;
                ft6 ft6Var = (ft6) this.h;
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                synchronized (ecfVar) {
                    hashSet3.remove(Integer.valueOf(i18));
                }
                ft6Var.run();
                return;
            default:
                q75 q75Var = (q75) this.c;
                jt4 jt4Var = (jt4) this.d;
                int i19 = this.b;
                String str2 = (String) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                ul0 ul0Var = (ul0) this.h;
                if (!q75Var.i || jt4Var.L) {
                    r8 = bjf.f(i19, str2) == null ? (byte) 0 : (byte) 1;
                    if (r8 == 0 && !jt4Var.L && !q75Var.g && q75Var.m == null) {
                        q75Var.f();
                        return;
                    }
                    q75Var.d.remove(runnableArr2[0]);
                    if (r8 == 0 || jt4Var.L) {
                        return;
                    }
                    ul0Var.run();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rg(tab tabVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = tabVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ rg(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ rg(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ rg(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ rg(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ rg(TLObject tLObject, int i, bf bfVar, Context context, wue wueVar, cg5 cg5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = bfVar;
        this.e = context;
        this.h = wueVar;
        this.f = cg5Var;
    }
}
