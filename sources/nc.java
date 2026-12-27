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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nc extends lz7 implements a38 {
    public final qc V1;
    public final d69 W1;
    public final boolean X1;
    public final mc Y1;
    public final cee Z1;
    public final cee a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final q04 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final z71 i2;
    public TL_agent.agentProvider j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ic] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nc(Activity activity, int i, d69 d69Var, krd krdVar) {
        super(activity, r8, krdVar);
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
        this.W1 = d69Var;
        final byte b2 = 1;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, qo6.M0(2131754283, null), null);
        this.c2 = W0(activity, qo6.M0(2131754289, null), new View.OnClickListener(this) { // from class: ic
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
        textView.setTextColor(ord.u0(ord.F6, this.K0));
        textView.setText(qo6.M0(2131754288, null));
        frameLayout.addView(textView, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(ord.u0(ord.j7, this.K0));
        textView2.setText(qo6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, tzg.d(-2, -2.0f, (qo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        q04 q04Var = new q04(activity, "", true, false, -1, krdVar);
        this.f2 = q04Var;
        p04 p04Var = q04Var.d;
        p04Var.setInputType(655361);
        p04Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(ord.u0(ord.B6, this.K0));
        textView3.setText(qo6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
        textView3.setPadding(an.M(21.0f), an.M(15.0f), an.M(21.0f), an.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        q04Var.addView(textView3, tzg.e(-1, -2, 48));
        q04Var.d(new jc(this, b));
        p04Var.addTextChangedListener(new lc(this));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        this.i2 = z71Var;
        z71Var.setOnClickListener(new View.OnClickListener(this) { // from class: ic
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
        frameLayout2.addView(z71Var, tzg.d(-1, 48.0f, e38.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        cee X0 = X0(activity, new jhe(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(lce.m(ncVar.b2));
                            arrayList.add(lce.v(qo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                lce M = lce.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(lce.p(6));
                            }
                            arrayList.add(lce.E(qo6.M0(2131754264, null)));
                            arrayList.add(lce.F(an.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(lce.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            lce M2 = lce.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(lce.E(null));
                            arrayList.add(lce.k(ncVar.d2));
                            arrayList.add(lce.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(lce.E(qo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(lce.E(an.S2(qo6.M0(2131754287, null), -1, 0, new aj2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(lce.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        cee X02 = X0(activity, new jhe(this) { // from class: kc
            public final /* synthetic */ nc b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                nc ncVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        qc qcVar = ncVar.V1;
                        if (qcVar != null) {
                            ArrayList arrayList2 = qcVar.b;
                            arrayList.add(lce.m(ncVar.b2));
                            arrayList.add(lce.v(qo6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = gd.b;
                                lce M = lce.M(gd.class);
                                M.d = 1;
                                M.H = agentprovider;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(lce.p(6));
                            }
                            arrayList.add(lce.E(qo6.M0(2131754264, null)));
                            arrayList.add(lce.F(an.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (ncVar.V1 != null && ncVar.j2 != null) {
                            arrayList.add(lce.m(ncVar.c2));
                            TL_agent.agentProvider agentprovider2 = ncVar.j2;
                            int i4 = gd.b;
                            lce M2 = lce.M(gd.class);
                            M2.d = 0;
                            M2.H = agentprovider2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(lce.E(null));
                            arrayList.add(lce.k(ncVar.d2));
                            arrayList.add(lce.k(ncVar.f2));
                            if (TextUtils.isEmpty(ncVar.j2.key_url)) {
                                arrayList.add(lce.E(qo6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(lce.E(an.S2(qo6.M0(2131754287, null), -1, 0, new aj2(ncVar, ncVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(lce.m(ncVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        mcVar.addView(X0, tzg.e(-1, -2, 48));
        mcVar.addView(X02, tzg.e(-1, -2, 48));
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
        String M0 = qo6.M0(2131754281, null);
        z71 z71Var = this.i2;
        z71Var.i(M0, true, true);
        z71Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, b);
        qc qcVar = this.V1;
        qcVar.getClass();
        pvc pvcVar = new pvc();
        pvcVar.provider = str;
        pvcVar.key = trim;
        ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(pvcVar, new oc((byte) 0), new vi2(qcVar, x0Var, b));
    }

    public final FrameLayout W0(Activity activity, String str, ic icVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (icVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(ord.d0(ord.u0(ord.c6, this.K0), 1, -1));
            imageView.setOnClickListener(icVar);
            m6h.a(imageView);
            frameLayout.addView(imageView, tzg.d(48, 48.0f, (qo6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(ord.u0(ord.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 23, icVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(an.M(56.0f));
        return frameLayout;
    }

    public final cee X0(Activity activity, jhe jheVar, l0 l0Var) {
        cee ceeVar = new cee(activity, this.a, 0, true, jheVar, l0Var, null, this.K0);
        ceeVar.j3.r = false;
        ceeVar.z1();
        ceeVar.setNestedScrollingEnabled(false);
        ceeVar.setOverScrollMode(2);
        ceeVar.setItemAnimator(null);
        return ceeVar;
    }

    public final void Y0(boolean z) {
        g19.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        e38.f(this.a).n(this, e38.g4);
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

    @Override // lz7, d01, android.app.Dialog
    public final void show() {
        super.show();
        e38.f(this.a).b(this, e38.g4);
    }
}
