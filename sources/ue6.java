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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ue6 extends ph0 {
    public int E;
    public t7a F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public s67 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final wqb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public me6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public ue6(Context context, int i, long j, boolean z, wqb wqbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = aec.t0;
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
        this.T = wqbVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 6) {
            if (hf6.f(this.x).h(this.M) == null && this.G == null) {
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
            hf6.d(location, this.e ? 1 : 0, this);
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
                hf6.d(location, this.d ? 2 : 0, this);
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
        hf6.d(location, 0, this);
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
        s67 s67Var = this.O;
        if (s67Var != null) {
            if (i == 1) {
                return s67Var;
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
        gf6 h = hf6.f(this.x).h(this.M);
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
            l(1, 2);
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
        long e = aec.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((oe6) this.Q.get(i)).a == e || ((oe6) this.Q.get(i)).b.out) {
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
            ja9 ja9Var = (ja9) frameLayout.getLayoutParams();
            if (ja9Var == null) {
                ja9Var = new ja9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) ja9Var).height = this.E;
            }
            this.d0.setLayoutParams(ja9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(t7a t7aVar) {
        String str;
        if (t7aVar != null) {
            byte b = this.L;
            if (b == 8) {
                t7aVar.b(nd6.M0(2131745207, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? nd6.M0(2131748501, null) : nd6.M0(2131743500, null));
                t7aVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    t7aVar.b(nd6.M0(2131745307, null), nd6.a0(null, null, 2131754688, nd6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    t7aVar.setHasLocation(true);
                    return;
                } else {
                    t7aVar.b(nd6.M0(2131745307, null), this.b0 ? "" : nd6.M0(2131748501, null));
                    t7aVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = nd6.M0(2131748501, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = nd6.M0(2131748501, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                t7aVar.b(nd6.M0(2131753898, null), str);
            } else if (b == 4) {
                t7aVar.b(nd6.M0(2131752144, null), str);
            } else {
                t7aVar.b(nd6.M0(2131745286, null), str);
            }
            t7aVar.setHasLocation(true);
        }
    }

    @Override // aa9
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
                gf6 h = hf6.f(this.x).h(this.M);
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

    @Override // aa9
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
            gf6 h = (b == 2 || b == 1) ? hf6.f(this.x).h(this.M) : null;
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

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            ja9 ja9Var = (ja9) view.getLayoutParams();
            if (ja9Var == null) {
                ja9Var = new ja9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) ja9Var).height = this.E;
            }
            view.setLayoutParams(ja9Var);
            return;
        }
        if (i2 == 1) {
            t7a t7aVar = (t7a) view;
            t7a t7aVar2 = this.F;
            if (t7aVar2 == null || !t7aVar2.isAttachedToWindow()) {
                this.F = t7aVar;
            }
            R(t7aVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((fh5) view).setText(nd6.M0(2131748559, null));
            return;
        }
        if (i2 == 6) {
            t7a t7aVar3 = (t7a) view;
            t7aVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            t7aVar3.y = i4 < b() && d(i4) == 7;
            t7aVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((t7a) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                xe6 xe6Var = (xe6) view;
                if (this.c0) {
                    xe6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    xe6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    xe6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        vma vmaVar = (vma) view;
        if (this.L == 6) {
            vmaVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = vmaVar.f;
            Location location = vmaVar.y;
            df0 df0Var = vmaVar.c;
            vmaVar.F = aec.t0;
            String str = tL_channelLocation.address;
            vmaVar.n = null;
            boolean D = fh3.D(j);
            int i5 = vmaVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(j));
                if (Y1 != null) {
                    vmaVar.n = new rc0(0, Y1);
                    str2 = nec.r(Y1);
                    df0Var.g(Y1, vmaVar.n);
                }
            } else {
                TLRPC.Chat N0 = ye7.t1(i5).N0(Long.valueOf(-j));
                if (N0 != null) {
                    rc0 rc0Var = new rc0(N0);
                    vmaVar.n = rc0Var;
                    str2 = N0.title;
                    df0Var.g(N0, rc0Var);
                }
            }
            vmaVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            vmaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        s67 s67Var = this.O;
        if (s67Var != null) {
            if (i == 1) {
                vmaVar.b(s67Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        gf6 h = hf6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        oe6 oe6Var = (oe6) this.Q.get(i6);
        Location location2 = this.G;
        df0 df0Var2 = vmaVar.c;
        yoa yoaVar = vmaVar.d;
        Location location3 = vmaVar.y;
        vmaVar.x = oe6Var;
        boolean D2 = fh3.D(oe6Var.a);
        int i7 = vmaVar.F;
        if (D2) {
            TLRPC.User Y12 = ye7.t1(i7).Y1(Long.valueOf(oe6Var.a));
            if (Y12 != null) {
                vmaVar.n.q(Y12);
                yoaVar.l(rw2.m(0, Y12.first_name, Y12.last_name), false);
                df0Var2.g(Y12, vmaVar.n);
            }
        } else {
            TLRPC.Chat N02 = ye7.t1(i7).N0(Long.valueOf(-oe6Var.a));
            if (N02 != null) {
                vmaVar.n.p(N02);
                yoaVar.l(N02.title, false);
                df0Var2.g(N02, vmaVar.n);
            }
        }
        ul5 a = oe6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = oe6Var.b.edit_date;
        String D3 = nd6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = vmaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + nd6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            wqb wqbVar = this.T;
            if (i == 1) {
                view = new t7a(wqbVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        t7a t7aVar = new t7a(wqbVar, context, true, false);
                        t7aVar.setDialogId(j);
                        view = t7aVar;
                        break;
                    case 7:
                        t7a t7aVar2 = new t7a(wqbVar, context, true, true);
                        t7aVar2.setDialogId(j);
                        view = t7aVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new vma((b == 4 || b == 5 || b == 3) ? 16 : 54, wqbVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        if6 if6Var = new if6(context, wqbVar);
                        if6Var.setOnButtonClick(new fc5(this, (byte) 21));
                        view2 = if6Var;
                        view = view2;
                        break;
                    case 10:
                        View kfaVar = new kfa(context, (mk9) null);
                        new go2(new ColorDrawable(brb.v0(brb.a7, wqbVar)), brb.W0(context, R.drawable.greydivider_bottom, brb.b7)).x = true;
                        view = kfaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        xe6 xe6Var = new xe6(context, wqbVar);
                        xe6Var.setAllowTextAnimation(true);
                        view = xe6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new fh5(context, wqbVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new ja9(-1, this.E));
            view = frameLayout;
        }
        return new e99(view);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            this.F = (t7a) xa9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
