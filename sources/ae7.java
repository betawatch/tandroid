// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ae7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ae7(hg7 hg7Var, boolean z, ArrayList arrayList) {
        this.a = (byte) 2;
        this.b = hg7Var;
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
        hg7 hg7Var = this.b;
        switch (b) {
            case 0:
                hg7Var.getClass();
                try {
                    try {
                        if (z) {
                            hg7Var.b.beginTransaction();
                            SQLitePreparedStatement executeFast = hg7Var.b.executeFast("UPDATE users SET status = ? WHERE uid = ?");
                            try {
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    w8d w8dVar = (w8d) arrayList.get(i2);
                                    executeFast.requery();
                                    x9d x9dVar = w8dVar.status;
                                    if (x9dVar != null) {
                                        executeFast.bindInteger(1, x9dVar.expires);
                                    } else {
                                        executeFast.bindInteger(1, 0);
                                    }
                                    executeFast.bindLong(2, w8dVar.id);
                                    executeFast.step();
                                }
                                executeFast.dispose();
                                hg7Var.b.commitTransaction();
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast;
                                hg7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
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
                                SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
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
                            xj6 xj6Var = new xj6();
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                w8d w8dVar2 = (w8d) arrayList.get(i3);
                                arrayList2.add(Long.valueOf(w8dVar2.id));
                                xj6Var.k(w8dVar2.id, w8dVar2);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            hg7Var.o0(arrayList2, arrayList3, false);
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                w8d w8dVar3 = (w8d) arrayList3.get(i);
                                w8d w8dVar4 = (w8d) xj6Var.f(w8dVar3.id);
                                if (w8dVar4 != null) {
                                    if (w8dVar4.first_name == null || w8dVar4.last_name == null) {
                                        u9d u9dVar = w8dVar4.photo;
                                        if (u9dVar != null) {
                                            w8dVar3.photo = u9dVar;
                                        } else {
                                            String str = w8dVar4.phone;
                                            if (str != null) {
                                                w8dVar3.phone = str;
                                            }
                                        }
                                    } else {
                                        if (!hif.y(w8dVar3)) {
                                            w8dVar3.first_name = w8dVar4.first_name;
                                            w8dVar3.last_name = w8dVar4.last_name;
                                        }
                                        w8dVar3.username = w8dVar4.username;
                                    }
                                }
                                i++;
                            }
                            if (!arrayList3.isEmpty()) {
                                hg7Var.b.beginTransaction();
                                hg7Var.u1(arrayList3);
                                hg7Var.b.commitTransaction();
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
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
                hg7Var.m1(arrayList, z);
                return;
            default:
                try {
                    if (z) {
                        try {
                            hg7Var.b.executeFast("DELETE FROM contacts WHERE 1").stepThis().dispose();
                        } catch (Exception e4) {
                            e = e4;
                            hg7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            sQLiteDatabase = hg7Var.b;
                            if (sQLiteDatabase == null) {
                                return;
                            }
                            sQLiteDatabase.commitTransaction();
                            return;
                        }
                    }
                    hg7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("REPLACE INTO contacts VALUES(?, ?)");
                    while (i < arrayList.size()) {
                        try {
                            ppb ppbVar = (ppb) arrayList.get(i);
                            executeFast2.requery();
                            executeFast2.bindLong(1, ppbVar.user_id);
                            executeFast2.bindInteger(2, ppbVar.mutual ? 1 : 0);
                            executeFast2.step();
                            i++;
                        } catch (Exception e5) {
                            sQLitePreparedStatement = executeFast2;
                            e = e5;
                            hg7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = hg7Var.b;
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
                            SQLiteDatabase sQLiteDatabase5 = hg7Var.b;
                            if (sQLiteDatabase5 != null) {
                                sQLiteDatabase5.commitTransaction();
                            }
                            throw th;
                        }
                    }
                    executeFast2.dispose();
                    hg7Var.b.commitTransaction();
                    sQLiteDatabase = hg7Var.b;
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

    public /* synthetic */ ae7(hg7 hg7Var, ArrayList arrayList, boolean z, byte b) {
        this.a = b;
        this.b = hg7Var;
        this.c = arrayList;
        this.d = z;
    }
}
