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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kc8(u89 u89Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = u89Var;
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
                ((mc8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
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
                v11.u(((b19) this.c).f.getParentActivity(), ki6.M0(this.b ? 2131746346 : 2131746348, null));
                break;
            case 5:
                bt9 bt9Var = (bt9) this.c;
                gu9 gu9Var = bt9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = bt9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = gu9Var.Q;
                if (view != null) {
                    bt9Var.r.a = view;
                }
                bt9Var.r.f(-1, z4, true);
                View view2 = gu9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((mv9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                pw9 pw9Var = (pw9) this.c;
                boolean z5 = this.b;
                pw9Var.O = z5;
                pw9Var.P = pw9Var.F();
                pw9Var.Q = 0;
                pw9Var.R = 0;
                pw9Var.j.b("torch requested: enabled=" + z5 + ", available=" + pw9Var.F() + ", cameraId=" + pw9Var.o + ", facing=" + pw9Var.F);
                pw9Var.a();
                break;
            case 8:
                e0a e0aVar = (e0a) this.c;
                e0aVar.P.X = this.b ? 1.0f : 0.0f;
                e0aVar.L = true;
                e0aVar.requestLayout();
                break;
            case 9:
                r0a r0aVar = (r0a) this.c;
                boolean z6 = this.b;
                g11 g11Var = r0aVar.e;
                boolean z7 = !z6;
                g11Var.getClass();
                g11Var.y = z7;
                break;
            case 10:
                ((a5a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                jba jbaVar = (jba) this.c;
                if (!this.b) {
                    jbaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                pwa pwaVar = (pwa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = pwaVar.r;
                owa owaVar = pwaVar.n;
                if (owaVar != null) {
                    owaVar.M(pwaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((owa) arrayList.get(r7)).M(pwaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                qwa qwaVar = (qwa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = qwaVar.r;
                owa owaVar2 = qwaVar.n;
                if (owaVar2 != null) {
                    owaVar2.M(qwaVar.W, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((owa) arrayList2.get(r7)).M(qwaVar.W, z9);
                    r7++;
                }
                break;
            case 14:
                a1b a1bVar = (a1b) this.c;
                if (!this.b) {
                    a1bVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                v4b v4bVar = (v4b) this.c;
                v4bVar.r2(v4bVar.h3, bm.V2(ki6.a0(null, null, this.b ? 2131750375 : 2131750372, v4bVar.o1())), true);
                break;
            case 16:
                c3b c3bVar = (c3b) this.c;
                boolean z10 = this.b;
                v4b v4bVar2 = c3bVar.W;
                TL_stars.SavedStarGift t1 = v4bVar2.t1(z10);
                if (t1 != null) {
                    v4bVar2.Z2 = true;
                    v4bVar2.j2(t1, v4bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique u1 = v4bVar2.u1(z10);
                    if (u1 != null) {
                        v4bVar2.Z2 = true;
                        v4bVar2.i2(u1.slug, u1, v4bVar2.A2);
                    }
                }
                v4bVar2.P2 = -1;
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                u89 u89Var = (u89) this.c;
                boolean z11 = this.b;
                pd3 pd3Var = ((jcb) u89Var.b).e;
                pd3Var.getClass();
                gn5 gn5Var = (gn5) pd3Var.b;
                o7f.p(gn5Var.k);
                if (z11 && gn5Var.m == null) {
                    gn5Var.f();
                    break;
                }
                break;
            case 18:
                dlb dlbVar = (dlb) this.c;
                if (!this.b) {
                    dlbVar.f2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                w3c w3cVar = (w3c) this.c;
                boolean z12 = this.b;
                bm.f3(new p3c(w3cVar, r6 ? (byte) 1 : (byte) 0));
                yd2 yd2Var = w3cVar.L;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    if (!z12) {
                        yd2 yd2Var2 = w3cVar.L;
                        int e2 = yd2Var2.e2(w3cVar.P);
                        u3c u3cVar = w3cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yd2Var2.k7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && u3cVar != null && (checkBoxBaseArr = u3cVar.k7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yd2 yd2Var3 = w3cVar.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
                zu1 zu1Var = w3cVar.d0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    w3cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((vmc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((vjc) this.c).Q(this.b);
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
                    xbd xbdVar = zVar.R;
                    if (xbdVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - xbdVar.C > 60000) {
                                xbdVar.C = elapsedRealtime;
                                xbdVar.B = 0;
                            }
                            if (xbdVar.n) {
                                int i = xbdVar.B;
                                xbdVar.B = i + 1;
                                break;
                            }
                            z = false;
                            xbdVar.n();
                            if (xbdVar.d != null) {
                                cff.j(xbdVar, z);
                            } else if (z) {
                                xbdVar.a();
                            }
                            if (!z) {
                                xbdVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (xbdVar.n && xbdVar.m && !xbdVar.o) {
                                r7 = 1;
                            }
                            xbdVar.n();
                            if (r7 != 0) {
                                if (xbdVar.d == null) {
                                    xbdVar.a();
                                    break;
                                } else {
                                    cff.j(xbdVar, true);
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
    public /* synthetic */ kc8(mc8 mc8Var, int i) {
        this.a = (byte) 0;
        this.c = mc8Var;
        this.b = i;
    }

    public /* synthetic */ kc8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
