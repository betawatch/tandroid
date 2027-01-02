// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ h97(o27 o27Var, String str, bvb bvbVar, TLObject tLObject, rd7 rd7Var, hg7 hg7Var) {
        this.a = (byte) 21;
        this.c = o27Var;
        this.h = str;
        this.d = bvbVar;
        this.e = tLObject;
        this.b = rd7Var;
        this.f = hg7Var;
    }

    private final void a() {
        jp7 jp7Var = (jp7) this.b;
        fp7 fp7Var = (fp7) this.c;
        TLObject tLObject = (TLObject) this.d;
        bvb bvbVar = (bvb) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        jp7Var.g.remove(fp7Var);
        if (fp7Var.e) {
            return;
        }
        ArrayList<h1d> arrayList2 = tLObject instanceof vpd ? ((vpd) tLObject).result : null;
        if (bvbVar != null) {
            s98.q(bvbVar.text, new StringBuilder("news translate: "));
            String str2 = bvbVar.text;
            if (str2 != null && (str2.contains("QUOTA") || bvbVar.text.contains("PREMIUM") || bvbVar.text.contains("FLOOD"))) {
                jp7Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = fp7Var.b[i];
            if (fp7Var.c.contains(str3)) {
                a9c a9cVar = (a9c) arrayList.get(i);
                jp7Var.e.remove(str3);
                h1d h1dVar = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (h1dVar == null || TextUtils.isEmpty(h1dVar.text) || TextUtils.equals(h1dVar.text, a9cVar.message)) {
                    jp7Var.f.add(str3);
                } else {
                    a9cVar.translatedText = h1dVar;
                    a9cVar.translatedToLanguage = str;
                    hp7 b2 = hp7.b(jp7Var.a);
                    String str4 = (String) jp7Var.c.get(jp7.g(a9cVar));
                    b2.getClass();
                    ip7 ip7Var = new ip7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    ip7Var.a = str4;
                    ip7Var.b = h1dVar;
                    b2.b.put(str3, ip7Var);
                    gp7 gp7Var = b2.f;
                    if (gp7Var != null) {
                        pm.r(gp7Var);
                    }
                    gp7 gp7Var2 = new gp7(b2, b);
                    b2.f = gp7Var2;
                    pm.i3(gp7Var2, 2000L);
                }
                jp7Var.b.a(a9cVar);
            }
            i++;
        }
    }

    private final void b() {
        ((i48) this.b).G1((bvb) this.c, (String) this.h, (vz0) this.d, (TLObject) this.e, (lyd) this.f);
    }

    private final void c() {
        fc9 fc9Var;
        fc9 fc9Var2;
        e61 e61Var;
        ic9 ic9Var = (ic9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        bvb bvbVar = (bvb) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        lr1 lr1Var = ic9Var.k1;
        if ((lr1Var.getCurrentView() instanceof hc9) && (e61Var = ((hc9) lr1Var.getCurrentView()).s) != null) {
            e61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (bvbVar != null) {
                if (!ic9Var.n1 && "MESSAGE_ID_REQUIRED".equals(bvbVar.text)) {
                    long j = ic9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = ku1.Yd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (pth.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new ku1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(bvbVar.text)) {
                    fc9 fc9Var3 = ic9Var.t1;
                    if (fc9Var3 != null) {
                        fc9Var3.Z();
                    }
                } else if ("AD_EXPIRED".equals(bvbVar.text) && (fc9Var = ic9Var.t1) != null) {
                    fc9Var.i();
                }
                ic9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof rhd;
        if (!z && !(tLObject instanceof crc) && !(tLObject instanceof brc)) {
            if (tLObject instanceof qhd) {
                rd7.w1(ic9Var.a).o0(false);
                fc9 fc9Var4 = ic9Var.t1;
                if (fc9Var4 != null) {
                    fc9Var4.x();
                    ic9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof shd) || (tLObject instanceof drc)) && (fc9Var2 = ic9Var.t1) != null) {
                fc9Var2.i();
                ic9Var.dismiss();
                return;
            }
            return;
        }
        lr1Var.E(lr1Var.b + 1);
        hc9 hc9Var = (hc9) lr1Var.getViewPages()[1];
        if (hc9Var != null) {
            ogf ogfVar = hc9Var.f;
            if (tLObject instanceof crc) {
                hc9Var.b = null;
                hc9Var.c = (crc) tLObject;
                hc9Var.d = null;
                ogfVar.j3.O(false);
            } else if (tLObject instanceof brc) {
                hc9Var.b((brc) tLObject);
            } else if (z) {
                hc9Var.b = (rhd) tLObject;
                hc9Var.c = null;
                hc9Var.d = null;
                ogfVar.j3.O(false);
            }
            if (charSequence != null) {
                up0 up0Var = hc9Var.h;
                ((TextView) up0Var.b).setText(charSequence);
                ((TextView) up0Var.b).getText();
                up0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_31));
                if (ogfVar != null) {
                    ogfVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x07ea, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0823, code lost:
    
        if (r9.creator != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x081f, code lost:
    
        if ((r11 instanceof unb) == false) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x028e -> B:79:0x0291). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cve cveVar;
        HashMap<String, String> hashMap;
        String str;
        xnb xnbVar;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        byte b2 = 29;
        byte b3 = 2;
        Uri uri = null;
        r14 = null;
        w8d w8dVar = null;
        r14 = null;
        r14 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        byte b4 = 1;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.b;
                mbd mbdVar = (mbd) this.c;
                obd obdVar = (obd) this.d;
                zue zueVar = (zue) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (rd7Var.O2 == null || rd7Var.P2.s == null || mbdVar == null) {
                    return;
                }
                mbdVar.settings = obdVar;
                mbdVar.flags |= 4;
                zueVar.c = mbdVar.slug;
                dve dveVar = zueVar.p;
                if (dveVar != null && ((cveVar = zueVar.q) != null ? cveVar.y == zueVar : dveVar.m0 == zueVar)) {
                    zueVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(mbdVar);
                rd7Var.getMessagesStorage().v1(2, arrayList);
                qnc y = sc4.y(mbdVar.document.thumbs, jq7.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    uo5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", dja.k(sb, y.location.local_id, "@100_100"), vo5.c(y, mbdVar.document));
                }
                jq7.e().k(jq7.o4, mbdVar.slug);
                ArrayList arrayList2 = rd7Var.P2.s;
                if (arrayList2 == null || zueVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(le2.e(rd7Var.currentAccount).s(zueVar.n, str2, zueVar, null, null)));
                return;
            case 1:
                u6a u6aVar = (u6a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                u6aVar.getMessagesController().o4(arrayList3, true);
                u6aVar.getMessagesController().h4(arrayList4, true);
                u6aVar.getMessagesController().l4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    n57 n57Var = new n57(u6aVar.currentAccount, (a9c) arrayList6.get(i), false, z4);
                    long h1 = n57Var.h1();
                    if (h1 != 0 && (hashMap = n57Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((a9c) arrayList6.get(i + 1)).grouped_id != h1)) {
                        n57Var.k.params.put("final", "1");
                    }
                    u6aVar.j0(0L, n57Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        n57 n57Var2 = new n57(u6aVar.currentAccount, (a9c) arrayList7.get(i2), false, true);
                        n57Var2.r1 = true;
                        u6aVar.j0(0L, n57Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((vj0) this.b).l((Activity) this.c, (l5) this.d, (r5c) this.e, (List) this.f, (vsg) this.h, true);
                return;
            case 3:
                sw0 sw0Var = (sw0) this.b;
                File file2 = (File) this.f;
                bf bfVar = (bf) this.c;
                String str3 = (String) this.h;
                String str4 = (String) this.d;
                String str5 = (String) this.e;
                if (file2 == null) {
                    bfVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new ar6((Object) file2, (Object) iArr, (Object) new lb7((Object) sw0Var, (Object) iArr, (Object) file2, (Object) bfVar, (Object) str3, (Object) str4, (Object) str5, (byte) 4), (byte) 28));
                    return;
                }
            case 4:
                sw0 sw0Var2 = (sw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                lee leeVar = (lee) this.d;
                String str6 = (String) this.h;
                bvb bvbVar = (bvb) this.e;
                String str7 = (String) this.f;
                ave aveVar = sw0Var2.e;
                if (tLObject == null) {
                    if (bvbVar != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                            new d41(sw0Var2, aveVar).I(R.raw.error, md6.M0(2131753083, null), pm.Q2(eve.u0(eve.pj, aveVar), md6.a0(null, null, 2131753085, str7))).j();
                            return;
                        } else {
                            new d41(sw0Var2, aveVar).f0(bvbVar, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof v8d) {
                    q5i.b(false, sw0Var2.Q, leeVar, (v8d) tLObject, null, null, null, false, sw0Var2);
                    return;
                } else if (tLObject instanceof t8d) {
                    q5i.b(false, sw0Var2.Q, leeVar, (t8d) tLObject, null, null, null, false, sw0Var2);
                    return;
                } else {
                    if (tLObject instanceof u8d) {
                        sk.m0(sw0Var2.getContext(), str6, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                x76 x76Var = (x76) this.e;
                ny0 ny0Var = (ny0) this.f;
                ave aveVar2 = (ave) this.h;
                if (tLObject2 instanceof gsd) {
                    String str8 = ((gsd) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new q91(frameLayout, atomicBoolean, x76Var, str9, (byte) 0));
                    duration.addListener(new k8(atomicBoolean, x76Var, str9));
                    duration.start();
                    new d41(ny0Var.H, aveVar2).I(R.raw.linkbroken, md6.M0(2131749117, null), md6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                pg1 pg1Var = (pg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                bg1 bg1Var = (bg1) this.h;
                jlb jlbVar = pg1Var.f;
                pg1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof umc) {
                        if (lc2.T(jlbVar)) {
                            rd7 messagesController = pg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            xj6 xj6Var = (xj6) messagesController.v1.f(jlbVar.id);
                            TLRPC.ChannelParticipant channelParticipant2 = xj6Var == null ? null : (TLRPC.ChannelParticipant) xj6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            nlb P0 = pg1Var.getMessagesController().P0(jlbVar.id);
                            if (P0 != null && (xnbVar = P0.participants) != null) {
                                int size2 = xnbVar.participants.size();
                                while (true) {
                                    if (b5 < size2) {
                                        qnb qnbVar = P0.participants.participants.get(b5);
                                        if (qnbVar.user_id == channelParticipant.peer.user_id) {
                                            if (!(qnbVar instanceof snb)) {
                                                break;
                                            }
                                        } else {
                                            b5++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (lc2.x(jlbVar, channelParticipant, 6) || lc2.x(jlbVar, channelParticipant, 7)) {
                        str = null;
                        b50.t(null, 2131745591, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    b50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                bg1Var.run();
                return;
            case 7:
                ku1 ku1Var = (ku1) this.b;
                mq1 mq1Var = (mq1) this.c;
                nb2 nb2Var = (nb2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                mq1Var.c(false);
                uv5 L = uv5.L(ku1Var, nb2Var);
                fu9 fu9Var = new fu9(ku1Var.getParentActivity(), ku1Var.Na);
                L.p = new pm1(fu9Var, b5);
                L.b(R.drawable.msg_copy, md6.M0(2131751689, null), new pn1(ku1Var, fu9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof cqd) {
                    cqd cqdVar = (cqd) tLObject3;
                    ArrayList<ufb> arrayList11 = cqdVar.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        ufb ufbVar = arrayList11.get(i3);
                        i3++;
                        ufb ufbVar2 = ufbVar;
                        L.b(R.drawable.msg_payment_card, ufbVar2.name, new qi1(ku1Var, ufbVar2, (byte) 10), false);
                    }
                    if (!TextUtils.isEmpty(cqdVar.title)) {
                        L.k();
                        L.p(13, pm.M(200.0f), cqdVar.title);
                    }
                }
                fu9Var.e(L);
                fu9Var.f(nb2Var, characterStyle, null, false);
                ku1Var.showDialog(fu9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                jwf jwfVar = (jwf) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                sx1 sx1Var = (sx1) this.e;
                RectF rectF = (RectF) this.f;
                owf owfVar = (owf) this.h;
                cVar.getClass();
                jwfVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                sx1Var.setLayoutParams(layoutParams);
                sx1Var.post(new ib7((Object) cVar, (Object) frameLayout2, (Object) sx1Var, (Object) owfVar, (Object) jwfVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qg2 qg2Var = (qg2) this.d;
                j9f j9fVar = (j9f) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                ym3[] ym3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.N((ym3) qg2Var.b)) {
                        DictationAsr.g0(jArr);
                        j9fVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.M((ym3) qg2Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            j9fVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                a5b a5bVar = (a5b) this.c;
                qg2 qg2Var2 = (qg2) this.d;
                wm3 wm3Var = (wm3) this.e;
                r4b r4bVar = (r4b) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.G0(arrayList12, a5bVar, qg2Var2, wm3Var, r4bVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    xc4.e("Dictation: tinyasr: transcription failed", th);
                    if (a5bVar != null) {
                        a5bVar.close();
                    }
                    pm.h3(new fe3(zArr2, r4bVar, (byte) 15));
                    return;
                }
            case 11:
                final h05 h05Var = (h05) this.b;
                bf bfVar2 = (bf) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                h87 h87Var = (h87) this.e;
                final xjf xjfVar = (xjf) this.f;
                bvb bvbVar2 = (bvb) this.h;
                bfVar2.dismiss();
                if (tLObject4 instanceof fqd) {
                    h87Var.run();
                    return;
                }
                if (!(tLObject4 instanceof eqd)) {
                    if (bvbVar2 != null) {
                        new d41(h05Var.c, h05Var.K0).f0(bvbVar2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h05Var.K0, h05Var.getContext());
                alertDialog$Builder.a.V = md6.M0(2131749614, null);
                alertDialog$Builder.a.X = n57.i0(((eqd) tLObject4).reason, false);
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                final bf o = alertDialog$Builder.o();
                final qv3 qv3Var = o.n;
                if (qv3Var != null) {
                    qv3Var.setOnLinkPressListener(new w76() { // from class: rz4
                        @Override // w76
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            xjf xjfVar2 = xjfVar;
                            if (xjfVar2 != null) {
                                xjfVar2.a(Boolean.FALSE);
                            }
                            h05.this.dismiss();
                            clickableSpan.onClick(qv3Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                l65 l65Var = (l65) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                j65 j65Var = (j65) this.d;
                g65 g65Var = (g65) this.e;
                i65 i65Var = (i65) this.f;
                o3g o3gVar = (o3g) this.h;
                l65Var.u = null;
                l65Var.n(tLMethod, false, j65Var, g65Var, i65Var, o3gVar);
                return;
            case 13:
                e85 e85Var = (e85) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                m55 m55Var = (m55) this.d;
                y1d y1dVar = (y1d) this.e;
                f8a f8aVar = (f8a) this.f;
                org.telegram.ui.Wallet.c cVar2 = e85Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    m55Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                noe noeVar = new noe();
                noeVar.session_id = y1dVar.id;
                noeVar.body = (byte[]) f8aVar.c;
                e85Var.f.sendRequestTyped(noeVar, new mc(b5), new zu4(m55Var, b));
                return;
            case 14:
                e85 e85Var2 = (e85) this.b;
                String str13 = (String) this.h;
                xjf xjfVar2 = (xjf) this.c;
                b85 b85Var = (b85) this.d;
                z55 z55Var = (z55) this.e;
                joe joeVar = (joe) this.f;
                if (str13 != null) {
                    xjfVar2.a(str13);
                    return;
                } else if (!e85Var2.A(b85Var) || e85Var2.i(b85Var)) {
                    xjfVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    e85Var2.f.sendRequestTyped(joeVar, new mc(b5), new um1(e85Var2, xjfVar2, b85Var, z55Var, joeVar, (byte) 5));
                    return;
                }
            case 15:
                e85 e85Var3 = (e85) this.b;
                b85 b85Var2 = (b85) this.c;
                z55 z55Var2 = (z55) this.d;
                m55 m55Var2 = (m55) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!e85Var3.A(b85Var2) || e85Var3.i(b85Var2)) {
                    e85Var3.y(b85Var2, z55Var2, null, 0, "Request expired or wallet changed", m55Var2);
                    return;
                } else {
                    e85Var3.y(b85Var2, z55Var2, jSONObject, jSONObject != null ? -1 : 0, str14, m55Var2);
                    return;
                }
            case 16:
                e85 e85Var4 = (e85) this.b;
                String str15 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                f8a f8aVar2 = (f8a) this.d;
                byte[] bArr3 = (byte[]) f8aVar2.b;
                de2 de2Var = (de2) this.e;
                y1d y1dVar2 = (y1d) this.f;
                org.telegram.ui.Wallet.c cVar3 = e85Var4.b;
                if (!TextUtils.equals(str15, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    de2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                f6c f6cVar = new f6c();
                f6cVar.session_id = y1dVar2.id;
                f6cVar.challenge_answer = bArr3;
                f6cVar.body = (byte[]) f8aVar2.c;
                f6cVar.proof = (ccd) f8aVar2.d;
                de2Var.a(f6cVar, null);
                return;
            case 17:
                r85 r85Var = (r85) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                po1 po1Var = (po1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                d85 d85Var = (d85) this.h;
                if (r85Var.e || r85Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new hc6(pm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(md6.V(null, null, 2131742463, spannableStringBuilder));
                po1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(d85Var, new e75(r85Var, iArr2, cVar4, textView, d85Var, po1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(md6.M0(2131742247, null));
                po1Var.run();
                return;
            case 18:
                re6 re6Var = (re6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                gfc gfcVar = (gfc) this.d;
                gfc gfcVar2 = (gfc) this.e;
                Location location = (Location) this.f;
                df6.U.remove(re6Var);
                re6Var.K(str16, str17, gfcVar, gfcVar2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                xjf xjfVar3 = (xjf) this.d;
                bf bfVar3 = (bf) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    xc4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (bfVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = pm.q0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z = true;
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("mime_type", "image/jpeg");
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.G0(file3, file4, openOutputStream, zArr3);
                                z2 = !zArr3[0];
                            } finally {
                            }
                        } else {
                            z2 = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                xc4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (bfVar3 != null) {
                                }
                            }
                        }
                        if (z2) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z3 = z2;
                        if (z3 && xjfVar3 != null) {
                            pm.h3(new ep6(xjfVar3, uri, b5));
                        }
                        if (bfVar3 != null) {
                            pm.h3(new dp6(bfVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, pm.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.G0(file3, file4, fileOutputStream, zArr3);
                        fileOutputStream.close();
                        if (zArr3[0]) {
                            file6.delete();
                        } else {
                            pm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                pm.h3(new ep6(xjfVar3, uri, b5));
                            }
                            if (bfVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (bfVar3 != null) {
                }
            case 20:
                n57 n57Var3 = (n57) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                bf bfVar4 = (bf) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                sl1 sl1Var = (sl1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = p8i.a(n57Var3, file7, atomicBoolean2, new ge(bfVar4, b4));
                if (!atomicBoolean2.get()) {
                    if (a != null) {
                        file7 = a;
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            uri2 = MediaController.c0(1, file7, null);
                        } else {
                            File file8 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                            file8.mkdirs();
                            File file9 = new File(file8, pm.q0(1, "mp4"));
                            if (pm.E(file7, file9)) {
                                pm.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        xc4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                pm.h3(new x95((Object) zArr5, (Object) bfVar4, (Object) uri3, (Object) sl1Var, (byte) 25));
                return;
            case 21:
                o27 o27Var = (o27) this.c;
                String str18 = (String) this.h;
                bvb bvbVar3 = (bvb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                rd7 rd7Var2 = (rd7) this.b;
                hg7 hg7Var = (hg7) this.f;
                u27 u27Var = (u27) o27Var.f;
                String str19 = u27Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (bvbVar3 == null) {
                    mid midVar = (mid) tLObject5;
                    if (!midVar.users.isEmpty()) {
                        w8d w8dVar2 = midVar.users.get(0);
                        rd7Var2.n4(w8dVar2, false, false);
                        hg7Var.s1(midVar.users, null, true, true);
                        w8dVar = w8dVar2;
                    }
                }
                u27Var.R(w8dVar);
                u27Var.x0 = 0;
                return;
            case 22:
                bvb bvbVar4 = (bvb) this.b;
                Context context = (Context) this.c;
                ave aveVar3 = (ave) this.d;
                e61 e61Var = (e61) this.e;
                r71 r71Var = (r71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (bvbVar4 != null) {
                    new d41(r21.a(context), aveVar3).f0(bvbVar4, false);
                    return;
                }
                e61Var.setLoading(false);
                r71Var.dismiss();
                sr2.u(null, 2131746486, new d41(r21.a(context), aveVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                rd7 rd7Var3 = (rd7) this.b;
                bf bfVar5 = (bf) this.c;
                nq1 nq1Var = (nq1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (bfVar5 != null) {
                    try {
                        bfVar5.dismiss();
                    } catch (Exception e5) {
                        xc4.g(e5, true);
                    }
                }
                if (nq1Var != null) {
                    nq1Var.c(false);
                }
                und undVar = (und) tLObject6;
                rd7Var3.o4(undVar.users, false);
                rd7Var3.h4(undVar.chats, false);
                rd7Var3.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                eVar.presentFragment(new ku1(bundle), true);
                return;
            case 24:
                m7g m7gVar = (m7g) this.b;
                uv5 uv5Var = (uv5) this.c;
                n57 n57Var4 = (n57) this.d;
                String str20 = (String) this.h;
                kdc kdcVar = (kdc) this.e;
                fu9 fu9Var2 = (fu9) this.f;
                uv5Var.J0 = true;
                if (n57Var4 != null) {
                    if (!TextUtils.isEmpty(n57Var4.z)) {
                        str20 = n57Var4.z.toString();
                    } else if (!TextUtils.isEmpty(n57Var4.v)) {
                        str20 = n57Var4.v.toString();
                    }
                }
                String str21 = str20;
                pm.G(((e) m7gVar.b).getParentActivity(), kdcVar.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (kdcVar.long_time || kdcVar.short_time) ? false : true);
                fu9Var2.dismiss();
                return;
            case 25:
                m7g m7gVar2 = (m7g) this.b;
                fv fvVar = (fv) this.c;
                x76 x76Var2 = (x76) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                fvVar.c(false);
                e eVar2 = (e) m7gVar2.b;
                if (eVar2.getParentActivity() != null) {
                    uv5 L2 = uv5.L(eVar2, x76Var2);
                    fu9 L3 = m7gVar2.L(L2);
                    L2.b(R.drawable.msg_copy, md6.M0(2131751689, null), new mo7(m7gVar2, L3, str22, b3), false);
                    if (tLObject7 instanceof cqd) {
                        cqd cqdVar2 = (cqd) tLObject7;
                        ArrayList<ufb> arrayList13 = cqdVar2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            ufb ufbVar3 = arrayList13.get(i4);
                            i4++;
                            ufb ufbVar4 = ufbVar3;
                            L2.b(R.drawable.msg_payment_card, ufbVar4.name, new kd7(m7gVar2, ufbVar4, b2), false);
                        }
                        if (!TextUtils.isEmpty(cqdVar2.title)) {
                            L2.k();
                            L2.p(13, pm.M(200.0f), cqdVar2.title);
                        }
                    }
                    m7gVar2.j0(L3, L2, x76Var2, characterStyle2, null);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                rhd rhdVar = (rhd) this.b;
                Context context2 = (Context) this.c;
                ave aveVar4 = (ave) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar3 = (e) this.f;
                hf9 hf9Var = (hf9) this.h;
                ic9 ic9Var = new ic9(context2, aveVar4, 0L, bArr4);
                ic9Var.F0(rhdVar);
                ic9Var.t1 = new f8a(eVar3, context2, aveVar4, hf9Var, false);
                ic9Var.show();
                return;
        }
    }

    public /* synthetic */ h97(sw0 sw0Var, File file, bf bfVar, String str, String str2, String str3) {
        this.a = (byte) 3;
        this.b = sw0Var;
        this.f = file;
        this.c = bfVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ h97(n57 n57Var, File file, AtomicBoolean atomicBoolean, bf bfVar, boolean[] zArr, sl1 sl1Var) {
        this.a = (byte) 20;
        this.b = n57Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = bfVar;
        this.e = zArr;
        this.h = sl1Var;
    }

    public /* synthetic */ h97(i48 i48Var, bvb bvbVar, String str, vz0 vz0Var, TLObject tLObject, lyd lydVar) {
        this.a = (byte) 27;
        this.b = i48Var;
        this.c = bvbVar;
        this.h = str;
        this.d = vz0Var;
        this.e = tLObject;
        this.f = lydVar;
    }

    public /* synthetic */ h97(File file, File file2, boolean[] zArr, xjf xjfVar, bf bfVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = xjfVar;
        this.e = bfVar;
        this.h = zArr2;
    }

    public /* synthetic */ h97(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ h97(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ h97(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ h97(Runnable[] runnableArr, boolean[] zArr, qg2 qg2Var, j9f j9fVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = qg2Var;
        this.e = j9fVar;
        this.h = str;
        this.f = jArr;
    }
}
