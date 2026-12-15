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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g4b extends cs2 {
    public io E;
    public final float F;
    public s03 G;
    public int H;
    public int I;
    public final Paint J;
    public int K;
    public byte L;
    private final Path c;
    public final RectF d;
    public final v9b e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final om r;
    public RadialGradient s;
    public final Matrix w;
    public final vub x;
    public final vub y;

    /* JADX WARN: Multi-variable type inference failed */
    public g4b(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        float f2;
        int i2;
        float f3;
        int i3;
        PointF pointF;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.J = new Paint(1);
        this.K = bm.M(16.0f);
        this.L = (byte) 0;
        this.h = view;
        this.F = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        om omVar = new om(bm.M(i > 180 ? 24.0f : 18.0f), view, false);
        this.r = omVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f4 = i;
            k9b.f1(imageReceiver, starGift.sticker, (int) (0.75f * f4));
            String str = starGift.title;
            vub vubVar = new vub(str == null ? "Gift" : str, 16.0f, bm.o());
            this.x = vubVar;
            vubVar.m(-1);
            float f5 = i - 30;
            vubVar.o(bm.M(f5));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            vubVar.a();
            vubVar.l(1);
            vub vubVar2 = new vub(starGift.sold_out ? ii6.M0(2131749904, null) : ii6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]), 13.0f, null);
            this.y = vubVar2;
            vubVar2.o(bm.M(f5));
            vubVar2.a();
            vubVar2.l(1);
            v9b v9bVar = new v9b(1, 40);
            this.e = v9bVar;
            float f6 = 0.45f * f4;
            v9bVar.f(-bm.M(f6), -bm.M(f6), bm.M(f6), bm.M(f4 * 0.25f));
            float M = bm.M(30.0f);
            RectF rectF = v9bVar.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            qed qedVar = Utilities.c;
            PointF pointF2 = new PointF(bm.X1(qedVar.nextFloat(), 0, width), bm.X1(qedVar.nextFloat(), 0, height));
            float floor = (float) Math.floor(M / 1.4142135623730951d);
            int i4 = 0;
            int ceil = (int) Math.ceil(width / floor);
            int i5 = ceil + 1;
            int ceil2 = (int) Math.ceil(height / floor);
            int i6 = ceil2 + 1;
            PointF[][] pointFArr = (PointF[][]) Array.newInstance((Class<?>) PointF.class, i5, i6);
            for (int i7 = 0; i7 < i5; i7++) {
                for (int i8 = 0; i8 < i6; i8++) {
                    pointFArr[i7][i8] = null;
                }
            }
            pointFArr[(int) Math.floor(pointF2.x / floor)][(int) Math.floor(pointF2.y / floor)] = pointF2;
            arrayList.add(pointF2);
            arrayList2.add(pointF2);
            while (!arrayList2.isEmpty()) {
                int nextInt = arrayList2.size() > 1 ? Utilities.c.nextInt(arrayList2.size() - 1) : i4;
                PointF pointF3 = (PointF) arrayList2.get(nextInt);
                int i9 = i4;
                while (true) {
                    if (i9 >= 15) {
                        f2 = M;
                        i2 = ceil;
                        f3 = floor;
                        arrayList2.remove(nextInt);
                        break;
                    }
                    f3 = floor;
                    int i10 = i9;
                    double X1 = bm.X1(r10.nextFloat(), 1, 2) * M;
                    double X12 = bm.X1(Utilities.c.nextFloat(), i4, 360);
                    PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(X12)) * X1) + pointF3.x), (float) ((Math.sin(Math.toRadians(X12)) * X1) + pointF3.y));
                    int M2 = bm.M(15.0f) / 2;
                    float f7 = pointF4.x;
                    float f8 = M2;
                    if (f7 >= f8 && f7 < width - M2) {
                        float f9 = pointF4.y;
                        if (f9 >= f8 && f9 < height - M2) {
                            int floor2 = (int) Math.floor(f7 / f3);
                            int floor3 = (int) Math.floor(pointF4.y / f3);
                            int min = Math.min(floor2 + 1, ceil);
                            f2 = M;
                            int max = Math.max(floor3 - 1, 0);
                            int min2 = Math.min(floor3 + 1, ceil2);
                            for (int max2 = Math.max(floor2 - 1, 0); max2 <= min; max2++) {
                                int i11 = max;
                                while (i11 <= min2) {
                                    int i12 = min;
                                    PointF pointF5 = pointFArr[max2][i11];
                                    int i13 = max;
                                    if (pointF5 != null) {
                                        i3 = ceil;
                                        pointF = pointF3;
                                        if (n4f.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f2) {
                                            break;
                                        }
                                    } else {
                                        i3 = ceil;
                                        pointF = pointF3;
                                    }
                                    i11++;
                                    max = i13;
                                    min = i12;
                                    ceil = i3;
                                    pointF3 = pointF;
                                }
                            }
                            i2 = ceil;
                            arrayList.add(pointF4);
                            pointFArr[(int) Math.floor(pointF4.x / f3)][(int) Math.floor(pointF4.y / f3)] = pointF4;
                            arrayList2.add(pointF4);
                            break;
                        }
                    }
                    f2 = M;
                    i3 = ceil;
                    pointF = pointF3;
                    i9 = i10 + 1;
                    floor = f3;
                    M = f2;
                    ceil = i3;
                    pointF3 = pointF;
                    i4 = 0;
                }
                floor = f3;
                M = f2;
                ceil = i2;
                i4 = 0;
            }
            int size = arrayList.size();
            ArrayList arrayList3 = v9bVar.b;
            int size2 = size - arrayList3.size();
            for (int i14 = 0; i14 < size2; i14++) {
                arrayList3.add(new u9b(v9bVar));
            }
            int size3 = arrayList.size();
            v9bVar.j = size3;
            if (v9bVar.l != null) {
                lcc lccVar = new lcc(size3);
                v9bVar.l = lccVar;
                Bitmap bitmap = v9bVar.d;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i15 = 0;
                while (i15 < lccVar.b) {
                    int i16 = i15;
                    lcc.d((float[]) lccVar.d, i16, 0.0f, 0.0f, width2, height2);
                    i15 = i16 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i17 = 0; i17 < v9bVar.j; i17++) {
                u9b u9bVar = (u9b) arrayList3.get(i17);
                PointF pointF6 = (PointF) arrayList.get(i17);
                v9bVar.c(u9bVar, currentTimeMillis, true);
                u9bVar.a = pointF6.x + rectF.left;
                u9bVar.b = pointF6.y + rectF.top;
                u9bVar.h = bm.U1(0.4f, 1.0f, Utilities.c.nextFloat());
                u9bVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) e7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                omVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, bm.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                omVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                k9b.f1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
            }
        }
        ((Paint) this.b).setShader(this.s);
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    @Override // cs2
    public final void a() {
        this.r.a();
        this.n.I();
        if (this.G != null) {
            int currentTime = ConnectionsManager.getInstance(glc.t0).getCurrentTime();
            int i = this.I;
            if (currentTime >= i) {
                i = this.H;
            }
            this.G.a(i - currentTime);
        }
    }

    @Override // cs2
    public final void b() {
        this.r.b();
        this.n.K();
        s03 s03Var = this.G;
        if (s03Var != null) {
            s03Var.b();
        }
    }

    public final void c(int i) {
        vub vubVar = this.y;
        if (vubVar != null) {
            vubVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        this.I = i;
        this.H = i2;
        if (this.G == null) {
            this.G = new s03(new npa(this, (byte) 5));
        }
        this.G.a(ConnectionsManager.getInstance(glc.t0).getCurrentTime() < i ? i - r0 : i2 - r0);
        if (this.E == null) {
            io ioVar = new io(false, false, false);
            this.E = ioVar;
            ioVar.u(-1);
            this.E.w(bm.M(12.0f));
            this.E.setCallback(new ko(this, (byte) 11));
        }
        f();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        vub vubVar;
        Paint paint = (Paint) this.b;
        Rect bounds = getBounds();
        RectF rectF = this.d;
        rectF.set(bounds);
        canvas.save();
        this.c.rewind();
        Path path = this.c;
        float f = this.K;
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
        p0b.a(canvas, this.L, this.r, rectF.width(), rectF.height(), 1.0f, this.F);
        v9b v9bVar = this.e;
        if (v9bVar != null) {
            v9bVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        vub vubVar2 = this.x;
        ImageReceiver imageReceiver = this.n;
        if (vubVar2 == null || (vubVar = this.y) == null) {
            float min = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min / 2.0f;
            imageReceiver.i0(rectF.centerX() - f2, rectF.centerY() - f2, min, min);
            imageReceiver.h(canvas, null);
        } else {
            if (this.E != null) {
                Paint paint2 = this.J;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + bm.M(6.0f), bm.M(6.0f) + rectF.top, rectF.left + bm.M(20.0f) + Math.max(this.E.c(), bm.M(3.0f)), rectF.top + bm.M(23.0f), bm.M(8.5f), bm.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + bm.M(13.0f), rectF.top + bm.M(14.0f));
                this.E.draw(canvas);
                canvas.restore();
            }
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.i0(rectF.centerX() - (min2 / 2.0f), (rectF.height() * 0.12f) + rectF.top, min2, min2);
            imageReceiver.h(canvas, null);
            vubVar2.e(canvas, rectF.centerX() - (vubVar2.j() / 2.0f), rectF.bottom - bm.M(50.0f));
            vubVar.e(canvas, rectF.centerX() - (vubVar.j() / 2.0f), rectF.bottom - bm.M(30.0f));
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        vub vubVar;
        int currentTime = ConnectionsManager.getInstance(glc.t0).getCurrentTime();
        int i = this.H;
        if (currentTime > i) {
            this.E.t(ii6.M0(2131750317, null), true, true);
        } else {
            int i2 = this.I;
            io ioVar = this.E;
            if (currentTime < i2) {
                ioVar.t(ii6.a0(null, null, 2131750316, bm.h0(i2 - currentTime, true, false)), true, true);
            } else {
                ioVar.t(bm.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime <= this.H || (vubVar = this.y) == null) {
            return;
        }
        vubVar.p(ii6.M0(2131749904, null));
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return bm.M(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return bm.M(this.f);
    }
}
