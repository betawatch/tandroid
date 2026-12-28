// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class rj6 extends oi0 {
    public int H;
    public eda I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public xa7 R;
    public jub S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final wie W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public jj6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public rj6(Context context, int i, long j, boolean z, wie wieVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = b6f.w0;
        this.Q = -1;
        this.T = new ArrayList();
        this.X = true;
        this.e0 = false;
        this.f0 = false;
        this.b0 = z3;
        this.y = context;
        this.O = i;
        this.P = j;
        this.V = z;
        this.W = wieVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i == 6) {
            if (ek6.f(this.x).h(this.P) == null && this.J == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.K;
        byte b = this.O;
        if (b == 8) {
            if (location == null && (location = this.J) == null) {
                return;
            }
            this.U = true;
            Q();
            ek6.d(location, this.e ? 1 : 0, this);
            return;
        }
        if (b != 4) {
            if (location != null) {
                Location location2 = this.N;
                if (location2 == null || location2.distanceTo(location) > 20.0f) {
                    this.M = null;
                }
                this.U = true;
                Q();
                ek6.d(location, this.d ? 2 : 0, this);
                return;
            }
            return;
        }
        if (location == null && (location = this.J) == null) {
            return;
        }
        Location location3 = this.N;
        if (location3 == null || location3.distanceTo(location) > 100.0f) {
            this.M = null;
        }
        this.U = true;
        Q();
        ek6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M == null) {
                return null;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
            tL_messageMediaVenue.address = this.M;
            u0c u0cVar = new u0c();
            tL_messageMediaVenue.geo = u0cVar;
            Location location = this.K;
            if (location != null) {
                u0cVar.lat = location.getLatitude();
                tL_messageMediaVenue.geo._long = this.K.getLongitude();
                return tL_messageMediaVenue;
            }
            Location location2 = this.J;
            if (location2 != null) {
                u0cVar.lat = location2.getLatitude();
                tL_messageMediaVenue.geo._long = this.J.getLongitude();
            }
            return tL_messageMediaVenue;
        }
        xa7 xa7Var = this.R;
        if (xa7Var != null) {
            if (i == 1) {
                return xa7Var;
            }
            if (i <= 4 || i >= this.T.size() + 5) {
                return null;
            }
            return this.T.get(i - 5);
        }
        int i2 = 2;
        if (b != 2) {
            return null;
        }
        dk6 h = ek6.f(this.x).h(this.P);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.T.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        this.U = false;
        this.N = location;
        byte b = this.O;
        if (b == 8) {
            this.M = str2;
        } else {
            this.M = str;
        }
        if (b == 7 && this.f0) {
            this.Y = null;
            this.Z = null;
        }
        boolean z = this.Z != null;
        if (b != 7) {
            Q();
            return;
        }
        this.Y = tL_messageMediaVenue;
        this.Z = tL_messageMediaVenue2;
        if (z != (tL_messageMediaVenue2 == null)) {
            m(1, 2);
            return;
        }
        g(1);
        if (this.Z == null) {
            s(2);
        } else {
            i(2);
        }
    }

    public final void L(Location location) {
        this.K = location;
        H();
        Q();
    }

    public final void M(Location location) {
        int i;
        boolean z = this.J == null;
        this.J = location;
        if (this.K == null) {
            H();
        }
        if (z && (i = this.Q) > 0) {
            g(i);
        }
        if (this.R != null) {
            h(1, new Object());
            if (this.T.isEmpty()) {
                return;
            }
            n(2, this.T.size(), new Object());
            return;
        }
        if (this.O != 2) {
            Q();
        } else {
            if (this.T.isEmpty()) {
                return;
            }
            n(2, this.T.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.T = new ArrayList(arrayList);
        long e = b6f.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((lj6) this.T.get(i)).a == e || ((lj6) this.T.get(i)).b.out) {
                this.T.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.e0 == z && this.f0 == z2) {
            return;
        }
        this.e0 = z;
        this.f0 = z2;
        if (z2) {
            this.Y = null;
            this.Z = null;
        }
        f();
    }

    public final void P(int i) {
        this.H = i;
        FrameLayout frameLayout = this.g0;
        if (frameLayout != null) {
            wf9 wf9Var = (wf9) frameLayout.getLayoutParams();
            if (wf9Var == null) {
                wf9Var = new wf9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) wf9Var).height = this.H;
            }
            this.g0.setLayoutParams(wf9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(eda edaVar) {
        String str;
        if (edaVar != null) {
            byte b = this.O;
            if (b == 8) {
                edaVar.b(ki6.M0(2131745067, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? ki6.M0(2131748418, null) : ki6.M0(2131743326, null));
                edaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    edaVar.b(ki6.M0(2131745167, null), ki6.a0(null, null, 2131754688, ki6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    edaVar.setHasLocation(true);
                    return;
                } else {
                    edaVar.b(ki6.M0(2131745167, null), this.e0 ? "" : ki6.M0(2131748418, null));
                    edaVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = ki6.M0(2131748418, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = ki6.M0(2131748418, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                edaVar.b(ki6.M0(2131753890, null), str);
            } else if (b == 4) {
                edaVar.b(ki6.M0(2131752135, null), str);
            } else {
                edaVar.b(ki6.M0(2131745146, null), str);
            }
            edaVar.setHasLocation(true);
        }
    }

    @Override // of9
    public final int b() {
        byte b = this.O;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.V;
            if (b == 7) {
                r2 = (this.Z != null ? 1 : 0) + 2 + (z ? 1 : 0);
            } else if (this.R != null) {
                if (!this.T.isEmpty()) {
                    r5 = this.T.size() + 3;
                } else if (!this.b0) {
                    r5 = 1;
                }
                r2 = 2 + r5;
            } else if (b == 2) {
                dk6 h = ek6.f(this.x).h(this.P);
                int size = this.T.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    r5 = 1;
                }
                r2 = size + r5;
            } else {
                r2 = (b == 1 ? 3 : 2) + (z ? 1 : 0);
            }
        }
        return (this.c0 == null || !this.d0) ? r2 : r2 + 1;
    }

    @Override // of9
    public final int d(int i) {
        if (i == b() - 1 && this.c0 != null && this.d0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.O;
        if (b == 6) {
            return 8;
        }
        if (this.V && i == b() - 1) {
            return 11;
        }
        if (b == 5) {
            return 8;
        }
        if (b != 4) {
            dk6 h = (b == 2 || b == 1) ? ek6.f(this.x).h(this.P) : null;
            if (this.R != null) {
                if (this.T.isEmpty()) {
                    return i == 2 ? 9 : 8;
                }
                if (i == 2) {
                    return 10;
                }
                if (i == 3) {
                    return 2;
                }
                if (i != 4) {
                    return 8;
                }
                this.Q = i;
                return 6;
            }
            if (b == 2) {
                if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                    if (i != 1) {
                        return 8;
                    }
                    if (h == null || h.d != Integer.MAX_VALUE) {
                        this.Q = i;
                        return 6;
                    }
                }
                return 7;
            }
            if (b == 1 && i == 2) {
                if (h != null) {
                    this.Q = -1;
                    return 7;
                }
                this.Q = i;
                return 6;
            }
            if (b == 7) {
                return 12;
            }
        }
        return 1;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            wf9 wf9Var = (wf9) view.getLayoutParams();
            if (wf9Var == null) {
                wf9Var = new wf9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) wf9Var).height = this.H;
            }
            view.setLayoutParams(wf9Var);
            return;
        }
        if (i2 == 1) {
            eda edaVar = (eda) view;
            eda edaVar2 = this.I;
            if (edaVar2 == null || !edaVar2.isAttachedToWindow()) {
                this.I = edaVar;
            }
            R(edaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((zl5) view).setText(ki6.M0(2131748476, null));
            return;
        }
        if (i2 == 6) {
            eda edaVar3 = (eda) view;
            edaVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            edaVar3.y = i4 < b() && d(i4) == 7;
            edaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((eda) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                uj6 uj6Var = (uj6) view;
                if (this.f0) {
                    uj6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    uj6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    uj6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        ora oraVar = (ora) view;
        if (this.O == 6) {
            oraVar.b(this.R, this.J, this.e0);
            return;
        }
        jub jubVar = this.S;
        long j = this.P;
        if (jubVar != null) {
            TextView textView = oraVar.f;
            Location location = oraVar.y;
            cg0 cg0Var = oraVar.c;
            oraVar.I = b6f.w0;
            String str = jubVar.address;
            oraVar.n = null;
            boolean D = fj3.D(j);
            int i5 = oraVar.I;
            String str2 = "";
            if (D) {
                qzc b2 = gj7.w1(i5).b2(Long.valueOf(j));
                if (b2 != null) {
                    oraVar.n = new sd0(0, b2);
                    str2 = n6f.r(b2);
                    cg0Var.g(b2, oraVar.n);
                }
            } else {
                tub O0 = gj7.w1(i5).O0(Long.valueOf(-j));
                if (O0 != null) {
                    sd0 sd0Var = new sd0(O0);
                    oraVar.n = sd0Var;
                    str2 = O0.title;
                    cg0Var.g(O0, sd0Var);
                }
            }
            oraVar.d.l(str2, false);
            location.setLatitude(jubVar.geo_point.lat);
            location.setLongitude(jubVar.geo_point._long);
            oraVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        xa7 xa7Var = this.R;
        if (xa7Var != null) {
            if (i == 1) {
                oraVar.b(xa7Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        dk6 h = ek6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        lj6 lj6Var = (lj6) this.T.get(i6);
        Location location2 = this.J;
        cg0 cg0Var2 = oraVar.c;
        hua huaVar = oraVar.d;
        Location location3 = oraVar.y;
        oraVar.x = lj6Var;
        boolean D2 = fj3.D(lj6Var.a);
        int i7 = oraVar.I;
        if (D2) {
            qzc b22 = gj7.w1(i7).b2(Long.valueOf(lj6Var.a));
            if (b22 != null) {
                oraVar.n.p(b22);
                huaVar.l(hx2.m(0, b22.first_name, b22.last_name), false);
                cg0Var2.g(b22, oraVar.n);
            }
        } else {
            tub O02 = gj7.w1(i7).O0(Long.valueOf(-lj6Var.a));
            if (O02 != null) {
                oraVar.n.o(O02);
                huaVar.l(O02.title, false);
                cg0Var2.g(O02, oraVar.n);
            }
        }
        nq5 a = lj6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = lj6Var.b.edit_date;
        String D3 = ki6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = oraVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + ki6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            wie wieVar = this.W;
            if (i == 1) {
                view = new eda(wieVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        eda edaVar = new eda(wieVar, context, true, false);
                        edaVar.setDialogId(j);
                        view = edaVar;
                        break;
                    case 7:
                        eda edaVar2 = new eda(wieVar, context, true, true);
                        edaVar2.setDialogId(j);
                        view = edaVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new ora((b == 4 || b == 5 || b == 3) ? 16 : 54, wieVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        fk6 fk6Var = new fk6(context, wieVar);
                        fk6Var.setOnButtonClick(new s35(this, (byte) 26));
                        view2 = fk6Var;
                        view = view2;
                        break;
                    case 10:
                        View ykaVar = new yka(context, (g59) null);
                        new vo2(new ColorDrawable(aje.u0(aje.U6, wieVar)), aje.Y0(context, R.drawable.greydivider_bottom, aje.V6)).x = true;
                        view = ykaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        uj6 uj6Var = new uj6(context, wieVar);
                        uj6Var.setAllowTextAnimation(true);
                        view = uj6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new zl5(context, wieVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new wf9(-1, this.H));
            view = frameLayout;
        }
        return new ue9(view);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        if (kg9Var.f == 1) {
            this.I = (eda) kg9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
