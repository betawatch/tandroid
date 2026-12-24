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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dra(o6b o6bVar, Runnable runnable, r11 r11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 14;
        this.b = runnable;
        this.c = r11Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        fc7 fc7Var;
        int i1;
        lhb lhbVar = (lhb) this.b;
        TLObject tLObject = (TLObject) this.c;
        Runnable runnable = (Runnable) this.d;
        ohb ohbVar = lhbVar.q;
        ArrayList arrayList = lhbVar.G;
        ArrayList arrayList2 = lhbVar.i;
        ArrayList arrayList3 = lhbVar.H;
        lhbVar.F = 0;
        lhbVar.C = false;
        lhbVar.D = true;
        lhbVar.r = true;
        ArrayList arrayList4 = new ArrayList();
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList5 = ((Vector) tLObject).objects;
            int size = arrayList5.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList5.get(i);
                i++;
                arrayList4.add((TL_bots.botPreviewMedia) obj);
            }
        } else {
            if (!(tLObject instanceof TL_bots.previewInfo)) {
                return;
            }
            TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject;
            arrayList.clear();
            arrayList.addAll(previewinfo.lang_codes);
            arrayList4.addAll(previewinfo.media);
        }
        ArrayList arrayList6 = new ArrayList(arrayList2);
        arrayList2.clear();
        arrayList3.clear();
        int size2 = arrayList4.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList4.get(i2);
            i2++;
            TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj2;
            fc7 fc7Var2 = new fc7(lhbVar.c, new khb(lhbVar, lhbVar.d, botpreviewmedia));
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList6.size()) {
                    fc7Var = null;
                    break;
                } else {
                    if (pk7.s0(((fc7) arrayList6.get(i3)).l.media, botpreviewmedia.media)) {
                        fc7Var = (fc7) arrayList6.get(i3);
                        break;
                    }
                    i3++;
                }
            }
            TLRPC.Message message = fc7Var2.k;
            if (fc7Var == null) {
                i1 = lhbVar.I;
                lhbVar.I = i1 + 1;
            } else {
                i1 = fc7Var.i1();
            }
            message.id = i1;
            fc7Var2.l.id = i1;
            fc7Var2.j = lhbVar;
            fc7Var2.s0(false);
            if (arrayList3.isEmpty()) {
                arrayList3.add(new ArrayList());
            }
            ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(fc7Var2.i1()));
            arrayList2.add(fc7Var2);
        }
        bm.r(ohbVar);
        bm.g3(ohbVar);
        if (runnable != null) {
            bm.g3(runnable);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:114|(3:115|116|117)|118|119|(3:258|259|(9:261|123|124|125|(6:184|185|(3:187|188|(3:212|213|(4:225|226|227|(4:132|(1:134)(2:176|(1:178))|135|(5:137|(1:139)(1:173)|140|141|(1:172)(4:(2:144|(1:149))(1:171)|(1:163)(1:155)|156|(3:158|159|160)(1:161)))(2:174|175))(1:179))))(1:240)|190|(2:202|(2:206|207))(3:196|197|198)|(0)(0))(1:127)|128|129|130|(0)(0)))(1:121)|122|123|124|125|(0)(0)|128|129|130|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:258|259|(9:261|123|124|125|(6:184|185|(3:187|188|(3:212|213|(4:225|226|227|(4:132|(1:134)(2:176|(1:178))|135|(5:137|(1:139)(1:173)|140|141|(1:172)(4:(2:144|(1:149))(1:171)|(1:163)(1:155)|156|(3:158|159|160)(1:161)))(2:174|175))(1:179))))(1:240)|190|(2:202|(2:206|207))(3:196|197|198)|(0)(0))(1:127)|128|129|130|(0)(0)))(1:121)|124|125|(0)(0)|128|129|130|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x032b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x032c, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0331, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0332, code lost:
    
        r24 = r15;
        r13 = r21 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0823, code lost:
    
        r10 = r20;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x033b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tra traVar;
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
        char c;
        int i2;
        byte[] bArr;
        byte b2;
        boolean z6;
        Exception e;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        InputStream inputStream3 = null;
        boolean z7 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                kua kuaVar = (kua) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                g16 g16Var = (g16) this.d;
                dk.P(kuaVar.getContext(), null, kuaVar.r1, new hra(kuaVar, storyItem2));
                g16Var.v();
                return;
            case 1:
                int i4 = 6;
                zsa zsaVar = (zsa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                kua kuaVar2 = zsaVar.r;
                zsaVar.n = 0;
                int b3 = zsaVar.b();
                if (tL_error == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    kuaVar2.h1.getMessagesController().f4(messages_chats.chats, false);
                    zsaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    zsaVar.d.addAll(messages_chats.chats);
                } else {
                    zsaVar.h = true;
                }
                int i5 = 0;
                while (true) {
                    gta[] gtaVarArr = kuaVar2.V;
                    if (i5 >= gtaVarArr.length) {
                        zsaVar.e = false;
                        zsaVar.f = true;
                        zsaVar.f();
                        return;
                    }
                    gta gtaVar = gtaVarArr[i5];
                    int i6 = i4;
                    if (gtaVar.y == i6 && (traVar = gtaVar.h) != null && (zsaVar.f || b3 == 0)) {
                        kuaVar2.j(traVar, 0, null);
                    }
                    i5++;
                    i4 = i6;
                }
                break;
            case 2:
                eta etaVar = (eta) this.b;
                String str2 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar2 = etaVar.s.h1;
                String lowerCase = str2.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.g3(new dra((Object) etaVar, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 3));
                    return;
                }
                String S0 = wi6.D0().S0(lowerCase, true, false);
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
                            F1 = fc7.F1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar2;
                        i8++;
                        eVar2 = eVar;
                        arrayList2 = arrayList;
                    }
                    TLRPC.User Z1 = eVar2.getMessagesController().Z1(Long.valueOf(F1));
                    if (Z1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = moc.r(Z1).toLowerCase();
                        String S02 = wi6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z8 = false;
                        int i9 = 0;
                        while (i9 < i7) {
                            String str3 = strArr[i9];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str3) || nu9.t(" ", str3, lowerCase2) || (S02 != null && (S02.startsWith(str3) || nu9.t(" ", str3, S02)))) {
                                z8 = true;
                            } else {
                                String p = moc.p(Z1);
                                if (p != null && p.startsWith(str3)) {
                                    z8 = 2;
                                }
                            }
                            if (z8) {
                                eVar = eVar2;
                                if (z8) {
                                    arrayList3.add(bm.s0(Z1.first_name, Z1.last_name, str3));
                                } else {
                                    arrayList3.add(bm.s0("@" + moc.p(Z1), null, "@" + str3));
                                }
                                arrayList4.add(tLObject2);
                                i8++;
                                eVar2 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i9++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar2;
                    i8++;
                    eVar2 = eVar;
                    arrayList2 = arrayList;
                }
                bm.g3(new dra((Object) etaVar, (Object) arrayList3, (Object) arrayList4, (byte) 3));
                return;
            case 3:
                eta etaVar2 = (eta) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                kua kuaVar3 = etaVar2.s;
                if (kuaVar3.J0) {
                    etaVar2.d = arrayList5;
                    etaVar2.r--;
                    if (!bf2.T(etaVar2.n)) {
                        ArrayList arrayList7 = etaVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (etaVar2.r == 0) {
                        int i10 = 0;
                        while (true) {
                            gta[] gtaVarArr2 = kuaVar3.V;
                            if (i10 < gtaVarArr2.length) {
                                gta gtaVar2 = gtaVarArr2[i10];
                                if (gtaVar2.y == 7) {
                                    if (etaVar2.h == 0) {
                                        gtaVar2.r.e(false, true);
                                    } else {
                                        kuaVar3.j(gtaVar2.h, 0, null);
                                    }
                                }
                                i10++;
                            }
                        }
                    }
                    etaVar2.f();
                    return;
                }
                return;
            case 4:
                byte b4 = 4;
                byte b5 = 7;
                hta htaVar = (hta) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                htaVar.getClass();
                String lowerCase3 = str4.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    bm.g3(new qma(htaVar, new ArrayList(), b5));
                    return;
                }
                String S03 = wi6.D0().S0(lowerCase3, true, false);
                String str5 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i11 = (str5 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase3;
                if (str5 != null) {
                    strArr2[1] = str5;
                }
                ArrayList arrayList9 = new ArrayList();
                int i12 = 0;
                while (i12 < arrayList8.size()) {
                    fc7 fc7Var = (fc7) arrayList8.get(i12);
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i11) {
                            break;
                        } else {
                            String str6 = strArr2[i13];
                            String M0 = fc7Var.M0();
                            if (M0 == null || M0.length() == 0) {
                                b = b4;
                            } else if (M0.toLowerCase().contains(str6)) {
                                arrayList9.add(fc7Var);
                                break;
                            } else {
                                b = b4;
                                if (htaVar.r == b) {
                                    int i14 = fc7Var.D;
                                    TLRPC.Message message2 = fc7Var.k;
                                    TLRPC.Document document = i14 == 0 ? fc7.r1(message2).webpage.document : fc7.r1(message2).document;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str7 = documentAttribute.performer;
                                                boolean contains = str7 != null ? str7.toLowerCase().contains(str6) : false;
                                                z = (contains || (str = documentAttribute.title) == null) ? contains : str.toLowerCase().contains(str6);
                                            } else {
                                                i15++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(fc7Var);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i13++;
                            b4 = b;
                        }
                    }
                    i12++;
                    b4 = b;
                }
                bm.g3(new qma((Object) htaVar, (Object) arrayList9, (byte) 7));
                return;
            case 5:
                ((p) this.b).a((TL_account.inputSimInfo) this.c, (TL_account.inputSimStatus) this.d);
                return;
            case 6:
                swa swaVar = (swa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                String str8 = (String) this.d;
                String h = uwa.h(tL_error2);
                if (h != null) {
                    swaVar.P = h;
                    swaVar.D();
                }
                if (tL_error2 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                    swaVar.U = null;
                }
                swaVar.i(str8, swaVar.R);
                return;
            case 7:
                uwa uwaVar = (uwa) this.b;
                boolean[] zArr = (boolean[]) this.c;
                uf7 uf7Var = (uf7) this.d;
                uwaVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                uwaVar.g = false;
                uwaVar.b();
                uf7Var.run();
                return;
            case 8:
                j1b j1bVar = (j1b) this.b;
                vd6 vd6Var = (vd6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                td6 td6Var = j1bVar.H;
                if (td6Var == null || j1bVar.I != vd6Var) {
                    return;
                }
                td6Var.a(clickableSpan);
                j1bVar.I = null;
                j1bVar.y.e(true);
                return;
            case 9:
                o6b o6bVar = (o6b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                String str9 = (String) this.d;
                long j2 = tL_starGiftUnique.gift_id;
                String str10 = tL_starGiftUnique.title;
                String r1 = o6bVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str11 = tL_starGiftUnique.slug;
                de deVar = new de(3, null, a.b);
                deVar.r(500L);
                TLMethod_payments_getUniqueStarGiftValueInfo tLMethod_payments_getUniqueStarGiftValueInfo = new TLMethod_payments_getUniqueStarGiftValueInfo();
                tLMethod_payments_getUniqueStarGiftValueInfo.slug = str11;
                ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_getUniqueStarGiftValueInfo, new nh7(o6bVar, deVar, document2, str9, str10, r1, j2));
                return;
            case 10:
                o6b o6bVar2 = (o6b) this.b;
                Long l = (Long) this.c;
                o6bVar2.c2(l.longValue(), new dv7((Object) o6bVar2, (Object) l, this.d, (byte) 11));
                return;
            case 11:
                o6b o6bVar3 = (o6b) this.b;
                r11 r11Var = (r11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                r11Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                o6bVar3.W1.setResellPrice(ik.j(0L, jk.a));
                n49 n49Var = o6bVar3.l3;
                if (n49Var != null) {
                    n49Var.run();
                }
                o6bVar3.j().Q(R.raw.contact_check, 36, wi6.a0(null, null, 2131749934, o6bVar3.r1())).j();
                return;
            case 12:
                o6b o6bVar4 = (o6b) this.b;
                r11 r11Var2 = (r11) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                r11Var2.c(false);
                o6bVar4.j().g0(tL_error3, false);
                return;
            case 13:
                o6b o6bVar5 = (o6b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                fc7 fc7Var2 = (fc7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                pk7.u1(o6bVar5.a).m4(messages_messages.users, false);
                pk7.u1(o6bVar5.a).f4(messages_messages.chats, false);
                o6bVar5.G2 = true;
                o6bVar5.F2 = false;
                if (o6bVar5.n3 != null && (message = fc7Var2.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                o6bVar5.l2(fc7Var2, null);
                return;
            case 14:
                Runnable runnable = (Runnable) this.b;
                r11 r11Var3 = (r11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                r11Var3.c(false);
                o6b.h2(twoStepVerificationActivity);
                return;
            case 15:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                j41 b0 = T != null ? j41.b0(T) : j41.Y();
                b41 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, wi6.M0(2131749788, null), runnable2) : b0.K(R.raw.contact_check, charSequence, wi6.M0(2131749788, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 16:
                ((o6b) this.b).K1((de) this.c, (fc7) this.d);
                return;
            case 17:
                TLObject tLObject4 = (TLObject) this.b;
                f fVar = (f) this.c;
                String str12 = (String) this.d;
                if (tLObject4 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject4).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str13 = tL_starGiftUnique3.title;
                        if (str13 != null) {
                            str12 = str13;
                        }
                        fVar.a(valueOf, str12);
                        return;
                    }
                }
                fVar.a(0L, str12);
                return;
            case 18:
                a9b a9bVar = (a9b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = a9bVar.v;
                boolean[] zArr2 = a9bVar.r;
                boolean[] zArr3 = a9bVar.t;
                ArrayList[] arrayListArr = a9bVar.q;
                int i16 = a9bVar.a;
                boolean z9 = !a9bVar.e;
                a9bVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                    boolean z10 = false;
                    pk7.u1(i16).m4(starsStatus.users, false);
                    pk7.u1(i16).f4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList11 = starsStatus.history;
                        int size2 = arrayList11.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList11.get(i17);
                            i17++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z10 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z10 = false;
                        }
                        j = 0;
                        int i18 = 0;
                        for (int i19 = 3; i18 < i19; i19 = 3) {
                            zArr2[i18] = !arrayListArr[i18].isEmpty() || zArr2[i18];
                            boolean[] zArr4 = a9bVar.u;
                            boolean z11 = (starsStatus.flags & 1) == 0;
                            zArr4[i18] = z11;
                            if (z11) {
                                zArr3[i18] = false;
                            }
                            a9bVar.s[i18] = zArr4[i18] ? null : starsStatus.next_offset;
                            i18++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(starsStatus.subscriptions);
                        a9bVar.x = false;
                        a9bVar.w = starsStatus.subscriptions_next_offset;
                        a9bVar.y = (starsStatus.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = a9bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j3 != starsAmount.amount) {
                        z9 = true;
                    }
                    a9bVar.f = starsAmount;
                    a9bVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                a9bVar.d = false;
                a9bVar.e = true;
                if (z9) {
                    xw7.f(i16).k(xw7.E3, new Object[0]);
                }
                if (z3) {
                    xw7.f(i16).k(xw7.F3, new Object[0]);
                }
                if (z2) {
                    xw7.f(i16).k(xw7.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 19:
                a9b a9bVar2 = (a9b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    a9bVar2.Q.remove(num);
                    a9bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 20:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                ry0[] ry0VarArr = (ry0[]) this.d;
                zArr5[0] = false;
                bm.x1(editTextBoldCursor);
                ry0VarArr[0].dismiss();
                return;
            case 21:
                ngb ngbVar = (ngb) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                Boolean bool = null;
                int i20 = 0;
                while (i20 < size3) {
                    Object obj = arrayList12.get(i20);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.K1;
                        String str14 = "webp";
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
                                    c = 3;
                                    file = new File(uri.getPath());
                                } catch (Exception e2) {
                                    e = e2;
                                    z5 = z7;
                                    i = i3;
                                    inputStream2 = inputStream;
                                    zf4.g(e, z5);
                                    if (inputStream2 != null) {
                                    }
                                    str14 = null;
                                    if (str14 == null) {
                                    }
                                    i20++;
                                    i3 = i;
                                    inputStream3 = null;
                                    z7 = true;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream3 = inputStream;
                                    if (inputStream3 == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream2 = new FileInputStream(file);
                                    boolean z12 = z7;
                                    bArr = new byte[12];
                                    if (inputStream2.read(bArr, i3, 12) != 12) {
                                        try {
                                            b2 = bArr[i3];
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i3;
                                        }
                                        if (b2 == -119) {
                                            i = i3;
                                            if (bArr[z12 ? 1 : 0] == 80) {
                                                try {
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    z5 = true;
                                                    zf4.g(e, z5);
                                                    if (inputStream2 != null) {
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            zf4.g(e, z5);
                                                            str14 = null;
                                                            if (str14 == null) {
                                                            }
                                                            i20++;
                                                            i3 = i;
                                                            inputStream3 = null;
                                                            z7 = true;
                                                        }
                                                    }
                                                    str14 = null;
                                                    if (str14 == null) {
                                                    }
                                                    i20++;
                                                    i3 = i;
                                                    inputStream3 = null;
                                                    z7 = true;
                                                }
                                                if (bArr[2] == 78 && bArr[c] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                    str14 = "png";
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        z6 = z12 ? 1 : 0;
                                                        zf4.g(e, z6);
                                                        if (str14 == null) {
                                                        }
                                                        i20++;
                                                        i3 = i;
                                                        inputStream3 = null;
                                                        z7 = true;
                                                    }
                                                    if (str14 == null) {
                                                        boolean equals = "tgs".equals(str14);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (ngbVar.I) {
                                                            return;
                                                        }
                                                        iia iiaVar = new iia();
                                                        iiaVar.e = equals;
                                                        String p2 = MediaController.p((equals ? 64 : 512) << 10, uri, str14);
                                                        iiaVar.a = p2;
                                                        if (p2 == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                iiaVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(p2, options);
                                                                int i21 = options.outWidth;
                                                                if ((i21 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i21 > 0 && i21 <= 512)) {
                                                                    iiaVar.d = "image/".concat(str14);
                                                                    iiaVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i20) instanceof String)) {
                                                                iiaVar.b = (String) arrayList13.get(i20);
                                                            } else {
                                                                iiaVar.b = "#️⃣";
                                                            }
                                                            arrayList14.add(iiaVar);
                                                            if (arrayList14.size() >= 200) {
                                                                bm.g3(new dra((Object) ngbVar, (Object) arrayList14, (Object) bool, (byte) 22));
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
                                            } catch (Exception e7) {
                                                zf4.g(e7, true);
                                            }
                                            str14 = "tgs";
                                        } else {
                                            String lowerCase4 = new String(bArr).toLowerCase();
                                            if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    z6 = true;
                                                    zf4.g(e, z6);
                                                    if (str14 == null) {
                                                    }
                                                    i20++;
                                                    i3 = i;
                                                    inputStream3 = null;
                                                    z7 = true;
                                                }
                                            }
                                        }
                                        if (str14 == null) {
                                        }
                                    } else {
                                        i = i3;
                                    }
                                    inputStream2.close();
                                    str14 = null;
                                    if (str14 == null) {
                                    }
                                }
                            } else {
                                c = 3;
                            }
                            bArr = new byte[12];
                            if (inputStream2.read(bArr, i3, 12) != 12) {
                            }
                            inputStream2.close();
                            str14 = null;
                            if (str14 == null) {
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
                            } catch (Exception e9) {
                                zf4.g(e9, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                        boolean z122 = z7;
                    } else {
                        i = i3;
                    }
                    i20++;
                    i3 = i;
                    inputStream3 = null;
                    z7 = true;
                }
                bm.g3(new dra((Object) ngbVar, (Object) arrayList14, (Object) bool, (byte) 22));
                return;
            case 22:
                ngb ngbVar2 = (ngb) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                ngbVar2.O1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    ngbVar2.dismiss();
                    return;
                }
                ngbVar2.j1.f();
                if (bool2.booleanValue()) {
                    ngbVar2.P1 = new HashMap();
                    int size4 = ngbVar2.O1.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        iia iiaVar2 = (iia) ngbVar2.O1.get(i22);
                        ngbVar2.P1.put(iiaVar2.a, iiaVar2);
                        uf4.I(ngbVar2.a).k0(false, 67108864, iiaVar2.a, true);
                    }
                }
                ngbVar2.P0();
                return;
            case 23:
                ngb ngbVar3 = (ngb) this.b;
                String str15 = (String) this.c;
                iia iiaVar3 = (iia) this.d;
                if (ngbVar3.I) {
                    return;
                }
                ngbVar3.P1.remove(str15);
                if ("application/x-tgsticker".equals(iiaVar3.d)) {
                    iiaVar3.c = true;
                    int indexOf = ngbVar3.O1.indexOf(iiaVar3);
                    if (indexOf >= 0) {
                        cj9 N = ngbVar3.i1.N(indexOf);
                        if (N != null) {
                            ((reb) N.a).setSticker(iiaVar3);
                        }
                    } else {
                        ngbVar3.j1.f();
                    }
                } else {
                    ngbVar3.I0(iiaVar3);
                }
                if (ngbVar3.P1.isEmpty()) {
                    ngbVar3.P0();
                    return;
                }
                return;
            case 24:
                ngb ngbVar4 = (ngb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar3 = ngbVar4.B1;
                TLRPC.StickerSet stickerSet = ngbVar4.I1.set;
                int i23 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error4 == null) {
                        if (ngbVar4.Z1) {
                            b41.g(eVar3, new hfb(ngbVar4.r1.getContext(), ngbVar4.I1, 1, 2, null, ngbVar4.H0), 1500).j();
                        }
                        if (tLObject6 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                            uz6.e0(ngbVar4.a).E1(eVar3, true, i23, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject6);
                        }
                    } else {
                        Toast.makeText(ngbVar4.getContext(), wi6.M0(2131751061, null), 0).show();
                    }
                } catch (Exception e10) {
                    zf4.g(e10, true);
                }
                uz6.e0(ngbVar4.a).d1(i23, false, true);
                return;
            case 25:
                ngb ngbVar5 = (ngb) this.b;
                String str16 = (String) this.c;
                TextView textView = (TextView) this.d;
                TLMethod_stickers_checkShortName tLMethod_stickers_checkShortName = new TLMethod_stickers_checkShortName();
                tLMethod_stickers_checkShortName.short_name = str16;
                ngbVar5.f2 = ConnectionsManager.getInstance(ngbVar5.a).sendRequest(tLMethod_stickers_checkShortName, new lc8((Object) ngbVar5, (Object) str16, (Object) textView, (byte) 27), 2);
                return;
            case 26:
                tgb tgbVar = (tgb) this.b;
                TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = (TLMethod_messages_searchStickerSets) this.c;
                TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
                String str17 = tLMethod_messages_searchStickerSets.q;
                ugb ugbVar = tgbVar.a;
                String str18 = ugbVar.S;
                ric ricVar = ugbVar.e;
                if (str17.equals(str18)) {
                    tgbVar.a();
                    ricVar.b.h.getProgressDrawable().e = false;
                    ugbVar.O = 0;
                    ricVar.b(true);
                    ugbVar.F.addAll(tL_messages_foundStickerSets.sets);
                    ugbVar.f();
                    return;
                }
                return;
            case 27:
                yhb yhbVar = (yhb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                int i24 = yhbVar.a;
                yhbVar.R = true;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    yhbVar.S = null;
                    xw7.f(i24).k(xw7.e3, new Object[0]);
                    return;
                } else if (!(tLObject7 instanceof TL_stories.canSendStoryCount)) {
                    yhbVar.m(tL_error5);
                    return;
                } else {
                    yhbVar.S = new uy(1, ((TL_stories.canSendStoryCount) tLObject7).count_remains, -1L);
                    xw7.f(i24).k(xw7.e3, new Object[0]);
                    return;
                }
            case 28:
                a();
                return;
            default:
                lhb lhbVar = (lhb) this.b;
                khb khbVar = (khb) this.c;
                rd rdVar = (rd) this.d;
                ArrayList arrayList16 = lhbVar.i;
                while (i3 < arrayList16.size()) {
                    fc7 fc7Var3 = (fc7) arrayList16.get(i3);
                    if (fc7Var3 != null && (storyItem = fc7Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = khbVar.media;
                        TLRPC.Document document4 = messageMedia2.document;
                        if (document4 != null) {
                            TLRPC.Document document5 = messageMedia.document;
                            if (document5 == null) {
                                continue;
                            } else if (document5.id == document4.id) {
                                rdVar.a((khb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            rdVar.a((khb) storyItem);
                            return;
                        }
                    }
                    i3++;
                }
                rdVar.a(null);
                return;
        }
    }

    public /* synthetic */ dra(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
