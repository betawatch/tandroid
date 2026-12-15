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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class afa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ afa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0259 A[ADDED_TO_REGION, LOOP:1: B:72:0x0259->B:73:0x025b, LOOP_START, PHI: r10
      0x0259: PHI (r10v5 int) = (r10v0 int), (r10v6 int) binds: [B:71:0x0257, B:73:0x025b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0256  */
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
                ((ceb) this.b).a(null);
                return;
            case 1:
                rga rgaVar = (rga) this.b;
                rgaVar.getNotificationCenter().a(rgaVar, sv7.W1);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.Y1);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.X1);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.c2);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.d2);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.e2);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.U1);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.T1);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.a2);
                rgaVar.getNotificationCenter().a(rgaVar, sv7.b2);
                return;
            case 2:
                eq eqVar = (eq) this.b;
                nga ngaVar = (nga) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    ngaVar.q1(location);
                } else {
                    ngaVar.g1();
                }
                eqVar.c();
                return;
            case 3:
                ((SessionsActivity) this.b).n0();
                return;
            case 4:
                ((zma) this.b).b.R0(1);
                return;
            case 5:
                ((bz3) this.b).setVisibility(8);
                return;
            case 6:
                coa coaVar = (coa) this.b;
                bz3[] bz3VarArr = coaVar.a;
                if (coaVar.b != 1) {
                    for (bz3 bz3Var : bz3VarArr) {
                        wva wvaVar = (wva) bz3Var.e;
                        wvaVar.setAlpha(1.0f);
                        wvaVar.setScaleX(1.0f);
                        wvaVar.setScaleY(1.0f);
                        ((wva) bz3Var.f).setAlpha(0.0f);
                    }
                    coaVar.F = false;
                    bm.g3(coaVar.H, 4000L);
                    return;
                }
                coaVar.F = !coaVar.F;
                int length = bz3VarArr.length;
                while (i2 < length) {
                    bz3 bz3Var2 = bz3VarArr[i2];
                    wva wvaVar2 = (wva) bz3Var2.e;
                    wva wvaVar3 = (wva) bz3Var2.f;
                    wvaVar2.setPivotX(0.0f);
                    wvaVar3.setPivotX(0.0f);
                    boolean z = coaVar.F;
                    wva wvaVar4 = (wva) bz3Var2.e;
                    if (z) {
                        wvaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        wvaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        wvaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        wvaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i2++;
                }
                bm.g3(coaVar.H, 4000L);
                return;
            case 7:
                rsa rsaVar = ((lpa) this.b).H;
                if (rsaVar.F1) {
                    rsaVar.p1(false);
                    return;
                }
                return;
            case 8:
                ((uqa) this.b).a.E1(false);
                return;
            case 9:
                e eVar = ((cra) this.b).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 10:
                ((afa) this.b).run();
                return;
            case 11:
                csa csaVar = (csa) this.b;
                ArrayList arrayList = csaVar.f;
                if (csaVar.h) {
                    csaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((k2a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((k2a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    l2a F1 = csaVar.y.y1.getMessagesController().F1();
                    ArrayList d = l2a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (glc.h(i3).p() ? mj7.s1(i3).n4.r2.f() : mj7.s1(i3).n4.q2.f()) || l2a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 12:
                ((dsa) this.b).F();
                return;
            case 13:
                ((usa) this.b).h();
                return;
            case 14:
                cn9 cn9Var = (cn9) this.b;
                synchronized (((ArrayDeque) cn9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) cn9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) cn9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 15:
                vua vuaVar = (vua) this.b;
                if (vuaVar.g) {
                    return;
                }
                if (vuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = vuaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        vuaVar.c(inputsimbinddiagnosticevent);
                        vuaVar.i = null;
                    }
                    vuaVar.j();
                    return;
                }
                vuaVar.i = null;
                vuaVar.d();
                if (vuaVar.b.isEmpty()) {
                    return;
                }
                vuaVar.a();
                return;
            case 16:
                ((nwa) this.b).E();
                return;
            case 17:
                ((lya) this.b).f();
                return;
            case 18:
                ((y0b) this.b).onBackPressed();
                return;
            case 19:
                t0d t0dVar = (t0d) this.b;
                p3d p3dVar = t0dVar.c.p0;
                if (p3dVar != null) {
                    TL_wallet.nftItem nftitem = t0dVar.b;
                    if (p3dVar.B()) {
                        p3dVar.e0(p3dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 20:
                u0d u0dVar = (u0d) this.b;
                p3d p3dVar2 = u0dVar.b.p0;
                if (p3dVar2 != null) {
                    p3dVar2.d0(u0dVar.a);
                    return;
                }
                return;
            case 21:
                r3b r3bVar = (r3b) this.b;
                r3bVar.j0 = false;
                r3bVar.l0 = false;
                r3bVar.b(r3bVar.a0, r3bVar.b0, r3bVar.c0, r3bVar.d0);
                return;
            case 22:
                ((i3b) this.b).invalidateSelf();
                return;
            case 23:
                l3b l3bVar = (l3b) this.b;
                k3b k3bVar = l3bVar.I;
                if (k3bVar != null) {
                    float[] fArr = k3bVar.h;
                    l3b l3bVar2 = k3bVar.a;
                    if (!k3bVar.e && (i = k3bVar.c) != 0) {
                        if (k3bVar.l) {
                            l3bVar2.a();
                        } else {
                            int F = dt8.F(((j3b) k3bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                l3bVar2.a();
                                int i4 = k3bVar.f - 1;
                                k3bVar.f = i4;
                                if (i4 <= 0) {
                                    k3bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (k3bVar.f / k3bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(k3bVar.j * f) > 1.0E-4f || Math.abs(k3bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = k3bVar.j * f;
                                    Objects.requireNonNull(l3bVar2);
                                    l3b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    l3b.d(fArr2, fArr, fArr);
                                    l3b.b(0.0f, 1.0f, k3bVar.k * f * 0.96f, fArr2);
                                    l3b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = k3bVar.i;
                                float[] fArr4 = l3bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = jo4.z(fArr3[i5], f3, pow, f3);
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
                                l3b.e(fArr5);
                                l3b.c(fArr5, fArr6, fArr7);
                                l3b.e(fArr7);
                                l3b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = k3bVar.f - 1;
                                k3bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(k3bVar.i, 0, l3bVar2.c, 0, 16);
                                    l3bVar2.d = 0.0f;
                                    l3bVar2.e = 0.0f;
                                    k3bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(l3bVar.d) <= 1.0E-4f && Math.abs(l3bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((l3bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(l3bVar.n, 0, l3bVar.c, 0, l3bVar.h[i2], 0);
                                l3bVar.r[i2] = l3bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(l3bVar.s, new s01(l3bVar, (byte) 8));
                            l3bVar.invalidate();
                        }
                        if (l3bVar.isAttachedToWindow()) {
                            return;
                        }
                        bm.g3(l3bVar.J, 16L);
                        return;
                    }
                    l3bVar.a();
                }
                c3 = c2;
                if ((l3bVar.H == null ? c2 : c3) != 0) {
                }
                if (l3bVar.isAttachedToWindow()) {
                }
                break;
            case 24:
                ((m3b) this.b).invalidate();
                return;
            case 25:
                ((q3b) this.b).invalidateSelf();
                return;
            case 26:
                p4b p4bVar = (p4b) this.b;
                afa afaVar = p4bVar.q0;
                mf0[] mf0VarArr = p4bVar.d;
                if (!mf0VarArr[2 - p4bVar.z0].getImageReceiver().C()) {
                    bm.r(afaVar);
                    bm.g3(afaVar, 150L);
                    return;
                }
                u3b u3bVar = p4bVar.c0;
                if (u3bVar != null && u3bVar.b == 1 && p4bVar.isAttachedToWindow()) {
                    bm.r(afaVar);
                    ValueAnimator valueAnimator = p4bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        p4bVar.p0 = null;
                    }
                    int i7 = 1 - p4bVar.z0;
                    p4bVar.z0 = i7;
                    eb9 y = mf0VarArr[2 - i7].getImageReceiver().y();
                    eb9 y2 = mf0VarArr[p4bVar.z0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    p4bVar.e0.b();
                    int i8 = p4bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = p4bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) p4bVar.g0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    p4bVar.e(i8, stargiftattributebackdrop);
                    p4bVar.g(1, (TL_stars.starGiftAttributePattern) p4bVar.f0.b(), true);
                    p4bVar.a();
                    float f10 = p4bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    p4bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new l4b(p4bVar, (byte) 2));
                    p4bVar.p0.addListener(new n4b(p4bVar));
                    p4bVar.p0.setDuration(320L);
                    p4bVar.p0.setInterpolator(f73.h);
                    p4bVar.p0.start();
                    return;
                }
                return;
            case 27:
                k9b k9bVar = (k9b) this.b;
                if (k9bVar.V == null || k9bVar.b0 == -1) {
                    return;
                }
                k9bVar.p1("POSTED_ALIGN");
                k9bVar.V.a();
                return;
            case 28:
                ((hx4) this.b).setPaused(true);
                return;
            default:
                ((gda[]) this.b)[0].dismiss();
                return;
        }
    }
}
