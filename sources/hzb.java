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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hzb extends DefaultHandler {
    public final HashMap H;
    public boolean I;
    public boolean J;
    public StringBuilder K;
    public boolean L;
    public int M;
    public ArrayList N;
    public Canvas a;
    public Bitmap b;
    public final jzb c;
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

    public hzb(int i, int i2, Integer num, boolean z, float f, int i3) {
        this.f = 1.0f;
        this.h = new Paint(1);
        this.n = new RectF();
        this.r = new RectF();
        this.w = 1.0f;
        this.y = false;
        this.H = new HashMap();
        this.L = false;
        this.M = 0;
        this.w = f;
        this.d = i;
        this.e = i2;
        this.s = num;
        this.x = i3;
        if (z) {
            this.c = new jzb();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(t7b t7bVar, Integer num, boolean z) {
        Float valueOf;
        Paint paint = this.h;
        Integer num2 = this.s;
        if (num2 != null) {
            paint.setColor(num2.intValue());
        } else {
            paint.setColor((num.intValue() & 16777215) | (-16777216));
        }
        String v = t7bVar.v("opacity");
        Float f = null;
        if (v != null) {
            try {
                valueOf = Float.valueOf(Float.parseFloat(v));
            } catch (NumberFormatException unused) {
            }
            if (valueOf == null) {
                String v2 = t7bVar.v(z ? "fill-opacity" : "stroke-opacity");
                if (v2 != null) {
                    try {
                        f = Float.valueOf(Float.parseFloat(v2));
                    } catch (NumberFormatException unused2) {
                    }
                }
                valueOf = f;
            }
            if (valueOf != null) {
                paint.setAlpha(v28.d4);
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

    public final boolean b(t7b t7bVar) {
        if (!"none".equals(t7bVar.v("display"))) {
            String v = t7bVar.v("fill");
            if (v != null && v.startsWith("url(#")) {
                v.substring(5, v.length() - 1);
                return false;
            }
            Integer x = t7bVar.x("fill");
            Paint paint = this.h;
            if (x != null) {
                a(t7bVar, x, true);
                paint.setStyle(Paint.Style.FILL);
                return true;
            }
            if (t7bVar.v("fill") == null && t7bVar.v("stroke") == null) {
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
    public final boolean c(t7b t7bVar) {
        Integer x;
        Float valueOf;
        String v;
        String v2;
        if ("none".equals(t7bVar.v("display")) || (x = t7bVar.x("stroke")) == null) {
            return false;
        }
        a(t7bVar, x, false);
        String v3 = t7bVar.v("stroke-width");
        if (v3 != null) {
            try {
                valueOf = Float.valueOf(Float.parseFloat(v3));
            } catch (NumberFormatException unused) {
            }
            Paint paint = this.h;
            if (valueOf != null) {
                paint.setStrokeWidth(valueOf.floatValue());
            }
            v = t7bVar.v("stroke-linecap");
            if (!"round".equals(v)) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if ("square".equals(v)) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            } else if ("butt".equals(v)) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            }
            v2 = t7bVar.v("stroke-linejoin");
            if (!"miter".equals(v2)) {
                paint.setStrokeJoin(Paint.Join.MITER);
            } else if ("round".equals(v2)) {
                paint.setStrokeJoin(Paint.Join.ROUND);
            } else if ("bevel".equals(v2)) {
                paint.setStrokeJoin(Paint.Join.BEVEL);
            }
            paint.setStyle(Paint.Style.STROKE);
            return true;
        }
        valueOf = null;
        Paint paint2 = this.h;
        if (valueOf != null) {
        }
        v = t7bVar.v("stroke-linecap");
        if (!"round".equals(v)) {
        }
        v2 = t7bVar.v("stroke-linejoin");
        if (!"miter".equals(v2)) {
        }
        paint2.setStyle(Paint.Style.STROKE);
        return true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        StringBuilder sb = this.K;
        if (sb != null) {
            sb.append(cArr, i, i2);
        }
    }

    public final Bitmap d() {
        return this.b;
    }

    public final List e() {
        return this.N;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        int indexOf;
        if (this.L) {
            int i = this.M - 1;
            this.M = i;
            if (i == 0) {
                this.L = false;
            }
            return;
        }
        str2.getClass();
        switch (str2) {
            case "g":
            case "defs":
            case "clipPath":
                this.J = false;
                break;
            case "style":
                StringBuilder sb = this.K;
                if (sb != null) {
                    String[] split = sb.toString().split("\\}");
                    for (int i2 = 0; i2 < split.length; i2++) {
                        String replace = split[i2].trim().replace("\t", "").replace("\n", "");
                        split[i2] = replace;
                        if (replace.length() != 0 && split[i2].charAt(0) == '.' && (indexOf = split[i2].indexOf(123)) >= 0) {
                            this.H.put(split[i2].substring(1, indexOf).trim(), new izb(split[i2].substring(indexOf + 1)));
                        }
                    }
                    this.K = null;
                    break;
                }
                break;
        }
    }

    public final void f() {
        if (this.y) {
            jzb jzbVar = this.c;
            if (jzbVar == null) {
                this.a.restore();
            } else {
                int[] iArr = jzb.t;
                jzbVar.a.add(null);
            }
        }
    }

    public final void g(Attributes attributes) {
        String k = kzb.k("transform", attributes);
        boolean z = k != null;
        this.y = z;
        if (z) {
            Matrix n = kzb.n(k);
            jzb jzbVar = this.c;
            if (jzbVar != null) {
                int[] iArr = jzb.t;
                jzbVar.a.add(n);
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
        xhd xhdVar;
        x87 x87Var;
        String k;
        float min;
        Paint paint;
        char c;
        Float valueOf = Float.valueOf(0.0f);
        if (!"g".equals(str3) || this.L) {
            if (this.L) {
                this.M++;
                if ("rect".equals(str3)) {
                    float f = this.f;
                    try {
                        float parseFloat = Float.parseFloat(attributes.getValue("x"));
                        float parseFloat2 = Float.parseFloat(attributes.getValue("y"));
                        RectF rectF = new RectF(parseFloat, parseFloat2, Float.parseFloat(attributes.getValue("width")) + parseFloat, Float.parseFloat(attributes.getValue("height")) + parseFloat2);
                        Matrix n = kzb.n(attributes.getValue("transform"));
                        n.postScale(f, f);
                        xhdVar = new xhd(rectF, n);
                    } catch (Exception e) {
                        rk4.g(e, true);
                        xhdVar = null;
                    }
                    if (xhdVar != null) {
                        ArrayList arrayList = this.N;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.N = arrayList;
                        }
                        arrayList.add(xhdVar);
                        return;
                    }
                    return;
                }
                return;
            }
        } else if ("GiftPatterns".equals(attributes.getValue("id"))) {
            this.L = true;
            this.M = 1;
        }
        if (!this.J || str2.equals("style")) {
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
                case v28.n1 /* 103 */:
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
            HashMap hashMap = this.H;
            jzb jzbVar = this.c;
            Paint paint2 = this.h;
            switch (c2) {
                case 0:
                    Float j = kzb.j("cx", attributes);
                    Float j2 = kzb.j("cy", attributes);
                    Float j3 = kzb.j("rx", attributes);
                    Float j4 = kzb.j("ry", attributes);
                    if (j != null && j2 != null && j3 != null && j4 != null) {
                        g(attributes);
                        t7b t7bVar = new t7b(attributes, hashMap);
                        float floatValue = j.floatValue() - j3.floatValue();
                        float floatValue2 = j2.floatValue() - j4.floatValue();
                        float floatValue3 = j3.floatValue() + j.floatValue();
                        float floatValue4 = j4.floatValue() + j2.floatValue();
                        RectF rectF2 = this.n;
                        rectF2.set(floatValue, floatValue2, floatValue3, floatValue4);
                        if (b(t7bVar)) {
                            if (jzbVar != null) {
                                ezb ezbVar = new ezb(rectF2);
                                int[] iArr = jzb.t;
                                jzbVar.a(ezbVar, paint2);
                            } else {
                                this.a.drawOval(rectF2, paint2);
                            }
                        }
                        if (c(t7bVar)) {
                            if (jzbVar != null) {
                                ezb ezbVar2 = new ezb(rectF2);
                                int[] iArr2 = jzb.t;
                                jzbVar.a(ezbVar2, paint2);
                            } else {
                                this.a.drawOval(rectF2, paint2);
                            }
                        }
                        f();
                        break;
                    }
                    break;
                case 1:
                    Float j5 = kzb.j("cx", attributes);
                    Float j6 = kzb.j("cy", attributes);
                    Float j7 = kzb.j("r", attributes);
                    if (j5 != null && j6 != null && j7 != null) {
                        g(attributes);
                        t7b t7bVar2 = new t7b(attributes, hashMap);
                        if (b(t7bVar2)) {
                            if (jzbVar != null) {
                                czb czbVar = new czb(j5.floatValue(), j6.floatValue(), j7.floatValue());
                                int[] iArr3 = jzb.t;
                                jzbVar.a(czbVar, paint2);
                            } else {
                                this.a.drawCircle(j5.floatValue(), j6.floatValue(), j7.floatValue(), paint2);
                            }
                        }
                        if (c(t7bVar2)) {
                            if (jzbVar != null) {
                                czb czbVar2 = new czb(j5.floatValue(), j6.floatValue(), j7.floatValue());
                                int[] iArr4 = jzb.t;
                                jzbVar.a(czbVar2, paint2);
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
                            x87Var = null;
                        } else if (attributes.getLocalName(i).equals("points")) {
                            x87Var = kzb.m(attributes.getValue(i));
                        } else {
                            i++;
                        }
                    }
                    if (x87Var != null) {
                        Path path = new Path();
                        ArrayList arrayList2 = x87Var.a;
                        if (arrayList2.size() > 1) {
                            g(attributes);
                            t7b t7bVar3 = new t7b(attributes, hashMap);
                            path.moveTo(((Float) arrayList2.get(0)).floatValue(), ((Float) arrayList2.get(1)).floatValue());
                            for (int i2 = 2; i2 < arrayList2.size(); i2 += 2) {
                                path.lineTo(((Float) arrayList2.get(i2)).floatValue(), ((Float) arrayList2.get(i2 + 1)).floatValue());
                            }
                            if (str2.equals("polygon")) {
                                path.close();
                            }
                            if (b(t7bVar3)) {
                                if (jzbVar != null) {
                                    int[] iArr5 = jzb.t;
                                    jzbVar.a(path, paint2);
                                } else {
                                    this.a.drawPath(path, paint2);
                                }
                            }
                            if (c(t7bVar3)) {
                                if (jzbVar != null) {
                                    int[] iArr6 = jzb.t;
                                    jzbVar.a(path, paint2);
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
                    if ("bounds".equalsIgnoreCase(kzb.k("id", attributes))) {
                        this.J = true;
                        break;
                    }
                    break;
                case 4:
                    Float j8 = kzb.j("width", attributes);
                    Float j9 = kzb.j("height", attributes);
                    if ((j8 == null || j9 == null) && (k = kzb.k("viewBox", attributes)) != null) {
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
                    if (jzbVar == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i4, i3, this.I ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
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
                        jzbVar.d = i4;
                        jzbVar.e = i3;
                        break;
                    }
                    break;
                case 5:
                case 11:
                    this.J = true;
                    break;
                case 6:
                    Float j10 = kzb.j("x1", attributes);
                    Float j11 = kzb.j("x2", attributes);
                    Float j12 = kzb.j("y1", attributes);
                    Float j13 = kzb.j("y2", attributes);
                    if (c(new t7b(attributes, hashMap))) {
                        g(attributes);
                        if (jzbVar != null) {
                            float floatValue5 = j10.floatValue();
                            float floatValue6 = j12.floatValue();
                            float floatValue7 = j11.floatValue();
                            float floatValue8 = j13.floatValue();
                            dzb dzbVar = new dzb();
                            dzbVar.a = floatValue5;
                            dzbVar.b = floatValue6;
                            dzbVar.c = floatValue7;
                            dzbVar.d = floatValue8;
                            int[] iArr7 = jzb.t;
                            jzbVar.a(dzbVar, paint2);
                        } else {
                            this.a.drawLine(j10.floatValue(), j12.floatValue(), j11.floatValue(), j13.floatValue(), paint2);
                        }
                        f();
                        break;
                    }
                    break;
                case 7:
                    Path b = kzb.b(kzb.k("d", attributes));
                    g(attributes);
                    t7b t7bVar4 = new t7b(attributes, hashMap);
                    if (b(t7bVar4)) {
                        if (jzbVar != null) {
                            int[] iArr8 = jzb.t;
                            jzbVar.a(b, paint2);
                        } else {
                            this.a.drawPath(b, paint2);
                        }
                    }
                    if (c(t7bVar4)) {
                        if (jzbVar != null) {
                            int[] iArr9 = jzb.t;
                            jzbVar.a(b, paint2);
                        } else {
                            this.a.drawPath(b, paint2);
                        }
                    }
                    f();
                    break;
                case '\b':
                    Float j14 = kzb.j("x", attributes);
                    if (j14 == null) {
                        j14 = valueOf;
                    }
                    Float j15 = kzb.j("y", attributes);
                    if (j15 != null) {
                        valueOf = j15;
                    }
                    Float j16 = kzb.j("width", attributes);
                    Float j17 = kzb.j("height", attributes);
                    Float j18 = kzb.j("rx", attributes);
                    g(attributes);
                    t7b t7bVar5 = new t7b(attributes, hashMap);
                    boolean b2 = b(t7bVar5);
                    RectF rectF3 = this.r;
                    if (b2) {
                        if (jzbVar == null) {
                            if (j18 == null) {
                                this.a.drawRect(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue(), paint2);
                                paint = paint2;
                                if (c(t7bVar5)) {
                                    if (jzbVar != null) {
                                        if (j18 != null) {
                                            gzb gzbVar = new gzb(new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue()), j18.floatValue());
                                            int[] iArr10 = jzb.t;
                                            jzbVar.a(gzbVar, paint);
                                        } else {
                                            RectF rectF4 = new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                            int[] iArr11 = jzb.t;
                                            jzbVar.a(rectF4, paint);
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
                            gzb gzbVar2 = new gzb(new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue()), j18.floatValue());
                            int[] iArr12 = jzb.t;
                            jzbVar.a(gzbVar2, paint2);
                        } else {
                            RectF rectF5 = new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                            int[] iArr13 = jzb.t;
                            jzbVar.a(rectF5, paint2);
                        }
                    }
                    paint = paint2;
                    if (c(t7bVar5)) {
                    }
                    f();
                case '\t':
                    this.K = new StringBuilder();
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

    public hzb(int i, int i2, Integer num, boolean z) {
        this(i, i2, num, z, 1.0f, 1);
    }
}
