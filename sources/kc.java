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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kc extends fs7 implements uv7 {
    public final nc V1;
    public final px8 W1;
    public final boolean X1;
    public final jc Y1;
    public final t4f Z1;
    public final t4f a2;
    public final FrameLayout b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final TextView e2;
    public final px3 f2;
    public final TextView g2;
    public final FrameLayout h2;
    public final v61 i2;
    public z4d j2;
    public boolean k2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [gc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kc(Activity activity, int i, px8 px8Var, wie wieVar) {
        super(activity, r8, wieVar);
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
        this.W1 = px8Var;
        this.R0 = true;
        this.S0 = true;
        this.b2 = W0(activity, ki6.M0(2131754283, null), null);
        this.c2 = W0(activity, ki6.M0(2131754289, null), new View.OnClickListener(this) { // from class: gc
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
        textView.setTextColor(aje.u0(aje.F6, this.K0));
        textView.setText(ki6.M0(2131754288, null));
        frameLayout.addView(textView, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.e2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(aje.u0(aje.j7, this.K0));
        textView2.setText(ki6.M0(2131754286, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        px3 px3Var = new px3(activity, "", true, false, -1, wieVar);
        this.f2 = px3Var;
        ox3 ox3Var = px3Var.d;
        ox3Var.setInputType(655361);
        ox3Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.g2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(aje.u0(aje.B6, this.K0));
        textView3.setText(ki6.M0(2131754285, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView3.setPadding(nm.M(21.0f), nm.M(15.0f), nm.M(21.0f), nm.M(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        px3Var.addView(textView3, nqh.e(-1, -2, 48));
        px3Var.d(new hc(this, (byte) 0));
        ox3Var.addTextChangedListener(new u(this, b));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.h2 = frameLayout2;
        final byte b3 = 1;
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        this.i2 = v61Var;
        v61Var.setOnClickListener(new View.OnClickListener(this) { // from class: gc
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
        frameLayout2.addView(v61Var, nqh.d(-1, 48.0f, yv7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        t4f X0 = X0(activity, new w7f(this) { // from class: ic
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // w7f
            public final void a(Object obj, Object obj2) {
                byte b4 = b2;
                kc kcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        nc ncVar = kcVar.V1;
                        if (ncVar != null) {
                            ArrayList arrayList2 = ncVar.b;
                            arrayList.add(d3f.m(kcVar.b2));
                            arrayList.add(d3f.v(ki6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                z4d z4dVar = (z4d) arrayList2.get(i2);
                                int i3 = cd.b;
                                d3f M = d3f.M(cd.class);
                                M.d = 1;
                                M.H = z4dVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(d3f.p(6));
                            }
                            arrayList.add(d3f.E(ki6.M0(2131754264, null)));
                            arrayList.add(d3f.F(nm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (kcVar.V1 != null && kcVar.j2 != null) {
                            arrayList.add(d3f.m(kcVar.c2));
                            z4d z4dVar2 = kcVar.j2;
                            int i4 = cd.b;
                            d3f M2 = d3f.M(cd.class);
                            M2.d = 0;
                            M2.H = z4dVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(d3f.E(null));
                            arrayList.add(d3f.k(kcVar.d2));
                            arrayList.add(d3f.k(kcVar.f2));
                            if (TextUtils.isEmpty(kcVar.j2.key_url)) {
                                arrayList.add(d3f.E(ki6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(d3f.E(nm.S2(ki6.M0(2131754287, null), -1, 0, new og2(kcVar, kcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(d3f.m(kcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, new l0(this, (byte) 8));
        this.Z1 = X0;
        final byte b4 = 1;
        t4f X02 = X0(activity, new w7f(this) { // from class: ic
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // w7f
            public final void a(Object obj, Object obj2) {
                byte b42 = b4;
                kc kcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b42) {
                    case 0:
                        nc ncVar = kcVar.V1;
                        if (ncVar != null) {
                            ArrayList arrayList2 = ncVar.b;
                            arrayList.add(d3f.m(kcVar.b2));
                            arrayList.add(d3f.v(ki6.M0(2131754265, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                z4d z4dVar = (z4d) arrayList2.get(i2);
                                int i3 = cd.b;
                                d3f M = d3f.M(cd.class);
                                M.d = 1;
                                M.H = z4dVar;
                                M.A = 1;
                                arrayList.add(M);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(d3f.p(6));
                            }
                            arrayList.add(d3f.E(ki6.M0(2131754264, null)));
                            arrayList.add(d3f.F(nm.M(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (kcVar.V1 != null && kcVar.j2 != null) {
                            arrayList.add(d3f.m(kcVar.c2));
                            z4d z4dVar2 = kcVar.j2;
                            int i4 = cd.b;
                            d3f M2 = d3f.M(cd.class);
                            M2.d = 0;
                            M2.H = z4dVar2;
                            M2.A = 0;
                            M2.g = false;
                            arrayList.add(M2);
                            arrayList.add(d3f.E(null));
                            arrayList.add(d3f.k(kcVar.d2));
                            arrayList.add(d3f.k(kcVar.f2));
                            if (TextUtils.isEmpty(kcVar.j2.key_url)) {
                                arrayList.add(d3f.E(ki6.M0(2131754287, null).replace("**", "")));
                            } else {
                                arrayList.add(d3f.E(nm.S2(ki6.M0(2131754287, null), -1, 0, new og2(kcVar, kcVar.j2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(d3f.m(kcVar.h2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.a2 = X02;
        viewArr[0] = X0;
        viewArr[1] = X02;
        jcVar.addView(X0, nqh.e(-1, -2, 48));
        jcVar.addView(X02, nqh.e(-1, -2, 48));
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
        String M0 = ki6.M0(2131754281, null);
        v61 v61Var = this.i2;
        v61Var.i(M0, true, true);
        v61Var.setLoading(true);
        Z0();
        String str = this.j2.id;
        x0 x0Var = new x0(this, str, (byte) 1);
        nc ncVar = this.V1;
        ncVar.getClass();
        und undVar = new und();
        undVar.provider = str;
        undVar.key = trim;
        ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(undVar, new lc((byte) 0), new jg2(ncVar, x0Var, (byte) 1));
    }

    public final FrameLayout W0(Activity activity, String str, gc gcVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (gcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, this.K0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(aje.d0(aje.u0(aje.c6, this.K0), 1, -1));
            imageView.setOnClickListener(gcVar);
            cxh.a(imageView);
            frameLayout.addView(imageView, nqh.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setTextColor(aje.u0(aje.A6, this.K0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 23, gcVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(nm.M(56.0f));
        return frameLayout;
    }

    public final t4f X0(Activity activity, w7f w7fVar, l0 l0Var) {
        t4f t4fVar = new t4f(activity, this.a, 0, true, w7fVar, l0Var, null, this.K0);
        t4fVar.j3.r = false;
        t4fVar.z1();
        t4fVar.setNestedScrollingEnabled(false);
        t4fVar.setOverScrollMode(2);
        t4fVar.setItemAnimator(null);
        return t4fVar;
    }

    public final void Y0(boolean z) {
        vs8.t(this.e2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    public final void Z0() {
        this.i2.setEnabled((this.k2 || TextUtils.isEmpty(this.f2.getText().toString().trim())) ? false : true);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.g4) {
            this.Z1.j3.O(false);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.g4);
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

    @Override // fs7, dz0, android.app.Dialog
    public final void show() {
        super.show();
        yv7.f(this.a).b(this, yv7.g4);
    }
}
