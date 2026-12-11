// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0290 A[ADDED_TO_REGION, LOOP:1: B:78:0x0290->B:79:0x0292, LOOP_START, PHI: r11
      0x0290: PHI (r11v5 int) = (r11v0 int), (r11v6 int) binds: [B:77:0x028e, B:79:0x0292] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x028d  */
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
                ((SessionsActivity) this.b).n0();
                return;
            case 1:
                ((lla) this.b).b.R0(1);
                return;
            case 2:
                ((ky3) this.b).setVisibility(8);
                return;
            case 3:
                oma omaVar = (oma) this.b;
                ky3[] ky3VarArr = omaVar.a;
                if (omaVar.b != 1) {
                    for (ky3 ky3Var : ky3VarArr) {
                        kua kuaVar = (kua) ky3Var.e;
                        kuaVar.setAlpha(1.0f);
                        kuaVar.setScaleX(1.0f);
                        kuaVar.setScaleY(1.0f);
                        ((kua) ky3Var.f).setAlpha(0.0f);
                    }
                    omaVar.F = false;
                    am.g3(omaVar.H, 4000L);
                    return;
                }
                omaVar.F = !omaVar.F;
                int length = ky3VarArr.length;
                while (i2 < length) {
                    ky3 ky3Var2 = ky3VarArr[i2];
                    kua kuaVar2 = (kua) ky3Var2.e;
                    kua kuaVar3 = (kua) ky3Var2.f;
                    kuaVar2.setPivotX(0.0f);
                    kuaVar3.setPivotX(0.0f);
                    boolean z = omaVar.F;
                    kua kuaVar4 = (kua) ky3Var2.e;
                    if (z) {
                        kuaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        kuaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        kuaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        kuaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i2++;
                }
                am.g3(omaVar.H, 4000L);
                return;
            case 4:
                era eraVar = ((zna) this.b).H;
                if (eraVar.F1) {
                    eraVar.p1(false);
                    return;
                }
                return;
            case 5:
                ((hpa) this.b).a.E1(false);
                return;
            case 6:
                e eVar = ((ppa) this.b).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 7:
                ((jia) this.b).run();
                return;
            case 8:
                pqa pqaVar = (pqa) this.b;
                ArrayList arrayList = pqaVar.f;
                if (pqaVar.h) {
                    pqaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((a1a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((a1a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    b1a F1 = pqaVar.y.y1.getMessagesController().F1();
                    ArrayList d = b1a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (djc.h(i3).p() ? li7.s1(i3).n4.s2.f() : li7.s1(i3).n4.r2.f()) || b1a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 9:
                ((qqa) this.b).F();
                return;
            case 10:
                ((hra) this.b).h();
                return;
            case 11:
                op9 op9Var = (op9) this.b;
                synchronized (((ArrayDeque) op9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) op9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) op9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 12:
                jta jtaVar = (jta) this.b;
                if (jtaVar.g) {
                    return;
                }
                if (jtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = jtaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        jtaVar.c(inputsimbinddiagnosticevent);
                        jtaVar.i = null;
                    }
                    jtaVar.j();
                    return;
                }
                jtaVar.i = null;
                jtaVar.d();
                if (jtaVar.b.isEmpty()) {
                    return;
                }
                jtaVar.a();
                return;
            case 13:
                ((bva) this.b).E();
                return;
            case 14:
                ((ywa) this.b).e();
                return;
            case 15:
                ((kza) this.b).onBackPressed();
                return;
            case 16:
                qyc qycVar = (qyc) this.b;
                k1d k1dVar = qycVar.c.p0;
                if (k1dVar != null) {
                    TL_wallet.nftItem nftitem = qycVar.b;
                    if (k1dVar.B()) {
                        k1dVar.e0(k1dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ryc rycVar = (ryc) this.b;
                k1d k1dVar2 = rycVar.b.p0;
                if (k1dVar2 != null) {
                    k1dVar2.d0(rycVar.a);
                    return;
                }
                return;
            case 18:
                b2b b2bVar = (b2b) this.b;
                b2bVar.i0 = false;
                b2bVar.k0 = false;
                b2bVar.a(b2bVar.a0, b2bVar.b0, b2bVar.c0, b2bVar.d0);
                return;
            case 19:
                ((s1b) this.b).invalidateSelf();
                return;
            case 20:
                v1b v1bVar = (v1b) this.b;
                u1b u1bVar = v1bVar.I;
                if (u1bVar != null) {
                    float[] fArr = u1bVar.h;
                    v1b v1bVar2 = u1bVar.a;
                    if (!u1bVar.e && (i = u1bVar.c) != 0) {
                        if (u1bVar.l) {
                            v1bVar2.a();
                        } else {
                            int F = zr8.F(((t1b) u1bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                v1bVar2.a();
                                int i4 = u1bVar.f - 1;
                                u1bVar.f = i4;
                                if (i4 <= 0) {
                                    u1bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (u1bVar.f / u1bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(u1bVar.j * f) > 1.0E-4f || Math.abs(u1bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = u1bVar.j * f;
                                    Objects.requireNonNull(v1bVar2);
                                    v1b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    v1b.d(fArr2, fArr, fArr);
                                    v1b.b(0.0f, 1.0f, u1bVar.k * f * 0.96f, fArr2);
                                    v1b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = u1bVar.i;
                                float[] fArr4 = v1bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = ah4.A(fArr3[i5], f3, pow, f3);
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
                                v1b.e(fArr5);
                                v1b.c(fArr5, fArr6, fArr7);
                                v1b.e(fArr7);
                                v1b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = u1bVar.f - 1;
                                u1bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(u1bVar.i, 0, v1bVar2.c, 0, 16);
                                    v1bVar2.d = 0.0f;
                                    v1bVar2.e = 0.0f;
                                    u1bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(v1bVar.d) <= 1.0E-4f && Math.abs(v1bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((v1bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(v1bVar.n, 0, v1bVar.c, 0, v1bVar.h[i2], 0);
                                v1bVar.r[i2] = v1bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(v1bVar.s, new s01(v1bVar, (byte) 8));
                            v1bVar.invalidate();
                        }
                        if (v1bVar.isAttachedToWindow()) {
                            return;
                        }
                        am.g3(v1bVar.J, 16L);
                        return;
                    }
                    v1bVar.a();
                }
                c3 = c2;
                if ((v1bVar.H == null ? c2 : c3) != 0) {
                }
                if (v1bVar.isAttachedToWindow()) {
                }
                break;
            case 21:
                ((w1b) this.b).invalidate();
                return;
            case 22:
                ((a2b) this.b).invalidateSelf();
                return;
            case 23:
                z2b z2bVar = (z2b) this.b;
                jia jiaVar = z2bVar.q0;
                lf0[] lf0VarArr = z2bVar.d;
                if (!lf0VarArr[2 - z2bVar.z0].getImageReceiver().C()) {
                    am.r(jiaVar);
                    am.g3(jiaVar, 150L);
                    return;
                }
                e2b e2bVar = z2bVar.c0;
                if (e2bVar != null && e2bVar.b == 1 && z2bVar.isAttachedToWindow()) {
                    am.r(jiaVar);
                    ValueAnimator valueAnimator = z2bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        z2bVar.p0 = null;
                    }
                    int i7 = 1 - z2bVar.z0;
                    z2bVar.z0 = i7;
                    z99 y = lf0VarArr[2 - i7].getImageReceiver().y();
                    z99 y2 = lf0VarArr[z2bVar.z0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    z2bVar.e0.b();
                    int i8 = z2bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = z2bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) z2bVar.g0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    z2bVar.e(i8, stargiftattributebackdrop);
                    z2bVar.g(1, (TL_stars.starGiftAttributePattern) z2bVar.f0.b(), true);
                    z2bVar.a();
                    float f10 = z2bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    z2bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new v2b(z2bVar, (byte) 2));
                    z2bVar.p0.addListener(new x2b(z2bVar));
                    z2bVar.p0.setDuration(320L);
                    z2bVar.p0.setInterpolator(r63.h);
                    z2bVar.p0.start();
                    return;
                }
                return;
            case 24:
                t7b t7bVar = (t7b) this.b;
                if (t7bVar.V == null || t7bVar.b0 == -1) {
                    return;
                }
                t7bVar.p1("POSTED_ALIGN");
                t7bVar.V.a();
                return;
            case 25:
                ((rw4) this.b).setPaused(true);
                return;
            case 26:
                ((yba[]) this.b)[0].dismiss();
                return;
            case 27:
                v11.u(((i7b) this.b).getContext(), jh6.M0(2131744542, null));
                return;
            case 28:
                v11.u(((j7b) this.b).getContext(), jh6.M0(2131744542, null));
                return;
            default:
                cab cabVar = (cab) this.b;
                cabVar.n0.a(cabVar.k0.f0, cabVar.l0.isAttachedToWindow());
                return;
        }
    }
}
