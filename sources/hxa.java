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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hxa(hdb hdbVar, Runnable runnable, e31 e31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 15;
        this.b = runnable;
        this.c = e31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        inb inbVar = (inb) this.b;
        j9d j9dVar = (j9d) this.c;
        ukc ukcVar = (ukc) this.d;
        String str = j9dVar.q;
        jnb jnbVar = inbVar.a;
        String str2 = jnbVar.V;
        p8e p8eVar = jnbVar.e;
        if (str.equals(str2)) {
            inbVar.a();
            p8eVar.b.h.getProgressDrawable().e = false;
            jnbVar.R = 0;
            p8eVar.b(true);
            jnbVar.I.addAll(ukcVar.sets);
            jnbVar.f();
        }
    }

    private final void b() {
        nob nobVar = (nob) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        int i = nobVar.a;
        nobVar.R = true;
        boolean z = tLObject instanceof TLRPC.TL_boolTrue;
        int i2 = q28.e3;
        if (z) {
            nobVar.S = null;
            q28.f(i).k(i2, new Object[0]);
        } else if (!(tLObject instanceof qoc)) {
            nobVar.m(tL_error);
        } else {
            nobVar.S = new xz(1, ((qoc) tLObject).count_remains, -1L);
            q28.f(i).k(i2, new Object[0]);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(3:241|242|(11:244|108|109|110|111|112|(4:114|115|(2:187|(2:199|(2:203|204))(3:193|194|195))(3:131|132|133)|(4:135|(1:137)(2:179|(1:181))|138|(5:140|(1:142)(1:176)|143|144|(1:175)(4:(2:147|(1:152))(1:174)|(1:166)(1:158)|159|(3:161|162|163)(1:164)))(2:177|178))(1:182))|219|220|213|(0)(0)))|108|109|110|111|112|(0)|219|220|213|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:101|(3:102|103|104)|105|(3:241|242|(11:244|108|109|110|111|112|(4:114|115|(2:187|(2:199|(2:203|204))(3:193|194|195))(3:131|132|133)|(4:135|(1:137)(2:179|(1:181))|138|(5:140|(1:142)(1:176)|143|144|(1:175)(4:(2:147|(1:152))(1:174)|(1:166)(1:158)|159|(3:161|162|163)(1:164)))(2:177|178))(1:182))|219|220|213|(0)(0)))|107|108|109|110|111|112|(0)|219|220|213|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x033a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x033b, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0340, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0341, code lost:
    
        r6 = r23 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0344, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0345, code lost:
    
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x034b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cya cyaVar;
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
        Throwable th;
        InputStream inputStream;
        boolean z5;
        InputStream inputStream2;
        File file;
        int i;
        byte[] bArr;
        boolean z6;
        hh7 hh7Var;
        int i1;
        int i2 = 12;
        byte b = 23;
        InputStream inputStream3 = null;
        boolean z7 = true;
        int i3 = 6;
        switch (this.a) {
            case 0:
                t0b t0bVar = (t0b) this.b;
                String str2 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new zya(t0bVar.getContext(), str2, str2, t0bVar.u1, eVar2));
                return;
            case 1:
                t0b t0bVar2 = (t0b) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                w66 w66Var = (w66) this.d;
                dl.P(t0bVar2.getContext(), null, t0bVar2.u1, new qxa(t0bVar2, storyItem));
                w66Var.v();
                return;
            case 2:
                iza izaVar = (iza) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                t0b t0bVar3 = izaVar.r;
                izaVar.n = 0;
                int b2 = izaVar.b();
                if (tL_error == null) {
                    yjc yjcVar = (yjc) tLObject;
                    t0bVar3.k1.getMessagesController().j4(yjcVar.chats, false);
                    izaVar.h = yjcVar.chats.isEmpty() || yjcVar.chats.size() != 100;
                    izaVar.d.addAll(yjcVar.chats);
                } else {
                    izaVar.h = true;
                }
                int i4 = 0;
                while (true) {
                    pza[] pzaVarArr = t0bVar3.b0;
                    if (i4 >= pzaVarArr.length) {
                        izaVar.e = false;
                        izaVar.f = true;
                        izaVar.f();
                        return;
                    }
                    pza pzaVar = pzaVarArr[i4];
                    int i5 = i3;
                    if (pzaVar.y == i5 && (cyaVar = pzaVar.h) != null && (izaVar.f || b2 == 0)) {
                        t0bVar3.j(cyaVar, 0, null);
                    }
                    i4++;
                    i3 = i5;
                }
                break;
            case 3:
                nza nzaVar = (nza) this.b;
                String str3 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = nzaVar.s.k1;
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    an.h3(new hxa((Object) nzaVar, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 4));
                    return;
                }
                String S0 = oo6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i6 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i6];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i7);
                    if (tLObject2 instanceof TLRPC.ChatParticipant) {
                        F1 = ((TLRPC.ChatParticipant) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            F1 = hh7.F1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i7++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    TLRPC.User b22 = eVar3.getMessagesController().b2(Long.valueOf(F1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = nee.r(b22).toLowerCase();
                        String S02 = oo6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i8 = 0;
                        boolean z8 = false;
                        while (i8 < i6) {
                            String str4 = strArr[i8];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str4) || dd9.s(" ", str4, lowerCase2) || (S02 != null && (S02.startsWith(str4) || dd9.s(" ", str4, S02)))) {
                                z8 = true;
                            } else {
                                String p = nee.p(b22);
                                if (p != null && p.startsWith(str4)) {
                                    z8 = 2;
                                }
                            }
                            if (z8) {
                                eVar = eVar3;
                                if (z8) {
                                    arrayList3.add(an.s0(b22.first_name, b22.last_name, str4));
                                } else {
                                    arrayList3.add(an.s0("@" + nee.p(b22), null, "@" + str4));
                                }
                                arrayList4.add(tLObject2);
                                i7++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i8++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i7++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                an.h3(new hxa((Object) nzaVar, (Object) arrayList3, (Object) arrayList4, (byte) 4));
                return;
            case 4:
                int i9 = 7;
                nza nzaVar2 = (nza) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                t0b t0bVar4 = nzaVar2.s;
                if (t0bVar4.M0) {
                    nzaVar2.d = arrayList5;
                    nzaVar2.r--;
                    if (!xg2.T(nzaVar2.n)) {
                        ArrayList arrayList7 = nzaVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (nzaVar2.r == 0) {
                        int i10 = 0;
                        while (true) {
                            pza[] pzaVarArr2 = t0bVar4.b0;
                            if (i10 < pzaVarArr2.length) {
                                pza pzaVar2 = pzaVarArr2[i10];
                                int i11 = i9;
                                if (pzaVar2.y == i11) {
                                    if (nzaVar2.h == 0) {
                                        pzaVar2.r.e(false, true);
                                    } else {
                                        t0bVar4.j(pzaVar2.h, 0, null);
                                    }
                                }
                                i10++;
                                i9 = i11;
                            }
                        }
                    }
                    nzaVar2.f();
                    return;
                }
                return;
            case 5:
                byte b3 = 4;
                qza qzaVar = (qza) this.b;
                String str5 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                qzaVar.getClass();
                String lowerCase3 = str5.trim().toLowerCase();
                byte b4 = 15;
                if (lowerCase3.length() == 0) {
                    an.h3(new oma(qzaVar, new ArrayList(), b4));
                    return;
                }
                String S03 = oo6.D0().S0(lowerCase3, true, false);
                String str6 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i12 = (str6 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i12];
                strArr2[0] = lowerCase3;
                if (str6 != null) {
                    strArr2[1] = str6;
                }
                ArrayList arrayList9 = new ArrayList();
                int i13 = 0;
                while (i13 < arrayList8.size()) {
                    hh7 hh7Var2 = (hh7) arrayList8.get(i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 < i12) {
                            String str7 = strArr2[i14];
                            String M0 = hh7Var2.M0();
                            if (M0 != null && M0.length() != 0) {
                                if (M0.toLowerCase().contains(str7)) {
                                    arrayList9.add(hh7Var2);
                                } else if (qzaVar.r == b3) {
                                    int i15 = hh7Var2.D;
                                    TLRPC.Message message2 = hh7Var2.k;
                                    TLRPC.Document document = i15 == 0 ? hh7.r1(message2).webpage.document : hh7.r1(message2).document;
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i16);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str8 = documentAttribute.performer;
                                                boolean contains = str8 != null ? str8.toLowerCase().contains(str7) : false;
                                                z = (contains || (str = documentAttribute.title) == null) ? contains : str.toLowerCase().contains(str7);
                                            } else {
                                                i16++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(hh7Var2);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i14++;
                            b3 = 4;
                        }
                    }
                    i13++;
                    b3 = 4;
                }
                an.h3(new oma(qzaVar, arrayList9, b4));
                return;
            case 6:
                ((o) this.b).a((TL_account.inputSimInfo) this.c, (TL_account.inputSimStatus) this.d);
                return;
            case 7:
                d3b d3bVar = (d3b) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                String str9 = (String) this.c;
                String h = f3b.h(tL_error2);
                if (h != null) {
                    d3bVar.S = h;
                    d3bVar.D();
                }
                if (tL_error2 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                    d3bVar.X = null;
                }
                d3bVar.i(str9, d3bVar.U);
                return;
            case 8:
                f3b f3bVar = (f3b) this.b;
                boolean[] zArr = (boolean[]) this.c;
                md7 md7Var = (md7) this.d;
                f3bVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                f3bVar.g = false;
                f3bVar.b();
                md7Var.run();
                return;
            case 9:
                y7b y7bVar = (y7b) this.b;
                oj6 oj6Var = (oj6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                mj6 mj6Var = y7bVar.K;
                if (mj6Var == null || y7bVar.L != oj6Var) {
                    return;
                }
                mj6Var.a(clickableSpan);
                y7bVar.L = null;
                y7bVar.y.e(true);
                return;
            case 10:
                hdb hdbVar = (hdb) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str10 = (String) this.c;
                long j2 = tL_starGiftUnique.gift_id;
                String str11 = tL_starGiftUnique.title;
                String r1 = hdbVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str12 = tL_starGiftUnique.slug;
                df dfVar = new df(3, null, a.b);
                dfVar.r(500L);
                idd iddVar = new idd();
                iddVar.slug = str12;
                ConnectionsManager.getInstance(hdbVar.a).sendRequest(iddVar, new qm7(hdbVar, dfVar, document2, str10, str11, r1, j2));
                return;
            case 11:
                hdb hdbVar2 = (hdb) this.b;
                Long l = (Long) this.c;
                hdbVar2.c2(l.longValue(), new xm7((Object) hdbVar2, (Object) l, this.d, (byte) 12));
                return;
            case 12:
                hdb hdbVar3 = (hdb) this.b;
                e31 e31Var = (e31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                e31Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                hdbVar3.Z1.setResellPrice(hl.j(0L, il.a));
                ba9 ba9Var = hdbVar3.o3;
                if (ba9Var != null) {
                    ba9Var.run();
                }
                hdbVar3.j().Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131749900, hdbVar3.r1())).j();
                return;
            case 13:
                hdb hdbVar4 = (hdb) this.b;
                e31 e31Var2 = (e31) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                e31Var2.c(false);
                hdbVar4.j().g0(tL_error3, false);
                return;
            case 14:
                hdb hdbVar5 = (hdb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                hh7 hh7Var3 = (hh7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                wp7.w1(hdbVar5.a).q4(messages_messages.users, false);
                wp7.w1(hdbVar5.a).j4(messages_messages.chats, false);
                hdbVar5.J2 = true;
                hdbVar5.I2 = false;
                if (hdbVar5.q3 != null && (message = hh7Var3.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                hdbVar5.l2(hh7Var3, null);
                return;
            case 15:
                Runnable runnable = (Runnable) this.b;
                e31 e31Var3 = (e31) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                e31Var3.c(false);
                hdb.h2(twoStepVerificationActivity);
                return;
            case 16:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                w51 b0 = T != null ? w51.b0(T) : w51.Y();
                p51 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, oo6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, oo6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 17:
                ((hdb) this.b).K1((df) this.c, (hh7) this.d);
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
                tfb tfbVar = (tfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = tfbVar.v;
                boolean[] zArr2 = tfbVar.r;
                boolean[] zArr3 = tfbVar.t;
                ArrayList[] arrayListArr = tfbVar.q;
                int i17 = tfbVar.a;
                boolean z9 = !tfbVar.e;
                tfbVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                    boolean z10 = false;
                    wp7.w1(i17).q4(starsStatus.users, false);
                    wp7.w1(i17).j4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList11 = starsStatus.history;
                        int size2 = arrayList11.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList11.get(i18);
                            i18++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z10 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z10 = false;
                        }
                        j = 0;
                        int i19 = 0;
                        for (int i20 = 3; i19 < i20; i20 = 3) {
                            zArr2[i19] = !arrayListArr[i19].isEmpty() || zArr2[i19];
                            boolean[] zArr4 = tfbVar.u;
                            boolean z11 = (starsStatus.flags & 1) == 0;
                            zArr4[i19] = z11;
                            if (z11) {
                                zArr3[i19] = false;
                            }
                            tfbVar.s[i19] = zArr4[i19] ? null : starsStatus.next_offset;
                            i19++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(starsStatus.subscriptions);
                        tfbVar.x = false;
                        tfbVar.w = starsStatus.subscriptions_next_offset;
                        tfbVar.y = (starsStatus.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = tfbVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j3 != starsAmount.amount) {
                        z9 = true;
                    }
                    tfbVar.f = starsAmount;
                    tfbVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                tfbVar.d = false;
                tfbVar.e = true;
                if (z9) {
                    q28.f(i17).k(q28.E3, new Object[0]);
                }
                if (z3) {
                    q28.f(i17).k(q28.F3, new Object[0]);
                }
                if (z2) {
                    q28.f(i17).k(q28.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 20:
                tfb tfbVar2 = (tfb) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    tfbVar2.Q.remove(num);
                    tfbVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 21:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                d01[] d01VarArr = (d01[]) this.d;
                zArr5[0] = false;
                an.x1(editTextBoldCursor);
                d01VarArr[0].dismiss();
                return;
            case 22:
                cnb cnbVar = (cnb) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                Boolean bool = null;
                int i21 = 0;
                while (i21 < size3) {
                    Object obj = arrayList12.get(i21);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str15 = "webp";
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
                                    file = new File(uri.getPath());
                                } catch (Exception e) {
                                    e = e;
                                    z5 = z7;
                                    inputStream2 = inputStream;
                                    lk4.g(e, z5);
                                    if (inputStream2 != null) {
                                    }
                                    str15 = null;
                                    if (str15 != null) {
                                    }
                                    i21++;
                                    i2 = 12;
                                    z7 = true;
                                    inputStream3 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream3 = inputStream;
                                    if (inputStream3 == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream2 = new FileInputStream(file);
                                    bArr = new byte[i2];
                                    boolean z12 = z7;
                                    if (inputStream2.read(bArr, 0, i2) == i2) {
                                        try {
                                            byte b5 = bArr[0];
                                            if (b5 == -119 && bArr[z12 ? 1 : 0] == 80 && bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                str15 = "png";
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z6 = z12 ? 1 : 0;
                                                    lk4.g(e, z6);
                                                    if (str15 != null) {
                                                    }
                                                    i21++;
                                                    i2 = 12;
                                                    z7 = true;
                                                    inputStream3 = null;
                                                }
                                            } else if (b5 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e3) {
                                                    lk4.g(e3, true);
                                                }
                                                str15 = "tgs";
                                            } else {
                                                String lowerCase4 = new String(bArr).toLowerCase();
                                                if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z6 = true;
                                                        lk4.g(e, z6);
                                                        if (str15 != null) {
                                                        }
                                                        i21++;
                                                        i2 = 12;
                                                        z7 = true;
                                                        inputStream3 = null;
                                                    }
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z5 = true;
                                            lk4.g(e, z5);
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e6) {
                                                    Exception e7 = e6;
                                                    lk4.g(e7, z5);
                                                    str15 = null;
                                                    if (str15 != null) {
                                                    }
                                                    i21++;
                                                    i2 = 12;
                                                    z7 = true;
                                                    inputStream3 = null;
                                                }
                                            }
                                            str15 = null;
                                            if (str15 != null) {
                                            }
                                            i21++;
                                            i2 = 12;
                                            z7 = true;
                                            inputStream3 = null;
                                        }
                                        if (str15 != null) {
                                            boolean equals = "tgs".equals(str15);
                                            if (bool == null) {
                                                bool = Boolean.valueOf(equals);
                                            } else if (bool.booleanValue() != equals) {
                                                continue;
                                            }
                                            if (cnbVar.L) {
                                                return;
                                            }
                                            qoa qoaVar = new qoa();
                                            qoaVar.e = equals;
                                            String o = MediaController.o((equals ? 64 : 512) << 10, uri, str15);
                                            qoaVar.a = o;
                                            if (o == null) {
                                                continue;
                                            } else {
                                                if (equals) {
                                                    qoaVar.d = "application/x-tgsticker";
                                                } else {
                                                    BitmapFactory.decodeFile(o, options);
                                                    int i22 = options.outWidth;
                                                    if ((i22 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i22 > 0 && i22 <= 512)) {
                                                        qoaVar.d = "image/".concat(str15);
                                                        qoaVar.c = true;
                                                    }
                                                }
                                                if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i21) instanceof String)) {
                                                    qoaVar.b = (String) arrayList13.get(i21);
                                                } else {
                                                    qoaVar.b = "#️⃣";
                                                }
                                                arrayList14.add(qoaVar);
                                                if (arrayList14.size() >= 200) {
                                                    an.h3(new hxa((Object) cnbVar, (Object) arrayList14, (Object) bool, (byte) 23));
                                                    return;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    inputStream2.close();
                                    str15 = null;
                                    if (str15 != null) {
                                    }
                                }
                            }
                            bArr = new byte[i2];
                            boolean z122 = z7;
                            if (inputStream2.read(bArr, 0, i2) == i2) {
                            }
                            inputStream2.close();
                            str15 = null;
                            if (str15 != null) {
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
                            } catch (Exception e8) {
                                lk4.g(e8, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                    }
                    i21++;
                    i2 = 12;
                    z7 = true;
                    inputStream3 = null;
                }
                an.h3(new hxa((Object) cnbVar, (Object) arrayList14, (Object) bool, (byte) 23));
                return;
            case 23:
                cnb cnbVar2 = (cnb) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                cnbVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    cnbVar2.dismiss();
                    return;
                }
                cnbVar2.m1.f();
                if (bool2.booleanValue()) {
                    cnbVar2.S1 = new HashMap();
                    int size4 = cnbVar2.R1.size();
                    for (int i23 = 0; i23 < size4; i23++) {
                        qoa qoaVar2 = (qoa) cnbVar2.R1.get(i23);
                        cnbVar2.S1.put(qoaVar2.a, qoaVar2);
                        gk4.I(cnbVar2.a).k0(false, 67108864, qoaVar2.a, true);
                    }
                }
                cnbVar2.P0();
                return;
            case 24:
                cnb cnbVar3 = (cnb) this.b;
                String str16 = (String) this.c;
                qoa qoaVar3 = (qoa) this.d;
                if (cnbVar3.L) {
                    return;
                }
                cnbVar3.S1.remove(str16);
                if ("application/x-tgsticker".equals(qoaVar3.d)) {
                    qoaVar3.c = true;
                    int indexOf = cnbVar3.R1.indexOf(qoaVar3);
                    if (indexOf >= 0) {
                        qo9 N = cnbVar3.l1.N(indexOf);
                        if (N != null) {
                            ((glb) N.a).setSticker(qoaVar3);
                        }
                    } else {
                        cnbVar3.m1.f();
                    }
                } else {
                    cnbVar3.I0(qoaVar3);
                }
                if (cnbVar3.S1.isEmpty()) {
                    cnbVar3.P0();
                    return;
                }
                return;
            case 25:
                cnb cnbVar4 = (cnb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = cnbVar4.E1;
                TLRPC.StickerSet stickerSet = cnbVar4.L1.set;
                int i24 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error4 == null) {
                        if (cnbVar4.c2) {
                            p51.g(eVar5, new wlb(cnbVar4.u1.getContext(), cnbVar4.L1, 1, 2, null, cnbVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof fmc) {
                            c57.e0(cnbVar4.a).E1(eVar5, true, i24, (fmc) tLObject6);
                        }
                    } else {
                        Toast.makeText(cnbVar4.getContext(), oo6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e9) {
                    lk4.g(e9, true);
                }
                c57.e0(cnbVar4.a).d1(i24, false, true);
                return;
            case 26:
                cnb cnbVar5 = (cnb) this.b;
                String str17 = (String) this.c;
                TextView textView = (TextView) this.d;
                kgd kgdVar = new kgd();
                kgdVar.short_name = str17;
                cnbVar5.i2 = ConnectionsManager.getInstance(cnbVar5.a).sendRequest(kgdVar, new l39(cnbVar5, str17, textView, b), 2);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                aob aobVar = (aob) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                dob dobVar = aobVar.q;
                ArrayList arrayList16 = aobVar.G;
                ArrayList arrayList17 = aobVar.i;
                ArrayList arrayList18 = aobVar.H;
                aobVar.F = 0;
                aobVar.C = false;
                aobVar.D = true;
                aobVar.r = true;
                ArrayList arrayList19 = new ArrayList();
                if (tLObject7 instanceof Vector) {
                    ArrayList<T> arrayList20 = ((Vector) tLObject7).objects;
                    int size5 = arrayList20.size();
                    int i25 = 0;
                    while (i25 < size5) {
                        Object obj2 = arrayList20.get(i25);
                        i25++;
                        arrayList19.add((j0c) obj2);
                    }
                } else {
                    if (!(tLObject7 instanceof ehc)) {
                        return;
                    }
                    ehc ehcVar = (ehc) tLObject7;
                    arrayList16.clear();
                    arrayList16.addAll(ehcVar.lang_codes);
                    arrayList19.addAll(ehcVar.media);
                }
                ArrayList arrayList21 = new ArrayList(arrayList17);
                arrayList17.clear();
                arrayList18.clear();
                int size6 = arrayList19.size();
                int i26 = 0;
                while (i26 < size6) {
                    Object obj3 = arrayList19.get(i26);
                    i26++;
                    j0c j0cVar = (j0c) obj3;
                    ArrayList arrayList22 = arrayList17;
                    hh7 hh7Var4 = new hh7(aobVar.c, new ynb(aobVar, aobVar.d, j0cVar));
                    int i27 = 0;
                    while (true) {
                        if (i27 >= arrayList21.size()) {
                            hh7Var = null;
                        } else if (wp7.t0(((hh7) arrayList21.get(i27)).l.media, j0cVar.media)) {
                            hh7Var = (hh7) arrayList21.get(i27);
                        } else {
                            i27++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = hh7Var4.l;
                    TLRPC.Message message3 = hh7Var4.k;
                    if (hh7Var == null) {
                        i1 = aobVar.I;
                        aobVar.I = i1 + 1;
                    } else {
                        i1 = hh7Var.i1();
                    }
                    message3.id = i1;
                    storyItem2.id = i1;
                    hh7Var4.j = aobVar;
                    hh7Var4.s0(false);
                    if (arrayList18.isEmpty()) {
                        arrayList18.add(new ArrayList());
                    }
                    ((ArrayList) arrayList18.get(0)).add(Integer.valueOf(hh7Var4.i1()));
                    arrayList22.add(hh7Var4);
                    arrayList17 = arrayList22;
                }
                an.r(dobVar);
                an.h3(dobVar);
                if (runnable5 != null) {
                    an.h3(runnable5);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ hxa(Object obj, Object obj2, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
    }
}
