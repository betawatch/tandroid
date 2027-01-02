// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa7 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pa7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x04d6, code lost:
    
        if (r0 <= 0) goto L178;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x041e  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<jlb> arrayList;
        int i2;
        xtb xtbVar;
        long j;
        int i3;
        bsa bsaVar;
        bsa bsaVar2;
        bsa bsaVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj4;
                bo2 bo2Var = (bo2) obj3;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar = (bvb) obj2;
                if (k8dVar != null) {
                    ArrayList<e2d> arrayList2 = k8dVar.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            e2d e2dVar = arrayList2.get(i5);
                            i5++;
                            e2d e2dVar2 = e2dVar;
                            if (e2dVar2 instanceof l5d) {
                                b9c b9cVar = ((l5d) e2dVar2).message.action;
                                if (b9cVar instanceof abc) {
                                    i = 2;
                                } else if (b9cVar instanceof bbc) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    rd7Var.d4(k8dVar, false);
                    pm.h3(new oc4(rd7Var, bo2Var, i, b2));
                    break;
                } else if (bo2Var != null) {
                    pm.h3(new tz6(bo2Var, bvbVar, (byte) 28));
                    break;
                }
                break;
            case 1:
                rd7 rd7Var2 = (rd7) obj4;
                fe2 fe2Var = (fe2) obj3;
                zld zldVar = (zld) obj;
                if (zldVar != null) {
                    rd7Var2.h4(zldVar.chats, false);
                    arrayList = zldVar.chats;
                    rd7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                fe2Var.a(arrayList);
                break;
            case 2:
                rd7 rd7Var3 = (rd7) obj4;
                oo2 oo2Var = (oo2) obj3;
                bid bidVar = (bid) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (bidVar != null) {
                    rd7Var3.h4(bidVar.chats, false);
                    rd7Var3.o4(bidVar.users, false);
                    ArrayList<lpb> arrayList3 = bidVar.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        lpb lpbVar = arrayList3.get(i6);
                        i6++;
                        long j2 = -pth.n(lpbVar.peer);
                        if (rd7Var3.P0(j2) == null) {
                            rd7Var3.h3(0, j2, true);
                        }
                    }
                    oo2Var.a(bidVar, null);
                    break;
                } else {
                    oo2Var.a(null, bvbVar2);
                    break;
                }
            case 3:
                rd7 rd7Var4 = (rd7) obj4;
                we3 we3Var = (we3) obj3;
                aid aidVar = (aid) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (aidVar != null) {
                    rd7Var4.h4(aidVar.chats, false);
                    rd7Var4.o4(aidVar.users, false);
                    ArrayList<Long> arrayList4 = aidVar.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (rd7Var4.P0(longValue) == null) {
                            rd7Var4.h3(0, longValue, true);
                        }
                    }
                }
                we3Var.a(aidVar, bvbVar3);
                break;
            case 4:
                nja njaVar = (nja) obj4;
                dn7 dn7Var = (dn7) obj3;
                fpd fpdVar = (fpd) obj;
                int i8 = njaVar.a;
                njaVar.f = false;
                if (!(fpdVar instanceof gpd) || fpdVar.messages.isEmpty()) {
                    njaVar.g = true;
                    break;
                } else {
                    rd7.w1(i8).o4(fpdVar.users, false);
                    rd7.w1(i8).h4(fpdVar.chats, false);
                    if (TLObject.hasFlag(fpdVar.flags, 1) && (i2 = fpdVar.posts_between) > 0) {
                        b2 = i2;
                    }
                    njaVar.e = b2;
                    if (!njaVar.h) {
                        njaVar.h = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(fpdVar.flags, 8)) {
                            i9 = fpdVar.first_after_posts;
                        }
                        njaVar.d = Math.max(1, i9);
                    }
                    ArrayList<zvc> arrayList5 = fpdVar.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        zvc zvcVar = arrayList5.get(i4);
                        i4++;
                        zvc zvcVar2 = zvcVar;
                        if (zvcVar2 != null) {
                            njaVar.c.add(new fo7(zvcVar2));
                        }
                    }
                    dn7Var.run();
                    break;
                }
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((ny0) obj3).dismiss();
                break;
            case 6:
                du7 du7Var = (du7) obj4;
                e eVar = (e) obj3;
                k8d k8dVar2 = (k8d) obj;
                bvb bvbVar4 = (bvb) obj2;
                if (k8dVar2 != null) {
                    rd7.w1(du7Var.c).d4(k8dVar2, false);
                }
                if (bvbVar4 != null) {
                    pm.h3(new qo7(eVar, bvbVar4, (byte) 14));
                    break;
                }
                break;
            case 7:
                q08 q08Var = (q08) obj4;
                y34 y34Var = (y34) obj3;
                ((of6) y34Var).r(q08Var.l1, (fec) obj, (m8c) obj2);
                q08Var.U(y34Var);
                break;
            case 8:
                qjf qjfVar = (qjf) obj3;
                qlc qlcVar = (qlc) obj;
                bvb bvbVar5 = (bvb) obj2;
                ((bf) obj4).dismiss();
                if (bvbVar5 != null) {
                    qjfVar.a(null, bvbVar5.text);
                    break;
                } else {
                    qjfVar.a(qlcVar, null);
                    break;
                }
            case 9:
                ((o11) obj4).b();
                ((e68) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                hn8 hn8Var = (hn8) obj3;
                Long l2 = (Long) obj;
                Integer num = (Integer) obj2;
                premiumPreviewFragment.getClass();
                if (l2 == null) {
                    xtbVar = new aub();
                } else {
                    ytb ytbVar = new ytb();
                    ytbVar.document_id = l2.longValue();
                    if (num != null) {
                        ytbVar.flags |= 1;
                        ytbVar.until = num.intValue();
                    }
                    xtbVar = ytbVar;
                }
                premiumPreviewFragment.getMessagesController().A5(xtbVar, null);
                hn8Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                wv8 wv8Var = (wv8) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((eva) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    btc btcVar = (btc) obj5;
                    if (btcVar.pinned_to_top) {
                        int i11 = m68.b;
                        zef M = zef.M(m68.class);
                        M.H = btcVar;
                        M.N(wv8Var.k1 == btcVar.gift.id);
                        M.v = 1;
                        arrayList6.add(M);
                    }
                }
                break;
            case 12:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(md6.V(null, null, 2131742415, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                cu5 cu5Var = (cu5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                pm.r((npa) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                cu5Var.a(Long.valueOf(j));
                break;
            case 14:
                dsa dsaVar = (dsa) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                cwc cwcVar = (cwc) obj;
                Runnable runnable = (Runnable) obj2;
                bsa[] bsaVarArr = dsaVar.n;
                yh5 yh5Var = dsaVar.a0;
                if (yh5Var != null) {
                    yh5Var.f(true);
                    dsaVar.a0 = null;
                }
                dsaVar.n0 = true;
                dsaVar.o0 = cwcVar == null;
                dsaVar.p0 = runnable;
                wra wraVar = new wra(dsaVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < bsaVarArr.length; i12++) {
                    bsa bsaVar4 = bsaVarArr[i12];
                    if (bsaVar4 != null) {
                        cwc cwcVar2 = bsaVar4.r;
                        if (cwcVar2 == null) {
                            cwcVar2 = null;
                        }
                        if (cwcVar2 != null) {
                            arrayList9.add(Integer.valueOf(i12));
                        }
                    }
                }
                int i13 = 4;
                int i14 = 40;
                if (arrayList9.size() == 1) {
                    wraVar.e(bsaVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    wraVar.d(false);
                    wraVar.c(26.0f, -26.0f);
                    wraVar.a(90);
                    wraVar.d(true);
                    wraVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    bsa bsaVar5 = bsaVarArr[0];
                    if (bsaVar5 != null) {
                        cwc cwcVar3 = bsaVar5.r;
                        if (cwcVar3 == null) {
                            cwcVar3 = null;
                        }
                        if (cwcVar3 != null) {
                            wraVar.e(bsaVar5, iArr[0], 0.0f);
                            wraVar.c(25.0f, -22.0f);
                            i3 = 1;
                            bsaVar = bsaVarArr[1];
                            if (bsaVar != null) {
                                cwc cwcVar4 = bsaVar.r;
                                if (cwcVar4 == null) {
                                    cwcVar4 = null;
                                }
                                if (cwcVar4 != null) {
                                    if (i3 > 0) {
                                        wraVar.a(42);
                                    }
                                    wraVar.e(bsaVarArr[1], iArr[i3], 0.0f);
                                    wraVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            bsaVar2 = bsaVarArr[2];
                            if (bsaVar2 != null) {
                                cwc cwcVar5 = bsaVar2.r;
                                if (cwcVar5 == null) {
                                    cwcVar5 = null;
                                }
                                if (cwcVar5 != null) {
                                    if (i3 > 0) {
                                        wraVar.a(42);
                                    }
                                    wraVar.e(bsaVarArr[2], iArr[i3], 180.0f);
                                    wraVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            bsaVar3 = bsaVarArr[3];
                            if (bsaVar3 != null) {
                                cwc cwcVar6 = bsaVar3.r;
                                if ((cwcVar6 != null ? cwcVar6 : null) != null) {
                                    if (i3 > 0) {
                                        wraVar.a(42);
                                    }
                                    wraVar.e(bsaVarArr[3], iArr[i3], 0.0f);
                                    wraVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            wraVar.d(false);
                            wraVar.a(40);
                            wraVar.d(true);
                            wraVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    bsaVar = bsaVarArr[1];
                    if (bsaVar != null) {
                    }
                    bsaVar2 = bsaVarArr[2];
                    if (bsaVar2 != null) {
                    }
                    bsaVar3 = bsaVarArr[3];
                    if (bsaVar3 != null) {
                    }
                    wraVar.d(false);
                    wraVar.a(40);
                    wraVar.d(true);
                    wraVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                vra vraVar = new vra(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new ft8((Object) dsaVar, i13, (Object) cwcVar, (byte) 15));
                ArrayList arrayList10 = wraVar.b;
                arrayList10.add(vraVar);
                arrayList10.add(new vra(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                wraVar.d = new fqa((Object) dsaVar, (Object) cwcVar, (Object) arrayList8, (Object) runnable, (byte) 4);
                wraVar.e = false;
                wraVar.c = 0;
                wraVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    xra xraVar = wraVar.a;
                    if (i4 >= size6) {
                        xraVar.L = wraVar;
                        wraVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        vra vraVar2 = (vra) obj6;
                        int i16 = vraVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = vraVar2.f;
                            if (f != 0.0f) {
                                xraVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((oxa) obj4).Y0((zef) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                dxa dxaVar = (dxa) obj4;
                zef zefVar = (zef) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (dxaVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new d41((FrameLayout) dxaVar.b, dxaVar.K0).I(R.raw.stars_topup, md6.M0(2131744576, null), pm.X2(md6.G((int) zefVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        dxaVar.U1.c(true);
                        nva.v(dxaVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new d41((FrameLayout) dxaVar.b, dxaVar.K0).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                exa exaVar = (exa) obj4;
                zef zefVar2 = (zef) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (exaVar.getContext() != null) {
                    exaVar.dismiss();
                    nva.v(exaVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            d41.b0(T).I(R.raw.stars_topup, md6.M0(2131744576, null), pm.X2(md6.G((int) zefVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            d41.b0(T).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                qaf qafVar = (qaf) obj4;
                h1d h1dVar = (h1d) obj3;
                h1d h1dVar2 = (h1d) obj;
                bvb bvbVar6 = (bvb) obj2;
                eg8 eg8Var = qafVar.x1;
                paf pafVar = qafVar.G1;
                qafVar.k1 = null;
                if (bvbVar6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(bvbVar6.text)) {
                    if (h1dVar2 != null) {
                        qafVar.N1 = false;
                        h1d L0 = qaf.L0(h1dVar, h1dVar2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                        n57.b(valueOf, L0.entities, false, true, false, false, 0);
                        qafVar.y1.setText(qafVar.M0(valueOf));
                        qafVar.S0();
                        pafVar.D(eg8Var);
                        break;
                    } else if (qafVar.N1) {
                        qafVar.dismiss();
                        jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
                        break;
                    } else {
                        dja.u(null, 2131743297, new d41((FrameLayout) qafVar.b, qafVar.K0), null);
                        jaf jafVar = qafVar.v1.f;
                        String str3 = qafVar.u1;
                        qafVar.t1 = str3;
                        jafVar.setText(qaf.H0(str3, null, null));
                        qafVar.S0();
                        pafVar.D(eg8Var);
                        break;
                    }
                } else {
                    qafVar.V0();
                    break;
                }
                break;
            case 19:
                wbf wbfVar = (wbf) obj4;
                xbf xbfVar = (xbf) obj3;
                String str4 = (String) obj;
                wbfVar.d = true;
                wbfVar.a = null;
                wbfVar.f = ((Float) obj2).floatValue();
                String i17 = LocalTranslate.i(str4);
                if (i17 != null) {
                    str4 = i17;
                }
                wbfVar.e = str4;
                HashMap hashMap = xbfVar.a;
                HashMap hashMap2 = xbfVar.b;
                for (wbf wbfVar2 : hashMap.values()) {
                    if (wbfVar2.c && !wbfVar2.d) {
                        break;
                    }
                }
                ArrayList arrayList11 = new ArrayList(hashMap2.values());
                hashMap2.clear();
                int size7 = arrayList11.size();
                while (i4 < size7) {
                    Object obj7 = arrayList11.get(i4);
                    i4++;
                    ((Runnable) obj7).run();
                }
                break;
            case 20:
                j71 j71Var = (j71) obj3;
                bvb bvbVar7 = (bvb) obj2;
                sff sffVar = ((rff) obj4).i;
                if (!dja.b(xfb.b, (TLEnumObject) obj) || bvbVar7 != null) {
                    sffVar.getClass();
                    z = false;
                }
                j71Var.a(Boolean.valueOf(z));
                sffVar.getClass();
                break;
            case 21:
                ArrayList arrayList12 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i18 = ((hm6) ((wq9) obj4).b).b;
                if (vector != null) {
                    ArrayList arrayList13 = new ArrayList();
                    ArrayList arrayList14 = new ArrayList();
                    for (int i19 = 0; i19 < vector.objects.size(); i19++) {
                        if (((Long) arrayList12.get(i19)).longValue() > 0) {
                            w8d b22 = rd7.w1(i18).b2((Long) arrayList12.get(i19));
                            if (b22 != null) {
                                pqc pqcVar = (pqc) vector.objects.get(i19);
                                b22.stories_max_id = pqcVar;
                                int i20 = b22.flags2;
                                if (pqcVar != null) {
                                    b22.flags2 = i20 | 32;
                                } else {
                                    b22.flags2 = i20 & (-33);
                                }
                                arrayList13.add(b22);
                            }
                        } else {
                            jlb O0 = rd7.w1(i18).O0((Long) arrayList12.get(i19));
                            if (O0 != null) {
                                pqc pqcVar2 = (pqc) vector.objects.get(i19);
                                O0.stories_max_id = pqcVar2;
                                int i21 = O0.flags2;
                                if (pqcVar2 != null) {
                                    O0.flags2 = i21 | 16;
                                } else {
                                    O0.flags2 = i21 & (-17);
                                }
                                arrayList14.add(O0);
                            }
                        }
                    }
                    hg7.c0(i18).s1(arrayList13, arrayList14, true, true);
                    jq7.f(i18).k(2, 0);
                    break;
                }
                break;
            case 22:
                ((f2g) obj4).m0((xjf) obj3, (z55) obj, (String) obj2);
                break;
            case 23:
                j3g j3gVar = (j3g) obj4;
                rq6 rq6Var = (rq6) obj3;
                qcd qcdVar = (qcd) obj;
                if (((String) obj2) != null) {
                    j3gVar.d0.setLoading(false);
                    break;
                } else {
                    rq6Var.a(qcdVar != null ? qcdVar.address : null);
                    break;
                }
            default:
                yq yqVar = (yq) obj4;
                String str5 = (String) obj3;
                ypd ypdVar = (ypd) obj;
                bvb bvbVar8 = (bvb) obj2;
                int i22 = yqVar.b;
                if (ypdVar != null) {
                    rd7.w1(i22).o4(ypdVar.users, false);
                    rd7.w1(i22).h4(ypdVar.chats, false);
                    fec fecVar = ypdVar.media;
                    if (fecVar != null) {
                        r13 = fecVar.webpage;
                    }
                }
                ((HashMap) yqVar.c).put(str5, r13);
                ArrayList arrayList15 = (ArrayList) ((HashMap) yqVar.d).remove(str5);
                if (arrayList15 != null) {
                    int size8 = arrayList15.size();
                    while (i4 < size8) {
                        Object obj8 = arrayList15.get(i4);
                        i4++;
                        ((qjf) obj8).a(r13, bvbVar8);
                    }
                    break;
                }
                break;
        }
    }
}
