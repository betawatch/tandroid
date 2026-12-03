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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ugc extends FrameLayout implements ptb {
    public final stb a;
    public final af0 b;
    public final cg0 c;
    public final ura d;
    public final ImageView e;
    public final oc0 f;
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
        this.s = xtb.v0(xtb.y6, stbVar);
        this.w = xtb.v0(xtb.n6, stbVar);
        this.f = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z = pf6.a0;
        addView(af0Var, tye.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context, (byte) 5);
        this.c = cg0Var;
        es7.i(cg0Var);
        vub.W(cg0Var, xtb.G6, stbVar);
        cg0Var.setTextSize(17);
        cg0Var.setGravity((pf6.a0 ? 5 : 3) | 48);
        boolean z2 = pf6.a0;
        addView(cg0Var, tye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTextSize(14);
        uraVar.setGravity((pf6.a0 ? 5 : 3) | 48);
        boolean z3 = pf6.a0;
        addView(uraVar, tye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.m6, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = pf6.a0;
        addView(imageView, tye.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        af0 af0Var = this.b;
        ura uraVar = this.d;
        cg0 cg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            cg0Var.k("");
            uraVar.l("", false);
            af0Var.setImageDrawable(null);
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
        oc0 oc0Var = this.f;
        if (user != null) {
            oc0Var.q(user);
        } else if (chat != null) {
            oc0Var.p(chat);
        } else {
            oc0Var.j(this.n, "#", null, null);
        }
        cg0Var.k(user != null ? mhc.r(user) : chat.title);
        if (this.h != null) {
            uraVar.setTextColor(this.s);
            uraVar.l(this.h, false);
            if (af0Var != null) {
                af0Var.g(user, oc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                uraVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    uraVar.l(pf6.M0(2131752919, null), false);
                } else {
                    uraVar.l(pf6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == ygc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || zg7.s1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    uraVar.setTextColor(this.w);
                    uraVar.l(pf6.M0(2131747540, null), false);
                } else {
                    uraVar.setTextColor(this.s);
                    uraVar.l(pf6.d0(i, user, null, null), false);
                }
            }
            af0Var.g(user, oc0Var);
        } else if (chat != null) {
            uraVar.setTextColor(this.s);
            if (!ne2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    uraVar.l(pf6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    uraVar.l(pf6.M0(2131748385, null), false);
                } else if (ne2.t0(chat)) {
                    uraVar.l(pf6.M0(2131748381, null), false);
                } else {
                    uraVar.l(pf6.M0(2131748384, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    uraVar.l(pf6.G(i3, "Subscribers", new Object[0]), false);
                } else if (ne2.t0(chat)) {
                    uraVar.l(pf6.M0(2131752280, null), false);
                } else {
                    uraVar.l(pf6.M0(2131752291, null), false);
                }
            }
            af0Var.g(chat, oc0Var);
        } else {
            af0Var.setImageDrawable(oc0Var);
        }
        af0Var.setRoundRadius(ol.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(70.0f), TLObject.FLAG_30));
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
                this.s = xtb.v0(xtb.y6, stbVar);
                this.w = xtb.v0(xtb.n6, stbVar);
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
