// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gs6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ih0 n;
    public final /* synthetic */ Object r;

    public /* synthetic */ gs6(ut6 ut6Var, int i, ArrayList arrayList, boolean z, long j, int i2, int i3, long j2) {
        this.n = ut6Var;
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
        ih0 ih0Var = this.n;
        switch (b) {
            case 0:
                ut6 ut6Var = (ut6) ih0Var;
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
                            ut6Var.getMessagesStorage().I(i4, i5, j, j2);
                            j2 = j2;
                            i5 = i5;
                            i4 = i4;
                            j = j;
                            if (arrayList.isEmpty()) {
                            }
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                ut6Var.getMessagesStorage().b.beginTransaction();
                int i6 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                SQLitePreparedStatement executeFast = i6 != 0 ? ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)") : ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)");
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    a9c a9cVar = (a9c) obj2;
                    if (ut6.u(a9cVar)) {
                        executeFast.requery();
                        n57.G5(a9cVar);
                        i = i6;
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(a9cVar.getObjectSize());
                        a9cVar.serializeToStream(nativeByteBuffer);
                        i2 = i3;
                        executeFast.bindInteger(1, a9cVar.id);
                        executeFast.bindLong(2, j);
                        int i8 = 3;
                        if (i != 0) {
                            executeFast.bindLong(3, j2);
                            i8 = 4;
                        }
                        executeFast.bindInteger(i8, a9cVar.date);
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
                    int i10 = (z && i9 == 0) ? 1 : ((a9c) arrayList.get(arrayList.size() - 1)).id;
                    if (i9 != 0) {
                        ut6Var.getMessagesStorage().v(j, i10, ((a9c) arrayList.get(0)).id, i5, j2);
                    } else if (i4 != 0) {
                        ut6Var.getMessagesStorage().v(j, i10, i4, i5, j2);
                    } else {
                        ut6Var.getMessagesStorage().v(j, i10, ConnectionsManager.DEFAULT_DATACENTER_ID, i5, j2);
                    }
                }
                ut6Var.getMessagesStorage().b.commitTransaction();
                break;
            default:
                ((hg7) ih0Var).I0(this.b, this.e, this.f, this.c, this.d, (und) obj, this.h);
                break;
        }
    }

    public /* synthetic */ gs6(hg7 hg7Var, int i, und undVar, long j, long j2, int i2, int i3, boolean z) {
        this.n = hg7Var;
        this.b = i;
        this.r = undVar;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = i3;
        this.h = z;
    }
}
