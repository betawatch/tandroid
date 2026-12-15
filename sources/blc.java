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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class blc extends FrameLayout implements xxb {
    public final ayb a;
    public final mf0 b;
    public final og0 c;
    public final wva d;
    public final ImageView e;
    public final ad0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public blc(Context context, ayb aybVar) {
        super(context);
        this.r = glc.t0;
        this.x = true;
        this.a = aybVar;
        this.s = eyb.u0(eyb.s6, aybVar);
        this.w = eyb.u0(eyb.h6, aybVar);
        this.f = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = ii6.a0;
        addView(mf0Var, j3f.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        og0 og0Var = new og0(context, (byte) 5);
        this.c = og0Var;
        sv7.i(og0Var);
        gzb.W(og0Var, eyb.A6, aybVar);
        og0Var.setTextSize(17);
        og0Var.setGravity((ii6.a0 ? 5 : 3) | 48);
        boolean z2 = ii6.a0;
        addView(og0Var, j3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.d = wvaVar;
        wvaVar.setTextSize(14);
        wvaVar.setGravity((ii6.a0 ? 5 : 3) | 48);
        boolean z3 = ii6.a0;
        addView(wvaVar, j3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.g6, aybVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = ii6.a0;
        addView(imageView, j3f.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.UserStatus userStatus;
        mf0 mf0Var = this.b;
        wva wvaVar = this.d;
        og0 og0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            og0Var.k("");
            wvaVar.l("", false);
            mf0Var.setImageDrawable(null);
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
        ad0 ad0Var = this.f;
        if (user != null) {
            ad0Var.q(user);
        } else if (chat != null) {
            ad0Var.p(chat);
        } else {
            ad0Var.j(this.n, "#", null, null);
        }
        og0Var.k(user != null ? tlc.r(user) : chat.title);
        if (this.h != null) {
            wvaVar.setTextColor(this.s);
            wvaVar.l(this.h, false);
            if (mf0Var != null) {
                mf0Var.g(user, ad0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                wvaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    wvaVar.l(ii6.M0(2131752921, null), false);
                } else {
                    wvaVar.l(ii6.M0(2131752922, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j == glc.h(i).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || mj7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    wvaVar.setTextColor(this.w);
                    wvaVar.l(ii6.M0(2131747468, null), false);
                } else {
                    wvaVar.setTextColor(this.s);
                    wvaVar.l(ii6.d0(i, user, null, null), false);
                }
            }
            mf0Var.g(user, ad0Var);
        } else if (chat != null) {
            wvaVar.setTextColor(this.s);
            if (!bf2.T(chat) || chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    wvaVar.l(ii6.G(i2, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    wvaVar.l(ii6.M0(2131748360, null), false);
                } else if (bf2.t0(chat)) {
                    wvaVar.l(ii6.M0(2131748356, null), false);
                } else {
                    wvaVar.l(ii6.M0(2131748359, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    wvaVar.l(ii6.G(i3, "Subscribers", new Object[0]), false);
                } else if (bf2.t0(chat)) {
                    wvaVar.l(ii6.M0(2131752282, null), false);
                } else {
                    wvaVar.l(ii6.M0(2131752293, null), false);
                }
            }
            mf0Var.g(chat, ad0Var);
        } else {
            mf0Var.setImageDrawable(ad0Var);
        }
        mf0Var.setRoundRadius(bm.M((chat == null || !chat.forum) ? 24.0f : 14.0f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // xxb
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            ayb aybVar = this.a;
            if (this.x) {
                this.s = eyb.u0(eyb.s6, aybVar);
                this.w = eyb.u0(eyb.h6, aybVar);
            }
            wva wvaVar = this.d;
            if (wvaVar != null) {
                int textColor = wvaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    wvaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    wvaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
