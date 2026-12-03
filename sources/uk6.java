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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uk6 extends usa implements zr7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final n79 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final k79 Q;
    public final k79 R;
    public final k79 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final k79 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final ql2 f;
    public boolean f0;
    public boolean g0;
    public final ui6 h;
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
    public final n79 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final hk6 u0;
    public final /* synthetic */ rl6 v0;
    public final sk6 w;
    public final dj6 x;
    public final sk6 y;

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
    public uk6(rl6 rl6Var, Context context, int i) {
        super(context);
        k79 k79Var;
        ViewGroup viewGroup;
        this.v0 = rl6Var;
        this.a0 = new Object();
        this.b0 = 60000;
        this.c0 = 15000;
        this.h0 = "";
        byte b = 0;
        this.l0 = false;
        this.m0 = "*";
        this.n0 = "";
        this.u0 = new hk6(this, (byte) 2);
        this.i0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        wt2.t(textView2, 1, 18.0f);
        textView2.setGravity(of6.a0 ? 5 : 3);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        textView2.setGravity(49);
        String M0 = rl6Var.G != 1 ? null : of6.M0(2131752561, null);
        if (i == 11) {
            textView2.setText(M0 == null ? of6.M0(2131748154, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.M = imageView;
            ImageView imageView2 = new ImageView(context);
            this.N = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, sye.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, sye.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.K = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(ol.M(2.0f), 1.0f);
            textView3.setText(ol.T2(of6.M0(2131748156, null)));
            addView(textView3, sye.t(-1, -2, 49, 36, 16, 36, 0));
            rk6 rk6Var = new rk6(this, context, b);
            this.f = rk6Var;
            LinearLayout j = cn9.j(context, 0);
            TextView textView4 = new TextView(context);
            this.J = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(ol.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, sye.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(rk6Var, sye.o(-2, -1));
            addView(j, sye.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.L = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(ol.M(2.0f), 1.0f);
            textView5.setText(ol.T2(of6.M0(2131748155, null)));
            addView(textView5, sye.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, sye.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, sye.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = ol.P1() ? 0 : ol.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, sye.e(-2, -2, 1));
                n79 n79Var = new n79(context);
                this.s = n79Var;
                k79 k79Var2 = new k79(R.raw.phone_flash_call, ol.M(64.0f), ol.M(64.0f), true, null);
                this.a = k79Var2;
                n79Var.setAnimation(k79Var2);
                frameLayout3.addView(n79Var, sye.c(64.0f, 64));
                textView2.setText(M0 == null ? of6.M0(2131742371, null) : M0);
                linearLayout.addView(textView2, sye.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, sye.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    rk6 rk6Var2 = new rk6(this, context, b2);
                    this.f = rk6Var2;
                    addView(rk6Var2, sye.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i == 3) {
                    this.f.setVisibility(8);
                }
                ui6 ui6Var = new ui6(rl6Var, context);
                this.h = ui6Var;
                int i3 = wtb.I6;
                uub.G(ui6Var, i3, null);
                uub.X(ui6Var, i3, rl6Var.getResourceProvider());
                ui6Var.setTextSize(1, 14.0f);
                ui6Var.setLineSpacing(ol.M(2.0f), 1.0f);
                ui6Var.setPadding(ol.M(14.0f), ol.M(8.0f), ol.M(14.0f), ol.M(16.0f));
                final byte b3 = 0;
                ui6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ok6
                    public final /* synthetic */ uk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b4 = b3;
                        uk6 uk6Var = this.b;
                        switch (b4) {
                            case 0:
                                uk6Var.c(true);
                                break;
                            case 1:
                                sk6 sk6Var = uk6Var.w;
                                if (uk6Var.b0 <= 0 || uk6Var.U == null) {
                                    uk6Var.l0 = true;
                                    sk6Var.invalidate();
                                    uub.X(sk6Var, wtb.I6, null);
                                    int i5 = uk6Var.j0;
                                    byte b5 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            ol.z3(false);
                                            ds7.e().n(uk6Var, ds7.j4);
                                            uk6Var.f0 = false;
                                            uk6Var.s();
                                            uk6Var.l0 = false;
                                            uk6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            sk6Var.setText(of6.M0(2131752570, null));
                                        } else {
                                            sk6Var.setText(of6.M0(2131745292, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", uk6Var.b);
                                        bundle.putString("ephone", uk6Var.e);
                                        bundle.putString("phoneFormated", uk6Var.d);
                                        bundle.putInt("prevType", uk6Var.i0);
                                        uk6Var.q();
                                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                        tL_auth_resendCode.phone_number = uk6Var.d;
                                        tL_auth_resendCode.phone_code_hash = uk6Var.c;
                                        i4 = ((e) uk6Var.v0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new lk6(uk6Var, bundle, b5), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    uk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uk6Var.q0)));
                                    break;
                                } catch (Exception e) {
                                    ue4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(ui6Var, sye.t(-2, -2, 1, 0, 18, 0, 0));
                ui6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.E = frameLayout4;
                sk6 sk6Var = new sk6(this, context, (byte) 0);
                this.w = sk6Var;
                uub.G(sk6Var, i3, null);
                sk6Var.setLineSpacing(ol.M(2.0f), 1.0f);
                sk6Var.setPadding(ol.M(14.0f), ol.M(8.0f), ol.M(14.0f), ol.M(16.0f));
                sk6Var.setTextSize(1, 15.0f);
                sk6Var.setGravity(51);
                sk6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ok6
                    public final /* synthetic */ uk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b4 = b2;
                        uk6 uk6Var = this.b;
                        switch (b4) {
                            case 0:
                                uk6Var.c(true);
                                break;
                            case 1:
                                sk6 sk6Var2 = uk6Var.w;
                                if (uk6Var.b0 <= 0 || uk6Var.U == null) {
                                    uk6Var.l0 = true;
                                    sk6Var2.invalidate();
                                    uub.X(sk6Var2, wtb.I6, null);
                                    int i5 = uk6Var.j0;
                                    byte b5 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            ol.z3(false);
                                            ds7.e().n(uk6Var, ds7.j4);
                                            uk6Var.f0 = false;
                                            uk6Var.s();
                                            uk6Var.l0 = false;
                                            uk6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            sk6Var2.setText(of6.M0(2131752570, null));
                                        } else {
                                            sk6Var2.setText(of6.M0(2131745292, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", uk6Var.b);
                                        bundle.putString("ephone", uk6Var.e);
                                        bundle.putString("phoneFormated", uk6Var.d);
                                        bundle.putInt("prevType", uk6Var.i0);
                                        uk6Var.q();
                                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                        tL_auth_resendCode.phone_number = uk6Var.d;
                                        tL_auth_resendCode.phone_code_hash = uk6Var.c;
                                        i4 = ((e) uk6Var.v0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new lk6(uk6Var, bundle, b5), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    uk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uk6Var.q0)));
                                    break;
                                } catch (Exception e) {
                                    ue4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(sk6Var, sye.e(-2, -2, 49));
                dj6 dj6Var = new dj6(context, b2);
                this.x = dj6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = fv3.e;
                    loadAnimation.setInterpolator(interpolator);
                    dj6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    dj6Var.setOutAnimation(loadAnimation2);
                    sk6 sk6Var2 = new sk6(this, context, (byte) 1);
                    this.y = sk6Var2;
                    sk6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
                    sk6Var2.setTextSize(1, 15.0f);
                    sk6Var2.setGravity(49);
                    sk6Var2.setPadding(ol.M(14.0f), ol.M(8.0f), ol.M(14.0f), ol.M(16.0f));
                    frameLayout4.addView(sk6Var2, sye.e(-1, -2, 17));
                    dj6Var.addView(frameLayout4, sye.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = j63.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    dj6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    dj6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.G = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    int M = ol.M(6.0f);
                    int i4 = wtb.Ni;
                    int w0 = wtb.w0(null, i4, false);
                    int i5 = wtb.Q9;
                    int w02 = wtb.w0(null, i5, false);
                    eg0 i0 = wtb.i0(M, M, M, M, w0, w02, w02);
                    qub M2 = uub.M(i4);
                    qub M3 = uub.M(i5);
                    linearLayout2.setBackground(i0);
                    uub.j(linearLayout2, i0, M2, M3, null);
                    final byte b4 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: ok6
                        public final /* synthetic */ uk6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b42 = b4;
                            uk6 uk6Var = this.b;
                            switch (b42) {
                                case 0:
                                    uk6Var.c(true);
                                    break;
                                case 1:
                                    sk6 sk6Var22 = uk6Var.w;
                                    if (uk6Var.b0 <= 0 || uk6Var.U == null) {
                                        uk6Var.l0 = true;
                                        sk6Var22.invalidate();
                                        uub.X(sk6Var22, wtb.I6, null);
                                        int i52 = uk6Var.j0;
                                        byte b5 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                ol.z3(false);
                                                ds7.e().n(uk6Var, ds7.j4);
                                                uk6Var.f0 = false;
                                                uk6Var.s();
                                                uk6Var.l0 = false;
                                                uk6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                sk6Var22.setText(of6.M0(2131752570, null));
                                            } else {
                                                sk6Var22.setText(of6.M0(2131745292, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", uk6Var.b);
                                            bundle.putString("ephone", uk6Var.e);
                                            bundle.putString("phoneFormated", uk6Var.d);
                                            bundle.putInt("prevType", uk6Var.i0);
                                            uk6Var.q();
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = uk6Var.d;
                                            tL_auth_resendCode.phone_code_hash = uk6Var.c;
                                            i42 = ((e) uk6Var.v0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new lk6(uk6Var, bundle, b5), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        uk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uk6Var.q0)));
                                        break;
                                    } catch (Exception e) {
                                        ue4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    dj6Var.addView(linearLayout2, sye.c(52.0f, -1));
                    n79 n79Var2 = new n79(context);
                    this.H = n79Var2;
                    n79Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(n79Var2, sye.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(of6.M0(2131747519, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(ol.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.F = textView7;
                textView7.setText(of6.M0(2131742405, null));
                textView7.setLineSpacing(ol.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
                dj6Var.addView(textView7, sye.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(dj6Var, sye.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, sye.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(dj6Var, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                xs9.b(dj6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new qz5(this, context, (byte) 9));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, sye.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                k79Var = new k79(R.raw.code_laptop, ol.M(f), ol.M(f), true, null);
                this.a = k79Var;
            } else {
                float f2 = 64;
                k79 k79Var3 = new k79(R.raw.sms_incoming_info, ol.M(f2), ol.M(f2), true, null);
                this.a = k79Var3;
                this.Q = new k79(R.raw.phone_stars_to_dots, ol.M(f2), ol.M(f2), true, null);
                this.R = new k79(R.raw.phone_dots, ol.M(f2), ol.M(f2), true, null);
                this.S = new k79(R.raw.phone_dots_to_stars, ol.M(f2), ol.M(f2), true, null);
                k79Var = k79Var3;
            }
            n79 n79Var3 = new n79(context);
            this.s = n79Var3;
            n79Var3.setAnimation(k79Var);
            if (i == 1 && !ol.N1()) {
                n79Var3.setTranslationY(-ol.M(24.0f));
            }
            frameLayout6.addView(n79Var3, sye.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || ol.N1()) ? 0.0f : -ol.M(16.0f)));
            if (M0 == null) {
                M0 = of6.M0(i == 1 ? 2131745287 : 2131745281, null);
            }
            textView2.setText(M0);
            addView(textView2, sye.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, sye.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i == 3) {
        }
        ui6 ui6Var2 = new ui6(rl6Var, context);
        this.h = ui6Var2;
        int i32 = wtb.I6;
        uub.G(ui6Var2, i32, null);
        uub.X(ui6Var2, i32, rl6Var.getResourceProvider());
        ui6Var2.setTextSize(1, 14.0f);
        ui6Var2.setLineSpacing(ol.M(2.0f), 1.0f);
        ui6Var2.setPadding(ol.M(14.0f), ol.M(8.0f), ol.M(14.0f), ol.M(16.0f));
        final byte b32 = 0;
        ui6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ok6
            public final /* synthetic */ uk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b42 = b32;
                uk6 uk6Var = this.b;
                switch (b42) {
                    case 0:
                        uk6Var.c(true);
                        break;
                    case 1:
                        sk6 sk6Var22 = uk6Var.w;
                        if (uk6Var.b0 <= 0 || uk6Var.U == null) {
                            uk6Var.l0 = true;
                            sk6Var22.invalidate();
                            uub.X(sk6Var22, wtb.I6, null);
                            int i52 = uk6Var.j0;
                            byte b5 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    ol.z3(false);
                                    ds7.e().n(uk6Var, ds7.j4);
                                    uk6Var.f0 = false;
                                    uk6Var.s();
                                    uk6Var.l0 = false;
                                    uk6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    sk6Var22.setText(of6.M0(2131752570, null));
                                } else {
                                    sk6Var22.setText(of6.M0(2131745292, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", uk6Var.b);
                                bundle.putString("ephone", uk6Var.e);
                                bundle.putString("phoneFormated", uk6Var.d);
                                bundle.putInt("prevType", uk6Var.i0);
                                uk6Var.q();
                                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                tL_auth_resendCode.phone_number = uk6Var.d;
                                tL_auth_resendCode.phone_code_hash = uk6Var.c;
                                i42 = ((e) uk6Var.v0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new lk6(uk6Var, bundle, b5), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            uk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uk6Var.q0)));
                            break;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(ui6Var2, sye.t(-2, -2, 1, 0, 18, 0, 0));
        ui6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.E = frameLayout42;
        sk6 sk6Var3 = new sk6(this, context, (byte) 0);
        this.w = sk6Var3;
        uub.G(sk6Var3, i32, null);
        sk6Var3.setLineSpacing(ol.M(2.0f), 1.0f);
        sk6Var3.setPadding(ol.M(14.0f), ol.M(8.0f), ol.M(14.0f), ol.M(16.0f));
        sk6Var3.setTextSize(1, 15.0f);
        sk6Var3.setGravity(51);
        sk6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ok6
            public final /* synthetic */ uk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b42 = b2;
                uk6 uk6Var = this.b;
                switch (b42) {
                    case 0:
                        uk6Var.c(true);
                        break;
                    case 1:
                        sk6 sk6Var22 = uk6Var.w;
                        if (uk6Var.b0 <= 0 || uk6Var.U == null) {
                            uk6Var.l0 = true;
                            sk6Var22.invalidate();
                            uub.X(sk6Var22, wtb.I6, null);
                            int i52 = uk6Var.j0;
                            byte b5 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    ol.z3(false);
                                    ds7.e().n(uk6Var, ds7.j4);
                                    uk6Var.f0 = false;
                                    uk6Var.s();
                                    uk6Var.l0 = false;
                                    uk6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    sk6Var22.setText(of6.M0(2131752570, null));
                                } else {
                                    sk6Var22.setText(of6.M0(2131745292, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", uk6Var.b);
                                bundle.putString("ephone", uk6Var.e);
                                bundle.putString("phoneFormated", uk6Var.d);
                                bundle.putInt("prevType", uk6Var.i0);
                                uk6Var.q();
                                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                tL_auth_resendCode.phone_number = uk6Var.d;
                                tL_auth_resendCode.phone_code_hash = uk6Var.c;
                                i42 = ((e) uk6Var.v0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new lk6(uk6Var, bundle, b5), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            uk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uk6Var.q0)));
                            break;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(sk6Var3, sye.e(-2, -2, 49));
        dj6 dj6Var2 = new dj6(context, b2);
        this.x = dj6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.F = textView72;
        textView72.setText(of6.M0(2131742405, null));
        textView72.setLineSpacing(ol.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        dj6Var2.addView(textView72, sye.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        xs9.b(dj6Var2);
        if (i == 15) {
        }
    }

    public static void p(k79 k79Var) {
        if (k79Var != null) {
            k79Var.M(wtb.w0(null, wtb.P9, false), "Bubble");
            int i = wtb.G6;
            k79Var.M(wtb.w0(null, i, false), "Phone");
            k79Var.M(wtb.w0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        sk6 sk6Var = this.y;
        if (sk6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (sk6Var.getAlpha() != f) {
                sk6Var.animate().cancel();
                sk6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // usa
    public final boolean a() {
        return this.i0 != 3;
    }

    @Override // usa
    public final boolean b() {
        return true;
    }

    @Override // usa
    public final boolean c(boolean z) {
        int i;
        rl6 rl6Var = this.v0;
        byte b = 0;
        if (rl6Var.G != 0) {
            rl6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            rl6Var.J1(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
            String M0 = of6.M0(2131751220, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(of6.a0("EditNumberInfo", null, 2131751219, this.b));
            alertDialog$Builder.j(of6.M0(2131751998, null), null);
            alertDialog$Builder.g(of6.M0(2131751292, null), new jk6(this, b));
            rl6Var.showDialog(pdVar);
            return false;
        }
        this.g0 = false;
        y(true);
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.d;
        tL_auth_cancelCode.phone_code_hash = this.c;
        i = ((e) rl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new ng2(b), 10);
        t();
        s();
        this.I = null;
        int i3 = ds7.j4;
        byte b2 = this.i0;
        if (b2 == 15) {
            ds7.e().n(this, i3);
        } else if (b2 == 2) {
            ol.z3(false);
            ds7.e().n(this, i3);
        } else if (b2 == 3) {
            ol.y3(false);
            ds7.e().n(this, ds7.k4);
        }
        this.f0 = false;
        return true;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            ql2 ql2Var = this.f;
            if (ql2Var.f != null) {
                if (i == ds7.j4) {
                    ql2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == ds7.k4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (ol.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            ol.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        lka.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // usa
    public final void e() {
        this.g0 = false;
    }

    @Override // usa
    public final void f() {
        int i = ds7.j4;
        byte b = this.i0;
        if (b == 15) {
            ds7.e().n(this, i);
        } else if (b == 2) {
            ol.z3(false);
            ds7.e().n(this, i);
        } else if (b == 3) {
            ol.y3(false);
            ds7.e().n(this, ds7.k4);
        }
        this.f0 = false;
        t();
        s();
    }

    @Override // usa
    public final void g() {
        Bundle bundle;
        this.l0 = false;
        this.g0 = false;
        if (this.k0 == 0 || (bundle = this.I) == null) {
            return;
        }
        bundle.putInt("timeout", this.b0);
    }

    @Override // usa
    public String getHeaderName() {
        byte b = this.i0;
        return (b == 3 || b == 11) ? this.b : of6.M0(2131742371, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // usa
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        rl6 rl6Var = this.v0;
        int i4 = rl6Var.a;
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
        ql2 ql2Var = this.f;
        if (str == null) {
            str = ql2Var.getCode();
        }
        byte b = 0;
        if (TextUtils.isEmpty(str)) {
            rl6.E1(ql2Var, false);
            return;
        }
        int i5 = rl6Var.a;
        if (i5 < 1 || i5 > 4 || !ql2Var.e) {
            this.g0 = true;
            int i6 = ds7.j4;
            byte b2 = this.i0;
            if (b2 == 15) {
                ds7.e().n(this, i6);
            } else if (b2 == 2) {
                ol.z3(false);
                ds7.e().n(this, i6);
            } else if (b2 == 3) {
                ds7.e().n(this, ds7.k4);
            }
            this.f0 = false;
            byte b3 = rl6Var.G;
            if (b3 == 1) {
                this.d = rl6Var.H;
                TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
                confirmphone.phone_code = str;
                confirmphone.phone_code_hash = this.c;
                t();
                ql2Var.e = true;
                em2[] em2VarArr = ql2Var.f;
                int length = em2VarArr.length;
                while (b < length) {
                    em2VarArr[b].C(0.0f);
                    b++;
                }
                i = ((e) rl6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new py3(this, confirmphone, (byte) 21), 2));
                return;
            }
            if (b3 == 2) {
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                ql2Var.e = true;
                for (em2 em2Var : ql2Var.f) {
                    em2Var.C(0.0f);
                }
                i2 = ((e) rl6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new f55(this, (byte) 8), 2));
                rl6Var.K1(true, true);
                return;
            }
            TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
            tL_auth_signIn.phone_number = this.d;
            tL_auth_signIn.phone_code = str;
            tL_auth_signIn.phone_code_hash = this.c;
            tL_auth_signIn.flags |= 1;
            t();
            ql2Var.e = true;
            for (em2 em2Var2 : ql2Var.f) {
                em2Var2.C(0.0f);
            }
            i3 = ((e) rl6Var).currentAccount;
            z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new ik6(this, tL_auth_signIn, b), 10));
            rl6Var.K1(true, true);
        }
    }

    @Override // usa
    public final void j() {
        byte b = 0;
        k79 k79Var = this.a;
        if (k79Var != null) {
            k79Var.I(0);
        }
        ol.e3(new hk6(this, b), rl6.A0);
    }

    @Override // usa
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
            ql2 ql2Var = this.f;
            if (ql2Var.f != null) {
                ql2Var.setText(string2);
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

    @Override // usa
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
            bundle.putBundle(cn9.k(b, "smsview_params_"), this.I);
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
    @Override // usa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        String T2;
        SpannableStringBuilder T22;
        byte b;
        byte b2;
        byte b3;
        String str;
        String string;
        int i;
        String str2;
        int i2 = ds7.j4;
        byte b4 = 1;
        byte b5 = 0;
        if (bundle == null) {
            if (this.r0 == null || this.s0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            sk6 sk6Var = this.y;
            if (sk6Var != null) {
                sk6Var.setVisibility(0);
                uub.X(this.y, wtb.I6, null);
                int i3 = this.j0;
                this.y.setText(ol.F2(of6.M0(i3 == 17 ? 2131745764 : i3 == 16 ? 2131745762 : 2131745763, null), true, ol.M(1.0f), ol.M(1.0f)));
                return;
            }
            return;
        }
        this.f0 = true;
        byte b6 = this.i0;
        if (b6 == 15) {
            ds7.e().a(this, i2);
        } else if (b6 == 2) {
            ol.z3(true);
            ds7.e().a(this, i2);
        } else if (b6 == 3) {
            ol.y3(true);
            ds7.e().a(this, ds7.k4);
            if (z) {
                ol.d3(new qk6(b5));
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
        for (em2 em2Var : this.f.f) {
            em2Var.setShowSoftInputOnFocusCompat(!a() || ol.B1());
            em2Var.addTextChangedListener(new r3d(this, b4));
            em2Var.setOnFocusChangeListener(new rt0(this, (byte) 12));
        }
        int i4 = this.k0;
        ui6 ui6Var = this.h;
        if (i4 == 17) {
            ui6Var.setVisibility(0);
            this.h.setText(ol.F2(of6.M0(2131753739, null), true, ol.M(-1.0f), ol.M(1.0f)));
        } else if (i4 == 16) {
            ui6Var.setVisibility(0);
            this.h.setText(ol.F2(of6.M0(2131753738, null), true, ol.M(-1.0f), ol.M(1.0f)));
        } else {
            ui6Var.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        String f = ec8.g().f(this.b);
        if (this.v0.G == 1) {
            T22 = new SpannableStringBuilder(ol.T2(of6.a0("CancelAccountResetInfo2", null, 2131752560, ec8.g().f("+" + f))));
            int indexOf = TextUtils.indexOf((CharSequence) T22, '*');
            int lastIndexOf = TextUtils.lastIndexOf(T22, '*');
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                this.n.setMovementMethod(new kl(b5));
                T22.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                T22.replace(indexOf, indexOf + 1, (CharSequence) "");
                T22.setSpan(new fec("tg://settings/change_number", (osb) null), indexOf, lastIndexOf - 1, 33);
            }
        } else {
            byte b7 = this.i0;
            if (b7 != 1) {
                T2 = b7 == 2 ? ol.T2(of6.a0("SentSmsCode", null, 2131745282, of6.a(f))) : b7 == 3 ? ol.T2(of6.a0("SentCallCode", null, 2131745285, of6.a(f))) : b7 == 4 ? ol.T2(of6.a0("SentCallOnly", null, 2131745284, of6.a(f))) : b7 == 15 ? ol.T2(of6.a0("SentFragmentCode", null, 2131745283, of6.a(f))) : "";
                this.n.setText(T2);
                b = this.i0;
                if (b != 15) {
                    if (b == 1) {
                        int i5 = this.j0;
                        if (i5 == 3 || i5 == 4 || i5 == 11) {
                            this.y.setText(of6.M0(2131751401, null));
                        } else {
                            sk6 sk6Var2 = this.y;
                            if (i5 == 15) {
                                sk6Var2.setText(of6.M0(2131751404, null));
                            } else if (i5 == 0) {
                                sk6Var2.setText(of6.M0(2131751406, null));
                            } else {
                                sk6Var2.setText(of6.M0(2131751400, null));
                            }
                        }
                    } else {
                        this.y.setText(of6.M0(2131751406, null));
                    }
                }
                if (this.i0 == 3) {
                    this.v0.M1(this.f.f[0]);
                    this.f.f[0].requestFocus();
                } else {
                    ol.u1(this.f.f[0]);
                }
                t();
                s();
                this.d0 = System.currentTimeMillis();
                b2 = this.i0;
                if (b2 != 1) {
                    setProblemTextVisible(true);
                    this.w.setVisibility(8);
                    sk6 sk6Var3 = this.y;
                    if (sk6Var3 != null) {
                        sk6Var3.setVisibility(0);
                    }
                } else if (b2 == 3) {
                    int i6 = this.j0;
                    if (i6 == 4 || i6 == 2) {
                        i = 2131745012;
                    } else {
                        i = 2131745012;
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
                                            if (d21.a) {
                                                ue4.d("number = " + string2);
                                            }
                                            if (Math.abs(System.currentTimeMillis() - j) < 3600000 && ol.x(str3, string2)) {
                                                query.close();
                                                str2 = string2;
                                                break;
                                            }
                                        } finally {
                                        }
                                    }
                                    query.close();
                                } catch (Exception e) {
                                    ue4.g(e, true);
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
                        this.w.setText(of6.a0("CallAvailableIn", null, 2131752603, 1, 0));
                    } else if (i8 == 2 || i8 == 17 || i8 == 16) {
                        this.w.setText(of6.a0("SmsAvailableIn", null, i, 1, 0));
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
                                this.w.setText(of6.a0("SmsAvailableIn", null, 2131745012, 1, 0));
                            } else {
                                this.w.setText(of6.a0("CallAvailableIn", null, 2131752603, 2, 0));
                            }
                            setProblemTextVisible(this.b0 < 1000);
                            this.w.setVisibility(this.b0 < 1000 ? 8 : 0);
                            sk6 sk6Var4 = this.y;
                            if (sk6Var4 != null) {
                                sk6Var4.setVisibility(this.b0 < 1000 ? 0 : 8);
                            }
                            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                            String string3 = sharedPreferences.getString("sms_hash", null);
                            if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                                if (string.contains(string3 + "|") && !this.v0.y) {
                                    str = string.substring(string.indexOf(ds7.H1) + 1);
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
                            this.w.setText(of6.a0("SmsAvailableIn", null, 2131745012, 1, 0));
                        } else {
                            this.w.setText(of6.a0("CallAvailableIn", null, 2131752603, 2, 0));
                        }
                        setProblemTextVisible(this.b0 < 1000);
                        this.w.setVisibility(this.b0 < 1000 ? 8 : 0);
                        sk6 sk6Var5 = this.y;
                        if (sk6Var5 != null) {
                            sk6Var5.setVisibility(this.b0 < 1000 ? 0 : 8);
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
                                this.w.setText(of6.a0("CallAvailableIn", null, 2131752603, 1, 0));
                            } else if (i13 == 2 || i13 == 17 || i13 == 16) {
                                this.w.setText(of6.a0("SmsAvailableIn", null, 2131745012, 1, 0));
                            }
                            r();
                        }
                    } else {
                        this.w.setVisibility(8);
                        sk6 sk6Var6 = this.y;
                        if (sk6Var6 != null) {
                            sk6Var6.setVisibility(0);
                        }
                        setProblemTextVisible(false);
                        q();
                    }
                }
                if (this.i0 != 11) {
                    String str5 = this.n0;
                    for (int i14 = 0; i14 < this.p0; i14++) {
                        str5 = ig4.o(str5, "0");
                    }
                    String f2 = ec8.g().f("+" + str5);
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
            T22 = ol.T2(of6.a0("SentAppCodeWithPhone", null, 2131745286, of6.a(f)));
        }
        T2 = T22;
        this.n.setText(T2);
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
            ql2 ql2Var = this.f;
            if (i >= ql2Var.f.length) {
                ql2Var.postDelayed(new w96(this, runnable, (byte) 21), (r2.length * 75) + 400);
                return;
            } else {
                ql2Var.postDelayed(new mk6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        em2[] em2VarArr;
        super.onConfigurationChanged(configuration);
        ql2 ql2Var = this.f;
        if (ql2Var == null || (em2VarArr = ql2Var.f) == null) {
            return;
        }
        for (em2 em2Var : em2VarArr) {
            em2Var.setShowSoftInputOnFocusCompat(!a() || ol.B1());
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
        this.V.schedule(new tk6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = wtb.D6;
        sk6 sk6Var = this.w;
        uub.X(sk6Var, i, null);
        sk6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new tk6(this, (byte) 1), 0L, 1000L);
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
            ue4.g(e, true);
        }
    }

    public final void t() {
        sk6 sk6Var = this.w;
        int i = wtb.D6;
        uub.X(sk6Var, i, null);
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
            ue4.g(e, true);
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
                ue4.g(e, true);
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
                    ue4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = ol.a;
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
                    sb2.append((int) d21.d);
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
            sb2.append((int) d21.d);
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
            this.v0.z1(of6.M0(R.string.AppName, null), of6.M0(2131747917, "NoMailInstalled"));
        }
    }

    @Override // usa
    public final void updateColors() {
        int w0 = wtb.w0(null, this.v0.G == 1 ? wtb.G6 : wtb.D6, false);
        TextView textView = this.n;
        textView.setTextColor(w0);
        textView.setLinkTextColor(wtb.w0(null, wtb.P9, false));
        int i = wtb.G6;
        this.r.setTextColor(wtb.w0(null, i, false));
        byte b = this.i0;
        if (b == 11) {
            int i2 = wtb.y6;
            this.K.setTextColor(wtb.w0(null, i2, false));
            this.L.setTextColor(wtb.w0(null, i2, false));
            int w02 = wtb.w0(null, wtb.l6, false);
            int i3 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            rl6.m1(this.M, w02, i3, mode);
            this.O = w02;
            int w03 = wtb.w0(null, i, false);
            rl6.m1(this.N, w03, this.P, mode);
            this.P = w03;
            this.J.setTextColor(wtb.w0(null, i, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        ql2 ql2Var = this.f;
        if (ql2Var != null) {
            ql2Var.invalidate();
        }
        sk6 sk6Var = this.w;
        Integer num = (Integer) sk6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(wtb.D6);
        }
        sk6Var.setTextColor(wtb.w0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(wtb.w0(null, wtb.q6, false));
        }
        this.F.setTextColor(wtb.w0(null, wtb.q7, false));
    }

    public final void v() {
        int i;
        if (this.g0 || this.l0) {
            return;
        }
        rl6 rl6Var = this.v0;
        if (rl6Var.r0) {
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
        i = ((e) rl6Var).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new lk6(this, bundle, (byte) 1), 10));
    }

    public final void w() {
        ql2 ql2Var = this.f;
        try {
            ql2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            em2[] em2VarArr = ql2Var.f;
            if (i >= em2VarArr.length) {
                break;
            }
            em2VarArr[i].setText("");
            ql2Var.f[i].B(1.0f);
            i++;
        }
        dj6 dj6Var = this.x;
        if (dj6Var.getCurrentView() != this.F) {
            dj6Var.showNext();
        }
        ql2Var.f[0].requestFocus();
        ol.B3(this.i0 == 11 ? 3.5f : 10.0f, ql2Var, new hk6(this, (byte) 7));
        hk6 hk6Var = this.u0;
        removeCallbacks(hk6Var);
        postDelayed(hk6Var, 5000L);
        this.t0 = true;
    }

    public final void y(boolean z) {
        byte b = 1;
        if (this.Q == null) {
            this.v0.y1(z, true);
            return;
        }
        if (this.T) {
            this.T = false;
            this.s.setAutoRepeat(false);
            k79 k79Var = this.R;
            k79Var.G(0);
            k79Var.O(k79Var.e[0] - 1, new hk6(this, b));
        }
    }

    public final void z(int i) {
        k79 k79Var = this.Q;
        if (k79Var == null) {
            this.v0.B1(i, true);
            return;
        }
        if (this.T) {
            return;
        }
        this.T = true;
        k79 k79Var2 = this.a;
        byte b = 0;
        if (k79Var2.b0 != k79Var2.e[0] - 1) {
            k79Var2.u0 = new mk6(this, i, b);
            return;
        }
        k79Var.u0 = new hk6(this, (byte) 3);
        n79 n79Var = this.s;
        n79Var.setAutoRepeat(false);
        k79Var.J(0, false, false);
        n79Var.setAnimation(k79Var);
        n79Var.d();
    }
}
