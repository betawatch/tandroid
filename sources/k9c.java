// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class k9c extends LinearLayout {
    public int H;
    public final stb I;
    public j9c J;
    public Drawable K;
    public boolean L;
    public final hn M;
    public rf0 a;
    public rf0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final bf2[] r;
    public final Drawable s;
    public final aw5 w;
    public final int x;
    public e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x048d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k9c(Context context, aw5 aw5Var, int i, long j, f6c f6cVar) {
        super(context);
        String M0;
        String sb;
        int i2;
        String str;
        ug7 ug7Var;
        ug7 ug7Var2;
        int i3;
        bf2[] bf2VarArr;
        Context context2 = context;
        int i4 = i;
        this.r = new bf2[2];
        this.H = -1;
        this.I = new stb(this, (byte) 15);
        this.M = new hn(this, 0L, 350L, i83.h);
        this.x = i4;
        int i5 = ztc.w0;
        this.w = aw5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, cm.M(11.0f), 0, cm.M(11.0f));
        f6c f6cVar2 = f6cVar;
        this.s = j6c.V0(context2, R.drawable.greydivider_bottom, j6c.u0(j6c.V6, f6cVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i4 == 3) {
            boolean z = j < 0;
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = on6.M0(z ? 2131752401 : 2131743273, null);
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 1;
            if (j == 0) {
                tL_messageReplyHeader.reply_to_peer_id = new TLRPC.TL_peerUser();
                tL_message.reply_to.reply_to_peer_id.user_id = ztc.h(ztc.w0).e();
            } else {
                tL_messageReplyHeader.reply_to_peer_id = new TLRPC.TL_peerChannel();
                tL_message.reply_to.reply_to_peer_id.channel_id = -j;
            }
            TLRPC.Message message = new TLRPC.Message();
            tL_message.replyMessage = message;
            message.media = new TLRPC.TL_messageMediaEmpty();
            TLRPC.Message message2 = tL_message.replyMessage;
            if (j == 0) {
                message2.from_id = new TLRPC.TL_peerUser();
                tL_message.replyMessage.from_id.user_id = ztc.h(ztc.w0).e();
                tL_message.replyMessage.peer_id = new TLRPC.TL_peerUser();
                tL_message.replyMessage.peer_id.user_id = ztc.h(ztc.w0).e();
            } else {
                message2.from_id = new TLRPC.TL_peerChannel();
                TLRPC.Message message3 = tL_message.replyMessage;
                long j2 = -j;
                message3.from_id.channel_id = j2;
                message3.peer_id = new TLRPC.TL_peerChannel();
                tL_message.replyMessage.peer_id.channel_id = j2;
            }
            tL_message.replyMessage.message = on6.M0(z ? 2131752398 : 2131743270, null);
            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
            tL_message.media = tL_messageMediaWebPage;
            tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
            TLRPC.WebPage webPage = tL_message.media.webpage;
            webPage.embed_url = "https://telegram.org/";
            webPage.flags |= 2;
            webPage.site_name = on6.M0(R.string.AppName, null);
            TLRPC.WebPage webPage2 = tL_message.media.webpage;
            webPage2.flags |= 4;
            webPage2.title = on6.M0(z ? 2131752399 : 2131743271, null);
            TLRPC.WebPage webPage3 = tL_message.media.webpage;
            webPage3.flags |= 8;
            webPage3.description = on6.M0(z ? 2131752400 : 2131743272, null);
            tL_message.date = currentTimeMillis - 3540;
            tL_message.dialog_id = 1L;
            tL_message.flags = v18.h4;
            if (j == 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = ztc.h(ztc.w0).e();
            } else {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_message.from_id = tL_peerChannel;
                tL_peerChannel.channel_id = -j;
            }
            tL_message.id = 1;
            tL_message.out = false;
            if (j == 0) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_message.peer_id = tL_peerUser2;
                tL_peerUser2.user_id = 0L;
            } else {
                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                tL_message.peer_id = tL_peerChannel2;
                tL_peerChannel2.channel_id = -j;
            }
            ug7 ug7Var3 = new ug7(ztc.w0, tL_message, true, false);
            ug7Var3.w1 = true;
            ug7Var3.l2 = true;
            ug7Var3.S1 = false;
            ug7Var3.T = 1L;
            ug7Var2 = ug7Var3;
        } else if (i4 == 2) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = on6.M0(2131751312, null);
            tL_message2.date = currentTimeMillis - 3540;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = v18.h4;
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_message2.from_id = tL_peerUser3;
            tL_peerUser3.user_id = ztc.h(ztc.w0).e();
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
            tL_message2.peer_id = tL_peerUser4;
            tL_peerUser4.user_id = 0L;
            ug7Var2 = new ug7(ztc.w0, tL_message2, true, false);
            ug7Var2.S1 = false;
            ug7Var2.T = 1L;
            ug7Var2.G = on6.M0(2131751310, null);
            ug7Var2.m2 = context2.getDrawable(R.drawable.dino_pic);
            ug7Var2.e1 = 5;
            ug7Var2.f1 = 0L;
        } else {
            TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
            if (i4 == 0) {
                M0 = on6.M0(2131750559, null);
                tL_message3.message = M0;
            } else {
                M0 = on6.M0(2131747929, null);
                tL_message3.message = M0;
            }
            int indexOf = M0.indexOf("👋");
            if (indexOf >= 0) {
                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                tL_messageEntityCustomEmoji.offset = indexOf;
                tL_messageEntityCustomEmoji.length = 2;
                tL_messageEntityCustomEmoji.document_id = 5386654653003864312L;
                tL_message3.entities.add(tL_messageEntityCustomEmoji);
            }
            int i6 = currentTimeMillis - 3540;
            tL_message3.date = i6;
            tL_message3.dialog_id = 1L;
            tL_message3.flags = v18.h4;
            TLRPC.TL_peerUser tL_peerUser5 = new TLRPC.TL_peerUser();
            tL_message3.from_id = tL_peerUser5;
            tL_peerUser5.user_id = ztc.h(ztc.w0).e();
            tL_message3.id = 1;
            tL_message3.media = new TLRPC.TL_messageMediaEmpty();
            tL_message3.out = true;
            TLRPC.TL_peerUser tL_peerUser6 = new TLRPC.TL_peerUser();
            tL_message3.peer_id = tL_peerUser6;
            tL_peerUser6.user_id = 0L;
            ug7 ug7Var4 = new ug7(ztc.w0, tL_message3, true, false);
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            if (i4 == 0) {
                sb = on6.M0(2131750561, null);
                tL_message4.message = sb;
            } else {
                String M02 = on6.M0(2131747931, null);
                StringBuilder sb2 = new StringBuilder(M02);
                int indexOf2 = M02.indexOf(42);
                int lastIndexOf = M02.lastIndexOf(42);
                if (indexOf2 != -1 && lastIndexOf != -1) {
                    sb2.replace(lastIndexOf, lastIndexOf + 1, "");
                    sb2.replace(indexOf2, indexOf2 + 1, "");
                    TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                    tL_messageEntityTextUrl.offset = indexOf2;
                    tL_messageEntityTextUrl.length = (lastIndexOf - indexOf2) - 1;
                    tL_messageEntityTextUrl.url = "https://telegram.org";
                    tL_message4.entities.add(tL_messageEntityTextUrl);
                }
                sb = sb2.toString();
                tL_message4.message = sb;
            }
            int indexOf3 = sb.indexOf("😎");
            if (indexOf3 >= 0) {
                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji2 = new TLRPC.TL_messageEntityCustomEmoji();
                tL_messageEntityCustomEmoji2.offset = indexOf3;
                tL_messageEntityCustomEmoji2.length = 2;
                tL_messageEntityCustomEmoji2.document_id = 5373141891321699086L;
                tL_message4.entities.add(tL_messageEntityCustomEmoji2);
            }
            tL_message4.date = currentTimeMillis - 2640;
            tL_message4.dialog_id = 1L;
            tL_message4.flags = v18.h4;
            TLRPC.TL_peerUser tL_peerUser7 = new TLRPC.TL_peerUser();
            tL_message4.from_id = tL_peerUser7;
            tL_peerUser7.user_id = ztc.h(ztc.w0).e();
            tL_message4.id = 1;
            tL_message4.media = new TLRPC.TL_messageMediaEmpty();
            tL_message4.out = true;
            TLRPC.TL_peerUser tL_peerUser8 = new TLRPC.TL_peerUser();
            tL_message4.peer_id = tL_peerUser8;
            tL_peerUser8.user_id = 0L;
            ug7 ug7Var5 = new ug7(ztc.w0, tL_message4, true, false);
            ug7Var5.S1 = false;
            ug7Var5.e1 = 5;
            ug7Var5.f1 = 0L;
            ug7Var5.T = 1L;
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (i4 == 0) {
                tL_message5.message = on6.M0(2131750562, null);
            } else {
                tL_message5.message = on6.M0(2131747932, null);
            }
            tL_message5.date = i6;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = v18.n4;
            tL_message5.from_id = new TLRPC.TL_peerUser();
            tL_message5.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message5.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message5.media = new TLRPC.TL_messageMediaEmpty();
            i2 = 0;
            tL_message5.out = false;
            TLRPC.TL_peerUser tL_peerUser9 = new TLRPC.TL_peerUser();
            tL_message5.peer_id = tL_peerUser9;
            tL_peerUser9.user_id = ztc.h(ztc.w0).e();
            ug7 ug7Var6 = new ug7(ztc.w0, tL_message5, true, false);
            if (i4 == 0) {
                str = null;
            } else {
                str = null;
                ug7Var6.D0 = on6.M0(2131747930, null);
            }
            ug7Var6.T = 1L;
            ug7Var6.S1 = false;
            ug7Var6.C = ug7Var4;
            if (i4 == 4) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                String M03 = on6.M0(2131749080, str);
                tL_user.first_name = M03;
                ug7Var6.G = M03;
                ug7Var6.m2 = new ld0(0, tL_user);
            }
            ug7Var = ug7Var6;
            ug7Var2 = ug7Var5;
            i3 = i2;
            while (true) {
                bf2VarArr = this.r;
                if (i3 < bf2VarArr.length) {
                    return;
                }
                int i7 = i4;
                bf2VarArr[i3] = new h9c(this, context2, i5, f6cVar2, context, i7);
                this.r[i3].setDelegate(new it8(this, (byte) 25));
                bf2 bf2Var = this.r[i3];
                bf2Var.l6 = (i7 == 2 || i7 == 4) ? 1 : i2;
                bf2Var.setFullyDraw(true);
                if (i7 == 0) {
                    this.r[i3].Q6 = new le1();
                }
                ug7 ug7Var7 = i3 == 0 ? ug7Var : ug7Var2;
                if (ug7Var7 != null) {
                    this.r[i3].D3(ug7Var7, null, false, false, false, false);
                    addView(this.r[i3], zdf.o(-1, -2));
                }
                i3++;
                context2 = context;
                f6cVar2 = f6cVar;
                i4 = i7;
            }
        }
        ug7Var = null;
        i2 = 0;
        i3 = i2;
        while (true) {
            bf2VarArr = this.r;
            if (i3 < bf2VarArr.length) {
            }
            i3++;
            context2 = context;
            f6cVar2 = f6cVar;
            i4 = i7;
        }
    }

    private Drawable getCompactBackground() {
        int v0 = j6c.v0(null, j6c.oa, false);
        ColorDrawable colorDrawable = this.e;
        if (colorDrawable == null || colorDrawable.getColor() != v0) {
            this.e = new ColorDrawable(v0);
        }
        return this.e;
    }

    public final boolean a() {
        int i = this.x;
        return i == 3 || i == 0;
    }

    public final void b(Canvas canvas, Drawable drawable, int i) {
        drawable.setAlpha(i);
        if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof rt7)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            if (drawable instanceof sf0) {
                this.a = ((sf0) drawable).b(canvas, this);
                return;
            } else {
                drawable.draw(canvas);
                return;
            }
        }
        if (!(drawable instanceof BitmapDrawable)) {
            aqb.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        bitmapDrawable.setFilterBitmap(true);
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            canvas.save();
            float f = 2.0f / cm.p;
            canvas.scale(f, f);
            drawable.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
        } else {
            int measuredHeight = getMeasuredHeight();
            float max = Math.max(getMeasuredWidth() / drawable.getIntrinsicWidth(), measuredHeight / drawable.getIntrinsicHeight());
            int ceil = (int) Math.ceil(drawable.getIntrinsicWidth() * max);
            int ceil2 = (int) Math.ceil(drawable.getIntrinsicHeight() * max);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int i2 = (measuredHeight - ceil2) / 2;
            canvas.save();
            canvas.clipRect(0, 0, ceil, getMeasuredHeight());
            drawable.setBounds(measuredWidth, i2, ceil + measuredWidth, ceil2 + i2);
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.J == null || !canvas.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
        } else {
            this.J.b(canvas);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public bf2[] getCells() {
        return this.r;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            bf2[] bf2VarArr = this.r;
            if (i >= bf2VarArr.length) {
                return;
            }
            bf2VarArr[i].invalidate();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof eb2) {
            ((eb2) drawable).f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rf0 rf0Var = this.a;
        if (rf0Var != null) {
            rf0Var.dispose();
            this.a = null;
        }
        rf0 rf0Var2 = this.b;
        if (rf0Var2 != null) {
            rf0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof eb2) {
            ((eb2) drawable).g(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.K;
        if (drawable == null) {
            drawable = j6c.q0();
        }
        if (j6c.d != null) {
            invalidate();
        }
        boolean z = this.K == null && hwa.C0;
        if (z) {
            drawable = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            this.h = (this.c == null || this.n) ? false : true;
            this.n = false;
        }
        Drawable drawable2 = this.c;
        hn hnVar = this.M;
        if (drawable != drawable2 && drawable != null) {
            if (j6c.f1() || this.L || this.h) {
                this.d = this.c;
                this.b = this.a;
            } else {
                rf0 rf0Var = this.a;
                if (rf0Var != null) {
                    rf0Var.dispose();
                    this.a = null;
                }
            }
            this.c = drawable;
            hnVar.e(true, 0.0f);
        }
        boolean z2 = (this.J == null || this.c == null) ? false : true;
        if (z2) {
            b(canvas, this.c, v18.d4);
            Drawable drawable3 = this.d;
            if (drawable3 != null) {
                this.J.d(canvas, drawable3);
            }
        }
        boolean z3 = this.L;
        aw5 aw5Var = this.w;
        float e = (z3 || this.h) ? hnVar.e(false, 1.0f) : aw5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2 && !z2) {
            Drawable drawable4 = i == 0 ? this.d : this.c;
            if (drawable4 != null) {
                int i2 = (i != 1 || this.d == null || (aw5Var == null && !this.L)) ? 255 : (int) (255.0f * e);
                if (i2 > 0) {
                    b(canvas, drawable4, i2);
                    if (i == 0 && this.d != null && e >= 1.0f) {
                        rf0 rf0Var2 = this.b;
                        if (rf0Var2 != null) {
                            rf0Var2.dispose();
                            this.b = null;
                        }
                        this.d = null;
                        this.h = false;
                        invalidate();
                    }
                }
            }
            i++;
        }
        if ((getParent() instanceof bn9) && ((bn9) getParent()).g1()) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Drawable drawable5 = this.s;
        drawable5.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable5.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setOverrideBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        if ((this.K instanceof eb2) && isAttachedToWindow()) {
            ((eb2) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        j9c j9cVar = this.J;
        if (j9cVar != null) {
            j9cVar.b = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.K || drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }

    public k9c(Context context, aw5 aw5Var, int i) {
        this(context, aw5Var, i, 0L, null);
    }
}
