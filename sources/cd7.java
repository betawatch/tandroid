// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cd7 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cd7(Object obj, Object obj2, byte b) {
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
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<iqb> arrayList;
        int i2;
        rwb rwbVar;
        long j;
        int i3;
        ywa ywaVar;
        ywa ywaVar2;
        ywa ywaVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj4;
                xo2 xo2Var = (xo2) obj3;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar = (jxb) obj2;
                if (g8dVar != null) {
                    ArrayList<a2d> arrayList2 = g8dVar.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            a2d a2dVar = arrayList2.get(i5);
                            i5++;
                            a2d a2dVar2 = a2dVar;
                            if (a2dVar2 instanceof h5d) {
                                gac gacVar = ((h5d) a2dVar2).message.action;
                                if (gacVar instanceof gcc) {
                                    i = 2;
                                } else if (gacVar instanceof hcc) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    gg7Var.d4(g8dVar, false);
                    pm.h3(new he4(gg7Var, xo2Var, i, b2));
                    break;
                } else if (xo2Var != null) {
                    pm.h3(new a27(xo2Var, jxbVar, (byte) 28));
                    break;
                }
                break;
            case 1:
                gg7 gg7Var2 = (gg7) obj4;
                af2 af2Var = (af2) obj3;
                vld vldVar = (vld) obj;
                if (vldVar != null) {
                    gg7Var2.h4(vldVar.chats, false);
                    arrayList = vldVar.chats;
                    gg7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                af2Var.a(arrayList);
                break;
            case 2:
                gg7 gg7Var3 = (gg7) obj4;
                kp2 kp2Var = (kp2) obj3;
                xhd xhdVar = (xhd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (xhdVar != null) {
                    gg7Var3.h4(xhdVar.chats, false);
                    gg7Var3.o4(xhdVar.users, false);
                    ArrayList<fub> arrayList3 = xhdVar.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        fub fubVar = arrayList3.get(i6);
                        i6++;
                        long j2 = -nth.n(fubVar.peer);
                        if (gg7Var3.P0(j2) == null) {
                            gg7Var3.h3(0, j2, true);
                        }
                    }
                    kp2Var.a(xhdVar, null);
                    break;
                } else {
                    kp2Var.a(null, jxbVar2);
                    break;
                }
            case 3:
                gg7 gg7Var4 = (gg7) obj4;
                zf3 zf3Var = (zf3) obj3;
                whd whdVar = (whd) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (whdVar != null) {
                    gg7Var4.h4(whdVar.chats, false);
                    gg7Var4.o4(whdVar.users, false);
                    ArrayList<Long> arrayList4 = whdVar.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (gg7Var4.P0(longValue) == null) {
                            gg7Var4.h3(0, longValue, true);
                        }
                    }
                }
                zf3Var.a(whdVar, jxbVar3);
                break;
            case 4:
                joa joaVar = (joa) obj4;
                qp7 qp7Var = (qp7) obj3;
                zod zodVar = (zod) obj;
                int i8 = joaVar.a;
                joaVar.f = false;
                if (!(zodVar instanceof apd) || zodVar.messages.isEmpty()) {
                    joaVar.g = true;
                    break;
                } else {
                    gg7.w1(i8).o4(zodVar.users, false);
                    gg7.w1(i8).h4(zodVar.chats, false);
                    if (TLObject.hasFlag(zodVar.flags, 1) && (i2 = zodVar.posts_between) > 0) {
                        b2 = i2;
                    }
                    joaVar.e = b2;
                    if (!joaVar.h) {
                        joaVar.h = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(zodVar.flags, 8)) {
                            i9 = zodVar.first_after_posts;
                        }
                        joaVar.d = Math.max(1, i9);
                    }
                    ArrayList<cwc> arrayList5 = zodVar.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        cwc cwcVar = arrayList5.get(i4);
                        i4++;
                        cwc cwcVar2 = cwcVar;
                        if (cwcVar2 != null) {
                            joaVar.c.add(new sq7(cwcVar2));
                        }
                    }
                    qp7Var.run();
                    break;
                }
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((sy0) obj3).dismiss();
                break;
            case 6:
                tw7 tw7Var = (tw7) obj4;
                e eVar = (e) obj3;
                g8d g8dVar2 = (g8d) obj;
                jxb jxbVar4 = (jxb) obj2;
                if (g8dVar2 != null) {
                    gg7.w1(tw7Var.c).d4(g8dVar2, false);
                }
                if (jxbVar4 != null) {
                    pm.h3(new dr7(eVar, jxbVar4, (byte) 14));
                    break;
                }
                break;
            case 7:
                g38 g38Var = (g38) obj4;
                p54 p54Var = (p54) obj3;
                ((th6) p54Var).r(g38Var.l1, (mfc) obj, (r9c) obj2);
                g38Var.U(p54Var);
                break;
            case 8:
                rjf rjfVar = (rjf) obj3;
                tmc tmcVar = (tmc) obj;
                jxb jxbVar5 = (jxb) obj2;
                ((bf) obj4).dismiss();
                if (jxbVar5 != null) {
                    rjfVar.a(null, jxbVar5.text);
                    break;
                } else {
                    rjfVar.a(tmcVar, null);
                    break;
                }
            case 9:
                ((t11) obj4).b();
                ((v88) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                hq8 hq8Var = (hq8) obj3;
                Long l2 = (Long) obj;
                Integer num = (Integer) obj2;
                premiumPreviewFragment.getClass();
                if (l2 == null) {
                    rwbVar = new uwb();
                } else {
                    swb swbVar = new swb();
                    swbVar.document_id = l2.longValue();
                    if (num != null) {
                        swbVar.flags |= 1;
                        swbVar.until = num.intValue();
                    }
                    rwbVar = swbVar;
                }
                premiumPreviewFragment.getMessagesController().A5(rwbVar, null);
                hq8Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                ez8 ez8Var = (ez8) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((c0b) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    etc etcVar = (etc) obj5;
                    if (etcVar.pinned_to_top) {
                        int i11 = d98.b;
                        aff M = aff.M(d98.class);
                        M.H = etcVar;
                        M.N(ez8Var.k1 == etcVar.gift.id);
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
                        textView.setText(rf6.V(null, null, 2131742477, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                ew5 ew5Var = (ew5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                pm.r((jua) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                ew5Var.a(Long.valueOf(j));
                break;
            case 14:
                axa axaVar = (axa) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                fwc fwcVar = (fwc) obj;
                Runnable runnable = (Runnable) obj2;
                ywa[] ywaVarArr = axaVar.n;
                wj5 wj5Var = axaVar.a0;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    axaVar.a0 = null;
                }
                axaVar.n0 = true;
                axaVar.o0 = fwcVar == null;
                axaVar.p0 = runnable;
                twa twaVar = new twa(axaVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < ywaVarArr.length; i12++) {
                    ywa ywaVar4 = ywaVarArr[i12];
                    if (ywaVar4 != null) {
                        fwc fwcVar2 = ywaVar4.r;
                        if (fwcVar2 == null) {
                            fwcVar2 = null;
                        }
                        if (fwcVar2 != null) {
                            arrayList9.add(Integer.valueOf(i12));
                        }
                    }
                }
                int i13 = 4;
                int i14 = 40;
                if (arrayList9.size() == 1) {
                    twaVar.e(ywaVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    twaVar.d(false);
                    twaVar.c(26.0f, -26.0f);
                    twaVar.a(90);
                    twaVar.d(true);
                    twaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    ywa ywaVar5 = ywaVarArr[0];
                    if (ywaVar5 != null) {
                        fwc fwcVar3 = ywaVar5.r;
                        if (fwcVar3 == null) {
                            fwcVar3 = null;
                        }
                        if (fwcVar3 != null) {
                            twaVar.e(ywaVar5, iArr[0], 0.0f);
                            twaVar.c(25.0f, -22.0f);
                            i3 = 1;
                            ywaVar = ywaVarArr[1];
                            if (ywaVar != null) {
                                fwc fwcVar4 = ywaVar.r;
                                if (fwcVar4 == null) {
                                    fwcVar4 = null;
                                }
                                if (fwcVar4 != null) {
                                    if (i3 > 0) {
                                        twaVar.a(42);
                                    }
                                    twaVar.e(ywaVarArr[1], iArr[i3], 0.0f);
                                    twaVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            ywaVar2 = ywaVarArr[2];
                            if (ywaVar2 != null) {
                                fwc fwcVar5 = ywaVar2.r;
                                if (fwcVar5 == null) {
                                    fwcVar5 = null;
                                }
                                if (fwcVar5 != null) {
                                    if (i3 > 0) {
                                        twaVar.a(42);
                                    }
                                    twaVar.e(ywaVarArr[2], iArr[i3], 180.0f);
                                    twaVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            ywaVar3 = ywaVarArr[3];
                            if (ywaVar3 != null) {
                                fwc fwcVar6 = ywaVar3.r;
                                if ((fwcVar6 != null ? fwcVar6 : null) != null) {
                                    if (i3 > 0) {
                                        twaVar.a(42);
                                    }
                                    twaVar.e(ywaVarArr[3], iArr[i3], 0.0f);
                                    twaVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            twaVar.d(false);
                            twaVar.a(40);
                            twaVar.d(true);
                            twaVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    ywaVar = ywaVarArr[1];
                    if (ywaVar != null) {
                    }
                    ywaVar2 = ywaVarArr[2];
                    if (ywaVar2 != null) {
                    }
                    ywaVar3 = ywaVarArr[3];
                    if (ywaVar3 != null) {
                    }
                    twaVar.d(false);
                    twaVar.a(40);
                    twaVar.d(true);
                    twaVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                swa swaVar = new swa(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new lw8((Object) axaVar, i13, (Object) fwcVar, (byte) 15));
                ArrayList arrayList10 = twaVar.b;
                arrayList10.add(swaVar);
                arrayList10.add(new swa(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                twaVar.d = new cva((Object) axaVar, (Object) fwcVar, (Object) arrayList8, (Object) runnable, (byte) 4);
                twaVar.e = false;
                twaVar.c = 0;
                twaVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    uwa uwaVar = twaVar.a;
                    if (i4 >= size6) {
                        uwaVar.L = twaVar;
                        twaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        swa swaVar2 = (swa) obj6;
                        int i16 = swaVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = swaVar2.f;
                            if (f != 0.0f) {
                                uwaVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((n2b) obj4).Y0((aff) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                c2b c2bVar = (c2b) obj4;
                aff affVar = (aff) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (c2bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new j41((FrameLayout) c2bVar.b, c2bVar.K0).I(R.raw.stars_topup, rf6.M0(2131744577, null), pm.X2(rf6.G((int) affVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        c2bVar.U1.c(true);
                        l0b.v(c2bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new j41((FrameLayout) c2bVar.b, c2bVar.K0).Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                d2b d2bVar = (d2b) obj4;
                aff affVar2 = (aff) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (d2bVar.getContext() != null) {
                    d2bVar.dismiss();
                    l0b.v(d2bVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            j41.b0(T).I(R.raw.stars_topup, rf6.M0(2131744577, null), pm.X2(rf6.G((int) affVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            j41.b0(T).Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                paf pafVar = (paf) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                jxb jxbVar6 = (jxb) obj2;
                yi8 yi8Var = pafVar.x1;
                oaf oafVar = pafVar.G1;
                pafVar.k1 = null;
                if (jxbVar6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(jxbVar6.text)) {
                    if (tL_textWithEntities2 != null) {
                        pafVar.N1 = false;
                        TLRPC.TL_textWithEntities L0 = paf.L0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(L0.text);
                        z77.b(valueOf, L0.entities, false, true, false, false, 0);
                        pafVar.y1.setText(pafVar.M0(valueOf));
                        pafVar.S0();
                        oafVar.D(yi8Var);
                        break;
                    } else if (pafVar.N1) {
                        pafVar.dismiss();
                        ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
                        break;
                    } else {
                        loa.v(null, 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
                        iaf iafVar = pafVar.v1.f;
                        String str3 = pafVar.u1;
                        pafVar.t1 = str3;
                        iafVar.setText(paf.H0(str3, null, null));
                        pafVar.S0();
                        oafVar.D(yi8Var);
                        break;
                    }
                } else {
                    pafVar.V0();
                    break;
                }
                break;
            case 19:
                vbf vbfVar = (vbf) obj4;
                wbf wbfVar = (wbf) obj3;
                String str4 = (String) obj;
                vbfVar.d = true;
                vbfVar.a = null;
                vbfVar.f = ((Float) obj2).floatValue();
                String i17 = LocalTranslate.i(str4);
                if (i17 != null) {
                    str4 = i17;
                }
                vbfVar.e = str4;
                HashMap hashMap = wbfVar.a;
                HashMap hashMap2 = wbfVar.b;
                for (vbf vbfVar2 : hashMap.values()) {
                    if (vbfVar2.c && !vbfVar2.d) {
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
                p71 p71Var = (p71) obj3;
                jxb jxbVar7 = (jxb) obj2;
                tff tffVar = ((sff) obj4).i;
                if (!loa.d(flb.b, (TLEnumObject) obj) || jxbVar7 != null) {
                    tffVar.getClass();
                    z = false;
                }
                p71Var.a(Boolean.valueOf(z));
                tffVar.getClass();
                break;
            case 21:
                ArrayList arrayList12 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i18 = ((mo6) ((o6a) obj4).b).b;
                if (vector != null) {
                    ArrayList arrayList13 = new ArrayList();
                    ArrayList arrayList14 = new ArrayList();
                    for (int i19 = 0; i19 < vector.objects.size(); i19++) {
                        if (((Long) arrayList12.get(i19)).longValue() > 0) {
                            s8d b22 = gg7.w1(i18).b2((Long) arrayList12.get(i19));
                            if (b22 != null) {
                                grc grcVar = (grc) vector.objects.get(i19);
                                b22.stories_max_id = grcVar;
                                int i20 = b22.flags2;
                                if (grcVar != null) {
                                    b22.flags2 = i20 | 32;
                                } else {
                                    b22.flags2 = i20 & (-33);
                                }
                                arrayList13.add(b22);
                            }
                        } else {
                            iqb O0 = gg7.w1(i18).O0((Long) arrayList12.get(i19));
                            if (O0 != null) {
                                grc grcVar2 = (grc) vector.objects.get(i19);
                                O0.stories_max_id = grcVar2;
                                int i21 = O0.flags2;
                                if (grcVar2 != null) {
                                    O0.flags2 = i21 | 16;
                                } else {
                                    O0.flags2 = i21 & (-17);
                                }
                                arrayList14.add(O0);
                            }
                        }
                    }
                    wi7.c0(i18).s1(arrayList13, arrayList14, true, true);
                    ws7.f(i18).k(2, 0);
                    break;
                }
                break;
            case 22:
                ((j2g) obj4).n0((yjf) obj3, (v75) obj, (String) obj2);
                break;
            case 23:
                m3g m3gVar = (m3g) obj4;
                av6 av6Var = (av6) obj3;
                mcd mcdVar = (mcd) obj;
                if (((String) obj2) != null) {
                    m3gVar.d0.setLoading(false);
                    break;
                } else {
                    av6Var.a(mcdVar != null ? mcdVar.address : null);
                    break;
                }
            default:
                yq yqVar = (yq) obj4;
                String str5 = (String) obj3;
                tpd tpdVar = (tpd) obj;
                jxb jxbVar8 = (jxb) obj2;
                int i22 = yqVar.b;
                if (tpdVar != null) {
                    gg7.w1(i22).o4(tpdVar.users, false);
                    gg7.w1(i22).h4(tpdVar.chats, false);
                    mfc mfcVar = tpdVar.media;
                    if (mfcVar != null) {
                        r13 = mfcVar.webpage;
                    }
                }
                ((HashMap) yqVar.c).put(str5, r13);
                ArrayList arrayList15 = (ArrayList) ((HashMap) yqVar.d).remove(str5);
                if (arrayList15 != null) {
                    int size8 = arrayList15.size();
                    while (i4 < size8) {
                        Object obj8 = arrayList15.get(i4);
                        i4++;
                        ((rjf) obj8).a(r13, jxbVar8);
                    }
                    break;
                }
                break;
        }
    }
}
