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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cwb implements fn8 {
    public final /* synthetic */ mpb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ lwb d;

    public cwb(lwb lwbVar, mpb mpbVar, ArrayList arrayList, Context context) {
        this.d = lwbVar;
        this.a = mpbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        lwb lwbVar = this.d;
        if (lwbVar.N == i && lwbVar.M == j) {
            return;
        }
        lwbVar.M = j;
        lwbVar.N = i;
    }

    public final void b(boolean z) {
        lwb lwbVar = this.d;
        e eVar = lwbVar.f;
        if (lwbVar.b) {
            if (lwbVar.c) {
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
        WindowManager.LayoutParams layoutParams = lwbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            lwbVar.n.updateViewLayout(lwbVar.s, layoutParams);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, u50 u50Var) {
        long j2;
        kwb kwbVar;
        lwb lwbVar = this.d;
        ArrayList arrayList = lwbVar.P0;
        if (lwbVar.K0 || lwbVar.Y < 0.9f) {
            gn6 gn6Var = lwbVar.H0;
            if (gn6Var != null) {
                gn6Var.e(0L, null);
            }
            fn6 fn6Var = lwbVar.E0;
            if (fn6Var != null) {
                if (fn6Var.n) {
                    fn6Var.d();
                } else {
                    fn6Var.h();
                }
                lwbVar.E0 = null;
            }
            tk4.b("StoryViewer requestPlayer ignored, because closed: " + lwbVar.K0 + ", " + lwbVar.Y);
            u50Var.a = false;
            u50Var.c = null;
            u50Var.b = null;
            return;
        }
        Uri uri2 = lwbVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (kwbVar = lwbVar.D0) == null) {
            lwbVar.I0 = uri;
            gn6 gn6Var2 = lwbVar.H0;
            if (gn6Var2 != null) {
                gn6Var2.e(0L, null);
            }
            fn6 fn6Var2 = lwbVar.E0;
            if (fn6Var2 != null) {
                if (fn6Var2.n) {
                    fn6Var2.d();
                } else {
                    fn6Var2.h();
                }
                lwbVar.E0 = null;
            }
            kwb kwbVar2 = lwbVar.D0;
            if (kwbVar2 != null) {
                kwbVar2.release(null);
                lwbVar.D0 = null;
            }
            u50 u50Var2 = lwbVar.J0;
            if (u50Var2 != null) {
                u50Var2.c = null;
                u50Var2.b = null;
                u50Var2.a = false;
                u50Var2.e = null;
                u50Var2.f = null;
                u50Var2.d = null;
                u50Var2.m();
                lwbVar.J0 = null;
            }
            if (uri != null) {
                lwbVar.J0 = u50Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((kwb) arrayList.get(i)).uri.equals(uri)) {
                        lwbVar.D0 = (kwb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                kwb kwbVar3 = lwbVar.D0;
                if (kwbVar3 == null) {
                    kwbVar3 = new kwb(lwbVar, lwbVar.G0, lwbVar.F0);
                    lwbVar.D0 = kwbVar3;
                    kwbVar3.document = document;
                }
                kwbVar3.uri = uri;
                kwbVar3.setSpeed(lwb.E1);
                u50 u50Var3 = lwbVar.J0;
                kwb kwbVar4 = lwbVar.D0;
                u50Var3.c = kwbVar4;
                u50Var3.a = false;
                u50Var3.e = lwbVar.C0;
                u50Var3.f = lwbVar.F0;
                u50Var3.d = lwbVar.G0;
                u50Var3.b = null;
                TLRPC.Document document2 = kwbVar4.document;
                if (document2 != null) {
                    bm4.M.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = bm4.L;
                }
                ok4.I(lwbVar.h).i(3, lwbVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = lwbVar.w1;
                    if (j3 != 0) {
                        lwbVar.J0.a = true;
                        j2 = j3;
                        tk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((kwb) lwbVar.J0.c).start(false, lwbVar.A(), uri, j2, lwb.G1, lwb.E1);
                        lwbVar.J0.m();
                    }
                }
                j2 = j;
                tk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((kwb) lwbVar.J0.c).start(false, lwbVar.A(), uri, j2, lwb.G1, lwb.E1);
                lwbVar.J0.m();
            } else {
                tk4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            lwbVar.J0 = u50Var;
            u50Var.c = kwbVar;
            u50Var.b = null;
            kwbVar.setSpeed(lwb.E1);
            u50 u50Var4 = lwbVar.J0;
            u50Var4.a = lwbVar.D0.firstFrameRendered;
            u50Var4.e = lwbVar.C0;
            u50Var4.f = lwbVar.F0;
            u50Var4.d = lwbVar.G0;
            tk4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        lwbVar.w1 = 0L;
        lwbVar.U();
    }

    public final void d(float f) {
        lwb lwbVar = this.d;
        if (lwbVar.v0 != f) {
            lwbVar.v0 = f;
            lwbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        kwb kwbVar;
        lwb lwbVar = this.d;
        if (!lwbVar.i1 && z && lwbVar.o0) {
            lwbVar.o0 = false;
            u50 u50Var = lwbVar.J0;
            if (u50Var != null && (kwbVar = (kwb) u50Var.c) != null) {
                kwbVar.setSeeking(false);
            }
            jn8 w = lwbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        lwbVar.i1 = z;
        lwbVar.U();
    }

    public final void g(boolean z) {
        lwb lwbVar = this.d;
        lwbVar.a1 = z;
        lwbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        lwb lwbVar = this.d;
        gn6 gn6Var = lwbVar.H0;
        if (gn6Var != null) {
            gn6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = lwbVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        dwb dwbVar = lwbVar.F0;
        if (dwbVar != null) {
            dwbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        lwb lwbVar = this.d;
        mpb mpbVar = this.a;
        if (mpbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(lwbVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                lwbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (lwbVar.r0.E(true)) {
                lwbVar.r0.K0 = new s89((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                lwbVar.o(false);
                return;
            }
        }
        if (lwbVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(lwbVar.r0.B0);
        int indexOf2 = lwbVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(lwbVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            lwbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (lwbVar.r0.E(true)) {
            lwbVar.r0.K0 = new fpb((Object) this, (Object) mpbVar, (Object) arrayList2, (byte) 8);
        } else {
            lwbVar.o(false);
        }
    }
}
