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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class flc extends FrameLayout implements ez7, kr7 {
    public static final float[] V = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public lm2 I;
    public final dlc J;
    public final TextureView K;
    public final ku9 L;
    public final se1 M;
    public float N;
    public final d0b O;
    public final aua P;
    public yi5 Q;
    public final ha R;
    public final TLRPC.Document S;
    public int T;
    public long U;
    public final jlb a;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public hxb r;
    public final int s;
    public final byte w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0186  */
    /* JADX WARN: Type inference failed for: r9v15, types: [android.graphics.Bitmap[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public flc(Context context, jlb jlbVar, int i, int i2, atb atbVar) {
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
        this.a = jlbVar;
        paint.setColor(-16777216);
        paint2.setColor(yn2.f(0.5f, etb.v0(etb.Dk, atbVar), -16777216));
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = nv6.d0(i).E;
        String p0 = PremiumPreviewFragment.p0(i2);
        if (tL_help_premiumPromo != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= tL_help_premiumPromo.video_sections.size()) {
                    i3 = -1;
                    break;
                } else if (tL_help_premiumPromo.video_sections.get(i3).equals(p0)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                TLRPC.Document document = tL_help_premiumPromo.videos.get(i3);
                elc elcVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.L = new ku9(getResources(), hq5.B("b", document.thumbs.get(i4).bytes));
                        te1 te1Var = new te1();
                        te1Var.m = 4.0f;
                        te1Var.g = 3.5f;
                        te1Var.l = true;
                        jlb jlbVar2 = this.a;
                        te1Var.o = this;
                        this.M = new se1(te1Var, jlbVar2);
                        elcVar = new elc(this, this.L, this.M);
                        elcVar.x = true;
                    }
                }
                this.h = ud4.s(null, document);
                zArr = null;
                this.n.d0(null, null, elcVar, null, tL_help_premiumPromo, 1);
                ud4.H(this.s).Z(document, tL_help_premiumPromo, 3, 0);
                this.S = document;
                Utilities.e.c(new j9c(this, document, (byte) 27));
                if (i2 != 1) {
                    ha haVar = new ha(b);
                    haVar.c = new RectF();
                    ?? r9 = new Bitmap[16];
                    haVar.d = r9;
                    haVar.e = new Rect();
                    haVar.h = new Paint();
                    this.R = haVar;
                    haVar.b = gl.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(gl.o1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(haVar.b);
                    textPaint.setColor(yn2.o(etb.w0(zArr, etb.Qk, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = haVar.b;
                        r9[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(r9[i5]).drawText(Character.toString((char) i6), r13 >> 1, haVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == 3 || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    d0b d0bVar = new d0b(40);
                    this.O = d0bVar;
                    d0bVar.o = 3.0f;
                    d0bVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        d0bVar.r = (byte) 14;
                        d0bVar.s = (byte) 18;
                        d0bVar.t = (byte) 18;
                    } else {
                        d0bVar.r = (byte) 14;
                        d0bVar.s = (byte) 16;
                        d0bVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        d0bVar.G = true;
                    }
                    d0bVar.w = 0.98f;
                    d0bVar.v = 0.98f;
                    d0bVar.u = 0.98f;
                    d0bVar.o = 4.0f;
                    d0bVar.O = atbVar;
                    d0bVar.P = etb.Qk;
                    d0bVar.c();
                } else if (i2 == 2) {
                    aua auaVar = new aua();
                    this.P = auaVar;
                    ArrayList arrayList = auaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new zta(auaVar));
                        }
                    }
                    int o = yn2.o(etb.w0(zArr, etb.Qk, false), 80);
                    if (auaVar.g != o) {
                        auaVar.g = o;
                        auaVar.c.setColor(o);
                    }
                } else if (i2 == 13) {
                    yi5 yi5Var = new yi5();
                    this.Q = yi5Var;
                    ArrayList arrayList2 = yi5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new xi5(yi5Var));
                        }
                    }
                } else {
                    d0b d0bVar2 = new d0b(wja.o() == 2 ? 800 : wja.o() == 1 ? 400 : 100);
                    this.O = d0bVar2;
                    d0bVar2.O = atbVar;
                    d0bVar2.P = etb.Qk;
                    d0bVar2.r = (byte) 4;
                    d0bVar2.w = 0.98f;
                    d0bVar2.v = 0.98f;
                    d0bVar2.u = 0.98f;
                    d0bVar2.G = true;
                    d0bVar2.o = 4.0f;
                    d0bVar2.H = true;
                    d0bVar2.J = true;
                    d0bVar2.L = false;
                    d0bVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.d = true;
                }
                dlc dlcVar = new dlc(this, context);
                this.J = dlcVar;
                dlcVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.K = textureView;
                dlcVar.addView(textureView);
                setWillNotDraw(false);
                addView(dlcVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.d = true;
        dlc dlcVar2 = new dlc(this, context);
        this.J = dlcVar2;
        dlcVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.K = textureView2;
        dlcVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(dlcVar2);
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || wja.x0) {
            File file2 = this.e;
            if (file2 == null || !file2.exists()) {
                this.f = 0.671f;
            } else {
                if ((or7.e().p & 512) != 0) {
                    hxb hxbVar = this.r;
                    if (hxbVar != null) {
                        gl.r(hxbVar);
                    }
                    hxb hxbVar2 = new hxb(this, (byte) 26);
                    this.r = hxbVar2;
                    gl.e3(hxbVar2, 300L);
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
        if ((this.e != null || wja.x0) && this.I == null) {
            this.J.a(this.f, 0);
            lm2 lm2Var = new lm2(this, (byte) 1);
            this.I = lm2Var;
            TextureView textureView = this.K;
            lm2Var.with(textureView);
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
                    sb.append(ud4.H(i).G(nv6.d0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(ud4.C(document), "UTF-8"));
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.Y1) {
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
        ha haVar;
        int i5;
        boolean z;
        RectF rectF;
        float M;
        ku9 ku9Var;
        se1 se1Var;
        ha haVar2 = this.R;
        aua auaVar = this.P;
        int i6 = 1;
        int i7 = 0;
        d0b d0bVar = this.O;
        if (d0bVar != null || auaVar != null || this.Q != null || haVar2 != null) {
            float f5 = 0.5f;
            if (this.H < 0.5f) {
                float f6 = 1.0f;
                f = 0.9f;
                double d = 2.0d;
                float pow = (float) Math.pow(1.0f - r11, 2.0d);
                canvas.save();
                canvas.scale(pow, pow, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (haVar2 != null) {
                    Rect rect = (Rect) haVar2.e;
                    int width = rect.width() / haVar2.b;
                    int height = rect.height() / haVar2.b;
                    if (width != 0 && height != 0) {
                        float f7 = 150.0f;
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList[] arrayListArr = (ArrayList[]) haVar2.f;
                        int i8 = 4;
                        if (arrayListArr != null) {
                            f4 = 0.2f;
                        } else {
                            f4 = 0.2f;
                        }
                        haVar2.f = new ArrayList[width + 1];
                        for (int i9 = 0; i9 <= width; i9++) {
                            ((ArrayList[]) haVar2.f)[i9] = new ArrayList();
                            vo6 vo6Var = new vo6();
                            i9d i9dVar = Utilities.c;
                            vo6Var.a = Math.abs(((int) i9dVar.nextLong()) % height);
                            vo6Var.c = currentTimeMillis;
                            vo6Var.b = Math.abs(((int) i9dVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) haVar2.f)[i9].add(vo6Var);
                        }
                        uo6[][] uo6VarArr = (uo6[][]) haVar2.g;
                        if (uo6VarArr != null) {
                            j = 150;
                            if (uo6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        haVar2.g = new uo6[width + 1][];
                        int i10 = 0;
                        while (i10 <= width) {
                            ((uo6[][]) haVar2.g)[i10] = new uo6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                uo6[][] uo6VarArr2 = (uo6[][]) haVar2.g;
                                uo6[] uo6VarArr3 = uo6VarArr2[i10];
                                float f8 = f7;
                                uo6 uo6Var = new uo6();
                                uo6Var.d = haVar2;
                                uo6VarArr3[i11] = uo6Var;
                                uo6 uo6Var2 = uo6VarArr2[i10][i11];
                                uo6Var2.getClass();
                                i9d i9dVar2 = Utilities.c;
                                uo6Var2.b = Math.abs(((int) i9dVar2.nextLong()) % 16);
                                uo6Var2.c = Math.abs(((int) i9dVar2.nextLong()) % 16);
                                uo6Var2.a = Math.abs(((int) i9dVar2.nextLong()) % or7.W4) + currentTimeMillis + j;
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
                            ArrayList arrayList = ((ArrayList[]) haVar2.f)[i12];
                            int i13 = i7;
                            while (i13 < arrayList.size()) {
                                vo6 vo6Var2 = (vo6) arrayList.get(i13);
                                int i14 = i8;
                                if (currentTimeMillis - vo6Var2.c > 50) {
                                    int i15 = vo6Var2.a + i6;
                                    vo6Var2.a = i15;
                                    vo6Var2.c = currentTimeMillis;
                                    if (i15 - vo6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            vo6Var2.a = 0;
                                            vo6Var2.c = currentTimeMillis;
                                            vo6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(vo6Var2);
                                            i13--;
                                        }
                                    }
                                    if (vo6Var2.a > vo6Var2.b && i13 == arrayList.size() - i6) {
                                        i9d i9dVar3 = Utilities.c;
                                        if (Math.abs(i9dVar3.nextInt(i14)) == 0) {
                                            i2 = i6;
                                            vo6 vo6Var3 = new vo6();
                                            vo6Var3.a = 0;
                                            vo6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            vo6Var3.b = Math.abs(((int) i9dVar3.nextLong()) % 6) + i14;
                                            arrayList.add(vo6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(vo6Var2.a, height + 1);
                                        max = Math.max(0, vo6Var2.a - vo6Var2.b);
                                        while (max < min) {
                                            int i16 = haVar2.b;
                                            float f11 = i16 * i12;
                                            float f12 = i16 * max;
                                            if (((RectF) haVar2.c).contains(f11, f12)) {
                                                i3 = height;
                                                i4 = width;
                                                haVar = haVar2;
                                                i5 = i12;
                                            } else {
                                                float i17 = Utilities.i(((f10 - ((vo6Var2.a - max) / (vo6Var2.b - 1))) * 0.8f) + f4, f10, 0.0f);
                                                uo6 uo6Var3 = ((uo6[][]) haVar2.g)[i12][max];
                                                ha haVar3 = (ha) uo6Var3.d;
                                                i3 = height;
                                                i4 = width;
                                                long j3 = uo6Var3.a - j2;
                                                haVar = haVar2;
                                                if (j3 < j) {
                                                    float i18 = Utilities.i(1.0f - (j3 / f9), 1.0f, 0.0f);
                                                    Paint paint = (Paint) haVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) haVar3.d;
                                                    i5 = i12;
                                                    paint.setAlpha((int) nf4.z(1.0f, i18, i17, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[uo6Var3.b], f11, f12, paint);
                                                    paint.setAlpha((int) (i17 * i18 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[uo6Var3.c], f11, f12, paint);
                                                    paint.setAlpha(or7.d4);
                                                    if (i18 >= 1.0f) {
                                                        uo6Var3.b = uo6Var3.c;
                                                        uo6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        uo6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % or7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = i12;
                                                    ((Paint) haVar3.h).setAlpha((int) (i17 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) haVar3.d)[uo6Var3.b], f11, f12, (Paint) haVar3.h);
                                                }
                                            }
                                            max++;
                                            width = i4;
                                            height = i3;
                                            haVar2 = haVar;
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
                                min = Math.min(vo6Var2.a, height + 1);
                                max = Math.max(0, vo6Var2.a - vo6Var2.b);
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
                    if (d0bVar != null) {
                        d0bVar.d(canvas);
                    } else if (auaVar != null) {
                        Paint paint2 = auaVar.c;
                        if (this.I != null) {
                            float i19 = Utilities.i(r3.getCurrentPosition() / this.I.getDuration(), 1.0f, 0.0f);
                            int i20 = (int) (i19 / 0.11111111f);
                            int i21 = i20 + 1;
                            float c = m00.c(i20, 0.11111111f, i19, 0.11111111f);
                            float[] fArr = V;
                            f3 = i21 < 10 ? (fArr[i21] * c) + ((1.0f - c) * fArr[i20]) : fArr[i20];
                        } else {
                            f3 = 0.2f;
                        }
                        auaVar.f = (((1.0f - Utilities.i(this.H / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f3;
                        ArrayList arrayList2 = auaVar.e;
                        int o = yn2.o(etb.w0(null, etb.Qk, false), 80);
                        if (auaVar.g != o) {
                            auaVar.g = o;
                            paint2.setColor(o);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                            zta ztaVar = (zta) arrayList2.get(i22);
                            aua auaVar2 = ztaVar.g;
                            float[] fArr2 = auaVar2.d;
                            int i23 = i22 << 2;
                            float f14 = ztaVar.a;
                            fArr2[i23] = f14;
                            fArr2[i23 + 1] = ztaVar.b;
                            fArr2[i23 + 2] = (gl.M(30.0f) * ztaVar.c) + f14;
                            fArr2[i23 + 3] = (gl.M(30.0f) * ztaVar.d) + ztaVar.b;
                            float M2 = gl.M(4.0f);
                            float f15 = auaVar2.h;
                            float f16 = (f15 / 660.0f) * M2 * auaVar2.f;
                            float f17 = (ztaVar.c * f16) + ztaVar.a;
                            ztaVar.a = f17;
                            float f18 = (ztaVar.d * f16) + ztaVar.b;
                            ztaVar.b = f18;
                            float f19 = ztaVar.f;
                            if (f19 != 1.0f) {
                                float f20 = (f15 / 200.0f) + f19;
                                ztaVar.f = f20;
                                if (f20 > 1.0f) {
                                    ztaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > ztaVar.e || !auaVar.b.contains(f17, f18)) {
                                ztaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(auaVar.d, paint2);
                    } else {
                        yi5 yi5Var = this.Q;
                        if (yi5Var != null) {
                            ArrayList arrayList3 = yi5Var.g;
                            System.currentTimeMillis();
                            int i24 = 0;
                            while (i24 < arrayList3.size()) {
                                xi5 xi5Var = (xi5) arrayList3.get(i24);
                                yi5 yi5Var2 = xi5Var.m;
                                Paint paint3 = yi5Var2.f;
                                float f21 = xi5Var.l;
                                if (f21 != 1.0f) {
                                    f2 = f5;
                                    float f22 = (yi5Var2.h / xi5Var.j) + f21;
                                    xi5Var.l = f22;
                                    if (f22 > 1.0f) {
                                        xi5Var.l = 1.0f;
                                    }
                                } else {
                                    f2 = f5;
                                }
                                if (xi5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(xi5Var.l - f2, d)) * 4.0f);
                                    float A = psb.A(pow2, 0.4f, 0.7f, xi5Var.k / yi5Var2.b);
                                    float f23 = f13;
                                    nm9.m(xi5Var.i, f23, xi5Var.c, xi5Var.b - (xi5Var.h / f13), canvas);
                                    canvas.scale(A, A, xi5Var.h / f23, xi5Var.i / f23);
                                    paint3.setAlpha((int) (xi5Var.d * pow2));
                                    canvas.drawBitmap(xi5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (xi5Var.l >= 1.0f) {
                                    xi5Var.a(i24, false);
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
                float f24 = 0.0671f * min2;
                this.N = f24;
                z = this.d;
                if (z) {
                    rectF = gl.P;
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight() + this.N);
                } else {
                    rectF = gl.P;
                    rectF.set(measuredWidth, -f24, getMeasuredWidth() - measuredWidth, min2);
                }
                rectF.inset(-gl.M(3.0f), -gl.M(3.0f));
                rectF.inset(-gl.M(3.0f), -gl.M(3.0f));
                canvas.drawRoundRect(rectF, this.N + gl.M(3.0f), this.N + gl.M(3.0f), this.c);
                rectF.inset(gl.M(3.0f), gl.M(3.0f));
                float f25 = this.N;
                Paint paint4 = this.b;
                canvas.drawRoundRect(rectF, f25, f25, paint4);
                if (z) {
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight());
                } else {
                    rectF.set(measuredWidth, 0.0f, getMeasuredWidth() - measuredWidth, min2);
                }
                M = this.N - gl.M(3.0f);
                this.N = M;
                ku9Var = this.L;
                if (ku9Var != null && ku9Var.f != M) {
                    if (M <= 0.05f) {
                        i = 0;
                    }
                    Paint paint5 = ku9Var.c;
                    if (i == 0) {
                        paint5.setShader(ku9Var.d);
                    } else {
                        paint5.setShader(null);
                    }
                    ku9Var.f = M;
                    ku9Var.invalidateSelf();
                }
                se1Var = this.M;
                if (se1Var != null) {
                    se1Var.b = this.N;
                }
                float f26 = this.N;
                ImageReceiver imageReceiver = this.n;
                if (z) {
                    int i25 = (int) f26;
                    imageReceiver.r0(i25, i25, 0, 0);
                } else {
                    int i26 = (int) f26;
                    imageReceiver.r0(0, 0, i26, i26);
                }
                if (!this.G) {
                    imageReceiver.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver.h(canvas, null);
                }
                super.dispatchDraw(canvas);
                if (z) {
                    canvas.drawCircle(imageReceiver.r(), imageReceiver.M0 + gl.M(12.0f), gl.M(6.0f), paint4);
                    return;
                }
                return;
            }
        }
        i = 1;
        f = 0.9f;
        float min22 = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * f);
        float measuredWidth2 = (getMeasuredWidth() - (0.671f * min22)) / 2.0f;
        float f242 = 0.0671f * min22;
        this.N = f242;
        z = this.d;
        if (z) {
        }
        rectF.inset(-gl.M(3.0f), -gl.M(3.0f));
        rectF.inset(-gl.M(3.0f), -gl.M(3.0f));
        canvas.drawRoundRect(rectF, this.N + gl.M(3.0f), this.N + gl.M(3.0f), this.c);
        rectF.inset(gl.M(3.0f), gl.M(3.0f));
        float f252 = this.N;
        Paint paint42 = this.b;
        canvas.drawRoundRect(rectF, f252, f252, paint42);
        if (z) {
        }
        M = this.N - gl.M(3.0f);
        this.N = M;
        ku9Var = this.L;
        if (ku9Var != null) {
            if (M <= 0.05f) {
            }
            Paint paint52 = ku9Var.c;
            if (i == 0) {
            }
            ku9Var.f = M;
            ku9Var.invalidateSelf();
        }
        se1Var = this.M;
        if (se1Var != null) {
        }
        float f262 = this.N;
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
        or7.f(this.s).b(this, or7.Y1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        or7.f(this.s).n(this, or7.Y1);
        yi5 yi5Var = this.Q;
        if (yi5Var != null) {
            HashMap hashMap = yi5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.Q = null;
        }
        lm2 lm2Var = this.I;
        if (lm2Var != null) {
            this.U = lm2Var.getCurrentPosition();
            this.I.release(new jc((byte) 10));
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
            rectF = gl.P;
            rectF.set(measuredWidth2, -this.N, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = gl.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.N);
        }
        if (this.T != measuredWidth) {
            this.T = measuredWidth;
            ha haVar = this.R;
            if (haVar != null) {
                RectF rectF2 = (RectF) haVar.c;
                ((Rect) haVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(gl.M(16.0f), gl.M(16.0f));
            }
            d0b d0bVar = this.O;
            if (d0bVar != null) {
                RectF rectF3 = d0bVar.c;
                RectF rectF4 = d0bVar.a;
                byte b = this.w;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(gl.M(30.0f), gl.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    d0bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                d0bVar.f();
                rectF3.set(rectF);
                rectF3.inset(gl.M(10.0f), gl.M(10.0f));
            }
            aua auaVar = this.P;
            if (auaVar != null) {
                RectF rectF5 = auaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                auaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(gl.M(100.0f), gl.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = auaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((zta) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            yi5 yi5Var = this.Q;
            if (yi5Var != null) {
                yi5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.d.inset(gl.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.Q.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((xi5) arrayList2.get(i6)).a(i6, true);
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
        dlc dlcVar = this.J;
        dlcVar.invalidateOutline();
        if (this.d) {
            rectF = gl.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = gl.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        dlcVar.getLayoutParams().width = (int) rectF.width();
        dlcVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) dlcVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) dlcVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // ez7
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
            lm2 lm2Var = this.I;
            if (lm2Var != null) {
                this.U = lm2Var.getCurrentPosition();
                this.I.release(new jc((byte) 10));
                this.I = null;
            }
            imageReceiver.x0();
        }
    }
}
