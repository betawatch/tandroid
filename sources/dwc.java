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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dwc extends FrameLayout implements e8c {
    public final h8c a;
    public final yg0 b;
    public final ai0 c;
    public final p5b d;
    public final ImageView e;
    public final le0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public dwc(Context context, h8c h8cVar) {
        super(context);
        this.r = hwc.w0;
        this.x = true;
        this.a = h8cVar;
        this.s = l8c.u0(l8c.s6, h8cVar);
        this.w = l8c.u0(l8c.h6, h8cVar);
        this.f = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = xo6.a0;
        addView(yg0Var, mgf.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 5);
        this.c = ai0Var;
        j38.i(ai0Var);
        n9c.W(ai0Var, l8c.A6, h8cVar);
        ai0Var.setTextSize(17);
        ai0Var.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z2 = xo6.a0;
        addView(ai0Var, mgf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        p5bVar.setTextSize(14);
        p5bVar.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z3 = xo6.a0;
        addView(p5bVar, mgf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.g6, h8cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = xo6.a0;
        addView(imageView, mgf.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        yg0 yg0Var = this.b;
        p5b p5bVar = this.d;
        ai0 ai0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ai0Var.k("");
            p5bVar.l("", false);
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
        ai0Var.k(user != null ? uwc.r(user) : chat.title);
        if (this.h != null) {
            p5bVar.setTextColor(this.s);
            p5bVar.l(this.h, false);
            if (yg0Var != null) {
                yg0Var.g(user, le0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                p5bVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    p5bVar.l(xo6.M0(2131752889, null), false);
                } else {
                    p5bVar.l(xo6.M0(2131752890, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == hwc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || pq7.v1(i).f0.containsKey(Long.valueOf(user.id)))) {
                    p5bVar.setTextColor(this.w);
                    p5bVar.l(xo6.M0(2131747388, null), false);
                } else {
                    p5bVar.setTextColor(this.s);
                    p5bVar.l(xo6.d0(i, user, null, null), false);
                }
            }
            yg0Var.g(user, le0Var);
        } else if (chat != null) {
            p5bVar.setTextColor(this.s);
            if (!hh2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    p5bVar.l(xo6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    p5bVar.l(xo6.M0(2131748278, null), false);
                } else if (hh2.t0(chat)) {
                    p5bVar.l(xo6.M0(2131748274, null), false);
                } else {
                    p5bVar.l(xo6.M0(2131748277, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    p5bVar.l(xo6.G(i3, "Subscribers", new Object[0]), false);
                } else if (hh2.t0(chat)) {
                    p5bVar.l(xo6.M0(2131752247, null), false);
                } else {
                    p5bVar.l(xo6.M0(2131752258, null), false);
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

    @Override // e8c
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            h8c h8cVar = this.a;
            if (this.x) {
                this.s = l8c.u0(l8c.s6, h8cVar);
                this.w = l8c.u0(l8c.h6, h8cVar);
            }
            p5b p5bVar = this.d;
            if (p5bVar != null) {
                int textColor = p5bVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    p5bVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    p5bVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
