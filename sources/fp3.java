// default package

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fp3(ip3 ip3Var, boolean z, float[] fArr, long j, int i) {
        this.e = ip3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        e0d e0dVar;
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        SQLiteCursor queryFinalized;
        Throwable th;
        byte b = this.a;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        b9b a = null;
        long j = this.c;
        int i = this.b;
        boolean z = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ip3 ip3Var = (ip3) obj2;
                float[] fArr = (float[]) obj;
                ExecutorService executorService = DictationLid.a;
                ip3Var.d(i, j, z ? fArr : null);
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                if (tLObject instanceof itd) {
                    itd itdVar = (itd) tLObject;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= itdVar.stories.size()) {
                            e0dVar = null;
                        } else if (itdVar.stories.get(i2).id == i) {
                            e0dVar = itdVar.stories.get(i2);
                        } else {
                            i2++;
                        }
                    }
                    if (e0dVar != null) {
                        e0dVar.dialogId = j;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof jl3) {
                                try {
                                    a = b9b.a(((jl3) R).I0.h);
                                } catch (Exception unused) {
                                }
                            }
                            b9b b9bVar = a;
                            R.getOrCreateStoryViewer().z();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Long.valueOf(j));
                            if (z) {
                                R.getOrCreateStoryViewer().z1 = true;
                            }
                            R.getOrCreateStoryViewer().K(launchActivity, e0dVar, arrayList, 0, null, null, b9bVar, false);
                            return;
                        }
                        return;
                    }
                }
                j41.Y().Q(R.raw.error, 36, rf6.M0(2131744020, null)).k(false);
                return;
            case 2:
                wi7 wi7Var = (wi7) obj2;
                String str2 = (String) obj;
                if (z) {
                    try {
                        sQLiteDatabase = wi7Var.b;
                        sb = new StringBuilder();
                        Locale locale = Locale.US;
                    } catch (SQLiteException e) {
                        e = e;
                        queryFinalized = null;
                        e.printStackTrace();
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        queryFinalized = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized != null) {
                        }
                        throw th;
                    }
                    try {
                        sb.append("SELECT " + str2 + " FROM dialogs WHERE did = ");
                        sb.append(j);
                        queryFinalized = sQLiteDatabase.queryFinalized(sb.toString(), new Object[0]);
                        try {
                            try {
                                r1 = queryFinalized.next() ? Math.max(0, queryFinalized.intValue(0)) : 0;
                                queryFinalized.dispose();
                            } catch (SQLiteException e2) {
                                e = e2;
                                e.printStackTrace();
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (queryFinalized == null) {
                                    queryFinalized.dispose();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (queryFinalized != null) {
                                queryFinalized.dispose();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        queryFinalized = null;
                        e.printStackTrace();
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized == null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        queryFinalized = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized != null) {
                        }
                        throw th;
                    }
                }
                int i3 = r1 + i;
                SQLiteDatabase sQLiteDatabase2 = wi7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("UPDATE dialogs SET " + str2 + " = ? WHERE did = ?");
                try {
                    executeFast.bindInteger(1, i3);
                    executeFast.bindLong(2, j);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (SQLiteException e4) {
                    e = e4;
                    sQLitePreparedStatement = executeFast;
                    queryFinalized = null;
                    e.printStackTrace();
                    if (sQLitePreparedStatement != null) {
                    }
                    if (queryFinalized == null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    queryFinalized = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (queryFinalized != null) {
                    }
                    throw th;
                }
            case 3:
                ((wi7) obj2).J1(this.c, (List) obj, this.d, true, this.b);
                return;
            default:
                jxb jxbVar = (jxb) obj2;
                yjf yjfVar = (yjf) obj;
                if (jxbVar != null && z && "HIDDEN_CHANNELS_LIMIT".equals(jxbVar.text)) {
                    ir7.e(i).g.remove(Long.valueOf(j));
                }
                yjfVar.a(jxbVar);
                return;
        }
    }

    public /* synthetic */ fp3(wi7 wi7Var, long j, List list, boolean z, int i) {
        this.e = wi7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ fp3(wi7 wi7Var, boolean z, String str, long j, int i, String str2) {
        this.e = wi7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ fp3(jxb jxbVar, boolean z, int i, long j, yjf yjfVar) {
        this.e = jxbVar;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = yjfVar;
    }

    public /* synthetic */ fp3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
