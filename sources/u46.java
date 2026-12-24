// default package

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((v46) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                f56 f56Var = (f56) obj;
                f56Var.f.e.smoothScrollTo(0, f56Var.getHeight());
                break;
            case 2:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 3:
                ns4 ns4Var = (ns4) obj;
                ta6 ta6Var = (ta6) ns4Var.c;
                if (ta6Var == ta6.b) {
                    ns4Var.a(ta6.a, true);
                    break;
                } else if (ta6Var == ta6.c) {
                    ns4Var.a(ta6.d, true);
                    break;
                }
                break;
            case 4:
                nb6 nb6Var = ((ft8) obj).F1;
                if (nb6Var != null) {
                    nb6Var.E0();
                    break;
                }
                break;
            case 5:
                ((l31) obj).b();
                break;
            case 6:
                ((we6) obj).a.E0.setVisibility(8);
                break;
            case 7:
                hf6 hf6Var = (hf6) obj;
                LaunchActivity launchActivity = hf6Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    hf6Var.requestLayout();
                    break;
                }
                break;
            case 8:
                rh6 rh6Var = ((jh6) obj).c;
                rh6Var.q1.presentFragment(llb.l0(rh6Var.a1(), true));
                break;
            case 9:
                ij6 ij6Var = (ij6) obj;
                bi9 bi9Var = ij6Var.d;
                if (bi9Var != null) {
                    ij6Var.p0(bi9Var.getCurrentLink());
                    break;
                }
                break;
            case 10:
                em6 em6Var = (em6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = em6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    dm6 dm6Var = (dm6) obj2;
                    if (dm6Var.b && uptimeMillis - dm6Var.c > 5000) {
                        arrayList.remove(dm6Var);
                        em6Var.removeView(dm6Var);
                    }
                }
                u46 u46Var = em6Var.h;
                em6Var.removeCallbacks(u46Var);
                if (!arrayList.isEmpty()) {
                    em6Var.postDelayed(u46Var, 500L);
                    break;
                }
                break;
            case 11:
                xm6 xm6Var = (xm6) obj;
                ArrayList arrayList3 = xm6Var.s;
                u46 u46Var2 = xm6Var.I;
                if (u46Var2 != null) {
                    cn.r(u46Var2);
                    xm6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(xm6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    wm6 wm6Var = (wm6) arrayList3.get(size2);
                    ArrayList arrayList4 = wm6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            vm6 vm6Var = (vm6) obj3;
                            long j = vm6Var.g;
                            if (j <= 0 || currentTime - vm6Var.d > ps5.b(wm6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new jm6(xm6Var, (byte) 0));
                xm6Var.n.O(true);
                xm6Var.t(true);
                xm6Var.l();
                break;
            case 12:
                lv8 lv8Var = ((in6) obj).e.a;
                if (lv8Var != null) {
                    lv8Var.e();
                    break;
                }
                break;
            case 13:
                ((SurfaceTexture) obj).release();
                break;
            case 14:
                if (!((xo6) ((vl) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    xo6.D0().Y0();
                    break;
                }
                break;
            case 15:
                try {
                    uo9 currentListView = ((eq6) ((cq6) obj).d0).U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 16:
                EditTextBoldCursor[] editTextBoldCursorArr = ((us6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cn.I3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 17:
                ys6 ys6Var = (ys6) obj;
                yj9 yj9Var = ys6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = ys6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    ys6Var.H.d2(editTextBoldCursor2);
                    yj9Var.getAnimatedDrawable().J(0, false, false);
                    yj9Var.d();
                    break;
                }
                break;
            case 18:
                ((yj9) obj).d();
                break;
            case 19:
                double currentTimeMillis = System.currentTimeMillis();
                ft6 ft6Var = (ft6) ((z34) obj).b;
                double d = ft6Var.U;
                gu6 gu6Var = ft6Var.w;
                ft6Var.U = currentTimeMillis;
                int i3 = (int) (ft6Var.T - (currentTimeMillis - d));
                ft6Var.T = i3;
                if (i3 >= 1000) {
                    int i4 = i3 / 1000;
                    int i5 = i4 / 60;
                    int i6 = i4 - (i5 * 60);
                    gu6Var.setTextSize(1, 13.0f);
                    int i7 = ft6Var.I;
                    if (i7 != 4 && i7 != 3 && i7 != 11) {
                        if (i7 == 2) {
                            gu6Var.setText(xo6.a0(null, null, 2131744820, Integer.valueOf(i5), Integer.valueOf(i6)));
                            break;
                        }
                    } else {
                        gu6Var.setText(xo6.a0(null, null, 2131752572, Integer.valueOf(i5), Integer.valueOf(i6)));
                        break;
                    }
                } else {
                    ft6Var.q();
                    int i8 = ft6Var.I;
                    if (i8 == 3 || i8 == 4 || i8 == 2 || i8 == 11) {
                        gu6Var.setTextSize(1, 15.0f);
                        int i9 = ft6Var.I;
                        if (i9 == 4) {
                            gu6Var.setText(xo6.M0(2131745736, null));
                        } else if (i9 == 15) {
                            gu6Var.setText(xo6.M0(2131751370, null));
                        } else if (i9 == 11 || i9 == 3) {
                            gu6Var.setText(xo6.M0(2131745735, null));
                        } else {
                            gu6Var.setText(cn.I2(xo6.M0(2131745737, null), true, 0.0f, 0.0f));
                        }
                        int i10 = l8c.J9;
                        n9c.X(gu6Var, i10, null);
                        gu6Var.setTag(R.id.color_key_tag, Integer.valueOf(i10));
                        break;
                    }
                }
                break;
            case 20:
                double currentTimeMillis2 = System.currentTimeMillis();
                iu6 iu6Var = ((hu6) obj).b;
                double d2 = currentTimeMillis2 - iu6Var.h0;
                iu6Var.h0 = currentTimeMillis2;
                int i11 = (int) (iu6Var.f0 - d2);
                iu6Var.f0 = i11;
                if (i11 <= 1000) {
                    iu6Var.setProblemTextVisible(true);
                    iu6Var.w.setVisibility(8);
                    gu6 gu6Var2 = iu6Var.y;
                    if (gu6Var2 != null) {
                        gu6Var2.setVisibility(0);
                    }
                    iu6Var.s();
                    break;
                }
                break;
            case 21:
                double currentTimeMillis3 = System.currentTimeMillis();
                iu6 iu6Var2 = ((hu6) obj).b;
                double d3 = iu6Var2.g0;
                gu6 gu6Var3 = iu6Var2.w;
                iu6Var2.g0 = currentTimeMillis3;
                int i12 = (int) (iu6Var2.e0 - (currentTimeMillis3 - d3));
                iu6Var2.e0 = i12;
                if (i12 >= 1000) {
                    int i13 = i12 / 1000;
                    int i14 = i13 / 60;
                    int i15 = i13 - (i14 * 60);
                    int i16 = iu6Var2.m0;
                    if (i16 != 4 && i16 != 3 && i16 != 11) {
                        if (iu6Var2.l0 != 2 || (i16 != 2 && i16 != 17 && i16 != 16)) {
                            if (i16 == 2 || i16 == 17 || i16 == 16) {
                                gu6Var3.setText(xo6.a0("SmsAvailableIn", null, 2131744821, Integer.valueOf(i14), Integer.valueOf(i15)));
                                break;
                            }
                        } else {
                            gu6Var3.setText(xo6.a0("ResendSmsAvailableIn", null, 2131745677, Integer.valueOf(i14), Integer.valueOf(i15)));
                            break;
                        }
                    } else {
                        gu6Var3.setText(xo6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i14), Integer.valueOf(i15)));
                        break;
                    }
                } else {
                    iu6Var2.t();
                    int i17 = iu6Var2.m0;
                    if (i17 == 3 || i17 == 4 || i17 == 2 || i17 == 17 || i17 == 16 || i17 == 11) {
                        if (i17 == 4) {
                            gu6Var3.setText(xo6.M0(2131745736, "RequestCallButton"));
                        } else if (i17 == 11 || i17 == 3) {
                            gu6Var3.setText(xo6.M0(2131745735, null));
                        } else {
                            gu6Var3.setText(xo6.M0(2131745734, "RequestSmsButton"));
                        }
                        int i18 = l8c.J9;
                        n9c.X(gu6Var3, i18, null);
                        gu6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i18));
                        break;
                    }
                }
            case 22:
                ((xi5) obj).run();
                break;
            case 23:
                ((uw6) obj).q();
                break;
            case 24:
                cy6 cy6Var = (cy6) obj;
                cy6Var.k = false;
                cy6Var.e();
                break;
            case 25:
                gz6 gz6Var = (gz6) obj;
                if (gz6Var.d) {
                    gz6Var.e = true;
                    gz6Var.r = false;
                    gz6Var.f = 0.0f;
                    gz6Var.h = SystemClock.uptimeMillis();
                    gz6Var.invalidate();
                    break;
                }
                break;
            case 26:
                ((x17) obj).d();
                break;
            case 27:
                y17 y17Var = (y17) obj;
                if (!y17Var.a) {
                    y17Var.a = true;
                    y17Var.b = null;
                    y17Var.c = null;
                    xf5 xf5Var = y17Var.d;
                    y17Var.d = null;
                    if (xf5Var != null) {
                        xf5Var.run();
                        break;
                    }
                }
                break;
            case 28:
                f27 f27Var = (f27) obj;
                try {
                    z04 z04Var = new z04();
                    z04Var.b = f27Var;
                    Thread thread = new Thread(z04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                ((u51) obj).f();
                break;
        }
    }
}
