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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ga8(he9 he9Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = he9Var;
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
                ((ia8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z2 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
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
                q11.u(((vy8) this.c).f.getParentActivity(), fg6.M0(this.b ? 2131746379 : 2131746381, null));
                break;
            case 5:
                cr9 cr9Var = (cr9) this.c;
                gs9 gs9Var = cr9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = cr9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = gs9Var.Q;
                if (view != null) {
                    cr9Var.r.a = view;
                }
                cr9Var.r.f(-1, z4, true);
                View view2 = gs9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((nt9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                qu9 qu9Var = (qu9) this.c;
                boolean z5 = this.b;
                qu9Var.O = z5;
                qu9Var.P = qu9Var.F();
                qu9Var.Q = 0;
                qu9Var.R = 0;
                qu9Var.j.b("torch requested: enabled=" + z5 + ", available=" + qu9Var.F() + ", cameraId=" + qu9Var.o + ", facing=" + qu9Var.F);
                qu9Var.a();
                break;
            case 8:
                gy9 gy9Var = (gy9) this.c;
                gy9Var.P.X = this.b ? 1.0f : 0.0f;
                gy9Var.L = true;
                gy9Var.requestLayout();
                break;
            case 9:
                uy9 uy9Var = (uy9) this.c;
                boolean z6 = this.b;
                b11 b11Var = uy9Var.e;
                boolean z7 = !z6;
                b11Var.getClass();
                b11Var.y = z7;
                break;
            case 10:
                ((c3a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                l9a l9aVar = (l9a) this.c;
                if (!this.b) {
                    l9aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                kua kuaVar = (kua) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = kuaVar.r;
                jua juaVar = kuaVar.n;
                if (juaVar != null) {
                    juaVar.M(kuaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((jua) arrayList.get(r7)).M(kuaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                lua luaVar = (lua) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = luaVar.r;
                jua juaVar2 = luaVar.n;
                if (juaVar2 != null) {
                    juaVar2.M(luaVar.V, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((jua) arrayList2.get(r7)).M(luaVar.V, z9);
                    r7++;
                }
                break;
            case 14:
                vya vyaVar = (vya) this.c;
                if (!this.b) {
                    vyaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                m2b m2bVar = (m2b) this.c;
                m2bVar.p2(m2bVar.d3, ul.U2(fg6.a0(null, null, this.b ? 2131750378 : 2131750375, m2bVar.n1())), true);
                break;
            case 16:
                v0b v0bVar = (v0b) this.c;
                boolean z10 = this.b;
                m2b m2bVar2 = v0bVar.W;
                TL_stars.SavedStarGift s1 = m2bVar2.s1(z10);
                if (s1 != null) {
                    m2bVar2.V2 = true;
                    m2bVar2.i2(s1, m2bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = m2bVar2.t1(z10);
                    if (t1 != null) {
                        m2bVar2.V2 = true;
                        m2bVar2.h2(t1.slug, t1, m2bVar2.x2);
                    }
                }
                m2bVar2.L2 = -1;
                z31 z31Var = z31.x;
                if (z31Var != null) {
                    z31Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                he9 he9Var = (he9) this.c;
                boolean z11 = this.b;
                ad3 ad3Var = ((aab) he9Var.b).e;
                ad3Var.getClass();
                dl5 dl5Var = (dl5) ad3Var.b;
                u4f.p(dl5Var.k);
                if (z11 && dl5Var.m == null) {
                    dl5Var.f();
                    break;
                }
                break;
            case 18:
                oib oibVar = (oib) this.c;
                if (!this.b) {
                    oibVar.e2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                f1c f1cVar = (f1c) this.c;
                boolean z12 = this.b;
                ul.e3(new w0c(f1cVar, r6 ? (byte) 1 : (byte) 0));
                qd2 qd2Var = f1cVar.L;
                if (qd2Var != null) {
                    qd2Var.setVisibility(0);
                    if (!z12) {
                        qd2 qd2Var2 = f1cVar.L;
                        int d2 = qd2Var2.d2(f1cVar.P);
                        d1c d1cVar = f1cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = qd2Var2.h7;
                        if (checkBoxBaseArr2 != null && d2 >= 0 && d2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[d2]) != null && d1cVar != null && (checkBoxBaseArr = d1cVar.h7) != null && d2 >= 0 && d2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[d2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    qd2 qd2Var3 = f1cVar.L;
                    qd2Var3.e6 = -1;
                    qd2Var3.invalidate();
                }
                zu1 zu1Var = f1cVar.d0;
                if (zu1Var != null) {
                    ul.e3(zu1Var);
                    f1cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((fkc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((hhc) this.c).Q(this.b);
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
                    f9d f9dVar = zVar.R;
                    if (f9dVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - f9dVar.C > 60000) {
                                f9dVar.C = elapsedRealtime;
                                f9dVar.B = 0;
                            }
                            if (f9dVar.n) {
                                int i = f9dVar.B;
                                f9dVar.B = i + 1;
                                break;
                            }
                            z = false;
                            f9dVar.n();
                            if (f9dVar.d != null) {
                                lcf.d(f9dVar, z);
                            } else if (z) {
                                f9dVar.a();
                            }
                            if (!z) {
                                f9dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (f9dVar.n && f9dVar.m && !f9dVar.o) {
                                r7 = 1;
                            }
                            f9dVar.n();
                            if (r7 != 0) {
                                if (f9dVar.d == null) {
                                    f9dVar.a();
                                    break;
                                } else {
                                    lcf.d(f9dVar, true);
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
    public /* synthetic */ ga8(ia8 ia8Var, int i) {
        this.a = (byte) 0;
        this.c = ia8Var;
        this.b = i;
    }

    public /* synthetic */ ga8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
