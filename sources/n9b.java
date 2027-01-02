// default package

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.WindowManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n9b implements b98 {
    public final /* synthetic */ g3b a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ v9b d;

    public n9b(v9b v9bVar, g3b g3bVar, ArrayList arrayList, Context context) {
        this.d = v9bVar;
        this.a = g3bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        v9b v9bVar = this.d;
        if (v9bVar.N == i && v9bVar.M == j) {
            return;
        }
        v9bVar.M = j;
        v9bVar.N = i;
    }

    public final void b(boolean z) {
        v9b v9bVar = this.d;
        e eVar = v9bVar.f;
        if (v9bVar.b) {
            if (v9bVar.c) {
                return;
            }
            if (z) {
                pm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = v9bVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            v9bVar.n.updateViewLayout(v9bVar.s, layoutParams);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void c(dsb dsbVar, Uri uri, long j, x40 x40Var) {
        long j2;
        u9b u9bVar;
        v9b v9bVar = this.d;
        ArrayList arrayList = v9bVar.P0;
        if (v9bVar.K0 || v9bVar.Y < 0.9f) {
            hb6 hb6Var = v9bVar.H0;
            if (hb6Var != null) {
                hb6Var.e(0L, null);
            }
            gb6 gb6Var = v9bVar.E0;
            if (gb6Var != null) {
                if (gb6Var.n) {
                    gb6Var.d();
                } else {
                    gb6Var.h();
                }
                v9bVar.E0 = null;
            }
            xc4.b("StoryViewer requestPlayer ignored, because closed: " + v9bVar.K0 + ", " + v9bVar.Y);
            x40Var.a = false;
            x40Var.c = null;
            x40Var.b = null;
            return;
        }
        Uri uri2 = v9bVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (u9bVar = v9bVar.D0) == null) {
            v9bVar.I0 = uri;
            hb6 hb6Var2 = v9bVar.H0;
            if (hb6Var2 != null) {
                hb6Var2.e(0L, null);
            }
            gb6 gb6Var2 = v9bVar.E0;
            if (gb6Var2 != null) {
                if (gb6Var2.n) {
                    gb6Var2.d();
                } else {
                    gb6Var2.h();
                }
                v9bVar.E0 = null;
            }
            u9b u9bVar2 = v9bVar.D0;
            if (u9bVar2 != null) {
                u9bVar2.release(null);
                v9bVar.D0 = null;
            }
            x40 x40Var2 = v9bVar.J0;
            if (x40Var2 != null) {
                x40Var2.c = null;
                x40Var2.b = null;
                x40Var2.a = false;
                x40Var2.e = null;
                x40Var2.f = null;
                x40Var2.d = null;
                x40Var2.m();
                v9bVar.J0 = null;
            }
            if (uri != null) {
                v9bVar.J0 = x40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((u9b) arrayList.get(i)).uri.equals(uri)) {
                        v9bVar.D0 = (u9b) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                u9b u9bVar3 = v9bVar.D0;
                if (u9bVar3 == null) {
                    u9bVar3 = new u9b(v9bVar, v9bVar.G0, v9bVar.F0);
                    v9bVar.D0 = u9bVar3;
                    u9bVar3.document = dsbVar;
                }
                u9bVar3.uri = uri;
                u9bVar3.setSpeed(v9b.E1);
                x40 x40Var3 = v9bVar.J0;
                u9b u9bVar4 = v9bVar.D0;
                x40Var3.c = u9bVar4;
                x40Var3.a = false;
                x40Var3.e = v9bVar.C0;
                x40Var3.f = v9bVar.F0;
                x40Var3.d = v9bVar.G0;
                x40Var3.b = null;
                dsb dsbVar2 = u9bVar4.document;
                if (dsbVar2 != null) {
                    fe4.M.put(Long.valueOf(dsbVar2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = fe4.L;
                }
                sc4.I(v9bVar.h).i(3, v9bVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = v9bVar.w1;
                    if (j3 != 0) {
                        v9bVar.J0.a = true;
                        j2 = j3;
                        xc4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((u9b) v9bVar.J0.c).start(false, v9bVar.A(), uri, j2, v9b.G1, v9b.E1);
                        v9bVar.J0.m();
                    }
                }
                j2 = j;
                xc4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((u9b) v9bVar.J0.c).start(false, v9bVar.A(), uri, j2, v9b.G1, v9b.E1);
                v9bVar.J0.m();
            } else {
                xc4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            v9bVar.J0 = x40Var;
            x40Var.c = u9bVar;
            x40Var.b = null;
            u9bVar.setSpeed(v9b.E1);
            x40 x40Var4 = v9bVar.J0;
            x40Var4.a = v9bVar.D0.firstFrameRendered;
            x40Var4.e = v9bVar.C0;
            x40Var4.f = v9bVar.F0;
            x40Var4.d = v9bVar.G0;
            xc4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        v9bVar.w1 = 0L;
        v9bVar.U();
    }

    public final void d(float f) {
        v9b v9bVar = this.d;
        if (v9bVar.v0 != f) {
            v9bVar.v0 = f;
            v9bVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        u9b u9bVar;
        v9b v9bVar = this.d;
        if (!v9bVar.i1 && z && v9bVar.o0) {
            v9bVar.o0 = false;
            x40 x40Var = v9bVar.J0;
            if (x40Var != null && (u9bVar = (u9b) x40Var.c) != null) {
                u9bVar.setSeeking(false);
            }
            f98 x = v9bVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        v9bVar.i1 = z;
        v9bVar.U();
    }

    public final void g(boolean z) {
        v9b v9bVar = this.d;
        v9bVar.a1 = z;
        v9bVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        v9b v9bVar = this.d;
        hb6 hb6Var = v9bVar.H0;
        if (hb6Var != null) {
            hb6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = v9bVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        js5 js5Var = v9bVar.F0;
        if (js5Var != null) {
            js5Var.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        v9b v9bVar = this.d;
        g3b g3bVar = this.a;
        if (g3bVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(v9bVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                v9bVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (v9bVar.r0.E(true)) {
                v9bVar.r0.K0 = new ft8((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                v9bVar.o(false);
                return;
            }
        }
        if (v9bVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(v9bVar.r0.B0);
        int indexOf2 = v9bVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(v9bVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            v9bVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (v9bVar.r0.E(true)) {
            v9bVar.r0.K0 = new r2b((Object) this, (Object) g3bVar, (Object) arrayList2, (byte) 9);
        } else {
            v9bVar.o(false);
        }
    }
}
