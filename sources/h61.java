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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class h61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ h61(xl7 xl7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xl7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize y;
        xa7 xa7Var;
        boolean z;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        int i = 0;
        xl7 xl7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
                        sQLiteDatabase3.executeFast("DELETE FROM business_links").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                        while (i < arrayList.size()) {
                            wrb wrbVar = (wrb) arrayList.get(i);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(wrbVar.getObjectSize());
                            wrbVar.serializeToStream(nativeByteBuffer);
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
                    tg4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = xl7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 2:
                xl7 xl7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = xl7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        xo6 xo6Var = new xo6();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(1);
                            ArrayList arrayList2 = (ArrayList) xo6Var.f(longValue);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                xo6Var.k(longValue, arrayList2);
                            }
                            arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                        }
                        queryFinalized.dispose();
                        if (xo6Var.i()) {
                            return;
                        }
                        int m = xo6Var.m();
                        while (i < m) {
                            long j = xo6Var.j(i);
                            ArrayList arrayList3 = (ArrayList) xo6Var.n(i);
                            nm.h3(new h61(xl7Var2, arrayList3, (byte) 9));
                            xl7Var2.a2(arrayList3, null, null, null, null);
                            xl7 xl7Var3 = xl7Var2;
                            try {
                                xl7Var3.U0(0, 0, j, arrayList3, true);
                                xl7Var3.Y1(j, 0L, arrayList3, null);
                                xl7Var2 = xl7Var3;
                                i++;
                            } catch (Exception e3) {
                                e = e3;
                                xl7Var2 = xl7Var3;
                                xl7Var2.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        e = e4;
                        sQLiteCursor2 = queryFinalized;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            case 3:
                xl7Var.getFileLoader().h(arrayList);
                return;
            case 4:
                if (xl7Var.getMessagesController().J1().p(arrayList)) {
                    xl7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            case 5:
                HashSet hashSet = new HashSet();
                xo6 xo6Var2 = new xo6();
                xo6 xo6Var3 = new xo6();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < arrayList.size()) {
                    ul7 ul7Var = (ul7) arrayList.get(i2);
                    qfc qfcVar = ul7Var.b;
                    long j2 = ul7Var.a;
                    qfc qfcVar2 = ul7Var.c;
                    xo6Var2.b();
                    xo6Var3.b();
                    if (qfcVar != null && qfcVar.results != null && qfcVar.reactions_as_tags) {
                        int i3 = 0;
                        while (i3 < qfcVar.results.size()) {
                            id9 e6 = id9.e(qfcVar.results.get(i3).reaction);
                            xo6Var2.k(e6.h, e6);
                            i3++;
                            xl7Var = xl7Var;
                        }
                    }
                    xl7 xl7Var4 = xl7Var;
                    if (qfcVar2 != null && qfcVar2.results != null && qfcVar2.reactions_as_tags) {
                        for (int i4 = 0; i4 < qfcVar2.results.size(); i4++) {
                            id9 e7 = id9.e(qfcVar2.results.get(i4).reaction);
                            xo6Var3.k(e7.h, e7);
                        }
                    }
                    for (int i5 = 0; i5 < xo6Var2.m(); i5++) {
                        long j3 = xo6Var2.j(i5);
                        id9 id9Var = (id9) xo6Var2.n(i5);
                        if (!xo6Var3.d(j3) && xl7Var4.getMessagesController().N5(j2, id9Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i6 = 0; i6 < xo6Var3.m(); i6++) {
                        long j4 = xo6Var3.j(i6);
                        id9 id9Var2 = (id9) xo6Var3.n(i6);
                        if (!xo6Var2.d(j4) && xl7Var4.getMessagesController().N5(j2, id9Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i2++;
                    xl7Var = xl7Var4;
                }
                xl7 xl7Var5 = xl7Var;
                if (!z2 || hashSet.isEmpty()) {
                    return;
                }
                xl7Var5.getMessagesController().M5(hashSet);
                return;
            case 6:
                xl7Var.getFileLoader().h(arrayList);
                return;
            case 7:
                ArrayList arrayList4 = xl7Var.L;
                arrayList4.clear();
                SparseArray sparseArray = xl7Var.M;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i < arrayList.size()) {
                    ((ni7) arrayList.get(i)).f = i;
                    sparseArray.put(((ni7) arrayList.get(i)).a, (ni7) arrayList.get(i));
                    i++;
                }
                xl7Var.E1();
                return;
            case 8:
                au3 downloadController = xl7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    bu3 bu3Var = (bu3) downloadController.h.get((Pair) arrayList.get(i7));
                    if (bu3Var != null) {
                        TLObject tLObject = bu3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (y = og4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false)) != null) {
                            downloadController.getFileLoader().f(y);
                        }
                    }
                }
                return;
            case 9:
                xl7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 10:
                xl7Var.getNotificationCenter().k(61, arrayList);
                return;
            case 11:
                xl7Var.getFileLoader().h(arrayList);
                return;
            case 12:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i8 = 0;
                boolean z3 = false;
                while (i8 < arrayList.size()) {
                    sy6 mediaDataController = xl7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i8)).intValue();
                    ArrayList arrayList5 = mediaDataController.g1;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList5.size()) {
                            xa7Var = null;
                        } else if (((xa7) arrayList5.get(i9)).j1() == intValue) {
                            xa7Var = (xa7) arrayList5.get(i9);
                        } else {
                            i9++;
                        }
                    }
                    if (xa7Var == null || xa7.E0(xa7Var.k) != mediaDataController.getUserConfig().e()) {
                        z = false;
                    } else {
                        z = mediaDataController.getMessagesController().X3(xa7Var.k);
                        jArr[0] = xa7.Y1(mediaDataController.getUserConfig().e(), xa7Var.k);
                    }
                    arrayList5.remove(xa7Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i8++;
                    z3 = z3;
                }
                if (z3) {
                    xl7Var.getMessagesController().M5(hashSet2);
                    return;
                }
                return;
            case 13:
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    xl7Var.getNotificationCenter().k(51, arrayList.get(i10));
                }
                return;
            case 14:
                xl7Var.getFileLoader().h(arrayList);
                return;
            case 15:
                if (xl7Var.getMessagesController().J1().p(arrayList)) {
                    xl7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            case 16:
                try {
                    try {
                        xl7Var.b.beginTransaction();
                        try {
                            executeFast = xl7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e8) {
                            e = e8;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e9) {
                        e = e9;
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
                        executeFast.bindLong(3, xa7.E0(message));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    xl7Var.b.commitTransaction();
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLitePreparedStatement = executeFast;
                    i = 1;
                    xl7Var.p(e, true);
                    if (i != 0 && (sQLiteDatabase2 = xl7Var.b) != null) {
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
                    if (i != 0 && (sQLiteDatabase = xl7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                xl7Var.getMessagesController().j4(arrayList, true);
                return;
            case 18:
                xl7Var.getMessagesController().q4(arrayList, true);
                return;
            case 19:
                xl7Var.getFileLoader().h(arrayList);
                return;
            case 20:
                int size3 = arrayList.size();
                while (i < size3) {
                    Object obj = arrayList.get(i);
                    i++;
                    xl7Var.getMessagesController().E3((xa7) obj);
                }
                return;
            case 21:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    xl7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e11) {
                    xl7Var.p(e11, true);
                    return;
                }
            case 22:
                int size4 = arrayList.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj2 = arrayList.get(i13);
                    i13++;
                    Pair pair = (Pair) obj2;
                    xl7Var.getMessagesController().F4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            case 23:
                if (xl7Var.getMessagesController().J1().p(arrayList)) {
                    xl7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            default:
                try {
                    xl7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e12) {
                    tg4.g(e12, true);
                    return;
                }
        }
    }
}
