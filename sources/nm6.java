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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nm6 extends uya {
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
    public final mm6 R;
    public boolean S;
    public final hm6 T;
    public final hm6 U;
    public final hm6 V;
    public boolean W;
    public final lm6 a;
    public final /* synthetic */ cp6 a0;
    public final TextView b;
    public final j1b c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final dp6 w;
    public final fd9 x;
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
    public nm6(cp6 cp6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = cp6Var;
        this.T = new hm6(this, (byte) 4);
        this.U = new hm6(this, (byte) 6);
        this.V = new hm6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fd9 fd9Var = new fd9(context);
        this.x = fd9Var;
        if (!z || cp6Var.G == 3) {
            fd9Var.f(R.raw.email_check_inbox, xw7.E1, xw7.E1, null);
        } else {
            fd9Var.f(R.raw.email_setup_heart, xw7.E1, xw7.E1, null);
        }
        final byte b2 = 0;
        fd9Var.setAutoRepeat(false);
        frameLayout.addView(fd9Var, o6f.e(xw7.E1, xw7.E1, 1));
        if (!bm.Q1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, o6f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                xu2.r(textView, 1, 18.0f);
                textView.setText(wi6.M0(cp6Var.G != 3 ? 2131752099 : z ? 2131743096 : 2131752101, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, o6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                j1b j1bVar = new j1b(null, context, false);
                this.c = j1bVar;
                j1bVar.setTextSize(1, 14.0f);
                j1bVar.setGravity(17);
                j1bVar.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(j1bVar, o6f.t(-2, -2, 1, 24, 8, 24, 0));
                lm6 lm6Var = new lm6((byte) 0, context, this);
                this.a = lm6Var;
                addView(lm6Var, o6f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new t03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) wi6.M0(2131744905, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: km6
                    public final /* synthetic */ nm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        nm6 nm6Var = this.b;
                        switch (b4) {
                            case 0:
                                xw7.e().a(new id0(nm6Var, (byte) 1), xw7.k5);
                                Context context2 = nm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = l21.h;
                                saf.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ne4 a = m2f.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new t64(nm6Var, a, (byte) 23));
                                break;
                            case 1:
                                nm6Var.o();
                                break;
                            default:
                                TextView textView3 = nm6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    nm6Var.p(false);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode.phone_number = nm6Var.M;
                                    tLMethod_auth_resendCode.phone_code_hash = nm6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", nm6Var.J);
                                    bundle.putString("ephone", nm6Var.K);
                                    bundle.putString("phoneFormated", nm6Var.M);
                                    i2 = ((e) nm6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new jd5(nm6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                bm.X3(frameLayout2, cp6Var.G == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(wi6.M0(2131748406, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new sy5(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(bm.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: km6
                    public final /* synthetic */ nm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        nm6 nm6Var = this.b;
                        switch (b4) {
                            case 0:
                                xw7.e().a(new id0(nm6Var, (byte) 1), xw7.k5);
                                Context context2 = nm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = l21.h;
                                saf.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ne4 a = m2f.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new t64(nm6Var, a, (byte) 23));
                                break;
                            case 1:
                                nm6Var.o();
                                break;
                            default:
                                TextView textView3 = nm6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    nm6Var.p(false);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode.phone_number = nm6Var.M;
                                    tLMethod_auth_resendCode.phone_code_hash = nm6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", nm6Var.J);
                                    bundle.putString("ephone", nm6Var.K);
                                    bundle.putString("phoneFormated", nm6Var.M);
                                    i2 = ((e) nm6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new jd5(nm6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                acVar2.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                acVar2.setVisibility(8);
                frameLayout2.addView(acVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(bm.M(2.0f), 1.0f);
                textView3.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(wi6.M0(2131745710, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: km6
                    public final /* synthetic */ nm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        nm6 nm6Var = this.b;
                        switch (b4) {
                            case 0:
                                xw7.e().a(new id0(nm6Var, (byte) 1), xw7.k5);
                                Context context2 = nm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = l21.h;
                                saf.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ne4 a = m2f.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new t64(nm6Var, a, (byte) 23));
                                break;
                            case 1:
                                nm6Var.o();
                                break;
                            default:
                                TextView textView32 = nm6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    nm6Var.p(false);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode.phone_number = nm6Var.M;
                                    tLMethod_auth_resendCode.phone_code_hash = nm6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", nm6Var.J);
                                    bundle.putString("ephone", nm6Var.K);
                                    bundle.putString("phoneFormated", nm6Var.M);
                                    i2 = ((e) nm6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new jd5(nm6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bm.X3(textView3, false, 1.0f, true, false);
                dp6 dp6Var = new dp6(context);
                this.w = dp6Var;
                on9.b(dp6Var);
                mm6 mm6Var = new mm6(context, b2);
                this.R = mm6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                a73 a73Var = fw3.e;
                loadAnimation.setInterpolator(a73Var);
                mm6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(a73Var);
                mm6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, o6f.e(-2, -2, 17));
                mm6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(wi6.M0(2131742235, "WrongCode"));
                textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                mm6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(mm6Var, o6f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, o6f.e(-1, -2, 48));
                    frameLayout4.addView(dp6Var, o6f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(mm6Var, o6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, o6f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, o6f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        xu2.r(textView5, 1, 18.0f);
        textView5.setText(wi6.M0(cp6Var.G != 3 ? 2131752099 : z ? 2131743096 : 2131752101, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView5, o6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        j1b j1bVar2 = new j1b(null, context, false);
        this.c = j1bVar2;
        j1bVar2.setTextSize(1, 14.0f);
        j1bVar2.setGravity(17);
        j1bVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(j1bVar2, o6f.t(-2, -2, 1, 24, 8, 24, 0));
        lm6 lm6Var2 = new lm6((byte) 0, context, this);
        this.a = lm6Var2;
        addView(lm6Var2, o6f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new t03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131744905, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: km6
            public final /* synthetic */ nm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                nm6 nm6Var = this.b;
                switch (b4) {
                    case 0:
                        xw7.e().a(new id0(nm6Var, (byte) 1), xw7.k5);
                        Context context2 = nm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = l21.h;
                        saf.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ne4 a = m2f.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new t64(nm6Var, a, (byte) 23));
                        break;
                    case 1:
                        nm6Var.o();
                        break;
                    default:
                        TextView textView32 = nm6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            nm6Var.p(false);
                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                            tLMethod_auth_resendCode.phone_number = nm6Var.M;
                            tLMethod_auth_resendCode.phone_code_hash = nm6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", nm6Var.J);
                            bundle.putString("ephone", nm6Var.K);
                            bundle.putString("phoneFormated", nm6Var.M);
                            i2 = ((e) nm6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new jd5(nm6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        bm.X3(frameLayout22, cp6Var.G == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(wi6.M0(2131748406, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new sy5(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(bm.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: km6
            public final /* synthetic */ nm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                nm6 nm6Var = this.b;
                switch (b4) {
                    case 0:
                        xw7.e().a(new id0(nm6Var, (byte) 1), xw7.k5);
                        Context context2 = nm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = l21.h;
                        saf.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ne4 a = m2f.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new t64(nm6Var, a, (byte) 23));
                        break;
                    case 1:
                        nm6Var.o();
                        break;
                    default:
                        TextView textView32 = nm6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            nm6Var.p(false);
                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                            tLMethod_auth_resendCode.phone_number = nm6Var.M;
                            tLMethod_auth_resendCode.phone_code_hash = nm6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", nm6Var.J);
                            bundle.putString("ephone", nm6Var.K);
                            bundle.putString("phoneFormated", nm6Var.M);
                            i2 = ((e) nm6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new jd5(nm6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        acVar22.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
        acVar22.setVisibility(8);
        frameLayout22.addView(acVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(bm.M(2.0f), 1.0f);
        textView32.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(wi6.M0(2131745710, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: km6
            public final /* synthetic */ nm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                nm6 nm6Var = this.b;
                switch (b4) {
                    case 0:
                        xw7.e().a(new id0(nm6Var, (byte) 1), xw7.k5);
                        Context context2 = nm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = l21.h;
                        saf.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ne4 a = m2f.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new t64(nm6Var, a, (byte) 23));
                        break;
                    case 1:
                        nm6Var.o();
                        break;
                    default:
                        TextView textView322 = nm6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            nm6Var.p(false);
                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                            tLMethod_auth_resendCode.phone_number = nm6Var.M;
                            tLMethod_auth_resendCode.phone_code_hash = nm6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", nm6Var.J);
                            bundle.putString("ephone", nm6Var.K);
                            bundle.putString("phoneFormated", nm6Var.M);
                            i2 = ((e) nm6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_resendCode, new jd5(nm6Var, bundle, tLMethod_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        bm.X3(textView32, false, 1.0f, true, false);
        dp6 dp6Var2 = new dp6(context);
        this.w = dp6Var2;
        on9.b(dp6Var2);
        mm6 mm6Var2 = new mm6(context, b2);
        this.R = mm6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        a73 a73Var2 = fw3.e;
        loadAnimation3.setInterpolator(a73Var2);
        mm6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(a73Var2);
        mm6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, o6f.e(-2, -2, 17));
        mm6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(wi6.M0(2131742235, "WrongCode"));
        textView42.setLineSpacing(bm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        mm6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, o6f.l(1.0f, -1, 0));
    }

    @Override // uya
    public final void g() {
        if (this.I != 0) {
            bm.r(this.V);
        }
    }

    @Override // uya
    public String getHeaderName() {
        return wi6.M0(2131743096, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uya
    public final void h(String str) {
        TLMethod_auth_signIn tLMethod_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        bm.r(this.U);
        lm6 lm6Var = this.a;
        byte b = 1;
        lm6Var.e = true;
        ym2[] ym2VarArr = lm6Var.f;
        byte b2 = 0;
        if (ym2VarArr != null) {
            for (ym2 ym2Var : ym2VarArr) {
                ym2Var.C(0.0f);
            }
        }
        String code = lm6Var.getCode();
        int length = code.length();
        cp6 cp6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (cp6Var.getParentActivity() == null) {
                return;
            }
            try {
                lm6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (ym2 ym2Var2 : lm6Var.f) {
                ym2Var2.B(1.0f);
            }
            lm6Var.f[0].requestFocus();
            bm.E3(10.0f, lm6Var, new hm6(this, b));
            return;
        }
        this.F = true;
        cp6Var.K1(0, true);
        if (cp6Var.G == 3) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
            tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode.code = code;
            tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
            tLMethod_auth_signIn = tLMethod_account_verifyEmail;
        } else if (this.O) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail2 = new TLMethod_account_verifyEmail();
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup.phone_number = this.M;
            tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.N;
            tLMethod_account_verifyEmail2.purpose = tL_emailVerifyPurposeLoginSetup;
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode2.code = code;
            tLMethod_account_verifyEmail2.verification = tL_emailVerificationCode2;
            tLMethod_auth_signIn = tLMethod_account_verifyEmail2;
        } else {
            TLMethod_auth_signIn tLMethod_auth_signIn2 = new TLMethod_auth_signIn();
            tLMethod_auth_signIn2.phone_number = this.M;
            tLMethod_auth_signIn2.phone_code_hash = this.N;
            if (this.G != null) {
                TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                tL_emailVerificationGoogle.token = this.G.b;
                tLMethod_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                tLMethod_auth_signIn = tLMethod_auth_signIn2;
            } else {
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode3.code = code;
                tLMethod_auth_signIn2.email_verification = tL_emailVerificationCode3;
                tLMethod_auth_signIn = tLMethod_auth_signIn2;
            }
        }
        lm6Var.e = true;
        ym2[] ym2VarArr2 = lm6Var.f;
        if (ym2VarArr2 != null) {
            for (ym2 ym2Var3 : ym2VarArr2) {
                ym2Var3.C(0.0f);
            }
        }
        i = ((e) cp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_signIn, new em6(this, code, b2), 10);
    }

    @Override // uya
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            bm.h3(new hm6(this, (byte) 8), cp6.D0);
        }
    }

    @Override // uya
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

    @Override // uya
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

    @Override // uya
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
            cp6 cp6Var = this.a0;
            byte b = cp6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            j1b j1bVar = this.c;
            if (b == 3) {
                j1bVar.setText(wi6.a0(null, null, 2131752098, this.L));
                bm.X3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                j1bVar.setText(wi6.a0(null, null, 2131743095, this.L));
                bm.X3(frameLayout, false, 1.0f, true, false);
            } else {
                bm.X3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            lm6 lm6Var = this.a;
            lm6Var.b(i2, 1);
            for (ym2 ym2Var : lm6Var.f) {
                ym2Var.setShowSoftInputOnFocusCompat(bm.E1());
                ym2Var.addTextChangedListener(new d7(this, (byte) 29));
                ym2Var.setOnFocusChangeListener(new yt0(this, (byte) 6));
            }
            lm6Var.setText("");
            if (!this.O && cp6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    gzb gzbVar = new gzb();
                    gzbVar.a |= 256;
                    gzbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    gzbVar.c = i3;
                    spannableStringBuilder.setSpan(new hzb(gzbVar, 0), indexOf, i3, 0);
                }
                j1bVar.setText(bm.n0(wi6.M0(2131752100, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            cp6Var.W1(lm6Var.f[0]);
            lm6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                bm.h3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                bm.h3(this.V, 1000L);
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
            lm6 lm6Var = this.a;
            if (i >= lm6Var.f.length) {
                lm6Var.postDelayed(new n86(this, runnable, (byte) 18), (r2.length * 75) + 400);
                return;
            } else {
                lm6Var.postDelayed(new d33((Object) this, i, (byte) 20), i * 75);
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
        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
        tLMethod_auth_resetLoginEmail.phone_number = this.M;
        tLMethod_auth_resetLoginEmail.phone_code_hash = this.N;
        this.a0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new fm6(this, bundle, tLMethod_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        bm.V3(this.f, z);
        bm.V3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        dp6 dp6Var = this.w;
        if (dp6Var.getVisibility() != 8) {
            dp6Var.setLayoutParams(o6f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            dp6Var.requestLayout();
        }
    }

    public final void q() {
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        byte b = 0;
        ac acVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            acVar.setVisibility(0);
            acVar.setText(wi6.M0(2131748400, null));
            bm.h3(new hm6(this, b), 1000L);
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
            a0 = wi6.a0(null, null, 2131748403, wi6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = wi6.a0(null, null, 2131748403, sb.toString());
        }
        String a02 = wi6.a0(null, null, 2131748402, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new fs4(p0c.k6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        bm.h3(this.V, 1000L);
    }

    @Override // uya
    public final void updateColors() {
        this.b.setTextColor(p0c.v0(null, p0c.A6, false));
        int i = p0c.x6;
        this.c.setTextColor(p0c.v0(null, i, false));
        int i2 = p0c.k6;
        this.d.setTextColor(p0c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(p0c.v0(null, i2, false));
        this.n.setTextColor(p0c.v0(null, i2, false));
        this.r.setTextColor(p0c.v0(null, i, false));
        this.s.setTextColor(p0c.v0(null, p0c.k7, false));
        this.a.invalidate();
    }
}
