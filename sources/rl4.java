// default package

import android.app.Activity;
import android.content.Context;
import android.opengl.Matrix;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class rl4 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    public static float[] a(rz6 rz6Var, long j) {
        float[] fArr = new float[9];
        rz6Var.a().getValues(fArr);
        float[] fArr2 = new float[16];
        fArr2[10] = 1.0f;
        int i = 0;
        while (i < 3) {
            int i2 = 0;
            while (i2 < 3) {
                fArr2[((i == 2 ? 3 : i) << 2) + (i2 == 2 ? 3 : i2)] = fArr[(i * 3) + i2];
                i2++;
            }
            i++;
        }
        float[] fArr3 = new float[16];
        Matrix.transposeM(fArr3, 0, fArr2, 0);
        return fArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(f76 f76Var, boolean z) {
        ((View) f76Var).setVisibility(z ? 4 : 0);
    }

    public static qi3 c(rz6 rz6Var, Context context, boolean z) {
        zq9 u = b16.u(rz6Var);
        zq9 zq9Var = zq9.e;
        zq9 zq9Var2 = qi3.w;
        return new qi3(qi3.k(context, R.raw.vertex_shader_transformation_es2, zq9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), b16.q(u), b16.q(zq9Var), z);
    }

    public static int d(int i) {
        int[] G = j19.G(j38.J1);
        if (i < 0 || i >= G.length) {
            return 0;
        }
        return G[i];
    }

    public static final boolean e(int i) {
        return i == 3 || i == 4;
    }

    public static int f(float f, int i) {
        return Math.round(Math.max(0.0f, Math.min(1.0f, f)) * i);
    }

    public static /* synthetic */ String g(int i) {
        switch (i) {
            case 1:
                return "Blues";
            case 2:
                return "Classic Rock";
            case 3:
                return "Country";
            case 4:
                return "Dance";
            case 5:
                return "Disco";
            case 6:
                return "Funk";
            case 7:
                return "Grunge";
            case 8:
                return "Hip-Hop";
            case 9:
                return "Jazz";
            case 10:
                return "Metal";
            case 11:
                return "New Age";
            case 12:
                return "Oldies";
            case 13:
                return "Other";
            case 14:
                return "Pop";
            case 15:
                return "R&B";
            case 16:
                return "Rap";
            case 17:
                return "Reggae";
            case 18:
                return "Rock";
            case 19:
                return "Techno";
            case 20:
                return "Industrial";
            case 21:
                return "Alternative";
            case 22:
                return "Ska";
            case 23:
                return "Death Metal";
            case 24:
                return "Pranks";
            case 25:
                return "Soundtrack";
            case 26:
                return "Euro-Techno";
            case 27:
                return "Ambient";
            case 28:
                return "Trip-Hop";
            case 29:
                return "Vocal";
            case j38.S /* 30 */:
                return "Jazz+Funk";
            case 31:
                return "Fusion";
            case 32:
                return "Trance";
            case 33:
                return "Classical";
            case 34:
                return "Instrumental";
            case 35:
                return "Acid";
            case 36:
                return "House";
            case 37:
                return "Game";
            case 38:
                return "Sound Clip";
            case 39:
                return "Gospel";
            case 40:
                return "Noise";
            case 41:
                return "AlternRock";
            case 42:
                return "Bass";
            case 43:
                return "Soul";
            case 44:
                return "Punk";
            case 45:
                return "Space";
            case 46:
                return "Meditative";
            case 47:
                return "Instrumental Pop";
            case 48:
                return "Instrumental Rock";
            case 49:
                return "Ethnic";
            case 50:
                return "Gothic";
            case j38.n0 /* 51 */:
                return "Darkwave";
            case j38.o0 /* 52 */:
                return "Techno-Industrial";
            case j38.p0 /* 53 */:
                return "Electronic";
            case j38.q0 /* 54 */:
                return "Pop-Folk";
            case j38.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case j38.t0 /* 57 */:
                return "Southern Rock";
            case j38.u0 /* 58 */:
                return "Comedy";
            case j38.v0 /* 59 */:
                return "Cult";
            case j38.w0 /* 60 */:
                return "Gangsta";
            case j38.x0 /* 61 */:
                return "Top 40";
            case j38.y0 /* 62 */:
                return "Christian Rap";
            case j38.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case j38.C0 /* 66 */:
                return "Cabaret";
            case j38.D0 /* 67 */:
                return "New Wave";
            case j38.E0 /* 68 */:
                return "Psychadelic";
            case j38.F0 /* 69 */:
                return "Rave";
            case j38.G0 /* 70 */:
                return "Showtunes";
            case j38.H0 /* 71 */:
                return "Trailer";
            case j38.I0 /* 72 */:
                return "Lo-Fi";
            case j38.J0 /* 73 */:
                return "Tribal";
            case j38.K0 /* 74 */:
                return "Acid Punk";
            case j38.L0 /* 75 */:
                return "Acid Jazz";
            case j38.M0 /* 76 */:
                return "Polka";
            case j38.N0 /* 77 */:
                return "Retro";
            case j38.O0 /* 78 */:
                return "Musical";
            case j38.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case j38.R0 /* 81 */:
                return "Folk";
            case j38.S0 /* 82 */:
                return "Folk-Rock";
            case j38.T0 /* 83 */:
                return "National Folk";
            case j38.U0 /* 84 */:
                return "Swing";
            case j38.V0 /* 85 */:
                return "Fast Fusion";
            case j38.W0 /* 86 */:
                return "Bebop";
            case j38.X0 /* 87 */:
                return "Latin";
            case j38.Y0 /* 88 */:
                return "Revival";
            case j38.Z0 /* 89 */:
                return "Celtic";
            case j38.a1 /* 90 */:
                return "Bluegrass";
            case j38.b1 /* 91 */:
                return "Avantgarde";
            case j38.c1 /* 92 */:
                return "Gothic Rock";
            case j38.d1 /* 93 */:
                return "Progressive Rock";
            case j38.e1 /* 94 */:
                return "Psychedelic Rock";
            case j38.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case j38.h1 /* 97 */:
                return "Big Band";
            case j38.i1 /* 98 */:
                return "Chorus";
            case j38.j1 /* 99 */:
                return "Easy Listening";
            case j38.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case j38.m1 /* 102 */:
                return "Speech";
            case j38.n1 /* 103 */:
                return "Chanson";
            case j38.o1 /* 104 */:
                return "Opera";
            case j38.p1 /* 105 */:
                return "Chamber Music";
            case j38.q1 /* 106 */:
                return "Sonata";
            case j38.r1 /* 107 */:
                return "Symphony";
            case j38.s1 /* 108 */:
                return "Booty Bass";
            case j38.t1 /* 109 */:
                return "Primus";
            case j38.u1 /* 110 */:
                return "Porn Groove";
            case j38.v1 /* 111 */:
                return "Satire";
            case j38.w1 /* 112 */:
                return "Slow Jam";
            case j38.x1 /* 113 */:
                return "Club";
            case j38.y1 /* 114 */:
                return "Tango";
            case j38.z1 /* 115 */:
                return "Samba";
            case j38.A1 /* 116 */:
                return "Folklore";
            case j38.B1 /* 117 */:
                return "Ballad";
            case j38.C1 /* 118 */:
                return "Power Ballad";
            case j38.D1 /* 119 */:
                return "Rhythmic Soul";
            case j38.E1 /* 120 */:
                return "Freestyle";
            case j38.F1 /* 121 */:
                return "Duet";
            case j38.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case j38.H1 /* 124 */:
                return "A capella";
            case j38.I1 /* 125 */:
                return "Euro-House";
            case j38.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static int i(pt4 pt4Var, int i) {
        return pt4Var.c(pt4Var.getMeasuredWidth()) + i;
    }

    public static int j(Float f, float f2) {
        return cn.M(f.floatValue() * f2);
    }

    public static Bundle k(int i, String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        bundle.putInt(str2, i);
        return bundle;
    }

    public static ImageView l(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i);
        return imageView;
    }

    public static LinearLayout m(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static Object n(int i, ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - i);
    }

    public static String o(int i, int i2, String str) {
        return i + str + i2;
    }

    public static String p(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String q(String str, String str2) {
        return str + str2;
    }

    public static String r(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder s(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ void t() {
    }

    public static void u(float f, int i, int i2, TextView textView, String str) {
        textView.setText(xo6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, h8c h8cVar, int i2, float f) {
        n9c.X(textView, i, h8cVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(cn.o());
    }

    public static float x(float f, float f2, float f3, float f4) {
        return ((f + f2) / f3) + f4;
    }

    public static float y(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) / f3);
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }
}
