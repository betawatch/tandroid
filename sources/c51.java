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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class c51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ c51(vi7 vi7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vi7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLiteCursor queryFinalized;
        TLRPC.PhotoSize x;
        a87 a87Var;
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
        vi7 vi7Var = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = vi7Var.b;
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
                    ae4.g(e, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 1:
                try {
                    SQLiteDatabase sQLiteDatabase4 = vi7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM story_drafts WHERE id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 2:
                if (vi7Var.getMessagesController().F1().p(arrayList)) {
                    vi7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 3:
                vi7 vi7Var2 = this.b;
                try {
                    try {
                        String join = TextUtils.join(",", arrayList);
                        SQLiteDatabase sQLiteDatabase5 = vi7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT mid, uid FROM randoms_v2 WHERE random_id IN(" + join + ")", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        gl6 gl6Var = new gl6();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(1);
                            ArrayList arrayList2 = (ArrayList) gl6Var.f(longValue);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                gl6Var.k(longValue, arrayList2);
                            }
                            arrayList2.add(Integer.valueOf(queryFinalized.intValue(0)));
                        }
                        queryFinalized.dispose();
                        if (gl6Var.i()) {
                            return;
                        }
                        int m = gl6Var.m();
                        while (i < m) {
                            long j = gl6Var.j(i);
                            ArrayList arrayList3 = (ArrayList) gl6Var.n(i);
                            gl.d3(new c51(vi7Var2, arrayList3, (byte) 10));
                            vi7Var2.W1(arrayList3, null, null, null, null);
                            vi7 vi7Var3 = vi7Var2;
                            try {
                                vi7Var3.Q0(0, 0, j, arrayList3, true);
                                vi7Var3.U1(j, 0L, arrayList3, null);
                                vi7Var2 = vi7Var3;
                                i++;
                            } catch (Exception e3) {
                                e = e3;
                                vi7Var2 = vi7Var3;
                                vi7Var2.p(e, true);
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
                vi7Var.getFileLoader().h(arrayList);
                return;
            case 5:
                if (vi7Var.getMessagesController().F1().p(arrayList)) {
                    vi7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 6:
                HashSet hashSet = new HashSet();
                gl6 gl6Var2 = new gl6();
                gl6 gl6Var3 = new gl6();
                int i2 = 0;
                boolean z2 = false;
                while (i2 < arrayList.size()) {
                    si7 si7Var = (si7) arrayList.get(i2);
                    TLRPC.TL_messageReactions tL_messageReactions = si7Var.b;
                    long j2 = si7Var.a;
                    TLRPC.TL_messageReactions tL_messageReactions2 = si7Var.c;
                    gl6Var2.b();
                    gl6Var3.b();
                    if (tL_messageReactions != null && tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
                        int i3 = 0;
                        while (i3 < tL_messageReactions.results.size()) {
                            m99 d = m99.d(tL_messageReactions.results.get(i3).reaction);
                            gl6Var2.k(d.h, d);
                            i3++;
                            vi7Var = vi7Var;
                        }
                    }
                    vi7 vi7Var4 = vi7Var;
                    if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
                        for (int i4 = 0; i4 < tL_messageReactions2.results.size(); i4++) {
                            m99 d2 = m99.d(tL_messageReactions2.results.get(i4).reaction);
                            gl6Var3.k(d2.h, d2);
                        }
                    }
                    for (int i5 = 0; i5 < gl6Var2.m(); i5++) {
                        long j3 = gl6Var2.j(i5);
                        m99 m99Var = (m99) gl6Var2.n(i5);
                        if (!gl6Var3.d(j3) && vi7Var4.getMessagesController().G5(j2, m99Var, false)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    for (int i6 = 0; i6 < gl6Var3.m(); i6++) {
                        long j4 = gl6Var3.j(i6);
                        m99 m99Var2 = (m99) gl6Var3.n(i6);
                        if (!gl6Var2.d(j4) && vi7Var4.getMessagesController().G5(j2, m99Var2, true)) {
                            hashSet.add(Long.valueOf(j2));
                            z2 = true;
                        }
                    }
                    i2++;
                    vi7Var = vi7Var4;
                }
                vi7 vi7Var5 = vi7Var;
                if (!z2 || hashSet.isEmpty()) {
                    return;
                }
                vi7Var5.getMessagesController().F5(hashSet);
                return;
            case 7:
                ArrayList arrayList4 = vi7Var.I;
                arrayList4.clear();
                SparseArray sparseArray = vi7Var.J;
                sparseArray.clear();
                arrayList4.addAll(arrayList);
                while (i < arrayList.size()) {
                    ((lf7) arrayList.get(i)).f = i;
                    sparseArray.put(((lf7) arrayList.get(i)).a, (lf7) arrayList.get(i));
                    i++;
                }
                vi7Var.A1();
                return;
            case 8:
                vi7Var.getNotificationCenter().k(59, arrayList);
                return;
            case 9:
                vi7Var.getFileLoader().h(arrayList);
                return;
            case 10:
                vi7Var.getNotificationCenter().k(7, arrayList, 0L, Boolean.FALSE);
                return;
            case 11:
                tr3 downloadController = vi7Var.getDownloadController();
                downloadController.getClass();
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ur3 ur3Var = (ur3) downloadController.h.get((Pair) arrayList.get(i7));
                    if (ur3Var != null) {
                        TLObject tLObject = ur3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            downloadController.getFileLoader().g((TLRPC.Document) tLObject);
                        } else if ((tLObject instanceof TLRPC.Photo) && (x = vd4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false)) != null) {
                            downloadController.getFileLoader().f(x);
                        }
                    }
                }
                return;
            case 12:
                vi7Var.getFileLoader().h(arrayList);
                return;
            case 13:
                HashSet hashSet2 = new HashSet();
                long[] jArr = new long[1];
                int i8 = 0;
                boolean z3 = false;
                while (i8 < arrayList.size()) {
                    ov6 mediaDataController = vi7Var.getMediaDataController();
                    int intValue = ((Integer) arrayList.get(i8)).intValue();
                    ArrayList arrayList5 = mediaDataController.d1;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList5.size()) {
                            a87Var = null;
                        } else if (((a87) arrayList5.get(i9)).e1() == intValue) {
                            a87Var = (a87) arrayList5.get(i9);
                        } else {
                            i9++;
                        }
                    }
                    if (a87Var == null || a87.B0(a87Var.k) != mediaDataController.getUserConfig().e()) {
                        z = false;
                    } else {
                        z = mediaDataController.getMessagesController().Q3(a87Var.k);
                        jArr[0] = a87.Q1(mediaDataController.getUserConfig().e(), a87Var.k);
                    }
                    arrayList5.remove(a87Var);
                    if (z) {
                        hashSet2.add(Long.valueOf(jArr[0]));
                        z3 = true;
                    }
                    i8++;
                    z3 = z3;
                }
                if (z3) {
                    vi7Var.getMessagesController().F5(hashSet2);
                    return;
                }
                return;
            case 14:
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    vi7Var.getNotificationCenter().k(49, arrayList.get(i10));
                }
                return;
            case 15:
                vi7Var.getFileLoader().h(arrayList);
                return;
            case 16:
                try {
                    try {
                        vi7Var.b.beginTransaction();
                        try {
                            executeFast = vi7Var.b.executeFast("UPDATE messages_v2 SET imp = ? WHERE mid = ? AND uid = ?");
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
                        executeFast.bindLong(3, a87.B0(message));
                        executeFast.step();
                    }
                    executeFast.dispose();
                    vi7Var.b.commitTransaction();
                    return;
                } catch (Exception e8) {
                    e = e8;
                    sQLitePreparedStatement = executeFast;
                    i = 1;
                    vi7Var.p(e, true);
                    if (i != 0 && (sQLiteDatabase2 = vi7Var.b) != null) {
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
                    if (i != 0 && (sQLiteDatabase = vi7Var.b) != null) {
                        sQLiteDatabase.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 17:
                if (vi7Var.getMessagesController().F1().p(arrayList)) {
                    vi7Var.getMessagesController().F1().k();
                    return;
                }
                return;
            case 18:
                try {
                    String join2 = TextUtils.join(",", arrayList);
                    vi7Var.b.executeFast("DELETE FROM contacts WHERE uid IN(" + join2 + ")").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    vi7Var.p(e9, true);
                    return;
                }
            case 19:
                vi7Var.getFileLoader().h(arrayList);
                return;
            case 20:
                vi7Var.getMessagesController().c4(arrayList, true);
                return;
            case 21:
                vi7Var.getMessagesController().j4(arrayList, true);
                return;
            case 22:
                int size3 = arrayList.size();
                while (i < size3) {
                    Object obj = arrayList.get(i);
                    i++;
                    vi7Var.getMessagesController().z3((a87) obj);
                }
                return;
            case 23:
                int size4 = arrayList.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj2 = arrayList.get(i13);
                    i13++;
                    Pair pair = (Pair) obj2;
                    vi7Var.getMessagesController().y4(((Integer) pair.second).intValue(), ((Long) pair.first).longValue(), false);
                }
                return;
            default:
                try {
                    vi7Var.b.executeFast("DELETE FROM quick_replies_messages WHERE topic_id IN (" + TextUtils.join(", ", arrayList) + ")").stepThis().dispose();
                    return;
                } catch (Exception e10) {
                    ae4.g(e10, true);
                    return;
                }
        }
    }
}
