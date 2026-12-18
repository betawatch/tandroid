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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class j6c {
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
    public static bi9 F1;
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
    public static bi9 G1;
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
    public static bi9 H1;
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
    public static i6c I;
    public static TextPaint I0;
    public static bi9 I1;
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
    public static i6c J;
    public static TextPaint J0;
    public static bi9 J1;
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
    public static i6c K;
    public static TextPaint K0;
    public static bi9 K1;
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
    public static final i6c L;
    public static TextPaint L0;
    public static bi9 L1;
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
    public static i6c M;
    public static TextPaint M0;
    public static bi9 M1;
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
    public static ru7 U0;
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
    public static i60 X4;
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
    public static n37 d;
    public static int d0;
    public static oaa d1;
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
    public static oaa e1;
    public static Paint e2;
    public static t5a e3;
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
    public static oaa f1;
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
    public static sf7 g3;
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
    public static sf7 h3;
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
    public static sf7 i3;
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
    public static sf7 j3;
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
    public static sf7 k3;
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
    public static sf7 l3;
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
    public static sf7 m3;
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
    public static i6g mm;
    public static Paint n0;
    public static Drawable n1;
    public static TextPaint n2;
    public static sf7 n3;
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
    public static final w5c qm;
    public static int r;
    public static Paint r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static zg8 r3;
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
    public static bi9 s1;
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
    public static bi9 t1;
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
    public static bi9 u1;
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
    public static bi9 v1;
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
    public static bi9 w1;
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
    public static bi9 x1;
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
    public static ru7 y3;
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
    public static final int a = lq2.o(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final rw l = new rw(11);
    public static final rw m = new rw(12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final vpa X = new vpa();
    public static final Drawable[] o0 = new Drawable[25];
    public static final ujb[] o3 = new ujb[6];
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
    /* JADX WARN: Removed duplicated region for block: B:101:0x26a1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x26ae A[Catch: Exception -> 0x28c9, TryCatch #0 {Exception -> 0x28c9, blocks: (B:55:0x2351, B:57:0x236b, B:58:0x23a8, B:60:0x23b6, B:61:0x23dd, B:63:0x23e1, B:65:0x23e9, B:66:0x23fb, B:67:0x2405, B:69:0x240b, B:71:0x2415, B:73:0x2419, B:75:0x2447, B:76:0x244b, B:90:0x267f, B:92:0x2685, B:93:0x268e, B:95:0x2692, B:97:0x269a, B:99:0x269e, B:100:0x26a2, B:102:0x26a4, B:104:0x26ae, B:78:0x2575, B:81:0x2594, B:82:0x259f, B:84:0x25ab, B:88:0x25b7, B:89:0x2663, B:86:0x25be, B:109:0x25c1, B:168:0x256c, B:169:0x2574, B:176:0x26c3, B:177:0x26c9, B:180:0x26d4, B:182:0x272b, B:183:0x2739, B:185:0x2747, B:186:0x2755, B:219:0x274e, B:220:0x2732, B:222:0x23c4, B:224:0x23cc, B:226:0x23d3, B:228:0x23db, B:229:0x2378, B:231:0x2380, B:233:0x2386, B:235:0x238e, B:237:0x2396, B:114:0x245c, B:161:0x255f, B:162:0x2564), top: B:54:0x2351, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x26b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x2532 A[Catch: all -> 0x255e, TryCatch #3 {all -> 0x255e, blocks: (B:118:0x2471, B:120:0x2486, B:121:0x248c, B:123:0x249e, B:126:0x24ae, B:129:0x24bb, B:132:0x24d2, B:135:0x24e3, B:137:0x24f2, B:140:0x24fb, B:142:0x250e, B:144:0x2517, B:146:0x251e, B:147:0x252e, B:149:0x2532, B:150:0x2536, B:152:0x2541, B:153:0x2548, B:156:0x24d9, B:157:0x24c5), top: B:117:0x2471, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x2541 A[Catch: all -> 0x255e, TryCatch #3 {all -> 0x255e, blocks: (B:118:0x2471, B:120:0x2486, B:121:0x248c, B:123:0x249e, B:126:0x24ae, B:129:0x24bb, B:132:0x24d2, B:135:0x24e3, B:137:0x24f2, B:140:0x24fb, B:142:0x250e, B:144:0x2517, B:146:0x251e, B:147:0x252e, B:149:0x2532, B:150:0x2536, B:152:0x2541, B:153:0x2548, B:156:0x24d9, B:157:0x24c5), top: B:117:0x2471, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x2685 A[Catch: Exception -> 0x28c9, TryCatch #0 {Exception -> 0x28c9, blocks: (B:55:0x2351, B:57:0x236b, B:58:0x23a8, B:60:0x23b6, B:61:0x23dd, B:63:0x23e1, B:65:0x23e9, B:66:0x23fb, B:67:0x2405, B:69:0x240b, B:71:0x2415, B:73:0x2419, B:75:0x2447, B:76:0x244b, B:90:0x267f, B:92:0x2685, B:93:0x268e, B:95:0x2692, B:97:0x269a, B:99:0x269e, B:100:0x26a2, B:102:0x26a4, B:104:0x26ae, B:78:0x2575, B:81:0x2594, B:82:0x259f, B:84:0x25ab, B:88:0x25b7, B:89:0x2663, B:86:0x25be, B:109:0x25c1, B:168:0x256c, B:169:0x2574, B:176:0x26c3, B:177:0x26c9, B:180:0x26d4, B:182:0x272b, B:183:0x2739, B:185:0x2747, B:186:0x2755, B:219:0x274e, B:220:0x2732, B:222:0x23c4, B:224:0x23cc, B:226:0x23d3, B:228:0x23db, B:229:0x2378, B:231:0x2380, B:233:0x2386, B:235:0x238e, B:237:0x2396, B:114:0x245c, B:161:0x255f, B:162:0x2564), top: B:54:0x2351, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x269e A[Catch: Exception -> 0x28c9, TryCatch #0 {Exception -> 0x28c9, blocks: (B:55:0x2351, B:57:0x236b, B:58:0x23a8, B:60:0x23b6, B:61:0x23dd, B:63:0x23e1, B:65:0x23e9, B:66:0x23fb, B:67:0x2405, B:69:0x240b, B:71:0x2415, B:73:0x2419, B:75:0x2447, B:76:0x244b, B:90:0x267f, B:92:0x2685, B:93:0x268e, B:95:0x2692, B:97:0x269a, B:99:0x269e, B:100:0x26a2, B:102:0x26a4, B:104:0x26ae, B:78:0x2575, B:81:0x2594, B:82:0x259f, B:84:0x25ab, B:88:0x25b7, B:89:0x2663, B:86:0x25be, B:109:0x25c1, B:168:0x256c, B:169:0x2574, B:176:0x26c3, B:177:0x26c9, B:180:0x26d4, B:182:0x272b, B:183:0x2739, B:185:0x2747, B:186:0x2755, B:219:0x274e, B:220:0x2732, B:222:0x23c4, B:224:0x23cc, B:226:0x23d3, B:228:0x23db, B:229:0x2378, B:231:0x2380, B:233:0x2386, B:235:0x238e, B:237:0x2396, B:114:0x245c, B:161:0x255f, B:162:0x2564), top: B:54:0x2351, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r11v349, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v354 */
    /* JADX WARN: Type inference failed for: r11v378 */
    static {
        HashSet hashSet;
        i6c i6cVar;
        i6c i6cVar2;
        boolean z10;
        int i10;
        Iterator it;
        SharedPreferences.Editor editor;
        RuntimeException runtimeException;
        boolean z11;
        Iterator it2;
        SharedPreferences.Editor editor2;
        int i11;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_theme tL_theme2;
        SparseArray sparseArray;
        h6c i12;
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
        int i13 = 3;
        int i14 = Z4;
        int i15 = i14 + 1;
        Z4 = i15;
        a5 = i14;
        int i16 = i14 + 2;
        Z4 = i16;
        b5 = i15;
        int i17 = i14 + 3;
        Z4 = i17;
        c5 = i16;
        int i18 = i14 + 4;
        Z4 = i18;
        d5 = i17;
        int i19 = i14 + 5;
        Z4 = i19;
        e5 = i18;
        int i20 = i14 + 6;
        Z4 = i20;
        f5 = i19;
        int i21 = i14 + 7;
        Z4 = i21;
        g5 = i20;
        int i22 = i14 + 8;
        Z4 = i22;
        h5 = i21;
        int i23 = i14 + 9;
        Z4 = i23;
        i5 = i22;
        int i24 = i14 + 10;
        Z4 = i24;
        j5 = i23;
        int i25 = i14 + 11;
        Z4 = i25;
        k5 = i24;
        int i26 = i14 + 12;
        Z4 = i26;
        l5 = i25;
        int i27 = i14 + 13;
        Z4 = i27;
        m5 = i26;
        int i28 = i14 + 14;
        Z4 = i28;
        n5 = i27;
        int i29 = i14 + 15;
        Z4 = i29;
        o5 = i28;
        int i30 = i14 + 16;
        Z4 = i30;
        p5 = i29;
        int i31 = i14 + 17;
        Z4 = i31;
        q5 = i30;
        int i32 = i14 + 18;
        Z4 = i32;
        r5 = i31;
        int i33 = i14 + 19;
        Z4 = i33;
        s5 = i32;
        int i34 = i14 + 20;
        Z4 = i34;
        t5 = i33;
        int i35 = i14 + 21;
        Z4 = i35;
        u5 = i34;
        int i36 = i14 + 22;
        Z4 = i36;
        v5 = i35;
        int i37 = i14 + 23;
        Z4 = i37;
        w5 = i36;
        int i38 = i14 + 24;
        Z4 = i38;
        x5 = i37;
        int i39 = i14 + 25;
        Z4 = i39;
        y5 = i38;
        int i40 = i14 + 26;
        Z4 = i40;
        z5 = i39;
        int i41 = i14 + 27;
        Z4 = i41;
        A5 = i40;
        int i42 = i14 + 28;
        Z4 = i42;
        B5 = i41;
        int i43 = i14 + 29;
        Z4 = i43;
        C5 = i42;
        int i44 = i14 + 30;
        Z4 = i44;
        D5 = i43;
        int i45 = i14 + 31;
        Z4 = i45;
        E5 = i44;
        int i46 = i14 + 32;
        Z4 = i46;
        F5 = i45;
        int i47 = i14 + 33;
        Z4 = i47;
        G5 = i46;
        int i48 = i14 + 34;
        Z4 = i48;
        H5 = i47;
        int i49 = i14 + 35;
        Z4 = i49;
        I5 = i48;
        int i50 = i14 + 36;
        Z4 = i50;
        J5 = i49;
        int i51 = i14 + 37;
        Z4 = i51;
        K5 = i50;
        int i52 = i14 + 38;
        Z4 = i52;
        L5 = i51;
        int i53 = i14 + 39;
        Z4 = i53;
        M5 = i52;
        int i54 = i14 + 40;
        Z4 = i54;
        N5 = i53;
        int i55 = i14 + 41;
        Z4 = i55;
        O5 = i54;
        int i56 = i14 + 42;
        Z4 = i56;
        P5 = i55;
        int i57 = i14 + 43;
        Z4 = i57;
        Q5 = i56;
        int i58 = i14 + 44;
        Z4 = i58;
        R5 = i57;
        int i59 = i14 + 45;
        Z4 = i59;
        S5 = i58;
        int i60 = i14 + 46;
        Z4 = i60;
        T5 = i59;
        Z4 = i14 + 47;
        U5 = i60;
        int i61 = Z4;
        int i62 = i61 + 1;
        Z4 = i62;
        V5 = i61;
        int i63 = i61 + 2;
        Z4 = i63;
        W5 = i62;
        int i64 = i61 + 3;
        Z4 = i64;
        X5 = i63;
        int i65 = i61 + 4;
        Z4 = i65;
        Y5 = i64;
        int i66 = i61 + 5;
        Z4 = i66;
        Z5 = i65;
        int i67 = i61 + 6;
        Z4 = i67;
        a6 = i66;
        int i68 = i61 + 7;
        Z4 = i68;
        b6 = i67;
        int i69 = i61 + 8;
        Z4 = i69;
        c6 = i68;
        int i70 = i61 + 9;
        Z4 = i70;
        d6 = i69;
        int i71 = i61 + 10;
        Z4 = i71;
        e6 = i70;
        int i72 = i61 + 11;
        Z4 = i72;
        f6 = i71;
        int i73 = i61 + 12;
        Z4 = i73;
        g6 = i72;
        int i74 = i61 + 13;
        Z4 = i74;
        h6 = i73;
        int i75 = i61 + 14;
        Z4 = i75;
        i6 = i74;
        int i76 = i61 + 15;
        Z4 = i76;
        j6 = i75;
        int i77 = i61 + 16;
        Z4 = i77;
        k6 = i76;
        int i78 = i61 + 17;
        Z4 = i78;
        l6 = i77;
        int i79 = i61 + 18;
        Z4 = i79;
        m6 = i78;
        int i80 = i61 + 19;
        Z4 = i80;
        n6 = i79;
        int i81 = i61 + 20;
        Z4 = i81;
        o6 = i80;
        int i82 = i61 + 21;
        Z4 = i82;
        p6 = i81;
        int i83 = i61 + 22;
        Z4 = i83;
        q6 = i82;
        int i84 = i61 + 23;
        Z4 = i84;
        r6 = i83;
        int i85 = i61 + 24;
        Z4 = i85;
        s6 = i84;
        int i86 = i61 + 25;
        Z4 = i86;
        t6 = i85;
        int i87 = i61 + 26;
        Z4 = i87;
        u6 = i86;
        int i88 = i61 + 27;
        Z4 = i88;
        v6 = i87;
        int i89 = i61 + 28;
        Z4 = i89;
        w6 = i88;
        int i90 = i61 + 29;
        Z4 = i90;
        x6 = i89;
        int i91 = i61 + 30;
        Z4 = i91;
        y6 = i90;
        int i92 = i61 + 31;
        Z4 = i92;
        z6 = i91;
        int i93 = i61 + 32;
        Z4 = i93;
        A6 = i92;
        int i94 = i61 + 33;
        Z4 = i94;
        B6 = i93;
        int i95 = i61 + 34;
        Z4 = i95;
        C6 = i94;
        int i96 = i61 + 35;
        Z4 = i96;
        D6 = i95;
        int i97 = i61 + 36;
        Z4 = i97;
        E6 = i96;
        int i98 = i61 + 37;
        Z4 = i98;
        F6 = i97;
        int i99 = i61 + 38;
        Z4 = i99;
        G6 = i98;
        int i100 = i61 + 39;
        Z4 = i100;
        H6 = i99;
        int i101 = i61 + 40;
        Z4 = i101;
        I6 = i100;
        int i102 = i61 + 41;
        Z4 = i102;
        J6 = i101;
        int i103 = i61 + 42;
        Z4 = i103;
        K6 = i102;
        int i104 = i61 + 43;
        Z4 = i104;
        L6 = i103;
        int i105 = i61 + 44;
        Z4 = i105;
        M6 = i104;
        int i106 = i61 + 45;
        Z4 = i106;
        N6 = i105;
        int i107 = i61 + 46;
        Z4 = i107;
        O6 = i106;
        Z4 = i61 + 47;
        P6 = i107;
        int i108 = Z4;
        int i109 = i108 + 1;
        Z4 = i109;
        Q6 = i108;
        int i110 = i108 + 2;
        Z4 = i110;
        R6 = i109;
        int i111 = i108 + 3;
        Z4 = i111;
        S6 = i110;
        int i112 = i108 + 4;
        Z4 = i112;
        T6 = i111;
        int i113 = i108 + 5;
        Z4 = i113;
        U6 = i112;
        int i114 = i108 + 6;
        Z4 = i114;
        V6 = i113;
        int i115 = i108 + 7;
        Z4 = i115;
        W6 = i114;
        int i116 = i108 + 8;
        Z4 = i116;
        X6 = i115;
        int i117 = i108 + 9;
        Z4 = i117;
        Y6 = i116;
        int i118 = i108 + 10;
        Z4 = i118;
        Z6 = i117;
        int i119 = i108 + 11;
        Z4 = i119;
        a7 = i118;
        int i120 = i108 + 12;
        Z4 = i120;
        b7 = i119;
        int i121 = i108 + 13;
        Z4 = i121;
        c7 = i120;
        int i122 = i108 + 14;
        Z4 = i122;
        d7 = i121;
        int i123 = i108 + 15;
        Z4 = i123;
        e7 = i122;
        int i124 = i108 + 16;
        Z4 = i124;
        f7 = i123;
        int i125 = i108 + 17;
        Z4 = i125;
        g7 = i124;
        int i126 = i108 + 18;
        Z4 = i126;
        h7 = i125;
        int i127 = i108 + 19;
        Z4 = i127;
        i7 = i126;
        int i128 = i108 + 20;
        Z4 = i128;
        j7 = i127;
        int i129 = i108 + 21;
        Z4 = i129;
        k7 = i128;
        int i130 = i108 + 22;
        Z4 = i130;
        l7 = i129;
        int i131 = i108 + 23;
        Z4 = i131;
        m7 = i130;
        int i132 = i108 + 24;
        Z4 = i132;
        n7 = i131;
        int i133 = i108 + 25;
        Z4 = i133;
        o7 = i132;
        int i134 = i108 + 26;
        Z4 = i134;
        p7 = i133;
        int i135 = i108 + 27;
        Z4 = i135;
        q7 = i134;
        int i136 = i108 + 28;
        Z4 = i136;
        r7 = i135;
        int i137 = i108 + 29;
        Z4 = i137;
        s7 = i136;
        int i138 = i108 + 30;
        Z4 = i138;
        t7 = i137;
        int i139 = i108 + 31;
        Z4 = i139;
        u7 = i138;
        int i140 = i108 + 32;
        Z4 = i140;
        v7 = i139;
        int i141 = i108 + 33;
        Z4 = i141;
        w7 = i140;
        int i142 = i108 + 34;
        Z4 = i142;
        x7 = i141;
        int i143 = i108 + 35;
        Z4 = i143;
        y7 = i142;
        int i144 = i108 + 36;
        Z4 = i144;
        z7 = i143;
        int i145 = i108 + 37;
        Z4 = i145;
        A7 = i144;
        int i146 = i108 + 38;
        Z4 = i146;
        B7 = i145;
        int i147 = i108 + 39;
        Z4 = i147;
        C7 = i146;
        int i148 = i108 + 40;
        Z4 = i148;
        D7 = i147;
        int i149 = i108 + 41;
        Z4 = i149;
        E7 = i148;
        int i150 = i108 + 42;
        Z4 = i150;
        F7 = i149;
        int i151 = i108 + 43;
        Z4 = i151;
        G7 = i150;
        int i152 = i108 + 44;
        Z4 = i152;
        H7 = i151;
        int i153 = i108 + 45;
        Z4 = i153;
        I7 = i152;
        int i154 = i108 + 46;
        Z4 = i154;
        J7 = i153;
        Z4 = i108 + 47;
        K7 = i154;
        int i155 = Z4;
        int i156 = i155 + 1;
        Z4 = i156;
        L7 = i155;
        int i157 = i155 + 2;
        Z4 = i157;
        M7 = i156;
        int i158 = i155 + 3;
        Z4 = i158;
        N7 = i157;
        int i159 = i155 + 4;
        Z4 = i159;
        O7 = i158;
        int i160 = i155 + 5;
        Z4 = i160;
        P7 = i159;
        int i161 = i155 + 6;
        Z4 = i161;
        Q7 = i160;
        int i162 = i155 + 7;
        Z4 = i162;
        R7 = i161;
        int i163 = i155 + 8;
        Z4 = i163;
        S7 = i162;
        int i164 = i155 + 9;
        Z4 = i164;
        T7 = i163;
        int i165 = i155 + 10;
        Z4 = i165;
        U7 = i164;
        int i166 = i155 + 11;
        Z4 = i166;
        V7 = i165;
        int i167 = i155 + 12;
        Z4 = i167;
        W7 = i166;
        int i168 = i155 + 13;
        Z4 = i168;
        X7 = i167;
        int i169 = i155 + 14;
        Z4 = i169;
        Y7 = i168;
        int i170 = i155 + 15;
        Z4 = i170;
        Z7 = i169;
        int i171 = i155 + 16;
        Z4 = i171;
        a8 = i170;
        int i172 = i155 + 17;
        Z4 = i172;
        b8 = i171;
        int i173 = i155 + 18;
        Z4 = i173;
        c8 = i172;
        int i174 = i155 + 19;
        Z4 = i174;
        d8 = i173;
        int i175 = i155 + 20;
        Z4 = i175;
        e8 = i174;
        int i176 = i155 + 21;
        Z4 = i176;
        f8 = i175;
        int i177 = i155 + 22;
        Z4 = i177;
        g8 = i176;
        int i178 = i155 + 23;
        Z4 = i178;
        h8 = i177;
        int i179 = i155 + 24;
        Z4 = i179;
        i8 = i178;
        j8 = new int[]{i152, i153, i154, i155, i156, i157, i158};
        k8 = new int[]{i159, i160, i161, i162, i163, i164, i165};
        l8 = new int[]{i172, i173, i174, i175, i176, i177, i178};
        int i180 = i155 + 25;
        Z4 = i180;
        m8 = i179;
        int i181 = i155 + 26;
        Z4 = i181;
        n8 = i180;
        int i182 = i155 + 27;
        Z4 = i182;
        o8 = i181;
        int i183 = i155 + 28;
        Z4 = i183;
        p8 = i182;
        int i184 = i155 + 29;
        Z4 = i184;
        q8 = i183;
        int i185 = i155 + 30;
        Z4 = i185;
        r8 = i184;
        int i186 = i155 + 31;
        Z4 = i186;
        s8 = i185;
        int i187 = i155 + 32;
        Z4 = i187;
        t8 = i186;
        int i188 = i155 + 33;
        Z4 = i188;
        u8 = i187;
        int i189 = i155 + 34;
        Z4 = i189;
        v8 = i188;
        int i190 = i155 + 35;
        Z4 = i190;
        w8 = i189;
        int i191 = i155 + 36;
        Z4 = i191;
        x8 = i190;
        int i192 = i155 + 37;
        Z4 = i192;
        y8 = i191;
        int i193 = i155 + 38;
        Z4 = i193;
        z8 = i192;
        int i194 = i155 + 39;
        Z4 = i194;
        A8 = i193;
        int i195 = i155 + 40;
        Z4 = i195;
        B8 = i194;
        int i196 = i155 + 41;
        Z4 = i196;
        C8 = i195;
        int i197 = i155 + 42;
        Z4 = i197;
        D8 = i196;
        int i198 = i155 + 43;
        Z4 = i198;
        E8 = i197;
        Z4 = i155 + 44;
        F8 = i198;
        int i199 = Z4;
        int i200 = i199 + 1;
        Z4 = i200;
        G8 = i199;
        int i201 = i199 + 2;
        Z4 = i201;
        H8 = i200;
        int i202 = i199 + 3;
        Z4 = i202;
        I8 = i201;
        int i203 = i199 + 4;
        Z4 = i203;
        J8 = i202;
        int i204 = i199 + 5;
        Z4 = i204;
        K8 = i203;
        int i205 = i199 + 6;
        Z4 = i205;
        L8 = i204;
        int i206 = i199 + 7;
        Z4 = i206;
        M8 = i205;
        int i207 = i199 + 8;
        Z4 = i207;
        N8 = i206;
        int i208 = i199 + 9;
        Z4 = i208;
        O8 = i207;
        int i209 = i199 + 10;
        Z4 = i209;
        P8 = i208;
        int i210 = i199 + 11;
        Z4 = i210;
        Q8 = i209;
        int i211 = i199 + 12;
        Z4 = i211;
        R8 = i210;
        int i212 = i199 + 13;
        Z4 = i212;
        S8 = i211;
        int i213 = i199 + 14;
        Z4 = i213;
        T8 = i212;
        int i214 = i199 + 15;
        Z4 = i214;
        U8 = i213;
        int i215 = i199 + 16;
        Z4 = i215;
        V8 = i214;
        int i216 = i199 + 17;
        Z4 = i216;
        W8 = i215;
        int i217 = i199 + 18;
        Z4 = i217;
        X8 = i216;
        int i218 = i199 + 19;
        Z4 = i218;
        Y8 = i217;
        int i219 = i199 + 20;
        Z4 = i219;
        Z8 = i218;
        int i220 = i199 + 21;
        Z4 = i220;
        a9 = i219;
        int i221 = i199 + 22;
        Z4 = i221;
        b9 = i220;
        int i222 = i199 + 23;
        Z4 = i222;
        c9 = i221;
        int i223 = i199 + 24;
        Z4 = i223;
        d9 = i222;
        int i224 = i199 + 25;
        Z4 = i224;
        e9 = i223;
        int i225 = i199 + 26;
        Z4 = i225;
        f9 = i224;
        int i226 = i199 + 27;
        Z4 = i226;
        g9 = i225;
        int i227 = i199 + 28;
        Z4 = i227;
        h9 = i226;
        int i228 = i199 + 29;
        Z4 = i228;
        i9 = i227;
        int i229 = i199 + 30;
        Z4 = i229;
        j9 = i228;
        int i230 = i199 + 31;
        Z4 = i230;
        k9 = i229;
        int i231 = i199 + 32;
        Z4 = i231;
        l9 = i230;
        int i232 = i199 + 33;
        Z4 = i232;
        m9 = i231;
        int i233 = i199 + 34;
        Z4 = i233;
        n9 = i232;
        int i234 = i199 + 35;
        Z4 = i234;
        o9 = i233;
        int i235 = i199 + 36;
        Z4 = i235;
        p9 = i234;
        int i236 = i199 + 37;
        Z4 = i236;
        q9 = i235;
        int i237 = i199 + 38;
        Z4 = i237;
        r9 = i236;
        int i238 = i199 + 39;
        Z4 = i238;
        s9 = i237;
        int i239 = i199 + 40;
        Z4 = i239;
        t9 = i238;
        int i240 = i199 + 41;
        Z4 = i240;
        u9 = i239;
        int i241 = i199 + 42;
        Z4 = i241;
        v9 = i240;
        int i242 = i199 + 43;
        Z4 = i242;
        w9 = i241;
        int i243 = i199 + 44;
        Z4 = i243;
        x9 = i242;
        int i244 = i199 + 45;
        Z4 = i244;
        y9 = i243;
        int i245 = i199 + 46;
        Z4 = i245;
        z9 = i244;
        Z4 = i199 + 47;
        A9 = i245;
        int i246 = Z4;
        int i247 = i246 + 1;
        Z4 = i247;
        B9 = i246;
        int i248 = i246 + 2;
        Z4 = i248;
        C9 = i247;
        int i249 = i246 + 3;
        Z4 = i249;
        D9 = i248;
        int i250 = i246 + 4;
        Z4 = i250;
        E9 = i249;
        int i251 = i246 + 5;
        Z4 = i251;
        F9 = i250;
        int i252 = i246 + 6;
        Z4 = i252;
        G9 = i251;
        int i253 = i246 + 7;
        Z4 = i253;
        H9 = i252;
        int i254 = i246 + 8;
        Z4 = i254;
        I9 = i253;
        int i255 = i246 + 9;
        Z4 = i255;
        J9 = i254;
        int i256 = i246 + 10;
        Z4 = i256;
        K9 = i255;
        int i257 = i246 + 11;
        Z4 = i257;
        L9 = i256;
        int i258 = i246 + 12;
        Z4 = i258;
        M9 = i257;
        int i259 = i246 + 13;
        Z4 = i259;
        N9 = i258;
        int i260 = i246 + 14;
        Z4 = i260;
        O9 = i259;
        int i261 = i246 + 15;
        Z4 = i261;
        P9 = i260;
        int i262 = i246 + 16;
        Z4 = i262;
        Q9 = i261;
        int i263 = i246 + 17;
        Z4 = i263;
        R9 = i262;
        int i264 = i246 + 18;
        Z4 = i264;
        S9 = i263;
        int i265 = i246 + 19;
        Z4 = i265;
        T9 = i264;
        int i266 = i246 + 20;
        Z4 = i266;
        U9 = i265;
        int i267 = i246 + 21;
        Z4 = i267;
        V9 = i266;
        int i268 = i246 + 22;
        Z4 = i268;
        W9 = i267;
        int i269 = i246 + 23;
        Z4 = i269;
        X9 = i268;
        int i270 = i246 + 24;
        Z4 = i270;
        Y9 = i269;
        int i271 = i246 + 25;
        Z4 = i271;
        Z9 = i270;
        int i272 = i246 + 26;
        Z4 = i272;
        aa = i271;
        int i273 = i246 + 27;
        Z4 = i273;
        ba = i272;
        int i274 = i246 + 28;
        Z4 = i274;
        ca = i273;
        int i275 = i246 + 29;
        Z4 = i275;
        da = i274;
        int i276 = i246 + 30;
        Z4 = i276;
        ea = i275;
        int i277 = i246 + 31;
        Z4 = i277;
        fa = i276;
        int i278 = i246 + 32;
        Z4 = i278;
        ga = i277;
        int i279 = i246 + 33;
        Z4 = i279;
        ha = i278;
        int i280 = i246 + 34;
        Z4 = i280;
        ia = i279;
        int i281 = i246 + 35;
        Z4 = i281;
        ja = i280;
        int i282 = i246 + 36;
        Z4 = i282;
        ka = i281;
        int i283 = i246 + 37;
        Z4 = i283;
        la = i282;
        int i284 = i246 + 38;
        Z4 = i284;
        ma = i283;
        int i285 = i246 + 39;
        Z4 = i285;
        na = i284;
        int i286 = i246 + 40;
        Z4 = i286;
        oa = i285;
        int i287 = i246 + 41;
        Z4 = i287;
        pa = i286;
        int i288 = i246 + 42;
        Z4 = i288;
        qa = i287;
        int i289 = i246 + 43;
        Z4 = i289;
        ra = i288;
        int i290 = i246 + 44;
        Z4 = i290;
        sa = i289;
        int i291 = i246 + 45;
        Z4 = i291;
        ta = i290;
        int i292 = i246 + 46;
        Z4 = i292;
        ua = i291;
        Z4 = i246 + 47;
        va = i292;
        int i293 = Z4;
        int i294 = i293 + 1;
        Z4 = i294;
        wa = i293;
        int i295 = i293 + 2;
        Z4 = i295;
        xa = i294;
        int i296 = i293 + 3;
        Z4 = i296;
        ya = i295;
        int i297 = i293 + 4;
        Z4 = i297;
        za = i296;
        int i298 = i293 + 5;
        Z4 = i298;
        Aa = i297;
        int i299 = i293 + 6;
        Z4 = i299;
        Ba = i298;
        int i300 = i293 + 7;
        Z4 = i300;
        Ca = i299;
        int i301 = i293 + 8;
        Z4 = i301;
        Da = i300;
        int i302 = i293 + 9;
        Z4 = i302;
        Ea = i301;
        int i303 = i293 + 10;
        Z4 = i303;
        Fa = i302;
        int i304 = i293 + 11;
        Z4 = i304;
        Ga = i303;
        int i305 = i293 + 12;
        Z4 = i305;
        Ha = i304;
        int i306 = i293 + 13;
        Z4 = i306;
        Ia = i305;
        int i307 = i293 + 14;
        Z4 = i307;
        Ja = i306;
        int i308 = i293 + 15;
        Z4 = i308;
        Ka = i307;
        int i309 = i293 + 16;
        Z4 = i309;
        La = i308;
        int i310 = i293 + 17;
        Z4 = i310;
        Ma = i309;
        int i311 = i293 + 18;
        Z4 = i311;
        Na = i310;
        int i312 = i293 + 19;
        Z4 = i312;
        Oa = i311;
        int i313 = i293 + 20;
        Z4 = i313;
        Pa = i312;
        int i314 = i293 + 21;
        Z4 = i314;
        Qa = i313;
        int i315 = i293 + 22;
        Z4 = i315;
        Ra = i314;
        int i316 = i293 + 23;
        Z4 = i316;
        Sa = i315;
        int i317 = i293 + 24;
        Z4 = i317;
        Ta = i316;
        int i318 = i293 + 25;
        Z4 = i318;
        Ua = i317;
        int i319 = i293 + 26;
        Z4 = i319;
        Va = i318;
        int i320 = i293 + 27;
        Z4 = i320;
        Wa = i319;
        int i321 = i293 + 28;
        Z4 = i321;
        Xa = i320;
        int i322 = i293 + 29;
        Z4 = i322;
        Ya = i321;
        int i323 = i293 + 30;
        Z4 = i323;
        Za = i322;
        int i324 = i293 + 31;
        Z4 = i324;
        ab = i323;
        int i325 = i293 + 32;
        Z4 = i325;
        bb = i324;
        int i326 = i293 + 33;
        Z4 = i326;
        cb = i325;
        int i327 = i293 + 34;
        Z4 = i327;
        db = i326;
        int i328 = i293 + 35;
        Z4 = i328;
        eb = i327;
        int i329 = i293 + 36;
        Z4 = i329;
        fb = i328;
        int i330 = i293 + 37;
        Z4 = i330;
        gb = i329;
        int i331 = i293 + 38;
        Z4 = i331;
        hb = i330;
        int i332 = i293 + 39;
        Z4 = i332;
        ib = i331;
        int i333 = i293 + 40;
        Z4 = i333;
        jb = i332;
        kb = i333;
        int i334 = i293 + 41;
        Z4 = i334;
        lb = i333;
        int i335 = i293 + 42;
        Z4 = i335;
        mb = i334;
        int i336 = i293 + 43;
        Z4 = i336;
        nb = i335;
        int i337 = i293 + 44;
        Z4 = i337;
        ob = i336;
        int i338 = i293 + 45;
        Z4 = i338;
        pb = i337;
        Z4 = i293 + 46;
        qb = i338;
        int i339 = Z4;
        rb = i339;
        sb = i339;
        int i340 = i339 + 1;
        Z4 = i340;
        tb = i339;
        int i341 = i339 + 2;
        Z4 = i341;
        ub = i340;
        int i342 = i339 + 3;
        Z4 = i342;
        vb = i341;
        int i343 = i339 + 4;
        Z4 = i343;
        wb = i342;
        int i344 = i339 + 5;
        Z4 = i344;
        xb = i343;
        int i345 = i339 + 6;
        Z4 = i345;
        yb = i344;
        int i346 = i339 + 7;
        Z4 = i346;
        zb = i345;
        int i347 = i339 + 8;
        Z4 = i347;
        Ab = i346;
        int i348 = i339 + 9;
        Z4 = i348;
        Bb = i347;
        int i349 = i339 + 10;
        Z4 = i349;
        Cb = i348;
        int i350 = i339 + 11;
        Z4 = i350;
        Db = i349;
        int i351 = i339 + 12;
        Z4 = i351;
        Eb = i350;
        int i352 = i339 + 13;
        Z4 = i352;
        Fb = i351;
        int i353 = i339 + 14;
        Z4 = i353;
        Gb = i352;
        int i354 = i339 + 15;
        Z4 = i354;
        Hb = i353;
        int i355 = i339 + 16;
        Z4 = i355;
        Ib = i354;
        int i356 = i339 + 17;
        Z4 = i356;
        Jb = i355;
        int i357 = i339 + 18;
        Z4 = i357;
        Kb = i356;
        int i358 = i339 + 19;
        Z4 = i358;
        Lb = i357;
        int i359 = i339 + 20;
        Z4 = i359;
        Mb = i358;
        int i360 = i339 + 21;
        Z4 = i360;
        Nb = i359;
        int i361 = i339 + 22;
        Z4 = i361;
        Ob = i360;
        int i362 = i339 + 23;
        Z4 = i362;
        Pb = i361;
        int i363 = i339 + 24;
        Z4 = i363;
        Qb = i362;
        int i364 = i339 + 25;
        Z4 = i364;
        Rb = i363;
        int i365 = i339 + 26;
        Z4 = i365;
        Sb = i364;
        int i366 = i339 + 27;
        Z4 = i366;
        Tb = i365;
        int i367 = i339 + 28;
        Z4 = i367;
        Ub = i366;
        int i368 = i339 + 29;
        Z4 = i368;
        Vb = i367;
        int i369 = i339 + 30;
        Z4 = i369;
        Wb = i368;
        int i370 = i339 + 31;
        Z4 = i370;
        Xb = i369;
        int i371 = i339 + 32;
        Z4 = i371;
        Yb = i370;
        int i372 = i339 + 33;
        Z4 = i372;
        Zb = i371;
        int i373 = i339 + 34;
        Z4 = i373;
        ac = i372;
        int i374 = i339 + 35;
        Z4 = i374;
        bc = i373;
        int i375 = i339 + 36;
        Z4 = i375;
        cc = i374;
        int i376 = i339 + 37;
        Z4 = i376;
        dc = i375;
        int i377 = i339 + 38;
        Z4 = i377;
        ec = i376;
        int i378 = i339 + 39;
        Z4 = i378;
        fc = i377;
        int i379 = i339 + 40;
        Z4 = i379;
        gc = i378;
        int i380 = i339 + 41;
        Z4 = i380;
        hc = i379;
        int i381 = i339 + 42;
        Z4 = i381;
        ic = i380;
        int i382 = i339 + 43;
        Z4 = i382;
        jc = i381;
        int i383 = i339 + 44;
        Z4 = i383;
        kc = i382;
        Z4 = i339 + 45;
        lc = i383;
        int i384 = Z4;
        int i385 = i384 + 1;
        Z4 = i385;
        mc = i384;
        int i386 = i384 + 2;
        Z4 = i386;
        nc = i385;
        int i387 = i384 + 3;
        Z4 = i387;
        oc = i386;
        int i388 = i384 + 4;
        Z4 = i388;
        pc = i387;
        int i389 = i384 + 5;
        Z4 = i389;
        qc = i388;
        int i390 = i384 + 6;
        Z4 = i390;
        rc = i389;
        int i391 = i384 + 7;
        Z4 = i391;
        sc = i390;
        int i392 = i384 + 8;
        Z4 = i392;
        tc = i391;
        int i393 = i384 + 9;
        Z4 = i393;
        uc = i392;
        int i394 = i384 + 10;
        Z4 = i394;
        vc = i393;
        int i395 = i384 + 11;
        Z4 = i395;
        wc = i394;
        int i396 = i384 + 12;
        Z4 = i396;
        xc = i395;
        int i397 = i384 + 13;
        Z4 = i397;
        yc = i396;
        int i398 = i384 + 14;
        Z4 = i398;
        zc = i397;
        int i399 = i384 + 15;
        Z4 = i399;
        Ac = i398;
        int i400 = i384 + 16;
        Z4 = i400;
        Bc = i399;
        int i401 = i384 + 17;
        Z4 = i401;
        Cc = i400;
        int i402 = i384 + 18;
        Z4 = i402;
        Dc = i401;
        Ec = i402;
        Fc = i402;
        int i403 = i384 + 19;
        Z4 = i403;
        Gc = i402;
        int i404 = i384 + 20;
        Z4 = i404;
        Hc = i403;
        int i405 = i384 + 21;
        Z4 = i405;
        Ic = i404;
        int i406 = i384 + 22;
        Z4 = i406;
        Jc = i405;
        int i407 = i384 + 23;
        Z4 = i407;
        Kc = i406;
        int i408 = i384 + 24;
        Z4 = i408;
        Lc = i407;
        int i409 = i384 + 25;
        Z4 = i409;
        Mc = i408;
        Nc = i409;
        int i410 = i384 + 26;
        Z4 = i410;
        Oc = i409;
        int i411 = i384 + 27;
        Z4 = i411;
        Pc = i410;
        int i412 = i384 + 28;
        Z4 = i412;
        Qc = i411;
        int i413 = i384 + 29;
        Z4 = i413;
        Rc = i412;
        int i414 = i384 + 30;
        Z4 = i414;
        Sc = i413;
        int i415 = i384 + 31;
        Z4 = i415;
        Tc = i414;
        int i416 = i384 + 32;
        Z4 = i416;
        Uc = i415;
        int i417 = i384 + 33;
        Z4 = i417;
        Vc = i416;
        int i418 = i384 + 34;
        Z4 = i418;
        Wc = i417;
        int i419 = i384 + 35;
        Z4 = i419;
        Xc = i418;
        int i420 = i384 + 36;
        Z4 = i420;
        Yc = i419;
        int i421 = i384 + 37;
        Z4 = i421;
        Zc = i420;
        int i422 = i384 + 38;
        Z4 = i422;
        ad = i421;
        int i423 = i384 + 39;
        Z4 = i423;
        bd = i422;
        int i424 = i384 + 40;
        Z4 = i424;
        cd = i423;
        int i425 = i384 + 41;
        Z4 = i425;
        dd = i424;
        int i426 = i384 + 42;
        Z4 = i426;
        ed = i425;
        int i427 = i384 + 43;
        Z4 = i427;
        fd = i426;
        Z4 = i384 + 44;
        gd = i427;
        int i428 = Z4;
        int i429 = i428 + 1;
        Z4 = i429;
        hd = i428;
        int i430 = i428 + 2;
        Z4 = i430;
        id = i429;
        int i431 = i428 + 3;
        Z4 = i431;
        jd = i430;
        int i432 = i428 + 4;
        Z4 = i432;
        kd = i431;
        int i433 = i428 + 5;
        Z4 = i433;
        ld = i432;
        int i434 = i428 + 6;
        Z4 = i434;
        md = i433;
        int i435 = i428 + 7;
        Z4 = i435;
        nd = i434;
        int i436 = i428 + 8;
        Z4 = i436;
        od = i435;
        int i437 = i428 + 9;
        Z4 = i437;
        pd = i436;
        int i438 = i428 + 10;
        Z4 = i438;
        qd = i437;
        int i439 = i428 + 11;
        Z4 = i439;
        rd = i438;
        int i440 = i428 + 12;
        Z4 = i440;
        sd = i439;
        int i441 = i428 + 13;
        Z4 = i441;
        td = i440;
        int i442 = i428 + 14;
        Z4 = i442;
        ud = i441;
        int i443 = i428 + 15;
        Z4 = i443;
        vd = i442;
        int i444 = i428 + 16;
        Z4 = i444;
        wd = i443;
        int i445 = i428 + 17;
        Z4 = i445;
        xd = i444;
        int i446 = i428 + 18;
        Z4 = i446;
        yd = i445;
        int i447 = i428 + 19;
        Z4 = i447;
        zd = i446;
        int i448 = i428 + 20;
        Z4 = i448;
        Ad = i447;
        int i449 = i428 + 21;
        Z4 = i449;
        Bd = i448;
        int i450 = i428 + 22;
        Z4 = i450;
        Cd = i449;
        int i451 = i428 + 23;
        Z4 = i451;
        Dd = i450;
        int i452 = i428 + 24;
        Z4 = i452;
        Ed = i451;
        int i453 = i428 + 25;
        Z4 = i453;
        Fd = i452;
        int i454 = i428 + 26;
        Z4 = i454;
        Gd = i453;
        int i455 = i428 + 27;
        Z4 = i455;
        Hd = i454;
        int i456 = i428 + 28;
        Z4 = i456;
        Id = i455;
        int i457 = i428 + 29;
        Z4 = i457;
        Jd = i456;
        int i458 = i428 + 30;
        Z4 = i458;
        Kd = i457;
        int i459 = i428 + 31;
        Z4 = i459;
        Ld = i458;
        int i460 = i428 + 32;
        Z4 = i460;
        Md = i459;
        int i461 = i428 + 33;
        Z4 = i461;
        Nd = i460;
        int i462 = i428 + 34;
        Z4 = i462;
        Od = i461;
        int i463 = i428 + 35;
        Z4 = i463;
        Pd = i462;
        int i464 = i428 + 36;
        Z4 = i464;
        Qd = i463;
        int i465 = i428 + 37;
        Z4 = i465;
        Rd = i464;
        int i466 = i428 + 38;
        Z4 = i466;
        Sd = i465;
        int i467 = i428 + 39;
        Z4 = i467;
        Td = i466;
        int i468 = i428 + 40;
        Z4 = i468;
        Ud = i467;
        int i469 = i428 + 41;
        Z4 = i469;
        Vd = i468;
        int i470 = i428 + 42;
        Z4 = i470;
        Wd = i469;
        int i471 = i428 + 43;
        Z4 = i471;
        Xd = i470;
        int i472 = i428 + 44;
        Z4 = i472;
        Yd = i471;
        int i473 = i428 + 45;
        Z4 = i473;
        Zd = i472;
        int i474 = i428 + 46;
        Z4 = i474;
        ae = i473;
        Z4 = i428 + 47;
        be = i474;
        int i475 = Z4;
        int i476 = i475 + 1;
        Z4 = i476;
        ce = i475;
        int i477 = i475 + 2;
        Z4 = i477;
        de = i476;
        int i478 = i475 + 3;
        Z4 = i478;
        ee = i477;
        int i479 = i475 + 4;
        Z4 = i479;
        fe = i478;
        int i480 = i475 + 5;
        Z4 = i480;
        ge = i479;
        int i481 = i475 + 6;
        Z4 = i481;
        he = i480;
        int i482 = i475 + 7;
        Z4 = i482;
        ie = i481;
        int i483 = i475 + 8;
        Z4 = i483;
        je = i482;
        int i484 = i475 + 9;
        Z4 = i484;
        ke = i483;
        int i485 = i475 + 10;
        Z4 = i485;
        le = i484;
        int i486 = i475 + 11;
        Z4 = i486;
        me = i485;
        int i487 = i475 + 12;
        Z4 = i487;
        ne = i486;
        int i488 = i475 + 13;
        Z4 = i488;
        oe = i487;
        int i489 = i475 + 14;
        Z4 = i489;
        pe = i488;
        int i490 = i475 + 15;
        Z4 = i490;
        qe = i489;
        int i491 = i475 + 16;
        Z4 = i491;
        re = i490;
        int i492 = i475 + 17;
        Z4 = i492;
        se = i491;
        int i493 = i475 + 18;
        Z4 = i493;
        te = i492;
        int i494 = i475 + 19;
        Z4 = i494;
        ue = i493;
        int i495 = i475 + 20;
        Z4 = i495;
        ve = i494;
        int i496 = i475 + 21;
        Z4 = i496;
        we = i495;
        int i497 = i475 + 22;
        Z4 = i497;
        xe = i496;
        int i498 = i475 + 23;
        Z4 = i498;
        ye = i497;
        int i499 = i475 + 24;
        Z4 = i499;
        ze = i498;
        int i500 = i475 + 25;
        Z4 = i500;
        Ae = i499;
        int i501 = i475 + 26;
        Z4 = i501;
        Be = i500;
        int i502 = i475 + 27;
        Z4 = i502;
        Ce = i501;
        int i503 = i475 + 28;
        Z4 = i503;
        De = i502;
        int i504 = i475 + 29;
        Z4 = i504;
        Ee = i503;
        int i505 = i475 + 30;
        Z4 = i505;
        Fe = i504;
        int i506 = i475 + 31;
        Z4 = i506;
        Ge = i505;
        int i507 = i475 + 32;
        Z4 = i507;
        He = i506;
        int i508 = i475 + 33;
        Z4 = i508;
        Ie = i507;
        int i509 = i475 + 34;
        Z4 = i509;
        Je = i508;
        int i510 = i475 + 35;
        Z4 = i510;
        Ke = i509;
        int i511 = i475 + 36;
        Z4 = i511;
        Le = i510;
        int i512 = i475 + 37;
        Z4 = i512;
        Me = i511;
        int i513 = i475 + 38;
        Z4 = i513;
        Ne = i512;
        int i514 = i475 + 39;
        Z4 = i514;
        Oe = i513;
        int i515 = i475 + 40;
        Z4 = i515;
        Pe = i514;
        int i516 = i475 + 41;
        Z4 = i516;
        Qe = i515;
        int i517 = i475 + 42;
        Z4 = i517;
        Re = i516;
        int i518 = i475 + 43;
        Z4 = i518;
        Se = i517;
        int i519 = i475 + 44;
        Z4 = i519;
        Te = i518;
        int i520 = i475 + 45;
        Z4 = i520;
        Ue = i519;
        int i521 = i475 + 46;
        Z4 = i521;
        Ve = i520;
        Z4 = i475 + 47;
        We = i521;
        int i522 = Z4;
        int i523 = i522 + 1;
        Z4 = i523;
        Xe = i522;
        int i524 = i522 + 2;
        Z4 = i524;
        Ye = i523;
        int i525 = i522 + 3;
        Z4 = i525;
        Ze = i524;
        int i526 = i522 + 4;
        Z4 = i526;
        af = i525;
        int i527 = i522 + 5;
        Z4 = i527;
        bf = i526;
        int i528 = i522 + 6;
        Z4 = i528;
        cf = i527;
        int i529 = i522 + 7;
        Z4 = i529;
        df = i528;
        int i530 = i522 + 8;
        Z4 = i530;
        ef = i529;
        int i531 = i522 + 9;
        Z4 = i531;
        ff = i530;
        int i532 = i522 + 10;
        Z4 = i532;
        gf = i531;
        int i533 = i522 + 11;
        Z4 = i533;
        hf = i532;
        int i534 = i522 + 12;
        Z4 = i534;
        jf = i533;
        int i535 = i522 + 13;
        Z4 = i535;
        kf = i534;
        int i536 = i522 + 14;
        Z4 = i536;
        lf = i535;
        int i537 = i522 + 15;
        Z4 = i537;
        mf = i536;
        int i538 = i522 + 16;
        Z4 = i538;
        nf = i537;
        int i539 = i522 + 17;
        Z4 = i539;
        of = i538;
        int i540 = i522 + 18;
        Z4 = i540;
        pf = i539;
        int i541 = i522 + 19;
        Z4 = i541;
        qf = i540;
        int i542 = i522 + 20;
        Z4 = i542;
        rf = i541;
        int i543 = i522 + 21;
        Z4 = i543;
        sf = i542;
        int i544 = i522 + 22;
        Z4 = i544;
        tf = i543;
        int i545 = i522 + 23;
        Z4 = i545;
        uf = i544;
        int i546 = i522 + 24;
        Z4 = i546;
        vf = i545;
        int i547 = i522 + 25;
        Z4 = i547;
        wf = i546;
        int i548 = i522 + 26;
        Z4 = i548;
        xf = i547;
        int i549 = i522 + 27;
        Z4 = i549;
        yf = i548;
        int i550 = i522 + 28;
        Z4 = i550;
        zf = i549;
        int i551 = i522 + 29;
        Z4 = i551;
        Af = i550;
        int i552 = i522 + 30;
        Z4 = i552;
        Bf = i551;
        int i553 = i522 + 31;
        Z4 = i553;
        Cf = i552;
        int i554 = i522 + 32;
        Z4 = i554;
        Df = i553;
        int i555 = i522 + 33;
        Z4 = i555;
        Ef = i554;
        int i556 = i522 + 34;
        Z4 = i556;
        Ff = i555;
        int i557 = i522 + 35;
        Z4 = i557;
        Gf = i556;
        int i558 = i522 + 36;
        Z4 = i558;
        Hf = i557;
        int i559 = i522 + 37;
        Z4 = i559;
        If = i558;
        int i560 = i522 + 38;
        Z4 = i560;
        Jf = i559;
        int i561 = i522 + 39;
        Z4 = i561;
        Kf = i560;
        int i562 = i522 + 40;
        Z4 = i562;
        Lf = i561;
        int i563 = i522 + 41;
        Z4 = i563;
        Mf = i562;
        int i564 = i522 + 42;
        Z4 = i564;
        Nf = i563;
        int i565 = i522 + 43;
        Z4 = i565;
        Of = i564;
        int i566 = i522 + 44;
        Z4 = i566;
        Pf = i565;
        int i567 = i522 + 45;
        Z4 = i567;
        Qf = i566;
        int i568 = i522 + 46;
        Z4 = i568;
        Rf = i567;
        Z4 = i522 + 47;
        Sf = i568;
        int i569 = Z4;
        int i570 = i569 + 1;
        Z4 = i570;
        Tf = i569;
        int i571 = i569 + 2;
        Z4 = i571;
        Uf = i570;
        int i572 = i569 + 3;
        Z4 = i572;
        Vf = i571;
        int i573 = i569 + 4;
        Z4 = i573;
        Wf = i572;
        int i574 = i569 + 5;
        Z4 = i574;
        Xf = i573;
        int i575 = i569 + 6;
        Z4 = i575;
        Yf = i574;
        int i576 = i569 + 7;
        Z4 = i576;
        Zf = i575;
        int i577 = i569 + 8;
        Z4 = i577;
        ag = i576;
        int i578 = i569 + 9;
        Z4 = i578;
        bg = i577;
        int i579 = i569 + 10;
        Z4 = i579;
        cg = i578;
        int i580 = i569 + 11;
        Z4 = i580;
        dg = i579;
        int i581 = i569 + 12;
        Z4 = i581;
        eg = i580;
        int i582 = i569 + 13;
        Z4 = i582;
        fg = i581;
        int i583 = i569 + 14;
        Z4 = i583;
        gg = i582;
        int i584 = i569 + 15;
        Z4 = i584;
        hg = i583;
        int i585 = i569 + 16;
        Z4 = i585;
        ig = i584;
        int i586 = i569 + 17;
        Z4 = i586;
        jg = i585;
        int i587 = i569 + 18;
        Z4 = i587;
        kg = i586;
        int i588 = i569 + 19;
        Z4 = i588;
        lg = i587;
        int i589 = i569 + 20;
        Z4 = i589;
        mg = i588;
        int i590 = i569 + 21;
        Z4 = i590;
        ng = i589;
        int i591 = i569 + 22;
        Z4 = i591;
        og = i590;
        int i592 = i569 + 23;
        Z4 = i592;
        pg = i591;
        int i593 = i569 + 24;
        Z4 = i593;
        qg = i592;
        int i594 = i569 + 25;
        Z4 = i594;
        rg = i593;
        int i595 = i569 + 26;
        Z4 = i595;
        sg = i594;
        int i596 = i569 + 27;
        Z4 = i596;
        tg = i595;
        int i597 = i569 + 28;
        Z4 = i597;
        ug = i596;
        int i598 = i569 + 29;
        Z4 = i598;
        vg = i597;
        int i599 = i569 + 30;
        Z4 = i599;
        wg = i598;
        int i600 = i569 + 31;
        Z4 = i600;
        xg = i599;
        int i601 = i569 + 32;
        Z4 = i601;
        yg = i600;
        int i602 = i569 + 33;
        Z4 = i602;
        zg = i601;
        int i603 = i569 + 34;
        Z4 = i603;
        Ag = i602;
        int i604 = i569 + 35;
        Z4 = i604;
        Bg = i603;
        int i605 = i569 + 36;
        Z4 = i605;
        Cg = i604;
        int i606 = i569 + 37;
        Z4 = i606;
        Dg = i605;
        int i607 = i569 + 38;
        Z4 = i607;
        Eg = i606;
        int i608 = i569 + 39;
        Z4 = i608;
        Fg = i607;
        int i609 = i569 + 40;
        Z4 = i609;
        Gg = i608;
        int i610 = i569 + 41;
        Z4 = i610;
        Hg = i609;
        int i611 = i569 + 42;
        Z4 = i611;
        Ig = i610;
        int i612 = i569 + 43;
        Z4 = i612;
        Jg = i611;
        int i613 = i569 + 44;
        Z4 = i613;
        Kg = i612;
        int i614 = i569 + 45;
        Z4 = i614;
        Lg = i613;
        int i615 = i569 + 46;
        Z4 = i615;
        Mg = i614;
        Z4 = i569 + 47;
        Ng = i615;
        int i616 = Z4;
        int i617 = i616 + 1;
        Z4 = i617;
        Og = i616;
        int i618 = i616 + 2;
        Z4 = i618;
        Pg = i617;
        int i619 = i616 + 3;
        Z4 = i619;
        Qg = i618;
        int i620 = i616 + 4;
        Z4 = i620;
        Rg = i619;
        int i621 = i616 + 5;
        Z4 = i621;
        Sg = i620;
        int i622 = i616 + 6;
        Z4 = i622;
        Tg = i621;
        int i623 = i616 + 7;
        Z4 = i623;
        Ug = i622;
        int i624 = i616 + 8;
        Z4 = i624;
        Vg = i623;
        int i625 = i616 + 9;
        Z4 = i625;
        Wg = i624;
        int i626 = i616 + 10;
        Z4 = i626;
        Xg = i625;
        int i627 = i616 + 11;
        Z4 = i627;
        Yg = i626;
        int i628 = i616 + 12;
        Z4 = i628;
        Zg = i627;
        int i629 = i616 + 13;
        Z4 = i629;
        ah = i628;
        int i630 = i616 + 14;
        Z4 = i630;
        bh = i629;
        int i631 = i616 + 15;
        Z4 = i631;
        ch = i630;
        int i632 = i616 + 16;
        Z4 = i632;
        dh = i631;
        int i633 = i616 + 17;
        Z4 = i633;
        eh = i632;
        int i634 = i616 + 18;
        Z4 = i634;
        fh = i633;
        int i635 = i616 + 19;
        Z4 = i635;
        gh = i634;
        int i636 = i616 + 20;
        Z4 = i636;
        hh = i635;
        int i637 = i616 + 21;
        Z4 = i637;
        ih = i636;
        int i638 = i616 + 22;
        Z4 = i638;
        jh = i637;
        int i639 = i616 + 23;
        Z4 = i639;
        kh = i638;
        int i640 = i616 + 24;
        Z4 = i640;
        lh = i639;
        int i641 = i616 + 25;
        Z4 = i641;
        mh = i640;
        int i642 = i616 + 26;
        Z4 = i642;
        nh = i641;
        int i643 = i616 + 27;
        Z4 = i643;
        oh = i642;
        int i644 = i616 + 28;
        Z4 = i644;
        ph = i643;
        int i645 = i616 + 29;
        Z4 = i645;
        qh = i644;
        int i646 = i616 + 30;
        Z4 = i646;
        rh = i645;
        int i647 = i616 + 31;
        Z4 = i647;
        sh = i646;
        int i648 = i616 + 32;
        Z4 = i648;
        th = i647;
        int i649 = i616 + 33;
        Z4 = i649;
        uh = i648;
        int i650 = i616 + 34;
        Z4 = i650;
        vh = i649;
        int i651 = i616 + 35;
        Z4 = i651;
        wh = i650;
        int i652 = i616 + 36;
        Z4 = i652;
        xh = i651;
        int i653 = i616 + 37;
        Z4 = i653;
        yh = i652;
        int i654 = i616 + 38;
        Z4 = i654;
        zh = i653;
        int i655 = i616 + 39;
        Z4 = i655;
        Ah = i654;
        int i656 = i616 + 40;
        Z4 = i656;
        Bh = i655;
        int i657 = i616 + 41;
        Z4 = i657;
        Ch = i656;
        int i658 = i616 + 42;
        Z4 = i658;
        Dh = i657;
        int i659 = i616 + 43;
        Z4 = i659;
        Eh = i658;
        int i660 = i616 + 44;
        Z4 = i660;
        Fh = i659;
        int i661 = i616 + 45;
        Z4 = i661;
        Gh = i660;
        int i662 = i616 + 46;
        Z4 = i662;
        Hh = i661;
        Z4 = i616 + 47;
        Ih = i662;
        int i663 = Z4;
        int i664 = i663 + 1;
        Z4 = i664;
        Jh = i663;
        int i665 = i663 + 2;
        Z4 = i665;
        Kh = i664;
        int i666 = i663 + 3;
        Z4 = i666;
        Lh = i665;
        int i667 = i663 + 4;
        Z4 = i667;
        Mh = i666;
        int i668 = i663 + 5;
        Z4 = i668;
        Nh = i667;
        int i669 = i663 + 6;
        Z4 = i669;
        Oh = i668;
        int i670 = i663 + 7;
        Z4 = i670;
        Ph = i669;
        int i671 = i663 + 8;
        Z4 = i671;
        Qh = i670;
        int i672 = i663 + 9;
        Z4 = i672;
        Rh = i671;
        int i673 = i663 + 10;
        Z4 = i673;
        Sh = i672;
        int i674 = i663 + 11;
        Z4 = i674;
        Th = i673;
        int i675 = i663 + 12;
        Z4 = i675;
        Uh = i674;
        int i676 = i663 + 13;
        Z4 = i676;
        Vh = i675;
        int i677 = i663 + 14;
        Z4 = i677;
        Wh = i676;
        int i678 = i663 + 15;
        Z4 = i678;
        Xh = i677;
        int i679 = i663 + 16;
        Z4 = i679;
        Yh = i678;
        int i680 = i663 + 17;
        Z4 = i680;
        Zh = i679;
        int i681 = i663 + 18;
        Z4 = i681;
        ai = i680;
        int i682 = i663 + 19;
        Z4 = i682;
        bi = i681;
        int i683 = i663 + 20;
        Z4 = i683;
        ci = i682;
        int i684 = i663 + 21;
        Z4 = i684;
        di = i683;
        int i685 = i663 + 22;
        Z4 = i685;
        ei = i684;
        int i686 = i663 + 23;
        Z4 = i686;
        fi = i685;
        int i687 = i663 + 24;
        Z4 = i687;
        gi = i686;
        int i688 = i663 + 25;
        Z4 = i688;
        hi = i687;
        int i689 = i663 + 26;
        Z4 = i689;
        ii = i688;
        int i690 = i663 + 27;
        Z4 = i690;
        ji = i689;
        int i691 = i663 + 28;
        Z4 = i691;
        ki = i690;
        int i692 = i663 + 29;
        Z4 = i692;
        li = i691;
        int i693 = i663 + 30;
        Z4 = i693;
        mi = i692;
        int i694 = i663 + 31;
        Z4 = i694;
        ni = i693;
        int i695 = i663 + 32;
        Z4 = i695;
        oi = i694;
        int i696 = i663 + 33;
        Z4 = i696;
        pi = i695;
        int i697 = i663 + 34;
        Z4 = i697;
        qi = i696;
        int i698 = i663 + 35;
        Z4 = i698;
        ri = i697;
        int i699 = i663 + 36;
        Z4 = i699;
        si = i698;
        int i700 = i663 + 37;
        Z4 = i700;
        ti = i699;
        int i701 = i663 + 38;
        Z4 = i701;
        ui = i700;
        int i702 = i663 + 39;
        Z4 = i702;
        vi = i701;
        int i703 = i663 + 40;
        Z4 = i703;
        wi = i702;
        int i704 = i663 + 41;
        Z4 = i704;
        xi = i703;
        int i705 = i663 + 42;
        Z4 = i705;
        yi = i704;
        int i706 = i663 + 43;
        Z4 = i706;
        zi = i705;
        int i707 = i663 + 44;
        Z4 = i707;
        Ai = i706;
        int i708 = i663 + 45;
        Z4 = i708;
        Bi = i707;
        int i709 = i663 + 46;
        Z4 = i709;
        Ci = i708;
        Z4 = i663 + 47;
        Di = i709;
        int i710 = Z4;
        int i711 = i710 + 1;
        Z4 = i711;
        Ei = i710;
        int i712 = i710 + 2;
        Z4 = i712;
        Fi = i711;
        int i713 = i710 + 3;
        Z4 = i713;
        Gi = i712;
        int i714 = i710 + 4;
        Z4 = i714;
        Hi = i713;
        int i715 = i710 + 5;
        Z4 = i715;
        Ii = i714;
        int i716 = i710 + 6;
        Z4 = i716;
        Ji = i715;
        int i717 = i710 + 7;
        Z4 = i717;
        Ki = i716;
        int i718 = i710 + 8;
        Z4 = i718;
        Li = i717;
        int i719 = i710 + 9;
        Z4 = i719;
        Mi = i718;
        int i720 = i710 + 10;
        Z4 = i720;
        Ni = i719;
        int i721 = i710 + 11;
        Z4 = i721;
        Oi = i720;
        int i722 = i710 + 12;
        Z4 = i722;
        Pi = i721;
        int i723 = i710 + 13;
        Z4 = i723;
        Qi = i722;
        int i724 = i710 + 14;
        Z4 = i724;
        Ri = i723;
        int i725 = i710 + 15;
        Z4 = i725;
        Si = i724;
        int i726 = i710 + 16;
        Z4 = i726;
        Ti = i725;
        int i727 = i710 + 17;
        Z4 = i727;
        Ui = i726;
        int i728 = i710 + 18;
        Z4 = i728;
        Vi = i727;
        int i729 = i710 + 19;
        Z4 = i729;
        Wi = i728;
        int i730 = i710 + 20;
        Z4 = i730;
        Xi = i729;
        int i731 = i710 + 21;
        Z4 = i731;
        Yi = i730;
        int i732 = i710 + 22;
        Z4 = i732;
        Zi = i731;
        int i733 = i710 + 23;
        Z4 = i733;
        aj = i732;
        int i734 = i710 + 24;
        Z4 = i734;
        bj = i733;
        int i735 = i710 + 25;
        Z4 = i735;
        cj = i734;
        int i736 = i710 + 26;
        Z4 = i736;
        dj = i735;
        int i737 = i710 + 27;
        Z4 = i737;
        ej = i736;
        int i738 = i710 + 28;
        Z4 = i738;
        fj = i737;
        int i739 = i710 + 29;
        Z4 = i739;
        gj = i738;
        int i740 = i710 + 30;
        Z4 = i740;
        hj = i739;
        int i741 = i710 + 31;
        Z4 = i741;
        ij = i740;
        int i742 = i710 + 32;
        Z4 = i742;
        jj = i741;
        int i743 = i710 + 33;
        Z4 = i743;
        kj = i742;
        int i744 = i710 + 34;
        Z4 = i744;
        lj = i743;
        int i745 = i710 + 35;
        Z4 = i745;
        mj = i744;
        int i746 = i710 + 36;
        Z4 = i746;
        nj = i745;
        int i747 = i710 + 37;
        Z4 = i747;
        oj = i746;
        int i748 = i710 + 38;
        Z4 = i748;
        pj = i747;
        int i749 = i710 + 39;
        Z4 = i749;
        qj = i748;
        int i750 = i710 + 40;
        Z4 = i750;
        rj = i749;
        int i751 = i710 + 41;
        Z4 = i751;
        sj = i750;
        int i752 = i710 + 42;
        Z4 = i752;
        tj = i751;
        int i753 = i710 + 43;
        Z4 = i753;
        uj = i752;
        int i754 = i710 + 44;
        Z4 = i754;
        vj = i753;
        int i755 = i710 + 45;
        Z4 = i755;
        wj = i754;
        int i756 = i710 + 46;
        Z4 = i756;
        xj = i755;
        Z4 = i710 + 47;
        yj = i756;
        int i757 = Z4;
        int i758 = i757 + 1;
        Z4 = i758;
        zj = i757;
        int i759 = i757 + 2;
        Z4 = i759;
        Aj = i758;
        int i760 = i757 + 3;
        Z4 = i760;
        Bj = i759;
        int i761 = i757 + 4;
        Z4 = i761;
        Cj = i760;
        int i762 = i757 + 5;
        Z4 = i762;
        Dj = i761;
        int i763 = i757 + 6;
        Z4 = i763;
        Ej = i762;
        int i764 = i757 + 7;
        Z4 = i764;
        Fj = i763;
        int i765 = i757 + 8;
        Z4 = i765;
        Gj = i764;
        int i766 = i757 + 9;
        Z4 = i766;
        Hj = i765;
        int i767 = i757 + 10;
        Z4 = i767;
        Ij = i766;
        int i768 = i757 + 11;
        Z4 = i768;
        Jj = i767;
        int i769 = i757 + 12;
        Z4 = i769;
        Kj = i768;
        int i770 = i757 + 13;
        Z4 = i770;
        Lj = i769;
        int i771 = i757 + 14;
        Z4 = i771;
        Mj = i770;
        int i772 = i757 + 15;
        Z4 = i772;
        Nj = i771;
        int i773 = i757 + 16;
        Z4 = i773;
        Oj = i772;
        int i774 = i757 + 17;
        Z4 = i774;
        Pj = i773;
        int i775 = i757 + 18;
        Z4 = i775;
        Qj = i774;
        int i776 = i757 + 19;
        Z4 = i776;
        Rj = i775;
        int i777 = i757 + 20;
        Z4 = i777;
        Sj = i776;
        int i778 = i757 + 21;
        Z4 = i778;
        Tj = i777;
        int i779 = i757 + 22;
        Z4 = i779;
        Uj = i778;
        int i780 = i757 + 23;
        Z4 = i780;
        Vj = i779;
        int i781 = i757 + 24;
        Z4 = i781;
        Wj = i780;
        int i782 = i757 + 25;
        Z4 = i782;
        Xj = i781;
        int i783 = i757 + 26;
        Z4 = i783;
        Yj = i782;
        int i784 = i757 + 27;
        Z4 = i784;
        Zj = i783;
        int i785 = i757 + 28;
        Z4 = i785;
        ak = i784;
        int i786 = i757 + 29;
        Z4 = i786;
        bk = i785;
        int i787 = i757 + 30;
        Z4 = i787;
        ck = i786;
        int i788 = i757 + 31;
        Z4 = i788;
        dk = i787;
        int i789 = i757 + 32;
        Z4 = i789;
        ek = i788;
        int i790 = i757 + 33;
        Z4 = i790;
        fk = i789;
        int i791 = i757 + 34;
        Z4 = i791;
        gk = i790;
        int i792 = i757 + 35;
        Z4 = i792;
        hk = i791;
        int i793 = i757 + 36;
        Z4 = i793;
        ik = i792;
        int i794 = i757 + 37;
        Z4 = i794;
        jk = i793;
        kk = new int[]{i785, i786, i787, i788, i789, i790, i791, i792, i793};
        int i795 = i757 + 38;
        Z4 = i795;
        lk = i794;
        int i796 = i757 + 39;
        Z4 = i796;
        mk = i795;
        int i797 = i757 + 40;
        Z4 = i797;
        nk = i796;
        int i798 = i757 + 41;
        Z4 = i798;
        ok = i797;
        int i799 = i757 + 42;
        Z4 = i799;
        pk = i798;
        int i800 = i757 + 43;
        Z4 = i800;
        qk = i799;
        int i801 = i757 + 44;
        Z4 = i801;
        rk = i800;
        int i802 = i757 + 45;
        Z4 = i802;
        sk = i801;
        Z4 = i757 + 46;
        tk = i802;
        int i803 = Z4;
        int i804 = i803 + 1;
        Z4 = i804;
        uk = i803;
        int i805 = i803 + 2;
        Z4 = i805;
        vk = i804;
        int i806 = i803 + 3;
        Z4 = i806;
        wk = i805;
        int i807 = i803 + 4;
        Z4 = i807;
        xk = i806;
        int i808 = i803 + 5;
        Z4 = i808;
        yk = i807;
        int i809 = i803 + 6;
        Z4 = i809;
        zk = i808;
        int i810 = i803 + 7;
        Z4 = i810;
        Ak = i809;
        int i811 = i803 + 8;
        Z4 = i811;
        Bk = i810;
        int i812 = i803 + 9;
        Z4 = i812;
        Ck = i811;
        int i813 = i803 + 10;
        Z4 = i813;
        Dk = i812;
        int i814 = i803 + 11;
        Z4 = i814;
        Ek = i813;
        int i815 = i803 + 12;
        Z4 = i815;
        Fk = i814;
        int i816 = i803 + 13;
        Z4 = i816;
        Gk = i815;
        int i817 = i803 + 14;
        Z4 = i817;
        Hk = i816;
        int i818 = i803 + 15;
        Z4 = i818;
        Ik = i817;
        int i819 = i803 + 16;
        Z4 = i819;
        Jk = i818;
        int i820 = i803 + 17;
        Z4 = i820;
        Kk = i819;
        int i821 = i803 + 18;
        Z4 = i821;
        Lk = i820;
        int i822 = i803 + 19;
        Z4 = i822;
        Mk = i821;
        int i823 = i803 + 20;
        Z4 = i823;
        Nk = i822;
        int i824 = i803 + 21;
        Z4 = i824;
        Ok = i823;
        int i825 = i803 + 22;
        Z4 = i825;
        Pk = i824;
        int i826 = i803 + 23;
        Z4 = i826;
        Qk = i825;
        int i827 = i803 + 24;
        Z4 = i827;
        Rk = i826;
        int i828 = i803 + 25;
        Z4 = i828;
        Sk = i827;
        int i829 = i803 + 26;
        Z4 = i829;
        Tk = i828;
        int i830 = i803 + 27;
        Z4 = i830;
        Uk = i829;
        int i831 = i803 + 28;
        Z4 = i831;
        Vk = i830;
        int i832 = i803 + 29;
        Z4 = i832;
        Wk = i831;
        int i833 = i803 + 30;
        Z4 = i833;
        Xk = i832;
        int i834 = i803 + 31;
        Z4 = i834;
        Yk = i833;
        int i835 = i803 + 32;
        Z4 = i835;
        Zk = i834;
        int i836 = i803 + 33;
        Z4 = i836;
        al = i835;
        int i837 = i803 + 34;
        Z4 = i837;
        bl = i836;
        int i838 = i803 + 35;
        Z4 = i838;
        cl = i837;
        int i839 = i803 + 36;
        Z4 = i839;
        dl = i838;
        int i840 = i803 + 37;
        Z4 = i840;
        el = i839;
        int i841 = i803 + 38;
        Z4 = i841;
        fl = i840;
        int i842 = i803 + 39;
        Z4 = i842;
        gl = i841;
        int i843 = i803 + 40;
        Z4 = i843;
        hl = i842;
        int i844 = i803 + 41;
        Z4 = i844;
        il = i843;
        int i845 = i803 + 42;
        Z4 = i845;
        jl = i844;
        int i846 = i803 + 43;
        Z4 = i846;
        kl = i845;
        int i847 = i803 + 44;
        Z4 = i847;
        ll = i846;
        int i848 = i803 + 45;
        Z4 = i848;
        ml = i847;
        int i849 = i803 + 46;
        Z4 = i849;
        nl = i848;
        Z4 = i803 + 47;
        ol = i849;
        int i850 = Z4;
        int i851 = i850 + 1;
        Z4 = i851;
        pl = i850;
        ql = new int[]{i840};
        int i852 = i850 + 2;
        Z4 = i852;
        rl = i851;
        int i853 = i850 + 3;
        Z4 = i853;
        sl = i852;
        int i854 = i850 + 4;
        Z4 = i854;
        tl = i853;
        int i855 = i850 + 5;
        Z4 = i855;
        ul = i854;
        int i856 = i850 + 6;
        Z4 = i856;
        vl = i855;
        int i857 = i850 + 7;
        Z4 = i857;
        wl = i856;
        int i858 = i850 + 8;
        Z4 = i858;
        xl = i857;
        int i859 = i850 + 9;
        Z4 = i859;
        yl = i858;
        int i860 = i850 + 10;
        Z4 = i860;
        zl = i859;
        int i861 = i850 + 11;
        Z4 = i861;
        Al = i860;
        int i862 = i850 + 12;
        Z4 = i862;
        Bl = i861;
        int i863 = i850 + 13;
        Z4 = i863;
        Cl = i862;
        int i864 = i850 + 14;
        Z4 = i864;
        Dl = i863;
        int i865 = i850 + 15;
        Z4 = i865;
        El = i864;
        int i866 = i850 + 16;
        Z4 = i866;
        Fl = i865;
        int i867 = i850 + 17;
        Z4 = i867;
        Gl = i866;
        int i868 = i850 + 18;
        Z4 = i868;
        Hl = i867;
        int i869 = i850 + 19;
        Z4 = i869;
        Il = i868;
        int i870 = i850 + 20;
        Z4 = i870;
        Jl = i869;
        int i871 = i850 + 21;
        Z4 = i871;
        Kl = i870;
        int i872 = i850 + 22;
        Z4 = i872;
        Ll = i871;
        int i873 = i850 + 23;
        Z4 = i873;
        Ml = i872;
        int i874 = i850 + 24;
        Z4 = i874;
        Nl = i873;
        int i875 = i850 + 25;
        Z4 = i875;
        Ol = i874;
        int i876 = i850 + 26;
        Z4 = i876;
        Pl = i875;
        int i877 = i850 + 27;
        Z4 = i877;
        Ql = i876;
        int i878 = i850 + 28;
        Z4 = i878;
        Rl = i877;
        int i879 = i850 + 29;
        Z4 = i879;
        Sl = i878;
        int i880 = i850 + 30;
        Z4 = i880;
        Tl = i879;
        Z4 = i850 + 31;
        Ul = i880;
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
        Zl = gnf.b();
        int i881 = X5;
        sparseIntArray.put(i858, i881);
        int i882 = U6;
        sparseIntArray.put(i859, i882);
        sparseIntArray.put(i861, i882);
        sparseIntArray.put(tj, Li);
        sparseIntArray.put(vj, k7);
        sparseIntArray.put(Ua, nc);
        int i883 = xi;
        sparseIntArray.put(i860, i883);
        sparseIntArray.put(yi, i883);
        sparseIntArray.put(V5, i882);
        int i884 = W5;
        int i885 = t6;
        sparseIntArray.put(i884, i885);
        sparseIntArray.put(Dd, zi);
        int i886 = Ed;
        int i887 = Lb;
        sparseIntArray.put(i886, i887);
        sparseIntArray.put(Mb, i887);
        sparseIntArray.put(Wd, Yd);
        sparseIntArray.put(Xd, Zd);
        sparseIntArray.put(Dj, Cj);
        sparseIntArray.put(ge, fe);
        sparseIntArray.put(ic, hc);
        sparseIntArray.put(uf, Bf);
        sparseIntArray.put(Zi, Wi);
        sparseIntArray.put(Fi, i883);
        sparseIntArray.put(Z6, i885);
        sparseIntArray.put(fd, la);
        sparseIntArray.put(oa, i881);
        sparseIntArray.put(Ab, lb);
        sparseIntArray.put(gd, Oc);
        sparseIntArray.put(Bb, mb);
        SparseIntArray sparseIntArray2 = am;
        sparseIntArray2.put(G5, i882);
        sparseIntArray2.put(H5, C9);
        sparseIntArray2.put(Mi, I9);
        sparseIntArray2.put(ui, i882);
        sparseIntArray2.put(ia, ea);
        sparseIntArray2.put(N8, h6);
        int i888 = o6;
        int i889 = C6;
        sparseIntArray2.put(i888, i889);
        sparseIntArray2.put(p6, i889);
        sparseIntArray2.put(oj, bg);
        int i890 = pj;
        int i891 = ag;
        sparseIntArray2.put(i890, i891);
        sparseIntArray2.put(qj, i891);
        int i892 = Y5;
        int i893 = X5;
        sparseIntArray2.put(i892, i893);
        sparseIntArray2.put(Z5, i893);
        sparseIntArray2.put(I6, G6);
        sparseIntArray2.put(J6, H6);
        sparseIntArray2.put(K6, i893);
        sparseIntArray2.put(L6, i893);
        sparseIntArray2.put(a6, i893);
        sparseIntArray2.put(B7, v7);
        sparseIntArray2.put(C7, w7);
        int i894 = M6;
        int i895 = c6;
        sparseIntArray2.put(i894, i895);
        sparseIntArray2.put(N6, i895);
        sparseIntArray2.put(d6, i895);
        int i896 = zf;
        int i897 = yf;
        sparseIntArray2.put(i896, i897);
        sparseIntArray2.put(vf, i897);
        sparseIntArray2.put(Gf, k6);
        sparseIntArray2.put(Cf, Af);
        int i898 = rj;
        int i899 = Bf;
        sparseIntArray2.put(i898, i899);
        sparseIntArray2.put(sj, zj);
        sparseIntArray2.put(I5, i899);
        sparseIntArray2.put(J5, i897);
        SparseIntArray sparseIntArray3 = am;
        sparseIntArray3.put(K5, i897);
        int i900 = L5;
        int i901 = A6;
        sparseIntArray3.put(i900, i901);
        sparseIntArray3.put(ib, hf);
        sparseIntArray3.put(jb, i901);
        int i902 = M5;
        int i903 = v5;
        sparseIntArray3.put(i902, i903);
        sparseIntArray3.put(N5, i903);
        sparseIntArray3.put(O5, w5);
        sparseIntArray3.put(P5, wf);
        sparseIntArray3.put(G8, m8);
        int i904 = H8;
        int i905 = n8;
        sparseIntArray3.put(i904, i905);
        sparseIntArray3.put(I8, p8);
        sparseIntArray3.put(J8, i901);
        sparseIntArray3.put(K8, w8);
        sparseIntArray3.put(L8, x8);
        int i906 = c9;
        int i907 = a9;
        sparseIntArray3.put(i906, i907);
        int i908 = g9;
        int i909 = e9;
        sparseIntArray3.put(i908, i909);
        sparseIntArray3.put(S8, R8);
        sparseIntArray3.put(f9, i909);
        sparseIntArray3.put(h9, i909);
        sparseIntArray3.put(b9, i907);
        int i910 = G7;
        int i911 = P8;
        sparseIntArray3.put(i910, i911);
        int i912 = W8;
        int i913 = J9;
        sparseIntArray3.put(i912, i913);
        sparseIntArray3.put(X8, i911);
        int i914 = Y8;
        int i915 = I9;
        sparseIntArray3.put(i914, i915);
        sparseIntArray3.put(Z8, i915);
        sparseIntArray3.put(z8, D5);
        sparseIntArray3.put(d7, i911);
        int i916 = ja;
        int i917 = v8;
        sparseIntArray3.put(i916, i917);
        int i918 = ka;
        int i919 = mj;
        sparseIntArray3.put(i918, i919);
        sparseIntArray3.put(tb, i919);
        SparseIntArray sparseIntArray4 = am;
        int i920 = C8;
        int i921 = u8;
        sparseIntArray4.put(i920, i921);
        sparseIntArray4.put(D8, i917);
        sparseIntArray4.put(E8, i921);
        sparseIntArray4.put(F8, i905);
        sparseIntArray4.put(ki, b8);
        sparseIntArray4.put(G9, Y7);
        sparseIntArray4.put(xc, we);
        sparseIntArray4.put(B8, U6);
        int i922 = U9;
        int i923 = d5;
        sparseIntArray4.put(i922, i923);
        sparseIntArray4.put(V9, qd);
        sparseIntArray4.put(W9, i923);
        sparseIntArray4.put(X9, W6);
        sparseIntArray4.put(M8, m8);
        sparseIntArray4.put(p9, o9);
        sparseIntArray4.put(wb, ub);
        sparseIntArray4.put(xb, vb);
        sparseIntArray4.put(L9, i911);
        sparseIntArray4.put(M9, i913);
        sparseIntArray4.put(H7, E7);
        sparseIntArray4.put(Ai, zi);
        int i924 = Q5;
        int i925 = Bj;
        sparseIntArray4.put(i924, i925);
        sparseIntArray4.put(R5, i925);
        sparseIntArray4.put(dj, i923);
        int i926 = ej;
        int i927 = n6;
        sparseIntArray4.put(i926, i927);
        sparseIntArray4.put(fj, b5);
        sparseIntArray4.put(gj, c5);
        sparseIntArray4.put(Xi, i927);
        sparseIntArray4.put(aj, q6);
        int i928 = Gc;
        int i929 = xe;
        sparseIntArray4.put(i928, i929);
        SparseIntArray sparseIntArray5 = am;
        sparseIntArray5.put(fg, i929);
        int i930 = gg;
        sparseIntArray5.put(i930, He);
        sparseIntArray5.put(Hc, i930);
        int i931 = Y9;
        int i932 = ha;
        sparseIntArray5.put(i931, i932);
        sparseIntArray5.put(Z9, i932);
        int i933 = aa;
        int i934 = ea;
        sparseIntArray5.put(i933, i934);
        sparseIntArray5.put(ba, i934);
        sparseIntArray5.put(ig, M5);
        sparseIntArray5.put(Q9, v5);
        sparseIntArray5.put(i7, g6);
        sparseIntArray5.put(ni, s6);
        int i935 = oi;
        int i936 = F6;
        sparseIntArray5.put(i935, i936);
        sparseIntArray5.put(pi, i936);
        sparseIntArray5.put(qi, c6);
        sparseIntArray5.put(ga, fa);
        int i937 = Ad;
        int i938 = f8;
        sparseIntArray5.put(i937, i938);
        sparseIntArray5.put(Kc, i938);
        sparseIntArray5.put(Zb, dc);
        sparseIntArray5.put(ac, Yb);
        int i939 = t7;
        int i940 = X5;
        sparseIntArray5.put(i939, i940);
        int i941 = S5;
        int i942 = I7;
        sparseIntArray5.put(i941, i942);
        sparseIntArray5.put(lk, Te);
        sparseIntArray5.put(Dc, yc);
        sparseIntArray5.put(qk, lb);
        sparseIntArray5.put(rk, Qc);
        int i943 = nk;
        sparseIntArray5.put(i943, vd);
        sparseIntArray5.put(mk, Ib);
        sparseIntArray5.put(ok, i940);
        SparseIntArray sparseIntArray6 = am;
        sparseIntArray6.put(pk, i940);
        sparseIntArray6.put(T5, Sh);
        sparseIntArray6.put(Mk, O8);
        sparseIntArray6.put(Nk, a9);
        sparseIntArray6.put(F7, E7);
        sparseIntArray6.put(P7, i942);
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
        int i944 = Yj;
        int i945 = ik;
        sparseIntArray6.put(i944, i945);
        sparseIntArray6.put(Xj, i945);
        sparseIntArray6.put(Zj, jk);
        int i946 = fb;
        int i947 = U6;
        sparseIntArray6.put(i946, i947);
        sparseIntArray6.put(gb, i943);
        int i948 = Yh;
        sparseIntArray6.put(i948, Y6);
        int i949 = Zh;
        int i950 = X6;
        sparseIntArray6.put(i949, i950);
        sparseIntArray6.put(al, i948);
        int i951 = bl;
        int i952 = Zk;
        sparseIntArray6.put(i951, i952);
        SparseIntArray sparseIntArray7 = am;
        sparseIntArray7.put(cl, i949);
        sparseIntArray7.put(dl, i949);
        sparseIntArray7.put(hl, i952);
        int i953 = El;
        int i954 = A6;
        sparseIntArray7.put(i953, i954);
        sparseIntArray7.put(Dl, i947);
        sparseIntArray7.put(Cl, i954);
        sparseIntArray7.put(Fl, Ie);
        sparseIntArray7.put(Gl, Fe);
        int i955 = Hl;
        int i956 = b5;
        sparseIntArray7.put(i955, i956);
        sparseIntArray7.put(Il, i956);
        int i957 = Jl;
        int i958 = Je;
        sparseIntArray7.put(i957, i958);
        sparseIntArray7.put(Kl, i958);
        sparseIntArray7.put(Ll, i954);
        sparseIntArray7.put(u8, i954);
        sparseIntArray7.put(Pl, i954);
        sparseIntArray7.put(ei, i954);
        sparseIntArray7.put(Ql, i958);
        int i959 = Rl;
        sparseIntArray7.put(i959, k6);
        sparseIntArray7.put(Sl, c5);
        sparseIntArray7.put(Tl, i950);
        sparseIntArray7.put(Ul, dk);
        sparseIntArray7.put(lg, Pc);
        int i960 = mg;
        int i961 = xi;
        sparseIntArray7.put(i960, i961);
        int i962 = ng;
        int i963 = zi;
        sparseIntArray7.put(i962, i963);
        int i964 = og;
        int i965 = Bi;
        sparseIntArray7.put(i964, i965);
        int i966 = rg;
        int i967 = c8;
        sparseIntArray7.put(i966, i967);
        int i968 = ug;
        int i969 = f8;
        sparseIntArray7.put(i968, i969);
        sparseIntArray7.put(xg, i959);
        sparseIntArray7.put(Ag, Qc);
        sparseIntArray7.put(Bg, i961);
        sparseIntArray7.put(Cg, i963);
        sparseIntArray7.put(Dg, i965);
        sparseIntArray7.put(Gg, i967);
        sparseIntArray7.put(Jg, i969);
        am.put(Mg, i959);
        int i970 = 0;
        while (true) {
            int[] iArr = j8;
            if (i970 >= iArr.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr[i970]));
            i970++;
        }
        int i971 = 0;
        while (true) {
            int[] iArr2 = k8;
            if (i971 >= iArr2.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr2[i971]));
            i971++;
        }
        int i972 = 0;
        while (true) {
            int[] iArr3 = l8;
            if (i972 >= iArr3.length) {
                break;
            }
            bm.add(Integer.valueOf(iArr3[i972]));
            i972++;
        }
        int i973 = 0;
        while (true) {
            int[] iArr4 = kk;
            int length = iArr4.length;
            hashSet = bm;
            if (i973 >= length) {
                break;
            }
            hashSet.add(Integer.valueOf(iArr4[i973]));
            i973++;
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
        i6c i6cVar3 = new i6c();
        i6cVar3.a = "Blue";
        i6cVar3.d = "bluebubbles.attheme";
        i6cVar3.P = -6963476;
        i6cVar3.U = -1;
        i6cVar3.V = -3086593;
        i6cVar3.W = true;
        i6cVar3.c0 = n;
        i6cVar3.Z = (byte) 1;
        i6cVar3.t(new int[]{-10972987, -14444461, -3252606, -8428605, -14380627, -14050257, -7842636, -13464881, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-4660851, -328756, -1572, -4108434, -3031781, -1335, -198952, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -853047, -264993, 0, 0, -135756, -198730, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -2104672, -937328, -2637335, -2639714, -1270157, -3428124, -6570777, -7223828, -6567550, -1793599, -1855875, -4674838, -1336199, -2900876, -6247730}, new int[]{0, -4532067, -1257580, -1524266, -1646910, -1519483, -1324823, -4138509, -4202516, -2040429, -1458474, -1256030, -3814930, -1000039, -1450082, -3485987}, new int[]{0, -1909081, -1592444, -2969879, -2439762, -1137033, -2119471, -6962197, -4857383, -4270699, -3364639, -2117514, -5000734, -1598028, -2045813, -5853742}, new int[]{0, -6371440, -1319256, -1258616, -1712961, -1186647, -1193816, -4467224, -4203544, -3023977, -1061929, -1255788, -2113811, -806526, -1715305, -3485976}, new int[]{99, 9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "lp0prF8ISFAEAAAA_p385_CvG0w", "heptcj-hSVACAAAAC9RrMzOa-cs", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "dhf9pceaQVACAAAAbzdVo4SCiZA", "Ujx2TFcJSVACAAAARJ4vLa50MkM", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{0, v18.J2, 45, 0, 45, v18.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 52, 46, 57, 45, 64, 52, 35, 36, 41, 50, 50, 35, 38, 37, 30});
        I1(i6cVar3);
        L = i6cVar3;
        K = i6cVar3;
        arrayList.add(i6cVar3);
        hashMap.put("Blue", i6cVar3);
        i6c i6cVar4 = new i6c();
        i6cVar4.a = "Dark Blue";
        i6cVar4.d = "darkblue.attheme";
        i6cVar4.P = -10523006;
        i6cVar4.U = -9009508;
        i6cVar4.V = -8214301;
        i6cVar4.Z = (byte) 3;
        i6cVar4.t(new int[]{-7177260, -9860357, -14440464, -8687151, -9848491, -14053142, -9403671, -10044691, -13203974, -12138259, -10179489, -1344335, -1142742, -6127120, -2931932, -1131212, -8417365, -13270557}, new int[]{-6464359, -10267323, -13532789, -5413850, -11898828, -13410942, -13215889, -10914461, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-10465880, -9937588, -14983040, -6736562, -14197445, -13534568, -13144441, -10587280, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-14213586, -15263198, -16310753, -15724781, -15853551, -16051428, -14868183, -14668758, -15854566, -15326427, -15327979, -14411490, -14345453, -14738135, -14543346, -14212843, -15263205, -15854566}, new int[]{-15659501, -14277074, -15459034, -14542297, -14735336, -15129808, -15591910, -15459810, -15260623, -15853800, -15259879, -14477540, -14674936, -15461604, -13820650, -15067635, -14605528, -15260623}, new int[]{-13951445, -15395557, -15985382, -15855853, -16050417, -15525854, -15260627, -15327189, -15788258, -14799314, -15458796, -13952727, -13754603, -14081231, -14478324, -14081004, -15197667, -15788258}, new int[]{-15330777, -15066858, -15915220, -14213847, -15262439, -15260879, -15657695, -16443625, -15459285, -15589601, -14932454, -14740451, -15002870, -15264997, -13821660, -14805234, -14605784, -15459285}, new int[]{11, 12, 13, 14, 15, 16, 17, 18, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new String[]{"O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "dk_wwlghOFACAAAAfz9xrxi6euw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "kO4jyq55SFABAAAA0WEpcLfahXk", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "9GcNVISdSVADAAAAUcw5BYjELW4", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "9ShF73d1MFIIAAAAjWnm8_ZMe8Q", "3rX-PaKbSFACAAAAEiHNvcEm6X4", "dk_wwlghOFACAAAAfz9xrxi6euw", "fqv01SQemVIBAAAApND8LDRUhRU"}, new int[]{v18.B3, 45, v18.B3, v18.S1, 45, v18.B3, 45, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{40, 40, 31, 50, 25, 34, 35, 35, 38, 29, 24, 34, 34, 31, 29, 37, 21, 38});
        I1(i6cVar4);
        arrayList.add(i6cVar4);
        J = i6cVar4;
        hashMap.put("Dark Blue", i6cVar4);
        i6c i6cVar5 = new i6c();
        i6cVar5.a = "Arctic Blue";
        i6cVar5.d = "arctic.attheme";
        i6cVar5.P = -1971728;
        i6cVar5.U = -1;
        i6cVar5.V = -9657877;
        i6cVar5.Z = (byte) 5;
        i6cVar5.t(new int[]{-12537374, -12472227, -3240928, -11033621, -2194124, -3382903, -13332245, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-13525046, -14113959, -7579073, -13597229, -3581840, -8883763, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-11616542, -9716647, -6400452, -12008744, -2592697, -4297041, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-3808528, -2433367, -2700891, -1838093, -1120848, -1712148, -2037779, -4202261, -4005713, -1058332, -925763, -1975316, -1189672, -1318451, -2302235}, new int[]{-1510157, -4398164, -1647697, -3610898, -1130838, -1980692, -4270093, -4202261, -3415654, -1259815, -1521765, -4341268, -1127744, -1318219, -3945761}, new int[]{-4924688, -3283031, -1523567, -2494477, -1126510, -595210, -2037517, -3478548, -4661623, -927514, -796762, -2696971, -1188403, -1319735, -1577487}, new int[]{-3149585, -5714021, -1978209, -4925720, -1134713, -1718833, -3613709, -5317397, -3218014, -999207, -2116466, -4343054, -931397, -1583186, -3815718}, new int[]{9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"MIo6r0qGSFAFAAAAtL8TsDzNX60", "dhf9pceaQVACAAAAbzdVo4SCiZA", "fqv01SQemVIBAAAApND8LDRUhRU", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "pgJfpFNRSFABAAAACDT8s5sEjfc", "ptuUd96JSFACAAAATobI23sPpz0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "9iklpvIPQVABAAAAORQXKur_Eyc", "F5oWoCs7QFACAAAAgf2bD_mg8Bw"}, new int[]{v18.l5, v18.l5, v18.B3, v18.l5, 0, v18.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{50, 50, 58, 47, 46, 50, 49, 46, 51, 50, 49, 34, 54, 50, 40});
        I1(i6cVar5);
        arrayList.add(i6cVar5);
        hashMap.put("Arctic Blue", i6cVar5);
        i6c i6cVar6 = new i6c();
        i6cVar6.a = "Day";
        i6cVar6.d = "day.attheme";
        i6cVar6.P = -1;
        i6cVar6.U = -1315084;
        i6cVar6.V = -8604930;
        i6cVar6.Z = (byte) 2;
        i6cVar6.t(new int[]{-11099447, -3379581, -3109305, -3382174, -7963438, -11759137, -11029287, -11226775, -2506945, -3382174, -3379581, -6587438, -2649788, -8681301}, new int[]{-10125092, -9671214, -3451775, -3978678, -10711329, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-12664362, -3642988, -2383569, -3109317, -11422261, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, null, null, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "", "", "", "", "", "", "", "", "", "", "", "", ""}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        I1(i6cVar6);
        arrayList.add(i6cVar6);
        hashMap.put("Day", i6cVar6);
        i6c i6cVar7 = new i6c();
        i6cVar7.a = "Night";
        i6cVar7.d = "night.attheme";
        i6cVar7.P = -11315623;
        i6cVar7.U = -9143676;
        i6cVar7.V = -9067802;
        i6cVar7.Z = (byte) 4;
        i6cVar7.t(new int[]{-9781697, -7505693, -2204034, -10913816, -2375398, -12678921, -11881005, -11880383, -2534026, -1934037, -7115558, -3128522, -1528292, -8812381}, new int[]{-7712108, -4953061, -5288081, -14258547, -9154889, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-9939525, -5948598, -10335844, -13659747, -14054507, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-15330532, -14806760, -15791344, -16184308, -16313063, -15921641, -15656164, -15986420, -15856883, -14871025, -16185078, -14937584, -14869736, -15855598}, new int[]{-14673881, -15724781, -15002342, -15458526, -15987697, -16184820, -16118258, -16250616, -15067624, -15527923, -14804447, -15790836, -15987960, -16316665}, new int[]{-15856877, -14608861, -15528430, -15921391, -15722209, -15197144, -15458015, -15591406, -15528431, -15068401, -16053749, -15594229, -15395825, -15724012}, new int[]{-14804694, -15658986, -14609382, -15656421, -16118509, -15855854, -16315381, -16052981, -14544354, -15791092, -15659241, -16316922, -15988214, -16185077}, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"YIxYGEALQVADAAAAA3QbEH0AowY", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "O-wmAfBPSFADAAAA4zINVfD_bro", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "ptuUd96JSFACAAAATobI23sPpz0", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "Nl8Pg2rBQVACAAAA25Lxtb8SDp0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "9GcNVISdSVADAAAAUcw5BYjELW4", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{45, v18.S1, 0, v18.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{34, 47, 52, 48, 54, 50, 37, 56, 48, 49, 40, 64, 38, 48});
        I1(i6cVar7);
        arrayList.add(i6cVar7);
        hashMap.put("Night", i6cVar7);
        String str = null;
        String string = sharedPreferences.getString("themes2", null);
        if (sharedPreferences.getInt("remote_version", 0) == 1) {
            int i974 = 0;
            while (i974 < 4) {
                long[] jArr = E;
                StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
                sb2.append(i974 != 0 ? Integer.valueOf(i974) : "");
                jArr[i974] = sharedPreferences.getLong(sb2.toString(), 0L);
                int[] iArr5 = D;
                StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
                sb3.append(i974 != 0 ? Integer.valueOf(i974) : "");
                iArr5[i974] = sharedPreferences.getInt(sb3.toString(), 0);
                i974++;
            }
        }
        sharedPreferences.edit().putInt("remote_version", 1).apply();
        if (TextUtils.isEmpty(string)) {
            String string2 = sharedPreferences.getString("themes", null);
            if (!TextUtils.isEmpty(string2)) {
                for (String str2 : string2.split("&")) {
                    i6c f10 = i6c.f(str2);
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
                for (int i975 = 0; i975 < jSONArray.length(); i975++) {
                    i6c e10 = i6c.e(jSONArray.getJSONObject(i975));
                    if (e10 != null) {
                        G.add(e10);
                        F.add(e10);
                        H.put(e10.k(), e10);
                        e10.q(sharedPreferences);
                    }
                }
            } catch (Exception e11) {
                pj4.f(e11);
            }
        }
        Collections.sort(F, new lfa((byte) 14));
        SharedPreferences e12 = ep7.e1();
        try {
            HashMap hashMap2 = H;
            i6c i6cVar8 = (i6c) hashMap2.get("Dark Blue");
            String string3 = e12.getString("theme", null);
            if ("Default".equals(string3)) {
                i6cVar = (i6c) hashMap2.get("Blue");
                i6cVar.c0 = n;
            } else if ("Dark".equals(string3)) {
                i6cVar8.c0 = 9;
                i6cVar = i6cVar8;
            } else if (string3 != null) {
                i6cVar = (i6c) hashMap2.get(string3);
                if (i6cVar != null && !sharedPreferences.contains("lastDayTheme")) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("lastDayTheme", i6cVar.k());
                    edit.commit();
                }
            } else {
                i6cVar = null;
            }
            String string4 = e12.getString("nighttheme", null);
            if ("Default".equals(string4)) {
                i6cVar = (i6c) hashMap2.get("Blue");
                i6cVar.c0 = n;
            } else if ("Dark".equals(string4)) {
                J = i6cVar8;
                i6cVar8.c0 = 9;
            } else if (string4 != null && (i6cVar2 = (i6c) hashMap2.get(string4)) != null) {
                J = i6cVar2;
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
                i6c i6cVar9 = (i6c) it3.next();
                if (i6cVar9.d == null || i6cVar9.b0 == 0) {
                    i10 = i13;
                    it = it3;
                    editor3 = editor3;
                } else {
                    String string5 = sharedPreferences.getString("accents_" + i6cVar9.d, str);
                    i6cVar9.c0 = sharedPreferences.getInt("accent_current_" + i6cVar9.d, i6cVar9.W ? n : (byte) 0);
                    ArrayList arrayList2 = new ArrayList();
                    if (TextUtils.isEmpty(string5)) {
                        it = it3;
                        editor = editor3;
                        String str3 = "accent_for_" + i6cVar9.d;
                        int i976 = e12.getInt(str3, 0);
                        if (i976 != 0) {
                            if (editor == null) {
                                editor3 = e12.edit();
                                editor4 = sharedPreferences.edit();
                            } else {
                                editor3 = editor;
                            }
                            editor3.remove(str3);
                            int size = i6cVar9.f0.size();
                            int i977 = 0;
                            while (true) {
                                if (i977 >= size) {
                                    h6c h6cVar = new h6c();
                                    h6cVar.a = 100;
                                    h6cVar.c = i976;
                                    h6cVar.b = i6cVar9;
                                    i6cVar9.e0.put(100, h6cVar);
                                    arrayList2.add(0, h6cVar);
                                    i6cVar9.c0 = 100;
                                    i6cVar9.j0 = 101;
                                    SerializedData serializedData = new SerializedData(72);
                                    serializedData.writeInt32(9);
                                    serializedData.writeInt32(1);
                                    serializedData.writeInt32(h6cVar.a);
                                    serializedData.writeInt32(h6cVar.c);
                                    serializedData.writeInt32(h6cVar.e);
                                    serializedData.writeInt32(h6cVar.f);
                                    serializedData.writeInt32(h6cVar.g);
                                    serializedData.writeInt32(h6cVar.h);
                                    serializedData.writeBool(h6cVar.i);
                                    serializedData.writeInt64(h6cVar.j);
                                    serializedData.writeInt64(h6cVar.k);
                                    serializedData.writeInt64(h6cVar.l);
                                    serializedData.writeInt64(h6cVar.m);
                                    serializedData.writeInt32(h6cVar.n);
                                    serializedData.writeInt64(0L);
                                    serializedData.writeDouble(h6cVar.p);
                                    serializedData.writeBool(h6cVar.q);
                                    serializedData.writeString(h6cVar.o);
                                    serializedData.writeBool(false);
                                    i10 = 3;
                                    editor4.putString("accents_" + i6cVar9.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                                    break;
                                }
                                h6c h6cVar2 = (h6c) i6cVar9.f0.get(i977);
                                if (h6cVar2.c == i976) {
                                    i6cVar9.c0 = h6cVar2.a;
                                    i10 = 3;
                                    break;
                                }
                                i977++;
                            }
                            editor4.putInt("accent_current_" + i6cVar9.d, i6cVar9.c0);
                            if (!arrayList2.isEmpty()) {
                                i6cVar9.f0.addAll(0, arrayList2);
                                I1(i6cVar9);
                            }
                            sparseArray = i6cVar9.e0;
                            if (sparseArray != null && sparseArray.get(i6cVar9.c0) == null) {
                                i6cVar9.c0 = !i6cVar9.W ? n : (byte) 0;
                            }
                            i6cVar9.q(sharedPreferences);
                            i12 = i6cVar9.i(false);
                            if (i12 == null) {
                                i6cVar9.m0 = i12.y;
                            }
                        } else {
                            i10 = 3;
                        }
                    } else {
                        try {
                            SerializedData serializedData2 = new SerializedData(Base64.decode(string5, i13));
                            boolean z12 = true;
                            int readInt32 = serializedData2.readInt32(true);
                            int readInt322 = serializedData2.readInt32(true);
                            int i978 = 0;
                            while (i978 < readInt322) {
                                try {
                                    h6c h6cVar3 = new h6c();
                                    h6cVar3.a = serializedData2.readInt32(z12);
                                    h6cVar3.c = serializedData2.readInt32(z12);
                                    if (readInt32 >= 9) {
                                        h6cVar3.d = serializedData2.readInt32(z12);
                                    }
                                    h6cVar3.b = i6cVar9;
                                    h6cVar3.e = serializedData2.readInt32(true);
                                    h6cVar3.f = serializedData2.readInt32(true);
                                    if (readInt32 >= 7) {
                                        h6cVar3.g = serializedData2.readInt32(true);
                                        h6cVar3.h = serializedData2.readInt32(true);
                                    }
                                    if (readInt32 >= 8) {
                                        z11 = true;
                                        h6cVar3.i = serializedData2.readBool(true);
                                    } else {
                                        z11 = true;
                                    }
                                    if (readInt32 >= 3) {
                                        it2 = it3;
                                        editor2 = editor3;
                                        h6cVar3.j = serializedData2.readInt64(z11);
                                    } else {
                                        it2 = it3;
                                        editor2 = editor3;
                                        h6cVar3.j = serializedData2.readInt32(z11);
                                    }
                                    if (readInt32 >= 2) {
                                        h6cVar3.k = serializedData2.readInt64(z11);
                                    } else {
                                        h6cVar3.k = serializedData2.readInt32(z11);
                                    }
                                    ?? r11 = z11;
                                    if (readInt32 >= 6) {
                                        h6cVar3.l = serializedData2.readInt64(z11);
                                        h6cVar3.m = serializedData2.readInt64(z11);
                                        r11 = 1;
                                    }
                                    if (readInt32 >= r11) {
                                        h6cVar3.n = serializedData2.readInt32(r11);
                                    }
                                    if (readInt32 >= 4) {
                                        serializedData2.readInt64(r11);
                                        h6cVar3.p = (float) serializedData2.readDouble(r11);
                                        h6cVar3.q = serializedData2.readBool(r11);
                                        i11 = 5;
                                        if (readInt32 >= 5) {
                                            h6cVar3.o = serializedData2.readString(r11);
                                        }
                                        if (readInt32 >= i11 && serializedData2.readBool(true)) {
                                            h6cVar3.t = serializedData2.readInt32(true);
                                            h6cVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                        }
                                        tL_theme = h6cVar3.r;
                                        if (tL_theme != null) {
                                            h6cVar3.z = tL_theme.isDefault;
                                        }
                                        i6cVar9.e0.put(h6cVar3.a, h6cVar3);
                                        tL_theme2 = h6cVar3.r;
                                        if (tL_theme2 != null) {
                                            i6cVar9.g0.put(tL_theme2.id, h6cVar3);
                                        }
                                        arrayList2.add(h6cVar3);
                                        i6cVar9.j0 = Math.max(i6cVar9.j0, h6cVar3.a);
                                        i978++;
                                        it3 = it2;
                                        editor3 = editor2;
                                        i13 = 3;
                                        z12 = true;
                                    }
                                    i11 = 5;
                                    if (readInt32 >= i11) {
                                        h6cVar3.t = serializedData2.readInt32(true);
                                        h6cVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                    }
                                    tL_theme = h6cVar3.r;
                                    if (tL_theme != null) {
                                    }
                                    i6cVar9.e0.put(h6cVar3.a, h6cVar3);
                                    tL_theme2 = h6cVar3.r;
                                    if (tL_theme2 != null) {
                                    }
                                    arrayList2.add(h6cVar3);
                                    i6cVar9.j0 = Math.max(i6cVar9.j0, h6cVar3.a);
                                    i978++;
                                    it3 = it2;
                                    editor3 = editor2;
                                    i13 = 3;
                                    z12 = true;
                                } finally {
                                }
                            }
                            it = it3;
                            editor = editor3;
                            i10 = i13;
                        } catch (Throwable th2) {
                            pj4.f(th2);
                            throw new RuntimeException(th2);
                        }
                    }
                    editor3 = editor;
                    if (!arrayList2.isEmpty()) {
                    }
                    sparseArray = i6cVar9.e0;
                    if (sparseArray != null) {
                        i6cVar9.c0 = !i6cVar9.W ? n : (byte) 0;
                    }
                    i6cVar9.q(sharedPreferences);
                    i12 = i6cVar9.i(false);
                    if (i12 == null) {
                    }
                }
                it3 = it;
                i13 = i10;
                str = null;
            }
            SharedPreferences.Editor editor5 = editor3;
            int i979 = i13;
            if (editor5 != null) {
                editor5.commit();
                editor4.commit();
            }
            o = e12.getInt("selectedAutoNightType", Build.VERSION.SDK_INT >= 29 ? i979 : 0);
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
            if (i6cVar == null) {
                i6cVar = L;
            } else {
                K = i6cVar;
            }
            if (e12.contains("overrideThemeWallpaper") || e12.contains("selectedBackground2")) {
                boolean z13 = e12.getBoolean("overrideThemeWallpaper", false);
                long j12 = e12.getLong("selectedBackground2", 1000001L);
                if (j12 == -1 || (z13 && j12 != -2 && j12 != 1000001)) {
                    e6c e6cVar = new e6c();
                    e6cVar.d = e12.getInt("selectedColor", 0);
                    e6cVar.c = e12.getString("selectedBackgroundSlug", "");
                    if (j12 < -100 || j12 > -1 || e6cVar.d == 0) {
                        e6cVar.a = "wallpaper.jpg";
                        e6cVar.b = "wallpaper_original.jpg";
                    } else {
                        e6cVar.c = "c";
                        e6cVar.a = "";
                        e6cVar.b = "";
                    }
                    e6cVar.e = e12.getInt("selectedGradientColor", 0);
                    e6cVar.f = e12.getInt("selectedGradientColor2", 0);
                    e6cVar.g = e12.getInt("selectedGradientColor3", 0);
                    e6cVar.h = e12.getInt("selectedGradientRotation", 45);
                    e6cVar.i = e12.getBoolean("selectedBackgroundBlurred", false);
                    e6cVar.j = e12.getBoolean("selectedBackgroundMotion", false);
                    e6cVar.k = e12.getFloat("selectedIntensity", 0.5f);
                    K.v(e6cVar);
                    if (o != 0) {
                        J.v(e6cVar);
                    }
                }
                e12.edit().remove("overrideThemeWallpaper").remove("selectedBackground2").commit();
            }
            if (q1() == 2) {
                i6cVar = J;
                z10 = true;
            } else {
                z10 = false;
            }
            q(i6cVar, false, z10);
            cm.f3(new us6((byte) 4));
            qm = new w5c();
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
            pj4.f(e13);
            nhc.n(e13);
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
        float B10 = cm.B(i10);
        float B11 = cm.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float b10 = ny6.b(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * b10);
        int green = (int) (Color.green(HSVToColor) * b10);
        int blue = (int) (Color.blue(HSVToColor) * b10);
        return Color.argb(Color.alpha(HSVToColor), red < 0 ? 0 : Math.min(red, v18.d4), green < 0 ? 0 : Math.min(green, v18.d4), blue >= 0 ? Math.min(blue, v18.d4) : 0);
    }

    public static i6c A0() {
        i6c i6cVar = K;
        return i6cVar != null ? i6cVar : L;
    }

    public static void A1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof ujb) {
            ((ujb) drawable).b(i10);
            return;
        }
        if (drawable instanceof ru7) {
            ((ru7) drawable).a(i10);
            return;
        }
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof oaa) {
            ((oaa) drawable).b(i10);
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
                cm.r(m);
            }
            if (j) {
                j = false;
                cm.r(l);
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

    public static int B0(int i10) {
        int indexOfKey = cm.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = cm.valueAt(indexOfKey);
        h6c i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] N02 = N0(1);
        float[] N03 = N0(2);
        Color.colorToHSV(I.b0, N02);
        Color.colorToHSV(i11.c, N03);
        return A(N02, N03, valueAt, I.o(), valueAt);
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
                    i6c i6cVar = i11 == 0 ? K : J;
                    if (i6cVar != null && ztc.h(i6cVar.I).o()) {
                        h6c i12 = i6cVar.i(false);
                        TLRPC.TL_theme tL_theme = i6cVar.J;
                        if (tL_theme != null) {
                            i10 = i6cVar.I;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = ztc.w0;
                        }
                        if (tL_theme.document != null) {
                            A++;
                            TL_account.getTheme gettheme = new TL_account.getTheme();
                            gettheme.document_id = tL_theme.document.id;
                            gettheme.format = "android";
                            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                            tL_inputTheme.access_hash = tL_theme.access_hash;
                            tL_inputTheme.id = tL_theme.id;
                            gettheme.theme = tL_inputTheme;
                            ConnectionsManager.getInstance(i10).sendRequest(gettheme, new u5c(i12, i6cVar, tL_theme, b10));
                        }
                    }
                    i11++;
                }
            }
        }
    }

    public static int C0(int i10) {
        int i11 = Zl[i10];
        if (i11 != 0) {
            return i11;
        }
        int i12 = am.get(i10, -1);
        return i12 != -1 ? C0(i12) : ((i10 >= kb && i10 < rb) || i10 == x9 || i10 == H9 || i10 == y9 || i10 == Ae || i10 == Be) ? 0 : -65536;
    }

    public static void C1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof StateListDrawable) {
            try {
                Drawable M02 = z10 ? M0(0, drawable) : M0(1, drawable);
                if (M02 instanceof ShapeDrawable) {
                    ((ShapeDrawable) M02).getPaint().setColor(i10);
                } else {
                    M02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void D(SparseIntArray sparseIntArray, i6c i6cVar) {
        if (i6cVar == null || i6cVar.n0 != -1) {
            return;
        }
        int i10 = X5;
        if (lq2.h(lq2.f(0.5f, F0(sparseIntArray, i10), F0(sparseIntArray, i10))) < 0.5d) {
            i6cVar.n0 = 1;
        } else {
            i6cVar.n0 = 0;
        }
    }

    public static r D0() {
        r rVar = lm;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r();
        lm = rVar2;
        return rVar2;
    }

    public static void D1(w2a w2aVar, float f10, float f11, float f12, float f13) {
        if (wz8.B(w2aVar)) {
            int numberOfLayers = w2aVar.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = w2aVar.getDrawable(i10);
                if (drawable instanceof g6c) {
                    g6c g6cVar = (g6c) drawable;
                    float[] fArr = g6cVar.b;
                    float M10 = cm.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = cm.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = cm.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = cm.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    g6cVar.c = true;
                    g6cVar.invalidateSelf();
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
    public static pp2 E(i6c i6cVar, e6c e6cVar, SparseIntArray sparseIntArray, String str, String str2, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13, TLRPC.Document document, boolean z14) {
        int width;
        int height;
        Bitmap l12;
        Bitmap bitmap;
        boolean z15;
        String str3;
        Bitmap bitmap2;
        pp2 pp2Var = new pp2((byte) 16, false);
        Bitmap bitmap3 = null;
        pp2Var.b = z14 ? null : b0;
        byte b10 = 1;
        boolean z16 = (!z11 || z12) && e6cVar != null;
        if (e6cVar != null) {
            pp2Var.d = Boolean.valueOf(e6cVar.j);
            pp2Var.e = Boolean.valueOf((e6cVar.d == 0 || "d".equals(e6cVar.c) || "c".equals(e6cVar.c)) ? false : true);
        } else {
            pp2Var.d = Boolean.valueOf(i6cVar.n);
            pp2Var.e = Boolean.valueOf(i6cVar.r != 0);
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
                        bitmap2 = k0(str3, document, !z14);
                    } catch (Throwable th2) {
                        pj4.g(th2, true);
                    }
                    boolean z17 = (i16 == 0 && i16 != i13) || i15 != 0;
                    if (bitmap2 == null || z17) {
                        rt7 rt7Var = new rt7(false, i13, i16, i15, i14);
                        rt7Var.v(i11, bitmap2);
                        if (bitmap2 != null) {
                            rt7Var.w(rt7Var.f());
                        }
                        rt7Var.x(i12);
                        pp2Var.b = rt7Var;
                    } else {
                        pp2Var.b = new ColorDrawable(i13);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        pp2Var.d = Boolean.valueOf(z13);
                        pp2Var.e = Boolean.TRUE;
                    }
                    pp2Var.f = Boolean.TRUE;
                }
                bitmap2 = null;
                if (i16 == 0) {
                }
                if (bitmap2 == null) {
                }
                rt7 rt7Var2 = new rt7(false, i13, i16, i15, i14);
                rt7Var2.v(i11, bitmap2);
                if (bitmap2 != null) {
                }
                rt7Var2.x(i12);
                pp2Var.b = rt7Var2;
                if (!TextUtils.isEmpty(str3)) {
                }
                pp2Var.f = Boolean.TRUE;
            } else if (str2 != null) {
                try {
                    Bitmap l13 = l1(new FileInputStream(pgd.d(str2)), 0);
                    if (l13 != null) {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(l13);
                        pp2Var.b = bitmapDrawable;
                        pp2Var.c = bitmapDrawable;
                        pp2Var.f = Boolean.TRUE;
                    }
                } catch (Exception e10) {
                    pj4.g(e10, true);
                }
            } else if (i10 > 0 && (i6cVar.b != null || i6cVar.d != null)) {
                try {
                    String str4 = i6cVar.d;
                    Bitmap l14 = l1(new FileInputStream(str4 != null ? n0(str4) : new File(i6cVar.b)), i10);
                    if (l14 != null) {
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(l14);
                        b0 = bitmapDrawable2;
                        pp2Var.c = bitmapDrawable2;
                        pp2Var.b = bitmapDrawable2;
                        bitmapDrawable2.setFilterBitmap(true);
                        pp2Var.f = Boolean.TRUE;
                    }
                } catch (Throwable th3) {
                    pj4.g(th3, true);
                }
            }
        }
        if (((Drawable) pp2Var.b) == null) {
            int i17 = e6cVar != null ? e6cVar.d : 0;
            if (e6cVar != null) {
                if (!"d".equals(e6cVar.c)) {
                    if (!"c".equals(e6cVar.c) || e6cVar.e != 0) {
                        if (i17 != 0) {
                            boolean z18 = (e6cVar.e == 0 || e6cVar.f == 0) ? false : true;
                            if (((Boolean) pp2Var.e).booleanValue()) {
                                boolean z19 = !z14;
                                String str5 = e6cVar.c;
                                if (!TextUtils.isEmpty(str5)) {
                                    jgd d10 = xgd.d(str5);
                                    if (d10 != null) {
                                        bitmap = d10.a;
                                        File e11 = (((Boolean) pp2Var.e).booleanValue() || TextUtils.isEmpty(e6cVar.a)) ? null : pgd.e(e6cVar.a);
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
                                                pp2Var.b = bitmapDrawable3;
                                                bitmapDrawable3.setFilterBitmap(true);
                                                pp2Var.f = Boolean.TRUE;
                                            } else if (bitmap == null && e6cVar.e == 0) {
                                                pp2Var.b = new ColorDrawable(i17);
                                            } else {
                                                rt7 rt7Var3 = new rt7(false, e6cVar.d, e6cVar.e, e6cVar.f, e6cVar.g);
                                                rt7Var3.x(i12);
                                                if (bitmap != null) {
                                                    rt7Var3.v((int) (e6cVar.k * 100.0f), bitmap);
                                                    if (!z15) {
                                                        rt7Var3.w(rt7Var3.f());
                                                    }
                                                    pp2Var.f = Boolean.TRUE;
                                                }
                                                pp2Var.b = rt7Var3;
                                            }
                                        }
                                        z15 = false;
                                        if (bitmap3 != null) {
                                        }
                                    } else {
                                        int i18 = ztc.w0;
                                        t5c t5cVar = new t5c(z19, str5, b10);
                                        ju3 ju3Var = vgd.e;
                                        cm.f3(new xac(i18, (Object) str5, (Object) t5cVar, (byte) 10));
                                    }
                                }
                            }
                            bitmap = null;
                            if (((Boolean) pp2Var.e).booleanValue()) {
                            }
                            if (bitmap == null) {
                            }
                            z15 = false;
                            if (bitmap3 != null) {
                            }
                        } else {
                            File e12 = pgd.e(e6cVar.a);
                            if (e12.exists() && (l12 = l1(new FileInputStream(e12), 0)) != null) {
                                BitmapDrawable bitmapDrawable4 = new BitmapDrawable(l12);
                                pp2Var.b = bitmapDrawable4;
                                bitmapDrawable4.setFilterBitmap(true);
                                pp2Var.f = Boolean.TRUE;
                            }
                            if (((Drawable) pp2Var.b) == null) {
                                pp2Var.b = O(0, 0);
                                pp2Var.f = Boolean.FALSE;
                            }
                        }
                    }
                    if (((Drawable) pp2Var.b) == null) {
                        if (i17 == 0) {
                            i17 = -2693905;
                        }
                        pp2Var.b = new ColorDrawable(i17);
                    }
                }
            }
            pp2Var.b = O(0, 0);
            pp2Var.f = Boolean.FALSE;
            if (((Drawable) pp2Var.b) == null) {
            }
        }
        if (!fk6.e(32)) {
            Drawable drawable = (Drawable) pp2Var.b;
            if (drawable instanceof rt7) {
                rt7 rt7Var4 = (rt7) drawable;
                Bitmap bitmap4 = rt7Var4.t;
                if (bitmap4 == null) {
                    Point point = cm.q;
                    width = Math.min(point.x, point.y);
                    height = Math.max(point.x, point.y);
                } else {
                    width = bitmap4.getWidth();
                    height = rt7Var4.t.getHeight();
                }
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                ((Drawable) pp2Var.b).setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                ((Drawable) pp2Var.b).draw(canvas);
                pp2Var.b = new BitmapDrawable(createBitmap);
            }
        }
        return pp2Var;
    }

    public static int E0(int i10) {
        return v0(null, i10, true);
    }

    public static void E1(w2a w2aVar, int i10, int i11) {
        if (wz8.B(w2aVar)) {
            int numberOfLayers = w2aVar.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = w2aVar.getDrawable(i12);
                if (drawable instanceof g6c) {
                    g6c g6cVar = (g6c) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = g6cVar.b;
                    float M10 = cm.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = cm.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    g6cVar.c = true;
                    g6cVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static pp2 F(i6c i6cVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        float f10;
        float f11;
        boolean z11 = i6cVar.W && i6cVar.c0 == n;
        h6c i11 = i6cVar.i(false);
        String str2 = i11 != null ? i11.o : null;
        boolean z12 = i11 != null && i11.q;
        e6c e6cVar = i6cVar.m0;
        if (e6cVar != null) {
            f11 = e6cVar.k;
        } else {
            if (i11 == null) {
                f10 = i6cVar.H;
                return E(i6cVar, e6cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
            }
            f11 = i11.p;
        }
        f10 = f11 * 100.0f;
        return E(i6cVar, e6cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static int F0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : Zl[i10];
    }

    public static boolean F1(Drawable drawable, int i10, boolean z10) {
        Drawable M02;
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
                Drawable M03 = M0(0, drawable);
                if (M03 instanceof ShapeDrawable) {
                    z11 = ((ShapeDrawable) M03).getPaint().getColor() != i10;
                    try {
                        ((ShapeDrawable) M03).getPaint().setColor(i10);
                    } catch (Throwable unused) {
                        return z11;
                    }
                } else {
                    M03.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                    z11 = false;
                }
                M02 = M0(1, drawable);
            } else {
                M02 = M0(2, drawable);
                z11 = false;
            }
            if (!(M02 instanceof ShapeDrawable)) {
                M02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                return z11;
            }
            if (((ShapeDrawable) M02).getPaint().getColor() == i10 && !z11) {
                r1 = false;
            }
            try {
                ((ShapeDrawable) M02).getPaint().setColor(i10);
                return r1;
            } catch (Throwable unused2) {
                return r1;
            }
        } catch (Throwable unused3) {
            return false;
        }
    }

    public static void G(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        Drawable[] drawableArr;
        L();
        if (z10 || g3 != null) {
            f10 = 14.0f;
            f11 = 3.0f;
        } else {
            Resources resources = context.getResources();
            b3 = resources.getDrawable(R.drawable.video_muted);
            f3 = resources.getDrawable(R.drawable.media_live_on).mutate();
            g3 = new sf7(0, false, false, null);
            h3 = new sf7(0, false, true, null);
            i3 = new sf7(0, true, false, null);
            j3 = new sf7(0, true, true, null);
            k3 = new sf7(1, false, false, null);
            l3 = new sf7(1, false, true, null);
            m3 = new sf7(1, true, false, null);
            n3 = new sf7(1, true, true, null);
            zg8 zg8Var = new zg8();
            r3 = zg8Var;
            zg8Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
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
            y3 = new ru7();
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
            int M10 = cm.M(2.0f);
            RectF rectF = new RectF();
            T4[0] = new Path();
            T4[0].moveTo(cm.M(7.0f), cm.M(3.0f));
            T4[0].lineTo(cm.M(14.0f), cm.M(3.0f));
            f10 = 14.0f;
            T4[0].lineTo(cm.M(21.0f), cm.M(10.0f));
            T4[0].lineTo(cm.M(21.0f), cm.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(cm.M(21.0f) - i11, cm.M(19.0f) - M10, cm.M(21.0f), cm.M(19.0f) + M10);
            T4[0].arcTo(rectF, 0.0f, 90.0f, false);
            T4[0].lineTo(cm.M(6.0f), cm.M(21.0f));
            rectF.set(cm.M(5.0f), cm.M(19.0f) - M10, cm.M(5.0f) + i11, cm.M(19.0f) + M10);
            T4[0].arcTo(rectF, 90.0f, 90.0f, false);
            T4[0].lineTo(cm.M(5.0f), cm.M(4.0f));
            rectF.set(cm.M(5.0f), cm.M(3.0f), cm.M(5.0f) + i11, cm.M(3.0f) + i11);
            T4[0].arcTo(rectF, 180.0f, 90.0f, false);
            T4[0].close();
            T4[1] = new Path();
            T4[1].moveTo(cm.M(14.0f), cm.M(5.0f));
            T4[1].lineTo(cm.M(19.0f), cm.M(10.0f));
            T4[1].lineTo(cm.M(14.0f), cm.M(10.0f));
            T4[1].close();
            V4 = resources.getDrawable(R.drawable.filled_fire).mutate();
            W4 = resources.getDrawable(R.drawable.msg_round_gif_m).mutate();
            Drawable[][] drawableArr6 = O4;
            drawableArr6[0][0] = J(cm.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[0][1] = J(cm.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[1][0] = J(cm.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[1][1] = J(cm.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[2][0] = J(cm.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[2][1] = J(cm.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[3][0] = J(cm.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[3][1] = J(cm.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[4][0] = J(cm.M(44.0f), R.drawable.msg_round_cancel_m);
            drawableArr6[4][1] = J(cm.M(44.0f), R.drawable.msg_round_cancel_m);
            pq2 J10 = J(cm.M(44.0f), R.drawable.msg_contact);
            Drawable[] drawableArr7 = N4;
            drawableArr7[0] = J10;
            drawableArr7[1] = J(cm.M(44.0f), R.drawable.msg_contact);
            Drawable mutate5 = resources.getDrawable(R.drawable.msg_location).mutate();
            Drawable[] drawableArr8 = M4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(R.drawable.msg_location).mutate();
            c3 = y40.e(context, R.drawable.compose_panel_shadow);
            d3 = y40.e(context, R.drawable.sheet_shadow_round);
            t5a t5aVar = new t5a();
            Paint paint = new Paint(1);
            t5aVar.a = paint;
            paint.setShadowLayer(cm.M(4.0f), 0.0f, 0.0f, 1593835520);
            e3 = t5aVar;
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
        textPaint.setTextSize(cm.M(12.0f));
        x2.setTextSize(cm.M(12.0f));
        y2.setTextSize(cm.M(11.0f));
        A2.setTextSize(cm.M(15.0f));
        B2.setTextSize(cm.M(15.0f));
        C2.setTextSize(cm.M(13.0f));
        H2.setTextSize(cm.M(12.0f));
        z2.setTextSize(cm.M(12.0f));
        I2.setTextSize(cm.M(16.0f));
        J2.setTextSize(cm.M(15.0f));
        K2.setTextSize(cm.M(15.0f));
        L2.setTextSize(cm.M(15.0f));
        M2.setTextSize(cm.M(13.0f));
        D2.setTextSize(cm.M(12.0f));
        Q2.setTextSize(cm.M(r0));
        S2.setTextSize(cm.M(r0));
        T2.setTextSize(cm.M(r0));
        float f12 = (((hwa.S0 << 1) + 10) / f11) - 1.0f;
        X2.setTextSize(cm.M(f12));
        R2.setTextSize(cm.M(r0));
        O2.setTextSize(cm.M(f12));
        P2.setTextSize(cm.M(12.0f));
        N2.setTextSize(cm.M(12.0f));
        E2.setTextSize(cm.M(13.0f));
        F2.setTextSize(cm.M(13.0f));
        G2.setTextSize(cm.M(13.0f));
        V1.setStrokeWidth(cm.M(1.0f));
        X1.setStrokeWidth(cm.M(1.1f));
        m2.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        n2.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        o2.setTextSize(cm.M(Math.max(16, hwa.S0) - 3));
        p2.setTextSize(cm.M(Math.max(16, hwa.S0)));
        Z2.setTextSize(cm.M(15.0f));
        a3.setTextSize(cm.M(13.0f));
        e2.setStrokeWidth(cm.M(f11));
        f2.setStrokeWidth(cm.M(2.33f));
        Y2.setTextSize(cm.M(f10));
        Y2.setTypeface(cm.o());
    }

    public static w2a G0(int i10, int i11) {
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, Y(i10, -1));
    }

    public static void G1(View view, View view2, xpa xpaVar) {
        if (view == null || view2 == null) {
            return;
        }
        int[] iArr = rm;
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view2.getLocationOnScreen(iArr);
        if (view2 instanceof v8c) {
            Bitmap bitmap = L0(xpaVar.b).a[0].g;
            if (bitmap == null || L0(xpaVar.b).a[0].h != null) {
                i10 = (int) (i10 + (-((v8c) view2).M));
            } else {
                float width = bitmap.getWidth();
                i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) - ((v8c) view2).M) + i10);
            }
            i11 = (int) (i11 + (-((v8c) view2).N));
        }
        float measuredHeight = view2.getMeasuredHeight();
        if (view2 instanceof l4b) {
            l4b l4bVar = (l4b) view2;
            i11 -= l4bVar.getBackgroundTranslationY();
            measuredHeight = l4bVar.getBackgroundSizeY();
        }
        xpaVar.c(view2.getMeasuredWidth(), measuredHeight, i10 - iArr[0], i11 - iArr[1]);
    }

    public static ShapeDrawable H(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static String H0() {
        e6c e6cVar = I.m0;
        return e6cVar != null ? e6cVar.c : e1() ? "t" : "d";
    }

    public static void H1(i6c i6cVar, h6c h6cVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        if (tL_theme != null) {
            TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (i6cVar == null) {
                    String o02 = o0(themeSettings);
                    if (o02 == null || (i6cVar = (i6c) hashMap.get(o02)) == null) {
                        return;
                    } else {
                        h6cVar = (h6c) i6cVar.g0.get(tL_theme.id);
                    }
                }
                if (h6cVar == null) {
                    return;
                }
                TLRPC.TL_theme tL_theme2 = h6cVar.r;
                if (tL_theme2 != null) {
                    i6cVar.g0.remove(tL_theme2.id);
                }
                h6cVar.r = tL_theme;
                h6cVar.t = i10;
                i6cVar.g0.put(tL_theme.id, h6cVar);
                if (!i6c.a(h6cVar, themeSettings)) {
                    i6c.g(h6cVar, themeSettings);
                    i6c i6cVar2 = I;
                    if (i6cVar2 == i6cVar && i6cVar2.c0 == h6cVar.a) {
                        r1(false, false);
                        i6c i6cVar3 = I;
                        J1(i6cVar3, J == i6cVar3, -1, null);
                    }
                }
                TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                h6cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                i6cVar.X = false;
            } else {
                if (i6cVar != null) {
                    str = i6cVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    i6cVar = (i6c) hashMap.get(str);
                }
                if (i6cVar == null) {
                    return;
                }
                i6cVar.J = tL_theme;
                i6cVar.a = tL_theme.title;
                File file = new File(i6cVar.b);
                File file2 = new File(a.h(), nk4.q(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        cm.E(file, file2);
                        i6cVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        pj4.g(e10, true);
                    }
                }
                if (z10) {
                    i6cVar.K = false;
                    i6cVar.k0 = null;
                    i6cVar.l0 = null;
                    v18.f(i6cVar.I).a(i6cVar, v18.a2);
                    v18.f(i6cVar.I).a(i6cVar, v18.b2);
                    kj4 H10 = kj4.H(i6cVar.I);
                    TLRPC.TL_theme tL_theme3 = i6cVar.J;
                    H10.Z(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    i6cVar.X = false;
                }
                hashMap.put(i6cVar.k(), i6cVar);
            }
            w1(true, false);
        }
    }

    public static ShapeDrawable I(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static w2a I0(int i10, int i11, f6c f6cVar) {
        return i11 >= 0 ? new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(u0(i11, f6cVar)), new ColorDrawable(-1)) : c0(i10, 2, -1);
    }

    public static void I1(i6c i6cVar) {
        Collections.sort(i6cVar.f0, new lfa((byte) 13));
    }

    public static pq2 J(int i10, int i11) {
        Drawable e10 = i11 != 0 ? y40.e(a.b, i11) : null;
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        pq2 pq2Var = new pq2(shapeDrawable, e10);
        pq2Var.h = i10;
        pq2Var.n = i10;
        return pq2Var;
    }

    public static w2a J0(f6c f6cVar, boolean z10) {
        int u02 = u0(c6, f6cVar);
        return z10 ? I0(u02, X5, f6cVar) : c0(u02, 2, -1);
    }

    public static void J1(i6c i6cVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view == null || !view.isAttachedToWindow()) {
            iArr[0] = cm.q.x / 2;
            iArr[1] = 0;
        } else {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        }
        v18.e().k(v18.y4, i6cVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static w2a K(int i10, int i11, int i12) {
        z.setColor(-1);
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new v5c(i11, i12));
    }

    public static w2a K0(boolean z10) {
        int v02 = v0(null, c6, false);
        return z10 ? I0(v02, X5, null) : c0(v02, 2, -1);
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

    public static void L() {
        M();
        if (w2 == null) {
            w2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            x2 = textPaint;
            TextPaint g10 = cyb.g(textPaint, 1);
            y2 = g10;
            TextPaint g11 = cyb.g(g10, 1);
            A2 = g11;
            g11.setTypeface(cm.o());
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
            C2 = cyb.g(textPaint2, 1);
            Paint paint3 = new Paint();
            S1 = paint3;
            paint3.setPathEffect(ci6.c());
            Paint paint4 = new Paint();
            T1 = paint4;
            paint4.setPathEffect(ci6.c());
            Paint paint5 = new Paint();
            U1 = paint5;
            paint5.setPathEffect(ci6.c());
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
            J2 = cyb.g(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            K2 = textPaint5;
            TextPaint g12 = cyb.g(textPaint5, 1);
            L2 = g12;
            M2 = cyb.g(g12, 1);
            D2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            E2 = textPaint6;
            F2 = cyb.g(textPaint6, 1);
            N2 = new TextPaint(1);
            O2 = new TextPaint(1);
            P2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            Q2 = textPaint7;
            R2 = cyb.g(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            S2 = textPaint8;
            T2 = cyb.g(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            X2 = textPaint9;
            W2 = cyb.g(textPaint9, 1);
            Y2 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            G2 = textPaint10;
            textPaint10.setTypeface(cm.o());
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
            TextPaint g13 = cyb.g(m2, 1);
            p2 = g13;
            g13.setTypeface(cm.o());
            c2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            Z2 = textPaint11;
            a3 = cyb.g(textPaint11, 1);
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

    public static vpa L0(f6c f6cVar) {
        return f6cVar != null ? f6cVar.d() : X;
    }

    public static void L1(e eVar) {
        if (o != 0) {
            if (eVar != null) {
                try {
                    d51.b0(eVar).J(R.raw.auto_night_off, o == 3 ? on6.M0(2131753771, "AutoNightSystemModeOff") : on6.M0(2131753776, "AutoNightModeOff"), on6.M0(2131745093, "Settings"), 5000, false, new c89(eVar, (byte) 8)).j();
                } catch (Exception e10) {
                    pj4.g(e10, true);
                }
            }
            o = 0;
            u1();
            x();
        }
    }

    public static void M() {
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
                textPaint.setTypeface(cm.o());
                TextPaint textPaint2 = new TextPaint(1);
                Q2 = textPaint2;
                textPaint2.setTypeface(cm.o());
                TextPaint textPaint3 = new TextPaint(1);
                S2 = textPaint3;
                textPaint3.setTypeface(cm.o());
                T2 = new TextPaint(1);
                U2 = new TextPaint(1);
                V2 = new TextPaint(1);
                W2 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                X2 = textPaint4;
                textPaint4.setTypeface(cm.o());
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
                    s2[i10].setTextSize(cm.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    t2.setTextSize(cm.M(46.0f));
                    u2.setTextSize(cm.M(38.0f));
                    v2.setTextSize(cm.M(30.0f));
                    i2.setTextSize(cm.M(hwa.S0));
                    r2.setTextSize(cm.M(14.0f));
                    q2.setTextSize(cm.M(15.0f));
                    Q2.setTextSize(cm.M(r1));
                    S2.setTextSize(cm.M(r1));
                    T2.setTextSize(cm.M(r1));
                    float f10 = (((hwa.S0 << 1) + 10) / 3.0f) - 1.0f;
                    U2.setTextSize(cm.M(f10));
                    V2.setTextSize(cm.M(r1));
                    P2.setTextSize(cm.M(12.0f));
                    X2.setTextSize(cm.M(f10));
                    W2.setTextSize(cm.M(r1 - 2.0f));
                    R2.setTextSize(cm.M(r1));
                    O2.setTextSize(cm.M(f10));
                    j2.setTextSize(cm.M(Math.max(Math.min(10, hwa.S0 - 1), hwa.S0 - 2)));
                    k2.setTextSize(cm.M(Math.max(Math.min(10, hwa.S0 - 2), hwa.S0 - 3)));
                    l2.setTextSize(cm.M(Math.max(Math.min(10, hwa.S0 - 2), hwa.S0 - 5)));
                }
            }
        }
    }

    public static Drawable M0(int i10, Drawable drawable) {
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

    public static void M1(ug7 ug7Var) {
        i60 i60Var = X4;
        if (i60Var == null) {
            return;
        }
        if (i60Var.i == null || ug7Var == null) {
            i60Var.i = null;
            return;
        }
        HashMap hashMap = Y4;
        if (hashMap == null) {
            hashMap = new HashMap();
            Y4 = hashMap;
        }
        hashMap.put(ug7Var, X4);
        X4.d(false, null);
        cm.g3(new av1(ug7Var, (byte) 3), 200L);
        X4 = null;
    }

    public static void N(Context context) {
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
            l0.setStrokeWidth(cm.M(2.0f));
            l0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            k0 = paint4;
            paint4.setColor(0);
            k0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            m0 = new Paint(1);
            Paint paint5 = new Paint();
            j0 = paint5;
            paint5.setPathEffect(ci6.c());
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
            bi9 bi9Var = s1;
            if (bi9Var != null) {
                bi9Var.setCallback(null);
                s1.y(false);
            }
            bi9 bi9Var2 = t1;
            if (bi9Var2 != null) {
                bi9Var2.y(false);
            }
            bi9 bi9Var3 = u1;
            if (bi9Var3 != null) {
                bi9Var3.y(false);
            }
            bi9 bi9Var4 = v1;
            if (bi9Var4 != null) {
                bi9Var4.y(false);
            }
            bi9 bi9Var5 = w1;
            if (bi9Var5 != null) {
                bi9Var5.y(false);
            }
            bi9 bi9Var6 = x1;
            if (bi9Var6 != null) {
                bi9Var6.y(false);
            }
            s1 = new bi9(R.raw.chats_archiveavatar, cm.M(36.0f), cm.M(36.0f), false, null);
            t1 = new bi9(R.raw.chats_archive, cm.M(36.0f), cm.M(36.0f), false, null);
            u1 = new bi9(R.raw.chats_unarchive, cm.M(36.0f), cm.M(36.0f), false, null);
            v1 = new bi9(R.raw.chats_hide, cm.M(36.0f), cm.M(36.0f), false, null);
            w1 = new bi9(R.raw.chats_unhide, cm.M(36.0f), cm.M(36.0f), false, null);
            x1 = new bi9(R.raw.chat_audio_record_delete, cm.M(30.0f), cm.M(30.0f), false, null);
            F1 = new bi9(R.raw.swipe_mute, cm.M(36.0f), cm.M(36.0f), false, null);
            G1 = new bi9(R.raw.swipe_unmute, cm.M(36.0f), cm.M(36.0f), false, null);
            J1 = new bi9(R.raw.swipe_read, cm.M(36.0f), cm.M(36.0f), false, null);
            K1 = new bi9(R.raw.swipe_unread, cm.M(36.0f), cm.M(36.0f), false, null);
            H1 = new bi9(R.raw.swipe_delete, cm.M(36.0f), cm.M(36.0f), false, null);
            M1 = new bi9(R.raw.swipe_unpin, cm.M(36.0f), cm.M(36.0f), false, null);
            L1 = new bi9(R.raw.swipe_pin, cm.M(36.0f), cm.M(36.0f), false, null);
            I1 = new bi9(R.raw.swipe_community_ungroup, cm.M(28.0f), cm.M(28.0f), false, null);
            k();
        }
    }

    public static float[] N0(int i10) {
        ThreadLocal threadLocal = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? km : jm : im : hm : gm;
        float[] fArr = (float[]) threadLocal.get();
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[3];
        threadLocal.set(fArr2);
        return fArr2;
    }

    public static boolean N1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        return ((((((float) Color.blue(i11)) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f) + (((((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f) + ((((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f)) * 0.2126f)) > 0.705f || (blue * 0.0722f) + ((green * 0.7152f) + (red * 0.2126f)) > 0.705f;
    }

    public static rt7 O(int i10, int i11) {
        int i12;
        int i13;
        rt7 rt7Var = new rt7(false, -2368069, -9722489, -2762611, -7817084);
        if (i10 <= 0 || i11 <= 0) {
            Point point = cm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            jgd c10 = xgd.c();
            r1 = c10 != null ? c10.a : null;
            i12 = max;
            i13 = min;
        } else {
            i13 = i10;
            i12 = i11;
        }
        if (r1 == null) {
            r1 = pyb.c(1.0f, R.raw.default_pattern, i13, i12, -16777216, 2);
        }
        rt7Var.v(34, r1);
        rt7Var.w(rt7Var.f());
        return rt7Var;
    }

    public static i6c O0(String str) {
        return (i6c) H.get(str);
    }

    public static void P(Context context) {
        N(context);
        if (I0 == null) {
            TextPaint textPaint = new TextPaint(1);
            I0 = textPaint;
            TextPaint g10 = cyb.g(textPaint, 1);
            J0 = g10;
            g10.setTypeface(cm.o());
            t0 = new Paint(1);
            q0 = new Paint(1);
            x0 = new Paint(1);
        }
        I0.setTextSize(cm.M(12.0f));
        J0.setTextSize(cm.M(13.0f));
        if (y0 == null) {
            Resources resources = context.getResources();
            y0 = new TextPaint[2];
            z0 = new TextPaint[2];
            C0 = new TextPaint[2];
            E0 = new TextPaint[2];
            for (int i10 = 0; i10 < 2; i10++) {
                y0[i10] = new TextPaint(1);
                y0[i10].setTypeface(cm.o());
                z0[i10] = new TextPaint(1);
                z0[i10].setTypeface(cm.o());
                C0[i10] = new TextPaint(1);
                E0[i10] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            A0 = textPaint2;
            TextPaint g11 = cyb.g(textPaint2, 1);
            B0 = g11;
            TextPaint g12 = cyb.g(g11, 1);
            D0 = g12;
            F0 = cyb.g(g12, 1);
            G0 = new TextPaint(1);
            H0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            K0 = textPaint3;
            TextPaint g13 = cyb.g(textPaint3, 1);
            L0 = g13;
            M0 = cyb.g(g13, 1);
            N0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            O0 = textPaint4;
            textPaint4.setTypeface(cm.o());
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
            U0 = new ru7();
            V0 = resources.getDrawable(R.drawable.list_warning_sign);
            W0 = resources.getDrawable(R.drawable.list_reorder).mutate();
            Z0 = resources.getDrawable(R.drawable.list_mute).mutate();
            a1 = resources.getDrawable(R.drawable.list_unmute).mutate();
            b1 = resources.getDrawable(R.drawable.mini_ephemeral_hidden_16).mutate();
            c1 = resources.getDrawable(R.drawable.verified_area).mutate();
            d1 = new oaa(0);
            e1 = new oaa(1);
            f1 = new oaa(2);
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
            float M10 = cm.M(12.0f);
            float M11 = cm.M(12.0f);
            rectF.set(M10 - cm.M(5.0f), M11 - cm.M(5.0f), cm.M(5.0f) + M10, cm.M(5.0f) + M11);
            U4[2].arcTo(rectF, -160.0f, -110.0f, true);
            U4[2].arcTo(rectF, 20.0f, -110.0f, true);
            U4[0].moveTo(M10, cm.M(8.0f) + M11);
            U4[0].lineTo(M10, cm.M(2.0f) + M11);
            U4[0].lineTo(cm.M(3.0f) + M10, cm.M(5.0f) + M11);
            U4[0].close();
            U4[0].moveTo(M10, M11 - cm.M(8.0f));
            U4[0].lineTo(M10, M11 - cm.M(2.0f));
            U4[0].lineTo(M10 - cm.M(3.0f), M11 - cm.M(5.0f));
            U4[0].close();
            n();
        }
        D0.setTextSize(cm.M(14.0f));
        F0.setTextSize(cm.M(12.0f));
        G0.setTextSize(cm.M(12.0f));
        G0.setTypeface(cm.o());
        H0.setTextSize(cm.M(12.0f));
        H0.setTypeface(cm.o());
        K0.setTextSize(cm.M(13.0f));
        L0.setTextSize(cm.M(11.0f));
        M0.setTextSize(cm.M(15.0f));
        N0.setTextSize(cm.M(15.0f));
        O0.setTextSize(cm.M(10.0f));
        A0.setTextSize(cm.M(16.0f));
        B0.setTextSize(cm.M(16.0f));
    }

    public static Drawable P0(String str) {
        return (Drawable) Vl.get(str);
    }

    public static y5c Q(Context context) {
        return R(context, v0(null, o5, false), v0(null, p5, false));
    }

    public static Drawable Q0(String str, f6c f6cVar) {
        Drawable drawable = f6cVar != null ? f6cVar.getDrawable(str) : null;
        return drawable != null ? drawable : (Drawable) Vl.get(str);
    }

    public static y5c R(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(R.drawable.search_dark).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(R.drawable.search_dark_activated).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        y5c y5cVar = new y5c();
        y5cVar.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_focused}, mutate2);
        y5cVar.addState(new int[]{android.R.attr.state_focused}, mutate2);
        y5cVar.addState(StateSet.WILD_CARD, mutate);
        return y5cVar;
    }

    public static SparseIntArray R0(File file, String str, String[] strArr) {
        boolean z10;
        FileInputStream fileInputStream;
        int intValue;
        SparseIntArray sparseIntArray = new SparseIntArray();
        FileInputStream fileInputStream2 = null;
        try {
            byte[] bArr = new byte[1024];
            fileInputStream = new FileInputStream(str != null ? n0(str) : file);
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
                                    int d10 = gnf.d(substring);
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
                        pj4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                pj4.g(e, z10);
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
            pj4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static y5c S(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        y5c y5cVar = new y5c();
        y5cVar.setEnterFadeDuration(1);
        y5cVar.setExitFadeDuration(v18.d3);
        y5cVar.addState(new int[]{android.R.attr.state_selected}, mutate2);
        y5cVar.addState(new int[0], mutate);
        return y5cVar;
    }

    public static float S0(float f10) {
        return (f10 >= 0.0f || I.o()) ? f10 : -f10;
    }

    public static w2a T(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new a6c(i11, i12, i13, i14, f10));
    }

    public static Paint T0(f6c f6cVar) {
        Paint c10;
        return (f6cVar == null || (c10 = f6cVar.c("paintDivider")) == null) ? U0("paintDivider") : c10;
    }

    public static void U(Context context) {
        if (O1 == null) {
            N1 = new TextPaint(1);
            Resources resources = context.getResources();
            O1 = resources.getDrawable(R.drawable.verified_area).mutate();
            P1 = resources.getDrawable(R.drawable.verified_check).mutate();
            p();
        }
        N1.setTextSize(cm.M(16.0f));
    }

    public static Paint U0(String str) {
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

    public static w2a V(int i10, int i11, int i12) {
        z.setColor(-1);
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new g6c(i11, i12));
    }

    public static Drawable V0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = y40.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static w2a W(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), Z(cm.M(f10), cm.M(f11), i10), new g6c(f10, f11));
    }

    public static Drawable W0(Context context, int i10, int i11) {
        return V0(context, i10, v0(null, i11, false));
    }

    public static w2a X(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new g6c(i11, i12, i13, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable X0(boolean z10) {
        File file;
        int i10;
        Throwable th2;
        FileInputStream fileInputStream;
        int i11 = dm.get(ye);
        jgd jgdVar = null;
        if (i11 != 0) {
            int i12 = dm.get(ze);
            int i13 = dm.get(Ae);
            int i14 = dm.get(Be);
            dm.get(Ce, -1);
            h6c i15 = I.i(false);
            if (i15 != null && !TextUtils.isEmpty(i15.o) && M == null) {
                jgdVar = xgd.d(i15.o);
            }
            if (i12 == 0 && jgdVar == null) {
                return new ColorDrawable(i11);
            }
            rt7 rt7Var = new rt7(false, i11, i12, i13, i14);
            if (jgdVar != null) {
                rt7Var.v((int) (i15.p * 100.0f), jgdVar.a);
                rt7Var.w(rt7Var.f());
            }
            return rt7Var;
        }
        if (d0 > 0) {
            i6c i6cVar = I;
            if (i6cVar.b != null || i6cVar.d != null) {
                String str = i6cVar.d;
                file = str != null ? n0(str) : new File(I.b);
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
                                    int M10 = cm.M(100.0f);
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
                                        pj4.g(e10, true);
                                        return bitmapDrawable;
                                    }
                                } catch (Throwable th3) {
                                    fileInputStream = fileInputStream2;
                                    th2 = th3;
                                    try {
                                        pj4.g(th2, true);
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
                        pj4.g(e11, true);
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

    public static ShapeDrawable Y(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static int Y0(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static ShapeDrawable Z(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static String Z0(e6c e6cVar) {
        String str;
        if (e6cVar == null || TextUtils.isEmpty(e6cVar.c) || e6cVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (e6cVar.i) {
            sb2.append("blur");
        }
        if (e6cVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = e6cVar.d;
        if (i10 == 0) {
            str = "https://attheme.org?slug=" + e6cVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (e6cVar.d >> 8)) & 255), Byte.valueOf((byte) (e6cVar.d & v18.d4))).toLowerCase();
            int i11 = e6cVar.e;
            String lowerCase2 = i11 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (e6cVar.e >> 8)) & 255), Byte.valueOf((byte) (e6cVar.e & v18.d4))).toLowerCase() : null;
            int i12 = e6cVar.f;
            String lowerCase3 = i12 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (e6cVar.f >> 8)) & 255), Byte.valueOf((byte) (e6cVar.f & v18.d4))).toLowerCase() : null;
            int i13 = e6cVar.g;
            String lowerCase4 = i13 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (e6cVar.g >> 8)) & 255), Byte.valueOf((byte) (e6cVar.g & v18.d4))).toLowerCase() : null;
            if (lowerCase2 != null) {
                if (lowerCase3 == null) {
                    StringBuilder l10 = y40.l(nk4.r(lowerCase, "-", lowerCase2), "&rotation=");
                    l10.append(e6cVar.h);
                    lowerCase = l10.toString();
                } else if (lowerCase4 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(lowerCase);
                    sb3.append("~");
                    sb3.append(lowerCase2);
                    sb3.append("~");
                    sb3.append(lowerCase3);
                    lowerCase = y40.k(sb3, "~", lowerCase4);
                } else {
                    lowerCase = lowerCase + "~" + lowerCase2 + "~" + lowerCase3;
                }
            }
            str = "https://attheme.org?slug=" + e6cVar.c + "&intensity=" + ((int) (e6cVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() <= 0) {
            return str;
        }
        StringBuilder l11 = y40.l(str, "&mode=");
        l11.append(sb2.toString());
        return l11.toString();
    }

    public static int a(float f10, float f11, int i10) {
        float[] N02 = N0(5);
        Color.colorToHSV(i10, N02);
        float f12 = N02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            N02[1] = dff.a(f12 + f10, 0.0f, 1.0f);
        }
        N02[2] = dff.a(N02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static InsetDrawable a0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(cm.O(2.0f), 0.0f, cm.O(0.33f), p1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
    }

    public static f6c a1(f6c f6cVar) {
        if (f6cVar == null) {
            return null;
        }
        return f6cVar.h();
    }

    public static int b(int i10, int i11) {
        float[] N02 = N0(5);
        Color.colorToHSV(i11, N02);
        float f10 = N02[0];
        float f11 = N02[1];
        Color.colorToHSV(i10, N02);
        N02[0] = f10;
        N02[1] = cm.U1(N02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static w2a b0(int i10, int i11) {
        return c0(i10, i11, -1);
    }

    public static boolean b1() {
        return P && I.m0 != null;
    }

    public static void c(String str, Drawable drawable, int i10) {
        Vl.put(str, drawable);
        Wl.put(str, Integer.valueOf(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w2a c0(int i10, int i11, int i12) {
        Drawable drawable;
        if (i11 != 1 && i11 != 5) {
            if (i11 == 1 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) {
                z.setColor(-1);
                drawable = new z5c(i11, i12);
            } else if (i11 == 2) {
                drawable = new ColorDrawable(-1);
            }
            w2a w2aVar = new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
            if (i11 == 1) {
                if (i11 == 5) {
                    w2aVar.setRadius(-1);
                }
                return w2aVar;
            }
            if (i12 <= 0) {
                i12 = cm.M(20.0f);
            }
            w2aVar.setRadius(i12);
            return w2aVar;
        }
        drawable = null;
        w2a w2aVar2 = new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
        if (i11 == 1) {
        }
    }

    public static boolean c1(int i10) {
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        float f10 = N02[1];
        return f10 > 0.1f && f10 < 0.9f;
    }

    public static void d(int i10, Paint paint, String str) {
        Xl.put(str, paint);
        Yl.put(str, Integer.valueOf(i10));
    }

    public static w2a d0(int i10, int i11) {
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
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

    public static aba e0(int i10, View view, View view2, f6c f6cVar) {
        return new aba(view, view2, new xpa(f6cVar), i10);
    }

    public static boolean e1() {
        i6c i6cVar = I;
        if (i6cVar.W && i6cVar.c0 == n) {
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

    public static w2a f0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean f1() {
        return em != null;
    }

    public static void g(Drawable drawable) {
        int i10 = dm.get(sd);
        boolean z10 = (drawable instanceof rt7) && i10 == 0;
        if (i10 == 0) {
            i10 = TLObject.FLAG_30;
        }
        vpa vpaVar = X;
        vpaVar.i(3).c.a(i10);
        if (!z10) {
            vpaVar.g(3, null, null);
            vpaVar.f(3, null, v18.d4);
            return;
        }
        rt7 rt7Var = (rt7) drawable;
        Bitmap bitmap = rt7Var.h;
        int i11 = l4b.W;
        vpaVar.g(3, bitmap, new kf8(rt7Var, (byte) 25));
        ColorMatrix colorMatrix = new ColorMatrix();
        cm.i(colorMatrix, 2.5f);
        cm.o2(colorMatrix, 0.75f);
        vpaVar.f(3, colorMatrix, 64);
    }

    public static w2a g0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean g1(f6c f6cVar) {
        return f6cVar != null ? f6cVar.e() : hwa.C0;
    }

    public static void h() {
        Drawable drawable = b0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static boolean h0(i6c i6cVar, h6c h6cVar, boolean z10) {
        boolean z11 = false;
        if (h6cVar == null || i6cVar == null || i6cVar.f0 == null) {
            return false;
        }
        int i10 = h6cVar.a;
        boolean z12 = i10 == i6cVar.c0;
        i6cVar.e0.remove(i10);
        i6cVar.f0.remove(h6cVar);
        TLRPC.TL_theme tL_theme = h6cVar.r;
        if (tL_theme != null) {
            i6cVar.g0.remove(tL_theme.id);
        }
        e6c e6cVar = h6cVar.y;
        if (e6cVar != null) {
            e6cVar.a();
        }
        if (z12) {
            i6cVar.u(((h6c) i6cVar.f0.get(0)).a);
        }
        if (z10) {
            x1(i6cVar, true, false, false, false, false);
            if (h6cVar.r != null) {
                ep7 s12 = ep7.s1(h6cVar.t);
                if (z12 && i6cVar == J) {
                    z11 = true;
                }
                s12.J4(i6cVar, h6cVar, z11, true);
            }
        }
        return z12;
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
        kf8 kf8Var;
        if (m2 == null) {
            return;
        }
        W = Z;
        Y = a0;
        boolean z11 = hwa.C0;
        int i13 = Wc;
        if (z11) {
            int v02 = v0(null, oa, false);
            int v03 = v0(null, ya, false);
            valueAt = lq2.k(v03, v02);
            valueAt2 = lq2.k(lq2.o(v03, Math.min(v18.d4, Color.alpha(v03) << 1)), v02);
            W = valueAt;
            Y = valueAt2;
        } else {
            int indexOfKey = dm.indexOfKey(i13);
            valueAt = indexOfKey >= 0 ? dm.valueAt(indexOfKey) : W;
            int indexOfKey2 = dm.indexOfKey(Xc);
            valueAt2 = indexOfKey2 >= 0 ? dm.valueAt(indexOfKey2) : Y;
        }
        vpa vpaVar = X;
        if (z11 || !((((z10 = drawable instanceof rt7)) || (drawable instanceof BitmapDrawable)) && fk6.e(32))) {
            vpaVar.g(1, null, null);
            vpaVar.g(2, null, null);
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
                rt7 rt7Var = (rt7) drawable;
                bitmap = rt7Var.h;
                int i16 = l4b.W;
                kf8Var = new kf8(rt7Var, (byte) 25);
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
                        cm.o2(colorMatrix, 0.94f);
                        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        drawable.draw(new Canvas(bitmap));
                        drawable.setColorFilter(colorFilter);
                        Utilities.blurBitmap(bitmap, 3);
                        tm = bitmap;
                    }
                } else {
                    bitmap = tm;
                }
                kf8Var = null;
            } else {
                bitmap = null;
                kf8Var = null;
            }
            vpaVar.g(1, bitmap, kf8Var);
            vpaVar.g(2, bitmap, kf8Var);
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
        vpaVar.i(1).c.a(valueAt);
        vpaVar.i(2).c.a(valueAt2);
        if (vpaVar.a[0].g == null || !(dm.indexOfKey(i13) < 0 || (drawable instanceof rt7) || (drawable instanceof BitmapDrawable))) {
            vpaVar.f(1, null, v18.d4);
            vpaVar.f(2, null, v18.d4);
            return;
        }
        ColorMatrix colorMatrix2 = new ColorMatrix();
        if (drawable instanceof rt7) {
            if (((rt7) drawable).s >= 0.0f) {
                colorMatrix2.setSaturation(1.6f);
                cm.o2(colorMatrix2, I.o() ? 0.97f : 0.92f);
                cm.h(colorMatrix2, I.o() ? 0.12f : -0.06f);
            } else {
                colorMatrix2.setSaturation(1.1f);
                cm.o2(colorMatrix2, I.o() ? 0.4f : 0.8f);
                cm.h(colorMatrix2, I.o() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix2.setSaturation(1.6f);
            cm.o2(colorMatrix2, I.o() ? 0.9f : 0.84f);
            cm.h(colorMatrix2, I.o() ? -0.04f : 0.06f);
        }
        vpaVar.f(1, colorMatrix2, v18.d4);
        ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
        cm.i(colorMatrix3, 0.26f);
        cm.o2(colorMatrix3, 0.92f);
        vpaVar.f(2, colorMatrix3, v18.d4);
    }

    public static i6c i0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            i6c i6cVar = new i6c();
            i6cVar.a = str;
            i6cVar.J = tL_theme;
            i6cVar.b = file.getAbsolutePath();
            i6cVar.I = ztc.w0;
            String[] strArr = new String[1];
            D(R0(new File(i6cVar.b), null, strArr), i6cVar);
            if (TextUtils.isEmpty(strArr[0])) {
                e0 = null;
                return i6cVar;
            }
            String str2 = strArr[0];
            i6cVar.c = pgd.d(str2).getAbsolutePath();
            try {
                Uri parse = Uri.parse(str2);
                i6cVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            i6cVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            i6cVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            i6cVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && cm.T1(queryParameter3.charAt(6))) {
                                i6cVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && cm.T1(queryParameter3.charAt(13))) {
                                i6cVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && cm.T1(queryParameter3.charAt(20))) {
                                i6cVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            i6cVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        i6cVar.H = Utilities.z(queryParameter2).intValue();
                    }
                    if (i6cVar.H == 0) {
                        i6cVar.H = 50;
                    }
                }
            } catch (Throwable th2) {
                pj4.g(th2, true);
            }
            return i6cVar;
        } catch (Exception e10) {
            pj4.g(e10, true);
            return null;
        }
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
        sf7 sf7Var = g3;
        int i13 = la;
        B1(i13, sf7Var);
        sf7 sf7Var2 = h3;
        int i14 = Oc;
        B1(i14, sf7Var2);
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
            ujb[] ujbVarArr = o3;
            if (i32 >= ujbVarArr.length) {
                break;
            }
            B1(j9, ujbVarArr[i32]);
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
            if (!hwa.C0 || b) {
                return;
            }
            h();
        } else {
            h();
            g(b0);
        }
    }

    public static Paint j0(int i10) {
        Paint paint = xm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static boolean j1(h6c h6cVar) {
        i6c i6cVar = h6cVar.b;
        if (i6cVar == null) {
            return false;
        }
        if (i6cVar.k().equals("Blue") && h6cVar.a == 99) {
            return true;
        }
        if (h6cVar.b.k().equals("Day") && h6cVar.a == 9) {
            return true;
        }
        return (h6cVar.b.k().equals("Night") || h6cVar.b.k().equals("Dark Blue")) && h6cVar.a == 0;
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
                bi9 bi9Var = s1;
                bi9Var.d0 = true;
                int i12 = G7;
                bi9Var.M(v0(null, i12, true), "Arrow1");
                s1.M(v0(null, i12, true), "Arrow2");
                s1.M(v0(null, i11, true), "Box2");
                s1.M(v0(null, i11, true), "Box1");
                s1.j();
                A1 = false;
                s1.F(true);
                bi9 bi9Var2 = v1;
                bi9Var2.d0 = true;
                int i13 = Y8;
                bi9Var2.M(v0(null, i13, true), "Arrow");
                v1.M(v0(null, i13, true), "Line");
                v1.j();
                bi9 bi9Var3 = w1;
                bi9Var3.d0 = true;
                bi9Var3.M(v0(null, i13, true), "Arrow");
                w1.M(v0(null, i13, true), "Line");
                w1.j();
                bi9 bi9Var4 = x1;
                bi9Var4.d0 = true;
                int i14 = W8;
                bi9Var4.M(v0(null, i14, true), "Line 1");
                x1.M(v0(null, i14, true), "Line 2");
                x1.M(v0(null, i14, true), "Line 3");
                x1.M(v0(null, i13, true), "Cup Red");
                x1.M(v0(null, i13, true), "Box");
                x1.j();
                z1 = false;
                bi9 bi9Var5 = t1;
                bi9Var5.d0 = true;
                bi9Var5.M(v0(null, i14, true), "Arrow");
                t1.M(v0(null, i13, true), "Box2");
                t1.M(v0(null, i13, true), "Box1");
                t1.j();
                y1 = false;
                bi9 bi9Var6 = u1;
                bi9Var6.d0 = true;
                bi9Var6.M(v0(null, i13, true), "Arrow1");
                u1.M(v0(null, X8, true), "Arrow2");
                u1.M(v0(null, i13, true), "Box2");
                u1.M(v0(null, i13, true), "Box1");
                u1.j();
                int v02 = v0(null, A6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                p3 = new PorterDuffColorFilter(v02, mode);
                q3 = new PorterDuffColorFilter(v0(null, Qc, false), mode);
                q09.d().b();
                return;
            }
            B1(i11, drawableArr[i10]);
            i10++;
        }
    }

    public static Bitmap k0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tt5 c10 = tt5.c(str);
        jgd d10 = xgd.d(str);
        if (d10 == null && document != null) {
            kj4.H(ztc.w0);
            File L10 = kj4.L(document, null, true, true);
            if (L10.exists()) {
                d10 = xgd.e(c10, new xpb(L10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = ztc.w0;
        t5c t5cVar = new t5c(z10, str, (byte) 0);
        ju3 ju3Var = vgd.e;
        cm.f3(new xac(i10, (Object) str, (Object) t5cVar, (byte) 10));
        return null;
    }

    public static void k1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (zArr[i10]) {
            return;
        }
        if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && ztc.h(i10).o()) {
            zArr[i10] = true;
            TL_account.getThemes getthemes = new TL_account.getThemes();
            getthemes.format = "android";
            if (!l47.d0(i10).E0.isEmpty()) {
                getthemes.hash = E[i10];
            }
            if (g31.a) {
                Log.i("theme", "loading remote themes, hash " + getthemes.hash);
            }
            ConnectionsManager.getInstance(i10).sendRequest(getthemes, new by0(i10, (byte) 6));
        }
    }

    public static void l(boolean z10) {
        i6c i6cVar;
        if (M == null) {
            if (z10) {
                i6c i6cVar2 = I;
                i6c i6cVar3 = J;
                if (i6cVar2 != i6cVar3) {
                    if (i6cVar2 == null || !(i6cVar3 == null || i6cVar2.o() == J.o())) {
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
            i6c i6cVar4 = K;
            if (i6cVar4 != null && i6cVar4.o() && o != 0 && (i6cVar = L) != null) {
                i6cVar4 = i6cVar;
            }
            i6c i6cVar5 = I;
            if (i6cVar5 != i6cVar4) {
                if (i6cVar5 == null || !(i6cVar4 == null || i6cVar5.o() == i6cVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    J1(i6cVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static ColorFilter l0(f6c f6cVar) {
        return f6cVar != null ? f6cVar.b() : p3;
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
            Point point = cm.q;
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
                pj4.g(th2, true);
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
        paint.setShadowLayer(cm.O(1.0f), 0.0f, cm.O(0.33f), a);
    }

    public static i60 m0(ug7 ug7Var) {
        HashMap hashMap = Y4;
        if (hashMap == null || ug7Var == null) {
            return null;
        }
        return (i60) hashMap.get(ug7Var);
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
        i6c i6cVar = I;
        boolean z12 = i6cVar.W && i6cVar.c0 == n;
        h6c i10 = i6cVar.i(false);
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
        i6c i6cVar2 = I;
        e6c e6cVar = i6cVar2.m0;
        if (e6cVar != null) {
            f11 = e6cVar.k;
        } else {
            if (i10 == null) {
                f10 = i6cVar2.H;
                int i11 = (int) f10;
                if (!z10) {
                    iu3 iu3Var = Utilities.i;
                    n37 n37Var = new n37(e6cVar, str, i11, z11, document, z12);
                    d = n37Var;
                    iu3Var.b(n37Var);
                    return;
                }
                Drawable n12 = n1(e6cVar, str, i11, z11, document, z12);
                L();
                if (!b) {
                    i(n12);
                    g(n12);
                }
                v18.e().k(v18.E4, new Object[0]);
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
                oaa oaaVar = d1;
                int i23 = d9;
                B1(i23, oaaVar);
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

    public static File n0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            pj4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                try {
                    Typeface typeface = cm.a;
                    cm.D(open2, new FileOutputStream(file));
                    open2.close();
                } finally {
                }
            } catch (Exception e11) {
                pj4.g(e11, true);
            }
        }
        return file;
    }

    public static Drawable n1(e6c e6cVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        pp2 E10 = E(I, e6cVar, dm, str, e0, d0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) E10.d;
        f0 = bool != null ? bool.booleanValue() : f0;
        Boolean bool2 = (Boolean) E10.e;
        g0 = bool2 != null ? bool2.booleanValue() : g0;
        Boolean bool3 = (Boolean) E10.f;
        V = bool3 != null ? bool3.booleanValue() : V;
        Drawable drawable = (Drawable) E10.b;
        b0 = drawable != null ? drawable : b0;
        int[] q10 = cm.q(drawable);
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
        i6c i6cVar;
        i6c i6cVar2 = M;
        if (i6cVar2 == null) {
            return;
        }
        O = false;
        if (R && (i6cVar = J) != null) {
            q(i6cVar, true, true);
        } else if (!P) {
            q(i6cVar2, true, false);
        }
        P = false;
        M = null;
        B(false);
    }

    public static String o0(TLRPC.ThemeSettings themeSettings) {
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

    public static Drawable p0() {
        Drawable q02 = q0();
        if (q02 != null || d == null) {
            return q02;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Utilities.i.b(new zs3(countDownLatch, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Exception e10) {
            pj4.g(e10, true);
        }
        return q0();
    }

    public static int p1(float f10, int i10) {
        return f10 == 1.0f ? i10 : lq2.o(i10, dff.b((int) (Color.alpha(i10) * f10), 0, v18.d4));
    }

    public static void q(i6c i6cVar, boolean z10, boolean z11) {
        SparseIntArray R02;
        String[] split;
        if (i6cVar != null) {
            om++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (i6cVar.b == null && i6cVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = ep7.e1().edit();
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
                        SharedPreferences.Editor edit2 = ep7.e1().edit();
                        edit2.putString("theme", i6cVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = i6cVar.d;
                    if (str != null) {
                        R02 = R0(null, str, null);
                        cm = R02;
                    } else {
                        R02 = R0(new File(i6cVar.b), null, strArr);
                        cm = R02;
                    }
                    d0 = R02.get(a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (i6cVar.c != null) {
                                new File(i6cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        i6cVar.c = null;
                        e0 = null;
                    } else {
                        String str2 = strArr[0];
                        e0 = str2;
                        String absolutePath = pgd.d(str2).getAbsolutePath();
                        try {
                            String str3 = i6cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(i6cVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        i6cVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(e0);
                            i6cVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i10 = 0; i10 < split.length; i10++) {
                                    if ("blur".equals(split[i10])) {
                                        i6cVar.h = true;
                                    } else if ("motion".equals(split[i10])) {
                                        i6cVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            i6cVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    i6cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && cm.T1(queryParameter2.charAt(6))) {
                                        i6cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && cm.T1(queryParameter2.charAt(13))) {
                                        i6cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && cm.T1(queryParameter2.charAt(20))) {
                                        i6cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    i6cVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            pj4.g(th2, true);
                        }
                    }
                }
                if (!z11 && M == null) {
                    K = i6cVar;
                    if (I == J) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        cm.g3(new us6((byte) 4), 2100L);
                    }
                }
                I = i6cVar;
                r1(false, false);
            } catch (Exception e10) {
                pj4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                ep7.s1(i6cVar.I).J4(i6cVar, i6cVar.i(false), z11, false);
            }
        }
    }

    public static Drawable q0() {
        Drawable drawable = c0;
        return drawable != null ? drawable : b0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int q1() {
        w5c w5cVar;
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
            if (!g && sensor != null && (w5cVar = qm) != null) {
                e.registerListener(w5cVar, sensor, 500000);
                g = true;
                if (g31.a) {
                    pj4.b("light sensor registered");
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

    public static i6c r(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                v18.e().k(v18.z4, new Object[0]);
                i6c i6cVar = new i6c();
                i6cVar.a = str;
                i6cVar.J = tL_theme;
                i6cVar.b = file.getAbsolutePath();
                i6cVar.I = ztc.w0;
                M = A0();
                O = true;
                P = false;
                q(i6cVar, false, false);
                return i6cVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!cm.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            i6c i6cVar2 = (i6c) hashMap.get(str2);
            if (i6cVar2 == null) {
                i6cVar2 = new i6c();
                i6cVar2.a = str;
                i6cVar2.I = ztc.w0;
                ArrayList arrayList = F;
                arrayList.add(i6cVar2);
                G.add(i6cVar2);
                Collections.sort(arrayList, new lfa((byte) 14));
            } else {
                hashMap.remove(str2);
            }
            i6cVar2.J = tL_theme;
            i6cVar2.b = file2.getAbsolutePath();
            hashMap.put(i6cVar2.k(), i6cVar2);
            w1(true, false);
            q(i6cVar2, true, false);
            return i6cVar2;
        } catch (Exception e10) {
            pj4.g(e10, true);
            return null;
        }
    }

    public static int r0(f6c f6cVar) {
        boolean z10 = f6cVar instanceof e79;
        int i10 = X5;
        if (!z10) {
            return u0(i10, f6cVar);
        }
        ProfileActivity profileActivity = ((e79) f6cVar).a;
        int u02 = u0(i10, profileActivity.D0);
        float f10 = profileActivity.N5;
        return f10 <= 0.0f ? u02 : lq2.f(f10, u02, 318767103);
    }

    public static void r1(boolean z10, boolean z11) {
        SparseIntArray clone = cm.clone();
        h6c i10 = I.i(false);
        boolean d10 = i10 != null ? i10.d(cm, clone) : true;
        f(cm, clone, I.o());
        e(cm, clone, I.o());
        fm = d10;
        dm = clone;
        if (!z11) {
            s1(!(LaunchActivity.Q() instanceof zw1));
        }
        k();
        n();
        p();
        j(false, z10);
        cm.f3(new mr3((byte) 5, !O));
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

    public static ujb s0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        ujb[] ujbVarArr = o3;
        ujb ujbVar = ujbVarArr[i10];
        if (ujbVar != null) {
            return ujbVar;
        }
        if (i10 == 0) {
            ujbVarArr[0] = new xqc(true);
        } else if (i10 == 1) {
            ujbVarArr[1] = new uk2(true);
        } else if (i10 == 2) {
            ujbVarArr[2] = new bpa(true);
        } else if (i10 == 3) {
            ujbVarArr[3] = new dw8(null, true);
        } else if (i10 == 4) {
            ujbVarArr[4] = new b3a(true);
        } else if (i10 == 5) {
            ujbVarArr[5] = new uk2();
        }
        ujb ujbVar2 = ujbVarArr[i10];
        ujbVar2.d();
        ujbVar2.b(v0(null, j9, false));
        return ujbVar2;
    }

    public static void s1(boolean z10) {
        Drawable drawable = b0;
        if (drawable instanceof rt7) {
            S = ((rt7) drawable).g;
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
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        return N02[1] > 0.02f ? b(i11, i10) : i11;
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
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        return (!z11 || N02[1] <= 0.02f) ? i11 : b(i11, i10);
    }

    public static int u0(int i10, f6c f6cVar) {
        Integer x02;
        return f6cVar != null ? (!f6cVar.e() || (x02 = x0(i10, f6cVar)) == null) ? f6cVar.i(i10) : x02.intValue() : v0(null, i10, false);
    }

    public static void u1() {
        SharedPreferences.Editor edit = ep7.e1().edit();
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
        i6c i6cVar = J;
        if (i6cVar != null) {
            edit.putString("nighttheme", i6cVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int v(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return p1(0.07f, -1);
        }
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        if (z10) {
            N02[2] = Math.min(1.0f, N02[2] + 0.07f);
            if (z11) {
                N02[1] = Math.min(1.0f, N02[1] + 0.02f);
            }
        } else {
            N02[2] = Math.max(0.0f, N02[2] - (z11 ? 0.06f : 0.03f));
            if (z11) {
                float f10 = N02[1];
                if (f10 > 0.02f) {
                    N02[1] = Math.min(1.0f, f10 + 0.02f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static int v0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer x02;
        return (!hwa.C0 || (x02 = x0(i10, null)) == null) ? (z10 || (sparseIntArray = em) == null || (indexOfKey = sparseIntArray.indexOfKey(i10)) < 0) ? w0(dm, i10, zArr) : em.valueAt(indexOfKey) : x02.intValue();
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
    
        pj4.g(r0, r4);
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
    
        pj4.g(r0, true);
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
    
        pj4.g(r0, r4);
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
    public static void v1(i6c i6cVar, boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        int i12;
        int i13;
        e6c e6cVar = i6cVar.m0;
        String Z02 = e6cVar != null ? Z0(e6cVar) : e0;
        Drawable drawable = z11 ? b0 : c0;
        if (z11 && drawable != null) {
            c0 = b0;
        }
        h6c i14 = I.i(false);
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
                    if ((!(drawable instanceof BitmapDrawable) && Z02 == null) || (i18 != i19 && i17 != i19 && i16 != i19 && i15 != i19)) {
                        sb2.append(gnf.c(i19));
                        sb2.append("=");
                        sb2.append(i20);
                        sb2.append("\n");
                    }
                    i19++;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(i6cVar.b);
            if (sb2.length() == 0 && !(drawable instanceof BitmapDrawable) && TextUtils.isEmpty(Z02)) {
                sb2.append(' ');
            }
            fileOutputStream.write(cm.j1(sb2.toString()));
            if (TextUtils.isEmpty(Z02)) {
                fileOutputStream.write(cm.j1("WLS=" + Z02 + "\n"));
                if (z11 && (drawable instanceof BitmapDrawable)) {
                    pgd.c(((BitmapDrawable) drawable).getBitmap(), Bitmap.CompressFormat.JPEG, pgd.d(Z02));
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
                if (hashMap.get(i6cVar.k()) == null) {
                    ArrayList arrayList = F;
                    arrayList.add(i6cVar);
                    hashMap.put(i6cVar.k(), i6cVar);
                    G.add(i6cVar);
                    w1(true, false);
                    Collections.sort(arrayList, new lfa((byte) 14));
                }
                I = i6cVar;
                if (i6cVar != J) {
                    K = i6cVar;
                }
                if (z13) {
                    cm.clear();
                    r1(false, false);
                }
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putString("theme", K.k());
                edit.apply();
            }
            fileOutputStream.close();
            if (z10) {
                ep7.s1(i6cVar.I).K4(i6cVar, i6cVar.i(false));
                return;
            }
            return;
        }
        for (int i21 = 0; i21 < sparseIntArray.size(); i21++) {
            int keyAt = sparseIntArray.keyAt(i21);
            int valueAt = sparseIntArray.valueAt(i21);
            if ((!(drawable instanceof BitmapDrawable) && Z02 == null) || (i18 != keyAt && i17 != keyAt && i16 != keyAt && i15 != keyAt)) {
                sb2.append(gnf.c(keyAt));
                sb2.append("=");
                sb2.append(valueAt);
                sb2.append("\n");
            }
        }
        FileOutputStream fileOutputStream2 = new FileOutputStream(i6cVar.b);
        if (sb2.length() == 0) {
            sb2.append(' ');
        }
        fileOutputStream2.write(cm.j1(sb2.toString()));
        if (TextUtils.isEmpty(Z02)) {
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
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        if (z10) {
            N02[2] = Math.min(1.0f, N02[2] + 0.14f);
            if (z11) {
                N02[1] = Math.min(1.0f, N02[1] + 0.03f);
            }
        } else {
            N02[2] = Math.max(0.0f, N02[2] - (z11 ? 0.14f : 0.12f));
            if (z11) {
                float f10 = N02[1];
                if (f10 > 0.02f) {
                    N02[1] = Math.min(1.0f, f10 + 0.04f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), N02);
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
        i6c i6cVar = I;
        i6c i6cVar2 = L;
        int i11 = Xc;
        int i12 = Wc;
        if (i6cVar == i6cVar2) {
            int i13 = kb;
            byte b10 = n;
            if (i10 < i13 || i10 >= rb) {
                if (i10 < sb || i10 >= Ec) {
                    if (ye != i10 && ze != i10 && Ae != i10 && Be != i10 && i6cVar.W) {
                        if (i6cVar.c0 != b10) {
                            h6c h6cVar = (h6c) i6cVar.e0.get(b10);
                            h6c h6cVar2 = (h6c) i6cVar.e0.get(i6cVar.c0);
                            if (h6cVar2 != null) {
                                if (h6cVar != null) {
                                }
                            }
                        }
                        return i10 == i12 ? W : i10 == i11 ? Y : C0(i10);
                    }
                } else if (i6cVar.W) {
                    if (i6cVar.c0 != b10) {
                        h6c h6cVar3 = (h6c) i6cVar.e0.get(b10);
                        h6c h6cVar4 = (h6c) i6cVar.e0.get(i6cVar.c0);
                        if (h6cVar3 != null) {
                            if (h6cVar4 != null) {
                                if (h6cVar3.d == h6cVar4.d) {
                                    if (h6cVar3.e == h6cVar4.e) {
                                        if (h6cVar3.f == h6cVar4.f) {
                                            if (h6cVar3.g == h6cVar4.g) {
                                                if (h6cVar3.h == h6cVar4.h) {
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
            } else if (i6cVar.W) {
                if (i6cVar.c0 != b10) {
                    h6c h6cVar5 = (h6c) i6cVar.e0.get(b10);
                    h6c h6cVar6 = (h6c) i6cVar.e0.get(i6cVar.c0);
                    if (h6cVar5 != null) {
                        if (h6cVar6 != null) {
                            if (h6cVar5.e == h6cVar6.e) {
                                if (h6cVar5.f == h6cVar6.f) {
                                    if (h6cVar5.g == h6cVar6.g) {
                                        if (h6cVar5.h == h6cVar6.h) {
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
        return i10 == i12 ? W : i10 == i11 ? Y : C0(i10);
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
                i6c i6cVar = (i6c) arrayList2.get(i11);
                i6cVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", i6cVar.a);
                    jSONObject.put("path", i6cVar.b);
                    jSONObject.put("account", i6cVar.I);
                    TLRPC.TL_theme tL_theme = i6cVar.J;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        i6cVar.J.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", i6cVar.K);
                } catch (Exception e10) {
                    pj4.g(e10, true);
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
                i6c i6cVar2 = (i6c) H.get(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "Night" : "Day" : "Arctic Blue" : "Dark Blue" : "Blue");
                if (i6cVar2 == null || (arrayList = i6cVar2.f0) == null || arrayList.isEmpty()) {
                    z12 = z11;
                } else {
                    z12 = z11;
                    x1(i6cVar2, true, false, false, false, z12);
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
                cm.r(m);
            }
            if (j) {
                j = false;
                cm.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(qm, f);
                g = false;
                if (g31.a) {
                    pj4.b("light sensor unregistered");
                }
            }
        }
    }

    public static Integer x0(int i10, f6c f6cVar) {
        int i11;
        if (!g1(f6cVar) || i10 < 0 || i10 >= (i11 = Z4)) {
            return null;
        }
        if (um == null) {
            um = new int[i11];
            o1(2, Ga, dc, Yb, Cb, Db);
            o1(3, La, Yd, Zd, id, jd);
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
        int i15 = oa;
        return i14 != 2 ? i14 != 3 ? Integer.valueOf(u0(i13, f6cVar)) : Integer.valueOf(lq2.k(u0(i13, f6cVar), u0(i15, f6cVar))) : Integer.valueOf(lq2.k(u0(i13, f6cVar), lq2.k(u0(Fa, f6cVar), u0(i15, f6cVar))));
    }

    public static void x1(i6c i6cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = i6cVar.f0.size();
                int max = Math.max(0, size - i6cVar.a0);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    h6c h6cVar = (h6c) i6cVar.f0.get(i10);
                    int i11 = h6cVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(h6cVar.c);
                        serializedData.writeInt32(h6cVar.d);
                        serializedData.writeInt32(h6cVar.e);
                        serializedData.writeInt32(h6cVar.f);
                        serializedData.writeInt32(h6cVar.g);
                        serializedData.writeInt32(h6cVar.h);
                        serializedData.writeBool(h6cVar.i);
                        serializedData.writeInt64(h6cVar.j);
                        serializedData.writeInt64(h6cVar.k);
                        serializedData.writeInt64(h6cVar.l);
                        serializedData.writeInt64(h6cVar.m);
                        serializedData.writeInt32(h6cVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(h6cVar.p);
                        serializedData.writeBool(h6cVar.q);
                        serializedData.writeString(h6cVar.o);
                        serializedData.writeBool(h6cVar.r != null);
                        if (h6cVar.r != null) {
                            serializedData.writeInt32(h6cVar.t);
                            h6cVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + i6cVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    v18.e().k(v18.v4, new Object[0]);
                }
                if (z13) {
                    ep7.s1(ztc.w0).K4(i6cVar, i6cVar.i(false));
                }
            }
            edit.putInt("accent_current_" + i6cVar.d, i6cVar.c0);
            edit.commit();
        } else {
            if (i6cVar.d0 != -1) {
                if (z11) {
                    h6c h6cVar2 = (h6c) i6cVar.e0.get(i6cVar.c0);
                    i6cVar.e0.remove(h6cVar2.a);
                    i6cVar.f0.remove(h6cVar2);
                    TLRPC.TL_theme tL_theme = h6cVar2.r;
                    if (tL_theme != null) {
                        i6cVar.g0.remove(tL_theme.id);
                    }
                }
                i6cVar.c0 = i6cVar.d0;
                h6c i12 = i6cVar.i(false);
                if (i12 != null) {
                    i6cVar.m0 = i12.y;
                } else {
                    i6cVar.m0 = null;
                }
            }
            if (I == i6cVar) {
                r1(false, false);
            }
        }
        i6cVar.d0 = -1;
    }

    public static int y(i6c i6cVar, int i10, int i11) {
        int i12;
        if (i10 == 0 || (i12 = i6cVar.b0) == 0 || i10 == i12 || (i6cVar.W && i6cVar.c0 == n)) {
            return i11;
        }
        float[] N02 = N0(3);
        float[] N03 = N0(4);
        Color.colorToHSV(i6cVar.b0, N02);
        Color.colorToHSV(i10, N03);
        return A(N02, N03, i11, i6cVar.o(), i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r2 <= 31) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        j6c.q1 = org.telegram.messenger.a.b.getResources().getDrawable(org.telegram.messenger.beta.R.drawable.newyear);
        j6c.B1 = -cm.M(3.0f);
        j6c.C1 = -cm.M(-7.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r2 == 1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable y0() {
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
                    boolean z10 = g31.a;
                    if (i11 >= 31) {
                    }
                }
                if (i10 == 0) {
                }
            }
        }
        return q1;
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
        int i18 = v18.w4;
        if (i10 == i12) {
            v18.e().k(i18, new Object[0]);
        } else {
            if (i10 != i13 || Build.VERSION.SDK_INT < 26) {
                return;
            }
            v18.e().k(i18, new Object[0]);
        }
    }

    public static int z(boolean z10, int i10, int i11, int i12, int i13) {
        float[] N02 = N0(3);
        float[] N03 = N0(4);
        Color.colorToHSV(i10, N02);
        Color.colorToHSV(i11, N03);
        return A(N02, N03, i12, z10, i13);
    }

    public static String z0() {
        i6c i6cVar = J;
        if (i6cVar == null) {
            return "";
        }
        String l10 = i6cVar.l();
        return l10.toLowerCase().endsWith(".attheme") ? l10.substring(0, l10.lastIndexOf(46)) : l10;
    }

    public static void z1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof pq2) {
            Drawable drawable2 = z10 ? ((pq2) drawable).b : ((pq2) drawable).a;
            if (drawable2 instanceof ColorDrawable) {
                ((ColorDrawable) drawable2).setColor(i10);
            } else {
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
        }
    }
}
