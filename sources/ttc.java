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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ttc extends FrameLayout implements z48, tw7 {
    public static final float[] c0 = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public final int E;
    public final byte F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public float L;
    public sn2 M;
    public final rtc N;
    public final TextureView O;
    public final l0a P;
    public final pf1 Q;
    public float R;
    public final u6b S;
    public final r0b T;
    public wm5 U;
    public final la V;
    public final TLRPC.Document W;
    public final tsb a;
    public int a0;
    public final Paint b;
    public long b0;
    public final Paint c;
    private final Path d;
    private final Path e;
    private final Path f;
    public final RectF h;
    public final boolean n;
    public File r;
    public float s;
    public final String w;
    public final ImageReceiver x;
    public hsc y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ttc(Context context, tsb tsbVar, int i, int i2, k0c k0cVar) {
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
        this.E = i;
        this.F = i2;
        this.a = tsbVar;
        paint.setColor(-16777216);
        paint2.setColor(TLObject.FLAG_31);
        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = uz6.e0(i).E;
        String q0 = PremiumPreviewFragment.q0(i2);
        if (tL_help_premiumPromo != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= tL_help_premiumPromo.video_sections.size()) {
                    i3 = -1;
                    break;
                } else if (tL_help_premiumPromo.video_sections.get(i3).equals(q0)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                TLRPC.Document document = tL_help_premiumPromo.videos.get(i3);
                stc stcVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.P = new l0a(getResources(), fu5.B("b", document.thumbs.get(i4).bytes));
                        qf1 qf1Var = new qf1();
                        qf1Var.m = 4.0f;
                        qf1Var.g = 3.5f;
                        qf1Var.l = true;
                        tsb tsbVar2 = this.a;
                        qf1Var.o = this;
                        this.Q = new pf1(qf1Var, tsbVar2);
                        stcVar = new stc(this, this.P, this.Q);
                        stcVar.x = true;
                    }
                }
                this.w = uf4.t(null, document);
                zArr = null;
                this.x.b0(null, null, stcVar, null, tL_help_premiumPromo, 1);
                uf4.I(this.E).a0(document, tL_help_premiumPromo, 3, 0);
                this.W = document;
                Utilities.e.b(new dtc(this, document, (byte) 5));
                if (i2 != 1) {
                    la laVar = new la(b);
                    laVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    laVar.d = bitmapArr;
                    laVar.e = new Rect();
                    laVar.h = new Paint();
                    this.V = laVar;
                    laVar.b = bm.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(bm.r1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(laVar.b);
                    textPaint.setColor(fp2.p(p0c.v0(zArr, p0c.Ik, false), 30));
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
                    u6b u6bVar = new u6b(40);
                    this.S = u6bVar;
                    u6bVar.o = 3.0f;
                    u6bVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        u6bVar.r = (byte) 14;
                        u6bVar.s = (byte) 18;
                        u6bVar.t = (byte) 18;
                    } else {
                        u6bVar.r = (byte) 14;
                        u6bVar.s = (byte) 16;
                        u6bVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        u6bVar.G = true;
                    }
                    u6bVar.w = 0.98f;
                    u6bVar.v = 0.98f;
                    u6bVar.u = 0.98f;
                    u6bVar.o = 4.0f;
                    u6bVar.O = k0cVar;
                    u6bVar.P = p0c.Ik;
                    u6bVar.c();
                } else if (i2 == 2) {
                    r0b r0bVar = new r0b();
                    this.T = r0bVar;
                    ArrayList arrayList = r0bVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new q0b(r0bVar));
                        }
                    }
                    int p = fp2.p(p0c.v0(zArr, p0c.Ik, false), 80);
                    if (r0bVar.g != p) {
                        r0bVar.g = p;
                        r0bVar.c.setColor(p);
                    }
                } else if (i2 == 13) {
                    wm5 wm5Var = new wm5();
                    this.U = wm5Var;
                    ArrayList arrayList2 = wm5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new vm5(wm5Var));
                        }
                    }
                } else {
                    u6b u6bVar2 = new u6b(hqa.o() == 2 ? 800 : hqa.o() == 1 ? 400 : 100);
                    this.S = u6bVar2;
                    u6bVar2.O = k0cVar;
                    u6bVar2.P = p0c.Ik;
                    u6bVar2.r = (byte) 4;
                    u6bVar2.w = 0.98f;
                    u6bVar2.v = 0.98f;
                    u6bVar2.u = 0.98f;
                    u6bVar2.G = true;
                    u6bVar2.o = 4.0f;
                    u6bVar2.H = true;
                    u6bVar2.J = true;
                    u6bVar2.L = false;
                    u6bVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.n = true;
                }
                rtc rtcVar = new rtc(this, context);
                this.N = rtcVar;
                rtcVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.O = textureView;
                rtcVar.addView(textureView);
                setWillNotDraw(false);
                addView(rtcVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.n = true;
        rtc rtcVar2 = new rtc(this, context);
        this.N = rtcVar2;
        rtcVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.O = textureView2;
        rtcVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(rtcVar2);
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
        if ((file != null && file.exists()) || hqa.v0) {
            File file2 = this.r;
            if (file2 == null || !file2.exists()) {
                this.s = 0.6666667f;
            } else {
                if ((xw7.e().p & 512) != 0) {
                    hsc hscVar = this.y;
                    if (hscVar != null) {
                        bm.r(hscVar);
                    }
                    hsc hscVar2 = new hsc(this, (byte) 6);
                    this.y = hscVar2;
                    bm.h3(hscVar2, 300L);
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
            if (this.J) {
                c();
            }
        }
        this.y = null;
    }

    public final void c() {
        Uri uri;
        TLRPC.Document document = this.W;
        int i = this.E;
        if ((this.r != null || hqa.v0) && this.M == null) {
            this.N.a(this.s, 0);
            sn2 sn2Var = new sn2(this, (byte) 1);
            this.M = sn2Var;
            TextureView textureView = this.O;
            sn2Var.with(textureView);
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
                    sb.append(uf4.I(i).H(uz6.e0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(uf4.D(document), "UTF-8"));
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
            this.M.preparePlayer(uri, false, 1.0f);
            if (!this.K) {
                this.x.v0();
                textureView.setAlpha(0.0f);
            }
            this.M.seekTo(this.b0 + 60);
            this.M.play();
        }
    }

    public final void d() {
        boolean z = this.G && this.H;
        if (this.I != z) {
            this.I = z;
            ImageReceiver imageReceiver = this.x;
            if (z) {
                imageReceiver.H();
            } else {
                imageReceiver.J();
            }
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.a2) {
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
        l0a l0aVar;
        pf1 pf1Var;
        la laVar2 = this.V;
        r0b r0bVar = this.T;
        int i6 = 1;
        int i7 = 0;
        u6b u6bVar = this.S;
        if (u6bVar != null || r0bVar != null || this.U != null || laVar2 != null) {
            float f4 = 0.5f;
            if (this.L < 0.5f) {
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
                            ot6 ot6Var = new ot6();
                            cid cidVar = Utilities.c;
                            ot6Var.a = Math.abs(((int) cidVar.nextLong()) % height);
                            ot6Var.c = currentTimeMillis;
                            ot6Var.b = Math.abs(((int) cidVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) laVar2.f)[i9].add(ot6Var);
                            i9++;
                            f5 = f5;
                        }
                        float f6 = f5;
                        nt6[][] nt6VarArr = (nt6[][]) laVar2.g;
                        if (nt6VarArr != null) {
                            j = 150;
                            if (nt6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        laVar2.g = new nt6[width + 1][];
                        for (int i10 = 0; i10 <= width; i10++) {
                            ((nt6[][]) laVar2.g)[i10] = new nt6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                nt6[][] nt6VarArr2 = (nt6[][]) laVar2.g;
                                nt6[] nt6VarArr3 = nt6VarArr2[i10];
                                nt6 nt6Var = new nt6();
                                nt6Var.d = laVar2;
                                nt6VarArr3[i11] = nt6Var;
                                nt6 nt6Var2 = nt6VarArr2[i10][i11];
                                nt6Var2.getClass();
                                cid cidVar2 = Utilities.c;
                                nt6Var2.b = Math.abs(((int) cidVar2.nextLong()) % 16);
                                nt6Var2.c = Math.abs(((int) cidVar2.nextLong()) % 16);
                                nt6Var2.a = Math.abs(((int) cidVar2.nextLong()) % xw7.W4) + currentTimeMillis + j;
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
                                ot6 ot6Var2 = (ot6) arrayList.get(i14);
                                if (currentTimeMillis - ot6Var2.c > 50) {
                                    int i15 = ot6Var2.a + i6;
                                    ot6Var2.a = i15;
                                    ot6Var2.c = currentTimeMillis;
                                    if (i15 - ot6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            ot6Var2.a = i7;
                                            ot6Var2.c = currentTimeMillis;
                                            ot6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(ot6Var2);
                                            i14--;
                                        }
                                    }
                                    if (ot6Var2.a > ot6Var2.b && i14 == arrayList.size() - i6) {
                                        cid cidVar3 = Utilities.c;
                                        int i16 = i12;
                                        if (Math.abs(cidVar3.nextInt(i16)) == 0) {
                                            i2 = i6;
                                            ot6 ot6Var3 = new ot6();
                                            ot6Var3.a = i7;
                                            ot6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            ot6Var3.b = Math.abs(((int) cidVar3.nextLong()) % 6) + i16;
                                            arrayList.add(ot6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(ot6Var2.a, height + 1);
                                        max = Math.max(i7, ot6Var2.a - ot6Var2.b);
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
                                                float i18 = Utilities.i(((f6 - ((ot6Var2.a - max) / (ot6Var2.b - 1))) * 0.8f) + 0.2f, f6, 0.0f);
                                                nt6 nt6Var3 = ((nt6[][]) laVar2.g)[i13][max];
                                                la laVar3 = (la) nt6Var3.d;
                                                i3 = i13;
                                                laVar = laVar2;
                                                long j3 = nt6Var3.a - j2;
                                                i4 = height;
                                                if (j3 < j) {
                                                    float i19 = Utilities.i(1.0f - (j3 / f3), 1.0f, 0.0f);
                                                    Paint paint = (Paint) laVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) laVar3.d;
                                                    i5 = min;
                                                    paint.setAlpha((int) ho4.f(1.0f, i19, i18, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[nt6Var3.b], f7, f8, paint);
                                                    paint.setAlpha((int) (i18 * i19 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[nt6Var3.c], f7, f8, paint);
                                                    paint.setAlpha(xw7.d4);
                                                    if (i19 >= 1.0f) {
                                                        nt6Var3.b = nt6Var3.c;
                                                        nt6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        nt6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % xw7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = min;
                                                    ((Paint) laVar3.h).setAlpha((int) (i18 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) laVar3.d)[nt6Var3.b], f7, f8, (Paint) laVar3.h);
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
                                min = Math.min(ot6Var2.a, height + 1);
                                max = Math.max(i7, ot6Var2.a - ot6Var2.b);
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
                    if (u6bVar != null) {
                        u6bVar.d(canvas);
                    } else if (r0bVar != null) {
                        Paint paint2 = r0bVar.c;
                        if (this.M != null) {
                            float i20 = Utilities.i(r5.getCurrentPosition() / this.M.getDuration(), 1.0f, 0.0f);
                            int i21 = (int) (i20 / 0.11111111f);
                            int i22 = i21 + 1;
                            float c = o40.c(i21, 0.11111111f, i20, 0.11111111f);
                            float[] fArr = c0;
                            f2 = i22 < 10 ? (fArr[i22] * c) + ((1.0f - c) * fArr[i21]) : fArr[i21];
                        } else {
                            f2 = 0.2f;
                        }
                        r0bVar.f = (((1.0f - Utilities.i(this.L / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f2;
                        ArrayList arrayList2 = r0bVar.e;
                        int p = fp2.p(p0c.v0(null, p0c.Ik, false), 80);
                        if (r0bVar.g != p) {
                            r0bVar.g = p;
                            paint2.setColor(p);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                            q0b q0bVar = (q0b) arrayList2.get(i23);
                            r0b r0bVar2 = q0bVar.g;
                            float[] fArr2 = r0bVar2.d;
                            int i24 = i23 << 2;
                            float f9 = q0bVar.a;
                            fArr2[i24] = f9;
                            fArr2[i24 + 1] = q0bVar.b;
                            fArr2[i24 + 2] = (bm.M(30.0f) * q0bVar.c) + f9;
                            fArr2[i24 + 3] = (bm.M(30.0f) * q0bVar.d) + q0bVar.b;
                            float M = bm.M(4.0f);
                            float f10 = r0bVar2.h;
                            float f11 = (f10 / 660.0f) * M * r0bVar2.f;
                            float f12 = (q0bVar.c * f11) + q0bVar.a;
                            q0bVar.a = f12;
                            float f13 = (q0bVar.d * f11) + q0bVar.b;
                            q0bVar.b = f13;
                            float f14 = q0bVar.f;
                            if (f14 != 1.0f) {
                                float f15 = (f10 / 200.0f) + f14;
                                q0bVar.f = f15;
                                if (f15 > 1.0f) {
                                    q0bVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > q0bVar.e || !r0bVar.b.contains(f12, f13)) {
                                q0bVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(r0bVar.d, paint2);
                    } else {
                        wm5 wm5Var = this.U;
                        if (wm5Var != null) {
                            ArrayList arrayList3 = wm5Var.g;
                            System.currentTimeMillis();
                            int i25 = 0;
                            while (i25 < arrayList3.size()) {
                                vm5 vm5Var = (vm5) arrayList3.get(i25);
                                wm5 wm5Var2 = vm5Var.m;
                                Paint paint3 = wm5Var2.f;
                                float f16 = vm5Var.l;
                                if (f16 != 1.0f) {
                                    f = f4;
                                    float f17 = (wm5Var2.h / vm5Var.j) + f16;
                                    vm5Var.l = f17;
                                    if (f17 > 1.0f) {
                                        vm5Var.l = 1.0f;
                                    }
                                } else {
                                    f = f4;
                                }
                                if (vm5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(vm5Var.l - f, 2.0d)) * 4.0f);
                                    float z = m0c.z(pow2, 0.4f, 0.7f, vm5Var.k / wm5Var2.b);
                                    nu9.n(vm5Var.i, 2.0f, vm5Var.c, vm5Var.b - (vm5Var.h / 2.0f), canvas);
                                    canvas.scale(z, z, vm5Var.h / 2.0f, vm5Var.i / 2.0f);
                                    paint3.setAlpha((int) (vm5Var.d * pow2));
                                    canvas.drawBitmap(vm5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (vm5Var.l >= 1.0f) {
                                    vm5Var.a(i25, false);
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
                l0aVar = this.P;
                if (l0aVar != null) {
                    float f18 = this.R;
                    if (l0aVar.f != f18) {
                        int i26 = f18 > 0.05f ? i : 0;
                        Paint paint4 = l0aVar.c;
                        if (i26 != 0) {
                            paint4.setShader(l0aVar.d);
                        } else {
                            paint4.setShader(null);
                        }
                        l0aVar.f = f18;
                        l0aVar.invalidateSelf();
                    }
                }
                pf1Var = this.Q;
                if (pf1Var != null) {
                    pf1Var.b = this.R;
                }
                float f19 = this.R;
                ImageReceiver imageReceiver = this.x;
                if (this.n) {
                    int i27 = (int) f19;
                    imageReceiver.p0(i27, i27, 0, 0);
                } else {
                    int i28 = (int) f19;
                    imageReceiver.p0(0, 0, i28, i28);
                }
                if (!this.K) {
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
        l0aVar = this.P;
        if (l0aVar != null) {
        }
        pf1Var = this.Q;
        if (pf1Var != null) {
        }
        float f192 = this.R;
        ImageReceiver imageReceiver2 = this.x;
        if (this.n) {
        }
        if (!this.K) {
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        d();
        if (!this.K) {
            b();
        }
        xw7.f(this.E).b(this, xw7.a2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        d();
        xw7.f(this.E).n(this, xw7.a2);
        wm5 wm5Var = this.U;
        if (wm5Var != null) {
            HashMap hashMap = wm5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.U = null;
        }
        sn2 sn2Var = this.M;
        if (sn2Var != null) {
            this.b0 = sn2Var.getCurrentPosition();
            this.M.release(new vc((byte) 10));
            this.M = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        RectF rectF = bm.P;
        rectF.set(this.h);
        if (this.n) {
            rectF.top -= this.R;
        } else {
            rectF.bottom += this.R;
        }
        if (this.a0 != measuredWidth) {
            this.a0 = measuredWidth;
            la laVar = this.V;
            if (laVar != null) {
                RectF rectF2 = (RectF) laVar.c;
                ((Rect) laVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(bm.M(16.0f), bm.M(16.0f));
            }
            u6b u6bVar = this.S;
            if (u6bVar != null) {
                RectF rectF3 = u6bVar.c;
                RectF rectF4 = u6bVar.a;
                byte b = this.F;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(bm.M(30.0f), bm.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    u6bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                u6bVar.f();
                rectF3.set(rectF);
                rectF3.inset(bm.M(10.0f), bm.M(10.0f));
            }
            r0b r0bVar = this.T;
            if (r0bVar != null) {
                RectF rectF5 = r0bVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                r0bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(bm.M(100.0f), bm.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = r0bVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((q0b) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            wm5 wm5Var = this.U;
            if (wm5Var != null) {
                wm5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.U.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.U.d.inset(bm.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.U.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((vm5) arrayList2.get(i6)).a(i6, true);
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
        this.R = f3;
        a(this.f, rectF, f3, 0.6f, z);
        float f4 = 18.0f * f2;
        RectF rectF2 = bm.P;
        rectF2.set(rectF);
        float f5 = -f4;
        rectF2.inset(f5, f5);
        a(this.d, rectF2, this.R + f4, 0.56f, z);
        float f6 = (f2 * 14.0f) + f4;
        rectF2.set(rectF);
        float f7 = -f6;
        rectF2.inset(f7, f7);
        a(this.e, rectF2, this.R + f6, 0.54f, z);
        rtc rtcVar = this.N;
        rtcVar.invalidateOutline();
        rtcVar.getLayoutParams().width = (int) rectF.width();
        rtcVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) rtcVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) rtcVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // z48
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
            this.L = Math.abs(measuredWidth);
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
            this.L = Math.abs(measuredWidth2);
        }
        if (z != this.G) {
            this.G = z;
            d();
        }
        if (r4 != this.J) {
            this.J = r4;
            ImageReceiver imageReceiver = this.x;
            imageReceiver.u0 = r4;
            if (r4) {
                imageReceiver.u0(false);
                c();
                return;
            }
            sn2 sn2Var = this.M;
            if (sn2Var != null) {
                this.b0 = sn2Var.getCurrentPosition();
                this.M.release(new vc((byte) 10));
                this.M = null;
            }
            imageReceiver.v0();
        }
    }
}
