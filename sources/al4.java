// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseIntArray;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class al4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ al4(Object obj, byte b) {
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
                cl4 cl4Var = (cl4) ((bl4) obj).g;
                ArrayList arrayList = cl4Var.h;
                if (t9f.h(t9f.w0).p()) {
                    return;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((xk4) arrayList.get(i3)).e && i3 != 0) {
                        n82 n82Var = cl4Var.M;
                        cl4 cl4Var2 = (cl4) n82Var.e;
                        ArrayList arrayList2 = cl4Var2.h;
                        SparseIntArray sparseIntArray = cl4Var2.p0;
                        int size = arrayList2.size();
                        if (i3 >= 0 && i3 < size) {
                            ArrayList V0 = mk7.w1(t9f.w0).V0();
                            int i4 = sparseIntArray.get(i3);
                            int i5 = ((xk4) arrayList2.get(i3)).a;
                            for (int i6 = i3 - 1; i6 >= 0; i6--) {
                                sparseIntArray.put(i6 + 1, sparseIntArray.get(i6));
                            }
                            sj7 sj7Var = (sj7) V0.remove(i3);
                            sj7Var.f = 0;
                            V0.add(0, sj7Var);
                            sparseIntArray.put(0, i4);
                            arrayList2.add(0, (xk4) arrayList2.remove(i3));
                            ((xk4) arrayList2.get(0)).a = i5;
                            for (int i7 = 0; i7 <= i3; i7++) {
                                ((xk4) arrayList2.get(i7)).a = i7;
                                ((sj7) V0.get(i7)).f = i7;
                            }
                            int i8 = 0;
                            while (i8 <= i3) {
                                if (cl4Var2.O == i8) {
                                    int i9 = i8 == i3 ? 0 : i8 + 1;
                                    cl4Var2.P = i9;
                                    cl4Var2.O = i9;
                                }
                                if (cl4Var2.v0 == i8) {
                                    int i10 = i8 == i3 ? 0 : i8 + 1;
                                    cl4Var2.w0 = i10;
                                    cl4Var2.v0 = i10;
                                }
                                i8++;
                            }
                            n82Var.j(i3, 0);
                            cl4Var2.N.j(((xk4) arrayList2.get(i3)).a, i5);
                            cl4Var2.o();
                            cl4Var2.H = true;
                            cl4Var2.J.setItemAnimator(cl4Var2.x0);
                        }
                        cl4Var.J.B0(0);
                        cl4Var.g();
                        return;
                    }
                    i3++;
                }
                return;
            case 1:
                vl4 vl4Var = (vl4) obj;
                nm.r(vl4Var.r0);
                vl4Var.a.a(false, true);
                return;
            case 2:
                vl4 vl4Var2 = ((kl4) obj).a;
                vl4Var2.h(vl4Var2.I, vl4Var2.J, vl4Var2.L, vl4Var2.K, vl4Var2.H, vl4Var2.N, vl4Var2.x, false);
                return;
            case 3:
                ((FiltersSetupActivity) ((ov) obj).j3).getMessagesController().t3();
                return;
            case 4:
                am4 am4Var = (am4) obj;
                am4Var.s.a();
                am4Var.n.invalidate();
                am4Var.L.o0(true);
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((bl4) obj).g;
                if (!t9f.h(t9f.w0).p()) {
                    ArrayList V02 = filtersSetupActivity.getMessagesController().V0();
                    int i11 = 0;
                    while (true) {
                        if (i11 < V02.size()) {
                            if (!((sj7) V02.get(i11)).d() || i11 == 0) {
                                i11++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList3 = filtersSetupActivity2.getMessagesController().L0;
                                if (i11 >= 0 && i11 < arrayList3.size()) {
                                    arrayList3.add(0, (sj7) arrayList3.remove(i11));
                                    for (int i12 = 0; i12 <= i11; i12++) {
                                        ((sj7) arrayList3.get(i12)).f = i12;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.o0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                v41.b0(filtersSetupActivity).J(R.raw.filter_reorder, nm.X2(fj6.a0("LimitReachedReorderFolder", null, 2131748580, fj6.M0(2131750730, null))), fj6.M0(2131746566, null), 5000, false, new yl4(filtersSetupActivity, b3)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.n0(null);
                return;
            case 6:
                ((CancellationSignal) obj).cancel();
                return;
            case 7:
                mo4 mo4Var = (mo4) obj;
                if (mo4Var.c) {
                    return;
                }
                mo4Var.setLayerType(0, null);
                return;
            case 8:
                ((hq4) obj).invalidate();
                return;
            case 9:
                pq4 pq4Var = (pq4) ((k53) obj).b;
                pq4Var.k.invalidate();
                pq4Var.l.requestLayout();
                return;
            case 10:
                ((nq4) obj).invalidate();
                return;
            case 11:
                cr4 cr4Var = (cr4) ((df) obj).b;
                cr4Var.k();
                cr4Var.j();
                return;
            case 12:
                cr4 cr4Var2 = ((yq4) obj).b;
                cr4Var2.c.dismiss();
                cr4Var2.f.removeAllViews();
                return;
            case 13:
                ((yq4) obj).b.c.dismiss();
                return;
            case 14:
                ps4 ps4Var = (ps4) obj;
                synchronized (ps4Var.c) {
                    if (ps4Var.g == null) {
                        return;
                    }
                    try {
                        at4 d = ps4Var.d();
                        int i13 = d.e;
                        if (i13 == 2) {
                            synchronized (ps4Var.c) {
                            }
                        }
                        if (i13 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i13 + ")");
                        }
                        try {
                            int i14 = tze.a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context = ps4Var.a;
                            at4[] at4VarArr = {d};
                            t4i t4iVar = l6f.a;
                            j4i.a("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface b5 = l6f.a.b(context, at4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = u4i.d(ps4Var.a, d.a);
                                if (d2 == null || b5 == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    zia ziaVar = new zia(b5, zvh.a(d2));
                                    Trace.endSection();
                                    synchronized (ps4Var.c) {
                                        pmh pmhVar = ps4Var.g;
                                        if (pmhVar != null) {
                                            pmhVar.b(ziaVar);
                                        }
                                    }
                                    ps4Var.b();
                                    return;
                                } finally {
                                    int i15 = tze.a;
                                }
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (ps4Var.c) {
                            pmh pmhVar2 = ps4Var.g;
                            if (pmhVar2 != null) {
                                pmhVar2.a(th2);
                            }
                            ps4Var.b();
                            return;
                        }
                    }
                }
            case 15:
                Iterator it = ((cv4) obj).n.iterator();
                if (it.hasNext()) {
                    throw zt6.l(it);
                }
                return;
            case 16:
                e T = LaunchActivity.T();
                ((xv4) obj).dismiss();
                if (T == null || (T instanceof wrf)) {
                    return;
                }
                T.presentFragment(new wrf());
                return;
            case 17:
                bw4 bw4Var = (bw4) obj;
                int i16 = bw4Var.O + 1;
                bw4Var.O = i16;
                int[] c = cw4.c(i16);
                bw4Var.Q = c;
                bw4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bw4Var.T = ofFloat;
                ofFloat.addUpdateListener(new yv4(bw4Var, objArr2 == true ? 1 : 0));
                bw4Var.T.addListener(new aw4(bw4Var, objArr == true ? 1 : 0));
                bw4Var.T.setDuration(320L);
                bw4Var.T.setInterpolator(i63.h);
                bw4Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == bw4Var.a0);
                bw4Var.a0 = i;
                while (true) {
                    int[] iArr2 = bw4Var.V;
                    if (i2 >= iArr2.length) {
                        ValueAnimator valueAnimator = bw4Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bw4Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new yv4(bw4Var, b3));
                        bw4Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = bw4Var.d0;
                        i63 i63Var = i63.g;
                        valueAnimator2.setInterpolator(i63Var);
                        bw4Var.d0.start();
                        ValueAnimator valueAnimator3 = bw4Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bw4Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new yv4(bw4Var, b2));
                        bw4Var.e0.addListener(new aw4(bw4Var, b4));
                        bw4Var.e0.setDuration(320L);
                        bw4Var.e0.setInterpolator(i63Var);
                        bw4Var.e0.start();
                        return;
                    }
                    bw4Var.W[i2] = iArr2[i2];
                    if (iArr2[i2] != 0) {
                        iArr2[i2] = i;
                    }
                    i2++;
                }
            case 18:
                ((zy4) obj).b(null);
                return;
            case 19:
                ((cz4) obj).E();
                return;
            case 20:
                sz4 sz4Var = (sz4) obj;
                h01 h01Var = sz4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                h01Var.a = -1L;
                h01Var.b = uptimeMillis;
                if (a.x) {
                    sz4Var.i = true;
                    return;
                } else {
                    sz4Var.d(1, 0);
                    return;
                }
            case 21:
                r63 r63Var = (r63) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                sz4 sz4Var2 = (sz4) r63Var.b;
                h01 h01Var2 = sz4Var2.l;
                if (sz4Var2.m) {
                    long j2 = h01Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, h01Var2.b + 1000);
                        h01Var2.a = j;
                    } else {
                        j = j2;
                    }
                } else {
                    h01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    h01Var2.a = j;
                }
                nm.r(((sz4) r63Var.b).k);
                nm.i3(((sz4) r63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 22:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 23:
                q15 q15Var = ((p15) obj).r;
                pv8 pv8Var = new pv8(q15Var.q1, q15Var.a, null, null, null, q15Var.K0);
                pv8Var.D2 = true;
                pv8Var.W1 = true;
                q15Var.q1.showDialog(pv8Var);
                return;
            case 24:
                c25 c25Var = (c25) obj;
                int i17 = c25.U1;
                if (c25Var.L || c25Var.O1 <= 0) {
                    return;
                }
                ValueAnimator valueAnimator4 = c25Var.S1;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                c25Var.S1 = ofFloat4;
                ofFloat4.addUpdateListener(new k64(c25Var, c25Var.O1, new int[1], b4));
                c25Var.S1.setDuration(250L);
                c25Var.S1.setInterpolator(ib.w);
                c25Var.S1.start();
                return;
            case 25:
                ((hn9) ((v87) obj).b).C0();
                return;
            case 26:
                t25 t25Var = (t25) obj;
                Drawable drawable = t25Var.T;
                if (drawable != null && !t25Var.e0) {
                    drawable.setAlpha(ex7.d4);
                }
                t25Var.a.setAlpha(1.0f);
                if (t25Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) t25Var.getParent()).removeView(t25Var);
                }
                Runnable runnable = t25Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 27:
                EditTextBoldCursor editTextBoldCursor = ((o35) obj).q1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                return;
            case 28:
                f8f f8fVar = ((x45) obj).S1;
                if (f8fVar != null) {
                    f8fVar.O(false);
                    return;
                }
                return;
            default:
                ((n45) obj).c();
                return;
        }
    }
}
