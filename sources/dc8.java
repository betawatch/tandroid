// default package

import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dc8(q19 q19Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.c = q19Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        r6 = null;
        r6 = null;
        Object[] objArr = null;
        r6 = false;
        boolean z = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((fc8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z2) {
                    photoViewer.Z0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z3 = this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w4(z3, true);
                break;
            case 3:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 4:
                e21.u(((i09) this.c).e.getParentActivity(), ki6.M0(this.b ? 2131746268 : 2131746270, null));
                break;
            case 5:
                bs9 bs9Var = (bs9) this.c;
                ft9 ft9Var = bs9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = bs9Var.K;
                if (tLObject instanceof hhc) {
                    ((hhc) tLObject).checked = z4;
                } else if (tLObject instanceof mhc) {
                    ((mhc) tLObject).checked = z4;
                }
                View view = ft9Var.Q;
                if (view != null) {
                    bs9Var.r.a = view;
                }
                bs9Var.r.f(-1, z4, true);
                View view2 = ft9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((ku9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                jz9 jz9Var = (jz9) this.c;
                jz9Var.S.a0 = this.b ? 1.0f : 0.0f;
                jz9Var.O = true;
                jz9Var.requestLayout();
                break;
            case 8:
                wz9 wz9Var = (wz9) this.c;
                boolean z5 = this.b;
                o11 o11Var = wz9Var.e;
                boolean z6 = !z5;
                o11Var.getClass();
                o11Var.y = z6;
                break;
            case 9:
                jaa jaaVar = (jaa) this.c;
                if (!this.b) {
                    jaaVar.setVisibility(8);
                    break;
                }
                break;
            case 10:
                eta etaVar = (eta) this.c;
                etaVar.v("permission result: " + this.b);
                if (etaVar.r()) {
                    etaVar.d("permission_result", true);
                    break;
                } else {
                    etaVar.u(null);
                    break;
                }
            case 11:
                zua zuaVar = (zua) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = zuaVar.r;
                yua yuaVar = zuaVar.n;
                if (yuaVar != null) {
                    yuaVar.R(zuaVar.f, z7);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((yua) arrayList.get(i)).R(zuaVar.f, z7);
                }
                break;
            case 12:
                ava avaVar = (ava) this.c;
                boolean z8 = this.b;
                ArrayList arrayList2 = avaVar.r;
                yua yuaVar2 = avaVar.n;
                if (yuaVar2 != null) {
                    yuaVar2.R(avaVar.c0, z8);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((yua) arrayList2.get(i2)).R(avaVar.c0, z8);
                }
                break;
            case 13:
                gza gzaVar = (gza) this.c;
                if (!this.b) {
                    gzaVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 14:
                c3b c3bVar = (c3b) this.c;
                c3bVar.x2(c3bVar.n3, nm.X2(ki6.a0(null, null, this.b ? 2131750304 : 2131750301, c3bVar.r1())), true);
                break;
            case 15:
                k1b k1bVar = (k1b) this.c;
                boolean z9 = this.b;
                c3b c3bVar2 = k1bVar.c0;
                dmc w1 = c3bVar2.w1(z9);
                if (w1 != null) {
                    c3bVar2.f3 = true;
                    c3bVar2.m2(w1, c3bVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = c3bVar2.x1(z9);
                    if (x1 != null) {
                        c3bVar2.f3 = true;
                        c3bVar2.n2(x1.slug, x1, c3bVar2.D2);
                    }
                }
                c3bVar2.T2 = -1;
                n41 n41Var = n41.x;
                if (n41Var != null) {
                    n41Var.c(0L, false);
                    break;
                }
                break;
            case 16:
                q19 q19Var = (q19) this.c;
                boolean z10 = this.b;
                yd3 yd3Var = (yd3) ((cx5) q19Var.b).f;
                yd3Var.getClass();
                hn5 hn5Var = (hn5) yd3Var.b;
                evh.q(hn5Var.k);
                if (z10 && hn5Var.m == null) {
                    hn5Var.f();
                    break;
                }
                break;
            case 17:
                bjb bjbVar = (bjb) this.c;
                if (!this.b) {
                    bjbVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 18:
                ooe ooeVar = (ooe) this.c;
                boolean z11 = this.b;
                nm.h3(new ioe(ooeVar, b));
                od2 od2Var = ooeVar.O;
                if (od2Var != null) {
                    od2Var.setVisibility(0);
                    if (!z11) {
                        od2 od2Var2 = ooeVar.O;
                        int j2 = od2Var2.j2(ooeVar.S);
                        noe noeVar = ooeVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = od2Var2.n7;
                        if (checkBoxBaseArr2 != null && j2 >= 0 && j2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[j2]) != null && noeVar != null && (checkBoxBaseArr = noeVar.n7) != null && j2 >= 0 && j2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[j2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    od2 od2Var3 = ooeVar.O;
                    od2Var3.i6 = -1;
                    od2Var3.invalidate();
                }
                uu1 uu1Var = ooeVar.g0;
                if (uu1Var != null) {
                    nm.h3(uu1Var);
                    ooeVar.g0 = null;
                    break;
                }
                break;
            case 19:
                ((w7f) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 20:
                ((o4f) this.c).Q(this.b);
                break;
            case 21:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                break;
            case 22:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                break;
            case 23:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                break;
            case 24:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                break;
            case 25:
                ((View) this.c).setVisibility(this.b ? 0 : 8);
                break;
            default:
                z zVar = (z) this.c;
                boolean z12 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    lyf lyfVar = zVar.R;
                    if (lyfVar != null) {
                        if (z12) {
                            if (lyfVar.n && lyfVar.m && !lyfVar.o) {
                                objArr = 1;
                            }
                            lyfVar.n();
                            if (objArr != null) {
                                if (lyfVar.d != null) {
                                    byf.b(lyfVar, true);
                                    break;
                                } else {
                                    lyfVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - lyfVar.C > 60000) {
                                lyfVar.C = elapsedRealtime;
                                lyfVar.B = 0;
                            }
                            if (lyfVar.n) {
                                int i3 = lyfVar.B;
                                lyfVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            lyfVar.n();
                            if (lyfVar.d != null) {
                                byf.b(lyfVar, z);
                            } else if (z) {
                                lyfVar.a();
                            }
                            if (!z) {
                                lyfVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dc8(fc8 fc8Var, int i) {
        this.a = (byte) 0;
        this.c = fc8Var;
        this.b = i;
    }

    public /* synthetic */ dc8(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
