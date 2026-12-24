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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n68(k59 k59Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.c = k59Var;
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
                l78 l78Var = (l78) this.c;
                if (!this.b) {
                    l78Var.y0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((ae8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
                break;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!z2) {
                    photoViewer.W0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z3 = this.b;
                RectF rectF = ProfileActivity.g7;
                profileActivity.m4(z3, true);
                break;
            case 4:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 5:
                s11.u(((n29) this.c).e.getParentActivity(), wi6.M0(this.b ? 2131746296 : 2131746298, null));
                break;
            case 6:
                wu9 wu9Var = (wu9) this.c;
                aw9 aw9Var = wu9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = wu9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = aw9Var.Q;
                if (view != null) {
                    wu9Var.r.a = view;
                }
                wu9Var.r.f(-1, z4, true);
                View view2 = aw9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 7:
                ((hx9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 8:
                ky9 ky9Var = (ky9) this.c;
                boolean z5 = this.b;
                ky9Var.O = z5;
                ky9Var.P = ky9Var.F();
                ky9Var.Q = 0;
                ky9Var.R = 0;
                ky9Var.j.b("torch requested: enabled=" + z5 + ", available=" + ky9Var.F() + ", cameraId=" + ky9Var.o + ", facing=" + ky9Var.F);
                ky9Var.a();
                break;
            case 9:
                x1a x1aVar = (x1a) this.c;
                x1aVar.P.X = this.b ? 1.0f : 0.0f;
                x1aVar.L = true;
                x1aVar.requestLayout();
                break;
            case 10:
                k2a k2aVar = (k2a) this.c;
                boolean z6 = this.b;
                d11 d11Var = k2aVar.e;
                boolean z7 = !z6;
                d11Var.getClass();
                d11Var.y = z7;
                break;
            case 11:
                eda edaVar = (eda) this.c;
                if (!this.b) {
                    edaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                swa swaVar = (swa) this.c;
                swaVar.v("permission result: " + this.b);
                if (swaVar.r()) {
                    swaVar.d("permission_result", true);
                    break;
                } else {
                    swaVar.u(null);
                    break;
                }
            case 13:
                oya oyaVar = (oya) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = oyaVar.r;
                nya nyaVar = oyaVar.n;
                if (nyaVar != null) {
                    nyaVar.L(oyaVar.f, z8);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((nya) arrayList.get(i)).L(oyaVar.f, z8);
                }
                break;
            case 14:
                pya pyaVar = (pya) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = pyaVar.r;
                nya nyaVar2 = pyaVar.n;
                if (nyaVar2 != null) {
                    nyaVar2.L(pyaVar.W, z9);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((nya) arrayList2.get(i2)).L(pyaVar.W, z9);
                }
                break;
            case 15:
                u2b u2bVar = (u2b) this.c;
                if (!this.b) {
                    u2bVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 16:
                o6b o6bVar = (o6b) this.c;
                o6bVar.x2(o6bVar.k3, bm.W2(wi6.a0(null, null, this.b ? 2131750338 : 2131750335, o6bVar.r1())), true);
                break;
            case 17:
                w4b w4bVar = (w4b) this.c;
                boolean z10 = this.b;
                o6b o6bVar2 = w4bVar.W;
                TL_stars.SavedStarGift w1 = o6bVar2.w1(z10);
                if (w1 != null) {
                    o6bVar2.c3 = true;
                    o6bVar2.n2(w1, o6bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = o6bVar2.x1(z10);
                    if (x1 != null) {
                        o6bVar2.c3 = true;
                        o6bVar2.m2(x1.slug, x1, o6bVar2.A2);
                    }
                }
                o6bVar2.Q2 = -1;
                b41 b41Var = b41.x;
                if (b41Var != null) {
                    b41Var.c(0L, false);
                    break;
                }
                break;
            case 18:
                k59 k59Var = (k59) this.c;
                boolean z11 = this.b;
                en4 en4Var = ((deb) k59Var.b).e;
                en4Var.getClass();
                rn5 rn5Var = (rn5) en4Var.b;
                vaf.p(rn5Var.k);
                if (z11 && rn5Var.m == null) {
                    rn5Var.f();
                    break;
                }
                break;
            case 19:
                bnb bnbVar = (bnb) this.c;
                if (!this.b) {
                    bnbVar.h2.k1.setVisibility(8);
                    break;
                }
                break;
            case 20:
                m6c m6cVar = (m6c) this.c;
                boolean z12 = this.b;
                bm.g3(new e6c(m6cVar, b));
                yd2 yd2Var = m6cVar.L;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    if (!z12) {
                        yd2 yd2Var2 = m6cVar.L;
                        int i22 = yd2Var2.i2(m6cVar.P);
                        k6c k6cVar = m6cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yd2Var2.k7;
                        if (checkBoxBaseArr2 != null && i22 >= 0 && i22 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[i22]) != null && k6cVar != null && (checkBoxBaseArr = k6cVar.k7) != null && i22 >= 0 && i22 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[i22]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yd2 yd2Var3 = m6cVar.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
                su1 su1Var = m6cVar.d0;
                if (su1Var != null) {
                    bm.g3(su1Var);
                    m6cVar.d0 = null;
                    break;
                }
                break;
            case 21:
                ((vpc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 22:
                ((jmc) this.c).Q(this.b);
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
                    ffd ffdVar = zVar.R;
                    if (ffdVar != null) {
                        if (z13) {
                            if (ffdVar.n && ffdVar.m && !ffdVar.o) {
                                objArr = 1;
                            }
                            ffdVar.n();
                            if (objArr != null) {
                                if (ffdVar.d != null) {
                                    lif.d(ffdVar, true);
                                    break;
                                } else {
                                    ffdVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - ffdVar.C > 60000) {
                                ffdVar.C = elapsedRealtime;
                                ffdVar.B = 0;
                            }
                            if (ffdVar.n) {
                                int i3 = ffdVar.B;
                                ffdVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            ffdVar.n();
                            if (ffdVar.d != null) {
                                lif.d(ffdVar, z);
                            } else if (z) {
                                ffdVar.a();
                            }
                            if (!z) {
                                ffdVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n68(ae8 ae8Var, int i) {
        this.a = (byte) 1;
        this.c = ae8Var;
        this.b = i;
    }

    public /* synthetic */ n68(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
