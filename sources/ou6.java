// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ou6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ou6(yw6 yw6Var, String str, byte b) {
        this.a = b;
        this.b = yw6Var;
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
        yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                yw6 yw6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = yw6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            if4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = j21.a;
                            if (i2 != -1) {
                            }
                            yw6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new zh((Object) yw6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = j21.a;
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
                yw6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new zh((Object) yw6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = yw6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    ul.e3(new ou6(yw6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 2:
                yw6Var.C1.remove(str);
                yw6Var.D1.add(str);
                yw6Var.getNotificationCenter().k(yt7.o3, new Object[0]);
                break;
            case 3:
                yw6Var.C1.remove(str);
                yw6Var.D1.add(str);
                yw6Var.O(new String[]{str}, false);
                yw6Var.getNotificationCenter().k(yt7.o3, new Object[0]);
                break;
            case 4:
                yw6Var.C1.remove(str);
                yw6Var.getNotificationCenter().k(yt7.M2, str);
                break;
            default:
                yw6Var.T.remove(str);
                break;
        }
    }
}
