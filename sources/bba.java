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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bba extends wz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final be Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final taa T1;
    public final vaa U1;
    public final aba V1;
    public final aba W1;
    public final aba X1;
    public final o61 Y1;
    public tjc Z1;
    public Context a2;

    public bba(Activity activity, TLRPC.Chat chat, TLRPC.User user, be beVar, ayb aybVar) {
        super(2, aybVar, (Context) activity, true);
        this.A1 = bm.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = beVar;
        glc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(20.0f);
        int i = eyb.I5;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i, this.H0));
        czb M2 = gzb.M(i);
        frameLayout2.setBackground(Y);
        gzb.j(frameLayout2, Y, M2, null, aybVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = eyb.J5;
        gzb.s(imageView, i2, aybVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, j3f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        taa taaVar = new taa(activity);
        this.T1 = taaVar;
        gzb.X(taaVar, eyb.L5, aybVar);
        gzb.D(taaVar, i2, aybVar);
        taaVar.setTextSize(1, 15.0f);
        taaVar.setSingleLine(true);
        taaVar.setBackground(null);
        taaVar.setCursorWidth(1.5f);
        taaVar.setGravity(sv7.w1);
        taaVar.setClipToPadding(true);
        taaVar.setPadding(bm.M(46.0f), 0, bm.M(16.0f), 0);
        taaVar.setTranslationY(-bm.M(0.66f));
        taaVar.setInputType(taaVar.getInputType() | TLObject.FLAG_19);
        taaVar.setImeOptions(33554435);
        taaVar.setTextIsSelectable(false);
        byte b = 24;
        taaVar.setOnEditorActionListener(new t6(this, b));
        taaVar.addTextChangedListener(new uaa(this));
        taaVar.setHint(ii6.M0(2131745397, null));
        frameLayout2.addView(taaVar, j3f.e(-1, -1, sv7.D1));
        frameLayout.addView(frameLayout2, j3f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / bm.p;
        viewGroup.addView(frameLayout, max, j3f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        vaa vaaVar = new vaa(activity);
        this.U1 = vaaVar;
        mf0 mf0Var = new mf0(activity);
        mf0Var.setImageDrawable(new eb9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        vaaVar.addView(mf0Var, j3f.e(sv7.N1, sv7.N1, 17));
        aba abaVar = new aba(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b2 = 23;
        abaVar.e.add(new jv9(this, b2));
        this.V1 = abaVar;
        aba abaVar2 = new aba(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        abaVar2.e.add(new jv9(this, b2));
        this.W1 = abaVar2;
        aba abaVar3 = new aba(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        abaVar3.e.add(new jv9(this, b2));
        this.X1 = abaVar3;
        eg9 eg9Var = this.j1;
        int i3 = this.s0;
        eg9Var.setPadding(i3, 0, i3, bm.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new hc9(this, (byte) 5));
        waa waaVar = new waa(this);
        waaVar.m = false;
        waaVar.C = false;
        waaVar.o(f73.h);
        waaVar.n(350L);
        this.j1.setItemAnimator(waaVar);
        this.j1.addOnLayoutChangeListener(new xaa(this));
        this.j1.k(new yaa(this));
        this.b.addView(new zaa(this, getContext()), j3f.e(-1, 68, 87));
        o61 o61Var = new o61(aybVar, getContext(), true);
        o61Var.setRoundRadius(24);
        this.Y1 = o61Var;
        o61Var.setColor(eyb.u0(eyb.l7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / bm.p) + 10.0f;
        viewGroup2.addView(o61Var, j3f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        o61Var.setOnClickListener(new qu8(this, b));
        tjc tjcVar = this.Z1;
        if (tjcVar != null) {
            tjcVar.O(false);
        }
        abaVar.b();
        abaVar2.b();
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, false, new gr8(this, (byte) 18), this.H0);
        this.Z1 = tjcVar;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ii6.M0(2131754195, null);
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
                mj7.s1(this.a).R(this.a2, this.O1.id, S, new mu((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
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
            tL_channels_editCreator.user_id = mj7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new ro0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i = bf2.V(this.O1) ? 2131748721 : 2131748712;
        float M = bm.M(32.0f);
        o61 o61Var = this.Y1;
        float max = Math.max(M, ((o61Var.getWidth() > 0 ? o61Var.getWidth() : bm.q.x - bm.M(20.0f)) - bm.M(16.0f)) - o61Var.getTextPaint().measureText(ii6.M0(i, null)));
        TLObject tLObject = this.R1;
        o61Var.i(ii6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? tlc.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", o61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -bm.M(64.0f);
        int i = 0;
        while (true) {
            eg9 eg9Var = this.j1;
            if (i >= eg9Var.getChildCount()) {
                break;
            }
            View childAt = eg9Var.getChildAt(i);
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
                o61Var.setColor(eyb.u0(eyb.l7, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
