// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class go4 {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) / f3) + f4;
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(p06 p06Var, boolean z) {
        ((View) p06Var).setVisibility(z ? 4 : 0);
    }

    public static int b(int i) {
        int[] G = zs8.G(ov7.J1);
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
            case ov7.S /* 30 */:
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
            case ov7.n0 /* 51 */:
                return "Darkwave";
            case ov7.o0 /* 52 */:
                return "Techno-Industrial";
            case ov7.p0 /* 53 */:
                return "Electronic";
            case ov7.q0 /* 54 */:
                return "Pop-Folk";
            case ov7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case ov7.t0 /* 57 */:
                return "Southern Rock";
            case ov7.u0 /* 58 */:
                return "Comedy";
            case ov7.v0 /* 59 */:
                return "Cult";
            case ov7.w0 /* 60 */:
                return "Gangsta";
            case ov7.x0 /* 61 */:
                return "Top 40";
            case ov7.y0 /* 62 */:
                return "Christian Rap";
            case ov7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case ov7.C0 /* 66 */:
                return "Cabaret";
            case ov7.D0 /* 67 */:
                return "New Wave";
            case ov7.E0 /* 68 */:
                return "Psychadelic";
            case ov7.F0 /* 69 */:
                return "Rave";
            case ov7.G0 /* 70 */:
                return "Showtunes";
            case ov7.H0 /* 71 */:
                return "Trailer";
            case ov7.I0 /* 72 */:
                return "Lo-Fi";
            case ov7.J0 /* 73 */:
                return "Tribal";
            case ov7.K0 /* 74 */:
                return "Acid Punk";
            case ov7.L0 /* 75 */:
                return "Acid Jazz";
            case ov7.M0 /* 76 */:
                return "Polka";
            case ov7.N0 /* 77 */:
                return "Retro";
            case ov7.O0 /* 78 */:
                return "Musical";
            case ov7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case ov7.R0 /* 81 */:
                return "Folk";
            case ov7.S0 /* 82 */:
                return "Folk-Rock";
            case ov7.T0 /* 83 */:
                return "National Folk";
            case ov7.U0 /* 84 */:
                return "Swing";
            case ov7.V0 /* 85 */:
                return "Fast Fusion";
            case ov7.W0 /* 86 */:
                return "Bebop";
            case ov7.X0 /* 87 */:
                return "Latin";
            case ov7.Y0 /* 88 */:
                return "Revival";
            case ov7.Z0 /* 89 */:
                return "Celtic";
            case ov7.a1 /* 90 */:
                return "Bluegrass";
            case ov7.b1 /* 91 */:
                return "Avantgarde";
            case ov7.c1 /* 92 */:
                return "Gothic Rock";
            case ov7.d1 /* 93 */:
                return "Progressive Rock";
            case ov7.e1 /* 94 */:
                return "Psychedelic Rock";
            case ov7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case ov7.h1 /* 97 */:
                return "Big Band";
            case ov7.i1 /* 98 */:
                return "Chorus";
            case ov7.j1 /* 99 */:
                return "Easy Listening";
            case ov7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case ov7.m1 /* 102 */:
                return "Speech";
            case ov7.n1 /* 103 */:
                return "Chanson";
            case ov7.o1 /* 104 */:
                return "Opera";
            case ov7.p1 /* 105 */:
                return "Chamber Music";
            case ov7.q1 /* 106 */:
                return "Sonata";
            case ov7.r1 /* 107 */:
                return "Symphony";
            case ov7.s1 /* 108 */:
                return "Booty Bass";
            case ov7.t1 /* 109 */:
                return "Primus";
            case ov7.u1 /* 110 */:
                return "Porn Groove";
            case ov7.v1 /* 111 */:
                return "Satire";
            case ov7.w1 /* 112 */:
                return "Slow Jam";
            case ov7.x1 /* 113 */:
                return "Club";
            case ov7.y1 /* 114 */:
                return "Tango";
            case ov7.z1 /* 115 */:
                return "Samba";
            case ov7.A1 /* 116 */:
                return "Folklore";
            case ov7.B1 /* 117 */:
                return "Ballad";
            case ov7.C1 /* 118 */:
                return "Power Ballad";
            case ov7.D1 /* 119 */:
                return "Rhythmic Soul";
            case ov7.E1 /* 120 */:
                return "Freestyle";
            case ov7.F1 /* 121 */:
                return "Duet";
            case ov7.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case ov7.H1 /* 124 */:
                return "A capella";
            case ov7.I1 /* 125 */:
                return "Euro-House";
            case ov7.J1 /* 126 */:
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

    public static int h(oo4 oo4Var, int i) {
        return oo4Var.c(oo4Var.getMeasuredWidth()) + i;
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

    public static ArrayList s(ro6 ro6Var, long j) {
        ArrayList arrayList = new ArrayList();
        ro6Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList t(xa7 xa7Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(xa7Var);
        return arrayList;
    }

    public static void u(float f, int i, int i2, TextView textView, String str) {
        textView.setText(fi6.M0(i, str));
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
