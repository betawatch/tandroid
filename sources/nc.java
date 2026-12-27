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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nc extends xy7 implements m28 {
    public final qc V1;
    public final e59 W1;
    public final boolean X1;
    public final mc Y1;
    public final qce Z1;
    public final qce a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final p04 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final y71 i2;
    public TL_agent.agentProvider j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ic] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nc(Activity activity, int i, e59 e59Var, bqd bqdVar) {
        super(activity, r8, bqdVar);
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
        this.W1 = e59Var;
        final byte b2 = 1;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, oo6.M0(2131754283, null), null);
        this.c2 = W0(activity, oo6.M0(2131754289, null), new View.OnClickListener(this) { // from class: ic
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
                            an.x1(ncVar.f2.d);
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
        textView.setTypeface(an.o());
        textView.setTextColor(fqd.u0(fqd.F6, this.K0));
        textView.setText(oo6.M0(2131754288, null));
        frameLayout.addView(textView, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(fqd.u0(fqd.j7, this.K0));
        textView2.setText(oo6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, hyg.d(-2, -2.0f, (oo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        p04 p04Var = new p04(activity, "", true, false, -1, bqdVar);
        this.f2 = p04Var;
        o04 o04Var = p04Var.d;
        o04Var.setInputType(655361);
        o04Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(fqd.u0(fqd.B6, this.K0));
        textView3.setText(oo6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView3.setPadding(an.M(21.0f), an.M(15.0f), an.M(21.0f), an.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        p04Var.addView(textView3, hyg.e(-1, -2, 48));
        p04Var.d(new jc(this, b));
        o04Var.addTextChangedListener(new lc(this));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        this.i2 = y71Var;
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic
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
                            an.x1(ncVar.f2.d);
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
        frameLayout2.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        qce X0 = X0(activity, new xfe(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(zae.m(ncVar.b2));
                            arrayList.add(zae.v(oo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                zae M = zae.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(zae.p(6));
                            }
                            arrayList.add(zae.E(oo6.M0(2131754264, null)));
                            arrayList.add(zae.F(an.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(zae.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            zae M2 = zae.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(zae.E(null));
                            arrayList.add(zae.k(ncVar.d2));
                            arrayList.add(zae.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(zae.E(oo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(zae.E(an.S2(oo6.M0(2131754287, null), -1, 0, new zi2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(zae.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        qce X02 = X0(activity, new xfe(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(zae.m(ncVar.b2));
                            arrayList.add(zae.v(oo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                zae M = zae.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(zae.p(6));
                            }
                            arrayList.add(zae.E(oo6.M0(2131754264, null)));
                            arrayList.add(zae.F(an.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(zae.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            zae M2 = zae.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(zae.E(null));
                            arrayList.add(zae.k(ncVar.d2));
                            arrayList.add(zae.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(zae.E(oo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(zae.E(an.S2(oo6.M0(2131754287, null), -1, 0, new zi2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(zae.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        mcVar.addView(X0, hyg.e(-1, -2, 48));
        mcVar.addView(X02, hyg.e(-1, -2, 48));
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
        String M0 = oo6.M0(2131754281, null);
        y71 y71Var = this.i2;
        y71Var.i(M0, true, true);
        y71Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, b);
        qc qcVar = this.V1;
        qcVar.getClass();
        huc hucVar = new huc();
        hucVar.provider = str;
        hucVar.key = trim;
        ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(hucVar, new oc((byte) 0), new ui2(qcVar, x0Var, b));
    }

    public final FrameLayout W0(Activity activity, String str, ic icVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (icVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(fqd.d0(fqd.u0(fqd.c6, this.K0), 1, -1));
            imageView.setOnClickListener(icVar);
            y4h.a(imageView);
            frameLayout.addView(imageView, hyg.d(48, 48.0f, (oo6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(fqd.u0(fqd.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, hyg.d(-1, -2.0f, 23, icVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(an.M(56.0f));
        return frameLayout;
    }

    public final qce X0(Activity activity, xfe xfeVar, l0 l0Var) {
        qce qceVar = new qce(activity, this.a, 0, true, xfeVar, l0Var, null, this.K0);
        qceVar.j3.r = false;
        qceVar.z1();
        qceVar.setNestedScrollingEnabled(false);
        qceVar.setOverScrollMode(2);
        qceVar.setItemAnimator(null);
        return qceVar;
    }

    public final void Y0(boolean z) {
        g09.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        q28.f(this.a).n(this, q28.g4);
        an.x1(this.f2.d);
        super.dismiss();
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        mc mcVar = this.Y1;
        if (!mcVar.b || this.X1) {
            super.onBackPressed();
        } else {
            if (this.k2) {
                return;
            }
            an.x1(this.f2.d);
            mcVar.b(0, true);
        }
    }

    @Override // xy7, d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.f(this.a).b(this, q28.g4);
    }
}
