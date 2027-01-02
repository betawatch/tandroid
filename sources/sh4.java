// default package

import android.animation.ValueAnimator;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ho4 ho4Var = (ho4) this.b;
        synchronized (ho4Var.c) {
            if (ho4Var.h == null) {
                return;
            }
            try {
                so4 d = ho4Var.d();
                int i = d.e;
                if (i == 2) {
                    synchronized (ho4Var.c) {
                    }
                }
                if (i != 0) {
                    throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                }
                try {
                    int i2 = e8f.a;
                    Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                    Context context = ho4Var.a;
                    so4[] so4VarArr = {d};
                    rei reiVar = pef.a;
                    lei.a("TypefaceCompat.createFromFontInfo");
                    try {
                        Typeface b = pef.a.b(context, so4VarArr, 0);
                        Trace.endSection();
                        MappedByteBuffer d2 = sei.d(ho4Var.a, d.a);
                        if (d2 == null || b == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            m7g m7gVar = new m7g(b, i4i.a(d2));
                            Trace.endSection();
                            synchronized (ho4Var.c) {
                                vvh vvhVar = ho4Var.h;
                                if (vvhVar != null) {
                                    vvhVar.b(m7gVar);
                                }
                            }
                            ho4Var.a();
                        } finally {
                            int i3 = e8f.a;
                        }
                    } finally {
                        Trace.endSection();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                synchronized (ho4Var.c) {
                    vvh vvhVar2 = ho4Var.h;
                    if (vvhVar2 != null) {
                        vvhVar2.a(th2);
                    }
                    ho4Var.a();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long j;
        byte b = 3;
        byte b2 = 2;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ((FiltersSetupActivity) ((pv) this.b).j3).getMessagesController().t3();
                return;
            case 1:
                uh4 uh4Var = (uh4) this.b;
                uh4Var.s.a();
                uh4Var.n.invalidate();
                uh4Var.L.m0(true);
                return;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((xg4) this.b).g;
                if (!yhf.h(yhf.w0).p()) {
                    ArrayList V0 = filtersSetupActivity.getMessagesController().V0();
                    int i3 = 0;
                    while (true) {
                        if (i3 < V0.size()) {
                            if (!((xc7) V0.get(i3)).d() || i3 == 0) {
                                i3++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) filtersSetupActivity.b.f;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().L0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    arrayList.add(0, (xc7) arrayList.remove(i3));
                                    for (int i4 = 0; i4 <= i3; i4++) {
                                        ((xc7) arrayList.get(i4)).f = i4;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.m0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                d41.b0(filtersSetupActivity).J(R.raw.filter_reorder, pm.X2(md6.a0("LimitReachedReorderFolder", null, 2131748580, md6.M0(2131750730, null))), md6.M0(2131746566, null), 5000, false, new rh4(filtersSetupActivity, b2)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.l0(null);
                return;
            case 3:
                ((CancellationSignal) this.b).cancel();
                return;
            case 4:
                gk4 gk4Var = (gk4) this.b;
                if (gk4Var.c) {
                    return;
                }
                gk4Var.setLayerType(0, null);
                return;
            case 5:
                ((bm4) this.b).invalidate();
                return;
            case 6:
                jm4 jm4Var = (jm4) ((s23) this.b).b;
                jm4Var.k.invalidate();
                jm4Var.l.requestLayout();
                return;
            case 7:
                ((hm4) this.b).invalidate();
                return;
            case 8:
                wm4 wm4Var = (wm4) ((ff) this.b).b;
                wm4Var.k();
                wm4Var.j();
                return;
            case 9:
                wm4 wm4Var2 = ((sm4) this.b).b;
                wm4Var2.c.dismiss();
                wm4Var2.f.removeAllViews();
                return;
            case 10:
                ((sm4) this.b).b.c.dismiss();
                return;
            case 11:
                a();
                return;
            case 12:
                Iterator it = ((uq4) this.b).n.iterator();
                if (it.hasNext()) {
                    throw tm6.m(it);
                }
                return;
            case 13:
                pr4 pr4Var = (pr4) this.b;
                e T = LaunchActivity.T();
                pr4Var.dismiss();
                if (T == null || (T instanceof szf)) {
                    return;
                }
                T.presentFragment(new szf());
                return;
            case 14:
                sr4 sr4Var = (sr4) this.b;
                int i5 = sr4Var.O + 1;
                sr4Var.O = i5;
                int[] c = eng.c(i5);
                sr4Var.Q = c;
                sr4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sr4Var.T = ofFloat;
                ofFloat.addUpdateListener(new qr4(sr4Var, objArr2 == true ? 1 : 0));
                sr4Var.T.addListener(new rr4(sr4Var, objArr == true ? 1 : 0));
                sr4Var.T.setDuration(320L);
                sr4Var.T.setInterpolator(q33.h);
                sr4Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == sr4Var.a0);
                sr4Var.a0 = i;
                while (true) {
                    int[] iArr2 = sr4Var.V;
                    if (i2 >= iArr2.length) {
                        ValueAnimator valueAnimator = sr4Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sr4Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new qr4(sr4Var, b2));
                        sr4Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = sr4Var.d0;
                        q33 q33Var = q33.g;
                        valueAnimator2.setInterpolator(q33Var);
                        sr4Var.d0.start();
                        ValueAnimator valueAnimator3 = sr4Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sr4Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new qr4(sr4Var, b));
                        sr4Var.e0.addListener(new rr4(sr4Var, b3));
                        sr4Var.e0.setDuration(320L);
                        sr4Var.e0.setInterpolator(q33Var);
                        sr4Var.e0.start();
                        return;
                    }
                    sr4Var.W[i2] = iArr2[i2];
                    if (iArr2[i2] != 0) {
                        iArr2[i2] = i;
                    }
                    i2++;
                }
            case 15:
                ((pu4) this.b).b(null);
                return;
            case 16:
                ((su4) this.b).E();
                return;
            case 17:
                iv4 iv4Var = (iv4) this.b;
                rz0 rz0Var = iv4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                rz0Var.a = -1L;
                rz0Var.b = uptimeMillis;
                if (a.x) {
                    iv4Var.i = true;
                    return;
                } else {
                    iv4Var.d(1, 0);
                    return;
                }
            case 18:
                z33 z33Var = (z33) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                iv4 iv4Var2 = (iv4) z33Var.b;
                rz0 rz0Var2 = iv4Var2.l;
                if (iv4Var2.m) {
                    long j2 = rz0Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, rz0Var2.b + 1000);
                        rz0Var2.a = j;
                    } else {
                        j = j2;
                    }
                } else {
                    rz0Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    rz0Var2.a = j;
                }
                pm.r(((iv4) z33Var.b).k);
                pm.i3(((iv4) z33Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 19:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 20:
                sx4 sx4Var = (sx4) this.b;
                int i6 = sx4.U1;
                if (sx4Var.L || sx4Var.O1 <= 0) {
                    return;
                }
                ValueAnimator valueAnimator4 = sx4Var.S1;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                sx4Var.S1 = ofFloat4;
                ofFloat4.addUpdateListener(new u24(sx4Var, sx4Var.O1, new int[1], b3));
                sx4Var.S1.setDuration(250L);
                sx4Var.S1.setInterpolator(kb.w);
                sx4Var.S1.start();
                return;
            case 21:
                ((zd9) ((i88) this.b).b).C0();
                return;
            case 22:
                iy4 iy4Var = (iy4) this.b;
                Drawable drawable = iy4Var.T;
                if (drawable != null && !iy4Var.e0) {
                    drawable.setAlpha(jq7.d4);
                }
                iy4Var.a.setAlpha(1.0f);
                if (iy4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) iy4Var.getParent()).removeView(iy4Var);
                }
                Runnable runnable = iy4Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 23:
                EditTextBoldCursor editTextBoldCursor = ((bz4) this.b).q1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                return;
            case 24:
                jgf jgfVar = ((h05) this.b).S1;
                if (jgfVar != null) {
                    jgfVar.O(false);
                    return;
                }
                return;
            case 25:
                ((yz4) this.b).c();
                return;
            case 26:
                ((e05) this.b).invalidateSelf();
                return;
            case 27:
                g05 g05Var = (g05) this.b;
                zxa zxaVar = g05Var.e;
                if (zxaVar != null) {
                    zxaVar.d();
                    g05Var.invalidateSelf();
                    return;
                }
                return;
            case 28:
                ((x25) this.b).k();
                return;
            default:
                p55 p55Var = (p55) this.b;
                synchronized (p55Var) {
                    if (p55Var.a) {
                        return;
                    }
                    p55Var.a = true;
                    Runnable runnable2 = p55Var.b;
                    if (runnable2 != null) {
                        runnable2.run();
                        p55Var.b = null;
                    }
                    return;
                }
        }
    }
}
