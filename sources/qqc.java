// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.view.View;
import j$.util.Comparator$-CC;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class qqc extends View implements qv7 {
    public String E;
    public int F;
    public final TextPaint G;
    public BitmapShader H;
    public final RectF I;
    public final Paint J;
    public final Paint K;
    public final RectF L;
    public final Matrix M;
    public final yi8 N;
    public jl8 O;
    public double P;
    public boolean Q;
    public final ImageReceiver R;
    public int S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public boolean a;
    public long a0;
    public fn b;
    public long b0;
    public long c;
    public int c0;
    public Uri d;
    public int d0;
    public Runnable e;
    public ArrayList e0;
    public oqc f;
    public TLRPC.Document f0;
    public String g0;
    public float h;
    public int h0;
    public int n;
    public int r;
    public boolean s;
    public Bitmap w;
    public Bitmap x;
    public final Drawable y;

    public qqc(Context context, yi8 yi8Var) {
        super(context);
        this.n = -1;
        TextPaint textPaint = new TextPaint(1);
        this.G = textPaint;
        this.I = new RectF();
        this.J = new Paint(2);
        this.K = new Paint(2);
        this.L = new RectF();
        this.M = new Matrix();
        this.W = new Path();
        this.h0 = -1;
        setVisibility(4);
        this.y = context.getResources().getDrawable(R.drawable.videopreview);
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        this.N = yi8Var;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.R = imageReceiver;
        imageReceiver.p0(this);
        imageReceiver.h1 = new h3c(this, (byte) 12);
    }

    public final void a() {
        if (this.e != null) {
            Utilities.e.a(this.e);
            this.e = null;
        }
        if (this.f != null) {
            Utilities.e.a(this.f);
            this.f = null;
        }
        fn fnVar = this.b;
        if (fnVar != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = fnVar.v0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(true);
            }
            if (fnVar.e0 != null) {
                fnVar.e0.h();
            }
        }
        Utilities.e.b(new tlc(this, (byte) 9));
        setVisibility(4);
        this.x = null;
        this.H = null;
        invalidate();
        this.n = -1;
        this.d = null;
        this.s = false;
        this.a = false;
        if (this.a0 != 0) {
            this.a0 = 0L;
            this.g0 = null;
            this.f0 = null;
            this.e0 = null;
            b(-1);
        }
    }

    public final void b(int i) {
        int i2 = this.h0;
        if (i2 == i) {
            return;
        }
        int i3 = uv7.b2;
        int i4 = uv7.a2;
        if (i == -1) {
            uv7.f(i2).n(this, i4);
            uv7.f(this.h0).n(this, i3);
        } else {
            uv7.f(i).b(this, i4);
            uv7.f(i).b(this, i3);
        }
        this.h0 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(db7 db7Var, xpc xpcVar) {
        TLRPC.Document document;
        long j;
        if (xpcVar == null) {
            return;
        }
        if (xpcVar.Y() > 0) {
            wpc wpcVar = null;
            for (int i = 0; i < xpcVar.Y(); i++) {
                ArrayList arrayList = xpcVar.Z(i).d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    wpc wpcVar2 = (wpc) obj;
                    if (wpcVar == null || ((!wpcVar.b() && wpcVar2.b()) || (wpcVar.b() == wpcVar2.b() && wpcVar2.i * wpcVar2.j < wpcVar.i * wpcVar.j))) {
                        wpcVar = wpcVar2;
                    }
                }
            }
            if (wpcVar != null && !wpcVar.b()) {
                int T = xpcVar.T();
                upc Z = (T < 0 || T >= xpcVar.Y()) ? null : xpcVar.Z(T);
                if (Z != null) {
                    wpcVar = Z.a();
                }
            }
            if (wpcVar != null) {
                if (!wpcVar.b()) {
                    a();
                    return;
                }
                wpcVar.b();
                if (!wpcVar.d.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = wpcVar.d;
                    tr3 tr3Var = Utilities.e;
                    jub jubVar = new jub((tk8) this, wpcVar, db7Var, (byte) 22);
                    this.e = jubVar;
                    tr3Var.b(jubVar);
                }
            }
        } else {
            Uri uri = xpcVar.G;
            if (uri != null) {
                "file".equalsIgnoreCase(uri.getScheme());
                if (!uri.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = uri;
                    tr3 tr3Var2 = Utilities.e;
                    jub jubVar2 = new jub((tk8) this, uri, db7Var, (byte) 21);
                    this.e = jubVar2;
                    tr3Var2.b(jubVar2);
                }
            }
        }
        TLRPC.MessageMedia n1 = db7.n1(db7Var);
        if (n1 != null) {
            TLRPC.Document document2 = n1.document;
            if (document2 == null || !"application/x-tgstoryboardmap".equalsIgnoreCase(document2.mime_type)) {
                ArrayList<TLRPC.Document> arrayList2 = n1.alt_documents;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document3 = arrayList2.get(i3);
                    i3++;
                    TLRPC.Document document4 = document3;
                    if ("application/x-tgstoryboardmap".equalsIgnoreCase(document4.mime_type)) {
                        document = document4;
                        break;
                    }
                }
            } else {
                document = n1.document;
            }
            j = document != null ? 0L : document.id;
            if (this.a0 == j) {
                this.a0 = j;
                this.e0 = null;
                if (document == null) {
                    this.g0 = null;
                    this.f0 = null;
                    b(-1);
                    this.e0 = null;
                    return;
                }
                xf4.H(db7Var.K1);
                File K = xf4.K(document);
                if (K == null || !K.exists()) {
                    this.g0 = xf4.s(null, document);
                    this.f0 = document;
                    b(db7Var.K1);
                    xf4.H(db7Var.K1).Z(document, db7Var, 2, 0);
                    return;
                }
                this.g0 = null;
                this.f0 = null;
                b(-1);
                d(K);
                return;
            }
            return;
        }
        document = null;
        if (document != null) {
        }
        if (this.a0 == j) {
        }
    }

    public final void d(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            ArrayList arrayList = new ArrayList();
            long j = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                String readLine = randomAccessFile.readLine();
                if (readLine == null) {
                    Collections.sort(arrayList, Comparator$-CC.comparingDouble(new wx7((byte) 6)));
                    this.b0 = j;
                    this.c0 = i;
                    this.d0 = i2;
                    this.e0 = arrayList;
                    return;
                }
                if (readLine.startsWith("file=mtproto:")) {
                    j = Long.parseLong(readLine.substring(13));
                } else if (readLine.startsWith("frame_width=")) {
                    i = Integer.parseInt(readLine.substring(12));
                } else if (readLine.startsWith("frame_height=")) {
                    i2 = Integer.parseInt(readLine.substring(13));
                } else {
                    String[] split = readLine.split(",");
                    if (split.length == 3) {
                        arrayList.add(new pqc(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Double.parseDouble(split[0])));
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
            this.e0 = null;
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.a2) {
            if (i == uv7.b2 && ((String) objArr[0]).equals(this.g0)) {
                this.g0 = null;
                this.f0 = null;
                b(-1);
                return;
            }
            return;
        }
        if (((String) objArr[0]).equals(this.g0)) {
            xf4.H(i2);
            File K = xf4.K(this.f0);
            if (K != null && K.exists()) {
                d(K);
            }
            this.g0 = null;
            this.f0 = null;
            b(-1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Runnable, oqc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(db7 db7Var, final float f, int i) {
        boolean z;
        TLRPC.Document document;
        this.O = null;
        if (this.e0 != null) {
            long j = this.b0;
            TLRPC.MessageMedia n1 = db7.n1(db7Var);
            if (n1 != null) {
                document = n1.document;
                if (document == null || document.id != j) {
                    ArrayList<TLRPC.Document> arrayList = n1.alt_documents;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.Document document2 = arrayList.get(i2);
                        i2++;
                        TLRPC.Document document3 = document2;
                        if (document3.id == j) {
                            document = document3;
                            break;
                        }
                    }
                }
                if (document == null) {
                    this.P = (this.c * f) / 1000.0d;
                    this.R.d0(vt5.b(document), null, null, null, db7Var, 0);
                    z = true;
                    this.Q = z;
                    if (i != 0) {
                        this.r = i;
                        int i3 = ((int) (i * f)) / 5;
                        if (this.n == i3) {
                            return;
                        } else {
                            this.n = i3;
                        }
                    }
                    final long j2 = (long) (this.c * f);
                    this.E = bm.h0((int) (j2 / 1000), false, false);
                    this.F = (int) Math.ceil(this.G.measureText(r2));
                    invalidate();
                    if (this.f != null) {
                        Utilities.e.a(this.f);
                    }
                    if (z) {
                        fn fnVar = this.b;
                        if (fnVar != null) {
                            AnimatedFileDrawableStream animatedFileDrawableStream = fnVar.v0;
                            if (animatedFileDrawableStream != null) {
                                animatedFileDrawableStream.b(true);
                            }
                            if (fnVar.e0 != null) {
                                fnVar.e0.e();
                            }
                        }
                        tr3 tr3Var = Utilities.e;
                        ?? r3 = new Runnable() { // from class: oqc
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4;
                                qqc qqcVar = qqc.this;
                                RectF rectF = qqcVar.I;
                                if (qqcVar.b == null) {
                                    qqcVar.h = f;
                                    return;
                                }
                                int max = Math.max(uv7.d3, bm.M(100.0f));
                                Bitmap q = qqcVar.b.q(j2, false);
                                if (q != null) {
                                    int width = q.getWidth();
                                    int height = q.getHeight();
                                    if (width > height) {
                                        i4 = (int) (height / (width / max));
                                    } else {
                                        int i5 = (int) (width / (height / max));
                                        i4 = max;
                                        max = i5;
                                    }
                                    try {
                                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                        Bitmap a = zd1.a(max, i4);
                                        rectF.set(0.0f, 0.0f, max, i4);
                                        Canvas canvas = new Canvas(a);
                                        canvas.drawBitmap(q, (Rect) null, rectF, qqcVar.J);
                                        canvas.setBitmap(null);
                                        q = a;
                                    } catch (Throwable unused) {
                                        q = null;
                                    }
                                }
                                bm.f3(new hlc(qqcVar, q, (byte) 21));
                            }
                        };
                        this.f = r3;
                        tr3Var.b(r3);
                        return;
                    }
                    return;
                }
                this.R.g0(null);
            }
            document = null;
            if (document == null) {
            }
        } else {
            this.R.g0(null);
        }
        z = false;
        this.Q = z;
        if (i != 0) {
        }
        final long j22 = (long) (this.c * f);
        this.E = bm.h0((int) (j22 / 1000), false, false);
        this.F = (int) Math.ceil(this.G.measureText(r2));
        invalidate();
        if (this.f != null) {
        }
        if (z) {
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.w;
        if (bitmap != null) {
            bitmap.recycle();
            this.w = null;
        }
        boolean z = this.Q;
        TextPaint textPaint = this.G;
        Drawable drawable = this.y;
        if (z) {
            canvas.save();
            this.W.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.W.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.W);
            canvas.scale(getWidth() / this.U, getHeight() / this.V);
            canvas.translate(-this.S, -this.T);
            ImageReceiver imageReceiver = this.R;
            imageReceiver.i0(0.0f, 0.0f, imageReceiver.q(), imageReceiver.o());
            imageReceiver.h(canvas, null);
            canvas.restore();
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            drawable.draw(canvas);
            canvas.drawText(this.E, (getMeasuredWidth() - this.F) / 2.0f, getMeasuredHeight() - bm.M(9.0f), textPaint);
            return;
        }
        if (this.x == null || this.H == null) {
            return;
        }
        Matrix matrix = this.M;
        matrix.reset();
        float measuredWidth = getMeasuredWidth() / this.x.getWidth();
        matrix.preScale(measuredWidth, measuredWidth);
        this.H.setLocalMatrix(matrix);
        float measuredWidth2 = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF2 = this.L;
        rectF2.set(0.0f, 0.0f, measuredWidth2, measuredHeight);
        canvas.drawRoundRect(rectF2, bm.M(6.0f), bm.M(6.0f), this.K);
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
        canvas.drawText(this.E, (getMeasuredWidth() - this.F) / 2.0f, getMeasuredHeight() - bm.M(9.0f), textPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotY(getMeasuredHeight());
    }
}
