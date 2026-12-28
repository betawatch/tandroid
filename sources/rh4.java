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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class rh4 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    public static float[] a(ls6 ls6Var, long j) {
        float[] fArr = new float[9];
        ls6Var.a().getValues(fArr);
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
    public static void b(f16 f16Var, boolean z) {
        ((View) f16Var).setVisibility(z ? 4 : 0);
    }

    public static mf3 c(ls6 ls6Var, Context context, boolean z) {
        oh9 u = dv5.u(ls6Var);
        oh9 oh9Var = oh9.e;
        oh9 oh9Var2 = mf3.w;
        return new mf3(mf3.k(context, R.raw.vertex_shader_transformation_es2, oh9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), dv5.q(u), dv5.q(oh9Var), z);
    }

    public static int d(int i) {
        int[] G = vs8.G(yv7.J1);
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
            case yv7.S /* 30 */:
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
            case yv7.n0 /* 51 */:
                return "Darkwave";
            case yv7.o0 /* 52 */:
                return "Techno-Industrial";
            case yv7.p0 /* 53 */:
                return "Electronic";
            case yv7.q0 /* 54 */:
                return "Pop-Folk";
            case yv7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case yv7.t0 /* 57 */:
                return "Southern Rock";
            case yv7.u0 /* 58 */:
                return "Comedy";
            case yv7.v0 /* 59 */:
                return "Cult";
            case yv7.w0 /* 60 */:
                return "Gangsta";
            case yv7.x0 /* 61 */:
                return "Top 40";
            case yv7.y0 /* 62 */:
                return "Christian Rap";
            case yv7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case yv7.C0 /* 66 */:
                return "Cabaret";
            case yv7.D0 /* 67 */:
                return "New Wave";
            case yv7.E0 /* 68 */:
                return "Psychadelic";
            case yv7.F0 /* 69 */:
                return "Rave";
            case yv7.G0 /* 70 */:
                return "Showtunes";
            case yv7.H0 /* 71 */:
                return "Trailer";
            case yv7.I0 /* 72 */:
                return "Lo-Fi";
            case yv7.J0 /* 73 */:
                return "Tribal";
            case yv7.K0 /* 74 */:
                return "Acid Punk";
            case yv7.L0 /* 75 */:
                return "Acid Jazz";
            case yv7.M0 /* 76 */:
                return "Polka";
            case yv7.N0 /* 77 */:
                return "Retro";
            case yv7.O0 /* 78 */:
                return "Musical";
            case yv7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case yv7.R0 /* 81 */:
                return "Folk";
            case yv7.S0 /* 82 */:
                return "Folk-Rock";
            case yv7.T0 /* 83 */:
                return "National Folk";
            case yv7.U0 /* 84 */:
                return "Swing";
            case yv7.V0 /* 85 */:
                return "Fast Fusion";
            case yv7.W0 /* 86 */:
                return "Bebop";
            case yv7.X0 /* 87 */:
                return "Latin";
            case yv7.Y0 /* 88 */:
                return "Revival";
            case yv7.Z0 /* 89 */:
                return "Celtic";
            case yv7.a1 /* 90 */:
                return "Bluegrass";
            case yv7.b1 /* 91 */:
                return "Avantgarde";
            case yv7.c1 /* 92 */:
                return "Gothic Rock";
            case yv7.d1 /* 93 */:
                return "Progressive Rock";
            case yv7.e1 /* 94 */:
                return "Psychedelic Rock";
            case yv7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case yv7.h1 /* 97 */:
                return "Big Band";
            case yv7.i1 /* 98 */:
                return "Chorus";
            case yv7.j1 /* 99 */:
                return "Easy Listening";
            case yv7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case yv7.m1 /* 102 */:
                return "Speech";
            case yv7.n1 /* 103 */:
                return "Chanson";
            case yv7.o1 /* 104 */:
                return "Opera";
            case yv7.p1 /* 105 */:
                return "Chamber Music";
            case yv7.q1 /* 106 */:
                return "Sonata";
            case yv7.r1 /* 107 */:
                return "Symphony";
            case yv7.s1 /* 108 */:
                return "Booty Bass";
            case yv7.t1 /* 109 */:
                return "Primus";
            case yv7.u1 /* 110 */:
                return "Porn Groove";
            case yv7.v1 /* 111 */:
                return "Satire";
            case yv7.w1 /* 112 */:
                return "Slow Jam";
            case yv7.x1 /* 113 */:
                return "Club";
            case yv7.y1 /* 114 */:
                return "Tango";
            case yv7.z1 /* 115 */:
                return "Samba";
            case yv7.A1 /* 116 */:
                return "Folklore";
            case yv7.B1 /* 117 */:
                return "Ballad";
            case yv7.C1 /* 118 */:
                return "Power Ballad";
            case yv7.D1 /* 119 */:
                return "Rhythmic Soul";
            case yv7.E1 /* 120 */:
                return "Freestyle";
            case yv7.F1 /* 121 */:
                return "Duet";
            case yv7.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case yv7.H1 /* 124 */:
                return "A capella";
            case yv7.I1 /* 125 */:
                return "Euro-House";
            case yv7.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static int i(kp4 kp4Var, int i) {
        return kp4Var.c(kp4Var.getMeasuredWidth()) + i;
    }

    public static int j(Float f, float f2) {
        return nm.M(f.floatValue() * f2);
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
        textView.setText(ki6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, wie wieVar, int i2, float f) {
        cke.X(textView, i, wieVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(nm.o());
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
