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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nh6 extends xqa {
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
    public final mh6 R;
    public boolean S;
    public final hh6 T;
    public final hh6 U;
    public final hh6 V;
    public boolean W;
    public final lh6 a;
    public final /* synthetic */ ak6 a0;
    public final TextView b;
    public final nta c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final xb n;
    public final xb r;
    public final TextView s;
    public final bk6 w;
    public final s59 x;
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
    public nh6(ak6 ak6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = ak6Var;
        this.T = new hh6(this, (byte) 4);
        this.U = new hh6(this, (byte) 6);
        this.V = new hh6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        s59 s59Var = new s59(context);
        this.x = s59Var;
        if (!z || ak6Var.G == 3) {
            s59Var.f(R.raw.email_check_inbox, lq7.E1, lq7.E1, null);
        } else {
            s59Var.f(R.raw.email_setup_heart, lq7.E1, lq7.E1, null);
        }
        final byte b2 = 0;
        s59Var.setAutoRepeat(false);
        frameLayout.addView(s59Var, rwe.e(lq7.E1, lq7.E1, 1));
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, rwe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                ls2.s(textView, 1, 18.0f);
                textView.setText(xd6.M0(ak6Var.G != 3 ? 2131752100 : z ? 2131743266 : 2131752102, null));
                textView.setGravity(17);
                textView.setLineSpacing(hl.M(2.0f), 1.0f);
                addView(textView, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                nta ntaVar = new nta(null, context, false);
                this.c = ntaVar;
                ntaVar.setTextSize(1, 14.0f);
                ntaVar.setGravity(17);
                ntaVar.setLineSpacing(hl.M(2.0f), 1.0f);
                addView(ntaVar, rwe.t(-2, -2, 1, 24, 8, 24, 0));
                lh6 lh6Var = new lh6((byte) 0, context, this);
                this.a = lh6Var;
                addView(lh6Var, rwe.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(hl.M(2.0f), 1.0f);
                textView2.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, hl.M(9.0f), hl.M(18.0f), hl.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new qy2(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) xd6.M0(2131745041, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: kh6
                    public final /* synthetic */ nh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        nh6 nh6Var = this.b;
                        switch (b4) {
                            case 0:
                                lq7.e().a(new zb0(nh6Var, (byte) 1), lq7.f5);
                                Context context2 = nh6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g11.h;
                                r0f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                sb4 a = nse.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new g44(nh6Var, a, (byte) 22));
                                break;
                            case 1:
                                nh6Var.o();
                                break;
                            default:
                                TextView textView3 = nh6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    nh6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = nh6Var.M;
                                    tL_auth_resendCode.phone_code_hash = nh6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", nh6Var.J);
                                    bundle.putString("ephone", nh6Var.K);
                                    bundle.putString("phoneFormated", nh6Var.M);
                                    i2 = ((e) nh6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new n85(nh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                hl.U3(frameLayout2, ak6Var.G == 3 && !z, 1.0f, true, false);
                xb xbVar = new xb(context, (byte) 24);
                this.n = xbVar;
                xbVar.setText(xd6.M0(2131748483, null));
                xbVar.setGravity(17);
                xbVar.setTextSize(1, 14.0f);
                xbVar.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                xbVar.setMaxLines(2);
                xbVar.setOnClickListener(new yx5(this, context, (byte) 7));
                frameLayout2.addView(xbVar);
                xb xbVar2 = new xb(context, (byte) 25);
                this.r = xbVar2;
                xbVar2.setGravity(17);
                xbVar2.setTextSize(1, 14.0f);
                xbVar2.setLineSpacing(hl.M(2.0f), 1.0f);
                xbVar2.setMaxLines(3);
                xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: kh6
                    public final /* synthetic */ nh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        nh6 nh6Var = this.b;
                        switch (b4) {
                            case 0:
                                lq7.e().a(new zb0(nh6Var, (byte) 1), lq7.f5);
                                Context context2 = nh6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g11.h;
                                r0f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                sb4 a = nse.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new g44(nh6Var, a, (byte) 22));
                                break;
                            case 1:
                                nh6Var.o();
                                break;
                            default:
                                TextView textView3 = nh6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    nh6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = nh6Var.M;
                                    tL_auth_resendCode.phone_code_hash = nh6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", nh6Var.J);
                                    bundle.putString("ephone", nh6Var.K);
                                    bundle.putString("phoneFormated", nh6Var.M);
                                    i2 = ((e) nh6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new n85(nh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xbVar2.setPadding(0, hl.M(16.0f), 0, hl.M(16.0f));
                xbVar2.setVisibility(8);
                frameLayout2.addView(xbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(hl.M(2.0f), 1.0f);
                textView3.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(xd6.M0(2131745840, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: kh6
                    public final /* synthetic */ nh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        nh6 nh6Var = this.b;
                        switch (b4) {
                            case 0:
                                lq7.e().a(new zb0(nh6Var, (byte) 1), lq7.f5);
                                Context context2 = nh6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g11.h;
                                r0f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                sb4 a = nse.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new g44(nh6Var, a, (byte) 22));
                                break;
                            case 1:
                                nh6Var.o();
                                break;
                            default:
                                TextView textView32 = nh6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    nh6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = nh6Var.M;
                                    tL_auth_resendCode.phone_code_hash = nh6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", nh6Var.J);
                                    bundle.putString("ephone", nh6Var.K);
                                    bundle.putString("phoneFormated", nh6Var.M);
                                    i2 = ((e) nh6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new n85(nh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                hl.U3(textView3, false, 1.0f, true, false);
                bk6 bk6Var = new bk6(context);
                this.w = bk6Var;
                er9.c(bk6Var);
                mh6 mh6Var = new mh6(context, b2);
                this.R = mh6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                v43 v43Var = rt3.e;
                loadAnimation.setInterpolator(v43Var);
                mh6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(v43Var);
                mh6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, rwe.e(-2, -2, 17));
                mh6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(xd6.M0(2131742411, "WrongCode"));
                textView4.setLineSpacing(hl.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                mh6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(mh6Var, rwe.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, rwe.e(-1, -2, 48));
                    frameLayout4.addView(bk6Var, rwe.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(mh6Var, rwe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, rwe.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, rwe.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        ls2.s(textView5, 1, 18.0f);
        textView5.setText(xd6.M0(ak6Var.G != 3 ? 2131752100 : z ? 2131743266 : 2131752102, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView5, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        nta ntaVar2 = new nta(null, context, false);
        this.c = ntaVar2;
        ntaVar2.setTextSize(1, 14.0f);
        ntaVar2.setGravity(17);
        ntaVar2.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(ntaVar2, rwe.t(-2, -2, 1, 24, 8, 24, 0));
        lh6 lh6Var2 = new lh6((byte) 0, context, this);
        this.a = lh6Var2;
        addView(lh6Var2, rwe.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(hl.M(2.0f), 1.0f);
        textView22.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, hl.M(9.0f), hl.M(18.0f), hl.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new qy2(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131745041, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: kh6
            public final /* synthetic */ nh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                nh6 nh6Var = this.b;
                switch (b4) {
                    case 0:
                        lq7.e().a(new zb0(nh6Var, (byte) 1), lq7.f5);
                        Context context2 = nh6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g11.h;
                        r0f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        sb4 a = nse.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new g44(nh6Var, a, (byte) 22));
                        break;
                    case 1:
                        nh6Var.o();
                        break;
                    default:
                        TextView textView32 = nh6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            nh6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = nh6Var.M;
                            tL_auth_resendCode.phone_code_hash = nh6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", nh6Var.J);
                            bundle.putString("ephone", nh6Var.K);
                            bundle.putString("phoneFormated", nh6Var.M);
                            i2 = ((e) nh6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new n85(nh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        hl.U3(frameLayout22, ak6Var.G == 3 && !z, 1.0f, true, false);
        xb xbVar3 = new xb(context, (byte) 24);
        this.n = xbVar3;
        xbVar3.setText(xd6.M0(2131748483, null));
        xbVar3.setGravity(17);
        xbVar3.setTextSize(1, 14.0f);
        xbVar3.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        xbVar3.setMaxLines(2);
        xbVar3.setOnClickListener(new yx5(this, context, (byte) 7));
        frameLayout22.addView(xbVar3);
        xb xbVar22 = new xb(context, (byte) 25);
        this.r = xbVar22;
        xbVar22.setGravity(17);
        xbVar22.setTextSize(1, 14.0f);
        xbVar22.setLineSpacing(hl.M(2.0f), 1.0f);
        xbVar22.setMaxLines(3);
        xbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: kh6
            public final /* synthetic */ nh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                nh6 nh6Var = this.b;
                switch (b4) {
                    case 0:
                        lq7.e().a(new zb0(nh6Var, (byte) 1), lq7.f5);
                        Context context2 = nh6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g11.h;
                        r0f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        sb4 a = nse.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new g44(nh6Var, a, (byte) 22));
                        break;
                    case 1:
                        nh6Var.o();
                        break;
                    default:
                        TextView textView32 = nh6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            nh6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = nh6Var.M;
                            tL_auth_resendCode.phone_code_hash = nh6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", nh6Var.J);
                            bundle.putString("ephone", nh6Var.K);
                            bundle.putString("phoneFormated", nh6Var.M);
                            i2 = ((e) nh6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new n85(nh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        xbVar22.setPadding(0, hl.M(16.0f), 0, hl.M(16.0f));
        xbVar22.setVisibility(8);
        frameLayout22.addView(xbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(hl.M(2.0f), 1.0f);
        textView32.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(xd6.M0(2131745840, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: kh6
            public final /* synthetic */ nh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                nh6 nh6Var = this.b;
                switch (b4) {
                    case 0:
                        lq7.e().a(new zb0(nh6Var, (byte) 1), lq7.f5);
                        Context context2 = nh6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g11.h;
                        r0f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        sb4 a = nse.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new g44(nh6Var, a, (byte) 22));
                        break;
                    case 1:
                        nh6Var.o();
                        break;
                    default:
                        TextView textView322 = nh6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            nh6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = nh6Var.M;
                            tL_auth_resendCode.phone_code_hash = nh6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", nh6Var.J);
                            bundle.putString("ephone", nh6Var.K);
                            bundle.putString("phoneFormated", nh6Var.M);
                            i2 = ((e) nh6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new n85(nh6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        hl.U3(textView32, false, 1.0f, true, false);
        bk6 bk6Var2 = new bk6(context);
        this.w = bk6Var2;
        er9.c(bk6Var2);
        mh6 mh6Var2 = new mh6(context, b2);
        this.R = mh6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        v43 v43Var2 = rt3.e;
        loadAnimation3.setInterpolator(v43Var2);
        mh6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(v43Var2);
        mh6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, rwe.e(-2, -2, 17));
        mh6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(xd6.M0(2131742411, "WrongCode"));
        textView42.setLineSpacing(hl.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        mh6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, rwe.l(1.0f, -1, 0));
    }

    @Override // xqa
    public final void g() {
        if (this.I != 0) {
            hl.r(this.V);
        }
    }

    @Override // xqa
    public String getHeaderName() {
        return xd6.M0(2131743266, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xqa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        hl.r(this.U);
        lh6 lh6Var = this.a;
        byte b = 1;
        lh6Var.e = true;
        yk2[] yk2VarArr = lh6Var.f;
        byte b2 = 0;
        if (yk2VarArr != null) {
            for (yk2 yk2Var : yk2VarArr) {
                yk2Var.B(0.0f);
            }
        }
        String code = lh6Var.getCode();
        int length = code.length();
        ak6 ak6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (ak6Var.getParentActivity() == null) {
                return;
            }
            try {
                lh6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (yk2 yk2Var2 : lh6Var.f) {
                yk2Var2.A(1.0f);
            }
            lh6Var.f[0].requestFocus();
            hl.B3(10.0f, lh6Var, new hh6(this, b));
            return;
        }
        this.F = true;
        ak6Var.A1(0, true);
        if (ak6Var.G == 3) {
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
        lh6Var.e = true;
        yk2[] yk2VarArr2 = lh6Var.f;
        if (yk2VarArr2 != null) {
            for (yk2 yk2Var3 : yk2VarArr2) {
                yk2Var3.B(0.0f);
            }
        }
        i = ((e) ak6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new eh6(this, code, b2), 10);
    }

    @Override // xqa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            hl.e3(new hh6(this, (byte) 8), ak6.A0);
        }
    }

    @Override // xqa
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

    @Override // xqa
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

    @Override // xqa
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
            ak6 ak6Var = this.a0;
            byte b = ak6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            nta ntaVar = this.c;
            if (b == 3) {
                ntaVar.setText(xd6.a0(null, null, 2131752099, this.L));
                hl.U3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                ntaVar.setText(xd6.a0(null, null, 2131743265, this.L));
                hl.U3(frameLayout, false, 1.0f, true, false);
            } else {
                hl.U3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            lh6 lh6Var = this.a;
            lh6Var.b(i2, 1);
            for (yk2 yk2Var : lh6Var.f) {
                yk2Var.setShowSoftInputOnFocusCompat(hl.B1());
                yk2Var.addTextChangedListener(new b7(this, (byte) 27));
                yk2Var.setOnFocusChangeListener(new ts0(this, (byte) 6));
            }
            lh6Var.setText("");
            if (!this.O && ak6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    pqb pqbVar = new pqb();
                    pqbVar.a |= 256;
                    pqbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    pqbVar.c = i3;
                    spannableStringBuilder.setSpan(new qqb(pqbVar, 0), indexOf, i3, 0);
                }
                ntaVar.setText(hl.n0(xd6.M0(2131752101, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            ak6Var.L1(lh6Var.f[0]);
            lh6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                hl.e3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                hl.e3(this.V, 1000L);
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
            lh6 lh6Var = this.a;
            if (i >= lh6Var.f.length) {
                lh6Var.postDelayed(new f66(this, runnable, (byte) 13), (r2.length * 75) + 400);
                return;
            } else {
                lh6Var.postDelayed(new tl3((Object) this, i, (byte) 19), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new fh6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        hl.S3(this.f, z);
        hl.S3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        bk6 bk6Var = this.w;
        if (bk6Var.getVisibility() != 8) {
            bk6Var.setLayoutParams(rwe.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            bk6Var.requestLayout();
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
            xbVar.setText(xd6.M0(2131748477, null));
            hl.e3(new hh6(this, b), 1000L);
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
            a0 = xd6.a0(null, null, 2131748480, xd6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = xd6.a0(null, null, 2131748480, sb.toString());
        }
        String a02 = xd6.a0(null, null, 2131748479, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new kp4(xrb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        xbVar.setText(valueOf);
        hl.e3(this.V, 1000L);
    }

    @Override // xqa, qrb
    public final void updateColors() {
        this.b.setTextColor(xrb.w0(null, xrb.G6, false));
        int i = xrb.D6;
        this.c.setTextColor(xrb.w0(null, i, false));
        int i2 = xrb.q6;
        this.d.setTextColor(xrb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(xrb.w0(null, i2, false));
        this.n.setTextColor(xrb.w0(null, i2, false));
        this.r.setTextColor(xrb.w0(null, i, false));
        this.s.setTextColor(xrb.w0(null, xrb.q7, false));
        this.a.invalidate();
    }
}
