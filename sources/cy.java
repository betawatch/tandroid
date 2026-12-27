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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cy extends st8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public cy(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // st8, yt8
    public final void C() {
        this.c.k();
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        fy fyVar = oVar.y0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(fyVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = oVar.y0[0].b;
        zt8Var.a = e0;
        zt8Var.e = e0.o();
        zt8Var.h = e0.y();
        zt8Var.j = oVar.N0;
        return zt8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // st8, yt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        rle rleVar;
        TextureView textureView;
        fv6 fv6Var;
        int i2;
        int childCount;
        vx vxVar;
        Bitmap bitmap;
        vx vxVar2;
        Bitmap bitmap2;
        ux uxVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                rleVar = PhotoViewer.s0().J2;
                textureView = PhotoViewer.s0().F2;
                SurfaceView surfaceView = PhotoViewer.s0().G2;
                o oVar = this.c;
                m[] mVarArr = oVar.y0;
                fv6Var = oVar.H;
                i2 = 0;
                fy fyVar = mVarArr[0].b;
                childCount = fyVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = fyVar.getChildAt(i2);
                    if (childAt instanceof ux) {
                        ux uxVar2 = (ux) childAt;
                        if (uxVar2.P == pageBlock) {
                            uxVar = uxVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (uxVar != null && rleVar != null && textureView != null) {
                    long j = uxVar.P.video_id;
                    vx vxVar3 = new vx();
                    vxVar3.a = rleVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            an.z0(surface, createBitmap);
                            surface.release();
                            vxVar3.b = createBitmap;
                        } else {
                            vxVar3.b = textureView.getBitmap();
                        }
                    }
                    uxVar.c(vxVar3);
                    fv6Var.k(j, vxVar3);
                    uxVar.n.setAlpha(0.0f);
                    vxVar2 = uxVar.Q;
                    if (vxVar2 != null && (bitmap2 = vxVar2.b) != null) {
                        uxVar.e.e0(bitmap2);
                    }
                }
                if (uxVar != null && rleVar != null && surfaceView != null) {
                    long j2 = uxVar.P.video_id;
                    vx vxVar4 = new vx();
                    vxVar4.a = rleVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        an.A0(surfaceView, createBitmap2);
                        vxVar4.b = createBitmap2;
                    }
                    uxVar.c(vxVar4);
                    fv6Var.k(j2, vxVar4);
                    uxVar.n.setAlpha(0.0f);
                    vxVar = uxVar.Q;
                    if (vxVar != null && (bitmap = vxVar.b) != null) {
                        uxVar.e.e0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        rleVar = PhotoViewer.s0().J2;
        textureView = PhotoViewer.s0().F2;
        SurfaceView surfaceView2 = PhotoViewer.s0().G2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.y0;
        fv6Var = oVar2.H;
        i2 = 0;
        fy fyVar2 = mVarArr2[0].b;
        childCount = fyVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (uxVar != null) {
            long j3 = uxVar.P.video_id;
            vx vxVar32 = new vx();
            vxVar32.a = rleVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            uxVar.c(vxVar32);
            fv6Var.k(j3, vxVar32);
            uxVar.n.setAlpha(0.0f);
            vxVar2 = uxVar.Q;
            if (vxVar2 != null) {
                uxVar.e.e0(bitmap2);
            }
        }
        if (uxVar != null) {
            long j22 = uxVar.P.video_id;
            vx vxVar42 = new vx();
            vxVar42.a = rleVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            uxVar.c(vxVar42);
            fv6Var.k(j22, vxVar42);
            uxVar.n.setAlpha(0.0f);
            vxVar = uxVar.Q;
            if (vxVar != null) {
                uxVar.e.e0(bitmap);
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
        yn9 yn9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof zw) {
            zw zwVar = (zw) view;
            if (zwVar.R != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return zwVar.e;
        }
        if (view instanceof ux) {
            ux uxVar = (ux) view;
            ImageReceiver imageReceiver = uxVar.e;
            TextureView textureView = uxVar.n;
            if (uxVar.P != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (uxVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    an.z0(surface, createBitmap);
                    surface.release();
                    imageReceiver.e0(createBitmap);
                } else {
                    imageReceiver.e0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof jw) {
            ImageReceiver e0 = e0(((jw) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof mx) {
            ImageReceiver e02 = e0(((mx) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof uw) {
            yn9 yn9Var2 = ((uw) view).d;
            if (yn9Var2 == null || (f02 = f0(yn9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof xw) || (yn9Var = ((xw) view).d) == null || (f0 = f0(yn9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
