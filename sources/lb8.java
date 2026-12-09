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
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lb8(n19 n19Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = n19Var;
        this.b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r10 >= 2) goto L31;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        boolean z = true;
        switch (this.a) {
            case 0:
                ((nb8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!z2) {
                    photoViewer.W0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z3 = this.b;
                RectF rectF = ProfileActivity.s7;
                profileActivity.j4(z3, true);
                break;
            case 3:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 4:
                v11.u(((d09) this.c).f.getParentActivity(), kh6.M0(this.b ? 2131746370 : 2131746372, null));
                break;
            case 5:
                xr9 xr9Var = (xr9) this.c;
                bt9 bt9Var = xr9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = xr9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = bt9Var.Q;
                if (view != null) {
                    xr9Var.r.a = view;
                }
                xr9Var.r.f(-1, z4, true);
                View view2 = bt9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((iu9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                mv9 mv9Var = (mv9) this.c;
                boolean z5 = this.b;
                mv9Var.O = z5;
                mv9Var.P = mv9Var.F();
                mv9Var.Q = 0;
                mv9Var.R = 0;
                mv9Var.j.b("torch requested: enabled=" + z5 + ", available=" + mv9Var.F() + ", cameraId=" + mv9Var.o + ", facing=" + mv9Var.F);
                mv9Var.a();
                break;
            case 8:
                cz9 cz9Var = (cz9) this.c;
                cz9Var.P.X = this.b ? 1.0f : 0.0f;
                cz9Var.L = true;
                cz9Var.requestLayout();
                break;
            case 9:
                pz9 pz9Var = (pz9) this.c;
                boolean z6 = this.b;
                g11 g11Var = pz9Var.e;
                boolean z7 = !z6;
                g11Var.getClass();
                g11Var.y = z7;
                break;
            case 10:
                ((y3a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                gaa gaaVar = (gaa) this.c;
                if (!this.b) {
                    gaaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                hva hvaVar = (hva) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = hvaVar.r;
                gva gvaVar = hvaVar.n;
                if (gvaVar != null) {
                    gvaVar.M(hvaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((gva) arrayList.get(r7)).M(hvaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                iva ivaVar = (iva) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = ivaVar.r;
                gva gvaVar2 = ivaVar.n;
                if (gvaVar2 != null) {
                    gvaVar2.M(ivaVar.V, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((gva) arrayList2.get(r7)).M(ivaVar.V, z9);
                    r7++;
                }
                break;
            case 14:
                qza qzaVar = (qza) this.c;
                if (!this.b) {
                    qzaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                h3b h3bVar = (h3b) this.c;
                h3bVar.q2(h3bVar.e3, bm.V2(kh6.a0(null, null, this.b ? 2131750378 : 2131750375, h3bVar.n1())), true);
                break;
            case 16:
                q1b q1bVar = (q1b) this.c;
                boolean z10 = this.b;
                h3b h3bVar2 = q1bVar.W;
                TL_stars.SavedStarGift s1 = h3bVar2.s1(z10);
                if (s1 != null) {
                    h3bVar2.W2 = true;
                    h3bVar2.i2(s1, h3bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = h3bVar2.t1(z10);
                    if (t1 != null) {
                        h3bVar2.W2 = true;
                        h3bVar2.h2(t1.slug, t1, h3bVar2.x2);
                    }
                }
                h3bVar2.M2 = -1;
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                n19 n19Var = (n19) this.c;
                boolean z11 = this.b;
                tm4 tm4Var = ((vab) n19Var.b).e;
                tm4Var.getClass();
                hm5 hm5Var = (hm5) tm4Var.b;
                p5f.p(hm5Var.k);
                if (z11 && hm5Var.m == null) {
                    hm5Var.f();
                    break;
                }
                break;
            case 18:
                kjb kjbVar = (kjb) this.c;
                if (!this.b) {
                    kjbVar.e2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                z1c z1cVar = (z1c) this.c;
                boolean z12 = this.b;
                bm.f3(new r1c(z1cVar, r6 ? (byte) 1 : (byte) 0));
                vd2 vd2Var = z1cVar.L;
                if (vd2Var != null) {
                    vd2Var.setVisibility(0);
                    if (!z12) {
                        vd2 vd2Var2 = z1cVar.L;
                        int d2 = vd2Var2.d2(z1cVar.P);
                        x1c x1cVar = z1cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = vd2Var2.h7;
                        if (checkBoxBaseArr2 != null && d2 >= 0 && d2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[d2]) != null && x1cVar != null && (checkBoxBaseArr = x1cVar.h7) != null && d2 >= 0 && d2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[d2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    vd2 vd2Var3 = z1cVar.L;
                    vd2Var3.e6 = -1;
                    vd2Var3.invalidate();
                }
                dv1 dv1Var = z1cVar.d0;
                if (dv1Var != null) {
                    bm.f3(dv1Var);
                    z1cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((zkc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((bic) this.c).Q(this.b);
                break;
            case 22:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                break;
            case 23:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                break;
            case 24:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                break;
            case 25:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                break;
            case 26:
                ((View) this.c).setVisibility(this.b ? 0 : 8);
                break;
            default:
                z zVar = (z) this.c;
                boolean z13 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    y9d y9dVar = zVar.R;
                    if (y9dVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - y9dVar.C > 60000) {
                                y9dVar.C = elapsedRealtime;
                                y9dVar.B = 0;
                            }
                            if (y9dVar.n) {
                                int i = y9dVar.B;
                                y9dVar.B = i + 1;
                                break;
                            }
                            z = false;
                            y9dVar.n();
                            if (y9dVar.d != null) {
                                edf.l(y9dVar, z);
                            } else if (z) {
                                y9dVar.a();
                            }
                            if (!z) {
                                y9dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (y9dVar.n && y9dVar.m && !y9dVar.o) {
                                r7 = 1;
                            }
                            y9dVar.n();
                            if (r7 != 0) {
                                if (y9dVar.d == null) {
                                    y9dVar.a();
                                    break;
                                } else {
                                    edf.l(y9dVar, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lb8(nb8 nb8Var, int i) {
        this.a = (byte) 0;
        this.c = nb8Var;
        this.b = i;
    }

    public /* synthetic */ lb8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
