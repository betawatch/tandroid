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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ lf7(d77 d77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, xi7 xi7Var, ml7 ml7Var) {
        this.a = (byte) 19;
        this.c = d77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = xi7Var;
        this.f = ml7Var;
    }

    private final void a() {
        fu7 fu7Var = (fu7) this.b;
        bu7 bu7Var = (bu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        fu7Var.g.remove(bu7Var);
        if (bu7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            op9.s(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                fu7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = bu7Var.b[i];
            if (bu7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                fu7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    fu7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    du7 b = du7.b(fu7Var.a);
                    String str4 = (String) fu7Var.c.get(fu7.g(message));
                    b.getClass();
                    eu7 eu7Var = new eu7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    eu7Var.a = str4;
                    eu7Var.b = tL_textWithEntities;
                    b.b.put(str3, eu7Var);
                    cu7 cu7Var = b.f;
                    if (cu7Var != null) {
                        bm.r(cu7Var);
                    }
                    cu7 cu7Var2 = new cu7(b, (byte) 0);
                    b.f = cu7Var2;
                    bm.g3(cu7Var2, 2000L);
                }
                fu7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        oj9 oj9Var;
        oj9 oj9Var2;
        l61 l61Var;
        tj9 tj9Var = (tj9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        ts1 ts1Var = tj9Var.h1;
        if ((ts1Var.getCurrentView() instanceof sj9) && (l61Var = ((sj9) ts1Var.getCurrentView()).s) != null) {
            l61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!tj9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = tj9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = kw1.Md;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (gi3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new kw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    oj9 oj9Var3 = tj9Var.q1;
                    if (oj9Var3 != null) {
                        oj9Var3.j();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (oj9Var = tj9Var.q1) != null) {
                    oj9Var.d();
                }
                tj9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                xi7.s1(tj9Var.a).n0(false);
                oj9 oj9Var4 = tj9Var.q1;
                if (oj9Var4 != null) {
                    oj9Var4.f();
                    tj9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (oj9Var2 = tj9Var.q1) != null) {
                oj9Var2.d();
                tj9Var.dismiss();
                return;
            }
            return;
        }
        ts1Var.E(ts1Var.b + 1);
        sj9 sj9Var = (sj9) ts1Var.getViewPages()[1];
        if (sj9Var != null) {
            gic gicVar = sj9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                sj9Var.b = null;
                sj9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                sj9Var.d = null;
                gicVar.h3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                sj9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                sj9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                sj9Var.c = null;
                sj9Var.d = null;
                gicVar.h3.O(false);
            }
            if (charSequence != null) {
                rp0 rp0Var = sj9Var.h;
                ((TextView) rp0Var.b).setText(charSequence);
                ((TextView) rp0Var.b).getText();
                rp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                if (gicVar != null) {
                    gicVar.h3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:301:0x0876, code lost:
    
        if (r9.creator == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0872, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0437 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lwb lwbVar;
        HashMap<String, String> hashMap;
        int i;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 3;
        int i2 = 33;
        byte b4 = 2;
        Uri uri = null;
        r14 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                xi7 xi7Var = (xi7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                hwb hwbVar = (hwb) this.e;
                File file = (File) this.f;
                String str = (String) this.h;
                if (xi7Var.L2 == null || xi7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                hwbVar.c = wallPaper.slug;
                mwb mwbVar = hwbVar.p;
                if (mwbVar != null && ((lwbVar = hwbVar.q) != null ? lwbVar.y == hwbVar : mwbVar.j0 == hwbVar)) {
                    hwbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                xi7Var.getMessagesStorage().r1(2, arrayList);
                TLRPC.PhotoSize x = hf4.x(wallPaper.document.thumbs, dv7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    vs5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", op9.l(sb, x.location.local_id, "@100_100"), ws5.c(x, wallPaper.document));
                }
                dv7.e().k(dv7.k4, wallPaper.slug);
                ArrayList arrayList2 = xi7Var.M2.s;
                if (arrayList2 == null || hwbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(zg2.e(xi7Var.currentAccount).s(hwbVar.n, str, hwbVar, null, null)));
                return;
            case 1:
                qfa qfaVar = (qfa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                qfaVar.getMessagesController().k4(arrayList3, true);
                qfaVar.getMessagesController().d4(arrayList4, true);
                qfaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    pa7 pa7Var = new pa7(qfaVar.currentAccount, (TLRPC.Message) arrayList6.get(i3), false, z4);
                    long d1 = pa7Var.d1();
                    if (d1 != 0 && (hashMap = pa7Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList6.get(i3 + 1)).grouped_id != d1)) {
                        pa7Var.k.params.put("final", "1");
                    }
                    qfaVar.j0(0L, pa7Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i4 = 0; i4 < arrayList7.size(); i4++) {
                        pa7 pa7Var2 = new pa7(qfaVar.currentAccount, (TLRPC.Message) arrayList7.get(i4), false, true);
                        pa7Var2.r1 = true;
                        qfaVar.j0(0L, pa7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((lj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (nj0) this.h, true);
                return;
            case 3:
                zw0 zw0Var = (zw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str2 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str3 = (String) this.f;
                iwb iwbVar = zw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new m41(zw0Var, iwbVar).I(R.raw.error, kh6.M0(2131753114, null), bm.O2(nwb.w0(nwb.vj, iwbVar), kh6.a0(null, null, 2131753116, str3))).j();
                            return;
                        } else {
                            new m41(zw0Var, iwbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ny7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, zw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ny7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, zw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.m0(zw0Var.getContext(), str2, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                zw0 zw0Var2 = (zw0) this.b;
                File file2 = (File) this.f;
                de deVar = (de) this.c;
                String str4 = (String) this.h;
                String str5 = (String) this.d;
                String str6 = (String) this.e;
                if (file2 == null) {
                    deVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new wx6(file2, iArr, new rg7((Object) zw0Var2, (Object) iArr, (Object) file2, (Object) deVar, (Object) str4, (Object) str5, (Object) str6, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ic6 ic6Var = (ic6) this.e;
                vy0 vy0Var = (vy0) this.f;
                iwb iwbVar2 = (iwb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str7 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str7;
                    if (str7.startsWith("https://")) {
                        str7 = str7.substring(8);
                    }
                    String str8 = str7;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ba1(frameLayout, atomicBoolean, ic6Var, str8, (byte) 0));
                    duration.addListener(new la1(atomicBoolean, ic6Var, str8));
                    duration.start();
                    new m41(vy0Var.E, iwbVar2).I(R.raw.linkbroken, kh6.M0(2131749213, null), kh6.M0(2131749214, null)).j();
                    return;
                }
                return;
            case 6:
                hh1 hh1Var = (hh1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                og1 og1Var = (og1) this.h;
                TLRPC.Chat chat = hh1Var.f;
                hh1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!we2.T(chat)) {
                            TLRPC.ChatFull N0 = hh1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b5 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b5);
                                    i = i2;
                                    byte b6 = b5;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        b5 = b6 + 1;
                                    }
                                }
                            }
                        } else {
                            xi7 messagesController = hh1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            wn6 wn6Var = (wn6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = wn6Var == null ? null : (TLRPC.ChannelParticipant) wn6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                break;
                            }
                        }
                    }
                    i = i2;
                    if (we2.x(chat, channelParticipant, 6) || we2.x(chat, channelParticipant, 7)) {
                        k10.s(null, 2131745726, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(Integer.valueOf(i));
                    }
                    k10.s(null, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                og1Var.run();
                return;
            case 7:
                kw1 kw1Var = (kw1) this.b;
                or1 or1Var = (or1) this.c;
                vd2 vd2Var = (vd2) this.d;
                String str9 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                or1Var.c(false);
                wz5 L = wz5.L(kw1Var, vd2Var);
                j2a j2aVar = new j2a(kw1Var.getParentActivity(), kw1Var.Da);
                L.p = new pn1(j2aVar, b5);
                L.b(R.drawable.msg_copy, kh6.M0(2131751724, null), new yn1(kw1Var, j2aVar, str9, b3), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new hk1(kw1Var, tL_bankCardOpenUrl2, b), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, bm.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                j2aVar.e(L);
                j2aVar.f(vd2Var, characterStyle, null, false);
                kw1Var.showDialog(j2aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                dwc dwcVar = (dwc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                pz1 pz1Var = (pz1) this.e;
                RectF rectF = (RectF) this.f;
                xx9 xx9Var = (xx9) this.h;
                cVar.getClass();
                dwcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                pz1Var.setLayoutParams(layoutParams);
                pz1Var.post(new ig7((Object) cVar, (Object) frameLayout2, (Object) pz1Var, (Object) xx9Var, (Object) dwcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xo3 xo3Var = (xo3) this.d;
                ebc ebcVar = (ebc) this.e;
                String str10 = (String) this.h;
                long[] jArr = (long[]) this.f;
                vo3[] vo3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.C((vo3) xo3Var.b)) {
                        DictationAsr.T(jArr);
                        ebcVar.b(true, str10, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.B((vo3) xo3Var.b)) {
                            DictationAsr.e0(runnableArr[0]);
                            runnableArr[0] = null;
                            ebcVar.b(false, str10, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final a35 a35Var = (a35) this.b;
                de deVar2 = (de) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                md7 md7Var = (md7) this.e;
                final glc glcVar = (glc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                deVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    md7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new m41(a35Var.c, a35Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a35Var.H0, a35Var.getContext());
                alertDialog$Builder.a.S = kh6.M0(2131749691, null);
                alertDialog$Builder.a.U = pa7.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                final de o = alertDialog$Builder.o();
                final hx3 hx3Var = o.n;
                if (hx3Var != null) {
                    hx3Var.setOnLinkPressListener(new hc6() { // from class: j25
                        @Override // hc6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            glc glcVar2 = glcVar;
                            if (glcVar2 != null) {
                                glcVar2.a(Boolean.FALSE);
                            }
                            a35.this.dismiss();
                            clickableSpan.onClick(hx3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((t85) this.b).j((TLMethod) this.c, false, (r85) this.d, (p85) this.e, (q85) this.f, (o3d) this.h);
                return;
            case 12:
                ma5 ma5Var = (ma5) this.b;
                String str11 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                u75 u75Var = (u75) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ja5 ja5Var = (ja5) this.f;
                org.telegram.ui.Wallet.c cVar2 = ma5Var.b;
                if (!TextUtils.equals(str11, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    u75Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = ja5Var.c;
                ma5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new sx4(u75Var, b2));
                return;
            case 13:
                ma5 ma5Var2 = (ma5) this.b;
                String str12 = (String) this.h;
                glc glcVar2 = (glc) this.c;
                ia5 ia5Var = (ia5) this.d;
                h85 h85Var = (h85) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str12 != null) {
                    glcVar2.a(str12);
                    return;
                } else if (!ma5Var2.A(ia5Var) || ma5Var2.i(ia5Var)) {
                    glcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    ma5Var2.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new bo1(ma5Var2, glcVar2, ia5Var, h85Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                ma5 ma5Var3 = (ma5) this.b;
                String str13 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                ja5 ja5Var2 = (ja5) this.d;
                byte[] bArr3 = ja5Var2.b;
                pg2 pg2Var = (pg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = ma5Var3.b;
                if (!TextUtils.equals(str13, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    pg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = ja5Var2.c;
                inputtonconnectoauthsession.proof = ja5Var2.d;
                pg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                ma5 ma5Var4 = (ma5) this.b;
                ia5 ia5Var2 = (ia5) this.c;
                h85 h85Var2 = (h85) this.d;
                u75 u75Var2 = (u75) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!ma5Var4.A(ia5Var2) || ma5Var4.i(ia5Var2)) {
                    ma5Var4.y(ia5Var2, h85Var2, null, 0, "Request expired or wallet changed", u75Var2);
                    return;
                } else {
                    ma5Var4.y(ia5Var2, h85Var2, jSONObject, jSONObject != null ? -1 : 0, str14, u75Var2);
                    return;
                }
            case 16:
                za5 za5Var = (za5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                np1 np1Var = (np1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                la5 la5Var = (la5) this.h;
                if (za5Var.e || za5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new tg6(bm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(kh6.V(null, null, 2131742703, spannableStringBuilder));
                np1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(la5Var, new m95((Object) za5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) la5Var, (Object) np1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(kh6.M0(2131742491, null));
                np1Var.run();
                return;
            case 17:
                ri6 ri6Var = (ri6) this.b;
                String str15 = (String) this.h;
                String str16 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                ej6.R.remove(ri6Var);
                ri6Var.K(str15, str16, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                glc glcVar3 = (glc) this.d;
                de deVar3 = (de) this.e;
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
                    mf4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (deVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = bm.q0(0, "jpg");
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
                                MediaController.M0(file3, file4, openOutputStream, zArr2);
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
                                mf4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (deVar3 != null) {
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
                        if (z3 && glcVar3 != null) {
                            bm.f3(new gt6(glcVar3, uri, b5));
                        }
                        if (deVar3 != null) {
                            bm.f3(new et6(deVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, bm.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.M0(file3, file4, fileOutputStream, zArr2);
                        fileOutputStream.close();
                        if (zArr2[0]) {
                            file6.delete();
                        } else {
                            bm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                bm.f3(new gt6(glcVar3, uri, b5));
                            }
                            if (deVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (deVar3 != null) {
                }
            case 19:
                d77 d77Var = (d77) this.c;
                String str17 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                xi7 xi7Var2 = (xi7) this.b;
                ml7 ml7Var = (ml7) this.f;
                k77 k77Var = d77Var.e;
                String str18 = k77Var.r0;
                if (str18 == null || !str18.equals(str17)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        xi7Var2.j4(user2, false, false);
                        ml7Var.o1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                k77Var.R(user);
                k77Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                iwb iwbVar3 = (iwb) this.d;
                l61 l61Var = (l61) this.e;
                z71 z71Var = (z71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new m41(x21.a(context), iwbVar3).g0(tL_error4, false);
                    return;
                }
                l61Var.setLoading(false);
                z71Var.dismiss();
                lu2.u(null, 2131746621, new m41(x21.a(context), iwbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                xi7 xi7Var3 = (xi7) this.b;
                de deVar4 = (de) this.c;
                pr1 pr1Var = (pr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (deVar4 != null) {
                    try {
                        deVar4.dismiss();
                    } catch (Exception e4) {
                        mf4.g(e4, true);
                    }
                }
                if (pr1Var != null) {
                    pr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                xi7Var3.k4(messages_messages.users, false);
                xi7Var3.d4(messages_messages.chats, false);
                xi7Var3.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new kw1(bundle), true);
                return;
            case 22:
                nt7 nt7Var = (nt7) this.b;
                wz5 wz5Var = (wz5) this.c;
                pa7 pa7Var3 = (pa7) this.d;
                String str19 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                j2a j2aVar2 = (j2a) this.f;
                wz5Var.G0 = true;
                if (!TextUtils.isEmpty(pa7Var3.z)) {
                    str19 = pa7Var3.z.toString();
                } else if (!TextUtils.isEmpty(pa7Var3.v)) {
                    str19 = pa7Var3.v.toString();
                }
                String str20 = str19;
                bm.G(nt7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str20.length() > 21 ? str20.substring(0, 21).concat("...") : str20, str20, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                j2aVar2.dismiss();
                return;
            case 23:
                nt7 nt7Var2 = (nt7) this.b;
                lu1 lu1Var = (lu1) this.c;
                ic6 ic6Var2 = (ic6) this.d;
                String str21 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                lu1Var.c(false);
                zs7 zs7Var = nt7Var2.a;
                if (zs7Var.getParentActivity() != null) {
                    wz5 L2 = wz5.L(zs7Var, ic6Var2);
                    j2a e5 = nt7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, kh6.M0(2131751724, null), new kt7(nt7Var2, e5, str21, b4), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new sk7(nt7Var2, tL_bankCardOpenUrl4, (byte) 15), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, bm.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    nt7Var2.h(e5, L2, ic6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((w88) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (e88) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                iwb iwbVar4 = (iwb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                wx9 wx9Var = (wx9) this.h;
                tj9 tj9Var = new tj9(context2, iwbVar4, 0L, bArr4);
                tj9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                tj9Var.q1 = new t7d(eVar2, context2, iwbVar4, wx9Var);
                tj9Var.show();
                return;
            case 28:
                k1a k1aVar = (k1a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                i1a i1aVar = (i1a) this.h;
                k1aVar.k = false;
                k1aVar.l = true;
                int i7 = k1aVar.a;
                xi7.s1(i7).k4(arrayList13, true);
                xi7.s1(i7).d4(arrayList14, true);
                qm.g(i7).d(arrayList15);
                ArrayList arrayList17 = k1aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                k1aVar.l();
                if (k1aVar.m) {
                    return;
                }
                i1aVar.run();
                return;
            default:
                k1a k1aVar2 = (k1a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                wn6 wn6Var2 = (wn6) this.h;
                ArrayList arrayList22 = k1aVar2.c;
                ArrayList arrayList23 = k1aVar2.i;
                int i8 = k1aVar2.a;
                xi7.s1(i8).k4(arrayList18, true);
                xi7.s1(i8).d4(arrayList19, true);
                qm.g(i8).d(arrayList20);
                for (int i9 = 0; i9 < arrayList21.size(); i9++) {
                    k1aVar2.i(((Long) arrayList21.get(i9)).longValue());
                }
                for (int i10 = 0; i10 < wn6Var2.m(); i10++) {
                    long j2 = wn6Var2.j(i10);
                    pa7 pa7Var4 = new pa7(k1aVar2.a, (TLRPC.Message) wn6Var2.n(i10), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i11 = 0; i11 < arrayList23.size(); i11++) {
                        j1a j1aVar = (j1a) arrayList23.get(i11);
                        if (j1aVar.a == j2) {
                            j1aVar.c = pa7Var4.f1();
                            j1aVar.d = pa7Var4;
                        }
                    }
                    for (int i12 = 0; i12 < arrayList22.size(); i12++) {
                        j1a j1aVar2 = (j1a) arrayList22.get(i12);
                        if (j1aVar2.a == j2) {
                            j1aVar2.c = pa7Var4.f1();
                            j1aVar2.d = pa7Var4;
                        }
                    }
                }
                k1aVar2.k();
                return;
        }
    }

    public /* synthetic */ lf7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ lf7(w88 w88Var, TLRPC.TL_error tL_error, String str, e88 e88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = w88Var;
        this.c = tL_error;
        this.h = str;
        this.d = e88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ lf7(File file, File file2, boolean[] zArr, glc glcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = glcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public /* synthetic */ lf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ lf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ lf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ lf7(Runnable[] runnableArr, boolean[] zArr, xo3 xo3Var, ebc ebcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = xo3Var;
        this.e = ebcVar;
        this.h = str;
        this.f = jArr;
    }
}
