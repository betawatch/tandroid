// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jw6(sy6 sy6Var, String str, byte b) {
        this.a = b;
        this.b = sy6Var;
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
        eyd eydVar;
        byte b = this.a;
        String str = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6 sy6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = sy6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            tg4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = y21.a;
                            if (i2 != -1) {
                            }
                            sy6Var2.getConnectionsManager().sendRequest(eydVar, new vi((Object) sy6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = y21.a;
                if (i2 != -1) {
                    dyd dydVar = new dyd();
                    dydVar.lang_code = str2;
                    eydVar = dydVar;
                } else {
                    eyd eydVar2 = new eyd();
                    eydVar2.lang_code = str2;
                    eydVar2.from_version = i2;
                    eydVar = eydVar2;
                }
                sy6Var2.getConnectionsManager().sendRequest(eydVar, new vi((Object) sy6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    nm.h3(new jw6(sy6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 2:
                sy6Var.F1.remove(str);
                sy6Var.G1.add(str);
                sy6Var.getNotificationCenter().k(yv7.r3, new Object[0]);
                break;
            case 3:
                sy6Var.F1.remove(str);
                sy6Var.G1.add(str);
                sy6Var.P(new String[]{str}, false);
                sy6Var.getNotificationCenter().k(yv7.r3, new Object[0]);
                break;
            case 4:
                sy6Var.F1.remove(str);
                sy6Var.getNotificationCenter().k(yv7.M2, str);
                break;
            default:
                sy6Var.W.remove(str);
                break;
        }
    }
}
