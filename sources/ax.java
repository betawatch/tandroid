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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ax extends nk8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public ax(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // nk8, uk8
    public final void C() {
        this.c.k();
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        dx dxVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(dxVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        vk8 vk8Var = new vk8();
        vk8Var.b = iArr[0];
        vk8Var.c = iArr[1];
        vk8Var.d = oVar.v0[0].b;
        vk8Var.a = e0;
        vk8Var.e = e0.p();
        vk8Var.h = e0.z();
        vk8Var.j = oVar.K0;
        return vk8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // nk8, uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        tnc tncVar;
        TextureView textureView;
        vn6 vn6Var;
        int i2;
        int childCount;
        uw uwVar;
        Bitmap bitmap;
        uw uwVar2;
        Bitmap bitmap2;
        tw twVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                tncVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                vn6Var = oVar.E;
                i2 = 0;
                dx dxVar = mVarArr[0].b;
                childCount = dxVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = dxVar.getChildAt(i2);
                    if (childAt instanceof tw) {
                        tw twVar2 = (tw) childAt;
                        if (twVar2.M == pageBlock) {
                            twVar = twVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (twVar != null && tncVar != null && textureView != null) {
                    long j = twVar.M.video_id;
                    uw uwVar3 = new uw();
                    uwVar3.a = tncVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            am.y0(surface, createBitmap);
                            surface.release();
                            uwVar3.b = createBitmap;
                        } else {
                            uwVar3.b = textureView.getBitmap();
                        }
                    }
                    twVar.c(uwVar3);
                    vn6Var.k(j, uwVar3);
                    twVar.n.setAlpha(0.0f);
                    uwVar2 = twVar.N;
                    if (uwVar2 != null && (bitmap2 = uwVar2.b) != null) {
                        twVar.e.f0(bitmap2);
                    }
                }
                if (twVar != null && tncVar != null && surfaceView != null) {
                    long j2 = twVar.M.video_id;
                    uw uwVar4 = new uw();
                    uwVar4.a = tncVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        am.z0(surfaceView, createBitmap2);
                        uwVar4.b = createBitmap2;
                    }
                    twVar.c(uwVar4);
                    vn6Var.k(j2, uwVar4);
                    twVar.n.setAlpha(0.0f);
                    uwVar = twVar.N;
                    if (uwVar != null && (bitmap = uwVar.b) != null) {
                        twVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        tncVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        vn6Var = oVar2.E;
        i2 = 0;
        dx dxVar2 = mVarArr2[0].b;
        childCount = dxVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (twVar != null) {
            long j3 = twVar.M.video_id;
            uw uwVar32 = new uw();
            uwVar32.a = tncVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            twVar.c(uwVar32);
            vn6Var.k(j3, uwVar32);
            twVar.n.setAlpha(0.0f);
            uwVar2 = twVar.N;
            if (uwVar2 != null) {
                twVar.e.f0(bitmap2);
            }
        }
        if (twVar != null) {
            long j22 = twVar.M.video_id;
            uw uwVar42 = new uw();
            uwVar42.a = tncVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            twVar.c(uwVar42);
            vn6Var.k(j22, uwVar42);
            twVar.n.setAlpha(0.0f);
            uwVar = twVar.N;
            if (uwVar != null) {
                twVar.e.f0(bitmap);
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
        ie9 ie9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof yv) {
            yv yvVar = (yv) view;
            if (yvVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return yvVar.e;
        }
        if (view instanceof tw) {
            tw twVar = (tw) view;
            ImageReceiver imageReceiver = twVar.e;
            TextureView textureView = twVar.n;
            if (twVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (twVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    am.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.f0(createBitmap);
                } else {
                    imageReceiver.f0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof iv) {
            ImageReceiver e0 = e0(((iv) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof lw) {
            ImageReceiver e02 = e0(((lw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof tv) {
            ie9 ie9Var2 = ((tv) view).d;
            if (ie9Var2 == null || (f02 = f0(ie9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof wv) || (ie9Var = ((wv) view).d) == null || (f0 = f0(ie9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
