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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ib7(q37 q37Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ef7 ef7Var, uh7 uh7Var) {
        this.a = (byte) 19;
        this.c = q37Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ef7Var;
        this.f = uh7Var;
    }

    private final void a() {
        af9 af9Var;
        af9 af9Var2;
        d51 d51Var;
        ef9 ef9Var = (ef9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        kr1 kr1Var = ef9Var.l1;
        if ((kr1Var.getCurrentView() instanceof df9) && (d51Var = ((df9) kr1Var.getCurrentView()).s) != null) {
            d51Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!ef9Var.o1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = ef9Var.t1;
                    String charSequence2 = charSequence.toString();
                    int i = cv1.Ed;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (ig3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new cv1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    af9 af9Var3 = ef9Var.u1;
                    if (af9Var3 != null) {
                        af9Var3.i();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (af9Var = ef9Var.u1) != null) {
                    af9Var.d();
                }
                ef9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                ef7.s1(ef9Var.a).n0(false);
                af9 af9Var4 = ef9Var.u1;
                if (af9Var4 != null) {
                    af9Var4.f();
                    ef9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (af9Var2 = ef9Var.u1) != null) {
                af9Var2.d();
                ef9Var.dismiss();
                return;
            }
            return;
        }
        kr1Var.F(kr1Var.b + 1);
        df9 df9Var = (df9) kr1Var.getViewPages()[1];
        if (df9Var != null) {
            odc odcVar = df9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                df9Var.b = null;
                df9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                df9Var.d = null;
                odcVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                df9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                df9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                df9Var.c = null;
                df9Var.d = null;
                odcVar.g3.O(false);
            }
            if (charSequence != null) {
                jo0 jo0Var = df9Var.h;
                ((TextView) jo0Var.b).setText(charSequence);
                ((TextView) jo0Var.b).getText();
                jo0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(120.0f), TLObject.FLAG_31));
                if (odcVar != null) {
                    odcVar.g3.O(true);
                }
            }
        }
    }

    private final void b() {
        ex9 ex9Var = (ex9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        ik6 ik6Var = (ik6) this.h;
        ArrayList arrayList5 = ex9Var.c;
        ArrayList arrayList6 = ex9Var.i;
        int i = ex9Var.a;
        ef7.s1(i).j4(arrayList, true);
        ef7.s1(i).c4(arrayList2, true);
        wl.g(i).d(arrayList3);
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            ex9Var.i(((Long) arrayList4.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < ik6Var.m(); i3++) {
            long j = ik6Var.j(i3);
            a77 a77Var = new a77(ex9Var.a, (TLRPC.Message) ik6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                dx9 dx9Var = (dx9) arrayList6.get(i4);
                if (dx9Var.a == j) {
                    dx9Var.c = a77Var.e1();
                    dx9Var.d = a77Var;
                }
            }
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                dx9 dx9Var2 = (dx9) arrayList5.get(i5);
                if (dx9Var2.a == j) {
                    dx9Var2.c = a77Var.e1();
                    dx9Var2.d = a77Var;
                }
            }
        }
        ex9Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:0x0869, code lost:
    
        if (r10.creator == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0865, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L257;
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
        vrb vrbVar;
        HashMap<String, String> hashMap;
        int i;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        an3 an3Var;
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
        byte b4 = 1;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                ef7 ef7Var = (ef7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                srb srbVar = (srb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (ef7Var.J2 == null || ef7Var.K2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                srbVar.c = wallPaper.slug;
                wrb wrbVar = srbVar.p;
                if (wrbVar != null && ((vrbVar = srbVar.q) != null ? vrbVar.y == srbVar : wrbVar.j0 == srbVar)) {
                    srbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                ef7Var.getMessagesStorage().q1(2, arrayList);
                TLRPC.PhotoSize x = zc4.x(wallPaper.document.thumbs, lq7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    lp5.z().O(Utilities.a(file.getAbsolutePath()) + "@100_100", jl9.k(sb, x.location.local_id, "@100_100"), mp5.c(x, wallPaper.document));
                }
                lq7.e().k(lq7.i4, wallPaper.slug);
                ArrayList arrayList2 = ef7Var.K2.s;
                if (arrayList2 == null || srbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(kf2.e(ef7Var.currentAccount).s(srbVar.n, str2, srbVar, null, null)));
                return;
            case 1:
                kba kbaVar = (kba) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                kbaVar.getMessagesController().j4(arrayList3, true);
                kbaVar.getMessagesController().c4(arrayList4, true);
                kbaVar.getMessagesController().g4(arrayList5);
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    a77 a77Var = new a77(kbaVar.currentAccount, (TLRPC.Message) arrayList6.get(i3), false, z4);
                    long c1 = a77Var.c1();
                    if (c1 != 0 && (hashMap = a77Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList6.get(i3 + 1)).grouped_id != c1)) {
                        a77Var.k.params.put("final", "1");
                    }
                    kbaVar.j0(0L, a77Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i4 = 0; i4 < arrayList7.size(); i4++) {
                        a77 a77Var2 = new a77(kbaVar.currentAccount, (TLRPC.Message) arrayList7.get(i4), false, true);
                        a77Var2.r1 = true;
                        kbaVar.j0(0L, a77Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((di0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (tod) this.h, true);
                return;
            case 3:
                rv0 rv0Var = (rv0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                trb trbVar = rv0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new e31(rv0Var, trbVar).I(R.raw.error, xd6.M0(2131753113, null), hl.M2(xrb.v0(xrb.xj, trbVar), xd6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new e31(rv0Var, trbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    xt7.b(false, rv0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, rv0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    xt7.b(false, rv0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, rv0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        jj.m0(rv0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                rv0 rv0Var2 = (rv0) this.b;
                File file2 = (File) this.f;
                id idVar = (id) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    idVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.c(new ju6(file2, iArr, new bd7((Object) rv0Var2, (Object) iArr, (Object) file2, (Object) idVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                v86 v86Var = (v86) this.e;
                nx0 nx0Var = (nx0) this.f;
                trb trbVar2 = (trb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new r81(frameLayout, atomicBoolean, v86Var, str9, (byte) 0));
                    duration.addListener(new c91(atomicBoolean, v86Var, str9));
                    duration.start();
                    new e31(nx0Var.F, trbVar2).I(R.raw.linkbroken, xd6.M0(2131749221, null), xd6.M0(2131749222, null)).j();
                    return;
                }
                return;
            case 6:
                yf1 yf1Var = (yf1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ff1 ff1Var = (ff1) this.h;
                TLRPC.Chat chat = yf1Var.f;
                yf1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!gd2.T(chat)) {
                            TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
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
                            ef7 messagesController = yf1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            ik6 ik6Var = (ik6) messagesController.q1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = ik6Var == null ? null : (TLRPC.ChannelParticipant) ik6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                break;
                            }
                        }
                    }
                    i = i2;
                    if (gd2.x(chat, channelParticipant, 6) || gd2.x(chat, channelParticipant, 7)) {
                        str = null;
                        b00.s(null, 2131745782, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(Integer.valueOf(i));
                    } else {
                        str = null;
                    }
                    b00.s(str, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                ff1Var.run();
                return;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                eq1 eq1Var = (eq1) this.c;
                fc2 fc2Var = (fc2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                eq1Var.c(false);
                jw5 L = jw5.L(cv1Var, fc2Var);
                dy9 dy9Var = new dy9(cv1Var.getParentActivity(), cv1Var.Da);
                L.p = new fm1(dy9Var, b5);
                L.b(R.drawable.msg_copy, xd6.M0(2131751723, null), new om1(cv1Var, dy9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new lj1(cv1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, hl.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                dy9Var.e(L);
                dy9Var.f(fc2Var, characterStyle, null, false);
                cv1Var.showDialog(dy9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                orc orcVar = (orc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                hy1 hy1Var = (hy1) this.e;
                RectF rectF = (RectF) this.f;
                hl9 hl9Var = (hl9) this.h;
                cVar.getClass();
                orcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hy1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                hy1Var.setLayoutParams(layoutParams);
                hy1Var.post(new vc7((Object) cVar, (Object) frameLayout2, (Object) hy1Var, (Object) hl9Var, (Object) orcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cn3 cn3Var = (cn3) this.d;
                q6c q6cVar = (q6c) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                an3[] an3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    boolean z5 = zArr[0];
                    if (!z5 && (an3Var = (an3) cn3Var.b) != null && an3Var.j) {
                        DictationAsr.L(jArr);
                        q6cVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (z5 || DictationAsr.z((an3) cn3Var.b)) {
                            DictationAsr.W(runnableArr[0]);
                            runnableArr[0] = null;
                            q6cVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final qz4 qz4Var = (qz4) this.b;
                id idVar2 = (id) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                u97 u97Var = (u97) this.e;
                final ngc ngcVar = (ngc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                idVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    u97Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new e31(qz4Var.c, qz4Var.J0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qz4Var.J0, qz4Var.getContext());
                alertDialog$Builder.a.S = xd6.M0(2131749689, null);
                alertDialog$Builder.a.U = a77.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                final id o = alertDialog$Builder.o();
                final gv3 gv3Var = o.n;
                if (gv3Var != null) {
                    gv3Var.setOnLinkPressListener(new u86() { // from class: zy4
                        @Override // u86
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            ngc ngcVar2 = ngcVar;
                            if (ngcVar2 != null) {
                                ngcVar2.a(Boolean.FALSE);
                            }
                            qz4.this.dismiss();
                            clickableSpan.onClick(gv3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((h55) this.b).j((TLMethod) this.c, false, (f55) this.d, (d55) this.e, (e55) this.f, (zyc) this.h);
                return;
            case 12:
                a75 a75Var = (a75) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                c55 c55Var = (c55) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                x65 x65Var = (x65) this.f;
                org.telegram.ui.Wallet.c cVar2 = a75Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    c55Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = x65Var.c;
                a75Var.f.sendRequestTyped(tonconnectclosesession, new ic((byte) 0), new iv4(c55Var, b));
                return;
            case 13:
                a75 a75Var2 = (a75) this.b;
                String str13 = (String) this.h;
                ngc ngcVar2 = (ngc) this.c;
                w65 w65Var = (w65) this.d;
                u45 u45Var = (u45) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    ngcVar2.a(str13);
                    return;
                } else if (!a75Var2.A(w65Var) || a75Var2.i(w65Var)) {
                    ngcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    a75Var2.f.sendRequestTyped(sendtransfer, new ic((byte) 0), new rm1(a75Var2, ngcVar2, w65Var, u45Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                a75 a75Var3 = (a75) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                x65 x65Var2 = (x65) this.d;
                byte[] bArr3 = x65Var2.b;
                af2 af2Var = (af2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = a75Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    af2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = x65Var2.c;
                inputtonconnectoauthsession.proof = x65Var2.d;
                af2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                a75 a75Var4 = (a75) this.b;
                w65 w65Var2 = (w65) this.c;
                u45 u45Var2 = (u45) this.d;
                c55 c55Var2 = (c55) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!a75Var4.A(w65Var2) || a75Var4.i(w65Var2)) {
                    a75Var4.y(w65Var2, u45Var2, null, 0, "Request expired or wallet changed", c55Var2);
                    return;
                } else {
                    a75Var4.y(w65Var2, u45Var2, jSONObject, jSONObject != null ? -1 : 0, str15, c55Var2);
                    return;
                }
            case 16:
                n75 n75Var = (n75) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                co1 co1Var = (co1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                z65 z65Var = (z65) this.h;
                if (n75Var.e || n75Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new gd6(hl.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(xd6.V(null, null, 2131742762, spannableStringBuilder));
                co1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(z65Var, new a65((Object) n75Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) z65Var, (Object) co1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(xd6.M0(2131742550, null));
                co1Var.run();
                return;
            case 17:
                ef6 ef6Var = (ef6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                rf6.R.remove(ef6Var);
                ef6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                ngc ngcVar3 = (ngc) this.d;
                id idVar3 = (id) this.e;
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
                    ed4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (idVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = hl.q0(0, "jpg");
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
                                ed4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (idVar3 != null) {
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
                        if (z3 && ngcVar3 != null) {
                            hl.d3(new sp6(ngcVar3, uri, b5));
                        }
                        if (idVar3 != null) {
                            hl.d3(new qp6(idVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, hl.q0(0, "jpg"));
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
                            hl.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                hl.d3(new sp6(ngcVar3, uri, b5));
                            }
                            if (idVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (idVar3 != null) {
                }
            case 19:
                q37 q37Var = (q37) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                ef7 ef7Var2 = (ef7) this.b;
                uh7 uh7Var = (uh7) this.f;
                x37 x37Var = q37Var.e;
                String str19 = x37Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        ef7Var2.i4(user2, false, false);
                        uh7Var.n1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                x37Var.R(user);
                x37Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                trb trbVar3 = (trb) this.d;
                d51 d51Var = (d51) this.e;
                r61 r61Var = (r61) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new e31(p11.a(context), trbVar3).g0(tL_error4, false);
                    return;
                }
                d51Var.setLoading(false);
                r61Var.dismiss();
                ls2.u(null, 2131746674, new e31(p11.a(context), trbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                ef7 ef7Var3 = (ef7) this.b;
                id idVar4 = (id) this.c;
                fq1 fq1Var = (fq1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (idVar4 != null) {
                    try {
                        idVar4.dismiss();
                    } catch (Exception e4) {
                        ed4.g(e4, true);
                    }
                }
                if (fq1Var != null) {
                    fq1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                ef7Var3.j4(messages_messages.users, false);
                ef7Var3.c4(messages_messages.chats, false);
                ef7Var3.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new cv1(bundle), true);
                return;
            case 22:
                np7 np7Var = (np7) this.b;
                jw5 jw5Var = (jw5) this.c;
                a77 a77Var3 = (a77) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                dy9 dy9Var2 = (dy9) this.f;
                jw5Var.y0 = true;
                if (!TextUtils.isEmpty(a77Var3.z)) {
                    str20 = a77Var3.z.toString();
                } else if (!TextUtils.isEmpty(a77Var3.v)) {
                    str20 = a77Var3.v.toString();
                }
                String str21 = str20;
                hl.G(np7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                dy9Var2.dismiss();
                return;
            case 23:
                np7 np7Var2 = (np7) this.b;
                dt1 dt1Var = (dt1) this.c;
                v86 v86Var2 = (v86) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                dt1Var.c(false);
                ep7 ep7Var = np7Var2.a;
                if (ep7Var.getParentActivity() != null) {
                    jw5 L2 = jw5.L(ep7Var, v86Var2);
                    dy9 e5 = np7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, xd6.M0(2131751723, null), new kp7(np7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new co7(np7Var2, tL_bankCardOpenUrl4, b2), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, hl.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    np7Var2.h(e5, L2, v86Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                ((g48) this.b).x1((TLRPC.TL_error) this.c, (String) this.h, (o38) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 25:
                a();
                return;
            case 26:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                trb trbVar4 = (trb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                fp9 fp9Var = (fp9) this.h;
                ef9 ef9Var = new ef9(context2, trbVar4, 0L, bArr4);
                ef9Var.J0(tL_channels_sponsoredMessageReportResultChooseOption);
                ef9Var.u1 = new nca(eVar2, context2, trbVar4, fp9Var);
                ef9Var.show();
                return;
            case 27:
                ex9 ex9Var = (ex9) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                cx9 cx9Var = (cx9) this.h;
                ex9Var.k = false;
                ex9Var.l = true;
                int i7 = ex9Var.a;
                ef7.s1(i7).j4(arrayList13, true);
                ef7.s1(i7).c4(arrayList14, true);
                wl.g(i7).d(arrayList15);
                ArrayList arrayList17 = ex9Var.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                ex9Var.l();
                if (ex9Var.m) {
                    return;
                }
                cx9Var.run();
                return;
            case 28:
                b();
                return;
            default:
                o1a o1aVar = (o1a) this.b;
                Activity activity = (Activity) this.c;
                id idVar5 = (id) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                byte[] bArr5 = (byte[]) this.f;
                TLRPC.User user3 = (TLRPC.User) this.h;
                o1aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        idVar5.dismiss();
                    } catch (Exception e6) {
                        ed4.g(e6, true);
                    }
                }
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject8;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = 1;
                encryptedChat.a_or_b = bArr5;
                o1aVar.getMessagesController().f4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = ig3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = o1aVar.getConnectionsManager().getCurrentTime();
                o1aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
                o1aVar.getMessagesController().y.add(tL_dialog);
                o1aVar.getMessagesController().h5(null);
                uh7 messagesStorage = o1aVar.getMessagesStorage();
                messagesStorage.a.c(new t07(messagesStorage, encryptedChat, user3, tL_dialog, (byte) 10));
                o1aVar.getNotificationCenter().k(3, new Object[0]);
                o1aVar.getNotificationCenter().k(38, encryptedChat);
                Utilities.d.c(new q0a(o1aVar, b4));
                return;
        }
    }

    public /* synthetic */ ib7(rv0 rv0Var, File file, id idVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = rv0Var;
        this.f = file;
        this.c = idVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ib7(g48 g48Var, TLRPC.TL_error tL_error, String str, o38 o38Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = g48Var;
        this.c = tL_error;
        this.h = str;
        this.d = o38Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ ib7(File file, File file2, boolean[] zArr, ngc ngcVar, id idVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = ngcVar;
        this.e = idVar;
        this.h = zArr2;
    }

    public /* synthetic */ ib7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ib7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ib7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ib7(Runnable[] runnableArr, boolean[] zArr, cn3 cn3Var, q6c q6cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = cn3Var;
        this.e = q6cVar;
        this.h = str;
        this.f = jArr;
    }
}
