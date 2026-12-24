// default package

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ Bitmap c;

    public /* synthetic */ ir8(PhotoViewer photoViewer, Bitmap bitmap, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Bitmap bitmap = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.g(bitmap);
                cn.g3(new ir8(photoViewer, bitmap, (byte) 5));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.g(bitmap);
                cn.g3(new ir8(photoViewer, bitmap, (byte) 4));
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.g(bitmap);
                cn.g3(new ir8(photoViewer, bitmap, (byte) 6));
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.g(bitmap);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                break;
            default:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                break;
        }
    }
}
