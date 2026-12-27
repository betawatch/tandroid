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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class k71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ k71(at7 at7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = at7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        at7 at7Var;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize y;
        vh7 vh7Var;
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
        sQLitePreparedStatement = null;
        int i = 0;
        at7 at7Var2 = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = at7Var2.b;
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
                        mk4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = at7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        return;
                    }
                case 2:
                    if (at7Var2.getMessagesController().J1().p(arrayList)) {
                        at7Var2.getMessagesController().J1().k();
                        return;
                    }
                    return;
                case 3:
                    at7 at7Var3 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = at7Var3.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            fv6 fv6Var = new fv6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) fv6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    fv6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (fv6Var.i()) {
                                return;
                            }
                            int m = fv6Var.m();
                            int i2 = 0;
                            while (i2 < m) {
                                long j = fv6Var.j(i2);
                                ArrayList arrayList3 = (ArrayList) fv6Var.n(i2);
                                an.h3(new k71(at7Var3, arrayList3, (byte) 8));
                                at7Var = at7Var3;
                                try {
                                    at7Var.a2(arrayList3, null, null, null, null);
                                    at7Var.U0(0, 0, j, arrayList3, true);
                                    at7Var.Y1(j, 0L, arrayList3, null);
                                    i2++;
                                    at7Var3 = at7Var;
                                } catch (Exception e3) {
                                    e = e3;
                                    at7Var.p(e, true);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        } catch (Exception e4) {
                            e = e4;
                            at7Var = at7Var3;
                            sQLiteCursor = queryFinalized;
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
                        at7Var = at7Var3;
                    }
                case 4:
                    HashSet hashSet = new HashSet();
                    fv6 fv6Var2 = new fv6();
                    fv6 fv6Var3 = new fv6();
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList.size()) {
                        xs7 xs7Var = (xs7) arrayList.get(i3);
                        TLRPC.TL_messageReactions tL_messageReactions = xs7Var.b;
                        long j2 = xs7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = xs7Var.c;
                        fv6Var2.b();
                        fv6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i4 = 0;
                            while (i4 < tL_messageReactions.results.size()) {
                                jm9 d = jm9.d(tL_messageReactions.results.get(i4).reaction);
                                fv6Var2.k(d.h, d);
                                i4++;
                                at7Var2 = at7Var2;
                            }
                        }
                        at7 at7Var4 = at7Var2;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i5 = 0; i5 < tL_messageReactions2.results.size(); i5++) {
                                jm9 d2 = jm9.d(tL_messageReactions2.results.get(i5).reaction);
                                fv6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i6 = 0; i6 < fv6Var2.m(); i6++) {
                            long j3 = fv6Var2.j(i6);
                            jm9 jm9Var = (jm9) fv6Var2.n(i6);
                            if (!fv6Var3.d(j3) && at7Var4.getMessagesController().N5(j2, jm9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i7 = 0; i7 < fv6Var3.m(); i7++) {
                            long j4 = fv6Var3.j(i7);
                            jm9 jm9Var2 = (jm9) fv6Var3.n(i7);
                            if (!fv6Var2.d(j4) && at7Var4.getMessagesController().N5(j2, jm9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i3++;
                        at7Var2 = at7Var4;
                    }
                    at7 at7Var5 = at7Var2;
                    if (!z2 || hashSet.isEmpty()) {
                        return;
                    }
                    at7Var5.getMessagesController().M5(hashSet);
                    return;
                case 5:
                    at7Var2.getFileLoader().h(arrayList);
                    return;
                case 6:
                    ArrayList arrayList4 = at7Var2.L;
                    arrayList4.clear();
                    SparseArray sparseArray = at7Var2.M;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i < arrayList.size()) {
                        ((qp7) arrayList.get(i)).f = i;
                        sparseArray.put(((qp7) arrayList.get(i)).a, (qp7) arrayList.get(i));
                        i++;
                    }
                    at7Var2.E1();
                    return;
                case 7:
                    cx3 downloadController = at7Var2.getDownloadController();
                    downloadController.getClass();
                    int size = arrayList.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        dx3 dx3Var = (dx3) downloadController.h.get((Pair) arrayList.get(i8));
                        if (dx3Var != null) {
                            TLObject tLObject = dx3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (y = hk4.y(((TLRPC.Photo) tLObject).sizes, an.b1(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(y);
                            }
                        }
                    }
                    return;
                case 8:
                    at7Var2.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 9:
                    at7Var2.getNotificationCenter().k(61, arrayList);
                    return;
                case 10:
                    at7Var2.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i9 = 0;
                    boolean z3 = false;
                    while (i9 < arrayList.size()) {
                        q57 mediaDataController = at7Var2.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i9)).intValue();
                        ArrayList arrayList5 = mediaDataController.g1;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList5.size()) {
                                vh7Var = null;
                            } else if (((vh7) arrayList5.get(i10)).i1() == intValue) {
                                vh7Var = (vh7) arrayList5.get(i10);
                            } else {
                                i10++;
                            }
                        }
                        if (vh7Var == null || vh7.E0(vh7Var.k) != mediaDataController.getUserConfig().e()) {
                            z = false;
                        } else {
                            z = mediaDataController.getMessagesController().X3(vh7Var.k);
                            jArr[0] = vh7.X1(mediaDataController.getUserConfig().e(), vh7Var.k);
                        }
                        arrayList5.remove(vh7Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i9++;
                        z3 = z3;
                    }
                    if (z3) {
                        at7Var2.getMessagesController().M5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        at7Var2.getNotificationCenter().k(51, arrayList.get(i11));
                    }
                    return;
                case 13:
                    at7Var2.getFileLoader().h(arrayList);
                    return;
                case 14:
                    if (at7Var2.getMessagesController().J1().p(arrayList)) {
                        at7Var2.getMessagesController().J1().k();
                        return;
                    }
                    return;
                case 15:
                    try {
                        at7Var2.b.beginTransaction();
                        try {
                            executeFast = at7Var2.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                    try {
                        int size2 = arrayList.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            TLRPC.Message message = (TLRPC.Message) arrayList.get(i12);
                            executeFast.requery();
                            int i13 = message.stickerVerified;
                            executeFast.bindInteger(1, i13 == 0 ? 1 : i13 == 2 ? 2 : 0);
                            executeFast.bindInteger(2, message.id);
                            executeFast.bindLong(3, vh7.E0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        at7Var2.b.commitTransaction();
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i = 1;
                        at7Var2.p(e, true);
                        if (i != 0 && (sQLiteDatabase2 = at7Var2.b) != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        sQLitePreparedStatement = executeFast;
                        i = 1;
                        if (i != 0 && (sQLiteDatabase = at7Var2.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                    return;
                case 16:
                    at7Var2.getFileLoader().h(arrayList);
                    return;
                case 17:
                    if (at7Var2.getMessagesController().J1().p(arrayList)) {
                        at7Var2.getMessagesController().J1().k();
                        return;
                    }
                    return;
                case 18:
                    at7Var2.getFileLoader().h(arrayList);
                    return;
                case 19:
                    int size3 = arrayList.size();
                    while (i < size3) {
                        Object obj = arrayList.get(i);
                        i++;
                        at7Var2.getMessagesController().E3((vh7) obj);
                    }
                    return;
                case 20:
                    at7Var2.getMessagesController().j4(arrayList, true);
                    return;
                case 21:
                    at7Var2.getMessagesController().q4(arrayList, true);
                    return;
                case 22:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        at7Var2.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        at7Var2.p(e9, true);
                        return;
                    }
                case 23:
                    int size4 = arrayList.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj2 = arrayList.get(i14);
                        i14++;
                        Pair pair = (Pair) obj2;
                        at7Var2.getMessagesController().F4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        at7Var2.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        mk4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
