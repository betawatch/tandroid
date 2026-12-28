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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pg(v61 v61Var, TLObject tLObject, dz0[] dz0VarArr, wie wieVar, int i, qvd qvdVar) {
        this.a = (byte) 12;
        this.c = v61Var;
        this.d = tLObject;
        this.e = dz0VarArr;
        this.h = wieVar;
        this.b = i;
        this.f = qvdVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e1, code lost:
    
        if (r13.b.size() != r7.b.size()) goto L74;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        byte b2 = 12;
        byte b3 = 2;
        final int i = this.b;
        int i2 = 0;
        r8 = false;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new daa((Activity) obj5, (tub) obj4, (qzc) obj, new xe(i, (ol7) obj3, b3), (wie) obj2).show();
                break;
            case 1:
                kp5 kp5Var = (kp5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                nv nvVar = (nv) obj2;
                kp5Var.r = false;
                if (!((my) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        l7d l7dVar = (l7d) tLObject;
                        if (l7dVar.chats.isEmpty()) {
                            nvVar.a(4, false);
                            break;
                        } else {
                            gj7.w1(i).q4(l7dVar.users, false);
                            gj7.w1(i).j4(l7dVar.chats, false);
                            xl7.b0(i).r1(l7dVar.users, l7dVar.chats, false, true);
                            tub tubVar = l7dVar.chats.get(0);
                            kp5Var.n = tubVar;
                            if (!tubVar.left || tubVar.kicked) {
                                nvVar.a(4, false);
                                break;
                            } else {
                                nvVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        nvVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((wf0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (ly5) obj3, this.b, (crg[]) obj2);
                break;
            case 3:
                hx0 hx0Var = (hx0) obj5;
                cx0 cx0Var = (cx0) obj;
                ex0 ex0Var = (ex0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean d = emb.d(hqb.b, (TLObject) obj4);
                int i3 = this.b;
                if (d) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        hx0.t(i3, cx0Var, ex0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    hx0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hx0Var.getContext());
                    String M0 = ki6.M0(2131752841, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131752842, null);
                    alertDialog$Builder.j(ki6.M0(2131752852, null), new n(hx0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(ki6.M0(2131752847, null), new pn0((byte) 9));
                    hx0Var.W(3, zeVar, new xv0(strArr, i3, cx0Var, ex0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                ze zeVar2 = (ze) obj4;
                Context context = (Context) obj;
                wie wieVar = (wie) obj2;
                zi5 zi5Var = (zi5) obj3;
                boolean z2 = tLObject2 instanceof ezc;
                int i4 = this.b;
                if (z2) {
                    ezc ezcVar = (ezc) tLObject2;
                    gj7.w1(i4).q4(ezcVar.users, false);
                    gj7.w1(i4).j4(ezcVar.chats, false);
                    ArrayList A0 = gj7.A0(ezcVar, hvc.class);
                    int size = A0.size();
                    a1c a1cVar = null;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        a1cVar = ((hvc) obj6).call;
                    }
                    zeVar2.dismiss();
                    if (a1cVar != null) {
                        i4c i4cVar = new i4c();
                        i4cVar.id = a1cVar.id;
                        i4cVar.access_hash = a1cVar.access_hash;
                        za1.u0(context, i4, i4cVar, a1cVar.invite_link, wieVar, true, true);
                        nm.h3(zi5Var);
                        break;
                    }
                } else if (tLObject2 instanceof ogd) {
                    ogd ogdVar = (ogd) tLObject2;
                    gj7.w1(i4).q4(ogdVar.users, false);
                    gj7.w1(i4).j4(ogdVar.chats, false);
                    x7e x7eVar = new x7e();
                    i4c i4cVar2 = new i4c();
                    x7eVar.call = i4cVar2;
                    a1c a1cVar2 = ogdVar.call;
                    i4cVar2.id = a1cVar2.id;
                    i4cVar2.access_hash = a1cVar2.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(x7eVar, new av(zeVar2, context, i4, x7eVar, wieVar, zi5Var));
                    break;
                } else {
                    zeVar2.dismiss();
                    nm.h3(zi5Var);
                    break;
                }
                break;
            case 5:
                ne2 ne2Var = (ne2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                hu0 hu0Var = (hu0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = ne2Var.n;
                ArrayList arrayList2 = ne2Var.e;
                if (ne2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        sgd sgdVar = (sgd) tLObject3;
                        gj7.w1(ne2Var.C.a).q4(sgdVar.users, false);
                        gj7.w1(ne2Var.C.a).j4(sgdVar.chats, false);
                        int size2 = sgdVar.participants.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            d1c d1cVar = sgdVar.participants.get(i5);
                            int i6 = size2;
                            long G1 = xa7.G1(d1cVar.peer);
                            d1c d1cVar2 = (d1c) ne2Var.d.f(G1);
                            if (d1cVar2 != null) {
                                arrayList2.remove(d1cVar2);
                                ne2Var.o(d1cVar2, false);
                            }
                            ne2Var.d.k(G1, d1cVar);
                            arrayList2.add(d1cVar);
                            ne2Var.o(d1cVar, true);
                            if (hashSet2.contains(Long.valueOf(G1))) {
                                Long valueOf = Long.valueOf(G1);
                                hashSet2.remove(valueOf);
                                ne2Var.j.remove(valueOf);
                            }
                            i5++;
                            size2 = i6;
                        }
                        if (ne2Var.b.participants_count < ne2Var.d.m()) {
                            ne2Var.b.participants_count = ne2Var.d.m();
                        }
                        ne2Var.B();
                        yv7.f(ne2Var.C.a).k(yv7.x2, Long.valueOf(ne2Var.c), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
                        if (hu0Var != null) {
                            ((VoIPService) hu0Var.c).lambda$createGroupInstance$73(hu0Var.b, (int[]) hu0Var.d, arrayList);
                        } else {
                            ne2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                tg tgVar = (tg) obj3;
                int k = ue4.k(((se4) obj5).a, i, (TLMethod) obj, new i04(tgVar, (ArrayList) obj2, r9), 0);
                ((int[]) obj4)[0] = k;
                if (k == 0) {
                    ue4.e.postRunnable(new re4(tgVar, (byte) 2), 0L);
                    break;
                }
                break;
            case 7:
                x57 x57Var = (x57) obj5;
                nha nhaVar = (nha) obj;
                String str = nhaVar.b;
                d47 d47Var = (d47) obj3;
                int i7 = this.b;
                tq5 tq5Var = (tq5) obj2;
                bl2 bl2Var = x57Var.b;
                c37 u = bl2Var.u((IBinder) obj4);
                if (u != null && bl2Var.B(u)) {
                    try {
                        xo2 c = xo2.c(nhaVar);
                        Object obj7 = c.g;
                        int i8 = c.b;
                        if (c.a()) {
                            nha nhaVar2 = c.a;
                            if (nhaVar2 != null) {
                                evh.q(nhaVar2.a == 40010);
                                x57Var.d(tq5Var, i7, null, 40010, new m57(new p57(c), r9));
                                break;
                            } else {
                                d47Var.t();
                                ap8 ap8Var = d47Var.t;
                                if (i8 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!ap8Var.s()) {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    x57Var.Q(u, i7);
                                } else if (i8 == 31) {
                                    obj7.getClass();
                                    x57Var.S(u, i7, 31, new m57(new ln6(new vl6((nz6) obj7, b2), new j57((byte) 15), (byte) 8), r9));
                                } else {
                                    x57Var.S(u, i7, i8, x57.X(new p57(c)));
                                }
                                bl2Var.q(u);
                                break;
                            }
                        } else {
                            cdg.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            x57.W(d47Var, u, i7, new mia(-6));
                            break;
                        }
                    } catch (RuntimeException e2) {
                        cdg.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        x57.W(d47Var, u, i7, new mia(-3));
                        return;
                    }
                }
                break;
            case 8:
                pzc pzcVar = (pzc) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                gz7 gz7Var = (gz7) obj3;
                e eVar = (e) obj2;
                if (pzcVar.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    gz7Var.run();
                    break;
                } else {
                    hz7.c(context2, this.b, pzcVar.match_codes, pzcVar.domain, new aa5((Object) strArr2, (Object) gz7Var, (byte) 17), true, new sd((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 9:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                cu1 cu1Var = (cu1) obj3;
                jr5 jr5Var = (jr5) obj2;
                if (tLObject4 instanceof vgd) {
                    vgd vgdVar = (vgd) tLObject4;
                    gj7.w1(i).q4(vgdVar.users, false);
                    qzc b22 = gj7.w1(i).b2(Long.valueOf(b6f.h(i).n));
                    TLRPC.Photo photo = vgdVar.photo;
                    if ((photo instanceof TLRPC.TL_photo) && b22 != null) {
                        TLRPC.PhotoSize y = og4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y2 = og4.y(vgdVar.photo.sizes, 1000, false, null, false);
                        if (y != null && photoSize != null && photoSize.location != null) {
                            og4.I(i);
                            File M = og4.M(y, null, true, true);
                            og4.I(i);
                            og4.M(photoSize.location, null, true, true).renameTo(M);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String k2 = emb.k(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(y.location.volume_id);
                            sb2.append("_");
                            xt5.z().P(k2, emb.k(sb2, y.location.local_id, "@50_50"), yt5.l(i, 1, b22));
                        }
                        if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                            og4.I(i);
                            File M2 = og4.M(y2, null, true, true);
                            og4.I(i);
                            og4.M(photoSize2.location, null, true, true).renameTo(M2);
                        }
                        ci8.a(vgdVar.photo, b22, false);
                        b6f.h(i).v(b22);
                        b6f.h(i).u(true);
                        cu1Var.run();
                        u41.b0(jr5Var.getLastFragment()).V(Collections.singletonList(b22), nm.X2(ki6.M0(2131754172, null)), nm.S2(ki6.M0(2131754173, null), -1, 0, new sk7(i, (Object) jr5Var, (byte) 8), null), null).j();
                        break;
                    }
                }
                break;
            case 10:
                ir8 ir8Var = (ir8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                pjc pjcVar = (pjc) obj2;
                dr8 dr8Var = ir8Var.l1;
                ArrayList arrayList4 = ir8Var.v1;
                br8 br8Var = ir8Var.k1;
                ArrayList arrayList5 = ir8Var.y1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    jed jedVar = (jed) tLObject5;
                    gj7.w1(ir8Var.a).q4(jedVar.users, false);
                    if (!jedVar.votes.isEmpty()) {
                        arrayList3.add(new hr8(jedVar, pjcVar.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        int i9 = 0;
                        boolean z3 = false;
                        while (i9 < size3) {
                            hr8 hr8Var = (hr8) arrayList3.get(i9);
                            int size4 = arrayList4.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 < size4) {
                                    hr8 hr8Var2 = (hr8) arrayList4.get(i10);
                                    if (Arrays.equals(hr8Var.d, hr8Var2.d)) {
                                        hr8Var2.c = hr8Var.c;
                                        if (hr8Var2.a == hr8Var.a) {
                                            z3 = z3;
                                            break;
                                        }
                                        z3 = true;
                                        hr8Var2.a = hr8Var.a;
                                        hr8Var2.b = hr8Var.b;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            i9++;
                            z3 = z3;
                        }
                        ir8Var.E1 = false;
                        if (br8Var != null) {
                            if (ir8Var.C0 != 0 || ir8Var.J != null || z3) {
                                if (z3) {
                                    ir8Var.B0();
                                }
                                dr8Var.X(false);
                                break;
                            } else {
                                int childCount = br8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i11 = 0; i11 < childCount; i11++) {
                                    View childAt = br8Var.getChildAt(i11);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = br8Var.I(childAt);
                                        kg9 W = I == null ? null : br8Var.W(I);
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.H = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            dr8Var.y(W);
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
                                ir8Var.E1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    ir8Var.dismiss();
                    break;
                }
                break;
            case 11:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                thg thgVar = (thg) obj3;
                hu8 hu8Var = (hu8) obj2;
                if (((fk0) obj5).a == 0) {
                    xh0 xh0Var = new xh0(eVar2, (byte) 6);
                    int i12 = this.b;
                    if (list != null && !list.isEmpty() && !b6f.h(i12).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                p4e p4eVar = new p4e();
                                vxb vxbVar = new vxb();
                                p4eVar.receipt = vxbVar;
                                vxbVar.data = purchase.a;
                                r8c r8cVar = new r8c();
                                r8cVar.restore = true;
                                if (thgVar != null) {
                                    r8cVar.upgrade = true;
                                }
                                p4eVar.purpose = r8cVar;
                                ConnectionsManager.getInstance(i12).sendRequest(p4eVar, new vi(i12, xh0Var, eVar2, p4eVar), 66);
                                break;
                            }
                        }
                    }
                    ck0.h().c("telegram_premium", new px(xh0Var, b2));
                    r4e r4eVar = new r4e();
                    r8c r8cVar2 = new r8c();
                    if (thgVar != null) {
                        r8cVar2.upgrade = true;
                    }
                    r4eVar.purpose = r8cVar2;
                    ConnectionsManager.getInstance(i12).sendRequest(r4eVar, new av(eVar2, r8cVar2, hu8Var, thgVar, i12, r4eVar));
                    break;
                }
                break;
            case 12:
                TLObject tLObject6 = (TLObject) obj4;
                dz0[] dz0VarArr = (dz0[]) obj;
                wie wieVar2 = (wie) obj2;
                qvd qvdVar = (qvd) obj3;
                ((v61) obj5).setLoading(false);
                if (tLObject6 instanceof dwb) {
                    dwb dwbVar = (dwb) tLObject6;
                    rqc rqcVar = dwbVar.subscription_pricing;
                    if (rqcVar == null) {
                        new u41(dz0VarArr[0].H, wieVar2).t(ki6.M0(2131743328, null), null).k(false);
                        break;
                    } else {
                        final long j = rqcVar.amount;
                        o5b.v(i, false).i0(qvdVar.hash, dwbVar, new w7f() { // from class: q5b
                            @Override // w7f
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                nm.h3(new gz1((Object) l, i, j, (byte) 7));
                            }
                        });
                        break;
                    }
                } else {
                    new u41(dz0VarArr[0].H, wieVar2).t(ki6.M0(2131748552, null), null).k(false);
                    break;
                }
            case 13:
                ((cgb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
            default:
                ja5 ja5Var = (ja5) obj5;
                wv4 wv4Var = (wv4) obj4;
                String str2 = (String) obj;
                Runnable[] runnableArr = (Runnable[]) obj3;
                am0 am0Var = (am0) obj2;
                if (!ja5Var.i || wv4Var.L) {
                    r9 = f7f.f(i, str2) == null ? (byte) 0 : (byte) 1;
                    if (r9 == 0 && !wv4Var.L && !ja5Var.g && ja5Var.m == null) {
                        ja5Var.f();
                        break;
                    } else {
                        ja5Var.d.remove(runnableArr[0]);
                        if (r9 != 0 && !wv4Var.L) {
                            am0Var.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ pg(cgb cgbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = cgbVar;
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

    public /* synthetic */ pg(TLObject tLObject, int i, ze zeVar, Context context, wie wieVar, zi5 zi5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = zeVar;
        this.e = context;
        this.h = wieVar;
        this.f = zi5Var;
    }
}
