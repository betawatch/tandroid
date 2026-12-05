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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nd7(t57 t57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, kh7 kh7Var, ak7 ak7Var) {
        this.a = (byte) 19;
        this.c = t57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = kh7Var;
        this.f = ak7Var;
    }

    private final void a() {
        ts7 ts7Var = (ts7) this.b;
        ps7 ps7Var = (ps7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        ts7Var.g.remove(ps7Var);
        if (ps7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            io9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                ts7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = ps7Var.b[i];
            if (ps7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                ts7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    ts7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    rs7 b = rs7.b(ts7Var.a);
                    String str4 = (String) ts7Var.c.get(ts7.g(message));
                    b.getClass();
                    ss7 ss7Var = new ss7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    ss7Var.a = str4;
                    ss7Var.b = tL_textWithEntities;
                    b.b.put(str3, ss7Var);
                    qs7 qs7Var = b.f;
                    if (qs7Var != null) {
                        pl.r(qs7Var);
                    }
                    qs7 qs7Var2 = new qs7(b, (byte) 0);
                    b.f = qs7Var2;
                    pl.f3(qs7Var2, 2000L);
                }
                ts7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        zh9 zh9Var;
        zh9 zh9Var2;
        b61 b61Var;
        di9 di9Var = (di9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        is1 is1Var = di9Var.h1;
        if ((is1Var.getCurrentView() instanceof ci9) && (b61Var = ((ci9) is1Var.getCurrentView()).s) != null) {
            b61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!di9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = di9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = bw1.Md;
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
                    zh9 zh9Var3 = di9Var.q1;
                    if (zh9Var3 != null) {
                        zh9Var3.n();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (zh9Var = di9Var.q1) != null) {
                    zh9Var.d();
                }
                di9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                kh7.s1(di9Var.a).n0(false);
                zh9 zh9Var4 = di9Var.q1;
                if (zh9Var4 != null) {
                    zh9Var4.f();
                    di9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (zh9Var2 = di9Var.q1) != null) {
                zh9Var2.d();
                di9Var.dismiss();
                return;
            }
            return;
        }
        is1Var.D(is1Var.b + 1);
        ci9 ci9Var = (ci9) is1Var.getViewPages()[1];
        if (ci9Var != null) {
            fhc fhcVar = ci9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                ci9Var.b = null;
                ci9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                ci9Var.d = null;
                fhcVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                ci9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                ci9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                ci9Var.c = null;
                ci9Var.d = null;
                fhcVar.g3.O(false);
            }
            if (charSequence != null) {
                hp0 hp0Var = ci9Var.h;
                ((TextView) hp0Var.b).setText(charSequence);
                ((TextView) hp0Var.b).getText();
                hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), TLObject.FLAG_31));
                if (fhcVar != null) {
                    fhcVar.g3.O(true);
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
        jvb jvbVar;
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
                kh7 kh7Var = (kh7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                gvb gvbVar = (gvb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (kh7Var.L2 == null || kh7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                gvbVar.c = wallPaper.slug;
                kvb kvbVar = gvbVar.p;
                if (kvbVar != null && ((jvbVar = gvbVar.q) != null ? jvbVar.y == gvbVar : kvbVar.j0 == gvbVar)) {
                    gvbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                kh7Var.getMessagesStorage().r1(2, arrayList);
                TLRPC.PhotoSize x = ze4.x(wallPaper.document.thumbs, rt7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    kr5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", io9.k(sb, x.location.local_id, "@100_100"), lr5.c(x, wallPaper.document));
                }
                rt7.e().k(rt7.k4, wallPaper.slug);
                ArrayList arrayList2 = kh7Var.M2.s;
                if (arrayList2 == null || gvbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(qg2.e(kh7Var.currentAccount).s(gvbVar.n, str2, gvbVar, null, null)));
                return;
            case 1:
                kea keaVar = (kea) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                keaVar.getMessagesController().k4(arrayList3, true);
                keaVar.getMessagesController().d4(arrayList4, true);
                keaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    e97 e97Var = new e97(keaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long d1 = e97Var.d1();
                    if (d1 != 0 && (hashMap = e97Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != d1)) {
                        e97Var.k.params.put("final", "1");
                    }
                    keaVar.j0(0L, e97Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        e97 e97Var2 = new e97(keaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        e97Var2.r1 = true;
                        keaVar.j0(0L, e97Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((bj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (dj0) this.h, true);
                return;
            case 3:
                pw0 pw0Var = (pw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                hvb hvbVar = pw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new c41(pw0Var, hvbVar).I(R.raw.error, ag6.M0(2131753113, null), pl.N2(lvb.v0(lvb.xj, hvbVar), ag6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new c41(pw0Var, hvbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    bx7.b(false, pw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, pw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    bx7.b(false, pw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, pw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        rj.m0(pw0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                pw0 pw0Var2 = (pw0) this.b;
                File file2 = (File) this.f;
                qd qdVar = (qd) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    qdVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new lw6(file2, iArr, new gf7((Object) pw0Var2, (Object) iArr, (Object) file2, (Object) qdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ya6 ya6Var = (ya6) this.e;
                ly0 ly0Var = (ly0) this.f;
                hvb hvbVar2 = (hvb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new q91(frameLayout, atomicBoolean, ya6Var, str9, (byte) 0));
                    duration.addListener(new ba1(atomicBoolean, ya6Var, str9));
                    duration.start();
                    new c41(ly0Var.E, hvbVar2).I(R.raw.linkbroken, ag6.M0(2131749221, null), ag6.M0(2131749222, null)).j();
                    return;
                }
                return;
            case 6:
                xg1 xg1Var = (xg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                eg1 eg1Var = (eg1) this.h;
                TLRPC.Chat chat = xg1Var.f;
                xg1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (ne2.T(chat)) {
                            kh7 messagesController = xg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            lm6 lm6Var = (lm6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = lm6Var == null ? null : (TLRPC.ChannelParticipant) lm6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull N0 = xg1Var.getMessagesController().N0(chat.id);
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
                    if (ne2.x(chat, channelParticipant, 6) || ne2.x(chat, channelParticipant, 7)) {
                        str = null;
                        a10.s(null, 2131745734, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    a10.s(str, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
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
                ny5 L = ny5.L(bw1Var, ld2Var);
                d1a d1aVar = new d1a(bw1Var.getParentActivity(), bw1Var.Da);
                L.p = new en1(d1aVar, b4);
                L.b(R.drawable.msg_copy, ag6.M0(2131751723, null), new nn1(bw1Var, d1aVar, str10, b2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new kk1(bw1Var, tL_bankCardOpenUrl2, (byte) 10), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, pl.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                d1aVar.e(L);
                d1aVar.f(ld2Var, characterStyle, null, false);
                bw1Var.showDialog(d1aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                dvc dvcVar = (dvc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                gz1 gz1Var = (gz1) this.e;
                RectF rectF = (RectF) this.f;
                pw9 pw9Var = (pw9) this.h;
                cVar.getClass();
                dvcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                gz1Var.setLayoutParams(layoutParams);
                gz1Var.post(new ze7((Object) cVar, (Object) frameLayout2, (Object) gz1Var, (Object) pw9Var, (Object) dvcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                oo3 oo3Var = (oo3) this.d;
                eac eacVar = (eac) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                mo3[] mo3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.C((mo3) oo3Var.b)) {
                        DictationAsr.T(jArr);
                        eacVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.B((mo3) oo3Var.b)) {
                            DictationAsr.e0(runnableArr[0]);
                            runnableArr[0] = null;
                            eacVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final q15 q15Var = (q15) this.b;
                qd qdVar2 = (qd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                zb7 zb7Var = (zb7) this.e;
                final fkc fkcVar = (fkc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                qdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    zb7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new c41(q15Var.c, q15Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q15Var.H0, q15Var.getContext());
                alertDialog$Builder.a.S = ag6.M0(2131749689, null);
                alertDialog$Builder.a.U = e97.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                final qd o = alertDialog$Builder.o();
                final zw3 zw3Var = o.n;
                if (zw3Var != null) {
                    zw3Var.setOnLinkPressListener(new xa6() { // from class: z05
                        @Override // xa6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            fkc fkcVar2 = fkcVar;
                            if (fkcVar2 != null) {
                                fkcVar2.a(Boolean.FALSE);
                            }
                            q15.this.dismiss();
                            clickableSpan.onClick(zw3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((i75) this.b).j((TLMethod) this.c, false, (g75) this.d, (e75) this.e, (f75) this.f, (m2d) this.h);
                return;
            case 12:
                b95 b95Var = (b95) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                d75 d75Var = (d75) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                y85 y85Var = (y85) this.f;
                org.telegram.ui.Wallet.c cVar2 = b95Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    d75Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = y85Var.c;
                b95Var.f.sendRequestTyped(tonconnectclosesession, new qc((byte) 0), new ix4(d75Var, b));
                return;
            case 13:
                b95 b95Var2 = (b95) this.b;
                String str13 = (String) this.h;
                fkc fkcVar2 = (fkc) this.c;
                x85 x85Var = (x85) this.d;
                v65 v65Var = (v65) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    fkcVar2.a(str13);
                    return;
                } else if (!b95Var2.A(x85Var) || b95Var2.i(x85Var)) {
                    fkcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    b95Var2.f.sendRequestTyped(sendtransfer, new qc((byte) 0), new qn1(b95Var2, fkcVar2, x85Var, v65Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                b95 b95Var3 = (b95) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                y85 y85Var2 = (y85) this.d;
                byte[] bArr3 = y85Var2.b;
                gg2 gg2Var = (gg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = b95Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    gg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = y85Var2.c;
                inputtonconnectoauthsession.proof = y85Var2.d;
                gg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                b95 b95Var4 = (b95) this.b;
                x85 x85Var2 = (x85) this.c;
                v65 v65Var2 = (v65) this.d;
                d75 d75Var2 = (d75) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!b95Var4.A(x85Var2) || b95Var4.i(x85Var2)) {
                    b95Var4.y(x85Var2, v65Var2, null, 0, "Request expired or wallet changed", d75Var2);
                    return;
                } else {
                    b95Var4.y(x85Var2, v65Var2, jSONObject, jSONObject != null ? -1 : 0, str15, d75Var2);
                    return;
                }
            case 16:
                o95 o95Var = (o95) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                dp1 dp1Var = (dp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                a95 a95Var = (a95) this.h;
                if (o95Var.e || o95Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new jf6(pl.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(ag6.V(null, null, 2131742711, spannableStringBuilder));
                dp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(a95Var, new b85((Object) o95Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) a95Var, (Object) dp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(ag6.M0(2131742499, null));
                dp1Var.run();
                return;
            case 17:
                hh6 hh6Var = (hh6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                uh6.R.remove(hh6Var);
                hh6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                fkc fkcVar3 = (fkc) this.d;
                qd qdVar3 = (qd) this.e;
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
                    ef4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (qdVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = pl.q0(0, "jpg");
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
                                ef4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (qdVar3 != null) {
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
                        if (z3 && fkcVar3 != null) {
                            pl.e3(new vr6(fkcVar3, uri, b4));
                        }
                        if (qdVar3 != null) {
                            pl.e3(new tr6(qdVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, pl.q0(0, "jpg"));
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
                            pl.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                pl.e3(new vr6(fkcVar3, uri, b4));
                            }
                            if (qdVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (qdVar3 != null) {
                }
            case 19:
                t57 t57Var = (t57) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                kh7 kh7Var2 = (kh7) this.b;
                ak7 ak7Var = (ak7) this.f;
                a67 a67Var = t57Var.e;
                String str19 = a67Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        kh7Var2.j4(user2, false, false);
                        ak7Var.o1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                a67Var.R(user);
                a67Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                hvb hvbVar3 = (hvb) this.d;
                b61 b61Var = (b61) this.e;
                p71 p71Var = (p71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new c41(n21.a(context), hvbVar3).g0(tL_error4, false);
                    return;
                }
                b61Var.setLoading(false);
                p71Var.dismiss();
                zt2.u(null, 2131746629, new c41(n21.a(context), hvbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                kh7 kh7Var3 = (kh7) this.b;
                qd qdVar4 = (qd) this.c;
                er1 er1Var = (er1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (qdVar4 != null) {
                    try {
                        qdVar4.dismiss();
                    } catch (Exception e4) {
                        ef4.g(e4, true);
                    }
                }
                if (er1Var != null) {
                    er1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                kh7Var3.k4(messages_messages.users, false);
                kh7Var3.d4(messages_messages.chats, false);
                kh7Var3.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new bw1(bundle), true);
                return;
            case 22:
                bs7 bs7Var = (bs7) this.b;
                ny5 ny5Var = (ny5) this.c;
                e97 e97Var3 = (e97) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                d1a d1aVar2 = (d1a) this.f;
                ny5Var.F0 = true;
                if (!TextUtils.isEmpty(e97Var3.z)) {
                    str20 = e97Var3.z.toString();
                } else if (!TextUtils.isEmpty(e97Var3.v)) {
                    str20 = e97Var3.v.toString();
                }
                String str21 = str20;
                pl.G(bs7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                d1aVar2.dismiss();
                return;
            case 23:
                bs7 bs7Var2 = (bs7) this.b;
                cu1 cu1Var = (cu1) this.c;
                ya6 ya6Var2 = (ya6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                cu1Var.c(false);
                lr7 lr7Var = bs7Var2.a;
                if (lr7Var.getParentActivity() != null) {
                    ny5 L2 = ny5.L(lr7Var, ya6Var2);
                    d1a e5 = bs7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, ag6.M0(2131751723, null), new yr7(bs7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new mj7(bs7Var2, tL_bankCardOpenUrl4, (byte) 12), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, pl.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    bs7Var2.h(e5, L2, ya6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((k78) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (s68) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                hvb hvbVar4 = (hvb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                hi9 hi9Var = (hi9) this.h;
                di9 di9Var = new di9(context2, hvbVar4, 0L, bArr4);
                di9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                di9Var.q1 = new ofa(eVar2, context2, hvbVar4, hi9Var);
                di9Var.show();
                return;
            case 28:
                e0a e0aVar = (e0a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                c0a c0aVar = (c0a) this.h;
                e0aVar.k = false;
                e0aVar.l = true;
                int i5 = e0aVar.a;
                kh7.s1(i5).k4(arrayList13, true);
                kh7.s1(i5).d4(arrayList14, true);
                em.g(i5).d(arrayList15);
                ArrayList arrayList17 = e0aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                e0aVar.l();
                if (e0aVar.m) {
                    return;
                }
                c0aVar.run();
                return;
            default:
                e0a e0aVar2 = (e0a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                lm6 lm6Var2 = (lm6) this.h;
                ArrayList arrayList22 = e0aVar2.c;
                ArrayList arrayList23 = e0aVar2.i;
                int i6 = e0aVar2.a;
                kh7.s1(i6).k4(arrayList18, true);
                kh7.s1(i6).d4(arrayList19, true);
                em.g(i6).d(arrayList20);
                for (int i7 = 0; i7 < arrayList21.size(); i7++) {
                    e0aVar2.i(((Long) arrayList21.get(i7)).longValue());
                }
                for (int i8 = 0; i8 < lm6Var2.m(); i8++) {
                    long j2 = lm6Var2.j(i8);
                    e97 e97Var4 = new e97(e0aVar2.a, (TLRPC.Message) lm6Var2.n(i8), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i9 = 0; i9 < arrayList23.size(); i9++) {
                        d0a d0aVar = (d0a) arrayList23.get(i9);
                        if (d0aVar.a == j2) {
                            d0aVar.c = e97Var4.f1();
                            d0aVar.d = e97Var4;
                        }
                    }
                    for (int i10 = 0; i10 < arrayList22.size(); i10++) {
                        d0a d0aVar2 = (d0a) arrayList22.get(i10);
                        if (d0aVar2.a == j2) {
                            d0aVar2.c = e97Var4.f1();
                            d0aVar2.d = e97Var4;
                        }
                    }
                }
                e0aVar2.k();
                return;
        }
    }

    public /* synthetic */ nd7(pw0 pw0Var, File file, qd qdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = pw0Var;
        this.f = file;
        this.c = qdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ nd7(k78 k78Var, TLRPC.TL_error tL_error, String str, s68 s68Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = k78Var;
        this.c = tL_error;
        this.h = str;
        this.d = s68Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ nd7(File file, File file2, boolean[] zArr, fkc fkcVar, qd qdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = fkcVar;
        this.e = qdVar;
        this.h = zArr2;
    }

    public /* synthetic */ nd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ nd7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ nd7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ nd7(Runnable[] runnableArr, boolean[] zArr, oo3 oo3Var, eac eacVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = oo3Var;
        this.e = eacVar;
        this.h = str;
        this.f = jArr;
    }
}
