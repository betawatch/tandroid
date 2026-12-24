// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tlgen.TLMethod_messages_getEmojiKeywords;
import org.telegram.tlgen.TLMethod_messages_getEmojiKeywordsDifference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x57 b;
    public final /* synthetic */ String c;

    public /* synthetic */ l37(x57 x57Var, String str, byte b) {
        this.a = b;
        this.b = x57Var;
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
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57 x57Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = x57Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            tk4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = g41.a;
                            if (i2 != -1) {
                            }
                            x57Var2.getConnectionsManager().sendRequest(tLMethod_messages_getEmojiKeywordsDifference, new gj((Object) x57Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = g41.a;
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
                x57Var2.getConnectionsManager().sendRequest(tLMethod_messages_getEmojiKeywordsDifference, new gj((Object) x57Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = x57Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    cn.g3(new l37(x57Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 2:
                x57Var.F1.remove(str);
                x57Var.G1.add(str);
                x57Var.getNotificationCenter().k(j38.r3, new Object[0]);
                break;
            case 3:
                x57Var.F1.remove(str);
                x57Var.G1.add(str);
                x57Var.P(new String[]{str}, false);
                x57Var.getNotificationCenter().k(j38.r3, new Object[0]);
                break;
            case 4:
                x57Var.F1.remove(str);
                x57Var.getNotificationCenter().k(j38.M2, str);
                break;
            default:
                x57Var.W.remove(str);
                break;
        }
    }
}
