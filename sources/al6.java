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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class al6 extends nva {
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
    public final zk6 R;
    public boolean S;
    public final uk6 T;
    public final uk6 U;
    public final uk6 V;
    public boolean W;
    public final yk6 a;
    public final /* synthetic */ nn6 a0;
    public final TextView b;
    public final dya c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final on6 w;
    public final la9 x;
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
    public al6(nn6 nn6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = nn6Var;
        this.T = new uk6(this, (byte) 4);
        this.U = new uk6(this, (byte) 6);
        this.V = new uk6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        la9 la9Var = new la9(context);
        this.x = la9Var;
        if (!z || nn6Var.G == 3) {
            la9Var.f(R.raw.email_check_inbox, dv7.E1, dv7.E1, null);
        } else {
            la9Var.f(R.raw.email_setup_heart, dv7.E1, dv7.E1, null);
        }
        final byte b2 = 0;
        la9Var.setAutoRepeat(false);
        frameLayout.addView(la9Var, k1f.e(dv7.E1, dv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, k1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                lu2.s(textView, 1, 18.0f);
                textView.setText(kh6.M0(nn6Var.G != 3 ? 2131752101 : z ? 2131743207 : 2131752103, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                dya dyaVar = new dya(null, context, false);
                this.c = dyaVar;
                dyaVar.setTextSize(1, 14.0f);
                dyaVar.setGravity(17);
                dyaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(dyaVar, k1f.t(-2, -2, 1, 24, 8, 24, 0));
                yk6 yk6Var = new yk6((byte) 0, context, this);
                this.a = yk6Var;
                addView(yk6Var, k1f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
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
                spannableStringBuilder.setSpan(new m03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) kh6.M0(2131744985, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: xk6
                    public final /* synthetic */ al6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        al6 al6Var = this.b;
                        switch (b4) {
                            case 0:
                                dv7.e().a(new hd0(al6Var, (byte) 1), dv7.h5);
                                Context context2 = al6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                o5f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ae4 a = lxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new g64(al6Var, a, (byte) 22));
                                break;
                            case 1:
                                al6Var.o();
                                break;
                            default:
                                TextView textView3 = al6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    al6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = al6Var.M;
                                    tL_auth_resendCode.phone_code_hash = al6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", al6Var.J);
                                    bundle.putString("ephone", al6Var.K);
                                    bundle.putString("phoneFormated", al6Var.M);
                                    i2 = ((e) al6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(al6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                bm.W3(frameLayout2, nn6Var.G == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(kh6.M0(2131748472, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new ix5(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(bm.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: xk6
                    public final /* synthetic */ al6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        al6 al6Var = this.b;
                        switch (b4) {
                            case 0:
                                dv7.e().a(new hd0(al6Var, (byte) 1), dv7.h5);
                                Context context2 = al6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                o5f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ae4 a = lxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new g64(al6Var, a, (byte) 22));
                                break;
                            case 1:
                                al6Var.o();
                                break;
                            default:
                                TextView textView3 = al6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    al6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = al6Var.M;
                                    tL_auth_resendCode.phone_code_hash = al6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", al6Var.J);
                                    bundle.putString("ephone", al6Var.K);
                                    bundle.putString("phoneFormated", al6Var.M);
                                    i2 = ((e) al6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(al6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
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
                textView3.setText(kh6.M0(2131745784, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: xk6
                    public final /* synthetic */ al6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        al6 al6Var = this.b;
                        switch (b4) {
                            case 0:
                                dv7.e().a(new hd0(al6Var, (byte) 1), dv7.h5);
                                Context context2 = al6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                o5f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ae4 a = lxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new g64(al6Var, a, (byte) 22));
                                break;
                            case 1:
                                al6Var.o();
                                break;
                            default:
                                TextView textView32 = al6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    al6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = al6Var.M;
                                    tL_auth_resendCode.phone_code_hash = al6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", al6Var.J);
                                    bundle.putString("ephone", al6Var.K);
                                    bundle.putString("phoneFormated", al6Var.M);
                                    i2 = ((e) al6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(al6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bm.W3(textView3, false, 1.0f, true, false);
                on6 on6Var = new on6(context);
                this.w = on6Var;
                kv9.d(on6Var);
                zk6 zk6Var = new zk6(context, b2);
                this.R = zk6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                t63 t63Var = pv3.e;
                loadAnimation.setInterpolator(t63Var);
                zk6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(t63Var);
                zk6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, k1f.e(-2, -2, 17));
                zk6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(kh6.M0(2131742352, "WrongCode"));
                textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                zk6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(zk6Var, k1f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, k1f.e(-1, -2, 48));
                    frameLayout4.addView(on6Var, k1f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(zk6Var, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, k1f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, k1f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        lu2.s(textView5, 1, 18.0f);
        textView5.setText(kh6.M0(nn6Var.G != 3 ? 2131752101 : z ? 2131743207 : 2131752103, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView5, k1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        dya dyaVar2 = new dya(null, context, false);
        this.c = dyaVar2;
        dyaVar2.setTextSize(1, 14.0f);
        dyaVar2.setGravity(17);
        dyaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(dyaVar2, k1f.t(-2, -2, 1, 24, 8, 24, 0));
        yk6 yk6Var2 = new yk6((byte) 0, context, this);
        this.a = yk6Var2;
        addView(yk6Var2, k1f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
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
        spannableStringBuilder2.setSpan(new m03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131744985, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: xk6
            public final /* synthetic */ al6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                al6 al6Var = this.b;
                switch (b4) {
                    case 0:
                        dv7.e().a(new hd0(al6Var, (byte) 1), dv7.h5);
                        Context context2 = al6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        o5f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ae4 a = lxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new g64(al6Var, a, (byte) 22));
                        break;
                    case 1:
                        al6Var.o();
                        break;
                    default:
                        TextView textView32 = al6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            al6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = al6Var.M;
                            tL_auth_resendCode.phone_code_hash = al6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", al6Var.J);
                            bundle.putString("ephone", al6Var.K);
                            bundle.putString("phoneFormated", al6Var.M);
                            i2 = ((e) al6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(al6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        bm.W3(frameLayout22, nn6Var.G == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(kh6.M0(2131748472, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new ix5(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(bm.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: xk6
            public final /* synthetic */ al6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                al6 al6Var = this.b;
                switch (b4) {
                    case 0:
                        dv7.e().a(new hd0(al6Var, (byte) 1), dv7.h5);
                        Context context2 = al6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        o5f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ae4 a = lxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new g64(al6Var, a, (byte) 22));
                        break;
                    case 1:
                        al6Var.o();
                        break;
                    default:
                        TextView textView32 = al6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            al6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = al6Var.M;
                            tL_auth_resendCode.phone_code_hash = al6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", al6Var.J);
                            bundle.putString("ephone", al6Var.K);
                            bundle.putString("phoneFormated", al6Var.M);
                            i2 = ((e) al6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(al6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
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
        textView32.setText(kh6.M0(2131745784, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: xk6
            public final /* synthetic */ al6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                al6 al6Var = this.b;
                switch (b4) {
                    case 0:
                        dv7.e().a(new hd0(al6Var, (byte) 1), dv7.h5);
                        Context context2 = al6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        o5f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ae4 a = lxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new g64(al6Var, a, (byte) 22));
                        break;
                    case 1:
                        al6Var.o();
                        break;
                    default:
                        TextView textView322 = al6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            al6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = al6Var.M;
                            tL_auth_resendCode.phone_code_hash = al6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", al6Var.J);
                            bundle.putString("ephone", al6Var.K);
                            bundle.putString("phoneFormated", al6Var.M);
                            i2 = ((e) al6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(al6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        bm.W3(textView32, false, 1.0f, true, false);
        on6 on6Var2 = new on6(context);
        this.w = on6Var2;
        kv9.d(on6Var2);
        zk6 zk6Var2 = new zk6(context, b2);
        this.R = zk6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        t63 t63Var2 = pv3.e;
        loadAnimation3.setInterpolator(t63Var2);
        zk6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(t63Var2);
        zk6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, k1f.e(-2, -2, 17));
        zk6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(kh6.M0(2131742352, "WrongCode"));
        textView42.setLineSpacing(bm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        zk6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, k1f.l(1.0f, -1, 0));
    }

    @Override // nva
    public final void g() {
        if (this.I != 0) {
            bm.r(this.V);
        }
    }

    @Override // nva
    public String getHeaderName() {
        return kh6.M0(2131743207, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nva
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        bm.r(this.U);
        yk6 yk6Var = this.a;
        byte b = 1;
        yk6Var.e = true;
        nm2[] nm2VarArr = yk6Var.f;
        byte b2 = 0;
        if (nm2VarArr != null) {
            for (nm2 nm2Var : nm2VarArr) {
                nm2Var.C(0.0f);
            }
        }
        String code = yk6Var.getCode();
        int length = code.length();
        nn6 nn6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (nn6Var.getParentActivity() == null) {
                return;
            }
            try {
                yk6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (nm2 nm2Var2 : yk6Var.f) {
                nm2Var2.B(1.0f);
            }
            yk6Var.f[0].requestFocus();
            bm.D3(10.0f, yk6Var, new uk6(this, b));
            return;
        }
        this.F = true;
        nn6Var.B1(0, true);
        if (nn6Var.G == 3) {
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
        yk6Var.e = true;
        nm2[] nm2VarArr2 = yk6Var.f;
        if (nm2VarArr2 != null) {
            for (nm2 nm2Var3 : nm2VarArr2) {
                nm2Var3.C(0.0f);
            }
        }
        i = ((e) nn6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new rk6(this, code, b2), 10);
    }

    @Override // nva
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            bm.g3(new uk6(this, (byte) 8), nn6.C0);
        }
    }

    @Override // nva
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

    @Override // nva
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

    @Override // nva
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
            nn6 nn6Var = this.a0;
            byte b = nn6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            dya dyaVar = this.c;
            if (b == 3) {
                dyaVar.setText(kh6.a0(null, null, 2131752100, this.L));
                bm.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                dyaVar.setText(kh6.a0(null, null, 2131743206, this.L));
                bm.W3(frameLayout, false, 1.0f, true, false);
            } else {
                bm.W3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            yk6 yk6Var = this.a;
            yk6Var.b(i2, 1);
            for (nm2 nm2Var : yk6Var.f) {
                nm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                nm2Var.addTextChangedListener(new d7(this, (byte) 29));
                nm2Var.setOnFocusChangeListener(new cu0(this, (byte) 6));
            }
            yk6Var.setText("");
            if (!this.O && nn6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    fvb fvbVar = new fvb();
                    fvbVar.a |= 256;
                    fvbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    fvbVar.c = i3;
                    spannableStringBuilder.setSpan(new gvb(fvbVar, 0), indexOf, i3, 0);
                }
                dyaVar.setText(bm.n0(kh6.M0(2131752102, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            nn6Var.N1(yk6Var.f[0]);
            yk6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                bm.g3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                bm.g3(this.V, 1000L);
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
            yk6 yk6Var = this.a;
            if (i >= yk6Var.f.length) {
                yk6Var.postDelayed(new g76(this, runnable, (byte) 17), (r2.length * 75) + 400);
                return;
            } else {
                yk6Var.postDelayed(new v23((Object) this, i, (byte) 21), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new sk6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        bm.U3(this.f, z);
        bm.U3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        on6 on6Var = this.w;
        if (on6Var.getVisibility() != 8) {
            on6Var.setLayoutParams(k1f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            on6Var.requestLayout();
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
            acVar.setText(kh6.M0(2131748466, null));
            bm.g3(new uk6(this, b), 1000L);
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
            a0 = kh6.a0(null, null, 2131748469, kh6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = kh6.a0(null, null, 2131748469, sb.toString());
        }
        String a02 = kh6.a0(null, null, 2131748468, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new rr4(nwb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        bm.g3(this.V, 1000L);
    }

    @Override // nva
    public final void updateColors() {
        this.b.setTextColor(nwb.x0(null, nwb.G6, false));
        int i = nwb.D6;
        this.c.setTextColor(nwb.x0(null, i, false));
        int i2 = nwb.q6;
        this.d.setTextColor(nwb.x0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(nwb.x0(null, i2, false));
        this.n.setTextColor(nwb.x0(null, i2, false));
        this.r.setTextColor(nwb.x0(null, i, false));
        this.s.setTextColor(nwb.x0(null, nwb.q7, false));
        this.a.invalidate();
    }
}
