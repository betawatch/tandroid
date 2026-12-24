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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ gm7(ve7 ve7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, pq7 pq7Var, et7 et7Var) {
        this.a = (byte) 21;
        this.c = ve7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = pq7Var;
        this.f = et7Var;
    }

    private final void a() {
        j28 j28Var = (j28) this.b;
        f28 f28Var = (f28) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        j28Var.g.remove(f28Var);
        if (f28Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            dg9.s(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                j28Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = f28Var.b[i];
            if (f28Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                j28Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    j28Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    h28 b2 = h28.b(j28Var.a);
                    String str4 = (String) j28Var.c.get(j28.g(message));
                    b2.getClass();
                    i28 i28Var = new i28();
                    if (str4 == null) {
                        str4 = "";
                    }
                    i28Var.a = str4;
                    i28Var.b = tL_textWithEntities;
                    b2.b.put(str3, i28Var);
                    g28 g28Var = b2.f;
                    if (g28Var != null) {
                        cn.r(g28Var);
                    }
                    g28 g28Var2 = new g28(b2, b);
                    b2.f = g28Var2;
                    cn.h3(g28Var2, 2000L);
                }
                j28Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ((wh8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (dh8) this.d, (TLObject) this.e, (TLMethod_account_sendVerifyPhoneCode) this.f);
    }

    private final void c() {
        ct9 ct9Var;
        ct9 ct9Var2;
        f81 f81Var;
        gt9 gt9Var = (gt9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        gu1 gu1Var = gt9Var.k1;
        if ((gu1Var.getCurrentView() instanceof ft9) && (f81Var = ((ft9) gu1Var.getCurrentView()).s) != null) {
            f81Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!gt9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = gt9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = yx1.Xd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (km3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new yx1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    ct9 ct9Var3 = gt9Var.t1;
                    if (ct9Var3 != null) {
                        ct9Var3.l();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (ct9Var = gt9Var.t1) != null) {
                    ct9Var.e();
                }
                gt9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                pq7.v1(gt9Var.a).n0(false);
                ct9 ct9Var4 = gt9Var.t1;
                if (ct9Var4 != null) {
                    ct9Var4.f();
                    gt9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ct9Var2 = gt9Var.t1) != null) {
                ct9Var2.e();
                gt9Var.dismiss();
                return;
            }
            return;
        }
        gu1Var.E(gu1Var.b + 1);
        ft9 ft9Var = (ft9) gu1Var.getViewPages()[1];
        if (ft9Var != null) {
            yuc yucVar = ft9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                ft9Var.b = null;
                ft9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                ft9Var.d = null;
                yucVar.j3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                ft9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                ft9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                ft9Var.c = null;
                ft9Var.d = null;
                yucVar.j3.O(false);
            }
            if (charSequence != null) {
                ir0 ir0Var = ft9Var.h;
                ((TextView) ir0Var.b).setText(charSequence);
                ((TextView) ir0Var.b).getText();
                ir0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), TLObject.FLAG_31));
                if (yucVar != null) {
                    yucVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x07c8, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0801, code lost:
    
        if (r9.creator != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x07fd, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L270;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0285 -> B:77:0x0288). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        j8c j8cVar;
        HashMap<String, String> hashMap;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 2;
        Uri uri = null;
        r15 = null;
        TLRPC.User user = null;
        r15 = null;
        r15 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        byte b4 = 1;
        long j = 0;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                g8c g8cVar = (g8c) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (pq7Var.O2 == null || pq7Var.P2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                g8cVar.c = wallPaper.slug;
                k8c k8cVar = g8cVar.p;
                if (k8cVar != null && ((j8cVar = g8cVar.q) != null ? j8cVar.y == g8cVar : k8cVar.m0 == g8cVar)) {
                    g8cVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                pq7Var.getMessagesStorage().t1(2, arrayList);
                TLRPC.PhotoSize y = ok4.y(wallPaper.document.thumbs, j38.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    wz5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", xyb.i(sb, y.location.local_id, "@100_100"), xz5.c(y, wallPaper.document));
                }
                j38.e().k(j38.o4, wallPaper.slug);
                ArrayList arrayList2 = pq7Var.P2.s;
                if (arrayList2 == null || g8cVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(oj2.e(pq7Var.currentAccount).s(g8cVar.n, str2, g8cVar, null, null)));
                return;
            case 1:
                eqa eqaVar = (eqa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                eqaVar.getMessagesController().o4(arrayList3, true);
                eqaVar.getMessagesController().h4(arrayList4, true);
                eqaVar.getMessagesController().l4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    fi7 fi7Var = new fi7(eqaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long g1 = fi7Var.g1();
                    if (g1 != j && (hashMap = fi7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != g1)) {
                        fi7Var.k.params.put("final", "1");
                    }
                    eqaVar.j0(j, fi7Var, true);
                    i++;
                    z4 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        fi7 fi7Var2 = new fi7(eqaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        fi7Var2.r1 = true;
                        eqaVar.j0(0L, fi7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((yk0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (e8e) this.h, true);
                return;
            case 3:
                my0 my0Var = (my0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                h8c h8cVar = my0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new d61(my0Var, h8cVar).I(R.raw.error, xo6.M0(2131753083, null), cn.P2(l8c.u0(l8c.pj, h8cVar), xo6.a0(null, null, 2131753085, str4))).j();
                            return;
                        } else {
                            new d61(my0Var, h8cVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    t68.b(false, my0Var.Q, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, my0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    t68.b(false, my0Var.Q, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, my0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        el.m0(my0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                my0 my0Var2 = (my0) this.b;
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
                    Utilities.e.b(new o57((Object) file2, (Object) iArr, (Object) new lo7((Object) my0Var2, (Object) iArr, (Object) file2, (Object) efVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                vj6 vj6Var = (vj6) this.e;
                i01 i01Var = (i01) this.f;
                h8c h8cVar2 = (h8c) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ub1(frameLayout, atomicBoolean, vj6Var, str9, (byte) 0));
                    duration.addListener(new ec1(atomicBoolean, vj6Var, str9));
                    duration.start();
                    new d61(i01Var.H, h8cVar2).I(R.raw.linkbroken, xo6.M0(2131749114, null), xo6.M0(2131749115, null)).j();
                    return;
                }
                return;
            case 6:
                aj1 aj1Var = (aj1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ii1 ii1Var = (ii1) this.h;
                TLRPC.Chat chat = aj1Var.f;
                aj1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (hh2.T(chat)) {
                            pq7 messagesController = aj1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            mv6 mv6Var = (mv6) messagesController.v1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = mv6Var == null ? null : (TLRPC.ChannelParticipant) mv6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull O0 = aj1Var.getMessagesController().O0(chat.id);
                            if (O0 != null && (chatParticipants = O0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (true) {
                                    if (b5 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(b5);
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
                    if (hh2.x(chat, channelParticipant, 6) || hh2.x(chat, channelParticipant, 7)) {
                        str = null;
                        y50.t(null, 2131745621, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    y50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                ii1Var.run();
                return;
            case 7:
                yx1 yx1Var = (yx1) this.b;
                ct1 ct1Var = (ct1) this.c;
                eg2 eg2Var = (eg2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                ct1Var.c(false);
                g76 L = g76.L(yx1Var, eg2Var);
                qca qcaVar = new qca(yx1Var.getParentActivity(), yx1Var.Ma);
                L.p = new fp1(qcaVar, b5);
                L.b(R.drawable.msg_copy, xo6.M0(2131751689, null), new np1(yx1Var, qcaVar, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new dl1(yx1Var, tL_bankCardOpenUrl2, b), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, cn.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                qcaVar.e(L);
                qcaVar.f(eg2Var, characterStyle, null, false);
                yx1Var.showDialog(qcaVar);
                return;
            case 8:
                c cVar = (c) this.b;
                vad vadVar = (vad) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                h12 h12Var = (h12) this.e;
                RectF rectF = (RectF) this.f;
                x8d x8dVar = (x8d) this.h;
                cVar.getClass();
                vadVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h12Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r3[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r3[1]);
                h12Var.setLayoutParams(layoutParams);
                h12Var.post(new fo7((Object) cVar, (Object) frameLayout2, (Object) h12Var, (Object) x8dVar, (Object) vadVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                b73 b73Var = (b73) this.d;
                pnc pncVar = (pnc) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                ft3[] ft3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((ft3) b73Var.b)) {
                        DictationAsr.h0(jArr);
                        pncVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((ft3) b73Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            pncVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                irb irbVar = (irb) this.c;
                b73 b73Var2 = (b73) this.d;
                dt3 dt3Var = (dt3) this.e;
                zqb zqbVar = (zqb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, irbVar, b73Var2, dt3Var, zqbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    tk4.e("Dictation: tinyasr: transcription failed", th);
                    if (irbVar != null) {
                        irbVar.close();
                    }
                    cn.g3(new dk3(zArr2, zqbVar, (byte) 15));
                    return;
                }
            case 11:
                final c95 c95Var = (c95) this.b;
                ef efVar2 = (ef) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                fl7 fl7Var = (fl7) this.e;
                final kyc kycVar = (kyc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                efVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    fl7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new d61(c95Var.c, c95Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c95Var.K0, c95Var.getContext());
                alertDialog$Builder.a.V = xo6.M0(2131749615, null);
                alertDialog$Builder.a.X = fi7.i0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                final ef o = alertDialog$Builder.o();
                final y14 y14Var = o.n;
                if (y14Var != null) {
                    y14Var.setOnLinkPressListener(new uj6() { // from class: l85
                        @Override // uj6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            kyc kycVar2 = kycVar;
                            if (kycVar2 != null) {
                                kycVar2.a(Boolean.FALSE);
                            }
                            c95.this.dismiss();
                            clickableSpan.onClick(y14Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                lf5 lf5Var = (lf5) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                jf5 jf5Var = (jf5) this.d;
                hf5 hf5Var = (hf5) this.e;
                if5 if5Var = (if5) this.f;
                hid hidVar = (hid) this.h;
                lf5Var.p = null;
                lf5Var.m(tLMethod, false, jf5Var, hf5Var, if5Var, hidVar);
                return;
            case 13:
                fh5 fh5Var = (fh5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                je5 je5Var = (je5) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ch5 ch5Var = (ch5) this.f;
                org.telegram.ui.Wallet.c cVar2 = fh5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    je5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                tLMethod_wallet_tonConnectCloseSession.session_id = tonconnectsession.id;
                tLMethod_wallet_tonConnectCloseSession.body = ch5Var.c;
                fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new oc(b5), new o35(je5Var, b2));
                return;
            case 14:
                fh5 fh5Var2 = (fh5) this.b;
                String str13 = (String) this.h;
                kyc kycVar2 = (kyc) this.c;
                bh5 bh5Var = (bh5) this.d;
                ye5 ye5Var = (ye5) this.e;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.f;
                if (str13 != null) {
                    kycVar2.a(str13);
                    return;
                } else if (!fh5Var2.A(bh5Var) || fh5Var2.i(bh5Var)) {
                    kycVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    fh5Var2.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new oc(b5), new qp1(fh5Var2, kycVar2, bh5Var, ye5Var, tLMethod_wallet_sendTransfer, (byte) 5));
                    return;
                }
            case 15:
                fh5 fh5Var3 = (fh5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                ch5 ch5Var2 = (ch5) this.d;
                byte[] bArr3 = ch5Var2.b;
                ej2 ej2Var = (ej2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = fh5Var3.b;
                if (!TextUtils.equals(str14, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    ej2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = ch5Var2.c;
                inputtonconnectoauthsession.proof = ch5Var2.d;
                ej2Var.a(inputtonconnectoauthsession, null);
                return;
            case 16:
                fh5 fh5Var4 = (fh5) this.b;
                bh5 bh5Var2 = (bh5) this.c;
                ye5 ye5Var2 = (ye5) this.d;
                je5 je5Var2 = (je5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!fh5Var4.A(bh5Var2) || fh5Var4.i(bh5Var2)) {
                    fh5Var4.y(bh5Var2, ye5Var2, null, 0, "Request expired or wallet changed", je5Var2);
                    return;
                } else {
                    fh5Var4.y(bh5Var2, ye5Var2, jSONObject, jSONObject != null ? -1 : 0, str15, je5Var2);
                    return;
                }
            case 17:
                sh5 sh5Var = (sh5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                dr1 dr1Var = (dr1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                eh5 eh5Var = (eh5) this.h;
                if (sh5Var.e || sh5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new go6(cn.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(xo6.V(null, null, 2131742559, spannableStringBuilder));
                dr1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(eh5Var, new fg5((Object) sh5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) eh5Var, (Object) dr1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(xo6.M0(2131742343, null));
                dr1Var.run();
                return;
            case 18:
                fq6 fq6Var = (fq6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                sq6.U.remove(fq6Var);
                fq6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                kyc kycVar3 = (kyc) this.d;
                ef efVar3 = (ef) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    try {
                    } catch (Exception e) {
                        e = e;
                        z2 = false;
                        tk4.g(e, z);
                        z3 = z2;
                        if (z3) {
                        }
                        if (efVar3 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = cn.q0(0, "jpg");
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
                                tk4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (efVar3 != null) {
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
                        if (z3 && kycVar3 != null) {
                            cn.g3(new g17(kycVar3, uri, b5));
                        }
                        if (efVar3 != null) {
                            cn.g3(new f17(efVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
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
                            z3 = true;
                            if (z3) {
                                cn.g3(new g17(kycVar3, uri, b5));
                            }
                            if (efVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (efVar3 != null) {
                }
            case 20:
                fi7 fi7Var3 = (fi7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                ef efVar4 = (ef) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                io1 io1Var = (io1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = o5a.a(fi7Var3, file7, atomicBoolean2, new ie(efVar4, b4));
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
                        tk4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                cn.g3(new xi5((Object) zArr5, (Object) efVar4, (Object) uri3, (Object) io1Var, (byte) 24));
                return;
            case 21:
                ve7 ve7Var = (ve7) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                pq7 pq7Var2 = (pq7) this.b;
                et7 et7Var = (et7) this.f;
                cf7 cf7Var = ve7Var.e;
                String str19 = cf7Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        pq7Var2.n4(user2, false, false);
                        et7Var.q1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                cf7Var.R(user);
                cf7Var.x0 = 0;
                return;
            case 22:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                h8c h8cVar3 = (h8c) this.d;
                f81 f81Var = (f81) this.e;
                t91 t91Var = (t91) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new d61(p41.a(context), h8cVar3).g0(tL_error4, false);
                    return;
                }
                f81Var.setLoading(false);
                t91Var.dismiss();
                ax2.v(null, 2131746516, new d61(p41.a(context), h8cVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                pq7 pq7Var3 = (pq7) this.b;
                ef efVar5 = (ef) this.c;
                dt1 dt1Var = (dt1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (efVar5 != null) {
                    try {
                        efVar5.dismiss();
                    } catch (Exception e5) {
                        tk4.g(e5, true);
                    }
                }
                if (dt1Var != null) {
                    dt1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                pq7Var3.o4(messages_messages.users, false);
                pq7Var3.h4(messages_messages.chats, false);
                pq7Var3.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new yx1(bundle), true);
                return;
            case 24:
                r18 r18Var = (r18) this.b;
                g76 g76Var = (g76) this.c;
                fi7 fi7Var4 = (fi7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                qca qcaVar2 = (qca) this.f;
                g76Var.G0 = true;
                if (!TextUtils.isEmpty(fi7Var4.z)) {
                    str20 = fi7Var4.z.toString();
                } else if (!TextUtils.isEmpty(fi7Var4.v)) {
                    str20 = fi7Var4.v.toString();
                }
                String str21 = str20;
                cn.G(r18Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                qcaVar2.dismiss();
                return;
            case 25:
                r18 r18Var2 = (r18) this.b;
                xv1 xv1Var = (xv1) this.c;
                vj6 vj6Var2 = (vj6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                xv1Var.c(false);
                c18 c18Var = r18Var2.a;
                if (c18Var.getParentActivity() != null) {
                    g76 L2 = g76.L(c18Var, vj6Var2);
                    qca e6 = r18Var2.e(L2);
                    L2.b(R.drawable.msg_copy, xo6.M0(2131751689, null), new o18(r18Var2, e6, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList13 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList13.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new ar7(r18Var2, tL_bankCardOpenUrl4, (byte) 28), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, cn.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    r18Var2.h(e6, L2, vj6Var2, characterStyle2, null);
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
                h8c h8cVar4 = (h8c) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                hw9 hw9Var = (hw9) this.h;
                gt9 gt9Var = new gt9(context2, h8cVar4, 0L, bArr4);
                gt9Var.E0(tL_channels_sponsoredMessageReportResultChooseOption);
                gt9Var.t1 = new qra(eVar2, context2, h8cVar4, hw9Var, (byte) 15);
                gt9Var.show();
                return;
        }
    }

    public /* synthetic */ gm7(my0 my0Var, File file, ef efVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = my0Var;
        this.f = file;
        this.c = efVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ gm7(fi7 fi7Var, File file, AtomicBoolean atomicBoolean, ef efVar, boolean[] zArr, io1 io1Var) {
        this.a = (byte) 20;
        this.b = fi7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = efVar;
        this.e = zArr;
        this.h = io1Var;
    }

    public /* synthetic */ gm7(wh8 wh8Var, TLRPC.TL_error tL_error, String str, dh8 dh8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        this.a = (byte) 27;
        this.b = wh8Var;
        this.c = tL_error;
        this.h = str;
        this.d = dh8Var;
        this.e = tLObject;
        this.f = tLMethod_account_sendVerifyPhoneCode;
    }

    public /* synthetic */ gm7(File file, File file2, boolean[] zArr, kyc kycVar, ef efVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = kycVar;
        this.e = efVar;
        this.h = zArr2;
    }

    public /* synthetic */ gm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ gm7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ gm7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ gm7(Runnable[] runnableArr, boolean[] zArr, b73 b73Var, pnc pncVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = b73Var;
        this.e = pncVar;
        this.h = str;
        this.f = jArr;
    }
}
