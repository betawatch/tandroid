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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hj8(qr8 qr8Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.c = qr8Var;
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
                ((jj8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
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
                f31.u(((c89) this.c).e.getParentActivity(), oo6.M0(this.b ? 2131746268 : 2131746270, null));
                break;
            case 5:
                j0a j0aVar = (j0a) this.c;
                n1a n1aVar = j0aVar.a;
                boolean z4 = !this.b;
                TLObject tLObject = j0aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = n1aVar.Q;
                if (view != null) {
                    j0aVar.r.a = view;
                }
                j0aVar.r.f(-1, z4, true);
                View view2 = n1aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((t2a) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                y7a y7aVar = (y7a) this.c;
                y7aVar.S.a0 = this.b ? 1.0f : 0.0f;
                y7aVar.O = true;
                y7aVar.requestLayout();
                break;
            case 8:
                m8a m8aVar = (m8a) this.c;
                boolean z5 = this.b;
                p21 p21Var = m8aVar.e;
                boolean z6 = !z5;
                p21Var.getClass();
                p21Var.y = z6;
                break;
            case 9:
                mja mjaVar = (mja) this.c;
                if (!this.b) {
                    mjaVar.setVisibility(8);
                    break;
                }
                break;
            case 10:
                d3b d3bVar = (d3b) this.c;
                d3bVar.v("permission result: " + this.b);
                if (d3bVar.r()) {
                    d3bVar.d("permission_result", true);
                    break;
                } else {
                    d3bVar.u(null);
                    break;
                }
            case 11:
                c5b c5bVar = (c5b) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = c5bVar.r;
                b5b b5bVar = c5bVar.n;
                if (b5bVar != null) {
                    b5bVar.Q(c5bVar.f, z7);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((b5b) arrayList.get(i)).Q(c5bVar.f, z7);
                }
                break;
            case 12:
                d5b d5bVar = (d5b) this.c;
                boolean z8 = this.b;
                ArrayList arrayList2 = d5bVar.r;
                b5b b5bVar2 = d5bVar.n;
                if (b5bVar2 != null) {
                    b5bVar2.Q(d5bVar.c0, z8);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((b5b) arrayList2.get(i2)).Q(d5bVar.c0, z8);
                }
                break;
            case 13:
                j9b j9bVar = (j9b) this.c;
                if (!this.b) {
                    j9bVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 14:
                hdb hdbVar = (hdb) this.c;
                hdbVar.x2(hdbVar.n3, an.X2(oo6.a0(null, null, this.b ? 2131750304 : 2131750301, hdbVar.r1())), true);
                break;
            case 15:
                mbb mbbVar = (mbb) this.c;
                boolean z9 = this.b;
                hdb hdbVar2 = mbbVar.c0;
                TL_stars.SavedStarGift w1 = hdbVar2.w1(z9);
                if (w1 != null) {
                    hdbVar2.f3 = true;
                    hdbVar2.n2(w1, hdbVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = hdbVar2.x1(z9);
                    if (x1 != null) {
                        hdbVar2.f3 = true;
                        hdbVar2.m2(x1.slug, x1, hdbVar2.D2);
                    }
                }
                hdbVar2.T2 = -1;
                p51 p51Var = p51.x;
                if (p51Var != null) {
                    p51Var.c(0L, false);
                    break;
                }
                break;
            case 16:
                qr8 qr8Var = (qr8) this.c;
                boolean z10 = this.b;
                yo4 yo4Var = (yo4) ((q26) qr8Var.b).f;
                yo4Var.getClass();
                us5 us5Var = (us5) yo4Var.b;
                v2h.q(us5Var.k);
                if (z10 && us5Var.m == null) {
                    us5Var.f();
                    break;
                }
                break;
            case 17:
                rtb rtbVar = (rtb) this.c;
                if (!this.b) {
                    rtbVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 18:
                bwd bwdVar = (bwd) this.c;
                boolean z11 = this.b;
                an.h3(new uvd(bwdVar, b));
                vf2 vf2Var = bwdVar.O;
                if (vf2Var != null) {
                    vf2Var.setVisibility(0);
                    if (!z11) {
                        vf2 vf2Var2 = bwdVar.O;
                        int j2 = vf2Var2.j2(bwdVar.S);
                        awd awdVar = bwdVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = vf2Var2.n7;
                        if (checkBoxBaseArr2 != null && j2 >= 0 && j2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[j2]) != null && awdVar != null && (checkBoxBaseArr = awdVar.n7) != null && j2 >= 0 && j2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[j2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    vf2 vf2Var3 = bwdVar.O;
                    vf2Var3.i6 = -1;
                    vf2Var3.invalidate();
                }
                iw1 iw1Var = bwdVar.g0;
                if (iw1Var != null) {
                    an.h3(iw1Var);
                    bwdVar.g0 = null;
                    break;
                }
                break;
            case 19:
                ((xfe) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 20:
                ((kce) this.c).Q(this.b);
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
                    m6f m6fVar = zVar.R;
                    if (m6fVar != null) {
                        if (z12) {
                            if (m6fVar.n && m6fVar.m && !m6fVar.o) {
                                objArr = 1;
                            }
                            m6fVar.n();
                            if (objArr != null) {
                                if (m6fVar.d != null) {
                                    b6f.b(m6fVar, true);
                                    break;
                                } else {
                                    m6fVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - m6fVar.C > 60000) {
                                m6fVar.C = elapsedRealtime;
                                m6fVar.B = 0;
                            }
                            if (m6fVar.n) {
                                int i3 = m6fVar.B;
                                m6fVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            m6fVar.n();
                            if (m6fVar.d != null) {
                                b6f.b(m6fVar, z);
                            } else if (z) {
                                m6fVar.a();
                            }
                            if (!z) {
                                m6fVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hj8(jj8 jj8Var, int i) {
        this.a = (byte) 0;
        this.c = jj8Var;
        this.b = i;
    }

    public /* synthetic */ hj8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
