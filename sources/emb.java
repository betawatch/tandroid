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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class emb implements af8 {
    public final /* synthetic */ ufb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ nmb d;

    public emb(nmb nmbVar, ufb ufbVar, ArrayList arrayList, Context context) {
        this.d = nmbVar;
        this.a = ufbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        nmb nmbVar = this.d;
        if (nmbVar.K == i && nmbVar.J == j) {
            return;
        }
        nmbVar.J = j;
        nmbVar.K = i;
    }

    public final void b(boolean z) {
        nmb nmbVar = this.d;
        e eVar = nmbVar.f;
        if (nmbVar.b) {
            if (nmbVar.c) {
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
        WindowManager.LayoutParams layoutParams = nmbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            nmbVar.n.updateViewLayout(nmbVar.s, layoutParams);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        long j2;
        mmb mmbVar;
        nmb nmbVar = this.d;
        ArrayList arrayList = nmbVar.M0;
        if (nmbVar.H0 || nmbVar.V < 0.9f) {
            qg6 qg6Var = nmbVar.E0;
            if (qg6Var != null) {
                qg6Var.e(0L, null);
            }
            pg6 pg6Var = nmbVar.B0;
            if (pg6Var != null) {
                if (pg6Var.n) {
                    pg6Var.d();
                } else {
                    pg6Var.h();
                }
                nmbVar.B0 = null;
            }
            bg4.b("StoryViewer requestPlayer ignored, because closed: " + nmbVar.H0 + ", " + nmbVar.V);
            k40Var.a = false;
            k40Var.c = null;
            k40Var.b = null;
            return;
        }
        Uri uri2 = nmbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (mmbVar = nmbVar.A0) == null) {
            nmbVar.F0 = uri;
            qg6 qg6Var2 = nmbVar.E0;
            if (qg6Var2 != null) {
                qg6Var2.e(0L, null);
            }
            pg6 pg6Var2 = nmbVar.B0;
            if (pg6Var2 != null) {
                if (pg6Var2.n) {
                    pg6Var2.d();
                } else {
                    pg6Var2.h();
                }
                nmbVar.B0 = null;
            }
            mmb mmbVar2 = nmbVar.A0;
            if (mmbVar2 != null) {
                mmbVar2.release(null);
                nmbVar.A0 = null;
            }
            k40 k40Var2 = nmbVar.G0;
            if (k40Var2 != null) {
                k40Var2.c = null;
                k40Var2.b = null;
                k40Var2.a = false;
                k40Var2.e = null;
                k40Var2.f = null;
                k40Var2.d = null;
                k40Var2.m();
                nmbVar.G0 = null;
            }
            if (uri != null) {
                nmbVar.G0 = k40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((mmb) arrayList.get(i)).uri.equals(uri)) {
                        nmbVar.A0 = (mmb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                mmb mmbVar3 = nmbVar.A0;
                if (mmbVar3 == null) {
                    mmbVar3 = new mmb(nmbVar, nmbVar.D0, nmbVar.C0);
                    nmbVar.A0 = mmbVar3;
                    mmbVar3.document = document;
                }
                mmbVar3.uri = uri;
                mmbVar3.setSpeed(nmb.B1);
                k40 k40Var3 = nmbVar.G0;
                mmb mmbVar4 = nmbVar.A0;
                k40Var3.c = mmbVar4;
                k40Var3.a = false;
                k40Var3.e = nmbVar.z0;
                k40Var3.f = nmbVar.C0;
                k40Var3.d = nmbVar.D0;
                k40Var3.b = null;
                TLRPC.Document document2 = mmbVar4.document;
                if (document2 != null) {
                    hh4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = hh4.I;
                }
                wf4.H(nmbVar.h).i(3, nmbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = nmbVar.t1;
                    if (j3 != 0) {
                        nmbVar.G0.a = true;
                        j2 = j3;
                        bg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((mmb) nmbVar.G0.c).start(false, nmbVar.A(), uri, j2, nmb.D1, nmb.B1);
                        nmbVar.G0.m();
                    }
                }
                j2 = j;
                bg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((mmb) nmbVar.G0.c).start(false, nmbVar.A(), uri, j2, nmb.D1, nmb.B1);
                nmbVar.G0.m();
            } else {
                bg4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            nmbVar.G0 = k40Var;
            k40Var.c = mmbVar;
            k40Var.b = null;
            mmbVar.setSpeed(nmb.B1);
            k40 k40Var4 = nmbVar.G0;
            k40Var4.a = nmbVar.A0.firstFrameRendered;
            k40Var4.e = nmbVar.z0;
            k40Var4.f = nmbVar.C0;
            k40Var4.d = nmbVar.D0;
            bg4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        nmbVar.t1 = 0L;
        nmbVar.U();
    }

    public final void d(float f) {
        nmb nmbVar = this.d;
        if (nmbVar.s0 != f) {
            nmbVar.s0 = f;
            nmbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        mmb mmbVar;
        nmb nmbVar = this.d;
        if (!nmbVar.f1 && z && nmbVar.l0) {
            nmbVar.l0 = false;
            k40 k40Var = nmbVar.G0;
            if (k40Var != null && (mmbVar = (mmb) k40Var.c) != null) {
                mmbVar.setSeeking(false);
            }
            ef8 w = nmbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        nmbVar.f1 = z;
        nmbVar.U();
    }

    public final void g(boolean z) {
        nmb nmbVar = this.d;
        nmbVar.X0 = z;
        nmbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        nmb nmbVar = this.d;
        qg6 qg6Var = nmbVar.E0;
        if (qg6Var != null) {
            qg6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = nmbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        fmb fmbVar = nmbVar.C0;
        if (fmbVar != null) {
            fmbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        nmb nmbVar = this.d;
        ufb ufbVar = this.a;
        if (ufbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(nmbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                nmbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (nmbVar.o0.E(true)) {
                nmbVar.o0.H0 = new iy8((Object) this, (Object) arrayList, indexOf, (byte) 25);
                return;
            } else {
                nmbVar.o(false);
                return;
            }
        }
        if (nmbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(nmbVar.o0.y0);
        int indexOf2 = nmbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(nmbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            nmbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (nmbVar.o0.E(true)) {
            nmbVar.o0.H0 = new jza((Object) this, (Object) ufbVar, (Object) arrayList2, (byte) 28);
        } else {
            nmbVar.o(false);
        }
    }
}
