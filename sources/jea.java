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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        byte b;
        boolean z;
        int i2;
        byte b2 = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (b2) {
            case 0:
                qfa qfaVar = (qfa) obj;
                qfaVar.getNotificationCenter().a(qfaVar, dv7.W1);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.Y1);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.X1);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.c2);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.d2);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.e2);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.U1);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.T1);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.a2);
                qfaVar.getNotificationCenter().a(qfaVar, dv7.b2);
                return;
            case 1:
                dq dqVar = (dq) obj;
                mfa mfaVar = (mfa) dqVar.a;
                Location location = (Location) dqVar.f;
                if (location != null) {
                    mfaVar.S(location);
                } else {
                    mfaVar.M();
                }
                dqVar.c();
                return;
            case 2:
                ((SessionsActivity) obj).m0();
                return;
            case 3:
                ((sla) obj).b.R0(1);
                return;
            case 4:
                ((my3) obj).setVisibility(8);
                return;
            case 5:
                vma vmaVar = (vma) obj;
                my3[] my3VarArr = vmaVar.a;
                if (vmaVar.b != 1) {
                    for (my3 my3Var : my3VarArr) {
                        qua quaVar = (qua) my3Var.e;
                        quaVar.setAlpha(1.0f);
                        quaVar.setScaleX(1.0f);
                        quaVar.setScaleY(1.0f);
                        ((qua) my3Var.f).setAlpha(0.0f);
                    }
                    vmaVar.F = false;
                    bm.g3(vmaVar.H, 4000L);
                    return;
                }
                vmaVar.F = !vmaVar.F;
                int length = my3VarArr.length;
                while (i3 < length) {
                    my3 my3Var2 = my3VarArr[i3];
                    qua quaVar2 = (qua) my3Var2.e;
                    qua quaVar3 = (qua) my3Var2.f;
                    quaVar2.setPivotX(0.0f);
                    quaVar3.setPivotX(0.0f);
                    boolean z2 = vmaVar.F;
                    qua quaVar4 = (qua) my3Var2.e;
                    if (z2) {
                        quaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        quaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        quaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        quaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i3++;
                }
                bm.g3(vmaVar.H, 4000L);
                return;
            case 6:
                kra kraVar = ((foa) obj).H;
                if (kraVar.F1) {
                    kraVar.p1(false);
                    return;
                }
                return;
            case 7:
                ((opa) obj).a.E1(false);
                return;
            case 8:
                e eVar = ((vpa) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 9:
                ((jea) obj).run();
                return;
            case 10:
                vqa vqaVar = (vqa) obj;
                ArrayList arrayList = vqaVar.f;
                if (vqaVar.h) {
                    vqaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i3 < arrayList.size()) {
                        if (((j1a) arrayList.get(i3)).b) {
                            arrayList2.add(Long.valueOf(((j1a) arrayList.get(i3)).a));
                        }
                        i3++;
                    }
                    k1a F1 = vqaVar.y.y1.getMessagesController().F1();
                    ArrayList d = k1a.d(F1.j);
                    int i4 = F1.a;
                    if (arrayList2.size() > (njc.h(i4).p() ? xi7.s1(i4).n4.t2.f() : xi7.s1(i4).n4.s2.f()) || k1a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 11:
                ((wqa) obj).F();
                return;
            case 12:
                ((ora) obj).h();
                return;
            case 13:
                kv9 kv9Var = (kv9) obj;
                synchronized (((ArrayDeque) kv9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) kv9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) kv9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 14:
                qta qtaVar = (qta) obj;
                if (qtaVar.g) {
                    return;
                }
                if (qtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = qtaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        qtaVar.c(inputsimbinddiagnosticevent);
                        qtaVar.i = null;
                    }
                    qtaVar.j();
                    return;
                }
                qtaVar.i = null;
                qtaVar.d();
                if (qtaVar.b.isEmpty()) {
                    return;
                }
                qtaVar.a();
                return;
            case 15:
                ((hva) obj).E();
                return;
            case 16:
                ((exa) obj).e();
                return;
            case 17:
                ((qza) obj).onBackPressed();
                return;
            case 18:
                xyc xycVar = (xyc) obj;
                t1d t1dVar = xycVar.c.p0;
                if (t1dVar != null) {
                    TL_wallet.nftItem nftitem = xycVar.b;
                    if (t1dVar.B()) {
                        t1dVar.e0(t1dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 19:
                yyc yycVar = (yyc) obj;
                t1d t1dVar2 = yycVar.b.p0;
                if (t1dVar2 != null) {
                    t1dVar2.d0(yycVar.a);
                    return;
                }
                return;
            case 20:
                g2b g2bVar = (g2b) obj;
                g2bVar.i0 = false;
                g2bVar.k0 = false;
                g2bVar.a(g2bVar.a0, g2bVar.b0, g2bVar.c0, g2bVar.d0);
                return;
            case 21:
                ((x1b) obj).invalidateSelf();
                return;
            case 22:
                a2b a2bVar = (a2b) obj;
                z1b z1bVar = a2bVar.I;
                if (z1bVar != null) {
                    float[] fArr = z1bVar.h;
                    a2b a2bVar2 = z1bVar.a;
                    if (!z1bVar.e && (i2 = z1bVar.c) != 0) {
                        if (z1bVar.l) {
                            a2bVar2.a();
                        } else {
                            int F = js8.F(((y1b) z1bVar.b.get(i2 - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                i = 6;
                                b = 9;
                                a2bVar2.a();
                                int i5 = z1bVar.f - 1;
                                z1bVar.f = i5;
                                if (i5 <= 0) {
                                    z1bVar.b();
                                }
                            } else if (F == 3) {
                                char c2 = 2;
                                i = 6;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (z1bVar.f / z1bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(z1bVar.j * f) > 1.0E-4f || Math.abs(z1bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    b = 9;
                                    float f2 = z1bVar.j * f;
                                    Objects.requireNonNull(a2bVar2);
                                    a2b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    a2b.d(fArr2, fArr, fArr);
                                    a2b.b(0.0f, 1.0f, z1bVar.k * f * 0.96f, fArr2);
                                    a2b.d(fArr2, fArr, fArr);
                                } else {
                                    b = 9;
                                }
                                float[] fArr3 = z1bVar.i;
                                float[] fArr4 = a2bVar2.c;
                                int i6 = 0;
                                while (i6 < 16) {
                                    float f3 = fArr[i6];
                                    fArr4[i6] = bh4.A(fArr3[i6], f3, pow, f3);
                                    i6++;
                                    c2 = c2;
                                }
                                c = c2;
                                float f4 = fArr4[0];
                                float f5 = fArr4[1];
                                float f6 = fArr4[c];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[1] = f5;
                                fArr5[c] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[1] = f8;
                                fArr6[c] = f9;
                                float[] fArr7 = new float[3];
                                a2b.e(fArr5);
                                a2b.c(fArr5, fArr6, fArr7);
                                a2b.e(fArr7);
                                a2b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[c] = fArr5[c];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[c];
                                fArr4[8] = fArr7[0];
                                fArr4[b] = fArr7[1];
                                fArr4[10] = fArr7[c];
                                int i7 = z1bVar.f - 1;
                                z1bVar.f = i7;
                                if (i7 <= 0) {
                                    System.arraycopy(z1bVar.i, 0, a2bVar2.c, 0, 16);
                                    a2bVar2.d = 0.0f;
                                    a2bVar2.e = 0.0f;
                                    z1bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    i = 6;
                    b = 9;
                } else {
                    c = 2;
                    i = 6;
                    b = 9;
                    if (Math.abs(a2bVar.d) <= 1.0E-4f && Math.abs(a2bVar.e) <= 1.0E-4f) {
                        z = false;
                        if (a2bVar.H == null ? z : true) {
                            int i8 = i;
                            while (i3 < i8) {
                                Matrix.multiplyMV(a2bVar.n, 0, a2bVar.c, 0, a2bVar.h[i3], 0);
                                a2bVar.r[i3] = a2bVar.n[c];
                                i3++;
                            }
                            Arrays.sort(a2bVar.s, new s01(a2bVar, b));
                            a2bVar.invalidate();
                        }
                        if (a2bVar.isAttachedToWindow()) {
                            return;
                        }
                        bm.g3(a2bVar.J, 16L);
                        return;
                    }
                    a2bVar.a();
                }
                z = true;
                if (a2bVar.H == null ? z : true) {
                }
                if (a2bVar.isAttachedToWindow()) {
                }
                break;
            case 23:
                ((b2b) obj).invalidate();
                return;
            case 24:
                ((f2b) obj).invalidateSelf();
                return;
            case 25:
                d3b d3bVar = (d3b) obj;
                jea jeaVar = d3bVar.q0;
                lf0[] lf0VarArr = d3bVar.d;
                if (!lf0VarArr[2 - d3bVar.z0].getImageReceiver().C()) {
                    bm.r(jeaVar);
                    bm.g3(jeaVar, 150L);
                    return;
                }
                j2b j2bVar = d3bVar.c0;
                if (j2bVar != null && j2bVar.b == 1 && d3bVar.isAttachedToWindow()) {
                    bm.r(jeaVar);
                    ValueAnimator valueAnimator = d3bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        d3bVar.p0 = null;
                    }
                    int i9 = 1 - d3bVar.z0;
                    d3bVar.z0 = i9;
                    ia9 y = lf0VarArr[2 - i9].getImageReceiver().y();
                    ia9 y2 = lf0VarArr[d3bVar.z0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    d3bVar.e0.b();
                    int i10 = d3bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = d3bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d3bVar.g0.b();
                    stargiftattributebackdropArr[i10] = stargiftattributebackdrop;
                    d3bVar.e(i10, stargiftattributebackdrop);
                    d3bVar.g(1, (TL_stars.starGiftAttributePattern) d3bVar.f0.b(), true);
                    d3bVar.a();
                    float f10 = d3bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    d3bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new a3b(d3bVar, (byte) 2));
                    d3bVar.p0.addListener(new c3b(d3bVar));
                    d3bVar.p0.setDuration(320L);
                    d3bVar.p0.setInterpolator(t63.h);
                    d3bVar.p0.start();
                    return;
                }
                return;
            case 26:
                y7b y7bVar = (y7b) obj;
                if (y7bVar.V == null || y7bVar.b0 == -1) {
                    return;
                }
                y7bVar.o1("POSTED_ALIGN");
                y7bVar.V.a();
                return;
            case 27:
                ((tw4) obj).setPaused(true);
                return;
            case 28:
                ((fca[]) obj)[0].dismiss();
                return;
            default:
                v11.u(((m7b) obj).getContext(), kh6.M0(2131744556, null));
                return;
        }
    }
}
