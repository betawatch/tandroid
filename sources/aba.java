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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class aba extends wz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final be Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final saa T1;
    public final uaa U1;
    public final zaa V1;
    public final zaa W1;
    public final zaa X1;
    public final o61 Y1;
    public rjc Z1;
    public Context a2;

    public aba(Activity activity, TLRPC.Chat chat, TLRPC.User user, be beVar, yxb yxbVar) {
        super(2, yxbVar, (Context) activity, true);
        this.A1 = bm.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = beVar;
        dlc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(20.0f);
        int i = cyb.I5;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i, this.H0));
        azb M2 = ezb.M(i);
        frameLayout2.setBackground(Y);
        ezb.j(frameLayout2, Y, M2, null, yxbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = cyb.J5;
        ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, h3f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        saa saaVar = new saa(activity);
        this.T1 = saaVar;
        ezb.X(saaVar, cyb.L5, yxbVar);
        ezb.D(saaVar, i2, yxbVar);
        saaVar.setTextSize(1, 15.0f);
        saaVar.setSingleLine(true);
        saaVar.setBackground(null);
        saaVar.setCursorWidth(1.5f);
        saaVar.setGravity(rv7.w1);
        saaVar.setClipToPadding(true);
        saaVar.setPadding(bm.M(46.0f), 0, bm.M(16.0f), 0);
        saaVar.setTranslationY(-bm.M(0.66f));
        saaVar.setInputType(saaVar.getInputType() | TLObject.FLAG_19);
        saaVar.setImeOptions(33554435);
        saaVar.setTextIsSelectable(false);
        byte b = 24;
        saaVar.setOnEditorActionListener(new t6(this, b));
        saaVar.addTextChangedListener(new taa(this));
        saaVar.setHint(hi6.M0(2131745397, null));
        frameLayout2.addView(saaVar, h3f.e(-1, -1, rv7.D1));
        frameLayout.addView(frameLayout2, h3f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / bm.p;
        viewGroup.addView(frameLayout, max, h3f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        uaa uaaVar = new uaa(activity);
        this.U1 = uaaVar;
        mf0 mf0Var = new mf0(activity);
        mf0Var.setImageDrawable(new db9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        uaaVar.addView(mf0Var, h3f.e(rv7.N1, rv7.N1, 17));
        zaa zaaVar = new zaa(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b2 = 23;
        zaaVar.e.add(new iv9(this, b2));
        this.V1 = zaaVar;
        zaa zaaVar2 = new zaa(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        zaaVar2.e.add(new iv9(this, b2));
        this.W1 = zaaVar2;
        zaa zaaVar3 = new zaa(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        zaaVar3.e.add(new iv9(this, b2));
        this.X1 = zaaVar3;
        dg9 dg9Var = this.j1;
        int i3 = this.s0;
        dg9Var.setPadding(i3, 0, i3, bm.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new gc9(this, (byte) 5));
        vaa vaaVar = new vaa(this);
        vaaVar.m = false;
        vaaVar.C = false;
        vaaVar.o(f73.h);
        vaaVar.n(350L);
        this.j1.setItemAnimator(vaaVar);
        this.j1.addOnLayoutChangeListener(new waa(this));
        this.j1.k(new xaa(this));
        this.b.addView(new yaa(this, getContext()), h3f.e(-1, 68, 87));
        o61 o61Var = new o61(yxbVar, getContext(), true);
        o61Var.setRoundRadius(24);
        this.Y1 = o61Var;
        o61Var.setColor(cyb.u0(cyb.l7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / bm.p) + 10.0f;
        viewGroup2.addView(o61Var, h3f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        o61Var.setOnClickListener(new pu8(this, b));
        rjc rjcVar = this.Z1;
        if (rjcVar != null) {
            rjcVar.O(false);
        }
        zaaVar.b();
        zaaVar2.b();
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, false, new fr8(this, (byte) 18), this.H0);
        this.Z1 = rjcVar;
        return rjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return hi6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !bf2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                lj7.s1(this.a).R(this.a2, this.O1.id, S, new mu((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (bf2.T(this.O1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.O1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
            tL_channels_editCreator.user_id = lj7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new ro0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i = bf2.V(this.O1) ? 2131748721 : 2131748712;
        float M = bm.M(32.0f);
        o61 o61Var = this.Y1;
        float max = Math.max(M, ((o61Var.getWidth() > 0 ? o61Var.getWidth() : bm.q.x - bm.M(20.0f)) - bm.M(16.0f)) - o61Var.getTextPaint().measureText(hi6.M0(i, null)));
        TLObject tLObject = this.R1;
        o61Var.i(hi6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? rlc.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", o61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -bm.M(64.0f);
        int i = 0;
        while (true) {
            dg9 dg9Var = this.j1;
            if (i >= dg9Var.getChildCount()) {
                break;
            }
            View childAt = dg9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.S1.setTranslationY(f);
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.V1.a();
        this.W1.a();
        this.X1.a();
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            o61 o61Var = this.Y1;
            if (o61Var != null) {
                o61Var.setColor(cyb.u0(cyb.l7, this.H0));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
