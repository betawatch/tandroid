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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pc6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        mva mvaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                DictationAsr.s0((lo3) ((no3) obj).b, false, new qc6());
                break;
            case 1:
                vc6 vc6Var = (vc6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = vc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    uc6 uc6Var = (uc6) obj2;
                    if (uc6Var.b && uptimeMillis - uc6Var.c > 5000) {
                        arrayList.remove(uc6Var);
                        vc6Var.removeView(uc6Var);
                    }
                }
                pc6 pc6Var = vc6Var.h;
                vc6Var.removeCallbacks(pc6Var);
                if (!arrayList.isEmpty()) {
                    vc6Var.postDelayed(pc6Var, 500L);
                    break;
                }
                break;
            case 2:
                od6 od6Var = (od6) obj;
                ArrayList arrayList3 = od6Var.s;
                pc6 pc6Var2 = od6Var.F;
                if (pc6Var2 != null) {
                    ol.r(pc6Var2);
                    od6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(od6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nd6 nd6Var = (nd6) arrayList3.get(size2);
                    ArrayList arrayList4 = nd6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            md6 md6Var = (md6) obj3;
                            long j = md6Var.g;
                            if (j <= 0 || currentTime - md6Var.d > xj5.b(nd6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new b23(od6Var, (byte) 29));
                od6Var.n.O(true);
                od6Var.t(true);
                od6Var.l();
                break;
            case 3:
                rj8 rj8Var = ((zd6) obj).e.a;
                if (rj8Var != null) {
                    rj8Var.e();
                    break;
                }
                break;
            case 4:
                ((SurfaceTexture) obj).release();
                break;
            case 5:
                if (!((of6) ((hk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    of6.D0().Y0();
                    break;
                }
                break;
            case 6:
                try {
                    lc9 currentListView = ((ug6) ((sg6) obj).t0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 7:
                EditTextBoldCursor[] editTextBoldCursorArr = ((jj6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 8:
                mj6 mj6Var = (mj6) obj;
                n79 n79Var = mj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = mj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    mj6Var.E.M1(editTextBoldCursor2);
                    n79Var.getAnimatedDrawable().J(0, false, false);
                    n79Var.d();
                    break;
                }
                break;
            case 9:
                ((n79) obj).d();
                break;
            case 10:
                double currentTimeMillis = System.currentTimeMillis();
                tj6 tj6Var = (tj6) ((yy3) obj).b;
                double d = tj6Var.R;
                sk6 sk6Var = tj6Var.w;
                tj6Var.R = currentTimeMillis;
                int i4 = (int) (tj6Var.Q - (currentTimeMillis - d));
                tj6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    sk6Var.setTextSize(1, 13.0f);
                    int i8 = tj6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            sk6Var.setText(of6.a0(null, null, 2131745011, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        sk6Var.setText(of6.a0(null, null, 2131752602, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    tj6Var.q();
                    int i9 = tj6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        sk6Var.setTextSize(1, 15.0f);
                        int i10 = tj6Var.F;
                        if (i10 == 4) {
                            sk6Var.setText(of6.M0(2131745891, null));
                        } else if (i10 == 15) {
                            sk6Var.setText(of6.M0(2131751404, null));
                        } else if (i10 == 11 || i10 == 3) {
                            sk6Var.setText(of6.M0(2131745890, null));
                        } else {
                            sk6Var.setText(ol.F2(of6.M0(2131745892, null), true, 0.0f, 0.0f));
                        }
                        int i11 = wtb.P9;
                        uub.X(sk6Var, i11, null);
                        sk6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 11:
                double currentTimeMillis2 = System.currentTimeMillis();
                uk6 uk6Var = ((tk6) obj).b;
                double d2 = currentTimeMillis2 - uk6Var.e0;
                uk6Var.e0 = currentTimeMillis2;
                int i12 = (int) (uk6Var.c0 - d2);
                uk6Var.c0 = i12;
                if (i12 <= 1000) {
                    uk6Var.setProblemTextVisible(true);
                    uk6Var.w.setVisibility(8);
                    sk6 sk6Var2 = uk6Var.y;
                    if (sk6Var2 != null) {
                        sk6Var2.setVisibility(0);
                    }
                    uk6Var.s();
                    break;
                }
                break;
            case 12:
                double currentTimeMillis3 = System.currentTimeMillis();
                uk6 uk6Var2 = ((tk6) obj).b;
                double d3 = uk6Var2.d0;
                sk6 sk6Var3 = uk6Var2.w;
                uk6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (uk6Var2.b0 - (currentTimeMillis3 - d3));
                uk6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = uk6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (uk6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                sk6Var3.setText(of6.a0("SmsAvailableIn", null, 2131745012, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            sk6Var3.setText(of6.a0("ResendSmsAvailableIn", null, 2131745833, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        sk6Var3.setText(of6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    uk6Var2.t();
                    int i18 = uk6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            sk6Var3.setText(of6.M0(2131745891, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            sk6Var3.setText(of6.M0(2131745890, null));
                        } else {
                            sk6Var3.setText(of6.M0(2131745889, "RequestSmsButton"));
                        }
                        int i19 = wtb.P9;
                        uub.X(sk6Var3, i19, null);
                        sk6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 13:
                ((y95) obj).run();
                break;
            case 14:
                ((gn6) obj).q();
                break;
            case 15:
                io6 io6Var = (io6) obj;
                io6Var.k = false;
                io6Var.e();
                break;
            case 16:
                fp6 fp6Var = (fp6) obj;
                if (fp6Var.d) {
                    fp6Var.e = true;
                    fp6Var.r = false;
                    fp6Var.f = 0.0f;
                    fp6Var.h = SystemClock.uptimeMillis();
                    fp6Var.invalidate();
                    break;
                }
                break;
            case 17:
                ((is6) obj).d();
                break;
            case 18:
                ps6 ps6Var = (ps6) obj;
                try {
                    fw3 fw3Var = new fw3();
                    fw3Var.b = ps6Var;
                    Thread thread = new Thread(fw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 19:
                ((r31) obj).f();
                break;
            case 20:
                ed7 ed7Var = (ed7) obj;
                if (ed7Var != null) {
                    ed7Var.a(null);
                    break;
                }
                break;
            case 21:
                ds7.e().k(ds7.S4, 0, (TLRPC.Document) obj, 7);
                break;
            case 22:
                ((cy6) obj).n = -1;
                break;
            case 23:
                a57 a57Var = (a57) obj;
                a57Var.f();
                a57Var.e(true);
                break;
            case 24:
                final y57 y57Var = (y57) obj;
                boolean z = y57Var.K;
                boolean z2 = !z;
                rz7 rz7Var = y57Var.e;
                x57 x57Var = y57Var.b;
                if (x57Var == null || rz7Var == null) {
                    y57Var.Q = 0;
                    break;
                } else if (y57Var.N && (mvaVar = y57Var.M) != null && mvaVar.f && !z) {
                    y57Var.Q = 0;
                    break;
                } else {
                    boolean g = y57Var.g();
                    if (z) {
                        int computeVerticalScrollRange = x57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - rz7Var.h) + y57Var.s;
                        if (computeVerticalScrollRange <= 0 && y57Var.f.K() > 0 && (i = y57Var.Q) < 3) {
                            y57Var.Q = i + 1;
                            y57Var.o(true);
                            break;
                        }
                    } else {
                        f = (-y57Var.s) - ol.M(6.0f);
                    }
                    y57Var.Q = 0;
                    float f2 = y57Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z && !g) {
                        max += x57Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    mva mvaVar2 = y57Var.M;
                    if (mvaVar2 != null) {
                        mvaVar2.d();
                    }
                    y57Var.N = z2;
                    final float translationY = x57Var.getTranslationY();
                    final float f4 = y57Var.O;
                    float f5 = z ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        y57Var.M = null;
                        num = Integer.valueOf(z ? 0 : 8);
                        if (y57Var.P && !z) {
                            y57Var.P = false;
                            x57Var.setLayoutManager(y57Var.getNeededLayoutManager());
                            y57Var.K = true;
                            y57Var.o(true);
                        }
                    } else {
                        mva mvaVar3 = new mva(new on4(translationY));
                        nva nvaVar = new nva(f3);
                        nvaVar.a(1.0f);
                        nvaVar.b(550.0f);
                        mvaVar3.m = nvaVar;
                        y57Var.M = mvaVar3;
                        final float f6 = f5;
                        mvaVar3.b(new su3() { // from class: p57
                            @Override // su3
                            public final void a(mva mvaVar4, float f7, float f8) {
                                y57 y57Var2 = y57.this;
                                y57Var2.b.setTranslationY(f7);
                                y57Var2.i();
                                float f9 = translationY;
                                y57Var2.O = ol.S1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z) {
                            y57Var.M.a(new a26(y57Var, z2, b2));
                        }
                        y57Var.M.a(new q57());
                        y57Var.M.h();
                    }
                    if (num != null && y57Var.getVisibility() != num.intValue()) {
                        y57Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            case 25:
                ((t77) obj).setVisibility(8);
                break;
            case 26:
                s18 s18Var = (s18) obj;
                s18Var.z0 = true;
                s18Var.s();
                break;
            case 27:
                ((o97) ((z77) obj).T).n.f();
                break;
            case 28:
                ((w97) obj).a();
                break;
            default:
                ol.F3(((cb7) obj).l1);
                break;
        }
    }
}
