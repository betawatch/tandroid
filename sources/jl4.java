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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class jl4 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    public static float[] a(vy6 vy6Var, long j) {
        float[] fArr = new float[9];
        vy6Var.a().getValues(fArr);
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
    public static void b(v66 v66Var, boolean z) {
        ((View) v66Var).setVisibility(z ? 4 : 0);
    }

    public static gi3 c(vy6 vy6Var, Context context, boolean z) {
        up9 u = r06.u(vy6Var);
        up9 up9Var = up9.e;
        up9 up9Var2 = gi3.w;
        return new gi3(gi3.k(context, R.raw.vertex_shader_transformation_es2, up9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), r06.q(u), r06.q(up9Var), z);
    }

    public static int d(int i) {
        int[] G = g09.G(q28.J1);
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
            case q28.S /* 30 */:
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
            case q28.n0 /* 51 */:
                return "Darkwave";
            case q28.o0 /* 52 */:
                return "Techno-Industrial";
            case q28.p0 /* 53 */:
                return "Electronic";
            case q28.q0 /* 54 */:
                return "Pop-Folk";
            case q28.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case q28.t0 /* 57 */:
                return "Southern Rock";
            case q28.u0 /* 58 */:
                return "Comedy";
            case q28.v0 /* 59 */:
                return "Cult";
            case q28.w0 /* 60 */:
                return "Gangsta";
            case q28.x0 /* 61 */:
                return "Top 40";
            case q28.y0 /* 62 */:
                return "Christian Rap";
            case q28.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case q28.C0 /* 66 */:
                return "Cabaret";
            case q28.D0 /* 67 */:
                return "New Wave";
            case q28.E0 /* 68 */:
                return "Psychadelic";
            case q28.F0 /* 69 */:
                return "Rave";
            case q28.G0 /* 70 */:
                return "Showtunes";
            case q28.H0 /* 71 */:
                return "Trailer";
            case q28.I0 /* 72 */:
                return "Lo-Fi";
            case q28.J0 /* 73 */:
                return "Tribal";
            case q28.K0 /* 74 */:
                return "Acid Punk";
            case q28.L0 /* 75 */:
                return "Acid Jazz";
            case q28.M0 /* 76 */:
                return "Polka";
            case q28.N0 /* 77 */:
                return "Retro";
            case q28.O0 /* 78 */:
                return "Musical";
            case q28.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case q28.R0 /* 81 */:
                return "Folk";
            case q28.S0 /* 82 */:
                return "Folk-Rock";
            case q28.T0 /* 83 */:
                return "National Folk";
            case q28.U0 /* 84 */:
                return "Swing";
            case q28.V0 /* 85 */:
                return "Fast Fusion";
            case q28.W0 /* 86 */:
                return "Bebop";
            case q28.X0 /* 87 */:
                return "Latin";
            case q28.Y0 /* 88 */:
                return "Revival";
            case q28.Z0 /* 89 */:
                return "Celtic";
            case q28.a1 /* 90 */:
                return "Bluegrass";
            case q28.b1 /* 91 */:
                return "Avantgarde";
            case q28.c1 /* 92 */:
                return "Gothic Rock";
            case q28.d1 /* 93 */:
                return "Progressive Rock";
            case q28.e1 /* 94 */:
                return "Psychedelic Rock";
            case q28.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case q28.h1 /* 97 */:
                return "Big Band";
            case q28.i1 /* 98 */:
                return "Chorus";
            case q28.j1 /* 99 */:
                return "Easy Listening";
            case q28.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case q28.m1 /* 102 */:
                return "Speech";
            case q28.n1 /* 103 */:
                return "Chanson";
            case q28.o1 /* 104 */:
                return "Opera";
            case q28.p1 /* 105 */:
                return "Chamber Music";
            case q28.q1 /* 106 */:
                return "Sonata";
            case q28.r1 /* 107 */:
                return "Symphony";
            case q28.s1 /* 108 */:
                return "Booty Bass";
            case q28.t1 /* 109 */:
                return "Primus";
            case q28.u1 /* 110 */:
                return "Porn Groove";
            case q28.v1 /* 111 */:
                return "Satire";
            case q28.w1 /* 112 */:
                return "Slow Jam";
            case q28.x1 /* 113 */:
                return "Club";
            case q28.y1 /* 114 */:
                return "Tango";
            case q28.z1 /* 115 */:
                return "Samba";
            case q28.A1 /* 116 */:
                return "Folklore";
            case q28.B1 /* 117 */:
                return "Ballad";
            case q28.C1 /* 118 */:
                return "Power Ballad";
            case q28.D1 /* 119 */:
                return "Rhythmic Soul";
            case q28.E1 /* 120 */:
                return "Freestyle";
            case q28.F1 /* 121 */:
                return "Duet";
            case q28.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case q28.H1 /* 124 */:
                return "A capella";
            case q28.I1 /* 125 */:
                return "Euro-House";
            case q28.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static int i(ht4 ht4Var, int i) {
        return ht4Var.c(ht4Var.getMeasuredWidth()) + i;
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
        textView.setText(oo6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, bqd bqdVar, int i2, float f) {
        hrd.X(textView, i, bqdVar);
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
