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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nc extends oz7 implements f38 {
    public final qc V1;
    public final i69 W1;
    public final boolean X1;
    public final mc Y1;
    public final yuc Z1;
    public final yuc a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final v04 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final f81 i2;
    public TL_agent.agentProvider j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ic] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nc(Activity activity, int i, i69 i69Var, h8c h8cVar) {
        super(activity, r8, h8cVar);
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
        this.W1 = i69Var;
        final byte b2 = 1;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, xo6.M0(2131754283, null), null);
        this.c2 = W0(activity, xo6.M0(2131754289, null), new View.OnClickListener(this) { // from class: ic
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
        textView.setTextColor(l8c.u0(l8c.F6, this.K0));
        textView.setText(xo6.M0(2131754288, null));
        frameLayout.addView(textView, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(l8c.u0(l8c.j7, this.K0));
        textView2.setText(xo6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, mgf.d(-2, -2.0f, (xo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        v04 v04Var = new v04(activity, "", true, false, -1, h8cVar);
        this.f2 = v04Var;
        u04 u04Var = v04Var.d;
        u04Var.setInputType(655361);
        u04Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(l8c.u0(l8c.B6, this.K0));
        textView3.setText(xo6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView3.setPadding(cn.M(21.0f), cn.M(15.0f), cn.M(21.0f), cn.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        v04Var.addView(textView3, mgf.e(-1, -2, 48));
        v04Var.d(new jc(this, b));
        u04Var.addTextChangedListener(new lc(this));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        this.i2 = f81Var;
        f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic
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
        frameLayout2.addView(f81Var, mgf.d(-1, 48.0f, j38.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        yuc X0 = X0(activity, new dyc(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(htc.m(ncVar.b2));
                            arrayList.add(htc.v(xo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                htc M = htc.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(htc.p(6));
                            }
                            arrayList.add(htc.E(xo6.M0(2131754264, null)));
                            arrayList.add(htc.F(cn.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(htc.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            htc M2 = htc.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(htc.E(null));
                            arrayList.add(htc.k(ncVar.d2));
                            arrayList.add(htc.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(htc.E(xo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(htc.E(cn.R2(xo6.M0(2131754287, null), -1, 0, new jj2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(htc.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        yuc X02 = X0(activity, new dyc(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(htc.m(ncVar.b2));
                            arrayList.add(htc.v(xo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                htc M = htc.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(htc.p(6));
                            }
                            arrayList.add(htc.E(xo6.M0(2131754264, null)));
                            arrayList.add(htc.F(cn.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(htc.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            htc M2 = htc.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(htc.E(null));
                            arrayList.add(htc.k(ncVar.d2));
                            arrayList.add(htc.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(htc.E(xo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(htc.E(cn.R2(xo6.M0(2131754287, null), -1, 0, new jj2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(htc.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        mcVar.addView(X0, mgf.e(-1, -2, 48));
        mcVar.addView(X02, mgf.e(-1, -2, 48));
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
        String M0 = xo6.M0(2131754281, null);
        f81 f81Var = this.i2;
        f81Var.i(M0, true, true);
        f81Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, b);
        qc qcVar = this.V1;
        qcVar.getClass();
        TLMethod_agent_connect tLMethod_agent_connect = new TLMethod_agent_connect();
        tLMethod_agent_connect.provider = str;
        tLMethod_agent_connect.key = trim;
        ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_connect, new oc((byte) 0), new ej2(qcVar, x0Var, b));
    }

    public final FrameLayout W0(Activity activity, String str, ic icVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (icVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(l8c.d0(l8c.u0(l8c.c6, this.K0), 1, -1));
            imageView.setOnClickListener(icVar);
            anf.a(imageView);
            frameLayout.addView(imageView, mgf.d(48, 48.0f, (xo6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(l8c.u0(l8c.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 23, icVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(cn.M(56.0f));
        return frameLayout;
    }

    public final yuc X0(Activity activity, dyc dycVar, l0 l0Var) {
        yuc yucVar = new yuc(activity, this.a, 0, true, dycVar, l0Var, null, this.K0);
        yucVar.j3.r = false;
        yucVar.z1();
        yucVar.setNestedScrollingEnabled(false);
        yucVar.setOverScrollMode(2);
        yucVar.setItemAnimator(null);
        return yucVar;
    }

    public final void Y0(boolean z) {
        j19.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        j38.f(this.a).n(this, j38.g4);
        cn.x1(this.f2.d);
        super.dismiss();
    }

    @Override // i01, android.app.Dialog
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

    @Override // oz7, i01, android.app.Dialog
    public final void show() {
        super.show();
        j38.f(this.a).b(this, j38.g4);
    }
}
