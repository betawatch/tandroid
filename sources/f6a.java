// default package

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f6a(long j, long[] jArr) {
        this.a = (byte) 1;
        this.b = j;
        this.c = jArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                an.h3(new f6a(j, l0h.d((File) obj)));
                return;
            case 1:
                long[] jArr = (long[]) obj;
                g6a.b.remove(Long.valueOf(j));
                if (jArr != null) {
                    g6a.a.put(Long.valueOf(j), jArr);
                    ArrayList arrayList = (ArrayList) g6a.c.remove(Long.valueOf(j));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((Runnable) obj2).run();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                yja yjaVar = (yja) obj;
                HashSet hashSet = yjaVar.Y1;
                hashSet.remove(Long.valueOf(j));
                yjaVar.S1.b(true, hashSet, new sja(yjaVar, (byte) 4), null);
                yjaVar.e1(true, false);
                return;
            case 3:
                ((x0) obj).a(Long.valueOf(j));
                return;
            case 4:
                w51.b0((xhb) obj).I(R.raw.stars_topup, oo6.M0(2131750099, null), oo6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 5:
                w51.b0((fkb) obj).I(R.raw.stars_topup, oo6.M0(2131750099, null), oo6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 6:
                e m0 = fkb.m0(wp7.w1(((nob) obj).a).O0(Long.valueOf(-j)), true);
                e R = LaunchActivity.R();
                if (R != null) {
                    nub nubVar = nub.K2;
                    if (nubVar == null || !nubVar.d) {
                        R.presentFragment(m0);
                        return;
                    }
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R.showAsSheet(m0, ti0Var);
                    return;
                }
                return;
            case 7:
                ms7 ms7Var = ((zob) obj).b;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ms7Var.p(th, true);
                    return;
                }
            case 8:
                lsb lsbVar = (lsb) obj;
                Context context = lsbVar.getContext();
                qsb qsbVar = lsbVar.d0;
                e eVar = qsbVar.i1;
                int i2 = qsb.W1;
                dl.P(context, eVar, qsbVar.K0, new d32((Object) lsbVar, j, (byte) 13));
                return;
            case 9:
                nub nubVar2 = (nub) obj;
                iub iubVar = nubVar2.J;
                if (iubVar != null) {
                    iubVar.f(true);
                    nubVar2.J = null;
                }
                eub eubVar = nubVar2.y;
                iub b2 = eubVar != null ? eubVar.b(j) : null;
                nubVar2.J = b2;
                if (b2 != null) {
                    nubVar2.N = b2.a;
                    nubVar2.r.c();
                    aub aubVar = nubVar2.l0;
                    boolean z = nubVar2.N;
                    if (!z && z) {
                        i = -14737633;
                    }
                    aubVar.setBackgroundColor(i);
                    nubVar2.L.set(nubVar2.J.c);
                    iub iubVar2 = nubVar2.J;
                    nubVar2.K = iubVar2.b;
                    iubVar2.e();
                    if (pwa.o() > 1) {
                        gl6.e(360928);
                    }
                }
                nubVar2.y = null;
                Activity activity = nubVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new vsb(nubVar2, (byte) 6));
                    return;
                } else {
                    nubVar2.p(true);
                    return;
                }
            case 10:
                uud uudVar = ((bvd) obj).a;
                if (uudVar != null) {
                    uudVar.C(j, false);
                    return;
                }
                return;
            case 11:
                ((VideoPlayerHolderBase) obj).lambda$seekTo$11(j);
                return;
            default:
                z zVar = (z) obj;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public /* synthetic */ f6a(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
