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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class au6 extends i5b implements m28 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final ti9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final qi9 T;
    public final qi9 U;
    public final qi9 V;
    public boolean W;
    public final qi9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final io2 f;
    public int f0;
    public double g0;
    public final vr6 h;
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
    public final ti9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final yt6 w;
    public boolean w0;
    public final fs6 x;
    public final lt6 x0;
    public final yt6 y;
    public final /* synthetic */ vu6 y0;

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
    public au6(vu6 vu6Var, Context context, int i) {
        super(context);
        qi9 qi9Var;
        ViewGroup viewGroup;
        this.y0 = vu6Var;
        this.d0 = new Object();
        this.e0 = 60000;
        this.f0 = 15000;
        this.k0 = "";
        byte b = 0;
        this.o0 = false;
        this.p0 = "*";
        this.q0 = "";
        this.x0 = new lt6(this, (byte) 2);
        this.l0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        rw2.t(textView2, 1, 18.0f);
        textView2.setGravity(oo6.a0 ? 5 : 3);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        textView2.setGravity(49);
        byte b3 = vu6Var.J;
        String M0 = b3 != 1 ? b3 != 4 ? null : oo6.M0(2131744874, null) : oo6.M0(2131752531, null);
        if (i == 11) {
            textView2.setText(M0 == null ? oo6.M0(2131748045, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.P = imageView;
            ImageView imageView2 = new ImageView(context);
            this.Q = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, hyg.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, hyg.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.N = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(an.M(2.0f), 1.0f);
            textView3.setText(an.X2(oo6.M0(2131748047, null)));
            addView(textView3, hyg.t(-1, -2, 49, 36, 16, 36, 0));
            xt6 xt6Var = new xt6(this, context, b);
            this.f = xt6Var;
            LinearLayout j = dd9.j(context, 0);
            TextView textView4 = new TextView(context);
            this.M = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(an.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, hyg.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(xt6Var, hyg.o(-2, -1));
            addView(j, hyg.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.O = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(an.M(2.0f), 1.0f);
            textView5.setText(an.X2(oo6.M0(2131748046, null)));
            addView(textView5, hyg.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, hyg.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, hyg.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = an.S1() ? 0 : an.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, hyg.e(-2, -2, 1));
                ti9 ti9Var = new ti9(context);
                this.s = ti9Var;
                qi9 qi9Var2 = new qi9(R.raw.phone_flash_call, an.M(64.0f), an.M(64.0f), true, null);
                this.a = qi9Var2;
                ti9Var.setAnimation(qi9Var2);
                frameLayout3.addView(ti9Var, hyg.c(64.0f, 64));
                textView2.setText(M0 == null ? oo6.M0(2131742173, null) : M0);
                linearLayout.addView(textView2, hyg.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, hyg.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    xt6 xt6Var2 = new xt6(this, context, b2);
                    this.f = xt6Var2;
                    addView(xt6Var2, hyg.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i != 3 || vu6Var.I1()) {
                    this.f.setVisibility(8);
                }
                vr6 vr6Var = new vr6(vu6Var, context);
                this.h = vr6Var;
                int i3 = fqd.C6;
                hrd.G(vr6Var, i3, null);
                hrd.X(vr6Var, i3, vu6Var.getResourceProvider());
                vr6Var.setTextSize(1, 14.0f);
                vr6Var.setLineSpacing(an.M(2.0f), 1.0f);
                vr6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                final byte b4 = 0;
                vr6Var.setOnClickListener(new View.OnClickListener(this) { // from class: vt6
                    public final /* synthetic */ au6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b4;
                        au6 au6Var = this.b;
                        switch (b5) {
                            case 0:
                                au6Var.c(true);
                                break;
                            case 1:
                                yt6 yt6Var = au6Var.w;
                                if (au6Var.e0 <= 0 || au6Var.a0 == null) {
                                    au6Var.o0 = true;
                                    yt6Var.invalidate();
                                    hrd.X(yt6Var, fqd.C6, null);
                                    int i5 = au6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            an.D3(false);
                                            q28.e().n(au6Var, q28.p4);
                                            au6Var.i0 = false;
                                            au6Var.s();
                                            au6Var.o0 = false;
                                            au6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            yt6Var.setText(oo6.M0(2131752540, null));
                                        } else {
                                            yt6Var.setText(oo6.M0(2131745133, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", au6Var.b);
                                        bundle.putString("ephone", au6Var.e);
                                        bundle.putString("phoneFormated", au6Var.d);
                                        bundle.putInt("prevType", au6Var.l0);
                                        au6Var.q();
                                        lvc lvcVar = new lvc();
                                        lvcVar.phone_number = au6Var.d;
                                        lvcVar.phone_code_hash = au6Var.c;
                                        i4 = ((e) au6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new st6(au6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    au6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(au6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(vr6Var, hyg.t(-2, -2, 1, 0, 18, 0, 0));
                vr6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.H = frameLayout4;
                yt6 yt6Var = new yt6(this, context, (byte) 0);
                this.w = yt6Var;
                hrd.G(yt6Var, i3, null);
                yt6Var.setLineSpacing(an.M(2.0f), 1.0f);
                yt6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                yt6Var.setTextSize(1, 15.0f);
                yt6Var.setGravity(51);
                yt6Var.setOnClickListener(new View.OnClickListener(this) { // from class: vt6
                    public final /* synthetic */ au6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b2;
                        au6 au6Var = this.b;
                        switch (b5) {
                            case 0:
                                au6Var.c(true);
                                break;
                            case 1:
                                yt6 yt6Var2 = au6Var.w;
                                if (au6Var.e0 <= 0 || au6Var.a0 == null) {
                                    au6Var.o0 = true;
                                    yt6Var2.invalidate();
                                    hrd.X(yt6Var2, fqd.C6, null);
                                    int i5 = au6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            an.D3(false);
                                            q28.e().n(au6Var, q28.p4);
                                            au6Var.i0 = false;
                                            au6Var.s();
                                            au6Var.o0 = false;
                                            au6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            yt6Var2.setText(oo6.M0(2131752540, null));
                                        } else {
                                            yt6Var2.setText(oo6.M0(2131745133, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", au6Var.b);
                                        bundle.putString("ephone", au6Var.e);
                                        bundle.putString("phoneFormated", au6Var.d);
                                        bundle.putInt("prevType", au6Var.l0);
                                        au6Var.q();
                                        lvc lvcVar = new lvc();
                                        lvcVar.phone_number = au6Var.d;
                                        lvcVar.phone_code_hash = au6Var.c;
                                        i4 = ((e) au6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new st6(au6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    au6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(au6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(yt6Var, hyg.e(-2, -2, 49));
                fs6 fs6Var = new fs6(context, b2);
                this.x = fs6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = sz3.e;
                    loadAnimation.setInterpolator(interpolator);
                    fs6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    fs6Var.setOutAnimation(loadAnimation2);
                    yt6 yt6Var2 = new yt6(this, context, (byte) 1);
                    this.y = yt6Var2;
                    yt6Var2.setLineSpacing(an.M(2.0f), 1.0f);
                    yt6Var2.setTextSize(1, 15.0f);
                    yt6Var2.setGravity(49);
                    yt6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                    frameLayout4.addView(yt6Var2, hyg.e(-1, -2, 17));
                    fs6Var.addView(frameLayout4, hyg.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = c93.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    fs6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    fs6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.J = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    int M = an.M(6.0f);
                    int i4 = fqd.Fi;
                    int v0 = fqd.v0(null, i4, false);
                    int i5 = fqd.K9;
                    int v02 = fqd.v0(null, i5, false);
                    f3a h0 = fqd.h0(M, M, M, M, v0, v02, v02);
                    drd M2 = hrd.M(i4);
                    drd M3 = hrd.M(i5);
                    linearLayout2.setBackground(h0);
                    hrd.j(linearLayout2, h0, M2, M3, null);
                    final byte b5 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: vt6
                        public final /* synthetic */ au6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b52 = b5;
                            au6 au6Var = this.b;
                            switch (b52) {
                                case 0:
                                    au6Var.c(true);
                                    break;
                                case 1:
                                    yt6 yt6Var22 = au6Var.w;
                                    if (au6Var.e0 <= 0 || au6Var.a0 == null) {
                                        au6Var.o0 = true;
                                        yt6Var22.invalidate();
                                        hrd.X(yt6Var22, fqd.C6, null);
                                        int i52 = au6Var.m0;
                                        byte b6 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                an.D3(false);
                                                q28.e().n(au6Var, q28.p4);
                                                au6Var.i0 = false;
                                                au6Var.s();
                                                au6Var.o0 = false;
                                                au6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                yt6Var22.setText(oo6.M0(2131752540, null));
                                            } else {
                                                yt6Var22.setText(oo6.M0(2131745133, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", au6Var.b);
                                            bundle.putString("ephone", au6Var.e);
                                            bundle.putString("phoneFormated", au6Var.d);
                                            bundle.putInt("prevType", au6Var.l0);
                                            au6Var.q();
                                            lvc lvcVar = new lvc();
                                            lvcVar.phone_number = au6Var.d;
                                            lvcVar.phone_code_hash = au6Var.c;
                                            i42 = ((e) au6Var.y0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(lvcVar, new st6(au6Var, bundle, b6), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        au6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(au6Var.t0)));
                                        break;
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    fs6Var.addView(linearLayout2, hyg.c(52.0f, -1));
                    ti9 ti9Var2 = new ti9(context);
                    this.K = ti9Var2;
                    ti9Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(ti9Var2, hyg.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(oo6.M0(2131747370, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(an.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.I = textView7;
                textView7.setText(oo6.M0(2131742207, null));
                textView7.setLineSpacing(an.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
                fs6Var.addView(textView7, hyg.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(fs6Var, hyg.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, hyg.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(fs6Var, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                sg8.o(fs6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new h46(this, context, (byte) 12));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, hyg.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                qi9Var = new qi9(R.raw.code_laptop, an.M(f), an.M(f), true, null);
                this.a = qi9Var;
            } else {
                float f2 = 64;
                qi9 qi9Var3 = new qi9(R.raw.sms_incoming_info, an.M(f2), an.M(f2), true, null);
                this.a = qi9Var3;
                this.T = new qi9(R.raw.phone_stars_to_dots, an.M(f2), an.M(f2), true, null);
                this.U = new qi9(R.raw.phone_dots, an.M(f2), an.M(f2), true, null);
                this.V = new qi9(R.raw.phone_dots_to_stars, an.M(f2), an.M(f2), true, null);
                qi9Var = qi9Var3;
            }
            ti9 ti9Var3 = new ti9(context);
            this.s = ti9Var3;
            ti9Var3.setAnimation(qi9Var);
            if (i == 1 && !an.Q1()) {
                ti9Var3.setTranslationY(-an.M(24.0f));
            }
            frameLayout6.addView(ti9Var3, hyg.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || an.Q1()) ? 0.0f : -an.M(16.0f)));
            if (M0 == null) {
                M0 = oo6.M0(i == 1 ? 2131745128 : 2131745122, null);
            }
            textView2.setText(M0);
            addView(textView2, hyg.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, hyg.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i != 3) {
        }
        this.f.setVisibility(8);
        vr6 vr6Var2 = new vr6(vu6Var, context);
        this.h = vr6Var2;
        int i32 = fqd.C6;
        hrd.G(vr6Var2, i32, null);
        hrd.X(vr6Var2, i32, vu6Var.getResourceProvider());
        vr6Var2.setTextSize(1, 14.0f);
        vr6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        vr6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        final byte b42 = 0;
        vr6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: vt6
            public final /* synthetic */ au6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b42;
                au6 au6Var = this.b;
                switch (b52) {
                    case 0:
                        au6Var.c(true);
                        break;
                    case 1:
                        yt6 yt6Var22 = au6Var.w;
                        if (au6Var.e0 <= 0 || au6Var.a0 == null) {
                            au6Var.o0 = true;
                            yt6Var22.invalidate();
                            hrd.X(yt6Var22, fqd.C6, null);
                            int i52 = au6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    an.D3(false);
                                    q28.e().n(au6Var, q28.p4);
                                    au6Var.i0 = false;
                                    au6Var.s();
                                    au6Var.o0 = false;
                                    au6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    yt6Var22.setText(oo6.M0(2131752540, null));
                                } else {
                                    yt6Var22.setText(oo6.M0(2131745133, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", au6Var.b);
                                bundle.putString("ephone", au6Var.e);
                                bundle.putString("phoneFormated", au6Var.d);
                                bundle.putInt("prevType", au6Var.l0);
                                au6Var.q();
                                lvc lvcVar = new lvc();
                                lvcVar.phone_number = au6Var.d;
                                lvcVar.phone_code_hash = au6Var.c;
                                i42 = ((e) au6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(lvcVar, new st6(au6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            au6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(au6Var.t0)));
                            break;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(vr6Var2, hyg.t(-2, -2, 1, 0, 18, 0, 0));
        vr6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.H = frameLayout42;
        yt6 yt6Var3 = new yt6(this, context, (byte) 0);
        this.w = yt6Var3;
        hrd.G(yt6Var3, i32, null);
        yt6Var3.setLineSpacing(an.M(2.0f), 1.0f);
        yt6Var3.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        yt6Var3.setTextSize(1, 15.0f);
        yt6Var3.setGravity(51);
        yt6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: vt6
            public final /* synthetic */ au6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b2;
                au6 au6Var = this.b;
                switch (b52) {
                    case 0:
                        au6Var.c(true);
                        break;
                    case 1:
                        yt6 yt6Var22 = au6Var.w;
                        if (au6Var.e0 <= 0 || au6Var.a0 == null) {
                            au6Var.o0 = true;
                            yt6Var22.invalidate();
                            hrd.X(yt6Var22, fqd.C6, null);
                            int i52 = au6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    an.D3(false);
                                    q28.e().n(au6Var, q28.p4);
                                    au6Var.i0 = false;
                                    au6Var.s();
                                    au6Var.o0 = false;
                                    au6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    yt6Var22.setText(oo6.M0(2131752540, null));
                                } else {
                                    yt6Var22.setText(oo6.M0(2131745133, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", au6Var.b);
                                bundle.putString("ephone", au6Var.e);
                                bundle.putString("phoneFormated", au6Var.d);
                                bundle.putInt("prevType", au6Var.l0);
                                au6Var.q();
                                lvc lvcVar = new lvc();
                                lvcVar.phone_number = au6Var.d;
                                lvcVar.phone_code_hash = au6Var.c;
                                i42 = ((e) au6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(lvcVar, new st6(au6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            au6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(au6Var.t0)));
                            break;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(yt6Var3, hyg.e(-2, -2, 49));
        fs6 fs6Var2 = new fs6(context, b2);
        this.x = fs6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.I = textView72;
        textView72.setText(oo6.M0(2131742207, null));
        textView72.setLineSpacing(an.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        fs6Var2.addView(textView72, hyg.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        sg8.o(fs6Var2);
        if (i == 15) {
        }
    }

    public static void p(qi9 qi9Var) {
        if (qi9Var != null) {
            qi9Var.M(fqd.v0(null, fqd.J9, false), "Bubble");
            int i = fqd.A6;
            qi9Var.M(fqd.v0(null, i, false), "Phone");
            qi9Var.M(fqd.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        yt6 yt6Var = this.y;
        if (yt6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (yt6Var.getAlpha() != f) {
                yt6Var.animate().cancel();
                yt6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // i5b
    public final boolean a() {
        return (this.l0 == 3 || this.y0.I1()) ? false : true;
    }

    @Override // i5b
    public final boolean b() {
        return true;
    }

    @Override // i5b
    public final boolean c(boolean z) {
        int i;
        vu6 vu6Var = this.y0;
        byte b = 0;
        if (vu6Var.J != 0) {
            vu6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            vu6Var.a2(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
            String M0 = oo6.M0(2131751186, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(oo6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(oo6.M0(2131751964, null), null);
            alertDialog$Builder.g(oo6.M0(2131751258, null), new nt6(this, b));
            vu6Var.showDialog(dfVar);
            return false;
        }
        this.j0 = false;
        y(true);
        yuc yucVar = new yuc();
        yucVar.phone_number = this.d;
        yucVar.phone_code_hash = this.c;
        i = ((e) vu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(yucVar, new bj2(b), 10);
        t();
        s();
        this.L = null;
        int i3 = q28.p4;
        byte b2 = this.l0;
        if (b2 == 15) {
            q28.e().n(this, i3);
        } else if (b2 == 2) {
            an.D3(false);
            q28.e().n(this, i3);
        } else if (b2 == 3) {
            an.C3(false);
            q28.e().n(this, q28.q4);
        }
        this.i0 = false;
        return true;
    }

    @Override // i5b
    public final void d() {
        this.j0 = false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            io2 io2Var = this.f;
            if (io2Var.f != null) {
                if (i == q28.p4) {
                    io2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == q28.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (an.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            an.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        pwa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // i5b
    public final void e() {
        int i = q28.p4;
        byte b = this.l0;
        if (b == 15) {
            q28.e().n(this, i);
        } else if (b == 2) {
            an.D3(false);
            q28.e().n(this, i);
        } else if (b == 3) {
            an.C3(false);
            q28.e().n(this, q28.q4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override // i5b
    public final void f() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 == 0 || (bundle = this.L) == null) {
            return;
        }
        bundle.putInt("timeout", this.e0);
    }

    @Override // i5b
    public String getHeaderName() {
        byte b = this.l0;
        return (b == 3 || b == 11) ? this.b : oo6.M0(2131742173, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i5b
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = q28.p4;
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
        vu6 vu6Var = this.y0;
        byte b = 0;
        if (isEmpty) {
            vu6.U1(this.f, false);
            return;
        }
        int i7 = vu6Var.a;
        if (i7 < 1 || i7 > 4 || !this.f.e) {
            if (!vu6Var.I1() || str2.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b2 = this.l0;
                if (b2 == 15) {
                    q28.e().n(this, i5);
                } else if (b2 == 2) {
                    an.D3(false);
                    q28.e().n(this, i5);
                } else if (b2 == 3) {
                    q28.e().n(this, q28.q4);
                }
                this.i0 = false;
                vu6 vu6Var2 = this.y0;
                byte b3 = vu6Var2.J;
                byte b4 = 22;
                if (b3 == 1) {
                    this.d = vu6Var2.K;
                    fqc fqcVar = new fqc();
                    fqcVar.phone_code = str2;
                    fqcVar.phone_code_hash = this.c;
                    t();
                    io2 io2Var = this.f;
                    io2Var.e = true;
                    vo2[] vo2VarArr = io2Var.f;
                    int length = vo2VarArr.length;
                    while (b < length) {
                        vo2VarArr[b].C(0.0f);
                        b++;
                    }
                    i = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i).sendRequest(fqcVar, new k34(this, fqcVar, b4), 2));
                    return;
                }
                if (b3 == 2) {
                    aqc aqcVar = new aqc();
                    aqcVar.phone_number = this.d;
                    aqcVar.phone_code = str2;
                    aqcVar.phone_code_hash = this.c;
                    t();
                    io2 io2Var2 = this.f;
                    io2Var2.e = true;
                    for (vo2 vo2Var : io2Var2.f) {
                        vo2Var.C(0.0f);
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(aqcVar, new jk5(this, (byte) 6), 2));
                    this.y0.b2(true, true);
                    return;
                }
                if (b3 == 4) {
                    this.d = vu6Var2.K;
                    t();
                    io2 io2Var3 = this.f;
                    io2Var3.e = true;
                    for (vo2 vo2Var2 : io2Var3.f) {
                        vo2Var2.C(0.0f);
                    }
                    String str3 = str2.equals(SmsReceiver.e) ? CallAudioDevice.NAME_AUTO : "manual";
                    int i8 = SmsReceiver.a;
                    i3 = ((e) this.y0).currentAccount;
                    Utilities.d.b(new ek7((Object) d3b.n(i3), (Object) this.c, (Object) str2, i8, (Object) new o(this, str2, str3, b4), (byte) 27));
                    return;
                }
                pvc pvcVar = new pvc();
                pvcVar.phone_number = this.d;
                pvcVar.phone_code = str2;
                pvcVar.phone_code_hash = this.c;
                pvcVar.auto_code_entry = this.l0 == 2 && str2.equals(SmsReceiver.e);
                t();
                io2 io2Var4 = this.f;
                io2Var4.e = true;
                for (vo2 vo2Var3 : io2Var4.f) {
                    vo2Var3.C(0.0f);
                }
                i4 = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i4).sendRequest(pvcVar, new mt6(this, pvcVar, b), 10));
                this.y0.b2(true, true);
            }
        }
    }

    @Override // i5b
    public final void j() {
        byte b = 0;
        qi9 qi9Var = this.a;
        if (qi9Var != null) {
            qi9Var.I(0);
        }
        an.i3(new lt6(this, b), vu6.G0);
    }

    @Override // i5b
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
            io2 io2Var = this.f;
            if (io2Var.f != null) {
                io2Var.setText(string2);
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

    @Override // i5b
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
            bundle.putBundle(uwb.i(b, "smsview_params_"), this.L);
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
    @Override // i5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        byte b;
        String X2;
        SpannableStringBuilder X22;
        byte b2;
        byte b3;
        String str;
        String string;
        String str2;
        int i;
        int i2 = q28.p4;
        byte b4 = 2;
        byte b5 = 0;
        String str3 = null;
        if (bundle == null) {
            if (this.u0 == null || this.v0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            yt6 yt6Var = this.y;
            if (yt6Var != null) {
                yt6Var.setVisibility(0);
                hrd.X(this.y, fqd.C6, null);
                int i3 = this.m0;
                this.y.setText(an.J2(oo6.M0(i3 == 17 ? 2131745611 : i3 == 16 ? 2131745609 : 2131745610, null), true, an.M(1.0f), an.M(1.0f)));
                return;
            }
            return;
        }
        this.i0 = true;
        byte b6 = this.l0;
        if (b6 == 15) {
            q28.e().a(this, i2);
        } else if (b6 == 2) {
            an.D3(true);
            q28.e().a(this, i2);
        } else if (b6 == 3) {
            an.C3(true);
            q28.e().a(this, q28.q4);
            if (z) {
                an.h3(new wt3((byte) 28));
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
        vo2[] vo2VarArr = this.f.f;
        int length = vo2VarArr.length;
        int i4 = 0;
        while (i4 < length) {
            vo2 vo2Var = vo2VarArr[i4];
            vo2Var.setShowSoftInputOnFocusCompat(!I1 && (!a() || an.E1()));
            if (I1) {
                vo2Var.setFocusable(false);
            }
            vo2Var.addTextChangedListener(new gs6(this, b4));
            vo2Var.setOnFocusChangeListener(new lv0(this, (byte) 12));
            i4++;
            b4 = 2;
        }
        int i5 = this.n0;
        vr6 vr6Var = this.h;
        if (i5 == 17) {
            vr6Var.setVisibility(0);
            this.h.setText(an.J2(oo6.M0(2131753708, null), true, an.M(-1.0f), an.M(1.0f)));
        } else if (i5 == 16) {
            vr6Var.setVisibility(0);
            this.h.setText(an.J2(oo6.M0(2131753707, null), true, an.M(-1.0f), an.M(1.0f)));
        } else {
            vr6Var.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        String f = wm8.g().f(this.b);
        vu6 vu6Var = this.y0;
        if (vu6Var.J == 1) {
            X22 = new SpannableStringBuilder(an.X2(oo6.a0("CancelAccountResetInfo2", null, 2131752530, wm8.g().f("+" + f))));
            int indexOf = TextUtils.indexOf((CharSequence) X22, '*');
            int lastIndexOf = TextUtils.lastIndexOf(X22, '*');
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                this.n.setMovementMethod(new wm(b5));
                X22.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                X22.replace(indexOf, indexOf + 1, (CharSequence) "");
                X22.setSpan(new dbe("tg://settings/change_number", (xod) null), indexOf, lastIndexOf - 1, 33);
            }
        } else if (vu6Var.I1() && this.l0 == 2) {
            X22 = an.X2(oo6.a0(null, null, 2131744851, oo6.a(f)));
        } else {
            byte b7 = this.l0;
            if (b7 == 1) {
                X22 = an.X2(oo6.a0("SentAppCodeWithPhone", null, 2131745127, oo6.a(f)));
            } else {
                if (b7 != 2) {
                    b = 4;
                    X2 = b7 == 3 ? an.X2(oo6.a0("SentCallCode", null, 2131745126, oo6.a(f))) : b7 == 4 ? an.X2(oo6.a0("SentCallOnly", null, 2131745125, oo6.a(f))) : b7 == 15 ? an.X2(oo6.a0("SentFragmentCode", null, 2131745124, oo6.a(f))) : "";
                    this.n.setText(X2);
                    b2 = this.l0;
                    if (b2 != 15) {
                        if (b2 == 1) {
                            int i6 = this.m0;
                            if (i6 == 3 || i6 == b || i6 == 11) {
                                this.y.setText(oo6.M0(2131751367, null));
                            } else {
                                yt6 yt6Var2 = this.y;
                                if (i6 == 15) {
                                    yt6Var2.setText(oo6.M0(2131751370, null));
                                } else if (i6 == 0) {
                                    yt6Var2.setText(oo6.M0(2131751372, null));
                                } else {
                                    yt6Var2.setText(oo6.M0(2131751366, null));
                                }
                            }
                        } else {
                            this.y.setText(oo6.M0(2131751372, null));
                        }
                        if (this.y0.J == b) {
                            this.y.setText(oo6.M0(2131744864, null));
                        }
                    }
                    if (!this.y0.I1()) {
                        an.x1(this.f.f[0]);
                    } else if (this.l0 != 3) {
                        this.y0.d2(this.f.f[0]);
                        this.f.f[0].requestFocus();
                    } else {
                        an.x1(this.f.f[0]);
                    }
                    t();
                    s();
                    this.g0 = System.currentTimeMillis();
                    b3 = this.l0;
                    if (b3 != 1) {
                        setProblemTextVisible(true);
                        this.w.setVisibility(8);
                        yt6 yt6Var3 = this.y;
                        if (yt6Var3 != null) {
                            yt6Var3.setVisibility(0);
                        }
                    } else if (b3 == 3) {
                        int i7 = this.m0;
                        if (i7 == b || i7 == 2 || i7 == 17 || i7 == 16) {
                            str2 = "SmsAvailableIn";
                            i = 2131744824;
                        } else {
                            str2 = "SmsAvailableIn";
                            i = 2131744824;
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
                                                if (z31.a) {
                                                    lk4.d("number = " + string2);
                                                }
                                                if (Math.abs(System.currentTimeMillis() - j) < 3600000 && an.x(str4, string2)) {
                                                    query.close();
                                                    str3 = string2;
                                                    break;
                                                }
                                            } finally {
                                            }
                                        }
                                    } catch (Exception e) {
                                        lk4.g(e, true);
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
                            this.w.setText(oo6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                        } else if (i9 == 2 || i9 == 17 || i9 == 16) {
                            this.w.setText(oo6.a0(str2, null, i, 1, 0));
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
                                    this.w.setText(oo6.a0("SmsAvailableIn", null, 2131744824, 1, 0));
                                } else {
                                    this.w.setText(oo6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                                }
                                setProblemTextVisible(this.e0 < 1000);
                                this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                                yt6 yt6Var4 = this.y;
                                if (yt6Var4 != null) {
                                    yt6Var4.setVisibility(this.e0 < 1000 ? 0 : 8);
                                }
                                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                                String string3 = sharedPreferences.getString("sms_hash", null);
                                if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                                    if (string.contains(string3 + "|") && !this.y0.y) {
                                        str = string.substring(string.indexOf(q28.H1) + 1);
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
                                this.w.setText(oo6.a0("SmsAvailableIn", null, 2131744824, 1, 0));
                            } else {
                                this.w.setText(oo6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                            }
                            setProblemTextVisible(this.e0 < 1000);
                            this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                            yt6 yt6Var5 = this.y;
                            if (yt6Var5 != null) {
                                yt6Var5.setVisibility(this.e0 < 1000 ? 0 : 8);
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
                                    this.w.setText(oo6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                                } else if (i14 == 2 || i14 == 17 || i14 == 16) {
                                    this.w.setText(oo6.a0("SmsAvailableIn", null, 2131744824, 1, 0));
                                }
                                r();
                            }
                        } else {
                            this.w.setVisibility(8);
                            yt6 yt6Var6 = this.y;
                            if (yt6Var6 != null) {
                                yt6Var6.setVisibility(0);
                            }
                            setProblemTextVisible(false);
                            q();
                        }
                    }
                    if (this.l0 != 11) {
                        String str6 = this.q0;
                        for (int i15 = 0; i15 < this.s0; i15++) {
                            str6 = jl4.q(str6, "0");
                        }
                        String f2 = wm8.g().f("+" + str6);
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
                X22 = an.X2(oo6.a0("SentSmsCode", null, 2131745123, oo6.a(f)));
            }
        }
        X2 = X22;
        b = 4;
        this.n.setText(X2);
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
            io2 io2Var = this.f;
            if (i >= io2Var.f.length) {
                io2Var.postDelayed(new bt6((Object) this, (Object) runnable, (byte) 5), (r2.length * 75) + 400);
                return;
            } else {
                io2Var.postDelayed(new tt6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        vo2[] vo2VarArr;
        super.onConfigurationChanged(configuration);
        io2 io2Var = this.f;
        if (io2Var == null || (vo2VarArr = io2Var.f) == null) {
            return;
        }
        for (vo2 vo2Var : vo2VarArr) {
            vo2Var.setShowSoftInputOnFocusCompat(!a() || an.E1());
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
        this.b0.schedule(new zt6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = fqd.x6;
        yt6 yt6Var = this.w;
        hrd.X(yt6Var, i, null);
        yt6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new zt6(this, (byte) 1), 0L, 1000L);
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
            lk4.g(e, true);
        }
    }

    public final void t() {
        yt6 yt6Var = this.w;
        int i = fqd.x6;
        hrd.X(yt6Var, i, null);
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
            lk4.g(e, true);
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
                lk4.g(e, true);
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
                    lk4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = an.a;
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
                    sb2.append((int) z31.d);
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
            sb2.append((int) z31.d);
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
            this.y0.P1(oo6.M0(R.string.AppName, null), oo6.M0(2131747768, "NoMailInstalled"));
        }
    }

    @Override // i5b
    public final void updateColors() {
        int v0 = fqd.v0(null, this.y0.J == 1 ? fqd.A6 : fqd.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(fqd.v0(null, fqd.J9, false));
        int i = fqd.A6;
        this.r.setTextColor(fqd.v0(null, i, false));
        byte b = this.l0;
        if (b == 11) {
            int i2 = fqd.s6;
            this.N.setTextColor(fqd.v0(null, i2, false));
            this.O.setTextColor(fqd.v0(null, i2, false));
            int v02 = fqd.v0(null, fqd.f6, false);
            int i3 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            vu6.B1(this.P, v02, i3, mode);
            this.R = v02;
            int v03 = fqd.v0(null, i, false);
            vu6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(fqd.v0(null, i, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        io2 io2Var = this.f;
        if (io2Var != null) {
            io2Var.invalidate();
        }
        yt6 yt6Var = this.w;
        Integer num = (Integer) yt6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(fqd.x6);
        }
        yt6Var.setTextColor(fqd.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(fqd.v0(null, fqd.k6, false));
        }
        this.I.setTextColor(fqd.v0(null, fqd.k7, false));
    }

    public final void v() {
        int i;
        if (this.j0 || this.o0) {
            return;
        }
        vu6 vu6Var = this.y0;
        if (vu6Var.x0) {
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
        lvc lvcVar = new lvc();
        lvcVar.phone_number = this.d;
        lvcVar.phone_code_hash = this.c;
        i = ((e) vu6Var).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(lvcVar, new st6(this, bundle, (byte) 1), 10));
    }

    public final void w(String str, TL_account.inputSimInfo inputsiminfo, TL_account.inputSimStatus inputsimstatus, String str2, boolean z) {
        int i;
        gqc gqcVar = new gqc();
        gqcVar.phone_code = str;
        gqcVar.phone_code_hash = this.c;
        gqcVar.sim = inputsiminfo;
        gqcVar.status = inputsimstatus;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(gqcVar, new ot6(this, inputsimstatus, inputsiminfo, str2, z, str, gqcVar), 2));
    }

    public final void x() {
        io2 io2Var = this.f;
        try {
            io2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            vo2[] vo2VarArr = io2Var.f;
            if (i >= vo2VarArr.length) {
                break;
            }
            vo2VarArr[i].setText("");
            io2Var.f[i].B(1.0f);
            i++;
        }
        fs6 fs6Var = this.x;
        if (fs6Var.getCurrentView() != this.I) {
            fs6Var.showNext();
        }
        io2Var.f[0].requestFocus();
        an.F3(this.l0 == 11 ? 3.5f : 10.0f, io2Var, new lt6(this, (byte) 7));
        lt6 lt6Var = this.x0;
        removeCallbacks(lt6Var);
        postDelayed(lt6Var, 5000L);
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
            qi9 qi9Var = this.U;
            qi9Var.G(0);
            qi9Var.O(qi9Var.e[0] - 1, new lt6(this, b));
        }
    }

    public final void z(int i) {
        qi9 qi9Var = this.T;
        if (qi9Var == null) {
            this.y0.R1(i, true);
            return;
        }
        if (this.W) {
            return;
        }
        this.W = true;
        qi9 qi9Var2 = this.a;
        byte b = 0;
        if (qi9Var2.e0 != qi9Var2.e[0] - 1) {
            qi9Var2.v0 = new tt6(this, i, b);
            return;
        }
        qi9Var.v0 = new lt6(this, (byte) 3);
        ti9 ti9Var = this.s;
        ti9Var.setAutoRepeat(false);
        qi9Var.J(0, false, false);
        ti9Var.setAnimation(qi9Var);
        ti9Var.d();
    }
}
