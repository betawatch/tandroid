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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ew extends ye8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public ew(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // ye8, ef8
    public final void C() {
        this.c.k();
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        hw hwVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(hwVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        ff8 ff8Var = new ff8();
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = oVar.v0[0].b;
        ff8Var.a = e0;
        ff8Var.e = e0.p();
        ff8Var.h = e0.z();
        ff8Var.j = oVar.K0;
        return ff8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // ye8, ef8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        bic bicVar;
        TextureView textureView;
        ej6 ej6Var;
        int i2;
        int childCount;
        yv yvVar;
        Bitmap bitmap;
        yv yvVar2;
        Bitmap bitmap2;
        xv xvVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                bicVar = PhotoViewer.q0().G2;
                textureView = PhotoViewer.q0().C2;
                SurfaceView surfaceView = PhotoViewer.q0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                ej6Var = oVar.E;
                i2 = 0;
                hw hwVar = mVarArr[0].b;
                childCount = hwVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = hwVar.getChildAt(i2);
                    if (childAt instanceof xv) {
                        xv xvVar2 = (xv) childAt;
                        if (xvVar2.M == pageBlock) {
                            xvVar = xvVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (xvVar != null && bicVar != null && textureView != null) {
                    long j = xvVar.M.video_id;
                    yv yvVar3 = new yv();
                    yvVar3.a = bicVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            gl.y0(surface, createBitmap);
                            surface.release();
                            yvVar3.b = createBitmap;
                        } else {
                            yvVar3.b = textureView.getBitmap();
                        }
                    }
                    xvVar.c(yvVar3);
                    ej6Var.k(j, yvVar3);
                    xvVar.n.setAlpha(0.0f);
                    yvVar2 = xvVar.N;
                    if (yvVar2 != null && (bitmap2 = yvVar2.b) != null) {
                        xvVar.e.f0(bitmap2);
                    }
                }
                if (xvVar != null && bicVar != null && surfaceView != null) {
                    long j2 = xvVar.M.video_id;
                    yv yvVar4 = new yv();
                    yvVar4.a = bicVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        gl.z0(surfaceView, createBitmap2);
                        yvVar4.b = createBitmap2;
                    }
                    xvVar.c(yvVar4);
                    ej6Var.k(j2, yvVar4);
                    xvVar.n.setAlpha(0.0f);
                    yvVar = xvVar.N;
                    if (yvVar != null && (bitmap = yvVar.b) != null) {
                        xvVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        bicVar = PhotoViewer.q0().G2;
        textureView = PhotoViewer.q0().C2;
        SurfaceView surfaceView2 = PhotoViewer.q0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        ej6Var = oVar2.E;
        i2 = 0;
        hw hwVar2 = mVarArr2[0].b;
        childCount = hwVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (xvVar != null) {
            long j3 = xvVar.M.video_id;
            yv yvVar32 = new yv();
            yvVar32.a = bicVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            xvVar.c(yvVar32);
            ej6Var.k(j3, yvVar32);
            xvVar.n.setAlpha(0.0f);
            yvVar2 = xvVar.N;
            if (yvVar2 != null) {
                xvVar.e.f0(bitmap2);
            }
        }
        if (xvVar != null) {
            long j22 = xvVar.M.video_id;
            yv yvVar42 = new yv();
            yvVar42.a = bicVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            xvVar.c(yvVar42);
            ej6Var.k(j22, yvVar42);
            xvVar.n.setAlpha(0.0f);
            yvVar = xvVar.N;
            if (yvVar != null) {
                xvVar.e.f0(bitmap);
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
        v89 v89Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof cv) {
            cv cvVar = (cv) view;
            if (cvVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return cvVar.e;
        }
        if (view instanceof xv) {
            xv xvVar = (xv) view;
            ImageReceiver imageReceiver = xvVar.e;
            TextureView textureView = xvVar.n;
            if (xvVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (xvVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    gl.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.f0(createBitmap);
                } else {
                    imageReceiver.f0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof mu) {
            ImageReceiver e0 = e0(((mu) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof pv) {
            ImageReceiver e02 = e0(((pv) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof xu) {
            v89 v89Var2 = ((xu) view).d;
            if (v89Var2 == null || (f02 = f0(v89Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof av) || (v89Var = ((av) view).d) == null || (f0 = f0(v89Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
