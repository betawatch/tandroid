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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kc extends kt7 implements ax7 {
    public final nc V1;
    public final hz8 W1;
    public final boolean X1;
    public final jc Y1;
    public final l8f Z1;
    public final l8f a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final qx3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final w61 i2;
    public t7d j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [gc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kc(Activity activity, int i, hz8 hz8Var, ule uleVar) {
        super(activity, r8, uleVar);
        jc jcVar = new jc(activity);
        byte b = 2;
        View[] viewArr = new View[2];
        jcVar.a = viewArr;
        this.Y1 = jcVar;
        this.a = i;
        nc c = nc.c(i);
        this.V1 = c;
        this.j2 = null;
        final byte b2 = 0;
        this.X1 = false;
        this.W1 = hz8Var;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, fj6.M0(2131754283, null), null);
        this.c2 = W0(activity, fj6.M0(2131754289, null), new View.OnClickListener(this) { // from class: gc
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                kc kcVar = this.b;
                switch (b3) {
                    case 0:
                        if (!kcVar.k2) {
                            nm.x1(kcVar.f2.d);
                            kcVar.Y1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        kcVar.V0();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d2 = frameLayout;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        textView.setTextColor(yle.u0(yle.F6, this.K0));
        textView.setText(fj6.M0(2131754288, null));
        frameLayout.addView(textView, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(yle.u0(yle.j7, this.K0));
        textView2.setText(fj6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, euh.d(-2, -2.0f, (fj6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        qx3 qx3Var = new qx3(activity, "", true, false, -1, uleVar);
        this.f2 = qx3Var;
        px3 px3Var = qx3Var.d;
        px3Var.setInputType(655361);
        px3Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(yle.u0(yle.B6, this.K0));
        textView3.setText(fj6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView3.setPadding(nm.M(21.0f), nm.M(15.0f), nm.M(21.0f), nm.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        qx3Var.addView(textView3, euh.e(-1, -2, 48));
        qx3Var.d(new hc(this, (byte) 0));
        px3Var.addTextChangedListener(new u(this, b));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        final byte b3 = 1;
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        this.i2 = w61Var;
        w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: gc
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                kc kcVar = this.b;
                switch (b32) {
                    case 0:
                        if (!kcVar.k2) {
                            nm.x1(kcVar.f2.d);
                            kcVar.Y1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        kcVar.V0();
                        break;
                }
            }
        });
        frameLayout2.addView(w61Var, euh.d(-1, 48.0f, ex7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        l8f X0 = X0(activity, new nbf(this) { // from class: ic
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b4 = b2;
                kc kcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        nc ncVar = kcVar.V1;
                        if (ncVar != null) {
                            ArrayList arrayList2 = ncVar.b;
                            arrayList.add(v6f.m(kcVar.b2));
                            arrayList.add(v6f.v(fj6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                t7d t7dVar = (t7d) arrayList2.get(i2);
                                int i3 = cd.b;
                                v6f M = v6f.M(cd.class);
                                M.d = 1;
                                M.H = t7dVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(v6f.p(6));
                            }
                            arrayList.add(v6f.E(fj6.M0(2131754264, null)));
                            arrayList.add(v6f.F(nm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (kcVar.V1 != null && kcVar.j2 != null) {
                            arrayList.add(v6f.m(kcVar.c2));
                            t7d t7dVar2 = kcVar.j2;
                            int i4 = cd.b;
                            v6f M2 = v6f.M(cd.class);
                            M2.d = 0;
                            M2.H = t7dVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(v6f.E(null));
                            arrayList.add(v6f.k(kcVar.d2));
                            arrayList.add(v6f.k(kcVar.f2));
                            if (TextUtils.isEmpty(kcVar.j2.key_url)) {
                                arrayList.add(v6f.E(fj6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(v6f.E(nm.S2(fj6.M0(2131754287, null), -1, 0, new pg2(kcVar, kcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(v6f.m(kcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        final byte b4 = 1;
        l8f X02 = X0(activity, new nbf(this) { // from class: ic
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b42 = b4;
                kc kcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b42) {
                    case 0:
                        nc ncVar = kcVar.V1;
                        if (ncVar != null) {
                            ArrayList arrayList2 = ncVar.b;
                            arrayList.add(v6f.m(kcVar.b2));
                            arrayList.add(v6f.v(fj6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                t7d t7dVar = (t7d) arrayList2.get(i2);
                                int i3 = cd.b;
                                v6f M = v6f.M(cd.class);
                                M.d = 1;
                                M.H = t7dVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(v6f.p(6));
                            }
                            arrayList.add(v6f.E(fj6.M0(2131754264, null)));
                            arrayList.add(v6f.F(nm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (kcVar.V1 != null && kcVar.j2 != null) {
                            arrayList.add(v6f.m(kcVar.c2));
                            t7d t7dVar2 = kcVar.j2;
                            int i4 = cd.b;
                            v6f M2 = v6f.M(cd.class);
                            M2.d = 0;
                            M2.H = t7dVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(v6f.E(null));
                            arrayList.add(v6f.k(kcVar.d2));
                            arrayList.add(v6f.k(kcVar.f2));
                            if (TextUtils.isEmpty(kcVar.j2.key_url)) {
                                arrayList.add(v6f.E(fj6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(v6f.E(nm.S2(fj6.M0(2131754287, null), -1, 0, new pg2(kcVar, kcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(v6f.m(kcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        jcVar.addView(X0, euh.e(-1, -2, 48));
        jcVar.addView(X02, euh.e(-1, -2, 48));
        jcVar.a();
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
        this.k2 = true;
        String M0 = fj6.M0(2131754281, null);
        w61 w61Var = this.i2;
        w61Var.i(M0, true, true);
        w61Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, (byte) 1);
        nc ncVar = this.V1;
        ncVar.getClass();
        pqd pqdVar = new pqd();
        pqdVar.provider = str;
        pqdVar.key = trim;
        ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(pqdVar, new lc((byte) 0), new kg2(ncVar, x0Var, (byte) 1));
    }

    public final FrameLayout W0(Activity activity, String str, gc gcVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (gcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(yle.d0(yle.u0(yle.c6, this.K0), 1, -1));
            imageView.setOnClickListener(gcVar);
            u0i.a(imageView);
            frameLayout.addView(imageView, euh.d(48, 48.0f, (fj6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setTextColor(yle.u0(yle.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, euh.d(-1, -2.0f, 23, gcVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(nm.M(56.0f));
        return frameLayout;
    }

    public final l8f X0(Activity activity, nbf nbfVar, l0 l0Var) {
        l8f l8fVar = new l8f(activity, this.a, 0, true, nbfVar, l0Var, null, this.K0);
        l8fVar.j3.r = false;
        l8fVar.z1();
        l8fVar.setNestedScrollingEnabled(false);
        l8fVar.setOverScrollMode(2);
        l8fVar.setItemAnimator(null);
        return l8fVar;
    }

    public final void Y0(boolean z) {
        nu8.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.g4);
        nm.x1(this.f2.d);
        super.dismiss();
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        jc jcVar = this.Y1;
        if (!jcVar.b || this.X1) {
            super.onBackPressed();
        } else {
            if (this.k2) {
                return;
            }
            nm.x1(this.f2.d);
            jcVar.b(0, true);
        }
    }

    @Override // kt7, dz0, android.app.Dialog
    public final void show() {
        super.show();
        ex7.f(this.a).b(this, ex7.g4);
    }
}
