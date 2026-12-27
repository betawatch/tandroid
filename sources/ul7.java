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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ul7(ne7 ne7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, kq7 kq7Var, at7 at7Var) {
        this.a = (byte) 21;
        this.c = ne7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = kq7Var;
        this.f = at7Var;
    }

    private final void a() {
        e28 e28Var = (e28) this.b;
        a28 a28Var = (a28) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        e28Var.g.remove(a28Var);
        if (a28Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            de9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                e28Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = a28Var.b[i];
            if (a28Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                e28Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    e28Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    c28 b2 = c28.b(e28Var.a);
                    String str4 = (String) e28Var.c.get(e28.g(message));
                    b2.getClass();
                    d28 d28Var = new d28();
                    if (str4 == null) {
                        str4 = "";
                    }
                    d28Var.a = str4;
                    d28Var.b = tL_textWithEntities;
                    b2.b.put(str3, d28Var);
                    b28 b28Var = b2.f;
                    if (b28Var != null) {
                        an.r(b28Var);
                    }
                    b28 b28Var2 = new b28(b2, b);
                    b2.f = b28Var2;
                    an.i3(b28Var2, 2000L);
                }
                e28Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ((rh8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (yg8) this.d, (TLObject) this.e, (euc) this.f);
    }

    private final void c() {
        ws9 ws9Var;
        ws9 ws9Var2;
        z71 z71Var;
        zs9 zs9Var = (zs9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        zt1 zt1Var = zs9Var.k1;
        if ((zt1Var.getCurrentView() instanceof ys9) && (z71Var = ((ys9) zt1Var.getCurrentView()).s) != null) {
            z71Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!zs9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = zs9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = rx1.Yd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (dm3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new rx1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    ws9 ws9Var3 = zs9Var.t1;
                    if (ws9Var3 != null) {
                        ws9Var3.m();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (ws9Var = zs9Var.t1) != null) {
                    ws9Var.f();
                }
                zs9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof tic;
        if (!z && !(tLObject instanceof p7c) && !(tLObject instanceof o7c)) {
            if (tLObject instanceof sic) {
                kq7.w1(zs9Var.a).o0(false);
                ws9 ws9Var4 = zs9Var.t1;
                if (ws9Var4 != null) {
                    ws9Var4.j();
                    zs9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof uic) || (tLObject instanceof q7c)) && (ws9Var2 = zs9Var.t1) != null) {
                ws9Var2.f();
                zs9Var.dismiss();
                return;
            }
            return;
        }
        zt1Var.E(zt1Var.b + 1);
        ys9 ys9Var = (ys9) zt1Var.getViewPages()[1];
        if (ys9Var != null) {
            cee ceeVar = ys9Var.f;
            if (tLObject instanceof p7c) {
                ys9Var.b = null;
                ys9Var.c = (p7c) tLObject;
                ys9Var.d = null;
                ceeVar.j3.O(false);
            } else if (tLObject instanceof o7c) {
                ys9Var.b((o7c) tLObject);
            } else if (z) {
                ys9Var.b = (tic) tLObject;
                ys9Var.c = null;
                ys9Var.d = null;
                ceeVar.j3.O(false);
            }
            if (charSequence != null) {
                dr0 dr0Var = ys9Var.h;
                ((TextView) dr0Var.b).setText(charSequence);
                ((TextView) dr0Var.b).getText();
                dr0Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_31));
                if (ceeVar != null) {
                    ceeVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x07d0, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0809, code lost:
    
        if (r9.creator != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0805, code lost:
    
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
        mrd mrdVar;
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
                kq7 kq7Var = (kq7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                jrd jrdVar = (jrd) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (kq7Var.O2 == null || kq7Var.P2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                jrdVar.c = wallPaper.slug;
                nrd nrdVar = jrdVar.p;
                if (nrdVar != null && ((mrdVar = jrdVar.q) != null ? mrdVar.y == jrdVar : nrdVar.m0 == jrdVar)) {
                    jrdVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                kq7Var.getMessagesStorage().u1(2, arrayList);
                TLRPC.PhotoSize y = hk4.y(wallPaper.document.thumbs, e38.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    nz5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", ayb.j(sb, y.location.local_id, "@100_100"), oz5.c(y, wallPaper.document));
                }
                e38.e().k(e38.o4, wallPaper.slug);
                ArrayList arrayList2 = kq7Var.P2.s;
                if (arrayList2 == null || jrdVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(fj2.e(kq7Var.currentAccount).s(jrdVar.n, str2, jrdVar, null, null)));
                return;
            case 1:
                wpa wpaVar = (wpa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                wpaVar.getMessagesController().q4(arrayList3, true);
                wpaVar.getMessagesController().j4(arrayList4, true);
                wpaVar.getMessagesController().n4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    vh7 vh7Var = new vh7(wpaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long g1 = vh7Var.g1();
                    if (g1 != j && (hashMap = vh7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != g1)) {
                        vh7Var.k.params.put("final", "1");
                    }
                    wpaVar.j0(j, vh7Var, true);
                    i++;
                    z4 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        vh7 vh7Var2 = new vh7(wpaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        vh7Var2.r1 = true;
                        wpaVar.j0(0L, vh7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((vk0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (lrf) this.h, true);
                return;
            case 3:
                hy0 hy0Var = (hy0) this.b;
                TLObject tLObject = (TLObject) this.c;
                jad jadVar = (jad) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                krd krdVar = hy0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new x51(hy0Var, krdVar).I(R.raw.error, qo6.M0(2131753083, null), an.Q2(ord.u0(ord.pj, krdVar), qo6.a0(null, null, 2131753085, str4))).j();
                            return;
                        } else {
                            new x51(hy0Var, krdVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    o68.b(false, hy0Var.Q, jadVar, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, hy0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    o68.b(false, hy0Var.Q, jadVar, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, hy0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dl.m0(hy0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                hy0 hy0Var2 = (hy0) this.b;
                File file2 = (File) this.f;
                df dfVar = (df) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    dfVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new h57((Object) file2, (Object) iArr, (Object) new bo7((Object) hy0Var2, (Object) iArr, (Object) file2, (Object) dfVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                pj6 pj6Var = (pj6) this.e;
                d01 d01Var = (d01) this.f;
                krd krdVar2 = (krd) this.h;
                if (tLObject2 instanceof fpc) {
                    String str8 = ((fpc) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ob1(frameLayout, atomicBoolean, pj6Var, str9, (byte) 0));
                    duration.addListener(new yb1(atomicBoolean, pj6Var, str9));
                    duration.start();
                    new x51(d01Var.H, krdVar2).I(R.raw.linkbroken, qo6.M0(2131749117, null), qo6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                ui1 ui1Var = (ui1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                di1 di1Var = (di1) this.h;
                TLRPC.Chat chat = ui1Var.f;
                ui1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (yg2.T(chat)) {
                            kq7 messagesController = ui1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            fv6 fv6Var = (fv6) messagesController.v1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = fv6Var == null ? null : (TLRPC.ChannelParticipant) fv6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull P0 = ui1Var.getMessagesController().P0(chat.id);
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
                    if (yg2.x(chat, channelParticipant, 6) || yg2.x(chat, channelParticipant, 7)) {
                        str = null;
                        w50.t(null, 2131745624, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    w50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                di1Var.run();
                return;
            case 7:
                rx1 rx1Var = (rx1) this.b;
                ws1 ws1Var = (ws1) this.c;
                wf2 wf2Var = (wf2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                ws1Var.c(false);
                y66 L = y66.L(rx1Var, wf2Var);
                ica icaVar = new ica(rx1Var.getParentActivity(), rx1Var.Na);
                L.p = new zo1(icaVar, b5);
                L.b(R.drawable.msg_copy, qo6.M0(2131751689, null), new hp1(rx1Var, icaVar, str10, (byte) 2), false);
                if (tLObject3 instanceof xnc) {
                    xnc xncVar = (xnc) tLObject3;
                    ArrayList<o1c> arrayList11 = xncVar.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        o1c o1cVar = arrayList11.get(i3);
                        i3++;
                        o1c o1cVar2 = o1cVar;
                        L.b(R.drawable.msg_payment_card, o1cVar2.name, new xk1(rx1Var, o1cVar2, b), false);
                    }
                    if (!TextUtils.isEmpty(xncVar.title)) {
                        L.k();
                        L.p(13, an.M(200.0f), xncVar.title);
                    }
                }
                icaVar.e(L);
                icaVar.f(wf2Var, characterStyle, null, false);
                rx1Var.showDialog(icaVar);
                return;
            case 8:
                c cVar = (c) this.b;
                bue bueVar = (bue) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                a12 a12Var = (a12) this.e;
                RectF rectF = (RectF) this.f;
                gue gueVar = (gue) this.h;
                cVar.getClass();
                bueVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a12Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r3[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r3[1]);
                a12Var.setLayoutParams(layoutParams);
                a12Var.post(new yn7((Object) cVar, (Object) frameLayout2, (Object) a12Var, (Object) gueVar, (Object) bueVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                t63 t63Var = (t63) this.d;
                t6e t6eVar = (t6e) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                ys3[] ys3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((ys3) t63Var.b)) {
                        DictationAsr.h0(jArr);
                        t6eVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((ys3) t63Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            t6eVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                brb brbVar = (brb) this.c;
                t63 t63Var2 = (t63) this.d;
                ws3 ws3Var = (ws3) this.e;
                sqb sqbVar = (sqb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, brbVar, t63Var2, ws3Var, sqbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    mk4.e("Dictation: tinyasr: transcription failed", th);
                    if (brbVar != null) {
                        brbVar.close();
                    }
                    an.h3(new uj3(zArr2, sqbVar, (byte) 15));
                    return;
                }
            case 11:
                final x85 x85Var = (x85) this.b;
                df dfVar2 = (df) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                tk7 tk7Var = (tk7) this.e;
                final qhe qheVar = (qhe) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                dfVar2.dismiss();
                if (tLObject4 instanceof aoc) {
                    tk7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof znc)) {
                    if (tL_error2 != null) {
                        new x51(x85Var.c, x85Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x85Var.K0, x85Var.getContext());
                alertDialog$Builder.a.V = qo6.M0(2131749614, null);
                alertDialog$Builder.a.X = vh7.i0(((znc) tLObject4).reason, false);
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                final df o = alertDialog$Builder.o();
                final t14 t14Var = o.n;
                if (t14Var != null) {
                    t14Var.setOnLinkPressListener(new oj6() { // from class: g85
                        @Override // oj6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            qhe qheVar2 = qheVar;
                            if (qheVar2 != null) {
                                qheVar2.a(Boolean.FALSE);
                            }
                            x85.this.dismiss();
                            clickableSpan.onClick(t14Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                df5 df5Var = (df5) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                bf5 bf5Var = (bf5) this.d;
                ye5 ye5Var = (ye5) this.e;
                af5 af5Var = (af5) this.f;
                p1f p1fVar = (p1f) this.h;
                df5Var.u = null;
                df5Var.n(tLMethod, false, bf5Var, ye5Var, af5Var, p1fVar);
                return;
            case 13:
                wg5 wg5Var = (wg5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                ee5 ee5Var = (ee5) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ira iraVar = (ira) this.f;
                org.telegram.ui.Wallet.c cVar2 = wg5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    ee5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                pkd pkdVar = new pkd();
                pkdVar.session_id = tonconnectsession.id;
                pkdVar.body = (byte[]) iraVar.d;
                wg5Var.f.sendRequestTyped(pkdVar, new oc(b5), new j35(ee5Var, b2));
                return;
            case 14:
                wg5 wg5Var2 = (wg5) this.b;
                String str13 = (String) this.h;
                qhe qheVar2 = (qhe) this.c;
                tg5 tg5Var = (tg5) this.d;
                re5 re5Var = (re5) this.e;
                lkd lkdVar = (lkd) this.f;
                if (str13 != null) {
                    qheVar2.a(str13);
                    return;
                } else if (!wg5Var2.A(tg5Var) || wg5Var2.i(tg5Var)) {
                    qheVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    wg5Var2.f.sendRequestTyped(lkdVar, new oc(b5), new kp1(wg5Var2, qheVar2, tg5Var, re5Var, lkdVar, (byte) 5));
                    return;
                }
            case 15:
                wg5 wg5Var3 = (wg5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                ira iraVar2 = (ira) this.d;
                byte[] bArr3 = (byte[]) iraVar2.c;
                vi2 vi2Var = (vi2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = wg5Var3.b;
                if (!TextUtils.equals(str14, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    vi2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                k5c k5cVar = new k5c();
                k5cVar.session_id = tonconnectsession2.id;
                k5cVar.challenge_answer = bArr3;
                k5cVar.body = (byte[]) iraVar2.d;
                k5cVar.proof = (ogc) iraVar2.e;
                vi2Var.a(k5cVar, null);
                return;
            case 16:
                wg5 wg5Var4 = (wg5) this.b;
                tg5 tg5Var2 = (tg5) this.c;
                re5 re5Var2 = (re5) this.d;
                ee5 ee5Var2 = (ee5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!wg5Var4.A(tg5Var2) || wg5Var4.i(tg5Var2)) {
                    wg5Var4.y(tg5Var2, re5Var2, null, 0, "Request expired or wallet changed", ee5Var2);
                    return;
                } else {
                    wg5Var4.y(tg5Var2, re5Var2, jSONObject, jSONObject != null ? -1 : 0, str15, ee5Var2);
                    return;
                }
            case 17:
                jh5 jh5Var = (jh5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                xq1 xq1Var = (xq1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                vg5 vg5Var = (vg5) this.h;
                if (jh5Var.e || jh5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new zn6(an.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(qo6.V(null, null, 2131742562, spannableStringBuilder));
                xq1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(vg5Var, new uf5(jh5Var, iArr2, cVar4, textView, vg5Var, xq1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(qo6.M0(2131742346, null));
                xq1Var.run();
                return;
            case 18:
                yp6 yp6Var = (yp6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                lq6.U.remove(yp6Var);
                yp6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                qhe qheVar3 = (qhe) this.d;
                df dfVar3 = (df) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    try {
                    } catch (Exception e) {
                        e = e;
                        z2 = false;
                        mk4.g(e, z);
                        z3 = z2;
                        if (z3) {
                        }
                        if (dfVar3 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = an.q0(0, "jpg");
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
                                mk4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (dfVar3 != null) {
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
                        if (z3 && qheVar3 != null) {
                            an.h3(new z07(qheVar3, uri, b5));
                        }
                        if (dfVar3 != null) {
                            an.h3(new y07(dfVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, an.q0(0, "jpg"));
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
                            an.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                an.h3(new z07(qheVar3, uri, b5));
                            }
                            if (dfVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (dfVar3 != null) {
                }
            case 20:
                vh7 vh7Var3 = (vh7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                df dfVar4 = (df) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                co1 co1Var = (co1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = g5a.a(vh7Var3, file7, atomicBoolean2, new ie(dfVar4, b4));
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
                            File file9 = new File(file8, an.q0(1, "mp4"));
                            if (an.E(file7, file9)) {
                                an.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        mk4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                an.h3(new oi5((Object) zArr5, (Object) dfVar4, (Object) uri3, (Object) co1Var, (byte) 24));
                return;
            case 21:
                ne7 ne7Var = (ne7) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                kq7 kq7Var2 = (kq7) this.b;
                at7 at7Var = (at7) this.f;
                ue7 ue7Var = ne7Var.e;
                String str19 = ue7Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    ijc ijcVar = (ijc) tLObject5;
                    if (!ijcVar.users.isEmpty()) {
                        TLRPC.User user2 = ijcVar.users.get(0);
                        kq7Var2.p4(user2, false, false);
                        at7Var.r1(ijcVar.users, null, true, true);
                        user = user2;
                    }
                }
                ue7Var.R(user);
                ue7Var.x0 = 0;
                return;
            case 22:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                krd krdVar3 = (krd) this.d;
                z71 z71Var = (z71) this.e;
                n91 n91Var = (n91) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new x51(j41.a(context), krdVar3).g0(tL_error4, false);
                    return;
                }
                z71Var.setLoading(false);
                n91Var.dismiss();
                sw2.v(null, 2131746519, new x51(j41.a(context), krdVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                kq7 kq7Var3 = (kq7) this.b;
                df dfVar5 = (df) this.c;
                xs1 xs1Var = (xs1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (dfVar5 != null) {
                    try {
                        dfVar5.dismiss();
                    } catch (Exception e5) {
                        mk4.g(e5, true);
                    }
                }
                if (xs1Var != null) {
                    xs1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                kq7Var3.q4(messages_messages.users, false);
                kq7Var3.j4(messages_messages.chats, false);
                kq7Var3.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new rx1(bundle), true);
                return;
            case 24:
                m18 m18Var = (m18) this.b;
                y66 y66Var = (y66) this.c;
                vh7 vh7Var4 = (vh7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ica icaVar2 = (ica) this.f;
                y66Var.J0 = true;
                if (!TextUtils.isEmpty(vh7Var4.z)) {
                    str20 = vh7Var4.z.toString();
                } else if (!TextUtils.isEmpty(vh7Var4.v)) {
                    str20 = vh7Var4.v.toString();
                }
                String str21 = str20;
                an.G(m18Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                icaVar2.dismiss();
                return;
            case 25:
                m18 m18Var2 = (m18) this.b;
                qv1 qv1Var = (qv1) this.c;
                pj6 pj6Var2 = (pj6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                qv1Var.c(false);
                y08 y08Var = m18Var2.a;
                if (y08Var.getParentActivity() != null) {
                    y66 L2 = y66.L(y08Var, pj6Var2);
                    ica e6 = m18Var2.e(L2);
                    L2.b(R.drawable.msg_copy, qo6.M0(2131751689, null), new j18(m18Var2, e6, str22, b3), false);
                    if (tLObject7 instanceof xnc) {
                        xnc xncVar2 = (xnc) tLObject7;
                        ArrayList<o1c> arrayList13 = xncVar2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            o1c o1cVar3 = arrayList13.get(i4);
                            i4++;
                            o1c o1cVar4 = o1cVar3;
                            L2.b(R.drawable.msg_payment_card, o1cVar4.name, new vq7(m18Var2, o1cVar4, (byte) 28), false);
                        }
                        if (!TextUtils.isEmpty(xncVar2.title)) {
                            L2.k();
                            L2.p(13, an.M(200.0f), xncVar2.title);
                        }
                    }
                    m18Var2.h(e6, L2, pj6Var2, characterStyle2, null);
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
                tic ticVar = (tic) this.b;
                Context context2 = (Context) this.c;
                krd krdVar4 = (krd) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                wy9 wy9Var = (wy9) this.h;
                zs9 zs9Var = new zs9(context2, krdVar4, 0L, bArr4);
                zs9Var.F0(ticVar);
                zs9Var.t1 = new t5f(eVar2, context2, krdVar4, wy9Var, (byte) 15);
                zs9Var.show();
                return;
        }
    }

    public /* synthetic */ ul7(hy0 hy0Var, File file, df dfVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hy0Var;
        this.f = file;
        this.c = dfVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ul7(vh7 vh7Var, File file, AtomicBoolean atomicBoolean, df dfVar, boolean[] zArr, co1 co1Var) {
        this.a = (byte) 20;
        this.b = vh7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = dfVar;
        this.e = zArr;
        this.h = co1Var;
    }

    public /* synthetic */ ul7(rh8 rh8Var, TLRPC.TL_error tL_error, String str, yg8 yg8Var, TLObject tLObject, euc eucVar) {
        this.a = (byte) 27;
        this.b = rh8Var;
        this.c = tL_error;
        this.h = str;
        this.d = yg8Var;
        this.e = tLObject;
        this.f = eucVar;
    }

    public /* synthetic */ ul7(File file, File file2, boolean[] zArr, qhe qheVar, df dfVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qheVar;
        this.e = dfVar;
        this.h = zArr2;
    }

    public /* synthetic */ ul7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ul7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ul7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ul7(Runnable[] runnableArr, boolean[] zArr, t63 t63Var, t6e t6eVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = t63Var;
        this.e = t6eVar;
        this.h = str;
        this.f = jArr;
    }
}
