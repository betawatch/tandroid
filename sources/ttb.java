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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ttb extends BitmapDrawable {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ttb(File file, rq3 rq3Var) {
        super(r9);
        int i;
        int i2;
        int i3;
        BitmapDrawable bitmapDrawable;
        int i4;
        s57[] s57VarArr;
        lj7 lj7Var;
        int i5;
        Bitmap bitmap;
        int i6;
        int i7;
        float f;
        Bitmap decodeFile;
        int i8;
        int i9;
        Paint paint = new Paint();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap a = nd1.a(560, 678);
        Canvas canvas = new Canvas(a);
        SparseIntArray R0 = brb.R0(null, rq3Var.c.d, null);
        SparseIntArray clone = R0.clone();
        rq3Var.d.d(R0, clone);
        int G0 = brb.G0(clone, brb.s8);
        int G02 = brb.G0(clone, brb.v8);
        int G03 = brb.G0(clone, brb.Je);
        int G04 = brb.G0(clone, brb.Oe);
        int G05 = brb.G0(clone, brb.ra);
        int G06 = brb.G0(clone, brb.rb);
        int i10 = clone.get(brb.Ee);
        int i11 = clone.get(brb.Fe);
        int i12 = clone.get(brb.Ge);
        int i13 = clone.get(brb.He);
        int i14 = clone.get(brb.Ie);
        Drawable mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
        brb.A1(G02, mutate);
        Drawable mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        brb.A1(G02, mutate2);
        Drawable mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        brb.A1(G04, mutate3);
        Drawable mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        brb.A1(G04, mutate4);
        int i15 = 2;
        s57[] s57VarArr2 = new s57[2];
        int i16 = 0;
        while (true) {
            byte b = 1;
            i = i15;
            if (i16 >= i15) {
                break;
            }
            int i17 = G05;
            nqb nqbVar = new nqb(i16 == 1, clone, b);
            s57VarArr2[i16] = nqbVar;
            brb.A1(i16 == 1 ? G06 : i17, nqbVar);
            i16++;
            G05 = i17;
            i15 = i;
        }
        if (i12 != 0) {
            lj7Var = new lj7(i10, i11, i12, i13, true, false);
            i2 = i10;
            i3 = i11;
            i4 = 120;
            s57VarArr = s57VarArr2;
            bitmapDrawable = null;
            i5 = i10;
        } else {
            i2 = i10;
            i3 = i11;
            int width = a.getWidth();
            int height = a.getHeight() - op7.E1;
            GradientDrawable.Orientation c = ye0.c(i14);
            i4 = 120;
            Resources resources = a.b.getResources();
            Rect d = ye0.d(c, width, height);
            s57VarArr = s57VarArr2;
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Utilities.drawDitheredGradient(createBitmap, new int[]{i2, i3}, d.left, d.top, d.right, d.bottom);
            bitmapDrawable = new BitmapDrawable(resources, createBitmap);
            lj7Var = null;
            i5 = createBitmap;
        }
        int U0 = hm.U0(hm.w0(i2, i3), false);
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(0, i4, a.getWidth(), a.getHeight() - 120);
            bitmapDrawable.draw(canvas);
        }
        if (file != null) {
            if ("application/x-tgwallpattern".equals(rq3Var.mime_type)) {
                double[] dArr = hjb.a;
                Bitmap bitmap2 = null;
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                            ejb ejbVar = new ejb(560, 678, null, false, 1.0f, 1);
                            i5 = 1143570432;
                            i9 = 1143570432;
                            try {
                                ejbVar.F = true;
                                xMLReader.setContentHandler(ejbVar);
                                xMLReader.parse(new InputSource(fileInputStream));
                                Bitmap bitmap3 = ejbVar.b;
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
                            i5 = 1143570432;
                        }
                    } catch (Exception e) {
                        e = e;
                        i5 = 1143570432;
                        fd4.g(e, true);
                        i9 = i5;
                        decodeFile = bitmap2;
                        f = 560.0f;
                        i7 = i9;
                        if (decodeFile != null) {
                        }
                        bitmap = decodeFile;
                        if (bitmap == null) {
                        }
                        i6 = 0;
                        paint.setColor(G0);
                        canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
                        if (mutate != null) {
                        }
                        if (mutate2 != null) {
                        }
                        s57VarArr[1].setBounds(op7.q2, op7.s3, a.getWidth() - 20, op7.e5);
                        s57VarArr[1].o(i6, 560, 522);
                        s57VarArr[1].draw(canvas);
                        s57VarArr[1].setBounds(op7.q2, 430, a.getWidth() - 20, 522);
                        s57VarArr[1].o(430, 560, 522);
                        s57VarArr[1].draw(canvas);
                        s57VarArr[i6].setBounds(20, op7.t5, 399, 415);
                        s57VarArr[i6].o(op7.t5, 560, 522);
                        s57VarArr[i6].draw(canvas);
                        paint.setColor(G03);
                        canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
                        if (mutate3 != null) {
                        }
                        if (mutate4 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    fd4.g(e, true);
                    i9 = i5;
                    decodeFile = bitmap2;
                    f = 560.0f;
                    i7 = i9;
                    if (decodeFile != null) {
                    }
                    bitmap = decodeFile;
                    if (bitmap == null) {
                    }
                    i6 = 0;
                    paint.setColor(G0);
                    canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
                    if (mutate != null) {
                    }
                    if (mutate2 != null) {
                    }
                    s57VarArr[1].setBounds(op7.q2, op7.s3, a.getWidth() - 20, op7.e5);
                    s57VarArr[1].o(i6, 560, 522);
                    s57VarArr[1].draw(canvas);
                    s57VarArr[1].setBounds(op7.q2, 430, a.getWidth() - 20, 522);
                    s57VarArr[1].o(430, 560, 522);
                    s57VarArr[1].draw(canvas);
                    s57VarArr[i6].setBounds(20, op7.t5, 399, 415);
                    s57VarArr[i6].o(op7.t5, 560, 522);
                    s57VarArr[i6].draw(canvas);
                    paint.setColor(G03);
                    canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
                    if (mutate3 != null) {
                    }
                    if (mutate4 != null) {
                    }
                }
                decodeFile = bitmap2;
                f = 560.0f;
                i7 = i9;
            } else {
                i7 = 1143570432;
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
                    int i18 = 1;
                    while (true) {
                        i8 = i18 << 1;
                        if ((i18 << 2) >= min) {
                            break;
                        } else {
                            i18 = i8;
                        }
                    }
                    options.inSampleSize = i8;
                }
                decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            }
            if (decodeFile != null) {
                if (lj7Var != null) {
                    lj7Var.r((int) (rq3Var.d.p * 100.0f), decodeFile);
                    lj7Var.setBounds(0, op7.E1, a.getWidth(), a.getHeight() - op7.E1);
                    lj7Var.draw(canvas);
                } else {
                    Paint paint2 = new Paint(i);
                    if (rq3Var.d.p >= 0.0f) {
                        paint2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                    }
                    paint2.setAlpha(op7.d4);
                    float max = Math.max(f / decodeFile.getWidth(), i7 / decodeFile.getHeight());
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
        if (bitmap == null || lj7Var == null) {
            i6 = 0;
        } else {
            i6 = 0;
            lj7Var.setBounds(0, op7.E1, a.getWidth(), a.getHeight() - op7.E1);
            lj7Var.draw(canvas);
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
        s57VarArr[1].setBounds(op7.q2, op7.s3, a.getWidth() - 20, op7.e5);
        s57VarArr[1].o(i6, 560, 522);
        s57VarArr[1].draw(canvas);
        s57VarArr[1].setBounds(op7.q2, 430, a.getWidth() - 20, 522);
        s57VarArr[1].o(430, 560, 522);
        s57VarArr[1].draw(canvas);
        s57VarArr[i6].setBounds(20, op7.t5, 399, 415);
        s57VarArr[i6].o(op7.t5, 560, 522);
        s57VarArr[i6].draw(canvas);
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
