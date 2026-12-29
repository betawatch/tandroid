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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pg(w61 w61Var, TLObject tLObject, dz0[] dz0VarArr, ule uleVar, int i, lyd lydVar) {
        this.a = (byte) 12;
        this.c = w61Var;
        this.d = tLObject;
        this.e = dz0VarArr;
        this.h = uleVar;
        this.b = i;
        this.f = lydVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0233, code lost:
    
        if (r14.b.size() != r4.b.size()) goto L86;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 9;
        byte b2 = 2;
        int i = 0;
        r6 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                new yba((Activity) this.c, (bxb) this.d, (k2d) this.e, new xe(this.b, (tm7) this.f, b2), (ule) this.h).show();
                return;
            case 1:
                mp5 mp5Var = (mp5) this.c;
                my myVar = (my) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                int i2 = this.b;
                nv nvVar = (nv) this.h;
                mp5Var.r = false;
                if (myVar.e.isEmpty()) {
                    return;
                }
                if (tL_error != null) {
                    nvVar.a(4, false);
                    return;
                }
                fad fadVar = (fad) tLObject;
                if (fadVar.chats.isEmpty()) {
                    nvVar.a(4, false);
                    return;
                }
                mk7.w1(i2).o4(fadVar.users, false);
                mk7.w1(i2).h4(fadVar.chats, false);
                cn7.c0(i2).s1(fadVar.users, fadVar.chats, false, true);
                bxb bxbVar = fadVar.chats.get(0);
                mp5Var.n = bxbVar;
                if (!bxbVar.left || bxbVar.kicked) {
                    nvVar.a(4, false);
                    return;
                } else {
                    nvVar.a(0, false);
                    return;
                }
            case 2:
                ((wf0) this.c).e((Runnable[]) this.d, (Bitmap) this.e, (my5) this.f, this.b, (uug[]) this.h);
                return;
            case 3:
                hx0 hx0Var = (hx0) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i3 = this.b;
                dx0 dx0Var = (dx0) this.e;
                fx0 fx0Var = (fx0) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                if (mob.d(psb.b, tLObject2)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        hx0.t(i3, dx0Var, fx0Var, "write_access_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                if (tL_error2 != null) {
                    hx0Var.Y(tL_error2.text);
                    return;
                }
                String[] strArr = {"cancelled"};
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hx0Var.getContext());
                alertDialog$Builder.a.V = fj6.M0(2131752841, null);
                alertDialog$Builder.a.X = fj6.M0(2131752842, null);
                alertDialog$Builder.j(fj6.M0(2131752852, null), new n(hx0Var, strArr, (byte) 25));
                alertDialog$Builder.g(fj6.M0(2131752847, null), new pn0((byte) 9));
                hx0Var.W(3, alertDialog$Builder.a, new xv0(strArr, i3, dx0Var, fx0Var, (byte) 1));
                return;
            case 4:
                TLObject tLObject3 = (TLObject) this.c;
                int i4 = this.b;
                ze zeVar = (ze) this.d;
                Context context = (Context) this.e;
                ule uleVar = (ule) this.h;
                bj5 bj5Var = (bj5) this.f;
                if (!(tLObject3 instanceof y1d)) {
                    if (!(tLObject3 instanceof ijd)) {
                        zeVar.dismiss();
                        nm.h3(bj5Var);
                        return;
                    }
                    ijd ijdVar = (ijd) tLObject3;
                    mk7.w1(i4).o4(ijdVar.users, false);
                    mk7.w1(i4).h4(ijdVar.chats, false);
                    uae uaeVar = new uae();
                    z6c z6cVar = new z6c();
                    uaeVar.call = z6cVar;
                    r3c r3cVar = ijdVar.call;
                    z6cVar.id = r3cVar.id;
                    z6cVar.access_hash = r3cVar.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(uaeVar, new av(zeVar, context, i4, uaeVar, uleVar, bj5Var));
                    return;
                }
                y1d y1dVar = (y1d) tLObject3;
                mk7.w1(i4).o4(y1dVar.users, false);
                mk7.w1(i4).h4(y1dVar.chats, false);
                ArrayList A0 = mk7.A0(y1dVar, ayc.class);
                int size = A0.size();
                r3c r3cVar2 = null;
                while (i < size) {
                    Object obj = A0.get(i);
                    i++;
                    r3cVar2 = ((ayc) obj).call;
                }
                zeVar.dismiss();
                if (r3cVar2 != null) {
                    z6c z6cVar2 = new z6c();
                    z6cVar2.id = r3cVar2.id;
                    z6cVar2.access_hash = r3cVar2.access_hash;
                    ab1.u0(context, i4, z6cVar2, r3cVar2.invite_link, uleVar, true, true);
                    nm.h3(bj5Var);
                    return;
                }
                return;
            case 5:
                oe2 oe2Var = (oe2) this.c;
                int i5 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                hu0 hu0Var = (hu0) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                HashSet hashSet2 = oe2Var.n;
                ArrayList arrayList2 = oe2Var.e;
                if (oe2Var.G.remove(Integer.valueOf(i5))) {
                    if (tLObject4 != null) {
                        mjd mjdVar = (mjd) tLObject4;
                        mk7.w1(oe2Var.C.a).o4(mjdVar.users, false);
                        mk7.w1(oe2Var.C.a).h4(mjdVar.chats, false);
                        int size2 = mjdVar.participants.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            u3c u3cVar = mjdVar.participants.get(i6);
                            long G1 = dc7.G1(u3cVar.peer);
                            byte b3 = b2;
                            u3c u3cVar2 = (u3c) oe2Var.d.f(G1);
                            if (u3cVar2 != null) {
                                arrayList2.remove(u3cVar2);
                                oe2Var.o(u3cVar2, false);
                            }
                            oe2Var.d.k(G1, u3cVar);
                            arrayList2.add(u3cVar);
                            oe2Var.o(u3cVar, true);
                            if (hashSet2.contains(Long.valueOf(G1))) {
                                Long valueOf = Long.valueOf(G1);
                                hashSet2.remove(valueOf);
                                oe2Var.j.remove(valueOf);
                            }
                            i6++;
                            b2 = b3;
                        }
                        byte b4 = b2;
                        if (oe2Var.b.participants_count < oe2Var.d.m()) {
                            oe2Var.b.participants_count = oe2Var.d.m();
                        }
                        oe2Var.B();
                        ex7 f = ex7.f(oe2Var.C.a);
                        Long valueOf2 = Long.valueOf(oe2Var.c);
                        Long valueOf3 = Long.valueOf(oe2Var.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf2;
                        objArr[1] = valueOf3;
                        objArr[b4] = Boolean.FALSE;
                        f.k(ex7.x2, objArr);
                        if (hu0Var != null) {
                            ((VoIPService) hu0Var.c).lambda$createGroupInstance$73(hu0Var.b, (int[]) hu0Var.d, arrayList);
                        } else {
                            oe2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    return;
                }
                return;
            case 6:
                te4 te4Var = (te4) this.c;
                int[] iArr = (int[]) this.d;
                int i7 = this.b;
                TLMethod tLMethod = (TLMethod) this.e;
                tg tgVar = (tg) this.f;
                int k = ve4.k(te4Var.a, i7, tLMethod, new j04(tgVar, (ArrayList) this.h, r7), 0);
                iArr[0] = k;
                if (k == 0) {
                    ve4.e.postRunnable(new se4(tgVar, (byte) 2), 0L);
                    return;
                }
                return;
            case 7:
                f77 f77Var = (f77) this.c;
                IBinder iBinder = (IBinder) this.d;
                hja hjaVar = (hja) this.e;
                String str = hjaVar.b;
                l57 l57Var = (l57) this.f;
                int i8 = this.b;
                vq5 vq5Var = (vq5) this.h;
                cl2 cl2Var = f77Var.b;
                j47 u = cl2Var.u(iBinder);
                if (u == null || !cl2Var.B(u)) {
                    return;
                }
                try {
                    yo2 c = yo2.c(hjaVar);
                    Object obj2 = c.g;
                    int i9 = c.b;
                    if (!c.a()) {
                        tgg.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                        f77.W(l57Var, u, i8, new gka(-6));
                        return;
                    }
                    hja hjaVar2 = c.a;
                    if (hjaVar2 != null) {
                        wyh.q(hjaVar2.a == 40010);
                        f77Var.d(vq5Var, i8, null, 40010, new u67(new x67(c), r7));
                        return;
                    }
                    l57Var.t();
                    sq8 sq8Var = l57Var.t;
                    if (i9 == 1) {
                        if (obj2 != null) {
                            z = ((Boolean) obj2).booleanValue();
                        } else if (!sq8Var.s()) {
                            z = true;
                        }
                    }
                    if (z) {
                        f77Var.Q(u, i8);
                    } else if (i9 == 31) {
                        obj2.getClass();
                        f77Var.S(u, i8, 31, new u67(new ao6(new b96((u07) obj2, (byte) 15), new r67((byte) 15), b), r7));
                    } else {
                        f77Var.S(u, i8, i9, f77.X(new x67(c)));
                    }
                    cl2Var.q(u);
                    return;
                } catch (RuntimeException e2) {
                    tgg.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                    f77.W(l57Var, u, i8, new gka(-3));
                    return;
                }
            case 8:
                j2d j2dVar = (j2d) this.c;
                String[] strArr2 = (String[]) this.d;
                Context context2 = (Context) this.e;
                int i10 = this.b;
                m08 m08Var = (m08) this.f;
                e eVar = (e) this.h;
                if (j2dVar.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    m08Var.run();
                    return;
                } else {
                    n08.c(context2, i10, j2dVar.match_codes, j2dVar.domain, new ca5((Object) strArr2, (Object) m08Var, (byte) 16), true, new sd((byte) 10), eVar.getResourceProvider());
                    return;
                }
            case 9:
                TLObject tLObject5 = (TLObject) this.c;
                int i11 = this.b;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.d;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.e;
                du1 du1Var = (du1) this.f;
                lr5 lr5Var = (lr5) this.h;
                if (tLObject5 instanceof pjd) {
                    pjd pjdVar = (pjd) tLObject5;
                    mk7.w1(i11).o4(pjdVar.users, false);
                    k2d b22 = mk7.w1(i11).b2(Long.valueOf(t9f.h(i11).n));
                    TLRPC.Photo photo = pjdVar.photo;
                    if (!(photo instanceof TLRPC.TL_photo) || b22 == null) {
                        return;
                    }
                    TLRPC.PhotoSize y = pg4.y(photo.sizes, 100, false, null, false);
                    TLRPC.PhotoSize y2 = pg4.y(pjdVar.photo.sizes, 1000, false, null, false);
                    if (y != null && photoSize != null && photoSize.location != null) {
                        pg4.I(i11);
                        File M = pg4.M(y, null, true, true);
                        pg4.I(i11);
                        pg4.M(photoSize.location, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(photoSize.location.volume_id);
                        sb.append("_");
                        String k2 = mob.k(sb, photoSize.location.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        zt5.z().P(k2, mob.k(sb2, y.location.local_id, "@50_50"), au5.l(i11, 1, b22));
                    }
                    if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                        pg4.I(i11);
                        File M2 = pg4.M(y2, null, true, true);
                        pg4.I(i11);
                        pg4.M(photoSize2.location, null, true, true).renameTo(M2);
                    }
                    uj8.a(pjdVar.photo, b22, false);
                    t9f.h(i11).v(b22);
                    t9f.h(i11).u(true);
                    du1Var.run();
                    v41.b0(lr5Var.getLastFragment()).V(Collections.singletonList(b22), nm.X2(fj6.M0(2131754172, null)), nm.S2(fj6.M0(2131754173, null), -1, 0, new yl7(i11, (Object) lr5Var, (byte) 8), null), null).j();
                    return;
                }
                return;
            case 10:
                at8 at8Var = (at8) this.c;
                Integer[] numArr = (Integer[]) this.d;
                int i12 = this.b;
                TLObject tLObject6 = (TLObject) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                hmc hmcVar = (hmc) this.h;
                vs8 vs8Var = at8Var.l1;
                ArrayList arrayList4 = at8Var.v1;
                ts8 ts8Var = at8Var.k1;
                ArrayList arrayList5 = at8Var.y1;
                arrayList5.remove(numArr[i12]);
                if (tLObject6 == null) {
                    at8Var.dismiss();
                    return;
                }
                dhd dhdVar = (dhd) tLObject6;
                mk7.w1(at8Var.a).o4(dhdVar.users, false);
                if (!dhdVar.votes.isEmpty()) {
                    arrayList3.add(new zs8(dhdVar, hmcVar.option));
                }
                if (arrayList5.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i13 = 0;
                    boolean z2 = false;
                    while (i13 < size3) {
                        zs8 zs8Var = (zs8) arrayList3.get(i13);
                        int size4 = arrayList4.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 < size4) {
                                zs8 zs8Var2 = (zs8) arrayList4.get(i14);
                                if (Arrays.equals(zs8Var.d, zs8Var2.d)) {
                                    zs8Var2.c = zs8Var.c;
                                    if (zs8Var2.a == zs8Var.a) {
                                        z2 = z2;
                                        break;
                                    }
                                    z2 = true;
                                    zs8Var2.a = zs8Var.a;
                                    zs8Var2.b = zs8Var.b;
                                } else {
                                    i14++;
                                }
                            }
                        }
                        i13++;
                        z2 = z2;
                    }
                    at8Var.E1 = false;
                    if (ts8Var != null) {
                        if (at8Var.C0 != 0 || at8Var.J != null || z2) {
                            if (z2) {
                                at8Var.B0();
                            }
                            vs8Var.X(false);
                            return;
                        }
                        int childCount = ts8Var.getChildCount();
                        ArrayList arrayList6 = new ArrayList();
                        for (int i15 = 0; i15 < childCount; i15++) {
                            View childAt = ts8Var.getChildAt(i15);
                            if (childAt instanceof PollVotesAlert$UserCell) {
                                View I = ts8Var.I(childAt);
                                ci9 W = I == null ? null : ts8Var.W(I);
                                if (W != null) {
                                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                    pollVotesAlert$UserCell.H = arrayList6;
                                    pollVotesAlert$UserCell.setEnabled(true);
                                    vs8Var.y(W);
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
                        at8Var.E1 = false;
                        return;
                    }
                    return;
                }
                return;
            case 11:
                fk0 fk0Var = (fk0) this.c;
                e eVar2 = (e) this.d;
                List<Purchase> list = (List) this.e;
                int i16 = this.b;
                nlg nlgVar = (nlg) this.f;
                aw8 aw8Var = (aw8) this.h;
                if (fk0Var.a == 0) {
                    xh0 xh0Var = new xh0(eVar2, (byte) 6);
                    if (list != null && !list.isEmpty() && !t9f.h(i16).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                m7e m7eVar = new m7e();
                                d0c d0cVar = new d0c();
                                m7eVar.receipt = d0cVar;
                                d0cVar.data = purchase.a;
                                ibc ibcVar = new ibc();
                                ibcVar.restore = true;
                                if (nlgVar != null) {
                                    ibcVar.upgrade = true;
                                }
                                m7eVar.purpose = ibcVar;
                                ConnectionsManager.getInstance(i16).sendRequest(m7eVar, new vi(i16, xh0Var, eVar2, m7eVar), 66);
                                return;
                            }
                        }
                    }
                    ck0.h().c("telegram_premium", new px(xh0Var, (byte) 12));
                    o7e o7eVar = new o7e();
                    ibc ibcVar2 = new ibc();
                    if (nlgVar != null) {
                        ibcVar2.upgrade = true;
                    }
                    o7eVar.purpose = ibcVar2;
                    ConnectionsManager.getInstance(i16).sendRequest(o7eVar, new av(eVar2, ibcVar2, aw8Var, nlgVar, i16, o7eVar));
                    return;
                }
                return;
            case 12:
                w61 w61Var = (w61) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                dz0[] dz0VarArr = (dz0[]) this.e;
                ule uleVar2 = (ule) this.h;
                final int i17 = this.b;
                lyd lydVar = (lyd) this.f;
                w61Var.setLoading(false);
                if (!(tLObject7 instanceof lyb)) {
                    new v41(dz0VarArr[0].H, uleVar2).t(fj6.M0(2131748549, null), null).k(false);
                    return;
                }
                lyb lybVar = (lyb) tLObject7;
                jtc jtcVar = lybVar.subscription_pricing;
                if (jtcVar == null) {
                    new v41(dz0VarArr[0].H, uleVar2).t(fj6.M0(2131743294, null), null).k(false);
                    return;
                } else {
                    final long j = jtcVar.amount;
                    h7b.v(i17, false).i0(lydVar.hash, lybVar, new nbf() { // from class: j7b
                        @Override // nbf
                        public final void a(Object obj3, Object obj4) {
                            Long l = (Long) obj4;
                            if (!"paid".equals((String) obj3) || l.longValue() == 0) {
                                return;
                            }
                            nm.h3(new hz1((Object) l, i17, j, (byte) 7));
                        }
                    });
                    return;
                }
            case 13:
                ((xhb) this.c).c((TLObject) this.d, this.e, (ArrayList) this.f, (boolean[]) this.h, this.b);
                return;
            case 14:
                x3f x3fVar = (x3f) this.c;
                boolean[] zArr = (boolean[]) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                HashSet hashSet3 = (HashSet) this.f;
                int i18 = this.b;
                qz6 qz6Var = (qz6) this.h;
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                synchronized (x3fVar) {
                    hashSet3.remove(Integer.valueOf(i18));
                }
                qz6Var.run();
                return;
            default:
                ka5 ka5Var = (ka5) this.c;
                xv4 xv4Var = (xv4) this.d;
                int i19 = this.b;
                String str2 = (String) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                am0 am0Var = (am0) this.h;
                if (!ka5Var.i || xv4Var.L) {
                    r7 = yaf.f(i19, str2) == null ? (byte) 0 : (byte) 1;
                    if (r7 == 0 && !xv4Var.L && !ka5Var.g && ka5Var.m == null) {
                        ka5Var.f();
                        return;
                    }
                    ka5Var.d.remove(runnableArr2[0]);
                    if (r7 == 0 || xv4Var.L) {
                        return;
                    }
                    am0Var.run();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pg(xhb xhbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = xhbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ pg(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ pg(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ pg(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ pg(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ pg(TLObject tLObject, int i, ze zeVar, Context context, ule uleVar, bj5 bj5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = zeVar;
        this.e = context;
        this.h = uleVar;
        this.f = bj5Var;
    }
}
