// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.EOFException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ln5 extends f10 {
    public static final Logger s = Logger.getLogger(ln5.class.getName());
    public byte r;

    public static boolean b(hn6 hn6Var) {
        boolean z;
        hn6Var.mark(3);
        try {
            if (hn6Var.read() == 73 && hn6Var.read() == 68) {
                if (hn6Var.read() == 51) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            hn6Var.reset();
        }
    }

    public static w23 c(jn5 jn5Var) {
        gn5 b = jn5Var.b();
        jn5Var.c(3, gn5.c);
        return new w23(jn5Var.d(rt7.d3, b), jn5Var.c((int) jn5Var.a.e(), b), (byte) 2, false);
    }

    public static String e(jn5 jn5Var) {
        return jn5Var.c((int) jn5Var.a.e(), jn5Var.b());
    }

    public final void d(jn5 jn5Var) {
        int i;
        int i2;
        kn5 kn5Var = jn5Var.c;
        Level level = Level.FINEST;
        Logger logger = s;
        if (logger.isLoggable(level)) {
            logger.log(level, "Parsing frame: " + kn5Var.a);
        }
        String str = kn5Var.a;
        str.getClass();
        i = 0;
        switch (str) {
            case "COM":
            case "COMM":
                w23 c = c(jn5Var);
                if (this.i == null || "".equals(c.b)) {
                    this.i = c.c;
                    return;
                }
                return;
            case "PIC":
            case "APIC":
                if (this.o == null || this.r != 3) {
                    gn5 b = jn5Var.b();
                    qj4 qj4Var = jn5Var.d;
                    if (jn5Var.b.a == 2) {
                        jn5Var.c(3, gn5.c).toUpperCase().getClass();
                    } else {
                        jn5Var.d(20, gn5.c);
                    }
                    byte R = qj4Var.R();
                    jn5Var.d(rt7.d3, b);
                    int e = (int) jn5Var.a.e();
                    byte[] bArr = new byte[e];
                    int i3 = 0;
                    while (i3 < e) {
                        int read = ((h61) qj4Var.b).read(bArr, i3, e - i3);
                        if (read <= 0) {
                            throw new EOFException();
                        }
                        i3 += read;
                    }
                    if (this.o == null || R == 3 || R == 0) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            options.inSampleSize = 1;
                            BitmapFactory.decodeByteArray(bArr, 0, e, options);
                            int i4 = options.outWidth;
                            if (i4 > 800 || options.outHeight > 800) {
                                for (int max = Math.max(i4, options.outHeight); max > 800; max /= 2) {
                                    options.inSampleSize <<= 1;
                                }
                            }
                            options.inJustDecodeBounds = false;
                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, e, options);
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
                        this.r = R;
                        return;
                    }
                    return;
                }
                return;
            case "TAL":
            case "TALB":
                this.f = e(jn5Var);
                return;
            case "TCM":
            case "TCOM":
                this.m = e(jn5Var);
                return;
            case "TCO":
            case "TCON":
                String e2 = e(jn5Var);
                if (e2.length() > 0) {
                    this.h = e2;
                    try {
                        if (e2.charAt(0) == '(') {
                            int indexOf = e2.indexOf(41);
                            if (indexOf > 1 && (i = tg4.b(Integer.parseInt(e2.substring(1, indexOf)))) == 0 && e2.length() > (i2 = indexOf + 1)) {
                                this.h = e2.substring(i2);
                            }
                        } else {
                            i = tg4.b(Integer.parseInt(e2));
                        }
                        if (i != 0) {
                            this.h = tg4.d(i);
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
                "1".equals(e(jn5Var));
                return;
            case "TCR":
            case "TCOP":
                this.l = e(jn5Var);
                return;
            case "TLE":
            case "TLEN":
                String e3 = e(jn5Var);
                try {
                    this.b = Long.valueOf(e3).longValue();
                    return;
                } catch (NumberFormatException unused2) {
                    if (logger.isLoggable(level)) {
                        logger.log(level, "Could not parse track duration: ".concat(e3));
                        return;
                    }
                    return;
                }
            case "TP1":
            case "TPE1":
                this.d = e(jn5Var);
                return;
            case "TP2":
            case "TPE2":
                this.e = e(jn5Var);
                return;
            case "TPA":
            case "TPOS":
                String e4 = e(jn5Var);
                if (e4.length() > 0) {
                    int indexOf2 = e4.indexOf(47);
                    if (indexOf2 < 0) {
                        try {
                            this.k = Short.valueOf(e4).shortValue();
                            return;
                        } catch (NumberFormatException unused3) {
                            if (logger.isLoggable(level)) {
                                logger.log(level, "Could not parse disc number: ".concat(e4));
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        this.k = Short.valueOf(e4.substring(0, indexOf2)).shortValue();
                    } catch (NumberFormatException unused4) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse disc number: ".concat(e4));
                        }
                    }
                    try {
                        Short.valueOf(e4.substring(indexOf2 + 1));
                        return;
                    } catch (NumberFormatException unused5) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse number of discs: ".concat(e4));
                            return;
                        }
                        return;
                    }
                }
                return;
            case "TRK":
            case "TRCK":
                String e5 = e(jn5Var);
                if (e5.length() > 0) {
                    int indexOf3 = e5.indexOf(47);
                    if (indexOf3 < 0) {
                        try {
                            this.j = Short.valueOf(e5).shortValue();
                            return;
                        } catch (NumberFormatException unused6) {
                            if (logger.isLoggable(level)) {
                                logger.log(level, "Could not parse track number: ".concat(e5));
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        this.j = Short.valueOf(e5.substring(0, indexOf3)).shortValue();
                    } catch (NumberFormatException unused7) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse track number: ".concat(e5));
                        }
                    }
                    try {
                        Short.valueOf(e5.substring(indexOf3 + 1));
                        return;
                    } catch (NumberFormatException unused8) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse number of tracks: ".concat(e5));
                            return;
                        }
                        return;
                    }
                }
                return;
            case "TT1":
            case "TIT1":
                e(jn5Var);
                return;
            case "TT2":
            case "TIT2":
                this.c = e(jn5Var);
                return;
            case "TYE":
            case "TYER":
                String e6 = e(jn5Var);
                if (e6.length() > 0) {
                    try {
                        this.g = Short.valueOf(e6).shortValue();
                        return;
                    } catch (NumberFormatException unused9) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse year: ".concat(e6));
                            return;
                        }
                        return;
                    }
                }
                return;
            case "ULT":
            case "USLT":
                if (this.n == null) {
                    this.n = c(jn5Var).c;
                    return;
                }
                return;
            case "TDRC":
                String e7 = e(jn5Var);
                if (e7.length() >= 4) {
                    try {
                        this.g = Short.valueOf(e7.substring(0, 4)).shortValue();
                        return;
                    } catch (NumberFormatException unused10) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse year from: ".concat(e7));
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
