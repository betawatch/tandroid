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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jc7(p47 p47Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var, vi7 vi7Var) {
        this.a = (byte) 19;
        this.c = p47Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = vi7Var;
    }

    private final void a() {
        dg9 dg9Var;
        dg9 dg9Var2;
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
                    dg9 dg9Var3 = ig9Var.q1;
                    if (dg9Var3 != null) {
                        dg9Var3.m();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (dg9Var = ig9Var.q1) != null) {
                    dg9Var.e();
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
                dg9 dg9Var4 = ig9Var.q1;
                if (dg9Var4 != null) {
                    dg9Var4.h();
                    ig9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (dg9Var2 = ig9Var.q1) != null) {
                dg9Var2.e();
                ig9Var.dismiss();
                return;
            }
            return;
        }
        vr1Var.E(vr1Var.b + 1);
        hg9 hg9Var = (hg9) vr1Var.getViewPages()[1];
        if (hg9Var != null) {
            tec tecVar = hg9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                hg9Var.b = null;
                hg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                hg9Var.d = null;
                tecVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                hg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                hg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                hg9Var.c = null;
                hg9Var.d = null;
                tecVar.g3.O(false);
            }
            if (charSequence != null) {
                uo0 uo0Var = hg9Var.h;
                ((TextView) uo0Var.b).setText(charSequence);
                ((TextView) uo0Var.b).getText();
                uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_31));
                if (tecVar != null) {
                    tecVar.g3.O(true);
                }
            }
        }
    }

    private final void b() {
        gy9 gy9Var = (gy9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        gl6 gl6Var = (gl6) this.h;
        ArrayList arrayList5 = gy9Var.c;
        ArrayList arrayList6 = gy9Var.i;
        int i = gy9Var.a;
        fg7.s1(i).j4(arrayList, true);
        fg7.s1(i).c4(arrayList2, true);
        vl.g(i).d(arrayList3);
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            gy9Var.i(((Long) arrayList4.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < gl6Var.m(); i3++) {
            long j = gl6Var.j(i3);
            a87 a87Var = new a87(gy9Var.a, (TLRPC.Message) gl6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                fy9 fy9Var = (fy9) arrayList6.get(i4);
                if (fy9Var.a == j) {
                    fy9Var.c = a87Var.e1();
                    fy9Var.d = a87Var;
                }
            }
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                fy9 fy9Var2 = (fy9) arrayList5.get(i5);
                if (fy9Var2.a == j) {
                    fy9Var2.c = a87Var.e1();
                    fy9Var2.d = a87Var;
                }
            }
        }
        gy9Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:276:0x0830, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0869, code lost:
    
        if (r8.creator != false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0865, code lost:
    
        if ((r10 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L256;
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
        atb atbVar;
        HashMap<String, String> hashMap;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        tn3 tn3Var;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        float f = 200.0f;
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
                fg7 fg7Var = (fg7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                xsb xsbVar = (xsb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (fg7Var.J2 == null || fg7Var.K2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                xsbVar.c = wallPaper.slug;
                btb btbVar = xsbVar.p;
                if (btbVar != null && ((atbVar = xsbVar.q) != null ? atbVar.y == xsbVar : btbVar.j0 == xsbVar)) {
                    xsbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                fg7Var.getMessagesStorage().q1(2, arrayList);
                TLRPC.PhotoSize x = vd4.x(wallPaper.document.thumbs, nr7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    iq5.z().O(Utilities.a(file.getAbsolutePath()) + "@100_100", mm9.k(sb, x.location.local_id, "@100_100"), jq5.c(x, wallPaper.document));
                }
                nr7.e().k(nr7.i4, wallPaper.slug);
                ArrayList arrayList2 = fg7Var.K2.s;
                if (arrayList2 == null || xsbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(dg2.e(fg7Var.currentAccount).s(xsbVar.n, str2, xsbVar, null, null)));
                return;
            case 1:
                nca ncaVar = (nca) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                ncaVar.getMessagesController().j4(arrayList3, true);
                ncaVar.getMessagesController().c4(arrayList4, true);
                ncaVar.getMessagesController().g4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    a87 a87Var = new a87(ncaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long c1 = a87Var.c1();
                    if (c1 != 0 && (hashMap = a87Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != c1)) {
                        a87Var.k.params.put("final", "1");
                    }
                    ncaVar.j0(0L, a87Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        a87 a87Var2 = new a87(ncaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        a87Var2.r1 = true;
                        ncaVar.j0(0L, a87Var2, true);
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
                ysb ysbVar = cw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new p31(cw0Var, ysbVar).I(R.raw.error, ve6.M0(2131753113, null), gl.M2(ctb.v0(ctb.xj, ysbVar), ve6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new p31(cw0Var, ysbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    bv7.b(false, cw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, cw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    bv7.b(false, cw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, cw0Var);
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
                    Utilities.e.c(new hv6(file2, iArr, new ce7((Object) cw0Var2, (Object) iArr, (Object) file2, (Object) hdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                t96 t96Var = (t96) this.e;
                yx0 yx0Var = (yx0) this.f;
                ysb ysbVar2 = (ysb) this.h;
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
                    new p31(yx0Var.E, ysbVar2).I(R.raw.linkbroken, ve6.M0(2131749221, null), ve6.M0(2131749222, null)).j();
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
                        if (ae2.T(chat)) {
                            fg7 messagesController = kg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            gl6 gl6Var = (gl6) messagesController.q1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = gl6Var == null ? null : (TLRPC.ChannelParticipant) gl6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull N0 = kg1Var.getMessagesController().N0(chat.id);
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
                    if (ae2.x(chat, channelParticipant, 6) || ae2.x(chat, channelParticipant, 7)) {
                        str = null;
                        m00.s(null, 2131745782, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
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
                ix5 L = ix5.L(ov1Var, yc2Var);
                fz9 fz9Var = new fz9(ov1Var.getParentActivity(), ov1Var.Da);
                L.p = new rm1(fz9Var, b4);
                L.b(R.drawable.msg_copy, ve6.M0(2131751723, null), new an1(ov1Var, fz9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new xj1(ov1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                        f = f;
                    }
                    float f2 = f;
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, gl.M(f2), tL_payments_bankCardData.title);
                    }
                }
                fz9Var.e(L);
                fz9Var.f(yc2Var, characterStyle, null, false);
                ov1Var.showDialog(fz9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                rsc rscVar = (rsc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                ty1 ty1Var = (ty1) this.e;
                RectF rectF = (RectF) this.f;
                km9 km9Var = (km9) this.h;
                cVar.getClass();
                rscVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                ty1Var.setLayoutParams(layoutParams);
                ty1Var.post(new wd7((Object) cVar, (Object) frameLayout2, (Object) ty1Var, (Object) km9Var, (Object) rscVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vn3 vn3Var = (vn3) this.d;
                v7c v7cVar = (v7c) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                tn3[] tn3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    boolean z5 = zArr[0];
                    if (!z5 && (tn3Var = (tn3) vn3Var.b) != null && tn3Var.j) {
                        DictationAsr.L(jArr);
                        v7cVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (z5 || DictationAsr.z((tn3) vn3Var.b)) {
                            DictationAsr.W(runnableArr[0]);
                            runnableArr[0] = null;
                            v7cVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final n05 n05Var = (n05) this.b;
                hd hdVar2 = (hd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                va7 va7Var = (va7) this.e;
                final shc shcVar = (shc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                hdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    va7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new p31(n05Var.c, n05Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n05Var.H0, n05Var.getContext());
                alertDialog$Builder.a.S = ve6.M0(2131749689, null);
                alertDialog$Builder.a.U = a87.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                final hd o = alertDialog$Builder.o();
                final ew3 ew3Var = o.n;
                if (ew3Var != null) {
                    ew3Var.setOnLinkPressListener(new s96() { // from class: wz4
                        @Override // s96
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            shc shcVar2 = shcVar;
                            if (shcVar2 != null) {
                                shcVar2.a(Boolean.FALSE);
                            }
                            n05.this.dismiss();
                            clickableSpan.onClick(ew3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((f65) this.b).j((TLMethod) this.c, false, (d65) this.d, (b65) this.e, (c65) this.f, (c0d) this.h);
                return;
            case 12:
                y75 y75Var = (y75) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                a65 a65Var = (a65) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                v75 v75Var = (v75) this.f;
                org.telegram.ui.Wallet.c cVar2 = y75Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    a65Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = v75Var.c;
                y75Var.f.sendRequestTyped(tonconnectclosesession, new hc((byte) 0), new fw4(a65Var, b));
                return;
            case 13:
                y75 y75Var2 = (y75) this.b;
                String str13 = (String) this.h;
                shc shcVar2 = (shc) this.c;
                u75 u75Var = (u75) this.d;
                s55 s55Var = (s55) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    shcVar2.a(str13);
                    return;
                } else if (!y75Var2.A(u75Var) || y75Var2.i(u75Var)) {
                    shcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    y75Var2.f.sendRequestTyped(sendtransfer, new hc((byte) 0), new dn1(y75Var2, shcVar2, u75Var, s55Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                y75 y75Var3 = (y75) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                v75 v75Var2 = (v75) this.d;
                byte[] bArr3 = v75Var2.b;
                tf2 tf2Var = (tf2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = y75Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    tf2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = v75Var2.c;
                inputtonconnectoauthsession.proof = v75Var2.d;
                tf2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                y75 y75Var4 = (y75) this.b;
                u75 u75Var2 = (u75) this.c;
                s55 s55Var2 = (s55) this.d;
                a65 a65Var2 = (a65) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!y75Var4.A(u75Var2) || y75Var4.i(u75Var2)) {
                    y75Var4.y(u75Var2, s55Var2, null, 0, "Request expired or wallet changed", a65Var2);
                    return;
                } else {
                    y75Var4.y(u75Var2, s55Var2, jSONObject, jSONObject != null ? -1 : 0, str15, a65Var2);
                    return;
                }
            case 16:
                l85 l85Var = (l85) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                po1 po1Var = (po1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                x75 x75Var = (x75) this.h;
                if (l85Var.e || l85Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new ee6(gl.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(ve6.V(null, null, 2131742762, spannableStringBuilder));
                po1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(x75Var, new y65((Object) l85Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) x75Var, (Object) po1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(ve6.M0(2131742550, null));
                po1Var.run();
                return;
            case 17:
                cg6 cg6Var = (cg6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                pg6.R.remove(cg6Var);
                cg6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                shc shcVar3 = (shc) this.d;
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
                    ae4.g(e, z);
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
                                ae4.g(e, z);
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
                        if (z3 && shcVar3 != null) {
                            gl.d3(new qq6(shcVar3, uri, b4));
                        }
                        if (hdVar3 != null) {
                            gl.d3(new oq6(hdVar3, zArr3, (byte) 2));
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
                                gl.d3(new qq6(shcVar3, uri, b4));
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
                p47 p47Var = (p47) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                fg7 fg7Var2 = (fg7) this.b;
                vi7 vi7Var = (vi7) this.f;
                w47 w47Var = p47Var.e;
                String str19 = w47Var.r0;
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
                w47Var.R(user);
                w47Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                ysb ysbVar3 = (ysb) this.d;
                o51 o51Var = (o51) this.e;
                c71 c71Var = (c71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new p31(a21.a(context), ysbVar3).g0(tL_error4, false);
                    return;
                }
                o51Var.setLoading(false);
                c71Var.dismiss();
                et2.u(null, 2131746674, new p31(a21.a(context), ysbVar3), R.raw.chats_infotip, 36);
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
                        ae4.g(e4, true);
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
                pq7 pq7Var = (pq7) this.b;
                ix5 ix5Var = (ix5) this.c;
                a87 a87Var3 = (a87) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                fz9 fz9Var2 = (fz9) this.f;
                ix5Var.y0 = true;
                if (!TextUtils.isEmpty(a87Var3.z)) {
                    str20 = a87Var3.z.toString();
                } else if (!TextUtils.isEmpty(a87Var3.v)) {
                    str20 = a87Var3.v.toString();
                }
                String str21 = str20;
                gl.G(pq7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                fz9Var2.dismiss();
                return;
            case 23:
                pq7 pq7Var2 = (pq7) this.b;
                pt1 pt1Var = (pt1) this.c;
                t96 t96Var2 = (t96) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                pt1Var.c(false);
                gq7 gq7Var = pq7Var2.a;
                if (gq7Var.getParentActivity() != null) {
                    ix5 L2 = ix5.L(gq7Var, t96Var2);
                    fz9 e5 = pq7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, ve6.M0(2131751723, null), new mq7(pq7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new cp7(pq7Var2, tL_bankCardOpenUrl4, (byte) 5), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, gl.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    pq7Var2.h(e5, L2, t96Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                ((j58) this.b).x1((TLRPC.TL_error) this.c, (String) this.h, (r48) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 25:
                a();
                return;
            case 26:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                ysb ysbVar4 = (ysb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                iq9 iq9Var = (iq9) this.h;
                ig9 ig9Var = new ig9(context2, ysbVar4, 0L, bArr4);
                ig9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                ig9Var.q1 = new rda(eVar2, context2, ysbVar4, iq9Var);
                ig9Var.show();
                return;
            case 27:
                gy9 gy9Var = (gy9) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                ey9 ey9Var = (ey9) this.h;
                gy9Var.k = false;
                gy9Var.l = true;
                int i5 = gy9Var.a;
                fg7.s1(i5).j4(arrayList13, true);
                fg7.s1(i5).c4(arrayList14, true);
                vl.g(i5).d(arrayList15);
                ArrayList arrayList17 = gy9Var.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                gy9Var.l();
                if (gy9Var.m) {
                    return;
                }
                ey9Var.run();
                return;
            case 28:
                b();
                return;
            default:
                q2a q2aVar = (q2a) this.b;
                Activity activity = (Activity) this.c;
                hd hdVar5 = (hd) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                byte[] bArr5 = (byte[]) this.f;
                TLRPC.User user3 = (TLRPC.User) this.h;
                q2aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar5.dismiss();
                    } catch (Exception e6) {
                        ae4.g(e6, true);
                    }
                }
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject8;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = 1;
                encryptedChat.a_or_b = bArr5;
                q2aVar.getMessagesController().f4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = bh3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = q2aVar.getConnectionsManager().getCurrentTime();
                q2aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
                q2aVar.getMessagesController().y.add(tL_dialog);
                q2aVar.getMessagesController().h5(null);
                vi7 messagesStorage = q2aVar.getMessagesStorage();
                messagesStorage.a.c(new s17(messagesStorage, encryptedChat, user3, tL_dialog, (byte) 10));
                q2aVar.getNotificationCenter().k(3, new Object[0]);
                q2aVar.getNotificationCenter().k(38, encryptedChat);
                Utilities.d.c(new w0a(q2aVar, b2));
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

    public /* synthetic */ jc7(j58 j58Var, TLRPC.TL_error tL_error, String str, r48 r48Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = j58Var;
        this.c = tL_error;
        this.h = str;
        this.d = r48Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ jc7(File file, File file2, boolean[] zArr, shc shcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = shcVar;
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

    public /* synthetic */ jc7(Runnable[] runnableArr, boolean[] zArr, vn3 vn3Var, v7c v7cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = vn3Var;
        this.e = v7cVar;
        this.h = str;
        this.f = jArr;
    }
}
