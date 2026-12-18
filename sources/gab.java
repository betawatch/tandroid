// default package

import android.net.Uri;
import android.view.MotionEvent;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gab(afb afbVar, boolean[] zArr, rvc rvcVar) {
        this.a = (byte) 7;
        this.b = zArr;
        this.c = rvcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135 A[Catch: all -> 0x015f, TryCatch #2 {all -> 0x015f, blocks: (B:26:0x007c, B:29:0x008c, B:31:0x00ac, B:33:0x00b6, B:35:0x00c6, B:37:0x00cc, B:40:0x011d, B:42:0x0135, B:43:0x0139, B:48:0x00f0, B:50:0x00f4), top: B:25:0x007c }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        d51 b0;
        int i;
        int i2;
        ug7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        int i3;
        Object[] objArr;
        byte b = this.a;
        int i4 = 4;
        byte b2 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r6 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pcb pcbVar = (pcb) obj2;
                d51.b0((zw1) obj).L(R.raw.gift, on6.M0(2131744620, null), cm.V2(on6.a0(null, null, 2131744618, gl3.s(pcbVar.R1))), on6.M0(2131744619, null), new u8b(pcbVar, (byte) 0)).k(true);
                break;
            case 1:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                y40.w(on6.a0(null, null, 2131749350, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((pcb) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 2:
                ((pcb) obj2).H1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 3:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ee) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        b0 = d51.b0(S);
                        i = R.raw.error;
                        i2 = 2131743403;
                    } else {
                        b0 = d51.b0(S);
                        i = R.raw.fire_on;
                        i2 = 2131743402;
                    }
                    xv2.v(null, i2, b0, i, 36);
                    break;
                }
                break;
            case 4:
                ((pcb) obj2).r2((CharSequence) obj);
                break;
            case 5:
                ddb ddbVar = (ddb) obj2;
                zw1 zw1Var = (zw1) obj;
                ch0 ch0Var = ddbVar.b;
                if (ch0Var != null) {
                    try {
                        ch0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ddbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    ch0 ch0Var2 = ddbVar.b;
                    if (ch0Var2 instanceof bf2) {
                        messageObject = ((bf2) ch0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((ch0Var2 instanceof hn1) && (messageObject = ((hn1) ch0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    yeb yebVar = afb.v(messageObject.K1, false).B;
                    if (yebVar != null) {
                        yebVar.b();
                    }
                    TLRPC.ChatFull chatFull = zw1Var.v8;
                    ug7 ug7Var = messageObject;
                    whb whbVar = new whb(ddbVar.getContext(), zw1Var.getCurrentAccount(), zw1Var.a(), zw1Var, ug7Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, zw1Var.getResourceProvider());
                    ug7Var.f1();
                    ch0 ch0Var3 = ddbVar.b;
                    whbVar.O1 = zw1Var;
                    whbVar.P1 = ch0Var3;
                    whbVar.show();
                    break;
                }
                break;
            case 6:
                TLObject tLObject = (TLObject) obj2;
                nx9 nx9Var = (nx9) obj;
                if (tLObject instanceof TL_stars.StarGifts) {
                    nx9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    nx9Var.a(null);
                    break;
                }
            case 7:
                boolean[] zArr = (boolean[]) obj2;
                rvc rvcVar = (rvc) obj;
                if (!zArr[0]) {
                    rvcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 8:
                reb rebVar = (reb) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = rebVar.l;
                int i5 = rebVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    ep7.s1(i5).k4(tL_payments_savedStarGifts.users, false);
                    ep7.s1(i5).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i6 = 0;
                        while (i6 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i6)).pinned_to_top) {
                            i6++;
                        }
                        arrayList3.add(i6, savedStarGift);
                        v18.f(i5).k(v18.J3, Long.valueOf(rebVar.b), rebVar);
                        break;
                    }
                }
                break;
            case 9:
                new d51(((jz0[]) obj2)[0].H, (f6c) obj).Q(R.raw.copy, 36, on6.M0(2131744471, null)).k(false);
                break;
            case 10:
                whb whbVar2 = (whb) obj2;
                whbVar2.M1 = true;
                whbVar2.y0(new web((yeb) obj, b2));
                cm.g3(new ghb(whbVar2, (byte) 1), 240L);
                break;
            case 11:
                akb akbVar = (akb) obj;
                br4 br4Var = (br4) ((t16) ((pf9) obj2).b).f;
                br4Var.getClass();
                yr5 yr5Var = (yr5) br4Var.b;
                nif.q(yr5Var.k);
                uz5 uz5Var = akbVar.e;
                HashSet hashSet = yr5Var.h;
                xu4 listIterator = uz5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    yjb yjbVar = (yjb) listIterator.next();
                    Object obj3 = yjbVar.a;
                    zjb zjbVar = yjbVar.c;
                    String str2 = yjbVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        sz5 sz5Var = new sz5(i4);
                        sz5 sz5Var2 = new sz5(i4);
                        uz5 uz5Var2 = yr5Var.d;
                        yz5 yz5Var = zjbVar.c;
                        int size = uz5Var2.size();
                        int i7 = b3;
                        while (i7 < size) {
                            Object obj4 = uz5Var2.get(i7);
                            i7++;
                            byte b4 = b3;
                            us5 us5Var = (us5) obj4;
                            Uri uri = (Uri) us5Var.b.get(obj3);
                            String str3 = us5Var.a.b;
                            uri.getClass();
                            if (yz5Var.containsKey(str3)) {
                                build = (Uri) yz5Var.get(str3);
                                build.getClass();
                            } else {
                                build = yr5.b(uri, zjbVar).build();
                            }
                            if (build != null) {
                                sz5Var.c(build);
                                sz5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        yr5.d(yjbVar, yr5Var.e, sz5Var, sz5Var2);
                        yr5.d(yjbVar, yr5Var.f, sz5Var, sz5Var2);
                        yr5.d(yjbVar, yr5Var.g, sz5Var, sz5Var2);
                        hashSet.add(str2);
                        uu6 uu6Var = yr5Var.b;
                        hp9 g = sz5Var.g();
                        hp9 g2 = sz5Var2.g();
                        HashMap hashMap = ((dg3) uu6Var.a).d;
                        nif.q(g.d == g2.d ? 1 : b5);
                        for (int i8 = b5; i8 < g.d; i8++) {
                            cg3 cg3Var = (cg3) hashMap.get(g2.get(i8));
                            cg3Var.getClass();
                            Uri uri2 = (Uri) g.get(i8);
                            cg3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = cg3Var.b;
                            bg3 bg3Var = (bg3) hashMap2.get(uri2);
                            if (bg3Var == null) {
                                hashMap2.put(uri2, new bg3(cg3Var.d, uri2, str2));
                            } else {
                                bg3Var.b.add(str2);
                            }
                            hashMap.put(uri2, cg3Var);
                        }
                        b3 = b5;
                        i4 = 4;
                    }
                }
                yr5Var.m = akbVar.d;
                yr5Var.e(-9223372036854775807L);
                break;
            case 12:
                dlb dlbVar = (dlb) obj2;
                dlbVar.K = false;
                alb[] albVarArr = (alb[]) ((ArrayList) obj).toArray(new alb[0]);
                dlbVar.L = albVarArr;
                if (albVarArr.length > 0) {
                    dlbVar.f0.setScaleX(0.3f);
                    dlbVar.f0.setScaleY(0.3f);
                    dlbVar.f0.setAlpha(0.0f);
                    dlbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(i83.f).start();
                    break;
                }
                break;
            case 13:
                ilb ilbVar = (ilb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (ilbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ilbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        ilbVar.d(ilbVar.r, ilbVar.f, ilbVar.s);
                        break;
                    }
                }
                break;
            case 14:
                ((StickersActivity) obj2).y0((ilb) obj);
                break;
            case 15:
                v18 f = v18.f(ztc.w0);
                Boolean bool = Boolean.FALSE;
                f.m(v18.v3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 16:
                ay1 ay1Var = (ay1) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (ay1Var != null) {
                    ay1Var.a(Boolean.valueOf(tL_error2 == null));
                    break;
                }
                break;
            case 17:
                jnb jnbVar = (jnb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                lnb lnbVar = jnbVar.q;
                int i9 = jnbVar.c;
                ArrayList arrayList4 = jnbVar.i;
                jnbVar.I = 0;
                if (tLObject3 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject3;
                    ep7.s1(i9).k4(tL_foundStories.users, false);
                    ep7.s1(i9).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = tL_foundStories.stories;
                    int size2 = arrayList5.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i10);
                        i10++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = gl3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        ug7 ug7Var2 = new ug7(i9, tL_foundStory2.storyItem);
                        ug7Var2.r0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        jnbVar.F.add(arrayList6);
                        arrayList4.add(ug7Var2);
                    }
                    jnbVar.J = Math.max(arrayList4.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        jnbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    jnbVar.H = str;
                    jnbVar.G = false;
                    cm.r(lnbVar);
                    cm.f3(lnbVar);
                    break;
                }
                break;
            case 18:
                knb knbVar = (knb) obj2;
                ArrayList arrayList7 = knbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                knbVar.d = true;
                knbVar.e = false;
                knbVar.d();
                v18.f(knbVar.a).k(v18.m3, Long.valueOf(knbVar.b), knbVar);
                break;
            case 19:
                knb knbVar2 = (knb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = knbVar2.g;
                ArrayList arrayList9 = knbVar2.h;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject4;
                    ArrayList arrayList10 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = tL_albums.albums;
                    int size3 = arrayList11.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i11);
                        i11++;
                        arrayList10.add(pnb.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    knbVar2.f = true;
                    knbVar2.e = false;
                    knbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    knbVar2.f = true;
                    knbVar2.e = false;
                    v18.f(knbVar2.a).k(v18.m3, Long.valueOf(knbVar2.b), knbVar2);
                    break;
                }
                break;
            case 20:
                ((yvc) obj).a((onb) obj2);
                break;
            case 21:
                ep7.s1(((unb) obj2).Q.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 22:
                unb unbVar = (unb) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                aqb aqbVar = unbVar.c;
                aqbVar.w = true;
                vnb vnbVar = unbVar.Q;
                if (vnbVar.m(tL_error3)) {
                    aqbVar.x = null;
                } else {
                    aqbVar.x = tL_error3;
                }
                unbVar.d = true;
                unbVar.M = true;
                unbVar.L = true;
                vnbVar.w.d(aqbVar);
                break;
            case 23:
                unb unbVar2 = (unb) obj2;
                unbVar2.c.c((File) obj);
                cm.f3(new snb(unbVar2, b3));
                break;
            case 24:
                gob gobVar = (gob) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                sr7 sr7Var = gobVar.b;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                try {
                    long n = gl3.n(tL_updateStory.peer);
                    TL_stories.StoryItem storyItem = tL_updateStory.story;
                    int i12 = storyItem.id;
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + n + " AND story_id = " + i12, new Object[0]);
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                            if (byteBufferValue != null) {
                                upb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id = " + i12).stepThis().dispose();
                        if (objArr != false) {
                            i3 = -1;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                            int intValue = queryFinalized2.next() ? queryFinalized2.intValue(1) : 0;
                            queryFinalized2.dispose();
                            Locale locale2 = Locale.US;
                            sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i3) + " WHERE dialog_id = " + n).stepThis().dispose();
                            break;
                        }
                        i3 = 0;
                        SQLiteCursor queryFinalized22 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized22.next()) {
                        }
                        queryFinalized22.dispose();
                        Locale locale22 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i3) + " WHERE dialog_id = " + n).stepThis().dispose();
                    } else {
                        if (storyItem instanceof TL_stories.TL_storyItem) {
                            gobVar.l(n, storyItem);
                            Locale locale3 = Locale.US;
                            SQLiteCursor queryFinalized3 = sQLiteDatabase.queryFinalized("SELECT story_id FROM stories WHERE dialog_id = " + n + " AND story_id = " + i12, new Object[0]);
                            boolean next = queryFinalized3.next();
                            queryFinalized3.dispose();
                            if (!next) {
                                i3 = 1;
                                SQLiteCursor queryFinalized222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                                if (queryFinalized222.next()) {
                                }
                                queryFinalized222.dispose();
                                Locale locale222 = Locale.US;
                                sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i3) + " WHERE dialog_id = " + n).stepThis().dispose();
                            }
                        }
                        i3 = 0;
                        SQLiteCursor queryFinalized2222 = sQLiteDatabase.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + n, new Object[0]);
                        if (queryFinalized2222.next()) {
                        }
                        queryFinalized2222.dispose();
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE stories_counter SET count = " + (intValue + i3) + " WHERE dialog_id = " + n).stepThis().dispose();
                    }
                } catch (Throwable th) {
                    sr7Var.p(th, true);
                    return;
                }
            case 25:
                ((gob) obj2).j((ArrayList) obj);
                break;
            case 26:
                bnb bnbVar = (bnb) obj;
                sr7 sr7Var2 = ((gob) obj2).b;
                SQLiteDatabase sQLiteDatabase2 = sr7Var2.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized4 = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized4.next()) {
                        longSparseIntArray.put(queryFinalized4.longValue(0), queryFinalized4.intValue(1));
                    }
                } catch (Exception e) {
                    sr7Var2.p(e, true);
                }
                cm.f3(new gab((Object) bnbVar, (Object) longSparseIntArray, (byte) 27));
                break;
            case 27:
                ((bnb) obj2).a((LongSparseIntArray) obj);
                break;
            case 28:
                ((gob) obj2).f((bnb) obj);
                break;
            default:
                ((bnb) obj2).a((TL_stories.TL_stories_allStories) obj);
                break;
        }
    }

    public /* synthetic */ gab(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
