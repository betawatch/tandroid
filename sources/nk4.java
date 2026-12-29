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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nk4 implements pk4, psa, s9, p5a, vd1, j05, vc6, wgf, id2, pef, g03, lk9, fi9, jj8, hgf, exf, an0 {
    public final Object a;

    public nk4(byte b) {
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

    @Override // wgf
    public final void A0(ygf ygfVar) {
        dv6 dv6Var = (dv6) this.a;
        dv6Var.Q0 = dv6Var.e(ygfVar, ygfVar.a, false, 7001);
    }

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override // fi9
    public final boolean B(int i) {
        return ((kj8) this.a).P.d(i) == 0;
    }

    @Override // pef
    public final void B0() {
        ((cr7) this.a).b();
    }

    @Override // id2
    public final boolean C0(long j) {
        return false;
    }

    public final void C1() {
        HashMap hashMap = (HashMap) this.a;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            nm.r((Runnable) ((Map.Entry) it.next()).getValue());
        }
        hashMap.clear();
    }

    @Override // lk9
    public final void D() {
        ub ubVar = ((wkb) this.a).t0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    @Override // an0
    public final int D0() {
        return 0;
    }

    @Override // wgf
    public final void E0() {
        ja4 ja4Var = ((dv6) this.a).b0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override // id2
    public final boolean E1() {
        return false;
    }

    @Override // vd1
    public final long F0() {
        return ((jm8) this.a).getCaptionsTrimStart();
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
    public final ViewGroup F1(Activity activity, int i) {
        boolean z;
        String str;
        qh8 qh8Var;
        mm mmVar;
        int i2;
        String str2;
        rh8 rh8Var = (rh8) this.a;
        ArrayList arrayList = rh8Var.E1;
        ArrayList arrayList2 = rh8Var.F1;
        boolean z2 = false;
        boolean z3 = i != 0;
        if (z3) {
            qh8 qh8Var2 = new qh8(activity);
            TextView textView = new TextView(activity);
            qh8Var2.a = textView;
            int i3 = yle.A6;
            int i4 = rh8.H1;
            ule uleVar = rh8Var.K0;
            boolean z4 = rh8Var.C1;
            ane.X(textView, i3, uleVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((fj6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z5 = fj6.a0;
            qh8Var2.addView(textView, euh.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 17 : 64 : 72.0f, 10.0f, z5 ? 72.0f : z4 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            qh8Var2.b = textView2;
            ane.X(textView2, yle.t6, rh8Var.K0);
            nu8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(fj6.a0 ? 5 : 3);
            boolean z6 = fj6.a0;
            qh8Var2.addView(textView2, euh.d(-2, -2.0f, z6 ? 5 : 3, z6 ? z4 ? 17 : 64 : 72.0f, 35.0f, z6 ? 72.0f : z4 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            qh8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            ane.s(imageView, yle.g6, rh8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z7 = fj6.a0;
            qh8Var2.addView(imageView, euh.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 20.0f, 20.0f, z7 ? 20.0f : 0.0f, 0.0f));
            qh8Var = qh8Var2;
            if (!z4) {
                Switch r8 = new Switch(activity, null);
                qh8Var2.d = r8;
                int i5 = yle.G6;
                int i6 = yle.H6;
                int i7 = yle.X5;
                r8.d(i5, i6, i7, i7);
                qh8Var2.addView(r8, euh.d(37, 40.0f, (fj6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                qh8Var = qh8Var2;
            }
        } else {
            ?? t1Var = new t1((byte) 9, activity, z2);
            t1Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = rh8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((mm) arrayList2.get(0)).c(true);
                z = false;
            } else {
                h3d h3dVar = tL_userContact_old2.status;
                if (h3dVar == null || h3dVar.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = fj6.d0(rh8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.s(nm.M(30.0f));
            sd0Var.p(tL_userContact_old2);
            cg0 cg0Var = new cg0(activity);
            cg0Var.setRoundRadius(nm.M(40.0f));
            cg0Var.g(tL_userContact_old2, sd0Var);
            t1Var.addView(cg0Var, euh.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            nu8.w(textView3, 1, 17.0f);
            ane.X(textView3, yle.d5, rh8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(jx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            t1Var.addView(textView3, euh.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            qh8Var = t1Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                ane.X(textView4, yle.l5, rh8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                t1Var.addView(textView4, euh.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                qh8Var = t1Var;
            }
        }
        if (z3) {
            qh8 qh8Var3 = qh8Var;
            int i8 = rh8Var.y1;
            char c = 2;
            if (i < i8 || i >= rh8Var.z1) {
                mmVar = (mm) arrayList.get(i - rh8Var.A1);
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
            boolean z8 = i != rh8Var.x1 - 1;
            qh8Var3.a.setText(mmVar.c(true));
            TextView textView5 = qh8Var3.b;
            int i10 = mmVar.c;
            if (i10 == 4) {
                str2 = fj6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = fj6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = fj6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(mmVar.a(true)) ? fj6.M0(2131751715, null) : fj6.M0(2131751714, null);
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
                                substring = fj6.M0(2131746823, null);
                                break;
                            case 2:
                                substring = fj6.M0(2131746825, null);
                                break;
                            case 3:
                                substring = fj6.M0(2131746824, null);
                                break;
                            case 4:
                                substring = fj6.M0(2131746813, null);
                                break;
                            case 5:
                                substring = fj6.M0(2131746814, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = qh8Var3.d;
            if (r2 != null) {
                r2.c(mmVar.d, false);
            }
            qh8Var3.c.setImageResource(i2);
            qh8Var3.e = z8;
            qh8Var3.setWillNotDraw(!z8);
        }
        return qh8Var;
    }

    @Override // lk9
    public final void G() {
        wkb wkbVar = (wkb) this.a;
        if (wkbVar.G0) {
            wkbVar.G0 = false;
        } else {
            wkbVar.O0.b(1);
            wkbVar.s((o21) o21.a.get(0));
        }
    }

    @Override // vd1
    public final be1 I() {
        o56 o56Var = ((jm8) this.a).D0;
        for (int i = 0; i < o56Var.getChildCount(); i++) {
            if (o56Var.getChildAt(i) instanceof be1) {
                return (be1) o56Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // pef
    public final void I0() {
        ((cr7) this.a).e.execute(new yv6(this, (byte) 19));
    }

    public final bw6 I1(py4 py4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        hz4 hz4Var = (hz4) sparseArray.get(py4Var.a);
        if (hz4Var == null) {
            int i = py4Var.b;
            int i2 = py4Var.a;
            long j = py4Var.d;
            String str = py4Var.e;
            hz4Var = new hz4(py4Var, new bw6(i, i2, py4Var.f, py4Var.g, py4Var.h, py4Var.i, j, py4Var.j, str, py4Var.c));
            sparseArray.put(i2, hz4Var);
        }
        return hz4Var.b;
    }

    @Override // id2
    public final boolean J() {
        return true;
    }

    @Override // vd1
    public final void J0(be1 be1Var) {
        ((jm8) this.a).U(be1Var);
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a != 2 || wc7Var.g0.d.w == characterStyle || pd2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        cd7 cd7Var = wc7Var.g0;
        hc7 hc7Var = cd7Var.d;
        hc7Var.w = uRLSpan;
        hc7Var.v = null;
        yv1 yv1Var = cd7Var.c;
        if (yv1Var != null && url != null) {
            yv1Var.Fb(url, true);
        }
        wc7Var.h(pd2Var);
    }

    @Override // fi9
    public final boolean K0(int i) {
        kj8 kj8Var = (kj8) this.a;
        rv6 rv6Var = kj8Var.N;
        return kj8Var.b.containsKey(rv6Var != null ? Integer.valueOf(((bw6) rv6Var.e.get(i)).C) : ((fw6) kj8Var.f.get(i)).B);
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override // id2
    public final boolean L() {
        return false;
    }

    @Override // vd1
    public final void L0(long j) {
        fa4 fa4Var;
        PhotoViewer photoViewer = ((jm8) this.a).Y1;
        yff yffVar = photoViewer.J2;
        if (yffVar == null || (fa4Var = yffVar.d) == null || !fa4Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    public final ClipDescription L1() {
        return ((ax5) this.a).getDescription();
    }

    @Override // pk4
    public final ByteBuffer M() {
        dw6 dw6Var = (dw6) this.a;
        dw6Var.p.c();
        return (ByteBuffer) dw6Var.p.f;
    }

    @Override // vd1
    public final void M0(o74 o74Var) {
        ((jm8) this.a).m0(o74Var);
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override // id2
    public final int N() {
        return 0;
    }

    @Override // lk9
    public final void N0() {
        wkb wkbVar = (wkb) this.a;
        if (wkbVar.n0 != null) {
            wkbVar.x0(null, true);
        }
        wkbVar.H0.setViewHidden(true);
    }

    @Override // an0
    public final int N1() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return yle.q1(profileActivity.t2(), nn0Var.a(nn0Var.b));
    }

    @Override // an0
    public final int O0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return so2.f(profileActivity.t2(), 352321535, nn0Var.a(nn0Var.d));
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // id2
    public final hw1 R() {
        return null;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // id2
    public final go8 R1() {
        return null;
    }

    @Override // lk9
    public final boolean T() {
        wkb wkbVar = (wkb) this.a;
        boolean z = wkbVar.n0 == null;
        if (!z) {
            wkbVar.x0(null, true);
        }
        return z;
    }

    @Override // id2
    public final boolean T1(long j) {
        return false;
    }

    @Override // vd1
    public final long U() {
        return ((jm8) this.a).getCaptionsVideoPosition();
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    public final void U1(int i, long j) {
        xt6 xt6Var = (xt6) this.a;
        if (i == 136) {
            xt6Var.h(i);
            xt6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            xt6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            xt6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            xt6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (xt6Var.C) {
                return;
            }
            xt6Var.g(i);
            if (xt6Var.K == -1) {
                xt6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (xt6Var.C) {
                return;
            }
            xt6Var.g(i);
            if (xt6Var.J == -1) {
                xt6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw u88.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw u88.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            xt6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            xt6Var.h(i);
            xt6Var.B.e = j;
            return;
        }
        switch (i) {
            case ex7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    xt6Var.h(i);
                    xt6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    xt6Var.h(i);
                    xt6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    xt6Var.h(i);
                    xt6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    xt6Var.h(i);
                    xt6Var.B.f = -1;
                    return;
                } else {
                    xt6Var.h(i);
                    xt6Var.B.f = 5;
                    return;
                }
            case ex7.h2 /* 152 */:
                xt6Var.k(i).d = j == 1;
                return;
            case ex7.k2 /* 155 */:
                xt6Var.X = xt6Var.p(j);
                return;
            case ex7.o2 /* 159 */:
                xt6Var.h(i);
                xt6Var.B.Q = (int) j;
                return;
            case ex7.F2 /* 176 */:
                xt6Var.h(i);
                xt6Var.B.o = (int) j;
                return;
            case ex7.I2 /* 179 */:
                if (xt6Var.C) {
                    return;
                }
                xt6Var.g(i);
                xt6Var.H = xt6Var.p(j);
                return;
            case ex7.P2 /* 186 */:
                xt6Var.h(i);
                xt6Var.B.p = (int) j;
                return;
            case 215:
                xt6Var.h(i);
                xt6Var.B.d = (int) j;
                return;
            case ex7.H3 /* 231 */:
                xt6Var.T = xt6Var.p(j);
                return;
            case ex7.N3 /* 238 */:
                xt6Var.e0 = (int) j;
                return;
            case ex7.V3 /* 247 */:
                if (xt6Var.C) {
                    return;
                }
                xt6Var.g(i);
                xt6Var.I = (int) j;
                return;
            case ex7.Z3 /* 251 */:
                xt6Var.f0 = true;
                return;
            case 16871:
                xt6Var.h(i);
                xt6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw u88.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw u88.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw u88.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw u88.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw u88.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                xt6Var.E = j + xt6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                xt6Var.h(i);
                if (i3 == 0) {
                    xt6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    xt6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    xt6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        xt6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                xt6Var.h(i);
                xt6Var.B.r = (int) j;
                return;
            case 21682:
                xt6Var.h(i);
                xt6Var.B.t = (int) j;
                return;
            case 21690:
                xt6Var.h(i);
                xt6Var.B.s = (int) j;
                return;
            case 21930:
                xt6Var.h(i);
                xt6Var.B.a0 = j == 1;
                return;
            case 21938:
                xt6Var.h(i);
                xt6Var.B.q = (int) j;
                return;
            case 21998:
                xt6Var.h(i);
                xt6Var.B.h = (int) j;
                return;
            case 22186:
                xt6Var.h(i);
                xt6Var.B.U = j;
                return;
            case 22203:
                xt6Var.h(i);
                xt6Var.B.V = j;
                return;
            case 25188:
                xt6Var.h(i);
                xt6Var.B.R = (int) j;
                return;
            case 30114:
                xt6Var.g0 = j;
                return;
            case 30321:
                xt6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    xt6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    xt6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    xt6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        xt6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                xt6Var.h(i);
                xt6Var.B.g = (int) j;
                return;
            case 2807729:
                xt6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        xt6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            xt6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                xt6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        xt6Var.h(i);
                        int j2 = xn2.j((int) j);
                        if (j2 != -1) {
                            xt6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        xt6Var.h(i);
                        int i6 = xn2.i((int) j);
                        if (i6 != -1) {
                            xt6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        xt6Var.h(i);
                        xt6Var.B.D = (int) j;
                        return;
                    case 21949:
                        xt6Var.h(i);
                        xt6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // vc6
    public final void V(o2c o2cVar, TLObject tLObject) {
        sr6 sr6Var = (sr6) this.a;
        ArrayList arrayList = sr6Var.m0;
        if (tLObject instanceof led) {
            o2c o2cVar2 = ((led) tLObject).invite;
            sr6Var.n0(o2cVar2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((o2c) arrayList.get(i)).link.equals(o2cVar.link)) {
                    if (!o2cVar2.revoked) {
                        arrayList.set(i, o2cVar2);
                        sr6Var.w0(true);
                        return;
                    } else {
                        mr6 t0 = sr6Var.t0();
                        arrayList.remove(i);
                        sr6Var.n0.add(0, o2cVar2);
                        sr6Var.v0(t0);
                        return;
                    }
                }
            }
        }
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean X() {
        return false;
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a != 2) {
            return null;
        }
        hc7 hc7Var = wc7Var.g0.d;
        if (hc7Var.n) {
            return null;
        }
        return hc7Var.w;
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        Paint paint = (Paint) this.a;
        paint.setColor(rwfVar.j);
        paint.setAlpha(rwfVar.a);
        canvas.drawRect(rwfVar.b, paint);
    }

    @Override // pk4
    public final boolean Z0() {
        return false;
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override // vc6
    public final void a(o2c o2cVar) {
        ((sr6) this.a).r0(o2cVar);
    }

    @Override // id2
    public final boolean a0() {
        return c();
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final py4 a2(bw6 bw6Var) {
        hz4 hz4Var = (hz4) ((SparseArray) this.a).get(bw6Var.C);
        if (hz4Var == null || hz4Var.b != bw6Var) {
            return null;
        }
        return hz4Var.a;
    }

    @Override // jj8
    public final void b() {
        sj8 sj8Var = (sj8) this.a;
        sj8Var.a.k0();
        sj8Var.b.k0();
    }

    @Override // id2
    public final boolean c() {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a != 2) {
            return false;
        }
        hc7 hc7Var = wc7Var.g0.d;
        return (hc7Var.n || hc7Var.i) ? false : true;
    }

    public final byte c2() {
        int read = ((c71) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // pef
    public final void d(hef hefVar) {
        cr7 cr7Var = (cr7) this.a;
        cr7Var.e.execute(new fk7(cr7Var, hefVar, (byte) 17));
    }

    @Override // pef
    public final void f(int i, int i2) {
        ((cr7) this.a).e.execute(new mu((Object) this, i, i2, (byte) 12));
    }

    @Override // j05
    public final void f0() {
        yr1 yr1Var = (yr1) this.a;
        View view = yr1Var.a;
        if (view != null) {
            view.setPressed(false);
            yr1Var.a.setSelected(false);
        }
        View view2 = yr1Var.n;
        if (view2 == null || yr1Var.d) {
            return;
        }
        view2.callOnClick();
        yr1Var.d = true;
    }

    @Override // hgf
    public final void g(float f) {
        pm8 pm8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        if (photoViewer.J2 != null || ((pm8Var = photoViewer.j0) != null && pm8Var.y)) {
            if (!photoViewer.P8 && photoViewer.f8.getVisibility() == 0) {
                f = ((photoViewer.g8.getRightProgress() - photoViewer.g8.getLeftProgress()) * f) + photoViewer.g8.getLeftProgress();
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

    @Override // id2
    public final boolean g2(int i) {
        return false;
    }

    @Override // pk4
    public final float getBlurAngle() {
        return ((dw6) this.a).t;
    }

    @Override // pk4
    public final float getBlurExcludeBlurSize() {
        return ((dw6) this.a).s;
    }

    @Override // pk4
    public final PointF getBlurExcludePoint() {
        return ((dw6) this.a).r;
    }

    @Override // pk4
    public final float getBlurExcludeSize() {
        return ((dw6) this.a).q;
    }

    @Override // pk4
    public final int getBlurType() {
        return ((dw6) this.a).n;
    }

    @Override // pk4
    public final float getContrastValue() {
        return h50.B(((dw6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // pk4
    public final float getEnhanceValue() {
        return ((dw6) this.a).a / 100.0f;
    }

    @Override // pk4
    public final float getExposureValue() {
        return ((dw6) this.a).c / 100.0f;
    }

    @Override // pk4
    public final float getFadeValue() {
        return ((dw6) this.a).g / 100.0f;
    }

    @Override // pk4
    public final float getGrainValue() {
        return (((dw6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // pk4
    public final float getHighlightsValue() {
        return h50.A(((dw6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // pk4
    public final float getSaturationValue() {
        float f = ((dw6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // pk4
    public final float getShadowsValue() {
        return h50.A(((dw6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // pk4
    public final float getSharpenValue() {
        return h50.B(((dw6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // pk4
    public final float getSoftenSkinValue() {
        return ((dw6) this.a).b / 100.0f;
    }

    @Override // pk4
    public final int getTintHighlightsColor() {
        return ((dw6) this.a).i;
    }

    @Override // pk4
    public final float getTintHighlightsIntensityValue() {
        return ((dw6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // pk4
    public final int getTintShadowsColor() {
        return ((dw6) this.a).h;
    }

    @Override // pk4
    public final float getTintShadowsIntensityValue() {
        return ((dw6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // pk4
    public final float getVignetteValue() {
        return ((dw6) this.a).l / 100.0f;
    }

    @Override // pk4
    public final float getWarmthValue() {
        return ((dw6) this.a).e / 100.0f;
    }

    @Override // pef
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((cr7) this.a).t = true;
        }
        cr7 cr7Var = (cr7) this.a;
        cr7Var.s = j;
        cr7Var.e.execute(new ar2((Object) this, j, z, (byte) 1));
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override // pk4
    public final boolean h1() {
        return !((dw6) this.a).p.r();
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override // hgf
    public final void i(float f) {
        bm8 bm8Var;
        bm8 bm8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        pm8 pm8Var = photoViewer.j0;
        if (pm8Var != null && pm8Var.y && (bm8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - igf.S;
            bm8Var2.R = pm8Var;
            if (bm8Var2.d0 != 0) {
                bm8Var2.d0 = 0L;
                bm8Var2.j0 = null;
                bm8Var2.i0 = null;
                bm8Var2.h0 = null;
                bm8Var2.b(-1);
            }
            if (i != 0) {
                bm8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (bm8Var2.n != i2) {
                    bm8Var2.n = i2;
                }
            }
            bm8Var2.H = nm.h0((int) (((long) (pm8Var.getVideoDuration() * f)) / 1000), false, false);
            bm8Var2.I = (int) Math.ceil(bm8Var2.J.measureText(r0));
            bm8Var2.invalidate();
            if (bm8Var2.f != null) {
                Utilities.e.a(bm8Var2.f);
            }
            double videoDuration = (f * pm8Var.getVideoDuration()) / 1000.0d;
            bm8Var2.S = videoDuration;
            String b = pm8Var.b((int) videoDuration);
            if (b != null) {
                bm8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (bm8Var = photoViewer.v3) != null) {
            bm8Var.e(photoViewer.V4, f, photoViewer.t3.h - igf.S);
        }
        ((PhotoViewer) this.a).m2(true);
        ((PhotoViewer) this.a).T2();
    }

    @Override // vd1
    public final FrameLayout i0() {
        return (jm8) this.a;
    }

    @Override // vc6
    public final void i1(TLObject tLObject) {
        if (tLObject instanceof o2c) {
            nm.i3(new dn6((Object) this, (Object) tLObject, (byte) 13), 200L);
        }
    }

    @Override // id2
    public final boolean j() {
        return true;
    }

    public final int j2() {
        return ((c2() & 255) << 24) | ((c2() & 255) << 16) | ((c2() & 255) << 8) | (c2() & 255);
    }

    @Override // pef
    public final void k(float f) {
        ((cr7) this.a).e.execute(new su(this, f, (byte) 3));
    }

    @Override // an0
    public final int k0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return so2.f(profileActivity.t2(), 553648127, nn0Var.a(nn0Var.c));
    }

    @Override // id2
    public final zje k2() {
        return ((wc7) ((vs) this.a).d).e;
    }

    @Override // an0
    public final int l() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return yle.q1(profileActivity.t2(), nn0Var.a(nn0Var.e));
    }

    public final void l1(StringBuilder sb, Iterator it) {
        hx5 hx5Var = (hx5) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(hx5.b(entry.getKey()));
            sb.append("=");
            sb.append(hx5.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) hx5Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(hx5.b(entry2.getKey()));
                sb.append("=");
                sb.append(hx5.b(entry2.getValue()));
            }
        }
    }

    @Override // vd1
    public final void m(boolean z) {
        jm8 jm8Var = (jm8) this.a;
        PhotoViewer photoViewer = jm8Var.Y1;
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            if (z) {
                if (yffVar.c0()) {
                    jm8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (jm8Var.X1) {
                jm8Var.X1 = false;
                if (photoViewer.K2 || photoViewer.U0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // fi9
    public final void m0(View view, boolean z) {
        if (z == ((kj8) this.a).b0 && (view instanceof ei8)) {
            ei8 ei8Var = (ei8) view;
            ei8Var.y.h(ei8Var);
        }
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    public final int m2() {
        return ((c2() & Byte.MAX_VALUE) << 21) | ((c2() & Byte.MAX_VALUE) << 14) | ((c2() & Byte.MAX_VALUE) << 7) | (c2() & Byte.MAX_VALUE);
    }

    @Override // jj8
    public final void n0(String str) {
        ((sj8) this.a).u0(str);
    }

    @Override // id2
    public final boolean n1() {
        return false;
    }

    public final void n2(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((c71) this.a).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // vd1
    public final FrameLayout o() {
        return ((jm8) this.a).Y1.i0;
    }

    @Override // vd1
    public final long o0() {
        return ((jm8) this.a).getCaptionsTrimEnd();
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    public final void o2(long j, int i, long j2) {
        xt6 xt6Var = (xt6) this.a;
        xt6Var.q0.getClass();
        if (i == 128) {
            xt6Var.k(i).h = null;
            xt6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            xt6Var.f0 = false;
            xt6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            wt6 wt6Var = new wt6();
            wt6Var.o = -1;
            wt6Var.p = -1;
            wt6Var.q = -1;
            wt6Var.r = -1;
            wt6Var.s = -1;
            wt6Var.t = 0;
            wt6Var.u = -1;
            wt6Var.v = 0.0f;
            wt6Var.w = 0.0f;
            wt6Var.x = 0.0f;
            wt6Var.y = null;
            wt6Var.z = -1;
            wt6Var.A = -1;
            wt6Var.B = -1;
            wt6Var.C = -1;
            wt6Var.D = 1000;
            wt6Var.E = ex7.d3;
            wt6Var.F = -1.0f;
            wt6Var.G = -1.0f;
            wt6Var.H = -1.0f;
            wt6Var.I = -1.0f;
            wt6Var.J = -1.0f;
            wt6Var.K = -1.0f;
            wt6Var.L = -1.0f;
            wt6Var.M = -1.0f;
            wt6Var.N = -1.0f;
            wt6Var.O = -1.0f;
            wt6Var.Q = 1;
            wt6Var.R = -1;
            wt6Var.S = -1;
            wt6Var.T = 8000;
            wt6Var.U = 0L;
            wt6Var.V = 0L;
            wt6Var.X = false;
            wt6Var.b0 = true;
            wt6Var.c0 = "eng";
            xt6Var.B = wt6Var;
            wt6Var.a = xt6Var.y;
            return;
        }
        if (i == 187) {
            if (xt6Var.C) {
                return;
            }
            xt6Var.g(i);
            xt6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            xt6Var.D = -1;
            xt6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            xt6Var.h(i);
            xt6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = xt6Var.u;
            if (j3 != -1 && j3 != j) {
                throw u88.a("Multiple Segment elements not supported", null);
            }
            xt6Var.u = j;
            xt6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (xt6Var.C) {
                return;
            }
            xt6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (xt6Var.P == -1 || xt6Var.S) {
                xt6Var.m();
                return;
            } else {
                xt6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            tt6 tt6Var = new tt6();
            tt6Var.b = -9223372036854775807L;
            tt6Var.c = -9223372036854775807L;
            xt6Var.A = tt6Var;
            return;
        }
        if (i != 183 || xt6Var.C) {
            return;
        }
        xt6Var.g(i);
        xt6Var.I = -1;
        xt6Var.J = -1L;
        xt6Var.K = -1L;
    }

    @Override // j05
    public final boolean onDown(MotionEvent motionEvent) {
        yr1 yr1Var = (yr1) this.a;
        View view = yr1Var.a;
        if (view != null) {
            view.setPressed(true);
            yr1Var.a.setSelected(true);
            yr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // wgf
    public final void onFirstFrameRendered() {
        dv6 dv6Var = (dv6) this.a;
        Surface surface = dv6Var.y1;
        if (surface != null) {
            dv6Var.f1.M0(surface);
            dv6Var.B1 = true;
        }
    }

    @Override // j05
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // j05
    public final void onLongPress(MotionEvent motionEvent) {
        yr1 yr1Var = (yr1) this.a;
        yv1 yv1Var = yr1Var.x;
        if (yr1Var.a != null) {
            yv1Var.p9 = ef0.b(yv1Var, yr1Var.w, yv1Var.q6, yv1Var.b(), yv1Var.Na);
            m8 m8Var = yv1Var.p9;
            if (m8Var != null) {
                yr1Var.b = m8Var;
                m8Var.setOnDismissListener(new y6(yr1Var, (byte) 3));
                yv1Var.E0.I0();
                yv1Var.G0.R = false;
                ImageView imageView = yr1Var.w;
                yv1Var.ac(imageView);
                yv1Var.F6(false, imageView != yv1Var.C1, 0.3f);
                yv1Var.P7(false);
                pt1 pt1Var = yv1Var.S3;
                if (pt1Var != null) {
                    pt1Var.d(1, true);
                }
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var == null || ts1Var.getEditField() == null) {
                    return;
                }
                yv1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // j05
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // j05
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        yr1 yr1Var = (yr1) this.a;
        if (yr1Var.e || (view = yr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        yr1Var.e = true;
        return true;
    }

    @Override // wgf
    public final void p0() {
        dv6 dv6Var = (dv6) this.a;
        if (dv6Var.y1 != null) {
            dv6Var.Y0(0, 1);
        }
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a != 2 || i != 1) {
            return false;
        }
        hc7 hc7Var = wc7Var.g0.d;
        if (hc7Var.n) {
            return false;
        }
        d5d d5dVar = hc7Var.v;
        return d5dVar == null || (d5dVar instanceof j5d);
    }

    public final void p2(int i, String str) {
        xt6 xt6Var = (xt6) this.a;
        if (i == 133) {
            xt6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            xt6Var.h(i);
            xt6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                xt6Var.y = str.equals("webm");
                return;
            }
            throw u88.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            xt6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            xt6Var.h(i);
            xt6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            xt6Var.h(i);
            xt6Var.B.c0 = str;
        }
    }

    @Override // p5a
    public final void q(int i) {
        hk5 hk5Var = (hk5) this.a;
        ik5 ik5Var = hk5Var.x;
        if (i < 0 || i != hk5Var.n || hk5Var.h) {
            return;
        }
        int i2 = hk5Var.f - 1;
        boolean z = ik5Var.s1.getVisibility() == 0;
        hk5Var.f();
        if (hk5Var.f > i2) {
            ik5Var.F0(i2);
        }
        if (hk5Var.d.e() || !ik5Var.m1.Z0()) {
            return;
        }
        ik5Var.s1.e(false, z);
    }

    @Override // lk9
    public final void q0() {
        wkb wkbVar = (wkb) this.a;
        wkbVar.h0.a.Z();
        wkbVar.H0.setViewHidden(false);
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    public final void q2(oz4 oz4Var, gz4 gz4Var) {
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            hz4 hz4Var = (hz4) ((SparseArray) this.a).valueAt(size);
            py4 py4Var = hz4Var.a;
            py4 c = oz4Var.c(py4Var.a, py4Var.c);
            if (c == null) {
                c = oz4Var.c(hz4Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!gz4Var.d(hz4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c != hz4Var.a) {
                bw6 bw6Var = hz4Var.b;
                boolean z = (TextUtils.equals(bw6Var.I, c.e) && bw6Var.H == c.j && bw6Var.D == c.d) ? false : true;
                bw6Var.B = c.b;
                bw6Var.D = c.d;
                bw6Var.I = c.e;
                bw6Var.J = c.f;
                bw6Var.E = c.g;
                bw6Var.F = c.h;
                bw6Var.G = c.i;
                bw6Var.H = c.j;
                if (z) {
                    synchronized (bw6Var) {
                        bw6Var.V = false;
                        bw6Var.W = false;
                        bw6Var.m = 0L;
                        bw6Var.P = 0L;
                        bw6Var.b = c.c;
                    }
                }
                hz4Var.a = c;
            } else {
                continue;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw u88.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r1(int i, int i2, td3 td3Var) {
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
        xt6 xt6Var = (xt6) this.a;
        hcf hcfVar = xt6Var.b;
        SparseArray sparseArray = xt6Var.c;
        r88 r88Var = xt6Var.m;
        r88 r88Var2 = xt6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (xt6Var.V == 2) {
                    wt6 wt6Var = (wt6) sparseArray.get(xt6Var.b0);
                    int i12 = xt6Var.e0;
                    r88 r88Var3 = xt6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(wt6Var.c)) {
                        td3Var.h(i2, false);
                        return;
                    }
                    r88Var3.K(i2);
                    td3Var.g(r88Var3.a, 0, i2, false);
                    if (xt6Var.f) {
                        return;
                    }
                    byte[] bArr = r88Var3.a;
                    byte[] bArr2 = mm2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        r88Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                xt6Var.h(i);
                wt6 wt6Var2 = xt6Var.B;
                int i14 = wt6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    td3Var.h(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                wt6Var2.P = bArr3;
                td3Var.g(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                xt6Var.h(i);
                byte[] bArr4 = new byte[i2];
                xt6Var.B.k = bArr4;
                td3Var.g(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                td3Var.g(bArr5, 0, i2, false);
                xt6Var.h(i);
                xt6Var.B.l = new d0f(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(r88Var.a, (byte) 0);
                td3Var.g(r88Var.a, 4 - i2, i2, false);
                r88Var.N(0);
                xt6Var.D = (int) r88Var.C();
                return;
            }
            if (i == 25506) {
                xt6Var.h(i);
                byte[] bArr6 = new byte[i2];
                xt6Var.B.m = bArr6;
                td3Var.g(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw u88.a("Unexpected id: " + i, null);
            }
            xt6Var.h(i);
            byte[] bArr7 = new byte[i2];
            xt6Var.B.y = bArr7;
            td3Var.g(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (xt6Var.V == 0) {
            xt6Var.b0 = (int) hcfVar.e(td3Var, false, true, 8);
            xt6Var.c0 = hcfVar.b;
            xt6Var.X = -9223372036854775807L;
            xt6Var.V = (byte) 1;
            r88Var2.K(0);
        }
        wt6 wt6Var3 = (wt6) sparseArray.get(xt6Var.b0);
        if (wt6Var3 == null) {
            td3Var.h(i2 - xt6Var.c0, false);
            xt6Var.V = (byte) 0;
            return;
        }
        wt6Var3.d0.getClass();
        if (xt6Var.V == 1) {
            xt6Var.n(td3Var, 3);
            int i16 = (r88Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                xt6Var.Z = 1;
                int[] iArr2 = xt6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                xt6Var.a0 = iArr2;
                iArr2[0] = (i2 - xt6Var.c0) - 3;
            } else {
                xt6Var.n(td3Var, 4);
                int i17 = (r88Var2.a[3] & ex7.d4) + 1;
                xt6Var.Z = i17;
                int[] iArr3 = xt6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                xt6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - xt6Var.c0) - 4;
                    int i19 = xt6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = xt6Var.Z - 1;
                        iArr = xt6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            xt6Var.n(td3Var, i9);
                            int i23 = r88Var2.a[i22] & 255;
                            int[] iArr4 = xt6Var.a0;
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
                    iArr[i8] = ((i2 - xt6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw u88.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = xt6Var.Z - 1;
                        int[] iArr5 = xt6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - xt6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        xt6Var.n(td3Var, i28);
                        if (r88Var2.a[i26] == 0) {
                            throw u88.a("No valid varint length mask found", null);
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
                            if ((r88Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                xt6Var.n(td3Var, i7);
                                b2 = b3;
                                j = r88Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (r88Var2.a[i28] & 255);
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
                        int[] iArr6 = xt6Var.a0;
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
            byte[] bArr8 = r88Var2.a;
            xt6Var.W = xt6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + xt6Var.T;
            xt6Var.d0 = (wt6Var3.f == 1 || (i == 163 && (r88Var2.a[b] & 128) == 128)) ? 1 : i4;
            xt6Var.V = b;
            xt6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = xt6Var.Y;
                if (i32 >= xt6Var.Z) {
                    xt6Var.V = (byte) 0;
                    return;
                } else {
                    xt6Var.i(wt6Var3, ((xt6Var.Y * wt6Var3.g) / 1000) + xt6Var.W, xt6Var.d0, xt6Var.r(td3Var, wt6Var3, xt6Var.a0[i32], false), 0);
                    xt6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = xt6Var.Y;
                if (i33 >= xt6Var.Z) {
                    return;
                }
                int[] iArr7 = xt6Var.a0;
                iArr7[i33] = xt6Var.r(td3Var, wt6Var3, iArr7[i33], true);
                xt6Var.Y++;
            }
        }
    }

    @Override // fi9
    public final void s(boolean z) {
        lr5 lr5Var;
        kj8 kj8Var = (kj8) this.a;
        kj8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            lr5Var = ((e) kj8Var).parentLayout;
            lr5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        kj8Var.O.j1(true);
    }

    @Override // p5a
    public final sp6 t0() {
        return ((hk5) this.a).x.X1;
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // s9
    public final void v(Object obj) {
        Map map = (Map) obj;
        cv4 cv4Var = (cv4) this.a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        yu4 yu4Var = (yu4) cv4Var.F.pollFirst();
        if (yu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = yu4Var.a;
            if (cv4Var.c.n(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // id2
    public final String w(long j) {
        return null;
    }

    public final void w1(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.a).remove(runnable);
        if (runnable2 != null) {
            nm.r(runnable2);
        }
    }

    @Override // vd1
    public final ule x() {
        return ((jm8) this.a).v1;
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override // vd1
    public final be1 y() {
        return ((jm8) this.a).W();
    }

    @Override // id2
    public final int y0() {
        return 0;
    }

    @Override // g03
    public final void z0(d03 d03Var) {
        qt7 qt7Var = (qt7) this.a;
        qt7Var.w1 = true;
        String str = d03Var.c;
        qt7Var.G1.setText(str);
        qt7Var.C0(str, d03Var);
        qt7Var.w1 = false;
        nm.i3(new yv6(this, (byte) 24), 300L);
        qt7Var.I1.requestFocus();
        pt7 pt7Var = qt7Var.I1;
        pt7Var.setSelection(pt7Var.length());
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override // lk9
    public final void C() {
    }

    @Override // id2
    public final void J1() {
    }

    @Override // id2
    public final void b1() {
    }

    @Override // id2
    public final void d2() {
    }

    @Override // id2
    public final void i2() {
    }

    @Override // id2
    public final void n() {
    }

    @Override // id2
    public final void s0() {
    }

    @Override // id2
    public final void t() {
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
    }

    @Override // id2
    public final void W(int i) {
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
    }

    @Override // id2
    public final void d0(String str) {
    }

    @Override // wgf
    public final void e(ahf ahfVar) {
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
    }

    public /* synthetic */ nk4(Object obj) {
        this.a = obj;
    }

    public nk4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new zw5(uri, clipDescription, uri2);
        } else {
            this.a = new cl2((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 21);
        }
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void S1(String str, String str2) {
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
