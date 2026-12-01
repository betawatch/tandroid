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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dw extends kh8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public dw(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // kh8, qh8
    public final void C() {
        this.c.k();
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        gw gwVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(gwVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        rh8 rh8Var = new rh8();
        rh8Var.b = iArr[0];
        rh8Var.c = iArr[1];
        rh8Var.d = oVar.v0[0].b;
        rh8Var.a = e0;
        rh8Var.e = e0.p();
        rh8Var.h = e0.z();
        rh8Var.j = oVar.K0;
        return rh8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // kh8, qh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        okc okcVar;
        TextureView textureView;
        gl6 gl6Var;
        int i2;
        int childCount;
        xv xvVar;
        Bitmap bitmap;
        xv xvVar2;
        Bitmap bitmap2;
        wv wvVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                okcVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                gl6Var = oVar.E;
                i2 = 0;
                gw gwVar = mVarArr[0].b;
                childCount = gwVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = gwVar.getChildAt(i2);
                    if (childAt instanceof wv) {
                        wv wvVar2 = (wv) childAt;
                        if (wvVar2.M == pageBlock) {
                            wvVar = wvVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (wvVar != null && okcVar != null && textureView != null) {
                    long j = wvVar.M.video_id;
                    xv xvVar3 = new xv();
                    xvVar3.a = okcVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            gl.y0(surface, createBitmap);
                            surface.release();
                            xvVar3.b = createBitmap;
                        } else {
                            xvVar3.b = textureView.getBitmap();
                        }
                    }
                    wvVar.c(xvVar3);
                    gl6Var.k(j, xvVar3);
                    wvVar.n.setAlpha(0.0f);
                    xvVar2 = wvVar.N;
                    if (xvVar2 != null && (bitmap2 = xvVar2.b) != null) {
                        wvVar.e.f0(bitmap2);
                    }
                }
                if (wvVar != null && okcVar != null && surfaceView != null) {
                    long j2 = wvVar.M.video_id;
                    xv xvVar4 = new xv();
                    xvVar4.a = okcVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        gl.z0(surfaceView, createBitmap2);
                        xvVar4.b = createBitmap2;
                    }
                    wvVar.c(xvVar4);
                    gl6Var.k(j2, xvVar4);
                    wvVar.n.setAlpha(0.0f);
                    xvVar = wvVar.N;
                    if (xvVar != null && (bitmap = xvVar.b) != null) {
                        wvVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        okcVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        gl6Var = oVar2.E;
        i2 = 0;
        gw gwVar2 = mVarArr2[0].b;
        childCount = gwVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (wvVar != null) {
            long j3 = wvVar.M.video_id;
            xv xvVar32 = new xv();
            xvVar32.a = okcVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            wvVar.c(xvVar32);
            gl6Var.k(j3, xvVar32);
            wvVar.n.setAlpha(0.0f);
            xvVar2 = wvVar.N;
            if (xvVar2 != null) {
                wvVar.e.f0(bitmap2);
            }
        }
        if (wvVar != null) {
            long j22 = wvVar.M.video_id;
            xv xvVar42 = new xv();
            xvVar42.a = okcVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            wvVar.c(xvVar42);
            gl6Var.k(j22, xvVar42);
            wvVar.n.setAlpha(0.0f);
            xvVar = wvVar.N;
            if (xvVar != null) {
                wvVar.e.f0(bitmap);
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
        db9 db9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof bv) {
            bv bvVar = (bv) view;
            if (bvVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return bvVar.e;
        }
        if (view instanceof wv) {
            wv wvVar = (wv) view;
            ImageReceiver imageReceiver = wvVar.e;
            TextureView textureView = wvVar.n;
            if (wvVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (wvVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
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
        if (view instanceof lu) {
            ImageReceiver e0 = e0(((lu) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof ov) {
            ImageReceiver e02 = e0(((ov) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof wu) {
            db9 db9Var2 = ((wu) view).d;
            if (db9Var2 == null || (f02 = f0(db9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof zu) || (db9Var = ((zu) view).d) == null || (f0 = f0(db9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
