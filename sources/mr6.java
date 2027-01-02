// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mr6(ut6 ut6Var, String str, byte b) {
        this.a = b;
        this.b = ut6Var;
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
        fae faeVar;
        byte b = this.a;
        String str = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6 ut6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = ut6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            xc4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = i21.a;
                            if (i2 != -1) {
                            }
                            ut6Var2.getConnectionsManager().sendRequest(faeVar, new wi((Object) ut6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = i21.a;
                if (i2 != -1) {
                    eae eaeVar = new eae();
                    eaeVar.lang_code = str2;
                    faeVar = eaeVar;
                } else {
                    fae faeVar2 = new fae();
                    faeVar2.lang_code = str2;
                    faeVar2.from_version = i2;
                    faeVar = faeVar2;
                }
                ut6Var2.getConnectionsManager().sendRequest(faeVar, new wi((Object) ut6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = ut6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    pm.h3(new mr6(ut6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
            case 2:
                ut6Var.F1.remove(str);
                ut6Var.G1.add(str);
                ut6Var.getNotificationCenter().k(jq7.r3, new Object[0]);
                break;
            case 3:
                ut6Var.F1.remove(str);
                ut6Var.G1.add(str);
                ut6Var.P(new String[]{str}, false);
                ut6Var.getNotificationCenter().k(jq7.r3, new Object[0]);
                break;
            case 4:
                ut6Var.F1.remove(str);
                ut6Var.getNotificationCenter().k(jq7.M2, str);
                break;
            default:
                ut6Var.W.remove(str);
                break;
        }
    }
}
