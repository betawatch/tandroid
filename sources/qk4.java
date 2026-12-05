// default package

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        l65 l65Var = (l65) this.b;
        synchronized (l65Var) {
            if (l65Var.a) {
                return;
            }
            l65Var.a = true;
            Runnable runnable = l65Var.b;
            if (runnable != null) {
                runnable.run();
                l65Var.b = null;
            }
        }
    }

    private final void b() {
        n65 n65Var = (n65) this.b;
        synchronized (n65Var) {
            if (n65Var.a) {
                return;
            }
            n65Var.a = true;
            Runnable runnable = n65Var.b;
            if (runnable != null) {
                runnable.run();
                n65Var.b = null;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        byte b = 2;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((jj4) this.b).g;
                if (!nic.h(nic.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (!((qg7) T0.get(i)).d() || i == 0) {
                                i++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (qg7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((qg7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                c41.b0(filtersSetupActivity).J(R.raw.filter_reorder, pl.U2(ag6.a0("LimitReachedReorderFolder", null, 2131748687, ag6.M0(2131750764, null))), ag6.M0(2131746709, null), 5000, false, new hk4(filtersSetupActivity, b)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
            case 1:
                ((CancellationSignal) this.b).cancel();
                return;
            case 2:
                vm4 vm4Var = (vm4) this.b;
                if (vm4Var.c) {
                    return;
                }
                vm4Var.setLayerType(0, null);
                return;
            case 3:
                ((ro4) this.b).invalidate();
                return;
            case 4:
                zo4 zo4Var = (zo4) ((l53) this.b).b;
                zo4Var.j.invalidate();
                zo4Var.k.requestLayout();
                return;
            case 5:
                ((wo4) this.b).invalidate();
                return;
            case 6:
                lp4 lp4Var = (lp4) ((ud) this.b).b;
                lp4Var.k();
                lp4Var.j();
                return;
            case 7:
                lp4 lp4Var2 = ((hp4) this.b).b;
                lp4Var2.c.dismiss();
                lp4Var2.f.removeAllViews();
                return;
            case 8:
                ((hp4) this.b).b.c.dismiss();
                return;
            case 9:
                xq4 xq4Var = (xq4) this.b;
                synchronized (xq4Var.c) {
                    if (xq4Var.h == null) {
                        return;
                    }
                    try {
                        ir4 d = xq4Var.d();
                        int i3 = d.e;
                        if (i3 == 2) {
                            synchronized (xq4Var.c) {
                            }
                        }
                        if (i3 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        }
                        try {
                            int i4 = z8c.a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context = xq4Var.a;
                            ir4[] ir4VarArr = {d};
                            jaf jafVar = hfc.a;
                            x9f.a("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface b2 = hfc.a.b(context, ir4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = kaf.d(xq4Var.a, d.a);
                                if (d2 == null || b2 == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    ofa ofaVar = new ofa(b2, e2f.a(d2));
                                    Trace.endSection();
                                    synchronized (xq4Var.c) {
                                        lse lseVar = xq4Var.h;
                                        if (lseVar != null) {
                                            lseVar.b(ofaVar);
                                        }
                                    }
                                    xq4Var.a();
                                    return;
                                } finally {
                                    int i5 = z8c.a;
                                }
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (xq4Var.c) {
                            lse lseVar2 = xq4Var.h;
                            if (lseVar2 != null) {
                                lseVar2.a(th2);
                            }
                            xq4Var.a();
                            return;
                        }
                    }
                }
            case 10:
                Iterator it = ((lt4) this.b).n.iterator();
                if (it.hasNext()) {
                    throw wx6.l(it);
                }
                return;
            case 11:
                ((yw4) this.b).b(null);
                return;
            case 12:
                ((bx4) this.b).E();
                return;
            case 13:
                rx4 rx4Var = (rx4) this.b;
                qz0 qz0Var = rx4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                qz0Var.a = -1L;
                qz0Var.b = uptimeMillis;
                if (a.x) {
                    rx4Var.i = true;
                    return;
                } else {
                    rx4Var.d(1, 0);
                    return;
                }
            case 14:
                s63 s63Var = (s63) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                rx4 rx4Var2 = (rx4) s63Var.b;
                qz0 qz0Var2 = rx4Var2.l;
                if (rx4Var2.m) {
                    j = qz0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, qz0Var2.b + 1000);
                        qz0Var2.a = j;
                    }
                } else {
                    qz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    qz0Var2.a = j;
                }
                pl.r(((rx4) s63Var.b).k);
                pl.f3(((rx4) s63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                lz4 lz4Var = ((kz4) this.b).r;
                zr8 zr8Var = new zr8(lz4Var.n1, lz4Var.a, null, null, null, lz4Var.H0);
                zr8Var.A2 = true;
                zr8Var.T1 = true;
                lz4Var.n1.showDialog(zr8Var);
                return;
            case 17:
                rz4 rz4Var = (rz4) this.b;
                Drawable drawable = rz4Var.Q;
                if (drawable != null && !rz4Var.b0) {
                    drawable.setAlpha(rt7.d4);
                }
                rz4Var.a.setAlpha(1.0f);
                if (rz4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) rz4Var.getParent()).removeView(rz4Var);
                }
                Runnable runnable = rz4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                EditTextBoldCursor editTextBoldCursor = ((g05) this.b).n1;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 19:
                ahc ahcVar = ((q15) this.b).P1;
                if (ahcVar != null) {
                    ahcVar.O(false);
                    return;
                }
                return;
            case 20:
                ((h15) this.b).c();
                return;
            case 21:
                ((n15) this.b).invalidateSelf();
                return;
            case 22:
                p15 p15Var = (p15) this.b;
                e7b e7bVar = p15Var.e;
                if (e7bVar != null) {
                    e7bVar.d();
                    p15Var.invalidateSelf();
                    return;
                }
                return;
            case 23:
                ((t35) this.b).k();
                return;
            case 24:
                a();
                return;
            case 25:
                ((v65) this.b).close();
                return;
            case 26:
                b();
                return;
            case 27:
                r75 r75Var = (r75) this.b;
                r75Var.c("AUTH_CANCELED");
                r75Var.e();
                if (owe.b == r75Var) {
                    owe.b = null;
                    return;
                }
                return;
            case 28:
                ((gp7) this.b).dismiss();
                return;
            default:
                s95 s95Var = (s95) this.b;
                s95Var.b.g3.O(true);
                s95Var.Z(true);
                return;
        }
    }
}
