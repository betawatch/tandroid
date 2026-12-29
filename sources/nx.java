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
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nx extends zm8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ l c;

    public nx(l lVar, List list) {
        this.c = lVar;
        this.b = list;
    }

    @Override // zm8, fn8
    public final void C() {
        this.c.k();
    }

    @Override // zm8, fn8
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        l lVar = this.c;
        qx qxVar = lVar.y0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(qxVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        gn8 gn8Var = new gn8();
        gn8Var.b = iArr[0];
        gn8Var.c = iArr[1];
        gn8Var.d = lVar.y0[0].b;
        gn8Var.a = e0;
        gn8Var.e = e0.o();
        gn8Var.h = e0.y();
        gn8Var.j = lVar.N0;
        return gn8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // zm8, fn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        yff yffVar;
        TextureView textureView;
        sp6 sp6Var;
        int i2;
        int childCount;
        hx hxVar;
        Bitmap bitmap;
        hx hxVar2;
        Bitmap bitmap2;
        gx gxVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                yffVar = PhotoViewer.s0().J2;
                textureView = PhotoViewer.s0().F2;
                SurfaceView surfaceView = PhotoViewer.s0().G2;
                l lVar = this.c;
                k[] kVarArr = lVar.y0;
                sp6Var = lVar.H;
                i2 = 0;
                qx qxVar = kVarArr[0].b;
                childCount = qxVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = qxVar.getChildAt(i2);
                    if (childAt instanceof gx) {
                        gx gxVar2 = (gx) childAt;
                        if (gxVar2.P == pageBlock) {
                            gxVar = gxVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (gxVar != null && yffVar != null && textureView != null) {
                    long j = gxVar.P.video_id;
                    hx hxVar3 = new hx();
                    hxVar3.a = yffVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            nm.z0(surface, createBitmap);
                            surface.release();
                            hxVar3.b = createBitmap;
                        } else {
                            hxVar3.b = textureView.getBitmap();
                        }
                    }
                    gxVar.c(hxVar3);
                    sp6Var.k(j, hxVar3);
                    gxVar.n.setAlpha(0.0f);
                    hxVar2 = gxVar.Q;
                    if (hxVar2 != null && (bitmap2 = hxVar2.b) != null) {
                        gxVar.e.d0(bitmap2);
                    }
                }
                if (gxVar != null && yffVar != null && surfaceView != null) {
                    long j2 = gxVar.P.video_id;
                    hx hxVar4 = new hx();
                    hxVar4.a = yffVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        nm.A0(surfaceView, createBitmap2);
                        hxVar4.b = createBitmap2;
                    }
                    gxVar.c(hxVar4);
                    sp6Var.k(j2, hxVar4);
                    gxVar.n.setAlpha(0.0f);
                    hxVar = gxVar.Q;
                    if (hxVar != null && (bitmap = hxVar.b) != null) {
                        gxVar.e.d0(bitmap);
                    }
                }
                lVar.k();
            }
        }
        pageBlock = null;
        yffVar = PhotoViewer.s0().J2;
        textureView = PhotoViewer.s0().F2;
        SurfaceView surfaceView2 = PhotoViewer.s0().G2;
        l lVar2 = this.c;
        k[] kVarArr2 = lVar2.y0;
        sp6Var = lVar2.H;
        i2 = 0;
        qx qxVar2 = kVarArr2[0].b;
        childCount = qxVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (gxVar != null) {
            long j3 = gxVar.P.video_id;
            hx hxVar32 = new hx();
            hxVar32.a = yffVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            gxVar.c(hxVar32);
            sp6Var.k(j3, hxVar32);
            gxVar.n.setAlpha(0.0f);
            hxVar2 = gxVar.Q;
            if (hxVar2 != null) {
                gxVar.e.d0(bitmap2);
            }
        }
        if (gxVar != null) {
            long j22 = gxVar.P.video_id;
            hx hxVar42 = new hx();
            hxVar42.a = yffVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            gxVar.c(hxVar42);
            sp6Var.k(j22, hxVar42);
            gxVar.n.setAlpha(0.0f);
            hxVar = gxVar.Q;
            if (hxVar != null) {
                gxVar.e.d0(bitmap);
            }
        }
        lVar2.k();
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
        mg9 mg9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof lw) {
            lw lwVar = (lw) view;
            if (lwVar.R != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return lwVar.e;
        }
        if (view instanceof gx) {
            gx gxVar = (gx) view;
            ImageReceiver imageReceiver = gxVar.e;
            TextureView textureView = gxVar.n;
            if (gxVar.P != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            l lVar = this.c;
            if (gxVar == lVar.y && (videoPlayerHolderBase = lVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    nm.z0(surface, createBitmap);
                    surface.release();
                    imageReceiver.d0(createBitmap);
                } else {
                    imageReceiver.d0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof vv) {
            ImageReceiver e0 = e0(((vv) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof yw) {
            ImageReceiver e02 = e0(((yw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof gw) {
            mg9 mg9Var2 = ((gw) view).d;
            if (mg9Var2 == null || (f02 = f0(mg9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof jw) || (mg9Var = ((jw) view).d) == null || (f0 = f0(mg9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
