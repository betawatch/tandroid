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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract /* synthetic */ class sh4 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    public static float[] a(st6 st6Var, long j) {
        float[] fArr = new float[9];
        st6Var.a().getValues(fArr);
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
    public static void b(g16 g16Var, boolean z) {
        ((View) g16Var).setVisibility(z ? 4 : 0);
    }

    public static nf3 c(st6 st6Var, Context context, boolean z) {
        gj9 u = fv5.u(st6Var);
        gj9 gj9Var = gj9.e;
        gj9 gj9Var2 = nf3.w;
        return new nf3(nf3.k(context, R.raw.vertex_shader_transformation_es2, gj9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), fv5.q(u), fv5.q(gj9Var), z);
    }

    public static int d(int i) {
        int[] G = nu8.G(ex7.J1);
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
            case ex7.S /* 30 */:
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
            case ex7.n0 /* 51 */:
                return "Darkwave";
            case ex7.o0 /* 52 */:
                return "Techno-Industrial";
            case ex7.p0 /* 53 */:
                return "Electronic";
            case ex7.q0 /* 54 */:
                return "Pop-Folk";
            case ex7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case ex7.t0 /* 57 */:
                return "Southern Rock";
            case ex7.u0 /* 58 */:
                return "Comedy";
            case ex7.v0 /* 59 */:
                return "Cult";
            case ex7.w0 /* 60 */:
                return "Gangsta";
            case ex7.x0 /* 61 */:
                return "Top 40";
            case ex7.y0 /* 62 */:
                return "Christian Rap";
            case ex7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case ex7.C0 /* 66 */:
                return "Cabaret";
            case ex7.D0 /* 67 */:
                return "New Wave";
            case ex7.E0 /* 68 */:
                return "Psychadelic";
            case ex7.F0 /* 69 */:
                return "Rave";
            case ex7.G0 /* 70 */:
                return "Showtunes";
            case ex7.H0 /* 71 */:
                return "Trailer";
            case ex7.I0 /* 72 */:
                return "Lo-Fi";
            case ex7.J0 /* 73 */:
                return "Tribal";
            case ex7.K0 /* 74 */:
                return "Acid Punk";
            case ex7.L0 /* 75 */:
                return "Acid Jazz";
            case ex7.M0 /* 76 */:
                return "Polka";
            case ex7.N0 /* 77 */:
                return "Retro";
            case ex7.O0 /* 78 */:
                return "Musical";
            case ex7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case ex7.R0 /* 81 */:
                return "Folk";
            case ex7.S0 /* 82 */:
                return "Folk-Rock";
            case ex7.T0 /* 83 */:
                return "National Folk";
            case ex7.U0 /* 84 */:
                return "Swing";
            case ex7.V0 /* 85 */:
                return "Fast Fusion";
            case ex7.W0 /* 86 */:
                return "Bebop";
            case ex7.X0 /* 87 */:
                return "Latin";
            case ex7.Y0 /* 88 */:
                return "Revival";
            case ex7.Z0 /* 89 */:
                return "Celtic";
            case ex7.a1 /* 90 */:
                return "Bluegrass";
            case ex7.b1 /* 91 */:
                return "Avantgarde";
            case ex7.c1 /* 92 */:
                return "Gothic Rock";
            case ex7.d1 /* 93 */:
                return "Progressive Rock";
            case ex7.e1 /* 94 */:
                return "Psychedelic Rock";
            case ex7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case ex7.h1 /* 97 */:
                return "Big Band";
            case ex7.i1 /* 98 */:
                return "Chorus";
            case ex7.j1 /* 99 */:
                return "Easy Listening";
            case ex7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case ex7.m1 /* 102 */:
                return "Speech";
            case ex7.n1 /* 103 */:
                return "Chanson";
            case ex7.o1 /* 104 */:
                return "Opera";
            case ex7.p1 /* 105 */:
                return "Chamber Music";
            case ex7.q1 /* 106 */:
                return "Sonata";
            case ex7.r1 /* 107 */:
                return "Symphony";
            case ex7.s1 /* 108 */:
                return "Booty Bass";
            case ex7.t1 /* 109 */:
                return "Primus";
            case ex7.u1 /* 110 */:
                return "Porn Groove";
            case ex7.v1 /* 111 */:
                return "Satire";
            case ex7.w1 /* 112 */:
                return "Slow Jam";
            case ex7.x1 /* 113 */:
                return "Club";
            case ex7.y1 /* 114 */:
                return "Tango";
            case ex7.z1 /* 115 */:
                return "Samba";
            case ex7.A1 /* 116 */:
                return "Folklore";
            case ex7.B1 /* 117 */:
                return "Ballad";
            case ex7.C1 /* 118 */:
                return "Power Ballad";
            case ex7.D1 /* 119 */:
                return "Rhythmic Soul";
            case ex7.E1 /* 120 */:
                return "Freestyle";
            case ex7.F1 /* 121 */:
                return "Duet";
            case ex7.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case ex7.H1 /* 124 */:
                return "A capella";
            case ex7.I1 /* 125 */:
                return "Euro-House";
            case ex7.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static int i(lp4 lp4Var, int i) {
        return lp4Var.c(lp4Var.getMeasuredWidth()) + i;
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
        textView.setText(fj6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, ule uleVar, int i2, float f) {
        ane.X(textView, i, uleVar);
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
