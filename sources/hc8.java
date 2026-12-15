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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hc8(r89 r89Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = r89Var;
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
                ((jc8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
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
                v11.u(((y09) this.c).f.getParentActivity(), hi6.M0(this.b ? 2131746346 : 2131746348, null));
                break;
            case 5:
                ys9 ys9Var = (ys9) this.c;
                cu9 cu9Var = ys9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = ys9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = cu9Var.Q;
                if (view != null) {
                    ys9Var.r.a = view;
                }
                ys9Var.r.f(-1, z4, true);
                View view2 = cu9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((jv9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                mw9 mw9Var = (mw9) this.c;
                boolean z5 = this.b;
                mw9Var.O = z5;
                mw9Var.P = mw9Var.F();
                mw9Var.Q = 0;
                mw9Var.R = 0;
                mw9Var.j.b("torch requested: enabled=" + z5 + ", available=" + mw9Var.F() + ", cameraId=" + mw9Var.o + ", facing=" + mw9Var.F);
                mw9Var.a();
                break;
            case 8:
                b0a b0aVar = (b0a) this.c;
                b0aVar.P.X = this.b ? 1.0f : 0.0f;
                b0aVar.L = true;
                b0aVar.requestLayout();
                break;
            case 9:
                o0a o0aVar = (o0a) this.c;
                boolean z6 = this.b;
                g11 g11Var = o0aVar.e;
                boolean z7 = !z6;
                g11Var.getClass();
                g11Var.y = z7;
                break;
            case 10:
                ((x4a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                gba gbaVar = (gba) this.c;
                if (!this.b) {
                    gbaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                mwa mwaVar = (mwa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = mwaVar.r;
                lwa lwaVar = mwaVar.n;
                if (lwaVar != null) {
                    lwaVar.M(mwaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((lwa) arrayList.get(r7)).M(mwaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                nwa nwaVar = (nwa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = nwaVar.r;
                lwa lwaVar2 = nwaVar.n;
                if (lwaVar2 != null) {
                    lwaVar2.M(nwaVar.W, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((lwa) arrayList2.get(r7)).M(nwaVar.W, z9);
                    r7++;
                }
                break;
            case 14:
                x0b x0bVar = (x0b) this.c;
                if (!this.b) {
                    x0bVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                s4b s4bVar = (s4b) this.c;
                s4bVar.r2(s4bVar.h3, bm.V2(hi6.a0(null, null, this.b ? 2131750375 : 2131750372, s4bVar.o1())), true);
                break;
            case 16:
                z2b z2bVar = (z2b) this.c;
                boolean z10 = this.b;
                s4b s4bVar2 = z2bVar.W;
                TL_stars.SavedStarGift t1 = s4bVar2.t1(z10);
                if (t1 != null) {
                    s4bVar2.Z2 = true;
                    s4bVar2.j2(t1, s4bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique u1 = s4bVar2.u1(z10);
                    if (u1 != null) {
                        s4bVar2.Z2 = true;
                        s4bVar2.i2(u1.slug, u1, s4bVar2.A2);
                    }
                }
                s4bVar2.P2 = -1;
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                r89 r89Var = (r89) this.c;
                boolean z11 = this.b;
                pd3 pd3Var = ((gcb) r89Var.b).e;
                pd3Var.getClass();
                dn5 dn5Var = (dn5) pd3Var.b;
                k7f.p(dn5Var.k);
                if (z11 && dn5Var.m == null) {
                    dn5Var.f();
                    break;
                }
                break;
            case 18:
                ykb ykbVar = (ykb) this.c;
                if (!this.b) {
                    ykbVar.f2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                s3c s3cVar = (s3c) this.c;
                boolean z12 = this.b;
                bm.f3(new l3c(s3cVar, r6 ? (byte) 1 : (byte) 0));
                yd2 yd2Var = s3cVar.L;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    if (!z12) {
                        yd2 yd2Var2 = s3cVar.L;
                        int e2 = yd2Var2.e2(s3cVar.P);
                        q3c q3cVar = s3cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yd2Var2.k7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && q3cVar != null && (checkBoxBaseArr = q3cVar.k7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yd2 yd2Var3 = s3cVar.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
                zu1 zu1Var = s3cVar.d0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    s3cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((qmc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((rjc) this.c).Q(this.b);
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
                    tbd tbdVar = zVar.R;
                    if (tbdVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - tbdVar.C > 60000) {
                                tbdVar.C = elapsedRealtime;
                                tbdVar.B = 0;
                            }
                            if (tbdVar.n) {
                                int i = tbdVar.B;
                                tbdVar.B = i + 1;
                                break;
                            }
                            z = false;
                            tbdVar.n();
                            if (tbdVar.d != null) {
                                yef.j(tbdVar, z);
                            } else if (z) {
                                tbdVar.a();
                            }
                            if (!z) {
                                tbdVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (tbdVar.n && tbdVar.m && !tbdVar.o) {
                                r7 = 1;
                            }
                            tbdVar.n();
                            if (r7 != 0) {
                                if (tbdVar.d == null) {
                                    tbdVar.a();
                                    break;
                                } else {
                                    yef.j(tbdVar, true);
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
    public /* synthetic */ hc8(jc8 jc8Var, int i) {
        this.a = (byte) 0;
        this.c = jc8Var;
        this.b = i;
    }

    public /* synthetic */ hc8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
