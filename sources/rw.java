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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rw extends ij8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public rw(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // ij8, oj8
    public final void C() {
        this.c.k();
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        uw uwVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(uwVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        pj8 pj8Var = new pj8();
        pj8Var.b = iArr[0];
        pj8Var.c = iArr[1];
        pj8Var.d = oVar.v0[0].b;
        pj8Var.a = e0;
        pj8Var.e = e0.p();
        pj8Var.h = e0.z();
        pj8Var.j = oVar.K0;
        return pj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // ij8, oj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        bnc bncVar;
        TextureView textureView;
        lm6 lm6Var;
        int i2;
        int childCount;
        lw lwVar;
        Bitmap bitmap;
        lw lwVar2;
        Bitmap bitmap2;
        kw kwVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                bncVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                lm6Var = oVar.E;
                i2 = 0;
                uw uwVar = mVarArr[0].b;
                childCount = uwVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = uwVar.getChildAt(i2);
                    if (childAt instanceof kw) {
                        kw kwVar2 = (kw) childAt;
                        if (kwVar2.M == pageBlock) {
                            kwVar = kwVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (kwVar != null && bncVar != null && textureView != null) {
                    long j = kwVar.M.video_id;
                    lw lwVar3 = new lw();
                    lwVar3.a = bncVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            pl.y0(surface, createBitmap);
                            surface.release();
                            lwVar3.b = createBitmap;
                        } else {
                            lwVar3.b = textureView.getBitmap();
                        }
                    }
                    kwVar.c(lwVar3);
                    lm6Var.k(j, lwVar3);
                    kwVar.n.setAlpha(0.0f);
                    lwVar2 = kwVar.N;
                    if (lwVar2 != null && (bitmap2 = lwVar2.b) != null) {
                        kwVar.e.f0(bitmap2);
                    }
                }
                if (kwVar != null && bncVar != null && surfaceView != null) {
                    long j2 = kwVar.M.video_id;
                    lw lwVar4 = new lw();
                    lwVar4.a = bncVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        pl.z0(surfaceView, createBitmap2);
                        lwVar4.b = createBitmap2;
                    }
                    kwVar.c(lwVar4);
                    lm6Var.k(j2, lwVar4);
                    kwVar.n.setAlpha(0.0f);
                    lwVar = kwVar.N;
                    if (lwVar != null && (bitmap = lwVar.b) != null) {
                        kwVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        bncVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        lm6Var = oVar2.E;
        i2 = 0;
        uw uwVar2 = mVarArr2[0].b;
        childCount = uwVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (kwVar != null) {
            long j3 = kwVar.M.video_id;
            lw lwVar32 = new lw();
            lwVar32.a = bncVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            kwVar.c(lwVar32);
            lm6Var.k(j3, lwVar32);
            kwVar.n.setAlpha(0.0f);
            lwVar2 = kwVar.N;
            if (lwVar2 != null) {
                kwVar.e.f0(bitmap2);
            }
        }
        if (kwVar != null) {
            long j22 = kwVar.M.video_id;
            lw lwVar42 = new lw();
            lwVar42.a = bncVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            kwVar.c(lwVar42);
            lm6Var.k(j22, lwVar42);
            kwVar.n.setAlpha(0.0f);
            lwVar = kwVar.N;
            if (lwVar != null) {
                kwVar.e.f0(bitmap);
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
        dd9 dd9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof pv) {
            pv pvVar = (pv) view;
            if (pvVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return pvVar.e;
        }
        if (view instanceof kw) {
            kw kwVar = (kw) view;
            ImageReceiver imageReceiver = kwVar.e;
            TextureView textureView = kwVar.n;
            if (kwVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (kwVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    pl.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.f0(createBitmap);
                } else {
                    imageReceiver.f0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof zu) {
            ImageReceiver e0 = e0(((zu) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof cw) {
            ImageReceiver e02 = e0(((cw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof kv) {
            dd9 dd9Var2 = ((kv) view).d;
            if (dd9Var2 == null || (f02 = f0(dd9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof nv) || (dd9Var = ((nv) view).d) == null || (f0 = f0(dd9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
