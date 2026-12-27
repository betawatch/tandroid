// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ String c;

    public /* synthetic */ q27(c57 c57Var, String str, byte b) {
        this.a = b;
        this.b = c57Var;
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
        v4d v4dVar;
        byte b = this.a;
        String str = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57 c57Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = c57Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            lk4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = z31.a;
                            if (i2 != -1) {
                            }
                            c57Var2.getConnectionsManager().sendRequest(v4dVar, new fj((Object) c57Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = z31.a;
                if (i2 != -1) {
                    u4d u4dVar = new u4d();
                    u4dVar.lang_code = str2;
                    v4dVar = u4dVar;
                } else {
                    v4d v4dVar2 = new v4d();
                    v4dVar2.lang_code = str2;
                    v4dVar2.from_version = i2;
                    v4dVar = v4dVar2;
                }
                c57Var2.getConnectionsManager().sendRequest(v4dVar, new fj((Object) c57Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = c57Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    an.h3(new q27(c57Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
            case 2:
                c57Var.F1.remove(str);
                c57Var.G1.add(str);
                c57Var.getNotificationCenter().k(q28.r3, new Object[0]);
                break;
            case 3:
                c57Var.F1.remove(str);
                c57Var.G1.add(str);
                c57Var.P(new String[]{str}, false);
                c57Var.getNotificationCenter().k(q28.r3, new Object[0]);
                break;
            case 4:
                c57Var.F1.remove(str);
                c57Var.getNotificationCenter().k(q28.M2, str);
                break;
            default:
                c57Var.W.remove(str);
                break;
        }
    }
}
