// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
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
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class jwb {
    public static int A;
    public static TextPaint[] A0;
    public static boolean A1;
    public static TextPaint A2;
    public static Drawable A3;
    public static Drawable A4;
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
    public static int[] Am;
    public static int B;
    public static TextPaint[] B0;
    public static boolean B1;
    public static TextPaint B2;
    public static Drawable B3;
    public static Drawable B4;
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
    public static final HashSet Bm;
    public static TextPaint C0;
    public static boolean C1;
    public static TextPaint C2;
    public static Drawable C3;
    public static Drawable C4;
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
    public static int Cm;
    public static TextPaint D0;
    public static int D1;
    public static TextPaint D2;
    public static Drawable D3;
    public static Drawable D4;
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
    public static final Paint Dm;
    public static TextPaint[] E0;
    public static int E1;
    public static TextPaint E2;
    public static tn7 E3;
    public static Drawable E4;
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
    public static final Paint Em;
    public static final ArrayList F;
    public static TextPaint F0;
    public static long F1;
    public static TextPaint F2;
    public static Drawable F3;
    public static Drawable F4;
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
    public static final Paint Fm;
    public static final ArrayList G;
    public static TextPaint[] G0;
    public static boolean G1;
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
    public static final Paint Gm;
    public static final HashMap H;
    public static TextPaint H0;
    public static z99 H1;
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
    public static final Paint Hm;
    public static iwb I;
    public static TextPaint I0;
    public static z99 I1;
    public static TextPaint I2;
    public static Drawable I3;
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
    public static iwb J;
    public static TextPaint J0;
    public static z99 J1;
    public static TextPaint J2;
    public static Drawable J3;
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
    public static iwb K;
    public static TextPaint K0;
    public static z99 K1;
    public static TextPaint K2;
    public static Drawable K3;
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
    public static final iwb L;
    public static TextPaint L0;
    public static z99 L1;
    public static TextPaint L2;
    public static Drawable L3;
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
    public static iwb M;
    public static TextPaint M0;
    public static z99 M1;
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
    public static z99 N1;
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
    public static z99 O1;
    public static TextPaint O2;
    public static Drawable O3;
    public static Drawable O4;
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
    public static TextPaint P0;
    public static TextPaint P1;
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
    public static TextPaint Q0;
    public static Drawable Q1;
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
    public static Drawable R1;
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
    public static Drawable U0;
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
    public static final int Vl;
    public static int W;
    public static tn7 W0;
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
    public static final int Wl;
    public static Bitmap X;
    public static Drawable X0;
    public static Paint X1;
    public static TextPaint X2;
    public static Drawable X3;
    public static Drawable X4;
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
    public static final int Xl;
    public static BitmapShader Y;
    public static Drawable Y0;
    public static Paint Y1;
    public static TextPaint Y2;
    public static Drawable Y3;
    public static Drawable Y4;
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
    public static final int Yl;
    public static Matrix Z;
    public static Drawable Z0;
    public static Paint Z1;
    public static TextPaint Z2;
    public static Drawable Z3;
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
    public static final int Zl;
    public static int a0;
    public static Drawable a1;
    public static Paint a2;
    public static TextPaint a3;
    public static Drawable a4;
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
    public static final int am;
    public static boolean b;
    public static int b0;
    public static Drawable b1;
    public static Paint b2;
    public static TextPaint b3;
    public static Drawable b4;
    public static Drawable b5;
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
    public static final HashMap bm;
    public static int c0;
    public static Drawable c1;
    public static Paint c2;
    public static TextPaint c3;
    public static Drawable c4;
    public static Drawable c5;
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
    public static final HashMap cm;
    public static tw6 d;
    public static Drawable d0;
    public static Drawable d1;
    public static Paint d2;
    public static TextPaint d3;
    public static Drawable d4;
    public static w50 d5;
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
    public static final HashMap dm;
    public static SensorManager e;
    public static Drawable e0;
    public static Drawable e1;
    public static Paint e2;
    public static TextPaint e3;
    public static Drawable e4;
    public static HashMap e5;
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
    public static final HashMap em;
    public static Sensor f;
    public static int f0;
    public static m1a f1;
    public static Paint f2;
    public static TextPaint f3;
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
    public static final int[] fm;
    public static boolean g;
    public static String g0;
    public static m1a g1;
    public static Paint g2;
    public static TextPaint g3;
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
    public static final SparseIntArray gm;
    public static boolean h0;
    public static m1a h1;
    public static Paint h2;
    public static Drawable h3;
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
    public static final HashSet hm;
    public static long i;
    public static boolean i0;
    public static Drawable i1;
    public static Paint i2;
    public static Drawable i3;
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
    public static SparseIntArray im;
    public static boolean j;
    public static Paint j0;
    public static Drawable j1;
    public static Paint j2;
    public static Drawable j3;
    public static Drawable j4;
    public static final int j5;
    public static final int j6;
    public static final int j7;
    public static final int j8;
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
    public static SparseIntArray jm;
    public static boolean k;
    public static Paint k0;
    public static Drawable k1;
    public static Paint k2;
    public static ax9 k3;
    public static Drawable k4;
    public static final int k5;
    public static final int k6;
    public static final int k7;
    public static final int k8;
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
    public static final int kk;
    public static final int kl;
    public static SparseIntArray km;
    public static Paint l0;
    public static Drawable l1;
    public static Paint l2;
    public static Drawable l3;
    public static Drawable l4;
    public static final int l5;
    public static final int l6;
    public static final int l7;
    public static final int l8;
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
    public static boolean lm;
    public static Paint m0;
    public static Drawable m1;
    public static Paint m2;
    public static b97 m3;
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
    public static final ThreadLocal mm;
    public static Paint n0;
    public static Drawable n1;
    public static Paint n2;
    public static b97 n3;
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
    public static final ThreadLocal nm;
    public static int o;
    public static Paint o0;
    public static Drawable o1;
    public static TextPaint o2;
    public static b97 o3;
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
    public static final ThreadLocal om;
    public static boolean p;
    public static Paint p0;
    public static Drawable p1;
    public static TextPaint p2;
    public static b97 p3;
    public static Drawable p4;
    public static final int p5;
    public static final int p6;
    public static final int p7;
    public static final int[] p8;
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
    public static final ThreadLocal pm;
    public static float q;
    public static Drawable q1;
    public static TextPaint q2;
    public static b97 q3;
    public static Drawable q4;
    public static final int q5;
    public static final int q6;
    public static final int q7;
    public static final int[] q8;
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
    public static final int[] qk;
    public static final int ql;
    public static final ThreadLocal qm;
    public static int r;
    public static Drawable r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static b97 r3;
    public static Drawable r4;
    public static final int r5;
    public static final int r6;
    public static final int r7;
    public static final int[] r8;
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
    public static q rm;
    public static int s;
    public static Paint s0;
    public static Drawable s1;
    public static TextPaint s2;
    public static b97 s3;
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
    public static op9 sm;
    public static int t;
    public static Paint t0;
    public static Drawable t1;
    public static TextPaint t2;
    public static b97 t3;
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
    public static Method tm;
    public static int u;
    public static Paint u0;
    public static z99 u1;
    public static TextPaint u2;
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
    public static int um;
    public static int v;
    public static Paint v0;
    public static z99 v1;
    public static TextPaint v2;
    public static PorterDuffColorFilter v3;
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
    public static float[] vm;
    public static String w;
    public static Paint w0;
    public static z99 w1;
    public static TextPaint w2;
    public static PorterDuffColorFilter w3;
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
    public static final int[] wl;
    public static final vvb wm;
    public static double x;
    public static Paint x0;
    public static z99 x1;
    public static TextPaint x2;
    public static a98 x3;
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
    public static final int[] xm;
    public static double y;
    public static Paint y0;
    public static z99 y1;
    public static TextPaint[] y2;
    public static Drawable y3;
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
    public static WeakReference ym;
    public static Paint z0;
    public static z99 z1;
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
    public static Bitmap zm;
    public static final int a = vo2.o(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final ow l = new ow(11);
    public static final ow m = new ow(12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final Drawable[] q0 = new Drawable[25];
    public static final jab[] u3 = new jab[6];
    public static final Drawable[] G4 = new Drawable[2];
    public static final Drawable[] H4 = new Drawable[2];
    public static final Drawable[] I4 = new Drawable[2];
    public static final Drawable[] J4 = new Drawable[2];
    public static final Drawable[] K4 = new Drawable[2];
    public static final Drawable[] L4 = new Drawable[2];
    public static final Drawable[] M4 = new Drawable[2];
    public static final Drawable[] N4 = new Drawable[2];
    public static final Drawable[] S4 = new Drawable[2];
    public static final Drawable[] T4 = new Drawable[2];
    public static final Drawable[][] U4 = (Drawable[][]) Array.newInstance((Class<?>) Drawable.class, 5, 2);
    public static Path[] Z4 = new Path[2];
    public static Path[] a5 = new Path[3];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x26ad  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x26ba A[Catch: Exception -> 0x28da, TryCatch #3 {Exception -> 0x28da, blocks: (B:55:0x234a, B:57:0x2364, B:58:0x23a1, B:60:0x23af, B:61:0x23d6, B:63:0x23da, B:65:0x23e2, B:66:0x23f4, B:67:0x23fe, B:69:0x2404, B:71:0x240e, B:73:0x2412, B:75:0x2440, B:76:0x2444, B:90:0x268b, B:92:0x2691, B:93:0x269a, B:95:0x269e, B:97:0x26a6, B:99:0x26aa, B:100:0x26ae, B:102:0x26b0, B:104:0x26ba, B:78:0x257a, B:81:0x259c, B:82:0x25a9, B:84:0x25b5, B:88:0x25c1, B:89:0x266d, B:86:0x25c8, B:109:0x25cb, B:169:0x2571, B:170:0x2579, B:177:0x26d5, B:178:0x26db, B:181:0x26e4, B:183:0x273b, B:184:0x2749, B:186:0x2757, B:187:0x2765, B:220:0x275e, B:221:0x2742, B:222:0x23bd, B:224:0x23c5, B:226:0x23cc, B:228:0x23d4, B:229:0x2371, B:231:0x2379, B:233:0x237f, B:235:0x2387, B:237:0x238f, B:114:0x2455, B:162:0x2562, B:163:0x2567, B:118:0x246a, B:120:0x247f, B:121:0x2485, B:123:0x2497, B:126:0x24a7, B:129:0x24b4, B:132:0x24cb, B:135:0x24dc, B:137:0x24eb, B:140:0x24f4, B:142:0x2507, B:144:0x2510, B:146:0x2517, B:147:0x2527, B:149:0x252b, B:150:0x252f, B:152:0x253a, B:153:0x2548, B:157:0x24d2, B:158:0x24be), top: B:54:0x234a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x26c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x252b A[Catch: all -> 0x2561, TryCatch #2 {all -> 0x2561, blocks: (B:118:0x246a, B:120:0x247f, B:121:0x2485, B:123:0x2497, B:126:0x24a7, B:129:0x24b4, B:132:0x24cb, B:135:0x24dc, B:137:0x24eb, B:140:0x24f4, B:142:0x2507, B:144:0x2510, B:146:0x2517, B:147:0x2527, B:149:0x252b, B:150:0x252f, B:152:0x253a, B:153:0x2548, B:157:0x24d2, B:158:0x24be), top: B:117:0x246a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x253a A[Catch: all -> 0x2561, TryCatch #2 {all -> 0x2561, blocks: (B:118:0x246a, B:120:0x247f, B:121:0x2485, B:123:0x2497, B:126:0x24a7, B:129:0x24b4, B:132:0x24cb, B:135:0x24dc, B:137:0x24eb, B:140:0x24f4, B:142:0x2507, B:144:0x2510, B:146:0x2517, B:147:0x2527, B:149:0x252b, B:150:0x252f, B:152:0x253a, B:153:0x2548, B:157:0x24d2, B:158:0x24be), top: B:117:0x246a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x2545  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x2691 A[Catch: Exception -> 0x28da, TryCatch #3 {Exception -> 0x28da, blocks: (B:55:0x234a, B:57:0x2364, B:58:0x23a1, B:60:0x23af, B:61:0x23d6, B:63:0x23da, B:65:0x23e2, B:66:0x23f4, B:67:0x23fe, B:69:0x2404, B:71:0x240e, B:73:0x2412, B:75:0x2440, B:76:0x2444, B:90:0x268b, B:92:0x2691, B:93:0x269a, B:95:0x269e, B:97:0x26a6, B:99:0x26aa, B:100:0x26ae, B:102:0x26b0, B:104:0x26ba, B:78:0x257a, B:81:0x259c, B:82:0x25a9, B:84:0x25b5, B:88:0x25c1, B:89:0x266d, B:86:0x25c8, B:109:0x25cb, B:169:0x2571, B:170:0x2579, B:177:0x26d5, B:178:0x26db, B:181:0x26e4, B:183:0x273b, B:184:0x2749, B:186:0x2757, B:187:0x2765, B:220:0x275e, B:221:0x2742, B:222:0x23bd, B:224:0x23c5, B:226:0x23cc, B:228:0x23d4, B:229:0x2371, B:231:0x2379, B:233:0x237f, B:235:0x2387, B:237:0x238f, B:114:0x2455, B:162:0x2562, B:163:0x2567, B:118:0x246a, B:120:0x247f, B:121:0x2485, B:123:0x2497, B:126:0x24a7, B:129:0x24b4, B:132:0x24cb, B:135:0x24dc, B:137:0x24eb, B:140:0x24f4, B:142:0x2507, B:144:0x2510, B:146:0x2517, B:147:0x2527, B:149:0x252b, B:150:0x252f, B:152:0x253a, B:153:0x2548, B:157:0x24d2, B:158:0x24be), top: B:54:0x234a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x26aa A[Catch: Exception -> 0x28da, TryCatch #3 {Exception -> 0x28da, blocks: (B:55:0x234a, B:57:0x2364, B:58:0x23a1, B:60:0x23af, B:61:0x23d6, B:63:0x23da, B:65:0x23e2, B:66:0x23f4, B:67:0x23fe, B:69:0x2404, B:71:0x240e, B:73:0x2412, B:75:0x2440, B:76:0x2444, B:90:0x268b, B:92:0x2691, B:93:0x269a, B:95:0x269e, B:97:0x26a6, B:99:0x26aa, B:100:0x26ae, B:102:0x26b0, B:104:0x26ba, B:78:0x257a, B:81:0x259c, B:82:0x25a9, B:84:0x25b5, B:88:0x25c1, B:89:0x266d, B:86:0x25c8, B:109:0x25cb, B:169:0x2571, B:170:0x2579, B:177:0x26d5, B:178:0x26db, B:181:0x26e4, B:183:0x273b, B:184:0x2749, B:186:0x2757, B:187:0x2765, B:220:0x275e, B:221:0x2742, B:222:0x23bd, B:224:0x23c5, B:226:0x23cc, B:228:0x23d4, B:229:0x2371, B:231:0x2379, B:233:0x237f, B:235:0x2387, B:237:0x238f, B:114:0x2455, B:162:0x2562, B:163:0x2567, B:118:0x246a, B:120:0x247f, B:121:0x2485, B:123:0x2497, B:126:0x24a7, B:129:0x24b4, B:132:0x24cb, B:135:0x24dc, B:137:0x24eb, B:140:0x24f4, B:142:0x2507, B:144:0x2510, B:146:0x2517, B:147:0x2527, B:149:0x252b, B:150:0x252f, B:152:0x253a, B:153:0x2548, B:157:0x24d2, B:158:0x24be), top: B:54:0x234a, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r11v349, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v355 */
    /* JADX WARN: Type inference failed for: r11v360 */
    static {
        HashSet hashSet;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        boolean z10;
        iwb iwbVar4;
        Iterator it;
        SharedPreferences.Editor editor;
        SharedPreferences.Editor editor2;
        RuntimeException runtimeException;
        boolean z11;
        Iterator it2;
        SharedPreferences.Editor editor3;
        int i10;
        TLRPC.TL_theme tL_theme;
        TLRPC.TL_theme tL_theme2;
        iwb iwbVar5;
        SharedPreferences.Editor editor4;
        SparseArray sparseArray;
        hwb i11;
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
        int i13 = f5;
        int i14 = i13 + 1;
        f5 = i14;
        g5 = i13;
        int i15 = i13 + 2;
        f5 = i15;
        h5 = i14;
        int i16 = i13 + 3;
        f5 = i16;
        i5 = i15;
        int i17 = i13 + 4;
        f5 = i17;
        j5 = i16;
        int i18 = i13 + 5;
        f5 = i18;
        k5 = i17;
        int i19 = i13 + 6;
        f5 = i19;
        l5 = i18;
        int i20 = i13 + 7;
        f5 = i20;
        m5 = i19;
        int i21 = i13 + 8;
        f5 = i21;
        n5 = i20;
        int i22 = i13 + 9;
        f5 = i22;
        o5 = i21;
        int i23 = i13 + 10;
        f5 = i23;
        p5 = i22;
        int i24 = i13 + 11;
        f5 = i24;
        q5 = i23;
        int i25 = i13 + 12;
        f5 = i25;
        r5 = i24;
        int i26 = i13 + 13;
        f5 = i26;
        s5 = i25;
        int i27 = i13 + 14;
        f5 = i27;
        t5 = i26;
        int i28 = i13 + 15;
        f5 = i28;
        u5 = i27;
        int i29 = i13 + 16;
        f5 = i29;
        v5 = i28;
        int i30 = i13 + 17;
        f5 = i30;
        w5 = i29;
        int i31 = i13 + 18;
        f5 = i31;
        x5 = i30;
        int i32 = i13 + 19;
        f5 = i32;
        y5 = i31;
        int i33 = i13 + 20;
        f5 = i33;
        z5 = i32;
        int i34 = i13 + 21;
        f5 = i34;
        A5 = i33;
        int i35 = i13 + 22;
        f5 = i35;
        B5 = i34;
        int i36 = i13 + 23;
        f5 = i36;
        C5 = i35;
        int i37 = i13 + 24;
        f5 = i37;
        D5 = i36;
        int i38 = i13 + 25;
        f5 = i38;
        E5 = i37;
        int i39 = i13 + 26;
        f5 = i39;
        F5 = i38;
        int i40 = i13 + 27;
        f5 = i40;
        G5 = i39;
        int i41 = i13 + 28;
        f5 = i41;
        H5 = i40;
        int i42 = i13 + 29;
        f5 = i42;
        I5 = i41;
        int i43 = i13 + 30;
        f5 = i43;
        J5 = i42;
        int i44 = i13 + 31;
        f5 = i44;
        K5 = i43;
        int i45 = i13 + 32;
        f5 = i45;
        L5 = i44;
        int i46 = i13 + 33;
        f5 = i46;
        M5 = i45;
        int i47 = i13 + 34;
        f5 = i47;
        N5 = i46;
        int i48 = i13 + 35;
        f5 = i48;
        O5 = i47;
        int i49 = i13 + 36;
        f5 = i49;
        P5 = i48;
        int i50 = i13 + 37;
        f5 = i50;
        Q5 = i49;
        int i51 = i13 + 38;
        f5 = i51;
        R5 = i50;
        int i52 = i13 + 39;
        f5 = i52;
        S5 = i51;
        int i53 = i13 + 40;
        f5 = i53;
        T5 = i52;
        int i54 = i13 + 41;
        f5 = i54;
        U5 = i53;
        int i55 = i13 + 42;
        f5 = i55;
        V5 = i54;
        int i56 = i13 + 43;
        f5 = i56;
        W5 = i55;
        int i57 = i13 + 44;
        f5 = i57;
        X5 = i56;
        int i58 = i13 + 45;
        f5 = i58;
        Y5 = i57;
        int i59 = i13 + 46;
        f5 = i59;
        Z5 = i58;
        f5 = i13 + 47;
        a6 = i59;
        int i60 = f5;
        int i61 = i60 + 1;
        f5 = i61;
        b6 = i60;
        int i62 = i60 + 2;
        f5 = i62;
        c6 = i61;
        int i63 = i60 + 3;
        f5 = i63;
        d6 = i62;
        int i64 = i60 + 4;
        f5 = i64;
        e6 = i63;
        int i65 = i60 + 5;
        f5 = i65;
        f6 = i64;
        int i66 = i60 + 6;
        f5 = i66;
        g6 = i65;
        int i67 = i60 + 7;
        f5 = i67;
        h6 = i66;
        int i68 = i60 + 8;
        f5 = i68;
        i6 = i67;
        int i69 = i60 + 9;
        f5 = i69;
        j6 = i68;
        int i70 = i60 + 10;
        f5 = i70;
        k6 = i69;
        int i71 = i60 + 11;
        f5 = i71;
        l6 = i70;
        int i72 = i60 + 12;
        f5 = i72;
        m6 = i71;
        int i73 = i60 + 13;
        f5 = i73;
        n6 = i72;
        int i74 = i60 + 14;
        f5 = i74;
        o6 = i73;
        int i75 = i60 + 15;
        f5 = i75;
        p6 = i74;
        int i76 = i60 + 16;
        f5 = i76;
        q6 = i75;
        int i77 = i60 + 17;
        f5 = i77;
        r6 = i76;
        int i78 = i60 + 18;
        f5 = i78;
        s6 = i77;
        int i79 = i60 + 19;
        f5 = i79;
        t6 = i78;
        int i80 = i60 + 20;
        f5 = i80;
        u6 = i79;
        int i81 = i60 + 21;
        f5 = i81;
        v6 = i80;
        int i82 = i60 + 22;
        f5 = i82;
        w6 = i81;
        int i83 = i60 + 23;
        f5 = i83;
        x6 = i82;
        int i84 = i60 + 24;
        f5 = i84;
        y6 = i83;
        int i85 = i60 + 25;
        f5 = i85;
        z6 = i84;
        int i86 = i60 + 26;
        f5 = i86;
        A6 = i85;
        int i87 = i60 + 27;
        f5 = i87;
        B6 = i86;
        int i88 = i60 + 28;
        f5 = i88;
        C6 = i87;
        int i89 = i60 + 29;
        f5 = i89;
        D6 = i88;
        int i90 = i60 + 30;
        f5 = i90;
        E6 = i89;
        int i91 = i60 + 31;
        f5 = i91;
        F6 = i90;
        int i92 = i60 + 32;
        f5 = i92;
        G6 = i91;
        int i93 = i60 + 33;
        f5 = i93;
        H6 = i92;
        int i94 = i60 + 34;
        f5 = i94;
        I6 = i93;
        int i95 = i60 + 35;
        f5 = i95;
        J6 = i94;
        int i96 = i60 + 36;
        f5 = i96;
        K6 = i95;
        int i97 = i60 + 37;
        f5 = i97;
        L6 = i96;
        int i98 = i60 + 38;
        f5 = i98;
        M6 = i97;
        int i99 = i60 + 39;
        f5 = i99;
        N6 = i98;
        int i100 = i60 + 40;
        f5 = i100;
        O6 = i99;
        int i101 = i60 + 41;
        f5 = i101;
        P6 = i100;
        int i102 = i60 + 42;
        f5 = i102;
        Q6 = i101;
        int i103 = i60 + 43;
        f5 = i103;
        R6 = i102;
        int i104 = i60 + 44;
        f5 = i104;
        S6 = i103;
        int i105 = i60 + 45;
        f5 = i105;
        T6 = i104;
        int i106 = i60 + 46;
        f5 = i106;
        U6 = i105;
        f5 = i60 + 47;
        V6 = i106;
        int i107 = f5;
        int i108 = i107 + 1;
        f5 = i108;
        W6 = i107;
        int i109 = i107 + 2;
        f5 = i109;
        X6 = i108;
        int i110 = i107 + 3;
        f5 = i110;
        Y6 = i109;
        int i111 = i107 + 4;
        f5 = i111;
        Z6 = i110;
        int i112 = i107 + 5;
        f5 = i112;
        a7 = i111;
        int i113 = i107 + 6;
        f5 = i113;
        b7 = i112;
        int i114 = i107 + 7;
        f5 = i114;
        c7 = i113;
        int i115 = i107 + 8;
        f5 = i115;
        d7 = i114;
        int i116 = i107 + 9;
        f5 = i116;
        e7 = i115;
        int i117 = i107 + 10;
        f5 = i117;
        f7 = i116;
        int i118 = i107 + 11;
        f5 = i118;
        g7 = i117;
        int i119 = i107 + 12;
        f5 = i119;
        h7 = i118;
        int i120 = i107 + 13;
        f5 = i120;
        i7 = i119;
        int i121 = i107 + 14;
        f5 = i121;
        j7 = i120;
        int i122 = i107 + 15;
        f5 = i122;
        k7 = i121;
        int i123 = i107 + 16;
        f5 = i123;
        l7 = i122;
        int i124 = i107 + 17;
        f5 = i124;
        m7 = i123;
        int i125 = i107 + 18;
        f5 = i125;
        n7 = i124;
        int i126 = i107 + 19;
        f5 = i126;
        o7 = i125;
        int i127 = i107 + 20;
        f5 = i127;
        p7 = i126;
        int i128 = i107 + 21;
        f5 = i128;
        q7 = i127;
        int i129 = i107 + 22;
        f5 = i129;
        r7 = i128;
        int i130 = i107 + 23;
        f5 = i130;
        s7 = i129;
        int i131 = i107 + 24;
        f5 = i131;
        t7 = i130;
        int i132 = i107 + 25;
        f5 = i132;
        u7 = i131;
        int i133 = i107 + 26;
        f5 = i133;
        v7 = i132;
        int i134 = i107 + 27;
        f5 = i134;
        w7 = i133;
        int i135 = i107 + 28;
        f5 = i135;
        x7 = i134;
        int i136 = i107 + 29;
        f5 = i136;
        y7 = i135;
        int i137 = i107 + 30;
        f5 = i137;
        z7 = i136;
        int i138 = i107 + 31;
        f5 = i138;
        A7 = i137;
        int i139 = i107 + 32;
        f5 = i139;
        B7 = i138;
        int i140 = i107 + 33;
        f5 = i140;
        C7 = i139;
        int i141 = i107 + 34;
        f5 = i141;
        D7 = i140;
        int i142 = i107 + 35;
        f5 = i142;
        E7 = i141;
        int i143 = i107 + 36;
        f5 = i143;
        F7 = i142;
        int i144 = i107 + 37;
        f5 = i144;
        G7 = i143;
        int i145 = i107 + 38;
        f5 = i145;
        H7 = i144;
        int i146 = i107 + 39;
        f5 = i146;
        I7 = i145;
        int i147 = i107 + 40;
        f5 = i147;
        J7 = i146;
        int i148 = i107 + 41;
        f5 = i148;
        K7 = i147;
        int i149 = i107 + 42;
        f5 = i149;
        L7 = i148;
        int i150 = i107 + 43;
        f5 = i150;
        M7 = i149;
        int i151 = i107 + 44;
        f5 = i151;
        N7 = i150;
        int i152 = i107 + 45;
        f5 = i152;
        O7 = i151;
        int i153 = i107 + 46;
        f5 = i153;
        P7 = i152;
        f5 = i107 + 47;
        Q7 = i153;
        int i154 = f5;
        int i155 = i154 + 1;
        f5 = i155;
        R7 = i154;
        int i156 = i154 + 2;
        f5 = i156;
        S7 = i155;
        int i157 = i154 + 3;
        f5 = i157;
        T7 = i156;
        int i158 = i154 + 4;
        f5 = i158;
        U7 = i157;
        int i159 = i154 + 5;
        f5 = i159;
        V7 = i158;
        int i160 = i154 + 6;
        f5 = i160;
        W7 = i159;
        int i161 = i154 + 7;
        f5 = i161;
        X7 = i160;
        int i162 = i154 + 8;
        f5 = i162;
        Y7 = i161;
        int i163 = i154 + 9;
        f5 = i163;
        Z7 = i162;
        int i164 = i154 + 10;
        f5 = i164;
        a8 = i163;
        int i165 = i154 + 11;
        f5 = i165;
        b8 = i164;
        int i166 = i154 + 12;
        f5 = i166;
        c8 = i165;
        int i167 = i154 + 13;
        f5 = i167;
        d8 = i166;
        int i168 = i154 + 14;
        f5 = i168;
        e8 = i167;
        int i169 = i154 + 15;
        f5 = i169;
        f8 = i168;
        int i170 = i154 + 16;
        f5 = i170;
        g8 = i169;
        int i171 = i154 + 17;
        f5 = i171;
        h8 = i170;
        int i172 = i154 + 18;
        f5 = i172;
        i8 = i171;
        int i173 = i154 + 19;
        f5 = i173;
        j8 = i172;
        int i174 = i154 + 20;
        f5 = i174;
        k8 = i173;
        int i175 = i154 + 21;
        f5 = i175;
        l8 = i174;
        int i176 = i154 + 22;
        f5 = i176;
        m8 = i175;
        int i177 = i154 + 23;
        f5 = i177;
        n8 = i176;
        int i178 = i154 + 24;
        f5 = i178;
        o8 = i177;
        p8 = new int[]{i151, i152, i153, i154, i155, i156, i157};
        q8 = new int[]{i158, i159, i160, i161, i162, i163, i164};
        r8 = new int[]{i171, i172, i173, i174, i175, i176, i177};
        int i179 = i154 + 25;
        f5 = i179;
        s8 = i178;
        int i180 = i154 + 26;
        f5 = i180;
        t8 = i179;
        int i181 = i154 + 27;
        f5 = i181;
        u8 = i180;
        int i182 = i154 + 28;
        f5 = i182;
        v8 = i181;
        int i183 = i154 + 29;
        f5 = i183;
        w8 = i182;
        int i184 = i154 + 30;
        f5 = i184;
        x8 = i183;
        int i185 = i154 + 31;
        f5 = i185;
        y8 = i184;
        int i186 = i154 + 32;
        f5 = i186;
        z8 = i185;
        int i187 = i154 + 33;
        f5 = i187;
        A8 = i186;
        int i188 = i154 + 34;
        f5 = i188;
        B8 = i187;
        int i189 = i154 + 35;
        f5 = i189;
        C8 = i188;
        int i190 = i154 + 36;
        f5 = i190;
        D8 = i189;
        int i191 = i154 + 37;
        f5 = i191;
        E8 = i190;
        int i192 = i154 + 38;
        f5 = i192;
        F8 = i191;
        int i193 = i154 + 39;
        f5 = i193;
        G8 = i192;
        int i194 = i154 + 40;
        f5 = i194;
        H8 = i193;
        int i195 = i154 + 41;
        f5 = i195;
        I8 = i194;
        int i196 = i154 + 42;
        f5 = i196;
        J8 = i195;
        int i197 = i154 + 43;
        f5 = i197;
        K8 = i196;
        f5 = i154 + 44;
        L8 = i197;
        int i198 = f5;
        int i199 = i198 + 1;
        f5 = i199;
        M8 = i198;
        int i200 = i198 + 2;
        f5 = i200;
        N8 = i199;
        int i201 = i198 + 3;
        f5 = i201;
        O8 = i200;
        int i202 = i198 + 4;
        f5 = i202;
        P8 = i201;
        int i203 = i198 + 5;
        f5 = i203;
        Q8 = i202;
        int i204 = i198 + 6;
        f5 = i204;
        R8 = i203;
        int i205 = i198 + 7;
        f5 = i205;
        S8 = i204;
        int i206 = i198 + 8;
        f5 = i206;
        T8 = i205;
        int i207 = i198 + 9;
        f5 = i207;
        U8 = i206;
        int i208 = i198 + 10;
        f5 = i208;
        V8 = i207;
        int i209 = i198 + 11;
        f5 = i209;
        W8 = i208;
        int i210 = i198 + 12;
        f5 = i210;
        X8 = i209;
        int i211 = i198 + 13;
        f5 = i211;
        Y8 = i210;
        int i212 = i198 + 14;
        f5 = i212;
        Z8 = i211;
        int i213 = i198 + 15;
        f5 = i213;
        a9 = i212;
        int i214 = i198 + 16;
        f5 = i214;
        b9 = i213;
        int i215 = i198 + 17;
        f5 = i215;
        c9 = i214;
        int i216 = i198 + 18;
        f5 = i216;
        d9 = i215;
        int i217 = i198 + 19;
        f5 = i217;
        e9 = i216;
        int i218 = i198 + 20;
        f5 = i218;
        f9 = i217;
        int i219 = i198 + 21;
        f5 = i219;
        g9 = i218;
        int i220 = i198 + 22;
        f5 = i220;
        h9 = i219;
        int i221 = i198 + 23;
        f5 = i221;
        i9 = i220;
        int i222 = i198 + 24;
        f5 = i222;
        j9 = i221;
        int i223 = i198 + 25;
        f5 = i223;
        k9 = i222;
        int i224 = i198 + 26;
        f5 = i224;
        l9 = i223;
        int i225 = i198 + 27;
        f5 = i225;
        m9 = i224;
        int i226 = i198 + 28;
        f5 = i226;
        n9 = i225;
        int i227 = i198 + 29;
        f5 = i227;
        o9 = i226;
        int i228 = i198 + 30;
        f5 = i228;
        p9 = i227;
        int i229 = i198 + 31;
        f5 = i229;
        q9 = i228;
        int i230 = i198 + 32;
        f5 = i230;
        r9 = i229;
        int i231 = i198 + 33;
        f5 = i231;
        s9 = i230;
        int i232 = i198 + 34;
        f5 = i232;
        t9 = i231;
        int i233 = i198 + 35;
        f5 = i233;
        u9 = i232;
        int i234 = i198 + 36;
        f5 = i234;
        v9 = i233;
        int i235 = i198 + 37;
        f5 = i235;
        w9 = i234;
        int i236 = i198 + 38;
        f5 = i236;
        x9 = i235;
        int i237 = i198 + 39;
        f5 = i237;
        y9 = i236;
        int i238 = i198 + 40;
        f5 = i238;
        z9 = i237;
        int i239 = i198 + 41;
        f5 = i239;
        A9 = i238;
        int i240 = i198 + 42;
        f5 = i240;
        B9 = i239;
        int i241 = i198 + 43;
        f5 = i241;
        C9 = i240;
        int i242 = i198 + 44;
        f5 = i242;
        D9 = i241;
        int i243 = i198 + 45;
        f5 = i243;
        E9 = i242;
        int i244 = i198 + 46;
        f5 = i244;
        F9 = i243;
        f5 = i198 + 47;
        G9 = i244;
        int i245 = f5;
        int i246 = i245 + 1;
        f5 = i246;
        H9 = i245;
        int i247 = i245 + 2;
        f5 = i247;
        I9 = i246;
        int i248 = i245 + 3;
        f5 = i248;
        J9 = i247;
        int i249 = i245 + 4;
        f5 = i249;
        K9 = i248;
        int i250 = i245 + 5;
        f5 = i250;
        L9 = i249;
        int i251 = i245 + 6;
        f5 = i251;
        M9 = i250;
        int i252 = i245 + 7;
        f5 = i252;
        N9 = i251;
        int i253 = i245 + 8;
        f5 = i253;
        O9 = i252;
        int i254 = i245 + 9;
        f5 = i254;
        P9 = i253;
        int i255 = i245 + 10;
        f5 = i255;
        Q9 = i254;
        int i256 = i245 + 11;
        f5 = i256;
        R9 = i255;
        int i257 = i245 + 12;
        f5 = i257;
        S9 = i256;
        int i258 = i245 + 13;
        f5 = i258;
        T9 = i257;
        int i259 = i245 + 14;
        f5 = i259;
        U9 = i258;
        int i260 = i245 + 15;
        f5 = i260;
        V9 = i259;
        int i261 = i245 + 16;
        f5 = i261;
        W9 = i260;
        int i262 = i245 + 17;
        f5 = i262;
        X9 = i261;
        int i263 = i245 + 18;
        f5 = i263;
        Y9 = i262;
        int i264 = i245 + 19;
        f5 = i264;
        Z9 = i263;
        int i265 = i245 + 20;
        f5 = i265;
        aa = i264;
        int i266 = i245 + 21;
        f5 = i266;
        ba = i265;
        int i267 = i245 + 22;
        f5 = i267;
        ca = i266;
        int i268 = i245 + 23;
        f5 = i268;
        da = i267;
        int i269 = i245 + 24;
        f5 = i269;
        ea = i268;
        int i270 = i245 + 25;
        f5 = i270;
        fa = i269;
        int i271 = i245 + 26;
        f5 = i271;
        ga = i270;
        int i272 = i245 + 27;
        f5 = i272;
        ha = i271;
        int i273 = i245 + 28;
        f5 = i273;
        ia = i272;
        int i274 = i245 + 29;
        f5 = i274;
        ja = i273;
        int i275 = i245 + 30;
        f5 = i275;
        ka = i274;
        int i276 = i245 + 31;
        f5 = i276;
        la = i275;
        int i277 = i245 + 32;
        f5 = i277;
        ma = i276;
        int i278 = i245 + 33;
        f5 = i278;
        na = i277;
        int i279 = i245 + 34;
        f5 = i279;
        oa = i278;
        int i280 = i245 + 35;
        f5 = i280;
        pa = i279;
        int i281 = i245 + 36;
        f5 = i281;
        qa = i280;
        int i282 = i245 + 37;
        f5 = i282;
        ra = i281;
        int i283 = i245 + 38;
        f5 = i283;
        sa = i282;
        int i284 = i245 + 39;
        f5 = i284;
        ta = i283;
        int i285 = i245 + 40;
        f5 = i285;
        ua = i284;
        int i286 = i245 + 41;
        f5 = i286;
        va = i285;
        int i287 = i245 + 42;
        f5 = i287;
        wa = i286;
        int i288 = i245 + 43;
        f5 = i288;
        xa = i287;
        int i289 = i245 + 44;
        f5 = i289;
        ya = i288;
        int i290 = i245 + 45;
        f5 = i290;
        za = i289;
        int i291 = i245 + 46;
        f5 = i291;
        Aa = i290;
        f5 = i245 + 47;
        Ba = i291;
        int i292 = f5;
        int i293 = i292 + 1;
        f5 = i293;
        Ca = i292;
        int i294 = i292 + 2;
        f5 = i294;
        Da = i293;
        int i295 = i292 + 3;
        f5 = i295;
        Ea = i294;
        int i296 = i292 + 4;
        f5 = i296;
        Fa = i295;
        int i297 = i292 + 5;
        f5 = i297;
        Ga = i296;
        int i298 = i292 + 6;
        f5 = i298;
        Ha = i297;
        int i299 = i292 + 7;
        f5 = i299;
        Ia = i298;
        int i300 = i292 + 8;
        f5 = i300;
        Ja = i299;
        int i301 = i292 + 9;
        f5 = i301;
        Ka = i300;
        int i302 = i292 + 10;
        f5 = i302;
        La = i301;
        int i303 = i292 + 11;
        f5 = i303;
        Ma = i302;
        int i304 = i292 + 12;
        f5 = i304;
        Na = i303;
        int i305 = i292 + 13;
        f5 = i305;
        Oa = i304;
        int i306 = i292 + 14;
        f5 = i306;
        Pa = i305;
        int i307 = i292 + 15;
        f5 = i307;
        Qa = i306;
        int i308 = i292 + 16;
        f5 = i308;
        Ra = i307;
        int i309 = i292 + 17;
        f5 = i309;
        Sa = i308;
        int i310 = i292 + 18;
        f5 = i310;
        Ta = i309;
        int i311 = i292 + 19;
        f5 = i311;
        Ua = i310;
        int i312 = i292 + 20;
        f5 = i312;
        Va = i311;
        int i313 = i292 + 21;
        f5 = i313;
        Wa = i312;
        int i314 = i292 + 22;
        f5 = i314;
        Xa = i313;
        int i315 = i292 + 23;
        f5 = i315;
        Ya = i314;
        int i316 = i292 + 24;
        f5 = i316;
        Za = i315;
        int i317 = i292 + 25;
        f5 = i317;
        ab = i316;
        int i318 = i292 + 26;
        f5 = i318;
        bb = i317;
        int i319 = i292 + 27;
        f5 = i319;
        cb = i318;
        int i320 = i292 + 28;
        f5 = i320;
        db = i319;
        int i321 = i292 + 29;
        f5 = i321;
        eb = i320;
        int i322 = i292 + 30;
        f5 = i322;
        fb = i321;
        int i323 = i292 + 31;
        f5 = i323;
        gb = i322;
        int i324 = i292 + 32;
        f5 = i324;
        hb = i323;
        int i325 = i292 + 33;
        f5 = i325;
        ib = i324;
        int i326 = i292 + 34;
        f5 = i326;
        jb = i325;
        int i327 = i292 + 35;
        f5 = i327;
        kb = i326;
        int i328 = i292 + 36;
        f5 = i328;
        lb = i327;
        int i329 = i292 + 37;
        f5 = i329;
        mb = i328;
        int i330 = i292 + 38;
        f5 = i330;
        nb = i329;
        int i331 = i292 + 39;
        f5 = i331;
        ob = i330;
        int i332 = i292 + 40;
        f5 = i332;
        pb = i331;
        qb = i332;
        int i333 = i292 + 41;
        f5 = i333;
        rb = i332;
        int i334 = i292 + 42;
        f5 = i334;
        sb = i333;
        int i335 = i292 + 43;
        f5 = i335;
        tb = i334;
        int i336 = i292 + 44;
        f5 = i336;
        ub = i335;
        int i337 = i292 + 45;
        f5 = i337;
        vb = i336;
        f5 = i292 + 46;
        wb = i337;
        int i338 = f5;
        xb = i338;
        yb = i338;
        int i339 = i338 + 1;
        f5 = i339;
        zb = i338;
        int i340 = i338 + 2;
        f5 = i340;
        Ab = i339;
        int i341 = i338 + 3;
        f5 = i341;
        Bb = i340;
        int i342 = i338 + 4;
        f5 = i342;
        Cb = i341;
        int i343 = i338 + 5;
        f5 = i343;
        Db = i342;
        int i344 = i338 + 6;
        f5 = i344;
        Eb = i343;
        int i345 = i338 + 7;
        f5 = i345;
        Fb = i344;
        int i346 = i338 + 8;
        f5 = i346;
        Gb = i345;
        int i347 = i338 + 9;
        f5 = i347;
        Hb = i346;
        int i348 = i338 + 10;
        f5 = i348;
        Ib = i347;
        int i349 = i338 + 11;
        f5 = i349;
        Jb = i348;
        int i350 = i338 + 12;
        f5 = i350;
        Kb = i349;
        int i351 = i338 + 13;
        f5 = i351;
        Lb = i350;
        int i352 = i338 + 14;
        f5 = i352;
        Mb = i351;
        int i353 = i338 + 15;
        f5 = i353;
        Nb = i352;
        int i354 = i338 + 16;
        f5 = i354;
        Ob = i353;
        int i355 = i338 + 17;
        f5 = i355;
        Pb = i354;
        int i356 = i338 + 18;
        f5 = i356;
        Qb = i355;
        int i357 = i338 + 19;
        f5 = i357;
        Rb = i356;
        int i358 = i338 + 20;
        f5 = i358;
        Sb = i357;
        int i359 = i338 + 21;
        f5 = i359;
        Tb = i358;
        int i360 = i338 + 22;
        f5 = i360;
        Ub = i359;
        int i361 = i338 + 23;
        f5 = i361;
        Vb = i360;
        int i362 = i338 + 24;
        f5 = i362;
        Wb = i361;
        int i363 = i338 + 25;
        f5 = i363;
        Xb = i362;
        int i364 = i338 + 26;
        f5 = i364;
        Yb = i363;
        int i365 = i338 + 27;
        f5 = i365;
        Zb = i364;
        int i366 = i338 + 28;
        f5 = i366;
        ac = i365;
        int i367 = i338 + 29;
        f5 = i367;
        bc = i366;
        int i368 = i338 + 30;
        f5 = i368;
        cc = i367;
        int i369 = i338 + 31;
        f5 = i369;
        dc = i368;
        int i370 = i338 + 32;
        f5 = i370;
        ec = i369;
        int i371 = i338 + 33;
        f5 = i371;
        fc = i370;
        int i372 = i338 + 34;
        f5 = i372;
        gc = i371;
        int i373 = i338 + 35;
        f5 = i373;
        hc = i372;
        int i374 = i338 + 36;
        f5 = i374;
        ic = i373;
        int i375 = i338 + 37;
        f5 = i375;
        jc = i374;
        int i376 = i338 + 38;
        f5 = i376;
        kc = i375;
        int i377 = i338 + 39;
        f5 = i377;
        lc = i376;
        int i378 = i338 + 40;
        f5 = i378;
        mc = i377;
        int i379 = i338 + 41;
        f5 = i379;
        nc = i378;
        int i380 = i338 + 42;
        f5 = i380;
        oc = i379;
        int i381 = i338 + 43;
        f5 = i381;
        pc = i380;
        int i382 = i338 + 44;
        f5 = i382;
        qc = i381;
        f5 = i338 + 45;
        rc = i382;
        int i383 = f5;
        int i384 = i383 + 1;
        f5 = i384;
        sc = i383;
        int i385 = i383 + 2;
        f5 = i385;
        tc = i384;
        int i386 = i383 + 3;
        f5 = i386;
        uc = i385;
        int i387 = i383 + 4;
        f5 = i387;
        vc = i386;
        int i388 = i383 + 5;
        f5 = i388;
        wc = i387;
        int i389 = i383 + 6;
        f5 = i389;
        xc = i388;
        int i390 = i383 + 7;
        f5 = i390;
        yc = i389;
        int i391 = i383 + 8;
        f5 = i391;
        zc = i390;
        int i392 = i383 + 9;
        f5 = i392;
        Ac = i391;
        int i393 = i383 + 10;
        f5 = i393;
        Bc = i392;
        int i394 = i383 + 11;
        f5 = i394;
        Cc = i393;
        int i395 = i383 + 12;
        f5 = i395;
        Dc = i394;
        int i396 = i383 + 13;
        f5 = i396;
        Ec = i395;
        int i397 = i383 + 14;
        f5 = i397;
        Fc = i396;
        int i398 = i383 + 15;
        f5 = i398;
        Gc = i397;
        int i399 = i383 + 16;
        f5 = i399;
        Hc = i398;
        int i400 = i383 + 17;
        f5 = i400;
        Ic = i399;
        int i401 = i383 + 18;
        f5 = i401;
        Jc = i400;
        Kc = i401;
        Lc = i401;
        int i402 = i383 + 19;
        f5 = i402;
        Mc = i401;
        int i403 = i383 + 20;
        f5 = i403;
        Nc = i402;
        int i404 = i383 + 21;
        f5 = i404;
        Oc = i403;
        int i405 = i383 + 22;
        f5 = i405;
        Pc = i404;
        int i406 = i383 + 23;
        f5 = i406;
        Qc = i405;
        int i407 = i383 + 24;
        f5 = i407;
        Rc = i406;
        int i408 = i383 + 25;
        f5 = i408;
        Sc = i407;
        Tc = i408;
        int i409 = i383 + 26;
        f5 = i409;
        Uc = i408;
        int i410 = i383 + 27;
        f5 = i410;
        Vc = i409;
        int i411 = i383 + 28;
        f5 = i411;
        Wc = i410;
        int i412 = i383 + 29;
        f5 = i412;
        Xc = i411;
        int i413 = i383 + 30;
        f5 = i413;
        Yc = i412;
        int i414 = i383 + 31;
        f5 = i414;
        Zc = i413;
        int i415 = i383 + 32;
        f5 = i415;
        ad = i414;
        int i416 = i383 + 33;
        f5 = i416;
        bd = i415;
        int i417 = i383 + 34;
        f5 = i417;
        cd = i416;
        int i418 = i383 + 35;
        f5 = i418;
        dd = i417;
        int i419 = i383 + 36;
        f5 = i419;
        ed = i418;
        int i420 = i383 + 37;
        f5 = i420;
        fd = i419;
        int i421 = i383 + 38;
        f5 = i421;
        gd = i420;
        int i422 = i383 + 39;
        f5 = i422;
        hd = i421;
        int i423 = i383 + 40;
        f5 = i423;
        id = i422;
        int i424 = i383 + 41;
        f5 = i424;
        jd = i423;
        int i425 = i383 + 42;
        f5 = i425;
        kd = i424;
        int i426 = i383 + 43;
        f5 = i426;
        ld = i425;
        f5 = i383 + 44;
        md = i426;
        int i427 = f5;
        int i428 = i427 + 1;
        f5 = i428;
        nd = i427;
        int i429 = i427 + 2;
        f5 = i429;
        od = i428;
        int i430 = i427 + 3;
        f5 = i430;
        pd = i429;
        int i431 = i427 + 4;
        f5 = i431;
        qd = i430;
        int i432 = i427 + 5;
        f5 = i432;
        rd = i431;
        int i433 = i427 + 6;
        f5 = i433;
        sd = i432;
        int i434 = i427 + 7;
        f5 = i434;
        td = i433;
        int i435 = i427 + 8;
        f5 = i435;
        ud = i434;
        int i436 = i427 + 9;
        f5 = i436;
        vd = i435;
        int i437 = i427 + 10;
        f5 = i437;
        wd = i436;
        int i438 = i427 + 11;
        f5 = i438;
        xd = i437;
        int i439 = i427 + 12;
        f5 = i439;
        yd = i438;
        int i440 = i427 + 13;
        f5 = i440;
        zd = i439;
        int i441 = i427 + 14;
        f5 = i441;
        Ad = i440;
        int i442 = i427 + 15;
        f5 = i442;
        Bd = i441;
        int i443 = i427 + 16;
        f5 = i443;
        Cd = i442;
        int i444 = i427 + 17;
        f5 = i444;
        Dd = i443;
        int i445 = i427 + 18;
        f5 = i445;
        Ed = i444;
        int i446 = i427 + 19;
        f5 = i446;
        Fd = i445;
        int i447 = i427 + 20;
        f5 = i447;
        Gd = i446;
        int i448 = i427 + 21;
        f5 = i448;
        Hd = i447;
        int i449 = i427 + 22;
        f5 = i449;
        Id = i448;
        int i450 = i427 + 23;
        f5 = i450;
        Jd = i449;
        int i451 = i427 + 24;
        f5 = i451;
        Kd = i450;
        int i452 = i427 + 25;
        f5 = i452;
        Ld = i451;
        int i453 = i427 + 26;
        f5 = i453;
        Md = i452;
        int i454 = i427 + 27;
        f5 = i454;
        Nd = i453;
        int i455 = i427 + 28;
        f5 = i455;
        Od = i454;
        int i456 = i427 + 29;
        f5 = i456;
        Pd = i455;
        int i457 = i427 + 30;
        f5 = i457;
        Qd = i456;
        int i458 = i427 + 31;
        f5 = i458;
        Rd = i457;
        int i459 = i427 + 32;
        f5 = i459;
        Sd = i458;
        int i460 = i427 + 33;
        f5 = i460;
        Td = i459;
        int i461 = i427 + 34;
        f5 = i461;
        Ud = i460;
        int i462 = i427 + 35;
        f5 = i462;
        Vd = i461;
        int i463 = i427 + 36;
        f5 = i463;
        Wd = i462;
        int i464 = i427 + 37;
        f5 = i464;
        Xd = i463;
        int i465 = i427 + 38;
        f5 = i465;
        Yd = i464;
        int i466 = i427 + 39;
        f5 = i466;
        Zd = i465;
        int i467 = i427 + 40;
        f5 = i467;
        ae = i466;
        int i468 = i427 + 41;
        f5 = i468;
        be = i467;
        int i469 = i427 + 42;
        f5 = i469;
        ce = i468;
        int i470 = i427 + 43;
        f5 = i470;
        de = i469;
        int i471 = i427 + 44;
        f5 = i471;
        ee = i470;
        int i472 = i427 + 45;
        f5 = i472;
        fe = i471;
        int i473 = i427 + 46;
        f5 = i473;
        ge = i472;
        f5 = i427 + 47;
        he = i473;
        int i474 = f5;
        int i475 = i474 + 1;
        f5 = i475;
        ie = i474;
        int i476 = i474 + 2;
        f5 = i476;
        je = i475;
        int i477 = i474 + 3;
        f5 = i477;
        ke = i476;
        int i478 = i474 + 4;
        f5 = i478;
        le = i477;
        int i479 = i474 + 5;
        f5 = i479;
        me = i478;
        int i480 = i474 + 6;
        f5 = i480;
        ne = i479;
        int i481 = i474 + 7;
        f5 = i481;
        oe = i480;
        int i482 = i474 + 8;
        f5 = i482;
        pe = i481;
        int i483 = i474 + 9;
        f5 = i483;
        qe = i482;
        int i484 = i474 + 10;
        f5 = i484;
        re = i483;
        int i485 = i474 + 11;
        f5 = i485;
        se = i484;
        int i486 = i474 + 12;
        f5 = i486;
        te = i485;
        int i487 = i474 + 13;
        f5 = i487;
        ue = i486;
        int i488 = i474 + 14;
        f5 = i488;
        ve = i487;
        int i489 = i474 + 15;
        f5 = i489;
        we = i488;
        int i490 = i474 + 16;
        f5 = i490;
        xe = i489;
        int i491 = i474 + 17;
        f5 = i491;
        ye = i490;
        int i492 = i474 + 18;
        f5 = i492;
        ze = i491;
        int i493 = i474 + 19;
        f5 = i493;
        Ae = i492;
        int i494 = i474 + 20;
        f5 = i494;
        Be = i493;
        int i495 = i474 + 21;
        f5 = i495;
        Ce = i494;
        int i496 = i474 + 22;
        f5 = i496;
        De = i495;
        int i497 = i474 + 23;
        f5 = i497;
        Ee = i496;
        int i498 = i474 + 24;
        f5 = i498;
        Fe = i497;
        int i499 = i474 + 25;
        f5 = i499;
        Ge = i498;
        int i500 = i474 + 26;
        f5 = i500;
        He = i499;
        int i501 = i474 + 27;
        f5 = i501;
        Ie = i500;
        int i502 = i474 + 28;
        f5 = i502;
        Je = i501;
        int i503 = i474 + 29;
        f5 = i503;
        Ke = i502;
        int i504 = i474 + 30;
        f5 = i504;
        Le = i503;
        int i505 = i474 + 31;
        f5 = i505;
        Me = i504;
        int i506 = i474 + 32;
        f5 = i506;
        Ne = i505;
        int i507 = i474 + 33;
        f5 = i507;
        Oe = i506;
        int i508 = i474 + 34;
        f5 = i508;
        Pe = i507;
        int i509 = i474 + 35;
        f5 = i509;
        Qe = i508;
        int i510 = i474 + 36;
        f5 = i510;
        Re = i509;
        int i511 = i474 + 37;
        f5 = i511;
        Se = i510;
        int i512 = i474 + 38;
        f5 = i512;
        Te = i511;
        int i513 = i474 + 39;
        f5 = i513;
        Ue = i512;
        int i514 = i474 + 40;
        f5 = i514;
        Ve = i513;
        int i515 = i474 + 41;
        f5 = i515;
        We = i514;
        int i516 = i474 + 42;
        f5 = i516;
        Xe = i515;
        int i517 = i474 + 43;
        f5 = i517;
        Ye = i516;
        int i518 = i474 + 44;
        f5 = i518;
        Ze = i517;
        int i519 = i474 + 45;
        f5 = i519;
        af = i518;
        int i520 = i474 + 46;
        f5 = i520;
        bf = i519;
        f5 = i474 + 47;
        cf = i520;
        int i521 = f5;
        int i522 = i521 + 1;
        f5 = i522;
        df = i521;
        int i523 = i521 + 2;
        f5 = i523;
        ef = i522;
        int i524 = i521 + 3;
        f5 = i524;
        ff = i523;
        int i525 = i521 + 4;
        f5 = i525;
        gf = i524;
        int i526 = i521 + 5;
        f5 = i526;
        hf = i525;
        int i527 = i521 + 6;
        f5 = i527;
        jf = i526;
        int i528 = i521 + 7;
        f5 = i528;
        kf = i527;
        int i529 = i521 + 8;
        f5 = i529;
        lf = i528;
        int i530 = i521 + 9;
        f5 = i530;
        mf = i529;
        int i531 = i521 + 10;
        f5 = i531;
        nf = i530;
        int i532 = i521 + 11;
        f5 = i532;
        of = i531;
        int i533 = i521 + 12;
        f5 = i533;
        pf = i532;
        int i534 = i521 + 13;
        f5 = i534;
        qf = i533;
        int i535 = i521 + 14;
        f5 = i535;
        rf = i534;
        int i536 = i521 + 15;
        f5 = i536;
        sf = i535;
        int i537 = i521 + 16;
        f5 = i537;
        tf = i536;
        int i538 = i521 + 17;
        f5 = i538;
        uf = i537;
        int i539 = i521 + 18;
        f5 = i539;
        vf = i538;
        int i540 = i521 + 19;
        f5 = i540;
        wf = i539;
        int i541 = i521 + 20;
        f5 = i541;
        xf = i540;
        int i542 = i521 + 21;
        f5 = i542;
        yf = i541;
        int i543 = i521 + 22;
        f5 = i543;
        zf = i542;
        int i544 = i521 + 23;
        f5 = i544;
        Af = i543;
        int i545 = i521 + 24;
        f5 = i545;
        Bf = i544;
        int i546 = i521 + 25;
        f5 = i546;
        Cf = i545;
        int i547 = i521 + 26;
        f5 = i547;
        Df = i546;
        int i548 = i521 + 27;
        f5 = i548;
        Ef = i547;
        int i549 = i521 + 28;
        f5 = i549;
        Ff = i548;
        int i550 = i521 + 29;
        f5 = i550;
        Gf = i549;
        int i551 = i521 + 30;
        f5 = i551;
        Hf = i550;
        int i552 = i521 + 31;
        f5 = i552;
        If = i551;
        int i553 = i521 + 32;
        f5 = i553;
        Jf = i552;
        int i554 = i521 + 33;
        f5 = i554;
        Kf = i553;
        int i555 = i521 + 34;
        f5 = i555;
        Lf = i554;
        int i556 = i521 + 35;
        f5 = i556;
        Mf = i555;
        int i557 = i521 + 36;
        f5 = i557;
        Nf = i556;
        int i558 = i521 + 37;
        f5 = i558;
        Of = i557;
        int i559 = i521 + 38;
        f5 = i559;
        Pf = i558;
        int i560 = i521 + 39;
        f5 = i560;
        Qf = i559;
        int i561 = i521 + 40;
        f5 = i561;
        Rf = i560;
        int i562 = i521 + 41;
        f5 = i562;
        Sf = i561;
        int i563 = i521 + 42;
        f5 = i563;
        Tf = i562;
        int i564 = i521 + 43;
        f5 = i564;
        Uf = i563;
        int i565 = i521 + 44;
        f5 = i565;
        Vf = i564;
        int i566 = i521 + 45;
        f5 = i566;
        Wf = i565;
        int i567 = i521 + 46;
        f5 = i567;
        Xf = i566;
        f5 = i521 + 47;
        Yf = i567;
        int i568 = f5;
        int i569 = i568 + 1;
        f5 = i569;
        Zf = i568;
        int i570 = i568 + 2;
        f5 = i570;
        ag = i569;
        int i571 = i568 + 3;
        f5 = i571;
        bg = i570;
        int i572 = i568 + 4;
        f5 = i572;
        cg = i571;
        int i573 = i568 + 5;
        f5 = i573;
        dg = i572;
        int i574 = i568 + 6;
        f5 = i574;
        eg = i573;
        int i575 = i568 + 7;
        f5 = i575;
        fg = i574;
        int i576 = i568 + 8;
        f5 = i576;
        gg = i575;
        int i577 = i568 + 9;
        f5 = i577;
        hg = i576;
        int i578 = i568 + 10;
        f5 = i578;
        ig = i577;
        int i579 = i568 + 11;
        f5 = i579;
        jg = i578;
        int i580 = i568 + 12;
        f5 = i580;
        kg = i579;
        int i581 = i568 + 13;
        f5 = i581;
        lg = i580;
        int i582 = i568 + 14;
        f5 = i582;
        mg = i581;
        int i583 = i568 + 15;
        f5 = i583;
        ng = i582;
        int i584 = i568 + 16;
        f5 = i584;
        og = i583;
        int i585 = i568 + 17;
        f5 = i585;
        pg = i584;
        int i586 = i568 + 18;
        f5 = i586;
        qg = i585;
        int i587 = i568 + 19;
        f5 = i587;
        rg = i586;
        int i588 = i568 + 20;
        f5 = i588;
        sg = i587;
        int i589 = i568 + 21;
        f5 = i589;
        tg = i588;
        int i590 = i568 + 22;
        f5 = i590;
        ug = i589;
        int i591 = i568 + 23;
        f5 = i591;
        vg = i590;
        int i592 = i568 + 24;
        f5 = i592;
        wg = i591;
        int i593 = i568 + 25;
        f5 = i593;
        xg = i592;
        int i594 = i568 + 26;
        f5 = i594;
        yg = i593;
        int i595 = i568 + 27;
        f5 = i595;
        zg = i594;
        int i596 = i568 + 28;
        f5 = i596;
        Ag = i595;
        int i597 = i568 + 29;
        f5 = i597;
        Bg = i596;
        int i598 = i568 + 30;
        f5 = i598;
        Cg = i597;
        int i599 = i568 + 31;
        f5 = i599;
        Dg = i598;
        int i600 = i568 + 32;
        f5 = i600;
        Eg = i599;
        int i601 = i568 + 33;
        f5 = i601;
        Fg = i600;
        int i602 = i568 + 34;
        f5 = i602;
        Gg = i601;
        int i603 = i568 + 35;
        f5 = i603;
        Hg = i602;
        int i604 = i568 + 36;
        f5 = i604;
        Ig = i603;
        int i605 = i568 + 37;
        f5 = i605;
        Jg = i604;
        int i606 = i568 + 38;
        f5 = i606;
        Kg = i605;
        int i607 = i568 + 39;
        f5 = i607;
        Lg = i606;
        int i608 = i568 + 40;
        f5 = i608;
        Mg = i607;
        int i609 = i568 + 41;
        f5 = i609;
        Ng = i608;
        int i610 = i568 + 42;
        f5 = i610;
        Og = i609;
        int i611 = i568 + 43;
        f5 = i611;
        Pg = i610;
        int i612 = i568 + 44;
        f5 = i612;
        Qg = i611;
        int i613 = i568 + 45;
        f5 = i613;
        Rg = i612;
        int i614 = i568 + 46;
        f5 = i614;
        Sg = i613;
        f5 = i568 + 47;
        Tg = i614;
        int i615 = f5;
        int i616 = i615 + 1;
        f5 = i616;
        Ug = i615;
        int i617 = i615 + 2;
        f5 = i617;
        Vg = i616;
        int i618 = i615 + 3;
        f5 = i618;
        Wg = i617;
        int i619 = i615 + 4;
        f5 = i619;
        Xg = i618;
        int i620 = i615 + 5;
        f5 = i620;
        Yg = i619;
        int i621 = i615 + 6;
        f5 = i621;
        Zg = i620;
        int i622 = i615 + 7;
        f5 = i622;
        ah = i621;
        int i623 = i615 + 8;
        f5 = i623;
        bh = i622;
        int i624 = i615 + 9;
        f5 = i624;
        ch = i623;
        int i625 = i615 + 10;
        f5 = i625;
        dh = i624;
        int i626 = i615 + 11;
        f5 = i626;
        eh = i625;
        int i627 = i615 + 12;
        f5 = i627;
        fh = i626;
        int i628 = i615 + 13;
        f5 = i628;
        gh = i627;
        int i629 = i615 + 14;
        f5 = i629;
        hh = i628;
        int i630 = i615 + 15;
        f5 = i630;
        ih = i629;
        int i631 = i615 + 16;
        f5 = i631;
        jh = i630;
        int i632 = i615 + 17;
        f5 = i632;
        kh = i631;
        int i633 = i615 + 18;
        f5 = i633;
        lh = i632;
        int i634 = i615 + 19;
        f5 = i634;
        mh = i633;
        int i635 = i615 + 20;
        f5 = i635;
        nh = i634;
        int i636 = i615 + 21;
        f5 = i636;
        oh = i635;
        int i637 = i615 + 22;
        f5 = i637;
        ph = i636;
        int i638 = i615 + 23;
        f5 = i638;
        qh = i637;
        int i639 = i615 + 24;
        f5 = i639;
        rh = i638;
        int i640 = i615 + 25;
        f5 = i640;
        sh = i639;
        int i641 = i615 + 26;
        f5 = i641;
        th = i640;
        int i642 = i615 + 27;
        f5 = i642;
        uh = i641;
        int i643 = i615 + 28;
        f5 = i643;
        vh = i642;
        int i644 = i615 + 29;
        f5 = i644;
        wh = i643;
        int i645 = i615 + 30;
        f5 = i645;
        xh = i644;
        int i646 = i615 + 31;
        f5 = i646;
        yh = i645;
        int i647 = i615 + 32;
        f5 = i647;
        zh = i646;
        int i648 = i615 + 33;
        f5 = i648;
        Ah = i647;
        int i649 = i615 + 34;
        f5 = i649;
        Bh = i648;
        int i650 = i615 + 35;
        f5 = i650;
        Ch = i649;
        int i651 = i615 + 36;
        f5 = i651;
        Dh = i650;
        int i652 = i615 + 37;
        f5 = i652;
        Eh = i651;
        int i653 = i615 + 38;
        f5 = i653;
        Fh = i652;
        int i654 = i615 + 39;
        f5 = i654;
        Gh = i653;
        int i655 = i615 + 40;
        f5 = i655;
        Hh = i654;
        int i656 = i615 + 41;
        f5 = i656;
        Ih = i655;
        int i657 = i615 + 42;
        f5 = i657;
        Jh = i656;
        int i658 = i615 + 43;
        f5 = i658;
        Kh = i657;
        int i659 = i615 + 44;
        f5 = i659;
        Lh = i658;
        int i660 = i615 + 45;
        f5 = i660;
        Mh = i659;
        int i661 = i615 + 46;
        f5 = i661;
        Nh = i660;
        f5 = i615 + 47;
        Oh = i661;
        int i662 = f5;
        int i663 = i662 + 1;
        f5 = i663;
        Ph = i662;
        int i664 = i662 + 2;
        f5 = i664;
        Qh = i663;
        int i665 = i662 + 3;
        f5 = i665;
        Rh = i664;
        int i666 = i662 + 4;
        f5 = i666;
        Sh = i665;
        int i667 = i662 + 5;
        f5 = i667;
        Th = i666;
        int i668 = i662 + 6;
        f5 = i668;
        Uh = i667;
        int i669 = i662 + 7;
        f5 = i669;
        Vh = i668;
        int i670 = i662 + 8;
        f5 = i670;
        Wh = i669;
        int i671 = i662 + 9;
        f5 = i671;
        Xh = i670;
        int i672 = i662 + 10;
        f5 = i672;
        Yh = i671;
        int i673 = i662 + 11;
        f5 = i673;
        Zh = i672;
        int i674 = i662 + 12;
        f5 = i674;
        ai = i673;
        int i675 = i662 + 13;
        f5 = i675;
        bi = i674;
        int i676 = i662 + 14;
        f5 = i676;
        ci = i675;
        int i677 = i662 + 15;
        f5 = i677;
        di = i676;
        int i678 = i662 + 16;
        f5 = i678;
        ei = i677;
        int i679 = i662 + 17;
        f5 = i679;
        fi = i678;
        int i680 = i662 + 18;
        f5 = i680;
        gi = i679;
        int i681 = i662 + 19;
        f5 = i681;
        hi = i680;
        int i682 = i662 + 20;
        f5 = i682;
        ii = i681;
        int i683 = i662 + 21;
        f5 = i683;
        ji = i682;
        int i684 = i662 + 22;
        f5 = i684;
        ki = i683;
        int i685 = i662 + 23;
        f5 = i685;
        li = i684;
        int i686 = i662 + 24;
        f5 = i686;
        mi = i685;
        int i687 = i662 + 25;
        f5 = i687;
        ni = i686;
        int i688 = i662 + 26;
        f5 = i688;
        oi = i687;
        int i689 = i662 + 27;
        f5 = i689;
        pi = i688;
        int i690 = i662 + 28;
        f5 = i690;
        qi = i689;
        int i691 = i662 + 29;
        f5 = i691;
        ri = i690;
        int i692 = i662 + 30;
        f5 = i692;
        si = i691;
        int i693 = i662 + 31;
        f5 = i693;
        ti = i692;
        int i694 = i662 + 32;
        f5 = i694;
        ui = i693;
        int i695 = i662 + 33;
        f5 = i695;
        vi = i694;
        int i696 = i662 + 34;
        f5 = i696;
        wi = i695;
        int i697 = i662 + 35;
        f5 = i697;
        xi = i696;
        int i698 = i662 + 36;
        f5 = i698;
        yi = i697;
        int i699 = i662 + 37;
        f5 = i699;
        zi = i698;
        int i700 = i662 + 38;
        f5 = i700;
        Ai = i699;
        int i701 = i662 + 39;
        f5 = i701;
        Bi = i700;
        int i702 = i662 + 40;
        f5 = i702;
        Ci = i701;
        int i703 = i662 + 41;
        f5 = i703;
        Di = i702;
        int i704 = i662 + 42;
        f5 = i704;
        Ei = i703;
        int i705 = i662 + 43;
        f5 = i705;
        Fi = i704;
        int i706 = i662 + 44;
        f5 = i706;
        Gi = i705;
        int i707 = i662 + 45;
        f5 = i707;
        Hi = i706;
        int i708 = i662 + 46;
        f5 = i708;
        Ii = i707;
        f5 = i662 + 47;
        Ji = i708;
        int i709 = f5;
        int i710 = i709 + 1;
        f5 = i710;
        Ki = i709;
        int i711 = i709 + 2;
        f5 = i711;
        Li = i710;
        int i712 = i709 + 3;
        f5 = i712;
        Mi = i711;
        int i713 = i709 + 4;
        f5 = i713;
        Ni = i712;
        int i714 = i709 + 5;
        f5 = i714;
        Oi = i713;
        int i715 = i709 + 6;
        f5 = i715;
        Pi = i714;
        int i716 = i709 + 7;
        f5 = i716;
        Qi = i715;
        int i717 = i709 + 8;
        f5 = i717;
        Ri = i716;
        int i718 = i709 + 9;
        f5 = i718;
        Si = i717;
        int i719 = i709 + 10;
        f5 = i719;
        Ti = i718;
        int i720 = i709 + 11;
        f5 = i720;
        Ui = i719;
        int i721 = i709 + 12;
        f5 = i721;
        Vi = i720;
        int i722 = i709 + 13;
        f5 = i722;
        Wi = i721;
        int i723 = i709 + 14;
        f5 = i723;
        Xi = i722;
        int i724 = i709 + 15;
        f5 = i724;
        Yi = i723;
        int i725 = i709 + 16;
        f5 = i725;
        Zi = i724;
        int i726 = i709 + 17;
        f5 = i726;
        aj = i725;
        int i727 = i709 + 18;
        f5 = i727;
        bj = i726;
        int i728 = i709 + 19;
        f5 = i728;
        cj = i727;
        int i729 = i709 + 20;
        f5 = i729;
        dj = i728;
        int i730 = i709 + 21;
        f5 = i730;
        ej = i729;
        int i731 = i709 + 22;
        f5 = i731;
        fj = i730;
        int i732 = i709 + 23;
        f5 = i732;
        gj = i731;
        int i733 = i709 + 24;
        f5 = i733;
        hj = i732;
        int i734 = i709 + 25;
        f5 = i734;
        ij = i733;
        int i735 = i709 + 26;
        f5 = i735;
        jj = i734;
        int i736 = i709 + 27;
        f5 = i736;
        kj = i735;
        int i737 = i709 + 28;
        f5 = i737;
        lj = i736;
        int i738 = i709 + 29;
        f5 = i738;
        mj = i737;
        int i739 = i709 + 30;
        f5 = i739;
        nj = i738;
        int i740 = i709 + 31;
        f5 = i740;
        oj = i739;
        int i741 = i709 + 32;
        f5 = i741;
        pj = i740;
        int i742 = i709 + 33;
        f5 = i742;
        qj = i741;
        int i743 = i709 + 34;
        f5 = i743;
        rj = i742;
        int i744 = i709 + 35;
        f5 = i744;
        sj = i743;
        int i745 = i709 + 36;
        f5 = i745;
        tj = i744;
        int i746 = i709 + 37;
        f5 = i746;
        uj = i745;
        int i747 = i709 + 38;
        f5 = i747;
        vj = i746;
        int i748 = i709 + 39;
        f5 = i748;
        wj = i747;
        int i749 = i709 + 40;
        f5 = i749;
        xj = i748;
        int i750 = i709 + 41;
        f5 = i750;
        yj = i749;
        int i751 = i709 + 42;
        f5 = i751;
        zj = i750;
        int i752 = i709 + 43;
        f5 = i752;
        Aj = i751;
        int i753 = i709 + 44;
        f5 = i753;
        Bj = i752;
        int i754 = i709 + 45;
        f5 = i754;
        Cj = i753;
        int i755 = i709 + 46;
        f5 = i755;
        Dj = i754;
        f5 = i709 + 47;
        Ej = i755;
        int i756 = f5;
        int i757 = i756 + 1;
        f5 = i757;
        Fj = i756;
        int i758 = i756 + 2;
        f5 = i758;
        Gj = i757;
        int i759 = i756 + 3;
        f5 = i759;
        Hj = i758;
        int i760 = i756 + 4;
        f5 = i760;
        Ij = i759;
        int i761 = i756 + 5;
        f5 = i761;
        Jj = i760;
        int i762 = i756 + 6;
        f5 = i762;
        Kj = i761;
        int i763 = i756 + 7;
        f5 = i763;
        Lj = i762;
        int i764 = i756 + 8;
        f5 = i764;
        Mj = i763;
        int i765 = i756 + 9;
        f5 = i765;
        Nj = i764;
        int i766 = i756 + 10;
        f5 = i766;
        Oj = i765;
        int i767 = i756 + 11;
        f5 = i767;
        Pj = i766;
        int i768 = i756 + 12;
        f5 = i768;
        Qj = i767;
        int i769 = i756 + 13;
        f5 = i769;
        Rj = i768;
        int i770 = i756 + 14;
        f5 = i770;
        Sj = i769;
        int i771 = i756 + 15;
        f5 = i771;
        Tj = i770;
        int i772 = i756 + 16;
        f5 = i772;
        Uj = i771;
        int i773 = i756 + 17;
        f5 = i773;
        Vj = i772;
        int i774 = i756 + 18;
        f5 = i774;
        Wj = i773;
        int i775 = i756 + 19;
        f5 = i775;
        Xj = i774;
        int i776 = i756 + 20;
        f5 = i776;
        Yj = i775;
        int i777 = i756 + 21;
        f5 = i777;
        Zj = i776;
        int i778 = i756 + 22;
        f5 = i778;
        ak = i777;
        int i779 = i756 + 23;
        f5 = i779;
        bk = i778;
        int i780 = i756 + 24;
        f5 = i780;
        ck = i779;
        int i781 = i756 + 25;
        f5 = i781;
        dk = i780;
        int i782 = i756 + 26;
        f5 = i782;
        ek = i781;
        int i783 = i756 + 27;
        f5 = i783;
        fk = i782;
        int i784 = i756 + 28;
        f5 = i784;
        gk = i783;
        int i785 = i756 + 29;
        f5 = i785;
        hk = i784;
        int i786 = i756 + 30;
        f5 = i786;
        ik = i785;
        int i787 = i756 + 31;
        f5 = i787;
        jk = i786;
        int i788 = i756 + 32;
        f5 = i788;
        kk = i787;
        int i789 = i756 + 33;
        f5 = i789;
        lk = i788;
        int i790 = i756 + 34;
        f5 = i790;
        mk = i789;
        int i791 = i756 + 35;
        f5 = i791;
        nk = i790;
        int i792 = i756 + 36;
        f5 = i792;
        ok = i791;
        int i793 = i756 + 37;
        f5 = i793;
        pk = i792;
        qk = new int[]{i784, i785, i786, i787, i788, i789, i790, i791, i792};
        int i794 = i756 + 38;
        f5 = i794;
        rk = i793;
        int i795 = i756 + 39;
        f5 = i795;
        sk = i794;
        int i796 = i756 + 40;
        f5 = i796;
        tk = i795;
        int i797 = i756 + 41;
        f5 = i797;
        uk = i796;
        int i798 = i756 + 42;
        f5 = i798;
        vk = i797;
        int i799 = i756 + 43;
        f5 = i799;
        wk = i798;
        int i800 = i756 + 44;
        f5 = i800;
        xk = i799;
        int i801 = i756 + 45;
        f5 = i801;
        yk = i800;
        f5 = i756 + 46;
        zk = i801;
        int i802 = f5;
        int i803 = i802 + 1;
        f5 = i803;
        Ak = i802;
        int i804 = i802 + 2;
        f5 = i804;
        Bk = i803;
        int i805 = i802 + 3;
        f5 = i805;
        Ck = i804;
        int i806 = i802 + 4;
        f5 = i806;
        Dk = i805;
        int i807 = i802 + 5;
        f5 = i807;
        Ek = i806;
        int i808 = i802 + 6;
        f5 = i808;
        Fk = i807;
        int i809 = i802 + 7;
        f5 = i809;
        Gk = i808;
        int i810 = i802 + 8;
        f5 = i810;
        Hk = i809;
        int i811 = i802 + 9;
        f5 = i811;
        Ik = i810;
        int i812 = i802 + 10;
        f5 = i812;
        Jk = i811;
        int i813 = i802 + 11;
        f5 = i813;
        Kk = i812;
        int i814 = i802 + 12;
        f5 = i814;
        Lk = i813;
        int i815 = i802 + 13;
        f5 = i815;
        Mk = i814;
        int i816 = i802 + 14;
        f5 = i816;
        Nk = i815;
        int i817 = i802 + 15;
        f5 = i817;
        Ok = i816;
        int i818 = i802 + 16;
        f5 = i818;
        Pk = i817;
        int i819 = i802 + 17;
        f5 = i819;
        Qk = i818;
        int i820 = i802 + 18;
        f5 = i820;
        Rk = i819;
        int i821 = i802 + 19;
        f5 = i821;
        Sk = i820;
        int i822 = i802 + 20;
        f5 = i822;
        Tk = i821;
        int i823 = i802 + 21;
        f5 = i823;
        Uk = i822;
        int i824 = i802 + 22;
        f5 = i824;
        Vk = i823;
        int i825 = i802 + 23;
        f5 = i825;
        Wk = i824;
        int i826 = i802 + 24;
        f5 = i826;
        Xk = i825;
        int i827 = i802 + 25;
        f5 = i827;
        Yk = i826;
        int i828 = i802 + 26;
        f5 = i828;
        Zk = i827;
        int i829 = i802 + 27;
        f5 = i829;
        al = i828;
        int i830 = i802 + 28;
        f5 = i830;
        bl = i829;
        int i831 = i802 + 29;
        f5 = i831;
        cl = i830;
        int i832 = i802 + 30;
        f5 = i832;
        dl = i831;
        int i833 = i802 + 31;
        f5 = i833;
        el = i832;
        int i834 = i802 + 32;
        f5 = i834;
        fl = i833;
        int i835 = i802 + 33;
        f5 = i835;
        gl = i834;
        int i836 = i802 + 34;
        f5 = i836;
        hl = i835;
        int i837 = i802 + 35;
        f5 = i837;
        il = i836;
        int i838 = i802 + 36;
        f5 = i838;
        jl = i837;
        int i839 = i802 + 37;
        f5 = i839;
        kl = i838;
        int i840 = i802 + 38;
        f5 = i840;
        ll = i839;
        int i841 = i802 + 39;
        f5 = i841;
        ml = i840;
        int i842 = i802 + 40;
        f5 = i842;
        nl = i841;
        int i843 = i802 + 41;
        f5 = i843;
        ol = i842;
        int i844 = i802 + 42;
        f5 = i844;
        pl = i843;
        int i845 = i802 + 43;
        f5 = i845;
        ql = i844;
        int i846 = i802 + 44;
        f5 = i846;
        rl = i845;
        int i847 = i802 + 45;
        f5 = i847;
        sl = i846;
        int i848 = i802 + 46;
        f5 = i848;
        tl = i847;
        f5 = i802 + 47;
        ul = i848;
        int i849 = f5;
        int i850 = i849 + 1;
        f5 = i850;
        vl = i849;
        wl = new int[]{i839};
        int i851 = i849 + 2;
        f5 = i851;
        xl = i850;
        int i852 = i849 + 3;
        f5 = i852;
        yl = i851;
        int i853 = i849 + 4;
        f5 = i853;
        zl = i852;
        int i854 = i849 + 5;
        f5 = i854;
        Al = i853;
        int i855 = i849 + 6;
        f5 = i855;
        Bl = i854;
        int i856 = i849 + 7;
        f5 = i856;
        Cl = i855;
        int i857 = i849 + 8;
        f5 = i857;
        Dl = i856;
        int i858 = i849 + 9;
        f5 = i858;
        El = i857;
        int i859 = i849 + 10;
        f5 = i859;
        Fl = i858;
        int i860 = i849 + 11;
        f5 = i860;
        Gl = i859;
        int i861 = i849 + 12;
        f5 = i861;
        Hl = i860;
        int i862 = i849 + 13;
        f5 = i862;
        Il = i861;
        int i863 = i849 + 14;
        f5 = i863;
        Jl = i862;
        int i864 = i849 + 15;
        f5 = i864;
        Kl = i863;
        int i865 = i849 + 16;
        f5 = i865;
        Ll = i864;
        int i866 = i849 + 17;
        f5 = i866;
        Ml = i865;
        int i867 = i849 + 18;
        f5 = i867;
        Nl = i866;
        int i868 = i849 + 19;
        f5 = i868;
        Ol = i867;
        int i869 = i849 + 20;
        f5 = i869;
        Pl = i868;
        int i870 = i849 + 21;
        f5 = i870;
        Ql = i869;
        int i871 = i849 + 22;
        f5 = i871;
        Rl = i870;
        int i872 = i849 + 23;
        f5 = i872;
        Sl = i871;
        int i873 = i849 + 24;
        f5 = i873;
        Tl = i872;
        int i874 = i849 + 25;
        f5 = i874;
        Ul = i873;
        int i875 = i849 + 26;
        f5 = i875;
        Vl = i874;
        int i876 = i849 + 27;
        f5 = i876;
        Wl = i875;
        int i877 = i849 + 28;
        f5 = i877;
        Xl = i876;
        int i878 = i849 + 29;
        f5 = i878;
        Yl = i877;
        int i879 = i849 + 30;
        f5 = i879;
        Zl = i878;
        f5 = i849 + 31;
        am = i879;
        bm = new HashMap();
        cm = new HashMap();
        dm = new HashMap();
        em = new HashMap();
        SparseIntArray sparseIntArray = new SparseIntArray();
        gm = sparseIntArray;
        hm = new HashSet();
        mm = new ThreadLocal();
        nm = new ThreadLocal();
        om = new ThreadLocal();
        pm = new ThreadLocal();
        qm = new ThreadLocal();
        fm = j9f.b();
        int i880 = d6;
        sparseIntArray.put(i857, i880);
        int i881 = a7;
        sparseIntArray.put(i858, i881);
        sparseIntArray.put(i860, i881);
        sparseIntArray.put(zj, Ri);
        sparseIntArray.put(Bj, q7);
        sparseIntArray.put(ab, tc);
        int i882 = Di;
        sparseIntArray.put(i859, i882);
        sparseIntArray.put(Ei, i882);
        sparseIntArray.put(b6, i881);
        int i883 = c6;
        int i884 = z6;
        sparseIntArray.put(i883, i884);
        sparseIntArray.put(Jd, Fi);
        int i885 = Kd;
        int i886 = Rb;
        sparseIntArray.put(i885, i886);
        sparseIntArray.put(Sb, i886);
        sparseIntArray.put(ce, ee);
        sparseIntArray.put(de, fe);
        sparseIntArray.put(Jj, Ij);
        sparseIntArray.put(me, le);
        sparseIntArray.put(oc, nc);
        sparseIntArray.put(Af, Hf);
        sparseIntArray.put(fj, cj);
        sparseIntArray.put(Li, i882);
        sparseIntArray.put(f7, i884);
        sparseIntArray.put(ld, ra);
        sparseIntArray.put(ua, i880);
        sparseIntArray.put(Gb, rb);
        sparseIntArray.put(md, Uc);
        sparseIntArray.put(Hb, sb);
        SparseIntArray sparseIntArray2 = gm;
        sparseIntArray2.put(M5, i881);
        sparseIntArray2.put(N5, I9);
        sparseIntArray2.put(Si, O9);
        sparseIntArray2.put(Ai, i881);
        sparseIntArray2.put(oa, ka);
        sparseIntArray2.put(T8, n6);
        int i887 = u6;
        int i888 = I6;
        sparseIntArray2.put(i887, i888);
        sparseIntArray2.put(v6, i888);
        sparseIntArray2.put(uj, hg);
        int i889 = vj;
        int i890 = gg;
        sparseIntArray2.put(i889, i890);
        sparseIntArray2.put(wj, i890);
        int i891 = e6;
        int i892 = d6;
        sparseIntArray2.put(i891, i892);
        sparseIntArray2.put(f6, i892);
        sparseIntArray2.put(O6, M6);
        sparseIntArray2.put(P6, N6);
        sparseIntArray2.put(Q6, i892);
        sparseIntArray2.put(R6, i892);
        sparseIntArray2.put(g6, i892);
        sparseIntArray2.put(H7, B7);
        sparseIntArray2.put(I7, C7);
        int i893 = S6;
        int i894 = i6;
        sparseIntArray2.put(i893, i894);
        sparseIntArray2.put(T6, i894);
        sparseIntArray2.put(j6, i894);
        int i895 = Ff;
        int i896 = Ef;
        sparseIntArray2.put(i895, i896);
        sparseIntArray2.put(Bf, i896);
        sparseIntArray2.put(Mf, q6);
        sparseIntArray2.put(If, Gf);
        int i897 = xj;
        int i898 = Hf;
        sparseIntArray2.put(i897, i898);
        sparseIntArray2.put(yj, Fj);
        sparseIntArray2.put(O5, i898);
        sparseIntArray2.put(P5, i896);
        SparseIntArray sparseIntArray3 = gm;
        sparseIntArray3.put(Q5, i896);
        int i899 = R5;
        int i900 = G6;
        sparseIntArray3.put(i899, i900);
        sparseIntArray3.put(ob, of);
        sparseIntArray3.put(pb, i900);
        int i901 = S5;
        int i902 = B5;
        sparseIntArray3.put(i901, i902);
        sparseIntArray3.put(T5, i902);
        sparseIntArray3.put(U5, C5);
        sparseIntArray3.put(V5, Cf);
        sparseIntArray3.put(M8, s8);
        int i903 = N8;
        int i904 = t8;
        sparseIntArray3.put(i903, i904);
        sparseIntArray3.put(O8, v8);
        sparseIntArray3.put(P8, i900);
        sparseIntArray3.put(Q8, C8);
        sparseIntArray3.put(R8, D8);
        int i905 = i9;
        int i906 = g9;
        sparseIntArray3.put(i905, i906);
        int i907 = m9;
        int i908 = k9;
        sparseIntArray3.put(i907, i908);
        sparseIntArray3.put(Y8, X8);
        sparseIntArray3.put(l9, i908);
        sparseIntArray3.put(n9, i908);
        sparseIntArray3.put(h9, i906);
        int i909 = M7;
        int i910 = V8;
        sparseIntArray3.put(i909, i910);
        int i911 = c9;
        int i912 = P9;
        sparseIntArray3.put(i911, i912);
        sparseIntArray3.put(d9, i910);
        int i913 = e9;
        int i914 = O9;
        sparseIntArray3.put(i913, i914);
        sparseIntArray3.put(f9, i914);
        sparseIntArray3.put(F8, J5);
        sparseIntArray3.put(j7, i910);
        int i915 = pa;
        int i916 = B8;
        sparseIntArray3.put(i915, i916);
        int i917 = qa;
        int i918 = sj;
        sparseIntArray3.put(i917, i918);
        sparseIntArray3.put(zb, i918);
        SparseIntArray sparseIntArray4 = gm;
        int i919 = I8;
        int i920 = A8;
        sparseIntArray4.put(i919, i920);
        sparseIntArray4.put(J8, i916);
        sparseIntArray4.put(K8, i920);
        sparseIntArray4.put(L8, i904);
        sparseIntArray4.put(qi, h8);
        sparseIntArray4.put(M9, e8);
        sparseIntArray4.put(Dc, Ce);
        sparseIntArray4.put(H8, a7);
        int i921 = aa;
        int i922 = j5;
        sparseIntArray4.put(i921, i922);
        sparseIntArray4.put(ba, wd);
        sparseIntArray4.put(ca, i922);
        sparseIntArray4.put(da, c7);
        sparseIntArray4.put(S8, s8);
        sparseIntArray4.put(v9, u9);
        sparseIntArray4.put(Cb, Ab);
        sparseIntArray4.put(Db, Bb);
        sparseIntArray4.put(R9, i910);
        sparseIntArray4.put(S9, i912);
        sparseIntArray4.put(N7, K7);
        sparseIntArray4.put(Gi, Fi);
        int i923 = W5;
        int i924 = Hj;
        sparseIntArray4.put(i923, i924);
        sparseIntArray4.put(X5, i924);
        sparseIntArray4.put(jj, i922);
        int i925 = kj;
        int i926 = t6;
        sparseIntArray4.put(i925, i926);
        sparseIntArray4.put(lj, h5);
        sparseIntArray4.put(mj, i5);
        sparseIntArray4.put(dj, i926);
        sparseIntArray4.put(gj, w6);
        int i927 = Mc;
        int i928 = De;
        sparseIntArray4.put(i927, i928);
        SparseIntArray sparseIntArray5 = gm;
        sparseIntArray5.put(lg, i928);
        int i929 = mg;
        sparseIntArray5.put(i929, Ne);
        sparseIntArray5.put(Nc, i929);
        int i930 = ea;
        int i931 = na;
        sparseIntArray5.put(i930, i931);
        sparseIntArray5.put(fa, i931);
        int i932 = ga;
        int i933 = ka;
        sparseIntArray5.put(i932, i933);
        sparseIntArray5.put(ha, i933);
        sparseIntArray5.put(og, S5);
        sparseIntArray5.put(W9, B5);
        sparseIntArray5.put(o7, m6);
        sparseIntArray5.put(ti, y6);
        int i934 = ui;
        int i935 = L6;
        sparseIntArray5.put(i934, i935);
        sparseIntArray5.put(vi, i935);
        sparseIntArray5.put(wi, i6);
        sparseIntArray5.put(ma, la);
        int i936 = Gd;
        int i937 = l8;
        sparseIntArray5.put(i936, i937);
        sparseIntArray5.put(Qc, i937);
        sparseIntArray5.put(fc, jc);
        sparseIntArray5.put(gc, ec);
        int i938 = z7;
        int i939 = d6;
        sparseIntArray5.put(i938, i939);
        int i940 = Y5;
        int i941 = O7;
        sparseIntArray5.put(i940, i941);
        sparseIntArray5.put(rk, Ze);
        sparseIntArray5.put(Jc, Ec);
        sparseIntArray5.put(wk, rb);
        sparseIntArray5.put(xk, Wc);
        int i942 = tk;
        sparseIntArray5.put(i942, Bd);
        sparseIntArray5.put(sk, Ob);
        sparseIntArray5.put(uk, i939);
        SparseIntArray sparseIntArray6 = gm;
        sparseIntArray6.put(vk, i939);
        sparseIntArray6.put(Z5, Yh);
        sparseIntArray6.put(Sk, U8);
        sparseIntArray6.put(Tk, g9);
        sparseIntArray6.put(L7, K7);
        sparseIntArray6.put(V7, i941);
        sparseIntArray6.put(W7, P7);
        sparseIntArray6.put(X7, Q7);
        sparseIntArray6.put(Y7, R7);
        sparseIntArray6.put(Z7, S7);
        sparseIntArray6.put(a8, T7);
        sparseIntArray6.put(b8, U7);
        sparseIntArray6.put(r9, q9);
        sparseIntArray6.put(ck, mk);
        sparseIntArray6.put(Wj, ik);
        sparseIntArray6.put(Yj, lk);
        sparseIntArray6.put(ak, hk);
        sparseIntArray6.put(Zj, nk);
        int i943 = ek;
        int i944 = ok;
        sparseIntArray6.put(i943, i944);
        sparseIntArray6.put(dk, i944);
        sparseIntArray6.put(fk, pk);
        int i945 = lb;
        int i946 = a7;
        sparseIntArray6.put(i945, i946);
        sparseIntArray6.put(mb, i942);
        int i947 = ei;
        sparseIntArray6.put(i947, e7);
        int i948 = fi;
        int i949 = d7;
        sparseIntArray6.put(i948, i949);
        sparseIntArray6.put(gl, i947);
        int i950 = hl;
        int i951 = fl;
        sparseIntArray6.put(i950, i951);
        SparseIntArray sparseIntArray7 = gm;
        sparseIntArray7.put(il, i948);
        sparseIntArray7.put(jl, i948);
        sparseIntArray7.put(nl, i951);
        int i952 = Kl;
        int i953 = G6;
        sparseIntArray7.put(i952, i953);
        sparseIntArray7.put(Jl, i946);
        sparseIntArray7.put(Il, i953);
        sparseIntArray7.put(Ll, Oe);
        sparseIntArray7.put(Ml, Le);
        int i954 = Nl;
        int i955 = h5;
        sparseIntArray7.put(i954, i955);
        sparseIntArray7.put(Ol, i955);
        int i956 = Pl;
        int i957 = Pe;
        sparseIntArray7.put(i956, i957);
        sparseIntArray7.put(Ql, i957);
        sparseIntArray7.put(Rl, i953);
        sparseIntArray7.put(A8, i953);
        sparseIntArray7.put(Vl, i953);
        sparseIntArray7.put(ki, i953);
        sparseIntArray7.put(Wl, i957);
        int i958 = Xl;
        sparseIntArray7.put(i958, q6);
        sparseIntArray7.put(Yl, i5);
        sparseIntArray7.put(Zl, i949);
        sparseIntArray7.put(am, jk);
        sparseIntArray7.put(rg, Vc);
        int i959 = sg;
        int i960 = Di;
        sparseIntArray7.put(i959, i960);
        int i961 = tg;
        int i962 = Fi;
        sparseIntArray7.put(i961, i962);
        int i963 = ug;
        int i964 = Hi;
        sparseIntArray7.put(i963, i964);
        int i965 = xg;
        int i966 = i8;
        sparseIntArray7.put(i965, i966);
        int i967 = Ag;
        int i968 = l8;
        sparseIntArray7.put(i967, i968);
        sparseIntArray7.put(Dg, i958);
        sparseIntArray7.put(Gg, Wc);
        sparseIntArray7.put(Hg, i960);
        sparseIntArray7.put(Ig, i962);
        sparseIntArray7.put(Jg, i964);
        sparseIntArray7.put(Mg, i966);
        sparseIntArray7.put(Pg, i968);
        gm.put(Sg, i958);
        int i969 = 0;
        while (true) {
            int[] iArr = p8;
            if (i969 >= iArr.length) {
                break;
            }
            hm.add(Integer.valueOf(iArr[i969]));
            i969++;
        }
        int i970 = 0;
        while (true) {
            int[] iArr2 = q8;
            if (i970 >= iArr2.length) {
                break;
            }
            hm.add(Integer.valueOf(iArr2[i970]));
            i970++;
        }
        int i971 = 0;
        while (true) {
            int[] iArr3 = r8;
            if (i971 >= iArr3.length) {
                break;
            }
            hm.add(Integer.valueOf(iArr3[i971]));
            i971++;
        }
        int i972 = 0;
        while (true) {
            int[] iArr4 = qk;
            int length = iArr4.length;
            hashSet = hm;
            if (i972 >= length) {
                break;
            }
            hashSet.add(Integer.valueOf(iArr4[i972]));
            i972++;
        }
        hashSet.add(Integer.valueOf(ja));
        hashSet.add(Integer.valueOf(Wj));
        hashSet.add(Integer.valueOf(Xj));
        hashSet.add(Integer.valueOf(Yj));
        hashSet.add(Integer.valueOf(Zj));
        hashSet.add(Integer.valueOf(ak));
        hashSet.add(Integer.valueOf(bk));
        hashSet.add(Integer.valueOf(ck));
        hashSet.add(Integer.valueOf(dk));
        hashSet.add(Integer.valueOf(el));
        hashSet.add(Integer.valueOf(gl));
        hashSet.add(Integer.valueOf(hl));
        hashSet.add(Integer.valueOf(il));
        hashSet.add(Integer.valueOf(jl));
        hashSet.add(Integer.valueOf(kl));
        hashSet.add(Integer.valueOf(ml));
        hashSet.add(Integer.valueOf(nl));
        hashSet.add(Integer.valueOf(ol));
        hashSet.add(Integer.valueOf(pl));
        hashSet.add(Integer.valueOf(ql));
        hashSet.add(Integer.valueOf(rl));
        hashSet.add(Integer.valueOf(sl));
        hashSet.add(Integer.valueOf(tl));
        hashSet.add(Integer.valueOf(ul));
        hashSet.add(Integer.valueOf(vl));
        hashSet.add(Integer.valueOf(lh));
        hashSet.add(Integer.valueOf(uh));
        hashSet.add(Integer.valueOf(vh));
        hashSet.add(Integer.valueOf(wh));
        hashSet.add(Integer.valueOf(Hh));
        hashSet.add(Integer.valueOf(Fh));
        hashSet.add(Integer.valueOf(Gh));
        hashSet.add(Integer.valueOf(kh));
        hashSet.add(Integer.valueOf(Eh));
        hashSet.add(Integer.valueOf(mh));
        hashSet.add(Integer.valueOf(nh));
        hashSet.add(Integer.valueOf(oh));
        hashSet.add(Integer.valueOf(ph));
        hashSet.add(Integer.valueOf(qh));
        hashSet.add(Integer.valueOf(rh));
        hashSet.add(Integer.valueOf(sh));
        hashSet.add(Integer.valueOf(th));
        hashSet.add(Integer.valueOf(Dh));
        hashSet.add(Integer.valueOf(zh));
        hashSet.add(Integer.valueOf(Ah));
        hashSet.add(Integer.valueOf(Bh));
        hashSet.add(Integer.valueOf(Ch));
        hashSet.add(Integer.valueOf(xh));
        hashSet.add(Integer.valueOf(yh));
        HashSet hashSet2 = hm;
        hashSet2.add(Integer.valueOf(Yg));
        hashSet2.add(Integer.valueOf(Zg));
        hashSet2.add(Integer.valueOf(ah));
        hashSet2.add(Integer.valueOf(bh));
        hashSet2.add(Integer.valueOf(Vg));
        hashSet2.add(Integer.valueOf(Wg));
        hashSet2.add(Integer.valueOf(Xg));
        hashSet2.add(Integer.valueOf(hh));
        hashSet2.add(Integer.valueOf(gh));
        hashSet2.add(Integer.valueOf(dh));
        hashSet2.add(Integer.valueOf(ch));
        hashSet2.add(Integer.valueOf(ih));
        hashSet2.add(Integer.valueOf(eh));
        hashSet2.add(Integer.valueOf(fh));
        hashSet2.add(Integer.valueOf(Tg));
        hashSet2.add(Integer.valueOf(Ug));
        hashSet2.add(Integer.valueOf(jh));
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
        hashSet2.add(Integer.valueOf(Yh));
        hashSet2.add(Integer.valueOf(Zh));
        hashSet2.add(Integer.valueOf(ai));
        hashSet2.add(Integer.valueOf(bi));
        hashSet2.add(Integer.valueOf(ci));
        hashSet2.add(Integer.valueOf(di));
        hashSet2.add(Integer.valueOf(zk));
        hashSet2.add(Integer.valueOf(Ak));
        hashSet2.add(Integer.valueOf(Bk));
        hashSet2.add(Integer.valueOf(Ck));
        hashSet2.add(Integer.valueOf(Dk));
        hashSet2.add(Integer.valueOf(Ek));
        hashSet2.add(Integer.valueOf(Fk));
        hashSet2.add(Integer.valueOf(Gk));
        hashSet2.add(Integer.valueOf(Hk));
        hashSet2.add(Integer.valueOf(Jk));
        HashSet hashSet3 = hm;
        hashSet3.add(Integer.valueOf(Kk));
        hashSet3.add(Integer.valueOf(Lk));
        hashSet3.add(Integer.valueOf(Wk));
        hashSet3.add(Integer.valueOf(Xk));
        hashSet3.add(Integer.valueOf(Yk));
        hashSet3.add(Integer.valueOf(Zk));
        hashSet3.add(Integer.valueOf(al));
        hashSet3.add(Integer.valueOf(bl));
        ArrayList arrayList = new ArrayList();
        F = arrayList;
        G = new ArrayList();
        HashMap hashMap = new HashMap();
        H = hashMap;
        im = new SparseIntArray();
        jm = new SparseIntArray();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        iwb iwbVar6 = new iwb();
        iwbVar6.a = "Blue";
        iwbVar6.d = "bluebubbles.attheme";
        iwbVar6.M = -6963476;
        iwbVar6.R = -1;
        iwbVar6.S = -3086593;
        iwbVar6.T = true;
        iwbVar6.Z = n;
        iwbVar6.W = (byte) 1;
        iwbVar6.t(new int[]{-10972987, -14444461, -3252606, -8428605, -14380627, -14050257, -7842636, -13464881, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-4660851, -328756, -1572, -4108434, -3031781, -1335, -198952, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -853047, -264993, 0, 0, -135756, -198730, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, -2104672, -937328, -2637335, -2639714, -1270157, -3428124, -6570777, -7223828, -6567550, -1793599, -1855875, -4674838, -1336199, -2900876, -6247730}, new int[]{0, -4532067, -1257580, -1524266, -1646910, -1519483, -1324823, -4138509, -4202516, -2040429, -1458474, -1256030, -3814930, -1000039, -1450082, -3485987}, new int[]{0, -1909081, -1592444, -2969879, -2439762, -1137033, -2119471, -6962197, -4857383, -4270699, -3364639, -2117514, -5000734, -1598028, -2045813, -5853742}, new int[]{0, -6371440, -1319256, -1258616, -1712961, -1186647, -1193816, -4467224, -4203544, -3023977, -1061929, -1255788, -2113811, -806526, -1715305, -3485976}, new int[]{99, 9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "lp0prF8ISFAEAAAA_p385_CvG0w", "heptcj-hSVACAAAAC9RrMzOa-cs", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "dhf9pceaQVACAAAAbzdVo4SCiZA", "Ujx2TFcJSVACAAAARJ4vLa50MkM", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{0, ru7.J2, 45, 0, 45, ru7.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 52, 46, 57, 45, 64, 52, 35, 36, 41, 50, 50, 35, 38, 37, 30});
        J1(iwbVar6);
        L = iwbVar6;
        K = iwbVar6;
        arrayList.add(iwbVar6);
        hashMap.put("Blue", iwbVar6);
        iwb iwbVar7 = new iwb();
        iwbVar7.a = "Dark Blue";
        iwbVar7.d = "darkblue.attheme";
        iwbVar7.M = -10523006;
        iwbVar7.R = -9009508;
        iwbVar7.S = -8214301;
        iwbVar7.W = (byte) 3;
        iwbVar7.t(new int[]{-7177260, -9860357, -14440464, -8687151, -9848491, -14053142, -9403671, -10044691, -13203974, -12138259, -10179489, -1344335, -1142742, -6127120, -2931932, -1131212, -8417365, -13270557}, new int[]{-6464359, -10267323, -13532789, -5413850, -11898828, -13410942, -13215889, -10914461, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-10465880, -9937588, -14983040, -6736562, -14197445, -13534568, -13144441, -10587280, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-14213586, -15263198, -16310753, -15724781, -15853551, -16051428, -14868183, -14668758, -15854566, -15326427, -15327979, -14411490, -14345453, -14738135, -14543346, -14212843, -15263205, -15854566}, new int[]{-15659501, -14277074, -15459034, -14542297, -14735336, -15129808, -15591910, -15459810, -15260623, -15853800, -15259879, -14477540, -14674936, -15461604, -13820650, -15067635, -14605528, -15260623}, new int[]{-13951445, -15395557, -15985382, -15855853, -16050417, -15525854, -15260627, -15327189, -15788258, -14799314, -15458796, -13952727, -13754603, -14081231, -14478324, -14081004, -15197667, -15788258}, new int[]{-15330777, -15066858, -15915220, -14213847, -15262439, -15260879, -15657695, -16443625, -15459285, -15589601, -14932454, -14740451, -15002870, -15264997, -13821660, -14805234, -14605784, -15459285}, new int[]{11, 12, 13, 14, 15, 16, 17, 18, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new String[]{"O-wmAfBPSFADAAAA4zINVfD_bro", "RepJ5uE_SVABAAAAr4d0YhgB850", "dk_wwlghOFACAAAAfz9xrxi6euw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "kO4jyq55SFABAAAA0WEpcLfahXk", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "CJNyxPMgSVAEAAAAvW9sMwc51cw", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "9GcNVISdSVADAAAAUcw5BYjELW4", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "9ShF73d1MFIIAAAAjWnm8_ZMe8Q", "3rX-PaKbSFACAAAAEiHNvcEm6X4", "dk_wwlghOFACAAAAfz9xrxi6euw", "fqv01SQemVIBAAAApND8LDRUhRU"}, new int[]{ru7.B3, 45, ru7.B3, ru7.S1, 45, ru7.B3, 45, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{40, 40, 31, 50, 25, 34, 35, 35, 38, 29, 24, 34, 34, 31, 29, 37, 21, 38});
        J1(iwbVar7);
        arrayList.add(iwbVar7);
        J = iwbVar7;
        hashMap.put("Dark Blue", iwbVar7);
        iwb iwbVar8 = new iwb();
        iwbVar8.a = "Arctic Blue";
        iwbVar8.d = "arctic.attheme";
        iwbVar8.M = -1971728;
        iwbVar8.R = -1;
        iwbVar8.S = -9657877;
        iwbVar8.W = (byte) 5;
        iwbVar8.t(new int[]{-12537374, -12472227, -3240928, -11033621, -2194124, -3382903, -13332245, -12342073, -11359164, -3317869, -2981834, -8165684, -3256745, -2904512, -8681301}, new int[]{-13525046, -14113959, -7579073, -13597229, -3581840, -8883763, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-11616542, -9716647, -6400452, -12008744, -2592697, -4297041, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-3808528, -2433367, -2700891, -1838093, -1120848, -1712148, -2037779, -4202261, -4005713, -1058332, -925763, -1975316, -1189672, -1318451, -2302235}, new int[]{-1510157, -4398164, -1647697, -3610898, -1130838, -1980692, -4270093, -4202261, -3415654, -1259815, -1521765, -4341268, -1127744, -1318219, -3945761}, new int[]{-4924688, -3283031, -1523567, -2494477, -1126510, -595210, -2037517, -3478548, -4661623, -927514, -796762, -2696971, -1188403, -1319735, -1577487}, new int[]{-3149585, -5714021, -1978209, -4925720, -1134713, -1718833, -3613709, -5317397, -3218014, -999207, -2116466, -4343054, -931397, -1583186, -3815718}, new int[]{9, 10, 11, 12, 13, 14, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"MIo6r0qGSFAFAAAAtL8TsDzNX60", "dhf9pceaQVACAAAAbzdVo4SCiZA", "fqv01SQemVIBAAAApND8LDRUhRU", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "fqv01SQemVIBAAAApND8LDRUhRU", "RepJ5uE_SVABAAAAr4d0YhgB850", "PllZ-bf_SFAEAAAA8crRfwZiDNg", "pgJfpFNRSFABAAAACDT8s5sEjfc", "ptuUd96JSFACAAAATobI23sPpz0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "JqSUrO0-mFIBAAAAWwTvLzoWGQI", "9iklpvIPQVABAAAAORQXKur_Eyc", "F5oWoCs7QFACAAAAgf2bD_mg8Bw"}, new int[]{ru7.l5, ru7.l5, ru7.B3, ru7.l5, 0, ru7.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{50, 50, 58, 47, 46, 50, 49, 46, 51, 50, 49, 34, 54, 50, 40});
        J1(iwbVar8);
        arrayList.add(iwbVar8);
        hashMap.put("Arctic Blue", iwbVar8);
        iwb iwbVar9 = new iwb();
        iwbVar9.a = "Day";
        iwbVar9.d = "day.attheme";
        iwbVar9.M = -1;
        iwbVar9.R = -1315084;
        iwbVar9.S = -8604930;
        iwbVar9.W = (byte) 2;
        iwbVar9.t(new int[]{-11099447, -3379581, -3109305, -3382174, -7963438, -11759137, -11029287, -11226775, -2506945, -3382174, -3379581, -6587438, -2649788, -8681301}, new int[]{-10125092, -9671214, -3451775, -3978678, -10711329, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-12664362, -3642988, -2383569, -3109317, -11422261, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, null, null, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"", "", "", "", "", "", "", "", "", "", "", "", "", ""}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        J1(iwbVar9);
        arrayList.add(iwbVar9);
        hashMap.put("Day", iwbVar9);
        iwb iwbVar10 = new iwb();
        iwbVar10.a = "Night";
        iwbVar10.d = "night.attheme";
        iwbVar10.M = -11315623;
        iwbVar10.R = -9143676;
        iwbVar10.S = -9067802;
        iwbVar10.W = (byte) 4;
        iwbVar10.t(new int[]{-9781697, -7505693, -2204034, -10913816, -2375398, -12678921, -11881005, -11880383, -2534026, -1934037, -7115558, -3128522, -1528292, -8812381}, new int[]{-7712108, -4953061, -5288081, -14258547, -9154889, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-9939525, -5948598, -10335844, -13659747, -14054507, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{-15330532, -14806760, -15791344, -16184308, -16313063, -15921641, -15656164, -15986420, -15856883, -14871025, -16185078, -14937584, -14869736, -15855598}, new int[]{-14673881, -15724781, -15002342, -15458526, -15987697, -16184820, -16118258, -16250616, -15067624, -15527923, -14804447, -15790836, -15987960, -16316665}, new int[]{-15856877, -14608861, -15528430, -15921391, -15722209, -15197144, -15458015, -15591406, -15528431, -15068401, -16053749, -15594229, -15395825, -15724012}, new int[]{-14804694, -15658986, -14609382, -15656421, -16118509, -15855854, -16315381, -16052981, -14544354, -15791092, -15659241, -16316922, -15988214, -16185077}, new int[]{9, 10, 11, 12, 13, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new String[]{"YIxYGEALQVADAAAAA3QbEH0AowY", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "O-wmAfBPSFADAAAA4zINVfD_bro", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "-Xc-np9y2VMCAAAARKr0yNNPYW0", "fqv01SQemVIBAAAApND8LDRUhRU", "F5oWoCs7QFACAAAAgf2bD_mg8Bw", "ptuUd96JSFACAAAATobI23sPpz0", "p-pXcflrmFIBAAAAvXYQk-mCwZU", "Nl8Pg2rBQVACAAAA25Lxtb8SDp0", "dhf9pceaQVACAAAAbzdVo4SCiZA", "9GcNVISdSVADAAAAUcw5BYjELW4", "9LW_RcoOSVACAAAAFTk3DTyXN-M", "dk_wwlghOFACAAAAfz9xrxi6euw"}, new int[]{45, ru7.S1, 0, ru7.J2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{34, 47, 52, 48, 54, 50, 37, 56, 48, 49, 40, 64, 38, 48});
        J1(iwbVar10);
        arrayList.add(iwbVar10);
        hashMap.put("Night", iwbVar10);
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
                    iwb f10 = iwb.f(str2);
                    if (f10 != null) {
                        G.add(f10);
                        F.add(f10);
                        H.put(f10.k(), f10);
                    }
                }
                y1(true, true);
                sharedPreferences.edit().remove("themes").commit();
            }
        } else {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i974 = 0; i974 < jSONArray.length(); i974++) {
                    iwb e10 = iwb.e(jSONArray.getJSONObject(i974));
                    if (e10 != null) {
                        G.add(e10);
                        F.add(e10);
                        H.put(e10.k(), e10);
                        e10.q(sharedPreferences);
                    }
                }
            } catch (Exception e11) {
                lf4.f(e11);
            }
        }
        Collections.sort(F, new ama((byte) 10));
        SharedPreferences e12 = li7.e1();
        try {
            HashMap hashMap2 = H;
            iwb iwbVar11 = (iwb) hashMap2.get("Dark Blue");
            String string3 = e12.getString("theme", null);
            if ("Default".equals(string3)) {
                iwbVar = (iwb) hashMap2.get("Blue");
                iwbVar.Z = n;
            } else if ("Dark".equals(string3)) {
                iwbVar11.Z = 9;
                iwbVar = iwbVar11;
            } else if (string3 != null) {
                iwbVar = (iwb) hashMap2.get(string3);
                if (iwbVar != null && !sharedPreferences.contains("lastDayTheme")) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString("lastDayTheme", iwbVar.k());
                    edit.commit();
                }
            } else {
                iwbVar = null;
            }
            String string4 = e12.getString("nighttheme", null);
            if ("Default".equals(string4)) {
                iwbVar = (iwb) hashMap2.get("Blue");
                iwbVar.Z = n;
            } else if ("Dark".equals(string4)) {
                J = iwbVar11;
                iwbVar11.Z = 9;
            } else if (string4 != null && (iwbVar2 = (iwb) hashMap2.get(string4)) != null) {
                J = iwbVar2;
            }
            if (J != null && !sharedPreferences.contains("lastDarkTheme")) {
                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                edit2.putString("lastDarkTheme", J.k());
                edit2.commit();
            }
            Iterator it3 = hashMap2.values().iterator();
            SharedPreferences.Editor editor5 = null;
            SharedPreferences.Editor editor6 = null;
            while (it3.hasNext()) {
                iwb iwbVar12 = (iwb) it3.next();
                if (iwbVar12.d == null || iwbVar12.Y == 0) {
                    iwbVar4 = iwbVar;
                    it = it3;
                    editor5 = editor5;
                    editor6 = editor6;
                } else {
                    String string5 = sharedPreferences.getString("accents_" + iwbVar12.d, str);
                    iwbVar12.Z = sharedPreferences.getInt("accent_current_" + iwbVar12.d, iwbVar12.T ? n : (byte) 0);
                    ArrayList arrayList2 = new ArrayList();
                    if (TextUtils.isEmpty(string5)) {
                        it = it3;
                        editor = editor5;
                        iwbVar4 = iwbVar;
                        editor2 = editor6;
                        String str3 = "accent_for_" + iwbVar12.d;
                        int i975 = e12.getInt(str3, 0);
                        if (i975 != 0) {
                            if (editor == null) {
                                editor5 = e12.edit();
                                editor6 = sharedPreferences.edit();
                            } else {
                                editor5 = editor;
                                editor6 = editor2;
                            }
                            editor5.remove(str3);
                            int size = iwbVar12.c0.size();
                            int i976 = 0;
                            while (true) {
                                if (i976 >= size) {
                                    hwb hwbVar = new hwb();
                                    hwbVar.a = 100;
                                    hwbVar.c = i975;
                                    hwbVar.b = iwbVar12;
                                    iwbVar12.b0.put(100, hwbVar);
                                    arrayList2.add(0, hwbVar);
                                    iwbVar12.Z = 100;
                                    iwbVar12.g0 = 101;
                                    SerializedData serializedData = new SerializedData(72);
                                    serializedData.writeInt32(9);
                                    serializedData.writeInt32(1);
                                    serializedData.writeInt32(hwbVar.a);
                                    serializedData.writeInt32(hwbVar.c);
                                    serializedData.writeInt32(hwbVar.e);
                                    serializedData.writeInt32(hwbVar.f);
                                    serializedData.writeInt32(hwbVar.g);
                                    serializedData.writeInt32(hwbVar.h);
                                    serializedData.writeBool(hwbVar.i);
                                    serializedData.writeInt64(hwbVar.j);
                                    serializedData.writeInt64(hwbVar.k);
                                    serializedData.writeInt64(hwbVar.l);
                                    serializedData.writeInt64(hwbVar.m);
                                    serializedData.writeInt32(hwbVar.n);
                                    serializedData.writeInt64(0L);
                                    serializedData.writeDouble(hwbVar.p);
                                    serializedData.writeBool(hwbVar.q);
                                    serializedData.writeString(hwbVar.o);
                                    serializedData.writeBool(false);
                                    i12 = 3;
                                    editor6.putString("accents_" + iwbVar12.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                                    break;
                                }
                                hwb hwbVar2 = (hwb) iwbVar12.c0.get(i976);
                                if (hwbVar2.c == i975) {
                                    iwbVar12.Z = hwbVar2.a;
                                    i12 = 3;
                                    break;
                                }
                                i976++;
                            }
                            editor6.putInt("accent_current_" + iwbVar12.d, iwbVar12.Z);
                            if (!arrayList2.isEmpty()) {
                                iwbVar12.c0.addAll(0, arrayList2);
                                J1(iwbVar12);
                            }
                            sparseArray = iwbVar12.b0;
                            if (sparseArray != null && sparseArray.get(iwbVar12.Z) == null) {
                                iwbVar12.Z = !iwbVar12.T ? n : (byte) 0;
                            }
                            iwbVar12.q(sharedPreferences);
                            i11 = iwbVar12.i(false);
                            if (i11 == null) {
                                iwbVar12.j0 = i11.y;
                            }
                        } else {
                            i12 = 3;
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
                                    hwb hwbVar3 = new hwb();
                                    hwbVar3.a = serializedData2.readInt32(z12);
                                    hwbVar3.c = serializedData2.readInt32(z12);
                                    if (readInt32 >= 9) {
                                        hwbVar3.d = serializedData2.readInt32(z12);
                                    }
                                    hwbVar3.b = iwbVar12;
                                    hwbVar3.e = serializedData2.readInt32(true);
                                    hwbVar3.f = serializedData2.readInt32(true);
                                    if (readInt32 >= 7) {
                                        hwbVar3.g = serializedData2.readInt32(true);
                                        hwbVar3.h = serializedData2.readInt32(true);
                                    }
                                    if (readInt32 >= 8) {
                                        z11 = true;
                                        hwbVar3.i = serializedData2.readBool(true);
                                    } else {
                                        z11 = true;
                                    }
                                    if (readInt32 >= 3) {
                                        it2 = it3;
                                        editor3 = editor5;
                                        hwbVar3.j = serializedData2.readInt64(z11);
                                    } else {
                                        it2 = it3;
                                        editor3 = editor5;
                                        hwbVar3.j = serializedData2.readInt32(z11);
                                    }
                                    if (readInt32 >= 2) {
                                        hwbVar3.k = serializedData2.readInt64(z11);
                                    } else {
                                        hwbVar3.k = serializedData2.readInt32(z11);
                                    }
                                    ?? r11 = z11;
                                    if (readInt32 >= 6) {
                                        hwbVar3.l = serializedData2.readInt64(z11);
                                        hwbVar3.m = serializedData2.readInt64(z11);
                                        r11 = 1;
                                    }
                                    if (readInt32 >= r11) {
                                        hwbVar3.n = serializedData2.readInt32(r11);
                                    }
                                    if (readInt32 >= 4) {
                                        serializedData2.readInt64(r11);
                                        hwbVar3.p = (float) serializedData2.readDouble(r11);
                                        hwbVar3.q = serializedData2.readBool(r11);
                                        i10 = 5;
                                        if (readInt32 >= 5) {
                                            hwbVar3.o = serializedData2.readString(r11);
                                        }
                                        if (readInt32 >= i10 && serializedData2.readBool(true)) {
                                            hwbVar3.t = serializedData2.readInt32(true);
                                            hwbVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                        }
                                        tL_theme = hwbVar3.r;
                                        if (tL_theme != null) {
                                            hwbVar3.z = tL_theme.isDefault;
                                        }
                                        iwbVar12.b0.put(hwbVar3.a, hwbVar3);
                                        tL_theme2 = hwbVar3.r;
                                        if (tL_theme2 == null) {
                                            iwbVar5 = iwbVar;
                                            editor4 = editor6;
                                            iwbVar12.d0.put(tL_theme2.id, hwbVar3);
                                        } else {
                                            iwbVar5 = iwbVar;
                                            editor4 = editor6;
                                        }
                                        arrayList2.add(hwbVar3);
                                        iwbVar12.g0 = Math.max(iwbVar12.g0, hwbVar3.a);
                                        i977++;
                                        it3 = it2;
                                        iwbVar = iwbVar5;
                                        editor5 = editor3;
                                        editor6 = editor4;
                                        i12 = 3;
                                        z12 = true;
                                    }
                                    i10 = 5;
                                    if (readInt32 >= i10) {
                                        hwbVar3.t = serializedData2.readInt32(true);
                                        hwbVar3.r = TLRPC.Theme.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                                    }
                                    tL_theme = hwbVar3.r;
                                    if (tL_theme != null) {
                                    }
                                    iwbVar12.b0.put(hwbVar3.a, hwbVar3);
                                    tL_theme2 = hwbVar3.r;
                                    if (tL_theme2 == null) {
                                    }
                                    arrayList2.add(hwbVar3);
                                    iwbVar12.g0 = Math.max(iwbVar12.g0, hwbVar3.a);
                                    i977++;
                                    it3 = it2;
                                    iwbVar = iwbVar5;
                                    editor5 = editor3;
                                    editor6 = editor4;
                                    i12 = 3;
                                    z12 = true;
                                } finally {
                                }
                            }
                            it = it3;
                            editor = editor5;
                            iwbVar4 = iwbVar;
                            editor2 = editor6;
                        } catch (Throwable th2) {
                            lf4.f(th2);
                            throw new RuntimeException(th2);
                        }
                    }
                    editor5 = editor;
                    editor6 = editor2;
                    if (!arrayList2.isEmpty()) {
                    }
                    sparseArray = iwbVar12.b0;
                    if (sparseArray != null) {
                        iwbVar12.Z = !iwbVar12.T ? n : (byte) 0;
                    }
                    iwbVar12.q(sharedPreferences);
                    i11 = iwbVar12.i(false);
                    if (i11 == null) {
                    }
                }
                it3 = it;
                str = null;
                iwbVar = iwbVar4;
            }
            SharedPreferences.Editor editor7 = editor5;
            iwb iwbVar13 = iwbVar;
            SharedPreferences.Editor editor8 = editor6;
            if (editor7 != null) {
                editor7.commit();
                editor8.commit();
            }
            if (Build.VERSION.SDK_INT < 29) {
                i12 = 0;
            }
            o = e12.getInt("selectedAutoNightType", i12);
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
            if (iwbVar13 == null) {
                iwbVar3 = L;
            } else {
                K = iwbVar13;
                iwbVar3 = iwbVar13;
            }
            if (e12.contains("overrideThemeWallpaper") || e12.contains("selectedBackground2")) {
                boolean z13 = e12.getBoolean("overrideThemeWallpaper", false);
                long j12 = e12.getLong("selectedBackground2", 1000001L);
                if (j12 == -1 || (z13 && j12 != -2 && j12 != 1000001)) {
                    dwb dwbVar = new dwb();
                    dwbVar.d = e12.getInt("selectedColor", 0);
                    dwbVar.c = e12.getString("selectedBackgroundSlug", "");
                    if (j12 < -100 || j12 > -1 || dwbVar.d == 0) {
                        dwbVar.a = "wallpaper.jpg";
                        dwbVar.b = "wallpaper_original.jpg";
                    } else {
                        dwbVar.c = "c";
                        dwbVar.a = "";
                        dwbVar.b = "";
                    }
                    dwbVar.e = e12.getInt("selectedGradientColor", 0);
                    dwbVar.f = e12.getInt("selectedGradientColor2", 0);
                    dwbVar.g = e12.getInt("selectedGradientColor3", 0);
                    dwbVar.h = e12.getInt("selectedGradientRotation", 45);
                    dwbVar.i = e12.getBoolean("selectedBackgroundBlurred", false);
                    dwbVar.j = e12.getBoolean("selectedBackgroundMotion", false);
                    dwbVar.k = e12.getFloat("selectedIntensity", 0.5f);
                    K.v(dwbVar);
                    if (o != 0) {
                        J.v(dwbVar);
                    }
                }
                e12.edit().remove("overrideThemeWallpaper").remove("selectedBackground2").commit();
            }
            if (s1() == 2) {
                iwbVar3 = J;
                z10 = true;
            } else {
                z10 = false;
            }
            t(iwbVar3, false, z10);
            am.f3(new km6((byte) 5));
            wm = new vvb();
            xm = new int[2];
            Bm = new HashSet();
            Dm = new Paint(1);
            Paint paint = new Paint(1);
            Em = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            Paint paint2 = new Paint();
            Fm = paint2;
            paint2.setColor(-65536);
            new Paint().setColor(-16776961);
            new Paint().setColor(1073807104);
            new Paint().setColor(-1342112000);
            Paint paint3 = new Paint();
            Gm = paint3;
            paint3.setColor(-65536);
            paint3.setStrokeWidth(2.0f);
            Paint.Style style = Paint.Style.STROKE;
            paint3.setStyle(style);
            Paint paint4 = new Paint();
            Hm = paint4;
            paint4.setColor(-16711936);
            paint4.setStrokeWidth(2.0f);
            paint4.setStyle(style);
        } catch (Exception e13) {
            lf4.f(e13);
            xpb.f(e13);
        }
    }

    public static void A() {
        if (o != 2) {
            if (k) {
                k = false;
                am.r(m);
            }
            if (j) {
                j = false;
                am.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(wm, f);
                g = false;
                if (o21.a) {
                    lf4.b("light sensor unregistered");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r2 <= 31) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        jwb.s1 = org.telegram.messenger.a.b.getResources().getDrawable(org.telegram.messenger.beta.R.drawable.newyear);
        jwb.D1 = -am.M(3.0f);
        jwb.E1 = -am.M(-7.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r2 == 1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable A0() {
        if (System.currentTimeMillis() - F1 >= 60000) {
            F1 = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i10 = calendar.get(2);
            int i11 = calendar.get(5);
            calendar.get(12);
            int i12 = calendar.get(11);
            if (i10 == 0 && i11 == 1 && i12 <= 23) {
                G1 = true;
            } else {
                G1 = false;
            }
            if (s1 == null) {
                if (i10 == 11) {
                    boolean z10 = o21.a;
                    if (i11 >= 31) {
                    }
                }
                if (i10 == 0) {
                }
            }
        }
        return s1;
    }

    public static void A1(int i10, int i11, boolean z10) {
        int i12 = s8;
        int i13 = a7;
        int i14 = He;
        int i15 = Ge;
        int i16 = Fe;
        int i17 = Ee;
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == d6 || i10 == i13 || i10 == i12 || i10 == M8) {
            i11 |= -16777216;
        }
        SparseIntArray sparseIntArray = jm;
        if (z10) {
            sparseIntArray.delete(i10);
        } else {
            sparseIntArray.put(i10, i11);
        }
        if (i10 == yd) {
            g(d0);
            return;
        }
        if (i10 == cd || i10 == dd) {
            h();
            return;
        }
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == Ie) {
            u1(true);
            return;
        }
        int i18 = ru7.w4;
        if (i10 == i12) {
            ru7.e().k(i18, new Object[0]);
        } else {
            if (i10 != i13 || Build.VERSION.SDK_INT < 26) {
                return;
            }
            ru7.e().k(i18, new Object[0]);
        }
    }

    public static int B(iwb iwbVar, int i10, int i11) {
        int i12;
        if (i10 == 0 || (i12 = iwbVar.Y) == 0 || i10 == i12 || (iwbVar.T && iwbVar.Z == n)) {
            return i11;
        }
        float[] O02 = O0(3);
        float[] O03 = O0(4);
        Color.colorToHSV(iwbVar.Y, O02);
        Color.colorToHSV(i10, O03);
        return D(O02, O03, i11, iwbVar.o(), i11);
    }

    public static String B0() {
        iwb iwbVar = J;
        if (iwbVar == null) {
            return "";
        }
        String l10 = iwbVar.l();
        return l10.toLowerCase().endsWith(".attheme") ? l10.substring(0, l10.lastIndexOf(46)) : l10;
    }

    public static void B1(Drawable drawable, int i10, boolean z10) {
        if (drawable instanceof zo2) {
            Drawable drawable2 = z10 ? ((zo2) drawable).b : ((zo2) drawable).a;
            if (drawable2 instanceof ColorDrawable) {
                ((ColorDrawable) drawable2).setColor(i10);
            } else {
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public static int C(boolean z10, int i10, int i11, int i12, int i13) {
        float[] O02 = O0(3);
        float[] O03 = O0(4);
        Color.colorToHSV(i10, O02);
        Color.colorToHSV(i11, O03);
        return D(O02, O03, i12, z10, i13);
    }

    public static iwb C0() {
        iwb iwbVar = K;
        return iwbVar != null ? iwbVar : L;
    }

    public static void C1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof jab) {
            ((jab) drawable).b(i10);
            return;
        }
        if (drawable instanceof tn7) {
            ((tn7) drawable).a(i10);
            return;
        }
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof m1a) {
            ((m1a) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static int D(float[] fArr, float[] fArr2, int i10, boolean z10, int i11) {
        float[] fArr3 = vm;
        if (fArr3 == null) {
            fArr3 = new float[3];
            vm = fArr3;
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
        float B10 = am.B(i10);
        float B11 = am.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float d10 = xz6.d(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * d10);
        int green = (int) (Color.green(HSVToColor) * d10);
        int blue = (int) (Color.blue(HSVToColor) * d10);
        return Color.argb(Color.alpha(HSVToColor), red < 0 ? 0 : Math.min(red, ru7.d4), green < 0 ? 0 : Math.min(green, ru7.d4), blue >= 0 ? Math.min(blue, ru7.d4) : 0);
    }

    public static int D0(int i10) {
        int indexOfKey = im.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = im.valueAt(indexOfKey);
        hwb i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] O02 = O0(1);
        float[] O03 = O0(2);
        Color.colorToHSV(I.Y, O02);
        Color.colorToHSV(i11.c, O03);
        return D(O02, O03, valueAt, I.o(), valueAt);
    }

    public static void D1(int i10, Drawable drawable) {
        C1(x0(null, i10, false), drawable);
    }

    public static void E(boolean z10) {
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
                am.r(m);
            }
            if (j) {
                j = false;
                am.r(l);
            }
        }
        A();
        int s12 = s1();
        if (s12 != 0) {
            l(s12 == 2);
        }
        if (z10) {
            i = 0L;
        }
    }

    public static int E0(int i10) {
        int i11 = fm[i10];
        if (i11 != 0) {
            return i11;
        }
        int i12 = gm.get(i10, -1);
        return i12 != -1 ? E0(i12) : ((i10 >= qb && i10 < xb) || i10 == D9 || i10 == N9 || i10 == E9 || i10 == Ge || i10 == He) ? 0 : -65536;
    }

    public static void E1(Drawable drawable, int i10, boolean z10) {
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

    public static void F(boolean z10) {
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                int i11 = 0;
                while (i11 < 2) {
                    iwb iwbVar = i11 == 0 ? K : J;
                    if (iwbVar != null && djc.h(iwbVar.F).o()) {
                        hwb i12 = iwbVar.i(false);
                        TLRPC.TL_theme tL_theme = iwbVar.G;
                        if (tL_theme != null) {
                            i10 = iwbVar.F;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = djc.t0;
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
                            ConnectionsManager.getInstance(i10).sendRequest(gettheme, new fv8(i12, iwbVar, tL_theme, (byte) 27));
                        }
                    }
                    i11++;
                }
            }
        }
    }

    public static q F0() {
        q qVar = rm;
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q();
        rm = qVar2;
        return qVar2;
    }

    public static void F1(pg0 pg0Var, float f10, float f11, float f12, float f13) {
        if (zr8.A(pg0Var)) {
            int numberOfLayers = pg0Var.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = pg0Var.getDrawable(i10);
                if (drawable instanceof fwb) {
                    fwb fwbVar = (fwb) drawable;
                    float[] fArr = fwbVar.b;
                    float M10 = am.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = am.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = am.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = am.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    fwbVar.c = true;
                    fwbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static void G(SparseIntArray sparseIntArray, iwb iwbVar) {
        if (iwbVar == null || iwbVar.k0 != -1) {
            return;
        }
        int i10 = d6;
        if (vo2.h(vo2.f(0.5f, H0(sparseIntArray, i10), H0(sparseIntArray, i10))) < 0.5d) {
            iwbVar.k0 = 1;
        } else {
            iwbVar.k0 = 0;
        }
    }

    public static int G0(int i10) {
        return x0(null, i10, true);
    }

    public static void G1(pg0 pg0Var, int i10, int i11) {
        if (zr8.A(pg0Var)) {
            int numberOfLayers = pg0Var.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = pg0Var.getDrawable(i12);
                if (drawable instanceof fwb) {
                    fwb fwbVar = (fwb) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = fwbVar.b;
                    float M10 = am.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = am.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    fwbVar.c = true;
                    fwbVar.invalidateSelf();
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
    public static ao2 H(iwb iwbVar, dwb dwbVar, SparseIntArray sparseIntArray, String str, String str2, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13, TLRPC.Document document, boolean z14) {
        int width;
        int height;
        Bitmap n12;
        Bitmap bitmap;
        boolean z15;
        String str3;
        Bitmap bitmap2;
        ao2 ao2Var = new ao2((byte) 14, false);
        Bitmap bitmap3 = null;
        ao2Var.b = z14 ? null : d0;
        byte b10 = 1;
        boolean z16 = (!z11 || z12) && dwbVar != null;
        if (dwbVar != null) {
            ao2Var.d = Boolean.valueOf(dwbVar.j);
            ao2Var.e = Boolean.valueOf((dwbVar.d == 0 || "d".equals(dwbVar.c) || "c".equals(dwbVar.c)) ? false : true);
        } else {
            ao2Var.d = Boolean.valueOf(iwbVar.n);
            ao2Var.e = Boolean.valueOf(iwbVar.r != 0);
        }
        if (!z16) {
            int i13 = z10 ? 0 : sparseIntArray.get(Ee);
            int i14 = sparseIntArray.get(He);
            int i15 = sparseIntArray.get(Ge);
            int i16 = sparseIntArray.get(Fe);
            if (i13 != 0) {
                sparseIntArray.get(Ie, -1);
                if (TextUtils.isEmpty(str)) {
                    str3 = str;
                } else {
                    str3 = str;
                    try {
                        bitmap2 = m0(str3, document, !z14);
                    } catch (Throwable th2) {
                        lf4.g(th2, true);
                    }
                    boolean z17 = (i16 == 0 && i16 != i13) || i15 != 0;
                    if (bitmap2 == null || z17) {
                        xm7 xm7Var = new xm7(false, i13, i16, i15, i14);
                        xm7Var.u(i11, bitmap2);
                        if (bitmap2 != null) {
                            xm7Var.v(xm7Var.e());
                        }
                        xm7Var.w(i12);
                        ao2Var.b = xm7Var;
                    } else {
                        ao2Var.b = new ColorDrawable(i13);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        ao2Var.d = Boolean.valueOf(z13);
                        ao2Var.e = Boolean.TRUE;
                    }
                    ao2Var.f = Boolean.TRUE;
                }
                bitmap2 = null;
                if (i16 == 0) {
                }
                if (bitmap2 == null) {
                }
                xm7 xm7Var2 = new xm7(false, i13, i16, i15, i14);
                xm7Var2.u(i11, bitmap2);
                if (bitmap2 != null) {
                }
                xm7Var2.w(i12);
                ao2Var.b = xm7Var2;
                if (!TextUtils.isEmpty(str3)) {
                }
                ao2Var.f = Boolean.TRUE;
            } else if (str2 != null) {
                try {
                    Bitmap n13 = n1(new FileInputStream(a4d.d(str2)), 0);
                    if (n13 != null) {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(n13);
                        ao2Var.b = bitmapDrawable;
                        ao2Var.c = bitmapDrawable;
                        ao2Var.f = Boolean.TRUE;
                    }
                } catch (Exception e10) {
                    lf4.g(e10, true);
                }
            } else if (i10 > 0 && (iwbVar.b != null || iwbVar.d != null)) {
                try {
                    String str4 = iwbVar.d;
                    Bitmap n14 = n1(new FileInputStream(str4 != null ? p0(str4) : new File(iwbVar.b)), i10);
                    if (n14 != null) {
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(n14);
                        d0 = bitmapDrawable2;
                        ao2Var.c = bitmapDrawable2;
                        ao2Var.b = bitmapDrawable2;
                        bitmapDrawable2.setFilterBitmap(true);
                        ao2Var.f = Boolean.TRUE;
                    }
                } catch (Throwable th3) {
                    lf4.g(th3, true);
                }
            }
        }
        if (((Drawable) ao2Var.b) == null) {
            int i17 = dwbVar != null ? dwbVar.d : 0;
            if (dwbVar != null) {
                if (!"d".equals(dwbVar.c)) {
                    if (!"c".equals(dwbVar.c) || dwbVar.e != 0) {
                        if (i17 != 0) {
                            boolean z18 = (dwbVar.e == 0 || dwbVar.f == 0) ? false : true;
                            if (((Boolean) ao2Var.e).booleanValue()) {
                                boolean z19 = !z14;
                                String str5 = dwbVar.c;
                                if (!TextUtils.isEmpty(str5)) {
                                    u3d d10 = i4d.d(str5);
                                    if (d10 != null) {
                                        bitmap = d10.a;
                                        File e11 = (((Boolean) ao2Var.e).booleanValue() || TextUtils.isEmpty(dwbVar.a)) ? null : a4d.e(dwbVar.a);
                                        if (bitmap == null) {
                                            if (e11 != null) {
                                                e11.delete();
                                            }
                                        } else if (e11 != null && e11.exists()) {
                                            Bitmap n15 = n1(new FileInputStream(e11), 0);
                                            if (z18) {
                                                z15 = n15 != null;
                                                bitmap = n15;
                                            } else {
                                                z15 = false;
                                                bitmap3 = n15;
                                            }
                                            if (bitmap3 != null) {
                                                BitmapDrawable bitmapDrawable3 = new BitmapDrawable(bitmap3);
                                                ao2Var.b = bitmapDrawable3;
                                                bitmapDrawable3.setFilterBitmap(true);
                                                ao2Var.f = Boolean.TRUE;
                                            } else if (bitmap == null && dwbVar.e == 0) {
                                                ao2Var.b = new ColorDrawable(i17);
                                            } else {
                                                xm7 xm7Var3 = new xm7(false, dwbVar.d, dwbVar.e, dwbVar.f, dwbVar.g);
                                                xm7Var3.w(i12);
                                                if (bitmap != null) {
                                                    xm7Var3.u((int) (dwbVar.k * 100.0f), bitmap);
                                                    if (!z15) {
                                                        xm7Var3.v(xm7Var3.e());
                                                    }
                                                    ao2Var.f = Boolean.TRUE;
                                                }
                                                ao2Var.b = xm7Var3;
                                            }
                                        }
                                        z15 = false;
                                        if (bitmap3 != null) {
                                        }
                                    } else {
                                        int i18 = djc.t0;
                                        tvb tvbVar = new tvb(z19, str5, b10);
                                        dr3 dr3Var = g4d.e;
                                        am.f3(new o1c(i18, (Object) str5, (Object) tvbVar, (byte) 8));
                                    }
                                }
                            }
                            bitmap = null;
                            if (((Boolean) ao2Var.e).booleanValue()) {
                            }
                            if (bitmap == null) {
                            }
                            z15 = false;
                            if (bitmap3 != null) {
                            }
                        } else {
                            File e12 = a4d.e(dwbVar.a);
                            if (e12.exists() && (n12 = n1(new FileInputStream(e12), 0)) != null) {
                                BitmapDrawable bitmapDrawable4 = new BitmapDrawable(n12);
                                ao2Var.b = bitmapDrawable4;
                                bitmapDrawable4.setFilterBitmap(true);
                                ao2Var.f = Boolean.TRUE;
                            }
                            if (((Drawable) ao2Var.b) == null) {
                                ao2Var.b = R(0, 0);
                                ao2Var.f = Boolean.FALSE;
                            }
                        }
                    }
                    if (((Drawable) ao2Var.b) == null) {
                        if (i17 == 0) {
                            i17 = -2693905;
                        }
                        ao2Var.b = new ColorDrawable(i17);
                    }
                }
            }
            ao2Var.b = R(0, 0);
            ao2Var.f = Boolean.FALSE;
            if (((Drawable) ao2Var.b) == null) {
            }
        }
        if (!ae6.e(32)) {
            Drawable drawable = (Drawable) ao2Var.b;
            if (drawable instanceof xm7) {
                xm7 xm7Var4 = (xm7) drawable;
                Bitmap bitmap4 = xm7Var4.t;
                if (bitmap4 == null) {
                    Point point = am.q;
                    width = Math.min(point.x, point.y);
                    height = Math.max(point.x, point.y);
                } else {
                    width = bitmap4.getWidth();
                    height = xm7Var4.t.getHeight();
                }
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                ((Drawable) ao2Var.b).setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                ((Drawable) ao2Var.b).draw(canvas);
                ao2Var.b = new BitmapDrawable(createBitmap);
            }
        }
        return ao2Var;
    }

    public static int H0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : fm[i10];
    }

    public static boolean H1(Drawable drawable, int i10, boolean z10) {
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

    public static ao2 I(iwb iwbVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        float f10;
        float f11;
        boolean z11 = iwbVar.T && iwbVar.Z == n;
        hwb i11 = iwbVar.i(false);
        String str2 = i11 != null ? i11.o : null;
        boolean z12 = i11 != null && i11.q;
        dwb dwbVar = iwbVar.j0;
        if (dwbVar != null) {
            f11 = dwbVar.k;
        } else {
            if (i11 == null) {
                f10 = iwbVar.E;
                return H(iwbVar, dwbVar, sparseIntArray, str2, str, im.get(g5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
            }
            f11 = i11.p;
        }
        f10 = f11 * 100.0f;
        return H(iwbVar, dwbVar, sparseIntArray, str2, str, im.get(g5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static pg0 I0(int i10, int i11) {
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, b0(i10, -1));
    }

    public static void I1(iwb iwbVar, hwb hwbVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        if (tL_theme != null) {
            TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (iwbVar == null) {
                    String q02 = q0(themeSettings);
                    if (q02 == null || (iwbVar = (iwb) hashMap.get(q02)) == null) {
                        return;
                    } else {
                        hwbVar = (hwb) iwbVar.d0.get(tL_theme.id);
                    }
                }
                if (hwbVar == null) {
                    return;
                }
                TLRPC.TL_theme tL_theme2 = hwbVar.r;
                if (tL_theme2 != null) {
                    iwbVar.d0.remove(tL_theme2.id);
                }
                hwbVar.r = tL_theme;
                hwbVar.t = i10;
                iwbVar.d0.put(tL_theme.id, hwbVar);
                if (!iwb.a(hwbVar, themeSettings)) {
                    iwb.g(hwbVar, themeSettings);
                    iwb iwbVar2 = I;
                    if (iwbVar2 == iwbVar && iwbVar2.Z == hwbVar.a) {
                        t1(false, false);
                        iwb iwbVar3 = I;
                        K1(iwbVar3, J == iwbVar3, -1, null);
                    }
                }
                TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                hwbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                iwbVar.U = false;
            } else {
                if (iwbVar != null) {
                    str = iwbVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    iwbVar = (iwb) hashMap.get(str);
                }
                if (iwbVar == null) {
                    return;
                }
                iwbVar.G = tL_theme;
                iwbVar.a = tL_theme.title;
                File file = new File(iwbVar.b);
                File file2 = new File(a.h(), ah4.o(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        am.E(file, file2);
                        iwbVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        lf4.g(e10, true);
                    }
                }
                if (z10) {
                    iwbVar.H = false;
                    iwbVar.h0 = null;
                    iwbVar.i0 = null;
                    ru7.f(iwbVar.F).a(iwbVar, ru7.a2);
                    ru7.f(iwbVar.F).a(iwbVar, ru7.b2);
                    gf4 H10 = gf4.H(iwbVar.F);
                    TLRPC.TL_theme tL_theme3 = iwbVar.G;
                    H10.Z(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    iwbVar.U = false;
                }
                hashMap.put(iwbVar.k(), iwbVar);
            }
            y1(true, false);
        }
    }

    public static void J(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        Drawable[] drawableArr;
        O();
        if (z10 || m3 != null) {
            f10 = 14.0f;
            f11 = 3.0f;
        } else {
            Resources resources = context.getResources();
            h3 = resources.getDrawable(R.drawable.video_muted);
            l3 = resources.getDrawable(R.drawable.media_live_on).mutate();
            byte b10 = 0;
            m3 = new b97(0, false, false, null);
            n3 = new b97(0, false, true, null);
            o3 = new b97(0, true, false, null);
            p3 = new b97(0, true, true, null);
            q3 = new b97(1, false, false, null);
            r3 = new b97(1, false, true, null);
            s3 = new b97(1, true, false, null);
            t3 = new b97(1, true, true, null);
            a98 a98Var = new a98();
            x3 = a98Var;
            a98Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
            x3.a("M 37.843 17.769 C 41.143 19.508 44.131 21.164 47.429 23.117 C 48.542 23.775 49.623 24.561 49.761 25.993 C 50.074 28.708 48.557 30 46.347 30 L 6 30.012 C 3.79 30.012 2 28.222 2 26.012 L 2.009 4.609 C 2.009 1.626 5.276 0.664 7.074 1.541 C 10.608 3.309 28.488 12.842 37.843 17.769 Z", 200.0f);
            x3.a("M 40.644 18.756 C 43.986 20.389 49.867 23.108 49.884 25.534 C 49.897 27.154 49.88 24.441 49.894 26.059 C 49.911 28.733 48.6 30 46.39 30 L 6 30.013 C 3.79 30.013 2 28.223 2 26.013 L 2.008 5.52 C 2.008 2.55 5.237 1.614 7.079 2.401 C 10.656 4 31.106 14.097 40.644 18.756 Z", 217.0f);
            x3.a("M 43.782 19.218 C 47.117 20.675 50.075 21.538 50.041 24.796 C 50.022 26.606 50.038 24.309 50.039 26.104 C 50.038 28.736 48.663 30 46.453 30 L 6 29.986 C 3.79 29.986 2 28.196 2 25.986 L 2.008 6.491 C 2.008 3.535 5.196 2.627 7.085 3.316 C 10.708 4.731 33.992 14.944 43.782 19.218 Z", 234.0f);
            x3.a("M 47.421 16.941 C 50.544 18.191 50.783 19.91 50.769 22.706 C 50.761 24.484 50.76 23.953 50.79 26.073 C 50.814 27.835 49.334 30 47.124 30 L 5 30.01 C 2.79 30.01 1 28.22 1 26.01 L 1.001 10.823 C 1.001 8.218 3.532 6.895 5.572 7.26 C 7.493 8.01 47.421 16.941 47.421 16.941 Z", 267.0f);
            x3.a("M 47.641 17.125 C 50.641 18.207 51.09 19.935 51.078 22.653 C 51.07 24.191 51.062 21.23 51.088 23.063 C 51.109 24.886 49.587 27 47.377 27 L 5 27.009 C 2.79 27.009 1 25.219 1 23.009 L 0.983 11.459 C 0.983 8.908 3.414 7.522 5.476 7.838 C 7.138 8.486 47.641 17.125 47.641 17.125 Z", 300.0f);
            x3.a("M 48 7 C 50.21 7 52 8.79 52 11 C 52 19 52 19 52 19 C 52 21.21 50.21 23 48 23 L 4 23 C 1.79 23 0 21.21 0 19 L 0 11 C 0 8.79 1.79 7 4 7 C 48 7 48 7 48 7 Z", 383.0f);
            y3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            z3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            A3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            B3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            F3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            H3 = resources.getDrawable(R.drawable.msg_check_s).mutate();
            C3 = resources.getDrawable(R.drawable.msg_halfcheck).mutate();
            D3 = resources.getDrawable(R.drawable.msg_halfcheck).mutate();
            G3 = resources.getDrawable(R.drawable.msg_halfcheck_s).mutate();
            I3 = resources.getDrawable(R.drawable.msg_halfcheck_s).mutate();
            E3 = new tn7();
            L3 = resources.getDrawable(R.drawable.ic_lock_header).mutate();
            M3 = resources.getDrawable(R.drawable.msg_views).mutate();
            N3 = resources.getDrawable(R.drawable.msg_views).mutate();
            O3 = resources.getDrawable(R.drawable.msg_views).mutate();
            P3 = resources.getDrawable(R.drawable.msg_views).mutate();
            Q3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            R3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            S3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            T3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            U3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            V3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            W3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            X3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            Z3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            Y3 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            a4 = resources.getDrawable(R.drawable.msg_views).mutate();
            b4 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            J3 = resources.getDrawable(R.drawable.msg_views).mutate();
            K3 = resources.getDrawable(R.drawable.msg_reply_small).mutate();
            c4 = resources.getDrawable(R.drawable.msg_actions).mutate();
            d4 = resources.getDrawable(R.drawable.msg_actions).mutate();
            e4 = resources.getDrawable(R.drawable.msg_actions).mutate();
            f4 = resources.getDrawable(R.drawable.msg_actions).mutate();
            g4 = resources.getDrawable(R.drawable.video_actions);
            h4 = resources.getDrawable(R.drawable.msg_instant).mutate();
            i4 = resources.getDrawable(R.drawable.msg_instant).mutate();
            j4 = resources.getDrawable(R.drawable.msg_warning);
            k4 = resources.getDrawable(R.drawable.list_mute).mutate();
            l4 = resources.getDrawable(R.drawable.ic_lock_header);
            Drawable mutate = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr2 = G4;
            drawableArr2[0] = mutate;
            Drawable mutate2 = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr3 = H4;
            drawableArr3[0] = mutate2;
            Drawable mutate3 = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr4 = I4;
            drawableArr4[0] = mutate3;
            Drawable mutate4 = resources.getDrawable(R.drawable.chat_calls_voice).mutate();
            Drawable[] drawableArr5 = J4;
            drawableArr5[0] = mutate4;
            drawableArr2[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            drawableArr3[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            drawableArr4[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            drawableArr5[1] = resources.getDrawable(R.drawable.chat_calls_video).mutate();
            O4 = resources.getDrawable(R.drawable.chat_calls_outgoing).mutate();
            P4 = resources.getDrawable(R.drawable.chat_calls_incoming).mutate();
            Q4 = resources.getDrawable(R.drawable.chat_calls_incoming).mutate();
            int i10 = 0;
            while (true) {
                drawableArr = M4;
                if (i10 >= 2) {
                    break;
                }
                K4[i10] = resources.getDrawable(R.drawable.poll_right).mutate();
                L4[i10] = resources.getDrawable(R.drawable.poll_wrong).mutate();
                drawableArr[i10] = resources.getDrawable(R.drawable.msg_emoji_objects).mutate();
                N4[i10] = resources.getDrawable(R.drawable.msg_psa).mutate();
                i10++;
            }
            V4 = resources.getDrawable(R.drawable.mini_call_out_16).mutate();
            W4 = resources.getDrawable(R.drawable.mini_call_out_16).mutate();
            X4 = resources.getDrawable(R.drawable.mini_call_in_16).mutate();
            Y4 = resources.getDrawable(R.drawable.mini_call_in_16).mutate();
            m4 = resources.getDrawable(R.drawable.bot_file);
            n4 = resources.getDrawable(R.drawable.bot_music);
            o4 = resources.getDrawable(R.drawable.bot_location);
            v4 = resources.getDrawable(R.drawable.bot_link);
            x4 = resources.getDrawable(R.drawable.bot_lines);
            w4 = resources.getDrawable(R.drawable.bot_card);
            y4 = resources.getDrawable(R.drawable.bot_webview);
            z4 = resources.getDrawable(R.drawable.bot_invite);
            A4 = resources.getDrawable(R.drawable.permission_locked);
            B4 = resources.getDrawable(R.drawable.msg_msgbubble);
            C4 = resources.getDrawable(R.drawable.msg_msgbubble2);
            D4 = resources.getDrawable(R.drawable.msg_arrowright);
            E4 = resources.getDrawable(R.drawable.gradient_left);
            F4 = resources.getDrawable(R.drawable.gradient_right);
            p4 = resources.getDrawable(R.drawable.header_shadow).mutate();
            R4 = resources.getDrawable(R.drawable.nophotos3);
            q4 = resources.getDrawable(R.drawable.filled_button_share).mutate();
            r4 = resources.getDrawable(R.drawable.filled_button_reply);
            s4 = resources.getDrawable(R.drawable.msg_voiceclose).mutate();
            t4 = resources.getDrawable(R.drawable.media_more).mutate();
            u4 = resources.getDrawable(R.drawable.filled_open_message);
            int M10 = am.M(2.0f);
            RectF rectF = new RectF();
            Z4[0] = new Path();
            Z4[0].moveTo(am.M(7.0f), am.M(3.0f));
            Z4[0].lineTo(am.M(14.0f), am.M(3.0f));
            f10 = 14.0f;
            Z4[0].lineTo(am.M(21.0f), am.M(10.0f));
            Z4[0].lineTo(am.M(21.0f), am.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(am.M(21.0f) - i11, am.M(19.0f) - M10, am.M(21.0f), am.M(19.0f) + M10);
            Z4[0].arcTo(rectF, 0.0f, 90.0f, false);
            Z4[0].lineTo(am.M(6.0f), am.M(21.0f));
            rectF.set(am.M(5.0f), am.M(19.0f) - M10, am.M(5.0f) + i11, am.M(19.0f) + M10);
            Z4[0].arcTo(rectF, 90.0f, 90.0f, false);
            Z4[0].lineTo(am.M(5.0f), am.M(4.0f));
            rectF.set(am.M(5.0f), am.M(3.0f), am.M(5.0f) + i11, am.M(3.0f) + i11);
            Z4[0].arcTo(rectF, 180.0f, 90.0f, false);
            Z4[0].close();
            Z4[1] = new Path();
            Z4[1].moveTo(am.M(14.0f), am.M(5.0f));
            Z4[1].lineTo(am.M(19.0f), am.M(10.0f));
            Z4[1].lineTo(am.M(14.0f), am.M(10.0f));
            Z4[1].close();
            b5 = resources.getDrawable(R.drawable.filled_fire).mutate();
            c5 = resources.getDrawable(R.drawable.msg_round_gif_m).mutate();
            Drawable[][] drawableArr6 = U4;
            drawableArr6[0][0] = M(am.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[0][1] = M(am.M(44.0f), R.drawable.msg_round_play_m);
            drawableArr6[1][0] = M(am.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[1][1] = M(am.M(44.0f), R.drawable.msg_round_pause_m);
            drawableArr6[2][0] = M(am.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[2][1] = M(am.M(44.0f), R.drawable.msg_round_load_m);
            drawableArr6[3][0] = M(am.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[3][1] = M(am.M(44.0f), R.drawable.msg_round_file_s);
            drawableArr6[4][0] = M(am.M(44.0f), R.drawable.msg_round_cancel_m);
            drawableArr6[4][1] = M(am.M(44.0f), R.drawable.msg_round_cancel_m);
            zo2 M11 = M(am.M(44.0f), R.drawable.msg_contact);
            Drawable[] drawableArr7 = T4;
            drawableArr7[0] = M11;
            drawableArr7[1] = M(am.M(44.0f), R.drawable.msg_contact);
            Drawable mutate5 = resources.getDrawable(R.drawable.msg_location).mutate();
            Drawable[] drawableArr8 = S4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(R.drawable.msg_location).mutate();
            i3 = j10.e(context, R.drawable.compose_panel_shadow);
            j3 = j10.e(context, R.drawable.sheet_shadow_round);
            ax9 ax9Var = new ax9(b10);
            Paint paint = new Paint(1);
            ax9Var.b = paint;
            paint.setShadowLayer(am.M(4.0f), 0.0f, 0.0f, 1593835520);
            k3 = ax9Var;
            bm.clear();
            cm.clear();
            Drawable drawable = x4;
            int i12 = bd;
            c("drawableBotInline", drawable, i12);
            c("drawableBotWebView", y4, i12);
            c("drawableBotLock", A4, i12);
            c("drawableBotLink", v4, i12);
            c("drawable_botInvite", z4, i12);
            c("drawableGoIcon", u4, i12);
            c("drawableCommentSticker", C4, i12);
            c("drawableMsgError", j4, xd);
            c("drawableMsgIn", m3, -1);
            c("drawableMsgInSelected", n3, -1);
            c("drawableMsgInMedia", q3, -1);
            c("drawableMsgInMediaSelected", r3, -1);
            c("drawableMsgInInstant", h4, ud);
            c("drawableMsgOut", o3, -1);
            c("drawableMsgOutSelected", p3, -1);
            c("drawableMsgOutMedia", s3, -1);
            c("drawableMsgOutMediaSelected", t3, -1);
            Drawable drawable2 = drawableArr4[0];
            int i13 = Mb;
            c("drawableMsgOutCallAudio", drawable2, i13);
            Drawable drawable3 = drawableArr5[0];
            int i14 = Nb;
            c("drawableMsgOutCallAudioSelected", drawable3, i14);
            c("drawableMsgOutCallVideo", drawableArr4[1], i13);
            c("drawableMsgOutCallVideo", drawableArr5[1], i14);
            c("drawableMsgOutCheck", y3, Ab);
            c("drawableMsgOutCheckSelected", z3, Bb);
            Drawable drawable4 = A3;
            int i15 = Cb;
            c("drawableMsgOutCheckRead", drawable4, i15);
            Drawable drawable5 = B3;
            int i16 = Db;
            c("drawableMsgOutCheckReadSelected", drawable5, i16);
            c("drawableMsgOutHalfCheck", C3, i15);
            c("drawableMsgOutHalfCheckSelected", D3, i16);
            c("drawableMsgOutInstant", i4, i13);
            c("drawableMsgOutMenu", e4, Kb);
            c("drawableMsgOutMenuSelected", f4, Lb);
            Drawable drawable6 = W3;
            int i17 = Ib;
            c("drawableMsgOutPinned", drawable6, i17);
            Drawable drawable7 = X3;
            int i18 = Jb;
            c("drawableMsgOutPinnedSelected", drawable7, i18);
            c("drawableMsgOutReplies", S3, i17);
            c("drawableMsgOutReplies", T3, i18);
            c("drawableMsgOutViews", O3, i17);
            c("drawableMsgOutViewsSelected", P3, i18);
            Drawable drawable8 = H3;
            int i19 = Zc;
            c("drawableMsgStickerCheck", drawable8, i19);
            c("drawableMsgStickerHalfCheck", I3, i19);
            c("drawableMsgStickerPinned", Y3, i19);
            c("drawableMsgStickerReplies", K3, i19);
            c("drawableMsgStickerViews", J3, i19);
            c("drawableReplyIcon", r4, i12);
            c("drawableCloseIcon", s4, i12);
            c("drawableMoreIcon", t4, i12);
            c("drawableShareIcon", q4, i12);
            c("drawableMuteIcon", k4, fd);
            c("drawableLockIcon", l4, gd);
            c("drawable_chat_pollHintDrawableOut", drawableArr[1], Ob);
            c("drawable_chat_pollHintDrawableIn", drawableArr[0], Bd);
            j(z10, false);
        }
        if (z10 || (textPaint = C2) == null) {
            return;
        }
        textPaint.setTextSize(am.M(12.0f));
        D2.setTextSize(am.M(12.0f));
        E2.setTextSize(am.M(11.0f));
        G2.setTextSize(am.M(15.0f));
        H2.setTextSize(am.M(15.0f));
        I2.setTextSize(am.M(13.0f));
        N2.setTextSize(am.M(12.0f));
        F2.setTextSize(am.M(12.0f));
        O2.setTextSize(am.M(16.0f));
        P2.setTextSize(am.M(15.0f));
        Q2.setTextSize(am.M(15.0f));
        R2.setTextSize(am.M(15.0f));
        S2.setTextSize(am.M(13.0f));
        J2.setTextSize(am.M(12.0f));
        W2.setTextSize(am.M(r0));
        Y2.setTextSize(am.M(r0));
        Z2.setTextSize(am.M(r0));
        float f12 = (((uma.R0 << 1) + 10) / f11) - 1.0f;
        d3.setTextSize(am.M(f12));
        X2.setTextSize(am.M(r0));
        U2.setTextSize(am.M(f12));
        V2.setTextSize(am.M(12.0f));
        T2.setTextSize(am.M(12.0f));
        K2.setTextSize(am.M(13.0f));
        L2.setTextSize(am.M(13.0f));
        M2.setTextSize(am.M(13.0f));
        X1.setStrokeWidth(am.M(1.0f));
        Z1.setStrokeWidth(am.M(1.1f));
        s2.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        t2.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        u2.setTextSize(am.M(Math.max(16, uma.R0) - 3));
        v2.setTextSize(am.M(Math.max(16, uma.R0)));
        f3.setTextSize(am.M(15.0f));
        g3.setTextSize(am.M(13.0f));
        k2.setStrokeWidth(am.M(f11));
        l2.setStrokeWidth(am.M(2.33f));
        e3.setTextSize(am.M(f10));
        e3.setTypeface(am.o());
    }

    public static String J0() {
        dwb dwbVar = I.j0;
        return dwbVar != null ? dwbVar.c : g1() ? "t" : "d";
    }

    public static void J1(iwb iwbVar) {
        Collections.sort(iwbVar.c0, new ama((byte) 9));
    }

    public static ShapeDrawable K(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static pg0 K0(int i10, int i11, ewb ewbVar) {
        return i11 >= 0 ? new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(w0(i11, ewbVar)), new ColorDrawable(-1)) : f0(i10, 2, -1);
    }

    public static void K1(iwb iwbVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view == null || !view.isAttachedToWindow()) {
            iArr[0] = am.q.x / 2;
            iArr[1] = 0;
        } else {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        }
        ru7.e().k(ru7.y4, iwbVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static ShapeDrawable L(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static pg0 L0(ewb ewbVar, boolean z10) {
        int w02 = w0(i6, ewbVar);
        return z10 ? K0(w02, d6, ewbVar) : f0(w02, 2, -1);
    }

    public static int L1(SparseIntArray sparseIntArray) {
        int i10 = vb;
        int i11 = wb;
        int i12 = rb;
        int[] iArr = {i12, ub, i10, i11};
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            if (i18 == i12 || sparseIntArray.indexOfKey(i18) >= 0) {
                int i19 = sparseIntArray.get(i18, fm[i18]);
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

    public static zo2 M(int i10, int i11) {
        Drawable e10 = i11 != 0 ? j10.e(a.b, i11) : null;
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        zo2 zo2Var = new zo2(shapeDrawable, e10);
        zo2Var.h = i10;
        zo2Var.n = i10;
        return zo2Var;
    }

    public static pg0 M0(boolean z10) {
        int x02 = x0(null, i6, false);
        return z10 ? K0(x02, d6, null) : f0(x02, 2, -1);
    }

    public static void M1(e eVar) {
        if (o != 0) {
            if (eVar != null) {
                try {
                    m41.b0(eVar).J(R.raw.auto_night_off, o == 3 ? jh6.M0(2131753771, "AutoNightSystemModeOff") : jh6.M0(2131753776, "AutoNightModeOff"), jh6.M0(2131745145, "Settings"), 5000, false, new c09(eVar, (byte) 8)).j();
                } catch (Exception e10) {
                    lf4.g(e10, true);
                }
            }
            o = 0;
            w1();
            A();
        }
    }

    public static pg0 N(int i10, int i11, int i12) {
        z.setColor(-1);
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new uvb(i11, i12));
    }

    public static Drawable N0(int i10, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return ((StateListDrawable) drawable).getStateDrawable(i10);
        }
        if (tm == null) {
            try {
                tm = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = tm;
        if (method == null) {
            return null;
        }
        try {
            return (Drawable) method.invoke(drawable, Integer.valueOf(i10));
        } catch (Exception unused2) {
            return null;
        }
    }

    public static void N1(ca7 ca7Var) {
        w50 w50Var = d5;
        if (w50Var == null) {
            return;
        }
        if (w50Var.i == null || ca7Var == null) {
            w50Var.i = null;
            return;
        }
        HashMap hashMap = e5;
        if (hashMap == null) {
            hashMap = new HashMap();
            e5 = hashMap;
        }
        hashMap.put(ca7Var, d5);
        d5.d(false, null);
        am.g3(new ju1(ca7Var, (byte) 3), 200L);
        d5 = null;
    }

    public static void O() {
        P();
        if (C2 == null) {
            C2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            D2 = textPaint;
            TextPaint i10 = gp9.i(textPaint, 1);
            E2 = i10;
            TextPaint i11 = gp9.i(i10, 1);
            G2 = i11;
            i11.setTypeface(am.o());
            S1 = new Paint(1);
            Paint paint = new Paint(1);
            T1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = T1;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            TextPaint textPaint2 = new TextPaint(1);
            H2 = textPaint2;
            I2 = gp9.i(textPaint2, 1);
            Paint paint3 = new Paint();
            U1 = paint3;
            paint3.setPathEffect(xb6.c());
            Paint paint4 = new Paint();
            V1 = paint4;
            paint4.setPathEffect(xb6.c());
            Paint paint5 = new Paint();
            W1 = paint5;
            paint5.setPathEffect(xb6.c());
            Paint paint6 = new Paint(1);
            k2 = paint6;
            paint6.setStrokeCap(cap);
            k2.setStyle(style);
            k2.setColor(-1610612737);
            Paint paint7 = new Paint(1);
            l2 = paint7;
            paint7.setStrokeCap(cap);
            l2.setStyle(style);
            N2 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            F2 = textPaint3;
            textPaint3.setTypeface(Typeface.DEFAULT_BOLD);
            TextPaint textPaint4 = new TextPaint(1);
            O2 = textPaint4;
            P2 = gp9.i(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            Q2 = textPaint5;
            TextPaint i12 = gp9.i(textPaint5, 1);
            R2 = i12;
            S2 = gp9.i(i12, 1);
            J2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            K2 = textPaint6;
            L2 = gp9.i(textPaint6, 1);
            T2 = new TextPaint(1);
            U2 = new TextPaint(1);
            V2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            W2 = textPaint7;
            X2 = gp9.i(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            Y2 = textPaint8;
            Z2 = gp9.i(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            d3 = textPaint9;
            c3 = gp9.i(textPaint9, 1);
            e3 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            M2 = textPaint10;
            textPaint10.setTypeface(am.o());
            Paint paint8 = new Paint(1);
            X1 = paint8;
            paint8.setStyle(style);
            X1.setStrokeCap(cap);
            Y1 = new Paint(1);
            Paint paint9 = new Paint(1);
            Z1 = paint9;
            paint9.setStyle(style);
            Z1.setStrokeCap(cap);
            a2 = new Paint(1);
            b2 = new Paint(1);
            c2 = new Paint(1);
            Paint paint10 = new Paint(1);
            d2 = paint10;
            paint10.setStyle(style);
            d2.setStrokeCap(cap);
            s2 = new TextPaint(1);
            t2 = new TextPaint(1);
            u2 = new TextPaint(1);
            TextPaint i13 = gp9.i(s2, 1);
            v2 = i13;
            i13.setTypeface(am.o());
            Paint paint11 = new Paint(1);
            h2 = paint11;
            paint11.setColor(352321536);
            i2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            f3 = textPaint11;
            g3 = gp9.i(textPaint11, 1);
            j2 = new Paint();
            new Paint(1);
            m2 = new Paint(1);
            n2 = new Paint(1);
            e2 = new Paint(1);
            f2 = new Paint(7);
            g2 = new Paint(7);
            d(yd, e2, "paintChatMessageBackgroundSelected");
            Paint paint12 = f2;
            int i14 = cd;
            d(i14, paint12, "paintChatActionBackground");
            d(i14, h2, "paintChatActionBackgroundDarken");
            d(dd, g2, "paintChatActionBackgroundSelected");
            TextPaint textPaint12 = s2;
            int i15 = Zc;
            d(i15, textPaint12, "paintChatActionText");
            d(i15, t2, "paintChatActionText2");
            d(i15, u2, "paintChatActionText3");
            d(Ed, Q2, "paintChatBotButton");
            d(Je, j2, "paintChatComposeBackground");
            d(nd, i2, "paintChatTimeBackground");
        }
    }

    public static float[] O0(int i10) {
        ThreadLocal threadLocal = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? qm : pm : om : nm : mm;
        float[] fArr = (float[]) threadLocal.get();
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[3];
        threadLocal.set(fArr2);
        return fArr2;
    }

    public static boolean O1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        return ((((((float) Color.blue(i11)) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f) + (((((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f) + ((((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f)) * 0.2126f)) > 0.705f || (blue * 0.0722f) + ((green * 0.7152f) + (red * 0.2126f)) > 0.705f;
    }

    public static void P() {
        synchronized (c) {
            if (o2 == null) {
                o2 = new TextPaint(1);
                x2 = new TextPaint(1);
                y2 = new TextPaint[6];
                z2 = new TextPaint(1);
                A2 = new TextPaint(1);
                B2 = new TextPaint(1);
                TextPaint textPaint = new TextPaint(1);
                w2 = textPaint;
                textPaint.setTypeface(am.o());
                TextPaint textPaint2 = new TextPaint(1);
                W2 = textPaint2;
                textPaint2.setTypeface(am.o());
                TextPaint textPaint3 = new TextPaint(1);
                Y2 = textPaint3;
                textPaint3.setTypeface(am.o());
                Z2 = new TextPaint(1);
                a3 = new TextPaint(1);
                b3 = new TextPaint(1);
                c3 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                d3 = textPaint4;
                textPaint4.setTypeface(am.o());
                X2 = new TextPaint(1);
                U2 = new TextPaint(1);
                T2 = new TextPaint(1);
                TextPaint textPaint5 = new TextPaint(1);
                p2 = textPaint5;
                Typeface typeface = Typeface.MONOSPACE;
                textPaint5.setTypeface(typeface);
                TextPaint textPaint6 = new TextPaint(1);
                q2 = textPaint6;
                textPaint6.setTypeface(typeface);
                TextPaint textPaint7 = new TextPaint(1);
                r2 = textPaint7;
                textPaint7.setTypeface(typeface);
                new TextPaint(1);
                V2 = new TextPaint(1);
            }
            float[] fArr = {0.68f, 0.46f, 0.34f, 0.28f, 0.22f, 0.19f};
            int i10 = 0;
            while (true) {
                TextPaint[] textPaintArr = y2;
                if (i10 < textPaintArr.length) {
                    textPaintArr[i10] = new TextPaint(1);
                    y2[i10].setTextSize(am.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    z2.setTextSize(am.M(46.0f));
                    A2.setTextSize(am.M(38.0f));
                    B2.setTextSize(am.M(30.0f));
                    o2.setTextSize(am.M(uma.R0));
                    x2.setTextSize(am.M(14.0f));
                    w2.setTextSize(am.M(15.0f));
                    W2.setTextSize(am.M(r1));
                    Y2.setTextSize(am.M(r1));
                    Z2.setTextSize(am.M(r1));
                    float f10 = (((uma.R0 << 1) + 10) / 3.0f) - 1.0f;
                    a3.setTextSize(am.M(f10));
                    b3.setTextSize(am.M(r1));
                    V2.setTextSize(am.M(12.0f));
                    d3.setTextSize(am.M(f10));
                    c3.setTextSize(am.M(r1 - 2.0f));
                    X2.setTextSize(am.M(r1));
                    U2.setTextSize(am.M(f10));
                    p2.setTextSize(am.M(Math.max(Math.min(10, uma.R0 - 1), uma.R0 - 2)));
                    q2.setTextSize(am.M(Math.max(Math.min(10, uma.R0 - 2), uma.R0 - 3)));
                    r2.setTextSize(am.M(Math.max(Math.min(10, uma.R0 - 2), uma.R0 - 5)));
                }
            }
        }
    }

    public static iwb P0(String str) {
        return (iwb) H.get(str);
    }

    public static void Q(Context context) {
        if (j0 == null) {
            Paint paint = new Paint();
            j0 = paint;
            paint.setStrokeWidth(1.0f);
            Paint paint2 = new Paint();
            k0 = paint2;
            paint2.setStrokeWidth(1.0f);
            p0 = new Paint(1);
            Paint paint3 = new Paint(1);
            n0 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            n0.setStrokeWidth(am.M(2.0f));
            n0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            m0 = paint4;
            paint4.setColor(0);
            m0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            o0 = new Paint(1);
            Paint paint5 = new Paint();
            l0 = paint5;
            paint5.setPathEffect(xb6.c());
            Resources resources = context.getResources();
            Drawable drawable = resources.getDrawable(R.drawable.chats_saved);
            Drawable[] drawableArr = q0;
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
            z99 z99Var = u1;
            if (z99Var != null) {
                z99Var.setCallback(null);
                u1.y(false);
            }
            z99 z99Var2 = v1;
            if (z99Var2 != null) {
                z99Var2.y(false);
            }
            z99 z99Var3 = w1;
            if (z99Var3 != null) {
                z99Var3.y(false);
            }
            z99 z99Var4 = x1;
            if (z99Var4 != null) {
                z99Var4.y(false);
            }
            z99 z99Var5 = y1;
            if (z99Var5 != null) {
                z99Var5.y(false);
            }
            z99 z99Var6 = z1;
            if (z99Var6 != null) {
                z99Var6.y(false);
            }
            u1 = new z99(R.raw.chats_archiveavatar, am.M(36.0f), am.M(36.0f), false, null);
            v1 = new z99(R.raw.chats_archive, am.M(36.0f), am.M(36.0f), false, null);
            w1 = new z99(R.raw.chats_unarchive, am.M(36.0f), am.M(36.0f), false, null);
            x1 = new z99(R.raw.chats_hide, am.M(36.0f), am.M(36.0f), false, null);
            y1 = new z99(R.raw.chats_unhide, am.M(36.0f), am.M(36.0f), false, null);
            z1 = new z99(R.raw.chat_audio_record_delete, am.M(30.0f), am.M(30.0f), false, null);
            H1 = new z99(R.raw.swipe_mute, am.M(36.0f), am.M(36.0f), false, null);
            I1 = new z99(R.raw.swipe_unmute, am.M(36.0f), am.M(36.0f), false, null);
            L1 = new z99(R.raw.swipe_read, am.M(36.0f), am.M(36.0f), false, null);
            M1 = new z99(R.raw.swipe_unread, am.M(36.0f), am.M(36.0f), false, null);
            J1 = new z99(R.raw.swipe_delete, am.M(36.0f), am.M(36.0f), false, null);
            O1 = new z99(R.raw.swipe_unpin, am.M(36.0f), am.M(36.0f), false, null);
            N1 = new z99(R.raw.swipe_pin, am.M(36.0f), am.M(36.0f), false, null);
            K1 = new z99(R.raw.swipe_community_ungroup, am.M(28.0f), am.M(28.0f), false, null);
            k();
        }
    }

    public static Drawable Q0(String str) {
        return (Drawable) bm.get(str);
    }

    public static xm7 R(int i10, int i11) {
        int i12;
        int i13;
        xm7 xm7Var = new xm7(false, -2368069, -9722489, -2762611, -7817084);
        if (i10 <= 0 || i11 <= 0) {
            Point point = am.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            u3d c10 = i4d.c();
            r1 = c10 != null ? c10.a : null;
            i12 = max;
            i13 = min;
        } else {
            i13 = i10;
            i12 = i11;
        }
        if (r1 == null) {
            r1 = qob.c(1.0f, R.raw.default_pattern, i13, i12, -16777216, 2);
        }
        xm7Var.u(34, r1);
        xm7Var.v(xm7Var.e());
        return xm7Var;
    }

    public static Drawable R0(String str, ewb ewbVar) {
        Drawable drawable = ewbVar != null ? ewbVar.getDrawable(str) : null;
        return drawable != null ? drawable : (Drawable) bm.get(str);
    }

    public static void S(Context context) {
        Q(context);
        if (K0 == null) {
            TextPaint textPaint = new TextPaint(1);
            K0 = textPaint;
            TextPaint i10 = gp9.i(textPaint, 1);
            L0 = i10;
            i10.setTypeface(am.o());
            v0 = new Paint(1);
            s0 = new Paint(1);
            z0 = new Paint(1);
        }
        K0.setTextSize(am.M(12.0f));
        L0.setTextSize(am.M(13.0f));
        if (A0 == null) {
            Resources resources = context.getResources();
            A0 = new TextPaint[2];
            B0 = new TextPaint[2];
            E0 = new TextPaint[2];
            G0 = new TextPaint[2];
            for (int i11 = 0; i11 < 2; i11++) {
                A0[i11] = new TextPaint(1);
                A0[i11].setTypeface(am.o());
                B0[i11] = new TextPaint(1);
                B0[i11].setTypeface(am.o());
                E0[i11] = new TextPaint(1);
                G0[i11] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            C0 = textPaint2;
            TextPaint i12 = gp9.i(textPaint2, 1);
            D0 = i12;
            TextPaint i13 = gp9.i(i12, 1);
            F0 = i13;
            H0 = gp9.i(i13, 1);
            I0 = new TextPaint(1);
            J0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            M0 = textPaint3;
            TextPaint i14 = gp9.i(textPaint3, 1);
            N0 = i14;
            O0 = gp9.i(i14, 1);
            P0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            Q0 = textPaint4;
            textPaint4.setTypeface(am.o());
            t0 = new Paint();
            u0 = new Paint(1);
            x0 = new Paint(1);
            w0 = new Paint(1);
            y0 = new Paint(1);
            Z0 = resources.getDrawable(R.drawable.list_secret);
            a1 = resources.getDrawable(R.drawable.msg_mini_lock2);
            S0 = resources.getDrawable(R.drawable.list_check).mutate();
            R0 = resources.getDrawable(R.drawable.community_cards).mutate();
            T0 = resources.getDrawable(R.drawable.minithumb_play).mutate();
            U0 = resources.getDrawable(R.drawable.list_check).mutate();
            V0 = resources.getDrawable(R.drawable.list_halfcheck);
            W0 = new tn7();
            X0 = resources.getDrawable(R.drawable.list_warning_sign);
            Y0 = resources.getDrawable(R.drawable.list_reorder).mutate();
            b1 = resources.getDrawable(R.drawable.list_mute).mutate();
            c1 = resources.getDrawable(R.drawable.list_unmute).mutate();
            d1 = resources.getDrawable(R.drawable.mini_ephemeral_hidden_16).mutate();
            e1 = resources.getDrawable(R.drawable.verified_area).mutate();
            f1 = new m1a(0);
            g1 = new m1a(1);
            h1 = new m1a(2);
            i1 = resources.getDrawable(R.drawable.verified_check).mutate();
            m1 = resources.getDrawable(R.drawable.filled_chatlist_mention).mutate();
            n1 = resources.getDrawable(R.drawable.filled_chatlist_reaction).mutate();
            o1 = resources.getDrawable(R.drawable.filled_chatlist_poll).mutate();
            p1 = resources.getDrawable(R.drawable.filled_chatlist_mention).mutate();
            q1 = resources.getDrawable(R.drawable.filled_chatlist_reaction).mutate();
            r1 = resources.getDrawable(R.drawable.filled_chatlist_poll).mutate();
            j1 = resources.getDrawable(R.drawable.list_pin);
            k1 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            l1 = resources.getDrawable(R.drawable.msg_pin_mini).mutate();
            t1 = resources.getDrawable(R.drawable.msg_mini_forumarrow);
            r0 = resources.getDrawable(R.drawable.preview_arrow);
            RectF rectF = new RectF();
            a5[0] = new Path();
            a5[2] = new Path();
            float M10 = am.M(12.0f);
            float M11 = am.M(12.0f);
            rectF.set(M10 - am.M(5.0f), M11 - am.M(5.0f), am.M(5.0f) + M10, am.M(5.0f) + M11);
            a5[2].arcTo(rectF, -160.0f, -110.0f, true);
            a5[2].arcTo(rectF, 20.0f, -110.0f, true);
            a5[0].moveTo(M10, am.M(8.0f) + M11);
            a5[0].lineTo(M10, am.M(2.0f) + M11);
            a5[0].lineTo(am.M(3.0f) + M10, am.M(5.0f) + M11);
            a5[0].close();
            a5[0].moveTo(M10, M11 - am.M(8.0f));
            a5[0].lineTo(M10, M11 - am.M(2.0f));
            a5[0].lineTo(M10 - am.M(3.0f), M11 - am.M(5.0f));
            a5[0].close();
            n();
        }
        F0.setTextSize(am.M(14.0f));
        H0.setTextSize(am.M(12.0f));
        I0.setTextSize(am.M(12.0f));
        I0.setTypeface(am.o());
        J0.setTextSize(am.M(12.0f));
        J0.setTypeface(am.o());
        M0.setTextSize(am.M(13.0f));
        N0.setTextSize(am.M(11.0f));
        O0.setTextSize(am.M(15.0f));
        P0.setTextSize(am.M(15.0f));
        Q0.setTextSize(am.M(10.0f));
        C0.setTextSize(am.M(16.0f));
        D0.setTextSize(am.M(16.0f));
    }

    public static SparseIntArray S0(File file, String str, String[] strArr) {
        boolean z10;
        FileInputStream fileInputStream;
        int intValue;
        SparseIntArray sparseIntArray = new SparseIntArray();
        FileInputStream fileInputStream2 = null;
        try {
            byte[] bArr = new byte[1024];
            fileInputStream = new FileInputStream(str != null ? p0(str) : file);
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
                                    int d10 = j9f.d(substring);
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
                        lf4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                lf4.g(e, z10);
                                return sparseIntArray;
                            }
                        }
                        return sparseIntArray;
                    } finally {
                    }
                }
            }
            sparseIntArray.put(g5, i11);
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            fileInputStream.close();
        } catch (Exception e11) {
            e = e11;
            z10 = true;
            lf4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static xvb T(Context context) {
        return U(context, x0(null, u5, false), x0(null, v5, false));
    }

    public static float T0(float f10) {
        return (f10 >= 0.0f || I.o()) ? f10 : -f10;
    }

    public static xvb U(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(R.drawable.search_dark).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(R.drawable.search_dark_activated).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        xvb xvbVar = new xvb();
        xvbVar.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_focused}, mutate2);
        xvbVar.addState(new int[]{android.R.attr.state_focused}, mutate2);
        xvbVar.addState(StateSet.WILD_CARD, mutate);
        return xvbVar;
    }

    public static Paint U0(String str) {
        return Objects.equals(str, "paintDivider") ? j0 : (Paint) dm.get(str);
    }

    public static xvb V(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        xvb xvbVar = new xvb();
        xvbVar.setEnterFadeDuration(1);
        xvbVar.setExitFadeDuration(ru7.d3);
        xvbVar.addState(new int[]{android.R.attr.state_selected}, mutate2);
        xvbVar.addState(new int[0], mutate);
        return xvbVar;
    }

    public static Paint V0(String str, ewb ewbVar) {
        Paint e10;
        return (ewbVar == null || (e10 = ewbVar.e(str)) == null) ? U0(str) : e10;
    }

    public static pg0 W(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new zvb(i11, i12, i13, i14, f10));
    }

    public static Drawable W0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = j10.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static void X(Context context) {
        if (Q1 == null) {
            P1 = new TextPaint(1);
            Resources resources = context.getResources();
            Q1 = resources.getDrawable(R.drawable.verified_area).mutate();
            R1 = resources.getDrawable(R.drawable.verified_check).mutate();
            p();
        }
        P1.setTextSize(am.M(16.0f));
    }

    public static Drawable X0(Context context, int i10, int i11) {
        return W0(context, i10, x0(null, i11, false));
    }

    public static pg0 Y(int i10, int i11, int i12) {
        z.setColor(-1);
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new fwb(i11, i12));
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
        int i11 = jm.get(Ee);
        u3d u3dVar = null;
        if (i11 != 0) {
            int i12 = jm.get(Fe);
            int i13 = jm.get(Ge);
            int i14 = jm.get(He);
            jm.get(Ie, -1);
            hwb i15 = I.i(false);
            if (i15 != null && !TextUtils.isEmpty(i15.o) && M == null) {
                u3dVar = i4d.d(i15.o);
            }
            if (i12 == 0 && u3dVar == null) {
                return new ColorDrawable(i11);
            }
            xm7 xm7Var = new xm7(false, i11, i12, i13, i14);
            if (u3dVar != null) {
                xm7Var.u((int) (i15.p * 100.0f), u3dVar.a);
                xm7Var.v(xm7Var.e());
            }
            return xm7Var;
        }
        if (f0 > 0) {
            iwb iwbVar = I;
            if (iwbVar.b != null || iwbVar.d != null) {
                String str = iwbVar.d;
                file = str != null ? p0(str) : new File(I.b);
                i10 = f0;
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
                                    int M10 = am.M(100.0f);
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
                                        lf4.g(e10, true);
                                        return bitmapDrawable;
                                    }
                                } catch (Throwable th3) {
                                    fileInputStream = fileInputStream2;
                                    th2 = th3;
                                    try {
                                        lf4.g(th2, true);
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        return null;
                                    } finally {
                                    }
                                }
                            } else {
                                Bitmap n12 = n1(new FileInputStream(file), i10);
                                if (n12 != null) {
                                    return new BitmapDrawable(n12);
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            fileInputStream = null;
                        }
                    } catch (Exception e11) {
                        lf4.g(e11, true);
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

    public static pg0 Z(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), c0(am.M(f10), am.M(f11), i10), new fwb(f10, f11));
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
            O02[1] = i2f.a(f12 + f10, 0.0f, 1.0f);
        }
        O02[2] = i2f.a(O02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static pg0 a0(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new fwb(i11, i12, i13, i14));
    }

    public static String a1(dwb dwbVar) {
        String str;
        if (dwbVar == null || TextUtils.isEmpty(dwbVar.c) || dwbVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (dwbVar.i) {
            sb2.append("blur");
        }
        if (dwbVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = dwbVar.d;
        if (i10 == 0) {
            str = "https://attheme.org?slug=" + dwbVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (dwbVar.d >> 8)) & 255), Byte.valueOf((byte) (dwbVar.d & ru7.d4))).toLowerCase();
            int i11 = dwbVar.e;
            String lowerCase2 = i11 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (dwbVar.e >> 8)) & 255), Byte.valueOf((byte) (dwbVar.e & ru7.d4))).toLowerCase() : null;
            int i12 = dwbVar.f;
            String lowerCase3 = i12 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (dwbVar.f >> 8)) & 255), Byte.valueOf((byte) (dwbVar.f & ru7.d4))).toLowerCase() : null;
            int i13 = dwbVar.g;
            String lowerCase4 = i13 != 0 ? String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (dwbVar.g >> 8)) & 255), Byte.valueOf((byte) (dwbVar.g & ru7.d4))).toLowerCase() : null;
            if (lowerCase2 != null) {
                if (lowerCase3 == null) {
                    StringBuilder l10 = j10.l(ah4.p(lowerCase, "-", lowerCase2), "&rotation=");
                    l10.append(dwbVar.h);
                    lowerCase = l10.toString();
                } else if (lowerCase4 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(lowerCase);
                    sb3.append("~");
                    sb3.append(lowerCase2);
                    sb3.append("~");
                    sb3.append(lowerCase3);
                    lowerCase = j10.k(sb3, "~", lowerCase4);
                } else {
                    lowerCase = lowerCase + "~" + lowerCase2 + "~" + lowerCase3;
                }
            }
            str = "https://attheme.org?slug=" + dwbVar.c + "&intensity=" + ((int) (dwbVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() <= 0) {
            return str;
        }
        StringBuilder l11 = j10.l(str, "&mode=");
        l11.append(sb2.toString());
        return l11.toString();
    }

    public static int b(int i10, int i11) {
        float[] O02 = O0(5);
        Color.colorToHSV(i11, O02);
        float f10 = O02[0];
        float f11 = O02[1];
        Color.colorToHSV(i10, O02);
        O02[0] = f10;
        O02[1] = am.U1(O02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), O02);
    }

    public static ShapeDrawable b0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static ewb b1(ewb ewbVar) {
        if (ewbVar == null) {
            return null;
        }
        return ewbVar.i();
    }

    public static void c(String str, Drawable drawable, int i10) {
        bm.put(str, drawable);
        cm.put(str, Integer.valueOf(i10));
    }

    public static ShapeDrawable c0(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static boolean c1() {
        return P && I.j0 != null;
    }

    public static void d(int i10, Paint paint, String str) {
        dm.put(str, paint);
        em.put(str, Integer.valueOf(i10));
    }

    public static InsetDrawable d0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(am.O(2.0f), 0.0f, am.O(0.33f), r1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
    }

    public static boolean d1() {
        return Y != null;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = ml;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, r1(0.1f, -1));
            }
        }
        int[] iArr = fm;
        int i11 = ra;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int L12 = L1(sparseIntArray2);
        int i13 = ol;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, w(i12, z10, false));
        }
        int i14 = pl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i12, z10, true));
        }
        int i15 = ql;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(L12, z10, false));
        }
        int i16 = rl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, w(L12, z10, true));
        }
        int i17 = sl;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, x(z10, false, true, i12));
        }
        int i18 = tl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, x(z10, true, true, L12));
        }
        int i19 = ul;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, x(z10, false, false, i12));
        }
        int i20 = vl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, x(z10, true, false, L12));
        }
    }

    public static pg0 e0(int i10, int i11) {
        return f0(i10, i11, -1);
    }

    public static boolean e1(int i10) {
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        float f10 = O02[1];
        return f10 > 0.1f && f10 < 0.9f;
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = fm;
        int i10 = ra;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int L12 = L1(sparseIntArray2);
        int i12 = gl;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, y(i11, z10, false));
        }
        int i13 = hl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, y(L12, z10, true));
        }
        int i14 = il;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, z(i11, z10, false));
        }
        int i15 = jl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, z(L12, z10, true));
        }
        int i16 = ll;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Rb;
            sparseIntArray2.put(i16, r1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = kl;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Pd;
                sparseIntArray2.put(i18, r1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pg0 f0(int i10, int i11, int i12) {
        Drawable drawable;
        if (i11 != 1 && i11 != 5) {
            if (i11 == 1 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) {
                z.setColor(-1);
                drawable = new yvb(i11, i12);
            } else if (i11 == 2) {
                drawable = new ColorDrawable(-1);
            }
            pg0 pg0Var = new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
            if (i11 == 1) {
                if (i11 == 5) {
                    pg0Var.setRadius(-1);
                }
                return pg0Var;
            }
            if (i12 <= 0) {
                i12 = am.M(20.0f);
            }
            pg0Var.setRadius(i12);
            return pg0Var;
        }
        drawable = null;
        pg0 pg0Var2 = new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, drawable);
        if (i11 == 1) {
        }
    }

    public static boolean f1(int i10) {
        return jm.indexOfKey(i10) >= 0;
    }

    public static void g(Drawable drawable) {
        Bitmap bitmap;
        if (e2 == null) {
            return;
        }
        int i10 = jm.get(yd);
        boolean z10 = (drawable instanceof xm7) && uma.o() != 0 && i10 == 0;
        if (z10 && X != (bitmap = ((xm7) drawable).h)) {
            X = bitmap;
            Bitmap bitmap2 = X;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            Y = new BitmapShader(bitmap2, tileMode, tileMode);
            if (Z == null) {
                Z = new Matrix();
            }
        }
        if (Y != null && i10 == 0 && z10) {
            ColorMatrix colorMatrix = new ColorMatrix();
            am.i(colorMatrix, 2.5f);
            am.o2(colorMatrix, 0.75f);
            e2.setShader(Y);
            e2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            e2.setAlpha(64);
            return;
        }
        Paint paint = e2;
        if (i10 == 0) {
            i10 = TLObject.FLAG_30;
        }
        paint.setColor(i10);
        e2.setColorFilter(null);
        e2.setShader(null);
    }

    public static pg0 g0(int i10, int i11) {
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean g1() {
        iwb iwbVar = I;
        if (iwbVar.T && iwbVar.Z == n) {
            return false;
        }
        return jm.indexOfKey(Ee) >= 0 || f0 > 0 || !TextUtils.isEmpty(g0);
    }

    public static void h() {
        Drawable drawable = d0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static pg0 h0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean h1() {
        return km != null;
    }

    public static void i(Drawable drawable) {
        int valueAt;
        int valueAt2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        Bitmap bitmap;
        if (f2 == null) {
            return;
        }
        W = b0;
        a0 = c0;
        boolean z11 = uma.C0;
        int i13 = cd;
        if (z11) {
            int x02 = x0(null, ua, false);
            int x03 = x0(null, Ea, false);
            valueAt = vo2.k(x03, x02);
            valueAt2 = vo2.k(vo2.o(x03, Math.min(ru7.d4, Color.alpha(x03) << 1)), x02);
            W = valueAt;
            a0 = valueAt2;
        } else {
            int indexOfKey = jm.indexOfKey(i13);
            valueAt = indexOfKey >= 0 ? jm.valueAt(indexOfKey) : W;
            int indexOfKey2 = jm.indexOfKey(dd);
            valueAt2 = indexOfKey2 >= 0 ? jm.valueAt(indexOfKey2) : a0;
        }
        if (z11 || !((((z10 = drawable instanceof xm7)) || (drawable instanceof BitmapDrawable)) && uma.o() != 0 && ae6.e(32))) {
            X = null;
            Y = null;
            if (z11) {
                i12 = Fa;
                i10 = Ga;
                i11 = i12;
            } else {
                int i14 = Zc;
                int i15 = ad;
                i10 = bd;
                i11 = i14;
                i12 = i15;
            }
            D1(i11, Y3);
            D1(i11, H3);
            D1(i11, I3);
            D1(i11, J3);
            D1(i11, K3);
            s2.setColor(x0(null, i11, false));
            t2.setColor(x0(null, i11, false));
            u2.setColor(x0(null, i11, false));
            s2.linkColor = x0(null, i12, false);
            v2.setColor(x0(null, i11, false));
            D1(i10, C4);
            D1(i10, q4);
            D1(i10, r4);
            D1(i10, u4);
            D1(i10, x4);
            D1(i10, y4);
            D1(i10, A4);
            D1(i10, z4);
            D1(i10, v4);
            Q2.setColor(x0(null, z11 ? Ha : Ed, false));
            Drawable drawable2 = s4;
            if (z11) {
                D1(i10, drawable2);
                D1(i10, t4);
            } else {
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                Drawable drawable3 = t4;
                if (drawable3 != null) {
                    drawable3.setColorFilter(null);
                }
            }
        } else {
            if (z10) {
                bitmap = ((xm7) drawable).h;
            } else {
                if (drawable instanceof BitmapDrawable) {
                    WeakReference weakReference = ym;
                    if (weakReference == null || weakReference.get() != drawable) {
                        WeakReference weakReference2 = ym;
                        if (weakReference2 != null) {
                            weakReference2.clear();
                        }
                        ym = null;
                        if (drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
                            zm = null;
                        } else {
                            ym = new WeakReference(drawable);
                            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
                            drawable.setBounds(0, 0, intrinsicWidth, 24);
                            ColorFilter colorFilter = drawable.getColorFilter();
                            ColorMatrix colorMatrix = new ColorMatrix();
                            colorMatrix.setSaturation(1.3f);
                            am.o2(colorMatrix, 0.94f);
                            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                            drawable.draw(new Canvas(createBitmap));
                            drawable.setColorFilter(colorFilter);
                            Utilities.blurBitmap(createBitmap, 3);
                            zm = createBitmap;
                            bitmap = createBitmap;
                        }
                    } else {
                        bitmap = zm;
                    }
                }
                bitmap = null;
            }
            if (X != bitmap) {
                X = bitmap;
                Bitmap bitmap2 = X;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                Y = new BitmapShader(bitmap2, tileMode, tileMode);
                if (Build.VERSION.SDK_INT >= 33) {
                    Y.setFilterMode(2);
                }
                if (Z == null) {
                    Z = new Matrix();
                }
            }
            C1(-1, Y3);
            C1(-1, H3);
            C1(-1, I3);
            C1(-1, J3);
            C1(-1, K3);
            s2.setColor(-1);
            t2.setColor(-1);
            u2.setColor(-1);
            s2.linkColor = -1;
            v2.setColor(-1);
            Q2.setColor(-1);
            C1(-1, C4);
            C1(-1, q4);
            C1(-1, r4);
            C1(-1, u4);
            C1(-1, x4);
            C1(-1, y4);
            C1(-1, A4);
            C1(-1, z4);
            C1(-1, v4);
        }
        f2.setColor(valueAt);
        g2.setColor(valueAt2);
        if (Y == null || !(jm.indexOfKey(i13) < 0 || (drawable instanceof xm7) || (drawable instanceof BitmapDrawable))) {
            f2.setColorFilter(null);
            f2.setShader(null);
            g2.setColorFilter(null);
            g2.setShader(null);
            h2.setAlpha(z11 ? 0 : 21);
            return;
        }
        ColorMatrix colorMatrix2 = new ColorMatrix();
        if (drawable instanceof xm7) {
            if (((xm7) drawable).s >= 0.0f) {
                colorMatrix2.setSaturation(1.6f);
                am.o2(colorMatrix2, I.o() ? 0.97f : 0.92f);
                am.h(colorMatrix2, I.o() ? 0.12f : -0.06f);
            } else {
                colorMatrix2.setSaturation(1.1f);
                am.o2(colorMatrix2, I.o() ? 0.4f : 0.8f);
                am.h(colorMatrix2, I.o() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix2.setSaturation(1.6f);
            am.o2(colorMatrix2, I.o() ? 0.9f : 0.84f);
            am.h(colorMatrix2, I.o() ? -0.04f : 0.06f);
        }
        f2.setFilterBitmap(true);
        f2.setShader(Y);
        f2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        f2.setAlpha(ru7.d4);
        g2.setFilterBitmap(true);
        g2.setShader(Y);
        ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
        am.i(colorMatrix3, 0.26f);
        j1();
        am.o2(colorMatrix3, 0.92f);
        g2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
        g2.setAlpha(ru7.d4);
        h2.setAlpha(0);
    }

    public static pg0 i0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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
        return new pg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean i1(ewb ewbVar) {
        return ewbVar != null ? ewbVar.f() : uma.C0;
    }

    public static void j(boolean z10, boolean z11) {
        if (o2 == null || m3 == null || z10) {
            return;
        }
        K2.setColor(x0(null, Ad, false));
        J2.setColor(x0(null, zd, false));
        Q2.setColor(x0(null, Ed, false));
        U1.setColor(x0(null, Ce, false));
        V1.setColor(x0(null, Dc, false));
        W1.setColor(x0(null, De, false));
        b2.setColor(x0(null, wd, false));
        Paint paint = c2;
        int i10 = pa;
        paint.setColor(x0(null, i10, false));
        d2.setColor(x0(null, i10, false));
        TextPaint textPaint = s2;
        int i11 = Zc;
        textPaint.setColor(x0(null, i11, false));
        t2.setColor(x0(null, i11, false));
        u2.setColor(x0(null, i11, false));
        s2.linkColor = x0(null, ad, false);
        v2.setColor(x0(null, i11, false));
        f3.setColor(x0(null, G6, false));
        Paint paint2 = j2;
        int i12 = Je;
        paint2.setColor(x0(null, i12, false));
        i2.setColor(x0(null, nd, false));
        D1(be, h3);
        b97 b97Var = m3;
        int i13 = ra;
        D1(i13, b97Var);
        b97 b97Var2 = n3;
        int i14 = Uc;
        D1(i14, b97Var2);
        D1(i13, q3);
        D1(i14, r3);
        D1(Ab, y3);
        D1(Bb, z3);
        Drawable drawable = A3;
        int i15 = Cb;
        D1(i15, drawable);
        Drawable drawable2 = B3;
        int i16 = Db;
        D1(i16, drawable2);
        D1(i15, C3);
        D1(i16, D3);
        Drawable drawable3 = F3;
        int i17 = jd;
        D1(i17, drawable3);
        D1(i17, G3);
        D1(i11, H3);
        D1(i11, I3);
        D1(i11, J3);
        D1(i11, K3);
        D1(i11, L3);
        Drawable drawable4 = q4;
        int i18 = bd;
        D1(i18, drawable4);
        D1(i18, r4);
        D1(i18, u4);
        D1(i18, x4);
        D1(i18, y4);
        Drawable drawable5 = A4;
        int i19 = gd;
        D1(i19, drawable5);
        D1(i18, z4);
        D1(i18, v4);
        Drawable drawable6 = M3;
        int i20 = od;
        D1(i20, drawable6);
        Drawable drawable7 = N3;
        int i21 = pd;
        D1(i21, drawable7);
        Drawable drawable8 = O3;
        int i22 = Ib;
        D1(i22, drawable8);
        Drawable drawable9 = P3;
        int i23 = Jb;
        D1(i23, drawable9);
        D1(i20, Q3);
        D1(i21, R3);
        D1(i22, S3);
        D1(i23, T3);
        D1(i20, U3);
        D1(i21, V3);
        D1(i22, W3);
        D1(i23, X3);
        Drawable drawable10 = Z3;
        int i24 = qd;
        D1(i24, drawable10);
        D1(i11, Y3);
        D1(i24, a4);
        D1(i24, b4);
        D1(rd, c4);
        D1(sd, d4);
        D1(Kb, e4);
        D1(Lb, f4);
        D1(td, g4);
        Drawable drawable11 = i4;
        int i25 = Mb;
        D1(i25, drawable11);
        Drawable drawable12 = h4;
        int i26 = ud;
        D1(i26, drawable12);
        D1(xd, j4);
        D1(fd, k4);
        D1(i19, l4);
        Drawable drawable13 = m4;
        int i27 = yf;
        D1(i27, drawable13);
        D1(i27, n4);
        D1(i27, o4);
        D1(i26, B4);
        D1(i18, C4);
        D1(i26, D4);
        Drawable drawable14 = E4;
        int i28 = tf;
        D1(i28, drawable14);
        D1(i28, F4);
        for (int i29 = 0; i29 < 2; i29++) {
            D1(i26, G4[i29]);
            D1(vd, H4[i29]);
            D1(i25, I4[i29]);
            D1(Nb, J4[i29]);
        }
        D1(zb, O4);
        Drawable drawable15 = P4;
        int i30 = r7;
        D1(i30, drawable15);
        D1(qa, Q4);
        D1(i30, V4);
        Drawable drawable16 = W4;
        int i31 = sj;
        D1(i31, drawable16);
        D1(i30, X4);
        D1(i31, Y4);
        int i32 = 0;
        while (true) {
            jab[] jabVarArr = u3;
            if (i32 >= jabVarArr.length) {
                break;
            }
            D1(p9, jabVarArr[i32]);
            i32++;
        }
        for (int i33 = 0; i33 < 5; i33++) {
            Drawable[][] drawableArr = U4;
            B1(drawableArr[i33][0], x0(null, Ze, false), false);
            B1(drawableArr[i33][0], x0(null, ld, false), true);
            B1(drawableArr[i33][1], x0(null, af, false), false);
            B1(drawableArr[i33][1], x0(null, md, false), true);
        }
        Drawable[] drawableArr2 = T4;
        B1(drawableArr2[0], x0(null, jf, false), false);
        B1(drawableArr2[0], x0(null, kf, false), true);
        B1(drawableArr2[1], x0(null, Hc, false), false);
        B1(drawableArr2[1], x0(null, Ic, false), true);
        Drawable[] drawableArr3 = S4;
        C1(x0(null, hf, false), drawableArr3[0]);
        C1(x0(null, Gc, false), drawableArr3[1]);
        Drawable[] drawableArr4 = M4;
        C1(x0(null, Bd, false), drawableArr4[0]);
        C1(x0(null, Ob, false), drawableArr4[1]);
        Drawable[] drawableArr5 = N4;
        C1(x0(null, i20, false), drawableArr5[0]);
        C1(x0(null, i22, false), drawableArr5[1]);
        D1(Ke, i3);
        D1(i12, j3);
        int x02 = x0(null, qc, false) == -1 ? x0(null, rb, false) : -1;
        C1(x02, K4[1]);
        C1(x02, L4[1]);
        C1(x0(null, da, false), R4);
        if (z11 || b) {
            if (!uma.C0 || b) {
                return;
            }
            h();
        } else {
            h();
            g(d0);
        }
    }

    public static boolean j0(iwb iwbVar, hwb hwbVar, boolean z10) {
        boolean z11 = false;
        if (hwbVar == null || iwbVar == null || iwbVar.c0 == null) {
            return false;
        }
        int i10 = hwbVar.a;
        boolean z12 = i10 == iwbVar.Z;
        iwbVar.b0.remove(i10);
        iwbVar.c0.remove(hwbVar);
        TLRPC.TL_theme tL_theme = hwbVar.r;
        if (tL_theme != null) {
            iwbVar.d0.remove(tL_theme.id);
        }
        dwb dwbVar = hwbVar.y;
        if (dwbVar != null) {
            dwbVar.a();
        }
        if (z12) {
            iwbVar.u(((hwb) iwbVar.c0.get(0)).a);
        }
        if (z10) {
            z1(iwbVar, true, false, false, false, false);
            if (hwbVar.r != null) {
                li7 s12 = li7.s1(hwbVar.t);
                if (z12 && iwbVar == J) {
                    z11 = true;
                }
                s12.J4(iwbVar, hwbVar, z11, true);
            }
        }
        return z12;
    }

    public static boolean j1() {
        return I.o();
    }

    public static void k() {
        Paint paint = j0;
        if (paint == null) {
            return;
        }
        paint.setColor(x0(null, d7, false));
        l0.setColor(x0(null, K6, false));
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = q0;
            int length = drawableArr.length;
            int i11 = J7;
            if (i10 >= length) {
                z99 z99Var = u1;
                z99Var.a0 = true;
                int i12 = M7;
                z99Var.M(x0(null, i12, true), "Arrow1");
                u1.M(x0(null, i12, true), "Arrow2");
                u1.M(x0(null, i11, true), "Box2");
                u1.M(x0(null, i11, true), "Box1");
                u1.j();
                C1 = false;
                u1.F(true);
                z99 z99Var2 = x1;
                z99Var2.a0 = true;
                int i13 = e9;
                z99Var2.M(x0(null, i13, true), "Arrow");
                x1.M(x0(null, i13, true), "Line");
                x1.j();
                z99 z99Var3 = y1;
                z99Var3.a0 = true;
                z99Var3.M(x0(null, i13, true), "Arrow");
                y1.M(x0(null, i13, true), "Line");
                y1.j();
                z99 z99Var4 = z1;
                z99Var4.a0 = true;
                int i14 = c9;
                z99Var4.M(x0(null, i14, true), "Line 1");
                z1.M(x0(null, i14, true), "Line 2");
                z1.M(x0(null, i14, true), "Line 3");
                z1.M(x0(null, i13, true), "Cup Red");
                z1.M(x0(null, i13, true), "Box");
                z1.j();
                B1 = false;
                z99 z99Var5 = v1;
                z99Var5.a0 = true;
                z99Var5.M(x0(null, i14, true), "Arrow");
                v1.M(x0(null, i13, true), "Box2");
                v1.M(x0(null, i13, true), "Box1");
                v1.j();
                A1 = false;
                z99 z99Var6 = w1;
                z99Var6.a0 = true;
                z99Var6.M(x0(null, i13, true), "Arrow1");
                w1.M(x0(null, d9, true), "Arrow2");
                w1.M(x0(null, i13, true), "Box2");
                w1.M(x0(null, i13, true), "Box1");
                w1.j();
                int x02 = x0(null, G6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                v3 = new PorterDuffColorFilter(x02, mode);
                w3 = new PorterDuffColorFilter(x0(null, Wc, false), mode);
                ss8.d().b();
                return;
            }
            D1(i11, drawableArr[i10]);
            i10++;
        }
    }

    public static iwb k0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            iwb iwbVar = new iwb();
            iwbVar.a = str;
            iwbVar.G = tL_theme;
            iwbVar.b = file.getAbsolutePath();
            iwbVar.F = djc.t0;
            String[] strArr = new String[1];
            G(S0(new File(iwbVar.b), null, strArr), iwbVar);
            if (TextUtils.isEmpty(strArr[0])) {
                g0 = null;
                return iwbVar;
            }
            String str2 = strArr[0];
            iwbVar.c = a4d.d(str2).getAbsolutePath();
            try {
                Uri parse = Uri.parse(str2);
                iwbVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            iwbVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            iwbVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            iwbVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && am.T1(queryParameter3.charAt(6))) {
                                iwbVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && am.T1(queryParameter3.charAt(13))) {
                                iwbVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && am.T1(queryParameter3.charAt(20))) {
                                iwbVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            iwbVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        iwbVar.E = Utilities.z(queryParameter2).intValue();
                    }
                    if (iwbVar.E == 0) {
                        iwbVar.E = 50;
                    }
                }
            } catch (Throwable th2) {
                lf4.g(th2, true);
            }
            return iwbVar;
        } catch (Exception e10) {
            lf4.g(e10, true);
            return null;
        }
    }

    public static boolean k1() {
        return !I.o();
    }

    public static void l(boolean z10) {
        iwb iwbVar;
        if (M == null) {
            if (z10) {
                iwb iwbVar2 = I;
                iwb iwbVar3 = J;
                if (iwbVar2 != iwbVar3) {
                    if (iwbVar2 == null || !(iwbVar3 == null || iwbVar2.o() == J.o())) {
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
            iwb iwbVar4 = K;
            if (iwbVar4 != null && iwbVar4.o() && o != 0 && (iwbVar = L) != null) {
                iwbVar4 = iwbVar;
            }
            iwb iwbVar5 = I;
            if (iwbVar5 != iwbVar4) {
                if (iwbVar5 == null || !(iwbVar4 == null || iwbVar5.o() == iwbVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    K1(iwbVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static Paint l0(int i10) {
        Paint paint = Dm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static boolean l1(hwb hwbVar) {
        iwb iwbVar = hwbVar.b;
        if (iwbVar == null) {
            return false;
        }
        if (iwbVar.k().equals("Blue") && hwbVar.a == 99) {
            return true;
        }
        if (hwbVar.b.k().equals("Day") && hwbVar.a == 9) {
            return true;
        }
        return (hwbVar.b.k().equals("Night") || hwbVar.b.k().equals("Dark Blue")) && hwbVar.a == 0;
    }

    public static void m(Paint paint) {
        paint.setShadowLayer(am.O(1.0f), 0.0f, am.O(0.33f), a);
    }

    public static Bitmap m0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        bo5 c10 = bo5.c(str);
        u3d d10 = i4d.d(str);
        if (d10 == null && document != null) {
            gf4.H(djc.t0);
            File L10 = gf4.L(document, null, true, true);
            if (L10.exists()) {
                d10 = i4d.e(c10, new hgb(L10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = djc.t0;
        tvb tvbVar = new tvb(z10, str, (byte) 0);
        dr3 dr3Var = g4d.e;
        am.f3(new o1c(i10, (Object) str, (Object) tvbVar, (byte) 8));
        return null;
    }

    public static void m1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (zArr[i10]) {
            return;
        }
        if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && djc.h(i10).o()) {
            zArr[i10] = true;
            TL_account.getThemes getthemes = new TL_account.getThemes();
            getthemes.format = "android";
            if (!rx6.d0(i10).B0.isEmpty()) {
                getthemes.hash = E[i10];
            }
            if (o21.a) {
                Log.i("theme", "loading remote themes, hash " + getthemes.hash);
            }
            ConnectionsManager.getInstance(i10).sendRequest(getthemes, new nx0(i10, (byte) 6));
        }
    }

    public static void n() {
        if (A0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = p9;
            int i12 = g9;
            int i13 = Z8;
            int i14 = X8;
            if (i10 >= 2) {
                C0.setColor(x0(null, i14, false));
                D0.setColor(x0(null, i13, false));
                TextPaint textPaint = F0;
                int x02 = x0(null, m9, false);
                textPaint.linkColor = x02;
                textPaint.setColor(x02);
                t0.setColor(x0(null, t9, false));
                u0.setColor(x0(null, s9, false));
                H0.setColor(x0(null, q9, false));
                I0.setColor(x0(null, r9, false));
                TextPaint textPaint2 = J0;
                int i15 = Xl;
                textPaint2.setColor(x0(null, i15, false));
                TextPaint textPaint3 = K0;
                int i16 = W8;
                textPaint3.setColor(x0(null, i16, false));
                L0.setColor(x0(null, i16, false));
                TextPaint textPaint4 = M0;
                int i17 = f9;
                textPaint4.setColor(x0(null, i17, false));
                N0.setColor(x0(null, i17, false));
                Paint paint = v0;
                int i18 = U8;
                paint.setColor(x0(null, i18, false));
                Paint paint2 = x0;
                int i19 = V8;
                paint2.setColor(x0(null, i19, false));
                y0.setColor(x0(null, i11, false));
                w0.setColor(x0(null, x9, false));
                O0.setColor(x0(null, p6, false));
                P0.setColor(x0(null, A6, false));
                D1(a9, Z0);
                Drawable drawable = a1;
                int i20 = b9;
                D1(i20, drawable);
                D1(u9, S0);
                D1(G6, R0);
                Drawable drawable2 = U0;
                int i21 = v9;
                D1(i21, drawable2);
                D1(i21, V0);
                D1(w9, W0);
                D1(y9, X0);
                D1(i20, j1);
                D1(i20, k1);
                D1(i15, l1);
                D1(i20, Y0);
                Drawable drawable3 = b1;
                int i22 = B9;
                D1(i22, drawable3);
                D1(i22, c1);
                D1(i22, d1);
                D1(i18, m1);
                D1(Z5, n1);
                D1(ok, o1);
                D1(i19, p1);
                D1(i19, q1);
                D1(i19, r1);
                D1(i12, t1);
                D1(z9, e1);
                D1(A9, i1);
                D1(A8, s1);
                m1a m1aVar = f1;
                int i23 = j9;
                D1(i23, m1aVar);
                D1(i23, g1);
                D1(i23, h1);
                return;
            }
            A0[i10].setColor(x0(null, i14, false));
            B0[i10].setColor(x0(null, i13, false));
            TextPaint textPaint5 = E0[i10];
            int x03 = x0(null, i12, false);
            textPaint5.linkColor = x03;
            textPaint5.setColor(x03);
            G0[i10].setColor(x0(null, i11, false));
            i10++;
        }
    }

    public static ColorFilter n0(ewb ewbVar) {
        return ewbVar != null ? ewbVar.d() : v3;
    }

    public static Bitmap n1(FileInputStream fileInputStream, int i10) {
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
            Point point = am.q;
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
                lf4.g(th2, true);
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

    public static void o() {
        iwb iwbVar;
        iwb iwbVar2 = M;
        if (iwbVar2 == null) {
            return;
        }
        O = false;
        if (R && (iwbVar = J) != null) {
            t(iwbVar, true, true);
        } else if (!P) {
            t(iwbVar2, true, false);
        }
        P = false;
        M = null;
        E(false);
    }

    public static w50 o0(ca7 ca7Var) {
        HashMap hashMap = e5;
        if (hashMap == null || ca7Var == null) {
            return null;
        }
        return (w50) hashMap.get(ca7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o1(boolean z10) {
        String str;
        TLRPC.Document document;
        boolean z11;
        float f10;
        float f11;
        TLRPC.WallPaper wallPaper;
        if (d0 != null) {
            return;
        }
        iwb iwbVar = I;
        boolean z12 = iwbVar.T && iwbVar.Z == n;
        hwb i10 = iwbVar.i(false);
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
        iwb iwbVar2 = I;
        dwb dwbVar = iwbVar2.j0;
        if (dwbVar != null) {
            f11 = dwbVar.k;
        } else {
            if (i10 == null) {
                f10 = iwbVar2.E;
                int i11 = (int) f10;
                if (!z10) {
                    cr3 cr3Var = Utilities.i;
                    tw6 tw6Var = new tw6(dwbVar, str, i11, z11, document, z12);
                    d = tw6Var;
                    cr3Var.b(tw6Var);
                    return;
                }
                Drawable p12 = p1(dwbVar, str, i11, z11, document, z12);
                O();
                if (!b) {
                    i(p12);
                    g(p12);
                }
                ru7.e().k(ru7.E4, new Object[0]);
                return;
            }
            f11 = i10.p;
        }
        f10 = f11 * 100.0f;
        int i112 = (int) f10;
        if (!z10) {
        }
    }

    public static void p() {
        if (Q1 == null) {
            return;
        }
        P1.setColor(x0(null, G6, false));
        P1.linkColor = x0(null, J6, false);
        D1(oi, Q1);
        D1(pi, R1);
    }

    public static File p0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            lf4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                try {
                    Typeface typeface = am.a;
                    am.D(open2, new FileOutputStream(file));
                    open2.close();
                } finally {
                }
            } catch (Exception e11) {
                lf4.g(e11, true);
            }
        }
        return file;
    }

    public static Drawable p1(dwb dwbVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        ao2 H10 = H(I, dwbVar, jm, str, g0, f0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) H10.d;
        h0 = bool != null ? bool.booleanValue() : h0;
        Boolean bool2 = (Boolean) H10.e;
        i0 = bool2 != null ? bool2.booleanValue() : i0;
        Boolean bool3 = (Boolean) H10.f;
        V = bool3 != null ? bool3.booleanValue() : V;
        Drawable drawable = (Drawable) H10.b;
        d0 = drawable != null ? drawable : d0;
        int[] q10 = am.q(drawable);
        int i11 = q10[0];
        b0 = i11;
        W = i11;
        int i12 = q10[1];
        c0 = i12;
        a0 = i12;
        h();
        return drawable;
    }

    public static void q(float f10, float f11, int i10, int i11) {
        r(X, Y, Z, i10, i11, f10, f11);
    }

    public static String q0(TLRPC.ThemeSettings themeSettings) {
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

    public static void q1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            Am[i12] = (i10 << 16) | i11;
        }
    }

    public static void r(Bitmap bitmap, BitmapShader bitmapShader, Matrix matrix, int i10, int i11, float f10, float f11) {
        if (bitmapShader == null || matrix == null) {
            return;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f12 = i10;
        float f13 = i11;
        float max = Math.max(f12 / width, f13 / height);
        matrix.reset();
        matrix.setTranslate(((f12 - (width * max)) / 2.0f) - f10, ((f13 - (height * max)) / 2.0f) - f11);
        matrix.preScale(max, max);
        bitmapShader.setLocalMatrix(matrix);
    }

    public static Drawable r0() {
        Drawable s02 = s0();
        if (s02 != null || d == null) {
            return s02;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Utilities.i.b(new vp3(countDownLatch, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Exception e10) {
            lf4.g(e10, true);
        }
        return s0();
    }

    public static int r1(float f10, int i10) {
        return f10 == 1.0f ? i10 : vo2.o(i10, i2f.b((int) (Color.alpha(i10) * f10), 0, ru7.d4));
    }

    public static void s(View view, View view2, ewb ewbVar) {
        if (view == null || view2 == null) {
            return;
        }
        int[] iArr = xm;
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view2.getLocationOnScreen(iArr);
        if (view2 instanceof pyb) {
            Bitmap bitmap = X;
            if (bitmap != null) {
                float width = bitmap.getWidth();
                i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / X.getHeight()) * width)) / 2.0f) - ((pyb) view2).J) + i10);
            } else {
                i10 = (int) (i10 + (-((pyb) view2).J));
            }
            i11 = (int) (i11 + (-((pyb) view2).K));
        }
        if (ewbVar != null) {
            ewbVar.c(i10, i11 - iArr[1], view2.getMeasuredWidth(), view2.getMeasuredHeight());
        } else {
            q(i10, i11 - iArr[1], view2.getMeasuredWidth(), view2.getMeasuredHeight());
        }
    }

    public static Drawable s0() {
        Drawable drawable = e0;
        return drawable != null ? drawable : d0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int s1() {
        vvb vvbVar;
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
                            w1();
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
            if (!g && sensor != null && (vvbVar = wm) != null) {
                e.registerListener(vvbVar, sensor, 500000);
                g = true;
                if (o21.a) {
                    lf4.b("light sensor registered");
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

    public static void t(iwb iwbVar, boolean z10, boolean z11) {
        SparseIntArray S02;
        String[] split;
        if (iwbVar != null) {
            um++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (iwbVar.b == null && iwbVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = li7.e1().edit();
                        edit.remove("theme");
                        edit.commit();
                    }
                    im.clear();
                    f0 = 0;
                    g0 = null;
                    d0 = null;
                    e0 = null;
                } else {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit2 = li7.e1().edit();
                        edit2.putString("theme", iwbVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = iwbVar.d;
                    if (str != null) {
                        S02 = S0(null, str, null);
                        im = S02;
                    } else {
                        S02 = S0(new File(iwbVar.b), null, strArr);
                        im = S02;
                    }
                    f0 = S02.get(g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (iwbVar.c != null) {
                                new File(iwbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        iwbVar.c = null;
                        g0 = null;
                    } else {
                        String str2 = strArr[0];
                        g0 = str2;
                        String absolutePath = a4d.d(str2).getAbsolutePath();
                        try {
                            String str3 = iwbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(iwbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        iwbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(g0);
                            iwbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i10 = 0; i10 < split.length; i10++) {
                                    if ("blur".equals(split[i10])) {
                                        iwbVar.h = true;
                                    } else if ("motion".equals(split[i10])) {
                                        iwbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            iwbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    iwbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && am.T1(queryParameter2.charAt(6))) {
                                        iwbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && am.T1(queryParameter2.charAt(13))) {
                                        iwbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && am.T1(queryParameter2.charAt(20))) {
                                        iwbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    iwbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            lf4.g(th2, true);
                        }
                    }
                }
                if (!z11 && M == null) {
                    K = iwbVar;
                    if (I == J) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        am.g3(new km6((byte) 5), 2100L);
                    }
                }
                I = iwbVar;
                t1(false, false);
            } catch (Exception e10) {
                lf4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                li7.s1(iwbVar.F).J4(iwbVar, iwbVar.i(false), z11, false);
            }
        }
    }

    public static int t0(ewb ewbVar) {
        boolean z10 = ewbVar instanceof ez8;
        int i10 = d6;
        if (!z10) {
            return w0(i10, ewbVar);
        }
        ProfileActivity profileActivity = ((ez8) ewbVar).a;
        int w02 = w0(i10, profileActivity.A0);
        float f10 = profileActivity.K5;
        return f10 <= 0.0f ? w02 : vo2.f(f10, w02, 318767103);
    }

    public static void t1(boolean z10, boolean z11) {
        SparseIntArray clone = im.clone();
        hwb i10 = I.i(false);
        boolean d10 = i10 != null ? i10.d(im, clone) : true;
        f(im, clone, I.o());
        e(im, clone, I.o());
        lm = d10;
        jm = clone;
        if (!z11) {
            u1(!(LaunchActivity.Q() instanceof hw1));
        }
        k();
        n();
        p();
        j(false, z10);
        am.f3(new ro3((byte) 5, !O));
    }

    public static iwb u(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                ru7.e().k(ru7.z4, new Object[0]);
                iwb iwbVar = new iwb();
                iwbVar.a = str;
                iwbVar.G = tL_theme;
                iwbVar.b = file.getAbsolutePath();
                iwbVar.F = djc.t0;
                M = C0();
                O = true;
                P = false;
                t(iwbVar, false, false);
                return iwbVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!am.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            iwb iwbVar2 = (iwb) hashMap.get(str2);
            if (iwbVar2 == null) {
                iwbVar2 = new iwb();
                iwbVar2.a = str;
                iwbVar2.F = djc.t0;
                ArrayList arrayList = F;
                arrayList.add(iwbVar2);
                G.add(iwbVar2);
                Collections.sort(arrayList, new ama((byte) 10));
            } else {
                hashMap.remove(str2);
            }
            iwbVar2.G = tL_theme;
            iwbVar2.b = file2.getAbsolutePath();
            hashMap.put(iwbVar2.k(), iwbVar2);
            y1(true, false);
            t(iwbVar2, true, false);
            return iwbVar2;
        } catch (Exception e10) {
            lf4.g(e10, true);
            return null;
        }
    }

    public static jab u0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        jab[] jabVarArr = u3;
        jab jabVar = jabVarArr[i10];
        if (jabVar != null) {
            return jabVar;
        }
        if (i10 == 0) {
            jabVarArr[0] = new egc(true);
        } else if (i10 == 1) {
            jabVarArr[1] = new fj2(true);
        } else if (i10 == 2) {
            jabVarArr[2] = new wfa(true);
        } else if (i10 == 3) {
            jabVarArr[3] = new go8(null, true);
        } else if (i10 == 4) {
            jabVarArr[4] = new ru9(true);
        } else if (i10 == 5) {
            jabVarArr[5] = new fj2();
        }
        jab jabVar2 = jabVarArr[i10];
        jabVar2.d();
        jabVar2.b(x0(null, p9, false));
        return jabVar2;
    }

    public static void u1(boolean z10) {
        Drawable drawable = d0;
        if (drawable instanceof xm7) {
            S = ((xm7) drawable).g;
        } else {
            S = 0;
        }
        d0 = null;
        e0 = null;
        o1(z10);
    }

    public static int v(int i10, int i11) {
        float alpha = Color.alpha(i11) / 255.0f;
        float alpha2 = Color.alpha(i10) / 255.0f;
        float f10 = 1.0f - alpha;
        float f11 = (alpha2 * f10) + alpha;
        if (f11 == 0.0f) {
            return 0;
        }
        return Color.argb((int) (255.0f * f11), (int) ((((Color.red(i10) * alpha2) * f10) + (Color.red(i11) * alpha)) / f11), (int) ((((Color.green(i10) * alpha2) * f10) + (Color.green(i11) * alpha)) / f11), (int) ((((Color.blue(i10) * alpha2) * f10) + (Color.blue(i11) * alpha)) / f11));
    }

    public static int v0(int i10) {
        return x0(null, i10, false);
    }

    public static void v1(boolean z10) {
        if (!z10) {
            I.v(null);
        } else {
            P = false;
            u1(true);
        }
    }

    public static int w(int i10, boolean z10, boolean z11) {
        if (z10) {
            return r1(z11 ? 0.22f : 0.12f, -1);
        }
        int i11 = z11 ? -3813931 : -1972501;
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        return O02[1] > 0.02f ? b(i11, i10) : i11;
    }

    public static int w0(int i10, ewb ewbVar) {
        Integer z02;
        return ewbVar != null ? (!ewbVar.f() || (z02 = z0(i10, ewbVar)) == null) ? ewbVar.j(i10) : z02.intValue() : x0(null, i10, false);
    }

    public static void w1() {
        SharedPreferences.Editor edit = li7.e1().edit();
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
        iwb iwbVar = J;
        if (iwbVar != null) {
            edit.putString("nighttheme", iwbVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int x(boolean z10, boolean z11, boolean z12, int i10) {
        if (z10) {
            return r1(z12 ? 0.62f : 0.18f, -1);
        }
        int i11 = z12 ? -6380376 : -2565928;
        float[] O02 = O0(3);
        Color.colorToHSV(i10, O02);
        return (!z11 || O02[1] <= 0.02f) ? i11 : b(i11, i10);
    }

    public static int x0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer z02;
        return (!uma.C0 || (z02 = z0(i10, null)) == null) ? (z10 || (sparseIntArray = km) == null || (indexOfKey = sparseIntArray.indexOfKey(i10)) < 0) ? y0(jm, i10, zArr) : km.valueAt(indexOfKey) : z02.intValue();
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
    
        lf4.g(r0, r4);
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
    
        lf4.g(r0, true);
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
    
        lf4.g(r0, r4);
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
    public static void x1(iwb iwbVar, boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        int i12;
        int i13;
        dwb dwbVar = iwbVar.j0;
        String a12 = dwbVar != null ? a1(dwbVar) : g0;
        Drawable drawable = z11 ? d0 : e0;
        if (z11 && drawable != null) {
            e0 = d0;
        }
        hwb i14 = I.i(false);
        boolean z13 = I.T && i14.a == n;
        SparseIntArray sparseIntArray = z13 ? null : jm;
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
                sparseIntArray.put(rb, i10);
                sparseIntArray.put(ub, i11);
                if (i12 != 0) {
                    sparseIntArray.put(vb, i12);
                    if (i13 != 0) {
                        sparseIntArray.put(wb, i13);
                    }
                }
                sparseIntArray.put(Rc, (i14 == null || !i14.i) ? 0 : 1);
            }
        }
        int i15 = He;
        int i16 = Ge;
        int i17 = Fe;
        int i18 = Ee;
        if (z13) {
            int i19 = 0;
            while (true) {
                int[] iArr = fm;
                if (i19 < iArr.length) {
                    int i20 = iArr[i19];
                    if ((!(drawable instanceof BitmapDrawable) && a12 == null) || (i18 != i19 && i17 != i19 && i16 != i19 && i15 != i19)) {
                        sb2.append(j9f.c(i19));
                        sb2.append("=");
                        sb2.append(i20);
                        sb2.append("\n");
                    }
                    i19++;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(iwbVar.b);
            if (sb2.length() == 0 && !(drawable instanceof BitmapDrawable) && TextUtils.isEmpty(a12)) {
                sb2.append(' ');
            }
            fileOutputStream.write(am.j1(sb2.toString()));
            if (TextUtils.isEmpty(a12)) {
                fileOutputStream.write(am.j1("WLS=" + a12 + "\n"));
                if (z11 && (drawable instanceof BitmapDrawable)) {
                    a4d.c(((BitmapDrawable) drawable).getBitmap(), Bitmap.CompressFormat.JPEG, a4d.d(a12));
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap != null) {
                    fileOutputStream.write(new byte[]{87, 80, 83, 10});
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                    fileOutputStream.write(new byte[]{10, 87, 80, 69, 10});
                }
                if (z10 && !z12) {
                    d0 = drawable;
                }
            }
            if (!z12) {
                HashMap hashMap = H;
                if (hashMap.get(iwbVar.k()) == null) {
                    ArrayList arrayList = F;
                    arrayList.add(iwbVar);
                    hashMap.put(iwbVar.k(), iwbVar);
                    G.add(iwbVar);
                    y1(true, false);
                    Collections.sort(arrayList, new ama((byte) 10));
                }
                I = iwbVar;
                if (iwbVar != J) {
                    K = iwbVar;
                }
                if (z13) {
                    im.clear();
                    t1(false, false);
                }
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putString("theme", K.k());
                edit.apply();
            }
            fileOutputStream.close();
            if (z10) {
                li7.s1(iwbVar.F).K4(iwbVar, iwbVar.i(false));
                return;
            }
            return;
        }
        for (int i21 = 0; i21 < sparseIntArray.size(); i21++) {
            int keyAt = sparseIntArray.keyAt(i21);
            int valueAt = sparseIntArray.valueAt(i21);
            if ((!(drawable instanceof BitmapDrawable) && a12 == null) || (i18 != keyAt && i17 != keyAt && i16 != keyAt && i15 != keyAt)) {
                sb2.append(j9f.c(keyAt));
                sb2.append("=");
                sb2.append(valueAt);
                sb2.append("\n");
            }
        }
        FileOutputStream fileOutputStream2 = new FileOutputStream(iwbVar.b);
        if (sb2.length() == 0) {
            sb2.append(' ');
        }
        fileOutputStream2.write(am.j1(sb2.toString()));
        if (TextUtils.isEmpty(a12)) {
        }
        if (!z12) {
        }
        fileOutputStream2.close();
        if (z10) {
        }
    }

    public static int y(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return r1(0.07f, -1);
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

    /* JADX WARN: Code restructure failed: missing block: B:39:0x006c, code lost:
    
        if (r2.i == r0.i) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b8, code lost:
    
        if (r2.i == r0.i) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00ed, code lost:
    
        if (r2.c == r0.c) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int y0(SparseIntArray sparseIntArray, int i10, boolean[] zArr) {
        int indexOfKey;
        if (Y != null && (Zc == i10 || ad == i10 || bd == i10 || Md == i10 || Od == i10 || Sd == i10)) {
            return -1;
        }
        iwb iwbVar = I;
        iwb iwbVar2 = L;
        int i11 = dd;
        int i12 = cd;
        if (iwbVar == iwbVar2) {
            int i13 = qb;
            byte b10 = n;
            if (i10 < i13 || i10 >= xb) {
                if (i10 < yb || i10 >= Kc) {
                    if (Ee != i10 && Fe != i10 && Ge != i10 && He != i10 && iwbVar.T) {
                        if (iwbVar.Z != b10) {
                            hwb hwbVar = (hwb) iwbVar.b0.get(b10);
                            hwb hwbVar2 = (hwb) iwbVar.b0.get(iwbVar.Z);
                            if (hwbVar2 != null) {
                                if (hwbVar != null) {
                                }
                            }
                        }
                        return i10 == i12 ? W : i10 == i11 ? a0 : E0(i10);
                    }
                } else if (iwbVar.T) {
                    if (iwbVar.Z != b10) {
                        hwb hwbVar3 = (hwb) iwbVar.b0.get(b10);
                        hwb hwbVar4 = (hwb) iwbVar.b0.get(iwbVar.Z);
                        if (hwbVar3 != null) {
                            if (hwbVar4 != null) {
                                if (hwbVar3.d == hwbVar4.d) {
                                    if (hwbVar3.e == hwbVar4.e) {
                                        if (hwbVar3.f == hwbVar4.f) {
                                            if (hwbVar3.g == hwbVar4.g) {
                                                if (hwbVar3.h == hwbVar4.h) {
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
            } else if (iwbVar.T) {
                if (iwbVar.Z != b10) {
                    hwb hwbVar5 = (hwb) iwbVar.b0.get(b10);
                    hwb hwbVar6 = (hwb) iwbVar.b0.get(iwbVar.Z);
                    if (hwbVar5 != null) {
                        if (hwbVar6 != null) {
                            if (hwbVar5.e == hwbVar6.e) {
                                if (hwbVar5.f == hwbVar6.f) {
                                    if (hwbVar5.g == hwbVar6.g) {
                                        if (hwbVar5.h == hwbVar6.h) {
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
            return (d6 == i10 || a7 == i10 || s8 == i10 || M8 == i10) ? valueAt | (-16777216) : valueAt;
        }
        int i14 = gm.get(i10, -1);
        if (i14 != -1 && (indexOfKey = sparseIntArray.indexOfKey(i14)) >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        if (zArr != null) {
            zArr[0] = true;
        }
        return i10 == i12 ? W : i10 == i11 ? a0 : E0(i10);
    }

    public static void y1(boolean z10, boolean z11) {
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
                iwb iwbVar = (iwb) arrayList2.get(i11);
                iwbVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", iwbVar.a);
                    jSONObject.put("path", iwbVar.b);
                    jSONObject.put("account", iwbVar.F);
                    TLRPC.TL_theme tL_theme = iwbVar.G;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        iwbVar.G.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", iwbVar.H);
                } catch (Exception e10) {
                    lf4.g(e10, true);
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
                iwb iwbVar2 = (iwb) H.get(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "Night" : "Day" : "Arctic Blue" : "Dark Blue" : "Blue");
                if (iwbVar2 == null || (arrayList = iwbVar2.c0) == null || arrayList.isEmpty()) {
                    z12 = z11;
                } else {
                    z12 = z11;
                    z1(iwbVar2, true, false, false, false, z12);
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static int z(int i10, boolean z10, boolean z11) {
        if (z10 && z11) {
            return r1(0.14f, -1);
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

    public static Integer z0(int i10, ewb ewbVar) {
        int i11;
        if (!i1(ewbVar) || i10 < 0 || i10 >= (i11 = f5)) {
            return null;
        }
        if (Am == null) {
            Am = new int[i11];
            q1(2, Ma, jc, ec, Ib, Jb);
            q1(3, Ra, ee, fe, od, pd);
            q1(1, Na, Ab, Bb, Cb, Db, Eb, Fb);
            q1(1, Pa, Rb, Sb);
            q1(1, Qa, Tb, Ub, Vb, Wb);
            q1(1, bb, Mb, Nb, Ob, Pb, Qb, Qc, Yb, Zb, kc, wc, Gc, Kb, Lb, Kd, Xb, fc, gc);
            q1(1, cb, Ec, Fc, Hc, qc, tc);
            q1(1, db, Gb, Hb, Ic, hc, ic);
            q1(2, eb, xc, yc, Bc, Cc, lc, mc);
            q1(2, fb, nc, pc, rc, sc, uc, vc, zc, Ac, hl, ql);
            q1(2, gb, jl, ll);
            q1(1, Ua, je, ke);
            q1(1, Va, re);
            q1(1, Wa, pe, qe);
            q1(1, Xa, rk);
            q1(1, Ya, Jc);
            q1(1, Fa, Dd, Id, Od, Sd);
        }
        int i12 = Am[i10];
        if (i12 == 0) {
            return null;
        }
        int i13 = 65535 & i12;
        int i14 = i12 >> 16;
        int i15 = ua;
        return i14 != 2 ? i14 != 3 ? Integer.valueOf(w0(i13, ewbVar)) : Integer.valueOf(vo2.k(w0(i13, ewbVar), w0(i15, ewbVar))) : Integer.valueOf(vo2.k(w0(i13, ewbVar), vo2.k(w0(La, ewbVar), w0(i15, ewbVar))));
    }

    public static void z1(iwb iwbVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = iwbVar.c0.size();
                int max = Math.max(0, size - iwbVar.X);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    hwb hwbVar = (hwb) iwbVar.c0.get(i10);
                    int i11 = hwbVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(hwbVar.c);
                        serializedData.writeInt32(hwbVar.d);
                        serializedData.writeInt32(hwbVar.e);
                        serializedData.writeInt32(hwbVar.f);
                        serializedData.writeInt32(hwbVar.g);
                        serializedData.writeInt32(hwbVar.h);
                        serializedData.writeBool(hwbVar.i);
                        serializedData.writeInt64(hwbVar.j);
                        serializedData.writeInt64(hwbVar.k);
                        serializedData.writeInt64(hwbVar.l);
                        serializedData.writeInt64(hwbVar.m);
                        serializedData.writeInt32(hwbVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(hwbVar.p);
                        serializedData.writeBool(hwbVar.q);
                        serializedData.writeString(hwbVar.o);
                        serializedData.writeBool(hwbVar.r != null);
                        if (hwbVar.r != null) {
                            serializedData.writeInt32(hwbVar.t);
                            hwbVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + iwbVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    ru7.e().k(ru7.v4, new Object[0]);
                }
                if (z13) {
                    li7.s1(djc.t0).K4(iwbVar, iwbVar.i(false));
                }
            }
            edit.putInt("accent_current_" + iwbVar.d, iwbVar.Z);
            edit.commit();
        } else {
            if (iwbVar.a0 != -1) {
                if (z11) {
                    hwb hwbVar2 = (hwb) iwbVar.b0.get(iwbVar.Z);
                    iwbVar.b0.remove(hwbVar2.a);
                    iwbVar.c0.remove(hwbVar2);
                    TLRPC.TL_theme tL_theme = hwbVar2.r;
                    if (tL_theme != null) {
                        iwbVar.d0.remove(tL_theme.id);
                    }
                }
                iwbVar.Z = iwbVar.a0;
                hwb i12 = iwbVar.i(false);
                if (i12 != null) {
                    iwbVar.j0 = i12.y;
                } else {
                    iwbVar.j0 = null;
                }
            }
            if (I == iwbVar) {
                t1(false, false);
            }
        }
        iwbVar.a0 = -1;
    }
}
