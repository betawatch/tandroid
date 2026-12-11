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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hoc extends FrameLayout implements c28, nu7 {
    public static final float[] V = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public in2 I;
    public final foc J;
    public final TextureView K;
    public final fx9 L;
    public final of1 M;
    public float N;
    public final j3b O;
    public final exa P;
    public ll5 Q;
    public final ka R;
    public final TLRPC.Document S;
    public int T;
    public long U;
    public final pob a;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public jnc r;
    public final int s;
    public final byte w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hoc(Context context, pob pobVar, int i, int i2, ewb ewbVar) {
        super(context);
        boolean z;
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
        this.a = pobVar;
        paint.setColor(-16777216);
        paint2.setColor(vo2.f(0.5f, jwb.w0(jwb.Bk, ewbVar), -16777216));
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = rx6.d0(i).E;
        String q0 = PremiumPreviewFragment.q0(i2);
        byte b2 = 18;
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
                goc gocVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.L = new fx9(getResources(), us5.B("b", document.thumbs.get(i4).bytes));
                        pf1 pf1Var = new pf1();
                        pf1Var.m = 4.0f;
                        pf1Var.g = 3.5f;
                        pf1Var.l = true;
                        pob pobVar2 = this.a;
                        pf1Var.o = this;
                        this.M = new of1(pf1Var, pobVar2);
                        gocVar = new goc(this, this.L, this.M);
                        gocVar.x = true;
                    }
                }
                this.h = gf4.s(null, document);
                z = 3;
                this.n.d0(null, null, gocVar, null, tL_help_premiumPromo, 1);
                gf4.H(this.s).Z(document, tL_help_premiumPromo, 3, 0);
                this.S = document;
                Utilities.e.b(new hjc(this, document, b2));
                if (i2 != 1) {
                    ka kaVar = new ka(b);
                    kaVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    kaVar.d = bitmapArr;
                    kaVar.e = new Rect();
                    kaVar.h = new Paint();
                    this.R = kaVar;
                    kaVar.b = am.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(am.q1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(kaVar.b);
                    textPaint.setColor(vo2.o(jwb.x0(null, jwb.Ok, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = kaVar.b;
                        bitmapArr[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(bitmapArr[i5]).drawText(Character.toString((char) i6), r13 >> 1, kaVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == z || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    j3b j3bVar = new j3b(40);
                    this.O = j3bVar;
                    j3bVar.o = 3.0f;
                    j3bVar.N = i2;
                    if (i2 == z || i2 == 24 || i2 == 43) {
                        j3bVar.r = (byte) 14;
                        j3bVar.s = (byte) 18;
                        j3bVar.t = (byte) 18;
                    } else {
                        j3bVar.r = (byte) 14;
                        j3bVar.s = (byte) 16;
                        j3bVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        j3bVar.G = true;
                    }
                    j3bVar.w = 0.98f;
                    j3bVar.v = 0.98f;
                    j3bVar.u = 0.98f;
                    j3bVar.o = 4.0f;
                    j3bVar.O = ewbVar;
                    j3bVar.P = jwb.Ok;
                    j3bVar.c();
                } else if (i2 == 2) {
                    exa exaVar = new exa();
                    this.P = exaVar;
                    ArrayList arrayList = exaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new dxa(exaVar));
                        }
                    }
                    int o = vo2.o(jwb.x0(null, jwb.Ok, false), 80);
                    if (exaVar.g != o) {
                        exaVar.g = o;
                        exaVar.c.setColor(o);
                    }
                } else if (i2 == 13) {
                    ll5 ll5Var = new ll5();
                    this.Q = ll5Var;
                    ArrayList arrayList2 = ll5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new kl5(ll5Var));
                        }
                    }
                } else {
                    j3b j3bVar2 = new j3b(uma.o() == 2 ? 800 : uma.o() == 1 ? 400 : 100);
                    this.O = j3bVar2;
                    j3bVar2.O = ewbVar;
                    j3bVar2.P = jwb.Ok;
                    j3bVar2.r = (byte) 4;
                    j3bVar2.w = 0.98f;
                    j3bVar2.v = 0.98f;
                    j3bVar2.u = 0.98f;
                    j3bVar2.G = true;
                    j3bVar2.o = 4.0f;
                    j3bVar2.H = true;
                    j3bVar2.J = true;
                    j3bVar2.L = false;
                    j3bVar2.c();
                }
                if (i2 != 1 || i2 == z || i2 == 11) {
                    this.d = true;
                }
                foc focVar = new foc(this, context);
                this.J = focVar;
                focVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.K = textureView;
                focVar.addView(textureView);
                setWillNotDraw(false);
                addView(focVar);
            }
        }
        z = 3;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.d = true;
        foc focVar2 = new foc(this, context);
        this.J = focVar2;
        focVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.K = textureView2;
        focVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(focVar2);
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || uma.w0) {
            File file2 = this.e;
            if (file2 == null || !file2.exists()) {
                this.f = 0.671f;
            } else {
                if ((ru7.e().p & 512) != 0) {
                    jnc jncVar = this.r;
                    if (jncVar != null) {
                        am.r(jncVar);
                    }
                    jnc jncVar2 = new jnc(this, (byte) 4);
                    this.r = jncVar2;
                    am.g3(jncVar2, 300L);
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
        if ((this.e != null || uma.w0) && this.I == null) {
            this.J.a(this.f, 0);
            in2 in2Var = new in2(this, (byte) 1);
            this.I = in2Var;
            TextureView textureView = this.K;
            in2Var.with(textureView);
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
                    sb.append(gf4.H(i).G(rx6.d0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(gf4.C(document), "UTF-8"));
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

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.a2) {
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
        ka kaVar;
        int i5;
        boolean z;
        RectF rectF;
        float M;
        fx9 fx9Var;
        of1 of1Var;
        ka kaVar2 = this.R;
        exa exaVar = this.P;
        int i6 = 1;
        int i7 = 0;
        j3b j3bVar = this.O;
        if (j3bVar != null || exaVar != null || this.Q != null || kaVar2 != null) {
            float f5 = 0.5f;
            if (this.H < 0.5f) {
                float f6 = 1.0f;
                f = 0.9f;
                double d = 2.0d;
                float pow = (float) Math.pow(1.0f - r11, 2.0d);
                canvas.save();
                canvas.scale(pow, pow, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (kaVar2 != null) {
                    Rect rect = (Rect) kaVar2.e;
                    int width = rect.width() / kaVar2.b;
                    int height = rect.height() / kaVar2.b;
                    if (width != 0 && height != 0) {
                        float f7 = 150.0f;
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList[] arrayListArr = (ArrayList[]) kaVar2.f;
                        int i8 = 4;
                        if (arrayListArr != null) {
                            f4 = 0.2f;
                        } else {
                            f4 = 0.2f;
                        }
                        kaVar2.f = new ArrayList[width + 1];
                        for (int i9 = 0; i9 <= width; i9++) {
                            ((ArrayList[]) kaVar2.f)[i9] = new ArrayList();
                            mr6 mr6Var = new mr6();
                            mcd mcdVar = Utilities.c;
                            mr6Var.a = Math.abs(((int) mcdVar.nextLong()) % height);
                            mr6Var.c = currentTimeMillis;
                            mr6Var.b = Math.abs(((int) mcdVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) kaVar2.f)[i9].add(mr6Var);
                        }
                        lr6[][] lr6VarArr = (lr6[][]) kaVar2.g;
                        if (lr6VarArr != null) {
                            j = 150;
                            if (lr6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        kaVar2.g = new lr6[width + 1][];
                        int i10 = 0;
                        while (i10 <= width) {
                            ((lr6[][]) kaVar2.g)[i10] = new lr6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                lr6[][] lr6VarArr2 = (lr6[][]) kaVar2.g;
                                lr6[] lr6VarArr3 = lr6VarArr2[i10];
                                float f8 = f7;
                                lr6 lr6Var = new lr6();
                                lr6Var.d = kaVar2;
                                lr6VarArr3[i11] = lr6Var;
                                lr6 lr6Var2 = lr6VarArr2[i10][i11];
                                lr6Var2.getClass();
                                mcd mcdVar2 = Utilities.c;
                                lr6Var2.b = Math.abs(((int) mcdVar2.nextLong()) % 16);
                                lr6Var2.c = Math.abs(((int) mcdVar2.nextLong()) % 16);
                                lr6Var2.a = Math.abs(((int) mcdVar2.nextLong()) % ru7.W4) + currentTimeMillis + j;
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
                            ArrayList arrayList = ((ArrayList[]) kaVar2.f)[i12];
                            int i13 = i7;
                            while (i13 < arrayList.size()) {
                                mr6 mr6Var2 = (mr6) arrayList.get(i13);
                                int i14 = i8;
                                if (currentTimeMillis - mr6Var2.c > 50) {
                                    int i15 = mr6Var2.a + i6;
                                    mr6Var2.a = i15;
                                    mr6Var2.c = currentTimeMillis;
                                    if (i15 - mr6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            mr6Var2.a = 0;
                                            mr6Var2.c = currentTimeMillis;
                                            mr6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(mr6Var2);
                                            i13--;
                                        }
                                    }
                                    if (mr6Var2.a > mr6Var2.b && i13 == arrayList.size() - i6) {
                                        mcd mcdVar3 = Utilities.c;
                                        if (Math.abs(mcdVar3.nextInt(i14)) == 0) {
                                            i2 = i6;
                                            mr6 mr6Var3 = new mr6();
                                            mr6Var3.a = 0;
                                            mr6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            mr6Var3.b = Math.abs(((int) mcdVar3.nextLong()) % 6) + i14;
                                            arrayList.add(mr6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(mr6Var2.a, height + 1);
                                        max = Math.max(0, mr6Var2.a - mr6Var2.b);
                                        while (max < min) {
                                            int i16 = kaVar2.b;
                                            float f11 = i16 * i12;
                                            float f12 = i16 * max;
                                            if (((RectF) kaVar2.c).contains(f11, f12)) {
                                                i3 = height;
                                                i4 = width;
                                                kaVar = kaVar2;
                                                i5 = i12;
                                            } else {
                                                float i17 = Utilities.i(((f10 - ((mr6Var2.a - max) / (mr6Var2.b - 1))) * 0.8f) + f4, f10, 0.0f);
                                                lr6 lr6Var3 = ((lr6[][]) kaVar2.g)[i12][max];
                                                ka kaVar3 = (ka) lr6Var3.d;
                                                i3 = height;
                                                i4 = width;
                                                long j3 = lr6Var3.a - j2;
                                                kaVar = kaVar2;
                                                if (j3 < j) {
                                                    float i18 = Utilities.i(1.0f - (j3 / f9), 1.0f, 0.0f);
                                                    Paint paint = (Paint) kaVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) kaVar3.d;
                                                    i5 = i12;
                                                    paint.setAlpha((int) ah4.z(1.0f, i18, i17, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[lr6Var3.b], f11, f12, paint);
                                                    paint.setAlpha((int) (i17 * i18 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[lr6Var3.c], f11, f12, paint);
                                                    paint.setAlpha(ru7.d4);
                                                    if (i18 >= 1.0f) {
                                                        lr6Var3.b = lr6Var3.c;
                                                        lr6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        lr6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % ru7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = i12;
                                                    ((Paint) kaVar3.h).setAlpha((int) (i17 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) kaVar3.d)[lr6Var3.b], f11, f12, (Paint) kaVar3.h);
                                                }
                                            }
                                            max++;
                                            width = i4;
                                            height = i3;
                                            kaVar2 = kaVar;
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
                                min = Math.min(mr6Var2.a, height + 1);
                                max = Math.max(0, mr6Var2.a - mr6Var2.b);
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
                    if (j3bVar != null) {
                        j3bVar.d(canvas);
                    } else if (exaVar != null) {
                        Paint paint2 = exaVar.c;
                        if (this.I != null) {
                            float i19 = Utilities.i(r3.getCurrentPosition() / this.I.getDuration(), 1.0f, 0.0f);
                            int i20 = (int) (i19 / 0.11111111f);
                            int i21 = i20 + 1;
                            float c = j10.c(i20, 0.11111111f, i19, 0.11111111f);
                            float[] fArr = V;
                            f3 = i21 < 10 ? (fArr[i21] * c) + ((1.0f - c) * fArr[i20]) : fArr[i20];
                        } else {
                            f3 = 0.2f;
                        }
                        exaVar.f = (((1.0f - Utilities.i(this.H / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f3;
                        ArrayList arrayList2 = exaVar.e;
                        int o = vo2.o(jwb.x0(null, jwb.Ok, false), 80);
                        if (exaVar.g != o) {
                            exaVar.g = o;
                            paint2.setColor(o);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                            dxa dxaVar = (dxa) arrayList2.get(i22);
                            exa exaVar2 = dxaVar.g;
                            float[] fArr2 = exaVar2.d;
                            int i23 = i22 << 2;
                            float f14 = dxaVar.a;
                            fArr2[i23] = f14;
                            fArr2[i23 + 1] = dxaVar.b;
                            fArr2[i23 + 2] = (am.M(30.0f) * dxaVar.c) + f14;
                            fArr2[i23 + 3] = (am.M(30.0f) * dxaVar.d) + dxaVar.b;
                            float M2 = am.M(4.0f);
                            float f15 = exaVar2.h;
                            float f16 = (f15 / 660.0f) * M2 * exaVar2.f;
                            float f17 = (dxaVar.c * f16) + dxaVar.a;
                            dxaVar.a = f17;
                            float f18 = (dxaVar.d * f16) + dxaVar.b;
                            dxaVar.b = f18;
                            float f19 = dxaVar.f;
                            if (f19 != 1.0f) {
                                float f20 = (f15 / 200.0f) + f19;
                                dxaVar.f = f20;
                                if (f20 > 1.0f) {
                                    dxaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > dxaVar.e || !exaVar.b.contains(f17, f18)) {
                                dxaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(exaVar.d, paint2);
                    } else {
                        ll5 ll5Var = this.Q;
                        if (ll5Var != null) {
                            ArrayList arrayList3 = ll5Var.g;
                            System.currentTimeMillis();
                            int i24 = 0;
                            while (i24 < arrayList3.size()) {
                                kl5 kl5Var = (kl5) arrayList3.get(i24);
                                ll5 ll5Var2 = kl5Var.m;
                                Paint paint3 = ll5Var2.f;
                                float f21 = kl5Var.l;
                                if (f21 != 1.0f) {
                                    f2 = f5;
                                    float f22 = (ll5Var2.h / kl5Var.j) + f21;
                                    kl5Var.l = f22;
                                    if (f22 > 1.0f) {
                                        kl5Var.l = 1.0f;
                                    }
                                } else {
                                    f2 = f5;
                                }
                                if (kl5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(kl5Var.l - f2, d)) * 4.0f);
                                    float z2 = gwb.z(pow2, 0.4f, 0.7f, kl5Var.k / ll5Var2.b);
                                    float f23 = f13;
                                    gp9.n(kl5Var.i, f23, kl5Var.c, kl5Var.b - (kl5Var.h / f13), canvas);
                                    canvas.scale(z2, z2, kl5Var.h / f23, kl5Var.i / f23);
                                    paint3.setAlpha((int) (kl5Var.d * pow2));
                                    canvas.drawBitmap(kl5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (kl5Var.l >= 1.0f) {
                                    kl5Var.a(i24, false);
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
                    rectF = am.P;
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight() + this.N);
                } else {
                    rectF = am.P;
                    rectF.set(measuredWidth, -f24, getMeasuredWidth() - measuredWidth, min2);
                }
                rectF.inset(-am.M(3.0f), -am.M(3.0f));
                rectF.inset(-am.M(3.0f), -am.M(3.0f));
                canvas.drawRoundRect(rectF, this.N + am.M(3.0f), this.N + am.M(3.0f), this.c);
                rectF.inset(am.M(3.0f), am.M(3.0f));
                float f25 = this.N;
                Paint paint4 = this.b;
                canvas.drawRoundRect(rectF, f25, f25, paint4);
                if (z) {
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight());
                } else {
                    rectF.set(measuredWidth, 0.0f, getMeasuredWidth() - measuredWidth, min2);
                }
                M = this.N - am.M(3.0f);
                this.N = M;
                fx9Var = this.L;
                if (fx9Var != null && fx9Var.f != M) {
                    if (M <= 0.05f) {
                        i = 0;
                    }
                    Paint paint5 = fx9Var.c;
                    if (i == 0) {
                        paint5.setShader(fx9Var.d);
                    } else {
                        paint5.setShader(null);
                    }
                    fx9Var.f = M;
                    fx9Var.invalidateSelf();
                }
                of1Var = this.M;
                if (of1Var != null) {
                    of1Var.b = this.N;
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
                    canvas.drawCircle(imageReceiver.r(), imageReceiver.M0 + am.M(12.0f), am.M(6.0f), paint4);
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
        rectF.inset(-am.M(3.0f), -am.M(3.0f));
        rectF.inset(-am.M(3.0f), -am.M(3.0f));
        canvas.drawRoundRect(rectF, this.N + am.M(3.0f), this.N + am.M(3.0f), this.c);
        rectF.inset(am.M(3.0f), am.M(3.0f));
        float f252 = this.N;
        Paint paint42 = this.b;
        canvas.drawRoundRect(rectF, f252, f252, paint42);
        if (z) {
        }
        M = this.N - am.M(3.0f);
        this.N = M;
        fx9Var = this.L;
        if (fx9Var != null) {
            if (M <= 0.05f) {
            }
            Paint paint52 = fx9Var.c;
            if (i == 0) {
            }
            fx9Var.f = M;
            fx9Var.invalidateSelf();
        }
        of1Var = this.M;
        if (of1Var != null) {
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
        ru7.f(this.s).b(this, ru7.a2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        ru7.f(this.s).n(this, ru7.a2);
        ll5 ll5Var = this.Q;
        if (ll5Var != null) {
            HashMap hashMap = ll5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.Q = null;
        }
        in2 in2Var = this.I;
        if (in2Var != null) {
            this.U = in2Var.getCurrentPosition();
            this.I.release(new uc((byte) 10));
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
            rectF = am.P;
            rectF.set(measuredWidth2, -this.N, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = am.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.N);
        }
        if (this.T != measuredWidth) {
            this.T = measuredWidth;
            ka kaVar = this.R;
            if (kaVar != null) {
                RectF rectF2 = (RectF) kaVar.c;
                ((Rect) kaVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(am.M(16.0f), am.M(16.0f));
            }
            j3b j3bVar = this.O;
            if (j3bVar != null) {
                RectF rectF3 = j3bVar.c;
                RectF rectF4 = j3bVar.a;
                byte b = this.w;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(am.M(30.0f), am.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    j3bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                j3bVar.f();
                rectF3.set(rectF);
                rectF3.inset(am.M(10.0f), am.M(10.0f));
            }
            exa exaVar = this.P;
            if (exaVar != null) {
                RectF rectF5 = exaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                exaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(am.M(100.0f), am.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = exaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((dxa) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            ll5 ll5Var = this.Q;
            if (ll5Var != null) {
                ll5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.d.inset(am.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.Q.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((kl5) arrayList2.get(i6)).a(i6, true);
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
        foc focVar = this.J;
        focVar.invalidateOutline();
        if (this.d) {
            rectF = am.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = am.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        focVar.getLayoutParams().width = (int) rectF.width();
        focVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) focVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) focVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // c28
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
            in2 in2Var = this.I;
            if (in2Var != null) {
                this.U = in2Var.getCurrentPosition();
                this.I.release(new uc((byte) 10));
                this.I = null;
            }
            imageReceiver.x0();
        }
    }
}
