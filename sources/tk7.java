// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tk7(cn7 cn7Var, int i, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 3;
        int i = this.c;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                cn7Var.m(i);
                return;
            case 1:
                try {
                    cn7Var.b.executeFast("DELETE FROM shortcut_widget WHERE id = " + i).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    cn7Var.p(e, true);
                    return;
                }
            case 2:
                cn7 cn7Var2 = this.b;
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        sp6 sp6Var = new sp6();
                        SQLiteDatabase sQLiteDatabase = cn7Var2.b;
                        SQLiteCursor queryFinalized = i >= 0 ? sQLiteDatabase.queryFinalized(String.format(Locale.US, "SELECT did, last_mid, unread_count, date FROM dialogs WHERE unread_count > 0 AND folder_id = %1$d", Integer.valueOf(i)), new Object[0]) : sQLiteDatabase.queryFinalized("SELECT did, last_mid, unread_count, date FROM dialogs WHERE unread_count > 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (!gj3.C(longValue)) {
                                    ym7 ym7Var = new ym7();
                                    ym7Var.a = queryFinalized.intValue(1);
                                    ym7Var.c = queryFinalized.intValue(2);
                                    ym7Var.b = queryFinalized.intValue(3);
                                    sp6Var.k(longValue, ym7Var);
                                    if (gj3.B(longValue)) {
                                        int i2 = (int) (longValue & 4294967295L);
                                        if (!arrayList3.contains(Integer.valueOf(i2))) {
                                            arrayList3.add(Integer.valueOf(i2));
                                        }
                                    } else if (gj3.y(longValue)) {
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
                                cn7Var2.p(e, true);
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
                            cn7Var2.X(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        }
                        if (!arrayList.isEmpty()) {
                            cn7Var2.o0(arrayList, arrayList4, false);
                        }
                        if (!arrayList2.isEmpty()) {
                            cn7Var2.T(TextUtils.join(",", arrayList2), arrayList5);
                        }
                        nm.h3(new j35((Object) cn7Var2, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (Object) sp6Var, (byte) 29));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            case 3:
                mk7 messagesController = cn7Var.getMessagesController();
                t9f userConfig = messagesController.getUserConfig();
                int i3 = this.c;
                if (userConfig.g(i3)[0] != 2147483647L) {
                    messagesController.g3(i3, 0, 10, false, new lf7(messagesController, i3, b2));
                    return;
                } else if (i3 != 1) {
                    messagesController.y4(i3);
                    return;
                } else {
                    messagesController.m0 = false;
                    messagesController.B();
                    return;
                }
            case 4:
                cn7Var.getDownloadController().t(i);
                return;
            default:
                try {
                    SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                    sQLiteDatabase2.executeFast("DELETE FROM business_replies WHERE topic_id = " + i).stepThis().dispose();
                    sQLiteDatabase2.executeFast("DELETE FROM quick_replies_messages WHERE topic_id = " + i).stepThis().dispose();
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
        }
    }
}
