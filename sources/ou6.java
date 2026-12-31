// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ou6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ jh0 n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ou6(cw6 cw6Var, int i, ArrayList arrayList, boolean z, long j, int i2, int i3, long j2) {
        this.n = cw6Var;
        this.b = i;
        this.r = arrayList;
        this.h = z;
        this.c = j;
        this.e = i2;
        this.f = i3;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.r;
        jh0 jh0Var = this.n;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) jh0Var;
                ArrayList arrayList = (ArrayList) obj;
                int i3 = this.b;
                boolean z = this.h;
                long j = this.c;
                int i4 = this.e;
                int i5 = this.f;
                long j2 = this.d;
                if (i3 == 0) {
                    try {
                        if (arrayList.isEmpty() || z) {
                            cw6Var.getMessagesStorage().I(i4, i5, j, j2);
                            j2 = j2;
                            i5 = i5;
                            i4 = i4;
                            j = j;
                            if (arrayList.isEmpty()) {
                            }
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                cw6Var.getMessagesStorage().b.beginTransaction();
                int i6 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                SQLitePreparedStatement executeFast = i6 != 0 ? cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)") : cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)");
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    fac facVar = (fac) obj2;
                    if (cw6.u(facVar)) {
                        executeFast.requery();
                        z77.G5(facVar);
                        i = i6;
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(facVar.getObjectSize());
                        facVar.serializeToStream(nativeByteBuffer);
                        i2 = i3;
                        executeFast.bindInteger(1, facVar.id);
                        executeFast.bindLong(2, j);
                        int i8 = 3;
                        if (i != 0) {
                            executeFast.bindLong(3, j2);
                            i8 = 4;
                        }
                        executeFast.bindInteger(i8, facVar.date);
                        executeFast.bindInteger(i8 + 1, i5);
                        executeFast.bindByteBuffer(i8 + 2, nativeByteBuffer);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                    } else {
                        i = i6;
                        i2 = i3;
                    }
                    i6 = i;
                    i3 = i2;
                }
                int i9 = i3;
                executeFast.dispose();
                if (!z || i4 != 0 || i9 != 0) {
                    int i10 = (z && i9 == 0) ? 1 : ((fac) arrayList.get(arrayList.size() - 1)).id;
                    if (i9 != 0) {
                        cw6Var.getMessagesStorage().v(j, i10, ((fac) arrayList.get(0)).id, i5, j2);
                    } else if (i4 != 0) {
                        cw6Var.getMessagesStorage().v(j, i10, i4, i5, j2);
                    } else {
                        cw6Var.getMessagesStorage().v(j, i10, ConnectionsManager.DEFAULT_DATACENTER_ID, i5, j2);
                    }
                }
                cw6Var.getMessagesStorage().b.commitTransaction();
                break;
            default:
                ((wi7) jh0Var).I0(this.b, this.e, this.f, this.c, this.d, (pnd) obj, this.h);
                break;
        }
    }

    public /* synthetic */ ou6(wi7 wi7Var, int i, pnd pndVar, long j, long j2, int i2, int i3, boolean z) {
        this.n = wi7Var;
        this.b = i;
        this.r = pndVar;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = i3;
        this.h = z;
    }
}
