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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ic8(s89 s89Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = s89Var;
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
                ((kc8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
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
                profileActivity.k4(z3, true);
                break;
            case 3:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 4:
                v11.u(((z09) this.c).f.getParentActivity(), ii6.M0(this.b ? 2131746346 : 2131746348, null));
                break;
            case 5:
                zs9 zs9Var = (zs9) this.c;
                du9 du9Var = zs9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = zs9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = du9Var.Q;
                if (view != null) {
                    zs9Var.r.a = view;
                }
                zs9Var.r.f(-1, z4, true);
                View view2 = du9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((kv9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                nw9 nw9Var = (nw9) this.c;
                boolean z5 = this.b;
                nw9Var.O = z5;
                nw9Var.P = nw9Var.F();
                nw9Var.Q = 0;
                nw9Var.R = 0;
                nw9Var.j.b("torch requested: enabled=" + z5 + ", available=" + nw9Var.F() + ", cameraId=" + nw9Var.o + ", facing=" + nw9Var.F);
                nw9Var.a();
                break;
            case 8:
                c0a c0aVar = (c0a) this.c;
                c0aVar.P.X = this.b ? 1.0f : 0.0f;
                c0aVar.L = true;
                c0aVar.requestLayout();
                break;
            case 9:
                p0a p0aVar = (p0a) this.c;
                boolean z6 = this.b;
                g11 g11Var = p0aVar.e;
                boolean z7 = !z6;
                g11Var.getClass();
                g11Var.y = z7;
                break;
            case 10:
                ((y4a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                hba hbaVar = (hba) this.c;
                if (!this.b) {
                    hbaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                nwa nwaVar = (nwa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = nwaVar.r;
                mwa mwaVar = nwaVar.n;
                if (mwaVar != null) {
                    mwaVar.M(nwaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((mwa) arrayList.get(r7)).M(nwaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                owa owaVar = (owa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = owaVar.r;
                mwa mwaVar2 = owaVar.n;
                if (mwaVar2 != null) {
                    mwaVar2.M(owaVar.W, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((mwa) arrayList2.get(r7)).M(owaVar.W, z9);
                    r7++;
                }
                break;
            case 14:
                y0b y0bVar = (y0b) this.c;
                if (!this.b) {
                    y0bVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                t4b t4bVar = (t4b) this.c;
                t4bVar.r2(t4bVar.h3, bm.V2(ii6.a0(null, null, this.b ? 2131750375 : 2131750372, t4bVar.o1())), true);
                break;
            case 16:
                a3b a3bVar = (a3b) this.c;
                boolean z10 = this.b;
                t4b t4bVar2 = a3bVar.W;
                TL_stars.SavedStarGift t1 = t4bVar2.t1(z10);
                if (t1 != null) {
                    t4bVar2.Z2 = true;
                    t4bVar2.j2(t1, t4bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique u1 = t4bVar2.u1(z10);
                    if (u1 != null) {
                        t4bVar2.Z2 = true;
                        t4bVar2.i2(u1.slug, u1, t4bVar2.A2);
                    }
                }
                t4bVar2.P2 = -1;
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                s89 s89Var = (s89) this.c;
                boolean z11 = this.b;
                pd3 pd3Var = ((hcb) s89Var.b).e;
                pd3Var.getClass();
                en5 en5Var = (en5) pd3Var.b;
                m7f.p(en5Var.k);
                if (z11 && en5Var.m == null) {
                    en5Var.f();
                    break;
                }
                break;
            case 18:
                blb blbVar = (blb) this.c;
                if (!this.b) {
                    blbVar.f2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                u3c u3cVar = (u3c) this.c;
                boolean z12 = this.b;
                bm.f3(new n3c(u3cVar, r6 ? (byte) 1 : (byte) 0));
                yd2 yd2Var = u3cVar.L;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    if (!z12) {
                        yd2 yd2Var2 = u3cVar.L;
                        int e2 = yd2Var2.e2(u3cVar.P);
                        s3c s3cVar = u3cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yd2Var2.k7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && s3cVar != null && (checkBoxBaseArr = s3cVar.k7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yd2 yd2Var3 = u3cVar.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
                zu1 zu1Var = u3cVar.d0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    u3cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((smc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((tjc) this.c).Q(this.b);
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
                    vbd vbdVar = zVar.R;
                    if (vbdVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - vbdVar.C > 60000) {
                                vbdVar.C = elapsedRealtime;
                                vbdVar.B = 0;
                            }
                            if (vbdVar.n) {
                                int i = vbdVar.B;
                                vbdVar.B = i + 1;
                                break;
                            }
                            z = false;
                            vbdVar.n();
                            if (vbdVar.d != null) {
                                aff.j(vbdVar, z);
                            } else if (z) {
                                vbdVar.a();
                            }
                            if (!z) {
                                vbdVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (vbdVar.n && vbdVar.m && !vbdVar.o) {
                                r7 = 1;
                            }
                            vbdVar.n();
                            if (r7 != 0) {
                                if (vbdVar.d == null) {
                                    vbdVar.a();
                                    break;
                                } else {
                                    aff.j(vbdVar, true);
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
    public /* synthetic */ ic8(kc8 kc8Var, int i) {
        this.a = (byte) 0;
        this.c = kc8Var;
        this.b = i;
    }

    public /* synthetic */ ic8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
