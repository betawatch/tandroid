// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class aw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ aw6(sy6 sy6Var, String str, boolean z, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        SQLiteCursor queryFinalized;
        int i = 0;
        switch (this.a) {
            case 0:
                this.b.e1(this.c, this.d, false);
                return;
            default:
                sy6 sy6Var = this.b;
                String str = this.c;
                SQLiteCursor sQLiteCursor = null;
                r5 = null;
                r5 = null;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = null;
                try {
                    queryFinalized = sy6Var.getMessagesStorage().b.queryFinalized("SELECT data, date FROM stickers_dice WHERE emoji = ?", str);
                } catch (Throwable th) {
                    th = th;
                    tL_messages_stickerSet = null;
                }
                try {
                    if (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            tL_messages_stickerSet2 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                        }
                        i = queryFinalized.intValue(1);
                    }
                    queryFinalized.dispose();
                } catch (Throwable th2) {
                    th = th2;
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                    sQLiteCursor = queryFinalized;
                    try {
                        cg4.g(th, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        tL_messages_stickerSet2 = tL_messages_stickerSet;
                        sy6Var.u1(str, this.d, tL_messages_stickerSet2, true, i);
                        return;
                    } finally {
                    }
                }
                sy6Var.u1(str, this.d, tL_messages_stickerSet2, true, i);
                return;
        }
    }
}
