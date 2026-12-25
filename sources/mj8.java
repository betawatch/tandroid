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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mj8(ap8 ap8Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.c = ap8Var;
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
                ((oj8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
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
                k31.u(((h89) this.c).e.getParentActivity(), uo6.M0(this.b ? 2131746268 : 2131746270, null));
                break;
            case 5:
                o0a o0aVar = (o0a) this.c;
                s1a s1aVar = o0aVar.a;
                boolean z4 = !this.b;
                TLObject tLObject = o0aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = s1aVar.Q;
                if (view != null) {
                    o0aVar.r.a = view;
                }
                o0aVar.r.f(-1, z4, true);
                View view2 = s1aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((y2a) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                e8a e8aVar = (e8a) this.c;
                e8aVar.S.a0 = this.b ? 1.0f : 0.0f;
                e8aVar.O = true;
                e8aVar.requestLayout();
                break;
            case 8:
                s8a s8aVar = (s8a) this.c;
                boolean z5 = this.b;
                u21 u21Var = s8aVar.e;
                boolean z6 = !z5;
                u21Var.getClass();
                u21Var.y = z6;
                break;
            case 9:
                tja tjaVar = (tja) this.c;
                if (!this.b) {
                    tjaVar.setVisibility(8);
                    break;
                }
                break;
            case 10:
                k3b k3bVar = (k3b) this.c;
                k3bVar.v("permission result: " + this.b);
                if (k3bVar.r()) {
                    k3bVar.d("permission_result", true);
                    break;
                } else {
                    k3bVar.u(null);
                    break;
                }
            case 11:
                j5b j5bVar = (j5b) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = j5bVar.r;
                i5b i5bVar = j5bVar.n;
                if (i5bVar != null) {
                    i5bVar.Q(j5bVar.f, z7);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((i5b) arrayList.get(i)).Q(j5bVar.f, z7);
                }
                break;
            case 12:
                k5b k5bVar = (k5b) this.c;
                boolean z8 = this.b;
                ArrayList arrayList2 = k5bVar.r;
                i5b i5bVar2 = k5bVar.n;
                if (i5bVar2 != null) {
                    i5bVar2.Q(k5bVar.c0, z8);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((i5b) arrayList2.get(i2)).Q(k5bVar.c0, z8);
                }
                break;
            case 13:
                q9b q9bVar = (q9b) this.c;
                if (!this.b) {
                    q9bVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 14:
                ndb ndbVar = (ndb) this.c;
                ndbVar.x2(ndbVar.n3, cn.W2(uo6.a0(null, null, this.b ? 2131750304 : 2131750301, ndbVar.r1())), true);
                break;
            case 15:
                ubb ubbVar = (ubb) this.c;
                boolean z9 = this.b;
                ndb ndbVar2 = ubbVar.c0;
                TL_stars.SavedStarGift w1 = ndbVar2.w1(z9);
                if (w1 != null) {
                    ndbVar2.f3 = true;
                    ndbVar2.n2(w1, ndbVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = ndbVar2.x1(z9);
                    if (x1 != null) {
                        ndbVar2.f3 = true;
                        ndbVar2.m2(x1.slug, x1, ndbVar2.D2);
                    }
                }
                ndbVar2.T2 = -1;
                u51 u51Var = u51.x;
                if (u51Var != null) {
                    u51Var.c(0L, false);
                    break;
                }
                break;
            case 16:
                ap8 ap8Var = (ap8) this.c;
                boolean z10 = this.b;
                sp4 sp4Var = (sp4) ((w26) ap8Var.b).f;
                sp4Var.getClass();
                bt5 bt5Var = (bt5) sp4Var.b;
                tjf.q(bt5Var.k);
                if (z10 && bt5Var.m == null) {
                    bt5Var.f();
                    break;
                }
                break;
            case 17:
                ytb ytbVar = (ytb) this.c;
                if (!this.b) {
                    ytbVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 18:
                adc adcVar = (adc) this.c;
                boolean z11 = this.b;
                cn.g3(new scc(adcVar, b));
                dg2 dg2Var = adcVar.O;
                if (dg2Var != null) {
                    dg2Var.setVisibility(0);
                    if (!z11) {
                        dg2 dg2Var2 = adcVar.O;
                        int i22 = dg2Var2.i2(adcVar.S);
                        ycc yccVar = adcVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = dg2Var2.n7;
                        if (checkBoxBaseArr2 != null && i22 >= 0 && i22 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[i22]) != null && yccVar != null && (checkBoxBaseArr = yccVar.n7) != null && i22 >= 0 && i22 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[i22]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    dg2 dg2Var3 = adcVar.O;
                    dg2Var3.i6 = -1;
                    dg2Var3.invalidate();
                }
                ow1 ow1Var = adcVar.g0;
                if (ow1Var != null) {
                    cn.g3(ow1Var);
                    adcVar.g0 = null;
                    break;
                }
                break;
            case 19:
                ((vwc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 20:
                ((jtc) this.c).Q(this.b);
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
                    mnd mndVar = zVar.R;
                    if (mndVar != null) {
                        if (z12) {
                            if (mndVar.n && mndVar.m && !mndVar.o) {
                                objArr = 1;
                            }
                            mndVar.n();
                            if (objArr != null) {
                                if (mndVar.d != null) {
                                    cnd.b(mndVar, true);
                                    break;
                                } else {
                                    mndVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - mndVar.C > 60000) {
                                mndVar.C = elapsedRealtime;
                                mndVar.B = 0;
                            }
                            if (mndVar.n) {
                                int i3 = mndVar.B;
                                mndVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            mndVar.n();
                            if (mndVar.d != null) {
                                cnd.b(mndVar, z);
                            } else if (z) {
                                mndVar.a();
                            }
                            if (!z) {
                                mndVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mj8(oj8 oj8Var, int i) {
        this.a = (byte) 0;
        this.c = oj8Var;
        this.b = i;
    }

    public /* synthetic */ mj8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
