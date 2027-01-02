// default package

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lv4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final wv6 f = new wv6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static z89 c(RecyclerView recyclerView, int i, long j) {
        int Q = recyclerView.e.Q();
        for (int i2 = 0; i2 < Q; i2++) {
            z89 X = RecyclerView.X(recyclerView.e.P(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        bh2 bh2Var = recyclerView.b;
        try {
            recyclerView.m0();
            z89 k = bh2Var.k(i, j);
            if (k != null) {
                if (!k.g() || k.h()) {
                    bh2Var.a(k, false);
                } else {
                    bh2Var.h(k.a);
                }
            }
            return k;
        } catch (Exception e2) {
            xc4.g(e2, true);
            pm.h3(new sh4(recyclerView, (byte) 19));
            return null;
        } finally {
            recyclerView.n0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.K && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        ep epVar = recyclerView.x0;
        epVar.c = i;
        epVar.d = i2;
    }

    public final void b(long j) {
        kv4 kv4Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        kv4 kv4Var2;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            ep epVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                epVar.c(recyclerView3, false);
                i += epVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                ep epVar2 = recyclerView4.x0;
                int abs = Math.abs(epVar2.d) + Math.abs(epVar2.c);
                for (int i5 = 0; i5 < (epVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        kv4Var2 = new kv4();
                        arrayList.add(kv4Var2);
                    } else {
                        kv4Var2 = (kv4) arrayList.get(i3);
                    }
                    int[] iArr = epVar2.b;
                    int i6 = iArr[i5 + 1];
                    kv4Var2.a = i6 <= abs;
                    kv4Var2.b = abs;
                    kv4Var2.c = i6;
                    kv4Var2.d = recyclerView4;
                    kv4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (kv4Var = (kv4) arrayList.get(i7)).d) != null; i7++) {
            z89 c = c(recyclerView, kv4Var.e, kv4Var.a ? Long.MAX_VALUE : j);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.Q() != 0) {
                    recyclerView2.u0();
                }
                ep epVar3 = recyclerView2.x0;
                epVar3.c(recyclerView2, true);
                if (epVar3.e != 0) {
                    try {
                        int i8 = e8f.a;
                        Trace.beginSection("RV Nested Prefetch");
                        w89 w89Var = recyclerView2.y0;
                        d89 d89Var = recyclerView2.x;
                        w89Var.d = (byte) 1;
                        w89Var.e = d89Var.b();
                        w89Var.g = false;
                        w89Var.h = false;
                        w89Var.i = false;
                        for (int i9 = 0; i9 < (epVar3.e << 1); i9 += 2) {
                            c(recyclerView2, epVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = e8f.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            kv4Var.a = false;
            kv4Var.b = 0;
            kv4Var.c = 0;
            kv4Var.d = null;
            kv4Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = e8f.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.c);
                }
            }
            this.b = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.b = 0L;
            int i3 = e8f.a;
            Trace.endSection();
            throw th;
        }
    }
}
