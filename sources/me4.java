// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class me4 {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(fv5 fv5Var, boolean z) {
        ((View) fv5Var).setVisibility(z ? 4 : 0);
    }

    public static int b(int i) {
        int[] G = km8.G(ep7.J1);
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
            case ep7.S /* 30 */:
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
            case ep7.n0 /* 51 */:
                return "Darkwave";
            case ep7.o0 /* 52 */:
                return "Techno-Industrial";
            case ep7.p0 /* 53 */:
                return "Electronic";
            case ep7.q0 /* 54 */:
                return "Pop-Folk";
            case ep7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case ep7.t0 /* 57 */:
                return "Southern Rock";
            case ep7.u0 /* 58 */:
                return "Comedy";
            case ep7.v0 /* 59 */:
                return "Cult";
            case ep7.w0 /* 60 */:
                return "Gangsta";
            case ep7.x0 /* 61 */:
                return "Top 40";
            case ep7.y0 /* 62 */:
                return "Christian Rap";
            case ep7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case ep7.C0 /* 66 */:
                return "Cabaret";
            case ep7.D0 /* 67 */:
                return "New Wave";
            case ep7.E0 /* 68 */:
                return "Psychadelic";
            case ep7.F0 /* 69 */:
                return "Rave";
            case ep7.G0 /* 70 */:
                return "Showtunes";
            case ep7.H0 /* 71 */:
                return "Trailer";
            case ep7.I0 /* 72 */:
                return "Lo-Fi";
            case ep7.J0 /* 73 */:
                return "Tribal";
            case ep7.K0 /* 74 */:
                return "Acid Punk";
            case ep7.L0 /* 75 */:
                return "Acid Jazz";
            case ep7.M0 /* 76 */:
                return "Polka";
            case ep7.N0 /* 77 */:
                return "Retro";
            case ep7.O0 /* 78 */:
                return "Musical";
            case ep7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case ep7.R0 /* 81 */:
                return "Folk";
            case ep7.S0 /* 82 */:
                return "Folk-Rock";
            case ep7.T0 /* 83 */:
                return "National Folk";
            case ep7.U0 /* 84 */:
                return "Swing";
            case ep7.V0 /* 85 */:
                return "Fast Fusion";
            case ep7.W0 /* 86 */:
                return "Bebop";
            case ep7.X0 /* 87 */:
                return "Latin";
            case ep7.Y0 /* 88 */:
                return "Revival";
            case ep7.Z0 /* 89 */:
                return "Celtic";
            case ep7.a1 /* 90 */:
                return "Bluegrass";
            case ep7.b1 /* 91 */:
                return "Avantgarde";
            case ep7.c1 /* 92 */:
                return "Gothic Rock";
            case ep7.d1 /* 93 */:
                return "Progressive Rock";
            case ep7.e1 /* 94 */:
                return "Psychedelic Rock";
            case ep7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case ep7.h1 /* 97 */:
                return "Big Band";
            case ep7.i1 /* 98 */:
                return "Chorus";
            case ep7.j1 /* 99 */:
                return "Easy Listening";
            case ep7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case ep7.m1 /* 102 */:
                return "Speech";
            case ep7.n1 /* 103 */:
                return "Chanson";
            case ep7.o1 /* 104 */:
                return "Opera";
            case ep7.p1 /* 105 */:
                return "Chamber Music";
            case ep7.q1 /* 106 */:
                return "Sonata";
            case ep7.r1 /* 107 */:
                return "Symphony";
            case ep7.s1 /* 108 */:
                return "Booty Bass";
            case ep7.t1 /* 109 */:
                return "Primus";
            case ep7.u1 /* 110 */:
                return "Porn Groove";
            case ep7.v1 /* 111 */:
                return "Satire";
            case ep7.w1 /* 112 */:
                return "Slow Jam";
            case ep7.x1 /* 113 */:
                return "Club";
            case ep7.y1 /* 114 */:
                return "Tango";
            case ep7.z1 /* 115 */:
                return "Samba";
            case ep7.A1 /* 116 */:
                return "Folklore";
            case ep7.B1 /* 117 */:
                return "Ballad";
            case ep7.C1 /* 118 */:
                return "Power Ballad";
            case ep7.D1 /* 119 */:
                return "Rhythmic Soul";
            case ep7.E1 /* 120 */:
                return "Freestyle";
            case 121:
                return "Duet";
            case ep7.F1 /* 122 */:
                return "Punk Rock";
            case ep7.G1 /* 123 */:
                return "Drum Solo";
            case ep7.H1 /* 124 */:
                return "A capella";
            case ep7.I1 /* 125 */:
                return "Euro-House";
            case ep7.J1 /* 126 */:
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

    public static int h(pl4 pl4Var, int i) {
        return pl4Var.c(pl4Var.getMeasuredWidth()) + i;
    }

    public static int i(Float f, float f2) {
        return gl.M(f.floatValue() * f2);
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

    public static ArrayList s(ej6 ej6Var, long j) {
        ArrayList arrayList = new ArrayList();
        ej6Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList t(y57 y57Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(y57Var);
        return arrayList;
    }

    public static void u(float f, int i, int i2, TextView textView, String str) {
        textView.setText(sc6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void v(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void w(TextView textView, int i, kqb kqbVar, int i2, float f) {
        nrb.X(textView, i, kqbVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(gl.o());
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
