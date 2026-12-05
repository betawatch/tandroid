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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qj6 extends hua {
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
    public final pj6 R;
    public boolean S;
    public final kj6 T;
    public final kj6 U;
    public final kj6 V;
    public boolean W;
    public final oj6 a;
    public final /* synthetic */ dm6 a0;
    public final TextView b;
    public final ywa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final xb n;
    public final xb r;
    public final TextView s;
    public final em6 w;
    public final x89 x;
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
    public qj6(dm6 dm6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = dm6Var;
        this.T = new kj6(this, (byte) 4);
        this.U = new kj6(this, (byte) 6);
        this.V = new kj6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        x89 x89Var = new x89(context);
        this.x = x89Var;
        if (!z || dm6Var.G == 3) {
            x89Var.f(R.raw.email_check_inbox, rt7.E1, rt7.E1, null);
        } else {
            x89Var.f(R.raw.email_setup_heart, rt7.E1, rt7.E1, null);
        }
        final byte b2 = 0;
        x89Var.setAutoRepeat(false);
        frameLayout.addView(x89Var, j0f.e(rt7.E1, rt7.E1, 1));
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, j0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                zt2.s(textView, 1, 18.0f);
                textView.setText(ag6.M0(dm6Var.G != 3 ? 2131752100 : z ? 2131743215 : 2131752102, null));
                textView.setGravity(17);
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                ywa ywaVar = new ywa(null, context, false);
                this.c = ywaVar;
                ywaVar.setTextSize(1, 14.0f);
                ywaVar.setGravity(17);
                ywaVar.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(ywaVar, j0f.t(-2, -2, 1, 24, 8, 24, 0));
                oj6 oj6Var = new oj6((byte) 0, context, this);
                this.a = oj6Var;
                addView(oj6Var, j0f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                textView2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, pl.M(9.0f), pl.M(18.0f), pl.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new c03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ag6.M0(2131744993, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: nj6
                    public final /* synthetic */ qj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        qj6 qj6Var = this.b;
                        switch (b4) {
                            case 0:
                                rt7.e().a(new xc0(qj6Var, (byte) 1), rt7.h5);
                                Context context2 = qj6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = e21.h;
                                n4f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                sd4 a = hwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new y54(qj6Var, a, (byte) 22));
                                break;
                            case 1:
                                qj6Var.o();
                                break;
                            default:
                                TextView textView3 = qj6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    qj6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = qj6Var.M;
                                    tL_auth_resendCode.phone_code_hash = qj6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", qj6Var.J);
                                    bundle.putString("ephone", qj6Var.K);
                                    bundle.putString("phoneFormated", qj6Var.M);
                                    i2 = ((e) qj6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new oa5(qj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                pl.V3(frameLayout2, dm6Var.G == 3 && !z, 1.0f, true, false);
                xb xbVar = new xb(context, (byte) 24);
                this.n = xbVar;
                xbVar.setText(ag6.M0(2131748480, null));
                xbVar.setGravity(17);
                xbVar.setTextSize(1, 14.0f);
                xbVar.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                xbVar.setMaxLines(2);
                xbVar.setOnClickListener(new cy5(this, context, (byte) 8));
                frameLayout2.addView(xbVar);
                xb xbVar2 = new xb(context, (byte) 25);
                this.r = xbVar2;
                xbVar2.setGravity(17);
                xbVar2.setTextSize(1, 14.0f);
                xbVar2.setLineSpacing(pl.M(2.0f), 1.0f);
                xbVar2.setMaxLines(3);
                xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: nj6
                    public final /* synthetic */ qj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        qj6 qj6Var = this.b;
                        switch (b4) {
                            case 0:
                                rt7.e().a(new xc0(qj6Var, (byte) 1), rt7.h5);
                                Context context2 = qj6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = e21.h;
                                n4f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                sd4 a = hwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new y54(qj6Var, a, (byte) 22));
                                break;
                            case 1:
                                qj6Var.o();
                                break;
                            default:
                                TextView textView3 = qj6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    qj6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = qj6Var.M;
                                    tL_auth_resendCode.phone_code_hash = qj6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", qj6Var.J);
                                    bundle.putString("ephone", qj6Var.K);
                                    bundle.putString("phoneFormated", qj6Var.M);
                                    i2 = ((e) qj6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new oa5(qj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xbVar2.setPadding(0, pl.M(16.0f), 0, pl.M(16.0f));
                xbVar2.setVisibility(8);
                frameLayout2.addView(xbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(pl.M(2.0f), 1.0f);
                textView3.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(ag6.M0(2131745792, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: nj6
                    public final /* synthetic */ qj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        qj6 qj6Var = this.b;
                        switch (b4) {
                            case 0:
                                rt7.e().a(new xc0(qj6Var, (byte) 1), rt7.h5);
                                Context context2 = qj6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = e21.h;
                                n4f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                sd4 a = hwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new y54(qj6Var, a, (byte) 22));
                                break;
                            case 1:
                                qj6Var.o();
                                break;
                            default:
                                TextView textView32 = qj6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    qj6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = qj6Var.M;
                                    tL_auth_resendCode.phone_code_hash = qj6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", qj6Var.J);
                                    bundle.putString("ephone", qj6Var.K);
                                    bundle.putString("phoneFormated", qj6Var.M);
                                    i2 = ((e) qj6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new oa5(qj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pl.V3(textView3, false, 1.0f, true, false);
                em6 em6Var = new em6(context);
                this.w = em6Var;
                du9.d(em6Var);
                pj6 pj6Var = new pj6(context, b2);
                this.R = pj6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                j63 j63Var = hv3.e;
                loadAnimation.setInterpolator(j63Var);
                pj6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(j63Var);
                pj6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, j0f.e(-2, -2, 17));
                pj6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(ag6.M0(2131742360, "WrongCode"));
                textView4.setLineSpacing(pl.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                pj6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(pj6Var, j0f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, j0f.e(-1, -2, 48));
                    frameLayout4.addView(em6Var, j0f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(pj6Var, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, j0f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, j0f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        zt2.s(textView5, 1, 18.0f);
        textView5.setText(ag6.M0(dm6Var.G != 3 ? 2131752100 : z ? 2131743215 : 2131752102, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView5, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        ywa ywaVar2 = new ywa(null, context, false);
        this.c = ywaVar2;
        ywaVar2.setTextSize(1, 14.0f);
        ywaVar2.setGravity(17);
        ywaVar2.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(ywaVar2, j0f.t(-2, -2, 1, 24, 8, 24, 0));
        oj6 oj6Var2 = new oj6((byte) 0, context, this);
        this.a = oj6Var2;
        addView(oj6Var2, j0f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        textView22.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, pl.M(9.0f), pl.M(18.0f), pl.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new c03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ag6.M0(2131744993, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: nj6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                qj6 qj6Var = this.b;
                switch (b4) {
                    case 0:
                        rt7.e().a(new xc0(qj6Var, (byte) 1), rt7.h5);
                        Context context2 = qj6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = e21.h;
                        n4f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        sd4 a = hwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new y54(qj6Var, a, (byte) 22));
                        break;
                    case 1:
                        qj6Var.o();
                        break;
                    default:
                        TextView textView32 = qj6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            qj6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = qj6Var.M;
                            tL_auth_resendCode.phone_code_hash = qj6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", qj6Var.J);
                            bundle.putString("ephone", qj6Var.K);
                            bundle.putString("phoneFormated", qj6Var.M);
                            i2 = ((e) qj6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new oa5(qj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        pl.V3(frameLayout22, dm6Var.G == 3 && !z, 1.0f, true, false);
        xb xbVar3 = new xb(context, (byte) 24);
        this.n = xbVar3;
        xbVar3.setText(ag6.M0(2131748480, null));
        xbVar3.setGravity(17);
        xbVar3.setTextSize(1, 14.0f);
        xbVar3.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        xbVar3.setMaxLines(2);
        xbVar3.setOnClickListener(new cy5(this, context, (byte) 8));
        frameLayout22.addView(xbVar3);
        xb xbVar22 = new xb(context, (byte) 25);
        this.r = xbVar22;
        xbVar22.setGravity(17);
        xbVar22.setTextSize(1, 14.0f);
        xbVar22.setLineSpacing(pl.M(2.0f), 1.0f);
        xbVar22.setMaxLines(3);
        xbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: nj6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                qj6 qj6Var = this.b;
                switch (b4) {
                    case 0:
                        rt7.e().a(new xc0(qj6Var, (byte) 1), rt7.h5);
                        Context context2 = qj6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = e21.h;
                        n4f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        sd4 a = hwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new y54(qj6Var, a, (byte) 22));
                        break;
                    case 1:
                        qj6Var.o();
                        break;
                    default:
                        TextView textView32 = qj6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            qj6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = qj6Var.M;
                            tL_auth_resendCode.phone_code_hash = qj6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", qj6Var.J);
                            bundle.putString("ephone", qj6Var.K);
                            bundle.putString("phoneFormated", qj6Var.M);
                            i2 = ((e) qj6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new oa5(qj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        xbVar22.setPadding(0, pl.M(16.0f), 0, pl.M(16.0f));
        xbVar22.setVisibility(8);
        frameLayout22.addView(xbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(pl.M(2.0f), 1.0f);
        textView32.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(ag6.M0(2131745792, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: nj6
            public final /* synthetic */ qj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                qj6 qj6Var = this.b;
                switch (b4) {
                    case 0:
                        rt7.e().a(new xc0(qj6Var, (byte) 1), rt7.h5);
                        Context context2 = qj6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = e21.h;
                        n4f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        sd4 a = hwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new y54(qj6Var, a, (byte) 22));
                        break;
                    case 1:
                        qj6Var.o();
                        break;
                    default:
                        TextView textView322 = qj6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            qj6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = qj6Var.M;
                            tL_auth_resendCode.phone_code_hash = qj6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", qj6Var.J);
                            bundle.putString("ephone", qj6Var.K);
                            bundle.putString("phoneFormated", qj6Var.M);
                            i2 = ((e) qj6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new oa5(qj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        pl.V3(textView32, false, 1.0f, true, false);
        em6 em6Var2 = new em6(context);
        this.w = em6Var2;
        du9.d(em6Var2);
        pj6 pj6Var2 = new pj6(context, b2);
        this.R = pj6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        j63 j63Var2 = hv3.e;
        loadAnimation3.setInterpolator(j63Var2);
        pj6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(j63Var2);
        pj6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, j0f.e(-2, -2, 17));
        pj6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(ag6.M0(2131742360, "WrongCode"));
        textView42.setLineSpacing(pl.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        pj6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, j0f.l(1.0f, -1, 0));
    }

    @Override // hua
    public final void g() {
        if (this.I != 0) {
            pl.r(this.V);
        }
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131743215, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hua
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        pl.r(this.U);
        oj6 oj6Var = this.a;
        byte b = 1;
        oj6Var.e = true;
        em2[] em2VarArr = oj6Var.f;
        byte b2 = 0;
        if (em2VarArr != null) {
            for (em2 em2Var : em2VarArr) {
                em2Var.C(0.0f);
            }
        }
        String code = oj6Var.getCode();
        int length = code.length();
        dm6 dm6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (dm6Var.getParentActivity() == null) {
                return;
            }
            try {
                oj6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (em2 em2Var2 : oj6Var.f) {
                em2Var2.B(1.0f);
            }
            oj6Var.f[0].requestFocus();
            pl.C3(10.0f, oj6Var, new kj6(this, b));
            return;
        }
        this.F = true;
        dm6Var.B1(0, true);
        if (dm6Var.G == 3) {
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
        oj6Var.e = true;
        em2[] em2VarArr2 = oj6Var.f;
        if (em2VarArr2 != null) {
            for (em2 em2Var3 : em2VarArr2) {
                em2Var3.C(0.0f);
            }
        }
        i = ((e) dm6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new hj6(this, code, b2), 10);
    }

    @Override // hua
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            pl.f3(new kj6(this, (byte) 8), dm6.A0);
        }
    }

    @Override // hua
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

    @Override // hua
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

    @Override // hua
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
            dm6 dm6Var = this.a0;
            byte b = dm6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            ywa ywaVar = this.c;
            if (b == 3) {
                ywaVar.setText(ag6.a0(null, null, 2131752099, this.L));
                pl.V3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                ywaVar.setText(ag6.a0(null, null, 2131743214, this.L));
                pl.V3(frameLayout, false, 1.0f, true, false);
            } else {
                pl.V3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            oj6 oj6Var = this.a;
            oj6Var.b(i2, 1);
            for (em2 em2Var : oj6Var.f) {
                em2Var.setShowSoftInputOnFocusCompat(pl.C1());
                em2Var.addTextChangedListener(new c7(this, (byte) 27));
                em2Var.setOnFocusChangeListener(new st0(this, (byte) 6));
            }
            oj6Var.setText("");
            if (!this.O && dm6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    cub cubVar = new cub();
                    cubVar.a |= 256;
                    cubVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    cubVar.c = i3;
                    spannableStringBuilder.setSpan(new dub(cubVar, 0), indexOf, i3, 0);
                }
                ywaVar.setText(pl.n0(ag6.M0(2131752101, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            dm6Var.M1(oj6Var.f[0]);
            oj6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                pl.f3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                pl.f3(this.V, 1000L);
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
            oj6 oj6Var = this.a;
            if (i >= oj6Var.f.length) {
                oj6Var.postDelayed(new e86(this, runnable, (byte) 14), (r2.length * 75) + 400);
                return;
            } else {
                oj6Var.postDelayed(new en3((Object) this, i, (byte) 20), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ij6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        pl.T3(this.f, z);
        pl.T3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        em6 em6Var = this.w;
        if (em6Var.getVisibility() != 8) {
            em6Var.setLayoutParams(j0f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            em6Var.requestLayout();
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
            xbVar.setText(ag6.M0(2131748474, null));
            pl.f3(new kj6(this, b), 1000L);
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
            a0 = ag6.a0(null, null, 2131748477, ag6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = ag6.a0(null, null, 2131748477, sb.toString());
        }
        String a02 = ag6.a0(null, null, 2131748476, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new jr4(lvb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        xbVar.setText(valueOf);
        pl.f3(this.V, 1000L);
    }

    @Override // hua
    public final void updateColors() {
        this.b.setTextColor(lvb.w0(null, lvb.G6, false));
        int i = lvb.D6;
        this.c.setTextColor(lvb.w0(null, i, false));
        int i2 = lvb.q6;
        this.d.setTextColor(lvb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(lvb.w0(null, i2, false));
        this.n.setTextColor(lvb.w0(null, i2, false));
        this.r.setTextColor(lvb.w0(null, i, false));
        this.s.setTextColor(lvb.w0(null, lvb.q7, false));
        this.a.invalidate();
    }
}
