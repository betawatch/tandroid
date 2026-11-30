// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l37 extends LinearLayout {
    public final de0 a;
    public final xb b;
    public final TextView c;
    public final rb0 d;
    public final trb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public l37(Context context, trb trbVar) {
        super(context);
        this.h = false;
        this.e = trbVar;
        setOrientation(0);
        rb0 rb0Var = new rb0((trb) null);
        this.d = rb0Var;
        rb0Var.s(hl.M(18.0f));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(14.0f));
        addView(de0Var, rwe.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        xb xbVar = new xb(context, (byte) 26);
        this.b = xbVar;
        vsb.X(xbVar, xrb.G6, trbVar);
        xbVar.setTextSize(1, 15.0f);
        xbVar.setSingleLine(true);
        xbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        xbVar.setEllipsize(truncateAt);
        addView(xbVar, rwe.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        vsb.X(textView, xrb.A6, trbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, rwe.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof wl) {
                ((wl) drawable).o(this);
            }
            this.f = null;
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = this.f;
        if (drawable != null) {
            int M = hl.M(drawable instanceof wl ? 24.0f : 20.0f);
            int M2 = hl.M(this.f instanceof wl ? -2.0f : 0.0f);
            Drawable drawable2 = this.f;
            xb xbVar = this.b;
            drawable2.setBounds(xbVar.getLeft() + M2, ((xbVar.getBottom() + xbVar.getTop()) - M) / 2, xbVar.getLeft() + M2 + M, ((xbVar.getBottom() + xbVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof wl) {
                ((wl) drawable3).p(System.currentTimeMillis());
            }
            this.f.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        Drawable drawable = this.f;
        if (drawable instanceof wl) {
            ((wl) drawable).b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof wl) {
            ((wl) drawable).o(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(hl.M(52.0f), getHeight() - 1, getWidth() - hl.M(8.0f), getHeight() - 1, xrb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), TLObject.FLAG_30));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        xb xbVar = this.b;
        TextView textView = this.c;
        de0 de0Var = this.a;
        if (chat == null) {
            xbVar.setText("");
            textView.setText("");
            de0Var.setImageDrawable(null);
            return;
        }
        rb0 rb0Var = this.d;
        rb0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto == null || chatPhoto.photo_small == null) {
            de0Var.setImageDrawable(rb0Var);
        } else {
            de0Var.g(chat, rb0Var);
        }
        xbVar.setText(chat.title);
        String K = gd2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        de0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(mu6 mu6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = mu6Var.a;
        if (str == null || !str.startsWith("animated_")) {
            this.f = bw3.g(mu6Var.a);
        } else {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof wl) {
                    ((wl) drawable).o(this);
                    this.f = null;
                }
                wl m = wl.m(wec.t0, Long.parseLong(mu6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = bw3.g(mu6Var.a);
            }
        }
        Drawable drawable2 = this.f;
        xb xbVar = this.b;
        if (drawable2 != null) {
            xbVar.setPadding(hl.M(22.0f), 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(":  ");
            sb.append(mu6Var.b);
            xbVar.setText(sb);
            return;
        }
        xbVar.setPadding(0, 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mu6Var.a);
        sb2.append(":  ");
        sb2.append(mu6Var.b);
        xbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        xb xbVar = this.b;
        if (z) {
            vsb.q(xbVar);
            vsb.q(textView);
            xbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = xrb.G6;
        trb trbVar = this.e;
        vsb.X(xbVar, i, trbVar);
        vsb.X(textView, xrb.A6, trbVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        xb xbVar = this.b;
        TextView textView = this.c;
        de0 de0Var = this.a;
        if (user == null) {
            xbVar.setText("");
            textView.setText("");
            de0Var.setImageDrawable(null);
            return;
        }
        rb0 rb0Var = this.d;
        rb0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
            de0Var.setImageDrawable(rb0Var);
        } else {
            de0Var.g(user, rb0Var);
        }
        xbVar.setText(jfc.r(user));
        if (jfc.p(user) != null) {
            textView.setText("@" + jfc.p(user));
        } else {
            textView.setText("");
        }
        de0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
