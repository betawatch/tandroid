// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class of4 {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static /* synthetic */ String B(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "FROSTED_FILTERED" : "FROSTED_GLASS" : "GLASS" : "BLURRED";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(vx5 vx5Var, boolean z) {
        ((View) vx5Var).setVisibility(z ? 4 : 0);
    }

    public static wd3 b(xp6 xp6Var, Context context, boolean z) {
        wd9 u = vr5.u(xp6Var);
        wd9 wd9Var = wd9.e;
        wd9 wd9Var2 = wd3.w;
        return new wd3(wd3.k(context, R.raw.vertex_shader_transformation_es2, wd9Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), vr5.q(u), vr5.q(wd9Var), z);
    }

    public static int c(int i) {
        int[] G = qp8.G(ws7.J1);
        if (i < 0 || i >= G.length) {
            return 0;
        }
        return G[i];
    }

    public static final boolean d(int i) {
        return i == 3 || i == 4;
    }

    public static int e(float f, int i) {
        return Math.round(Math.max(0.0f, Math.min(1.0f, f)) * i);
    }

    public static /* synthetic */ String f(int i) {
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
            case ws7.S /* 30 */:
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
            case ws7.n0 /* 51 */:
                return "Darkwave";
            case ws7.o0 /* 52 */:
                return "Techno-Industrial";
            case ws7.p0 /* 53 */:
                return "Electronic";
            case ws7.q0 /* 54 */:
                return "Pop-Folk";
            case ws7.r0 /* 55 */:
                return "Eurodance";
            case 56:
                return "Dream";
            case ws7.t0 /* 57 */:
                return "Southern Rock";
            case ws7.u0 /* 58 */:
                return "Comedy";
            case ws7.v0 /* 59 */:
                return "Cult";
            case ws7.w0 /* 60 */:
                return "Gangsta";
            case ws7.x0 /* 61 */:
                return "Top 40";
            case ws7.y0 /* 62 */:
                return "Christian Rap";
            case ws7.z0 /* 63 */:
                return "Pop/Funk";
            case 64:
                return "Jungle";
            case 65:
                return "Native American";
            case ws7.C0 /* 66 */:
                return "Cabaret";
            case ws7.D0 /* 67 */:
                return "New Wave";
            case ws7.E0 /* 68 */:
                return "Psychadelic";
            case ws7.F0 /* 69 */:
                return "Rave";
            case ws7.G0 /* 70 */:
                return "Showtunes";
            case ws7.H0 /* 71 */:
                return "Trailer";
            case ws7.I0 /* 72 */:
                return "Lo-Fi";
            case ws7.J0 /* 73 */:
                return "Tribal";
            case ws7.K0 /* 74 */:
                return "Acid Punk";
            case ws7.L0 /* 75 */:
                return "Acid Jazz";
            case ws7.M0 /* 76 */:
                return "Polka";
            case ws7.N0 /* 77 */:
                return "Retro";
            case ws7.O0 /* 78 */:
                return "Musical";
            case ws7.P0 /* 79 */:
                return "Rock & Roll";
            case 80:
                return "Hard Rock";
            case ws7.R0 /* 81 */:
                return "Folk";
            case ws7.S0 /* 82 */:
                return "Folk-Rock";
            case ws7.T0 /* 83 */:
                return "National Folk";
            case ws7.U0 /* 84 */:
                return "Swing";
            case ws7.V0 /* 85 */:
                return "Fast Fusion";
            case ws7.W0 /* 86 */:
                return "Bebop";
            case ws7.X0 /* 87 */:
                return "Latin";
            case ws7.Y0 /* 88 */:
                return "Revival";
            case ws7.Z0 /* 89 */:
                return "Celtic";
            case ws7.a1 /* 90 */:
                return "Bluegrass";
            case ws7.b1 /* 91 */:
                return "Avantgarde";
            case ws7.c1 /* 92 */:
                return "Gothic Rock";
            case ws7.d1 /* 93 */:
                return "Progressive Rock";
            case ws7.e1 /* 94 */:
                return "Psychedelic Rock";
            case ws7.f1 /* 95 */:
                return "Symphonic Rock";
            case 96:
                return "Slow Rock";
            case ws7.h1 /* 97 */:
                return "Big Band";
            case ws7.i1 /* 98 */:
                return "Chorus";
            case ws7.j1 /* 99 */:
                return "Easy Listening";
            case ws7.k1 /* 100 */:
                return "Acoustic";
            case 101:
                return "Humour";
            case ws7.m1 /* 102 */:
                return "Speech";
            case ws7.n1 /* 103 */:
                return "Chanson";
            case ws7.o1 /* 104 */:
                return "Opera";
            case ws7.p1 /* 105 */:
                return "Chamber Music";
            case ws7.q1 /* 106 */:
                return "Sonata";
            case ws7.r1 /* 107 */:
                return "Symphony";
            case ws7.s1 /* 108 */:
                return "Booty Bass";
            case ws7.t1 /* 109 */:
                return "Primus";
            case ws7.u1 /* 110 */:
                return "Porn Groove";
            case ws7.v1 /* 111 */:
                return "Satire";
            case ws7.w1 /* 112 */:
                return "Slow Jam";
            case ws7.x1 /* 113 */:
                return "Club";
            case ws7.y1 /* 114 */:
                return "Tango";
            case ws7.z1 /* 115 */:
                return "Samba";
            case ws7.A1 /* 116 */:
                return "Folklore";
            case ws7.B1 /* 117 */:
                return "Ballad";
            case ws7.C1 /* 118 */:
                return "Power Ballad";
            case ws7.D1 /* 119 */:
                return "Rhythmic Soul";
            case ws7.E1 /* 120 */:
                return "Freestyle";
            case ws7.F1 /* 121 */:
                return "Duet";
            case ws7.G1 /* 122 */:
                return "Punk Rock";
            case 123:
                return "Drum Solo";
            case ws7.H1 /* 124 */:
                return "A capella";
            case ws7.I1 /* 125 */:
                return "Euro-House";
            case ws7.J1 /* 126 */:
                return "Dance Hall";
            default:
                throw null;
        }
    }

    public static float g(float f, float f2, float f3, float f4) {
        return (f - f2) * f3 * f4;
    }

    public static /* synthetic */ int h(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int i(zm4 zm4Var, int i) {
        return zm4Var.c(zm4Var.getMeasuredWidth()) + i;
    }

    public static int j(Float f, float f2) {
        return pm.M(f.floatValue() * f2);
    }

    public static /* synthetic */ long k(long j, long j2) {
        long j3 = j + j2;
        if (((j2 ^ j) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException();
    }

    public static Bundle l(int i, String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        bundle.putInt(str2, i);
        return bundle;
    }

    public static ImageView m(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i);
        return imageView;
    }

    public static LinearLayout n(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static Object o(int i, ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - i);
    }

    public static String p(int i, int i2, String str) {
        return i + str + i2;
    }

    public static String q(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String r(String str, String str2) {
        return str + str2;
    }

    public static String s(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder t(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ void u() {
    }

    public static void v(float f, int i, int i2, TextView textView, String str) {
        textView.setText(rf6.M0(i, str));
        textView.setTextSize(i2, f);
    }

    public static void w(int i, ArrayList arrayList) {
        arrayList.remove(arrayList.size() - i);
    }

    public static void x(TextView textView, int i, wue wueVar, int i2, float f) {
        bwe.X(textView, i, wueVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(pm.o());
    }

    public static float y(float f, float f2, float f3, float f4) {
        return ((f + f2) / f3) + f4;
    }

    public static float z(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) / f3);
    }
}
