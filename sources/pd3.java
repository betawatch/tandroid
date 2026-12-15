// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pd3 implements zp3, psa, v59, u9, cq5, fna, ig8, w59, q58, o7a, ml2, fqc, a13, kj9, uh8, v3a, sz7 {
    public static pd3 c;
    public static pd3 d;
    public final /* synthetic */ byte a;
    public Object b;

    public pd3(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new HashMap();
                break;
            case 9:
                this.b = new SparseArray();
                break;
            case 12:
                break;
            default:
                this.b = new ro6();
                break;
        }
    }

    public static pd3 z(boolean z) {
        if (z) {
            pd3 pd3Var = d;
            if (pd3Var != null) {
                return pd3Var;
            }
            Point point = bm.q;
            pd3 pd3Var2 = new pd3("pip_round_", point.x, point.y);
            d = pd3Var2;
            return pd3Var2;
        }
        pd3 pd3Var3 = c;
        if (pd3Var3 != null) {
            return pd3Var3;
        }
        Point point2 = bm.q;
        pd3 pd3Var4 = new pd3("pip_floating_", point2.x, point2.y);
        c = pd3Var4;
        return pd3Var4;
    }

    public final qu6 B(ix4 ix4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        cy4 cy4Var = (cy4) sparseArray.get(ix4Var.a);
        if (cy4Var == null) {
            int i = ix4Var.b;
            int i2 = ix4Var.a;
            long j = ix4Var.d;
            String str = ix4Var.e;
            cy4Var = new cy4(ix4Var, new qu6(i, i2, ix4Var.f, ix4Var.g, ix4Var.h, ix4Var.i, j, ix4Var.j, str, ix4Var.c));
            sparseArray.put(i2, cy4Var);
        }
        return cy4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((ro6) this.b).f(j);
    }

    public final pd3 D(hq5 hq5Var) {
        a66 a66Var = (a66) this.b;
        LatLng latLng = new LatLng(hq5Var.a, hq5Var.b);
        a66Var.getClass();
        double d2 = a66Var.b;
        double d3 = latLng.a;
        a66Var.b = Math.min(d2, d3);
        a66Var.c = Math.max(a66Var.c, d3);
        boolean isNaN = Double.isNaN(a66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            a66Var.d = d4;
            a66Var.e = d4;
            return this;
        }
        double d5 = a66Var.d;
        double d6 = a66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                a66Var.d = d4;
                return this;
            }
            a66Var.e = d4;
        }
        return this;
    }

    @Override // kj9
    public final boolean E() {
        rkb rkbVar = (rkb) this.b;
        boolean z = rkbVar.k0 == null;
        if (!z) {
            rkbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        ls6 ls6Var = (ls6) this.b;
        if (i == 136) {
            ls6Var.h(i);
            ls6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            ls6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            ls6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            ls6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (ls6Var.C) {
                return;
            }
            ls6Var.g(i);
            if (ls6Var.K == -1) {
                ls6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (ls6Var.C) {
                return;
            }
            ls6Var.g(i);
            if (ls6Var.J == -1) {
                ls6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw s68.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw s68.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            ls6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            ls6Var.h(i);
            ls6Var.B.e = j;
            return;
        }
        switch (i) {
            case ov7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    ls6Var.h(i);
                    ls6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    ls6Var.h(i);
                    ls6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    ls6Var.h(i);
                    ls6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    ls6Var.h(i);
                    ls6Var.B.f = -1;
                    return;
                } else {
                    ls6Var.h(i);
                    ls6Var.B.f = 5;
                    return;
                }
            case ov7.h2 /* 152 */:
                ls6Var.k(i).d = j == 1;
                return;
            case ov7.k2 /* 155 */:
                ls6Var.X = ls6Var.p(j);
                return;
            case ov7.o2 /* 159 */:
                ls6Var.h(i);
                ls6Var.B.Q = (int) j;
                return;
            case ov7.F2 /* 176 */:
                ls6Var.h(i);
                ls6Var.B.o = (int) j;
                return;
            case ov7.I2 /* 179 */:
                if (ls6Var.C) {
                    return;
                }
                ls6Var.g(i);
                ls6Var.H = ls6Var.p(j);
                return;
            case ov7.P2 /* 186 */:
                ls6Var.h(i);
                ls6Var.B.p = (int) j;
                return;
            case ov7.r3 /* 215 */:
                ls6Var.h(i);
                ls6Var.B.d = (int) j;
                return;
            case 231:
                ls6Var.T = ls6Var.p(j);
                return;
            case TLRPC.LAYER /* 238 */:
                ls6Var.e0 = (int) j;
                return;
            case ov7.V3 /* 247 */:
                if (ls6Var.C) {
                    return;
                }
                ls6Var.g(i);
                ls6Var.I = (int) j;
                return;
            case ov7.Z3 /* 251 */:
                ls6Var.f0 = true;
                return;
            case 16871:
                ls6Var.h(i);
                ls6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw s68.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw s68.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw s68.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw s68.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw s68.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                ls6Var.E = j + ls6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                ls6Var.h(i);
                if (i3 == 0) {
                    ls6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    ls6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    ls6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        ls6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                ls6Var.h(i);
                ls6Var.B.r = (int) j;
                return;
            case 21682:
                ls6Var.h(i);
                ls6Var.B.t = (int) j;
                return;
            case 21690:
                ls6Var.h(i);
                ls6Var.B.s = (int) j;
                return;
            case 21930:
                ls6Var.h(i);
                ls6Var.B.a0 = j == 1;
                return;
            case 21938:
                ls6Var.h(i);
                ls6Var.B.q = (int) j;
                return;
            case 21998:
                ls6Var.h(i);
                ls6Var.B.h = (int) j;
                return;
            case 22186:
                ls6Var.h(i);
                ls6Var.B.U = j;
                return;
            case 22203:
                ls6Var.h(i);
                ls6Var.B.V = j;
                return;
            case 25188:
                ls6Var.h(i);
                ls6Var.B.R = (int) j;
                return;
            case 30114:
                ls6Var.g0 = j;
                return;
            case 30321:
                ls6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    ls6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    ls6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    ls6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        ls6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                ls6Var.h(i);
                ls6Var.B.g = (int) j;
                return;
            case 2807729:
                ls6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        ls6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            ls6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                ls6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        ls6Var.h(i);
                        int g = no2.g((int) j);
                        if (g != -1) {
                            ls6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        ls6Var.h(i);
                        int f = no2.f((int) j);
                        if (f != -1) {
                            ls6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        ls6Var.h(i);
                        ls6Var.B.D = (int) j;
                        return;
                    case 21949:
                        ls6Var.h(i);
                        ls6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final ix4 G(qu6 qu6Var) {
        cy4 cy4Var = (cy4) ((SparseArray) this.b).get(qu6Var.C);
        if (cy4Var == null || cy4Var.b != qu6Var) {
            return null;
        }
        return cy4Var.a;
    }

    public final void H(xn6 xn6Var) {
        ho6 ho6Var = (ho6) this.b;
        boolean z = true;
        ho6Var.O = true;
        io6 io6Var = ho6Var.h0;
        io6Var.K = false;
        io6Var.C1(0, false);
        if (bm.O1()) {
            boolean z2 = io6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = io6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || io6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || io6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            fo6 fo6Var = ho6Var.a;
            if (fo6Var != null && "888".equals(fo6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (io6Var.w) {
                io6Var.r.clear();
                if (!z2) {
                    io6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    io6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    io6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    io6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!io6Var.r.isEmpty()) {
                    SharedPreferences e1 = ij7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !io6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !io6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            io6Var.getParentActivity().requestPermissions((String[]) io6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
                    alertDialog$Builder.j(fi6.M0(2131751730, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    de deVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        deVar.U = fi6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        deVar.U = fi6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        deVar.U = fi6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = vxb.F5;
                    alertDialog$Builder.l(i2, 46, vxb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    io6Var.h = io6Var.showDialog(deVar);
                    ho6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        go6 go6Var = new go6((byte) 0, this, xn6Var);
        int i4 = xn6.G;
        xn6Var.h.b.a(z, z);
        bm.g3(go6Var, 400L);
    }

    public final void I(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            dk.t0(fi6.M0(2131747046, null), pVar);
        } else {
            dk.t0(exc.getMessage(), pVar);
        }
    }

    public final float J(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        pd3 pd3Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                pd3Var = this;
            } else {
                i12 = 0;
                pd3Var = this;
                i13 = abs;
            }
            if (i12 == ((bl0) pd3Var.b).b(i10, i11)) {
                if (i22 == 2) {
                    return b4f.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return b4f.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float K(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        bl0 bl0Var = (bl0) this.b;
        float J = J(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bl0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = bl0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (J(i, i2, (int) (((i5 - i) * f2) + i), i6) + J) - 1.0f;
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        View view = null;
        yp6Var.P = null;
        int childCount = yp6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = yp6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || yp6Var.Q.contains(view)) ? false : true;
    }

    @Override // q58
    public final void K1(float f) {
        vk8 vk8Var = (vk8) this.b;
        nf8.e(vk8Var.q1).k(String.valueOf(e21.a.indexOf(vk8Var.x0.getCurrentBrush())), f);
        cqb cqbVar = vk8Var.l1;
        cqbVar.c = f;
        vk8Var.o0(cqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        ls6 ls6Var = (ls6) this.b;
        ls6Var.q0.getClass();
        if (i == 128) {
            ls6Var.k(i).h = null;
            ls6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            ls6Var.f0 = false;
            ls6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            ks6 ks6Var = new ks6();
            ks6Var.o = -1;
            ks6Var.p = -1;
            ks6Var.q = -1;
            ks6Var.r = -1;
            ks6Var.s = -1;
            ks6Var.t = 0;
            ks6Var.u = -1;
            ks6Var.v = 0.0f;
            ks6Var.w = 0.0f;
            ks6Var.x = 0.0f;
            ks6Var.y = null;
            ks6Var.z = -1;
            ks6Var.A = -1;
            ks6Var.B = -1;
            ks6Var.C = -1;
            ks6Var.D = 1000;
            ks6Var.E = ov7.d3;
            ks6Var.F = -1.0f;
            ks6Var.G = -1.0f;
            ks6Var.H = -1.0f;
            ks6Var.I = -1.0f;
            ks6Var.J = -1.0f;
            ks6Var.K = -1.0f;
            ks6Var.L = -1.0f;
            ks6Var.M = -1.0f;
            ks6Var.N = -1.0f;
            ks6Var.O = -1.0f;
            ks6Var.Q = 1;
            ks6Var.R = -1;
            ks6Var.S = -1;
            ks6Var.T = 8000;
            ks6Var.U = 0L;
            ks6Var.V = 0L;
            ks6Var.X = false;
            ks6Var.b0 = true;
            ks6Var.c0 = "eng";
            ls6Var.B = ks6Var;
            ks6Var.a = ls6Var.y;
            return;
        }
        if (i == 187) {
            if (ls6Var.C) {
                return;
            }
            ls6Var.g(i);
            ls6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            ls6Var.D = -1;
            ls6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            ls6Var.h(i);
            ls6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = ls6Var.u;
            if (j3 != -1 && j3 != j) {
                throw s68.a("Multiple Segment elements not supported", null);
            }
            ls6Var.u = j;
            ls6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (ls6Var.C) {
                return;
            }
            ls6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (ls6Var.P == -1 || ls6Var.S) {
                ls6Var.m();
                return;
            } else {
                ls6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            hs6 hs6Var = new hs6();
            hs6Var.b = -9223372036854775807L;
            hs6Var.c = -9223372036854775807L;
            ls6Var.A = hs6Var;
            return;
        }
        if (i != 183 || ls6Var.C) {
            return;
        }
        ls6Var.g(i);
        ls6Var.I = -1;
        ls6Var.J = -1L;
        ls6Var.K = -1L;
    }

    @Override // ig8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((gu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        ls6 ls6Var = (ls6) this.b;
        if (i == 133) {
            ls6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            ls6Var.h(i);
            ls6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                ls6Var.y = str.equals("webm");
                return;
            }
            throw s68.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            ls6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            ls6Var.h(i);
            ls6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            ls6Var.h(i);
            ls6Var.B.c0 = str;
        }
    }

    public final void P(jy4 jy4Var, by4 by4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            cy4 cy4Var = (cy4) ((SparseArray) this.b).valueAt(size);
            ix4 ix4Var = cy4Var.a;
            ix4 c2 = jy4Var.c(ix4Var.a, ix4Var.c);
            if (c2 == null) {
                c2 = jy4Var.c(cy4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!by4Var.d(cy4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != cy4Var.a) {
                qu6 qu6Var = cy4Var.b;
                boolean z = (TextUtils.equals(qu6Var.I, c2.e) && qu6Var.H == c2.j && qu6Var.D == c2.d) ? false : true;
                qu6Var.B = c2.b;
                qu6Var.D = c2.d;
                qu6Var.I = c2.e;
                qu6Var.J = c2.f;
                qu6Var.E = c2.g;
                qu6Var.F = c2.h;
                qu6Var.G = c2.i;
                qu6Var.H = c2.j;
                if (z) {
                    synchronized (qu6Var) {
                        qu6Var.V = false;
                        qu6Var.W = false;
                        qu6Var.m = 0L;
                        qu6Var.P = 0L;
                        qu6Var.b = c2.c;
                    }
                }
                cy4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        bm.r(yp6Var.I);
        yp6Var.setSkipDrawSelector(true);
        yp6Var.m(true, false, f);
        yp6Var.invalidate();
        yp6Var.R.a(true, true);
        return true;
    }

    @Override // kj9
    public final void Y() {
        rkb rkbVar = (rkb) this.b;
        rkbVar.e0.a.i();
        rkbVar.E0.setViewHidden(false);
    }

    @Override // v3a
    public final void a(float f) {
        ei8 ei8Var = (ei8) this.b;
        di8[] di8VarArr = ei8Var.n;
        if (f != 1.0f || di8VarArr[1].getVisibility() == 0) {
            if (ei8Var.w) {
                di8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                di8VarArr[1].setTranslationX(di8VarArr[0].getMeasuredWidth() - (f * di8VarArr[0].getMeasuredWidth()));
            } else {
                di8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                di8VarArr[1].setTranslationX((f * di8VarArr[0].getMeasuredWidth()) - di8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                di8 di8Var = di8VarArr[0];
                di8VarArr[0] = di8VarArr[1];
                di8VarArr[1] = di8Var;
                di8Var.setVisibility(8);
            }
        }
    }

    @Override // v3a
    public final void c(int i, boolean z) {
        ei8 ei8Var = (ei8) this.b;
        di8[] di8VarArr = ei8Var.n;
        if (di8VarArr[0].e == i) {
            return;
        }
        ei8Var.e = i == ei8Var.h.getFirstTabId();
        di8 di8Var = di8VarArr[1];
        di8Var.e = i;
        di8Var.setVisibility(0);
        ei8Var.p0(true);
        ei8Var.w = z;
        t7 t7Var = ei8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(fi6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(fi6.M0(2131745404, null));
        }
    }

    @Override // uh8
    public final boolean e() {
        return true;
    }

    @Override // ig8
    public final void f(ArrayList arrayList) {
        ((gu5) this.b).e(arrayList, false);
    }

    @Override // u9
    public final void g(Object obj) {
        Map map = (Map) obj;
        fu4 fu4Var = (fu4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        bu4 bu4Var = (bu4) fu4Var.F.pollFirst();
        if (bu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = bu4Var.a;
            if (fu4Var.c.y(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // q58
    public final float get() {
        vk8 vk8Var = (vk8) this.b;
        e21 currentBrush = vk8Var.x0.getCurrentBrush();
        int i = vk8Var.q1;
        return currentBrush == null ? nf8.e(i).i : nf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // uh8
    public final void h() {
        jg8 jg8Var = (jg8) this.b;
        int size = jg8Var.b.size();
        wb wbVar = jg8Var.T;
        if (size != 0) {
            wbVar.invalidate();
            jg8Var.c0(true);
        } else {
            wbVar.setPivotX(0.0f);
            jg8Var.T.setPivotY(0.0f);
            jg8Var.c0(false);
        }
    }

    @Override // kj9
    public final void h0() {
        rkb rkbVar = (rkb) this.b;
        if (rkbVar.k0 != null) {
            rkbVar.x0(null, true);
        }
        rkbVar.E0.setViewHidden(true);
    }

    @Override // uh8
    public final void i(Editable editable) {
        jg8 jg8Var = (jg8) this.b;
        jx3 jx3Var = jg8Var.P;
        jg8Var.a = editable;
        jx3Var.setText(editable);
    }

    @Override // ml2
    public final boolean i0() {
        return false;
    }

    @Override // o7a
    public final void k(boolean z, float f) {
        cf6 cf6Var = (cf6) this.b;
        ef6 ef6Var = cf6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != we6.c()) {
            we6.g = c4f.b(round, 0, 100);
            we6.k();
            we6.d(false);
            ef6Var.e0();
            ArrayList arrayList = ef6Var.s;
            if (arrayList.isEmpty()) {
                ef6Var.d0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ye6(2, 0, 0, 0, we6.c() <= 0 ? fi6.M0(2131748589, null) : we6.c() >= 100 ? fi6.M0(2131748588, null) : fi6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(we6.c())))));
                ef6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    cf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // uh8
    public final void l(int i, boolean z, boolean z2) {
        jg8 jg8Var = (jg8) this.b;
        jg8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        jg8Var.b0(jg8Var.b, jg8Var.c, z2, i);
    }

    @Override // a13
    public final void m(x03 x03Var) {
        bs7 bs7Var = (bs7) this.b;
        bs7Var.t1 = true;
        String str = x03Var.c;
        bs7Var.D1.setText(str);
        bs7Var.B0(str, x03Var);
        bs7Var.t1 = false;
        bm.g3(new z97(this, (byte) 12), 300L);
        bs7Var.F1.requestFocus();
        as7 as7Var = bs7Var.F1;
        as7Var.setSelection(as7Var.length());
    }

    @Override // ml2
    public final boolean m2() {
        return true;
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        yp6Var.m(false, true, f);
        bm.g3(yp6Var.I, 450L);
        View view2 = yp6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        yp6Var.P = null;
        yp6Var.invalidate();
        yp6Var.R.a(false, true);
    }

    @Override // v3a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // fqc
    public final void onFirstFrameRendered() {
        rt6 rt6Var = (rt6) this.b;
        Surface surface = rt6Var.v1;
        if (surface != null) {
            rt6Var.c1.p(surface);
            rt6Var.y1 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw s68.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(int i, int i2, yd3 yd3Var) {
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
        ls6 ls6Var = (ls6) this.b;
        dnc dncVar = ls6Var.b;
        SparseArray sparseArray = ls6Var.c;
        p68 p68Var = ls6Var.m;
        p68 p68Var2 = ls6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (ls6Var.V == 2) {
                    ks6 ks6Var = (ks6) sparseArray.get(ls6Var.b0);
                    int i12 = ls6Var.e0;
                    p68 p68Var3 = ls6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ks6Var.c)) {
                        yd3Var.l(i2, false);
                        return;
                    }
                    p68Var3.K(i2);
                    yd3Var.d(p68Var3.a, 0, i2, false);
                    if (ls6Var.f) {
                        return;
                    }
                    byte[] bArr = p68Var3.a;
                    byte[] bArr2 = dn2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        p68Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                ls6Var.h(i);
                ks6 ks6Var2 = ls6Var.B;
                int i14 = ks6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    yd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ks6Var2.P = bArr3;
                yd3Var.d(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                ls6Var.h(i);
                byte[] bArr4 = new byte[i2];
                ls6Var.B.k = bArr4;
                yd3Var.d(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                yd3Var.d(bArr5, 0, i2, false);
                ls6Var.h(i);
                ls6Var.B.l = new vbc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(p68Var.a, (byte) 0);
                yd3Var.d(p68Var.a, 4 - i2, i2, false);
                p68Var.N(0);
                ls6Var.D = (int) p68Var.C();
                return;
            }
            if (i == 25506) {
                ls6Var.h(i);
                byte[] bArr6 = new byte[i2];
                ls6Var.B.m = bArr6;
                yd3Var.d(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw s68.a("Unexpected id: " + i, null);
            }
            ls6Var.h(i);
            byte[] bArr7 = new byte[i2];
            ls6Var.B.y = bArr7;
            yd3Var.d(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (ls6Var.V == 0) {
            ls6Var.b0 = (int) dncVar.e(yd3Var, false, true, 8);
            ls6Var.c0 = dncVar.b;
            ls6Var.X = -9223372036854775807L;
            ls6Var.V = (byte) 1;
            p68Var2.K(0);
        }
        ks6 ks6Var3 = (ks6) sparseArray.get(ls6Var.b0);
        if (ks6Var3 == null) {
            yd3Var.l(i2 - ls6Var.c0, false);
            ls6Var.V = (byte) 0;
            return;
        }
        ks6Var3.d0.getClass();
        if (ls6Var.V == 1) {
            ls6Var.n(yd3Var, 3);
            int i16 = (p68Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                ls6Var.Z = 1;
                int[] iArr2 = ls6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                ls6Var.a0 = iArr2;
                iArr2[0] = (i2 - ls6Var.c0) - 3;
            } else {
                ls6Var.n(yd3Var, 4);
                int i17 = (p68Var2.a[3] & ov7.d4) + 1;
                ls6Var.Z = i17;
                int[] iArr3 = ls6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                ls6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - ls6Var.c0) - 4;
                    int i19 = ls6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = ls6Var.Z - 1;
                        iArr = ls6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            ls6Var.n(yd3Var, i9);
                            int i23 = p68Var2.a[i22] & 255;
                            int[] iArr4 = ls6Var.a0;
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
                    iArr[i8] = ((i2 - ls6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw s68.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = ls6Var.Z - 1;
                        int[] iArr5 = ls6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - ls6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        ls6Var.n(yd3Var, i28);
                        if (p68Var2.a[i26] == 0) {
                            throw s68.a("No valid varint length mask found", null);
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
                            if ((p68Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                ls6Var.n(yd3Var, i7);
                                b2 = b3;
                                j = p68Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (p68Var2.a[i28] & 255);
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
                        int[] iArr6 = ls6Var.a0;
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
            byte[] bArr8 = p68Var2.a;
            ls6Var.W = ls6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + ls6Var.T;
            ls6Var.d0 = (ks6Var3.f == 1 || (i == 163 && (p68Var2.a[b] & 128) == 128)) ? 1 : i4;
            ls6Var.V = b;
            ls6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = ls6Var.Y;
                if (i32 >= ls6Var.Z) {
                    ls6Var.V = (byte) 0;
                    return;
                } else {
                    ls6Var.i(ks6Var3, ((ls6Var.Y * ks6Var3.g) / 1000) + ls6Var.W, ls6Var.d0, ls6Var.r(yd3Var, ks6Var3, ls6Var.a0[i32], false), 0);
                    ls6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = ls6Var.Y;
                if (i33 >= ls6Var.Z) {
                    return;
                }
                int[] iArr7 = ls6Var.a0;
                iArr7[i33] = ls6Var.r(yd3Var, ks6Var3, iArr7[i33], true);
                ls6Var.Y++;
            }
        }
    }

    @Override // o7a
    public final int p0() {
        return 0;
    }

    @Override // fqc
    public final void q() {
        rt6 rt6Var = (rt6) this.b;
        if (rt6Var.v1 != null) {
            rt6Var.Y0(0, 1);
        }
    }

    @Override // fna
    public final boolean q0() {
        if (!bm.F3()) {
            return true;
        }
        ((sf5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    public final o65 r() {
        a66 a66Var = (a66) this.b;
        z6f.j("no included points", !Double.isNaN(a66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(a66Var.b, a66Var.d), new LatLng(a66Var.c, a66Var.e));
        o65 o65Var = new o65();
        o65Var.a = latLngBounds;
        return o65Var;
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        ar8 ar8Var = (ar8) this.b;
        sw5 g = eddVar.a.g(519);
        ar8Var.r = g;
        ar8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ar8Var.c.requestLayout();
        return edd.b;
    }

    @Override // fqc
    public final void t() {
        s94 s94Var = ((rt6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // kj9
    public final void u() {
        wb wbVar = ((rkb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        yp6Var.m(false, true, f);
        bm.g3(yp6Var.I, 450L);
        yp6Var.P = null;
        yp6Var.invalidate();
        yp6Var.R.a(false, true);
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        yp6Var.m(false, false, f);
        yp6Var.invalidate();
    }

    @Override // kj9
    public final void w() {
        rkb rkbVar = (rkb) this.b;
        if (rkbVar.D0) {
            rkbVar.D0 = false;
        } else {
            rkbVar.L0.b(1);
            rkbVar.s((e21) e21.a.get(0));
        }
    }

    public final float x(rl4 rl4Var, rl4 rl4Var2) {
        int i = (int) rl4Var.a;
        int i2 = (int) rl4Var.b;
        int i3 = (int) rl4Var2.a;
        int i4 = (int) rl4Var2.b;
        float K = K(i, i2, i3, i4);
        float K2 = K((int) rl4Var2.a, i4, (int) rl4Var.a, i2);
        return Float.isNaN(K) ? K2 / 7.0f : Float.isNaN(K2) ? K / 7.0f : (K + K2) / 14.0f;
    }

    public final fk y(float f, float f2, int i, int i2) {
        fk b;
        fk b2;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        bl0 bl0Var = (bl0) this.b;
        int min = Math.min(bl0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw xu7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(bl0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw xu7.a();
        }
        bl0 bl0Var2 = (bl0) this.b;
        gk gkVar = new gk(bl0Var2, max, max2, min, min2, f);
        int i4 = gkVar.e;
        int i5 = gkVar.c;
        int i6 = i4 + i5;
        int i7 = gkVar.f;
        int i8 = (i7 / 2) + gkVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !bl0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!bl0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (gkVar.a(iArr) && (b2 = gkVar.b(i10, i11, iArr)) != null) {
                        return b2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (gkVar.a(iArr) && (b = gkVar.b(i10, i6, iArr)) != null) {
                return b;
            }
        }
        ArrayList arrayList = gkVar.b;
        if (arrayList.isEmpty()) {
            throw xu7.a();
        }
        return (fk) arrayList.get(0);
    }

    @Override // o7a
    public final void A() {
    }

    @Override // fna
    public final void S() {
    }

    @Override // v3a
    public final void d() {
    }

    @Override // uh8
    public final void j() {
    }

    @Override // ml2
    public final void m0() {
    }

    @Override // ml2
    public final void r0() {
    }

    @Override // kj9
    public final void s() {
    }

    @Override // fqc
    public final void b(iqc iqcVar) {
    }

    @Override // ml2
    public final void M(float f, float f2) {
    }

    @Override // ml2
    public final void o(float f, float f2) {
    }

    public /* synthetic */ pd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pd3(String str, int i, int i2) {
        this.a = (byte) 7;
        this.b = a.b.getSharedPreferences(o40.i(i, i2, str, "_"), 0);
    }

    @Override // w59
    public final Object get() {
        switch (this.a) {
            case 6:
                gm4 gm4Var = (gm4) ((vw5) this.b).a;
                gm4Var.getClass();
                xia xiaVar = xia.a;
                return xia.a(gm4Var);
            default:
                return this.b;
        }
    }
}
