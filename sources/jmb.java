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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class jmb implements df8 {
    public final /* synthetic */ xfb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ smb d;

    public jmb(smb smbVar, xfb xfbVar, ArrayList arrayList, Context context) {
        this.d = smbVar;
        this.a = xfbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        smb smbVar = this.d;
        if (smbVar.K == i && smbVar.J == j) {
            return;
        }
        smbVar.J = j;
        smbVar.K = i;
    }

    public final void b(boolean z) {
        smb smbVar = this.d;
        e eVar = smbVar.f;
        if (smbVar.b) {
            if (smbVar.c) {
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
        WindowManager.LayoutParams layoutParams = smbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            smbVar.n.updateViewLayout(smbVar.s, layoutParams);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, k40 k40Var) {
        long j2;
        rmb rmbVar;
        smb smbVar = this.d;
        ArrayList arrayList = smbVar.M0;
        if (smbVar.H0 || smbVar.V < 0.9f) {
            tg6 tg6Var = smbVar.E0;
            if (tg6Var != null) {
                tg6Var.e(0L, null);
            }
            sg6 sg6Var = smbVar.B0;
            if (sg6Var != null) {
                if (sg6Var.n) {
                    sg6Var.d();
                } else {
                    sg6Var.h();
                }
                smbVar.B0 = null;
            }
            cg4.b("StoryViewer requestPlayer ignored, because closed: " + smbVar.H0 + ", " + smbVar.V);
            k40Var.a = false;
            k40Var.c = null;
            k40Var.b = null;
            return;
        }
        Uri uri2 = smbVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (rmbVar = smbVar.A0) == null) {
            smbVar.F0 = uri;
            tg6 tg6Var2 = smbVar.E0;
            if (tg6Var2 != null) {
                tg6Var2.e(0L, null);
            }
            sg6 sg6Var2 = smbVar.B0;
            if (sg6Var2 != null) {
                if (sg6Var2.n) {
                    sg6Var2.d();
                } else {
                    sg6Var2.h();
                }
                smbVar.B0 = null;
            }
            rmb rmbVar2 = smbVar.A0;
            if (rmbVar2 != null) {
                rmbVar2.release(null);
                smbVar.A0 = null;
            }
            k40 k40Var2 = smbVar.G0;
            if (k40Var2 != null) {
                k40Var2.c = null;
                k40Var2.b = null;
                k40Var2.a = false;
                k40Var2.e = null;
                k40Var2.f = null;
                k40Var2.d = null;
                k40Var2.m();
                smbVar.G0 = null;
            }
            if (uri != null) {
                smbVar.G0 = k40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((rmb) arrayList.get(i)).uri.equals(uri)) {
                        smbVar.A0 = (rmb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                rmb rmbVar3 = smbVar.A0;
                if (rmbVar3 == null) {
                    rmbVar3 = new rmb(smbVar, smbVar.D0, smbVar.C0);
                    smbVar.A0 = rmbVar3;
                    rmbVar3.document = document;
                }
                rmbVar3.uri = uri;
                rmbVar3.setSpeed(smb.B1);
                k40 k40Var3 = smbVar.G0;
                rmb rmbVar4 = smbVar.A0;
                k40Var3.c = rmbVar4;
                k40Var3.a = false;
                k40Var3.e = smbVar.z0;
                k40Var3.f = smbVar.C0;
                k40Var3.d = smbVar.D0;
                k40Var3.b = null;
                TLRPC.Document document2 = rmbVar4.document;
                if (document2 != null) {
                    ih4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = ih4.I;
                }
                xf4.H(smbVar.h).i(3, smbVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = smbVar.t1;
                    if (j3 != 0) {
                        smbVar.G0.a = true;
                        j2 = j3;
                        cg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((rmb) smbVar.G0.c).start(false, smbVar.A(), uri, j2, smb.D1, smb.B1);
                        smbVar.G0.m();
                    }
                }
                j2 = j;
                cg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((rmb) smbVar.G0.c).start(false, smbVar.A(), uri, j2, smb.D1, smb.B1);
                smbVar.G0.m();
            } else {
                cg4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            smbVar.G0 = k40Var;
            k40Var.c = rmbVar;
            k40Var.b = null;
            rmbVar.setSpeed(smb.B1);
            k40 k40Var4 = smbVar.G0;
            k40Var4.a = smbVar.A0.firstFrameRendered;
            k40Var4.e = smbVar.z0;
            k40Var4.f = smbVar.C0;
            k40Var4.d = smbVar.D0;
            cg4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        smbVar.t1 = 0L;
        smbVar.U();
    }

    public final void d(float f) {
        smb smbVar = this.d;
        if (smbVar.s0 != f) {
            smbVar.s0 = f;
            smbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        rmb rmbVar;
        smb smbVar = this.d;
        if (!smbVar.f1 && z && smbVar.l0) {
            smbVar.l0 = false;
            k40 k40Var = smbVar.G0;
            if (k40Var != null && (rmbVar = (rmb) k40Var.c) != null) {
                rmbVar.setSeeking(false);
            }
            hf8 w = smbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        smbVar.f1 = z;
        smbVar.U();
    }

    public final void g(boolean z) {
        smb smbVar = this.d;
        smbVar.X0 = z;
        smbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        smb smbVar = this.d;
        tg6 tg6Var = smbVar.E0;
        if (tg6Var != null) {
            tg6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = smbVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        kmb kmbVar = smbVar.C0;
        if (kmbVar != null) {
            kmbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        smb smbVar = this.d;
        xfb xfbVar = this.a;
        if (xfbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(smbVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                smbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (smbVar.o0.E(true)) {
                smbVar.o0.H0 = new ly8((Object) this, (Object) arrayList, indexOf, (byte) 25);
                return;
            } else {
                smbVar.o(false);
                return;
            }
        }
        if (smbVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(smbVar.o0.y0);
        int indexOf2 = smbVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(smbVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            smbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (smbVar.o0.E(true)) {
            smbVar.o0.H0 = new mza((Object) this, (Object) xfbVar, (Object) arrayList2, (byte) 28);
        } else {
            smbVar.o(false);
        }
    }
}
