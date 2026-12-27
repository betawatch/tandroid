// default package

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u35 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final d77 f = new d77((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static qo9 c(RecyclerView recyclerView, int i, long j) {
        int W = recyclerView.e.W();
        for (int i2 = 0; i2 < W; i2++) {
            qo9 X = RecyclerView.X(recyclerView.e.V(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        ul2 ul2Var = recyclerView.b;
        try {
            recyclerView.m0();
            qo9 k = ul2Var.k(i, j);
            if (k != null) {
                if (!k.g() || k.h()) {
                    ul2Var.a(k, false);
                } else {
                    ul2Var.h(k.a);
                }
            }
            return k;
        } catch (Exception e2) {
            lk4.g(e2, true);
            an.h3(new ap4(recyclerView, (byte) 20));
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
        pp ppVar = recyclerView.x0;
        ppVar.c = i;
        ppVar.d = i2;
    }

    public final void b(long j) {
        t35 t35Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        t35 t35Var2;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            pp ppVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                ppVar.c(recyclerView3, false);
                i += ppVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                pp ppVar2 = recyclerView4.x0;
                int abs = Math.abs(ppVar2.d) + Math.abs(ppVar2.c);
                for (int i5 = 0; i5 < (ppVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        t35Var2 = new t35();
                        arrayList.add(t35Var2);
                    } else {
                        t35Var2 = (t35) arrayList.get(i3);
                    }
                    int[] iArr = ppVar2.b;
                    int i6 = iArr[i5 + 1];
                    t35Var2.a = i6 <= abs;
                    t35Var2.b = abs;
                    t35Var2.c = i6;
                    t35Var2.d = recyclerView4;
                    t35Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (t35Var = (t35) arrayList.get(i7)).d) != null; i7++) {
            qo9 c = c(recyclerView, t35Var.e, t35Var.a ? Long.MAX_VALUE : j);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.W() != 0) {
                    recyclerView2.u0();
                }
                pp ppVar3 = recyclerView2.x0;
                ppVar3.c(recyclerView2, true);
                if (ppVar3.e != 0) {
                    try {
                        int i8 = b4e.a;
                        Trace.beginSection("RV Nested Prefetch");
                        no9 no9Var = recyclerView2.y0;
                        un9 un9Var = recyclerView2.x;
                        no9Var.d = (byte) 1;
                        no9Var.e = un9Var.b();
                        no9Var.g = false;
                        no9Var.h = false;
                        no9Var.i = false;
                        for (int i9 = 0; i9 < (ppVar3.e << 1); i9 += 2) {
                            c(recyclerView2, ppVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = b4e.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            t35Var.a = false;
            t35Var.b = 0;
            t35Var.c = 0;
            t35Var.d = null;
            t35Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = b4e.a;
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
            int i3 = b4e.a;
            Trace.endSection();
            throw th;
        }
    }
}
