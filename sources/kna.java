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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kna(az3 az3Var, int i) {
        this.a = (byte) 27;
        this.b = az3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b4 A[ADDED_TO_REGION, LOOP:1: B:92:0x02b4->B:93:0x02b6, LOOP_START, PHI: r8
      0x02b4: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:91:0x02b2, B:93:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        char c2;
        char c3;
        int i;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                oqa oqaVar = ((lna) obj).H;
                if (oqaVar.F1) {
                    oqaVar.p1(false);
                    return;
                }
                return;
            case 1:
                ((toa) obj).a.E1(false);
                return;
            case 2:
                e eVar = ((apa) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 3:
                ((kna) obj).run();
                return;
            case 4:
                zpa zpaVar = (zpa) obj;
                ArrayList arrayList = zpaVar.f;
                if (zpaVar.h) {
                    zpaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((o0a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((o0a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    p0a F1 = zpaVar.y.y1.getMessagesController().F1();
                    ArrayList d = p0a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (uic.h(i3).p() ? qh7.s1(i3).n4.t2.f() : qh7.s1(i3).n4.s2.f()) || p0a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 5:
                ((aqa) obj).F();
                return;
            case 6:
                ((sqa) obj).h();
                return;
            case 7:
                ou9 ou9Var = (ou9) obj;
                synchronized (((ArrayDeque) ou9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) ou9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) ou9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 8:
                tsa tsaVar = (tsa) obj;
                if (tsaVar.g) {
                    return;
                }
                if (tsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = tsaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        tsaVar.c(inputsimbinddiagnosticevent);
                        tsaVar.i = null;
                    }
                    tsaVar.j();
                    return;
                }
                tsaVar.i = null;
                tsaVar.d();
                if (tsaVar.b.isEmpty()) {
                    return;
                }
                tsaVar.a();
                return;
            case 9:
                ((kua) obj).E();
                return;
            case 10:
                ((iwa) obj).e();
                return;
            case 11:
                ((vya) obj).onBackPressed();
                return;
            case 12:
                fyc fycVar = (fyc) obj;
                a1d a1dVar = fycVar.c.p0;
                if (a1dVar != null) {
                    TL_wallet.nftItem nftitem = fycVar.b;
                    if (a1dVar.B()) {
                        a1dVar.e0(a1dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                gyc gycVar = (gyc) obj;
                a1d a1dVar2 = gycVar.b.p0;
                if (a1dVar2 != null) {
                    a1dVar2.d0(gycVar.a);
                    return;
                }
                return;
            case 14:
                l1b l1bVar = (l1b) obj;
                l1bVar.i0 = false;
                l1bVar.k0 = false;
                l1bVar.a(l1bVar.a0, l1bVar.b0, l1bVar.c0, l1bVar.d0);
                return;
            case 15:
                ((c1b) obj).invalidateSelf();
                return;
            case 16:
                f1b f1bVar = (f1b) obj;
                e1b e1bVar = f1bVar.I;
                if (e1bVar != null) {
                    float[] fArr = e1bVar.h;
                    f1b f1bVar2 = e1bVar.a;
                    if (!e1bVar.e && (i = e1bVar.c) != 0) {
                        if (e1bVar.l) {
                            f1bVar2.a();
                        } else {
                            int F = er8.F(((d1b) e1bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                f1bVar2.a();
                                int i4 = e1bVar.f - 1;
                                e1bVar.f = i4;
                                if (i4 <= 0) {
                                    e1bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (e1bVar.f / e1bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(e1bVar.j * f) > 1.0E-4f || Math.abs(e1bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = e1bVar.j * f;
                                    Objects.requireNonNull(f1bVar2);
                                    f1b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    f1b.d(fArr2, fArr, fArr);
                                    f1b.b(0.0f, 1.0f, e1bVar.k * f * 0.96f, fArr2);
                                    f1b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = e1bVar.i;
                                float[] fArr4 = f1bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = xg4.A(fArr3[i5], f3, pow, f3);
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
                                f1b.e(fArr5);
                                f1b.c(fArr5, fArr6, fArr7);
                                f1b.e(fArr7);
                                f1b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = e1bVar.f - 1;
                                e1bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(e1bVar.i, 0, f1bVar2.c, 0, 16);
                                    f1bVar2.d = 0.0f;
                                    f1bVar2.e = 0.0f;
                                    e1bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(f1bVar.d) <= 1.0E-4f && Math.abs(f1bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((f1bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(f1bVar.n, 0, f1bVar.c, 0, f1bVar.h[i2], 0);
                                f1bVar.r[i2] = f1bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(f1bVar.s, new n01(f1bVar, (byte) 8));
                            f1bVar.invalidate();
                        }
                        if (f1bVar.isAttachedToWindow()) {
                            return;
                        }
                        ul.f3(f1bVar.J, 16L);
                        return;
                    }
                    f1bVar.a();
                }
                c3 = c2;
                if ((f1bVar.H == null ? c2 : c3) != 0) {
                }
                if (f1bVar.isAttachedToWindow()) {
                }
                break;
            case 17:
                ((g1b) obj).invalidate();
                return;
            case 18:
                ((k1b) obj).invalidateSelf();
                return;
            case 19:
                i2b i2bVar = (i2b) obj;
                kna knaVar = i2bVar.p0;
                gf0[] gf0VarArr = i2bVar.d;
                if (!gf0VarArr[2 - i2bVar.y0].getImageReceiver().C()) {
                    ul.r(knaVar);
                    ul.f3(knaVar, 150L);
                    return;
                }
                o1b o1bVar = i2bVar.b0;
                if (o1bVar != null && o1bVar.b == 1 && i2bVar.isAttachedToWindow()) {
                    ul.r(knaVar);
                    ValueAnimator valueAnimator = i2bVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        i2bVar.o0 = null;
                    }
                    int i7 = 1 - i2bVar.y0;
                    i2bVar.y0 = i7;
                    d99 y = gf0VarArr[2 - i7].getImageReceiver().y();
                    d99 y2 = gf0VarArr[i2bVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    i2bVar.d0.b();
                    int i8 = i2bVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = i2bVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) i2bVar.f0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    i2bVar.e(i8, stargiftattributebackdrop);
                    i2bVar.g(1, (TL_stars.starGiftAttributePattern) i2bVar.e0.b(), true);
                    i2bVar.a();
                    float f10 = i2bVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    i2bVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new f2b(i2bVar, (byte) 2));
                    i2bVar.o0.addListener(new h2b(i2bVar));
                    i2bVar.o0.setDuration(320L);
                    i2bVar.o0.setInterpolator(n63.h);
                    i2bVar.o0.start();
                    return;
                }
                return;
            case 20:
                c7b c7bVar = (c7b) obj;
                if (c7bVar.V == null || c7bVar.b0 == -1) {
                    return;
                }
                c7bVar.o1("POSTED_ALIGN");
                c7bVar.V.a();
                return;
            case 21:
                ((ow4) obj).setPaused(true);
                return;
            case 22:
                ((lba[]) obj)[0].dismiss();
                return;
            case 23:
                q11.u(((q6b) obj).getContext(), fg6.M0(2131744565, null));
                return;
            case 24:
                q11.u(((r6b) obj).getContext(), fg6.M0(2131744565, null));
                return;
            case 25:
                l9b l9bVar = (l9b) obj;
                l9bVar.n0.a(l9bVar.k0.f0, l9bVar.l0.isAttachedToWindow());
                return;
            case 26:
                v9b v9bVar = (v9b) obj;
                if (v9bVar.isShowing()) {
                    v9bVar.z0(true);
                    return;
                }
                return;
            case 27:
                ((az3) obj).o0(0);
                return;
            case 28:
                fab fabVar = (fab) obj;
                if (fabVar.x) {
                    return;
                }
                fabVar.E = 0.0f;
                return;
            default:
                yw6.d0(uic.t0).d(2, null, ((zab) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
        }
    }

    public /* synthetic */ kna(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
