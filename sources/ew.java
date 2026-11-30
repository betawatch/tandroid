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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ew extends gg8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public ew(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // gg8, mg8
    public final void C() {
        this.c.k();
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = oVar.v0[0].b;
        ng8Var.a = e0;
        ng8Var.e = e0.p();
        ng8Var.h = e0.z();
        ng8Var.j = oVar.K0;
        return ng8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // gg8, mg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        jjc jjcVar;
        TextureView textureView;
        ik6 ik6Var;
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
                jjcVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                ik6Var = oVar.E;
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
                if (xvVar != null && jjcVar != null && textureView != null) {
                    long j = xvVar.M.video_id;
                    yv yvVar3 = new yv();
                    yvVar3.a = jjcVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            hl.y0(surface, createBitmap);
                            surface.release();
                            yvVar3.b = createBitmap;
                        } else {
                            yvVar3.b = textureView.getBitmap();
                        }
                    }
                    xvVar.c(yvVar3);
                    ik6Var.k(j, yvVar3);
                    xvVar.n.setAlpha(0.0f);
                    yvVar2 = xvVar.N;
                    if (yvVar2 != null && (bitmap2 = yvVar2.b) != null) {
                        xvVar.e.f0(bitmap2);
                    }
                }
                if (xvVar != null && jjcVar != null && surfaceView != null) {
                    long j2 = xvVar.M.video_id;
                    yv yvVar4 = new yv();
                    yvVar4.a = jjcVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        hl.z0(surfaceView, createBitmap2);
                        yvVar4.b = createBitmap2;
                    }
                    xvVar.c(yvVar4);
                    ik6Var.k(j2, yvVar4);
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
        jjcVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        ik6Var = oVar2.E;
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
            yvVar32.a = jjcVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            xvVar.c(yvVar32);
            ik6Var.k(j3, yvVar32);
            xvVar.n.setAlpha(0.0f);
            yvVar2 = xvVar.N;
            if (yvVar2 != null) {
                xvVar.e.f0(bitmap2);
            }
        }
        if (xvVar != null) {
            long j22 = xvVar.M.video_id;
            yv yvVar42 = new yv();
            yvVar42.a = jjcVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            xvVar.c(yvVar42);
            ik6Var.k(j22, yvVar42);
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
        ba9 ba9Var;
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
                    hl.y0(surface, createBitmap);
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
            ba9 ba9Var2 = ((xu) view).d;
            if (ba9Var2 == null || (f02 = f0(ba9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof av) || (ba9Var = ((av) view).d) == null || (f0 = f0(ba9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
