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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ug(e61 e61Var, TLObject tLObject, ny0[] ny0VarArr, ave aveVar, int i, r7e r7eVar) {
        this.a = (byte) 12;
        this.c = e61Var;
        this.d = tLObject;
        this.e = ny0VarArr;
        this.h = aveVar;
        this.b = i;
        this.f = r7eVar;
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
                new m1a((Activity) this.c, (jlb) this.d, (w8d) this.e, new ze(this.b, (yf7) this.f, b2), (ave) this.h).show();
                return;
            case 1:
                ik5 ik5Var = (ik5) this.c;
                hy hyVar = (hy) this.d;
                bvb bvbVar = (bvb) this.e;
                TLObject tLObject = (TLObject) this.f;
                int i2 = this.b;
                ov ovVar = (ov) this.h;
                ik5Var.r = false;
                if (hyVar.e.isEmpty()) {
                    return;
                }
                if (bvbVar != null) {
                    ovVar.a(4, false);
                    return;
                }
                mid midVar = (mid) tLObject;
                if (midVar.chats.isEmpty()) {
                    ovVar.a(4, false);
                    return;
                }
                rd7.w1(i2).o4(midVar.users, false);
                rd7.w1(i2).h4(midVar.chats, false);
                hg7.c0(i2).s1(midVar.users, midVar.chats, false, true);
                jlb jlbVar = midVar.chats.get(0);
                ik5Var.n = jlbVar;
                if (!jlbVar.left || jlbVar.kicked) {
                    ovVar.a(4, false);
                    return;
                } else {
                    ovVar.a(0, false);
                    return;
                }
            case 2:
                ((pf0) this.c).e((Runnable[]) this.d, (Bitmap) this.e, (dt5) this.f, this.b, (i2h[]) this.h);
                return;
            case 3:
                sw0 sw0Var = (sw0) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i3 = this.b;
                ow0 ow0Var = (ow0) this.e;
                qw0 qw0Var = (qw0) this.f;
                bvb bvbVar2 = (bvb) this.h;
                if (dja.b(xfb.b, tLObject2)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        sw0.t(i3, ow0Var, qw0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                if (bvbVar2 != null) {
                    sw0Var.Y(bvbVar2.text);
                    return;
                }
                String[] strArr = {"cancelled"};
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sw0Var.getContext());
                alertDialog$Builder.a.V = md6.M0(2131752841, null);
                alertDialog$Builder.a.X = md6.M0(2131752842, null);
                alertDialog$Builder.j(md6.M0(2131752852, null), new n(sw0Var, strArr, (byte) 25));
                alertDialog$Builder.g(md6.M0(2131752847, null), new gn0((byte) 9));
                sw0Var.W(3, alertDialog$Builder.a, new iv0(strArr, i3, ow0Var, qw0Var, (byte) 1));
                return;
            case 4:
                TLObject tLObject3 = (TLObject) this.c;
                int i4 = this.b;
                bf bfVar = (bf) this.d;
                Context context = (Context) this.e;
                ave aveVar = (ave) this.h;
                ge5 ge5Var = (ge5) this.f;
                if (!(tLObject3 instanceof k8d)) {
                    if (!(tLObject3 instanceof hsd)) {
                        bfVar.dismiss();
                        pm.h3(ge5Var);
                        return;
                    }
                    hsd hsdVar = (hsd) tLObject3;
                    rd7.w1(i4).o4(hsdVar.users, false);
                    rd7.w1(i4).h4(hsdVar.chats, false);
                    dke dkeVar = new dke();
                    k0c k0cVar = new k0c();
                    dkeVar.call = k0cVar;
                    lwb lwbVar = hsdVar.call;
                    k0cVar.id = lwbVar.id;
                    k0cVar.access_hash = lwbVar.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(dkeVar, new bv(bfVar, context, i4, dkeVar, aveVar, ge5Var));
                    return;
                }
                k8d k8dVar = (k8d) tLObject3;
                rd7.w1(i4).o4(k8dVar.users, false);
                rd7.w1(i4).h4(k8dVar.chats, false);
                ArrayList A0 = rd7.A0(k8dVar, m4d.class);
                int size = A0.size();
                lwb lwbVar2 = null;
                while (i < size) {
                    Object obj = A0.get(i);
                    i++;
                    lwbVar2 = ((m4d) obj).call;
                }
                bfVar.dismiss();
                if (lwbVar2 != null) {
                    k0c k0cVar2 = new k0c();
                    k0cVar2.id = lwbVar2.id;
                    k0cVar2.access_hash = lwbVar2.access_hash;
                    fa1.u0(context, i4, k0cVar2, lwbVar2.invite_link, aveVar, true, true);
                    pm.h3(ge5Var);
                    return;
                }
                return;
            case 5:
                jc2 jc2Var = (jc2) this.c;
                int i5 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                tt0 tt0Var = (tt0) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                HashSet hashSet2 = jc2Var.n;
                ArrayList arrayList2 = jc2Var.e;
                if (jc2Var.G.remove(Integer.valueOf(i5))) {
                    if (tLObject4 != null) {
                        msd msdVar = (msd) tLObject4;
                        rd7.w1(jc2Var.C.a).o4(msdVar.users, false);
                        rd7.w1(jc2Var.C.a).h4(msdVar.chats, false);
                        int size2 = msdVar.participants.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            pwb pwbVar = msdVar.participants.get(i6);
                            long G1 = n57.G1(pwbVar.peer);
                            byte b3 = b2;
                            pwb pwbVar2 = (pwb) jc2Var.d.f(G1);
                            if (pwbVar2 != null) {
                                arrayList2.remove(pwbVar2);
                                jc2Var.o(pwbVar2, false);
                            }
                            jc2Var.d.k(G1, pwbVar);
                            arrayList2.add(pwbVar);
                            jc2Var.o(pwbVar, true);
                            if (hashSet2.contains(Long.valueOf(G1))) {
                                Long valueOf = Long.valueOf(G1);
                                hashSet2.remove(valueOf);
                                jc2Var.j.remove(valueOf);
                            }
                            i6++;
                            b2 = b3;
                        }
                        byte b4 = b2;
                        if (jc2Var.b.participants_count < jc2Var.d.m()) {
                            jc2Var.b.participants_count = jc2Var.d.m();
                        }
                        jc2Var.B();
                        jq7 f = jq7.f(jc2Var.C.a);
                        Long valueOf2 = Long.valueOf(jc2Var.c);
                        Long valueOf3 = Long.valueOf(jc2Var.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf2;
                        objArr[1] = valueOf3;
                        objArr[b4] = Boolean.FALSE;
                        f.k(jq7.x2, objArr);
                        if (tt0Var != null) {
                            ((VoIPService) tt0Var.c).lambda$createGroupInstance$73(tt0Var.b, (int[]) tt0Var.d, arrayList);
                        } else {
                            jc2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                za4 za4Var = (za4) this.c;
                int[] iArr = (int[]) this.d;
                int i7 = this.b;
                TLMethod tLMethod = (TLMethod) this.e;
                xg xgVar = (xg) this.f;
                int k = ab4.k(za4Var.b, i7, tLMethod, new fx3(xgVar, (ArrayList) this.h, r8), 0);
                iArr[0] = k;
                if (k == 0) {
                    ab4.e.postRunnable(new ya4(xgVar, (byte) 2), 0L);
                    return;
                }
                return;
            case 7:
                a17 a17Var = (a17) this.c;
                IBinder iBinder = (IBinder) this.d;
                m8a m8aVar = (m8a) this.e;
                String str = m8aVar.b;
                gz6 gz6Var = (gz6) this.f;
                int i8 = this.b;
                rl5 rl5Var = (rl5) this.h;
                qg2 qg2Var = a17Var.b;
                ey6 t = qg2Var.t(iBinder);
                if (t == null || !qg2Var.A(t)) {
                    return;
                }
                try {
                    om2 c = om2.c(m8aVar);
                    Object obj2 = c.g;
                    int i9 = c.b;
                    if (!c.a()) {
                        dog.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                        a17.W(gz6Var, t, i8, new l9a(-6));
                        return;
                    }
                    m8a m8aVar2 = c.a;
                    if (m8aVar2 != null) {
                        d7i.q(m8aVar2.a == 40010);
                        a17Var.d(rl5Var, i8, null, 40010, new p07(new s07(c), r8));
                        return;
                    }
                    gz6Var.t();
                    ej8 ej8Var = gz6Var.t;
                    if (i9 == 1) {
                        if (obj2 != null) {
                            z = ((Boolean) obj2).booleanValue();
                        } else if (!ej8Var.s()) {
                            z = true;
                        }
                    }
                    if (z) {
                        a17Var.Q(t, i8);
                    } else if (i9 == 31) {
                        obj2.getClass();
                        a17Var.S(t, i8, 31, new p07(new fi6(new l36((pu6) obj2, b), new m07((byte) 15), (byte) 8), r8));
                    } else {
                        a17Var.S(t, i8, i9, a17.X(new s07(c)));
                    }
                    qg2Var.p(t);
                    return;
                } catch (RuntimeException e2) {
                    dog.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                    a17.W(gz6Var, t, i8, new l9a(-3));
                    return;
                }
            case 8:
                v8d v8dVar = (v8d) this.c;
                String[] strArr2 = (String[]) this.d;
                Context context2 = (Context) this.e;
                int i10 = this.b;
                qt7 qt7Var = (qt7) this.f;
                e eVar = (e) this.h;
                if (v8dVar.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    qt7Var.run();
                    return;
                } else {
                    q5i.c(context2, i10, v8dVar.match_codes, v8dVar.domain, new m55(strArr2, qt7Var, b), true, new ud((byte) 10), eVar.getResourceProvider());
                    return;
                }
            case 9:
                TLObject tLObject5 = (TLObject) this.c;
                int i11 = this.b;
                qnc qncVar = (qnc) this.d;
                qnc qncVar2 = (qnc) this.e;
                ws1 ws1Var = (ws1) this.f;
                hm5 hm5Var = (hm5) this.h;
                if (tLObject5 instanceof psd) {
                    psd psdVar = (psd) tLObject5;
                    rd7.w1(i11).o4(psdVar.users, false);
                    w8d b22 = rd7.w1(i11).b2(Long.valueOf(yhf.h(i11).n));
                    TLRPC.Photo photo = psdVar.photo;
                    if (!(photo instanceof TLRPC.TL_photo) || b22 == null) {
                        return;
                    }
                    qnc y = sc4.y(photo.sizes, 100, false, null, false);
                    qnc y2 = sc4.y(psdVar.photo.sizes, 1000, false, null, false);
                    if (y != null && qncVar != null && qncVar.location != null) {
                        sc4.I(i11);
                        File M = sc4.M(y, null, true, true);
                        sc4.I(i11);
                        sc4.M(qncVar.location, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(qncVar.location.volume_id);
                        sb.append("_");
                        String k2 = dja.k(sb, qncVar.location.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        uo5.z().P(k2, dja.k(sb2, y.location.local_id, "@50_50"), vo5.l(i11, 1, b22));
                    }
                    if (y2 != null && qncVar2 != null && qncVar2.location != null) {
                        sc4.I(i11);
                        File M2 = sc4.M(y2, null, true, true);
                        sc4.I(i11);
                        sc4.M(qncVar2.location, null, true, true).renameTo(M2);
                    }
                    gc8.a(psdVar.photo, b22, false);
                    yhf.h(i11).v(b22);
                    yhf.h(i11).u(true);
                    ws1Var.run();
                    d41.b0(hm5Var.getLastFragment()).V(Collections.singletonList(b22), pm.X2(md6.M0(2131754172, null)), pm.S2(md6.M0(2131754173, null), -1, 0, new ff7(i11, (Object) hm5Var, (byte) 8), null), null).j();
                    return;
                }
                return;
            case 10:
                el8 el8Var = (el8) this.c;
                Integer[] numArr = (Integer[]) this.d;
                int i12 = this.b;
                TLObject tLObject6 = (TLObject) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                coc cocVar = (coc) this.h;
                al8 al8Var = el8Var.l1;
                ArrayList arrayList4 = el8Var.v1;
                xk8 xk8Var = el8Var.k1;
                ArrayList arrayList5 = el8Var.y1;
                arrayList5.remove(numArr[i12]);
                if (tLObject6 == null) {
                    el8Var.dismiss();
                    return;
                }
                wpd wpdVar = (wpd) tLObject6;
                rd7.w1(el8Var.a).o4(wpdVar.users, false);
                if (!wpdVar.votes.isEmpty()) {
                    arrayList3.add(new dl8(wpdVar, cocVar.option));
                }
                if (arrayList5.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i13 = 0;
                    boolean z2 = false;
                    while (i13 < size3) {
                        dl8 dl8Var = (dl8) arrayList3.get(i13);
                        int size4 = arrayList4.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 < size4) {
                                dl8 dl8Var2 = (dl8) arrayList4.get(i14);
                                if (Arrays.equals(dl8Var.d, dl8Var2.d)) {
                                    dl8Var2.c = dl8Var.c;
                                    if (dl8Var2.a == dl8Var.a) {
                                        z2 = z2;
                                        break;
                                    }
                                    z2 = true;
                                    dl8Var2.a = dl8Var.a;
                                    dl8Var2.b = dl8Var.b;
                                } else {
                                    i14++;
                                }
                            }
                        }
                        i13++;
                        z2 = z2;
                    }
                    el8Var.E1 = false;
                    if (xk8Var != null) {
                        if (el8Var.C0 != 0 || el8Var.J != null || z2) {
                            if (z2) {
                                el8Var.B0();
                            }
                            al8Var.X(false);
                            return;
                        }
                        int childCount = xk8Var.getChildCount();
                        ArrayList arrayList6 = new ArrayList();
                        for (int i15 = 0; i15 < childCount; i15++) {
                            View childAt = xk8Var.getChildAt(i15);
                            if (childAt instanceof PollVotesAlert$UserCell) {
                                View I = xk8Var.I(childAt);
                                z89 W = I == null ? null : xk8Var.W(I);
                                if (W != null) {
                                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                    pollVotesAlert$UserCell.H = arrayList6;
                                    pollVotesAlert$UserCell.setEnabled(true);
                                    al8Var.y(W);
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
                        el8Var.E1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 11:
                yj0 yj0Var = (yj0) this.c;
                e eVar2 = (e) this.d;
                List<Purchase> list = (List) this.e;
                int i16 = this.b;
                vsg vsgVar = (vsg) this.f;
                ao8 ao8Var = (ao8) this.h;
                if (yj0Var.a == 0) {
                    qh0 qh0Var = new qh0(eVar2, (byte) 6);
                    if (list != null && !list.isEmpty() && !yhf.h(i16).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                vge vgeVar = new vge();
                                vpb vpbVar = new vpb();
                                vgeVar.receipt = vpbVar;
                                vpbVar.data = purchase.a;
                                w5c w5cVar = new w5c();
                                w5cVar.restore = true;
                                if (vsgVar != null) {
                                    w5cVar.upgrade = true;
                                }
                                vgeVar.purpose = w5cVar;
                                ConnectionsManager.getInstance(i16).sendRequest(vgeVar, new wi(i16, qh0Var, eVar2, vgeVar), 66);
                                return;
                            }
                        }
                    }
                    vj0.h().c("telegram_premium", new lx(qh0Var, (byte) 12));
                    xge xgeVar = new xge();
                    w5c w5cVar2 = new w5c();
                    if (vsgVar != null) {
                        w5cVar2.upgrade = true;
                    }
                    xgeVar.purpose = w5cVar2;
                    ConnectionsManager.getInstance(i16).sendRequest(xgeVar, new bv(eVar2, w5cVar2, ao8Var, vsgVar, i16, xgeVar));
                    return;
                }
                return;
            case 12:
                e61 e61Var = (e61) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                ny0[] ny0VarArr = (ny0[]) this.e;
                ave aveVar2 = (ave) this.h;
                final int i17 = this.b;
                r7e r7eVar = (r7e) this.f;
                e61Var.setLoading(false);
                if (!(tLObject7 instanceof hnb)) {
                    new d41(ny0VarArr[0].H, aveVar2).t(md6.M0(2131748549, null), null).k(false);
                    return;
                }
                hnb hnbVar = (hnb) tLObject7;
                jyc jycVar = hnbVar.subscription_pricing;
                if (jycVar == null) {
                    new d41(ny0VarArr[0].H, aveVar2).t(md6.M0(2131743230, null), null).k(false);
                    return;
                } else {
                    final long j = jycVar.amount;
                    nva.v(i17, false).i0(r7eVar.hash, hnbVar, new qjf() { // from class: pva
                        @Override // qjf
                        public final void a(Object obj3, Object obj4) {
                            Long l = (Long) obj4;
                            if (!"paid".equals((String) obj3) || l.longValue() == 0) {
                                return;
                            }
                            pm.h3(new tx1((Object) l, i17, j, (byte) 7));
                        }
                    });
                    return;
                }
            case 13:
                ((m5b) this.c).c((TLObject) this.d, this.e, (ArrayList) this.f, (boolean[]) this.h, this.b);
                return;
            case 14:
                fcf fcfVar = (fcf) this.c;
                boolean[] zArr = (boolean[]) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                HashSet hashSet3 = (HashSet) this.f;
                int i18 = this.b;
                ar6 ar6Var = (ar6) this.h;
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                synchronized (fcfVar) {
                    hashSet3.remove(Integer.valueOf(i18));
                }
                ar6Var.run();
                return;
            default:
                u55 u55Var = (u55) this.c;
                pr4 pr4Var = (pr4) this.d;
                int i19 = this.b;
                String str2 = (String) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                rl0 rl0Var = (rl0) this.h;
                if (!u55Var.i || pr4Var.L) {
                    r8 = ajf.f(i19, str2) == null ? (byte) 0 : (byte) 1;
                    if (r8 == 0 && !pr4Var.L && !u55Var.g && u55Var.m == null) {
                        u55Var.f();
                        return;
                    }
                    u55Var.d.remove(runnableArr2[0]);
                    if (r8 == 0 || pr4Var.L) {
                        return;
                    }
                    rl0Var.run();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ug(m5b m5bVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = m5bVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ ug(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ ug(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ ug(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ ug(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ ug(TLObject tLObject, int i, bf bfVar, Context context, ave aveVar, ge5 ge5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = bfVar;
        this.e = context;
        this.h = aveVar;
        this.f = ge5Var;
    }
}
