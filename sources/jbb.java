// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jbb(sgb sgbVar, boolean[] zArr, jhe jheVar) {
        this.a = (byte) 14;
        this.b = zArr;
        this.c = jheVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.AbstractCollection, java.util.List, t06] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29, types: [tq9] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r5v14, types: [tq9] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [int] */
    /* JADX WARN: Type inference failed for: r6v23 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String a0;
        TLRPC.Chat O0;
        vh7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b = this.a;
        int i = 4;
        byte b2 = 3;
        byte b3 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r11 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                geb gebVar = (geb) obj2;
                Long l = (Long) obj;
                String str2 = (l.longValue() >= 0 || (O0 = kq7.w1(gebVar.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                x51 j = gebVar.j();
                if (TextUtils.isEmpty(str2)) {
                    a0 = qo6.M0(2131749305, null);
                    z = true;
                } else {
                    z = true;
                    a0 = qo6.a0(null, null, 2131749306, str2);
                }
                q51 Q = j.Q(R.raw.contact_check, 36, an.X2(a0));
                Q.u = z;
                Q.j();
                break;
            case 1:
                b56 b56Var = (b56) obj;
                Runnable runnable = ((Runnable[]) obj2)[0];
                if (runnable != null) {
                    runnable.run();
                }
                b56Var.a(0L);
                break;
            case 2:
                geb gebVar2 = (geb) obj2;
                if (((sgb) obj).e) {
                    gebVar2.e2.setLoading(false);
                    gebVar2.k1();
                    break;
                } else {
                    q51 Q2 = gebVar2.j().Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 3:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    w71[] w71VarArr = (w71[]) spanned.getSpans(0, spanned.length(), w71.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (w71VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(w71VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - an.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 4:
                Boolean bool = Boolean.FALSE;
                ((kt2) obj2).a(bool);
                ((mn7) obj).a(bool);
                break;
            case 5:
                ((geb) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 6:
                kq7.w1(((geb) obj2).a).f4((TLRPC.Updates) ((TLObject) obj), false);
                break;
            case 7:
                geb gebVar3 = (geb) obj2;
                x51.b0((rx1) obj).L(R.raw.gift, qo6.M0(2131744549, null), an.X2(qo6.a0(null, null, 2131744547, dm3.s(gebVar3.R1))), qo6.M0(2131744548, null), new ybb(gebVar3, b2)).k(true);
                break;
            case 8:
                geb gebVar4 = (geb) obj2;
                ((boolean[]) obj)[0] = true;
                gebVar4.e2.setLoading(false);
                gebVar4.k1();
                break;
            case 9:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                w50.w(qo6.a0(null, null, 2131749307, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((geb) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 10:
                ((geb) obj2).v2((CharSequence) obj);
                break;
            case 11:
                ((geb) obj2).J1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 12:
                ueb uebVar = (ueb) obj2;
                rx1 rx1Var = (rx1) obj;
                ai0 ai0Var = uebVar.b;
                if (ai0Var != null) {
                    try {
                        ai0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    uebVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    ai0 ai0Var2 = uebVar.b;
                    if (ai0Var2 instanceof wf2) {
                        messageObject = ((wf2) ai0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((ai0Var2 instanceof zn1) && (messageObject = ((zn1) ai0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    qgb qgbVar = sgb.v(messageObject.K1, false).B;
                    if (qgbVar != null) {
                        qgbVar.b();
                    }
                    TLRPC.ChatFull chatFull = rx1Var.y8;
                    vh7 vh7Var = messageObject;
                    njb njbVar = new njb(uebVar.getContext(), rx1Var.getCurrentAccount(), rx1Var.a(), rx1Var, vh7Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, rx1Var.getResourceProvider());
                    vh7Var.i1();
                    ai0 ai0Var3 = uebVar.b;
                    njbVar.O1 = rx1Var;
                    njbVar.P1 = ai0Var3;
                    njbVar.show();
                    break;
                }
                break;
            case 13:
                TLObject tLObject = (TLObject) obj2;
                rx9 rx9Var = (rx9) obj;
                if (tLObject instanceof yoc) {
                    rx9Var.a((yoc) tLObject);
                    break;
                } else {
                    rx9Var.a(null);
                    break;
                }
            case 14:
                boolean[] zArr = (boolean[]) obj2;
                jhe jheVar = (jhe) obj;
                if (!zArr[0]) {
                    jheVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 15:
                jgb jgbVar = (jgb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = jgbVar.l;
                int i2 = jgbVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    kq7.w1(i2).q4(tL_payments_savedStarGifts.users, false);
                    kq7.w1(i2).j4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i3 = 0;
                        while (i3 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i3)).pinned_to_top) {
                            i3++;
                        }
                        arrayList3.add(i3, savedStarGift);
                        e38.f(i2).k(e38.M3, Long.valueOf(jgbVar.b), jgbVar);
                        break;
                    }
                }
                break;
            case 16:
                new x51(((d01[]) obj2)[0].H, (krd) obj).Q(R.raw.copy, 36, qo6.M0(2131744400, null)).k(false);
                break;
            case 17:
                njb njbVar2 = (njb) obj2;
                njbVar2.M1 = true;
                njbVar2.A0(new ogb((qgb) obj, b3));
                an.i3(new xib(njbVar2, (byte) 1), 240L);
                break;
            case 18:
                rlb rlbVar = (rlb) obj;
                zo4 zo4Var = (zo4) ((s26) ((qs8) obj2).b).f;
                zo4Var.getClass();
                ws5 ws5Var = (ws5) zo4Var.b;
                i4h.q(ws5Var.k);
                t06 t06Var = rlbVar.e;
                HashSet hashSet = ws5Var.h;
                vv4 listIterator = t06Var.listIterator(0);
                while (listIterator.hasNext()) {
                    plb plbVar = (plb) listIterator.next();
                    String str3 = plbVar.a;
                    qlb qlbVar = plbVar.c;
                    String str4 = plbVar.b;
                    if (hashSet.contains(str3) && !hashSet.contains(str4)) {
                        r06 r06Var = new r06(i);
                        r06 r06Var2 = new r06(i);
                        ?? r10 = ws5Var.d;
                        x06 x06Var = qlbVar.c;
                        int size = r10.size();
                        ?? r4 = r12;
                        while (r4 < size) {
                            Object obj3 = r10.get(r4);
                            int i4 = r4 + 1;
                            boolean z2 = r12;
                            st5 st5Var = (st5) obj3;
                            Uri uri = (Uri) st5Var.b.get(str3);
                            String str5 = st5Var.a.b;
                            uri.getClass();
                            if (x06Var.containsKey(str5)) {
                                build = (Uri) x06Var.get(str5);
                                build.getClass();
                            } else {
                                build = ws5.b(uri, qlbVar).build();
                            }
                            if (build != null) {
                                r06Var.c(build);
                                r06Var2.c(uri);
                            }
                            r12 = z2;
                            r4 = i4;
                        }
                        boolean z3 = r12;
                        ws5.d(plbVar, ws5Var.e, r06Var, r06Var2);
                        ws5.d(plbVar, ws5Var.f, r06Var, r06Var2);
                        ws5.d(plbVar, ws5Var.g, r06Var, r06Var2);
                        hashSet.add(str4);
                        mgf mgfVar = ws5Var.b;
                        ?? g = r06Var.g();
                        ?? g2 = r06Var2.g();
                        HashMap hashMap = ((zg3) mgfVar.b).d;
                        i4h.q(g.d == g2.d ? true : z3);
                        for (?? r6 = z3; r6 < g.d; r6++) {
                            yg3 yg3Var = (yg3) hashMap.get(g2.get(r6));
                            yg3Var.getClass();
                            Uri uri2 = (Uri) g.get(r6);
                            yg3Var.a.b.put(str4, uri2);
                            HashMap hashMap2 = yg3Var.b;
                            xg3 xg3Var = (xg3) hashMap2.get(uri2);
                            if (xg3Var == null) {
                                hashMap2.put(uri2, new xg3(yg3Var.d, uri2, str4));
                            } else {
                                xg3Var.b.add(str4);
                            }
                            hashMap.put(uri2, yg3Var);
                        }
                        r12 = z3;
                        i = 4;
                    }
                }
                ws5Var.m = rlbVar.d;
                ws5Var.e(-9223372036854775807L);
                break;
            case 19:
                umb umbVar = (umb) obj2;
                umbVar.K = false;
                rmb[] rmbVarArr = (rmb[]) ((ArrayList) obj).toArray(new rmb[0]);
                umbVar.L = rmbVarArr;
                if (rmbVarArr.length > 0) {
                    umbVar.f0.setScaleX(0.3f);
                    umbVar.f0.setScaleY(0.3f);
                    umbVar.f0.setAlpha(0.0f);
                    umbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(d93.f).start();
                    break;
                }
                break;
            case 20:
                zmb zmbVar = (zmb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (zmbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zmbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        zmbVar.d(zmbVar.r, zmbVar.f, zmbVar.s);
                        break;
                    }
                }
                break;
            case 21:
                ((StickersActivity) obj2).z0((zmb) obj);
                break;
            case 22:
                e38 f2 = e38.f(mfe.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(e38.y3, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                break;
            case 23:
                ry1 ry1Var = (ry1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (ry1Var != null) {
                    ry1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 24:
                apb apbVar = (apb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                cpb cpbVar = apbVar.q;
                int i5 = apbVar.c;
                ArrayList arrayList4 = apbVar.i;
                apbVar.I = 0;
                if (tLObject3 instanceof zpc) {
                    zpc zpcVar = (zpc) tLObject3;
                    kq7.w1(i5).q4(zpcVar.users, false);
                    kq7.w1(i5).j4(zpcVar.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = zpcVar.stories;
                    int size2 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i6);
                        i6++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = dm3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        vh7 vh7Var2 = new vh7(i5, tL_foundStory2.storyItem);
                        vh7Var2.s0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        apbVar.F.add(arrayList6);
                        arrayList4.add(vh7Var2);
                    }
                    apbVar.J = Math.max(arrayList4.size(), zpcVar.count);
                    if (zpcVar.stories.isEmpty()) {
                        apbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < zpcVar.count && !zpcVar.stories.isEmpty()) {
                        str = zpcVar.next_offset;
                    }
                    apbVar.H = str;
                    apbVar.G = false;
                    an.r(cpbVar);
                    an.h3(cpbVar);
                    break;
                }
                break;
            case 25:
                bpb bpbVar = (bpb) obj2;
                ArrayList arrayList7 = bpbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                bpbVar.d = true;
                bpbVar.e = false;
                bpbVar.d();
                e38.f(bpbVar.a).k(e38.p3, Long.valueOf(bpbVar.b), bpbVar);
                break;
            case 26:
                bpb bpbVar2 = (bpb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = bpbVar2.g;
                ArrayList arrayList9 = bpbVar2.h;
                if (tLObject4 instanceof wpc) {
                    wpc wpcVar = (wpc) tLObject4;
                    ArrayList arrayList10 = new ArrayList(wpcVar.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = wpcVar.albums;
                    int size3 = arrayList11.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i7);
                        i7++;
                        arrayList10.add(gpb.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    bpbVar2.f = true;
                    bpbVar2.e = false;
                    bpbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof xpc) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    bpbVar2.f = true;
                    bpbVar2.e = false;
                    e38.f(bpbVar2.a).k(e38.p3, Long.valueOf(bpbVar2.b), bpbVar2);
                    break;
                }
                break;
            case 27:
                ((qhe) obj).a((fpb) obj2);
                break;
            case 28:
                kq7.w1(((mpb) obj2).Q.a).S1().b0((jfc) obj);
                break;
            default:
                mpb mpbVar = (mpb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                urb urbVar = mpbVar.c;
                urbVar.w = true;
                npb npbVar = mpbVar.Q;
                if (npbVar.m(tL_error2)) {
                    urbVar.x = null;
                } else {
                    urbVar.x = tL_error2;
                }
                mpbVar.d = true;
                mpbVar.M = true;
                mpbVar.L = true;
                npbVar.w.d(urbVar);
                break;
        }
    }

    public /* synthetic */ jbb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
