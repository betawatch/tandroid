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
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pza(o4b o4bVar, boolean[] zArr, yjc yjcVar) {
        this.a = (byte) 11;
        this.b = zArr;
        this.c = yjcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ea A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:8:0x0031, B:11:0x0041, B:13:0x0061, B:15:0x006b, B:17:0x007b, B:19:0x0081, B:22:0x00d2, B:24:0x00ea, B:25:0x00ee, B:30:0x00a5, B:32:0x00a9), top: B:7:0x0031 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        e97 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        int i;
        Object[] objArr;
        byte b = this.a;
        int i2 = 4;
        byte b2 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        r7 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                d2b d2bVar = (d2b) obj2;
                if (((o4b) obj).e) {
                    d2bVar.b2.setLoading(false);
                    d2bVar.g1();
                    break;
                } else {
                    u31 Q = d2bVar.j().Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, "NO_BALANCE"));
                    Q.u = true;
                    Q.j();
                    break;
                }
            case 1:
                ((d2b) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 2:
                kh7.s1(((d2b) obj2).a).Z3((TLRPC.Updates) ((TLObject) obj), false);
                break;
            case 3:
                d2b d2bVar2 = (d2b) obj2;
                c41.b0((bw1) obj).L(R.raw.gift, ag6.M0(2131744694, null), pl.U2(ag6.a0(null, null, 2131744692, uh3.s(d2bVar2.O1))), ag6.M0(2131744693, null), new pya(d2bVar2, (byte) 10)).k(true);
                break;
            case 4:
                d2b d2bVar3 = (d2b) obj2;
                ((boolean[]) obj)[0] = true;
                d2bVar3.b2.setLoading(false);
                d2bVar3.g1();
                break;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                a10.v(ag6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((d2b) obj2).j(), R.raw.ic_delete, 36);
                break;
            case 6:
                ((d2b) obj2).o2((CharSequence) obj);
                break;
            case 7:
                ((d2b) obj2).E1((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((qd) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        zt2.u(null, 2131743477, c41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        zt2.u(null, 2131743476, c41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 9:
                r2b r2bVar = (r2b) obj2;
                bw1 bw1Var = (bw1) obj;
                hg0 hg0Var = r2bVar.b;
                if (hg0Var != null) {
                    try {
                        hg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    r2bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    hg0 hg0Var2 = r2bVar.b;
                    if (hg0Var2 instanceof ld2) {
                        messageObject = ((ld2) hg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((hg0Var2 instanceof em1) && (messageObject = ((em1) hg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList2 = arrayList;
                    m4b m4bVar = o4b.v(messageObject.K1, false).B;
                    if (m4bVar != null) {
                        m4bVar.b();
                    }
                    TLRPC.ChatFull chatFull = bw1Var.s8;
                    e97 e97Var = messageObject;
                    k7b k7bVar = new k7b(r2bVar.getContext(), bw1Var.getCurrentAccount(), bw1Var.a(), bw1Var, e97Var, arrayList2, chatFull == null || chatFull.paid_reactions_available, false, 0L, bw1Var.getResourceProvider());
                    e97Var.f1();
                    hg0 hg0Var3 = r2bVar.b;
                    k7bVar.L1 = bw1Var;
                    k7bVar.M1 = hg0Var3;
                    k7bVar.show();
                    break;
                }
                break;
            case 10:
                TLObject tLObject = (TLObject) obj2;
                pw9 pw9Var = (pw9) obj;
                if (tLObject instanceof TL_stars.StarGifts) {
                    pw9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    pw9Var.a(null);
                    break;
                }
            case 11:
                boolean[] zArr = (boolean[]) obj2;
                yjc yjcVar = (yjc) obj;
                if (!zArr[0]) {
                    yjcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 12:
                f4b f4bVar = (f4b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = f4bVar.l;
                int i3 = f4bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    kh7.s1(i3).k4(tL_payments_savedStarGifts.users, false);
                    kh7.s1(i3).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList3.size() && ((TL_stars.SavedStarGift) arrayList3.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList3.add(i4, savedStarGift);
                        rt7.f(i3).k(rt7.J3, Long.valueOf(f4bVar.b), f4bVar);
                        break;
                    }
                }
                break;
            case 13:
                new c41(((ly0[]) obj2)[0].E, (hvb) obj).Q(R.raw.copy, 36, ag6.M0(2131744545, null)).k(false);
                break;
            case 14:
                k7b k7bVar2 = (k7b) obj2;
                k7bVar2.J1 = true;
                k7bVar2.z0(new k4b((m4b) obj, b2));
                pl.f3(new u6b(k7bVar2, (byte) 1), 240L);
                break;
            case 15:
                p9b p9bVar = (p9b) obj;
                or3 or3Var = ((r9b) ((ct8) obj2).b).e;
                or3Var.getClass();
                xk5 xk5Var = (xk5) or3Var.a;
                q4f.p(xk5Var.k);
                rs5 rs5Var = p9bVar.e;
                HashSet hashSet = xk5Var.h;
                ps5 listIterator = rs5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    n9b n9bVar = (n9b) listIterator.next();
                    Object obj3 = n9bVar.a;
                    o9b o9bVar = n9bVar.c;
                    String str2 = n9bVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        os5 os5Var = new os5(i2);
                        os5 os5Var2 = new os5(i2);
                        rs5 rs5Var2 = xk5Var.d;
                        vs5 vs5Var = o9bVar.c;
                        int size = rs5Var2.size();
                        int i5 = b3;
                        while (i5 < size) {
                            Object obj4 = rs5Var2.get(i5);
                            i5++;
                            byte b4 = b3;
                            tl5 tl5Var = (tl5) obj4;
                            Uri uri = (Uri) tl5Var.b.get(obj3);
                            String str3 = tl5Var.a.b;
                            uri.getClass();
                            if (vs5Var.containsKey(str3)) {
                                build = (Uri) vs5Var.get(str3);
                                build.getClass();
                            } else {
                                build = xk5.b(uri, o9bVar).build();
                            }
                            if (build != null) {
                                os5Var.c(build);
                                os5Var2.c(uri);
                            }
                            b3 = b4;
                        }
                        byte b5 = b3;
                        xk5.d(n9bVar, xk5Var.e, os5Var, os5Var2);
                        xk5.d(n9bVar, xk5Var.f, os5Var, os5Var2);
                        xk5.d(n9bVar, xk5Var.g, os5Var, os5Var2);
                        hashSet.add(str2);
                        ng9 ng9Var = xk5Var.b;
                        yf9 f = os5Var.f();
                        yf9 f2 = os5Var2.f();
                        HashMap hashMap = ((ld3) ng9Var.b).d;
                        q4f.p(f.d == f2.d ? 1 : b5);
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
                xk5Var.m = p9bVar.d;
                xk5Var.e(-9223372036854775807L);
                break;
            case 16:
                sab sabVar = (sab) obj2;
                sabVar.H = false;
                pab[] pabVarArr = (pab[]) ((ArrayList) obj).toArray(new pab[0]);
                sabVar.I = pabVarArr;
                if (pabVarArr.length > 0) {
                    sabVar.c0.setScaleX(0.3f);
                    sabVar.c0.setScaleY(0.3f);
                    sabVar.c0.setAlpha(0.0f);
                    sabVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                    break;
                }
                break;
            case 17:
                xab xabVar = (xab) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (xabVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = xabVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        xabVar.d(xabVar.r, xabVar.f, xabVar.s);
                        break;
                    }
                }
                break;
            case 18:
                ((StickersActivity) obj2).r0((xab) obj);
                break;
            case 19:
                rt7 f3 = rt7.f(nic.t0);
                Boolean bool = Boolean.FALSE;
                f3.m(rt7.v3, bool, (TLObject) obj2, (TLRPC.Document) obj, null, bool);
                break;
            case 20:
                yw1 yw1Var = (yw1) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (yw1Var != null) {
                    yw1Var.a(Boolean.valueOf(tL_error2 == null));
                    break;
                }
                break;
            case 21:
                adb adbVar = (adb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                cdb cdbVar = adbVar.q;
                int i7 = adbVar.c;
                ArrayList arrayList4 = adbVar.i;
                adbVar.I = 0;
                if (tLObject3 instanceof TL_stories.TL_foundStories) {
                    TL_stories.TL_foundStories tL_foundStories = (TL_stories.TL_foundStories) tLObject3;
                    kh7.s1(i7).k4(tL_foundStories.users, false);
                    kh7.s1(i7).d4(tL_foundStories.chats, false);
                    ArrayList<TL_stories.TL_foundStory> arrayList5 = tL_foundStories.stories;
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TL_stories.TL_foundStory tL_foundStory = arrayList5.get(i8);
                        i8++;
                        TL_stories.TL_foundStory tL_foundStory2 = tL_foundStory;
                        tL_foundStory2.storyItem.dialogId = uh3.n(tL_foundStory2.peer);
                        tL_foundStory2.storyItem.messageId = arrayList4.size();
                        e97 e97Var2 = new e97(i7, tL_foundStory2.storyItem);
                        e97Var2.r0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        adbVar.F.add(arrayList6);
                        arrayList4.add(e97Var2);
                    }
                    adbVar.J = Math.max(arrayList4.size(), tL_foundStories.count);
                    if (tL_foundStories.stories.isEmpty()) {
                        adbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < tL_foundStories.count && !tL_foundStories.stories.isEmpty()) {
                        str = tL_foundStories.next_offset;
                    }
                    adbVar.H = str;
                    adbVar.G = false;
                    pl.r(cdbVar);
                    pl.e3(cdbVar);
                    break;
                }
                break;
            case 22:
                bdb bdbVar = (bdb) obj2;
                ArrayList arrayList7 = bdbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                bdbVar.d = true;
                bdbVar.e = false;
                bdbVar.d();
                rt7.f(bdbVar.a).k(rt7.m3, Long.valueOf(bdbVar.b), bdbVar);
                break;
            case 23:
                bdb bdbVar2 = (bdb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = bdbVar2.g;
                ArrayList arrayList9 = bdbVar2.h;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    TL_stories.TL_albums tL_albums = (TL_stories.TL_albums) tLObject4;
                    ArrayList arrayList10 = new ArrayList(tL_albums.albums.size());
                    ArrayList<TL_stories.TL_storyAlbum> arrayList11 = tL_albums.albums;
                    int size3 = arrayList11.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList11.get(i9);
                        i9++;
                        arrayList10.add(gdb.a(tL_storyAlbum));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    bdbVar2.f = true;
                    bdbVar2.e = false;
                    bdbVar2.g(true);
                    break;
                } else if (tLObject4 instanceof TL_stories.TL_albumsNotModified) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    bdbVar2.f = true;
                    bdbVar2.e = false;
                    rt7.f(bdbVar2.a).k(rt7.m3, Long.valueOf(bdbVar2.b), bdbVar2);
                    break;
                }
                break;
            case 24:
                ((fkc) obj).a((fdb) obj2);
                break;
            case 25:
                kh7.s1(((ldb) obj2).N.a).O1().b0((TL_stories.TL_updateStory) obj);
                break;
            case 26:
                ldb ldbVar = (ldb) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                lfb lfbVar = ldbVar.c;
                lfbVar.w = true;
                mdb mdbVar = ldbVar.N;
                if (mdbVar.m(tL_error3)) {
                    lfbVar.x = null;
                } else {
                    lfbVar.x = tL_error3;
                }
                ldbVar.d = true;
                ldbVar.J = true;
                ldbVar.I = true;
                mdbVar.w.d(lfbVar);
                break;
            case 27:
                ldb ldbVar2 = (ldb) obj2;
                ldbVar2.c.c((File) obj);
                pl.e3(new jdb(ldbVar2, b3));
                break;
            case 28:
                ydb ydbVar = (ydb) obj2;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj;
                ak7 ak7Var = ydbVar.b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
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
                                ffb.a(TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true), byteBufferValue2);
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
                            ydbVar.l(n, storyItem);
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
                    ak7Var.p(th, true);
                    return;
                }
            default:
                ((ydb) obj2).j((ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ pza(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
