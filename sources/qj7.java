// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qj7(xl7 xl7Var, boolean z, ArrayList arrayList) {
        this.a = (byte) 2;
        this.b = xl7Var;
        this.d = z;
        this.c = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Exception e;
        SQLiteDatabase sQLiteDatabase;
        byte b = this.a;
        int i = 0;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        ArrayList arrayList = this.c;
        boolean z = this.d;
        xl7 xl7Var = this.b;
        switch (b) {
            case 0:
                xl7Var.getClass();
                try {
                    try {
                        if (z) {
                            xl7Var.b.beginTransaction();
                            SQLitePreparedStatement executeFast = xl7Var.b.executeFast("UPDATE users SET status = ? WHERE uid = ?");
                            try {
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    qzc qzcVar = (qzc) arrayList.get(i2);
                                    executeFast.requery();
                                    n0d n0dVar = qzcVar.status;
                                    if (n0dVar != null) {
                                        executeFast.bindInteger(1, n0dVar.expires);
                                    } else {
                                        executeFast.bindInteger(1, 0);
                                    }
                                    executeFast.bindLong(2, qzcVar.id);
                                    executeFast.step();
                                }
                                executeFast.dispose();
                                xl7Var.b.commitTransaction();
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast;
                                xl7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement = executeFast;
                                SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            xo6 xo6Var = new xo6();
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                qzc qzcVar2 = (qzc) arrayList.get(i3);
                                arrayList2.add(Long.valueOf(qzcVar2.id));
                                xo6Var.k(qzcVar2.id, qzcVar2);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            xl7Var.n0(arrayList2, arrayList3, false);
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                qzc qzcVar3 = (qzc) arrayList3.get(i);
                                qzc qzcVar4 = (qzc) xo6Var.f(qzcVar3.id);
                                if (qzcVar4 != null) {
                                    if (qzcVar4.first_name == null || qzcVar4.last_name == null) {
                                        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar4.photo;
                                        if (userProfilePhoto != null) {
                                            qzcVar3.photo = userProfilePhoto;
                                        } else {
                                            String str = qzcVar4.phone;
                                            if (str != null) {
                                                qzcVar3.phone = str;
                                            }
                                        }
                                    } else {
                                        if (!n6f.y(qzcVar3)) {
                                            qzcVar3.first_name = qzcVar4.first_name;
                                            qzcVar3.last_name = qzcVar4.last_name;
                                        }
                                        qzcVar3.username = qzcVar4.username;
                                    }
                                }
                                i++;
                            }
                            if (!arrayList3.isEmpty()) {
                                xl7Var.b.beginTransaction();
                                xl7Var.t1(arrayList3);
                                xl7Var.b.commitTransaction();
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = xl7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            case 1:
                xl7Var.l1(arrayList, z);
                return;
            default:
                try {
                    if (z) {
                        try {
                            xl7Var.b.executeFast("DELETE FROM contacts WHERE 1").stepThis().dispose();
                        } catch (Exception e4) {
                            e = e4;
                            xl7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            sQLiteDatabase = xl7Var.b;
                            if (sQLiteDatabase == null) {
                                return;
                            }
                            sQLiteDatabase.commitTransaction();
                            return;
                        }
                    }
                    xl7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = xl7Var.b.executeFast("REPLACE INTO contacts VALUES(?, ?)");
                    while (i < arrayList.size()) {
                        try {
                            rxb rxbVar = (rxb) arrayList.get(i);
                            executeFast2.requery();
                            executeFast2.bindLong(1, rxbVar.user_id);
                            executeFast2.bindInteger(2, rxbVar.mutual ? 1 : 0);
                            executeFast2.step();
                            i++;
                        } catch (Exception e5) {
                            sQLitePreparedStatement = executeFast2;
                            e = e5;
                            xl7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = xl7Var.b;
                            if (sQLiteDatabase == null) {
                            }
                            sQLiteDatabase.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            sQLitePreparedStatement = executeFast2;
                            th = th3;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            SQLiteDatabase sQLiteDatabase5 = xl7Var.b;
                            if (sQLiteDatabase5 != null) {
                                sQLiteDatabase5.commitTransaction();
                            }
                            throw th;
                        }
                    }
                    executeFast2.dispose();
                    xl7Var.b.commitTransaction();
                    sQLiteDatabase = xl7Var.b;
                    if (sQLiteDatabase == null) {
                        return;
                    }
                    sQLiteDatabase.commitTransaction();
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
        }
    }

    public /* synthetic */ qj7(xl7 xl7Var, ArrayList arrayList, boolean z, byte b) {
        this.a = b;
        this.b = xl7Var;
        this.c = arrayList;
        this.d = z;
    }
}
