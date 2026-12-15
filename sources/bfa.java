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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024f A[ADDED_TO_REGION, LOOP:1: B:70:0x024f->B:71:0x0251, LOOP_START, PHI: r10
      0x024f: PHI (r10v5 int) = (r10v0 int), (r10v6 int) binds: [B:69:0x024d, B:71:0x0251] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x024c  */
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
                bm.f3((rea) this.b);
                return;
            case 1:
                ((eeb) this.b).a(null);
                return;
            case 2:
                tga tgaVar = (tga) this.b;
                tgaVar.getNotificationCenter().a(tgaVar, uv7.W1);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.Y1);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.X1);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.c2);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.d2);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.e2);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.U1);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.T1);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.a2);
                tgaVar.getNotificationCenter().a(tgaVar, uv7.b2);
                return;
            case 3:
                eq eqVar = (eq) this.b;
                pga pgaVar = (pga) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    pgaVar.q1(location);
                } else {
                    pgaVar.g1();
                }
                eqVar.c();
                return;
            case 4:
                ((SessionsActivity) this.b).n0();
                return;
            case 5:
                ((bna) this.b).b.R0(1);
                return;
            case 6:
                ((bz3) this.b).setVisibility(8);
                return;
            case 7:
                eoa eoaVar = (eoa) this.b;
                bz3[] bz3VarArr = eoaVar.a;
                if (eoaVar.b != 1) {
                    for (bz3 bz3Var : bz3VarArr) {
                        yva yvaVar = (yva) bz3Var.e;
                        yvaVar.setAlpha(1.0f);
                        yvaVar.setScaleX(1.0f);
                        yvaVar.setScaleY(1.0f);
                        ((yva) bz3Var.f).setAlpha(0.0f);
                    }
                    eoaVar.F = false;
                    bm.g3(eoaVar.H, 4000L);
                    return;
                }
                eoaVar.F = !eoaVar.F;
                int length = bz3VarArr.length;
                while (i2 < length) {
                    bz3 bz3Var2 = bz3VarArr[i2];
                    yva yvaVar2 = (yva) bz3Var2.e;
                    yva yvaVar3 = (yva) bz3Var2.f;
                    yvaVar2.setPivotX(0.0f);
                    yvaVar3.setPivotX(0.0f);
                    boolean z = eoaVar.F;
                    yva yvaVar4 = (yva) bz3Var2.e;
                    if (z) {
                        yvaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        yvaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        yvaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        yvaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i2++;
                }
                bm.g3(eoaVar.H, 4000L);
                return;
            case 8:
                tsa tsaVar = ((npa) this.b).H;
                if (tsaVar.F1) {
                    tsaVar.p1(false);
                    return;
                }
                return;
            case 9:
                ((wqa) this.b).a.E1(false);
                return;
            case 10:
                e eVar = ((era) this.b).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 11:
                ((bfa) this.b).run();
                return;
            case 12:
                esa esaVar = (esa) this.b;
                ArrayList arrayList = esaVar.f;
                if (esaVar.h) {
                    esaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((m2a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((m2a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    n2a F1 = esaVar.y.y1.getMessagesController().F1();
                    ArrayList d = n2a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (ilc.h(i3).p() ? oj7.s1(i3).n4.r2.f() : oj7.s1(i3).n4.q2.f()) || n2a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 13:
                ((fsa) this.b).F();
                return;
            case 14:
                ((wsa) this.b).h();
                return;
            case 15:
                en9 en9Var = (en9) this.b;
                synchronized (((ArrayDeque) en9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) en9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) en9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 16:
                xua xuaVar = (xua) this.b;
                if (xuaVar.g) {
                    return;
                }
                if (xuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = xuaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        xuaVar.c(inputsimbinddiagnosticevent);
                        xuaVar.i = null;
                    }
                    xuaVar.j();
                    return;
                }
                xuaVar.i = null;
                xuaVar.d();
                if (xuaVar.b.isEmpty()) {
                    return;
                }
                xuaVar.a();
                return;
            case 17:
                ((pwa) this.b).E();
                return;
            case 18:
                ((nya) this.b).f();
                return;
            case 19:
                ((a1b) this.b).onBackPressed();
                return;
            case 20:
                v0d v0dVar = (v0d) this.b;
                r3d r3dVar = v0dVar.c.p0;
                if (r3dVar != null) {
                    TL_wallet.nftItem nftitem = v0dVar.b;
                    if (r3dVar.B()) {
                        r3dVar.e0(r3dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                w0d w0dVar = (w0d) this.b;
                r3d r3dVar2 = w0dVar.b.p0;
                if (r3dVar2 != null) {
                    r3dVar2.d0(w0dVar.a);
                    return;
                }
                return;
            case 22:
                t3b t3bVar = (t3b) this.b;
                t3bVar.j0 = false;
                t3bVar.l0 = false;
                t3bVar.b(t3bVar.a0, t3bVar.b0, t3bVar.c0, t3bVar.d0);
                return;
            case 23:
                ((k3b) this.b).invalidateSelf();
                return;
            case 24:
                n3b n3bVar = (n3b) this.b;
                m3b m3bVar = n3bVar.I;
                if (m3bVar != null) {
                    float[] fArr = m3bVar.h;
                    n3b n3bVar2 = m3bVar.a;
                    if (!m3bVar.e && (i = m3bVar.c) != 0) {
                        if (m3bVar.l) {
                            n3bVar2.a();
                        } else {
                            int F = ft8.F(((l3b) m3bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                n3bVar2.a();
                                int i4 = m3bVar.f - 1;
                                m3bVar.f = i4;
                                if (i4 <= 0) {
                                    m3bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (m3bVar.f / m3bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(m3bVar.j * f) > 1.0E-4f || Math.abs(m3bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = m3bVar.j * f;
                                    Objects.requireNonNull(n3bVar2);
                                    n3b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    n3b.d(fArr2, fArr, fArr);
                                    n3b.b(0.0f, 1.0f, m3bVar.k * f * 0.96f, fArr2);
                                    n3b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = m3bVar.i;
                                float[] fArr4 = n3bVar2.c;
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
                                n3b.e(fArr5);
                                n3b.c(fArr5, fArr6, fArr7);
                                n3b.e(fArr7);
                                n3b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = m3bVar.f - 1;
                                m3bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(m3bVar.i, 0, n3bVar2.c, 0, 16);
                                    n3bVar2.d = 0.0f;
                                    n3bVar2.e = 0.0f;
                                    m3bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(n3bVar.d) <= 1.0E-4f && Math.abs(n3bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((n3bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(n3bVar.n, 0, n3bVar.c, 0, n3bVar.h[i2], 0);
                                n3bVar.r[i2] = n3bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(n3bVar.s, new s01(n3bVar, (byte) 8));
                            n3bVar.invalidate();
                        }
                        if (n3bVar.isAttachedToWindow()) {
                            return;
                        }
                        bm.g3(n3bVar.J, 16L);
                        return;
                    }
                    n3bVar.a();
                }
                c3 = c2;
                if ((n3bVar.H == null ? c2 : c3) != 0) {
                }
                if (n3bVar.isAttachedToWindow()) {
                }
                break;
            case 25:
                ((o3b) this.b).invalidate();
                return;
            case 26:
                ((s3b) this.b).invalidateSelf();
                return;
            case 27:
                r4b r4bVar = (r4b) this.b;
                bfa bfaVar = r4bVar.q0;
                mf0[] mf0VarArr = r4bVar.d;
                if (!mf0VarArr[2 - r4bVar.z0].getImageReceiver().C()) {
                    bm.r(bfaVar);
                    bm.g3(bfaVar, 150L);
                    return;
                }
                w3b w3bVar = r4bVar.c0;
                if (w3bVar != null && w3bVar.b == 1 && r4bVar.isAttachedToWindow()) {
                    bm.r(bfaVar);
                    ValueAnimator valueAnimator = r4bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        r4bVar.p0 = null;
                    }
                    int i7 = 1 - r4bVar.z0;
                    r4bVar.z0 = i7;
                    gb9 y = mf0VarArr[2 - i7].getImageReceiver().y();
                    gb9 y2 = mf0VarArr[r4bVar.z0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    r4bVar.e0.b();
                    int i8 = r4bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = r4bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) r4bVar.g0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    r4bVar.e(i8, stargiftattributebackdrop);
                    r4bVar.g(1, (TL_stars.starGiftAttributePattern) r4bVar.f0.b(), true);
                    r4bVar.a();
                    float f10 = r4bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    r4bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new n4b(r4bVar, (byte) 2));
                    r4bVar.p0.addListener(new p4b(r4bVar));
                    r4bVar.p0.setDuration(320L);
                    r4bVar.p0.setInterpolator(f73.h);
                    r4bVar.p0.start();
                    return;
                }
                return;
            case 28:
                m9b m9bVar = (m9b) this.b;
                if (m9bVar.V == null || m9bVar.b0 == -1) {
                    return;
                }
                m9bVar.p1("POSTED_ALIGN");
                m9bVar.V.a();
                return;
            default:
                ((jx4) this.b).setPaused(true);
                return;
        }
    }
}
