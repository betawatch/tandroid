// default package

import android.app.Activity;
import android.content.ClipDescription;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mk4 implements ok4, wqa, s9, u3a, ud1, i05, rc6, adf, hd2, taf, e03, ti9, ng9, rh8, kcf, jtf, an0 {
    public final Object a;

    public mk4(byte b) {
        switch (b) {
            case 26:
                this.a = new Paint();
                break;
            case 27:
                this.a = new HashMap();
                break;
            default:
                this.a = new SparseArray();
                break;
        }
    }

    @Override // adf
    public final void A0() {
        ia4 ia4Var = ((wt6) this.a).b0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override // ng9
    public final boolean B(int i) {
        return ((sh8) this.a).P.d(i) == 0;
    }

    @Override // e03
    public final void B0(b03 b03Var) {
        ls7 ls7Var = (ls7) this.a;
        ls7Var.w1 = true;
        String str = b03Var.c;
        ls7Var.G1.setText(str);
        ls7Var.C0(str, b03Var);
        ls7Var.w1 = false;
        nm.i3(new av6(this, (byte) 22), 300L);
        ls7Var.I1.requestFocus();
        ks7 ks7Var = ls7Var.I1;
        ks7Var.setSelection(ks7Var.length());
    }

    @Override // hd2
    public final boolean C0(long j) {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0357, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup C1(Activity activity, int i) {
        boolean z;
        String str;
        yf8 yf8Var;
        mm mmVar;
        int i2;
        String str2;
        zf8 zf8Var = (zf8) this.a;
        ArrayList arrayList = zf8Var.E1;
        ArrayList arrayList2 = zf8Var.F1;
        boolean z2 = false;
        boolean z3 = i != 0;
        if (z3) {
            yf8 yf8Var2 = new yf8(activity);
            TextView textView = new TextView(activity);
            yf8Var2.a = textView;
            int i3 = aje.A6;
            int i4 = zf8.H1;
            wie wieVar = zf8Var.K0;
            boolean z4 = zf8Var.C1;
            cke.X(textView, i3, wieVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z5 = ki6.a0;
            yf8Var2.addView(textView, nqh.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 17 : 64 : 72.0f, 10.0f, z5 ? 72.0f : z4 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            yf8Var2.b = textView2;
            cke.X(textView2, aje.t6, zf8Var.K0);
            vs8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(ki6.a0 ? 5 : 3);
            boolean z6 = ki6.a0;
            yf8Var2.addView(textView2, nqh.d(-2, -2.0f, z6 ? 5 : 3, z6 ? z4 ? 17 : 64 : 72.0f, 35.0f, z6 ? 72.0f : z4 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            yf8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            cke.s(imageView, aje.g6, zf8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z7 = ki6.a0;
            yf8Var2.addView(imageView, nqh.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 20.0f, 20.0f, z7 ? 20.0f : 0.0f, 0.0f));
            yf8Var = yf8Var2;
            if (!z4) {
                Switch r8 = new Switch(activity, null);
                yf8Var2.d = r8;
                int i5 = aje.G6;
                int i6 = aje.H6;
                int i7 = aje.X5;
                r8.d(i5, i6, i7, i7);
                yf8Var2.addView(r8, nqh.d(37, 40.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                yf8Var = yf8Var2;
            }
        } else {
            ?? t1Var = new t1((byte) 9, activity, z2);
            t1Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = zf8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((mm) arrayList2.get(0)).c(true);
                z = false;
            } else {
                n0d n0dVar = tL_userContact_old2.status;
                if (n0dVar == null || n0dVar.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = ki6.d0(zf8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.s(nm.M(30.0f));
            sd0Var.p(tL_userContact_old2);
            cg0 cg0Var = new cg0(activity);
            cg0Var.setRoundRadius(nm.M(40.0f));
            cg0Var.g(tL_userContact_old2, sd0Var);
            t1Var.addView(cg0Var, nqh.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            vs8.w(textView3, 1, 17.0f);
            cke.X(textView3, aje.d5, zf8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(hx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            t1Var.addView(textView3, nqh.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            yf8Var = t1Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                cke.X(textView4, aje.l5, zf8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                t1Var.addView(textView4, nqh.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                yf8Var = t1Var;
            }
        }
        if (z3) {
            yf8 yf8Var3 = yf8Var;
            int i8 = zf8Var.y1;
            char c = 2;
            if (i < i8 || i >= zf8Var.z1) {
                mmVar = (mm) arrayList.get(i - zf8Var.A1);
                int i9 = mmVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(mmVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                mmVar = (mm) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z8 = i != zf8Var.x1 - 1;
            yf8Var3.a.setText(mmVar.c(true));
            TextView textView5 = yf8Var3.b;
            int i10 = mmVar.c;
            if (i10 == 4) {
                str2 = ki6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = ki6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = ki6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(mmVar.a(true)) ? ki6.M0(2131751715, null) : ki6.M0(2131751714, null);
            } else {
                int indexOf = mmVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = mmVar.b.substring(0, indexOf);
                    if (mmVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = ki6.M0(2131746856, null);
                                break;
                            case 2:
                                substring = ki6.M0(2131746858, null);
                                break;
                            case 3:
                                substring = ki6.M0(2131746857, null);
                                break;
                            case 4:
                                substring = ki6.M0(2131746846, null);
                                break;
                            case 5:
                                substring = ki6.M0(2131746847, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = yf8Var3.d;
            if (r2 != null) {
                r2.c(mmVar.d, false);
            }
            yf8Var3.c.setImageResource(i2);
            yf8Var3.e = z8;
            yf8Var3.setWillNotDraw(!z8);
        }
        return yf8Var;
    }

    @Override // ti9
    public final void D() {
        ub ubVar = ((bjb) this.a).t0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    @Override // an0
    public final int D0() {
        return 0;
    }

    @Override // ud1
    public final long E0() {
        return ((rk8) this.a).getCaptionsTrimStart();
    }

    @Override // hd2
    public final boolean E1() {
        return false;
    }

    @Override // ud1
    public final void F0(ae1 ae1Var) {
        ((rk8) this.a).U(ae1Var);
    }

    @Override // ti9
    public final void G() {
        bjb bjbVar = (bjb) this.a;
        if (bjbVar.G0) {
            bjbVar.G0 = false;
        } else {
            bjbVar.O0.b(1);
            bjbVar.s((n21) n21.a.get(0));
        }
    }

    public final uu6 H1(oy4 oy4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        gz4 gz4Var = (gz4) sparseArray.get(oy4Var.a);
        if (gz4Var == null) {
            int i = oy4Var.b;
            int i2 = oy4Var.a;
            long j = oy4Var.d;
            String str = oy4Var.e;
            gz4Var = new gz4(oy4Var, new uu6(i, i2, oy4Var.f, oy4Var.g, oy4Var.h, oy4Var.i, j, oy4Var.j, str, oy4Var.c));
            sparseArray.put(i2, gz4Var);
        }
        return gz4Var.b;
    }

    @Override // ud1
    public final ae1 I() {
        n56 n56Var = ((rk8) this.a).D0;
        for (int i = 0; i < n56Var.getChildCount(); i++) {
            if (n56Var.getChildAt(i) instanceof ae1) {
                return (ae1) n56Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // taf
    public final void I0() {
        ((xp7) this.a).e.execute(new av6(this, (byte) 17));
    }

    @Override // hd2
    public final boolean J() {
        return true;
    }

    @Override // ng9
    public final boolean J0(int i) {
        sh8 sh8Var = (sh8) this.a;
        lu6 lu6Var = sh8Var.N;
        return sh8Var.b.containsKey(lu6Var != null ? Integer.valueOf(((uu6) lu6Var.e.get(i)).C) : ((yu6) sh8Var.f.get(i)).B);
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a != 2 || qb7Var.g0.d.w == characterStyle || od2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        wb7 wb7Var = qb7Var.g0;
        bb7 bb7Var = wb7Var.d;
        bb7Var.w = uRLSpan;
        bb7Var.v = null;
        yv1 yv1Var = wb7Var.c;
        if (yv1Var != null && url != null) {
            yv1Var.Fb(url, true);
        }
        qb7Var.h(od2Var);
    }

    @Override // ud1
    public final void K0(long j) {
        ea4 ea4Var;
        PhotoViewer photoViewer = ((rk8) this.a).Y1;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null || (ea4Var = ccfVar.d) == null || !ea4Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    public final ClipDescription K1() {
        return ((yw5) this.a).getDescription();
    }

    @Override // hd2
    public final boolean L() {
        return false;
    }

    @Override // u3a
    public final xo6 L0() {
        return null;
    }

    @Override // hd2
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override // ok4
    public final ByteBuffer M() {
        wu6 wu6Var = (wu6) this.a;
        wu6Var.p.c();
        return (ByteBuffer) wu6Var.p.f;
    }

    @Override // ud1
    public final void M0(n74 n74Var) {
        ((rk8) this.a).m0(n74Var);
    }

    @Override // an0
    public final int M1() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return aje.q1(profileActivity.t2(), nn0Var.a(nn0Var.b));
    }

    @Override // hd2
    public final int N() {
        return 0;
    }

    @Override // ti9
    public final void N0() {
        bjb bjbVar = (bjb) this.a;
        if (bjbVar.n0 != null) {
            bjbVar.x0(null, true);
        }
        bjbVar.H0.setViewHidden(true);
    }

    @Override // an0
    public final int O0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return ro2.f(profileActivity.t2(), 352321535, nn0Var.a(nn0Var.d));
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // hd2
    public final om8 Q1() {
        return null;
    }

    @Override // hd2
    public final hw1 R() {
        return null;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // ud1
    public final long S() {
        return ((rk8) this.a).getCaptionsVideoPosition();
    }

    @Override // hd2
    public final boolean S1(long j) {
        return false;
    }

    public final void T1(int i, long j) {
        qs6 qs6Var = (qs6) this.a;
        if (i == 136) {
            qs6Var.h(i);
            qs6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            qs6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            qs6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            qs6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (qs6Var.C) {
                return;
            }
            qs6Var.g(i);
            if (qs6Var.K == -1) {
                qs6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (qs6Var.C) {
                return;
            }
            qs6Var.g(i);
            if (qs6Var.J == -1) {
                qs6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw c78.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw c78.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            qs6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            qs6Var.h(i);
            qs6Var.B.e = j;
            return;
        }
        switch (i) {
            case yv7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    qs6Var.h(i);
                    qs6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    qs6Var.h(i);
                    qs6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    qs6Var.h(i);
                    qs6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    qs6Var.h(i);
                    qs6Var.B.f = -1;
                    return;
                } else {
                    qs6Var.h(i);
                    qs6Var.B.f = 5;
                    return;
                }
            case yv7.h2 /* 152 */:
                qs6Var.k(i).d = j == 1;
                return;
            case yv7.k2 /* 155 */:
                qs6Var.X = qs6Var.p(j);
                return;
            case yv7.o2 /* 159 */:
                qs6Var.h(i);
                qs6Var.B.Q = (int) j;
                return;
            case yv7.F2 /* 176 */:
                qs6Var.h(i);
                qs6Var.B.o = (int) j;
                return;
            case yv7.I2 /* 179 */:
                if (qs6Var.C) {
                    return;
                }
                qs6Var.g(i);
                qs6Var.H = qs6Var.p(j);
                return;
            case yv7.P2 /* 186 */:
                qs6Var.h(i);
                qs6Var.B.p = (int) j;
                return;
            case 215:
                qs6Var.h(i);
                qs6Var.B.d = (int) j;
                return;
            case yv7.H3 /* 231 */:
                qs6Var.T = qs6Var.p(j);
                return;
            case yv7.N3 /* 238 */:
                qs6Var.e0 = (int) j;
                return;
            case yv7.V3 /* 247 */:
                if (qs6Var.C) {
                    return;
                }
                qs6Var.g(i);
                qs6Var.I = (int) j;
                return;
            case yv7.Z3 /* 251 */:
                qs6Var.f0 = true;
                return;
            case 16871:
                qs6Var.h(i);
                qs6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw c78.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw c78.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw c78.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw c78.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw c78.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                qs6Var.E = j + qs6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                qs6Var.h(i);
                if (i3 == 0) {
                    qs6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    qs6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    qs6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        qs6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                qs6Var.h(i);
                qs6Var.B.r = (int) j;
                return;
            case 21682:
                qs6Var.h(i);
                qs6Var.B.t = (int) j;
                return;
            case 21690:
                qs6Var.h(i);
                qs6Var.B.s = (int) j;
                return;
            case 21930:
                qs6Var.h(i);
                qs6Var.B.a0 = j == 1;
                return;
            case 21938:
                qs6Var.h(i);
                qs6Var.B.q = (int) j;
                return;
            case 21998:
                qs6Var.h(i);
                qs6Var.B.h = (int) j;
                return;
            case 22186:
                qs6Var.h(i);
                qs6Var.B.U = j;
                return;
            case 22203:
                qs6Var.h(i);
                qs6Var.B.V = j;
                return;
            case 25188:
                qs6Var.h(i);
                qs6Var.B.R = (int) j;
                return;
            case 30114:
                qs6Var.g0 = j;
                return;
            case 30321:
                qs6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    qs6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    qs6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    qs6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        qs6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                qs6Var.h(i);
                qs6Var.B.g = (int) j;
                return;
            case 2807729:
                qs6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        qs6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            qs6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                qs6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        qs6Var.h(i);
                        int j2 = wn2.j((int) j);
                        if (j2 != -1) {
                            qs6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        qs6Var.h(i);
                        int i6 = wn2.i((int) j);
                        if (i6 != -1) {
                            qs6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        qs6Var.h(i);
                        qs6Var.B.D = (int) j;
                        return;
                    case 21949:
                        qs6Var.h(i);
                        qs6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // ti9
    public final boolean U() {
        bjb bjbVar = (bjb) this.a;
        boolean z = bjbVar.n0 == null;
        if (!z) {
            bjbVar.x0(null, true);
        }
        return z;
    }

    @Override // hd2
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override // ud1
    public final FrameLayout V() {
        return (rk8) this.a;
    }

    @Override // i05
    public final void W() {
        wr1 wr1Var = (wr1) this.a;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(false);
            wr1Var.a.setSelected(false);
        }
        View view2 = wr1Var.n;
        if (view2 == null || wr1Var.d) {
            return;
        }
        view2.callOnClick();
        wr1Var.d = true;
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override // ok4
    public final boolean X0() {
        return false;
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override // hd2
    public final boolean Y() {
        return false;
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a != 2) {
            return null;
        }
        bb7 bb7Var = qb7Var.g0.d;
        if (bb7Var.n) {
            return null;
        }
        return bb7Var.w;
    }

    @Override // ok4
    public final boolean Z0() {
        return !((wu6) this.a).p.r();
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override // rc6
    public final void a(xzb xzbVar) {
        ((xq6) this.a).r0(xzbVar);
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        Paint paint = (Paint) this.a;
        paint.setColor(xsfVar.j);
        paint.setAlpha(xsfVar.a);
        canvas.drawRect(xsfVar.b, paint);
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final oy4 a2(uu6 uu6Var) {
        gz4 gz4Var = (gz4) ((SparseArray) this.a).get(uu6Var.C);
        if (gz4Var == null || gz4Var.b != uu6Var) {
            return null;
        }
        return gz4Var.a;
    }

    @Override // rh8
    public final void b() {
        ai8 ai8Var = (ai8) this.a;
        ai8Var.a.k0();
        ai8Var.b.k0();
    }

    @Override // hd2
    public final boolean b0() {
        return c();
    }

    @Override // hd2
    public final boolean c() {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a != 2) {
            return false;
        }
        bb7 bb7Var = qb7Var.g0.d;
        return (bb7Var.n || bb7Var.i) ? false : true;
    }

    public final byte c2() {
        int read = ((b71) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // taf
    public final void d(laf lafVar) {
        xp7 xp7Var = (xp7) this.a;
        xp7Var.e.execute(new yj7(xp7Var, lafVar, (byte) 14));
    }

    @Override // taf
    public final void f(int i, int i2) {
        ((xp7) this.a).e.execute(new mu((Object) this, i, i2, (byte) 12));
    }

    @Override // kcf
    public final void g(float f) {
        xk8 xk8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        if (photoViewer.J2 != null || ((xk8Var = photoViewer.j0) != null && xk8Var.y)) {
            if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
            }
            if (photoViewer.A0() == -9223372036854775807L) {
                photoViewer.d3 = f;
            } else {
                photoViewer.D1((int) (f * r0));
            }
            photoViewer.m2(false);
            photoViewer.x3 = false;
        }
    }

    @Override // ud1
    public final long g0() {
        return ((rk8) this.a).getCaptionsTrimEnd();
    }

    @Override // hd2
    public final boolean g2(int i) {
        return false;
    }

    @Override // ok4
    public final float getBlurAngle() {
        return ((wu6) this.a).t;
    }

    @Override // ok4
    public final float getBlurExcludeBlurSize() {
        return ((wu6) this.a).s;
    }

    @Override // ok4
    public final PointF getBlurExcludePoint() {
        return ((wu6) this.a).r;
    }

    @Override // ok4
    public final float getBlurExcludeSize() {
        return ((wu6) this.a).q;
    }

    @Override // ok4
    public final int getBlurType() {
        return ((wu6) this.a).n;
    }

    @Override // ok4
    public final float getContrastValue() {
        return h50.B(((wu6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // ok4
    public final float getEnhanceValue() {
        return ((wu6) this.a).a / 100.0f;
    }

    @Override // ok4
    public final float getExposureValue() {
        return ((wu6) this.a).c / 100.0f;
    }

    @Override // ok4
    public final float getFadeValue() {
        return ((wu6) this.a).g / 100.0f;
    }

    @Override // ok4
    public final float getGrainValue() {
        return (((wu6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // ok4
    public final float getHighlightsValue() {
        return h50.A(((wu6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // ok4
    public final float getSaturationValue() {
        float f = ((wu6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // ok4
    public final float getShadowsValue() {
        return h50.A(((wu6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // ok4
    public final float getSharpenValue() {
        return h50.B(((wu6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // ok4
    public final float getSoftenSkinValue() {
        return ((wu6) this.a).b / 100.0f;
    }

    @Override // ok4
    public final int getTintHighlightsColor() {
        return ((wu6) this.a).i;
    }

    @Override // ok4
    public final float getTintHighlightsIntensityValue() {
        return ((wu6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // ok4
    public final int getTintShadowsColor() {
        return ((wu6) this.a).h;
    }

    @Override // ok4
    public final float getTintShadowsIntensityValue() {
        return ((wu6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // ok4
    public final float getVignetteValue() {
        return ((wu6) this.a).l / 100.0f;
    }

    @Override // ok4
    public final float getWarmthValue() {
        return ((wu6) this.a).e / 100.0f;
    }

    @Override // taf
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((xp7) this.a).t = true;
        }
        xp7 xp7Var = (xp7) this.a;
        xp7Var.s = j;
        xp7Var.e.execute(new zq2((Object) this, j, z, (byte) 1));
    }

    @Override // rc6
    public final void h1(TLObject tLObject) {
        if (tLObject instanceof xzb) {
            nm.i3(new vm6((Object) this, (Object) tLObject, (byte) 11), 200L);
        }
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override // kcf
    public final void i(float f) {
        jk8 jk8Var;
        jk8 jk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        xk8 xk8Var = photoViewer.j0;
        if (xk8Var != null && xk8Var.y && (jk8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - lcf.S;
            jk8Var2.R = xk8Var;
            if (jk8Var2.d0 != 0) {
                jk8Var2.d0 = 0L;
                jk8Var2.j0 = null;
                jk8Var2.i0 = null;
                jk8Var2.h0 = null;
                jk8Var2.b(-1);
            }
            if (i != 0) {
                jk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (jk8Var2.n != i2) {
                    jk8Var2.n = i2;
                }
            }
            jk8Var2.H = nm.h0((int) (((long) (xk8Var.getVideoDuration() * f)) / 1000), false, false);
            jk8Var2.I = (int) Math.ceil(jk8Var2.J.measureText(r0));
            jk8Var2.invalidate();
            if (jk8Var2.f != null) {
                Utilities.e.a(jk8Var2.f);
            }
            double videoDuration = (f * xk8Var.getVideoDuration()) / 1000.0d;
            jk8Var2.S = videoDuration;
            String b = xk8Var.b((int) videoDuration);
            if (b != null) {
                jk8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (jk8Var = photoViewer.v3) != null) {
            jk8Var.e(photoViewer.V4, f, photoViewer.t3.h - lcf.S);
        }
        ((PhotoViewer) this.a).m2(true);
        ((PhotoViewer) this.a).S2();
    }

    @Override // hd2
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    public final void i1(StringBuilder sb, Iterator it) {
        gx5 gx5Var = (gx5) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(gx5.b(entry.getKey()));
            sb.append("=");
            sb.append(gx5.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) gx5Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(gx5.b(entry2.getKey()));
                sb.append("=");
                sb.append(gx5.b(entry2.getValue()));
            }
        }
    }

    @Override // hd2
    public final boolean j() {
        return true;
    }

    @Override // rh8
    public final void j0(String str) {
        ((ai8) this.a).u0(str);
    }

    public final int j2() {
        return ((c2() & 255) << 24) | ((c2() & 255) << 16) | ((c2() & 255) << 8) | (c2() & 255);
    }

    @Override // taf
    public final void k(float f) {
        ((xp7) this.a).e.execute(new su(this, f, (byte) 3));
    }

    @Override // hd2
    public final dhe k2() {
        return ((qb7) ((vs) this.a).d).e;
    }

    @Override // an0
    public final int l() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return aje.q1(profileActivity.t2(), nn0Var.a(nn0Var.e));
    }

    @Override // an0
    public final int l0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return ro2.f(profileActivity.t2(), 553648127, nn0Var.a(nn0Var.c));
    }

    @Override // u3a
    public final boolean l1(int i) {
        return true;
    }

    @Override // ud1
    public final void m(boolean z) {
        rk8 rk8Var = (rk8) this.a;
        PhotoViewer photoViewer = rk8Var.Y1;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            if (z) {
                if (ccfVar.c0()) {
                    rk8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (rk8Var.X1) {
                rk8Var.X1 = false;
                if (photoViewer.K2 || photoViewer.U0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    public final int m2() {
        return ((c2() & Byte.MAX_VALUE) << 21) | ((c2() & Byte.MAX_VALUE) << 14) | ((c2() & Byte.MAX_VALUE) << 7) | (c2() & Byte.MAX_VALUE);
    }

    @Override // rc6
    public final void n0(xzb xzbVar, TLObject tLObject) {
        xq6 xq6Var = (xq6) this.a;
        ArrayList arrayList = xq6Var.m0;
        if (tLObject instanceof rbd) {
            xzb xzbVar2 = ((rbd) tLObject).invite;
            xq6Var.n0(xzbVar2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((xzb) arrayList.get(i)).link.equals(xzbVar.link)) {
                    if (!xzbVar2.revoked) {
                        arrayList.set(i, xzbVar2);
                        xq6Var.w0(true);
                        return;
                    } else {
                        rq6 t0 = xq6Var.t0();
                        arrayList.remove(i);
                        xq6Var.n0.add(0, xzbVar2);
                        xq6Var.v0(t0);
                        return;
                    }
                }
            }
        }
    }

    @Override // hd2
    public final boolean n1() {
        return false;
    }

    public final void n2(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((b71) this.a).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // ud1
    public final FrameLayout o() {
        return ((rk8) this.a).Y1.i0;
    }

    @Override // taf
    public final void o0() {
        ((xp7) this.a).b();
    }

    @Override // hd2
    public final /* synthetic */ boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    public final void o2(long j, int i, long j2) {
        qs6 qs6Var = (qs6) this.a;
        qs6Var.q0.getClass();
        if (i == 128) {
            qs6Var.k(i).h = null;
            qs6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            qs6Var.f0 = false;
            qs6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            ps6 ps6Var = new ps6();
            ps6Var.o = -1;
            ps6Var.p = -1;
            ps6Var.q = -1;
            ps6Var.r = -1;
            ps6Var.s = -1;
            ps6Var.t = 0;
            ps6Var.u = -1;
            ps6Var.v = 0.0f;
            ps6Var.w = 0.0f;
            ps6Var.x = 0.0f;
            ps6Var.y = null;
            ps6Var.z = -1;
            ps6Var.A = -1;
            ps6Var.B = -1;
            ps6Var.C = -1;
            ps6Var.D = 1000;
            ps6Var.E = yv7.d3;
            ps6Var.F = -1.0f;
            ps6Var.G = -1.0f;
            ps6Var.H = -1.0f;
            ps6Var.I = -1.0f;
            ps6Var.J = -1.0f;
            ps6Var.K = -1.0f;
            ps6Var.L = -1.0f;
            ps6Var.M = -1.0f;
            ps6Var.N = -1.0f;
            ps6Var.O = -1.0f;
            ps6Var.Q = 1;
            ps6Var.R = -1;
            ps6Var.S = -1;
            ps6Var.T = 8000;
            ps6Var.U = 0L;
            ps6Var.V = 0L;
            ps6Var.X = false;
            ps6Var.b0 = true;
            ps6Var.c0 = "eng";
            qs6Var.B = ps6Var;
            ps6Var.a = qs6Var.y;
            return;
        }
        if (i == 187) {
            if (qs6Var.C) {
                return;
            }
            qs6Var.g(i);
            qs6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            qs6Var.D = -1;
            qs6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            qs6Var.h(i);
            qs6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = qs6Var.u;
            if (j3 != -1 && j3 != j) {
                throw c78.a("Multiple Segment elements not supported", null);
            }
            qs6Var.u = j;
            qs6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (qs6Var.C) {
                return;
            }
            qs6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (qs6Var.P == -1 || qs6Var.S) {
                qs6Var.m();
                return;
            } else {
                qs6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            ms6 ms6Var = new ms6();
            ms6Var.b = -9223372036854775807L;
            ms6Var.c = -9223372036854775807L;
            qs6Var.A = ms6Var;
            return;
        }
        if (i != 183 || qs6Var.C) {
            return;
        }
        qs6Var.g(i);
        qs6Var.I = -1;
        qs6Var.J = -1L;
        qs6Var.K = -1L;
    }

    @Override // i05
    public final boolean onDown(MotionEvent motionEvent) {
        wr1 wr1Var = (wr1) this.a;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(true);
            wr1Var.a.setSelected(true);
            wr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // adf
    public final void onFirstFrameRendered() {
        wt6 wt6Var = (wt6) this.a;
        Surface surface = wt6Var.y1;
        if (surface != null) {
            wt6Var.f1.M0(surface);
            wt6Var.B1 = true;
        }
    }

    @Override // i05
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // i05
    public final void onLongPress(MotionEvent motionEvent) {
        wr1 wr1Var = (wr1) this.a;
        yv1 yv1Var = wr1Var.x;
        if (wr1Var.a != null) {
            yv1Var.p9 = ef0.b(yv1Var, wr1Var.w, yv1Var.q6, yv1Var.b(), yv1Var.Na);
            m8 m8Var = yv1Var.p9;
            if (m8Var != null) {
                wr1Var.b = m8Var;
                m8Var.setOnDismissListener(new y6(wr1Var, (byte) 3));
                yv1Var.E0.I0();
                yv1Var.G0.R = false;
                ImageView imageView = wr1Var.w;
                yv1Var.ac(imageView);
                yv1Var.F6(false, imageView != yv1Var.C1, 0.3f);
                yv1Var.P7(false);
                nt1 nt1Var = yv1Var.S3;
                if (nt1Var != null) {
                    nt1Var.d(1, true);
                }
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var == null || rs1Var.getEditField() == null) {
                    return;
                }
                yv1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // i05
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // i05
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        wr1 wr1Var = (wr1) this.a;
        if (wr1Var.e || (view = wr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        wr1Var.e = true;
        return true;
    }

    @Override // adf
    public final void p0() {
        wt6 wt6Var = (wt6) this.a;
        if (wt6Var.y1 != null) {
            wt6Var.Y0(0, 1);
        }
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a != 2 || i != 1) {
            return false;
        }
        bb7 bb7Var = qb7Var.g0.d;
        if (bb7Var.n) {
            return false;
        }
        j2d j2dVar = bb7Var.v;
        return j2dVar == null || (j2dVar instanceof p2d);
    }

    public final void p2(int i, String str) {
        qs6 qs6Var = (qs6) this.a;
        if (i == 133) {
            qs6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            qs6Var.h(i);
            qs6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                qs6Var.y = str.equals("webm");
                return;
            }
            throw c78.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            qs6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            qs6Var.h(i);
            qs6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            qs6Var.h(i);
            qs6Var.B.c0 = str;
        }
    }

    @Override // u3a
    public final void q(int i) {
        fk5 fk5Var = (fk5) this.a;
        gk5 gk5Var = fk5Var.x;
        if (i < 0 || i != fk5Var.n || fk5Var.h) {
            return;
        }
        int i2 = fk5Var.f - 1;
        boolean z = gk5Var.s1.getVisibility() == 0;
        fk5Var.f();
        if (fk5Var.f > i2) {
            gk5Var.F0(i2);
        }
        if (fk5Var.d.e() || !gk5Var.m1.Z0()) {
            return;
        }
        gk5Var.s1.e(false, z);
    }

    @Override // ng9
    public final void q0(View view, boolean z) {
        if (z == ((sh8) this.a).b0 && (view instanceof lg8)) {
            lg8 lg8Var = (lg8) view;
            lg8Var.y.h(lg8Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw c78.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q1(int i, int i2, sd3 sd3Var) {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        qs6 qs6Var = (qs6) this.a;
        q8f q8fVar = qs6Var.b;
        SparseArray sparseArray = qs6Var.c;
        z68 z68Var = qs6Var.m;
        z68 z68Var2 = qs6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (qs6Var.V == 2) {
                    ps6 ps6Var = (ps6) sparseArray.get(qs6Var.b0);
                    int i12 = qs6Var.e0;
                    z68 z68Var3 = qs6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ps6Var.c)) {
                        sd3Var.h(i2, false);
                        return;
                    }
                    z68Var3.K(i2);
                    sd3Var.g(z68Var3.a, 0, i2, false);
                    if (qs6Var.f) {
                        return;
                    }
                    byte[] bArr = z68Var3.a;
                    byte[] bArr2 = lm2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        z68Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                qs6Var.h(i);
                ps6 ps6Var2 = qs6Var.B;
                int i14 = ps6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    sd3Var.h(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ps6Var2.P = bArr3;
                sd3Var.g(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                qs6Var.h(i);
                byte[] bArr4 = new byte[i2];
                qs6Var.B.k = bArr4;
                sd3Var.g(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                sd3Var.g(bArr5, 0, i2, false);
                qs6Var.h(i);
                qs6Var.B.l = new zwe(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(z68Var.a, (byte) 0);
                sd3Var.g(z68Var.a, 4 - i2, i2, false);
                z68Var.N(0);
                qs6Var.D = (int) z68Var.C();
                return;
            }
            if (i == 25506) {
                qs6Var.h(i);
                byte[] bArr6 = new byte[i2];
                qs6Var.B.m = bArr6;
                sd3Var.g(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw c78.a("Unexpected id: " + i, null);
            }
            qs6Var.h(i);
            byte[] bArr7 = new byte[i2];
            qs6Var.B.y = bArr7;
            sd3Var.g(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (qs6Var.V == 0) {
            qs6Var.b0 = (int) q8fVar.e(sd3Var, false, true, 8);
            qs6Var.c0 = q8fVar.b;
            qs6Var.X = -9223372036854775807L;
            qs6Var.V = (byte) 1;
            z68Var2.K(0);
        }
        ps6 ps6Var3 = (ps6) sparseArray.get(qs6Var.b0);
        if (ps6Var3 == null) {
            sd3Var.h(i2 - qs6Var.c0, false);
            qs6Var.V = (byte) 0;
            return;
        }
        ps6Var3.d0.getClass();
        if (qs6Var.V == 1) {
            qs6Var.n(sd3Var, 3);
            int i16 = (z68Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                qs6Var.Z = 1;
                int[] iArr2 = qs6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                qs6Var.a0 = iArr2;
                iArr2[0] = (i2 - qs6Var.c0) - 3;
            } else {
                qs6Var.n(sd3Var, 4);
                int i17 = (z68Var2.a[3] & yv7.d4) + 1;
                qs6Var.Z = i17;
                int[] iArr3 = qs6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                qs6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - qs6Var.c0) - 4;
                    int i19 = qs6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = qs6Var.Z - 1;
                        iArr = qs6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            qs6Var.n(sd3Var, i9);
                            int i23 = z68Var2.a[i22] & 255;
                            int[] iArr4 = qs6Var.a0;
                            i10 = iArr4[i20] + i23;
                            iArr4[i20] = i10;
                            if (i23 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                    }
                    iArr[i8] = ((i2 - qs6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw c78.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = qs6Var.Z - 1;
                        int[] iArr5 = qs6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - qs6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        qs6Var.n(sd3Var, i28);
                        if (z68Var2.a[i26] == 0) {
                            throw c78.a("No valid varint length mask found", null);
                        }
                        int i29 = i11;
                        while (true) {
                            if (i29 >= i15) {
                                i5 = i15;
                                b2 = b3;
                                i6 = i11;
                                j = 0;
                                i7 = i28;
                                break;
                            }
                            i5 = i15;
                            int i30 = 1 << (7 - i29);
                            i6 = i11;
                            if ((z68Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                qs6Var.n(sd3Var, i7);
                                b2 = b3;
                                j = z68Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (z68Var2.a[i28] & 255);
                                    i28++;
                                }
                                if (i24 > 0) {
                                    j -= (1 << ((i29 * 7) + 6)) - 1;
                                }
                            } else {
                                i29++;
                                i11 = i6;
                                i15 = i5;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i31 = (int) j;
                        int[] iArr6 = qs6Var.a0;
                        if (i24 != 0) {
                            i31 += iArr6[i24 - 1];
                        }
                        iArr6[i24] = i31;
                        i25 += i31;
                        i24++;
                        i26 = i7;
                        i11 = i6;
                        i15 = i5;
                        b3 = b2;
                    }
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr8 = z68Var2.a;
            qs6Var.W = qs6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + qs6Var.T;
            qs6Var.d0 = (ps6Var3.f == 1 || (i == 163 && (z68Var2.a[b] & 128) == 128)) ? 1 : i4;
            qs6Var.V = b;
            qs6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = qs6Var.Y;
                if (i32 >= qs6Var.Z) {
                    qs6Var.V = (byte) 0;
                    return;
                } else {
                    qs6Var.i(ps6Var3, ((qs6Var.Y * ps6Var3.g) / 1000) + qs6Var.W, qs6Var.d0, qs6Var.r(sd3Var, ps6Var3, qs6Var.a0[i32], false), 0);
                    qs6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = qs6Var.Y;
                if (i33 >= qs6Var.Z) {
                    return;
                }
                int[] iArr7 = qs6Var.a0;
                iArr7[i33] = qs6Var.r(sd3Var, ps6Var3, iArr7[i33], true);
                qs6Var.Y++;
            }
        }
    }

    public final void q2(nz4 nz4Var, fz4 fz4Var) {
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            gz4 gz4Var = (gz4) ((SparseArray) this.a).valueAt(size);
            oy4 oy4Var = gz4Var.a;
            oy4 c = nz4Var.c(oy4Var.a, oy4Var.c);
            if (c == null) {
                c = nz4Var.c(gz4Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!fz4Var.b(gz4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c != gz4Var.a) {
                uu6 uu6Var = gz4Var.b;
                boolean z = (TextUtils.equals(uu6Var.I, c.e) && uu6Var.H == c.j && uu6Var.D == c.d) ? false : true;
                uu6Var.B = c.b;
                uu6Var.D = c.d;
                uu6Var.I = c.e;
                uu6Var.J = c.f;
                uu6Var.E = c.g;
                uu6Var.F = c.h;
                uu6Var.G = c.i;
                uu6Var.H = c.j;
                if (z) {
                    synchronized (uu6Var) {
                        uu6Var.V = false;
                        uu6Var.W = false;
                        uu6Var.m = 0L;
                        uu6Var.P = 0L;
                        uu6Var.b = c.c;
                    }
                }
                gz4Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override // u3a
    public final xo6 r0() {
        return ((fk5) this.a).x.X1;
    }

    public final void r1(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.a).remove(runnable);
        if (runnable2 != null) {
            nm.r(runnable2);
        }
    }

    @Override // ng9
    public final void s(boolean z) {
        jr5 jr5Var;
        sh8 sh8Var = (sh8) this.a;
        sh8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            jr5Var = ((e) sh8Var).parentLayout;
            jr5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        sh8Var.O.j1(true);
    }

    @Override // adf
    public final void u0(cdf cdfVar) {
        wt6 wt6Var = (wt6) this.a;
        wt6Var.Q0 = wt6Var.e(cdfVar, cdfVar.a, false, 7001);
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // s9
    public final void v(Object obj) {
        Map map = (Map) obj;
        bv4 bv4Var = (bv4) this.a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        xu4 xu4Var = (xu4) bv4Var.F.pollFirst();
        if (xu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = xu4Var.a;
            if (bv4Var.c.n(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // hd2
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // hd2
    public final String w(long j) {
        return null;
    }

    public final void w1() {
        HashMap hashMap = (HashMap) this.a;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            nm.r((Runnable) ((Map.Entry) it.next()).getValue());
        }
        hashMap.clear();
    }

    @Override // ud1
    public final wie x() {
        return ((rk8) this.a).v1;
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override // ud1
    public final ae1 y() {
        return ((rk8) this.a).W();
    }

    @Override // hd2
    public final int y0() {
        return 0;
    }

    @Override // ti9
    public final void z0() {
        bjb bjbVar = (bjb) this.a;
        bjbVar.h0.a.W();
        bjbVar.H0.setViewHidden(false);
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override // ti9
    public final void C() {
    }

    @Override // hd2
    public final void I1() {
    }

    @Override // hd2
    public final void b1() {
    }

    @Override // hd2
    public final void d2() {
    }

    @Override // hd2
    public final void i2() {
    }

    @Override // hd2
    public final void n() {
    }

    @Override // hd2
    public final void t() {
    }

    @Override // hd2
    public final void t0() {
    }

    @Override // hd2
    public final void A(od2 od2Var) {
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
    }

    @Override // hd2
    public final void F(od2 od2Var) {
    }

    @Override // u3a
    public final void F1(ArrayList arrayList) {
    }

    @Override // hd2
    public final void H0(od2 od2Var) {
    }

    @Override // hd2
    public final void O(od2 od2Var) {
    }

    @Override // hd2
    public final void O1(od2 od2Var) {
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
    }

    @Override // hd2
    public final void X(int i) {
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
    }

    @Override // adf
    public final void e(edf edfVar) {
    }

    @Override // hd2
    public final void e0(String str) {
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
    }

    @Override // hd2
    public final void f1(od2 od2Var) {
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
    }

    @Override // hd2
    public final void p(od2 od2Var) {
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
    }

    public /* synthetic */ mk4(Object obj) {
        this.a = obj;
    }

    public mk4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new xw5(uri, clipDescription, uri2);
        } else {
            this.a = new bl2((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 21);
        }
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void R1(String str, String str2) {
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override // hd2
    public final void z(od2 od2Var, float f, float f2) {
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // hd2
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
