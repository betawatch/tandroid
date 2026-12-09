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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l66(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        fya fyaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u11) obj).b();
                break;
            case 1:
                ((l76) obj).a.B0.setVisibility(8);
                break;
            case 2:
                w76 w76Var = (w76) obj;
                LaunchActivity launchActivity = w76Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    w76Var.requestLayout();
                    break;
                }
                break;
            case 3:
                fa6 fa6Var = ((x96) obj).c;
                fa6Var.n1.presentFragment(hab.e0(fa6Var.Z0(), true));
                break;
            case 4:
                vb6 vb6Var = (vb6) obj;
                o89 o89Var = vb6Var.d;
                if (o89Var != null) {
                    vb6Var.i0(o89Var.getCurrentLink());
                    break;
                }
                break;
            case 5:
                DictationAsr.x0((vo3) ((xo3) obj).b, false, new le6());
                break;
            case 6:
                re6 re6Var = (re6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = re6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    qe6 qe6Var = (qe6) obj2;
                    if (qe6Var.b && uptimeMillis - qe6Var.c > 5000) {
                        arrayList.remove(qe6Var);
                        re6Var.removeView(qe6Var);
                    }
                }
                l66 l66Var = re6Var.h;
                re6Var.removeCallbacks(l66Var);
                if (!arrayList.isEmpty()) {
                    re6Var.postDelayed(l66Var, 500L);
                    break;
                }
                break;
            case 7:
                kf6 kf6Var = (kf6) obj;
                ArrayList arrayList3 = kf6Var.s;
                l66 l66Var2 = kf6Var.F;
                if (l66Var2 != null) {
                    bm.r(l66Var2);
                    kf6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(kf6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    jf6 jf6Var = (jf6) arrayList3.get(size2);
                    ArrayList arrayList4 = jf6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            if6 if6Var = (if6) obj3;
                            long j = if6Var.g;
                            if (j <= 0 || currentTime - if6Var.d > rl5.b(jf6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new we6(kf6Var, (byte) 0));
                kf6Var.n.O(true);
                kf6Var.t(true);
                kf6Var.l();
                break;
            case 8:
                nm8 nm8Var = ((vf6) obj).e.a;
                if (nm8Var != null) {
                    nm8Var.e();
                    break;
                }
                break;
            case 9:
                ((SurfaceTexture) obj).release();
                break;
            case 10:
                if (!((kh6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    kh6.D0().Y0();
                    break;
                }
                break;
            case 11:
                try {
                    hf9 currentListView = ((qi6) ((oi6) obj).W).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 12:
                EditTextBoldCursor[] editTextBoldCursorArr = ((fl6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 13:
                il6 il6Var = (il6) obj;
                la9 la9Var = il6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = il6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    il6Var.E.N1(editTextBoldCursor2);
                    la9Var.getAnimatedDrawable().J(0, false, false);
                    la9Var.d();
                    break;
                }
                break;
            case 14:
                ((la9) obj).d();
                break;
            case 15:
                double currentTimeMillis = System.currentTimeMillis();
                pl6 pl6Var = (pl6) ((iz3) obj).b;
                double d = pl6Var.R;
                pm6 pm6Var = pl6Var.w;
                pl6Var.R = currentTimeMillis;
                int i4 = (int) (pl6Var.Q - (currentTimeMillis - d));
                pl6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    pm6Var.setTextSize(1, 13.0f);
                    int i8 = pl6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            pm6Var.setText(kh6.a0(null, null, 2131744960, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        pm6Var.setText(kh6.a0(null, null, 2131752603, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    pl6Var.q();
                    int i9 = pl6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        pm6Var.setTextSize(1, 15.0f);
                        int i10 = pl6Var.F;
                        if (i10 == 4) {
                            pm6Var.setText(kh6.M0(2131745841, null));
                        } else if (i10 == 15) {
                            pm6Var.setText(kh6.M0(2131751405, null));
                        } else if (i10 == 11 || i10 == 3) {
                            pm6Var.setText(kh6.M0(2131745840, null));
                        } else {
                            pm6Var.setText(bm.H2(kh6.M0(2131745842, null), true, 0.0f, 0.0f));
                        }
                        int i11 = nwb.P9;
                        lxb.X(pm6Var, i11, null);
                        pm6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 16:
                double currentTimeMillis2 = System.currentTimeMillis();
                rm6 rm6Var = ((qm6) obj).b;
                double d2 = currentTimeMillis2 - rm6Var.e0;
                rm6Var.e0 = currentTimeMillis2;
                int i12 = (int) (rm6Var.c0 - d2);
                rm6Var.c0 = i12;
                if (i12 <= 1000) {
                    rm6Var.setProblemTextVisible(true);
                    rm6Var.w.setVisibility(8);
                    pm6 pm6Var2 = rm6Var.y;
                    if (pm6Var2 != null) {
                        pm6Var2.setVisibility(0);
                    }
                    rm6Var.s();
                    break;
                }
                break;
            case 17:
                double currentTimeMillis3 = System.currentTimeMillis();
                rm6 rm6Var2 = ((qm6) obj).b;
                double d3 = rm6Var2.d0;
                pm6 pm6Var3 = rm6Var2.w;
                rm6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (rm6Var2.b0 - (currentTimeMillis3 - d3));
                rm6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = rm6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (rm6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                pm6Var3.setText(kh6.a0("SmsAvailableIn", null, 2131744961, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            pm6Var3.setText(kh6.a0("ResendSmsAvailableIn", null, 2131745782, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        pm6Var3.setText(kh6.a0("CallAvailableIn", null, 2131752604, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    rm6Var2.t();
                    int i18 = rm6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            pm6Var3.setText(kh6.M0(2131745841, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            pm6Var3.setText(kh6.M0(2131745840, null));
                        } else {
                            pm6Var3.setText(kh6.M0(2131745839, "RequestSmsButton"));
                        }
                        int i19 = nwb.P9;
                        lxb.X(pm6Var3, i19, null);
                        pm6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 18:
                ((tb5) obj).run();
                break;
            case 19:
                ((fp6) obj).q();
                break;
            case 20:
                hq6 hq6Var = (hq6) obj;
                hq6Var.k = false;
                hq6Var.e();
                break;
            case 21:
                er6 er6Var = (er6) obj;
                if (er6Var.d) {
                    er6Var.e = true;
                    er6Var.r = false;
                    er6Var.f = 0.0f;
                    er6Var.h = SystemClock.uptimeMillis();
                    er6Var.invalidate();
                    break;
                }
                break;
            case 22:
                ((fu6) obj).d();
                break;
            case 23:
                mu6 mu6Var = (mu6) obj;
                try {
                    qw3 qw3Var = new qw3();
                    qw3Var.b = mu6Var;
                    Thread thread = new Thread(qw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 24:
                ((c41) obj).f();
                break;
            case 25:
                af7 af7Var = (af7) obj;
                if (af7Var != null) {
                    af7Var.a(null);
                    break;
                }
                break;
            case 26:
                dv7.e().k(dv7.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 27:
                ((zz6) obj).n = -1;
                break;
            case 28:
                w67 w67Var = (w67) obj;
                w67Var.f();
                w67Var.e(true);
                break;
            default:
                final u77 u77Var = (u77) obj;
                boolean z2 = u77Var.K;
                boolean z3 = !z2;
                l28 l28Var = u77Var.e;
                t77 t77Var = u77Var.b;
                if (t77Var == null || l28Var == null) {
                    u77Var.Q = 0;
                    break;
                } else if (u77Var.N && (fyaVar = u77Var.M) != null && fyaVar.f && !z2) {
                    u77Var.Q = 0;
                    break;
                } else {
                    boolean g = u77Var.g();
                    if (z2) {
                        int computeVerticalScrollRange = t77Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - l28Var.h) + u77Var.s;
                        if (computeVerticalScrollRange <= 0 && u77Var.f.K() > 0 && (i = u77Var.Q) < 3) {
                            u77Var.Q = i + 1;
                            u77Var.o(true);
                            break;
                        }
                    } else {
                        f = (-u77Var.s) - bm.M(6.0f);
                    }
                    u77Var.Q = 0;
                    float f2 = u77Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z2 && !g) {
                        max += t77Var.computeVerticalScrollOffset();
                    }
                    fya fyaVar2 = u77Var.M;
                    if (fyaVar2 != null) {
                        fyaVar2.d();
                    }
                    u77Var.N = z3;
                    final float translationY = t77Var.getTranslationY();
                    final float f3 = u77Var.O;
                    final float f4 = !z2 ? 1.0f : 0.0f;
                    if (translationY == max) {
                        u77Var.M = null;
                        num = Integer.valueOf(z2 ? 0 : 8);
                        if (u77Var.P && !z2) {
                            u77Var.P = false;
                            t77Var.setLayoutManager(u77Var.getNeededLayoutManager());
                            u77Var.K = true;
                            u77Var.o(true);
                        }
                    } else {
                        fya fyaVar3 = new fya(new fo4(translationY));
                        gya gyaVar = new gya(max);
                        gyaVar.a(1.0f);
                        gyaVar.b(550.0f);
                        fyaVar3.m = gyaVar;
                        u77Var.M = fyaVar3;
                        final float f5 = max;
                        fyaVar3.b(new cv3() { // from class: l77
                            @Override // cv3
                            public final void a(fya fyaVar4, float f6, float f7) {
                                u77 u77Var2 = u77.this;
                                u77Var2.b.setTranslationY(f6);
                                u77Var2.i();
                                float f8 = translationY;
                                u77Var2.O = bm.U1(f3, f4, (f6 - f8) / (f5 - f8));
                            }
                        });
                        if (!z2) {
                            u77Var.M.a(new v36(u77Var, z3, b2));
                        }
                        u77Var.M.a(new m77());
                        u77Var.M.h();
                    }
                    if (num != null && u77Var.getVisibility() != num.intValue()) {
                        u77Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
        }
    }
}
