// default package

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import java.io.File;
import java.io.FileInputStream;
import javax.xml.parsers.SAXParserFactory;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nwb extends BitmapDrawable {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nwb(File file, lr3 lr3Var) {
        super(r9);
        int i;
        int i2;
        int i3;
        BitmapDrawable bitmapDrawable;
        int i4;
        r77[] r77VarArr;
        ml7 ml7Var;
        Bitmap bitmap;
        int i5;
        float f;
        Bitmap decodeFile;
        int i6;
        Paint paint = new Paint();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap a = ld1.a(560, 678);
        Canvas canvas = new Canvas(a);
        SparseIntArray R0 = wtb.R0(null, lr3Var.c.d, null);
        SparseIntArray clone = R0.clone();
        lr3Var.d.d(R0, clone);
        int G0 = wtb.G0(clone, wtb.s8);
        int G02 = wtb.G0(clone, wtb.v8);
        int G03 = wtb.G0(clone, wtb.Je);
        int G04 = wtb.G0(clone, wtb.Oe);
        int G05 = wtb.G0(clone, wtb.ra);
        int G06 = wtb.G0(clone, wtb.rb);
        int i7 = clone.get(wtb.Ee);
        int i8 = clone.get(wtb.Fe);
        int i9 = clone.get(wtb.Ge);
        int i10 = clone.get(wtb.He);
        int i11 = clone.get(wtb.Ie);
        Drawable mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
        wtb.A1(G02, mutate);
        Drawable mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        wtb.A1(G02, mutate2);
        Drawable mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        wtb.A1(G04, mutate3);
        Drawable mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        wtb.A1(G04, mutate4);
        int i12 = 2;
        r77[] r77VarArr2 = new r77[2];
        int i13 = 0;
        while (true) {
            byte b = 1;
            i = i12;
            if (i13 >= i12) {
                break;
            }
            int i14 = G05;
            jtb jtbVar = new jtb(i13 == 1, clone, b);
            r77VarArr2[i13] = jtbVar;
            wtb.A1(i13 == 1 ? G06 : i14, jtbVar);
            i13++;
            G05 = i14;
            i12 = i;
        }
        if (i9 != 0) {
            ml7Var = new ml7(false, i7, i8, i9, i10);
            i2 = i7;
            i3 = i8;
            i4 = 120;
            r77VarArr = r77VarArr2;
            bitmapDrawable = null;
        } else {
            i2 = i7;
            i3 = i8;
            int width = a.getWidth();
            int height = a.getHeight() - ds7.E1;
            GradientDrawable.Orientation c = ve0.c(i11);
            i4 = 120;
            Resources resources = a.b.getResources();
            Rect d = ve0.d(c, width, height);
            r77VarArr = r77VarArr2;
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Utilities.drawDitheredGradient(createBitmap, new int[]{i2, i3}, d.left, d.top, d.right, d.bottom);
            bitmapDrawable = new BitmapDrawable(resources, createBitmap);
            ml7Var = null;
        }
        int V0 = ol.V0(ol.x0(i2, i3), false);
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(0, i4, a.getWidth(), a.getHeight() - 120);
            bitmapDrawable.draw(canvas);
        }
        if (file != null) {
            if ("application/x-tgwallpattern".equals(lr3Var.mime_type)) {
                double[] dArr = cmb.a;
                Bitmap bitmap2 = null;
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                            zlb zlbVar = new zlb(560, 678, null, false, 1.0f, 1);
                            i9 = 1143570432;
                            try {
                                zlbVar.F = true;
                                xMLReader.setContentHandler(zlbVar);
                                xMLReader.parse(new InputSource(fileInputStream));
                                Bitmap bitmap3 = zlbVar.b;
                                fileInputStream.close();
                                bitmap2 = bitmap3;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    fileInputStream.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i9 = 1143570432;
                        }
                    } catch (Exception e) {
                        e = e;
                        i9 = 1143570432;
                        ue4.g(e, true);
                        decodeFile = bitmap2;
                        f = 560.0f;
                        if (decodeFile != null) {
                        }
                        bitmap = decodeFile;
                        if (bitmap == null) {
                        }
                        i5 = 0;
                        paint.setColor(G0);
                        canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
                        if (mutate != null) {
                        }
                        if (mutate2 != null) {
                        }
                        r77VarArr[1].setBounds(ds7.q2, ds7.s3, a.getWidth() - 20, ds7.e5);
                        r77VarArr[1].o(i5, 560, 522);
                        r77VarArr[1].draw(canvas);
                        r77VarArr[1].setBounds(ds7.q2, 430, a.getWidth() - 20, 522);
                        r77VarArr[1].o(430, 560, 522);
                        r77VarArr[1].draw(canvas);
                        r77VarArr[i5].setBounds(20, ds7.t5, 399, 415);
                        r77VarArr[i5].o(ds7.t5, 560, 522);
                        r77VarArr[i5].draw(canvas);
                        paint.setColor(G03);
                        canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
                        if (mutate3 != null) {
                        }
                        if (mutate4 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    ue4.g(e, true);
                    decodeFile = bitmap2;
                    f = 560.0f;
                    if (decodeFile != null) {
                    }
                    bitmap = decodeFile;
                    if (bitmap == null) {
                    }
                    i5 = 0;
                    paint.setColor(G0);
                    canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
                    if (mutate != null) {
                    }
                    if (mutate2 != null) {
                    }
                    r77VarArr[1].setBounds(ds7.q2, ds7.s3, a.getWidth() - 20, ds7.e5);
                    r77VarArr[1].o(i5, 560, 522);
                    r77VarArr[1].draw(canvas);
                    r77VarArr[1].setBounds(ds7.q2, 430, a.getWidth() - 20, 522);
                    r77VarArr[1].o(430, 560, 522);
                    r77VarArr[1].draw(canvas);
                    r77VarArr[i5].setBounds(20, ds7.t5, 399, 415);
                    r77VarArr[i5].o(ds7.t5, 560, 522);
                    r77VarArr[i5].draw(canvas);
                    paint.setColor(G03);
                    canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
                    if (mutate3 != null) {
                    }
                    if (mutate4 != null) {
                    }
                }
                decodeFile = bitmap2;
                f = 560.0f;
            } else {
                i9 = 1143570432;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                float f2 = options.outWidth;
                float f3 = options.outHeight;
                f = 560.0f;
                float min = Math.min(f2 / 560.0f, f3 / 678.0f);
                min = min < 1.2f ? 1.0f : min;
                options.inJustDecodeBounds = false;
                if (min <= 1.0f || (f2 <= 560.0f && f3 <= 678.0f)) {
                    options.inSampleSize = (int) min;
                } else {
                    int i15 = 1;
                    while (true) {
                        i6 = i15 << 1;
                        if ((i15 << 2) >= min) {
                            break;
                        } else {
                            i15 = i6;
                        }
                    }
                    options.inSampleSize = i6;
                }
                decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            }
            if (decodeFile != null) {
                if (ml7Var != null) {
                    ml7Var.u((int) (lr3Var.d.p * 100.0f), decodeFile);
                    ml7Var.setBounds(0, ds7.E1, a.getWidth(), a.getHeight() - ds7.E1);
                    ml7Var.draw(canvas);
                } else {
                    Paint paint2 = new Paint(i);
                    if (lr3Var.d.p >= 0.0f) {
                        paint2.setColorFilter(new PorterDuffColorFilter(V0, PorterDuff.Mode.SRC_IN));
                    }
                    paint2.setAlpha(ds7.d4);
                    float max = Math.max(f / decodeFile.getWidth(), i9 / decodeFile.getHeight());
                    int width2 = (int) (decodeFile.getWidth() * max);
                    canvas.save();
                    canvas.translate((560 - width2) / 2, (678 - ((int) (decodeFile.getHeight() * max))) / 2);
                    canvas.scale(max, max);
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint2);
                    canvas.restore();
                }
            }
            bitmap = decodeFile;
        } else {
            bitmap = null;
        }
        if (bitmap == null || ml7Var == null) {
            i5 = 0;
        } else {
            i5 = 0;
            ml7Var.setBounds(0, ds7.E1, a.getWidth(), a.getHeight() - ds7.E1);
            ml7Var.draw(canvas);
        }
        paint.setColor(G0);
        canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
        if (mutate != null) {
            int intrinsicHeight = (120 - mutate.getIntrinsicHeight()) / 2;
            mutate.setBounds(13, intrinsicHeight, mutate.getIntrinsicWidth() + 13, mutate.getIntrinsicHeight() + intrinsicHeight);
            mutate.draw(canvas);
        }
        if (mutate2 != null) {
            int width3 = (a.getWidth() - mutate2.getIntrinsicWidth()) - 10;
            int intrinsicHeight2 = (120 - mutate2.getIntrinsicHeight()) / 2;
            mutate2.setBounds(width3, intrinsicHeight2, mutate2.getIntrinsicWidth() + width3, mutate2.getIntrinsicHeight() + intrinsicHeight2);
            mutate2.draw(canvas);
        }
        r77VarArr[1].setBounds(ds7.q2, ds7.s3, a.getWidth() - 20, ds7.e5);
        r77VarArr[1].o(i5, 560, 522);
        r77VarArr[1].draw(canvas);
        r77VarArr[1].setBounds(ds7.q2, 430, a.getWidth() - 20, 522);
        r77VarArr[1].o(430, 560, 522);
        r77VarArr[1].draw(canvas);
        r77VarArr[i5].setBounds(20, ds7.t5, 399, 415);
        r77VarArr[i5].o(ds7.t5, 560, 522);
        r77VarArr[i5].draw(canvas);
        paint.setColor(G03);
        canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
        if (mutate3 != null) {
            int intrinsicHeight3 = ((120 - mutate3.getIntrinsicHeight()) / 2) + (a.getHeight() - 120);
            mutate3.setBounds(22, intrinsicHeight3, mutate3.getIntrinsicWidth() + 22, mutate3.getIntrinsicHeight() + intrinsicHeight3);
            mutate3.draw(canvas);
        }
        if (mutate4 != null) {
            int width4 = (a.getWidth() - mutate4.getIntrinsicWidth()) - 22;
            int intrinsicHeight4 = ((120 - mutate4.getIntrinsicHeight()) / 2) + (a.getHeight() - 120);
            mutate4.setBounds(width4, intrinsicHeight4, mutate4.getIntrinsicWidth() + width4, mutate4.getIntrinsicHeight() + intrinsicHeight4);
            mutate4.draw(canvas);
        }
    }
}
