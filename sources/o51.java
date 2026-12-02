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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class o51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ o51(pj7 pj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pj7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        t87 t87Var;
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
        pj7 pj7Var = this.b;
        ArrayList arrayList = this.c;
        try {
            switch (b) {
                case 0:
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabase3 = pj7Var.b;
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
                        ve4.g(e, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                case 1:
                    try {
                        SQLiteDatabase sQLiteDatabase4 = pj7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        return;
                    }
                case 2:
                    if (pj7Var.getMessagesController().F1().p(arrayList)) {
                        pj7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 3:
                    pj7 pj7Var2 = this.b;
                    try {
                        try {
                            String join = TextUtils.join(",", arrayList);
                            SQLiteDatabase sQLiteDatabase5 = pj7Var2.b;
                            Locale locale = Locale.US;
                            queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            am6 am6Var = new am6();
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(1);
                                ArrayList arrayList2 = (ArrayList) am6Var.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    am6Var.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                            }
                            queryFinalized.dispose();
                            if (am6Var.i()) {
                                return;
                            }
                            int m = am6Var.m();
                            while (i < m) {
                                long j = am6Var.j(i);
                                ArrayList arrayList3 = (ArrayList) am6Var.n(i);
                                ol.d3(new o51(pj7Var2, arrayList3, (byte) 12));
                                pj7 pj7Var3 = pj7Var2;
                                try {
                                    pj7Var3.W1(arrayList3, null, null, null, null);
                                    pj7Var3.Q0(0, 0, j, arrayList3, true);
                                    pj7Var3.U1(j, 0L, arrayList3, null);
                                    pj7Var2 = pj7Var3;
                                    i++;
                                } catch (Exception e3) {
                                    e = e3;
                                    pj7Var2 = pj7Var3;
                                    pj7Var2.p(e, true);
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
                        pj7Var.getMessagesController().y3((t87) obj);
                    }
                    return;
                case 5:
                    HashSet hashSet = new HashSet();
                    am6 am6Var2 = new am6();
                    am6 am6Var3 = new am6();
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 < arrayList.size()) {
                        mj7 mj7Var = (mj7) arrayList.get(i2);
                        TLRPC.TL_messageReactions tL_messageReactions = mj7Var.b;
                        long j2 = mj7Var.a;
                        TLRPC.TL_messageReactions tL_messageReactions2 = mj7Var.c;
                        am6Var2.b();
                        am6Var3.b();
                        if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                            int i3 = 0;
                            while (i3 < tL_messageReactions.results.size()) {
                                fa9 d = fa9.d(tL_messageReactions.results.get(i3).reaction);
                                am6Var2.k(d.h, d);
                                i3++;
                                pj7Var = pj7Var;
                            }
                        }
                        pj7 pj7Var4 = pj7Var;
                        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                            for (int i4 = 0; i4 < tL_messageReactions2.results.size(); i4++) {
                                fa9 d2 = fa9.d(tL_messageReactions2.results.get(i4).reaction);
                                am6Var3.k(d2.h, d2);
                            }
                        }
                        for (int i5 = 0; i5 < am6Var2.m(); i5++) {
                            long j3 = am6Var2.j(i5);
                            fa9 fa9Var = (fa9) am6Var2.n(i5);
                            if (!am6Var3.d(j3) && pj7Var4.getMessagesController().F5(j2, fa9Var, false)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        for (int i6 = 0; i6 < am6Var3.m(); i6++) {
                            long j4 = am6Var3.j(i6);
                            fa9 fa9Var2 = (fa9) am6Var3.n(i6);
                            if (!am6Var2.d(j4) && pj7Var4.getMessagesController().F5(j2, fa9Var2, true)) {
                                hashSet.add(Long.valueOf(j2));
                                z2 = true;
                            }
                        }
                        i2++;
                        pj7Var = pj7Var4;
                    }
                    pj7 pj7Var5 = pj7Var;
                    if (!z2 || hashSet.isEmpty()) {
                        return;
                    }
                    pj7Var5.getMessagesController().E5(hashSet);
                    return;
                case 6:
                    ArrayList arrayList4 = pj7Var.I;
                    arrayList4.clear();
                    SparseArray sparseArray = pj7Var.J;
                    sparseArray.clear();
                    arrayList4.addAll(arrayList);
                    while (i < arrayList.size()) {
                        ((fg7) arrayList.get(i)).f = i;
                        sparseArray.put(((fg7) arrayList.get(i)).a, (fg7) arrayList.get(i));
                        i++;
                    }
                    pj7Var.A1();
                    return;
                case 7:
                    pj7Var.getFileLoader().h(arrayList);
                    return;
                case 8:
                    pj7Var.getNotificationCenter().k(59, arrayList);
                    return;
                case 9:
                    ms3 downloadController = pj7Var.getDownloadController();
                    downloadController.getClass();
                    int size2 = arrayList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ns3 ns3Var = (ns3) downloadController.h.get((Pair) arrayList.get(i7));
                        if (ns3Var != null) {
                            TLObject tLObject = ns3Var.a;
                            if (tLObject instanceof TLRPC.Document) {
                                downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                            } else if ((tLObject instanceof TLRPC.Photo) && (x = qe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false)) != null) {
                                downloadController.getFileLoader().f(x);
                            }
                        }
                    }
                    return;
                case 10:
                    pj7Var.getFileLoader().h(arrayList);
                    return;
                case 11:
                    HashSet hashSet2 = new HashSet();
                    long[] jArr = new long[1];
                    int i8 = 0;
                    boolean z3 = false;
                    while (i8 < arrayList.size()) {
                        hw6 mediaDataController = pj7Var.getMediaDataController();
                        int intValue = ((Integer) arrayList.get(i8)).intValue();
                        ArrayList arrayList5 = mediaDataController.d1;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= arrayList5.size()) {
                                t87Var = null;
                            } else if (((t87) arrayList5.get(i9)).e1() == intValue) {
                                t87Var = (t87) arrayList5.get(i9);
                            } else {
                                i9++;
                            }
                        }
                        if (t87Var == null || t87.B0(t87Var.k) != mediaDataController.getUserConfig().e()) {
                            z = false;
                        } else {
                            z = mediaDataController.getMessagesController().P3(t87Var.k);
                            jArr[0] = t87.Q1(mediaDataController.getUserConfig().e(), t87Var.k);
                        }
                        arrayList5.remove(t87Var);
                        if (z) {
                            hashSet2.add(Long.valueOf(jArr[0]));
                            z3 = true;
                        }
                        i8++;
                        z3 = z3;
                    }
                    if (z3) {
                        pj7Var.getMessagesController().E5(hashSet2);
                        return;
                    }
                    return;
                case 12:
                    pj7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                    return;
                case 13:
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        pj7Var.getNotificationCenter().k(49, arrayList.get(i10));
                    }
                    return;
                case 14:
                    pj7Var.getFileLoader().h(arrayList);
                    return;
                case 15:
                    if (pj7Var.getMessagesController().F1().p(arrayList)) {
                        pj7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 16:
                    try {
                        pj7Var.b.beginTransaction();
                        try {
                            executeFast = pj7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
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
                            executeFast.bindLong(3, t87.B0(message));
                            executeFast.step();
                        }
                        executeFast.dispose();
                        pj7Var.b.commitTransaction();
                    } catch (Exception e8) {
                        e = e8;
                        sQLitePreparedStatement = executeFast;
                        i = 1;
                        pj7Var.p(e, true);
                        if (i != 0 && (sQLiteDatabase2 = pj7Var.b) != null) {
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
                        if (i != 0 && (sQLiteDatabase = pj7Var.b) != null) {
                            sQLiteDatabase.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                    return;
                case 17:
                    pj7Var.getFileLoader().h(arrayList);
                    return;
                case 18:
                    if (pj7Var.getMessagesController().F1().p(arrayList)) {
                        pj7Var.getMessagesController().F1().k();
                        return;
                    }
                    return;
                case 19:
                    pj7Var.getFileLoader().h(arrayList);
                    return;
                case 20:
                    try {
                        String join2 = TextUtils.join(",", arrayList);
                        pj7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                        return;
                    } catch (Exception e9) {
                        pj7Var.p(e9, true);
                        return;
                    }
                case 21:
                    pj7Var.getMessagesController().b4(arrayList, true);
                    return;
                case 22:
                    pj7Var.getMessagesController().i4(arrayList, true);
                    return;
                case 23:
                    int size4 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj2 = arrayList.get(i13);
                        i13++;
                        Pair pair = (Pair) obj2;
                        pj7Var.getMessagesController().x4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                    }
                    return;
                default:
                    try {
                        pj7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    } catch (Exception e10) {
                        ve4.g(e10, true);
                        return;
                    }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
