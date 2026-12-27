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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ fl7(zd7 zd7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, wp7 wp7Var, ms7 ms7Var) {
        this.a = (byte) 21;
        this.c = zd7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = wp7Var;
        this.f = ms7Var;
    }

    private final void a() {
        q18 q18Var = (q18) this.b;
        l18 l18Var = (l18) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        q18Var.g.remove(l18Var);
        if (l18Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            dd9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                q18Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = l18Var.b[i];
            if (l18Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                q18Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    q18Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    o18 b2 = o18.b(q18Var.a);
                    String str4 = (String) q18Var.c.get(q18.g(message));
                    b2.getClass();
                    p18 p18Var = new p18();
                    if (str4 == null) {
                        str4 = "";
                    }
                    p18Var.a = str4;
                    p18Var.b = tL_textWithEntities;
                    b2.b.put(str3, p18Var);
                    m18 m18Var = b2.f;
                    if (m18Var != null) {
                        an.r(m18Var);
                    }
                    m18 m18Var2 = new m18(b2, b);
                    b2.f = m18Var2;
                    an.i3(m18Var2, 2000L);
                }
                q18Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ((rg8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (yf8) this.d, (TLObject) this.e, (wsc) this.f);
    }

    private final void c() {
        xr9 xr9Var;
        xr9 xr9Var2;
        y71 y71Var;
        as9 as9Var = (as9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        yt1 yt1Var = as9Var.k1;
        if ((yt1Var.getCurrentView() instanceof zr9) && (y71Var = ((zr9) yt1Var.getCurrentView()).s) != null) {
            y71Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!as9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = as9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = qx1.Yd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (cm3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new qx1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    xr9 xr9Var3 = as9Var.t1;
                    if (xr9Var3 != null) {
                        xr9Var3.m();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (xr9Var = as9Var.t1) != null) {
                    xr9Var.f();
                }
                as9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof lhc;
        if (!z && !(tLObject instanceof h6c) && !(tLObject instanceof g6c)) {
            if (tLObject instanceof khc) {
                wp7.w1(as9Var.a).o0(false);
                xr9 xr9Var4 = as9Var.t1;
                if (xr9Var4 != null) {
                    xr9Var4.j();
                    as9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof mhc) || (tLObject instanceof i6c)) && (xr9Var2 = as9Var.t1) != null) {
                xr9Var2.f();
                as9Var.dismiss();
                return;
            }
            return;
        }
        yt1Var.E(yt1Var.b + 1);
        zr9 zr9Var = (zr9) yt1Var.getViewPages()[1];
        if (zr9Var != null) {
            qce qceVar = zr9Var.f;
            if (tLObject instanceof h6c) {
                zr9Var.b = null;
                zr9Var.c = (h6c) tLObject;
                zr9Var.d = null;
                qceVar.j3.O(false);
            } else if (tLObject instanceof g6c) {
                zr9Var.b((g6c) tLObject);
            } else if (z) {
                zr9Var.b = (lhc) tLObject;
                zr9Var.c = null;
                zr9Var.d = null;
                qceVar.j3.O(false);
            }
            if (charSequence != null) {
                dr0 dr0Var = zr9Var.h;
                ((TextView) dr0Var.b).setText(charSequence);
                ((TextView) dr0Var.b).getText();
                dr0Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_31));
                if (qceVar != null) {
                    qceVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x07d1, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x080a, code lost:
    
        if (r9.creator != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0806, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L270;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0289 -> B:77:0x028c). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        dqd dqdVar;
        HashMap<String, String> hashMap;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 27;
        byte b4 = 2;
        Uri uri = null;
        r9 = null;
        TLRPC.User user = null;
        r9 = null;
        r9 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        long j = 0;
        boolean z4 = true;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                wp7 wp7Var = (wp7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                aqd aqdVar = (aqd) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (wp7Var.O2 == null || wp7Var.P2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                aqdVar.c = wallPaper.slug;
                eqd eqdVar = aqdVar.p;
                if (eqdVar != null && ((dqdVar = aqdVar.q) != null ? dqdVar.y == aqdVar : eqdVar.m0 == aqdVar)) {
                    aqdVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                wp7Var.getMessagesStorage().u1(2, arrayList);
                TLRPC.PhotoSize y = gk4.y(wallPaper.document.thumbs, q28.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    lz5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", uwb.j(sb, y.location.local_id, "@100_100"), mz5.c(y, wallPaper.document));
                }
                q28.e().k(q28.o4, wallPaper.slug);
                ArrayList arrayList2 = wp7Var.P2.s;
                if (arrayList2 == null || aqdVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(ej2.e(wp7Var.currentAccount).s(aqdVar.n, str2, aqdVar, null, null)));
                return;
            case 1:
                xoa xoaVar = (xoa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z5 = true;
                xoaVar.getMessagesController().q4(arrayList3, true);
                xoaVar.getMessagesController().j4(arrayList4, true);
                xoaVar.getMessagesController().n4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    hh7 hh7Var = new hh7(xoaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z5);
                    long g1 = hh7Var.g1();
                    if (g1 != j && (hashMap = hh7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != g1)) {
                        hh7Var.k.params.put("final", "1");
                    }
                    xoaVar.j0(j, hh7Var, true);
                    i++;
                    z5 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        hh7 hh7Var2 = new hh7(xoaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        hh7Var2.r1 = true;
                        xoaVar.j0(0L, hh7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((vk0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (wpf) this.h, true);
                return;
            case 3:
                hy0 hy0Var = (hy0) this.b;
                TLObject tLObject = (TLObject) this.c;
                z8d z8dVar = (z8d) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                bqd bqdVar = hy0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new w51(hy0Var, bqdVar).I(R.raw.error, oo6.M0(2131753083, null), an.Q2(fqd.u0(fqd.pj, bqdVar), oo6.a0(null, null, 2131753085, str4))).j();
                            return;
                        } else {
                            new w51(hy0Var, bqdVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    a68.b(false, hy0Var.Q, z8dVar, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, hy0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    a68.b(false, hy0Var.Q, z8dVar, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, hy0Var);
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
                    Utilities.e.b(new t47(file2, iArr, new mn7((Object) hy0Var2, (Object) iArr, (Object) file2, (Object) dfVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), b3));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                nj6 nj6Var = (nj6) this.e;
                d01 d01Var = (d01) this.f;
                bqd bqdVar2 = (bqd) this.h;
                if (tLObject2 instanceof xnc) {
                    String str8 = ((xnc) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new nb1(frameLayout, atomicBoolean, nj6Var, str9, (byte) 0));
                    duration.addListener(new xb1(atomicBoolean, nj6Var, str9));
                    duration.start();
                    new w51(d01Var.H, bqdVar2).I(R.raw.linkbroken, oo6.M0(2131749117, null), oo6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                ti1 ti1Var = (ti1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ci1 ci1Var = (ci1) this.h;
                TLRPC.Chat chat = ti1Var.f;
                ti1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (xg2.T(chat)) {
                            wp7 messagesController = ti1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            dv6 dv6Var = (dv6) messagesController.v1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = dv6Var == null ? null : (TLRPC.ChannelParticipant) dv6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull P0 = ti1Var.getMessagesController().P0(chat.id);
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
                    if (xg2.x(chat, channelParticipant, 6) || xg2.x(chat, channelParticipant, 7)) {
                        str = null;
                        w50.t(null, 2131745624, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    w50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                ci1Var.run();
                return;
            case 7:
                qx1 qx1Var = (qx1) this.b;
                vs1 vs1Var = (vs1) this.c;
                vf2 vf2Var = (vf2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                vs1Var.c(false);
                w66 L = w66.L(qx1Var, vf2Var);
                jba jbaVar = new jba(qx1Var.getParentActivity(), qx1Var.Na);
                L.p = new yo1(jbaVar, b5);
                L.b(R.drawable.msg_copy, oo6.M0(2131751689, null), new gp1(qx1Var, jbaVar, str10, (byte) 2), false);
                if (tLObject3 instanceof pmc) {
                    pmc pmcVar = (pmc) tLObject3;
                    ArrayList<h0c> arrayList11 = pmcVar.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        h0c h0cVar = arrayList11.get(i3);
                        i3++;
                        h0c h0cVar2 = h0cVar;
                        L.b(R.drawable.msg_payment_card, h0cVar2.name, new wk1(qx1Var, h0cVar2, b), false);
                    }
                    if (!TextUtils.isEmpty(pmcVar.title)) {
                        L.k();
                        L.p(13, an.M(200.0f), pmcVar.title);
                    }
                }
                jbaVar.e(L);
                jbaVar.f(vf2Var, characterStyle, null, false);
                qx1Var.showDialog(jbaVar);
                return;
            case 8:
                c cVar = (c) this.b;
                mse mseVar = (mse) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                z02 z02Var = (z02) this.e;
                RectF rectF = (RectF) this.f;
                sse sseVar = (sse) this.h;
                cVar.getClass();
                mseVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) z02Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                z02Var.setLayoutParams(layoutParams);
                z02Var.post(new jn7((Object) cVar, (Object) frameLayout2, (Object) z02Var, (Object) sseVar, (Object) mseVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                s63 s63Var = (s63) this.d;
                h5e h5eVar = (h5e) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                xs3[] xs3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((xs3) s63Var.b)) {
                        DictationAsr.h0(jArr);
                        h5eVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((xs3) s63Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            h5eVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                cqb cqbVar = (cqb) this.c;
                s63 s63Var2 = (s63) this.d;
                vs3 vs3Var = (vs3) this.e;
                tpb tpbVar = (tpb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, cqbVar, s63Var2, vs3Var, tpbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    lk4.e("Dictation: tinyasr: transcription failed", th);
                    if (cqbVar != null) {
                        cqbVar.close();
                    }
                    an.h3(new tj3(zArr2, tpbVar, (byte) 15));
                    return;
                }
            case 11:
                final w85 w85Var = (w85) this.b;
                df dfVar2 = (df) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ek7 ek7Var = (ek7) this.e;
                final ege egeVar = (ege) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                dfVar2.dismiss();
                if (tLObject4 instanceof smc) {
                    ek7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof rmc)) {
                    if (tL_error2 != null) {
                        new w51(w85Var.c, w85Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w85Var.K0, w85Var.getContext());
                alertDialog$Builder.a.V = oo6.M0(2131749614, null);
                alertDialog$Builder.a.X = hh7.i0(((rmc) tLObject4).reason, false);
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                final df o = alertDialog$Builder.o();
                final s14 s14Var = o.n;
                if (s14Var != null) {
                    s14Var.setOnLinkPressListener(new mj6() { // from class: f85
                        @Override // mj6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            ege egeVar2 = egeVar;
                            if (egeVar2 != null) {
                                egeVar2.a(Boolean.FALSE);
                            }
                            w85.this.dismiss();
                            clickableSpan.onClick(s14Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                bf5 bf5Var = (bf5) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                ze5 ze5Var = (ze5) this.d;
                we5 we5Var = (we5) this.e;
                we5 we5Var2 = (we5) this.f;
                a0f a0fVar = (a0f) this.h;
                bf5Var.u = null;
                bf5Var.n(tLMethod, false, ze5Var, we5Var, we5Var2, a0fVar);
                return;
            case 13:
                ug5 ug5Var = (ug5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                de5 de5Var = (de5) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                jqa jqaVar = (jqa) this.f;
                org.telegram.ui.Wallet.c cVar2 = ug5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    de5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                fjd fjdVar = new fjd();
                fjdVar.session_id = tonconnectsession.id;
                fjdVar.body = (byte[]) jqaVar.d;
                ug5Var.f.sendRequestTyped(fjdVar, new oc(b5), new i35(de5Var, b2));
                return;
            case 14:
                ug5 ug5Var2 = (ug5) this.b;
                String str13 = (String) this.h;
                ege egeVar2 = (ege) this.c;
                rg5 rg5Var = (rg5) this.d;
                qe5 qe5Var = (qe5) this.e;
                bjd bjdVar = (bjd) this.f;
                if (str13 != null) {
                    egeVar2.a(str13);
                    return;
                } else if (!ug5Var2.A(rg5Var) || ug5Var2.i(rg5Var)) {
                    egeVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    ug5Var2.f.sendRequestTyped(bjdVar, new oc(b5), new jp1(ug5Var2, egeVar2, rg5Var, qe5Var, bjdVar, (byte) 5));
                    return;
                }
            case 15:
                ug5 ug5Var3 = (ug5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                jqa jqaVar2 = (jqa) this.d;
                byte[] bArr3 = (byte[]) jqaVar2.c;
                ui2 ui2Var = (ui2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = ug5Var3.b;
                if (!TextUtils.equals(str14, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    ui2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                d4c d4cVar = new d4c();
                d4cVar.session_id = tonconnectsession2.id;
                d4cVar.challenge_answer = bArr3;
                d4cVar.body = (byte[]) jqaVar2.d;
                d4cVar.proof = (gfc) jqaVar2.e;
                ui2Var.a(d4cVar, null);
                return;
            case 16:
                ug5 ug5Var4 = (ug5) this.b;
                rg5 rg5Var2 = (rg5) this.c;
                qe5 qe5Var2 = (qe5) this.d;
                de5 de5Var2 = (de5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!ug5Var4.A(rg5Var2) || ug5Var4.i(rg5Var2)) {
                    ug5Var4.y(rg5Var2, qe5Var2, null, 0, "Request expired or wallet changed", de5Var2);
                    return;
                } else {
                    ug5Var4.y(rg5Var2, qe5Var2, jSONObject, jSONObject != null ? -1 : 0, str15, de5Var2);
                    return;
                }
            case 17:
                hh5 hh5Var = (hh5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                wq1 wq1Var = (wq1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                tg5 tg5Var = (tg5) this.h;
                if (hh5Var.e || hh5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new xn6(an.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(oo6.V(null, null, 2131742562, spannableStringBuilder));
                wq1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(tg5Var, new sf5(hh5Var, iArr2, cVar4, textView, tg5Var, wq1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(oo6.M0(2131742346, null));
                wq1Var.run();
                return;
            case 18:
                wp6 wp6Var = (wp6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                jq6.U.remove(wp6Var);
                wp6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                ege egeVar3 = (ege) this.d;
                df dfVar3 = (df) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    try {
                    } catch (Exception e) {
                        e = e;
                        z = false;
                        z4 = z3;
                        lk4.g(e, z4);
                        z2 = z;
                        if (z2) {
                        }
                        if (dfVar3 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = an.q0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z3 = true;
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
                                z = !zArr3[0];
                            } finally {
                            }
                        } else {
                            z = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                z4 = z3;
                                lk4.g(e, z4);
                                z2 = z;
                                if (z2) {
                                }
                                if (dfVar3 != null) {
                                }
                            }
                        }
                        if (z) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z2 = z;
                        if (z2 && egeVar3 != null) {
                            an.h3(new l07(egeVar3, uri, b5));
                        }
                        if (dfVar3 != null) {
                            an.h3(new k07(dfVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z3 = true;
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
                            z2 = true;
                            if (z2) {
                                an.h3(new l07(egeVar3, uri, b5));
                            }
                            if (dfVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z2 = false;
                if (z2) {
                }
                if (dfVar3 != null) {
                }
            case 20:
                hh7 hh7Var3 = (hh7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                df dfVar4 = (df) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                bo1 bo1Var = (bo1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = h4a.a(hh7Var3, file7, atomicBoolean2, new ie(dfVar4, true ? 1 : 0));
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
                        lk4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                an.h3(new mi5((Object) zArr5, (Object) dfVar4, (Object) uri3, (Object) bo1Var, (byte) 24));
                return;
            case 21:
                zd7 zd7Var = (zd7) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                wp7 wp7Var2 = (wp7) this.b;
                ms7 ms7Var = (ms7) this.f;
                ge7 ge7Var = zd7Var.e;
                String str19 = ge7Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    aic aicVar = (aic) tLObject5;
                    if (!aicVar.users.isEmpty()) {
                        TLRPC.User user2 = aicVar.users.get(0);
                        wp7Var2.p4(user2, false, false);
                        ms7Var.r1(aicVar.users, null, true, true);
                        user = user2;
                    }
                }
                ge7Var.R(user);
                ge7Var.x0 = 0;
                return;
            case 22:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                bqd bqdVar3 = (bqd) this.d;
                y71 y71Var = (y71) this.e;
                m91 m91Var = (m91) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new w51(i41.a(context), bqdVar3).g0(tL_error4, false);
                    return;
                }
                y71Var.setLoading(false);
                m91Var.dismiss();
                rw2.v(null, 2131746519, new w51(i41.a(context), bqdVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                wp7 wp7Var3 = (wp7) this.b;
                df dfVar5 = (df) this.c;
                ws1 ws1Var = (ws1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (dfVar5 != null) {
                    try {
                        dfVar5.dismiss();
                    } catch (Exception e5) {
                        lk4.g(e5, true);
                    }
                }
                if (ws1Var != null) {
                    ws1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                wp7Var3.q4(messages_messages.users, false);
                wp7Var3.j4(messages_messages.chats, false);
                wp7Var3.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new qx1(bundle), true);
                return;
            case 24:
                y08 y08Var = (y08) this.b;
                w66 w66Var = (w66) this.c;
                hh7 hh7Var4 = (hh7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                jba jbaVar2 = (jba) this.f;
                w66Var.J0 = true;
                if (!TextUtils.isEmpty(hh7Var4.z)) {
                    str20 = hh7Var4.z.toString();
                } else if (!TextUtils.isEmpty(hh7Var4.v)) {
                    str20 = hh7Var4.v.toString();
                }
                String str21 = str20;
                an.G(y08Var.a.getParentActivity(), 1000 * tL_messageEntityFormattedDate.date, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                jbaVar2.dismiss();
                return;
            case 25:
                y08 y08Var2 = (y08) this.b;
                pv1 pv1Var = (pv1) this.c;
                nj6 nj6Var2 = (nj6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                pv1Var.c(false);
                k08 k08Var = y08Var2.a;
                if (k08Var.getParentActivity() != null) {
                    w66 L2 = w66.L(k08Var, nj6Var2);
                    jba e6 = y08Var2.e(L2);
                    L2.b(R.drawable.msg_copy, oo6.M0(2131751689, null), new v08(y08Var2, e6, str22, b4), false);
                    if (tLObject7 instanceof pmc) {
                        pmc pmcVar2 = (pmc) tLObject7;
                        ArrayList<h0c> arrayList13 = pmcVar2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            h0c h0cVar3 = arrayList13.get(i4);
                            i4++;
                            h0c h0cVar4 = h0cVar3;
                            L2.b(R.drawable.msg_payment_card, h0cVar4.name, new qq7(y08Var2, h0cVar4, b3), false);
                        }
                        if (!TextUtils.isEmpty(pmcVar2.title)) {
                            L2.k();
                            L2.p(13, an.M(200.0f), pmcVar2.title);
                        }
                    }
                    y08Var2.h(e6, L2, nj6Var2, characterStyle2, null);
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
                lhc lhcVar = (lhc) this.b;
                Context context2 = (Context) this.c;
                bqd bqdVar4 = (bqd) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                wz9 wz9Var = (wz9) this.h;
                as9 as9Var = new as9(context2, bqdVar4, 0L, bArr4);
                as9Var.F0(lhcVar);
                as9Var.t1 = new e4f(eVar2, context2, bqdVar4, wz9Var, (byte) 15);
                as9Var.show();
                return;
        }
    }

    public /* synthetic */ fl7(hy0 hy0Var, File file, df dfVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hy0Var;
        this.f = file;
        this.c = dfVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ fl7(hh7 hh7Var, File file, AtomicBoolean atomicBoolean, df dfVar, boolean[] zArr, bo1 bo1Var) {
        this.a = (byte) 20;
        this.b = hh7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = dfVar;
        this.e = zArr;
        this.h = bo1Var;
    }

    public /* synthetic */ fl7(rg8 rg8Var, TLRPC.TL_error tL_error, String str, yf8 yf8Var, TLObject tLObject, wsc wscVar) {
        this.a = (byte) 27;
        this.b = rg8Var;
        this.c = tL_error;
        this.h = str;
        this.d = yf8Var;
        this.e = tLObject;
        this.f = wscVar;
    }

    public /* synthetic */ fl7(File file, File file2, boolean[] zArr, ege egeVar, df dfVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = egeVar;
        this.e = dfVar;
        this.h = zArr2;
    }

    public /* synthetic */ fl7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ fl7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ fl7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ fl7(Runnable[] runnableArr, boolean[] zArr, s63 s63Var, h5e h5eVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = s63Var;
        this.e = h5eVar;
        this.h = str;
        this.f = jArr;
    }
}
