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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class r41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ r41(uh7 uh7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = uh7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        a77 a77Var;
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
        uh7 uh7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = uh7Var.b;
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
                    ed4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = uh7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 2:
                if (uh7Var.getMessagesController().F1().p(arrayList)) {
                    uh7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 3:
                uh7 uh7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = uh7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        ik6 ik6Var = new ik6();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(1);
                            ArrayList arrayList2 = (ArrayList) ik6Var.f(longValue);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                ik6Var.k(longValue, arrayList2);
                            }
                            arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                        }
                        queryFinalized.dispose();
                        if (ik6Var.i()) {
                            return;
                        }
                        int m = ik6Var.m();
                        while (i < m) {
                            long j = ik6Var.j(i);
                            ArrayList arrayList3 = (ArrayList) ik6Var.n(i);
                            hl.d3(new r41(uh7Var2, arrayList3, (byte) 10));
                            uh7Var2.W1(arrayList3, null, null, null, null);
                            uh7 uh7Var3 = uh7Var2;
                            try {
                                uh7Var3.Q0(0, 0, j, arrayList3, true);
                                uh7Var3.U1(j, 0L, arrayList3, null);
                                uh7Var2 = uh7Var3;
                                i++;
                            } catch (Exception e3) {
                                e = e3;
                                uh7Var2 = uh7Var3;
                                uh7Var2.p(e, true);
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
            case 4:
                uh7Var.getFileLoader().h(arrayList);
                return;
            case 5:
                if (uh7Var.getMessagesController().F1().p(arrayList)) {
                    uh7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 6:
                HashSet hashSet = new HashSet();
                ik6 ik6Var2 = new ik6();
                ik6 ik6Var3 = new ik6();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < arrayList.size()) {
                    rh7 rh7Var = (rh7) arrayList.get(i2);
                    TLRPC.TL_messageReactions tL_messageReactions = rh7Var.b;
                    long j2 = rh7Var.a;
                    TLRPC.TL_messageReactions tL_messageReactions2 = rh7Var.c;
                    ik6Var2.b();
                    ik6Var3.b();
                    if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                        int i3 = 0;
                        while (i3 < tL_messageReactions.results.size()) {
                            k89 d = k89.d(tL_messageReactions.results.get(i3).reaction);
                            ik6Var2.k(d.h, d);
                            i3++;
                            uh7Var = uh7Var;
                        }
                    }
                    uh7 uh7Var4 = uh7Var;
                    if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                        for (int i4 = 0; i4 < tL_messageReactions2.results.size(); i4++) {
                            k89 d2 = k89.d(tL_messageReactions2.results.get(i4).reaction);
                            ik6Var3.k(d2.h, d2);
                        }
                    }
                    for (int i5 = 0; i5 < ik6Var2.m(); i5++) {
                        long j3 = ik6Var2.j(i5);
                        k89 k89Var = (k89) ik6Var2.n(i5);
                        if (!ik6Var3.d(j3) && uh7Var4.getMessagesController().G5(j2, k89Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i6 = 0; i6 < ik6Var3.m(); i6++) {
                        long j4 = ik6Var3.j(i6);
                        k89 k89Var2 = (k89) ik6Var3.n(i6);
                        if (!ik6Var2.d(j4) && uh7Var4.getMessagesController().G5(j2, k89Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i2++;
                    uh7Var = uh7Var4;
                }
                uh7 uh7Var5 = uh7Var;
                if (!z2 || hashSet.isEmpty()) {
                    return;
                }
                uh7Var5.getMessagesController().F5(hashSet);
                return;
            case 7:
                ArrayList arrayList4 = uh7Var.I;
                arrayList4.clear();
                SparseArray sparseArray = uh7Var.J;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i < arrayList.size()) {
                    ((ke7) arrayList.get(i)).f = i;
                    sparseArray.put(((ke7) arrayList.get(i)).a, (ke7) arrayList.get(i));
                    i++;
                }
                uh7Var.A1();
                return;
            case 8:
                uh7Var.getNotificationCenter().k(59, arrayList);
                return;
            case 9:
                uh7Var.getFileLoader().h(arrayList);
                return;
            case 10:
                uh7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 11:
                yq3 downloadController = uh7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    zq3 zq3Var = (zq3) downloadController.h.get((Pair) arrayList.get(i7));
                    if (zq3Var != null) {
                        TLObject tLObject = zq3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (x = zc4.x(((TLRPC.Photo) tLObject).sizes, hl.Z0(false), false, null, false)) != null) {
                            downloadController.getFileLoader().f(x);
                        }
                    }
                }
                return;
            case 12:
                uh7Var.getFileLoader().h(arrayList);
                return;
            case 13:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i8 = 0;
                boolean z3 = false;
                while (i8 < arrayList.size()) {
                    qu6 mediaDataController = uh7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i8)).intValue();
                    ArrayList arrayList5 = mediaDataController.d1;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList5.size()) {
                            a77Var = null;
                        } else if (((a77) arrayList5.get(i9)).e1() == intValue) {
                            a77Var = (a77) arrayList5.get(i9);
                        } else {
                            i9++;
                        }
                    }
                    if (a77Var == null || a77.B0(a77Var.k) != mediaDataController.getUserConfig().e()) {
                        z = false;
                    } else {
                        z = mediaDataController.getMessagesController().Q3(a77Var.k);
                        jArr[0] = a77.Q1(mediaDataController.getUserConfig().e(), a77Var.k);
                    }
                    arrayList5.remove(a77Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i8++;
                    z3 = z3;
                }
                if (z3) {
                    uh7Var.getMessagesController().F5(hashSet2);
                    return;
                }
                return;
            case 14:
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    uh7Var.getNotificationCenter().k(49, arrayList.get(i10));
                }
                return;
            case 15:
                uh7Var.getFileLoader().h(arrayList);
                return;
            case 16:
                try {
                    try {
                        uh7Var.b.beginTransaction();
                        try {
                            executeFast = uh7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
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
                        executeFast.bindLong(3, a77.B0(message));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    uh7Var.b.commitTransaction();
                    return;
                } catch (Exception e8) {
                    e = e8;
                    sQLitePreparedStatement = executeFast;
                    i = 1;
                    uh7Var.p(e, true);
                    if (i != 0 && (sQLiteDatabase2 = uh7Var.b) != null) {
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
                    if (i != 0 && (sQLiteDatabase = uh7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                if (uh7Var.getMessagesController().F1().p(arrayList)) {
                    uh7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 18:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    uh7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    uh7Var.p(e9, true);
                    return;
                }
            case 19:
                uh7Var.getFileLoader().h(arrayList);
                return;
            case 20:
                uh7Var.getMessagesController().c4(arrayList, true);
                return;
            case 21:
                uh7Var.getMessagesController().j4(arrayList, true);
                return;
            case 22:
                int size3 = arrayList.size();
                while (i < size3) {
                    Object obj = arrayList.get(i);
                    i++;
                    uh7Var.getMessagesController().z3((a77) obj);
                }
                return;
            case 23:
                int size4 = arrayList.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj2 = arrayList.get(i13);
                    i13++;
                    Pair pair = (Pair) obj2;
                    uh7Var.getMessagesController().y4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            default:
                try {
                    uh7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e10) {
                    ed4.g(e10, true);
                    return;
                }
        }
    }
}
