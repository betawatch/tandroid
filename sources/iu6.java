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
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_changePhone;
import org.telegram.tlgen.TLMethod_account_confirmPhone;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.tlgen.TLMethod_auth_cancelCode;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iu6 extends o6b implements f38 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final yj9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final vj9 T;
    public final vj9 U;
    public final vj9 V;
    public boolean W;
    public final vj9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final ro2 f;
    public int f0;
    public double g0;
    public final es6 h;
    public double h0;
    public boolean i0;
    public boolean j0;
    public String k0;
    public final byte l0;
    public int m0;
    public final TextView n;
    public int n0;
    public boolean o0;
    public String p0;
    public String q0;
    public final TextView r;
    public String r0;
    public final yj9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final gu6 w;
    public boolean w0;
    public final ns6 x;
    public final ut6 x0;
    public final gu6 y;
    public final /* synthetic */ ev6 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x04a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iu6(ev6 ev6Var, Context context, int i) {
        super(context);
        vj9 vj9Var;
        ViewGroup viewGroup;
        this.y0 = ev6Var;
        this.d0 = new Object();
        this.e0 = 60000;
        this.f0 = 15000;
        this.k0 = "";
        byte b = 0;
        this.o0 = false;
        this.p0 = "*";
        this.q0 = "";
        this.x0 = new ut6(this, (byte) 2);
        this.l0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        ax2.t(textView2, 1, 18.0f);
        textView2.setGravity(xo6.a0 ? 5 : 3);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        textView2.setGravity(49);
        byte b3 = ev6Var.J;
        String M0 = b3 != 1 ? b3 != 4 ? null : xo6.M0(2131744871, null) : xo6.M0(2131752531, null);
        if (i == 11) {
            textView2.setText(M0 == null ? xo6.M0(2131748042, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.P = imageView;
            ImageView imageView2 = new ImageView(context);
            this.Q = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, mgf.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, mgf.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.N = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(cn.M(2.0f), 1.0f);
            textView3.setText(cn.W2(xo6.M0(2131748044, null)));
            addView(textView3, mgf.t(-1, -2, 49, 36, 16, 36, 0));
            fu6 fu6Var = new fu6(this, context, b);
            this.f = fu6Var;
            LinearLayout j = dg9.j(context, 0);
            TextView textView4 = new TextView(context);
            this.M = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(cn.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, mgf.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(fu6Var, mgf.o(-2, -1));
            addView(j, mgf.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.O = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(cn.M(2.0f), 1.0f);
            textView5.setText(cn.W2(xo6.M0(2131748043, null)));
            addView(textView5, mgf.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, mgf.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, mgf.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = cn.S1() ? 0 : cn.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, mgf.e(-2, -2, 1));
                yj9 yj9Var = new yj9(context);
                this.s = yj9Var;
                vj9 vj9Var2 = new vj9(R.raw.phone_flash_call, cn.M(64.0f), cn.M(64.0f), true, null);
                this.a = vj9Var2;
                yj9Var.setAnimation(vj9Var2);
                frameLayout3.addView(yj9Var, mgf.c(64.0f, 64));
                textView2.setText(M0 == null ? xo6.M0(2131742170, null) : M0);
                linearLayout.addView(textView2, mgf.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, mgf.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    fu6 fu6Var2 = new fu6(this, context, b2);
                    this.f = fu6Var2;
                    addView(fu6Var2, mgf.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i != 3 || ev6Var.I1()) {
                    this.f.setVisibility(8);
                }
                es6 es6Var = new es6(ev6Var, context);
                this.h = es6Var;
                int i3 = l8c.C6;
                n9c.G(es6Var, i3, null);
                n9c.X(es6Var, i3, ev6Var.getResourceProvider());
                es6Var.setTextSize(1, 14.0f);
                es6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                es6Var.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                final byte b4 = 0;
                es6Var.setOnClickListener(new View.OnClickListener(this) { // from class: du6
                    public final /* synthetic */ iu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b4;
                        iu6 iu6Var = this.b;
                        switch (b5) {
                            case 0:
                                iu6Var.c(true);
                                break;
                            case 1:
                                gu6 gu6Var = iu6Var.w;
                                if (iu6Var.e0 <= 0 || iu6Var.a0 == null) {
                                    iu6Var.o0 = true;
                                    gu6Var.invalidate();
                                    n9c.X(gu6Var, l8c.C6, null);
                                    int i5 = iu6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            cn.C3(false);
                                            j38.e().n(iu6Var, j38.p4);
                                            iu6Var.i0 = false;
                                            iu6Var.s();
                                            iu6Var.o0 = false;
                                            iu6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            gu6Var.setText(xo6.M0(2131752540, null));
                                        } else {
                                            gu6Var.setText(xo6.M0(2131745130, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", iu6Var.b);
                                        bundle.putString("ephone", iu6Var.e);
                                        bundle.putString("phoneFormated", iu6Var.d);
                                        bundle.putInt("prevType", iu6Var.l0);
                                        iu6Var.q();
                                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                        tLMethod_auth_resendCode.phone_number = iu6Var.d;
                                        tLMethod_auth_resendCode.phone_code_hash = iu6Var.c;
                                        i4 = ((e) iu6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new au6(iu6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    iu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(iu6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(es6Var, mgf.t(-2, -2, 1, 0, 18, 0, 0));
                es6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.H = frameLayout4;
                gu6 gu6Var = new gu6(this, context, (byte) 0);
                this.w = gu6Var;
                n9c.G(gu6Var, i3, null);
                gu6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                gu6Var.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                gu6Var.setTextSize(1, 15.0f);
                gu6Var.setGravity(51);
                gu6Var.setOnClickListener(new View.OnClickListener(this) { // from class: du6
                    public final /* synthetic */ iu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b2;
                        iu6 iu6Var = this.b;
                        switch (b5) {
                            case 0:
                                iu6Var.c(true);
                                break;
                            case 1:
                                gu6 gu6Var2 = iu6Var.w;
                                if (iu6Var.e0 <= 0 || iu6Var.a0 == null) {
                                    iu6Var.o0 = true;
                                    gu6Var2.invalidate();
                                    n9c.X(gu6Var2, l8c.C6, null);
                                    int i5 = iu6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            cn.C3(false);
                                            j38.e().n(iu6Var, j38.p4);
                                            iu6Var.i0 = false;
                                            iu6Var.s();
                                            iu6Var.o0 = false;
                                            iu6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            gu6Var2.setText(xo6.M0(2131752540, null));
                                        } else {
                                            gu6Var2.setText(xo6.M0(2131745130, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", iu6Var.b);
                                        bundle.putString("ephone", iu6Var.e);
                                        bundle.putString("phoneFormated", iu6Var.d);
                                        bundle.putInt("prevType", iu6Var.l0);
                                        iu6Var.q();
                                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                        tLMethod_auth_resendCode.phone_number = iu6Var.d;
                                        tLMethod_auth_resendCode.phone_code_hash = iu6Var.c;
                                        i4 = ((e) iu6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new au6(iu6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    iu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(iu6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(gu6Var, mgf.e(-2, -2, 49));
                ns6 ns6Var = new ns6(context, b2);
                this.x = ns6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = zz3.e;
                    loadAnimation.setInterpolator(interpolator);
                    ns6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    ns6Var.setOutAnimation(loadAnimation2);
                    gu6 gu6Var2 = new gu6(this, context, (byte) 1);
                    this.y = gu6Var2;
                    gu6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
                    gu6Var2.setTextSize(1, 15.0f);
                    gu6Var2.setGravity(49);
                    gu6Var2.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                    frameLayout4.addView(gu6Var2, mgf.e(-1, -2, 17));
                    ns6Var.addView(frameLayout4, mgf.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = m93.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    ns6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    ns6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.J = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    int M = cn.M(6.0f);
                    int i4 = l8c.Fi;
                    int v0 = l8c.v0(null, i4, false);
                    int i5 = l8c.K9;
                    int v02 = l8c.v0(null, i5, false);
                    l4a h0 = l8c.h0(M, M, M, M, v0, v02, v02);
                    j9c M2 = n9c.M(i4);
                    j9c M3 = n9c.M(i5);
                    linearLayout2.setBackground(h0);
                    n9c.j(linearLayout2, h0, M2, M3, null);
                    final byte b5 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: du6
                        public final /* synthetic */ iu6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b52 = b5;
                            iu6 iu6Var = this.b;
                            switch (b52) {
                                case 0:
                                    iu6Var.c(true);
                                    break;
                                case 1:
                                    gu6 gu6Var22 = iu6Var.w;
                                    if (iu6Var.e0 <= 0 || iu6Var.a0 == null) {
                                        iu6Var.o0 = true;
                                        gu6Var22.invalidate();
                                        n9c.X(gu6Var22, l8c.C6, null);
                                        int i52 = iu6Var.m0;
                                        byte b6 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                cn.C3(false);
                                                j38.e().n(iu6Var, j38.p4);
                                                iu6Var.i0 = false;
                                                iu6Var.s();
                                                iu6Var.o0 = false;
                                                iu6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                gu6Var22.setText(xo6.M0(2131752540, null));
                                            } else {
                                                gu6Var22.setText(xo6.M0(2131745130, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", iu6Var.b);
                                            bundle.putString("ephone", iu6Var.e);
                                            bundle.putString("phoneFormated", iu6Var.d);
                                            bundle.putInt("prevType", iu6Var.l0);
                                            iu6Var.q();
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = iu6Var.d;
                                            tLMethod_auth_resendCode.phone_code_hash = iu6Var.c;
                                            i42 = ((e) iu6Var.y0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(tLMethod_auth_resendCode, new au6(iu6Var, bundle, b6), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        iu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(iu6Var.t0)));
                                        break;
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    ns6Var.addView(linearLayout2, mgf.c(52.0f, -1));
                    yj9 yj9Var2 = new yj9(context);
                    this.K = yj9Var2;
                    yj9Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(yj9Var2, mgf.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(xo6.M0(2131747367, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(cn.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.I = textView7;
                textView7.setText(xo6.M0(2131742204, null));
                textView7.setLineSpacing(cn.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
                ns6Var.addView(textView7, mgf.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(ns6Var, mgf.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, mgf.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(ns6Var, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                xh8.n(ns6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new r46(this, context, (byte) 12));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, mgf.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                vj9Var = new vj9(R.raw.code_laptop, cn.M(f), cn.M(f), true, null);
                this.a = vj9Var;
            } else {
                float f2 = 64;
                vj9 vj9Var3 = new vj9(R.raw.sms_incoming_info, cn.M(f2), cn.M(f2), true, null);
                this.a = vj9Var3;
                this.T = new vj9(R.raw.phone_stars_to_dots, cn.M(f2), cn.M(f2), true, null);
                this.U = new vj9(R.raw.phone_dots, cn.M(f2), cn.M(f2), true, null);
                this.V = new vj9(R.raw.phone_dots_to_stars, cn.M(f2), cn.M(f2), true, null);
                vj9Var = vj9Var3;
            }
            yj9 yj9Var3 = new yj9(context);
            this.s = yj9Var3;
            yj9Var3.setAnimation(vj9Var);
            if (i == 1 && !cn.Q1()) {
                yj9Var3.setTranslationY(-cn.M(24.0f));
            }
            frameLayout6.addView(yj9Var3, mgf.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || cn.Q1()) ? 0.0f : -cn.M(16.0f)));
            if (M0 == null) {
                M0 = xo6.M0(i == 1 ? 2131745125 : 2131745119, null);
            }
            textView2.setText(M0);
            addView(textView2, mgf.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, mgf.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i != 3) {
        }
        this.f.setVisibility(8);
        es6 es6Var2 = new es6(ev6Var, context);
        this.h = es6Var2;
        int i32 = l8c.C6;
        n9c.G(es6Var2, i32, null);
        n9c.X(es6Var2, i32, ev6Var.getResourceProvider());
        es6Var2.setTextSize(1, 14.0f);
        es6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        es6Var2.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
        final byte b42 = 0;
        es6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: du6
            public final /* synthetic */ iu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b42;
                iu6 iu6Var = this.b;
                switch (b52) {
                    case 0:
                        iu6Var.c(true);
                        break;
                    case 1:
                        gu6 gu6Var22 = iu6Var.w;
                        if (iu6Var.e0 <= 0 || iu6Var.a0 == null) {
                            iu6Var.o0 = true;
                            gu6Var22.invalidate();
                            n9c.X(gu6Var22, l8c.C6, null);
                            int i52 = iu6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    cn.C3(false);
                                    j38.e().n(iu6Var, j38.p4);
                                    iu6Var.i0 = false;
                                    iu6Var.s();
                                    iu6Var.o0 = false;
                                    iu6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    gu6Var22.setText(xo6.M0(2131752540, null));
                                } else {
                                    gu6Var22.setText(xo6.M0(2131745130, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", iu6Var.b);
                                bundle.putString("ephone", iu6Var.e);
                                bundle.putString("phoneFormated", iu6Var.d);
                                bundle.putInt("prevType", iu6Var.l0);
                                iu6Var.q();
                                TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                tLMethod_auth_resendCode.phone_number = iu6Var.d;
                                tLMethod_auth_resendCode.phone_code_hash = iu6Var.c;
                                i42 = ((e) iu6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tLMethod_auth_resendCode, new au6(iu6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            iu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(iu6Var.t0)));
                            break;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(es6Var2, mgf.t(-2, -2, 1, 0, 18, 0, 0));
        es6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.H = frameLayout42;
        gu6 gu6Var3 = new gu6(this, context, (byte) 0);
        this.w = gu6Var3;
        n9c.G(gu6Var3, i32, null);
        gu6Var3.setLineSpacing(cn.M(2.0f), 1.0f);
        gu6Var3.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
        gu6Var3.setTextSize(1, 15.0f);
        gu6Var3.setGravity(51);
        gu6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: du6
            public final /* synthetic */ iu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b2;
                iu6 iu6Var = this.b;
                switch (b52) {
                    case 0:
                        iu6Var.c(true);
                        break;
                    case 1:
                        gu6 gu6Var22 = iu6Var.w;
                        if (iu6Var.e0 <= 0 || iu6Var.a0 == null) {
                            iu6Var.o0 = true;
                            gu6Var22.invalidate();
                            n9c.X(gu6Var22, l8c.C6, null);
                            int i52 = iu6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    cn.C3(false);
                                    j38.e().n(iu6Var, j38.p4);
                                    iu6Var.i0 = false;
                                    iu6Var.s();
                                    iu6Var.o0 = false;
                                    iu6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    gu6Var22.setText(xo6.M0(2131752540, null));
                                } else {
                                    gu6Var22.setText(xo6.M0(2131745130, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", iu6Var.b);
                                bundle.putString("ephone", iu6Var.e);
                                bundle.putString("phoneFormated", iu6Var.d);
                                bundle.putInt("prevType", iu6Var.l0);
                                iu6Var.q();
                                TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                tLMethod_auth_resendCode.phone_number = iu6Var.d;
                                tLMethod_auth_resendCode.phone_code_hash = iu6Var.c;
                                i42 = ((e) iu6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tLMethod_auth_resendCode, new au6(iu6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            iu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(iu6Var.t0)));
                            break;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(gu6Var3, mgf.e(-2, -2, 49));
        ns6 ns6Var2 = new ns6(context, b2);
        this.x = ns6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.I = textView72;
        textView72.setText(xo6.M0(2131742204, null));
        textView72.setLineSpacing(cn.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        ns6Var2.addView(textView72, mgf.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        xh8.n(ns6Var2);
        if (i == 15) {
        }
    }

    public static void p(vj9 vj9Var) {
        if (vj9Var != null) {
            vj9Var.M(l8c.v0(null, l8c.J9, false), "Bubble");
            int i = l8c.A6;
            vj9Var.M(l8c.v0(null, i, false), "Phone");
            vj9Var.M(l8c.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        gu6 gu6Var = this.y;
        if (gu6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (gu6Var.getAlpha() != f) {
                gu6Var.animate().cancel();
                gu6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // o6b
    public final boolean a() {
        return (this.l0 == 3 || this.y0.I1()) ? false : true;
    }

    @Override // o6b
    public final boolean b() {
        return true;
    }

    @Override // o6b
    public final boolean c(boolean z) {
        int i;
        ev6 ev6Var = this.y0;
        byte b = 0;
        if (ev6Var.J != 0) {
            ev6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            ev6Var.a2(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
            String M0 = xo6.M0(2131751186, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(xo6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(xo6.M0(2131751964, null), null);
            alertDialog$Builder.g(xo6.M0(2131751258, null), new wt6(this, b));
            ev6Var.showDialog(efVar);
            return false;
        }
        this.j0 = false;
        y(true);
        TLMethod_auth_cancelCode tLMethod_auth_cancelCode = new TLMethod_auth_cancelCode();
        tLMethod_auth_cancelCode.phone_number = this.d;
        tLMethod_auth_cancelCode.phone_code_hash = this.c;
        i = ((e) ev6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_cancelCode, new lj2(b), 10);
        t();
        s();
        this.L = null;
        int i3 = j38.p4;
        byte b2 = this.l0;
        if (b2 == 15) {
            j38.e().n(this, i3);
        } else if (b2 == 2) {
            cn.C3(false);
            j38.e().n(this, i3);
        } else if (b2 == 3) {
            cn.B3(false);
            j38.e().n(this, j38.q4);
        }
        this.i0 = false;
        return true;
    }

    @Override // o6b
    public final void d() {
        this.j0 = false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            ro2 ro2Var = this.f;
            if (ro2Var.f != null) {
                if (i == j38.p4) {
                    ro2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == j38.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (cn.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            cn.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        yxa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // o6b
    public final void e() {
        int i = j38.p4;
        byte b = this.l0;
        if (b == 15) {
            j38.e().n(this, i);
        } else if (b == 2) {
            cn.C3(false);
            j38.e().n(this, i);
        } else if (b == 3) {
            cn.B3(false);
            j38.e().n(this, j38.q4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override // o6b
    public final void g() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 == 0 || (bundle = this.L) == null) {
            return;
        }
        bundle.putInt("timeout", this.e0);
    }

    @Override // o6b
    public String getHeaderName() {
        byte b = this.l0;
        return (b == 3 || b == 11) ? this.b : xo6.M0(2131742170, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o6b
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = j38.p4;
        int i6 = this.y0.a;
        boolean z = this.j0;
        if (i6 != 11) {
            if (z) {
                return;
            }
            if ((i6 < 1 || i6 > 4) && i6 != 15) {
                return;
            }
        } else if (z) {
            return;
        }
        if (str == null) {
            str = this.f.getCode();
        }
        String str2 = str;
        boolean isEmpty = TextUtils.isEmpty(str2);
        ev6 ev6Var = this.y0;
        byte b = 0;
        if (isEmpty) {
            ev6.U1(this.f, false);
            return;
        }
        int i7 = ev6Var.a;
        if (i7 < 1 || i7 > 4 || !this.f.e) {
            if (!ev6Var.I1() || str2.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b2 = this.l0;
                if (b2 == 15) {
                    j38.e().n(this, i5);
                } else if (b2 == 2) {
                    cn.C3(false);
                    j38.e().n(this, i5);
                } else if (b2 == 3) {
                    j38.e().n(this, j38.q4);
                }
                this.i0 = false;
                ev6 ev6Var2 = this.y0;
                byte b3 = ev6Var2.J;
                byte b4 = 22;
                if (b3 == 1) {
                    this.d = ev6Var2.K;
                    TLMethod_account_confirmPhone tLMethod_account_confirmPhone = new TLMethod_account_confirmPhone();
                    tLMethod_account_confirmPhone.phone_code = str2;
                    tLMethod_account_confirmPhone.phone_code_hash = this.c;
                    t();
                    ro2 ro2Var = this.f;
                    ro2Var.e = true;
                    ep2[] ep2VarArr = ro2Var.f;
                    int length = ep2VarArr.length;
                    while (b < length) {
                        ep2VarArr[b].C(0.0f);
                        b++;
                    }
                    i = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmPhone, new q34(this, tLMethod_account_confirmPhone, b4), 2));
                    return;
                }
                if (b3 == 2) {
                    TLMethod_account_changePhone tLMethod_account_changePhone = new TLMethod_account_changePhone();
                    tLMethod_account_changePhone.phone_number = this.d;
                    tLMethod_account_changePhone.phone_code = str2;
                    tLMethod_account_changePhone.phone_code_hash = this.c;
                    t();
                    ro2 ro2Var2 = this.f;
                    ro2Var2.e = true;
                    for (ep2 ep2Var : ro2Var2.f) {
                        ep2Var.C(0.0f);
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_changePhone, new uk5(this, (byte) 6), 2));
                    this.y0.b2(true, true);
                    return;
                }
                if (b3 == 4) {
                    this.d = ev6Var2.K;
                    t();
                    ro2 ro2Var3 = this.f;
                    ro2Var3.e = true;
                    for (ep2 ep2Var2 : ro2Var3.f) {
                        ep2Var2.C(0.0f);
                    }
                    String str3 = str2.equals(SmsReceiver.e) ? CallAudioDevice.NAME_AUTO : "manual";
                    int i8 = SmsReceiver.a;
                    i3 = ((e) this.y0).currentAccount;
                    Utilities.d.b(new fl7((Object) k4b.n(i3), (Object) this.c, (Object) str2, i8, (Object) new o(this, str2, str3, b4), (byte) 27));
                    return;
                }
                TLMethod_auth_signIn tLMethod_auth_signIn = new TLMethod_auth_signIn();
                tLMethod_auth_signIn.phone_number = this.d;
                tLMethod_auth_signIn.phone_code = str2;
                tLMethod_auth_signIn.phone_code_hash = this.c;
                tLMethod_auth_signIn.auto_code_entry = this.l0 == 2 && str2.equals(SmsReceiver.e);
                t();
                ro2 ro2Var4 = this.f;
                ro2Var4.e = true;
                for (ep2 ep2Var3 : ro2Var4.f) {
                    ep2Var3.C(0.0f);
                }
                i4 = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_signIn, new vt6(this, tLMethod_auth_signIn, b), 10));
                this.y0.b2(true, true);
            }
        }
    }

    @Override // o6b
    public final void j() {
        byte b = 0;
        vj9 vj9Var = this.a;
        if (vj9Var != null) {
            vj9Var.I(0);
        }
        cn.h3(new ut6(this, b), ev6.G0);
    }

    @Override // o6b
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.l0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.L = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.r0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            ro2 ro2Var = this.f;
            if (ro2Var.f != null) {
                ro2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.e0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.c0 = i2;
        }
    }

    @Override // o6b
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.l0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.r0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.L != null) {
            bundle.putBundle(dg9.m(b, "smsview_params_"), this.L);
        }
        int i = this.e0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.c0;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x0564, code lost:
    
        if (r3 == 16) goto L234;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x063b  */
    @Override // o6b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        byte b;
        String W2;
        SpannableStringBuilder W22;
        byte b2;
        byte b3;
        String str;
        String string;
        String str2;
        int i;
        int i2 = j38.p4;
        byte b4 = 2;
        byte b5 = 0;
        String str3 = null;
        if (bundle == null) {
            if (this.u0 == null || this.v0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            gu6 gu6Var = this.y;
            if (gu6Var != null) {
                gu6Var.setVisibility(0);
                n9c.X(this.y, l8c.C6, null);
                int i3 = this.m0;
                this.y.setText(cn.I2(xo6.M0(i3 == 17 ? 2131745608 : i3 == 16 ? 2131745606 : 2131745607, null), true, cn.M(1.0f), cn.M(1.0f)));
                return;
            }
            return;
        }
        this.i0 = true;
        byte b6 = this.l0;
        if (b6 == 15) {
            j38.e().a(this, i2);
        } else if (b6 == 2) {
            cn.C3(true);
            j38.e().a(this, i2);
        } else if (b6 == 3) {
            cn.B3(true);
            j38.e().a(this, j38.q4);
            if (z) {
                cn.g3(new xs3((byte) 29));
            }
        }
        this.L = bundle;
        this.b = bundle.getString("phone");
        this.e = bundle.getString("ephone");
        this.d = bundle.getString("phoneFormated");
        this.c = bundle.getString("phoneHash");
        this.e0 = bundle.getInt("timeout");
        this.c0 = (int) (System.currentTimeMillis() / 1000);
        this.m0 = bundle.getInt("nextType");
        this.p0 = bundle.getString("pattern");
        this.q0 = bundle.getString("prefix");
        this.s0 = bundle.getInt("length");
        this.n0 = bundle.getInt("prevType", 0);
        if (this.s0 == 0) {
            this.s0 = 5;
        }
        this.t0 = bundle.getString("url");
        this.u0 = null;
        this.v0 = null;
        this.f.b(this.s0, this.l0);
        boolean I1 = this.y0.I1();
        ep2[] ep2VarArr = this.f.f;
        int length = ep2VarArr.length;
        int i4 = 0;
        while (i4 < length) {
            ep2 ep2Var = ep2VarArr[i4];
            ep2Var.setShowSoftInputOnFocusCompat(!I1 && (!a() || cn.E1()));
            if (I1) {
                ep2Var.setFocusable(false);
            }
            ep2Var.addTextChangedListener(new os6(this, b4));
            ep2Var.setOnFocusChangeListener(new qv0(this, (byte) 12));
            i4++;
            b4 = 2;
        }
        int i5 = this.n0;
        es6 es6Var = this.h;
        if (i5 == 17) {
            es6Var.setVisibility(0);
            this.h.setText(cn.I2(xo6.M0(2131753708, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else if (i5 == 16) {
            es6Var.setVisibility(0);
            this.h.setText(cn.I2(xo6.M0(2131753707, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else {
            es6Var.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        String f = ao8.g().f(this.b);
        ev6 ev6Var = this.y0;
        if (ev6Var.J == 1) {
            W22 = new SpannableStringBuilder(cn.W2(xo6.a0("CancelAccountResetInfo2", null, 2131752530, ao8.g().f("+" + f))));
            int indexOf = TextUtils.indexOf((CharSequence) W22, '*');
            int lastIndexOf = TextUtils.lastIndexOf(W22, '*');
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                this.n.setMovementMethod(new ym(b5));
                W22.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                W22.replace(indexOf, indexOf + 1, (CharSequence) "");
                W22.setSpan(new ltc("tg://settings/change_number", (c7c) null), indexOf, lastIndexOf - 1, 33);
            }
        } else if (ev6Var.I1() && this.l0 == 2) {
            W22 = cn.W2(xo6.a0(null, null, 2131744848, xo6.a(f)));
        } else {
            byte b7 = this.l0;
            if (b7 == 1) {
                W22 = cn.W2(xo6.a0("SentAppCodeWithPhone", null, 2131745124, xo6.a(f)));
            } else {
                if (b7 != 2) {
                    b = 4;
                    W2 = b7 == 3 ? cn.W2(xo6.a0("SentCallCode", null, 2131745123, xo6.a(f))) : b7 == 4 ? cn.W2(xo6.a0("SentCallOnly", null, 2131745122, xo6.a(f))) : b7 == 15 ? cn.W2(xo6.a0("SentFragmentCode", null, 2131745121, xo6.a(f))) : "";
                    this.n.setText(W2);
                    b2 = this.l0;
                    if (b2 != 15) {
                        if (b2 == 1) {
                            int i6 = this.m0;
                            if (i6 == 3 || i6 == b || i6 == 11) {
                                this.y.setText(xo6.M0(2131751367, null));
                            } else {
                                gu6 gu6Var2 = this.y;
                                if (i6 == 15) {
                                    gu6Var2.setText(xo6.M0(2131751370, null));
                                } else if (i6 == 0) {
                                    gu6Var2.setText(xo6.M0(2131751372, null));
                                } else {
                                    gu6Var2.setText(xo6.M0(2131751366, null));
                                }
                            }
                        } else {
                            this.y.setText(xo6.M0(2131751372, null));
                        }
                        if (this.y0.J == b) {
                            this.y.setText(xo6.M0(2131744861, null));
                        }
                    }
                    if (!this.y0.I1()) {
                        cn.x1(this.f.f[0]);
                    } else if (this.l0 != 3) {
                        this.y0.d2(this.f.f[0]);
                        this.f.f[0].requestFocus();
                    } else {
                        cn.x1(this.f.f[0]);
                    }
                    t();
                    s();
                    this.g0 = System.currentTimeMillis();
                    b3 = this.l0;
                    if (b3 != 1) {
                        setProblemTextVisible(true);
                        this.w.setVisibility(8);
                        gu6 gu6Var3 = this.y;
                        if (gu6Var3 != null) {
                            gu6Var3.setVisibility(0);
                        }
                    } else if (b3 == 3) {
                        int i7 = this.m0;
                        if (i7 == b || i7 == 2 || i7 == 17 || i7 == 16) {
                            str2 = "SmsAvailableIn";
                            i = 2131744821;
                        } else {
                            str2 = "SmsAvailableIn";
                            i = 2131744821;
                            if (i7 != 11) {
                                this.w.setVisibility(8);
                                if (z) {
                                    String str4 = this.p0;
                                    try {
                                        Cursor query = a.b.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date"}, "type IN (3,1,5)", null, Build.VERSION.SDK_INT >= 26 ? "date DESC" : "date DESC LIMIT 5");
                                        while (true) {
                                            try {
                                                if (!query.moveToNext()) {
                                                    query.close();
                                                    break;
                                                }
                                                String string2 = query.getString(0);
                                                long j = query.getLong(1);
                                                if (g41.a) {
                                                    tk4.d("number = " + string2);
                                                }
                                                if (Math.abs(System.currentTimeMillis() - j) < 3600000 && cn.x(str4, string2)) {
                                                    query.close();
                                                    str3 = string2;
                                                    break;
                                                }
                                            } finally {
                                            }
                                        }
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                }
                                if (str3 == null) {
                                    h(str3);
                                } else {
                                    String str5 = this.r0;
                                    if (str5 != null) {
                                        h(str5);
                                    } else {
                                        int i8 = this.m0;
                                        if (i8 == b || i8 == 2 || i8 == 17 || i8 == 16 || i8 == 11) {
                                            r();
                                        }
                                    }
                                }
                            }
                        }
                        setProblemTextVisible(false);
                        this.w.setVisibility(0);
                        this.y.setVisibility(8);
                        int i9 = this.m0;
                        if (i9 == b || i9 == 11) {
                            this.w.setText(xo6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                        } else if (i9 == 2 || i9 == 17 || i9 == 16) {
                            this.w.setText(xo6.a0(str2, null, i, 1, 0));
                        }
                        if (z) {
                        }
                        if (str3 == null) {
                        }
                    } else {
                        if (b3 == 2) {
                            int i10 = this.m0;
                            if (i10 == 2 || i10 == 17 || i10 == 16 || i10 == b || i10 == 3) {
                                if (i10 == 2 || i10 == 17 || i10 == 16) {
                                    this.w.setText(xo6.a0("SmsAvailableIn", null, 2131744821, 1, 0));
                                } else {
                                    this.w.setText(xo6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                                }
                                setProblemTextVisible(this.e0 < 1000);
                                this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                                gu6 gu6Var4 = this.y;
                                if (gu6Var4 != null) {
                                    gu6Var4.setVisibility(this.e0 < 1000 ? 0 : 8);
                                }
                                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                                String string3 = sharedPreferences.getString("sms_hash", null);
                                if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                                    if (string.contains(string3 + "|") && !this.y0.y) {
                                        str = string.substring(string.indexOf(j38.H1) + 1);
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
                                b = 4;
                            }
                        }
                        if (b3 == b) {
                            int i11 = this.m0;
                            int i12 = (i11 == 2 || i11 == 17 || i11 == 11) ? 16 : 16;
                            if (i11 == 2 || i11 == 17 || i11 == i12) {
                                this.w.setText(xo6.a0("SmsAvailableIn", null, 2131744821, 1, 0));
                            } else {
                                this.w.setText(xo6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                            }
                            setProblemTextVisible(this.e0 < 1000);
                            this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                            gu6 gu6Var5 = this.y;
                            if (gu6Var5 != null) {
                                gu6Var5.setVisibility(this.e0 < 1000 ? 0 : 8);
                            }
                            r();
                        }
                        if (b3 == 11) {
                            int i13 = this.m0;
                            if (i13 == 4 || i13 == 2 || i13 == 17 || i13 == 16 || i13 == 11) {
                                setProblemTextVisible(false);
                                this.w.setVisibility(0);
                                this.y.setVisibility(8);
                                int i14 = this.m0;
                                if (i14 == 4 || i14 == 11) {
                                    this.w.setText(xo6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                                } else if (i14 == 2 || i14 == 17 || i14 == 16) {
                                    this.w.setText(xo6.a0("SmsAvailableIn", null, 2131744821, 1, 0));
                                }
                                r();
                            }
                        } else {
                            this.w.setVisibility(8);
                            gu6 gu6Var6 = this.y;
                            if (gu6Var6 != null) {
                                gu6Var6.setVisibility(0);
                            }
                            setProblemTextVisible(false);
                            q();
                        }
                    }
                    if (this.l0 != 11) {
                        String str6 = this.q0;
                        for (int i15 = 0; i15 < this.s0; i15++) {
                            str6 = rl4.q(str6, "0");
                        }
                        String f2 = ao8.g().f("+" + str6);
                        for (int i16 = 0; i16 < this.s0; i16++) {
                            int lastIndexOf2 = f2.lastIndexOf("0");
                            if (lastIndexOf2 >= 0) {
                                f2 = f2.substring(0, lastIndexOf2);
                            }
                        }
                        this.M.setText(f2.replaceAll("\\)", "").replaceAll("\\(", ""));
                        return;
                    }
                    return;
                }
                W22 = cn.W2(xo6.a0("SentSmsCode", null, 2131745120, xo6.a(f)));
            }
        }
        W2 = W22;
        b = 4;
        this.n.setText(W2);
        b2 = this.l0;
        if (b2 != 15) {
        }
        if (!this.y0.I1()) {
        }
        t();
        s();
        this.g0 = System.currentTimeMillis();
        b3 = this.l0;
        if (b3 != 1) {
        }
        if (this.l0 != 11) {
        }
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ro2 ro2Var = this.f;
            if (i >= ro2Var.f.length) {
                ro2Var.postDelayed(new kt6((Object) this, (Object) runnable, (byte) 5), (r2.length * 75) + 400);
                return;
            } else {
                ro2Var.postDelayed(new bu6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ep2[] ep2VarArr;
        super.onConfigurationChanged(configuration);
        ro2 ro2Var = this.f;
        if (ro2Var == null || (ep2VarArr = ro2Var.f) == null) {
            return;
        }
        for (ep2 ep2Var : ep2VarArr) {
            ep2Var.setShowSoftInputOnFocusCompat(!a() || cn.E1());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.x0);
    }

    public final void q() {
        if (this.b0 != null) {
            return;
        }
        this.f0 = 15000;
        int i = this.e0;
        if (i > 15000) {
            this.f0 = i;
        }
        this.b0 = new Timer();
        this.h0 = System.currentTimeMillis();
        this.b0.schedule(new hu6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = l8c.x6;
        gu6 gu6Var = this.w;
        n9c.X(gu6Var, i, null);
        gu6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new hu6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.d0) {
                Timer timer = this.b0;
                if (timer != null) {
                    timer.cancel();
                    this.b0 = null;
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void t() {
        gu6 gu6Var = this.w;
        int i = l8c.x6;
        n9c.X(gu6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.d0) {
                Timer timer = this.a0;
                if (timer != null) {
                    timer.cancel();
                    this.a0 = null;
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
            sb.append(this.y0.e ? " #paidauth" : "");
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
                tk4.g(e, true);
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
                    tk4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = cn.a;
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
                    sb2.append((int) g41.d);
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
                    sb2.append(!this.y0.e ? "no_otp" : "no_otp_paid");
                    sb2.append("\n");
                    if (!TextUtils.isEmpty(this.k0)) {
                        sb2.append("Error: ");
                        sb2.append(this.k0);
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
            sb2.append((int) g41.d);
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
            sb2.append(!this.y0.e ? "no_otp" : "no_otp_paid");
            sb2.append("\n");
            if (!TextUtils.isEmpty(this.k0)) {
            }
            sb2.append("\n\n================================================\n");
            sb2.append("WRITE YOUR COMMENT HERE:\n");
            sb2.append("\n");
            sb2.append("\n");
            intent.putExtra("android.intent.extra.TEXT", sb2.toString());
            getContext().startActivity(Intent.createChooser(intent, "Send email..."));
        } catch (Exception unused2) {
            this.y0.P1(xo6.M0(R.string.AppName, null), xo6.M0(2131747765, "NoMailInstalled"));
        }
    }

    @Override // o6b
    public final void updateColors() {
        int v0 = l8c.v0(null, this.y0.J == 1 ? l8c.A6 : l8c.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(l8c.v0(null, l8c.J9, false));
        int i = l8c.A6;
        this.r.setTextColor(l8c.v0(null, i, false));
        byte b = this.l0;
        if (b == 11) {
            int i2 = l8c.s6;
            this.N.setTextColor(l8c.v0(null, i2, false));
            this.O.setTextColor(l8c.v0(null, i2, false));
            int v02 = l8c.v0(null, l8c.f6, false);
            int i3 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ev6.B1(this.P, v02, i3, mode);
            this.R = v02;
            int v03 = l8c.v0(null, i, false);
            ev6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(l8c.v0(null, i, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        ro2 ro2Var = this.f;
        if (ro2Var != null) {
            ro2Var.invalidate();
        }
        gu6 gu6Var = this.w;
        Integer num = (Integer) gu6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(l8c.x6);
        }
        gu6Var.setTextColor(l8c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(l8c.v0(null, l8c.k6, false));
        }
        this.I.setTextColor(l8c.v0(null, l8c.k7, false));
    }

    public final void v() {
        int i;
        if (this.j0 || this.o0) {
            return;
        }
        ev6 ev6Var = this.y0;
        if (ev6Var.x0) {
            return;
        }
        this.o0 = true;
        this.w.invalidate();
        this.y.invalidate();
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.b);
        bundle.putString("ephone", this.e);
        bundle.putString("phoneFormated", this.d);
        bundle.putInt("prevType", this.l0);
        this.j0 = true;
        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
        tLMethod_auth_resendCode.phone_number = this.d;
        tLMethod_auth_resendCode.phone_code_hash = this.c;
        i = ((e) ev6Var).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new au6(this, bundle, (byte) 1), 10));
    }

    public final void w(String str, TL_account.inputSimInfo inputsiminfo, TL_account.inputSimStatus inputsimstatus, String str2, boolean z) {
        int i;
        TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = new TLMethod_account_confirmSimBind();
        tLMethod_account_confirmSimBind.phone_code = str;
        tLMethod_account_confirmSimBind.phone_code_hash = this.c;
        tLMethod_account_confirmSimBind.sim = inputsiminfo;
        tLMethod_account_confirmSimBind.status = inputsimstatus;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmSimBind, new xt6(this, inputsimstatus, inputsiminfo, str2, z, str, tLMethod_account_confirmSimBind), 2));
    }

    public final void x() {
        ro2 ro2Var = this.f;
        try {
            ro2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            ep2[] ep2VarArr = ro2Var.f;
            if (i >= ep2VarArr.length) {
                break;
            }
            ep2VarArr[i].setText("");
            ro2Var.f[i].B(1.0f);
            i++;
        }
        ns6 ns6Var = this.x;
        if (ns6Var.getCurrentView() != this.I) {
            ns6Var.showNext();
        }
        ro2Var.f[0].requestFocus();
        cn.E3(this.l0 == 11 ? 3.5f : 10.0f, ro2Var, new ut6(this, (byte) 7));
        ut6 ut6Var = this.x0;
        removeCallbacks(ut6Var);
        postDelayed(ut6Var, 5000L);
        this.w0 = true;
    }

    public final void y(boolean z) {
        byte b = 1;
        if (this.T == null) {
            this.y0.O1(z, true);
            return;
        }
        if (this.W) {
            this.W = false;
            this.s.setAutoRepeat(false);
            vj9 vj9Var = this.U;
            vj9Var.G(0);
            vj9Var.O(vj9Var.e[0] - 1, new ut6(this, b));
        }
    }

    public final void z(int i) {
        vj9 vj9Var = this.T;
        if (vj9Var == null) {
            this.y0.R1(i, true);
            return;
        }
        if (this.W) {
            return;
        }
        this.W = true;
        vj9 vj9Var2 = this.a;
        byte b = 0;
        if (vj9Var2.e0 != vj9Var2.e[0] - 1) {
            vj9Var2.v0 = new bu6(this, i, b);
            return;
        }
        vj9Var.v0 = new ut6(this, (byte) 3);
        yj9 yj9Var = this.s;
        yj9Var.setAutoRepeat(false);
        vj9Var.J(0, false, false);
        yj9Var.setAnimation(vj9Var);
        yj9Var.d();
    }
}
