// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cj7(ml7 ml7Var, int i, byte b) {
        this.a = b;
        this.b = ml7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 3;
        int i = this.c;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                ml7Var.getDownloadController().t(i);
                return;
            case 1:
                ml7Var.m(i);
                return;
            case 2:
                try {
                    ml7Var.b.executeFast("DELETE FROM shortcut_widget WHERE id = " + i).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ml7Var.p(e, true);
                    return;
                }
            case 3:
                ml7 ml7Var2 = this.b;
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        wn6 wn6Var = new wn6();
                        SQLiteDatabase sQLiteDatabase = ml7Var2.b;
                        SQLiteCursor queryFinalized = i >= 0 ? sQLiteDatabase.queryFinalized(String.format(Locale.US, "SELECT did, last_mid, unread_count, date FROM dialogs WHERE unread_count > 0 AND folder_id = %1$d", Integer.valueOf(i)), new Object[0]) : sQLiteDatabase.queryFinalized("SELECT did, last_mid, unread_count, date FROM dialogs WHERE unread_count > 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (!gi3.C(longValue)) {
                                    il7 il7Var = new il7();
                                    il7Var.a = queryFinalized.intValue(1);
                                    il7Var.c = queryFinalized.intValue(2);
                                    il7Var.b = queryFinalized.intValue(3);
                                    wn6Var.k(longValue, il7Var);
                                    if (gi3.B(longValue)) {
                                        int i2 = (int) (longValue & 4294967295L);
                                        if (!arrayList3.contains(Integer.valueOf(i2))) {
                                            arrayList3.add(Integer.valueOf(i2));
                                        }
                                    } else if (gi3.y(longValue)) {
                                        long j = -longValue;
                                        if (!arrayList2.contains(Long.valueOf(j))) {
                                            arrayList2.add(Long.valueOf(j));
                                        }
                                    } else if (!arrayList.contains(Long.valueOf(longValue))) {
                                        arrayList.add(Long.valueOf(longValue));
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                ml7Var2.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        if (!arrayList3.isEmpty()) {
                            ml7Var2.V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        }
                        if (!arrayList.isEmpty()) {
                            ml7Var2.m0(arrayList, arrayList4, false);
                        }
                        if (!arrayList2.isEmpty()) {
                            ml7Var2.R(TextUtils.join(",", arrayList2), arrayList5);
                        }
                        bm.f3(new v15((Object) ml7Var2, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (Object) wn6Var, (byte) 27));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            case 4:
                xi7 messagesController = ml7Var.getMessagesController();
                njc userConfig = messagesController.getUserConfig();
                int i3 = this.c;
                if (userConfig.g(i3)[0] != 2147483647L) {
                    messagesController.d3(i3, 0, 10, false, new zd7(messagesController, i3, b2));
                    return;
                } else if (i3 != 1) {
                    messagesController.u4(i3);
                    return;
                } else {
                    messagesController.j0 = false;
                    messagesController.B();
                    return;
                }
            default:
                try {
                    SQLiteDatabase sQLiteDatabase2 = ml7Var.b;
                    sQLiteDatabase2.executeFast("DELETE FROM business_replies WHERE topic_id = " + i).stepThis().dispose();
                    sQLiteDatabase2.executeFast("DELETE FROM quick_replies_messages WHERE topic_id = " + i).stepThis().dispose();
                    return;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                    return;
                }
        }
    }
}
