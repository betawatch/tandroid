// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ut6(cw6 cw6Var, String str, byte b) {
        this.a = b;
        this.b = cw6Var;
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
        aae aaeVar;
        byte b = this.a;
        String str = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6 cw6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = cw6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            qe4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = n21.a;
                            if (i2 != -1) {
                            }
                            cw6Var2.getConnectionsManager().sendRequest(aaeVar, new xi((Object) cw6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = n21.a;
                if (i2 != -1) {
                    z9e z9eVar = new z9e();
                    z9eVar.lang_code = str2;
                    aaeVar = z9eVar;
                } else {
                    aae aaeVar2 = new aae();
                    aaeVar2.lang_code = str2;
                    aaeVar2.from_version = i2;
                    aaeVar = aaeVar2;
                }
                cw6Var2.getConnectionsManager().sendRequest(aaeVar, new xi((Object) cw6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = cw6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    pm.h3(new ut6(cw6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 2:
                cw6Var.F1.remove(str);
                cw6Var.G1.add(str);
                cw6Var.getNotificationCenter().k(ws7.r3, new Object[0]);
                break;
            case 3:
                cw6Var.F1.remove(str);
                cw6Var.G1.add(str);
                cw6Var.P(new String[]{str}, false);
                cw6Var.getNotificationCenter().k(ws7.r3, new Object[0]);
                break;
            case 4:
                cw6Var.F1.remove(str);
                cw6Var.getNotificationCenter().k(ws7.M2, str);
                break;
            default:
                cw6Var.W.remove(str);
                break;
        }
    }
}
