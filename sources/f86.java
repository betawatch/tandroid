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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        mza mzaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g86) obj).a.B0.setVisibility(8);
                break;
            case 1:
                r86 r86Var = (r86) obj;
                LaunchActivity launchActivity = r86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    r86Var.requestLayout();
                    break;
                }
                break;
            case 2:
                bb6 bb6Var = ((ta6) obj).c;
                bb6Var.n1.presentFragment(sbb.f0(bb6Var.Z0(), true));
                break;
            case 3:
                sc6 sc6Var = (sc6) obj;
                j99 j99Var = sc6Var.d;
                if (j99Var != null) {
                    sc6Var.j0(j99Var.getCurrentLink());
                    break;
                }
                break;
            case 4:
                nf6 nf6Var = (nf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = nf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    mf6 mf6Var = (mf6) obj2;
                    if (mf6Var.b && uptimeMillis - mf6Var.c > 5000) {
                        arrayList.remove(mf6Var);
                        nf6Var.removeView(mf6Var);
                    }
                }
                f86 f86Var = nf6Var.h;
                nf6Var.removeCallbacks(f86Var);
                if (!arrayList.isEmpty()) {
                    nf6Var.postDelayed(f86Var, 500L);
                    break;
                }
                break;
            case 5:
                hg6 hg6Var = (hg6) obj;
                ArrayList arrayList3 = hg6Var.s;
                f86 f86Var2 = hg6Var.F;
                if (f86Var2 != null) {
                    bm.r(f86Var2);
                    hg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(hg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    gg6 gg6Var = (gg6) arrayList3.get(size2);
                    ArrayList arrayList4 = gg6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            fg6 fg6Var = (fg6) obj3;
                            long j = fg6Var.g;
                            if (j <= 0 || currentTime - fg6Var.d > nm5.b(gg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new tf6(hg6Var, (byte) 0));
                hg6Var.n.O(true);
                hg6Var.t(true);
                hg6Var.l();
                break;
            case 6:
                gn8 gn8Var = ((sg6) obj).e.a;
                if (gn8Var != null) {
                    gn8Var.e();
                    break;
                }
                break;
            case 7:
                ((SurfaceTexture) obj).release();
                break;
            case 8:
                if (!((hi6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    hi6.D0().Y0();
                    break;
                }
                break;
            case 9:
                try {
                    dg9 currentListView = ((nj6) ((lj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((cm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 11:
                fm6 fm6Var = (fm6) obj;
                gb9 gb9Var = fm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = fm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    fm6Var.E.O1(editTextBoldCursor2);
                    gb9Var.getAnimatedDrawable().J(0, false, false);
                    gb9Var.d();
                    break;
                }
                break;
            case 12:
                ((gb9) obj).d();
                break;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                mm6 mm6Var = (mm6) ((wz3) obj).b;
                double d = mm6Var.R;
                mn6 mn6Var = mm6Var.w;
                mm6Var.R = currentTimeMillis;
                int i4 = (int) (mm6Var.Q - (currentTimeMillis - d));
                mm6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    mn6Var.setTextSize(1, 13.0f);
                    int i8 = mm6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            mn6Var.setText(hi6.a0(null, null, 2131744930, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        mn6Var.setText(hi6.a0(null, null, 2131752604, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    mm6Var.q();
                    int i9 = mm6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        mn6Var.setTextSize(1, 15.0f);
                        int i10 = mm6Var.F;
                        if (i10 == 4) {
                            mn6Var.setText(hi6.M0(2131745817, null));
                        } else if (i10 == 15) {
                            mn6Var.setText(hi6.M0(2131751406, null));
                        } else if (i10 == 11 || i10 == 3) {
                            mn6Var.setText(hi6.M0(2131745816, null));
                        } else {
                            mn6Var.setText(bm.H2(hi6.M0(2131745818, null), true, 0.0f, 0.0f));
                        }
                        int i11 = cyb.J9;
                        ezb.X(mn6Var, i11, null);
                        mn6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                on6 on6Var = ((nn6) obj).b;
                double d2 = currentTimeMillis2 - on6Var.e0;
                on6Var.e0 = currentTimeMillis2;
                int i12 = (int) (on6Var.c0 - d2);
                on6Var.c0 = i12;
                if (i12 <= 1000) {
                    on6Var.setProblemTextVisible(true);
                    on6Var.w.setVisibility(8);
                    mn6 mn6Var2 = on6Var.y;
                    if (mn6Var2 != null) {
                        mn6Var2.setVisibility(0);
                    }
                    on6Var.s();
                    break;
                }
                break;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                on6 on6Var2 = ((nn6) obj).b;
                double d3 = on6Var2.d0;
                mn6 mn6Var3 = on6Var2.w;
                on6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (on6Var2.b0 - (currentTimeMillis3 - d3));
                on6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = on6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (on6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                mn6Var3.setText(hi6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            mn6Var3.setText(hi6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        mn6Var3.setText(hi6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    on6Var2.t();
                    int i18 = on6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            mn6Var3.setText(hi6.M0(2131745817, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            mn6Var3.setText(hi6.M0(2131745816, null));
                        } else {
                            mn6Var3.setText(hi6.M0(2131745815, "RequestSmsButton"));
                        }
                        int i19 = cyb.J9;
                        ezb.X(mn6Var3, i19, null);
                        mn6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 16:
                ((gb5) obj).run();
                break;
            case 17:
                ((aq6) obj).q();
                break;
            case 18:
                cr6 cr6Var = (cr6) obj;
                cr6Var.k = false;
                cr6Var.e();
                break;
            case 19:
                zr6 zr6Var = (zr6) obj;
                if (zr6Var.d) {
                    zr6Var.e = true;
                    zr6Var.r = false;
                    zr6Var.f = 0.0f;
                    zr6Var.h = SystemClock.uptimeMillis();
                    zr6Var.invalidate();
                    break;
                }
                break;
            case 20:
                ((qu6) obj).d();
                break;
            case 21:
                ru6 ru6Var = (ru6) obj;
                if (!ru6Var.a) {
                    ru6Var.a = true;
                    ru6Var.b = null;
                    ru6Var.c = null;
                    vc5 vc5Var = ru6Var.d;
                    ru6Var.d = null;
                    if (vc5Var != null) {
                        vc5Var.run();
                        break;
                    }
                }
                break;
            case 22:
                yu6 yu6Var = (yu6) obj;
                try {
                    dx3 dx3Var = new dx3();
                    dx3Var.b = yu6Var;
                    Thread thread = new Thread(dx3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 23:
                ((c41) obj).f();
                break;
            case 24:
                of7 of7Var = (of7) obj;
                if (of7Var != null) {
                    of7Var.a(null);
                    break;
                }
                break;
            case 25:
                rv7.e().k(rv7.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 26:
                ((l07) obj).n = -1;
                break;
            case 27:
                i77 i77Var = (i77) obj;
                i77Var.f();
                i77Var.e(true);
                break;
            case 28:
                final g87 g87Var = (g87) obj;
                boolean z2 = g87Var.K;
                boolean z3 = !z2;
                f38 f38Var = g87Var.e;
                f87 f87Var = g87Var.b;
                if (f87Var == null || f38Var == null) {
                    g87Var.Q = 0;
                    break;
                } else if (g87Var.N && (mzaVar = g87Var.M) != null && mzaVar.f && !z2) {
                    g87Var.Q = 0;
                    break;
                } else {
                    boolean g = g87Var.g();
                    if (z2) {
                        int computeVerticalScrollRange = f87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - f38Var.h) + g87Var.s;
                        if (computeVerticalScrollRange <= 0 && g87Var.f.K() > 0 && (i = g87Var.Q) < 3) {
                            g87Var.Q = i + 1;
                            g87Var.o(true);
                            break;
                        }
                    } else {
                        f = (-g87Var.s) - bm.M(6.0f);
                    }
                    g87Var.Q = 0;
                    float f2 = g87Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z2 && !g) {
                        max += f87Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    mza mzaVar2 = g87Var.M;
                    if (mzaVar2 != null) {
                        mzaVar2.d();
                    }
                    g87Var.N = z3;
                    final float translationY = f87Var.getTranslationY();
                    final float f4 = g87Var.O;
                    float f5 = z2 ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        g87Var.M = null;
                        num = Integer.valueOf(z2 ? 0 : 8);
                        if (g87Var.P && !z2) {
                            g87Var.P = false;
                            f87Var.setLayoutManager(g87Var.getNeededLayoutManager());
                            g87Var.K = true;
                            g87Var.o(true);
                        }
                    } else {
                        mza mzaVar3 = new mza(new uo4(translationY));
                        nza nzaVar = new nza(f3);
                        nzaVar.a(1.0f);
                        nzaVar.b(550.0f);
                        mzaVar3.m = nzaVar;
                        g87Var.M = mzaVar3;
                        final float f6 = f5;
                        mzaVar3.b(new qv3() { // from class: x77
                            @Override // qv3
                            public final void a(mza mzaVar4, float f7, float f8) {
                                g87 g87Var2 = g87.this;
                                g87Var2.b.setTranslationY(f7);
                                g87Var2.i();
                                float f9 = translationY;
                                g87Var2.O = bm.U1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z2) {
                            g87Var.M.a(new r46(g87Var, z3, b2));
                        }
                        g87Var.M.a(new y77());
                        g87Var.M.h();
                    }
                    if (num != null && g87Var.getVisibility() != num.intValue()) {
                        g87Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            default:
                ((ba7) obj).setVisibility(8);
                break;
        }
    }
}
