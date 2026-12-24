// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.location.Location;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x027c A[ADDED_TO_REGION, LOOP:1: B:76:0x027c->B:77:0x027e, LOOP_START, PHI: r11
      0x027c: PHI (r11v5 int) = (r11v0 int), (r11v6 int) binds: [B:75:0x027a, B:77:0x027e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0279  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        char c2;
        char c3;
        int i;
        int i2 = 0;
        switch (this.a) {
            case 0:
                pia piaVar = (pia) this.b;
                piaVar.getNotificationCenter().a(piaVar, xw7.W1);
                piaVar.getNotificationCenter().a(piaVar, xw7.Y1);
                piaVar.getNotificationCenter().a(piaVar, xw7.X1);
                piaVar.getNotificationCenter().a(piaVar, xw7.c2);
                piaVar.getNotificationCenter().a(piaVar, xw7.d2);
                piaVar.getNotificationCenter().a(piaVar, xw7.e2);
                piaVar.getNotificationCenter().a(piaVar, xw7.U1);
                piaVar.getNotificationCenter().a(piaVar, xw7.T1);
                piaVar.getNotificationCenter().a(piaVar, xw7.a2);
                piaVar.getNotificationCenter().a(piaVar, xw7.b2);
                return;
            case 1:
                eq eqVar = (eq) this.b;
                lia liaVar = (lia) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    liaVar.R1(location);
                } else {
                    liaVar.z1();
                }
                eqVar.c();
                return;
            case 2:
                ((SessionsActivity) this.b).m0();
                return;
            case 3:
                ((zoa) this.b).b.S0(1);
                return;
            case 4:
                ((bz3) this.b).setVisibility(8);
                return;
            case 5:
                cqa cqaVar = (cqa) this.b;
                bz3[] bz3VarArr = cqaVar.a;
                if (cqaVar.b != 1) {
                    for (bz3 bz3Var : bz3VarArr) {
                        xxa xxaVar = (xxa) bz3Var.e;
                        xxaVar.setAlpha(1.0f);
                        xxaVar.setScaleX(1.0f);
                        xxaVar.setScaleY(1.0f);
                        ((xxa) bz3Var.f).setAlpha(0.0f);
                    }
                    cqaVar.F = false;
                    bm.h3(cqaVar.H, 4000L);
                    return;
                }
                cqaVar.F = !cqaVar.F;
                int length = bz3VarArr.length;
                while (i2 < length) {
                    bz3 bz3Var2 = bz3VarArr[i2];
                    xxa xxaVar2 = (xxa) bz3Var2.e;
                    xxa xxaVar3 = (xxa) bz3Var2.f;
                    xxaVar2.setPivotX(0.0f);
                    xxaVar3.setPivotX(0.0f);
                    boolean z = cqaVar.F;
                    xxa xxaVar4 = (xxa) bz3Var2.e;
                    if (z) {
                        xxaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        xxaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        xxaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        xxaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i2++;
                }
                bm.h3(cqaVar.H, 4000L);
                return;
            case 6:
                kua kuaVar = ((lra) this.b).I;
                if (kuaVar.o1) {
                    kuaVar.r1(false);
                    return;
                }
                return;
            case 7:
                ((qsa) this.b).a.D1(false);
                return;
            case 8:
                e eVar = ((xsa) this.b).f.h1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 9:
                ((jha) this.b).run();
                return;
            case 10:
                vta vtaVar = (vta) this.b;
                ArrayList arrayList = vtaVar.f;
                if (vtaVar.h) {
                    vtaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((g4a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((g4a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    h4a H1 = vtaVar.y.h1.getMessagesController().H1();
                    ArrayList d = h4a.d(H1.j);
                    int i3 = H1.a;
                    if (arrayList2.size() > (znc.h(i3).p() ? pk7.u1(i3).n4.x2.f() : pk7.u1(i3).n4.w2.f()) || h4a.j(d, arrayList2)) {
                        return;
                    }
                    H1.o(arrayList2);
                    return;
                }
                return;
            case 11:
                ((wta) this.b).F();
                return;
            case 12:
                ((nua) this.b).i();
                return;
            case 13:
                on9 on9Var = (on9) this.b;
                synchronized (((ArrayDeque) on9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) on9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) on9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 14:
                ((oya) this.b).E();
                return;
            case 15:
                ((l0b) this.b).f();
                return;
            case 16:
                ((u2b) this.b).onBackPressed();
                return;
            case 17:
                b4d b4dVar = (b4d) this.b;
                x6d x6dVar = b4dVar.c.p0;
                if (x6dVar != null) {
                    TL_wallet.nftItem nftitem = b4dVar.b;
                    if (x6dVar.B()) {
                        x6dVar.e0(x6dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 18:
                c4d c4dVar = (c4d) this.b;
                x6d x6dVar2 = c4dVar.b.p0;
                if (x6dVar2 != null) {
                    x6dVar2.d0(c4dVar.a);
                    return;
                }
                return;
            case 19:
                n5b n5bVar = (n5b) this.b;
                n5bVar.j0 = false;
                n5bVar.l0 = false;
                n5bVar.b(n5bVar.a0, n5bVar.b0, n5bVar.c0, n5bVar.d0);
                return;
            case 20:
                ((e5b) this.b).invalidateSelf();
                return;
            case 21:
                h5b h5bVar = (h5b) this.b;
                g5b g5bVar = h5bVar.I;
                if (g5bVar != null) {
                    float[] fArr = g5bVar.h;
                    h5b h5bVar2 = g5bVar.a;
                    if (!g5bVar.e && (i = g5bVar.c) != 0) {
                        if (g5bVar.l) {
                            h5bVar2.a();
                        } else {
                            int F = vu8.F(((f5b) g5bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                h5bVar2.a();
                                int i4 = g5bVar.f - 1;
                                g5bVar.f = i4;
                                if (i4 <= 0) {
                                    g5bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (g5bVar.f / g5bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(g5bVar.j * f) > 1.0E-4f || Math.abs(g5bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = g5bVar.j * f;
                                    Objects.requireNonNull(h5bVar2);
                                    h5b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    h5b.d(fArr2, fArr, fArr);
                                    h5b.b(0.0f, 1.0f, g5bVar.k * f * 0.96f, fArr2);
                                    h5b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = g5bVar.i;
                                float[] fArr4 = h5bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = ho4.z(fArr3[i5], f3, pow, f3);
                                    i5++;
                                    c4 = c4;
                                }
                                c2 = c4;
                                float f4 = fArr4[0];
                                float f5 = fArr4[c2];
                                float f6 = fArr4[2];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[c2] = f5;
                                fArr5[2] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[c2] = f8;
                                fArr6[2] = f9;
                                float[] fArr7 = new float[3];
                                h5b.e(fArr5);
                                h5b.c(fArr5, fArr6, fArr7);
                                h5b.e(fArr7);
                                h5b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = g5bVar.f - 1;
                                g5bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(g5bVar.i, 0, h5bVar2.c, 0, 16);
                                    h5bVar2.d = 0.0f;
                                    h5bVar2.e = 0.0f;
                                    g5bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(h5bVar.d) <= 1.0E-4f && Math.abs(h5bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((h5bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(h5bVar.n, 0, h5bVar.c, 0, h5bVar.h[i2], 0);
                                h5bVar.r[i2] = h5bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(h5bVar.s, new p01(h5bVar, (byte) 8));
                            h5bVar.invalidate();
                        }
                        if (h5bVar.isAttachedToWindow()) {
                            return;
                        }
                        bm.h3(h5bVar.J, 16L);
                        return;
                    }
                    h5bVar.a();
                }
                c3 = c2;
                if ((h5bVar.H == null ? c2 : c3) != 0) {
                }
                if (h5bVar.isAttachedToWindow()) {
                }
                break;
            case 22:
                ((i5b) this.b).invalidate();
                return;
            case 23:
                ((m5b) this.b).invalidateSelf();
                return;
            case 24:
                k6b k6bVar = (k6b) this.b;
                jha jhaVar = k6bVar.q0;
                mf0[] mf0VarArr = k6bVar.d;
                if (!mf0VarArr[2 - k6bVar.z0].getImageReceiver().B()) {
                    bm.r(jhaVar);
                    bm.h3(jhaVar, 150L);
                    return;
                }
                q5b q5bVar = k6bVar.c0;
                if (q5bVar != null && q5bVar.b == 1 && k6bVar.isAttachedToWindow()) {
                    bm.r(jhaVar);
                    ValueAnimator valueAnimator = k6bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        k6bVar.p0 = null;
                    }
                    int i7 = 1 - k6bVar.z0;
                    k6bVar.z0 = i7;
                    cd9 x = mf0VarArr[2 - i7].getImageReceiver().x();
                    cd9 x2 = mf0VarArr[k6bVar.z0 + 1].getImageReceiver().x();
                    if (x2 != null && x != null) {
                        x2.P(false, x.p());
                    }
                    k6bVar.e0.b();
                    int i8 = k6bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = k6bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) k6bVar.g0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    k6bVar.e(i8, stargiftattributebackdrop);
                    k6bVar.g(1, (TL_stars.starGiftAttributePattern) k6bVar.f0.b(), true);
                    k6bVar.a();
                    float f10 = k6bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    k6bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new h6b(k6bVar, (byte) 2));
                    k6bVar.p0.addListener(new j6b(k6bVar));
                    k6bVar.p0.setDuration(320L);
                    k6bVar.p0.setInterpolator(a73.h);
                    k6bVar.p0.start();
                    return;
                }
                return;
            case 25:
                fbb fbbVar = (fbb) this.b;
                if (fbbVar.V == null || fbbVar.b0 == -1) {
                    return;
                }
                fbbVar.p1("POSTED_ALIGN");
                fbbVar.V.a();
                return;
            case 26:
                ((ox4) this.b).setPaused(true);
                return;
            case 27:
                ((efa[]) this.b)[0].dismiss();
                return;
            case 28:
                s11.u(((uab) this.b).getContext(), wi6.M0(2131744447, null));
                return;
            default:
                s11.u(((vab) this.b).getContext(), wi6.M0(2131744447, null));
                return;
        }
    }
}
