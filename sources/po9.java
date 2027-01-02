// default package

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class po9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ po9(long j, long[] jArr) {
        this.a = (byte) 2;
        this.b = j;
        this.c = jArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jp9 c;
        ku6 ku6Var;
        File file;
        pr1 pr1Var;
        tw1 tw1Var;
        int i = 0;
        switch (this.a) {
            case 0:
                bp9 bp9Var = (bp9) this.c;
                long j = this.b;
                if (bp9Var.l0 == 4) {
                    bp9Var.W = j;
                    long min = Math.min(bp9Var.t, j);
                    bp9Var.N = min;
                    bp9Var.S = 0L;
                    bp9Var.T = min;
                    bp9Var.b.setSurfaceTextureListener(null);
                    bp9Var.b.setTransform(bp9Var.h);
                    w54 w54Var = new w54(bp9Var.a);
                    int i2 = aof.s0;
                    w54Var.b();
                    m64 a = w54Var.a();
                    bp9Var.e0 = a;
                    a.v1(bp9Var.b);
                    if (bp9Var.n == null) {
                        c = null;
                    } else {
                        int j2 = bp9Var.c0.j();
                        int i3 = bp9Var.c0.i();
                        c = jp9.c(bp9Var.n.b(j2, i3), j2, i3, 90000);
                    }
                    boolean z = c != null;
                    bp9Var.j0 = z;
                    if (z) {
                        bp9Var.e0.r1(Collections.singletonList(new jn9(c, 0L, false)));
                    }
                    m64 m64Var = bp9Var.e0;
                    Uri fromFile = Uri.fromFile(bp9Var.d0);
                    du6 du6Var = new du6();
                    gu6 gu6Var = new gu6();
                    List list = Collections.EMPTY_LIST;
                    sn4 sn4Var = xp5.b;
                    da9 da9Var = da9.e;
                    iu6 iu6Var = new iu6();
                    mu6 mu6Var = mu6.d;
                    d7i.q(gu6Var.b == null || gu6Var.a != null);
                    if (fromFile != null) {
                        ku6Var = new ku6(fromFile, null, gu6Var.a != null ? new hu6(gu6Var) : null, null, list, null, da9Var, -9223372036854775807L);
                    } else {
                        ku6Var = null;
                    }
                    m64Var.q0(new pu6("", new fu6(du6Var), ku6Var, new ju6(iu6Var), xu6.M, mu6Var));
                    bp9Var.e0.n0(0);
                    bp9Var.e0.R(1.0f);
                    bp9Var.e0.y(bp9Var.k0);
                    bp9Var.e0.a();
                    bp9Var.e0.l1(bp9Var.S);
                    bp9Var.o.b("preview player prepared: durationMs=" + bp9Var.N + ", trim=" + bp9Var.S + ".." + bp9Var.T);
                    bp9Var.F(5);
                    ya3 ya3Var = bp9Var.d;
                    long j3 = bp9Var.N;
                    long j4 = bp9Var.S;
                    long j5 = bp9Var.T;
                    s sVar = (s) ya3Var.b;
                    sVar.T0 = false;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.H.setProgress(j3 / 60000.0f);
                    s sVar2 = (s) ya3Var.b;
                    sVar2.n0 = false;
                    sVar2.O.setAlpha(0.0f);
                    s sVar3 = (s) ya3Var.b;
                    if (sVar3.f0 == null) {
                        bp9 bp9Var2 = sVar3.W;
                        if (bp9Var2 == null) {
                            file = null;
                        } else {
                            bp9.E();
                            file = bp9Var2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) ya3Var.b;
                            sVar4.e0 = sVar4.o(file, j3, null);
                            s sVar5 = (s) ya3Var.b;
                            bmf bmfVar = sVar5.e0;
                            bmfVar.a = j4 > 0 ? j4 : -1L;
                            bmfVar.b = j5 < j3 ? j5 : -1L;
                            jq7.f(sVar5.n).k(jq7.t2, Integer.valueOf(((s) ya3Var.b).r), ((s) ya3Var.b).e0, file.getAbsolutePath(), ((s) ya3Var.b).W.n(j3));
                            float max = Math.max(1L, j3);
                            float f = j4 / max;
                            float f2 = j5 / max;
                            ts5 ts5Var = ((s) ya3Var.b).b;
                            if (ts5Var != null && (pr1Var = ((ql1) ts5Var).b.e0) != null && (tw1Var = pr1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                tw1Var.b = max2;
                                tw1Var.c = Math.max(max2, Math.min(1.0f, f2));
                                tw1Var.invalidate();
                            }
                        }
                    }
                    bp9Var.z();
                    return;
                }
                return;
            case 1:
                pm.h3(new po9(this.b, u4i.d((File) this.c)));
                return;
            case 2:
                long j6 = this.b;
                long[] jArr = (long[]) this.c;
                ip9.b.remove(Long.valueOf(j6));
                if (jArr != null) {
                    ip9.a.put(Long.valueOf(j6), jArr);
                    ArrayList arrayList = (ArrayList) ip9.c.remove(Long.valueOf(j6));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((Runnable) obj).run();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e2a e2aVar = (e2a) this.c;
                long j7 = this.b;
                HashSet hashSet = e2aVar.Y1;
                hashSet.remove(Long.valueOf(j7));
                e2aVar.S1.b(true, hashSet, new z1a(e2aVar, (byte) 4), null);
                e2aVar.e1(true, false);
                return;
            case 4:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 5:
                d41.b0((oxa) this.c).I(R.raw.stars_topup, md6.M0(2131750099, null), md6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 6:
                d41.b0((tza) this.c).I(R.raw.stars_topup, md6.M0(2131750099, null), md6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 7:
                e k0 = tza.k0(true, rd7.w1(((o3b) this.c).a).O0(Long.valueOf(-this.b)));
                e R = LaunchActivity.R();
                if (R != null) {
                    e9b e9bVar = e9b.K2;
                    if (e9bVar == null || !e9bVar.d) {
                        R.presentFragment(k0);
                        return;
                    }
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    R.showAsSheet(k0, th0Var);
                    return;
                }
                return;
            case 8:
                z3b z3bVar = (z3b) this.c;
                long j8 = this.b;
                hg7 hg7Var = z3bVar.b;
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j8).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    hg7Var.p(th, true);
                    return;
                }
            case 9:
                e7b e7bVar = (e7b) this.c;
                long j9 = this.b;
                Context context = e7bVar.getContext();
                j7b j7bVar = e7bVar.d0;
                e eVar = j7bVar.i1;
                int i4 = j7b.W1;
                sk.P(context, eVar, j7bVar.K0, new tz1((Object) e7bVar, j9, (byte) 14));
                return;
            case 10:
                e9b e9bVar2 = (e9b) this.c;
                long j10 = this.b;
                a9b a9bVar = e9bVar2.J;
                if (a9bVar != null) {
                    a9bVar.f(true);
                    e9bVar2.J = null;
                }
                w8b w8bVar = e9bVar2.y;
                a9b a2 = w8bVar != null ? w8bVar.a(j10) : null;
                e9bVar2.J = a2;
                if (a2 != null) {
                    e9bVar2.N = a2.a;
                    e9bVar2.r.c();
                    s8b s8bVar = e9bVar2.l0;
                    boolean z2 = e9bVar2.N;
                    if (!z2 && z2) {
                        i = -14737633;
                    }
                    s8bVar.setBackgroundColor(i);
                    e9bVar2.L.set(e9bVar2.J.c);
                    a9b a9bVar2 = e9bVar2.J;
                    e9bVar2.K = a9bVar2.b;
                    a9bVar2.e();
                    if (yda.o() > 1) {
                        a3i.e(360928);
                    }
                }
                e9bVar2.y = null;
                Activity activity = e9bVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new n7b(e9bVar2, (byte) 6));
                    return;
                } else {
                    e9bVar2.p(true);
                    return;
                }
            case 11:
                sze szeVar = (sze) this.c;
                long j11 = this.b;
                lze lzeVar = szeVar.a;
                if (lzeVar != null) {
                    lzeVar.x(j11, false);
                    return;
                }
                return;
            case 12:
                ((VideoPlayerHolderBase) this.c).lambda$seekTo$11(this.b);
                return;
            default:
                z zVar = (z) this.c;
                long j12 = this.b;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j12);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public /* synthetic */ po9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
