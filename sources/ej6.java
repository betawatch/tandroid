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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ej6 extends iqa {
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
    public final dj6 U;
    public boolean V;
    public final yi6 W;
    public final cj6 a;
    public final yi6 a0;
    public final TextView b;
    public final yi6 b0;
    public final ysa c;
    public boolean c0;
    public final TextView d;
    public final /* synthetic */ tl6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final ul6 w;
    public final d79 x;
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
    public ej6(tl6 tl6Var, Context context, boolean z) {
        super(context);
        int i;
        this.d0 = tl6Var;
        this.W = new yi6(this, (byte) 4);
        this.a0 = new yi6(this, (byte) 6);
        this.b0 = new yi6(this, (byte) 7);
        this.T = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        d79 d79Var = new d79(context);
        this.x = d79Var;
        if (!z || tl6Var.J == 3) {
            d79Var.f(R.raw.email_check_inbox, ws7.E1, ws7.E1, null);
        } else {
            d79Var.f(R.raw.email_setup_heart, ws7.E1, ws7.E1, null);
        }
        final byte b2 = 0;
        d79Var.setAutoRepeat(false);
        frameLayout.addView(d79Var, g2i.e(ws7.E1, ws7.E1, 1));
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, g2i.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                os2.t(textView, 1, 18.0f);
                textView.setText(rf6.M0(tl6Var.J != 3 ? 2131752066 : z ? 2131743032 : 2131752068, null));
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                ysa ysaVar = new ysa(null, context, false);
                this.c = ysaVar;
                ysaVar.setTextSize(1, 14.0f);
                ysaVar.setGravity(17);
                ysaVar.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(ysaVar, g2i.t(-2, -2, 1, 24, 8, 24, 0));
                cj6 cj6Var = new cj6((byte) 0, context, this);
                this.a = cj6Var;
                addView(cj6Var, g2i.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, pm.M(9.0f), pm.M(18.0f), pm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new ny2(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) rf6.M0(2131744844, null));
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
                                ws7.e().a(new vd0(ej6Var, (byte) 1), ws7.l5);
                                Context context2 = ej6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = n21.h;
                                z6i.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                fd4 a = ryh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new sv3(ej6Var, a, (byte) 27));
                                break;
                            case 1:
                                ej6Var.o();
                                break;
                            default:
                                TextView textView3 = ej6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ej6Var.p(false);
                                    t0e t0eVar = new t0e();
                                    t0eVar.phone_number = ej6Var.P;
                                    t0eVar.phone_code_hash = ej6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ej6Var.M);
                                    bundle.putString("ephone", ej6Var.N);
                                    bundle.putString("phoneFormated", ej6Var.P);
                                    i2 = ((e) ej6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(t0eVar, new ub5(ej6Var, bundle, t0eVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                pm.Y3(frameLayout2, tl6Var.J == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 28);
                this.n = acVar;
                acVar.setText(rf6.M0(2131748343, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new kx5(this, context, (byte) 9));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 29);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(pm.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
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
                                ws7.e().a(new vd0(ej6Var, (byte) 1), ws7.l5);
                                Context context2 = ej6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = n21.h;
                                z6i.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                fd4 a = ryh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new sv3(ej6Var, a, (byte) 27));
                                break;
                            case 1:
                                ej6Var.o();
                                break;
                            default:
                                TextView textView3 = ej6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ej6Var.p(false);
                                    t0e t0eVar = new t0e();
                                    t0eVar.phone_number = ej6Var.P;
                                    t0eVar.phone_code_hash = ej6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ej6Var.M);
                                    bundle.putString("ephone", ej6Var.N);
                                    bundle.putString("phoneFormated", ej6Var.P);
                                    i2 = ((e) ej6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(t0eVar, new ub5(ej6Var, bundle, t0eVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                acVar2.setPadding(0, pm.M(16.0f), 0, pm.M(16.0f));
                acVar2.setVisibility(8);
                frameLayout2.addView(acVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(pm.M(2.0f), 1.0f);
                textView3.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(rf6.M0(2131745649, null));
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
                                ws7.e().a(new vd0(ej6Var, (byte) 1), ws7.l5);
                                Context context2 = ej6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = n21.h;
                                z6i.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                fd4 a = ryh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new sv3(ej6Var, a, (byte) 27));
                                break;
                            case 1:
                                ej6Var.o();
                                break;
                            default:
                                TextView textView32 = ej6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    ej6Var.p(false);
                                    t0e t0eVar = new t0e();
                                    t0eVar.phone_number = ej6Var.P;
                                    t0eVar.phone_code_hash = ej6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ej6Var.M);
                                    bundle.putString("ephone", ej6Var.N);
                                    bundle.putString("phoneFormated", ej6Var.P);
                                    i2 = ((e) ej6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(t0eVar, new ub5(ej6Var, bundle, t0eVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pm.Y3(textView3, false, 1.0f, true, false);
                ul6 ul6Var = new ul6(context);
                this.w = ul6Var;
                c27.r(ul6Var);
                dj6 dj6Var = new dj6(context, b2);
                this.U = dj6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                t43 t43Var = dv3.e;
                loadAnimation.setInterpolator(t43Var);
                dj6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(t43Var);
                dj6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, g2i.e(-2, -2, 17));
                dj6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(rf6.M0(2131742170, "WrongCode"));
                textView4.setLineSpacing(pm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                dj6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(dj6Var, g2i.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, g2i.e(-1, -2, 48));
                    frameLayout4.addView(ul6Var, g2i.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(dj6Var, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, g2i.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, g2i.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        os2.t(textView5, 1, 18.0f);
        textView5.setText(rf6.M0(tl6Var.J != 3 ? 2131752066 : z ? 2131743032 : 2131752068, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView5, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        ysa ysaVar2 = new ysa(null, context, false);
        this.c = ysaVar2;
        ysaVar2.setTextSize(1, 14.0f);
        ysaVar2.setGravity(17);
        ysaVar2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(ysaVar2, g2i.t(-2, -2, 1, 24, 8, 24, 0));
        cj6 cj6Var2 = new cj6((byte) 0, context, this);
        this.a = cj6Var2;
        addView(cj6Var2, g2i.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        textView22.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, pm.M(9.0f), pm.M(18.0f), pm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new ny2(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131744844, null));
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
                        ws7.e().a(new vd0(ej6Var, (byte) 1), ws7.l5);
                        Context context2 = ej6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = n21.h;
                        z6i.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        fd4 a = ryh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new sv3(ej6Var, a, (byte) 27));
                        break;
                    case 1:
                        ej6Var.o();
                        break;
                    default:
                        TextView textView32 = ej6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ej6Var.p(false);
                            t0e t0eVar = new t0e();
                            t0eVar.phone_number = ej6Var.P;
                            t0eVar.phone_code_hash = ej6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ej6Var.M);
                            bundle.putString("ephone", ej6Var.N);
                            bundle.putString("phoneFormated", ej6Var.P);
                            i2 = ((e) ej6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(t0eVar, new ub5(ej6Var, bundle, t0eVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        pm.Y3(frameLayout22, tl6Var.J == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 28);
        this.n = acVar3;
        acVar3.setText(rf6.M0(2131748343, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new kx5(this, context, (byte) 9));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 29);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(pm.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: bj6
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
                        ws7.e().a(new vd0(ej6Var, (byte) 1), ws7.l5);
                        Context context2 = ej6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = n21.h;
                        z6i.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        fd4 a = ryh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new sv3(ej6Var, a, (byte) 27));
                        break;
                    case 1:
                        ej6Var.o();
                        break;
                    default:
                        TextView textView32 = ej6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ej6Var.p(false);
                            t0e t0eVar = new t0e();
                            t0eVar.phone_number = ej6Var.P;
                            t0eVar.phone_code_hash = ej6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ej6Var.M);
                            bundle.putString("ephone", ej6Var.N);
                            bundle.putString("phoneFormated", ej6Var.P);
                            i2 = ((e) ej6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(t0eVar, new ub5(ej6Var, bundle, t0eVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        acVar22.setPadding(0, pm.M(16.0f), 0, pm.M(16.0f));
        acVar22.setVisibility(8);
        frameLayout22.addView(acVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(pm.M(2.0f), 1.0f);
        textView32.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(rf6.M0(2131745649, null));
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
                        ws7.e().a(new vd0(ej6Var, (byte) 1), ws7.l5);
                        Context context2 = ej6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = n21.h;
                        z6i.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        fd4 a = ryh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new sv3(ej6Var, a, (byte) 27));
                        break;
                    case 1:
                        ej6Var.o();
                        break;
                    default:
                        TextView textView322 = ej6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            ej6Var.p(false);
                            t0e t0eVar = new t0e();
                            t0eVar.phone_number = ej6Var.P;
                            t0eVar.phone_code_hash = ej6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ej6Var.M);
                            bundle.putString("ephone", ej6Var.N);
                            bundle.putString("phoneFormated", ej6Var.P);
                            i2 = ((e) ej6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(t0eVar, new ub5(ej6Var, bundle, t0eVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        pm.Y3(textView32, false, 1.0f, true, false);
        ul6 ul6Var2 = new ul6(context);
        this.w = ul6Var2;
        c27.r(ul6Var2);
        dj6 dj6Var2 = new dj6(context, b2);
        this.U = dj6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        t43 t43Var2 = dv3.e;
        loadAnimation3.setInterpolator(t43Var2);
        dj6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(t43Var2);
        dj6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, g2i.e(-2, -2, 17));
        dj6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(rf6.M0(2131742170, "WrongCode"));
        textView42.setLineSpacing(pm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        dj6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, g2i.l(1.0f, -1, 0));
    }

    @Override // iqa
    public final void g() {
        if (this.L != 0) {
            pm.r(this.b0);
        }
    }

    @Override // iqa
    public String getHeaderName() {
        return rf6.M0(2131743032, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iqa
    public final void h(String str) {
        x0e x0eVar;
        int i;
        if (this.I) {
            return;
        }
        pm.r(this.a0);
        cj6 cj6Var = this.a;
        byte b = 1;
        cj6Var.e = true;
        vk2[] vk2VarArr = cj6Var.f;
        byte b2 = 0;
        if (vk2VarArr != null) {
            for (vk2 vk2Var : vk2VarArr) {
                vk2Var.C(0.0f);
            }
        }
        String code = cj6Var.getCode();
        int length = code.length();
        tl6 tl6Var = this.d0;
        if (length == 0 && this.J == null) {
            if (tl6Var.getParentActivity() == null) {
                return;
            }
            try {
                cj6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (vk2 vk2Var2 : cj6Var.f) {
                vk2Var2.B(1.0f);
            }
            cj6Var.f[0].requestFocus();
            pm.F3(10.0f, cj6Var, new yi6(this, b));
            return;
        }
        this.I = true;
        tl6Var.R1(0, true);
        if (tl6Var.J == 3) {
            pzd pzdVar = new pzd();
            pzdVar.purpose = new ewb((byte) 0);
            bwb bwbVar = new bwb();
            bwbVar.code = code;
            pzdVar.verification = bwbVar;
            x0eVar = pzdVar;
        } else if (this.R) {
            pzd pzdVar2 = new pzd();
            fwb fwbVar = new fwb();
            fwbVar.phone_number = this.P;
            fwbVar.phone_code_hash = this.Q;
            pzdVar2.purpose = fwbVar;
            bwb bwbVar2 = new bwb();
            bwbVar2.code = code;
            pzdVar2.verification = bwbVar2;
            x0eVar = pzdVar2;
        } else {
            x0e x0eVar2 = new x0e();
            x0eVar2.phone_number = this.P;
            x0eVar2.phone_code_hash = this.Q;
            if (this.J != null) {
                cwb cwbVar = new cwb();
                cwbVar.token = this.J.b;
                x0eVar2.email_verification = cwbVar;
                x0eVar = x0eVar2;
            } else {
                bwb bwbVar3 = new bwb();
                bwbVar3.code = code;
                x0eVar2.email_verification = bwbVar3;
                x0eVar = x0eVar2;
            }
        }
        cj6Var.e = true;
        vk2[] vk2VarArr2 = cj6Var.f;
        if (vk2VarArr2 != null) {
            for (vk2 vk2Var3 : vk2VarArr2) {
                vk2Var3.C(0.0f);
            }
        }
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(x0eVar, new vi6(this, code, b2), 10);
    }

    @Override // iqa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            pm.i3(new yi6(this, (byte) 8), tl6.G0);
        }
    }

    @Override // iqa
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

    @Override // iqa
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

    @Override // iqa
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
            tl6 tl6Var = this.d0;
            byte b = tl6Var.J;
            byte b2 = 8;
            FrameLayout frameLayout = this.h;
            ysa ysaVar = this.c;
            if (b == 3) {
                ysaVar.setText(rf6.a0(null, null, 2131752065, this.O));
                pm.Y3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                ysaVar.setText(rf6.a0(null, null, 2131743031, this.O));
                pm.Y3(frameLayout, false, 1.0f, true, false);
            } else {
                pm.Y3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.L == 0 ? 0 : 8);
                this.r.setVisibility(this.L != 0 ? 0 : 8);
                if (this.L != 0) {
                    q();
                }
            }
            int i = this.S;
            cj6 cj6Var = this.a;
            cj6Var.b(i, 1);
            for (vk2 vk2Var : cj6Var.f) {
                vk2Var.setShowSoftInputOnFocusCompat(pm.E1());
                vk2Var.addTextChangedListener(new ez4(this, b2));
                vk2Var.setOnFocusChangeListener(new au0(this, (byte) 6));
            }
            cj6Var.setText("");
            if (!this.R && tl6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    qte qteVar = new qte();
                    qteVar.a |= 256;
                    qteVar.b = indexOf;
                    int i2 = lastIndexOf + 1;
                    qteVar.c = i2;
                    spannableStringBuilder.setSpan(new rte(qteVar, 0), indexOf, i2, 0);
                }
                ysaVar.setText(pm.n0(rf6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                b2 = 0;
            }
            this.w.setVisibility(b2);
            this.d.setVisibility(b2);
            tl6Var.d2(cj6Var.f[0]);
            cj6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                pm.i3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                pm.i3(this.b0, 1000L);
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
            cj6 cj6Var = this.a;
            if (i >= cj6Var.f.length) {
                cj6Var.postDelayed(new b36(this, runnable, (byte) 28), (r2.length * 75) + 400);
                return;
            } else {
                cj6Var.postDelayed(new w03((Object) this, i, (byte) 20), i * 75);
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
        v0e v0eVar = new v0e();
        v0eVar.phone_number = this.P;
        v0eVar.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(v0eVar, new xi6(this, bundle, v0eVar, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        pm.W3(this.f, z);
        pm.W3(this.h, (z || this.d0.J == 3 || this.T) ? false : true);
        ul6 ul6Var = this.w;
        if (ul6Var.getVisibility() != 8) {
            ul6Var.setLayoutParams(g2i.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            ul6Var.requestLayout();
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
            acVar.setText(rf6.M0(2131748337, null));
            pm.i3(new yi6(this, b), 1000L);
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
            a0 = rf6.a0(null, null, 2131748340, rf6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = rf6.a0(null, null, 2131748340, sb.toString());
        }
        String a02 = rf6.a0(null, null, 2131748339, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new nq4(ave.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        pm.i3(this.b0, 1000L);
    }

    @Override // iqa
    public final void updateColors() {
        this.b.setTextColor(ave.v0(null, ave.A6, false));
        int i = ave.x6;
        this.c.setTextColor(ave.v0(null, i, false));
        int i2 = ave.k6;
        this.d.setTextColor(ave.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(ave.v0(null, i2, false));
        this.n.setTextColor(ave.v0(null, i2, false));
        this.r.setTextColor(ave.v0(null, i, false));
        this.s.setTextColor(ave.v0(null, ave.k7, false));
        this.a.invalidate();
    }
}
