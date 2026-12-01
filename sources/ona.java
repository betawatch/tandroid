// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ona implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ona(ay3 ay3Var, int i) {
        this.a = (byte) 23;
        this.b = ay3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02f3 A[ADDED_TO_REGION, LOOP:1: B:100:0x02f3->B:101:0x02f5, LOOP_START, PHI: r8
      0x02f3: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:99:0x02f1, B:101:0x02f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ed  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        char c;
        char c2;
        int i;
        boolean z3 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                qna qnaVar = (qna) this.b;
                ArrayList arrayList = qnaVar.f;
                if (qnaVar.h) {
                    qnaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((gy9) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((gy9) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    hy9 F1 = qnaVar.y.y1.getMessagesController().F1();
                    ArrayList d = hy9.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (dgc.h(i3).p() ? fg7.s1(i3).l4.r2.f() : fg7.s1(i3).l4.q2.f()) || hy9.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 1:
                ((rna) this.b).F();
                return;
            case 2:
                ((joa) this.b).h();
                return;
            case 3:
                is9 is9Var = (is9) this.b;
                synchronized (((ArrayDeque) is9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) is9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) is9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 4:
                ((wra) this.b).V();
                return;
            case 5:
                return;
            case 6:
                ((uta) this.b).e();
                return;
            case 7:
                ((fwa) this.b).onBackPressed();
                return;
            case 8:
                mvc mvcVar = (mvc) this.b;
                iyc iycVar = mvcVar.c.p0;
                if (iycVar != null) {
                    TL_wallet.nftItem nftitem = mvcVar.b;
                    if (iycVar.B()) {
                        iycVar.e0(iycVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 9:
                nvc nvcVar = (nvc) this.b;
                iyc iycVar2 = nvcVar.b.p0;
                if (iycVar2 != null) {
                    iycVar2.d0(nvcVar.a);
                    return;
                }
                return;
            case 10:
                wya wyaVar = (wya) this.b;
                wyaVar.i0 = false;
                wyaVar.k0 = false;
                wyaVar.a(wyaVar.a0, wyaVar.b0, wyaVar.c0, wyaVar.d0);
                return;
            case 11:
                ((nya) this.b).invalidateSelf();
                return;
            case 12:
                qya qyaVar = (qya) this.b;
                pya pyaVar = qyaVar.I;
                if (pyaVar != null) {
                    float[] fArr = pyaVar.h;
                    qya qyaVar2 = pyaVar.a;
                    if (!pyaVar.e && (i = pyaVar.c) != 0) {
                        if (pyaVar.l) {
                            qyaVar2.a();
                        } else {
                            int F = zo8.F(((oya) pyaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c3 = 2;
                                z = true;
                                qyaVar2.a();
                                int i4 = pyaVar.f - 1;
                                pyaVar.f = i4;
                                c2 = c3;
                                if (i4 <= 0) {
                                    pyaVar.b();
                                    c2 = c3;
                                }
                            } else if (F == 3) {
                                char c4 = 2;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (pyaVar.f / pyaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(pyaVar.j * f) > 1.0E-4f || Math.abs(pyaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = pyaVar.j * f;
                                    Objects.requireNonNull(qyaVar2);
                                    qya.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    qya.d(fArr2, fArr, fArr);
                                    qya.b(0.0f, 1.0f, pyaVar.k * f * 0.96f, fArr2);
                                    qya.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = pyaVar.i;
                                float[] fArr4 = qyaVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = nf4.A(fArr3[i5], f3, pow, f3);
                                    i5++;
                                    z3 = z3;
                                }
                                z = z3;
                                float f4 = fArr4[0];
                                float f5 = fArr4[z ? 1 : 0];
                                float f6 = fArr4[2];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[z ? 1 : 0] = f5;
                                fArr5[2] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[z ? 1 : 0] = f8;
                                fArr6[2] = f9;
                                float[] fArr7 = new float[3];
                                qya.e(fArr5);
                                qya.c(fArr5, fArr6, fArr7);
                                qya.e(fArr7);
                                qya.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[z ? 1 : 0] = fArr5[z ? 1 : 0];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[z ? 1 : 0];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[z ? 1 : 0];
                                fArr4[10] = fArr7[2];
                                int i6 = pyaVar.f - 1;
                                pyaVar.f = i6;
                                c2 = c4;
                                if (i6 <= 0) {
                                    System.arraycopy(pyaVar.i, 0, qyaVar2.c, 0, 16);
                                    qyaVar2.d = 0.0f;
                                    qyaVar2.e = 0.0f;
                                    pyaVar.b();
                                    c2 = c4;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z = true;
                } else {
                    char c5 = 2;
                    z = true;
                    if (Math.abs(qyaVar.d) <= 1.0E-4f && Math.abs(qyaVar.e) <= 1.0E-4f) {
                        z2 = false;
                        c = c5;
                        if (qyaVar.H == null ? z : z2) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(qyaVar.n, 0, qyaVar.c, 0, qyaVar.h[i2], 0);
                                qyaVar.r[i2] = qyaVar.n[c];
                                i2++;
                            }
                            Arrays.sort(qyaVar.s, new vz0(qyaVar, (byte) 7));
                            qyaVar.invalidate();
                        }
                        if (qyaVar.isAttachedToWindow()) {
                            return;
                        }
                        gl.e3(qyaVar.J, 16L);
                        return;
                    }
                    qyaVar.a();
                    c2 = c5;
                }
                z2 = z ? 1 : 0;
                c = c2;
                if (qyaVar.H == null ? z : z2) {
                }
                if (qyaVar.isAttachedToWindow()) {
                }
                break;
            case 13:
                ((rya) this.b).invalidate();
                return;
            case 14:
                ((vya) this.b).invalidateSelf();
                return;
            case 15:
                tza tzaVar = (tza) this.b;
                ona onaVar = tzaVar.p0;
                ne0[] ne0VarArr = tzaVar.d;
                if (!ne0VarArr[2 - tzaVar.y0].getImageReceiver().C()) {
                    gl.r(onaVar);
                    gl.e3(onaVar, 150L);
                    return;
                }
                zya zyaVar = tzaVar.b0;
                if (zyaVar != null && zyaVar.b == 1 && tzaVar.isAttachedToWindow()) {
                    gl.r(onaVar);
                    ValueAnimator valueAnimator = tzaVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        tzaVar.o0 = null;
                    }
                    int i7 = 1 - tzaVar.y0;
                    tzaVar.y0 = i7;
                    t69 y = ne0VarArr[2 - i7].getImageReceiver().y();
                    t69 y2 = ne0VarArr[tzaVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.O(false, y.o());
                    }
                    tzaVar.d0.b();
                    int i8 = tzaVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = tzaVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tzaVar.f0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    tzaVar.e(i8, stargiftattributebackdrop);
                    tzaVar.g(1, (TL_stars.starGiftAttributePattern) tzaVar.e0.b(), true);
                    tzaVar.a();
                    float f10 = tzaVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    tzaVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new qza(tzaVar, (byte) 2));
                    tzaVar.o0.addListener(new sza(tzaVar));
                    tzaVar.o0.setDuration(320L);
                    tzaVar.o0.setInterpolator(q53.h);
                    tzaVar.o0.start();
                    return;
                }
                return;
            case 16:
                m4b m4bVar = (m4b) this.b;
                if (m4bVar.V == null || m4bVar.b0 == -1) {
                    return;
                }
                m4bVar.o1("POSTED_ALIGN");
                m4bVar.V.a();
                return;
            case 17:
                ((gv4) this.b).setPaused(true);
                return;
            case 18:
                ((d9a[]) this.b)[0].dismiss();
                return;
            case 19:
                y01.u(((c4b) this.b).getContext(), ue6.M0(2131744613, null));
                return;
            case 20:
                y01.u(((d4b) this.b).getContext(), ue6.M0(2131744613, null));
                return;
            case 21:
                w6b w6bVar = (w6b) this.b;
                w6bVar.n0.a(w6bVar.k0.f0, w6bVar.l0.isAttachedToWindow());
                return;
            case 22:
                g7b g7bVar = (g7b) this.b;
                if (g7bVar.isShowing()) {
                    g7bVar.z0(true);
                    return;
                }
                return;
            case 23:
                ((ay3) this.b).o0(0);
                return;
            case 24:
                q7b q7bVar = (q7b) this.b;
                if (q7bVar.x) {
                    return;
                }
                q7bVar.E = 0.0f;
                return;
            case 25:
                nv6.d0(dgc.t0).d(2, null, ((k8b) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 26:
                ((dab) this.b).b();
                return;
            case 27:
                hs3 hs3Var = (hs3) this.b;
                hs3Var.c(hs3Var.b);
                hs3Var.c = false;
                return;
            case 28:
                ((keb) this.b).run();
                return;
            default:
                mj9 mj9Var = (mj9) this.b;
                mj9Var.c();
                mj9Var.a(true);
                return;
        }
    }

    public /* synthetic */ ona(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
