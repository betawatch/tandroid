// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jx extends ei8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ l c;

    public jx(l lVar, List list) {
        this.c = lVar;
        this.b = list;
    }

    @Override // ei8, ki8
    public final void C() {
        this.c.k();
    }

    @Override // ei8, ki8
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        l lVar = this.c;
        mx mxVar = lVar.y0[0].b;
        wjc wjcVar = (wjc) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(mxVar, wjcVar, iArr);
        if (e0 == null) {
            return null;
        }
        li8 li8Var = new li8();
        li8Var.b = iArr[0];
        li8Var.c = iArr[1];
        li8Var.d = lVar.y0[0].b;
        li8Var.a = e0;
        li8Var.e = e0.o();
        li8Var.h = e0.y();
        li8Var.j = lVar.N0;
        return li8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // ei8, ki8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        wjc wjcVar;
        bof bofVar;
        TextureView textureView;
        bm6 bm6Var;
        int i2;
        int childCount;
        dx dxVar;
        Bitmap bitmap;
        dx dxVar2;
        Bitmap bitmap2;
        cx cxVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                wjcVar = (wjc) list.get(i);
                bofVar = PhotoViewer.q0().J2;
                textureView = PhotoViewer.q0().F2;
                SurfaceView surfaceView = PhotoViewer.q0().G2;
                l lVar = this.c;
                k[] kVarArr = lVar.y0;
                bm6Var = lVar.H;
                i2 = 0;
                mx mxVar = kVarArr[0].b;
                childCount = mxVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = mxVar.getChildAt(i2);
                    if (childAt instanceof cx) {
                        cx cxVar2 = (cx) childAt;
                        if (cxVar2.P == wjcVar) {
                            cxVar = cxVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (cxVar != null && bofVar != null && textureView != null) {
                    long j = cxVar.P.video_id;
                    dx dxVar3 = new dx();
                    dxVar3.a = bofVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            pm.z0(surface, createBitmap);
                            surface.release();
                            dxVar3.b = createBitmap;
                        } else {
                            dxVar3.b = textureView.getBitmap();
                        }
                    }
                    cxVar.c(dxVar3);
                    bm6Var.k(j, dxVar3);
                    cxVar.n.setAlpha(0.0f);
                    dxVar2 = cxVar.Q;
                    if (dxVar2 != null && (bitmap2 = dxVar2.b) != null) {
                        cxVar.e.d0(bitmap2);
                    }
                }
                if (cxVar != null && bofVar != null && surfaceView != null) {
                    long j2 = cxVar.P.video_id;
                    dx dxVar4 = new dx();
                    dxVar4.a = bofVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        pm.A0(surfaceView, createBitmap2);
                        dxVar4.b = createBitmap2;
                    }
                    cxVar.c(dxVar4);
                    bm6Var.k(j2, dxVar4);
                    cxVar.n.setAlpha(0.0f);
                    dxVar = cxVar.Q;
                    if (dxVar != null && (bitmap = dxVar.b) != null) {
                        cxVar.e.d0(bitmap);
                    }
                }
                lVar.k();
            }
        }
        wjcVar = null;
        bofVar = PhotoViewer.q0().J2;
        textureView = PhotoViewer.q0().F2;
        SurfaceView surfaceView2 = PhotoViewer.q0().G2;
        l lVar2 = this.c;
        k[] kVarArr2 = lVar2.y0;
        bm6Var = lVar2.H;
        i2 = 0;
        mx mxVar2 = kVarArr2[0].b;
        childCount = mxVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (cxVar != null) {
            long j3 = cxVar.P.video_id;
            dx dxVar32 = new dx();
            dxVar32.a = bofVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            cxVar.c(dxVar32);
            bm6Var.k(j3, dxVar32);
            cxVar.n.setAlpha(0.0f);
            dxVar2 = cxVar.Q;
            if (dxVar2 != null) {
                cxVar.e.d0(bitmap2);
            }
        }
        if (cxVar != null) {
            long j22 = cxVar.P.video_id;
            dx dxVar42 = new dx();
            dxVar42.a = bofVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            cxVar.c(dxVar42);
            bm6Var.k(j22, dxVar42);
            cxVar.n.setAlpha(0.0f);
            dxVar = cxVar.Q;
            if (dxVar != null) {
                cxVar.e.d0(bitmap);
            }
        }
        lVar2.k();
    }

    public final ImageReceiver e0(ViewGroup viewGroup, wjc wjcVar, int[] iArr) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageReceiver f0 = f0(viewGroup.getChildAt(i), wjcVar, iArr);
            if (f0 != null) {
                return f0;
            }
        }
        return null;
    }

    public final ImageReceiver f0(View view, wjc wjcVar, int[] iArr) {
        bb9 bb9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof kw) {
            kw kwVar = (kw) view;
            if (kwVar.R != wjcVar) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return kwVar.e;
        }
        if (view instanceof cx) {
            cx cxVar = (cx) view;
            ImageReceiver imageReceiver = cxVar.e;
            TextureView textureView = cxVar.n;
            if (cxVar.P != wjcVar) {
                return null;
            }
            view.getLocationInWindow(iArr);
            l lVar = this.c;
            if (cxVar == lVar.y && (videoPlayerHolderBase = lVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    pm.z0(surface, createBitmap);
                    surface.release();
                    imageReceiver.d0(createBitmap);
                } else {
                    imageReceiver.d0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof uv) {
            ImageReceiver e0 = e0(((uv) view).a, wjcVar, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof vw) {
            ImageReceiver e02 = e0(((vw) view).b, wjcVar, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof fw) {
            bb9 bb9Var2 = ((fw) view).d;
            if (bb9Var2 == null || (f02 = f0(bb9Var2.a, wjcVar, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof iw) || (bb9Var = ((iw) view).d) == null || (f0 = f0(bb9Var.a, wjcVar, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
