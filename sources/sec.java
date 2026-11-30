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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sec extends FrameLayout implements qrb {
    public final trb a;
    public final de0 b;
    public final ff0 c;
    public final xpa d;
    public final ImageView e;
    public final rb0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public sec(Context context, trb trbVar) {
        super(context);
        this.r = wec.t0;
        this.x = true;
        this.a = trbVar;
        this.s = xrb.v0(xrb.y6, trbVar);
        this.w = xrb.v0(xrb.n6, trbVar);
        this.f = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(24.0f));
        boolean z = xd6.a0;
        addView(de0Var, rwe.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        ff0 ff0Var = new ff0(context, (byte) 5);
        this.c = ff0Var;
        lq7.i(ff0Var);
        vsb.W(ff0Var, xrb.G6, trbVar);
        ff0Var.setTextSize(17);
        ff0Var.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z2 = xd6.a0;
        addView(ff0Var, rwe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.d = xpaVar;
        xpaVar.setTextSize(14);
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z3 = xd6.a0;
        addView(xpaVar, rwe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.m6, trbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = xd6.a0;
        addView(imageView, rwe.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        de0 de0Var = this.b;
        xpa xpaVar = this.d;
        ff0 ff0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ff0Var.k("");
            xpaVar.l("", false);
            de0Var.setImageDrawable(null);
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
        rb0 rb0Var = this.f;
        if (user != null) {
            rb0Var.q(user);
        } else if (chat != null) {
            rb0Var.p(chat);
        } else {
            rb0Var.j(this.n, "#", null, null);
        }
        ff0Var.k(user != null ? jfc.r(user) : chat.title);
        if (this.h != null) {
            xpaVar.setTextColor(this.s);
            xpaVar.l(this.h, false);
            if (de0Var != null) {
                de0Var.g(user, rb0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                xpaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    xpaVar.l(xd6.M0(2131752919, null), false);
                } else {
                    xpaVar.l(xd6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == wec.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ef7.s1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    xpaVar.setTextColor(this.w);
                    xpaVar.l(xd6.M0(2131747545, null), false);
                } else {
                    xpaVar.setTextColor(this.s);
                    xpaVar.l(xd6.d0(i, user, null, null), false);
                }
            }
            de0Var.g(user, rb0Var);
        } else if (chat != null) {
            xpaVar.setTextColor(this.s);
            if (!gd2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    xpaVar.l(xd6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    xpaVar.l(xd6.M0(2131748388, null), false);
                } else if (gd2.t0(chat)) {
                    xpaVar.l(xd6.M0(2131748384, null), false);
                } else {
                    xpaVar.l(xd6.M0(2131748387, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    xpaVar.l(xd6.G(i3, "Subscribers", new Object[0]), false);
                } else if (gd2.t0(chat)) {
                    xpaVar.l(xd6.M0(2131752280, null), false);
                } else {
                    xpaVar.l(xd6.M0(2131752291, null), false);
                }
            }
            de0Var.g(chat, rb0Var);
        } else {
            de0Var.setImageDrawable(rb0Var);
        }
        de0Var.setRoundRadius(hl.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // qrb
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            trb trbVar = this.a;
            if (this.x) {
                this.s = xrb.v0(xrb.y6, trbVar);
                this.w = xrb.v0(xrb.n6, trbVar);
            }
            xpa xpaVar = this.d;
            if (xpaVar != null) {
                int textColor = xpaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    xpaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    xpaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
