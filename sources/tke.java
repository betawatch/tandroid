// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tke extends FrameLayout implements ja8, m28 {
    public static final float[] f0 = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public final int H;
    public final byte I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public qp2 P;
    public final rke Q;
    public final TextureView R;
    public final m6a S;
    public final bh1 T;
    public float U;
    public final ndb V;
    public final f7b W;
    public final czb a;
    public zr5 a0;
    public final Paint b;
    public final la b0;
    public final Paint c;
    public final TLRPC.Document c0;
    private final Path d;
    public int d0;
    private final Path e;
    public long e0;
    private final Path f;
    public final RectF h;
    public final boolean n;
    public File r;
    public float s;
    public final String w;
    public final ImageReceiver x;
    public u6e y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tke(Context context, czb czbVar, int i, int i2, bqd bqdVar) {
        super(context);
        boolean[] zArr;
        byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new Path();
        this.e = new Path();
        this.f = new Path();
        this.h = new RectF();
        this.n = false;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.x = imageReceiver;
        this.H = i;
        this.I = i2;
        this.a = czbVar;
        paint.setColor(-16777216);
        paint2.setColor(TLObject.FLAG_31);
        imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = c57.e0(i).H;
        String x0 = PremiumPreviewFragment.x0(i2);
        if (tL_help_premiumPromo != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= tL_help_premiumPromo.video_sections.size()) {
                    i3 = -1;
                    break;
                } else if (tL_help_premiumPromo.video_sections.get(i3).equals(x0)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                TLRPC.Document document = tL_help_premiumPromo.videos.get(i3);
                ske skeVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.S = new m6a(getResources(), lz5.B("b", document.thumbs.get(i4).bytes));
                        ch1 ch1Var = new ch1();
                        ch1Var.m = 4.0f;
                        ch1Var.g = 3.5f;
                        ch1Var.l = true;
                        czb czbVar2 = this.a;
                        ch1Var.o = this;
                        this.T = new bh1(ch1Var, czbVar2);
                        skeVar = new ske(this, this.S, this.T);
                        skeVar.x = true;
                    }
                }
                this.w = gk4.t(null, document);
                zArr = null;
                this.x.c0(null, null, skeVar, null, tL_help_premiumPromo, 1);
                gk4.I(this.H).a0(document, tL_help_premiumPromo, 3, 0);
                this.c0 = document;
                Utilities.e.b(new hfe((Object) this, (Object) document, (byte) 17));
                if (i2 != 1) {
                    la laVar = new la(b);
                    laVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    laVar.d = bitmapArr;
                    laVar.e = new Rect();
                    laVar.h = new Paint();
                    this.b0 = laVar;
                    laVar.b = an.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(an.r1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(laVar.b);
                    textPaint.setColor(fr2.p(fqd.v0(zArr, fqd.Ik, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = laVar.b;
                        bitmapArr[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(bitmapArr[i5]).drawText(Character.toString((char) i6), r13 >> 1, laVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == 3 || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    ndb ndbVar = new ndb(40);
                    this.V = ndbVar;
                    ndbVar.o = 3.0f;
                    ndbVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        ndbVar.r = (byte) 14;
                        ndbVar.s = (byte) 18;
                        ndbVar.t = (byte) 18;
                    } else {
                        ndbVar.r = (byte) 14;
                        ndbVar.s = (byte) 16;
                        ndbVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        ndbVar.G = true;
                    }
                    ndbVar.w = 0.98f;
                    ndbVar.v = 0.98f;
                    ndbVar.u = 0.98f;
                    ndbVar.o = 4.0f;
                    ndbVar.O = bqdVar;
                    ndbVar.P = fqd.Ik;
                    ndbVar.c();
                } else if (i2 == 2) {
                    f7b f7bVar = new f7b();
                    this.W = f7bVar;
                    ArrayList arrayList = f7bVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new e7b(f7bVar));
                        }
                    }
                    int p = fr2.p(fqd.v0(zArr, fqd.Ik, false), 80);
                    if (f7bVar.g != p) {
                        f7bVar.g = p;
                        f7bVar.c.setColor(p);
                    }
                } else if (i2 == 13) {
                    zr5 zr5Var = new zr5();
                    this.a0 = zr5Var;
                    ArrayList arrayList2 = zr5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new yr5(zr5Var));
                        }
                    }
                } else {
                    ndb ndbVar2 = new ndb(pwa.o() == 2 ? 800 : pwa.o() == 1 ? 400 : 100);
                    this.V = ndbVar2;
                    ndbVar2.O = bqdVar;
                    ndbVar2.P = fqd.Ik;
                    ndbVar2.r = (byte) 4;
                    ndbVar2.w = 0.98f;
                    ndbVar2.v = 0.98f;
                    ndbVar2.u = 0.98f;
                    ndbVar2.G = true;
                    ndbVar2.o = 4.0f;
                    ndbVar2.H = true;
                    ndbVar2.J = true;
                    ndbVar2.L = false;
                    ndbVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.n = true;
                }
                rke rkeVar = new rke(this, context);
                this.Q = rkeVar;
                rkeVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.R = textureView;
                rkeVar.addView(textureView);
                setWillNotDraw(false);
                addView(rkeVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.n = true;
        rke rkeVar2 = new rke(this, context);
        this.Q = rkeVar2;
        rkeVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.R = textureView2;
        rkeVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(rkeVar2);
    }

    public static void a(Path path, RectF rectF, float f, float f2, boolean z) {
        float f3 = f2 * 45.0f;
        float f4 = (1.0f - f2) * 90.0f;
        double radians = Math.toRadians(f3);
        float f5 = (f2 + 1.0f) * f;
        double d = f;
        float sin = (float) (Math.sin(Math.toRadians(f4 / 2.0f)) * d * 1.4142135623730951d);
        float cos = (float) (Math.cos(radians) * Math.tan(radians / 2.0d) * d);
        float tan = (float) (Math.tan(radians) * cos);
        float f6 = (((f5 - sin) - cos) - tan) / 3.0f;
        float f7 = f5 - (f6 * 2.0f);
        float f8 = f7 - f6;
        float f9 = f8 - cos;
        float f10 = rectF.left;
        float f11 = rectF.right;
        float f12 = rectF.top;
        path.rewind();
        path.moveTo(f10, rectF.bottom);
        float f13 = f12 + f5;
        path.lineTo(f10, f13);
        float f14 = f12 + f7;
        float f15 = f12 + f8;
        path.cubicTo(f10, f14, f10, f15, f10 + tan, f12 + f9);
        float f16 = f * 2.0f;
        float f17 = f12 + f16;
        path.arcTo(new RectF(f10, f12, f10 + f16, f17), 180.0f + f3, f4);
        path.cubicTo(f10 + f8, f12, f10 + f7, f12, f10 + f5, f12);
        path.lineTo(f11 - f5, f12);
        path.cubicTo(f11 - f7, f12, f11 - f8, f12, f11 - f9, f12 + tan);
        path.arcTo(new RectF(f11 - f16, f12, f11, f17), f3 + 270.0f, f4);
        path.cubicTo(f11, f15, f11, f14, f11, f13);
        path.lineTo(f11, rectF.bottom);
        path.close();
        if (z) {
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, -1.0f, 0.0f, rectF.centerY());
            path.transform(matrix);
        }
    }

    public final void b() {
        File file = this.r;
        if ((file != null && file.exists()) || pwa.v0) {
            File file2 = this.r;
            if (file2 == null || !file2.exists()) {
                this.s = 0.6666667f;
            } else {
                if ((q28.e().p & 512) != 0) {
                    u6e u6eVar = this.y;
                    if (u6eVar != null) {
                        an.r(u6eVar);
                    }
                    u6e u6eVar2 = new u6e(this, (byte) 21);
                    this.y = u6eVar2;
                    an.i3(u6eVar2, 300L);
                    return;
                }
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(this.r));
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    mediaMetadataRetriever.release();
                    this.s = parseInt / parseInt2;
                } catch (Exception unused) {
                    this.s = 0.6666667f;
                }
            }
            if (this.M) {
                c();
            }
        }
        this.y = null;
    }

    public final void c() {
        Uri uri;
        TLRPC.Document document = this.c0;
        int i = this.H;
        if ((this.r != null || pwa.v0) && this.P == null) {
            this.Q.a(this.s, 0);
            qp2 qp2Var = new qp2(this, (byte) 1);
            this.P = qp2Var;
            TextureView textureView = this.R;
            qp2Var.with(textureView);
            File file = this.r;
            if (file == null || !file.exists()) {
                try {
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(i);
                    sb.append("&id=");
                    sb.append(document.id);
                    sb.append("&hash=");
                    sb.append(document.access_hash);
                    sb.append("&dc=");
                    sb.append(document.dc_id);
                    sb.append("&size=");
                    sb.append(document.size);
                    sb.append("&mime=");
                    sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
                    sb.append("&rid=");
                    sb.append(gk4.I(i).H(c57.e0(i).H));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(gk4.D(document), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr = document.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    sb.append(Utilities.f(bArr));
                    uri = Uri.parse("tg://" + this.w + sb.toString());
                } catch (Exception unused) {
                    uri = null;
                }
            } else {
                uri = Uri.fromFile(this.r);
            }
            if (uri == null) {
                return;
            }
            this.P.preparePlayer(uri, false, 1.0f);
            if (!this.N) {
                this.x.w0();
                textureView.setAlpha(0.0f);
            }
            this.P.seekTo(this.e0 + 60);
            this.P.play();
        }
    }

    public final void d() {
        boolean z = this.J && this.K;
        if (this.L != z) {
            this.L = z;
            ImageReceiver imageReceiver = this.x;
            if (z) {
                imageReceiver.H();
            } else {
                imageReceiver.J();
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.a2) {
            String str = (String) objArr[0];
            String str2 = this.w;
            if (str2 == null || !str2.equals(str)) {
                return;
            }
            this.r = (File) objArr[1];
            b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0066, code lost:
    
        if (r9.length != (r7 + 1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if (r8[0].length == (r4 + 1)) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d7  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        long j;
        long j2;
        int i2;
        int min;
        int max;
        int i3;
        la laVar;
        int i4;
        int i5;
        m6a m6aVar;
        bh1 bh1Var;
        la laVar2 = this.b0;
        f7b f7bVar = this.W;
        int i6 = 1;
        int i7 = 0;
        ndb ndbVar = this.V;
        if (ndbVar != null || f7bVar != null || this.a0 != null || laVar2 != null) {
            float f4 = 0.5f;
            if (this.O < 0.5f) {
                float f5 = 1.0f;
                float pow = (float) Math.pow(1.0f - r8, 2.0d);
                canvas.save();
                canvas.scale(pow, pow, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (laVar2 != null) {
                    Rect rect = (Rect) laVar2.e;
                    int width = rect.width() / laVar2.b;
                    int height = rect.height() / laVar2.b;
                    if (width != 0 && height != 0) {
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList[] arrayListArr = (ArrayList[]) laVar2.f;
                        int i8 = 4;
                        if (arrayListArr != null) {
                            f3 = 150.0f;
                        } else {
                            f3 = 150.0f;
                        }
                        laVar2.f = new ArrayList[width + 1];
                        int i9 = 0;
                        while (i9 <= width) {
                            ((ArrayList[]) laVar2.f)[i9] = new ArrayList();
                            uy6 uy6Var = new uy6();
                            i9f i9fVar = Utilities.c;
                            uy6Var.a = Math.abs(((int) i9fVar.nextLong()) % height);
                            uy6Var.c = currentTimeMillis;
                            uy6Var.b = Math.abs(((int) i9fVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) laVar2.f)[i9].add(uy6Var);
                            i9++;
                            f5 = f5;
                        }
                        float f6 = f5;
                        ty6[][] ty6VarArr = (ty6[][]) laVar2.g;
                        if (ty6VarArr != null) {
                            j = 150;
                            if (ty6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        laVar2.g = new ty6[width + 1][];
                        for (int i10 = 0; i10 <= width; i10++) {
                            ((ty6[][]) laVar2.g)[i10] = new ty6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                ty6[][] ty6VarArr2 = (ty6[][]) laVar2.g;
                                ty6[] ty6VarArr3 = ty6VarArr2[i10];
                                ty6 ty6Var = new ty6();
                                ty6Var.d = laVar2;
                                ty6VarArr3[i11] = ty6Var;
                                ty6 ty6Var2 = ty6VarArr2[i10][i11];
                                ty6Var2.getClass();
                                i9f i9fVar2 = Utilities.c;
                                ty6Var2.b = Math.abs(((int) i9fVar2.nextLong()) % 16);
                                ty6Var2.c = Math.abs(((int) i9fVar2.nextLong()) % 16);
                                ty6Var2.a = Math.abs(((int) i9fVar2.nextLong()) % q28.W4) + currentTimeMillis + j;
                                i11++;
                                i8 = i8;
                            }
                        }
                        int i12 = i8;
                        int i13 = 0;
                        while (i13 <= width) {
                            ArrayList arrayList = ((ArrayList[]) laVar2.f)[i13];
                            int i14 = i7;
                            while (i14 < arrayList.size()) {
                                uy6 uy6Var2 = (uy6) arrayList.get(i14);
                                if (currentTimeMillis - uy6Var2.c > 50) {
                                    int i15 = uy6Var2.a + i6;
                                    uy6Var2.a = i15;
                                    uy6Var2.c = currentTimeMillis;
                                    if (i15 - uy6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            uy6Var2.a = i7;
                                            uy6Var2.c = currentTimeMillis;
                                            uy6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(uy6Var2);
                                            i14--;
                                        }
                                    }
                                    if (uy6Var2.a > uy6Var2.b && i14 == arrayList.size() - i6) {
                                        i9f i9fVar3 = Utilities.c;
                                        int i16 = i12;
                                        if (Math.abs(i9fVar3.nextInt(i16)) == 0) {
                                            i2 = i6;
                                            uy6 uy6Var3 = new uy6();
                                            uy6Var3.a = i7;
                                            uy6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            uy6Var3.b = Math.abs(((int) i9fVar3.nextLong()) % 6) + i16;
                                            arrayList.add(uy6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(uy6Var2.a, height + 1);
                                        max = Math.max(i7, uy6Var2.a - uy6Var2.b);
                                        while (max < min) {
                                            int i17 = laVar2.b;
                                            float f7 = i17 * i13;
                                            float f8 = i17 * max;
                                            if (((RectF) laVar2.c).contains(f7, f8)) {
                                                i3 = i13;
                                                laVar = laVar2;
                                                i4 = height;
                                                i5 = min;
                                            } else {
                                                float i18 = Utilities.i(((f6 - ((uy6Var2.a - max) / (uy6Var2.b - 1))) * 0.8f) + 0.2f, f6, 0.0f);
                                                ty6 ty6Var3 = ((ty6[][]) laVar2.g)[i13][max];
                                                la laVar3 = (la) ty6Var3.d;
                                                i3 = i13;
                                                laVar = laVar2;
                                                long j3 = ty6Var3.a - j2;
                                                i4 = height;
                                                if (j3 < j) {
                                                    float i19 = Utilities.i(1.0f - (j3 / f3), 1.0f, 0.0f);
                                                    Paint paint = (Paint) laVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) laVar3.d;
                                                    i5 = min;
                                                    paint.setAlpha((int) jl4.h(1.0f, i19, i18, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[ty6Var3.b], f7, f8, paint);
                                                    paint.setAlpha((int) (i18 * i19 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[ty6Var3.c], f7, f8, paint);
                                                    paint.setAlpha(q28.d4);
                                                    if (i19 >= 1.0f) {
                                                        ty6Var3.b = ty6Var3.c;
                                                        ty6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        ty6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % q28.W4) + j;
                                                    }
                                                } else {
                                                    i5 = min;
                                                    ((Paint) laVar3.h).setAlpha((int) (i18 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) laVar3.d)[ty6Var3.b], f7, f8, (Paint) laVar3.h);
                                                }
                                            }
                                            max++;
                                            laVar2 = laVar;
                                            i13 = i3;
                                            height = i4;
                                            min = i5;
                                            f6 = 1.0f;
                                        }
                                        i14++;
                                        i6 = i2;
                                        currentTimeMillis = j2;
                                        i7 = 0;
                                        f6 = 1.0f;
                                        i12 = 4;
                                    }
                                }
                                j2 = currentTimeMillis;
                                i2 = i6;
                                min = Math.min(uy6Var2.a, height + 1);
                                max = Math.max(i7, uy6Var2.a - uy6Var2.b);
                                while (max < min) {
                                }
                                i14++;
                                i6 = i2;
                                currentTimeMillis = j2;
                                i7 = 0;
                                f6 = 1.0f;
                                i12 = 4;
                            }
                            i13++;
                            i7 = 0;
                            f6 = 1.0f;
                            i12 = 4;
                        }
                    }
                    i = i6;
                } else {
                    i = 1;
                    if (ndbVar != null) {
                        ndbVar.d(canvas);
                    } else if (f7bVar != null) {
                        Paint paint2 = f7bVar.c;
                        if (this.P != null) {
                            float i20 = Utilities.i(r5.getCurrentPosition() / this.P.getDuration(), 1.0f, 0.0f);
                            int i21 = (int) (i20 / 0.11111111f);
                            int i22 = i21 + 1;
                            float c = w50.c(i21, 0.11111111f, i20, 0.11111111f);
                            float[] fArr = f0;
                            f2 = i22 < 10 ? (fArr[i22] * c) + ((1.0f - c) * fArr[i21]) : fArr[i21];
                        } else {
                            f2 = 0.2f;
                        }
                        f7bVar.f = (((1.0f - Utilities.i(this.O / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f2;
                        ArrayList arrayList2 = f7bVar.e;
                        int p = fr2.p(fqd.v0(null, fqd.Ik, false), 80);
                        if (f7bVar.g != p) {
                            f7bVar.g = p;
                            paint2.setColor(p);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                            e7b e7bVar = (e7b) arrayList2.get(i23);
                            f7b f7bVar2 = e7bVar.g;
                            float[] fArr2 = f7bVar2.d;
                            int i24 = i23 << 2;
                            float f9 = e7bVar.a;
                            fArr2[i24] = f9;
                            fArr2[i24 + 1] = e7bVar.b;
                            fArr2[i24 + 2] = (an.M(30.0f) * e7bVar.c) + f9;
                            fArr2[i24 + 3] = (an.M(30.0f) * e7bVar.d) + e7bVar.b;
                            float M = an.M(4.0f);
                            float f10 = f7bVar2.h;
                            float f11 = (f10 / 660.0f) * M * f7bVar2.f;
                            float f12 = (e7bVar.c * f11) + e7bVar.a;
                            e7bVar.a = f12;
                            float f13 = (e7bVar.d * f11) + e7bVar.b;
                            e7bVar.b = f13;
                            float f14 = e7bVar.f;
                            if (f14 != 1.0f) {
                                float f15 = (f10 / 200.0f) + f14;
                                e7bVar.f = f15;
                                if (f15 > 1.0f) {
                                    e7bVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > e7bVar.e || !f7bVar.b.contains(f12, f13)) {
                                e7bVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(f7bVar.d, paint2);
                    } else {
                        zr5 zr5Var = this.a0;
                        if (zr5Var != null) {
                            ArrayList arrayList3 = zr5Var.g;
                            System.currentTimeMillis();
                            int i25 = 0;
                            while (i25 < arrayList3.size()) {
                                yr5 yr5Var = (yr5) arrayList3.get(i25);
                                zr5 zr5Var2 = yr5Var.m;
                                Paint paint3 = zr5Var2.f;
                                float f16 = yr5Var.l;
                                if (f16 != 1.0f) {
                                    f = f4;
                                    float f17 = (zr5Var2.h / yr5Var.j) + f16;
                                    yr5Var.l = f17;
                                    if (f17 > 1.0f) {
                                        yr5Var.l = 1.0f;
                                    }
                                } else {
                                    f = f4;
                                }
                                if (yr5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(yr5Var.l - f, 2.0d)) * 4.0f);
                                    float A = uwb.A(pow2, 0.4f, 0.7f, yr5Var.k / zr5Var2.b);
                                    dd9.m(yr5Var.i, 2.0f, yr5Var.c, yr5Var.b - (yr5Var.h / 2.0f), canvas);
                                    canvas.scale(A, A, yr5Var.h / 2.0f, yr5Var.i / 2.0f);
                                    paint3.setAlpha((int) (yr5Var.d * pow2));
                                    canvas.drawBitmap(yr5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (yr5Var.l >= 1.0f) {
                                    yr5Var.a(i25, false);
                                }
                                i25++;
                                f4 = f;
                            }
                        }
                    }
                }
                canvas.restore();
                invalidate();
                canvas.drawPath(this.e, this.c);
                canvas.drawPath(this.d, this.b);
                m6aVar = this.S;
                if (m6aVar != null) {
                    float f18 = this.U;
                    if (m6aVar.f != f18) {
                        int i26 = f18 > 0.05f ? i : 0;
                        Paint paint4 = m6aVar.c;
                        if (i26 != 0) {
                            paint4.setShader(m6aVar.d);
                        } else {
                            paint4.setShader(null);
                        }
                        m6aVar.f = f18;
                        m6aVar.invalidateSelf();
                    }
                }
                bh1Var = this.T;
                if (bh1Var != null) {
                    bh1Var.b = this.U;
                }
                float f19 = this.U;
                ImageReceiver imageReceiver = this.x;
                if (this.n) {
                    int i27 = (int) f19;
                    imageReceiver.q0(i27, i27, 0, 0);
                } else {
                    int i28 = (int) f19;
                    imageReceiver.q0(0, 0, i28, i28);
                }
                if (!this.N) {
                    canvas.save();
                    canvas.clipPath(this.f);
                    RectF rectF = this.h;
                    imageReceiver.h0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver.g(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
            }
        }
        i = 1;
        canvas.drawPath(this.e, this.c);
        canvas.drawPath(this.d, this.b);
        m6aVar = this.S;
        if (m6aVar != null) {
        }
        bh1Var = this.T;
        if (bh1Var != null) {
        }
        float f192 = this.U;
        ImageReceiver imageReceiver2 = this.x;
        if (this.n) {
        }
        if (!this.N) {
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        d();
        if (!this.N) {
            b();
        }
        q28.f(this.H).b(this, q28.a2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        d();
        q28.f(this.H).n(this, q28.a2);
        zr5 zr5Var = this.a0;
        if (zr5Var != null) {
            HashMap hashMap = zr5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.a0 = null;
        }
        qp2 qp2Var = this.P;
        if (qp2Var != null) {
            this.e0 = qp2Var.getCurrentPosition();
            this.P.release(new wd((byte) 10));
            this.P = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        RectF rectF = an.P;
        rectF.set(this.h);
        if (this.n) {
            rectF.top -= this.U;
        } else {
            rectF.bottom += this.U;
        }
        if (this.d0 != measuredWidth) {
            this.d0 = measuredWidth;
            la laVar = this.b0;
            if (laVar != null) {
                RectF rectF2 = (RectF) laVar.c;
                ((Rect) laVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(an.M(16.0f), an.M(16.0f));
            }
            ndb ndbVar = this.V;
            if (ndbVar != null) {
                RectF rectF3 = ndbVar.c;
                RectF rectF4 = ndbVar.a;
                byte b = this.I;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(an.M(30.0f), an.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    ndbVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                ndbVar.f();
                rectF3.set(rectF);
                rectF3.inset(an.M(10.0f), an.M(10.0f));
            }
            f7b f7bVar = this.W;
            if (f7bVar != null) {
                RectF rectF5 = f7bVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                f7bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(an.M(100.0f), an.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = f7bVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((e7b) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            zr5 zr5Var = this.a0;
            if (zr5Var != null) {
                zr5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.a0.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.a0.d.inset(an.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.a0.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((yr5) arrayList2.get(i6)).a(i6, true);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int min = (int) (Math.min(size, size2) * 0.9f);
        int round = Math.round(min * 0.6666667f);
        int i3 = (size - round) / 2;
        boolean z = this.n;
        int i4 = z ? 0 : size2 - min;
        float f = i4 + min;
        RectF rectF = this.h;
        rectF.set(i3, i4, i3 + round, f);
        float f2 = round / 780.0f;
        float f3 = 110.0f * f2;
        this.U = f3;
        a(this.f, rectF, f3, 0.6f, z);
        float f4 = 18.0f * f2;
        RectF rectF2 = an.P;
        rectF2.set(rectF);
        float f5 = -f4;
        rectF2.inset(f5, f5);
        a(this.d, rectF2, this.U + f4, 0.56f, z);
        float f6 = (f2 * 14.0f) + f4;
        rectF2.set(rectF);
        float f7 = -f6;
        rectF2.inset(f7, f7);
        a(this.e, rectF2, this.U + f6, 0.54f, z);
        rke rkeVar = this.Q;
        rkeVar.invalidateOutline();
        rkeVar.getLayoutParams().width = (int) rectF.width();
        rkeVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) rkeVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) rkeVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // ja8
    public void setOffset(float f) {
        boolean z;
        boolean z2 = this.n;
        float f2 = -f;
        if (f < 0.0f) {
            float measuredWidth = f2 / getMeasuredWidth();
            setAlpha((Utilities.i(1.0f - measuredWidth, 1.0f, 0.0f) * 0.5f) + 0.5f);
            setRotationY(50.0f * measuredWidth);
            invalidate();
            if (z2) {
                setTranslationY((-getMeasuredHeight()) * 0.3f * measuredWidth);
            } else {
                setTranslationY(getMeasuredHeight() * 0.3f * measuredWidth);
            }
            this.O = Math.abs(measuredWidth);
            z = measuredWidth < 1.0f;
            if (measuredWidth >= 0.1f) {
                r4 = false;
            }
        } else {
            float measuredWidth2 = f2 / getMeasuredWidth();
            invalidate();
            setRotationY(50.0f * measuredWidth2);
            if (z2) {
                setTranslationY(getMeasuredHeight() * 0.3f * measuredWidth2);
            } else {
                setTranslationY((-getMeasuredHeight()) * 0.3f * measuredWidth2);
            }
            z = measuredWidth2 > -1.0f;
            r4 = measuredWidth2 > -0.1f;
            this.O = Math.abs(measuredWidth2);
        }
        if (z != this.J) {
            this.J = z;
            d();
        }
        if (r4 != this.M) {
            this.M = r4;
            ImageReceiver imageReceiver = this.x;
            imageReceiver.x0 = r4;
            if (r4) {
                imageReceiver.v0(false);
                c();
                return;
            }
            qp2 qp2Var = this.P;
            if (qp2Var != null) {
                this.e0 = qp2Var.getCurrentPosition();
                this.P.release(new wd((byte) 10));
                this.P = null;
            }
            imageReceiver.w0();
        }
    }
}
