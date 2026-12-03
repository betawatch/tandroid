// default package

import android.net.Uri;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p2b(c3b c3bVar, boolean[] zArr, jic jicVar) {
        this.a = (byte) 0;
        this.b = zArr;
        this.c = jicVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0286 A[Catch: all -> 0x02b0, TryCatch #0 {all -> 0x02b0, blocks: (B:122:0x01cd, B:125:0x01dd, B:127:0x01fd, B:129:0x0207, B:131:0x0217, B:133:0x021d, B:136:0x026e, B:138:0x0286, B:139:0x028a, B:144:0x0241, B:146:0x0245), top: B:121:0x01cd }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri build;
        int i;
        Object[] objArr;
        Runnable runnable;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        long j;
        j94 j94Var;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        String str = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                jic jicVar = (jic) obj;
                if (!zArr[0]) {
                    jicVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 1:
                t2b t2bVar = (t2b) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = t2bVar.l;
                int i3 = t2bVar.a;
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    zg7.s1(i3).i4(tL_payments_savedStarGifts.users, false);
                    zg7.s1(i3).b4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList.size() && ((TL_stars.SavedStarGift) arrayList.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList.add(i4, savedStarGift);
                        es7.f(i3).k(es7.H3, Long.valueOf(t2bVar.b), t2bVar);
                        break;
                    }
                }
                break;
            case 2:
                new b41(((ky0[]) obj2)[0].E, (stb) obj).Q(R.raw.copy, 36, pf6.M0(2131744590, null)).k(false);
                break;
            case 3:
                w5b w5bVar = (w5b) obj2;
                w5bVar.J1 = true;
                w5bVar.z0(new y2b((a3b) obj, b2));
                ol.e3(new g5b(w5bVar, (byte) 1), 240L);
                break;
            case 4:
                c8b c8bVar = (c8b) obj;
                nz3 nz3Var = ((e8b) ((v59) obj2).b).e;
                nz3Var.getClass();
                pk5 pk5Var = (pk5) nz3Var.b;
                w2f.p(pk5Var.k);
                js5 js5Var = c8bVar.e;
                HashSet hashSet = pk5Var.h;
                hs5 listIterator = js5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    a8b a8bVar = (a8b) listIterator.next();
                    Object obj3 = a8bVar.a;
                    b8b b8bVar = a8bVar.c;
                    String str2 = a8bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        gs5 gs5Var = new gs5(i2);
                        gs5 gs5Var2 = new gs5(i2);
                        js5 js5Var2 = pk5Var.d;
                        ns5 ns5Var = b8bVar.c;
                        int size = js5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = js5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            ll5 ll5Var = (ll5) obj4;
                            Uri uri = (Uri) ll5Var.b.get(obj3);
                            String str3 = ll5Var.a.b;
                            uri.getClass();
                            if (ns5Var.containsKey(str3)) {
                                build = (Uri) ns5Var.get(str3);
                                build.getClass();
                            } else {
                                build = pk5.b(uri, b8bVar).build();
                            }
                            if (build != null) {
                                gs5Var.c(build);
                                gs5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        pk5.d(a8bVar, pk5Var.e, gs5Var, gs5Var2);
                        pk5.d(a8bVar, pk5Var.f, gs5Var, gs5Var2);
                        pk5.d(a8bVar, pk5Var.g, gs5Var, gs5Var2);
                        hashSet.add(str2);
                        if9 if9Var = pk5Var.b;
                        te9 f = gs5Var.f();
                        te9 f2 = gs5Var2.f();
                        HashMap hashMap = ((ld3) if9Var.b).d;
                        w2f.p(f.d == f2.d ? 1 : b5);
                        for (int i6 = b5; i6 < f.d; i6++) {
                            kd3 kd3Var = (kd3) hashMap.get(f2.get(i6));
                            kd3Var.getClass();
                            Uri uri2 = (Uri) f.get(i6);
                            kd3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = kd3Var.b;
                            jd3 jd3Var = (jd3) hashMap2.get(uri2);
                            if (jd3Var == null) {
                                hashMap2.put(uri2, new jd3(kd3Var.d, uri2, str2));
                            } else {
                                jd3Var.b.add(str2);
                            }
                            hashMap.put(uri2, kd3Var);
                        }
                        b3 = b5;
                        i2 = 4;
                    }
                }
                pk5Var.m = c8bVar.d;
                pk5Var.e(-9223372036854775807L);
                break;
            case 5:
                f9b f9bVar = (f9b) obj2;
                f9bVar.H = false;
                c9b[] c9bVarArr = (c9b[]) ((ArrayList) obj).toArray(new c9b[0]);
                f9bVar.I = c9bVarArr;
                if (c9bVarArr.length > 0) {
                    f9bVar.c0.setScaleX(0.3f);
                    f9bVar.c0.setScaleY(0.3f);
                    f9bVar.c0.setAlpha(0.0f);
                    f9bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                    break;
                }
                break;
            case 6:
                k9b k9bVar = (k9b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (k9bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k9bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        k9bVar.d(k9bVar.r, k9bVar.f, k9bVar.s);
                        break;
                    }
                }
                break;
            case 7:
                ((StickersActivity) obj2).r0((k9b) obj);
                break;
            case 8:
                es7 f3 = es7.f(ygc.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(es7.t3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 9:
                yw1 yw1Var = (yw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (yw1Var != null) {
                    yw1Var.a(Boolean.valueOf(tL_error == null));
                    break;
                }
                break;
            case 10:
                lbb lbbVar = (lbb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                nbb nbbVar = lbbVar.q;
                int i7 = lbbVar.c;
                ArrayList arrayList2 = lbbVar.i;
                lbbVar.I = 0;
                if (tLObject2 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject2;
                    zg7.s1(i7).i4(tL_foundStories.users, false);
                    zg7.s1(i7).b4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList3 = tL_foundStories.stories;
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList3.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = uh3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList2.size();
                        t87 t87Var = new t87(i7, tL_foundStory2.storyItem);
                        t87Var.r0(false);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(arrayList2.size()));
                        lbbVar.F.add(arrayList4);
                        arrayList2.add(t87Var);
                    }
                    lbbVar.J = Math.max(arrayList2.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        lbbVar.J = arrayList2.size();
                    }
                    if (arrayList2.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    lbbVar.H = str;
                    lbbVar.G = false;
                    ol.r(nbbVar);
                    ol.d3(nbbVar);
                    break;
                }
                break;
            case 11:
                mbb mbbVar = (mbb) obj2;
                ArrayList arrayList5 = mbbVar.h;
                arrayList5.clear();
                arrayList5.addAll((List) obj);
                mbbVar.d = true;
                mbbVar.e = false;
                mbbVar.d();
                es7.f(mbbVar.a).k(es7.k3, Long.valueOf(mbbVar.b), mbbVar);
                break;
            case 12:
                mbb mbbVar2 = (mbb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList6 = mbbVar2.g;
                ArrayList arrayList7 = mbbVar2.h;
                if (tLObject3 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject3;
                    ArrayList arrayList8 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList9 = tL_albums.albums;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList9.get(i9);
                        i9++;
                        arrayList8.add(rbb.a(tL_storyAlbum));
                    }
                    arrayList7.clear();
                    arrayList7.addAll(arrayList8);
                    arrayList6.clear();
                    arrayList6.addAll(arrayList8);
                    mbbVar2.f = true;
                    mbbVar2.e = false;
                    mbbVar2.f(true);
                    break;
                } else if (tLObject3 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    mbbVar2.f = true;
                    mbbVar2.e = false;
                    es7.f(mbbVar2.a).k(es7.k3, Long.valueOf(mbbVar2.b), mbbVar2);
                    break;
                }
                break;
            case 13:
                ((qic) obj).a((qbb) obj2);
                break;
            case 14:
                zg7.s1(((wbb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 15:
                wbb wbbVar = (wbb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                wdb wdbVar = wbbVar.c;
                wdbVar.w = true;
                xbb xbbVar = wbbVar.N;
                if (xbbVar.m(tL_error2)) {
                    wdbVar.x = null;
                } else {
                    wdbVar.x = tL_error2;
                }
                wbbVar.d = true;
                wbbVar.J = true;
                wbbVar.I = true;
                xbbVar.w.d(wdbVar);
                break;
            case 16:
                wbb wbbVar2 = (wbb) obj2;
                wbbVar2.c.c((File) obj);
                ol.d3(new ubb(wbbVar2, b3));
                break;
            case 17:
                icb icbVar = (icb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                pj7 pj7Var = icbVar.b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
                    long n = uh3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i10 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                qdb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
                                byteBufferValue.reuse();
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            objArr = true;
                        } else {
                            objArr = false;
                        }
                        queryFinalized.dispose();
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10).stepThis().dispose();
                        if (objArr != false) {
                            i = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            int intValue = queryFinalized2.next() ? queryFinalized2.intValue(1) : 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            icbVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i10, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    pj7Var.p(th, true);
                    return;
                }
            case 18:
                ((icb) obj2).j((ArrayList) obj);
                break;
            case 19:
                cbb cbbVar = (cbb) obj;
                pj7 pj7Var2 = ((icb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = pj7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    pj7Var2.p(e, true);
                }
                ol.d3(new p2b((Object) cbbVar, (Object) longSparseIntArray, (byte) 20));
                break;
            case 20:
                ((cbb) obj2).a((LongSparseIntArray) obj);
                break;
            case 21:
                ((icb) obj2).f((cbb) obj);
                break;
            case 22:
                ((cbb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
            case 23:
                Runnable runnable2 = (Runnable) obj;
                if (!((mw0) obj2).b) {
                    runnable2.run();
                    break;
                }
                break;
            case 24:
                mw0 mw0Var = (mw0) obj;
                ((Runnable[]) obj2)[0] = null;
                ((p2b) mw0Var.d).run();
                jcb jcbVar = (jcb) mw0Var.e;
                if (jcbVar != null) {
                    jcbVar.K();
                    break;
                }
                break;
            case 25:
                kcb kcbVar = (kcb) obj2;
                View view = (View) obj;
                kcbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                t51 t51Var = kcbVar.H;
                if (t51Var != null) {
                    t51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                kcbVar.N = false;
                kcbVar.e();
                break;
            case 26:
                zcb zcbVar = (zcb) obj2;
                oa6 oa6Var = (oa6) obj;
                oa6 oa6Var2 = zcbVar.a;
                if (oa6Var == oa6Var2 && oa6Var2 != null) {
                    CharacterStyle characterStyle = oa6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        adb adbVar = zcbVar.v;
                        ka6 ka6Var = zcbVar.c;
                        Objects.requireNonNull(ka6Var);
                        adbVar.L.H((URLSpan) characterStyle, adbVar, new ocb(ka6Var, 1 == true ? 1 : 0));
                        zcbVar.a = null;
                        break;
                    }
                }
                break;
            case 27:
                ldb ldbVar = (ldb) obj2;
                no3 no3Var = (no3) obj;
                if (no3Var != null) {
                    ldb.z = ldbVar.b;
                    ldb.A = no3Var;
                }
                if (!ldbVar.h) {
                    ldbVar.f = no3Var;
                    if (no3Var != null && (runnable = ldbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 28:
                wdb wdbVar2 = (wdb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                wdbVar2.e1 = 0;
                if (tLObject4 instanceof Vector) {
                    wdbVar2.V0 = new ArrayList();
                    Vector vector = (Vector) tLObject4;
                    for (int i11 = 0; i11 < vector.objects.size(); i11++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(i11);
                        TLRPC.Document document2 = stickerSetCovered.cover;
                        if (document2 == null && !stickerSetCovered.covers.isEmpty()) {
                            document2 = stickerSetCovered.covers.get(0);
                        }
                        if (document2 == null && (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered)) {
                            TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                            if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                                document2 = tL_stickerSetFullCovered.documents.get(0);
                            }
                        }
                        if (document2 != null) {
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            wdbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            default:
                meb mebVar = (meb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tLObject5 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject5;
                    zg7.s1(mebVar.a).i4(webpagepreview.users, false);
                    zg7.s1(mebVar.a).b4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            mebVar.X1 = webPage;
                            if (meb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = mebVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                mebVar.W1 = j;
                                mebVar.X1 = null;
                                mebVar.Y1 = j != 0;
                                j94Var = mebVar.O1;
                                if (j94Var != null) {
                                    j94Var.O(true);
                                    break;
                                }
                            } else {
                                mebVar.W1 = 0L;
                            }
                        } else {
                            mebVar.X1 = null;
                            mebVar.W1 = 0L;
                        }
                        j = 0;
                        mebVar.Y1 = j != 0;
                        j94Var = mebVar.O1;
                        if (j94Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                mebVar.Y1 = j != 0;
                j94Var = mebVar.O1;
                if (j94Var != null) {
                }
                break;
        }
    }

    public /* synthetic */ p2b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
