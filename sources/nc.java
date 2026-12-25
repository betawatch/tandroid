// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tlgen.TLMethod_agent_connect;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nc extends az7 implements r28 {
    public final qc V1;
    public final j59 W1;
    public final boolean X1;
    public final mc Y1;
    public final ptc Z1;
    public final ptc a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final t04 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final d81 i2;
    public TL_agent.agentProvider j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ic] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nc(Activity activity, int i, j59 j59Var, z6c z6cVar) {
        super(activity, r8, z6cVar);
        mc mcVar = new mc(activity);
        View[] viewArr = new View[2];
        mcVar.a = viewArr;
        this.Y1 = mcVar;
        this.a = i;
        qc c = qc.c(i);
        this.V1 = c;
        this.j2 = null;
        final byte b = 0;
        this.X1 = false;
        this.W1 = j59Var;
        final byte b2 = 1;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, uo6.M0(2131754283, null), null);
        this.c2 = W0(activity, uo6.M0(2131754289, null), new View.OnClickListener(this) { // from class: ic
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                nc ncVar = this.b;
                switch (b3) {
                    case 0:
                        if (!ncVar.k2) {
                            cn.x1(ncVar.f2.d);
                            ncVar.Y1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        ncVar.V0();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d2 = frameLayout;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(d7c.u0(d7c.F6, this.K0));
        textView.setText(uo6.M0(2131754288, null));
        frameLayout.addView(textView, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(d7c.u0(d7c.j7, this.K0));
        textView2.setText(uo6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, eff.d(-2, -2.0f, (uo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        t04 t04Var = new t04(activity, "", true, false, -1, z6cVar);
        this.f2 = t04Var;
        s04 s04Var = t04Var.d;
        s04Var.setInputType(655361);
        s04Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(d7c.u0(d7c.B6, this.K0));
        textView3.setText(uo6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((uo6.a0 ? 5 : 3) | 48);
        textView3.setPadding(cn.M(21.0f), cn.M(15.0f), cn.M(21.0f), cn.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        t04Var.addView(textView3, eff.e(-1, -2, 48));
        t04Var.d(new jc(this, b));
        s04Var.addTextChangedListener(new lc(this));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        this.i2 = d81Var;
        d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                nc ncVar = this.b;
                switch (b3) {
                    case 0:
                        if (!ncVar.k2) {
                            cn.x1(ncVar.f2.d);
                            ncVar.Y1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        ncVar.V0();
                        break;
                }
            }
        });
        frameLayout2.addView(d81Var, eff.d(-1, 48.0f, v28.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        ptc X0 = X0(activity, new vwc(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(yrc.m(ncVar.b2));
                            arrayList.add(yrc.v(uo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                yrc M = yrc.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(yrc.p(6));
                            }
                            arrayList.add(yrc.E(uo6.M0(2131754264, null)));
                            arrayList.add(yrc.F(cn.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(yrc.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            yrc M2 = yrc.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(yrc.E(null));
                            arrayList.add(yrc.k(ncVar.d2));
                            arrayList.add(yrc.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(yrc.E(uo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(yrc.E(cn.R2(uo6.M0(2131754287, null), -1, 0, new hj2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(yrc.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        ptc X02 = X0(activity, new vwc(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // vwc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(yrc.m(ncVar.b2));
                            arrayList.add(yrc.v(uo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                yrc M = yrc.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(yrc.p(6));
                            }
                            arrayList.add(yrc.E(uo6.M0(2131754264, null)));
                            arrayList.add(yrc.F(cn.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(yrc.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            yrc M2 = yrc.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(yrc.E(null));
                            arrayList.add(yrc.k(ncVar.d2));
                            arrayList.add(yrc.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(yrc.E(uo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(yrc.E(cn.R2(uo6.M0(2131754287, null), -1, 0, new hj2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(yrc.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        mcVar.addView(X0, eff.e(-1, -2, 48));
        mcVar.addView(X02, eff.e(-1, -2, 48));
        mcVar.a();
        c.g();
        X0.j3.O(false);
    }

    public final void V0() {
        if (this.j2 == null || this.k2) {
            return;
        }
        String trim = this.f2.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        byte b = 1;
        this.k2 = true;
        String M0 = uo6.M0(2131754281, null);
        d81 d81Var = this.i2;
        d81Var.i(M0, true, true);
        d81Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, b);
        qc qcVar = this.V1;
        qcVar.getClass();
        TLMethod_agent_connect tLMethod_agent_connect = new TLMethod_agent_connect();
        tLMethod_agent_connect.provider = str;
        tLMethod_agent_connect.key = trim;
        ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_connect, new oc((byte) 0), new cj2(qcVar, x0Var, b));
    }

    public final FrameLayout W0(Activity activity, String str, ic icVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (icVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, this.K0), 1, -1));
            imageView.setOnClickListener(icVar);
            slf.a(imageView);
            frameLayout.addView(imageView, eff.d(48, 48.0f, (uo6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(d7c.u0(d7c.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, eff.d(-1, -2.0f, 23, icVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(cn.M(56.0f));
        return frameLayout;
    }

    public final ptc X0(Activity activity, vwc vwcVar, l0 l0Var) {
        ptc ptcVar = new ptc(activity, this.a, 0, true, vwcVar, l0Var, null, this.K0);
        ptcVar.j3.r = false;
        ptcVar.z1();
        ptcVar.setNestedScrollingEnabled(false);
        ptcVar.setOverScrollMode(2);
        ptcVar.setItemAnimator(null);
        return ptcVar;
    }

    public final void Y0(boolean z) {
        k09.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        v28.f(this.a).n(this, v28.g4);
        cn.x1(this.f2.d);
        super.dismiss();
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        mc mcVar = this.Y1;
        if (!mcVar.b || this.X1) {
            super.onBackPressed();
        } else {
            if (this.k2) {
                return;
            }
            cn.x1(this.f2.d);
            mcVar.b(0, true);
        }
    }

    @Override // az7, h01, android.app.Dialog
    public final void show() {
        super.show();
        v28.f(this.a).b(this, v28.g4);
    }
}
