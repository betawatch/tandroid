// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uab(tfb tfbVar, boolean[] zArr, xfe xfeVar) {
        this.a = (byte) 11;
        this.b = zArr;
        this.c = xfeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        hh7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b = this.a;
        int i = 4;
        byte b2 = 3;
        byte b3 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r9 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TextView textView = (TextView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    v71[] v71VarArr = (v71[]) spanned.getSpans(0, spanned.length(), v71.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (v71VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(v71VarArr[0]) - 1);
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
            case 1:
                Boolean bool = Boolean.FALSE;
                ((jt2) obj2).a(bool);
                ((xm7) obj).a(bool);
                break;
            case 2:
                ((hdb) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 3:
                wp7.w1(((hdb) obj2).a).f4((TLRPC.Updates) ((TLObject) obj), false);
                break;
            case 4:
                hdb hdbVar = (hdb) obj2;
                w51.b0((qx1) obj).L(R.raw.gift, oo6.M0(2131744549, null), an.X2(oo6.a0(null, null, 2131744547, cm3.s(hdbVar.R1))), oo6.M0(2131744548, null), new zab(hdbVar, b2)).k(true);
                break;
            case 5:
                hdb hdbVar2 = (hdb) obj2;
                ((boolean[]) obj)[0] = true;
                hdbVar2.e2.setLoading(false);
                hdbVar2.k1();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                w50.w(oo6.a0(null, null, 2131749307, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((hdb) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 7:
                ((hdb) obj2).v2((CharSequence) obj);
                break;
            case 8:
                ((hdb) obj2).J1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 9:
                vdb vdbVar = (vdb) obj2;
                qx1 qx1Var = (qx1) obj;
                ai0 ai0Var = vdbVar.b;
                if (ai0Var != null) {
                    try {
                        ai0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    vdbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    ai0 ai0Var2 = vdbVar.b;
                    if (ai0Var2 instanceof vf2) {
                        messageObject = ((vf2) ai0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((ai0Var2 instanceof yn1) && (messageObject = ((yn1) ai0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    rfb rfbVar = tfb.v(messageObject.K1, false).B;
                    if (rfbVar != null) {
                        rfbVar.b();
                    }
                    TLRPC.ChatFull chatFull = qx1Var.y8;
                    hh7 hh7Var = messageObject;
                    oib oibVar = new oib(vdbVar.getContext(), qx1Var.getCurrentAccount(), qx1Var.a(), qx1Var, hh7Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, qx1Var.getResourceProvider());
                    hh7Var.i1();
                    ai0 ai0Var3 = vdbVar.b;
                    oibVar.O1 = qx1Var;
                    oibVar.P1 = ai0Var3;
                    oibVar.show();
                    break;
                }
                break;
            case 10:
                TLObject tLObject = (TLObject) obj2;
                sw9 sw9Var = (sw9) obj;
                if (tLObject instanceof qnc) {
                    sw9Var.a((qnc) tLObject);
                    break;
                } else {
                    sw9Var.a(null);
                    break;
                }
            case 11:
                boolean[] zArr = (boolean[]) obj2;
                xfe xfeVar = (xfe) obj;
                if (!zArr[0]) {
                    xfeVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 12:
                kfb kfbVar = (kfb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = kfbVar.l;
                int i2 = kfbVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    wp7.w1(i2).q4(tL_payments_savedStarGifts.users, false);
                    wp7.w1(i2).j4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i3 = 0;
                        while (i3 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i3)).pinned_to_top) {
                            i3++;
                        }
                        arrayList3.add(i3, savedStarGift);
                        q28.f(i2).k(q28.M3, Long.valueOf(kfbVar.b), kfbVar);
                        break;
                    }
                }
                break;
            case 13:
                new w51(((d01[]) obj2)[0].H, (bqd) obj).Q(R.raw.copy, 36, oo6.M0(2131744400, null)).k(false);
                break;
            case 14:
                oib oibVar2 = (oib) obj2;
                oibVar2.M1 = true;
                oibVar2.A0(new pfb((rfb) obj, b3));
                an.i3(new yhb(oibVar2, (byte) 1), 240L);
                break;
            case 15:
                skb skbVar = (skb) obj;
                yo4 yo4Var = (yo4) ((q26) ((qr8) obj2).b).f;
                yo4Var.getClass();
                us5 us5Var = (us5) yo4Var.b;
                v2h.q(us5Var.k);
                r06 r06Var = skbVar.e;
                HashSet hashSet = us5Var.h;
                uv4 listIterator = r06Var.listIterator(0);
                while (listIterator.hasNext()) {
                    qkb qkbVar = (qkb) listIterator.next();
                    Object obj3 = qkbVar.a;
                    rkb rkbVar = qkbVar.c;
                    String str2 = qkbVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        p06 p06Var = new p06(i);
                        p06 p06Var2 = new p06(i);
                        r06 r06Var2 = us5Var.d;
                        v06 v06Var = rkbVar.c;
                        int size = r06Var2.size();
                        int i4 = b4;
                        while (i4 < size) {
                            Object obj4 = r06Var2.get(i4);
                            i4++;
                            byte b5 = b4;
                            qt5 qt5Var = (qt5) obj4;
                            Uri uri = (Uri) qt5Var.b.get(obj3);
                            String str3 = qt5Var.a.b;
                            uri.getClass();
                            if (v06Var.containsKey(str3)) {
                                build = (Uri) v06Var.get(str3);
                                build.getClass();
                            } else {
                                build = us5.b(uri, rkbVar).build();
                            }
                            if (build != null) {
                                p06Var.c(build);
                                p06Var2.c(uri);
                            }
                            b4 = b5;
                        }
                        byte b6 = b4;
                        us5.d(qkbVar, us5Var.e, p06Var, p06Var2);
                        us5.d(qkbVar, us5Var.f, p06Var, p06Var2);
                        us5.d(qkbVar, us5Var.g, p06Var, p06Var2);
                        hashSet.add(str2);
                        xef xefVar = us5Var.b;
                        up9 g = p06Var.g();
                        up9 g2 = p06Var2.g();
                        HashMap hashMap = ((yg3) xefVar.b).d;
                        v2h.q(g.d == g2.d ? 1 : b6);
                        for (int i5 = b6; i5 < g.d; i5++) {
                            xg3 xg3Var = (xg3) hashMap.get(g2.get(i5));
                            xg3Var.getClass();
                            Uri uri2 = (Uri) g.get(i5);
                            xg3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = xg3Var.b;
                            wg3 wg3Var = (wg3) hashMap2.get(uri2);
                            if (wg3Var == null) {
                                hashMap2.put(uri2, new wg3(xg3Var.d, uri2, str2));
                            } else {
                                wg3Var.b.add(str2);
                            }
                            hashMap.put(uri2, xg3Var);
                        }
                        b4 = b6;
                        i = 4;
                    }
                }
                us5Var.m = skbVar.d;
                us5Var.e(-9223372036854775807L);
                break;
            case 16:
                vlb vlbVar = (vlb) obj2;
                vlbVar.K = false;
                slb[] slbVarArr = (slb[]) ((ArrayList) obj).toArray(new slb[0]);
                vlbVar.L = slbVarArr;
                if (slbVarArr.length > 0) {
                    vlbVar.f0.setScaleX(0.3f);
                    vlbVar.f0.setScaleY(0.3f);
                    vlbVar.f0.setAlpha(0.0f);
                    vlbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(c93.f).start();
                    break;
                }
                break;
            case 17:
                amb ambVar = (amb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (ambVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ambVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        ambVar.d(ambVar.r, ambVar.f, ambVar.s);
                        break;
                    }
                }
                break;
            case 18:
                ((StickersActivity) obj2).z0((amb) obj);
                break;
            case 19:
                q28 f2 = q28.f(aee.w0);
                Boolean bool2 = Boolean.FALSE;
                f2.m(q28.y3, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                break;
            case 20:
                qy1 qy1Var = (qy1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (qy1Var != null) {
                    qy1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 21:
                bob bobVar = (bob) obj2;
                TLObject tLObject3 = (TLObject) obj;
                dob dobVar = bobVar.q;
                int i6 = bobVar.c;
                ArrayList arrayList4 = bobVar.i;
                bobVar.I = 0;
                if (tLObject3 instanceof roc) {
                    roc rocVar = (roc) tLObject3;
                    wp7.w1(i6).q4(rocVar.users, false);
                    wp7.w1(i6).j4(rocVar.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = rocVar.stories;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i7);
                        i7++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = cm3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        hh7 hh7Var2 = new hh7(i6, tL_foundStory2.storyItem);
                        hh7Var2.s0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        bobVar.F.add(arrayList6);
                        arrayList4.add(hh7Var2);
                    }
                    bobVar.J = Math.max(arrayList4.size(), rocVar.count);
                    if (rocVar.stories.isEmpty()) {
                        bobVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < rocVar.count && !rocVar.stories.isEmpty()) {
                        str = rocVar.next_offset;
                    }
                    bobVar.H = str;
                    bobVar.G = false;
                    an.r(dobVar);
                    an.h3(dobVar);
                    break;
                }
                break;
            case 22:
                cob cobVar = (cob) obj2;
                ArrayList arrayList7 = cobVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                cobVar.d = true;
                cobVar.e = false;
                cobVar.d();
                q28.f(cobVar.a).k(q28.p3, Long.valueOf(cobVar.b), cobVar);
                break;
            case 23:
                cob cobVar2 = (cob) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = cobVar2.g;
                ArrayList arrayList9 = cobVar2.h;
                if (tLObject4 instanceof ooc) {
                    ooc oocVar = (ooc) tLObject4;
                    ArrayList arrayList10 = new ArrayList(oocVar.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = oocVar.albums;
                    int size3 = arrayList11.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i8);
                        i8++;
                        arrayList10.add(hob.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    cobVar2.f = true;
                    cobVar2.e = false;
                    cobVar2.g(true);
                    break;
                } else if (tLObject4 instanceof poc) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    cobVar2.f = true;
                    cobVar2.e = false;
                    q28.f(cobVar2.a).k(q28.p3, Long.valueOf(cobVar2.b), cobVar2);
                    break;
                }
                break;
            case 24:
                ((ege) obj).a((gob) obj2);
                break;
            case 25:
                wp7.w1(((mob) obj2).Q.a).S1().b0((bec) obj);
                break;
            case 26:
                mob mobVar = (mob) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                vqb vqbVar = mobVar.c;
                vqbVar.w = true;
                nob nobVar = mobVar.Q;
                if (nobVar.m(tL_error2)) {
                    vqbVar.x = null;
                } else {
                    vqbVar.x = tL_error2;
                }
                mobVar.d = true;
                mobVar.M = true;
                mobVar.L = true;
                nobVar.w.d(vqbVar);
                break;
            case 27:
                mob mobVar2 = (mob) obj2;
                mobVar2.c.c((File) obj);
                an.h3(new kob(mobVar2, b4));
                break;
            case 28:
                ((zob) obj2).j((ArrayList) obj);
                break;
            default:
                snb snbVar = (snb) obj;
                ms7 ms7Var = ((zob) obj2).b;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    ms7Var.p(e, true);
                }
                an.h3(new yob(snbVar, longSparseIntArray, b4));
                break;
        }
    }

    public /* synthetic */ uab(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
