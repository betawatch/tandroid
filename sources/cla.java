// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.opengl.Matrix;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cla(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0163  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        boolean z;
        int i;
        byte b;
        boolean z2;
        int i2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                cm.H3(((dla) this.b).l1);
                return;
            case 1:
                cm.f3((mma) this.b);
                return;
            case 2:
                ((wlb) this.b).a(null);
                return;
            case 3:
                noa noaVar = (noa) this.b;
                noaVar.getNotificationCenter().a(noaVar, v18.W1);
                noaVar.getNotificationCenter().a(noaVar, v18.Y1);
                noaVar.getNotificationCenter().a(noaVar, v18.X1);
                noaVar.getNotificationCenter().a(noaVar, v18.c2);
                noaVar.getNotificationCenter().a(noaVar, v18.d2);
                noaVar.getNotificationCenter().a(noaVar, v18.e2);
                noaVar.getNotificationCenter().a(noaVar, v18.U1);
                noaVar.getNotificationCenter().a(noaVar, v18.T1);
                noaVar.getNotificationCenter().a(noaVar, v18.a2);
                noaVar.getNotificationCenter().a(noaVar, v18.b2);
                return;
            case 4:
                fq fqVar = (fq) this.b;
                joa joaVar = (joa) fqVar.a;
                Location location = (Location) fqVar.f;
                if (location != null) {
                    joaVar.K0(location);
                } else {
                    joaVar.z0();
                }
                fqVar.c();
                return;
            case 5:
                fpa fpaVar = (fpa) this.b;
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                fpaVar.i(createBitmap);
                return;
            case 6:
                ((dpa) this.b).a();
                return;
            case 7:
                epa epaVar = (epa) this.b;
                try {
                    if (epaVar.d.v) {
                        return;
                    }
                    epaVar.d.h();
                    epaVar.c += epaVar.d.x;
                    epaVar.d.n.release();
                    fpa fpaVar2 = epaVar.d;
                    fpaVar2.l = false;
                    int i4 = fpaVar2.m + 1;
                    fpaVar2.m = i4;
                    hp9 hp9Var = fpaVar2.a;
                    if (i4 == hp9Var.d) {
                        fpaVar2.m = 0;
                        fpaVar2.r++;
                    } else {
                        i3 = i4;
                    }
                    j04 j04Var = (j04) hp9Var.get(i3);
                    fpa fpaVar3 = epaVar.d;
                    bb4 bb4Var = fpaVar3.c;
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    fpa fpaVar4 = epaVar.d;
                    fpaVar3.n = bb4Var.e(j04Var, myLooper, fpaVar4, fpaVar4.d);
                    epaVar.d.n.start();
                    return;
                } catch (RuntimeException e) {
                    epaVar.d.a(td4.a(1000, e));
                    return;
                }
            case 8:
                ((SessionsActivity) this.b).t0();
                return;
            case 9:
                ((zua) this.b).b.R0(1);
                return;
            case 10:
                ((v14) this.b).setVisibility(8);
                return;
            case 11:
                cwa cwaVar = (cwa) this.b;
                v14[] v14VarArr = cwaVar.a;
                if (cwaVar.b != 1) {
                    for (v14 v14Var : v14VarArr) {
                        t3b t3bVar = (t3b) v14Var.e;
                        t3bVar.setAlpha(1.0f);
                        t3bVar.setScaleX(1.0f);
                        t3bVar.setScaleY(1.0f);
                        ((t3b) v14Var.f).setAlpha(0.0f);
                    }
                    cwaVar.I = false;
                    cm.g3(cwaVar.K, 4000L);
                    return;
                }
                cwaVar.I = !cwaVar.I;
                int length = v14VarArr.length;
                while (i3 < length) {
                    v14 v14Var2 = v14VarArr[i3];
                    t3b t3bVar2 = (t3b) v14Var2.e;
                    t3b t3bVar3 = (t3b) v14Var2.f;
                    t3bVar2.setPivotX(0.0f);
                    t3bVar3.setPivotX(0.0f);
                    boolean z3 = cwaVar.I;
                    t3b t3bVar4 = (t3b) v14Var2.e;
                    if (z3) {
                        t3bVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        t3bVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        t3bVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        t3bVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i3++;
                }
                cm.g3(cwaVar.K, 4000L);
                return;
            case 12:
                m0b m0bVar = ((lxa) this.b).L;
                if (m0bVar.p1) {
                    m0bVar.q1(false);
                    return;
                }
                return;
            case 13:
                ((qya) this.b).a.C1(false);
                return;
            case 14:
                e eVar = ((xya) this.b).f.i1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 15:
                ((cla) this.b).run();
                return;
            case 16:
                xza xzaVar = (xza) this.b;
                ArrayList arrayList = xzaVar.f;
                if (xzaVar.h) {
                    xzaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i3 < arrayList.size()) {
                        if (((baa) arrayList.get(i3)).b) {
                            arrayList2.add(Long.valueOf(((baa) arrayList.get(i3)).a));
                        }
                        i3++;
                    }
                    caa F1 = xzaVar.y.i1.getMessagesController().F1();
                    ArrayList d = caa.d(F1.j);
                    int i5 = F1.a;
                    if (arrayList2.size() > (ztc.h(i5).p() ? ep7.s1(i5).q4.s2.f() : ep7.s1(i5).q4.r2.f()) || caa.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 17:
                ((yza) this.b).F();
                return;
            case 18:
                ((p0b) this.b).i();
                return;
            case 19:
                e29 e29Var = (e29) this.b;
                synchronized (((ArrayDeque) e29Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) e29Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) e29Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 20:
                s2b s2bVar = (s2b) this.b;
                if (s2bVar.g) {
                    return;
                }
                if (s2bVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = s2bVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        s2bVar.c(inputsimbinddiagnosticevent);
                        s2bVar.i = null;
                    }
                    s2bVar.j();
                    return;
                }
                s2bVar.i = null;
                s2bVar.d();
                if (s2bVar.b.isEmpty()) {
                    return;
                }
                s2bVar.a();
                return;
            case 21:
                mk2 mk2Var = (mk2) this.b;
                ((v3b) mk2Var.c).d.a(mk2Var.b);
                return;
            case 22:
                ((l4b) this.b).E();
                return;
            case 23:
                ((j6b) this.b).f();
                return;
            case 24:
                ((t8b) this.b).onBackPressed();
                return;
            case 25:
                ebd ebdVar = (ebd) this.b;
                zdd zddVar = ebdVar.c.s0;
                if (zddVar != null) {
                    TL_wallet.nftItem nftitem = ebdVar.b;
                    if (zddVar.B()) {
                        zddVar.e0(zddVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                fbd fbdVar = (fbd) this.b;
                zdd zddVar2 = fbdVar.b.s0;
                if (zddVar2 != null) {
                    zddVar2.d0(fbdVar.a);
                    return;
                }
                return;
            case 27:
                obb obbVar = (obb) this.b;
                obbVar.m0 = false;
                obbVar.o0 = false;
                obbVar.b(obbVar.d0, obbVar.e0, obbVar.f0, obbVar.g0);
                return;
            case 28:
                ((ebb) this.b).invalidateSelf();
                return;
            default:
                hbb hbbVar = (hbb) this.b;
                gbb gbbVar = hbbVar.L;
                if (gbbVar != null) {
                    float[] fArr = gbbVar.h;
                    hbb hbbVar2 = gbbVar.a;
                    if (!gbbVar.e && (i2 = gbbVar.c) != 0) {
                        if (gbbVar.l) {
                            hbbVar2.a();
                        } else {
                            int F = wz8.F(((fbb) gbbVar.b.get(i2 - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                z = true;
                                i = 6;
                                b = 8;
                                hbbVar2.a();
                                int i6 = gbbVar.f - 1;
                                gbbVar.f = i6;
                                if (i6 <= 0) {
                                    gbbVar.b();
                                }
                            } else if (F == 3) {
                                z = true;
                                b = 8;
                                i = 6;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (gbbVar.f / gbbVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(gbbVar.j * f) > 1.0E-4f || Math.abs(gbbVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = gbbVar.j * f;
                                    Objects.requireNonNull(hbbVar2);
                                    hbb.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    hbb.d(fArr2, fArr, fArr);
                                    hbb.b(0.0f, 1.0f, gbbVar.k * f * 0.96f, fArr2);
                                    hbb.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = gbbVar.i;
                                float[] fArr4 = hbbVar2.c;
                                for (int i7 = 0; i7 < 16; i7++) {
                                    float f3 = fArr[i7];
                                    fArr4[i7] = nk4.z(fArr3[i7], f3, pow, f3);
                                }
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                c = 2;
                                float[] fArr6 = {fArr4[4], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                hbb.e(fArr5);
                                hbb.c(fArr5, fArr6, fArr7);
                                hbb.e(fArr7);
                                hbb.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i8 = gbbVar.f - 1;
                                gbbVar.f = i8;
                                if (i8 <= 0) {
                                    System.arraycopy(gbbVar.i, 0, hbbVar2.c, 0, 16);
                                    hbbVar2.d = 0.0f;
                                    hbbVar2.e = 0.0f;
                                    gbbVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    z = true;
                    i = 6;
                    b = 8;
                } else {
                    c = 2;
                    z = true;
                    i = 6;
                    b = 8;
                    if (Math.abs(hbbVar.d) <= 1.0E-4f && Math.abs(hbbVar.e) <= 1.0E-4f) {
                        z2 = false;
                        if (hbbVar.K == null ? z : z2) {
                            int i9 = i;
                            while (i3 < i9) {
                                Matrix.multiplyMV(hbbVar.n, 0, hbbVar.c, 0, hbbVar.h[i3], 0);
                                hbbVar.r[i3] = hbbVar.n[c];
                                i3++;
                            }
                            Arrays.sort(hbbVar.s, new i11(hbbVar, b));
                            hbbVar.invalidate();
                        }
                        if (hbbVar.isAttachedToWindow()) {
                            return;
                        }
                        cm.g3(hbbVar.M, 16L);
                        return;
                    }
                    hbbVar.a();
                }
                z2 = z;
                if (hbbVar.K == null ? z : z2) {
                }
                if (hbbVar.isAttachedToWindow()) {
                }
                break;
        }
    }
}
