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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fja extends e11 {
    public TLRPC.Chat R1;
    public final TLRPC.User S1;
    public final bf T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final wia W1;
    public final zia X1;
    public final eja Y1;
    public final eja Z1;
    public final eja a2;
    public final y71 b2;
    public kce c2;
    public Context d2;

    public fja(Activity activity, TLRPC.Chat chat, TLRPC.User user, bf bfVar, bqd bqdVar) {
        super(2, bqdVar, (Context) activity, true);
        this.D1 = an.M(12.0f);
        this.R0 = true;
        this.R1 = chat;
        this.S1 = user;
        this.U1 = user;
        this.T1 = bfVar;
        aee.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = an.M(20.0f);
        int i = fqd.I5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i, this.K0));
        drd M2 = hrd.M(i);
        frameLayout2.setBackground(Z);
        hrd.j(frameLayout2, Z, M2, null, bqdVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = fqd.J5;
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, hyg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        wia wiaVar = new wia(activity);
        this.W1 = wiaVar;
        hrd.X(wiaVar, fqd.L5, bqdVar);
        hrd.D(wiaVar, i2, bqdVar);
        wiaVar.setTextSize(1, 15.0f);
        wiaVar.setSingleLine(true);
        wiaVar.setBackground(null);
        wiaVar.setCursorWidth(1.5f);
        wiaVar.setGravity(q28.w1);
        wiaVar.setClipToPadding(true);
        wiaVar.setPadding(an.M(46.0f), 0, an.M(16.0f), 0);
        wiaVar.setTranslationY(-an.M(0.66f));
        wiaVar.setInputType(wiaVar.getInputType() | TLObject.FLAG_19);
        wiaVar.setImeOptions(33554435);
        wiaVar.setTextIsSelectable(false);
        wiaVar.setOnEditorActionListener(new t6(this, (byte) 25));
        wiaVar.addTextChangedListener(new yia(this));
        wiaVar.setHint(oo6.M0(2131745319, null));
        frameLayout2.addView(wiaVar, hyg.e(-1, -1, q28.D1));
        frameLayout.addView(frameLayout2, hyg.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / an.p;
        viewGroup.addView(frameLayout, max, hyg.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        zia ziaVar = new zia(activity);
        this.X1 = ziaVar;
        vg0 vg0Var = new vg0(activity);
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(130.0f), an.M(130.0f)));
        ziaVar.addView(vg0Var, hyg.e(q28.N1, q28.N1, 17));
        eja ejaVar = new eja(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b = 29;
        ejaVar.e.add(new bx9(this, b));
        this.Y1 = ejaVar;
        eja ejaVar2 = new eja(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        ejaVar2.e.add(new bx9(this, b));
        this.Z1 = ejaVar2;
        eja ejaVar3 = new eja(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        ejaVar3.e.add(new bx9(this, b));
        this.a2 = ejaVar3;
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new if9(this, (byte) 6));
        aja ajaVar = new aja(this);
        ajaVar.m = false;
        ajaVar.C = false;
        ajaVar.o(c93.h);
        ajaVar.n(350L);
        this.m1.setItemAnimator(ajaVar);
        this.m1.addOnLayoutChangeListener(new bja(this));
        this.m1.l(new cja(this));
        this.b.addView(new dja(this, getContext()), hyg.e(-1, 68, 87));
        y71 y71Var = new y71(bqdVar, getContext(), true);
        y71Var.setRoundRadius(24);
        this.b2 = y71Var;
        y71Var.setColor(fqd.u0(fqd.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / an.p) + 10.0f;
        viewGroup2.addView(y71Var, hyg.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        y71Var.setOnClickListener(new py8(this, (byte) 27));
        kce kceVar = this.c2;
        if (kceVar != null) {
            kceVar.O(false);
        }
        ejaVar.b();
        ejaVar2.b();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new hy8(this, (byte) 18), this.K0);
        this.c2 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131754163, null);
    }

    public final void U0(TLRPC.User user, w2c w2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (w2cVar != null && !xg2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                wp7.w1(this.a).R(this.d2, this.R1.id, T, new mv((Object) this, (Object) user, (Object) w2cVar, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            bxc bxcVar = new bxc();
            if (xg2.T(this.R1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                bxcVar.channel = tL_inputChannel;
                TLRPC.Chat chat = this.R1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                bxcVar.channel = new TLRPC.TL_inputChannelEmpty();
            }
            bxcVar.password = w2cVar != null ? w2cVar : new v2c();
            bxcVar.user_id = wp7.w1(this.a).u1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(bxcVar, new dq0((Object) this, (Object) w2cVar, (Object) user, (Object) twoStepVerificationActivity, (Object) bxcVar, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i = xg2.V(this.R1) ? 2131748642 : 2131748633;
        float M = an.M(32.0f);
        y71 y71Var = this.b2;
        float max = Math.max(M, ((y71Var.getWidth() > 0 ? y71Var.getWidth() : an.q.x - an.M(20.0f)) - an.M(16.0f)) - y71Var.getTextPaint().measureText(oo6.M0(i, null)));
        TLObject tLObject = this.U1;
        y71Var.i(oo6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? nee.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", y71Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -an.M(64.0f);
        int i = 0;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                break;
            }
            View childAt = pn9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            y71 y71Var = this.b2;
            if (y71Var != null) {
                y71Var.setColor(fqd.u0(fqd.l7, this.K0));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
