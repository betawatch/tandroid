// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tlgen.TLMethod_messages_getEmojiKeywords;
import org.telegram.tlgen.TLMethod_messages_getEmojiKeywordsDifference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ix6(uz6 uz6Var, String str, byte b) {
        this.a = b;
        this.b = uz6Var;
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
        TLMethod_messages_getEmojiKeywordsDifference tLMethod_messages_getEmojiKeywordsDifference;
        byte b = this.a;
        String str = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6 uz6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = uz6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            zf4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = l21.a;
                            if (i2 != -1) {
                            }
                            uz6Var2.getConnectionsManager().sendRequest(tLMethod_messages_getEmojiKeywordsDifference, new fi((Object) uz6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = l21.a;
                if (i2 != -1) {
                    TLMethod_messages_getEmojiKeywords tLMethod_messages_getEmojiKeywords = new TLMethod_messages_getEmojiKeywords();
                    tLMethod_messages_getEmojiKeywords.lang_code = str2;
                    tLMethod_messages_getEmojiKeywordsDifference = tLMethod_messages_getEmojiKeywords;
                } else {
                    TLMethod_messages_getEmojiKeywordsDifference tLMethod_messages_getEmojiKeywordsDifference2 = new TLMethod_messages_getEmojiKeywordsDifference();
                    tLMethod_messages_getEmojiKeywordsDifference2.lang_code = str2;
                    tLMethod_messages_getEmojiKeywordsDifference2.from_version = i2;
                    tLMethod_messages_getEmojiKeywordsDifference = tLMethod_messages_getEmojiKeywordsDifference2;
                }
                uz6Var2.getConnectionsManager().sendRequest(tLMethod_messages_getEmojiKeywordsDifference, new fi((Object) uz6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = uz6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    bm.g3(new ix6(uz6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 2:
                uz6Var.C1.remove(str);
                uz6Var.D1.add(str);
                uz6Var.getNotificationCenter().k(xw7.r3, new Object[0]);
                break;
            case 3:
                uz6Var.C1.remove(str);
                uz6Var.D1.add(str);
                uz6Var.P(new String[]{str}, false);
                uz6Var.getNotificationCenter().k(xw7.r3, new Object[0]);
                break;
            case 4:
                uz6Var.C1.remove(str);
                uz6Var.getNotificationCenter().k(xw7.M2, str);
                break;
            default:
                uz6Var.T.remove(str);
                break;
        }
    }
}
