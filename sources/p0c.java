// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.View;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.time.SunDate;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getTheme;
import org.telegram.tlgen.TLMethod_account_getThemes;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class p0c {
    public static int A;
    public static TextPaint A0;
    public static boolean A1;
    public static TextPaint A2;
    public static Drawable A3;
    public static final int A5;
    public static final int A6;
    public static final int A7;
    public static final int A8;
    public static final int A9;
    public static final int Aa;
    public static final int Ab;
    public static final int Ac;
    public static final int Ad;
    public static final int Ae;
    public static final int Af;
    public static final int Ag;
    public static final int Ah;
    public static final int Ai;
    public static final int Aj;
    public static final int Ak;
    public static final int Al;
    public static final Paint Am;
    public static int B;
    public static TextPaint B0;
    public static int B1;
    public static TextPaint B2;
    public static Drawable B3;
    public static final int B5;
    public static final int B6;
    public static final int B7;
    public static final int B8;
    public static final int B9;
    public static final int Ba;
    public static final int Bb;
    public static final int Bc;
    public static final int Bd;
    public static final int Be;
    public static final int Bf;
    public static final int Bg;
    public static final int Bh;
    public static final int Bi;
    public static final int Bj;
    public static final int Bk;
    public static final int Bl;
    public static final Paint Bm;
    public static TextPaint[] C0;
    public static int C1;
    public static TextPaint C2;
    public static Drawable C3;
    public static final int C5;
    public static final int C6;
    public static final int C7;
    public static final int C8;
    public static final int C9;
    public static final int Ca;
    public static final int Cb;
    public static final int Cc;
    public static final int Cd;
    public static final int Ce;
    public static final int Cf;
    public static final int Cg;
    public static final int Ch;
    public static final int Ci;
    public static final int Cj;
    public static final int Ck;
    public static final int Cl;
    public static TextPaint D0;
    public static long D1;
    public static TextPaint D2;
    public static Drawable D3;
    public static final int D5;
    public static final int D6;
    public static final int D7;
    public static final int D8;
    public static final int D9;
    public static final int Da;
    public static final int Db;
    public static final int Dc;
    public static final int Dd;
    public static final int De;
    public static final int Df;
    public static final int Dg;
    public static final int Dh;
    public static final int Di;
    public static final int Dj;
    public static final int Dk;
    public static final int Dl;
    public static TextPaint[] E0;
    public static boolean E1;
    public static TextPaint E2;
    public static Drawable E3;
    public static final int E5;
    public static final int E6;
    public static final int E7;
    public static final int E8;
    public static final int E9;
    public static final int Ea;
    public static final int Eb;
    public static final int Ec;
    public static final int Ed;
    public static final int Ee;
    public static final int Ef;
    public static final int Eg;
    public static final int Eh;
    public static final int Ei;
    public static final int Ej;
    public static final int Ek;
    public static final int El;
    public static final ArrayList F;
    public static TextPaint F0;
    public static cd9 F1;
    public static TextPaint F2;
    public static Drawable F3;
    public static final int F5;
    public static final int F6;
    public static final int F7;
    public static final int F8;
    public static final int F9;
    public static final int Fa;
    public static final int Fb;
    public static final int Fc;
    public static final int Fd;
    public static final int Fe;
    public static final int Ff;
    public static final int Fg;
    public static final int Fh;
    public static final int Fi;
    public static final int Fj;
    public static final int Fk;
    public static final int Fl;
    public static final ArrayList G;
    public static TextPaint G0;
    public static cd9 G1;
    public static TextPaint G2;
    public static Drawable G3;
    public static final int G5;
    public static final int G6;
    public static final int G7;
    public static final int G8;
    public static final int G9;
    public static final int Ga;
    public static final int Gb;
    public static final int Gc;
    public static final int Gd;
    public static final int Ge;
    public static final int Gf;
    public static final int Gg;
    public static final int Gh;
    public static final int Gi;
    public static final int Gj;
    public static final int Gk;
    public static final int Gl;
    public static final HashMap H;
    public static TextPaint H0;
    public static cd9 H1;
    public static TextPaint H2;
    public static Drawable H3;
    public static final int H5;
    public static final int H6;
    public static final int H7;
    public static final int H8;
    public static final int H9;
    public static final int Ha;
    public static final int Hb;
    public static final int Hc;
    public static final int Hd;
    public static final int He;
    public static final int Hf;
    public static final int Hg;
    public static final int Hh;
    public static final int Hi;
    public static final int Hj;
    public static final int Hk;
    public static final int Hl;
    public static o0c I;
    public static TextPaint I0;
    public static cd9 I1;
    public static TextPaint I2;
    public static Drawable I3;
    public static Drawable I4;
    public static final int I5;
    public static final int I6;
    public static final int I7;
    public static final int I8;
    public static final int I9;
    public static final int Ia;
    public static final int Ib;
    public static final int Ic;
    public static final int Id;
    public static final int Ie;
    public static final int If;
    public static final int Ig;
    public static final int Ih;
    public static final int Ii;
    public static final int Ij;
    public static final int Ik;
    public static final int Il;
    public static o0c J;
    public static TextPaint J0;
    public static cd9 J1;
    public static TextPaint J2;
    public static Drawable J3;
    public static Drawable J4;
    public static final int J5;
    public static final int J6;
    public static final int J7;
    public static final int J8;
    public static final int J9;
    public static final int Ja;
    public static final int Jb;
    public static final int Jc;
    public static final int Jd;
    public static final int Je;
    public static final int Jf;
    public static final int Jg;
    public static final int Jh;
    public static final int Ji;
    public static final int Jj;
    public static final int Jk;
    public static final int Jl;
    public static o0c K;
    public static TextPaint K0;
    public static cd9 K1;
    public static TextPaint K2;
    public static Drawable K3;
    public static Drawable K4;
    public static final int K5;
    public static final int K6;
    public static final int K7;
    public static final int K8;
    public static final int K9;
    public static final int Ka;
    public static final int Kb;
    public static final int Kc;
    public static final int Kd;
    public static final int Ke;
    public static final int Kf;
    public static final int Kg;
    public static final int Kh;
    public static final int Ki;
    public static final int Kj;
    public static final int Kk;
    public static final int Kl;
    public static final o0c L;
    public static TextPaint L0;
    public static cd9 L1;
    public static TextPaint L2;
    public static Drawable L3;
    public static Drawable L4;
    public static final int L5;
    public static final int L6;
    public static final int L7;
    public static final int L8;
    public static final int L9;
    public static final int La;
    public static final int Lb;
    public static final int Lc;
    public static final int Ld;
    public static final int Le;
    public static final int Lf;
    public static final int Lg;
    public static final int Lh;
    public static final int Li;
    public static final int Lj;
    public static final int Lk;
    public static final int Ll;
    public static o0c M;
    public static TextPaint M0;
    public static cd9 M1;
    public static TextPaint M2;
    public static Drawable M3;
    public static final int M5;
    public static final int M6;
    public static final int M7;
    public static final int M8;
    public static final int M9;
    public static final int Ma;
    public static final int Mb;
    public static final int Mc;
    public static final int Md;
    public static final int Me;
    public static final int Mf;
    public static final int Mg;
    public static final int Mh;
    public static final int Mi;
    public static final int Mj;
    public static final int Mk;
    public static final int Ml;
    public static boolean N;
    public static TextPaint N0;
    public static TextPaint N1;
    public static TextPaint N2;
    public static Drawable N3;
    public static final int N5;
    public static final int N6;
    public static final int N7;
    public static final int N8;
    public static final int N9;
    public static final int Na;
    public static final int Nb;
    public static final int Nc;
    public static final int Nd;
    public static final int Ne;
    public static final int Nf;
    public static final int Ng;
    public static final int Nh;
    public static final int Ni;
    public static final int Nj;
    public static final int Nk;
    public static final int Nl;
    public static boolean O;
    public static TextPaint O0;
    public static Drawable O1;
    public static TextPaint O2;
    public static Drawable O3;
    public static final int O5;
    public static final int O6;
    public static final int O7;
    public static final int O8;
    public static final int O9;
    public static final int Oa;
    public static final int Ob;
    public static final int Oc;
    public static final int Od;
    public static final int Oe;
    public static final int Of;
    public static final int Og;
    public static final int Oh;
    public static final int Oi;
    public static final int Oj;
    public static final int Ok;
    public static final int Ol;
    public static boolean P;
    public static Drawable P0;
    public static Drawable P1;
    public static TextPaint P2;
    public static Drawable P3;
    public static Drawable P4;
    public static final int P5;
    public static final int P6;
    public static final int P7;
    public static final int P8;
    public static final int P9;
    public static final int Pa;
    public static final int Pb;
    public static final int Pc;
    public static final int Pd;
    public static final int Pe;
    public static final int Pf;
    public static final int Pg;
    public static final int Ph;
    public static final int Pi;
    public static final int Pj;
    public static final int Pk;
    public static final int Pl;
    public static boolean Q;
    public static Drawable Q0;
    public static Paint Q1;
    public static TextPaint Q2;
    public static Drawable Q3;
    public static Drawable Q4;
    public static final int Q5;
    public static final int Q6;
    public static final int Q7;
    public static final int Q8;
    public static final int Q9;
    public static final int Qa;
    public static final int Qb;
    public static final int Qc;
    public static final int Qd;
    public static final int Qe;
    public static final int Qf;
    public static final int Qg;
    public static final int Qh;
    public static final int Qi;
    public static final int Qj;
    public static final int Qk;
    public static final int Ql;
    public static boolean R;
    public static Drawable R0;
    public static Paint R1;
    public static TextPaint R2;
    public static Drawable R3;
    public static Drawable R4;
    public static final int R5;
    public static final int R6;
    public static final int R7;
    public static final int R8;
    public static final int R9;
    public static final int Ra;
    public static final int Rb;
    public static final int Rc;
    public static final int Rd;
    public static final int Re;
    public static final int Rf;
    public static final int Rg;
    public static final int Rh;
    public static final int Ri;
    public static final int Rj;
    public static final int Rk;
    public static final int Rl;
    public static int S;
    public static Drawable S0;
    public static Paint S1;
    public static TextPaint S2;
    public static Drawable S3;
    public static Drawable S4;
    public static final int S5;
    public static final int S6;
    public static final int S7;
    public static final int S8;
    public static final int S9;
    public static final int Sa;
    public static final int Sb;
    public static final int Sc;
    public static final int Sd;
    public static final int Se;
    public static final int Sf;
    public static final int Sg;
    public static final int Sh;
    public static final int Si;
    public static final int Sj;
    public static final int Sk;
    public static final int Sl;
    public static int T;
    public static Drawable T0;
    public static Paint T1;
    public static TextPaint T2;
    public static Drawable T3;
    public static final int T5;
    public static final int T6;
    public static final int T7;
    public static final int T8;
    public static final int T9;
    public static final int Ta;
    public static final int Tb;
    public static final int Tc;
    public static final int Td;
    public static final int Te;
    public static final int Tf;
    public static final int Tg;
    public static final int Th;
    public static final int Ti;
    public static final int Tj;
    public static final int Tk;
    public static final int Tl;
    public static long U;
    public static yp7 U0;
    public static Paint U1;
    public static TextPaint U2;
    public static Drawable U3;
    public static final int U5;
    public static final int U6;
    public static final int U7;
    public static final int U8;
    public static final int U9;
    public static final int Ua;
    public static final int Ub;
    public static final int Uc;
    public static final int Ud;
    public static final int Ue;
    public static final int Uf;
    public static final int Ug;
    public static final int Uh;
    public static final int Ui;
    public static final int Uj;
    public static final int Uk;
    public static final int Ul;
    public static boolean V;
    public static Drawable V0;
    public static Paint V1;
    public static TextPaint V2;
    public static Drawable V3;
    public static Drawable V4;
    public static final int V5;
    public static final int V6;
    public static final int V7;
    public static final int V8;
    public static final int V9;
    public static final int Va;
    public static final int Vb;
    public static final int Vc;
    public static final int Vd;
    public static final int Ve;
    public static final int Vf;
    public static final int Vg;
    public static final int Vh;
    public static final int Vi;
    public static final int Vj;
    public static final int Vk;
    public static final HashMap Vl;
    public static int W;
    public static Drawable W0;
    public static Paint W1;
    public static TextPaint W2;
    public static Drawable W3;
    public static Drawable W4;
    public static final int W5;
    public static final int W6;
    public static final int W7;
    public static final int W8;
    public static final int W9;
    public static final int Wa;
    public static final int Wb;
    public static final int Wc;
    public static final int Wd;
    public static final int We;
    public static final int Wf;
    public static final int Wg;
    public static final int Wh;
    public static final int Wi;
    public static final int Wj;
    public static final int Wk;
    public static final HashMap Wl;
    public static Drawable X0;
    public static Paint X1;
    public static TextPaint X2;
    public static Drawable X3;
    public static x50 X4;
    public static final int X5;
    public static final int X6;
    public static final int X7;
    public static final int X8;
    public static final int X9;
    public static final int Xa;
    public static final int Xb;
    public static final int Xc;
    public static final int Xd;
    public static final int Xe;
    public static final int Xf;
    public static final int Xg;
    public static final int Xh;
    public static final int Xi;
    public static final int Xj;
    public static final int Xk;
    public static final HashMap Xl;
    public static int Y;
    public static Drawable Y0;
    public static Paint Y1;
    public static TextPaint Y2;
    public static Drawable Y3;
    public static HashMap Y4;
    public static final int Y5;
    public static final int Y6;
    public static final int Y7;
    public static final int Y8;
    public static final int Y9;
    public static final int Ya;
    public static final int Yb;
    public static final int Yc;
    public static final int Yd;
    public static final int Ye;
    public static final int Yf;
    public static final int Yg;
    public static final int Yh;
    public static final int Yi;
    public static final int Yj;
    public static final int Yk;
    public static final HashMap Yl;
    public static int Z;
    public static Drawable Z0;
    public static Paint Z1;
    public static TextPaint Z2;
    public static Drawable Z3;
    public static final int Z4;
    public static final int Z5;
    public static final int Z6;
    public static final int Z7;
    public static final int Z8;
    public static final int Z9;
    public static final int Za;
    public static final int Zb;
    public static final int Zc;
    public static final int Zd;
    public static final int Ze;
    public static final int Zf;
    public static final int Zg;
    public static final int Zh;
    public static final int Zi;
    public static final int Zj;
    public static final int Zk;
    public static final int[] Zl;
    public static int a0;
    public static Drawable a1;
    public static Paint a2;
    public static TextPaint a3;
    public static Drawable a4;
    public static final int a5;
    public static final int a6;
    public static final int a7;
    public static final int a8;
    public static final int a9;
    public static final int aa;
    public static final int ab;
    public static final int ac;
    public static final int ad;
    public static final int ae;
    public static final int af;
    public static final int ag;
    public static final int ah;
    public static final int ai;
    public static final int aj;
    public static final int ak;
    public static final int al;
    public static final SparseIntArray am;
    public static boolean b;
    public static Drawable b0;
    public static Drawable b1;
    public static Paint b2;
    public static Drawable b3;
    public static Drawable b4;
    public static final int b5;
    public static final int b6;
    public static final int b7;
    public static final int b8;
    public static final int b9;
    public static final int ba;
    public static final int bb;
    public static final int bc;
    public static final int bd;
    public static final int be;
    public static final int bf;
    public static final int bg;
    public static final int bh;
    public static final int bi;
    public static final int bj;
    public static final int bk;
    public static final int bl;
    public static final HashSet bm;
    public static Drawable c0;
    public static Drawable c1;
    public static Paint c2;
    public static Drawable c3;
    public static Drawable c4;
    public static final int c5;
    public static final int c6;
    public static final int c7;
    public static final int c8;
    public static final int c9;
    public static final int ca;
    public static final int cb;
    public static final int cc;
    public static final int cd;
    public static final int ce;
    public static final int cf;
    public static final int cg;
    public static final int ch;
    public static final int ci;
    public static final int cj;
    public static final int ck;
    public static final int cl;
    public static SparseIntArray cm;
    public static uy6 d;
    public static int d0;
    public static s4a d1;
    public static Paint d2;
    public static Drawable d3;
    public static Drawable d4;
    public static final int d5;
    public static final int d6;
    public static final int d7;
    public static final int d8;
    public static final int d9;
    public static final int da;
    public static final int db;
    public static final int dc;
    public static final int dd;
    public static final int de;
    public static final int df;
    public static final int dg;
    public static final int dh;
    public static final int di;
    public static final int dj;
    public static final int dk;
    public static final int dl;
    public static SparseIntArray dm;
    public static SensorManager e;
    public static String e0;
    public static s4a e1;
    public static Paint e2;
    public static g0a e3;
    public static Drawable e4;
    public static final int e5;
    public static final int e6;
    public static final int e7;
    public static final int e8;
    public static final int e9;
    public static final int ea;
    public static final int eb;
    public static final int ec;
    public static final int ed;
    public static final int ee;
    public static final int ef;
    public static final int eg;
    public static final int eh;
    public static final int ei;
    public static final int ej;
    public static final int ek;
    public static final int el;
    public static SparseIntArray em;
    public static Sensor f;
    public static boolean f0;
    public static s4a f1;
    public static Paint f2;
    public static Drawable f3;
    public static Drawable f4;
    public static final int f5;
    public static final int f6;
    public static final int f7;
    public static final int f8;
    public static final int f9;
    public static final int fa;
    public static final int fb;
    public static final int fc;
    public static final int fd;
    public static final int fe;
    public static final int ff;
    public static final int fg;
    public static final int fh;
    public static final int fi;
    public static final int fj;
    public static final int fk;
    public static final int fl;
    public static boolean fm;
    public static boolean g;
    public static boolean g0;
    public static Drawable g1;
    public static Paint g2;
    public static eb7 g3;
    public static Drawable g4;
    public static final int g5;
    public static final int g6;
    public static final int g7;
    public static final int g8;
    public static final int g9;
    public static final int ga;
    public static final int gb;
    public static final int gc;
    public static final int gd;
    public static final int ge;
    public static final int gf;
    public static final int gg;
    public static final int gh;
    public static final int gi;
    public static final int gj;
    public static final int gk;
    public static final int gl;
    public static final ThreadLocal gm;
    public static Paint h0;
    public static Drawable h1;
    public static Paint h2;
    public static eb7 h3;
    public static Drawable h4;
    public static final int h5;
    public static final int h6;
    public static final int h7;
    public static final int h8;
    public static final int h9;
    public static final int ha;
    public static final int hb;
    public static final int hc;
    public static final int hd;
    public static final int he;
    public static final int hf;
    public static final int hg;
    public static final int hh;
    public static final int hi;
    public static final int hj;
    public static final int hk;
    public static final int hl;
    public static final ThreadLocal hm;
    public static long i;
    public static Paint i0;
    public static Drawable i1;
    public static TextPaint i2;
    public static eb7 i3;
    public static Drawable i4;
    public static final int i5;
    public static final int i6;
    public static final int i7;
    public static final int i8;
    public static final int i9;
    public static final int ia;
    public static final int ib;
    public static final int ic;
    public static final int id;
    public static final int ie;
    public static final int ig;
    public static final int ih;
    public static final int ii;
    public static final int ij;
    public static final int ik;
    public static final int il;
    public static final ThreadLocal im;
    public static boolean j;
    public static Paint j0;
    public static Drawable j1;
    public static TextPaint j2;
    public static eb7 j3;
    public static Drawable j4;
    public static final int j5;
    public static final int j6;
    public static final int j7;
    public static final int[] j8;
    public static final int j9;
    public static final int ja;
    public static final int jb;
    public static final int jc;
    public static final int jd;
    public static final int je;
    public static final int jf;
    public static final int jg;
    public static final int jh;
    public static final int ji;
    public static final int jj;
    public static final int jk;
    public static final int jl;
    public static final ThreadLocal jm;
    public static boolean k;
    public static Paint k0;
    public static Drawable k1;
    public static TextPaint k2;
    public static eb7 k3;
    public static Drawable k4;
    public static final int k5;
    public static final int k6;
    public static final int k7;
    public static final int[] k8;
    public static final int k9;
    public static final int ka;
    public static final int kb;
    public static final int kc;
    public static final int kd;
    public static final int ke;
    public static final int kf;
    public static final int kg;
    public static final int kh;
    public static final int ki;
    public static final int kj;
    public static final int[] kk;
    public static final int kl;
    public static final ThreadLocal km;
    public static Paint l0;
    public static Drawable l1;
    public static TextPaint l2;
    public static eb7 l3;
    public static Drawable l4;
    public static final int l5;
    public static final int l6;
    public static final int l7;
    public static final int[] l8;
    public static final int l9;
    public static final int la;
    public static final int lb;
    public static final int lc;
    public static final int ld;
    public static final int le;
    public static final int lf;
    public static final int lg;
    public static final int lh;
    public static final int li;
    public static final int lj;
    public static final int lk;
    public static final int ll;
    public static q lm;
    public static Paint m0;
    public static Drawable m1;
    public static TextPaint m2;
    public static eb7 m3;
    public static Drawable m4;
    public static final int m5;
    public static final int m6;
    public static final int m7;
    public static final int m8;
    public static final int m9;
    public static final int ma;
    public static final int mb;
    public static final int mc;
    public static final int md;
    public static final int me;
    public static final int mf;
    public static final int mg;
    public static final int mh;
    public static final int mi;
    public static final int mj;
    public static final int mk;
    public static final int ml;
    public static on9 mm;
    public static Paint n0;
    public static Drawable n1;
    public static TextPaint n2;
    public static eb7 n3;
    public static Drawable n4;
    public static final int n5;
    public static final int n6;
    public static final int n7;
    public static final int n8;
    public static final int n9;
    public static final int na;
    public static final int nb;
    public static final int nc;
    public static final int nd;
    public static final int ne;
    public static final int nf;
    public static final int ng;
    public static final int nh;
    public static final int ni;
    public static final int nj;
    public static final int nk;
    public static final int nl;
    public static Method nm;
    public static int o;
    public static Drawable o1;
    public static TextPaint o2;
    public static Drawable o4;
    public static final int o5;
    public static final int o6;
    public static final int o7;
    public static final int o8;
    public static final int o9;
    public static final int oa;
    public static final int ob;
    public static final int oc;
    public static final int od;
    public static final int oe;
    public static final int of;
    public static final int og;
    public static final int oh;
    public static final int oi;
    public static final int oj;
    public static final int ok;
    public static final int ol;
    public static int om;
    public static boolean p;
    public static Drawable p0;
    public static Drawable p1;
    public static TextPaint p2;
    public static PorterDuffColorFilter p3;
    public static Drawable p4;
    public static final int p5;
    public static final int p6;
    public static final int p7;
    public static final int p8;
    public static final int p9;
    public static final int pa;
    public static final int pb;
    public static final int pc;
    public static final int pd;
    public static final int pe;
    public static final int pf;
    public static final int pg;
    public static final int ph;
    public static final int pi;
    public static final int pj;
    public static final int pk;
    public static final int pl;
    public static float[] pm;
    public static float q;
    public static Paint q0;
    public static Drawable q1;
    public static TextPaint q2;
    public static PorterDuffColorFilter q3;
    public static Drawable q4;
    public static final int q5;
    public static final int q6;
    public static final int q7;
    public static final int q8;
    public static final int q9;
    public static final int qa;
    public static final int qb;
    public static final int qc;
    public static final int qd;
    public static final int qe;
    public static final int qf;
    public static final int qg;
    public static final int qh;
    public static final int qi;
    public static final int qj;
    public static final int qk;
    public static final int[] ql;
    public static final b0c qm;
    public static int r;
    public static Paint r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static xb8 r3;
    public static Drawable r4;
    public static final int r5;
    public static final int r6;
    public static final int r7;
    public static final int r8;
    public static final int r9;
    public static final int ra;
    public static final int rb;
    public static final int rc;
    public static final int rd;
    public static final int re;
    public static final int rf;
    public static final int rg;
    public static final int rh;
    public static final int ri;
    public static final int rj;
    public static final int rk;
    public static final int rl;
    public static final int[] rm;
    public static int s;
    public static Paint s0;
    public static cd9 s1;
    public static TextPaint[] s2;
    public static Drawable s3;
    public static Drawable s4;
    public static final int s5;
    public static final int s6;
    public static final int s7;
    public static final int s8;
    public static final int s9;
    public static final int sa;
    public static final int sb;
    public static final int sc;
    public static final int sd;
    public static final int se;
    public static final int sf;
    public static final int sg;
    public static final int sh;
    public static final int si;
    public static final int sj;
    public static final int sk;
    public static final int sl;
    public static WeakReference sm;
    public static int t;
    public static Paint t0;
    public static cd9 t1;
    public static TextPaint t2;
    public static Drawable t3;
    public static Drawable t4;
    public static final int t5;
    public static final int t6;
    public static final int t7;
    public static final int t8;
    public static final int t9;
    public static final int ta;
    public static final int tb;
    public static final int tc;
    public static final int td;
    public static final int te;
    public static final int tf;
    public static final int tg;
    public static final int th;
    public static final int ti;
    public static final int tj;
    public static final int tk;
    public static final int tl;
    public static Bitmap tm;
    public static int u;
    public static Paint u0;
    public static cd9 u1;
    public static TextPaint u2;
    public static Drawable u3;
    public static Drawable u4;
    public static final int u5;
    public static final int u6;
    public static final int u7;
    public static final int u8;
    public static final int u9;
    public static final int ua;
    public static final int ub;
    public static final int uc;
    public static final int ud;
    public static final int ue;
    public static final int uf;
    public static final int ug;
    public static final int uh;
    public static final int ui;
    public static final int uj;
    public static final int uk;
    public static final int ul;
    public static int[] um;
    public static int v;
    public static Paint v0;
    public static cd9 v1;
    public static TextPaint v2;
    public static Drawable v3;
    public static Drawable v4;
    public static final int v5;
    public static final int v6;
    public static final int v7;
    public static final int v8;
    public static final int v9;
    public static final int va;
    public static final int vb;
    public static final int vc;
    public static final int vd;
    public static final int ve;
    public static final int vf;
    public static final int vg;
    public static final int vh;
    public static final int vi;
    public static final int vj;
    public static final int vk;
    public static final int vl;
    public static final HashSet vm;
    public static String w;
    public static Paint w0;
    public static cd9 w1;
    public static TextPaint w2;
    public static Drawable w3;
    public static Drawable w4;
    public static final int w5;
    public static final int w6;
    public static final int w7;
    public static final int w8;
    public static final int w9;
    public static final int wa;
    public static final int wb;
    public static final int wc;
    public static final int wd;
    public static final int we;
    public static final int wf;
    public static final int wg;
    public static final int wh;
    public static final int wi;
    public static final int wj;
    public static final int wk;
    public static final int wl;
    public static int wm;
    public static double x;
    public static Paint x0;
    public static cd9 x1;
    public static TextPaint x2;
    public static Drawable x3;
    public static Drawable x4;
    public static final int x5;
    public static final int x6;
    public static final int x7;
    public static final int x8;
    public static final int x9;
    public static final int xa;
    public static final int xb;
    public static final int xc;
    public static final int xd;
    public static final int xe;
    public static final int xf;
    public static final int xg;
    public static final int xh;
    public static final int xi;
    public static final int xj;
    public static final int xk;
    public static final int xl;
    public static final Paint xm;
    public static double y;
    public static TextPaint[] y0;
    public static boolean y1;
    public static TextPaint y2;
    public static yp7 y3;
    public static Drawable y4;
    public static final int y5;
    public static final int y6;
    public static final int y7;
    public static final int y8;
    public static final int y9;
    public static final int ya;
    public static final int yb;
    public static final int yc;
    public static final int yd;
    public static final int ye;
    public static final int yf;
    public static final int yg;
    public static final int yh;
    public static final int yi;
    public static final int yj;
    public static final int yk;
    public static final int yl;
    public static final Paint ym;
    public static TextPaint[] z0;
    public static boolean z1;
    public static TextPaint z2;
    public static Drawable z3;
    public static Drawable z4;
    public static final int z5;
    public static final int z6;
    public static final int z7;
    public static final int z8;
    public static final int z9;
    public static final int za;
    public static final int zb;
    public static final int zc;
    public static final int zd;
    public static final int ze;
    public static final int zf;
    public static final int zg;
    public static final int zh;
    public static final int zi;
    public static final int zj;
    public static final int zk;
    public static final int zl;
    public static final Paint zm;
    public static final int a = fp2.p(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final pw l = new pw(11);
    public static final pw m = new pw(12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final uja X = new uja();
    public static final Drawable[] o0 = new Drawable[25];
    public static final wdb[] o3 = new wdb[6];
    public static final Drawable[] A4 = new Drawable[2];
    public static final Drawable[] B4 = new Drawable[2];
    public static final Drawable[] C4 = new Drawable[2];
    public static final Drawable[] D4 = new Drawable[2];
    public static final Drawable[] E4 = new Drawable[2];
    public static final Drawable[] F4 = new Drawable[2];
    public static final Drawable[] G4 = new Drawable[2];
    public static final Drawable[] H4 = new Drawable[2];
    public static final Drawable[] M4 = new Drawable[2];
    public static final Drawable[] N4 = new Drawable[2];
    public static final Drawable[][] O4 = (Drawable[][]) Array.newInstance((Class<?>) Drawable.class, 5, 2);
    public static Path[] T4 = new Path[2];
    public static Path[] U4 = new Path[3];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x2530 A[Catch: all -> 0x2559, TryCatch #2 {all -> 0x2559, blocks: (B:115:0x2471, B:117:0x2486, B:118:0x248c, B:120:0x249e, B:123:0x24ae, B:127:0x24bd, B:130:0x24d0, B:133:0x24e1, B:135:0x24f0, B:138:0x24f9, B:140:0x250c, B:142:0x2515, B:144:0x251c, B:145:0x252c, B:147:0x2530, B:148:0x2534, B:150:0x253f, B:151:0x2546, B:154:0x24d7, B:155:0x24c5), top: B:114:0x2471, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x253f A[Catch: all -> 0x2559, TryCatch #2 {all -> 0x2559, blocks: (B:115:0x2471, B:117:0x2486, B:118:0x248c, B:120:0x249e, B:123:0x24ae, B:127:0x24bd, B:130:0x24d0, B:133:0x24e1, B:135:0x24f0, B:138:0x24f9, B:140:0x250c, B:142:0x2515, B:144:0x251c, B:145:0x252c, B:147:0x2530, B:148:0x2534, B:150:0x253f, B:151:0x2546, B:154:0x24d7, B:155:0x24c5), top: B:114:0x2471, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r11v486, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v491 */
    /* JADX WARN: Type inference failed for: r11v510 */
    static {
        HashSet hashSet;
        o0c o0cVar;
        o0c o0cVar2;
        boolean z10;
        Iterator it;
        RuntimeException runtimeException;
        boolean z11;
        Iterator it2;
        int i10;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_theme tL_theme2;
        o = 0;
        q = 0.25f;
        r = 1320;
        s = 480;
        t = 1320;
        u = -1;
        v = 480;
        w = "";
        x = 10000.0d;
        y = 10000.0d;
        int i11 = 3;
        int i12 = Z4;
        int i13 = i12 + 1;
        Z4 = i13;
        a5 = i12;
        int i14 = i12 + 2;
        Z4 = i14;
        b5 = i13;
        int i15 = i12 + 3;
        Z4 = i15;
        c5 = i14;
        int i16 = i12 + 4;
        Z4 = i16;
        d5 = i15;
        int i17 = i12 + 5;
        Z4 = i17;
        e5 = i16;
        int i18 = i12 + 6;
        Z4 = i18;
        f5 = i17;
        int i19 = i12 + 7;
        Z4 = i19;
        g5 = i18;
        int i20 = i12 + 8;
        Z4 = i20;
        h5 = i19;
        int i21 = i12 + 9;
        Z4 = i21;
        i5 = i20;
        int i22 = i12 + 10;
        Z4 = i22;
        j5 = i21;
        int i23 = i12 + 11;
        Z4 = i23;
        k5 = i22;
        int i24 = i12 + 12;
        Z4 = i24;
        l5 = i23;
        int i25 = i12 + 13;
        Z4 = i25;
        m5 = i24;
        int i26 = i12 + 14;
        Z4 = i26;
        n5 = i25;
        int i27 = i12 + 15;
        Z4 = i27;
        o5 = i26;
        int i28 = i12 + 16;
        Z4 = i28;
        p5 = i27;
        int i29 = i12 + 17;
        Z4 = i29;
        q5 = i28;
        int i30 = i12 + 18;
        Z4 = i30;
        r5 = i29;
        int i31 = i12 + 19;
        Z4 = i31;
        s5 = i30;
        int i32 = i12 + 20;
        Z4 = i32;
        t5 = i31;
        int i33 = i12 + 21;
        Z4 = i33;
        u5 = i32;
        int i34 = i12 + 22;
        Z4 = i34;
        v5 = i33;
        int i35 = i12 + 23;
        Z4 = i35;
        w5 = i34;
        int i36 = i12 + 24;
        Z4 = i36;
        x5 = i35;
        int i37 = i12 + 25;
        Z4 = i37;
        y5 = i36;
        int i38 = i12 + 26;
        Z4 = i38;
        z5 = i37;
        int i39 = i12 + 27;
        Z4 = i39;
        A5 = i38;
        int i40 = i12 + 28;
        Z4 = i40;
        B5 = i39;
        int i41 = i12 + 29;
        Z4 = i41;
        C5 = i40;
        int i42 = i12 + 30;
        Z4 = i42;
        D5 = i41;
        int i43 = i12 + 31;
        Z4 = i43;
        E5 = i42;
        int i44 = i12 + 32;
        Z4 = i44;
        F5 = i43;
        int i45 = i12 + 33;
        Z4 = i45;
        G5 = i44;
        int i46 = i12 + 34;
        Z4 = i46;
        H5 = i45;
        int i47 = i12 + 35;
        Z4 = i47;
        I5 = i46;
        int i48 = i12 + 36;
        Z4 = i48;
        J5 = i47;
        int i49 = i12 + 37;
        Z4 = i49;
        K5 = i48;
        int i50 = i12 + 38;
        Z4 = i50;
        L5 = i49;
        int i51 = i12 + 39;
        Z4 = i51;
        M5 = i50;
        int i52 = i12 + 40;
        Z4 = i52;
        N5 = i51;
        int i53 = i12 + 41;
        Z4 = i53;
        O5 = i52;
        int i54 = i12 + 42;
        Z4 = i54;
        P5 = i53;
        int i55 = i12 + 43;
        Z4 = i55;
        Q5 = i54;
        int i56 = i12 + 44;
        Z4 = i56;
        R5 = i55;
        int i57 = i12 + 45;
        Z4 = i57;
        S5 = i56;
        int i58 = i12 + 46;
        Z4 = i58;
        T5 = i57;
        Z4 = i12 + 47;
        U5 = i58;
        int i59 = Z4;
        int i60 = i59 + 1;
        Z4 = i60;
        V5 = i59;
        int i61 = i59 + 2;
        Z4 = i61;
        W5 = i60;
        int i62 = i59 + 3;
        Z4 = i62;
        X5 = i61;
        int i63 = i59 + 4;
        Z4 = i63;
        Y5 = i62;
        int i64 = i59 + 5;
        Z4 = i64;
        Z5 = i63;
        int i65 = i59 + 6;
        Z4 = i65;
        a6 = i64;
        int i66 = i59 + 7;
        Z4 = i66;
        b6 = i65;
        int i67 = i59 + 8;
        Z4 = i67;
        c6 = i66;
        int i68 = i59 + 9;
        Z4 = i68;
        d6 = i67;
        int i69 = i59 + 10;
        Z4 = i69;
        e6 = i68;
        int i70 = i59 + 11;
        Z4 = i70;
        f6 = i69;
        int i71 = i59 + 12;
        Z4 = i71;
        g6 = i70;
        int i72 = i59 + 13;
        Z4 = i72;
        h6 = i71;
        int i73 = i59 + 14;
        Z4 = i73;
        i6 = i72;
        int i74 = i59 + 15;
        Z4 = i74;
        j6 = i73;
        int i75 = i59 + 16;
        Z4 = i75;
        k6 = i74;
        int i76 = i59 + 17;
        Z4 = i76;
        l6 = i75;
        int i77 = i59 + 18;
        Z4 = i77;
        m6 = i76;
        int i78 = i59 + 19;
        Z4 = i78;
        n6 = i77;
        int i79 = i59 + 20;
        Z4 = i79;
        o6 = i78;
        int i80 = i59 + 21;
        Z4 = i80;
        p6 = i79;
        int i81 = i59 + 22;
        Z4 = i81;
        q6 = i80;
        int i82 = i59 + 23;
        Z4 = i82;
        r6 = i81;
        int i83 = i59 + 24;
        Z4 = i83;
        s6 = i82;
        int i84 = i59 + 25;
        Z4 = i84;
        t6 = i83;
        int i85 = i59 + 26;
        Z4 = i85;
        u6 = i84;
        int i86 = i59 + 27;
        Z4 = i86;
        v6 = i85;
        int i87 = i59 + 28;
        Z4 = i87;
        w6 = i86;
        int i88 = i59 + 29;
        Z4 = i88;
        x6 = i87;
        int i89 = i59 + 30;
        Z4 = i89;
        y6 = i88;
        int i90 = i59 + 31;
        Z4 = i90;
        z6 = i89;
        int i91 = i59 + 32;
        Z4 = i91;
        A6 = i90;
        int i92 = i59 + 33;
        Z4 = i92;
        B6 = i91;
        int i93 = i59 + 34;
        Z4 = i93;
        C6 = i92;
        int i94 = i59 + 35;
        Z4 = i94;
        D6 = i93;
        int i95 = i59 + 36;
        Z4 = i95;
        E6 = i94;
        int i96 = i59 + 37;
        Z4 = i96;
        F6 = i95;
        int i97 = i59 + 38;
        Z4 = i97;
        G6 = i96;
        int i98 = i59 + 39;
        Z4 = i98;
        H6 = i97;
        int i99 = i59 + 40;
        Z4 = i99;
        I6 = i98;
        int i100 = i59 + 41;
        Z4 = i100;
        J6 = i99;
        int i101 = i59 + 42;
        Z4 = i101;
        K6 = i100;
        int i102 = i59 + 43;
        Z4 = i102;
        L6 = i101;
        int i103 = i59 + 44;
        Z4 = i103;
        M6 = i102;
        int i104 = i59 + 45;
        Z4 = i104;
        N6 = i103;
        int i105 = i59 + 46;
        Z4 = i105;
        O6 = i104;
        Z4 = i59 + 47;
        P6 = i105;
        int i106 = Z4;
        int i107 = i106 + 1;
        Z4 = i107;
        Q6 = i106;
        int i108 = i106 + 2;
        Z4 = i108;
        R6 = i107;
        int i109 = i106 + 3;
        Z4 = i109;
        S6 = i108;
        int i110 = i106 + 4;
        Z4 = i110;
        T6 = i109;
        int i111 = i106 + 5;
        Z4 = i111;
        U6 = i110;
        int i112 = i106 + 6;
        Z4 = i112;
        V6 = i111;
        int i113 = i106 + 7;
        Z4 = i113;
        W6 = i112;
        int i114 = i106 + 8;
        Z4 = i114;
        X6 = i113;
        int i115 = i106 + 9;
        Z4 = i115;
        Y6 = i114;
        int i116 = i106 + 10;
        Z4 = i116;
        Z6 = i115;
        int i117 = i106 + 11;
        Z4 = i117;
        a7 = i116;
        int i118 = i106 + 12;
        Z4 = i118;
        b7 = i117;
        int i119 = i106 + 13;
        Z4 = i119;
        c7 = i118;
        int i120 = i106 + 14;
        Z4 = i120;
        d7 = i119;
        int i121 = i106 + 15;
        Z4 = i121;
        e7 = i120;
        int i122 = i106 + 16;
        Z4 = i122;
        f7 = i121;
        int i123 = i106 + 17;
        Z4 = i123;
        g7 = i122;
        int i124 = i106 + 18;
        Z4 = i124;
        h7 = i123;
        int i125 = i106 + 19;
        Z4 = i125;
        i7 = i124;
        int i126 = i106 + 20;
        Z4 = i126;
        j7 = i125;
        int i127 = i106 + 21;
        Z4 = i127;
        k7 = i126;
        int i128 = i106 + 22;
        Z4 = i128;
        l7 = i127;
        int i129 = i106 + 23;
        Z4 = i129;
        m7 = i128;
        int i130 = i106 + 24;
        Z4 = i130;
        n7 = i129;
        int i131 = i106 + 25;
        Z4 = i131;
        o7 = i130;
        int i132 = i106 + 26;
        Z4 = i132;
        p7 = i131;
        int i133 = i106 + 27;
        Z4 = i133;
        q7 = i132;
        int i134 = i106 + 28;
        Z4 = i134;
        r7 = i133;
        int i135 = i106 + 29;
        Z4 = i135;
        s7 = i134;
        int i136 = i106 + 30;
        Z4 = i136;
        t7 = i135;
        int i137 = i106 + 31;
        Z4 = i137;
        u7 = i136;
        int i138 = i106 + 32;
        Z4 = i138;
        v7 = i137;
        int i139 = i106 + 33;
        Z4 = i139;
        w7 = i138;
        int i140 = i106 + 34;
        Z4 = i140;
        x7 = i139;
        int i141 = i106 + 35;
        Z4 = i141;
        y7 = i140;
        int i142 = i106 + 36;
        Z4 = i142;
        z7 = i141;
        int i143 = i106 + 37;
        Z4 = i143;
        A7 = i142;
        int i144 = i106 + 38;
        Z4 = i144;
        B7 = i143;
        int i145 = i106 + 39;
        Z4 = i145;
        C7 = i144;
        int i146 = i106 + 40;
        Z4 = i146;
        D7 = i145;
        int i147 = i106 + 41;
        Z4 = i147;
        E7 = i146;
        int i148 = i106 + 42;
        Z4 = i148;
        F7 = i147;
        int i149 = i106 + 43;
        Z4 = i149;
        G7 = i148;
        int i150 = i106 + 44;
        Z4 = i150;
        H7 = i149;
        int i151 = i106 + 45;
        Z4 = i151;
        I7 = i150;
        int i152 = i106 + 46;
        Z4 = i152;
        J7 = i151;
        Z4 = i106 + 47;
        K7 = i152;
        int i153 = Z4;
        int i154 = i153 + 1;
        Z4 = i154;
        L7 = i153;
        int i155 = i153 + 2;
        Z4 = i155;
        M7 = i154;
        int i156 = i153 + 3;
        Z4 = i156;
        N7 = i155;
        int i157 = i153 + 4;
        Z4 = i157;
        O7 = i156;
        int i158 = i153 + 5;
        Z4 = i158;
        P7 = i157;
        int i159 = i153 + 6;
        Z4 = i159;
        Q7 = i158;
        int i160 = i153 + 7;
        Z4 = i160;
        R7 = i159;
        int i161 = i153 + 8;
        Z4 = i161;
        S7 = i160;
        int i162 = i153 + 9;
        Z4 = i162;
        T7 = i161;
        int i163 = i153 + 10;
        Z4 = i163;
        U7 = i162;
        int i164 = i153 + 11;
        Z4 = i164;
        V7 = i163;
        int i165 = i153 + 12;
        Z4 = i165;
        W7 = i164;
        int i166 = i153 + 13;
        Z4 = i166;
        X7 = i165;
        int i167 = i153 + 14;
        Z4 = i167;
        Y7 = i166;
        int i168 = i153 + 15;
        Z4 = i168;
        Z7 = i167;
        int i169 = i153 + 16;
        Z4 = i169;
        a8 = i168;
        int i170 = i153 + 17;
        Z4 = i170;
        b8 = i169;
        int i171 = i153 + 18;
        Z4 = i171;
        c8 = i170;
        int i172 = i153 + 19;
        Z4 = i172;
        d8 = i171;
        int i173 = i153 + 20;
        Z4 = i173;
        e8 = i172;
        int i174 = i153 + 21;
        Z4 = i174;
        f8 = i173;
        int i175 = i153 + 22;
        Z4 = i175;
        g8 = i174;
        int i176 = i153 + 23;
        Z4 = i176;
        h8 = i175;
        int i177 = i153 + 24;
        Z4 = i177;
        i8 = i176;
        j8 = new int[]{i150, i151, i152, i153, i154, i155, i156};
        k8 = new int[]{i157, i158, i159, i160, i161, i162, i163};
        l8 = new int[]{i170, i171, i172, i173, i174, i175, i176};
        int i178 = i153 + 25;
        Z4 = i178;
        m8 = i177;
        int i179 = i153 + 26;
        Z4 = i179;
        n8 = i178;
        int i180 = i153 + 27;
        Z4 = i180;
        o8 = i179;
        int i181 = i153 + 28;
        Z4 = i181;
        p8 = i180;
        int i182 = i153 + 29;
        Z4 = i182;
        q8 = i181;
        int i183 = i153 + 30;
        Z4 = i183;
        r8 = i182;
        int i184 = i153 + 31;
        Z4 = i184;
        s8 = i183;
        int i185 = i153 + 32;
        Z4 = i185;
        t8 = i184;
        int i186 = i153 + 33;
        Z4 = i186;
        u8 = i185;
        int i187 = i153 + 34;
        Z4 = i187;
        v8 = i186;
        int i188 = i153 + 35;
        Z4 = i188;
        w8 = i187;
        int i189 = i153 + 36;
        Z4 = i189;
        x8 = i188;
        int i190 = i153 + 37;
        Z4 = i190;
        y8 = i189;
        int i191 = i153 + 38;
        Z4 = i191;
        z8 = i190;
        int i192 = i153 + 39;
        Z4 = i192;
        A8 = i191;
        int i193 = i153 + 40;
        Z4 = i193;
        B8 = i192;
        int i194 = i153 + 41;
        Z4 = i194;
        C8 = i193;
        int i195 = i153 + 42;
        Z4 = i195;
        D8 = i194;
        int i196 = i153 + 43;
        Z4 = i196;
        E8 = i195;
        Z4 = i153 + 44;
        F8 = i196;
        int i197 = Z4;
        int i198 = i197 + 1;
        Z4 = i198;
        G8 = i197;
        int i199 = i197 + 2;
        Z4 = i199;
        H8 = i198;
        int i200 = i197 + 3;
        Z4 = i200;
        I8 = i199;
        int i201 = i197 + 4;
        Z4 = i201;
        J8 = i200;
        int i202 = i197 + 5;
        Z4 = i202;
        K8 = i201;
        int i203 = i197 + 6;
        Z4 = i203;
        L8 = i202;
        int i204 = i197 + 7;
        Z4 = i204;
        M8 = i203;
        int i205 = i197 + 8;
        Z4 = i205;
        N8 = i204;
        int i206 = i197 + 9;
        Z4 = i206;
        O8 = i205;
        int i207 = i197 + 10;
        Z4 = i207;
        P8 = i206;
        int i208 = i197 + 11;
        Z4 = i208;
        Q8 = i207;
        int i209 = i197 + 12;
        Z4 = i209;
        R8 = i208;
        int i210 = i197 + 13;
        Z4 = i210;
        S8 = i209;
        int i211 = i197 + 14;
        Z4 = i211;
        T8 = i210;
        int i212 = i197 + 15;
        Z4 = i212;
        U8 = i211;
        int i213 = i197 + 16;
        Z4 = i213;
        V8 = i212;
        int i214 = i197 + 17;
        Z4 = i214;
        W8 = i213;
        int i215 = i197 + 18;
        Z4 = i215;
        X8 = i214;
        int i216 = i197 + 19;
        Z4 = i216;
        Y8 = i215;
        int i217 = i197 + 20;
        Z4 = i217;
        Z8 = i216;
        int i218 = i197 + 21;
        Z4 = i218;
        a9 = i217;
        int i219 = i197 + 22;
        Z4 = i219;
        b9 = i218;
        int i220 = i197 + 23;
        Z4 = i220;
        c9 = i219;
        int i221 = i197 + 24;
        Z4 = i221;
        d9 = i220;
        int i222 = i197 + 25;
        Z4 = i222;
        e9 = i221;
        int i223 = i197 + 26;
        Z4 = i223;
        f9 = i222;
        int i224 = i197 + 27;
        Z4 = i224;
        g9 = i223;
        int i225 = i197 + 28;
        Z4 = i225;
        h9 = i224;
        int i226 = i197 + 29;
        Z4 = i226;
        i9 = i225;
        int i227 = i197 + 30;
        Z4 = i227;
        j9 = i226;
        int i228 = i197 + 31;
        Z4 = i228;
        k9 = i227;
        int i229 = i197 + 32;
        Z4 = i229;
        l9 = i228;
        int i230 = i197 + 33;
        Z4 = i230;
        m9 = i229;
        int i231 = i197 + 34;
        Z4 = i231;
        n9 = i230;
        int i232 = i197 + 35;
        Z4 = i232;
        o9 = i231;
        int i233 = i197 + 36;
        Z4 = i233;
        p9 = i232;
        int i234 = i197 + 37;
        Z4 = i234;
        q9 = i233;
        int i235 = i197 + 38;
        Z4 = i235;
        r9 = i234;
        int i236 = i197 + 39;
        Z4 = i236;
        s9 = i235;
        int i237 = i197 + 40;
        Z4 = i237;
        t9 = i236;
        int i238 = i197 + 41;
        Z4 = i238;
        u9 = i237;
        int i239 = i197 + 42;
        Z4 = i239;
        v9 = i238;
        int i240 = i197 + 43;
        Z4 = i240;
        w9 = i239;
        int i241 = i197 + 44;
        Z4 = i241;
        x9 = i240;
        int i242 = i197 + 45;
        Z4 = i242;
        y9 = i241;
        int i243 = i197 + 46;
        Z4 = i243;
        z9 = i242;
        Z4 = i197 + 47;
        A9 = i243;
        int i244 = Z4;
        int i245 = i244 + 1;
        Z4 = i245;
        B9 = i244;
        int i246 = i244 + 2;
        Z4 = i246;
        C9 = i245;
        int i247 = i244 + 3;
        Z4 = i247;
        D9 = i246;
        int i248 = i244 + 4;
        Z4 = i248;
        E9 = i247;
        int i249 = i244 + 5;
        Z4 = i249;
        F9 = i248;
        int i250 = i244 + 6;
        Z4 = i250;
        G9 = i249;
        int i251 = i244 + 7;
        Z4 = i251;
        H9 = i250;
        int i252 = i244 + 8;
        Z4 = i252;
        I9 = i251;
        int i253 = i244 + 9;
        Z4 = i253;
        J9 = i252;
        int i254 = i244 + 10;
        Z4 = i254;
        K9 = i253;
        int i255 = i244 + 11;
        Z4 = i255;
        L9 = i254;
        int i256 = i244 + 12;
        Z4 = i256;
        M9 = i255;
        int i257 = i244 + 13;
        Z4 = i257;
        N9 = i256;
        int i258 = i244 + 14;
        Z4 = i258;
        O9 = i257;
        int i259 = i244 + 15;
        Z4 = i259;
        P9 = i258;
        int i260 = i244 + 16;
        Z4 = i260;
        Q9 = i259;
        int i261 = i244 + 17;
        Z4 = i261;
        R9 = i260;
        int i262 = i244 + 18;
        Z4 = i262;
        S9 = i261;
        int i263 = i244 + 19;
        Z4 = i263;
        T9 = i262;
        int i264 = i244 + 20;
        Z4 = i264;
        U9 = i263;
        int i265 = i244 + 21;
        Z4 = i265;
        V9 = i264;
        int i266 = i244 + 22;
        Z4 = i266;
        W9 = i265;
        int i267 = i244 + 23;
        Z4 = i267;
        X9 = i266;
        int i268 = i244 + 24;
        Z4 = i268;
        Y9 = i267;
        int i269 = i244 + 25;
        Z4 = i269;
        Z9 = i268;
        int i270 = i244 + 26;
        Z4 = i270;
        aa = i269;
        int i271 = i244 + 27;
        Z4 = i271;
        ba = i270;
        int i272 = i244 + 28;
        Z4 = i272;
        ca = i271;
        int i273 = i244 + 29;
        Z4 = i273;
        da = i272;
        int i274 = i244 + 30;
        Z4 = i274;
        ea = i273;
        int i275 = i244 + 31;
        Z4 = i275;
        fa = i274;
        int i276 = i244 + 32;
        Z4 = i276;
        ga = i275;
        int i277 = i244 + 33;
        Z4 = i277;
        ha = i276;
        int i278 = i244 + 34;
        Z4 = i278;
        ia = i277;
        int i279 = i244 + 35;
        Z4 = i279;
        ja = i278;
        int i280 = i244 + 36;
        Z4 = i280;
        ka = i279;
        int i281 = i244 + 37;
        Z4 = i281;
        la = i280;
        int i282 = i244 + 38;
        Z4 = i282;
        ma = i281;
        int i283 = i244 + 39;
        Z4 = i283;
        na = i282;
        int i284 = i244 + 40;
        Z4 = i284;
        oa = i283;
        int i285 = i244 + 41;
        Z4 = i285;
        pa = i284;
        int i286 = i244 + 42;
        Z4 = i286;
        qa = i285;
        int i287 = i244 + 43;
        Z4 = i287;
        ra = i286;
        int i288 = i244 + 44;
        Z4 = i288;
        sa = i287;
        int i289 = i244 + 45;
        Z4 = i289;
        ta = i288;
        int i290 = i244 + 46;
        Z4 = i290;
        ua = i289;
        Z4 = i244 + 47;
        va = i290;
        int i291 = Z4;
        int i292 = i291 + 1;
        Z4 = i292;
        wa = i291;
        int i293 = i291 + 2;
        Z4 = i293;
        xa = i292;
        int i294 = i291 + 3;
        Z4 = i294;
        ya = i293;
        int i295 = i291 + 4;
        Z4 = i295;
        za = i294;
        int i296 = i291 + 5;
        Z4 = i296;
        Aa = i295;
        int i297 = i291 + 6;
        Z4 = i297;
        Ba = i296;
        int i298 = i291 + 7;
        Z4 = i298;
        Ca = i297;
        int i299 = i291 + 8;
        Z4 = i299;
        Da = i298;
        int i300 = i291 + 9;
        Z4 = i300;
        Ea = i299;
        int i301 = i291 + 10;
        Z4 = i301;
        Fa = i300;
        int i302 = i291 + 11;
        Z4 = i302;
        Ga = i301;
        int i303 = i291 + 12;
        Z4 = i303;
        Ha = i302;
        int i304 = i291 + 13;
        Z4 = i304;
        Ia = i303;
        int i305 = i291 + 14;
        Z4 = i305;
        Ja = i304;
        int i306 = i291 + 15;
        Z4 = i306;
        Ka = i305;
        int i307 = i291 + 16;
        Z4 = i307;
        La = i306;
        int i308 = i291 + 17;
        Z4 = i308;
        Ma = i307;
        int i309 = i291 + 18;
        Z4 = i309;
        Na = i308;
        int i310 = i291 + 19;
        Z4 = i310;
        Oa = i309;
        int i311 = i291 + 20;
        Z4 = i311;
        Pa = i310;
        int i312 = i291 + 21;
        Z4 = i312;
        Qa = i311;
        int i313 = i291 + 22;
        Z4 = i313;
        Ra = i312;
        int i314 = i291 + 23;
        Z4 = i314;
        Sa = i313;
        int i315 = i291 + 24;
        Z4 = i315;
        Ta = i314;
        int i316 = i291 + 25;
        Z4 = i316;
        Ua = i315;
        int i317 = i291 + 26;
        Z4 = i317;
        Va = i316;
        int i318 = i291 + 27;
        Z4 = i318;
        Wa = i317;
        int i319 = i291 + 28;
        Z4 = i319;
        Xa = i318;
        int i320 = i291 + 29;
        Z4 = i320;
        Ya = i319;
        int i321 = i291 + 30;
        Z4 = i321;
        Za = i320;
        int i322 = i291 + 31;
        Z4 = i322;
        ab = i321;
        int i323 = i291 + 32;
        Z4 = i323;
        bb = i322;
        int i324 = i291 + 33;
        Z4 = i324;
        cb = i323;
        int i325 = i291 + 34;
        Z4 = i325;
        db = i324;
        int i326 = i291 + 35;
        Z4 = i326;
        eb = i325;
        int i327 = i291 + 36;
        Z4 = i327;
        fb = i326;
        int i328 = i291 + 37;
        Z4 = i328;
        gb = i327;
        int i329 = i291 + 38;
        Z4 = i329;
        hb = i328;
        int i330 = i291 + 39;
        Z4 = i330;
        ib = i329;
        int i331 = i291 + 40;
        Z4 = i331;
        jb = i330;
        kb = i331;
        int i332 = i291 + 41;
        Z4 = i332;
        lb = i331;
        int i333 = i291 + 42;
        Z4 = i333;
        mb = i332;
        int i334 = i291 + 43;
        Z4 = i334;
        nb = i333;
        int i335 = i291 + 44;
        Z4 = i335;
        ob = i334;
        int i336 = i291 + 45;
        Z4 = i336;
        pb = i335;
        Z4 = i291 + 46;
        qb = i336;
        int i337 = Z4;
        rb = i337;
        sb = i337;
        int i338 = i337 + 1;
        Z4 = i338;
        tb = i337;
        int i339 = i337 + 2;
        Z4 = i339;
        ub = i338;
        int i340 = i337 + 3;
        Z4 = i340;
        vb = i339;
        int i341 = i337 + 4;
        Z4 = i341;
        wb = i340;
        int i342 = i337 + 5;
        Z4 = i342;
        xb = i341;
        int i343 = i337 + 6;
        Z4 = i343;
        yb = i342;
        int i344 = i337 + 7;
        Z4 = i344;
        zb = i343;
        int i345 = i337 + 8;
        Z4 = i345;
        Ab = i344;
        int i346 = i337 + 9;
        Z4 = i346;
        Bb = i345;
        int i347 = i337 + 10;
        Z4 = i347;
        Cb = i346;
        int i348 = i337 + 11;
        Z4 = i348;
        Db = i347;
        int i349 = i337 + 12;
        Z4 = i349;
        Eb = i348;
        int i350 = i337 + 13;
        Z4 = i350;
        Fb = i349;
        int i351 = i337 + 14;
        Z4 = i351;
        Gb = i350;
        int i352 = i337 + 15;
        Z4 = i352;
        Hb = i351;
        int i353 = i337 + 16;
        Z4 = i353;
        Ib = i352;
        int i354 = i337 + 17;
        Z4 = i354;
        Jb = i353;
        int i355 = i337 + 18;
        Z4 = i355;
        Kb = i354;
        int i356 = i337 + 19;
        Z4 = i356;
        Lb = i355;
        int i357 = i337 + 20;
        Z4 = i357;
        Mb = i356;
        int i358 = i337 + 21;
        Z4 = i358;
        Nb = i357;
        int i359 = i337 + 22;
        Z4 = i359;
        Ob = i358;
        int i360 = i337 + 23;
        Z4 = i360;
        Pb = i359;
        int i361 = i337 + 24;
        Z4 = i361;
        Qb = i360;
        int i362 = i337 + 25;
        Z4 = i362;
        Rb = i361;
        int i363 = i337 + 26;
        Z4 = i363;
        Sb = i362;
        int i364 = i337 + 27;
        Z4 = i364;
        Tb = i363;
        int i365 = i337 + 28;
        Z4 = i365;
        Ub = i364;
        int i366 = i337 + 29;
        Z4 = i366;
        Vb = i365;
        int i367 = i337 + 30;
        Z4 = i367;
        Wb = i366;
        int i368 = i337 + 31;
        Z4 = i368;
        Xb = i367;
        int i369 = i337 + 32;
        Z4 = i369;
        Yb = i368;
        int i370 = i337 + 33;
        Z4 = i370;
        Zb = i369;
        int i371 = i337 + 34;
        Z4 = i371;
        ac = i370;
        int i372 = i337 + 35;
        Z4 = i372;
        bc = i371;
        int i373 = i337 + 36;
        Z4 = i373;
        cc = i372;
        int i374 = i337 + 37;
        Z4 = i374;
        dc = i373;
        int i375 = i337 + 38;
        Z4 = i375;
        ec = i374;
        int i376 = i337 + 39;
        Z4 = i376;
        fc = i375;
        int i377 = i337 + 40;
        Z4 = i377;
        gc = i376;
        int i378 = i337 + 41;
        Z4 = i378;
        hc = i377;
        int i379 = i337 + 42;
        Z4 = i379;
        ic = i378;
        int i380 = i337 + 43;
        Z4 = i380;
        jc = i379;
        int i381 = i337 + 44;
        Z4 = i381;
        kc = i380;
        Z4 = i337 + 45;
        lc = i381;
        int i382 = Z4;
        int i383 = i382 + 1;
        Z4 = i383;
        mc = i382;
        int i384 = i382 + 2;
        Z4 = i384;
        nc = i383;
        int i385 = i382 + 3;
        Z4 = i385;
        oc = i384;
        int i386 = i382 + 4;
        Z4 = i386;
        pc = i385;
        int i387 = i382 + 5;
        Z4 = i387;
        qc = i386;
        int i388 = i382 + 6;
        Z4 = i388;
        rc = i387;
        int i389 = i382 + 7;
        Z4 = i389;
        sc = i388;
        int i390 = i382 + 8;
        Z4 = i390;
        tc = i389;
        int i391 = i382 + 9;
        Z4 = i391;
        uc = i390;
        int i392 = i382 + 10;
        Z4 = i392;
        vc = i391;
        int i393 = i382 + 11;
        Z4 = i393;
        wc = i392;
        int i394 = i382 + 12;
        Z4 = i394;
        xc = i393;
        int i395 = i382 + 13;
        Z4 = i395;
        yc = i394;
        int i396 = i382 + 14;
        Z4 = i396;
        zc = i395;
        int i397 = i382 + 15;
        Z4 = i397;
        Ac = i396;
        int i398 = i382 + 16;
        Z4 = i398;
        Bc = i397;
        int i399 = i382 + 17;
        Z4 = i399;
        Cc = i398;
        int i400 = i382 + 18;
        Z4 = i400;
        Dc = i399;
        Ec = i400;
        Fc = i400;
        int i401 = i382 + 19;
        Z4 = i401;
        Gc = i400;
        int i402 = i382 + 20;
        Z4 = i402;
        Hc = i401;
        int i403 = i382 + 21;
        Z4 = i403;
        Ic = i402;
        int i404 = i382 + 22;
        Z4 = i404;
        Jc = i403;
        int i405 = i382 + 23;
        Z4 = i405;
        Kc = i404;
        int i406 = i382 + 24;
        Z4 = i406;
        Lc = i405;
        int i407 = i382 + 25;
        Z4 = i407;
        Mc = i406;
        Nc = i407;
        int i408 = i382 + 26;
        Z4 = i408;
        Oc = i407;
        int i409 = i382 + 27;
        Z4 = i409;
        Pc = i408;
        int i410 = i382 + 28;
        Z4 = i410;
        Qc = i409;
        int i411 = i382 + 29;
        Z4 = i411;
        Rc = i410;
        int i412 = i382 + 30;
        Z4 = i412;
        Sc = i411;
        int i413 = i382 + 31;
        Z4 = i413;
        Tc = i412;
        int i414 = i382 + 32;
        Z4 = i414;
        Uc = i413;
        int i415 = i382 + 33;
        Z4 = i415;
        Vc = i414;
        int i416 = i382 + 34;
        Z4 = i416;
        Wc = i415;
        int i417 = i382 + 35;
        Z4 = i417;
        Xc = i416;
        int i418 = i382 + 36;
        Z4 = i418;
        Yc = i417;
        int i419 = i382 + 37;
        Z4 = i419;
        Zc = i418;
        int i420 = i382 + 38;
        Z4 = i420;
        ad = i419;
        int i421 = i382 + 39;
        Z4 = i421;
        bd = i420;
        int i422 = i382 + 40;
        Z4 = i422;
        cd = i421;
        int i423 = i382 + 41;
        Z4 = i423;
        dd = i422;
        int i424 = i382 + 42;
        Z4 = i424;
        ed = i423;
        int i425 = i382 + 43;
        Z4 = i425;
        fd = i424;
        Z4 = i382 + 44;
        gd = i425;
        int i426 = Z4;
        int i427 = i426 + 1;
        Z4 = i427;
        hd = i426;
        int i428 = i426 + 2;
        Z4 = i428;
        id = i427;
        int i429 = i426 + 3;
        Z4 = i429;
        jd = i428;
        int i430 = i426 + 4;
        Z4 = i430;
        kd = i429;
        int i431 = i426 + 5;
        Z4 = i431;
        ld = i430;
        int i432 = i426 + 6;
        Z4 = i432;
        md = i431;
        int i433 = i426 + 7;
        Z4 = i433;
        nd = i432;
        int i434 = i426 + 8;
        Z4 = i434;
        od = i433;
        int i435 = i426 + 9;
        Z4 = i435;
        pd = i434;
        int i436 = i426 + 10;
        Z4 = i436;
        qd = i435;
        int i437 = i426 + 11;
        Z4 = i437;
        rd = i436;
        int i438 = i426 + 12;
        Z4 = i438;
        sd = i437;
        int i439 = i426 + 13;
        Z4 = i439;
        td = i438;
        int i440 = i426 + 14;
        Z4 = i440;
        ud = i439;
        int i441 = i426 + 15;
        Z4 = i441;
        vd = i440;
        int i442 = i426 + 16;
        Z4 = i442;
        wd = i441;
        int i443 = i426 + 17;
        Z4 = i443;
        xd = i442;
        int i444 = i426 + 18;
        Z4 = i444;
        yd = i443;
        int i445 = i426 + 19;
        Z4 = i445;
        zd = i444;
        int i446 = i426 + 20;
        Z4 = i446;
        Ad = i445;
        int i447 = i426 + 21;
        Z4 = i447;
        Bd = i446;
        int i448 = i426 + 22;
        Z4 = i448;
        Cd = i447;
        int i449 = i426 + 23;
        Z4 = i449;
        Dd = i448;
        int i450 = i426 + 24;
        Z4 = i450;
        Ed = i449;
        int i451 = i426 + 25;
        Z4 = i451;
        Fd = i450;
        int i452 = i426 + 26;
        Z4 = i452;
        Gd = i451;
        int i453 = i426 + 27;
        Z4 = i453;
        Hd = i452;
        int i454 = i426 + 28;
        Z4 = i454;
        Id = i453;
        int i455 = i426 + 29;
        Z4 = i455;
        Jd = i454;
        int i456 = i426 + 30;
        Z4 = i456;
        Kd = i455;
        int i457 = i426 + 31;
        Z4 = i457;
        Ld = i456;
        int i458 = i426 + 32;
        Z4 = i458;
        Md = i457;
        int i459 = i426 + 33;
        Z4 = i459;
        Nd = i458;
        int i460 = i426 + 34;
        Z4 = i460;
        Od = i459;
        int i461 = i426 + 35;
        Z4 = i461;
        Pd = i460;
        int i462 = i426 + 36;
        Z4 = i462;
        Qd = i461;
        int i463 = i426 + 37;
        Z4 = i463;
        Rd = i462;
        int i464 = i426 + 38;
        Z4 = i464;
        Sd = i463;
        int i465 = i426 + 39;
        Z4 = i465;
        Td = i464;
        int i466 = i426 + 40;
        Z4 = i466;
        Ud = i465;
        int i467 = i426 + 41;
        Z4 = i467;
        Vd = i466;
        int i468 = i426 + 42;
        Z4 = i468;
        Wd = i467;
        int i469 = i426 + 43;
        Z4 = i469;
        Xd = i468;
        int i470 = i426 + 44;
        Z4 = i470;
        Yd = i469;
        int i471 = i426 + 45;
        Z4 = i471;
        Zd = i470;
        int i472 = i426 + 46;
        Z4 = i472;
        ae = i471;
        Z4 = i426 + 47;
        be = i472;
        int i473 = Z4;
        int i474 = i473 + 1;
        Z4 = i474;
        ce = i473;
        int i475 = i473 + 2;
        Z4 = i475;
        de = i474;
        int i476 = i473 + 3;
        Z4 = i476;
        ee = i475;
        int i477 = i473 + 4;
        Z4 = i477;
        fe = i476;
        int i478 = i473 + 5;
        Z4 = i478;
        ge = i477;
        int i479 = i473 + 6;
        Z4 = i479;
        he = i478;
        int i480 = i473 + 7;
        Z4 = i480;
        ie = i479;
        int i481 = i473 + 8;
        Z4 = i481;
        je = i480;
        int i482 = i473 + 9;
        Z4 = i482;
        ke = i481;
        int i483 = i473 + 10;
        Z4 = i483;
        le = i482;
        int i484 = i473 + 11;
        Z4 = i484;
        me = i483;
        int i485 = i473 + 12;
        Z4 = i485;
        ne = i484;
        int i486 = i473 + 13;
        Z4 = i486;
        oe = i485;
        int i487 = i473 + 14;
        Z4 = i487;
        pe = i486;
        int i488 = i473 + 15;
        Z4 = i488;
        qe = i487;
        int i489 = i473 + 16;
        Z4 = i489;
        re = i488;
        int i490 = i473 + 17;
        Z4 = i490;
        se = i489;
        int i491 = i473 + 18;
        Z4 = i491;
        te = i490;
        int i492 = i473 + 19;
        Z4 = i492;
        ue = i491;
        int i493 = i473 + 20;
        Z4 = i493;
        ve = i492;
        int i494 = i473 + 21;
        Z4 = i494;
        we = i493;
        int i495 = i473 + 22;
        Z4 = i495;
        xe = i494;
        int i496 = i473 + 23;
        Z4 = i496;
        ye = i495;
        int i497 = i473 + 24;
        Z4 = i497;
        ze = i496;
        int i498 = i473 + 25;
        Z4 = i498;
        Ae = i497;
        int i499 = i473 + 26;
        Z4 = i499;
        Be = i498;
        int i500 = i473 + 27;
        Z4 = i500;
        Ce = i499;
        int i501 = i473 + 28;
        Z4 = i501;
        De = i500;
        int i502 = i473 + 29;
        Z4 = i502;
        Ee = i501;
        int i503 = i473 + 30;
        Z4 = i503;
        Fe = i502;
        int i504 = i473 + 31;
        Z4 = i504;
        Ge = i503;
        int i505 = i473 + 32;
        Z4 = i505;
        He = i504;
        int i506 = i473 + 33;
        Z4 = i506;
        Ie = i505;
        int i507 = i473 + 34;
        Z4 = i507;
        Je = i506;
        int i508 = i473 + 35;
        Z4 = i508;
        Ke = i507;
        int i509 = i473 + 36;
        Z4 = i509;
        Le = i508;
        int i510 = i473 + 37;
        Z4 = i510;
        Me = i509;
        int i511 = i473 + 38;
        Z4 = i511;
        Ne = i510;
        int i512 = i473 + 39;
        Z4 = i512;
        Oe = i511;
        int i513 = i473 + 40;
        Z4 = i513;
        Pe = i512;
        int i514 = i473 + 41;
        Z4 = i514;
        Qe = i513;
        int i515 = i473 + 42;
        Z4 = i515;
        Re = i514;
        int i516 = i473 + 43;
        Z4 = i516;
        Se = i515;
        int i517 = i473 + 44;
        Z4 = i517;
        Te = i516;
        int i518 = i473 + 45;
        Z4 = i518;
        Ue = i517;
        int i519 = i473 + 46;
        Z4 = i519;
        Ve = i518;
        Z4 = i473 + 47;
        We = i519;
        int i520 = Z4;
        int i521 = i520 + 1;
        Z4 = i521;
        Xe = i520;
        int i522 = i520 + 2;
        Z4 = i522;
        Ye = i521;
        int i523 = i520 + 3;
        Z4 = i523;
        Ze = i522;
        int i524 = i520 + 4;
        Z4 = i524;
        af = i523;
        int i525 = i520 + 5;
        Z4 = i525;
        bf = i524;
        int i526 = i520 + 6;
        Z4 = i526;
        cf = i525;
        int i527 = i520 + 7;
        Z4 = i527;
        df = i526;
        int i528 = i520 + 8;
        Z4 = i528;
        ef = i527;
        int i529 = i520 + 9;
        Z4 = i529;
        ff = i528;
        int i530 = i520 + 10;
        Z4 = i530;
        gf = i529;
        int i531 = i520 + 11;
        Z4 = i531;
        hf = i530;
        int i532 = i520 + 12;
        Z4 = i532;
        jf = i531;
        int i533 = i520 + 13;
        Z4 = i533;
        kf = i532;
        int i534 = i520 + 14;
        Z4 = i534;
        lf = i533;
        int i535 = i520 + 15;
        Z4 = i535;
        mf = i534;
        int i536 = i520 + 16;
        Z4 = i536;
        nf = i535;
        int i537 = i520 + 17;
        Z4 = i537;
        of = i536;
        int i538 = i520 + 18;
        Z4 = i538;
        pf = i537;
        int i539 = i520 + 19;
        Z4 = i539;
        qf = i538;
        int i540 = i520 + 20;
        Z4 = i540;
        rf = i539;
        int i541 = i520 + 21;
        Z4 = i541;
        sf = i540;
        int i542 = i520 + 22;
        Z4 = i542;
        tf = i541;
        int i543 = i520 + 23;
        Z4 = i543;
        uf = i542;
        int i544 = i520 + 24;
        Z4 = i544;
        vf = i543;
        int i545 = i520 + 25;
        Z4 = i545;
        wf = i544;
        int i546 = i520 + 26;
        Z4 = i546;
        xf = i545;
        int i547 = i520 + 27;
        Z4 = i547;
        yf = i546;
        int i548 = i520 + 28;
        Z4 = i548;
        zf = i547;
        int i549 = i520 + 29;
        Z4 = i549;
        Af = i548;
        int i550 = i520 + 30;
        Z4 = i550;
        Bf = i549;
        int i551 = i520 + 31;
        Z4 = i551;
        Cf = i550;
        int i552 = i520 + 32;
        Z4 = i552;
        Df = i551;
        int i553 = i520 + 33;
        Z4 = i553;
        Ef = i552;
        int i554 = i520 + 34;
        Z4 = i554;
        Ff = i553;
        int i555 = i520 + 35;
        Z4 = i555;
        Gf = i554;
        int i556 = i520 + 36;
        Z4 = i556;
        Hf = i555;
        int i557 = i520 + 37;
        Z4 = i557;
        If = i556;
        int i558 = i520 + 38;
        Z4 = i558;
        Jf = i557;
        int i559 = i520 + 39;
        Z4 = i559;
        Kf = i558;
        int i560 = i520 + 40;
        Z4 = i560;
        Lf = i559;
        int i561 = i520 + 41;
        Z4 = i561;
        Mf = i560;
        int i562 = i520 + 42;
        Z4 = i562;
        Nf = i561;
        int i563 = i520 + 43;
        Z4 = i563;
        Of = i562;
        int i564 = i520 + 44;
        Z4 = i564;
        Pf = i563;
        int i565 = i520 + 45;
        Z4 = i565;
        Qf = i564;
        int i566 = i520 + 46;
        Z4 = i566;
        Rf = i565;
        Z4 = i520 + 47;
        Sf = i566;
        int i567 = Z4;
        int i568 = i567 + 1;
        Z4 = i568;
        Tf = i567;
        int i569 = i567 + 2;
        Z4 = i569;
        Uf = i568;
        int i570 = i567 + 3;
        Z4 = i570;
        Vf = i569;
        int i571 = i567 + 4;
        Z4 = i571;
        Wf = i570;
        int i572 = i567 + 5;
        Z4 = i572;
        Xf = i571;
        int i573 = i567 + 6;
        Z4 = i573;
        Yf = i572;
        int i574 = i567 + 7;
        Z4 = i574;
        Zf = i573;
        int i575 = i567 + 8;
        Z4 = i575;
        ag = i574;
        int i576 = i567 + 9;
        Z4 = i576;
        bg = i575;
        int i577 = i567 + 10;
        Z4 = i577;
        cg = i576;
        int i578 = i567 + 11;
        Z4 = i578;
        dg = i577;
        int i579 = i567 + 12;
        Z4 = i579;
        eg = i578;
        int i580 = i567 + 13;
        Z4 = i580;
        fg = i579;
        int i581 = i567 + 14;
        Z4 = i581;
        gg = i580;
        int i582 = i567 + 15;
        Z4 = i582;
        hg = i581;
        int i583 = i567 + 16;
        Z4 = i583;
        ig = i582;
        int i584 = i567 + 17;
        Z4 = i584;
        jg = i583;
        int i585 = i567 + 18;
        Z4 = i585;
        kg = i584;
        int i586 = i567 + 19;
        Z4 = i586;
        lg = i585;
        int i587 = i567 + 20;
        Z4 = i587;
        mg = i586;
        int i588 = i567 + 21;
        Z4 = i588;
        ng = i587;
        int i589 = i567 + 22;
        Z4 = i589;
        og = i588;
        int i590 = i567 + 23;
        Z4 = i590;
        pg = i589;
        int i591 = i567 + 24;
        Z4 = i591;
        qg = i590;
        int i592 = i567 + 25;
        Z4 = i592;
        rg = i591;
        int i593 = i567 + 26;
        Z4 = i593;
        sg = i592;
        int i594 = i567 + 27;
        Z4 = i594;
        tg = i593;
        int i595 = i567 + 28;
        Z4 = i595;
        ug = i594;
        int i596 = i567 + 29;
        Z4 = i596;
        vg = i595;
        int i597 = i567 + 30;
        Z4 = i597;
        wg = i596;
        int i598 = i567 + 31;
        Z4 = i598;
        xg = i597;
        int i599 = i567 + 32;
        Z4 = i599;
        yg = i598;
        int i600 = i567 + 33;
        Z4 = i600;
        zg = i599;
        int i601 = i567 + 34;
        Z4 = i601;
        Ag = i600;
        int i602 = i567 + 35;
        Z4 = i602;
        Bg = i601;
        int i603 = i567 + 36;
        Z4 = i603;
        Cg = i602;
        int i604 = i567 + 37;
        Z4 = i604;
        Dg = i603;
        int i605 = i567 + 38;
        Z4 = i605;
        Eg = i604;
        int i606 = i567 + 39;
        Z4 = i606;
        Fg = i605;
        int i607 = i567 + 40;
        Z4 = i607;
        Gg = i606;
        int i608 = i567 + 41;
        Z4 = i608;
        Hg = i607;
        int i609 = i567 + 42;
        Z4 = i609;
        Ig = i608;
        int i610 = i567 + 43;
        Z4 = i610;
        Jg = i609;
        int i611 = i567 + 44;
        Z4 = i611;
        Kg = i610;
        int i612 = i567 + 45;
        Z4 = i612;
        Lg = i611;
        int i613 = i567 + 46;
        Z4 = i613;
        Mg = i612;
        Z4 = i567 + 47;
        Ng = i613;
        int i614 = Z4;
        int i615 = i614 + 1;
        Z4 = i615;
        Og = i614;
        int i616 = i614 + 2;
        Z4 = i616;
        Pg = i615;
        int i617 = i614 + 3;
        Z4 = i617;
        Qg = i616;
        int i618 = i614 + 4;
        Z4 = i618;
        Rg = i617;
        int i619 = i614 + 5;
        Z4 = i619;
        Sg = i618;
        int i620 = i614 + 6;
        Z4 = i620;
        Tg = i619;
        int i621 = i614 + 7;
        Z4 = i621;
        Ug = i620;
        int i622 = i614 + 8;
        Z4 = i622;
        Vg = i621;
        int i623 = i614 + 9;
        Z4 = i623;
        Wg = i622;
        int i624 = i614 + 10;
        Z4 = i624;
        Xg = i623;
        int i625 = i614 + 11;
        Z4 = i625;
        Yg = i624;
        int i626 = i614 + 12;
        Z4 = i626;
        Zg = i625;
        int i627 = i614 + 13;
        Z4 = i627;
        ah = i626;
        int i628 = i614 + 14;
        Z4 = i628;
        bh = i627;
        int i629 = i614 + 15;
        Z4 = i629;
        ch = i628;
        int i630 = i614 + 16;
        Z4 = i630;
        dh = i629;
        int i631 = i614 + 17;
        Z4 = i631;
        eh = i630;
        int i632 = i614 + 18;
        Z4 = i632;
        fh = i631;
        int i633 = i614 + 19;
        Z4 = i633;
        gh = i632;
        int i634 = i614 + 20;
        Z4 = i634;
        hh = i633;
        int i635 = i614 + 21;
        Z4 = i635;
        ih = i634;
        int i636 = i614 + 22;
        Z4 = i636;
        jh = i635;
        int i637 = i614 + 23;
        Z4 = i637;
        kh = i636;
        int i638 = i614 + 24;
        Z4 = i638;
        lh = i637;
        int i639 = i614 + 25;
        Z4 = i639;
        mh = i638;
        int i640 = i614 + 26;
        Z4 = i640;
        nh = i639;
        int i641 = i614 + 27;
        Z4 = i641;
        oh = i640;
        int i642 = i614 + 28;
        Z4 = i642;
        ph = i641;
        int i643 = i614 + 29;
        Z4 = i643;
        qh = i642;
        int i644 = i614 + 30;
        Z4 = i644;
        rh = i643;
        int i645 = i614 + 31;
        Z4 = i645;
        sh = i644;
        int i646 = i614 + 32;
        Z4 = i646;
        th = i645;
        int i647 = i614 + 33;
        Z4 = i647;
        uh = i646;
        int i648 = i614 + 34;
        Z4 = i648;
        vh = i647;
        int i649 = i614 + 35;
        Z4 = i649;
        wh = i648;
        int i650 = i614 + 36;
        Z4 = i650;
        xh = i649;
        int i651 = i614 + 37;
        Z4 = i651;
        yh = i650;
        int i652 = i614 + 38;
        Z4 = i652;
        zh = i651;
        int i653 = i614 + 39;
        Z4 = i653;
        Ah = i652;
        int i654 = i614 + 40;
        Z4 = i654;
        Bh = i653;
        int i655 = i614 + 41;
        Z4 = i655;
        Ch = i654;
        int i656 = i614 + 42;
        Z4 = i656;
        Dh = i655;
        int i657 = i614 + 43;
        Z4 = i657;
        Eh = i656;
        int i658 = i614 + 44;
        Z4 = i658;
        Fh = i657;
        int i659 = i614 + 45;
        Z4 = i659;
        Gh = i658;
        int i660 = i614 + 46;
        Z4 = i660;
        Hh = i659;
        Z4 = i614 + 47;
        Ih = i660;
        int i661 = Z4;
        int i662 = i661 + 1;
        Z4 = i662;
        Jh = i661;
        int i663 = i661 + 2;
        Z4 = i663;
        Kh = i662;
        int i664 = i661 + 3;
        Z4 = i664;
        Lh = i663;
        int i665 = i661 + 4;
        Z4 = i665;
        Mh = i664;
        int i666 = i661 + 5;
        Z4 = i666;
        Nh = i665;
        int i667 = i661 + 6;
        Z4 = i667;
        Oh = i666;
        int i668 = i661 + 7;
        Z4 = i668;
        Ph = i667;
        int i669 = i661 + 8;
        Z4 = i669;
        Qh = i668;
        int i670 = i661 + 9;
        Z4 = i670;
        Rh = i669;
        int i671 = i661 + 10;
        Z4 = i671;
        Sh = i670;
        int i672 = i661 + 11;
        Z4 = i672;
        Th = i671;
        int i673 = i661 + 12;
        Z4 = i673;
        Uh = i672;
        int i674 = i661 + 13;
        Z4 = i674;
        Vh = i673;
        int i675 = i661 + 14;
        Z4 = i675;
        Wh = i674;
        int i676 = i661 + 15;
        Z4 = i676;
        Xh = i675;
        int i677 = i661 + 16;
        Z4 = i677;
        Yh = i676;
        int i678 = i661 + 17;
        Z4 = i678;
        Zh = i677;
        int i679 = i661 + 18;
        Z4 = i679;
        ai = i678;
        int i680 = i661 + 19;
        Z4 = i680;
        bi = i679;
        int i681 = i661 + 20;
        Z4 = i681;
        ci = i680;
        int i682 = i661 + 21;
        Z4 = i682;
        di = i681;
        int i683 = i661 + 22;
        Z4 = i683;
        ei = i682;
        int i684 = i661 + 23;
        Z4 = i684;
        fi = i683;
        int i685 = i661 + 24;
        Z4 = i685;
        gi = i684;
        int i686 = i661 + 25;
        Z4 = i686;
        hi = i685;
        int i687 = i661 + 26;
        Z4 = i687;
        ii = i686;
        int i688 = i661 + 27;
        Z4 = i688;
        ji = i687;
        int i689 = i661 + 28;
        Z4 = i689;
        ki = i688;
        int i690 = i661 + 29;
        Z4 = i690;
        li = i689;
        int i691 = i661 + 30;
        Z4 = i691;
        mi = i690;
        int i692 = i661 + 31;
        Z4 = i692;
        ni = i691;
        int i693 = i661 + 32;
        Z4 = i693;
        oi = i692;
        int i694 = i661 + 33;
        Z4 = i694;
        pi = i693;
        int i695 = i661 + 34;
        Z4 = i695;
        qi = i694;
        int i696 = i661 + 35;
        Z4 = i696;
        ri = i695;
        int i697 = i661 + 36;
        Z4 = i697;
        si = i696;
        int i698 = i661 + 37;
        Z4 = i698;
        ti = i697;
        int i699 = i661 + 38;
        Z4 = i699;
        ui = i698;
        int i700 = i661 + 39;
        Z4 = i700;
        vi = i699;
        int i701 = i661 + 40;
        Z4 = i701;
        wi = i700;
        int i702 = i661 + 41;
        Z4 = i702;
        xi = i701;
        int i703 = i661 + 42;
        Z4 = i703;
        yi = i702;
        int i704 = i661 + 43;
        Z4 = i704;
        zi = i703;
        int i705 = i661 + 44;
        Z4 = i705;
        Ai = i704;
        int i706 = i661 + 45;
        Z4 = i706;
        Bi = i705;
        int i707 = i661 + 46;
        Z4 = i707;
        Ci = i706;
        Z4 = i661 + 47;
        Di = i707;
        int i708 = Z4;
        int i709 = i708 + 1;
        Z4 = i709;
        Ei = i708;
        int i710 = i708 + 2;
        Z4 = i710;
        Fi = i709;
        int i711 = i708 + 3;
        Z4 = i711;
        Gi = i710;
        int i712 = i708 + 4;
        Z4 = i712;
        Hi = i711;
        int i713 = i708 + 5;
        Z4 = i713;
        Ii = i712;
        int i714 = i708 + 6;
        Z4 = i714;
        Ji = i713;
        int i715 = i708 + 7;
        Z4 = i715;
        Ki = i714;
        int i716 = i708 + 8;
        Z4 = i716;
        Li = i715;
        int i717 = i708 + 9;
        Z4 = i717;
        Mi = i716;
        int i718 = i708 + 10;
        Z4 = i718;
        Ni = i717;
        int i719 = i708 + 11;
        Z4 = i719;
        Oi = i718;
        int i720 = i708 + 12;
        Z4 = i720;
        Pi = i719;
        int i721 = i708 + 13;
        Z4 = i721;
        Qi = i720;
        int i722 = i708 + 14;
        Z4 = i722;
        Ri = i721;
        int i723 = i708 + 15;
        Z4 = i723;
        Si = i722;
        int i724 = i708 + 16;
        Z4 = i724;
        Ti = i723;
        int i725 = i708 + 17;
        Z4 = i725;
        Ui = i724;
        int i726 = i708 + 18;
        Z4 = i726;
        Vi = i725;
        int i727 = i708 + 19;
        Z4 = i727;
        Wi = i726;
        int i728 = i708 + 20;
        Z4 = i728;
        Xi = i727;
        int i729 = i708 + 21;
        Z4 = i729;
        Yi = i728;
        int i730 = i708 + 22;
        Z4 = i730;
        Zi = i729;
        int i731 = i708 + 23;
        Z4 = i731;
        aj = i730;
        int i732 = i708 + 24;
        Z4 = i732;
        bj = i731;
        int i733 = i708 + 25;
        Z4 = i733;
        cj = i732;
        int i734 = i708 + 26;
        Z4 = i734;
        dj = i733;
        int i735 = i708 + 27;
        Z4 = i735;
        ej = i734;
        int i736 = i708 + 28;
        Z4 = i736;
        fj = i735;
        int i737 = i708 + 29;
        Z4 = i737;
        gj = i736;
        int i738 = i708 + 30;
        Z4 = i738;
        hj = i737;
        int i739 = i708 + 31;
        Z4 = i739;
        ij = i738;
        int i740 = i708 + 32;
        Z4 = i740;
        jj = i739;
        int i741 = i708 + 33;
        Z4 = i741;
        kj = i740;
        int i742 = i708 + 34;
        Z4 = i742;
        lj = i741;
        int i743 = i708 + 35;
        Z4 = i743;
        mj = i742;
        int i744 = i708 + 36;
        Z4 = i744;
        nj = i743;
        int i745 = i708 + 37;
        Z4 = i745;
        oj = i744;
        int i746 = i708 + 38;
        Z4 = i746;
        pj = i745;
        int i747 = i708 + 39;
        Z4 = i747;
        qj = i746;
        int i748 = i708 + 40;
        Z4 = i748;
        rj = i747;
        int i749 = i708 + 41;
        Z4 = i749;
        sj = i748;
        int i750 = i708 + 42;
        Z4 = i750;
        tj = i749;
        int i751 = i708 + 43;
        Z4 = i751;
        uj = i750;
        int i752 = i708 + 44;
        Z4 = i752;
        vj = i751;
        int i753 = i708 + 45;
        Z4 = i753;
        wj = i752;
        int i754 = i708 + 46;
        Z4 = i754;
        xj = i753;
        Z4 = i708 + 47;
        yj = i754;
        int i755 = Z4;
        int i756 = i755 + 1;
        Z4 = i756;
        zj = i755;
        int i757 = i755 + 2;
        Z4 = i757;
        Aj = i756;
        int i758 = i755 + 3;
        Z4 = i758;
        Bj = i757;
        int i759 = i755 + 4;
        Z4 = i759;
        Cj = i758;
        int i760 = i755 + 5;
        Z4 = i760;
        Dj = i759;
        int i761 = i755 + 6;
        Z4 = i761;
        Ej = i760;
        int i762 = i755 + 7;
        Z4 = i762;
        Fj = i761;
        int i763 = i755 + 8;
        Z4 = i763;
        Gj = i762;
        int i764 = i755 + 9;
        Z4 = i764;
        Hj = i763;
        int i765 = i755 + 10;
        Z4 = i765;
        Ij = i764;
        int i766 = i755 + 11;
        Z4 = i766;
        Jj = i765;
        int i767 = i755 + 12;
        Z4 = i767;
        Kj = i766;
        int i768 = i755 + 13;
        Z4 = i768;
        Lj = i767;
        int i769 = i755 + 14;
        Z4 = i769;
        Mj = i768;
        int i770 = i755 + 15;
        Z4 = i770;
        Nj = i769;
        int i771 = i755 + 16;
        Z4 = i771;
        Oj = i770;
        int i772 = i755 + 17;
        Z4 = i772;
        Pj = i771;
        int i773 = i755 + 18;
        Z4 = i773;
        Qj = i772;
        int i774 = i755 + 19;
        Z4 = i774;
        Rj = i773;
        int i775 = i755 + 20;
        Z4 = i775;
        Sj = i774;
        int i776 = i755 + 21;
        Z4 = i776;
        Tj = i775;
        int i777 = i755 + 22;
        Z4 = i777;
        Uj = i776;
        int i778 = i755 + 23;
        Z4 = i778;
        Vj = i777;
        int i779 = i755 + 24;
        Z4 = i779;
        Wj = i778;
        int i780 = i755 + 25;
        Z4 = i780;
        Xj = i779;
        int i781 = i755 + 26;
        Z4 = i781;
        Yj = i780;
        int i782 = i755 + 27;
        Z4 = i782;
        Zj = i781;
        int i783 = i755 + 28;
        Z4 = i783;
        ak = i782;
        int i784 = i755 + 29;
        Z4 = i784;
        bk = i783;
        int i785 = i755 + 30;
        Z4 = i785;
        ck = i784;
        int i786 = i755 + 31;
        Z4 = i786;
        dk = i785;
        int i787 = i755 + 32;
        Z4 = i787;
        ek = i786;
        int i788 = i755 + 33;
        Z4 = i788;
        fk = i787;
        int i789 = i755 + 34;
        Z4 = i789;
        gk = i788;
        int i790 = i755 + 35;
        Z4 = i790;
        hk = i789;
        int i791 = i755 + 36;
        Z4 = i791;
        ik = i790;
        int i792 = i755 + 37;
        Z4 = i792;
        jk = i791;
        kk = new int[]{i783, i784, i785, i786, i787, i788, i789, i790, i791};
        int i793 = i755 + 38;
        Z4 = i793;
        lk = i792;
        int i794 = i755 + 39;
        Z4 = i794;
        mk = i793;
        int i795 = i755 + 40;
        Z4 = i795;
        nk = i794;
        int i796 = i755 + 41;
        Z4 = i796;
        ok = i795;
        int i797 = i755 + 42;
        Z4 = i797;
        pk = i796;
        int i798 = i755 + 43;
        Z4 = i798;
        qk = i797;
        int i799 = i755 + 44;
        Z4 = i799;
        rk = i798;
        int i800 = i755 + 45;
        Z4 = i800;
        sk = i799;
        Z4 = i755 + 46;
        tk = i800;
        int i801 = Z4;
        int i802 = i801 + 1;
        Z4 = i802;
        uk = i801;
        int i803 = i801 + 2;
        Z4 = i803;
        vk = i802;
        int i804 = i801 + 3;
        Z4 = i804;
        wk = i803;
        int i805 = i801 + 4;
        Z4 = i805;
        xk = i804;
        int i806 = i801 + 5;
        Z4 = i806;
        yk = i805;
        int i807 = i801 + 6;
        Z4 = i807;
        zk = i806;
        int i808 = i801 + 7;
        Z4 = i808;
        Ak = i807;
        int i809 = i801 + 8;
        Z4 = i809;
        Bk = i808;
        int i810 = i801 + 9;
        Z4 = i810;
        Ck = i809;
        int i811 = i801 + 10;
        Z4 = i811;
        Dk = i810;
        int i812 = i801 + 11;
        Z4 = i812;
        Ek = i811;
        int i813 = i801 + 12;
        Z4 = i813;
        Fk = i812;
        int i814 = i801 + 13;
        Z4 = i814;
        Gk = i813;
        int i815 = i801 + 14;
        Z4 = i815;
        Hk = i814;
        int i816 = i801 + 15;
        Z4 = i816;
        Ik = i815;
        int i817 = i801 + 16;
        Z4 = i817;
        Jk = i816;
        int i818 = i801 + 17;
        Z4 = i818;
        Kk = i817;
        int i819 = i801 + 18;
        Z4 = i819;
        Lk = i818;
        int i820 = i801 + 19;
        Z4 = i820;
        Mk = i819;
        int i821 = i801 + 20;
        Z4 = i821;
        Nk = i820;
        int i822 = i801 + 21;
        Z4 = i822;
        Ok = i821;
        int i823 = i801 + 22;
        Z4 = i823;
        Pk = i822;
        int i824 = i801 + 23;
        Z4 = i824;
        Qk = i823;
        int i825 = i801 + 24;
        Z4 = i825;
        Rk = i824;
        int i826 = i801 + 25;
        Z4 = i826;
        Sk = i825;
        int i827 = i801 + 26;
        Z4 = i827;
        Tk = i826;
        int i828 = i801 + 27;
        Z4 = i828;
        Uk = i827;
        int i829 = i801 + 28;
        Z4 = i829;
        Vk = i828;
        int i830 = i801 + 29;
        Z4 = i830;
        Wk = i829;
        int i831 = i801 + 30;
        Z4 = i831;
        Xk = i830;
        int i832 = i801 + 31;
        Z4 = i832;
        Yk = i831;
        int i833 = i801 + 32;
        Z4 = i833;
        Zk = i832;
        int i834 = i801 + 33;
        Z4 = i834;
        al = i833;
        int i835 = i801 + 34;
        Z4 = i835;
        bl = i834;
        int i836 = i801 + 35;
        Z4 = i836;
        cl = i835;
        int i837 = i801 + 36;
        Z4 = i837;
        dl = i836;
        int i838 = i801 + 37;
        Z4 = i838;
        el = i837;
        int i839 = i801 + 38;
        Z4 = i839;
        fl = i838;
        int i840 = i801 + 39;
        Z4 = i840;
        gl = i839;
        int i841 = i801 + 40;
        Z4 = i841;
        hl = i840;
        int i842 = i801 + 41;
        Z4 = i842;
        il = i841;
        int i843 = i801 + 42;
        Z4 = i843;
        jl = i842;
        int i844 = i801 + 43;
        Z4 = i844;
        kl = i843;
        int i845 = i801 + 44;
        Z4 = i845;
        ll = i844;
        int i846 = i801 + 45;
        Z4 = i846;
        ml = i845;
        int i847 = i801 + 46;
        Z4 = i847;
        nl = i846;
        Z4 = i801 + 47;
        ol = i847;
        int i848 = Z4;
        int i849 = i848 + 1;
        Z4 = i849;
        pl = i848;
        ql = new int[]{i838};
        int i850 = i848 + 2;
        Z4 = i850;
        rl = i849;
        int i851 = i848 + 3;
        Z4 = i851;
        sl = i850;
        int i852 = i848 + 4;
        Z4 = i852;
        tl = i851;
        int i853 = i848 + 5;
        Z4 = i853;
        ul = i852;
        int i854 = i848 + 6;
        Z4 = i854;
        vl = i853;
        int i855 = i848 + 7;
        Z4 = i855;
        wl = i854;
        int i856 = i848 + 8;
        Z4 = i856;
        xl = i855;
        int i857 = i848 + 9;
        Z4 = i857;
        yl = i856;
        int i858 = i848 + 10;
        Z4 = i858;
        zl = i857;
        int i859 = i848 + 11;
        Z4 = i859;
        Al = i858;
        int i860 = i848 + 12;
        Z4 = i860;
        Bl = i859;
        int i861 = i848 + 13;
        Z4 = i861;
        Cl = i860;
        int i862 = i848 + 14;
        Z4 = i862;
        Dl = i861;
        int i863 = i848 + 15;
        Z4 = i863;
        El = i862;
        int i864 = i848 + 16;
        Z4 = i864;
        Fl = i863;
        int i865 = i848 + 17;
        Z4 = i865;
        Gl = i864;
        int i866 = i848 + 18;
        Z4 = i866;
        Hl = i865;
        int i867 = i848 + 19;
        Z4 = i867;
        Il = i866;
        int i868 = i848 + 20;
        Z4 = i868;
        Jl = i867;
        int i869 = i848 + 21;
        Z4 = i869;
        Kl = i868;
        int i870 = i848 + 22;
        Z4 = i870;
        Ll = i869;
        int i871 = i848 + 23;
        Z4 = i871;
        Ml = i870;
        int i872 = i848 + 24;
        Z4 = i872;
        Nl = i871;
        int i873 = i848 + 25;
        Z4 = i873;
        Ol = i872;
        int i874 = i848 + 26;
        Z4 = i874;
        Pl = i873;
        int i875 = i848 + 27;
        Z4 = i875;
        Ql = i874;
        int i876 = i848 + 28;
        Z4 = i876;
        Rl = i875;
        int i877 = i848 + 29;
        Z4 = i877;
        Sl = i876;
        int i878 = i848 + 30;
        Z4 = i878;
        Tl = i877;
        Z4 = i848 + 31;
        Ul = i878;
        Vl = new HashMap();
        Wl = new HashMap();
        Xl = new HashMap();
        Yl = new HashMap();
        SparseIntArray sparseIntArray = new SparseIntArray();
        am = sparseIntArray;
        bm = new HashSet();
        gm = new ThreadLocal();
        hm = new ThreadLocal();
        im = new ThreadLocal();
        jm = new ThreadLocal();
        km = new ThreadLocal();
        Zl = xef.b();
        int i879 = X5;
        sparseIntArray.put(i856, i879);
        int i880 = U6;
        sparseIntArray.put(i857, i880);
        sparseIntArray.put(i859, i880);
        sparseIntArray.put(tj, Li);
        sparseIntArray.put(vj, k7);
        sparseIntArray.put(Ua, nc);
        int i881 = xi;
        sparseIntArray.put(i858, i881);
        sparseIntArray.put(yi, i881);
        sparseIntArray.put(V5, i880);
        int i882 = W5;
        int i883 = t6;
        sparseIntArray.put(i882, i883);
        sparseIntArray.put(Dd, zi);
        int i884 = Ed;
        int i885 = Lb;
        sparseIntArray.put(i884, i885);
        sparseIntArray.put(Mb, i885);
        sparseIntArray.put(Wd, Yd);
        sparseIntArray.put(Xd, Zd);
        sparseIntArray.put(Dj, Cj);
        sparseIntArray.put(ge, fe);
        sparseIntArray.put(ic, hc);
        sparseIntArray.put(uf, Bf);
        sparseIntArray.put(Zi, Wi);
        sparseIntArray.put(Fi, i881);
        sparseIntArray.put(Z6, i883);
        sparseIntArray.put(fd, la);
        sparseIntArray.put(oa, i879);
        sparseIntArray.put(Ab, lb);
        sparseIntArray.put(gd, Oc);
        sparseIntArray.put(Bb, mb);
        SparseIntArray sparseIntArray2 = am;
        sparseIntArray2.put(G5, i880);
        sparseIntArray2.put(H5, C9);
        sparseIntArray2.put(Mi, I9);
        sparseIntArray2.put(ui, i880);
        sparseIntArray2.put(ia, ea);
        sparseIntArray2.put(N8, h6);
        int i886 = o6;
        int i887 = C6;
        sparseIntArray2.put(i886, i887);
        sparseIntArray2.put(p6, i887);
        sparseIntArray2.put(oj, bg);
        int i888 = pj;
        int i889 = ag;
        sparseIntArray2.put(i888, i889);
        sparseIntArray2.put(qj, i889);
        int i890 = Y5;
        int i891 = X5;
        sparseIntArray2.put(i890, i891);
        sparseIntArray2.put(Z5, i891);
        sparseIntArray2.put(I6, G6);
        sparseIntArray2.put(J6, H6);
        sparseIntArray2.put(K6, i891);
        sparseIntArray2.put(L6, i891);
        sparseIntArray2.put(a6, i891);
        sparseIntArray2.put(B7, v7);
        sparseIntArray2.put(C7, w7);
        int i892 = M6;
        int i893 = c6;
        sparseIntArray2.put(i892, i893);
        sparseIntArray2.put(N6, i893);
        sparseIntArray2.put(d6, i893);
        int i894 = zf;
        int i895 = yf;
        sparseIntArray2.put(i894, i895);
        sparseIntArray2.put(vf, i895);
        sparseIntArray2.put(Gf, k6);
        sparseIntArray2.put(Cf, Af);
        int i896 = rj;
        int i897 = Bf;
        sparseIntArray2.put(i896, i897);
        sparseIntArray2.put(sj, zj);
        sparseIntArray2.put(I5, i897);
        sparseIntArray2.put(J5, i895);
        SparseIntArray sparseIntArray3 = am;
        sparseIntArray3.put(K5, i895);
        int i898 = L5;
        int i899 = A6;
        sparseIntArray3.put(i898, i899);
        sparseIntArray3.put(ib, hf);
        sparseIntArray3.put(jb, i899);
        int i900 = M5;
        int i901 = v5;
        sparseIntArray3.put(i900, i901);
        sparseIntArray3.put(N5, i901);
        sparseIntArray3.put(O5, w5);
        sparseIntArray3.put(P5, wf);
        sparseIntArray3.put(G8, m8);
        int i902 = H8;
        int i903 = n8;
        sparseIntArray3.put(i902, i903);
        sparseIntArray3.put(I8, p8);
        sparseIntArray3.put(J8, i899);
        sparseIntArray3.put(K8, w8);
        sparseIntArray3.put(L8, x8);
        int i904 = c9;
        int i905 = a9;
        sparseIntArray3.put(i904, i905);
        int i906 = g9;
        int i907 = e9;
        sparseIntArray3.put(i906, i907);
        sparseIntArray3.put(S8, R8);
        sparseIntArray3.put(f9, i907);
        sparseIntArray3.put(h9, i907);
        sparseIntArray3.put(b9, i905);
        int i908 = G7;
        int i909 = P8;
        sparseIntArray3.put(i908, i909);
        int i910 = W8;
        int i911 = J9;
        sparseIntArray3.put(i910, i911);
        sparseIntArray3.put(X8, i909);
        int i912 = Y8;
        int i913 = I9;
        sparseIntArray3.put(i912, i913);
        sparseIntArray3.put(Z8, i913);
        sparseIntArray3.put(z8, D5);
        sparseIntArray3.put(d7, i909);
        int i914 = ja;
        int i915 = v8;
        sparseIntArray3.put(i914, i915);
        int i916 = ka;
        int i917 = mj;
        sparseIntArray3.put(i916, i917);
        sparseIntArray3.put(tb, i917);
        SparseIntArray sparseIntArray4 = am;
        int i918 = C8;
        int i919 = u8;
        sparseIntArray4.put(i918, i919);
        sparseIntArray4.put(D8, i915);
        sparseIntArray4.put(E8, i919);
        sparseIntArray4.put(F8, i903);
        sparseIntArray4.put(ki, b8);
        sparseIntArray4.put(G9, Y7);
        sparseIntArray4.put(xc, we);
        sparseIntArray4.put(B8, U6);
        int i920 = U9;
        int i921 = d5;
        sparseIntArray4.put(i920, i921);
        sparseIntArray4.put(V9, qd);
        sparseIntArray4.put(W9, i921);
        sparseIntArray4.put(X9, W6);
        sparseIntArray4.put(M8, m8);
        sparseIntArray4.put(p9, o9);
        sparseIntArray4.put(wb, ub);
        sparseIntArray4.put(xb, vb);
        sparseIntArray4.put(L9, i909);
        sparseIntArray4.put(M9, i911);
        sparseIntArray4.put(H7, E7);
        sparseIntArray4.put(Ai, zi);
        int i922 = Q5;
        int i923 = Bj;
        sparseIntArray4.put(i922, i923);
        sparseIntArray4.put(R5, i923);
        sparseIntArray4.put(dj, i921);
        int i924 = ej;
        int i925 = n6;
        sparseIntArray4.put(i924, i925);
        sparseIntArray4.put(fj, b5);
        sparseIntArray4.put(gj, c5);
        sparseIntArray4.put(Xi, i925);
        sparseIntArray4.put(aj, q6);
        int i926 = Gc;
        int i927 = xe;
        sparseIntArray4.put(i926, i927);
        SparseIntArray sparseIntArray5 = am;
        sparseIntArray5.put(fg, i927);
        int i928 = gg;
        sparseIntArray5.put(i928, He);
        sparseIntArray5.put(Hc, i928);
        int i929 = Y9;
        int i930 = ha;
        sparseIntArray5.put(i929, i930);
        sparseIntArray5.put(Z9, i930);
        int i931 = aa;
        int i932 = ea;
        sparseIntArray5.put(i931, i932);
        sparseIntArray5.put(ba, i932);
        sparseIntArray5.put(ig, M5);
        sparseIntArray5.put(Q9, v5);
        sparseIntArray5.put(i7, g6);
        sparseIntArray5.put(ni, s6);
        int i933 = oi;
        int i934 = F6;
        sparseIntArray5.put(i933, i934);
        sparseIntArray5.put(pi, i934);
        sparseIntArray5.put(qi, c6);
        sparseIntArray5.put(ga, fa);
        int i935 = Ad;
        int i936 = f8;
        sparseIntArray5.put(i935, i936);
        sparseIntArray5.put(Kc, i936);
        sparseIntArray5.put(Zb, dc);
        sparseIntArray5.put(ac, Yb);
        int i937 = t7;
        int i938 = X5;
        sparseIntArray5.put(i937, i938);
        int i939 = S5;
        int i940 = I7;
        sparseIntArray5.put(i939, i940);
        sparseIntArray5.put(lk, Te);
        sparseIntArray5.put(Dc, yc);
        sparseIntArray5.put(qk, lb);
        sparseIntArray5.put(rk, Qc);
        int i941 = nk;
        sparseIntArray5.put(i941, vd);
        sparseIntArray5.put(mk, Ib);
        sparseIntArray5.put(ok, i938);
        SparseIntArray sparseIntArray6 = am;
        sparseIntArray6.put(pk, i938);
        sparseIntArray6.put(T5, Sh);
        sparseIntArray6.put(Mk, O8);
        sparseIntArray6.put(Nk, a9);
        sparseIntArray6.put(F7, E7);
        sparseIntArray6.put(P7, i940);
        sparseIntArray6.put(Q7, J7);
        sparseIntArray6.put(R7, K7);
        sparseIntArray6.put(S7, L7);
        sparseIntArray6.put(T7, M7);
        sparseIntArray6.put(U7, N7);
        sparseIntArray6.put(V7, O7);
        sparseIntArray6.put(l9, k9);
        sparseIntArray6.put(Wj, gk);
        sparseIntArray6.put(Qj, ck);
        sparseIntArray6.put(Sj, fk);
        sparseIntArray6.put(Uj, bk);
        sparseIntArray6.put(Tj, hk);
        int i942 = Yj;
        int i943 = ik;
        sparseIntArray6.put(i942, i943);
        sparseIntArray6.put(Xj, i943);
        sparseIntArray6.put(Zj, jk);
        int i944 = fb;
        int i945 = U6;
        sparseIntArray6.put(i944, i945);
        sparseIntArray6.put(gb, i941);
        int i946 = Yh;
        sparseIntArray6.put(i946, Y6);
        int i947 = Zh;
        int i948 = X6;
        sparseIntArray6.put(i947, i948);
        sparseIntArray6.put(al, i946);
        int i949 = bl;
        int i950 = Zk;
        sparseIntArray6.put(i949, i950);
        SparseIntArray sparseIntArray7 = am;
        sparseIntArray7.put(cl, i947);
        sparseIntArray7.put(dl, i947);
        sparseIntArray7.put(hl, i950);
        int i951 = El;
        int i952 = A6;
        sparseIntArray7.put(i951, i952);
        sparseIntArray7.put(Dl, i945);
        sparseIntArray7.put(Cl, i952);
        sparseIntArray7.put(Fl, Ie);
        sparseIntArray7.put(Gl, Fe);
        int i953 = Hl;
        int i954 = b5;
        sparseIntArray7.put(i953, i954);
        sparseIntArray7.put(Il, i954);
        int i955 = Jl;
        int i956 = Je;
        sparseIntArray7.put(i955, i956);
        sparseIntArray7.put(Kl, i956);
        sparseIntArray7.put(Ll, i952);
        sparseIntArray7.put(u8, i952);
        sparseIntArray7.put(Pl, i952);
        sparseIntArray7.put(ei, i952);
        sparseIntArray7.put(Ql, i956);
        int i957 = Rl;
        sparseIntArray7.put(i957, k6);
        sparseIntArray7.put(Sl, c5);
        sparseIntArray7.put(Tl, i948);
        sparseIntArray7.put(Ul, dk);
        sparseIntArray7.put(lg, Pc);
        int i958 = mg;
        int i959 = xi;
        sparseIntArray7.put(i958, i959);
        int i960 = ng;
        int i961 = zi;
        sparseIntArray7.put(i960, i961);
        int i962 = og;
        int i963 = Bi;
        sparseIntArray7.put(i962, i963);
        int i964 = rg;
        int i965 = c8;
        sparseIntArray7.put(i964, i965);
        int i966 = ug;
        int i967 = f8;
        sparseIntArray7.put(i966, i967);
        sparseIntArray7.put(xg, i957);
        sparseIntArray7.put(Ag, Qc);
        sparseIntArray7.put(Bg, i959);
        sparseIntArray7.put(Cg, i961);
        sparseIntArray7.put(Dg, i963);
        sparseIntArray7.put(Gg, i965);
        sparseIntArray7.put(Jg, i967);
        am.put(Mg, i957);
        int i968 = 0;
        while (true) {
            int[] iArr = j8;
            if (i968 >= iArr.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr[i968]));
            i968++;
        }
        int i969 = 0;
        while (true) {
            int[] iArr2 = k8;
            if (i969 >= iArr2.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr2[i969]));
            i969++;
        }
        int i970 = 0;
        while (true) {
            int[] iArr3 = l8;
            if (i970 >= iArr3.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr3[i970]));
            i970++;
        }
        int i971 = 0;
        while (true) {
            int[] iArr4 = kk;
            int length = iArr4.length;
            hashSet = bm;
            if (i971 >= length) {
                break;
            }
            hashSet.add(Integer.valueOf(iArr4[i971]));
            i971++;
        }
        hashSet.add(Integer.valueOf(da));
        hashSet.add(Integer.valueOf(Qj));
        hashSet.add(Integer.valueOf(Rj));
        hashSet.add(Integer.valueOf(Sj));
        hashSet.add(Integer.valueOf(Tj));
        hashSet.add(Integer.valueOf(Uj));
        hashSet.add(Integer.valueOf(Vj));
        hashSet.add(Integer.valueOf(Wj));
        hashSet.add(Integer.valueOf(Xj));
        hashSet.add(Integer.valueOf(Yk));
        hashSet.add(Integer.valueOf(al));
        hashSet.add(Integer.valueOf(bl));
        hashSet.add(Integer.valueOf(cl));
        hashSet.add(Integer.valueOf(dl));
        hashSet.add(Integer.valueOf(el));
        hashSet.add(Integer.valueOf(gl));
        hashSet.add(Integer.valueOf(hl));
        hashSet.add(Integer.valueOf(il));
        hashSet.add(Integer.valueOf(jl));
        hashSet.add(Integer.valueOf(kl));
        hashSet.add(Integer.valueOf(ll));
        hashSet.add(Integer.valueOf(ml));
        hashSet.add(Integer.valueOf(nl));
        hashSet.add(Integer.valueOf(ol));
        hashSet.add(Integer.valueOf(pl));
        hashSet.add(Integer.valueOf(fh));
        hashSet.add(Integer.valueOf(oh));
        hashSet.add(Integer.valueOf(ph));
        hashSet.add(Integer.valueOf(qh));
        hashSet.add(Integer.valueOf(Bh));
        hashSet.add(Integer.valueOf(zh));
        hashSet.add(Integer.valueOf(Ah));
        hashSet.add(Integer.valueOf(eh));
        hashSet.add(Integer.valueOf(yh));
        hashSet.add(Integer.valueOf(gh));
        hashSet.add(Integer.valueOf(hh));
        hashSet.add(Integer.valueOf(ih));
        hashSet.add(Integer.valueOf(jh));
        hashSet.add(Integer.valueOf(kh));
        hashSet.add(Integer.valueOf(lh));
        hashSet.add(Integer.valueOf(mh));
        hashSet.add(Integer.valueOf(nh));
        hashSet.add(Integer.valueOf(xh));
        hashSet.add(Integer.valueOf(th));
        hashSet.add(Integer.valueOf(uh));
        hashSet.add(Integer.valueOf(vh));
        hashSet.add(Integer.valueOf(wh));
        hashSet.add(Integer.valueOf(rh));
        hashSet.add(Integer.valueOf(sh));
        HashSet hashSet2 = bm;
        hashSet2.add(Integer.valueOf(Sg));
        hashSet2.add(Integer.valueOf(Tg));
        hashSet2.add(Integer.valueOf(Ug));
        hashSet2.add(Integer.valueOf(Vg));
        hashSet2.add(Integer.valueOf(Pg));
        hashSet2.add(Integer.valueOf(Qg));
        hashSet2.add(Integer.valueOf(Rg));
        hashSet2.add(Integer.valueOf(bh));
        hashSet2.add(Integer.valueOf(ah));
        hashSet2.add(Integer.valueOf(Xg));
        hashSet2.add(Integer.valueOf(Wg));
        hashSet2.add(Integer.valueOf(ch));
        hashSet2.add(Integer.valueOf(Yg));
        hashSet2.add(Integer.valueOf(Zg));
        hashSet2.add(Integer.valueOf(Ng));
        hashSet2.add(Integer.valueOf(Og));
        hashSet2.add(Integer.valueOf(dh));
        hashSet2.add(Integer.valueOf(Ch));
        hashSet2.add(Integer.valueOf(Dh));
        hashSet2.add(Integer.valueOf(Eh));
        hashSet2.add(Integer.valueOf(Fh));
        hashSet2.add(Integer.valueOf(Gh));
        hashSet2.add(Integer.valueOf(Hh));
        hashSet2.add(Integer.valueOf(Ih));
        hashSet2.add(Integer.valueOf(Jh));
        hashSet2.add(Integer.valueOf(Kh));
        hashSet2.add(Integer.valueOf(Lh));
        hashSet2.add(Integer.valueOf(Mh));
        hashSet2.add(Integer.valueOf(Nh));
        hashSet2.add(Integer.valueOf(Oh));
        hashSet2.add(Integer.valueOf(Ph));
        hashSet2.add(Integer.valueOf(Qh));
        hashSet2.add(Integer.valueOf(Rh));
        hashSet2.add(Integer.valueOf(Sh));
        hashSet2.add(Integer.valueOf(Th));
        hashSet2.add(Integer.valueOf(Uh));
        hashSet2.add(Integer.valueOf(Vh));
        hashSet2.add(Integer.valueOf(Wh));
        hashSet2.add(Integer.valueOf(Xh));
        hashSet2.add(Integer.valueOf(tk));
        hashSet2.add(Integer.valueOf(uk));
        hashSet2.add(Integer.valueOf(vk));
        hashSet2.add(Integer.valueOf(wk));
        hashSet2.add(Integer.valueOf(xk));
        hashSet2.add(Integer.valueOf(yk));
        hashSet2.add(Integer.valueOf(zk));
        hashSet2.add(Integer.valueOf(Ak));
        hashSet2.add(Integer.valueOf(Bk));
        hashSet2.add(Integer.valueOf(Dk));
        HashSet hashSet3 = bm;
        hashSet3.add(Integer.valueOf(Ek));
        hashSet3.add(Integer.valueOf(Fk));
        hashSet3.add(Integer.valueOf(Qk));
        hashSet3.add(Integer.valueOf(Rk));
        hashSet3.add(Integer.valueOf(Sk));
        hashSet3.add(Integer.valueOf(Tk));
        hashSet3.add(Integer.valueOf(Uk));
        hashSet3.add(Integer.valueOf(Vk));
        ArrayList arrayList = new ArrayList();
        F = arrayList;
        G = new ArrayList();
        HashMap hashMap = new HashMap();
        H = hashMap;
        cm = new SparseIntArray();
        dm = new SparseIntArray();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        o0c o0cVar3 = new o0c();
        o0cVar3.a = "Blue";
        o0cVar3.d = "bluebubbles.attheme";
        o0cVar3.M = -6963476;
        o0cVar3.R = -1;
        o0cVar3.S = -3086593;
        o0cVar3.T = true;
        o0cVar3.Z = n;
        o0cVar3.W = (byte) 1;
        o0cVar3.t(new int[]{-10972987, -14444461, -3252606, -8428605, -14380627, -14050257, -7842636, -13464881, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-4660851, -328756, -1572, -4108434, -3031781, -1335, -198952, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -853047, -264993, 0, 0, -135756, -198730, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -2104672, -937328, -2637335, -2639714, -1270157, -3428124, -6570777, -7223828, -6567550, -1793599, -1855875, -4674838, -1336199, -2900876, -6247730}, new int[]{0, -4532067, -1257580, -1524266, -1646910, -1519483, -1324823, -4138509, -4202516, -2040429, -1458474, -1256030, -3814930, -1000039, -1450082, -3485987}, new int[]{0, -1909081, -1592444, -2969879, -2439762, -1137033, -2119471, -6962197, -4857383, -4270699, -3364639, -2117514, -5000734, -1598028, -2045813, -5853742}, new int[]{0, -6371440, -1319256, -1258616, -1712961, -1186647, -1193816, -4467224, -4203544, -3023977, -1061929, -1255788, -2113811, -806526, -1715305, -3485976}, new int[]{99, 9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "lp0prF8ISFAEAAAA_p385_CvG0w", "heptcj-hSVACAAAAC9RrMzOa-cs", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "dhf9pceaQVACAAAAbzdVo4SCiZA", "Ujx2TFcJSVACAAAARJ4vLa50MkM", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{0, xw7.J2, 45, 0, 45, xw7.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 52, 46, 57, 45, 64, 52, 35, 36, 41, 50, 50, 35, 38, 37, 30});
        I1(o0cVar3);
        L = o0cVar3;
        K = o0cVar3;
        arrayList.add(o0cVar3);
        hashMap.put("Blue", o0cVar3);
        o0c o0cVar4 = new o0c();
        o0cVar4.a = "Dark Blue";
        o0cVar4.d = "darkblue.attheme";
        o0cVar4.M = -10523006;
        o0cVar4.R = -9009508;
        o0cVar4.S = -8214301;
        o0cVar4.W = (byte) 3;
        o0cVar4.t(new int[]{-7177260, -9860357, -14440464, -8687151, -9848491, -14053142, -9403671, -10044691, -13203974, -12138259, -10179489, -1344335, -1142742, -6127120, -2931932, -1131212, -8417365, -13270557}, new int[]{-6464359, -10267323, -13532789, -5413850, -11898828, -13410942, -13215889, -10914461, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-10465880, -9937588, -14983040, -6736562, -14197445, -13534568, -13144441, -10587280, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-14213586, -15263198, -16310753, -15724781, -15853551, -16051428, -14868183, -14668758, -15854566, -15326427, -15327979, -14411490, -14345453, -14738135, -14543346, -14212843, -15263205, -15854566}, new int[]{-15659501, -14277074, -15459034, -14542297, -14735336, -15129808, -15591910, -15459810, -15260623, -15853800, -15259879, -14477540, -14674936, -15461604, -13820650, -15067635, -14605528, -15260623}, new int[]{-13951445, -15395557, -15985382, -15855853, -16050417, -15525854, -15260627, -15327189, -15788258, -14799314, -15458796, -13952727, -13754603, -14081231, -14478324, -14081004, -15197667, -15788258}, new int[]{-15330777, -15066858, -15915220, -14213847, -15262439, -15260879, -15657695, -16443625, -15459285, -15589601, -14932454, -14740451, -15002870, -15264997, -13821660, -14805234, -14605784, -15459285}, new int[]{11, 12, 13, 14, 15, 16, 17, 18, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new String[]{"O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "dk_wwlghOFACAAAAfz9xrxi6euw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "kO4jyq55SFABAAAA0WEpcLfahXk", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "9GcNVISdSVADAAAAUcw5BYjELW4", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "9ShF73d1MFIIAAAAjWnm8_ZMe8Q", "3rX-PaKbSFACAAAAEiHNvcEm6X4", "dk_wwlghOFACAAAAfz9xrxi6euw", "fqv01SQemVIBAAAApND8LDRUhRU"}, new int[]{xw7.B3, 45, xw7.B3, xw7.S1, 45, xw7.B3, 45, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{40, 40, 31, 50, 25, 34, 35, 35, 38, 29, 24, 34, 34, 31, 29, 37, 21, 38});
        I1(o0cVar4);
        arrayList.add(o0cVar4);
        J = o0cVar4;
        hashMap.put("Dark Blue", o0cVar4);
        o0c o0cVar5 = new o0c();
        o0cVar5.a = "Arctic Blue";
        o0cVar5.d = "arctic.attheme";
        o0cVar5.M = -1971728;
        o0cVar5.R = -1;
        o0cVar5.S = -9657877;
        o0cVar5.W = (byte) 5;
        o0cVar5.t(new int[]{-12537374, -12472227, -3240928, -11033621, -2194124, -3382903, -13332245, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-13525046, -14113959, -7579073, -13597229, -3581840, -8883763, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-11616542, -9716647, -6400452, -12008744, -2592697, -4297041, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-3808528, -2433367, -2700891, -1838093, -1120848, -1712148, -2037779, -4202261, -4005713, -1058332, -925763, -1975316, -1189672, -1318451, -2302235}, new int[]{-1510157, -4398164, -1647697, -3610898, -1130838, -1980692, -4270093, -4202261, -3415654, -1259815, -1521765, -4341268, -1127744, -1318219, -3945761}, new int[]{-4924688, -3283031, -1523567, -2494477, -1126510, -595210, -2037517, -3478548, -4661623, -927514, -796762, -2696971, -1188403, -1319735, -1577487}, new int[]{-3149585, -5714021, -1978209, -4925720, -1134713, -1718833, -3613709, -5317397, -3218014, -999207, -2116466, -4343054, -931397, -1583186, -3815718}, new int[]{9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"MIo6r0qGSFAFAAAAtL8TsDzNX60", "dhf9pceaQVACAAAAbzdVo4SCiZA", "fqv01SQemVIBAAAApND8LDRUhRU", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "pgJfpFNRSFABAAAACDT8s5sEjfc", "ptuUd96JSFACAAAATobI23sPpz0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "9iklpvIPQVABAAAAORQXKur_Eyc", "F5oWoCs7QFACAAAAgf2bD_mg8Bw"}, new int[]{xw7.l5, xw7.l5, xw7.B3, xw7.l5, 0, xw7.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{50, 50, 58, 47, 46, 50, 49, 46, 51, 50, 49, 34, 54, 50, 40});
        I1(o0cVar5);
        arrayList.add(o0cVar5);
        hashMap.put("Arctic Blue", o0cVar5);
        o0c o0cVar6 = new o0c();
        o0cVar6.a = "Day";
        o0cVar6.d = "day.attheme";
        o0cVar6.M = -1;
        o0cVar6.R = -1315084;
        o0cVar6.S = -8604930;
        o0cVar6.W = (byte) 2;
        o0cVar6.t(new int[]{-11099447, -3379581, -3109305, -3382174, -7963438, -11759137, -11029287, -11226775, -2506945, -3382174, -3379581, -6587438, -2649788, -8681301}, new int[]{-10125092, -9671214, -3451775, -3978678, -10711329, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-12664362, -3642988, -2383569, -3109317, -11422261, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, null, null, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "", "", "", "", "", "", "", "", "", "", "", "", ""}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        I1(o0cVar6);
        arrayList.add(o0cVar6);
        hashMap.put("Day", o0cVar6);
        o0c o0cVar7 = new o0c();
        o0cVar7.a = "Night";
        o0cVar7.d = "night.attheme";
        o0cVar7.M = -11315623;
        o0cVar7.R = -9143676;
        o0cVar7.S = -9067802;
        o0cVar7.W = (byte) 4;
        o0cVar7.t(new int[]{-9781697, -7505693, -2204034, -10913816, -2375398, -12678921, -11881005, -11880383, -2534026, -1934037, -7115558, -3128522, -1528292, -8812381}, new int[]{-7712108, -4953061, -5288081, -14258547, -9154889, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-9939525, -5948598, -10335844, -13659747, -14054507, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-15330532, -14806760, -15791344, -16184308, -16313063, -15921641, -15656164, -15986420, -15856883, -14871025, -16185078, -14937584, -14869736, -15855598}, new int[]{-14673881, -15724781, -15002342, -15458526, -15987697, -16184820, -16118258, -16250616, -15067624, -15527923, -14804447, -15790836, -15987960, -16316665}, new int[]{-15856877, -14608861, -15528430, -15921391, -15722209, -15197144, -15458015, -15591406, -15528431, -15068401, -16053749, -15594229, -15395825, -15724012}, new int[]{-14804694, -15658986, -14609382, -15656421, -16118509, -15855854, -16315381, -16052981, -14544354, -15791092, -15659241, -16316922, -15988214, -16185077}, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"YIxYGEALQVADAAAAA3QbEH0AowY", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "O-wmAfBPSFADAAAA4zINVfD_bro", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "ptuUd96JSFACAAAATobI23sPpz0", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "Nl8Pg2rBQVACAAAA25Lxtb8SDp0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "9GcNVISdSVADAAAAUcw5BYjELW4", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{45, xw7.S1, 0, xw7.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{34, 47, 52, 48, 54, 50, 37, 56, 48, 49, 40, 64, 38, 48});
        I1(o0cVar7);
        arrayList.add(o0cVar7);
        hashMap.put("Night", o0cVar7);
        String str = null;
        String string = sharedPreferences.getString("themes2", null);
        if (sharedPreferences.getInt("remote_version", 0) == 1) {
            int i972 = 0;
            while (i972 < 4) {
                long[] jArr = E;
                StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
                sb2.append(i972 != 0 ? Integer.valueOf(i972) : "");
                jArr[i972] = sharedPreferences.getLong(sb2.toString(), 0L);
                int[] iArr5 = D;
                StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
                sb3.append(i972 != 0 ? Integer.valueOf(i972) : "");
                iArr5[i972] = sharedPreferences.getInt(sb3.toString(), 0);
                i972++;
            }
        }
        sharedPreferences.edit().putInt("remote_version", 1).apply();
        if (TextUtils.isEmpty(string)) {
            String string2 = sharedPreferences.getString("themes", null);
            if (!TextUtils.isEmpty(string2)) {
                for (String str2 : string2.split("&")) {
                    o0c f10 = o0c.f(str2);
                    if (f10 != null) {
                        G.add(f10);
                        F.add(f10);
                        H.put(f10.k(), f10);
                    }
                }
                w1(true, true);
                sharedPreferences.edit().remove("themes").commit();
            }
        } else {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i973 = 0; i973 < jSONArray.length(); i973++) {
                    o0c e10 = o0c.e(jSONArray.getJSONObject(i973));
                    if (e10 != null) {
                        G.add(e10);
                        F.add(e10);
                        H.put(e10.k(), e10);
                        e10.q(sharedPreferences);
                    }
                }
            } catch (Exception e11) {
                zf4.f(e11);
            }
        }
        Collections.sort(F, new jla((byte) 12));
        SharedPreferences e12 = pk7.e1();
        try {
            HashMap hashMap2 = H;
            o0c o0cVar8 = (o0c) hashMap2.get("Dark Blue");
            String string3 = e12.getString("theme", null);
            if ("Default".equals(string3)) {
                o0cVar = (o0c) hashMap2.get("Blue");
                o0cVar.Z = n;
            } else if ("Dark".equals(string3)) {
                o0cVar8.Z = 9;
                o0cVar = o0cVar8;
            } else if (string3 != null) {
                o0cVar = (o0c) hashMap2.get(string3);
                if (o0cVar != null && !sharedPreferences.contains("lastDayTheme")) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("lastDayTheme", o0cVar.k());
                    edit.commit();
                }
            } else {
                o0cVar = null;
            }
            String string4 = e12.getString("nighttheme", null);
            if ("Default".equals(string4)) {
                o0cVar = (o0c) hashMap2.get("Blue");
                o0cVar.Z = n;
            } else if ("Dark".equals(string4)) {
                J = o0cVar8;
                o0cVar8.Z = 9;
            } else if (string4 != null && (o0cVar2 = (o0c) hashMap2.get(string4)) != null) {
                J = o0cVar2;
            }
            if (J != null && !sharedPreferences.contains("lastDarkTheme")) {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                edit2.putString("lastDarkTheme", J.k());
                edit2.commit();
            }
            Iterator it3 = hashMap2.values().iterator();
            SharedPreferences.Editor editor = null;
            SharedPreferences.Editor editor2 = null;
            while (it3.hasNext()) {
                o0c o0cVar9 = (o0c) it3.next();
                if (o0cVar9.d == null || o0cVar9.Y == 0) {
                    it = it3;
                } else {
                    String string5 = sharedPreferences.getString("accents_" + o0cVar9.d, str);
                    o0cVar9.Z = sharedPreferences.getInt("accent_current_" + o0cVar9.d, o0cVar9.T ? n : (byte) 0);
                    ArrayList arrayList2 = new ArrayList();
                    if (TextUtils.isEmpty(string5)) {
                        it = it3;
                        String str3 = "accent_for_" + o0cVar9.d;
                        int i974 = e12.getInt(str3, 0);
                        if (i974 != 0) {
                            if (editor == null) {
                                SharedPreferences.Editor edit3 = e12.edit();
                                editor2 = sharedPreferences.edit();
                                editor = edit3;
                            }
                            editor.remove(str3);
                            int size = o0cVar9.c0.size();
                            int i975 = 0;
                            while (true) {
                                if (i975 >= size) {
                                    n0c n0cVar = new n0c();
                                    n0cVar.a = 100;
                                    n0cVar.c = i974;
                                    n0cVar.b = o0cVar9;
                                    o0cVar9.b0.put(100, n0cVar);
                                    arrayList2.add(0, n0cVar);
                                    o0cVar9.Z = 100;
                                    o0cVar9.g0 = 101;
                                    SerializedData serializedData = new SerializedData(72);
                                    serializedData.writeInt32(9);
                                    serializedData.writeInt32(1);
                                    serializedData.writeInt32(n0cVar.a);
                                    serializedData.writeInt32(n0cVar.c);
                                    serializedData.writeInt32(n0cVar.e);
                                    serializedData.writeInt32(n0cVar.f);
                                    serializedData.writeInt32(n0cVar.g);
                                    serializedData.writeInt32(n0cVar.h);
                                    serializedData.writeBool(n0cVar.i);
                                    serializedData.writeInt64(n0cVar.j);
                                    serializedData.writeInt64(n0cVar.k);
                                    serializedData.writeInt64(n0cVar.l);
                                    serializedData.writeInt64(n0cVar.m);
                                    serializedData.writeInt32(n0cVar.n);
                                    serializedData.writeInt64(0L);
                                    serializedData.writeDouble(n0cVar.p);
                                    serializedData.writeBool(n0cVar.q);
                                    serializedData.writeString(n0cVar.o);
                                    serializedData.writeBool(false);
                                    editor2.putString("accents_" + o0cVar9.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                                    break;
                                }
                                n0c n0cVar2 = (n0c) o0cVar9.c0.get(i975);
                                if (n0cVar2.c == i974) {
                                    o0cVar9.Z = n0cVar2.a;
                                    break;
                                }
                                i975++;
                            }
                            editor2.putInt("accent_current_" + o0cVar9.d, o0cVar9.Z);
                        }
                    } else {
                        try {
                            SerializedData serializedData2 = new SerializedData(Base64.decode(string5, i11));
                            boolean z12 = true;
                            int readInt32 = serializedData2.readInt32(true);
                            int readInt322 = serializedData2.readInt32(true);
                            int i976 = 0;
                            while (i976 < readInt322) {
                                try {
                                    n0c n0cVar3 = new n0c();
                                    n0cVar3.a = serializedData2.readInt32(z12);
                                    n0cVar3.c = serializedData2.readInt32(z12);
                                    if (readInt32 >= 9) {
                                        n0cVar3.d = serializedData2.readInt32(z12);
                                    }
                                    n0cVar3.b = o0cVar9;
                                    n0cVar3.e = serializedData2.readInt32(true);
                                    n0cVar3.f = serializedData2.readInt32(true);
                                    if (readInt32 >= 7) {
                                        n0cVar3.g = serializedData2.readInt32(true);
                                        n0cVar3.h = serializedData2.readInt32(true);
                                    }
                                    if (readInt32 >= 8) {
                                        z11 = true;
                                        n0cVar3.i = serializedData2.readBool(true);
                                    } else {
                                        z11 = true;
                                    }
                                    int i977 = i976;
                                    if (readInt32 >= 3) {
                                        it2 = it3;
                                        n0cVar3.j = serializedData2.readInt64(z11);
                                    } else {
                                        it2 = it3;
                                        n0cVar3.j = serializedData2.readInt32(z11);
                                    }
                                    if (readInt32 >= 2) {
                                        n0cVar3.k = serializedData2.readInt64(z11);
                                    } else {
                                        n0cVar3.k = serializedData2.readInt32(z11);
                                    }
                                    ?? r11 = z11;
                                    if (readInt32 >= 6) {
                                        n0cVar3.l = serializedData2.readInt64(z11);
                                        n0cVar3.m = serializedData2.readInt64(z11);
                                        r11 = 1;
                                    }
                                    if (readInt32 >= r11) {
                                        n0cVar3.n = serializedData2.readInt32(r11);
                                    }
                                    if (readInt32 >= 4) {
                                        serializedData2.readInt64(r11);
                                        n0cVar3.p = (float) serializedData2.readDouble(r11);
                                        n0cVar3.q = serializedData2.readBool(r11);
                                        i10 = 5;
                                        if (readInt32 >= 5) {
                                            n0cVar3.o = serializedData2.readString(r11);
                                        }
                                        if (readInt32 >= i10 && serializedData2.readBool(true)) {
                                            n0cVar3.t = serializedData2.readInt32(true);
                                            n0cVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                        }
                                        tL_theme = n0cVar3.r;
                                        if (tL_theme != null) {
                                            n0cVar3.z = tL_theme.isDefault;
                                        }
                                        o0cVar9.b0.put(n0cVar3.a, n0cVar3);
                                        tL_theme2 = n0cVar3.r;
                                        if (tL_theme2 != null) {
                                            o0cVar9.d0.put(tL_theme2.id, n0cVar3);
                                        }
                                        arrayList2.add(n0cVar3);
                                        o0cVar9.g0 = Math.max(o0cVar9.g0, n0cVar3.a);
                                        i976 = i977 + 1;
                                        it3 = it2;
                                        z12 = true;
                                    }
                                    i10 = 5;
                                    if (readInt32 >= i10) {
                                        n0cVar3.t = serializedData2.readInt32(true);
                                        n0cVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                    }
                                    tL_theme = n0cVar3.r;
                                    if (tL_theme != null) {
                                    }
                                    o0cVar9.b0.put(n0cVar3.a, n0cVar3);
                                    tL_theme2 = n0cVar3.r;
                                    if (tL_theme2 != null) {
                                    }
                                    arrayList2.add(n0cVar3);
                                    o0cVar9.g0 = Math.max(o0cVar9.g0, n0cVar3.a);
                                    i976 = i977 + 1;
                                    it3 = it2;
                                    z12 = true;
                                } finally {
                                }
                            }
                            it = it3;
                        } catch (Throwable th2) {
                            zf4.f(th2);
                            throw new RuntimeException(th2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        o0cVar9.c0.addAll(0, arrayList2);
                        I1(o0cVar9);
                    }
                    SparseArray sparseArray = o0cVar9.b0;
                    if (sparseArray != null && sparseArray.get(o0cVar9.Z) == null) {
                        o0cVar9.Z = o0cVar9.T ? n : (byte) 0;
                    }
                    o0cVar9.q(sharedPreferences);
                    n0c i978 = o0cVar9.i(false);
                    if (i978 != null) {
                        o0cVar9.j0 = i978.y;
                    }
                }
                it3 = it;
                str = null;
                i11 = 3;
            }
            if (editor != null) {
                editor.commit();
                editor2.commit();
            }
            o = e12.getInt("selectedAutoNightType", Build.VERSION.SDK_INT >= 29 ? 3 : 0);
            p = e12.getBoolean("autoNightScheduleByLocation", false);
            q = e12.getFloat("autoNightBrighnessThreshold", 0.25f);
            r = e12.getInt("autoNightDayStartTime", 1320);
            s = e12.getInt("autoNightDayEndTime", 480);
            t = e12.getInt("autoNightSunsetTime", 1320);
            v = e12.getInt("autoNightSunriseTime", 480);
            w = e12.getString("autoNightCityName", "");
            long j10 = e12.getLong("autoNightLocationLatitude3", 10000L);
            if (j10 != 10000) {
                x = Double.longBitsToDouble(j10);
            } else {
                x = 10000.0d;
            }
            long j11 = e12.getLong("autoNightLocationLongitude3", 10000L);
            if (j11 != 10000) {
                y = Double.longBitsToDouble(j11);
            } else {
                y = 10000.0d;
            }
            u = e12.getInt("autoNightLastSunCheckDay", -1);
            if (o0cVar == null) {
                o0cVar = L;
            } else {
                K = o0cVar;
            }
            if (e12.contains("overrideThemeWallpaper") || e12.contains("selectedBackground2")) {
                boolean z13 = e12.getBoolean("overrideThemeWallpaper", false);
                long j12 = e12.getLong("selectedBackground2", 1000001L);
                if (j12 == -1 || (z13 && j12 != -2 && j12 != 1000001)) {
                    j0c j0cVar = new j0c();
                    j0cVar.d = e12.getInt("selectedColor", 0);
                    j0cVar.c = e12.getString("selectedBackgroundSlug", "");
                    if (j12 < -100 || j12 > -1 || j0cVar.d == 0) {
                        j0cVar.a = "wallpaper.jpg";
                        j0cVar.b = "wallpaper_original.jpg";
                    } else {
                        j0cVar.c = "c";
                        j0cVar.a = "";
                        j0cVar.b = "";
                    }
                    j0cVar.e = e12.getInt("selectedGradientColor", 0);
                    j0cVar.f = e12.getInt("selectedGradientColor2", 0);
                    j0cVar.g = e12.getInt("selectedGradientColor3", 0);
                    j0cVar.h = e12.getInt("selectedGradientRotation", 45);
                    j0cVar.i = e12.getBoolean("selectedBackgroundBlurred", false);
                    j0cVar.j = e12.getBoolean("selectedBackgroundMotion", false);
                    j0cVar.k = e12.getFloat("selectedIntensity", 0.5f);
                    K.v(j0cVar);
                    if (o != 0) {
                        J.v(j0cVar);
                    }
                }
                e12.edit().remove("overrideThemeWallpaper").remove("selectedBackground2").commit();
            }
            if (q1() == 2) {
                o0cVar = J;
                z10 = true;
            } else {
                z10 = false;
            }
            q(o0cVar, false, z10);
            bm.g3(new ft6((byte) 3));
            qm = new b0c();
            rm = new int[2];
            vm = new HashSet();
            xm = new Paint(1);
            Paint paint = new Paint(1);
            ym = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            Paint paint2 = new Paint();
            zm = paint2;
            paint2.setColor(-65536);
            new Paint().setColor(-16776961);
            new Paint().setColor(1073807104);
            new Paint().setColor(-1342112000);
            Paint paint3 = new Paint();
            Am = paint3;
            paint3.setColor(-65536);
            paint3.setStrokeWidth(2.0f);
            Paint.Style style = Paint.Style.STROKE;
            paint3.setStyle(style);
            Paint paint4 = new Paint();
            Bm = paint4;
            paint4.setColor(-16711936);
            paint4.setStrokeWidth(2.0f);
            paint4.setStyle(style);
        } catch (Exception e13) {
            zf4.f(e13);
            cub.c(e13);
        }
    }

    public static int A(float[] fArr, float[] fArr2, int i10, boolean z10, int i11) {
        float[] fArr3 = pm;
        if (fArr3 == null) {
            fArr3 = new float[3];
            pm = fArr3;
        }
        Color.colorToHSV(i10, fArr3);
        float f10 = fArr3[0];
        float f11 = fArr[0];
        float f12 = f10 - f11;
        if (f12 <= 0.0f) {
            f12 = -f12;
        }
        float f13 = (f10 - f11) - 360.0f;
        if (f13 <= 0.0f) {
            f13 = -f13;
        }
        if (Math.min(f12, f13) > 30.0f) {
            return i11;
        }
        float min = Math.min((fArr3[1] * 1.5f) / fArr[1], 1.0f);
        fArr3[0] = (fArr3[0] + fArr2[0]) - fArr[0];
        fArr3[1] = (fArr3[1] * fArr2[1]) / fArr[1];
        fArr3[2] = (((min * fArr2[2]) / fArr[2]) + (1.0f - min)) * fArr3[2];
        int HSVToColor = Color.HSVToColor(Color.alpha(i10), fArr3);
        float B10 = bm.B(i10);
        float B11 = bm.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float A10 = ho4.A(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * A10);
        int green = (int) (Color.green(HSVToColor) * A10);
        int blue = (int) (Color.blue(HSVToColor) * A10);
        return Color.argb(Color.alpha(HSVToColor), red < 0 ? 0 : Math.min(red, xw7.d4), green < 0 ? 0 : Math.min(green, xw7.d4), blue >= 0 ? Math.min(blue, xw7.d4) : 0);
    }

    public static String A0() {
        o0c o0cVar = J;
        if (o0cVar == null) {
            return "";
        }
        String l10 = o0cVar.l();
        return l10.toLowerCase().endsWith(".attheme") ? l10.substring(0, l10.lastIndexOf(46)) : l10;
    }

    public static void A1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof wdb) {
            ((wdb) drawable).b(i10);
            return;
        }
        if (drawable instanceof yp7) {
            ((yp7) drawable).a(i10);
            return;
        }
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof s4a) {
            ((s4a) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static void B(boolean z10) {
        if (M != null || N) {
            return;
        }
        if (!z10 && T > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = elapsedRealtime - U;
            U = elapsedRealtime;
            int i10 = (int) (T - j10);
            T = i10;
            if (i10 > 0) {
                return;
            }
        }
        if (z10) {
            if (k) {
                k = false;
                bm.r(m);
            }
            if (j) {
                j = false;
                bm.r(l);
            }
        }
        x();
        int q12 = q1();
        if (q12 != 0) {
            l(q12 == 2);
        }
        if (z10) {
            i = 0L;
        }
    }

    public static o0c B0() {
        o0c o0cVar = K;
        return o0cVar != null ? o0cVar : L;
    }

    public static void B1(int i10, Drawable drawable) {
        A1(v0(null, i10, false), drawable);
    }

    public static void C(boolean z10) {
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                byte b10 = 0;
                int i11 = 0;
                while (i11 < 2) {
                    o0c o0cVar = i11 == 0 ? K : J;
                    if (o0cVar != null && znc.h(o0cVar.F).o()) {
                        n0c i12 = o0cVar.i(false);
                        TLRPC.TL_theme tL_theme = o0cVar.G;
                        if (tL_theme != null) {
                            i10 = o0cVar.F;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = znc.t0;
                        }
                        if (tL_theme.document != null) {
                            A++;
                            TLMethod_account_getTheme tLMethod_account_getTheme = new TLMethod_account_getTheme();
                            tLMethod_account_getTheme.format = "android";
                            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                            tL_inputTheme.access_hash = tL_theme.access_hash;
                            tL_inputTheme.id = tL_theme.id;
                            tLMethod_account_getTheme.theme = tL_inputTheme;
                            ConnectionsManager.getInstance(i10).sendRequest(tLMethod_account_getTheme, new zzb(i12, o0cVar, tL_theme, b10));
                        }
                    }
                    i11++;
                }
            }
        }
    }

    public static int C0(int i10) {
        int indexOfKey = cm.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = cm.valueAt(indexOfKey);
        n0c i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] O02 = O0(1);
        float[] O03 = O0(2);
        Color.colorToHSV(I.Y, O02);
        Color.colorToHSV(i11.c, O03);
        return A(O02, O03, valueAt, I.o(), valueAt);
    }

    public static void C1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof StateListDrawable) {
            try {
                Drawable N02 = z10 ? N0(0, drawable) : N0(1, drawable);
                if (N02 instanceof ShapeDrawable) {
                    ((ShapeDrawable) N02).getPaint().setColor(i10);
                } else {
                    N02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void D(SparseIntArray sparseIntArray, o0c o0cVar) {
        if (o0cVar == null || o0cVar.k0 != -1) {
            return;
        }
        int i10 = X5;
        if (fp2.h(fp2.f(0.5f, G0(sparseIntArray, i10), G0(sparseIntArray, i10))) < 0.5d) {
            o0cVar.k0 = 1;
        } else {
            o0cVar.k0 = 0;
        }
    }

    public static int D0(int i10) {
        int i11 = Zl[i10];
        if (i11 != 0) {
            return i11;
        }
        int i12 = am.get(i10, -1);
        return i12 != -1 ? D0(i12) : ((i10 >= kb && i10 < rb) || i10 == x9 || i10 == H9 || i10 == y9 || i10 == Ae || i10 == Be) ? 0 : -65536;
    }

    public static void D1(tx9 tx9Var, float f10, float f11, float f12, float f13) {
        if (vu8.B(tx9Var)) {
            int numberOfLayers = tx9Var.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = tx9Var.getDrawable(i10);
                if (drawable instanceof l0c) {
                    l0c l0cVar = (l0c) drawable;
                    float[] fArr = l0cVar.b;
                    float M10 = bm.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = bm.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = bm.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = bm.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    l0cVar.c = true;
                    l0cVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static int E(int i10, k0c k0cVar) {
        if (!g1(k0cVar)) {
            return i10;
        }
        if (k0cVar != null) {
            if (!k0cVar.a()) {
                return i10;
            }
        } else if (!I.o()) {
            return i10;
        }
        return fp2.p(fp2.f(0.025f, i10, u0(A6, k0cVar)), Color.alpha(i10));
    }

    public static q E0() {
        q qVar = lm;
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q();
        lm = qVar2;
        return qVar2;
    }

    public static void E1(tx9 tx9Var, int i10, int i11) {
        if (vu8.B(tx9Var)) {
            int numberOfLayers = tx9Var.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = tx9Var.getDrawable(i12);
                if (drawable instanceof l0c) {
                    l0c l0cVar = (l0c) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = l0cVar.b;
                    float M10 = bm.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = bm.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    l0cVar.c = true;
                    l0cVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ec A[Catch: all -> 0x0283, TryCatch #0 {all -> 0x0283, blocks: (B:86:0x0158, B:88:0x0160, B:90:0x0168, B:93:0x016e, B:95:0x0172, B:98:0x0179, B:100:0x0183, B:102:0x018d, B:104:0x0193, B:105:0x01aa, B:107:0x01b4, B:109:0x01bc, B:112:0x01c8, B:115:0x01ec, B:117:0x01fe, B:119:0x0202, B:120:0x020b, B:122:0x022a, B:124:0x0235, B:125:0x023c, B:126:0x0240, B:128:0x01ce, B:130:0x01d4, B:138:0x0196, B:141:0x0243, B:143:0x024f, B:145:0x025a, B:146:0x0268, B:148:0x026e, B:79:0x0279), top: B:85:0x0158 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ko2 F(o0c o0cVar, j0c j0cVar, SparseIntArray sparseIntArray, String str, String str2, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13, TLRPC.Document document, boolean z14) {
        int width;
        int height;
        Bitmap l12;
        Bitmap bitmap;
        boolean z15;
        String str3;
        Bitmap bitmap2;
        ko2 ko2Var = new ko2((byte) 13, false);
        Bitmap bitmap3 = null;
        ko2Var.b = z14 ? null : b0;
        byte b10 = 1;
        boolean z16 = (!z11 || z12) && j0cVar != null;
        if (j0cVar != null) {
            ko2Var.d = Boolean.valueOf(j0cVar.j);
            ko2Var.e = Boolean.valueOf((j0cVar.d == 0 || "d".equals(j0cVar.c) || "c".equals(j0cVar.c)) ? false : true);
        } else {
            ko2Var.d = Boolean.valueOf(o0cVar.n);
            ko2Var.e = Boolean.valueOf(o0cVar.r != 0);
        }
        if (!z16) {
            int i13 = z10 ? 0 : sparseIntArray.get(ye);
            int i14 = sparseIntArray.get(Be);
            int i15 = sparseIntArray.get(Ae);
            int i16 = sparseIntArray.get(ze);
            if (i13 != 0) {
                sparseIntArray.get(Ce, -1);
                if (TextUtils.isEmpty(str)) {
                    str3 = str;
                } else {
                    str3 = str;
                    try {
                        bitmap2 = l0(str3, document, !z14);
                    } catch (Throwable th2) {
                        zf4.g(th2, true);
                    }
                    boolean z17 = (i16 == 0 && i16 != i13) || i15 != 0;
                    if (bitmap2 == null || z17) {
                        cp7 cp7Var = new cp7(false, i13, i16, i15, i14);
                        cp7Var.v(i11, bitmap2);
                        if (bitmap2 != null) {
                            cp7Var.w(cp7Var.f());
                        }
                        cp7Var.x(i12);
                        ko2Var.b = cp7Var;
                    } else {
                        ko2Var.b = new ColorDrawable(i13);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        ko2Var.d = Boolean.valueOf(z13);
                        ko2Var.e = Boolean.TRUE;
                    }
                    ko2Var.f = Boolean.TRUE;
                }
                bitmap2 = null;
                if (i16 == 0) {
                }
                if (bitmap2 == null) {
                }
                cp7 cp7Var2 = new cp7(false, i13, i16, i15, i14);
                cp7Var2.v(i11, bitmap2);
                if (bitmap2 != null) {
                }
                cp7Var2.x(i12);
                ko2Var.b = cp7Var2;
                if (!TextUtils.isEmpty(str3)) {
                }
                ko2Var.f = Boolean.TRUE;
            } else if (str2 != null) {
                try {
                    Bitmap l13 = l1(new FileInputStream(o9d.d(str2)), 0);
                    if (l13 != null) {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(l13);
                        ko2Var.b = bitmapDrawable;
                        ko2Var.c = bitmapDrawable;
                        ko2Var.f = Boolean.TRUE;
                    }
                } catch (Exception e10) {
                    zf4.g(e10, true);
                }
            } else if (i10 > 0 && (o0cVar.b != null || o0cVar.d != null)) {
                try {
                    String str4 = o0cVar.d;
                    Bitmap l14 = l1(new FileInputStream(str4 != null ? o0(str4) : new File(o0cVar.b)), i10);
                    if (l14 != null) {
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(l14);
                        b0 = bitmapDrawable2;
                        ko2Var.c = bitmapDrawable2;
                        ko2Var.b = bitmapDrawable2;
                        bitmapDrawable2.setFilterBitmap(true);
                        ko2Var.f = Boolean.TRUE;
                    }
                } catch (Throwable th3) {
                    zf4.g(th3, true);
                }
            }
        }
        if (((Drawable) ko2Var.b) == null) {
            int i17 = j0cVar != null ? j0cVar.d : 0;
            if (j0cVar != null) {
                if (!"d".equals(j0cVar.c)) {
                    if (!"c".equals(j0cVar.c) || j0cVar.e != 0) {
                        if (i17 != 0) {
                            boolean z18 = (j0cVar.e == 0 || j0cVar.f == 0) ? false : true;
                            if (((Boolean) ko2Var.e).booleanValue()) {
                                boolean z19 = !z14;
                                String str5 = j0cVar.c;
                                if (!TextUtils.isEmpty(str5)) {
                                    i9d d10 = w9d.d(str5);
                                    if (d10 != null) {
                                        bitmap = d10.a;
                                        File e11 = (((Boolean) ko2Var.e).booleanValue() || TextUtils.isEmpty(j0cVar.a)) ? null : o9d.e(j0cVar.a);
                                        if (bitmap == null) {
                                            if (e11 != null) {
                                                e11.delete();
                                            }
                                        } else if (e11 != null && e11.exists()) {
                                            Bitmap l15 = l1(new FileInputStream(e11), 0);
                                            if (z18) {
                                                z15 = l15 != null;
                                                bitmap = l15;
                                            } else {
                                                z15 = false;
                                                bitmap3 = l15;
                                            }
                                            if (bitmap3 != null) {
                                                BitmapDrawable bitmapDrawable3 = new BitmapDrawable(bitmap3);
                                                ko2Var.b = bitmapDrawable3;
                                                bitmapDrawable3.setFilterBitmap(true);
                                                ko2Var.f = Boolean.TRUE;
                                            } else if (bitmap == null && j0cVar.e == 0) {
                                                ko2Var.b = new ColorDrawable(i17);
                                            } else {
                                                cp7 cp7Var3 = new cp7(false, j0cVar.d, j0cVar.e, j0cVar.f, j0cVar.g);
                                                cp7Var3.x(i12);
                                                if (bitmap != null) {
                                                    cp7Var3.v((int) (j0cVar.k * 100.0f), bitmap);
                                                    if (!z15) {
                                                        cp7Var3.w(cp7Var3.f());
                                                    }
                                                    ko2Var.f = Boolean.TRUE;
                                                }
                                                ko2Var.b = cp7Var3;
                                            }
                                        }
                                        z15 = false;
                                        if (bitmap3 != null) {
                                        }
                                    } else {
                                        int i18 = znc.t0;
                                        yzb yzbVar = new yzb(z19, str5, b10);
                                        xr3 xr3Var = u9d.e;
                                        bm.g3(new h6c(i18, (Object) str5, (Object) yzbVar, (byte) 9));
                                    }
                                }
                            }
                            bitmap = null;
                            if (((Boolean) ko2Var.e).booleanValue()) {
                            }
                            if (bitmap == null) {
                            }
                            z15 = false;
                            if (bitmap3 != null) {
                            }
                        } else {
                            File e12 = o9d.e(j0cVar.a);
                            if (e12.exists() && (l12 = l1(new FileInputStream(e12), 0)) != null) {
                                BitmapDrawable bitmapDrawable4 = new BitmapDrawable(l12);
                                ko2Var.b = bitmapDrawable4;
                                bitmapDrawable4.setFilterBitmap(true);
                                ko2Var.f = Boolean.TRUE;
                            }
                            if (((Drawable) ko2Var.b) == null) {
                                ko2Var.b = P(0, 0);
                                ko2Var.f = Boolean.FALSE;
                            }
                        }
                    }
                    if (((Drawable) ko2Var.b) == null) {
                        if (i17 == 0) {
                            i17 = -2693905;
                        }
                        ko2Var.b = new ColorDrawable(i17);
                    }
                }
            }
            ko2Var.b = P(0, 0);
            ko2Var.f = Boolean.FALSE;
            if (((Drawable) ko2Var.b) == null) {
            }
        }
        if (!nf6.e(32)) {
            Drawable drawable = (Drawable) ko2Var.b;
            if (drawable instanceof cp7) {
                cp7 cp7Var4 = (cp7) drawable;
                Bitmap bitmap4 = cp7Var4.t;
                if (bitmap4 == null) {
                    Point point = bm.q;
                    width = Math.min(point.x, point.y);
                    height = Math.max(point.x, point.y);
                } else {
                    width = bitmap4.getWidth();
                    height = cp7Var4.t.getHeight();
                }
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                ((Drawable) ko2Var.b).setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                ((Drawable) ko2Var.b).draw(canvas);
                ko2Var.b = new BitmapDrawable(createBitmap);
            }
        }
        return ko2Var;
    }

    public static int F0(int i10) {
        return v0(null, i10, true);
    }

    public static boolean F1(Drawable drawable, int i10, boolean z10) {
        Drawable N02;
        boolean z11;
        if (!(drawable instanceof StateListDrawable)) {
            if (drawable instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                if (z10) {
                    rippleDrawable.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}));
                    return false;
                }
                if (rippleDrawable.getNumberOfLayers() > 0) {
                    Drawable drawable2 = rippleDrawable.getDrawable(0);
                    if (drawable2 instanceof ShapeDrawable) {
                        ShapeDrawable shapeDrawable = (ShapeDrawable) drawable2;
                        r1 = shapeDrawable.getPaint().getColor() != i10;
                        shapeDrawable.getPaint().setColor(i10);
                        return r1;
                    }
                    drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            }
            return false;
        }
        try {
            if (z10) {
                Drawable N03 = N0(0, drawable);
                if (N03 instanceof ShapeDrawable) {
                    z11 = ((ShapeDrawable) N03).getPaint().getColor() != i10;
                    try {
                        ((ShapeDrawable) N03).getPaint().setColor(i10);
                    } catch (Throwable unused) {
                        return z11;
                    }
                } else {
                    N03.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                    z11 = false;
                }
                N02 = N0(1, drawable);
            } else {
                N02 = N0(2, drawable);
                z11 = false;
            }
            if (!(N02 instanceof ShapeDrawable)) {
                N02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                return z11;
            }
            if (((ShapeDrawable) N02).getPaint().getColor() == i10 && !z11) {
                r1 = false;
            }
            try {
                ((ShapeDrawable) N02).getPaint().setColor(i10);
                return r1;
            } catch (Throwable unused2) {
                return r1;
            }
        } catch (Throwable unused3) {
            return false;
        }
    }

    public static ko2 G(o0c o0cVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        float f10;
        float f11;
        boolean z11 = o0cVar.T && o0cVar.Z == n;
        n0c i11 = o0cVar.i(false);
        String str2 = i11 != null ? i11.o : null;
        boolean z12 = i11 != null && i11.q;
        j0c j0cVar = o0cVar.j0;
        if (j0cVar != null) {
            f11 = j0cVar.k;
        } else {
            if (i11 == null) {
                f10 = o0cVar.E;
                return F(o0cVar, j0cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
            }
            f11 = i11.p;
        }
        f10 = f11 * 100.0f;
        return F(o0cVar, j0cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static int G0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : Zl[i10];
    }

    public static void G1(View view, View view2, wja wjaVar) {
        if (view == null || view2 == null) {
            return;
        }
        int[] iArr = rm;
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view2.getLocationOnScreen(iArr);
        if (view2 instanceof a3c) {
            Bitmap bitmap = M0(wjaVar.b).a[0].g;
            if (bitmap == null || M0(wjaVar.b).a[0].h != null) {
                i10 = (int) (i10 + (-((a3c) view2).J));
            } else {
                float width = bitmap.getWidth();
                i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) - ((a3c) view2).J) + i10);
            }
            i11 = (int) (i11 + (-((a3c) view2).K));
        }
        float measuredHeight = view2.getMeasuredHeight();
        if (view2 instanceof oya) {
            oya oyaVar = (oya) view2;
            i11 -= oyaVar.getBackgroundTranslationY();
            measuredHeight = oyaVar.getBackgroundSizeY();
        }
        wjaVar.c(view2.getMeasuredWidth(), measuredHeight, i10 - iArr[0], i11 - iArr[1]);
    }

    public static void H(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        Drawable[] drawableArr;
        M();
        if (z10 || g3 != null) {
            f10 = 14.0f;
            f11 = 3.0f;
        } else {
            Resources resources = context.getResources();
            b3 = resources.getDrawable(R.drawable.video_muted);
            f3 = resources.getDrawable(R.drawable.media_live_on).mutate();
            byte b10 = 0;
            g3 = new eb7(0, false, false, null);
            h3 = new eb7(0, false, true, null);
            i3 = new eb7(0, true, false, null);
            j3 = new eb7(0, true, true, null);
            k3 = new eb7(1, false, false, null);
            l3 = new eb7(1, false, true, null);
            m3 = new eb7(1, true, false, null);
            n3 = new eb7(1, true, true, null);
            xb8 xb8Var = new xb8();
            r3 = xb8Var;
            xb8Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
            r3.a("M 37.843 17.769 C 41.143 19.508 44.131 21.164 47.429 23.117 C 48.542 23.775 49.623 24.561 49.761 25.993 C 50.074 28.708 48.557 30 46.347 30 L 6 30.012 C 3.79 30.012 2 28.222 2 26.012 L 2.009 4.609 C 2.009 1.626 5.276 0.664 7.074 1.541 C 10.608 3.309 28.488 12.842 37.843 17.769 Z", 200.0f);
            r3.a("M 40.644 18.756 C 43.986 20.389 49.867 23.108 49.884 25.534 C 49.897 27.154 49.88 24.441 49.894 26.059 C 49.911 28.733 48.6 30 46.39 30 L 6 30.013 C 3.79 30.013 2 28.223 2 26.013 L 2.008 5.52 C 2.008 2.55 5.237 1.614 7.079 2.401 C 10.656 4 31.106 14.097 40.644 18.756 Z", 217.0f);
            r3.a("M 43.782 19.218 C 47.117 20.675 50.075 21.538 50.041 24.796 C 50.022 26.606 50.038 24.309 50.039 26.104 C 50.038 28.736 48.663 30 46.453 30 L 6 29.986 C 3.79 29.986 2 28.196 2 25.986 L 2.008 6.491 C 2.008 3.535 5.196 2.627 7.085 3.316 C 10.708 4.731 33.992 14.944 43.782 19.218 Z", 234.0f);
            r3.a("M 47.421 16.941 C 50.544 18.191 50.783 19.91 50.769 22.706 C 50.761 24.484 50.76 23.953 50.79 26.073 C 50.814 27.835 49.334 30 47.124 30 L 5 30.01 C 2.79 30.01 1 28.22 1 26.01 L 1.001 10.823 C 1.001 8.218 3.532 6.895 5.572 7.26 C 7.493 8.01 47.421 16.941 47.421 16.941 Z", 267.0f);
            r3.a("M 47.641 17.125 C 50.641 18.207 51.09 19.935 51.078 22.653 C 51.07 24.191 51.062 21.23 51.088 23.063 C 51.109 24.886 49.587 27 47.377 27 L 5 27.009 C 2.79 27.009 1 25.219 1 23.009 L 0.983 11.459 C 0.983 8.908 3.414 7.522 5.476 7.838 C 7.138 8.486 47.641 17.125 47.641 17.125 Z", 300.0f);
            r3.a("M 48 7 C 50.21 7 52 8.79 52 11 C 52 19 52 19 52 19 C 52 21.21 50.21 23 48 23 L 4 23 C 1.79 23 0 21.21 0 19 L 0 11 C 0 8.79 1.79 7 4 7 C 48 7 48 7 48 7 Z", 383.0f);
            s3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            t3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            u3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            v3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            z3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            B3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            w3 = resources.getDrawable(R.drawable.msg_halfcheck).mutate();
            x3 = resources.getDrawable(R.drawable.msg_halfcheck).mutate();
            A3 = resources.getDrawable(R.drawable.msg_halfcheck_s).mutate();
            C3 = resources.getDrawable(R.drawable.msg_halfcheck_s).mutate();
            y3 = new yp7();
            F3 = resources.getDrawable(R.drawable.ic_lock_header).mutate();
            G3 = resources.getDrawable(R.drawable.msg_views).mutate();
            H3 = resources.getDrawable(R.drawable.msg_views).mutate();
            I3 = resources.getDrawable(R.drawable.msg_views).mutate();
            J3 = resources.getDrawable(R.drawable.msg_views).mutate();
            K3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            L3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            M3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            N3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            O3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            P3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            Q3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            R3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            T3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            S3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            U3 = resources.getDrawable(R.drawable.msg_views).mutate();
            V3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            D3 = resources.getDrawable(R.drawable.msg_views).mutate();
            E3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            W3 = resources.getDrawable(R.drawable.msg_actions).mutate();
            X3 = resources.getDrawable(R.drawable.msg_actions).mutate();
            Y3 = resources.getDrawable(R.drawable.msg_actions).mutate();
            Z3 = resources.getDrawable(R.drawable.msg_actions).mutate();
            a4 = resources.getDrawable(R.drawable.video_actions);
            b4 = resources.getDrawable(R.drawable.msg_instant).mutate();
            c4 = resources.getDrawable(R.drawable.msg_instant).mutate();
            d4 = resources.getDrawable(R.drawable.msg_warning);
            e4 = resources.getDrawable(R.drawable.list_mute).mutate();
            f4 = resources.getDrawable(R.drawable.ic_lock_header);
            Drawable mutate = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr2 = A4;
            drawableArr2[0] = mutate;
            Drawable mutate2 = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr3 = B4;
            drawableArr3[0] = mutate2;
            Drawable mutate3 = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr4 = C4;
            drawableArr4[0] = mutate3;
            Drawable mutate4 = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr5 = D4;
            drawableArr5[0] = mutate4;
            drawableArr2[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            drawableArr3[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            drawableArr4[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            drawableArr5[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            I4 = resources.getDrawable(R.drawable.chat_calls_outgoing).mutate();
            J4 = resources.getDrawable(R.drawable.chat_calls_incoming).mutate();
            K4 = resources.getDrawable(R.drawable.chat_calls_incoming).mutate();
            int i10 = 0;
            while (true) {
                drawableArr = G4;
                if (i10 >= 2) {
                    break;
                }
                E4[i10] = resources.getDrawable(R.drawable.poll_right).mutate();
                F4[i10] = resources.getDrawable(R.drawable.poll_wrong).mutate();
                drawableArr[i10] = resources.getDrawable(R.drawable.msg_emoji_objects).mutate();
                H4[i10] = resources.getDrawable(R.drawable.msg_psa).mutate();
                i10++;
            }
            P4 = resources.getDrawable(R.drawable.mini_call_out_16).mutate();
            Q4 = resources.getDrawable(R.drawable.mini_call_out_16).mutate();
            R4 = resources.getDrawable(R.drawable.mini_call_in_16).mutate();
            S4 = resources.getDrawable(R.drawable.mini_call_in_16).mutate();
            g4 = resources.getDrawable(R.drawable.bot_file);
            h4 = resources.getDrawable(R.drawable.bot_music);
            i4 = resources.getDrawable(R.drawable.bot_location);
            p4 = resources.getDrawable(R.drawable.bot_link);
            r4 = resources.getDrawable(R.drawable.bot_lines);
            q4 = resources.getDrawable(R.drawable.bot_card);
            s4 = resources.getDrawable(R.drawable.bot_webview);
            t4 = resources.getDrawable(R.drawable.bot_invite);
            u4 = resources.getDrawable(R.drawable.permission_locked);
            v4 = resources.getDrawable(R.drawable.msg_msgbubble);
            w4 = resources.getDrawable(R.drawable.msg_msgbubble2);
            x4 = resources.getDrawable(R.drawable.msg_arrowright);
            y4 = resources.getDrawable(R.drawable.gradient_left);
            z4 = resources.getDrawable(R.drawable.gradient_right);
            j4 = resources.getDrawable(R.drawable.header_shadow).mutate();
            L4 = resources.getDrawable(R.drawable.nophotos3);
            k4 = resources.getDrawable(R.drawable.filled_button_share).mutate();
            l4 = resources.getDrawable(R.drawable.filled_button_reply);
            m4 = resources.getDrawable(R.drawable.msg_voiceclose).mutate();
            n4 = resources.getDrawable(R.drawable.media_more).mutate();
            o4 = resources.getDrawable(R.drawable.filled_open_message);
            int M10 = bm.M(2.0f);
            RectF rectF = new RectF();
            T4[0] = new Path();
            T4[0].moveTo(bm.M(7.0f), bm.M(3.0f));
            T4[0].lineTo(bm.M(14.0f), bm.M(3.0f));
            f10 = 14.0f;
            T4[0].lineTo(bm.M(21.0f), bm.M(10.0f));
            T4[0].lineTo(bm.M(21.0f), bm.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(bm.M(21.0f) - i11, bm.M(19.0f) - M10, bm.M(21.0f), bm.M(19.0f) + M10);
            T4[0].arcTo(rectF, 0.0f, 90.0f, false);
            T4[0].lineTo(bm.M(6.0f), bm.M(21.0f));
            rectF.set(bm.M(5.0f), bm.M(19.0f) - M10, bm.M(5.0f) + i11, bm.M(19.0f) + M10);
            T4[0].arcTo(rectF, 90.0f, 90.0f, false);
            T4[0].lineTo(bm.M(5.0f), bm.M(4.0f));
            rectF.set(bm.M(5.0f), bm.M(3.0f), bm.M(5.0f) + i11, bm.M(3.0f) + i11);
            T4[0].arcTo(rectF, 180.0f, 90.0f, false);
            T4[0].close();
            T4[1] = new Path();
            T4[1].moveTo(bm.M(14.0f), bm.M(5.0f));
            T4[1].lineTo(bm.M(19.0f), bm.M(10.0f));
            T4[1].lineTo(bm.M(14.0f), bm.M(10.0f));
            T4[1].close();
            V4 = resources.getDrawable(R.drawable.filled_fire).mutate();
            W4 = resources.getDrawable(R.drawable.msg_round_gif_m).mutate();
            Drawable[][] drawableArr6 = O4;
            drawableArr6[0][0] = K(bm.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[0][1] = K(bm.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[1][0] = K(bm.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[1][1] = K(bm.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[2][0] = K(bm.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[2][1] = K(bm.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[3][0] = K(bm.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[3][1] = K(bm.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[4][0] = K(bm.M(44.0f), R.drawable.msg_round_cancel_m);
            drawableArr6[4][1] = K(bm.M(44.0f), R.drawable.msg_round_cancel_m);
            jp2 K10 = K(bm.M(44.0f), R.drawable.msg_contact);
            Drawable[] drawableArr7 = N4;
            drawableArr7[0] = K10;
            drawableArr7[1] = K(bm.M(44.0f), R.drawable.msg_contact);
            Drawable mutate5 = resources.getDrawable(R.drawable.msg_location).mutate();
            Drawable[] drawableArr8 = M4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(R.drawable.msg_location).mutate();
            c3 = o40.e(context, R.drawable.compose_panel_shadow);
            d3 = o40.e(context, R.drawable.sheet_shadow_round);
            g0a g0aVar = new g0a(b10);
            Paint paint = new Paint(1);
            g0aVar.b = paint;
            paint.setShadowLayer(bm.M(4.0f), 0.0f, 0.0f, 1593835520);
            e3 = g0aVar;
            Vl.clear();
            Wl.clear();
            Drawable drawable = r4;
            int i12 = Vc;
            c("drawableBotInline", drawable, i12);
            c("drawableBotWebView", s4, i12);
            c("drawableBotLock", u4, i12);
            c("drawableBotLink", p4, i12);
            c("drawable_botInvite", t4, i12);
            c("drawableGoIcon", o4, i12);
            c("drawableCommentSticker", w4, i12);
            c("drawableMsgError", d4, rd);
            c("drawableMsgIn", g3, -1);
            c("drawableMsgInSelected", h3, -1);
            c("drawableMsgInMedia", k3, -1);
            c("drawableMsgInMediaSelected", l3, -1);
            c("drawableMsgInInstant", b4, od);
            c("drawableMsgOut", i3, -1);
            c("drawableMsgOutSelected", j3, -1);
            c("drawableMsgOutMedia", m3, -1);
            c("drawableMsgOutMediaSelected", n3, -1);
            Drawable drawable2 = drawableArr4[0];
            int i13 = Gb;
            c("drawableMsgOutCallAudio", drawable2, i13);
            Drawable drawable3 = drawableArr5[0];
            int i14 = Hb;
            c("drawableMsgOutCallAudioSelected", drawable3, i14);
            c("drawableMsgOutCallVideo", drawableArr4[1], i13);
            c("drawableMsgOutCallVideo", drawableArr5[1], i14);
            c("drawableMsgOutCheck", s3, ub);
            c("drawableMsgOutCheckSelected", t3, vb);
            Drawable drawable4 = u3;
            int i15 = wb;
            c("drawableMsgOutCheckRead", drawable4, i15);
            Drawable drawable5 = v3;
            int i16 = xb;
            c("drawableMsgOutCheckReadSelected", drawable5, i16);
            c("drawableMsgOutHalfCheck", w3, i15);
            c("drawableMsgOutHalfCheckSelected", x3, i16);
            c("drawableMsgOutInstant", c4, i13);
            c("drawableMsgOutMenu", Y3, Eb);
            c("drawableMsgOutMenuSelected", Z3, Fb);
            Drawable drawable6 = Q3;
            int i17 = Cb;
            c("drawableMsgOutPinned", drawable6, i17);
            Drawable drawable7 = R3;
            int i18 = Db;
            c("drawableMsgOutPinnedSelected", drawable7, i18);
            c("drawableMsgOutReplies", M3, i17);
            c("drawableMsgOutReplies", N3, i18);
            c("drawableMsgOutViews", I3, i17);
            c("drawableMsgOutViewsSelected", J3, i18);
            Drawable drawable8 = B3;
            int i19 = Tc;
            c("drawableMsgStickerCheck", drawable8, i19);
            c("drawableMsgStickerHalfCheck", C3, i19);
            c("drawableMsgStickerPinned", S3, i19);
            c("drawableMsgStickerReplies", E3, i19);
            c("drawableMsgStickerViews", D3, i19);
            c("drawableReplyIcon", l4, i12);
            c("drawableCloseIcon", m4, i12);
            c("drawableMoreIcon", n4, i12);
            c("drawableShareIcon", k4, i12);
            c("drawableMuteIcon", e4, Zc);
            c("drawableLockIcon", f4, ad);
            c("drawable_chat_pollHintDrawableOut", drawableArr[1], Ib);
            c("drawable_chat_pollHintDrawableIn", drawableArr[0], vd);
            j(z10, false);
        }
        if (z10 || (textPaint = w2) == null) {
            return;
        }
        textPaint.setTextSize(bm.M(12.0f));
        x2.setTextSize(bm.M(12.0f));
        y2.setTextSize(bm.M(11.0f));
        A2.setTextSize(bm.M(15.0f));
        B2.setTextSize(bm.M(15.0f));
        C2.setTextSize(bm.M(13.0f));
        H2.setTextSize(bm.M(12.0f));
        z2.setTextSize(bm.M(12.0f));
        I2.setTextSize(bm.M(16.0f));
        J2.setTextSize(bm.M(15.0f));
        K2.setTextSize(bm.M(15.0f));
        L2.setTextSize(bm.M(15.0f));
        M2.setTextSize(bm.M(13.0f));
        D2.setTextSize(bm.M(12.0f));
        Q2.setTextSize(bm.M(r0));
        S2.setTextSize(bm.M(r0));
        T2.setTextSize(bm.M(r0));
        float f12 = (((hqa.T0 << 1) + 10) / f11) - 1.0f;
        X2.setTextSize(bm.M(f12));
        R2.setTextSize(bm.M(r0));
        O2.setTextSize(bm.M(f12));
        P2.setTextSize(bm.M(12.0f));
        N2.setTextSize(bm.M(12.0f));
        E2.setTextSize(bm.M(13.0f));
        F2.setTextSize(bm.M(13.0f));
        G2.setTextSize(bm.M(13.0f));
        V1.setStrokeWidth(bm.M(1.0f));
        X1.setStrokeWidth(bm.M(1.1f));
        m2.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        n2.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        o2.setTextSize(bm.M(Math.max(16, hqa.T0) - 3));
        p2.setTextSize(bm.M(Math.max(16, hqa.T0)));
        Z2.setTextSize(bm.M(15.0f));
        a3.setTextSize(bm.M(13.0f));
        e2.setStrokeWidth(bm.M(f11));
        f2.setStrokeWidth(bm.M(2.33f));
        Y2.setTextSize(bm.M(f10));
        Y2.setTypeface(bm.o());
    }

    public static tx9 H0(int i10, int i11) {
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, Z(i10, -1));
    }

    public static void H1(o0c o0cVar, n0c n0cVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        if (tL_theme != null) {
            TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (o0cVar == null) {
                    String p02 = p0(themeSettings);
                    if (p02 == null || (o0cVar = (o0c) hashMap.get(p02)) == null) {
                        return;
                    } else {
                        n0cVar = (n0c) o0cVar.d0.get(tL_theme.id);
                    }
                }
                if (n0cVar == null) {
                    return;
                }
                TLRPC.TL_theme tL_theme2 = n0cVar.r;
                if (tL_theme2 != null) {
                    o0cVar.d0.remove(tL_theme2.id);
                }
                n0cVar.r = tL_theme;
                n0cVar.t = i10;
                o0cVar.d0.put(tL_theme.id, n0cVar);
                if (!o0c.a(n0cVar, themeSettings)) {
                    o0c.g(n0cVar, themeSettings);
                    o0c o0cVar2 = I;
                    if (o0cVar2 == o0cVar && o0cVar2.Z == n0cVar.a) {
                        r1(false, false);
                        o0c o0cVar3 = I;
                        J1(o0cVar3, J == o0cVar3, -1, null);
                    }
                }
                TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                n0cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                o0cVar.U = false;
            } else {
                if (o0cVar != null) {
                    str = o0cVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    o0cVar = (o0c) hashMap.get(str);
                }
                if (o0cVar == null) {
                    return;
                }
                o0cVar.G = tL_theme;
                o0cVar.a = tL_theme.title;
                File file = new File(o0cVar.b);
                File file2 = new File(a.h(), ho4.o(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        bm.E(file, file2);
                        o0cVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        zf4.g(e10, true);
                    }
                }
                if (z10) {
                    o0cVar.H = false;
                    o0cVar.h0 = null;
                    o0cVar.i0 = null;
                    xw7.f(o0cVar.F).a(o0cVar, xw7.a2);
                    xw7.f(o0cVar.F).a(o0cVar, xw7.b2);
                    uf4 I10 = uf4.I(o0cVar.F);
                    TLRPC.TL_theme tL_theme3 = o0cVar.G;
                    I10.a0(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    o0cVar.U = false;
                }
                hashMap.put(o0cVar.k(), o0cVar);
            }
            w1(true, false);
        }
    }

    public static ShapeDrawable I(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static String I0() {
        j0c j0cVar = I.j0;
        return j0cVar != null ? j0cVar.c : e1() ? "t" : "d";
    }

    public static void I1(o0c o0cVar) {
        Collections.sort(o0cVar.c0, new jla((byte) 11));
    }

    public static ShapeDrawable J(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static tx9 J0(int i10, int i11, k0c k0cVar) {
        return i11 >= 0 ? new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(u0(i11, k0cVar)), new ColorDrawable(-1)) : d0(i10, 2, -1);
    }

    public static void J1(o0c o0cVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view == null || !view.isAttachedToWindow()) {
            iArr[0] = bm.q.x / 2;
            iArr[1] = 0;
        } else {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        }
        xw7.e().k(xw7.B4, o0cVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static jp2 K(int i10, int i11) {
        Drawable e10 = i11 != 0 ? o40.e(a.b, i11) : null;
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        jp2 jp2Var = new jp2(shapeDrawable, e10);
        jp2Var.h = i10;
        jp2Var.n = i10;
        return jp2Var;
    }

    public static tx9 K0(k0c k0cVar, boolean z10) {
        int u02 = u0(c6, k0cVar);
        return z10 ? J0(u02, X5, k0cVar) : d0(u02, 2, -1);
    }

    public static int K1(SparseIntArray sparseIntArray) {
        int i10 = pb;
        int i11 = qb;
        int i12 = lb;
        int[] iArr = {i12, ob, i10, i11};
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            if (i18 == i12 || sparseIntArray.indexOfKey(i18) >= 0) {
                int i19 = sparseIntArray.get(i18, Zl[i18]);
                int red = Color.red(i19) + i13;
                int green = Color.green(i19) + i15;
                i14++;
                i16 = Color.blue(i19) + i16;
                i15 = green;
                i13 = red;
            }
        }
        return Color.rgb(i13 / i14, i15 / i14, i16 / i14);
    }

    public static tx9 L(int i10, int i11, int i12) {
        z.setColor(-1);
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new a0c(i11, i12));
    }

    public static tx9 L0(boolean z10) {
        int v02 = v0(null, c6, false);
        return z10 ? J0(v02, X5, null) : d0(v02, 2, -1);
    }

    public static void L1(e eVar) {
        if (o != 0) {
            if (eVar != null) {
                try {
                    j41.b0(eVar).J(R.raw.auto_night_off, o == 3 ? wi6.M0(2131753771, "AutoNightSystemModeOff") : wi6.M0(2131753776, "AutoNightModeOff"), wi6.M0(2131745079, "Settings"), 5000, false, new w29(eVar, (byte) 8)).j();
                } catch (Exception e10) {
                    zf4.g(e10, true);
                }
            }
            o = 0;
            u1();
            x();
        }
    }

    public static void M() {
        N();
        if (w2 == null) {
            w2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            x2 = textPaint;
            TextPaint h10 = nu9.h(textPaint, 1);
            y2 = h10;
            TextPaint h11 = nu9.h(h10, 1);
            A2 = h11;
            h11.setTypeface(bm.o());
            Q1 = new Paint(1);
            Paint paint = new Paint(1);
            R1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = R1;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            TextPaint textPaint2 = new TextPaint(1);
            B2 = textPaint2;
            C2 = nu9.h(textPaint2, 1);
            Paint paint3 = new Paint();
            S1 = paint3;
            paint3.setPathEffect(kd6.c());
            Paint paint4 = new Paint();
            T1 = paint4;
            paint4.setPathEffect(kd6.c());
            Paint paint5 = new Paint();
            U1 = paint5;
            paint5.setPathEffect(kd6.c());
            Paint paint6 = new Paint(1);
            e2 = paint6;
            paint6.setStrokeCap(cap);
            e2.setStyle(style);
            e2.setColor(-1610612737);
            Paint paint7 = new Paint(1);
            f2 = paint7;
            paint7.setStrokeCap(cap);
            f2.setStyle(style);
            H2 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            z2 = textPaint3;
            textPaint3.setTypeface(Typeface.DEFAULT_BOLD);
            TextPaint textPaint4 = new TextPaint(1);
            I2 = textPaint4;
            J2 = nu9.h(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            K2 = textPaint5;
            TextPaint h12 = nu9.h(textPaint5, 1);
            L2 = h12;
            M2 = nu9.h(h12, 1);
            D2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            E2 = textPaint6;
            F2 = nu9.h(textPaint6, 1);
            N2 = new TextPaint(1);
            O2 = new TextPaint(1);
            P2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            Q2 = textPaint7;
            R2 = nu9.h(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            S2 = textPaint8;
            T2 = nu9.h(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            X2 = textPaint9;
            W2 = nu9.h(textPaint9, 1);
            Y2 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            G2 = textPaint10;
            textPaint10.setTypeface(bm.o());
            Paint paint8 = new Paint(1);
            V1 = paint8;
            paint8.setStyle(style);
            V1.setStrokeCap(cap);
            W1 = new Paint(1);
            Paint paint9 = new Paint(1);
            X1 = paint9;
            paint9.setStyle(style);
            X1.setStrokeCap(cap);
            Y1 = new Paint(1);
            Z1 = new Paint(1);
            a2 = new Paint(1);
            Paint paint10 = new Paint(1);
            b2 = paint10;
            paint10.setStyle(style);
            b2.setStrokeCap(cap);
            m2 = new TextPaint(1);
            n2 = new TextPaint(1);
            o2 = new TextPaint(1);
            TextPaint h13 = nu9.h(m2, 1);
            p2 = h13;
            h13.setTypeface(bm.o());
            c2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            Z2 = textPaint11;
            a3 = nu9.h(textPaint11, 1);
            d2 = new Paint();
            new Paint(1);
            g2 = new Paint(1);
            h2 = new Paint(1);
            TextPaint textPaint12 = m2;
            int i10 = Tc;
            d(i10, textPaint12, "paintChatActionText");
            d(i10, n2, "paintChatActionText2");
            d(i10, o2, "paintChatActionText3");
            d(yd, K2, "paintChatBotButton");
            d(De, d2, "paintChatComposeBackground");
            d(hd, c2, "paintChatTimeBackground");
        }
    }

    public static uja M0(k0c k0cVar) {
        return k0cVar != null ? k0cVar.d() : X;
    }

    public static void M1(fc7 fc7Var) {
        x50 x50Var = X4;
        if (x50Var == null) {
            return;
        }
        if (x50Var.i == null || fc7Var == null) {
            x50Var.i = null;
            return;
        }
        HashMap hashMap = Y4;
        if (hashMap == null) {
            hashMap = new HashMap();
            Y4 = hashMap;
        }
        hashMap.put(fc7Var, X4);
        X4.d(false, null);
        bm.h3(new bu1(fc7Var, (byte) 3), 200L);
        X4 = null;
    }

    public static void N() {
        synchronized (c) {
            if (i2 == null) {
                i2 = new TextPaint(1);
                r2 = new TextPaint(1);
                s2 = new TextPaint[6];
                t2 = new TextPaint(1);
                u2 = new TextPaint(1);
                v2 = new TextPaint(1);
                TextPaint textPaint = new TextPaint(1);
                q2 = textPaint;
                textPaint.setTypeface(bm.o());
                TextPaint textPaint2 = new TextPaint(1);
                Q2 = textPaint2;
                textPaint2.setTypeface(bm.o());
                TextPaint textPaint3 = new TextPaint(1);
                S2 = textPaint3;
                textPaint3.setTypeface(bm.o());
                T2 = new TextPaint(1);
                U2 = new TextPaint(1);
                V2 = new TextPaint(1);
                W2 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                X2 = textPaint4;
                textPaint4.setTypeface(bm.o());
                R2 = new TextPaint(1);
                O2 = new TextPaint(1);
                N2 = new TextPaint(1);
                TextPaint textPaint5 = new TextPaint(1);
                j2 = textPaint5;
                Typeface typeface = Typeface.MONOSPACE;
                textPaint5.setTypeface(typeface);
                TextPaint textPaint6 = new TextPaint(1);
                k2 = textPaint6;
                textPaint6.setTypeface(typeface);
                TextPaint textPaint7 = new TextPaint(1);
                l2 = textPaint7;
                textPaint7.setTypeface(typeface);
                new TextPaint(1);
                P2 = new TextPaint(1);
            }
            float[] fArr = {0.68f, 0.46f, 0.34f, 0.28f, 0.22f, 0.19f};
            int i10 = 0;
            while (true) {
                TextPaint[] textPaintArr = s2;
                if (i10 < textPaintArr.length) {
                    textPaintArr[i10] = new TextPaint(1);
                    s2[i10].setTextSize(bm.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    t2.setTextSize(bm.M(46.0f));
                    u2.setTextSize(bm.M(38.0f));
                    v2.setTextSize(bm.M(30.0f));
                    i2.setTextSize(bm.M(hqa.T0));
                    r2.setTextSize(bm.M(14.0f));
                    q2.setTextSize(bm.M(15.0f));
                    Q2.setTextSize(bm.M(r1));
                    S2.setTextSize(bm.M(r1));
                    T2.setTextSize(bm.M(r1));
                    float f10 = (((hqa.T0 << 1) + 10) / 3.0f) - 1.0f;
                    U2.setTextSize(bm.M(f10));
                    V2.setTextSize(bm.M(r1));
                    P2.setTextSize(bm.M(12.0f));
                    X2.setTextSize(bm.M(f10));
                    W2.setTextSize(bm.M(r1 - 2.0f));
                    R2.setTextSize(bm.M(r1));
                    O2.setTextSize(bm.M(f10));
                    j2.setTextSize(bm.M(Math.max(Math.min(10, hqa.T0 - 1), hqa.T0 - 2)));
                    k2.setTextSize(bm.M(Math.max(Math.min(10, hqa.T0 - 2), hqa.T0 - 3)));
                    l2.setTextSize(bm.M(Math.max(Math.min(10, hqa.T0 - 2), hqa.T0 - 5)));
                }
            }
        }
    }

    public static Drawable N0(int i10, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return ((StateListDrawable) drawable).getStateDrawable(i10);
        }
        if (nm == null) {
            try {
                nm = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = nm;
        if (method == null) {
            return null;
        }
        try {
            return (Drawable) method.invoke(drawable, Integer.valueOf(i10));
        } catch (Exception unused2) {
            return null;
        }
    }

    public static boolean N1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        return ((((((float) Color.blue(i11)) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f) + (((((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f) + ((((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f)) * 0.2126f)) > 0.705f || (blue * 0.0722f) + ((green * 0.7152f) + (red * 0.2126f)) > 0.705f;
    }

    public static void O(Context context) {
        if (h0 == null) {
            Paint paint = new Paint();
            h0 = paint;
            paint.setStrokeWidth(1.0f);
            Paint paint2 = new Paint();
            i0 = paint2;
            paint2.setStrokeWidth(1.0f);
            n0 = new Paint(1);
            Paint paint3 = new Paint(1);
            l0 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            l0.setStrokeWidth(bm.M(2.0f));
            l0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            k0 = paint4;
            paint4.setColor(0);
            k0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            m0 = new Paint(1);
            Paint paint5 = new Paint();
            j0 = paint5;
            paint5.setPathEffect(kd6.c());
            Resources resources = context.getResources();
            Drawable drawable = resources.getDrawable(R.drawable.chats_saved);
            Drawable[] drawableArr = o0;
            drawableArr[0] = drawable;
            drawableArr[1] = resources.getDrawable(R.drawable.ghost);
            drawableArr[2] = resources.getDrawable(R.drawable.msg_folders_private);
            drawableArr[3] = resources.getDrawable(R.drawable.msg_folders_requests);
            drawableArr[4] = resources.getDrawable(R.drawable.msg_folders_groups);
            drawableArr[5] = resources.getDrawable(R.drawable.msg_folders_channels);
            drawableArr[6] = resources.getDrawable(R.drawable.msg_folders_bots);
            drawableArr[7] = resources.getDrawable(R.drawable.msg_folders_muted);
            drawableArr[8] = resources.getDrawable(R.drawable.msg_folders_read);
            drawableArr[9] = resources.getDrawable(R.drawable.msg_folders_archive);
            drawableArr[10] = resources.getDrawable(R.drawable.msg_folders_private);
            drawableArr[11] = resources.getDrawable(R.drawable.chats_replies);
            drawableArr[12] = resources.getDrawable(R.drawable.other_chats);
            drawableArr[13] = resources.getDrawable(R.drawable.msg_stories_closefriends);
            drawableArr[14] = resources.getDrawable(R.drawable.filled_gift_premium);
            drawableArr[15] = resources.getDrawable(R.drawable.filled_unknown);
            drawableArr[16] = resources.getDrawable(R.drawable.filled_unclaimed);
            drawableArr[17] = resources.getDrawable(R.drawable.large_repost_story);
            drawableArr[18] = resources.getDrawable(R.drawable.large_hidden);
            drawableArr[19] = resources.getDrawable(R.drawable.large_notes);
            drawableArr[20] = resources.getDrawable(R.drawable.filled_folder_new);
            drawableArr[21] = resources.getDrawable(R.drawable.filled_folder_existing);
            drawableArr[22] = resources.getDrawable(R.drawable.filled_giveaway_premium);
            drawableArr[23] = resources.getDrawable(R.drawable.filled_giveaway_stars);
            drawableArr[24] = resources.getDrawable(R.drawable.filled_suggest_chat_avatar);
            cd9 cd9Var = s1;
            if (cd9Var != null) {
                cd9Var.setCallback(null);
                s1.y(false);
            }
            cd9 cd9Var2 = t1;
            if (cd9Var2 != null) {
                cd9Var2.y(false);
            }
            cd9 cd9Var3 = u1;
            if (cd9Var3 != null) {
                cd9Var3.y(false);
            }
            cd9 cd9Var4 = v1;
            if (cd9Var4 != null) {
                cd9Var4.y(false);
            }
            cd9 cd9Var5 = w1;
            if (cd9Var5 != null) {
                cd9Var5.y(false);
            }
            cd9 cd9Var6 = x1;
            if (cd9Var6 != null) {
                cd9Var6.y(false);
            }
            s1 = new cd9(R.raw.chats_archiveavatar, bm.M(36.0f), bm.M(36.0f), false, null);
            t1 = new cd9(R.raw.chats_archive, bm.M(36.0f), bm.M(36.0f), false, null);
            u1 = new cd9(R.raw.chats_unarchive, bm.M(36.0f), bm.M(36.0f), false, null);
            v1 = new cd9(R.raw.chats_hide, bm.M(36.0f), bm.M(36.0f), false, null);
            w1 = new cd9(R.raw.chats_unhide, bm.M(36.0f), bm.M(36.0f), false, null);
            x1 = new cd9(R.raw.chat_audio_record_delete, bm.M(30.0f), bm.M(30.0f), false, null);
            F1 = new cd9(R.raw.swipe_mute, bm.M(36.0f), bm.M(36.0f), false, null);
            G1 = new cd9(R.raw.swipe_unmute, bm.M(36.0f), bm.M(36.0f), false, null);
            J1 = new cd9(R.raw.swipe_read, bm.M(36.0f), bm.M(36.0f), false, null);
            K1 = new cd9(R.raw.swipe_unread, bm.M(36.0f), bm.M(36.0f), false, null);
            H1 = new cd9(R.raw.swipe_delete, bm.M(36.0f), bm.M(36.0f), false, null);
            M1 = new cd9(R.raw.swipe_unpin, bm.M(36.0f), bm.M(36.0f), false, null);
            L1 = new cd9(R.raw.swipe_pin, bm.M(36.0f), bm.M(36.0f), false, null);
            I1 = new cd9(R.raw.swipe_community_ungroup, bm.M(28.0f), bm.M(28.0f), false, null);
            k();
        }
    }

    public static float[] O0(int i10) {
        ThreadLocal threadLocal = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? km : jm : im : hm : gm;
        float[] fArr = (float[]) threadLocal.get();
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[3];
        threadLocal.set(fArr2);
        return fArr2;
    }

    public static cp7 P(int i10, int i11) {
        int i12;
        int i13;
        cp7 cp7Var = new cp7(false, -2368069, -9722489, -2762611, -7817084);
        if (i10 <= 0 || i11 <= 0) {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            i9d c10 = w9d.c();
            r1 = c10 != null ? c10.a : null;
            i12 = max;
            i13 = min;
        } else {
            i13 = i10;
            i12 = i11;
        }
        if (r1 == null) {
            r1 = usb.c(1.0f, R.raw.default_pattern, i13, i12, -16777216, 2);
        }
        cp7Var.v(34, r1);
        cp7Var.w(cp7Var.f());
        return cp7Var;
    }

    public static o0c P0(String str) {
        return (o0c) H.get(str);
    }

    public static void Q(Context context) {
        O(context);
        if (I0 == null) {
            TextPaint textPaint = new TextPaint(1);
            I0 = textPaint;
            TextPaint h10 = nu9.h(textPaint, 1);
            J0 = h10;
            h10.setTypeface(bm.o());
            t0 = new Paint(1);
            q0 = new Paint(1);
            x0 = new Paint(1);
        }
        I0.setTextSize(bm.M(12.0f));
        J0.setTextSize(bm.M(13.0f));
        if (y0 == null) {
            Resources resources = context.getResources();
            y0 = new TextPaint[2];
            z0 = new TextPaint[2];
            C0 = new TextPaint[2];
            E0 = new TextPaint[2];
            for (int i10 = 0; i10 < 2; i10++) {
                y0[i10] = new TextPaint(1);
                y0[i10].setTypeface(bm.o());
                z0[i10] = new TextPaint(1);
                z0[i10].setTypeface(bm.o());
                C0[i10] = new TextPaint(1);
                E0[i10] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            A0 = textPaint2;
            TextPaint h11 = nu9.h(textPaint2, 1);
            B0 = h11;
            TextPaint h12 = nu9.h(h11, 1);
            D0 = h12;
            F0 = nu9.h(h12, 1);
            G0 = new TextPaint(1);
            H0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            K0 = textPaint3;
            TextPaint h13 = nu9.h(textPaint3, 1);
            L0 = h13;
            M0 = nu9.h(h13, 1);
            N0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            O0 = textPaint4;
            textPaint4.setTypeface(bm.o());
            r0 = new Paint();
            s0 = new Paint(1);
            v0 = new Paint(1);
            u0 = new Paint(1);
            w0 = new Paint(1);
            X0 = resources.getDrawable(R.drawable.list_secret);
            Y0 = resources.getDrawable(R.drawable.msg_mini_lock2);
            Q0 = resources.getDrawable(R.drawable.list_check).mutate();
            P0 = resources.getDrawable(R.drawable.community_cards).mutate();
            R0 = resources.getDrawable(R.drawable.minithumb_play).mutate();
            S0 = resources.getDrawable(R.drawable.list_check).mutate();
            T0 = resources.getDrawable(R.drawable.list_halfcheck);
            U0 = new yp7();
            V0 = resources.getDrawable(R.drawable.list_warning_sign);
            W0 = resources.getDrawable(R.drawable.list_reorder).mutate();
            Z0 = resources.getDrawable(R.drawable.list_mute).mutate();
            a1 = resources.getDrawable(R.drawable.list_unmute).mutate();
            b1 = resources.getDrawable(R.drawable.mini_ephemeral_hidden_16).mutate();
            c1 = resources.getDrawable(R.drawable.verified_area).mutate();
            d1 = new s4a(0);
            e1 = new s4a(1);
            f1 = new s4a(2);
            g1 = resources.getDrawable(R.drawable.verified_check).mutate();
            k1 = resources.getDrawable(R.drawable.filled_chatlist_mention).mutate();
            l1 = resources.getDrawable(R.drawable.filled_chatlist_reaction).mutate();
            m1 = resources.getDrawable(R.drawable.filled_chatlist_poll).mutate();
            n1 = resources.getDrawable(R.drawable.filled_chatlist_mention).mutate();
            o1 = resources.getDrawable(R.drawable.filled_chatlist_reaction).mutate();
            p1 = resources.getDrawable(R.drawable.filled_chatlist_poll).mutate();
            h1 = resources.getDrawable(R.drawable.list_pin);
            i1 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            j1 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            r1 = resources.getDrawable(R.drawable.msg_mini_forumarrow);
            p0 = resources.getDrawable(R.drawable.preview_arrow);
            RectF rectF = new RectF();
            U4[0] = new Path();
            U4[2] = new Path();
            float M10 = bm.M(12.0f);
            float M11 = bm.M(12.0f);
            rectF.set(M10 - bm.M(5.0f), M11 - bm.M(5.0f), bm.M(5.0f) + M10, bm.M(5.0f) + M11);
            U4[2].arcTo(rectF, -160.0f, -110.0f, true);
            U4[2].arcTo(rectF, 20.0f, -110.0f, true);
            U4[0].moveTo(M10, bm.M(8.0f) + M11);
            U4[0].lineTo(M10, bm.M(2.0f) + M11);
            U4[0].lineTo(bm.M(3.0f) + M10, bm.M(5.0f) + M11);
            U4[0].close();
            U4[0].moveTo(M10, M11 - bm.M(8.0f));
            U4[0].lineTo(M10, M11 - bm.M(2.0f));
            U4[0].lineTo(M10 - bm.M(3.0f), M11 - bm.M(5.0f));
            U4[0].close();
            n();
        }
        D0.setTextSize(bm.M(14.0f));
        F0.setTextSize(bm.M(12.0f));
        G0.setTextSize(bm.M(12.0f));
        G0.setTypeface(bm.o());
        H0.setTextSize(bm.M(12.0f));
        H0.setTypeface(bm.o());
        K0.setTextSize(bm.M(13.0f));
        L0.setTextSize(bm.M(11.0f));
        M0.setTextSize(bm.M(15.0f));
        N0.setTextSize(bm.M(15.0f));
        O0.setTextSize(bm.M(10.0f));
        A0.setTextSize(bm.M(16.0f));
        B0.setTextSize(bm.M(16.0f));
    }

    public static Drawable Q0(String str) {
        return (Drawable) Vl.get(str);
    }

    public static d0c R(Context context) {
        return S(context, v0(null, o5, false), v0(null, p5, false));
    }

    public static Drawable R0(String str, k0c k0cVar) {
        Drawable drawable = k0cVar != null ? k0cVar.getDrawable(str) : null;
        return drawable != null ? drawable : (Drawable) Vl.get(str);
    }

    public static d0c S(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(R.drawable.search_dark).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(R.drawable.search_dark_activated).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        d0c d0cVar = new d0c();
        d0cVar.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_focused}, mutate2);
        d0cVar.addState(new int[]{android.R.attr.state_focused}, mutate2);
        d0cVar.addState(StateSet.WILD_CARD, mutate);
        return d0cVar;
    }

    public static SparseIntArray S0(File file, String str, String[] strArr) {
        boolean z10;
        FileInputStream fileInputStream;
        int intValue;
        SparseIntArray sparseIntArray = new SparseIntArray();
        FileInputStream fileInputStream2 = null;
        try {
            byte[] bArr = new byte[1024];
            fileInputStream = new FileInputStream(str != null ? o0(str) : file);
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            boolean z11 = false;
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read == i10) {
                        break;
                    }
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = i12;
                    while (true) {
                        if (i13 >= read) {
                            break;
                        }
                        if (bArr[i13] == 10) {
                            int i16 = i13 - i14;
                            int i17 = i16 + 1;
                            String str2 = new String(bArr, i14, i16);
                            if (str2.startsWith("WLS=")) {
                                if (strArr != null && strArr.length > 0) {
                                    strArr[0] = str2.substring(4);
                                }
                            } else {
                                if (str2.startsWith("WPS")) {
                                    i11 = i15 + i17;
                                    z11 = true;
                                    break;
                                }
                                int indexOf = str2.indexOf(61);
                                if (indexOf != i10) {
                                    String substring = str2.substring(0, indexOf);
                                    String substring2 = str2.substring(indexOf + 1);
                                    if (substring2.length() <= 0 || substring2.charAt(0) != '#') {
                                        intValue = Utilities.z(substring2).intValue();
                                    } else {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused) {
                                            intValue = Utilities.z(substring2).intValue();
                                        }
                                    }
                                    int d10 = xef.d(substring);
                                    if (d10 >= 0) {
                                        sparseIntArray.put(d10, intValue);
                                    }
                                }
                            }
                            i14 += i17;
                            i15 += i17;
                        }
                        i13++;
                        i10 = -1;
                    }
                    if (i12 == i15) {
                        break;
                    }
                    fileInputStream.getChannel().position(i15);
                    if (z11) {
                        break;
                    }
                    i12 = i15;
                    i10 = -1;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    z10 = true;
                    try {
                        zf4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                zf4.g(e, z10);
                                return sparseIntArray;
                            }
                        }
                        return sparseIntArray;
                    } finally {
                    }
                }
            }
            sparseIntArray.put(a5, i11);
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            fileInputStream.close();
        } catch (Exception e11) {
            e = e11;
            z10 = true;
            zf4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static d0c T(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        d0c d0cVar = new d0c();
        d0cVar.setEnterFadeDuration(1);
        d0cVar.setExitFadeDuration(xw7.d3);
        d0cVar.addState(new int[]{android.R.attr.state_selected}, mutate2);
        d0cVar.addState(new int[0], mutate);
        return d0cVar;
    }

    public static float T0(float f10) {
        return (f10 >= 0.0f || I.o()) ? f10 : -f10;
    }

    public static tx9 U(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new f0c(i11, i12, i13, i14, f10));
    }

    public static Paint U0(k0c k0cVar) {
        Paint c10;
        return (k0cVar == null || (c10 = k0cVar.c("paintDivider")) == null) ? V0("paintDivider") : c10;
    }

    public static void V(Context context) {
        if (O1 == null) {
            N1 = new TextPaint(1);
            Resources resources = context.getResources();
            O1 = resources.getDrawable(R.drawable.verified_area).mutate();
            P1 = resources.getDrawable(R.drawable.verified_check).mutate();
            p();
        }
        N1.setTextSize(bm.M(16.0f));
    }

    public static Paint V0(String str) {
        if (Objects.equals(str, "paintDivider")) {
            return h0;
        }
        int i10 = 0;
        if (str != null) {
            switch (str) {
                case "paintChatMessageBackgroundSelected":
                    i10 = 3;
                    break;
                case "paintChatActionBackground":
                    i10 = 1;
                    break;
                case "paintChatActionBackgroundSelected":
                    i10 = 2;
                    break;
            }
        }
        return i10 != 0 ? X.c(i10) : (Paint) Xl.get(str);
    }

    public static tx9 W(int i10, int i11, int i12) {
        z.setColor(-1);
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new l0c(i11, i12));
    }

    public static Drawable W0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = o40.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static tx9 X(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), a0(bm.M(f10), bm.M(f11), i10), new l0c(f10, f11));
    }

    public static Drawable X0(Context context, int i10, int i11) {
        return W0(context, i10, v0(null, i11, false));
    }

    public static tx9 Y(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new l0c(i11, i12, i13, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable Y0(boolean z10) {
        File file;
        int i10;
        Throwable th2;
        FileInputStream fileInputStream;
        int i11 = dm.get(ye);
        i9d i9dVar = null;
        if (i11 != 0) {
            int i12 = dm.get(ze);
            int i13 = dm.get(Ae);
            int i14 = dm.get(Be);
            dm.get(Ce, -1);
            n0c i15 = I.i(false);
            if (i15 != null && !TextUtils.isEmpty(i15.o) && M == null) {
                i9dVar = w9d.d(i15.o);
            }
            if (i12 == 0 && i9dVar == null) {
                return new ColorDrawable(i11);
            }
            cp7 cp7Var = new cp7(false, i11, i12, i13, i14);
            if (i9dVar != null) {
                cp7Var.v((int) (i15.p * 100.0f), i9dVar.a);
                cp7Var.w(cp7Var.f());
            }
            return cp7Var;
        }
        if (d0 > 0) {
            o0c o0cVar = I;
            if (o0cVar.b != null || o0cVar.d != null) {
                String str = o0cVar.d;
                file = str != null ? o0(str) : new File(I.b);
                i10 = d0;
                if (file != null) {
                    try {
                        try {
                            if (z10) {
                                FileInputStream fileInputStream2 = new FileInputStream(file);
                                try {
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    long j10 = i10;
                                    fileInputStream2.getChannel().position(j10);
                                    BitmapFactory.decodeStream(fileInputStream2, null, options);
                                    float f10 = options.outWidth;
                                    float f11 = options.outHeight;
                                    int M10 = bm.M(100.0f);
                                    int i16 = 1;
                                    while (true) {
                                        f10 /= 2.0f;
                                        float f12 = M10;
                                        if (f10 < f12) {
                                            break;
                                        }
                                        f11 /= 2.0f;
                                        if (f11 < f12) {
                                            break;
                                        }
                                        i16 <<= 1;
                                    }
                                    options.inJustDecodeBounds = false;
                                    options.inSampleSize = i16;
                                    fileInputStream2.getChannel().position(j10);
                                    Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream2, null, options);
                                    if (decodeStream == null) {
                                        fileInputStream2.close();
                                        return null;
                                    }
                                    BitmapDrawable bitmapDrawable = new BitmapDrawable(decodeStream);
                                    try {
                                        fileInputStream2.close();
                                        return bitmapDrawable;
                                    } catch (Exception e10) {
                                        zf4.g(e10, true);
                                        return bitmapDrawable;
                                    }
                                } catch (Throwable th3) {
                                    fileInputStream = fileInputStream2;
                                    th2 = th3;
                                    try {
                                        zf4.g(th2, true);
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        return null;
                                    } finally {
                                    }
                                }
                            } else {
                                Bitmap l12 = l1(new FileInputStream(file), i10);
                                if (l12 != null) {
                                    return new BitmapDrawable(l12);
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            fileInputStream = null;
                        }
                    } catch (Exception e11) {
                        zf4.g(e11, true);
                    }
                }
                return null;
            }
        }
        file = null;
        i10 = 0;
        if (file != null) {
        }
        return null;
    }

    public static ShapeDrawable Z(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static int Z0(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static int a(float f10, float f11, int i10) {
        float[] O02 = O0(5);
        Color.colorToHSV(i10, O02);
        float f12 = O02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            O02[1] = t7f.a(f12 + f10, 0.0f, 1.0f);
        }
        O02[2] = t7f.a(O02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static ShapeDrawable a0(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static String a1(j0c j0cVar) {
        String str;
        if (j0cVar == null || TextUtils.isEmpty(j0cVar.c) || j0cVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (j0cVar.i) {
            sb2.append("blur");
        }
        if (j0cVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = j0cVar.d;
        if (i10 == 0) {
            str = "https://attheme.org?slug=" + j0cVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (j0cVar.d >> 8)) & 255), Byte.valueOf((byte) (j0cVar.d & xw7.d4))).toLowerCase();
            int i11 = j0cVar.e;
            String lowerCase2 = i11 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (j0cVar.e >> 8)) & 255), Byte.valueOf((byte) (j0cVar.e & xw7.d4))).toLowerCase() : null;
            int i12 = j0cVar.f;
            String lowerCase3 = i12 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (j0cVar.f >> 8)) & 255), Byte.valueOf((byte) (j0cVar.f & xw7.d4))).toLowerCase() : null;
            int i13 = j0cVar.g;
            String lowerCase4 = i13 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (j0cVar.g >> 8)) & 255), Byte.valueOf((byte) (j0cVar.g & xw7.d4))).toLowerCase() : null;
            if (lowerCase2 != null) {
                if (lowerCase3 == null) {
                    StringBuilder m10 = o40.m(ho4.p(lowerCase, "-", lowerCase2), "&rotation=");
                    m10.append(j0cVar.h);
                    lowerCase = m10.toString();
                } else if (lowerCase4 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(lowerCase);
                    sb3.append("~");
                    sb3.append(lowerCase2);
                    sb3.append("~");
                    sb3.append(lowerCase3);
                    lowerCase = o40.l(sb3, "~", lowerCase4);
                } else {
                    lowerCase = lowerCase + "~" + lowerCase2 + "~" + lowerCase3;
                }
            }
            str = "https://attheme.org?slug=" + j0cVar.c + "&intensity=" + ((int) (j0cVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() <= 0) {
            return str;
        }
        StringBuilder m11 = o40.m(str, "&mode=");
        m11.append(sb2.toString());
        return m11.toString();
    }

    public static int b(int i10, int i11) {
        float[] O02 = O0(5);
        Color.colorToHSV(i11, O02);
        float f10 = O02[0];
        float f11 = O02[1];
        Color.colorToHSV(i10, O02);
        O02[0] = f10;
        O02[1] = bm.V1(O02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static InsetDrawable b0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(bm.O(2.0f), 0.0f, bm.O(0.33f), p1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
    }

    public static boolean b1() {
        return P && I.j0 != null;
    }

    public static void c(String str, Drawable drawable, int i10) {
        Vl.put(str, drawable);
        Wl.put(str, Integer.valueOf(i10));
    }

    public static tx9 c0(int i10, int i11) {
        return d0(i10, i11, -1);
    }

    public static boolean c1(int i10) {
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        float f10 = O02[1];
        return f10 > 0.1f && f10 < 0.9f;
    }

    public static void d(int i10, Paint paint, String str) {
        Xl.put(str, paint);
        Yl.put(str, Integer.valueOf(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tx9 d0(int i10, int i11, int i12) {
        Drawable drawable;
        if (i11 != 1 && i11 != 5) {
            if (i11 == 1 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) {
                z.setColor(-1);
                drawable = new e0c(i11, i12);
            } else if (i11 == 2) {
                drawable = new ColorDrawable(-1);
            }
            tx9 tx9Var = new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
            if (i11 == 1) {
                if (i11 == 5) {
                    tx9Var.setRadius(-1);
                }
                return tx9Var;
            }
            if (i12 <= 0) {
                i12 = bm.M(20.0f);
            }
            tx9Var.setRadius(i12);
            return tx9Var;
        }
        drawable = null;
        tx9 tx9Var2 = new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
        if (i11 == 1) {
        }
    }

    public static boolean d1(int i10) {
        return dm.indexOfKey(i10) >= 0;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = gl;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, p1(0.1f, -1));
            }
        }
        int[] iArr = Zl;
        int i11 = la;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int K12 = K1(sparseIntArray2);
        int i13 = il;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, t(i12, z10, false));
        }
        int i14 = jl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, t(i12, z10, true));
        }
        int i15 = kl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, t(K12, z10, false));
        }
        int i16 = ll;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, t(K12, z10, true));
        }
        int i17 = ml;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, u(z10, false, true, i12));
        }
        int i18 = nl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, u(z10, true, true, K12));
        }
        int i19 = ol;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, u(z10, false, false, i12));
        }
        int i20 = pl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, u(z10, true, false, K12));
        }
    }

    public static tx9 e0(int i10, int i11) {
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean e1() {
        o0c o0cVar = I;
        if (o0cVar.T && o0cVar.Z == n) {
            return false;
        }
        return dm.indexOfKey(ye) >= 0 || d0 > 0 || !TextUtils.isEmpty(e0);
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = Zl;
        int i10 = la;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int K12 = K1(sparseIntArray2);
        int i12 = al;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, v(i11, z10, false));
        }
        int i13 = bl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, v(K12, z10, true));
        }
        int i14 = cl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i11, z10, false));
        }
        int i15 = dl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(K12, z10, true));
        }
        int i16 = fl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Lb;
            sparseIntArray2.put(i16, p1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = el;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Jd;
                sparseIntArray2.put(i18, p1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    public static e5a f0(int i10, View view, View view2, k0c k0cVar) {
        return new e5a(view, view2, new wja(k0cVar), i10);
    }

    public static boolean f1() {
        return em != null;
    }

    public static void g(Drawable drawable) {
        int i10 = dm.get(sd);
        boolean z10 = (drawable instanceof cp7) && i10 == 0;
        if (i10 == 0) {
            i10 = TLObject.FLAG_30;
        }
        uja ujaVar = X;
        ujaVar.i(3).c.a(i10);
        if (!z10) {
            ujaVar.g(3, null, null);
            ujaVar.f(3, null, xw7.d4);
            return;
        }
        cp7 cp7Var = (cp7) drawable;
        Bitmap bitmap = cp7Var.h;
        int i11 = oya.T;
        ujaVar.g(3, bitmap, new wh8((Object) cp7Var, (byte) 19));
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 2.5f);
        bm.p2(colorMatrix, 0.75f);
        ujaVar.f(3, colorMatrix, 64);
    }

    public static tx9 g0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean g1(k0c k0cVar) {
        return k0cVar != null ? k0cVar.e() : hqa.B0;
    }

    public static void h() {
        Drawable drawable = b0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static tx9 h0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        float f10 = i10;
        float f11 = i11;
        float f12 = i12;
        float f13 = i13;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setPadding(0, 0, 0, 0);
        shapeDrawable.getPaint().setColor(i14);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable2.getPaint().setColor(i16);
        shapeDrawable2.setPadding(0, 0, 0, 0);
        return new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean h1() {
        return I.o();
    }

    public static void i(Drawable drawable) {
        int valueAt;
        int valueAt2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        Bitmap bitmap;
        wh8 wh8Var;
        if (m2 == null) {
            return;
        }
        W = Z;
        Y = a0;
        boolean z11 = hqa.B0;
        int i13 = Wc;
        if (z11) {
            int v02 = v0(null, oa, false);
            int v03 = v0(null, ya, false);
            valueAt = fp2.l(v03, v02);
            valueAt2 = fp2.l(fp2.p(v03, Math.min(xw7.d4, Color.alpha(v03) << 1)), v02);
            W = valueAt;
            Y = valueAt2;
        } else {
            int indexOfKey = dm.indexOfKey(i13);
            valueAt = indexOfKey >= 0 ? dm.valueAt(indexOfKey) : W;
            int indexOfKey2 = dm.indexOfKey(Xc);
            valueAt2 = indexOfKey2 >= 0 ? dm.valueAt(indexOfKey2) : Y;
        }
        uja ujaVar = X;
        if (z11 || !((((z10 = drawable instanceof cp7)) || (drawable instanceof BitmapDrawable)) && nf6.e(32))) {
            ujaVar.g(1, null, null);
            ujaVar.g(2, null, null);
            if (z11) {
                i12 = za;
                i10 = Aa;
                i11 = i12;
            } else {
                int i14 = Tc;
                int i15 = Uc;
                i10 = Vc;
                i11 = i14;
                i12 = i15;
            }
            B1(i11, S3);
            B1(i11, B3);
            B1(i11, C3);
            B1(i11, D3);
            B1(i11, E3);
            m2.setColor(v0(null, i11, false));
            n2.setColor(v0(null, i11, false));
            o2.setColor(v0(null, i11, false));
            m2.linkColor = v0(null, i12, false);
            p2.setColor(v0(null, i11, false));
            B1(i10, w4);
            B1(i10, k4);
            B1(i10, l4);
            B1(i10, o4);
            B1(i10, r4);
            B1(i10, s4);
            B1(i10, u4);
            B1(i10, t4);
            B1(i10, p4);
            K2.setColor(v0(null, z11 ? Ba : yd, false));
            Drawable drawable2 = m4;
            if (z11) {
                B1(i10, drawable2);
                B1(i10, n4);
            } else {
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                Drawable drawable3 = n4;
                if (drawable3 != null) {
                    drawable3.setColorFilter(null);
                }
            }
        } else {
            if (z10) {
                cp7 cp7Var = (cp7) drawable;
                bitmap = cp7Var.h;
                int i16 = oya.T;
                wh8Var = new wh8((Object) cp7Var, (byte) 19);
            } else if (drawable instanceof BitmapDrawable) {
                WeakReference weakReference = sm;
                if (weakReference == null || weakReference.get() != drawable) {
                    WeakReference weakReference2 = sm;
                    if (weakReference2 != null) {
                        weakReference2.clear();
                    }
                    sm = null;
                    if (drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
                        tm = null;
                        bitmap = null;
                    } else {
                        sm = new WeakReference(drawable);
                        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
                        bitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
                        drawable.setBounds(0, 0, intrinsicWidth, 24);
                        ColorFilter colorFilter = drawable.getColorFilter();
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.3f);
                        bm.p2(colorMatrix, 0.94f);
                        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        drawable.draw(new Canvas(bitmap));
                        drawable.setColorFilter(colorFilter);
                        Utilities.blurBitmap(bitmap, 3);
                        tm = bitmap;
                    }
                } else {
                    bitmap = tm;
                }
                wh8Var = null;
            } else {
                bitmap = null;
                wh8Var = null;
            }
            ujaVar.g(1, bitmap, wh8Var);
            ujaVar.g(2, bitmap, wh8Var);
            A1(-1, S3);
            A1(-1, B3);
            A1(-1, C3);
            A1(-1, D3);
            A1(-1, E3);
            m2.setColor(-1);
            n2.setColor(-1);
            o2.setColor(-1);
            m2.linkColor = -1;
            p2.setColor(-1);
            K2.setColor(-1);
            A1(-1, w4);
            A1(-1, k4);
            A1(-1, l4);
            A1(-1, o4);
            A1(-1, r4);
            A1(-1, s4);
            A1(-1, u4);
            A1(-1, t4);
            A1(-1, p4);
        }
        ujaVar.i(1).c.a(valueAt);
        ujaVar.i(2).c.a(valueAt2);
        if (ujaVar.a[0].g == null || !(dm.indexOfKey(i13) < 0 || (drawable instanceof cp7) || (drawable instanceof BitmapDrawable))) {
            ujaVar.f(1, null, xw7.d4);
            ujaVar.f(2, null, xw7.d4);
            return;
        }
        ColorMatrix colorMatrix2 = new ColorMatrix();
        if (drawable instanceof cp7) {
            if (((cp7) drawable).s >= 0.0f) {
                colorMatrix2.setSaturation(1.6f);
                bm.p2(colorMatrix2, I.o() ? 0.97f : 0.92f);
                bm.h(colorMatrix2, I.o() ? 0.12f : -0.06f);
            } else {
                colorMatrix2.setSaturation(1.1f);
                bm.p2(colorMatrix2, I.o() ? 0.4f : 0.8f);
                bm.h(colorMatrix2, I.o() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix2.setSaturation(1.6f);
            bm.p2(colorMatrix2, I.o() ? 0.9f : 0.84f);
            bm.h(colorMatrix2, I.o() ? -0.04f : 0.06f);
        }
        ujaVar.f(1, colorMatrix2, xw7.d4);
        ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
        bm.i(colorMatrix3, 0.26f);
        bm.p2(colorMatrix3, 0.92f);
        ujaVar.f(2, colorMatrix3, xw7.d4);
    }

    public static boolean i0(o0c o0cVar, n0c n0cVar, boolean z10) {
        boolean z11 = false;
        if (n0cVar == null || o0cVar == null || o0cVar.c0 == null) {
            return false;
        }
        int i10 = n0cVar.a;
        boolean z12 = i10 == o0cVar.Z;
        o0cVar.b0.remove(i10);
        o0cVar.c0.remove(n0cVar);
        TLRPC.TL_theme tL_theme = n0cVar.r;
        if (tL_theme != null) {
            o0cVar.d0.remove(tL_theme.id);
        }
        j0c j0cVar = n0cVar.y;
        if (j0cVar != null) {
            j0cVar.a();
        }
        if (z12) {
            o0cVar.u(((n0c) o0cVar.c0.get(0)).a);
        }
        if (z10) {
            x1(o0cVar, true, false, false, false, false);
            if (n0cVar.r != null) {
                pk7 u12 = pk7.u1(n0cVar.t);
                if (z12 && o0cVar == J) {
                    z11 = true;
                }
                u12.L4(o0cVar, n0cVar, z11, true);
            }
        }
        return z12;
    }

    public static boolean i1() {
        return !I.o();
    }

    public static void j(boolean z10, boolean z11) {
        if (i2 == null || g3 == null || z10) {
            return;
        }
        E2.setColor(v0(null, ud, false));
        D2.setColor(v0(null, td, false));
        K2.setColor(v0(null, yd, false));
        S1.setColor(v0(null, we, false));
        T1.setColor(v0(null, xc, false));
        U1.setColor(v0(null, xe, false));
        Z1.setColor(v0(null, qd, false));
        Paint paint = a2;
        int i10 = ja;
        paint.setColor(v0(null, i10, false));
        b2.setColor(v0(null, i10, false));
        TextPaint textPaint = m2;
        int i11 = Tc;
        textPaint.setColor(v0(null, i11, false));
        n2.setColor(v0(null, i11, false));
        o2.setColor(v0(null, i11, false));
        m2.linkColor = v0(null, Uc, false);
        p2.setColor(v0(null, i11, false));
        Z2.setColor(v0(null, A6, false));
        Paint paint2 = d2;
        int i12 = De;
        paint2.setColor(v0(null, i12, false));
        c2.setColor(v0(null, hd, false));
        B1(Vd, b3);
        eb7 eb7Var = g3;
        int i13 = la;
        B1(i13, eb7Var);
        eb7 eb7Var2 = h3;
        int i14 = Oc;
        B1(i14, eb7Var2);
        B1(i13, k3);
        B1(i14, l3);
        B1(ub, s3);
        B1(vb, t3);
        Drawable drawable = u3;
        int i15 = wb;
        B1(i15, drawable);
        Drawable drawable2 = v3;
        int i16 = xb;
        B1(i16, drawable2);
        B1(i15, w3);
        B1(i16, x3);
        Drawable drawable3 = z3;
        int i17 = dd;
        B1(i17, drawable3);
        B1(i17, A3);
        B1(i11, B3);
        B1(i11, C3);
        B1(i11, D3);
        B1(i11, E3);
        B1(i11, F3);
        Drawable drawable4 = k4;
        int i18 = Vc;
        B1(i18, drawable4);
        B1(i18, l4);
        B1(i18, o4);
        B1(i18, r4);
        B1(i18, s4);
        Drawable drawable5 = u4;
        int i19 = ad;
        B1(i19, drawable5);
        B1(i18, t4);
        B1(i18, p4);
        Drawable drawable6 = G3;
        int i20 = id;
        B1(i20, drawable6);
        Drawable drawable7 = H3;
        int i21 = jd;
        B1(i21, drawable7);
        Drawable drawable8 = I3;
        int i22 = Cb;
        B1(i22, drawable8);
        Drawable drawable9 = J3;
        int i23 = Db;
        B1(i23, drawable9);
        B1(i20, K3);
        B1(i21, L3);
        B1(i22, M3);
        B1(i23, N3);
        B1(i20, O3);
        B1(i21, P3);
        B1(i22, Q3);
        B1(i23, R3);
        Drawable drawable10 = T3;
        int i24 = kd;
        B1(i24, drawable10);
        B1(i11, S3);
        B1(i24, U3);
        B1(i24, V3);
        B1(ld, W3);
        B1(md, X3);
        B1(Eb, Y3);
        B1(Fb, Z3);
        B1(nd, a4);
        Drawable drawable11 = c4;
        int i25 = Gb;
        B1(i25, drawable11);
        Drawable drawable12 = b4;
        int i26 = od;
        B1(i26, drawable12);
        B1(rd, d4);
        B1(Zc, e4);
        B1(i19, f4);
        Drawable drawable13 = g4;
        int i27 = sf;
        B1(i27, drawable13);
        B1(i27, h4);
        B1(i27, i4);
        B1(i26, v4);
        B1(i18, w4);
        B1(i26, x4);
        Drawable drawable14 = y4;
        int i28 = nf;
        B1(i28, drawable14);
        B1(i28, z4);
        for (int i29 = 0; i29 < 2; i29++) {
            B1(i26, A4[i29]);
            B1(pd, B4[i29]);
            B1(i25, C4[i29]);
            B1(Hb, D4[i29]);
        }
        B1(tb, I4);
        Drawable drawable15 = J4;
        int i30 = l7;
        B1(i30, drawable15);
        B1(ka, K4);
        B1(i30, P4);
        Drawable drawable16 = Q4;
        int i31 = mj;
        B1(i31, drawable16);
        B1(i30, R4);
        B1(i31, S4);
        int i32 = 0;
        while (true) {
            wdb[] wdbVarArr = o3;
            if (i32 >= wdbVarArr.length) {
                break;
            }
            B1(j9, wdbVarArr[i32]);
            i32++;
        }
        for (int i33 = 0; i33 < 5; i33++) {
            Drawable[][] drawableArr = O4;
            z1(drawableArr[i33][0], v0(null, Te, false), false);
            z1(drawableArr[i33][0], v0(null, fd, false), true);
            z1(drawableArr[i33][1], v0(null, Ue, false), false);
            z1(drawableArr[i33][1], v0(null, gd, false), true);
        }
        Drawable[] drawableArr2 = N4;
        z1(drawableArr2[0], v0(null, cf, false), false);
        z1(drawableArr2[0], v0(null, df, false), true);
        z1(drawableArr2[1], v0(null, Bc, false), false);
        z1(drawableArr2[1], v0(null, Cc, false), true);
        Drawable[] drawableArr3 = M4;
        A1(v0(null, bf, false), drawableArr3[0]);
        A1(v0(null, Ac, false), drawableArr3[1]);
        Drawable[] drawableArr4 = G4;
        A1(v0(null, vd, false), drawableArr4[0]);
        A1(v0(null, Ib, false), drawableArr4[1]);
        Drawable[] drawableArr5 = H4;
        A1(v0(null, i20, false), drawableArr5[0]);
        A1(v0(null, i22, false), drawableArr5[1]);
        B1(Ee, c3);
        B1(i12, d3);
        int v02 = v0(null, kc, false) == -1 ? v0(null, lb, false) : -1;
        A1(v02, E4[1]);
        A1(v02, F4[1]);
        A1(v0(null, X9, false), L4);
        if (z11 || b) {
            if (!hqa.B0 || b) {
                return;
            }
            h();
        } else {
            h();
            g(b0);
        }
    }

    public static o0c j0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            o0c o0cVar = new o0c();
            o0cVar.a = str;
            o0cVar.G = tL_theme;
            o0cVar.b = file.getAbsolutePath();
            o0cVar.F = znc.t0;
            String[] strArr = new String[1];
            D(S0(new File(o0cVar.b), null, strArr), o0cVar);
            if (TextUtils.isEmpty(strArr[0])) {
                e0 = null;
                return o0cVar;
            }
            String str2 = strArr[0];
            o0cVar.c = o9d.d(str2).getAbsolutePath();
            try {
                Uri parse = Uri.parse(str2);
                o0cVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            o0cVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            o0cVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            o0cVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && bm.U1(queryParameter3.charAt(6))) {
                                o0cVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && bm.U1(queryParameter3.charAt(13))) {
                                o0cVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && bm.U1(queryParameter3.charAt(20))) {
                                o0cVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            o0cVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        o0cVar.E = Utilities.z(queryParameter2).intValue();
                    }
                    if (o0cVar.E == 0) {
                        o0cVar.E = 50;
                    }
                }
            } catch (Throwable th2) {
                zf4.g(th2, true);
            }
            return o0cVar;
        } catch (Exception e10) {
            zf4.g(e10, true);
            return null;
        }
    }

    public static boolean j1(n0c n0cVar) {
        o0c o0cVar = n0cVar.b;
        if (o0cVar == null) {
            return false;
        }
        if (o0cVar.k().equals("Blue") && n0cVar.a == 99) {
            return true;
        }
        if (n0cVar.b.k().equals("Day") && n0cVar.a == 9) {
            return true;
        }
        return (n0cVar.b.k().equals("Night") || n0cVar.b.k().equals("Dark Blue")) && n0cVar.a == 0;
    }

    public static void k() {
        Paint paint = h0;
        if (paint == null) {
            return;
        }
        paint.setColor(v0(null, X6, false));
        j0.setColor(v0(null, E6, false));
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = o0;
            int length = drawableArr.length;
            int i11 = D7;
            if (i10 >= length) {
                cd9 cd9Var = s1;
                cd9Var.a0 = true;
                int i12 = G7;
                cd9Var.M(v0(null, i12, true), "Arrow1");
                s1.M(v0(null, i12, true), "Arrow2");
                s1.M(v0(null, i11, true), "Box2");
                s1.M(v0(null, i11, true), "Box1");
                s1.j();
                A1 = false;
                s1.F(true);
                cd9 cd9Var2 = v1;
                cd9Var2.a0 = true;
                int i13 = Y8;
                cd9Var2.M(v0(null, i13, true), "Arrow");
                v1.M(v0(null, i13, true), "Line");
                v1.j();
                cd9 cd9Var3 = w1;
                cd9Var3.a0 = true;
                cd9Var3.M(v0(null, i13, true), "Arrow");
                w1.M(v0(null, i13, true), "Line");
                w1.j();
                cd9 cd9Var4 = x1;
                cd9Var4.a0 = true;
                int i14 = W8;
                cd9Var4.M(v0(null, i14, true), "Line 1");
                x1.M(v0(null, i14, true), "Line 2");
                x1.M(v0(null, i14, true), "Line 3");
                x1.M(v0(null, i13, true), "Cup Red");
                x1.M(v0(null, i13, true), "Box");
                x1.j();
                z1 = false;
                cd9 cd9Var5 = t1;
                cd9Var5.a0 = true;
                cd9Var5.M(v0(null, i14, true), "Arrow");
                t1.M(v0(null, i13, true), "Box2");
                t1.M(v0(null, i13, true), "Box1");
                t1.j();
                y1 = false;
                cd9 cd9Var6 = u1;
                cd9Var6.a0 = true;
                cd9Var6.M(v0(null, i13, true), "Arrow1");
                u1.M(v0(null, X8, true), "Arrow2");
                u1.M(v0(null, i13, true), "Box2");
                u1.M(v0(null, i13, true), "Box1");
                u1.j();
                int v02 = v0(null, A6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                p3 = new PorterDuffColorFilter(v02, mode);
                q3 = new PorterDuffColorFilter(v0(null, Qc, false), mode);
                pv8.d().b();
                return;
            }
            B1(i11, drawableArr[i10]);
            i10++;
        }
    }

    public static Paint k0(int i10) {
        Paint paint = xm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static void k1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (zArr[i10]) {
            return;
        }
        if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && znc.h(i10).o()) {
            zArr[i10] = true;
            TLMethod_account_getThemes tLMethod_account_getThemes = new TLMethod_account_getThemes();
            tLMethod_account_getThemes.format = "android";
            if (!uz6.e0(i10).B0.isEmpty()) {
                tLMethod_account_getThemes.hash = E[i10];
            }
            if (l21.a) {
                Log.i("theme", "loading remote themes, hash " + tLMethod_account_getThemes.hash);
            }
            ConnectionsManager.getInstance(i10).sendRequest(tLMethod_account_getThemes, new jx0(i10, (byte) 6));
        }
    }

    public static void l(boolean z10) {
        o0c o0cVar;
        if (M == null) {
            if (z10) {
                o0c o0cVar2 = I;
                o0c o0cVar3 = J;
                if (o0cVar2 != o0cVar3) {
                    if (o0cVar2 == null || !(o0cVar3 == null || o0cVar2.o() == J.o())) {
                        R = true;
                        i = SystemClock.elapsedRealtime();
                        Q = true;
                        J1(J, true, -1, null);
                        Q = false;
                        return;
                    }
                    return;
                }
                return;
            }
            o0c o0cVar4 = K;
            if (o0cVar4 != null && o0cVar4.o() && o != 0 && (o0cVar = L) != null) {
                o0cVar4 = o0cVar;
            }
            o0c o0cVar5 = I;
            if (o0cVar5 != o0cVar4) {
                if (o0cVar5 == null || !(o0cVar4 == null || o0cVar5.o() == o0cVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    J1(o0cVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static Bitmap l0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        mp5 c10 = mp5.c(str);
        i9d d10 = w9d.d(str);
        if (d10 == null && document != null) {
            uf4.I(znc.t0);
            File M10 = uf4.M(document, null, true, true);
            if (M10.exists()) {
                d10 = w9d.e(c10, new ekb(M10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = znc.t0;
        yzb yzbVar = new yzb(z10, str, (byte) 0);
        xr3 xr3Var = u9d.e;
        bm.g3(new h6c(i10, (Object) str, (Object) yzbVar, (byte) 9));
        return null;
    }

    public static Bitmap l1(FileInputStream fileInputStream, int i10) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            long j10 = i10;
            fileInputStream.getChannel().position(j10);
            BitmapFactory.decodeStream(fileInputStream, null, options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                try {
                    fileInputStream.close();
                } catch (Exception unused) {
                }
                return null;
            }
            Point point = bm.q;
            long j11 = (point.x << 1) * point.y;
            int i11 = 1;
            while ((options.outWidth / i11) * (options.outHeight / i11) > j11) {
                i11 <<= 1;
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i11;
            fileInputStream.getChannel().position(j10);
            return BitmapFactory.decodeStream(fileInputStream, null, options);
        } catch (Throwable th2) {
            try {
                zf4.g(th2, true);
                try {
                    fileInputStream.close();
                } catch (Exception unused2) {
                }
                return null;
            } finally {
                try {
                    fileInputStream.close();
                } catch (Exception unused3) {
                }
            }
        }
    }

    public static void m(Paint paint) {
        paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33f), a);
    }

    public static ColorFilter m0(k0c k0cVar) {
        return k0cVar != null ? k0cVar.b() : p3;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1(boolean z10) {
        String str;
        TLRPC.Document document;
        boolean z11;
        float f10;
        float f11;
        TLRPC.WallPaper wallPaper;
        if (b0 != null) {
            return;
        }
        o0c o0cVar = I;
        boolean z12 = o0cVar.T && o0cVar.Z == n;
        n0c i10 = o0cVar.i(false);
        TLRPC.Document document2 = null;
        if (i10 != null) {
            String str2 = i10.o;
            boolean z13 = i10.q;
            TLRPC.TL_theme tL_theme = i10.r;
            TLRPC.ThemeSettings themeSettings = (tL_theme == null || tL_theme.settings.size() <= 0) ? null : i10.r.settings.get(0);
            if (i10.r != null && themeSettings != null && (wallPaper = themeSettings.wallpaper) != null) {
                document2 = wallPaper.document;
            }
            document = document2;
            z11 = z13;
            str = str2;
        } else {
            str = null;
            document = null;
            z11 = false;
        }
        o0c o0cVar2 = I;
        j0c j0cVar = o0cVar2.j0;
        if (j0cVar != null) {
            f11 = j0cVar.k;
        } else {
            if (i10 == null) {
                f10 = o0cVar2.E;
                int i11 = (int) f10;
                if (!z10) {
                    wr3 wr3Var = Utilities.i;
                    uy6 uy6Var = new uy6(j0cVar, str, i11, z11, document, z12);
                    d = uy6Var;
                    wr3Var.b(uy6Var);
                    return;
                }
                Drawable n12 = n1(j0cVar, str, i11, z11, document, z12);
                M();
                if (!b) {
                    i(n12);
                    g(n12);
                }
                xw7.e().k(xw7.H4, new Object[0]);
                return;
            }
            f11 = i10.p;
        }
        f10 = f11 * 100.0f;
        int i112 = (int) f10;
        if (!z10) {
        }
    }

    public static void n() {
        if (y0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = j9;
            int i12 = a9;
            int i13 = T8;
            int i14 = R8;
            if (i10 >= 2) {
                A0.setColor(v0(null, i14, false));
                B0.setColor(v0(null, i13, false));
                TextPaint textPaint = D0;
                int v02 = v0(null, g9, false);
                textPaint.linkColor = v02;
                textPaint.setColor(v02);
                r0.setColor(v0(null, n9, false));
                s0.setColor(v0(null, m9, false));
                F0.setColor(v0(null, k9, false));
                G0.setColor(v0(null, l9, false));
                TextPaint textPaint2 = H0;
                int i15 = Rl;
                textPaint2.setColor(v0(null, i15, false));
                TextPaint textPaint3 = I0;
                int i16 = Q8;
                textPaint3.setColor(v0(null, i16, false));
                J0.setColor(v0(null, i16, false));
                TextPaint textPaint4 = K0;
                int i17 = Z8;
                textPaint4.setColor(v0(null, i17, false));
                L0.setColor(v0(null, i17, false));
                Paint paint = t0;
                int i18 = O8;
                paint.setColor(v0(null, i18, false));
                Paint paint2 = v0;
                int i19 = P8;
                paint2.setColor(v0(null, i19, false));
                w0.setColor(v0(null, i11, false));
                u0.setColor(v0(null, r9, false));
                M0.setColor(v0(null, j6, false));
                N0.setColor(v0(null, u6, false));
                B1(U8, X0);
                Drawable drawable = Y0;
                int i20 = V8;
                B1(i20, drawable);
                B1(o9, Q0);
                B1(A6, P0);
                Drawable drawable2 = S0;
                int i21 = p9;
                B1(i21, drawable2);
                B1(i21, T0);
                B1(q9, U0);
                B1(s9, V0);
                B1(i20, h1);
                B1(i20, i1);
                B1(i15, j1);
                B1(i20, W0);
                Drawable drawable3 = Z0;
                int i22 = v9;
                B1(i22, drawable3);
                B1(i22, a1);
                B1(i22, b1);
                B1(i18, k1);
                B1(T5, l1);
                B1(ik, m1);
                B1(i19, n1);
                B1(i19, o1);
                B1(i19, p1);
                B1(i12, r1);
                B1(t9, c1);
                B1(u9, g1);
                B1(u8, q1);
                s4a s4aVar = d1;
                int i23 = d9;
                B1(i23, s4aVar);
                B1(i23, e1);
                B1(i23, f1);
                return;
            }
            y0[i10].setColor(v0(null, i14, false));
            z0[i10].setColor(v0(null, i13, false));
            TextPaint textPaint5 = C0[i10];
            int v03 = v0(null, i12, false);
            textPaint5.linkColor = v03;
            textPaint5.setColor(v03);
            E0[i10].setColor(v0(null, i11, false));
            i10++;
        }
    }

    public static x50 n0(fc7 fc7Var) {
        HashMap hashMap = Y4;
        if (hashMap == null || fc7Var == null) {
            return null;
        }
        return (x50) hashMap.get(fc7Var);
    }

    public static Drawable n1(j0c j0cVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        ko2 F10 = F(I, j0cVar, dm, str, e0, d0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) F10.d;
        f0 = bool != null ? bool.booleanValue() : f0;
        Boolean bool2 = (Boolean) F10.e;
        g0 = bool2 != null ? bool2.booleanValue() : g0;
        Boolean bool3 = (Boolean) F10.f;
        V = bool3 != null ? bool3.booleanValue() : V;
        Drawable drawable = (Drawable) F10.b;
        b0 = drawable != null ? drawable : b0;
        int[] q10 = bm.q(drawable);
        int i11 = q10[0];
        Z = i11;
        W = i11;
        int i12 = q10[1];
        a0 = i12;
        Y = i12;
        h();
        return drawable;
    }

    public static void o() {
        o0c o0cVar;
        o0c o0cVar2 = M;
        if (o0cVar2 == null) {
            return;
        }
        O = false;
        if (R && (o0cVar = J) != null) {
            q(o0cVar, true, true);
        } else if (!P) {
            q(o0cVar2, true, false);
        }
        P = false;
        M = null;
        B(false);
    }

    public static File o0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            zf4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                try {
                    Typeface typeface = bm.a;
                    bm.D(open2, new FileOutputStream(file));
                    open2.close();
                } finally {
                }
            } catch (Exception e11) {
                zf4.g(e11, true);
            }
        }
        return file;
    }

    public static void o1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            um[i12] = (i10 << 16) | i11;
        }
    }

    public static void p() {
        if (O1 == null) {
            return;
        }
        N1.setColor(v0(null, A6, false));
        N1.linkColor = v0(null, D6, false);
        B1(ii, O1);
        B1(ji, P1);
    }

    public static String p0(TLRPC.ThemeSettings themeSettings) {
        if (themeSettings == null) {
            return null;
        }
        TLRPC.BaseTheme baseTheme = themeSettings.base_theme;
        if (baseTheme instanceof TLRPC.TL_baseThemeClassic) {
            return "Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeDay) {
            return "Day";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeTinted) {
            return "Dark Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeArctic) {
            return "Arctic Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeNight) {
            return "Night";
        }
        return null;
    }

    public static int p1(float f10, int i10) {
        return f10 == 1.0f ? i10 : fp2.p(i10, t7f.b((int) (Color.alpha(i10) * f10), 0, xw7.d4));
    }

    public static void q(o0c o0cVar, boolean z10, boolean z11) {
        SparseIntArray S02;
        String[] split;
        if (o0cVar != null) {
            om++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (o0cVar.b == null && o0cVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = pk7.e1().edit();
                        edit.remove("theme");
                        edit.commit();
                    }
                    cm.clear();
                    d0 = 0;
                    e0 = null;
                    b0 = null;
                    c0 = null;
                } else {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit2 = pk7.e1().edit();
                        edit2.putString("theme", o0cVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = o0cVar.d;
                    if (str != null) {
                        S02 = S0(null, str, null);
                        cm = S02;
                    } else {
                        S02 = S0(new File(o0cVar.b), null, strArr);
                        cm = S02;
                    }
                    d0 = S02.get(a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (o0cVar.c != null) {
                                new File(o0cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        o0cVar.c = null;
                        e0 = null;
                    } else {
                        String str2 = strArr[0];
                        e0 = str2;
                        String absolutePath = o9d.d(str2).getAbsolutePath();
                        try {
                            String str3 = o0cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(o0cVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        o0cVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(e0);
                            o0cVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i10 = 0; i10 < split.length; i10++) {
                                    if ("blur".equals(split[i10])) {
                                        o0cVar.h = true;
                                    } else if ("motion".equals(split[i10])) {
                                        o0cVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            o0cVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    o0cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && bm.U1(queryParameter2.charAt(6))) {
                                        o0cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && bm.U1(queryParameter2.charAt(13))) {
                                        o0cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && bm.U1(queryParameter2.charAt(20))) {
                                        o0cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    o0cVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            zf4.g(th2, true);
                        }
                    }
                }
                if (!z11 && M == null) {
                    K = o0cVar;
                    if (I == J) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        bm.h3(new ft6((byte) 3), 2100L);
                    }
                }
                I = o0cVar;
                r1(false, false);
            } catch (Exception e10) {
                zf4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                pk7.u1(o0cVar.F).L4(o0cVar, o0cVar.i(false), z11, false);
            }
        }
    }

    public static Drawable q0() {
        Drawable r02 = r0();
        if (r02 != null || d == null) {
            return r02;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Utilities.i.b(new oq3(countDownLatch, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Exception e10) {
            zf4.g(e10, true);
        }
        return r0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int q1() {
        b0c b0cVar;
        int i10;
        int i11;
        int i12 = o;
        if (i12 == 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i13 = calendar.get(12) + (calendar.get(11) * 60);
            if (p) {
                int i14 = calendar.get(5);
                if (u != i14) {
                    double d10 = x;
                    if (d10 != 10000.0d) {
                        double d11 = y;
                        if (d11 != 10000.0d) {
                            int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(d10, d11);
                            v = calculateSunriseSunset[0];
                            t = calculateSunriseSunset[1];
                            u = i14;
                            u1();
                        }
                    }
                }
                i10 = t;
                i11 = v;
            } else {
                i10 = r;
                i11 = s;
            }
            return (i10 >= i11 ? (i10 > i13 || i13 > 1440) && (i13 < 0 || i13 > i11) : i10 > i13 || i13 > i11) ? 1 : 2;
        }
        if (i12 == 2) {
            Sensor sensor = f;
            if (sensor == null) {
                SensorManager sensorManager = (SensorManager) a.b.getSystemService("sensor");
                e = sensorManager;
                sensor = sensorManager.getDefaultSensor(5);
                f = sensor;
            }
            if (!g && sensor != null && (b0cVar = qm) != null) {
                e.registerListener(b0cVar, sensor, 500000);
                g = true;
                if (l21.a) {
                    zf4.b("light sensor registered");
                }
            }
            if (h <= q) {
                if (!k) {
                }
            } else if (!j) {
            }
            return 0;
        }
        if (i12 == 3) {
            int i15 = a.b.getResources().getConfiguration().uiMode & 48;
            if (i15 != 0 && i15 != 16) {
                if (i15 != 32) {
                    return 0;
                }
            }
        }
        if (i12 == 0) {
        }
    }

    public static o0c r(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                xw7.e().k(xw7.C4, new Object[0]);
                o0c o0cVar = new o0c();
                o0cVar.a = str;
                o0cVar.G = tL_theme;
                o0cVar.b = file.getAbsolutePath();
                o0cVar.F = znc.t0;
                M = B0();
                O = true;
                P = false;
                q(o0cVar, false, false);
                return o0cVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!bm.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            o0c o0cVar2 = (o0c) hashMap.get(str2);
            if (o0cVar2 == null) {
                o0cVar2 = new o0c();
                o0cVar2.a = str;
                o0cVar2.F = znc.t0;
                ArrayList arrayList = F;
                arrayList.add(o0cVar2);
                G.add(o0cVar2);
                Collections.sort(arrayList, new jla((byte) 12));
            } else {
                hashMap.remove(str2);
            }
            o0cVar2.G = tL_theme;
            o0cVar2.b = file2.getAbsolutePath();
            hashMap.put(o0cVar2.k(), o0cVar2);
            w1(true, false);
            q(o0cVar2, true, false);
            return o0cVar2;
        } catch (Exception e10) {
            zf4.g(e10, true);
            return null;
        }
    }

    public static Drawable r0() {
        Drawable drawable = c0;
        return drawable != null ? drawable : b0;
    }

    public static void r1(boolean z10, boolean z11) {
        SparseIntArray clone = cm.clone();
        n0c i10 = I.i(false);
        boolean d10 = i10 != null ? i10.d(cm, clone) : true;
        f(cm, clone, I.o());
        e(cm, clone, I.o());
        fm = d10;
        dm = clone;
        if (!z11) {
            s1(!(LaunchActivity.R() instanceof zv1));
        }
        k();
        n();
        p();
        j(false, z10);
        bm.g3(new gp3((byte) 5, !O));
    }

    public static int s(int i10, int i11) {
        float alpha = Color.alpha(i11) / 255.0f;
        float alpha2 = Color.alpha(i10) / 255.0f;
        float f10 = 1.0f - alpha;
        float f11 = (alpha2 * f10) + alpha;
        if (f11 == 0.0f) {
            return 0;
        }
        return Color.argb((int) (255.0f * f11), (int) ((((Color.red(i10) * alpha2) * f10) + (Color.red(i11) * alpha)) / f11), (int) ((((Color.green(i10) * alpha2) * f10) + (Color.green(i11) * alpha)) / f11), (int) ((((Color.blue(i10) * alpha2) * f10) + (Color.blue(i11) * alpha)) / f11));
    }

    public static wdb s0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        wdb[] wdbVarArr = o3;
        wdb wdbVar = wdbVarArr[i10];
        if (wdbVar != null) {
            return wdbVar;
        }
        if (i10 == 0) {
            wdbVarArr[0] = new wkc(true);
        } else if (i10 == 1) {
            wdbVarArr[1] = new rj2(true);
        } else if (i10 == 2) {
            wdbVarArr[2] = new dja(true);
        } else if (i10 == 3) {
            wdbVarArr[3] = new cr8(null, true);
        } else if (i10 == 4) {
            wdbVarArr[4] = new yx9(true);
        } else if (i10 == 5) {
            wdbVarArr[5] = new rj2();
        }
        wdb wdbVar2 = wdbVarArr[i10];
        wdbVar2.d();
        wdbVar2.b(v0(null, j9, false));
        return wdbVar2;
    }

    public static void s1(boolean z10) {
        Drawable drawable = b0;
        if (drawable instanceof cp7) {
            S = ((cp7) drawable).g;
        } else {
            S = 0;
        }
        b0 = null;
        c0 = null;
        m1(z10);
    }

    public static int t(int i10, boolean z10, boolean z11) {
        if (z10) {
            return p1(z11 ? 0.22f : 0.12f, -1);
        }
        int i11 = z11 ? -3813931 : -1972501;
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        return O02[1] > 0.02f ? b(i11, i10) : i11;
    }

    public static int t0(int i10) {
        return v0(null, i10, false);
    }

    public static void t1(boolean z10) {
        if (!z10) {
            I.v(null);
        } else {
            P = false;
            s1(true);
        }
    }

    public static int u(boolean z10, boolean z11, boolean z12, int i10) {
        if (z10) {
            return p1(z12 ? 0.62f : 0.18f, -1);
        }
        int i11 = z12 ? -6380376 : -2565928;
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        return (!z11 || O02[1] <= 0.02f) ? i11 : b(i11, i10);
    }

    public static int u0(int i10, k0c k0cVar) {
        Integer x02;
        return k0cVar != null ? (!k0cVar.e() || (x02 = x0(i10, k0cVar)) == null) ? k0cVar.h(i10) : x02.intValue() : v0(null, i10, false);
    }

    public static void u1() {
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("selectedAutoNightType", o);
        edit.putBoolean("autoNightScheduleByLocation", p);
        edit.putFloat("autoNightBrighnessThreshold", q);
        edit.putInt("autoNightDayStartTime", r);
        edit.putInt("autoNightDayEndTime", s);
        edit.putInt("autoNightSunriseTime", v);
        edit.putString("autoNightCityName", w);
        edit.putInt("autoNightSunsetTime", t);
        edit.putLong("autoNightLocationLatitude3", Double.doubleToRawLongBits(x));
        edit.putLong("autoNightLocationLongitude3", Double.doubleToRawLongBits(y));
        edit.putInt("autoNightLastSunCheckDay", u);
        o0c o0cVar = J;
        if (o0cVar != null) {
            edit.putString("nighttheme", o0cVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int v(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return p1(0.07f, -1);
        }
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        if (z10) {
            O02[2] = Math.min(1.0f, O02[2] + 0.07f);
            if (z11) {
                O02[1] = Math.min(1.0f, O02[1] + 0.02f);
            }
        } else {
            O02[2] = Math.max(0.0f, O02[2] - (z11 ? 0.06f : 0.03f));
            if (z11) {
                float f10 = O02[1];
                if (f10 > 0.02f) {
                    O02[1] = Math.min(1.0f, f10 + 0.02f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static int v0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer x02;
        return (!hqa.B0 || (x02 = x0(i10, null)) == null) ? (z10 || (sparseIntArray = em) == null || (indexOfKey = sparseIntArray.indexOfKey(i10)) < 0) ? w0(dm, i10, zArr) : em.valueAt(indexOfKey) : x02.intValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|1|(1:3)(1:148)|(1:5)(1:147)|(1:8)|9|(1:146)(1:13)|(1:15)(1:145)|16|(2:(1:19)(1:33)|(4:22|(2:24|(1:26))|(1:32)(1:30)|31))|34|(12:36|(2:37|(3:39|(2:42|43)|44)(0))|54|55|56|(1:62)|63|(2:65|(1:69))(2:92|(3:94|(1:96)|(1:99)))|(6:71|(1:73)|74|(1:76)|(1:78)|79)|81|82|(2:84|85)(1:87))(2:128|(4:131|(2:134|135)|136|129))|53|54|55|56|(3:58|60|62)|63|(0)(0)|(0)|81|82|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x019b, code lost:
    
        r7 = r3;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01dc, code lost:
    
        zf4.g(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01df, code lost:
    
        if (r7 != null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e1, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01e5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01f8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01f9, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01fa, code lost:
    
        if (r7 == null) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01fc, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:?, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0200, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0201, code lost:
    
        zf4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0205, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:?, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01d1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0198, code lost:
    
        r1 = r0;
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01da, code lost:
    
        r4 = true;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01d5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01d6, code lost:
    
        r1 = r0;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cc, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01cd, code lost:
    
        zf4.g(r0, r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010c A[Catch: all -> 0x01d1, Exception -> 0x01d3, TryCatch #8 {Exception -> 0x01d3, all -> 0x01d1, blocks: (B:56:0x00e6, B:58:0x00ec, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x010c, B:67:0x0129, B:69:0x012d, B:71:0x016b, B:73:0x0177, B:74:0x019e, B:76:0x01a4, B:78:0x01a8, B:79:0x01b1, B:92:0x013d, B:94:0x0141, B:96:0x014a, B:99:0x0167), top: B:55:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016b A[Catch: all -> 0x01d1, Exception -> 0x01d3, TryCatch #8 {Exception -> 0x01d3, all -> 0x01d1, blocks: (B:56:0x00e6, B:58:0x00ec, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x010c, B:67:0x0129, B:69:0x012d, B:71:0x016b, B:73:0x0177, B:74:0x019e, B:76:0x01a4, B:78:0x01a8, B:79:0x01b1, B:92:0x013d, B:94:0x0141, B:96:0x014a, B:99:0x0167), top: B:55:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013d A[Catch: all -> 0x01d1, Exception -> 0x01d3, TryCatch #8 {Exception -> 0x01d3, all -> 0x01d1, blocks: (B:56:0x00e6, B:58:0x00ec, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x010c, B:67:0x0129, B:69:0x012d, B:71:0x016b, B:73:0x0177, B:74:0x019e, B:76:0x01a4, B:78:0x01a8, B:79:0x01b1, B:92:0x013d, B:94:0x0141, B:96:0x014a, B:99:0x0167), top: B:55:0x00e6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v1(o0c o0cVar, boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        int i12;
        int i13;
        j0c j0cVar = o0cVar.j0;
        String a12 = j0cVar != null ? a1(j0cVar) : e0;
        Drawable drawable = z11 ? b0 : c0;
        if (z11 && drawable != null) {
            c0 = b0;
        }
        n0c i14 = I.i(false);
        boolean z13 = I.T && i14.a == n;
        SparseIntArray sparseIntArray = z13 ? null : dm;
        StringBuilder sb2 = new StringBuilder();
        if (!z13) {
            if (i14 != null) {
                i10 = i14.e;
                i11 = i14.f;
                i12 = i14.g;
                i13 = i14.h;
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = 0;
            }
            if (i10 != 0 && i11 != 0) {
                sparseIntArray.put(lb, i10);
                sparseIntArray.put(ob, i11);
                if (i12 != 0) {
                    sparseIntArray.put(pb, i12);
                    if (i13 != 0) {
                        sparseIntArray.put(qb, i13);
                    }
                }
                sparseIntArray.put(Lc, (i14 == null || !i14.i) ? 0 : 1);
            }
        }
        int i15 = Be;
        int i16 = Ae;
        int i17 = ze;
        int i18 = ye;
        if (z13) {
            int i19 = 0;
            while (true) {
                int[] iArr = Zl;
                if (i19 < iArr.length) {
                    int i20 = iArr[i19];
                    if ((!(drawable instanceof BitmapDrawable) && a12 == null) || (i18 != i19 && i17 != i19 && i16 != i19 && i15 != i19)) {
                        sb2.append(xef.c(i19));
                        sb2.append("=");
                        sb2.append(i20);
                        sb2.append("\n");
                    }
                    i19++;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(o0cVar.b);
            if (sb2.length() == 0 && !(drawable instanceof BitmapDrawable) && TextUtils.isEmpty(a12)) {
                sb2.append(' ');
            }
            fileOutputStream.write(bm.k1(sb2.toString()));
            if (TextUtils.isEmpty(a12)) {
                fileOutputStream.write(bm.k1("WLS=" + a12 + "\n"));
                if (z11 && (drawable instanceof BitmapDrawable)) {
                    o9d.c(((BitmapDrawable) drawable).getBitmap(), Bitmap.CompressFormat.JPEG, o9d.d(a12));
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap != null) {
                    fileOutputStream.write(new byte[]{87, 80, 83, 10});
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                    fileOutputStream.write(new byte[]{10, 87, 80, 69, 10});
                }
                if (z10 && !z12) {
                    b0 = drawable;
                }
            }
            if (!z12) {
                HashMap hashMap = H;
                if (hashMap.get(o0cVar.k()) == null) {
                    ArrayList arrayList = F;
                    arrayList.add(o0cVar);
                    hashMap.put(o0cVar.k(), o0cVar);
                    G.add(o0cVar);
                    w1(true, false);
                    Collections.sort(arrayList, new jla((byte) 12));
                }
                I = o0cVar;
                if (o0cVar != J) {
                    K = o0cVar;
                }
                if (z13) {
                    cm.clear();
                    r1(false, false);
                }
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putString("theme", K.k());
                edit.apply();
            }
            fileOutputStream.close();
            if (z10) {
                pk7.u1(o0cVar.F).M4(o0cVar, o0cVar.i(false));
                return;
            }
            return;
        }
        for (int i21 = 0; i21 < sparseIntArray.size(); i21++) {
            int keyAt = sparseIntArray.keyAt(i21);
            int valueAt = sparseIntArray.valueAt(i21);
            if ((!(drawable instanceof BitmapDrawable) && a12 == null) || (i18 != keyAt && i17 != keyAt && i16 != keyAt && i15 != keyAt)) {
                sb2.append(xef.c(keyAt));
                sb2.append("=");
                sb2.append(valueAt);
                sb2.append("\n");
            }
        }
        FileOutputStream fileOutputStream2 = new FileOutputStream(o0cVar.b);
        if (sb2.length() == 0) {
            sb2.append(' ');
        }
        fileOutputStream2.write(bm.k1(sb2.toString()));
        if (TextUtils.isEmpty(a12)) {
        }
        if (!z12) {
        }
        fileOutputStream2.close();
        if (z10) {
        }
    }

    public static int w(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return p1(0.14f, -1);
        }
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        if (z10) {
            O02[2] = Math.min(1.0f, O02[2] + 0.14f);
            if (z11) {
                O02[1] = Math.min(1.0f, O02[1] + 0.03f);
            }
        } else {
            O02[2] = Math.max(0.0f, O02[2] - (z11 ? 0.14f : 0.12f));
            if (z11) {
                float f10 = O02[1];
                if (f10 > 0.02f) {
                    O02[1] = Math.min(1.0f, f10 + 0.04f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
    
        if (r2.i == r0.i) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bc, code lost:
    
        if (r2.i == r0.i) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00f1, code lost:
    
        if (r2.c == r0.c) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int w0(SparseIntArray sparseIntArray, int i10, boolean[] zArr) {
        int indexOfKey;
        if (X.e() && (Tc == i10 || Uc == i10 || Vc == i10 || Gd == i10 || Id == i10 || Md == i10)) {
            return -1;
        }
        o0c o0cVar = I;
        o0c o0cVar2 = L;
        int i11 = Xc;
        int i12 = Wc;
        if (o0cVar == o0cVar2) {
            int i13 = kb;
            byte b10 = n;
            if (i10 < i13 || i10 >= rb) {
                if (i10 < sb || i10 >= Ec) {
                    if (ye != i10 && ze != i10 && Ae != i10 && Be != i10 && o0cVar.T) {
                        if (o0cVar.Z != b10) {
                            n0c n0cVar = (n0c) o0cVar.b0.get(b10);
                            n0c n0cVar2 = (n0c) o0cVar.b0.get(o0cVar.Z);
                            if (n0cVar2 != null) {
                                if (n0cVar != null) {
                                }
                            }
                        }
                        return i10 == i12 ? W : i10 == i11 ? Y : D0(i10);
                    }
                } else if (o0cVar.T) {
                    if (o0cVar.Z != b10) {
                        n0c n0cVar3 = (n0c) o0cVar.b0.get(b10);
                        n0c n0cVar4 = (n0c) o0cVar.b0.get(o0cVar.Z);
                        if (n0cVar3 != null) {
                            if (n0cVar4 != null) {
                                if (n0cVar3.d == n0cVar4.d) {
                                    if (n0cVar3.e == n0cVar4.e) {
                                        if (n0cVar3.f == n0cVar4.f) {
                                            if (n0cVar3.g == n0cVar4.g) {
                                                if (n0cVar3.h == n0cVar4.h) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (i10 == i12) {
                    }
                }
            } else if (o0cVar.T) {
                if (o0cVar.Z != b10) {
                    n0c n0cVar5 = (n0c) o0cVar.b0.get(b10);
                    n0c n0cVar6 = (n0c) o0cVar.b0.get(o0cVar.Z);
                    if (n0cVar5 != null) {
                        if (n0cVar6 != null) {
                            if (n0cVar5.e == n0cVar6.e) {
                                if (n0cVar5.f == n0cVar6.f) {
                                    if (n0cVar5.g == n0cVar6.g) {
                                        if (n0cVar5.h == n0cVar6.h) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (i10 == i12) {
                }
            }
        }
        int indexOfKey2 = sparseIntArray.indexOfKey(i10);
        if (indexOfKey2 >= 0) {
            int valueAt = sparseIntArray.valueAt(indexOfKey2);
            return (X5 == i10 || U6 == i10 || m8 == i10 || G8 == i10) ? valueAt | (-16777216) : valueAt;
        }
        int i14 = am.get(i10, -1);
        if (i14 != -1 && (indexOfKey = sparseIntArray.indexOfKey(i14)) >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        if (zArr != null) {
            zArr[0] = true;
        }
        return i10 == i12 ? W : i10 == i11 ? Y : D0(i10);
    }

    public static void w1(boolean z10, boolean z11) {
        boolean z12;
        ArrayList arrayList;
        JSONObject jSONObject;
        int i10 = 0;
        SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
        if (z10) {
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            while (true) {
                ArrayList arrayList2 = G;
                if (i11 >= arrayList2.size()) {
                    break;
                }
                o0c o0cVar = (o0c) arrayList2.get(i11);
                o0cVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", o0cVar.a);
                    jSONObject.put("path", o0cVar.b);
                    jSONObject.put("account", o0cVar.F);
                    TLRPC.TL_theme tL_theme = o0cVar.G;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        o0cVar.G.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", o0cVar.H);
                } catch (Exception e10) {
                    zf4.g(e10, true);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONArray.put(jSONObject);
                }
                i11++;
            }
            edit.putString("themes2", jSONArray.toString());
        }
        int i12 = 0;
        while (i12 < 4) {
            StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
            Object obj = "";
            sb2.append(i12 != 0 ? Integer.valueOf(i12) : "");
            edit.putLong(sb2.toString(), E[i12]);
            StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
            if (i12 != 0) {
                obj = Integer.valueOf(i12);
            }
            sb3.append(obj);
            edit.putInt(sb3.toString(), D[i12]);
            i12++;
        }
        edit.putInt("lastLoadingCurrentThemeTime", B);
        edit.commit();
        if (z10) {
            while (i10 < 5) {
                o0c o0cVar2 = (o0c) H.get(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "Night" : "Day" : "Arctic Blue" : "Dark Blue" : "Blue");
                if (o0cVar2 == null || (arrayList = o0cVar2.c0) == null || arrayList.isEmpty()) {
                    z12 = z11;
                } else {
                    z12 = z11;
                    x1(o0cVar2, true, false, false, false, z12);
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static void x() {
        if (o != 2) {
            if (k) {
                k = false;
                bm.r(m);
            }
            if (j) {
                j = false;
                bm.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(qm, f);
                g = false;
                if (l21.a) {
                    zf4.b("light sensor unregistered");
                }
            }
        }
    }

    public static Integer x0(int i10, k0c k0cVar) {
        int i11;
        if (!g1(k0cVar) || i10 < 0 || i10 >= (i11 = Z4)) {
            return null;
        }
        if (um == null) {
            um = new int[i11];
            o1(2, Ga, dc, Yb, Cb, Db);
            o1(1, z6, Wd, Xd);
            o1(1, s6, Yd, Zd, id, jd);
            o1(1, c6, sd);
            o1(1, Ha, ub, vb, wb, xb, yb, zb);
            o1(1, Ja, Lb, Mb);
            o1(1, Ka, Nb, Ob, Pb, Qb);
            o1(1, Va, Gb, Hb, Ib, Jb, Kb, Kc, Sb, Tb, ec, qc, Ac, Eb, Fb, Ed, Rb, Zb, ac);
            o1(1, Wa, yc, zc, Bc, kc, nc);
            o1(1, Xa, Ab, Bb, Cc, bc, cc);
            o1(2, Ya, rc, sc, vc, wc, fc, gc);
            o1(2, Za, hc, jc, lc, mc, oc, pc, tc, uc, bl, kl);
            o1(2, ab, dl, fl);
            o1(1, Oa, de, ee);
            o1(1, Pa, le);
            o1(1, Qa, je, ke);
            o1(1, Ra, lk);
            o1(1, Sa, Dc);
            o1(1, za, xd, Cd, Id, Md);
        }
        int i12 = um[i10];
        if (i12 == 0) {
            return null;
        }
        int i13 = 65535 & i12;
        int i14 = i12 >> 16;
        return i14 != 2 ? i14 != 3 ? Integer.valueOf(u0(i13, k0cVar)) : Integer.valueOf(fp2.l(u0(i13, k0cVar), u0(oa, k0cVar))) : Integer.valueOf(fp2.l(u0(i13, k0cVar), y0(k0cVar)));
    }

    public static void x1(o0c o0cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = o0cVar.c0.size();
                int max = Math.max(0, size - o0cVar.X);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    n0c n0cVar = (n0c) o0cVar.c0.get(i10);
                    int i11 = n0cVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(n0cVar.c);
                        serializedData.writeInt32(n0cVar.d);
                        serializedData.writeInt32(n0cVar.e);
                        serializedData.writeInt32(n0cVar.f);
                        serializedData.writeInt32(n0cVar.g);
                        serializedData.writeInt32(n0cVar.h);
                        serializedData.writeBool(n0cVar.i);
                        serializedData.writeInt64(n0cVar.j);
                        serializedData.writeInt64(n0cVar.k);
                        serializedData.writeInt64(n0cVar.l);
                        serializedData.writeInt64(n0cVar.m);
                        serializedData.writeInt32(n0cVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(n0cVar.p);
                        serializedData.writeBool(n0cVar.q);
                        serializedData.writeString(n0cVar.o);
                        serializedData.writeBool(n0cVar.r != null);
                        if (n0cVar.r != null) {
                            serializedData.writeInt32(n0cVar.t);
                            n0cVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + o0cVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    xw7.e().k(xw7.y4, new Object[0]);
                }
                if (z13) {
                    pk7.u1(znc.t0).M4(o0cVar, o0cVar.i(false));
                }
            }
            edit.putInt("accent_current_" + o0cVar.d, o0cVar.Z);
            edit.commit();
        } else {
            if (o0cVar.a0 != -1) {
                if (z11) {
                    n0c n0cVar2 = (n0c) o0cVar.b0.get(o0cVar.Z);
                    o0cVar.b0.remove(n0cVar2.a);
                    o0cVar.c0.remove(n0cVar2);
                    TLRPC.TL_theme tL_theme = n0cVar2.r;
                    if (tL_theme != null) {
                        o0cVar.d0.remove(tL_theme.id);
                    }
                }
                o0cVar.Z = o0cVar.a0;
                n0c i12 = o0cVar.i(false);
                if (i12 != null) {
                    o0cVar.j0 = i12.y;
                } else {
                    o0cVar.j0 = null;
                }
            }
            if (I == o0cVar) {
                r1(false, false);
            }
        }
        o0cVar.a0 = -1;
    }

    public static int y(o0c o0cVar, int i10, int i11) {
        int i12;
        if (i10 == 0 || (i12 = o0cVar.Y) == 0 || i10 == i12 || (o0cVar.T && o0cVar.Z == n)) {
            return i11;
        }
        float[] O02 = O0(3);
        float[] O03 = O0(4);
        Color.colorToHSV(o0cVar.Y, O02);
        Color.colorToHSV(i10, O03);
        return A(O02, O03, i11, o0cVar.o(), i11);
    }

    public static int y0(k0c k0cVar) {
        return fp2.l(u0(Fa, k0cVar), u0(oa, k0cVar));
    }

    public static void y1(int i10, int i11, boolean z10) {
        int i12 = m8;
        int i13 = U6;
        int i14 = Be;
        int i15 = Ae;
        int i16 = ze;
        int i17 = ye;
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == X5 || i10 == i13 || i10 == i12 || i10 == G8) {
            i11 |= -16777216;
        }
        SparseIntArray sparseIntArray = dm;
        if (z10) {
            sparseIntArray.delete(i10);
        } else {
            sparseIntArray.put(i10, i11);
        }
        if (i10 == sd) {
            g(b0);
            return;
        }
        if (i10 == Wc || i10 == Xc) {
            h();
            return;
        }
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == Ce) {
            s1(true);
            return;
        }
        int i18 = xw7.z4;
        if (i10 == i12) {
            xw7.e().k(i18, new Object[0]);
        } else {
            if (i10 != i13 || Build.VERSION.SDK_INT < 26) {
                return;
            }
            xw7.e().k(i18, new Object[0]);
        }
    }

    public static int z(boolean z10, int i10, int i11, int i12, int i13) {
        float[] O02 = O0(3);
        float[] O03 = O0(4);
        Color.colorToHSV(i10, O02);
        Color.colorToHSV(i11, O03);
        return A(O02, O03, i12, z10, i13);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r2 <= 31) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        p0c.q1 = org.telegram.messenger.a.b.getResources().getDrawable(org.telegram.messenger.beta.R.drawable.newyear);
        p0c.B1 = -bm.M(3.0f);
        p0c.C1 = -bm.M(-7.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r2 == 1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable z0() {
        if (System.currentTimeMillis() - D1 >= 60000) {
            D1 = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i10 = calendar.get(2);
            int i11 = calendar.get(5);
            calendar.get(12);
            int i12 = calendar.get(11);
            if (i10 == 0 && i11 == 1 && i12 <= 23) {
                E1 = true;
            } else {
                E1 = false;
            }
            if (q1 == null) {
                if (i10 == 11) {
                    boolean z10 = l21.a;
                    if (i11 >= 31) {
                    }
                }
                if (i10 == 0) {
                }
            }
        }
        return q1;
    }

    public static void z1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof jp2) {
            Drawable drawable2 = z10 ? ((jp2) drawable).b : ((jp2) drawable).a;
            if (drawable2 instanceof ColorDrawable) {
                ((ColorDrawable) drawable2).setColor(i10);
            } else {
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
        }
    }
}
