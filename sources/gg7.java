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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.tlgen.TLMethod_wallet_tonConnectCloseSession;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ gg7(u87 u87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, pk7 pk7Var, en7 en7Var) {
        this.a = (byte) 20;
        this.c = u87Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = pk7Var;
        this.f = en7Var;
    }

    private final void a() {
        yv7 yv7Var = (yv7) this.b;
        uv7 uv7Var = (uv7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        yv7Var.g.remove(uv7Var);
        if (uv7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            nu9.s(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                yv7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = uv7Var.b[i];
            if (uv7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                yv7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    yv7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    wv7 b = wv7.b(yv7Var.a);
                    String str4 = (String) yv7Var.c.get(yv7.g(message));
                    b.getClass();
                    xv7 xv7Var = new xv7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    xv7Var.a = str4;
                    xv7Var.b = tL_textWithEntities;
                    b.b.put(str3, xv7Var);
                    vv7 vv7Var = b.f;
                    if (vv7Var != null) {
                        bm.r(vv7Var);
                    }
                    vv7 vv7Var2 = new vv7(b, (byte) 0);
                    b.f = vv7Var2;
                    bm.h3(vv7Var2, 2000L);
                }
                yv7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        im9 im9Var;
        im9 im9Var2;
        l61 l61Var;
        mm9 mm9Var = (mm9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        ks1 ks1Var = mm9Var.h1;
        if ((ks1Var.getCurrentView() instanceof lm9) && (l61Var = ((lm9) ks1Var.getCurrentView()).s) != null) {
            l61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!mm9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = mm9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = zv1.Sd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (qi3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new zv1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    im9 im9Var3 = mm9Var.q1;
                    if (im9Var3 != null) {
                        im9Var3.l();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (im9Var = mm9Var.q1) != null) {
                    im9Var.d();
                }
                mm9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                pk7.u1(mm9Var.a).n0(false);
                im9 im9Var4 = mm9Var.q1;
                if (im9Var4 != null) {
                    im9Var4.g();
                    mm9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (im9Var2 = mm9Var.q1) != null) {
                im9Var2.d();
                mm9Var.dismiss();
                return;
            }
            return;
        }
        ks1Var.E(ks1Var.b + 1);
        lm9 lm9Var = (lm9) ks1Var.getViewPages()[1];
        if (lm9Var != null) {
            pmc pmcVar = lm9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                lm9Var.b = null;
                lm9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                lm9Var.d = null;
                pmcVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                lm9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                lm9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                lm9Var.c = null;
                lm9Var.d = null;
                pmcVar.g3.O(false);
            }
            if (charSequence != null) {
                qp0 qp0Var = lm9Var.h;
                ((TextView) qp0Var.b).setText(charSequence);
                ((TextView) qp0Var.b).getText();
                qp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                if (pmcVar != null) {
                    pmcVar.g3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:280:0x07f9, code lost:
    
        if (r8.creator == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x07f5, code lost:
    
        if ((r10 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L257;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0381 A[ADDED_TO_REGION] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        n0c n0cVar;
        HashMap<String, String> hashMap;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        byte b2 = 3;
        int i2 = 33;
        byte b3 = 13;
        byte b4 = 2;
        Uri uri = null;
        r13 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                pk7 pk7Var = (pk7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                j0c j0cVar = (j0c) this.e;
                File file = (File) this.f;
                String str = (String) this.h;
                if (pk7Var.L2 == null || pk7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                j0cVar.c = wallPaper.slug;
                o0c o0cVar = j0cVar.p;
                if (o0cVar != null && ((n0cVar = j0cVar.q) != null ? n0cVar.y == j0cVar : o0cVar.j0 == j0cVar)) {
                    j0cVar.c();
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(wallPaper);
                pk7Var.getMessagesStorage().t1(2, arrayList3);
                TLRPC.PhotoSize y = uf4.y(wallPaper.document.thumbs, xw7.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    fu5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", nu9.l(sb, y.location.local_id, "@100_100"), gu5.c(y, wallPaper.document));
                }
                xw7.e().k(xw7.n4, wallPaper.slug);
                ArrayList arrayList4 = pk7Var.M2.s;
                if (arrayList4 == null || j0cVar.n == 0) {
                    return;
                }
                arrayList4.add(Integer.valueOf(hh2.e(pk7Var.currentAccount).s(j0cVar.n, str, j0cVar, null, null)));
                return;
            case 1:
                pia piaVar = (pia) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                boolean z4 = true;
                piaVar.getMessagesController().m4(arrayList5, true);
                piaVar.getMessagesController().f4(arrayList6, true);
                piaVar.getMessagesController().j4(arrayList7);
                int size = arrayList8.size();
                int i3 = 0;
                while (i3 < size) {
                    fc7 fc7Var = new fc7(piaVar.currentAccount, (TLRPC.Message) arrayList8.get(i3), false, z4);
                    long g1 = fc7Var.g1();
                    if (g1 != 0 && (hashMap = fc7Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList8.get(i3 + 1)).grouped_id != g1)) {
                        fc7Var.k.params.put("final", "1");
                    }
                    piaVar.j0(0L, fc7Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList9 != null) {
                    for (int i4 = 0; i4 < arrayList9.size(); i4++) {
                        fc7 fc7Var2 = new fc7(piaVar.currentAccount, (TLRPC.Message) arrayList9.get(i4), false, true);
                        fc7Var2.r1 = true;
                        piaVar.j0(0L, fc7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((mj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (syd) this.h, true);
                return;
            case 3:
                vw0 vw0Var = (vw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.d;
                String str2 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str3 = (String) this.f;
                k0c k0cVar = vw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new j41(vw0Var, k0cVar).I(R.raw.error, wi6.M0(2131753115, null), bm.P2(p0c.u0(p0c.pj, k0cVar), wi6.a0(null, null, 2131753117, str3))).j();
                            return;
                        } else {
                            new j41(vw0Var, k0cVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    h08.b(false, vw0Var.N, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, vw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    h08.b(false, vw0Var.N, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, vw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.m0(vw0Var.getContext(), str2, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                vw0 vw0Var2 = (vw0) this.b;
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
                    Utilities.e.b(new lz6(file2, iArr, new li7((Object) vw0Var2, (Object) iArr, (Object) file2, (Object) deVar, (Object) str4, (Object) str5, (Object) str6, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ud6 ud6Var = (ud6) this.e;
                ry0 ry0Var = (ry0) this.f;
                k0c k0cVar2 = (k0c) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str7 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str7;
                    if (str7.startsWith("https://")) {
                        str7 = str7.substring(8);
                    }
                    String str8 = str7;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ba1(frameLayout, atomicBoolean, ud6Var, str8, (byte) 0));
                    duration.addListener(new la1(atomicBoolean, ud6Var, str8));
                    duration.start();
                    new j41(ry0Var.E, k0cVar2).I(R.raw.linkbroken, wi6.M0(2131749147, null), wi6.M0(2131749148, null)).j();
                    return;
                }
                return;
            case 6:
                fh1 fh1Var = (fh1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                ng1 ng1Var = (ng1) this.h;
                TLRPC.Chat chat = fh1Var.f;
                fh1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!bf2.T(chat)) {
                            TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b5 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b5);
                                    i = i2;
                                    arrayList = arrayList12;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        arrayList12 = arrayList;
                                        b5++;
                                    }
                                }
                            }
                        } else {
                            pk7 messagesController = fh1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            kp6 kp6Var = (kp6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = kp6Var == null ? null : (TLRPC.ChannelParticipant) kp6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                arrayList = arrayList12;
                                break;
                            }
                        }
                    }
                    i = i2;
                    arrayList = arrayList12;
                    if (bf2.x(chat, channelParticipant, 6) || bf2.x(chat, channelParticipant, 7)) {
                        o40.t(null, 2131745652, arrayList10, R.drawable.msg_block2, arrayList11);
                        arrayList2 = arrayList;
                        arrayList2.add(Integer.valueOf(i));
                    } else {
                        arrayList2 = arrayList;
                    }
                    o40.t(null, 2131753715, arrayList10, R.drawable.msg_block, arrayList11);
                    arrayList2.add(35);
                }
                ng1Var.run();
                return;
            case 7:
                zv1 zv1Var = (zv1) this.b;
                er1 er1Var = (er1) this.c;
                yd2 yd2Var = (yd2) this.d;
                String str9 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                er1Var.c(false);
                g16 L = g16.L(zv1Var, yd2Var);
                g5a g5aVar = new g5a(zv1Var.getParentActivity(), zv1Var.Ia);
                L.p = new in1(g5aVar, b5);
                L.b(R.drawable.msg_copy, wi6.M0(2131751722, null), new qn1(zv1Var, g5aVar, str9, b2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList13 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList13.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList13.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new ek1(zv1Var, tL_bankCardOpenUrl2, b3), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, bm.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                g5aVar.e(L);
                g5aVar.f(yd2Var, characterStyle, null, false);
                zv1Var.showDialog(g5aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                h1d h1dVar = (h1d) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                ez1 ez1Var = (ez1) this.e;
                RectF rectF = (RectF) this.f;
                wxc wxcVar = (wxc) this.h;
                cVar.getClass();
                h1dVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ez1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                ez1Var.setLayoutParams(layoutParams);
                ez1Var.post(new di7((Object) cVar, (Object) frameLayout2, (Object) ez1Var, (Object) wxcVar, (Object) h1dVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ue3 ue3Var = (ue3) this.d;
                rfc rfcVar = (rfc) this.e;
                String str10 = (String) this.h;
                long[] jArr = (long[]) this.f;
                np3[] np3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((np3) ue3Var.b)) {
                        DictationAsr.h0(jArr);
                        rfcVar.b(true, str10, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((np3) ue3Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            rfcVar.b(false, str10, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList14 = (ArrayList) this.b;
                ojb ojbVar = (ojb) this.c;
                ue3 ue3Var2 = (ue3) this.d;
                lp3 lp3Var = (lp3) this.e;
                ejb ejbVar = (ejb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList14, ojbVar, ue3Var2, lp3Var, ejbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    zf4.e("Dictation: tinyasr: transcription failed", th);
                    if (ojbVar != null) {
                        ojbVar.close();
                    }
                    bm.g3(new uj3(zArr2, ejbVar, (byte) 12));
                    return;
                }
            case 11:
                final a45 a45Var = (a45) this.b;
                de deVar2 = (de) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ef7 ef7Var = (ef7) this.e;
                final cqc cqcVar = (cqc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                deVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    ef7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new j41(a45Var.c, a45Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a45Var.H0, a45Var.getContext());
                alertDialog$Builder.a.S = wi6.M0(2131749648, null);
                alertDialog$Builder.a.U = fc7.i0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                final de o = alertDialog$Builder.o();
                final xx3 xx3Var = o.n;
                if (xx3Var != null) {
                    xx3Var.setOnLinkPressListener(new td6() { // from class: j35
                        @Override // td6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            cqc cqcVar2 = cqcVar;
                            if (cqcVar2 != null) {
                                cqcVar2.a(Boolean.FALSE);
                            }
                            a45.this.dismiss();
                            clickableSpan.onClick(xx3Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                u95 u95Var = (u95) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                s95 s95Var = (s95) this.d;
                q95 q95Var = (q95) this.e;
                r95 r95Var = (r95) this.f;
                r8d r8dVar = (r8d) this.h;
                u95Var.p = null;
                u95Var.m(tLMethod, false, s95Var, q95Var, r95Var, r8dVar);
                return;
            case 13:
                pb5 pb5Var = (pb5) this.b;
                String str11 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                w85 w85Var = (w85) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                mb5 mb5Var = (mb5) this.f;
                org.telegram.ui.Wallet.c cVar2 = pb5Var.b;
                if (!TextUtils.equals(str11, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    w85Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                tLMethod_wallet_tonConnectCloseSession.session_id = tonconnectsession.id;
                tLMethod_wallet_tonConnectCloseSession.body = mb5Var.c;
                pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new tc((byte) 0), new ny4(w85Var, b));
                return;
            case 14:
                pb5 pb5Var2 = (pb5) this.b;
                String str12 = (String) this.h;
                cqc cqcVar2 = (cqc) this.c;
                lb5 lb5Var = (lb5) this.d;
                j95 j95Var = (j95) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.f;
                if (str12 != null) {
                    cqcVar2.a(str12);
                    return;
                } else if (!pb5Var2.A(lb5Var) || pb5Var2.i(lb5Var)) {
                    cqcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    pb5Var2.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new tc((byte) 0), new tn1(pb5Var2, cqcVar2, lb5Var, j95Var, tLMethod_wallet_sendTransfer, (byte) 5));
                    return;
                }
            case 15:
                pb5 pb5Var3 = (pb5) this.b;
                String str13 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                mb5 mb5Var2 = (mb5) this.d;
                byte[] bArr3 = mb5Var2.b;
                xg2 xg2Var = (xg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = pb5Var3.b;
                if (!TextUtils.equals(str13, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    xg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = mb5Var2.c;
                inputtonconnectoauthsession.proof = mb5Var2.d;
                xg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 16:
                pb5 pb5Var4 = (pb5) this.b;
                lb5 lb5Var2 = (lb5) this.c;
                j95 j95Var2 = (j95) this.d;
                w85 w85Var2 = (w85) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!pb5Var4.A(lb5Var2) || pb5Var4.i(lb5Var2)) {
                    pb5Var4.y(lb5Var2, j95Var2, null, 0, "Request expired or wallet changed", w85Var2);
                    return;
                } else {
                    pb5Var4.y(lb5Var2, j95Var2, jSONObject, jSONObject != null ? -1 : 0, str14, w85Var2);
                    return;
                }
            case 17:
                cc5 cc5Var = (cc5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                hp1 hp1Var = (hp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                ob5 ob5Var = (ob5) this.h;
                if (cc5Var.e || cc5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new fi6(bm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(wi6.V(null, null, 2131742590, spannableStringBuilder));
                hp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(ob5Var, new oa5((Object) cc5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) ob5Var, (Object) hp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(wi6.M0(2131742374, null));
                hp1Var.run();
                return;
            case 18:
                dk6 dk6Var = (dk6) this.b;
                String str15 = (String) this.h;
                String str16 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                qk6.R.remove(dk6Var);
                dk6Var.K(str15, str16, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                cqc cqcVar3 = (cqc) this.d;
                de deVar3 = (de) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    zf4.g(e, z);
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
                                zf4.g(e, z);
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
                        if (z3 && cqcVar3 != null) {
                            bm.g3(new bv6(cqcVar3, uri, b5));
                        }
                        if (deVar3 != null) {
                            bm.g3(new av6(deVar3, zArr4, (byte) 2));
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
                        MediaController.G0(file3, file4, fileOutputStream, zArr3);
                        fileOutputStream.close();
                        if (zArr3[0]) {
                            file6.delete();
                        } else {
                            bm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                bm.g3(new bv6(cqcVar3, uri, b5));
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
            case 20:
                u87 u87Var = (u87) this.c;
                String str17 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                pk7 pk7Var2 = (pk7) this.b;
                en7 en7Var = (en7) this.f;
                b97 b97Var = u87Var.e;
                String str18 = b97Var.r0;
                if (str18 == null || !str18.equals(str17)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        pk7Var2.l4(user2, false, false);
                        en7Var.q1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                b97Var.R(user);
                b97Var.u0 = 0;
                return;
            case 21:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                k0c k0cVar3 = (k0c) this.d;
                l61 l61Var = (l61) this.e;
                z71 z71Var = (z71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new j41(u21.a(context), k0cVar3).g0(tL_error4, false);
                    return;
                }
                l61Var.setLoading(false);
                z71Var.dismiss();
                xu2.u(null, 2131746547, new j41(u21.a(context), k0cVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 22:
                pk7 pk7Var3 = (pk7) this.b;
                de deVar4 = (de) this.c;
                fr1 fr1Var = (fr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (deVar4 != null) {
                    try {
                        deVar4.dismiss();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                }
                if (fr1Var != null) {
                    fr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                pk7Var3.m4(messages_messages.users, false);
                pk7Var3.f4(messages_messages.chats, false);
                pk7Var3.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new zv1(bundle), true);
                return;
            case 23:
                hv7 hv7Var = (hv7) this.b;
                g16 g16Var = (g16) this.c;
                fc7 fc7Var3 = (fc7) this.d;
                String str19 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                g5a g5aVar2 = (g5a) this.f;
                g16Var.G0 = true;
                if (!TextUtils.isEmpty(fc7Var3.z)) {
                    str19 = fc7Var3.z.toString();
                } else if (!TextUtils.isEmpty(fc7Var3.v)) {
                    str19 = fc7Var3.v.toString();
                }
                String str20 = str19;
                bm.G(hv7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str20.length() > 21 ? str20.substring(0, 21).concat("...") : str20, str20, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                g5aVar2.dismiss();
                return;
            case 24:
                hv7 hv7Var2 = (hv7) this.b;
                au1 au1Var = (au1) this.c;
                ud6 ud6Var2 = (ud6) this.d;
                String str21 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                au1Var.c(false);
                su7 su7Var = hv7Var2.a;
                if (su7Var.getParentActivity() != null) {
                    g16 L2 = g16.L(su7Var, ud6Var2);
                    g5a e5 = hv7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, wi6.M0(2131751722, null), new ev7(hv7Var2, e5, str21, b4), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList15 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList15.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList15.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new im7(hv7Var2, tL_bankCardOpenUrl4, (byte) 18), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, bm.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    hv7Var2.h(e5, L2, ud6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 25:
                a();
                return;
            case 26:
                ((jb8) this.b).z1((TLRPC.TL_error) this.c, (String) this.h, (qa8) this.d, (TLObject) this.e, (TLMethod_account_sendVerifyPhoneCode) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                k0c k0cVar4 = (k0c) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                ay9 ay9Var = (ay9) this.h;
                mm9 mm9Var = new mm9(context2, k0cVar4, 0L, bArr4);
                mm9Var.E0(tL_channels_sponsoredMessageReportResultChooseOption);
                mm9Var.q1 = new xcd(eVar2, context2, k0cVar4, ay9Var);
                mm9Var.show();
                return;
            default:
                h4a h4aVar = (h4a) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                ArrayList arrayList18 = (ArrayList) this.e;
                ArrayList arrayList19 = (ArrayList) this.f;
                e4a e4aVar = (e4a) this.h;
                h4aVar.k = false;
                h4aVar.l = true;
                int i7 = h4aVar.a;
                pk7.u1(i7).m4(arrayList16, true);
                pk7.u1(i7).f4(arrayList17, true);
                qm.g(i7).d(arrayList18);
                ArrayList arrayList20 = h4aVar.c;
                arrayList20.clear();
                arrayList20.addAll(arrayList19);
                h4aVar.l();
                if (h4aVar.m) {
                    return;
                }
                e4aVar.run();
                return;
        }
    }

    public /* synthetic */ gg7(vw0 vw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = vw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ gg7(jb8 jb8Var, TLRPC.TL_error tL_error, String str, qa8 qa8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        this.a = (byte) 26;
        this.b = jb8Var;
        this.c = tL_error;
        this.h = str;
        this.d = qa8Var;
        this.e = tLObject;
        this.f = tLMethod_account_sendVerifyPhoneCode;
    }

    public /* synthetic */ gg7(File file, File file2, boolean[] zArr, cqc cqcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = cqcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public /* synthetic */ gg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ gg7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ gg7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ gg7(Runnable[] runnableArr, boolean[] zArr, ue3 ue3Var, rfc rfcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = ue3Var;
        this.e = rfcVar;
        this.h = str;
        this.f = jArr;
    }
}
