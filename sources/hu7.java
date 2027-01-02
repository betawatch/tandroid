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
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hu7(i88 i88Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.c = i88Var;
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
                iu7 iu7Var = (iu7) this.c;
                boolean z2 = this.b;
                try {
                    HashMap hashMap = (HashMap) iu7Var.c.e;
                    String str = (String) hashMap.get(z2 ? "style-dark.json" : "style.json");
                    if (str == null) {
                        str = (String) hashMap.get("style.json");
                    }
                    qr0 qr0Var = new qr0(str);
                    int M = pm.M(277.0f);
                    int M2 = pm.M(195.0f);
                    long[] jArr = new long[4];
                    long[] jArr2 = new long[2];
                    double[][][] dArr = iu7.h;
                    int i = iu7.n;
                    iu7.n = i + 1;
                    double[][] dArr2 = dArr[i % 3];
                    int length = dArr2.length;
                    int i2 = 0;
                    while (i2 < length) {
                        try {
                            double[] dArr3 = dArr2[i2];
                            AtomicLong atomicLong = fm6.r;
                            long j = atomicLong.get();
                            long nanoTime = System.nanoTime();
                            int i3 = length;
                            int i4 = i2;
                            jm6.a(new nye(iu7Var.c, qr0Var, pm.p), dArr3[0], dArr3[1], M, M2);
                            jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                            jArr2[0] = (atomicLong.get() - j) + jArr2[0];
                            nye nyeVar = new nye(iu7Var.c, qr0Var, pm.p);
                            long nanoTime2 = System.nanoTime();
                            jm6.a(nyeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                            long nanoTime3 = System.nanoTime();
                            jm6.a(nyeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[2] = (System.nanoTime() - nanoTime3) + jArr[2];
                            long j2 = atomicLong.get();
                            long nanoTime4 = System.nanoTime();
                            bitmap = jm6.a(new nye(iu7Var.c, qr0Var, pm.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                            jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                            jArr2[1] = (atomicLong.get() - j2) + jArr2[1];
                            i2 = i4 + 1;
                            length = i3;
                        } catch (Throwable th) {
                            th = th;
                            r5 = 1;
                            xc4.g(th, r5);
                            pm.h3(new gu7(iu7Var, th, r5));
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
                            pm.h3(new ka7(iu7Var, format, bitmap2, (byte) 29));
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = objArr;
                            xc4.g(th, r5);
                            pm.h3(new gu7(iu7Var, th, r5));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        xc4.g(th, r5);
                        pm.h3(new gu7(iu7Var, th, r5));
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objArr = true;
                }
            case 1:
                q08 q08Var = (q08) this.c;
                if (!this.b) {
                    q08Var.B0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                ((v68) ((gd2) this.c).f).t0.M.E(1 - (this.b ? 1 : 0));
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
                i4h.u(((qt8) this.c).e.getParentActivity(), md6.M0(this.b ? 2131746235 : 2131746237, null));
                break;
            case 7:
                wj9 wj9Var = (wj9) this.c;
                al9 al9Var = wj9Var.a;
                boolean z5 = !this.b;
                TLObject tLObject = wj9Var.K;
                if (tLObject instanceof skc) {
                    ((skc) tLObject).checked = z5;
                } else if (tLObject instanceof xkc) {
                    ((xkc) tLObject).checked = z5;
                }
                View view = al9Var.Q;
                if (view != null) {
                    wj9Var.r.a = view;
                }
                wj9Var.r.f(-1, z5, true);
                View view2 = al9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 8:
                ((yl9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 9:
                uq9 uq9Var = (uq9) this.c;
                uq9Var.S.a0 = this.b ? 1.0f : 0.0f;
                uq9Var.O = true;
                uq9Var.requestLayout();
                break;
            case 10:
                ir9 ir9Var = (ir9) this.c;
                boolean z6 = this.b;
                z01 z01Var = ir9Var.e;
                boolean z7 = !z6;
                z01Var.getClass();
                z01Var.y = z7;
                break;
            case 11:
                t1a t1aVar = (t1a) this.c;
                if (!this.b) {
                    t1aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                lja ljaVar = (lja) this.c;
                ljaVar.v("permission result: " + this.b);
                if (ljaVar.r()) {
                    ljaVar.d("permission_result", true);
                    break;
                } else {
                    ljaVar.u(null);
                    break;
                }
            case 13:
                gla glaVar = (gla) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = glaVar.r;
                fla flaVar = glaVar.n;
                if (flaVar != null) {
                    flaVar.R(glaVar.f, z8);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((fla) arrayList.get(i5)).R(glaVar.f, z8);
                }
                break;
            case 14:
                hla hlaVar = (hla) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = hlaVar.r;
                fla flaVar2 = hlaVar.n;
                if (flaVar2 != null) {
                    flaVar2.R(hlaVar.c0, z9);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((fla) arrayList2.get(i6)).R(hlaVar.c0, z9);
                }
                break;
            case 15:
                mpa mpaVar = (mpa) this.c;
                if (!this.b) {
                    mpaVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 16:
                bta btaVar = (bta) this.c;
                btaVar.y2(btaVar.n3, pm.X2(md6.a0(null, null, this.b ? 2131750304 : 2131750301, btaVar.s1())), true);
                break;
            case 17:
                lr1 lr1Var = (lr1) this.c;
                boolean z10 = this.b;
                bta btaVar2 = (bta) lr1Var.d0;
                btc x1 = btaVar2.x1(z10);
                if (x1 != null) {
                    btaVar2.f3 = true;
                    btaVar2.n2(x1, btaVar2.D2);
                } else {
                    kxc y1 = btaVar2.y1(z10);
                    if (y1 != null) {
                        btaVar2.f3 = true;
                        btaVar2.p2(y1.slug, y1, btaVar2.D2);
                    }
                }
                btaVar2.T2 = -1;
                w31 w31Var = w31.x;
                if (w31Var != null) {
                    w31Var.c(0L, false);
                    break;
                }
                break;
            case 18:
                i88 i88Var = (i88) this.c;
                boolean z11 = this.b;
                o53 o53Var = (o53) ((cd1) i88Var.b).f;
                o53Var.getClass();
                hi5 hi5Var = (hi5) o53Var.b;
                d7i.q(hi5Var.k);
                if (z11 && hi5Var.m == null) {
                    hi5Var.f();
                    break;
                }
                break;
            case 19:
                j8b j8bVar = (j8b) this.c;
                if (!this.b) {
                    j8bVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 20:
                p0f p0fVar = (p0f) this.c;
                boolean z12 = this.b;
                pm.h3(new j0f(p0fVar, b));
                nb2 nb2Var = p0fVar.O;
                if (nb2Var != null) {
                    nb2Var.setVisibility(0);
                    if (!z12) {
                        nb2 nb2Var2 = p0fVar.O;
                        int l2 = nb2Var2.l2(p0fVar.S);
                        o0f o0fVar = p0fVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = nb2Var2.n7;
                        if (checkBoxBaseArr2 != null && l2 >= 0 && l2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[l2]) != null && o0fVar != null && (checkBoxBaseArr = o0fVar.n7) != null && l2 >= 0 && l2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[l2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    nb2 nb2Var3 = p0fVar.O;
                    nb2Var3.i6 = -1;
                    nb2Var3.invalidate();
                }
                nt1 nt1Var = p0fVar.g0;
                if (nt1Var != null) {
                    pm.h3(nt1Var);
                    p0fVar.g0 = null;
                    break;
                }
                break;
            case 21:
                ((qjf) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 22:
                ((jgf) this.c).Q(this.b);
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
                    r9g r9gVar = zVar.R;
                    if (r9gVar != null) {
                        if (z13) {
                            if (r9gVar.n && r9gVar.m && !r9gVar.o) {
                                objArr2 = 1;
                            }
                            r9gVar.n();
                            if (objArr2 != null) {
                                if (r9gVar.d != null) {
                                    qhf.a(r9gVar, true);
                                    break;
                                } else {
                                    r9gVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - r9gVar.C > 60000) {
                                r9gVar.C = elapsedRealtime;
                                r9gVar.B = 0;
                            }
                            if (r9gVar.n) {
                                int i7 = r9gVar.B;
                                r9gVar.B = i7 + 1;
                                if (i7 < 2) {
                                    z = true;
                                }
                            }
                            r9gVar.n();
                            if (r9gVar.d != null) {
                                qhf.a(r9gVar, z);
                            } else if (z) {
                                r9gVar.a();
                            }
                            if (!z) {
                                r9gVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hu7(gd2 gd2Var, int i) {
        this.a = (byte) 2;
        this.c = gd2Var;
        this.b = i;
    }

    public /* synthetic */ hu7(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
