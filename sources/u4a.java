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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u4a extends nz0 {
    public TLRPC.Chat S1;
    public final TLRPC.User T1;
    public final ze U1;
    public TLObject V1;
    public final FrameLayout W1;
    public final m4a X1;
    public final o4a Y1;
    public final t4a Z1;
    public final t4a a2;
    public final t4a b2;
    public final c61 c2;
    public ncc d2;
    public Context e2;

    public u4a(Activity activity, TLRPC.Chat chat, TLRPC.User user, ze zeVar, wqb wqbVar) {
        super(2, wqbVar, (Context) activity, true);
        this.E1 = hm.L(12.0f);
        this.Q0 = true;
        this.S1 = chat;
        this.T1 = user;
        this.V1 = user;
        this.U1 = zeVar;
        aec.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int L = hm.L(20.0f);
        int i = brb.O5;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, this.J0));
        wrb M = asb.M(i);
        frameLayout2.setBackground(b0);
        asb.j(frameLayout2, b0, M, null, wqbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = brb.P5;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, dve.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        m4a m4aVar = new m4a(activity);
        this.X1 = m4aVar;
        asb.X(m4aVar, brb.R5, wqbVar);
        asb.D(m4aVar, i2, wqbVar);
        m4aVar.setTextSize(1, 15.0f);
        m4aVar.setSingleLine(true);
        m4aVar.setBackground(null);
        m4aVar.setCursorWidth(1.5f);
        m4aVar.setGravity(op7.w1);
        m4aVar.setClipToPadding(true);
        m4aVar.setPadding(hm.L(46.0f), 0, hm.L(16.0f), 0);
        m4aVar.setTranslationY(-hm.L(0.66f));
        m4aVar.setInputType(m4aVar.getInputType() | TLObject.FLAG_19);
        m4aVar.setImeOptions(33554435);
        m4aVar.setTextIsSelectable(false);
        m4aVar.setOnEditorActionListener(new j(this, (byte) 24));
        m4aVar.addTextChangedListener(new n4a(this));
        m4aVar.setHint(nd6.M0(2131745453, null));
        frameLayout2.addView(m4aVar, dve.e(-1, -1, op7.D1));
        frameLayout.addView(frameLayout2, dve.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.o1));
        float f = this.u0 / hm.p;
        viewGroup.addView(frameLayout, max, dve.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        o4a o4aVar = new o4a(activity);
        this.Y1 = o4aVar;
        df0 df0Var = new df0(activity);
        df0Var.setImageDrawable(new q49(R.raw.utyan_empty, hm.L(130.0f), hm.L(130.0f)));
        o4aVar.addView(df0Var, dve.e(op7.N1, op7.N1, 17));
        t4a t4aVar = new t4a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b = 9;
        t4aVar.e.add(new xy9(this, b));
        this.Z1 = t4aVar;
        t4a t4aVar2 = new t4a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        t4aVar2.e.add(new xy9(this, b));
        this.a2 = t4aVar2;
        t4a t4aVar3 = new t4a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        t4aVar3.e.add(new xy9(this, b));
        this.b2 = t4aVar3;
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(68.0f));
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new u59(this, (byte) 5));
        p4a p4aVar = new p4a(this);
        p4aVar.m = false;
        p4aVar.C = false;
        p4aVar.o(r53.h);
        p4aVar.n(350L);
        this.n1.setItemAnimator(p4aVar);
        this.n1.addOnLayoutChangeListener(new q4a(this));
        this.n1.j(new r4a(this));
        this.b.addView(new s4a(this, getContext()), dve.e(-1, 68, 87));
        c61 c61Var = new c61(wqbVar, getContext(), true);
        c61Var.setRoundRadius(24);
        this.c2 = c61Var;
        c61Var.setColor(brb.v0(brb.r7, this.J0));
        a1(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.u0 / hm.p) + 10.0f;
        viewGroup2.addView(c61Var, dve.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        c61Var.setOnClickListener(new uo8(this, (byte) 23));
        ncc nccVar = this.d2;
        if (nccVar != null) {
            nccVar.O(false);
        }
        t4aVar.b();
        t4aVar2.b();
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 16), this.J0);
        this.d2 = nccVar;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131754171, null);
    }

    public final void Z0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.e2 = getContext();
        }
        if (this.e2 != null) {
            if (tL_inputCheckPasswordSRP != null && !de2.T(this.S1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ye7.t1(this.a).R(this.e2, this.S1.id, S, new ou((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (de2.T(this.S1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.S1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
            tL_channels_editCreator.user_id = ye7.t1(this.a).r1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new io0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 15));
        }
    }

    public final void a1(boolean z) {
        int i = de2.V(this.S1) ? 2131748725 : 2131748716;
        float L = hm.L(32.0f);
        c61 c61Var = this.c2;
        float max = Math.max(L, ((c61Var.getWidth() > 0 ? c61Var.getWidth() : hm.q.x - hm.L(20.0f)) - hm.L(16.0f)) - c61Var.getTextPaint().measureText(nd6.M0(i, null)));
        TLObject tLObject = this.V1;
        c61Var.i(nd6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? nec.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", c61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void b1() {
        float f = -hm.L(64.0f);
        int i = 0;
        while (true) {
            u99 u99Var = this.n1;
            if (i >= u99Var.getChildCount()) {
                break;
            }
            View childAt = u99Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.W1.setTranslationY(f);
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        this.Z1.a();
        this.a2.a();
        this.b2.a();
    }

    @Override // my0
    public final void q0() {
        try {
            super.q0();
            c61 c61Var = this.c2;
            if (c61Var != null) {
                c61Var.setColor(brb.v0(brb.r7, this.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
