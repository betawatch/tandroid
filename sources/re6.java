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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class re6 extends hi0 {
    public int H;
    public i4a I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public n57 R;
    public zkb S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final ave W;
    public boolean X;
    public gfc Y;
    public gfc Z;
    public boolean a0;
    public final boolean b0;
    public je6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public re6(Context context, int i, long j, boolean z, ave aveVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = yhf.w0;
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
        this.W = aveVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        if (i == 6) {
            if (df6.f(this.x).h(this.P) == null && this.J == null) {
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
            df6.d(location, this.e ? 1 : 0, this);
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
                df6.d(location, this.d ? 2 : 0, this);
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
        df6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M == null) {
                return null;
            }
            gfc gfcVar = new gfc();
            gfcVar.address = this.M;
            fwb fwbVar = new fwb();
            gfcVar.geo = fwbVar;
            Location location = this.K;
            if (location != null) {
                fwbVar.lat = location.getLatitude();
                gfcVar.geo._long = this.K.getLongitude();
                return gfcVar;
            }
            Location location2 = this.J;
            if (location2 != null) {
                fwbVar.lat = location2.getLatitude();
                gfcVar.geo._long = this.J.getLongitude();
            }
            return gfcVar;
        }
        n57 n57Var = this.R;
        if (n57Var != null) {
            if (i == 1) {
                return n57Var;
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
        cf6 h = df6.f(this.x).h(this.P);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.T.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, gfc gfcVar, gfc gfcVar2, Location location) {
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
        this.Y = gfcVar;
        this.Z = gfcVar2;
        if (z != (gfcVar2 == null)) {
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
            o(2, this.T.size(), new Object());
            return;
        }
        if (this.O != 2) {
            Q();
        } else {
            if (this.T.isEmpty()) {
                return;
            }
            o(2, this.T.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.T = new ArrayList(arrayList);
        long e = yhf.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((le6) this.T.get(i)).a == e || ((le6) this.T.get(i)).b.out) {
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
            l89 l89Var = (l89) frameLayout.getLayoutParams();
            if (l89Var == null) {
                l89Var = new l89(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) l89Var).height = this.H;
            }
            this.g0.setLayoutParams(l89Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(i4a i4aVar) {
        String str;
        if (i4aVar != null) {
            byte b = this.O;
            if (b == 8) {
                i4aVar.b(md6.M0(2131745034, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? md6.M0(2131748415, null) : md6.M0(2131743228, null));
                i4aVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    i4aVar.b(md6.M0(2131745134, null), md6.a0(null, null, 2131754688, md6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    i4aVar.setHasLocation(true);
                    return;
                } else {
                    i4aVar.b(md6.M0(2131745134, null), this.e0 ? "" : md6.M0(2131748415, null));
                    i4aVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = md6.M0(2131748415, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = md6.M0(2131748415, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                i4aVar.b(md6.M0(2131753890, null), str);
            } else if (b == 4) {
                i4aVar.b(md6.M0(2131752135, null), str);
            } else {
                i4aVar.b(md6.M0(2131745113, null), str);
            }
            i4aVar.setHasLocation(true);
        }
    }

    @Override // d89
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
                cf6 h = df6.f(this.x).h(this.P);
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

    @Override // d89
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
            cf6 h = (b == 2 || b == 1) ? df6.f(this.x).h(this.P) : null;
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

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            l89 l89Var = (l89) view.getLayoutParams();
            if (l89Var == null) {
                l89Var = new l89(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) l89Var).height = this.H;
            }
            view.setLayoutParams(l89Var);
            return;
        }
        if (i2 == 1) {
            i4a i4aVar = (i4a) view;
            i4a i4aVar2 = this.I;
            if (i4aVar2 == null || !i4aVar2.isAttachedToWindow()) {
                this.I = i4aVar;
            }
            R(i4aVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((bh5) view).setText(md6.M0(2131748473, null));
            return;
        }
        if (i2 == 6) {
            i4a i4aVar3 = (i4a) view;
            i4aVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            i4aVar3.y = i4 < b() && d(i4) == 7;
            i4aVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((i4a) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                te6 te6Var = (te6) view;
                if (this.f0) {
                    te6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    te6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    te6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        sha shaVar = (sha) view;
        if (this.O == 6) {
            shaVar.b(this.R, this.J, this.e0);
            return;
        }
        zkb zkbVar = this.S;
        long j = this.P;
        if (zkbVar != null) {
            TextView textView = shaVar.f;
            Location location = shaVar.y;
            vf0 vf0Var = shaVar.c;
            shaVar.I = yhf.w0;
            String str = zkbVar.address;
            shaVar.n = null;
            boolean D = pth.D(j);
            int i5 = shaVar.I;
            String str2 = "";
            if (D) {
                w8d b2 = rd7.w1(i5).b2(Long.valueOf(j));
                if (b2 != null) {
                    shaVar.n = new md0(0, b2);
                    str2 = hif.r(b2);
                    vf0Var.h(b2, shaVar.n);
                }
            } else {
                jlb O0 = rd7.w1(i5).O0(Long.valueOf(-j));
                if (O0 != null) {
                    md0 md0Var = new md0(O0);
                    shaVar.n = md0Var;
                    str2 = O0.title;
                    vf0Var.h(O0, md0Var);
                }
            }
            shaVar.d.l(str2, false);
            location.setLatitude(zkbVar.geo_point.lat);
            location.setLongitude(zkbVar.geo_point._long);
            shaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        n57 n57Var = this.R;
        if (n57Var != null) {
            if (i == 1) {
                shaVar.b(n57Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        cf6 h = df6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        le6 le6Var = (le6) this.T.get(i6);
        Location location2 = this.J;
        vf0 vf0Var2 = shaVar.c;
        nka nkaVar = shaVar.d;
        Location location3 = shaVar.y;
        shaVar.x = le6Var;
        boolean D2 = pth.D(le6Var.a);
        int i7 = shaVar.I;
        if (D2) {
            w8d b22 = rd7.w1(i7).b2(Long.valueOf(le6Var.a));
            if (b22 != null) {
                shaVar.n.p(b22);
                nkaVar.l(wu2.m(0, b22.first_name, b22.last_name), false);
                vf0Var2.h(b22, shaVar.n);
            }
        } else {
            jlb O02 = rd7.w1(i7).O0(Long.valueOf(-le6Var.a));
            if (O02 != null) {
                shaVar.n.o(O02);
                nkaVar.l(O02.title, false);
                vf0Var2.h(O02, shaVar.n);
            }
        }
        ll5 a = le6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = le6Var.b.edit_date;
        String D3 = md6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = shaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + md6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            ave aveVar = this.W;
            if (i == 1) {
                view = new i4a(aveVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        i4a i4aVar = new i4a(aveVar, context, true, false);
                        i4aVar.setDialogId(j);
                        view = i4aVar;
                        break;
                    case 7:
                        i4a i4aVar2 = new i4a(aveVar, context, true, true);
                        i4aVar2.setDialogId(j);
                        view = i4aVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new sha((b == 4 || b == 5 || b == 3) ? 16 : 54, aveVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        ef6 ef6Var = new ef6(context, aveVar);
                        ef6Var.setOnButtonClick(new gz4(this, (byte) 26));
                        view2 = ef6Var;
                        view = view2;
                        break;
                    case 10:
                        View ubaVar = new uba(context, (s98) null);
                        new mm2(new ColorDrawable(eve.u0(eve.U6, aveVar)), eve.Y0(context, R.drawable.greydivider_bottom, eve.V6)).x = true;
                        view = ubaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        te6 te6Var = new te6(context, aveVar);
                        te6Var.setAllowTextAnimation(true);
                        view = te6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new bh5(context, aveVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new l89(-1, this.H));
            view = frameLayout;
        }
        return new k79(view);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        if (z89Var.f == 1) {
            this.I = (i4a) z89Var.a;
            Q();
        }
    }

    public void J() {
    }
}
