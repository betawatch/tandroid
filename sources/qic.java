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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qic extends FrameLayout implements kvb {
    public final nvb a;
    public final gf0 b;
    public final ig0 c;
    public final tta d;
    public final ImageView e;
    public final uc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public qic(Context context, nvb nvbVar) {
        super(context);
        this.r = uic.t0;
        this.x = true;
        this.a = nvbVar;
        this.s = svb.w0(svb.y6, nvbVar);
        this.w = svb.w0(svb.n6, nvbVar);
        this.f = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(24.0f));
        boolean z = fg6.a0;
        addView(gf0Var, n0f.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        ig0 ig0Var = new ig0(context, (byte) 5);
        this.c = ig0Var;
        yt7.i(ig0Var);
        qwb.W(ig0Var, svb.G6, nvbVar);
        ig0Var.setTextSize(17);
        ig0Var.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z2 = fg6.a0;
        addView(ig0Var, n0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTextSize(14);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z3 = fg6.a0;
        addView(ttaVar, n0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.m6, nvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = fg6.a0;
        addView(imageView, n0f.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        gf0 gf0Var = this.b;
        tta ttaVar = this.d;
        ig0 ig0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ig0Var.k("");
            ttaVar.l("", false);
            gf0Var.setImageDrawable(null);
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
        uc0 uc0Var = this.f;
        if (user != null) {
            uc0Var.q(user);
        } else if (chat != null) {
            uc0Var.p(chat);
        } else {
            uc0Var.j(this.n, "#", null, null);
        }
        ig0Var.k(user != null ? ijc.r(user) : chat.title);
        if (this.h != null) {
            ttaVar.setTextColor(this.s);
            ttaVar.l(this.h, false);
            if (gf0Var != null) {
                gf0Var.g(user, uc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                ttaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    ttaVar.l(fg6.M0(2131752920, null), false);
                } else {
                    ttaVar.l(fg6.M0(2131752921, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == uic.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || qh7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    ttaVar.setTextColor(this.w);
                    ttaVar.l(fg6.M0(2131747501, null), false);
                } else {
                    ttaVar.setTextColor(this.s);
                    ttaVar.l(fg6.d0(i, user, null, null), false);
                }
            }
            gf0Var.g(user, uc0Var);
        } else if (chat != null) {
            ttaVar.setTextColor(this.s);
            if (!se2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    ttaVar.l(fg6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    ttaVar.l(fg6.M0(2131748386, null), false);
                } else if (se2.t0(chat)) {
                    ttaVar.l(fg6.M0(2131748382, null), false);
                } else {
                    ttaVar.l(fg6.M0(2131748385, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    ttaVar.l(fg6.G(i3, "Subscribers", new Object[0]), false);
                } else if (se2.t0(chat)) {
                    ttaVar.l(fg6.M0(2131752281, null), false);
                } else {
                    ttaVar.l(fg6.M0(2131752292, null), false);
                }
            }
            gf0Var.g(chat, uc0Var);
        } else {
            gf0Var.setImageDrawable(uc0Var);
        }
        gf0Var.setRoundRadius(ul.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // kvb
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            nvb nvbVar = this.a;
            if (this.x) {
                this.s = svb.w0(svb.y6, nvbVar);
                this.w = svb.w0(svb.n6, nvbVar);
            }
            tta ttaVar = this.d;
            if (ttaVar != null) {
                int textColor = ttaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    ttaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    ttaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
