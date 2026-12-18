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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lb8(pf9 pf9Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = pf9Var;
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
                ic8 ic8Var = (ic8) this.c;
                if (!this.b) {
                    ic8Var.B0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                ((cj8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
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
                RectF rectF = ProfileActivity.v7;
                profileActivity.r4(z3, true);
                break;
            case 4:
                ((FrameLayout) this.c).setVisibility(this.b ? 4 : 0);
                break;
            case 5:
                l21.u(((s79) this.c).f.getParentActivity(), on6.M0(this.b ? 2131746310 : 2131746312, null));
                break;
            case 6:
                yz9 yz9Var = (yz9) this.c;
                d1a d1aVar = yz9Var.a;
                boolean z4 = !this.b;
                TLObject tLObject = yz9Var.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z4;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z4;
                }
                View view = d1aVar.Q;
                if (view != null) {
                    yz9Var.r.a = view;
                }
                yz9Var.r.f(-1, z4, true);
                View view2 = d1aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 7:
                ((j2a) this.c).r0(this.b ? "shown after a change away" : "shown, height differs", false);
                break;
            case 8:
                q7a q7aVar = (q7a) this.c;
                q7aVar.S.a0 = this.b ? 1.0f : 0.0f;
                q7aVar.O = true;
                q7aVar.requestLayout();
                break;
            case 9:
                d8a d8aVar = (d8a) this.c;
                boolean z5 = this.b;
                w11 w11Var = d8aVar.e;
                boolean z6 = !z5;
                w11Var.getClass();
                w11Var.y = z6;
                break;
            case 10:
                ((rca) this.c).K.presentFragment(new PremiumPreviewFragment(0, this.b ? "upload_speed" : "download_speed"));
                break;
            case 11:
                cja cjaVar = (cja) this.c;
                if (!this.b) {
                    cjaVar.setVisibility(8);
                    break;
                }
                break;
            case 12:
                l4b l4bVar = (l4b) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = l4bVar.r;
                k4b k4bVar = l4bVar.n;
                if (k4bVar != null) {
                    k4bVar.Q(l4bVar.f, z7);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((k4b) arrayList.get(i)).Q(l4bVar.f, z7);
                }
                break;
            case 13:
                m4b m4bVar = (m4b) this.c;
                boolean z8 = this.b;
                ArrayList arrayList2 = m4bVar.r;
                k4b k4bVar2 = m4bVar.n;
                if (k4bVar2 != null) {
                    k4bVar2.Q(m4bVar.c0, z8);
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((k4b) arrayList2.get(i2)).Q(m4bVar.c0, z8);
                }
                break;
            case 14:
                t8b t8bVar = (t8b) this.c;
                if (!this.b) {
                    t8bVar.k2.setVisibility(8);
                    break;
                }
                break;
            case 15:
                pcb pcbVar = (pcb) this.c;
                pcbVar.t2(pcbVar.l3, cm.V2(on6.a0(null, null, this.b ? 2131750351 : 2131750348, pcbVar.p1())), true);
                break;
            case 16:
                wab wabVar = (wab) this.c;
                boolean z9 = this.b;
                pcb pcbVar2 = wabVar.c0;
                TL_stars.SavedStarGift u1 = pcbVar2.u1(z9);
                if (u1 != null) {
                    pcbVar2.d3 = true;
                    pcbVar2.k2(u1, pcbVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique v1 = pcbVar2.v1(z9);
                    if (v1 != null) {
                        pcbVar2.d3 = true;
                        pcbVar2.j2(v1.slug, v1, pcbVar2.D2);
                    }
                }
                pcbVar2.T2 = -1;
                w41 w41Var = w41.x;
                if (w41Var != null) {
                    w41Var.c(0L, false);
                    break;
                }
                break;
            case 17:
                pf9 pf9Var = (pf9) this.c;
                boolean z10 = this.b;
                br4 br4Var = (br4) ((t16) pf9Var.b).f;
                br4Var.getClass();
                yr5 yr5Var = (yr5) br4Var.b;
                nif.q(yr5Var.k);
                if (z10 && yr5Var.m == null) {
                    yr5Var.f();
                    break;
                }
                break;
            case 18:
                vsb vsbVar = (vsb) this.c;
                if (!this.b) {
                    vsbVar.i2.n1.setVisibility(8);
                    break;
                }
                break;
            case 19:
                ecc eccVar = (ecc) this.c;
                boolean z11 = this.b;
                cm.f3(new xbc(eccVar, b));
                bf2 bf2Var = eccVar.O;
                if (bf2Var != null) {
                    bf2Var.setVisibility(0);
                    if (!z11) {
                        bf2 bf2Var2 = eccVar.O;
                        int f2 = bf2Var2.f2(eccVar.S);
                        ccc cccVar = eccVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = bf2Var2.n7;
                        if (checkBoxBaseArr2 != null && f2 >= 0 && f2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[f2]) != null && cccVar != null && (checkBoxBaseArr = cccVar.n7) != null && f2 >= 0 && f2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[f2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    bf2 bf2Var3 = eccVar.O;
                    bf2Var3.i6 = -1;
                    bf2Var3.invalidate();
                }
                sv1 sv1Var = eccVar.g0;
                if (sv1Var != null) {
                    cm.f3(sv1Var);
                    eccVar.g0 = null;
                    break;
                }
                break;
            case 20:
                ((rvc) this.c).a(null, Boolean.valueOf(this.b));
                break;
            case 21:
                ((ksc) this.c).Q(this.b);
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
                    hmd hmdVar = zVar.R;
                    if (hmdVar != null) {
                        if (z12) {
                            if (hmdVar.n && hmdVar.m && !hmdVar.o) {
                                objArr = 1;
                            }
                            hmdVar.n();
                            if (objArr != null) {
                                if (hmdVar.d != null) {
                                    wld.b(hmdVar, true);
                                    break;
                                } else {
                                    hmdVar.a();
                                    break;
                                }
                            }
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - hmdVar.C > 60000) {
                                hmdVar.C = elapsedRealtime;
                                hmdVar.B = 0;
                            }
                            if (hmdVar.n) {
                                int i3 = hmdVar.B;
                                hmdVar.B = i3 + 1;
                                if (i3 < 2) {
                                    z = true;
                                }
                            }
                            hmdVar.n();
                            if (hmdVar.d != null) {
                                wld.b(hmdVar, z);
                            } else if (z) {
                                hmdVar.a();
                            }
                            if (!z) {
                                hmdVar.g("Widget engine stopped");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lb8(cj8 cj8Var, int i) {
        this.a = (byte) 1;
        this.c = cj8Var;
        this.b = i;
    }

    public /* synthetic */ lb8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
