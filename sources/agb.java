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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class agb implements p98 {
    public final /* synthetic */ s9b a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ jgb d;

    public agb(jgb jgbVar, s9b s9bVar, ArrayList arrayList, Context context) {
        this.d = jgbVar;
        this.a = s9bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        jgb jgbVar = this.d;
        if (jgbVar.K == i && jgbVar.J == j) {
            return;
        }
        jgbVar.J = j;
        jgbVar.K = i;
    }

    public final void b(boolean z) {
        jgb jgbVar = this.d;
        e eVar = jgbVar.f;
        if (jgbVar.b) {
            if (jgbVar.c) {
                return;
            }
            if (z) {
                hl.V2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                hl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = jgbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            jgbVar.n.updateViewLayout(jgbVar.s, layoutParams);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, c30 c30Var) {
        long j2;
        igb igbVar;
        jgb jgbVar = this.d;
        ArrayList arrayList = jgbVar.M0;
        if (jgbVar.H0 || jgbVar.V < 0.9f) {
            gc6 gc6Var = jgbVar.E0;
            if (gc6Var != null) {
                gc6Var.e(0L, null);
            }
            fc6 fc6Var = jgbVar.B0;
            if (fc6Var != null) {
                if (fc6Var.n) {
                    fc6Var.d();
                } else {
                    fc6Var.h();
                }
                jgbVar.B0 = null;
            }
            ed4.b("StoryViewer requestPlayer ignored, because closed: " + jgbVar.H0 + ", " + jgbVar.V);
            c30Var.a = false;
            c30Var.c = null;
            c30Var.b = null;
            return;
        }
        Uri uri2 = jgbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (igbVar = jgbVar.A0) == null) {
            jgbVar.F0 = uri;
            gc6 gc6Var2 = jgbVar.E0;
            if (gc6Var2 != null) {
                gc6Var2.e(0L, null);
            }
            fc6 fc6Var2 = jgbVar.B0;
            if (fc6Var2 != null) {
                if (fc6Var2.n) {
                    fc6Var2.d();
                } else {
                    fc6Var2.h();
                }
                jgbVar.B0 = null;
            }
            igb igbVar2 = jgbVar.A0;
            if (igbVar2 != null) {
                igbVar2.release(null);
                jgbVar.A0 = null;
            }
            c30 c30Var2 = jgbVar.G0;
            if (c30Var2 != null) {
                c30Var2.c = null;
                c30Var2.b = null;
                c30Var2.a = false;
                c30Var2.e = null;
                c30Var2.f = null;
                c30Var2.d = null;
                c30Var2.m();
                jgbVar.G0 = null;
            }
            if (uri != null) {
                jgbVar.G0 = c30Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((igb) arrayList.get(i)).uri.equals(uri)) {
                        jgbVar.A0 = (igb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                igb igbVar3 = jgbVar.A0;
                if (igbVar3 == null) {
                    igbVar3 = new igb(jgbVar, jgbVar.D0, jgbVar.C0);
                    jgbVar.A0 = igbVar3;
                    igbVar3.document = document;
                }
                igbVar3.uri = uri;
                igbVar3.setSpeed(jgb.B1);
                c30 c30Var3 = jgbVar.G0;
                igb igbVar4 = jgbVar.A0;
                c30Var3.c = igbVar4;
                c30Var3.a = false;
                c30Var3.e = jgbVar.z0;
                c30Var3.f = jgbVar.C0;
                c30Var3.d = jgbVar.D0;
                c30Var3.b = null;
                TLRPC.Document document2 = igbVar4.document;
                if (document2 != null) {
                    je4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = je4.I;
                }
                zc4.H(jgbVar.h).i(3, jgbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = jgbVar.t1;
                    if (j3 != 0) {
                        jgbVar.G0.a = true;
                        j2 = j3;
                        ed4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((igb) jgbVar.G0.c).start(false, jgbVar.A(), uri, j2, jgb.D1, jgb.B1);
                        jgbVar.G0.m();
                    }
                }
                j2 = j;
                ed4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((igb) jgbVar.G0.c).start(false, jgbVar.A(), uri, j2, jgb.D1, jgb.B1);
                jgbVar.G0.m();
            } else {
                ed4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            jgbVar.G0 = c30Var;
            c30Var.c = igbVar;
            c30Var.b = null;
            igbVar.setSpeed(jgb.B1);
            c30 c30Var4 = jgbVar.G0;
            c30Var4.a = jgbVar.A0.firstFrameRendered;
            c30Var4.e = jgbVar.z0;
            c30Var4.f = jgbVar.C0;
            c30Var4.d = jgbVar.D0;
            ed4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        jgbVar.t1 = 0L;
        jgbVar.U();
    }

    public final void d(float f) {
        jgb jgbVar = this.d;
        if (jgbVar.s0 != f) {
            jgbVar.s0 = f;
            jgbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        igb igbVar;
        jgb jgbVar = this.d;
        if (!jgbVar.f1 && z && jgbVar.l0) {
            jgbVar.l0 = false;
            c30 c30Var = jgbVar.G0;
            if (c30Var != null && (igbVar = (igb) c30Var.c) != null) {
                igbVar.setSeeking(false);
            }
            t98 w = jgbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        jgbVar.f1 = z;
        jgbVar.U();
    }

    public final void g(boolean z) {
        jgb jgbVar = this.d;
        jgbVar.X0 = z;
        jgbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        jgb jgbVar = this.d;
        gc6 gc6Var = jgbVar.E0;
        if (gc6Var != null) {
            gc6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = jgbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        bgb bgbVar = jgbVar.C0;
        if (bgbVar != null) {
            bgbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        jgb jgbVar = this.d;
        s9b s9bVar = this.a;
        if (s9bVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(jgbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                jgbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (jgbVar.o0.E(true)) {
                jgbVar.o0.H0 = new o69((Object) this, (Object) arrayList, indexOf, (byte) 21);
                return;
            } else {
                jgbVar.o(false);
                return;
            }
        }
        if (jgbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(jgbVar.o0.y0);
        int indexOf2 = jgbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(jgbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            jgbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (jgbVar.o0.E(true)) {
            jgbVar.o0.H0 = new lwa((Object) this, (Object) s9bVar, (Object) arrayList2, (byte) 23);
        } else {
            jgbVar.o(false);
        }
    }
}
