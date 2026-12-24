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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ad8(zp8 zp8Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = zp8Var;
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
                xd8 xd8Var = (xd8) this.c;
                if (!this.b) {
                    xd8Var.B0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((pk8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                break;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z2) {
                    photoViewer.Z0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                boolean z3 = this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w4(z3, true);
                break;
            case 4:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 5:
                m31.u(((e99) this.c).e.getParentActivity(), xo6.M0(this.b ? 2131746265 : 2131746267, null));
                break;
            case 6:
                p1a p1aVar = (p1a) this.c;
                t2a t2aVar = p1aVar.a;
                boolean z4 = !this.b;
                TLObject tLObject = p1aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = t2aVar.Q;
                if (view != null) {
                    p1aVar.r.a = view;
                }
                p1aVar.r.f(-1, z4, true);
                View view2 = t2aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 7:
                ((z3a) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 8:
                e9a e9aVar = (e9a) this.c;
                e9aVar.S.a0 = this.b ? 1.0f : 0.0f;
                e9aVar.O = true;
                e9aVar.requestLayout();
                break;
            case 9:
                s9a s9aVar = (s9a) this.c;
                boolean z5 = this.b;
                w21 w21Var = s9aVar.e;
                boolean z6 = !z5;
                w21Var.getClass();
                w21Var.y = z6;
                break;
            case 10:
                uka ukaVar = (uka) this.c;
                if (!this.b) {
                    ukaVar.setVisibility(8);
                    break;
                }
                break;
            case 11:
                k4b k4bVar = (k4b) this.c;
                k4bVar.v("permission result: " + this.b);
                if (k4bVar.r()) {
                    k4bVar.d("permission_result", true);
                    break;
                } else {
                    k4bVar.u(null);
                    break;
                }
            case 12:
                i6b i6bVar = (i6b) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = i6bVar.r;
                h6b h6bVar = i6bVar.n;
                if (h6bVar != null) {
                    h6bVar.Q(i6bVar.f, z7);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((h6b) arrayList.get(i)).Q(i6bVar.f, z7);
                }
                break;
            case 13:
                j6b j6bVar = (j6b) this.c;
                boolean z8 = this.b;
                ArrayList arrayList2 = j6bVar.r;
                h6b h6bVar2 = j6bVar.n;
                if (h6bVar2 != null) {
                    h6bVar2.Q(j6bVar.c0, z8);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((h6b) arrayList2.get(i2)).Q(j6bVar.c0, z8);
                }
                break;
            case 14:
                pab pabVar = (pab) this.c;
                if (!this.b) {
                    pabVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                meb mebVar = (meb) this.c;
                mebVar.x2(mebVar.n3, cn.W2(xo6.a0(null, null, this.b ? 2131750305 : 2131750302, mebVar.r1())), true);
                break;
            case 16:
                scb scbVar = (scb) this.c;
                boolean z9 = this.b;
                meb mebVar2 = scbVar.c0;
                TL_stars.SavedStarGift w1 = mebVar2.w1(z9);
                if (w1 != null) {
                    mebVar2.f3 = true;
                    mebVar2.n2(w1, mebVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = mebVar2.x1(z9);
                    if (x1 != null) {
                        mebVar2.f3 = true;
                        mebVar2.m2(x1.slug, x1, mebVar2.D2);
                    }
                }
                mebVar2.T2 = -1;
                w51 w51Var = w51.x;
                if (w51Var != null) {
                    w51Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                zp8 zp8Var = (zp8) this.c;
                boolean z10 = this.b;
                up4 up4Var = (up4) ((a36) zp8Var.b).f;
                up4Var.getClass();
                ft5 ft5Var = (ft5) up4Var.b;
                alf.q(ft5Var.k);
                if (z10 && ft5Var.m == null) {
                    ft5Var.f();
                    break;
                }
                break;
            case 18:
                xub xubVar = (xub) this.c;
                if (!this.b) {
                    xubVar.k2.n1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                kec kecVar = (kec) this.c;
                boolean z11 = this.b;
                cn.g3(new cec(kecVar, b));
                eg2 eg2Var = kecVar.O;
                if (eg2Var != null) {
                    eg2Var.setVisibility(0);
                    if (!z11) {
                        eg2 eg2Var2 = kecVar.O;
                        int i22 = eg2Var2.i2(kecVar.S);
                        iec iecVar = kecVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = eg2Var2.n7;
                        if (checkBoxBaseArr2 != null && i22 >= 0 && i22 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[i22]) != null && iecVar != null && (checkBoxBaseArr = iecVar.n7) != null && i22 >= 0 && i22 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[i22]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    eg2 eg2Var3 = kecVar.O;
                    eg2Var3.i6 = -1;
                    eg2Var3.invalidate();
                }
                qw1 qw1Var = kecVar.g0;
                if (qw1Var != null) {
                    cn.g3(qw1Var);
                    kecVar.g0 = null;
                    break;
                }
                break;
            case 20:
                ((dyc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((suc) this.c).Q(this.b);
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
                boolean z12 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    wod wodVar = zVar.R;
                    if (wodVar != null) {
                        if (z12) {
                            if (wodVar.n && wodVar.m && !wodVar.o) {
                                objArr = 1;
                            }
                            wodVar.n();
                            if (objArr != null) {
                                if (wodVar.d != null) {
                                    kod.b(wodVar, true);
                                    break;
                                } else {
                                    wodVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - wodVar.C > 60000) {
                                wodVar.C = elapsedRealtime;
                                wodVar.B = 0;
                            }
                            if (wodVar.n) {
                                int i3 = wodVar.B;
                                wodVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            wodVar.n();
                            if (wodVar.d != null) {
                                kod.b(wodVar, z);
                            } else if (z) {
                                wodVar.a();
                            }
                            if (!z) {
                                wodVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ad8(pk8 pk8Var, int i) {
        this.a = (byte) 1;
        this.c = pk8Var;
        this.b = i;
    }

    public /* synthetic */ ad8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
