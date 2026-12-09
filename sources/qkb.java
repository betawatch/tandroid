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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qkb implements ee8 {
    public final /* synthetic */ keb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ zkb d;

    public qkb(zkb zkbVar, keb kebVar, ArrayList arrayList, Context context) {
        this.d = zkbVar;
        this.a = kebVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        zkb zkbVar = this.d;
        if (zkbVar.K == i && zkbVar.J == j) {
            return;
        }
        zkbVar.J = j;
        zkbVar.K = i;
    }

    public final void b(boolean z) {
        zkb zkbVar = this.d;
        e eVar = zkbVar.f;
        if (zkbVar.b) {
            if (zkbVar.c) {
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
        WindowManager.LayoutParams layoutParams = zkbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            zkbVar.n.updateViewLayout(zkbVar.s, layoutParams);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        long j2;
        ykb ykbVar;
        zkb zkbVar = this.d;
        ArrayList arrayList = zkbVar.M0;
        if (zkbVar.H0 || zkbVar.V < 0.9f) {
            tf6 tf6Var = zkbVar.E0;
            if (tf6Var != null) {
                tf6Var.e(0L, null);
            }
            sf6 sf6Var = zkbVar.B0;
            if (sf6Var != null) {
                if (sf6Var.n) {
                    sf6Var.d();
                } else {
                    sf6Var.h();
                }
                zkbVar.B0 = null;
            }
            mf4.b("StoryViewer requestPlayer ignored, because closed: " + zkbVar.H0 + ", " + zkbVar.V);
            k40Var.a = false;
            k40Var.c = null;
            k40Var.b = null;
            return;
        }
        Uri uri2 = zkbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (ykbVar = zkbVar.A0) == null) {
            zkbVar.F0 = uri;
            tf6 tf6Var2 = zkbVar.E0;
            if (tf6Var2 != null) {
                tf6Var2.e(0L, null);
            }
            sf6 sf6Var2 = zkbVar.B0;
            if (sf6Var2 != null) {
                if (sf6Var2.n) {
                    sf6Var2.d();
                } else {
                    sf6Var2.h();
                }
                zkbVar.B0 = null;
            }
            ykb ykbVar2 = zkbVar.A0;
            if (ykbVar2 != null) {
                ykbVar2.release(null);
                zkbVar.A0 = null;
            }
            k40 k40Var2 = zkbVar.G0;
            if (k40Var2 != null) {
                k40Var2.c = null;
                k40Var2.b = null;
                k40Var2.a = false;
                k40Var2.e = null;
                k40Var2.f = null;
                k40Var2.d = null;
                k40Var2.m();
                zkbVar.G0 = null;
            }
            if (uri != null) {
                zkbVar.G0 = k40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((ykb) arrayList.get(i)).uri.equals(uri)) {
                        zkbVar.A0 = (ykb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                ykb ykbVar3 = zkbVar.A0;
                if (ykbVar3 == null) {
                    ykbVar3 = new ykb(zkbVar, zkbVar.D0, zkbVar.C0);
                    zkbVar.A0 = ykbVar3;
                    ykbVar3.document = document;
                }
                ykbVar3.uri = uri;
                ykbVar3.setSpeed(zkb.B1);
                k40 k40Var3 = zkbVar.G0;
                ykb ykbVar4 = zkbVar.A0;
                k40Var3.c = ykbVar4;
                k40Var3.a = false;
                k40Var3.e = zkbVar.z0;
                k40Var3.f = zkbVar.C0;
                k40Var3.d = zkbVar.D0;
                k40Var3.b = null;
                TLRPC.Document document2 = ykbVar4.document;
                if (document2 != null) {
                    sg4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = sg4.I;
                }
                hf4.H(zkbVar.h).i(3, zkbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = zkbVar.t1;
                    if (j3 != 0) {
                        zkbVar.G0.a = true;
                        j2 = j3;
                        mf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((ykb) zkbVar.G0.c).start(false, zkbVar.A(), uri, j2, zkb.D1, zkb.B1);
                        zkbVar.G0.m();
                    }
                }
                j2 = j;
                mf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((ykb) zkbVar.G0.c).start(false, zkbVar.A(), uri, j2, zkb.D1, zkb.B1);
                zkbVar.G0.m();
            } else {
                mf4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            zkbVar.G0 = k40Var;
            k40Var.c = ykbVar;
            k40Var.b = null;
            ykbVar.setSpeed(zkb.B1);
            k40 k40Var4 = zkbVar.G0;
            k40Var4.a = zkbVar.A0.firstFrameRendered;
            k40Var4.e = zkbVar.z0;
            k40Var4.f = zkbVar.C0;
            k40Var4.d = zkbVar.D0;
            mf4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        zkbVar.t1 = 0L;
        zkbVar.U();
    }

    public final void d(float f) {
        zkb zkbVar = this.d;
        if (zkbVar.s0 != f) {
            zkbVar.s0 = f;
            zkbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        ykb ykbVar;
        zkb zkbVar = this.d;
        if (!zkbVar.f1 && z && zkbVar.l0) {
            zkbVar.l0 = false;
            k40 k40Var = zkbVar.G0;
            if (k40Var != null && (ykbVar = (ykb) k40Var.c) != null) {
                ykbVar.setSeeking(false);
            }
            ie8 w = zkbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        zkbVar.f1 = z;
        zkbVar.U();
    }

    public final void g(boolean z) {
        zkb zkbVar = this.d;
        zkbVar.X0 = z;
        zkbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        zkb zkbVar = this.d;
        tf6 tf6Var = zkbVar.E0;
        if (tf6Var != null) {
            tf6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = zkbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        rkb rkbVar = zkbVar.C0;
        if (rkbVar != null) {
            rkbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        zkb zkbVar = this.d;
        keb kebVar = this.a;
        if (kebVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(zkbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                zkbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (zkbVar.o0.E(true)) {
                zkbVar.o0.H0 = new qz8((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                zkbVar.o(false);
                return;
            }
        }
        if (zkbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(zkbVar.o0.y0);
        int indexOf2 = zkbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(zkbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            zkbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (zkbVar.o0.E(true)) {
            zkbVar.o0.H0 = new n0b((Object) this, (Object) kebVar, (Object) arrayList2, (byte) 25);
        } else {
            zkbVar.o(false);
        }
    }
}
