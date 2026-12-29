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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class uka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uka(v4b v4bVar, e21 e21Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 15;
        this.b = v4bVar;
        this.d = e21Var;
        this.c = tL_error;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:64|(3:65|66|67)|68|(6:208|209|210|211|212|(9:214|72|73|74|(6:133|134|(3:136|137|(3:161|162|(4:174|175|176|(4:81|(1:83)(2:125|(1:127))|84|(5:86|(1:88)(1:122)|89|90|(1:121)(4:(2:93|(1:98))(1:120)|(1:112)(1:104)|105|(3:107|108|109)(1:110)))(2:123|124))(1:128))))(1:189)|139|(2:151|(2:155|156))(3:145|146|147)|(0)(0))(1:76)|77|78|79|(0)(0)))(1:70)|71|72|73|74|(0)(0)|77|78|79|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(6:208|209|210|211|212|(9:214|72|73|74|(6:133|134|(3:136|137|(3:161|162|(4:174|175|176|(4:81|(1:83)(2:125|(1:127))|84|(5:86|(1:88)(1:122)|89|90|(1:121)(4:(2:93|(1:98))(1:120)|(1:112)(1:104)|105|(3:107|108|109)(1:110)))(2:123|124))(1:128))))(1:189)|139|(2:151|(2:155|156))(3:145|146|147)|(0)(0))(1:76)|77|78|79|(0)(0)))(1:70)|73|74|(0)(0)|77|78|79|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0294, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0295, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x029a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x029b, code lost:
    
        r25 = r6;
        r24 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x033f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ad  */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kqa kqaVar;
        long G1;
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
        byte b3 = 26;
        InputStream inputStream3 = null;
        boolean z9 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                vka vkaVar = (vka) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                isb isbVar = (isb) this.d;
                SessionsActivity sessionsActivity = vkaVar.a;
                if (tL_error == null) {
                    sessionsActivity.d.remove(isbVar);
                    sessionsActivity.e.remove(isbVar);
                    sessionsActivity.z0();
                    n82 n82Var = sessionsActivity.a;
                    if (n82Var != null) {
                        n82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xka xkaVar = (xka) this.b;
                String str2 = (String) this.c;
                ub1 ub1Var = (ub1) this.d;
                try {
                    byte[] decode = Base64.decode(str2.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    erd erdVar = new erd();
                    erdVar.token = decode;
                    xkaVar.c.getConnectionsManager().sendRequest(erdVar, new se7(xkaVar, ub1Var, (byte) 26));
                    return;
                } catch (Exception e2) {
                    ug4.e("Failed to pass qr code auth", e2);
                    nm.h3(new wka(xkaVar, (byte) 1));
                    ub1Var.run();
                    return;
                }
            case 2:
                nsa nsaVar = (nsa) this.b;
                String str3 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new yqa(nsaVar.getContext(), str3, str3, nsaVar.u1, eVar2));
                return;
            case 3:
                nsa nsaVar2 = (nsa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                h16 h16Var = (h16) this.d;
                qk.P(nsaVar2.getContext(), null, nsaVar2.u1, new zpa(nsaVar2, storyItem));
                h16Var.v();
                return;
            case 4:
                era eraVar = (era) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                nsa nsaVar3 = eraVar.r;
                eraVar.n = 0;
                int b4 = eraVar.b();
                if (tL_error2 == null) {
                    odd oddVar = (odd) tLObject;
                    nsaVar3.k1.getMessagesController().h4(oddVar.chats, false);
                    eraVar.h = oddVar.chats.isEmpty() || oddVar.chats.size() != 100;
                    eraVar.d.addAll(oddVar.chats);
                } else {
                    eraVar.h = true;
                }
                int i4 = 0;
                while (true) {
                    lra[] lraVarArr = nsaVar3.b0;
                    if (i4 >= lraVarArr.length) {
                        eraVar.e = false;
                        eraVar.f = true;
                        eraVar.f();
                        return;
                    } else {
                        lra lraVar = lraVarArr[i4];
                        if (lraVar.y == 6 && (kqaVar = lraVar.h) != null && (eraVar.f || b4 == 0)) {
                            nsaVar3.j(kqaVar, 0, null);
                        }
                        i4++;
                    }
                }
                break;
            case 5:
                byte b5 = 6;
                jra jraVar = (jra) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = jraVar.s.k1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new uka(jraVar, new ArrayList(), new ArrayList(), b5));
                    return;
                }
                String S0 = fj6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i5 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i5];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i6);
                    if (tLObject2 instanceof TLRPC.ChatParticipant) {
                        G1 = ((TLRPC.ChatParticipant) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            G1 = dc7.G1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i6++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    k2d b22 = eVar3.getMessagesController().b2(Long.valueOf(G1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = faf.r(b22).toLowerCase();
                        String S02 = fj6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z10 = false;
                        int i7 = 0;
                        while (i7 < i5) {
                            String str5 = strArr[i7];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str5) || y69.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || y69.s(" ", str5, S02)))) {
                                z10 = true;
                            } else {
                                String p = faf.p(b22);
                                if (p != null && p.startsWith(str5)) {
                                    z10 = 2;
                                }
                            }
                            if (z10) {
                                eVar = eVar3;
                                if (z10) {
                                    arrayList3.add(nm.s0(b22.first_name, b22.last_name, str5));
                                } else {
                                    arrayList3.add(nm.s0("@" + faf.p(b22), null, "@" + str5));
                                }
                                arrayList4.add(tLObject2);
                                i6++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i7++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i6++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                nm.h3(new uka((Object) jraVar, (Object) arrayList3, (Object) arrayList4, (byte) 6));
                return;
            case 6:
                int i8 = 7;
                jra jraVar2 = (jra) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                nsa nsaVar4 = jraVar2.s;
                if (nsaVar4.M0) {
                    jraVar2.d = arrayList5;
                    jraVar2.r--;
                    if (!qe2.T(jraVar2.n)) {
                        ArrayList arrayList7 = jraVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (jraVar2.r == 0) {
                        int i9 = 0;
                        while (true) {
                            lra[] lraVarArr2 = nsaVar4.b0;
                            if (i9 < lraVarArr2.length) {
                                lra lraVar2 = lraVarArr2[i9];
                                int i10 = i8;
                                if (lraVar2.y == i10) {
                                    if (jraVar2.h == 0) {
                                        lraVar2.r.e(false, true);
                                    } else {
                                        nsaVar4.j(lraVar2.h, 0, null);
                                    }
                                }
                                i9++;
                                i8 = i10;
                            }
                        }
                    }
                    jraVar2.f();
                    return;
                }
                return;
            case 7:
                byte b6 = 4;
                mra mraVar = (mra) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                mraVar.getClass();
                String lowerCase3 = str6.trim().toLowerCase();
                byte b7 = 20;
                if (lowerCase3.length() == 0) {
                    nm.h3(new t8a(mraVar, new ArrayList(), b7));
                    return;
                }
                String S03 = fj6.D0().S0(lowerCase3, true, false);
                String str7 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i11 = (str7 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase3;
                if (str7 != null) {
                    strArr2[1] = str7;
                }
                ArrayList arrayList9 = new ArrayList();
                int i12 = 0;
                while (i12 < arrayList8.size()) {
                    dc7 dc7Var = (dc7) arrayList8.get(i12);
                    int i13 = 0;
                    while (true) {
                        if (i13 < i11) {
                            String str8 = strArr2[i13];
                            String M0 = dc7Var.M0();
                            if (M0 == null || M0.length() == 0) {
                                b = b6;
                            } else if (M0.toLowerCase().contains(str8)) {
                                arrayList9.add(dc7Var);
                            } else {
                                b = b6;
                                if (mraVar.r == b) {
                                    int i14 = dc7Var.D;
                                    TLRPC.Message message2 = dc7Var.k;
                                    TLRPC.Document document = i14 == 0 ? dc7.s1(message2).webpage.document : dc7.s1(message2).document;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < document.attributes.size()) {
                                            u0c u0cVar = document.attributes.get(i15);
                                            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str9 = u0cVar.performer;
                                                boolean contains = str9 != null ? str9.toLowerCase().contains(str8) : false;
                                                z = (contains || (str = u0cVar.title) == null) ? contains : str.toLowerCase().contains(str8);
                                            } else {
                                                i15++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(dc7Var);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i13++;
                            b6 = b;
                        }
                    }
                    b = b6;
                    i12++;
                    b6 = b;
                }
                nm.h3(new t8a(mraVar, arrayList9, b7));
                return;
            case 8:
                ((p) this.b).a((hac) this.c, (jac) this.d);
                return;
            case 9:
                yua yuaVar = (yua) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                String str10 = (String) this.d;
                String h = ava.h(tL_error3);
                if (h != null) {
                    yuaVar.S = h;
                    yuaVar.D();
                }
                if (tL_error3 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                    yuaVar.X = null;
                }
                yuaVar.i(str10, yuaVar.U);
                return;
            case 10:
                ava avaVar = (ava) this.b;
                boolean[] zArr = (boolean[]) this.c;
                y57 y57Var = (y57) this.d;
                avaVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                avaVar.g = false;
                avaVar.b();
                y57Var.run();
                return;
            case 11:
                qza qzaVar = (qza) this.b;
                pd6 pd6Var = (pd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                nd6 nd6Var = qzaVar.K;
                if (nd6Var == null || qzaVar.L != pd6Var) {
                    return;
                }
                nd6Var.a(clickableSpan);
                qzaVar.L = null;
                qzaVar.y.e(true);
                return;
            case 12:
                v4b v4bVar = (v4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                String str11 = (String) this.d;
                long j2 = tL_starGiftUnique.gift_id;
                String str12 = tL_starGiftUnique.title;
                String r1 = v4bVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str13 = tL_starGiftUnique.slug;
                ze zeVar = new ze(3, null, a.b);
                zeVar.r(500L);
                n9e n9eVar = new n9e();
                n9eVar.slug = str13;
                ConnectionsManager.getInstance(v4bVar.a).sendRequest(n9eVar, new mf7(v4bVar, zeVar, document2, str11, str12, r1, j2));
                return;
            case 13:
                v4b v4bVar2 = (v4b) this.b;
                Long l = (Long) this.c;
                v4bVar2.c2(l.longValue(), new wy6((Object) v4bVar2, (Object) l, this.d, (byte) 14));
                return;
            case 14:
                v4b v4bVar3 = (v4b) this.b;
                e21 e21Var = (e21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                e21Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                v4bVar3.Z1.setResellPrice(uk.j(0L, vk.a));
                y39 y39Var = v4bVar3.o3;
                if (y39Var != null) {
                    y39Var.run();
                }
                v4bVar3.i().Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131749900, v4bVar3.r1())).j();
                return;
            case 15:
                v4b v4bVar4 = (v4b) this.b;
                e21 e21Var2 = (e21) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                e21Var2.c(false);
                v4bVar4.i().g0(tL_error4, false);
                return;
            case 16:
                v4b v4bVar5 = (v4b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                dc7 dc7Var2 = (dc7) this.d;
                ifd ifdVar = (ifd) tLObject3;
                mk7.w1(v4bVar5.a).o4(ifdVar.users, false);
                mk7.w1(v4bVar5.a).h4(ifdVar.chats, false);
                v4bVar5.J2 = true;
                v4bVar5.I2 = false;
                if (v4bVar5.q3 != null && (message = dc7Var2.k) != null) {
                    aec aecVar = message.action;
                    if (aecVar instanceof ugc) {
                        ((ugc) aecVar).saved = !r2.booleanValue();
                    } else if (aecVar instanceof ygc) {
                        ((ygc) aecVar).saved = !r2.booleanValue();
                    }
                }
                v4bVar5.l2(dc7Var2, null);
                return;
            case 17:
                Runnable runnable = (Runnable) this.b;
                e21 e21Var3 = (e21) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                e21Var3.c(false);
                v4b.h2(twoStepVerificationActivity);
                return;
            case 18:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                v41 b0 = T != null ? v41.b0(T) : v41.Y();
                o41 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, fj6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, fj6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 19:
                ((v4b) this.b).K1((ze) this.c, (dc7) this.d);
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.b;
                e eVar4 = (e) this.c;
                String str14 = (String) this.d;
                if (tLObject4 instanceof djd) {
                    TL_stars.StarGift starGift = ((djd) tLObject4).gift;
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
            case 21:
                h7b h7bVar = (h7b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = h7bVar.v;
                boolean[] zArr2 = h7bVar.r;
                boolean[] zArr3 = h7bVar.t;
                ArrayList[] arrayListArr = h7bVar.q;
                int i16 = h7bVar.a;
                boolean z11 = !h7bVar.e;
                h7bVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof ajd) {
                    ajd ajdVar = (ajd) tLObject5;
                    boolean z12 = false;
                    mk7.w1(i16).o4(ajdVar.users, false);
                    mk7.w1(i16).h4(ajdVar.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList11 = ajdVar.history;
                        int size2 = arrayList11.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList11.get(i17);
                            i17++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z12 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z12 = false;
                        }
                        j = 0;
                        int i18 = 0;
                        for (int i19 = 3; i18 < i19; i19 = 3) {
                            zArr2[i18] = !arrayListArr[i18].isEmpty() || zArr2[i18];
                            boolean[] zArr4 = h7bVar.u;
                            boolean z13 = (ajdVar.flags & 1) == 0;
                            zArr4[i18] = z13;
                            if (z13) {
                                zArr3[i18] = false;
                            }
                            h7bVar.s[i18] = zArr4[i18] ? null : ajdVar.next_offset;
                            i18++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(ajdVar.subscriptions);
                        h7bVar.x = false;
                        h7bVar.w = ajdVar.subscriptions_next_offset;
                        h7bVar.y = (ajdVar.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = h7bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = ajdVar.balance;
                    if (j3 != starsAmount.amount) {
                        z11 = true;
                    }
                    h7bVar.f = starsAmount;
                    h7bVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                h7bVar.d = false;
                h7bVar.e = true;
                if (z11) {
                    ex7.f(i16).k(ex7.E3, new Object[0]);
                }
                if (z3) {
                    ex7.f(i16).k(ex7.F3, new Object[0]);
                }
                if (z2) {
                    ex7.f(i16).k(ex7.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 22:
                h7b h7bVar2 = (h7b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    h7bVar2.Q.remove(num);
                    h7bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 23:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                zArr5[0] = false;
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                return;
            case 24:
                meb mebVar = (meb) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                int i20 = 0;
                Boolean bool = null;
                while (i20 < size3) {
                    Object obj = arrayList12.get(i20);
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
                                        try {
                                            file = new File(uri.getPath());
                                            z8 = z5;
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i3;
                                            inputStream2 = inputStream;
                                            boolean z14 = z5;
                                            z6 = z14;
                                            ug4.g(e, z6);
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    ug4.g(e, z6);
                                                    str16 = null;
                                                    if (str16 != null) {
                                                    }
                                                    i20++;
                                                    i3 = i;
                                                    inputStream3 = null;
                                                    z9 = true;
                                                }
                                            }
                                            str16 = null;
                                            if (str16 != null) {
                                            }
                                            i20++;
                                            i3 = i;
                                            inputStream3 = null;
                                            z9 = true;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        z5 = z9;
                                    }
                                    if (file.exists()) {
                                        inputStream2 = new FileInputStream(file);
                                        r24 = z5;
                                        bArr = new byte[12];
                                        if (inputStream2.read(bArr, i3, 12) != 12) {
                                            try {
                                                b2 = bArr[i3];
                                            } catch (Exception e6) {
                                                e = e6;
                                                i = i3;
                                            }
                                            if (b2 == -119) {
                                                i = i3;
                                                if (bArr[r24] == 80) {
                                                    try {
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        z6 = true;
                                                        ug4.g(e, z6);
                                                        if (inputStream2 != null) {
                                                        }
                                                        str16 = null;
                                                        if (str16 != null) {
                                                        }
                                                        i20++;
                                                        i3 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                    if (bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                        str16 = "png";
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            z7 = r24;
                                                            ug4.g(e, z7);
                                                            if (str16 != null) {
                                                            }
                                                            i20++;
                                                            i3 = i;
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
                                                            if (mebVar.L) {
                                                                return;
                                                            }
                                                            hha hhaVar = new hha();
                                                            hhaVar.e = equals;
                                                            String o = MediaController.o((equals ? 64 : 512) << 10, uri, str16);
                                                            hhaVar.a = o;
                                                            if (o == null) {
                                                                continue;
                                                            } else {
                                                                if (equals) {
                                                                    hhaVar.d = "application/x-tgsticker";
                                                                } else {
                                                                    BitmapFactory.decodeFile(o, options);
                                                                    int i21 = options.outWidth;
                                                                    if ((i21 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i21 > 0 && i21 <= 512)) {
                                                                        hhaVar.d = "image/".concat(str16);
                                                                        hhaVar.c = true;
                                                                    }
                                                                }
                                                                if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i20) instanceof String)) {
                                                                    hhaVar.b = (String) arrayList13.get(i20);
                                                                } else {
                                                                    hhaVar.b = "#️⃣";
                                                                }
                                                                arrayList14.add(hhaVar);
                                                                if (arrayList14.size() >= 200) {
                                                                    nm.h3(new uka((Object) mebVar, (Object) arrayList14, (Object) bool, (byte) 25));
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
                                            if (b2 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e9) {
                                                    ug4.g(e9, true);
                                                }
                                                str16 = "tgs";
                                            } else {
                                                String lowerCase4 = new String(bArr).toLowerCase();
                                                if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        z7 = true;
                                                        ug4.g(e, z7);
                                                        if (str16 != null) {
                                                        }
                                                        i20++;
                                                        i3 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                }
                                            }
                                            if (str16 != null) {
                                            }
                                        } else {
                                            i = i3;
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
                            if (inputStream2.read(bArr, i3, 12) != 12) {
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
                            } catch (Exception e11) {
                                ug4.g(e11, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                        r24 = z8;
                    } else {
                        i = i3;
                    }
                    i20++;
                    i3 = i;
                    inputStream3 = null;
                    z9 = true;
                }
                nm.h3(new uka((Object) mebVar, (Object) arrayList14, (Object) bool, (byte) 25));
                return;
            case 25:
                meb mebVar2 = (meb) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                mebVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    mebVar2.dismiss();
                    return;
                }
                mebVar2.m1.f();
                if (bool2.booleanValue()) {
                    mebVar2.S1 = new HashMap();
                    int size4 = mebVar2.R1.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        hha hhaVar2 = (hha) mebVar2.R1.get(i22);
                        mebVar2.S1.put(hhaVar2.a, hhaVar2);
                        pg4.I(mebVar2.a).k0(false, 67108864, hhaVar2.a, true);
                    }
                }
                mebVar2.P0();
                return;
            case 26:
                meb mebVar3 = (meb) this.b;
                String str17 = (String) this.c;
                hha hhaVar3 = (hha) this.d;
                if (mebVar3.L) {
                    return;
                }
                mebVar3.S1.remove(str17);
                if ("application/x-tgsticker".equals(hhaVar3.d)) {
                    hhaVar3.c = true;
                    int indexOf = mebVar3.R1.indexOf(hhaVar3);
                    if (indexOf >= 0) {
                        ci9 N = mebVar3.l1.N(indexOf);
                        if (N != null) {
                            ((qcb) N.a).setSticker(hhaVar3);
                        }
                    } else {
                        mebVar3.m1.f();
                    }
                } else {
                    mebVar3.I0(hhaVar3);
                }
                if (mebVar3.S1.isEmpty()) {
                    mebVar3.P0();
                    return;
                }
                return;
            case 27:
                meb mebVar4 = (meb) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = mebVar4.E1;
                TLRPC.StickerSet stickerSet = mebVar4.L1.set;
                int i23 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error5 == null) {
                        if (mebVar4.c2) {
                            o41.g(eVar5, new gdb(mebVar4.u1.getContext(), mebVar4.L1, 1, 2, null, mebVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof vgd) {
                            zz6.e0(mebVar4.a).E1(eVar5, true, i23, (vgd) tLObject6);
                        }
                    } else {
                        Toast.makeText(mebVar4.getContext(), fj6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e12) {
                    ug4.g(e12, true);
                }
                zz6.e0(mebVar4.a).d1(i23, false, true);
                return;
            case 28:
                meb mebVar5 = (meb) this.b;
                String str18 = (String) this.c;
                TextView textView = (TextView) this.d;
                pce pceVar = new pce();
                pceVar.short_name = str18;
                mebVar5.i2 = ConnectionsManager.getInstance(mebVar5.a).sendRequest(pceVar, new pc8(mebVar5, str18, textView, b3), 2);
                return;
            default:
                reb rebVar = (reb) this.b;
                o5e o5eVar = (o5e) this.c;
                wed wedVar = (wed) this.d;
                String str19 = o5eVar.q;
                seb sebVar = rebVar.a;
                String str20 = sebVar.V;
                ul9 ul9Var = sebVar.e;
                if (str19.equals(str20)) {
                    rebVar.a();
                    ((y4f) ul9Var.c).h.getProgressDrawable().e = false;
                    sebVar.R = 0;
                    ul9Var.r(true);
                    sebVar.I.addAll(wedVar.sets);
                    sebVar.f();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ uka(v4b v4bVar, Runnable runnable, e21 e21Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 17;
        this.b = runnable;
        this.c = e21Var;
        this.d = twoStepVerificationActivity;
    }

    public /* synthetic */ uka(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
