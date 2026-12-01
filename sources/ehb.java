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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ehb implements sa8 {
    public final /* synthetic */ wab a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ nhb d;

    public ehb(nhb nhbVar, wab wabVar, ArrayList arrayList, Context context) {
        this.d = nhbVar;
        this.a = wabVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        nhb nhbVar = this.d;
        if (nhbVar.K == i && nhbVar.J == j) {
            return;
        }
        nhbVar.J = j;
        nhbVar.K = i;
    }

    public final void b(boolean z) {
        nhb nhbVar = this.d;
        e eVar = nhbVar.f;
        if (nhbVar.b) {
            if (nhbVar.c) {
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
        WindowManager.LayoutParams layoutParams = nhbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            nhbVar.n.updateViewLayout(nhbVar.s, layoutParams);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, m30 m30Var) {
        long j2;
        mhb mhbVar;
        nhb nhbVar = this.d;
        ArrayList arrayList = nhbVar.M0;
        if (nhbVar.H0 || nhbVar.V < 0.9f) {
            ed6 ed6Var = nhbVar.E0;
            if (ed6Var != null) {
                ed6Var.e(0L, null);
            }
            dd6 dd6Var = nhbVar.B0;
            if (dd6Var != null) {
                if (dd6Var.n) {
                    dd6Var.d();
                } else {
                    dd6Var.h();
                }
                nhbVar.B0 = null;
            }
            ae4.b("StoryViewer requestPlayer ignored, because closed: " + nhbVar.H0 + ", " + nhbVar.V);
            m30Var.a = false;
            m30Var.c = null;
            m30Var.b = null;
            return;
        }
        Uri uri2 = nhbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (mhbVar = nhbVar.A0) == null) {
            nhbVar.F0 = uri;
            ed6 ed6Var2 = nhbVar.E0;
            if (ed6Var2 != null) {
                ed6Var2.e(0L, null);
            }
            dd6 dd6Var2 = nhbVar.B0;
            if (dd6Var2 != null) {
                if (dd6Var2.n) {
                    dd6Var2.d();
                } else {
                    dd6Var2.h();
                }
                nhbVar.B0 = null;
            }
            mhb mhbVar2 = nhbVar.A0;
            if (mhbVar2 != null) {
                mhbVar2.release(null);
                nhbVar.A0 = null;
            }
            m30 m30Var2 = nhbVar.G0;
            if (m30Var2 != null) {
                m30Var2.c = null;
                m30Var2.b = null;
                m30Var2.a = false;
                m30Var2.e = null;
                m30Var2.f = null;
                m30Var2.d = null;
                m30Var2.m();
                nhbVar.G0 = null;
            }
            if (uri != null) {
                nhbVar.G0 = m30Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((mhb) arrayList.get(i)).uri.equals(uri)) {
                        nhbVar.A0 = (mhb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                mhb mhbVar3 = nhbVar.A0;
                if (mhbVar3 == null) {
                    mhbVar3 = new mhb(nhbVar, nhbVar.D0, nhbVar.C0);
                    nhbVar.A0 = mhbVar3;
                    mhbVar3.document = document;
                }
                mhbVar3.uri = uri;
                mhbVar3.setSpeed(nhb.B1);
                m30 m30Var3 = nhbVar.G0;
                mhb mhbVar4 = nhbVar.A0;
                m30Var3.c = mhbVar4;
                m30Var3.a = false;
                m30Var3.e = nhbVar.z0;
                m30Var3.f = nhbVar.C0;
                m30Var3.d = nhbVar.D0;
                m30Var3.b = null;
                TLRPC.Document document2 = mhbVar4.document;
                if (document2 != null) {
                    ff4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = ff4.I;
                }
                vd4.H(nhbVar.h).i(3, nhbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = nhbVar.t1;
                    if (j3 != 0) {
                        nhbVar.G0.a = true;
                        j2 = j3;
                        ae4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((mhb) nhbVar.G0.c).start(false, nhbVar.A(), uri, j2, nhb.D1, nhb.B1);
                        nhbVar.G0.m();
                    }
                }
                j2 = j;
                ae4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((mhb) nhbVar.G0.c).start(false, nhbVar.A(), uri, j2, nhb.D1, nhb.B1);
                nhbVar.G0.m();
            } else {
                ae4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            nhbVar.G0 = m30Var;
            m30Var.c = mhbVar;
            m30Var.b = null;
            mhbVar.setSpeed(nhb.B1);
            m30 m30Var4 = nhbVar.G0;
            m30Var4.a = nhbVar.A0.firstFrameRendered;
            m30Var4.e = nhbVar.z0;
            m30Var4.f = nhbVar.C0;
            m30Var4.d = nhbVar.D0;
            ae4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        nhbVar.t1 = 0L;
        nhbVar.U();
    }

    public final void d(float f) {
        nhb nhbVar = this.d;
        if (nhbVar.s0 != f) {
            nhbVar.s0 = f;
            nhbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        mhb mhbVar;
        nhb nhbVar = this.d;
        if (!nhbVar.f1 && z && nhbVar.l0) {
            nhbVar.l0 = false;
            m30 m30Var = nhbVar.G0;
            if (m30Var != null && (mhbVar = (mhb) m30Var.c) != null) {
                mhbVar.setSeeking(false);
            }
            xa8 w = nhbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        nhbVar.f1 = z;
        nhbVar.U();
    }

    public final void g(boolean z) {
        nhb nhbVar = this.d;
        nhbVar.X0 = z;
        nhbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        nhb nhbVar = this.d;
        ed6 ed6Var = nhbVar.E0;
        if (ed6Var != null) {
            ed6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = nhbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        fhb fhbVar = nhbVar.C0;
        if (fhbVar != null) {
            fhbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        nhb nhbVar = this.d;
        wab wabVar = this.a;
        if (wabVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(nhbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                nhbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (nhbVar.o0.E(true)) {
                nhbVar.o0.H0 = new q79((Object) this, (Object) arrayList, indexOf, (byte) 21);
                return;
            } else {
                nhbVar.o(false);
                return;
            }
        }
        if (nhbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(nhbVar.o0.y0);
        int indexOf2 = nhbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(nhbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            nhbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (nhbVar.o0.E(true)) {
            nhbVar.o0.H0 = new pxa((Object) this, (Object) wabVar, (Object) arrayList2, (byte) 22);
        } else {
            nhbVar.o(false);
        }
    }
}
