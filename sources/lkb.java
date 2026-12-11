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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class lkb implements vd8 {
    public final /* synthetic */ feb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ukb d;

    public lkb(ukb ukbVar, feb febVar, ArrayList arrayList, Context context) {
        this.d = ukbVar;
        this.a = febVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        ukb ukbVar = this.d;
        if (ukbVar.K == i && ukbVar.J == j) {
            return;
        }
        ukbVar.J = j;
        ukbVar.K = i;
    }

    public final void b(boolean z) {
        ukb ukbVar = this.d;
        e eVar = ukbVar.f;
        if (ukbVar.b) {
            if (ukbVar.c) {
                return;
            }
            if (z) {
                am.X2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                am.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = ukbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            ukbVar.n.updateViewLayout(ukbVar.s, layoutParams);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        long j2;
        tkb tkbVar;
        ukb ukbVar = this.d;
        ArrayList arrayList = ukbVar.M0;
        if (ukbVar.H0 || ukbVar.V < 0.9f) {
            sf6 sf6Var = ukbVar.E0;
            if (sf6Var != null) {
                sf6Var.e(0L, null);
            }
            rf6 rf6Var = ukbVar.B0;
            if (rf6Var != null) {
                if (rf6Var.n) {
                    rf6Var.d();
                } else {
                    rf6Var.h();
                }
                ukbVar.B0 = null;
            }
            lf4.b("StoryViewer requestPlayer ignored, because closed: " + ukbVar.H0 + ", " + ukbVar.V);
            k40Var.a = false;
            k40Var.c = null;
            k40Var.b = null;
            return;
        }
        Uri uri2 = ukbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (tkbVar = ukbVar.A0) == null) {
            ukbVar.F0 = uri;
            sf6 sf6Var2 = ukbVar.E0;
            if (sf6Var2 != null) {
                sf6Var2.e(0L, null);
            }
            rf6 rf6Var2 = ukbVar.B0;
            if (rf6Var2 != null) {
                if (rf6Var2.n) {
                    rf6Var2.d();
                } else {
                    rf6Var2.h();
                }
                ukbVar.B0 = null;
            }
            tkb tkbVar2 = ukbVar.A0;
            if (tkbVar2 != null) {
                tkbVar2.release(null);
                ukbVar.A0 = null;
            }
            k40 k40Var2 = ukbVar.G0;
            if (k40Var2 != null) {
                k40Var2.c = null;
                k40Var2.b = null;
                k40Var2.a = false;
                k40Var2.e = null;
                k40Var2.f = null;
                k40Var2.d = null;
                k40Var2.m();
                ukbVar.G0 = null;
            }
            if (uri != null) {
                ukbVar.G0 = k40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((tkb) arrayList.get(i)).uri.equals(uri)) {
                        ukbVar.A0 = (tkb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                tkb tkbVar3 = ukbVar.A0;
                if (tkbVar3 == null) {
                    tkbVar3 = new tkb(ukbVar, ukbVar.D0, ukbVar.C0);
                    ukbVar.A0 = tkbVar3;
                    tkbVar3.document = document;
                }
                tkbVar3.uri = uri;
                tkbVar3.setSpeed(ukb.B1);
                k40 k40Var3 = ukbVar.G0;
                tkb tkbVar4 = ukbVar.A0;
                k40Var3.c = tkbVar4;
                k40Var3.a = false;
                k40Var3.e = ukbVar.z0;
                k40Var3.f = ukbVar.C0;
                k40Var3.d = ukbVar.D0;
                k40Var3.b = null;
                TLRPC.Document document2 = tkbVar4.document;
                if (document2 != null) {
                    rg4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = rg4.I;
                }
                gf4.H(ukbVar.h).i(3, ukbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = ukbVar.t1;
                    if (j3 != 0) {
                        ukbVar.G0.a = true;
                        j2 = j3;
                        lf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((tkb) ukbVar.G0.c).start(false, ukbVar.A(), uri, j2, ukb.D1, ukb.B1);
                        ukbVar.G0.m();
                    }
                }
                j2 = j;
                lf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((tkb) ukbVar.G0.c).start(false, ukbVar.A(), uri, j2, ukb.D1, ukb.B1);
                ukbVar.G0.m();
            } else {
                lf4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            ukbVar.G0 = k40Var;
            k40Var.c = tkbVar;
            k40Var.b = null;
            tkbVar.setSpeed(ukb.B1);
            k40 k40Var4 = ukbVar.G0;
            k40Var4.a = ukbVar.A0.firstFrameRendered;
            k40Var4.e = ukbVar.z0;
            k40Var4.f = ukbVar.C0;
            k40Var4.d = ukbVar.D0;
            lf4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        ukbVar.t1 = 0L;
        ukbVar.U();
    }

    public final void d(float f) {
        ukb ukbVar = this.d;
        if (ukbVar.s0 != f) {
            ukbVar.s0 = f;
            ukbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        tkb tkbVar;
        ukb ukbVar = this.d;
        if (!ukbVar.f1 && z && ukbVar.l0) {
            ukbVar.l0 = false;
            k40 k40Var = ukbVar.G0;
            if (k40Var != null && (tkbVar = (tkb) k40Var.c) != null) {
                tkbVar.setSeeking(false);
            }
            zd8 w = ukbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        ukbVar.f1 = z;
        ukbVar.U();
    }

    public final void g(boolean z) {
        ukb ukbVar = this.d;
        ukbVar.X0 = z;
        ukbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        ukb ukbVar = this.d;
        sf6 sf6Var = ukbVar.E0;
        if (sf6Var != null) {
            sf6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = ukbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        mkb mkbVar = ukbVar.C0;
        if (mkbVar != null) {
            mkbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        ukb ukbVar = this.d;
        feb febVar = this.a;
        if (febVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(ukbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                ukbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (ukbVar.o0.E(true)) {
                ukbVar.o0.H0 = new hz8((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                ukbVar.o(false);
                return;
            }
        }
        if (ukbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(ukbVar.o0.y0);
        int indexOf2 = ukbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(ukbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            ukbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (ukbVar.o0.E(true)) {
            ukbVar.o0.H0 = new j0b((Object) this, (Object) febVar, (Object) arrayList2, (byte) 26);
        } else {
            ukbVar.o(false);
        }
    }
}
