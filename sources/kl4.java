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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class kl4 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    public static float[] a(jz6 jz6Var, long j) {
        float[] fArr = new float[9];
        jz6Var.a().getValues(fArr);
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
    public static void b(x66 x66Var, boolean z) {
        ((View) x66Var).setVisibility(z ? 4 : 0);
    }

    public static hi3 c(jz6 jz6Var, Context context, boolean z) {
        tq9 u = t06.u(jz6Var);
        tq9 tq9Var = tq9.e;
        tq9 tq9Var2 = hi3.w;
        return new hi3(hi3.k(context, R.raw.vertex_shader_transformation_es2, tq9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), t06.q(u), t06.q(tq9Var), z);
    }

    public static int d(int i) {
        int[] G = g19.G(e38.J1);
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
            case e38.S /* 30 */:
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
            case e38.n0 /* 51 */:
                return "Darkwave";
            case e38.o0 /* 52 */:
                return "Techno-Industrial";
            case e38.p0 /* 53 */:
                return "Electronic";
            case e38.q0 /* 54 */:
                return "Pop-Folk";
            case e38.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case e38.t0 /* 57 */:
                return "Southern Rock";
            case e38.u0 /* 58 */:
                return "Comedy";
            case e38.v0 /* 59 */:
                return "Cult";
            case e38.w0 /* 60 */:
                return "Gangsta";
            case e38.x0 /* 61 */:
                return "Top 40";
            case e38.y0 /* 62 */:
                return "Christian Rap";
            case e38.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case e38.C0 /* 66 */:
                return "Cabaret";
            case e38.D0 /* 67 */:
                return "New Wave";
            case e38.E0 /* 68 */:
                return "Psychadelic";
            case e38.F0 /* 69 */:
                return "Rave";
            case e38.G0 /* 70 */:
                return "Showtunes";
            case e38.H0 /* 71 */:
                return "Trailer";
            case e38.I0 /* 72 */:
                return "Lo-Fi";
            case e38.J0 /* 73 */:
                return "Tribal";
            case e38.K0 /* 74 */:
                return "Acid Punk";
            case e38.L0 /* 75 */:
                return "Acid Jazz";
            case e38.M0 /* 76 */:
                return "Polka";
            case e38.N0 /* 77 */:
                return "Retro";
            case e38.O0 /* 78 */:
                return "Musical";
            case e38.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case e38.R0 /* 81 */:
                return "Folk";
            case e38.S0 /* 82 */:
                return "Folk-Rock";
            case e38.T0 /* 83 */:
                return "National Folk";
            case e38.U0 /* 84 */:
                return "Swing";
            case e38.V0 /* 85 */:
                return "Fast Fusion";
            case e38.W0 /* 86 */:
                return "Bebop";
            case e38.X0 /* 87 */:
                return "Latin";
            case e38.Y0 /* 88 */:
                return "Revival";
            case e38.Z0 /* 89 */:
                return "Celtic";
            case e38.a1 /* 90 */:
                return "Bluegrass";
            case e38.b1 /* 91 */:
                return "Avantgarde";
            case e38.c1 /* 92 */:
                return "Gothic Rock";
            case e38.d1 /* 93 */:
                return "Progressive Rock";
            case e38.e1 /* 94 */:
                return "Psychedelic Rock";
            case e38.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case e38.h1 /* 97 */:
                return "Big Band";
            case e38.i1 /* 98 */:
                return "Chorus";
            case e38.j1 /* 99 */:
                return "Easy Listening";
            case e38.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case e38.m1 /* 102 */:
                return "Speech";
            case e38.n1 /* 103 */:
                return "Chanson";
            case e38.o1 /* 104 */:
                return "Opera";
            case e38.p1 /* 105 */:
                return "Chamber Music";
            case e38.q1 /* 106 */:
                return "Sonata";
            case e38.r1 /* 107 */:
                return "Symphony";
            case e38.s1 /* 108 */:
                return "Booty Bass";
            case e38.t1 /* 109 */:
                return "Primus";
            case e38.u1 /* 110 */:
                return "Porn Groove";
            case e38.v1 /* 111 */:
                return "Satire";
            case e38.w1 /* 112 */:
                return "Slow Jam";
            case e38.x1 /* 113 */:
                return "Club";
            case e38.y1 /* 114 */:
                return "Tango";
            case e38.z1 /* 115 */:
                return "Samba";
            case e38.A1 /* 116 */:
                return "Folklore";
            case e38.B1 /* 117 */:
                return "Ballad";
            case e38.C1 /* 118 */:
                return "Power Ballad";
            case e38.D1 /* 119 */:
                return "Rhythmic Soul";
            case e38.E1 /* 120 */:
                return "Freestyle";
            case e38.F1 /* 121 */:
                return "Duet";
            case e38.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case e38.H1 /* 124 */:
                return "A capella";
            case e38.I1 /* 125 */:
                return "Euro-House";
            case e38.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static int i(it4 it4Var, int i) {
        return it4Var.c(it4Var.getMeasuredWidth()) + i;
    }

    public static int j(Float f, float f2) {
        return an.M(f.floatValue() * f2);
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
        textView.setText(qo6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, krd krdVar, int i2, float f) {
        qsd.X(textView, i, krdVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(an.o());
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
