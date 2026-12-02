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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class fhb implements ta8 {
    public final /* synthetic */ xab a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ohb d;

    public fhb(ohb ohbVar, xab xabVar, ArrayList arrayList, Context context) {
        this.d = ohbVar;
        this.a = xabVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        ohb ohbVar = this.d;
        if (ohbVar.K == i && ohbVar.J == j) {
            return;
        }
        ohbVar.J = j;
        ohbVar.K = i;
    }

    public final void b(boolean z) {
        ohb ohbVar = this.d;
        e eVar = ohbVar.f;
        if (ohbVar.b) {
            if (ohbVar.c) {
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
        WindowManager.LayoutParams layoutParams = ohbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            ohbVar.n.updateViewLayout(ohbVar.s, layoutParams);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, m30 m30Var) {
        long j2;
        nhb nhbVar;
        ohb ohbVar = this.d;
        ArrayList arrayList = ohbVar.M0;
        if (ohbVar.H0 || ohbVar.V < 0.9f) {
            dd6 dd6Var = ohbVar.E0;
            if (dd6Var != null) {
                dd6Var.e(0L, null);
            }
            cd6 cd6Var = ohbVar.B0;
            if (cd6Var != null) {
                if (cd6Var.n) {
                    cd6Var.d();
                } else {
                    cd6Var.h();
                }
                ohbVar.B0 = null;
            }
            zd4.b("StoryViewer requestPlayer ignored, because closed: " + ohbVar.H0 + ", " + ohbVar.V);
            m30Var.a = false;
            m30Var.c = null;
            m30Var.b = null;
            return;
        }
        Uri uri2 = ohbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (nhbVar = ohbVar.A0) == null) {
            ohbVar.F0 = uri;
            dd6 dd6Var2 = ohbVar.E0;
            if (dd6Var2 != null) {
                dd6Var2.e(0L, null);
            }
            cd6 cd6Var2 = ohbVar.B0;
            if (cd6Var2 != null) {
                if (cd6Var2.n) {
                    cd6Var2.d();
                } else {
                    cd6Var2.h();
                }
                ohbVar.B0 = null;
            }
            nhb nhbVar2 = ohbVar.A0;
            if (nhbVar2 != null) {
                nhbVar2.release(null);
                ohbVar.A0 = null;
            }
            m30 m30Var2 = ohbVar.G0;
            if (m30Var2 != null) {
                m30Var2.c = null;
                m30Var2.b = null;
                m30Var2.a = false;
                m30Var2.e = null;
                m30Var2.f = null;
                m30Var2.d = null;
                m30Var2.m();
                ohbVar.G0 = null;
            }
            if (uri != null) {
                ohbVar.G0 = m30Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((nhb) arrayList.get(i)).uri.equals(uri)) {
                        ohbVar.A0 = (nhb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                nhb nhbVar3 = ohbVar.A0;
                if (nhbVar3 == null) {
                    nhbVar3 = new nhb(ohbVar, ohbVar.D0, ohbVar.C0);
                    ohbVar.A0 = nhbVar3;
                    nhbVar3.document = document;
                }
                nhbVar3.uri = uri;
                nhbVar3.setSpeed(ohb.B1);
                m30 m30Var3 = ohbVar.G0;
                nhb nhbVar4 = ohbVar.A0;
                m30Var3.c = nhbVar4;
                m30Var3.a = false;
                m30Var3.e = ohbVar.z0;
                m30Var3.f = ohbVar.C0;
                m30Var3.d = ohbVar.D0;
                m30Var3.b = null;
                TLRPC.Document document2 = nhbVar4.document;
                if (document2 != null) {
                    ef4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = ef4.I;
                }
                ud4.H(ohbVar.h).i(3, ohbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = ohbVar.t1;
                    if (j3 != 0) {
                        ohbVar.G0.a = true;
                        j2 = j3;
                        zd4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((nhb) ohbVar.G0.c).start(false, ohbVar.A(), uri, j2, ohb.D1, ohb.B1);
                        ohbVar.G0.m();
                    }
                }
                j2 = j;
                zd4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((nhb) ohbVar.G0.c).start(false, ohbVar.A(), uri, j2, ohb.D1, ohb.B1);
                ohbVar.G0.m();
            } else {
                zd4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            ohbVar.G0 = m30Var;
            m30Var.c = nhbVar;
            m30Var.b = null;
            nhbVar.setSpeed(ohb.B1);
            m30 m30Var4 = ohbVar.G0;
            m30Var4.a = ohbVar.A0.firstFrameRendered;
            m30Var4.e = ohbVar.z0;
            m30Var4.f = ohbVar.C0;
            m30Var4.d = ohbVar.D0;
            zd4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        ohbVar.t1 = 0L;
        ohbVar.U();
    }

    public final void d(float f) {
        ohb ohbVar = this.d;
        if (ohbVar.s0 != f) {
            ohbVar.s0 = f;
            ohbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        nhb nhbVar;
        ohb ohbVar = this.d;
        if (!ohbVar.f1 && z && ohbVar.l0) {
            ohbVar.l0 = false;
            m30 m30Var = ohbVar.G0;
            if (m30Var != null && (nhbVar = (nhb) m30Var.c) != null) {
                nhbVar.setSeeking(false);
            }
            ya8 w = ohbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        ohbVar.f1 = z;
        ohbVar.U();
    }

    public final void g(boolean z) {
        ohb ohbVar = this.d;
        ohbVar.X0 = z;
        ohbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        ohb ohbVar = this.d;
        dd6 dd6Var = ohbVar.E0;
        if (dd6Var != null) {
            dd6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = ohbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        ghb ghbVar = ohbVar.C0;
        if (ghbVar != null) {
            ghbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        ohb ohbVar = this.d;
        xab xabVar = this.a;
        if (xabVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(ohbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                ohbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (ohbVar.o0.E(true)) {
                ohbVar.o0.H0 = new z39((Object) this, (Object) arrayList, indexOf, (byte) 22);
                return;
            } else {
                ohbVar.o(false);
                return;
            }
        }
        if (ohbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(ohbVar.o0.y0);
        int indexOf2 = ohbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(ohbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            ohbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (ohbVar.o0.E(true)) {
            ohbVar.o0.H0 = new qxa((Object) this, (Object) xabVar, (Object) arrayList2, (byte) 23);
        } else {
            ohbVar.o(false);
        }
    }
}
