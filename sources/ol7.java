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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ol7(ge7 ge7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, cq7 cq7Var, qs7 qs7Var) {
        this.a = (byte) 21;
        this.c = ge7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = cq7Var;
        this.f = qs7Var;
    }

    private final void a() {
        w18 w18Var = (w18) this.b;
        r18 r18Var = (r18) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        w18Var.g.remove(r18Var);
        if (r18Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            hd9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                w18Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = r18Var.b[i];
            if (r18Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                w18Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    w18Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    u18 b2 = u18.b(w18Var.a);
                    String str4 = (String) w18Var.c.get(w18.g(message));
                    b2.getClass();
                    v18 v18Var = new v18();
                    if (str4 == null) {
                        str4 = "";
                    }
                    v18Var.a = str4;
                    v18Var.b = tL_textWithEntities;
                    b2.b.put(str3, v18Var);
                    s18 s18Var = b2.f;
                    if (s18Var != null) {
                        cn.r(s18Var);
                    }
                    s18 s18Var2 = new s18(b2, b);
                    b2.f = s18Var2;
                    cn.h3(s18Var2, 2000L);
                }
                w18Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ((wg8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (dg8) this.d, (TLObject) this.e, (TLMethod_account_sendVerifyPhoneCode) this.f);
    }

    private final void c() {
        cs9 cs9Var;
        cs9 cs9Var2;
        d81 d81Var;
        gs9 gs9Var = (gs9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        eu1 eu1Var = gs9Var.k1;
        if ((eu1Var.getCurrentView() instanceof fs9) && (d81Var = ((fs9) eu1Var.getCurrentView()).s) != null) {
            d81Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!gs9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = gs9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = wx1.Xd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (im3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new wx1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    cs9 cs9Var3 = gs9Var.t1;
                    if (cs9Var3 != null) {
                        cs9Var3.l();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (cs9Var = gs9Var.t1) != null) {
                    cs9Var.e();
                }
                gs9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                cq7.w1(gs9Var.a).o0(false);
                cs9 cs9Var4 = gs9Var.t1;
                if (cs9Var4 != null) {
                    cs9Var4.f();
                    gs9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (cs9Var2 = gs9Var.t1) != null) {
                cs9Var2.e();
                gs9Var.dismiss();
                return;
            }
            return;
        }
        eu1Var.E(eu1Var.b + 1);
        fs9 fs9Var = (fs9) eu1Var.getViewPages()[1];
        if (fs9Var != null) {
            ptc ptcVar = fs9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                fs9Var.b = null;
                fs9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                fs9Var.d = null;
                ptcVar.j3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                fs9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                fs9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                fs9Var.c = null;
                fs9Var.d = null;
                ptcVar.j3.O(false);
            }
            if (charSequence != null) {
                hr0 hr0Var = fs9Var.h;
                ((TextView) hr0Var.b).setText(charSequence);
                ((TextView) hr0Var.b).getText();
                hr0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), TLObject.FLAG_31));
                if (ptcVar != null) {
                    ptcVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x07c9, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0802, code lost:
    
        if (r9.creator != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x07fe, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L270;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0289 -> B:77:0x028c). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        b7c b7cVar;
        HashMap<String, String> hashMap;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 27;
        byte b4 = 2;
        Uri uri = null;
        r9 = null;
        TLRPC.User user = null;
        r9 = null;
        r9 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        long j = 0;
        boolean z4 = true;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                y6c y6cVar = (y6c) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (cq7Var.O2 == null || cq7Var.P2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                y6cVar.c = wallPaper.slug;
                c7c c7cVar = y6cVar.p;
                if (c7cVar != null && ((b7cVar = y6cVar.q) != null ? b7cVar.y == y6cVar : c7cVar.m0 == y6cVar)) {
                    y6cVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                cq7Var.getMessagesStorage().t1(2, arrayList);
                TLRPC.PhotoSize y = mk4.y(wallPaper.document.thumbs, v28.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    sz5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", bxb.j(sb, y.location.local_id, "@100_100"), tz5.c(y, wallPaper.document));
                }
                v28.e().k(v28.o4, wallPaper.slug);
                ArrayList arrayList2 = cq7Var.P2.s;
                if (arrayList2 == null || y6cVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(mj2.e(cq7Var.currentAccount).s(y6cVar.n, str2, y6cVar, null, null)));
                return;
            case 1:
                epa epaVar = (epa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z5 = true;
                epaVar.getMessagesController().p4(arrayList3, true);
                epaVar.getMessagesController().i4(arrayList4, true);
                epaVar.getMessagesController().m4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    qh7 qh7Var = new qh7(epaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z5);
                    long g1 = qh7Var.g1();
                    if (g1 != j && (hashMap = qh7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != g1)) {
                        qh7Var.k.params.put("final", "1");
                    }
                    epaVar.j0(j, qh7Var, true);
                    i++;
                    z5 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        qh7 qh7Var2 = new qh7(epaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        qh7Var2.r1 = true;
                        epaVar.j0(0L, qh7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((yk0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (v6e) this.h, true);
                return;
            case 3:
                ly0 ly0Var = (ly0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                z6c z6cVar = ly0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new b61(ly0Var, z6cVar).I(R.raw.error, uo6.M0(2131753083, null), cn.P2(d7c.u0(d7c.pj, z6cVar), uo6.a0(null, null, 2131753085, str4))).j();
                            return;
                        } else {
                            new b61(ly0Var, z6cVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    f68.b(false, ly0Var.Q, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, ly0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    f68.b(false, ly0Var.Q, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, ly0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        el.m0(ly0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                ly0 ly0Var2 = (ly0) this.b;
                File file2 = (File) this.f;
                ef efVar = (ef) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    efVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new z47(file2, iArr, new xn7((Object) ly0Var2, (Object) iArr, (Object) file2, (Object) efVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), b3));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                tj6 tj6Var = (tj6) this.e;
                h01 h01Var = (h01) this.f;
                z6c z6cVar2 = (z6c) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new sb1(frameLayout, atomicBoolean, tj6Var, str9, (byte) 0));
                    duration.addListener(new cc1(atomicBoolean, tj6Var, str9));
                    duration.start();
                    new b61(h01Var.H, z6cVar2).I(R.raw.linkbroken, uo6.M0(2131749117, null), uo6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                yi1 yi1Var = (yi1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                gi1 gi1Var = (gi1) this.h;
                TLRPC.Chat chat = yi1Var.f;
                yi1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (fh2.T(chat)) {
                            cq7 messagesController = yi1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            jv6 jv6Var = (jv6) messagesController.v1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = jv6Var == null ? null : (TLRPC.ChannelParticipant) jv6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull P0 = yi1Var.getMessagesController().P0(chat.id);
                            if (P0 != null && (chatParticipants = P0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (true) {
                                    if (b5 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(b5);
                                        if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                            if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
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
                    if (fh2.x(chat, channelParticipant, 6) || fh2.x(chat, channelParticipant, 7)) {
                        str = null;
                        y50.t(null, 2131745624, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    y50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                gi1Var.run();
                return;
            case 7:
                wx1 wx1Var = (wx1) this.b;
                at1 at1Var = (at1) this.c;
                dg2 dg2Var = (dg2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                at1Var.c(false);
                d76 L = d76.L(wx1Var, dg2Var);
                qba qbaVar = new qba(wx1Var.getParentActivity(), wx1Var.Ma);
                L.p = new dp1(qbaVar, b5);
                L.b(R.drawable.msg_copy, uo6.M0(2131751689, null), new lp1(wx1Var, qbaVar, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new bl1(wx1Var, tL_bankCardOpenUrl2, b), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, cn.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                qbaVar.e(L);
                qbaVar.f(dg2Var, characterStyle, null, false);
                wx1Var.showDialog(qbaVar);
                return;
            case 8:
                c cVar = (c) this.b;
                j9d j9dVar = (j9d) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                f12 f12Var = (f12) this.e;
                RectF rectF = (RectF) this.f;
                p9d p9dVar = (p9d) this.h;
                cVar.getClass();
                j9dVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f12Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                f12Var.setLayoutParams(layoutParams);
                f12Var.post(new rn7((Object) cVar, (Object) frameLayout2, (Object) f12Var, (Object) p9dVar, (Object) j9dVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                z63 z63Var = (z63) this.d;
                hmc hmcVar = (hmc) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                dt3[] dt3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((dt3) z63Var.b)) {
                        DictationAsr.h0(jArr);
                        hmcVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((dt3) z63Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            hmcVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                jqb jqbVar = (jqb) this.c;
                z63 z63Var2 = (z63) this.d;
                bt3 bt3Var = (bt3) this.e;
                aqb aqbVar = (aqb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, jqbVar, z63Var2, bt3Var, aqbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    rk4.e("Dictation: tinyasr: transcription failed", th);
                    if (jqbVar != null) {
                        jqbVar.close();
                    }
                    cn.g3(new bk3(zArr2, aqbVar, (byte) 15));
                    return;
                }
            case 11:
                final b95 b95Var = (b95) this.b;
                ef efVar2 = (ef) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                pk7 pk7Var = (pk7) this.e;
                final cxc cxcVar = (cxc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                efVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    pk7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new b61(b95Var.c, b95Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b95Var.K0, b95Var.getContext());
                alertDialog$Builder.a.V = uo6.M0(2131749614, null);
                alertDialog$Builder.a.X = qh7.i0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                final ef o = alertDialog$Builder.o();
                final w14 w14Var = o.n;
                if (w14Var != null) {
                    w14Var.setOnLinkPressListener(new sj6() { // from class: j85
                        @Override // sj6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            cxc cxcVar2 = cxcVar;
                            if (cxcVar2 != null) {
                                cxcVar2.a(Boolean.FALSE);
                            }
                            b95.this.dismiss();
                            clickableSpan.onClick(w14Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                hf5 hf5Var = (hf5) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                ff5 ff5Var = (ff5) this.d;
                df5 df5Var = (df5) this.e;
                ef5 ef5Var = (ef5) this.f;
                ygd ygdVar = (ygd) this.h;
                hf5Var.p = null;
                hf5Var.m(tLMethod, false, ff5Var, df5Var, ef5Var, ygdVar);
                return;
            case 13:
                bh5 bh5Var = (bh5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                fe5 fe5Var = (fe5) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                yg5 yg5Var = (yg5) this.f;
                org.telegram.ui.Wallet.c cVar2 = bh5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    fe5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                tLMethod_wallet_tonConnectCloseSession.session_id = tonconnectsession.id;
                tLMethod_wallet_tonConnectCloseSession.body = yg5Var.c;
                bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new oc(b5), new m35(fe5Var, b2));
                return;
            case 14:
                bh5 bh5Var2 = (bh5) this.b;
                String str13 = (String) this.h;
                cxc cxcVar2 = (cxc) this.c;
                xg5 xg5Var = (xg5) this.d;
                ue5 ue5Var = (ue5) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.f;
                if (str13 != null) {
                    cxcVar2.a(str13);
                    return;
                } else if (!bh5Var2.A(xg5Var) || bh5Var2.i(xg5Var)) {
                    cxcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    bh5Var2.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new oc(b5), new op1(bh5Var2, cxcVar2, xg5Var, ue5Var, tLMethod_wallet_sendTransfer, (byte) 5));
                    return;
                }
            case 15:
                bh5 bh5Var3 = (bh5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                yg5 yg5Var2 = (yg5) this.d;
                byte[] bArr3 = yg5Var2.b;
                cj2 cj2Var = (cj2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = bh5Var3.b;
                if (!TextUtils.equals(str14, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    cj2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = yg5Var2.c;
                inputtonconnectoauthsession.proof = yg5Var2.d;
                cj2Var.a(inputtonconnectoauthsession, null);
                return;
            case 16:
                bh5 bh5Var4 = (bh5) this.b;
                xg5 xg5Var2 = (xg5) this.c;
                ue5 ue5Var2 = (ue5) this.d;
                fe5 fe5Var2 = (fe5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!bh5Var4.A(xg5Var2) || bh5Var4.i(xg5Var2)) {
                    bh5Var4.y(xg5Var2, ue5Var2, null, 0, "Request expired or wallet changed", fe5Var2);
                    return;
                } else {
                    bh5Var4.y(xg5Var2, ue5Var2, jSONObject, jSONObject != null ? -1 : 0, str15, fe5Var2);
                    return;
                }
            case 17:
                oh5 oh5Var = (oh5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                br1 br1Var = (br1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                ah5 ah5Var = (ah5) this.h;
                if (oh5Var.e || oh5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new do6(cn.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(uo6.V(null, null, 2131742562, spannableStringBuilder));
                br1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(ah5Var, new bg5((Object) oh5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) ah5Var, (Object) br1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(uo6.M0(2131742346, null));
                br1Var.run();
                return;
            case 18:
                cq6 cq6Var = (cq6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                pq6.U.remove(cq6Var);
                cq6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                cxc cxcVar3 = (cxc) this.d;
                ef efVar3 = (ef) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    try {
                    } catch (Exception e) {
                        e = e;
                        z = false;
                        z4 = z3;
                        rk4.g(e, z4);
                        z2 = z;
                        if (z2) {
                        }
                        if (efVar3 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = cn.q0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z3 = true;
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
                                z = !zArr3[0];
                            } finally {
                            }
                        } else {
                            z = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                z4 = z3;
                                rk4.g(e, z4);
                                z2 = z;
                                if (z2) {
                                }
                                if (efVar3 != null) {
                                }
                            }
                        }
                        if (z) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z2 = z;
                        if (z2 && cxcVar3 != null) {
                            cn.g3(new r07(cxcVar3, uri, b5));
                        }
                        if (efVar3 != null) {
                            cn.g3(new q07(efVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z3 = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, cn.q0(0, "jpg"));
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
                            cn.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z2 = true;
                            if (z2) {
                                cn.g3(new r07(cxcVar3, uri, b5));
                            }
                            if (efVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z2 = false;
                if (z2) {
                }
                if (efVar3 != null) {
                }
            case 20:
                qh7 qh7Var3 = (qh7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                ef efVar4 = (ef) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                go1 go1Var = (go1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = n4a.a(qh7Var3, file7, atomicBoolean2, new ie(efVar4, true ? 1 : 0));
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
                            File file9 = new File(file8, cn.q0(1, "mp4"));
                            if (cn.E(file7, file9)) {
                                cn.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                cn.g3(new ti5((Object) zArr5, (Object) efVar4, (Object) uri3, (Object) go1Var, (byte) 24));
                return;
            case 21:
                ge7 ge7Var = (ge7) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                cq7 cq7Var2 = (cq7) this.b;
                qs7 qs7Var = (qs7) this.f;
                ne7 ne7Var = ge7Var.e;
                String str19 = ne7Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        cq7Var2.o4(user2, false, false);
                        qs7Var.q1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                ne7Var.R(user);
                ne7Var.x0 = 0;
                return;
            case 22:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                z6c z6cVar3 = (z6c) this.d;
                d81 d81Var = (d81) this.e;
                r91 r91Var = (r91) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new b61(n41.a(context), z6cVar3).g0(tL_error4, false);
                    return;
                }
                d81Var.setLoading(false);
                r91Var.dismiss();
                yw2.v(null, 2131746519, new b61(n41.a(context), z6cVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                cq7 cq7Var3 = (cq7) this.b;
                ef efVar5 = (ef) this.c;
                bt1 bt1Var = (bt1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (efVar5 != null) {
                    try {
                        efVar5.dismiss();
                    } catch (Exception e5) {
                        rk4.g(e5, true);
                    }
                }
                if (bt1Var != null) {
                    bt1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                cq7Var3.p4(messages_messages.users, false);
                cq7Var3.i4(messages_messages.chats, false);
                cq7Var3.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new wx1(bundle), true);
                return;
            case 24:
                d18 d18Var = (d18) this.b;
                d76 d76Var = (d76) this.c;
                qh7 qh7Var4 = (qh7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                qba qbaVar2 = (qba) this.f;
                d76Var.J0 = true;
                if (!TextUtils.isEmpty(qh7Var4.z)) {
                    str20 = qh7Var4.z.toString();
                } else if (!TextUtils.isEmpty(qh7Var4.v)) {
                    str20 = qh7Var4.v.toString();
                }
                String str21 = str20;
                cn.G(d18Var.a.getParentActivity(), 1000 * tL_messageEntityFormattedDate.date, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                qbaVar2.dismiss();
                return;
            case 25:
                d18 d18Var2 = (d18) this.b;
                vv1 vv1Var = (vv1) this.c;
                tj6 tj6Var2 = (tj6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                vv1Var.c(false);
                o08 o08Var = d18Var2.a;
                if (o08Var.getParentActivity() != null) {
                    d76 L2 = d76.L(o08Var, tj6Var2);
                    qba e6 = d18Var2.e(L2);
                    L2.b(R.drawable.msg_copy, uo6.M0(2131751689, null), new a18(d18Var2, e6, str22, b4), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList13 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList13.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new wq7(d18Var2, tL_bankCardOpenUrl4, b3), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, cn.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    d18Var2.h(e6, L2, tj6Var2, characterStyle2, null);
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
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                z6c z6cVar4 = (z6c) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                qy9 qy9Var = (qy9) this.h;
                gs9 gs9Var = new gs9(context2, z6cVar4, 0L, bArr4);
                gs9Var.E0(tL_channels_sponsoredMessageReportResultChooseOption);
                gs9Var.t1 = new qqa(eVar2, context2, z6cVar4, qy9Var, (byte) 15);
                gs9Var.show();
                return;
        }
    }

    public /* synthetic */ ol7(ly0 ly0Var, File file, ef efVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = ly0Var;
        this.f = file;
        this.c = efVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ol7(qh7 qh7Var, File file, AtomicBoolean atomicBoolean, ef efVar, boolean[] zArr, go1 go1Var) {
        this.a = (byte) 20;
        this.b = qh7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = efVar;
        this.e = zArr;
        this.h = go1Var;
    }

    public /* synthetic */ ol7(wg8 wg8Var, TLRPC.TL_error tL_error, String str, dg8 dg8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        this.a = (byte) 27;
        this.b = wg8Var;
        this.c = tL_error;
        this.h = str;
        this.d = dg8Var;
        this.e = tLObject;
        this.f = tLMethod_account_sendVerifyPhoneCode;
    }

    public /* synthetic */ ol7(File file, File file2, boolean[] zArr, cxc cxcVar, ef efVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = cxcVar;
        this.e = efVar;
        this.h = zArr2;
    }

    public /* synthetic */ ol7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ol7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ol7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ol7(Runnable[] runnableArr, boolean[] zArr, z63 z63Var, hmc hmcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = z63Var;
        this.e = hmcVar;
        this.h = str;
        this.f = jArr;
    }
}
