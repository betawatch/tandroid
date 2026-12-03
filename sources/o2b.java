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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o2b(b3b b3bVar, boolean[] zArr, iic iicVar) {
        this.a = (byte) 0;
        this.b = zArr;
        this.c = iicVar;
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
                iic iicVar = (iic) obj;
                if (!zArr[0]) {
                    iicVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 1:
                s2b s2bVar = (s2b) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = s2bVar.l;
                int i3 = s2bVar.a;
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    yg7.s1(i3).i4(tL_payments_savedStarGifts.users, false);
                    yg7.s1(i3).b4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList.size() && ((TL_stars.SavedStarGift) arrayList.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList.add(i4, savedStarGift);
                        ds7.f(i3).k(ds7.H3, Long.valueOf(s2bVar.b), s2bVar);
                        break;
                    }
                }
                break;
            case 2:
                new b41(((ky0[]) obj2)[0].E, (rtb) obj).Q(R.raw.copy, 36, of6.M0(2131744590, null)).k(false);
                break;
            case 3:
                v5b v5bVar = (v5b) obj2;
                v5bVar.J1 = true;
                v5bVar.z0(new x2b((z2b) obj, b2));
                ol.e3(new f5b(v5bVar, (byte) 1), 240L);
                break;
            case 4:
                b8b b8bVar = (b8b) obj;
                nz3 nz3Var = ((d8b) ((u59) obj2).b).e;
                nz3Var.getClass();
                ok5 ok5Var = (ok5) nz3Var.b;
                v2f.p(ok5Var.k);
                is5 is5Var = b8bVar.e;
                HashSet hashSet = ok5Var.h;
                gs5 listIterator = is5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    z7b z7bVar = (z7b) listIterator.next();
                    Object obj3 = z7bVar.a;
                    a8b a8bVar = z7bVar.c;
                    String str2 = z7bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        fs5 fs5Var = new fs5(i2);
                        fs5 fs5Var2 = new fs5(i2);
                        is5 is5Var2 = ok5Var.d;
                        ms5 ms5Var = a8bVar.c;
                        int size = is5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = is5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            kl5 kl5Var = (kl5) obj4;
                            Uri uri = (Uri) kl5Var.b.get(obj3);
                            String str3 = kl5Var.a.b;
                            uri.getClass();
                            if (ms5Var.containsKey(str3)) {
                                build = (Uri) ms5Var.get(str3);
                                build.getClass();
                            } else {
                                build = ok5.b(uri, a8bVar).build();
                            }
                            if (build != null) {
                                fs5Var.c(build);
                                fs5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        ok5.d(z7bVar, ok5Var.e, fs5Var, fs5Var2);
                        ok5.d(z7bVar, ok5Var.f, fs5Var, fs5Var2);
                        ok5.d(z7bVar, ok5Var.g, fs5Var, fs5Var2);
                        hashSet.add(str2);
                        hf9 hf9Var = ok5Var.b;
                        se9 f = fs5Var.f();
                        se9 f2 = fs5Var2.f();
                        HashMap hashMap = ((ld3) hf9Var.b).d;
                        v2f.p(f.d == f2.d ? 1 : b5);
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
                ok5Var.m = b8bVar.d;
                ok5Var.e(-9223372036854775807L);
                break;
            case 5:
                e9b e9bVar = (e9b) obj2;
                e9bVar.H = false;
                b9b[] b9bVarArr = (b9b[]) ((ArrayList) obj).toArray(new b9b[0]);
                e9bVar.I = b9bVarArr;
                if (b9bVarArr.length > 0) {
                    e9bVar.c0.setScaleX(0.3f);
                    e9bVar.c0.setScaleY(0.3f);
                    e9bVar.c0.setAlpha(0.0f);
                    e9bVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                    break;
                }
                break;
            case 6:
                j9b j9bVar = (j9b) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (j9bVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = j9bVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        j9bVar.d(j9bVar.r, j9bVar.f, j9bVar.s);
                        break;
                    }
                }
                break;
            case 7:
                ((StickersActivity) obj2).r0((j9b) obj);
                break;
            case 8:
                ds7 f3 = ds7.f(xgc.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(ds7.t3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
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
                kbb kbbVar = (kbb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                mbb mbbVar = kbbVar.q;
                int i7 = kbbVar.c;
                ArrayList arrayList2 = kbbVar.i;
                kbbVar.I = 0;
                if (tLObject2 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject2;
                    yg7.s1(i7).i4(tL_foundStories.users, false);
                    yg7.s1(i7).b4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList3 = tL_foundStories.stories;
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList3.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = uh3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList2.size();
                        s87 s87Var = new s87(i7, tL_foundStory2.storyItem);
                        s87Var.r0(false);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(arrayList2.size()));
                        kbbVar.F.add(arrayList4);
                        arrayList2.add(s87Var);
                    }
                    kbbVar.J = Math.max(arrayList2.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        kbbVar.J = arrayList2.size();
                    }
                    if (arrayList2.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    kbbVar.H = str;
                    kbbVar.G = false;
                    ol.r(mbbVar);
                    ol.d3(mbbVar);
                    break;
                }
                break;
            case 11:
                lbb lbbVar = (lbb) obj2;
                ArrayList arrayList5 = lbbVar.h;
                arrayList5.clear();
                arrayList5.addAll((List) obj);
                lbbVar.d = true;
                lbbVar.e = false;
                lbbVar.d();
                ds7.f(lbbVar.a).k(ds7.k3, Long.valueOf(lbbVar.b), lbbVar);
                break;
            case 12:
                lbb lbbVar2 = (lbb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                ArrayList arrayList6 = lbbVar2.g;
                ArrayList arrayList7 = lbbVar2.h;
                if (tLObject3 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject3;
                    ArrayList arrayList8 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList9 = tL_albums.albums;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList9.get(i9);
                        i9++;
                        arrayList8.add(qbb.a(tL_storyAlbum));
                    }
                    arrayList7.clear();
                    arrayList7.addAll(arrayList8);
                    arrayList6.clear();
                    arrayList6.addAll(arrayList8);
                    lbbVar2.f = true;
                    lbbVar2.e = false;
                    lbbVar2.f(true);
                    break;
                } else if (tLObject3 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    lbbVar2.f = true;
                    lbbVar2.e = false;
                    ds7.f(lbbVar2.a).k(ds7.k3, Long.valueOf(lbbVar2.b), lbbVar2);
                    break;
                }
                break;
            case 13:
                ((pic) obj).a((pbb) obj2);
                break;
            case 14:
                yg7.s1(((vbb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 15:
                vbb vbbVar = (vbb) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                vdb vdbVar = vbbVar.c;
                vdbVar.w = true;
                wbb wbbVar = vbbVar.N;
                if (wbbVar.m(tL_error2)) {
                    vdbVar.x = null;
                } else {
                    vdbVar.x = tL_error2;
                }
                vbbVar.d = true;
                vbbVar.J = true;
                vbbVar.I = true;
                wbbVar.w.d(vdbVar);
                break;
            case 16:
                vbb vbbVar2 = (vbb) obj2;
                vbbVar2.c.c((File) obj);
                ol.d3(new tbb(vbbVar2, b3));
                break;
            case 17:
                hcb hcbVar = (hcb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                oj7 oj7Var = hcbVar.b;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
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
                                pdb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            hcbVar.l(n, storyItem);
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
                    oj7Var.p(th, true);
                    return;
                }
            case 18:
                ((hcb) obj2).j((ArrayList) obj);
                break;
            case 19:
                bbb bbbVar = (bbb) obj;
                oj7 oj7Var2 = ((hcb) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = oj7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    oj7Var2.p(e, true);
                }
                ol.d3(new o2b((Object) bbbVar, (Object) longSparseIntArray, (byte) 20));
                break;
            case 20:
                ((bbb) obj2).a((LongSparseIntArray) obj);
                break;
            case 21:
                ((hcb) obj2).f((bbb) obj);
                break;
            case 22:
                ((bbb) obj2).a((TL_stories.TL_stories_allStories) obj);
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
                ((o2b) mw0Var.d).run();
                icb icbVar = (icb) mw0Var.e;
                if (icbVar != null) {
                    icbVar.K();
                    break;
                }
                break;
            case 25:
                jcb jcbVar = (jcb) obj2;
                View view = (View) obj;
                jcbVar.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                t51 t51Var = jcbVar.H;
                if (t51Var != null) {
                    t51Var.c(false);
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
                }
                jcbVar.N = false;
                jcbVar.e();
                break;
            case 26:
                ycb ycbVar = (ycb) obj2;
                na6 na6Var = (na6) obj;
                na6 na6Var2 = ycbVar.a;
                if (na6Var == na6Var2 && na6Var2 != null) {
                    CharacterStyle characterStyle = na6Var2.i;
                    if (characterStyle instanceof URLSpan) {
                        zcb zcbVar = ycbVar.v;
                        ja6 ja6Var = ycbVar.c;
                        Objects.requireNonNull(ja6Var);
                        zcbVar.L.H((URLSpan) characterStyle, zcbVar, new ncb(ja6Var, 1 == true ? 1 : 0));
                        ycbVar.a = null;
                        break;
                    }
                }
                break;
            case 27:
                kdb kdbVar = (kdb) obj2;
                no3 no3Var = (no3) obj;
                if (no3Var != null) {
                    kdb.z = kdbVar.b;
                    kdb.A = no3Var;
                }
                if (!kdbVar.h) {
                    kdbVar.f = no3Var;
                    if (no3Var != null && (runnable = kdbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 28:
                vdb vdbVar2 = (vdb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                vdbVar2.e1 = 0;
                if (tLObject4 instanceof Vector) {
                    vdbVar2.V0 = new ArrayList();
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
                            vdbVar2.V0.add(tL_inputDocument);
                        }
                    }
                    break;
                }
                break;
            default:
                leb lebVar = (leb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tLObject5 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject5;
                    yg7.s1(lebVar.a).i4(webpagepreview.users, false);
                    yg7.s1(lebVar.a).b4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage == null) {
                            TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                            lebVar.X1 = webPage;
                            if (leb.W0(webPage)) {
                                TLRPC.WebPage webPage2 = lebVar.X1;
                                j = webPage2 == null ? 0L : webPage2.id;
                                lebVar.W1 = j;
                                lebVar.X1 = null;
                                lebVar.Y1 = j != 0;
                                j94Var = lebVar.O1;
                                if (j94Var != null) {
                                    j94Var.O(true);
                                    break;
                                }
                            } else {
                                lebVar.W1 = 0L;
                            }
                        } else {
                            lebVar.X1 = null;
                            lebVar.W1 = 0L;
                        }
                        j = 0;
                        lebVar.Y1 = j != 0;
                        j94Var = lebVar.O1;
                        if (j94Var != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage == null) {
                }
                j = 0;
                lebVar.Y1 = j != 0;
                j94Var = lebVar.O1;
                if (j94Var != null) {
                }
                break;
        }
    }

    public /* synthetic */ o2b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
