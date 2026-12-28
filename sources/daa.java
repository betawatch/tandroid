// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class daa extends d01 {
    public tub R1;
    public final qzc S1;
    public final xe T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final wc W1;
    public final am8 X1;
    public final caa Y1;
    public final caa Z1;
    public final caa a2;
    public final v61 b2;
    public o4f c2;
    public Context d2;

    public daa(Activity activity, tub tubVar, qzc qzcVar, xe xeVar, wie wieVar) {
        super(2, wieVar, (Context) activity, true);
        this.D1 = nm.M(12.0f);
        this.R0 = true;
        this.R1 = tubVar;
        this.S1 = qzcVar;
        this.U1 = qzcVar;
        this.T1 = xeVar;
        b6f.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(20.0f);
        int i = aje.I5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, this.K0));
        yje M2 = cke.M(i);
        frameLayout2.setBackground(Z);
        cke.j(frameLayout2, Z, M2, null, wieVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = aje.J5;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, nqh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        wc wcVar = new wc((Context) activity, (byte) 7);
        this.W1 = wcVar;
        cke.X(wcVar, aje.L5, wieVar);
        cke.D(wcVar, i2, wieVar);
        wcVar.setTextSize(1, 15.0f);
        wcVar.setSingleLine(true);
        wcVar.setBackground(null);
        wcVar.setCursorWidth(1.5f);
        wcVar.setGravity(yv7.w1);
        wcVar.setClipToPadding(true);
        wcVar.setPadding(nm.M(46.0f), 0, nm.M(16.0f), 0);
        wcVar.setTranslationY(-nm.M(0.66f));
        wcVar.setInputType(wcVar.getInputType() | TLObject.FLAG_19);
        wcVar.setImeOptions(33554435);
        wcVar.setTextIsSelectable(false);
        wcVar.setOnEditorActionListener(new s6(this, (byte) 25));
        wcVar.addTextChangedListener(new q00(this));
        wcVar.setHint(ki6.M0(2131745319, null));
        frameLayout2.addView(wcVar, nqh.e(-1, -1, yv7.D1));
        frameLayout.addView(frameLayout2, nqh.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / nm.p;
        viewGroup.addView(frameLayout, max, nqh.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        am8 am8Var = new am8(activity, (byte) 11);
        this.X1 = am8Var;
        cg0 cg0Var = new cg0(activity);
        cg0Var.setImageDrawable(new pa9(R.raw.utyan_empty, nm.M(130.0f), nm.M(130.0f)));
        am8Var.addView(cg0Var, nqh.e(yv7.N1, yv7.N1, 17));
        caa caaVar = new caa(this.a, tubVar.id, new oub((byte) 0));
        caaVar.e.add(new i7a(this, (byte) 2));
        this.Y1 = caaVar;
        caa caaVar2 = new caa(this.a, tubVar.id, new oub((byte) 3));
        caaVar2.e.add(new i7a(this, (byte) 2));
        this.Z1 = caaVar2;
        caa caaVar3 = new caa(this.a, tubVar.id, new sub());
        caaVar3.e.add(new i7a(this, (byte) 2));
        this.a2 = caaVar3;
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new i79(this, (byte) 6));
        baa baaVar = new baa(this);
        baaVar.m = false;
        baaVar.C = false;
        baaVar.o(h63.h);
        baaVar.n(350L);
        this.m1.setItemAnimator(baaVar);
        this.m1.addOnLayoutChangeListener(new zx0(this, (byte) 3));
        this.m1.l(new rc7(this, (byte) 22));
        this.b.addView(new z97(this, getContext()), nqh.e(-1, 68, 87));
        v61 v61Var = new v61(wieVar, getContext(), true);
        v61Var.setRoundRadius(24);
        this.b2 = v61Var;
        v61Var.setColor(aje.u0(aje.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / nm.p) + 10.0f;
        viewGroup2.addView(v61Var, nqh.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        v61Var.setOnClickListener(new fr8(this, (byte) 27));
        o4f o4fVar = this.c2;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
        caaVar.b();
        caaVar2.b();
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 18), this.K0);
        this.c2 = o4fVar;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131754163, null);
    }

    public final void U0(qzc qzcVar, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (y2cVar != null && !pe2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                gj7.w1(this.a).R(this.d2, this.R1.id, T, new yu((Object) this, (Object) qzcVar, (Object) y2cVar, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            mqd mqdVar = new mqd();
            if (pe2.T(this.R1)) {
                i2c i2cVar = new i2c();
                mqdVar.channel = i2cVar;
                tub tubVar = this.R1;
                i2cVar.channel_id = tubVar.id;
                i2cVar.access_hash = tubVar.access_hash;
            } else {
                mqdVar.channel = new j2c();
            }
            mqdVar.password = y2cVar != null ? y2cVar : new x2c();
            mqdVar.user_id = gj7.w1(this.a).u1(qzcVar);
            ConnectionsManager.getInstance(this.a).sendRequest(mqdVar, new hp0((Object) this, (Object) y2cVar, (Object) qzcVar, (Object) twoStepVerificationActivity, (Object) mqdVar, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i = pe2.V(this.R1) ? 2131748642 : 2131748633;
        float M = nm.M(32.0f);
        v61 v61Var = this.b2;
        float max = Math.max(M, ((v61Var.getWidth() > 0 ? v61Var.getWidth() : nm.q.x - nm.M(20.0f)) - nm.M(16.0f)) - v61Var.getTextPaint().measureText(ki6.M0(i, null)));
        TLObject tLObject = this.U1;
        v61Var.i(ki6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof qzc ? n6f.l((qzc) tLObject) : tLObject instanceof tub ? ((tub) tLObject).title : "", v61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -nm.M(64.0f);
        int i = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            v61 v61Var = this.b2;
            if (v61Var != null) {
                v61Var.setColor(aje.u0(aje.l7, this.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
