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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rl7(id7 id7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ep7 ep7Var, sr7 sr7Var) {
        this.a = (byte) 20;
        this.c = id7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ep7Var;
        this.f = sr7Var;
    }

    private final void a() {
        v08 v08Var = (v08) this.b;
        r08 r08Var = (r08) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        v08Var.g.remove(r08Var);
        if (r08Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            le9.s(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                v08Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = r08Var.b[i];
            if (r08Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                v08Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    v08Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    t08 b2 = t08.b(v08Var.a);
                    String str4 = (String) v08Var.c.get(v08.g(message));
                    b2.getClass();
                    u08 u08Var = new u08();
                    if (str4 == null) {
                        str4 = "";
                    }
                    u08Var.a = str4;
                    u08Var.b = tL_textWithEntities;
                    b2.b.put(str3, u08Var);
                    s08 s08Var = b2.f;
                    if (s08Var != null) {
                        cm.r(s08Var);
                    }
                    s08 s08Var2 = new s08(b2, b);
                    b2.f = s08Var2;
                    cm.g3(s08Var2, 2000L);
                }
                v08Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        kr9 kr9Var;
        kr9 kr9Var2;
        f71 f71Var;
        or9 or9Var = (or9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        jt1 jt1Var = or9Var.k1;
        if ((jt1Var.getCurrentView() instanceof nr9) && (f71Var = ((nr9) jt1Var.getCurrentView()).s) != null) {
            f71Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!or9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = or9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = zw1.Td;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (gl3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new zw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    kr9 kr9Var3 = or9Var.t1;
                    if (kr9Var3 != null) {
                        kr9Var3.o();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (kr9Var = or9Var.t1) != null) {
                    kr9Var.b();
                }
                or9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                ep7.s1(or9Var.a).n0(false);
                kr9 kr9Var4 = or9Var.t1;
                if (kr9Var4 != null) {
                    kr9Var4.e();
                    or9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (kr9Var2 = or9Var.t1) != null) {
                kr9Var2.b();
                or9Var.dismiss();
                return;
            }
            return;
        }
        jt1Var.E(jt1Var.b + 1);
        nr9 nr9Var = (nr9) jt1Var.getViewPages()[1];
        if (nr9Var != null) {
            qsc qscVar = nr9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                nr9Var.b = null;
                nr9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                nr9Var.d = null;
                qscVar.k3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                nr9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                nr9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                nr9Var.c = null;
                nr9Var.d = null;
                qscVar.k3.O(false);
            }
            if (charSequence != null) {
                iq0 iq0Var = nr9Var.h;
                ((TextView) iq0Var.b).setText(charSequence);
                ((TextView) iq0Var.b).getText();
                iq0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(120.0f), TLObject.FLAG_31));
                if (qscVar != null) {
                    qscVar.k3.O(true);
                }
            }
        }
    }

    private final void c() {
        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
        Context context = (Context) this.c;
        f6c f6cVar = (f6c) this.d;
        byte[] bArr = (byte[]) this.e;
        e eVar = (e) this.f;
        ay9 ay9Var = (ay9) this.h;
        or9 or9Var = new or9(context, f6cVar, 0L, bArr);
        or9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
        or9Var.t1 = new zpa(eVar, context, f6cVar, ay9Var, (byte) 15);
        or9Var.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x07be, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x07f7, code lost:
    
        if (r9.creator != false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x07f3, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L265;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x02b6 -> B:81:0x02b9). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        h6c h6cVar;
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
                ep7 ep7Var = (ep7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                e6c e6cVar = (e6c) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (ep7Var.O2 == null || ep7Var.P2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                e6cVar.c = wallPaper.slug;
                i6c i6cVar = e6cVar.p;
                if (i6cVar != null && ((h6cVar = e6cVar.q) != null ? h6cVar.y == e6cVar : i6cVar.m0 == e6cVar)) {
                    e6cVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                ep7Var.getMessagesStorage().t1(2, arrayList);
                TLRPC.PhotoSize x = kj4.x(wallPaper.document.thumbs, v18.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    py5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", cyb.h(sb, x.location.local_id, "@100_100"), qy5.c(x, wallPaper.document));
                }
                v18.e().k(v18.k4, wallPaper.slug);
                ArrayList arrayList2 = ep7Var.P2.s;
                if (arrayList2 == null || e6cVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(ki2.e(ep7Var.currentAccount).s(e6cVar.n, str2, e6cVar, null, null)));
                return;
            case 1:
                noa noaVar = (noa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                noaVar.getMessagesController().k4(arrayList3, true);
                noaVar.getMessagesController().d4(arrayList4, true);
                noaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    ug7 ug7Var = new ug7(noaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long d1 = ug7Var.d1();
                    if (d1 != j && (hashMap = ug7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != d1)) {
                        ug7Var.k.params.put("final", "1");
                    }
                    noaVar.j0(j, ug7Var, true);
                    i++;
                    z4 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        ug7 ug7Var2 = new ug7(noaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        ug7Var2.r1 = true;
                        noaVar.j0(0L, ug7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((yj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (p5e) this.h, true);
                return;
            case 3:
                nx0 nx0Var = (nx0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                f6c f6cVar = nx0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new d51(nx0Var, f6cVar).I(R.raw.error, on6.M0(2131753115, null), cm.O2(j6c.u0(j6c.pj, f6cVar), on6.a0(null, null, 2131753117, str4))).j();
                            return;
                        } else {
                            new d51(nx0Var, f6cVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    e58.b(false, nx0Var.Q, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, nx0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    e58.b(false, nx0Var.Q, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, nx0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ek.m0(nx0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                nx0 nx0Var2 = (nx0) this.b;
                File file2 = (File) this.f;
                ee eeVar = (ee) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    eeVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new e47((Object) file2, (Object) iArr, (Object) new wm7((Object) nx0Var2, (Object) iArr, (Object) file2, (Object) eeVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                mi6 mi6Var = (mi6) this.e;
                jz0 jz0Var = (jz0) this.f;
                f6c f6cVar2 = (f6c) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new va1(frameLayout, atomicBoolean, mi6Var, str9, (byte) 0));
                    duration.addListener(new fb1(atomicBoolean, mi6Var, str9));
                    duration.start();
                    new d51(jz0Var.H, f6cVar2).I(R.raw.linkbroken, on6.M0(2131749160, null), on6.M0(2131749161, null)).j();
                    return;
                }
                return;
            case 6:
                ci1 ci1Var = (ci1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                kh1 kh1Var = (kh1) this.h;
                TLRPC.Chat chat = ci1Var.f;
                ci1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (dg2.T(chat)) {
                            ep7 messagesController = ci1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            cu6 cu6Var = (cu6) messagesController.v1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = cu6Var == null ? null : (TLRPC.ChannelParticipant) cu6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull N0 = ci1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (true) {
                                    if (b5 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b5);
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
                    if (dg2.x(chat, channelParticipant, 6) || dg2.x(chat, channelParticipant, 7)) {
                        str = null;
                        y40.t(null, 2131745666, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    y40.t(str, 2131753715, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                kh1Var.run();
                return;
            case 7:
                zw1 zw1Var = (zw1) this.b;
                es1 es1Var = (es1) this.c;
                bf2 bf2Var = (bf2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                es1Var.c(false);
                y56 L = y56.L(zw1Var, bf2Var);
                cba cbaVar = new cba(zw1Var.getParentActivity(), zw1Var.Ka);
                L.p = new go1(cbaVar, b5);
                L.b(R.drawable.msg_copy, on6.M0(2131751725, null), new po1(zw1Var, cbaVar, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new bl1(zw1Var, tL_bankCardOpenUrl2, b), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, cm.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                cbaVar.e(L);
                cbaVar.f(bf2Var, characterStyle, null, false);
                zw1Var.showDialog(cbaVar);
                return;
            case 8:
                c cVar = (c) this.b;
                j8d j8dVar = (j8d) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                j02 j02Var = (j02) this.e;
                RectF rectF = (RectF) this.f;
                nx9 nx9Var = (nx9) this.h;
                cVar.getClass();
                j8dVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j02Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r3[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r3[1]);
                j02Var.setLayoutParams(layoutParams);
                j02Var.post(new nm7((Object) cVar, (Object) frameLayout2, (Object) j02Var, (Object) nx9Var, (Object) j8dVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                re3 re3Var = (re3) this.d;
                llc llcVar = (llc) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                yr3[] yr3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.E((yr3) re3Var.b)) {
                        DictationAsr.X(jArr);
                        llcVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.D((yr3) re3Var.b)) {
                            DictationAsr.i0(runnableArr[0]);
                            runnableArr[0] = null;
                            llcVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final u75 u75Var = (u75) this.b;
                ee eeVar2 = (ee) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                tj7 tj7Var = (tj7) this.e;
                final yvc yvcVar = (yvc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                eeVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    tj7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new d51(u75Var.c, u75Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u75Var.K0, u75Var.getContext());
                alertDialog$Builder.a.V = on6.M0(2131749661, null);
                alertDialog$Builder.a.X = ug7.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                final ee o = alertDialog$Builder.o();
                final r04 r04Var = o.n;
                if (r04Var != null) {
                    r04Var.setOnLinkPressListener(new li6() { // from class: d75
                        @Override // li6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            yvc yvcVar2 = yvcVar;
                            if (yvcVar2 != null) {
                                yvcVar2.a(Boolean.FALSE);
                            }
                            u75.this.dismiss();
                            clickableSpan.onClick(r04Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((ce5) this.b).j((TLMethod) this.c, false, (ae5) this.d, (yd5) this.e, (zd5) this.f, (tfd) this.h);
                return;
            case 12:
                wf5 wf5Var = (wf5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                cd5 cd5Var = (cd5) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                tf5 tf5Var = (tf5) this.f;
                org.telegram.ui.Wallet.c cVar2 = wf5Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    cd5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = tf5Var.c;
                wf5Var.f.sendRequestTyped(tonconnectclosesession, new tc(b5), new k25(cd5Var, b2));
                return;
            case 13:
                wf5 wf5Var2 = (wf5) this.b;
                String str13 = (String) this.h;
                yvc yvcVar2 = (yvc) this.c;
                sf5 sf5Var = (sf5) this.d;
                pd5 pd5Var = (pd5) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    yvcVar2.a(str13);
                    return;
                } else if (!wf5Var2.A(sf5Var) || wf5Var2.i(sf5Var)) {
                    yvcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    wf5Var2.f.sendRequestTyped(sendtransfer, new tc(b5), new so1(wf5Var2, yvcVar2, sf5Var, pd5Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                wf5 wf5Var3 = (wf5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                tf5 tf5Var2 = (tf5) this.d;
                byte[] bArr3 = tf5Var2.b;
                ai2 ai2Var = (ai2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = wf5Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    ai2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = tf5Var2.c;
                inputtonconnectoauthsession.proof = tf5Var2.d;
                ai2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                wf5 wf5Var4 = (wf5) this.b;
                sf5 sf5Var2 = (sf5) this.c;
                pd5 pd5Var2 = (pd5) this.d;
                cd5 cd5Var2 = (cd5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!wf5Var4.A(sf5Var2) || wf5Var4.i(sf5Var2)) {
                    wf5Var4.y(sf5Var2, pd5Var2, null, 0, "Request expired or wallet changed", cd5Var2);
                    return;
                } else {
                    wf5Var4.y(sf5Var2, pd5Var2, jSONObject, jSONObject != null ? -1 : 0, str15, cd5Var2);
                    return;
                }
            case 16:
                lg5 lg5Var = (lg5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                yf5 yf5Var = (yf5) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                vf5 vf5Var = (vf5) this.h;
                if (lg5Var.e || lg5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new xm6(cm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(on6.V(null, null, 2131742635, spannableStringBuilder));
                yf5Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(vf5Var, new ve5((Object) lg5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) vf5Var, (Object) yf5Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(on6.M0(2131742419, null));
                yf5Var.run();
                return;
            case 17:
                wo6 wo6Var = (wo6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                jp6.U.remove(wo6Var);
                wo6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                yvc yvcVar3 = (yvc) this.d;
                ee eeVar3 = (ee) this.e;
                boolean[] zArr3 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    try {
                    } catch (Exception e) {
                        e = e;
                        z2 = false;
                        pj4.g(e, z);
                        z3 = z2;
                        if (z3) {
                        }
                        if (eeVar3 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = cm.q0(0, "jpg");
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
                                pj4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (eeVar3 != null) {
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
                        if (z3 && yvcVar3 != null) {
                            cm.f3(new vz6(yvcVar3, uri, b5));
                        }
                        if (eeVar3 != null) {
                            cm.f3(new uz6(eeVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, cm.q0(0, "jpg"));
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
                            cm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                cm.f3(new vz6(yvcVar3, uri, b5));
                            }
                            if (eeVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (eeVar3 != null) {
                }
            case 19:
                ug7 ug7Var3 = (ug7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                ee eeVar4 = (ee) this.d;
                boolean[] zArr4 = (boolean[]) this.e;
                kn1 kn1Var = (kn1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = z3a.a(ug7Var3, file7, atomicBoolean2, new hd(eeVar4, b4));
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
                            File file9 = new File(file8, cm.q0(1, "mp4"));
                            if (cm.E(file7, file9)) {
                                cm.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                cm.f3(new yf5(zArr4, eeVar4, uri3, kn1Var, (byte) 26));
                return;
            case 20:
                id7 id7Var = (id7) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                ep7 ep7Var2 = (ep7) this.b;
                sr7 sr7Var = (sr7) this.f;
                pd7 pd7Var = id7Var.e;
                String str19 = pd7Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        ep7Var2.j4(user2, false, false);
                        sr7Var.q1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                pd7Var.R(user);
                pd7Var.x0 = 0;
                return;
            case 21:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                f6c f6cVar3 = (f6c) this.d;
                f71 f71Var = (f71) this.e;
                t81 t81Var = (t81) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new d51(p31.a(context), f6cVar3).g0(tL_error4, false);
                    return;
                }
                f71Var.setLoading(false);
                t81Var.dismiss();
                xv2.v(null, 2131746561, new d51(p31.a(context), f6cVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 22:
                ep7 ep7Var3 = (ep7) this.b;
                ee eeVar5 = (ee) this.c;
                fs1 fs1Var = (fs1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (eeVar5 != null) {
                    try {
                        eeVar5.dismiss();
                    } catch (Exception e5) {
                        pj4.g(e5, true);
                    }
                }
                if (fs1Var != null) {
                    fs1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                ep7Var3.k4(messages_messages.users, false);
                ep7Var3.d4(messages_messages.chats, false);
                ep7Var3.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new zw1(bundle), true);
                return;
            case 23:
                e08 e08Var = (e08) this.b;
                y56 y56Var = (y56) this.c;
                ug7 ug7Var4 = (ug7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                cba cbaVar2 = (cba) this.f;
                y56Var.G0 = true;
                if (!TextUtils.isEmpty(ug7Var4.z)) {
                    str20 = ug7Var4.z.toString();
                } else if (!TextUtils.isEmpty(ug7Var4.v)) {
                    str20 = ug7Var4.v.toString();
                }
                String str21 = str20;
                cm.G(e08Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                cbaVar2.dismiss();
                return;
            case 24:
                e08 e08Var2 = (e08) this.b;
                zu1 zu1Var = (zu1) this.c;
                mi6 mi6Var2 = (mi6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                zu1Var.c(false);
                pz7 pz7Var = e08Var2.a;
                if (pz7Var.getParentActivity() != null) {
                    y56 L2 = y56.L(pz7Var, mi6Var2);
                    cba e6 = e08Var2.e(L2);
                    L2.b(R.drawable.msg_copy, on6.M0(2131751725, null), new b08(e08Var2, e6, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new dq7(e08Var2, tL_bankCardOpenUrl4, (byte) 25), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, cm.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    e08Var2.h(e6, L2, mi6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 25:
                a();
                return;
            case 26:
                ((lg8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (qf8) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                caa caaVar = (caa) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                z9a z9aVar = (z9a) this.h;
                caaVar.k = false;
                caaVar.l = true;
                int i5 = caaVar.a;
                ep7.s1(i5).k4(arrayList13, true);
                ep7.s1(i5).d4(arrayList14, true);
                rm.g(i5).d(arrayList15);
                ArrayList arrayList17 = caaVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                caaVar.l();
                if (caaVar.m) {
                    return;
                }
                z9aVar.run();
                return;
        }
    }

    public /* synthetic */ rl7(nx0 nx0Var, File file, ee eeVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = nx0Var;
        this.f = file;
        this.c = eeVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ rl7(ug7 ug7Var, File file, AtomicBoolean atomicBoolean, ee eeVar, boolean[] zArr, kn1 kn1Var) {
        this.a = (byte) 19;
        this.b = ug7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = eeVar;
        this.e = zArr;
        this.h = kn1Var;
    }

    public /* synthetic */ rl7(lg8 lg8Var, TLRPC.TL_error tL_error, String str, qf8 qf8Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 26;
        this.b = lg8Var;
        this.c = tL_error;
        this.h = str;
        this.d = qf8Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ rl7(File file, File file2, boolean[] zArr, yvc yvcVar, ee eeVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = yvcVar;
        this.e = eeVar;
        this.h = zArr2;
    }

    public /* synthetic */ rl7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ rl7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ rl7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ rl7(Runnable[] runnableArr, boolean[] zArr, re3 re3Var, llc llcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = re3Var;
        this.e = llcVar;
        this.h = str;
        this.f = jArr;
    }
}
