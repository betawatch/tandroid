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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dx extends js8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public dx(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // js8, ps8
    public final void C() {
        this.c.k();
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        gx gxVar = oVar.y0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(gxVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        qs8 qs8Var = new qs8();
        qs8Var.b = iArr[0];
        qs8Var.c = iArr[1];
        qs8Var.d = oVar.y0[0].b;
        qs8Var.a = e0;
        qs8Var.e = e0.o();
        qs8Var.h = e0.y();
        qs8Var.j = oVar.N0;
        return qs8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // js8, ps8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        b0d b0dVar;
        TextureView textureView;
        cu6 cu6Var;
        int i2;
        int childCount;
        xw xwVar;
        Bitmap bitmap;
        xw xwVar2;
        Bitmap bitmap2;
        ww wwVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                b0dVar = PhotoViewer.q0().J2;
                textureView = PhotoViewer.q0().F2;
                SurfaceView surfaceView = PhotoViewer.q0().G2;
                o oVar = this.c;
                m[] mVarArr = oVar.y0;
                cu6Var = oVar.H;
                i2 = 0;
                gx gxVar = mVarArr[0].b;
                childCount = gxVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = gxVar.getChildAt(i2);
                    if (childAt instanceof ww) {
                        ww wwVar2 = (ww) childAt;
                        if (wwVar2.P == pageBlock) {
                            wwVar = wwVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (wwVar != null && b0dVar != null && textureView != null) {
                    long j = wwVar.P.video_id;
                    xw xwVar3 = new xw();
                    xwVar3.a = b0dVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            cm.y0(surface, createBitmap);
                            surface.release();
                            xwVar3.b = createBitmap;
                        } else {
                            xwVar3.b = textureView.getBitmap();
                        }
                    }
                    wwVar.c(xwVar3);
                    cu6Var.k(j, xwVar3);
                    wwVar.n.setAlpha(0.0f);
                    xwVar2 = wwVar.Q;
                    if (xwVar2 != null && (bitmap2 = xwVar2.b) != null) {
                        wwVar.e.e0(bitmap2);
                    }
                }
                if (wwVar != null && b0dVar != null && surfaceView != null) {
                    long j2 = wwVar.P.video_id;
                    xw xwVar4 = new xw();
                    xwVar4.a = b0dVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        cm.z0(surfaceView, createBitmap2);
                        xwVar4.b = createBitmap2;
                    }
                    wwVar.c(xwVar4);
                    cu6Var.k(j2, xwVar4);
                    wwVar.n.setAlpha(0.0f);
                    xwVar = wwVar.Q;
                    if (xwVar != null && (bitmap = xwVar.b) != null) {
                        wwVar.e.e0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        b0dVar = PhotoViewer.q0().J2;
        textureView = PhotoViewer.q0().F2;
        SurfaceView surfaceView2 = PhotoViewer.q0().G2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.y0;
        cu6Var = oVar2.H;
        i2 = 0;
        gx gxVar2 = mVarArr2[0].b;
        childCount = gxVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (wwVar != null) {
            long j3 = wwVar.P.video_id;
            xw xwVar32 = new xw();
            xwVar32.a = b0dVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            wwVar.c(xwVar32);
            cu6Var.k(j3, xwVar32);
            wwVar.n.setAlpha(0.0f);
            xwVar2 = wwVar.Q;
            if (xwVar2 != null) {
                wwVar.e.e0(bitmap2);
            }
        }
        if (wwVar != null) {
            long j22 = wwVar.P.video_id;
            xw xwVar42 = new xw();
            xwVar42.a = b0dVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            wwVar.c(xwVar42);
            cu6Var.k(j22, xwVar42);
            wwVar.n.setAlpha(0.0f);
            xwVar = wwVar.Q;
            if (xwVar != null) {
                wwVar.e.e0(bitmap);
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
        lm9 lm9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof bw) {
            bw bwVar = (bw) view;
            if (bwVar.R != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return bwVar.e;
        }
        if (view instanceof ww) {
            ww wwVar = (ww) view;
            ImageReceiver imageReceiver = wwVar.e;
            TextureView textureView = wwVar.n;
            if (wwVar.P != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (wwVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    cm.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.e0(createBitmap);
                } else {
                    imageReceiver.e0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof lv) {
            ImageReceiver e0 = e0(((lv) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof ow) {
            ImageReceiver e02 = e0(((ow) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof wv) {
            lm9 lm9Var2 = ((wv) view).d;
            if (lm9Var2 == null || (f02 = f0(lm9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof zv) || (lm9Var = ((zv) view).d) == null || (f0 = f0(lm9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
