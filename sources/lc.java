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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lc extends ep7 implements ss7 {
    public final oc V1;
    public final gu8 W1;
    public final boolean X1;
    public final kc Y1;
    public final pgf Z1;
    public final pgf a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final zv3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final k61 i2;
    public vfd j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [hc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lc(Activity activity, int i, gu8 gu8Var, wue wueVar) {
        super(activity, r8, wueVar);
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
        this.W1 = gu8Var;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, rf6.M0(2131754283, null), null);
        this.c2 = W0(activity, rf6.M0(2131754289, null), new View.OnClickListener(this) { // from class: hc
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
        textView.setTextColor(ave.u0(ave.F6, this.K0));
        textView.setText(rf6.M0(2131754288, null));
        frameLayout.addView(textView, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(ave.u0(ave.j7, this.K0));
        textView2.setText(rf6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, g2i.d(-2, -2.0f, (rf6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        zv3 zv3Var = new zv3(activity, "", true, false, -1, wueVar);
        this.f2 = zv3Var;
        yv3 yv3Var = zv3Var.d;
        yv3Var.setInputType(655361);
        yv3Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(ave.u0(ave.B6, this.K0));
        textView3.setText(rf6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((rf6.a0 ? 5 : 3) | 48);
        textView3.setPadding(pm.M(21.0f), pm.M(15.0f), pm.M(21.0f), pm.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        zv3Var.addView(textView3, g2i.e(-1, -2, 48));
        zv3Var.d(new ic(this, (byte) 0));
        yv3Var.addTextChangedListener(new u(this, b));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        final byte b3 = 1;
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        this.i2 = k61Var;
        k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: hc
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
        frameLayout2.addView(k61Var, g2i.d(-1, 48.0f, ws7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        pgf X0 = X0(activity, new rjf(this) { // from class: jc
            public final /* synthetic */ lc b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b4 = b2;
                lc lcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        oc ocVar = lcVar.V1;
                        if (ocVar != null) {
                            ArrayList arrayList2 = (ArrayList) ocVar.g;
                            arrayList.add(aff.m(lcVar.b2));
                            arrayList.add(aff.v(rf6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                vfd vfdVar = (vfd) arrayList2.get(i2);
                                int i3 = ed.b;
                                aff M = aff.M(ed.class);
                                M.d = 1;
                                M.H = vfdVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(aff.p(6));
                            }
                            arrayList.add(aff.E(rf6.M0(2131754264, null)));
                            arrayList.add(aff.F(pm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (lcVar.V1 != null && lcVar.j2 != null) {
                            arrayList.add(aff.m(lcVar.c2));
                            vfd vfdVar2 = lcVar.j2;
                            int i4 = ed.b;
                            aff M2 = aff.M(ed.class);
                            M2.d = 0;
                            M2.H = vfdVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(aff.E(null));
                            arrayList.add(aff.k(lcVar.d2));
                            arrayList.add(aff.k(lcVar.f2));
                            if (TextUtils.isEmpty(lcVar.j2.key_url)) {
                                arrayList.add(aff.E(rf6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(aff.E(pm.S2(rf6.M0(2131754287, null), -1, 0, new cf2(lcVar, lcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(aff.m(lcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        final byte b4 = 1;
        pgf X02 = X0(activity, new rjf(this) { // from class: jc
            public final /* synthetic */ lc b;

            {
                this.b = this;
            }

            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b42 = b4;
                lc lcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b42) {
                    case 0:
                        oc ocVar = lcVar.V1;
                        if (ocVar != null) {
                            ArrayList arrayList2 = (ArrayList) ocVar.g;
                            arrayList.add(aff.m(lcVar.b2));
                            arrayList.add(aff.v(rf6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                vfd vfdVar = (vfd) arrayList2.get(i2);
                                int i3 = ed.b;
                                aff M = aff.M(ed.class);
                                M.d = 1;
                                M.H = vfdVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(aff.p(6));
                            }
                            arrayList.add(aff.E(rf6.M0(2131754264, null)));
                            arrayList.add(aff.F(pm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (lcVar.V1 != null && lcVar.j2 != null) {
                            arrayList.add(aff.m(lcVar.c2));
                            vfd vfdVar2 = lcVar.j2;
                            int i4 = ed.b;
                            aff M2 = aff.M(ed.class);
                            M2.d = 0;
                            M2.H = vfdVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(aff.E(null));
                            arrayList.add(aff.k(lcVar.d2));
                            arrayList.add(aff.k(lcVar.f2));
                            if (TextUtils.isEmpty(lcVar.j2.key_url)) {
                                arrayList.add(aff.E(rf6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(aff.E(pm.S2(rf6.M0(2131754287, null), -1, 0, new cf2(lcVar, lcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(aff.m(lcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        kcVar.addView(X0, g2i.e(-1, -2, 48));
        kcVar.addView(X02, g2i.e(-1, -2, 48));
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
        String M0 = rf6.M0(2131754281, null);
        k61 k61Var = this.i2;
        k61Var.i(M0, true, true);
        k61Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, (byte) 1);
        oc ocVar = this.V1;
        ocVar.getClass();
        rzd rzdVar = new rzd();
        rzdVar.provider = str;
        rzdVar.key = trim;
        ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(rzdVar, new mc((byte) 0), new ye2(ocVar, x0Var, (byte) 1));
    }

    public final FrameLayout W0(Activity activity, String str, hc hcVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (hcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(ave.d0(ave.u0(ave.c6, this.K0), 1, -1));
            imageView.setOnClickListener(hcVar);
            u8i.a(imageView);
            frameLayout.addView(imageView, g2i.d(48, 48.0f, (rf6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(ave.u0(ave.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 23, hcVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(pm.M(56.0f));
        return frameLayout;
    }

    public final pgf X0(Activity activity, rjf rjfVar, l0 l0Var) {
        pgf pgfVar = new pgf(activity, this.a, 0, true, rjfVar, l0Var, null, this.K0);
        pgfVar.j3.r = false;
        pgfVar.z1();
        pgfVar.setNestedScrollingEnabled(false);
        pgfVar.setOverScrollMode(2);
        pgfVar.setItemAnimator(null);
        return pgfVar;
    }

    public final void Y0(boolean z) {
        qp8.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        ws7.f(this.a).n(this, ws7.g4);
        pm.x1(this.f2.d);
        super.dismiss();
    }

    @Override // sy0, android.app.Dialog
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

    @Override // ep7, sy0, android.app.Dialog
    public final void show() {
        super.show();
        ws7.f(this.a).b(this, ws7.g4);
    }
}
