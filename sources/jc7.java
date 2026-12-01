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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jc7(o47 o47Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var, vi7 vi7Var) {
        this.a = (byte) 19;
        this.c = o47Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = vi7Var;
    }

    private final void a() {
        eg9 eg9Var;
        eg9 eg9Var2;
        o51 o51Var;
        ig9 ig9Var = (ig9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        vr1 vr1Var = ig9Var.h1;
        if ((vr1Var.getCurrentView() instanceof hg9) && (o51Var = ((hg9) vr1Var.getCurrentView()).s) != null) {
            o51Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!ig9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = ig9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = ov1.Ed;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (bh3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new ov1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    eg9 eg9Var3 = ig9Var.q1;
                    if (eg9Var3 != null) {
                        eg9Var3.m();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (eg9Var = ig9Var.q1) != null) {
                    eg9Var.e();
                }
                ig9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                fg7.s1(ig9Var.a).n0(false);
                eg9 eg9Var4 = ig9Var.q1;
                if (eg9Var4 != null) {
                    eg9Var4.g();
                    ig9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (eg9Var2 = ig9Var.q1) != null) {
                eg9Var2.e();
                ig9Var.dismiss();
                return;
            }
            return;
        }
        vr1Var.E(vr1Var.b + 1);
        hg9 hg9Var = (hg9) vr1Var.getViewPages()[1];
        if (hg9Var != null) {
            vec vecVar = hg9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                hg9Var.b = null;
                hg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                hg9Var.d = null;
                vecVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                hg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                hg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                hg9Var.c = null;
                hg9Var.d = null;
                vecVar.g3.O(false);
            }
            if (charSequence != null) {
                uo0 uo0Var = hg9Var.h;
                ((TextView) uo0Var.b).setText(charSequence);
                ((TextView) uo0Var.b).getText();
                uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_31));
                if (vecVar != null) {
                    vecVar.g3.O(true);
                }
            }
        }
    }

    private final void b() {
        hy9 hy9Var = (hy9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        fl6 fl6Var = (fl6) this.h;
        ArrayList arrayList5 = hy9Var.c;
        ArrayList arrayList6 = hy9Var.i;
        int i = hy9Var.a;
        fg7.s1(i).j4(arrayList, true);
        fg7.s1(i).c4(arrayList2, true);
        vl.g(i).d(arrayList3);
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            hy9Var.i(((Long) arrayList4.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < fl6Var.m(); i3++) {
            long j = fl6Var.j(i3);
            z77 z77Var = new z77(hy9Var.a, (TLRPC.Message) fl6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                gy9 gy9Var = (gy9) arrayList6.get(i4);
                if (gy9Var.a == j) {
                    gy9Var.c = z77Var.e1();
                    gy9Var.d = z77Var;
                }
            }
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                gy9 gy9Var2 = (gy9) arrayList5.get(i5);
                if (gy9Var2.a == j) {
                    gy9Var2.c = z77Var.e1();
                    gy9Var2.d = z77Var;
                }
            }
        }
        hy9Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:0x086a, code lost:
    
        if (r10.creator == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0866, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L257;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x042f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ctb ctbVar;
        HashMap<String, String> hashMap;
        int i;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        sn3 sn3Var;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        int i2 = 33;
        byte b2 = 6;
        byte b3 = 2;
        Uri uri = null;
        r14 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                zsb zsbVar = (zsb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (fg7Var.J2 == null || fg7Var.K2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                zsbVar.c = wallPaper.slug;
                dtb dtbVar = zsbVar.p;
                if (dtbVar != null && ((ctbVar = zsbVar.q) != null ? ctbVar.y == zsbVar : dtbVar.j0 == zsbVar)) {
                    zsbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                fg7Var.getMessagesStorage().q1(2, arrayList);
                TLRPC.PhotoSize x = ud4.x(wallPaper.document.thumbs, or7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    hq5.z().O(Utilities.a(file.getAbsolutePath()) + "@100_100", nm9.k(sb, x.location.local_id, "@100_100"), iq5.c(x, wallPaper.document));
                }
                or7.e().k(or7.i4, wallPaper.slug);
                ArrayList arrayList2 = fg7Var.K2.s;
                if (arrayList2 == null || zsbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(dg2.e(fg7Var.currentAccount).s(zsbVar.n, str2, zsbVar, null, null)));
                return;
            case 1:
                oca ocaVar = (oca) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                ocaVar.getMessagesController().j4(arrayList3, true);
                ocaVar.getMessagesController().c4(arrayList4, true);
                ocaVar.getMessagesController().g4(arrayList5);
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    z77 z77Var = new z77(ocaVar.currentAccount, (TLRPC.Message) arrayList6.get(i3), false, z4);
                    long c1 = z77Var.c1();
                    if (c1 != 0 && (hashMap = z77Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList6.get(i3 + 1)).grouped_id != c1)) {
                        z77Var.k.params.put("final", "1");
                    }
                    ocaVar.j0(0L, z77Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i4 = 0; i4 < arrayList7.size(); i4++) {
                        z77 z77Var2 = new z77(ocaVar.currentAccount, (TLRPC.Message) arrayList7.get(i4), false, true);
                        z77Var2.r1 = true;
                        ocaVar.j0(0L, z77Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((ni0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (pi0) this.h, true);
                return;
            case 3:
                cw0 cw0Var = (cw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                atb atbVar = cw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new p31(cw0Var, atbVar).I(R.raw.error, ue6.M0(2131753113, null), gl.M2(etb.v0(etb.xj, atbVar), ue6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new p31(cw0Var, atbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    cv7.b(false, cw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, cw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    cv7.b(false, cw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, cw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ij.m0(cw0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                cw0 cw0Var2 = (cw0) this.b;
                File file2 = (File) this.f;
                hd hdVar = (hd) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    hdVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.c(new gv6(file2, iArr, new ce7((Object) cw0Var2, (Object) iArr, (Object) file2, (Object) hdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                t96 t96Var = (t96) this.e;
                yx0 yx0Var = (yx0) this.f;
                atb atbVar2 = (atb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new d91(frameLayout, atomicBoolean, t96Var, str9, (byte) 0));
                    duration.addListener(new o91(atomicBoolean, t96Var, str9));
                    duration.start();
                    new p31(yx0Var.E, atbVar2).I(R.raw.linkbroken, ue6.M0(2131749221, null), ue6.M0(2131749222, null)).j();
                    return;
                }
                return;
            case 6:
                kg1 kg1Var = (kg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                rf1 rf1Var = (rf1) this.h;
                TLRPC.Chat chat = kg1Var.f;
                kg1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!ae2.T(chat)) {
                            TLRPC.ChatFull N0 = kg1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b4 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b4);
                                    i = i2;
                                    byte b5 = b4;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        b4 = b5 + 1;
                                    }
                                }
                            }
                        } else {
                            fg7 messagesController = kg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            fl6 fl6Var = (fl6) messagesController.q1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = fl6Var == null ? null : (TLRPC.ChannelParticipant) fl6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                break;
                            }
                        }
                    }
                    i = i2;
                    if (ae2.x(chat, channelParticipant, 6) || ae2.x(chat, channelParticipant, 7)) {
                        str = null;
                        m00.s(null, 2131745780, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(Integer.valueOf(i));
                    } else {
                        str = null;
                    }
                    m00.s(str, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                rf1Var.run();
                return;
            case 7:
                ov1 ov1Var = (ov1) this.b;
                qq1 qq1Var = (qq1) this.c;
                yc2 yc2Var = (yc2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                qq1Var.c(false);
                hx5 L = hx5.L(ov1Var, yc2Var);
                gz9 gz9Var = new gz9(ov1Var.getParentActivity(), ov1Var.Da);
                L.p = new rm1(gz9Var, b4);
                L.b(R.drawable.msg_copy, ue6.M0(2131751723, null), new an1(ov1Var, gz9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new xj1(ov1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, gl.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                gz9Var.e(L);
                gz9Var.f(yc2Var, characterStyle, null, false);
                ov1Var.showDialog(gz9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                tsc tscVar = (tsc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                ty1 ty1Var = (ty1) this.e;
                RectF rectF = (RectF) this.f;
                lm9 lm9Var = (lm9) this.h;
                cVar.getClass();
                tscVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                ty1Var.setLayoutParams(layoutParams);
                ty1Var.post(new wd7((Object) cVar, (Object) frameLayout2, (Object) ty1Var, (Object) lm9Var, (Object) tscVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                un3 un3Var = (un3) this.d;
                x7c x7cVar = (x7c) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                sn3[] sn3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    boolean z5 = zArr[0];
                    if (!z5 && (sn3Var = (sn3) un3Var.b) != null && sn3Var.j) {
                        DictationAsr.L(jArr);
                        x7cVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (z5 || DictationAsr.z((sn3) un3Var.b)) {
                            DictationAsr.W(runnableArr[0]);
                            runnableArr[0] = null;
                            x7cVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final m05 m05Var = (m05) this.b;
                hd hdVar2 = (hd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                va7 va7Var = (va7) this.e;
                final vhc vhcVar = (vhc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                hdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    va7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new p31(m05Var.c, m05Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m05Var.H0, m05Var.getContext());
                alertDialog$Builder.a.S = ue6.M0(2131749689, null);
                alertDialog$Builder.a.U = z77.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                final hd o = alertDialog$Builder.o();
                final dw3 dw3Var = o.n;
                if (dw3Var != null) {
                    dw3Var.setOnLinkPressListener(new s96() { // from class: vz4
                        @Override // s96
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            vhc vhcVar2 = vhcVar;
                            if (vhcVar2 != null) {
                                vhcVar2.a(Boolean.FALSE);
                            }
                            m05.this.dismiss();
                            clickableSpan.onClick(dw3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((e65) this.b).j((TLMethod) this.c, false, (c65) this.d, (a65) this.e, (b65) this.f, (d0d) this.h);
                return;
            case 12:
                x75 x75Var = (x75) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                z55 z55Var = (z55) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                u75 u75Var = (u75) this.f;
                org.telegram.ui.Wallet.c cVar2 = x75Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    z55Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = u75Var.c;
                x75Var.f.sendRequestTyped(tonconnectclosesession, new hc((byte) 0), new ew4(z55Var, b));
                return;
            case 13:
                x75 x75Var2 = (x75) this.b;
                String str13 = (String) this.h;
                vhc vhcVar2 = (vhc) this.c;
                t75 t75Var = (t75) this.d;
                r55 r55Var = (r55) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    vhcVar2.a(str13);
                    return;
                } else if (!x75Var2.A(t75Var) || x75Var2.i(t75Var)) {
                    vhcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    x75Var2.f.sendRequestTyped(sendtransfer, new hc((byte) 0), new dn1(x75Var2, vhcVar2, t75Var, r55Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                x75 x75Var3 = (x75) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                u75 u75Var2 = (u75) this.d;
                byte[] bArr3 = u75Var2.b;
                tf2 tf2Var = (tf2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = x75Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    tf2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = u75Var2.c;
                inputtonconnectoauthsession.proof = u75Var2.d;
                tf2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                x75 x75Var4 = (x75) this.b;
                t75 t75Var2 = (t75) this.c;
                r55 r55Var2 = (r55) this.d;
                z55 z55Var2 = (z55) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!x75Var4.A(t75Var2) || x75Var4.i(t75Var2)) {
                    x75Var4.y(t75Var2, r55Var2, null, 0, "Request expired or wallet changed", z55Var2);
                    return;
                } else {
                    x75Var4.y(t75Var2, r55Var2, jSONObject, jSONObject != null ? -1 : 0, str15, z55Var2);
                    return;
                }
            case 16:
                k85 k85Var = (k85) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                po1 po1Var = (po1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                w75 w75Var = (w75) this.h;
                if (k85Var.e || k85Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new de6(gl.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(ue6.V(null, null, 2131742760, spannableStringBuilder));
                po1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(w75Var, new x65((Object) k85Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) w75Var, (Object) po1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(ue6.M0(2131742548, null));
                po1Var.run();
                return;
            case 17:
                bg6 bg6Var = (bg6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                og6.R.remove(bg6Var);
                bg6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                vhc vhcVar3 = (vhc) this.d;
                hd hdVar3 = (hd) this.e;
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
                    zd4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (hdVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = gl.q0(0, "jpg");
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
                                zd4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (hdVar3 != null) {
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
                        if (z3 && vhcVar3 != null) {
                            gl.d3(new pq6(vhcVar3, uri, b4));
                        }
                        if (hdVar3 != null) {
                            gl.d3(new nq6(hdVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, gl.q0(0, "jpg"));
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
                            gl.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                gl.d3(new pq6(vhcVar3, uri, b4));
                            }
                            if (hdVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (hdVar3 != null) {
                }
            case 19:
                o47 o47Var = (o47) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                fg7 fg7Var2 = (fg7) this.b;
                vi7 vi7Var = (vi7) this.f;
                v47 v47Var = o47Var.e;
                String str19 = v47Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        fg7Var2.i4(user2, false, false);
                        vi7Var.n1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                v47Var.R(user);
                v47Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                atb atbVar3 = (atb) this.d;
                o51 o51Var = (o51) this.e;
                c71 c71Var = (c71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new p31(a21.a(context), atbVar3).g0(tL_error4, false);
                    return;
                }
                o51Var.setLoading(false);
                c71Var.dismiss();
                et2.u(null, 2131746672, new p31(a21.a(context), atbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                fg7 fg7Var3 = (fg7) this.b;
                hd hdVar4 = (hd) this.c;
                rq1 rq1Var = (rq1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (hdVar4 != null) {
                    try {
                        hdVar4.dismiss();
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                    }
                }
                if (rq1Var != null) {
                    rq1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                fg7Var3.j4(messages_messages.users, false);
                fg7Var3.c4(messages_messages.chats, false);
                fg7Var3.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new ov1(bundle), true);
                return;
            case 22:
                qq7 qq7Var = (qq7) this.b;
                hx5 hx5Var = (hx5) this.c;
                z77 z77Var3 = (z77) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                gz9 gz9Var2 = (gz9) this.f;
                hx5Var.y0 = true;
                if (!TextUtils.isEmpty(z77Var3.z)) {
                    str20 = z77Var3.z.toString();
                } else if (!TextUtils.isEmpty(z77Var3.v)) {
                    str20 = z77Var3.v.toString();
                }
                String str21 = str20;
                gl.G(qq7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                gz9Var2.dismiss();
                return;
            case 23:
                qq7 qq7Var2 = (qq7) this.b;
                pt1 pt1Var = (pt1) this.c;
                t96 t96Var2 = (t96) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                pt1Var.c(false);
                hq7 hq7Var = qq7Var2.a;
                if (hq7Var.getParentActivity() != null) {
                    hx5 L2 = hx5.L(hq7Var, t96Var2);
                    gz9 e5 = qq7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, ue6.M0(2131751723, null), new nq7(qq7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new cp7(qq7Var2, tL_bankCardOpenUrl4, b2), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, gl.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    qq7Var2.h(e5, L2, t96Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                ((l58) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (s48) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 25:
                a();
                return;
            case 26:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                atb atbVar4 = (atb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                ko9 ko9Var = (ko9) this.h;
                ig9 ig9Var = new ig9(context2, atbVar4, 0L, bArr4);
                ig9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                ig9Var.q1 = new sda(eVar2, context2, atbVar4, ko9Var);
                ig9Var.show();
                return;
            case 27:
                hy9 hy9Var = (hy9) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                fy9 fy9Var = (fy9) this.h;
                hy9Var.k = false;
                hy9Var.l = true;
                int i7 = hy9Var.a;
                fg7.s1(i7).j4(arrayList13, true);
                fg7.s1(i7).c4(arrayList14, true);
                vl.g(i7).d(arrayList15);
                ArrayList arrayList17 = hy9Var.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                hy9Var.l();
                if (hy9Var.m) {
                    return;
                }
                fy9Var.run();
                return;
            case 28:
                b();
                return;
            default:
                r2a r2aVar = (r2a) this.b;
                Activity activity = (Activity) this.c;
                hd hdVar5 = (hd) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                byte[] bArr5 = (byte[]) this.f;
                TLRPC.User user3 = (TLRPC.User) this.h;
                r2aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar5.dismiss();
                    } catch (Exception e6) {
                        zd4.g(e6, true);
                    }
                }
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject8;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = 1;
                encryptedChat.a_or_b = bArr5;
                r2aVar.getMessagesController().f4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = bh3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = r2aVar.getConnectionsManager().getCurrentTime();
                r2aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
                r2aVar.getMessagesController().y.add(tL_dialog);
                r2aVar.getMessagesController().h5(null);
                vi7 messagesStorage = r2aVar.getMessagesStorage();
                messagesStorage.a.c(new r17(messagesStorage, encryptedChat, user3, tL_dialog, (byte) 10));
                r2aVar.getNotificationCenter().k(3, new Object[0]);
                r2aVar.getNotificationCenter().k(38, encryptedChat);
                Utilities.d.c(new n0a(r2aVar, (byte) 5));
                return;
        }
    }

    public /* synthetic */ jc7(cw0 cw0Var, File file, hd hdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = cw0Var;
        this.f = file;
        this.c = hdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ jc7(l58 l58Var, TLRPC.TL_error tL_error, String str, s48 s48Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = l58Var;
        this.c = tL_error;
        this.h = str;
        this.d = s48Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ jc7(File file, File file2, boolean[] zArr, vhc vhcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = vhcVar;
        this.e = hdVar;
        this.h = zArr2;
    }

    public /* synthetic */ jc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ jc7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ jc7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ jc7(Runnable[] runnableArr, boolean[] zArr, un3 un3Var, x7c x7cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = un3Var;
        this.e = x7cVar;
        this.h = str;
        this.f = jArr;
    }
}
