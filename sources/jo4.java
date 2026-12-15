// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class jo4 {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) / f3) + f4;
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(u06 u06Var, boolean z) {
        ((View) u06Var).setVisibility(z ? 4 : 0);
    }

    public static int b(int i) {
        int[] G = ft8.G(uv7.J1);
        if (i < 0 || i >= G.length) {
            return 0;
        }
        return G[i];
    }

    public static final boolean c(int i) {
        return i == 3 || i == 4;
    }

    public static int d(float f, int i) {
        return Math.round(Math.max(0.0f, Math.min(1.0f, f)) * i);
    }

    public static /* synthetic */ String e(int i) {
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
            case uv7.S /* 30 */:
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
            case uv7.n0 /* 51 */:
                return "Darkwave";
            case uv7.o0 /* 52 */:
                return "Techno-Industrial";
            case uv7.p0 /* 53 */:
                return "Electronic";
            case uv7.q0 /* 54 */:
                return "Pop-Folk";
            case uv7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case uv7.t0 /* 57 */:
                return "Southern Rock";
            case uv7.u0 /* 58 */:
                return "Comedy";
            case uv7.v0 /* 59 */:
                return "Cult";
            case uv7.w0 /* 60 */:
                return "Gangsta";
            case uv7.x0 /* 61 */:
                return "Top 40";
            case uv7.y0 /* 62 */:
                return "Christian Rap";
            case uv7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case uv7.C0 /* 66 */:
                return "Cabaret";
            case uv7.D0 /* 67 */:
                return "New Wave";
            case uv7.E0 /* 68 */:
                return "Psychadelic";
            case uv7.F0 /* 69 */:
                return "Rave";
            case uv7.G0 /* 70 */:
                return "Showtunes";
            case uv7.H0 /* 71 */:
                return "Trailer";
            case uv7.I0 /* 72 */:
                return "Lo-Fi";
            case uv7.J0 /* 73 */:
                return "Tribal";
            case uv7.K0 /* 74 */:
                return "Acid Punk";
            case uv7.L0 /* 75 */:
                return "Acid Jazz";
            case uv7.M0 /* 76 */:
                return "Polka";
            case uv7.N0 /* 77 */:
                return "Retro";
            case uv7.O0 /* 78 */:
                return "Musical";
            case uv7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case uv7.R0 /* 81 */:
                return "Folk";
            case uv7.S0 /* 82 */:
                return "Folk-Rock";
            case uv7.T0 /* 83 */:
                return "National Folk";
            case uv7.U0 /* 84 */:
                return "Swing";
            case uv7.V0 /* 85 */:
                return "Fast Fusion";
            case uv7.W0 /* 86 */:
                return "Bebop";
            case uv7.X0 /* 87 */:
                return "Latin";
            case uv7.Y0 /* 88 */:
                return "Revival";
            case uv7.Z0 /* 89 */:
                return "Celtic";
            case uv7.a1 /* 90 */:
                return "Bluegrass";
            case uv7.b1 /* 91 */:
                return "Avantgarde";
            case uv7.c1 /* 92 */:
                return "Gothic Rock";
            case uv7.d1 /* 93 */:
                return "Progressive Rock";
            case uv7.e1 /* 94 */:
                return "Psychedelic Rock";
            case uv7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case uv7.h1 /* 97 */:
                return "Big Band";
            case uv7.i1 /* 98 */:
                return "Chorus";
            case uv7.j1 /* 99 */:
                return "Easy Listening";
            case uv7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case uv7.m1 /* 102 */:
                return "Speech";
            case uv7.n1 /* 103 */:
                return "Chanson";
            case uv7.o1 /* 104 */:
                return "Opera";
            case uv7.p1 /* 105 */:
                return "Chamber Music";
            case uv7.q1 /* 106 */:
                return "Sonata";
            case uv7.r1 /* 107 */:
                return "Symphony";
            case uv7.s1 /* 108 */:
                return "Booty Bass";
            case uv7.t1 /* 109 */:
                return "Primus";
            case uv7.u1 /* 110 */:
                return "Porn Groove";
            case uv7.v1 /* 111 */:
                return "Satire";
            case uv7.w1 /* 112 */:
                return "Slow Jam";
            case uv7.x1 /* 113 */:
                return "Club";
            case uv7.y1 /* 114 */:
                return "Tango";
            case uv7.z1 /* 115 */:
                return "Samba";
            case uv7.A1 /* 116 */:
                return "Folklore";
            case uv7.B1 /* 117 */:
                return "Ballad";
            case uv7.C1 /* 118 */:
                return "Power Ballad";
            case uv7.D1 /* 119 */:
                return "Rhythmic Soul";
            case uv7.E1 /* 120 */:
                return "Freestyle";
            case uv7.F1 /* 121 */:
                return "Duet";
            case uv7.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case uv7.H1 /* 124 */:
                return "A capella";
            case uv7.I1 /* 125 */:
                return "Euro-House";
            case uv7.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f + f2) / f3) + f4;
    }

    public static int g(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(Integer.valueOf(i));
        return i2 + i3;
    }

    public static int h(ro4 ro4Var, int i) {
        return ro4Var.c(ro4Var.getMeasuredWidth()) + i;
    }

    public static int i(Float f, float f2) {
        return bm.M(f.floatValue() * f2);
    }

    public static Bundle j(int i, String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        bundle.putInt(str2, i);
        return bundle;
    }

    public static ImageView k(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i);
        return imageView;
    }

    public static Object l(int i, ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - i);
    }

    public static String m(int i, int i2, String str) {
        return i + str + i2;
    }

    public static String n(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String o(String str, String str2) {
        return str + str2;
    }

    public static String p(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String q(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static StringBuilder r(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static ArrayList s(wo6 wo6Var, long j) {
        ArrayList arrayList = new ArrayList();
        wo6Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList t(db7 db7Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(db7Var);
        return arrayList;
    }

    public static void u(float f, int i, int i2, TextView textView, String str) {
        textView.setText(ki6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static float w(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) / f3);
    }

    public static String x(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static float y(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }
}
