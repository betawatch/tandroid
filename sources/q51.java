// default package

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class q51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ q51(nh7 nh7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = nh7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize w;
        s67 s67Var;
        boolean z;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        int i = 0;
        nh7 nh7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = nh7Var.b;
                        sQLiteDatabase3.executeFast("DELETE FROM business_links").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                        while (i < arrayList.size()) {
                            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_businessChatLink.getObjectSize());
                            tL_businessChatLink.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement2.bindInteger(2, i);
                            sQLitePreparedStatement2.step();
                            i++;
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = nh7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 2:
                if (nh7Var.getMessagesController().G1().p(arrayList)) {
                    nh7Var.getMessagesController().G1().k();
                    return;
                }
                return;
            case 3:
                nh7 nh7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = nh7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    zj6 zj6Var = new zj6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(1);
                        ArrayList arrayList2 = (ArrayList) zj6Var.f(longValue);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            zj6Var.k(longValue, arrayList2);
                        }
                        arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                    }
                    queryFinalized.dispose();
                    if (zj6Var.i()) {
                        return;
                    }
                    int m = zj6Var.m();
                    while (i < m) {
                        long j = zj6Var.j(i);
                        ArrayList arrayList3 = (ArrayList) zj6Var.n(i);
                        hm.c3(new q51(nh7Var2, arrayList3, (byte) 10));
                        nh7Var2.W1(arrayList3, null, null, null, null);
                        nh7 nh7Var3 = nh7Var2;
                        try {
                            nh7Var3.Q0(0, 0, j, arrayList3, true);
                            nh7Var3.U1(j, 0L, arrayList3, null);
                            nh7Var2 = nh7Var3;
                            i++;
                        } catch (Exception e4) {
                            e = e4;
                            nh7Var2 = nh7Var3;
                            nh7Var2.p(e, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor = queryFinalized;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            case 4:
                nh7Var.getFileLoader().g(arrayList);
                return;
            case 5:
                if (nh7Var.getMessagesController().G1().p(arrayList)) {
                    nh7Var.getMessagesController().G1().k();
                    return;
                }
                return;
            case 6:
                HashSet hashSet = new HashSet();
                zj6 zj6Var2 = new zj6();
                zj6 zj6Var3 = new zj6();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < arrayList.size()) {
                    kh7 kh7Var = (kh7) arrayList.get(i2);
                    TLRPC.TL_messageReactions tL_messageReactions = kh7Var.b;
                    long j2 = kh7Var.a;
                    TLRPC.TL_messageReactions tL_messageReactions2 = kh7Var.c;
                    zj6Var2.b();
                    zj6Var3.b();
                    if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                        int i3 = 0;
                        while (i3 < tL_messageReactions.results.size()) {
                            l79 d = l79.d(tL_messageReactions.results.get(i3).reaction);
                            zj6Var2.k(d.h, d);
                            i3++;
                            nh7Var = nh7Var;
                        }
                    }
                    nh7 nh7Var4 = nh7Var;
                    if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                        for (int i4 = 0; i4 < tL_messageReactions2.results.size(); i4++) {
                            l79 d2 = l79.d(tL_messageReactions2.results.get(i4).reaction);
                            zj6Var3.k(d2.h, d2);
                        }
                    }
                    for (int i5 = 0; i5 < zj6Var2.m(); i5++) {
                        long j3 = zj6Var2.j(i5);
                        l79 l79Var = (l79) zj6Var2.n(i5);
                        if (!zj6Var3.d(j3) && nh7Var4.getMessagesController().H5(j2, l79Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i6 = 0; i6 < zj6Var3.m(); i6++) {
                        long j4 = zj6Var3.j(i6);
                        l79 l79Var2 = (l79) zj6Var3.n(i6);
                        if (!zj6Var2.d(j4) && nh7Var4.getMessagesController().H5(j2, l79Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i2++;
                    nh7Var = nh7Var4;
                }
                nh7 nh7Var5 = nh7Var;
                if (!z2 || hashSet.isEmpty()) {
                    return;
                }
                nh7Var5.getMessagesController().G5(hashSet);
                return;
            case 7:
                ArrayList arrayList4 = nh7Var.I;
                arrayList4.clear();
                SparseArray sparseArray = nh7Var.J;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i < arrayList.size()) {
                    ((ee7) arrayList.get(i)).f = i;
                    sparseArray.put(((ee7) arrayList.get(i)).a, (ee7) arrayList.get(i));
                    i++;
                }
                nh7Var.A1();
                return;
            case 8:
                nh7Var.getNotificationCenter().k(59, arrayList);
                return;
            case 9:
                nh7Var.getFileLoader().g(arrayList);
                return;
            case 10:
                nh7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 11:
                sr3 downloadController = nh7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    tr3 tr3Var = (tr3) downloadController.h.get((Pair) arrayList.get(i7));
                    if (tr3Var != null) {
                        TLObject tLObject = tr3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            downloadController.getFileLoader().f((TLRPC.Document) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (w = ad4.w(((TLRPC.Photo) tLObject).sizes, hm.Y0(false), false, null, false)) != null) {
                            ad4 fileLoader = downloadController.getFileLoader();
                            fileLoader.getClass();
                            fileLoader.e(null, null, null, w.location, null, null);
                        }
                    }
                }
                return;
            case 12:
                nh7Var.getFileLoader().g(arrayList);
                return;
            case 13:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i8 = 0;
                boolean z3 = false;
                while (i8 < arrayList.size()) {
                    iu6 mediaDataController = nh7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i8)).intValue();
                    ArrayList arrayList5 = mediaDataController.d1;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList5.size()) {
                            s67Var = null;
                        } else if (((s67) arrayList5.get(i9)).e1() == intValue) {
                            s67Var = (s67) arrayList5.get(i9);
                        } else {
                            i9++;
                        }
                    }
                    if (s67Var == null || s67.B0(s67Var.k) != mediaDataController.getUserConfig().e()) {
                        z = false;
                    } else {
                        z = mediaDataController.getMessagesController().R3(s67Var.k);
                        jArr[0] = s67.Q1(mediaDataController.getUserConfig().e(), s67Var.k);
                    }
                    arrayList5.remove(s67Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i8++;
                    z3 = z3;
                }
                if (z3) {
                    nh7Var.getMessagesController().G5(hashSet2);
                    return;
                }
                return;
            case 14:
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    nh7Var.getNotificationCenter().k(49, arrayList.get(i10));
                }
                return;
            case 15:
                nh7Var.getFileLoader().g(arrayList);
                return;
            case 16:
                try {
                    try {
                        nh7Var.b.beginTransaction();
                        try {
                            executeFast = nh7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                try {
                    int size2 = arrayList.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i11);
                        executeFast.requery();
                        int i12 = message.stickerVerified;
                        executeFast.bindInteger(1, i12 == 0 ? 1 : i12 == 2 ? 2 : 0);
                        executeFast.bindInteger(2, message.id);
                        executeFast.bindLong(3, s67.B0(message));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    nh7Var.b.commitTransaction();
                    return;
                } catch (Exception e8) {
                    e = e8;
                    sQLitePreparedStatement = executeFast;
                    i = 1;
                    nh7Var.p(e, true);
                    if (i != 0 && (sQLiteDatabase2 = nh7Var.b) != null) {
                        sQLiteDatabase2.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = executeFast;
                    i = 1;
                    if (i != 0 && (sQLiteDatabase = nh7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                if (nh7Var.getMessagesController().G1().p(arrayList)) {
                    nh7Var.getMessagesController().G1().k();
                    return;
                }
                return;
            case 18:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    nh7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    nh7Var.p(e9, true);
                    return;
                }
            case 19:
                nh7Var.getFileLoader().g(arrayList);
                return;
            case 20:
                nh7Var.getMessagesController().d4(arrayList, true);
                return;
            case 21:
                nh7Var.getMessagesController().k4(arrayList, true);
                return;
            case 22:
                int size3 = arrayList.size();
                while (i < size3) {
                    Object obj = arrayList.get(i);
                    i++;
                    nh7Var.getMessagesController().A3((s67) obj);
                }
                return;
            case 23:
                int size4 = arrayList.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj2 = arrayList.get(i13);
                    i13++;
                    Pair pair = (Pair) obj2;
                    nh7Var.getMessagesController().z4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            default:
                try {
                    nh7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e10) {
                    fd4.g(e10, true);
                    return;
                }
        }
    }
}
