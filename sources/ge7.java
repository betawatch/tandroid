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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ge7(z57 z57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, qh7 qh7Var, gk7 gk7Var) {
        this.a = (byte) 19;
        this.c = z57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = qh7Var;
        this.f = gk7Var;
    }

    private final void a() {
        at7 at7Var = (at7) this.b;
        ws7 ws7Var = (ws7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        at7Var.g.remove(ws7Var);
        if (ws7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            to9.s(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                at7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = ws7Var.b[i];
            if (ws7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                at7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    at7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    ys7 b = ys7.b(at7Var.a);
                    String str4 = (String) at7Var.c.get(at7.g(message));
                    b.getClass();
                    zs7 zs7Var = new zs7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    zs7Var.a = str4;
                    zs7Var.b = tL_textWithEntities;
                    b.b.put(str3, zs7Var);
                    xs7 xs7Var = b.f;
                    if (xs7Var != null) {
                        ul.r(xs7Var);
                    }
                    xs7 xs7Var2 = new xs7(b, (byte) 0);
                    b.f = xs7Var2;
                    ul.f3(xs7Var2, 2000L);
                }
                at7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ki9 ki9Var;
        ki9 ki9Var2;
        g61 g61Var;
        oi9 oi9Var = (oi9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        os1 os1Var = oi9Var.h1;
        if ((os1Var.getCurrentView() instanceof ni9) && (g61Var = ((ni9) os1Var.getCurrentView()).s) != null) {
            g61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!oi9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = oi9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = gw1.Md;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (ai3.D(j)) {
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
                    ki9 ki9Var3 = oi9Var.q1;
                    if (ki9Var3 != null) {
                        ki9Var3.j();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (ki9Var = oi9Var.q1) != null) {
                    ki9Var.d();
                }
                oi9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                qh7.s1(oi9Var.a).n0(false);
                ki9 ki9Var4 = oi9Var.q1;
                if (ki9Var4 != null) {
                    ki9Var4.f();
                    oi9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ki9Var2 = oi9Var.q1) != null) {
                ki9Var2.d();
                oi9Var.dismiss();
                return;
            }
            return;
        }
        os1Var.E(os1Var.b + 1);
        ni9 ni9Var = (ni9) os1Var.getViewPages()[1];
        if (ni9Var != null) {
            mhc mhcVar = ni9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                ni9Var.b = null;
                ni9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                ni9Var.d = null;
                mhcVar.h3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                ni9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                ni9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                ni9Var.c = null;
                ni9Var.d = null;
                mhcVar.h3.O(false);
            }
            if (charSequence != null) {
                mp0 mp0Var = ni9Var.h;
                ((TextView) mp0Var.b).setText(charSequence);
                ((TextView) mp0Var.b).getText();
                mp0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(120.0f), TLObject.FLAG_31));
                if (mhcVar != null) {
                    mhcVar.h3.O(true);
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
        qvb qvbVar;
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
                qh7 qh7Var = (qh7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                mvb mvbVar = (mvb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (qh7Var.L2 == null || qh7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                mvbVar.c = wallPaper.slug;
                rvb rvbVar = mvbVar.p;
                if (rvbVar != null && ((qvbVar = mvbVar.q) != null ? qvbVar.y == mvbVar : rvbVar.j0 == mvbVar)) {
                    mvbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                qh7Var.getMessagesStorage().r1(2, arrayList);
                TLRPC.PhotoSize x = df4.x(wallPaper.document.thumbs, yt7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    rr5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", to9.l(sb, x.location.local_id, "@100_100"), sr5.c(x, wallPaper.document));
                }
                yt7.e().k(yt7.k4, wallPaper.slug);
                ArrayList arrayList2 = qh7Var.M2.s;
                if (arrayList2 == null || mvbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(vg2.e(qh7Var.currentAccount).s(mvbVar.n, str2, mvbVar, null, null)));
                return;
            case 1:
                vea veaVar = (vea) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                veaVar.getMessagesController().k4(arrayList3, true);
                veaVar.getMessagesController().d4(arrayList4, true);
                veaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    k97 k97Var = new k97(veaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long d1 = k97Var.d1();
                    if (d1 != 0 && (hashMap = k97Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != d1)) {
                        k97Var.k.params.put("final", "1");
                    }
                    veaVar.j0(0L, k97Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        k97 k97Var2 = new k97(veaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        k97Var2.r1 = true;
                        veaVar.j0(0L, k97Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((gj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (ij0) this.h, true);
                return;
            case 3:
                uw0 uw0Var = (uw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                nvb nvbVar = uw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new h41(uw0Var, nvbVar).I(R.raw.error, fg6.M0(2131753114, null), ul.N2(svb.w0(svb.vj, nvbVar), fg6.a0(null, null, 2131753116, str4))).j();
                            return;
                        } else {
                            new h41(uw0Var, nvbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ix7.b(false, uw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, uw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ix7.b(false, uw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, uw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        xj.m0(uw0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                uw0 uw0Var2 = (uw0) this.b;
                File file2 = (File) this.f;
                wd wdVar = (wd) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    wdVar.d(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new rw6(file2, iArr, new lf7((Object) uw0Var2, (Object) iArr, (Object) file2, (Object) wdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                db6 db6Var = (db6) this.e;
                qy0 qy0Var = (qy0) this.f;
                nvb nvbVar2 = (nvb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new v91(frameLayout, atomicBoolean, db6Var, str9, (byte) 0));
                    duration.addListener(new ga1(atomicBoolean, db6Var, str9));
                    duration.start();
                    new h41(qy0Var.E, nvbVar2).I(R.raw.linkbroken, fg6.M0(2131749222, null), fg6.M0(2131749223, null)).j();
                    return;
                }
                return;
            case 6:
                dh1 dh1Var = (dh1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                kg1 kg1Var = (kg1) this.h;
                TLRPC.Chat chat = dh1Var.f;
                dh1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (se2.T(chat)) {
                            qh7 messagesController = dh1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            qm6 qm6Var = (qm6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = qm6Var == null ? null : (TLRPC.ChannelParticipant) qm6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull N0 = dh1Var.getMessagesController().N0(chat.id);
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
                    if (se2.x(chat, channelParticipant, 6) || se2.x(chat, channelParticipant, 7)) {
                        str = null;
                        f10.s(null, 2131745735, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    f10.s(str, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                kg1Var.run();
                return;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                jr1 jr1Var = (jr1) this.c;
                qd2 qd2Var = (qd2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                jr1Var.c(false);
                sy5 L = sy5.L(gw1Var, qd2Var);
                o1a o1aVar = new o1a(gw1Var.getParentActivity(), gw1Var.Da);
                L.p = new kn1(o1aVar, b4);
                L.b(R.drawable.msg_copy, fg6.M0(2131751724, null), new tn1(gw1Var, o1aVar, str10, b2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new qk1(gw1Var, tL_bankCardOpenUrl2, (byte) 10), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, ul.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                o1aVar.e(L);
                o1aVar.f(qd2Var, characterStyle, null, false);
                gw1Var.showDialog(o1aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                kvc kvcVar = (kvc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                lz1 lz1Var = (lz1) this.e;
                RectF rectF = (RectF) this.f;
                ax9 ax9Var = (ax9) this.h;
                cVar.getClass();
                kvcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                lz1Var.setLayoutParams(layoutParams);
                lz1Var.post(new cf7((Object) cVar, (Object) frameLayout2, (Object) lz1Var, (Object) ax9Var, (Object) kvcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                uo3 uo3Var = (uo3) this.d;
                kac kacVar = (kac) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                so3[] so3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.C((so3) uo3Var.b)) {
                        DictationAsr.T(jArr);
                        kacVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.B((so3) uo3Var.b)) {
                            DictationAsr.e0(runnableArr[0]);
                            runnableArr[0] = null;
                            kacVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final w15 w15Var = (w15) this.b;
                wd wdVar2 = (wd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                hc7 hc7Var = (hc7) this.e;
                final mkc mkcVar = (mkc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                wdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    hc7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new h41(w15Var.c, w15Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w15Var.H0, w15Var.getContext());
                alertDialog$Builder.a.S = fg6.M0(2131749690, null);
                alertDialog$Builder.a.U = k97.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                final wd o = alertDialog$Builder.o();
                final dx3 dx3Var = o.n;
                if (dx3Var != null) {
                    dx3Var.setOnLinkPressListener(new cb6() { // from class: f15
                        @Override // cb6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            mkc mkcVar2 = mkcVar;
                            if (mkcVar2 != null) {
                                mkcVar2.a(Boolean.FALSE);
                            }
                            w15.this.dismiss();
                            clickableSpan.onClick(dx3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((o75) this.b).j((TLMethod) this.c, false, (m75) this.d, (k75) this.e, (l75) this.f, (t2d) this.h);
                return;
            case 12:
                h95 h95Var = (h95) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                j75 j75Var = (j75) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                e95 e95Var = (e95) this.f;
                org.telegram.ui.Wallet.c cVar2 = h95Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    j75Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = e95Var.c;
                h95Var.f.sendRequestTyped(tonconnectclosesession, new sc((byte) 0), new ox4(j75Var, b));
                return;
            case 13:
                h95 h95Var2 = (h95) this.b;
                String str13 = (String) this.h;
                mkc mkcVar2 = (mkc) this.c;
                d95 d95Var = (d95) this.d;
                b75 b75Var = (b75) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    mkcVar2.a(str13);
                    return;
                } else if (!h95Var2.A(d95Var) || h95Var2.i(d95Var)) {
                    mkcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    h95Var2.f.sendRequestTyped(sendtransfer, new sc((byte) 0), new wn1(h95Var2, mkcVar2, d95Var, b75Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                h95 h95Var3 = (h95) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                e95 e95Var2 = (e95) this.d;
                byte[] bArr3 = e95Var2.b;
                lg2 lg2Var = (lg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = h95Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    lg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = e95Var2.c;
                inputtonconnectoauthsession.proof = e95Var2.d;
                lg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                h95 h95Var4 = (h95) this.b;
                d95 d95Var2 = (d95) this.c;
                b75 b75Var2 = (b75) this.d;
                j75 j75Var2 = (j75) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!h95Var4.A(d95Var2) || h95Var4.i(d95Var2)) {
                    h95Var4.y(d95Var2, b75Var2, null, 0, "Request expired or wallet changed", j75Var2);
                    return;
                } else {
                    h95Var4.y(d95Var2, b75Var2, jSONObject, jSONObject != null ? -1 : 0, str15, j75Var2);
                    return;
                }
            case 16:
                u95 u95Var = (u95) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                jp1 jp1Var = (jp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                g95 g95Var = (g95) this.h;
                if (u95Var.e || u95Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new of6(ul.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(fg6.V(null, null, 2131742712, spannableStringBuilder));
                jp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(g95Var, new h85((Object) u95Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) g95Var, (Object) jp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(fg6.M0(2131742500, null));
                jp1Var.run();
                return;
            case 17:
                mh6 mh6Var = (mh6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                zh6.R.remove(mh6Var);
                mh6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                mkc mkcVar3 = (mkc) this.d;
                wd wdVar3 = (wd) this.e;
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
                    if4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (wdVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = ul.q0(0, "jpg");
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
                                if4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (wdVar3 != null) {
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
                        if (z3 && mkcVar3 != null) {
                            ul.e3(new bs6(mkcVar3, uri, b4));
                        }
                        if (wdVar3 != null) {
                            ul.e3(new zr6(wdVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, ul.q0(0, "jpg"));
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
                            ul.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                ul.e3(new bs6(mkcVar3, uri, b4));
                            }
                            if (wdVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (wdVar3 != null) {
                }
            case 19:
                z57 z57Var = (z57) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                qh7 qh7Var2 = (qh7) this.b;
                gk7 gk7Var = (gk7) this.f;
                g67 g67Var = z57Var.e;
                String str19 = g67Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        qh7Var2.j4(user2, false, false);
                        gk7Var.o1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                g67Var.R(user);
                g67Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                nvb nvbVar3 = (nvb) this.d;
                g61 g61Var = (g61) this.e;
                u71 u71Var = (u71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new h41(s21.a(context), nvbVar3).g0(tL_error4, false);
                    return;
                }
                g61Var.setLoading(false);
                u71Var.dismiss();
                gu2.u(null, 2131746630, new h41(s21.a(context), nvbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                qh7 qh7Var3 = (qh7) this.b;
                wd wdVar4 = (wd) this.c;
                kr1 kr1Var = (kr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (wdVar4 != null) {
                    try {
                        wdVar4.dismiss();
                    } catch (Exception e4) {
                        if4.g(e4, true);
                    }
                }
                if (kr1Var != null) {
                    kr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                qh7Var3.k4(messages_messages.users, false);
                qh7Var3.d4(messages_messages.chats, false);
                qh7Var3.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new gw1(bundle), true);
                return;
            case 22:
                hs7 hs7Var = (hs7) this.b;
                sy5 sy5Var = (sy5) this.c;
                k97 k97Var3 = (k97) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                o1a o1aVar2 = (o1a) this.f;
                sy5Var.G0 = true;
                if (!TextUtils.isEmpty(k97Var3.z)) {
                    str20 = k97Var3.z.toString();
                } else if (!TextUtils.isEmpty(k97Var3.v)) {
                    str20 = k97Var3.v.toString();
                }
                String str21 = str20;
                ul.G(hs7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                o1aVar2.dismiss();
                return;
            case 23:
                hs7 hs7Var2 = (hs7) this.b;
                hu1 hu1Var = (hu1) this.c;
                db6 db6Var2 = (db6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                hu1Var.c(false);
                rr7 rr7Var = hs7Var2.a;
                if (rr7Var.getParentActivity() != null) {
                    sy5 L2 = sy5.L(rr7Var, db6Var2);
                    o1a e5 = hs7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, fg6.M0(2131751724, null), new es7(hs7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new sj7(hs7Var2, tL_bankCardOpenUrl4, (byte) 12), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, ul.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    hs7Var2.h(e5, L2, db6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((r78) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (z68) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                nvb nvbVar4 = (nvb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                si9 si9Var = (si9) this.h;
                oi9 oi9Var = new oi9(context2, nvbVar4, 0L, bArr4);
                oi9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                oi9Var.q1 = new zfa(eVar2, context2, nvbVar4, si9Var);
                oi9Var.show();
                return;
            case 28:
                p0a p0aVar = (p0a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                n0a n0aVar = (n0a) this.h;
                p0aVar.k = false;
                p0aVar.l = true;
                int i5 = p0aVar.a;
                qh7.s1(i5).k4(arrayList13, true);
                qh7.s1(i5).d4(arrayList14, true);
                jm.g(i5).d(arrayList15);
                ArrayList arrayList17 = p0aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                p0aVar.l();
                if (p0aVar.m) {
                    return;
                }
                n0aVar.run();
                return;
            default:
                p0a p0aVar2 = (p0a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                qm6 qm6Var2 = (qm6) this.h;
                ArrayList arrayList22 = p0aVar2.c;
                ArrayList arrayList23 = p0aVar2.i;
                int i6 = p0aVar2.a;
                qh7.s1(i6).k4(arrayList18, true);
                qh7.s1(i6).d4(arrayList19, true);
                jm.g(i6).d(arrayList20);
                for (int i7 = 0; i7 < arrayList21.size(); i7++) {
                    p0aVar2.i(((Long) arrayList21.get(i7)).longValue());
                }
                for (int i8 = 0; i8 < qm6Var2.m(); i8++) {
                    long j2 = qm6Var2.j(i8);
                    k97 k97Var4 = new k97(p0aVar2.a, (TLRPC.Message) qm6Var2.n(i8), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i9 = 0; i9 < arrayList23.size(); i9++) {
                        o0a o0aVar = (o0a) arrayList23.get(i9);
                        if (o0aVar.a == j2) {
                            o0aVar.c = k97Var4.f1();
                            o0aVar.d = k97Var4;
                        }
                    }
                    for (int i10 = 0; i10 < arrayList22.size(); i10++) {
                        o0a o0aVar2 = (o0a) arrayList22.get(i10);
                        if (o0aVar2.a == j2) {
                            o0aVar2.c = k97Var4.f1();
                            o0aVar2.d = k97Var4;
                        }
                    }
                }
                p0aVar2.k();
                return;
        }
    }

    public /* synthetic */ ge7(uw0 uw0Var, File file, wd wdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = uw0Var;
        this.f = file;
        this.c = wdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ge7(r78 r78Var, TLRPC.TL_error tL_error, String str, z68 z68Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = r78Var;
        this.c = tL_error;
        this.h = str;
        this.d = z68Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ ge7(File file, File file2, boolean[] zArr, mkc mkcVar, wd wdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = mkcVar;
        this.e = wdVar;
        this.h = zArr2;
    }

    public /* synthetic */ ge7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ge7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ge7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ge7(Runnable[] runnableArr, boolean[] zArr, uo3 uo3Var, kac kacVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = uo3Var;
        this.e = kacVar;
        this.h = str;
        this.f = jArr;
    }
}
