// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class e3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3b b;
    public final /* synthetic */ hg7 c;

    public /* synthetic */ e3b(g3b g3bVar, hg7 hg7Var, byte b) {
        this.a = b;
        this.b = g3bVar;
        this.c = hg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g3b g3bVar;
        long j;
        long j2;
        ylc ylcVar;
        byte b = this.a;
        boolean z = true;
        hg7 hg7Var = this.c;
        switch (b) {
            case 0:
                g3b g3bVar2 = this.b;
                long j3 = g3bVar2.d;
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SQLiteCursor sQLiteCursor = null;
                try {
                    sQLiteCursor = hg7Var.z(g3bVar2.f, g3bVar2.e, j3);
                    while (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            i0d a = i0d.a(byteBufferValue, byteBufferValue.readInt32(z), z);
                            a.dialogId = j3;
                            a.messageId = a.id;
                            n57 n57Var = new n57(g3bVar2.c, a);
                            ArrayList<hpc> arrayList5 = a.privacy;
                            g3bVar = g3bVar2;
                            try {
                                int size = arrayList5.size();
                                j = j3;
                                int i = 0;
                                while (i < size) {
                                    hpc hpcVar = arrayList5.get(i);
                                    i++;
                                    hpc hpcVar2 = hpcVar;
                                    int i2 = size;
                                    if (hpcVar2 instanceof tpc) {
                                        hashSet2.addAll(((tpc) hpcVar2).users);
                                    } else if (hpcVar2 instanceof opc) {
                                        hashSet2.addAll(((opc) hpcVar2).users);
                                    }
                                    size = i2;
                                }
                                h0d h0dVar = a.fwd_from;
                                if (h0dVar == null || (ylcVar = h0dVar.from) == null) {
                                    j2 = 0;
                                } else {
                                    j2 = 0;
                                    long n = pth.n(ylcVar);
                                    if (n >= 0) {
                                        hashSet2.add(Long.valueOf(n));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n));
                                    }
                                }
                                for (int i3 = 0; i3 < a.media_areas.size(); i3++) {
                                    if (a.media_areas.get(i3) instanceof s8c) {
                                        hashSet3.add(Long.valueOf(((s8c) a.media_areas.get(i3)).channel_id));
                                    }
                                }
                                ylc ylcVar2 = a.from_id;
                                if (ylcVar2 != null) {
                                    long n2 = pth.n(ylcVar2);
                                    if (n2 >= j2) {
                                        hashSet2.add(Long.valueOf(n2));
                                    } else {
                                        hashSet3.add(Long.valueOf(-n2));
                                    }
                                }
                                n57Var.s0(false);
                                arrayList2.add(n57Var);
                                byteBufferValue.reuse();
                                if (sQLiteCursor.intValue(1) == 1) {
                                    hashSet.add(Integer.valueOf(a.id));
                                }
                                int intValue = sQLiteCursor.intValue(2);
                                if (intValue > 0) {
                                    arrayList.add(Utilities.j(intValue, arrayList.size() - 1, 0), Integer.valueOf(a.id));
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    hg7Var.p(th, true);
                                    break;
                                } finally {
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                }
                            }
                        } else {
                            g3bVar = g3bVar2;
                            j = j3;
                        }
                        g3bVar2 = g3bVar;
                        j3 = j;
                        z = true;
                    }
                    g3bVar = g3bVar2;
                    sQLiteCursor.dispose();
                    if (!hashSet2.isEmpty()) {
                        hg7Var.p0(arrayList3, hashSet2);
                    }
                    if (!hashSet3.isEmpty()) {
                        hg7Var.T(TextUtils.join(",", hashSet3), arrayList4);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    g3bVar = g3bVar2;
                }
                pm.h3(new ct9(g3bVar, arrayList2, arrayList, arrayList3, arrayList4, hashSet, (byte) 15));
                return;
            default:
                g3b g3bVar3 = this.b;
                try {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM profile_stories WHERE dialog_id = " + g3bVar3.d + " AND type = " + ((int) g3bVar3.e)).stepThis().dispose();
                } catch (Throwable th3) {
                    hg7Var.p(th3, true);
                }
                pm.h3(new d3b(g3bVar3, (byte) 2));
                return;
        }
    }
}
