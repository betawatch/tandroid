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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cg7(s77 s77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, oj7 oj7Var, cm7 cm7Var) {
        this.a = (byte) 19;
        this.c = s77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = oj7Var;
        this.f = cm7Var;
    }

    private final void a() {
        vu7 vu7Var = (vu7) this.b;
        ru7 ru7Var = (ru7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        vu7Var.g.remove(ru7Var);
        if (ru7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            ss9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                vu7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = ru7Var.b[i];
            if (ru7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                vu7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    vu7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    tu7 b = tu7.b(vu7Var.a);
                    String str4 = (String) vu7Var.c.get(vu7.g(message));
                    b.getClass();
                    uu7 uu7Var = new uu7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    uu7Var.a = str4;
                    uu7Var.b = tL_textWithEntities;
                    b.b.put(str3, uu7Var);
                    su7 su7Var = b.f;
                    if (su7Var != null) {
                        bm.r(su7Var);
                    }
                    su7 su7Var2 = new su7(b, (byte) 0);
                    b.f = su7Var2;
                    bm.g3(su7Var2, 2000L);
                }
                vu7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        nk9 nk9Var;
        nk9 nk9Var2;
        o61 o61Var;
        rk9 rk9Var = (rk9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = rk9Var.h1;
        if ((rs1Var.getCurrentView() instanceof qk9) && (o61Var = ((qk9) rs1Var.getCurrentView()).s) != null) {
            o61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!rk9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = rk9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = gw1.Pd;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (si3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new gw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    nk9 nk9Var3 = rk9Var.q1;
                    if (nk9Var3 != null) {
                        nk9Var3.k();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (nk9Var = rk9Var.q1) != null) {
                    nk9Var.d();
                }
                rk9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                oj7.s1(rk9Var.a).n0(false);
                nk9 nk9Var4 = rk9Var.q1;
                if (nk9Var4 != null) {
                    nk9Var4.g();
                    rk9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (nk9Var2 = rk9Var.q1) != null) {
                nk9Var2.d();
                rk9Var.dismiss();
                return;
            }
            return;
        }
        rs1Var.E(rs1Var.b + 1);
        qk9 qk9Var = (qk9) rs1Var.getViewPages()[1];
        if (qk9Var != null) {
            akc akcVar = qk9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                qk9Var.b = null;
                qk9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                qk9Var.d = null;
                akcVar.h3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                qk9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                qk9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                qk9Var.c = null;
                qk9Var.d = null;
                akcVar.h3.O(false);
            }
            if (charSequence != null) {
                sp0 sp0Var = qk9Var.h;
                ((TextView) sp0Var.b).setText(charSequence);
                ((TextView) sp0Var.b).getText();
                sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                if (akcVar != null) {
                    akcVar.h3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x0843, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x087c, code lost:
    
        if (r8.creator != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0878, code lost:
    
        if ((r10 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L271;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        eyb eybVar;
        HashMap<String, String> hashMap;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        byte b2 = 3;
        byte b3 = 2;
        Uri uri = null;
        r13 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                oj7 oj7Var = (oj7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                byb bybVar = (byb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (oj7Var.L2 == null || oj7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                bybVar.c = wallPaper.slug;
                fyb fybVar = bybVar.p;
                if (fybVar != null && ((eybVar = bybVar.q) != null ? eybVar.y == bybVar : fybVar.j0 == bybVar)) {
                    bybVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                oj7Var.getMessagesStorage().t1(2, arrayList);
                TLRPC.PhotoSize x = xf4.x(wallPaper.document.thumbs, uv7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    ut5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", ss9.k(sb, x.location.local_id, "@100_100"), vt5.c(x, wallPaper.document));
                }
                uv7.e().k(uv7.k4, wallPaper.slug);
                ArrayList arrayList2 = oj7Var.M2.s;
                if (arrayList2 == null || bybVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(hh2.e(oj7Var.currentAccount).s(bybVar.n, str2, bybVar, null, null)));
                return;
            case 1:
                tga tgaVar = (tga) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                tgaVar.getMessagesController().k4(arrayList3, true);
                tgaVar.getMessagesController().d4(arrayList4, true);
                tgaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    db7 db7Var = new db7(tgaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long d1 = db7Var.d1();
                    if (d1 != 0 && (hashMap = db7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != d1)) {
                        db7Var.k.params.put("final", "1");
                    }
                    tgaVar.j0(0L, db7Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        db7 db7Var2 = new db7(tgaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        db7Var2.r1 = true;
                        tgaVar.j0(0L, db7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((mj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (oj0) this.h, true);
                return;
            case 3:
                zw0 zw0Var = (zw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                cyb cybVar = zw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new m41(zw0Var, cybVar).I(R.raw.error, ki6.M0(2131753115, null), bm.O2(gyb.u0(gyb.pj, cybVar), ki6.a0(null, null, 2131753117, str4))).j();
                            return;
                        } else {
                            new m41(zw0Var, cybVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    dz7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, zw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    dz7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, zw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.m0(zw0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                zw0 zw0Var2 = (zw0) this.b;
                File file2 = (File) this.f;
                de deVar = (de) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    deVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new ly6(file2, iArr, new hh7((Object) zw0Var2, (Object) iArr, (Object) file2, (Object) deVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                id6 id6Var = (id6) this.e;
                vy0 vy0Var = (vy0) this.f;
                cyb cybVar2 = (cyb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ea1(frameLayout, atomicBoolean, id6Var, str9, (byte) 0));
                    duration.addListener(new oa1(atomicBoolean, id6Var, str9));
                    duration.start();
                    new m41(vy0Var.E, cybVar2).I(R.raw.linkbroken, ki6.M0(2131749196, null), ki6.M0(2131749197, null)).j();
                    return;
                }
                return;
            case 6:
                ih1 ih1Var = (ih1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                qg1 qg1Var = (qg1) this.h;
                TLRPC.Chat chat = ih1Var.f;
                ih1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (bf2.T(chat)) {
                            oj7 messagesController = ih1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            wo6 wo6Var = (wo6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = wo6Var == null ? null : (TLRPC.ChannelParticipant) wo6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull N0 = ih1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (true) {
                                    if (b4 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b4);
                                        if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                            if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                                break;
                                            }
                                        } else {
                                            b4++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (bf2.x(chat, channelParticipant, 6) || bf2.x(chat, channelParticipant, 7)) {
                        str = null;
                        o40.t(null, 2131745702, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    o40.t(str, 2131753715, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                qg1Var.run();
                return;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                kr1 kr1Var = (kr1) this.c;
                yd2 yd2Var = (yd2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                kr1Var.c(false);
                v06 L = v06.L(gw1Var, yd2Var);
                m3a m3aVar = new m3a(gw1Var.getParentActivity(), gw1Var.Ga);
                L.p = new ln1(m3aVar, b4);
                L.b(R.drawable.msg_copy, ki6.M0(2131751725, null), new un1(gw1Var, m3aVar, str10, b2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new hk1(gw1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, bm.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                m3aVar.e(L);
                m3aVar.f(yd2Var, characterStyle, null, false);
                gw1Var.showDialog(m3aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                ayc aycVar = (ayc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                lz1 lz1Var = (lz1) this.e;
                RectF rectF = (RectF) this.f;
                kp9 kp9Var = (kp9) this.h;
                cVar.getClass();
                aycVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                lz1Var.setLayoutParams(layoutParams);
                lz1Var.post(new yg7((Object) cVar, (Object) frameLayout2, (Object) lz1Var, (Object) kp9Var, (Object) aycVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                lp3 lp3Var = (lp3) this.d;
                cdc cdcVar = (cdc) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                jp3[] jp3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.E((jp3) lp3Var.b)) {
                        DictationAsr.X(jArr);
                        cdcVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.D((jp3) lp3Var.b)) {
                            DictationAsr.i0(runnableArr[0]);
                            runnableArr[0] = null;
                            cdcVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final s35 s35Var = (s35) this.b;
                de deVar2 = (de) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                de7 de7Var = (de7) this.e;
                final cnc cncVar = (cnc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                deVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    de7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new m41(s35Var.c, s35Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s35Var.H0, s35Var.getContext());
                alertDialog$Builder.a.S = ki6.M0(2131749685, null);
                alertDialog$Builder.a.U = db7.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                final de o = alertDialog$Builder.o();
                final wx3 wx3Var = o.n;
                if (wx3Var != null) {
                    wx3Var.setOnLinkPressListener(new hd6() { // from class: b35
                        @Override // hd6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            cnc cncVar2 = cncVar;
                            if (cncVar2 != null) {
                                cncVar2.a(Boolean.FALSE);
                            }
                            s35.this.dismiss();
                            clickableSpan.onClick(wx3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((o95) this.b).j((TLMethod) this.c, false, (m95) this.d, (k95) this.e, (l95) this.f, (l5d) this.h);
                return;
            case 12:
                ib5 ib5Var = (ib5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                o85 o85Var = (o85) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                fb5 fb5Var = (fb5) this.f;
                org.telegram.ui.Wallet.c cVar2 = ib5Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    o85Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = fb5Var.c;
                ib5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new jy4(o85Var, b));
                return;
            case 13:
                ib5 ib5Var2 = (ib5) this.b;
                String str13 = (String) this.h;
                cnc cncVar2 = (cnc) this.c;
                eb5 eb5Var = (eb5) this.d;
                b95 b95Var = (b95) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    cncVar2.a(str13);
                    return;
                } else if (!ib5Var2.A(eb5Var) || ib5Var2.i(eb5Var)) {
                    cncVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    ib5Var2.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new xn1(ib5Var2, cncVar2, eb5Var, b95Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                ib5 ib5Var3 = (ib5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                fb5 fb5Var2 = (fb5) this.d;
                byte[] bArr3 = fb5Var2.b;
                xg2 xg2Var = (xg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = ib5Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    xg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = fb5Var2.c;
                inputtonconnectoauthsession.proof = fb5Var2.d;
                xg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                ib5 ib5Var4 = (ib5) this.b;
                eb5 eb5Var2 = (eb5) this.c;
                b95 b95Var2 = (b95) this.d;
                o85 o85Var2 = (o85) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!ib5Var4.A(eb5Var2) || ib5Var4.i(eb5Var2)) {
                    ib5Var4.y(eb5Var2, b95Var2, null, 0, "Request expired or wallet changed", o85Var2);
                    return;
                } else {
                    ib5Var4.y(eb5Var2, b95Var2, jSONObject, jSONObject != null ? -1 : 0, str15, o85Var2);
                    return;
                }
            case 16:
                wb5 wb5Var = (wb5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                kb5 kb5Var = (kb5) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                hb5 hb5Var = (hb5) this.h;
                if (wb5Var.e || wb5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new th6(bm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(ki6.V(null, null, 2131742672, spannableStringBuilder));
                kb5Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(hb5Var, new ha5((Object) wb5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) hb5Var, (Object) kb5Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(ki6.M0(2131742457, null));
                kb5Var.run();
                return;
            case 17:
                rj6 rj6Var = (rj6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                ek6.R.remove(rj6Var);
                rj6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                cnc cncVar3 = (cnc) this.d;
                de deVar3 = (de) this.e;
                boolean[] zArr3 = (boolean[]) this.h;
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
                    cg4.g(e, z);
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
                                MediaController.G0(file3, file4, openOutputStream, zArr2);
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
                                cg4.g(e, z);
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
                        if (z3 && cncVar3 != null) {
                            bm.f3(new au6(cncVar3, uri, b4));
                        }
                        if (deVar3 != null) {
                            bm.f3(new zt6(deVar3, zArr3, (byte) 2));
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
                        MediaController.G0(file3, file4, fileOutputStream, zArr2);
                        fileOutputStream.close();
                        if (zArr2[0]) {
                            file6.delete();
                        } else {
                            bm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                bm.f3(new au6(cncVar3, uri, b4));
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
                s77 s77Var = (s77) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                oj7 oj7Var2 = (oj7) this.b;
                cm7 cm7Var = (cm7) this.f;
                z77 z77Var = s77Var.e;
                String str19 = z77Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        oj7Var2.j4(user2, false, false);
                        cm7Var.q1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                z77Var.R(user);
                z77Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                cyb cybVar3 = (cyb) this.d;
                o61 o61Var = (o61) this.e;
                c81 c81Var = (c81) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new m41(x21.a(context), cybVar3).g0(tL_error4, false);
                    return;
                }
                o61Var.setLoading(false);
                c81Var.dismiss();
                zu2.u(null, 2131746597, new m41(x21.a(context), cybVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                oj7 oj7Var3 = (oj7) this.b;
                de deVar4 = (de) this.c;
                lr1 lr1Var = (lr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (deVar4 != null) {
                    try {
                        deVar4.dismiss();
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                    }
                }
                if (lr1Var != null) {
                    lr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                oj7Var3.k4(messages_messages.users, false);
                oj7Var3.d4(messages_messages.chats, false);
                oj7Var3.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new gw1(bundle), true);
                return;
            case 22:
                eu7 eu7Var = (eu7) this.b;
                v06 v06Var = (v06) this.c;
                db7 db7Var3 = (db7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                m3a m3aVar2 = (m3a) this.f;
                v06Var.G0 = true;
                if (!TextUtils.isEmpty(db7Var3.z)) {
                    str20 = db7Var3.z.toString();
                } else if (!TextUtils.isEmpty(db7Var3.v)) {
                    str20 = db7Var3.v.toString();
                }
                String str21 = str20;
                bm.G(eu7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                m3aVar2.dismiss();
                return;
            case 23:
                eu7 eu7Var2 = (eu7) this.b;
                hu1 hu1Var = (hu1) this.c;
                id6 id6Var2 = (id6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                hu1Var.c(false);
                pt7 pt7Var = eu7Var2.a;
                if (pt7Var.getParentActivity() != null) {
                    v06 L2 = v06.L(pt7Var, id6Var2);
                    m3a e5 = eu7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, ki6.M0(2131751725, null), new bu7(eu7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new il7(eu7Var2, tL_bankCardOpenUrl4, (byte) 15), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, bm.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    eu7Var2.h(e5, L2, id6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((u98) this.b).z1((TLRPC.TL_error) this.c, (String) this.h, (a98) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                cyb cybVar4 = (cyb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                wy9 wy9Var = (wy9) this.h;
                rk9 rk9Var = new rk9(context2, cybVar4, 0L, bArr4);
                rk9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                rk9Var.q1 = new s9d(eVar2, context2, cybVar4, wy9Var);
                rk9Var.show();
                return;
            case 28:
                n2a n2aVar = (n2a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                l2a l2aVar = (l2a) this.h;
                n2aVar.k = false;
                n2aVar.l = true;
                int i5 = n2aVar.a;
                oj7.s1(i5).k4(arrayList13, true);
                oj7.s1(i5).d4(arrayList14, true);
                qm.g(i5).d(arrayList15);
                ArrayList arrayList17 = n2aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                n2aVar.l();
                if (n2aVar.m) {
                    return;
                }
                l2aVar.run();
                return;
            default:
                n2a n2aVar2 = (n2a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                wo6 wo6Var2 = (wo6) this.h;
                ArrayList arrayList22 = n2aVar2.c;
                ArrayList arrayList23 = n2aVar2.i;
                int i6 = n2aVar2.a;
                oj7.s1(i6).k4(arrayList18, true);
                oj7.s1(i6).d4(arrayList19, true);
                qm.g(i6).d(arrayList20);
                for (int i7 = 0; i7 < arrayList21.size(); i7++) {
                    n2aVar2.i(((Long) arrayList21.get(i7)).longValue());
                }
                for (int i8 = 0; i8 < wo6Var2.m(); i8++) {
                    long j2 = wo6Var2.j(i8);
                    db7 db7Var4 = new db7(n2aVar2.a, (TLRPC.Message) wo6Var2.n(i8), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i9 = 0; i9 < arrayList23.size(); i9++) {
                        m2a m2aVar = (m2a) arrayList23.get(i9);
                        if (m2aVar.a == j2) {
                            m2aVar.c = db7Var4.f1();
                            m2aVar.d = db7Var4;
                        }
                    }
                    for (int i10 = 0; i10 < arrayList22.size(); i10++) {
                        m2a m2aVar2 = (m2a) arrayList22.get(i10);
                        if (m2aVar2.a == j2) {
                            m2aVar2.c = db7Var4.f1();
                            m2aVar2.d = db7Var4;
                        }
                    }
                }
                n2aVar2.k();
                return;
        }
    }

    public /* synthetic */ cg7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ cg7(u98 u98Var, TLRPC.TL_error tL_error, String str, a98 a98Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = u98Var;
        this.c = tL_error;
        this.h = str;
        this.d = a98Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ cg7(File file, File file2, boolean[] zArr, cnc cncVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = cncVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public /* synthetic */ cg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ cg7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ cg7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ cg7(Runnable[] runnableArr, boolean[] zArr, lp3 lp3Var, cdc cdcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = lp3Var;
        this.e = cdcVar;
        this.h = str;
        this.f = jArr;
    }
}
