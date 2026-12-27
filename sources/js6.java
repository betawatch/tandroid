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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class js6 extends h6b {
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
    public final hs6 U;
    public boolean V;
    public final bs6 W;
    public final gs6 a;
    public final bs6 a0;
    public final TextView b;
    public final bs6 b0;
    public final x8b c;
    public boolean c0;
    public final TextView d;
    public final /* synthetic */ xu6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final yu6 w;
    public final tj9 x;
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
    public js6(xu6 xu6Var, Context context, boolean z) {
        super(context);
        int i;
        this.d0 = xu6Var;
        this.W = new bs6(this, (byte) 4);
        this.a0 = new bs6(this, (byte) 6);
        this.b0 = new bs6(this, (byte) 7);
        this.T = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        tj9 tj9Var = new tj9(context);
        this.x = tj9Var;
        if (!z || xu6Var.J == 3) {
            tj9Var.f(R.raw.email_check_inbox, e38.E1, e38.E1, null);
        } else {
            tj9Var.f(R.raw.email_setup_heart, e38.E1, e38.E1, null);
        }
        final byte b2 = 0;
        tj9Var.setAutoRepeat(false);
        frameLayout.addView(tj9Var, tzg.e(e38.E1, e38.E1, 1));
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, tzg.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                sw2.t(textView, 1, 18.0f);
                textView.setText(qo6.M0(xu6Var.J != 3 ? 2131752066 : z ? 2131743068 : 2131752068, null));
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                x8b x8bVar = new x8b(null, context, false);
                this.c = x8bVar;
                x8bVar.setTextSize(1, 14.0f);
                x8bVar.setGravity(17);
                x8bVar.setLineSpacing(an.M(2.0f), 1.0f);
                addView(x8bVar, tzg.t(-2, -2, 1, 24, 8, 24, 0));
                gs6 gs6Var = new gs6((byte) 0, context, this);
                this.a = gs6Var;
                addView(gs6Var, tzg.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, an.M(9.0f), an.M(18.0f), an.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new v23(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) qo6.M0(2131744877, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: fs6
                    public final /* synthetic */ js6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        js6 js6Var = this.b;
                        switch (b4) {
                            case 0:
                                e38.e().a(new re0(js6Var, (byte) 1), e38.l5);
                                Context context2 = js6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = a41.h;
                                g4h.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                aj4 a = yvg.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new j04(js6Var, a, (byte) 26));
                                break;
                            case 1:
                                js6Var.o();
                                break;
                            default:
                                TextView textView3 = js6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    js6Var.p(false);
                                    twc twcVar = new twc();
                                    twcVar.phone_number = js6Var.P;
                                    twcVar.phone_code_hash = js6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", js6Var.M);
                                    bundle.putString("ephone", js6Var.N);
                                    bundle.putString("phoneFormated", js6Var.P);
                                    i2 = ((e) js6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(twcVar, new qi5(js6Var, bundle, twcVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                an.Y3(frameLayout2, xu6Var.J == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(qo6.M0(2131748376, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new j46(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(an.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: fs6
                    public final /* synthetic */ js6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        js6 js6Var = this.b;
                        switch (b4) {
                            case 0:
                                e38.e().a(new re0(js6Var, (byte) 1), e38.l5);
                                Context context2 = js6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = a41.h;
                                g4h.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                aj4 a = yvg.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new j04(js6Var, a, (byte) 26));
                                break;
                            case 1:
                                js6Var.o();
                                break;
                            default:
                                TextView textView3 = js6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    js6Var.p(false);
                                    twc twcVar = new twc();
                                    twcVar.phone_number = js6Var.P;
                                    twcVar.phone_code_hash = js6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", js6Var.M);
                                    bundle.putString("ephone", js6Var.N);
                                    bundle.putString("phoneFormated", js6Var.P);
                                    i2 = ((e) js6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(twcVar, new qi5(js6Var, bundle, twcVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                acVar2.setPadding(0, an.M(16.0f), 0, an.M(16.0f));
                acVar2.setVisibility(8);
                frameLayout2.addView(acVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(an.M(2.0f), 1.0f);
                textView3.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(qo6.M0(2131745682, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: fs6
                    public final /* synthetic */ js6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        js6 js6Var = this.b;
                        switch (b4) {
                            case 0:
                                e38.e().a(new re0(js6Var, (byte) 1), e38.l5);
                                Context context2 = js6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = a41.h;
                                g4h.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                aj4 a = yvg.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new j04(js6Var, a, (byte) 26));
                                break;
                            case 1:
                                js6Var.o();
                                break;
                            default:
                                TextView textView32 = js6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    js6Var.p(false);
                                    twc twcVar = new twc();
                                    twcVar.phone_number = js6Var.P;
                                    twcVar.phone_code_hash = js6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", js6Var.M);
                                    bundle.putString("ephone", js6Var.N);
                                    bundle.putString("phoneFormated", js6Var.P);
                                    i2 = ((e) js6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(twcVar, new qi5(js6Var, bundle, twcVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                an.Y3(textView3, false, 1.0f, true, false);
                yu6 yu6Var = new yu6(context);
                this.w = yu6Var;
                sh8.o(yu6Var);
                hs6 hs6Var = new hs6(context, b2);
                this.U = hs6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                d93 d93Var = tz3.e;
                loadAnimation.setInterpolator(d93Var);
                hs6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(d93Var);
                hs6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, tzg.e(-2, -2, 17));
                hs6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(qo6.M0(2131742207, "WrongCode"));
                textView4.setLineSpacing(an.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                hs6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(hs6Var, tzg.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, tzg.e(-1, -2, 48));
                    frameLayout4.addView(yu6Var, tzg.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(hs6Var, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, tzg.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, tzg.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        sw2.t(textView5, 1, 18.0f);
        textView5.setText(qo6.M0(xu6Var.J != 3 ? 2131752066 : z ? 2131743068 : 2131752068, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView5, tzg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        x8b x8bVar2 = new x8b(null, context, false);
        this.c = x8bVar2;
        x8bVar2.setTextSize(1, 14.0f);
        x8bVar2.setGravity(17);
        x8bVar2.setLineSpacing(an.M(2.0f), 1.0f);
        addView(x8bVar2, tzg.t(-2, -2, 1, 24, 8, 24, 0));
        gs6 gs6Var2 = new gs6((byte) 0, context, this);
        this.a = gs6Var2;
        addView(gs6Var2, tzg.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        textView22.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, an.M(9.0f), an.M(18.0f), an.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new v23(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131744877, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: fs6
            public final /* synthetic */ js6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                js6 js6Var = this.b;
                switch (b4) {
                    case 0:
                        e38.e().a(new re0(js6Var, (byte) 1), e38.l5);
                        Context context2 = js6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = a41.h;
                        g4h.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        aj4 a = yvg.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new j04(js6Var, a, (byte) 26));
                        break;
                    case 1:
                        js6Var.o();
                        break;
                    default:
                        TextView textView32 = js6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            js6Var.p(false);
                            twc twcVar = new twc();
                            twcVar.phone_number = js6Var.P;
                            twcVar.phone_code_hash = js6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", js6Var.M);
                            bundle.putString("ephone", js6Var.N);
                            bundle.putString("phoneFormated", js6Var.P);
                            i2 = ((e) js6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(twcVar, new qi5(js6Var, bundle, twcVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        an.Y3(frameLayout22, xu6Var.J == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(qo6.M0(2131748376, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new j46(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(an.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: fs6
            public final /* synthetic */ js6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                js6 js6Var = this.b;
                switch (b4) {
                    case 0:
                        e38.e().a(new re0(js6Var, (byte) 1), e38.l5);
                        Context context2 = js6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = a41.h;
                        g4h.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        aj4 a = yvg.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new j04(js6Var, a, (byte) 26));
                        break;
                    case 1:
                        js6Var.o();
                        break;
                    default:
                        TextView textView32 = js6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            js6Var.p(false);
                            twc twcVar = new twc();
                            twcVar.phone_number = js6Var.P;
                            twcVar.phone_code_hash = js6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", js6Var.M);
                            bundle.putString("ephone", js6Var.N);
                            bundle.putString("phoneFormated", js6Var.P);
                            i2 = ((e) js6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(twcVar, new qi5(js6Var, bundle, twcVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        acVar22.setPadding(0, an.M(16.0f), 0, an.M(16.0f));
        acVar22.setVisibility(8);
        frameLayout22.addView(acVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(an.M(2.0f), 1.0f);
        textView32.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(qo6.M0(2131745682, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: fs6
            public final /* synthetic */ js6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                js6 js6Var = this.b;
                switch (b4) {
                    case 0:
                        e38.e().a(new re0(js6Var, (byte) 1), e38.l5);
                        Context context2 = js6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = a41.h;
                        g4h.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        aj4 a = yvg.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new j04(js6Var, a, (byte) 26));
                        break;
                    case 1:
                        js6Var.o();
                        break;
                    default:
                        TextView textView322 = js6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            js6Var.p(false);
                            twc twcVar = new twc();
                            twcVar.phone_number = js6Var.P;
                            twcVar.phone_code_hash = js6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", js6Var.M);
                            bundle.putString("ephone", js6Var.N);
                            bundle.putString("phoneFormated", js6Var.P);
                            i2 = ((e) js6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(twcVar, new qi5(js6Var, bundle, twcVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        an.Y3(textView32, false, 1.0f, true, false);
        yu6 yu6Var2 = new yu6(context);
        this.w = yu6Var2;
        sh8.o(yu6Var2);
        hs6 hs6Var2 = new hs6(context, b2);
        this.U = hs6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        d93 d93Var2 = tz3.e;
        loadAnimation3.setInterpolator(d93Var2);
        hs6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(d93Var2);
        hs6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, tzg.e(-2, -2, 17));
        hs6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(qo6.M0(2131742207, "WrongCode"));
        textView42.setLineSpacing(an.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        hs6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, tzg.l(1.0f, -1, 0));
    }

    @Override // h6b
    public final void f() {
        if (this.L != 0) {
            an.r(this.b0);
        }
    }

    @Override // h6b
    public String getHeaderName() {
        return qo6.M0(2131743068, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h6b
    public final void h(String str) {
        xwc xwcVar;
        int i;
        if (this.I) {
            return;
        }
        an.r(this.a0);
        gs6 gs6Var = this.a;
        byte b = 1;
        gs6Var.e = true;
        wo2[] wo2VarArr = gs6Var.f;
        byte b2 = 0;
        if (wo2VarArr != null) {
            for (wo2 wo2Var : wo2VarArr) {
                wo2Var.C(0.0f);
            }
        }
        String code = gs6Var.getCode();
        int length = code.length();
        xu6 xu6Var = this.d0;
        if (length == 0 && this.J == null) {
            if (xu6Var.getParentActivity() == null) {
                return;
            }
            try {
                gs6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (wo2 wo2Var2 : gs6Var.f) {
                wo2Var2.B(1.0f);
            }
            gs6Var.f[0].requestFocus();
            an.F3(10.0f, gs6Var, new bs6(this, b));
            return;
        }
        this.I = true;
        xu6Var.R1(0, true);
        if (xu6Var.J == 3) {
            nvc nvcVar = new nvc();
            nvcVar.purpose = new t2c((byte) 0);
            q2c q2cVar = new q2c();
            q2cVar.code = code;
            nvcVar.verification = q2cVar;
            xwcVar = nvcVar;
        } else if (this.R) {
            nvc nvcVar2 = new nvc();
            u2c u2cVar = new u2c();
            u2cVar.phone_number = this.P;
            u2cVar.phone_code_hash = this.Q;
            nvcVar2.purpose = u2cVar;
            q2c q2cVar2 = new q2c();
            q2cVar2.code = code;
            nvcVar2.verification = q2cVar2;
            xwcVar = nvcVar2;
        } else {
            xwc xwcVar2 = new xwc();
            xwcVar2.phone_number = this.P;
            xwcVar2.phone_code_hash = this.Q;
            if (this.J != null) {
                r2c r2cVar = new r2c();
                r2cVar.token = this.J.b;
                xwcVar2.email_verification = r2cVar;
                xwcVar = xwcVar2;
            } else {
                q2c q2cVar3 = new q2c();
                q2cVar3.code = code;
                xwcVar2.email_verification = q2cVar3;
                xwcVar = xwcVar2;
            }
        }
        gs6Var.e = true;
        wo2[] wo2VarArr2 = gs6Var.f;
        if (wo2VarArr2 != null) {
            for (wo2 wo2Var3 : wo2VarArr2) {
                wo2Var3.C(0.0f);
            }
        }
        i = ((e) xu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(xwcVar, new yr6(this, code, b2), 10);
    }

    @Override // h6b
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            an.i3(new bs6(this, (byte) 8), xu6.G0);
        }
    }

    @Override // h6b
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

    @Override // h6b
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

    @Override // h6b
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
            xu6 xu6Var = this.d0;
            byte b = xu6Var.J;
            int i = 8;
            FrameLayout frameLayout = this.h;
            x8b x8bVar = this.c;
            byte b2 = 0;
            if (b == 3) {
                x8bVar.setText(qo6.a0(null, null, 2131752065, this.O));
                an.Y3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                x8bVar.setText(qo6.a0(null, null, 2131743067, this.O));
                an.Y3(frameLayout, false, 1.0f, true, false);
            } else {
                an.Y3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.L == 0 ? 0 : 8);
                this.r.setVisibility(this.L != 0 ? 0 : 8);
                if (this.L != 0) {
                    q();
                }
            }
            int i2 = this.S;
            gs6 gs6Var = this.a;
            gs6Var.b(i2, 1);
            for (wo2 wo2Var : gs6Var.f) {
                wo2Var.setShowSoftInputOnFocusCompat(an.E1());
                wo2Var.addTextChangedListener(new is6(this, b2));
                wo2Var.setOnFocusChangeListener(new lv0(this, (byte) 6));
            }
            gs6Var.setText("");
            if (!this.R && xu6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    gqd gqdVar = new gqd();
                    gqdVar.a |= 256;
                    gqdVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    gqdVar.c = i3;
                    spannableStringBuilder.setSpan(new hqd(gqdVar, 0), indexOf, i3, 0);
                }
                x8bVar.setText(an.n0(qo6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            xu6Var.d2(gs6Var.f[0]);
            gs6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                an.i3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                an.i3(this.b0, 1000L);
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
            gs6 gs6Var = this.a;
            if (i >= gs6Var.f.length) {
                gs6Var.postDelayed(new hc6(this, runnable, (byte) 26), (r2.length * 75) + 400);
                return;
            } else {
                gs6Var.postDelayed(new f53((Object) this, i, (byte) 20), i * 75);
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
        vwc vwcVar = new vwc();
        vwcVar.phone_number = this.P;
        vwcVar.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(vwcVar, new zr6(this, bundle, vwcVar, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        an.W3(this.f, z);
        an.W3(this.h, (z || this.d0.J == 3 || this.T) ? false : true);
        yu6 yu6Var = this.w;
        if (yu6Var.getVisibility() != 8) {
            yu6Var.setLayoutParams(tzg.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            yu6Var.requestLayout();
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
            acVar.setText(qo6.M0(2131748370, null));
            an.i3(new bs6(this, b), 1000L);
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
            a0 = qo6.a0(null, null, 2131748373, qo6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = qo6.a0(null, null, 2131748373, sb.toString());
        }
        String a02 = qo6.a0(null, null, 2131748372, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new zw4(ord.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        an.i3(this.b0, 1000L);
    }

    @Override // h6b
    public final void updateColors() {
        this.b.setTextColor(ord.v0(null, ord.A6, false));
        int i = ord.x6;
        this.c.setTextColor(ord.v0(null, i, false));
        int i2 = ord.k6;
        this.d.setTextColor(ord.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(ord.v0(null, i2, false));
        this.n.setTextColor(ord.v0(null, i2, false));
        this.r.setTextColor(ord.v0(null, i, false));
        this.s.setTextColor(ord.v0(null, ord.k7, false));
        this.a.invalidate();
    }
}
