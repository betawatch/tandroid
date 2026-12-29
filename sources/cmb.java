// default package

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.WindowManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class cmb implements pg8 {
    public final /* synthetic */ pfb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ lmb d;

    public cmb(lmb lmbVar, pfb pfbVar, ArrayList arrayList, Context context) {
        this.d = lmbVar;
        this.a = pfbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        lmb lmbVar = this.d;
        if (lmbVar.N == i && lmbVar.M == j) {
            return;
        }
        lmbVar.M = j;
        lmbVar.N = i;
    }

    public final void b(boolean z) {
        lmb lmbVar = this.d;
        e eVar = lmbVar.f;
        if (lmbVar.b) {
            if (lmbVar.c) {
                return;
            }
            if (z) {
                nm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = lmbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            lmbVar.n.updateViewLayout(lmbVar.s, layoutParams);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, d50 d50Var) {
        long j2;
        kmb kmbVar;
        lmb lmbVar = this.d;
        ArrayList arrayList = lmbVar.P0;
        if (lmbVar.K0 || lmbVar.Y < 0.9f) {
            xg6 xg6Var = lmbVar.H0;
            if (xg6Var != null) {
                xg6Var.e(0L, null);
            }
            wg6 wg6Var = lmbVar.E0;
            if (wg6Var != null) {
                if (wg6Var.n) {
                    wg6Var.d();
                } else {
                    wg6Var.h();
                }
                lmbVar.E0 = null;
            }
            ug4.b("StoryViewer requestPlayer ignored, because closed: " + lmbVar.K0 + ", " + lmbVar.Y);
            d50Var.a = false;
            d50Var.c = null;
            d50Var.b = null;
            return;
        }
        Uri uri2 = lmbVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (kmbVar = lmbVar.D0) == null) {
            lmbVar.I0 = uri;
            xg6 xg6Var2 = lmbVar.H0;
            if (xg6Var2 != null) {
                xg6Var2.e(0L, null);
            }
            wg6 wg6Var2 = lmbVar.E0;
            if (wg6Var2 != null) {
                if (wg6Var2.n) {
                    wg6Var2.d();
                } else {
                    wg6Var2.h();
                }
                lmbVar.E0 = null;
            }
            kmb kmbVar2 = lmbVar.D0;
            if (kmbVar2 != null) {
                kmbVar2.release(null);
                lmbVar.D0 = null;
            }
            d50 d50Var2 = lmbVar.J0;
            if (d50Var2 != null) {
                d50Var2.c = null;
                d50Var2.b = null;
                d50Var2.a = false;
                d50Var2.e = null;
                d50Var2.f = null;
                d50Var2.d = null;
                d50Var2.m();
                lmbVar.J0 = null;
            }
            if (uri != null) {
                lmbVar.J0 = d50Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((kmb) arrayList.get(i)).uri.equals(uri)) {
                        lmbVar.D0 = (kmb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                kmb kmbVar3 = lmbVar.D0;
                if (kmbVar3 == null) {
                    kmbVar3 = new kmb(lmbVar, lmbVar.G0, lmbVar.F0);
                    lmbVar.D0 = kmbVar3;
                    kmbVar3.document = document;
                }
                kmbVar3.uri = uri;
                kmbVar3.setSpeed(lmb.E1);
                d50 d50Var3 = lmbVar.J0;
                kmb kmbVar4 = lmbVar.D0;
                d50Var3.c = kmbVar4;
                d50Var3.a = false;
                d50Var3.e = lmbVar.C0;
                d50Var3.f = lmbVar.F0;
                d50Var3.d = lmbVar.G0;
                d50Var3.b = null;
                TLRPC.Document document2 = kmbVar4.document;
                if (document2 != null) {
                    ci4.M.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = ci4.L;
                }
                pg4.I(lmbVar.h).i(3, lmbVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = lmbVar.w1;
                    if (j3 != 0) {
                        lmbVar.J0.a = true;
                        j2 = j3;
                        ug4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((kmb) lmbVar.J0.c).start(false, lmbVar.A(), uri, j2, lmb.G1, lmb.E1);
                        lmbVar.J0.m();
                    }
                }
                j2 = j;
                ug4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((kmb) lmbVar.J0.c).start(false, lmbVar.A(), uri, j2, lmb.G1, lmb.E1);
                lmbVar.J0.m();
            } else {
                ug4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            lmbVar.J0 = d50Var;
            d50Var.c = kmbVar;
            d50Var.b = null;
            kmbVar.setSpeed(lmb.E1);
            d50 d50Var4 = lmbVar.J0;
            d50Var4.a = lmbVar.D0.firstFrameRendered;
            d50Var4.e = lmbVar.C0;
            d50Var4.f = lmbVar.F0;
            d50Var4.d = lmbVar.G0;
            ug4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        lmbVar.w1 = 0L;
        lmbVar.U();
    }

    public final void d(float f) {
        lmb lmbVar = this.d;
        if (lmbVar.v0 != f) {
            lmbVar.v0 = f;
            lmbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        kmb kmbVar;
        lmb lmbVar = this.d;
        if (!lmbVar.i1 && z && lmbVar.o0) {
            lmbVar.o0 = false;
            d50 d50Var = lmbVar.J0;
            if (d50Var != null && (kmbVar = (kmb) d50Var.c) != null) {
                kmbVar.setSeeking(false);
            }
            tg8 x = lmbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        lmbVar.i1 = z;
        lmbVar.U();
    }

    public final void g(boolean z) {
        lmb lmbVar = this.d;
        lmbVar.a1 = z;
        lmbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        lmb lmbVar = this.d;
        xg6 xg6Var = lmbVar.H0;
        if (xg6Var != null) {
            xg6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = lmbVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        dmb dmbVar = lmbVar.F0;
        if (dmbVar != null) {
            dmbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        lmb lmbVar = this.d;
        pfb pfbVar = this.a;
        if (pfbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(lmbVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                lmbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (lmbVar.r0.E(true)) {
                lmbVar.r0.K0 = new n19((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                lmbVar.o(false);
                return;
            }
        }
        if (lmbVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(lmbVar.r0.B0);
        int indexOf2 = lmbVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(lmbVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            lmbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (lmbVar.r0.E(true)) {
            lmbVar.r0.K0 = new bfb((Object) this, (Object) pfbVar, (Object) arrayList2, (byte) 9);
        } else {
            lmbVar.o(false);
        }
    }
}
