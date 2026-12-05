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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ka6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        axa axaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                la6 la6Var = (la6) obj;
                z69 z69Var = la6Var.d;
                if (z69Var != null) {
                    la6Var.i0(z69Var.getCurrentLink());
                    break;
                }
                break;
            case 1:
                DictationAsr.x0((mo3) ((oo3) obj).b, false, new bd6());
                break;
            case 2:
                gd6 gd6Var = (gd6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = gd6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    fd6 fd6Var = (fd6) obj2;
                    if (fd6Var.b && uptimeMillis - fd6Var.c > 5000) {
                        arrayList.remove(fd6Var);
                        gd6Var.removeView(fd6Var);
                    }
                }
                ka6 ka6Var = gd6Var.h;
                gd6Var.removeCallbacks(ka6Var);
                if (!arrayList.isEmpty()) {
                    gd6Var.postDelayed(ka6Var, 500L);
                    break;
                }
                break;
            case 3:
                ae6 ae6Var = (ae6) obj;
                ArrayList arrayList3 = ae6Var.s;
                ka6 ka6Var2 = ae6Var.F;
                if (ka6Var2 != null) {
                    pl.r(ka6Var2);
                    ae6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(ae6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    zd6 zd6Var = (zd6) arrayList3.get(size2);
                    ArrayList arrayList4 = zd6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            yd6 yd6Var = (yd6) obj3;
                            long j = yd6Var.g;
                            if (j <= 0 || currentTime - yd6Var.d > hk5.b(zd6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new b23(ae6Var, (byte) 29));
                ae6Var.n.O(true);
                ae6Var.t(true);
                ae6Var.l();
                break;
            case 4:
                zk8 zk8Var = ((le6) obj).e.a;
                if (zk8Var != null) {
                    zk8Var.e();
                    break;
                }
                break;
            case 5:
                ((SurfaceTexture) obj).release();
                break;
            case 6:
                if (!((ag6) ((ik) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ag6.D0().Y0();
                    break;
                }
                break;
            case 7:
                try {
                    td9 currentListView = ((gh6) ((eh6) obj).t0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((vj6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pl.G3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 9:
                yj6 yj6Var = (yj6) obj;
                x89 x89Var = yj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = yj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    yj6Var.E.M1(editTextBoldCursor2);
                    x89Var.getAnimatedDrawable().J(0, false, false);
                    x89Var.d();
                    break;
                }
                break;
            case 10:
                ((x89) obj).d();
                break;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                fk6 fk6Var = (fk6) ((az3) obj).b;
                double d = fk6Var.R;
                el6 el6Var = fk6Var.w;
                fk6Var.R = currentTimeMillis;
                int i4 = (int) (fk6Var.Q - (currentTimeMillis - d));
                fk6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    el6Var.setTextSize(1, 13.0f);
                    int i8 = fk6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            el6Var.setText(ag6.a0(null, null, 2131744968, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        el6Var.setText(ag6.a0(null, null, 2131752602, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    fk6Var.q();
                    int i9 = fk6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        el6Var.setTextSize(1, 15.0f);
                        int i10 = fk6Var.F;
                        if (i10 == 4) {
                            el6Var.setText(ag6.M0(2131745849, null));
                        } else if (i10 == 15) {
                            el6Var.setText(ag6.M0(2131751404, null));
                        } else if (i10 == 11 || i10 == 3) {
                            el6Var.setText(ag6.M0(2131745848, null));
                        } else {
                            el6Var.setText(pl.G2(ag6.M0(2131745850, null), true, 0.0f, 0.0f));
                        }
                        int i11 = lvb.P9;
                        jwb.X(el6Var, i11, null);
                        el6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                gl6 gl6Var = ((fl6) obj).b;
                double d2 = currentTimeMillis2 - gl6Var.e0;
                gl6Var.e0 = currentTimeMillis2;
                int i12 = (int) (gl6Var.c0 - d2);
                gl6Var.c0 = i12;
                if (i12 <= 1000) {
                    gl6Var.setProblemTextVisible(true);
                    gl6Var.w.setVisibility(8);
                    el6 el6Var2 = gl6Var.y;
                    if (el6Var2 != null) {
                        el6Var2.setVisibility(0);
                    }
                    gl6Var.s();
                    break;
                }
                break;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                gl6 gl6Var2 = ((fl6) obj).b;
                double d3 = gl6Var2.d0;
                el6 el6Var3 = gl6Var2.w;
                gl6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (gl6Var2.b0 - (currentTimeMillis3 - d3));
                gl6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = gl6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (gl6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                el6Var3.setText(ag6.a0("SmsAvailableIn", null, 2131744969, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            el6Var3.setText(ag6.a0("ResendSmsAvailableIn", null, 2131745790, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        el6Var3.setText(ag6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    gl6Var2.t();
                    int i18 = gl6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            el6Var3.setText(ag6.M0(2131745849, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            el6Var3.setText(ag6.M0(2131745848, null));
                        } else {
                            el6Var3.setText(ag6.M0(2131745847, "RequestSmsButton"));
                        }
                        int i19 = lvb.P9;
                        jwb.X(el6Var3, i19, null);
                        el6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 14:
                ((ia5) obj).run();
                break;
            case 15:
                ((sn6) obj).q();
                break;
            case 16:
                uo6 uo6Var = (uo6) obj;
                uo6Var.k = false;
                uo6Var.e();
                break;
            case 17:
                rp6 rp6Var = (rp6) obj;
                if (rp6Var.d) {
                    rp6Var.e = true;
                    rp6Var.r = false;
                    rp6Var.f = 0.0f;
                    rp6Var.h = SystemClock.uptimeMillis();
                    rp6Var.invalidate();
                    break;
                }
                break;
            case 18:
                ((us6) obj).d();
                break;
            case 19:
                bt6 bt6Var = (bt6) obj;
                try {
                    hw3 hw3Var = new hw3();
                    hw3Var.b = bt6Var;
                    Thread thread = new Thread(hw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 20:
                ((s31) obj).f();
                break;
            case 21:
                rd7 rd7Var = (rd7) obj;
                if (rd7Var != null) {
                    rd7Var.a(null);
                    break;
                }
                break;
            case 22:
                rt7.e().k(rt7.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 23:
                ((py6) obj).n = -1;
                break;
            case 24:
                m57 m57Var = (m57) obj;
                m57Var.f();
                m57Var.e(true);
                break;
            case 25:
                final k67 k67Var = (k67) obj;
                boolean z = k67Var.K;
                boolean z2 = !z;
                z08 z08Var = k67Var.e;
                j67 j67Var = k67Var.b;
                if (j67Var == null || z08Var == null) {
                    k67Var.Q = 0;
                    break;
                } else if (k67Var.N && (axaVar = k67Var.M) != null && axaVar.f && !z) {
                    k67Var.Q = 0;
                    break;
                } else {
                    boolean g = k67Var.g();
                    if (z) {
                        int computeVerticalScrollRange = j67Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - z08Var.h) + k67Var.s;
                        if (computeVerticalScrollRange <= 0 && k67Var.f.K() > 0 && (i = k67Var.Q) < 3) {
                            k67Var.Q = i + 1;
                            k67Var.o(true);
                            break;
                        }
                    } else {
                        f = (-k67Var.s) - pl.M(6.0f);
                    }
                    k67Var.Q = 0;
                    float f2 = k67Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z && !g) {
                        max += j67Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    axa axaVar2 = k67Var.M;
                    if (axaVar2 != null) {
                        axaVar2.d();
                    }
                    k67Var.N = z2;
                    final float translationY = j67Var.getTranslationY();
                    final float f4 = k67Var.O;
                    float f5 = z ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        k67Var.M = null;
                        num = Integer.valueOf(z ? 0 : 8);
                        if (k67Var.P && !z) {
                            k67Var.P = false;
                            j67Var.setLayoutManager(k67Var.getNeededLayoutManager());
                            k67Var.K = true;
                            k67Var.o(true);
                        }
                    } else {
                        axa axaVar3 = new axa(new zn4(translationY));
                        bxa bxaVar = new bxa(f3);
                        bxaVar.a(1.0f);
                        bxaVar.b(550.0f);
                        axaVar3.m = bxaVar;
                        k67Var.M = axaVar3;
                        final float f6 = f5;
                        axaVar3.b(new uu3() { // from class: b67
                            @Override // uu3
                            public final void a(axa axaVar4, float f7, float f8) {
                                k67 k67Var2 = k67.this;
                                k67Var2.b.setTranslationY(f7);
                                k67Var2.i();
                                float f9 = translationY;
                                k67Var2.O = pl.T1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z) {
                            k67Var.M.a(new l26(k67Var, z2, b2));
                        }
                        k67Var.M.a(new c67());
                        k67Var.M.h();
                    }
                    if (num != null && k67Var.getVisibility() != num.intValue()) {
                        k67Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            case 26:
                ((f87) obj).setVisibility(8);
                break;
            case 27:
                a38 a38Var = (a38) obj;
                a38Var.z0 = true;
                a38Var.s();
                break;
            case 28:
                ((aa7) ((l87) obj).T).n.f();
                break;
            default:
                ((ia7) obj).a();
                break;
        }
    }
}
