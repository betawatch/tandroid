// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class li4 implements lb9, xjc, znc, rm5, ym5, j70, y94, m19, o18, e40, ai4, d22, cd9, ml0, khb {
    public final /* synthetic */ byte a;
    public Object b;

    public li4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = or5.p();
                break;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new pt4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    @Override // e40
    public final void A() {
        c84 c84Var = ((pp6) this.b).Y;
        if (c84Var != null) {
            c84Var.a.j0 = true;
        }
    }

    @Override // e40
    public final void A0(long j, int i, long j2) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new v30((Object) ni2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // znc
    public final boolean B(int i) {
        return false;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // khb
    public final void C(long j, int i, ga8 ga8Var) {
        ev8 ev8Var = (ev8) this.b;
        int i2 = ProfileStoriesView.t0;
        ev8Var.f(true, false);
        ga8Var.run();
    }

    @Override // y94
    public final void D(float f, int i) {
        ((fa6) this.b).h(f);
    }

    @Override // j70
    public final void E(int i, int i2) {
        xf5 xf5Var = (xf5) this.b;
        xf5Var.X = i;
        gl.W3(xf5Var.b);
    }

    @Override // o18
    public final void F(float f) {
        switch (this.a) {
            case 14:
                tg8 tg8Var = (tg8) this.b;
                kb8.e(tg8Var.a).k("-1", f);
                tg8Var.e.setBrushSize(f);
                break;
            default:
                zfb zfbVar = (zfb) this.b;
                kb8.e(zfbVar.v1).k(String.valueOf(h11.a.indexOf(zfbVar.E0.getCurrentBrush())), f);
                llb llbVar = zfbVar.q1;
                llbVar.c = f;
                zfbVar.D0(llbVar, null, false);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup H(Activity activity, int i) {
        boolean z;
        String str;
        zb8 zb8Var;
        fl flVar;
        int i2;
        String str2;
        bc8 bc8Var = (bc8) this.b;
        ArrayList arrayList = bc8Var.B1;
        ArrayList arrayList2 = bc8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            zb8 zb8Var2 = new zb8(activity);
            TextView textView = new TextView(activity);
            zb8Var2.a = textView;
            int i3 = etb.G6;
            int i4 = bc8.E1;
            atb atbVar = bc8Var.H0;
            boolean z3 = bc8Var.z1;
            cub.X(textView, i3, atbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((ue6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = ue6.a0;
            zb8Var2.addView(textView, vxe.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            zb8Var2.b = textView2;
            cub.X(textView2, etb.z6, bc8Var.H0);
            zo8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(ue6.a0 ? 5 : 3);
            boolean z5 = ue6.a0;
            zb8Var2.addView(textView2, vxe.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            zb8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            cub.s(imageView, etb.m6, bc8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = ue6.a0;
            zb8Var2.addView(imageView, vxe.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            zb8Var = zb8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                zb8Var2.d = r8;
                int i5 = etb.M6;
                int i6 = etb.N6;
                int i7 = etb.d6;
                r8.d(i5, i6, i7, i7);
                zb8Var2.addView(r8, vxe.d(37, 40.0f, (ue6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                zb8Var = zb8Var2;
            }
        } else {
            ?? ac8Var = new ac8(activity);
            ac8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = bc8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((fl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = ue6.d0(bc8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.s(gl.M(30.0f));
            bc0Var.q(tL_userContact_old2);
            ne0 ne0Var = new ne0(activity);
            ne0Var.setRoundRadius(gl.M(40.0f));
            ne0Var.g(tL_userContact_old2, bc0Var);
            ac8Var.addView(ne0Var, vxe.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            zo8.v(textView3, 1, 17.0f);
            cub.X(textView3, etb.j5, bc8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(pw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            ac8Var.addView(textView3, vxe.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            zb8Var = ac8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                cub.X(textView4, etb.r5, bc8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                ac8Var.addView(textView4, vxe.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                zb8Var = ac8Var;
            }
        }
        if (z2) {
            zb8 zb8Var3 = zb8Var;
            int i8 = bc8Var.v1;
            char c = 2;
            if (i < i8 || i >= bc8Var.w1) {
                flVar = (fl) arrayList.get(i - bc8Var.x1);
                int i9 = flVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(flVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                flVar = (fl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != bc8Var.u1 - 1;
            zb8Var3.a.setText(flVar.c(true));
            TextView textView5 = zb8Var3.b;
            int i10 = flVar.c;
            if (i10 == 4) {
                str2 = ue6.M0(2131751744, null);
            } else if (i10 == 3) {
                str2 = ue6.M0(2131751738, null);
            } else if (i10 == 5) {
                str2 = ue6.M0(2131751760, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(flVar.a(true)) ? ue6.M0(2131751749, null) : ue6.M0(2131751748, null);
            } else {
                int indexOf = flVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = flVar.b.substring(0, indexOf);
                    if (flVar.c != 20) {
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
                                substring = ue6.M0(2131747008, null);
                                break;
                            case 2:
                                substring = ue6.M0(2131747010, null);
                                break;
                            case 3:
                                substring = ue6.M0(2131747009, null);
                                break;
                            case 4:
                                substring = ue6.M0(2131746998, null);
                                break;
                            case 5:
                                substring = ue6.M0(2131746999, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = zb8Var3.d;
            if (r2 != null) {
                r2.c(flVar.d, false);
            }
            zb8Var3.c.setImageResource(i2);
            zb8Var3.e = z7;
            zb8Var3.setWillNotDraw(!z7);
        }
        return zb8Var;
    }

    public final void I() {
        ((hr4) this.b).d.R();
    }

    @Override // e40
    public final void J(pi5 pi5Var) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, pi5Var, (byte) 1));
        }
    }

    @Override // ml0
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return etb.p1(profileActivity.f2(), zl0Var.a(zl0Var.e));
    }

    public final void N(zc9 zc9Var, e59 e59Var, e59 e59Var2) {
        int i;
        int i2;
        boolean z;
        zc9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(zc9Var);
        recyclerView.h(zc9Var);
        zc9Var.q(false);
        cra craVar = (cra) recyclerView.d0;
        craVar.getClass();
        int i4 = e59Var.b;
        int i5 = e59Var.c;
        View view = zc9Var.a;
        if (e59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = e59Var2.b;
            i = e59Var2.c;
            i2 = i6;
        }
        if (zc9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = zc9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            zc9Var.i = (zc9Var.h - i8) + (i8 * 1000);
            craVar.s(zc9Var, e59Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = craVar.r(zc9Var, e59Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final byte P() {
        int read = ((u51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int Q() {
        return ((P() & 255) << 24) | ((P() & 255) << 16) | ((P() & 255) << 8) | (P() & 255);
    }

    public final int R() {
        return ((P() & Byte.MAX_VALUE) << 21) | ((P() & Byte.MAX_VALUE) << 14) | ((P() & Byte.MAX_VALUE) << 7) | (P() & Byte.MAX_VALUE);
    }

    public final void S(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((u51) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    public final void T(zc9 zc9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        kc9 kc9Var = recyclerView.y;
        View view = zc9Var.a;
        qi2 qi2Var = recyclerView.b;
        u07 u07Var = kc9Var.a;
        bc9 bc9Var = (bc9) u07Var.b;
        int indexOfChild = ((RecyclerView) bc9Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((bi2) u07Var.c).y(indexOfChild)) {
                u07Var.C0(view);
            }
            bc9Var.G(indexOfChild);
        }
        qi2Var.h(view);
    }

    @Override // ml0
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return yn2.f(profileActivity.f2(), 553648127, zl0Var.a(zl0Var.c));
    }

    @Override // e40
    public final void W() {
        ((pp6) this.b).u();
    }

    @Override // znc
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // znc
    public final boolean b() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return !((hq7) this.b).M;
        }
    }

    @Override // d22
    public final void b0() {
        gl.u1(((l58) this.b).fragmentView.findFocus());
    }

    @Override // znc
    public final void c(int i, boolean z) {
        m05 m05Var = (m05) this.b;
        if (m05Var.h2 == i) {
            return;
        }
        m05Var.h2 = i;
        m05Var.Z1.g();
        m05Var.P1.O(true);
    }

    @Override // j70
    public final void dismiss() {
        ((xf5) this.b).x.d(true);
    }

    @Override // ai4
    public final void e() {
        ((hq7) this.b).u();
    }

    @Override // e40
    public final void e0(Exception exc) {
        bld.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 1));
        }
    }

    @Override // e40
    public final void f(int i) {
        ll6 ll6Var;
        pp6 pp6Var = (pp6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ll6Var = pp6Var.d1) != null) {
            ll6Var.d(i);
        }
        ni2 ni2Var = pp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new yd((Object) ni2Var, i, (byte) 4));
        }
    }

    @Override // lb9
    public final void g() {
        ((zi4) this.b).j0.finish();
    }

    @Override // ml0
    public final int g0() {
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return 0.0f;
    }

    @Override // o18
    public final float get() {
        switch (this.a) {
            case 14:
                tg8 tg8Var = (tg8) this.b;
                h11 currentBrush = tg8Var.e.getCurrentBrush();
                int i = tg8Var.a;
                return currentBrush == null ? kb8.e(i).i : kb8.e(i).f("-1", currentBrush.c());
            default:
                zfb zfbVar = (zfb) this.b;
                h11 currentBrush2 = zfbVar.E0.getCurrentBrush();
                int i2 = zfbVar.v1;
                return currentBrush2 == null ? kb8.e(i2).i : kb8.e(i2).f(String.valueOf(h11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override // lb9
    public final boolean h(float f, float f2, int i, View view) {
        zi4 zi4Var = (zi4) this.b;
        if (view instanceof yja) {
            zi4Var.f(((yja) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof bka) {
            zi4Var.f(((bka) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof uja) {
            zi4Var.f(((uja) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof zx2) {
            zi4Var.f(((zx2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof tg3) {
            if (!zi4Var.p0.j0()) {
                tg3 tg3Var = (tg3) view;
                if (tg3Var.Z(f)) {
                    zi4Var.j0.C(tg3Var);
                    return true;
                }
            }
            zi4Var.f(((tg3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // ml0
    public final int h1() {
        return 0;
    }

    @Override // e40
    public final void i(boolean z) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new cgc((byte) 3, ni2Var, z));
        }
    }

    @Override // e40
    public final void i0() {
        ((pp6) this.b).l1 = true;
    }

    @Override // xjc
    public final void invalidate() {
        ((wn4) this.b).o.invalidate();
    }

    @Override // ai4
    public final boolean k(di4 di4Var) {
        return false;
    }

    @Override // cd9
    public final void k0(View view, boolean z) {
        if (z == ((ud8) this.b).Y && (view instanceof nc8)) {
            nc8 nc8Var = (nc8) view;
            nc8Var.y.d(nc8Var);
        }
    }

    @Override // lb9
    public final void l(float f) {
        ((zi4) this.b).j0.k(f);
    }

    @Override // e40
    public final void m(long j) {
        pp6 pp6Var = (pp6) this.b;
        pp6Var.o1 = true;
        ni2 ni2Var = pp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new ht((Object) ni2Var, j, (byte) 2));
        }
    }

    @Override // khb
    public final boolean n(long j, int i, int i2, int i3, lhb lhbVar) {
        ImageReceiver imageReceiver;
        b09 b09Var;
        b09 b09Var2;
        lhbVar.b = null;
        lhbVar.c = null;
        ev8 ev8Var = (ev8) this.b;
        bv8 bv8Var = ev8Var.h;
        ArrayList arrayList = ev8Var.x;
        if (ev8Var.O < 0.2f) {
            lhbVar.b = bv8Var.getImageReceiver();
            lhbVar.c = null;
            lhbVar.a = bv8Var;
            lhbVar.h = 0.0f;
            lhbVar.i = gl.q.y;
            lhbVar.g = (View) ev8Var.getParent();
            lhbVar.d = ev8Var.E;
            lhbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                b09Var = null;
                b09Var2 = null;
                break;
            }
            b09 b09Var3 = (b09) arrayList.get(i4);
            if (b09Var3.e < 1.0f || b09Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                b09 d = ProfileStoriesView.d(i5 >= 0 ? (b09) arrayList.get(i5) : null, i6 >= 0 ? (b09) arrayList.get(i6) : null, b09Var3);
                imageReceiver = b09Var3.b;
                b09Var2 = d;
                b09Var = b09Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        lhbVar.c = imageReceiver;
        lhbVar.b = null;
        lhbVar.a = ev8Var;
        lhbVar.h = 0.0f;
        lhbVar.i = gl.q.y;
        lhbVar.g = (View) ev8Var.getParent();
        if (b09Var == null || b09Var2 == null) {
            lhbVar.f = null;
            return true;
        }
        lhbVar.f = new wg(this, new RectF(b09Var.m), b09Var, new RectF(b09Var2.m), b09Var2);
        return true;
    }

    @Override // ai4
    public final boolean o() {
        return false;
    }

    @Override // d22
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override // cd9
    public final void q(boolean z) {
        wn5 wn5Var;
        ud8 ud8Var = (ud8) this.b;
        ud8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            wn5Var = ((e) ud8Var).parentLayout;
            wn5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        ud8Var.L.i1(true);
    }

    @Override // ml0
    public final int r1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return etb.p1(profileActivity.f2(), zl0Var.a(zl0Var.b));
    }

    @Override // cd9
    public final boolean s0(int i) {
        ud8 ud8Var = (ud8) this.b;
        hr6 hr6Var = ud8Var.K;
        return ud8Var.b.containsKey(hr6Var != null ? Integer.valueOf(((rr6) hr6Var.e.get(i)).C) : ((vr6) ud8Var.f.get(i)).B);
    }

    @Override // e40
    public final void t(pi5 pi5Var) {
        ni2 ni2Var = ((pp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, pi5Var, (byte) 0));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                cib cibVar = cib.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ha) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // ai4
    public final int u(int i) {
        return 0;
    }

    @Override // ml0
    public final int u0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return yn2.f(profileActivity.f2(), 352321535, zl0Var.a(zl0Var.d));
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((fa6) this.b).h(f);
    }

    @Override // e40
    public final void v0() {
        c84 c84Var = ((pp6) this.b).Y;
        if (c84Var != null) {
            c84Var.a();
        }
    }

    @Override // cd9
    public final boolean w(int i) {
        return ((ud8) this.b).M.d(i) == 0;
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // e40
    public final void y() {
        ((pp6) this.b).n1 = true;
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }

    @Override // ai4
    public final void z(bi4 bi4Var, boolean z) {
        vr1 vr1Var = ((hq7) this.b).w;
        if (vr1Var != null) {
            vr1Var.E(bi4Var.a);
        }
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        l58 l58Var = (l58) this.b;
        if (l58Var.getParentActivity() == null || (j22Var = l58Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                j22Var.Y(i);
                l58Var.I1(i);
                return;
            }
            j22Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = l58Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = l58Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            rr6 rr6Var = (rr6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            nca ncaVar = new nca();
            String str = rr6Var.h;
            if (str != null) {
                ncaVar.c = str;
            } else {
                ncaVar.c = rr6Var.I;
            }
            arrayList.add(ncaVar);
            rr6Var.e();
        }
        l58Var.J1(arrayList);
    }

    @Override // j70
    public final void G() {
    }

    @Override // d22
    public final void L() {
    }

    @Override // znc
    public final void d() {
    }

    @Override // znc
    public final void d0() {
    }

    private final void K(float f) {
    }

    private final void M(float f) {
    }

    @Override // znc
    public final void O(ArrayList arrayList) {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // khb
    public final void j(boolean z) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // ai4
    public final void r(int i) {
    }

    public /* synthetic */ li4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ li4(byte b, boolean z) {
        this.a = b;
    }

    @Override // ai4
    public final void s(int i, int i2) {
    }

    @Override // n19
    public final Object get() {
        return new fe6((Context) ((eo3) this.b).b);
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
