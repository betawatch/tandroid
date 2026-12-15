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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class oj6 extends yh0 {
    public int E;
    public zda F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public ab7 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final yxb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public gj6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public oj6(Context context, int i, long j, boolean z, yxb yxbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = dlc.t0;
        this.N = -1;
        this.Q = new ArrayList();
        this.U = true;
        this.b0 = false;
        this.c0 = false;
        this.Y = z3;
        this.y = context;
        this.L = i;
        this.M = j;
        this.S = z;
        this.T = yxbVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 6) {
            if (bk6.f(this.x).h(this.M) == null && this.G == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.H;
        byte b = this.L;
        if (b == 8) {
            if (location == null && (location = this.G) == null) {
                return;
            }
            this.R = true;
            Q();
            bk6.d(location, this.e ? 1 : 0, this);
            return;
        }
        if (b != 4) {
            if (location != null) {
                Location location2 = this.K;
                if (location2 == null || location2.distanceTo(location) > 20.0f) {
                    this.J = null;
                }
                this.R = true;
                Q();
                bk6.d(location, this.d ? 2 : 0, this);
                return;
            }
            return;
        }
        if (location == null && (location = this.G) == null) {
            return;
        }
        Location location3 = this.K;
        if (location3 == null || location3.distanceTo(location) > 100.0f) {
            this.J = null;
        }
        this.R = true;
        Q();
        bk6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.L;
        if (b == 4) {
            if (this.J == null) {
                return null;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
            tL_messageMediaVenue.address = this.J;
            TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
            tL_messageMediaVenue.geo = tL_geoPoint;
            Location location = this.H;
            if (location != null) {
                tL_geoPoint.lat = location.getLatitude();
                tL_messageMediaVenue.geo._long = this.H.getLongitude();
                return tL_messageMediaVenue;
            }
            Location location2 = this.G;
            if (location2 != null) {
                tL_geoPoint.lat = location2.getLatitude();
                tL_messageMediaVenue.geo._long = this.G.getLongitude();
            }
            return tL_messageMediaVenue;
        }
        ab7 ab7Var = this.O;
        if (ab7Var != null) {
            if (i == 1) {
                return ab7Var;
            }
            if (i <= 4 || i >= this.Q.size() + 5) {
                return null;
            }
            return this.Q.get(i - 5);
        }
        int i2 = 2;
        if (b != 2) {
            return null;
        }
        ak6 h = bk6.f(this.x).h(this.M);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.Q.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        this.R = false;
        this.K = location;
        byte b = this.L;
        if (b == 8) {
            this.J = str2;
        } else {
            this.J = str;
        }
        if (b == 7 && this.c0) {
            this.V = null;
            this.W = null;
        }
        boolean z = this.W != null;
        if (b != 7) {
            Q();
            return;
        }
        this.V = tL_messageMediaVenue;
        this.W = tL_messageMediaVenue2;
        if (z != (tL_messageMediaVenue2 == null)) {
            m(1, 2);
            return;
        }
        g(1);
        if (this.W == null) {
            s(2);
        } else {
            i(2);
        }
    }

    public final void L(Location location) {
        this.H = location;
        H();
        Q();
    }

    public final void M(Location location) {
        int i;
        boolean z = this.G == null;
        this.G = location;
        if (this.H == null) {
            H();
        }
        if (z && (i = this.N) > 0) {
            g(i);
        }
        if (this.O != null) {
            h(1, new Object());
            if (this.Q.isEmpty()) {
                return;
            }
            n(2, this.Q.size(), new Object());
            return;
        }
        if (this.L != 2) {
            Q();
        } else {
            if (this.Q.isEmpty()) {
                return;
            }
            n(2, this.Q.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.Q = new ArrayList(arrayList);
        long e = dlc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((ij6) this.Q.get(i)).a == e || ((ij6) this.Q.get(i)).b.out) {
                this.Q.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.b0 == z && this.c0 == z2) {
            return;
        }
        this.b0 = z;
        this.c0 = z2;
        if (z2) {
            this.V = null;
            this.W = null;
        }
        f();
    }

    public final void P(int i) {
        this.E = i;
        FrameLayout frameLayout = this.d0;
        if (frameLayout != null) {
            qg9 qg9Var = (qg9) frameLayout.getLayoutParams();
            if (qg9Var == null) {
                qg9Var = new qg9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) qg9Var).height = this.E;
            }
            this.d0.setLayoutParams(qg9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(zda zdaVar) {
        String str;
        if (zdaVar != null) {
            byte b = this.L;
            if (b == 8) {
                zdaVar.b(hi6.M0(2131745145, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? hi6.M0(2131748497, null) : hi6.M0(2131743435, null));
                zdaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    zdaVar.b(hi6.M0(2131745245, null), hi6.a0(null, null, 2131754688, hi6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    zdaVar.setHasLocation(true);
                    return;
                } else {
                    zdaVar.b(hi6.M0(2131745245, null), this.b0 ? "" : hi6.M0(2131748497, null));
                    zdaVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = hi6.M0(2131748497, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = hi6.M0(2131748497, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                zdaVar.b(hi6.M0(2131753922, null), str);
            } else if (b == 4) {
                zdaVar.b(hi6.M0(2131752170, null), str);
            } else {
                zdaVar.b(hi6.M0(2131745224, null), str);
            }
            zdaVar.setHasLocation(true);
        }
    }

    @Override // ig9
    public final int b() {
        byte b = this.L;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.S;
            if (b == 7) {
                r2 = (this.W != null ? 1 : 0) + 2 + (z ? 1 : 0);
            } else if (this.O != null) {
                if (!this.Q.isEmpty()) {
                    r5 = this.Q.size() + 3;
                } else if (!this.Y) {
                    r5 = 1;
                }
                r2 = 2 + r5;
            } else if (b == 2) {
                ak6 h = bk6.f(this.x).h(this.M);
                int size = this.Q.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    r5 = 1;
                }
                r2 = size + r5;
            } else {
                r2 = (b == 1 ? 3 : 2) + (z ? 1 : 0);
            }
        }
        return (this.Z == null || !this.a0) ? r2 : r2 + 1;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == b() - 1 && this.Z != null && this.a0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.L;
        if (b == 6) {
            return 8;
        }
        if (this.S && i == b() - 1) {
            return 11;
        }
        if (b == 5) {
            return 8;
        }
        if (b != 4) {
            ak6 h = (b == 2 || b == 1) ? bk6.f(this.x).h(this.M) : null;
            if (this.O != null) {
                if (this.Q.isEmpty()) {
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
                this.N = i;
                return 6;
            }
            if (b == 2) {
                if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                    if (i != 1) {
                        return 8;
                    }
                    if (h == null || h.d != Integer.MAX_VALUE) {
                        this.N = i;
                        return 6;
                    }
                }
                return 7;
            }
            if (b == 1 && i == 2) {
                if (h != null) {
                    this.N = -1;
                    return 7;
                }
                this.N = i;
                return 6;
            }
            if (b == 7) {
                return 12;
            }
        }
        return 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            qg9 qg9Var = (qg9) view.getLayoutParams();
            if (qg9Var == null) {
                qg9Var = new qg9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) qg9Var).height = this.E;
            }
            view.setLayoutParams(qg9Var);
            return;
        }
        if (i2 == 1) {
            zda zdaVar = (zda) view;
            zda zdaVar2 = this.F;
            if (zdaVar2 == null || !zdaVar2.isAttachedToWindow()) {
                this.F = zdaVar;
            }
            R(zdaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((vl5) view).setText(hi6.M0(2131748555, null));
            return;
        }
        if (i2 == 6) {
            zda zdaVar3 = (zda) view;
            zdaVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            zdaVar3.y = i4 < b() && d(i4) == 7;
            zdaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((zda) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                rj6 rj6Var = (rj6) view;
                if (this.c0) {
                    rj6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    rj6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    rj6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        kta ktaVar = (kta) view;
        if (this.L == 6) {
            ktaVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = ktaVar.f;
            Location location = ktaVar.y;
            mf0 mf0Var = ktaVar.c;
            ktaVar.F = dlc.t0;
            String str = tL_channelLocation.address;
            ktaVar.n = null;
            boolean D = si3.D(j);
            int i5 = ktaVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(j));
                if (X1 != null) {
                    ktaVar.n = new ad0(0, X1);
                    str2 = rlc.r(X1);
                    mf0Var.g(X1, ktaVar.n);
                }
            } else {
                TLRPC.Chat M0 = lj7.s1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    ad0 ad0Var = new ad0(M0);
                    ktaVar.n = ad0Var;
                    str2 = M0.title;
                    mf0Var.g(M0, ad0Var);
                }
            }
            ktaVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            ktaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        ab7 ab7Var = this.O;
        if (ab7Var != null) {
            if (i == 1) {
                ktaVar.b(ab7Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        ak6 h = bk6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        ij6 ij6Var = (ij6) this.Q.get(i6);
        Location location2 = this.G;
        mf0 mf0Var2 = ktaVar.c;
        vva vvaVar = ktaVar.d;
        Location location3 = ktaVar.y;
        ktaVar.x = ij6Var;
        boolean D2 = si3.D(ij6Var.a);
        int i7 = ktaVar.F;
        if (D2) {
            TLRPC.User X12 = lj7.s1(i7).X1(Long.valueOf(ij6Var.a));
            if (X12 != null) {
                ktaVar.n.q(X12);
                vvaVar.l(by2.m(0, X12.first_name, X12.last_name), false);
                mf0Var2.g(X12, ktaVar.n);
            }
        } else {
            TLRPC.Chat M02 = lj7.s1(i7).M0(Long.valueOf(-ij6Var.a));
            if (M02 != null) {
                ktaVar.n.p(M02);
                vvaVar.l(M02.title, false);
                mf0Var2.g(M02, ktaVar.n);
            }
        }
        jq5 a = ij6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = ij6Var.b.edit_date;
        String D3 = hi6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = ktaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + hi6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            yxb yxbVar = this.T;
            if (i == 1) {
                view = new zda(yxbVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        zda zdaVar = new zda(yxbVar, context, true, false);
                        zdaVar.setDialogId(j);
                        view = zdaVar;
                        break;
                    case 7:
                        zda zdaVar2 = new zda(yxbVar, context, true, true);
                        zdaVar2.setDialogId(j);
                        view = zdaVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new kta((b == 4 || b == 5 || b == 3) ? 16 : 54, yxbVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        ck6 ck6Var = new ck6(context, yxbVar);
                        ck6Var.setOnButtonClick(new qg5(this, (byte) 23));
                        view2 = ck6Var;
                        view = view2;
                        break;
                    case 10:
                        View zlaVar = new zla(context, (ps9) null);
                        new lp2(new ColorDrawable(cyb.u0(cyb.U6, yxbVar)), cyb.W0(context, R.drawable.greydivider_bottom, cyb.V6)).x = true;
                        view = zlaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        rj6 rj6Var = new rj6(context, yxbVar);
                        rj6Var.setAllowTextAnimation(true);
                        view = rj6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new vl5(context, yxbVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new qg9(-1, this.E));
            view = frameLayout;
        }
        return new nf9(view);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            this.F = (zda) eh9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
