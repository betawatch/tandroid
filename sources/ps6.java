// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ps6 extends o6b {
    public Bundle H;
    public boolean I;
    public GoogleSignInAccount J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public int S;
    public final boolean T;
    public final ns6 U;
    public boolean V;
    public final is6 W;
    public final ms6 a;
    public final is6 a0;
    public final TextView b;
    public final is6 b0;
    public final e9b c;
    public boolean c0;
    public final TextView d;
    public final /* synthetic */ ev6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final fv6 w;
    public final yj9 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ps6(ev6 ev6Var, Context context, boolean z) {
        super(context);
        int i;
        this.d0 = ev6Var;
        this.W = new is6(this, (byte) 4);
        this.a0 = new is6(this, (byte) 6);
        this.b0 = new is6(this, (byte) 7);
        this.T = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yj9 yj9Var = new yj9(context);
        this.x = yj9Var;
        if (!z || ev6Var.J == 3) {
            yj9Var.f(R.raw.email_check_inbox, j38.E1, j38.E1, null);
        } else {
            yj9Var.f(R.raw.email_setup_heart, j38.E1, j38.E1, null);
        }
        final byte b2 = 0;
        yj9Var.setAutoRepeat(false);
        frameLayout.addView(yj9Var, mgf.e(j38.E1, j38.E1, 1));
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, mgf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                ax2.t(textView, 1, 18.0f);
                textView.setText(xo6.M0(ev6Var.J != 3 ? 2131752066 : z ? 2131743065 : 2131752068, null));
                textView.setGravity(17);
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                e9b e9bVar = new e9b(null, context, false);
                this.c = e9bVar;
                e9bVar.setTextSize(1, 14.0f);
                e9bVar.setGravity(17);
                e9bVar.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(e9bVar, mgf.t(-2, -2, 1, 24, 8, 24, 0));
                ms6 ms6Var = new ms6((byte) 0, context, this);
                this.a = ms6Var;
                addView(ms6Var, mgf.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, cn.M(9.0f), cn.M(18.0f), cn.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new d33(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) xo6.M0(2131744874, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ls6
                    public final /* synthetic */ ps6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        ps6 ps6Var = this.b;
                        switch (b4) {
                            case 0:
                                j38.e().a(new te0(ps6Var, (byte) 1), j38.l5);
                                Context context2 = ps6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g41.h;
                                zkf.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                hj4 a = ocf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new x44(ps6Var, a, (byte) 25));
                                break;
                            case 1:
                                ps6Var.o();
                                break;
                            default:
                                TextView textView3 = ps6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ps6Var.p(false);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode.phone_number = ps6Var.P;
                                    tLMethod_auth_resendCode.phone_code_hash = ps6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ps6Var.M);
                                    bundle.putString("ephone", ps6Var.N);
                                    bundle.putString("phoneFormated", ps6Var.P);
                                    i2 = ((e) ps6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new zi5(ps6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                cn.X3(frameLayout2, ev6Var.J == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(xo6.M0(2131748373, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new r46(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(cn.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ls6
                    public final /* synthetic */ ps6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        ps6 ps6Var = this.b;
                        switch (b4) {
                            case 0:
                                j38.e().a(new te0(ps6Var, (byte) 1), j38.l5);
                                Context context2 = ps6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g41.h;
                                zkf.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                hj4 a = ocf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new x44(ps6Var, a, (byte) 25));
                                break;
                            case 1:
                                ps6Var.o();
                                break;
                            default:
                                TextView textView3 = ps6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ps6Var.p(false);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode.phone_number = ps6Var.P;
                                    tLMethod_auth_resendCode.phone_code_hash = ps6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ps6Var.M);
                                    bundle.putString("ephone", ps6Var.N);
                                    bundle.putString("phoneFormated", ps6Var.P);
                                    i2 = ((e) ps6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new zi5(ps6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                acVar2.setPadding(0, cn.M(16.0f), 0, cn.M(16.0f));
                acVar2.setVisibility(8);
                frameLayout2.addView(acVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(cn.M(2.0f), 1.0f);
                textView3.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(xo6.M0(2131745679, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: ls6
                    public final /* synthetic */ ps6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        ps6 ps6Var = this.b;
                        switch (b4) {
                            case 0:
                                j38.e().a(new te0(ps6Var, (byte) 1), j38.l5);
                                Context context2 = ps6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g41.h;
                                zkf.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                hj4 a = ocf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new x44(ps6Var, a, (byte) 25));
                                break;
                            case 1:
                                ps6Var.o();
                                break;
                            default:
                                TextView textView32 = ps6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    ps6Var.p(false);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode.phone_number = ps6Var.P;
                                    tLMethod_auth_resendCode.phone_code_hash = ps6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ps6Var.M);
                                    bundle.putString("ephone", ps6Var.N);
                                    bundle.putString("phoneFormated", ps6Var.P);
                                    i2 = ((e) ps6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new zi5(ps6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                cn.X3(textView3, false, 1.0f, true, false);
                fv6 fv6Var = new fv6(context);
                this.w = fv6Var;
                xh8.n(fv6Var);
                ns6 ns6Var = new ns6(context, b2);
                this.U = ns6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                m93 m93Var = zz3.e;
                loadAnimation.setInterpolator(m93Var);
                ns6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(m93Var);
                ns6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, mgf.e(-2, -2, 17));
                ns6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(xo6.M0(2131742204, "WrongCode"));
                textView4.setLineSpacing(cn.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                ns6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(ns6Var, mgf.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, mgf.e(-1, -2, 48));
                    frameLayout4.addView(fv6Var, mgf.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(ns6Var, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, mgf.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, mgf.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        ax2.t(textView5, 1, 18.0f);
        textView5.setText(xo6.M0(ev6Var.J != 3 ? 2131752066 : z ? 2131743065 : 2131752068, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView5, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        e9b e9bVar2 = new e9b(null, context, false);
        this.c = e9bVar2;
        e9bVar2.setTextSize(1, 14.0f);
        e9bVar2.setGravity(17);
        e9bVar2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(e9bVar2, mgf.t(-2, -2, 1, 24, 8, 24, 0));
        ms6 ms6Var2 = new ms6((byte) 0, context, this);
        this.a = ms6Var2;
        addView(ms6Var2, mgf.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        textView22.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, cn.M(9.0f), cn.M(18.0f), cn.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new d33(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131744874, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: ls6
            public final /* synthetic */ ps6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                ps6 ps6Var = this.b;
                switch (b4) {
                    case 0:
                        j38.e().a(new te0(ps6Var, (byte) 1), j38.l5);
                        Context context2 = ps6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g41.h;
                        zkf.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        hj4 a = ocf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new x44(ps6Var, a, (byte) 25));
                        break;
                    case 1:
                        ps6Var.o();
                        break;
                    default:
                        TextView textView32 = ps6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ps6Var.p(false);
                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                            tLMethod_auth_resendCode.phone_number = ps6Var.P;
                            tLMethod_auth_resendCode.phone_code_hash = ps6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ps6Var.M);
                            bundle.putString("ephone", ps6Var.N);
                            bundle.putString("phoneFormated", ps6Var.P);
                            i2 = ((e) ps6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new zi5(ps6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        cn.X3(frameLayout22, ev6Var.J == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(xo6.M0(2131748373, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new r46(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(cn.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: ls6
            public final /* synthetic */ ps6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                ps6 ps6Var = this.b;
                switch (b4) {
                    case 0:
                        j38.e().a(new te0(ps6Var, (byte) 1), j38.l5);
                        Context context2 = ps6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g41.h;
                        zkf.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        hj4 a = ocf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new x44(ps6Var, a, (byte) 25));
                        break;
                    case 1:
                        ps6Var.o();
                        break;
                    default:
                        TextView textView32 = ps6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ps6Var.p(false);
                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                            tLMethod_auth_resendCode.phone_number = ps6Var.P;
                            tLMethod_auth_resendCode.phone_code_hash = ps6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ps6Var.M);
                            bundle.putString("ephone", ps6Var.N);
                            bundle.putString("phoneFormated", ps6Var.P);
                            i2 = ((e) ps6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new zi5(ps6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        acVar22.setPadding(0, cn.M(16.0f), 0, cn.M(16.0f));
        acVar22.setVisibility(8);
        frameLayout22.addView(acVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(cn.M(2.0f), 1.0f);
        textView32.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(xo6.M0(2131745679, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: ls6
            public final /* synthetic */ ps6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                ps6 ps6Var = this.b;
                switch (b4) {
                    case 0:
                        j38.e().a(new te0(ps6Var, (byte) 1), j38.l5);
                        Context context2 = ps6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g41.h;
                        zkf.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        hj4 a = ocf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new x44(ps6Var, a, (byte) 25));
                        break;
                    case 1:
                        ps6Var.o();
                        break;
                    default:
                        TextView textView322 = ps6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            ps6Var.p(false);
                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                            tLMethod_auth_resendCode.phone_number = ps6Var.P;
                            tLMethod_auth_resendCode.phone_code_hash = ps6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ps6Var.M);
                            bundle.putString("ephone", ps6Var.N);
                            bundle.putString("phoneFormated", ps6Var.P);
                            i2 = ((e) ps6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new zi5(ps6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        cn.X3(textView32, false, 1.0f, true, false);
        fv6 fv6Var2 = new fv6(context);
        this.w = fv6Var2;
        xh8.n(fv6Var2);
        ns6 ns6Var2 = new ns6(context, b2);
        this.U = ns6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        m93 m93Var2 = zz3.e;
        loadAnimation3.setInterpolator(m93Var2);
        ns6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(m93Var2);
        ns6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, mgf.e(-2, -2, 17));
        ns6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(xo6.M0(2131742204, "WrongCode"));
        textView42.setLineSpacing(cn.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        ns6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, mgf.l(1.0f, -1, 0));
    }

    @Override // o6b
    public final void g() {
        if (this.L != 0) {
            cn.r(this.b0);
        }
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131743065, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o6b
    public final void h(String str) {
        TLMethod_auth_signIn tLMethod_auth_signIn;
        int i;
        if (this.I) {
            return;
        }
        cn.r(this.a0);
        ms6 ms6Var = this.a;
        byte b = 1;
        ms6Var.e = true;
        ep2[] ep2VarArr = ms6Var.f;
        byte b2 = 0;
        if (ep2VarArr != null) {
            for (ep2 ep2Var : ep2VarArr) {
                ep2Var.C(0.0f);
            }
        }
        String code = ms6Var.getCode();
        int length = code.length();
        ev6 ev6Var = this.d0;
        if (length == 0 && this.J == null) {
            if (ev6Var.getParentActivity() == null) {
                return;
            }
            try {
                ms6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (ep2 ep2Var2 : ms6Var.f) {
                ep2Var2.B(1.0f);
            }
            ms6Var.f[0].requestFocus();
            cn.E3(10.0f, ms6Var, new is6(this, b));
            return;
        }
        this.I = true;
        ev6Var.R1(0, true);
        if (ev6Var.J == 3) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
            tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode.code = code;
            tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
            tLMethod_auth_signIn = tLMethod_account_verifyEmail;
        } else if (this.R) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail2 = new TLMethod_account_verifyEmail();
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup.phone_number = this.P;
            tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.Q;
            tLMethod_account_verifyEmail2.purpose = tL_emailVerifyPurposeLoginSetup;
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode2.code = code;
            tLMethod_account_verifyEmail2.verification = tL_emailVerificationCode2;
            tLMethod_auth_signIn = tLMethod_account_verifyEmail2;
        } else {
            TLMethod_auth_signIn tLMethod_auth_signIn2 = new TLMethod_auth_signIn();
            tLMethod_auth_signIn2.phone_number = this.P;
            tLMethod_auth_signIn2.phone_code_hash = this.Q;
            if (this.J != null) {
                TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                tL_emailVerificationGoogle.token = this.J.b;
                tLMethod_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                tLMethod_auth_signIn = tLMethod_auth_signIn2;
            } else {
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode3.code = code;
                tLMethod_auth_signIn2.email_verification = tL_emailVerificationCode3;
                tLMethod_auth_signIn = tLMethod_auth_signIn2;
            }
        }
        ms6Var.e = true;
        ep2[] ep2VarArr2 = ms6Var.f;
        if (ep2VarArr2 != null) {
            for (ep2 ep2Var3 : ep2VarArr2) {
                ep2Var3.C(0.0f);
            }
        }
        i = ((e) ev6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_signIn, new fs6(this, code, b2), 10);
    }

    @Override // o6b
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            cn.h3(new is6(this, (byte) 8), ev6.G0);
        }
    }

    @Override // o6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.H = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // o6b
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.H;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override // o6b
    public final void m(Bundle bundle, boolean z) {
        if (bundle != null) {
            this.H = bundle;
            this.P = bundle.getString("phoneFormated");
            this.Q = this.H.getString("phoneHash");
            this.M = this.H.getString("phone");
            this.N = this.H.getString("ephone");
            this.R = this.H.getBoolean("setup");
            this.S = this.H.getInt("length");
            this.O = this.H.getString("email");
            this.K = this.H.getInt("resetAvailablePeriod");
            this.L = this.H.getInt("resetPendingDate");
            ev6 ev6Var = this.d0;
            byte b = ev6Var.J;
            int i = 8;
            FrameLayout frameLayout = this.h;
            e9b e9bVar = this.c;
            byte b2 = 0;
            if (b == 3) {
                e9bVar.setText(xo6.a0(null, null, 2131752065, this.O));
                cn.X3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                e9bVar.setText(xo6.a0(null, null, 2131743064, this.O));
                cn.X3(frameLayout, false, 1.0f, true, false);
            } else {
                cn.X3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.L == 0 ? 0 : 8);
                this.r.setVisibility(this.L != 0 ? 0 : 8);
                if (this.L != 0) {
                    q();
                }
            }
            int i2 = this.S;
            ms6 ms6Var = this.a;
            ms6Var.b(i2, 1);
            for (ep2 ep2Var : ms6Var.f) {
                ep2Var.setShowSoftInputOnFocusCompat(cn.E1());
                ep2Var.addTextChangedListener(new os6(this, b2));
                ep2Var.setOnFocusChangeListener(new qv0(this, (byte) 6));
            }
            ms6Var.setText("");
            if (!this.R && ev6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    c7c c7cVar = new c7c();
                    c7cVar.a |= 256;
                    c7cVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    c7cVar.c = i3;
                    spannableStringBuilder.setSpan(new d7c(c7cVar, 0), indexOf, i3, 0);
                }
                e9bVar.setText(cn.n0(xo6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            ev6Var.d2(ms6Var.f[0]);
            ms6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                cn.h3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                cn.h3(this.b0, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.J != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ms6 ms6Var = this.a;
            if (i >= ms6Var.f.length) {
                ms6Var.postDelayed(new pc6(this, runnable, (byte) 26), (r2.length * 75) + 400);
                return;
            } else {
                ms6Var.postDelayed(new n53((Object) this, i, (byte) 20), i * 75);
                i++;
            }
        }
    }

    public final void o() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.M);
        bundle.putString("ephone", this.N);
        bundle.putString("phoneFormated", this.P);
        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
        tLMethod_auth_resetLoginEmail.phone_number = this.P;
        tLMethod_auth_resetLoginEmail.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new gs6(this, bundle, tLMethod_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        cn.V3(this.f, z);
        cn.V3(this.h, (z || this.d0.J == 3 || this.T) ? false : true);
        fv6 fv6Var = this.w;
        if (fv6Var.getVisibility() != 8) {
            fv6Var.setLayoutParams(mgf.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            fv6Var.requestLayout();
        }
    }

    public final void q() {
        String a0;
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() / 1000));
        int i = this.L;
        byte b = 0;
        ac acVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            acVar.setVisibility(0);
            acVar.setText(xo6.M0(2131748367, null));
            cn.h3(new is6(this, b), 1000L);
            return;
        }
        int i2 = currentTimeMillis / 86400;
        int i3 = currentTimeMillis % 86400;
        int i4 = i3 / 3600;
        int i5 = i3 % 3600;
        int i6 = i5 / 60;
        int i7 = i5 % 60;
        if (i4 >= 16) {
            i2++;
        }
        if (i2 != 0) {
            a0 = xo6.a0(null, null, 2131748370, xo6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = xo6.a0(null, null, 2131748370, sb.toString());
        }
        String a02 = xo6.a0(null, null, 2131748369, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new fx4(l8c.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        cn.h3(this.b0, 1000L);
    }

    @Override // o6b
    public final void updateColors() {
        this.b.setTextColor(l8c.v0(null, l8c.A6, false));
        int i = l8c.x6;
        this.c.setTextColor(l8c.v0(null, i, false));
        int i2 = l8c.k6;
        this.d.setTextColor(l8c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(l8c.v0(null, i2, false));
        this.n.setTextColor(l8c.v0(null, i2, false));
        this.r.setTextColor(l8c.v0(null, i, false));
        this.s.setTextColor(l8c.v0(null, l8c.k7, false));
        this.a.invalidate();
    }
}
