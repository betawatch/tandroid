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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ap4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long j;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                np4 np4Var = ((bp4) obj).a;
                np4Var.h(np4Var.I, np4Var.J, np4Var.L, np4Var.K, np4Var.H, np4Var.N, np4Var.x, false);
                return;
            case 1:
                ((FiltersSetupActivity) ((cw) obj).j3).getMessagesController().v3();
                return;
            case 2:
                sp4 sp4Var = (sp4) obj;
                sp4Var.s.a();
                sp4Var.n.invalidate();
                sp4Var.L.o0(true);
                return;
            case 3:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((qo4) obj).g;
                if (!aee.h(aee.w0).p()) {
                    ArrayList V0 = filtersSetupActivity.getMessagesController().V0();
                    int i3 = 0;
                    while (true) {
                        if (i3 < V0.size()) {
                            if (!((cp7) V0.get(i3)).d() || i3 == 0) {
                                i3++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().L0;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    arrayList.add(0, (cp7) arrayList.remove(i3));
                                    for (int i4 = 0; i4 <= i3; i4++) {
                                        ((cp7) arrayList.get(i4)).f = i4;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.o0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                w51.b0(filtersSetupActivity).J(R.raw.filter_reorder, an.X2(oo6.a0("LimitReachedReorderFolder", null, 2131748583, oo6.M0(2131750730, null))), oo6.M0(2131746599, null), 5000, false, new qp4(filtersSetupActivity, b3)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.n0(null);
                return;
            case 4:
                ((CancellationSignal) obj).cancel();
                return;
            case 5:
                gs4 gs4Var = (gs4) obj;
                if (gs4Var.c) {
                    return;
                }
                gs4Var.setLayerType(0, null);
                return;
            case 6:
                ((du4) obj).invalidate();
                return;
            case 7:
                lu4 lu4Var = (lu4) ((e83) obj).b;
                lu4Var.k.invalidate();
                lu4Var.l.requestLayout();
                return;
            case 8:
                ((ju4) obj).invalidate();
                return;
            case 9:
                yu4 yu4Var = (yu4) ((hf) obj).b;
                yu4Var.k();
                yu4Var.j();
                return;
            case 10:
                yu4 yu4Var2 = ((uu4) obj).b;
                yu4Var2.c.dismiss();
                yu4Var2.f.removeAllViews();
                return;
            case 11:
                ((uu4) obj).b.c.dismiss();
                return;
            case 12:
                mw4 mw4Var = (mw4) obj;
                synchronized (mw4Var.c) {
                    if (mw4Var.g == null) {
                        return;
                    }
                    try {
                        xw4 d = mw4Var.d();
                        int i5 = d.e;
                        if (i5 == 2) {
                            synchronized (mw4Var.c) {
                            }
                        }
                        if (i5 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                        }
                        try {
                            int i6 = b4e.a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context = mw4Var.a;
                            xw4[] xw4VarArr = {d};
                            q8h q8hVar = pae.a;
                            i8h.a("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface b5 = pae.a.b(context, xw4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = s8h.d(mw4Var.a, d.a);
                                if (d2 == null || b5 == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    e4f e4fVar = new e4f(b5, c0h.a(d2));
                                    Trace.endSection();
                                    synchronized (mw4Var.c) {
                                        nqg nqgVar = mw4Var.g;
                                        if (nqgVar != null) {
                                            nqgVar.b(e4fVar);
                                        }
                                    }
                                    mw4Var.b();
                                    return;
                                } finally {
                                    int i7 = b4e.a;
                                }
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (mw4Var.c) {
                            nqg nqgVar2 = mw4Var.g;
                            if (nqgVar2 != null) {
                                nqgVar2.a(th2);
                            }
                            mw4Var.b();
                            return;
                        }
                    }
                }
            case 13:
                Iterator it = ((az4) obj).n.iterator();
                if (it.hasNext()) {
                    throw cz6.k(it);
                }
                return;
            case 14:
                e T = LaunchActivity.T();
                ((vz4) obj).dismiss();
                if (T == null || (T instanceof bwe)) {
                    return;
                }
                T.presentFragment(new bwe());
                return;
            case 15:
                zz4 zz4Var = (zz4) obj;
                int i8 = zz4Var.O + 1;
                zz4Var.O = i8;
                int[] c = a05.c(i8);
                zz4Var.Q = c;
                zz4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                zz4Var.T = ofFloat;
                ofFloat.addUpdateListener(new wz4(zz4Var, objArr2 == true ? 1 : 0));
                zz4Var.T.addListener(new yz4(zz4Var, objArr == true ? 1 : 0));
                zz4Var.T.setDuration(320L);
                zz4Var.T.setInterpolator(c93.h);
                zz4Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == zz4Var.a0);
                zz4Var.a0 = i;
                while (true) {
                    int[] iArr2 = zz4Var.V;
                    if (i2 >= iArr2.length) {
                        ValueAnimator valueAnimator = zz4Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        zz4Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new wz4(zz4Var, b3));
                        zz4Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = zz4Var.d0;
                        c93 c93Var = c93.g;
                        valueAnimator2.setInterpolator(c93Var);
                        zz4Var.d0.start();
                        ValueAnimator valueAnimator3 = zz4Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        zz4Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new wz4(zz4Var, b2));
                        zz4Var.e0.addListener(new yz4(zz4Var, b4));
                        zz4Var.e0.setDuration(320L);
                        zz4Var.e0.setInterpolator(c93Var);
                        zz4Var.e0.start();
                        return;
                    }
                    zz4Var.W[i2] = iArr2[i2];
                    if (iArr2[i2] != 0) {
                        iArr2[i2] = i;
                    }
                    i2++;
                }
            case 16:
                ((x25) obj).b(null);
                return;
            case 17:
                ((a35) obj).E();
                return;
            case 18:
                r35 r35Var = (r35) obj;
                i11 i11Var = r35Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                i11Var.a = -1L;
                i11Var.b = uptimeMillis;
                if (a.x) {
                    r35Var.i = true;
                    return;
                } else {
                    r35Var.d(1, 0);
                    return;
                }
            case 19:
                l93 l93Var = (l93) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                r35 r35Var2 = (r35) l93Var.b;
                i11 i11Var2 = r35Var2.l;
                if (r35Var2.m) {
                    long j2 = i11Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, i11Var2.b + 1000);
                        i11Var2.a = j;
                    } else {
                        j = j2;
                    }
                } else {
                    i11Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    i11Var2.a = j;
                }
                an.r(((r35) l93Var.b).k);
                an.i3(((r35) l93Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 20:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 21:
                p55 p55Var = ((o55) obj).r;
                j19 j19Var = new j19(p55Var.q1, p55Var.a, null, null, null, p55Var.K0);
                j19Var.D2 = true;
                j19Var.W1 = true;
                p55Var.q1.showDialog(j19Var);
                return;
            case 22:
                c65 c65Var = (c65) obj;
                int i9 = c65.U1;
                if (c65Var.L || c65Var.O1 <= 0) {
                    return;
                }
                ValueAnimator valueAnimator4 = c65Var.S1;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                c65Var.S1 = ofFloat4;
                ofFloat4.addUpdateListener(new y94(c65Var, c65Var.O1, new int[1], b4));
                c65Var.S1.setDuration(250L);
                c65Var.S1.setInterpolator(kb.w);
                c65Var.S1.start();
                return;
            case 23:
                ((ts9) obj).a.F0();
                return;
            case 24:
                s65 s65Var = (s65) obj;
                Drawable drawable = s65Var.T;
                if (drawable != null && !s65Var.e0) {
                    drawable.setAlpha(q28.d4);
                }
                s65Var.a.setAlpha(1.0f);
                if (s65Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) s65Var.getParent()).removeView(s65Var);
                }
                Runnable runnable = s65Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                EditTextBoldCursor editTextBoldCursor = ((n75) obj).q1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            case 26:
                kce kceVar = ((w85) obj).S1;
                if (kceVar != null) {
                    kceVar.O(false);
                    return;
                }
                return;
            case 27:
                ((n85) obj).c();
                return;
            case 28:
                ((t85) obj).invalidateSelf();
                return;
            default:
                v85 v85Var = (v85) obj;
                iib iibVar = v85Var.e;
                if (iibVar != null) {
                    iibVar.d();
                    v85Var.invalidateSelf();
                    return;
                }
                return;
        }
    }
}
