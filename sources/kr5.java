// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class kr5 implements kv4, gl4, ed, xt2, ao6 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kr5(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ void f() {
        throw new AssertionError();
    }

    public static /* synthetic */ void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void i(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void n() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    @Override // ao6
    public final int a(Object obj) {
        String str = ((sn6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // kv4
    public final Object j(Object obj) {
        switch (this.a) {
            case 3:
                int M = gl.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(gl.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(pqb.w0(null, pqb.d6, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 4:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = gl.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            case 7:
                String str = LaunchActivity.C1;
                return new kk6();
            case 28:
                return new TLRPC.TL_messageEntityBold();
            default:
                return new TLRPC.TL_messageEntityItalic();
        }
    }

    @Override // gl4
    public final boolean run() {
        String str = LaunchActivity.C1;
        return kha.r.length() > 0 && !kha.z;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 10:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }
}
