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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lc extends qm7 implements fq7 {
    public final oc V1;
    public final dr8 W1;
    public final boolean X1;
    public final kc Y1;
    public final ogf Z1;
    public final ogf a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final qu3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final e61 i2;
    public yfd j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [hc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lc(Activity activity, int i, dr8 dr8Var, ave aveVar) {
        super(activity, r8, aveVar);
        kc kcVar = new kc(activity);
        byte b = 2;
        View[] viewArr = new View[2];
        kcVar.a = viewArr;
        this.Y1 = kcVar;
        this.a = i;
        oc c = oc.c(i);
        this.V1 = c;
        this.j2 = null;
        final byte b2 = 0;
        this.X1 = false;
        this.W1 = dr8Var;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, md6.M0(2131754283, null), null);
        this.c2 = W0(activity, md6.M0(2131754289, null), new View.OnClickListener(this) { // from class: hc
            public final /* synthetic */ lc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                lc lcVar = this.b;
                switch (b3) {
                    case 0:
                        if (!lcVar.k2) {
                            pm.x1(lcVar.f2.d);
                            lcVar.Y1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        lcVar.V0();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d2 = frameLayout;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(eve.u0(eve.F6, this.K0));
        textView.setText(md6.M0(2131754288, null));
        frameLayout.addView(textView, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(eve.u0(eve.j7, this.K0));
        textView2.setText(md6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        qu3 qu3Var = new qu3(activity, "", true, false, -1, aveVar);
        this.f2 = qu3Var;
        pu3 pu3Var = qu3Var.d;
        pu3Var.setInputType(655361);
        pu3Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(eve.u0(eve.B6, this.K0));
        textView3.setText(md6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((md6.a0 ? 5 : 3) | 48);
        textView3.setPadding(pm.M(21.0f), pm.M(15.0f), pm.M(21.0f), pm.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        qu3Var.addView(textView3, f2i.e(-1, -2, 48));
        qu3Var.d(new ic(this, (byte) 0));
        pu3Var.addTextChangedListener(new u(this, b));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        final byte b3 = 1;
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        this.i2 = e61Var;
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: hc
            public final /* synthetic */ lc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                lc lcVar = this.b;
                switch (b32) {
                    case 0:
                        if (!lcVar.k2) {
                            pm.x1(lcVar.f2.d);
                            lcVar.Y1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        lcVar.V0();
                        break;
                }
            }
        });
        frameLayout2.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        ogf X0 = X0(activity, new qjf(this) { // from class: jc
            public final /* synthetic */ lc b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b4 = b2;
                lc lcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        oc ocVar = lcVar.V1;
                        if (ocVar != null) {
                            ArrayList arrayList2 = (ArrayList) ocVar.g;
                            arrayList.add(zef.m(lcVar.b2));
                            arrayList.add(zef.v(md6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                yfd yfdVar = (yfd) arrayList2.get(i2);
                                int i3 = ed.b;
                                zef M = zef.M(ed.class);
                                M.d = 1;
                                M.H = yfdVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(zef.p(6));
                            }
                            arrayList.add(zef.E(md6.M0(2131754264, null)));
                            arrayList.add(zef.F(pm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (lcVar.V1 != null && lcVar.j2 != null) {
                            arrayList.add(zef.m(lcVar.c2));
                            yfd yfdVar2 = lcVar.j2;
                            int i4 = ed.b;
                            zef M2 = zef.M(ed.class);
                            M2.d = 0;
                            M2.H = yfdVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(zef.E(null));
                            arrayList.add(zef.k(lcVar.d2));
                            arrayList.add(zef.k(lcVar.f2));
                            if (TextUtils.isEmpty(lcVar.j2.key_url)) {
                                arrayList.add(zef.E(md6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(zef.E(pm.S2(md6.M0(2131754287, null), -1, 0, new he2(lcVar, lcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(zef.m(lcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        final byte b4 = 1;
        ogf X02 = X0(activity, new qjf(this) { // from class: jc
            public final /* synthetic */ lc b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b42 = b4;
                lc lcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b42) {
                    case 0:
                        oc ocVar = lcVar.V1;
                        if (ocVar != null) {
                            ArrayList arrayList2 = (ArrayList) ocVar.g;
                            arrayList.add(zef.m(lcVar.b2));
                            arrayList.add(zef.v(md6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                yfd yfdVar = (yfd) arrayList2.get(i2);
                                int i3 = ed.b;
                                zef M = zef.M(ed.class);
                                M.d = 1;
                                M.H = yfdVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(zef.p(6));
                            }
                            arrayList.add(zef.E(md6.M0(2131754264, null)));
                            arrayList.add(zef.F(pm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (lcVar.V1 != null && lcVar.j2 != null) {
                            arrayList.add(zef.m(lcVar.c2));
                            yfd yfdVar2 = lcVar.j2;
                            int i4 = ed.b;
                            zef M2 = zef.M(ed.class);
                            M2.d = 0;
                            M2.H = yfdVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(zef.E(null));
                            arrayList.add(zef.k(lcVar.d2));
                            arrayList.add(zef.k(lcVar.f2));
                            if (TextUtils.isEmpty(lcVar.j2.key_url)) {
                                arrayList.add(zef.E(md6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(zef.E(pm.S2(md6.M0(2131754287, null), -1, 0, new he2(lcVar, lcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(zef.m(lcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        kcVar.addView(X0, f2i.e(-1, -2, 48));
        kcVar.addView(X02, f2i.e(-1, -2, 48));
        kcVar.a();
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
        String M0 = md6.M0(2131754281, null);
        e61 e61Var = this.i2;
        e61Var.i(M0, true, true);
        e61Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, (byte) 1);
        oc ocVar = this.V1;
        ocVar.getClass();
        wzd wzdVar = new wzd();
        wzdVar.provider = str;
        wzdVar.key = trim;
        ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(wzdVar, new mc((byte) 0), new de2(ocVar, x0Var, (byte) 1));
    }

    public final FrameLayout W0(Activity activity, String str, hc hcVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (hcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(eve.d0(eve.u0(eve.c6, this.K0), 1, -1));
            imageView.setOnClickListener(hcVar);
            bai.a(imageView);
            frameLayout.addView(imageView, f2i.d(48, 48.0f, (md6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(eve.u0(eve.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, f2i.d(-1, -2.0f, 23, hcVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(pm.M(56.0f));
        return frameLayout;
    }

    public final ogf X0(Activity activity, qjf qjfVar, l0 l0Var) {
        ogf ogfVar = new ogf(activity, this.a, 0, true, qjfVar, l0Var, null, this.K0);
        ogfVar.j3.r = false;
        ogfVar.z1();
        ogfVar.setNestedScrollingEnabled(false);
        ogfVar.setOverScrollMode(2);
        ogfVar.setItemAnimator(null);
        return ogfVar;
    }

    public final void Y0(boolean z) {
        qm8.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        jq7.f(this.a).n(this, jq7.g4);
        pm.x1(this.f2.d);
        super.dismiss();
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        kc kcVar = this.Y1;
        if (!kcVar.b || this.X1) {
            super.onBackPressed();
        } else {
            if (this.k2) {
                return;
            }
            pm.x1(this.f2.d);
            kcVar.b(0, true);
        }
    }

    @Override // qm7, ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.f(this.a).b(this, jq7.g4);
    }
}
