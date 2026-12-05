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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class p51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ p51(ak7 ak7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ak7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        e97 e97Var;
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
        ak7 ak7Var = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = ak7Var.b;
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
                        ef4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = ak7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        return;
                    }
                case 2:
                    if (ak7Var.getMessagesController().F1().p(arrayList)) {
                        ak7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 3:
                    ak7 ak7Var2 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = ak7Var2.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            lm6 lm6Var = new lm6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) lm6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    lm6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (lm6Var.i()) {
                                return;
                            }
                            int m = lm6Var.m();
                            while (i < m) {
                                long j = lm6Var.j(i);
                                ArrayList arrayList3 = (ArrayList) lm6Var.n(i);
                                pl.e3(new p51(ak7Var2, arrayList3, (byte) 12));
                                ak7 ak7Var3 = ak7Var2;
                                try {
                                    ak7Var3.X1(arrayList3, null, null, null, null);
                                    ak7Var3.R0(0, 0, j, arrayList3, true);
                                    ak7Var3.V1(j, 0L, arrayList3, null);
                                    ak7Var2 = ak7Var3;
                                    i++;
                                } catch (Exception e3) {
                                    e = e3;
                                    ak7Var2 = ak7Var3;
                                    ak7Var2.p(e, true);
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
                    }
                case 4:
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ak7Var.getMessagesController().z3((e97) obj);
                    }
                    return;
                case 5:
                    HashSet hashSet = new HashSet();
                    lm6 lm6Var2 = new lm6();
                    lm6 lm6Var3 = new lm6();
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 < arrayList.size()) {
                        xj7 xj7Var = (xj7) arrayList.get(i2);
                        TLRPC.TL_messageReactions tL_messageReactions = xj7Var.b;
                        long j2 = xj7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = xj7Var.c;
                        lm6Var2.b();
                        lm6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i3 = 0;
                            while (i3 < tL_messageReactions.results.size()) {
                                nb9 d = nb9.d(tL_messageReactions.results.get(i3).reaction);
                                lm6Var2.k(d.h, d);
                                i3++;
                                ak7Var = ak7Var;
                            }
                        }
                        ak7 ak7Var4 = ak7Var;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i4 = 0; i4 < tL_messageReactions2.results.size(); i4++) {
                                nb9 d2 = nb9.d(tL_messageReactions2.results.get(i4).reaction);
                                lm6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i5 = 0; i5 < lm6Var2.m(); i5++) {
                            long j3 = lm6Var2.j(i5);
                            nb9 nb9Var = (nb9) lm6Var2.n(i5);
                            if (!lm6Var3.d(j3) && ak7Var4.getMessagesController().H5(j2, nb9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i6 = 0; i6 < lm6Var3.m(); i6++) {
                            long j4 = lm6Var3.j(i6);
                            nb9 nb9Var2 = (nb9) lm6Var3.n(i6);
                            if (!lm6Var2.d(j4) && ak7Var4.getMessagesController().H5(j2, nb9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i2++;
                        ak7Var = ak7Var4;
                    }
                    ak7 ak7Var5 = ak7Var;
                    if (!z2 || hashSet.isEmpty()) {
                        return;
                    }
                    ak7Var5.getMessagesController().G5(hashSet);
                    return;
                case 6:
                    ArrayList arrayList4 = ak7Var.I;
                    arrayList4.clear();
                    SparseArray sparseArray = ak7Var.J;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i < arrayList.size()) {
                        ((qg7) arrayList.get(i)).f = i;
                        sparseArray.put(((qg7) arrayList.get(i)).a, (qg7) arrayList.get(i));
                        i++;
                    }
                    ak7Var.B1();
                    return;
                case 7:
                    ak7Var.getFileLoader().h(arrayList);
                    return;
                case 8:
                    ak7Var.getNotificationCenter().k(61, arrayList);
                    return;
                case 9:
                    os3 downloadController = ak7Var.getDownloadController();
                    downloadController.getClass();
                    int size2 = arrayList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ps3 ps3Var = (ps3) downloadController.h.get((Pair) arrayList.get(i7));
                        if (ps3Var != null) {
                            TLObject tLObject = ps3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (x = ze4.x(((TLRPC.Photo) tLObject).sizes, pl.Z0(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(x);
                            }
                        }
                    }
                    return;
                case 10:
                    ak7Var.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i8 = 0;
                    boolean z3 = false;
                    while (i8 < arrayList.size()) {
                        sw6 mediaDataController = ak7Var.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i8)).intValue();
                        ArrayList arrayList5 = mediaDataController.d1;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList5.size()) {
                                e97Var = null;
                            } else if (((e97) arrayList5.get(i9)).f1() == intValue) {
                                e97Var = (e97) arrayList5.get(i9);
                            } else {
                                i9++;
                            }
                        }
                        if (e97Var == null || e97.B0(e97Var.k) != mediaDataController.getUserConfig().e()) {
                            z = false;
                        } else {
                            z = mediaDataController.getMessagesController().R3(e97Var.k);
                            jArr[0] = e97.R1(mediaDataController.getUserConfig().e(), e97Var.k);
                        }
                        arrayList5.remove(e97Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i8++;
                        z3 = z3;
                    }
                    if (z3) {
                        ak7Var.getMessagesController().G5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    ak7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 13:
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ak7Var.getNotificationCenter().k(51, arrayList.get(i10));
                    }
                    return;
                case 14:
                    ak7Var.getFileLoader().h(arrayList);
                    return;
                case 15:
                    if (ak7Var.getMessagesController().F1().p(arrayList)) {
                        ak7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 16:
                    try {
                        ak7Var.b.beginTransaction();
                        try {
                            executeFast = ak7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                    try {
                        int size3 = arrayList.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            TLRPC.Message message = (TLRPC.Message) arrayList.get(i11);
                            executeFast.requery();
                            int i12 = message.stickerVerified;
                            executeFast.bindInteger(1, i12 == 0 ? 1 : i12 == 2 ? 2 : 0);
                            executeFast.bindInteger(2, message.id);
                            executeFast.bindLong(3, e97.B0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        ak7Var.b.commitTransaction();
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i = 1;
                        ak7Var.p(e, true);
                        if (i != 0 && (sQLiteDatabase2 = ak7Var.b) != null) {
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
                        if (i != 0 && (sQLiteDatabase = ak7Var.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                    return;
                case 17:
                    ak7Var.getFileLoader().h(arrayList);
                    return;
                case 18:
                    if (ak7Var.getMessagesController().F1().p(arrayList)) {
                        ak7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 19:
                    ak7Var.getFileLoader().h(arrayList);
                    return;
                case 20:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        ak7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        ak7Var.p(e9, true);
                        return;
                    }
                case 21:
                    ak7Var.getMessagesController().d4(arrayList, true);
                    return;
                case 22:
                    ak7Var.getMessagesController().k4(arrayList, true);
                    return;
                case 23:
                    int size4 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj2 = arrayList.get(i13);
                        i13++;
                        Pair pair = (Pair) obj2;
                        ak7Var.getMessagesController().z4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        ak7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        ef4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
