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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class mh6 extends rh0 {
    public int E;
    public fca F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public k97 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final nvb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public eh6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public mh6(Context context, int i, long j, boolean z, nvb nvbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = uic.t0;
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
        this.T = nvbVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 6) {
            if (zh6.f(this.x).h(this.M) == null && this.G == null) {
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
            zh6.d(location, this.e ? 1 : 0, this);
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
                zh6.d(location, this.d ? 2 : 0, this);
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
        zh6.d(location, 0, this);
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
        k97 k97Var = this.O;
        if (k97Var != null) {
            if (i == 1) {
                return k97Var;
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
        yh6 h = zh6.f(this.x).h(this.M);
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
            r(2);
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
        long e = uic.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((gh6) this.Q.get(i)).a == e || ((gh6) this.Q.get(i)).b.out) {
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
            qe9 qe9Var = (qe9) frameLayout.getLayoutParams();
            if (qe9Var == null) {
                qe9Var = new qe9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) qe9Var).height = this.E;
            }
            this.d0.setLayoutParams(qe9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(fca fcaVar) {
        String str;
        if (fcaVar != null) {
            byte b = this.L;
            if (b == 8) {
                fcaVar.b(fg6.M0(2131745184, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? fg6.M0(2131748523, null) : fg6.M0(2131743474, null));
                fcaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    fcaVar.b(fg6.M0(2131745284, null), fg6.a0(null, null, 2131754688, fg6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    fcaVar.setHasLocation(true);
                    return;
                } else {
                    fcaVar.b(fg6.M0(2131745284, null), this.b0 ? "" : fg6.M0(2131748523, null));
                    fcaVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = fg6.M0(2131748523, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = fg6.M0(2131748523, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                fcaVar.b(fg6.M0(2131753922, null), str);
            } else if (b == 4) {
                fcaVar.b(fg6.M0(2131752169, null), str);
            } else {
                fcaVar.b(fg6.M0(2131745263, null), str);
            }
            fcaVar.setHasLocation(true);
        }
    }

    @Override // ie9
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
                yh6 h = zh6.f(this.x).h(this.M);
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

    @Override // ie9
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
            yh6 h = (b == 2 || b == 1) ? zh6.f(this.x).h(this.M) : null;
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

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            qe9 qe9Var = (qe9) view.getLayoutParams();
            if (qe9Var == null) {
                qe9Var = new qe9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) qe9Var).height = this.E;
            }
            view.setLayoutParams(qe9Var);
            return;
        }
        if (i2 == 1) {
            fca fcaVar = (fca) view;
            fca fcaVar2 = this.F;
            if (fcaVar2 == null || !fcaVar2.isAttachedToWindow()) {
                this.F = fcaVar;
            }
            R(fcaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((vj5) view).setText(fg6.M0(2131748581, null));
            return;
        }
        if (i2 == 6) {
            fca fcaVar3 = (fca) view;
            fcaVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            fcaVar3.y = i4 < b() && d(i4) == 7;
            fcaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((fca) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                ph6 ph6Var = (ph6) view;
                if (this.c0) {
                    ph6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    ph6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    ph6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        kra kraVar = (kra) view;
        if (this.L == 6) {
            kraVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = kraVar.f;
            Location location = kraVar.y;
            gf0 gf0Var = kraVar.c;
            kraVar.F = uic.t0;
            String str = tL_channelLocation.address;
            kraVar.n = null;
            boolean D = ai3.D(j);
            int i5 = kraVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(j));
                if (X1 != null) {
                    kraVar.n = new uc0(0, X1);
                    str2 = ijc.r(X1);
                    gf0Var.g(X1, kraVar.n);
                }
            } else {
                TLRPC.Chat M0 = qh7.s1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    uc0 uc0Var = new uc0(M0);
                    kraVar.n = uc0Var;
                    str2 = M0.title;
                    gf0Var.g(M0, uc0Var);
                }
            }
            kraVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            kraVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        k97 k97Var = this.O;
        if (k97Var != null) {
            if (i == 1) {
                kraVar.b(k97Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        yh6 h = zh6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        gh6 gh6Var = (gh6) this.Q.get(i6);
        Location location2 = this.G;
        gf0 gf0Var2 = kraVar.c;
        tta ttaVar = kraVar.d;
        Location location3 = kraVar.y;
        kraVar.x = gh6Var;
        boolean D2 = ai3.D(gh6Var.a);
        int i7 = kraVar.F;
        if (D2) {
            TLRPC.User X12 = qh7.s1(i7).X1(Long.valueOf(gh6Var.a));
            if (X12 != null) {
                kraVar.n.q(X12);
                ttaVar.l(nx2.m(0, X12.first_name, X12.last_name), false);
                gf0Var2.g(X12, kraVar.n);
            }
        } else {
            TLRPC.Chat M02 = qh7.s1(i7).M0(Long.valueOf(-gh6Var.a));
            if (M02 != null) {
                kraVar.n.p(M02);
                ttaVar.l(M02.title, false);
                gf0Var2.g(M02, kraVar.n);
            }
        }
        jo5 a = gh6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = gh6Var.b.edit_date;
        String D3 = fg6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = kraVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + fg6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            nvb nvbVar = this.T;
            if (i == 1) {
                view = new fca(nvbVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        fca fcaVar = new fca(nvbVar, context, true, false);
                        fcaVar.setDialogId(j);
                        view = fcaVar;
                        break;
                    case 7:
                        fca fcaVar2 = new fca(nvbVar, context, true, true);
                        fcaVar2.setDialogId(j);
                        view = fcaVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new kra((b == 4 || b == 5 || b == 3) ? 16 : 54, nvbVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        ai6 ai6Var = new ai6(context, nvbVar);
                        ai6Var.setOnButtonClick(new bf5(this, (byte) 20));
                        view2 = ai6Var;
                        view = view2;
                        break;
                    case 10:
                        View xjaVar = new xja(context, (to9) null);
                        new uo2(new ColorDrawable(svb.w0(svb.a7, nvbVar)), svb.X0(context, R.drawable.greydivider_bottom, svb.b7)).x = true;
                        view = xjaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        ph6 ph6Var = new ph6(context, nvbVar);
                        ph6Var.setAllowTextAnimation(true);
                        view = ph6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new vj5(context, nvbVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new qe9(-1, this.E));
            view = frameLayout;
        }
        return new md9(view);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        if (ef9Var.f == 1) {
            this.F = (fca) ef9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
