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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bm6 extends fva {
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
    public final am6 U;
    public boolean V;
    public final ul6 W;
    public final zl6 a;
    public final ul6 a0;
    public final TextView b;
    public final ul6 b0;
    public final vxa c;
    public boolean c0;
    public final TextView d;
    public final /* synthetic */ po6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final yb n;
    public final yb r;
    public final TextView s;
    public final qo6 w;
    public final sa9 x;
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
    public bm6(po6 po6Var, Context context, boolean z) {
        super(context);
        int i;
        this.d0 = po6Var;
        this.W = new ul6(this, (byte) 4);
        this.a0 = new ul6(this, (byte) 6);
        this.b0 = new ul6(this, (byte) 7);
        this.T = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        sa9 sa9Var = new sa9(context);
        this.x = sa9Var;
        if (!z || po6Var.J == 3) {
            sa9Var.f(R.raw.email_check_inbox, yv7.E1, yv7.E1, null);
        } else {
            sa9Var.f(R.raw.email_setup_heart, yv7.E1, yv7.E1, null);
        }
        final byte b2 = 0;
        sa9Var.setAutoRepeat(false);
        frameLayout.addView(sa9Var, nqh.e(yv7.E1, yv7.E1, 1));
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, nqh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                du2.t(textView, 1, 18.0f);
                textView.setText(ki6.M0(po6Var.J != 3 ? 2131752066 : z ? 2131743068 : 2131752068, null));
                textView.setGravity(17);
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                vxa vxaVar = new vxa(null, context, false);
                this.c = vxaVar;
                vxaVar.setTextSize(1, 14.0f);
                vxaVar.setGravity(17);
                vxaVar.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(vxaVar, nqh.t(-2, -2, 1, 24, 8, 24, 0));
                zl6 zl6Var = new zl6((byte) 0, context, this);
                this.a = zl6Var;
                addView(zl6Var, nqh.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, nm.M(9.0f), nm.M(18.0f), nm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new a03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(2131744877, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yl6
                    public final /* synthetic */ bm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        bm6 bm6Var = this.b;
                        switch (b4) {
                            case 0:
                                yv7.e().a(new ae0(bm6Var, (byte) 1), yv7.l5);
                                Context context2 = bm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = y21.h;
                                dvh.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                hf4 a = umh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new ix3(bm6Var, a, (byte) 26));
                                break;
                            case 1:
                                bm6Var.o();
                                break;
                            default:
                                TextView textView3 = bm6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    bm6Var.q(false);
                                    wod wodVar = new wod();
                                    wodVar.phone_number = bm6Var.P;
                                    wodVar.phone_code_hash = bm6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", bm6Var.M);
                                    bundle.putString("ephone", bm6Var.N);
                                    bundle.putString("phoneFormated", bm6Var.P);
                                    i2 = ((e) bm6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(wodVar, new me5(bm6Var, bundle, wodVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                nm.Y3(frameLayout2, po6Var.J == 3 && !z, 1.0f, true, false);
                yb ybVar = new yb(context, (byte) 28);
                this.n = ybVar;
                ybVar.setText(ki6.M0(2131748376, null));
                ybVar.setGravity(17);
                ybVar.setTextSize(1, 14.0f);
                ybVar.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                ybVar.setMaxLines(2);
                ybVar.setOnClickListener(new vy5(this, context, (byte) 10));
                frameLayout2.addView(ybVar);
                yb ybVar2 = new yb(context, (byte) 29);
                this.r = ybVar2;
                ybVar2.setGravity(17);
                ybVar2.setTextSize(1, 14.0f);
                ybVar2.setLineSpacing(nm.M(2.0f), 1.0f);
                ybVar2.setMaxLines(3);
                ybVar2.setOnClickListener(new View.OnClickListener(this) { // from class: yl6
                    public final /* synthetic */ bm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        bm6 bm6Var = this.b;
                        switch (b4) {
                            case 0:
                                yv7.e().a(new ae0(bm6Var, (byte) 1), yv7.l5);
                                Context context2 = bm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = y21.h;
                                dvh.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                hf4 a = umh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new ix3(bm6Var, a, (byte) 26));
                                break;
                            case 1:
                                bm6Var.o();
                                break;
                            default:
                                TextView textView3 = bm6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    bm6Var.q(false);
                                    wod wodVar = new wod();
                                    wodVar.phone_number = bm6Var.P;
                                    wodVar.phone_code_hash = bm6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", bm6Var.M);
                                    bundle.putString("ephone", bm6Var.N);
                                    bundle.putString("phoneFormated", bm6Var.P);
                                    i2 = ((e) bm6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(wodVar, new me5(bm6Var, bundle, wodVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ybVar2.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                ybVar2.setVisibility(8);
                frameLayout2.addView(ybVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(nm.M(2.0f), 1.0f);
                textView3.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(ki6.M0(2131745682, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: yl6
                    public final /* synthetic */ bm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        bm6 bm6Var = this.b;
                        switch (b4) {
                            case 0:
                                yv7.e().a(new ae0(bm6Var, (byte) 1), yv7.l5);
                                Context context2 = bm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = y21.h;
                                dvh.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                hf4 a = umh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new ix3(bm6Var, a, (byte) 26));
                                break;
                            case 1:
                                bm6Var.o();
                                break;
                            default:
                                TextView textView32 = bm6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    bm6Var.q(false);
                                    wod wodVar = new wod();
                                    wodVar.phone_number = bm6Var.P;
                                    wodVar.phone_code_hash = bm6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", bm6Var.M);
                                    bundle.putString("ephone", bm6Var.N);
                                    bundle.putString("phoneFormated", bm6Var.P);
                                    i2 = ((e) bm6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(wodVar, new me5(bm6Var, bundle, wodVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                nm.Y3(textView3, false, 1.0f, true, false);
                qo6 qo6Var = new qo6(context);
                this.w = qo6Var;
                wa7.b(qo6Var);
                am6 am6Var = new am6(context, b2);
                this.U = am6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                h63 h63Var = sw3.e;
                loadAnimation.setInterpolator(h63Var);
                am6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(h63Var);
                am6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, nqh.e(-2, -2, 17));
                am6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(ki6.M0(2131742207, "WrongCode"));
                textView4.setLineSpacing(nm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                am6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(am6Var, nqh.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, nqh.e(-1, -2, 48));
                    frameLayout4.addView(qo6Var, nqh.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(am6Var, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, nqh.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, nqh.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        du2.t(textView5, 1, 18.0f);
        textView5.setText(ki6.M0(po6Var.J != 3 ? 2131752066 : z ? 2131743068 : 2131752068, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView5, nqh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        vxa vxaVar2 = new vxa(null, context, false);
        this.c = vxaVar2;
        vxaVar2.setTextSize(1, 14.0f);
        vxaVar2.setGravity(17);
        vxaVar2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(vxaVar2, nqh.t(-2, -2, 1, 24, 8, 24, 0));
        zl6 zl6Var2 = new zl6((byte) 0, context, this);
        this.a = zl6Var2;
        addView(zl6Var2, nqh.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        textView22.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, nm.M(9.0f), nm.M(18.0f), nm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new a03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131744877, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: yl6
            public final /* synthetic */ bm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                bm6 bm6Var = this.b;
                switch (b4) {
                    case 0:
                        yv7.e().a(new ae0(bm6Var, (byte) 1), yv7.l5);
                        Context context2 = bm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = y21.h;
                        dvh.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        hf4 a = umh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new ix3(bm6Var, a, (byte) 26));
                        break;
                    case 1:
                        bm6Var.o();
                        break;
                    default:
                        TextView textView32 = bm6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            bm6Var.q(false);
                            wod wodVar = new wod();
                            wodVar.phone_number = bm6Var.P;
                            wodVar.phone_code_hash = bm6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", bm6Var.M);
                            bundle.putString("ephone", bm6Var.N);
                            bundle.putString("phoneFormated", bm6Var.P);
                            i2 = ((e) bm6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(wodVar, new me5(bm6Var, bundle, wodVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        nm.Y3(frameLayout22, po6Var.J == 3 && !z, 1.0f, true, false);
        yb ybVar3 = new yb(context, (byte) 28);
        this.n = ybVar3;
        ybVar3.setText(ki6.M0(2131748376, null));
        ybVar3.setGravity(17);
        ybVar3.setTextSize(1, 14.0f);
        ybVar3.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        ybVar3.setMaxLines(2);
        ybVar3.setOnClickListener(new vy5(this, context, (byte) 10));
        frameLayout22.addView(ybVar3);
        yb ybVar22 = new yb(context, (byte) 29);
        this.r = ybVar22;
        ybVar22.setGravity(17);
        ybVar22.setTextSize(1, 14.0f);
        ybVar22.setLineSpacing(nm.M(2.0f), 1.0f);
        ybVar22.setMaxLines(3);
        ybVar22.setOnClickListener(new View.OnClickListener(this) { // from class: yl6
            public final /* synthetic */ bm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                bm6 bm6Var = this.b;
                switch (b4) {
                    case 0:
                        yv7.e().a(new ae0(bm6Var, (byte) 1), yv7.l5);
                        Context context2 = bm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = y21.h;
                        dvh.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        hf4 a = umh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new ix3(bm6Var, a, (byte) 26));
                        break;
                    case 1:
                        bm6Var.o();
                        break;
                    default:
                        TextView textView32 = bm6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            bm6Var.q(false);
                            wod wodVar = new wod();
                            wodVar.phone_number = bm6Var.P;
                            wodVar.phone_code_hash = bm6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", bm6Var.M);
                            bundle.putString("ephone", bm6Var.N);
                            bundle.putString("phoneFormated", bm6Var.P);
                            i2 = ((e) bm6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(wodVar, new me5(bm6Var, bundle, wodVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        ybVar22.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
        ybVar22.setVisibility(8);
        frameLayout22.addView(ybVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(nm.M(2.0f), 1.0f);
        textView32.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(ki6.M0(2131745682, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: yl6
            public final /* synthetic */ bm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                bm6 bm6Var = this.b;
                switch (b4) {
                    case 0:
                        yv7.e().a(new ae0(bm6Var, (byte) 1), yv7.l5);
                        Context context2 = bm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = y21.h;
                        dvh.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        hf4 a = umh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new ix3(bm6Var, a, (byte) 26));
                        break;
                    case 1:
                        bm6Var.o();
                        break;
                    default:
                        TextView textView322 = bm6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            bm6Var.q(false);
                            wod wodVar = new wod();
                            wodVar.phone_number = bm6Var.P;
                            wodVar.phone_code_hash = bm6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", bm6Var.M);
                            bundle.putString("ephone", bm6Var.N);
                            bundle.putString("phoneFormated", bm6Var.P);
                            i2 = ((e) bm6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(wodVar, new me5(bm6Var, bundle, wodVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        nm.Y3(textView32, false, 1.0f, true, false);
        qo6 qo6Var2 = new qo6(context);
        this.w = qo6Var2;
        wa7.b(qo6Var2);
        am6 am6Var2 = new am6(context, b2);
        this.U = am6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        h63 h63Var2 = sw3.e;
        loadAnimation3.setInterpolator(h63Var2);
        am6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(h63Var2);
        am6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, nqh.e(-2, -2, 17));
        am6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(ki6.M0(2131742207, "WrongCode"));
        textView42.setLineSpacing(nm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        am6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, nqh.l(1.0f, -1, 0));
    }

    @Override // fva
    public final void g() {
        if (this.L != 0) {
            nm.r(this.b0);
        }
    }

    @Override // fva
    public String getHeaderName() {
        return ki6.M0(2131743068, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fva
    public final void h(String str) {
        apd apdVar;
        int i;
        if (this.I) {
            return;
        }
        nm.r(this.a0);
        zl6 zl6Var = this.a;
        byte b = 1;
        zl6Var.e = true;
        hm2[] hm2VarArr = zl6Var.f;
        byte b2 = 0;
        if (hm2VarArr != null) {
            for (hm2 hm2Var : hm2VarArr) {
                hm2Var.C(0.0f);
            }
        }
        String code = zl6Var.getCode();
        int length = code.length();
        po6 po6Var = this.d0;
        if (length == 0 && this.J == null) {
            if (po6Var.getParentActivity() == null) {
                return;
            }
            try {
                zl6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (hm2 hm2Var2 : zl6Var.f) {
                hm2Var2.B(1.0f);
            }
            zl6Var.f[0].requestFocus();
            nm.F3(10.0f, zl6Var, new ul6(this, b));
            return;
        }
        this.I = true;
        po6Var.R1(0, true);
        if (po6Var.J == 3) {
            snd sndVar = new snd();
            sndVar.purpose = new yyb((byte) 0);
            vyb vybVar = new vyb();
            vybVar.code = code;
            sndVar.verification = vybVar;
            apdVar = sndVar;
        } else if (this.R) {
            snd sndVar2 = new snd();
            zyb zybVar = new zyb();
            zybVar.phone_number = this.P;
            zybVar.phone_code_hash = this.Q;
            sndVar2.purpose = zybVar;
            vyb vybVar2 = new vyb();
            vybVar2.code = code;
            sndVar2.verification = vybVar2;
            apdVar = sndVar2;
        } else {
            apd apdVar2 = new apd();
            apdVar2.phone_number = this.P;
            apdVar2.phone_code_hash = this.Q;
            if (this.J != null) {
                wyb wybVar = new wyb();
                wybVar.token = this.J.b;
                apdVar2.email_verification = wybVar;
                apdVar = apdVar2;
            } else {
                vyb vybVar3 = new vyb();
                vybVar3.code = code;
                apdVar2.email_verification = vybVar3;
                apdVar = apdVar2;
            }
        }
        zl6Var.e = true;
        hm2[] hm2VarArr2 = zl6Var.f;
        if (hm2VarArr2 != null) {
            for (hm2 hm2Var3 : hm2VarArr2) {
                hm2Var3.C(0.0f);
            }
        }
        i = ((e) po6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(apdVar, new rl6(this, code, b2), 10);
    }

    @Override // fva
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            nm.i3(new ul6(this, (byte) 8), po6.G0);
        }
    }

    @Override // fva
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

    @Override // fva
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

    @Override // fva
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
            po6 po6Var = this.d0;
            byte b = po6Var.J;
            int i = 8;
            FrameLayout frameLayout = this.h;
            vxa vxaVar = this.c;
            if (b == 3) {
                vxaVar.setText(ki6.a0(null, null, 2131752065, this.O));
                nm.Y3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                vxaVar.setText(ki6.a0(null, null, 2131743067, this.O));
                nm.Y3(frameLayout, false, 1.0f, true, false);
            } else {
                nm.Y3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.L == 0 ? 0 : 8);
                this.r.setVisibility(this.L != 0 ? 0 : 8);
                if (this.L != 0) {
                    r();
                }
            }
            int i2 = this.S;
            zl6 zl6Var = this.a;
            zl6Var.b(i2, 1);
            for (hm2 hm2Var : zl6Var.f) {
                hm2Var.setShowSoftInputOnFocusCompat(nm.E1());
                hm2Var.addTextChangedListener(new h25(this, (byte) 5));
                hm2Var.setOnFocusChangeListener(new lu0(this, (byte) 6));
            }
            zl6Var.setText("");
            if (!this.R && po6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    she sheVar = new she();
                    sheVar.a |= 256;
                    sheVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    sheVar.c = i3;
                    spannableStringBuilder.setSpan(new the(sheVar, 0), indexOf, i3, 0);
                }
                vxaVar.setText(nm.n0(ki6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            po6Var.d2(zl6Var.f[0]);
            zl6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                nm.i3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                nm.i3(this.b0, 1000L);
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
            zl6 zl6Var = this.a;
            if (i >= zl6Var.f.length) {
                zl6Var.postDelayed(new j66(this, runnable, (byte) 26), (r2.length * 75) + 400);
                return;
            } else {
                zl6Var.postDelayed(new k23((Object) this, i, (byte) 20), i * 75);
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
        yod yodVar = new yod();
        yodVar.phone_number = this.P;
        yodVar.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(yodVar, new sl6(this, bundle, yodVar, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void q(boolean z) {
        nm.W3(this.f, z);
        nm.W3(this.h, (z || this.d0.J == 3 || this.T) ? false : true);
        qo6 qo6Var = this.w;
        if (qo6Var.getVisibility() != 8) {
            qo6Var.setLayoutParams(nqh.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            qo6Var.requestLayout();
        }
    }

    public final void r() {
        String a0;
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() / 1000));
        int i = this.L;
        byte b = 0;
        yb ybVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            ybVar.setVisibility(0);
            ybVar.setText(ki6.M0(2131748370, null));
            nm.i3(new ul6(this, b), 1000L);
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
            a0 = ki6.a0(null, null, 2131748373, ki6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = ki6.a0(null, null, 2131748373, sb.toString());
        }
        String a02 = ki6.a0(null, null, 2131748372, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new at4(aje.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        ybVar.setText(valueOf);
        nm.i3(this.b0, 1000L);
    }

    @Override // fva
    public final void updateColors() {
        this.b.setTextColor(aje.v0(null, aje.A6, false));
        int i = aje.x6;
        this.c.setTextColor(aje.v0(null, i, false));
        int i2 = aje.k6;
        this.d.setTextColor(aje.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(aje.v0(null, i2, false));
        this.n.setTextColor(aje.v0(null, i2, false));
        this.r.setTextColor(aje.v0(null, i, false));
        this.s.setTextColor(aje.v0(null, aje.k7, false));
        this.a.invalidate();
    }
}
