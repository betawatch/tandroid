// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.EOFException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pv5 extends y20 {
    public static final Logger s = Logger.getLogger(pv5.class.getName());
    public byte r;

    public static boolean b(gw6 gw6Var) {
        boolean z;
        gw6Var.mark(3);
        try {
            if (gw6Var.read() == 73 && gw6Var.read() == 68) {
                if (gw6Var.read() == 51) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            gw6Var.reset();
        }
    }

    public static j5 c(nv5 nv5Var) {
        kv5 b = nv5Var.b();
        nv5Var.c(3, kv5.c);
        return new j5(nv5Var.d(v28.d3, b), nv5Var.c((int) nv5Var.a.f(), b), false);
    }

    public static String e(nv5 nv5Var) {
        return nv5Var.c((int) nv5Var.a.f(), nv5Var.b());
    }

    public final void d(nv5 nv5Var) {
        int i;
        int i2;
        ov5 ov5Var = nv5Var.c;
        Level level = Level.FINEST;
        Logger logger = s;
        if (logger.isLoggable(level)) {
            logger.log(level, "Parsing frame: " + ov5Var.a);
        }
        String str = ov5Var.a;
        str.getClass();
        i = 0;
        switch (str) {
            case "COM":
            case "COMM":
                j5 c = c(nv5Var);
                if (this.i == null || "".equals(c.a)) {
                    this.i = c.b;
                    return;
                }
                return;
            case "PIC":
            case "APIC":
                if (this.o == null || this.r != 3) {
                    kv5 b = nv5Var.b();
                    mo4 mo4Var = nv5Var.d;
                    if (nv5Var.b.a == 2) {
                        nv5Var.c(3, kv5.c).toUpperCase().getClass();
                    } else {
                        nv5Var.d(20, kv5.c);
                    }
                    byte H = mo4Var.H();
                    nv5Var.d(v28.d3, b);
                    int f = (int) nv5Var.a.f();
                    byte[] bArr = new byte[f];
                    int i3 = 0;
                    while (i3 < f) {
                        int read = ((j81) mo4Var.b).read(bArr, i3, f - i3);
                        if (read <= 0) {
                            throw new EOFException();
                        }
                        i3 += read;
                    }
                    if (this.o == null || H == 3 || H == 0) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            options.inSampleSize = 1;
                            BitmapFactory.decodeByteArray(bArr, 0, f, options);
                            int i4 = options.outWidth;
                            if (i4 > 800 || options.outHeight > 800) {
                                for (int max = Math.max(i4, options.outHeight); max > 800; max /= 2) {
                                    options.inSampleSize <<= 1;
                                }
                            }
                            options.inJustDecodeBounds = false;
                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, f, options);
                            this.o = decodeByteArray;
                            if (decodeByteArray != null) {
                                float max2 = Math.max(decodeByteArray.getWidth(), this.o.getHeight()) / 120.0f;
                                Bitmap bitmap = this.o;
                                if (max2 > 0.0f) {
                                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() / max2), (int) (this.o.getHeight() / max2), true);
                                    this.p = bitmap;
                                } else {
                                    this.p = bitmap;
                                }
                                if (bitmap == null) {
                                    this.p = this.o;
                                }
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        this.r = H;
                        return;
                    }
                    return;
                }
                return;
            case "TAL":
            case "TALB":
                this.f = e(nv5Var);
                return;
            case "TCM":
            case "TCOM":
                this.m = e(nv5Var);
                return;
            case "TCO":
            case "TCON":
                String e = e(nv5Var);
                if (e.length() > 0) {
                    this.h = e;
                    try {
                        if (e.charAt(0) == '(') {
                            int indexOf = e.indexOf(41);
                            if (indexOf > 1 && (i = pl4.d(Integer.parseInt(e.substring(1, indexOf)))) == 0 && e.length() > (i2 = indexOf + 1)) {
                                this.h = e.substring(i2);
                            }
                        } else {
                            i = pl4.d(Integer.parseInt(e));
                        }
                        if (i != 0) {
                            this.h = pl4.g(i);
                            return;
                        }
                        return;
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                return;
            case "TCP":
            case "TCMP":
                "1".equals(e(nv5Var));
                return;
            case "TCR":
            case "TCOP":
                this.l = e(nv5Var);
                return;
            case "TLE":
            case "TLEN":
                String e2 = e(nv5Var);
                try {
                    this.b = Long.valueOf(e2).longValue();
                    return;
                } catch (NumberFormatException unused2) {
                    if (logger.isLoggable(level)) {
                        logger.log(level, "Could not parse track duration: ".concat(e2));
                        return;
                    }
                    return;
                }
            case "TP1":
            case "TPE1":
                this.d = e(nv5Var);
                return;
            case "TP2":
            case "TPE2":
                this.e = e(nv5Var);
                return;
            case "TPA":
            case "TPOS":
                String e3 = e(nv5Var);
                if (e3.length() > 0) {
                    int indexOf2 = e3.indexOf(47);
                    if (indexOf2 < 0) {
                        try {
                            this.k = Short.valueOf(e3).shortValue();
                            return;
                        } catch (NumberFormatException unused3) {
                            if (logger.isLoggable(level)) {
                                logger.log(level, "Could not parse disc number: ".concat(e3));
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        this.k = Short.valueOf(e3.substring(0, indexOf2)).shortValue();
                    } catch (NumberFormatException unused4) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse disc number: ".concat(e3));
                        }
                    }
                    try {
                        Short.valueOf(e3.substring(indexOf2 + 1));
                        return;
                    } catch (NumberFormatException unused5) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse number of discs: ".concat(e3));
                            return;
                        }
                        return;
                    }
                }
                return;
            case "TRK":
            case "TRCK":
                String e4 = e(nv5Var);
                if (e4.length() > 0) {
                    int indexOf3 = e4.indexOf(47);
                    if (indexOf3 < 0) {
                        try {
                            this.j = Short.valueOf(e4).shortValue();
                            return;
                        } catch (NumberFormatException unused6) {
                            if (logger.isLoggable(level)) {
                                logger.log(level, "Could not parse track number: ".concat(e4));
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        this.j = Short.valueOf(e4.substring(0, indexOf3)).shortValue();
                    } catch (NumberFormatException unused7) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse track number: ".concat(e4));
                        }
                    }
                    try {
                        Short.valueOf(e4.substring(indexOf3 + 1));
                        return;
                    } catch (NumberFormatException unused8) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse number of tracks: ".concat(e4));
                            return;
                        }
                        return;
                    }
                }
                return;
            case "TT1":
            case "TIT1":
                e(nv5Var);
                return;
            case "TT2":
            case "TIT2":
                this.c = e(nv5Var);
                return;
            case "TYE":
            case "TYER":
                String e5 = e(nv5Var);
                if (e5.length() > 0) {
                    try {
                        this.g = Short.valueOf(e5).shortValue();
                        return;
                    } catch (NumberFormatException unused9) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse year: ".concat(e5));
                            return;
                        }
                        return;
                    }
                }
                return;
            case "ULT":
            case "USLT":
                if (this.n == null) {
                    this.n = c(nv5Var).b;
                    return;
                }
                return;
            case "TDRC":
                String e6 = e(nv5Var);
                if (e6.length() >= 4) {
                    try {
                        this.g = Short.valueOf(e6.substring(0, 4)).shortValue();
                        return;
                    } catch (NumberFormatException unused10) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse year from: ".concat(e6));
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }
}
