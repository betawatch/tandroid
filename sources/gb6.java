// default package

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.TimeZone;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gb6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        hsa hsaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((SurfaceTexture) obj).release();
                break;
            case 1:
                if (!((sc6) ((zj) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    sc6.D0().Y0();
                    break;
                }
                break;
            case 2:
                try {
                    l99 currentListView = ((yd6) ((wd6) obj).j0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 3:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ng6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    gl.F3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 4:
                qg6 qg6Var = (qg6) obj;
                m49 m49Var = qg6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = qg6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    qg6Var.E.L1(editTextBoldCursor2);
                    m49Var.getAnimatedDrawable().I(0, false, false);
                    m49Var.d();
                    break;
                }
                break;
            case 5:
                ((m49) obj).d();
                break;
            case 6:
                double currentTimeMillis = System.currentTimeMillis();
                xg6 xg6Var = (xg6) ((ex3) obj).b;
                double d = xg6Var.R;
                wh6 wh6Var = xg6Var.w;
                xg6Var.R = currentTimeMillis;
                int i2 = (int) (xg6Var.Q - (currentTimeMillis - d));
                xg6Var.Q = i2;
                if (i2 < 1000) {
                    xg6Var.q();
                    int i3 = xg6Var.F;
                    if (i3 == 3 || i3 == 4 || i3 == 2 || i3 == 11) {
                        wh6Var.setTextSize(1, 15.0f);
                        int i4 = xg6Var.F;
                        if (i4 == 4) {
                            wh6Var.setText(sc6.M0(2131745896, null));
                        } else if (i4 == 15) {
                            wh6Var.setText(sc6.M0(2131751404, null));
                        } else if (i4 == 11 || i4 == 3) {
                            wh6Var.setText(sc6.M0(2131745895, null));
                        } else {
                            wh6Var.setText(gl.F2(sc6.M0(2131745897, null), true, 0.0f, 0.0f));
                        }
                        int i5 = pqb.P9;
                        nrb.X(wh6Var, i5, null);
                        wh6Var.setTag(R.id.color_key_tag, Integer.valueOf(i5));
                        break;
                    }
                } else {
                    int i6 = i2 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    wh6Var.setTextSize(1, 13.0f);
                    int i9 = xg6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            wh6Var.setText(sc6.a0(null, null, 2131745016, Integer.valueOf(i7), Integer.valueOf(i8)));
                            break;
                        }
                    } else {
                        wh6Var.setText(sc6.a0(null, null, 2131752602, Integer.valueOf(i7), Integer.valueOf(i8)));
                        break;
                    }
                }
                break;
            case 7:
                double currentTimeMillis2 = System.currentTimeMillis();
                yh6 yh6Var = ((xh6) obj).b;
                double d2 = currentTimeMillis2 - yh6Var.e0;
                yh6Var.e0 = currentTimeMillis2;
                int i10 = (int) (yh6Var.c0 - d2);
                yh6Var.c0 = i10;
                if (i10 <= 1000) {
                    yh6Var.setProblemTextVisible(true);
                    yh6Var.w.setVisibility(8);
                    wh6 wh6Var2 = yh6Var.y;
                    if (wh6Var2 != null) {
                        wh6Var2.setVisibility(0);
                    }
                    yh6Var.s();
                    break;
                }
                break;
            case 8:
                double currentTimeMillis3 = System.currentTimeMillis();
                yh6 yh6Var2 = ((xh6) obj).b;
                double d3 = yh6Var2.d0;
                wh6 wh6Var3 = yh6Var2.w;
                yh6Var2.d0 = currentTimeMillis3;
                int i11 = (int) (yh6Var2.b0 - (currentTimeMillis3 - d3));
                yh6Var2.b0 = i11;
                if (i11 < 1000) {
                    yh6Var2.t();
                    int i12 = yh6Var2.j0;
                    if (i12 == 3 || i12 == 4 || i12 == 2 || i12 == 17 || i12 == 16 || i12 == 11) {
                        if (i12 == 4) {
                            wh6Var3.setText(sc6.M0(2131745896, "RequestCallButton"));
                        } else if (i12 == 11 || i12 == 3) {
                            wh6Var3.setText(sc6.M0(2131745895, null));
                        } else {
                            wh6Var3.setText(sc6.M0(2131745894, "RequestSmsButton"));
                        }
                        int i13 = pqb.P9;
                        nrb.X(wh6Var3, i13, null);
                        wh6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i13));
                        break;
                    }
                } else {
                    int i14 = i11 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = yh6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (yh6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                wh6Var3.setText(sc6.a0("SmsAvailableIn", null, 2131745017, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            wh6Var3.setText(sc6.a0("ResendSmsAvailableIn", null, 2131745838, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        wh6Var3.setText(sc6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                }
            case 9:
                ((d75) obj).run();
                break;
            case 10:
                ((mk6) obj).q();
                break;
            case 11:
                ol6 ol6Var = (ol6) obj;
                ol6Var.k = false;
                ol6Var.c();
                break;
            case 12:
                mm6 mm6Var = (mm6) obj;
                if (mm6Var.d) {
                    mm6Var.e = true;
                    mm6Var.r = false;
                    mm6Var.f = 0.0f;
                    mm6Var.h = SystemClock.uptimeMillis();
                    mm6Var.invalidate();
                    break;
                }
                break;
            case 13:
                rd1 rd1Var = (rd1) obj;
                if (!PhotoViewer.q0().V0()) {
                    MediaController.Z1 = null;
                    MediaController.U();
                    break;
                } else {
                    gb6 gb6Var = new gb6(rd1Var, (byte) 13);
                    MediaController.Z1 = gb6Var;
                    gl.e3(gb6Var, 2000L);
                    break;
                }
            case 14:
                ((pp6) obj).d();
                break;
            case 15:
                wp6 wp6Var = (wp6) obj;
                try {
                    i04 i04Var = new i04();
                    i04Var.b = wp6Var;
                    Thread thread = new Thread(i04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 16:
                ((u21) obj).f();
                break;
            case 17:
                ja7 ja7Var = (ja7) obj;
                if (ja7Var != null) {
                    ja7Var.a(null);
                    break;
                }
                break;
            case 18:
                ep7.e().k(ep7.S4, 0, (TLRPC.Document) obj, 7);
                break;
            case 19:
                ((kv6) obj).n = -1;
                break;
            case 20:
                h27 h27Var = (h27) obj;
                h27Var.f();
                h27Var.e(true);
                break;
            case 21:
                final f37 f37Var = (f37) obj;
                boolean z = f37Var.K;
                boolean z2 = !z;
                qw7 qw7Var = f37Var.e;
                e37 e37Var = f37Var.b;
                if (e37Var != null && qw7Var != null) {
                    if (f37Var.N && (hsaVar = f37Var.M) != null && hsaVar.f && !z) {
                        f37Var.Q = 0;
                        break;
                    } else {
                        boolean g = f37Var.g();
                        if (z) {
                            int computeVerticalScrollRange = e37Var.computeVerticalScrollRange();
                            f = (computeVerticalScrollRange - qw7Var.h) + f37Var.s;
                            if (computeVerticalScrollRange <= 0 && f37Var.f.K() > 0 && (i = f37Var.Q) < 3) {
                                f37Var.Q = i + 1;
                                f37Var.o(true);
                                break;
                            }
                        } else {
                            f = (-f37Var.s) - gl.M(6.0f);
                        }
                        f37Var.Q = 0;
                        float f2 = f37Var.w;
                        float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                        if (!z && !g) {
                            max += e37Var.computeVerticalScrollOffset();
                        }
                        final float f3 = max;
                        hsa hsaVar2 = f37Var.M;
                        if (hsaVar2 != null) {
                            hsaVar2.d();
                        }
                        f37Var.N = z2;
                        final float translationY = e37Var.getTranslationY();
                        final float f4 = f37Var.O;
                        float f5 = z ? 0.0f : 1.0f;
                        if (translationY == f3) {
                            f37Var.M = null;
                            num = Integer.valueOf(z ? 0 : 8);
                            if (f37Var.P && !z) {
                                f37Var.P = false;
                                e37Var.setLayoutManager(f37Var.getNeededLayoutManager());
                                f37Var.K = true;
                                f37Var.o(true);
                            }
                        } else {
                            hsa hsaVar3 = new hsa(new tl4(translationY));
                            isa isaVar = new isa(f3);
                            isaVar.a(1.0f);
                            isaVar.b(550.0f);
                            hsaVar3.m = isaVar;
                            f37Var.M = hsaVar3;
                            final float f6 = f5;
                            hsaVar3.b(new at3() { // from class: w27
                                @Override // at3
                                public final void a(hsa hsaVar4, float f7, float f8) {
                                    f37 f37Var2 = f37.this;
                                    f37Var2.b.setTranslationY(f7);
                                    f37Var2.i();
                                    float f9 = translationY;
                                    f37Var2.O = gl.S1(f4, f6, (f7 - f9) / (f3 - f9));
                                }
                            });
                            if (!z) {
                                f37Var.M.a(new gz5(f37Var, z2, b2));
                            }
                            f37Var.M.a(new x27());
                            f37Var.M.h();
                        }
                        if (num != null && f37Var.getVisibility() != num.intValue()) {
                            f37Var.setVisibility(num.intValue());
                            break;
                        }
                    }
                } else {
                    f37Var.Q = 0;
                    break;
                }
                break;
            case 22:
                ((r12) obj).setVisibility(8);
                break;
            case 23:
                ry7 ry7Var = (ry7) obj;
                ry7Var.z0 = true;
                ry7Var.s();
                break;
            case 24:
                ((t67) ((f57) obj).T).n.f();
                break;
            case 25:
                ((b77) obj).a();
                break;
            case 26:
                gl.F3(((h87) obj).p1);
                break;
            case 27:
                ((in1) obj).run();
                break;
            case 28:
                g8b g8bVar = ((ge7) obj).E;
                if (g8bVar != null) {
                    g8bVar.p(3, true);
                    break;
                }
                break;
            default:
                ((cf2) obj).a(null);
                break;
        }
    }
}
