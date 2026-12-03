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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d0b extends hr2 {
    public tn E;
    public final float F;
    public yz2 G;
    public int H;
    public int I;
    public final Paint J;
    public int K;
    public byte L;
    private final Path c;
    public final RectF d;
    public final p5b e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final bm r;
    public RadialGradient s;
    public final Matrix w;
    public final mqb x;
    public final mqb y;

    /* JADX WARN: Multi-variable type inference failed */
    public d0b(View view, TL_stars.StarGift starGift, int i, float f) {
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
        this.K = ol.M(16.0f);
        this.L = (byte) 0;
        this.h = view;
        this.F = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        bm bmVar = new bm(ol.M(i > 180 ? 24.0f : 18.0f), view, false);
        this.r = bmVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f4 = i;
            e5b.e1(imageReceiver, starGift.sticker, (int) (0.75f * f4));
            String str = starGift.title;
            mqb mqbVar = new mqb(str == null ? "Gift" : str, 16.0f, ol.o());
            this.x = mqbVar;
            mqbVar.m(-1);
            float f5 = i - 30;
            mqbVar.o(ol.M(f5));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            mqbVar.a();
            mqbVar.l(1);
            mqb mqbVar2 = new mqb(starGift.sold_out ? of6.M0(2131749905, null) : of6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]), 13.0f, null);
            this.y = mqbVar2;
            mqbVar2.o(ol.M(f5));
            mqbVar2.a();
            mqbVar2.l(1);
            p5b p5bVar = new p5b(1, 40);
            this.e = p5bVar;
            float f6 = 0.45f * f4;
            p5bVar.f(-ol.M(f6), -ol.M(f6), ol.M(f6), ol.M(f4 * 0.25f));
            float M = ol.M(30.0f);
            RectF rectF = p5bVar.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            gad gadVar = Utilities.c;
            PointF pointF2 = new PointF(ol.V1(gadVar.nextFloat(), 0, width), ol.V1(gadVar.nextFloat(), 0, height));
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
                    double V1 = ol.V1(r10.nextFloat(), 1, 2) * M;
                    double V12 = ol.V1(Utilities.c.nextFloat(), i4, 360);
                    PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(V12)) * V1) + pointF3.x), (float) ((Math.sin(Math.toRadians(V12)) * V1) + pointF3.y));
                    int M2 = ol.M(15.0f) / 2;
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
                                        if (xze.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f2) {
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
            ArrayList arrayList3 = p5bVar.b;
            int size2 = size - arrayList3.size();
            for (int i14 = 0; i14 < size2; i14++) {
                arrayList3.add(new o5b(p5bVar));
            }
            int size3 = arrayList.size();
            p5bVar.j = size3;
            if (p5bVar.l != null) {
                a8c a8cVar = new a8c(size3);
                p5bVar.l = a8cVar;
                Bitmap bitmap = p5bVar.d;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i15 = 0;
                while (i15 < a8cVar.b) {
                    int i16 = i15;
                    a8c.d((float[]) a8cVar.d, i16, 0.0f, 0.0f, width2, height2);
                    i15 = i16 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i17 = 0; i17 < p5bVar.j; i17++) {
                o5b o5bVar = (o5b) arrayList3.get(i17);
                PointF pointF6 = (PointF) arrayList.get(i17);
                p5bVar.c(o5bVar, currentTimeMillis, true);
                o5bVar.a = pointF6.x + rectF.left;
                o5bVar.b = pointF6.y + rectF.top;
                o5bVar.h = ol.S1(0.4f, 1.0f, Utilities.c.nextFloat());
                o5bVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) b3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) b3b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                bmVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, ol.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                bmVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                e5b.e1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
            }
        }
        ((Paint) this.b).setShader(this.s);
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    @Override // hr2
    public final void a() {
        this.r.a();
        this.n.I();
        if (this.G != null) {
            int currentTime = ConnectionsManager.getInstance(xgc.t0).getCurrentTime();
            int i = this.I;
            if (currentTime >= i) {
                i = this.H;
            }
            this.G.a(i - currentTime);
        }
    }

    @Override // hr2
    public final void b() {
        this.r.b();
        this.n.K();
        yz2 yz2Var = this.G;
        if (yz2Var != null) {
            yz2Var.b();
        }
    }

    public final void c(int i) {
        mqb mqbVar = this.y;
        if (mqbVar != null) {
            mqbVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        this.I = i;
        this.H = i2;
        if (this.G == null) {
            this.G = new yz2(new woa(this, (byte) 4));
        }
        this.G.a(ConnectionsManager.getInstance(xgc.t0).getCurrentTime() < i ? i - r0 : i2 - r0);
        if (this.E == null) {
            tn tnVar = new tn(false, false, false);
            this.E = tnVar;
            tnVar.u(-1);
            this.E.w(ol.M(12.0f));
            this.E.setCallback(new vn(this, (byte) 11));
        }
        f();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        mqb mqbVar;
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
        owa.a(canvas, this.L, this.r, rectF.width(), rectF.height(), 1.0f, this.F);
        p5b p5bVar = this.e;
        if (p5bVar != null) {
            p5bVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        mqb mqbVar2 = this.x;
        ImageReceiver imageReceiver = this.n;
        if (mqbVar2 == null || (mqbVar = this.y) == null) {
            float min = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min / 2.0f;
            imageReceiver.i0(rectF.centerX() - f2, rectF.centerY() - f2, min, min);
            imageReceiver.h(canvas, null);
        } else {
            if (this.E != null) {
                Paint paint2 = this.J;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + ol.M(6.0f), ol.M(6.0f) + rectF.top, rectF.left + ol.M(20.0f) + Math.max(this.E.c(), ol.M(3.0f)), rectF.top + ol.M(23.0f), ol.M(8.5f), ol.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + ol.M(13.0f), rectF.top + ol.M(14.0f));
                this.E.draw(canvas);
                canvas.restore();
            }
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.i0(rectF.centerX() - (min2 / 2.0f), (rectF.height() * 0.12f) + rectF.top, min2, min2);
            imageReceiver.h(canvas, null);
            mqbVar2.e(canvas, rectF.centerX() - (mqbVar2.j() / 2.0f), rectF.bottom - ol.M(50.0f));
            mqbVar.e(canvas, rectF.centerX() - (mqbVar.j() / 2.0f), rectF.bottom - ol.M(30.0f));
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ol.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        mqb mqbVar;
        int currentTime = ConnectionsManager.getInstance(xgc.t0).getCurrentTime();
        int i = this.H;
        if (currentTime > i) {
            this.E.t(of6.M0(2131750319, null), true, true);
        } else {
            int i2 = this.I;
            tn tnVar = this.E;
            if (currentTime < i2) {
                tnVar.t(of6.a0(null, null, 2131750318, ol.h0(i2 - currentTime, true, false)), true, true);
            } else {
                tnVar.t(ol.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime <= this.H || (mqbVar = this.y) == null) {
            return;
        }
        mqbVar.p(of6.M0(2131749905, null));
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ol.M(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(this.f);
    }
}
