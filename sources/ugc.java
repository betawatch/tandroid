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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ugc extends FrameLayout implements ptb {
    public final stb a;
    public final bf0 b;
    public final dg0 c;
    public final ura d;
    public final ImageView e;
    public final pc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public ugc(Context context, stb stbVar) {
        super(context);
        this.r = ygc.t0;
        this.x = true;
        this.a = stbVar;
        this.s = wtb.v0(wtb.y6, stbVar);
        this.w = wtb.v0(wtb.n6, stbVar);
        this.f = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z = qf6.a0;
        addView(bf0Var, sye.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        dg0 dg0Var = new dg0(context, (byte) 5);
        this.c = dg0Var;
        es7.i(dg0Var);
        uub.W(dg0Var, wtb.G6, stbVar);
        dg0Var.setTextSize(17);
        dg0Var.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z2 = qf6.a0;
        addView(dg0Var, sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTextSize(14);
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z3 = qf6.a0;
        addView(uraVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = qf6.a0;
        addView(imageView, sye.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        bf0 bf0Var = this.b;
        ura uraVar = this.d;
        dg0 dg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            dg0Var.k("");
            uraVar.l("", false);
            bf0Var.setImageDrawable(null);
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
        pc0 pc0Var = this.f;
        if (user != null) {
            pc0Var.q(user);
        } else if (chat != null) {
            pc0Var.p(chat);
        } else {
            pc0Var.j(this.n, "#", null, null);
        }
        dg0Var.k(user != null ? mhc.r(user) : chat.title);
        if (this.h != null) {
            uraVar.setTextColor(this.s);
            uraVar.l(this.h, false);
            if (bf0Var != null) {
                bf0Var.g(user, pc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                uraVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    uraVar.l(qf6.M0(2131752919, null), false);
                } else {
                    uraVar.l(qf6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == ygc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ah7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    uraVar.setTextColor(this.w);
                    uraVar.l(qf6.M0(2131747540, null), false);
                } else {
                    uraVar.setTextColor(this.s);
                    uraVar.l(qf6.d0(i, user, null, null), false);
                }
            }
            bf0Var.g(user, pc0Var);
        } else if (chat != null) {
            uraVar.setTextColor(this.s);
            if (!oe2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    uraVar.l(qf6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    uraVar.l(qf6.M0(2131748385, null), false);
                } else if (oe2.t0(chat)) {
                    uraVar.l(qf6.M0(2131748381, null), false);
                } else {
                    uraVar.l(qf6.M0(2131748384, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    uraVar.l(qf6.G(i3, "Subscribers", new Object[0]), false);
                } else if (oe2.t0(chat)) {
                    uraVar.l(qf6.M0(2131752280, null), false);
                } else {
                    uraVar.l(qf6.M0(2131752291, null), false);
                }
            }
            bf0Var.g(chat, pc0Var);
        } else {
            bf0Var.setImageDrawable(pc0Var);
        }
        bf0Var.setRoundRadius(pl.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // ptb
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            stb stbVar = this.a;
            if (this.x) {
                this.s = wtb.v0(wtb.y6, stbVar);
                this.w = wtb.v0(wtb.n6, stbVar);
            }
            ura uraVar = this.d;
            if (uraVar != null) {
                int textColor = uraVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    uraVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    uraVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
