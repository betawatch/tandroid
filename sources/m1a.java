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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m1a extends nz0 {
    public jlb R1;
    public final w8d S1;
    public final ze T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final yc W1;
    public final eg8 X1;
    public final l1a Y1;
    public final l1a Z1;
    public final l1a a2;
    public final e61 b2;
    public jgf c2;
    public Context d2;

    public m1a(Activity activity, jlb jlbVar, w8d w8dVar, ze zeVar, ave aveVar) {
        super(2, aveVar, (Context) activity, true);
        this.D1 = pm.M(12.0f);
        this.R0 = true;
        this.R1 = jlbVar;
        this.S1 = w8dVar;
        this.U1 = w8dVar;
        this.T1 = zeVar;
        yhf.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pm.M(20.0f);
        int i = eve.I5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i, this.K0));
        bwe M2 = fwe.M(i);
        frameLayout2.setBackground(Z);
        fwe.j(frameLayout2, Z, M2, null, aveVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = eve.J5;
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, f2i.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        yc ycVar = new yc(activity, (byte) 7);
        this.W1 = ycVar;
        fwe.X(ycVar, eve.L5, aveVar);
        fwe.D(ycVar, i2, aveVar);
        ycVar.setTextSize(1, 15.0f);
        ycVar.setSingleLine(true);
        ycVar.setBackground(null);
        ycVar.setCursorWidth(1.5f);
        ycVar.setGravity(jq7.w1);
        ycVar.setClipToPadding(true);
        ycVar.setPadding(pm.M(46.0f), 0, pm.M(16.0f), 0);
        ycVar.setTranslationY(-pm.M(0.66f));
        ycVar.setInputType(ycVar.getInputType() | TLObject.FLAG_19);
        ycVar.setImeOptions(33554435);
        ycVar.setTextIsSelectable(false);
        ycVar.setOnEditorActionListener(new u6(this, (byte) 25));
        ycVar.addTextChangedListener(new l00(this));
        ycVar.setHint(md6.M0(2131745286, null));
        frameLayout2.addView(ycVar, f2i.e(-1, -1, jq7.D1));
        frameLayout.addView(frameLayout2, f2i.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / pm.p;
        viewGroup.addView(frameLayout, max, f2i.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        eg8 eg8Var = new eg8(activity, (byte) 11);
        this.X1 = eg8Var;
        vf0 vf0Var = new vf0(activity);
        vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(130.0f), pm.M(130.0f)));
        eg8Var.addView(vf0Var, f2i.e(jq7.N1, jq7.N1, 17));
        l1a l1aVar = new l1a(this.a, jlbVar.id, new elb((byte) 0));
        l1aVar.e.add(new j1a(this, (byte) 0));
        this.Y1 = l1aVar;
        l1a l1aVar2 = new l1a(this.a, jlbVar.id, new elb((byte) 3));
        l1aVar2.e.add(new j1a(this, (byte) 0));
        this.Z1 = l1aVar2;
        l1a l1aVar3 = new l1a(this.a, jlbVar.id, new ilb());
        l1aVar3.e.add(new j1a(this, (byte) 0));
        this.a2 = l1aVar3;
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new k09(this, (byte) 6));
        k1a k1aVar = new k1a(this);
        k1aVar.m = false;
        k1aVar.C = false;
        k1aVar.o(q33.h);
        k1aVar.n(350L);
        this.m1.setItemAnimator(k1aVar);
        this.m1.addOnLayoutChangeListener(new kx0(this, (byte) 3));
        this.m1.l(new d67(this, (byte) 23));
        this.b.addView(new s47(this, getContext()), f2i.e(-1, 68, 87));
        e61 e61Var = new e61(aveVar, getContext(), true);
        e61Var.setRoundRadius(24);
        this.b2 = e61Var;
        e61Var.setColor(eve.u0(eve.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / pm.p) + 10.0f;
        viewGroup2.addView(e61Var, f2i.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        e61Var.setOnClickListener(new cl8(this, (byte) 27));
        jgf jgfVar = this.c2;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
        l1aVar.b();
        l1aVar2.b();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, false, new uk8(this, (byte) 18), this.K0);
        this.c2 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131754163, null);
    }

    public final void U0(w8d w8dVar, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (yybVar != null && !lc2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                rd7.w1(this.a).R(this.d2, this.R1.id, T, new zu((Object) this, (Object) w8dVar, (Object) yybVar, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            o2e o2eVar = new o2e();
            if (lc2.T(this.R1)) {
                iyb iybVar = new iyb();
                o2eVar.channel = iybVar;
                jlb jlbVar = this.R1;
                iybVar.channel_id = jlbVar.id;
                iybVar.access_hash = jlbVar.access_hash;
            } else {
                o2eVar.channel = new jyb();
            }
            o2eVar.password = yybVar != null ? yybVar : new xyb();
            o2eVar.user_id = rd7.w1(this.a).u1(w8dVar);
            ConnectionsManager.getInstance(this.a).sendRequest(o2eVar, new wo0((Object) this, (Object) yybVar, (Object) w8dVar, (Object) twoStepVerificationActivity, (Object) o2eVar, (byte) 16));
        }
    }

    public final void V0(boolean z) {
        int i = lc2.V(this.R1) ? 2131748639 : 2131748630;
        float M = pm.M(32.0f);
        e61 e61Var = this.b2;
        float max = Math.max(M, ((e61Var.getWidth() > 0 ? e61Var.getWidth() : pm.q.x - pm.M(20.0f)) - pm.M(16.0f)) - e61Var.getTextPaint().measureText(md6.M0(i, null)));
        TLObject tLObject = this.U1;
        e61Var.i(md6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof w8d ? hif.l((w8d) tLObject) : tLObject instanceof jlb ? ((jlb) tLObject).title : "", e61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -pm.M(64.0f);
        int i = 0;
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                break;
            }
            View childAt = a89Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            e61 e61Var = this.b2;
            if (e61Var != null) {
                e61Var.setColor(eve.u0(eve.l7, this.K0));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
