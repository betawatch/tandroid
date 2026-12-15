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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ec8(o89 o89Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = o89Var;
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
                ((gc8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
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
                v11.u(((v09) this.c).f.getParentActivity(), fi6.M0(this.b ? 2131746346 : 2131746348, null));
                break;
            case 5:
                vs9 vs9Var = (vs9) this.c;
                zt9 zt9Var = vs9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = vs9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = zt9Var.Q;
                if (view != null) {
                    vs9Var.r.a = view;
                }
                vs9Var.r.f(-1, z4, true);
                View view2 = zt9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((gv9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                jw9 jw9Var = (jw9) this.c;
                boolean z5 = this.b;
                jw9Var.O = z5;
                jw9Var.P = jw9Var.F();
                jw9Var.Q = 0;
                jw9Var.R = 0;
                jw9Var.j.b("torch requested: enabled=" + z5 + ", available=" + jw9Var.F() + ", cameraId=" + jw9Var.o + ", facing=" + jw9Var.F);
                jw9Var.a();
                break;
            case 8:
                yz9 yz9Var = (yz9) this.c;
                yz9Var.P.X = this.b ? 1.0f : 0.0f;
                yz9Var.L = true;
                yz9Var.requestLayout();
                break;
            case 9:
                l0a l0aVar = (l0a) this.c;
                boolean z6 = this.b;
                g11 g11Var = l0aVar.e;
                boolean z7 = !z6;
                g11Var.getClass();
                g11Var.y = z7;
                break;
            case 10:
                ((u4a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                dba dbaVar = (dba) this.c;
                if (!this.b) {
                    dbaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                jwa jwaVar = (jwa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = jwaVar.r;
                iwa iwaVar = jwaVar.n;
                if (iwaVar != null) {
                    iwaVar.M(jwaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((iwa) arrayList.get(r7)).M(jwaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                kwa kwaVar = (kwa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = kwaVar.r;
                iwa iwaVar2 = kwaVar.n;
                if (iwaVar2 != null) {
                    iwaVar2.M(kwaVar.W, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((iwa) arrayList2.get(r7)).M(kwaVar.W, z9);
                    r7++;
                }
                break;
            case 14:
                u0b u0bVar = (u0b) this.c;
                if (!this.b) {
                    u0bVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                p4b p4bVar = (p4b) this.c;
                p4bVar.r2(p4bVar.h3, bm.V2(fi6.a0(null, null, this.b ? 2131750375 : 2131750372, p4bVar.o1())), true);
                break;
            case 16:
                w2b w2bVar = (w2b) this.c;
                boolean z10 = this.b;
                p4b p4bVar2 = w2bVar.W;
                TL_stars.SavedStarGift t1 = p4bVar2.t1(z10);
                if (t1 != null) {
                    p4bVar2.Z2 = true;
                    p4bVar2.j2(t1, p4bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique u1 = p4bVar2.u1(z10);
                    if (u1 != null) {
                        p4bVar2.Z2 = true;
                        p4bVar2.i2(u1.slug, u1, p4bVar2.A2);
                    }
                }
                p4bVar2.P2 = -1;
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                o89 o89Var = (o89) this.c;
                boolean z11 = this.b;
                pd3 pd3Var = ((dcb) o89Var.b).e;
                pd3Var.getClass();
                bn5 bn5Var = (bn5) pd3Var.b;
                a7f.p(bn5Var.k);
                if (z11 && bn5Var.m == null) {
                    bn5Var.f();
                    break;
                }
                break;
            case 18:
                rkb rkbVar = (rkb) this.c;
                if (!this.b) {
                    rkbVar.f2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                l3c l3cVar = (l3c) this.c;
                boolean z12 = this.b;
                bm.f3(new d3c(l3cVar, r6 ? (byte) 1 : (byte) 0));
                yd2 yd2Var = l3cVar.L;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    if (!z12) {
                        yd2 yd2Var2 = l3cVar.L;
                        int e2 = yd2Var2.e2(l3cVar.P);
                        j3c j3cVar = l3cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yd2Var2.k7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && j3cVar != null && (checkBoxBaseArr = j3cVar.k7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yd2 yd2Var3 = l3cVar.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
                zu1 zu1Var = l3cVar.d0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    l3cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((jmc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((kjc) this.c).Q(this.b);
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
                    kbd kbdVar = zVar.R;
                    if (kbdVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - kbdVar.C > 60000) {
                                kbdVar.C = elapsedRealtime;
                                kbdVar.B = 0;
                            }
                            if (kbdVar.n) {
                                int i = kbdVar.B;
                                kbdVar.B = i + 1;
                                break;
                            }
                            z = false;
                            kbdVar.n();
                            if (kbdVar.d != null) {
                                oef.j(kbdVar, z);
                            } else if (z) {
                                kbdVar.a();
                            }
                            if (!z) {
                                kbdVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (kbdVar.n && kbdVar.m && !kbdVar.o) {
                                r7 = 1;
                            }
                            kbdVar.n();
                            if (r7 != 0) {
                                if (kbdVar.d == null) {
                                    kbdVar.a();
                                    break;
                                } else {
                                    oef.j(kbdVar, true);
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
    public /* synthetic */ ec8(gc8 gc8Var, int i) {
        this.a = (byte) 0;
        this.c = gc8Var;
        this.b = i;
    }

    public /* synthetic */ ec8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
