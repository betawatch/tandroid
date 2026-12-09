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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bx extends xk8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public bx(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // xk8, dl8
    public final void C() {
        this.c.k();
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        ex exVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(exVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = oVar.v0[0].b;
        el8Var.a = e0;
        el8Var.e = e0.p();
        el8Var.h = e0.z();
        el8Var.j = oVar.K0;
        return el8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // xk8, dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        doc docVar;
        TextureView textureView;
        wn6 wn6Var;
        int i2;
        int childCount;
        vw vwVar;
        Bitmap bitmap;
        vw vwVar2;
        Bitmap bitmap2;
        uw uwVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                docVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                wn6Var = oVar.E;
                i2 = 0;
                ex exVar = mVarArr[0].b;
                childCount = exVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = exVar.getChildAt(i2);
                    if (childAt instanceof uw) {
                        uw uwVar2 = (uw) childAt;
                        if (uwVar2.M == pageBlock) {
                            uwVar = uwVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (uwVar != null && docVar != null && textureView != null) {
                    long j = uwVar.M.video_id;
                    vw vwVar3 = new vw();
                    vwVar3.a = docVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            bm.y0(surface, createBitmap);
                            surface.release();
                            vwVar3.b = createBitmap;
                        } else {
                            vwVar3.b = textureView.getBitmap();
                        }
                    }
                    uwVar.c(vwVar3);
                    wn6Var.k(j, vwVar3);
                    uwVar.n.setAlpha(0.0f);
                    vwVar2 = uwVar.N;
                    if (vwVar2 != null && (bitmap2 = vwVar2.b) != null) {
                        uwVar.e.f0(bitmap2);
                    }
                }
                if (uwVar != null && docVar != null && surfaceView != null) {
                    long j2 = uwVar.M.video_id;
                    vw vwVar4 = new vw();
                    vwVar4.a = docVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        bm.z0(surfaceView, createBitmap2);
                        vwVar4.b = createBitmap2;
                    }
                    uwVar.c(vwVar4);
                    wn6Var.k(j2, vwVar4);
                    uwVar.n.setAlpha(0.0f);
                    vwVar = uwVar.N;
                    if (vwVar != null && (bitmap = vwVar.b) != null) {
                        uwVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        docVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        wn6Var = oVar2.E;
        i2 = 0;
        ex exVar2 = mVarArr2[0].b;
        childCount = exVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (uwVar != null) {
            long j3 = uwVar.M.video_id;
            vw vwVar32 = new vw();
            vwVar32.a = docVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            uwVar.c(vwVar32);
            wn6Var.k(j3, vwVar32);
            uwVar.n.setAlpha(0.0f);
            vwVar2 = uwVar.N;
            if (vwVar2 != null) {
                uwVar.e.f0(bitmap2);
            }
        }
        if (uwVar != null) {
            long j22 = uwVar.M.video_id;
            vw vwVar42 = new vw();
            vwVar42.a = docVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            uwVar.c(vwVar42);
            wn6Var.k(j22, vwVar42);
            uwVar.n.setAlpha(0.0f);
            vwVar = uwVar.N;
            if (vwVar != null) {
                uwVar.e.f0(bitmap);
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
        re9 re9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof zv) {
            zv zvVar = (zv) view;
            if (zvVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return zvVar.e;
        }
        if (view instanceof uw) {
            uw uwVar = (uw) view;
            ImageReceiver imageReceiver = uwVar.e;
            TextureView textureView = uwVar.n;
            if (uwVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (uwVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    bm.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.f0(createBitmap);
                } else {
                    imageReceiver.f0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof jv) {
            ImageReceiver e0 = e0(((jv) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof mw) {
            ImageReceiver e02 = e0(((mw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof uv) {
            re9 re9Var2 = ((uv) view).d;
            if (re9Var2 == null || (f02 = f0(re9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof xv) || (re9Var = ((xv) view).d) == null || (f0 = f0(re9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
