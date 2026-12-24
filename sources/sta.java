// default package

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.util.Base64;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGiftValueInfo;
import org.telegram.tlgen.TLMethod_stickers_checkShortName;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sta(meb mebVar, Runnable runnable, l31 l31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 16;
        this.c = runnable;
        this.b = l31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        oob oobVar = (oob) this.c;
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = (TLMethod_messages_searchStickerSets) this.b;
        TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
        String str = tLMethod_messages_searchStickerSets.q;
        pob pobVar = oobVar.a;
        String str2 = pobVar.V;
        xqc xqcVar = pobVar.e;
        if (str.equals(str2)) {
            oobVar.a();
            xqcVar.b.h.getProgressDrawable().e = false;
            pobVar.R = 0;
            xqcVar.b(true);
            pobVar.I.addAll(tL_messages_foundStickerSets.sets);
            pobVar.f();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:71|(3:72|73|74)|75|(6:215|216|217|218|219|(9:221|79|80|81|(6:140|141|(3:143|144|(3:168|169|(4:181|182|183|(4:88|(1:90)(2:132|(1:134))|91|(5:93|(1:95)(1:129)|96|97|(1:128)(4:(2:100|(1:105))(1:127)|(1:119)(1:111)|112|(3:114|115|116)(1:117)))(2:130|131))(1:135))))(1:196)|146|(2:158|(2:162|163))(3:152|153|154)|(0)(0))(1:83)|84|85|86|(0)(0)))(1:77)|78|79|80|81|(0)(0)|84|85|86|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02a9, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02aa, code lost:
    
        tk4.g(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02b8, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02ae, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x02af, code lost:
    
        r25 = r6;
        r24 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x079e, code lost:
    
        r11 = r21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0226 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02c1  */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kza kzaVar;
        long F1;
        ArrayList arrayList;
        e eVar;
        byte b;
        boolean z;
        String str;
        TLRPC.Message message;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        int i;
        Throwable th;
        InputStream inputStream;
        boolean z5;
        InputStream inputStream2;
        File file;
        boolean z6;
        int i2;
        ?? r24;
        byte[] bArr;
        byte b2;
        boolean z7;
        Exception e;
        boolean z8;
        InputStream inputStream3 = null;
        boolean z9 = true;
        int i3 = 6;
        int i4 = 0;
        switch (this.a) {
            case 0:
                tta ttaVar = (tta) this.c;
                String str2 = (String) this.b;
                hd1 hd1Var = (hd1) this.d;
                try {
                    byte[] decode = Base64.decode(str2.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
                    tLMethod_auth_acceptLoginToken.token = decode;
                    ttaVar.c.getConnectionsManager().sendRequest(tLMethod_auth_acceptLoginToken, new al7(ttaVar, hd1Var, (byte) 26));
                    return;
                } catch (Exception e2) {
                    tk4.e("Failed to pass qr code auth", e2);
                    cn.g3(new rta(ttaVar, (byte) 1));
                    hd1Var.run();
                    return;
                }
            case 1:
                a2b a2bVar = (a2b) this.c;
                String str3 = (String) this.b;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new g0b(a2bVar.getContext(), str3, str3, a2bVar.u1, eVar2));
                return;
            case 2:
                a2b a2bVar2 = (a2b) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.b;
                g76 g76Var = (g76) this.d;
                el.P(a2bVar2.getContext(), null, a2bVar2.u1, new yya(a2bVar2, storyItem));
                g76Var.v();
                return;
            case 3:
                p0b p0bVar = (p0b) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                a2b a2bVar3 = p0bVar.r;
                p0bVar.n = 0;
                int b3 = p0bVar.b();
                if (tL_error == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    a2bVar3.k1.getMessagesController().h4(messages_chats.chats, false);
                    p0bVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    p0bVar.d.addAll(messages_chats.chats);
                } else {
                    p0bVar.h = true;
                }
                int i5 = 0;
                while (true) {
                    w0b[] w0bVarArr = a2bVar3.b0;
                    if (i5 >= w0bVarArr.length) {
                        p0bVar.e = false;
                        p0bVar.f = true;
                        p0bVar.f();
                        return;
                    }
                    w0b w0bVar = w0bVarArr[i5];
                    int i6 = i3;
                    if (w0bVar.y == i6 && (kzaVar = w0bVar.h) != null && (p0bVar.f || b3 == 0)) {
                        a2bVar3.j(kzaVar, 0, null);
                    }
                    i5++;
                    i3 = i6;
                }
                break;
            case 4:
                byte b4 = 5;
                u0b u0bVar = (u0b) this.c;
                String str4 = (String) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = u0bVar.s.k1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new sta(u0bVar, new ArrayList(), new ArrayList(), b4));
                    return;
                }
                String S0 = xo6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i7 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i7];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i8 = 0;
                while (i8 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i8);
                    if (tLObject2 instanceof TLRPC.ChatParticipant) {
                        F1 = ((TLRPC.ChatParticipant) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            F1 = fi7.F1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i8++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    TLRPC.User a2 = eVar3.getMessagesController().a2(Long.valueOf(F1));
                    if (a2.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = uwc.r(a2).toLowerCase();
                        String S02 = xo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z10 = false;
                        int i9 = 0;
                        while (i9 < i7) {
                            String str5 = strArr[i9];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str5) || dg9.t(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || dg9.t(" ", str5, S02)))) {
                                z10 = true;
                            } else {
                                String p = uwc.p(a2);
                                if (p != null && p.startsWith(str5)) {
                                    z10 = 2;
                                }
                            }
                            if (z10) {
                                eVar = eVar3;
                                if (z10) {
                                    arrayList3.add(cn.s0(a2.first_name, a2.last_name, str5));
                                } else {
                                    arrayList3.add(cn.s0("@" + uwc.p(a2), null, "@" + str5));
                                }
                                arrayList4.add(tLObject2);
                                i8++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i9++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i8++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                cn.g3(new sta((Object) u0bVar, (Object) arrayList3, (Object) arrayList4, (byte) 5));
                return;
            case 5:
                int i10 = 7;
                u0b u0bVar2 = (u0b) this.c;
                ArrayList arrayList5 = (ArrayList) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                a2b a2bVar4 = u0bVar2.s;
                if (a2bVar4.M0) {
                    u0bVar2.d = arrayList5;
                    u0bVar2.r--;
                    if (!hh2.T(u0bVar2.n)) {
                        ArrayList arrayList7 = u0bVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (u0bVar2.r == 0) {
                        int i11 = 0;
                        while (true) {
                            w0b[] w0bVarArr2 = a2bVar4.b0;
                            if (i11 < w0bVarArr2.length) {
                                w0b w0bVar2 = w0bVarArr2[i11];
                                int i12 = i10;
                                if (w0bVar2.y == i12) {
                                    if (u0bVar2.h == 0) {
                                        w0bVar2.r.e(false, true);
                                    } else {
                                        a2bVar4.j(w0bVar2.h, 0, null);
                                    }
                                }
                                i11++;
                                i10 = i12;
                            }
                        }
                    }
                    u0bVar2.f();
                    return;
                }
                return;
            case 6:
                byte b5 = 4;
                x0b x0bVar = (x0b) this.c;
                String str6 = (String) this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                x0bVar.getClass();
                String lowerCase3 = str6.trim().toLowerCase();
                byte b6 = 20;
                if (lowerCase3.length() == 0) {
                    cn.g3(new aha(x0bVar, new ArrayList(), b6));
                    return;
                }
                String S03 = xo6.D0().S0(lowerCase3, true, false);
                String str7 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i13 = (str7 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i13];
                strArr2[0] = lowerCase3;
                if (str7 != null) {
                    strArr2[1] = str7;
                }
                ArrayList arrayList9 = new ArrayList();
                int i14 = 0;
                while (i14 < arrayList8.size()) {
                    fi7 fi7Var = (fi7) arrayList8.get(i14);
                    int i15 = 0;
                    while (true) {
                        if (i15 >= i13) {
                            break;
                        } else {
                            String str8 = strArr2[i15];
                            String M0 = fi7Var.M0();
                            if (M0 == null || M0.length() == 0) {
                                b = b5;
                            } else if (M0.toLowerCase().contains(str8)) {
                                arrayList9.add(fi7Var);
                                break;
                            } else {
                                b = b5;
                                if (x0bVar.r == b) {
                                    int i16 = fi7Var.D;
                                    TLRPC.Message message2 = fi7Var.k;
                                    TLRPC.Document document = i16 == 0 ? fi7.r1(message2).webpage.document : fi7.r1(message2).document;
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str9 = documentAttribute.performer;
                                                boolean contains = str9 != null ? str9.toLowerCase().contains(str8) : false;
                                                z = (contains || (str = documentAttribute.title) == null) ? contains : str.toLowerCase().contains(str8);
                                            } else {
                                                i17++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(fi7Var);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i15++;
                            b5 = b;
                        }
                    }
                    i14++;
                    b5 = b;
                }
                cn.g3(new aha(x0bVar, arrayList9, b6));
                return;
            case 7:
                ((o) this.c).a((TL_account.inputSimInfo) this.b, (TL_account.inputSimStatus) this.d);
                return;
            case 8:
                k4b k4bVar = (k4b) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                String str10 = (String) this.b;
                String h = m4b.h(tL_error2);
                if (h != null) {
                    k4bVar.S = h;
                    k4bVar.D();
                }
                if (tL_error2 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                    k4bVar.X = null;
                }
                k4bVar.i(str10, k4bVar.U);
                return;
            case 9:
                m4b m4bVar = (m4b) this.c;
                boolean[] zArr = (boolean[]) this.b;
                fe7 fe7Var = (fe7) this.d;
                m4bVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                m4bVar.g = false;
                m4bVar.b();
                fe7Var.run();
                return;
            case 10:
                e9b e9bVar = (e9b) this.c;
                wj6 wj6Var = (wj6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                uj6 uj6Var = e9bVar.K;
                if (uj6Var == null || e9bVar.L != wj6Var) {
                    return;
                }
                uj6Var.a(clickableSpan);
                e9bVar.L = null;
                e9bVar.y.e(true);
                return;
            case 11:
                meb mebVar = (meb) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str11 = (String) this.b;
                long j2 = tL_starGiftUnique.gift_id;
                String str12 = tL_starGiftUnique.title;
                String r1 = mebVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str13 = tL_starGiftUnique.slug;
                ef efVar = new ef(3, null, a.b);
                efVar.r(500L);
                TLMethod_payments_getUniqueStarGiftValueInfo tLMethod_payments_getUniqueStarGiftValueInfo = new TLMethod_payments_getUniqueStarGiftValueInfo();
                tLMethod_payments_getUniqueStarGiftValueInfo.slug = str13;
                ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_payments_getUniqueStarGiftValueInfo, new on7(mebVar, efVar, document2, str11, str12, r1, j2));
                return;
            case 12:
                meb mebVar2 = (meb) this.c;
                Long l = (Long) this.b;
                mebVar2.c2(l.longValue(), new n18((Object) mebVar2, (Object) l, this.d, (byte) 11));
                return;
            case 13:
                meb mebVar3 = (meb) this.c;
                l31 l31Var = (l31) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                l31Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                mebVar3.Z1.setResellPrice(jl.j(0L, kl.a));
                eb9 eb9Var = mebVar3.o3;
                if (eb9Var != null) {
                    eb9Var.run();
                }
                mebVar3.j().Q(R.raw.contact_check, 36, xo6.a0(null, null, 2131749901, mebVar3.r1())).j();
                return;
            case 14:
                meb mebVar4 = (meb) this.c;
                l31 l31Var2 = (l31) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                l31Var2.c(false);
                mebVar4.j().g0(tL_error3, false);
                return;
            case 15:
                meb mebVar5 = (meb) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                fi7 fi7Var2 = (fi7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                pq7.v1(mebVar5.a).o4(messages_messages.users, false);
                pq7.v1(mebVar5.a).h4(messages_messages.chats, false);
                mebVar5.J2 = true;
                mebVar5.I2 = false;
                if (mebVar5.q3 != null && (message = fi7Var2.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                mebVar5.l2(fi7Var2, null);
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                l31 l31Var3 = (l31) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                l31Var3.c(false);
                meb.h2(twoStepVerificationActivity);
                return;
            case 17:
                Runnable runnable2 = (Runnable) this.c;
                TLRPC.Document document3 = (TLRPC.Document) this.b;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                d61 b0 = T != null ? d61.b0(T) : d61.Y();
                w51 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, xo6.M0(2131749755, null), runnable2) : b0.K(R.raw.contact_check, charSequence, xo6.M0(2131749755, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 18:
                ((meb) this.c).K1((ef) this.b, (fi7) this.d);
                return;
            case 19:
                TLObject tLObject4 = (TLObject) this.c;
                e eVar4 = (e) this.d;
                String str14 = (String) this.b;
                if (tLObject4 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject4).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str15 = tL_starGiftUnique3.title;
                        if (str15 != null) {
                            str14 = str15;
                        }
                        eVar4.a(valueOf, str14);
                        return;
                    }
                }
                eVar4.a(0L, str14);
                return;
            case 20:
                ygb ygbVar = (ygb) this.c;
                TLObject tLObject5 = (TLObject) this.b;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = ygbVar.v;
                boolean[] zArr2 = ygbVar.r;
                boolean[] zArr3 = ygbVar.t;
                ArrayList[] arrayListArr = ygbVar.q;
                int i18 = ygbVar.a;
                boolean z11 = !ygbVar.e;
                ygbVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                    boolean z12 = false;
                    pq7.v1(i18).o4(starsStatus.users, false);
                    pq7.v1(i18).h4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList11 = starsStatus.history;
                        int size2 = arrayList11.size();
                        int i19 = 0;
                        while (i19 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList11.get(i19);
                            i19++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z12 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z12 = false;
                        }
                        j = 0;
                        int i20 = 0;
                        for (int i21 = 3; i20 < i21; i21 = 3) {
                            zArr2[i20] = !arrayListArr[i20].isEmpty() || zArr2[i20];
                            boolean[] zArr4 = ygbVar.u;
                            boolean z13 = (starsStatus.flags & 1) == 0;
                            zArr4[i20] = z13;
                            if (z13) {
                                zArr3[i20] = false;
                            }
                            ygbVar.s[i20] = zArr4[i20] ? null : starsStatus.next_offset;
                            i20++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(starsStatus.subscriptions);
                        ygbVar.x = false;
                        ygbVar.w = starsStatus.subscriptions_next_offset;
                        ygbVar.y = (starsStatus.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = ygbVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j3 != starsAmount.amount) {
                        z11 = true;
                    }
                    ygbVar.f = starsAmount;
                    ygbVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                ygbVar.d = false;
                ygbVar.e = true;
                if (z11) {
                    j38.f(i18).k(j38.E3, new Object[0]);
                }
                if (z3) {
                    j38.f(i18).k(j38.F3, new Object[0]);
                }
                if (z2) {
                    j38.f(i18).k(j38.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 21:
                ygb ygbVar2 = (ygb) this.c;
                HashSet hashSet = (HashSet) this.b;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    ygbVar2.Q.remove(num);
                    ygbVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 22:
                boolean[] zArr5 = (boolean[]) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                i01[] i01VarArr = (i01[]) this.d;
                zArr5[0] = false;
                cn.x1(editTextBoldCursor);
                i01VarArr[0].dismiss();
                return;
            case 23:
                iob iobVar = (iob) this.c;
                ArrayList arrayList12 = (ArrayList) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                int i22 = 0;
                Boolean bool = null;
                while (i22 < size3) {
                    Object obj = arrayList12.get(i22);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str16 = "webp";
                        try {
                            inputStream = a.b.getContentResolver().openInputStream(uri);
                        } catch (Exception unused) {
                            inputStream = inputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStream3 == null) {
                            }
                        }
                        try {
                            if (inputStream == null) {
                                try {
                                    try {
                                        z5 = z9;
                                    } catch (Exception e3) {
                                        e = e3;
                                        z5 = z9;
                                    }
                                    try {
                                        file = new File(uri.getPath());
                                        z8 = z5;
                                    } catch (Exception e4) {
                                        e = e4;
                                        i = i4;
                                        inputStream2 = inputStream;
                                        boolean z14 = z5;
                                        z6 = z14;
                                        tk4.g(e, z6);
                                        if (inputStream2 != null) {
                                        }
                                        str16 = null;
                                        if (str16 != null) {
                                        }
                                        i22++;
                                        i4 = i;
                                        inputStream3 = null;
                                        z9 = true;
                                    }
                                    if (file.exists()) {
                                        inputStream2 = new FileInputStream(file);
                                        r24 = z5;
                                        bArr = new byte[12];
                                        if (inputStream2.read(bArr, i4, 12) != 12) {
                                            try {
                                                b2 = bArr[i4];
                                            } catch (Exception e5) {
                                                e = e5;
                                                i = i4;
                                            }
                                            if (b2 == -119) {
                                                i = i4;
                                                if (bArr[r24] == 80) {
                                                    try {
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        z6 = true;
                                                        tk4.g(e, z6);
                                                        if (inputStream2 != null) {
                                                        }
                                                        str16 = null;
                                                        if (str16 != null) {
                                                        }
                                                        i22++;
                                                        i4 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                    if (bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                        str16 = "png";
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            z7 = r24;
                                                            tk4.g(e, z7);
                                                            if (str16 != null) {
                                                            }
                                                            i22++;
                                                            i4 = i;
                                                            inputStream3 = null;
                                                            z9 = true;
                                                        }
                                                        if (str16 != null) {
                                                            boolean equals = "tgs".equals(str16);
                                                            if (bool == null) {
                                                                bool = Boolean.valueOf(equals);
                                                            } else if (bool.booleanValue() != equals) {
                                                                continue;
                                                            }
                                                            if (iobVar.L) {
                                                                return;
                                                            }
                                                            xpa xpaVar = new xpa();
                                                            xpaVar.e = equals;
                                                            String o = MediaController.o((equals ? 64 : 512) << 10, uri, str16);
                                                            xpaVar.a = o;
                                                            if (o == null) {
                                                                continue;
                                                            } else {
                                                                if (equals) {
                                                                    xpaVar.d = "application/x-tgsticker";
                                                                } else {
                                                                    BitmapFactory.decodeFile(o, options);
                                                                    int i23 = options.outWidth;
                                                                    if ((i23 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i23 > 0 && i23 <= 512)) {
                                                                        xpaVar.d = "image/".concat(str16);
                                                                        xpaVar.c = true;
                                                                    }
                                                                }
                                                                if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i22) instanceof String)) {
                                                                    xpaVar.b = (String) arrayList13.get(i22);
                                                                } else {
                                                                    xpaVar.b = "#️⃣";
                                                                }
                                                                arrayList14.add(xpaVar);
                                                                if (arrayList14.size() >= 200) {
                                                                    cn.g3(new sta((Object) iobVar, (Object) arrayList14, (Object) bool, (byte) 24));
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i = i4;
                                            }
                                            if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e8) {
                                                    tk4.g(e8, true);
                                                }
                                                str16 = "tgs";
                                            } else {
                                                String lowerCase4 = new String(bArr).toLowerCase();
                                                if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e9) {
                                                        e = e9;
                                                        z7 = true;
                                                        tk4.g(e, z7);
                                                        if (str16 != null) {
                                                        }
                                                        i22++;
                                                        i4 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                }
                                            }
                                            if (str16 != null) {
                                            }
                                        } else {
                                            i = i4;
                                        }
                                        inputStream2.close();
                                        str16 = null;
                                        if (str16 != null) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream3 = inputStream;
                                    if (inputStream3 == null) {
                                    }
                                }
                            } else {
                                z8 = z9;
                            }
                            bArr = new byte[12];
                            if (inputStream2.read(bArr, i4, 12) != 12) {
                            }
                            inputStream2.close();
                            str16 = null;
                            if (str16 != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream3 = inputStream2;
                            if (inputStream3 == null) {
                                throw th;
                            }
                            try {
                                inputStream3.close();
                                throw th;
                            } catch (Exception e10) {
                                tk4.g(e10, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                        r24 = z8;
                    } else {
                        i = i4;
                    }
                    i22++;
                    i4 = i;
                    inputStream3 = null;
                    z9 = true;
                }
                cn.g3(new sta((Object) iobVar, (Object) arrayList14, (Object) bool, (byte) 24));
                return;
            case 24:
                iob iobVar2 = (iob) this.c;
                ArrayList arrayList15 = (ArrayList) this.b;
                Boolean bool2 = (Boolean) this.d;
                iobVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    iobVar2.dismiss();
                    return;
                }
                iobVar2.m1.f();
                if (bool2.booleanValue()) {
                    iobVar2.S1 = new HashMap();
                    int size4 = iobVar2.R1.size();
                    for (int i24 = 0; i24 < size4; i24++) {
                        xpa xpaVar2 = (xpa) iobVar2.R1.get(i24);
                        iobVar2.S1.put(xpaVar2.a, xpaVar2);
                        ok4.I(iobVar2.a).k0(false, 67108864, xpaVar2.a, true);
                    }
                }
                iobVar2.P0();
                return;
            case 25:
                iob iobVar3 = (iob) this.c;
                String str17 = (String) this.b;
                xpa xpaVar3 = (xpa) this.d;
                if (iobVar3.L) {
                    return;
                }
                iobVar3.S1.remove(str17);
                if ("application/x-tgsticker".equals(xpaVar3.d)) {
                    xpaVar3.c = true;
                    int indexOf = iobVar3.R1.indexOf(xpaVar3);
                    if (indexOf >= 0) {
                        vp9 N = iobVar3.l1.N(indexOf);
                        if (N != null) {
                            ((mmb) N.a).setSticker(xpaVar3);
                        }
                    } else {
                        iobVar3.m1.f();
                    }
                } else {
                    iobVar3.I0(xpaVar3);
                }
                if (iobVar3.S1.isEmpty()) {
                    iobVar3.P0();
                    return;
                }
                return;
            case 26:
                iob iobVar4 = (iob) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = iobVar4.E1;
                TLRPC.StickerSet stickerSet = iobVar4.L1.set;
                int i25 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error4 == null) {
                        if (iobVar4.c2) {
                            w51.g(eVar5, new cnb(iobVar4.u1.getContext(), iobVar4.L1, 1, 2, null, iobVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            x57.e0(iobVar4.a).E1(eVar5, true, i25, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject6);
                        }
                    } else {
                        Toast.makeText(iobVar4.getContext(), xo6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e11) {
                    tk4.g(e11, true);
                }
                x57.e0(iobVar4.a).d1(i25, false, true);
                return;
            case 27:
                iob iobVar5 = (iob) this.c;
                String str18 = (String) this.b;
                TextView textView = (TextView) this.d;
                TLMethod_stickers_checkShortName tLMethod_stickers_checkShortName = new TLMethod_stickers_checkShortName();
                tLMethod_stickers_checkShortName.short_name = str18;
                iobVar5.i2 = ConnectionsManager.getInstance(iobVar5.a).sendRequest(tLMethod_stickers_checkShortName, new zi8((Object) iobVar5, (Object) str18, (Object) textView, (byte) 27), 2);
                return;
            case 28:
                a();
                return;
            default:
                upb upbVar = (upb) this.c;
                TLObject tLObject7 = (TLObject) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i26 = upbVar.a;
                upbVar.R = true;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    upbVar.S = null;
                    j38.f(i26).k(j38.e3, new Object[0]);
                    return;
                } else if (!(tLObject7 instanceof TL_stories.canSendStoryCount)) {
                    upbVar.m(tL_error5);
                    return;
                } else {
                    upbVar.S = new zz(1, ((TL_stories.canSendStoryCount) tLObject7).count_remains, -1L);
                    j38.f(i26).k(j38.e3, new Object[0]);
                    return;
                }
        }
    }

    public /* synthetic */ sta(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
    }

    public /* synthetic */ sta(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
