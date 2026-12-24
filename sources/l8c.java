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
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class l8c {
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
    public static vj9 F1;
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
    public static vj9 G1;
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
    public static vj9 H1;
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
    public static k8c I;
    public static TextPaint I0;
    public static vj9 I1;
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
    public static k8c J;
    public static TextPaint J0;
    public static vj9 J1;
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
    public static k8c K;
    public static TextPaint K0;
    public static vj9 K1;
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
    public static final k8c L;
    public static TextPaint L0;
    public static vj9 L1;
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
    public static k8c M;
    public static TextPaint M0;
    public static vj9 M1;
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
    public static dw7 U0;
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
    public static i70 X4;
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
    public static w47 d;
    public static int d0;
    public static cca d1;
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
    public static cca e1;
    public static Paint e2;
    public static h7a e3;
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
    public static cca f1;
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
    public static fh7 g3;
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
    public static fh7 h3;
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
    public static fh7 i3;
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
    public static fh7 j3;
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
    public static fh7 k3;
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
    public static fh7 l3;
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
    public static r lm;
    public static Paint m0;
    public static Drawable m1;
    public static TextPaint m2;
    public static fh7 m3;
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
    public static u8g mm;
    public static Paint n0;
    public static Drawable n1;
    public static TextPaint n2;
    public static fh7 n3;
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
    public static final y7c qm;
    public static int r;
    public static Paint r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static li8 r3;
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
    public static vj9 s1;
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
    public static vj9 t1;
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
    public static vj9 u1;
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
    public static vj9 v1;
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
    public static vj9 w1;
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
    public static vj9 x1;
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
    public static dw7 y3;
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
    public static final int a = or2.p(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final rx l = new rx(11);
    public static final rx m = new rx(12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final mra X = new mra();
    public static final Drawable[] o0 = new Drawable[25];
    public static final slb[] o3 = new slb[6];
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
    /* JADX WARN: Removed duplicated region for block: B:101:0x269d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x26aa A[Catch: Exception -> 0x28c3, TryCatch #3 {Exception -> 0x28c3, blocks: (B:55:0x2351, B:57:0x236b, B:58:0x23a8, B:60:0x23b6, B:61:0x23dd, B:63:0x23e1, B:65:0x23e9, B:66:0x23fb, B:67:0x2405, B:69:0x240b, B:71:0x2415, B:73:0x2419, B:75:0x2447, B:76:0x244b, B:90:0x267b, B:92:0x2681, B:93:0x268a, B:95:0x268e, B:97:0x2696, B:99:0x269a, B:100:0x269e, B:102:0x26a0, B:104:0x26aa, B:78:0x2573, B:81:0x2592, B:82:0x259d, B:84:0x25a9, B:88:0x25b5, B:89:0x2660, B:86:0x25bb, B:109:0x25be, B:167:0x256a, B:168:0x2572, B:175:0x26bd, B:176:0x26c3, B:179:0x26ce, B:181:0x2725, B:182:0x2733, B:184:0x2741, B:185:0x274f, B:218:0x2748, B:219:0x272c, B:221:0x23c4, B:223:0x23cc, B:225:0x23d3, B:227:0x23db, B:228:0x2378, B:230:0x2380, B:232:0x2386, B:234:0x238e, B:236:0x2396, B:113:0x245c, B:160:0x255e, B:161:0x2563, B:117:0x2471, B:119:0x2486, B:120:0x248c, B:122:0x249e, B:125:0x24ae, B:128:0x24bb, B:131:0x24d2, B:134:0x24e3, B:136:0x24f2, B:139:0x24fb, B:141:0x250e, B:143:0x2517, B:145:0x251e, B:146:0x252e, B:148:0x2532, B:149:0x2536, B:151:0x2541, B:152:0x2548, B:155:0x24d9, B:156:0x24c5), top: B:54:0x2351, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x26b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x2532 A[Catch: all -> 0x255d, TryCatch #2 {all -> 0x255d, blocks: (B:117:0x2471, B:119:0x2486, B:120:0x248c, B:122:0x249e, B:125:0x24ae, B:128:0x24bb, B:131:0x24d2, B:134:0x24e3, B:136:0x24f2, B:139:0x24fb, B:141:0x250e, B:143:0x2517, B:145:0x251e, B:146:0x252e, B:148:0x2532, B:149:0x2536, B:151:0x2541, B:152:0x2548, B:155:0x24d9, B:156:0x24c5), top: B:116:0x2471, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x2541 A[Catch: all -> 0x255d, TryCatch #2 {all -> 0x255d, blocks: (B:117:0x2471, B:119:0x2486, B:120:0x248c, B:122:0x249e, B:125:0x24ae, B:128:0x24bb, B:131:0x24d2, B:134:0x24e3, B:136:0x24f2, B:139:0x24fb, B:141:0x250e, B:143:0x2517, B:145:0x251e, B:146:0x252e, B:148:0x2532, B:149:0x2536, B:151:0x2541, B:152:0x2548, B:155:0x24d9, B:156:0x24c5), top: B:116:0x2471, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x2681 A[Catch: Exception -> 0x28c3, TryCatch #3 {Exception -> 0x28c3, blocks: (B:55:0x2351, B:57:0x236b, B:58:0x23a8, B:60:0x23b6, B:61:0x23dd, B:63:0x23e1, B:65:0x23e9, B:66:0x23fb, B:67:0x2405, B:69:0x240b, B:71:0x2415, B:73:0x2419, B:75:0x2447, B:76:0x244b, B:90:0x267b, B:92:0x2681, B:93:0x268a, B:95:0x268e, B:97:0x2696, B:99:0x269a, B:100:0x269e, B:102:0x26a0, B:104:0x26aa, B:78:0x2573, B:81:0x2592, B:82:0x259d, B:84:0x25a9, B:88:0x25b5, B:89:0x2660, B:86:0x25bb, B:109:0x25be, B:167:0x256a, B:168:0x2572, B:175:0x26bd, B:176:0x26c3, B:179:0x26ce, B:181:0x2725, B:182:0x2733, B:184:0x2741, B:185:0x274f, B:218:0x2748, B:219:0x272c, B:221:0x23c4, B:223:0x23cc, B:225:0x23d3, B:227:0x23db, B:228:0x2378, B:230:0x2380, B:232:0x2386, B:234:0x238e, B:236:0x2396, B:113:0x245c, B:160:0x255e, B:161:0x2563, B:117:0x2471, B:119:0x2486, B:120:0x248c, B:122:0x249e, B:125:0x24ae, B:128:0x24bb, B:131:0x24d2, B:134:0x24e3, B:136:0x24f2, B:139:0x24fb, B:141:0x250e, B:143:0x2517, B:145:0x251e, B:146:0x252e, B:148:0x2532, B:149:0x2536, B:151:0x2541, B:152:0x2548, B:155:0x24d9, B:156:0x24c5), top: B:54:0x2351, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x269a A[Catch: Exception -> 0x28c3, TryCatch #3 {Exception -> 0x28c3, blocks: (B:55:0x2351, B:57:0x236b, B:58:0x23a8, B:60:0x23b6, B:61:0x23dd, B:63:0x23e1, B:65:0x23e9, B:66:0x23fb, B:67:0x2405, B:69:0x240b, B:71:0x2415, B:73:0x2419, B:75:0x2447, B:76:0x244b, B:90:0x267b, B:92:0x2681, B:93:0x268a, B:95:0x268e, B:97:0x2696, B:99:0x269a, B:100:0x269e, B:102:0x26a0, B:104:0x26aa, B:78:0x2573, B:81:0x2592, B:82:0x259d, B:84:0x25a9, B:88:0x25b5, B:89:0x2660, B:86:0x25bb, B:109:0x25be, B:167:0x256a, B:168:0x2572, B:175:0x26bd, B:176:0x26c3, B:179:0x26ce, B:181:0x2725, B:182:0x2733, B:184:0x2741, B:185:0x274f, B:218:0x2748, B:219:0x272c, B:221:0x23c4, B:223:0x23cc, B:225:0x23d3, B:227:0x23db, B:228:0x2378, B:230:0x2380, B:232:0x2386, B:234:0x238e, B:236:0x2396, B:113:0x245c, B:160:0x255e, B:161:0x2563, B:117:0x2471, B:119:0x2486, B:120:0x248c, B:122:0x249e, B:125:0x24ae, B:128:0x24bb, B:131:0x24d2, B:134:0x24e3, B:136:0x24f2, B:139:0x24fb, B:141:0x250e, B:143:0x2517, B:145:0x251e, B:146:0x252e, B:148:0x2532, B:149:0x2536, B:151:0x2541, B:152:0x2548, B:155:0x24d9, B:156:0x24c5), top: B:54:0x2351, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r11v345, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v350 */
    /* JADX WARN: Type inference failed for: r11v369 */
    static {
        HashSet hashSet;
        k8c k8cVar;
        k8c k8cVar2;
        boolean z10;
        Iterator it;
        SharedPreferences.Editor editor;
        RuntimeException runtimeException;
        boolean z11;
        Iterator it2;
        SharedPreferences.Editor editor2;
        int i10;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_theme tL_theme2;
        SparseArray sparseArray;
        j8c i11;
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
        int i12 = 3;
        int i13 = Z4;
        int i14 = i13 + 1;
        Z4 = i14;
        a5 = i13;
        int i15 = i13 + 2;
        Z4 = i15;
        b5 = i14;
        int i16 = i13 + 3;
        Z4 = i16;
        c5 = i15;
        int i17 = i13 + 4;
        Z4 = i17;
        d5 = i16;
        int i18 = i13 + 5;
        Z4 = i18;
        e5 = i17;
        int i19 = i13 + 6;
        Z4 = i19;
        f5 = i18;
        int i20 = i13 + 7;
        Z4 = i20;
        g5 = i19;
        int i21 = i13 + 8;
        Z4 = i21;
        h5 = i20;
        int i22 = i13 + 9;
        Z4 = i22;
        i5 = i21;
        int i23 = i13 + 10;
        Z4 = i23;
        j5 = i22;
        int i24 = i13 + 11;
        Z4 = i24;
        k5 = i23;
        int i25 = i13 + 12;
        Z4 = i25;
        l5 = i24;
        int i26 = i13 + 13;
        Z4 = i26;
        m5 = i25;
        int i27 = i13 + 14;
        Z4 = i27;
        n5 = i26;
        int i28 = i13 + 15;
        Z4 = i28;
        o5 = i27;
        int i29 = i13 + 16;
        Z4 = i29;
        p5 = i28;
        int i30 = i13 + 17;
        Z4 = i30;
        q5 = i29;
        int i31 = i13 + 18;
        Z4 = i31;
        r5 = i30;
        int i32 = i13 + 19;
        Z4 = i32;
        s5 = i31;
        int i33 = i13 + 20;
        Z4 = i33;
        t5 = i32;
        int i34 = i13 + 21;
        Z4 = i34;
        u5 = i33;
        int i35 = i13 + 22;
        Z4 = i35;
        v5 = i34;
        int i36 = i13 + 23;
        Z4 = i36;
        w5 = i35;
        int i37 = i13 + 24;
        Z4 = i37;
        x5 = i36;
        int i38 = i13 + 25;
        Z4 = i38;
        y5 = i37;
        int i39 = i13 + 26;
        Z4 = i39;
        z5 = i38;
        int i40 = i13 + 27;
        Z4 = i40;
        A5 = i39;
        int i41 = i13 + 28;
        Z4 = i41;
        B5 = i40;
        int i42 = i13 + 29;
        Z4 = i42;
        C5 = i41;
        int i43 = i13 + 30;
        Z4 = i43;
        D5 = i42;
        int i44 = i13 + 31;
        Z4 = i44;
        E5 = i43;
        int i45 = i13 + 32;
        Z4 = i45;
        F5 = i44;
        int i46 = i13 + 33;
        Z4 = i46;
        G5 = i45;
        int i47 = i13 + 34;
        Z4 = i47;
        H5 = i46;
        int i48 = i13 + 35;
        Z4 = i48;
        I5 = i47;
        int i49 = i13 + 36;
        Z4 = i49;
        J5 = i48;
        int i50 = i13 + 37;
        Z4 = i50;
        K5 = i49;
        int i51 = i13 + 38;
        Z4 = i51;
        L5 = i50;
        int i52 = i13 + 39;
        Z4 = i52;
        M5 = i51;
        int i53 = i13 + 40;
        Z4 = i53;
        N5 = i52;
        int i54 = i13 + 41;
        Z4 = i54;
        O5 = i53;
        int i55 = i13 + 42;
        Z4 = i55;
        P5 = i54;
        int i56 = i13 + 43;
        Z4 = i56;
        Q5 = i55;
        int i57 = i13 + 44;
        Z4 = i57;
        R5 = i56;
        int i58 = i13 + 45;
        Z4 = i58;
        S5 = i57;
        int i59 = i13 + 46;
        Z4 = i59;
        T5 = i58;
        Z4 = i13 + 47;
        U5 = i59;
        int i60 = Z4;
        int i61 = i60 + 1;
        Z4 = i61;
        V5 = i60;
        int i62 = i60 + 2;
        Z4 = i62;
        W5 = i61;
        int i63 = i60 + 3;
        Z4 = i63;
        X5 = i62;
        int i64 = i60 + 4;
        Z4 = i64;
        Y5 = i63;
        int i65 = i60 + 5;
        Z4 = i65;
        Z5 = i64;
        int i66 = i60 + 6;
        Z4 = i66;
        a6 = i65;
        int i67 = i60 + 7;
        Z4 = i67;
        b6 = i66;
        int i68 = i60 + 8;
        Z4 = i68;
        c6 = i67;
        int i69 = i60 + 9;
        Z4 = i69;
        d6 = i68;
        int i70 = i60 + 10;
        Z4 = i70;
        e6 = i69;
        int i71 = i60 + 11;
        Z4 = i71;
        f6 = i70;
        int i72 = i60 + 12;
        Z4 = i72;
        g6 = i71;
        int i73 = i60 + 13;
        Z4 = i73;
        h6 = i72;
        int i74 = i60 + 14;
        Z4 = i74;
        i6 = i73;
        int i75 = i60 + 15;
        Z4 = i75;
        j6 = i74;
        int i76 = i60 + 16;
        Z4 = i76;
        k6 = i75;
        int i77 = i60 + 17;
        Z4 = i77;
        l6 = i76;
        int i78 = i60 + 18;
        Z4 = i78;
        m6 = i77;
        int i79 = i60 + 19;
        Z4 = i79;
        n6 = i78;
        int i80 = i60 + 20;
        Z4 = i80;
        o6 = i79;
        int i81 = i60 + 21;
        Z4 = i81;
        p6 = i80;
        int i82 = i60 + 22;
        Z4 = i82;
        q6 = i81;
        int i83 = i60 + 23;
        Z4 = i83;
        r6 = i82;
        int i84 = i60 + 24;
        Z4 = i84;
        s6 = i83;
        int i85 = i60 + 25;
        Z4 = i85;
        t6 = i84;
        int i86 = i60 + 26;
        Z4 = i86;
        u6 = i85;
        int i87 = i60 + 27;
        Z4 = i87;
        v6 = i86;
        int i88 = i60 + 28;
        Z4 = i88;
        w6 = i87;
        int i89 = i60 + 29;
        Z4 = i89;
        x6 = i88;
        int i90 = i60 + 30;
        Z4 = i90;
        y6 = i89;
        int i91 = i60 + 31;
        Z4 = i91;
        z6 = i90;
        int i92 = i60 + 32;
        Z4 = i92;
        A6 = i91;
        int i93 = i60 + 33;
        Z4 = i93;
        B6 = i92;
        int i94 = i60 + 34;
        Z4 = i94;
        C6 = i93;
        int i95 = i60 + 35;
        Z4 = i95;
        D6 = i94;
        int i96 = i60 + 36;
        Z4 = i96;
        E6 = i95;
        int i97 = i60 + 37;
        Z4 = i97;
        F6 = i96;
        int i98 = i60 + 38;
        Z4 = i98;
        G6 = i97;
        int i99 = i60 + 39;
        Z4 = i99;
        H6 = i98;
        int i100 = i60 + 40;
        Z4 = i100;
        I6 = i99;
        int i101 = i60 + 41;
        Z4 = i101;
        J6 = i100;
        int i102 = i60 + 42;
        Z4 = i102;
        K6 = i101;
        int i103 = i60 + 43;
        Z4 = i103;
        L6 = i102;
        int i104 = i60 + 44;
        Z4 = i104;
        M6 = i103;
        int i105 = i60 + 45;
        Z4 = i105;
        N6 = i104;
        int i106 = i60 + 46;
        Z4 = i106;
        O6 = i105;
        Z4 = i60 + 47;
        P6 = i106;
        int i107 = Z4;
        int i108 = i107 + 1;
        Z4 = i108;
        Q6 = i107;
        int i109 = i107 + 2;
        Z4 = i109;
        R6 = i108;
        int i110 = i107 + 3;
        Z4 = i110;
        S6 = i109;
        int i111 = i107 + 4;
        Z4 = i111;
        T6 = i110;
        int i112 = i107 + 5;
        Z4 = i112;
        U6 = i111;
        int i113 = i107 + 6;
        Z4 = i113;
        V6 = i112;
        int i114 = i107 + 7;
        Z4 = i114;
        W6 = i113;
        int i115 = i107 + 8;
        Z4 = i115;
        X6 = i114;
        int i116 = i107 + 9;
        Z4 = i116;
        Y6 = i115;
        int i117 = i107 + 10;
        Z4 = i117;
        Z6 = i116;
        int i118 = i107 + 11;
        Z4 = i118;
        a7 = i117;
        int i119 = i107 + 12;
        Z4 = i119;
        b7 = i118;
        int i120 = i107 + 13;
        Z4 = i120;
        c7 = i119;
        int i121 = i107 + 14;
        Z4 = i121;
        d7 = i120;
        int i122 = i107 + 15;
        Z4 = i122;
        e7 = i121;
        int i123 = i107 + 16;
        Z4 = i123;
        f7 = i122;
        int i124 = i107 + 17;
        Z4 = i124;
        g7 = i123;
        int i125 = i107 + 18;
        Z4 = i125;
        h7 = i124;
        int i126 = i107 + 19;
        Z4 = i126;
        i7 = i125;
        int i127 = i107 + 20;
        Z4 = i127;
        j7 = i126;
        int i128 = i107 + 21;
        Z4 = i128;
        k7 = i127;
        int i129 = i107 + 22;
        Z4 = i129;
        l7 = i128;
        int i130 = i107 + 23;
        Z4 = i130;
        m7 = i129;
        int i131 = i107 + 24;
        Z4 = i131;
        n7 = i130;
        int i132 = i107 + 25;
        Z4 = i132;
        o7 = i131;
        int i133 = i107 + 26;
        Z4 = i133;
        p7 = i132;
        int i134 = i107 + 27;
        Z4 = i134;
        q7 = i133;
        int i135 = i107 + 28;
        Z4 = i135;
        r7 = i134;
        int i136 = i107 + 29;
        Z4 = i136;
        s7 = i135;
        int i137 = i107 + 30;
        Z4 = i137;
        t7 = i136;
        int i138 = i107 + 31;
        Z4 = i138;
        u7 = i137;
        int i139 = i107 + 32;
        Z4 = i139;
        v7 = i138;
        int i140 = i107 + 33;
        Z4 = i140;
        w7 = i139;
        int i141 = i107 + 34;
        Z4 = i141;
        x7 = i140;
        int i142 = i107 + 35;
        Z4 = i142;
        y7 = i141;
        int i143 = i107 + 36;
        Z4 = i143;
        z7 = i142;
        int i144 = i107 + 37;
        Z4 = i144;
        A7 = i143;
        int i145 = i107 + 38;
        Z4 = i145;
        B7 = i144;
        int i146 = i107 + 39;
        Z4 = i146;
        C7 = i145;
        int i147 = i107 + 40;
        Z4 = i147;
        D7 = i146;
        int i148 = i107 + 41;
        Z4 = i148;
        E7 = i147;
        int i149 = i107 + 42;
        Z4 = i149;
        F7 = i148;
        int i150 = i107 + 43;
        Z4 = i150;
        G7 = i149;
        int i151 = i107 + 44;
        Z4 = i151;
        H7 = i150;
        int i152 = i107 + 45;
        Z4 = i152;
        I7 = i151;
        int i153 = i107 + 46;
        Z4 = i153;
        J7 = i152;
        Z4 = i107 + 47;
        K7 = i153;
        int i154 = Z4;
        int i155 = i154 + 1;
        Z4 = i155;
        L7 = i154;
        int i156 = i154 + 2;
        Z4 = i156;
        M7 = i155;
        int i157 = i154 + 3;
        Z4 = i157;
        N7 = i156;
        int i158 = i154 + 4;
        Z4 = i158;
        O7 = i157;
        int i159 = i154 + 5;
        Z4 = i159;
        P7 = i158;
        int i160 = i154 + 6;
        Z4 = i160;
        Q7 = i159;
        int i161 = i154 + 7;
        Z4 = i161;
        R7 = i160;
        int i162 = i154 + 8;
        Z4 = i162;
        S7 = i161;
        int i163 = i154 + 9;
        Z4 = i163;
        T7 = i162;
        int i164 = i154 + 10;
        Z4 = i164;
        U7 = i163;
        int i165 = i154 + 11;
        Z4 = i165;
        V7 = i164;
        int i166 = i154 + 12;
        Z4 = i166;
        W7 = i165;
        int i167 = i154 + 13;
        Z4 = i167;
        X7 = i166;
        int i168 = i154 + 14;
        Z4 = i168;
        Y7 = i167;
        int i169 = i154 + 15;
        Z4 = i169;
        Z7 = i168;
        int i170 = i154 + 16;
        Z4 = i170;
        a8 = i169;
        int i171 = i154 + 17;
        Z4 = i171;
        b8 = i170;
        int i172 = i154 + 18;
        Z4 = i172;
        c8 = i171;
        int i173 = i154 + 19;
        Z4 = i173;
        d8 = i172;
        int i174 = i154 + 20;
        Z4 = i174;
        e8 = i173;
        int i175 = i154 + 21;
        Z4 = i175;
        f8 = i174;
        int i176 = i154 + 22;
        Z4 = i176;
        g8 = i175;
        int i177 = i154 + 23;
        Z4 = i177;
        h8 = i176;
        int i178 = i154 + 24;
        Z4 = i178;
        i8 = i177;
        j8 = new int[]{i151, i152, i153, i154, i155, i156, i157};
        k8 = new int[]{i158, i159, i160, i161, i162, i163, i164};
        l8 = new int[]{i171, i172, i173, i174, i175, i176, i177};
        int i179 = i154 + 25;
        Z4 = i179;
        m8 = i178;
        int i180 = i154 + 26;
        Z4 = i180;
        n8 = i179;
        int i181 = i154 + 27;
        Z4 = i181;
        o8 = i180;
        int i182 = i154 + 28;
        Z4 = i182;
        p8 = i181;
        int i183 = i154 + 29;
        Z4 = i183;
        q8 = i182;
        int i184 = i154 + 30;
        Z4 = i184;
        r8 = i183;
        int i185 = i154 + 31;
        Z4 = i185;
        s8 = i184;
        int i186 = i154 + 32;
        Z4 = i186;
        t8 = i185;
        int i187 = i154 + 33;
        Z4 = i187;
        u8 = i186;
        int i188 = i154 + 34;
        Z4 = i188;
        v8 = i187;
        int i189 = i154 + 35;
        Z4 = i189;
        w8 = i188;
        int i190 = i154 + 36;
        Z4 = i190;
        x8 = i189;
        int i191 = i154 + 37;
        Z4 = i191;
        y8 = i190;
        int i192 = i154 + 38;
        Z4 = i192;
        z8 = i191;
        int i193 = i154 + 39;
        Z4 = i193;
        A8 = i192;
        int i194 = i154 + 40;
        Z4 = i194;
        B8 = i193;
        int i195 = i154 + 41;
        Z4 = i195;
        C8 = i194;
        int i196 = i154 + 42;
        Z4 = i196;
        D8 = i195;
        int i197 = i154 + 43;
        Z4 = i197;
        E8 = i196;
        Z4 = i154 + 44;
        F8 = i197;
        int i198 = Z4;
        int i199 = i198 + 1;
        Z4 = i199;
        G8 = i198;
        int i200 = i198 + 2;
        Z4 = i200;
        H8 = i199;
        int i201 = i198 + 3;
        Z4 = i201;
        I8 = i200;
        int i202 = i198 + 4;
        Z4 = i202;
        J8 = i201;
        int i203 = i198 + 5;
        Z4 = i203;
        K8 = i202;
        int i204 = i198 + 6;
        Z4 = i204;
        L8 = i203;
        int i205 = i198 + 7;
        Z4 = i205;
        M8 = i204;
        int i206 = i198 + 8;
        Z4 = i206;
        N8 = i205;
        int i207 = i198 + 9;
        Z4 = i207;
        O8 = i206;
        int i208 = i198 + 10;
        Z4 = i208;
        P8 = i207;
        int i209 = i198 + 11;
        Z4 = i209;
        Q8 = i208;
        int i210 = i198 + 12;
        Z4 = i210;
        R8 = i209;
        int i211 = i198 + 13;
        Z4 = i211;
        S8 = i210;
        int i212 = i198 + 14;
        Z4 = i212;
        T8 = i211;
        int i213 = i198 + 15;
        Z4 = i213;
        U8 = i212;
        int i214 = i198 + 16;
        Z4 = i214;
        V8 = i213;
        int i215 = i198 + 17;
        Z4 = i215;
        W8 = i214;
        int i216 = i198 + 18;
        Z4 = i216;
        X8 = i215;
        int i217 = i198 + 19;
        Z4 = i217;
        Y8 = i216;
        int i218 = i198 + 20;
        Z4 = i218;
        Z8 = i217;
        int i219 = i198 + 21;
        Z4 = i219;
        a9 = i218;
        int i220 = i198 + 22;
        Z4 = i220;
        b9 = i219;
        int i221 = i198 + 23;
        Z4 = i221;
        c9 = i220;
        int i222 = i198 + 24;
        Z4 = i222;
        d9 = i221;
        int i223 = i198 + 25;
        Z4 = i223;
        e9 = i222;
        int i224 = i198 + 26;
        Z4 = i224;
        f9 = i223;
        int i225 = i198 + 27;
        Z4 = i225;
        g9 = i224;
        int i226 = i198 + 28;
        Z4 = i226;
        h9 = i225;
        int i227 = i198 + 29;
        Z4 = i227;
        i9 = i226;
        int i228 = i198 + 30;
        Z4 = i228;
        j9 = i227;
        int i229 = i198 + 31;
        Z4 = i229;
        k9 = i228;
        int i230 = i198 + 32;
        Z4 = i230;
        l9 = i229;
        int i231 = i198 + 33;
        Z4 = i231;
        m9 = i230;
        int i232 = i198 + 34;
        Z4 = i232;
        n9 = i231;
        int i233 = i198 + 35;
        Z4 = i233;
        o9 = i232;
        int i234 = i198 + 36;
        Z4 = i234;
        p9 = i233;
        int i235 = i198 + 37;
        Z4 = i235;
        q9 = i234;
        int i236 = i198 + 38;
        Z4 = i236;
        r9 = i235;
        int i237 = i198 + 39;
        Z4 = i237;
        s9 = i236;
        int i238 = i198 + 40;
        Z4 = i238;
        t9 = i237;
        int i239 = i198 + 41;
        Z4 = i239;
        u9 = i238;
        int i240 = i198 + 42;
        Z4 = i240;
        v9 = i239;
        int i241 = i198 + 43;
        Z4 = i241;
        w9 = i240;
        int i242 = i198 + 44;
        Z4 = i242;
        x9 = i241;
        int i243 = i198 + 45;
        Z4 = i243;
        y9 = i242;
        int i244 = i198 + 46;
        Z4 = i244;
        z9 = i243;
        Z4 = i198 + 47;
        A9 = i244;
        int i245 = Z4;
        int i246 = i245 + 1;
        Z4 = i246;
        B9 = i245;
        int i247 = i245 + 2;
        Z4 = i247;
        C9 = i246;
        int i248 = i245 + 3;
        Z4 = i248;
        D9 = i247;
        int i249 = i245 + 4;
        Z4 = i249;
        E9 = i248;
        int i250 = i245 + 5;
        Z4 = i250;
        F9 = i249;
        int i251 = i245 + 6;
        Z4 = i251;
        G9 = i250;
        int i252 = i245 + 7;
        Z4 = i252;
        H9 = i251;
        int i253 = i245 + 8;
        Z4 = i253;
        I9 = i252;
        int i254 = i245 + 9;
        Z4 = i254;
        J9 = i253;
        int i255 = i245 + 10;
        Z4 = i255;
        K9 = i254;
        int i256 = i245 + 11;
        Z4 = i256;
        L9 = i255;
        int i257 = i245 + 12;
        Z4 = i257;
        M9 = i256;
        int i258 = i245 + 13;
        Z4 = i258;
        N9 = i257;
        int i259 = i245 + 14;
        Z4 = i259;
        O9 = i258;
        int i260 = i245 + 15;
        Z4 = i260;
        P9 = i259;
        int i261 = i245 + 16;
        Z4 = i261;
        Q9 = i260;
        int i262 = i245 + 17;
        Z4 = i262;
        R9 = i261;
        int i263 = i245 + 18;
        Z4 = i263;
        S9 = i262;
        int i264 = i245 + 19;
        Z4 = i264;
        T9 = i263;
        int i265 = i245 + 20;
        Z4 = i265;
        U9 = i264;
        int i266 = i245 + 21;
        Z4 = i266;
        V9 = i265;
        int i267 = i245 + 22;
        Z4 = i267;
        W9 = i266;
        int i268 = i245 + 23;
        Z4 = i268;
        X9 = i267;
        int i269 = i245 + 24;
        Z4 = i269;
        Y9 = i268;
        int i270 = i245 + 25;
        Z4 = i270;
        Z9 = i269;
        int i271 = i245 + 26;
        Z4 = i271;
        aa = i270;
        int i272 = i245 + 27;
        Z4 = i272;
        ba = i271;
        int i273 = i245 + 28;
        Z4 = i273;
        ca = i272;
        int i274 = i245 + 29;
        Z4 = i274;
        da = i273;
        int i275 = i245 + 30;
        Z4 = i275;
        ea = i274;
        int i276 = i245 + 31;
        Z4 = i276;
        fa = i275;
        int i277 = i245 + 32;
        Z4 = i277;
        ga = i276;
        int i278 = i245 + 33;
        Z4 = i278;
        ha = i277;
        int i279 = i245 + 34;
        Z4 = i279;
        ia = i278;
        int i280 = i245 + 35;
        Z4 = i280;
        ja = i279;
        int i281 = i245 + 36;
        Z4 = i281;
        ka = i280;
        int i282 = i245 + 37;
        Z4 = i282;
        la = i281;
        int i283 = i245 + 38;
        Z4 = i283;
        ma = i282;
        int i284 = i245 + 39;
        Z4 = i284;
        na = i283;
        int i285 = i245 + 40;
        Z4 = i285;
        oa = i284;
        int i286 = i245 + 41;
        Z4 = i286;
        pa = i285;
        int i287 = i245 + 42;
        Z4 = i287;
        qa = i286;
        int i288 = i245 + 43;
        Z4 = i288;
        ra = i287;
        int i289 = i245 + 44;
        Z4 = i289;
        sa = i288;
        int i290 = i245 + 45;
        Z4 = i290;
        ta = i289;
        int i291 = i245 + 46;
        Z4 = i291;
        ua = i290;
        Z4 = i245 + 47;
        va = i291;
        int i292 = Z4;
        int i293 = i292 + 1;
        Z4 = i293;
        wa = i292;
        int i294 = i292 + 2;
        Z4 = i294;
        xa = i293;
        int i295 = i292 + 3;
        Z4 = i295;
        ya = i294;
        int i296 = i292 + 4;
        Z4 = i296;
        za = i295;
        int i297 = i292 + 5;
        Z4 = i297;
        Aa = i296;
        int i298 = i292 + 6;
        Z4 = i298;
        Ba = i297;
        int i299 = i292 + 7;
        Z4 = i299;
        Ca = i298;
        int i300 = i292 + 8;
        Z4 = i300;
        Da = i299;
        int i301 = i292 + 9;
        Z4 = i301;
        Ea = i300;
        int i302 = i292 + 10;
        Z4 = i302;
        Fa = i301;
        int i303 = i292 + 11;
        Z4 = i303;
        Ga = i302;
        int i304 = i292 + 12;
        Z4 = i304;
        Ha = i303;
        int i305 = i292 + 13;
        Z4 = i305;
        Ia = i304;
        int i306 = i292 + 14;
        Z4 = i306;
        Ja = i305;
        int i307 = i292 + 15;
        Z4 = i307;
        Ka = i306;
        int i308 = i292 + 16;
        Z4 = i308;
        La = i307;
        int i309 = i292 + 17;
        Z4 = i309;
        Ma = i308;
        int i310 = i292 + 18;
        Z4 = i310;
        Na = i309;
        int i311 = i292 + 19;
        Z4 = i311;
        Oa = i310;
        int i312 = i292 + 20;
        Z4 = i312;
        Pa = i311;
        int i313 = i292 + 21;
        Z4 = i313;
        Qa = i312;
        int i314 = i292 + 22;
        Z4 = i314;
        Ra = i313;
        int i315 = i292 + 23;
        Z4 = i315;
        Sa = i314;
        int i316 = i292 + 24;
        Z4 = i316;
        Ta = i315;
        int i317 = i292 + 25;
        Z4 = i317;
        Ua = i316;
        int i318 = i292 + 26;
        Z4 = i318;
        Va = i317;
        int i319 = i292 + 27;
        Z4 = i319;
        Wa = i318;
        int i320 = i292 + 28;
        Z4 = i320;
        Xa = i319;
        int i321 = i292 + 29;
        Z4 = i321;
        Ya = i320;
        int i322 = i292 + 30;
        Z4 = i322;
        Za = i321;
        int i323 = i292 + 31;
        Z4 = i323;
        ab = i322;
        int i324 = i292 + 32;
        Z4 = i324;
        bb = i323;
        int i325 = i292 + 33;
        Z4 = i325;
        cb = i324;
        int i326 = i292 + 34;
        Z4 = i326;
        db = i325;
        int i327 = i292 + 35;
        Z4 = i327;
        eb = i326;
        int i328 = i292 + 36;
        Z4 = i328;
        fb = i327;
        int i329 = i292 + 37;
        Z4 = i329;
        gb = i328;
        int i330 = i292 + 38;
        Z4 = i330;
        hb = i329;
        int i331 = i292 + 39;
        Z4 = i331;
        ib = i330;
        int i332 = i292 + 40;
        Z4 = i332;
        jb = i331;
        kb = i332;
        int i333 = i292 + 41;
        Z4 = i333;
        lb = i332;
        int i334 = i292 + 42;
        Z4 = i334;
        mb = i333;
        int i335 = i292 + 43;
        Z4 = i335;
        nb = i334;
        int i336 = i292 + 44;
        Z4 = i336;
        ob = i335;
        int i337 = i292 + 45;
        Z4 = i337;
        pb = i336;
        Z4 = i292 + 46;
        qb = i337;
        int i338 = Z4;
        rb = i338;
        sb = i338;
        int i339 = i338 + 1;
        Z4 = i339;
        tb = i338;
        int i340 = i338 + 2;
        Z4 = i340;
        ub = i339;
        int i341 = i338 + 3;
        Z4 = i341;
        vb = i340;
        int i342 = i338 + 4;
        Z4 = i342;
        wb = i341;
        int i343 = i338 + 5;
        Z4 = i343;
        xb = i342;
        int i344 = i338 + 6;
        Z4 = i344;
        yb = i343;
        int i345 = i338 + 7;
        Z4 = i345;
        zb = i344;
        int i346 = i338 + 8;
        Z4 = i346;
        Ab = i345;
        int i347 = i338 + 9;
        Z4 = i347;
        Bb = i346;
        int i348 = i338 + 10;
        Z4 = i348;
        Cb = i347;
        int i349 = i338 + 11;
        Z4 = i349;
        Db = i348;
        int i350 = i338 + 12;
        Z4 = i350;
        Eb = i349;
        int i351 = i338 + 13;
        Z4 = i351;
        Fb = i350;
        int i352 = i338 + 14;
        Z4 = i352;
        Gb = i351;
        int i353 = i338 + 15;
        Z4 = i353;
        Hb = i352;
        int i354 = i338 + 16;
        Z4 = i354;
        Ib = i353;
        int i355 = i338 + 17;
        Z4 = i355;
        Jb = i354;
        int i356 = i338 + 18;
        Z4 = i356;
        Kb = i355;
        int i357 = i338 + 19;
        Z4 = i357;
        Lb = i356;
        int i358 = i338 + 20;
        Z4 = i358;
        Mb = i357;
        int i359 = i338 + 21;
        Z4 = i359;
        Nb = i358;
        int i360 = i338 + 22;
        Z4 = i360;
        Ob = i359;
        int i361 = i338 + 23;
        Z4 = i361;
        Pb = i360;
        int i362 = i338 + 24;
        Z4 = i362;
        Qb = i361;
        int i363 = i338 + 25;
        Z4 = i363;
        Rb = i362;
        int i364 = i338 + 26;
        Z4 = i364;
        Sb = i363;
        int i365 = i338 + 27;
        Z4 = i365;
        Tb = i364;
        int i366 = i338 + 28;
        Z4 = i366;
        Ub = i365;
        int i367 = i338 + 29;
        Z4 = i367;
        Vb = i366;
        int i368 = i338 + 30;
        Z4 = i368;
        Wb = i367;
        int i369 = i338 + 31;
        Z4 = i369;
        Xb = i368;
        int i370 = i338 + 32;
        Z4 = i370;
        Yb = i369;
        int i371 = i338 + 33;
        Z4 = i371;
        Zb = i370;
        int i372 = i338 + 34;
        Z4 = i372;
        ac = i371;
        int i373 = i338 + 35;
        Z4 = i373;
        bc = i372;
        int i374 = i338 + 36;
        Z4 = i374;
        cc = i373;
        int i375 = i338 + 37;
        Z4 = i375;
        dc = i374;
        int i376 = i338 + 38;
        Z4 = i376;
        ec = i375;
        int i377 = i338 + 39;
        Z4 = i377;
        fc = i376;
        int i378 = i338 + 40;
        Z4 = i378;
        gc = i377;
        int i379 = i338 + 41;
        Z4 = i379;
        hc = i378;
        int i380 = i338 + 42;
        Z4 = i380;
        ic = i379;
        int i381 = i338 + 43;
        Z4 = i381;
        jc = i380;
        int i382 = i338 + 44;
        Z4 = i382;
        kc = i381;
        Z4 = i338 + 45;
        lc = i382;
        int i383 = Z4;
        int i384 = i383 + 1;
        Z4 = i384;
        mc = i383;
        int i385 = i383 + 2;
        Z4 = i385;
        nc = i384;
        int i386 = i383 + 3;
        Z4 = i386;
        oc = i385;
        int i387 = i383 + 4;
        Z4 = i387;
        pc = i386;
        int i388 = i383 + 5;
        Z4 = i388;
        qc = i387;
        int i389 = i383 + 6;
        Z4 = i389;
        rc = i388;
        int i390 = i383 + 7;
        Z4 = i390;
        sc = i389;
        int i391 = i383 + 8;
        Z4 = i391;
        tc = i390;
        int i392 = i383 + 9;
        Z4 = i392;
        uc = i391;
        int i393 = i383 + 10;
        Z4 = i393;
        vc = i392;
        int i394 = i383 + 11;
        Z4 = i394;
        wc = i393;
        int i395 = i383 + 12;
        Z4 = i395;
        xc = i394;
        int i396 = i383 + 13;
        Z4 = i396;
        yc = i395;
        int i397 = i383 + 14;
        Z4 = i397;
        zc = i396;
        int i398 = i383 + 15;
        Z4 = i398;
        Ac = i397;
        int i399 = i383 + 16;
        Z4 = i399;
        Bc = i398;
        int i400 = i383 + 17;
        Z4 = i400;
        Cc = i399;
        int i401 = i383 + 18;
        Z4 = i401;
        Dc = i400;
        Ec = i401;
        Fc = i401;
        int i402 = i383 + 19;
        Z4 = i402;
        Gc = i401;
        int i403 = i383 + 20;
        Z4 = i403;
        Hc = i402;
        int i404 = i383 + 21;
        Z4 = i404;
        Ic = i403;
        int i405 = i383 + 22;
        Z4 = i405;
        Jc = i404;
        int i406 = i383 + 23;
        Z4 = i406;
        Kc = i405;
        int i407 = i383 + 24;
        Z4 = i407;
        Lc = i406;
        int i408 = i383 + 25;
        Z4 = i408;
        Mc = i407;
        Nc = i408;
        int i409 = i383 + 26;
        Z4 = i409;
        Oc = i408;
        int i410 = i383 + 27;
        Z4 = i410;
        Pc = i409;
        int i411 = i383 + 28;
        Z4 = i411;
        Qc = i410;
        int i412 = i383 + 29;
        Z4 = i412;
        Rc = i411;
        int i413 = i383 + 30;
        Z4 = i413;
        Sc = i412;
        int i414 = i383 + 31;
        Z4 = i414;
        Tc = i413;
        int i415 = i383 + 32;
        Z4 = i415;
        Uc = i414;
        int i416 = i383 + 33;
        Z4 = i416;
        Vc = i415;
        int i417 = i383 + 34;
        Z4 = i417;
        Wc = i416;
        int i418 = i383 + 35;
        Z4 = i418;
        Xc = i417;
        int i419 = i383 + 36;
        Z4 = i419;
        Yc = i418;
        int i420 = i383 + 37;
        Z4 = i420;
        Zc = i419;
        int i421 = i383 + 38;
        Z4 = i421;
        ad = i420;
        int i422 = i383 + 39;
        Z4 = i422;
        bd = i421;
        int i423 = i383 + 40;
        Z4 = i423;
        cd = i422;
        int i424 = i383 + 41;
        Z4 = i424;
        dd = i423;
        int i425 = i383 + 42;
        Z4 = i425;
        ed = i424;
        int i426 = i383 + 43;
        Z4 = i426;
        fd = i425;
        Z4 = i383 + 44;
        gd = i426;
        int i427 = Z4;
        int i428 = i427 + 1;
        Z4 = i428;
        hd = i427;
        int i429 = i427 + 2;
        Z4 = i429;
        id = i428;
        int i430 = i427 + 3;
        Z4 = i430;
        jd = i429;
        int i431 = i427 + 4;
        Z4 = i431;
        kd = i430;
        int i432 = i427 + 5;
        Z4 = i432;
        ld = i431;
        int i433 = i427 + 6;
        Z4 = i433;
        md = i432;
        int i434 = i427 + 7;
        Z4 = i434;
        nd = i433;
        int i435 = i427 + 8;
        Z4 = i435;
        od = i434;
        int i436 = i427 + 9;
        Z4 = i436;
        pd = i435;
        int i437 = i427 + 10;
        Z4 = i437;
        qd = i436;
        int i438 = i427 + 11;
        Z4 = i438;
        rd = i437;
        int i439 = i427 + 12;
        Z4 = i439;
        sd = i438;
        int i440 = i427 + 13;
        Z4 = i440;
        td = i439;
        int i441 = i427 + 14;
        Z4 = i441;
        ud = i440;
        int i442 = i427 + 15;
        Z4 = i442;
        vd = i441;
        int i443 = i427 + 16;
        Z4 = i443;
        wd = i442;
        int i444 = i427 + 17;
        Z4 = i444;
        xd = i443;
        int i445 = i427 + 18;
        Z4 = i445;
        yd = i444;
        int i446 = i427 + 19;
        Z4 = i446;
        zd = i445;
        int i447 = i427 + 20;
        Z4 = i447;
        Ad = i446;
        int i448 = i427 + 21;
        Z4 = i448;
        Bd = i447;
        int i449 = i427 + 22;
        Z4 = i449;
        Cd = i448;
        int i450 = i427 + 23;
        Z4 = i450;
        Dd = i449;
        int i451 = i427 + 24;
        Z4 = i451;
        Ed = i450;
        int i452 = i427 + 25;
        Z4 = i452;
        Fd = i451;
        int i453 = i427 + 26;
        Z4 = i453;
        Gd = i452;
        int i454 = i427 + 27;
        Z4 = i454;
        Hd = i453;
        int i455 = i427 + 28;
        Z4 = i455;
        Id = i454;
        int i456 = i427 + 29;
        Z4 = i456;
        Jd = i455;
        int i457 = i427 + 30;
        Z4 = i457;
        Kd = i456;
        int i458 = i427 + 31;
        Z4 = i458;
        Ld = i457;
        int i459 = i427 + 32;
        Z4 = i459;
        Md = i458;
        int i460 = i427 + 33;
        Z4 = i460;
        Nd = i459;
        int i461 = i427 + 34;
        Z4 = i461;
        Od = i460;
        int i462 = i427 + 35;
        Z4 = i462;
        Pd = i461;
        int i463 = i427 + 36;
        Z4 = i463;
        Qd = i462;
        int i464 = i427 + 37;
        Z4 = i464;
        Rd = i463;
        int i465 = i427 + 38;
        Z4 = i465;
        Sd = i464;
        int i466 = i427 + 39;
        Z4 = i466;
        Td = i465;
        int i467 = i427 + 40;
        Z4 = i467;
        Ud = i466;
        int i468 = i427 + 41;
        Z4 = i468;
        Vd = i467;
        int i469 = i427 + 42;
        Z4 = i469;
        Wd = i468;
        int i470 = i427 + 43;
        Z4 = i470;
        Xd = i469;
        int i471 = i427 + 44;
        Z4 = i471;
        Yd = i470;
        int i472 = i427 + 45;
        Z4 = i472;
        Zd = i471;
        int i473 = i427 + 46;
        Z4 = i473;
        ae = i472;
        Z4 = i427 + 47;
        be = i473;
        int i474 = Z4;
        int i475 = i474 + 1;
        Z4 = i475;
        ce = i474;
        int i476 = i474 + 2;
        Z4 = i476;
        de = i475;
        int i477 = i474 + 3;
        Z4 = i477;
        ee = i476;
        int i478 = i474 + 4;
        Z4 = i478;
        fe = i477;
        int i479 = i474 + 5;
        Z4 = i479;
        ge = i478;
        int i480 = i474 + 6;
        Z4 = i480;
        he = i479;
        int i481 = i474 + 7;
        Z4 = i481;
        ie = i480;
        int i482 = i474 + 8;
        Z4 = i482;
        je = i481;
        int i483 = i474 + 9;
        Z4 = i483;
        ke = i482;
        int i484 = i474 + 10;
        Z4 = i484;
        le = i483;
        int i485 = i474 + 11;
        Z4 = i485;
        me = i484;
        int i486 = i474 + 12;
        Z4 = i486;
        ne = i485;
        int i487 = i474 + 13;
        Z4 = i487;
        oe = i486;
        int i488 = i474 + 14;
        Z4 = i488;
        pe = i487;
        int i489 = i474 + 15;
        Z4 = i489;
        qe = i488;
        int i490 = i474 + 16;
        Z4 = i490;
        re = i489;
        int i491 = i474 + 17;
        Z4 = i491;
        se = i490;
        int i492 = i474 + 18;
        Z4 = i492;
        te = i491;
        int i493 = i474 + 19;
        Z4 = i493;
        ue = i492;
        int i494 = i474 + 20;
        Z4 = i494;
        ve = i493;
        int i495 = i474 + 21;
        Z4 = i495;
        we = i494;
        int i496 = i474 + 22;
        Z4 = i496;
        xe = i495;
        int i497 = i474 + 23;
        Z4 = i497;
        ye = i496;
        int i498 = i474 + 24;
        Z4 = i498;
        ze = i497;
        int i499 = i474 + 25;
        Z4 = i499;
        Ae = i498;
        int i500 = i474 + 26;
        Z4 = i500;
        Be = i499;
        int i501 = i474 + 27;
        Z4 = i501;
        Ce = i500;
        int i502 = i474 + 28;
        Z4 = i502;
        De = i501;
        int i503 = i474 + 29;
        Z4 = i503;
        Ee = i502;
        int i504 = i474 + 30;
        Z4 = i504;
        Fe = i503;
        int i505 = i474 + 31;
        Z4 = i505;
        Ge = i504;
        int i506 = i474 + 32;
        Z4 = i506;
        He = i505;
        int i507 = i474 + 33;
        Z4 = i507;
        Ie = i506;
        int i508 = i474 + 34;
        Z4 = i508;
        Je = i507;
        int i509 = i474 + 35;
        Z4 = i509;
        Ke = i508;
        int i510 = i474 + 36;
        Z4 = i510;
        Le = i509;
        int i511 = i474 + 37;
        Z4 = i511;
        Me = i510;
        int i512 = i474 + 38;
        Z4 = i512;
        Ne = i511;
        int i513 = i474 + 39;
        Z4 = i513;
        Oe = i512;
        int i514 = i474 + 40;
        Z4 = i514;
        Pe = i513;
        int i515 = i474 + 41;
        Z4 = i515;
        Qe = i514;
        int i516 = i474 + 42;
        Z4 = i516;
        Re = i515;
        int i517 = i474 + 43;
        Z4 = i517;
        Se = i516;
        int i518 = i474 + 44;
        Z4 = i518;
        Te = i517;
        int i519 = i474 + 45;
        Z4 = i519;
        Ue = i518;
        int i520 = i474 + 46;
        Z4 = i520;
        Ve = i519;
        Z4 = i474 + 47;
        We = i520;
        int i521 = Z4;
        int i522 = i521 + 1;
        Z4 = i522;
        Xe = i521;
        int i523 = i521 + 2;
        Z4 = i523;
        Ye = i522;
        int i524 = i521 + 3;
        Z4 = i524;
        Ze = i523;
        int i525 = i521 + 4;
        Z4 = i525;
        af = i524;
        int i526 = i521 + 5;
        Z4 = i526;
        bf = i525;
        int i527 = i521 + 6;
        Z4 = i527;
        cf = i526;
        int i528 = i521 + 7;
        Z4 = i528;
        df = i527;
        int i529 = i521 + 8;
        Z4 = i529;
        ef = i528;
        int i530 = i521 + 9;
        Z4 = i530;
        ff = i529;
        int i531 = i521 + 10;
        Z4 = i531;
        gf = i530;
        int i532 = i521 + 11;
        Z4 = i532;
        hf = i531;
        int i533 = i521 + 12;
        Z4 = i533;
        jf = i532;
        int i534 = i521 + 13;
        Z4 = i534;
        kf = i533;
        int i535 = i521 + 14;
        Z4 = i535;
        lf = i534;
        int i536 = i521 + 15;
        Z4 = i536;
        mf = i535;
        int i537 = i521 + 16;
        Z4 = i537;
        nf = i536;
        int i538 = i521 + 17;
        Z4 = i538;
        of = i537;
        int i539 = i521 + 18;
        Z4 = i539;
        pf = i538;
        int i540 = i521 + 19;
        Z4 = i540;
        qf = i539;
        int i541 = i521 + 20;
        Z4 = i541;
        rf = i540;
        int i542 = i521 + 21;
        Z4 = i542;
        sf = i541;
        int i543 = i521 + 22;
        Z4 = i543;
        tf = i542;
        int i544 = i521 + 23;
        Z4 = i544;
        uf = i543;
        int i545 = i521 + 24;
        Z4 = i545;
        vf = i544;
        int i546 = i521 + 25;
        Z4 = i546;
        wf = i545;
        int i547 = i521 + 26;
        Z4 = i547;
        xf = i546;
        int i548 = i521 + 27;
        Z4 = i548;
        yf = i547;
        int i549 = i521 + 28;
        Z4 = i549;
        zf = i548;
        int i550 = i521 + 29;
        Z4 = i550;
        Af = i549;
        int i551 = i521 + 30;
        Z4 = i551;
        Bf = i550;
        int i552 = i521 + 31;
        Z4 = i552;
        Cf = i551;
        int i553 = i521 + 32;
        Z4 = i553;
        Df = i552;
        int i554 = i521 + 33;
        Z4 = i554;
        Ef = i553;
        int i555 = i521 + 34;
        Z4 = i555;
        Ff = i554;
        int i556 = i521 + 35;
        Z4 = i556;
        Gf = i555;
        int i557 = i521 + 36;
        Z4 = i557;
        Hf = i556;
        int i558 = i521 + 37;
        Z4 = i558;
        If = i557;
        int i559 = i521 + 38;
        Z4 = i559;
        Jf = i558;
        int i560 = i521 + 39;
        Z4 = i560;
        Kf = i559;
        int i561 = i521 + 40;
        Z4 = i561;
        Lf = i560;
        int i562 = i521 + 41;
        Z4 = i562;
        Mf = i561;
        int i563 = i521 + 42;
        Z4 = i563;
        Nf = i562;
        int i564 = i521 + 43;
        Z4 = i564;
        Of = i563;
        int i565 = i521 + 44;
        Z4 = i565;
        Pf = i564;
        int i566 = i521 + 45;
        Z4 = i566;
        Qf = i565;
        int i567 = i521 + 46;
        Z4 = i567;
        Rf = i566;
        Z4 = i521 + 47;
        Sf = i567;
        int i568 = Z4;
        int i569 = i568 + 1;
        Z4 = i569;
        Tf = i568;
        int i570 = i568 + 2;
        Z4 = i570;
        Uf = i569;
        int i571 = i568 + 3;
        Z4 = i571;
        Vf = i570;
        int i572 = i568 + 4;
        Z4 = i572;
        Wf = i571;
        int i573 = i568 + 5;
        Z4 = i573;
        Xf = i572;
        int i574 = i568 + 6;
        Z4 = i574;
        Yf = i573;
        int i575 = i568 + 7;
        Z4 = i575;
        Zf = i574;
        int i576 = i568 + 8;
        Z4 = i576;
        ag = i575;
        int i577 = i568 + 9;
        Z4 = i577;
        bg = i576;
        int i578 = i568 + 10;
        Z4 = i578;
        cg = i577;
        int i579 = i568 + 11;
        Z4 = i579;
        dg = i578;
        int i580 = i568 + 12;
        Z4 = i580;
        eg = i579;
        int i581 = i568 + 13;
        Z4 = i581;
        fg = i580;
        int i582 = i568 + 14;
        Z4 = i582;
        gg = i581;
        int i583 = i568 + 15;
        Z4 = i583;
        hg = i582;
        int i584 = i568 + 16;
        Z4 = i584;
        ig = i583;
        int i585 = i568 + 17;
        Z4 = i585;
        jg = i584;
        int i586 = i568 + 18;
        Z4 = i586;
        kg = i585;
        int i587 = i568 + 19;
        Z4 = i587;
        lg = i586;
        int i588 = i568 + 20;
        Z4 = i588;
        mg = i587;
        int i589 = i568 + 21;
        Z4 = i589;
        ng = i588;
        int i590 = i568 + 22;
        Z4 = i590;
        og = i589;
        int i591 = i568 + 23;
        Z4 = i591;
        pg = i590;
        int i592 = i568 + 24;
        Z4 = i592;
        qg = i591;
        int i593 = i568 + 25;
        Z4 = i593;
        rg = i592;
        int i594 = i568 + 26;
        Z4 = i594;
        sg = i593;
        int i595 = i568 + 27;
        Z4 = i595;
        tg = i594;
        int i596 = i568 + 28;
        Z4 = i596;
        ug = i595;
        int i597 = i568 + 29;
        Z4 = i597;
        vg = i596;
        int i598 = i568 + 30;
        Z4 = i598;
        wg = i597;
        int i599 = i568 + 31;
        Z4 = i599;
        xg = i598;
        int i600 = i568 + 32;
        Z4 = i600;
        yg = i599;
        int i601 = i568 + 33;
        Z4 = i601;
        zg = i600;
        int i602 = i568 + 34;
        Z4 = i602;
        Ag = i601;
        int i603 = i568 + 35;
        Z4 = i603;
        Bg = i602;
        int i604 = i568 + 36;
        Z4 = i604;
        Cg = i603;
        int i605 = i568 + 37;
        Z4 = i605;
        Dg = i604;
        int i606 = i568 + 38;
        Z4 = i606;
        Eg = i605;
        int i607 = i568 + 39;
        Z4 = i607;
        Fg = i606;
        int i608 = i568 + 40;
        Z4 = i608;
        Gg = i607;
        int i609 = i568 + 41;
        Z4 = i609;
        Hg = i608;
        int i610 = i568 + 42;
        Z4 = i610;
        Ig = i609;
        int i611 = i568 + 43;
        Z4 = i611;
        Jg = i610;
        int i612 = i568 + 44;
        Z4 = i612;
        Kg = i611;
        int i613 = i568 + 45;
        Z4 = i613;
        Lg = i612;
        int i614 = i568 + 46;
        Z4 = i614;
        Mg = i613;
        Z4 = i568 + 47;
        Ng = i614;
        int i615 = Z4;
        int i616 = i615 + 1;
        Z4 = i616;
        Og = i615;
        int i617 = i615 + 2;
        Z4 = i617;
        Pg = i616;
        int i618 = i615 + 3;
        Z4 = i618;
        Qg = i617;
        int i619 = i615 + 4;
        Z4 = i619;
        Rg = i618;
        int i620 = i615 + 5;
        Z4 = i620;
        Sg = i619;
        int i621 = i615 + 6;
        Z4 = i621;
        Tg = i620;
        int i622 = i615 + 7;
        Z4 = i622;
        Ug = i621;
        int i623 = i615 + 8;
        Z4 = i623;
        Vg = i622;
        int i624 = i615 + 9;
        Z4 = i624;
        Wg = i623;
        int i625 = i615 + 10;
        Z4 = i625;
        Xg = i624;
        int i626 = i615 + 11;
        Z4 = i626;
        Yg = i625;
        int i627 = i615 + 12;
        Z4 = i627;
        Zg = i626;
        int i628 = i615 + 13;
        Z4 = i628;
        ah = i627;
        int i629 = i615 + 14;
        Z4 = i629;
        bh = i628;
        int i630 = i615 + 15;
        Z4 = i630;
        ch = i629;
        int i631 = i615 + 16;
        Z4 = i631;
        dh = i630;
        int i632 = i615 + 17;
        Z4 = i632;
        eh = i631;
        int i633 = i615 + 18;
        Z4 = i633;
        fh = i632;
        int i634 = i615 + 19;
        Z4 = i634;
        gh = i633;
        int i635 = i615 + 20;
        Z4 = i635;
        hh = i634;
        int i636 = i615 + 21;
        Z4 = i636;
        ih = i635;
        int i637 = i615 + 22;
        Z4 = i637;
        jh = i636;
        int i638 = i615 + 23;
        Z4 = i638;
        kh = i637;
        int i639 = i615 + 24;
        Z4 = i639;
        lh = i638;
        int i640 = i615 + 25;
        Z4 = i640;
        mh = i639;
        int i641 = i615 + 26;
        Z4 = i641;
        nh = i640;
        int i642 = i615 + 27;
        Z4 = i642;
        oh = i641;
        int i643 = i615 + 28;
        Z4 = i643;
        ph = i642;
        int i644 = i615 + 29;
        Z4 = i644;
        qh = i643;
        int i645 = i615 + 30;
        Z4 = i645;
        rh = i644;
        int i646 = i615 + 31;
        Z4 = i646;
        sh = i645;
        int i647 = i615 + 32;
        Z4 = i647;
        th = i646;
        int i648 = i615 + 33;
        Z4 = i648;
        uh = i647;
        int i649 = i615 + 34;
        Z4 = i649;
        vh = i648;
        int i650 = i615 + 35;
        Z4 = i650;
        wh = i649;
        int i651 = i615 + 36;
        Z4 = i651;
        xh = i650;
        int i652 = i615 + 37;
        Z4 = i652;
        yh = i651;
        int i653 = i615 + 38;
        Z4 = i653;
        zh = i652;
        int i654 = i615 + 39;
        Z4 = i654;
        Ah = i653;
        int i655 = i615 + 40;
        Z4 = i655;
        Bh = i654;
        int i656 = i615 + 41;
        Z4 = i656;
        Ch = i655;
        int i657 = i615 + 42;
        Z4 = i657;
        Dh = i656;
        int i658 = i615 + 43;
        Z4 = i658;
        Eh = i657;
        int i659 = i615 + 44;
        Z4 = i659;
        Fh = i658;
        int i660 = i615 + 45;
        Z4 = i660;
        Gh = i659;
        int i661 = i615 + 46;
        Z4 = i661;
        Hh = i660;
        Z4 = i615 + 47;
        Ih = i661;
        int i662 = Z4;
        int i663 = i662 + 1;
        Z4 = i663;
        Jh = i662;
        int i664 = i662 + 2;
        Z4 = i664;
        Kh = i663;
        int i665 = i662 + 3;
        Z4 = i665;
        Lh = i664;
        int i666 = i662 + 4;
        Z4 = i666;
        Mh = i665;
        int i667 = i662 + 5;
        Z4 = i667;
        Nh = i666;
        int i668 = i662 + 6;
        Z4 = i668;
        Oh = i667;
        int i669 = i662 + 7;
        Z4 = i669;
        Ph = i668;
        int i670 = i662 + 8;
        Z4 = i670;
        Qh = i669;
        int i671 = i662 + 9;
        Z4 = i671;
        Rh = i670;
        int i672 = i662 + 10;
        Z4 = i672;
        Sh = i671;
        int i673 = i662 + 11;
        Z4 = i673;
        Th = i672;
        int i674 = i662 + 12;
        Z4 = i674;
        Uh = i673;
        int i675 = i662 + 13;
        Z4 = i675;
        Vh = i674;
        int i676 = i662 + 14;
        Z4 = i676;
        Wh = i675;
        int i677 = i662 + 15;
        Z4 = i677;
        Xh = i676;
        int i678 = i662 + 16;
        Z4 = i678;
        Yh = i677;
        int i679 = i662 + 17;
        Z4 = i679;
        Zh = i678;
        int i680 = i662 + 18;
        Z4 = i680;
        ai = i679;
        int i681 = i662 + 19;
        Z4 = i681;
        bi = i680;
        int i682 = i662 + 20;
        Z4 = i682;
        ci = i681;
        int i683 = i662 + 21;
        Z4 = i683;
        di = i682;
        int i684 = i662 + 22;
        Z4 = i684;
        ei = i683;
        int i685 = i662 + 23;
        Z4 = i685;
        fi = i684;
        int i686 = i662 + 24;
        Z4 = i686;
        gi = i685;
        int i687 = i662 + 25;
        Z4 = i687;
        hi = i686;
        int i688 = i662 + 26;
        Z4 = i688;
        ii = i687;
        int i689 = i662 + 27;
        Z4 = i689;
        ji = i688;
        int i690 = i662 + 28;
        Z4 = i690;
        ki = i689;
        int i691 = i662 + 29;
        Z4 = i691;
        li = i690;
        int i692 = i662 + 30;
        Z4 = i692;
        mi = i691;
        int i693 = i662 + 31;
        Z4 = i693;
        ni = i692;
        int i694 = i662 + 32;
        Z4 = i694;
        oi = i693;
        int i695 = i662 + 33;
        Z4 = i695;
        pi = i694;
        int i696 = i662 + 34;
        Z4 = i696;
        qi = i695;
        int i697 = i662 + 35;
        Z4 = i697;
        ri = i696;
        int i698 = i662 + 36;
        Z4 = i698;
        si = i697;
        int i699 = i662 + 37;
        Z4 = i699;
        ti = i698;
        int i700 = i662 + 38;
        Z4 = i700;
        ui = i699;
        int i701 = i662 + 39;
        Z4 = i701;
        vi = i700;
        int i702 = i662 + 40;
        Z4 = i702;
        wi = i701;
        int i703 = i662 + 41;
        Z4 = i703;
        xi = i702;
        int i704 = i662 + 42;
        Z4 = i704;
        yi = i703;
        int i705 = i662 + 43;
        Z4 = i705;
        zi = i704;
        int i706 = i662 + 44;
        Z4 = i706;
        Ai = i705;
        int i707 = i662 + 45;
        Z4 = i707;
        Bi = i706;
        int i708 = i662 + 46;
        Z4 = i708;
        Ci = i707;
        Z4 = i662 + 47;
        Di = i708;
        int i709 = Z4;
        int i710 = i709 + 1;
        Z4 = i710;
        Ei = i709;
        int i711 = i709 + 2;
        Z4 = i711;
        Fi = i710;
        int i712 = i709 + 3;
        Z4 = i712;
        Gi = i711;
        int i713 = i709 + 4;
        Z4 = i713;
        Hi = i712;
        int i714 = i709 + 5;
        Z4 = i714;
        Ii = i713;
        int i715 = i709 + 6;
        Z4 = i715;
        Ji = i714;
        int i716 = i709 + 7;
        Z4 = i716;
        Ki = i715;
        int i717 = i709 + 8;
        Z4 = i717;
        Li = i716;
        int i718 = i709 + 9;
        Z4 = i718;
        Mi = i717;
        int i719 = i709 + 10;
        Z4 = i719;
        Ni = i718;
        int i720 = i709 + 11;
        Z4 = i720;
        Oi = i719;
        int i721 = i709 + 12;
        Z4 = i721;
        Pi = i720;
        int i722 = i709 + 13;
        Z4 = i722;
        Qi = i721;
        int i723 = i709 + 14;
        Z4 = i723;
        Ri = i722;
        int i724 = i709 + 15;
        Z4 = i724;
        Si = i723;
        int i725 = i709 + 16;
        Z4 = i725;
        Ti = i724;
        int i726 = i709 + 17;
        Z4 = i726;
        Ui = i725;
        int i727 = i709 + 18;
        Z4 = i727;
        Vi = i726;
        int i728 = i709 + 19;
        Z4 = i728;
        Wi = i727;
        int i729 = i709 + 20;
        Z4 = i729;
        Xi = i728;
        int i730 = i709 + 21;
        Z4 = i730;
        Yi = i729;
        int i731 = i709 + 22;
        Z4 = i731;
        Zi = i730;
        int i732 = i709 + 23;
        Z4 = i732;
        aj = i731;
        int i733 = i709 + 24;
        Z4 = i733;
        bj = i732;
        int i734 = i709 + 25;
        Z4 = i734;
        cj = i733;
        int i735 = i709 + 26;
        Z4 = i735;
        dj = i734;
        int i736 = i709 + 27;
        Z4 = i736;
        ej = i735;
        int i737 = i709 + 28;
        Z4 = i737;
        fj = i736;
        int i738 = i709 + 29;
        Z4 = i738;
        gj = i737;
        int i739 = i709 + 30;
        Z4 = i739;
        hj = i738;
        int i740 = i709 + 31;
        Z4 = i740;
        ij = i739;
        int i741 = i709 + 32;
        Z4 = i741;
        jj = i740;
        int i742 = i709 + 33;
        Z4 = i742;
        kj = i741;
        int i743 = i709 + 34;
        Z4 = i743;
        lj = i742;
        int i744 = i709 + 35;
        Z4 = i744;
        mj = i743;
        int i745 = i709 + 36;
        Z4 = i745;
        nj = i744;
        int i746 = i709 + 37;
        Z4 = i746;
        oj = i745;
        int i747 = i709 + 38;
        Z4 = i747;
        pj = i746;
        int i748 = i709 + 39;
        Z4 = i748;
        qj = i747;
        int i749 = i709 + 40;
        Z4 = i749;
        rj = i748;
        int i750 = i709 + 41;
        Z4 = i750;
        sj = i749;
        int i751 = i709 + 42;
        Z4 = i751;
        tj = i750;
        int i752 = i709 + 43;
        Z4 = i752;
        uj = i751;
        int i753 = i709 + 44;
        Z4 = i753;
        vj = i752;
        int i754 = i709 + 45;
        Z4 = i754;
        wj = i753;
        int i755 = i709 + 46;
        Z4 = i755;
        xj = i754;
        Z4 = i709 + 47;
        yj = i755;
        int i756 = Z4;
        int i757 = i756 + 1;
        Z4 = i757;
        zj = i756;
        int i758 = i756 + 2;
        Z4 = i758;
        Aj = i757;
        int i759 = i756 + 3;
        Z4 = i759;
        Bj = i758;
        int i760 = i756 + 4;
        Z4 = i760;
        Cj = i759;
        int i761 = i756 + 5;
        Z4 = i761;
        Dj = i760;
        int i762 = i756 + 6;
        Z4 = i762;
        Ej = i761;
        int i763 = i756 + 7;
        Z4 = i763;
        Fj = i762;
        int i764 = i756 + 8;
        Z4 = i764;
        Gj = i763;
        int i765 = i756 + 9;
        Z4 = i765;
        Hj = i764;
        int i766 = i756 + 10;
        Z4 = i766;
        Ij = i765;
        int i767 = i756 + 11;
        Z4 = i767;
        Jj = i766;
        int i768 = i756 + 12;
        Z4 = i768;
        Kj = i767;
        int i769 = i756 + 13;
        Z4 = i769;
        Lj = i768;
        int i770 = i756 + 14;
        Z4 = i770;
        Mj = i769;
        int i771 = i756 + 15;
        Z4 = i771;
        Nj = i770;
        int i772 = i756 + 16;
        Z4 = i772;
        Oj = i771;
        int i773 = i756 + 17;
        Z4 = i773;
        Pj = i772;
        int i774 = i756 + 18;
        Z4 = i774;
        Qj = i773;
        int i775 = i756 + 19;
        Z4 = i775;
        Rj = i774;
        int i776 = i756 + 20;
        Z4 = i776;
        Sj = i775;
        int i777 = i756 + 21;
        Z4 = i777;
        Tj = i776;
        int i778 = i756 + 22;
        Z4 = i778;
        Uj = i777;
        int i779 = i756 + 23;
        Z4 = i779;
        Vj = i778;
        int i780 = i756 + 24;
        Z4 = i780;
        Wj = i779;
        int i781 = i756 + 25;
        Z4 = i781;
        Xj = i780;
        int i782 = i756 + 26;
        Z4 = i782;
        Yj = i781;
        int i783 = i756 + 27;
        Z4 = i783;
        Zj = i782;
        int i784 = i756 + 28;
        Z4 = i784;
        ak = i783;
        int i785 = i756 + 29;
        Z4 = i785;
        bk = i784;
        int i786 = i756 + 30;
        Z4 = i786;
        ck = i785;
        int i787 = i756 + 31;
        Z4 = i787;
        dk = i786;
        int i788 = i756 + 32;
        Z4 = i788;
        ek = i787;
        int i789 = i756 + 33;
        Z4 = i789;
        fk = i788;
        int i790 = i756 + 34;
        Z4 = i790;
        gk = i789;
        int i791 = i756 + 35;
        Z4 = i791;
        hk = i790;
        int i792 = i756 + 36;
        Z4 = i792;
        ik = i791;
        int i793 = i756 + 37;
        Z4 = i793;
        jk = i792;
        kk = new int[]{i784, i785, i786, i787, i788, i789, i790, i791, i792};
        int i794 = i756 + 38;
        Z4 = i794;
        lk = i793;
        int i795 = i756 + 39;
        Z4 = i795;
        mk = i794;
        int i796 = i756 + 40;
        Z4 = i796;
        nk = i795;
        int i797 = i756 + 41;
        Z4 = i797;
        ok = i796;
        int i798 = i756 + 42;
        Z4 = i798;
        pk = i797;
        int i799 = i756 + 43;
        Z4 = i799;
        qk = i798;
        int i800 = i756 + 44;
        Z4 = i800;
        rk = i799;
        int i801 = i756 + 45;
        Z4 = i801;
        sk = i800;
        Z4 = i756 + 46;
        tk = i801;
        int i802 = Z4;
        int i803 = i802 + 1;
        Z4 = i803;
        uk = i802;
        int i804 = i802 + 2;
        Z4 = i804;
        vk = i803;
        int i805 = i802 + 3;
        Z4 = i805;
        wk = i804;
        int i806 = i802 + 4;
        Z4 = i806;
        xk = i805;
        int i807 = i802 + 5;
        Z4 = i807;
        yk = i806;
        int i808 = i802 + 6;
        Z4 = i808;
        zk = i807;
        int i809 = i802 + 7;
        Z4 = i809;
        Ak = i808;
        int i810 = i802 + 8;
        Z4 = i810;
        Bk = i809;
        int i811 = i802 + 9;
        Z4 = i811;
        Ck = i810;
        int i812 = i802 + 10;
        Z4 = i812;
        Dk = i811;
        int i813 = i802 + 11;
        Z4 = i813;
        Ek = i812;
        int i814 = i802 + 12;
        Z4 = i814;
        Fk = i813;
        int i815 = i802 + 13;
        Z4 = i815;
        Gk = i814;
        int i816 = i802 + 14;
        Z4 = i816;
        Hk = i815;
        int i817 = i802 + 15;
        Z4 = i817;
        Ik = i816;
        int i818 = i802 + 16;
        Z4 = i818;
        Jk = i817;
        int i819 = i802 + 17;
        Z4 = i819;
        Kk = i818;
        int i820 = i802 + 18;
        Z4 = i820;
        Lk = i819;
        int i821 = i802 + 19;
        Z4 = i821;
        Mk = i820;
        int i822 = i802 + 20;
        Z4 = i822;
        Nk = i821;
        int i823 = i802 + 21;
        Z4 = i823;
        Ok = i822;
        int i824 = i802 + 22;
        Z4 = i824;
        Pk = i823;
        int i825 = i802 + 23;
        Z4 = i825;
        Qk = i824;
        int i826 = i802 + 24;
        Z4 = i826;
        Rk = i825;
        int i827 = i802 + 25;
        Z4 = i827;
        Sk = i826;
        int i828 = i802 + 26;
        Z4 = i828;
        Tk = i827;
        int i829 = i802 + 27;
        Z4 = i829;
        Uk = i828;
        int i830 = i802 + 28;
        Z4 = i830;
        Vk = i829;
        int i831 = i802 + 29;
        Z4 = i831;
        Wk = i830;
        int i832 = i802 + 30;
        Z4 = i832;
        Xk = i831;
        int i833 = i802 + 31;
        Z4 = i833;
        Yk = i832;
        int i834 = i802 + 32;
        Z4 = i834;
        Zk = i833;
        int i835 = i802 + 33;
        Z4 = i835;
        al = i834;
        int i836 = i802 + 34;
        Z4 = i836;
        bl = i835;
        int i837 = i802 + 35;
        Z4 = i837;
        cl = i836;
        int i838 = i802 + 36;
        Z4 = i838;
        dl = i837;
        int i839 = i802 + 37;
        Z4 = i839;
        el = i838;
        int i840 = i802 + 38;
        Z4 = i840;
        fl = i839;
        int i841 = i802 + 39;
        Z4 = i841;
        gl = i840;
        int i842 = i802 + 40;
        Z4 = i842;
        hl = i841;
        int i843 = i802 + 41;
        Z4 = i843;
        il = i842;
        int i844 = i802 + 42;
        Z4 = i844;
        jl = i843;
        int i845 = i802 + 43;
        Z4 = i845;
        kl = i844;
        int i846 = i802 + 44;
        Z4 = i846;
        ll = i845;
        int i847 = i802 + 45;
        Z4 = i847;
        ml = i846;
        int i848 = i802 + 46;
        Z4 = i848;
        nl = i847;
        Z4 = i802 + 47;
        ol = i848;
        int i849 = Z4;
        int i850 = i849 + 1;
        Z4 = i850;
        pl = i849;
        ql = new int[]{i839};
        int i851 = i849 + 2;
        Z4 = i851;
        rl = i850;
        int i852 = i849 + 3;
        Z4 = i852;
        sl = i851;
        int i853 = i849 + 4;
        Z4 = i853;
        tl = i852;
        int i854 = i849 + 5;
        Z4 = i854;
        ul = i853;
        int i855 = i849 + 6;
        Z4 = i855;
        vl = i854;
        int i856 = i849 + 7;
        Z4 = i856;
        wl = i855;
        int i857 = i849 + 8;
        Z4 = i857;
        xl = i856;
        int i858 = i849 + 9;
        Z4 = i858;
        yl = i857;
        int i859 = i849 + 10;
        Z4 = i859;
        zl = i858;
        int i860 = i849 + 11;
        Z4 = i860;
        Al = i859;
        int i861 = i849 + 12;
        Z4 = i861;
        Bl = i860;
        int i862 = i849 + 13;
        Z4 = i862;
        Cl = i861;
        int i863 = i849 + 14;
        Z4 = i863;
        Dl = i862;
        int i864 = i849 + 15;
        Z4 = i864;
        El = i863;
        int i865 = i849 + 16;
        Z4 = i865;
        Fl = i864;
        int i866 = i849 + 17;
        Z4 = i866;
        Gl = i865;
        int i867 = i849 + 18;
        Z4 = i867;
        Hl = i866;
        int i868 = i849 + 19;
        Z4 = i868;
        Il = i867;
        int i869 = i849 + 20;
        Z4 = i869;
        Jl = i868;
        int i870 = i849 + 21;
        Z4 = i870;
        Kl = i869;
        int i871 = i849 + 22;
        Z4 = i871;
        Ll = i870;
        int i872 = i849 + 23;
        Z4 = i872;
        Ml = i871;
        int i873 = i849 + 24;
        Z4 = i873;
        Nl = i872;
        int i874 = i849 + 25;
        Z4 = i874;
        Ol = i873;
        int i875 = i849 + 26;
        Z4 = i875;
        Pl = i874;
        int i876 = i849 + 27;
        Z4 = i876;
        Ql = i875;
        int i877 = i849 + 28;
        Z4 = i877;
        Rl = i876;
        int i878 = i849 + 29;
        Z4 = i878;
        Sl = i877;
        int i879 = i849 + 30;
        Z4 = i879;
        Tl = i878;
        Z4 = i849 + 31;
        Ul = i879;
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
        Zl = tpf.b();
        int i880 = X5;
        sparseIntArray.put(i857, i880);
        int i881 = U6;
        sparseIntArray.put(i858, i881);
        sparseIntArray.put(i860, i881);
        sparseIntArray.put(tj, Li);
        sparseIntArray.put(vj, k7);
        sparseIntArray.put(Ua, nc);
        int i882 = xi;
        sparseIntArray.put(i859, i882);
        sparseIntArray.put(yi, i882);
        sparseIntArray.put(V5, i881);
        int i883 = W5;
        int i884 = t6;
        sparseIntArray.put(i883, i884);
        sparseIntArray.put(Dd, zi);
        int i885 = Ed;
        int i886 = Lb;
        sparseIntArray.put(i885, i886);
        sparseIntArray.put(Mb, i886);
        sparseIntArray.put(Wd, Yd);
        sparseIntArray.put(Xd, Zd);
        sparseIntArray.put(Dj, Cj);
        sparseIntArray.put(ge, fe);
        sparseIntArray.put(ic, hc);
        sparseIntArray.put(uf, Bf);
        sparseIntArray.put(Zi, Wi);
        sparseIntArray.put(Fi, i882);
        sparseIntArray.put(Z6, i884);
        sparseIntArray.put(fd, la);
        sparseIntArray.put(oa, i880);
        sparseIntArray.put(Ab, lb);
        sparseIntArray.put(gd, Oc);
        sparseIntArray.put(Bb, mb);
        SparseIntArray sparseIntArray2 = am;
        sparseIntArray2.put(G5, i881);
        sparseIntArray2.put(H5, C9);
        sparseIntArray2.put(Mi, I9);
        sparseIntArray2.put(ui, i881);
        sparseIntArray2.put(ia, ea);
        sparseIntArray2.put(N8, h6);
        int i887 = o6;
        int i888 = C6;
        sparseIntArray2.put(i887, i888);
        sparseIntArray2.put(p6, i888);
        sparseIntArray2.put(oj, bg);
        int i889 = pj;
        int i890 = ag;
        sparseIntArray2.put(i889, i890);
        sparseIntArray2.put(qj, i890);
        int i891 = Y5;
        int i892 = X5;
        sparseIntArray2.put(i891, i892);
        sparseIntArray2.put(Z5, i892);
        sparseIntArray2.put(I6, G6);
        sparseIntArray2.put(J6, H6);
        sparseIntArray2.put(K6, i892);
        sparseIntArray2.put(L6, i892);
        sparseIntArray2.put(a6, i892);
        sparseIntArray2.put(B7, v7);
        sparseIntArray2.put(C7, w7);
        int i893 = M6;
        int i894 = c6;
        sparseIntArray2.put(i893, i894);
        sparseIntArray2.put(N6, i894);
        sparseIntArray2.put(d6, i894);
        int i895 = zf;
        int i896 = yf;
        sparseIntArray2.put(i895, i896);
        sparseIntArray2.put(vf, i896);
        sparseIntArray2.put(Gf, k6);
        sparseIntArray2.put(Cf, Af);
        int i897 = rj;
        int i898 = Bf;
        sparseIntArray2.put(i897, i898);
        sparseIntArray2.put(sj, zj);
        sparseIntArray2.put(I5, i898);
        sparseIntArray2.put(J5, i896);
        SparseIntArray sparseIntArray3 = am;
        sparseIntArray3.put(K5, i896);
        int i899 = L5;
        int i900 = A6;
        sparseIntArray3.put(i899, i900);
        sparseIntArray3.put(ib, hf);
        sparseIntArray3.put(jb, i900);
        int i901 = M5;
        int i902 = v5;
        sparseIntArray3.put(i901, i902);
        sparseIntArray3.put(N5, i902);
        sparseIntArray3.put(O5, w5);
        sparseIntArray3.put(P5, wf);
        sparseIntArray3.put(G8, m8);
        int i903 = H8;
        int i904 = n8;
        sparseIntArray3.put(i903, i904);
        sparseIntArray3.put(I8, p8);
        sparseIntArray3.put(J8, i900);
        sparseIntArray3.put(K8, w8);
        sparseIntArray3.put(L8, x8);
        int i905 = c9;
        int i906 = a9;
        sparseIntArray3.put(i905, i906);
        int i907 = g9;
        int i908 = e9;
        sparseIntArray3.put(i907, i908);
        sparseIntArray3.put(S8, R8);
        sparseIntArray3.put(f9, i908);
        sparseIntArray3.put(h9, i908);
        sparseIntArray3.put(b9, i906);
        int i909 = G7;
        int i910 = P8;
        sparseIntArray3.put(i909, i910);
        int i911 = W8;
        int i912 = J9;
        sparseIntArray3.put(i911, i912);
        sparseIntArray3.put(X8, i910);
        int i913 = Y8;
        int i914 = I9;
        sparseIntArray3.put(i913, i914);
        sparseIntArray3.put(Z8, i914);
        sparseIntArray3.put(z8, D5);
        sparseIntArray3.put(d7, i910);
        int i915 = ja;
        int i916 = v8;
        sparseIntArray3.put(i915, i916);
        int i917 = ka;
        int i918 = mj;
        sparseIntArray3.put(i917, i918);
        sparseIntArray3.put(tb, i918);
        SparseIntArray sparseIntArray4 = am;
        int i919 = C8;
        int i920 = u8;
        sparseIntArray4.put(i919, i920);
        sparseIntArray4.put(D8, i916);
        sparseIntArray4.put(E8, i920);
        sparseIntArray4.put(F8, i904);
        sparseIntArray4.put(ki, b8);
        sparseIntArray4.put(G9, Y7);
        sparseIntArray4.put(xc, we);
        sparseIntArray4.put(B8, U6);
        int i921 = U9;
        int i922 = d5;
        sparseIntArray4.put(i921, i922);
        sparseIntArray4.put(V9, qd);
        sparseIntArray4.put(W9, i922);
        sparseIntArray4.put(X9, W6);
        sparseIntArray4.put(M8, m8);
        sparseIntArray4.put(p9, o9);
        sparseIntArray4.put(wb, ub);
        sparseIntArray4.put(xb, vb);
        sparseIntArray4.put(L9, i910);
        sparseIntArray4.put(M9, i912);
        sparseIntArray4.put(H7, E7);
        sparseIntArray4.put(Ai, zi);
        int i923 = Q5;
        int i924 = Bj;
        sparseIntArray4.put(i923, i924);
        sparseIntArray4.put(R5, i924);
        sparseIntArray4.put(dj, i922);
        int i925 = ej;
        int i926 = n6;
        sparseIntArray4.put(i925, i926);
        sparseIntArray4.put(fj, b5);
        sparseIntArray4.put(gj, c5);
        sparseIntArray4.put(Xi, i926);
        sparseIntArray4.put(aj, q6);
        int i927 = Gc;
        int i928 = xe;
        sparseIntArray4.put(i927, i928);
        SparseIntArray sparseIntArray5 = am;
        sparseIntArray5.put(fg, i928);
        int i929 = gg;
        sparseIntArray5.put(i929, He);
        sparseIntArray5.put(Hc, i929);
        int i930 = Y9;
        int i931 = ha;
        sparseIntArray5.put(i930, i931);
        sparseIntArray5.put(Z9, i931);
        int i932 = aa;
        int i933 = ea;
        sparseIntArray5.put(i932, i933);
        sparseIntArray5.put(ba, i933);
        sparseIntArray5.put(ig, M5);
        sparseIntArray5.put(Q9, v5);
        sparseIntArray5.put(i7, g6);
        sparseIntArray5.put(ni, s6);
        int i934 = oi;
        int i935 = F6;
        sparseIntArray5.put(i934, i935);
        sparseIntArray5.put(pi, i935);
        sparseIntArray5.put(qi, c6);
        sparseIntArray5.put(ga, fa);
        int i936 = Ad;
        int i937 = f8;
        sparseIntArray5.put(i936, i937);
        sparseIntArray5.put(Kc, i937);
        sparseIntArray5.put(Zb, dc);
        sparseIntArray5.put(ac, Yb);
        int i938 = t7;
        int i939 = X5;
        sparseIntArray5.put(i938, i939);
        int i940 = S5;
        int i941 = I7;
        sparseIntArray5.put(i940, i941);
        sparseIntArray5.put(lk, Te);
        sparseIntArray5.put(Dc, yc);
        sparseIntArray5.put(qk, lb);
        sparseIntArray5.put(rk, Qc);
        int i942 = nk;
        sparseIntArray5.put(i942, vd);
        sparseIntArray5.put(mk, Ib);
        sparseIntArray5.put(ok, i939);
        SparseIntArray sparseIntArray6 = am;
        sparseIntArray6.put(pk, i939);
        sparseIntArray6.put(T5, Sh);
        sparseIntArray6.put(Mk, O8);
        sparseIntArray6.put(Nk, a9);
        sparseIntArray6.put(F7, E7);
        sparseIntArray6.put(P7, i941);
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
        int i943 = Yj;
        int i944 = ik;
        sparseIntArray6.put(i943, i944);
        sparseIntArray6.put(Xj, i944);
        sparseIntArray6.put(Zj, jk);
        int i945 = fb;
        int i946 = U6;
        sparseIntArray6.put(i945, i946);
        sparseIntArray6.put(gb, i942);
        int i947 = Yh;
        sparseIntArray6.put(i947, Y6);
        int i948 = Zh;
        int i949 = X6;
        sparseIntArray6.put(i948, i949);
        sparseIntArray6.put(al, i947);
        int i950 = bl;
        int i951 = Zk;
        sparseIntArray6.put(i950, i951);
        SparseIntArray sparseIntArray7 = am;
        sparseIntArray7.put(cl, i948);
        sparseIntArray7.put(dl, i948);
        sparseIntArray7.put(hl, i951);
        int i952 = El;
        int i953 = A6;
        sparseIntArray7.put(i952, i953);
        sparseIntArray7.put(Dl, i946);
        sparseIntArray7.put(Cl, i953);
        sparseIntArray7.put(Fl, Ie);
        sparseIntArray7.put(Gl, Fe);
        int i954 = Hl;
        int i955 = b5;
        sparseIntArray7.put(i954, i955);
        sparseIntArray7.put(Il, i955);
        int i956 = Jl;
        int i957 = Je;
        sparseIntArray7.put(i956, i957);
        sparseIntArray7.put(Kl, i957);
        sparseIntArray7.put(Ll, i953);
        sparseIntArray7.put(u8, i953);
        sparseIntArray7.put(Pl, i953);
        sparseIntArray7.put(ei, i953);
        sparseIntArray7.put(Ql, i957);
        int i958 = Rl;
        sparseIntArray7.put(i958, k6);
        sparseIntArray7.put(Sl, c5);
        sparseIntArray7.put(Tl, i949);
        sparseIntArray7.put(Ul, dk);
        sparseIntArray7.put(lg, Pc);
        int i959 = mg;
        int i960 = xi;
        sparseIntArray7.put(i959, i960);
        int i961 = ng;
        int i962 = zi;
        sparseIntArray7.put(i961, i962);
        int i963 = og;
        int i964 = Bi;
        sparseIntArray7.put(i963, i964);
        int i965 = rg;
        int i966 = c8;
        sparseIntArray7.put(i965, i966);
        int i967 = ug;
        int i968 = f8;
        sparseIntArray7.put(i967, i968);
        sparseIntArray7.put(xg, i958);
        sparseIntArray7.put(Ag, Qc);
        sparseIntArray7.put(Bg, i960);
        sparseIntArray7.put(Cg, i962);
        sparseIntArray7.put(Dg, i964);
        sparseIntArray7.put(Gg, i966);
        sparseIntArray7.put(Jg, i968);
        am.put(Mg, i958);
        int i969 = 0;
        while (true) {
            int[] iArr = j8;
            if (i969 >= iArr.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr[i969]));
            i969++;
        }
        int i970 = 0;
        while (true) {
            int[] iArr2 = k8;
            if (i970 >= iArr2.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr2[i970]));
            i970++;
        }
        int i971 = 0;
        while (true) {
            int[] iArr3 = l8;
            if (i971 >= iArr3.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr3[i971]));
            i971++;
        }
        int i972 = 0;
        while (true) {
            int[] iArr4 = kk;
            int length = iArr4.length;
            hashSet = bm;
            if (i972 >= length) {
                break;
            }
            hashSet.add(Integer.valueOf(iArr4[i972]));
            i972++;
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
        k8c k8cVar3 = new k8c();
        k8cVar3.a = "Blue";
        k8cVar3.d = "bluebubbles.attheme";
        k8cVar3.P = -6963476;
        k8cVar3.U = -1;
        k8cVar3.V = -3086593;
        k8cVar3.W = true;
        k8cVar3.c0 = n;
        k8cVar3.Z = (byte) 1;
        k8cVar3.t(new int[]{-10972987, -14444461, -3252606, -8428605, -14380627, -14050257, -7842636, -13464881, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-4660851, -328756, -1572, -4108434, -3031781, -1335, -198952, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -853047, -264993, 0, 0, -135756, -198730, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -2104672, -937328, -2637335, -2639714, -1270157, -3428124, -6570777, -7223828, -6567550, -1793599, -1855875, -4674838, -1336199, -2900876, -6247730}, new int[]{0, -4532067, -1257580, -1524266, -1646910, -1519483, -1324823, -4138509, -4202516, -2040429, -1458474, -1256030, -3814930, -1000039, -1450082, -3485987}, new int[]{0, -1909081, -1592444, -2969879, -2439762, -1137033, -2119471, -6962197, -4857383, -4270699, -3364639, -2117514, -5000734, -1598028, -2045813, -5853742}, new int[]{0, -6371440, -1319256, -1258616, -1712961, -1186647, -1193816, -4467224, -4203544, -3023977, -1061929, -1255788, -2113811, -806526, -1715305, -3485976}, new int[]{99, 9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "lp0prF8ISFAEAAAA_p385_CvG0w", "heptcj-hSVACAAAAC9RrMzOa-cs", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "dhf9pceaQVACAAAAbzdVo4SCiZA", "Ujx2TFcJSVACAAAARJ4vLa50MkM", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{0, j38.J2, 45, 0, 45, j38.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 52, 46, 57, 45, 64, 52, 35, 36, 41, 50, 50, 35, 38, 37, 30});
        J1(k8cVar3);
        L = k8cVar3;
        K = k8cVar3;
        arrayList.add(k8cVar3);
        hashMap.put("Blue", k8cVar3);
        k8c k8cVar4 = new k8c();
        k8cVar4.a = "Dark Blue";
        k8cVar4.d = "darkblue.attheme";
        k8cVar4.P = -10523006;
        k8cVar4.U = -9009508;
        k8cVar4.V = -8214301;
        k8cVar4.Z = (byte) 3;
        k8cVar4.t(new int[]{-7177260, -9860357, -14440464, -8687151, -9848491, -14053142, -9403671, -10044691, -13203974, -12138259, -10179489, -1344335, -1142742, -6127120, -2931932, -1131212, -8417365, -13270557}, new int[]{-6464359, -10267323, -13532789, -5413850, -11898828, -13410942, -13215889, -10914461, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-10465880, -9937588, -14983040, -6736562, -14197445, -13534568, -13144441, -10587280, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-14213586, -15263198, -16310753, -15724781, -15853551, -16051428, -14868183, -14668758, -15854566, -15326427, -15327979, -14411490, -14345453, -14738135, -14543346, -14212843, -15263205, -15854566}, new int[]{-15659501, -14277074, -15459034, -14542297, -14735336, -15129808, -15591910, -15459810, -15260623, -15853800, -15259879, -14477540, -14674936, -15461604, -13820650, -15067635, -14605528, -15260623}, new int[]{-13951445, -15395557, -15985382, -15855853, -16050417, -15525854, -15260627, -15327189, -15788258, -14799314, -15458796, -13952727, -13754603, -14081231, -14478324, -14081004, -15197667, -15788258}, new int[]{-15330777, -15066858, -15915220, -14213847, -15262439, -15260879, -15657695, -16443625, -15459285, -15589601, -14932454, -14740451, -15002870, -15264997, -13821660, -14805234, -14605784, -15459285}, new int[]{11, 12, 13, 14, 15, 16, 17, 18, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new String[]{"O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "dk_wwlghOFACAAAAfz9xrxi6euw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "kO4jyq55SFABAAAA0WEpcLfahXk", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "9GcNVISdSVADAAAAUcw5BYjELW4", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "9ShF73d1MFIIAAAAjWnm8_ZMe8Q", "3rX-PaKbSFACAAAAEiHNvcEm6X4", "dk_wwlghOFACAAAAfz9xrxi6euw", "fqv01SQemVIBAAAApND8LDRUhRU"}, new int[]{j38.B3, 45, j38.B3, j38.S1, 45, j38.B3, 45, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{40, 40, 31, 50, 25, 34, 35, 35, 38, 29, 24, 34, 34, 31, 29, 37, 21, 38});
        J1(k8cVar4);
        arrayList.add(k8cVar4);
        J = k8cVar4;
        hashMap.put("Dark Blue", k8cVar4);
        k8c k8cVar5 = new k8c();
        k8cVar5.a = "Arctic Blue";
        k8cVar5.d = "arctic.attheme";
        k8cVar5.P = -1971728;
        k8cVar5.U = -1;
        k8cVar5.V = -9657877;
        k8cVar5.Z = (byte) 5;
        k8cVar5.t(new int[]{-12537374, -12472227, -3240928, -11033621, -2194124, -3382903, -13332245, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-13525046, -14113959, -7579073, -13597229, -3581840, -8883763, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-11616542, -9716647, -6400452, -12008744, -2592697, -4297041, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-3808528, -2433367, -2700891, -1838093, -1120848, -1712148, -2037779, -4202261, -4005713, -1058332, -925763, -1975316, -1189672, -1318451, -2302235}, new int[]{-1510157, -4398164, -1647697, -3610898, -1130838, -1980692, -4270093, -4202261, -3415654, -1259815, -1521765, -4341268, -1127744, -1318219, -3945761}, new int[]{-4924688, -3283031, -1523567, -2494477, -1126510, -595210, -2037517, -3478548, -4661623, -927514, -796762, -2696971, -1188403, -1319735, -1577487}, new int[]{-3149585, -5714021, -1978209, -4925720, -1134713, -1718833, -3613709, -5317397, -3218014, -999207, -2116466, -4343054, -931397, -1583186, -3815718}, new int[]{9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"MIo6r0qGSFAFAAAAtL8TsDzNX60", "dhf9pceaQVACAAAAbzdVo4SCiZA", "fqv01SQemVIBAAAApND8LDRUhRU", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "pgJfpFNRSFABAAAACDT8s5sEjfc", "ptuUd96JSFACAAAATobI23sPpz0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "9iklpvIPQVABAAAAORQXKur_Eyc", "F5oWoCs7QFACAAAAgf2bD_mg8Bw"}, new int[]{j38.l5, j38.l5, j38.B3, j38.l5, 0, j38.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{50, 50, 58, 47, 46, 50, 49, 46, 51, 50, 49, 34, 54, 50, 40});
        J1(k8cVar5);
        arrayList.add(k8cVar5);
        hashMap.put("Arctic Blue", k8cVar5);
        k8c k8cVar6 = new k8c();
        k8cVar6.a = "Day";
        k8cVar6.d = "day.attheme";
        k8cVar6.P = -1;
        k8cVar6.U = -1315084;
        k8cVar6.V = -8604930;
        k8cVar6.Z = (byte) 2;
        k8cVar6.t(new int[]{-11099447, -3379581, -3109305, -3382174, -7963438, -11759137, -11029287, -11226775, -2506945, -3382174, -3379581, -6587438, -2649788, -8681301}, new int[]{-10125092, -9671214, -3451775, -3978678, -10711329, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-12664362, -3642988, -2383569, -3109317, -11422261, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, null, null, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "", "", "", "", "", "", "", "", "", "", "", "", ""}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        J1(k8cVar6);
        arrayList.add(k8cVar6);
        hashMap.put("Day", k8cVar6);
        k8c k8cVar7 = new k8c();
        k8cVar7.a = "Night";
        k8cVar7.d = "night.attheme";
        k8cVar7.P = -11315623;
        k8cVar7.U = -9143676;
        k8cVar7.V = -9067802;
        k8cVar7.Z = (byte) 4;
        k8cVar7.t(new int[]{-9781697, -7505693, -2204034, -10913816, -2375398, -12678921, -11881005, -11880383, -2534026, -1934037, -7115558, -3128522, -1528292, -8812381}, new int[]{-7712108, -4953061, -5288081, -14258547, -9154889, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-9939525, -5948598, -10335844, -13659747, -14054507, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-15330532, -14806760, -15791344, -16184308, -16313063, -15921641, -15656164, -15986420, -15856883, -14871025, -16185078, -14937584, -14869736, -15855598}, new int[]{-14673881, -15724781, -15002342, -15458526, -15987697, -16184820, -16118258, -16250616, -15067624, -15527923, -14804447, -15790836, -15987960, -16316665}, new int[]{-15856877, -14608861, -15528430, -15921391, -15722209, -15197144, -15458015, -15591406, -15528431, -15068401, -16053749, -15594229, -15395825, -15724012}, new int[]{-14804694, -15658986, -14609382, -15656421, -16118509, -15855854, -16315381, -16052981, -14544354, -15791092, -15659241, -16316922, -15988214, -16185077}, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"YIxYGEALQVADAAAAA3QbEH0AowY", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "O-wmAfBPSFADAAAA4zINVfD_bro", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "ptuUd96JSFACAAAATobI23sPpz0", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "Nl8Pg2rBQVACAAAA25Lxtb8SDp0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "9GcNVISdSVADAAAAUcw5BYjELW4", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{45, j38.S1, 0, j38.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{34, 47, 52, 48, 54, 50, 37, 56, 48, 49, 40, 64, 38, 48});
        J1(k8cVar7);
        arrayList.add(k8cVar7);
        hashMap.put("Night", k8cVar7);
        String str = null;
        String string = sharedPreferences.getString("themes2", null);
        if (sharedPreferences.getInt("remote_version", 0) == 1) {
            int i973 = 0;
            while (i973 < 4) {
                long[] jArr = E;
                StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
                sb2.append(i973 != 0 ? Integer.valueOf(i973) : "");
                jArr[i973] = sharedPreferences.getLong(sb2.toString(), 0L);
                int[] iArr5 = D;
                StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
                sb3.append(i973 != 0 ? Integer.valueOf(i973) : "");
                iArr5[i973] = sharedPreferences.getInt(sb3.toString(), 0);
                i973++;
            }
        }
        sharedPreferences.edit().putInt("remote_version", 1).apply();
        if (TextUtils.isEmpty(string)) {
            String string2 = sharedPreferences.getString("themes", null);
            if (!TextUtils.isEmpty(string2)) {
                for (String str2 : string2.split("&")) {
                    k8c f10 = k8c.f(str2);
                    if (f10 != null) {
                        G.add(f10);
                        F.add(f10);
                        H.put(f10.k(), f10);
                    }
                }
                x1(true, true);
                sharedPreferences.edit().remove("themes").commit();
            }
        } else {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i974 = 0; i974 < jSONArray.length(); i974++) {
                    k8c e10 = k8c.e(jSONArray.getJSONObject(i974));
                    if (e10 != null) {
                        G.add(e10);
                        F.add(e10);
                        H.put(e10.k(), e10);
                        e10.q(sharedPreferences);
                    }
                }
            } catch (Exception e11) {
                tk4.f(e11);
            }
        }
        Collections.sort(F, new zfa((byte) 16));
        SharedPreferences f12 = pq7.f1();
        try {
            HashMap hashMap2 = H;
            k8c k8cVar8 = (k8c) hashMap2.get("Dark Blue");
            String string3 = f12.getString("theme", null);
            if ("Default".equals(string3)) {
                k8cVar = (k8c) hashMap2.get("Blue");
                k8cVar.c0 = n;
            } else if ("Dark".equals(string3)) {
                k8cVar8.c0 = 9;
                k8cVar = k8cVar8;
            } else if (string3 != null) {
                k8cVar = (k8c) hashMap2.get(string3);
                if (k8cVar != null && !sharedPreferences.contains("lastDayTheme")) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("lastDayTheme", k8cVar.k());
                    edit.commit();
                }
            } else {
                k8cVar = null;
            }
            String string4 = f12.getString("nighttheme", null);
            if ("Default".equals(string4)) {
                k8cVar = (k8c) hashMap2.get("Blue");
                k8cVar.c0 = n;
            } else if ("Dark".equals(string4)) {
                J = k8cVar8;
                k8cVar8.c0 = 9;
            } else if (string4 != null && (k8cVar2 = (k8c) hashMap2.get(string4)) != null) {
                J = k8cVar2;
            }
            if (J != null && !sharedPreferences.contains("lastDarkTheme")) {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                edit2.putString("lastDarkTheme", J.k());
                edit2.commit();
            }
            Iterator it3 = hashMap2.values().iterator();
            SharedPreferences.Editor editor3 = null;
            SharedPreferences.Editor editor4 = null;
            while (it3.hasNext()) {
                k8c k8cVar9 = (k8c) it3.next();
                if (k8cVar9.d == null || k8cVar9.b0 == 0) {
                    it = it3;
                    editor3 = editor3;
                } else {
                    String string5 = sharedPreferences.getString("accents_" + k8cVar9.d, str);
                    k8cVar9.c0 = sharedPreferences.getInt("accent_current_" + k8cVar9.d, k8cVar9.W ? n : (byte) 0);
                    ArrayList arrayList2 = new ArrayList();
                    if (TextUtils.isEmpty(string5)) {
                        it = it3;
                        editor = editor3;
                        String str3 = "accent_for_" + k8cVar9.d;
                        int i975 = f12.getInt(str3, 0);
                        if (i975 != 0) {
                            if (editor == null) {
                                editor3 = f12.edit();
                                editor4 = sharedPreferences.edit();
                            } else {
                                editor3 = editor;
                            }
                            editor3.remove(str3);
                            int size = k8cVar9.f0.size();
                            int i976 = 0;
                            while (true) {
                                if (i976 >= size) {
                                    j8c j8cVar = new j8c();
                                    j8cVar.a = 100;
                                    j8cVar.c = i975;
                                    j8cVar.b = k8cVar9;
                                    k8cVar9.e0.put(100, j8cVar);
                                    arrayList2.add(0, j8cVar);
                                    k8cVar9.c0 = 100;
                                    k8cVar9.j0 = 101;
                                    SerializedData serializedData = new SerializedData(72);
                                    serializedData.writeInt32(9);
                                    serializedData.writeInt32(1);
                                    serializedData.writeInt32(j8cVar.a);
                                    serializedData.writeInt32(j8cVar.c);
                                    serializedData.writeInt32(j8cVar.e);
                                    serializedData.writeInt32(j8cVar.f);
                                    serializedData.writeInt32(j8cVar.g);
                                    serializedData.writeInt32(j8cVar.h);
                                    serializedData.writeBool(j8cVar.i);
                                    serializedData.writeInt64(j8cVar.j);
                                    serializedData.writeInt64(j8cVar.k);
                                    serializedData.writeInt64(j8cVar.l);
                                    serializedData.writeInt64(j8cVar.m);
                                    serializedData.writeInt32(j8cVar.n);
                                    serializedData.writeInt64(0L);
                                    serializedData.writeDouble(j8cVar.p);
                                    serializedData.writeBool(j8cVar.q);
                                    serializedData.writeString(j8cVar.o);
                                    serializedData.writeBool(false);
                                    editor4.putString("accents_" + k8cVar9.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                                    break;
                                }
                                j8c j8cVar2 = (j8c) k8cVar9.f0.get(i976);
                                if (j8cVar2.c == i975) {
                                    k8cVar9.c0 = j8cVar2.a;
                                    break;
                                }
                                i976++;
                            }
                            editor4.putInt("accent_current_" + k8cVar9.d, k8cVar9.c0);
                            if (!arrayList2.isEmpty()) {
                                k8cVar9.f0.addAll(0, arrayList2);
                                J1(k8cVar9);
                            }
                            sparseArray = k8cVar9.e0;
                            if (sparseArray != null && sparseArray.get(k8cVar9.c0) == null) {
                                k8cVar9.c0 = !k8cVar9.W ? n : (byte) 0;
                            }
                            k8cVar9.q(sharedPreferences);
                            i11 = k8cVar9.i(false);
                            if (i11 == null) {
                                k8cVar9.m0 = i11.y;
                            }
                        }
                    } else {
                        try {
                            SerializedData serializedData2 = new SerializedData(Base64.decode(string5, i12));
                            boolean z12 = true;
                            int readInt32 = serializedData2.readInt32(true);
                            int readInt322 = serializedData2.readInt32(true);
                            int i977 = 0;
                            while (i977 < readInt322) {
                                try {
                                    j8c j8cVar3 = new j8c();
                                    j8cVar3.a = serializedData2.readInt32(z12);
                                    j8cVar3.c = serializedData2.readInt32(z12);
                                    if (readInt32 >= 9) {
                                        j8cVar3.d = serializedData2.readInt32(z12);
                                    }
                                    j8cVar3.b = k8cVar9;
                                    j8cVar3.e = serializedData2.readInt32(true);
                                    j8cVar3.f = serializedData2.readInt32(true);
                                    if (readInt32 >= 7) {
                                        j8cVar3.g = serializedData2.readInt32(true);
                                        j8cVar3.h = serializedData2.readInt32(true);
                                    }
                                    if (readInt32 >= 8) {
                                        z11 = true;
                                        j8cVar3.i = serializedData2.readBool(true);
                                    } else {
                                        z11 = true;
                                    }
                                    if (readInt32 >= 3) {
                                        it2 = it3;
                                        editor2 = editor3;
                                        j8cVar3.j = serializedData2.readInt64(z11);
                                    } else {
                                        it2 = it3;
                                        editor2 = editor3;
                                        j8cVar3.j = serializedData2.readInt32(z11);
                                    }
                                    if (readInt32 >= 2) {
                                        j8cVar3.k = serializedData2.readInt64(z11);
                                    } else {
                                        j8cVar3.k = serializedData2.readInt32(z11);
                                    }
                                    ?? r11 = z11;
                                    if (readInt32 >= 6) {
                                        j8cVar3.l = serializedData2.readInt64(z11);
                                        j8cVar3.m = serializedData2.readInt64(z11);
                                        r11 = 1;
                                    }
                                    if (readInt32 >= r11) {
                                        j8cVar3.n = serializedData2.readInt32(r11);
                                    }
                                    if (readInt32 >= 4) {
                                        serializedData2.readInt64(r11);
                                        j8cVar3.p = (float) serializedData2.readDouble(r11);
                                        j8cVar3.q = serializedData2.readBool(r11);
                                        i10 = 5;
                                        if (readInt32 >= 5) {
                                            j8cVar3.o = serializedData2.readString(r11);
                                        }
                                        if (readInt32 >= i10 && serializedData2.readBool(true)) {
                                            j8cVar3.t = serializedData2.readInt32(true);
                                            j8cVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                        }
                                        tL_theme = j8cVar3.r;
                                        if (tL_theme != null) {
                                            j8cVar3.z = tL_theme.isDefault;
                                        }
                                        k8cVar9.e0.put(j8cVar3.a, j8cVar3);
                                        tL_theme2 = j8cVar3.r;
                                        if (tL_theme2 != null) {
                                            k8cVar9.g0.put(tL_theme2.id, j8cVar3);
                                        }
                                        arrayList2.add(j8cVar3);
                                        k8cVar9.j0 = Math.max(k8cVar9.j0, j8cVar3.a);
                                        i977++;
                                        it3 = it2;
                                        editor3 = editor2;
                                        z12 = true;
                                    }
                                    i10 = 5;
                                    if (readInt32 >= i10) {
                                        j8cVar3.t = serializedData2.readInt32(true);
                                        j8cVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                    }
                                    tL_theme = j8cVar3.r;
                                    if (tL_theme != null) {
                                    }
                                    k8cVar9.e0.put(j8cVar3.a, j8cVar3);
                                    tL_theme2 = j8cVar3.r;
                                    if (tL_theme2 != null) {
                                    }
                                    arrayList2.add(j8cVar3);
                                    k8cVar9.j0 = Math.max(k8cVar9.j0, j8cVar3.a);
                                    i977++;
                                    it3 = it2;
                                    editor3 = editor2;
                                    z12 = true;
                                } finally {
                                }
                            }
                            it = it3;
                            editor = editor3;
                        } catch (Throwable th2) {
                            tk4.f(th2);
                            throw new RuntimeException(th2);
                        }
                    }
                    editor3 = editor;
                    if (!arrayList2.isEmpty()) {
                    }
                    sparseArray = k8cVar9.e0;
                    if (sparseArray != null) {
                        k8cVar9.c0 = !k8cVar9.W ? n : (byte) 0;
                    }
                    k8cVar9.q(sharedPreferences);
                    i11 = k8cVar9.i(false);
                    if (i11 == null) {
                    }
                }
                it3 = it;
                str = null;
                i12 = 3;
            }
            SharedPreferences.Editor editor5 = editor3;
            if (editor5 != null) {
                editor5.commit();
                editor4.commit();
            }
            o = f12.getInt("selectedAutoNightType", Build.VERSION.SDK_INT >= 29 ? 3 : 0);
            p = f12.getBoolean("autoNightScheduleByLocation", false);
            q = f12.getFloat("autoNightBrighnessThreshold", 0.25f);
            r = f12.getInt("autoNightDayStartTime", 1320);
            s = f12.getInt("autoNightDayEndTime", 480);
            t = f12.getInt("autoNightSunsetTime", 1320);
            v = f12.getInt("autoNightSunriseTime", 480);
            w = f12.getString("autoNightCityName", "");
            long j10 = f12.getLong("autoNightLocationLatitude3", 10000L);
            if (j10 != 10000) {
                x = Double.longBitsToDouble(j10);
            } else {
                x = 10000.0d;
            }
            long j11 = f12.getLong("autoNightLocationLongitude3", 10000L);
            if (j11 != 10000) {
                y = Double.longBitsToDouble(j11);
            } else {
                y = 10000.0d;
            }
            u = f12.getInt("autoNightLastSunCheckDay", -1);
            if (k8cVar == null) {
                k8cVar = L;
            } else {
                K = k8cVar;
            }
            if (f12.contains("overrideThemeWallpaper") || f12.contains("selectedBackground2")) {
                boolean z13 = f12.getBoolean("overrideThemeWallpaper", false);
                long j12 = f12.getLong("selectedBackground2", 1000001L);
                if (j12 == -1 || (z13 && j12 != -2 && j12 != 1000001)) {
                    g8c g8cVar = new g8c();
                    g8cVar.d = f12.getInt("selectedColor", 0);
                    g8cVar.c = f12.getString("selectedBackgroundSlug", "");
                    if (j12 < -100 || j12 > -1 || g8cVar.d == 0) {
                        g8cVar.a = "wallpaper.jpg";
                        g8cVar.b = "wallpaper_original.jpg";
                    } else {
                        g8cVar.c = "c";
                        g8cVar.a = "";
                        g8cVar.b = "";
                    }
                    g8cVar.e = f12.getInt("selectedGradientColor", 0);
                    g8cVar.f = f12.getInt("selectedGradientColor2", 0);
                    g8cVar.g = f12.getInt("selectedGradientColor3", 0);
                    g8cVar.h = f12.getInt("selectedGradientRotation", 45);
                    g8cVar.i = f12.getBoolean("selectedBackgroundBlurred", false);
                    g8cVar.j = f12.getBoolean("selectedBackgroundMotion", false);
                    g8cVar.k = f12.getFloat("selectedIntensity", 0.5f);
                    K.v(g8cVar);
                    if (o != 0) {
                        J.v(g8cVar);
                    }
                }
                f12.edit().remove("overrideThemeWallpaper").remove("selectedBackground2").commit();
            }
            if (r1() == 2) {
                k8cVar = J;
                z10 = true;
            } else {
                z10 = false;
            }
            q(k8cVar, false, z10);
            cn.g3(new hz6((byte) 3));
            qm = new y7c();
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
        } catch (Exception e12) {
            tk4.f(e12);
            w5c.m(e12);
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
        float B10 = cn.B(i10);
        float B11 = cn.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float b10 = yz6.b(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * b10);
        int green = (int) (Color.green(HSVToColor) * b10);
        int blue = (int) (Color.blue(HSVToColor) * b10);
        return Color.argb(Color.alpha(HSVToColor), red < 0 ? 0 : Math.min(red, j38.d4), green < 0 ? 0 : Math.min(green, j38.d4), blue >= 0 ? Math.min(blue, j38.d4) : 0);
    }

    public static String A0() {
        k8c k8cVar = J;
        if (k8cVar == null) {
            return "";
        }
        String l10 = k8cVar.l();
        return l10.toLowerCase().endsWith(".attheme") ? l10.substring(0, l10.lastIndexOf(46)) : l10;
    }

    public static void A1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof sr2) {
            Drawable drawable2 = z10 ? ((sr2) drawable).b : ((sr2) drawable).a;
            if (drawable2 instanceof ColorDrawable) {
                ((ColorDrawable) drawable2).setColor(i10);
            } else {
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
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
                cn.r(m);
            }
            if (j) {
                j = false;
                cn.r(l);
            }
        }
        x();
        int r12 = r1();
        if (r12 != 0) {
            l(r12 == 2);
        }
        if (z10) {
            i = 0L;
        }
    }

    public static k8c B0() {
        k8c k8cVar = K;
        return k8cVar != null ? k8cVar : L;
    }

    public static void B1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof slb) {
            ((slb) drawable).b(i10);
            return;
        }
        if (drawable instanceof dw7) {
            ((dw7) drawable).a(i10);
            return;
        }
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof cca) {
            ((cca) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static void C(boolean z10) {
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                byte b10 = 0;
                int i11 = 0;
                while (i11 < 2) {
                    k8c k8cVar = i11 == 0 ? K : J;
                    if (k8cVar != null && hwc.h(k8cVar.I).o()) {
                        j8c i12 = k8cVar.i(false);
                        TLRPC.TL_theme tL_theme = k8cVar.J;
                        if (tL_theme != null) {
                            i10 = k8cVar.I;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = hwc.w0;
                        }
                        if (tL_theme.document != null) {
                            A++;
                            TLMethod_account_getTheme tLMethod_account_getTheme = new TLMethod_account_getTheme();
                            tLMethod_account_getTheme.format = "android";
                            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                            tL_inputTheme.access_hash = tL_theme.access_hash;
                            tL_inputTheme.id = tL_theme.id;
                            tLMethod_account_getTheme.theme = tL_inputTheme;
                            ConnectionsManager.getInstance(i10).sendRequest(tLMethod_account_getTheme, new w7c(i12, k8cVar, tL_theme, b10));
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
        j8c i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] P02 = P0(1);
        float[] P03 = P0(2);
        Color.colorToHSV(I.b0, P02);
        Color.colorToHSV(i11.c, P03);
        return A(P02, P03, valueAt, I.o(), valueAt);
    }

    public static void C1(int i10, Drawable drawable) {
        B1(v0(null, i10, false), drawable);
    }

    public static void D(SparseIntArray sparseIntArray, k8c k8cVar) {
        if (k8cVar == null || k8cVar.n0 != -1) {
            return;
        }
        int i10 = X5;
        if (or2.h(or2.f(0.5f, G0(sparseIntArray, i10), G0(sparseIntArray, i10))) < 0.5d) {
            k8cVar.n0 = 1;
        } else {
            k8cVar.n0 = 0;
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

    public static void D1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof StateListDrawable) {
            try {
                Drawable O02 = z10 ? O0(0, drawable) : O0(1, drawable);
                if (O02 instanceof ShapeDrawable) {
                    ((ShapeDrawable) O02).getPaint().setColor(i10);
                } else {
                    O02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int E(int i10, h8c h8cVar) {
        if (!h1(h8cVar)) {
            return i10;
        }
        if (h8cVar != null) {
            if (!h8cVar.a()) {
                return i10;
            }
        } else if (!I.o()) {
            return i10;
        }
        return or2.p(or2.f(0.025f, i10, u0(A6, h8cVar)), Color.alpha(i10));
    }

    public static r E0() {
        r rVar = lm;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r();
        lm = rVar2;
        return rVar2;
    }

    public static void E1(l4a l4aVar, float f10, float f11, float f12, float f13) {
        if (j19.B(l4aVar)) {
            int numberOfLayers = l4aVar.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = l4aVar.getDrawable(i10);
                if (drawable instanceof i8c) {
                    i8c i8cVar = (i8c) drawable;
                    float[] fArr = i8cVar.b;
                    float M10 = cn.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = cn.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = cn.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = cn.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    i8cVar.c = true;
                    i8cVar.invalidateSelf();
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
    public static rq2 F(k8c k8cVar, g8c g8cVar, SparseIntArray sparseIntArray, String str, String str2, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13, TLRPC.Document document, boolean z14) {
        int width;
        int height;
        Bitmap m12;
        Bitmap bitmap;
        boolean z15;
        String str3;
        Bitmap bitmap2;
        rq2 rq2Var = new rq2((byte) 16, false);
        Bitmap bitmap3 = null;
        rq2Var.b = z14 ? null : b0;
        byte b10 = 1;
        boolean z16 = (!z11 || z12) && g8cVar != null;
        if (g8cVar != null) {
            rq2Var.d = Boolean.valueOf(g8cVar.j);
            rq2Var.e = Boolean.valueOf((g8cVar.d == 0 || "d".equals(g8cVar.c) || "c".equals(g8cVar.c)) ? false : true);
        } else {
            rq2Var.d = Boolean.valueOf(k8cVar.n);
            rq2Var.e = Boolean.valueOf(k8cVar.r != 0);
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
                        tk4.g(th2, true);
                    }
                    boolean z17 = (i16 == 0 && i16 != i13) || i15 != 0;
                    if (bitmap2 == null || z17) {
                        dv7 dv7Var = new dv7(false, i13, i16, i15, i14);
                        dv7Var.v(i11, bitmap2);
                        if (bitmap2 != null) {
                            dv7Var.w(dv7Var.f());
                        }
                        dv7Var.x(i12);
                        rq2Var.b = dv7Var;
                    } else {
                        rq2Var.b = new ColorDrawable(i13);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        rq2Var.d = Boolean.valueOf(z13);
                        rq2Var.e = Boolean.TRUE;
                    }
                    rq2Var.f = Boolean.TRUE;
                }
                bitmap2 = null;
                if (i16 == 0) {
                }
                if (bitmap2 == null) {
                }
                dv7 dv7Var2 = new dv7(false, i13, i16, i15, i14);
                dv7Var2.v(i11, bitmap2);
                if (bitmap2 != null) {
                }
                dv7Var2.x(i12);
                rq2Var.b = dv7Var2;
                if (!TextUtils.isEmpty(str3)) {
                }
                rq2Var.f = Boolean.TRUE;
            } else if (str2 != null) {
                try {
                    Bitmap m13 = m1(new FileInputStream(ejd.d(str2)), 0);
                    if (m13 != null) {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(m13);
                        rq2Var.b = bitmapDrawable;
                        rq2Var.c = bitmapDrawable;
                        rq2Var.f = Boolean.TRUE;
                    }
                } catch (Exception e10) {
                    tk4.g(e10, true);
                }
            } else if (i10 > 0 && (k8cVar.b != null || k8cVar.d != null)) {
                try {
                    String str4 = k8cVar.d;
                    Bitmap m14 = m1(new FileInputStream(str4 != null ? o0(str4) : new File(k8cVar.b)), i10);
                    if (m14 != null) {
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(m14);
                        b0 = bitmapDrawable2;
                        rq2Var.c = bitmapDrawable2;
                        rq2Var.b = bitmapDrawable2;
                        bitmapDrawable2.setFilterBitmap(true);
                        rq2Var.f = Boolean.TRUE;
                    }
                } catch (Throwable th3) {
                    tk4.g(th3, true);
                }
            }
        }
        if (((Drawable) rq2Var.b) == null) {
            int i17 = g8cVar != null ? g8cVar.d : 0;
            if (g8cVar != null) {
                if (!"d".equals(g8cVar.c)) {
                    if (!"c".equals(g8cVar.c) || g8cVar.e != 0) {
                        if (i17 != 0) {
                            boolean z18 = (g8cVar.e == 0 || g8cVar.f == 0) ? false : true;
                            if (((Boolean) rq2Var.e).booleanValue()) {
                                boolean z19 = !z14;
                                String str5 = g8cVar.c;
                                if (!TextUtils.isEmpty(str5)) {
                                    xid d10 = mjd.d(str5);
                                    if (d10 != null) {
                                        bitmap = d10.a;
                                        File e11 = (((Boolean) rq2Var.e).booleanValue() || TextUtils.isEmpty(g8cVar.a)) ? null : ejd.e(g8cVar.a);
                                        if (bitmap == null) {
                                            if (e11 != null) {
                                                e11.delete();
                                            }
                                        } else if (e11 != null && e11.exists()) {
                                            Bitmap m15 = m1(new FileInputStream(e11), 0);
                                            if (z18) {
                                                z15 = m15 != null;
                                                bitmap = m15;
                                            } else {
                                                z15 = false;
                                                bitmap3 = m15;
                                            }
                                            if (bitmap3 != null) {
                                                BitmapDrawable bitmapDrawable3 = new BitmapDrawable(bitmap3);
                                                rq2Var.b = bitmapDrawable3;
                                                bitmapDrawable3.setFilterBitmap(true);
                                                rq2Var.f = Boolean.TRUE;
                                            } else if (bitmap == null && g8cVar.e == 0) {
                                                rq2Var.b = new ColorDrawable(i17);
                                            } else {
                                                dv7 dv7Var3 = new dv7(false, g8cVar.d, g8cVar.e, g8cVar.f, g8cVar.g);
                                                dv7Var3.x(i12);
                                                if (bitmap != null) {
                                                    dv7Var3.v((int) (g8cVar.k * 100.0f), bitmap);
                                                    if (!z15) {
                                                        dv7Var3.w(dv7Var3.f());
                                                    }
                                                    rq2Var.f = Boolean.TRUE;
                                                }
                                                rq2Var.b = dv7Var3;
                                            }
                                        }
                                        z15 = false;
                                        if (bitmap3 != null) {
                                        }
                                    } else {
                                        int i18 = hwc.w0;
                                        v7c v7cVar = new v7c(z19, str5, b10);
                                        qv3 qv3Var = kjd.e;
                                        cn.g3(new fec(i18, (Object) str5, (Object) v7cVar, (byte) 10));
                                    }
                                }
                            }
                            bitmap = null;
                            if (((Boolean) rq2Var.e).booleanValue()) {
                            }
                            if (bitmap == null) {
                            }
                            z15 = false;
                            if (bitmap3 != null) {
                            }
                        } else {
                            File e12 = ejd.e(g8cVar.a);
                            if (e12.exists() && (m12 = m1(new FileInputStream(e12), 0)) != null) {
                                BitmapDrawable bitmapDrawable4 = new BitmapDrawable(m12);
                                rq2Var.b = bitmapDrawable4;
                                bitmapDrawable4.setFilterBitmap(true);
                                rq2Var.f = Boolean.TRUE;
                            }
                            if (((Drawable) rq2Var.b) == null) {
                                rq2Var.b = P(0, 0);
                                rq2Var.f = Boolean.FALSE;
                            }
                        }
                    }
                    if (((Drawable) rq2Var.b) == null) {
                        if (i17 == 0) {
                            i17 = -2693905;
                        }
                        rq2Var.b = new ColorDrawable(i17);
                    }
                }
            }
            rq2Var.b = P(0, 0);
            rq2Var.f = Boolean.FALSE;
            if (((Drawable) rq2Var.b) == null) {
            }
        }
        if (!ol6.e(32)) {
            Drawable drawable = (Drawable) rq2Var.b;
            if (drawable instanceof dv7) {
                dv7 dv7Var4 = (dv7) drawable;
                Bitmap bitmap4 = dv7Var4.t;
                if (bitmap4 == null) {
                    Point point = cn.q;
                    width = Math.min(point.x, point.y);
                    height = Math.max(point.x, point.y);
                } else {
                    width = bitmap4.getWidth();
                    height = dv7Var4.t.getHeight();
                }
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                ((Drawable) rq2Var.b).setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                ((Drawable) rq2Var.b).draw(canvas);
                rq2Var.b = new BitmapDrawable(createBitmap);
            }
        }
        return rq2Var;
    }

    public static int F0(int i10) {
        return v0(null, i10, true);
    }

    public static void F1(l4a l4aVar, int i10, int i11) {
        if (j19.B(l4aVar)) {
            int numberOfLayers = l4aVar.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = l4aVar.getDrawable(i12);
                if (drawable instanceof i8c) {
                    i8c i8cVar = (i8c) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = i8cVar.b;
                    float M10 = cn.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = cn.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    i8cVar.c = true;
                    i8cVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static rq2 G(k8c k8cVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        float f10;
        float f11;
        boolean z11 = k8cVar.W && k8cVar.c0 == n;
        j8c i11 = k8cVar.i(false);
        String str2 = i11 != null ? i11.o : null;
        boolean z12 = i11 != null && i11.q;
        g8c g8cVar = k8cVar.m0;
        if (g8cVar != null) {
            f11 = g8cVar.k;
        } else {
            if (i11 == null) {
                f10 = k8cVar.H;
                return F(k8cVar, g8cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
            }
            f11 = i11.p;
        }
        f10 = f11 * 100.0f;
        return F(k8cVar, g8cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static int G0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : Zl[i10];
    }

    public static boolean G1(Drawable drawable, int i10, boolean z10) {
        Drawable O02;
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
                Drawable O03 = O0(0, drawable);
                if (O03 instanceof ShapeDrawable) {
                    z11 = ((ShapeDrawable) O03).getPaint().getColor() != i10;
                    try {
                        ((ShapeDrawable) O03).getPaint().setColor(i10);
                    } catch (Throwable unused) {
                        return z11;
                    }
                } else {
                    O03.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                    z11 = false;
                }
                O02 = O0(1, drawable);
            } else {
                O02 = O0(2, drawable);
                z11 = false;
            }
            if (!(O02 instanceof ShapeDrawable)) {
                O02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                return z11;
            }
            if (((ShapeDrawable) O02).getPaint().getColor() == i10 && !z11) {
                r1 = false;
            }
            try {
                ((ShapeDrawable) O02).getPaint().setColor(i10);
                return r1;
            } catch (Throwable unused2) {
                return r1;
            }
        } catch (Throwable unused3) {
            return false;
        }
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
            g3 = new fh7(0, false, false, null);
            h3 = new fh7(0, false, true, null);
            i3 = new fh7(0, true, false, null);
            j3 = new fh7(0, true, true, null);
            k3 = new fh7(1, false, false, null);
            l3 = new fh7(1, false, true, null);
            m3 = new fh7(1, true, false, null);
            n3 = new fh7(1, true, true, null);
            li8 li8Var = new li8();
            r3 = li8Var;
            li8Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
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
            y3 = new dw7();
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
            int M10 = cn.M(2.0f);
            RectF rectF = new RectF();
            T4[0] = new Path();
            T4[0].moveTo(cn.M(7.0f), cn.M(3.0f));
            T4[0].lineTo(cn.M(14.0f), cn.M(3.0f));
            f10 = 14.0f;
            T4[0].lineTo(cn.M(21.0f), cn.M(10.0f));
            T4[0].lineTo(cn.M(21.0f), cn.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(cn.M(21.0f) - i11, cn.M(19.0f) - M10, cn.M(21.0f), cn.M(19.0f) + M10);
            T4[0].arcTo(rectF, 0.0f, 90.0f, false);
            T4[0].lineTo(cn.M(6.0f), cn.M(21.0f));
            rectF.set(cn.M(5.0f), cn.M(19.0f) - M10, cn.M(5.0f) + i11, cn.M(19.0f) + M10);
            T4[0].arcTo(rectF, 90.0f, 90.0f, false);
            T4[0].lineTo(cn.M(5.0f), cn.M(4.0f));
            rectF.set(cn.M(5.0f), cn.M(3.0f), cn.M(5.0f) + i11, cn.M(3.0f) + i11);
            T4[0].arcTo(rectF, 180.0f, 90.0f, false);
            T4[0].close();
            T4[1] = new Path();
            T4[1].moveTo(cn.M(14.0f), cn.M(5.0f));
            T4[1].lineTo(cn.M(19.0f), cn.M(10.0f));
            T4[1].lineTo(cn.M(14.0f), cn.M(10.0f));
            T4[1].close();
            V4 = resources.getDrawable(R.drawable.filled_fire).mutate();
            W4 = resources.getDrawable(R.drawable.msg_round_gif_m).mutate();
            Drawable[][] drawableArr6 = O4;
            drawableArr6[0][0] = K(cn.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[0][1] = K(cn.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[1][0] = K(cn.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[1][1] = K(cn.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[2][0] = K(cn.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[2][1] = K(cn.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[3][0] = K(cn.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[3][1] = K(cn.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[4][0] = K(cn.M(44.0f), R.drawable.msg_round_cancel_m);
            drawableArr6[4][1] = K(cn.M(44.0f), R.drawable.msg_round_cancel_m);
            sr2 K10 = K(cn.M(44.0f), R.drawable.msg_contact);
            Drawable[] drawableArr7 = N4;
            drawableArr7[0] = K10;
            drawableArr7[1] = K(cn.M(44.0f), R.drawable.msg_contact);
            Drawable mutate5 = resources.getDrawable(R.drawable.msg_location).mutate();
            Drawable[] drawableArr8 = M4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(R.drawable.msg_location).mutate();
            c3 = y50.e(context, R.drawable.compose_panel_shadow);
            d3 = y50.e(context, R.drawable.sheet_shadow_round);
            h7a h7aVar = new h7a();
            Paint paint = new Paint(1);
            h7aVar.a = paint;
            paint.setShadowLayer(cn.M(4.0f), 0.0f, 0.0f, 1593835520);
            e3 = h7aVar;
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
        textPaint.setTextSize(cn.M(12.0f));
        x2.setTextSize(cn.M(12.0f));
        y2.setTextSize(cn.M(11.0f));
        A2.setTextSize(cn.M(15.0f));
        B2.setTextSize(cn.M(15.0f));
        C2.setTextSize(cn.M(13.0f));
        H2.setTextSize(cn.M(12.0f));
        z2.setTextSize(cn.M(12.0f));
        I2.setTextSize(cn.M(16.0f));
        J2.setTextSize(cn.M(15.0f));
        K2.setTextSize(cn.M(15.0f));
        L2.setTextSize(cn.M(15.0f));
        M2.setTextSize(cn.M(13.0f));
        D2.setTextSize(cn.M(12.0f));
        Q2.setTextSize(cn.M(r0));
        S2.setTextSize(cn.M(r0));
        T2.setTextSize(cn.M(r0));
        float f12 = (((yxa.S0 << 1) + 10) / f11) - 1.0f;
        X2.setTextSize(cn.M(f12));
        R2.setTextSize(cn.M(r0));
        O2.setTextSize(cn.M(f12));
        P2.setTextSize(cn.M(12.0f));
        N2.setTextSize(cn.M(12.0f));
        E2.setTextSize(cn.M(13.0f));
        F2.setTextSize(cn.M(13.0f));
        G2.setTextSize(cn.M(13.0f));
        V1.setStrokeWidth(cn.M(1.0f));
        X1.setStrokeWidth(cn.M(1.1f));
        m2.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        n2.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        o2.setTextSize(cn.M(Math.max(16, yxa.S0) - 3));
        p2.setTextSize(cn.M(Math.max(16, yxa.S0)));
        Z2.setTextSize(cn.M(15.0f));
        a3.setTextSize(cn.M(13.0f));
        e2.setStrokeWidth(cn.M(f11));
        f2.setStrokeWidth(cn.M(2.33f));
        Y2.setTextSize(cn.M(f10));
        Y2.setTypeface(cn.o());
    }

    public static l4a H0(int i10, int i11) {
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, Z(i10, -1));
    }

    public static void H1(View view, View view2, ora oraVar) {
        if (view == null || view2 == null) {
            return;
        }
        int[] iArr = rm;
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view2.getLocationOnScreen(iArr);
        if (view2 instanceof xac) {
            Bitmap bitmap = M0(oraVar.b).a[0].g;
            if (bitmap == null || M0(oraVar.b).a[0].h != null) {
                i10 = (int) (i10 + (-((xac) view2).M));
            } else {
                float width = bitmap.getWidth();
                i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) - ((xac) view2).M) + i10);
            }
            i11 = (int) (i11 + (-((xac) view2).N));
        }
        float measuredHeight = view2.getMeasuredHeight();
        if (view2 instanceof i6b) {
            i6b i6bVar = (i6b) view2;
            i11 -= i6bVar.getBackgroundTranslationY();
            measuredHeight = i6bVar.getBackgroundSizeY();
        }
        oraVar.c(view2.getMeasuredWidth(), measuredHeight, i10 - iArr[0], i11 - iArr[1]);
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
        g8c g8cVar = I.m0;
        return g8cVar != null ? g8cVar.c : f1() ? "t" : "d";
    }

    public static void I1(k8c k8cVar, j8c j8cVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        if (tL_theme != null) {
            TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (k8cVar == null) {
                    String p02 = p0(themeSettings);
                    if (p02 == null || (k8cVar = (k8c) hashMap.get(p02)) == null) {
                        return;
                    } else {
                        j8cVar = (j8c) k8cVar.g0.get(tL_theme.id);
                    }
                }
                if (j8cVar == null) {
                    return;
                }
                TLRPC.TL_theme tL_theme2 = j8cVar.r;
                if (tL_theme2 != null) {
                    k8cVar.g0.remove(tL_theme2.id);
                }
                j8cVar.r = tL_theme;
                j8cVar.t = i10;
                k8cVar.g0.put(tL_theme.id, j8cVar);
                if (!k8c.a(j8cVar, themeSettings)) {
                    k8c.g(j8cVar, themeSettings);
                    k8c k8cVar2 = I;
                    if (k8cVar2 == k8cVar && k8cVar2.c0 == j8cVar.a) {
                        s1(false, false);
                        k8c k8cVar3 = I;
                        K1(k8cVar3, J == k8cVar3, -1, null);
                    }
                }
                TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                j8cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                k8cVar.X = false;
            } else {
                if (k8cVar != null) {
                    str = k8cVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    k8cVar = (k8c) hashMap.get(str);
                }
                if (k8cVar == null) {
                    return;
                }
                k8cVar.J = tL_theme;
                k8cVar.a = tL_theme.title;
                File file = new File(k8cVar.b);
                File file2 = new File(a.h(), rl4.q(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        cn.E(file, file2);
                        k8cVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        tk4.g(e10, true);
                    }
                }
                if (z10) {
                    k8cVar.K = false;
                    k8cVar.k0 = null;
                    k8cVar.l0 = null;
                    j38.f(k8cVar.I).a(k8cVar, j38.a2);
                    j38.f(k8cVar.I).a(k8cVar, j38.b2);
                    ok4 I10 = ok4.I(k8cVar.I);
                    TLRPC.TL_theme tL_theme3 = k8cVar.J;
                    I10.a0(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    k8cVar.X = false;
                }
                hashMap.put(k8cVar.k(), k8cVar);
            }
            x1(true, false);
        }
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

    public static l4a J0(int i10, int i11, h8c h8cVar) {
        return i11 >= 0 ? new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(u0(i11, h8cVar)), new ColorDrawable(-1)) : d0(i10, 2, -1);
    }

    public static void J1(k8c k8cVar) {
        Collections.sort(k8cVar.f0, new zfa((byte) 15));
    }

    public static sr2 K(int i10, int i11) {
        Drawable e10 = i11 != 0 ? y50.e(a.b, i11) : null;
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        sr2 sr2Var = new sr2(shapeDrawable, e10);
        sr2Var.h = i10;
        sr2Var.n = i10;
        return sr2Var;
    }

    public static l4a K0(h8c h8cVar, boolean z10) {
        int u02 = u0(c6, h8cVar);
        return z10 ? J0(u02, X5, h8cVar) : d0(u02, 2, -1);
    }

    public static void K1(k8c k8cVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view == null || !view.isAttachedToWindow()) {
            iArr[0] = cn.q.x / 2;
            iArr[1] = 0;
        } else {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        }
        j38.e().k(j38.C4, k8cVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static l4a L(int i10, int i11, int i12) {
        z.setColor(-1);
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new x7c(i11, i12));
    }

    public static l4a L0(boolean z10) {
        int v02 = v0(null, c6, false);
        return z10 ? J0(v02, X5, null) : d0(v02, 2, -1);
    }

    public static int L1(SparseIntArray sparseIntArray) {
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

    public static void M() {
        N();
        if (w2 == null) {
            w2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            x2 = textPaint;
            TextPaint h10 = xyb.h(textPaint, 1);
            y2 = h10;
            TextPaint h11 = xyb.h(h10, 1);
            A2 = h11;
            h11.setTypeface(cn.o());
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
            C2 = xyb.h(textPaint2, 1);
            Paint paint3 = new Paint();
            S1 = paint3;
            paint3.setPathEffect(lj6.c());
            Paint paint4 = new Paint();
            T1 = paint4;
            paint4.setPathEffect(lj6.c());
            Paint paint5 = new Paint();
            U1 = paint5;
            paint5.setPathEffect(lj6.c());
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
            J2 = xyb.h(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            K2 = textPaint5;
            TextPaint h12 = xyb.h(textPaint5, 1);
            L2 = h12;
            M2 = xyb.h(h12, 1);
            D2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            E2 = textPaint6;
            F2 = xyb.h(textPaint6, 1);
            N2 = new TextPaint(1);
            O2 = new TextPaint(1);
            P2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            Q2 = textPaint7;
            R2 = xyb.h(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            S2 = textPaint8;
            T2 = xyb.h(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            X2 = textPaint9;
            W2 = xyb.h(textPaint9, 1);
            Y2 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            G2 = textPaint10;
            textPaint10.setTypeface(cn.o());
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
            TextPaint h13 = xyb.h(m2, 1);
            p2 = h13;
            h13.setTypeface(cn.o());
            c2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            Z2 = textPaint11;
            a3 = xyb.h(textPaint11, 1);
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

    public static mra M0(h8c h8cVar) {
        return h8cVar != null ? h8cVar.d() : X;
    }

    public static void M1(e eVar) {
        if (o != 0) {
            if (eVar != null) {
                try {
                    d61.b0(eVar).J(R.raw.auto_night_off, o == 3 ? xo6.M0(2131753739, "AutoNightSystemModeOff") : xo6.M0(2131753744, "AutoNightModeOff"), xo6.M0(2131745048, "Settings"), 5000, false, new o99(eVar, (byte) 8)).j();
                } catch (Exception e10) {
                    tk4.g(e10, true);
                }
            }
            o = 0;
            v1();
            x();
        }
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
                textPaint.setTypeface(cn.o());
                TextPaint textPaint2 = new TextPaint(1);
                Q2 = textPaint2;
                textPaint2.setTypeface(cn.o());
                TextPaint textPaint3 = new TextPaint(1);
                S2 = textPaint3;
                textPaint3.setTypeface(cn.o());
                T2 = new TextPaint(1);
                U2 = new TextPaint(1);
                V2 = new TextPaint(1);
                W2 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                X2 = textPaint4;
                textPaint4.setTypeface(cn.o());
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
                    s2[i10].setTextSize(cn.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    t2.setTextSize(cn.M(46.0f));
                    u2.setTextSize(cn.M(38.0f));
                    v2.setTextSize(cn.M(30.0f));
                    i2.setTextSize(cn.M(yxa.S0));
                    r2.setTextSize(cn.M(14.0f));
                    q2.setTextSize(cn.M(15.0f));
                    Q2.setTextSize(cn.M(r1));
                    S2.setTextSize(cn.M(r1));
                    T2.setTextSize(cn.M(r1));
                    float f10 = (((yxa.S0 << 1) + 10) / 3.0f) - 1.0f;
                    U2.setTextSize(cn.M(f10));
                    V2.setTextSize(cn.M(r1));
                    P2.setTextSize(cn.M(12.0f));
                    X2.setTextSize(cn.M(f10));
                    W2.setTextSize(cn.M(r1 - 2.0f));
                    R2.setTextSize(cn.M(r1));
                    O2.setTextSize(cn.M(f10));
                    j2.setTextSize(cn.M(Math.max(Math.min(10, yxa.S0 - 1), yxa.S0 - 2)));
                    k2.setTextSize(cn.M(Math.max(Math.min(10, yxa.S0 - 2), yxa.S0 - 3)));
                    l2.setTextSize(cn.M(Math.max(Math.min(10, yxa.S0 - 2), yxa.S0 - 5)));
                }
            }
        }
    }

    public static int N0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    public static void N1(fi7 fi7Var) {
        i70 i70Var = X4;
        if (i70Var == null) {
            return;
        }
        if (i70Var.i == null || fi7Var == null) {
            i70Var.i = null;
            return;
        }
        HashMap hashMap = Y4;
        if (hashMap == null) {
            hashMap = new HashMap();
            Y4 = hashMap;
        }
        hashMap.put(fi7Var, X4);
        X4.d(false, null);
        cn.h3(new yv1(fi7Var, (byte) 3), 200L);
        X4 = null;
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
            l0.setStrokeWidth(cn.M(2.0f));
            l0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            k0 = paint4;
            paint4.setColor(0);
            k0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            m0 = new Paint(1);
            Paint paint5 = new Paint();
            j0 = paint5;
            paint5.setPathEffect(lj6.c());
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
            vj9 vj9Var = s1;
            if (vj9Var != null) {
                vj9Var.setCallback(null);
                s1.y(false);
            }
            vj9 vj9Var2 = t1;
            if (vj9Var2 != null) {
                vj9Var2.y(false);
            }
            vj9 vj9Var3 = u1;
            if (vj9Var3 != null) {
                vj9Var3.y(false);
            }
            vj9 vj9Var4 = v1;
            if (vj9Var4 != null) {
                vj9Var4.y(false);
            }
            vj9 vj9Var5 = w1;
            if (vj9Var5 != null) {
                vj9Var5.y(false);
            }
            vj9 vj9Var6 = x1;
            if (vj9Var6 != null) {
                vj9Var6.y(false);
            }
            s1 = new vj9(R.raw.chats_archiveavatar, cn.M(36.0f), cn.M(36.0f), false, null);
            t1 = new vj9(R.raw.chats_archive, cn.M(36.0f), cn.M(36.0f), false, null);
            u1 = new vj9(R.raw.chats_unarchive, cn.M(36.0f), cn.M(36.0f), false, null);
            v1 = new vj9(R.raw.chats_hide, cn.M(36.0f), cn.M(36.0f), false, null);
            w1 = new vj9(R.raw.chats_unhide, cn.M(36.0f), cn.M(36.0f), false, null);
            x1 = new vj9(R.raw.chat_audio_record_delete, cn.M(30.0f), cn.M(30.0f), false, null);
            F1 = new vj9(R.raw.swipe_mute, cn.M(36.0f), cn.M(36.0f), false, null);
            G1 = new vj9(R.raw.swipe_unmute, cn.M(36.0f), cn.M(36.0f), false, null);
            J1 = new vj9(R.raw.swipe_read, cn.M(36.0f), cn.M(36.0f), false, null);
            K1 = new vj9(R.raw.swipe_unread, cn.M(36.0f), cn.M(36.0f), false, null);
            H1 = new vj9(R.raw.swipe_delete, cn.M(36.0f), cn.M(36.0f), false, null);
            M1 = new vj9(R.raw.swipe_unpin, cn.M(36.0f), cn.M(36.0f), false, null);
            L1 = new vj9(R.raw.swipe_pin, cn.M(36.0f), cn.M(36.0f), false, null);
            I1 = new vj9(R.raw.swipe_community_ungroup, cn.M(28.0f), cn.M(28.0f), false, null);
            k();
        }
    }

    public static Drawable O0(int i10, Drawable drawable) {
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

    public static boolean O1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        return ((((((float) Color.blue(i11)) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f) + (((((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f) + ((((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f)) * 0.2126f)) > 0.705f || (blue * 0.0722f) + ((green * 0.7152f) + (red * 0.2126f)) > 0.705f;
    }

    public static dv7 P(int i10, int i11) {
        int i12;
        int i13;
        dv7 dv7Var = new dv7(false, -2368069, -9722489, -2762611, -7817084);
        if (i10 <= 0 || i11 <= 0) {
            Point point = cn.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            xid c10 = mjd.c();
            r1 = c10 != null ? c10.a : null;
            i12 = max;
            i13 = min;
        } else {
            i13 = i10;
            i12 = i11;
        }
        if (r1 == null) {
            r1 = r0c.c(1.0f, R.raw.default_pattern, i13, i12, -16777216, 2);
        }
        dv7Var.v(34, r1);
        dv7Var.w(dv7Var.f());
        return dv7Var;
    }

    public static float[] P0(int i10) {
        ThreadLocal threadLocal = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? km : jm : im : hm : gm;
        float[] fArr = (float[]) threadLocal.get();
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[3];
        threadLocal.set(fArr2);
        return fArr2;
    }

    public static void Q(Context context) {
        O(context);
        if (I0 == null) {
            TextPaint textPaint = new TextPaint(1);
            I0 = textPaint;
            TextPaint h10 = xyb.h(textPaint, 1);
            J0 = h10;
            h10.setTypeface(cn.o());
            t0 = new Paint(1);
            q0 = new Paint(1);
            x0 = new Paint(1);
        }
        I0.setTextSize(cn.M(12.0f));
        J0.setTextSize(cn.M(13.0f));
        if (y0 == null) {
            Resources resources = context.getResources();
            y0 = new TextPaint[2];
            z0 = new TextPaint[2];
            C0 = new TextPaint[2];
            E0 = new TextPaint[2];
            for (int i10 = 0; i10 < 2; i10++) {
                y0[i10] = new TextPaint(1);
                y0[i10].setTypeface(cn.o());
                z0[i10] = new TextPaint(1);
                z0[i10].setTypeface(cn.o());
                C0[i10] = new TextPaint(1);
                E0[i10] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            A0 = textPaint2;
            TextPaint h11 = xyb.h(textPaint2, 1);
            B0 = h11;
            TextPaint h12 = xyb.h(h11, 1);
            D0 = h12;
            F0 = xyb.h(h12, 1);
            G0 = new TextPaint(1);
            H0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            K0 = textPaint3;
            TextPaint h13 = xyb.h(textPaint3, 1);
            L0 = h13;
            M0 = xyb.h(h13, 1);
            N0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            O0 = textPaint4;
            textPaint4.setTypeface(cn.o());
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
            U0 = new dw7();
            V0 = resources.getDrawable(R.drawable.list_warning_sign);
            W0 = resources.getDrawable(R.drawable.list_reorder).mutate();
            Z0 = resources.getDrawable(R.drawable.list_mute).mutate();
            a1 = resources.getDrawable(R.drawable.list_unmute).mutate();
            b1 = resources.getDrawable(R.drawable.mini_ephemeral_hidden_16).mutate();
            c1 = resources.getDrawable(R.drawable.verified_area).mutate();
            d1 = new cca(0);
            e1 = new cca(1);
            f1 = new cca(2);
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
            float M10 = cn.M(12.0f);
            float M11 = cn.M(12.0f);
            rectF.set(M10 - cn.M(5.0f), M11 - cn.M(5.0f), cn.M(5.0f) + M10, cn.M(5.0f) + M11);
            U4[2].arcTo(rectF, -160.0f, -110.0f, true);
            U4[2].arcTo(rectF, 20.0f, -110.0f, true);
            U4[0].moveTo(M10, cn.M(8.0f) + M11);
            U4[0].lineTo(M10, cn.M(2.0f) + M11);
            U4[0].lineTo(cn.M(3.0f) + M10, cn.M(5.0f) + M11);
            U4[0].close();
            U4[0].moveTo(M10, M11 - cn.M(8.0f));
            U4[0].lineTo(M10, M11 - cn.M(2.0f));
            U4[0].lineTo(M10 - cn.M(3.0f), M11 - cn.M(5.0f));
            U4[0].close();
            n();
        }
        D0.setTextSize(cn.M(14.0f));
        F0.setTextSize(cn.M(12.0f));
        G0.setTextSize(cn.M(12.0f));
        G0.setTypeface(cn.o());
        H0.setTextSize(cn.M(12.0f));
        H0.setTypeface(cn.o());
        K0.setTextSize(cn.M(13.0f));
        L0.setTextSize(cn.M(11.0f));
        M0.setTextSize(cn.M(15.0f));
        N0.setTextSize(cn.M(15.0f));
        O0.setTextSize(cn.M(10.0f));
        A0.setTextSize(cn.M(16.0f));
        B0.setTextSize(cn.M(16.0f));
    }

    public static k8c Q0(String str) {
        return (k8c) H.get(str);
    }

    public static a8c R(Context context) {
        return S(context, v0(null, o5, false), v0(null, p5, false));
    }

    public static Drawable R0(String str) {
        return (Drawable) Vl.get(str);
    }

    public static a8c S(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(R.drawable.search_dark).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(R.drawable.search_dark_activated).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        a8c a8cVar = new a8c();
        a8cVar.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_focused}, mutate2);
        a8cVar.addState(new int[]{android.R.attr.state_focused}, mutate2);
        a8cVar.addState(StateSet.WILD_CARD, mutate);
        return a8cVar;
    }

    public static Drawable S0(String str, h8c h8cVar) {
        Drawable drawable = h8cVar != null ? h8cVar.getDrawable(str) : null;
        return drawable != null ? drawable : (Drawable) Vl.get(str);
    }

    public static a8c T(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        a8c a8cVar = new a8c();
        a8cVar.setEnterFadeDuration(1);
        a8cVar.setExitFadeDuration(j38.d3);
        a8cVar.addState(new int[]{android.R.attr.state_selected}, mutate2);
        a8cVar.addState(new int[0], mutate);
        return a8cVar;
    }

    public static SparseIntArray T0(File file, String str, String[] strArr) {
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
                                    int d10 = tpf.d(substring);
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
                        tk4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                tk4.g(e, z10);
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
            tk4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static l4a U(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new c8c(i11, i12, i13, i14, f10));
    }

    public static float U0(float f10) {
        return (f10 >= 0.0f || I.o()) ? f10 : -f10;
    }

    public static void V(Context context) {
        if (O1 == null) {
            N1 = new TextPaint(1);
            Resources resources = context.getResources();
            O1 = resources.getDrawable(R.drawable.verified_area).mutate();
            P1 = resources.getDrawable(R.drawable.verified_check).mutate();
            p();
        }
        N1.setTextSize(cn.M(16.0f));
    }

    public static Paint V0(h8c h8cVar) {
        Paint c10;
        return (h8cVar == null || (c10 = h8cVar.c("paintDivider")) == null) ? W0("paintDivider") : c10;
    }

    public static l4a W(int i10, int i11, int i12) {
        z.setColor(-1);
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new i8c(i11, i12));
    }

    public static Paint W0(String str) {
        if (Objects.equals(str, "paintDivider")) {
            return h0;
        }
        int N02 = N0(str);
        return N02 != 0 ? X.c(N02) : (Paint) Xl.get(str);
    }

    public static l4a X(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), a0(cn.M(f10), cn.M(f11), i10), new i8c(f10, f11));
    }

    public static Drawable X0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = y50.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static l4a Y(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new i8c(i11, i12, i13, i14));
    }

    public static Drawable Y0(Context context, int i10, int i11) {
        return X0(context, i10, v0(null, i11, false));
    }

    public static ShapeDrawable Z(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable Z0(boolean z10) {
        File file;
        int i10;
        Throwable th2;
        FileInputStream fileInputStream;
        int i11 = dm.get(ye);
        xid xidVar = null;
        if (i11 != 0) {
            int i12 = dm.get(ze);
            int i13 = dm.get(Ae);
            int i14 = dm.get(Be);
            dm.get(Ce, -1);
            j8c i15 = I.i(false);
            if (i15 != null && !TextUtils.isEmpty(i15.o) && M == null) {
                xidVar = mjd.d(i15.o);
            }
            if (i12 == 0 && xidVar == null) {
                return new ColorDrawable(i11);
            }
            dv7 dv7Var = new dv7(false, i11, i12, i13, i14);
            if (xidVar != null) {
                dv7Var.v((int) (i15.p * 100.0f), xidVar.a);
                dv7Var.w(dv7Var.f());
            }
            return dv7Var;
        }
        if (d0 > 0) {
            k8c k8cVar = I;
            if (k8cVar.b != null || k8cVar.d != null) {
                String str = k8cVar.d;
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
                                    int M10 = cn.M(100.0f);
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
                                        tk4.g(e10, true);
                                        return bitmapDrawable;
                                    }
                                } catch (Throwable th3) {
                                    fileInputStream = fileInputStream2;
                                    th2 = th3;
                                    try {
                                        tk4.g(th2, true);
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        return null;
                                    } finally {
                                    }
                                }
                            } else {
                                Bitmap m12 = m1(new FileInputStream(file), i10);
                                if (m12 != null) {
                                    return new BitmapDrawable(m12);
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            fileInputStream = null;
                        }
                    } catch (Exception e11) {
                        tk4.g(e11, true);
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

    public static int a(float f10, float f11, int i10) {
        float[] P02 = P0(5);
        Color.colorToHSV(i10, P02);
        float f12 = P02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            P02[1] = qhf.a(f12 + f10, 0.0f, 1.0f);
        }
        P02[2] = qhf.a(P02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static ShapeDrawable a0(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static int a1(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static int b(int i10, int i11) {
        float[] P02 = P0(5);
        Color.colorToHSV(i11, P02);
        float f10 = P02[0];
        float f11 = P02[1];
        Color.colorToHSV(i10, P02);
        P02[0] = f10;
        P02[1] = cn.V1(P02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static InsetDrawable b0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(cn.O(2.0f), 0.0f, cn.O(0.33f), q1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
    }

    public static String b1(g8c g8cVar) {
        String str;
        if (g8cVar == null || TextUtils.isEmpty(g8cVar.c) || g8cVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (g8cVar.i) {
            sb2.append("blur");
        }
        if (g8cVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = g8cVar.d;
        if (i10 == 0) {
            str = "https://attheme.org?slug=" + g8cVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (g8cVar.d >> 8)) & 255), Byte.valueOf((byte) (g8cVar.d & j38.d4))).toLowerCase();
            int i11 = g8cVar.e;
            String lowerCase2 = i11 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (g8cVar.e >> 8)) & 255), Byte.valueOf((byte) (g8cVar.e & j38.d4))).toLowerCase() : null;
            int i12 = g8cVar.f;
            String lowerCase3 = i12 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (g8cVar.f >> 8)) & 255), Byte.valueOf((byte) (g8cVar.f & j38.d4))).toLowerCase() : null;
            int i13 = g8cVar.g;
            String lowerCase4 = i13 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (g8cVar.g >> 8)) & 255), Byte.valueOf((byte) (g8cVar.g & j38.d4))).toLowerCase() : null;
            if (lowerCase2 != null) {
                if (lowerCase3 == null) {
                    StringBuilder l10 = y50.l(rl4.r(lowerCase, "-", lowerCase2), "&rotation=");
                    l10.append(g8cVar.h);
                    lowerCase = l10.toString();
                } else if (lowerCase4 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(lowerCase);
                    sb3.append("~");
                    sb3.append(lowerCase2);
                    sb3.append("~");
                    sb3.append(lowerCase3);
                    lowerCase = y50.k(sb3, "~", lowerCase4);
                } else {
                    lowerCase = lowerCase + "~" + lowerCase2 + "~" + lowerCase3;
                }
            }
            str = "https://attheme.org?slug=" + g8cVar.c + "&intensity=" + ((int) (g8cVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() <= 0) {
            return str;
        }
        StringBuilder l11 = y50.l(str, "&mode=");
        l11.append(sb2.toString());
        return l11.toString();
    }

    public static void c(String str, Drawable drawable, int i10) {
        Vl.put(str, drawable);
        Wl.put(str, Integer.valueOf(i10));
    }

    public static l4a c0(int i10, int i11) {
        return d0(i10, i11, -1);
    }

    public static boolean c1() {
        return P && I.m0 != null;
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
    public static l4a d0(int i10, int i11, int i12) {
        Drawable drawable;
        if (i11 != 1 && i11 != 5) {
            if (i11 == 1 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) {
                z.setColor(-1);
                drawable = new b8c(i11, i12);
            } else if (i11 == 2) {
                drawable = new ColorDrawable(-1);
            }
            l4a l4aVar = new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
            if (i11 == 1) {
                if (i11 == 5) {
                    l4aVar.setRadius(-1);
                }
                return l4aVar;
            }
            if (i12 <= 0) {
                i12 = cn.M(20.0f);
            }
            l4aVar.setRadius(i12);
            return l4aVar;
        }
        drawable = null;
        l4a l4aVar2 = new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
        if (i11 == 1) {
        }
    }

    public static boolean d1(int i10) {
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        float f10 = P02[1];
        return f10 > 0.1f && f10 < 0.9f;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = gl;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, q1(0.1f, -1));
            }
        }
        int[] iArr = Zl;
        int i11 = la;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int L12 = L1(sparseIntArray2);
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
            sparseIntArray2.put(i15, t(L12, z10, false));
        }
        int i16 = ll;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, t(L12, z10, true));
        }
        int i17 = ml;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, u(z10, false, true, i12));
        }
        int i18 = nl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, u(z10, true, true, L12));
        }
        int i19 = ol;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, u(z10, false, false, i12));
        }
        int i20 = pl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, u(z10, true, false, L12));
        }
    }

    public static l4a e0(int i10, int i11) {
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean e1(int i10) {
        return dm.indexOfKey(i10) >= 0;
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = Zl;
        int i10 = la;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int L12 = L1(sparseIntArray2);
        int i12 = al;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, v(i11, z10, false));
        }
        int i13 = bl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, v(L12, z10, true));
        }
        int i14 = cl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i11, z10, false));
        }
        int i15 = dl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(L12, z10, true));
        }
        int i16 = fl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Lb;
            sparseIntArray2.put(i16, q1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = el;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Jd;
                sparseIntArray2.put(i18, q1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    public static oca f0(int i10, View view, View view2, h8c h8cVar) {
        return new oca(view, view2, new ora(h8cVar), i10);
    }

    public static boolean f1() {
        k8c k8cVar = I;
        if (k8cVar.W && k8cVar.c0 == n) {
            return false;
        }
        return dm.indexOfKey(ye) >= 0 || d0 > 0 || !TextUtils.isEmpty(e0);
    }

    public static void g(Drawable drawable) {
        int i10 = dm.get(sd);
        boolean z10 = (drawable instanceof dv7) && i10 == 0;
        if (i10 == 0) {
            i10 = TLObject.FLAG_30;
        }
        mra mraVar = X;
        mraVar.i(3).c.a(i10);
        if (!z10) {
            mraVar.g(3, null, null);
            mraVar.f(3, null, j38.d4);
            return;
        }
        dv7 dv7Var = (dv7) drawable;
        Bitmap bitmap = dv7Var.h;
        int i11 = i6b.W;
        mraVar.g(3, bitmap, new eg9(dv7Var, (byte) 15));
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, 2.5f);
        cn.p2(colorMatrix, 0.75f);
        mraVar.f(3, colorMatrix, 64);
    }

    public static l4a g0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean g1() {
        return em != null;
    }

    public static void h() {
        Drawable drawable = b0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static l4a h0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean h1(h8c h8cVar) {
        return h8cVar != null ? h8cVar.e() : yxa.B0;
    }

    public static void i(Drawable drawable) {
        int valueAt;
        int valueAt2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        Bitmap bitmap;
        eg9 eg9Var;
        if (m2 == null) {
            return;
        }
        W = Z;
        Y = a0;
        boolean z11 = yxa.B0;
        int i13 = Wc;
        if (z11) {
            int v02 = v0(null, oa, false);
            int v03 = v0(null, ya, false);
            valueAt = or2.l(v03, v02);
            valueAt2 = or2.l(or2.p(v03, Math.min(j38.d4, Color.alpha(v03) << 1)), v02);
            W = valueAt;
            Y = valueAt2;
        } else {
            int indexOfKey = dm.indexOfKey(i13);
            valueAt = indexOfKey >= 0 ? dm.valueAt(indexOfKey) : W;
            int indexOfKey2 = dm.indexOfKey(Xc);
            valueAt2 = indexOfKey2 >= 0 ? dm.valueAt(indexOfKey2) : Y;
        }
        mra mraVar = X;
        if (z11 || !((((z10 = drawable instanceof dv7)) || (drawable instanceof BitmapDrawable)) && ol6.e(32))) {
            mraVar.g(1, null, null);
            mraVar.g(2, null, null);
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
            C1(i11, S3);
            C1(i11, B3);
            C1(i11, C3);
            C1(i11, D3);
            C1(i11, E3);
            m2.setColor(v0(null, i11, false));
            n2.setColor(v0(null, i11, false));
            o2.setColor(v0(null, i11, false));
            m2.linkColor = v0(null, i12, false);
            p2.setColor(v0(null, i11, false));
            C1(i10, w4);
            C1(i10, k4);
            C1(i10, l4);
            C1(i10, o4);
            C1(i10, r4);
            C1(i10, s4);
            C1(i10, u4);
            C1(i10, t4);
            C1(i10, p4);
            K2.setColor(v0(null, z11 ? Ba : yd, false));
            Drawable drawable2 = m4;
            if (z11) {
                C1(i10, drawable2);
                C1(i10, n4);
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
                dv7 dv7Var = (dv7) drawable;
                bitmap = dv7Var.h;
                int i16 = i6b.W;
                eg9Var = new eg9(dv7Var, (byte) 15);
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
                        cn.p2(colorMatrix, 0.94f);
                        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        drawable.draw(new Canvas(bitmap));
                        drawable.setColorFilter(colorFilter);
                        Utilities.blurBitmap(bitmap, 3);
                        tm = bitmap;
                    }
                } else {
                    bitmap = tm;
                }
                eg9Var = null;
            } else {
                bitmap = null;
                eg9Var = null;
            }
            mraVar.g(1, bitmap, eg9Var);
            mraVar.g(2, bitmap, eg9Var);
            B1(-1, S3);
            B1(-1, B3);
            B1(-1, C3);
            B1(-1, D3);
            B1(-1, E3);
            m2.setColor(-1);
            n2.setColor(-1);
            o2.setColor(-1);
            m2.linkColor = -1;
            p2.setColor(-1);
            K2.setColor(-1);
            B1(-1, w4);
            B1(-1, k4);
            B1(-1, l4);
            B1(-1, o4);
            B1(-1, r4);
            B1(-1, s4);
            B1(-1, u4);
            B1(-1, t4);
            B1(-1, p4);
        }
        mraVar.i(1).c.a(valueAt);
        mraVar.i(2).c.a(valueAt2);
        if (mraVar.a[0].g == null || !(dm.indexOfKey(i13) < 0 || (drawable instanceof dv7) || (drawable instanceof BitmapDrawable))) {
            mraVar.f(1, null, j38.d4);
            mraVar.f(2, null, j38.d4);
            return;
        }
        ColorMatrix colorMatrix2 = new ColorMatrix();
        if (drawable instanceof dv7) {
            if (((dv7) drawable).s >= 0.0f) {
                colorMatrix2.setSaturation(1.6f);
                cn.p2(colorMatrix2, I.o() ? 0.97f : 0.92f);
                cn.h(colorMatrix2, I.o() ? 0.12f : -0.06f);
            } else {
                colorMatrix2.setSaturation(1.1f);
                cn.p2(colorMatrix2, I.o() ? 0.4f : 0.8f);
                cn.h(colorMatrix2, I.o() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix2.setSaturation(1.6f);
            cn.p2(colorMatrix2, I.o() ? 0.9f : 0.84f);
            cn.h(colorMatrix2, I.o() ? -0.04f : 0.06f);
        }
        mraVar.f(1, colorMatrix2, j38.d4);
        ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
        cn.i(colorMatrix3, 0.26f);
        cn.p2(colorMatrix3, 0.92f);
        mraVar.f(2, colorMatrix3, j38.d4);
    }

    public static boolean i0(k8c k8cVar, j8c j8cVar, boolean z10) {
        boolean z11 = false;
        if (j8cVar == null || k8cVar == null || k8cVar.f0 == null) {
            return false;
        }
        int i10 = j8cVar.a;
        boolean z12 = i10 == k8cVar.c0;
        k8cVar.e0.remove(i10);
        k8cVar.f0.remove(j8cVar);
        TLRPC.TL_theme tL_theme = j8cVar.r;
        if (tL_theme != null) {
            k8cVar.g0.remove(tL_theme.id);
        }
        g8c g8cVar = j8cVar.y;
        if (g8cVar != null) {
            g8cVar.a();
        }
        if (z12) {
            k8cVar.u(((j8c) k8cVar.f0.get(0)).a);
        }
        if (z10) {
            y1(k8cVar, true, false, false, false, false);
            if (j8cVar.r != null) {
                pq7 v12 = pq7.v1(j8cVar.t);
                if (z12 && k8cVar == J) {
                    z11 = true;
                }
                v12.N4(k8cVar, j8cVar, z11, true);
            }
        }
        return z12;
    }

    public static boolean i1() {
        return I.o();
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
        C1(Vd, b3);
        fh7 fh7Var = g3;
        int i13 = la;
        C1(i13, fh7Var);
        fh7 fh7Var2 = h3;
        int i14 = Oc;
        C1(i14, fh7Var2);
        C1(i13, k3);
        C1(i14, l3);
        C1(ub, s3);
        C1(vb, t3);
        Drawable drawable = u3;
        int i15 = wb;
        C1(i15, drawable);
        Drawable drawable2 = v3;
        int i16 = xb;
        C1(i16, drawable2);
        C1(i15, w3);
        C1(i16, x3);
        Drawable drawable3 = z3;
        int i17 = dd;
        C1(i17, drawable3);
        C1(i17, A3);
        C1(i11, B3);
        C1(i11, C3);
        C1(i11, D3);
        C1(i11, E3);
        C1(i11, F3);
        Drawable drawable4 = k4;
        int i18 = Vc;
        C1(i18, drawable4);
        C1(i18, l4);
        C1(i18, o4);
        C1(i18, r4);
        C1(i18, s4);
        Drawable drawable5 = u4;
        int i19 = ad;
        C1(i19, drawable5);
        C1(i18, t4);
        C1(i18, p4);
        Drawable drawable6 = G3;
        int i20 = id;
        C1(i20, drawable6);
        Drawable drawable7 = H3;
        int i21 = jd;
        C1(i21, drawable7);
        Drawable drawable8 = I3;
        int i22 = Cb;
        C1(i22, drawable8);
        Drawable drawable9 = J3;
        int i23 = Db;
        C1(i23, drawable9);
        C1(i20, K3);
        C1(i21, L3);
        C1(i22, M3);
        C1(i23, N3);
        C1(i20, O3);
        C1(i21, P3);
        C1(i22, Q3);
        C1(i23, R3);
        Drawable drawable10 = T3;
        int i24 = kd;
        C1(i24, drawable10);
        C1(i11, S3);
        C1(i24, U3);
        C1(i24, V3);
        C1(ld, W3);
        C1(md, X3);
        C1(Eb, Y3);
        C1(Fb, Z3);
        C1(nd, a4);
        Drawable drawable11 = c4;
        int i25 = Gb;
        C1(i25, drawable11);
        Drawable drawable12 = b4;
        int i26 = od;
        C1(i26, drawable12);
        C1(rd, d4);
        C1(Zc, e4);
        C1(i19, f4);
        Drawable drawable13 = g4;
        int i27 = sf;
        C1(i27, drawable13);
        C1(i27, h4);
        C1(i27, i4);
        C1(i26, v4);
        C1(i18, w4);
        C1(i26, x4);
        Drawable drawable14 = y4;
        int i28 = nf;
        C1(i28, drawable14);
        C1(i28, z4);
        for (int i29 = 0; i29 < 2; i29++) {
            C1(i26, A4[i29]);
            C1(pd, B4[i29]);
            C1(i25, C4[i29]);
            C1(Hb, D4[i29]);
        }
        C1(tb, I4);
        Drawable drawable15 = J4;
        int i30 = l7;
        C1(i30, drawable15);
        C1(ka, K4);
        C1(i30, P4);
        Drawable drawable16 = Q4;
        int i31 = mj;
        C1(i31, drawable16);
        C1(i30, R4);
        C1(i31, S4);
        int i32 = 0;
        while (true) {
            slb[] slbVarArr = o3;
            if (i32 >= slbVarArr.length) {
                break;
            }
            C1(j9, slbVarArr[i32]);
            i32++;
        }
        for (int i33 = 0; i33 < 5; i33++) {
            Drawable[][] drawableArr = O4;
            A1(drawableArr[i33][0], v0(null, Te, false), false);
            A1(drawableArr[i33][0], v0(null, fd, false), true);
            A1(drawableArr[i33][1], v0(null, Ue, false), false);
            A1(drawableArr[i33][1], v0(null, gd, false), true);
        }
        Drawable[] drawableArr2 = N4;
        A1(drawableArr2[0], v0(null, cf, false), false);
        A1(drawableArr2[0], v0(null, df, false), true);
        A1(drawableArr2[1], v0(null, Bc, false), false);
        A1(drawableArr2[1], v0(null, Cc, false), true);
        Drawable[] drawableArr3 = M4;
        B1(v0(null, bf, false), drawableArr3[0]);
        B1(v0(null, Ac, false), drawableArr3[1]);
        Drawable[] drawableArr4 = G4;
        B1(v0(null, vd, false), drawableArr4[0]);
        B1(v0(null, Ib, false), drawableArr4[1]);
        Drawable[] drawableArr5 = H4;
        B1(v0(null, i20, false), drawableArr5[0]);
        B1(v0(null, i22, false), drawableArr5[1]);
        C1(Ee, c3);
        C1(i12, d3);
        int v02 = v0(null, kc, false) == -1 ? v0(null, lb, false) : -1;
        B1(v02, E4[1]);
        B1(v02, F4[1]);
        B1(v0(null, X9, false), L4);
        if (z11 || b) {
            if (!yxa.B0 || b) {
                return;
            }
            h();
        } else {
            h();
            g(b0);
        }
    }

    public static k8c j0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            k8c k8cVar = new k8c();
            k8cVar.a = str;
            k8cVar.J = tL_theme;
            k8cVar.b = file.getAbsolutePath();
            k8cVar.I = hwc.w0;
            String[] strArr = new String[1];
            D(T0(new File(k8cVar.b), null, strArr), k8cVar);
            if (TextUtils.isEmpty(strArr[0])) {
                e0 = null;
                return k8cVar;
            }
            String str2 = strArr[0];
            k8cVar.c = ejd.d(str2).getAbsolutePath();
            try {
                Uri parse = Uri.parse(str2);
                k8cVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            k8cVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            k8cVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            k8cVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && cn.U1(queryParameter3.charAt(6))) {
                                k8cVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && cn.U1(queryParameter3.charAt(13))) {
                                k8cVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && cn.U1(queryParameter3.charAt(20))) {
                                k8cVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            k8cVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        k8cVar.H = Utilities.z(queryParameter2).intValue();
                    }
                    if (k8cVar.H == 0) {
                        k8cVar.H = 50;
                    }
                }
            } catch (Throwable th2) {
                tk4.g(th2, true);
            }
            return k8cVar;
        } catch (Exception e10) {
            tk4.g(e10, true);
            return null;
        }
    }

    public static boolean j1() {
        return !I.o();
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
                vj9 vj9Var = s1;
                vj9Var.d0 = true;
                int i12 = G7;
                vj9Var.M(v0(null, i12, true), "Arrow1");
                s1.M(v0(null, i12, true), "Arrow2");
                s1.M(v0(null, i11, true), "Box2");
                s1.M(v0(null, i11, true), "Box1");
                s1.j();
                A1 = false;
                s1.F(true);
                vj9 vj9Var2 = v1;
                vj9Var2.d0 = true;
                int i13 = Y8;
                vj9Var2.M(v0(null, i13, true), "Arrow");
                v1.M(v0(null, i13, true), "Line");
                v1.j();
                vj9 vj9Var3 = w1;
                vj9Var3.d0 = true;
                vj9Var3.M(v0(null, i13, true), "Arrow");
                w1.M(v0(null, i13, true), "Line");
                w1.j();
                vj9 vj9Var4 = x1;
                vj9Var4.d0 = true;
                int i14 = W8;
                vj9Var4.M(v0(null, i14, true), "Line 1");
                x1.M(v0(null, i14, true), "Line 2");
                x1.M(v0(null, i14, true), "Line 3");
                x1.M(v0(null, i13, true), "Cup Red");
                x1.M(v0(null, i13, true), "Box");
                x1.j();
                z1 = false;
                vj9 vj9Var5 = t1;
                vj9Var5.d0 = true;
                vj9Var5.M(v0(null, i14, true), "Arrow");
                t1.M(v0(null, i13, true), "Box2");
                t1.M(v0(null, i13, true), "Box1");
                t1.j();
                y1 = false;
                vj9 vj9Var6 = u1;
                vj9Var6.d0 = true;
                vj9Var6.M(v0(null, i13, true), "Arrow1");
                u1.M(v0(null, X8, true), "Arrow2");
                u1.M(v0(null, i13, true), "Box2");
                u1.M(v0(null, i13, true), "Box1");
                u1.j();
                int v02 = v0(null, A6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                p3 = new PorterDuffColorFilter(v02, mode);
                q3 = new PorterDuffColorFilter(v0(null, Qc, false), mode);
                d29.d().b();
                return;
            }
            C1(i11, drawableArr[i10]);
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

    public static boolean k1(j8c j8cVar) {
        k8c k8cVar = j8cVar.b;
        if (k8cVar == null) {
            return false;
        }
        if (k8cVar.k().equals("Blue") && j8cVar.a == 99) {
            return true;
        }
        if (j8cVar.b.k().equals("Day") && j8cVar.a == 9) {
            return true;
        }
        return (j8cVar.b.k().equals("Night") || j8cVar.b.k().equals("Dark Blue")) && j8cVar.a == 0;
    }

    public static void l(boolean z10) {
        k8c k8cVar;
        if (M == null) {
            if (z10) {
                k8c k8cVar2 = I;
                k8c k8cVar3 = J;
                if (k8cVar2 != k8cVar3) {
                    if (k8cVar2 == null || !(k8cVar3 == null || k8cVar2.o() == J.o())) {
                        R = true;
                        i = SystemClock.elapsedRealtime();
                        Q = true;
                        K1(J, true, -1, null);
                        Q = false;
                        return;
                    }
                    return;
                }
                return;
            }
            k8c k8cVar4 = K;
            if (k8cVar4 != null && k8cVar4.o() && o != 0 && (k8cVar = L) != null) {
                k8cVar4 = k8cVar;
            }
            k8c k8cVar5 = I;
            if (k8cVar5 != k8cVar4) {
                if (k8cVar5 == null || !(k8cVar4 == null || k8cVar5.o() == k8cVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    K1(k8cVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static Bitmap l0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        av5 c10 = av5.c(str);
        xid d10 = mjd.d(str);
        if (d10 == null && document != null) {
            ok4.I(hwc.w0);
            File M10 = ok4.M(document, null, true, true);
            if (M10.exists()) {
                d10 = mjd.e(c10, new yrb(M10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = hwc.w0;
        v7c v7cVar = new v7c(z10, str, (byte) 0);
        qv3 qv3Var = kjd.e;
        cn.g3(new fec(i10, (Object) str, (Object) v7cVar, (byte) 10));
        return null;
    }

    public static void l1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (zArr[i10]) {
            return;
        }
        if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && hwc.h(i10).o()) {
            zArr[i10] = true;
            TLMethod_account_getThemes tLMethod_account_getThemes = new TLMethod_account_getThemes();
            tLMethod_account_getThemes.format = "android";
            if (!x57.e0(i10).E0.isEmpty()) {
                tLMethod_account_getThemes.hash = E[i10];
            }
            if (g41.a) {
                Log.i("theme", "loading remote themes, hash " + tLMethod_account_getThemes.hash);
            }
            ConnectionsManager.getInstance(i10).sendRequest(tLMethod_account_getThemes, new az0(i10, (byte) 6));
        }
    }

    public static void m(Paint paint) {
        paint.setShadowLayer(cn.O(1.0f), 0.0f, cn.O(0.33f), a);
    }

    public static ColorFilter m0(h8c h8cVar) {
        return h8cVar != null ? h8cVar.b() : p3;
    }

    public static Bitmap m1(FileInputStream fileInputStream, int i10) {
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
            Point point = cn.q;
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
                tk4.g(th2, true);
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
                C1(U8, X0);
                Drawable drawable = Y0;
                int i20 = V8;
                C1(i20, drawable);
                C1(o9, Q0);
                C1(A6, P0);
                Drawable drawable2 = S0;
                int i21 = p9;
                C1(i21, drawable2);
                C1(i21, T0);
                C1(q9, U0);
                C1(s9, V0);
                C1(i20, h1);
                C1(i20, i1);
                C1(i15, j1);
                C1(i20, W0);
                Drawable drawable3 = Z0;
                int i22 = v9;
                C1(i22, drawable3);
                C1(i22, a1);
                C1(i22, b1);
                C1(i18, k1);
                C1(T5, l1);
                C1(ik, m1);
                C1(i19, n1);
                C1(i19, o1);
                C1(i19, p1);
                C1(i12, r1);
                C1(t9, c1);
                C1(u9, g1);
                C1(u8, q1);
                cca ccaVar = d1;
                int i23 = d9;
                C1(i23, ccaVar);
                C1(i23, e1);
                C1(i23, f1);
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

    public static i70 n0(fi7 fi7Var) {
        HashMap hashMap = Y4;
        if (hashMap == null || fi7Var == null) {
            return null;
        }
        return (i70) hashMap.get(fi7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n1(boolean z10) {
        String str;
        TLRPC.Document document;
        boolean z11;
        float f10;
        float f11;
        TLRPC.WallPaper wallPaper;
        if (b0 != null) {
            return;
        }
        k8c k8cVar = I;
        boolean z12 = k8cVar.W && k8cVar.c0 == n;
        j8c i10 = k8cVar.i(false);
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
        k8c k8cVar2 = I;
        g8c g8cVar = k8cVar2.m0;
        if (g8cVar != null) {
            f11 = g8cVar.k;
        } else {
            if (i10 == null) {
                f10 = k8cVar2.H;
                int i11 = (int) f10;
                if (!z10) {
                    pv3 pv3Var = Utilities.i;
                    w47 w47Var = new w47(g8cVar, str, i11, z11, document, z12);
                    d = w47Var;
                    pv3Var.b(w47Var);
                    return;
                }
                Drawable o12 = o1(g8cVar, str, i11, z11, document, z12);
                M();
                if (!b) {
                    i(o12);
                    g(o12);
                }
                j38.e().k(j38.I4, new Object[0]);
                return;
            }
            f11 = i10.p;
        }
        f10 = f11 * 100.0f;
        int i112 = (int) f10;
        if (!z10) {
        }
    }

    public static void o() {
        k8c k8cVar;
        k8c k8cVar2 = M;
        if (k8cVar2 == null) {
            return;
        }
        O = false;
        if (R && (k8cVar = J) != null) {
            q(k8cVar, true, true);
        } else if (!P) {
            q(k8cVar2, true, false);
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
            tk4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                try {
                    Typeface typeface = cn.a;
                    cn.D(open2, new FileOutputStream(file));
                    open2.close();
                } finally {
                }
            } catch (Exception e11) {
                tk4.g(e11, true);
            }
        }
        return file;
    }

    public static Drawable o1(g8c g8cVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        rq2 F10 = F(I, g8cVar, dm, str, e0, d0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) F10.d;
        f0 = bool != null ? bool.booleanValue() : f0;
        Boolean bool2 = (Boolean) F10.e;
        g0 = bool2 != null ? bool2.booleanValue() : g0;
        Boolean bool3 = (Boolean) F10.f;
        V = bool3 != null ? bool3.booleanValue() : V;
        Drawable drawable = (Drawable) F10.b;
        b0 = drawable != null ? drawable : b0;
        int[] q10 = cn.q(drawable);
        int i11 = q10[0];
        Z = i11;
        W = i11;
        int i12 = q10[1];
        a0 = i12;
        Y = i12;
        h();
        return drawable;
    }

    public static void p() {
        if (O1 == null) {
            return;
        }
        N1.setColor(v0(null, A6, false));
        N1.linkColor = v0(null, D6, false);
        C1(ii, O1);
        C1(ji, P1);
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

    public static void p1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            um[i12] = (i10 << 16) | i11;
        }
    }

    public static void q(k8c k8cVar, boolean z10, boolean z11) {
        SparseIntArray T02;
        String[] split;
        if (k8cVar != null) {
            om++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (k8cVar.b == null && k8cVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = pq7.f1().edit();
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
                        SharedPreferences.Editor edit2 = pq7.f1().edit();
                        edit2.putString("theme", k8cVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = k8cVar.d;
                    if (str != null) {
                        T02 = T0(null, str, null);
                        cm = T02;
                    } else {
                        T02 = T0(new File(k8cVar.b), null, strArr);
                        cm = T02;
                    }
                    d0 = T02.get(a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (k8cVar.c != null) {
                                new File(k8cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        k8cVar.c = null;
                        e0 = null;
                    } else {
                        String str2 = strArr[0];
                        e0 = str2;
                        String absolutePath = ejd.d(str2).getAbsolutePath();
                        try {
                            String str3 = k8cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(k8cVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        k8cVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(e0);
                            k8cVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i10 = 0; i10 < split.length; i10++) {
                                    if ("blur".equals(split[i10])) {
                                        k8cVar.h = true;
                                    } else if ("motion".equals(split[i10])) {
                                        k8cVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            k8cVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    k8cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && cn.U1(queryParameter2.charAt(6))) {
                                        k8cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && cn.U1(queryParameter2.charAt(13))) {
                                        k8cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && cn.U1(queryParameter2.charAt(20))) {
                                        k8cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    k8cVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            tk4.g(th2, true);
                        }
                    }
                }
                if (!z11 && M == null) {
                    K = k8cVar;
                    if (I == J) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        cn.h3(new hz6((byte) 3), 2100L);
                    }
                }
                I = k8cVar;
                s1(false, false);
            } catch (Exception e10) {
                tk4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                pq7.v1(k8cVar.I).N4(k8cVar, k8cVar.i(false), z11, false);
            }
        }
    }

    public static Drawable q0() {
        Drawable r02 = r0();
        if (r02 != null || d == null) {
            return r02;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Utilities.i.b(new gu3(countDownLatch, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Exception e10) {
            tk4.g(e10, true);
        }
        return r0();
    }

    public static int q1(float f10, int i10) {
        return f10 == 1.0f ? i10 : or2.p(i10, qhf.b((int) (Color.alpha(i10) * f10), 0, j38.d4));
    }

    public static k8c r(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                j38.e().k(j38.D4, new Object[0]);
                k8c k8cVar = new k8c();
                k8cVar.a = str;
                k8cVar.J = tL_theme;
                k8cVar.b = file.getAbsolutePath();
                k8cVar.I = hwc.w0;
                M = B0();
                O = true;
                P = false;
                q(k8cVar, false, false);
                return k8cVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!cn.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            k8c k8cVar2 = (k8c) hashMap.get(str2);
            if (k8cVar2 == null) {
                k8cVar2 = new k8c();
                k8cVar2.a = str;
                k8cVar2.I = hwc.w0;
                ArrayList arrayList = F;
                arrayList.add(k8cVar2);
                G.add(k8cVar2);
                Collections.sort(arrayList, new zfa((byte) 16));
            } else {
                hashMap.remove(str2);
            }
            k8cVar2.J = tL_theme;
            k8cVar2.b = file2.getAbsolutePath();
            hashMap.put(k8cVar2.k(), k8cVar2);
            x1(true, false);
            q(k8cVar2, true, false);
            return k8cVar2;
        } catch (Exception e10) {
            tk4.g(e10, true);
            return null;
        }
    }

    public static Drawable r0() {
        Drawable drawable = c0;
        return drawable != null ? drawable : b0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int r1() {
        y7c y7cVar;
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
                            v1();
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
            if (!g && sensor != null && (y7cVar = qm) != null) {
                e.registerListener(y7cVar, sensor, 500000);
                g = true;
                if (g41.a) {
                    tk4.b("light sensor registered");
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

    public static slb s0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        slb[] slbVarArr = o3;
        slb slbVar = slbVarArr[i10];
        if (slbVar != null) {
            return slbVar;
        }
        if (i10 == 0) {
            slbVarArr[0] = new ftc(true);
        } else if (i10 == 1) {
            slbVarArr[1] = new xl2(true);
        } else if (i10 == 2) {
            slbVarArr[2] = new sqa(true);
        } else if (i10 == 3) {
            slbVarArr[3] = new qx8(null, true);
        } else if (i10 == 4) {
            slbVarArr[4] = new q4a(true);
        } else if (i10 == 5) {
            slbVarArr[5] = new xl2();
        }
        slb slbVar2 = slbVarArr[i10];
        slbVar2.d();
        slbVar2.b(v0(null, j9, false));
        return slbVar2;
    }

    public static void s1(boolean z10, boolean z11) {
        SparseIntArray clone = cm.clone();
        j8c i10 = I.i(false);
        boolean d10 = i10 != null ? i10.d(cm, clone) : true;
        f(cm, clone, I.o());
        e(cm, clone, I.o());
        fm = d10;
        dm = clone;
        if (!z11) {
            t1(!(LaunchActivity.R() instanceof yx1));
        }
        k();
        n();
        p();
        j(false, z10);
        cn.g3(new ps3((byte) 5, !O));
    }

    public static int t(int i10, boolean z10, boolean z11) {
        if (z10) {
            return q1(z11 ? 0.22f : 0.12f, -1);
        }
        int i11 = z11 ? -3813931 : -1972501;
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        return P02[1] > 0.02f ? b(i11, i10) : i11;
    }

    public static int t0(int i10) {
        return v0(null, i10, false);
    }

    public static void t1(boolean z10) {
        Drawable drawable = b0;
        if (drawable instanceof dv7) {
            S = ((dv7) drawable).g;
        } else {
            S = 0;
        }
        b0 = null;
        c0 = null;
        n1(z10);
    }

    public static int u(boolean z10, boolean z11, boolean z12, int i10) {
        if (z10) {
            return q1(z12 ? 0.62f : 0.18f, -1);
        }
        int i11 = z12 ? -6380376 : -2565928;
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        return (!z11 || P02[1] <= 0.02f) ? i11 : b(i11, i10);
    }

    public static int u0(int i10, h8c h8cVar) {
        Integer x02;
        return h8cVar != null ? (!h8cVar.e() || (x02 = x0(i10, h8cVar)) == null) ? h8cVar.h(i10) : x02.intValue() : v0(null, i10, false);
    }

    public static void u1(boolean z10) {
        if (!z10) {
            I.v(null);
        } else {
            P = false;
            t1(true);
        }
    }

    public static int v(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return q1(0.07f, -1);
        }
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        if (z10) {
            P02[2] = Math.min(1.0f, P02[2] + 0.07f);
            if (z11) {
                P02[1] = Math.min(1.0f, P02[1] + 0.02f);
            }
        } else {
            P02[2] = Math.max(0.0f, P02[2] - (z11 ? 0.06f : 0.03f));
            if (z11) {
                float f10 = P02[1];
                if (f10 > 0.02f) {
                    P02[1] = Math.min(1.0f, f10 + 0.02f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static int v0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer x02;
        return (!yxa.B0 || (x02 = x0(i10, null)) == null) ? (z10 || (sparseIntArray = em) == null || (indexOfKey = sparseIntArray.indexOfKey(i10)) < 0) ? w0(dm, i10, zArr) : em.valueAt(indexOfKey) : x02.intValue();
    }

    public static void v1() {
        SharedPreferences.Editor edit = pq7.f1().edit();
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
        k8c k8cVar = J;
        if (k8cVar != null) {
            edit.putString("nighttheme", k8cVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int w(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return q1(0.14f, -1);
        }
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        if (z10) {
            P02[2] = Math.min(1.0f, P02[2] + 0.14f);
            if (z11) {
                P02[1] = Math.min(1.0f, P02[1] + 0.03f);
            }
        } else {
            P02[2] = Math.max(0.0f, P02[2] - (z11 ? 0.14f : 0.12f));
            if (z11) {
                float f10 = P02[1];
                if (f10 > 0.02f) {
                    P02[1] = Math.min(1.0f, f10 + 0.04f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), P02);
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
        k8c k8cVar = I;
        k8c k8cVar2 = L;
        int i11 = Xc;
        int i12 = Wc;
        if (k8cVar == k8cVar2) {
            int i13 = kb;
            byte b10 = n;
            if (i10 < i13 || i10 >= rb) {
                if (i10 < sb || i10 >= Ec) {
                    if (ye != i10 && ze != i10 && Ae != i10 && Be != i10 && k8cVar.W) {
                        if (k8cVar.c0 != b10) {
                            j8c j8cVar = (j8c) k8cVar.e0.get(b10);
                            j8c j8cVar2 = (j8c) k8cVar.e0.get(k8cVar.c0);
                            if (j8cVar2 != null) {
                                if (j8cVar != null) {
                                }
                            }
                        }
                        return i10 == i12 ? W : i10 == i11 ? Y : D0(i10);
                    }
                } else if (k8cVar.W) {
                    if (k8cVar.c0 != b10) {
                        j8c j8cVar3 = (j8c) k8cVar.e0.get(b10);
                        j8c j8cVar4 = (j8c) k8cVar.e0.get(k8cVar.c0);
                        if (j8cVar3 != null) {
                            if (j8cVar4 != null) {
                                if (j8cVar3.d == j8cVar4.d) {
                                    if (j8cVar3.e == j8cVar4.e) {
                                        if (j8cVar3.f == j8cVar4.f) {
                                            if (j8cVar3.g == j8cVar4.g) {
                                                if (j8cVar3.h == j8cVar4.h) {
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
            } else if (k8cVar.W) {
                if (k8cVar.c0 != b10) {
                    j8c j8cVar5 = (j8c) k8cVar.e0.get(b10);
                    j8c j8cVar6 = (j8c) k8cVar.e0.get(k8cVar.c0);
                    if (j8cVar5 != null) {
                        if (j8cVar6 != null) {
                            if (j8cVar5.e == j8cVar6.e) {
                                if (j8cVar5.f == j8cVar6.f) {
                                    if (j8cVar5.g == j8cVar6.g) {
                                        if (j8cVar5.h == j8cVar6.h) {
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

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|1|(1:3)(1:148)|(1:5)(1:147)|(1:8)|9|(1:146)(1:13)|(1:15)(1:145)|16|(2:(1:19)(1:33)|(4:22|(2:24|(1:26))|(1:32)(1:30)|31))|34|(12:36|(2:37|(3:39|(2:42|43)|44)(0))|54|55|56|(1:62)|63|(2:65|(1:69))(2:92|(3:94|(1:96)|(1:99)))|(6:71|(1:73)|74|(1:76)|(1:78)|79)|81|82|(2:84|85)(1:87))(2:128|(4:131|(2:134|135)|136|129))|53|54|55|56|(3:58|60|62)|63|(0)(0)|(0)|81|82|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x019b, code lost:
    
        r7 = r3;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01dc, code lost:
    
        tk4.g(r0, r4);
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
    
        tk4.g(r0, true);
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
    
        tk4.g(r0, r4);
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
    public static void w1(k8c k8cVar, boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        int i12;
        int i13;
        g8c g8cVar = k8cVar.m0;
        String b12 = g8cVar != null ? b1(g8cVar) : e0;
        Drawable drawable = z11 ? b0 : c0;
        if (z11 && drawable != null) {
            c0 = b0;
        }
        j8c i14 = I.i(false);
        boolean z13 = I.W && i14.a == n;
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
                    if ((!(drawable instanceof BitmapDrawable) && b12 == null) || (i18 != i19 && i17 != i19 && i16 != i19 && i15 != i19)) {
                        sb2.append(tpf.c(i19));
                        sb2.append("=");
                        sb2.append(i20);
                        sb2.append("\n");
                    }
                    i19++;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(k8cVar.b);
            if (sb2.length() == 0 && !(drawable instanceof BitmapDrawable) && TextUtils.isEmpty(b12)) {
                sb2.append(' ');
            }
            fileOutputStream.write(cn.k1(sb2.toString()));
            if (TextUtils.isEmpty(b12)) {
                fileOutputStream.write(cn.k1("WLS=" + b12 + "\n"));
                if (z11 && (drawable instanceof BitmapDrawable)) {
                    ejd.c(((BitmapDrawable) drawable).getBitmap(), Bitmap.CompressFormat.JPEG, ejd.d(b12));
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
                if (hashMap.get(k8cVar.k()) == null) {
                    ArrayList arrayList = F;
                    arrayList.add(k8cVar);
                    hashMap.put(k8cVar.k(), k8cVar);
                    G.add(k8cVar);
                    x1(true, false);
                    Collections.sort(arrayList, new zfa((byte) 16));
                }
                I = k8cVar;
                if (k8cVar != J) {
                    K = k8cVar;
                }
                if (z13) {
                    cm.clear();
                    s1(false, false);
                }
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putString("theme", K.k());
                edit.apply();
            }
            fileOutputStream.close();
            if (z10) {
                pq7.v1(k8cVar.I).O4(k8cVar, k8cVar.i(false));
                return;
            }
            return;
        }
        for (int i21 = 0; i21 < sparseIntArray.size(); i21++) {
            int keyAt = sparseIntArray.keyAt(i21);
            int valueAt = sparseIntArray.valueAt(i21);
            if ((!(drawable instanceof BitmapDrawable) && b12 == null) || (i18 != keyAt && i17 != keyAt && i16 != keyAt && i15 != keyAt)) {
                sb2.append(tpf.c(keyAt));
                sb2.append("=");
                sb2.append(valueAt);
                sb2.append("\n");
            }
        }
        FileOutputStream fileOutputStream2 = new FileOutputStream(k8cVar.b);
        if (sb2.length() == 0) {
            sb2.append(' ');
        }
        fileOutputStream2.write(cn.k1(sb2.toString()));
        if (TextUtils.isEmpty(b12)) {
        }
        if (!z12) {
        }
        fileOutputStream2.close();
        if (z10) {
        }
    }

    public static void x() {
        if (o != 2) {
            if (k) {
                k = false;
                cn.r(m);
            }
            if (j) {
                j = false;
                cn.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(qm, f);
                g = false;
                if (g41.a) {
                    tk4.b("light sensor unregistered");
                }
            }
        }
    }

    public static Integer x0(int i10, h8c h8cVar) {
        int i11;
        if (!h1(h8cVar) || i10 < 0 || i10 >= (i11 = Z4)) {
            return null;
        }
        if (um == null) {
            um = new int[i11];
            p1(2, Ga, dc, Yb, Cb, Db);
            p1(1, z6, Wd, Xd);
            p1(1, s6, Yd, Zd, id, jd);
            p1(1, c6, sd);
            p1(1, Ha, ub, vb, wb, xb, yb, zb);
            p1(1, Ja, Lb, Mb);
            p1(1, Ka, Nb, Ob, Pb, Qb);
            p1(1, Va, Gb, Hb, Ib, Jb, Kb, Kc, Sb, Tb, ec, qc, Ac, Eb, Fb, Ed, Rb, Zb, ac);
            p1(1, Wa, yc, zc, Bc, kc, nc);
            p1(1, Xa, Ab, Bb, Cc, bc, cc);
            p1(2, Ya, rc, sc, vc, wc, fc, gc);
            p1(2, Za, hc, jc, lc, mc, oc, pc, tc, uc, bl, kl);
            p1(2, ab, dl, fl);
            p1(1, Oa, de, ee);
            p1(1, Pa, le);
            p1(1, Qa, je, ke);
            p1(1, Ra, lk);
            p1(1, Sa, Dc);
            p1(1, za, xd, Cd, Id, Md);
        }
        int i12 = um[i10];
        if (i12 == 0) {
            return null;
        }
        int i13 = 65535 & i12;
        int i14 = i12 >> 16;
        return i14 != 2 ? i14 != 3 ? Integer.valueOf(u0(i13, h8cVar)) : Integer.valueOf(or2.l(u0(i13, h8cVar), u0(oa, h8cVar))) : Integer.valueOf(or2.l(u0(i13, h8cVar), y0(h8cVar)));
    }

    public static void x1(boolean z10, boolean z11) {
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
                k8c k8cVar = (k8c) arrayList2.get(i11);
                k8cVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", k8cVar.a);
                    jSONObject.put("path", k8cVar.b);
                    jSONObject.put("account", k8cVar.I);
                    TLRPC.TL_theme tL_theme = k8cVar.J;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        k8cVar.J.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", k8cVar.K);
                } catch (Exception e10) {
                    tk4.g(e10, true);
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
                k8c k8cVar2 = (k8c) H.get(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "Night" : "Day" : "Arctic Blue" : "Dark Blue" : "Blue");
                if (k8cVar2 == null || (arrayList = k8cVar2.f0) == null || arrayList.isEmpty()) {
                    z12 = z11;
                } else {
                    z12 = z11;
                    y1(k8cVar2, true, false, false, false, z12);
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static int y(k8c k8cVar, int i10, int i11) {
        int i12;
        if (i10 == 0 || (i12 = k8cVar.b0) == 0 || i10 == i12 || (k8cVar.W && k8cVar.c0 == n)) {
            return i11;
        }
        float[] P02 = P0(3);
        float[] P03 = P0(4);
        Color.colorToHSV(k8cVar.b0, P02);
        Color.colorToHSV(i10, P03);
        return A(P02, P03, i11, k8cVar.o(), i11);
    }

    public static int y0(h8c h8cVar) {
        return or2.l(u0(Fa, h8cVar), u0(oa, h8cVar));
    }

    public static void y1(k8c k8cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = k8cVar.f0.size();
                int max = Math.max(0, size - k8cVar.a0);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    j8c j8cVar = (j8c) k8cVar.f0.get(i10);
                    int i11 = j8cVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(j8cVar.c);
                        serializedData.writeInt32(j8cVar.d);
                        serializedData.writeInt32(j8cVar.e);
                        serializedData.writeInt32(j8cVar.f);
                        serializedData.writeInt32(j8cVar.g);
                        serializedData.writeInt32(j8cVar.h);
                        serializedData.writeBool(j8cVar.i);
                        serializedData.writeInt64(j8cVar.j);
                        serializedData.writeInt64(j8cVar.k);
                        serializedData.writeInt64(j8cVar.l);
                        serializedData.writeInt64(j8cVar.m);
                        serializedData.writeInt32(j8cVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(j8cVar.p);
                        serializedData.writeBool(j8cVar.q);
                        serializedData.writeString(j8cVar.o);
                        serializedData.writeBool(j8cVar.r != null);
                        if (j8cVar.r != null) {
                            serializedData.writeInt32(j8cVar.t);
                            j8cVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + k8cVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    j38.e().k(j38.z4, new Object[0]);
                }
                if (z13) {
                    pq7.v1(hwc.w0).O4(k8cVar, k8cVar.i(false));
                }
            }
            edit.putInt("accent_current_" + k8cVar.d, k8cVar.c0);
            edit.commit();
        } else {
            if (k8cVar.d0 != -1) {
                if (z11) {
                    j8c j8cVar2 = (j8c) k8cVar.e0.get(k8cVar.c0);
                    k8cVar.e0.remove(j8cVar2.a);
                    k8cVar.f0.remove(j8cVar2);
                    TLRPC.TL_theme tL_theme = j8cVar2.r;
                    if (tL_theme != null) {
                        k8cVar.g0.remove(tL_theme.id);
                    }
                }
                k8cVar.c0 = k8cVar.d0;
                j8c i12 = k8cVar.i(false);
                if (i12 != null) {
                    k8cVar.m0 = i12.y;
                } else {
                    k8cVar.m0 = null;
                }
            }
            if (I == k8cVar) {
                s1(false, false);
            }
        }
        k8cVar.d0 = -1;
    }

    public static int z(boolean z10, int i10, int i11, int i12, int i13) {
        float[] P02 = P0(3);
        float[] P03 = P0(4);
        Color.colorToHSV(i10, P02);
        Color.colorToHSV(i11, P03);
        return A(P02, P03, i12, z10, i13);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r2 <= 31) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        l8c.q1 = org.telegram.messenger.a.b.getResources().getDrawable(org.telegram.messenger.beta.R.drawable.newyear);
        l8c.B1 = -cn.M(3.0f);
        l8c.C1 = -cn.M(-7.0f);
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
                    boolean z10 = g41.a;
                    if (i11 >= 31) {
                    }
                }
                if (i10 == 0) {
                }
            }
        }
        return q1;
    }

    public static void z1(int i10, int i11, boolean z10) {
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
            t1(true);
            return;
        }
        int i18 = j38.A4;
        if (i10 == i12) {
            j38.e().k(i18, new Object[0]);
        } else {
            if (i10 != i13 || Build.VERSION.SDK_INT < 26) {
                return;
            }
            j38.e().k(i18, new Object[0]);
        }
    }
}
