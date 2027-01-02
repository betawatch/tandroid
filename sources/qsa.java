// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qsa extends cp2 {
    public wo H;
    public final float I;
    public jx2 J;
    public int K;
    public int L;
    public final Paint M;
    public int N;
    public byte O;
    private final Path c;
    public final RectF d;
    public zxa e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final cn r;
    public RadialGradient s;
    public final Matrix w;
    public tre x;
    public tre y;

    /* JADX WARN: Multi-variable type inference failed */
    public qsa(View view, cwc cwcVar, int i, float f) {
        super(view);
        PointF[][] pointFArr;
        float f2;
        int i2;
        float f3;
        int i3;
        int i4;
        PointF pointF;
        int i5;
        int i6;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.M = new Paint(1);
        this.N = pm.M(16.0f);
        this.O = (byte) 0;
        this.h = view;
        this.I = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        cn cnVar = new cn(pm.M(i > 180 ? 24.0f : 18.0f), view, false);
        this.r = cnVar;
        this.f = i;
        if (cwcVar instanceof jxc) {
            float f4 = i;
            oxa.m1(imageReceiver, cwcVar.sticker, (int) (0.75f * f4));
            String str = cwcVar.title;
            tre treVar = new tre(str == null ? "Gift" : str, 16.0f, pm.o());
            this.x = treVar;
            treVar.m(-1);
            float f5 = i - 30;
            this.x.o(pm.M(f5));
            tre treVar2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            treVar2.a();
            this.x.l(1);
            tre treVar3 = new tre(cwcVar.sold_out ? md6.M0(2131749833, null) : md6.G(cwcVar.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]), 13.0f, null);
            this.y = treVar3;
            treVar3.o(pm.M(f5));
            this.y.a();
            this.y.l(1);
            zxa zxaVar = new zxa(1, 40);
            this.e = zxaVar;
            float f6 = 0.45f * f4;
            zxaVar.f(-pm.M(f6), -pm.M(f6), pm.M(f6), pm.M(f4 * 0.25f));
            zxa zxaVar2 = this.e;
            Bitmap bitmap = zxaVar2.d;
            ArrayList arrayList = zxaVar2.b;
            float M = pm.M(30.0f);
            RectF rectF = zxaVar2.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ocg ocgVar = Utilities.c;
            int i7 = 1;
            PointF pointF2 = new PointF(pm.Y1(ocgVar.nextFloat(), 0, width), pm.Y1(ocgVar.nextFloat(), 0, height));
            float floor = (float) Math.floor(M / 1.4142135623730951d);
            int ceil = (int) Math.ceil(width / floor);
            int i8 = ceil + 1;
            int i9 = 0;
            int ceil2 = (int) Math.ceil(height / floor);
            int i10 = ceil2 + 1;
            PointF[][] pointFArr2 = (PointF[][]) Array.newInstance((Class<?>) PointF.class, i8, i10);
            int i11 = 0;
            while (true) {
                pointFArr = pointFArr2;
                if (i11 >= i8) {
                    break;
                }
                for (int i12 = 0; i12 < i10; i12++) {
                    pointFArr[i11][i12] = null;
                }
                i11++;
                pointFArr2 = pointFArr;
            }
            float f7 = M;
            pointFArr[(int) Math.floor(pointF2.x / floor)][(int) Math.floor(pointF2.y / floor)] = pointF2;
            arrayList2.add(pointF2);
            arrayList3.add(pointF2);
            while (!arrayList3.isEmpty()) {
                int i13 = i7;
                int nextInt = arrayList3.size() > i13 ? Utilities.c.nextInt(arrayList3.size() - i13) : i9;
                PointF pointF3 = (PointF) arrayList3.get(nextInt);
                int i14 = i9;
                while (true) {
                    if (i14 >= 15) {
                        f2 = f7;
                        i2 = ceil2;
                        f3 = floor;
                        i3 = height;
                        arrayList3.remove(nextInt);
                        break;
                    }
                    f2 = f7;
                    int i15 = i14;
                    i3 = height;
                    f3 = floor;
                    double Y1 = pm.Y1(r11.nextFloat(), 1, 2) * f2;
                    double Y12 = pm.Y1(Utilities.c.nextFloat(), i9, 360);
                    PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(Y12)) * Y1) + pointF3.x), (float) ((Math.sin(Math.toRadians(Y12)) * Y1) + pointF3.y));
                    int M2 = pm.M(15.0f) / 2;
                    float f8 = pointF4.x;
                    float f9 = M2;
                    if (f8 >= f9 && f8 < width - M2) {
                        float f10 = pointF4.y;
                        if (f10 >= f9 && f10 < i3 - M2) {
                            int floor2 = (int) Math.floor(f8 / f3);
                            int floor3 = (int) Math.floor(pointF4.y / f3);
                            int min = Math.min(floor2 + 1, ceil);
                            pointF = pointF3;
                            int max = Math.max(floor3 - 1, 0);
                            int min2 = Math.min(floor3 + 1, ceil2);
                            for (int max2 = Math.max(floor2 - 1, 0); max2 <= min; max2++) {
                                int i16 = max;
                                while (i16 <= min2) {
                                    int i17 = min;
                                    PointF pointF5 = pointFArr[max2][i16];
                                    i4 = ceil2;
                                    if (pointF5 != null) {
                                        i5 = max;
                                        i6 = min2;
                                        if (o3i.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f2) {
                                            break;
                                        }
                                    } else {
                                        i5 = max;
                                        i6 = min2;
                                    }
                                    i16++;
                                    ceil2 = i4;
                                    min = i17;
                                    max = i5;
                                    min2 = i6;
                                }
                            }
                            i2 = ceil2;
                            arrayList2.add(pointF4);
                            pointFArr[(int) Math.floor(pointF4.x / f3)][(int) Math.floor(pointF4.y / f3)] = pointF4;
                            arrayList3.add(pointF4);
                            break;
                        }
                    }
                    i4 = ceil2;
                    pointF = pointF3;
                    i14 = i15 + 1;
                    f7 = f2;
                    height = i3;
                    floor = f3;
                    pointF3 = pointF;
                    ceil2 = i4;
                    i9 = 0;
                }
                f7 = f2;
                height = i3;
                floor = f3;
                ceil2 = i2;
                i9 = 0;
                i7 = 1;
            }
            int size = arrayList2.size() - arrayList.size();
            for (int i18 = 0; i18 < size; i18++) {
                arrayList.add(new yxa(zxaVar2));
            }
            int size2 = arrayList2.size();
            zxaVar2.j = size2;
            if (zxaVar2.l != null) {
                hm6 hm6Var = new hm6(size2, (byte) 3);
                zxaVar2.l = hm6Var;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i19 = 0;
                while (i19 < hm6Var.b) {
                    int i20 = i19;
                    hm6.c(0.0f, 0.0f, width2, height2, i20, (float[]) hm6Var.d);
                    i19 = i20 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i21 = 0; i21 < zxaVar2.j; i21++) {
                yxa yxaVar = (yxa) arrayList.get(i21);
                PointF pointF6 = (PointF) arrayList2.get(i21);
                zxaVar2.c(yxaVar, currentTimeMillis, true);
                yxaVar.a = pointF6.x + rectF.left;
                yxaVar.b = pointF6.y + rectF.top;
                yxaVar.h = pm.V1(0.4f, 1.0f, Utilities.c.nextFloat());
                yxaVar.e *= 1.25f;
            }
        } else if (cwcVar != null) {
            qwc qwcVar = (qwc) nva.i(cwcVar.attributes, qwc.class);
            wwc wwcVar = (wwc) nva.i(cwcVar.attributes, wwc.class);
            swc swcVar = (swc) nva.i(cwcVar.attributes, swc.class);
            if (wwcVar != null) {
                cnVar.h(wwcVar.document, false);
            }
            if (qwcVar != null) {
                this.s = new RadialGradient(0.0f, 0.0f, pm.O(i) / 2.0f, new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                cnVar.k(Integer.valueOf(qwcVar.pattern_color | (-16777216)));
            }
            if (swcVar != null) {
                oxa.m1(imageReceiver, swcVar.document, (int) (i * 0.75f));
            }
        }
        ((Paint) this.b).setShader(this.s);
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    @Override // cp2
    public final void a() {
        this.r.a();
        this.n.H();
        if (this.J != null) {
            int currentTime = ConnectionsManager.getInstance(yhf.w0).getCurrentTime();
            int i = this.L;
            if (currentTime >= i) {
                i = this.K;
            }
            this.J.a(i - currentTime);
        }
    }

    @Override // cp2
    public final void b() {
        this.r.b();
        this.n.J();
        jx2 jx2Var = this.J;
        if (jx2Var != null) {
            jx2Var.b();
        }
    }

    public final void c(int i) {
        tre treVar = this.y;
        if (treVar != null) {
            treVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        this.L = i;
        this.K = i2;
        if (this.J == null) {
            this.J = new jx2(new mr9(this, (byte) 17));
        }
        this.J.a(ConnectionsManager.getInstance(yhf.w0).getCurrentTime() < i ? i - r0 : i2 - r0);
        if (this.H == null) {
            wo woVar = new wo(false, false, false);
            this.H = woVar;
            woVar.u(-1);
            this.H.w(pm.M(12.0f));
            this.H.setCallback(new yo(this, (byte) 11));
        }
        g();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = (Paint) this.b;
        Rect bounds = getBounds();
        RectF rectF = this.d;
        rectF.set(bounds);
        canvas.save();
        this.c.rewind();
        Path path = this.c;
        float f = this.N;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.c);
        if (this.s != null) {
            Matrix matrix = this.w;
            matrix.reset();
            matrix.postTranslate(rectF.centerX(), rectF.centerY());
            this.s.setLocalMatrix(matrix);
            paint.setShader(this.s);
        }
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        epa.a(canvas, this.O, this.r, rectF.width(), rectF.height(), 1.0f, this.I);
        zxa zxaVar = this.e;
        if (zxaVar != null) {
            zxaVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        tre treVar = this.x;
        ImageReceiver imageReceiver = this.n;
        if (treVar == null || this.y == null) {
            float min = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min / 2.0f;
            imageReceiver.g0(rectF.centerX() - f2, rectF.centerY() - f2, min, min);
            imageReceiver.g(canvas);
        } else {
            if (this.H != null) {
                Paint paint2 = this.M;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + pm.M(6.0f), pm.M(6.0f) + rectF.top, rectF.left + pm.M(20.0f) + Math.max(this.H.c(), pm.M(3.0f)), rectF.top + pm.M(23.0f), pm.M(8.5f), pm.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + pm.M(13.0f), rectF.top + pm.M(14.0f));
                this.H.draw(canvas);
                canvas.restore();
            }
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.g0(rectF.centerX() - (min2 / 2.0f), (rectF.height() * 0.12f) + rectF.top, min2, min2);
            imageReceiver.g(canvas);
            this.x.e(canvas, rectF.centerX() - (this.x.j() / 2.0f), rectF.bottom - pm.M(50.0f));
            this.y.e(canvas, rectF.centerX() - (this.y.j() / 2.0f), rectF.bottom - pm.M(30.0f));
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        this.x = null;
        this.y = null;
        this.e = null;
    }

    public final void g() {
        tre treVar;
        int currentTime = ConnectionsManager.getInstance(yhf.w0).getCurrentTime();
        int i = this.K;
        if (currentTime > i) {
            this.H.t(md6.M0(2131750246, null), true, true);
        } else {
            int i2 = this.L;
            wo woVar = this.H;
            if (currentTime < i2) {
                woVar.t(md6.a0(null, null, 2131750245, pm.h0(i2 - currentTime, true, false)), true, true);
            } else {
                woVar.t(pm.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime <= this.K || (treVar = this.y) == null) {
            return;
        }
        treVar.p(md6.M0(2131749833, null));
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pm.M(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pm.M(this.f);
    }
}
