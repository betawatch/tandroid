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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pd3 implements bq3, vsa, b69, u9, hq5, lna, og8, c69, w58, u7a, ml2, rqc, a13, qj9, ai8, b4a, yz7 {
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
                this.b = new wo6();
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

    public final wu6 B(nx4 nx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        hy4 hy4Var = (hy4) sparseArray.get(nx4Var.a);
        if (hy4Var == null) {
            int i = nx4Var.b;
            int i2 = nx4Var.a;
            long j = nx4Var.d;
            String str = nx4Var.e;
            hy4Var = new hy4(nx4Var, new wu6(i, i2, nx4Var.f, nx4Var.g, nx4Var.h, nx4Var.i, j, nx4Var.j, str, nx4Var.c));
            sparseArray.put(i2, hy4Var);
        }
        return hy4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((wo6) this.b).f(j);
    }

    public final pd3 D(mq5 mq5Var) {
        f66 f66Var = (f66) this.b;
        LatLng latLng = new LatLng(mq5Var.a, mq5Var.b);
        f66Var.getClass();
        double d2 = f66Var.b;
        double d3 = latLng.a;
        f66Var.b = Math.min(d2, d3);
        f66Var.c = Math.max(f66Var.c, d3);
        boolean isNaN = Double.isNaN(f66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            f66Var.d = d4;
            f66Var.e = d4;
            return this;
        }
        double d5 = f66Var.d;
        double d6 = f66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                f66Var.d = d4;
                return this;
            }
            f66Var.e = d4;
        }
        return this;
    }

    @Override // qj9
    public final boolean E() {
        dlb dlbVar = (dlb) this.b;
        boolean z = dlbVar.k0 == null;
        if (!z) {
            dlbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        qs6 qs6Var = (qs6) this.b;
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
                throw y68.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw y68.a("ContentEncodingScope " + j + " not supported", null);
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
            case uv7.O1 /* 131 */:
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
            case uv7.h2 /* 152 */:
                qs6Var.k(i).d = j == 1;
                return;
            case uv7.k2 /* 155 */:
                qs6Var.X = qs6Var.p(j);
                return;
            case uv7.o2 /* 159 */:
                qs6Var.h(i);
                qs6Var.B.Q = (int) j;
                return;
            case uv7.F2 /* 176 */:
                qs6Var.h(i);
                qs6Var.B.o = (int) j;
                return;
            case uv7.I2 /* 179 */:
                if (qs6Var.C) {
                    return;
                }
                qs6Var.g(i);
                qs6Var.H = qs6Var.p(j);
                return;
            case uv7.P2 /* 186 */:
                qs6Var.h(i);
                qs6Var.B.p = (int) j;
                return;
            case uv7.r3 /* 215 */:
                qs6Var.h(i);
                qs6Var.B.d = (int) j;
                return;
            case 231:
                qs6Var.T = qs6Var.p(j);
                return;
            case TLRPC.LAYER /* 238 */:
                qs6Var.e0 = (int) j;
                return;
            case uv7.V3 /* 247 */:
                if (qs6Var.C) {
                    return;
                }
                qs6Var.g(i);
                qs6Var.I = (int) j;
                return;
            case uv7.Z3 /* 251 */:
                qs6Var.f0 = true;
                return;
            case 16871:
                qs6Var.h(i);
                qs6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw y68.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw y68.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw y68.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw y68.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw y68.a("AESSettingsCipherMode " + j + " not supported", null);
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
                        int g = no2.g((int) j);
                        if (g != -1) {
                            qs6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        qs6Var.h(i);
                        int f = no2.f((int) j);
                        if (f != -1) {
                            qs6Var.B.A = f;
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

    public final nx4 G(wu6 wu6Var) {
        hy4 hy4Var = (hy4) ((SparseArray) this.b).get(wu6Var.C);
        if (hy4Var == null || hy4Var.b != wu6Var) {
            return null;
        }
        return hy4Var.a;
    }

    public final void H(co6 co6Var) {
        mo6 mo6Var = (mo6) this.b;
        boolean z = true;
        mo6Var.O = true;
        no6 no6Var = mo6Var.h0;
        no6Var.K = false;
        no6Var.C1(0, false);
        if (bm.O1()) {
            boolean z2 = no6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = no6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || no6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || no6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            ko6 ko6Var = mo6Var.a;
            if (ko6Var != null && "888".equals(ko6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (no6Var.w) {
                no6Var.r.clear();
                if (!z2) {
                    no6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    no6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    no6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    no6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!no6Var.r.isEmpty()) {
                    SharedPreferences e1 = oj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !no6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !no6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            no6Var.getParentActivity().requestPermissions((String[]) no6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131751730, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    de deVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        deVar.U = ki6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        deVar.U = ki6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        deVar.U = ki6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = gyb.F5;
                    alertDialog$Builder.l(i2, 46, gyb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    no6Var.h = no6Var.showDialog(deVar);
                    mo6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        lo6 lo6Var = new lo6((byte) 0, this, co6Var);
        int i4 = co6.G;
        co6Var.h.b.a(z, z);
        bm.g3(lo6Var, 400L);
    }

    public final void I(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            dk.t0(ki6.M0(2131747046, null), pVar);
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
                    return p4f.b(i20, i21, i5, i6);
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
            return p4f.b(i19, i8, i5, i6);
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
        dq6 dq6Var = (dq6) this.b;
        View view = null;
        dq6Var.P = null;
        int childCount = dq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = dq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || dq6Var.Q.contains(view)) ? false : true;
    }

    @Override // w58
    public final void K1(float f) {
        bl8 bl8Var = (bl8) this.b;
        tf8.e(bl8Var.q1).k(String.valueOf(e21.a.indexOf(bl8Var.x0.getCurrentBrush())), f);
        pqb pqbVar = bl8Var.l1;
        pqbVar.c = f;
        bl8Var.o0(pqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        qs6 qs6Var = (qs6) this.b;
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
            ps6Var.E = uv7.d3;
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
                throw y68.a("Multiple Segment elements not supported", null);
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

    @Override // og8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((lu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        qs6 qs6Var = (qs6) this.b;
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
            throw y68.a("DocType " + str + " not supported", null);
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

    public final void P(oy4 oy4Var, gy4 gy4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            hy4 hy4Var = (hy4) ((SparseArray) this.b).valueAt(size);
            nx4 nx4Var = hy4Var.a;
            nx4 c2 = oy4Var.c(nx4Var.a, nx4Var.c);
            if (c2 == null) {
                c2 = oy4Var.c(hy4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!gy4Var.d(hy4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != hy4Var.a) {
                wu6 wu6Var = hy4Var.b;
                boolean z = (TextUtils.equals(wu6Var.I, c2.e) && wu6Var.H == c2.j && wu6Var.D == c2.d) ? false : true;
                wu6Var.B = c2.b;
                wu6Var.D = c2.d;
                wu6Var.I = c2.e;
                wu6Var.J = c2.f;
                wu6Var.E = c2.g;
                wu6Var.F = c2.h;
                wu6Var.G = c2.i;
                wu6Var.H = c2.j;
                if (z) {
                    synchronized (wu6Var) {
                        wu6Var.V = false;
                        wu6Var.W = false;
                        wu6Var.m = 0L;
                        wu6Var.P = 0L;
                        wu6Var.b = c2.c;
                    }
                }
                hy4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        bm.r(dq6Var.I);
        dq6Var.setSkipDrawSelector(true);
        dq6Var.m(true, false, f);
        dq6Var.invalidate();
        dq6Var.R.a(true, true);
        return true;
    }

    @Override // qj9
    public final void Y() {
        dlb dlbVar = (dlb) this.b;
        dlbVar.e0.a.i();
        dlbVar.E0.setViewHidden(false);
    }

    @Override // b4a
    public final void a(float f) {
        ki8 ki8Var = (ki8) this.b;
        ji8[] ji8VarArr = ki8Var.n;
        if (f != 1.0f || ji8VarArr[1].getVisibility() == 0) {
            if (ki8Var.w) {
                ji8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                ji8VarArr[1].setTranslationX(ji8VarArr[0].getMeasuredWidth() - (f * ji8VarArr[0].getMeasuredWidth()));
            } else {
                ji8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                ji8VarArr[1].setTranslationX((f * ji8VarArr[0].getMeasuredWidth()) - ji8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ji8 ji8Var = ji8VarArr[0];
                ji8VarArr[0] = ji8VarArr[1];
                ji8VarArr[1] = ji8Var;
                ji8Var.setVisibility(8);
            }
        }
    }

    @Override // b4a
    public final void c(int i, boolean z) {
        ki8 ki8Var = (ki8) this.b;
        ji8[] ji8VarArr = ki8Var.n;
        if (ji8VarArr[0].e == i) {
            return;
        }
        ki8Var.e = i == ki8Var.h.getFirstTabId();
        ji8 ji8Var = ji8VarArr[1];
        ji8Var.e = i;
        ji8Var.setVisibility(0);
        ki8Var.p0(true);
        ki8Var.w = z;
        t7 t7Var = ki8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(ki6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(ki6.M0(2131745404, null));
        }
    }

    @Override // ai8
    public final boolean e() {
        return true;
    }

    @Override // og8
    public final void f(ArrayList arrayList) {
        ((lu5) this.b).e(arrayList, false);
    }

    @Override // u9
    public final void g(Object obj) {
        Map map = (Map) obj;
        iu4 iu4Var = (iu4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        eu4 eu4Var = (eu4) iu4Var.F.pollFirst();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = eu4Var.a;
            if (iu4Var.c.x(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // w58
    public final float get() {
        bl8 bl8Var = (bl8) this.b;
        e21 currentBrush = bl8Var.x0.getCurrentBrush();
        int i = bl8Var.q1;
        return currentBrush == null ? tf8.e(i).i : tf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // u7a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // ai8
    public final void h() {
        pg8 pg8Var = (pg8) this.b;
        int size = pg8Var.b.size();
        wb wbVar = pg8Var.T;
        if (size != 0) {
            wbVar.invalidate();
            pg8Var.c0(true);
        } else {
            wbVar.setPivotX(0.0f);
            pg8Var.T.setPivotY(0.0f);
            pg8Var.c0(false);
        }
    }

    @Override // qj9
    public final void h0() {
        dlb dlbVar = (dlb) this.b;
        if (dlbVar.k0 != null) {
            dlbVar.x0(null, true);
        }
        dlbVar.E0.setViewHidden(true);
    }

    @Override // ai8
    public final void i(Editable editable) {
        pg8 pg8Var = (pg8) this.b;
        mx3 mx3Var = pg8Var.P;
        pg8Var.a = editable;
        mx3Var.setText(editable);
    }

    @Override // ml2
    public final boolean i0() {
        return false;
    }

    @Override // u7a
    public final void k(boolean z, float f) {
        hf6 hf6Var = (hf6) this.b;
        jf6 jf6Var = hf6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != bf6.c()) {
            bf6.g = q4f.b(round, 0, 100);
            bf6.k();
            bf6.d(false);
            jf6Var.e0();
            ArrayList arrayList = jf6Var.s;
            if (arrayList.isEmpty()) {
                jf6Var.d0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new df6(2, 0, 0, 0, bf6.c() <= 0 ? ki6.M0(2131748589, null) : bf6.c() >= 100 ? ki6.M0(2131748588, null) : ki6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(bf6.c())))));
                jf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    hf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // ai8
    public final void l(int i, boolean z, boolean z2) {
        pg8 pg8Var = (pg8) this.b;
        pg8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        pg8Var.b0(pg8Var.b, pg8Var.c, z2, i);
    }

    @Override // a13
    public final void m(x03 x03Var) {
        hs7 hs7Var = (hs7) this.b;
        hs7Var.t1 = true;
        String str = x03Var.c;
        hs7Var.D1.setText(str);
        hs7Var.B0(str, x03Var);
        hs7Var.t1 = false;
        bm.g3(new da7(this, (byte) 13), 300L);
        hs7Var.F1.requestFocus();
        gs7 gs7Var = hs7Var.F1;
        gs7Var.setSelection(gs7Var.length());
    }

    @Override // ml2
    public final boolean m2() {
        return true;
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        dq6Var.m(false, true, f);
        bm.g3(dq6Var.I, 450L);
        View view2 = dq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        dq6Var.P = null;
        dq6Var.invalidate();
        dq6Var.R.a(false, true);
    }

    @Override // b4a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // rqc
    public final void onFirstFrameRendered() {
        wt6 wt6Var = (wt6) this.b;
        Surface surface = wt6Var.v1;
        if (surface != null) {
            wt6Var.c1.w(surface);
            wt6Var.y1 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw y68.a("EBML lacing sample size out of range.", null);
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
        qs6 qs6Var = (qs6) this.b;
        pnc pncVar = qs6Var.b;
        SparseArray sparseArray = qs6Var.c;
        v68 v68Var = qs6Var.m;
        v68 v68Var2 = qs6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (qs6Var.V == 2) {
                    ps6 ps6Var = (ps6) sparseArray.get(qs6Var.b0);
                    int i12 = qs6Var.e0;
                    v68 v68Var3 = qs6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ps6Var.c)) {
                        yd3Var.l(i2, false);
                        return;
                    }
                    v68Var3.K(i2);
                    yd3Var.d(v68Var3.a, 0, i2, false);
                    if (qs6Var.f) {
                        return;
                    }
                    byte[] bArr = v68Var3.a;
                    byte[] bArr2 = dn2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        v68Var3.K(0);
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
                    yd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ps6Var2.P = bArr3;
                yd3Var.d(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                qs6Var.h(i);
                byte[] bArr4 = new byte[i2];
                qs6Var.B.k = bArr4;
                yd3Var.d(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                yd3Var.d(bArr5, 0, i2, false);
                qs6Var.h(i);
                qs6Var.B.l = new gcc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(v68Var.a, (byte) 0);
                yd3Var.d(v68Var.a, 4 - i2, i2, false);
                v68Var.N(0);
                qs6Var.D = (int) v68Var.C();
                return;
            }
            if (i == 25506) {
                qs6Var.h(i);
                byte[] bArr6 = new byte[i2];
                qs6Var.B.m = bArr6;
                yd3Var.d(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw y68.a("Unexpected id: " + i, null);
            }
            qs6Var.h(i);
            byte[] bArr7 = new byte[i2];
            qs6Var.B.y = bArr7;
            yd3Var.d(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (qs6Var.V == 0) {
            qs6Var.b0 = (int) pncVar.e(yd3Var, false, true, 8);
            qs6Var.c0 = pncVar.b;
            qs6Var.X = -9223372036854775807L;
            qs6Var.V = (byte) 1;
            v68Var2.K(0);
        }
        ps6 ps6Var3 = (ps6) sparseArray.get(qs6Var.b0);
        if (ps6Var3 == null) {
            yd3Var.l(i2 - qs6Var.c0, false);
            qs6Var.V = (byte) 0;
            return;
        }
        ps6Var3.d0.getClass();
        if (qs6Var.V == 1) {
            qs6Var.n(yd3Var, 3);
            int i16 = (v68Var2.a[2] & 6) >> 1;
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
                qs6Var.n(yd3Var, 4);
                int i17 = (v68Var2.a[3] & uv7.d4) + 1;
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
                            qs6Var.n(yd3Var, i9);
                            int i23 = v68Var2.a[i22] & 255;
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
                        throw y68.a("Unexpected lacing value: " + i16, null);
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
                        qs6Var.n(yd3Var, i28);
                        if (v68Var2.a[i26] == 0) {
                            throw y68.a("No valid varint length mask found", null);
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
                            if ((v68Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                qs6Var.n(yd3Var, i7);
                                b2 = b3;
                                j = v68Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (v68Var2.a[i28] & 255);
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
            byte[] bArr8 = v68Var2.a;
            qs6Var.W = qs6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + qs6Var.T;
            qs6Var.d0 = (ps6Var3.f == 1 || (i == 163 && (v68Var2.a[b] & 128) == 128)) ? 1 : i4;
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
                    qs6Var.i(ps6Var3, ((qs6Var.Y * ps6Var3.g) / 1000) + qs6Var.W, qs6Var.d0, qs6Var.r(yd3Var, ps6Var3, qs6Var.a0[i32], false), 0);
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
                iArr7[i33] = qs6Var.r(yd3Var, ps6Var3, iArr7[i33], true);
                qs6Var.Y++;
            }
        }
    }

    @Override // u7a
    public final int p0() {
        return 0;
    }

    @Override // rqc
    public final void q() {
        wt6 wt6Var = (wt6) this.b;
        if (wt6Var.v1 != null) {
            wt6Var.Y0(0, 1);
        }
    }

    @Override // lna
    public final boolean q0() {
        if (!bm.F3()) {
            return true;
        }
        ((xf5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    public final t65 r() {
        f66 f66Var = (f66) this.b;
        n7f.j("no included points", !Double.isNaN(f66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(f66Var.b, f66Var.d), new LatLng(f66Var.c, f66Var.e));
        t65 t65Var = new t65();
        t65Var.a = latLngBounds;
        return t65Var;
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        gr8 gr8Var = (gr8) this.b;
        xw5 g = rddVar.a.g(519);
        gr8Var.r = g;
        gr8Var.d.setPadding(g.a, g.b, g.c, g.d);
        gr8Var.c.requestLayout();
        return rdd.b;
    }

    @Override // rqc
    public final void t() {
        v94 v94Var = ((wt6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override // qj9
    public final void u() {
        wb wbVar = ((dlb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        dq6Var.m(false, true, f);
        bm.g3(dq6Var.I, 450L);
        dq6Var.P = null;
        dq6Var.invalidate();
        dq6Var.R.a(false, true);
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        dq6Var.m(false, false, f);
        dq6Var.invalidate();
    }

    @Override // qj9
    public final void w() {
        dlb dlbVar = (dlb) this.b;
        if (dlbVar.D0) {
            dlbVar.D0 = false;
        } else {
            dlbVar.L0.b(1);
            dlbVar.s((e21) e21.a.get(0));
        }
    }

    public final float x(ul4 ul4Var, ul4 ul4Var2) {
        int i = (int) ul4Var.a;
        int i2 = (int) ul4Var.b;
        int i3 = (int) ul4Var2.a;
        int i4 = (int) ul4Var2.b;
        float K = K(i, i2, i3, i4);
        float K2 = K((int) ul4Var2.a, i4, (int) ul4Var.a, i2);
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
            throw dv7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(bl0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw dv7.a();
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
            throw dv7.a();
        }
        return (fk) arrayList.get(0);
    }

    @Override // u7a
    public final void A() {
    }

    @Override // lna
    public final void S() {
    }

    @Override // b4a
    public final void d() {
    }

    @Override // ai8
    public final void j() {
    }

    @Override // ml2
    public final void m0() {
    }

    @Override // ml2
    public final void r0() {
    }

    @Override // qj9
    public final void s() {
    }

    @Override // rqc
    public final void b(uqc uqcVar) {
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

    @Override // c69
    public final Object get() {
        switch (this.a) {
            case 6:
                jm4 jm4Var = (jm4) ((ax5) this.b).a;
                jm4Var.getClass();
                dja djaVar = dja.a;
                return dja.a(jm4Var);
            default:
                return this.b;
        }
    }
}
