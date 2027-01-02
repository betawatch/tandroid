// default package

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b7g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i7g b;

    public /* synthetic */ b7g(i7g i7gVar, byte b) {
        this.a = b;
        this.b = i7gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i7g i7gVar = this.b;
        switch (b) {
            case 0:
                e7g e7gVar = i7gVar.j0;
                aof aofVar = i7gVar.a;
                if (aofVar != null && aofVar.c0()) {
                    e7gVar.c((int) (aofVar.S() / 1000));
                    e7gVar.x = (int) (aofVar.J() / 1000);
                    e7gVar.invalidate();
                    pm.i3(i7gVar.m0, 1000L);
                    break;
                }
                break;
            default:
                e7g e7gVar2 = i7gVar.j0;
                ImageView imageView = i7gVar.e;
                TextureView textureView = i7gVar.d;
                i7gVar.d0 = false;
                Bitmap bitmap = i7gVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    i7gVar.h = null;
                }
                i7gVar.W = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = py2.a(width, height);
                        i7gVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = i7gVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            i7gVar.h = null;
                        }
                        xc4.g(th, true);
                    }
                    if (i7gVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(i7gVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                i7gVar.b0 = true;
                i7gVar.n();
                i7gVar.o();
                i7gVar.k();
                i7gVar.m();
                ViewGroup viewGroup = (ViewGroup) e7gVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(e7gVar2);
                }
                f7g f7gVar = i7gVar.w;
                e7g e7gVar3 = i7gVar.j0;
                boolean z = i7gVar.b0;
                int i = i7gVar.k0;
                int i2 = i7gVar.l0;
                i7gVar.c.getVideoRotation();
                TextureView f = f7gVar.f(e7gVar3, z, i, i2, i7gVar.M);
                i7gVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                e7gVar2.d(false, false);
                break;
        }
    }
}
