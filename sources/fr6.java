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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fr6 extends r4b {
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
    public final er6 U;
    public boolean V;
    public final zq6 W;
    public final dr6 a;
    public final zq6 a0;
    public final TextView b;
    public final zq6 b0;
    public final h7b c;
    public boolean c0;
    public final TextView d;
    public final /* synthetic */ ut6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final vt6 w;
    public final ei9 x;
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
    public fr6(ut6 ut6Var, Context context, boolean z) {
        super(context);
        int i;
        this.d0 = ut6Var;
        this.W = new zq6(this, (byte) 4);
        this.a0 = new zq6(this, (byte) 6);
        this.b0 = new zq6(this, (byte) 7);
        this.T = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ei9 ei9Var = new ei9(context);
        this.x = ei9Var;
        if (!z || ut6Var.J == 3) {
            ei9Var.f(R.raw.email_check_inbox, v18.E1, v18.E1, null);
        } else {
            ei9Var.f(R.raw.email_setup_heart, v18.E1, v18.E1, null);
        }
        final byte b2 = 0;
        ei9Var.setAutoRepeat(false);
        frameLayout.addView(ei9Var, zdf.e(v18.E1, v18.E1, 1));
        if (!cm.P1()) {
            Point point = cm.q;
            if (point.x <= point.y || cm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, zdf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                xv2.t(textView, 1, 18.0f);
                textView.setText(on6.M0(ut6Var.J != 3 ? 2131752102 : z ? 2131743141 : 2131752104, null));
                textView.setGravity(17);
                textView.setLineSpacing(cm.M(2.0f), 1.0f);
                addView(textView, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                h7b h7bVar = new h7b(null, context, false);
                this.c = h7bVar;
                h7bVar.setTextSize(1, 14.0f);
                h7bVar.setGravity(17);
                h7bVar.setLineSpacing(cm.M(2.0f), 1.0f);
                addView(h7bVar, zdf.t(-2, -2, 1, 24, 8, 24, 0));
                dr6 dr6Var = new dr6((byte) 0, context, this);
                this.a = dr6Var;
                addView(dr6Var, zdf.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                textView2.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, cm.M(9.0f), cm.M(18.0f), cm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new b23(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) on6.M0(2131744919, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: cr6
                    public final /* synthetic */ fr6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        fr6 fr6Var = this.b;
                        switch (b4) {
                            case 0:
                                v18.e().a(new td0(fr6Var, (byte) 1), v18.h5);
                                Context context2 = fr6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g31.h;
                                mif.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                di4 a = baf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new p34(fr6Var, a, (byte) 25));
                                break;
                            case 1:
                                fr6Var.o();
                                break;
                            default:
                                TextView textView3 = fr6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    fr6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = fr6Var.P;
                                    tL_auth_resendCode.phone_code_hash = fr6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", fr6Var.M);
                                    bundle.putString("ephone", fr6Var.N);
                                    bundle.putString("phoneFormated", fr6Var.P);
                                    i2 = ((e) fr6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new sh5(fr6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                cm.W3(frameLayout2, ut6Var.J == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(on6.M0(2131748419, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new k36(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(cm.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: cr6
                    public final /* synthetic */ fr6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        fr6 fr6Var = this.b;
                        switch (b4) {
                            case 0:
                                v18.e().a(new td0(fr6Var, (byte) 1), v18.h5);
                                Context context2 = fr6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g31.h;
                                mif.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                di4 a = baf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new p34(fr6Var, a, (byte) 25));
                                break;
                            case 1:
                                fr6Var.o();
                                break;
                            default:
                                TextView textView3 = fr6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    fr6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = fr6Var.P;
                                    tL_auth_resendCode.phone_code_hash = fr6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", fr6Var.M);
                                    bundle.putString("ephone", fr6Var.N);
                                    bundle.putString("phoneFormated", fr6Var.P);
                                    i2 = ((e) fr6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new sh5(fr6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                acVar2.setPadding(0, cm.M(16.0f), 0, cm.M(16.0f));
                acVar2.setVisibility(8);
                frameLayout2.addView(acVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(cm.M(2.0f), 1.0f);
                textView3.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(on6.M0(2131745724, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: cr6
                    public final /* synthetic */ fr6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        fr6 fr6Var = this.b;
                        switch (b4) {
                            case 0:
                                v18.e().a(new td0(fr6Var, (byte) 1), v18.h5);
                                Context context2 = fr6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g31.h;
                                mif.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                di4 a = baf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new p34(fr6Var, a, (byte) 25));
                                break;
                            case 1:
                                fr6Var.o();
                                break;
                            default:
                                TextView textView32 = fr6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    fr6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = fr6Var.P;
                                    tL_auth_resendCode.phone_code_hash = fr6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", fr6Var.M);
                                    bundle.putString("ephone", fr6Var.N);
                                    bundle.putString("phoneFormated", fr6Var.P);
                                    i2 = ((e) fr6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new sh5(fr6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                cm.W3(textView3, false, 1.0f, true, false);
                vt6 vt6Var = new vt6(context);
                this.w = vt6Var;
                e29.w(vt6Var);
                er6 er6Var = new er6(context, b2);
                this.U = er6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                i83 i83Var = ry3.e;
                loadAnimation.setInterpolator(i83Var);
                er6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(i83Var);
                er6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, zdf.e(-2, -2, 17));
                er6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(on6.M0(2131742280, "WrongCode"));
                textView4.setLineSpacing(cm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                er6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(er6Var, zdf.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, zdf.e(-1, -2, 48));
                    frameLayout4.addView(vt6Var, zdf.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(er6Var, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, zdf.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, zdf.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        xv2.t(textView5, 1, 18.0f);
        textView5.setText(on6.M0(ut6Var.J != 3 ? 2131752102 : z ? 2131743141 : 2131752104, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView5, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        h7b h7bVar2 = new h7b(null, context, false);
        this.c = h7bVar2;
        h7bVar2.setTextSize(1, 14.0f);
        h7bVar2.setGravity(17);
        h7bVar2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(h7bVar2, zdf.t(-2, -2, 1, 24, 8, 24, 0));
        dr6 dr6Var2 = new dr6((byte) 0, context, this);
        this.a = dr6Var2;
        addView(dr6Var2, zdf.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(cm.M(2.0f), 1.0f);
        textView22.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, cm.M(9.0f), cm.M(18.0f), cm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new b23(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) on6.M0(2131744919, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: cr6
            public final /* synthetic */ fr6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                fr6 fr6Var = this.b;
                switch (b4) {
                    case 0:
                        v18.e().a(new td0(fr6Var, (byte) 1), v18.h5);
                        Context context2 = fr6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g31.h;
                        mif.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        di4 a = baf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new p34(fr6Var, a, (byte) 25));
                        break;
                    case 1:
                        fr6Var.o();
                        break;
                    default:
                        TextView textView32 = fr6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            fr6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = fr6Var.P;
                            tL_auth_resendCode.phone_code_hash = fr6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", fr6Var.M);
                            bundle.putString("ephone", fr6Var.N);
                            bundle.putString("phoneFormated", fr6Var.P);
                            i2 = ((e) fr6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new sh5(fr6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        cm.W3(frameLayout22, ut6Var.J == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(on6.M0(2131748419, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new k36(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(cm.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: cr6
            public final /* synthetic */ fr6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                fr6 fr6Var = this.b;
                switch (b4) {
                    case 0:
                        v18.e().a(new td0(fr6Var, (byte) 1), v18.h5);
                        Context context2 = fr6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g31.h;
                        mif.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        di4 a = baf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new p34(fr6Var, a, (byte) 25));
                        break;
                    case 1:
                        fr6Var.o();
                        break;
                    default:
                        TextView textView32 = fr6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            fr6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = fr6Var.P;
                            tL_auth_resendCode.phone_code_hash = fr6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", fr6Var.M);
                            bundle.putString("ephone", fr6Var.N);
                            bundle.putString("phoneFormated", fr6Var.P);
                            i2 = ((e) fr6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new sh5(fr6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        acVar22.setPadding(0, cm.M(16.0f), 0, cm.M(16.0f));
        acVar22.setVisibility(8);
        frameLayout22.addView(acVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(cm.M(2.0f), 1.0f);
        textView32.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(on6.M0(2131745724, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: cr6
            public final /* synthetic */ fr6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                fr6 fr6Var = this.b;
                switch (b4) {
                    case 0:
                        v18.e().a(new td0(fr6Var, (byte) 1), v18.h5);
                        Context context2 = fr6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g31.h;
                        mif.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        di4 a = baf.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new p34(fr6Var, a, (byte) 25));
                        break;
                    case 1:
                        fr6Var.o();
                        break;
                    default:
                        TextView textView322 = fr6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            fr6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = fr6Var.P;
                            tL_auth_resendCode.phone_code_hash = fr6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", fr6Var.M);
                            bundle.putString("ephone", fr6Var.N);
                            bundle.putString("phoneFormated", fr6Var.P);
                            i2 = ((e) fr6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new sh5(fr6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        cm.W3(textView32, false, 1.0f, true, false);
        vt6 vt6Var2 = new vt6(context);
        this.w = vt6Var2;
        e29.w(vt6Var2);
        er6 er6Var2 = new er6(context, b2);
        this.U = er6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        i83 i83Var2 = ry3.e;
        loadAnimation3.setInterpolator(i83Var2);
        er6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(i83Var2);
        er6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, zdf.e(-2, -2, 17));
        er6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(on6.M0(2131742280, "WrongCode"));
        textView42.setLineSpacing(cm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        er6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, zdf.l(1.0f, -1, 0));
    }

    @Override // r4b
    public final void g() {
        if (this.L != 0) {
            cm.r(this.b0);
        }
    }

    @Override // r4b
    public String getHeaderName() {
        return on6.M0(2131743141, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r4b
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.I) {
            return;
        }
        cm.r(this.a0);
        dr6 dr6Var = this.a;
        byte b = 1;
        dr6Var.e = true;
        co2[] co2VarArr = dr6Var.f;
        byte b2 = 0;
        if (co2VarArr != null) {
            for (co2 co2Var : co2VarArr) {
                co2Var.C(0.0f);
            }
        }
        String code = dr6Var.getCode();
        int length = code.length();
        ut6 ut6Var = this.d0;
        if (length == 0 && this.J == null) {
            if (ut6Var.getParentActivity() == null) {
                return;
            }
            try {
                dr6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (co2 co2Var2 : dr6Var.f) {
                co2Var2.B(1.0f);
            }
            dr6Var.f[0].requestFocus();
            cm.D3(10.0f, dr6Var, new zq6(this, b));
            return;
        }
        this.I = true;
        ut6Var.J1(0, true);
        if (ut6Var.J == 3) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode.code = code;
            verifyemail.verification = tL_emailVerificationCode;
            tL_auth_signIn = verifyemail;
        } else if (this.R) {
            TL_account.verifyEmail verifyemail2 = new TL_account.verifyEmail();
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup.phone_number = this.P;
            tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.Q;
            verifyemail2.purpose = tL_emailVerifyPurposeLoginSetup;
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode2.code = code;
            verifyemail2.verification = tL_emailVerificationCode2;
            tL_auth_signIn = verifyemail2;
        } else {
            TLRPC.TL_auth_signIn tL_auth_signIn2 = new TLRPC.TL_auth_signIn();
            tL_auth_signIn2.phone_number = this.P;
            tL_auth_signIn2.phone_code_hash = this.Q;
            if (this.J != null) {
                TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                tL_emailVerificationGoogle.token = this.J.b;
                tL_auth_signIn2.email_verification = tL_emailVerificationGoogle;
            } else {
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode3.code = code;
                tL_auth_signIn2.email_verification = tL_emailVerificationCode3;
            }
            tL_auth_signIn2.flags |= 2;
            tL_auth_signIn = tL_auth_signIn2;
        }
        dr6Var.e = true;
        co2[] co2VarArr2 = dr6Var.f;
        if (co2VarArr2 != null) {
            for (co2 co2Var3 : co2VarArr2) {
                co2Var3.C(0.0f);
            }
        }
        i = ((e) ut6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new wq6(this, code, b2), 10);
    }

    @Override // r4b
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            cm.g3(new zq6(this, (byte) 8), ut6.F0);
        }
    }

    @Override // r4b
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

    @Override // r4b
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

    @Override // r4b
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
            ut6 ut6Var = this.d0;
            byte b = ut6Var.J;
            int i = 8;
            FrameLayout frameLayout = this.h;
            h7b h7bVar = this.c;
            if (b == 3) {
                h7bVar.setText(on6.a0(null, null, 2131752101, this.O));
                cm.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                h7bVar.setText(on6.a0(null, null, 2131743140, this.O));
                cm.W3(frameLayout, false, 1.0f, true, false);
            } else {
                cm.W3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.L == 0 ? 0 : 8);
                this.r.setVisibility(this.L != 0 ? 0 : 8);
                if (this.L != 0) {
                    q();
                }
            }
            int i2 = this.S;
            dr6 dr6Var = this.a;
            dr6Var.b(i2, 1);
            for (co2 co2Var : dr6Var.f) {
                co2Var.setShowSoftInputOnFocusCompat(cm.D1());
                co2Var.addTextChangedListener(new d7(this, (byte) 29));
                co2Var.setOnFocusChangeListener(new qu0(this, (byte) 6));
            }
            dr6Var.setText("");
            if (!this.R && ut6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    a5c a5cVar = new a5c();
                    a5cVar.a |= 256;
                    a5cVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    a5cVar.c = i3;
                    spannableStringBuilder.setSpan(new b5c(a5cVar, 0), indexOf, i3, 0);
                }
                h7bVar.setText(cm.n0(on6.M0(2131752103, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            ut6Var.V1(dr6Var.f[0]);
            dr6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                cm.g3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                cm.g3(this.b0, 1000L);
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
            dr6 dr6Var = this.a;
            if (i >= dr6Var.f.length) {
                dr6Var.postDelayed(new xb6(this, runnable, (byte) 24), (r2.length * 75) + 400);
                return;
            } else {
                dr6Var.postDelayed(new k43((Object) this, i, (byte) 21), i * 75);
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
        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
        tL_auth_resetLoginEmail.phone_number = this.P;
        tL_auth_resetLoginEmail.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new xq6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        cm.U3(this.f, z);
        cm.U3(this.h, (z || this.d0.J == 3 || this.T) ? false : true);
        vt6 vt6Var = this.w;
        if (vt6Var.getVisibility() != 8) {
            vt6Var.setLayoutParams(zdf.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            vt6Var.requestLayout();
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
            acVar.setText(on6.M0(2131748413, null));
            cm.g3(new zq6(this, b), 1000L);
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
            a0 = on6.a0(null, null, 2131748416, on6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = on6.a0(null, null, 2131748416, sb.toString());
        }
        String a02 = on6.a0(null, null, 2131748415, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new bw4(j6c.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        cm.g3(this.b0, 1000L);
    }

    @Override // r4b
    public final void updateColors() {
        this.b.setTextColor(j6c.v0(null, j6c.A6, false));
        int i = j6c.x6;
        this.c.setTextColor(j6c.v0(null, i, false));
        int i2 = j6c.k6;
        this.d.setTextColor(j6c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(j6c.v0(null, i2, false));
        this.n.setTextColor(j6c.v0(null, i2, false));
        this.r.setTextColor(j6c.v0(null, i, false));
        this.s.setTextColor(j6c.v0(null, j6c.k7, false));
        this.a.invalidate();
    }
}
