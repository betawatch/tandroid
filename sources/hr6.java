// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ hr6(ut6 ut6Var, ArrayList arrayList, int i, int i2, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        ArrayList arrayList = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.A1(i2, i, arrayList, true);
                break;
            default:
                try {
                    if (arrayList != null) {
                        ut6Var.getMessagesStorage().b.executeFast("DELETE FROM reactions").stepThis().dispose();
                        SQLitePreparedStatement executeFast = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO reactions VALUES(?, ?, ?)");
                        executeFast.requery();
                        int i3 = 4;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            i3 += ((tfb) arrayList.get(i4)).getObjectSize();
                        }
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i3);
                        nativeByteBuffer.writeInt32(arrayList.size());
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            ((tfb) arrayList.get(i5)).serializeToStream(nativeByteBuffer);
                        }
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i2);
                        executeFast.bindInteger(3, i);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                        break;
                    } else {
                        SQLitePreparedStatement executeFast2 = ut6Var.getMessagesStorage().b.executeFast("UPDATE reactions SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i);
                        executeFast2.step();
                        executeFast2.dispose();
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
        }
    }
}
