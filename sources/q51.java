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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class q51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ q51(hg7 hg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hg7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        qnc y;
        n57 n57Var;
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
        hg7 hg7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                        sQLiteDatabase3.executeFast("DELETE FROM business_links").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                        while (i < arrayList.size()) {
                            cib cibVar = (cib) arrayList.get(i);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(cibVar.getObjectSize());
                            cibVar.serializeToStream(nativeByteBuffer);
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
                    xc4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 2:
                hg7 hg7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = hg7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        xj6 xj6Var = new xj6();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(1);
                            ArrayList arrayList2 = (ArrayList) xj6Var.f(longValue);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                xj6Var.k(longValue, arrayList2);
                            }
                            arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                        }
                        queryFinalized.dispose();
                        if (xj6Var.i()) {
                            return;
                        }
                        int m = xj6Var.m();
                        while (i < m) {
                            long j = xj6Var.j(i);
                            ArrayList arrayList3 = (ArrayList) xj6Var.n(i);
                            pm.h3(new q51(hg7Var2, arrayList3, (byte) 9));
                            hg7Var2.b2(arrayList3, null, null, null, null);
                            hg7 hg7Var3 = hg7Var2;
                            try {
                                hg7Var3.V0(0, 0, j, arrayList3, true);
                                hg7Var3.Z1(j, 0L, arrayList3, null);
                                hg7Var2 = hg7Var3;
                                i++;
                            } catch (Exception e3) {
                                e = e3;
                                hg7Var2 = hg7Var3;
                                hg7Var2.p(e, true);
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
                hg7Var.getFileLoader().h(arrayList);
                return;
            case 4:
                if (hg7Var.getMessagesController().J1().p(arrayList)) {
                    hg7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            case 5:
                HashSet hashSet = new HashSet();
                xj6 xj6Var2 = new xj6();
                xj6 xj6Var3 = new xj6();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < arrayList.size()) {
                    eg7 eg7Var = (eg7) arrayList.get(i2);
                    sfc sfcVar = eg7Var.b;
                    long j2 = eg7Var.a;
                    sfc sfcVar2 = eg7Var.c;
                    xj6Var2.b();
                    xj6Var3.b();
                    if (sfcVar != null && sfcVar.results != null && sfcVar.reactions_as_tags) {
                        int i3 = 0;
                        while (i3 < sfcVar.results.size()) {
                            a69 e6 = a69.e(sfcVar.results.get(i3).reaction);
                            xj6Var2.k(e6.h, e6);
                            i3++;
                            hg7Var = hg7Var;
                        }
                    }
                    hg7 hg7Var4 = hg7Var;
                    if (sfcVar2 != null && sfcVar2.results != null && sfcVar2.reactions_as_tags) {
                        for (int i4 = 0; i4 < sfcVar2.results.size(); i4++) {
                            a69 e7 = a69.e(sfcVar2.results.get(i4).reaction);
                            xj6Var3.k(e7.h, e7);
                        }
                    }
                    for (int i5 = 0; i5 < xj6Var2.m(); i5++) {
                        long j3 = xj6Var2.j(i5);
                        a69 a69Var = (a69) xj6Var2.n(i5);
                        if (!xj6Var3.d(j3) && hg7Var4.getMessagesController().L5(j2, a69Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i6 = 0; i6 < xj6Var3.m(); i6++) {
                        long j4 = xj6Var3.j(i6);
                        a69 a69Var2 = (a69) xj6Var3.n(i6);
                        if (!xj6Var2.d(j4) && hg7Var4.getMessagesController().L5(j2, a69Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i2++;
                    hg7Var = hg7Var4;
                }
                hg7 hg7Var5 = hg7Var;
                if (!z2 || hashSet.isEmpty()) {
                    return;
                }
                hg7Var5.getMessagesController().K5(hashSet);
                return;
            case 6:
                hg7Var.getFileLoader().h(arrayList);
                return;
            case 7:
                ArrayList arrayList4 = hg7Var.L;
                arrayList4.clear();
                SparseArray sparseArray = hg7Var.M;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i < arrayList.size()) {
                    ((xc7) arrayList.get(i)).f = i;
                    sparseArray.put(((xc7) arrayList.get(i)).a, (xc7) arrayList.get(i));
                    i++;
                }
                hg7Var.F1();
                return;
            case 8:
                cr3 downloadController = hg7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    dr3 dr3Var = (dr3) downloadController.h.get((Pair) arrayList.get(i7));
                    if (dr3Var != null) {
                        TLObject tLObject = dr3Var.a;
                        if (tLObject instanceof dsb) {
                            downloadController.getFileLoader().g((dsb) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (y = sc4.y(((TLRPC.Photo) tLObject).sizes, pm.b1(false), false, null, false)) != null) {
                            downloadController.getFileLoader().f(y);
                        }
                    }
                }
                return;
            case 9:
                hg7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 10:
                hg7Var.getNotificationCenter().k(61, arrayList);
                return;
            case 11:
                hg7Var.getFileLoader().h(arrayList);
                return;
            case 12:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i8 = 0;
                boolean z3 = false;
                while (i8 < arrayList.size()) {
                    ut6 mediaDataController = hg7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i8)).intValue();
                    ArrayList arrayList5 = mediaDataController.g1;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList5.size()) {
                            n57Var = null;
                        } else if (((n57) arrayList5.get(i9)).j1() == intValue) {
                            n57Var = (n57) arrayList5.get(i9);
                        } else {
                            i9++;
                        }
                    }
                    if (n57Var == null || n57.E0(n57Var.k) != mediaDataController.getUserConfig().e()) {
                        z = false;
                    } else {
                        z = mediaDataController.getMessagesController().V3(n57Var.k);
                        jArr[0] = n57.Y1(mediaDataController.getUserConfig().e(), n57Var.k);
                    }
                    arrayList5.remove(n57Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i8++;
                    z3 = z3;
                }
                if (z3) {
                    hg7Var.getMessagesController().K5(hashSet2);
                    return;
                }
                return;
            case 13:
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    hg7Var.getNotificationCenter().k(51, arrayList.get(i10));
                }
                return;
            case 14:
                hg7Var.getFileLoader().h(arrayList);
                return;
            case 15:
                if (hg7Var.getMessagesController().J1().p(arrayList)) {
                    hg7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            case 16:
                try {
                    try {
                        hg7Var.b.beginTransaction();
                        try {
                            executeFast = hg7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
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
                        a9c a9cVar = (a9c) arrayList.get(i11);
                        executeFast.requery();
                        int i12 = a9cVar.stickerVerified;
                        executeFast.bindInteger(1, i12 == 0 ? 1 : i12 == 2 ? 2 : 0);
                        executeFast.bindInteger(2, a9cVar.id);
                        executeFast.bindLong(3, n57.E0(a9cVar));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    hg7Var.b.commitTransaction();
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLitePreparedStatement = executeFast;
                    i = 1;
                    hg7Var.p(e, true);
                    if (i != 0 && (sQLiteDatabase2 = hg7Var.b) != null) {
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
                    if (i != 0 && (sQLiteDatabase = hg7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                hg7Var.getMessagesController().h4(arrayList, true);
                return;
            case 18:
                hg7Var.getMessagesController().o4(arrayList, true);
                return;
            case 19:
                hg7Var.getFileLoader().h(arrayList);
                return;
            case 20:
                int size3 = arrayList.size();
                while (i < size3) {
                    Object obj = arrayList.get(i);
                    i++;
                    hg7Var.getMessagesController().C3((n57) obj);
                }
                return;
            case 21:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    hg7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e11) {
                    hg7Var.p(e11, true);
                    return;
                }
            case 22:
                int size4 = arrayList.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj2 = arrayList.get(i13);
                    i13++;
                    Pair pair = (Pair) obj2;
                    hg7Var.getMessagesController().D4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            case 23:
                if (hg7Var.getMessagesController().J1().p(arrayList)) {
                    hg7Var.getMessagesController().J1().k();
                    return;
                }
                return;
            default:
                try {
                    hg7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e12) {
                    xc4.g(e12, true);
                    return;
                }
        }
    }
}
