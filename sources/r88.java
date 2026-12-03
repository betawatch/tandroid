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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r88(v59 v59Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = v59Var;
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
                ((t88) this.c).e.q0.J.D(1 - (this.b ? 1 : 0));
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
                RectF rectF = ProfileActivity.a7;
                profileActivity.Z3(z3, true);
                break;
            case 3:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 4:
                l11.u(((gx8) this.c).e.getParentActivity(), qf6.M0(this.b ? 2131746418 : 2131746420, null));
                break;
            case 5:
                np9 np9Var = (np9) this.c;
                rq9 rq9Var = np9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = np9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = rq9Var.Q;
                if (view != null) {
                    np9Var.r.a = view;
                }
                np9Var.r.f(-1, z4, true);
                View view2 = rq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((xr9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                at9 at9Var = (at9) this.c;
                boolean z5 = this.b;
                at9Var.O = z5;
                at9Var.P = at9Var.E();
                at9Var.Q = 0;
                at9Var.R = 0;
                at9Var.j.b("torch requested: enabled=" + z5 + ", available=" + at9Var.E() + ", cameraId=" + at9Var.o + ", facing=" + at9Var.F);
                at9Var.a();
                break;
            case 8:
                nw9 nw9Var = (nw9) this.c;
                nw9Var.P.X = this.b ? 1.0f : 0.0f;
                nw9Var.L = true;
                nw9Var.requestLayout();
                break;
            case 9:
                bx9 bx9Var = (bx9) this.c;
                boolean z6 = this.b;
                w01 w01Var = bx9Var.e;
                boolean z7 = !z6;
                w01Var.getClass();
                w01Var.y = z7;
                break;
            case 10:
                ((l1a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                t7a t7aVar = (t7a) this.c;
                if (!this.b) {
                    t7aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                psa psaVar = (psa) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = psaVar.r;
                osa osaVar = psaVar.n;
                if (osaVar != null) {
                    osaVar.M(psaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((osa) arrayList.get(r7)).M(psaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                qsa qsaVar = (qsa) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = qsaVar.r;
                osa osaVar2 = qsaVar.n;
                if (osaVar2 != null) {
                    osaVar2.M(qsaVar.s0, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((osa) arrayList2.get(r7)).M(qsaVar.s0, z9);
                    r7++;
                }
                break;
            case 14:
                ywa ywaVar = (ywa) this.c;
                if (!this.b) {
                    ywaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                q0b q0bVar = (q0b) this.c;
                q0bVar.p2(q0bVar.d3, pl.U2(qf6.a0(null, null, this.b ? 2131750377 : 2131750374, q0bVar.n1())), true);
                break;
            case 16:
                zya zyaVar = (zya) this.c;
                boolean z10 = this.b;
                q0b q0bVar2 = zyaVar.W;
                TL_stars.SavedStarGift s1 = q0bVar2.s1(z10);
                if (s1 != null) {
                    q0bVar2.V2 = true;
                    q0bVar2.i2(s1, q0bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = q0bVar2.t1(z10);
                    if (t1 != null) {
                        q0bVar2.V2 = true;
                        q0bVar2.h2(t1.slug, t1, q0bVar2.x2);
                    }
                }
                q0bVar2.L2 = -1;
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    u31Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                v59 v59Var = (v59) this.c;
                boolean z11 = this.b;
                oz3 oz3Var = ((e8b) v59Var.b).e;
                oz3Var.getClass();
                qk5 qk5Var = (qk5) oz3Var.b;
                v2f.p(qk5Var.k);
                if (z11 && qk5Var.m == null) {
                    qk5Var.f();
                    break;
                }
                break;
            case 18:
                sgb sgbVar = (sgb) this.c;
                if (!this.b) {
                    sgbVar.y2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                izb izbVar = (izb) this.c;
                boolean z12 = this.b;
                pl.e3(new azb(izbVar, r6 ? (byte) 1 : (byte) 0));
                md2 md2Var = izbVar.L;
                if (md2Var != null) {
                    md2Var.setVisibility(0);
                    if (!z12) {
                        md2 md2Var2 = izbVar.L;
                        int e2 = md2Var2.e2(izbVar.P);
                        gzb gzbVar = izbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = md2Var2.i7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && gzbVar != null && (checkBoxBaseArr = gzbVar.i7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    md2 md2Var3 = izbVar.L;
                    md2Var3.f6 = -1;
                    md2Var3.invalidate();
                }
                vu1 vu1Var = izbVar.d0;
                if (vu1Var != null) {
                    pl.e3(vu1Var);
                    izbVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((jic) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((lfc) this.c).Q(this.b);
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
                    j7d j7dVar = zVar.R;
                    if (j7dVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - j7dVar.C > 60000) {
                                j7dVar.C = elapsedRealtime;
                                j7dVar.B = 0;
                            }
                            if (j7dVar.n) {
                                int i = j7dVar.B;
                                j7dVar.B = i + 1;
                                break;
                            }
                            z = false;
                            j7dVar.n();
                            if (j7dVar.d != null) {
                                qaf.k(j7dVar, z);
                            } else if (z) {
                                j7dVar.a();
                            }
                            if (!z) {
                                j7dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (j7dVar.n && j7dVar.m && !j7dVar.o) {
                                r7 = 1;
                            }
                            j7dVar.n();
                            if (r7 != 0) {
                                if (j7dVar.d == null) {
                                    j7dVar.a();
                                    break;
                                } else {
                                    qaf.k(j7dVar, true);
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
    public /* synthetic */ r88(t88 t88Var, int i) {
        this.a = (byte) 0;
        this.c = t88Var;
        this.b = i;
    }

    public /* synthetic */ r88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
