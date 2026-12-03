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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ej6 extends usa {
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
    public final dj6 R;
    public boolean S;
    public final yi6 T;
    public final yi6 U;
    public final yi6 V;
    public boolean W;
    public final cj6 a;
    public final /* synthetic */ rl6 a0;
    public final TextView b;
    public final kva c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final xb n;
    public final xb r;
    public final TextView s;
    public final sl6 w;
    public final n79 x;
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
    public ej6(rl6 rl6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = rl6Var;
        this.T = new yi6(this, (byte) 4);
        this.U = new yi6(this, (byte) 6);
        this.V = new yi6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        n79 n79Var = new n79(context);
        this.x = n79Var;
        if (!z || rl6Var.G == 3) {
            n79Var.f(R.raw.email_check_inbox, ds7.E1, ds7.E1, null);
        } else {
            n79Var.f(R.raw.email_setup_heart, ds7.E1, ds7.E1, null);
        }
        final byte b2 = 0;
        n79Var.setAutoRepeat(false);
        frameLayout.addView(n79Var, sye.e(ds7.E1, ds7.E1, 1));
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, sye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                wt2.t(textView, 1, 18.0f);
                textView.setText(of6.M0(rl6Var.G != 3 ? 2131752100 : z ? 2131743260 : 2131752102, null));
                textView.setGravity(17);
                textView.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                kva kvaVar = new kva(null, context, false);
                this.c = kvaVar;
                kvaVar.setTextSize(1, 14.0f);
                kvaVar.setGravity(17);
                kvaVar.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(kvaVar, sye.t(-2, -2, 1, 24, 8, 24, 0));
                cj6 cj6Var = new cj6((byte) 0, context, this);
                this.a = cj6Var;
                addView(cj6Var, sye.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(ol.M(2.0f), 1.0f);
                textView2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, ol.M(9.0f), ol.M(18.0f), ol.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new c03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) of6.M0(2131745036, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
                    public final /* synthetic */ ej6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        ej6 ej6Var = this.b;
                        switch (b4) {
                            case 0:
                                ds7.e().a(new wc0(ej6Var, (byte) 1), ds7.f5);
                                Context context2 = ej6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = d21.h;
                                u2f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                id4 a = rue.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new x54(ej6Var, a, (byte) 22));
                                break;
                            case 1:
                                ej6Var.o();
                                break;
                            default:
                                TextView textView3 = ej6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ej6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ej6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ej6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ej6Var.J);
                                    bundle.putString("ephone", ej6Var.K);
                                    bundle.putString("phoneFormated", ej6Var.M);
                                    i2 = ((e) ej6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ea5(ej6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                ol.U3(frameLayout2, rl6Var.G == 3 && !z, 1.0f, true, false);
                xb xbVar = new xb(context, (byte) 24);
                this.n = xbVar;
                xbVar.setText(of6.M0(2131748480, null));
                xbVar.setGravity(17);
                xbVar.setTextSize(1, 14.0f);
                xbVar.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                xbVar.setMaxLines(2);
                xbVar.setOnClickListener(new qz5(this, context, (byte) 7));
                frameLayout2.addView(xbVar);
                xb xbVar2 = new xb(context, (byte) 25);
                this.r = xbVar2;
                xbVar2.setGravity(17);
                xbVar2.setTextSize(1, 14.0f);
                xbVar2.setLineSpacing(ol.M(2.0f), 1.0f);
                xbVar2.setMaxLines(3);
                xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
                    public final /* synthetic */ ej6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        ej6 ej6Var = this.b;
                        switch (b4) {
                            case 0:
                                ds7.e().a(new wc0(ej6Var, (byte) 1), ds7.f5);
                                Context context2 = ej6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = d21.h;
                                u2f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                id4 a = rue.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new x54(ej6Var, a, (byte) 22));
                                break;
                            case 1:
                                ej6Var.o();
                                break;
                            default:
                                TextView textView3 = ej6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ej6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ej6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ej6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ej6Var.J);
                                    bundle.putString("ephone", ej6Var.K);
                                    bundle.putString("phoneFormated", ej6Var.M);
                                    i2 = ((e) ej6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ea5(ej6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xbVar2.setPadding(0, ol.M(16.0f), 0, ol.M(16.0f));
                xbVar2.setVisibility(8);
                frameLayout2.addView(xbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(ol.M(2.0f), 1.0f);
                textView3.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(of6.M0(2131745835, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
                    public final /* synthetic */ ej6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        ej6 ej6Var = this.b;
                        switch (b4) {
                            case 0:
                                ds7.e().a(new wc0(ej6Var, (byte) 1), ds7.f5);
                                Context context2 = ej6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = d21.h;
                                u2f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                id4 a = rue.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new x54(ej6Var, a, (byte) 22));
                                break;
                            case 1:
                                ej6Var.o();
                                break;
                            default:
                                TextView textView32 = ej6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    ej6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ej6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ej6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ej6Var.J);
                                    bundle.putString("ephone", ej6Var.K);
                                    bundle.putString("phoneFormated", ej6Var.M);
                                    i2 = ((e) ej6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ea5(ej6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ol.U3(textView3, false, 1.0f, true, false);
                sl6 sl6Var = new sl6(context);
                this.w = sl6Var;
                xs9.b(sl6Var);
                dj6 dj6Var = new dj6(context, b2);
                this.R = dj6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                j63 j63Var = fv3.e;
                loadAnimation.setInterpolator(j63Var);
                dj6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(j63Var);
                dj6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, sye.e(-2, -2, 17));
                dj6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(of6.M0(2131742405, "WrongCode"));
                textView4.setLineSpacing(ol.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                dj6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(dj6Var, sye.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, sye.e(-1, -2, 48));
                    frameLayout4.addView(sl6Var, sye.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(dj6Var, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, sye.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, sye.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        wt2.t(textView5, 1, 18.0f);
        textView5.setText(of6.M0(rl6Var.G != 3 ? 2131752100 : z ? 2131743260 : 2131752102, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView5, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        kva kvaVar2 = new kva(null, context, false);
        this.c = kvaVar2;
        kvaVar2.setTextSize(1, 14.0f);
        kvaVar2.setGravity(17);
        kvaVar2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(kvaVar2, sye.t(-2, -2, 1, 24, 8, 24, 0));
        cj6 cj6Var2 = new cj6((byte) 0, context, this);
        this.a = cj6Var2;
        addView(cj6Var2, sye.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(ol.M(2.0f), 1.0f);
        textView22.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, ol.M(9.0f), ol.M(18.0f), ol.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new c03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) of6.M0(2131745036, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
            public final /* synthetic */ ej6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                ej6 ej6Var = this.b;
                switch (b4) {
                    case 0:
                        ds7.e().a(new wc0(ej6Var, (byte) 1), ds7.f5);
                        Context context2 = ej6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = d21.h;
                        u2f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        id4 a = rue.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new x54(ej6Var, a, (byte) 22));
                        break;
                    case 1:
                        ej6Var.o();
                        break;
                    default:
                        TextView textView32 = ej6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ej6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ej6Var.M;
                            tL_auth_resendCode.phone_code_hash = ej6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ej6Var.J);
                            bundle.putString("ephone", ej6Var.K);
                            bundle.putString("phoneFormated", ej6Var.M);
                            i2 = ((e) ej6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ea5(ej6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        ol.U3(frameLayout22, rl6Var.G == 3 && !z, 1.0f, true, false);
        xb xbVar3 = new xb(context, (byte) 24);
        this.n = xbVar3;
        xbVar3.setText(of6.M0(2131748480, null));
        xbVar3.setGravity(17);
        xbVar3.setTextSize(1, 14.0f);
        xbVar3.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        xbVar3.setMaxLines(2);
        xbVar3.setOnClickListener(new qz5(this, context, (byte) 7));
        frameLayout22.addView(xbVar3);
        xb xbVar22 = new xb(context, (byte) 25);
        this.r = xbVar22;
        xbVar22.setGravity(17);
        xbVar22.setTextSize(1, 14.0f);
        xbVar22.setLineSpacing(ol.M(2.0f), 1.0f);
        xbVar22.setMaxLines(3);
        xbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
            public final /* synthetic */ ej6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                ej6 ej6Var = this.b;
                switch (b4) {
                    case 0:
                        ds7.e().a(new wc0(ej6Var, (byte) 1), ds7.f5);
                        Context context2 = ej6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = d21.h;
                        u2f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        id4 a = rue.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new x54(ej6Var, a, (byte) 22));
                        break;
                    case 1:
                        ej6Var.o();
                        break;
                    default:
                        TextView textView32 = ej6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ej6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ej6Var.M;
                            tL_auth_resendCode.phone_code_hash = ej6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ej6Var.J);
                            bundle.putString("ephone", ej6Var.K);
                            bundle.putString("phoneFormated", ej6Var.M);
                            i2 = ((e) ej6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ea5(ej6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        xbVar22.setPadding(0, ol.M(16.0f), 0, ol.M(16.0f));
        xbVar22.setVisibility(8);
        frameLayout22.addView(xbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(ol.M(2.0f), 1.0f);
        textView32.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(of6.M0(2131745835, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
            public final /* synthetic */ ej6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                ej6 ej6Var = this.b;
                switch (b4) {
                    case 0:
                        ds7.e().a(new wc0(ej6Var, (byte) 1), ds7.f5);
                        Context context2 = ej6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = d21.h;
                        u2f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        id4 a = rue.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new x54(ej6Var, a, (byte) 22));
                        break;
                    case 1:
                        ej6Var.o();
                        break;
                    default:
                        TextView textView322 = ej6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            ej6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ej6Var.M;
                            tL_auth_resendCode.phone_code_hash = ej6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ej6Var.J);
                            bundle.putString("ephone", ej6Var.K);
                            bundle.putString("phoneFormated", ej6Var.M);
                            i2 = ((e) ej6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ea5(ej6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        ol.U3(textView32, false, 1.0f, true, false);
        sl6 sl6Var2 = new sl6(context);
        this.w = sl6Var2;
        xs9.b(sl6Var2);
        dj6 dj6Var2 = new dj6(context, b2);
        this.R = dj6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        j63 j63Var2 = fv3.e;
        loadAnimation3.setInterpolator(j63Var2);
        dj6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(j63Var2);
        dj6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, sye.e(-2, -2, 17));
        dj6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(of6.M0(2131742405, "WrongCode"));
        textView42.setLineSpacing(ol.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        dj6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, sye.l(1.0f, -1, 0));
    }

    @Override // usa
    public final void g() {
        if (this.I != 0) {
            ol.r(this.V);
        }
    }

    @Override // usa
    public String getHeaderName() {
        return of6.M0(2131743260, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // usa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        ol.r(this.U);
        cj6 cj6Var = this.a;
        byte b = 1;
        cj6Var.e = true;
        em2[] em2VarArr = cj6Var.f;
        byte b2 = 0;
        if (em2VarArr != null) {
            for (em2 em2Var : em2VarArr) {
                em2Var.C(0.0f);
            }
        }
        String code = cj6Var.getCode();
        int length = code.length();
        rl6 rl6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (rl6Var.getParentActivity() == null) {
                return;
            }
            try {
                cj6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (em2 em2Var2 : cj6Var.f) {
                em2Var2.B(1.0f);
            }
            cj6Var.f[0].requestFocus();
            ol.B3(10.0f, cj6Var, new yi6(this, b));
            return;
        }
        this.F = true;
        rl6Var.B1(0, true);
        if (rl6Var.G == 3) {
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
        cj6Var.e = true;
        em2[] em2VarArr2 = cj6Var.f;
        if (em2VarArr2 != null) {
            for (em2 em2Var3 : em2VarArr2) {
                em2Var3.C(0.0f);
            }
        }
        i = ((e) rl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new vi6(this, code, b2), 10);
    }

    @Override // usa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            ol.e3(new yi6(this, (byte) 8), rl6.A0);
        }
    }

    @Override // usa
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

    @Override // usa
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

    @Override // usa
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
            rl6 rl6Var = this.a0;
            byte b = rl6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            kva kvaVar = this.c;
            if (b == 3) {
                kvaVar.setText(of6.a0(null, null, 2131752099, this.L));
                ol.U3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                kvaVar.setText(of6.a0(null, null, 2131743259, this.L));
                ol.U3(frameLayout, false, 1.0f, true, false);
            } else {
                ol.U3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            cj6 cj6Var = this.a;
            cj6Var.b(i2, 1);
            for (em2 em2Var : cj6Var.f) {
                em2Var.setShowSoftInputOnFocusCompat(ol.B1());
                em2Var.addTextChangedListener(new b7(this, (byte) 27));
                em2Var.setOnFocusChangeListener(new rt0(this, (byte) 6));
            }
            cj6Var.setText("");
            if (!this.O && rl6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    osb osbVar = new osb();
                    osbVar.a |= 256;
                    osbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    osbVar.c = i3;
                    spannableStringBuilder.setSpan(new psb(osbVar, 0), indexOf, i3, 0);
                }
                kvaVar.setText(ol.n0(of6.M0(2131752101, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            rl6Var.M1(cj6Var.f[0]);
            cj6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                ol.e3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                ol.e3(this.V, 1000L);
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
            cj6 cj6Var = this.a;
            if (i >= cj6Var.f.length) {
                cj6Var.postDelayed(new w96(this, runnable, (byte) 12), (r2.length * 75) + 400);
                return;
            } else {
                cj6Var.postDelayed(new en3((Object) this, i, (byte) 20), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new wi6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        ol.S3(this.f, z);
        ol.S3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        sl6 sl6Var = this.w;
        if (sl6Var.getVisibility() != 8) {
            sl6Var.setLayoutParams(sye.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            sl6Var.requestLayout();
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
            xbVar.setText(of6.M0(2131748474, null));
            ol.e3(new yi6(this, b), 1000L);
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
            a0 = of6.a0(null, null, 2131748477, of6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = of6.a0(null, null, 2131748477, sb.toString());
        }
        String a02 = of6.a0(null, null, 2131748476, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new zq4(wtb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        xbVar.setText(valueOf);
        ol.e3(this.V, 1000L);
    }

    @Override // usa
    public final void updateColors() {
        this.b.setTextColor(wtb.w0(null, wtb.G6, false));
        int i = wtb.D6;
        this.c.setTextColor(wtb.w0(null, i, false));
        int i2 = wtb.q6;
        this.d.setTextColor(wtb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(wtb.w0(null, i2, false));
        this.n.setTextColor(wtb.w0(null, i2, false));
        this.r.setTextColor(wtb.w0(null, i, false));
        this.s.setTextColor(wtb.w0(null, wtb.q7, false));
        this.a.invalidate();
    }
}
