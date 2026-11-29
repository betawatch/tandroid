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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dh6 extends ypa {
    public Bundle E;
    public boolean F;
    public GoogleSignInAccount G;
    public int H;
    public int I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public boolean O;
    public int P;
    public final boolean Q;
    public final ch6 R;
    public boolean S;
    public final xg6 T;
    public final xg6 U;
    public final xg6 V;
    public boolean W;
    public final bh6 a;
    public final /* synthetic */ rj6 a0;
    public final TextView b;
    public final osa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final xb n;
    public final xb r;
    public final TextView s;
    public final sj6 w;
    public final t49 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dh6(rj6 rj6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = rj6Var;
        this.T = new xg6(this, (byte) 4);
        this.U = new xg6(this, (byte) 6);
        this.V = new xg6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        t49 t49Var = new t49(context);
        this.x = t49Var;
        if (!z || rj6Var.G == 3) {
            t49Var.f(R.raw.email_check_inbox, op7.E1, op7.E1, null);
        } else {
            t49Var.f(R.raw.email_setup_heart, op7.E1, op7.E1, null);
        }
        final byte b2 = 0;
        t49Var.setAutoRepeat(false);
        frameLayout.addView(t49Var, dve.e(op7.E1, op7.E1, 1));
        if (!hm.M1()) {
            Point point = hm.q;
            if (point.x <= point.y || hm.O1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, dve.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                ht2.t(textView, 1, 18.0f);
                textView.setText(nd6.M0(rj6Var.G != 3 ? 2131752076 : z ? 2131743242 : 2131752078, null));
                textView.setGravity(17);
                textView.setLineSpacing(hm.L(2.0f), 1.0f);
                addView(textView, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                osa osaVar = new osa(null, context, false);
                this.c = osaVar;
                osaVar.setTextSize(1, 14.0f);
                osaVar.setGravity(17);
                osaVar.setLineSpacing(hm.L(2.0f), 1.0f);
                addView(osaVar, dve.t(-2, -2, 1, 24, 8, 24, 0));
                bh6 bh6Var = new bh6((byte) 0, context, this);
                this.a = bh6Var;
                addView(bh6Var, dve.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(hm.L(2.0f), 1.0f);
                textView2.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, hm.L(9.0f), hm.L(18.0f), hm.L(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new lz2(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) nd6.M0(2131745017, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ dh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        dh6 dh6Var = this.b;
                        switch (b4) {
                            case 0:
                                op7.e().a(new zc0(dh6Var, (byte) 1), op7.f5);
                                Context context2 = dh6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = f21.h;
                                hze.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                tb4 a = cre.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new z44(dh6Var, a, (byte) 22));
                                break;
                            case 1:
                                dh6Var.o();
                                break;
                            default:
                                TextView textView3 = dh6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    dh6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = dh6Var.M;
                                    tL_auth_resendCode.phone_code_hash = dh6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", dh6Var.J);
                                    bundle.putString("ephone", dh6Var.K);
                                    bundle.putString("phoneFormated", dh6Var.M);
                                    i2 = ((e) dh6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new e85(dh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                hm.T3(frameLayout2, rj6Var.G == 3 && !z, 1.0f, true, false);
                xb xbVar = new xb(context, (byte) 24);
                this.n = xbVar;
                xbVar.setText(nd6.M0(2131748459, null));
                xbVar.setGravity(17);
                xbVar.setTextSize(1, 14.0f);
                xbVar.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                xbVar.setMaxLines(2);
                xbVar.setOnClickListener(new qx5(this, context, (byte) 7));
                frameLayout2.addView(xbVar);
                xb xbVar2 = new xb(context, (byte) 25);
                this.r = xbVar2;
                xbVar2.setGravity(17);
                xbVar2.setTextSize(1, 14.0f);
                xbVar2.setLineSpacing(hm.L(2.0f), 1.0f);
                xbVar2.setMaxLines(3);
                xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ dh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        dh6 dh6Var = this.b;
                        switch (b4) {
                            case 0:
                                op7.e().a(new zc0(dh6Var, (byte) 1), op7.f5);
                                Context context2 = dh6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = f21.h;
                                hze.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                tb4 a = cre.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new z44(dh6Var, a, (byte) 22));
                                break;
                            case 1:
                                dh6Var.o();
                                break;
                            default:
                                TextView textView3 = dh6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    dh6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = dh6Var.M;
                                    tL_auth_resendCode.phone_code_hash = dh6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", dh6Var.J);
                                    bundle.putString("ephone", dh6Var.K);
                                    bundle.putString("phoneFormated", dh6Var.M);
                                    i2 = ((e) dh6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new e85(dh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xbVar2.setPadding(0, hm.L(16.0f), 0, hm.L(16.0f));
                xbVar2.setVisibility(8);
                frameLayout2.addView(xbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(hm.L(2.0f), 1.0f);
                textView3.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(nd6.M0(2131745816, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ dh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        dh6 dh6Var = this.b;
                        switch (b4) {
                            case 0:
                                op7.e().a(new zc0(dh6Var, (byte) 1), op7.f5);
                                Context context2 = dh6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = f21.h;
                                hze.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                tb4 a = cre.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new z44(dh6Var, a, (byte) 22));
                                break;
                            case 1:
                                dh6Var.o();
                                break;
                            default:
                                TextView textView32 = dh6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    dh6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = dh6Var.M;
                                    tL_auth_resendCode.phone_code_hash = dh6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", dh6Var.J);
                                    bundle.putString("ephone", dh6Var.K);
                                    bundle.putString("phoneFormated", dh6Var.M);
                                    i2 = ((e) dh6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new e85(dh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                hm.T3(textView3, false, 1.0f, true, false);
                sj6 sj6Var = new sj6(context);
                this.w = sj6Var;
                gq9.c(sj6Var);
                ch6 ch6Var = new ch6(context, b2);
                this.R = ch6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                r53 r53Var = mu3.e;
                loadAnimation.setInterpolator(r53Var);
                ch6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(r53Var);
                ch6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, dve.e(-2, -2, 17));
                ch6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(nd6.M0(2131742460, "WrongCode"));
                textView4.setLineSpacing(hm.L(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                ch6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(ch6Var, dve.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, dve.e(-1, -2, 48));
                    frameLayout4.addView(sj6Var, dve.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(ch6Var, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, dve.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, dve.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        ht2.t(textView5, 1, 18.0f);
        textView5.setText(nd6.M0(rj6Var.G != 3 ? 2131752076 : z ? 2131743242 : 2131752078, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView5, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        osa osaVar2 = new osa(null, context, false);
        this.c = osaVar2;
        osaVar2.setTextSize(1, 14.0f);
        osaVar2.setGravity(17);
        osaVar2.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(osaVar2, dve.t(-2, -2, 1, 24, 8, 24, 0));
        bh6 bh6Var2 = new bh6((byte) 0, context, this);
        this.a = bh6Var2;
        addView(bh6Var2, dve.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(hm.L(2.0f), 1.0f);
        textView22.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, hm.L(9.0f), hm.L(18.0f), hm.L(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new lz2(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131745017, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
            public final /* synthetic */ dh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                dh6 dh6Var = this.b;
                switch (b4) {
                    case 0:
                        op7.e().a(new zc0(dh6Var, (byte) 1), op7.f5);
                        Context context2 = dh6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = f21.h;
                        hze.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        tb4 a = cre.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new z44(dh6Var, a, (byte) 22));
                        break;
                    case 1:
                        dh6Var.o();
                        break;
                    default:
                        TextView textView32 = dh6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            dh6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = dh6Var.M;
                            tL_auth_resendCode.phone_code_hash = dh6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", dh6Var.J);
                            bundle.putString("ephone", dh6Var.K);
                            bundle.putString("phoneFormated", dh6Var.M);
                            i2 = ((e) dh6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new e85(dh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        hm.T3(frameLayout22, rj6Var.G == 3 && !z, 1.0f, true, false);
        xb xbVar3 = new xb(context, (byte) 24);
        this.n = xbVar3;
        xbVar3.setText(nd6.M0(2131748459, null));
        xbVar3.setGravity(17);
        xbVar3.setTextSize(1, 14.0f);
        xbVar3.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        xbVar3.setMaxLines(2);
        xbVar3.setOnClickListener(new qx5(this, context, (byte) 7));
        frameLayout22.addView(xbVar3);
        xb xbVar22 = new xb(context, (byte) 25);
        this.r = xbVar22;
        xbVar22.setGravity(17);
        xbVar22.setTextSize(1, 14.0f);
        xbVar22.setLineSpacing(hm.L(2.0f), 1.0f);
        xbVar22.setMaxLines(3);
        xbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
            public final /* synthetic */ dh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                dh6 dh6Var = this.b;
                switch (b4) {
                    case 0:
                        op7.e().a(new zc0(dh6Var, (byte) 1), op7.f5);
                        Context context2 = dh6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = f21.h;
                        hze.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        tb4 a = cre.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new z44(dh6Var, a, (byte) 22));
                        break;
                    case 1:
                        dh6Var.o();
                        break;
                    default:
                        TextView textView32 = dh6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            dh6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = dh6Var.M;
                            tL_auth_resendCode.phone_code_hash = dh6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", dh6Var.J);
                            bundle.putString("ephone", dh6Var.K);
                            bundle.putString("phoneFormated", dh6Var.M);
                            i2 = ((e) dh6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new e85(dh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        xbVar22.setPadding(0, hm.L(16.0f), 0, hm.L(16.0f));
        xbVar22.setVisibility(8);
        frameLayout22.addView(xbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(hm.L(2.0f), 1.0f);
        textView32.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(nd6.M0(2131745816, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
            public final /* synthetic */ dh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                dh6 dh6Var = this.b;
                switch (b4) {
                    case 0:
                        op7.e().a(new zc0(dh6Var, (byte) 1), op7.f5);
                        Context context2 = dh6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = f21.h;
                        hze.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        tb4 a = cre.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new z44(dh6Var, a, (byte) 22));
                        break;
                    case 1:
                        dh6Var.o();
                        break;
                    default:
                        TextView textView322 = dh6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            dh6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = dh6Var.M;
                            tL_auth_resendCode.phone_code_hash = dh6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", dh6Var.J);
                            bundle.putString("ephone", dh6Var.K);
                            bundle.putString("phoneFormated", dh6Var.M);
                            i2 = ((e) dh6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new e85(dh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        hm.T3(textView32, false, 1.0f, true, false);
        sj6 sj6Var2 = new sj6(context);
        this.w = sj6Var2;
        gq9.c(sj6Var2);
        ch6 ch6Var2 = new ch6(context, b2);
        this.R = ch6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        r53 r53Var2 = mu3.e;
        loadAnimation3.setInterpolator(r53Var2);
        ch6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(r53Var2);
        ch6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, dve.e(-2, -2, 17));
        ch6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(nd6.M0(2131742460, "WrongCode"));
        textView42.setLineSpacing(hm.L(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        ch6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, dve.l(1.0f, -1, 0));
    }

    @Override // ypa
    public final void g() {
        if (this.I != 0) {
            hm.r(this.V);
        }
    }

    @Override // ypa
    public String getHeaderName() {
        return nd6.M0(2131743242, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ypa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        hm.r(this.U);
        bh6 bh6Var = this.a;
        byte b = 1;
        bh6Var.e = true;
        vl2[] vl2VarArr = bh6Var.f;
        byte b2 = 0;
        if (vl2VarArr != null) {
            for (vl2 vl2Var : vl2VarArr) {
                vl2Var.B(0.0f);
            }
        }
        String code = bh6Var.getCode();
        int length = code.length();
        rj6 rj6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (rj6Var.getParentActivity() == null) {
                return;
            }
            try {
                bh6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (vl2 vl2Var2 : bh6Var.f) {
                vl2Var2.A(1.0f);
            }
            bh6Var.f[0].requestFocus();
            hm.A3(10.0f, bh6Var, new xg6(this, b));
            return;
        }
        this.F = true;
        rj6Var.B1(0, true);
        if (rj6Var.G == 3) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode.code = code;
            verifyemail.verification = tL_emailVerificationCode;
            tL_auth_signIn = verifyemail;
        } else if (this.O) {
            TL_account.verifyEmail verifyemail2 = new TL_account.verifyEmail();
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup.phone_number = this.M;
            tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.N;
            verifyemail2.purpose = tL_emailVerifyPurposeLoginSetup;
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode2.code = code;
            verifyemail2.verification = tL_emailVerificationCode2;
            tL_auth_signIn = verifyemail2;
        } else {
            TLRPC.TL_auth_signIn tL_auth_signIn2 = new TLRPC.TL_auth_signIn();
            tL_auth_signIn2.phone_number = this.M;
            tL_auth_signIn2.phone_code_hash = this.N;
            if (this.G != null) {
                TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                tL_emailVerificationGoogle.token = this.G.b;
                tL_auth_signIn2.email_verification = tL_emailVerificationGoogle;
            } else {
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode3.code = code;
                tL_auth_signIn2.email_verification = tL_emailVerificationCode3;
            }
            tL_auth_signIn2.flags |= 2;
            tL_auth_signIn = tL_auth_signIn2;
        }
        bh6Var.e = true;
        vl2[] vl2VarArr2 = bh6Var.f;
        if (vl2VarArr2 != null) {
            for (vl2 vl2Var3 : vl2VarArr2) {
                vl2Var3.B(0.0f);
            }
        }
        i = ((e) rj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new ug6(this, code, b2), 10);
    }

    @Override // ypa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            hm.d3(new xg6(this, (byte) 8), rj6.A0);
        }
    }

    @Override // ypa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.E = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // ypa
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.E;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override // ypa
    public final void m(Bundle bundle, boolean z) {
        if (bundle != null) {
            this.E = bundle;
            this.M = bundle.getString("phoneFormated");
            this.N = this.E.getString("phoneHash");
            this.J = this.E.getString("phone");
            this.K = this.E.getString("ephone");
            this.O = this.E.getBoolean("setup");
            this.P = this.E.getInt("length");
            this.L = this.E.getString("email");
            this.H = this.E.getInt("resetAvailablePeriod");
            this.I = this.E.getInt("resetPendingDate");
            rj6 rj6Var = this.a0;
            byte b = rj6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            osa osaVar = this.c;
            if (b == 3) {
                osaVar.setText(nd6.a0(null, null, 2131752075, this.L));
                hm.T3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                osaVar.setText(nd6.a0(null, null, 2131743241, this.L));
                hm.T3(frameLayout, false, 1.0f, true, false);
            } else {
                hm.T3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            bh6 bh6Var = this.a;
            bh6Var.b(i2, 1);
            for (vl2 vl2Var : bh6Var.f) {
                vl2Var.setShowSoftInputOnFocusCompat(hm.A1());
                vl2Var.addTextChangedListener(new b7(this, (byte) 28));
                vl2Var.setOnFocusChangeListener(new ut0(this, (byte) 6));
            }
            bh6Var.setText("");
            if (!this.O && rj6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    spb spbVar = new spb();
                    spbVar.a |= 256;
                    spbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    spbVar.c = i3;
                    spannableStringBuilder.setSpan(new tpb(spbVar, 0), indexOf, i3, 0);
                }
                osaVar.setText(hm.m0(nd6.M0(2131752077, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            rj6Var.M1(bh6Var.f[0]);
            bh6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                hm.d3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                hm.d3(this.V, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.G != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            bh6 bh6Var = this.a;
            if (i >= bh6Var.f.length) {
                bh6Var.postDelayed(new x56(this, runnable, (byte) 13), (r2.length * 75) + 400);
                return;
            } else {
                bh6Var.postDelayed(new om3((Object) this, i, (byte) 19), i * 75);
                i++;
            }
        }
    }

    public final void o() {
        if (this.W) {
            return;
        }
        this.W = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.J);
        bundle.putString("ephone", this.K);
        bundle.putString("phoneFormated", this.M);
        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
        tL_auth_resetLoginEmail.phone_number = this.M;
        tL_auth_resetLoginEmail.phone_code_hash = this.N;
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new vg6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        hm.R3(this.f, z);
        hm.R3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        sj6 sj6Var = this.w;
        if (sj6Var.getVisibility() != 8) {
            sj6Var.setLayoutParams(dve.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            sj6Var.requestLayout();
        }
    }

    public final void q() {
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        byte b = 0;
        xb xbVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            xbVar.setVisibility(0);
            xbVar.setText(nd6.M0(2131748453, null));
            hm.d3(new xg6(this, b), 1000L);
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
            a0 = nd6.a0(null, null, 2131748456, nd6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = nd6.a0(null, null, 2131748456, sb.toString());
        }
        String a02 = nd6.a0(null, null, 2131748455, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new kp4(brb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        xbVar.setText(valueOf);
        hm.d3(this.V, 1000L);
    }

    @Override // ypa
    public final void updateColors() {
        this.b.setTextColor(brb.w0(null, brb.G6, false));
        int i = brb.D6;
        this.c.setTextColor(brb.w0(null, i, false));
        int i2 = brb.q6;
        this.d.setTextColor(brb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(brb.w0(null, i2, false));
        this.n.setTextColor(brb.w0(null, i2, false));
        this.r.setTextColor(brb.w0(null, i, false));
        this.s.setTextColor(brb.w0(null, brb.q7, false));
        this.a.invalidate();
    }
}
