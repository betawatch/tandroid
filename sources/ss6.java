// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ss6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ss6(ut6 ut6Var, String str, boolean z, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jpd jpdVar;
        int i = 0;
        switch (this.a) {
            case 0:
                ut6 ut6Var = this.b;
                String str = this.c;
                SQLiteCursor sQLiteCursor = null;
                r5 = null;
                r5 = null;
                jpd jpdVar2 = null;
                try {
                    SQLiteCursor queryFinalized = ut6Var.getMessagesStorage().b.queryFinalized("SELECT data, date FROM stickers_dice WHERE emoji = ?", str);
                    try {
                        if (queryFinalized.next()) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                jpdVar2 = jpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                            }
                            i = queryFinalized.intValue(1);
                        }
                        queryFinalized.dispose();
                        jpdVar = jpdVar2;
                    } catch (Throwable th) {
                        th = th;
                        jpdVar = jpdVar2;
                        sQLiteCursor = queryFinalized;
                        try {
                            xc4.g(th, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            ut6Var.v1(str, this.d, jpdVar, true, i);
                            return;
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jpdVar = null;
                }
                ut6Var.v1(str, this.d, jpdVar, true, i);
                return;
            default:
                this.b.f1(this.c, this.d, false);
                return;
        }
    }
}
