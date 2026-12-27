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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l46) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                v46 v46Var = (v46) obj;
                v46Var.f.e.smoothScrollTo(0, v46Var.getHeight());
                break;
            case 2:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 3:
                es4 es4Var = (es4) obj;
                ja6 ja6Var = (ja6) es4Var.c;
                if (ja6Var == ja6.b) {
                    es4Var.a(ja6.a, true);
                    break;
                } else if (ja6Var == ja6.c) {
                    es4Var.a(ja6.d, true);
                    break;
                }
                break;
            case 4:
                db6 db6Var = ((bs8) obj).F1;
                if (db6Var != null) {
                    db6Var.E0();
                    break;
                }
                break;
            case 5:
                ((e31) obj).b();
                break;
            case 6:
                ((me6) obj).a.E0.setVisibility(8);
                break;
            case 7:
                xe6 xe6Var = (xe6) obj;
                LaunchActivity launchActivity = xe6Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    xe6Var.requestLayout();
                    break;
                }
                break;
            case 8:
                ih6 ih6Var = ((ah6) obj).c;
                ih6Var.q1.presentFragment(fkb.m0(ih6Var.a1(), true));
                break;
            case 9:
                aj6 aj6Var = (aj6) obj;
                wg9 wg9Var = aj6Var.d;
                if (wg9Var != null) {
                    aj6Var.q0(wg9Var.getCurrentLink());
                    break;
                }
                break;
            case 10:
                vl6 vl6Var = (vl6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = vl6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ul6 ul6Var = (ul6) obj2;
                    if (ul6Var.b && uptimeMillis - ul6Var.c > 5000) {
                        arrayList.remove(ul6Var);
                        vl6Var.removeView(ul6Var);
                    }
                }
                k46 k46Var = vl6Var.h;
                vl6Var.removeCallbacks(k46Var);
                if (!arrayList.isEmpty()) {
                    vl6Var.postDelayed(k46Var, 500L);
                    break;
                }
                break;
            case 11:
                om6 om6Var = (om6) obj;
                ArrayList arrayList3 = om6Var.s;
                k46 k46Var2 = om6Var.I;
                if (k46Var2 != null) {
                    an.r(k46Var2);
                    om6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(om6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nm6 nm6Var = (nm6) arrayList3.get(size2);
                    ArrayList arrayList4 = nm6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            mm6 mm6Var = (mm6) obj3;
                            long j = mm6Var.g;
                            if (j <= 0 || currentTime - mm6Var.d > es5.b(nm6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new am6(om6Var, (byte) 0));
                om6Var.n.O(true);
                om6Var.t(true);
                om6Var.l();
                break;
            case 12:
                hu8 hu8Var = ((zm6) obj).e.a;
                if (hu8Var != null) {
                    hu8Var.e();
                    break;
                }
                break;
            case 13:
                ((SurfaceTexture) obj).release();
                break;
            case 14:
                if (!((oo6) ((tl) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    oo6.D0().Y0();
                    break;
                }
                break;
            case 15:
                try {
                    pn9 currentListView = ((tp6) obj).c0.U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 16:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ms6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    an.J3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 17:
                ps6 ps6Var = (ps6) obj;
                ti9 ti9Var = ps6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = ps6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    ps6Var.H.d2(editTextBoldCursor2);
                    ti9Var.getAnimatedDrawable().J(0, false, false);
                    ti9Var.d();
                    break;
                }
                break;
            case 18:
                ((ti9) obj).d();
                break;
            case 19:
                double currentTimeMillis = System.currentTimeMillis();
                ws6 ws6Var = (ws6) ((t34) obj).b;
                double d = ws6Var.U;
                yt6 yt6Var = ws6Var.w;
                ws6Var.U = currentTimeMillis;
                int i3 = (int) (ws6Var.T - (currentTimeMillis - d));
                ws6Var.T = i3;
                if (i3 >= 1000) {
                    int i4 = i3 / 1000;
                    int i5 = i4 / 60;
                    int i6 = i4 - (i5 * 60);
                    yt6Var.setTextSize(1, 13.0f);
                    int i7 = ws6Var.I;
                    if (i7 != 4 && i7 != 3 && i7 != 11) {
                        if (i7 == 2) {
                            yt6Var.setText(oo6.a0(null, null, 2131744823, Integer.valueOf(i5), Integer.valueOf(i6)));
                            break;
                        }
                    } else {
                        yt6Var.setText(oo6.a0(null, null, 2131752572, Integer.valueOf(i5), Integer.valueOf(i6)));
                        break;
                    }
                } else {
                    ws6Var.q();
                    int i8 = ws6Var.I;
                    if (i8 == 3 || i8 == 4 || i8 == 2 || i8 == 11) {
                        yt6Var.setTextSize(1, 15.0f);
                        int i9 = ws6Var.I;
                        if (i9 == 4) {
                            yt6Var.setText(oo6.M0(2131745739, null));
                        } else if (i9 == 15) {
                            yt6Var.setText(oo6.M0(2131751370, null));
                        } else if (i9 == 11 || i9 == 3) {
                            yt6Var.setText(oo6.M0(2131745738, null));
                        } else {
                            yt6Var.setText(an.J2(oo6.M0(2131745740, null), true, 0.0f, 0.0f));
                        }
                        int i10 = fqd.J9;
                        hrd.X(yt6Var, i10, null);
                        yt6Var.setTag(R.id.color_key_tag, Integer.valueOf(i10));
                        break;
                    }
                }
                break;
            case 20:
                double currentTimeMillis2 = System.currentTimeMillis();
                au6 au6Var = ((zt6) obj).b;
                double d2 = currentTimeMillis2 - au6Var.h0;
                au6Var.h0 = currentTimeMillis2;
                int i11 = (int) (au6Var.f0 - d2);
                au6Var.f0 = i11;
                if (i11 <= 1000) {
                    au6Var.setProblemTextVisible(true);
                    au6Var.w.setVisibility(8);
                    yt6 yt6Var2 = au6Var.y;
                    if (yt6Var2 != null) {
                        yt6Var2.setVisibility(0);
                    }
                    au6Var.s();
                    break;
                }
                break;
            case 21:
                double currentTimeMillis3 = System.currentTimeMillis();
                au6 au6Var2 = ((zt6) obj).b;
                double d3 = au6Var2.g0;
                yt6 yt6Var3 = au6Var2.w;
                au6Var2.g0 = currentTimeMillis3;
                int i12 = (int) (au6Var2.e0 - (currentTimeMillis3 - d3));
                au6Var2.e0 = i12;
                if (i12 >= 1000) {
                    int i13 = i12 / 1000;
                    int i14 = i13 / 60;
                    int i15 = i13 - (i14 * 60);
                    int i16 = au6Var2.m0;
                    if (i16 != 4 && i16 != 3 && i16 != 11) {
                        if (au6Var2.l0 != 2 || (i16 != 2 && i16 != 17 && i16 != 16)) {
                            if (i16 == 2 || i16 == 17 || i16 == 16) {
                                yt6Var3.setText(oo6.a0("SmsAvailableIn", null, 2131744824, Integer.valueOf(i14), Integer.valueOf(i15)));
                                break;
                            }
                        } else {
                            yt6Var3.setText(oo6.a0("ResendSmsAvailableIn", null, 2131745680, Integer.valueOf(i14), Integer.valueOf(i15)));
                            break;
                        }
                    } else {
                        yt6Var3.setText(oo6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i14), Integer.valueOf(i15)));
                        break;
                    }
                } else {
                    au6Var2.t();
                    int i17 = au6Var2.m0;
                    if (i17 == 3 || i17 == 4 || i17 == 2 || i17 == 17 || i17 == 16 || i17 == 11) {
                        if (i17 == 4) {
                            yt6Var3.setText(oo6.M0(2131745739, "RequestCallButton"));
                        } else if (i17 == 11 || i17 == 3) {
                            yt6Var3.setText(oo6.M0(2131745738, null));
                        } else {
                            yt6Var3.setText(oo6.M0(2131745737, "RequestSmsButton"));
                        }
                        int i18 = fqd.J9;
                        hrd.X(yt6Var3, i18, null);
                        yt6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i18));
                        break;
                    }
                }
            case 22:
                ((mi5) obj).run();
                break;
            case 23:
                ((lw6) obj).q();
                break;
            case 24:
                ox6 ox6Var = (ox6) obj;
                ox6Var.k = false;
                ox6Var.e();
                break;
            case 25:
                ly6 ly6Var = (ly6) obj;
                if (ly6Var.d) {
                    ly6Var.e = true;
                    ly6Var.r = false;
                    ly6Var.f = 0.0f;
                    ly6Var.h = SystemClock.uptimeMillis();
                    ly6Var.invalidate();
                    break;
                }
                break;
            case 26:
                ((c17) obj).d();
                break;
            case 27:
                d17 d17Var = (d17) obj;
                if (!d17Var.a) {
                    d17Var.a = true;
                    d17Var.b = null;
                    d17Var.c = null;
                    nf5 nf5Var = d17Var.d;
                    d17Var.d = null;
                    if (nf5Var != null) {
                        nf5Var.run();
                        break;
                    }
                }
                break;
            case 28:
                k17 k17Var = (k17) obj;
                try {
                    t04 t04Var = new t04();
                    t04Var.b = k17Var;
                    Thread thread = new Thread(t04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                ((n51) obj).f();
                break;
        }
    }
}
