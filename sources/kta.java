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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kta(geb gebVar, Runnable runnable, f31 f31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 16;
        this.c = runnable;
        this.b = f31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        hob hobVar = (hob) this.c;
        tad tadVar = (tad) this.b;
        cmc cmcVar = (cmc) this.d;
        String str = tadVar.q;
        iob iobVar = hobVar.a;
        String str2 = iobVar.V;
        bae baeVar = iobVar.e;
        if (str.equals(str2)) {
            hobVar.a();
            baeVar.b.h.getProgressDrawable().e = false;
            iobVar.R = 0;
            baeVar.b(true);
            iobVar.I.addAll(cmcVar.sets);
            iobVar.f();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:71|(3:72|73|74)|75|76|(3:214|215|(8:217|79|80|(6:139|140|(3:142|143|(3:166|167|(5:179|180|181|182|(4:87|(1:89)(2:131|(1:133))|90|(5:92|(1:94)(1:128)|95|96|(1:127)(4:(2:99|(1:104))(1:126)|(1:118)(1:110)|111|(3:113|114|115)(1:116)))(2:129|130))(1:134))))(1:195)|145|(2:157|(2:161|162))(3:151|152|153)|(0)(0))(1:82)|83|84|85|(0)(0)))|78|79|80|(0)(0)|83|84|85|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:214|215|(8:217|79|80|(6:139|140|(3:142|143|(3:166|167|(5:179|180|181|182|(4:87|(1:89)(2:131|(1:133))|90|(5:92|(1:94)(1:128)|95|96|(1:127)(4:(2:99|(1:104))(1:126)|(1:118)(1:110)|111|(3:113|114|115)(1:116)))(2:129|130))(1:134))))(1:195)|145|(2:157|(2:161|162))(3:151|152|153)|(0)(0))(1:82)|83|84|85|(0)(0)))|79|80|(0)(0)|83|84|85|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x029f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02a0, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x02a5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02a6, code lost:
    
        r25 = r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x021a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x033e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bza bzaVar;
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
        InputStream inputStream2;
        InputStream inputStream3;
        File file;
        boolean z5;
        int i2;
        byte[] bArr;
        byte b2;
        int i3 = 12;
        byte b3 = 26;
        int i4 = 6;
        boolean z6 = true;
        byte b4 = 5;
        int i5 = 0;
        switch (this.a) {
            case 0:
                lta ltaVar = (lta) this.c;
                String str2 = (String) this.b;
                bd1 bd1Var = (bd1) this.d;
                try {
                    byte[] decode = Base64.decode(str2.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    fwc fwcVar = new fwc();
                    fwcVar.token = decode;
                    ltaVar.c.getConnectionsManager().sendRequest(fwcVar, new pk7(ltaVar, bd1Var, (byte) 26));
                    return;
                } catch (Exception e) {
                    mk4.e("Failed to pass qr code auth", e);
                    an.h3(new jta(ltaVar, (byte) 1));
                    bd1Var.run();
                    return;
                }
            case 1:
                s1b s1bVar = (s1b) this.c;
                String str3 = (String) this.b;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new yza(s1bVar.getContext(), str3, str3, s1bVar.u1, eVar2));
                return;
            case 2:
                s1b s1bVar2 = (s1b) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.b;
                y66 y66Var = (y66) this.d;
                dl.P(s1bVar2.getContext(), null, s1bVar2.u1, new pya(s1bVar2, storyItem));
                y66Var.v();
                return;
            case 3:
                h0b h0bVar = (h0b) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                s1b s1bVar3 = h0bVar.r;
                h0bVar.n = 0;
                int b5 = h0bVar.b();
                if (tL_error == null) {
                    glc glcVar = (glc) tLObject;
                    s1bVar3.k1.getMessagesController().j4(glcVar.chats, false);
                    h0bVar.h = glcVar.chats.isEmpty() || glcVar.chats.size() != 100;
                    h0bVar.d.addAll(glcVar.chats);
                } else {
                    h0bVar.h = true;
                }
                int i6 = 0;
                while (true) {
                    o0b[] o0bVarArr = s1bVar3.b0;
                    if (i6 >= o0bVarArr.length) {
                        h0bVar.e = false;
                        h0bVar.f = true;
                        h0bVar.f();
                        return;
                    }
                    o0b o0bVar = o0bVarArr[i6];
                    int i7 = i4;
                    if (o0bVar.y == i7 && (bzaVar = o0bVar.h) != null && (h0bVar.f || b5 == 0)) {
                        s1bVar3.j(bzaVar, 0, null);
                    }
                    i6++;
                    i4 = i7;
                }
                break;
            case 4:
                m0b m0bVar = (m0b) this.c;
                String str4 = (String) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = m0bVar.s.k1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    an.h3(new kta(m0bVar, new ArrayList(), new ArrayList(), b4));
                    return;
                }
                String S0 = qo6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i8 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i8];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i9 = 0;
                while (i9 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i9);
                    if (tLObject2 instanceof TLRPC.ChatParticipant) {
                        F1 = ((TLRPC.ChatParticipant) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            F1 = vh7.F1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i9++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    TLRPC.User b22 = eVar3.getMessagesController().b2(Long.valueOf(F1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = zfe.r(b22).toLowerCase();
                        String S02 = qo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z7 = false;
                        int i10 = 0;
                        while (i10 < i8) {
                            String str5 = strArr[i10];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str5) || de9.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || de9.s(" ", str5, S02)))) {
                                z7 = true;
                            } else {
                                String p = zfe.p(b22);
                                if (p != null && p.startsWith(str5)) {
                                    z7 = 2;
                                }
                            }
                            if (z7) {
                                eVar = eVar3;
                                if (z7) {
                                    arrayList3.add(an.s0(b22.first_name, b22.last_name, str5));
                                } else {
                                    arrayList3.add(an.s0("@" + zfe.p(b22), null, "@" + str5));
                                }
                                arrayList4.add(tLObject2);
                                i9++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i10++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i9++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                an.h3(new kta((Object) m0bVar, (Object) arrayList3, (Object) arrayList4, (byte) 5));
                return;
            case 5:
                int i11 = 7;
                m0b m0bVar2 = (m0b) this.c;
                ArrayList arrayList5 = (ArrayList) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                s1b s1bVar4 = m0bVar2.s;
                if (s1bVar4.M0) {
                    m0bVar2.d = arrayList5;
                    m0bVar2.r--;
                    if (!yg2.T(m0bVar2.n)) {
                        ArrayList arrayList7 = m0bVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (m0bVar2.r == 0) {
                        int i12 = 0;
                        while (true) {
                            o0b[] o0bVarArr2 = s1bVar4.b0;
                            if (i12 < o0bVarArr2.length) {
                                o0b o0bVar2 = o0bVarArr2[i12];
                                int i13 = i11;
                                if (o0bVar2.y == i13) {
                                    if (m0bVar2.h == 0) {
                                        o0bVar2.r.e(false, true);
                                    } else {
                                        s1bVar4.j(o0bVar2.h, 0, null);
                                    }
                                }
                                i12++;
                                i11 = i13;
                            }
                        }
                    }
                    m0bVar2.f();
                    return;
                }
                return;
            case 6:
                byte b6 = 4;
                p0b p0bVar = (p0b) this.c;
                String str6 = (String) this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                p0bVar.getClass();
                String lowerCase3 = str6.trim().toLowerCase();
                byte b7 = 18;
                if (lowerCase3.length() == 0) {
                    an.h3(new tja(p0bVar, new ArrayList(), b7));
                    return;
                }
                String S03 = qo6.D0().S0(lowerCase3, true, false);
                String str7 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i14 = (str7 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i14];
                strArr2[0] = lowerCase3;
                if (str7 != null) {
                    strArr2[1] = str7;
                }
                ArrayList arrayList9 = new ArrayList();
                int i15 = 0;
                while (i15 < arrayList8.size()) {
                    vh7 vh7Var = (vh7) arrayList8.get(i15);
                    int i16 = 0;
                    while (true) {
                        if (i16 < i14) {
                            String str8 = strArr2[i16];
                            String M0 = vh7Var.M0();
                            if (M0 == null || M0.length() == 0) {
                                b = b6;
                            } else if (M0.toLowerCase().contains(str8)) {
                                arrayList9.add(vh7Var);
                            } else {
                                b = b6;
                                if (p0bVar.r == b) {
                                    int i17 = vh7Var.D;
                                    TLRPC.Message message2 = vh7Var.k;
                                    TLRPC.Document document = i17 == 0 ? vh7.r1(message2).webpage.document : vh7.r1(message2).document;
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i18);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str9 = documentAttribute.performer;
                                                boolean contains = str9 != null ? str9.toLowerCase().contains(str8) : false;
                                                z = (contains || (str = documentAttribute.title) == null) ? contains : str.toLowerCase().contains(str8);
                                            } else {
                                                i18++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(vh7Var);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i16++;
                            b6 = b;
                        }
                    }
                    b = b6;
                    i15++;
                    b6 = b;
                }
                an.h3(new tja(p0bVar, arrayList9, b7));
                return;
            case 7:
                ((o) this.c).a((TL_account.inputSimInfo) this.b, (TL_account.inputSimStatus) this.d);
                return;
            case 8:
                c4b c4bVar = (c4b) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                String str10 = (String) this.b;
                String h = e4b.h(tL_error2);
                if (h != null) {
                    c4bVar.S = h;
                    c4bVar.D();
                }
                if (tL_error2 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                    c4bVar.X = null;
                }
                c4bVar.i(str10, c4bVar.U);
                return;
            case 9:
                e4b e4bVar = (e4b) this.c;
                boolean[] zArr = (boolean[]) this.b;
                xd7 xd7Var = (xd7) this.d;
                e4bVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                e4bVar.g = false;
                e4bVar.b();
                xd7Var.run();
                return;
            case 10:
                x8b x8bVar = (x8b) this.c;
                qj6 qj6Var = (qj6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                oj6 oj6Var = x8bVar.K;
                if (oj6Var == null || x8bVar.L != qj6Var) {
                    return;
                }
                oj6Var.a(clickableSpan);
                x8bVar.L = null;
                x8bVar.y.e(true);
                return;
            case 11:
                geb gebVar = (geb) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str11 = (String) this.b;
                long j2 = tL_starGiftUnique.gift_id;
                String str12 = tL_starGiftUnique.title;
                String r1 = gebVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str13 = tL_starGiftUnique.slug;
                df dfVar = new df(3, null, a.b);
                dfVar.r(500L);
                sed sedVar = new sed();
                sedVar.slug = str13;
                ConnectionsManager.getInstance(gebVar.a).sendRequest(sedVar, new fn7(gebVar, dfVar, document2, str11, str12, r1, j2));
                return;
            case 12:
                geb gebVar2 = (geb) this.c;
                Long l = (Long) this.b;
                gebVar2.c2(l.longValue(), new mn7((Object) gebVar2, (Object) l, this.d, (byte) 12));
                return;
            case 13:
                geb gebVar3 = (geb) this.c;
                f31 f31Var = (f31) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                f31Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                gebVar3.Z1.setResellPrice(hl.j(0L, il.a));
                ab9 ab9Var = gebVar3.o3;
                if (ab9Var != null) {
                    ab9Var.run();
                }
                gebVar3.j().Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131749900, gebVar3.r1())).j();
                return;
            case 14:
                geb gebVar4 = (geb) this.c;
                f31 f31Var2 = (f31) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                f31Var2.c(false);
                gebVar4.j().g0(tL_error3, false);
                return;
            case 15:
                geb gebVar5 = (geb) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                vh7 vh7Var2 = (vh7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                kq7.w1(gebVar5.a).q4(messages_messages.users, false);
                kq7.w1(gebVar5.a).j4(messages_messages.chats, false);
                gebVar5.J2 = true;
                gebVar5.I2 = false;
                if (gebVar5.q3 != null && (message = vh7Var2.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                gebVar5.l2(vh7Var2, null);
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                f31 f31Var3 = (f31) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                f31Var3.c(false);
                geb.h2(twoStepVerificationActivity);
                return;
            case 17:
                Runnable runnable2 = (Runnable) this.c;
                TLRPC.Document document3 = (TLRPC.Document) this.b;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                x51 b0 = T != null ? x51.b0(T) : x51.Y();
                q51 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, qo6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, qo6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 18:
                ((geb) this.c).K1((df) this.b, (vh7) this.d);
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
                sgb sgbVar = (sgb) this.c;
                TLObject tLObject5 = (TLObject) this.b;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = sgbVar.v;
                boolean[] zArr2 = sgbVar.r;
                boolean[] zArr3 = sgbVar.t;
                ArrayList[] arrayListArr = sgbVar.q;
                int i19 = sgbVar.a;
                boolean z8 = !sgbVar.e;
                sgbVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                    boolean z9 = false;
                    kq7.w1(i19).q4(starsStatus.users, false);
                    kq7.w1(i19).j4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList11 = starsStatus.history;
                        int size2 = arrayList11.size();
                        int i20 = 0;
                        while (i20 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList11.get(i20);
                            i20++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z9 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z9 = false;
                        }
                        j = 0;
                        int i21 = 0;
                        for (int i22 = 3; i21 < i22; i22 = 3) {
                            zArr2[i21] = !arrayListArr[i21].isEmpty() || zArr2[i21];
                            boolean[] zArr4 = sgbVar.u;
                            boolean z10 = (starsStatus.flags & 1) == 0;
                            zArr4[i21] = z10;
                            if (z10) {
                                zArr3[i21] = false;
                            }
                            sgbVar.s[i21] = zArr4[i21] ? null : starsStatus.next_offset;
                            i21++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(starsStatus.subscriptions);
                        sgbVar.x = false;
                        sgbVar.w = starsStatus.subscriptions_next_offset;
                        sgbVar.y = (starsStatus.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = sgbVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j3 != starsAmount.amount) {
                        z8 = true;
                    }
                    sgbVar.f = starsAmount;
                    sgbVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                sgbVar.d = false;
                sgbVar.e = true;
                if (z8) {
                    e38.f(i19).k(e38.E3, new Object[0]);
                }
                if (z3) {
                    e38.f(i19).k(e38.F3, new Object[0]);
                }
                if (z2) {
                    e38.f(i19).k(e38.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 21:
                sgb sgbVar2 = (sgb) this.c;
                HashSet hashSet = (HashSet) this.b;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    sgbVar2.Q.remove(num);
                    sgbVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 22:
                boolean[] zArr5 = (boolean[]) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                d01[] d01VarArr = (d01[]) this.d;
                zArr5[0] = false;
                an.x1(editTextBoldCursor);
                d01VarArr[0].dismiss();
                return;
            case 23:
                bob bobVar = (bob) this.c;
                ArrayList arrayList12 = (ArrayList) this.b;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                int i23 = 0;
                Boolean bool = null;
                while (i23 < size3) {
                    Object obj = arrayList12.get(i23);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str16 = "webp";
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
                        boolean z11 = z6;
                        try {
                            if (inputStream2 == null) {
                                try {
                                    file = new File(uri.getPath());
                                } catch (Exception e2) {
                                    e = e2;
                                    i = i5;
                                    inputStream3 = inputStream2;
                                    z5 = z11 ? 1 : 0;
                                    mk4.g(e, z5);
                                    if (inputStream3 != null) {
                                    }
                                    str16 = null;
                                    if (str16 != null) {
                                    }
                                    i23++;
                                    i5 = i;
                                    z6 = true;
                                    i3 = 12;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = inputStream2;
                                    if (inputStream == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream3 = new FileInputStream(file);
                                    bArr = new byte[i3];
                                    if (inputStream3.read(bArr, i5, i3) != i3) {
                                        try {
                                            b2 = bArr[i5];
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i5;
                                        }
                                        if (b2 == -119) {
                                            i = i5;
                                            if (bArr[z11 ? 1 : 0] == 80) {
                                                try {
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    z5 = true;
                                                    mk4.g(e, z5);
                                                    if (inputStream3 != null) {
                                                        try {
                                                            inputStream3.close();
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            mk4.g(e, z5);
                                                            str16 = null;
                                                            if (str16 != null) {
                                                            }
                                                            i23++;
                                                            i5 = i;
                                                            z6 = true;
                                                            i3 = 12;
                                                        }
                                                    }
                                                    str16 = null;
                                                    if (str16 != null) {
                                                    }
                                                    i23++;
                                                    i5 = i;
                                                    z6 = true;
                                                    i3 = 12;
                                                }
                                                if (bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (Exception e6) {
                                                        mk4.g(e6, z11);
                                                    }
                                                    str16 = "png";
                                                    if (str16 != null) {
                                                        boolean equals = "tgs".equals(str16);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (bobVar.L) {
                                                            return;
                                                        }
                                                        ppa ppaVar = new ppa();
                                                        ppaVar.e = equals;
                                                        String o = MediaController.o((equals ? 64 : 512) << 10, uri, str16);
                                                        ppaVar.a = o;
                                                        if (o == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                ppaVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(o, options);
                                                                int i24 = options.outWidth;
                                                                if ((i24 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i24 > 0 && i24 <= 512)) {
                                                                    ppaVar.d = "image/".concat(str16);
                                                                    ppaVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i23) instanceof String)) {
                                                                ppaVar.b = (String) arrayList13.get(i23);
                                                            } else {
                                                                ppaVar.b = "#️⃣";
                                                            }
                                                            arrayList14.add(ppaVar);
                                                            if (arrayList14.size() >= 200) {
                                                                an.h3(new kta((Object) bobVar, (Object) arrayList14, (Object) bool, (byte) 24));
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else {
                                            i = i5;
                                        }
                                        if (b2 == 31 && bArr[1] == -117) {
                                            try {
                                                inputStream3.close();
                                            } catch (Exception e7) {
                                                mk4.g(e7, true);
                                            }
                                            str16 = "tgs";
                                        } else {
                                            String lowerCase4 = new String(bArr).toLowerCase();
                                            if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                try {
                                                    inputStream3.close();
                                                } catch (Exception e8) {
                                                    mk4.g(e8, true);
                                                }
                                            }
                                        }
                                        if (str16 != null) {
                                        }
                                    } else {
                                        i = i5;
                                    }
                                    inputStream3.close();
                                    str16 = null;
                                    if (str16 != null) {
                                    }
                                }
                            }
                            bArr = new byte[i3];
                            if (inputStream3.read(bArr, i5, i3) != i3) {
                            }
                            inputStream3.close();
                            str16 = null;
                            if (str16 != null) {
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
                                mk4.g(e9, true);
                                throw th;
                            }
                        }
                        inputStream3 = inputStream2;
                    } else {
                        i = i5;
                    }
                    i23++;
                    i5 = i;
                    z6 = true;
                    i3 = 12;
                }
                an.h3(new kta((Object) bobVar, (Object) arrayList14, (Object) bool, (byte) 24));
                return;
            case 24:
                bob bobVar2 = (bob) this.c;
                ArrayList arrayList15 = (ArrayList) this.b;
                Boolean bool2 = (Boolean) this.d;
                bobVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    bobVar2.dismiss();
                    return;
                }
                bobVar2.m1.f();
                if (bool2.booleanValue()) {
                    bobVar2.S1 = new HashMap();
                    int size4 = bobVar2.R1.size();
                    for (int i25 = 0; i25 < size4; i25++) {
                        ppa ppaVar2 = (ppa) bobVar2.R1.get(i25);
                        bobVar2.S1.put(ppaVar2.a, ppaVar2);
                        hk4.I(bobVar2.a).k0(false, 67108864, ppaVar2.a, true);
                    }
                }
                bobVar2.P0();
                return;
            case 25:
                bob bobVar3 = (bob) this.c;
                String str17 = (String) this.b;
                ppa ppaVar3 = (ppa) this.d;
                if (bobVar3.L) {
                    return;
                }
                bobVar3.S1.remove(str17);
                if ("application/x-tgsticker".equals(ppaVar3.d)) {
                    ppaVar3.c = true;
                    int indexOf = bobVar3.R1.indexOf(ppaVar3);
                    if (indexOf >= 0) {
                        pp9 N = bobVar3.l1.N(indexOf);
                        if (N != null) {
                            ((fmb) N.a).setSticker(ppaVar3);
                        }
                    } else {
                        bobVar3.m1.f();
                    }
                } else {
                    bobVar3.I0(ppaVar3);
                }
                if (bobVar3.S1.isEmpty()) {
                    bobVar3.P0();
                    return;
                }
                return;
            case 26:
                bob bobVar4 = (bob) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = bobVar4.E1;
                TLRPC.StickerSet stickerSet = bobVar4.L1.set;
                int i26 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error4 == null) {
                        if (bobVar4.c2) {
                            q51.g(eVar5, new vmb(bobVar4.u1.getContext(), bobVar4.L1, 1, 2, null, bobVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof nnc) {
                            q57.e0(bobVar4.a).E1(eVar5, true, i26, (nnc) tLObject6);
                        }
                    } else {
                        Toast.makeText(bobVar4.getContext(), qo6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e10) {
                    mk4.g(e10, true);
                }
                q57.e0(bobVar4.a).d1(i26, false, true);
                return;
            case 27:
                bob bobVar5 = (bob) this.c;
                String str18 = (String) this.b;
                TextView textView = (TextView) this.d;
                uhd uhdVar = new uhd();
                uhdVar.short_name = str18;
                bobVar5.i2 = ConnectionsManager.getInstance(bobVar5.a).sendRequest(uhdVar, new ui8(bobVar5, str18, textView, b3), 2);
                return;
            case 28:
                a();
                return;
            default:
                npb npbVar = (npb) this.c;
                TLObject tLObject7 = (TLObject) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i27 = npbVar.a;
                npbVar.R = true;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    npbVar.S = null;
                    e38.f(i27).k(e38.e3, new Object[0]);
                    return;
                } else if (!(tLObject7 instanceof ypc)) {
                    npbVar.m(tL_error5);
                    return;
                } else {
                    npbVar.S = new xz(1, ((ypc) tLObject7).count_remains, -1L);
                    e38.f(i27).k(e38.e3, new Object[0]);
                    return;
                }
        }
    }

    public /* synthetic */ kta(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
    }

    public /* synthetic */ kta(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
