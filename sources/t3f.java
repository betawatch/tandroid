// default package

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4f b;

    public /* synthetic */ t3f(a4f a4fVar, byte b) {
        this.a = b;
        this.b = a4fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a4f a4fVar = this.b;
        switch (b) {
            case 0:
                w3f w3fVar = a4fVar.j0;
                cke ckeVar = a4fVar.a;
                if (ckeVar != null && ckeVar.c0()) {
                    w3fVar.c((int) (ckeVar.S() / 1000));
                    w3fVar.x = (int) (ckeVar.J() / 1000);
                    w3fVar.invalidate();
                    an.i3(a4fVar.m0, 1000L);
                    break;
                }
                break;
            default:
                w3f w3fVar2 = a4fVar.j0;
                ImageView imageView = a4fVar.e;
                TextureView textureView = a4fVar.d;
                a4fVar.d0 = false;
                Bitmap bitmap = a4fVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    a4fVar.h = null;
                }
                a4fVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = x33.a(width, height);
                        a4fVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = a4fVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            a4fVar.h = null;
                        }
                        lk4.g(th, true);
                    }
                    if (a4fVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(a4fVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                a4fVar.b0 = true;
                a4fVar.n();
                a4fVar.o();
                a4fVar.k();
                a4fVar.m();
                ViewGroup viewGroup = (ViewGroup) w3fVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(w3fVar2);
                }
                x3f x3fVar = a4fVar.w;
                w3f w3fVar3 = a4fVar.j0;
                boolean z = a4fVar.b0;
                int i = a4fVar.k0;
                int i2 = a4fVar.l0;
                a4fVar.c.getVideoRotation();
                TextureView f = x3fVar.f(w3fVar3, z, i, i2, a4fVar.M);
                a4fVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                w3fVar2.d(false, false);
                break;
        }
    }
}
