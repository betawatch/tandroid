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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dba extends wz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final be Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final vaa T1;
    public final xaa U1;
    public final cba V1;
    public final cba W1;
    public final cba X1;
    public final o61 Y1;
    public vjc Z1;
    public Context a2;

    public dba(Activity activity, TLRPC.Chat chat, TLRPC.User user, be beVar, cyb cybVar) {
        super(2, cybVar, (Context) activity, true);
        this.A1 = bm.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = beVar;
        ilc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(20.0f);
        int i = gyb.I5;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i, this.H0));
        ezb M2 = izb.M(i);
        frameLayout2.setBackground(Y);
        izb.j(frameLayout2, Y, M2, null, cybVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = gyb.J5;
        izb.s(imageView, i2, cybVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, l3f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        vaa vaaVar = new vaa(activity);
        this.T1 = vaaVar;
        izb.X(vaaVar, gyb.L5, cybVar);
        izb.D(vaaVar, i2, cybVar);
        vaaVar.setTextSize(1, 15.0f);
        vaaVar.setSingleLine(true);
        vaaVar.setBackground(null);
        vaaVar.setCursorWidth(1.5f);
        vaaVar.setGravity(uv7.w1);
        vaaVar.setClipToPadding(true);
        vaaVar.setPadding(bm.M(46.0f), 0, bm.M(16.0f), 0);
        vaaVar.setTranslationY(-bm.M(0.66f));
        vaaVar.setInputType(vaaVar.getInputType() | TLObject.FLAG_19);
        vaaVar.setImeOptions(33554435);
        vaaVar.setTextIsSelectable(false);
        byte b = 24;
        vaaVar.setOnEditorActionListener(new t6(this, b));
        vaaVar.addTextChangedListener(new waa(this));
        vaaVar.setHint(ki6.M0(2131745397, null));
        frameLayout2.addView(vaaVar, l3f.e(-1, -1, uv7.D1));
        frameLayout.addView(frameLayout2, l3f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / bm.p;
        viewGroup.addView(frameLayout, max, l3f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        xaa xaaVar = new xaa(activity);
        this.U1 = xaaVar;
        mf0 mf0Var = new mf0(activity);
        mf0Var.setImageDrawable(new gb9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        xaaVar.addView(mf0Var, l3f.e(uv7.N1, uv7.N1, 17));
        cba cbaVar = new cba(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        cbaVar.e.add(new du9(this, b));
        this.V1 = cbaVar;
        cba cbaVar2 = new cba(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        cbaVar2.e.add(new du9(this, b));
        this.W1 = cbaVar2;
        cba cbaVar3 = new cba(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        cbaVar3.e.add(new du9(this, b));
        this.X1 = cbaVar3;
        gg9 gg9Var = this.j1;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, bm.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new jc9(this, (byte) 5));
        yaa yaaVar = new yaa(this);
        yaaVar.m = false;
        yaaVar.C = false;
        yaaVar.o(f73.h);
        yaaVar.n(350L);
        this.j1.setItemAnimator(yaaVar);
        this.j1.addOnLayoutChangeListener(new zaa(this));
        this.j1.k(new aba(this));
        this.b.addView(new bba(this, getContext()), l3f.e(-1, 68, 87));
        o61 o61Var = new o61(cybVar, getContext(), true);
        o61Var.setRoundRadius(24);
        this.Y1 = o61Var;
        o61Var.setColor(gyb.u0(gyb.l7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / bm.p) + 10.0f;
        viewGroup2.addView(o61Var, l3f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        o61Var.setOnClickListener(new su8(this, b));
        vjc vjcVar = this.Z1;
        if (vjcVar != null) {
            vjcVar.O(false);
        }
        cbaVar.b();
        cbaVar2.b();
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new ir8(this, (byte) 18), this.H0);
        this.Z1 = vjcVar;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131754195, null);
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
                oj7.s1(this.a).R(this.a2, this.O1.id, S, new mu((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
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
            tL_channels_editCreator.user_id = oj7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new ro0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i = bf2.V(this.O1) ? 2131748721 : 2131748712;
        float M = bm.M(32.0f);
        o61 o61Var = this.Y1;
        float max = Math.max(M, ((o61Var.getWidth() > 0 ? o61Var.getWidth() : bm.q.x - bm.M(20.0f)) - bm.M(16.0f)) - o61Var.getTextPaint().measureText(ki6.M0(i, null)));
        TLObject tLObject = this.R1;
        o61Var.i(ki6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? wlc.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", o61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -bm.M(64.0f);
        int i = 0;
        while (true) {
            gg9 gg9Var = this.j1;
            if (i >= gg9Var.getChildCount()) {
                break;
            }
            View childAt = gg9Var.getChildAt(i);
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
                o61Var.setColor(gyb.u0(gyb.l7, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
