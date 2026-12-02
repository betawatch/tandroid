// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dt6(nv6 nv6Var, String str, byte b) {
        this.a = b;
        this.b = nv6Var;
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
        TLRPC.TL_messages_getEmojiKeywordsDifference tL_messages_getEmojiKeywordsDifference;
        byte b = this.a;
        String str = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                nv6 nv6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = nv6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            zd4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = r11.a;
                            if (i2 != -1) {
                            }
                            nv6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new kh((Object) nv6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = r11.a;
                if (i2 != -1) {
                    TLRPC.TL_messages_getEmojiKeywords tL_messages_getEmojiKeywords = new TLRPC.TL_messages_getEmojiKeywords();
                    tL_messages_getEmojiKeywords.lang_code = str2;
                    tL_messages_getEmojiKeywordsDifference = tL_messages_getEmojiKeywords;
                } else {
                    TLRPC.TL_messages_getEmojiKeywordsDifference tL_messages_getEmojiKeywordsDifference2 = new TLRPC.TL_messages_getEmojiKeywordsDifference();
                    tL_messages_getEmojiKeywordsDifference2.lang_code = str2;
                    tL_messages_getEmojiKeywordsDifference2.from_version = i2;
                    tL_messages_getEmojiKeywordsDifference = tL_messages_getEmojiKeywordsDifference2;
                }
                nv6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new kh((Object) nv6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = nv6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    gl.d3(new dt6(nv6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 2:
                nv6Var.C1.remove(str);
                nv6Var.D1.add(str);
                nv6Var.getNotificationCenter().k(or7.m3, new Object[0]);
                break;
            case 3:
                nv6Var.C1.remove(str);
                nv6Var.D1.add(str);
                nv6Var.O(new String[]{str}, false);
                nv6Var.getNotificationCenter().k(or7.m3, new Object[0]);
                break;
            case 4:
                nv6Var.C1.remove(str);
                nv6Var.getNotificationCenter().k(or7.K2, str);
                break;
            default:
                nv6Var.T.remove(str);
                break;
        }
    }
}
