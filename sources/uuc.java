// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uuc extends FrameLayout implements w6c {
    public final z6c a;
    public final yg0 b;
    public final ai0 c;
    public final q4b d;
    public final ImageView e;
    public final le0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public uuc(Context context, z6c z6cVar) {
        super(context);
        this.r = yuc.w0;
        this.x = true;
        this.a = z6cVar;
        this.s = d7c.u0(d7c.s6, z6cVar);
        this.w = d7c.u0(d7c.h6, z6cVar);
        this.f = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = uo6.a0;
        addView(yg0Var, eff.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 5);
        this.c = ai0Var;
        v28.i(ai0Var);
        f8c.W(ai0Var, d7c.A6, z6cVar);
        ai0Var.setTextSize(17);
        ai0Var.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z2 = uo6.a0;
        addView(ai0Var, eff.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        q4bVar.setTextSize(14);
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z3 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = uo6.a0;
        addView(imageView, eff.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        yg0 yg0Var = this.b;
        q4b q4bVar = this.d;
        ai0 ai0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ai0Var.k("");
            q4bVar.l("", false);
            yg0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof TLRPC.User) {
            user = (TLRPC.User) tLObject;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            user = null;
        } else {
            chat = null;
            user = null;
        }
        le0 le0Var = this.f;
        if (user != null) {
            le0Var.q(user);
        } else if (chat != null) {
            le0Var.p(chat);
        } else {
            le0Var.j(this.n, "#", null, null);
        }
        ai0Var.k(user != null ? lvc.r(user) : chat.title);
        if (this.h != null) {
            q4bVar.setTextColor(this.s);
            q4bVar.l(this.h, false);
            if (yg0Var != null) {
                yg0Var.g(user, le0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                q4bVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    q4bVar.l(uo6.M0(2131752889, null), false);
                } else {
                    q4bVar.l(uo6.M0(2131752890, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == yuc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || cq7.w1(i).f0.containsKey(Long.valueOf(user.id)))) {
                    q4bVar.setTextColor(this.w);
                    q4bVar.l(uo6.M0(2131747391, null), false);
                } else {
                    q4bVar.setTextColor(this.s);
                    q4bVar.l(uo6.d0(i, user, null, null), false);
                }
            }
            yg0Var.g(user, le0Var);
        } else if (chat != null) {
            q4bVar.setTextColor(this.s);
            if (!fh2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    q4bVar.l(uo6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    q4bVar.l(uo6.M0(2131748281, null), false);
                } else if (fh2.t0(chat)) {
                    q4bVar.l(uo6.M0(2131748277, null), false);
                } else {
                    q4bVar.l(uo6.M0(2131748280, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    q4bVar.l(uo6.G(i3, "Subscribers", new Object[0]), false);
                } else if (fh2.t0(chat)) {
                    q4bVar.l(uo6.M0(2131752247, null), false);
                } else {
                    q4bVar.l(uo6.M0(2131752258, null), false);
                }
            }
            yg0Var.g(chat, le0Var);
        } else {
            yg0Var.setImageDrawable(le0Var);
        }
        yg0Var.setRoundRadius(cn.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() != 0) {
            imageView.getVisibility();
        } else {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // w6c
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            z6c z6cVar = this.a;
            if (this.x) {
                this.s = d7c.u0(d7c.s6, z6cVar);
                this.w = d7c.u0(d7c.h6, z6cVar);
            }
            q4b q4bVar = this.d;
            if (q4bVar != null) {
                int textColor = q4bVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    q4bVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    q4bVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
