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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qw extends bi8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public qw(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // bi8, hi8
    public final void C() {
        this.c.k();
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        tw twVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(twVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = oVar.v0[0].b;
        ii8Var.a = e0;
        ii8Var.e = e0.p();
        ii8Var.h = e0.z();
        ii8Var.j = oVar.K0;
        return ii8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        mlc mlcVar;
        TextureView textureView;
        am6 am6Var;
        int i2;
        int childCount;
        kw kwVar;
        Bitmap bitmap;
        kw kwVar2;
        Bitmap bitmap2;
        jw jwVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                mlcVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                am6Var = oVar.E;
                i2 = 0;
                tw twVar = mVarArr[0].b;
                childCount = twVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = twVar.getChildAt(i2);
                    if (childAt instanceof jw) {
                        jw jwVar2 = (jw) childAt;
                        if (jwVar2.M == pageBlock) {
                            jwVar = jwVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (jwVar != null && mlcVar != null && textureView != null) {
                    long j = jwVar.M.video_id;
                    kw kwVar3 = new kw();
                    kwVar3.a = mlcVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            ol.y0(surface, createBitmap);
                            surface.release();
                            kwVar3.b = createBitmap;
                        } else {
                            kwVar3.b = textureView.getBitmap();
                        }
                    }
                    jwVar.c(kwVar3);
                    am6Var.k(j, kwVar3);
                    jwVar.n.setAlpha(0.0f);
                    kwVar2 = jwVar.N;
                    if (kwVar2 != null && (bitmap2 = kwVar2.b) != null) {
                        jwVar.e.f0(bitmap2);
                    }
                }
                if (jwVar != null && mlcVar != null && surfaceView != null) {
                    long j2 = jwVar.M.video_id;
                    kw kwVar4 = new kw();
                    kwVar4.a = mlcVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        ol.z0(surfaceView, createBitmap2);
                        kwVar4.b = createBitmap2;
                    }
                    jwVar.c(kwVar4);
                    am6Var.k(j2, kwVar4);
                    jwVar.n.setAlpha(0.0f);
                    kwVar = jwVar.N;
                    if (kwVar != null && (bitmap = kwVar.b) != null) {
                        jwVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        mlcVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        am6Var = oVar2.E;
        i2 = 0;
        tw twVar2 = mVarArr2[0].b;
        childCount = twVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (jwVar != null) {
            long j3 = jwVar.M.video_id;
            kw kwVar32 = new kw();
            kwVar32.a = mlcVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            jwVar.c(kwVar32);
            am6Var.k(j3, kwVar32);
            jwVar.n.setAlpha(0.0f);
            kwVar2 = jwVar.N;
            if (kwVar2 != null) {
                jwVar.e.f0(bitmap2);
            }
        }
        if (jwVar != null) {
            long j22 = jwVar.M.video_id;
            kw kwVar42 = new kw();
            kwVar42.a = mlcVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            jwVar.c(kwVar42);
            am6Var.k(j22, kwVar42);
            jwVar.n.setAlpha(0.0f);
            kwVar = jwVar.N;
            if (kwVar != null) {
                jwVar.e.f0(bitmap);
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
        wb9 wb9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof ov) {
            ov ovVar = (ov) view;
            if (ovVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return ovVar.e;
        }
        if (view instanceof jw) {
            jw jwVar = (jw) view;
            ImageReceiver imageReceiver = jwVar.e;
            TextureView textureView = jwVar.n;
            if (jwVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (jwVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    ol.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.f0(createBitmap);
                } else {
                    imageReceiver.f0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof yu) {
            ImageReceiver e0 = e0(((yu) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof bw) {
            ImageReceiver e02 = e0(((bw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof jv) {
            wb9 wb9Var2 = ((jv) view).d;
            if (wb9Var2 == null || (f02 = f0(wb9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof mv) || (wb9Var = ((mv) view).d) == null || (f0 = f0(wb9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
