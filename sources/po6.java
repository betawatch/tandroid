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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class po6 extends axa implements ax7 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final lc9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final ic9 T;
    public final ic9 U;
    public final ic9 V;
    public boolean W;
    public final ic9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final vl2 f;
    public int f0;
    public double g0;
    public final lm6 h;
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
    public final lc9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public y8d v0;
    public final no6 w;
    public boolean w0;
    public final um6 x;
    public final co6 x0;
    public final no6 y;
    public final /* synthetic */ kp6 y0;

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
    public po6(kp6 kp6Var, Context context, int i) {
        super(context);
        ic9 ic9Var;
        ViewGroup viewGroup;
        this.y0 = kp6Var;
        this.d0 = new Object();
        this.e0 = 60000;
        this.f0 = 15000;
        this.k0 = "";
        byte b = 0;
        this.o0 = false;
        this.p0 = "*";
        this.q0 = "";
        this.x0 = new co6(this, (byte) 2);
        this.l0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        eu2.t(textView2, 1, 18.0f);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        byte b3 = kp6Var.J;
        String M0 = b3 != 1 ? b3 != 4 ? null : fj6.M0(2131744841, null) : fj6.M0(2131752531, null);
        if (i == 11) {
            textView2.setText(M0 == null ? fj6.M0(2131748012, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.P = imageView;
            ImageView imageView2 = new ImageView(context);
            this.Q = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, euh.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, euh.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.N = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(nm.M(2.0f), 1.0f);
            textView3.setText(nm.X2(fj6.M0(2131748014, null)));
            addView(textView3, euh.t(-1, -2, 49, 36, 16, 36, 0));
            mo6 mo6Var = new mo6(this, context, b);
            this.f = mo6Var;
            LinearLayout j = y69.j(context, 0);
            TextView textView4 = new TextView(context);
            this.M = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(nm.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, euh.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(mo6Var, euh.o(-2, -1));
            addView(j, euh.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.O = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(nm.M(2.0f), 1.0f);
            textView5.setText(nm.X2(fj6.M0(2131748013, null)));
            addView(textView5, euh.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, euh.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, euh.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = nm.S1() ? 0 : nm.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, euh.e(-2, -2, 1));
                lc9 lc9Var = new lc9(context);
                this.s = lc9Var;
                ic9 ic9Var2 = new ic9(R.raw.phone_flash_call, nm.M(64.0f), nm.M(64.0f), true, null);
                this.a = ic9Var2;
                lc9Var.setAnimation(ic9Var2);
                frameLayout3.addView(lc9Var, euh.c(64.0f, 64));
                textView2.setText(M0 == null ? fj6.M0(2131742138, null) : M0);
                linearLayout.addView(textView2, euh.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, euh.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    mo6 mo6Var2 = new mo6(this, context, b2);
                    this.f = mo6Var2;
                    addView(mo6Var2, euh.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i != 3 || kp6Var.I1()) {
                    this.f.setVisibility(8);
                }
                lm6 lm6Var = new lm6(kp6Var, context);
                this.h = lm6Var;
                int i3 = yle.C6;
                ane.G(lm6Var, i3, null);
                ane.X(lm6Var, i3, kp6Var.getResourceProvider());
                lm6Var.setTextSize(1, 14.0f);
                lm6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                lm6Var.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                final byte b4 = 0;
                lm6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ko6
                    public final /* synthetic */ po6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b4;
                        po6 po6Var = this.b;
                        switch (b5) {
                            case 0:
                                po6Var.c(true);
                                break;
                            case 1:
                                no6 no6Var = po6Var.w;
                                if (po6Var.e0 <= 0 || po6Var.a0 == null) {
                                    po6Var.o0 = true;
                                    no6Var.invalidate();
                                    ane.X(no6Var, yle.C6, null);
                                    int i5 = po6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            nm.D3(false);
                                            ex7.e().n(po6Var, ex7.p4);
                                            po6Var.i0 = false;
                                            po6Var.t();
                                            po6Var.o0 = false;
                                            po6Var.w();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            no6Var.setText(fj6.M0(2131752540, null));
                                        } else {
                                            no6Var.setText(fj6.M0(2131745100, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", po6Var.b);
                                        bundle.putString("ephone", po6Var.e);
                                        bundle.putString("phoneFormated", po6Var.d);
                                        bundle.putInt("prevType", po6Var.l0);
                                        po6Var.r();
                                        rrd rrdVar = new rrd();
                                        rrdVar.phone_number = po6Var.d;
                                        rrdVar.phone_code_hash = po6Var.c;
                                        i4 = ((e) po6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new ho6(po6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    po6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(po6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(lm6Var, euh.t(-2, -2, 1, 0, 18, 0, 0));
                lm6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.H = frameLayout4;
                no6 no6Var = new no6(this, context, (byte) 0);
                this.w = no6Var;
                ane.G(no6Var, i3, null);
                no6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                no6Var.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                no6Var.setTextSize(1, 15.0f);
                no6Var.setGravity(51);
                no6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ko6
                    public final /* synthetic */ po6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b2;
                        po6 po6Var = this.b;
                        switch (b5) {
                            case 0:
                                po6Var.c(true);
                                break;
                            case 1:
                                no6 no6Var2 = po6Var.w;
                                if (po6Var.e0 <= 0 || po6Var.a0 == null) {
                                    po6Var.o0 = true;
                                    no6Var2.invalidate();
                                    ane.X(no6Var2, yle.C6, null);
                                    int i5 = po6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            nm.D3(false);
                                            ex7.e().n(po6Var, ex7.p4);
                                            po6Var.i0 = false;
                                            po6Var.t();
                                            po6Var.o0 = false;
                                            po6Var.w();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            no6Var2.setText(fj6.M0(2131752540, null));
                                        } else {
                                            no6Var2.setText(fj6.M0(2131745100, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", po6Var.b);
                                        bundle.putString("ephone", po6Var.e);
                                        bundle.putString("phoneFormated", po6Var.d);
                                        bundle.putInt("prevType", po6Var.l0);
                                        po6Var.r();
                                        rrd rrdVar = new rrd();
                                        rrdVar.phone_number = po6Var.d;
                                        rrdVar.phone_code_hash = po6Var.c;
                                        i4 = ((e) po6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new ho6(po6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    po6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(po6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(no6Var, euh.e(-2, -2, 49));
                um6 um6Var = new um6(context, b2);
                this.x = um6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = tw3.e;
                    loadAnimation.setInterpolator(interpolator);
                    um6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    um6Var.setOutAnimation(loadAnimation2);
                    no6 no6Var2 = new no6(this, context, (byte) 1);
                    this.y = no6Var2;
                    no6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
                    no6Var2.setTextSize(1, 15.0f);
                    no6Var2.setGravity(49);
                    no6Var2.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                    frameLayout4.addView(no6Var2, euh.e(-1, -2, 17));
                    um6Var.addView(frameLayout4, euh.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = i63.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    um6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    um6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.J = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    int M = nm.M(6.0f);
                    int i4 = yle.Fi;
                    int v0 = yle.v0(null, i4, false);
                    int i5 = yle.K9;
                    int v02 = yle.v0(null, i5, false);
                    qw9 h0 = yle.h0(M, M, M, M, v0, v02, v02);
                    wme M2 = ane.M(i4);
                    wme M3 = ane.M(i5);
                    linearLayout2.setBackground(h0);
                    ane.j(linearLayout2, h0, M2, M3, null);
                    final byte b5 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: ko6
                        public final /* synthetic */ po6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b52 = b5;
                            po6 po6Var = this.b;
                            switch (b52) {
                                case 0:
                                    po6Var.c(true);
                                    break;
                                case 1:
                                    no6 no6Var22 = po6Var.w;
                                    if (po6Var.e0 <= 0 || po6Var.a0 == null) {
                                        po6Var.o0 = true;
                                        no6Var22.invalidate();
                                        ane.X(no6Var22, yle.C6, null);
                                        int i52 = po6Var.m0;
                                        byte b6 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                nm.D3(false);
                                                ex7.e().n(po6Var, ex7.p4);
                                                po6Var.i0 = false;
                                                po6Var.t();
                                                po6Var.o0 = false;
                                                po6Var.w();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                no6Var22.setText(fj6.M0(2131752540, null));
                                            } else {
                                                no6Var22.setText(fj6.M0(2131745100, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", po6Var.b);
                                            bundle.putString("ephone", po6Var.e);
                                            bundle.putString("phoneFormated", po6Var.d);
                                            bundle.putInt("prevType", po6Var.l0);
                                            po6Var.r();
                                            rrd rrdVar = new rrd();
                                            rrdVar.phone_number = po6Var.d;
                                            rrdVar.phone_code_hash = po6Var.c;
                                            i42 = ((e) po6Var.y0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(rrdVar, new ho6(po6Var, bundle, b6), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        po6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(po6Var.t0)));
                                        break;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    um6Var.addView(linearLayout2, euh.c(52.0f, -1));
                    lc9 lc9Var2 = new lc9(context);
                    this.K = lc9Var2;
                    lc9Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(lc9Var2, euh.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(fj6.M0(2131747337, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(nm.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.I = textView7;
                textView7.setText(fj6.M0(2131742172, null));
                textView7.setLineSpacing(nm.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
                um6Var.addView(textView7, euh.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(um6Var, euh.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, euh.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(um6Var, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                cc7.b(um6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new wy5(this, context, (byte) 12));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, euh.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                ic9Var = new ic9(R.raw.code_laptop, nm.M(f), nm.M(f), true, null);
                this.a = ic9Var;
            } else {
                float f2 = 64;
                ic9 ic9Var3 = new ic9(R.raw.sms_incoming_info, nm.M(f2), nm.M(f2), true, null);
                this.a = ic9Var3;
                this.T = new ic9(R.raw.phone_stars_to_dots, nm.M(f2), nm.M(f2), true, null);
                this.U = new ic9(R.raw.phone_dots, nm.M(f2), nm.M(f2), true, null);
                this.V = new ic9(R.raw.phone_dots_to_stars, nm.M(f2), nm.M(f2), true, null);
                ic9Var = ic9Var3;
            }
            lc9 lc9Var3 = new lc9(context);
            this.s = lc9Var3;
            lc9Var3.setAnimation(ic9Var);
            if (i == 1 && !nm.Q1()) {
                lc9Var3.setTranslationY(-nm.M(24.0f));
            }
            frameLayout6.addView(lc9Var3, euh.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || nm.Q1()) ? 0.0f : -nm.M(16.0f)));
            if (M0 == null) {
                M0 = fj6.M0(i == 1 ? 2131745095 : 2131745089, null);
            }
            textView2.setText(M0);
            addView(textView2, euh.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, euh.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i != 3) {
        }
        this.f.setVisibility(8);
        lm6 lm6Var2 = new lm6(kp6Var, context);
        this.h = lm6Var2;
        int i32 = yle.C6;
        ane.G(lm6Var2, i32, null);
        ane.X(lm6Var2, i32, kp6Var.getResourceProvider());
        lm6Var2.setTextSize(1, 14.0f);
        lm6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        lm6Var2.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
        final byte b42 = 0;
        lm6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ko6
            public final /* synthetic */ po6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b42;
                po6 po6Var = this.b;
                switch (b52) {
                    case 0:
                        po6Var.c(true);
                        break;
                    case 1:
                        no6 no6Var22 = po6Var.w;
                        if (po6Var.e0 <= 0 || po6Var.a0 == null) {
                            po6Var.o0 = true;
                            no6Var22.invalidate();
                            ane.X(no6Var22, yle.C6, null);
                            int i52 = po6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    nm.D3(false);
                                    ex7.e().n(po6Var, ex7.p4);
                                    po6Var.i0 = false;
                                    po6Var.t();
                                    po6Var.o0 = false;
                                    po6Var.w();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    no6Var22.setText(fj6.M0(2131752540, null));
                                } else {
                                    no6Var22.setText(fj6.M0(2131745100, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", po6Var.b);
                                bundle.putString("ephone", po6Var.e);
                                bundle.putString("phoneFormated", po6Var.d);
                                bundle.putInt("prevType", po6Var.l0);
                                po6Var.r();
                                rrd rrdVar = new rrd();
                                rrdVar.phone_number = po6Var.d;
                                rrdVar.phone_code_hash = po6Var.c;
                                i42 = ((e) po6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(rrdVar, new ho6(po6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            po6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(po6Var.t0)));
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(lm6Var2, euh.t(-2, -2, 1, 0, 18, 0, 0));
        lm6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.H = frameLayout42;
        no6 no6Var3 = new no6(this, context, (byte) 0);
        this.w = no6Var3;
        ane.G(no6Var3, i32, null);
        no6Var3.setLineSpacing(nm.M(2.0f), 1.0f);
        no6Var3.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
        no6Var3.setTextSize(1, 15.0f);
        no6Var3.setGravity(51);
        no6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ko6
            public final /* synthetic */ po6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b2;
                po6 po6Var = this.b;
                switch (b52) {
                    case 0:
                        po6Var.c(true);
                        break;
                    case 1:
                        no6 no6Var22 = po6Var.w;
                        if (po6Var.e0 <= 0 || po6Var.a0 == null) {
                            po6Var.o0 = true;
                            no6Var22.invalidate();
                            ane.X(no6Var22, yle.C6, null);
                            int i52 = po6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    nm.D3(false);
                                    ex7.e().n(po6Var, ex7.p4);
                                    po6Var.i0 = false;
                                    po6Var.t();
                                    po6Var.o0 = false;
                                    po6Var.w();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    no6Var22.setText(fj6.M0(2131752540, null));
                                } else {
                                    no6Var22.setText(fj6.M0(2131745100, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", po6Var.b);
                                bundle.putString("ephone", po6Var.e);
                                bundle.putString("phoneFormated", po6Var.d);
                                bundle.putInt("prevType", po6Var.l0);
                                po6Var.r();
                                rrd rrdVar = new rrd();
                                rrdVar.phone_number = po6Var.d;
                                rrdVar.phone_code_hash = po6Var.c;
                                i42 = ((e) po6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(rrdVar, new ho6(po6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            po6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(po6Var.t0)));
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(no6Var3, euh.e(-2, -2, 49));
        um6 um6Var2 = new um6(context, b2);
        this.x = um6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.I = textView72;
        textView72.setText(fj6.M0(2131742172, null));
        textView72.setLineSpacing(nm.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        um6Var2.addView(textView72, euh.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        cc7.b(um6Var2);
        if (i == 15) {
        }
    }

    public static void q(ic9 ic9Var) {
        if (ic9Var != null) {
            ic9Var.M(yle.v0(null, yle.J9, false), "Bubble");
            int i = yle.A6;
            ic9Var.M(yle.v0(null, i, false), "Phone");
            ic9Var.M(yle.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        no6 no6Var = this.y;
        if (no6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (no6Var.getAlpha() != f) {
                no6Var.animate().cancel();
                no6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    public final void A(int i) {
        ic9 ic9Var = this.T;
        if (ic9Var == null) {
            this.y0.R1(i, true);
            return;
        }
        if (this.W) {
            return;
        }
        this.W = true;
        ic9 ic9Var2 = this.a;
        byte b = 0;
        if (ic9Var2.e0 != ic9Var2.e[0] - 1) {
            ic9Var2.v0 = new io6(this, i, b);
            return;
        }
        ic9Var.v0 = new co6(this, (byte) 3);
        lc9 lc9Var = this.s;
        lc9Var.setAutoRepeat(false);
        ic9Var.J(0, false, false);
        lc9Var.setAnimation(ic9Var);
        lc9Var.d();
    }

    @Override // axa
    public final boolean a() {
        return (this.l0 == 3 || this.y0.I1()) ? false : true;
    }

    @Override // axa
    public final boolean b() {
        return true;
    }

    @Override // axa
    public final boolean c(boolean z) {
        int i;
        kp6 kp6Var = this.y0;
        byte b = 0;
        if (kp6Var.J != 0) {
            kp6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            kp6Var.a2(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
            String M0 = fj6.M0(2131751186, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(fj6.M0(2131751964, null), null);
            alertDialog$Builder.g(fj6.M0(2131751258, null), new eo6(this, b));
            kp6Var.showDialog(zeVar);
            return false;
        }
        this.j0 = false;
        z(true);
        frd frdVar = new frd();
        frdVar.phone_number = this.d;
        frdVar.phone_code_hash = this.c;
        i = ((e) kp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(frdVar, new bg1((byte) 2), 10);
        u();
        t();
        this.L = null;
        int i3 = ex7.p4;
        byte b2 = this.l0;
        if (b2 == 15) {
            ex7.e().n(this, i3);
        } else if (b2 == 2) {
            nm.D3(false);
            ex7.e().n(this, i3);
        } else if (b2 == 3) {
            nm.C3(false);
            ex7.e().n(this, ex7.q4);
        }
        this.i0 = false;
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                if (i == ex7.p4) {
                    vl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == ex7.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (nm.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            nm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        apa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // axa
    public final void e() {
        this.j0 = false;
    }

    @Override // axa
    public final void f() {
        int i = ex7.p4;
        byte b = this.l0;
        if (b == 15) {
            ex7.e().n(this, i);
        } else if (b == 2) {
            nm.D3(false);
            ex7.e().n(this, i);
        } else if (b == 3) {
            nm.C3(false);
            ex7.e().n(this, ex7.q4);
        }
        this.i0 = false;
        u();
        t();
    }

    @Override // axa
    public final void g() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 == 0 || (bundle = this.L) == null) {
            return;
        }
        bundle.putInt("timeout", this.e0);
    }

    @Override // axa
    public String getHeaderName() {
        byte b = this.l0;
        return (b == 3 || b == 11) ? this.b : fj6.M0(2131742138, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // axa
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = ex7.p4;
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
        kp6 kp6Var = this.y0;
        byte b = 0;
        if (isEmpty) {
            kp6.U1(this.f, false);
            return;
        }
        int i7 = kp6Var.a;
        if (i7 < 1 || i7 > 4 || !this.f.e) {
            if (!kp6Var.I1() || str2.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b2 = this.l0;
                if (b2 == 15) {
                    ex7.e().n(this, i5);
                } else if (b2 == 2) {
                    nm.D3(false);
                    ex7.e().n(this, i5);
                } else if (b2 == 3) {
                    ex7.e().n(this, ex7.q4);
                }
                this.i0 = false;
                kp6 kp6Var2 = this.y0;
                byte b3 = kp6Var2.J;
                byte b4 = 22;
                if (b3 == 1) {
                    this.d = kp6Var2.K;
                    smd smdVar = new smd();
                    smdVar.phone_code = str2;
                    smdVar.phone_code_hash = this.c;
                    u();
                    vl2 vl2Var = this.f;
                    vl2Var.e = true;
                    im2[] im2VarArr = vl2Var.f;
                    int length = im2VarArr.length;
                    while (b < length) {
                        im2VarArr[b].C(0.0f);
                        b++;
                    }
                    i = ((e) this.y0).currentAccount;
                    A(ConnectionsManager.getInstance(i).sendRequest(smdVar, new j04(this, smdVar, b4), 2));
                    return;
                }
                if (b3 == 2) {
                    nmd nmdVar = new nmd();
                    nmdVar.phone_number = this.d;
                    nmdVar.phone_code = str2;
                    nmdVar.phone_code_hash = this.c;
                    u();
                    vl2 vl2Var2 = this.f;
                    vl2Var2.e = true;
                    for (im2 im2Var : vl2Var2.f) {
                        im2Var.C(0.0f);
                    }
                    i2 = ((e) this.y0).currentAccount;
                    A(ConnectionsManager.getInstance(i2).sendRequest(nmdVar, new yj5(this, (byte) 5), 2));
                    this.y0.b2(true, true);
                    return;
                }
                if (b3 == 4) {
                    this.d = kp6Var2.K;
                    u();
                    vl2 vl2Var3 = this.f;
                    vl2Var3.e = true;
                    for (im2 im2Var2 : vl2Var3.f) {
                        im2Var2.C(0.0f);
                    }
                    String str3 = str2.equals(SmsReceiver.e) ? CallAudioDevice.NAME_AUTO : "manual";
                    int i8 = SmsReceiver.a;
                    i3 = ((e) this.y0).currentAccount;
                    Utilities.d.b(new xe7((Object) yua.n(i3), (Object) this.c, (Object) str2, i8, (Object) new p(this, str2, str3, b4), (byte) 27));
                    return;
                }
                vrd vrdVar = new vrd();
                vrdVar.phone_number = this.d;
                vrdVar.phone_code = str2;
                vrdVar.phone_code_hash = this.c;
                vrdVar.auto_code_entry = this.l0 == 2 && str2.equals(SmsReceiver.e);
                u();
                vl2 vl2Var4 = this.f;
                vl2Var4.e = true;
                for (im2 im2Var3 : vl2Var4.f) {
                    im2Var3.C(0.0f);
                }
                i4 = ((e) this.y0).currentAccount;
                A(ConnectionsManager.getInstance(i4).sendRequest(vrdVar, new do6(this, vrdVar, b), 10));
                this.y0.b2(true, true);
            }
        }
    }

    @Override // axa
    public final void j() {
        byte b = 0;
        ic9 ic9Var = this.a;
        if (ic9Var != null) {
            ic9Var.I(0);
        }
        nm.i3(new co6(this, b), kp6.G0);
    }

    @Override // axa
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
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                vl2Var.setText(string2);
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

    @Override // axa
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
            bundle.putBundle(mob.j(b, "smsview_params_"), this.L);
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

    /* JADX WARN: Code restructure failed: missing block: B:201:0x0568, code lost:
    
        if (r7 == 16) goto L235;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0553  */
    @Override // axa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        String X2;
        byte b;
        int i;
        String str;
        String string;
        int i2;
        String str2;
        int i3 = ex7.p4;
        byte b2 = 2;
        byte b3 = 0;
        if (bundle == null) {
            if (this.u0 == null || this.v0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            no6 no6Var = this.y;
            if (no6Var != null) {
                no6Var.setVisibility(0);
                ane.X(this.y, yle.C6, null);
                int i4 = this.m0;
                this.y.setText(nm.J2(fj6.M0(i4 == 17 ? 2131745578 : i4 == 16 ? 2131745576 : 2131745577, null), true, nm.M(1.0f), nm.M(1.0f)));
                return;
            }
            return;
        }
        this.i0 = true;
        byte b4 = this.l0;
        if (b4 == 15) {
            ex7.e().a(this, i3);
        } else if (b4 == 2) {
            nm.D3(true);
            ex7.e().a(this, i3);
        } else if (b4 == 3) {
            nm.C3(true);
            ex7.e().a(this, ex7.q4);
            if (z) {
                nm.h3(new ln6(b2));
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
        for (im2 im2Var : this.f.f) {
            im2Var.setShowSoftInputOnFocusCompat(!I1 && (!a() || nm.E1()));
            if (I1) {
                im2Var.setFocusable(false);
            }
            im2Var.addTextChangedListener(new i25(this, (byte) 7));
            im2Var.setOnFocusChangeListener(new lu0(this, (byte) 12));
        }
        int i5 = this.n0;
        lm6 lm6Var = this.h;
        if (i5 == 17) {
            lm6Var.setVisibility(0);
            this.h.setText(nm.J2(fj6.M0(2131753708, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i5 == 16) {
            lm6Var.setVisibility(0);
            this.h.setText(nm.J2(fj6.M0(2131753707, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else {
            lm6Var.setVisibility(8);
        }
        if (this.b != null) {
            String f = kh8.g().f(this.b);
            kp6 kp6Var = this.y0;
            if (kp6Var.J == 1) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.a0("CancelAccountResetInfo2", null, 2131752530, kh8.g().f("+" + f))));
                int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                    this.n.setMovementMethod(new jm(b3));
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new z6f("tg://settings/change_number", (oke) null), indexOf, lastIndexOf - 1, 33);
                }
                X2 = spannableStringBuilder;
            } else if (kp6Var.I1() && this.l0 == 2) {
                X2 = nm.X2(fj6.a0(null, null, 2131744818, fj6.a(f)));
            } else {
                byte b5 = this.l0;
                X2 = b5 == 1 ? nm.X2(fj6.a0("SentAppCodeWithPhone", null, 2131745094, fj6.a(f))) : b5 == 2 ? nm.X2(fj6.a0("SentSmsCode", null, 2131745090, fj6.a(f))) : b5 == 3 ? nm.X2(fj6.a0("SentCallCode", null, 2131745093, fj6.a(f))) : b5 == 4 ? nm.X2(fj6.a0("SentCallOnly", null, 2131745092, fj6.a(f))) : b5 == 15 ? nm.X2(fj6.a0("SentFragmentCode", null, 2131745091, fj6.a(f))) : "";
            }
            this.n.setText(X2);
            byte b6 = this.l0;
            if (b6 != 15) {
                if (b6 == 1) {
                    int i6 = this.m0;
                    if (i6 == 3 || i6 == 4 || i6 == 11) {
                        this.y.setText(fj6.M0(2131751367, null));
                    } else {
                        no6 no6Var2 = this.y;
                        if (i6 == 15) {
                            no6Var2.setText(fj6.M0(2131751370, null));
                        } else if (i6 == 0) {
                            no6Var2.setText(fj6.M0(2131751372, null));
                        } else {
                            no6Var2.setText(fj6.M0(2131751366, null));
                        }
                    }
                } else {
                    this.y.setText(fj6.M0(2131751372, null));
                }
                if (this.y0.J == 4) {
                    this.y.setText(fj6.M0(2131744831, null));
                }
            }
            if (this.y0.I1()) {
                nm.x1(this.f.f[0]);
            } else if (this.l0 != 3) {
                this.y0.d2(this.f.f[0]);
                this.f.f[0].requestFocus();
            } else {
                nm.x1(this.f.f[0]);
            }
            u();
            t();
            this.g0 = System.currentTimeMillis();
            byte b7 = this.l0;
            if (b7 == 1) {
                setProblemTextVisible(true);
                this.w.setVisibility(8);
                no6 no6Var3 = this.y;
                if (no6Var3 != null) {
                    no6Var3.setVisibility(0);
                }
            } else if (b7 == 3) {
                int i7 = this.m0;
                if (i7 == 4 || i7 == 2) {
                    i2 = 2131744791;
                } else {
                    i2 = 2131744791;
                    if (i7 != 17 && i7 != 16 && i7 != 11) {
                        this.w.setVisibility(8);
                        if (z) {
                            String str3 = this.p0;
                            try {
                                Cursor query = a.b.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date"}, "type IN (3,1,5)", null, Build.VERSION.SDK_INT >= 26 ? "date DESC" : "date DESC LIMIT 5");
                                while (query.moveToNext()) {
                                    try {
                                        String string2 = query.getString(0);
                                        long j = query.getLong(1);
                                        if (z21.a) {
                                            ug4.d("number = " + string2);
                                        }
                                        if (Math.abs(System.currentTimeMillis() - j) < 3600000 && nm.x(str3, string2)) {
                                            query.close();
                                            str2 = string2;
                                            break;
                                        }
                                    } finally {
                                    }
                                }
                                query.close();
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                        str2 = null;
                        if (str2 == null) {
                            h(str2);
                        } else {
                            String str4 = this.r0;
                            if (str4 != null) {
                                h(str4);
                            } else {
                                int i8 = this.m0;
                                if (i8 == 4 || i8 == 2 || i8 == 17 || i8 == 16 || i8 == 11) {
                                    s();
                                }
                            }
                        }
                    }
                }
                setProblemTextVisible(false);
                this.w.setVisibility(0);
                this.y.setVisibility(8);
                int i9 = this.m0;
                if (i9 == 4 || i9 == 11) {
                    this.w.setText(fj6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                } else if (i9 == 2 || i9 == 17 || i9 == 16) {
                    this.w.setText(fj6.a0("SmsAvailableIn", null, i2, 1, 0));
                }
                if (z) {
                }
                str2 = null;
                if (str2 == null) {
                }
            } else {
                if (b7 == 2) {
                    int i10 = this.m0;
                    if (i10 == 2 || i10 == 17) {
                        i = 16;
                    } else {
                        i = 16;
                        b = (i10 == 16 || i10 == 4 || i10 == 3) ? (byte) 4 : (byte) 4;
                    }
                    if (i10 == 2 || i10 == 17 || i10 == i) {
                        this.w.setText(fj6.a0("SmsAvailableIn", null, 2131744791, 1, 0));
                    } else {
                        this.w.setText(fj6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                    }
                    setProblemTextVisible(this.e0 < 1000);
                    this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                    no6 no6Var4 = this.y;
                    if (no6Var4 != null) {
                        no6Var4.setVisibility(this.e0 < 1000 ? 0 : 8);
                    }
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                    String string3 = sharedPreferences.getString("sms_hash", null);
                    if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                        if (string.contains(string3 + "|") && !this.y0.y) {
                            str = string.substring(string.indexOf(ex7.H1) + 1);
                            if (str == null) {
                                this.f.setCode(str);
                                h(null);
                            } else {
                                s();
                            }
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                }
                if (b7 == b) {
                    int i11 = this.m0;
                    int i12 = (i11 == 2 || i11 == 17 || i11 == 11) ? 16 : 16;
                    if (i11 == 2 || i11 == 17 || i11 == i12) {
                        this.w.setText(fj6.a0("SmsAvailableIn", null, 2131744791, 1, 0));
                    } else {
                        this.w.setText(fj6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                    }
                    setProblemTextVisible(this.e0 < 1000);
                    this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                    no6 no6Var5 = this.y;
                    if (no6Var5 != null) {
                        no6Var5.setVisibility(this.e0 < 1000 ? 0 : 8);
                    }
                    s();
                }
                if (b7 == 11) {
                    int i13 = this.m0;
                    if (i13 == 4 || i13 == 2 || i13 == 17 || i13 == 16 || i13 == 11) {
                        setProblemTextVisible(false);
                        this.w.setVisibility(0);
                        this.y.setVisibility(8);
                        int i14 = this.m0;
                        if (i14 == 4 || i14 == 11) {
                            this.w.setText(fj6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                        } else if (i14 == 2 || i14 == 17 || i14 == 16) {
                            this.w.setText(fj6.a0("SmsAvailableIn", null, 2131744791, 1, 0));
                        }
                        s();
                    }
                } else {
                    this.w.setVisibility(8);
                    no6 no6Var6 = this.y;
                    if (no6Var6 != null) {
                        no6Var6.setVisibility(0);
                    }
                    setProblemTextVisible(false);
                    r();
                }
            }
            if (this.l0 == 11) {
                String str5 = this.q0;
                for (int i15 = 0; i15 < this.s0; i15++) {
                    str5 = sh4.q(str5, "0");
                }
                String f2 = kh8.g().f("+" + str5);
                for (int i16 = 0; i16 < this.s0; i16++) {
                    int lastIndexOf2 = f2.lastIndexOf("0");
                    if (lastIndexOf2 >= 0) {
                        f2 = f2.substring(0, lastIndexOf2);
                    }
                }
                this.M.setText(f2.replaceAll("\\)", "").replaceAll("\\(", ""));
            }
        }
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            vl2 vl2Var = this.f;
            if (i >= vl2Var.f.length) {
                vl2Var.postDelayed(new dn6((Object) this, (Object) runnable, (byte) 7), (r2.length * 75) + 400);
                return;
            } else {
                vl2Var.postDelayed(new io6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        im2[] im2VarArr;
        super.onConfigurationChanged(configuration);
        vl2 vl2Var = this.f;
        if (vl2Var == null || (im2VarArr = vl2Var.f) == null) {
            return;
        }
        for (im2 im2Var : im2VarArr) {
            im2Var.setShowSoftInputOnFocusCompat(!a() || nm.E1());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.x0);
    }

    public final void r() {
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
        this.b0.schedule(new oo6(this, (byte) 0), 0L, 1000L);
    }

    public final void s() {
        if (this.a0 != null) {
            return;
        }
        int i = yle.x6;
        no6 no6Var = this.w;
        ane.X(no6Var, i, null);
        no6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new oo6(this, (byte) 1), 0L, 1000L);
    }

    public final void t() {
        try {
            synchronized (this.d0) {
                Timer timer = this.b0;
                if (timer != null) {
                    timer.cancel();
                    this.b0 = null;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void u() {
        no6 no6Var = this.w;
        int i = yle.x6;
        ane.X(no6Var, i, null);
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
            ug4.g(e, true);
        }
    }

    @Override // axa
    public final void updateColors() {
        int v0 = yle.v0(null, this.y0.J == 1 ? yle.A6 : yle.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(yle.v0(null, yle.J9, false));
        int i = yle.A6;
        this.r.setTextColor(yle.v0(null, i, false));
        byte b = this.l0;
        if (b == 11) {
            int i2 = yle.s6;
            this.N.setTextColor(yle.v0(null, i2, false));
            this.O.setTextColor(yle.v0(null, i2, false));
            int v02 = yle.v0(null, yle.f6, false);
            int i3 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            kp6.B1(this.P, v02, i3, mode);
            this.R = v02;
            int v03 = yle.v0(null, i, false);
            kp6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(yle.v0(null, i, false));
        }
        q(this.a);
        q(this.T);
        q(this.U);
        q(this.V);
        vl2 vl2Var = this.f;
        if (vl2Var != null) {
            vl2Var.invalidate();
        }
        no6 no6Var = this.w;
        Integer num = (Integer) no6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(yle.x6);
        }
        no6Var.setTextColor(yle.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(yle.v0(null, yle.k6, false));
        }
        this.I.setTextColor(yle.v0(null, yle.k7, false));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:2|3|(1:5)(1:89)|6|7|8|9|(1:11)(1:86)|(1:85)|(1:82)|(3:19|(4:22|(5:24|25|(1:27)(1:31)|28|29)(1:32)|30|20)|33)|35|36|(4:73|74|(1:76)(1:79)|77)(1:38)|39|40|41|(2:43|(13:45|46|47|48|(1:50)|51|(1:67)(1:55)|56|(1:58)(1:66)|59|(1:61)|62|64))|71|46|47|48|(0)|51|(1:53)|67|56|(0)(0)|59|(0)|62|64) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024d A[Catch: Exception -> 0x0281, TryCatch #4 {Exception -> 0x0281, blocks: (B:3:0x0005, B:6:0x006f, B:35:0x017f, B:39:0x01bb, B:46:0x01d9, B:51:0x01f1, B:55:0x0210, B:56:0x021b, B:59:0x023f, B:61:0x024d, B:62:0x025a, B:38:0x01b8, B:81:0x01b4, B:88:0x017c, B:9:0x00c8, B:11:0x00d4, B:13:0x00dc, B:16:0x00ec, B:19:0x00f8, B:20:0x00fc, B:22:0x0102, B:25:0x0112, B:28:0x0172, B:31:0x016e, B:82:0x00f2, B:85:0x00e6, B:74:0x0187, B:76:0x019d, B:79:0x01af), top: B:2:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(Context context) {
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
                ug4.g(e, true);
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
                    ug4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = nm.a;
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
                    sb2.append((int) z21.d);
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
            sb2.append((int) z21.d);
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
            this.y0.P1(fj6.M0(R.string.AppName, null), fj6.M0(2131747735, "NoMailInstalled"));
        }
    }

    public final void w() {
        int i;
        if (this.j0 || this.o0) {
            return;
        }
        kp6 kp6Var = this.y0;
        if (kp6Var.x0) {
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
        rrd rrdVar = new rrd();
        rrdVar.phone_number = this.d;
        rrdVar.phone_code_hash = this.c;
        i = ((e) kp6Var).currentAccount;
        A(ConnectionsManager.getInstance(i).sendRequest(rrdVar, new ho6(this, bundle, (byte) 1), 10));
    }

    public final void x(String str, hac hacVar, jac jacVar, String str2, boolean z) {
        int i;
        tmd tmdVar = new tmd();
        tmdVar.phone_code = str;
        tmdVar.phone_code_hash = this.c;
        tmdVar.sim = hacVar;
        tmdVar.status = jacVar;
        i = ((e) this.y0).currentAccount;
        A(ConnectionsManager.getInstance(i).sendRequest(tmdVar, new fo6(this, jacVar, hacVar, str2, z, str, tmdVar), 2));
    }

    public final void y() {
        vl2 vl2Var = this.f;
        try {
            vl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            im2[] im2VarArr = vl2Var.f;
            if (i >= im2VarArr.length) {
                break;
            }
            im2VarArr[i].setText("");
            vl2Var.f[i].B(1.0f);
            i++;
        }
        um6 um6Var = this.x;
        if (um6Var.getCurrentView() != this.I) {
            um6Var.showNext();
        }
        vl2Var.f[0].requestFocus();
        nm.F3(this.l0 == 11 ? 3.5f : 10.0f, vl2Var, new co6(this, (byte) 7));
        co6 co6Var = this.x0;
        removeCallbacks(co6Var);
        postDelayed(co6Var, 5000L);
        this.w0 = true;
    }

    public final void z(boolean z) {
        byte b = 1;
        if (this.T == null) {
            this.y0.O1(z, true);
            return;
        }
        if (this.W) {
            this.W = false;
            this.s.setAutoRepeat(false);
            ic9 ic9Var = this.U;
            ic9Var.G(0);
            ic9Var.O(ic9Var.e[0] - 1, new co6(this, b));
        }
    }
}
