// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ pg7(wi7 wi7Var, boolean z, ArrayList arrayList) {
        this.a = (byte) 2;
        this.b = wi7Var;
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
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                wi7Var.getClass();
                try {
                    try {
                        if (z) {
                            wi7Var.b.beginTransaction();
                            SQLitePreparedStatement executeFast = wi7Var.b.executeFast("UPDATE users SET status = ? WHERE uid = ?");
                            try {
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    s8d s8dVar = (s8d) arrayList.get(i2);
                                    executeFast.requery();
                                    t9d t9dVar = s8dVar.status;
                                    if (t9dVar != null) {
                                        executeFast.bindInteger(1, t9dVar.expires);
                                    } else {
                                        executeFast.bindInteger(1, 0);
                                    }
                                    executeFast.bindLong(2, s8dVar.id);
                                    executeFast.step();
                                }
                                executeFast.dispose();
                                wi7Var.b.commitTransaction();
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast;
                                wi7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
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
                                SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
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
                            bm6 bm6Var = new bm6();
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                s8d s8dVar2 = (s8d) arrayList.get(i3);
                                arrayList2.add(Long.valueOf(s8dVar2.id));
                                bm6Var.k(s8dVar2.id, s8dVar2);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            wi7Var.o0(arrayList2, arrayList3, false);
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                s8d s8dVar3 = (s8d) arrayList3.get(i);
                                s8d s8dVar4 = (s8d) bm6Var.f(s8dVar3.id);
                                if (s8dVar4 != null) {
                                    if (s8dVar4.first_name == null || s8dVar4.last_name == null) {
                                        q9d q9dVar = s8dVar4.photo;
                                        if (q9dVar != null) {
                                            s8dVar3.photo = q9dVar;
                                        } else {
                                            String str = s8dVar4.phone;
                                            if (str != null) {
                                                s8dVar3.phone = str;
                                            }
                                        }
                                    } else {
                                        if (!iif.y(s8dVar3)) {
                                            s8dVar3.first_name = s8dVar4.first_name;
                                            s8dVar3.last_name = s8dVar4.last_name;
                                        }
                                        s8dVar3.username = s8dVar4.username;
                                    }
                                }
                                i++;
                            }
                            if (!arrayList3.isEmpty()) {
                                wi7Var.b.beginTransaction();
                                wi7Var.u1(arrayList3);
                                wi7Var.b.commitTransaction();
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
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
                wi7Var.m1(arrayList, z);
                return;
            default:
                try {
                    if (z) {
                        try {
                            wi7Var.b.executeFast("DELETE FROM contacts WHERE 1").stepThis().dispose();
                        } catch (Exception e4) {
                            e = e4;
                            wi7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            sQLiteDatabase = wi7Var.b;
                            if (sQLiteDatabase == null) {
                                return;
                            }
                            sQLiteDatabase.commitTransaction();
                            return;
                        }
                    }
                    wi7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("REPLACE INTO contacts VALUES(?, ?)");
                    while (i < arrayList.size()) {
                        try {
                            jub jubVar = (jub) arrayList.get(i);
                            executeFast2.requery();
                            executeFast2.bindLong(1, jubVar.user_id);
                            executeFast2.bindInteger(2, jubVar.mutual ? 1 : 0);
                            executeFast2.step();
                            i++;
                        } catch (Exception e5) {
                            sQLitePreparedStatement = executeFast2;
                            e = e5;
                            wi7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = wi7Var.b;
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
                            SQLiteDatabase sQLiteDatabase5 = wi7Var.b;
                            if (sQLiteDatabase5 != null) {
                                sQLiteDatabase5.commitTransaction();
                            }
                            throw th;
                        }
                    }
                    executeFast2.dispose();
                    wi7Var.b.commitTransaction();
                    sQLiteDatabase = wi7Var.b;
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

    public /* synthetic */ pg7(wi7 wi7Var, ArrayList arrayList, boolean z, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = arrayList;
        this.d = z;
    }
}
