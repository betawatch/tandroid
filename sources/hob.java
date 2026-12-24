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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class hob implements rg8 {
    public final /* synthetic */ rhb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ qob d;

    public hob(qob qobVar, rhb rhbVar, ArrayList arrayList, Context context) {
        this.d = qobVar;
        this.a = rhbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        qob qobVar = this.d;
        if (qobVar.K == i && qobVar.J == j) {
            return;
        }
        qobVar.J = j;
        qobVar.K = i;
    }

    public final void b(boolean z) {
        qob qobVar = this.d;
        e eVar = qobVar.f;
        if (qobVar.b) {
            if (qobVar.c) {
                return;
            }
            if (z) {
                bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                bm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = qobVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            qobVar.n.updateViewLayout(qobVar.s, layoutParams);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        long j2;
        pob pobVar;
        qob qobVar = this.d;
        ArrayList arrayList = qobVar.M0;
        if (qobVar.H0 || qobVar.V < 0.9f) {
            fh6 fh6Var = qobVar.E0;
            if (fh6Var != null) {
                fh6Var.e(0L, null);
            }
            eh6 eh6Var = qobVar.B0;
            if (eh6Var != null) {
                if (eh6Var.n) {
                    eh6Var.d();
                } else {
                    eh6Var.h();
                }
                qobVar.B0 = null;
            }
            zf4.b("StoryViewer requestPlayer ignored, because closed: " + qobVar.H0 + ", " + qobVar.V);
            k40Var.a = false;
            k40Var.c = null;
            k40Var.b = null;
            return;
        }
        Uri uri2 = qobVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (pobVar = qobVar.A0) == null) {
            qobVar.F0 = uri;
            fh6 fh6Var2 = qobVar.E0;
            if (fh6Var2 != null) {
                fh6Var2.e(0L, null);
            }
            eh6 eh6Var2 = qobVar.B0;
            if (eh6Var2 != null) {
                if (eh6Var2.n) {
                    eh6Var2.d();
                } else {
                    eh6Var2.h();
                }
                qobVar.B0 = null;
            }
            pob pobVar2 = qobVar.A0;
            if (pobVar2 != null) {
                pobVar2.release(null);
                qobVar.A0 = null;
            }
            k40 k40Var2 = qobVar.G0;
            if (k40Var2 != null) {
                k40Var2.c = null;
                k40Var2.b = null;
                k40Var2.a = false;
                k40Var2.e = null;
                k40Var2.f = null;
                k40Var2.d = null;
                k40Var2.m();
                qobVar.G0 = null;
            }
            if (uri != null) {
                qobVar.G0 = k40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((pob) arrayList.get(i)).uri.equals(uri)) {
                        qobVar.A0 = (pob) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                pob pobVar3 = qobVar.A0;
                if (pobVar3 == null) {
                    pobVar3 = new pob(qobVar, qobVar.D0, qobVar.C0);
                    qobVar.A0 = pobVar3;
                    pobVar3.document = document;
                }
                pobVar3.uri = uri;
                pobVar3.setSpeed(qob.B1);
                k40 k40Var3 = qobVar.G0;
                pob pobVar4 = qobVar.A0;
                k40Var3.c = pobVar4;
                k40Var3.a = false;
                k40Var3.e = qobVar.z0;
                k40Var3.f = qobVar.C0;
                k40Var3.d = qobVar.D0;
                k40Var3.b = null;
                TLRPC.Document document2 = pobVar4.document;
                if (document2 != null) {
                    fh4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = fh4.I;
                }
                uf4.I(qobVar.h).i(3, qobVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = qobVar.t1;
                    if (j3 != 0) {
                        qobVar.G0.a = true;
                        j2 = j3;
                        zf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((pob) qobVar.G0.c).start(false, qobVar.A(), uri, j2, qob.D1, qob.B1);
                        qobVar.G0.m();
                    }
                }
                j2 = j;
                zf4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((pob) qobVar.G0.c).start(false, qobVar.A(), uri, j2, qob.D1, qob.B1);
                qobVar.G0.m();
            } else {
                zf4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            qobVar.G0 = k40Var;
            k40Var.c = pobVar;
            k40Var.b = null;
            pobVar.setSpeed(qob.B1);
            k40 k40Var4 = qobVar.G0;
            k40Var4.a = qobVar.A0.firstFrameRendered;
            k40Var4.e = qobVar.z0;
            k40Var4.f = qobVar.C0;
            k40Var4.d = qobVar.D0;
            zf4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        qobVar.t1 = 0L;
        qobVar.U();
    }

    public final void d(float f) {
        qob qobVar = this.d;
        if (qobVar.s0 != f) {
            qobVar.s0 = f;
            qobVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        pob pobVar;
        qob qobVar = this.d;
        if (!qobVar.f1 && z && qobVar.l0) {
            qobVar.l0 = false;
            k40 k40Var = qobVar.G0;
            if (k40Var != null && (pobVar = (pob) k40Var.c) != null) {
                pobVar.setSeeking(false);
            }
            vg8 x = qobVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        qobVar.f1 = z;
        qobVar.U();
    }

    public final void g(boolean z) {
        qob qobVar = this.d;
        qobVar.X0 = z;
        qobVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        qob qobVar = this.d;
        fh6 fh6Var = qobVar.E0;
        if (fh6Var != null) {
            fh6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = qobVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        iob iobVar = qobVar.C0;
        if (iobVar != null) {
            iobVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        qob qobVar = this.d;
        rhb rhbVar = this.a;
        if (rhbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(qobVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                qobVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (qobVar.o0.E(true)) {
                qobVar.o0.H0 = new b29((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                qobVar.o(false);
                return;
            }
        }
        if (qobVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(qobVar.o0.y0);
        int indexOf2 = qobVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(qobVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            qobVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (qobVar.o0.E(true)) {
            qobVar.o0.H0 = new djb(this, rhbVar, arrayList2, (byte) 6);
        } else {
            qobVar.o(false);
        }
    }
}
