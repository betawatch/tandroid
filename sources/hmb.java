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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class hmb implements bf8 {
    public final /* synthetic */ vfb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ qmb d;

    public hmb(qmb qmbVar, vfb vfbVar, ArrayList arrayList, Context context) {
        this.d = qmbVar;
        this.a = vfbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        qmb qmbVar = this.d;
        if (qmbVar.K == i && qmbVar.J == j) {
            return;
        }
        qmbVar.J = j;
        qmbVar.K = i;
    }

    public final void b(boolean z) {
        qmb qmbVar = this.d;
        e eVar = qmbVar.f;
        if (qmbVar.b) {
            if (qmbVar.c) {
                return;
            }
            if (z) {
                bm.X2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = qmbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            qmbVar.n.updateViewLayout(qmbVar.s, layoutParams);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        long j2;
        pmb pmbVar;
        qmb qmbVar = this.d;
        ArrayList arrayList = qmbVar.M0;
        if (qmbVar.H0 || qmbVar.V < 0.9f) {
            rg6 rg6Var = qmbVar.E0;
            if (rg6Var != null) {
                rg6Var.e(0L, null);
            }
            qg6 qg6Var = qmbVar.B0;
            if (qg6Var != null) {
                if (qg6Var.n) {
                    qg6Var.d();
                } else {
                    qg6Var.h();
                }
                qmbVar.B0 = null;
            }
            cg4.b("StoryViewer requestPlayer ignored, because closed: " + qmbVar.H0 + ", " + qmbVar.V);
            k40Var.a = false;
            k40Var.c = null;
            k40Var.b = null;
            return;
        }
        Uri uri2 = qmbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (pmbVar = qmbVar.A0) == null) {
            qmbVar.F0 = uri;
            rg6 rg6Var2 = qmbVar.E0;
            if (rg6Var2 != null) {
                rg6Var2.e(0L, null);
            }
            qg6 qg6Var2 = qmbVar.B0;
            if (qg6Var2 != null) {
                if (qg6Var2.n) {
                    qg6Var2.d();
                } else {
                    qg6Var2.h();
                }
                qmbVar.B0 = null;
            }
            pmb pmbVar2 = qmbVar.A0;
            if (pmbVar2 != null) {
                pmbVar2.release(null);
                qmbVar.A0 = null;
            }
            k40 k40Var2 = qmbVar.G0;
            if (k40Var2 != null) {
                k40Var2.c = null;
                k40Var2.b = null;
                k40Var2.a = false;
                k40Var2.e = null;
                k40Var2.f = null;
                k40Var2.d = null;
                k40Var2.m();
                qmbVar.G0 = null;
            }
            if (uri != null) {
                qmbVar.G0 = k40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((pmb) arrayList.get(i)).uri.equals(uri)) {
                        qmbVar.A0 = (pmb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                pmb pmbVar3 = qmbVar.A0;
                if (pmbVar3 == null) {
                    pmbVar3 = new pmb(qmbVar, qmbVar.D0, qmbVar.C0);
                    qmbVar.A0 = pmbVar3;
                    pmbVar3.document = document;
                }
                pmbVar3.uri = uri;
                pmbVar3.setSpeed(qmb.B1);
                k40 k40Var3 = qmbVar.G0;
                pmb pmbVar4 = qmbVar.A0;
                k40Var3.c = pmbVar4;
                k40Var3.a = false;
                k40Var3.e = qmbVar.z0;
                k40Var3.f = qmbVar.C0;
                k40Var3.d = qmbVar.D0;
                k40Var3.b = null;
                TLRPC.Document document2 = pmbVar4.document;
                if (document2 != null) {
                    ih4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = ih4.I;
                }
                xf4.H(qmbVar.h).i(3, qmbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = qmbVar.t1;
                    if (j3 != 0) {
                        qmbVar.G0.a = true;
                        j2 = j3;
                        cg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((pmb) qmbVar.G0.c).start(false, qmbVar.A(), uri, j2, qmb.D1, qmb.B1);
                        qmbVar.G0.m();
                    }
                }
                j2 = j;
                cg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((pmb) qmbVar.G0.c).start(false, qmbVar.A(), uri, j2, qmb.D1, qmb.B1);
                qmbVar.G0.m();
            } else {
                cg4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            qmbVar.G0 = k40Var;
            k40Var.c = pmbVar;
            k40Var.b = null;
            pmbVar.setSpeed(qmb.B1);
            k40 k40Var4 = qmbVar.G0;
            k40Var4.a = qmbVar.A0.firstFrameRendered;
            k40Var4.e = qmbVar.z0;
            k40Var4.f = qmbVar.C0;
            k40Var4.d = qmbVar.D0;
            cg4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        qmbVar.t1 = 0L;
        qmbVar.U();
    }

    public final void d(float f) {
        qmb qmbVar = this.d;
        if (qmbVar.s0 != f) {
            qmbVar.s0 = f;
            qmbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        pmb pmbVar;
        qmb qmbVar = this.d;
        if (!qmbVar.f1 && z && qmbVar.l0) {
            qmbVar.l0 = false;
            k40 k40Var = qmbVar.G0;
            if (k40Var != null && (pmbVar = (pmb) k40Var.c) != null) {
                pmbVar.setSeeking(false);
            }
            ff8 w = qmbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        qmbVar.f1 = z;
        qmbVar.U();
    }

    public final void g(boolean z) {
        qmb qmbVar = this.d;
        qmbVar.X0 = z;
        qmbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        qmb qmbVar = this.d;
        rg6 rg6Var = qmbVar.E0;
        if (rg6Var != null) {
            rg6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = qmbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        imb imbVar = qmbVar.C0;
        if (imbVar != null) {
            imbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        qmb qmbVar = this.d;
        vfb vfbVar = this.a;
        if (vfbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(qmbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                qmbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (qmbVar.o0.E(true)) {
                qmbVar.o0.H0 = new jy8((Object) this, (Object) arrayList, indexOf, (byte) 25);
                return;
            } else {
                qmbVar.o(false);
                return;
            }
        }
        if (qmbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(qmbVar.o0.y0);
        int indexOf2 = qmbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(qmbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            qmbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (qmbVar.o0.E(true)) {
            qmbVar.o0.H0 = new kza((Object) this, (Object) vfbVar, (Object) arrayList2, (byte) 28);
        } else {
            qmbVar.o(false);
        }
    }
}
