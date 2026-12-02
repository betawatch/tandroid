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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cd7(i57 i57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, zg7 zg7Var, pj7 pj7Var) {
        this.a = (byte) 19;
        this.c = i57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = zg7Var;
        this.f = pj7Var;
    }

    private final void a() {
        ug9 ug9Var;
        ug9 ug9Var2;
        a61 a61Var;
        yg9 yg9Var = (yg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        is1 is1Var = yg9Var.h1;
        if ((is1Var.getCurrentView() instanceof xg9) && (a61Var = ((xg9) is1Var.getCurrentView()).s) != null) {
            a61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!yg9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = yg9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = bw1.Ed;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (uh3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new bw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    ug9 ug9Var3 = yg9Var.q1;
                    if (ug9Var3 != null) {
                        ug9Var3.j();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (ug9Var = yg9Var.q1) != null) {
                    ug9Var.e();
                }
                yg9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                zg7.s1(yg9Var.a).n0(false);
                ug9 ug9Var4 = yg9Var.q1;
                if (ug9Var4 != null) {
                    ug9Var4.g();
                    yg9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ug9Var2 = yg9Var.q1) != null) {
                ug9Var2.e();
                yg9Var.dismiss();
                return;
            }
            return;
        }
        is1Var.D(is1Var.b + 1);
        xg9 xg9Var = (xg9) is1Var.getViewPages()[1];
        if (xg9Var != null) {
            qfc qfcVar = xg9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                xg9Var.b = null;
                xg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                xg9Var.d = null;
                qfcVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                xg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                xg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                xg9Var.c = null;
                xg9Var.d = null;
                qfcVar.g3.O(false);
            }
            if (charSequence != null) {
                gp0 gp0Var = xg9Var.h;
                ((TextView) gp0Var.b).setText(charSequence);
                ((TextView) gp0Var.b).getText();
                gp0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(120.0f), TLObject.FLAG_31));
                if (qfcVar != null) {
                    qfcVar.g3.O(true);
                }
            }
        }
    }

    private final void b() {
        xy9 xy9Var = (xy9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        am6 am6Var = (am6) this.h;
        ArrayList arrayList5 = xy9Var.c;
        ArrayList arrayList6 = xy9Var.i;
        int i = xy9Var.a;
        zg7.s1(i).i4(arrayList, true);
        zg7.s1(i).b4(arrayList2, true);
        dm.g(i).d(arrayList3);
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            xy9Var.i(((Long) arrayList4.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < am6Var.m(); i3++) {
            long j = am6Var.j(i3);
            t87 t87Var = new t87(xy9Var.a, (TLRPC.Message) am6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                wy9 wy9Var = (wy9) arrayList6.get(i4);
                if (wy9Var.a == j) {
                    wy9Var.c = t87Var.e1();
                    wy9Var.d = t87Var;
                }
            }
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                wy9 wy9Var2 = (wy9) arrayList5.get(i5);
                if (wy9Var2.a == j) {
                    wy9Var2.c = t87Var.e1();
                    wy9Var2.d = t87Var;
                }
            }
        }
        xy9Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x086d, code lost:
    
        if (r10.creator == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0869, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L256;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x042e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        vtb vtbVar;
        HashMap<String, String> hashMap;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        int i2 = 33;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 2;
        Uri uri = null;
        r15 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        long j = 0;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                zg7 zg7Var = (zg7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                rtb rtbVar = (rtb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (zg7Var.J2 == null || zg7Var.K2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                rtbVar.c = wallPaper.slug;
                wtb wtbVar = rtbVar.p;
                if (wtbVar != null && ((vtbVar = rtbVar.q) != null ? vtbVar.y == rtbVar : wtbVar.j0 == rtbVar)) {
                    rtbVar.c();
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(wallPaper);
                zg7Var.getMessagesStorage().q1(2, arrayList3);
                TLRPC.PhotoSize x = qe4.x(wallPaper.document.thumbs, es7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    cr5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", dn9.l(sb, x.location.local_id, "@100_100"), dr5.c(x, wallPaper.document));
                }
                es7.e().k(es7.i4, wallPaper.slug);
                ArrayList arrayList4 = zg7Var.K2.s;
                if (arrayList4 == null || rtbVar.n == 0) {
                    return;
                }
                arrayList4.add(Integer.valueOf(qg2.e(zg7Var.currentAccount).s(rtbVar.n, str2, rtbVar, null, null)));
                return;
            case 1:
                dda ddaVar = (dda) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                boolean z4 = true;
                ddaVar.getMessagesController().i4(arrayList5, true);
                ddaVar.getMessagesController().b4(arrayList6, true);
                ddaVar.getMessagesController().f4(arrayList7);
                int size = arrayList8.size();
                int i3 = 0;
                while (i3 < size) {
                    t87 t87Var = new t87(ddaVar.currentAccount, (TLRPC.Message) arrayList8.get(i3), false, z4);
                    long c1 = t87Var.c1();
                    if (c1 != j && (hashMap = t87Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList8.get(i3 + 1)).grouped_id != c1)) {
                        t87Var.k.params.put("final", "1");
                    }
                    ddaVar.j0(j, t87Var, true);
                    i3++;
                    z4 = true;
                    j = 0;
                }
                if (arrayList9 != null) {
                    for (int i4 = 0; i4 < arrayList9.size(); i4++) {
                        t87 t87Var2 = new t87(ddaVar.currentAccount, (TLRPC.Message) arrayList9.get(i4), false, true);
                        t87Var2.r1 = true;
                        ddaVar.j0(0L, t87Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((aj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (cj0) this.h, true);
                return;
            case 3:
                ow0 ow0Var = (ow0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                stb stbVar = ow0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new b41(ow0Var, stbVar).I(R.raw.error, pf6.M0(2131753113, null), ol.M2(xtb.v0(xtb.xj, stbVar), pf6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new b41(ow0Var, stbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    sv7.b(false, ow0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, ow0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    sv7.b(false, ow0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, ow0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        qj.m0(ow0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                ow0 ow0Var2 = (ow0) this.b;
                File file2 = (File) this.f;
                pd pdVar = (pd) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    pdVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.c(new aw6(file2, iArr, new ve7((Object) ow0Var2, (Object) iArr, (Object) file2, (Object) pdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                na6 na6Var = (na6) this.e;
                ky0 ky0Var = (ky0) this.f;
                stb stbVar2 = (stb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new p91(frameLayout, atomicBoolean, na6Var, str9, (byte) 0));
                    duration.addListener(new aa1(atomicBoolean, na6Var, str9));
                    duration.start();
                    new b41(ky0Var.E, stbVar2).I(R.raw.linkbroken, pf6.M0(2131749221, null), pf6.M0(2131749222, null)).j();
                    return;
                }
                return;
            case 6:
                xg1 xg1Var = (xg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                eg1 eg1Var = (eg1) this.h;
                TLRPC.Chat chat = xg1Var.f;
                xg1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!ne2.T(chat)) {
                            TLRPC.ChatFull N0 = xg1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b5 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b5);
                                    i = i2;
                                    arrayList = arrayList10;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        arrayList10 = arrayList;
                                        b5++;
                                    }
                                }
                            }
                        } else {
                            zg7 messagesController = xg1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            am6 am6Var = (am6) messagesController.q1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = am6Var == null ? null : (TLRPC.ChannelParticipant) am6Var.f(j2);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                arrayList = arrayList10;
                                break;
                            }
                        }
                    }
                    i = i2;
                    arrayList = arrayList10;
                    if (ne2.x(chat, channelParticipant, 6) || ne2.x(chat, channelParticipant, 7)) {
                        arrayList2 = arrayList;
                        str = null;
                        z00.s(null, 2131745777, arrayList2, R.drawable.msg_block2, arrayList11);
                        arrayList12.add(Integer.valueOf(i));
                    } else {
                        arrayList2 = arrayList;
                        str = null;
                    }
                    z00.s(str, 2131753714, arrayList2, R.drawable.msg_block, arrayList11);
                    arrayList12.add(35);
                }
                eg1Var.run();
                return;
            case 7:
                bw1 bw1Var = (bw1) this.b;
                dr1 dr1Var = (dr1) this.c;
                ld2 ld2Var = (ld2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                dr1Var.c(false);
                cy5 L = cy5.L(bw1Var, ld2Var);
                wz9 wz9Var = new wz9(bw1Var.getParentActivity(), bw1Var.Da);
                L.p = new en1(wz9Var, b5);
                L.b(R.drawable.msg_copy, pf6.M0(2131751723, null), new nn1(bw1Var, wz9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList13 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList13.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList13.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new kk1(bw1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, ol.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                wz9Var.e(L);
                wz9Var.f(ld2Var, characterStyle, null, false);
                bw1Var.showDialog(wz9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                otc otcVar = (otc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                gz1 gz1Var = (gz1) this.e;
                RectF rectF = (RectF) this.f;
                bn9 bn9Var = (bn9) this.h;
                cVar.getClass();
                otcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r3[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r3[1]);
                gz1Var.setLayoutParams(layoutParams);
                gz1Var.post(new pe7((Object) cVar, (Object) frameLayout2, (Object) gz1Var, (Object) bn9Var, (Object) otcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                no3 no3Var = (no3) this.d;
                q8c q8cVar = (q8c) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                lo3[] lo3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.A((lo3) no3Var.b)) {
                        DictationAsr.P(jArr);
                        q8cVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.z((lo3) no3Var.b)) {
                            DictationAsr.a0(runnableArr[0]);
                            runnableArr[0] = null;
                            q8cVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final h15 h15Var = (h15) this.b;
                pd pdVar2 = (pd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ob7 ob7Var = (ob7) this.e;
                final qic qicVar = (qic) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                pdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    ob7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new b41(h15Var.c, h15Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h15Var.H0, h15Var.getContext());
                alertDialog$Builder.a.S = pf6.M0(2131749689, null);
                alertDialog$Builder.a.U = t87.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                final pd o = alertDialog$Builder.o();
                final xw3 xw3Var = o.n;
                if (xw3Var != null) {
                    xw3Var.setOnLinkPressListener(new ma6() { // from class: q05
                        @Override // ma6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            qic qicVar2 = qicVar;
                            if (qicVar2 != null) {
                                qicVar2.a(Boolean.FALSE);
                            }
                            h15.this.dismiss();
                            clickableSpan.onClick(xw3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((z65) this.b).j((TLMethod) this.c, false, (x65) this.d, (v65) this.e, (w65) this.f, (y0d) this.h);
                return;
            case 12:
                s85 s85Var = (s85) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                u65 u65Var = (u65) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                p85 p85Var = (p85) this.f;
                org.telegram.ui.Wallet.c cVar2 = s85Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    u65Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = p85Var.c;
                s85Var.f.sendRequestTyped(tonconnectclosesession, new pc((byte) 0), new zw4(u65Var, b));
                return;
            case 13:
                s85 s85Var2 = (s85) this.b;
                String str13 = (String) this.h;
                qic qicVar2 = (qic) this.c;
                o85 o85Var = (o85) this.d;
                m65 m65Var = (m65) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    qicVar2.a(str13);
                    return;
                } else if (!s85Var2.A(o85Var) || s85Var2.i(o85Var)) {
                    qicVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    s85Var2.f.sendRequestTyped(sendtransfer, new pc((byte) 0), new qn1(s85Var2, qicVar2, o85Var, m65Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                s85 s85Var3 = (s85) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                p85 p85Var2 = (p85) this.d;
                byte[] bArr3 = p85Var2.b;
                gg2 gg2Var = (gg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = s85Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    gg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = p85Var2.c;
                inputtonconnectoauthsession.proof = p85Var2.d;
                gg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                s85 s85Var4 = (s85) this.b;
                o85 o85Var2 = (o85) this.c;
                m65 m65Var2 = (m65) this.d;
                u65 u65Var2 = (u65) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!s85Var4.A(o85Var2) || s85Var4.i(o85Var2)) {
                    s85Var4.y(o85Var2, m65Var2, null, 0, "Request expired or wallet changed", u65Var2);
                    return;
                } else {
                    s85Var4.y(o85Var2, m65Var2, jSONObject, jSONObject != null ? -1 : 0, str15, u65Var2);
                    return;
                }
            case 16:
                f95 f95Var = (f95) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                cp1 cp1Var = (cp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                r85 r85Var = (r85) this.h;
                if (f95Var.e || f95Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new ye6(ol.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(pf6.V(null, null, 2131742756, spannableStringBuilder));
                cp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(r85Var, new s75((Object) f95Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) r85Var, (Object) cp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(pf6.M0(2131742544, null));
                cp1Var.run();
                return;
            case 17:
                wg6 wg6Var = (wg6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                jh6.R.remove(wg6Var);
                wg6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                qic qicVar3 = (qic) this.d;
                pd pdVar3 = (pd) this.e;
                boolean[] zArr3 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    ve4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (pdVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = ol.q0(0, "jpg");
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
                                MediaController.L0(file3, file4, openOutputStream, zArr2);
                                z2 = !zArr2[0];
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
                                ve4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (pdVar3 != null) {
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
                        if (z3 && qicVar3 != null) {
                            ol.d3(new jr6(qicVar3, uri, b5));
                        }
                        if (pdVar3 != null) {
                            ol.d3(new hr6(pdVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, ol.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.L0(file3, file4, fileOutputStream, zArr2);
                        fileOutputStream.close();
                        if (zArr2[0]) {
                            file6.delete();
                        } else {
                            ol.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                ol.d3(new jr6(qicVar3, uri, b5));
                            }
                            if (pdVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (pdVar3 != null) {
                }
            case 19:
                i57 i57Var = (i57) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                zg7 zg7Var2 = (zg7) this.b;
                pj7 pj7Var = (pj7) this.f;
                p57 p57Var = i57Var.e;
                String str19 = p57Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        zg7Var2.h4(user2, false, false);
                        pj7Var.n1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                p57Var.R(user);
                p57Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                stb stbVar3 = (stb) this.d;
                a61 a61Var = (a61) this.e;
                o71 o71Var = (o71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new b41(m21.a(context), stbVar3).g0(tL_error4, false);
                    return;
                }
                a61Var.setLoading(false);
                o71Var.dismiss();
                wt2.v(null, 2131746669, new b41(m21.a(context), stbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                zg7 zg7Var3 = (zg7) this.b;
                pd pdVar4 = (pd) this.c;
                er1 er1Var = (er1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (pdVar4 != null) {
                    try {
                        pdVar4.dismiss();
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                    }
                }
                if (er1Var != null) {
                    er1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                zg7Var3.i4(messages_messages.users, false);
                zg7Var3.b4(messages_messages.chats, false);
                zg7Var3.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new bw1(bundle), true);
                return;
            case 22:
                gr7 gr7Var = (gr7) this.b;
                cy5 cy5Var = (cy5) this.c;
                t87 t87Var3 = (t87) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                wz9 wz9Var2 = (wz9) this.f;
                cy5Var.y0 = true;
                if (!TextUtils.isEmpty(t87Var3.z)) {
                    str20 = t87Var3.z.toString();
                } else if (!TextUtils.isEmpty(t87Var3.v)) {
                    str20 = t87Var3.v.toString();
                }
                String str21 = str20;
                ol.G(gr7Var.a.getParentActivity(), 1000 * tL_messageEntityFormattedDate.date, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                wz9Var2.dismiss();
                return;
            case 23:
                gr7 gr7Var2 = (gr7) this.b;
                cu1 cu1Var = (cu1) this.c;
                na6 na6Var2 = (na6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                cu1Var.c(false);
                xq7 xq7Var = gr7Var2.a;
                if (xq7Var.getParentActivity() != null) {
                    cy5 L2 = cy5.L(xq7Var, na6Var2);
                    wz9 e5 = gr7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, pf6.M0(2131751723, null), new dr7(gr7Var2, e5, str22, b4), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList14 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList14.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList14.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new sp7(gr7Var2, tL_bankCardOpenUrl4, b2), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, ol.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    gr7Var2.h(e5, L2, na6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                ((b68) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (i58) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 25:
                a();
                return;
            case 26:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                stb stbVar4 = (stb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                ap9 ap9Var = (ap9) this.h;
                yg9 yg9Var = new yg9(context2, stbVar4, 0L, bArr4);
                yg9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                yg9Var.q1 = new hea(eVar2, context2, stbVar4, ap9Var);
                yg9Var.show();
                return;
            case 27:
                xy9 xy9Var = (xy9) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = (ArrayList) this.e;
                ArrayList arrayList18 = (ArrayList) this.f;
                vy9 vy9Var = (vy9) this.h;
                xy9Var.k = false;
                xy9Var.l = true;
                int i7 = xy9Var.a;
                zg7.s1(i7).i4(arrayList15, true);
                zg7.s1(i7).b4(arrayList16, true);
                dm.g(i7).d(arrayList17);
                ArrayList arrayList19 = xy9Var.c;
                arrayList19.clear();
                arrayList19.addAll(arrayList18);
                xy9Var.l();
                if (xy9Var.m) {
                    return;
                }
                vy9Var.run();
                return;
            case 28:
                b();
                return;
            default:
                h3a h3aVar = (h3a) this.b;
                Activity activity = (Activity) this.c;
                pd pdVar5 = (pd) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                byte[] bArr5 = (byte[]) this.f;
                TLRPC.User user3 = (TLRPC.User) this.h;
                h3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        pdVar5.dismiss();
                    } catch (Exception e6) {
                        ve4.g(e6, true);
                    }
                }
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject8;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = 1;
                encryptedChat.a_or_b = bArr5;
                h3aVar.getMessagesController().e4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = uh3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = h3aVar.getConnectionsManager().getCurrentTime();
                h3aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
                h3aVar.getMessagesController().y.add(tL_dialog);
                h3aVar.getMessagesController().g5(null);
                pj7 messagesStorage = h3aVar.getMessagesStorage();
                messagesStorage.a.c(new l27(messagesStorage, encryptedChat, user3, tL_dialog, (byte) 10));
                h3aVar.getNotificationCenter().k(3, new Object[0]);
                h3aVar.getNotificationCenter().k(38, encryptedChat);
                Utilities.d.c(new f1a(h3aVar, b3));
                return;
        }
    }

    public /* synthetic */ cd7(ow0 ow0Var, File file, pd pdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = ow0Var;
        this.f = file;
        this.c = pdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ cd7(b68 b68Var, TLRPC.TL_error tL_error, String str, i58 i58Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = b68Var;
        this.c = tL_error;
        this.h = str;
        this.d = i58Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ cd7(File file, File file2, boolean[] zArr, qic qicVar, pd pdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qicVar;
        this.e = pdVar;
        this.h = zArr2;
    }

    public /* synthetic */ cd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ cd7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ cd7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ cd7(Runnable[] runnableArr, boolean[] zArr, no3 no3Var, q8c q8cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = no3Var;
        this.e = q8cVar;
        this.h = str;
        this.f = jArr;
    }
}
