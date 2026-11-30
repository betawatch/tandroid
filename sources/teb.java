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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class teb implements i88 {
    public final /* synthetic */ l8b a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ cfb d;

    public teb(cfb cfbVar, l8b l8bVar, ArrayList arrayList, Context context) {
        this.d = cfbVar;
        this.a = l8bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        cfb cfbVar = this.d;
        if (cfbVar.K == i && cfbVar.J == j) {
            return;
        }
        cfbVar.J = j;
        cfbVar.K = i;
    }

    public final void b(boolean z) {
        cfb cfbVar = this.d;
        e eVar = cfbVar.f;
        if (cfbVar.b) {
            if (cfbVar.c) {
                return;
            }
            if (z) {
                gl.V2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = cfbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            cfbVar.n.updateViewLayout(cfbVar.s, layoutParams);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, c30 c30Var) {
        long j2;
        bfb bfbVar;
        cfb cfbVar = this.d;
        ArrayList arrayList = cfbVar.M0;
        if (cfbVar.H0 || cfbVar.V < 0.9f) {
            bb6 bb6Var = cfbVar.E0;
            if (bb6Var != null) {
                bb6Var.e(0L, null);
            }
            ab6 ab6Var = cfbVar.B0;
            if (ab6Var != null) {
                if (ab6Var.n) {
                    ab6Var.d();
                } else {
                    ab6Var.h();
                }
                cfbVar.B0 = null;
            }
            yc4.b("StoryViewer requestPlayer ignored, because closed: " + cfbVar.H0 + ", " + cfbVar.V);
            c30Var.a = false;
            c30Var.c = null;
            c30Var.b = null;
            return;
        }
        Uri uri2 = cfbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (bfbVar = cfbVar.A0) == null) {
            cfbVar.F0 = uri;
            bb6 bb6Var2 = cfbVar.E0;
            if (bb6Var2 != null) {
                bb6Var2.e(0L, null);
            }
            ab6 ab6Var2 = cfbVar.B0;
            if (ab6Var2 != null) {
                if (ab6Var2.n) {
                    ab6Var2.d();
                } else {
                    ab6Var2.h();
                }
                cfbVar.B0 = null;
            }
            bfb bfbVar2 = cfbVar.A0;
            if (bfbVar2 != null) {
                bfbVar2.release(null);
                cfbVar.A0 = null;
            }
            c30 c30Var2 = cfbVar.G0;
            if (c30Var2 != null) {
                c30Var2.c = null;
                c30Var2.b = null;
                c30Var2.a = false;
                c30Var2.e = null;
                c30Var2.f = null;
                c30Var2.d = null;
                c30Var2.m();
                cfbVar.G0 = null;
            }
            if (uri != null) {
                cfbVar.G0 = c30Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((bfb) arrayList.get(i)).uri.equals(uri)) {
                        cfbVar.A0 = (bfb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                bfb bfbVar3 = cfbVar.A0;
                if (bfbVar3 == null) {
                    bfbVar3 = new bfb(cfbVar, cfbVar.D0, cfbVar.C0);
                    cfbVar.A0 = bfbVar3;
                    bfbVar3.document = document;
                }
                bfbVar3.uri = uri;
                bfbVar3.setSpeed(cfb.B1);
                c30 c30Var3 = cfbVar.G0;
                bfb bfbVar4 = cfbVar.A0;
                c30Var3.c = bfbVar4;
                c30Var3.a = false;
                c30Var3.e = cfbVar.z0;
                c30Var3.f = cfbVar.C0;
                c30Var3.d = cfbVar.D0;
                c30Var3.b = null;
                TLRPC.Document document2 = bfbVar4.document;
                if (document2 != null) {
                    de4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = de4.I;
                }
                tc4.H(cfbVar.h).i(3, cfbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = cfbVar.t1;
                    if (j3 != 0) {
                        cfbVar.G0.a = true;
                        j2 = j3;
                        yc4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((bfb) cfbVar.G0.c).start(false, cfbVar.A(), uri, j2, cfb.D1, cfb.B1);
                        cfbVar.G0.m();
                    }
                }
                j2 = j;
                yc4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((bfb) cfbVar.G0.c).start(false, cfbVar.A(), uri, j2, cfb.D1, cfb.B1);
                cfbVar.G0.m();
            } else {
                yc4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            cfbVar.G0 = c30Var;
            c30Var.c = bfbVar;
            c30Var.b = null;
            bfbVar.setSpeed(cfb.B1);
            c30 c30Var4 = cfbVar.G0;
            c30Var4.a = cfbVar.A0.firstFrameRendered;
            c30Var4.e = cfbVar.z0;
            c30Var4.f = cfbVar.C0;
            c30Var4.d = cfbVar.D0;
            yc4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        cfbVar.t1 = 0L;
        cfbVar.U();
    }

    public final void d(float f) {
        cfb cfbVar = this.d;
        if (cfbVar.s0 != f) {
            cfbVar.s0 = f;
            cfbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        bfb bfbVar;
        cfb cfbVar = this.d;
        if (!cfbVar.f1 && z && cfbVar.l0) {
            cfbVar.l0 = false;
            c30 c30Var = cfbVar.G0;
            if (c30Var != null && (bfbVar = (bfb) c30Var.c) != null) {
                bfbVar.setSeeking(false);
            }
            m88 w = cfbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        cfbVar.f1 = z;
        cfbVar.U();
    }

    public final void g(boolean z) {
        cfb cfbVar = this.d;
        cfbVar.X0 = z;
        cfbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        cfb cfbVar = this.d;
        bb6 bb6Var = cfbVar.E0;
        if (bb6Var != null) {
            bb6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = cfbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        ueb uebVar = cfbVar.C0;
        if (uebVar != null) {
            uebVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        cfb cfbVar = this.d;
        l8b l8bVar = this.a;
        if (l8bVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(cfbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                cfbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (cfbVar.o0.E(true)) {
                cfbVar.o0.H0 = new i59((Object) this, (Object) arrayList, indexOf, (byte) 21);
                return;
            } else {
                cfbVar.o(false);
                return;
            }
        }
        if (cfbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(cfbVar.o0.y0);
        int indexOf2 = cfbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(cfbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            cfbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (cfbVar.o0.E(true)) {
            cfbVar.o0.H0 = new dva((Object) this, (Object) l8bVar, (Object) arrayList2, (byte) 23);
        } else {
            cfbVar.o(false);
        }
    }
}
