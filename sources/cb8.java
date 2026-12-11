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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cb8(fu8 fu8Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = fu8Var;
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
                ((eb8) this.c).e.q0.J.C(1 - (this.b ? 1 : 0));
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
                v11.u(((uz8) this.c).f.getParentActivity(), jh6.M0(this.b ? 2131746362 : 2131746364, null));
                break;
            case 5:
                qr9 qr9Var = (qr9) this.c;
                us9 us9Var = qr9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = qr9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = us9Var.Q;
                if (view != null) {
                    qr9Var.r.a = view;
                }
                qr9Var.r.f(-1, z4, true);
                View view2 = us9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 6:
                ((au9) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 7:
                cv9 cv9Var = (cv9) this.c;
                boolean z5 = this.b;
                cv9Var.O = z5;
                cv9Var.P = cv9Var.F();
                cv9Var.Q = 0;
                cv9Var.R = 0;
                cv9Var.j.b("torch requested: enabled=" + z5 + ", available=" + cv9Var.F() + ", cameraId=" + cv9Var.o + ", facing=" + cv9Var.F);
                cv9Var.a();
                break;
            case 8:
                ty9 ty9Var = (ty9) this.c;
                ty9Var.P.X = this.b ? 1.0f : 0.0f;
                ty9Var.L = true;
                ty9Var.requestLayout();
                break;
            case 9:
                gz9 gz9Var = (gz9) this.c;
                boolean z6 = this.b;
                g11 g11Var = gz9Var.e;
                boolean z7 = !z6;
                g11Var.getClass();
                g11Var.y = z7;
                break;
            case 10:
                ((p3a) this.c).H.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                y9a y9aVar = (y9a) this.c;
                if (!this.b) {
                    y9aVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                bva bvaVar = (bva) this.c;
                boolean z8 = this.b;
                ArrayList arrayList = bvaVar.r;
                ava avaVar = bvaVar.n;
                if (avaVar != null) {
                    avaVar.M(bvaVar.f, z8);
                }
                while (r7 < arrayList.size()) {
                    ((ava) arrayList.get(r7)).M(bvaVar.f, z8);
                    r7++;
                }
                break;
            case 13:
                cva cvaVar = (cva) this.c;
                boolean z9 = this.b;
                ArrayList arrayList2 = cvaVar.r;
                ava avaVar2 = cvaVar.n;
                if (avaVar2 != null) {
                    avaVar2.M(cvaVar.V, z9);
                }
                while (r7 < arrayList2.size()) {
                    ((ava) arrayList2.get(r7)).M(cvaVar.V, z9);
                    r7++;
                }
                break;
            case 14:
                kza kzaVar = (kza) this.c;
                if (!this.b) {
                    kzaVar.h2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                d3b d3bVar = (d3b) this.c;
                d3bVar.s2(d3bVar.h3, am.V2(jh6.a0(null, null, this.b ? 2131750379 : 2131750376, d3bVar.o1())), true);
                break;
            case 16:
                l1b l1bVar = (l1b) this.c;
                boolean z10 = this.b;
                d3b d3bVar2 = l1bVar.W;
                TL_stars.SavedStarGift t1 = d3bVar2.t1(z10);
                if (t1 != null) {
                    d3bVar2.Z2 = true;
                    d3bVar2.k2(t1, d3bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique u1 = d3bVar2.u1(z10);
                    if (u1 != null) {
                        d3bVar2.Z2 = true;
                        d3bVar2.j2(u1.slug, u1, d3bVar2.A2);
                    }
                }
                d3bVar2.P2 = -1;
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                fu8 fu8Var = (fu8) this.c;
                boolean z11 = this.b;
                w64 w64Var = ((rab) fu8Var.b).e;
                w64Var.getClass();
                gm5 gm5Var = (gm5) w64Var.b;
                g5f.p(gm5Var.k);
                if (z11 && gm5Var.m == null) {
                    gm5Var.f();
                    break;
                }
                break;
            case 18:
                fjb fjbVar = (fjb) this.c;
                if (!this.b) {
                    fjbVar.e2.k1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                t1c t1cVar = (t1c) this.c;
                boolean z12 = this.b;
                am.f3(new l1c(t1cVar, r6 ? (byte) 1 : (byte) 0));
                td2 td2Var = t1cVar.L;
                if (td2Var != null) {
                    td2Var.setVisibility(0);
                    if (!z12) {
                        td2 td2Var2 = t1cVar.L;
                        int g2 = td2Var2.g2(t1cVar.P);
                        r1c r1cVar = t1cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = td2Var2.h7;
                        if (checkBoxBaseArr2 != null && g2 >= 0 && g2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[g2]) != null && r1cVar != null && (checkBoxBaseArr = r1cVar.h7) != null && g2 >= 0 && g2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[g2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    td2 td2Var3 = t1cVar.L;
                    td2Var3.e6 = -1;
                    td2Var3.invalidate();
                }
                av1 av1Var = t1cVar.d0;
                if (av1Var != null) {
                    am.f3(av1Var);
                    t1cVar.d0 = null;
                    break;
                }
                break;
            case 20:
                ((qkc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((rhc) this.c).Q(this.b);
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
                    q9d q9dVar = zVar.R;
                    if (q9dVar != null) {
                        if (!z13) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - q9dVar.C > 60000) {
                                q9dVar.C = elapsedRealtime;
                                q9dVar.B = 0;
                            }
                            if (q9dVar.n) {
                                int i = q9dVar.B;
                                q9dVar.B = i + 1;
                                break;
                            }
                            z = false;
                            q9dVar.n();
                            if (q9dVar.d != null) {
                                wcf.d(q9dVar, z);
                            } else if (z) {
                                q9dVar.a();
                            }
                            if (!z) {
                                q9dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (q9dVar.n && q9dVar.m && !q9dVar.o) {
                                r7 = 1;
                            }
                            q9dVar.n();
                            if (r7 != 0) {
                                if (q9dVar.d == null) {
                                    q9dVar.a();
                                    break;
                                } else {
                                    wcf.d(q9dVar, true);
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
    public /* synthetic */ cb8(eb8 eb8Var, int i) {
        this.a = (byte) 0;
        this.c = eb8Var;
        this.b = i;
    }

    public /* synthetic */ cb8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
