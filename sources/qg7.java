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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qg7(w87 w87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, mk7 mk7Var, cn7 cn7Var) {
        this.a = (byte) 21;
        this.c = w87Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = mk7Var;
        this.f = cn7Var;
    }

    private final void a() {
        fw7 fw7Var = (fw7) this.b;
        bw7 bw7Var = (bw7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        fw7Var.g.remove(bw7Var);
        if (bw7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof chd ? ((chd) tLObject).result : null;
        if (tL_error != null) {
            y69.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                fw7Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = bw7Var.b[i];
            if (bw7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                fw7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    fw7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    dw7 b2 = dw7.b(fw7Var.a);
                    String str4 = (String) fw7Var.c.get(fw7.g(message));
                    b2.getClass();
                    ew7 ew7Var = new ew7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    ew7Var.a = str4;
                    ew7Var.b = tL_textWithEntities;
                    b2.b.put(str3, ew7Var);
                    cw7 cw7Var = b2.f;
                    if (cw7Var != null) {
                        nm.r(cw7Var);
                    }
                    cw7 cw7Var2 = new cw7(b2, b);
                    b2.f = cw7Var2;
                    nm.i3(cw7Var2, 2000L);
                }
                fw7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        ((mb8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (l01) this.d, (TLObject) this.e, (epd) this.f);
    }

    private final void c() {
        jl9 jl9Var;
        jl9 jl9Var2;
        w61 w61Var;
        ml9 ml9Var = (ml9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        os1 os1Var = ml9Var.k1;
        if ((os1Var.getCurrentView() instanceof ll9) && (w61Var = ((ll9) os1Var.getCurrentView()).s) != null) {
            w61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!ml9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = ml9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = yv1.Yd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (gj3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new yv1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    jl9 jl9Var3 = ml9Var.t1;
                    if (jl9Var3 != null) {
                        jl9Var3.k();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (jl9Var = ml9Var.t1) != null) {
                    jl9Var.c();
                }
                ml9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof l9d;
        if (!z && !(tLObject instanceof ioc) && !(tLObject instanceof hoc)) {
            if (tLObject instanceof k9d) {
                mk7.w1(ml9Var.a).o0(false);
                jl9 jl9Var4 = ml9Var.t1;
                if (jl9Var4 != null) {
                    jl9Var4.j();
                    ml9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof m9d) || (tLObject instanceof joc)) && (jl9Var2 = ml9Var.t1) != null) {
                jl9Var2.c();
                ml9Var.dismiss();
                return;
            }
            return;
        }
        os1Var.E(os1Var.b + 1);
        ll9 ll9Var = (ll9) os1Var.getViewPages()[1];
        if (ll9Var != null) {
            l8f l8fVar = ll9Var.f;
            if (tLObject instanceof ioc) {
                ll9Var.b = null;
                ll9Var.c = (ioc) tLObject;
                ll9Var.d = null;
                l8fVar.j3.O(false);
            } else if (tLObject instanceof hoc) {
                ll9Var.b((hoc) tLObject);
            } else if (z) {
                ll9Var.b = (l9d) tLObject;
                ll9Var.c = null;
                ll9Var.d = null;
                l8fVar.j3.O(false);
            }
            if (charSequence != null) {
                fq0 fq0Var = ll9Var.h;
                ((TextView) fq0Var.b).setText(charSequence);
                ((TextView) fq0Var.b).getText();
                fq0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_31));
                if (l8fVar != null) {
                    l8fVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x07cc, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0805, code lost:
    
        if (r9.creator != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0801, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0395 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0282 -> B:79:0x0285). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wle wleVar;
        HashMap<String, String> hashMap;
        String str;
        tyb tybVar;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        byte b2 = 28;
        Uri uri = null;
        r15 = null;
        k2d k2dVar = null;
        r15 = null;
        r15 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        byte b3 = 1;
        long j = 0;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.b;
                m4d m4dVar = (m4d) this.c;
                o4d o4dVar = (o4d) this.d;
                tle tleVar = (tle) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (mk7Var.O2 == null || mk7Var.P2.s == null || m4dVar == null) {
                    return;
                }
                m4dVar.settings = o4dVar;
                m4dVar.flags |= 4;
                tleVar.c = m4dVar.slug;
                xle xleVar = tleVar.p;
                if (xleVar != null && ((wleVar = tleVar.q) != null ? wleVar.y == tleVar : xleVar.m0 == tleVar)) {
                    tleVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(m4dVar);
                mk7Var.getMessagesStorage().v1(2, arrayList);
                TLRPC.PhotoSize y = pg4.y(m4dVar.document.thumbs, ex7.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    zt5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", mob.k(sb, y.location.local_id, "@100_100"), au5.c(y, m4dVar.document));
                }
                ex7.e().k(ex7.o4, m4dVar.slug);
                ArrayList arrayList2 = mk7Var.P2.s;
                if (arrayList2 == null || tleVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(tg2.e(mk7Var.currentAccount).s(tleVar.n, str2, tleVar, null, null)));
                return;
            case 1:
                oha ohaVar = (oha) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                ohaVar.getMessagesController().o4(arrayList3, true);
                ohaVar.getMessagesController().h4(arrayList4, true);
                ohaVar.getMessagesController().l4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    dc7 dc7Var = new dc7(ohaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long h1 = dc7Var.h1();
                    if (h1 != j && (hashMap = dc7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != h1)) {
                        dc7Var.k.params.put("final", "1");
                    }
                    ohaVar.j0(j, dc7Var, true);
                    i++;
                    z4 = true;
                    j = 0;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        dc7 dc7Var2 = new dc7(ohaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        dc7Var2.r1 = true;
                        ohaVar.j0(0L, dc7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((ck0) this.b).l((Activity) this.c, (j5) this.d, (dbc) this.e, (List) this.f, (nlg) this.h, true);
                return;
            case 3:
                hx0 hx0Var = (hx0) this.b;
                TLObject tLObject = (TLObject) this.c;
                e5e e5eVar = (e5e) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                ule uleVar = hx0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new v41(hx0Var, uleVar).I(R.raw.error, fj6.M0(2131753083, null), nm.Q2(yle.u0(yle.pj, uleVar), fj6.a0(null, null, 2131753085, str4))).j();
                            return;
                        } else {
                            new v41(hx0Var, uleVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof j2d) {
                    n08.b(false, hx0Var.Q, e5eVar, (j2d) tLObject, null, null, null, false, hx0Var);
                    return;
                } else if (tLObject instanceof h2d) {
                    n08.b(false, hx0Var.Q, e5eVar, (h2d) tLObject, null, null, null, false, hx0Var);
                    return;
                } else {
                    if (tLObject instanceof i2d) {
                        qk.m0(hx0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                hx0 hx0Var2 = (hx0) this.b;
                File file2 = (File) this.f;
                ze zeVar = (ze) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    zeVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new qz6(file2, iArr, new di7((Object) hx0Var2, (Object) iArr, (Object) file2, (Object) zeVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), b2));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                od6 od6Var = (od6) this.e;
                dz0 dz0Var = (dz0) this.f;
                ule uleVar2 = (ule) this.h;
                if (tLObject2 instanceof hjd) {
                    String str8 = ((hjd) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ja1(frameLayout, atomicBoolean, od6Var, str9, (byte) 0));
                    duration.addListener(new i8(atomicBoolean, od6Var, str9));
                    duration.start();
                    new v41(dz0Var.H, uleVar2).I(R.raw.linkbroken, fj6.M0(2131749117, null), fj6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                kh1 kh1Var = (kh1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                wg1 wg1Var = (wg1) this.h;
                bxb bxbVar = kh1Var.f;
                kh1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof llc) {
                        if (qe2.T(bxbVar)) {
                            mk7 messagesController = kh1Var.getMessagesController();
                            long j2 = channelParticipant.peer.user_id;
                            sp6 sp6Var = (sp6) messagesController.v1.f(bxbVar.id);
                            TLRPC.ChannelParticipant channelParticipant2 = sp6Var == null ? null : (TLRPC.ChannelParticipant) sp6Var.f(j2);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            dxb P0 = kh1Var.getMessagesController().P0(bxbVar.id);
                            if (P0 != null && (tybVar = P0.participants) != null) {
                                int size2 = tybVar.participants.size();
                                while (true) {
                                    if (b4 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(b4);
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
                    if (qe2.x(bxbVar, channelParticipant, 6) || qe2.x(bxbVar, channelParticipant, 7)) {
                        str = null;
                        h50.t(null, 2131745591, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    h50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                wg1Var.run();
                return;
            case 7:
                yv1 yv1Var = (yv1) this.b;
                mr1 mr1Var = (mr1) this.c;
                pd2 pd2Var = (pd2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                mr1Var.c(false);
                h16 L = h16.L(yv1Var, pd2Var);
                l4a l4aVar = new l4a(yv1Var.getParentActivity(), yv1Var.Na);
                L.p = new pn1(l4aVar, b4);
                L.b(R.drawable.msg_copy, fj6.M0(2131751689, null), new xn1(yv1Var, l4aVar, str10, (byte) 2), false);
                if (tLObject3 instanceof jhd) {
                    jhd jhdVar = (jhd) tLObject3;
                    ArrayList<msb> arrayList11 = jhdVar.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        msb msbVar = arrayList11.get(i3);
                        i3++;
                        msb msbVar2 = msbVar;
                        L.b(R.drawable.msg_payment_card, msbVar2.name, new oj1(yv1Var, msbVar2, (byte) 10), false);
                    }
                    if (!TextUtils.isEmpty(jhdVar.title)) {
                        L.k();
                        L.p(13, nm.M(200.0f), jhdVar.title);
                    }
                }
                l4aVar.e(L);
                l4aVar.f(pd2Var, characterStyle, null, false);
                yv1Var.showDialog(l4aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                iof iofVar = (iof) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                gz1 gz1Var = (gz1) this.e;
                RectF rectF = (RectF) this.f;
                nof nofVar = (nof) this.h;
                cVar.getClass();
                iofVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r3[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r3[1]);
                gz1Var.setLayoutParams(layoutParams);
                gz1Var.post(new yh7((Object) cVar, (Object) frameLayout2, (Object) gz1Var, (Object) nofVar, (Object) iofVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cl2 cl2Var = (cl2) this.d;
                y0f y0fVar = (y0f) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                yp3[] yp3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((yp3) cl2Var.b)) {
                        DictationAsr.h0(jArr);
                        y0fVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((yp3) cl2Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            y0fVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                lhb lhbVar = (lhb) this.c;
                cl2 cl2Var2 = (cl2) this.d;
                wp3 wp3Var = (wp3) this.e;
                bhb bhbVar = (bhb) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, lhbVar, cl2Var2, wp3Var, bhbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    ug4.e("Dictation: tinyasr: transcription failed", th);
                    if (lhbVar != null) {
                        lhbVar.close();
                    }
                    nm.h3(new ah3(zArr2, bhbVar, (byte) 15));
                    return;
                }
            case 11:
                final x45 x45Var = (x45) this.b;
                ze zeVar2 = (ze) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                xe7 xe7Var = (xe7) this.e;
                final ubf ubfVar = (ubf) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                zeVar2.dismiss();
                if (tLObject4 instanceof mhd) {
                    xe7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof lhd)) {
                    if (tL_error2 != null) {
                        new v41(x45Var.c, x45Var.K0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x45Var.K0, x45Var.getContext());
                alertDialog$Builder.a.V = fj6.M0(2131749614, null);
                alertDialog$Builder.a.X = dc7.i0(((lhd) tLObject4).reason, false);
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                final ze o = alertDialog$Builder.o();
                final sy3 sy3Var = o.n;
                if (sy3Var != null) {
                    sy3Var.setOnLinkPressListener(new nd6() { // from class: f45
                        @Override // nd6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            ubf ubfVar2 = ubfVar;
                            if (ubfVar2 != null) {
                                ubfVar2.a(Boolean.FALSE);
                            }
                            x45.this.dismiss();
                            clickableSpan.onClick(sy3Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                bb5 bb5Var = (bb5) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                za5 za5Var = (za5) this.d;
                wa5 wa5Var = (wa5) this.e;
                ya5 ya5Var = (ya5) this.f;
                uvf uvfVar = (uvf) this.h;
                bb5Var.u = null;
                bb5Var.n(tLMethod, false, za5Var, wa5Var, ya5Var, uvfVar);
                return;
            case 13:
                uc5 uc5Var = (uc5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                ca5 ca5Var = (ca5) this.d;
                lvc lvcVar = (lvc) this.e;
                zzf zzfVar = (zzf) this.f;
                org.telegram.ui.Wallet.c cVar2 = uc5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    ca5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                ffe ffeVar = new ffe();
                ffeVar.session_id = lvcVar.id;
                ffeVar.body = (byte[]) zzfVar.d;
                uc5Var.f.sendRequestTyped(ffeVar, new lc(b4), new jz4(ca5Var, b));
                return;
            case 14:
                uc5 uc5Var2 = (uc5) this.b;
                String str13 = (String) this.h;
                ubf ubfVar2 = (ubf) this.c;
                rc5 rc5Var = (rc5) this.d;
                pa5 pa5Var = (pa5) this.e;
                bfe bfeVar = (bfe) this.f;
                if (str13 != null) {
                    ubfVar2.a(str13);
                    return;
                } else if (!uc5Var2.A(rc5Var) || uc5Var2.i(rc5Var)) {
                    ubfVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    uc5Var2.f.sendRequestTyped(bfeVar, new lc(b4), new ao1(uc5Var2, ubfVar2, rc5Var, pa5Var, bfeVar, (byte) 5));
                    return;
                }
            case 15:
                uc5 uc5Var3 = (uc5) this.b;
                rc5 rc5Var2 = (rc5) this.c;
                pa5 pa5Var2 = (pa5) this.d;
                ca5 ca5Var2 = (ca5) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!uc5Var3.A(rc5Var2) || uc5Var3.i(rc5Var2)) {
                    uc5Var3.y(rc5Var2, pa5Var2, null, 0, "Request expired or wallet changed", ca5Var2);
                    return;
                } else {
                    uc5Var3.y(rc5Var2, pa5Var2, jSONObject, jSONObject != null ? -1 : 0, str14, ca5Var2);
                    return;
                }
            case 16:
                uc5 uc5Var4 = (uc5) this.b;
                String str15 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                zzf zzfVar2 = (zzf) this.d;
                byte[] bArr3 = (byte[]) zzfVar2.c;
                kg2 kg2Var = (kg2) this.e;
                lvc lvcVar2 = (lvc) this.f;
                org.telegram.ui.Wallet.c cVar3 = uc5Var4.b;
                if (!TextUtils.equals(str15, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    kg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                rbc rbcVar = new rbc();
                rbcVar.session_id = lvcVar2.id;
                rbcVar.challenge_answer = bArr3;
                rbcVar.body = (byte[]) zzfVar2.d;
                rbcVar.proof = (s4d) zzfVar2.e;
                kg2Var.a(rbcVar, null);
                return;
            case 17:
                hd5 hd5Var = (hd5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                qp1 qp1Var = (qp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                tc5 tc5Var = (tc5) this.h;
                if (hd5Var.e || hd5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new xh6(nm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(fj6.V(null, null, 2131742527, spannableStringBuilder));
                qp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(tc5Var, new rb5(hd5Var, iArr2, cVar4, textView, tc5Var, qp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(fj6.M0(2131742311, null));
                qp1Var.run();
                return;
            case 18:
                mk6 mk6Var = (mk6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                zk6.U.remove(mk6Var);
                mk6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                ubf ubfVar3 = (ubf) this.d;
                ze zeVar3 = (ze) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    ug4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (zeVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = nm.q0(0, "jpg");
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
                                ug4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (zeVar3 != null) {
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
                        if (z3 && ubfVar3 != null) {
                            nm.h3(new hv6(ubfVar3, uri, b4));
                        }
                        if (zeVar3 != null) {
                            nm.h3(new gv6(zeVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, nm.q0(0, "jpg"));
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
                            nm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                nm.h3(new hv6(ubfVar3, uri, b4));
                            }
                            if (zeVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (zeVar3 != null) {
                }
            case 20:
                dc7 dc7Var3 = (dc7) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                ze zeVar4 = (ze) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                sm1 sm1Var = (sm1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = sx9.a(dc7Var3, file7, atomicBoolean2, new ee(zeVar4, b3));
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
                            File file9 = new File(file8, nm.q0(1, "mp4"));
                            if (nm.E(file7, file9)) {
                                nm.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        ug4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                nm.h3(new me5((Object) zArr5, (Object) zeVar4, (Object) uri3, (Object) sm1Var, (byte) 25));
                return;
            case 21:
                w87 w87Var = (w87) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                mk7 mk7Var2 = (mk7) this.b;
                cn7 cn7Var = (cn7) this.f;
                d97 d97Var = w87Var.e;
                String str19 = d97Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    fad fadVar = (fad) tLObject5;
                    if (!fadVar.users.isEmpty()) {
                        k2d k2dVar2 = fadVar.users.get(0);
                        mk7Var2.n4(k2dVar2, false, false);
                        cn7Var.s1(fadVar.users, null, true, true);
                        k2dVar = k2dVar2;
                    }
                }
                d97Var.R(k2dVar);
                d97Var.x0 = 0;
                return;
            case 22:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                ule uleVar3 = (ule) this.d;
                w61 w61Var = (w61) this.e;
                j81 j81Var = (j81) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new v41(i31.a(context), uleVar3).g0(tL_error4, false);
                    return;
                }
                w61Var.setLoading(false);
                j81Var.dismiss();
                eu2.v(null, 2131746486, new v41(i31.a(context), uleVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                mk7 mk7Var3 = (mk7) this.b;
                ze zeVar5 = (ze) this.c;
                nr1 nr1Var = (nr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (zeVar5 != null) {
                    try {
                        zeVar5.dismiss();
                    } catch (Exception e5) {
                        ug4.g(e5, true);
                    }
                }
                if (nr1Var != null) {
                    nr1Var.c(false);
                }
                ifd ifdVar = (ifd) tLObject6;
                mk7Var3.o4(ifdVar.users, false);
                mk7Var3.h4(ifdVar.chats, false);
                mk7Var3.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                eVar.presentFragment(new yv1(bundle), true);
                return;
            case 24:
                ov7 ov7Var = (ov7) this.b;
                h16 h16Var = (h16) this.c;
                dc7 dc7Var4 = (dc7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                l4a l4aVar2 = (l4a) this.f;
                h16Var.J0 = true;
                if (dc7Var4 != null) {
                    if (!TextUtils.isEmpty(dc7Var4.z)) {
                        str20 = dc7Var4.z.toString();
                    } else if (!TextUtils.isEmpty(dc7Var4.v)) {
                        str20 = dc7Var4.v.toString();
                    }
                }
                String str21 = str20;
                nm.G(ov7Var.a.getParentActivity(), 1000 * tL_messageEntityFormattedDate.date, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                l4aVar2.dismiss();
                return;
            case 25:
                ov7 ov7Var2 = (ov7) this.b;
                ev evVar = (ev) this.c;
                od6 od6Var2 = (od6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                evVar.c(false);
                e eVar2 = ov7Var2.a;
                if (eVar2.getParentActivity() != null) {
                    h16 L2 = h16.L(eVar2, od6Var2);
                    l4a h = ov7Var2.h(L2);
                    L2.b(R.drawable.msg_copy, fj6.M0(2131751689, null), new gv7(ov7Var2, h, str22, b4), false);
                    if (tLObject7 instanceof jhd) {
                        jhd jhdVar2 = (jhd) tLObject7;
                        ArrayList<msb> arrayList13 = jhdVar2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            msb msbVar3 = arrayList13.get(i4);
                            i4++;
                            msb msbVar4 = msbVar3;
                            L2.b(R.drawable.msg_payment_card, msbVar4.name, new fk7(ov7Var2, msbVar4, b2), false);
                        }
                        if (!TextUtils.isEmpty(jhdVar2.title)) {
                            L2.k();
                            L2.p(13, nm.M(200.0f), jhdVar2.title);
                        }
                    }
                    ov7Var2.n(h, L2, od6Var2, characterStyle2, null);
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
                l9d l9dVar = (l9d) this.b;
                Context context2 = (Context) this.c;
                ule uleVar4 = (ule) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar3 = (e) this.f;
                po9 po9Var = (po9) this.h;
                ml9 ml9Var = new ml9(context2, uleVar4, 0L, bArr4);
                ml9Var.F0(l9dVar);
                ml9Var.t1 = new zia(eVar3, context2, uleVar4, po9Var, (byte) 16);
                ml9Var.show();
                return;
        }
    }

    public /* synthetic */ qg7(hx0 hx0Var, File file, ze zeVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hx0Var;
        this.f = file;
        this.c = zeVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ qg7(dc7 dc7Var, File file, AtomicBoolean atomicBoolean, ze zeVar, boolean[] zArr, sm1 sm1Var) {
        this.a = (byte) 20;
        this.b = dc7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = zeVar;
        this.e = zArr;
        this.h = sm1Var;
    }

    public /* synthetic */ qg7(mb8 mb8Var, TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, epd epdVar) {
        this.a = (byte) 27;
        this.b = mb8Var;
        this.c = tL_error;
        this.h = str;
        this.d = l01Var;
        this.e = tLObject;
        this.f = epdVar;
    }

    public /* synthetic */ qg7(File file, File file2, boolean[] zArr, ubf ubfVar, ze zeVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = ubfVar;
        this.e = zeVar;
        this.h = zArr2;
    }

    public /* synthetic */ qg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ qg7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ qg7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ qg7(Runnable[] runnableArr, boolean[] zArr, cl2 cl2Var, y0f y0fVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = cl2Var;
        this.e = y0fVar;
        this.h = str;
        this.f = jArr;
    }
}
