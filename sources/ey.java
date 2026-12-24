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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ey extends wt8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public ey(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // wt8, cu8
    public final void C() {
        this.c.k();
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        hy hyVar = oVar.y0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(hyVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = oVar.y0[0].b;
        du8Var.a = e0;
        du8Var.e = e0.o();
        du8Var.h = e0.y();
        du8Var.j = oVar.N0;
        return du8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // wt8, cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        m2d m2dVar;
        TextureView textureView;
        mv6 mv6Var;
        int i2;
        int childCount;
        xx xxVar;
        Bitmap bitmap;
        xx xxVar2;
        Bitmap bitmap2;
        wx wxVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                m2dVar = PhotoViewer.r0().J2;
                textureView = PhotoViewer.r0().F2;
                SurfaceView surfaceView = PhotoViewer.r0().G2;
                o oVar = this.c;
                m[] mVarArr = oVar.y0;
                mv6Var = oVar.H;
                i2 = 0;
                hy hyVar = mVarArr[0].b;
                childCount = hyVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = hyVar.getChildAt(i2);
                    if (childAt instanceof wx) {
                        wx wxVar2 = (wx) childAt;
                        if (wxVar2.P == pageBlock) {
                            wxVar = wxVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (wxVar != null && m2dVar != null && textureView != null) {
                    long j = wxVar.P.video_id;
                    xx xxVar3 = new xx();
                    xxVar3.a = m2dVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            cn.z0(surface, createBitmap);
                            surface.release();
                            xxVar3.b = createBitmap;
                        } else {
                            xxVar3.b = textureView.getBitmap();
                        }
                    }
                    wxVar.c(xxVar3);
                    mv6Var.k(j, xxVar3);
                    wxVar.n.setAlpha(0.0f);
                    xxVar2 = wxVar.Q;
                    if (xxVar2 != null && (bitmap2 = xxVar2.b) != null) {
                        wxVar.e.e0(bitmap2);
                    }
                }
                if (wxVar != null && m2dVar != null && surfaceView != null) {
                    long j2 = wxVar.P.video_id;
                    xx xxVar4 = new xx();
                    xxVar4.a = m2dVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        cn.A0(surfaceView, createBitmap2);
                        xxVar4.b = createBitmap2;
                    }
                    wxVar.c(xxVar4);
                    mv6Var.k(j2, xxVar4);
                    wxVar.n.setAlpha(0.0f);
                    xxVar = wxVar.Q;
                    if (xxVar != null && (bitmap = xxVar.b) != null) {
                        wxVar.e.e0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        m2dVar = PhotoViewer.r0().J2;
        textureView = PhotoViewer.r0().F2;
        SurfaceView surfaceView2 = PhotoViewer.r0().G2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.y0;
        mv6Var = oVar2.H;
        i2 = 0;
        hy hyVar2 = mVarArr2[0].b;
        childCount = hyVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (wxVar != null) {
            long j3 = wxVar.P.video_id;
            xx xxVar32 = new xx();
            xxVar32.a = m2dVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            wxVar.c(xxVar32);
            mv6Var.k(j3, xxVar32);
            wxVar.n.setAlpha(0.0f);
            xxVar2 = wxVar.Q;
            if (xxVar2 != null) {
                wxVar.e.e0(bitmap2);
            }
        }
        if (wxVar != null) {
            long j22 = wxVar.P.video_id;
            xx xxVar42 = new xx();
            xxVar42.a = m2dVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            wxVar.c(xxVar42);
            mv6Var.k(j22, xxVar42);
            wxVar.n.setAlpha(0.0f);
            xxVar = wxVar.Q;
            if (xxVar != null) {
                wxVar.e.e0(bitmap);
            }
        }
        oVar2.k();
    }

    public final ImageReceiver e0(ViewGroup viewGroup, TL_iv.PageBlock pageBlock, int[] iArr) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageReceiver f0 = f0(viewGroup.getChildAt(i), pageBlock, iArr);
            if (f0 != null) {
                return f0;
            }
        }
        return null;
    }

    public final ImageReceiver f0(View view, TL_iv.PageBlock pageBlock, int[] iArr) {
        eo9 eo9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof bx) {
            bx bxVar = (bx) view;
            if (bxVar.R != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return bxVar.e;
        }
        if (view instanceof wx) {
            wx wxVar = (wx) view;
            ImageReceiver imageReceiver = wxVar.e;
            TextureView textureView = wxVar.n;
            if (wxVar.P != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (wxVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    cn.z0(surface, createBitmap);
                    surface.release();
                    imageReceiver.e0(createBitmap);
                } else {
                    imageReceiver.e0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof lw) {
            ImageReceiver e0 = e0(((lw) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof ox) {
            ImageReceiver e02 = e0(((ox) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof ww) {
            eo9 eo9Var2 = ((ww) view).d;
            if (eo9Var2 == null || (f02 = f0(eo9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof zw) || (eo9Var = ((zw) view).d) == null || (f0 = f0(eo9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
