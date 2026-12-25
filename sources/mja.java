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
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mja extends j11 {
    public TLRPC.Chat R1;
    public final TLRPC.User S1;
    public final cf T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final eja W1;
    public final gja X1;
    public final lja Y1;
    public final lja Z1;
    public final lja a2;
    public final d81 b2;
    public jtc c2;
    public Context d2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mja(Activity activity, TLRPC.Chat chat, TLRPC.User user, cf cfVar, z6c z6cVar) {
        super(2, z6cVar, (Context) activity, true);
        byte b = 1;
        this.D1 = cn.M(12.0f);
        this.R0 = true;
        this.R1 = chat;
        this.S1 = user;
        this.U1 = user;
        this.T1 = cfVar;
        yuc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cn.M(20.0f);
        int i = d7c.I5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, this.K0));
        b8c M2 = f8c.M(i);
        frameLayout2.setBackground(Z);
        f8c.j(frameLayout2, Z, M2, null, z6cVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = d7c.J5;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, eff.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        eja ejaVar = new eja(activity);
        this.W1 = ejaVar;
        f8c.X(ejaVar, d7c.L5, z6cVar);
        f8c.D(ejaVar, i2, z6cVar);
        ejaVar.setTextSize(1, 15.0f);
        ejaVar.setSingleLine(true);
        ejaVar.setBackground(null);
        ejaVar.setCursorWidth(1.5f);
        ejaVar.setGravity(v28.w1);
        ejaVar.setClipToPadding(true);
        ejaVar.setPadding(cn.M(46.0f), 0, cn.M(16.0f), 0);
        ejaVar.setTranslationY(-cn.M(0.66f));
        ejaVar.setInputType(ejaVar.getInputType() | TLObject.FLAG_19);
        ejaVar.setImeOptions(33554435);
        ejaVar.setTextIsSelectable(false);
        ejaVar.setOnEditorActionListener(new t6(this, (byte) 25));
        ejaVar.addTextChangedListener(new fja(this));
        ejaVar.setHint(uo6.M0(2131745319, null));
        frameLayout2.addView(ejaVar, eff.e(-1, -1, v28.D1));
        frameLayout.addView(frameLayout2, eff.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / cn.p;
        viewGroup.addView(frameLayout, max, eff.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        gja gjaVar = new gja(activity);
        this.X1 = gjaVar;
        yg0 yg0Var = new yg0(activity);
        yg0Var.setImageDrawable(new vi9(R.raw.utyan_empty, cn.M(130.0f), cn.M(130.0f)));
        gjaVar.addView(yg0Var, eff.e(v28.N1, v28.N1, 17));
        lja ljaVar = new lja(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        ljaVar.e.add(new kia(this, b));
        this.Y1 = ljaVar;
        lja ljaVar2 = new lja(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        ljaVar2.e.add(new kia(this, b));
        this.Z1 = ljaVar2;
        lja ljaVar3 = new lja(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        ljaVar3.e.add(new kia(this, b));
        this.a2 = ljaVar3;
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, cn.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 6));
        hja hjaVar = new hja(this);
        hjaVar.m = false;
        hjaVar.C = false;
        hjaVar.o(k93.h);
        hjaVar.n(350L);
        this.m1.setItemAnimator(hjaVar);
        this.m1.addOnLayoutChangeListener(new ija(this));
        this.m1.l(new jja(this));
        this.b.addView(new kja(this, getContext()), eff.e(-1, 68, 87));
        d81 d81Var = new d81(z6cVar, getContext(), true);
        d81Var.setRoundRadius(24);
        this.b2 = d81Var;
        d81Var.setColor(d7c.u0(d7c.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / cn.p) + 10.0f;
        viewGroup2.addView(d81Var, eff.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        d81Var.setOnClickListener(new uy8(this, (byte) 27));
        jtc jtcVar = this.c2;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
        ljaVar.b();
        ljaVar2.b();
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new my8(this, (byte) 18), this.K0);
        this.c2 = jtcVar;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return uo6.M0(2131754163, null);
    }

    public final void U0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (tL_inputCheckPasswordSRP != null && !fh2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                cq7.w1(this.a).R(this.d2, this.R1.id, T, new ov((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = new TLMethod_channels_editCreator_layer222();
            if (fh2.T(this.R1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tLMethod_channels_editCreator_layer222.channel = tL_inputChannel;
                TLRPC.Chat chat = this.R1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tLMethod_channels_editCreator_layer222.channel = new TLRPC.TL_inputChannelEmpty();
            }
            tLMethod_channels_editCreator_layer222.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
            tLMethod_channels_editCreator_layer222.user_id = cq7.w1(this.a).u1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_editCreator_layer222, new gq0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tLMethod_channels_editCreator_layer222, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i = fh2.V(this.R1) ? 2131748642 : 2131748633;
        float M = cn.M(32.0f);
        d81 d81Var = this.b2;
        float max = Math.max(M, ((d81Var.getWidth() > 0 ? d81Var.getWidth() : cn.q.x - cn.M(20.0f)) - cn.M(16.0f)) - d81Var.getTextPaint().measureText(uo6.M0(i, null)));
        TLObject tLObject = this.U1;
        d81Var.i(uo6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? lvc.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", d81Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -cn.M(64.0f);
        int i = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            d81 d81Var = this.b2;
            if (d81Var != null) {
                d81Var.setColor(d7c.u0(d7c.l7, this.K0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
