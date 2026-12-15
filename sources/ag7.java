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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ag7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ag7(q77 q77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, mj7 mj7Var, am7 am7Var) {
        this.a = (byte) 19;
        this.c = q77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = mj7Var;
        this.f = am7Var;
    }

    private final void a() {
        tu7 tu7Var = (tu7) this.b;
        pu7 pu7Var = (pu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        tu7Var.g.remove(pu7Var);
        if (pu7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            qs9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                tu7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = pu7Var.b[i];
            if (pu7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                tu7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    tu7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    ru7 b = ru7.b(tu7Var.a);
                    String str4 = (String) tu7Var.c.get(tu7.g(message));
                    b.getClass();
                    su7 su7Var = new su7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    su7Var.a = str4;
                    su7Var.b = tL_textWithEntities;
                    b.b.put(str3, su7Var);
                    qu7 qu7Var = b.f;
                    if (qu7Var != null) {
                        bm.r(qu7Var);
                    }
                    qu7 qu7Var2 = new qu7(b, (byte) 0);
                    b.f = qu7Var2;
                    bm.g3(qu7Var2, 2000L);
                }
                tu7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        lk9 lk9Var;
        lk9 lk9Var2;
        o61 o61Var;
        pk9 pk9Var = (pk9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = pk9Var.h1;
        if ((rs1Var.getCurrentView() instanceof ok9) && (o61Var = ((ok9) rs1Var.getCurrentView()).s) != null) {
            o61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!pk9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = pk9Var.p1;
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
                    lk9 lk9Var3 = pk9Var.q1;
                    if (lk9Var3 != null) {
                        lk9Var3.k();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (lk9Var = pk9Var.q1) != null) {
                    lk9Var.d();
                }
                pk9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                mj7.s1(pk9Var.a).n0(false);
                lk9 lk9Var4 = pk9Var.q1;
                if (lk9Var4 != null) {
                    lk9Var4.g();
                    pk9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (lk9Var2 = pk9Var.q1) != null) {
                lk9Var2.d();
                pk9Var.dismiss();
                return;
            }
            return;
        }
        rs1Var.E(rs1Var.b + 1);
        ok9 ok9Var = (ok9) rs1Var.getViewPages()[1];
        if (ok9Var != null) {
            yjc yjcVar = ok9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                ok9Var.b = null;
                ok9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                ok9Var.d = null;
                yjcVar.h3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                ok9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                ok9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                ok9Var.c = null;
                ok9Var.d = null;
                yjcVar.h3.O(false);
            }
            if (charSequence != null) {
                sp0 sp0Var = ok9Var.h;
                ((TextView) sp0Var.b).setText(charSequence);
                ((TextView) sp0Var.b).getText();
                sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                if (yjcVar != null) {
                    yjcVar.h3.O(true);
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
        cyb cybVar;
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
                mj7 mj7Var = (mj7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                zxb zxbVar = (zxb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (mj7Var.L2 == null || mj7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                zxbVar.c = wallPaper.slug;
                dyb dybVar = zxbVar.p;
                if (dybVar != null && ((cybVar = zxbVar.q) != null ? cybVar.y == zxbVar : dybVar.j0 == zxbVar)) {
                    zxbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                mj7Var.getMessagesStorage().t1(2, arrayList);
                TLRPC.PhotoSize x = xf4.x(wallPaper.document.thumbs, sv7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    st5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", qs9.k(sb, x.location.local_id, "@100_100"), tt5.c(x, wallPaper.document));
                }
                sv7.e().k(sv7.k4, wallPaper.slug);
                ArrayList arrayList2 = mj7Var.M2.s;
                if (arrayList2 == null || zxbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(hh2.e(mj7Var.currentAccount).s(zxbVar.n, str2, zxbVar, null, null)));
                return;
            case 1:
                rga rgaVar = (rga) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                rgaVar.getMessagesController().k4(arrayList3, true);
                rgaVar.getMessagesController().d4(arrayList4, true);
                rgaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    bb7 bb7Var = new bb7(rgaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long d1 = bb7Var.d1();
                    if (d1 != 0 && (hashMap = bb7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != d1)) {
                        bb7Var.k.params.put("final", "1");
                    }
                    rgaVar.j0(0L, bb7Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        bb7 bb7Var2 = new bb7(rgaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        bb7Var2.r1 = true;
                        rgaVar.j0(0L, bb7Var2, true);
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
                ayb aybVar = zw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new m41(zw0Var, aybVar).I(R.raw.error, ii6.M0(2131753115, null), bm.O2(eyb.u0(eyb.pj, aybVar), ii6.a0(null, null, 2131753117, str4))).j();
                            return;
                        } else {
                            new m41(zw0Var, aybVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    bz7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, zw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    bz7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, zw0Var);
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
                    Utilities.e.b(new jy6(file2, iArr, new fh7((Object) zw0Var2, (Object) iArr, (Object) file2, (Object) deVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                gd6 gd6Var = (gd6) this.e;
                vy0 vy0Var = (vy0) this.f;
                ayb aybVar2 = (ayb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ea1(frameLayout, atomicBoolean, gd6Var, str9, (byte) 0));
                    duration.addListener(new oa1(atomicBoolean, gd6Var, str9));
                    duration.start();
                    new m41(vy0Var.E, aybVar2).I(R.raw.linkbroken, ii6.M0(2131749196, null), ii6.M0(2131749197, null)).j();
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
                            mj7 messagesController = ih1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            uo6 uo6Var = (uo6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = uo6Var == null ? null : (TLRPC.ChannelParticipant) uo6Var.f(j);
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
                t06 L = t06.L(gw1Var, yd2Var);
                k3a k3aVar = new k3a(gw1Var.getParentActivity(), gw1Var.Ga);
                L.p = new ln1(k3aVar, b4);
                L.b(R.drawable.msg_copy, ii6.M0(2131751725, null), new un1(gw1Var, k3aVar, str10, b2), false);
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
                k3aVar.e(L);
                k3aVar.f(yd2Var, characterStyle, null, false);
                gw1Var.showDialog(k3aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                yxc yxcVar = (yxc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                lz1 lz1Var = (lz1) this.e;
                RectF rectF = (RectF) this.f;
                ip9 ip9Var = (ip9) this.h;
                cVar.getClass();
                yxcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                lz1Var.setLayoutParams(layoutParams);
                lz1Var.post(new wg7((Object) cVar, (Object) frameLayout2, (Object) lz1Var, (Object) ip9Var, (Object) yxcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                lp3 lp3Var = (lp3) this.d;
                adc adcVar = (adc) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                jp3[] jp3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.E((jp3) lp3Var.b)) {
                        DictationAsr.X(jArr);
                        adcVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.D((jp3) lp3Var.b)) {
                            DictationAsr.i0(runnableArr[0]);
                            runnableArr[0] = null;
                            adcVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final q35 q35Var = (q35) this.b;
                de deVar2 = (de) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                be7 be7Var = (be7) this.e;
                final zmc zmcVar = (zmc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                deVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    be7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new m41(q35Var.c, q35Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q35Var.H0, q35Var.getContext());
                alertDialog$Builder.a.S = ii6.M0(2131749685, null);
                alertDialog$Builder.a.U = bb7.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                final de o = alertDialog$Builder.o();
                final wx3 wx3Var = o.n;
                if (wx3Var != null) {
                    wx3Var.setOnLinkPressListener(new fd6() { // from class: z25
                        @Override // fd6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            zmc zmcVar2 = zmcVar;
                            if (zmcVar2 != null) {
                                zmcVar2.a(Boolean.FALSE);
                            }
                            q35.this.dismiss();
                            clickableSpan.onClick(wx3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((m95) this.b).j((TLMethod) this.c, false, (k95) this.d, (i95) this.e, (j95) this.f, (j5d) this.h);
                return;
            case 12:
                fb5 fb5Var = (fb5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                m85 m85Var = (m85) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                cb5 cb5Var = (cb5) this.f;
                org.telegram.ui.Wallet.c cVar2 = fb5Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    m85Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = cb5Var.c;
                fb5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new hy4(m85Var, b));
                return;
            case 13:
                fb5 fb5Var2 = (fb5) this.b;
                String str13 = (String) this.h;
                zmc zmcVar2 = (zmc) this.c;
                bb5 bb5Var = (bb5) this.d;
                z85 z85Var = (z85) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    zmcVar2.a(str13);
                    return;
                } else if (!fb5Var2.A(bb5Var) || fb5Var2.i(bb5Var)) {
                    zmcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    fb5Var2.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new xn1(fb5Var2, zmcVar2, bb5Var, z85Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                fb5 fb5Var3 = (fb5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                cb5 cb5Var2 = (cb5) this.d;
                byte[] bArr3 = cb5Var2.b;
                xg2 xg2Var = (xg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = fb5Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    xg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = cb5Var2.c;
                inputtonconnectoauthsession.proof = cb5Var2.d;
                xg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                fb5 fb5Var4 = (fb5) this.b;
                bb5 bb5Var2 = (bb5) this.c;
                z85 z85Var2 = (z85) this.d;
                m85 m85Var2 = (m85) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!fb5Var4.A(bb5Var2) || fb5Var4.i(bb5Var2)) {
                    fb5Var4.y(bb5Var2, z85Var2, null, 0, "Request expired or wallet changed", m85Var2);
                    return;
                } else {
                    fb5Var4.y(bb5Var2, z85Var2, jSONObject, jSONObject != null ? -1 : 0, str15, m85Var2);
                    return;
                }
            case 16:
                tb5 tb5Var = (tb5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                hb5 hb5Var = (hb5) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                eb5 eb5Var = (eb5) this.h;
                if (tb5Var.e || tb5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new rh6(bm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(ii6.V(null, null, 2131742672, spannableStringBuilder));
                hb5Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(eb5Var, new fa5((Object) tb5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) eb5Var, (Object) hb5Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(ii6.M0(2131742457, null));
                hb5Var.run();
                return;
            case 17:
                pj6 pj6Var = (pj6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                ck6.R.remove(pj6Var);
                pj6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                zmc zmcVar3 = (zmc) this.d;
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
                        if (z3 && zmcVar3 != null) {
                            bm.f3(new yt6(zmcVar3, uri, b4));
                        }
                        if (deVar3 != null) {
                            bm.f3(new xt6(deVar3, zArr3, (byte) 2));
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
                                bm.f3(new yt6(zmcVar3, uri, b4));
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
                q77 q77Var = (q77) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                mj7 mj7Var2 = (mj7) this.b;
                am7 am7Var = (am7) this.f;
                x77 x77Var = q77Var.e;
                String str19 = x77Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        mj7Var2.j4(user2, false, false);
                        am7Var.q1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                x77Var.R(user);
                x77Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                ayb aybVar3 = (ayb) this.d;
                o61 o61Var = (o61) this.e;
                c81 c81Var = (c81) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new m41(x21.a(context), aybVar3).g0(tL_error4, false);
                    return;
                }
                o61Var.setLoading(false);
                c81Var.dismiss();
                zu2.u(null, 2131746597, new m41(x21.a(context), aybVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                mj7 mj7Var3 = (mj7) this.b;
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
                mj7Var3.k4(messages_messages.users, false);
                mj7Var3.d4(messages_messages.chats, false);
                mj7Var3.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new gw1(bundle), true);
                return;
            case 22:
                cu7 cu7Var = (cu7) this.b;
                t06 t06Var = (t06) this.c;
                bb7 bb7Var3 = (bb7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                k3a k3aVar2 = (k3a) this.f;
                t06Var.G0 = true;
                if (!TextUtils.isEmpty(bb7Var3.z)) {
                    str20 = bb7Var3.z.toString();
                } else if (!TextUtils.isEmpty(bb7Var3.v)) {
                    str20 = bb7Var3.v.toString();
                }
                String str21 = str20;
                bm.G(cu7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                k3aVar2.dismiss();
                return;
            case 23:
                cu7 cu7Var2 = (cu7) this.b;
                hu1 hu1Var = (hu1) this.c;
                gd6 gd6Var2 = (gd6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                hu1Var.c(false);
                nt7 nt7Var = cu7Var2.a;
                if (nt7Var.getParentActivity() != null) {
                    t06 L2 = t06.L(nt7Var, gd6Var2);
                    k3a e5 = cu7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, ii6.M0(2131751725, null), new zt7(cu7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new gl7(cu7Var2, tL_bankCardOpenUrl4, (byte) 15), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, bm.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    cu7Var2.h(e5, L2, gd6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((s98) this.b).z1((TLRPC.TL_error) this.c, (String) this.h, (y88) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                ayb aybVar4 = (ayb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                uy9 uy9Var = (uy9) this.h;
                pk9 pk9Var = new pk9(context2, aybVar4, 0L, bArr4);
                pk9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                pk9Var.q1 = new q9d(eVar2, context2, aybVar4, uy9Var);
                pk9Var.show();
                return;
            case 28:
                l2a l2aVar = (l2a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                j2a j2aVar = (j2a) this.h;
                l2aVar.k = false;
                l2aVar.l = true;
                int i5 = l2aVar.a;
                mj7.s1(i5).k4(arrayList13, true);
                mj7.s1(i5).d4(arrayList14, true);
                qm.g(i5).d(arrayList15);
                ArrayList arrayList17 = l2aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                l2aVar.l();
                if (l2aVar.m) {
                    return;
                }
                j2aVar.run();
                return;
            default:
                l2a l2aVar2 = (l2a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                uo6 uo6Var2 = (uo6) this.h;
                ArrayList arrayList22 = l2aVar2.c;
                ArrayList arrayList23 = l2aVar2.i;
                int i6 = l2aVar2.a;
                mj7.s1(i6).k4(arrayList18, true);
                mj7.s1(i6).d4(arrayList19, true);
                qm.g(i6).d(arrayList20);
                for (int i7 = 0; i7 < arrayList21.size(); i7++) {
                    l2aVar2.i(((Long) arrayList21.get(i7)).longValue());
                }
                for (int i8 = 0; i8 < uo6Var2.m(); i8++) {
                    long j2 = uo6Var2.j(i8);
                    bb7 bb7Var4 = new bb7(l2aVar2.a, (TLRPC.Message) uo6Var2.n(i8), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i9 = 0; i9 < arrayList23.size(); i9++) {
                        k2a k2aVar = (k2a) arrayList23.get(i9);
                        if (k2aVar.a == j2) {
                            k2aVar.c = bb7Var4.f1();
                            k2aVar.d = bb7Var4;
                        }
                    }
                    for (int i10 = 0; i10 < arrayList22.size(); i10++) {
                        k2a k2aVar2 = (k2a) arrayList22.get(i10);
                        if (k2aVar2.a == j2) {
                            k2aVar2.c = bb7Var4.f1();
                            k2aVar2.d = bb7Var4;
                        }
                    }
                }
                l2aVar2.k();
                return;
        }
    }

    public /* synthetic */ ag7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ag7(s98 s98Var, TLRPC.TL_error tL_error, String str, y88 y88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = s98Var;
        this.c = tL_error;
        this.h = str;
        this.d = y88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ ag7(File file, File file2, boolean[] zArr, zmc zmcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = zmcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public /* synthetic */ ag7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ag7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ag7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ag7(Runnable[] runnableArr, boolean[] zArr, lp3 lp3Var, adc adcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = lp3Var;
        this.e = adcVar;
        this.h = str;
        this.f = jArr;
    }
}
