// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.CallLog;
import android.provider.Settings;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ll6 extends qua implements ut7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final g99 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final d99 Q;
    public final d99 R;
    public final d99 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final d99 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final vl2 f;
    public boolean f0;
    public boolean g0;
    public final lj6 h;
    public String h0;
    public final byte i0;
    public int j0;
    public int k0;
    public boolean l0;
    public String m0;
    public final TextView n;
    public String n0;
    public String o0;
    public int p0;
    public String q0;
    public final TextView r;
    public Bundle r0;
    public final g99 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final yk6 u0;
    public final /* synthetic */ im6 v0;
    public final jl6 w;
    public final uj6 x;
    public final jl6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0490  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ll6(im6 im6Var, Context context, int i) {
        super(context);
        d99 d99Var;
        ViewGroup viewGroup;
        this.v0 = im6Var;
        this.a0 = new Object();
        this.b0 = 60000;
        this.c0 = 15000;
        this.h0 = "";
        byte b = 0;
        this.l0 = false;
        this.m0 = "*";
        this.n0 = "";
        this.u0 = new yk6(this, (byte) 2);
        this.i0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        gu2.s(textView2, 1, 18.0f);
        textView2.setGravity(fg6.a0 ? 5 : 3);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        textView2.setGravity(49);
        String M0 = im6Var.G != 1 ? null : fg6.M0(2131752562, null);
        if (i == 11) {
            textView2.setText(M0 == null ? fg6.M0(2131748155, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.M = imageView;
            ImageView imageView2 = new ImageView(context);
            this.N = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, n0f.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, n0f.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.K = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(ul.M(2.0f), 1.0f);
            textView3.setText(ul.U2(fg6.M0(2131748157, null)));
            addView(textView3, n0f.t(-1, -2, 49, 36, 16, 36, 0));
            il6 il6Var = new il6(this, context, b);
            this.f = il6Var;
            LinearLayout j = to9.j(context, 0);
            TextView textView4 = new TextView(context);
            this.J = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(ul.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, n0f.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(il6Var, n0f.o(-2, -1));
            addView(j, n0f.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.L = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(ul.M(2.0f), 1.0f);
            textView5.setText(ul.U2(fg6.M0(2131748156, null)));
            addView(textView5, n0f.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, n0f.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, n0f.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = ul.Q1() ? 0 : ul.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, n0f.e(-2, -2, 1));
                g99 g99Var = new g99(context);
                this.s = g99Var;
                d99 d99Var2 = new d99(R.raw.phone_flash_call, ul.M(64.0f), ul.M(64.0f), true, null);
                this.a = d99Var2;
                g99Var.setAnimation(d99Var2);
                frameLayout3.addView(g99Var, n0f.c(64.0f, 64));
                textView2.setText(M0 == null ? fg6.M0(2131742327, null) : M0);
                linearLayout.addView(textView2, n0f.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, n0f.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    il6 il6Var2 = new il6(this, context, b2);
                    this.f = il6Var2;
                    addView(il6Var2, n0f.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i == 3) {
                    this.f.setVisibility(8);
                }
                lj6 lj6Var = new lj6(im6Var, context);
                this.h = lj6Var;
                int i3 = svb.I6;
                qwb.G(lj6Var, i3, null);
                qwb.X(lj6Var, i3, im6Var.getResourceProvider());
                lj6Var.setTextSize(1, 14.0f);
                lj6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                lj6Var.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
                final byte b3 = 0;
                lj6Var.setOnClickListener(new View.OnClickListener(this) { // from class: fl6
                    public final /* synthetic */ ll6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b4 = b3;
                        ll6 ll6Var = this.b;
                        switch (b4) {
                            case 0:
                                ll6Var.c(true);
                                break;
                            case 1:
                                jl6 jl6Var = ll6Var.w;
                                if (ll6Var.b0 <= 0 || ll6Var.U == null) {
                                    ll6Var.l0 = true;
                                    jl6Var.invalidate();
                                    qwb.X(jl6Var, svb.I6, null);
                                    int i5 = ll6Var.j0;
                                    byte b5 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            ul.A3(false);
                                            yt7.e().n(ll6Var, yt7.l4);
                                            ll6Var.f0 = false;
                                            ll6Var.s();
                                            ll6Var.l0 = false;
                                            ll6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            jl6Var.setText(fg6.M0(2131752571, null));
                                        } else {
                                            jl6Var.setText(fg6.M0(2131745250, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", ll6Var.b);
                                        bundle.putString("ephone", ll6Var.e);
                                        bundle.putString("phoneFormated", ll6Var.d);
                                        bundle.putInt("prevType", ll6Var.i0);
                                        ll6Var.q();
                                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                        tL_auth_resendCode.phone_number = ll6Var.d;
                                        tL_auth_resendCode.phone_code_hash = ll6Var.c;
                                        i4 = ((e) ll6Var.v0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new cl6(ll6Var, bundle, b5), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    ll6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ll6Var.q0)));
                                    break;
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(lj6Var, n0f.t(-2, -2, 1, 0, 18, 0, 0));
                lj6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.E = frameLayout4;
                jl6 jl6Var = new jl6(this, context, (byte) 0);
                this.w = jl6Var;
                qwb.G(jl6Var, i3, null);
                jl6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                jl6Var.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
                jl6Var.setTextSize(1, 15.0f);
                jl6Var.setGravity(51);
                jl6Var.setOnClickListener(new View.OnClickListener(this) { // from class: fl6
                    public final /* synthetic */ ll6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b4 = b2;
                        ll6 ll6Var = this.b;
                        switch (b4) {
                            case 0:
                                ll6Var.c(true);
                                break;
                            case 1:
                                jl6 jl6Var2 = ll6Var.w;
                                if (ll6Var.b0 <= 0 || ll6Var.U == null) {
                                    ll6Var.l0 = true;
                                    jl6Var2.invalidate();
                                    qwb.X(jl6Var2, svb.I6, null);
                                    int i5 = ll6Var.j0;
                                    byte b5 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            ul.A3(false);
                                            yt7.e().n(ll6Var, yt7.l4);
                                            ll6Var.f0 = false;
                                            ll6Var.s();
                                            ll6Var.l0 = false;
                                            ll6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            jl6Var2.setText(fg6.M0(2131752571, null));
                                        } else {
                                            jl6Var2.setText(fg6.M0(2131745250, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", ll6Var.b);
                                        bundle.putString("ephone", ll6Var.e);
                                        bundle.putString("phoneFormated", ll6Var.d);
                                        bundle.putInt("prevType", ll6Var.i0);
                                        ll6Var.q();
                                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                        tL_auth_resendCode.phone_number = ll6Var.d;
                                        tL_auth_resendCode.phone_code_hash = ll6Var.c;
                                        i4 = ((e) ll6Var.v0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new cl6(ll6Var, bundle, b5), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    ll6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ll6Var.q0)));
                                    break;
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(jl6Var, n0f.e(-2, -2, 49));
                uj6 uj6Var = new uj6(context, b2);
                this.x = uj6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = lv3.e;
                    loadAnimation.setInterpolator(interpolator);
                    uj6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    uj6Var.setOutAnimation(loadAnimation2);
                    jl6 jl6Var2 = new jl6(this, context, (byte) 1);
                    this.y = jl6Var2;
                    jl6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
                    jl6Var2.setTextSize(1, 15.0f);
                    jl6Var2.setGravity(49);
                    jl6Var2.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
                    frameLayout4.addView(jl6Var2, n0f.e(-1, -2, 17));
                    uj6Var.addView(frameLayout4, n0f.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = n63.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    uj6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    uj6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.G = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    int M = ul.M(6.0f);
                    int i4 = svb.Li;
                    int x0 = svb.x0(null, i4, false);
                    int i5 = svb.Q9;
                    int x02 = svb.x0(null, i5, false);
                    kg0 i0 = svb.i0(M, M, M, M, x0, x02, x02);
                    mwb M2 = qwb.M(i4);
                    mwb M3 = qwb.M(i5);
                    linearLayout2.setBackground(i0);
                    qwb.j(linearLayout2, i0, M2, M3, null);
                    final byte b4 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: fl6
                        public final /* synthetic */ ll6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b42 = b4;
                            ll6 ll6Var = this.b;
                            switch (b42) {
                                case 0:
                                    ll6Var.c(true);
                                    break;
                                case 1:
                                    jl6 jl6Var22 = ll6Var.w;
                                    if (ll6Var.b0 <= 0 || ll6Var.U == null) {
                                        ll6Var.l0 = true;
                                        jl6Var22.invalidate();
                                        qwb.X(jl6Var22, svb.I6, null);
                                        int i52 = ll6Var.j0;
                                        byte b5 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                ul.A3(false);
                                                yt7.e().n(ll6Var, yt7.l4);
                                                ll6Var.f0 = false;
                                                ll6Var.s();
                                                ll6Var.l0 = false;
                                                ll6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                jl6Var22.setText(fg6.M0(2131752571, null));
                                            } else {
                                                jl6Var22.setText(fg6.M0(2131745250, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", ll6Var.b);
                                            bundle.putString("ephone", ll6Var.e);
                                            bundle.putString("phoneFormated", ll6Var.d);
                                            bundle.putInt("prevType", ll6Var.i0);
                                            ll6Var.q();
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ll6Var.d;
                                            tL_auth_resendCode.phone_code_hash = ll6Var.c;
                                            i42 = ((e) ll6Var.v0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new cl6(ll6Var, bundle, b5), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        ll6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ll6Var.q0)));
                                        break;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    uj6Var.addView(linearLayout2, n0f.c(52.0f, -1));
                    g99 g99Var2 = new g99(context);
                    this.H = g99Var2;
                    g99Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(g99Var2, n0f.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(fg6.M0(2131747480, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(ul.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.F = textView7;
                textView7.setText(fg6.M0(2131742361, null));
                textView7.setLineSpacing(ul.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
                uj6Var.addView(textView7, n0f.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(uj6Var, n0f.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, n0f.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(uj6Var, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                ou9.e(uj6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new hy5(this, context, (byte) 10));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, n0f.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                d99Var = new d99(R.raw.code_laptop, ul.M(f), ul.M(f), true, null);
                this.a = d99Var;
            } else {
                float f2 = 64;
                d99 d99Var3 = new d99(R.raw.sms_incoming_info, ul.M(f2), ul.M(f2), true, null);
                this.a = d99Var3;
                this.Q = new d99(R.raw.phone_stars_to_dots, ul.M(f2), ul.M(f2), true, null);
                this.R = new d99(R.raw.phone_dots, ul.M(f2), ul.M(f2), true, null);
                this.S = new d99(R.raw.phone_dots_to_stars, ul.M(f2), ul.M(f2), true, null);
                d99Var = d99Var3;
            }
            g99 g99Var3 = new g99(context);
            this.s = g99Var3;
            g99Var3.setAnimation(d99Var);
            if (i == 1 && !ul.O1()) {
                g99Var3.setTranslationY(-ul.M(24.0f));
            }
            frameLayout6.addView(g99Var3, n0f.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || ul.O1()) ? 0.0f : -ul.M(16.0f)));
            if (M0 == null) {
                M0 = fg6.M0(i == 1 ? 2131745245 : 2131745239, null);
            }
            textView2.setText(M0);
            addView(textView2, n0f.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, n0f.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i == 3) {
        }
        lj6 lj6Var2 = new lj6(im6Var, context);
        this.h = lj6Var2;
        int i32 = svb.I6;
        qwb.G(lj6Var2, i32, null);
        qwb.X(lj6Var2, i32, im6Var.getResourceProvider());
        lj6Var2.setTextSize(1, 14.0f);
        lj6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
        lj6Var2.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
        final byte b32 = 0;
        lj6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fl6
            public final /* synthetic */ ll6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b42 = b32;
                ll6 ll6Var = this.b;
                switch (b42) {
                    case 0:
                        ll6Var.c(true);
                        break;
                    case 1:
                        jl6 jl6Var22 = ll6Var.w;
                        if (ll6Var.b0 <= 0 || ll6Var.U == null) {
                            ll6Var.l0 = true;
                            jl6Var22.invalidate();
                            qwb.X(jl6Var22, svb.I6, null);
                            int i52 = ll6Var.j0;
                            byte b5 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    ul.A3(false);
                                    yt7.e().n(ll6Var, yt7.l4);
                                    ll6Var.f0 = false;
                                    ll6Var.s();
                                    ll6Var.l0 = false;
                                    ll6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    jl6Var22.setText(fg6.M0(2131752571, null));
                                } else {
                                    jl6Var22.setText(fg6.M0(2131745250, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", ll6Var.b);
                                bundle.putString("ephone", ll6Var.e);
                                bundle.putString("phoneFormated", ll6Var.d);
                                bundle.putInt("prevType", ll6Var.i0);
                                ll6Var.q();
                                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                tL_auth_resendCode.phone_number = ll6Var.d;
                                tL_auth_resendCode.phone_code_hash = ll6Var.c;
                                i42 = ((e) ll6Var.v0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new cl6(ll6Var, bundle, b5), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            ll6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ll6Var.q0)));
                            break;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(lj6Var2, n0f.t(-2, -2, 1, 0, 18, 0, 0));
        lj6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.E = frameLayout42;
        jl6 jl6Var3 = new jl6(this, context, (byte) 0);
        this.w = jl6Var3;
        qwb.G(jl6Var3, i32, null);
        jl6Var3.setLineSpacing(ul.M(2.0f), 1.0f);
        jl6Var3.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
        jl6Var3.setTextSize(1, 15.0f);
        jl6Var3.setGravity(51);
        jl6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: fl6
            public final /* synthetic */ ll6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b42 = b2;
                ll6 ll6Var = this.b;
                switch (b42) {
                    case 0:
                        ll6Var.c(true);
                        break;
                    case 1:
                        jl6 jl6Var22 = ll6Var.w;
                        if (ll6Var.b0 <= 0 || ll6Var.U == null) {
                            ll6Var.l0 = true;
                            jl6Var22.invalidate();
                            qwb.X(jl6Var22, svb.I6, null);
                            int i52 = ll6Var.j0;
                            byte b5 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    ul.A3(false);
                                    yt7.e().n(ll6Var, yt7.l4);
                                    ll6Var.f0 = false;
                                    ll6Var.s();
                                    ll6Var.l0 = false;
                                    ll6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    jl6Var22.setText(fg6.M0(2131752571, null));
                                } else {
                                    jl6Var22.setText(fg6.M0(2131745250, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", ll6Var.b);
                                bundle.putString("ephone", ll6Var.e);
                                bundle.putString("phoneFormated", ll6Var.d);
                                bundle.putInt("prevType", ll6Var.i0);
                                ll6Var.q();
                                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                tL_auth_resendCode.phone_number = ll6Var.d;
                                tL_auth_resendCode.phone_code_hash = ll6Var.c;
                                i42 = ((e) ll6Var.v0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new cl6(ll6Var, bundle, b5), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            ll6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ll6Var.q0)));
                            break;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(jl6Var3, n0f.e(-2, -2, 49));
        uj6 uj6Var2 = new uj6(context, b2);
        this.x = uj6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.F = textView72;
        textView72.setText(fg6.M0(2131742361, null));
        textView72.setLineSpacing(ul.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        uj6Var2.addView(textView72, n0f.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        ou9.e(uj6Var2);
        if (i == 15) {
        }
    }

    public static void p(d99 d99Var) {
        if (d99Var != null) {
            d99Var.M(svb.x0(null, svb.P9, false), "Bubble");
            int i = svb.G6;
            d99Var.M(svb.x0(null, i, false), "Phone");
            d99Var.M(svb.x0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        jl6 jl6Var = this.y;
        if (jl6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (jl6Var.getAlpha() != f) {
                jl6Var.animate().cancel();
                jl6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // qua
    public final boolean a() {
        return this.i0 != 3;
    }

    @Override // qua
    public final boolean b() {
        return true;
    }

    @Override // qua
    public final boolean c(boolean z) {
        int i;
        im6 im6Var = this.v0;
        byte b = 0;
        if (im6Var.G != 0) {
            im6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            im6Var.J1(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
            String M0 = fg6.M0(2131751221, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = ul.U2(fg6.a0("EditNumberInfo", null, 2131751220, this.b));
            alertDialog$Builder.j(fg6.M0(2131751999, null), null);
            alertDialog$Builder.g(fg6.M0(2131751293, null), new al6(this, b));
            im6Var.showDialog(wdVar);
            return false;
        }
        this.g0 = false;
        x(true);
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.d;
        tL_auth_cancelCode.phone_code_hash = this.c;
        i = ((e) im6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new sg2(b), 10);
        t();
        s();
        this.I = null;
        int i3 = yt7.l4;
        byte b2 = this.i0;
        if (b2 == 15) {
            yt7.e().n(this, i3);
        } else if (b2 == 2) {
            ul.A3(false);
            yt7.e().n(this, i3);
        } else if (b2 == 3) {
            ul.z3(false);
            yt7.e().n(this, yt7.m4);
        }
        this.f0 = false;
        return true;
    }

    @Override // qua
    public final void d() {
        this.g0 = false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                if (i == yt7.l4) {
                    vl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == yt7.m4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (ul.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            ul.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        fma.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // qua
    public final void f() {
        int i = yt7.l4;
        byte b = this.i0;
        if (b == 15) {
            yt7.e().n(this, i);
        } else if (b == 2) {
            ul.A3(false);
            yt7.e().n(this, i);
        } else if (b == 3) {
            ul.z3(false);
            yt7.e().n(this, yt7.m4);
        }
        this.f0 = false;
        t();
        s();
    }

    @Override // qua
    public final void g() {
        Bundle bundle;
        this.l0 = false;
        this.g0 = false;
        if (this.k0 == 0 || (bundle = this.I) == null) {
            return;
        }
        bundle.putInt("timeout", this.b0);
    }

    @Override // qua
    public String getHeaderName() {
        byte b = this.i0;
        return (b == 3 || b == 11) ? this.b : fg6.M0(2131742327, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qua
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        im6 im6Var = this.v0;
        int i4 = im6Var.a;
        boolean z = this.g0;
        if (i4 != 11) {
            if (z) {
                return;
            }
            if ((i4 < 1 || i4 > 4) && i4 != 15) {
                return;
            }
        } else if (z) {
            return;
        }
        vl2 vl2Var = this.f;
        if (str == null) {
            str = vl2Var.getCode();
        }
        byte b = 0;
        if (TextUtils.isEmpty(str)) {
            im6.E1(vl2Var, false);
            return;
        }
        int i5 = im6Var.a;
        if (i5 < 1 || i5 > 4 || !vl2Var.e) {
            this.g0 = true;
            int i6 = yt7.l4;
            byte b2 = this.i0;
            if (b2 == 15) {
                yt7.e().n(this, i6);
            } else if (b2 == 2) {
                ul.A3(false);
                yt7.e().n(this, i6);
            } else if (b2 == 3) {
                yt7.e().n(this, yt7.m4);
            }
            this.f0 = false;
            byte b3 = im6Var.G;
            if (b3 == 1) {
                this.d = im6Var.H;
                TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
                confirmphone.phone_code = str;
                confirmphone.phone_code_hash = this.c;
                t();
                vl2Var.e = true;
                jm2[] jm2VarArr = vl2Var.f;
                int length = jm2VarArr.length;
                while (b < length) {
                    jm2VarArr[b].C(0.0f);
                    b++;
                }
                i = ((e) im6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new vy3(this, confirmphone, (byte) 21), 2));
                return;
            }
            if (b3 == 2) {
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                vl2Var.e = true;
                for (jm2 jm2Var : vl2Var.f) {
                    jm2Var.C(0.0f);
                }
                i2 = ((e) im6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new v55(this, (byte) 8), 2));
                im6Var.K1(true, true);
                return;
            }
            TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
            tL_auth_signIn.phone_number = this.d;
            tL_auth_signIn.phone_code = str;
            tL_auth_signIn.phone_code_hash = this.c;
            tL_auth_signIn.flags |= 1;
            t();
            vl2Var.e = true;
            for (jm2 jm2Var2 : vl2Var.f) {
                jm2Var2.C(0.0f);
            }
            i3 = ((e) im6Var).currentAccount;
            z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new zk6(this, tL_auth_signIn, b), 10));
            im6Var.K1(true, true);
        }
    }

    @Override // qua
    public final void j() {
        byte b = 0;
        d99 d99Var = this.a;
        if (d99Var != null) {
            d99Var.I(0);
        }
        ul.f3(new yk6(this, b), im6.A0);
    }

    @Override // qua
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.i0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.I = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.o0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                vl2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.b0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.W = i2;
        }
    }

    @Override // qua
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.i0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.o0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.I != null) {
            bundle.putBundle(to9.k(b, "smsview_params_"), this.I);
        }
        int i = this.b0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.W;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x0512, code lost:
    
        if (r7 == 16) goto L218;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0325  */
    @Override // qua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        String U2;
        SpannableStringBuilder U22;
        byte b;
        byte b2;
        byte b3;
        String str;
        String string;
        int i;
        String str2;
        int i2 = yt7.l4;
        byte b4 = 1;
        byte b5 = 0;
        if (bundle == null) {
            if (this.r0 == null || this.s0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            jl6 jl6Var = this.y;
            if (jl6Var != null) {
                jl6Var.setVisibility(0);
                qwb.X(this.y, svb.I6, null);
                int i3 = this.j0;
                this.y.setText(ul.G2(fg6.M0(i3 == 17 ? 2131745722 : i3 == 16 ? 2131745720 : 2131745721, null), true, ul.M(1.0f), ul.M(1.0f)));
                return;
            }
            return;
        }
        this.f0 = true;
        byte b6 = this.i0;
        if (b6 == 15) {
            yt7.e().a(this, i2);
        } else if (b6 == 2) {
            ul.A3(true);
            yt7.e().a(this, i2);
        } else if (b6 == 3) {
            ul.z3(true);
            yt7.e().a(this, yt7.m4);
            if (z) {
                ul.e3(new hl6(b5));
            }
        }
        this.I = bundle;
        this.b = bundle.getString("phone");
        this.e = bundle.getString("ephone");
        this.d = bundle.getString("phoneFormated");
        this.c = bundle.getString("phoneHash");
        this.b0 = bundle.getInt("timeout");
        this.W = (int) (System.currentTimeMillis() / 1000);
        this.j0 = bundle.getInt("nextType");
        this.m0 = bundle.getString("pattern");
        this.n0 = bundle.getString("prefix");
        this.p0 = bundle.getInt("length");
        this.k0 = bundle.getInt("prevType", 0);
        if (this.p0 == 0) {
            this.p0 = 5;
        }
        this.q0 = bundle.getString("url");
        this.r0 = null;
        this.s0 = null;
        this.f.b(this.p0, this.i0);
        for (jm2 jm2Var : this.f.f) {
            jm2Var.setShowSoftInputOnFocusCompat(!a() || ul.C1());
            jm2Var.addTextChangedListener(new o5d(this, b4));
            jm2Var.setOnFocusChangeListener(new xt0(this, (byte) 12));
        }
        int i4 = this.k0;
        lj6 lj6Var = this.h;
        if (i4 == 17) {
            lj6Var.setVisibility(0);
            this.h.setText(ul.G2(fg6.M0(2131753739, null), true, ul.M(-1.0f), ul.M(1.0f)));
        } else if (i4 == 16) {
            lj6Var.setVisibility(0);
            this.h.setText(ul.G2(fg6.M0(2131753738, null), true, ul.M(-1.0f), ul.M(1.0f)));
        } else {
            lj6Var.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        String f = ud8.g().f(this.b);
        if (this.v0.G == 1) {
            U22 = new SpannableStringBuilder(ul.U2(fg6.a0("CancelAccountResetInfo2", null, 2131752561, ud8.g().f("+" + f))));
            int indexOf = TextUtils.indexOf((CharSequence) U22, '*');
            int lastIndexOf = TextUtils.lastIndexOf(U22, '*');
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                this.n.setMovementMethod(new ql(b5));
                U22.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                U22.replace(indexOf, indexOf + 1, (CharSequence) "");
                U22.setSpan(new cgc("tg://settings/change_number", (jub) null), indexOf, lastIndexOf - 1, 33);
            }
        } else {
            byte b7 = this.i0;
            if (b7 != 1) {
                U2 = b7 == 2 ? ul.U2(fg6.a0("SentSmsCode", null, 2131745240, fg6.a(f))) : b7 == 3 ? ul.U2(fg6.a0("SentCallCode", null, 2131745243, fg6.a(f))) : b7 == 4 ? ul.U2(fg6.a0("SentCallOnly", null, 2131745242, fg6.a(f))) : b7 == 15 ? ul.U2(fg6.a0("SentFragmentCode", null, 2131745241, fg6.a(f))) : "";
                this.n.setText(U2);
                b = this.i0;
                if (b != 15) {
                    if (b == 1) {
                        int i5 = this.j0;
                        if (i5 == 3 || i5 == 4 || i5 == 11) {
                            this.y.setText(fg6.M0(2131751402, null));
                        } else {
                            jl6 jl6Var2 = this.y;
                            if (i5 == 15) {
                                jl6Var2.setText(fg6.M0(2131751405, null));
                            } else if (i5 == 0) {
                                jl6Var2.setText(fg6.M0(2131751407, null));
                            } else {
                                jl6Var2.setText(fg6.M0(2131751401, null));
                            }
                        }
                    } else {
                        this.y.setText(fg6.M0(2131751407, null));
                    }
                }
                if (this.i0 == 3) {
                    this.v0.M1(this.f.f[0]);
                    this.f.f[0].requestFocus();
                } else {
                    ul.v1(this.f.f[0]);
                }
                t();
                s();
                this.d0 = System.currentTimeMillis();
                b2 = this.i0;
                if (b2 != 1) {
                    setProblemTextVisible(true);
                    this.w.setVisibility(8);
                    jl6 jl6Var3 = this.y;
                    if (jl6Var3 != null) {
                        jl6Var3.setVisibility(0);
                    }
                } else if (b2 == 3) {
                    int i6 = this.j0;
                    if (i6 == 4 || i6 == 2) {
                        i = 2131744970;
                    } else {
                        i = 2131744970;
                        if (i6 != 17 && i6 != 16 && i6 != 11) {
                            this.w.setVisibility(8);
                            if (z) {
                                String str3 = this.m0;
                                try {
                                    Cursor query = a.b.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date"}, "type IN (3,1,5)", null, Build.VERSION.SDK_INT >= 26 ? "date DESC" : "date DESC LIMIT 5");
                                    while (query.moveToNext()) {
                                        try {
                                            String string2 = query.getString(0);
                                            long j = query.getLong(1);
                                            if (j21.a) {
                                                if4.d("number = " + string2);
                                            }
                                            if (Math.abs(System.currentTimeMillis() - j) < 3600000 && ul.x(str3, string2)) {
                                                query.close();
                                                str2 = string2;
                                                break;
                                            }
                                        } finally {
                                        }
                                    }
                                    query.close();
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                            }
                            str2 = null;
                            if (str2 == null) {
                                h(str2);
                            } else {
                                String str4 = this.o0;
                                if (str4 != null) {
                                    h(str4);
                                } else {
                                    int i7 = this.j0;
                                    if (i7 == 4 || i7 == 2 || i7 == 17 || i7 == 16 || i7 == 11) {
                                        r();
                                    }
                                }
                            }
                        }
                    }
                    setProblemTextVisible(false);
                    this.w.setVisibility(0);
                    this.y.setVisibility(8);
                    int i8 = this.j0;
                    if (i8 == 4 || i8 == 11) {
                        this.w.setText(fg6.a0("CallAvailableIn", null, 2131752604, 1, 0));
                    } else if (i8 == 2 || i8 == 17 || i8 == 16) {
                        this.w.setText(fg6.a0("SmsAvailableIn", null, i, 1, 0));
                    }
                    if (z) {
                    }
                    str2 = null;
                    if (str2 == null) {
                    }
                } else {
                    if (b2 == 2) {
                        int i9 = this.j0;
                        if (i9 == 2 || i9 == 17 || i9 == 16 || i9 == 4 || i9 == 3) {
                            if (i9 == 2 || i9 == 17 || i9 == 16) {
                                this.w.setText(fg6.a0("SmsAvailableIn", null, 2131744970, 1, 0));
                            } else {
                                this.w.setText(fg6.a0("CallAvailableIn", null, 2131752604, 2, 0));
                            }
                            setProblemTextVisible(this.b0 < 1000);
                            this.w.setVisibility(this.b0 < 1000 ? 8 : 0);
                            jl6 jl6Var4 = this.y;
                            if (jl6Var4 != null) {
                                jl6Var4.setVisibility(this.b0 < 1000 ? 0 : 8);
                            }
                            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                            String string3 = sharedPreferences.getString("sms_hash", null);
                            if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                                if (string.contains(string3 + "|") && !this.v0.y) {
                                    str = string.substring(string.indexOf(yt7.H1) + 1);
                                    if (str == null) {
                                        this.f.setCode(str);
                                        h(null);
                                    } else {
                                        r();
                                    }
                                }
                            }
                            str = null;
                            if (str == null) {
                            }
                        } else {
                            b3 = 4;
                        }
                    } else {
                        b3 = 4;
                    }
                    if (b2 == b3) {
                        int i10 = this.j0;
                        int i11 = (i10 == 2 || i10 == 17 || i10 == 11) ? 16 : 16;
                        if (i10 == 2 || i10 == 17 || i10 == i11) {
                            this.w.setText(fg6.a0("SmsAvailableIn", null, 2131744970, 1, 0));
                        } else {
                            this.w.setText(fg6.a0("CallAvailableIn", null, 2131752604, 2, 0));
                        }
                        setProblemTextVisible(this.b0 < 1000);
                        this.w.setVisibility(this.b0 < 1000 ? 8 : 0);
                        jl6 jl6Var5 = this.y;
                        if (jl6Var5 != null) {
                            jl6Var5.setVisibility(this.b0 < 1000 ? 0 : 8);
                        }
                        r();
                    }
                    if (b2 == 11) {
                        int i12 = this.j0;
                        if (i12 == 4 || i12 == 2 || i12 == 17 || i12 == 16 || i12 == 11) {
                            setProblemTextVisible(false);
                            this.w.setVisibility(0);
                            this.y.setVisibility(8);
                            int i13 = this.j0;
                            if (i13 == 4 || i13 == 11) {
                                this.w.setText(fg6.a0("CallAvailableIn", null, 2131752604, 1, 0));
                            } else if (i13 == 2 || i13 == 17 || i13 == 16) {
                                this.w.setText(fg6.a0("SmsAvailableIn", null, 2131744970, 1, 0));
                            }
                            r();
                        }
                    } else {
                        this.w.setVisibility(8);
                        jl6 jl6Var6 = this.y;
                        if (jl6Var6 != null) {
                            jl6Var6.setVisibility(0);
                        }
                        setProblemTextVisible(false);
                        q();
                    }
                }
                if (this.i0 != 11) {
                    String str5 = this.n0;
                    for (int i14 = 0; i14 < this.p0; i14++) {
                        str5 = xg4.o(str5, "0");
                    }
                    String f2 = ud8.g().f("+" + str5);
                    for (int i15 = 0; i15 < this.p0; i15++) {
                        int lastIndexOf2 = f2.lastIndexOf("0");
                        if (lastIndexOf2 >= 0) {
                            f2 = f2.substring(0, lastIndexOf2);
                        }
                    }
                    this.J.setText(f2.replaceAll("\\)", "").replaceAll("\\(", ""));
                    return;
                }
                return;
            }
            U22 = ul.U2(fg6.a0("SentAppCodeWithPhone", null, 2131745244, fg6.a(f)));
        }
        U2 = U22;
        this.n.setText(U2);
        b = this.i0;
        if (b != 15) {
        }
        if (this.i0 == 3) {
        }
        t();
        s();
        this.d0 = System.currentTimeMillis();
        b2 = this.i0;
        if (b2 != 1) {
        }
        if (this.i0 != 11) {
        }
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            vl2 vl2Var = this.f;
            if (i >= vl2Var.f.length) {
                vl2Var.postDelayed(new j86(this, runnable, (byte) 23), (r2.length * 75) + 400);
                return;
            } else {
                vl2Var.postDelayed(new dl6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        jm2[] jm2VarArr;
        super.onConfigurationChanged(configuration);
        vl2 vl2Var = this.f;
        if (vl2Var == null || (jm2VarArr = vl2Var.f) == null) {
            return;
        }
        for (jm2 jm2Var : jm2VarArr) {
            jm2Var.setShowSoftInputOnFocusCompat(!a() || ul.C1());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.u0);
    }

    public final void q() {
        if (this.V != null) {
            return;
        }
        this.c0 = 15000;
        int i = this.b0;
        if (i > 15000) {
            this.c0 = i;
        }
        this.V = new Timer();
        this.e0 = System.currentTimeMillis();
        this.V.schedule(new kl6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = svb.D6;
        jl6 jl6Var = this.w;
        qwb.X(jl6Var, i, null);
        jl6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new kl6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.a0) {
                Timer timer = this.V;
                if (timer != null) {
                    timer.cancel();
                    this.V = null;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void t() {
        jl6 jl6Var = this.w;
        int i = svb.D6;
        qwb.X(jl6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.a0) {
                Timer timer = this.U;
                if (timer != null) {
                    timer.cancel();
                    this.U = null;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:2|3|(1:5)(1:89)|6|7|8|9|(1:11)(1:86)|(1:85)|(1:82)|(3:19|(4:22|(5:24|25|(1:27)(1:31)|28|29)(1:32)|30|20)|33)|35|36|(4:73|74|(1:76)(1:79)|77)(1:38)|39|40|41|(2:43|(13:45|46|47|48|(1:50)|51|(1:67)(1:55)|56|(1:58)(1:66)|59|(1:61)|62|64))|71|46|47|48|(0)|51|(1:53)|67|56|(0)(0)|59|(0)|62|64) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024d A[Catch: Exception -> 0x0281, TryCatch #4 {Exception -> 0x0281, blocks: (B:3:0x0005, B:6:0x006f, B:35:0x017f, B:39:0x01bb, B:46:0x01d9, B:51:0x01f1, B:55:0x0210, B:56:0x021b, B:59:0x023f, B:61:0x024d, B:62:0x025a, B:38:0x01b8, B:81:0x01b4, B:88:0x017c, B:9:0x00c8, B:11:0x00d4, B:13:0x00dc, B:16:0x00ec, B:19:0x00f8, B:20:0x00fc, B:22:0x0102, B:25:0x0112, B:28:0x0172, B:31:0x016e, B:82:0x00f2, B:85:0x00e6, B:74:0x0187, B:76:0x019d, B:79:0x01af), top: B:2:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(Context context) {
        boolean z;
        int i;
        String str;
        WifiManager wifiManager;
        try {
            boolean z2 = false;
            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
            Locale locale = Locale.US;
            String str2 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
            StringBuilder sb = new StringBuilder();
            sb.append(this.e);
            sb.append(" Android Registration/Login Issue ");
            sb.append(str2);
            sb.append(this.v0.e ? " #paidauth" : "");
            intent.putExtra("android.intent.extra.SUBJECT", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Technical Details (PLEASE DO NOT EDIT OR REMOVE)\n");
            sb2.append("Device: ");
            sb2.append(Build.MANUFACTURER);
            sb2.append(" ");
            sb2.append(Build.MODEL);
            sb2.append("\n");
            sb2.append("OS version: SDK ");
            int i2 = Build.VERSION.SDK_INT;
            sb2.append(i2);
            sb2.append("\n");
            sb2.append("Locale: ");
            sb2.append(Locale.getDefault());
            sb2.append("\n");
            sb2.append("\n");
            sb2.append("Target Phone: +");
            sb2.append(this.d);
            sb2.append("\n");
            sb2.append("\n");
            try {
                SubscriptionManager from = SubscriptionManager.from(getContext());
                List<SubscriptionInfo> completeActiveSubscriptionInfoList = i2 >= 30 ? from.getCompleteActiveSubscriptionInfoList() : null;
                if ((completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) && i2 >= 28) {
                    completeActiveSubscriptionInfoList = from.getAccessibleSubscriptionInfoList();
                }
                if (completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) {
                    completeActiveSubscriptionInfoList = from.getActiveSubscriptionInfoList();
                }
                if (completeActiveSubscriptionInfoList != null) {
                    for (SubscriptionInfo subscriptionInfo : completeActiveSubscriptionInfoList) {
                        String number = subscriptionInfo.getNumber();
                        if (!TextUtils.isEmpty(number)) {
                            String str3 = "SIM" + subscriptionInfo.getSimSlotIndex();
                            sb2.append(str3);
                            sb2.append(".Phone: ");
                            sb2.append(number);
                            sb2.append("\n");
                            sb2.append(str3);
                            sb2.append(".MCC: ");
                            sb2.append(subscriptionInfo.getMcc());
                            sb2.append("\n");
                            sb2.append(str3);
                            sb2.append(".MNC: ");
                            sb2.append(subscriptionInfo.getMnc());
                            sb2.append("\n");
                            sb2.append(str3);
                            sb2.append(".Carrier: ");
                            sb2.append(TextUtils.isEmpty(subscriptionInfo.getCarrierName()) ? "unknown" : subscriptionInfo.getCarrierName());
                            sb2.append("\n\n");
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(TelephonyManager.class);
                    SignalStrength signalStrength = telephonyManager.getSignalStrength();
                    if (signalStrength != null) {
                        sb2.append("Signal: ");
                        sb2.append(signalStrength.getLevel());
                        sb2.append("/4\n");
                    } else {
                        sb2.append("Signal: unknown\n");
                    }
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = ul.a;
            try {
                wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            } catch (Exception unused) {
            }
            if (wifiManager != null) {
                if (wifiManager.isWifiEnabled()) {
                    z = true;
                    sb2.append(z);
                    sb2.append("\n");
                    sb2.append("Airplane Mode: ");
                    if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0) {
                        z2 = true;
                    }
                    sb2.append(z2);
                    sb2.append("\n");
                    sb2.append("\n");
                    sb2.append("App: ");
                    sb2.append((int) j21.d);
                    sb2.append("\n");
                    i = packageInfo.versionCode % 10;
                    if (i != 1 || i == 2) {
                        str = "store";
                    } else {
                        a.t();
                        a.m();
                        str = "beta";
                    }
                    sb2.append("App version: ");
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    sb2.append("\n");
                    sb2.append("\n");
                    sb2.append("Issue: ");
                    sb2.append(!this.v0.e ? "no_otp" : "no_otp_paid");
                    sb2.append("\n");
                    if (!TextUtils.isEmpty(this.h0)) {
                        sb2.append("Error: ");
                        sb2.append(this.h0);
                        sb2.append("\n");
                    }
                    sb2.append("\n\n================================================\n");
                    sb2.append("WRITE YOUR COMMENT HERE:\n");
                    sb2.append("\n");
                    sb2.append("\n");
                    intent.putExtra("android.intent.extra.TEXT", sb2.toString());
                    getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                }
            }
            z = false;
            sb2.append(z);
            sb2.append("\n");
            sb2.append("Airplane Mode: ");
            if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0) {
            }
            sb2.append(z2);
            sb2.append("\n");
            sb2.append("\n");
            sb2.append("App: ");
            sb2.append((int) j21.d);
            sb2.append("\n");
            i = packageInfo.versionCode % 10;
            if (i != 1) {
            }
            str = "store";
            sb2.append("App version: ");
            sb2.append(str2);
            sb2.append(" ");
            sb2.append(str);
            sb2.append("\n");
            sb2.append("\n");
            sb2.append("Issue: ");
            sb2.append(!this.v0.e ? "no_otp" : "no_otp_paid");
            sb2.append("\n");
            if (!TextUtils.isEmpty(this.h0)) {
            }
            sb2.append("\n\n================================================\n");
            sb2.append("WRITE YOUR COMMENT HERE:\n");
            sb2.append("\n");
            sb2.append("\n");
            intent.putExtra("android.intent.extra.TEXT", sb2.toString());
            getContext().startActivity(Intent.createChooser(intent, "Send email..."));
        } catch (Exception unused2) {
            this.v0.z1(fg6.M0(R.string.AppName, null), fg6.M0(2131747878, "NoMailInstalled"));
        }
    }

    @Override // qua
    public final void updateColors() {
        int x0 = svb.x0(null, this.v0.G == 1 ? svb.G6 : svb.D6, false);
        TextView textView = this.n;
        textView.setTextColor(x0);
        textView.setLinkTextColor(svb.x0(null, svb.P9, false));
        int i = svb.G6;
        this.r.setTextColor(svb.x0(null, i, false));
        byte b = this.i0;
        if (b == 11) {
            int i2 = svb.y6;
            this.K.setTextColor(svb.x0(null, i2, false));
            this.L.setTextColor(svb.x0(null, i2, false));
            int x02 = svb.x0(null, svb.l6, false);
            int i3 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            im6.m1(this.M, x02, i3, mode);
            this.O = x02;
            int x03 = svb.x0(null, i, false);
            im6.m1(this.N, x03, this.P, mode);
            this.P = x03;
            this.J.setTextColor(svb.x0(null, i, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        vl2 vl2Var = this.f;
        if (vl2Var != null) {
            vl2Var.invalidate();
        }
        jl6 jl6Var = this.w;
        Integer num = (Integer) jl6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(svb.D6);
        }
        jl6Var.setTextColor(svb.x0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(svb.x0(null, svb.q6, false));
        }
        this.F.setTextColor(svb.x0(null, svb.q7, false));
    }

    public final void v() {
        int i;
        if (this.g0 || this.l0) {
            return;
        }
        im6 im6Var = this.v0;
        if (im6Var.r0) {
            return;
        }
        this.l0 = true;
        this.w.invalidate();
        this.y.invalidate();
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.b);
        bundle.putString("ephone", this.e);
        bundle.putString("phoneFormated", this.d);
        bundle.putInt("prevType", this.i0);
        this.g0 = true;
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.d;
        tL_auth_resendCode.phone_code_hash = this.c;
        i = ((e) im6Var).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new cl6(this, bundle, (byte) 1), 10));
    }

    public final void w() {
        vl2 vl2Var = this.f;
        try {
            vl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            jm2[] jm2VarArr = vl2Var.f;
            if (i >= jm2VarArr.length) {
                break;
            }
            jm2VarArr[i].setText("");
            vl2Var.f[i].B(1.0f);
            i++;
        }
        uj6 uj6Var = this.x;
        if (uj6Var.getCurrentView() != this.F) {
            uj6Var.showNext();
        }
        vl2Var.f[0].requestFocus();
        ul.C3(this.i0 == 11 ? 3.5f : 10.0f, vl2Var, new yk6(this, (byte) 7));
        yk6 yk6Var = this.u0;
        removeCallbacks(yk6Var);
        postDelayed(yk6Var, 5000L);
        this.t0 = true;
    }

    public final void x(boolean z) {
        byte b = 1;
        if (this.Q == null) {
            this.v0.y1(z, true);
            return;
        }
        if (this.T) {
            this.T = false;
            this.s.setAutoRepeat(false);
            d99 d99Var = this.R;
            d99Var.G(0);
            d99Var.O(d99Var.e[0] - 1, new yk6(this, b));
        }
    }

    public final void z(int i) {
        d99 d99Var = this.Q;
        if (d99Var == null) {
            this.v0.B1(i, true);
            return;
        }
        if (this.T) {
            return;
        }
        this.T = true;
        d99 d99Var2 = this.a;
        byte b = 0;
        if (d99Var2.b0 != d99Var2.e[0] - 1) {
            d99Var2.u0 = new dl6(this, i, b);
            return;
        }
        d99Var.u0 = new yk6(this, (byte) 3);
        g99 g99Var = this.s;
        g99Var.setAutoRepeat(false);
        d99Var.J(0, false, false);
        g99Var.setAnimation(d99Var);
        g99Var.d();
    }
}
