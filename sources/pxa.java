// default package

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.style.ClickableSpan;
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
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGiftValueInfo;
import org.telegram.tlgen.TLMethod_stickers_checkShortName;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pxa(ndb ndbVar, Runnable runnable, j31 j31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 15;
        this.b = runnable;
        this.c = j31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        pnb pnbVar = (pnb) this.b;
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = (TLMethod_messages_searchStickerSets) this.c;
        TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
        String str = tLMethod_messages_searchStickerSets.q;
        qnb qnbVar = pnbVar.a;
        String str2 = qnbVar.V;
        opc opcVar = qnbVar.e;
        if (str.equals(str2)) {
            pnbVar.a();
            opcVar.b.h.getProgressDrawable().e = false;
            qnbVar.R = 0;
            opcVar.b(true);
            qnbVar.I.addAll(tL_messages_foundStickerSets.sets);
            qnbVar.f();
        }
    }

    private final void b() {
        uob uobVar = (uob) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        int i = uobVar.a;
        uobVar.R = true;
        boolean z = tLObject instanceof TLRPC.TL_boolTrue;
        int i2 = v28.e3;
        if (z) {
            uobVar.S = null;
            v28.f(i).k(i2, new Object[0]);
        } else if (!(tLObject instanceof TL_stories.canSendStoryCount)) {
            uobVar.m(tL_error);
        } else {
            uobVar.S = new zz(1, ((TL_stories.canSendStoryCount) tLObject).count_remains, -1L);
            v28.f(i).k(i2, new Object[0]);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:101|(3:102|103|104)|105|106|(3:245|246|(9:248|110|111|112|(6:171|172|(3:174|175|(3:199|200|(4:212|213|214|(4:119|(1:121)(2:163|(1:165))|122|(5:124|(1:126)(1:160)|127|128|(1:159)(4:(2:131|(1:136))(1:158)|(1:150)(1:142)|143|(3:145|146|147)(1:148)))(2:161|162))(1:166))))(1:227)|177|(2:189|(2:193|194))(3:183|184|185)|(0)(0))(1:114)|115|116|117|(0)(0)))(1:108)|109|110|111|112|(0)(0)|115|116|117|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:245|246|(9:248|110|111|112|(6:171|172|(3:174|175|(3:199|200|(4:212|213|214|(4:119|(1:121)(2:163|(1:165))|122|(5:124|(1:126)(1:160)|127|128|(1:159)(4:(2:131|(1:136))(1:158)|(1:150)(1:142)|143|(3:145|146|147)(1:148)))(2:161|162))(1:166))))(1:227)|177|(2:189|(2:193|194))(3:183|184|185)|(0)(0))(1:114)|115|116|117|(0)(0)))(1:108)|111|112|(0)(0)|115|116|117|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x034c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x034d, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0352, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0353, code lost:
    
        r25 = r15;
        r12 = r21 ? 1 : 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x035c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kya kyaVar;
        long F1;
        ArrayList arrayList;
        e eVar;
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
        InputStream inputStream2;
        boolean z5;
        InputStream inputStream3;
        File file;
        char c;
        int i2;
        byte[] bArr;
        byte b;
        boolean z6;
        Exception e;
        qh7 qh7Var;
        int i1;
        char c2 = 2;
        boolean z7 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                a1b a1bVar = (a1b) this.b;
                String str2 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new gza(a1bVar.getContext(), str2, str2, a1bVar.u1, eVar2));
                return;
            case 1:
                a1b a1bVar2 = (a1b) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                d76 d76Var = (d76) this.d;
                el.P(a1bVar2.getContext(), null, a1bVar2.u1, new yxa(a1bVar2, storyItem));
                d76Var.v();
                return;
            case 2:
                int i4 = 6;
                pza pzaVar = (pza) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                a1b a1bVar3 = pzaVar.r;
                pzaVar.n = 0;
                int b2 = pzaVar.b();
                if (tL_error == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    a1bVar3.k1.getMessagesController().i4(messages_chats.chats, false);
                    pzaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    pzaVar.d.addAll(messages_chats.chats);
                } else {
                    pzaVar.h = true;
                }
                int i5 = 0;
                while (true) {
                    wza[] wzaVarArr = a1bVar3.b0;
                    if (i5 >= wzaVarArr.length) {
                        pzaVar.e = false;
                        pzaVar.f = true;
                        pzaVar.f();
                        return;
                    }
                    wza wzaVar = wzaVarArr[i5];
                    int i6 = i4;
                    if (wzaVar.y == i6 && (kyaVar = wzaVar.h) != null && (pzaVar.f || b2 == 0)) {
                        a1bVar3.j(kyaVar, 0, null);
                    }
                    i5++;
                    i4 = i6;
                }
                break;
            case 3:
                uza uzaVar = (uza) this.b;
                String str3 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = uzaVar.s.k1;
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new pxa((Object) uzaVar, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 4));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase, true, false);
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
                            F1 = qh7.F1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i8++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    TLRPC.User b22 = eVar3.getMessagesController().b2(Long.valueOf(F1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = lvc.r(b22).toLowerCase();
                        String S02 = uo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z8 = false;
                        int i9 = 0;
                        while (i9 < i7) {
                            String str4 = strArr[i9];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str4) || hd9.s(" ", str4, lowerCase2) || (S02 != null && (S02.startsWith(str4) || hd9.s(" ", str4, S02)))) {
                                z8 = true;
                            } else {
                                String p = lvc.p(b22);
                                if (p != null && p.startsWith(str4)) {
                                    z8 = 2;
                                }
                            }
                            if (z8) {
                                eVar = eVar3;
                                if (z8) {
                                    arrayList3.add(cn.s0(b22.first_name, b22.last_name, str4));
                                } else {
                                    arrayList3.add(cn.s0("@" + lvc.p(b22), null, "@" + str4));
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
                cn.g3(new pxa((Object) uzaVar, (Object) arrayList3, (Object) arrayList4, (byte) 4));
                return;
            case 4:
                int i10 = 7;
                uza uzaVar2 = (uza) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                a1b a1bVar4 = uzaVar2.s;
                if (a1bVar4.M0) {
                    uzaVar2.d = arrayList5;
                    uzaVar2.r--;
                    if (!fh2.T(uzaVar2.n)) {
                        ArrayList arrayList7 = uzaVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (uzaVar2.r == 0) {
                        int i11 = 0;
                        while (true) {
                            wza[] wzaVarArr2 = a1bVar4.b0;
                            if (i11 < wzaVarArr2.length) {
                                wza wzaVar2 = wzaVarArr2[i11];
                                int i12 = i10;
                                if (wzaVar2.y == i12) {
                                    if (uzaVar2.h == 0) {
                                        wzaVar2.r.e(false, true);
                                    } else {
                                        a1bVar4.j(wzaVar2.h, 0, null);
                                    }
                                }
                                i11++;
                                i10 = i12;
                            }
                        }
                    }
                    uzaVar2.f();
                    return;
                }
                return;
            case 5:
                byte b3 = 4;
                xza xzaVar = (xza) this.b;
                String str5 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                xzaVar.getClass();
                String lowerCase3 = str5.trim().toLowerCase();
                byte b4 = 16;
                if (lowerCase3.length() == 0) {
                    cn.g3(new yka(xzaVar, new ArrayList(), b4));
                    return;
                }
                String S03 = uo6.D0().S0(lowerCase3, true, false);
                String str6 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i13 = (str6 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i13];
                strArr2[0] = lowerCase3;
                if (str6 != null) {
                    strArr2[1] = str6;
                }
                ArrayList arrayList9 = new ArrayList();
                int i14 = 0;
                while (i14 < arrayList8.size()) {
                    qh7 qh7Var2 = (qh7) arrayList8.get(i14);
                    int i15 = 0;
                    while (true) {
                        if (i15 < i13) {
                            String str7 = strArr2[i15];
                            String M0 = qh7Var2.M0();
                            if (M0 != null && M0.length() != 0) {
                                if (M0.toLowerCase().contains(str7)) {
                                    arrayList9.add(qh7Var2);
                                } else if (xzaVar.r == b3) {
                                    int i16 = qh7Var2.D;
                                    TLRPC.Message message2 = qh7Var2.k;
                                    TLRPC.Document document = i16 == 0 ? qh7.r1(message2).webpage.document : qh7.r1(message2).document;
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str8 = documentAttribute.performer;
                                                boolean contains = str8 != null ? str8.toLowerCase().contains(str7) : false;
                                                z = (contains || (str = documentAttribute.title) == null) ? contains : str.toLowerCase().contains(str7);
                                            } else {
                                                i17++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(qh7Var2);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i15++;
                            b3 = 4;
                        }
                    }
                    i14++;
                    b3 = 4;
                }
                cn.g3(new yka(xzaVar, arrayList9, b4));
                return;
            case 6:
                ((o) this.b).a((TL_account.inputSimInfo) this.c, (TL_account.inputSimStatus) this.d);
                return;
            case 7:
                k3b k3bVar = (k3b) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                String str9 = (String) this.c;
                String h = m3b.h(tL_error2);
                if (h != null) {
                    k3bVar.S = h;
                    k3bVar.D();
                }
                if (tL_error2 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                    k3bVar.X = null;
                }
                k3bVar.i(str9, k3bVar.U);
                return;
            case 8:
                m3b m3bVar = (m3b) this.b;
                boolean[] zArr = (boolean[]) this.c;
                td7 td7Var = (td7) this.d;
                m3bVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                m3bVar.g = false;
                m3bVar.b();
                td7Var.run();
                return;
            case 9:
                f8b f8bVar = (f8b) this.b;
                uj6 uj6Var = (uj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                sj6 sj6Var = f8bVar.K;
                if (sj6Var == null || f8bVar.L != uj6Var) {
                    return;
                }
                sj6Var.a(clickableSpan);
                f8bVar.L = null;
                f8bVar.y.e(true);
                return;
            case 10:
                ndb ndbVar = (ndb) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str10 = (String) this.c;
                long j2 = tL_starGiftUnique.gift_id;
                String str11 = tL_starGiftUnique.title;
                String r1 = ndbVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str12 = tL_starGiftUnique.slug;
                ef efVar = new ef(3, null, a.b);
                efVar.r(500L);
                TLMethod_payments_getUniqueStarGiftValueInfo tLMethod_payments_getUniqueStarGiftValueInfo = new TLMethod_payments_getUniqueStarGiftValueInfo();
                tLMethod_payments_getUniqueStarGiftValueInfo.slug = str12;
                ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_payments_getUniqueStarGiftValueInfo, new zm7(ndbVar, efVar, document2, str10, str11, r1, j2));
                return;
            case 11:
                ndb ndbVar2 = (ndb) this.b;
                Long l = (Long) this.c;
                ndbVar2.c2(l.longValue(), new z08((Object) ndbVar2, (Object) l, this.d, (byte) 11));
                return;
            case 12:
                ndb ndbVar3 = (ndb) this.b;
                j31 j31Var = (j31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                j31Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                ndbVar3.Z1.setResellPrice(jl.j(0L, kl.a));
                fa9 fa9Var = ndbVar3.o3;
                if (fa9Var != null) {
                    fa9Var.run();
                }
                ndbVar3.j().Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131749900, ndbVar3.r1())).j();
                return;
            case 13:
                ndb ndbVar4 = (ndb) this.b;
                j31 j31Var2 = (j31) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                j31Var2.c(false);
                ndbVar4.j().g0(tL_error3, false);
                return;
            case 14:
                ndb ndbVar5 = (ndb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                qh7 qh7Var3 = (qh7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                cq7.w1(ndbVar5.a).p4(messages_messages.users, false);
                cq7.w1(ndbVar5.a).i4(messages_messages.chats, false);
                ndbVar5.J2 = true;
                ndbVar5.I2 = false;
                if (ndbVar5.q3 != null && (message = qh7Var3.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                ndbVar5.l2(qh7Var3, null);
                return;
            case 15:
                Runnable runnable = (Runnable) this.b;
                j31 j31Var3 = (j31) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                j31Var3.c(false);
                ndb.h2(twoStepVerificationActivity);
                return;
            case 16:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                b61 b0 = T != null ? b61.b0(T) : b61.Y();
                u51 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, uo6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, uo6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 17:
                ((ndb) this.b).K1((ef) this.c, (qh7) this.d);
                return;
            case 18:
                TLObject tLObject4 = (TLObject) this.b;
                e eVar4 = (e) this.d;
                String str13 = (String) this.c;
                if (tLObject4 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject4).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str14 = tL_starGiftUnique3.title;
                        if (str14 != null) {
                            str13 = str14;
                        }
                        eVar4.a(valueOf, str13);
                        return;
                    }
                }
                eVar4.a(0L, str13);
                return;
            case 19:
                zfb zfbVar = (zfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = zfbVar.v;
                boolean[] zArr2 = zfbVar.r;
                boolean[] zArr3 = zfbVar.t;
                ArrayList[] arrayListArr = zfbVar.q;
                int i18 = zfbVar.a;
                boolean z9 = !zfbVar.e;
                zfbVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                    boolean z10 = false;
                    cq7.w1(i18).p4(starsStatus.users, false);
                    cq7.w1(i18).i4(starsStatus.chats, false);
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
                            arrayListArr[z10 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z10 = false;
                        }
                        j = 0;
                        int i20 = 0;
                        for (int i21 = 3; i20 < i21; i21 = 3) {
                            zArr2[i20] = !arrayListArr[i20].isEmpty() || zArr2[i20];
                            boolean[] zArr4 = zfbVar.u;
                            boolean z11 = (starsStatus.flags & 1) == 0;
                            zArr4[i20] = z11;
                            if (z11) {
                                zArr3[i20] = false;
                            }
                            zfbVar.s[i20] = zArr4[i20] ? null : starsStatus.next_offset;
                            i20++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(starsStatus.subscriptions);
                        zfbVar.x = false;
                        zfbVar.w = starsStatus.subscriptions_next_offset;
                        zfbVar.y = (starsStatus.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = zfbVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j3 != starsAmount.amount) {
                        z9 = true;
                    }
                    zfbVar.f = starsAmount;
                    zfbVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                zfbVar.d = false;
                zfbVar.e = true;
                if (z9) {
                    v28.f(i18).k(v28.E3, new Object[0]);
                }
                if (z3) {
                    v28.f(i18).k(v28.F3, new Object[0]);
                }
                if (z2) {
                    v28.f(i18).k(v28.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 20:
                zfb zfbVar2 = (zfb) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    zfbVar2.Q.remove(num);
                    zfbVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 21:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                h01[] h01VarArr = (h01[]) this.d;
                zArr5[0] = false;
                cn.x1(editTextBoldCursor);
                h01VarArr[0].dismiss();
                return;
            case 22:
                jnb jnbVar = (jnb) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                int i22 = 0;
                Boolean bool = null;
                while (i22 < size3) {
                    Object obj = arrayList12.get(i22);
                    char c3 = c2;
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str15 = "webp";
                        try {
                            inputStream2 = a.b.getContentResolver().openInputStream(uri);
                        } catch (Exception unused) {
                            inputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = null;
                            if (inputStream == null) {
                            }
                        }
                        try {
                            if (inputStream2 == null) {
                                try {
                                    c = 3;
                                    file = new File(uri.getPath());
                                } catch (Exception e2) {
                                    e = e2;
                                    z5 = z7;
                                    i = i3;
                                    inputStream3 = inputStream2;
                                    rk4.g(e, z5);
                                    if (inputStream3 != null) {
                                    }
                                    str15 = null;
                                    if (str15 == null) {
                                    }
                                    i22++;
                                    c2 = c3;
                                    i3 = i;
                                    z7 = true;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = inputStream2;
                                    if (inputStream == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream3 = new FileInputStream(file);
                                    boolean z12 = z7;
                                    bArr = new byte[12];
                                    if (inputStream3.read(bArr, i3, 12) != 12) {
                                        try {
                                            b = bArr[i3];
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i3;
                                        }
                                        if (b == -119) {
                                            i = i3;
                                            if (bArr[z12 ? 1 : 0] == 80) {
                                                try {
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    z5 = true;
                                                    rk4.g(e, z5);
                                                    if (inputStream3 != null) {
                                                        try {
                                                            inputStream3.close();
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            rk4.g(e, z5);
                                                            str15 = null;
                                                            if (str15 == null) {
                                                            }
                                                            i22++;
                                                            c2 = c3;
                                                            i3 = i;
                                                            z7 = true;
                                                        }
                                                    }
                                                    str15 = null;
                                                    if (str15 == null) {
                                                    }
                                                    i22++;
                                                    c2 = c3;
                                                    i3 = i;
                                                    z7 = true;
                                                }
                                                if (bArr[c3] == 78 && bArr[c] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                    str15 = "png";
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        z6 = z12 ? 1 : 0;
                                                        rk4.g(e, z6);
                                                        if (str15 == null) {
                                                        }
                                                        i22++;
                                                        c2 = c3;
                                                        i3 = i;
                                                        z7 = true;
                                                    }
                                                    if (str15 == null) {
                                                        boolean equals = "tgs".equals(str15);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (jnbVar.L) {
                                                            return;
                                                        }
                                                        xoa xoaVar = new xoa();
                                                        xoaVar.e = equals;
                                                        String o = MediaController.o((equals ? 64 : 512) << 10, uri, str15);
                                                        xoaVar.a = o;
                                                        if (o == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                xoaVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(o, options);
                                                                int i23 = options.outWidth;
                                                                if ((i23 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i23 > 0 && i23 <= 512)) {
                                                                    xoaVar.d = "image/".concat(str15);
                                                                    xoaVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i22) instanceof String)) {
                                                                xoaVar.b = (String) arrayList13.get(i22);
                                                            } else {
                                                                xoaVar.b = "#️⃣";
                                                            }
                                                            arrayList14.add(xoaVar);
                                                            if (arrayList14.size() >= 200) {
                                                                cn.g3(new pxa((Object) jnbVar, (Object) arrayList14, (Object) bool, (byte) 23));
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else {
                                            i = i3;
                                        }
                                        if (b == 31 && bArr[1] == -117) {
                                            try {
                                                inputStream3.close();
                                            } catch (Exception e7) {
                                                rk4.g(e7, true);
                                            }
                                            str15 = "tgs";
                                        } else {
                                            String lowerCase4 = new String(bArr).toLowerCase();
                                            if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    z6 = true;
                                                    rk4.g(e, z6);
                                                    if (str15 == null) {
                                                    }
                                                    i22++;
                                                    c2 = c3;
                                                    i3 = i;
                                                    z7 = true;
                                                }
                                            }
                                        }
                                        if (str15 == null) {
                                        }
                                    } else {
                                        i = i3;
                                    }
                                    inputStream3.close();
                                    str15 = null;
                                    if (str15 == null) {
                                    }
                                }
                            } else {
                                c = 3;
                            }
                            bArr = new byte[12];
                            if (inputStream3.read(bArr, i3, 12) != 12) {
                            }
                            inputStream3.close();
                            str15 = null;
                            if (str15 == null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = inputStream3;
                            if (inputStream == null) {
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (Exception e9) {
                                rk4.g(e9, true);
                                throw th;
                            }
                        }
                        inputStream3 = inputStream2;
                        boolean z122 = z7;
                    } else {
                        i = i3;
                    }
                    i22++;
                    c2 = c3;
                    i3 = i;
                    z7 = true;
                }
                cn.g3(new pxa((Object) jnbVar, (Object) arrayList14, (Object) bool, (byte) 23));
                return;
            case 23:
                jnb jnbVar2 = (jnb) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                jnbVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    jnbVar2.dismiss();
                    return;
                }
                jnbVar2.m1.f();
                if (bool2.booleanValue()) {
                    jnbVar2.S1 = new HashMap();
                    int size4 = jnbVar2.R1.size();
                    for (int i24 = 0; i24 < size4; i24++) {
                        xoa xoaVar2 = (xoa) jnbVar2.R1.get(i24);
                        jnbVar2.S1.put(xoaVar2.a, xoaVar2);
                        mk4.I(jnbVar2.a).k0(false, 67108864, xoaVar2.a, true);
                    }
                }
                jnbVar2.P0();
                return;
            case 24:
                jnb jnbVar3 = (jnb) this.b;
                String str16 = (String) this.c;
                xoa xoaVar3 = (xoa) this.d;
                if (jnbVar3.L) {
                    return;
                }
                jnbVar3.S1.remove(str16);
                if ("application/x-tgsticker".equals(xoaVar3.d)) {
                    xoaVar3.c = true;
                    int indexOf = jnbVar3.R1.indexOf(xoaVar3);
                    if (indexOf >= 0) {
                        vo9 N = jnbVar3.l1.N(indexOf);
                        if (N != null) {
                            ((nlb) N.a).setSticker(xoaVar3);
                        }
                    } else {
                        jnbVar3.m1.f();
                    }
                } else {
                    jnbVar3.I0(xoaVar3);
                }
                if (jnbVar3.S1.isEmpty()) {
                    jnbVar3.P0();
                    return;
                }
                return;
            case 25:
                jnb jnbVar4 = (jnb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = jnbVar4.E1;
                TLRPC.StickerSet stickerSet = jnbVar4.L1.set;
                int i25 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error4 == null) {
                        if (jnbVar4.c2) {
                            u51.g(eVar5, new dmb(jnbVar4.u1.getContext(), jnbVar4.L1, 1, 2, null, jnbVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            i57.e0(jnbVar4.a).E1(eVar5, true, i25, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject6);
                        }
                    } else {
                        Toast.makeText(jnbVar4.getContext(), uo6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e10) {
                    rk4.g(e10, true);
                }
                i57.e0(jnbVar4.a).d1(i25, false, true);
                return;
            case 26:
                jnb jnbVar5 = (jnb) this.b;
                String str17 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLMethod_stickers_checkShortName tLMethod_stickers_checkShortName = new TLMethod_stickers_checkShortName();
                tLMethod_stickers_checkShortName.short_name = str17;
                jnbVar5.i2 = ConnectionsManager.getInstance(jnbVar5.a).sendRequest(tLMethod_stickers_checkShortName, new q39(jnbVar5, str17, textView, (byte) 24), 2);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                hob hobVar = (hob) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                kob kobVar = hobVar.q;
                ArrayList arrayList16 = hobVar.G;
                ArrayList arrayList17 = hobVar.i;
                ArrayList arrayList18 = hobVar.H;
                hobVar.F = 0;
                hobVar.C = false;
                hobVar.D = true;
                hobVar.r = true;
                ArrayList arrayList19 = new ArrayList();
                if (tLObject7 instanceof Vector) {
                    ArrayList<T> arrayList20 = ((Vector) tLObject7).objects;
                    int size5 = arrayList20.size();
                    int i26 = 0;
                    while (i26 < size5) {
                        Object obj2 = arrayList20.get(i26);
                        i26++;
                        arrayList19.add((TL_bots.botPreviewMedia) obj2);
                    }
                } else {
                    if (!(tLObject7 instanceof TL_bots.previewInfo)) {
                        return;
                    }
                    TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject7;
                    arrayList16.clear();
                    arrayList16.addAll(previewinfo.lang_codes);
                    arrayList19.addAll(previewinfo.media);
                }
                ArrayList arrayList21 = new ArrayList(arrayList17);
                arrayList17.clear();
                arrayList18.clear();
                int size6 = arrayList19.size();
                int i27 = 0;
                while (i27 < size6) {
                    Object obj3 = arrayList19.get(i27);
                    i27++;
                    TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj3;
                    qh7 qh7Var4 = new qh7(hobVar.c, new fob(hobVar, hobVar.d, botpreviewmedia));
                    int i28 = 0;
                    while (true) {
                        if (i28 >= arrayList21.size()) {
                            qh7Var = null;
                        } else if (cq7.t0(((qh7) arrayList21.get(i28)).l.media, botpreviewmedia.media)) {
                            qh7Var = (qh7) arrayList21.get(i28);
                        } else {
                            i28++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = qh7Var4.l;
                    TLRPC.Message message3 = qh7Var4.k;
                    if (qh7Var == null) {
                        i1 = hobVar.I;
                        hobVar.I = i1 + 1;
                    } else {
                        i1 = qh7Var.i1();
                    }
                    message3.id = i1;
                    storyItem2.id = i1;
                    qh7Var4.j = hobVar;
                    qh7Var4.s0(false);
                    if (arrayList18.isEmpty()) {
                        arrayList18.add(new ArrayList());
                    }
                    ((ArrayList) arrayList18.get(0)).add(Integer.valueOf(qh7Var4.i1()));
                    arrayList17.add(qh7Var4);
                }
                cn.r(kobVar);
                cn.g3(kobVar);
                if (runnable5 != null) {
                    cn.g3(runnable5);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ pxa(Object obj, Object obj2, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
    }
}
