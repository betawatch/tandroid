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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ki6 extends csa {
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
    public final ji6 R;
    public boolean S;
    public final ei6 T;
    public final ei6 U;
    public final ei6 V;
    public boolean W;
    public final ii6 a;
    public final /* synthetic */ xk6 a0;
    public final TextView b;
    public final sua c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final wb n;
    public final wb r;
    public final TextView s;
    public final yk6 w;
    public final w69 x;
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
    public ki6(xk6 xk6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = xk6Var;
        this.T = new ei6(this, (byte) 4);
        this.U = new ei6(this, (byte) 6);
        this.V = new ei6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        w69 w69Var = new w69(context);
        this.x = w69Var;
        if (!z || xk6Var.G == 3) {
            w69Var.f(R.raw.email_check_inbox, or7.E1, or7.E1, null);
        } else {
            w69Var.f(R.raw.email_setup_heart, or7.E1, or7.E1, null);
        }
        final byte b2 = 0;
        w69Var.setAutoRepeat(false);
        frameLayout.addView(w69Var, vxe.e(or7.E1, or7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, vxe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                et2.s(textView, 1, 18.0f);
                textView.setText(ue6.M0(xk6Var.G != 3 ? 2131752100 : z ? 2131743264 : 2131752102, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                sua suaVar = new sua(null, context, false);
                this.c = suaVar;
                suaVar.setTextSize(1, 14.0f);
                suaVar.setGravity(17);
                suaVar.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(suaVar, vxe.t(-2, -2, 1, 24, 8, 24, 0));
                ii6 ii6Var = new ii6((byte) 0, context, this);
                this.a = ii6Var;
                addView(ii6Var, vxe.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, gl.M(9.0f), gl.M(18.0f), gl.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new jz2(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ue6.M0(2131745039, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: hi6
                    public final /* synthetic */ ki6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        ki6 ki6Var = this.b;
                        switch (b4) {
                            case 0:
                                or7.e().a(new jc0(ki6Var, (byte) 1), or7.f5);
                                Context context2 = ki6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = r11.h;
                                x1f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                nc4 a = tte.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new c54(ki6Var, a, (byte) 22));
                                break;
                            case 1:
                                ki6Var.o();
                                break;
                            default:
                                TextView textView3 = ki6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ki6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ki6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ki6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ki6Var.J);
                                    bundle.putString("ephone", ki6Var.K);
                                    bundle.putString("phoneFormated", ki6Var.M);
                                    i2 = ((e) ki6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new k95(ki6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                gl.U3(frameLayout2, xk6Var.G == 3 && !z, 1.0f, true, false);
                wb wbVar = new wb(context, (byte) 24);
                this.n = wbVar;
                wbVar.setText(ue6.M0(2131748483, null));
                wbVar.setGravity(17);
                wbVar.setTextSize(1, 14.0f);
                wbVar.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                wbVar.setMaxLines(2);
                wbVar.setOnClickListener(new wy5(this, context, (byte) 7));
                frameLayout2.addView(wbVar);
                wb wbVar2 = new wb(context, (byte) 25);
                this.r = wbVar2;
                wbVar2.setGravity(17);
                wbVar2.setTextSize(1, 14.0f);
                wbVar2.setLineSpacing(gl.M(2.0f), 1.0f);
                wbVar2.setMaxLines(3);
                wbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: hi6
                    public final /* synthetic */ ki6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        ki6 ki6Var = this.b;
                        switch (b4) {
                            case 0:
                                or7.e().a(new jc0(ki6Var, (byte) 1), or7.f5);
                                Context context2 = ki6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = r11.h;
                                x1f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                nc4 a = tte.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new c54(ki6Var, a, (byte) 22));
                                break;
                            case 1:
                                ki6Var.o();
                                break;
                            default:
                                TextView textView3 = ki6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ki6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ki6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ki6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ki6Var.J);
                                    bundle.putString("ephone", ki6Var.K);
                                    bundle.putString("phoneFormated", ki6Var.M);
                                    i2 = ((e) ki6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new k95(ki6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wbVar2.setPadding(0, gl.M(16.0f), 0, gl.M(16.0f));
                wbVar2.setVisibility(8);
                frameLayout2.addView(wbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(gl.M(2.0f), 1.0f);
                textView3.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(ue6.M0(2131745838, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: hi6
                    public final /* synthetic */ ki6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        ki6 ki6Var = this.b;
                        switch (b4) {
                            case 0:
                                or7.e().a(new jc0(ki6Var, (byte) 1), or7.f5);
                                Context context2 = ki6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = r11.h;
                                x1f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                nc4 a = tte.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new c54(ki6Var, a, (byte) 22));
                                break;
                            case 1:
                                ki6Var.o();
                                break;
                            default:
                                TextView textView32 = ki6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    ki6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ki6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ki6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ki6Var.J);
                                    bundle.putString("ephone", ki6Var.K);
                                    bundle.putString("phoneFormated", ki6Var.M);
                                    i2 = ((e) ki6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new k95(ki6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                gl.U3(textView3, false, 1.0f, true, false);
                yk6 yk6Var = new yk6(context);
                this.w = yk6Var;
                is9.b(yk6Var);
                ji6 ji6Var = new ji6(context, b2);
                this.R = ji6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                q53 q53Var = lu3.e;
                loadAnimation.setInterpolator(q53Var);
                ji6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(q53Var);
                ji6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, vxe.e(-2, -2, 17));
                ji6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(ue6.M0(2131742409, "WrongCode"));
                textView4.setLineSpacing(gl.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                ji6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(ji6Var, vxe.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, vxe.e(-1, -2, 48));
                    frameLayout4.addView(yk6Var, vxe.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, vxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(ji6Var, vxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, vxe.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, vxe.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        et2.s(textView5, 1, 18.0f);
        textView5.setText(ue6.M0(xk6Var.G != 3 ? 2131752100 : z ? 2131743264 : 2131752102, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView5, vxe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        sua suaVar2 = new sua(null, context, false);
        this.c = suaVar2;
        suaVar2.setTextSize(1, 14.0f);
        suaVar2.setGravity(17);
        suaVar2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(suaVar2, vxe.t(-2, -2, 1, 24, 8, 24, 0));
        ii6 ii6Var2 = new ii6((byte) 0, context, this);
        this.a = ii6Var2;
        addView(ii6Var2, vxe.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        textView22.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, gl.M(9.0f), gl.M(18.0f), gl.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new jz2(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ue6.M0(2131745039, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: hi6
            public final /* synthetic */ ki6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                ki6 ki6Var = this.b;
                switch (b4) {
                    case 0:
                        or7.e().a(new jc0(ki6Var, (byte) 1), or7.f5);
                        Context context2 = ki6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = r11.h;
                        x1f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        nc4 a = tte.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new c54(ki6Var, a, (byte) 22));
                        break;
                    case 1:
                        ki6Var.o();
                        break;
                    default:
                        TextView textView32 = ki6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ki6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ki6Var.M;
                            tL_auth_resendCode.phone_code_hash = ki6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ki6Var.J);
                            bundle.putString("ephone", ki6Var.K);
                            bundle.putString("phoneFormated", ki6Var.M);
                            i2 = ((e) ki6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new k95(ki6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        gl.U3(frameLayout22, xk6Var.G == 3 && !z, 1.0f, true, false);
        wb wbVar3 = new wb(context, (byte) 24);
        this.n = wbVar3;
        wbVar3.setText(ue6.M0(2131748483, null));
        wbVar3.setGravity(17);
        wbVar3.setTextSize(1, 14.0f);
        wbVar3.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        wbVar3.setMaxLines(2);
        wbVar3.setOnClickListener(new wy5(this, context, (byte) 7));
        frameLayout22.addView(wbVar3);
        wb wbVar22 = new wb(context, (byte) 25);
        this.r = wbVar22;
        wbVar22.setGravity(17);
        wbVar22.setTextSize(1, 14.0f);
        wbVar22.setLineSpacing(gl.M(2.0f), 1.0f);
        wbVar22.setMaxLines(3);
        wbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: hi6
            public final /* synthetic */ ki6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                ki6 ki6Var = this.b;
                switch (b4) {
                    case 0:
                        or7.e().a(new jc0(ki6Var, (byte) 1), or7.f5);
                        Context context2 = ki6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = r11.h;
                        x1f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        nc4 a = tte.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new c54(ki6Var, a, (byte) 22));
                        break;
                    case 1:
                        ki6Var.o();
                        break;
                    default:
                        TextView textView32 = ki6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ki6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ki6Var.M;
                            tL_auth_resendCode.phone_code_hash = ki6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ki6Var.J);
                            bundle.putString("ephone", ki6Var.K);
                            bundle.putString("phoneFormated", ki6Var.M);
                            i2 = ((e) ki6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new k95(ki6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        wbVar22.setPadding(0, gl.M(16.0f), 0, gl.M(16.0f));
        wbVar22.setVisibility(8);
        frameLayout22.addView(wbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(gl.M(2.0f), 1.0f);
        textView32.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(ue6.M0(2131745838, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: hi6
            public final /* synthetic */ ki6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                ki6 ki6Var = this.b;
                switch (b4) {
                    case 0:
                        or7.e().a(new jc0(ki6Var, (byte) 1), or7.f5);
                        Context context2 = ki6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = r11.h;
                        x1f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        nc4 a = tte.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new c54(ki6Var, a, (byte) 22));
                        break;
                    case 1:
                        ki6Var.o();
                        break;
                    default:
                        TextView textView322 = ki6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            ki6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ki6Var.M;
                            tL_auth_resendCode.phone_code_hash = ki6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ki6Var.J);
                            bundle.putString("ephone", ki6Var.K);
                            bundle.putString("phoneFormated", ki6Var.M);
                            i2 = ((e) ki6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new k95(ki6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        gl.U3(textView32, false, 1.0f, true, false);
        yk6 yk6Var2 = new yk6(context);
        this.w = yk6Var2;
        is9.b(yk6Var2);
        ji6 ji6Var2 = new ji6(context, b2);
        this.R = ji6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        q53 q53Var2 = lu3.e;
        loadAnimation3.setInterpolator(q53Var2);
        ji6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(q53Var2);
        ji6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, vxe.e(-2, -2, 17));
        ji6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(ue6.M0(2131742409, "WrongCode"));
        textView42.setLineSpacing(gl.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        ji6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, vxe.l(1.0f, -1, 0));
    }

    @Override // csa
    public final void g() {
        if (this.I != 0) {
            gl.r(this.V);
        }
    }

    @Override // csa
    public String getHeaderName() {
        return ue6.M0(2131743264, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // csa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        gl.r(this.U);
        ii6 ii6Var = this.a;
        byte b = 1;
        ii6Var.e = true;
        rl2[] rl2VarArr = ii6Var.f;
        byte b2 = 0;
        if (rl2VarArr != null) {
            for (rl2 rl2Var : rl2VarArr) {
                rl2Var.B(0.0f);
            }
        }
        String code = ii6Var.getCode();
        int length = code.length();
        xk6 xk6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (xk6Var.getParentActivity() == null) {
                return;
            }
            try {
                ii6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (rl2 rl2Var2 : ii6Var.f) {
                rl2Var2.A(1.0f);
            }
            ii6Var.f[0].requestFocus();
            gl.B3(10.0f, ii6Var, new ei6(this, b));
            return;
        }
        this.F = true;
        xk6Var.B1(0, true);
        if (xk6Var.G == 3) {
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
        ii6Var.e = true;
        rl2[] rl2VarArr2 = ii6Var.f;
        if (rl2VarArr2 != null) {
            for (rl2 rl2Var3 : rl2VarArr2) {
                rl2Var3.B(0.0f);
            }
        }
        i = ((e) xk6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new bi6(this, code, b2), 10);
    }

    @Override // csa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            gl.e3(new ei6(this, (byte) 8), xk6.A0);
        }
    }

    @Override // csa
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

    @Override // csa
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

    @Override // csa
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
            xk6 xk6Var = this.a0;
            byte b = xk6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            sua suaVar = this.c;
            if (b == 3) {
                suaVar.setText(ue6.a0(null, null, 2131752099, this.L));
                gl.U3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                suaVar.setText(ue6.a0(null, null, 2131743263, this.L));
                gl.U3(frameLayout, false, 1.0f, true, false);
            } else {
                gl.U3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            ii6 ii6Var = this.a;
            ii6Var.b(i2, 1);
            for (rl2 rl2Var : ii6Var.f) {
                rl2Var.setShowSoftInputOnFocusCompat(gl.B1());
                rl2Var.addTextChangedListener(new b7(this, (byte) 27));
                rl2Var.setOnFocusChangeListener(new ft0(this, (byte) 6));
            }
            ii6Var.setText("");
            if (!this.O && xk6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    wrb wrbVar = new wrb();
                    wrbVar.a |= 256;
                    wrbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    wrbVar.c = i3;
                    spannableStringBuilder.setSpan(new xrb(wrbVar, 0), indexOf, i3, 0);
                }
                suaVar.setText(gl.n0(ue6.M0(2131752101, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            xk6Var.M1(ii6Var.f[0]);
            ii6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                gl.e3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                gl.e3(this.V, 1000L);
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
            ii6 ii6Var = this.a;
            if (i >= ii6Var.f.length) {
                ii6Var.postDelayed(new c96(this, runnable, (byte) 12), (r2.length * 75) + 400);
                return;
            } else {
                ii6Var.postDelayed(new lm3((Object) this, i, (byte) 19), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ci6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        gl.S3(this.f, z);
        gl.S3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        yk6 yk6Var = this.w;
        if (yk6Var.getVisibility() != 8) {
            yk6Var.setLayoutParams(vxe.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            yk6Var.requestLayout();
        }
    }

    public final void q() {
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        byte b = 0;
        wb wbVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            wbVar.setVisibility(0);
            wbVar.setText(ue6.M0(2131748477, null));
            gl.e3(new ei6(this, b), 1000L);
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
            a0 = ue6.a0(null, null, 2131748480, ue6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = ue6.a0(null, null, 2131748480, sb.toString());
        }
        String a02 = ue6.a0(null, null, 2131748479, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new gq4(etb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        wbVar.setText(valueOf);
        gl.e3(this.V, 1000L);
    }

    @Override // csa
    public final void updateColors() {
        this.b.setTextColor(etb.w0(null, etb.G6, false));
        int i = etb.D6;
        this.c.setTextColor(etb.w0(null, i, false));
        int i2 = etb.q6;
        this.d.setTextColor(etb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(etb.w0(null, i2, false));
        this.n.setTextColor(etb.w0(null, i2, false));
        this.r.setTextColor(etb.w0(null, i, false));
        this.s.setTextColor(etb.w0(null, etb.q7, false));
        this.a.invalidate();
    }
}
