// default package

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f18(h39 h39Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.c = h39Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        ?? r5;
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        Bitmap bitmap = null;
        r9 = null;
        r9 = null;
        Object[] objArr2 = null;
        r9 = false;
        boolean z = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                g18 g18Var = (g18) this.c;
                boolean z2 = this.b;
                try {
                    HashMap hashMap = (HashMap) g18Var.c.e;
                    String str = (String) hashMap.get(z2 ? "style-dark.json" : "style.json");
                    if (str == null) {
                        str = (String) hashMap.get("style.json");
                    }
                    ls6 ls6Var = new ls6(str);
                    int M = nm.M(277.0f);
                    int M2 = nm.M(195.0f);
                    long[] jArr = new long[4];
                    long[] jArr2 = new long[2];
                    double[][][] dArr = g18.h;
                    int i = g18.n;
                    g18.n = i + 1;
                    double[][] dArr2 = dArr[i % 3];
                    int length = dArr2.length;
                    int i2 = 0;
                    while (i2 < length) {
                        try {
                            double[] dArr3 = dArr2[i2];
                            AtomicLong atomicLong = ds6.r;
                            long j = atomicLong.get();
                            long nanoTime = System.nanoTime();
                            int i3 = length;
                            int i4 = i2;
                            hs6.a(new npe(g18Var.c, ls6Var, nm.p), dArr3[0], dArr3[1], M, M2);
                            jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                            jArr2[0] = (atomicLong.get() - j) + jArr2[0];
                            npe npeVar = new npe(g18Var.c, ls6Var, nm.p);
                            long nanoTime2 = System.nanoTime();
                            hs6.a(npeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                            long nanoTime3 = System.nanoTime();
                            hs6.a(npeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[2] = (System.nanoTime() - nanoTime3) + jArr[2];
                            long j2 = atomicLong.get();
                            long nanoTime4 = System.nanoTime();
                            bitmap = hs6.a(new npe(g18Var.c, ls6Var, nm.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                            jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                            jArr2[1] = (atomicLong.get() - j2) + jArr2[1];
                            i2 = i4 + 1;
                            length = i3;
                        } catch (Throwable th) {
                            th = th;
                            r5 = 1;
                            ug4.g(th, r5);
                            nm.h3(new e18(g18Var, th, r5));
                            return;
                        }
                    }
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Bitmap bitmap2 = bitmap;
                    double d = length2;
                    r5 = 1;
                    try {
                        objArr = true;
                        try {
                            String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", valueOf, valueOf2, Integer.valueOf(length2), Double.valueOf((jArr[0] / 1000000.0d) / d), Double.valueOf((jArr2[0] / 1024.0d) / d), Double.valueOf((jArr[1] / 1000000.0d) / d), Double.valueOf((jArr[2] / 1000000.0d) / d), Double.valueOf((jArr[3] / 1000000.0d) / d), Double.valueOf((jArr2[1] / 1024.0d) / d));
                            Log.i("OfflineMap", format.replace('\n', ' '));
                            nm.h3(new kh7(g18Var, format, bitmap2, (byte) 29));
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = objArr;
                            ug4.g(th, r5);
                            nm.h3(new e18(g18Var, th, r5));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        ug4.g(th, r5);
                        nm.h3(new e18(g18Var, th, r5));
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objArr = true;
                }
            case 1:
                q78 q78Var = (q78) this.c;
                if (!this.b) {
                    q78Var.B0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                ((yd8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z3 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!z3) {
                    photoViewer.Z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z4 = this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w4(z4, true);
                break;
            case 5:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 6:
                f21.u(((z19) this.c).e.getParentActivity(), fj6.M0(this.b ? 2131746235 : 2131746237, null));
                break;
            case 7:
                tt9 tt9Var = (tt9) this.c;
                xu9 xu9Var = tt9Var.a;
                boolean z5 = !this.b;
                TLObject tLObject = tt9Var.K;
                if (tLObject instanceof zjc) {
                    ((zjc) tLObject).checked = z5;
                } else if (tLObject instanceof ekc) {
                    ((ekc) tLObject).checked = z5;
                }
                View view = xu9Var.Q;
                if (view != null) {
                    tt9Var.r.a = view;
                }
                tt9Var.r.f(-1, z5, true);
                View view2 = xu9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 8:
                ((ew9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 9:
                c1a c1aVar = (c1a) this.c;
                c1aVar.S.a0 = this.b ? 1.0f : 0.0f;
                c1aVar.O = true;
                c1aVar.requestLayout();
                break;
            case 10:
                p1a p1aVar = (p1a) this.c;
                boolean z6 = this.b;
                p11 p11Var = p1aVar.e;
                boolean z7 = !z6;
                p11Var.getClass();
                p11Var.y = z7;
                break;
            case 11:
                eca ecaVar = (eca) this.c;
                if (!this.b) {
                    ecaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                yua yuaVar = (yua) this.c;
                yuaVar.v("permission result: " + this.b);
                if (yuaVar.r()) {
                    yuaVar.d("permission_result", true);
                    break;
                } else {
                    yuaVar.u(null);
                    break;
                }
            case 13:
                uwa uwaVar = (uwa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = uwaVar.r;
                twa twaVar = uwaVar.n;
                if (twaVar != null) {
                    twaVar.R(uwaVar.f, z8);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((twa) arrayList.get(i5)).R(uwaVar.f, z8);
                }
                break;
            case 14:
                vwa vwaVar = (vwa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = vwaVar.r;
                twa twaVar2 = vwaVar.n;
                if (twaVar2 != null) {
                    twaVar2.R(vwaVar.c0, z9);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((twa) arrayList2.get(i6)).R(vwaVar.c0, z9);
                }
                break;
            case 15:
                a1b a1bVar = (a1b) this.c;
                if (!this.b) {
                    a1bVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 16:
                v4b v4bVar = (v4b) this.c;
                v4bVar.x2(v4bVar.n3, nm.X2(fj6.a0(null, null, this.b ? 2131750304 : 2131750301, v4bVar.r1())), true);
                break;
            case 17:
                d3b d3bVar = (d3b) this.c;
                boolean z10 = this.b;
                v4b v4bVar2 = d3bVar.c0;
                voc w1 = v4bVar2.w1(z10);
                if (w1 != null) {
                    v4bVar2.f3 = true;
                    v4bVar2.m2(w1, v4bVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = v4bVar2.x1(z10);
                    if (x1 != null) {
                        v4bVar2.f3 = true;
                        v4bVar2.n2(x1.slug, x1, v4bVar2.D2);
                    }
                }
                v4bVar2.T2 = -1;
                o41 o41Var = o41.x;
                if (o41Var != null) {
                    o41Var.c(0L, false);
                    break;
                }
                break;
            case 18:
                h39 h39Var = (h39) this.c;
                boolean z11 = this.b;
                zd3 zd3Var = (zd3) ((xd1) h39Var.b).f;
                zd3Var.getClass();
                jn5 jn5Var = (jn5) zd3Var.b;
                wyh.q(jn5Var.k);
                if (z11 && jn5Var.m == null) {
                    jn5Var.f();
                    break;
                }
                break;
            case 19:
                wkb wkbVar = (wkb) this.c;
                if (!this.b) {
                    wkbVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 20:
                pre preVar = (pre) this.c;
                boolean z12 = this.b;
                nm.h3(new jre(preVar, b));
                pd2 pd2Var = preVar.O;
                if (pd2Var != null) {
                    pd2Var.setVisibility(0);
                    if (!z12) {
                        pd2 pd2Var2 = preVar.O;
                        int l2 = pd2Var2.l2(preVar.S);
                        ore oreVar = preVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = pd2Var2.n7;
                        if (checkBoxBaseArr2 != null && l2 >= 0 && l2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[l2]) != null && oreVar != null && (checkBoxBaseArr = oreVar.n7) != null && l2 >= 0 && l2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[l2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    pd2 pd2Var3 = preVar.O;
                    pd2Var3.i6 = -1;
                    pd2Var3.invalidate();
                }
                vu1 vu1Var = preVar.g0;
                if (vu1Var != null) {
                    nm.h3(vu1Var);
                    preVar.g0 = null;
                    break;
                }
                break;
            case 21:
                ((nbf) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 22:
                ((f8f) this.c).Q(this.b);
                break;
            case 23:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                break;
            case 24:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                break;
            case 25:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                break;
            case 26:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                break;
            case 27:
                ((View) this.c).setVisibility(this.b ? 0 : 8);
                break;
            default:
                z zVar = (z) this.c;
                boolean z13 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    f2g f2gVar = zVar.R;
                    if (f2gVar != null) {
                        if (z13) {
                            if (f2gVar.n && f2gVar.m && !f2gVar.o) {
                                objArr2 = 1;
                            }
                            f2gVar.n();
                            if (objArr2 != null) {
                                if (f2gVar.d != null) {
                                    v1g.b(f2gVar, true);
                                    break;
                                } else {
                                    f2gVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - f2gVar.C > 60000) {
                                f2gVar.C = elapsedRealtime;
                                f2gVar.B = 0;
                            }
                            if (f2gVar.n) {
                                int i7 = f2gVar.B;
                                f2gVar.B = i7 + 1;
                                if (i7 < 2) {
                                    z = true;
                                }
                            }
                            f2gVar.n();
                            if (f2gVar.d != null) {
                                v1g.b(f2gVar, z);
                            } else if (z) {
                                f2gVar.a();
                            }
                            if (!z) {
                                f2gVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f18(yd8 yd8Var, int i) {
        this.a = (byte) 2;
        this.c = yd8Var;
        this.b = i;
    }

    public /* synthetic */ f18(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
