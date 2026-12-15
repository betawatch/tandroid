// default package

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        jza jzaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e86) obj).a.B0.setVisibility(8);
                break;
            case 1:
                p86 p86Var = (p86) obj;
                LaunchActivity launchActivity = p86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    p86Var.requestLayout();
                    break;
                }
                break;
            case 2:
                za6 za6Var = ((ra6) obj).c;
                za6Var.n1.presentFragment(pbb.f0(za6Var.Z0(), true));
                break;
            case 3:
                qc6 qc6Var = (qc6) obj;
                g99 g99Var = qc6Var.d;
                if (g99Var != null) {
                    qc6Var.j0(g99Var.getCurrentLink());
                    break;
                }
                break;
            case 4:
                DictationAsr.z0((hp3) ((jp3) obj).b, false, new gf6());
                break;
            case 5:
                lf6 lf6Var = (lf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = lf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    kf6 kf6Var = (kf6) obj2;
                    if (kf6Var.b && uptimeMillis - kf6Var.c > 5000) {
                        arrayList.remove(kf6Var);
                        lf6Var.removeView(kf6Var);
                    }
                }
                d86 d86Var = lf6Var.h;
                lf6Var.removeCallbacks(d86Var);
                if (!arrayList.isEmpty()) {
                    lf6Var.postDelayed(d86Var, 500L);
                    break;
                }
                break;
            case 6:
                fg6 fg6Var = (fg6) obj;
                ArrayList arrayList3 = fg6Var.s;
                d86 d86Var2 = fg6Var.F;
                if (d86Var2 != null) {
                    bm.r(d86Var2);
                    fg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(fg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    eg6 eg6Var = (eg6) arrayList3.get(size2);
                    ArrayList arrayList4 = eg6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            dg6 dg6Var = (dg6) obj3;
                            long j = dg6Var.g;
                            if (j <= 0 || currentTime - dg6Var.d > lm5.b(eg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new rf6(fg6Var, (byte) 0));
                fg6Var.n.O(true);
                fg6Var.t(true);
                fg6Var.l();
                break;
            case 7:
                dn8 dn8Var = ((qg6) obj).e.a;
                if (dn8Var != null) {
                    dn8Var.e();
                    break;
                }
                break;
            case 8:
                ((SurfaceTexture) obj).release();
                break;
            case 9:
                if (!((fi6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    fi6.D0().Y0();
                    break;
                }
                break;
            case 10:
                try {
                    ag9 currentListView = ((lj6) ((jj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 11:
                EditTextBoldCursor[] editTextBoldCursorArr = ((am6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 12:
                dm6 dm6Var = (dm6) obj;
                db9 db9Var = dm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = dm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    dm6Var.E.O1(editTextBoldCursor2);
                    db9Var.getAnimatedDrawable().J(0, false, false);
                    db9Var.d();
                    break;
                }
                break;
            case 13:
                ((db9) obj).d();
                break;
            case 14:
                double currentTimeMillis = System.currentTimeMillis();
                km6 km6Var = (km6) ((uz3) obj).b;
                double d = km6Var.R;
                kn6 kn6Var = km6Var.w;
                km6Var.R = currentTimeMillis;
                int i4 = (int) (km6Var.Q - (currentTimeMillis - d));
                km6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    kn6Var.setTextSize(1, 13.0f);
                    int i8 = km6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            kn6Var.setText(fi6.a0(null, null, 2131744930, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        kn6Var.setText(fi6.a0(null, null, 2131752604, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    km6Var.q();
                    int i9 = km6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        kn6Var.setTextSize(1, 15.0f);
                        int i10 = km6Var.F;
                        if (i10 == 4) {
                            kn6Var.setText(fi6.M0(2131745817, null));
                        } else if (i10 == 15) {
                            kn6Var.setText(fi6.M0(2131751406, null));
                        } else if (i10 == 11 || i10 == 3) {
                            kn6Var.setText(fi6.M0(2131745816, null));
                        } else {
                            kn6Var.setText(bm.H2(fi6.M0(2131745818, null), true, 0.0f, 0.0f));
                        }
                        int i11 = vxb.J9;
                        xyb.X(kn6Var, i11, null);
                        kn6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 15:
                double currentTimeMillis2 = System.currentTimeMillis();
                mn6 mn6Var = ((ln6) obj).b;
                double d2 = currentTimeMillis2 - mn6Var.e0;
                mn6Var.e0 = currentTimeMillis2;
                int i12 = (int) (mn6Var.c0 - d2);
                mn6Var.c0 = i12;
                if (i12 <= 1000) {
                    mn6Var.setProblemTextVisible(true);
                    mn6Var.w.setVisibility(8);
                    kn6 kn6Var2 = mn6Var.y;
                    if (kn6Var2 != null) {
                        kn6Var2.setVisibility(0);
                    }
                    mn6Var.s();
                    break;
                }
                break;
            case 16:
                double currentTimeMillis3 = System.currentTimeMillis();
                mn6 mn6Var2 = ((ln6) obj).b;
                double d3 = mn6Var2.d0;
                kn6 kn6Var3 = mn6Var2.w;
                mn6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (mn6Var2.b0 - (currentTimeMillis3 - d3));
                mn6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = mn6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (mn6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                kn6Var3.setText(fi6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            kn6Var3.setText(fi6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        kn6Var3.setText(fi6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    mn6Var2.t();
                    int i18 = mn6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            kn6Var3.setText(fi6.M0(2131745817, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            kn6Var3.setText(fi6.M0(2131745816, null));
                        } else {
                            kn6Var3.setText(fi6.M0(2131745815, "RequestSmsButton"));
                        }
                        int i19 = vxb.J9;
                        xyb.X(kn6Var3, i19, null);
                        kn6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 17:
                ((eb5) obj).run();
                break;
            case 18:
                ((yp6) obj).q();
                break;
            case 19:
                ar6 ar6Var = (ar6) obj;
                ar6Var.k = false;
                ar6Var.e();
                break;
            case 20:
                xr6 xr6Var = (xr6) obj;
                if (xr6Var.d) {
                    xr6Var.e = true;
                    xr6Var.r = false;
                    xr6Var.f = 0.0f;
                    xr6Var.h = SystemClock.uptimeMillis();
                    xr6Var.invalidate();
                    break;
                }
                break;
            case 21:
                ((ou6) obj).d();
                break;
            case 22:
                vu6 vu6Var = (vu6) obj;
                try {
                    bx3 bx3Var = new bx3();
                    bx3Var.b = vu6Var;
                    Thread thread = new Thread(bx3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 23:
                ((c41) obj).f();
                break;
            case 24:
                lf7 lf7Var = (lf7) obj;
                if (lf7Var != null) {
                    lf7Var.a(null);
                    break;
                }
                break;
            case 25:
                ov7.e().k(ov7.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 26:
                ((i07) obj).n = -1;
                break;
            case 27:
                f77 f77Var = (f77) obj;
                f77Var.f();
                f77Var.e(true);
                break;
            case 28:
                final d87 d87Var = (d87) obj;
                boolean z2 = d87Var.K;
                boolean z3 = !z2;
                b38 b38Var = d87Var.e;
                c87 c87Var = d87Var.b;
                if (c87Var == null || b38Var == null) {
                    d87Var.Q = 0;
                    break;
                } else if (d87Var.N && (jzaVar = d87Var.M) != null && jzaVar.f && !z2) {
                    d87Var.Q = 0;
                    break;
                } else {
                    boolean g = d87Var.g();
                    if (z2) {
                        int computeVerticalScrollRange = c87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - b38Var.h) + d87Var.s;
                        if (computeVerticalScrollRange <= 0 && d87Var.f.K() > 0 && (i = d87Var.Q) < 3) {
                            d87Var.Q = i + 1;
                            d87Var.o(true);
                            break;
                        }
                    } else {
                        f = (-d87Var.s) - bm.M(6.0f);
                    }
                    d87Var.Q = 0;
                    float f2 = d87Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z2 && !g) {
                        max += c87Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    jza jzaVar2 = d87Var.M;
                    if (jzaVar2 != null) {
                        jzaVar2.d();
                    }
                    d87Var.N = z3;
                    final float translationY = c87Var.getTranslationY();
                    final float f4 = d87Var.O;
                    float f5 = z2 ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        d87Var.M = null;
                        num = Integer.valueOf(z2 ? 0 : 8);
                        if (d87Var.P && !z2) {
                            d87Var.P = false;
                            c87Var.setLayoutManager(d87Var.getNeededLayoutManager());
                            d87Var.K = true;
                            d87Var.o(true);
                        }
                    } else {
                        jza jzaVar3 = new jza(new so4(translationY));
                        kza kzaVar = new kza(f3);
                        kzaVar.a(1.0f);
                        kzaVar.b(550.0f);
                        jzaVar3.m = kzaVar;
                        d87Var.M = jzaVar3;
                        final float f6 = f5;
                        jzaVar3.b(new ov3() { // from class: u77
                            @Override // ov3
                            public final void a(jza jzaVar4, float f7, float f8) {
                                d87 d87Var2 = d87.this;
                                d87Var2.b.setTranslationY(f7);
                                d87Var2.i();
                                float f9 = translationY;
                                d87Var2.O = bm.U1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z2) {
                            d87Var.M.a(new p46(d87Var, z3, b2));
                        }
                        d87Var.M.a(new v77());
                        d87Var.M.h();
                    }
                    if (num != null && d87Var.getVisibility() != num.intValue()) {
                        d87Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            default:
                ((y97) obj).setVisibility(8);
                break;
        }
    }
}
