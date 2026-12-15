// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fqb extends DefaultHandler {
    public final HashMap E;
    public boolean F;
    public boolean G;
    public StringBuilder H;
    public boolean I;
    public int J;
    public ArrayList K;
    public Canvas a;
    public Bitmap b;
    public final hqb c;
    public final int d;
    public final int e;
    public float f;
    public final Paint h;
    public final RectF n;
    public final RectF r;
    public final Integer s;
    public final float w;
    public final int x;
    public boolean y;

    public fqb(int i, int i2, Integer num, boolean z, float f, int i3) {
        this.f = 1.0f;
        this.h = new Paint(1);
        this.n = new RectF();
        this.r = new RectF();
        this.w = 1.0f;
        this.y = false;
        this.E = new HashMap();
        this.I = false;
        this.J = 0;
        this.w = f;
        this.d = i;
        this.e = i2;
        this.s = num;
        this.x = i3;
        if (z) {
            this.c = new hqb();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(qq4 qq4Var, Integer num, boolean z) {
        Float valueOf;
        Paint paint = this.h;
        Integer num2 = this.s;
        if (num2 != null) {
            paint.setColor(num2.intValue());
        } else {
            paint.setColor((num.intValue() & 16777215) | (-16777216));
        }
        String s = qq4Var.s("opacity");
        Float f = null;
        if (s != null) {
            try {
                valueOf = Float.valueOf(Float.parseFloat(s));
            } catch (NumberFormatException unused) {
            }
            if (valueOf == null) {
                String s2 = qq4Var.s(z ? "fill-opacity" : "stroke-opacity");
                if (s2 != null) {
                    try {
                        f = Float.valueOf(Float.parseFloat(s2));
                    } catch (NumberFormatException unused2) {
                    }
                }
                valueOf = f;
            }
            if (valueOf != null) {
                paint.setAlpha(rv7.d4);
                return;
            } else {
                paint.setAlpha((int) (valueOf.floatValue() * 255.0f));
                return;
            }
        }
        valueOf = null;
        if (valueOf == null) {
        }
        if (valueOf != null) {
        }
    }

    public final boolean b(qq4 qq4Var) {
        if (!"none".equals(qq4Var.s("display"))) {
            String s = qq4Var.s("fill");
            if (s != null && s.startsWith("url(#")) {
                s.substring(5, s.length() - 1);
                return false;
            }
            Integer v = qq4Var.v("fill");
            Paint paint = this.h;
            if (v != null) {
                a(qq4Var, v, true);
                paint.setStyle(Paint.Style.FILL);
                return true;
            }
            if (qq4Var.s("fill") == null && qq4Var.s("stroke") == null) {
                paint.setStyle(Paint.Style.FILL);
                Integer num = this.s;
                if (num != null) {
                    paint.setColor(num.intValue());
                    return true;
                }
                paint.setColor(-16777216);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(qq4 qq4Var) {
        Integer v;
        Float valueOf;
        String s;
        String s2;
        if ("none".equals(qq4Var.s("display")) || (v = qq4Var.v("stroke")) == null) {
            return false;
        }
        a(qq4Var, v, false);
        String s3 = qq4Var.s("stroke-width");
        if (s3 != null) {
            try {
                valueOf = Float.valueOf(Float.parseFloat(s3));
            } catch (NumberFormatException unused) {
            }
            Paint paint = this.h;
            if (valueOf != null) {
                paint.setStrokeWidth(valueOf.floatValue());
            }
            s = qq4Var.s("stroke-linecap");
            if (!"round".equals(s)) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if ("square".equals(s)) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            } else if ("butt".equals(s)) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            }
            s2 = qq4Var.s("stroke-linejoin");
            if (!"miter".equals(s2)) {
                paint.setStrokeJoin(Paint.Join.MITER);
            } else if ("round".equals(s2)) {
                paint.setStrokeJoin(Paint.Join.ROUND);
            } else if ("bevel".equals(s2)) {
                paint.setStrokeJoin(Paint.Join.BEVEL);
            }
            paint.setStyle(Paint.Style.STROKE);
            return true;
        }
        valueOf = null;
        Paint paint2 = this.h;
        if (valueOf != null) {
        }
        s = qq4Var.s("stroke-linecap");
        if (!"round".equals(s)) {
        }
        s2 = qq4Var.s("stroke-linejoin");
        if (!"miter".equals(s2)) {
        }
        paint2.setStyle(Paint.Style.STROKE);
        return true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        StringBuilder sb = this.H;
        if (sb != null) {
            sb.append(cArr, i, i2);
        }
    }

    public final Bitmap d() {
        return this.b;
    }

    public final List e() {
        return this.K;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        int indexOf;
        if (this.I) {
            int i = this.J - 1;
            this.J = i;
            if (i == 0) {
                this.I = false;
            }
            return;
        }
        str2.getClass();
        switch (str2) {
            case "g":
            case "defs":
            case "clipPath":
                this.G = false;
                break;
            case "style":
                StringBuilder sb = this.H;
                if (sb != null) {
                    String[] split = sb.toString().split("\\}");
                    for (int i2 = 0; i2 < split.length; i2++) {
                        String replace = split[i2].trim().replace("\t", "").replace("\n", "");
                        split[i2] = replace;
                        if (replace.length() != 0 && split[i2].charAt(0) == '.' && (indexOf = split[i2].indexOf(123)) >= 0) {
                            this.E.put(split[i2].substring(1, indexOf).trim(), new gqb(split[i2].substring(indexOf + 1)));
                        }
                    }
                    this.H = null;
                    break;
                }
                break;
        }
    }

    public final void f() {
        if (this.y) {
            hqb hqbVar = this.c;
            if (hqbVar == null) {
                this.a.restore();
            } else {
                int[] iArr = hqb.u;
                hqbVar.a.add(null);
            }
        }
    }

    public final void g(Attributes attributes) {
        String k = iqb.k("transform", attributes);
        boolean z = k != null;
        this.y = z;
        if (z) {
            Matrix n = iqb.n(k);
            hqb hqbVar = this.c;
            if (hqbVar != null) {
                int[] iArr = hqb.u;
                hqbVar.a.add(n);
            } else {
                this.a.save();
                this.a.concat(n);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022c  */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        g6d g6dVar;
        wq7 wq7Var;
        String k;
        float min;
        Paint paint;
        char c;
        Float valueOf = Float.valueOf(0.0f);
        if (!"g".equals(str3) || this.I) {
            if (this.I) {
                this.J++;
                if ("rect".equals(str3)) {
                    float f = this.f;
                    try {
                        float parseFloat = Float.parseFloat(attributes.getValue("x"));
                        float parseFloat2 = Float.parseFloat(attributes.getValue("y"));
                        RectF rectF = new RectF(parseFloat, parseFloat2, Float.parseFloat(attributes.getValue("width")) + parseFloat, Float.parseFloat(attributes.getValue("height")) + parseFloat2);
                        Matrix n = iqb.n(attributes.getValue("transform"));
                        n.postScale(f, f);
                        g6dVar = new g6d(rectF, n);
                    } catch (Exception e) {
                        bg4.g(e, true);
                        g6dVar = null;
                    }
                    if (g6dVar != null) {
                        ArrayList arrayList = this.K;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.K = arrayList;
                        }
                        arrayList.add(g6dVar);
                        return;
                    }
                    return;
                }
                return;
            }
        } else if ("GiftPatterns".equals(attributes.getValue("id"))) {
            this.I = true;
            this.J = 1;
        }
        if (!this.G || str2.equals("style")) {
            str2.getClass();
            char c2 = 65535;
            switch (str2.hashCode()) {
                case -1656480802:
                    if (str2.equals("ellipse")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1360216880:
                    if (str2.equals("circle")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -397519558:
                    if (str2.equals("polygon")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case rv7.n1 /* 103 */:
                    if (str2.equals("g")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 114276:
                    if (str2.equals("svg")) {
                        c = 4;
                        c2 = c;
                        break;
                    }
                    break;
                case 3079438:
                    if (str2.equals("defs")) {
                        c = 5;
                        c2 = c;
                        break;
                    }
                    break;
                case 3321844:
                    if (str2.equals("line")) {
                        c = 6;
                        c2 = c;
                        break;
                    }
                    break;
                case 3433509:
                    if (str2.equals("path")) {
                        c = 7;
                        c2 = c;
                        break;
                    }
                    break;
                case 3496420:
                    if (str2.equals("rect")) {
                        c = '\b';
                        c2 = c;
                        break;
                    }
                    break;
                case 109780401:
                    if (str2.equals("style")) {
                        c = '\t';
                        c2 = c;
                        break;
                    }
                    break;
                case 561938880:
                    if (str2.equals("polyline")) {
                        c = '\n';
                        c2 = c;
                        break;
                    }
                    break;
                case 917656469:
                    if (str2.equals("clipPath")) {
                        c = 11;
                        c2 = c;
                        break;
                    }
                    break;
            }
            HashMap hashMap = this.E;
            hqb hqbVar = this.c;
            Paint paint2 = this.h;
            switch (c2) {
                case 0:
                    Float j = iqb.j("cx", attributes);
                    Float j2 = iqb.j("cy", attributes);
                    Float j3 = iqb.j("rx", attributes);
                    Float j4 = iqb.j("ry", attributes);
                    if (j != null && j2 != null && j3 != null && j4 != null) {
                        g(attributes);
                        qq4 qq4Var = new qq4(attributes, hashMap);
                        float floatValue = j.floatValue() - j3.floatValue();
                        float floatValue2 = j2.floatValue() - j4.floatValue();
                        float floatValue3 = j3.floatValue() + j.floatValue();
                        float floatValue4 = j4.floatValue() + j2.floatValue();
                        RectF rectF2 = this.n;
                        rectF2.set(floatValue, floatValue2, floatValue3, floatValue4);
                        if (b(qq4Var)) {
                            if (hqbVar != null) {
                                cqb cqbVar = new cqb(rectF2);
                                int[] iArr = hqb.u;
                                hqbVar.a(cqbVar, paint2);
                            } else {
                                this.a.drawOval(rectF2, paint2);
                            }
                        }
                        if (c(qq4Var)) {
                            if (hqbVar != null) {
                                cqb cqbVar2 = new cqb(rectF2);
                                int[] iArr2 = hqb.u;
                                hqbVar.a(cqbVar2, paint2);
                            } else {
                                this.a.drawOval(rectF2, paint2);
                            }
                        }
                        f();
                        break;
                    }
                    break;
                case 1:
                    Float j5 = iqb.j("cx", attributes);
                    Float j6 = iqb.j("cy", attributes);
                    Float j7 = iqb.j("r", attributes);
                    if (j5 != null && j6 != null && j7 != null) {
                        g(attributes);
                        qq4 qq4Var2 = new qq4(attributes, hashMap);
                        if (b(qq4Var2)) {
                            if (hqbVar != null) {
                                aqb aqbVar = new aqb(j5.floatValue(), j6.floatValue(), j7.floatValue());
                                int[] iArr3 = hqb.u;
                                hqbVar.a(aqbVar, paint2);
                            } else {
                                this.a.drawCircle(j5.floatValue(), j6.floatValue(), j7.floatValue(), paint2);
                            }
                        }
                        if (c(qq4Var2)) {
                            if (hqbVar != null) {
                                aqb aqbVar2 = new aqb(j5.floatValue(), j6.floatValue(), j7.floatValue());
                                int[] iArr4 = hqb.u;
                                hqbVar.a(aqbVar2, paint2);
                            } else {
                                this.a.drawCircle(j5.floatValue(), j6.floatValue(), j7.floatValue(), paint2);
                            }
                        }
                        f();
                        break;
                    }
                    break;
                case 2:
                case '\n':
                    int length = attributes.getLength();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            wq7Var = null;
                        } else if (attributes.getLocalName(i).equals("points")) {
                            wq7Var = iqb.m(attributes.getValue(i));
                        } else {
                            i++;
                        }
                    }
                    if (wq7Var != null) {
                        Path path = new Path();
                        ArrayList arrayList2 = wq7Var.b;
                        if (arrayList2.size() > 1) {
                            g(attributes);
                            qq4 qq4Var3 = new qq4(attributes, hashMap);
                            path.moveTo(((Float) arrayList2.get(0)).floatValue(), ((Float) arrayList2.get(1)).floatValue());
                            for (int i2 = 2; i2 < arrayList2.size(); i2 += 2) {
                                path.lineTo(((Float) arrayList2.get(i2)).floatValue(), ((Float) arrayList2.get(i2 + 1)).floatValue());
                            }
                            if (str2.equals("polygon")) {
                                path.close();
                            }
                            if (b(qq4Var3)) {
                                if (hqbVar != null) {
                                    int[] iArr5 = hqb.u;
                                    hqbVar.a(path, paint2);
                                } else {
                                    this.a.drawPath(path, paint2);
                                }
                            }
                            if (c(qq4Var3)) {
                                if (hqbVar != null) {
                                    int[] iArr6 = hqb.u;
                                    hqbVar.a(path, paint2);
                                } else {
                                    this.a.drawPath(path, paint2);
                                }
                            }
                            f();
                            break;
                        }
                    }
                    break;
                case 3:
                    if ("bounds".equalsIgnoreCase(iqb.k("id", attributes))) {
                        this.G = true;
                        break;
                    }
                    break;
                case 4:
                    Float j8 = iqb.j("width", attributes);
                    Float j9 = iqb.j("height", attributes);
                    if ((j8 == null || j9 == null) && (k = iqb.k("viewBox", attributes)) != null) {
                        String[] split = k.split(" ");
                        Float valueOf2 = Float.valueOf(Float.parseFloat(split[2]));
                        j9 = Float.valueOf(Float.parseFloat(split[3]));
                        j8 = valueOf2;
                    }
                    int i3 = this.e;
                    int i4 = this.d;
                    if (j8 == null || j9 == null) {
                        j8 = Float.valueOf(i4);
                        j9 = Float.valueOf(i3);
                    }
                    int ceil = (int) Math.ceil(j8.floatValue());
                    int ceil2 = (int) Math.ceil(j9.floatValue());
                    if (ceil != 0 && ceil2 != 0) {
                        if (i4 == 0 || i3 == 0) {
                            i4 = ceil;
                            i3 = ceil2;
                        } else {
                            if (this.x == 2) {
                                min = i4 / ceil;
                                this.f = min;
                            } else {
                                min = Math.min(i4 / ceil, i3 / ceil2);
                                this.f = min;
                            }
                            i4 = (int) (ceil * min);
                            i3 = (int) (ceil2 * min);
                        }
                    }
                    if (hqbVar == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i4, i3, this.F ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                        this.b = createBitmap;
                        createBitmap.eraseColor(0);
                        Canvas canvas = new Canvas(this.b);
                        this.a = canvas;
                        float f2 = this.f;
                        if (f2 != 0.0f) {
                            float f3 = this.w * f2;
                            canvas.scale(f3, f3);
                            break;
                        }
                    } else {
                        hqbVar.e = i4;
                        hqbVar.f = i3;
                        break;
                    }
                    break;
                case 5:
                case 11:
                    this.G = true;
                    break;
                case 6:
                    Float j10 = iqb.j("x1", attributes);
                    Float j11 = iqb.j("x2", attributes);
                    Float j12 = iqb.j("y1", attributes);
                    Float j13 = iqb.j("y2", attributes);
                    if (c(new qq4(attributes, hashMap))) {
                        g(attributes);
                        if (hqbVar != null) {
                            float floatValue5 = j10.floatValue();
                            float floatValue6 = j12.floatValue();
                            float floatValue7 = j11.floatValue();
                            float floatValue8 = j13.floatValue();
                            bqb bqbVar = new bqb();
                            bqbVar.a = floatValue5;
                            bqbVar.b = floatValue6;
                            bqbVar.c = floatValue7;
                            bqbVar.d = floatValue8;
                            int[] iArr7 = hqb.u;
                            hqbVar.a(bqbVar, paint2);
                        } else {
                            this.a.drawLine(j10.floatValue(), j12.floatValue(), j11.floatValue(), j13.floatValue(), paint2);
                        }
                        f();
                        break;
                    }
                    break;
                case 7:
                    Path b = iqb.b(iqb.k("d", attributes));
                    g(attributes);
                    qq4 qq4Var4 = new qq4(attributes, hashMap);
                    if (b(qq4Var4)) {
                        if (hqbVar != null) {
                            int[] iArr8 = hqb.u;
                            hqbVar.a(b, paint2);
                        } else {
                            this.a.drawPath(b, paint2);
                        }
                    }
                    if (c(qq4Var4)) {
                        if (hqbVar != null) {
                            int[] iArr9 = hqb.u;
                            hqbVar.a(b, paint2);
                        } else {
                            this.a.drawPath(b, paint2);
                        }
                    }
                    f();
                    break;
                case '\b':
                    Float j14 = iqb.j("x", attributes);
                    if (j14 == null) {
                        j14 = valueOf;
                    }
                    Float j15 = iqb.j("y", attributes);
                    if (j15 != null) {
                        valueOf = j15;
                    }
                    Float j16 = iqb.j("width", attributes);
                    Float j17 = iqb.j("height", attributes);
                    Float j18 = iqb.j("rx", attributes);
                    g(attributes);
                    qq4 qq4Var5 = new qq4(attributes, hashMap);
                    boolean b2 = b(qq4Var5);
                    RectF rectF3 = this.r;
                    if (b2) {
                        if (hqbVar == null) {
                            if (j18 == null) {
                                this.a.drawRect(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue(), paint2);
                                paint = paint2;
                                if (c(qq4Var5)) {
                                    if (hqbVar != null) {
                                        if (j18 != null) {
                                            eqb eqbVar = new eqb(new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue()), j18.floatValue());
                                            int[] iArr10 = hqb.u;
                                            hqbVar.a(eqbVar, paint);
                                        } else {
                                            RectF rectF4 = new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                            int[] iArr11 = hqb.u;
                                            hqbVar.a(rectF4, paint);
                                        }
                                    } else if (j18 != null) {
                                        rectF3.set(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                        this.a.drawRoundRect(rectF3, j18.floatValue(), j18.floatValue(), paint);
                                    } else {
                                        this.a.drawRect(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue(), paint);
                                    }
                                }
                                f();
                                break;
                            } else {
                                rectF3.set(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                this.a.drawRoundRect(rectF3, j18.floatValue(), j18.floatValue(), paint2);
                            }
                        } else if (j18 != null) {
                            eqb eqbVar2 = new eqb(new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue()), j18.floatValue());
                            int[] iArr12 = hqb.u;
                            hqbVar.a(eqbVar2, paint2);
                        } else {
                            RectF rectF5 = new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                            int[] iArr13 = hqb.u;
                            hqbVar.a(rectF5, paint2);
                        }
                    }
                    paint = paint2;
                    if (c(qq4Var5)) {
                    }
                    f();
                case '\t':
                    this.H = new StringBuilder();
                    break;
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startDocument() {
    }

    public fqb(int i, int i2, Integer num, boolean z) {
        this(i, i2, num, z, 1.0f, 1);
    }
}
