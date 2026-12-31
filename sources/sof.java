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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sof extends FrameLayout implements z08, ss7 {
    public static final float[] f0 = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public final int H;
    public final byte I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public bx P;
    public final qof Q;
    public final TextureView R;
    public final xt9 S;
    public final ff1 T;
    public float U;
    public final fya V;
    public final fsa W;
    public final ijb a;
    public kj5 a0;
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
    public u8f y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sof(Context context, ijb ijbVar, int i, int i2, wue wueVar) {
        super(context);
        boolean z;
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
        this.a = ijbVar;
        paint.setColor(-16777216);
        paint2.setColor(TLObject.FLAG_31);
        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        gkd gkdVar = cw6.e0(i).H;
        String w0 = PremiumPreviewFragment.w0(i2);
        byte b2 = 24;
        if (gkdVar != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= gkdVar.video_sections.size()) {
                    i3 = -1;
                    break;
                } else if (gkdVar.video_sections.get(i3).equals(w0)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                TLRPC.Document document = gkdVar.videos.get(i3);
                rof rofVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.S = new xt9(getResources(), sq5.B("b", document.thumbs.get(i4).bytes));
                        gf1 gf1Var = new gf1();
                        gf1Var.m = 4.0f;
                        gf1Var.g = 3.5f;
                        gf1Var.l = true;
                        ijb ijbVar2 = this.a;
                        gf1Var.o = this;
                        this.T = new ff1(gf1Var, ijbVar2);
                        rofVar = new rof(this, this.S, this.T);
                        rofVar.x = true;
                    }
                }
                this.w = le4.t(null, document);
                z = 3;
                this.x.b0(null, null, rofVar, null, gkdVar, 1);
                le4.I(this.H).a0(document, gkdVar, 3, 0);
                this.c0 = document;
                Utilities.e.b(new nif(this, document, b2));
                if (i2 != 1) {
                    la laVar = new la(b);
                    laVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    laVar.d = bitmapArr;
                    laVar.e = new Rect();
                    laVar.h = new Paint();
                    this.b0 = laVar;
                    laVar.b = pm.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(laVar.b);
                    textPaint.setColor(en2.p(ave.v0(null, ave.Ik, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = laVar.b;
                        bitmapArr[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(bitmapArr[i5]).drawText(Character.toString((char) i6), r13 >> 1, laVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == z || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    fya fyaVar = new fya(40);
                    this.V = fyaVar;
                    fyaVar.o = 3.0f;
                    fyaVar.N = i2;
                    if (i2 == z || i2 == 24 || i2 == 43) {
                        fyaVar.r = (byte) 14;
                        fyaVar.s = (byte) 18;
                        fyaVar.t = (byte) 18;
                    } else {
                        fyaVar.r = (byte) 14;
                        fyaVar.s = (byte) 16;
                        fyaVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        fyaVar.G = true;
                    }
                    fyaVar.w = 0.98f;
                    fyaVar.v = 0.98f;
                    fyaVar.u = 0.98f;
                    fyaVar.o = 4.0f;
                    fyaVar.O = wueVar;
                    fyaVar.P = ave.Ik;
                    fyaVar.c();
                } else if (i2 == 2) {
                    fsa fsaVar = new fsa();
                    this.W = fsaVar;
                    ArrayList arrayList = fsaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new esa(fsaVar));
                        }
                    }
                    int p = en2.p(ave.v0(null, ave.Ik, false), 80);
                    if (fsaVar.g != p) {
                        fsaVar.g = p;
                        fsaVar.c.setColor(p);
                    }
                } else if (i2 == 13) {
                    kj5 kj5Var = new kj5();
                    this.a0 = kj5Var;
                    ArrayList arrayList2 = kj5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new jj5(kj5Var));
                        }
                    }
                } else {
                    fya fyaVar2 = new fya(oia.o() == 2 ? 800 : oia.o() == 1 ? 400 : 100);
                    this.V = fyaVar2;
                    fyaVar2.O = wueVar;
                    fyaVar2.P = ave.Ik;
                    fyaVar2.r = (byte) 4;
                    fyaVar2.w = 0.98f;
                    fyaVar2.v = 0.98f;
                    fyaVar2.u = 0.98f;
                    fyaVar2.G = true;
                    fyaVar2.o = 4.0f;
                    fyaVar2.H = true;
                    fyaVar2.J = true;
                    fyaVar2.L = false;
                    fyaVar2.c();
                }
                if (i2 != 1 || i2 == z || i2 == 11) {
                    this.n = true;
                }
                qof qofVar = new qof(this, context);
                this.Q = qofVar;
                qofVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.R = textureView;
                qofVar.addView(textureView);
                setWillNotDraw(false);
                addView(qofVar);
            }
        }
        z = 3;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.n = true;
        qof qofVar2 = new qof(this, context);
        this.Q = qofVar2;
        qofVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.R = textureView2;
        qofVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(qofVar2);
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
        if ((file != null && file.exists()) || oia.v0) {
            File file2 = this.r;
            if (file2 == null || !file2.exists()) {
                this.s = 0.6666667f;
            } else {
                if ((ws7.e().p & 512) != 0) {
                    u8f u8fVar = this.y;
                    if (u8fVar != null) {
                        pm.r(u8fVar);
                    }
                    u8f u8fVar2 = new u8f(this, (byte) 29);
                    this.y = u8fVar2;
                    pm.i3(u8fVar2, 300L);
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
        if ((this.r != null || oia.v0) && this.P == null) {
            this.Q.a(this.s, 0);
            bx bxVar = new bx(this, (byte) 2);
            this.P = bxVar;
            TextureView textureView = this.R;
            bxVar.with(textureView);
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
                    sb.append(le4.I(i).H(cw6.e0(i).H));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(le4.D(document), "UTF-8"));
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
                this.x.v0();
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

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a2) {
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
        xt9 xt9Var;
        ff1 ff1Var;
        la laVar2 = this.b0;
        fsa fsaVar = this.W;
        int i6 = 1;
        int i7 = 0;
        fya fyaVar = this.V;
        if (fyaVar != null || fsaVar != null || this.a0 != null || laVar2 != null) {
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
                            wp6 wp6Var = new wp6();
                            rcg rcgVar = Utilities.c;
                            wp6Var.a = Math.abs(((int) rcgVar.nextLong()) % height);
                            wp6Var.c = currentTimeMillis;
                            wp6Var.b = Math.abs(((int) rcgVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) laVar2.f)[i9].add(wp6Var);
                            i9++;
                            f5 = f5;
                        }
                        float f6 = f5;
                        vp6[][] vp6VarArr = (vp6[][]) laVar2.g;
                        if (vp6VarArr != null) {
                            j = 150;
                            if (vp6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        laVar2.g = new vp6[width + 1][];
                        for (int i10 = 0; i10 <= width; i10++) {
                            ((vp6[][]) laVar2.g)[i10] = new vp6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                vp6[][] vp6VarArr2 = (vp6[][]) laVar2.g;
                                vp6[] vp6VarArr3 = vp6VarArr2[i10];
                                vp6 vp6Var = new vp6();
                                vp6Var.d = laVar2;
                                vp6VarArr3[i11] = vp6Var;
                                vp6 vp6Var2 = vp6VarArr2[i10][i11];
                                vp6Var2.getClass();
                                rcg rcgVar2 = Utilities.c;
                                vp6Var2.b = Math.abs(((int) rcgVar2.nextLong()) % 16);
                                vp6Var2.c = Math.abs(((int) rcgVar2.nextLong()) % 16);
                                vp6Var2.a = Math.abs(((int) rcgVar2.nextLong()) % ws7.W4) + currentTimeMillis + j;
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
                                wp6 wp6Var2 = (wp6) arrayList.get(i14);
                                if (currentTimeMillis - wp6Var2.c > 50) {
                                    int i15 = wp6Var2.a + i6;
                                    wp6Var2.a = i15;
                                    wp6Var2.c = currentTimeMillis;
                                    if (i15 - wp6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            wp6Var2.a = i7;
                                            wp6Var2.c = currentTimeMillis;
                                            wp6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(wp6Var2);
                                            i14--;
                                        }
                                    }
                                    if (wp6Var2.a > wp6Var2.b && i14 == arrayList.size() - i6) {
                                        rcg rcgVar3 = Utilities.c;
                                        int i16 = i12;
                                        if (Math.abs(rcgVar3.nextInt(i16)) == 0) {
                                            i2 = i6;
                                            wp6 wp6Var3 = new wp6();
                                            wp6Var3.a = i7;
                                            wp6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            wp6Var3.b = Math.abs(((int) rcgVar3.nextLong()) % 6) + i16;
                                            arrayList.add(wp6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(wp6Var2.a, height + 1);
                                        max = Math.max(i7, wp6Var2.a - wp6Var2.b);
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
                                                float i18 = Utilities.i(((f6 - ((wp6Var2.a - max) / (wp6Var2.b - 1))) * 0.8f) + 0.2f, f6, 0.0f);
                                                vp6 vp6Var3 = ((vp6[][]) laVar2.g)[i13][max];
                                                la laVar3 = (la) vp6Var3.d;
                                                i3 = i13;
                                                laVar = laVar2;
                                                long j3 = vp6Var3.a - j2;
                                                i4 = height;
                                                if (j3 < j) {
                                                    float i19 = Utilities.i(1.0f - (j3 / f3), 1.0f, 0.0f);
                                                    Paint paint = (Paint) laVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) laVar3.d;
                                                    i5 = min;
                                                    paint.setAlpha((int) of4.g(1.0f, i19, i18, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[vp6Var3.b], f7, f8, paint);
                                                    paint.setAlpha((int) (i18 * i19 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[vp6Var3.c], f7, f8, paint);
                                                    paint.setAlpha(ws7.d4);
                                                    if (i19 >= 1.0f) {
                                                        vp6Var3.b = vp6Var3.c;
                                                        vp6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        vp6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % ws7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = min;
                                                    ((Paint) laVar3.h).setAlpha((int) (i18 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) laVar3.d)[vp6Var3.b], f7, f8, (Paint) laVar3.h);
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
                                min = Math.min(wp6Var2.a, height + 1);
                                max = Math.max(i7, wp6Var2.a - wp6Var2.b);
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
                    if (fyaVar != null) {
                        fyaVar.d(canvas);
                    } else if (fsaVar != null) {
                        Paint paint2 = fsaVar.c;
                        if (this.P != null) {
                            float i20 = Utilities.i(r5.getCurrentPosition() / this.P.getDuration(), 1.0f, 0.0f);
                            int i21 = (int) (i20 / 0.11111111f);
                            int i22 = i21 + 1;
                            float c = c50.c(i21, 0.11111111f, i20, 0.11111111f);
                            float[] fArr = f0;
                            f2 = i22 < 10 ? (fArr[i22] * c) + ((1.0f - c) * fArr[i21]) : fArr[i21];
                        } else {
                            f2 = 0.2f;
                        }
                        fsaVar.f = (((1.0f - Utilities.i(this.O / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f2;
                        ArrayList arrayList2 = fsaVar.e;
                        int p = en2.p(ave.v0(null, ave.Ik, false), 80);
                        if (fsaVar.g != p) {
                            fsaVar.g = p;
                            paint2.setColor(p);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                            esa esaVar = (esa) arrayList2.get(i23);
                            fsa fsaVar2 = esaVar.g;
                            float[] fArr2 = fsaVar2.d;
                            int i24 = i23 << 2;
                            float f9 = esaVar.a;
                            fArr2[i24] = f9;
                            fArr2[i24 + 1] = esaVar.b;
                            fArr2[i24 + 2] = (pm.M(30.0f) * esaVar.c) + f9;
                            fArr2[i24 + 3] = (pm.M(30.0f) * esaVar.d) + esaVar.b;
                            float M = pm.M(4.0f);
                            float f10 = fsaVar2.h;
                            float f11 = (f10 / 660.0f) * M * fsaVar2.f;
                            float f12 = (esaVar.c * f11) + esaVar.a;
                            esaVar.a = f12;
                            float f13 = (esaVar.d * f11) + esaVar.b;
                            esaVar.b = f13;
                            float f14 = esaVar.f;
                            if (f14 != 1.0f) {
                                float f15 = (f10 / 200.0f) + f14;
                                esaVar.f = f15;
                                if (f15 > 1.0f) {
                                    esaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > esaVar.e || !fsaVar.b.contains(f12, f13)) {
                                esaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(fsaVar.d, paint2);
                    } else {
                        kj5 kj5Var = this.a0;
                        if (kj5Var != null) {
                            ArrayList arrayList3 = kj5Var.g;
                            System.currentTimeMillis();
                            int i25 = 0;
                            while (i25 < arrayList3.size()) {
                                jj5 jj5Var = (jj5) arrayList3.get(i25);
                                kj5 kj5Var2 = jj5Var.m;
                                Paint paint3 = kj5Var2.f;
                                float f16 = jj5Var.l;
                                if (f16 != 1.0f) {
                                    f = f4;
                                    float f17 = (kj5Var2.h / jj5Var.j) + f16;
                                    jj5Var.l = f17;
                                    if (f17 > 1.0f) {
                                        jj5Var.l = 1.0f;
                                    }
                                } else {
                                    f = f4;
                                }
                                if (jj5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(jj5Var.l - f, 2.0d)) * 4.0f);
                                    float A = loa.A(pow2, 0.4f, 0.7f, jj5Var.k / kj5Var2.b);
                                    loa.r(jj5Var.i, 2.0f, jj5Var.c, jj5Var.b - (jj5Var.h / 2.0f), canvas);
                                    canvas.scale(A, A, jj5Var.h / 2.0f, jj5Var.i / 2.0f);
                                    paint3.setAlpha((int) (jj5Var.d * pow2));
                                    canvas.drawBitmap(jj5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (jj5Var.l >= 1.0f) {
                                    jj5Var.a(i25, false);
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
                xt9Var = this.S;
                if (xt9Var != null) {
                    float f18 = this.U;
                    if (xt9Var.f != f18) {
                        int i26 = f18 > 0.05f ? i : 0;
                        Paint paint4 = xt9Var.c;
                        if (i26 != 0) {
                            paint4.setShader(xt9Var.d);
                        } else {
                            paint4.setShader(null);
                        }
                        xt9Var.f = f18;
                        xt9Var.invalidateSelf();
                    }
                }
                ff1Var = this.T;
                if (ff1Var != null) {
                    ff1Var.b = this.U;
                }
                float f19 = this.U;
                ImageReceiver imageReceiver = this.x;
                if (this.n) {
                    int i27 = (int) f19;
                    imageReceiver.p0(i27, i27, 0, 0);
                } else {
                    int i28 = (int) f19;
                    imageReceiver.p0(0, 0, i28, i28);
                }
                if (!this.N) {
                    canvas.save();
                    canvas.clipPath(this.f);
                    RectF rectF = this.h;
                    imageReceiver.g0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver.g(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
            }
        }
        i = 1;
        canvas.drawPath(this.e, this.c);
        canvas.drawPath(this.d, this.b);
        xt9Var = this.S;
        if (xt9Var != null) {
        }
        ff1Var = this.T;
        if (ff1Var != null) {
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
        ws7.f(this.H).b(this, ws7.a2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        d();
        ws7.f(this.H).n(this, ws7.a2);
        kj5 kj5Var = this.a0;
        if (kj5Var != null) {
            HashMap hashMap = kj5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.a0 = null;
        }
        bx bxVar = this.P;
        if (bxVar != null) {
            this.e0 = bxVar.getCurrentPosition();
            this.P.release(new ud((byte) 10));
            this.P = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        RectF rectF = pm.P;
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
                rectF2.inset(pm.M(16.0f), pm.M(16.0f));
            }
            fya fyaVar = this.V;
            if (fyaVar != null) {
                RectF rectF3 = fyaVar.c;
                RectF rectF4 = fyaVar.a;
                byte b = this.I;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(pm.M(30.0f), pm.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    fyaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                fyaVar.f();
                rectF3.set(rectF);
                rectF3.inset(pm.M(10.0f), pm.M(10.0f));
            }
            fsa fsaVar = this.W;
            if (fsaVar != null) {
                RectF rectF5 = fsaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fsaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(pm.M(100.0f), pm.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = fsaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((esa) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            kj5 kj5Var = this.a0;
            if (kj5Var != null) {
                kj5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.a0.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.a0.d.inset(pm.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.a0.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((jj5) arrayList2.get(i6)).a(i6, true);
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
        RectF rectF2 = pm.P;
        rectF2.set(rectF);
        float f5 = -f4;
        rectF2.inset(f5, f5);
        a(this.d, rectF2, this.U + f4, 0.56f, z);
        float f6 = (f2 * 14.0f) + f4;
        rectF2.set(rectF);
        float f7 = -f6;
        rectF2.inset(f7, f7);
        a(this.e, rectF2, this.U + f6, 0.54f, z);
        qof qofVar = this.Q;
        qofVar.invalidateOutline();
        qofVar.getLayoutParams().width = (int) rectF.width();
        qofVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) qofVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) qofVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // z08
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
                imageReceiver.u0(false);
                c();
                return;
            }
            bx bxVar = this.P;
            if (bxVar != null) {
                this.e0 = bxVar.getCurrentPosition();
                this.P.release(new ud((byte) 10));
                this.P = null;
            }
            imageReceiver.v0();
        }
    }
}
