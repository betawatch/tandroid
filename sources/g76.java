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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        pza pzaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u11) obj).b();
                break;
            case 1:
                ((j86) obj).a.B0.setVisibility(8);
                break;
            case 2:
                u86 u86Var = (u86) obj;
                LaunchActivity launchActivity = u86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    u86Var.requestLayout();
                    break;
                }
                break;
            case 3:
                eb6 eb6Var = ((wa6) obj).c;
                eb6Var.n1.presentFragment(vbb.f0(eb6Var.Z0(), true));
                break;
            case 4:
                vc6 vc6Var = (vc6) obj;
                m99 m99Var = vc6Var.d;
                if (m99Var != null) {
                    vc6Var.j0(m99Var.getCurrentLink());
                    break;
                }
                break;
            case 5:
                qf6 qf6Var = (qf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = qf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    pf6 pf6Var = (pf6) obj2;
                    if (pf6Var.b && uptimeMillis - pf6Var.c > 5000) {
                        arrayList.remove(pf6Var);
                        qf6Var.removeView(pf6Var);
                    }
                }
                g76 g76Var = qf6Var.h;
                qf6Var.removeCallbacks(g76Var);
                if (!arrayList.isEmpty()) {
                    qf6Var.postDelayed(g76Var, 500L);
                    break;
                }
                break;
            case 6:
                kg6 kg6Var = (kg6) obj;
                ArrayList arrayList3 = kg6Var.s;
                g76 g76Var2 = kg6Var.F;
                if (g76Var2 != null) {
                    bm.r(g76Var2);
                    kg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(kg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    jg6 jg6Var = (jg6) arrayList3.get(size2);
                    ArrayList arrayList4 = jg6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            ig6 ig6Var = (ig6) obj3;
                            long j = ig6Var.g;
                            if (j <= 0 || currentTime - ig6Var.d > qm5.b(jg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new wf6(kg6Var, (byte) 0));
                kg6Var.n.O(true);
                kg6Var.t(true);
                kg6Var.l();
                break;
            case 7:
                jn8 jn8Var = ((vg6) obj).e.a;
                if (jn8Var != null) {
                    jn8Var.e();
                    break;
                }
                break;
            case 8:
                ((SurfaceTexture) obj).release();
                break;
            case 9:
                if (!((ki6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ki6.D0().Y0();
                    break;
                }
                break;
            case 10:
                try {
                    gg9 currentListView = ((qj6) ((oj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 11:
                EditTextBoldCursor[] editTextBoldCursorArr = ((fm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 12:
                im6 im6Var = (im6) obj;
                jb9 jb9Var = im6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = im6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    im6Var.E.O1(editTextBoldCursor2);
                    jb9Var.getAnimatedDrawable().J(0, false, false);
                    jb9Var.d();
                    break;
                }
                break;
            case 13:
                ((jb9) obj).d();
                break;
            case 14:
                double currentTimeMillis = System.currentTimeMillis();
                pm6 pm6Var = (pm6) ((xz3) obj).b;
                double d = pm6Var.R;
                pn6 pn6Var = pm6Var.w;
                pm6Var.R = currentTimeMillis;
                int i4 = (int) (pm6Var.Q - (currentTimeMillis - d));
                pm6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    pn6Var.setTextSize(1, 13.0f);
                    int i8 = pm6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            pn6Var.setText(ki6.a0(null, null, 2131744930, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        pn6Var.setText(ki6.a0(null, null, 2131752604, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    pm6Var.q();
                    int i9 = pm6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        pn6Var.setTextSize(1, 15.0f);
                        int i10 = pm6Var.F;
                        if (i10 == 4) {
                            pn6Var.setText(ki6.M0(2131745817, null));
                        } else if (i10 == 15) {
                            pn6Var.setText(ki6.M0(2131751406, null));
                        } else if (i10 == 11 || i10 == 3) {
                            pn6Var.setText(ki6.M0(2131745816, null));
                        } else {
                            pn6Var.setText(bm.H2(ki6.M0(2131745818, null), true, 0.0f, 0.0f));
                        }
                        int i11 = gyb.J9;
                        izb.X(pn6Var, i11, null);
                        pn6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 15:
                double currentTimeMillis2 = System.currentTimeMillis();
                rn6 rn6Var = ((qn6) obj).b;
                double d2 = currentTimeMillis2 - rn6Var.e0;
                rn6Var.e0 = currentTimeMillis2;
                int i12 = (int) (rn6Var.c0 - d2);
                rn6Var.c0 = i12;
                if (i12 <= 1000) {
                    rn6Var.setProblemTextVisible(true);
                    rn6Var.w.setVisibility(8);
                    pn6 pn6Var2 = rn6Var.y;
                    if (pn6Var2 != null) {
                        pn6Var2.setVisibility(0);
                    }
                    rn6Var.s();
                    break;
                }
                break;
            case 16:
                double currentTimeMillis3 = System.currentTimeMillis();
                rn6 rn6Var2 = ((qn6) obj).b;
                double d3 = rn6Var2.d0;
                pn6 pn6Var3 = rn6Var2.w;
                rn6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (rn6Var2.b0 - (currentTimeMillis3 - d3));
                rn6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = rn6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (rn6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                pn6Var3.setText(ki6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            pn6Var3.setText(ki6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        pn6Var3.setText(ki6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    rn6Var2.t();
                    int i18 = rn6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            pn6Var3.setText(ki6.M0(2131745817, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            pn6Var3.setText(ki6.M0(2131745816, null));
                        } else {
                            pn6Var3.setText(ki6.M0(2131745815, "RequestSmsButton"));
                        }
                        int i19 = gyb.J9;
                        izb.X(pn6Var3, i19, null);
                        pn6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 17:
                ((kb5) obj).run();
                break;
            case 18:
                ((dq6) obj).q();
                break;
            case 19:
                fr6 fr6Var = (fr6) obj;
                fr6Var.k = false;
                fr6Var.e();
                break;
            case 20:
                cs6 cs6Var = (cs6) obj;
                if (cs6Var.d) {
                    cs6Var.e = true;
                    cs6Var.r = false;
                    cs6Var.f = 0.0f;
                    cs6Var.h = SystemClock.uptimeMillis();
                    cs6Var.invalidate();
                    break;
                }
                break;
            case 21:
                ((tu6) obj).d();
                break;
            case 22:
                uu6 uu6Var = (uu6) obj;
                if (!uu6Var.a) {
                    uu6Var.a = true;
                    uu6Var.b = null;
                    uu6Var.c = null;
                    yc5 yc5Var = uu6Var.d;
                    uu6Var.d = null;
                    if (yc5Var != null) {
                        yc5Var.run();
                        break;
                    }
                }
                break;
            case 23:
                bv6 bv6Var = (bv6) obj;
                try {
                    ex3 ex3Var = new ex3();
                    ex3Var.b = bv6Var;
                    Thread thread = new Thread(ex3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 24:
                ((c41) obj).f();
                break;
            case 25:
                rf7 rf7Var = (rf7) obj;
                if (rf7Var != null) {
                    rf7Var.a(null);
                    break;
                }
                break;
            case 26:
                uv7.e().k(uv7.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 27:
                ((o07) obj).n = -1;
                break;
            case 28:
                l77 l77Var = (l77) obj;
                l77Var.f();
                l77Var.e(true);
                break;
            default:
                final j87 j87Var = (j87) obj;
                boolean z2 = j87Var.K;
                boolean z3 = !z2;
                j38 j38Var = j87Var.e;
                i87 i87Var = j87Var.b;
                if (i87Var == null || j38Var == null) {
                    j87Var.Q = 0;
                    break;
                } else if (j87Var.N && (pzaVar = j87Var.M) != null && pzaVar.f && !z2) {
                    j87Var.Q = 0;
                    break;
                } else {
                    boolean g = j87Var.g();
                    if (z2) {
                        int computeVerticalScrollRange = i87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - j38Var.h) + j87Var.s;
                        if (computeVerticalScrollRange <= 0 && j87Var.f.K() > 0 && (i = j87Var.Q) < 3) {
                            j87Var.Q = i + 1;
                            j87Var.o(true);
                            break;
                        }
                    } else {
                        f = (-j87Var.s) - bm.M(6.0f);
                    }
                    j87Var.Q = 0;
                    float f2 = j87Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z2 && !g) {
                        max += i87Var.computeVerticalScrollOffset();
                    }
                    pza pzaVar2 = j87Var.M;
                    if (pzaVar2 != null) {
                        pzaVar2.d();
                    }
                    j87Var.N = z3;
                    final float translationY = i87Var.getTranslationY();
                    final float f3 = j87Var.O;
                    final float f4 = !z2 ? 1.0f : 0.0f;
                    if (translationY == max) {
                        j87Var.M = null;
                        num = Integer.valueOf(z2 ? 0 : 8);
                        if (j87Var.P && !z2) {
                            j87Var.P = false;
                            i87Var.setLayoutManager(j87Var.getNeededLayoutManager());
                            j87Var.K = true;
                            j87Var.o(true);
                        }
                    } else {
                        pza pzaVar3 = new pza(new vo4(translationY));
                        qza qzaVar = new qza(max);
                        qzaVar.a(1.0f);
                        qzaVar.b(550.0f);
                        pzaVar3.m = qzaVar;
                        j87Var.M = pzaVar3;
                        final float f5 = max;
                        pzaVar3.b(new rv3() { // from class: a87
                            @Override // rv3
                            public final void a(pza pzaVar4, float f6, float f7) {
                                j87 j87Var2 = j87.this;
                                j87Var2.b.setTranslationY(f6);
                                j87Var2.i();
                                float f8 = translationY;
                                j87Var2.O = bm.U1(f3, f4, (f6 - f8) / (f5 - f8));
                            }
                        });
                        if (!z2) {
                            j87Var.M.a(new u46(j87Var, z3, b2));
                        }
                        j87Var.M.a(new b87());
                        j87Var.M.h();
                    }
                    if (num != null && j87Var.getVisibility() != num.intValue()) {
                        j87Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
        }
    }
}
