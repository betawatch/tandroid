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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ig6 extends ppa {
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
    public final hg6 R;
    public boolean S;
    public final cg6 T;
    public final cg6 U;
    public final cg6 V;
    public boolean W;
    public final gg6 a;
    public final /* synthetic */ vi6 a0;
    public final TextView b;
    public final fsa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final wb n;
    public final wb r;
    public final TextView s;
    public final wi6 w;
    public final m49 x;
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
    public ig6(vi6 vi6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = vi6Var;
        this.T = new cg6(this, (byte) 4);
        this.U = new cg6(this, (byte) 6);
        this.V = new cg6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        m49 m49Var = new m49(context);
        this.x = m49Var;
        if (!z || vi6Var.G == 3) {
            m49Var.f(R.raw.email_check_inbox, ep7.E1, ep7.E1, null);
        } else {
            m49Var.f(R.raw.email_setup_heart, ep7.E1, ep7.E1, null);
        }
        final byte b2 = 0;
        m49Var.setAutoRepeat(false);
        frameLayout.addView(m49Var, que.e(ep7.E1, ep7.E1, 1));
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, que.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                ks2.t(textView, 1, 18.0f);
                textView.setText(sc6.M0(vi6Var.G != 3 ? 2131752100 : z ? 2131743266 : 2131752102, null));
                textView.setGravity(17);
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                fsa fsaVar = new fsa(null, context, false);
                this.c = fsaVar;
                fsaVar.setTextSize(1, 14.0f);
                fsaVar.setGravity(17);
                fsaVar.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(fsaVar, que.t(-2, -2, 1, 24, 8, 24, 0));
                gg6 gg6Var = new gg6((byte) 0, context, this);
                this.a = gg6Var;
                addView(gg6Var, que.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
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
                spannableStringBuilder.setSpan(new oy2(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) sc6.M0(2131745041, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
                    public final /* synthetic */ ig6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        ig6 ig6Var = this.b;
                        switch (b4) {
                            case 0:
                                ep7.e().a(new zb0(ig6Var, (byte) 1), ep7.f5);
                                Context context2 = ig6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g11.h;
                                vye.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                mb4 a = pqe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new d44(ig6Var, a, (byte) 22));
                                break;
                            case 1:
                                ig6Var.o();
                                break;
                            default:
                                TextView textView3 = ig6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ig6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ig6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ig6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ig6Var.J);
                                    bundle.putString("ephone", ig6Var.K);
                                    bundle.putString("phoneFormated", ig6Var.M);
                                    i2 = ((e) ig6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new j75(ig6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                gl.U3(frameLayout2, vi6Var.G == 3 && !z, 1.0f, true, false);
                wb wbVar = new wb(context, (byte) 24);
                this.n = wbVar;
                wbVar.setText(sc6.M0(2131748483, null));
                wbVar.setGravity(17);
                wbVar.setTextSize(1, 14.0f);
                wbVar.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                wbVar.setMaxLines(2);
                wbVar.setOnClickListener(new vw5(this, context, (byte) 7));
                frameLayout2.addView(wbVar);
                wb wbVar2 = new wb(context, (byte) 25);
                this.r = wbVar2;
                wbVar2.setGravity(17);
                wbVar2.setTextSize(1, 14.0f);
                wbVar2.setLineSpacing(gl.M(2.0f), 1.0f);
                wbVar2.setMaxLines(3);
                wbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
                    public final /* synthetic */ ig6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        ig6 ig6Var = this.b;
                        switch (b4) {
                            case 0:
                                ep7.e().a(new zb0(ig6Var, (byte) 1), ep7.f5);
                                Context context2 = ig6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g11.h;
                                vye.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                mb4 a = pqe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new d44(ig6Var, a, (byte) 22));
                                break;
                            case 1:
                                ig6Var.o();
                                break;
                            default:
                                TextView textView3 = ig6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    ig6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ig6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ig6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ig6Var.J);
                                    bundle.putString("ephone", ig6Var.K);
                                    bundle.putString("phoneFormated", ig6Var.M);
                                    i2 = ((e) ig6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new j75(ig6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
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
                textView3.setText(sc6.M0(2131745840, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
                    public final /* synthetic */ ig6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        ig6 ig6Var = this.b;
                        switch (b4) {
                            case 0:
                                ep7.e().a(new zb0(ig6Var, (byte) 1), ep7.f5);
                                Context context2 = ig6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = g11.h;
                                vye.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                mb4 a = pqe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new d44(ig6Var, a, (byte) 22));
                                break;
                            case 1:
                                ig6Var.o();
                                break;
                            default:
                                TextView textView32 = ig6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    ig6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = ig6Var.M;
                                    tL_auth_resendCode.phone_code_hash = ig6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", ig6Var.J);
                                    bundle.putString("ephone", ig6Var.K);
                                    bundle.putString("phoneFormated", ig6Var.M);
                                    i2 = ((e) ig6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new j75(ig6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                gl.U3(textView3, false, 1.0f, true, false);
                wi6 wi6Var = new wi6(context);
                this.w = wi6Var;
                uq9.c(wi6Var);
                hg6 hg6Var = new hg6(context, b2);
                this.R = hg6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                t43 t43Var = nt3.e;
                loadAnimation.setInterpolator(t43Var);
                hg6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(t43Var);
                hg6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, que.e(-2, -2, 17));
                hg6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(sc6.M0(2131742484, "WrongCode"));
                textView4.setLineSpacing(gl.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                hg6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(hg6Var, que.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, que.e(-1, -2, 48));
                    frameLayout4.addView(wi6Var, que.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(hg6Var, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, que.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, que.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        ks2.t(textView5, 1, 18.0f);
        textView5.setText(sc6.M0(vi6Var.G != 3 ? 2131752100 : z ? 2131743266 : 2131752102, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView5, que.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        fsa fsaVar2 = new fsa(null, context, false);
        this.c = fsaVar2;
        fsaVar2.setTextSize(1, 14.0f);
        fsaVar2.setGravity(17);
        fsaVar2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(fsaVar2, que.t(-2, -2, 1, 24, 8, 24, 0));
        gg6 gg6Var2 = new gg6((byte) 0, context, this);
        this.a = gg6Var2;
        addView(gg6Var2, que.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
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
        spannableStringBuilder2.setSpan(new oy2(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131745041, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
            public final /* synthetic */ ig6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                ig6 ig6Var = this.b;
                switch (b4) {
                    case 0:
                        ep7.e().a(new zb0(ig6Var, (byte) 1), ep7.f5);
                        Context context2 = ig6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g11.h;
                        vye.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        mb4 a = pqe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new d44(ig6Var, a, (byte) 22));
                        break;
                    case 1:
                        ig6Var.o();
                        break;
                    default:
                        TextView textView32 = ig6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ig6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ig6Var.M;
                            tL_auth_resendCode.phone_code_hash = ig6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ig6Var.J);
                            bundle.putString("ephone", ig6Var.K);
                            bundle.putString("phoneFormated", ig6Var.M);
                            i2 = ((e) ig6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new j75(ig6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        gl.U3(frameLayout22, vi6Var.G == 3 && !z, 1.0f, true, false);
        wb wbVar3 = new wb(context, (byte) 24);
        this.n = wbVar3;
        wbVar3.setText(sc6.M0(2131748483, null));
        wbVar3.setGravity(17);
        wbVar3.setTextSize(1, 14.0f);
        wbVar3.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        wbVar3.setMaxLines(2);
        wbVar3.setOnClickListener(new vw5(this, context, (byte) 7));
        frameLayout22.addView(wbVar3);
        wb wbVar22 = new wb(context, (byte) 25);
        this.r = wbVar22;
        wbVar22.setGravity(17);
        wbVar22.setTextSize(1, 14.0f);
        wbVar22.setLineSpacing(gl.M(2.0f), 1.0f);
        wbVar22.setMaxLines(3);
        wbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
            public final /* synthetic */ ig6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                ig6 ig6Var = this.b;
                switch (b4) {
                    case 0:
                        ep7.e().a(new zb0(ig6Var, (byte) 1), ep7.f5);
                        Context context2 = ig6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g11.h;
                        vye.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        mb4 a = pqe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new d44(ig6Var, a, (byte) 22));
                        break;
                    case 1:
                        ig6Var.o();
                        break;
                    default:
                        TextView textView32 = ig6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            ig6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ig6Var.M;
                            tL_auth_resendCode.phone_code_hash = ig6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ig6Var.J);
                            bundle.putString("ephone", ig6Var.K);
                            bundle.putString("phoneFormated", ig6Var.M);
                            i2 = ((e) ig6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new j75(ig6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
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
        textView32.setText(sc6.M0(2131745840, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
            public final /* synthetic */ ig6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                ig6 ig6Var = this.b;
                switch (b4) {
                    case 0:
                        ep7.e().a(new zb0(ig6Var, (byte) 1), ep7.f5);
                        Context context2 = ig6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = g11.h;
                        vye.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        mb4 a = pqe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new d44(ig6Var, a, (byte) 22));
                        break;
                    case 1:
                        ig6Var.o();
                        break;
                    default:
                        TextView textView322 = ig6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            ig6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = ig6Var.M;
                            tL_auth_resendCode.phone_code_hash = ig6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", ig6Var.J);
                            bundle.putString("ephone", ig6Var.K);
                            bundle.putString("phoneFormated", ig6Var.M);
                            i2 = ((e) ig6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new j75(ig6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        gl.U3(textView32, false, 1.0f, true, false);
        wi6 wi6Var2 = new wi6(context);
        this.w = wi6Var2;
        uq9.c(wi6Var2);
        hg6 hg6Var2 = new hg6(context, b2);
        this.R = hg6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        t43 t43Var2 = nt3.e;
        loadAnimation3.setInterpolator(t43Var2);
        hg6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(t43Var2);
        hg6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, que.e(-2, -2, 17));
        hg6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(sc6.M0(2131742484, "WrongCode"));
        textView42.setLineSpacing(gl.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        hg6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, que.l(1.0f, -1, 0));
    }

    @Override // ppa
    public final void g() {
        if (this.I != 0) {
            gl.r(this.V);
        }
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131743266, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ppa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        gl.r(this.U);
        gg6 gg6Var = this.a;
        byte b = 1;
        gg6Var.e = true;
        xk2[] xk2VarArr = gg6Var.f;
        byte b2 = 0;
        if (xk2VarArr != null) {
            for (xk2 xk2Var : xk2VarArr) {
                xk2Var.B(0.0f);
            }
        }
        String code = gg6Var.getCode();
        int length = code.length();
        vi6 vi6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (vi6Var.getParentActivity() == null) {
                return;
            }
            try {
                gg6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (xk2 xk2Var2 : gg6Var.f) {
                xk2Var2.A(1.0f);
            }
            gg6Var.f[0].requestFocus();
            gl.B3(10.0f, gg6Var, new cg6(this, b));
            return;
        }
        this.F = true;
        vi6Var.A1(0, true);
        if (vi6Var.G == 3) {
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
        gg6Var.e = true;
        xk2[] xk2VarArr2 = gg6Var.f;
        if (xk2VarArr2 != null) {
            for (xk2 xk2Var3 : xk2VarArr2) {
                xk2Var3.B(0.0f);
            }
        }
        i = ((e) vi6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new zf6(this, code, b2), 10);
    }

    @Override // ppa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            gl.e3(new cg6(this, (byte) 8), vi6.A0);
        }
    }

    @Override // ppa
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

    @Override // ppa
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

    @Override // ppa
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
            vi6 vi6Var = this.a0;
            byte b = vi6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            fsa fsaVar = this.c;
            if (b == 3) {
                fsaVar.setText(sc6.a0(null, null, 2131752099, this.L));
                gl.U3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                fsaVar.setText(sc6.a0(null, null, 2131743265, this.L));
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
            gg6 gg6Var = this.a;
            gg6Var.b(i2, 1);
            for (xk2 xk2Var : gg6Var.f) {
                xk2Var.setShowSoftInputOnFocusCompat(gl.B1());
                xk2Var.addTextChangedListener(new b7(this, (byte) 27));
                xk2Var.setOnFocusChangeListener(new ts0(this, (byte) 6));
            }
            gg6Var.setText("");
            if (!this.O && vi6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    hpb hpbVar = new hpb();
                    hpbVar.a |= 256;
                    hpbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    hpbVar.c = i3;
                    spannableStringBuilder.setSpan(new ipb(hpbVar, 0), indexOf, i3, 0);
                }
                fsaVar.setText(gl.n0(sc6.M0(2131752101, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            vi6Var.L1(gg6Var.f[0]);
            gg6Var.requestFocus();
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
            gg6 gg6Var = this.a;
            if (i >= gg6Var.f.length) {
                gg6Var.postDelayed(new c76(this, runnable, (byte) 12), (r2.length * 75) + 400);
                return;
            } else {
                gg6Var.postDelayed(new rl3((Object) this, i, (byte) 19), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ag6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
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
        wi6 wi6Var = this.w;
        if (wi6Var.getVisibility() != 8) {
            wi6Var.setLayoutParams(que.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            wi6Var.requestLayout();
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
            wbVar.setText(sc6.M0(2131748477, null));
            gl.e3(new cg6(this, b), 1000L);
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
            a0 = sc6.a0(null, null, 2131748480, sc6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = sc6.a0(null, null, 2131748480, sb.toString());
        }
        String a02 = sc6.a0(null, null, 2131748479, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new fp4(pqb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        wbVar.setText(valueOf);
        gl.e3(this.V, 1000L);
    }

    @Override // ppa
    public final void updateColors() {
        this.b.setTextColor(pqb.w0(null, pqb.G6, false));
        int i = pqb.D6;
        this.c.setTextColor(pqb.w0(null, i, false));
        int i2 = pqb.q6;
        this.d.setTextColor(pqb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(pqb.w0(null, i2, false));
        this.n.setTextColor(pqb.w0(null, i2, false));
        this.r.setTextColor(pqb.w0(null, i, false));
        this.s.setTextColor(pqb.w0(null, pqb.q7, false));
        this.a.invalidate();
    }
}
