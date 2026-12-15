// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kqc extends FrameLayout implements i38, ov7 {
    public static final float[] V = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public un2 I;
    public final iqc J;
    public final TextureView K;
    public final py9 L;
    public final sf1 M;
    public float N;
    public final z4b O;
    public final rya P;
    public jm5 Q;
    public final la R;
    public final TLRPC.Document S;
    public int T;
    public long U;
    public final lqb a;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public toc r;
    public final int s;
    public final byte w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kqc(Context context, lqb lqbVar, int i, int i2, ayb aybVar) {
        super(context);
        boolean[] zArr;
        byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = false;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        this.s = i;
        this.w = i2;
        this.a = lqbVar;
        paint.setColor(-16777216);
        paint2.setColor(hp2.f(0.5f, eyb.u0(eyb.vk, aybVar), -16777216));
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = qy6.d0(i).E;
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
                jqc jqcVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.L = new py9(getResources(), st5.B("b", document.thumbs.get(i4).bytes));
                        tf1 tf1Var = new tf1();
                        tf1Var.m = 4.0f;
                        tf1Var.g = 3.5f;
                        tf1Var.l = true;
                        lqb lqbVar2 = this.a;
                        tf1Var.o = this;
                        this.M = new sf1(tf1Var, lqbVar2);
                        jqcVar = new jqc(this, this.L, this.M);
                        jqcVar.x = true;
                    }
                }
                this.h = xf4.s(null, document);
                zArr = null;
                this.n.d0(null, null, jqcVar, null, tL_help_premiumPromo, 1);
                xf4.H(this.s).Z(document, tL_help_premiumPromo, 3, 0);
                this.S = document;
                Utilities.e.b(new flc(this, document, (byte) 19));
                if (i2 != 1) {
                    la laVar = new la(b);
                    laVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    laVar.d = bitmapArr;
                    laVar.e = new Rect();
                    laVar.h = new Paint();
                    this.R = laVar;
                    laVar.b = bm.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(bm.q1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(laVar.b);
                    textPaint.setColor(hp2.o(eyb.v0(zArr, eyb.Ik, false), 30));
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
                    z4b z4bVar = new z4b(40);
                    this.O = z4bVar;
                    z4bVar.o = 3.0f;
                    z4bVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        z4bVar.r = (byte) 14;
                        z4bVar.s = (byte) 18;
                        z4bVar.t = (byte) 18;
                    } else {
                        z4bVar.r = (byte) 14;
                        z4bVar.s = (byte) 16;
                        z4bVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        z4bVar.G = true;
                    }
                    z4bVar.w = 0.98f;
                    z4bVar.v = 0.98f;
                    z4bVar.u = 0.98f;
                    z4bVar.o = 4.0f;
                    z4bVar.O = aybVar;
                    z4bVar.P = eyb.Ik;
                    z4bVar.c();
                } else if (i2 == 2) {
                    rya ryaVar = new rya();
                    this.P = ryaVar;
                    ArrayList arrayList = ryaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new qya(ryaVar));
                        }
                    }
                    int o = hp2.o(eyb.v0(zArr, eyb.Ik, false), 80);
                    if (ryaVar.g != o) {
                        ryaVar.g = o;
                        ryaVar.c.setColor(o);
                    }
                } else if (i2 == 13) {
                    jm5 jm5Var = new jm5();
                    this.Q = jm5Var;
                    ArrayList arrayList2 = jm5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new im5(jm5Var));
                        }
                    }
                } else {
                    z4b z4bVar2 = new z4b(hoa.o() == 2 ? 800 : hoa.o() == 1 ? 400 : 100);
                    this.O = z4bVar2;
                    z4bVar2.O = aybVar;
                    z4bVar2.P = eyb.Ik;
                    z4bVar2.r = (byte) 4;
                    z4bVar2.w = 0.98f;
                    z4bVar2.v = 0.98f;
                    z4bVar2.u = 0.98f;
                    z4bVar2.G = true;
                    z4bVar2.o = 4.0f;
                    z4bVar2.H = true;
                    z4bVar2.J = true;
                    z4bVar2.L = false;
                    z4bVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.d = true;
                }
                iqc iqcVar = new iqc(this, context);
                this.J = iqcVar;
                iqcVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.K = textureView;
                iqcVar.addView(textureView);
                setWillNotDraw(false);
                addView(iqcVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.d = true;
        iqc iqcVar2 = new iqc(this, context);
        this.J = iqcVar2;
        iqcVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.K = textureView2;
        iqcVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(iqcVar2);
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || hoa.w0) {
            File file2 = this.e;
            if (file2 == null || !file2.exists()) {
                this.f = 0.671f;
            } else {
                if ((sv7.e().p & 512) != 0) {
                    toc tocVar = this.r;
                    if (tocVar != null) {
                        bm.r(tocVar);
                    }
                    toc tocVar2 = new toc(this, (byte) 7);
                    this.r = tocVar2;
                    bm.g3(tocVar2, 300L);
                    return;
                }
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(this.e));
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    mediaMetadataRetriever.release();
                    this.f = parseInt / parseInt2;
                } catch (Exception unused) {
                    this.f = 0.671f;
                }
            }
            if (this.F) {
                b();
            }
        }
        this.r = null;
    }

    public final void b() {
        Uri uri;
        TLRPC.Document document = this.S;
        int i = this.s;
        if ((this.e != null || hoa.w0) && this.I == null) {
            this.J.a(this.f, 0);
            un2 un2Var = new un2(this, (byte) 1);
            this.I = un2Var;
            TextureView textureView = this.K;
            un2Var.with(textureView);
            File file = this.e;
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
                    sb.append(xf4.H(i).G(qy6.d0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(xf4.C(document), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr = document.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    sb.append(Utilities.f(bArr));
                    uri = Uri.parse("tg://" + this.h + sb.toString());
                } catch (Exception unused) {
                    uri = null;
                }
            } else {
                uri = Uri.fromFile(this.e);
            }
            if (uri == null) {
                return;
            }
            this.I.preparePlayer(uri, false, 1.0f);
            if (!this.G) {
                this.n.x0();
                textureView.setAlpha(0.0f);
            }
            this.I.seekTo(this.U + 60);
            this.I.play();
        }
    }

    public final void c() {
        boolean z = this.x && this.y;
        if (this.E != z) {
            this.E = z;
            ImageReceiver imageReceiver = this.n;
            if (z) {
                imageReceiver.I();
            } else {
                imageReceiver.K();
            }
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.a2) {
            String str = (String) objArr[0];
            String str2 = this.h;
            if (str2 == null || !str2.equals(str)) {
                return;
            }
            this.e = (File) objArr[1];
            a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x006c, code lost:
    
        if (r5.length != (r3 + 1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c7, code lost:
    
        if (r5[0].length == (r2 + 1)) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e3  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        long j;
        long j2;
        int i2;
        int min;
        int max;
        int i3;
        int i4;
        la laVar;
        int i5;
        boolean z;
        RectF rectF;
        float M;
        py9 py9Var;
        sf1 sf1Var;
        la laVar2 = this.R;
        rya ryaVar = this.P;
        int i6 = 1;
        int i7 = 0;
        z4b z4bVar = this.O;
        if (z4bVar != null || ryaVar != null || this.Q != null || laVar2 != null) {
            float f5 = 0.5f;
            if (this.H < 0.5f) {
                float f6 = 1.0f;
                f = 0.9f;
                double d = 2.0d;
                float pow = (float) Math.pow(1.0f - r11, 2.0d);
                canvas.save();
                canvas.scale(pow, pow, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (laVar2 != null) {
                    Rect rect = (Rect) laVar2.e;
                    int width = rect.width() / laVar2.b;
                    int height = rect.height() / laVar2.b;
                    if (width != 0 && height != 0) {
                        float f7 = 150.0f;
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList[] arrayListArr = (ArrayList[]) laVar2.f;
                        int i8 = 4;
                        if (arrayListArr != null) {
                            f4 = 0.2f;
                        } else {
                            f4 = 0.2f;
                        }
                        laVar2.f = new ArrayList[width + 1];
                        for (int i9 = 0; i9 <= width; i9++) {
                            ((ArrayList[]) laVar2.f)[i9] = new ArrayList();
                            js6 js6Var = new js6();
                            qed qedVar = Utilities.c;
                            js6Var.a = Math.abs(((int) qedVar.nextLong()) % height);
                            js6Var.c = currentTimeMillis;
                            js6Var.b = Math.abs(((int) qedVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) laVar2.f)[i9].add(js6Var);
                        }
                        is6[][] is6VarArr = (is6[][]) laVar2.g;
                        if (is6VarArr != null) {
                            j = 150;
                            if (is6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        laVar2.g = new is6[width + 1][];
                        int i10 = 0;
                        while (i10 <= width) {
                            ((is6[][]) laVar2.g)[i10] = new is6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                is6[][] is6VarArr2 = (is6[][]) laVar2.g;
                                is6[] is6VarArr3 = is6VarArr2[i10];
                                float f8 = f7;
                                is6 is6Var = new is6();
                                is6Var.d = laVar2;
                                is6VarArr3[i11] = is6Var;
                                is6 is6Var2 = is6VarArr2[i10][i11];
                                is6Var2.getClass();
                                qed qedVar2 = Utilities.c;
                                is6Var2.b = Math.abs(((int) qedVar2.nextLong()) % 16);
                                is6Var2.c = Math.abs(((int) qedVar2.nextLong()) % 16);
                                is6Var2.a = Math.abs(((int) qedVar2.nextLong()) % sv7.W4) + currentTimeMillis + j;
                                i11++;
                                f6 = f6;
                                f7 = f8;
                            }
                            i10++;
                            f7 = f7;
                        }
                        float f9 = f7;
                        float f10 = f6;
                        int i12 = 0;
                        while (i12 <= width) {
                            ArrayList arrayList = ((ArrayList[]) laVar2.f)[i12];
                            int i13 = i7;
                            while (i13 < arrayList.size()) {
                                js6 js6Var2 = (js6) arrayList.get(i13);
                                int i14 = i8;
                                if (currentTimeMillis - js6Var2.c > 50) {
                                    int i15 = js6Var2.a + i6;
                                    js6Var2.a = i15;
                                    js6Var2.c = currentTimeMillis;
                                    if (i15 - js6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            js6Var2.a = 0;
                                            js6Var2.c = currentTimeMillis;
                                            js6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(js6Var2);
                                            i13--;
                                        }
                                    }
                                    if (js6Var2.a > js6Var2.b && i13 == arrayList.size() - i6) {
                                        qed qedVar3 = Utilities.c;
                                        if (Math.abs(qedVar3.nextInt(i14)) == 0) {
                                            i2 = i6;
                                            js6 js6Var3 = new js6();
                                            js6Var3.a = 0;
                                            js6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            js6Var3.b = Math.abs(((int) qedVar3.nextLong()) % 6) + i14;
                                            arrayList.add(js6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(js6Var2.a, height + 1);
                                        max = Math.max(0, js6Var2.a - js6Var2.b);
                                        while (max < min) {
                                            int i16 = laVar2.b;
                                            float f11 = i16 * i12;
                                            float f12 = i16 * max;
                                            if (((RectF) laVar2.c).contains(f11, f12)) {
                                                i3 = height;
                                                i4 = width;
                                                laVar = laVar2;
                                                i5 = i12;
                                            } else {
                                                float i17 = Utilities.i(((f10 - ((js6Var2.a - max) / (js6Var2.b - 1))) * 0.8f) + f4, f10, 0.0f);
                                                is6 is6Var3 = ((is6[][]) laVar2.g)[i12][max];
                                                la laVar3 = (la) is6Var3.d;
                                                i3 = height;
                                                i4 = width;
                                                long j3 = is6Var3.a - j2;
                                                laVar = laVar2;
                                                if (j3 < j) {
                                                    float i18 = Utilities.i(1.0f - (j3 / f9), 1.0f, 0.0f);
                                                    Paint paint = (Paint) laVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) laVar3.d;
                                                    i5 = i12;
                                                    paint.setAlpha((int) jo4.y(1.0f, i18, i17, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[is6Var3.b], f11, f12, paint);
                                                    paint.setAlpha((int) (i17 * i18 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[is6Var3.c], f11, f12, paint);
                                                    paint.setAlpha(sv7.d4);
                                                    if (i18 >= 1.0f) {
                                                        is6Var3.b = is6Var3.c;
                                                        is6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        is6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % sv7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = i12;
                                                    ((Paint) laVar3.h).setAlpha((int) (i17 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) laVar3.d)[is6Var3.b], f11, f12, (Paint) laVar3.h);
                                                }
                                            }
                                            max++;
                                            width = i4;
                                            height = i3;
                                            laVar2 = laVar;
                                            i12 = i5;
                                            f10 = 1.0f;
                                        }
                                        i13++;
                                        i6 = i2;
                                        currentTimeMillis = j2;
                                        i8 = 4;
                                        f10 = 1.0f;
                                    }
                                }
                                j2 = currentTimeMillis;
                                i2 = i6;
                                min = Math.min(js6Var2.a, height + 1);
                                max = Math.max(0, js6Var2.a - js6Var2.b);
                                while (max < min) {
                                }
                                i13++;
                                i6 = i2;
                                currentTimeMillis = j2;
                                i8 = 4;
                                f10 = 1.0f;
                            }
                            i12++;
                            i7 = 0;
                            i8 = 4;
                            f10 = 1.0f;
                        }
                    }
                    i = i6;
                } else {
                    i = 1;
                    float f13 = 2.0f;
                    if (z4bVar != null) {
                        z4bVar.d(canvas);
                    } else if (ryaVar != null) {
                        Paint paint2 = ryaVar.c;
                        if (this.I != null) {
                            float i19 = Utilities.i(r3.getCurrentPosition() / this.I.getDuration(), 1.0f, 0.0f);
                            int i20 = (int) (i19 / 0.11111111f);
                            int i21 = i20 + 1;
                            float c = o40.c(i20, 0.11111111f, i19, 0.11111111f);
                            float[] fArr = V;
                            f3 = i21 < 10 ? (fArr[i21] * c) + ((1.0f - c) * fArr[i20]) : fArr[i20];
                        } else {
                            f3 = 0.2f;
                        }
                        ryaVar.f = (((1.0f - Utilities.i(this.H / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f3;
                        ArrayList arrayList2 = ryaVar.e;
                        int o = hp2.o(eyb.v0(null, eyb.Ik, false), 80);
                        if (ryaVar.g != o) {
                            ryaVar.g = o;
                            paint2.setColor(o);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                            qya qyaVar = (qya) arrayList2.get(i22);
                            rya ryaVar2 = qyaVar.g;
                            float[] fArr2 = ryaVar2.d;
                            int i23 = i22 << 2;
                            float f14 = qyaVar.a;
                            fArr2[i23] = f14;
                            fArr2[i23 + 1] = qyaVar.b;
                            fArr2[i23 + 2] = (bm.M(30.0f) * qyaVar.c) + f14;
                            fArr2[i23 + 3] = (bm.M(30.0f) * qyaVar.d) + qyaVar.b;
                            float M2 = bm.M(4.0f);
                            float f15 = ryaVar2.h;
                            float f16 = (f15 / 660.0f) * M2 * ryaVar2.f;
                            float f17 = (qyaVar.c * f16) + qyaVar.a;
                            qyaVar.a = f17;
                            float f18 = (qyaVar.d * f16) + qyaVar.b;
                            qyaVar.b = f18;
                            float f19 = qyaVar.f;
                            if (f19 != 1.0f) {
                                float f20 = (f15 / 200.0f) + f19;
                                qyaVar.f = f20;
                                if (f20 > 1.0f) {
                                    qyaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > qyaVar.e || !ryaVar.b.contains(f17, f18)) {
                                qyaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(ryaVar.d, paint2);
                    } else {
                        jm5 jm5Var = this.Q;
                        if (jm5Var != null) {
                            ArrayList arrayList3 = jm5Var.g;
                            System.currentTimeMillis();
                            int i24 = 0;
                            while (i24 < arrayList3.size()) {
                                im5 im5Var = (im5) arrayList3.get(i24);
                                jm5 jm5Var2 = im5Var.m;
                                Paint paint3 = jm5Var2.f;
                                float f21 = im5Var.l;
                                if (f21 != 1.0f) {
                                    f2 = f5;
                                    float f22 = (jm5Var2.h / im5Var.j) + f21;
                                    im5Var.l = f22;
                                    if (f22 > 1.0f) {
                                        im5Var.l = 1.0f;
                                    }
                                } else {
                                    f2 = f5;
                                }
                                if (im5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(im5Var.l - f2, d)) * 4.0f);
                                    float f23 = l4c.f(pow2, 0.4f, 0.7f, im5Var.k / jm5Var2.b);
                                    float f24 = f13;
                                    qs9.m(im5Var.i, f24, im5Var.c, im5Var.b - (im5Var.h / f13), canvas);
                                    canvas.scale(f23, f23, im5Var.h / f24, im5Var.i / f24);
                                    paint3.setAlpha((int) (im5Var.d * pow2));
                                    canvas.drawBitmap(im5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (im5Var.l >= 1.0f) {
                                    im5Var.a(i24, false);
                                }
                                i24++;
                                f5 = f2;
                                d = 2.0d;
                                f13 = 2.0f;
                            }
                        }
                    }
                }
                canvas.restore();
                invalidate();
                float min2 = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * f);
                float measuredWidth = (getMeasuredWidth() - (0.671f * min2)) / 2.0f;
                float f25 = 0.0671f * min2;
                this.N = f25;
                z = this.d;
                if (z) {
                    rectF = bm.P;
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight() + this.N);
                } else {
                    rectF = bm.P;
                    rectF.set(measuredWidth, -f25, getMeasuredWidth() - measuredWidth, min2);
                }
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                canvas.drawRoundRect(rectF, this.N + bm.M(3.0f), this.N + bm.M(3.0f), this.c);
                rectF.inset(bm.M(3.0f), bm.M(3.0f));
                float f26 = this.N;
                Paint paint4 = this.b;
                canvas.drawRoundRect(rectF, f26, f26, paint4);
                if (z) {
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight());
                } else {
                    rectF.set(measuredWidth, 0.0f, getMeasuredWidth() - measuredWidth, min2);
                }
                M = this.N - bm.M(3.0f);
                this.N = M;
                py9Var = this.L;
                if (py9Var != null && py9Var.f != M) {
                    if (M <= 0.05f) {
                        i = 0;
                    }
                    Paint paint5 = py9Var.c;
                    if (i == 0) {
                        paint5.setShader(py9Var.d);
                    } else {
                        paint5.setShader(null);
                    }
                    py9Var.f = M;
                    py9Var.invalidateSelf();
                }
                sf1Var = this.M;
                if (sf1Var != null) {
                    sf1Var.b = this.N;
                }
                float f27 = this.N;
                ImageReceiver imageReceiver = this.n;
                if (z) {
                    int i25 = (int) f27;
                    imageReceiver.r0(i25, i25, 0, 0);
                } else {
                    int i26 = (int) f27;
                    imageReceiver.r0(0, 0, i26, i26);
                }
                if (!this.G) {
                    imageReceiver.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver.h(canvas, null);
                }
                super.dispatchDraw(canvas);
                if (z) {
                    canvas.drawCircle(imageReceiver.r(), imageReceiver.M0 + bm.M(12.0f), bm.M(6.0f), paint4);
                    return;
                }
                return;
            }
        }
        i = 1;
        f = 0.9f;
        float min22 = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * f);
        float measuredWidth2 = (getMeasuredWidth() - (0.671f * min22)) / 2.0f;
        float f252 = 0.0671f * min22;
        this.N = f252;
        z = this.d;
        if (z) {
        }
        rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
        rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
        canvas.drawRoundRect(rectF, this.N + bm.M(3.0f), this.N + bm.M(3.0f), this.c);
        rectF.inset(bm.M(3.0f), bm.M(3.0f));
        float f262 = this.N;
        Paint paint42 = this.b;
        canvas.drawRoundRect(rectF, f262, f262, paint42);
        if (z) {
        }
        M = this.N - bm.M(3.0f);
        this.N = M;
        py9Var = this.L;
        if (py9Var != null) {
            if (M <= 0.05f) {
            }
            Paint paint52 = py9Var.c;
            if (i == 0) {
            }
            py9Var.f = M;
            py9Var.invalidateSelf();
        }
        sf1Var = this.M;
        if (sf1Var != null) {
        }
        float f272 = this.N;
        ImageReceiver imageReceiver2 = this.n;
        if (z) {
        }
        if (!this.G) {
        }
        super.dispatchDraw(canvas);
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
        if (!this.G) {
            a();
        }
        sv7.f(this.s).b(this, sv7.a2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        sv7.f(this.s).n(this, sv7.a2);
        jm5 jm5Var = this.Q;
        if (jm5Var != null) {
            HashMap hashMap = jm5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.Q = null;
        }
        un2 un2Var = this.I;
        if (un2Var != null) {
            this.U = un2Var.getCurrentPosition();
            this.I.release(new vc((byte) 10));
            this.I = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        RectF rectF;
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        float min = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.9f);
        float measuredWidth2 = (getMeasuredWidth() - (0.671f * min)) / 2.0f;
        if (this.d) {
            rectF = bm.P;
            rectF.set(measuredWidth2, -this.N, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = bm.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.N);
        }
        if (this.T != measuredWidth) {
            this.T = measuredWidth;
            la laVar = this.R;
            if (laVar != null) {
                RectF rectF2 = (RectF) laVar.c;
                ((Rect) laVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(bm.M(16.0f), bm.M(16.0f));
            }
            z4b z4bVar = this.O;
            if (z4bVar != null) {
                RectF rectF3 = z4bVar.c;
                RectF rectF4 = z4bVar.a;
                byte b = this.w;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(bm.M(30.0f), bm.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    z4bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                z4bVar.f();
                rectF3.set(rectF);
                rectF3.inset(bm.M(10.0f), bm.M(10.0f));
            }
            rya ryaVar = this.P;
            if (ryaVar != null) {
                RectF rectF5 = ryaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ryaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(bm.M(100.0f), bm.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = ryaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((qya) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            jm5 jm5Var = this.Q;
            if (jm5Var != null) {
                jm5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.d.inset(bm.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.Q.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((im5) arrayList2.get(i6)).a(i6, true);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float min = (int) (Math.min(size2, size) * 0.9f);
        float f = size;
        float f2 = (f - (0.671f * min)) / 2.0f;
        this.N = 0.0671f * min;
        iqc iqcVar = this.J;
        iqcVar.invalidateOutline();
        if (this.d) {
            rectF = bm.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = bm.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        iqcVar.getLayoutParams().width = (int) rectF.width();
        iqcVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) iqcVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) iqcVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // i38
    public void setOffset(float f) {
        boolean z;
        boolean z2 = this.d;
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
            this.H = Math.abs(measuredWidth);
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
            this.H = Math.abs(measuredWidth2);
        }
        if (z != this.x) {
            this.x = z;
            c();
        }
        if (r4 != this.F) {
            this.F = r4;
            ImageReceiver imageReceiver = this.n;
            imageReceiver.u0 = r4;
            if (r4) {
                imageReceiver.w0(false);
                b();
                return;
            }
            un2 un2Var = this.I;
            if (un2Var != null) {
                this.U = un2Var.getCurrentPosition();
                this.I.release(new vc((byte) 10));
                this.I = null;
            }
            imageReceiver.x0();
        }
    }
}
