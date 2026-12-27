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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cu6 extends h6b implements a38 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final tj9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final qj9 T;
    public final qj9 U;
    public final qj9 V;
    public boolean W;
    public final qj9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final jo2 f;
    public int f0;
    public double g0;
    public final xr6 h;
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
    public final tj9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final au6 w;
    public boolean w0;
    public final hs6 x;
    public final nt6 x0;
    public final au6 y;
    public final /* synthetic */ xu6 y0;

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
    public cu6(xu6 xu6Var, Context context, int i) {
        super(context);
        qj9 qj9Var;
        ViewGroup viewGroup;
        this.y0 = xu6Var;
        this.d0 = new Object();
        this.e0 = 60000;
        this.f0 = 15000;
        this.k0 = "";
        byte b = 0;
        this.o0 = false;
        this.p0 = "*";
        this.q0 = "";
        this.x0 = new nt6(this, (byte) 2);
        this.l0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        sw2.t(textView2, 1, 18.0f);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        textView2.setLineSpacing(an.M(2.0f), 1.0f);
        textView2.setGravity(49);
        byte b3 = xu6Var.J;
        String M0 = b3 != 1 ? b3 != 4 ? null : qo6.M0(2131744874, null) : qo6.M0(2131752531, null);
        if (i == 11) {
            textView2.setText(M0 == null ? qo6.M0(2131748045, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.P = imageView;
            ImageView imageView2 = new ImageView(context);
            this.Q = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, tzg.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, tzg.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.N = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(an.M(2.0f), 1.0f);
            textView3.setText(an.X2(qo6.M0(2131748047, null)));
            addView(textView3, tzg.t(-1, -2, 49, 36, 16, 36, 0));
            zt6 zt6Var = new zt6(this, context, b);
            this.f = zt6Var;
            LinearLayout j = de9.j(context, 0);
            TextView textView4 = new TextView(context);
            this.M = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(an.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, tzg.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(zt6Var, tzg.o(-2, -1));
            addView(j, tzg.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.O = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(an.M(2.0f), 1.0f);
            textView5.setText(an.X2(qo6.M0(2131748046, null)));
            addView(textView5, tzg.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, tzg.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, tzg.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = an.S1() ? 0 : an.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, tzg.e(-2, -2, 1));
                tj9 tj9Var = new tj9(context);
                this.s = tj9Var;
                qj9 qj9Var2 = new qj9(R.raw.phone_flash_call, an.M(64.0f), an.M(64.0f), true, null);
                this.a = qj9Var2;
                tj9Var.setAnimation(qj9Var2);
                frameLayout3.addView(tj9Var, tzg.c(64.0f, 64));
                textView2.setText(M0 == null ? qo6.M0(2131742173, null) : M0);
                linearLayout.addView(textView2, tzg.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, tzg.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    zt6 zt6Var2 = new zt6(this, context, b2);
                    this.f = zt6Var2;
                    addView(zt6Var2, tzg.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i != 3 || xu6Var.I1()) {
                    this.f.setVisibility(8);
                }
                xr6 xr6Var = new xr6(xu6Var, context);
                this.h = xr6Var;
                int i3 = ord.C6;
                qsd.G(xr6Var, i3, null);
                qsd.X(xr6Var, i3, xu6Var.getResourceProvider());
                xr6Var.setTextSize(1, 14.0f);
                xr6Var.setLineSpacing(an.M(2.0f), 1.0f);
                xr6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                final byte b4 = 0;
                xr6Var.setOnClickListener(new View.OnClickListener(this) { // from class: xt6
                    public final /* synthetic */ cu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b4;
                        cu6 cu6Var = this.b;
                        switch (b5) {
                            case 0:
                                cu6Var.c(true);
                                break;
                            case 1:
                                au6 au6Var = cu6Var.w;
                                if (cu6Var.e0 <= 0 || cu6Var.a0 == null) {
                                    cu6Var.o0 = true;
                                    au6Var.invalidate();
                                    qsd.X(au6Var, ord.C6, null);
                                    int i5 = cu6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            an.D3(false);
                                            e38.e().n(cu6Var, e38.p4);
                                            cu6Var.i0 = false;
                                            cu6Var.s();
                                            cu6Var.o0 = false;
                                            cu6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            au6Var.setText(qo6.M0(2131752540, null));
                                        } else {
                                            au6Var.setText(qo6.M0(2131745133, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", cu6Var.b);
                                        bundle.putString("ephone", cu6Var.e);
                                        bundle.putString("phoneFormated", cu6Var.d);
                                        bundle.putInt("prevType", cu6Var.l0);
                                        cu6Var.q();
                                        twc twcVar = new twc();
                                        twcVar.phone_number = cu6Var.d;
                                        twcVar.phone_code_hash = cu6Var.c;
                                        i4 = ((e) cu6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(twcVar, new ut6(cu6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    cu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cu6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(xr6Var, tzg.t(-2, -2, 1, 0, 18, 0, 0));
                xr6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.H = frameLayout4;
                au6 au6Var = new au6(this, context, (byte) 0);
                this.w = au6Var;
                qsd.G(au6Var, i3, null);
                au6Var.setLineSpacing(an.M(2.0f), 1.0f);
                au6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                au6Var.setTextSize(1, 15.0f);
                au6Var.setGravity(51);
                au6Var.setOnClickListener(new View.OnClickListener(this) { // from class: xt6
                    public final /* synthetic */ cu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b2;
                        cu6 cu6Var = this.b;
                        switch (b5) {
                            case 0:
                                cu6Var.c(true);
                                break;
                            case 1:
                                au6 au6Var2 = cu6Var.w;
                                if (cu6Var.e0 <= 0 || cu6Var.a0 == null) {
                                    cu6Var.o0 = true;
                                    au6Var2.invalidate();
                                    qsd.X(au6Var2, ord.C6, null);
                                    int i5 = cu6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            an.D3(false);
                                            e38.e().n(cu6Var, e38.p4);
                                            cu6Var.i0 = false;
                                            cu6Var.s();
                                            cu6Var.o0 = false;
                                            cu6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            au6Var2.setText(qo6.M0(2131752540, null));
                                        } else {
                                            au6Var2.setText(qo6.M0(2131745133, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", cu6Var.b);
                                        bundle.putString("ephone", cu6Var.e);
                                        bundle.putString("phoneFormated", cu6Var.d);
                                        bundle.putInt("prevType", cu6Var.l0);
                                        cu6Var.q();
                                        twc twcVar = new twc();
                                        twcVar.phone_number = cu6Var.d;
                                        twcVar.phone_code_hash = cu6Var.c;
                                        i4 = ((e) cu6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(twcVar, new ut6(cu6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    cu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cu6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(au6Var, tzg.e(-2, -2, 49));
                hs6 hs6Var = new hs6(context, b2);
                this.x = hs6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = tz3.e;
                    loadAnimation.setInterpolator(interpolator);
                    hs6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    hs6Var.setOutAnimation(loadAnimation2);
                    au6 au6Var2 = new au6(this, context, (byte) 1);
                    this.y = au6Var2;
                    au6Var2.setLineSpacing(an.M(2.0f), 1.0f);
                    au6Var2.setTextSize(1, 15.0f);
                    au6Var2.setGravity(49);
                    au6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                    frameLayout4.addView(au6Var2, tzg.e(-1, -2, 17));
                    hs6Var.addView(frameLayout4, tzg.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = d93.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    hs6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    hs6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.J = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    int M = an.M(6.0f);
                    int i4 = ord.Fi;
                    int v0 = ord.v0(null, i4, false);
                    int i5 = ord.K9;
                    int v02 = ord.v0(null, i5, false);
                    e4a h0 = ord.h0(M, M, M, M, v0, v02, v02);
                    msd M2 = qsd.M(i4);
                    msd M3 = qsd.M(i5);
                    linearLayout2.setBackground(h0);
                    qsd.j(linearLayout2, h0, M2, M3, null);
                    final byte b5 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: xt6
                        public final /* synthetic */ cu6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b52 = b5;
                            cu6 cu6Var = this.b;
                            switch (b52) {
                                case 0:
                                    cu6Var.c(true);
                                    break;
                                case 1:
                                    au6 au6Var22 = cu6Var.w;
                                    if (cu6Var.e0 <= 0 || cu6Var.a0 == null) {
                                        cu6Var.o0 = true;
                                        au6Var22.invalidate();
                                        qsd.X(au6Var22, ord.C6, null);
                                        int i52 = cu6Var.m0;
                                        byte b6 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                an.D3(false);
                                                e38.e().n(cu6Var, e38.p4);
                                                cu6Var.i0 = false;
                                                cu6Var.s();
                                                cu6Var.o0 = false;
                                                cu6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                au6Var22.setText(qo6.M0(2131752540, null));
                                            } else {
                                                au6Var22.setText(qo6.M0(2131745133, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", cu6Var.b);
                                            bundle.putString("ephone", cu6Var.e);
                                            bundle.putString("phoneFormated", cu6Var.d);
                                            bundle.putInt("prevType", cu6Var.l0);
                                            cu6Var.q();
                                            twc twcVar = new twc();
                                            twcVar.phone_number = cu6Var.d;
                                            twcVar.phone_code_hash = cu6Var.c;
                                            i42 = ((e) cu6Var.y0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(twcVar, new ut6(cu6Var, bundle, b6), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        cu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cu6Var.t0)));
                                        break;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    hs6Var.addView(linearLayout2, tzg.c(52.0f, -1));
                    tj9 tj9Var2 = new tj9(context);
                    this.K = tj9Var2;
                    tj9Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(tj9Var2, tzg.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(qo6.M0(2131747370, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(an.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.I = textView7;
                textView7.setText(qo6.M0(2131742207, null));
                textView7.setLineSpacing(an.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
                hs6Var.addView(textView7, tzg.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(hs6Var, tzg.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, tzg.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(hs6Var, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                sh8.o(hs6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new j46(this, context, (byte) 12));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, tzg.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                qj9Var = new qj9(R.raw.code_laptop, an.M(f), an.M(f), true, null);
                this.a = qj9Var;
            } else {
                float f2 = 64;
                qj9 qj9Var3 = new qj9(R.raw.sms_incoming_info, an.M(f2), an.M(f2), true, null);
                this.a = qj9Var3;
                this.T = new qj9(R.raw.phone_stars_to_dots, an.M(f2), an.M(f2), true, null);
                this.U = new qj9(R.raw.phone_dots, an.M(f2), an.M(f2), true, null);
                this.V = new qj9(R.raw.phone_dots_to_stars, an.M(f2), an.M(f2), true, null);
                qj9Var = qj9Var3;
            }
            tj9 tj9Var3 = new tj9(context);
            this.s = tj9Var3;
            tj9Var3.setAnimation(qj9Var);
            if (i == 1 && !an.Q1()) {
                tj9Var3.setTranslationY(-an.M(24.0f));
            }
            frameLayout6.addView(tj9Var3, tzg.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || an.Q1()) ? 0.0f : -an.M(16.0f)));
            if (M0 == null) {
                M0 = qo6.M0(i == 1 ? 2131745128 : 2131745122, null);
            }
            textView2.setText(M0);
            addView(textView2, tzg.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, tzg.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i != 3) {
        }
        this.f.setVisibility(8);
        xr6 xr6Var2 = new xr6(xu6Var, context);
        this.h = xr6Var2;
        int i32 = ord.C6;
        qsd.G(xr6Var2, i32, null);
        qsd.X(xr6Var2, i32, xu6Var.getResourceProvider());
        xr6Var2.setTextSize(1, 14.0f);
        xr6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        xr6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        final byte b42 = 0;
        xr6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: xt6
            public final /* synthetic */ cu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b42;
                cu6 cu6Var = this.b;
                switch (b52) {
                    case 0:
                        cu6Var.c(true);
                        break;
                    case 1:
                        au6 au6Var22 = cu6Var.w;
                        if (cu6Var.e0 <= 0 || cu6Var.a0 == null) {
                            cu6Var.o0 = true;
                            au6Var22.invalidate();
                            qsd.X(au6Var22, ord.C6, null);
                            int i52 = cu6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    an.D3(false);
                                    e38.e().n(cu6Var, e38.p4);
                                    cu6Var.i0 = false;
                                    cu6Var.s();
                                    cu6Var.o0 = false;
                                    cu6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    au6Var22.setText(qo6.M0(2131752540, null));
                                } else {
                                    au6Var22.setText(qo6.M0(2131745133, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", cu6Var.b);
                                bundle.putString("ephone", cu6Var.e);
                                bundle.putString("phoneFormated", cu6Var.d);
                                bundle.putInt("prevType", cu6Var.l0);
                                cu6Var.q();
                                twc twcVar = new twc();
                                twcVar.phone_number = cu6Var.d;
                                twcVar.phone_code_hash = cu6Var.c;
                                i42 = ((e) cu6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(twcVar, new ut6(cu6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            cu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cu6Var.t0)));
                            break;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(xr6Var2, tzg.t(-2, -2, 1, 0, 18, 0, 0));
        xr6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.H = frameLayout42;
        au6 au6Var3 = new au6(this, context, (byte) 0);
        this.w = au6Var3;
        qsd.G(au6Var3, i32, null);
        au6Var3.setLineSpacing(an.M(2.0f), 1.0f);
        au6Var3.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        au6Var3.setTextSize(1, 15.0f);
        au6Var3.setGravity(51);
        au6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: xt6
            public final /* synthetic */ cu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b2;
                cu6 cu6Var = this.b;
                switch (b52) {
                    case 0:
                        cu6Var.c(true);
                        break;
                    case 1:
                        au6 au6Var22 = cu6Var.w;
                        if (cu6Var.e0 <= 0 || cu6Var.a0 == null) {
                            cu6Var.o0 = true;
                            au6Var22.invalidate();
                            qsd.X(au6Var22, ord.C6, null);
                            int i52 = cu6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    an.D3(false);
                                    e38.e().n(cu6Var, e38.p4);
                                    cu6Var.i0 = false;
                                    cu6Var.s();
                                    cu6Var.o0 = false;
                                    cu6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    au6Var22.setText(qo6.M0(2131752540, null));
                                } else {
                                    au6Var22.setText(qo6.M0(2131745133, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", cu6Var.b);
                                bundle.putString("ephone", cu6Var.e);
                                bundle.putString("phoneFormated", cu6Var.d);
                                bundle.putInt("prevType", cu6Var.l0);
                                cu6Var.q();
                                twc twcVar = new twc();
                                twcVar.phone_number = cu6Var.d;
                                twcVar.phone_code_hash = cu6Var.c;
                                i42 = ((e) cu6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(twcVar, new ut6(cu6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            cu6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(cu6Var.t0)));
                            break;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(au6Var3, tzg.e(-2, -2, 49));
        hs6 hs6Var2 = new hs6(context, b2);
        this.x = hs6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.I = textView72;
        textView72.setText(qo6.M0(2131742207, null));
        textView72.setLineSpacing(an.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        hs6Var2.addView(textView72, tzg.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        sh8.o(hs6Var2);
        if (i == 15) {
        }
    }

    public static void p(qj9 qj9Var) {
        if (qj9Var != null) {
            qj9Var.M(ord.v0(null, ord.J9, false), "Bubble");
            int i = ord.A6;
            qj9Var.M(ord.v0(null, i, false), "Phone");
            qj9Var.M(ord.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        au6 au6Var = this.y;
        if (au6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (au6Var.getAlpha() != f) {
                au6Var.animate().cancel();
                au6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // h6b
    public final boolean a() {
        return (this.l0 == 3 || this.y0.I1()) ? false : true;
    }

    @Override // h6b
    public final boolean b() {
        return true;
    }

    @Override // h6b
    public final boolean c(boolean z) {
        int i;
        xu6 xu6Var = this.y0;
        byte b = 0;
        if (xu6Var.J != 0) {
            xu6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            xu6Var.a2(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
            String M0 = qo6.M0(2131751186, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(qo6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(qo6.M0(2131751964, null), null);
            alertDialog$Builder.g(qo6.M0(2131751258, null), new pt6(this, b));
            xu6Var.showDialog(dfVar);
            return false;
        }
        this.j0 = false;
        y(true);
        gwc gwcVar = new gwc();
        gwcVar.phone_number = this.d;
        gwcVar.phone_code_hash = this.c;
        i = ((e) xu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(gwcVar, new cj2(b), 10);
        t();
        s();
        this.L = null;
        int i3 = e38.p4;
        byte b2 = this.l0;
        if (b2 == 15) {
            e38.e().n(this, i3);
        } else if (b2 == 2) {
            an.D3(false);
            e38.e().n(this, i3);
        } else if (b2 == 3) {
            an.C3(false);
            e38.e().n(this, e38.q4);
        }
        this.i0 = false;
        return true;
    }

    @Override // h6b
    public final void d() {
        this.j0 = false;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            jo2 jo2Var = this.f;
            if (jo2Var.f != null) {
                if (i == e38.p4) {
                    jo2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == e38.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (an.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            an.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        pxa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // h6b
    public final void e() {
        int i = e38.p4;
        byte b = this.l0;
        if (b == 15) {
            e38.e().n(this, i);
        } else if (b == 2) {
            an.D3(false);
            e38.e().n(this, i);
        } else if (b == 3) {
            an.C3(false);
            e38.e().n(this, e38.q4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override // h6b
    public final void f() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 == 0 || (bundle = this.L) == null) {
            return;
        }
        bundle.putInt("timeout", this.e0);
    }

    @Override // h6b
    public String getHeaderName() {
        byte b = this.l0;
        return (b == 3 || b == 11) ? this.b : qo6.M0(2131742173, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h6b
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = e38.p4;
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
        xu6 xu6Var = this.y0;
        byte b = 0;
        if (isEmpty) {
            xu6.U1(this.f, false);
            return;
        }
        int i7 = xu6Var.a;
        if (i7 < 1 || i7 > 4 || !this.f.e) {
            if (!xu6Var.I1() || str2.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b2 = this.l0;
                if (b2 == 15) {
                    e38.e().n(this, i5);
                } else if (b2 == 2) {
                    an.D3(false);
                    e38.e().n(this, i5);
                } else if (b2 == 3) {
                    e38.e().n(this, e38.q4);
                }
                this.i0 = false;
                xu6 xu6Var2 = this.y0;
                byte b3 = xu6Var2.J;
                byte b4 = 22;
                if (b3 == 1) {
                    this.d = xu6Var2.K;
                    nrc nrcVar = new nrc();
                    nrcVar.phone_code = str2;
                    nrcVar.phone_code_hash = this.c;
                    t();
                    jo2 jo2Var = this.f;
                    jo2Var.e = true;
                    wo2[] wo2VarArr = jo2Var.f;
                    int length = wo2VarArr.length;
                    while (b < length) {
                        wo2VarArr[b].C(0.0f);
                        b++;
                    }
                    i = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i).sendRequest(nrcVar, new l34(this, nrcVar, b4), 2));
                    return;
                }
                if (b3 == 2) {
                    irc ircVar = new irc();
                    ircVar.phone_number = this.d;
                    ircVar.phone_code = str2;
                    ircVar.phone_code_hash = this.c;
                    t();
                    jo2 jo2Var2 = this.f;
                    jo2Var2.e = true;
                    for (wo2 wo2Var : jo2Var2.f) {
                        wo2Var.C(0.0f);
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(ircVar, new lk5(this, (byte) 6), 2));
                    this.y0.b2(true, true);
                    return;
                }
                if (b3 == 4) {
                    this.d = xu6Var2.K;
                    t();
                    jo2 jo2Var3 = this.f;
                    jo2Var3.e = true;
                    for (wo2 wo2Var2 : jo2Var3.f) {
                        wo2Var2.C(0.0f);
                    }
                    String str3 = str2.equals(SmsReceiver.e) ? CallAudioDevice.NAME_AUTO : "manual";
                    int i8 = SmsReceiver.a;
                    i3 = ((e) this.y0).currentAccount;
                    Utilities.d.b(new tk7((Object) c4b.n(i3), (Object) this.c, (Object) str2, i8, (Object) new o(this, str2, str3, b4), (byte) 27));
                    return;
                }
                xwc xwcVar = new xwc();
                xwcVar.phone_number = this.d;
                xwcVar.phone_code = str2;
                xwcVar.phone_code_hash = this.c;
                xwcVar.auto_code_entry = this.l0 == 2 && str2.equals(SmsReceiver.e);
                t();
                jo2 jo2Var4 = this.f;
                jo2Var4.e = true;
                for (wo2 wo2Var3 : jo2Var4.f) {
                    wo2Var3.C(0.0f);
                }
                i4 = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i4).sendRequest(xwcVar, new ot6(this, xwcVar, b), 10));
                this.y0.b2(true, true);
            }
        }
    }

    @Override // h6b
    public final void j() {
        byte b = 0;
        qj9 qj9Var = this.a;
        if (qj9Var != null) {
            qj9Var.I(0);
        }
        an.i3(new nt6(this, b), xu6.G0);
    }

    @Override // h6b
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
            jo2 jo2Var = this.f;
            if (jo2Var.f != null) {
                jo2Var.setText(string2);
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

    @Override // h6b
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
            bundle.putBundle(ayb.i(b, "smsview_params_"), this.L);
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
    @Override // h6b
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
        int i2 = e38.p4;
        byte b4 = 2;
        byte b5 = 0;
        String str3 = null;
        if (bundle == null) {
            if (this.u0 == null || this.v0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            au6 au6Var = this.y;
            if (au6Var != null) {
                au6Var.setVisibility(0);
                qsd.X(this.y, ord.C6, null);
                int i3 = this.m0;
                this.y.setText(an.J2(qo6.M0(i3 == 17 ? 2131745611 : i3 == 16 ? 2131745609 : 2131745610, null), true, an.M(1.0f), an.M(1.0f)));
                return;
            }
            return;
        }
        this.i0 = true;
        byte b6 = this.l0;
        if (b6 == 15) {
            e38.e().a(this, i2);
        } else if (b6 == 2) {
            an.D3(true);
            e38.e().a(this, i2);
        } else if (b6 == 3) {
            an.C3(true);
            e38.e().a(this, e38.q4);
            if (z) {
                an.h3(new xt3((byte) 28));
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
        wo2[] wo2VarArr = this.f.f;
        int length = wo2VarArr.length;
        int i4 = 0;
        while (i4 < length) {
            wo2 wo2Var = wo2VarArr[i4];
            wo2Var.setShowSoftInputOnFocusCompat(!I1 && (!a() || an.E1()));
            if (I1) {
                wo2Var.setFocusable(false);
            }
            wo2Var.addTextChangedListener(new is6(this, b4));
            wo2Var.setOnFocusChangeListener(new lv0(this, (byte) 12));
            i4++;
            b4 = 2;
        }
        int i5 = this.n0;
        xr6 xr6Var = this.h;
        if (i5 == 17) {
            xr6Var.setVisibility(0);
            this.h.setText(an.J2(qo6.M0(2131753708, null), true, an.M(-1.0f), an.M(1.0f)));
        } else if (i5 == 16) {
            xr6Var.setVisibility(0);
            this.h.setText(an.J2(qo6.M0(2131753707, null), true, an.M(-1.0f), an.M(1.0f)));
        } else {
            xr6Var.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        String f = wn8.g().f(this.b);
        xu6 xu6Var = this.y0;
        if (xu6Var.J == 1) {
            X22 = new SpannableStringBuilder(an.X2(qo6.a0("CancelAccountResetInfo2", null, 2131752530, wn8.g().f("+" + f))));
            int indexOf = TextUtils.indexOf((CharSequence) X22, '*');
            int lastIndexOf = TextUtils.lastIndexOf(X22, '*');
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                this.n.setMovementMethod(new wm(b5));
                X22.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                X22.replace(indexOf, indexOf + 1, (CharSequence) "");
                X22.setSpan(new pce("tg://settings/change_number", (gqd) null), indexOf, lastIndexOf - 1, 33);
            }
        } else if (xu6Var.I1() && this.l0 == 2) {
            X22 = an.X2(qo6.a0(null, null, 2131744851, qo6.a(f)));
        } else {
            byte b7 = this.l0;
            if (b7 == 1) {
                X22 = an.X2(qo6.a0("SentAppCodeWithPhone", null, 2131745127, qo6.a(f)));
            } else {
                if (b7 != 2) {
                    b = 4;
                    X2 = b7 == 3 ? an.X2(qo6.a0("SentCallCode", null, 2131745126, qo6.a(f))) : b7 == 4 ? an.X2(qo6.a0("SentCallOnly", null, 2131745125, qo6.a(f))) : b7 == 15 ? an.X2(qo6.a0("SentFragmentCode", null, 2131745124, qo6.a(f))) : "";
                    this.n.setText(X2);
                    b2 = this.l0;
                    if (b2 != 15) {
                        if (b2 == 1) {
                            int i6 = this.m0;
                            if (i6 == 3 || i6 == b || i6 == 11) {
                                this.y.setText(qo6.M0(2131751367, null));
                            } else {
                                au6 au6Var2 = this.y;
                                if (i6 == 15) {
                                    au6Var2.setText(qo6.M0(2131751370, null));
                                } else if (i6 == 0) {
                                    au6Var2.setText(qo6.M0(2131751372, null));
                                } else {
                                    au6Var2.setText(qo6.M0(2131751366, null));
                                }
                            }
                        } else {
                            this.y.setText(qo6.M0(2131751372, null));
                        }
                        if (this.y0.J == b) {
                            this.y.setText(qo6.M0(2131744864, null));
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
                        au6 au6Var3 = this.y;
                        if (au6Var3 != null) {
                            au6Var3.setVisibility(0);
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
                                                if (a41.a) {
                                                    mk4.d("number = " + string2);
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
                                        mk4.g(e, true);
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
                            this.w.setText(qo6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                        } else if (i9 == 2 || i9 == 17 || i9 == 16) {
                            this.w.setText(qo6.a0(str2, null, i, 1, 0));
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
                                    this.w.setText(qo6.a0("SmsAvailableIn", null, 2131744824, 1, 0));
                                } else {
                                    this.w.setText(qo6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                                }
                                setProblemTextVisible(this.e0 < 1000);
                                this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                                au6 au6Var4 = this.y;
                                if (au6Var4 != null) {
                                    au6Var4.setVisibility(this.e0 < 1000 ? 0 : 8);
                                }
                                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                                String string3 = sharedPreferences.getString("sms_hash", null);
                                if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                                    if (string.contains(string3 + "|") && !this.y0.y) {
                                        str = string.substring(string.indexOf(e38.H1) + 1);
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
                                this.w.setText(qo6.a0("SmsAvailableIn", null, 2131744824, 1, 0));
                            } else {
                                this.w.setText(qo6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                            }
                            setProblemTextVisible(this.e0 < 1000);
                            this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                            au6 au6Var5 = this.y;
                            if (au6Var5 != null) {
                                au6Var5.setVisibility(this.e0 < 1000 ? 0 : 8);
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
                                    this.w.setText(qo6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                                } else if (i14 == 2 || i14 == 17 || i14 == 16) {
                                    this.w.setText(qo6.a0("SmsAvailableIn", null, 2131744824, 1, 0));
                                }
                                r();
                            }
                        } else {
                            this.w.setVisibility(8);
                            au6 au6Var6 = this.y;
                            if (au6Var6 != null) {
                                au6Var6.setVisibility(0);
                            }
                            setProblemTextVisible(false);
                            q();
                        }
                    }
                    if (this.l0 != 11) {
                        String str6 = this.q0;
                        for (int i15 = 0; i15 < this.s0; i15++) {
                            str6 = kl4.q(str6, "0");
                        }
                        String f2 = wn8.g().f("+" + str6);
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
                X22 = an.X2(qo6.a0("SentSmsCode", null, 2131745123, qo6.a(f)));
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
            jo2 jo2Var = this.f;
            if (i >= jo2Var.f.length) {
                jo2Var.postDelayed(new dt6((Object) this, (Object) runnable, (byte) 5), (r2.length * 75) + 400);
                return;
            } else {
                jo2Var.postDelayed(new vt6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        wo2[] wo2VarArr;
        super.onConfigurationChanged(configuration);
        jo2 jo2Var = this.f;
        if (jo2Var == null || (wo2VarArr = jo2Var.f) == null) {
            return;
        }
        for (wo2 wo2Var : wo2VarArr) {
            wo2Var.setShowSoftInputOnFocusCompat(!a() || an.E1());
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
        this.b0.schedule(new bu6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = ord.x6;
        au6 au6Var = this.w;
        qsd.X(au6Var, i, null);
        au6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new bu6(this, (byte) 1), 0L, 1000L);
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
            mk4.g(e, true);
        }
    }

    public final void t() {
        au6 au6Var = this.w;
        int i = ord.x6;
        qsd.X(au6Var, i, null);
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
            mk4.g(e, true);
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
                mk4.g(e, true);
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
                    mk4.g(e2, true);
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
                    sb2.append((int) a41.d);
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
            sb2.append((int) a41.d);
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
            this.y0.P1(qo6.M0(R.string.AppName, null), qo6.M0(2131747768, "NoMailInstalled"));
        }
    }

    @Override // h6b
    public final void updateColors() {
        int v0 = ord.v0(null, this.y0.J == 1 ? ord.A6 : ord.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(ord.v0(null, ord.J9, false));
        int i = ord.A6;
        this.r.setTextColor(ord.v0(null, i, false));
        byte b = this.l0;
        if (b == 11) {
            int i2 = ord.s6;
            this.N.setTextColor(ord.v0(null, i2, false));
            this.O.setTextColor(ord.v0(null, i2, false));
            int v02 = ord.v0(null, ord.f6, false);
            int i3 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            xu6.B1(this.P, v02, i3, mode);
            this.R = v02;
            int v03 = ord.v0(null, i, false);
            xu6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(ord.v0(null, i, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        jo2 jo2Var = this.f;
        if (jo2Var != null) {
            jo2Var.invalidate();
        }
        au6 au6Var = this.w;
        Integer num = (Integer) au6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(ord.x6);
        }
        au6Var.setTextColor(ord.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(ord.v0(null, ord.k6, false));
        }
        this.I.setTextColor(ord.v0(null, ord.k7, false));
    }

    public final void v() {
        int i;
        if (this.j0 || this.o0) {
            return;
        }
        xu6 xu6Var = this.y0;
        if (xu6Var.x0) {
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
        twc twcVar = new twc();
        twcVar.phone_number = this.d;
        twcVar.phone_code_hash = this.c;
        i = ((e) xu6Var).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(twcVar, new ut6(this, bundle, (byte) 1), 10));
    }

    public final void w(String str, TL_account.inputSimInfo inputsiminfo, TL_account.inputSimStatus inputsimstatus, String str2, boolean z) {
        int i;
        orc orcVar = new orc();
        orcVar.phone_code = str;
        orcVar.phone_code_hash = this.c;
        orcVar.sim = inputsiminfo;
        orcVar.status = inputsimstatus;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(orcVar, new qt6(this, inputsimstatus, inputsiminfo, str2, z, str, orcVar), 2));
    }

    public final void x() {
        jo2 jo2Var = this.f;
        try {
            jo2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            wo2[] wo2VarArr = jo2Var.f;
            if (i >= wo2VarArr.length) {
                break;
            }
            wo2VarArr[i].setText("");
            jo2Var.f[i].B(1.0f);
            i++;
        }
        hs6 hs6Var = this.x;
        if (hs6Var.getCurrentView() != this.I) {
            hs6Var.showNext();
        }
        jo2Var.f[0].requestFocus();
        an.F3(this.l0 == 11 ? 3.5f : 10.0f, jo2Var, new nt6(this, (byte) 7));
        nt6 nt6Var = this.x0;
        removeCallbacks(nt6Var);
        postDelayed(nt6Var, 5000L);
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
            qj9 qj9Var = this.U;
            qj9Var.G(0);
            qj9Var.O(qj9Var.e[0] - 1, new nt6(this, b));
        }
    }

    public final void z(int i) {
        qj9 qj9Var = this.T;
        if (qj9Var == null) {
            this.y0.R1(i, true);
            return;
        }
        if (this.W) {
            return;
        }
        this.W = true;
        qj9 qj9Var2 = this.a;
        byte b = 0;
        if (qj9Var2.e0 != qj9Var2.e[0] - 1) {
            qj9Var2.v0 = new vt6(this, i, b);
            return;
        }
        qj9Var.v0 = new nt6(this, (byte) 3);
        tj9 tj9Var = this.s;
        tj9Var.setAutoRepeat(false);
        qj9Var.J(0, false, false);
        tj9Var.setAnimation(qj9Var);
        tj9Var.d();
    }
}
