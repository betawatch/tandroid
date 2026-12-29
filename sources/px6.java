// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class px6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ px6(zz6 zz6Var, String str, byte b) {
        this.a = b;
        this.b = zz6Var;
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
        z0e z0eVar;
        byte b = this.a;
        String str = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6 zz6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = zz6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            ug4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = z21.a;
                            if (i2 != -1) {
                            }
                            zz6Var2.getConnectionsManager().sendRequest(z0eVar, new vi((Object) zz6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = z21.a;
                if (i2 != -1) {
                    y0e y0eVar = new y0e();
                    y0eVar.lang_code = str2;
                    z0eVar = y0eVar;
                } else {
                    z0e z0eVar2 = new z0e();
                    z0eVar2.lang_code = str2;
                    z0eVar2.from_version = i2;
                    z0eVar = z0eVar2;
                }
                zz6Var2.getConnectionsManager().sendRequest(z0eVar, new vi((Object) zz6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    nm.h3(new px6(zz6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 2:
                zz6Var.F1.remove(str);
                zz6Var.G1.add(str);
                zz6Var.getNotificationCenter().k(ex7.r3, new Object[0]);
                break;
            case 3:
                zz6Var.F1.remove(str);
                zz6Var.G1.add(str);
                zz6Var.P(new String[]{str}, false);
                zz6Var.getNotificationCenter().k(ex7.r3, new Object[0]);
                break;
            case 4:
                zz6Var.F1.remove(str);
                zz6Var.getNotificationCenter().k(ex7.M2, str);
                break;
            default:
                zz6Var.W.remove(str);
                break;
        }
    }
}
