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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m4a extends oy0 {
    public TLRPC.Chat S1;
    public final TLRPC.User T1;
    public final yd U1;
    public TLObject V1;
    public final FrameLayout W1;
    public final e4a X1;
    public final g4a Y1;
    public final l4a Z1;
    public final l4a a2;
    public final l4a b2;
    public final d51 c2;
    public ccc d2;
    public Context e2;

    public m4a(Activity activity, TLRPC.Chat chat, TLRPC.User user, yd ydVar, kqb kqbVar) {
        super(2, kqbVar, (Context) activity, true);
        this.E1 = gl.M(12.0f);
        this.Q0 = true;
        this.S1 = chat;
        this.T1 = user;
        this.V1 = user;
        this.U1 = ydVar;
        pdc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(20.0f);
        int i = pqb.O5;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, this.J0));
        jrb M2 = nrb.M(i);
        frameLayout2.setBackground(b0);
        nrb.j(frameLayout2, b0, M2, null, kqbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = pqb.P5;
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, que.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        e4a e4aVar = new e4a(activity);
        this.X1 = e4aVar;
        nrb.X(e4aVar, pqb.R5, kqbVar);
        nrb.D(e4aVar, i2, kqbVar);
        e4aVar.setTextSize(1, 15.0f);
        e4aVar.setSingleLine(true);
        e4aVar.setBackground(null);
        e4aVar.setCursorWidth(1.5f);
        e4aVar.setGravity(ep7.w1);
        e4aVar.setClipToPadding(true);
        e4aVar.setPadding(gl.M(46.0f), 0, gl.M(16.0f), 0);
        e4aVar.setTranslationY(-gl.M(0.66f));
        e4aVar.setInputType(e4aVar.getInputType() | TLObject.FLAG_19);
        e4aVar.setImeOptions(33554435);
        e4aVar.setTextIsSelectable(false);
        e4aVar.setOnEditorActionListener(new j(this, (byte) 23));
        e4aVar.addTextChangedListener(new f4a(this));
        e4aVar.setHint(sc6.M0(2131745477, null));
        frameLayout2.addView(e4aVar, que.e(-1, -1, ep7.D1));
        frameLayout.addView(frameLayout2, que.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.o1));
        float f = this.u0 / gl.p;
        viewGroup.addView(frameLayout, max, que.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        g4a g4aVar = new g4a(activity);
        this.Y1 = g4aVar;
        de0 de0Var = new de0(activity);
        de0Var.setImageDrawable(new j49(R.raw.utyan_empty, gl.M(130.0f), gl.M(130.0f)));
        g4aVar.addView(de0Var, que.e(ep7.N1, ep7.N1, 17));
        l4a l4aVar = new l4a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b = 8;
        l4aVar.e.add(new jz9(this, b));
        this.Z1 = l4aVar;
        l4a l4aVar2 = new l4a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        l4aVar2.e.add(new jz9(this, b));
        this.a2 = l4aVar2;
        l4a l4aVar3 = new l4a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        l4aVar3.e.add(new jz9(this, b));
        this.b2 = l4aVar3;
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(68.0f));
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new b69(this, (byte) 4));
        h4a h4aVar = new h4a(this);
        h4aVar.m = false;
        h4aVar.C = false;
        h4aVar.o(t43.h);
        h4aVar.n(350L);
        this.n1.setItemAnimator(h4aVar);
        this.n1.addOnLayoutChangeListener(new i4a(this));
        this.n1.j(new j4a(this));
        this.b.addView(new k4a(this, getContext()), que.e(-1, 68, 87));
        d51 d51Var = new d51(kqbVar, getContext(), true);
        d51Var.setRoundRadius(24);
        this.c2 = d51Var;
        d51Var.setColor(pqb.v0(pqb.r7, this.J0));
        a1(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.u0 / gl.p) + 10.0f;
        viewGroup2.addView(d51Var, que.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        d51Var.setOnClickListener(new up8(this, (byte) 20));
        ccc cccVar = this.d2;
        if (cccVar != null) {
            cccVar.O(false);
        }
        l4aVar.b();
        l4aVar2.b();
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 16), this.J0);
        this.d2 = cccVar;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(2131754195, null);
    }

    public final void Z0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.e2 = getContext();
        }
        if (this.e2 != null) {
            if (tL_inputCheckPasswordSRP != null && !fd2.T(this.S1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ce7.s1(this.a).R(this.e2, this.S1.id, S, new ot((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (fd2.T(this.S1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.S1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
            tL_channels_editCreator.user_id = ce7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new in0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 16));
        }
    }

    public final void a1(boolean z) {
        int i = fd2.V(this.S1) ? 2131748749 : 2131748740;
        float M = gl.M(32.0f);
        d51 d51Var = this.c2;
        float max = Math.max(M, ((d51Var.getWidth() > 0 ? d51Var.getWidth() : gl.q.x - gl.M(20.0f)) - gl.M(16.0f)) - d51Var.getTextPaint().measureText(sc6.M0(i, null)));
        TLObject tLObject = this.V1;
        d51Var.i(sc6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? cec.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", d51Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void b1() {
        float f = -gl.M(64.0f);
        int i = 0;
        while (true) {
            l99 l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.W1.setTranslationY(f);
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.Z1.a();
        this.a2.a();
        this.b2.a();
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
            d51 d51Var = this.c2;
            if (d51Var != null) {
                d51Var.setColor(pqb.v0(pqb.r7, this.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
