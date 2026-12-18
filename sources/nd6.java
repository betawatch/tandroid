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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        j7b j7bVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od6) obj).a.E0.setVisibility(8);
                break;
            case 1:
                zd6 zd6Var = (zd6) obj;
                LaunchActivity launchActivity = zd6Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    zd6Var.requestLayout();
                    break;
                }
                break;
            case 2:
                ig6 ig6Var = ((ag6) obj).c;
                ig6Var.q1.presentFragment(njb.l0(ig6Var.Z0(), true));
                break;
            case 3:
                zh6 zh6Var = (zh6) obj;
                hg9 hg9Var = zh6Var.d;
                if (hg9Var != null) {
                    zh6Var.p0(hg9Var.getCurrentLink());
                    break;
                }
                break;
            case 4:
                uk6 uk6Var = (uk6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = uk6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    tk6 tk6Var = (tk6) obj2;
                    if (tk6Var.b && uptimeMillis - tk6Var.c > 5000) {
                        arrayList.remove(tk6Var);
                        uk6Var.removeView(tk6Var);
                    }
                }
                nd6 nd6Var = uk6Var.h;
                uk6Var.removeCallbacks(nd6Var);
                if (!arrayList.isEmpty()) {
                    uk6Var.postDelayed(nd6Var, 500L);
                    break;
                }
                break;
            case 5:
                ol6 ol6Var = (ol6) obj;
                ArrayList arrayList3 = ol6Var.s;
                nd6 nd6Var2 = ol6Var.I;
                if (nd6Var2 != null) {
                    cm.r(nd6Var2);
                    ol6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(ol6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nl6 nl6Var = (nl6) arrayList3.get(size2);
                    ArrayList arrayList4 = nl6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            ml6 ml6Var = (ml6) obj3;
                            long j = ml6Var.g;
                            if (j <= 0 || currentTime - ml6Var.d > ir5.b(nl6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new al6(ol6Var, (byte) 0));
                ol6Var.n.O(true);
                ol6Var.t(true);
                ol6Var.l();
                break;
            case 6:
                zt8 zt8Var = ((zl6) obj).e.a;
                if (zt8Var != null) {
                    zt8Var.e();
                    break;
                }
                break;
            case 7:
                ((SurfaceTexture) obj).release();
                break;
            case 8:
                if (!((on6) ((vk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    on6.D0().Y0();
                    break;
                }
                break;
            case 9:
                try {
                    bn9 currentListView = ((vo6) ((to6) obj).d0).U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((kr6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cm.H3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 11:
                nr6 nr6Var = (nr6) obj;
                ei9 ei9Var = nr6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = nr6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    nr6Var.H.V1(editTextBoldCursor2);
                    ei9Var.getAnimatedDrawable().J(0, false, false);
                    ei9Var.d();
                    break;
                }
                break;
            case 12:
                ((ei9) obj).d();
                break;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                ur6 ur6Var = (ur6) ((r24) obj).b;
                double d = ur6Var.U;
                ws6 ws6Var = ur6Var.w;
                ur6Var.U = currentTimeMillis;
                int i4 = (int) (ur6Var.T - (currentTimeMillis - d));
                ur6Var.T = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    ws6Var.setTextSize(1, 13.0f);
                    int i8 = ur6Var.I;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            ws6Var.setText(on6.a0(null, null, 2131744894, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        ws6Var.setText(on6.a0(null, null, 2131752604, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    ur6Var.q();
                    int i9 = ur6Var.I;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        ws6Var.setTextSize(1, 15.0f);
                        int i10 = ur6Var.I;
                        if (i10 == 4) {
                            ws6Var.setText(on6.M0(2131745781, null));
                        } else if (i10 == 15) {
                            ws6Var.setText(on6.M0(2131751406, null));
                        } else if (i10 == 11 || i10 == 3) {
                            ws6Var.setText(on6.M0(2131745780, null));
                        } else {
                            ws6Var.setText(cm.H2(on6.M0(2131745782, null), true, 0.0f, 0.0f));
                        }
                        int i11 = j6c.J9;
                        m7c.X(ws6Var, i11, null);
                        ws6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                ys6 ys6Var = ((xs6) obj).b;
                double d2 = currentTimeMillis2 - ys6Var.h0;
                ys6Var.h0 = currentTimeMillis2;
                int i12 = (int) (ys6Var.f0 - d2);
                ys6Var.f0 = i12;
                if (i12 <= 1000) {
                    ys6Var.setProblemTextVisible(true);
                    ys6Var.w.setVisibility(8);
                    ws6 ws6Var2 = ys6Var.y;
                    if (ws6Var2 != null) {
                        ws6Var2.setVisibility(0);
                    }
                    ys6Var.s();
                    break;
                }
                break;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                ys6 ys6Var2 = ((xs6) obj).b;
                double d3 = ys6Var2.g0;
                ws6 ws6Var3 = ys6Var2.w;
                ys6Var2.g0 = currentTimeMillis3;
                int i13 = (int) (ys6Var2.e0 - (currentTimeMillis3 - d3));
                ys6Var2.e0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = ys6Var2.m0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (ys6Var2.l0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                ws6Var3.setText(on6.a0("SmsAvailableIn", null, 2131744895, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            ws6Var3.setText(on6.a0("ResendSmsAvailableIn", null, 2131745722, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        ws6Var3.setText(on6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    ys6Var2.t();
                    int i18 = ys6Var2.m0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            ws6Var3.setText(on6.M0(2131745781, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            ws6Var3.setText(on6.M0(2131745780, null));
                        } else {
                            ws6Var3.setText(on6.M0(2131745779, "RequestSmsButton"));
                        }
                        int i19 = j6c.J9;
                        m7c.X(ws6Var3, i19, null);
                        ws6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 16:
                ((yf5) obj).run();
                break;
            case 17:
                ((kv6) obj).q();
                break;
            case 18:
                rw6 rw6Var = (rw6) obj;
                rw6Var.k = false;
                rw6Var.e();
                break;
            case 19:
                wx6 wx6Var = (wx6) obj;
                if (wx6Var.d) {
                    wx6Var.e = true;
                    wx6Var.r = false;
                    wx6Var.f = 0.0f;
                    wx6Var.h = SystemClock.uptimeMillis();
                    wx6Var.invalidate();
                    break;
                }
                break;
            case 20:
                ((m07) obj).d();
                break;
            case 21:
                n07 n07Var = (n07) obj;
                if (!n07Var.a) {
                    n07Var.a = true;
                    n07Var.b = null;
                    n07Var.c = null;
                    rh5 rh5Var = n07Var.d;
                    n07Var.d = null;
                    if (rh5Var != null) {
                        rh5Var.run();
                        break;
                    }
                }
                break;
            case 22:
                u07 u07Var = (u07) obj;
                try {
                    rz3 rz3Var = new rz3();
                    rz3Var.b = u07Var;
                    Thread thread = new Thread(rz3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 23:
                ((u41) obj).f();
                break;
            case 24:
                gl7 gl7Var = (gl7) obj;
                if (gl7Var != null) {
                    gl7Var.a(null);
                    break;
                }
                break;
            case 25:
                v18.e().k(v18.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 26:
                ((f67) obj).n = -1;
                break;
            case 27:
                bd7 bd7Var = (bd7) obj;
                bd7Var.f();
                bd7Var.e(true);
                break;
            case 28:
                final zd7 zd7Var = (zd7) obj;
                boolean z2 = zd7Var.N;
                boolean z3 = !z2;
                w98 w98Var = zd7Var.e;
                yd7 yd7Var = zd7Var.b;
                if (yd7Var == null || w98Var == null) {
                    zd7Var.T = 0;
                    break;
                } else if (zd7Var.Q && (j7bVar = zd7Var.P) != null && j7bVar.f && !z2) {
                    zd7Var.T = 0;
                    break;
                } else {
                    boolean g = zd7Var.g();
                    if (z2) {
                        int computeVerticalScrollRange = yd7Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - w98Var.h) + zd7Var.s;
                        if (computeVerticalScrollRange <= 0 && zd7Var.f.K() > 0 && (i = zd7Var.T) < 3) {
                            zd7Var.T = i + 1;
                            zd7Var.o(true);
                            break;
                        }
                    } else {
                        f = (-zd7Var.s) - cm.M(6.0f);
                    }
                    zd7Var.T = 0;
                    float f2 = zd7Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z2 && !g) {
                        max += yd7Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    j7b j7bVar2 = zd7Var.P;
                    if (j7bVar2 != null) {
                        j7bVar2.d();
                    }
                    zd7Var.Q = z3;
                    final float translationY = yd7Var.getTranslationY();
                    final float f4 = zd7Var.R;
                    float f5 = z2 ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        zd7Var.P = null;
                        num = Integer.valueOf(z2 ? 0 : 8);
                        if (zd7Var.S && !z2) {
                            zd7Var.S = false;
                            yd7Var.setLayoutManager(zd7Var.getNeededLayoutManager());
                            zd7Var.N = true;
                            zd7Var.o(true);
                        }
                    } else {
                        j7b j7bVar3 = new j7b(new ns4(translationY));
                        k7b k7bVar = new k7b(f3);
                        k7bVar.a(1.0f);
                        k7bVar.b(550.0f);
                        j7bVar3.m = k7bVar;
                        zd7Var.P = j7bVar3;
                        final float f6 = f5;
                        j7bVar3.b(new ey3() { // from class: qd7
                            @Override // ey3
                            public final void a(j7b j7bVar4, float f7, float f8) {
                                zd7 zd7Var2 = zd7.this;
                                zd7Var2.b.setTranslationY(f7);
                                zd7Var2.i();
                                float f9 = translationY;
                                zd7Var2.R = cm.U1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z2) {
                            zd7Var.P.a(new y96(zd7Var, z3, b2));
                        }
                        zd7Var.P.a(new rd7());
                        zd7Var.P.h();
                    }
                    if (num != null && zd7Var.getVisibility() != num.intValue()) {
                        zd7Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            default:
                ((uf7) obj).setVisibility(8);
                break;
        }
    }
}
