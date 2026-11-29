// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class te4 {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(aw5 aw5Var, boolean z) {
        ((View) aw5Var).setVisibility(z ? 4 : 0);
    }

    public static int b(int i) {
        int[] G = um8.G(op7.J1);
        if (i < 0 || i >= G.length) {
            return 0;
        }
        return G[i];
    }

    public static final boolean c(int i) {
        return i == 3 || i == 4;
    }

    public static /* synthetic */ String d(int i) {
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
            case op7.S /* 30 */:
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
            case op7.n0 /* 51 */:
                return "Darkwave";
            case op7.o0 /* 52 */:
                return "Techno-Industrial";
            case op7.p0 /* 53 */:
                return "Electronic";
            case op7.q0 /* 54 */:
                return "Pop-Folk";
            case op7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case op7.t0 /* 57 */:
                return "Southern Rock";
            case op7.u0 /* 58 */:
                return "Comedy";
            case op7.v0 /* 59 */:
                return "Cult";
            case op7.w0 /* 60 */:
                return "Gangsta";
            case op7.x0 /* 61 */:
                return "Top 40";
            case op7.y0 /* 62 */:
                return "Christian Rap";
            case op7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case op7.C0 /* 66 */:
                return "Cabaret";
            case op7.D0 /* 67 */:
                return "New Wave";
            case op7.E0 /* 68 */:
                return "Psychadelic";
            case op7.F0 /* 69 */:
                return "Rave";
            case op7.G0 /* 70 */:
                return "Showtunes";
            case op7.H0 /* 71 */:
                return "Trailer";
            case op7.I0 /* 72 */:
                return "Lo-Fi";
            case op7.J0 /* 73 */:
                return "Tribal";
            case op7.K0 /* 74 */:
                return "Acid Punk";
            case op7.L0 /* 75 */:
                return "Acid Jazz";
            case op7.M0 /* 76 */:
                return "Polka";
            case op7.N0 /* 77 */:
                return "Retro";
            case op7.O0 /* 78 */:
                return "Musical";
            case op7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case op7.R0 /* 81 */:
                return "Folk";
            case op7.S0 /* 82 */:
                return "Folk-Rock";
            case op7.T0 /* 83 */:
                return "National Folk";
            case op7.U0 /* 84 */:
                return "Swing";
            case op7.V0 /* 85 */:
                return "Fast Fusion";
            case op7.W0 /* 86 */:
                return "Bebop";
            case op7.X0 /* 87 */:
                return "Latin";
            case op7.Y0 /* 88 */:
                return "Revival";
            case op7.Z0 /* 89 */:
                return "Celtic";
            case op7.a1 /* 90 */:
                return "Bluegrass";
            case op7.b1 /* 91 */:
                return "Avantgarde";
            case op7.c1 /* 92 */:
                return "Gothic Rock";
            case op7.d1 /* 93 */:
                return "Progressive Rock";
            case op7.e1 /* 94 */:
                return "Psychedelic Rock";
            case op7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case op7.h1 /* 97 */:
                return "Big Band";
            case op7.i1 /* 98 */:
                return "Chorus";
            case op7.j1 /* 99 */:
                return "Easy Listening";
            case op7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case op7.m1 /* 102 */:
                return "Speech";
            case op7.n1 /* 103 */:
                return "Chanson";
            case op7.o1 /* 104 */:
                return "Opera";
            case op7.p1 /* 105 */:
                return "Chamber Music";
            case op7.q1 /* 106 */:
                return "Sonata";
            case op7.r1 /* 107 */:
                return "Symphony";
            case op7.s1 /* 108 */:
                return "Booty Bass";
            case op7.t1 /* 109 */:
                return "Primus";
            case op7.u1 /* 110 */:
                return "Porn Groove";
            case op7.v1 /* 111 */:
                return "Satire";
            case op7.w1 /* 112 */:
                return "Slow Jam";
            case op7.x1 /* 113 */:
                return "Club";
            case op7.y1 /* 114 */:
                return "Tango";
            case op7.z1 /* 115 */:
                return "Samba";
            case op7.A1 /* 116 */:
                return "Folklore";
            case op7.B1 /* 117 */:
                return "Ballad";
            case op7.C1 /* 118 */:
                return "Power Ballad";
            case op7.D1 /* 119 */:
                return "Rhythmic Soul";
            case op7.E1 /* 120 */:
                return "Freestyle";
            case 121:
                return "Duet";
            case op7.F1 /* 122 */:
                return "Punk Rock";
            case op7.G1 /* 123 */:
                return "Drum Solo";
            case op7.H1 /* 124 */:
                return "A capella";
            case op7.I1 /* 125 */:
                return "Euro-House";
            case op7.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float e(float f, float f2, float f3, float f4) {
        return ((f + f2) / f3) + f4;
    }

    public static int f(int i, int i2, int i3, int i4) {
        return ((i - i2) - i3) - i4;
    }

    public static int g(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(Integer.valueOf(i));
        return i2 + i3;
    }

    public static int h(xl4 xl4Var, int i) {
        return xl4Var.c(xl4Var.getMeasuredWidth()) + i;
    }

    public static int i(Float f, float f2) {
        return hm.L(f.floatValue() * f2);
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

    public static ArrayList s(zj6 zj6Var, long j) {
        ArrayList arrayList = new ArrayList();
        zj6Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList t(s67 s67Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(s67Var);
        return arrayList;
    }

    public static void u(float f, int i, int i2, TextView textView, String str) {
        textView.setText(nd6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, wqb wqbVar, int i2, float f) {
        asb.X(textView, i, wqbVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(hm.o());
    }

    public static float x(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) / f3);
    }

    public static String y(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static float z(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }
}
