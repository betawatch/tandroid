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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pa6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        jxa jxaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                qa6 qa6Var = (qa6) obj;
                i79 i79Var = qa6Var.d;
                if (i79Var != null) {
                    qa6Var.i0(i79Var.getCurrentLink());
                    break;
                }
                break;
            case 1:
                DictationAsr.x0((so3) ((uo3) obj).b, false, new gd6());
                break;
            case 2:
                ld6 ld6Var = (ld6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = ld6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    kd6 kd6Var = (kd6) obj2;
                    if (kd6Var.b && uptimeMillis - kd6Var.c > 5000) {
                        arrayList.remove(kd6Var);
                        ld6Var.removeView(kd6Var);
                    }
                }
                pa6 pa6Var = ld6Var.h;
                ld6Var.removeCallbacks(pa6Var);
                if (!arrayList.isEmpty()) {
                    ld6Var.postDelayed(pa6Var, 500L);
                    break;
                }
                break;
            case 3:
                fe6 fe6Var = (fe6) obj;
                ArrayList arrayList3 = fe6Var.s;
                pa6 pa6Var2 = fe6Var.F;
                if (pa6Var2 != null) {
                    ul.r(pa6Var2);
                    fe6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(fe6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    ee6 ee6Var = (ee6) arrayList3.get(size2);
                    ArrayList arrayList4 = ee6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            de6 de6Var = (de6) obj3;
                            long j = de6Var.g;
                            if (j <= 0 || currentTime - de6Var.d > nk5.b(ee6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new g23(fe6Var, (byte) 29));
                fe6Var.n.O(true);
                fe6Var.t(true);
                fe6Var.l();
                break;
            case 4:
                gl8 gl8Var = ((qe6) obj).e.a;
                if (gl8Var != null) {
                    gl8Var.e();
                    break;
                }
                break;
            case 5:
                ((SurfaceTexture) obj).release();
                break;
            case 6:
                if (!((fg6) ((ok) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    fg6.D0().Y0();
                    break;
                }
                break;
            case 7:
                try {
                    ce9 currentListView = ((lh6) ((jh6) obj).W).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ak6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ul.G3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 9:
                dk6 dk6Var = (dk6) obj;
                g99 g99Var = dk6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = dk6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    dk6Var.E.M1(editTextBoldCursor2);
                    g99Var.getAnimatedDrawable().J(0, false, false);
                    g99Var.d();
                    break;
                }
                break;
            case 10:
                ((g99) obj).d();
                break;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                kk6 kk6Var = (kk6) ((ez3) obj).b;
                double d = kk6Var.R;
                jl6 jl6Var = kk6Var.w;
                kk6Var.R = currentTimeMillis;
                int i4 = (int) (kk6Var.Q - (currentTimeMillis - d));
                kk6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    jl6Var.setTextSize(1, 13.0f);
                    int i8 = kk6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            jl6Var.setText(fg6.a0(null, null, 2131744969, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        jl6Var.setText(fg6.a0(null, null, 2131752603, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    kk6Var.q();
                    int i9 = kk6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        jl6Var.setTextSize(1, 15.0f);
                        int i10 = kk6Var.F;
                        if (i10 == 4) {
                            jl6Var.setText(fg6.M0(2131745850, null));
                        } else if (i10 == 15) {
                            jl6Var.setText(fg6.M0(2131751405, null));
                        } else if (i10 == 11 || i10 == 3) {
                            jl6Var.setText(fg6.M0(2131745849, null));
                        } else {
                            jl6Var.setText(ul.G2(fg6.M0(2131745851, null), true, 0.0f, 0.0f));
                        }
                        int i11 = svb.P9;
                        qwb.X(jl6Var, i11, null);
                        jl6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                ll6 ll6Var = ((kl6) obj).b;
                double d2 = currentTimeMillis2 - ll6Var.e0;
                ll6Var.e0 = currentTimeMillis2;
                int i12 = (int) (ll6Var.c0 - d2);
                ll6Var.c0 = i12;
                if (i12 <= 1000) {
                    ll6Var.setProblemTextVisible(true);
                    ll6Var.w.setVisibility(8);
                    jl6 jl6Var2 = ll6Var.y;
                    if (jl6Var2 != null) {
                        jl6Var2.setVisibility(0);
                    }
                    ll6Var.s();
                    break;
                }
                break;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                ll6 ll6Var2 = ((kl6) obj).b;
                double d3 = ll6Var2.d0;
                jl6 jl6Var3 = ll6Var2.w;
                ll6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (ll6Var2.b0 - (currentTimeMillis3 - d3));
                ll6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = ll6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (ll6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                jl6Var3.setText(fg6.a0("SmsAvailableIn", null, 2131744970, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            jl6Var3.setText(fg6.a0("ResendSmsAvailableIn", null, 2131745791, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        jl6Var3.setText(fg6.a0("CallAvailableIn", null, 2131752604, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    ll6Var2.t();
                    int i18 = ll6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            jl6Var3.setText(fg6.M0(2131745850, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            jl6Var3.setText(fg6.M0(2131745849, null));
                        } else {
                            jl6Var3.setText(fg6.M0(2131745848, "RequestSmsButton"));
                        }
                        int i19 = svb.P9;
                        qwb.X(jl6Var3, i19, null);
                        jl6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 14:
                ((oa5) obj).run();
                break;
            case 15:
                ((yn6) obj).q();
                break;
            case 16:
                ap6 ap6Var = (ap6) obj;
                ap6Var.k = false;
                ap6Var.e();
                break;
            case 17:
                xp6 xp6Var = (xp6) obj;
                if (xp6Var.d) {
                    xp6Var.e = true;
                    xp6Var.r = false;
                    xp6Var.f = 0.0f;
                    xp6Var.h = SystemClock.uptimeMillis();
                    xp6Var.invalidate();
                    break;
                }
                break;
            case 18:
                ((at6) obj).d();
                break;
            case 19:
                ht6 ht6Var = (ht6) obj;
                try {
                    lw3 lw3Var = new lw3();
                    lw3Var.b = ht6Var;
                    Thread thread = new Thread(lw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 20:
                ((x31) obj).f();
                break;
            case 21:
                vd7 vd7Var = (vd7) obj;
                if (vd7Var != null) {
                    vd7Var.a(null);
                    break;
                }
                break;
            case 22:
                yt7.e().k(yt7.U4, 0, (TLRPC.Document) obj, 7);
                break;
            case 23:
                ((uy6) obj).n = -1;
                break;
            case 24:
                s57 s57Var = (s57) obj;
                s57Var.f();
                s57Var.e(true);
                break;
            case 25:
                final q67 q67Var = (q67) obj;
                boolean z = q67Var.K;
                boolean z2 = !z;
                g18 g18Var = q67Var.e;
                p67 p67Var = q67Var.b;
                if (p67Var == null || g18Var == null) {
                    q67Var.Q = 0;
                    break;
                } else if (q67Var.N && (jxaVar = q67Var.M) != null && jxaVar.f && !z) {
                    q67Var.Q = 0;
                    break;
                } else {
                    boolean g = q67Var.g();
                    if (z) {
                        int computeVerticalScrollRange = p67Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - g18Var.h) + q67Var.s;
                        if (computeVerticalScrollRange <= 0 && q67Var.f.K() > 0 && (i = q67Var.Q) < 3) {
                            q67Var.Q = i + 1;
                            q67Var.o(true);
                            break;
                        }
                    } else {
                        f = (-q67Var.s) - ul.M(6.0f);
                    }
                    q67Var.Q = 0;
                    float f2 = q67Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z && !g) {
                        max += p67Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    jxa jxaVar2 = q67Var.M;
                    if (jxaVar2 != null) {
                        jxaVar2.d();
                    }
                    q67Var.N = z2;
                    final float translationY = p67Var.getTranslationY();
                    final float f4 = q67Var.O;
                    float f5 = z ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        q67Var.M = null;
                        num = Integer.valueOf(z ? 0 : 8);
                        if (q67Var.P && !z) {
                            q67Var.P = false;
                            p67Var.setLayoutManager(q67Var.getNeededLayoutManager());
                            q67Var.K = true;
                            q67Var.o(true);
                        }
                    } else {
                        jxa jxaVar3 = new jxa(new ao4(translationY));
                        kxa kxaVar = new kxa(f3);
                        kxaVar.a(1.0f);
                        kxaVar.b(550.0f);
                        jxaVar3.m = kxaVar;
                        q67Var.M = jxaVar3;
                        final float f6 = f5;
                        jxaVar3.b(new yu3() { // from class: h67
                            @Override // yu3
                            public final void a(jxa jxaVar4, float f7, float f8) {
                                q67 q67Var2 = q67.this;
                                q67Var2.b.setTranslationY(f7);
                                q67Var2.i();
                                float f9 = translationY;
                                q67Var2.O = ul.T1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z) {
                            q67Var.M.a(new q26(q67Var, z2, b2));
                        }
                        q67Var.M.a(new i67());
                        q67Var.M.h();
                    }
                    if (num != null && q67Var.getVisibility() != num.intValue()) {
                        q67Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            case 26:
                ((l87) obj).setVisibility(8);
                break;
            case 27:
                h38 h38Var = (h38) obj;
                h38Var.z0 = true;
                h38Var.s();
                break;
            case 28:
                ((ga7) ((r87) obj).T).n.f();
                break;
            default:
                ((oa7) obj).a();
                break;
        }
    }
}
