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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class evb implements fm8 {
    public final /* synthetic */ nob a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ nvb d;

    public evb(nvb nvbVar, nob nobVar, ArrayList arrayList, Context context) {
        this.d = nvbVar;
        this.a = nobVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        nvb nvbVar = this.d;
        if (nvbVar.N == i && nvbVar.M == j) {
            return;
        }
        nvbVar.M = j;
        nvbVar.N = i;
    }

    public final void b(boolean z) {
        nvb nvbVar = this.d;
        e eVar = nvbVar.f;
        if (nvbVar.b) {
            if (nvbVar.c) {
                return;
            }
            if (z) {
                cn.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = nvbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            nvbVar.n.updateViewLayout(nvbVar.s, layoutParams);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, u50 u50Var) {
        long j2;
        mvb mvbVar;
        nvb nvbVar = this.d;
        ArrayList arrayList = nvbVar.P0;
        if (nvbVar.K0 || nvbVar.Y < 0.9f) {
            dn6 dn6Var = nvbVar.H0;
            if (dn6Var != null) {
                dn6Var.e(0L, null);
            }
            cn6 cn6Var = nvbVar.E0;
            if (cn6Var != null) {
                if (cn6Var.n) {
                    cn6Var.d();
                } else {
                    cn6Var.h();
                }
                nvbVar.E0 = null;
            }
            rk4.b("StoryViewer requestPlayer ignored, because closed: " + nvbVar.K0 + ", " + nvbVar.Y);
            u50Var.a = false;
            u50Var.c = null;
            u50Var.b = null;
            return;
        }
        Uri uri2 = nvbVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (mvbVar = nvbVar.D0) == null) {
            nvbVar.I0 = uri;
            dn6 dn6Var2 = nvbVar.H0;
            if (dn6Var2 != null) {
                dn6Var2.e(0L, null);
            }
            cn6 cn6Var2 = nvbVar.E0;
            if (cn6Var2 != null) {
                if (cn6Var2.n) {
                    cn6Var2.d();
                } else {
                    cn6Var2.h();
                }
                nvbVar.E0 = null;
            }
            mvb mvbVar2 = nvbVar.D0;
            if (mvbVar2 != null) {
                mvbVar2.release(null);
                nvbVar.D0 = null;
            }
            u50 u50Var2 = nvbVar.J0;
            if (u50Var2 != null) {
                u50Var2.c = null;
                u50Var2.b = null;
                u50Var2.a = false;
                u50Var2.e = null;
                u50Var2.f = null;
                u50Var2.d = null;
                u50Var2.m();
                nvbVar.J0 = null;
            }
            if (uri != null) {
                nvbVar.J0 = u50Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((mvb) arrayList.get(i)).uri.equals(uri)) {
                        nvbVar.D0 = (mvb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                mvb mvbVar3 = nvbVar.D0;
                if (mvbVar3 == null) {
                    mvbVar3 = new mvb(nvbVar, nvbVar.G0, nvbVar.F0);
                    nvbVar.D0 = mvbVar3;
                    mvbVar3.document = document;
                }
                mvbVar3.uri = uri;
                mvbVar3.setSpeed(nvb.E1);
                u50 u50Var3 = nvbVar.J0;
                mvb mvbVar4 = nvbVar.D0;
                u50Var3.c = mvbVar4;
                u50Var3.a = false;
                u50Var3.e = nvbVar.C0;
                u50Var3.f = nvbVar.F0;
                u50Var3.d = nvbVar.G0;
                u50Var3.b = null;
                TLRPC.Document document2 = mvbVar4.document;
                if (document2 != null) {
                    zl4.M.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = zl4.L;
                }
                mk4.I(nvbVar.h).i(3, nvbVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = nvbVar.w1;
                    if (j3 != 0) {
                        nvbVar.J0.a = true;
                        j2 = j3;
                        rk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((mvb) nvbVar.J0.c).start(false, nvbVar.A(), uri, j2, nvb.G1, nvb.E1);
                        nvbVar.J0.m();
                    }
                }
                j2 = j;
                rk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((mvb) nvbVar.J0.c).start(false, nvbVar.A(), uri, j2, nvb.G1, nvb.E1);
                nvbVar.J0.m();
            } else {
                rk4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            nvbVar.J0 = u50Var;
            u50Var.c = mvbVar;
            u50Var.b = null;
            mvbVar.setSpeed(nvb.E1);
            u50 u50Var4 = nvbVar.J0;
            u50Var4.a = nvbVar.D0.firstFrameRendered;
            u50Var4.e = nvbVar.C0;
            u50Var4.f = nvbVar.F0;
            u50Var4.d = nvbVar.G0;
            rk4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        nvbVar.w1 = 0L;
        nvbVar.U();
    }

    public final void d(float f) {
        nvb nvbVar = this.d;
        if (nvbVar.v0 != f) {
            nvbVar.v0 = f;
            nvbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        mvb mvbVar;
        nvb nvbVar = this.d;
        if (!nvbVar.i1 && z && nvbVar.o0) {
            nvbVar.o0 = false;
            u50 u50Var = nvbVar.J0;
            if (u50Var != null && (mvbVar = (mvb) u50Var.c) != null) {
                mvbVar.setSeeking(false);
            }
            jm8 w = nvbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        nvbVar.i1 = z;
        nvbVar.U();
    }

    public final void g(boolean z) {
        nvb nvbVar = this.d;
        nvbVar.a1 = z;
        nvbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        nvb nvbVar = this.d;
        dn6 dn6Var = nvbVar.H0;
        if (dn6Var != null) {
            dn6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = nvbVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        fvb fvbVar = nvbVar.F0;
        if (fvbVar != null) {
            fvbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        nvb nvbVar = this.d;
        nob nobVar = this.a;
        if (nobVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(nvbVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                nvbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (nvbVar.r0.E(true)) {
                nvbVar.r0.K0 = new v79((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                nvbVar.o(false);
                return;
            }
        }
        if (nvbVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(nvbVar.r0.B0);
        int indexOf2 = nvbVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(nvbVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            nvbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (nvbVar.r0.E(true)) {
            nvbVar.r0.K0 = new gob(this, nobVar, arrayList2, (byte) 7);
        } else {
            nvbVar.o(false);
        }
    }
}
