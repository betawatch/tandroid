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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ujb implements zc8 {
    public final /* synthetic */ odb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ dkb d;

    public ujb(dkb dkbVar, odb odbVar, ArrayList arrayList, Context context) {
        this.d = dkbVar;
        this.a = odbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        dkb dkbVar = this.d;
        if (dkbVar.K == i && dkbVar.J == j) {
            return;
        }
        dkbVar.J = j;
        dkbVar.K = i;
    }

    public final void b(boolean z) {
        dkb dkbVar = this.d;
        e eVar = dkbVar.f;
        if (dkbVar.b) {
            if (dkbVar.c) {
                return;
            }
            if (z) {
                ul.W2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                ul.X2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = dkbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            dkbVar.n.updateViewLayout(dkbVar.s, layoutParams);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, f40 f40Var) {
        long j2;
        ckb ckbVar;
        dkb dkbVar = this.d;
        ArrayList arrayList = dkbVar.M0;
        if (dkbVar.H0 || dkbVar.V < 0.9f) {
            oe6 oe6Var = dkbVar.E0;
            if (oe6Var != null) {
                oe6Var.e(0L, null);
            }
            ne6 ne6Var = dkbVar.B0;
            if (ne6Var != null) {
                if (ne6Var.n) {
                    ne6Var.d();
                } else {
                    ne6Var.h();
                }
                dkbVar.B0 = null;
            }
            if4.b("StoryViewer requestPlayer ignored, because closed: " + dkbVar.H0 + ", " + dkbVar.V);
            f40Var.a = false;
            f40Var.c = null;
            f40Var.b = null;
            return;
        }
        Uri uri2 = dkbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (ckbVar = dkbVar.A0) == null) {
            dkbVar.F0 = uri;
            oe6 oe6Var2 = dkbVar.E0;
            if (oe6Var2 != null) {
                oe6Var2.e(0L, null);
            }
            ne6 ne6Var2 = dkbVar.B0;
            if (ne6Var2 != null) {
                if (ne6Var2.n) {
                    ne6Var2.d();
                } else {
                    ne6Var2.h();
                }
                dkbVar.B0 = null;
            }
            ckb ckbVar2 = dkbVar.A0;
            if (ckbVar2 != null) {
                ckbVar2.release(null);
                dkbVar.A0 = null;
            }
            f40 f40Var2 = dkbVar.G0;
            if (f40Var2 != null) {
                f40Var2.c = null;
                f40Var2.b = null;
                f40Var2.a = false;
                f40Var2.e = null;
                f40Var2.f = null;
                f40Var2.d = null;
                f40Var2.m();
                dkbVar.G0 = null;
            }
            if (uri != null) {
                dkbVar.G0 = f40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((ckb) arrayList.get(i)).uri.equals(uri)) {
                        dkbVar.A0 = (ckb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                ckb ckbVar3 = dkbVar.A0;
                if (ckbVar3 == null) {
                    ckbVar3 = new ckb(dkbVar, dkbVar.D0, dkbVar.C0);
                    dkbVar.A0 = ckbVar3;
                    ckbVar3.document = document;
                }
                ckbVar3.uri = uri;
                ckbVar3.setSpeed(dkb.B1);
                f40 f40Var3 = dkbVar.G0;
                ckb ckbVar4 = dkbVar.A0;
                f40Var3.c = ckbVar4;
                f40Var3.a = false;
                f40Var3.e = dkbVar.z0;
                f40Var3.f = dkbVar.C0;
                f40Var3.d = dkbVar.D0;
                f40Var3.b = null;
                TLRPC.Document document2 = ckbVar4.document;
                if (document2 != null) {
                    og4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = og4.I;
                }
                df4.H(dkbVar.h).i(3, dkbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = dkbVar.t1;
                    if (j3 != 0) {
                        dkbVar.G0.a = true;
                        j2 = j3;
                        if4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((ckb) dkbVar.G0.c).start(false, dkbVar.A(), uri, j2, dkb.D1, dkb.B1);
                        dkbVar.G0.m();
                    }
                }
                j2 = j;
                if4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((ckb) dkbVar.G0.c).start(false, dkbVar.A(), uri, j2, dkb.D1, dkb.B1);
                dkbVar.G0.m();
            } else {
                if4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            dkbVar.G0 = f40Var;
            f40Var.c = ckbVar;
            f40Var.b = null;
            ckbVar.setSpeed(dkb.B1);
            f40 f40Var4 = dkbVar.G0;
            f40Var4.a = dkbVar.A0.firstFrameRendered;
            f40Var4.e = dkbVar.z0;
            f40Var4.f = dkbVar.C0;
            f40Var4.d = dkbVar.D0;
            if4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        dkbVar.t1 = 0L;
        dkbVar.U();
    }

    public final void d(float f) {
        dkb dkbVar = this.d;
        if (dkbVar.s0 != f) {
            dkbVar.s0 = f;
            dkbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        ckb ckbVar;
        dkb dkbVar = this.d;
        if (!dkbVar.f1 && z && dkbVar.l0) {
            dkbVar.l0 = false;
            f40 f40Var = dkbVar.G0;
            if (f40Var != null && (ckbVar = (ckb) f40Var.c) != null) {
                ckbVar.setSeeking(false);
            }
            dd8 w = dkbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        dkbVar.f1 = z;
        dkbVar.U();
    }

    public final void g(boolean z) {
        dkb dkbVar = this.d;
        dkbVar.X0 = z;
        dkbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        dkb dkbVar = this.d;
        oe6 oe6Var = dkbVar.E0;
        if (oe6Var != null) {
            oe6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = dkbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        vjb vjbVar = dkbVar.C0;
        if (vjbVar != null) {
            vjbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        dkb dkbVar = this.d;
        odb odbVar = this.a;
        if (odbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(dkbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                dkbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (dkbVar.o0.E(true)) {
                dkbVar.o0.H0 = new j69((Object) this, (Object) arrayList, indexOf, (byte) 22);
                return;
            } else {
                dkbVar.o(false);
                return;
            }
        }
        if (dkbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(dkbVar.o0.y0);
        int indexOf2 = dkbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(dkbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            dkbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (dkbVar.o0.E(true)) {
            dkbVar.o0.H0 = new vza((Object) this, (Object) odbVar, (Object) arrayList2, (byte) 25);
        } else {
            dkbVar.o(false);
        }
    }
}
