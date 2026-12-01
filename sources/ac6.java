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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ac6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        tua tuaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                cc6 cc6Var = (cc6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = cc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    bc6 bc6Var = (bc6) obj2;
                    if (bc6Var.b && uptimeMillis - bc6Var.c > 5000) {
                        arrayList.remove(bc6Var);
                        cc6Var.removeView(bc6Var);
                    }
                }
                ac6 ac6Var = cc6Var.h;
                cc6Var.removeCallbacks(ac6Var);
                if (!arrayList.isEmpty()) {
                    cc6Var.postDelayed(ac6Var, 500L);
                    break;
                }
                break;
            case 1:
                vc6 vc6Var = (vc6) obj;
                ArrayList arrayList3 = vc6Var.s;
                ac6 ac6Var2 = vc6Var.F;
                if (ac6Var2 != null) {
                    gl.r(ac6Var2);
                    vc6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(vc6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    uc6 uc6Var = (uc6) arrayList3.get(size2);
                    ArrayList arrayList4 = uc6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            tc6 tc6Var = (tc6) obj3;
                            long j = tc6Var.g;
                            if (j <= 0 || currentTime - tc6Var.d > ej5.b(uc6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new i13(vc6Var, (byte) 29));
                vc6Var.n.O(true);
                vc6Var.t(true);
                vc6Var.l();
                break;
            case 2:
                aj8 aj8Var = ((gd6) obj).e.a;
                if (aj8Var != null) {
                    aj8Var.e();
                    break;
                }
                break;
            case 3:
                ((SurfaceTexture) obj).release();
                break;
            case 4:
                if (!((ve6) ((zj) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ve6.D0().Y0();
                    break;
                }
                break;
            case 5:
                try {
                    tb9 currentListView = ((bg6) ((zf6) obj).p0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 6:
                EditTextBoldCursor[] editTextBoldCursorArr = ((qi6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    gl.F3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 7:
                ti6 ti6Var = (ti6) obj;
                u69 u69Var = ti6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = ti6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    ti6Var.E.L1(editTextBoldCursor2);
                    u69Var.getAnimatedDrawable().I(0, false, false);
                    u69Var.d();
                    break;
                }
                break;
            case 8:
                ((u69) obj).d();
                break;
            case 9:
                double currentTimeMillis = System.currentTimeMillis();
                aj6 aj6Var = (aj6) ((fy3) obj).b;
                double d = aj6Var.R;
                zj6 zj6Var = aj6Var.w;
                aj6Var.R = currentTimeMillis;
                int i4 = (int) (aj6Var.Q - (currentTimeMillis - d));
                aj6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    zj6Var.setTextSize(1, 13.0f);
                    int i8 = aj6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            zj6Var.setText(ve6.a0(null, null, 2131745016, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        zj6Var.setText(ve6.a0(null, null, 2131752602, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    aj6Var.q();
                    int i9 = aj6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        zj6Var.setTextSize(1, 15.0f);
                        int i10 = aj6Var.F;
                        if (i10 == 4) {
                            zj6Var.setText(ve6.M0(2131745896, null));
                        } else if (i10 == 15) {
                            zj6Var.setText(ve6.M0(2131751404, null));
                        } else if (i10 == 11 || i10 == 3) {
                            zj6Var.setText(ve6.M0(2131745895, null));
                        } else {
                            zj6Var.setText(gl.F2(ve6.M0(2131745897, null), true, 0.0f, 0.0f));
                        }
                        int i11 = ctb.P9;
                        aub.X(zj6Var, i11, null);
                        zj6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 10:
                double currentTimeMillis2 = System.currentTimeMillis();
                bk6 bk6Var = ((ak6) obj).b;
                double d2 = currentTimeMillis2 - bk6Var.e0;
                bk6Var.e0 = currentTimeMillis2;
                int i12 = (int) (bk6Var.c0 - d2);
                bk6Var.c0 = i12;
                if (i12 <= 1000) {
                    bk6Var.setProblemTextVisible(true);
                    bk6Var.w.setVisibility(8);
                    zj6 zj6Var2 = bk6Var.y;
                    if (zj6Var2 != null) {
                        zj6Var2.setVisibility(0);
                    }
                    bk6Var.s();
                    break;
                }
                break;
            case 11:
                double currentTimeMillis3 = System.currentTimeMillis();
                bk6 bk6Var2 = ((ak6) obj).b;
                double d3 = bk6Var2.d0;
                zj6 zj6Var3 = bk6Var2.w;
                bk6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (bk6Var2.b0 - (currentTimeMillis3 - d3));
                bk6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = bk6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (bk6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                zj6Var3.setText(ve6.a0("SmsAvailableIn", null, 2131745017, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            zj6Var3.setText(ve6.a0("ResendSmsAvailableIn", null, 2131745838, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        zj6Var3.setText(ve6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    bk6Var2.t();
                    int i18 = bk6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            zj6Var3.setText(ve6.M0(2131745896, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            zj6Var3.setText(ve6.M0(2131745895, null));
                        } else {
                            zj6Var3.setText(ve6.M0(2131745894, "RequestSmsButton"));
                        }
                        int i19 = ctb.P9;
                        aub.X(zj6Var3, i19, null);
                        zj6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 12:
                ((f95) obj).run();
                break;
            case 13:
                ((om6) obj).q();
                break;
            case 14:
                qn6 qn6Var = (qn6) obj;
                qn6Var.k = false;
                qn6Var.e();
                break;
            case 15:
                no6 no6Var = (no6) obj;
                if (no6Var.d) {
                    no6Var.e = true;
                    no6Var.r = false;
                    no6Var.f = 0.0f;
                    no6Var.h = SystemClock.uptimeMillis();
                    no6Var.invalidate();
                    break;
                }
                break;
            case 16:
                ((qr6) obj).d();
                break;
            case 17:
                xr6 xr6Var = (xr6) obj;
                try {
                    mv3 mv3Var = new mv3();
                    mv3Var.b = xr6Var;
                    Thread thread = new Thread(mv3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 18:
                ((f31) obj).f();
                break;
            case 19:
                mc7 mc7Var = (mc7) obj;
                if (mc7Var != null) {
                    mc7Var.a(null);
                    break;
                }
                break;
            case 20:
                nr7.e().k(nr7.S4, 0, (TLRPC.Document) obj, 7);
                break;
            case 21:
                ((lx6) obj).n = -1;
                break;
            case 22:
                i47 i47Var = (i47) obj;
                i47Var.f();
                i47Var.e(true);
                break;
            case 23:
                final g57 g57Var = (g57) obj;
                boolean z = g57Var.K;
                boolean z2 = !z;
                bz7 bz7Var = g57Var.e;
                f57 f57Var = g57Var.b;
                if (f57Var == null || bz7Var == null) {
                    g57Var.Q = 0;
                    break;
                } else if (g57Var.N && (tuaVar = g57Var.M) != null && tuaVar.f && !z) {
                    g57Var.Q = 0;
                    break;
                } else {
                    boolean g = g57Var.g();
                    if (z) {
                        int computeVerticalScrollRange = f57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - bz7Var.h) + g57Var.s;
                        if (computeVerticalScrollRange <= 0 && g57Var.f.K() > 0 && (i = g57Var.Q) < 3) {
                            g57Var.Q = i + 1;
                            g57Var.o(true);
                            break;
                        }
                    } else {
                        f = (-g57Var.s) - gl.M(6.0f);
                    }
                    g57Var.Q = 0;
                    float f2 = g57Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z && !g) {
                        max += f57Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    tua tuaVar2 = g57Var.M;
                    if (tuaVar2 != null) {
                        tuaVar2.d();
                    }
                    g57Var.N = z2;
                    final float translationY = f57Var.getTranslationY();
                    final float f4 = g57Var.O;
                    float f5 = z ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        g57Var.M = null;
                        num = Integer.valueOf(z ? 0 : 8);
                        if (g57Var.P && !z) {
                            g57Var.P = false;
                            f57Var.setLayoutManager(g57Var.getNeededLayoutManager());
                            g57Var.K = true;
                            g57Var.o(true);
                        }
                    } else {
                        tua tuaVar3 = new tua(new wm4(translationY));
                        uua uuaVar = new uua(f3);
                        uuaVar.a(1.0f);
                        uuaVar.b(550.0f);
                        tuaVar3.m = uuaVar;
                        g57Var.M = tuaVar3;
                        final float f6 = f5;
                        tuaVar3.b(new zt3() { // from class: x47
                            @Override // zt3
                            public final void a(tua tuaVar4, float f7, float f8) {
                                g57 g57Var2 = g57.this;
                                g57Var2.b.setTranslationY(f7);
                                g57Var2.i();
                                float f9 = translationY;
                                g57Var2.O = gl.S1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z) {
                            g57Var.M.a(new h16(g57Var, z2, b2));
                        }
                        g57Var.M.a(new y47());
                        g57Var.M.h();
                    }
                    if (num != null && g57Var.getVisibility() != num.intValue()) {
                        g57Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            case 24:
                ((b77) obj).setVisibility(8);
                break;
            case 25:
                c18 c18Var = (c18) obj;
                c18Var.z0 = true;
                c18Var.s();
                break;
            case 26:
                ((w87) ((h77) obj).T).n.f();
                break;
            case 27:
                ((e97) obj).a();
                break;
            case 28:
                gl.F3(((ka7) obj).l1);
                break;
            default:
                ((un1) obj).run();
                break;
        }
    }
}
