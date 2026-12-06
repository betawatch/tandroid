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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        r65 r65Var = (r65) this.b;
        synchronized (r65Var) {
            if (r65Var.a) {
                return;
            }
            r65Var.a = true;
            Runnable runnable = r65Var.b;
            if (runnable != null) {
                runnable.run();
                r65Var.b = null;
            }
        }
    }

    private final void b() {
        t65 t65Var = (t65) this.b;
        synchronized (t65Var) {
            if (t65Var.a) {
                return;
            }
            t65Var.a = true;
            Runnable runnable = t65Var.b;
            if (runnable != null) {
                runnable.run();
                t65Var.b = null;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        byte b = 2;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((mj4) this.b).g;
                if (!uic.h(uic.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (!((wg7) T0.get(i)).d() || i == 0) {
                                i++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (wg7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((wg7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                h41.b0(filtersSetupActivity).J(R.raw.filter_reorder, ul.U2(fg6.a0("LimitReachedReorderFolder", null, 2131748688, fg6.M0(2131750765, null))), fg6.M0(2131746710, null), 5000, false, new jk4(filtersSetupActivity, b)).j();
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
                xm4 xm4Var = (xm4) this.b;
                if (xm4Var.c) {
                    return;
                }
                xm4Var.setLayerType(0, null);
                return;
            case 3:
                ((so4) this.b).invalidate();
                return;
            case 4:
                ap4 ap4Var = (ap4) ((p53) this.b).b;
                ap4Var.j.invalidate();
                ap4Var.k.requestLayout();
                return;
            case 5:
                ((xo4) this.b).invalidate();
                return;
            case 6:
                np4 np4Var = (np4) ((ae) this.b).b;
                np4Var.k();
                np4Var.j();
                return;
            case 7:
                np4 np4Var2 = ((jp4) this.b).b;
                np4Var2.c.dismiss();
                np4Var2.f.removeAllViews();
                return;
            case 8:
                ((jp4) this.b).b.c.dismiss();
                return;
            case 9:
                zq4 zq4Var = (zq4) this.b;
                synchronized (zq4Var.c) {
                    if (zq4Var.h == null) {
                        return;
                    }
                    try {
                        kr4 d = zq4Var.d();
                        int i3 = d.e;
                        if (i3 == 2) {
                            synchronized (zq4Var.c) {
                            }
                        }
                        if (i3 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        }
                        try {
                            int i4 = f9c.a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context = zq4Var.a;
                            kr4[] kr4VarArr = {d};
                            paf pafVar = ofc.a;
                            caf.a("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface b2 = ofc.a.b(context, kr4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = qaf.d(zq4Var.a, d.a);
                                if (d2 == null || b2 == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    zfa zfaVar = new zfa(b2, i2f.a(d2));
                                    Trace.endSection();
                                    synchronized (zq4Var.c) {
                                        qse qseVar = zq4Var.h;
                                        if (qseVar != null) {
                                            qseVar.b(zfaVar);
                                        }
                                    }
                                    zq4Var.a();
                                    return;
                                } finally {
                                    int i5 = f9c.a;
                                }
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (zq4Var.c) {
                            qse qseVar2 = zq4Var.h;
                            if (qseVar2 != null) {
                                qseVar2.a(th2);
                            }
                            zq4Var.a();
                            return;
                        }
                    }
                }
            case 10:
                Iterator it = ((pt4) this.b).n.iterator();
                if (it.hasNext()) {
                    throw ez6.l(it);
                }
                return;
            case 11:
                ((dx4) this.b).b(null);
                return;
            case 12:
                ((gx4) this.b).E();
                return;
            case 13:
                xx4 xx4Var = (xx4) this.b;
                vz0 vz0Var = xx4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                vz0Var.a = -1L;
                vz0Var.b = uptimeMillis;
                if (a.x) {
                    xx4Var.i = true;
                    return;
                } else {
                    xx4Var.d(1, 0);
                    return;
                }
            case 14:
                w63 w63Var = (w63) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                xx4 xx4Var2 = (xx4) w63Var.b;
                vz0 vz0Var2 = xx4Var2.l;
                if (xx4Var2.m) {
                    j = vz0Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, vz0Var2.b + 1000);
                        vz0Var2.a = j;
                    }
                } else {
                    vz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    vz0Var2.a = j;
                }
                ul.r(((xx4) w63Var.b).k);
                ul.f3(((xx4) w63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                rz4 rz4Var = ((qz4) this.b).r;
                gs8 gs8Var = new gs8(rz4Var.n1, rz4Var.a, null, null, null, rz4Var.H0);
                gs8Var.A2 = true;
                gs8Var.T1 = true;
                rz4Var.n1.showDialog(gs8Var);
                return;
            case 17:
                xz4 xz4Var = (xz4) this.b;
                Drawable drawable = xz4Var.Q;
                if (drawable != null && !xz4Var.b0) {
                    drawable.setAlpha(yt7.d4);
                }
                xz4Var.a.setAlpha(1.0f);
                if (xz4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) xz4Var.getParent()).removeView(xz4Var);
                }
                Runnable runnable = xz4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                EditTextBoldCursor editTextBoldCursor = ((m05) this.b).n1;
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                return;
            case 19:
                hhc hhcVar = ((w15) this.b).P1;
                if (hhcVar != null) {
                    hhcVar.O(false);
                    return;
                }
                return;
            case 20:
                ((n15) this.b).d();
                return;
            case 21:
                ((t15) this.b).invalidateSelf();
                return;
            case 22:
                v15 v15Var = (v15) this.b;
                n7b n7bVar = v15Var.e;
                if (n7bVar != null) {
                    n7bVar.d();
                    v15Var.invalidateSelf();
                    return;
                }
                return;
            case 23:
                ((z35) this.b).k();
                return;
            case 24:
                a();
                return;
            case 25:
                ((b75) this.b).close();
                return;
            case 26:
                b();
                return;
            case 27:
                x75 x75Var = (x75) this.b;
                x75Var.c("AUTH_CANCELED");
                x75Var.e();
                if (swe.b == x75Var) {
                    swe.b = null;
                    return;
                }
                return;
            case 28:
                ((mp7) this.b).dismiss();
                return;
            default:
                y95 y95Var = (y95) this.b;
                y95Var.b.h3.O(true);
                y95Var.Z(true);
                return;
        }
    }
}
