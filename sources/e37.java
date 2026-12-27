// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ String c;

    public /* synthetic */ e37(q57 q57Var, String str, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        d6d d6dVar;
        byte b = this.a;
        String str = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57 q57Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = q57Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            mk4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = a41.a;
                            if (i2 != -1) {
                            }
                            q57Var2.getConnectionsManager().sendRequest(d6dVar, new fj((Object) q57Var2, i2, (Object) str4, (Object) str2, (byte) 5));
                            return;
                        }
                    } else {
                        i = -1;
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    i = -1;
                }
                String str42 = str3;
                i2 = i;
                boolean z2 = a41.a;
                if (i2 != -1) {
                    c6d c6dVar = new c6d();
                    c6dVar.lang_code = str2;
                    d6dVar = c6dVar;
                } else {
                    d6d d6dVar2 = new d6d();
                    d6dVar2.lang_code = str2;
                    d6dVar2.from_version = i2;
                    d6dVar = d6dVar2;
                }
                q57Var2.getConnectionsManager().sendRequest(d6dVar, new fj((Object) q57Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = q57Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    an.h3(new e37(q57Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
            case 2:
                q57Var.F1.remove(str);
                q57Var.G1.add(str);
                q57Var.getNotificationCenter().k(e38.r3, new Object[0]);
                break;
            case 3:
                q57Var.F1.remove(str);
                q57Var.G1.add(str);
                q57Var.P(new String[]{str}, false);
                q57Var.getNotificationCenter().k(e38.r3, new Object[0]);
                break;
            case 4:
                q57Var.F1.remove(str);
                q57Var.getNotificationCenter().k(e38.M2, str);
                break;
            default:
                q57Var.W.remove(str);
                break;
        }
    }
}
