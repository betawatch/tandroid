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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fo6 extends uya implements tw7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final fd9 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final cd9 Q;
    public final cd9 R;
    public final cd9 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final cd9 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final lm2 f;
    public boolean f0;
    public boolean g0;
    public final dm6 h;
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
    public final fd9 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final rn6 u0;
    public final /* synthetic */ cp6 v0;
    public final do6 w;
    public final mm6 x;
    public final do6 y;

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
    public fo6(cp6 cp6Var, Context context, int i) {
        super(context);
        cd9 cd9Var;
        ViewGroup viewGroup;
        this.v0 = cp6Var;
        this.a0 = new Object();
        this.b0 = 60000;
        this.c0 = 15000;
        this.h0 = "";
        byte b = 0;
        this.l0 = false;
        this.m0 = "*";
        this.n0 = "";
        this.u0 = new rn6(this, (byte) 2);
        this.i0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        xu2.r(textView2, 1, 18.0f);
        textView2.setGravity(wi6.a0 ? 5 : 3);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        byte b3 = cp6Var.G;
        String M0 = b3 != 1 ? b3 != 4 ? null : wi6.M0(2131744902, null) : wi6.M0(2131752563, null);
        if (i == 11) {
            textView2.setText(M0 == null ? wi6.M0(2131748073, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.M = imageView;
            ImageView imageView2 = new ImageView(context);
            this.N = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, n6f.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, n6f.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.K = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(bm.M(2.0f), 1.0f);
            textView3.setText(bm.W2(wi6.M0(2131748075, null)));
            addView(textView3, n6f.t(-1, -2, 49, 36, 16, 36, 0));
            co6 co6Var = new co6(this, context, b);
            this.f = co6Var;
            LinearLayout i2 = nu9.i(context, 0);
            TextView textView4 = new TextView(context);
            this.J = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(bm.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            i2.addView(textView4, n6f.t(-2, -1, 16, 0, 0, 4, 0));
            i2.addView(co6Var, n6f.o(-2, -1));
            addView(i2, n6f.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.L = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(bm.M(2.0f), 1.0f);
            textView5.setText(bm.W2(wi6.M0(2131748074, null)));
            addView(textView5, n6f.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i3 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, n6f.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, n6f.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = bm.S1() ? 0 : bm.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, n6f.e(-2, -2, 1));
                fd9 fd9Var = new fd9(context);
                this.s = fd9Var;
                cd9 cd9Var2 = new cd9(R.raw.phone_flash_call, bm.M(64.0f), bm.M(64.0f), true, null);
                this.a = cd9Var2;
                fd9Var.setAnimation(cd9Var2);
                frameLayout3.addView(fd9Var, n6f.c(64.0f, 64));
                textView2.setText(M0 == null ? wi6.M0(2131742201, null) : M0);
                linearLayout.addView(textView2, n6f.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, n6f.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    co6 co6Var2 = new co6(this, context, b2);
                    this.f = co6Var2;
                    addView(co6Var2, n6f.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i != 3 || cp6Var.B1()) {
                    this.f.setVisibility(8);
                }
                dm6 dm6Var = new dm6(cp6Var, context);
                this.h = dm6Var;
                int i4 = p0c.C6;
                r1c.G(dm6Var, i4, null);
                r1c.X(dm6Var, i4, cp6Var.getResourceProvider());
                dm6Var.setTextSize(1, 14.0f);
                dm6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                dm6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                final byte b4 = 0;
                dm6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ao6
                    public final /* synthetic */ fo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5;
                        byte b5 = b4;
                        fo6 fo6Var = this.b;
                        switch (b5) {
                            case 0:
                                fo6Var.c(true);
                                break;
                            case 1:
                                do6 do6Var = fo6Var.w;
                                if (fo6Var.b0 <= 0 || fo6Var.U == null) {
                                    fo6Var.l0 = true;
                                    do6Var.invalidate();
                                    r1c.X(do6Var, p0c.C6, null);
                                    int i6 = fo6Var.j0;
                                    byte b6 = 0;
                                    if (i6 != 4 && i6 != 2 && i6 != 17 && i6 != 16 && i6 != 11 && i6 != 15) {
                                        if (i6 == 3) {
                                            bm.C3(false);
                                            xw7.e().n(fo6Var, xw7.o4);
                                            fo6Var.f0 = false;
                                            fo6Var.s();
                                            fo6Var.l0 = false;
                                            fo6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i6 == 4 || i6 == 11) {
                                            do6Var.setText(wi6.M0(2131752572, null));
                                        } else {
                                            do6Var.setText(wi6.M0(2131745161, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", fo6Var.b);
                                        bundle.putString("ephone", fo6Var.e);
                                        bundle.putString("phoneFormated", fo6Var.d);
                                        bundle.putInt("prevType", fo6Var.i0);
                                        fo6Var.q();
                                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                        tLMethod_auth_resendCode.phone_number = fo6Var.d;
                                        tLMethod_auth_resendCode.phone_code_hash = fo6Var.c;
                                        i5 = ((e) fo6Var.v0).currentAccount;
                                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod_auth_resendCode, new xn6(fo6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    fo6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(fo6Var.q0)));
                                    break;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(dm6Var, n6f.t(-2, -2, 1, 0, 18, 0, 0));
                dm6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.E = frameLayout4;
                do6 do6Var = new do6(this, context, (byte) 0);
                this.w = do6Var;
                r1c.G(do6Var, i4, null);
                do6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                do6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                do6Var.setTextSize(1, 15.0f);
                do6Var.setGravity(51);
                do6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ao6
                    public final /* synthetic */ fo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5;
                        byte b5 = b2;
                        fo6 fo6Var = this.b;
                        switch (b5) {
                            case 0:
                                fo6Var.c(true);
                                break;
                            case 1:
                                do6 do6Var2 = fo6Var.w;
                                if (fo6Var.b0 <= 0 || fo6Var.U == null) {
                                    fo6Var.l0 = true;
                                    do6Var2.invalidate();
                                    r1c.X(do6Var2, p0c.C6, null);
                                    int i6 = fo6Var.j0;
                                    byte b6 = 0;
                                    if (i6 != 4 && i6 != 2 && i6 != 17 && i6 != 16 && i6 != 11 && i6 != 15) {
                                        if (i6 == 3) {
                                            bm.C3(false);
                                            xw7.e().n(fo6Var, xw7.o4);
                                            fo6Var.f0 = false;
                                            fo6Var.s();
                                            fo6Var.l0 = false;
                                            fo6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i6 == 4 || i6 == 11) {
                                            do6Var2.setText(wi6.M0(2131752572, null));
                                        } else {
                                            do6Var2.setText(wi6.M0(2131745161, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", fo6Var.b);
                                        bundle.putString("ephone", fo6Var.e);
                                        bundle.putString("phoneFormated", fo6Var.d);
                                        bundle.putInt("prevType", fo6Var.i0);
                                        fo6Var.q();
                                        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                        tLMethod_auth_resendCode.phone_number = fo6Var.d;
                                        tLMethod_auth_resendCode.phone_code_hash = fo6Var.c;
                                        i5 = ((e) fo6Var.v0).currentAccount;
                                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod_auth_resendCode, new xn6(fo6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    fo6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(fo6Var.q0)));
                                    break;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(do6Var, n6f.e(-2, -2, 49));
                mm6 mm6Var = new mm6(context, b2);
                this.x = mm6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = fw3.e;
                    loadAnimation.setInterpolator(interpolator);
                    mm6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    mm6Var.setOutAnimation(loadAnimation2);
                    do6 do6Var2 = new do6(this, context, (byte) 1);
                    this.y = do6Var2;
                    do6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    do6Var2.setTextSize(1, 15.0f);
                    do6Var2.setGravity(49);
                    do6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                    frameLayout4.addView(do6Var2, n6f.e(-1, -2, 17));
                    mm6Var.addView(frameLayout4, n6f.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = a73.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    mm6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    mm6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.G = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    int M = bm.M(6.0f);
                    int i5 = p0c.Fi;
                    int v0 = p0c.v0(null, i5, false);
                    int i6 = p0c.K9;
                    int v02 = p0c.v0(null, i6, false);
                    tx9 h0 = p0c.h0(M, M, M, M, v0, v02, v02);
                    n1c M2 = r1c.M(i5);
                    n1c M3 = r1c.M(i6);
                    linearLayout2.setBackground(h0);
                    r1c.j(linearLayout2, h0, M2, M3, null);
                    final byte b5 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: ao6
                        public final /* synthetic */ fo6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            byte b52 = b5;
                            fo6 fo6Var = this.b;
                            switch (b52) {
                                case 0:
                                    fo6Var.c(true);
                                    break;
                                case 1:
                                    do6 do6Var22 = fo6Var.w;
                                    if (fo6Var.b0 <= 0 || fo6Var.U == null) {
                                        fo6Var.l0 = true;
                                        do6Var22.invalidate();
                                        r1c.X(do6Var22, p0c.C6, null);
                                        int i62 = fo6Var.j0;
                                        byte b6 = 0;
                                        if (i62 != 4 && i62 != 2 && i62 != 17 && i62 != 16 && i62 != 11 && i62 != 15) {
                                            if (i62 == 3) {
                                                bm.C3(false);
                                                xw7.e().n(fo6Var, xw7.o4);
                                                fo6Var.f0 = false;
                                                fo6Var.s();
                                                fo6Var.l0 = false;
                                                fo6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i62 == 4 || i62 == 11) {
                                                do6Var22.setText(wi6.M0(2131752572, null));
                                            } else {
                                                do6Var22.setText(wi6.M0(2131745161, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", fo6Var.b);
                                            bundle.putString("ephone", fo6Var.e);
                                            bundle.putString("phoneFormated", fo6Var.d);
                                            bundle.putInt("prevType", fo6Var.i0);
                                            fo6Var.q();
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = fo6Var.d;
                                            tLMethod_auth_resendCode.phone_code_hash = fo6Var.c;
                                            i52 = ((e) fo6Var.v0).currentAccount;
                                            ConnectionsManager.getInstance(i52).sendRequest(tLMethod_auth_resendCode, new xn6(fo6Var, bundle, b6), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        fo6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(fo6Var.q0)));
                                        break;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    mm6Var.addView(linearLayout2, n6f.c(52.0f, -1));
                    fd9 fd9Var2 = new fd9(context);
                    this.H = fd9Var2;
                    fd9Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(fd9Var2, n6f.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(wi6.M0(2131747398, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(bm.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.F = textView7;
                textView7.setText(wi6.M0(2131742235, null));
                textView7.setLineSpacing(bm.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
                mm6Var.addView(textView7, n6f.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(mm6Var, n6f.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, n6f.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(mm6Var, n6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                on9.b(mm6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new sy5(this, context, (byte) 12));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, n6f.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i3 = 128;
                float f = 128;
                cd9Var = new cd9(R.raw.code_laptop, bm.M(f), bm.M(f), true, null);
                this.a = cd9Var;
            } else {
                float f2 = 64;
                cd9 cd9Var3 = new cd9(R.raw.sms_incoming_info, bm.M(f2), bm.M(f2), true, null);
                this.a = cd9Var3;
                this.Q = new cd9(R.raw.phone_stars_to_dots, bm.M(f2), bm.M(f2), true, null);
                this.R = new cd9(R.raw.phone_dots, bm.M(f2), bm.M(f2), true, null);
                this.S = new cd9(R.raw.phone_dots_to_stars, bm.M(f2), bm.M(f2), true, null);
                cd9Var = cd9Var3;
            }
            fd9 fd9Var3 = new fd9(context);
            this.s = fd9Var3;
            fd9Var3.setAnimation(cd9Var);
            if (i == 1 && !bm.Q1()) {
                fd9Var3.setTranslationY(-bm.M(24.0f));
            }
            frameLayout6.addView(fd9Var3, n6f.d(i3, i3, 51, 0.0f, 0.0f, 0.0f, (i != 1 || bm.Q1()) ? 0.0f : -bm.M(16.0f)));
            if (M0 == null) {
                M0 = wi6.M0(i == 1 ? 2131745156 : 2131745150, null);
            }
            textView2.setText(M0);
            addView(textView2, n6f.t(-2, -2, 49, 0, 18, 0, 0));
            int i7 = i == 15 ? 16 : 0;
            addView(textView, n6f.t(-2, -2, 49, i7, 17, i7, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i != 3) {
        }
        this.f.setVisibility(8);
        dm6 dm6Var2 = new dm6(cp6Var, context);
        this.h = dm6Var2;
        int i42 = p0c.C6;
        r1c.G(dm6Var2, i42, null);
        r1c.X(dm6Var2, i42, cp6Var.getResourceProvider());
        dm6Var2.setTextSize(1, 14.0f);
        dm6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        dm6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        final byte b42 = 0;
        dm6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ao6
            public final /* synthetic */ fo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i52;
                byte b52 = b42;
                fo6 fo6Var = this.b;
                switch (b52) {
                    case 0:
                        fo6Var.c(true);
                        break;
                    case 1:
                        do6 do6Var22 = fo6Var.w;
                        if (fo6Var.b0 <= 0 || fo6Var.U == null) {
                            fo6Var.l0 = true;
                            do6Var22.invalidate();
                            r1c.X(do6Var22, p0c.C6, null);
                            int i62 = fo6Var.j0;
                            byte b6 = 0;
                            if (i62 != 4 && i62 != 2 && i62 != 17 && i62 != 16 && i62 != 11 && i62 != 15) {
                                if (i62 == 3) {
                                    bm.C3(false);
                                    xw7.e().n(fo6Var, xw7.o4);
                                    fo6Var.f0 = false;
                                    fo6Var.s();
                                    fo6Var.l0 = false;
                                    fo6Var.v();
                                    break;
                                }
                            } else {
                                if (i62 == 4 || i62 == 11) {
                                    do6Var22.setText(wi6.M0(2131752572, null));
                                } else {
                                    do6Var22.setText(wi6.M0(2131745161, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", fo6Var.b);
                                bundle.putString("ephone", fo6Var.e);
                                bundle.putString("phoneFormated", fo6Var.d);
                                bundle.putInt("prevType", fo6Var.i0);
                                fo6Var.q();
                                TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                tLMethod_auth_resendCode.phone_number = fo6Var.d;
                                tLMethod_auth_resendCode.phone_code_hash = fo6Var.c;
                                i52 = ((e) fo6Var.v0).currentAccount;
                                ConnectionsManager.getInstance(i52).sendRequest(tLMethod_auth_resendCode, new xn6(fo6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            fo6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(fo6Var.q0)));
                            break;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(dm6Var2, n6f.t(-2, -2, 1, 0, 18, 0, 0));
        dm6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.E = frameLayout42;
        do6 do6Var3 = new do6(this, context, (byte) 0);
        this.w = do6Var3;
        r1c.G(do6Var3, i42, null);
        do6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
        do6Var3.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        do6Var3.setTextSize(1, 15.0f);
        do6Var3.setGravity(51);
        do6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ao6
            public final /* synthetic */ fo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i52;
                byte b52 = b2;
                fo6 fo6Var = this.b;
                switch (b52) {
                    case 0:
                        fo6Var.c(true);
                        break;
                    case 1:
                        do6 do6Var22 = fo6Var.w;
                        if (fo6Var.b0 <= 0 || fo6Var.U == null) {
                            fo6Var.l0 = true;
                            do6Var22.invalidate();
                            r1c.X(do6Var22, p0c.C6, null);
                            int i62 = fo6Var.j0;
                            byte b6 = 0;
                            if (i62 != 4 && i62 != 2 && i62 != 17 && i62 != 16 && i62 != 11 && i62 != 15) {
                                if (i62 == 3) {
                                    bm.C3(false);
                                    xw7.e().n(fo6Var, xw7.o4);
                                    fo6Var.f0 = false;
                                    fo6Var.s();
                                    fo6Var.l0 = false;
                                    fo6Var.v();
                                    break;
                                }
                            } else {
                                if (i62 == 4 || i62 == 11) {
                                    do6Var22.setText(wi6.M0(2131752572, null));
                                } else {
                                    do6Var22.setText(wi6.M0(2131745161, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", fo6Var.b);
                                bundle.putString("ephone", fo6Var.e);
                                bundle.putString("phoneFormated", fo6Var.d);
                                bundle.putInt("prevType", fo6Var.i0);
                                fo6Var.q();
                                TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                tLMethod_auth_resendCode.phone_number = fo6Var.d;
                                tLMethod_auth_resendCode.phone_code_hash = fo6Var.c;
                                i52 = ((e) fo6Var.v0).currentAccount;
                                ConnectionsManager.getInstance(i52).sendRequest(tLMethod_auth_resendCode, new xn6(fo6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            fo6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(fo6Var.q0)));
                            break;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(do6Var3, n6f.e(-2, -2, 49));
        mm6 mm6Var2 = new mm6(context, b2);
        this.x = mm6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.F = textView72;
        textView72.setText(wi6.M0(2131742235, null));
        textView72.setLineSpacing(bm.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        mm6Var2.addView(textView72, n6f.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        on9.b(mm6Var2);
        if (i == 15) {
        }
    }

    public static void p(cd9 cd9Var) {
        if (cd9Var != null) {
            cd9Var.M(p0c.v0(null, p0c.J9, false), "Bubble");
            int i = p0c.A6;
            cd9Var.M(p0c.v0(null, i, false), "Phone");
            cd9Var.M(p0c.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        do6 do6Var = this.y;
        if (do6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (do6Var.getAlpha() != f) {
                do6Var.animate().cancel();
                do6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    public final void A(int i) {
        cd9 cd9Var = this.Q;
        if (cd9Var == null) {
            this.v0.K1(i, true);
            return;
        }
        if (this.T) {
            return;
        }
        this.T = true;
        cd9 cd9Var2 = this.a;
        byte b = 0;
        if (cd9Var2.b0 != cd9Var2.e[0] - 1) {
            cd9Var2.s0 = new yn6(this, i, b);
            return;
        }
        cd9Var.s0 = new rn6(this, (byte) 3);
        fd9 fd9Var = this.s;
        fd9Var.setAutoRepeat(false);
        cd9Var.J(0, false, false);
        fd9Var.setAnimation(cd9Var);
        fd9Var.d();
    }

    @Override // uya
    public final boolean a() {
        return (this.i0 == 3 || this.v0.B1()) ? false : true;
    }

    @Override // uya
    public final boolean b() {
        return true;
    }

    @Override // uya
    public final boolean c(boolean z) {
        int i;
        cp6 cp6Var = this.v0;
        byte b = 0;
        if (cp6Var.G != 0) {
            cp6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            cp6Var.T1(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
            String M0 = wi6.M0(2131751219, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.W2(wi6.a0("EditNumberInfo", null, 2131751218, this.b));
            alertDialog$Builder.j(wi6.M0(2131751997, null), null);
            alertDialog$Builder.g(wi6.M0(2131751291, null), new tn6(this, b));
            cp6Var.showDialog(deVar);
            return false;
        }
        this.g0 = false;
        z(true);
        TLMethod_auth_cancelCode tLMethod_auth_cancelCode = new TLMethod_auth_cancelCode();
        tLMethod_auth_cancelCode.phone_number = this.d;
        tLMethod_auth_cancelCode.phone_code_hash = this.c;
        i = ((e) cp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_cancelCode, new eh2(b), 10);
        t();
        s();
        this.I = null;
        int i3 = xw7.o4;
        byte b2 = this.i0;
        if (b2 == 15) {
            xw7.e().n(this, i3);
        } else if (b2 == 2) {
            bm.C3(false);
            xw7.e().n(this, i3);
        } else if (b2 == 3) {
            bm.B3(false);
            xw7.e().n(this, xw7.p4);
        }
        this.f0 = false;
        return true;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            lm2 lm2Var = this.f;
            if (lm2Var.f != null) {
                if (i == xw7.o4) {
                    lm2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == xw7.p4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (bm.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            bm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        hqa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // uya
    public final void e() {
        this.g0 = false;
    }

    @Override // uya
    public final void f() {
        int i = xw7.o4;
        byte b = this.i0;
        if (b == 15) {
            xw7.e().n(this, i);
        } else if (b == 2) {
            bm.C3(false);
            xw7.e().n(this, i);
        } else if (b == 3) {
            bm.B3(false);
            xw7.e().n(this, xw7.p4);
        }
        this.f0 = false;
        t();
        s();
    }

    @Override // uya
    public final void g() {
        Bundle bundle;
        this.l0 = false;
        this.g0 = false;
        if (this.k0 == 0 || (bundle = this.I) == null) {
            return;
        }
        bundle.putInt("timeout", this.b0);
    }

    @Override // uya
    public String getHeaderName() {
        byte b = this.i0;
        return (b == 3 || b == 11) ? this.b : wi6.M0(2131742201, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uya
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = xw7.o4;
        int i6 = this.v0.a;
        boolean z = this.g0;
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
        cp6 cp6Var = this.v0;
        byte b = 0;
        if (isEmpty) {
            cp6.N1(this.f, false);
            return;
        }
        int i7 = cp6Var.a;
        if (i7 < 1 || i7 > 4 || !this.f.e) {
            if (!cp6Var.B1() || str2.equals(SmsReceiver.e)) {
                this.g0 = true;
                byte b2 = this.i0;
                if (b2 == 15) {
                    xw7.e().n(this, i5);
                } else if (b2 == 2) {
                    bm.C3(false);
                    xw7.e().n(this, i5);
                } else if (b2 == 3) {
                    xw7.e().n(this, xw7.p4);
                }
                this.f0 = false;
                cp6 cp6Var2 = this.v0;
                byte b3 = cp6Var2.G;
                byte b4 = 22;
                if (b3 == 1) {
                    this.d = cp6Var2.H;
                    TLMethod_account_confirmPhone tLMethod_account_confirmPhone = new TLMethod_account_confirmPhone();
                    tLMethod_account_confirmPhone.phone_code = str2;
                    tLMethod_account_confirmPhone.phone_code_hash = this.c;
                    t();
                    lm2 lm2Var = this.f;
                    lm2Var.e = true;
                    ym2[] ym2VarArr = lm2Var.f;
                    int length = ym2VarArr.length;
                    while (b < length) {
                        ym2VarArr[b].C(0.0f);
                        b++;
                    }
                    i = ((e) this.v0).currentAccount;
                    A(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmPhone, new oz3(this, tLMethod_account_confirmPhone, b4), 2));
                    return;
                }
                if (b3 == 2) {
                    TLMethod_account_changePhone tLMethod_account_changePhone = new TLMethod_account_changePhone();
                    tLMethod_account_changePhone.phone_number = this.d;
                    tLMethod_account_changePhone.phone_code = str2;
                    tLMethod_account_changePhone.phone_code_hash = this.c;
                    t();
                    lm2 lm2Var2 = this.f;
                    lm2Var2.e = true;
                    for (ym2 ym2Var : lm2Var2.f) {
                        ym2Var.C(0.0f);
                    }
                    i2 = ((e) this.v0).currentAccount;
                    A(ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_changePhone, new ef5(this, (byte) 6), 2));
                    this.v0.U1(true, true);
                    return;
                }
                if (b3 == 4) {
                    this.d = cp6Var2.H;
                    t();
                    lm2 lm2Var3 = this.f;
                    lm2Var3.e = true;
                    for (ym2 ym2Var2 : lm2Var3.f) {
                        ym2Var2.C(0.0f);
                    }
                    String str3 = str2.equals(SmsReceiver.e) ? CallAudioDevice.NAME_AUTO : "manual";
                    int i8 = SmsReceiver.a;
                    i3 = ((e) this.v0).currentAccount;
                    Utilities.d.b(new ef7((Object) swa.n(i3), (Object) this.c, (Object) str2, i8, (Object) new p(this, str2, str3, b4), (byte) 27));
                    return;
                }
                TLMethod_auth_signIn tLMethod_auth_signIn = new TLMethod_auth_signIn();
                tLMethod_auth_signIn.phone_number = this.d;
                tLMethod_auth_signIn.phone_code = str2;
                tLMethod_auth_signIn.phone_code_hash = this.c;
                tLMethod_auth_signIn.auto_code_entry = this.i0 == 2 && str2.equals(SmsReceiver.e);
                t();
                lm2 lm2Var4 = this.f;
                lm2Var4.e = true;
                for (ym2 ym2Var3 : lm2Var4.f) {
                    ym2Var3.C(0.0f);
                }
                i4 = ((e) this.v0).currentAccount;
                A(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_signIn, new sn6(this, tLMethod_auth_signIn, b), 10));
                this.v0.U1(true, true);
            }
        }
    }

    @Override // uya
    public final void j() {
        byte b = 0;
        cd9 cd9Var = this.a;
        if (cd9Var != null) {
            cd9Var.I(0);
        }
        bm.h3(new rn6(this, b), cp6.D0);
    }

    @Override // uya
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
            lm2 lm2Var = this.f;
            if (lm2Var.f != null) {
                lm2Var.setText(string2);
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

    @Override // uya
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
            bundle.putBundle(nu9.k(b, "smsview_params_"), this.I);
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

    /* JADX WARN: Code restructure failed: missing block: B:201:0x0569, code lost:
    
        if (r7 == 16) goto L235;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0554  */
    @Override // uya
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        String W2;
        byte b;
        int i;
        String str;
        String string;
        int i2;
        String str2;
        int i3 = xw7.o4;
        byte b2 = 1;
        byte b3 = 0;
        if (bundle == null) {
            if (this.r0 == null || this.s0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            do6 do6Var = this.y;
            if (do6Var != null) {
                do6Var.setVisibility(0);
                r1c.X(this.y, p0c.C6, null);
                int i4 = this.j0;
                this.y.setText(bm.I2(wi6.M0(i4 == 17 ? 2131745639 : i4 == 16 ? 2131745637 : 2131745638, null), true, bm.M(1.0f), bm.M(1.0f)));
                return;
            }
            return;
        }
        this.f0 = true;
        byte b4 = this.i0;
        if (b4 == 15) {
            xw7.e().a(this, i3);
        } else if (b4 == 2) {
            bm.C3(true);
            xw7.e().a(this, i3);
        } else if (b4 == 3) {
            bm.B3(true);
            xw7.e().a(this, xw7.p4);
            if (z) {
                bm.g3(new fp3((byte) 29));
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
        boolean B1 = this.v0.B1();
        for (ym2 ym2Var : this.f.f) {
            ym2Var.setShowSoftInputOnFocusCompat(!B1 && (!a() || bm.E1()));
            if (B1) {
                ym2Var.setFocusable(false);
            }
            ym2Var.addTextChangedListener(new fn6(this, b2));
            ym2Var.setOnFocusChangeListener(new yt0(this, (byte) 12));
        }
        int i5 = this.k0;
        dm6 dm6Var = this.h;
        if (i5 == 17) {
            dm6Var.setVisibility(0);
            this.h.setText(bm.I2(wi6.M0(2131753740, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i5 == 16) {
            dm6Var.setVisibility(0);
            this.h.setText(bm.I2(wi6.M0(2131753739, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else {
            dm6Var.setVisibility(8);
        }
        if (this.b != null) {
            String f = mh8.g().f(this.b);
            cp6 cp6Var = this.v0;
            if (cp6Var.G == 1) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.a0("CancelAccountResetInfo2", null, 2131752562, mh8.g().f("+" + f))));
                int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                    this.n.setMovementMethod(new xl(b3));
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new clc("tg://settings/change_number", (gzb) null), indexOf, lastIndexOf - 1, 33);
                }
                W2 = spannableStringBuilder;
            } else if (cp6Var.B1() && this.i0 == 2) {
                W2 = bm.W2(wi6.a0(null, null, 2131744879, wi6.a(f)));
            } else {
                byte b5 = this.i0;
                W2 = b5 == 1 ? bm.W2(wi6.a0("SentAppCodeWithPhone", null, 2131745155, wi6.a(f))) : b5 == 2 ? bm.W2(wi6.a0("SentSmsCode", null, 2131745151, wi6.a(f))) : b5 == 3 ? bm.W2(wi6.a0("SentCallCode", null, 2131745154, wi6.a(f))) : b5 == 4 ? bm.W2(wi6.a0("SentCallOnly", null, 2131745153, wi6.a(f))) : b5 == 15 ? bm.W2(wi6.a0("SentFragmentCode", null, 2131745152, wi6.a(f))) : "";
            }
            this.n.setText(W2);
            byte b6 = this.i0;
            if (b6 != 15) {
                if (b6 == 1) {
                    int i6 = this.j0;
                    if (i6 == 3 || i6 == 4 || i6 == 11) {
                        this.y.setText(wi6.M0(2131751400, null));
                    } else {
                        do6 do6Var2 = this.y;
                        if (i6 == 15) {
                            do6Var2.setText(wi6.M0(2131751403, null));
                        } else if (i6 == 0) {
                            do6Var2.setText(wi6.M0(2131751405, null));
                        } else {
                            do6Var2.setText(wi6.M0(2131751399, null));
                        }
                    }
                } else {
                    this.y.setText(wi6.M0(2131751405, null));
                }
                if (this.v0.G == 4) {
                    this.y.setText(wi6.M0(2131744892, null));
                }
            }
            if (this.v0.B1()) {
                bm.x1(this.f.f[0]);
            } else if (this.i0 != 3) {
                this.v0.W1(this.f.f[0]);
                this.f.f[0].requestFocus();
            } else {
                bm.x1(this.f.f[0]);
            }
            t();
            s();
            this.d0 = System.currentTimeMillis();
            byte b7 = this.i0;
            if (b7 == 1) {
                setProblemTextVisible(true);
                this.w.setVisibility(8);
                do6 do6Var3 = this.y;
                if (do6Var3 != null) {
                    do6Var3.setVisibility(0);
                }
            } else if (b7 == 3) {
                int i7 = this.j0;
                if (i7 == 4 || i7 == 2) {
                    i2 = 2131744852;
                } else {
                    i2 = 2131744852;
                    if (i7 != 17 && i7 != 16 && i7 != 11) {
                        this.w.setVisibility(8);
                        if (z) {
                            String str3 = this.m0;
                            try {
                                Cursor query = a.b.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date"}, "type IN (3,1,5)", null, Build.VERSION.SDK_INT >= 26 ? "date DESC" : "date DESC LIMIT 5");
                                while (query.moveToNext()) {
                                    try {
                                        String string2 = query.getString(0);
                                        long j = query.getLong(1);
                                        if (l21.a) {
                                            zf4.d("number = " + string2);
                                        }
                                        if (Math.abs(System.currentTimeMillis() - j) < 3600000 && bm.x(str3, string2)) {
                                            query.close();
                                            str2 = string2;
                                            break;
                                        }
                                    } finally {
                                    }
                                }
                                query.close();
                            } catch (Exception e) {
                                zf4.g(e, true);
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
                                int i8 = this.j0;
                                if (i8 == 4 || i8 == 2 || i8 == 17 || i8 == 16 || i8 == 11) {
                                    r();
                                }
                            }
                        }
                    }
                }
                setProblemTextVisible(false);
                this.w.setVisibility(0);
                this.y.setVisibility(8);
                int i9 = this.j0;
                if (i9 == 4 || i9 == 11) {
                    this.w.setText(wi6.a0("CallAvailableIn", null, 2131752605, 1, 0));
                } else if (i9 == 2 || i9 == 17 || i9 == 16) {
                    this.w.setText(wi6.a0("SmsAvailableIn", null, i2, 1, 0));
                }
                if (z) {
                }
                str2 = null;
                if (str2 == null) {
                }
            } else {
                if (b7 == 2) {
                    int i10 = this.j0;
                    if (i10 == 2 || i10 == 17) {
                        i = 16;
                    } else {
                        i = 16;
                        b = (i10 == 16 || i10 == 4 || i10 == 3) ? (byte) 4 : (byte) 4;
                    }
                    if (i10 == 2 || i10 == 17 || i10 == i) {
                        this.w.setText(wi6.a0("SmsAvailableIn", null, 2131744852, 1, 0));
                    } else {
                        this.w.setText(wi6.a0("CallAvailableIn", null, 2131752605, 2, 0));
                    }
                    setProblemTextVisible(this.b0 < 1000);
                    this.w.setVisibility(this.b0 < 1000 ? 8 : 0);
                    do6 do6Var4 = this.y;
                    if (do6Var4 != null) {
                        do6Var4.setVisibility(this.b0 < 1000 ? 0 : 8);
                    }
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                    String string3 = sharedPreferences.getString("sms_hash", null);
                    if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                        if (string.contains(string3 + "|") && !this.v0.y) {
                            str = string.substring(string.indexOf(xw7.H1) + 1);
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
                }
                if (b7 == b) {
                    int i11 = this.j0;
                    int i12 = (i11 == 2 || i11 == 17 || i11 == 11) ? 16 : 16;
                    if (i11 == 2 || i11 == 17 || i11 == i12) {
                        this.w.setText(wi6.a0("SmsAvailableIn", null, 2131744852, 1, 0));
                    } else {
                        this.w.setText(wi6.a0("CallAvailableIn", null, 2131752605, 2, 0));
                    }
                    setProblemTextVisible(this.b0 < 1000);
                    this.w.setVisibility(this.b0 < 1000 ? 8 : 0);
                    do6 do6Var5 = this.y;
                    if (do6Var5 != null) {
                        do6Var5.setVisibility(this.b0 < 1000 ? 0 : 8);
                    }
                    r();
                }
                if (b7 == 11) {
                    int i13 = this.j0;
                    if (i13 == 4 || i13 == 2 || i13 == 17 || i13 == 16 || i13 == 11) {
                        setProblemTextVisible(false);
                        this.w.setVisibility(0);
                        this.y.setVisibility(8);
                        int i14 = this.j0;
                        if (i14 == 4 || i14 == 11) {
                            this.w.setText(wi6.a0("CallAvailableIn", null, 2131752605, 1, 0));
                        } else if (i14 == 2 || i14 == 17 || i14 == 16) {
                            this.w.setText(wi6.a0("SmsAvailableIn", null, 2131744852, 1, 0));
                        }
                        r();
                    }
                } else {
                    this.w.setVisibility(8);
                    do6 do6Var6 = this.y;
                    if (do6Var6 != null) {
                        do6Var6.setVisibility(0);
                    }
                    setProblemTextVisible(false);
                    q();
                }
            }
            if (this.i0 == 11) {
                String str5 = this.n0;
                for (int i15 = 0; i15 < this.p0; i15++) {
                    str5 = ho4.o(str5, "0");
                }
                String f2 = mh8.g().f("+" + str5);
                for (int i16 = 0; i16 < this.p0; i16++) {
                    int lastIndexOf2 = f2.lastIndexOf("0");
                    if (lastIndexOf2 >= 0) {
                        f2 = f2.substring(0, lastIndexOf2);
                    }
                }
                this.J.setText(f2.replaceAll("\\)", "").replaceAll("\\(", ""));
            }
        }
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lm2 lm2Var = this.f;
            if (i >= lm2Var.f.length) {
                lm2Var.postDelayed(new n86(this, runnable, (byte) 27), (r2.length * 75) + 400);
                return;
            } else {
                lm2Var.postDelayed(new yn6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ym2[] ym2VarArr;
        super.onConfigurationChanged(configuration);
        lm2 lm2Var = this.f;
        if (lm2Var == null || (ym2VarArr = lm2Var.f) == null) {
            return;
        }
        for (ym2 ym2Var : ym2VarArr) {
            ym2Var.setShowSoftInputOnFocusCompat(!a() || bm.E1());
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
        this.V.schedule(new eo6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = p0c.x6;
        do6 do6Var = this.w;
        r1c.X(do6Var, i, null);
        do6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new eo6(this, (byte) 1), 0L, 1000L);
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
            zf4.g(e, true);
        }
    }

    public final void t() {
        do6 do6Var = this.w;
        int i = p0c.x6;
        r1c.X(do6Var, i, null);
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
            zf4.g(e, true);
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
                zf4.g(e, true);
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
                    zf4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = bm.a;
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
                    sb2.append((int) l21.d);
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
            sb2.append((int) l21.d);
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
            this.v0.I1(wi6.M0(R.string.AppName, null), wi6.M0(2131747796, "NoMailInstalled"));
        }
    }

    @Override // uya
    public final void updateColors() {
        int v0 = p0c.v0(null, this.v0.G == 1 ? p0c.A6 : p0c.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(p0c.v0(null, p0c.J9, false));
        int i = p0c.A6;
        this.r.setTextColor(p0c.v0(null, i, false));
        byte b = this.i0;
        if (b == 11) {
            int i2 = p0c.s6;
            this.K.setTextColor(p0c.v0(null, i2, false));
            this.L.setTextColor(p0c.v0(null, i2, false));
            int v02 = p0c.v0(null, p0c.f6, false);
            int i3 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cp6.u1(this.M, v02, i3, mode);
            this.O = v02;
            int v03 = p0c.v0(null, i, false);
            cp6.u1(this.N, v03, this.P, mode);
            this.P = v03;
            this.J.setTextColor(p0c.v0(null, i, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        lm2 lm2Var = this.f;
        if (lm2Var != null) {
            lm2Var.invalidate();
        }
        do6 do6Var = this.w;
        Integer num = (Integer) do6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(p0c.x6);
        }
        do6Var.setTextColor(p0c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(p0c.v0(null, p0c.k6, false));
        }
        this.F.setTextColor(p0c.v0(null, p0c.k7, false));
    }

    public final void v() {
        int i;
        if (this.g0 || this.l0) {
            return;
        }
        cp6 cp6Var = this.v0;
        if (cp6Var.u0) {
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
        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
        tLMethod_auth_resendCode.phone_number = this.d;
        tLMethod_auth_resendCode.phone_code_hash = this.c;
        i = ((e) cp6Var).currentAccount;
        A(ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new xn6(this, bundle, (byte) 1), 10));
    }

    public final void w(String str, TL_account.inputSimInfo inputsiminfo, TL_account.inputSimStatus inputsimstatus, String str2, boolean z) {
        int i;
        TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = new TLMethod_account_confirmSimBind();
        tLMethod_account_confirmSimBind.phone_code = str;
        tLMethod_account_confirmSimBind.phone_code_hash = this.c;
        tLMethod_account_confirmSimBind.sim = inputsiminfo;
        tLMethod_account_confirmSimBind.status = inputsimstatus;
        i = ((e) this.v0).currentAccount;
        A(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmSimBind, new un6(this, inputsimstatus, inputsiminfo, str2, z, str, tLMethod_account_confirmSimBind), 2));
    }

    public final void y() {
        lm2 lm2Var = this.f;
        try {
            lm2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            ym2[] ym2VarArr = lm2Var.f;
            if (i >= ym2VarArr.length) {
                break;
            }
            ym2VarArr[i].setText("");
            lm2Var.f[i].B(1.0f);
            i++;
        }
        mm6 mm6Var = this.x;
        if (mm6Var.getCurrentView() != this.F) {
            mm6Var.showNext();
        }
        lm2Var.f[0].requestFocus();
        bm.E3(this.i0 == 11 ? 3.5f : 10.0f, lm2Var, new rn6(this, (byte) 7));
        rn6 rn6Var = this.u0;
        removeCallbacks(rn6Var);
        postDelayed(rn6Var, 5000L);
        this.t0 = true;
    }

    public final void z(boolean z) {
        byte b = 1;
        if (this.Q == null) {
            this.v0.H1(z, true);
            return;
        }
        if (this.T) {
            this.T = false;
            this.s.setAutoRepeat(false);
            cd9 cd9Var = this.R;
            cd9Var.G(0);
            cd9Var.O(cd9Var.e[0] - 1, new rn6(this, b));
        }
    }
}
