// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class p3c extends LinearLayout {
    public int E;
    public final eyb F;
    public o3c G;
    public Drawable H;
    public boolean I;
    public final gn J;
    public gf0 a;
    public gf0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final yd2[] r;
    public final Drawable s;
    public final tr5 w;
    public final int x;
    public e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p3c(Context context, tr5 tr5Var, int i, long j, k0c k0cVar) {
        super(context);
        String M0;
        String sb;
        int i2;
        String str;
        fc7 fc7Var;
        fc7 fc7Var2;
        int i3;
        yd2[] yd2VarArr;
        Context context2 = context;
        int i4 = i;
        this.r = new yd2[2];
        this.E = -1;
        this.F = new eyb(this, (byte) 7);
        this.J = new gn(this, 0L, 350L, a73.h);
        this.x = i4;
        int i5 = znc.t0;
        this.w = tr5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        k0c k0cVar2 = k0cVar;
        this.s = p0c.W0(context2, R.drawable.greydivider_bottom, p0c.u0(p0c.V6, k0cVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i4 == 3) {
            boolean z = j < 0;
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = wi6.M0(z ? 2131752398 : 2131743228, null);
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 1;
            if (j == 0) {
                tL_messageReplyHeader.reply_to_peer_id = new TLRPC.TL_peerUser();
                tL_message.reply_to.reply_to_peer_id.user_id = znc.h(znc.t0).e();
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
                tL_message.replyMessage.from_id.user_id = znc.h(znc.t0).e();
                tL_message.replyMessage.peer_id = new TLRPC.TL_peerUser();
                tL_message.replyMessage.peer_id.user_id = znc.h(znc.t0).e();
            } else {
                message2.from_id = new TLRPC.TL_peerChannel();
                TLRPC.Message message3 = tL_message.replyMessage;
                long j2 = -j;
                message3.from_id.channel_id = j2;
                message3.peer_id = new TLRPC.TL_peerChannel();
                tL_message.replyMessage.peer_id.channel_id = j2;
            }
            tL_message.replyMessage.message = wi6.M0(z ? 2131752395 : 2131743225, null);
            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
            tL_message.media = tL_messageMediaWebPage;
            tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
            TLRPC.WebPage webPage = tL_message.media.webpage;
            webPage.embed_url = "https://telegram.org/";
            webPage.flags |= 2;
            webPage.site_name = wi6.M0(R.string.AppName, null);
            TLRPC.WebPage webPage2 = tL_message.media.webpage;
            webPage2.flags |= 4;
            webPage2.title = wi6.M0(z ? 2131752396 : 2131743226, null);
            TLRPC.WebPage webPage3 = tL_message.media.webpage;
            webPage3.flags |= 8;
            webPage3.description = wi6.M0(z ? 2131752397 : 2131743227, null);
            tL_message.date = currentTimeMillis - 3540;
            tL_message.dialog_id = 1L;
            tL_message.flags = xw7.h4;
            if (j == 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = znc.h(znc.t0).e();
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
            fc7 fc7Var3 = new fc7(znc.t0, tL_message, true, false);
            fc7Var3.w1 = true;
            fc7Var3.m2 = true;
            fc7Var3.S1 = false;
            fc7Var3.T = 1L;
            fc7Var2 = fc7Var3;
        } else if (i4 == 2) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = wi6.M0(2131751309, null);
            tL_message2.date = currentTimeMillis - 3540;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = xw7.h4;
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_message2.from_id = tL_peerUser3;
            tL_peerUser3.user_id = znc.h(znc.t0).e();
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
            tL_message2.peer_id = tL_peerUser4;
            tL_peerUser4.user_id = 0L;
            fc7Var2 = new fc7(znc.t0, tL_message2, true, false);
            fc7Var2.S1 = false;
            fc7Var2.T = 1L;
            fc7Var2.G = wi6.M0(2131751307, null);
            fc7Var2.n2 = context2.getDrawable(R.drawable.dino_pic);
            fc7Var2.e1 = 5;
            fc7Var2.f1 = 0L;
        } else {
            TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
            if (i4 == 0) {
                M0 = wi6.M0(2131750556, null);
                tL_message3.message = M0;
            } else {
                M0 = wi6.M0(2131747916, null);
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
            tL_message3.flags = xw7.h4;
            TLRPC.TL_peerUser tL_peerUser5 = new TLRPC.TL_peerUser();
            tL_message3.from_id = tL_peerUser5;
            tL_peerUser5.user_id = znc.h(znc.t0).e();
            tL_message3.id = 1;
            tL_message3.media = new TLRPC.TL_messageMediaEmpty();
            tL_message3.out = true;
            TLRPC.TL_peerUser tL_peerUser6 = new TLRPC.TL_peerUser();
            tL_message3.peer_id = tL_peerUser6;
            tL_peerUser6.user_id = 0L;
            fc7 fc7Var4 = new fc7(znc.t0, tL_message3, true, false);
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            if (i4 == 0) {
                sb = wi6.M0(2131750558, null);
                tL_message4.message = sb;
            } else {
                String M02 = wi6.M0(2131747918, null);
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
            tL_message4.flags = xw7.h4;
            TLRPC.TL_peerUser tL_peerUser7 = new TLRPC.TL_peerUser();
            tL_message4.from_id = tL_peerUser7;
            tL_peerUser7.user_id = znc.h(znc.t0).e();
            tL_message4.id = 1;
            tL_message4.media = new TLRPC.TL_messageMediaEmpty();
            tL_message4.out = true;
            TLRPC.TL_peerUser tL_peerUser8 = new TLRPC.TL_peerUser();
            tL_message4.peer_id = tL_peerUser8;
            tL_peerUser8.user_id = 0L;
            fc7 fc7Var5 = new fc7(znc.t0, tL_message4, true, false);
            fc7Var5.S1 = false;
            fc7Var5.e1 = 5;
            fc7Var5.f1 = 0L;
            fc7Var5.T = 1L;
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (i4 == 0) {
                tL_message5.message = wi6.M0(2131750559, null);
            } else {
                tL_message5.message = wi6.M0(2131747919, null);
            }
            tL_message5.date = i6;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = xw7.n4;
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
            tL_peerUser9.user_id = znc.h(znc.t0).e();
            fc7 fc7Var6 = new fc7(znc.t0, tL_message5, true, false);
            if (i4 == 0) {
                str = null;
            } else {
                str = null;
                fc7Var6.D0 = wi6.M0(2131747917, null);
            }
            fc7Var6.T = 1L;
            fc7Var6.S1 = false;
            fc7Var6.C = fc7Var4;
            if (i4 == 0) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                String M03 = wi6.M0(2131749067, str);
                tL_user.first_name = M03;
                fc7Var6.G = M03;
                fc7Var6.n2 = new ad0(0, tL_user);
            }
            if (i4 == 4) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                String M04 = wi6.M0(2131749067, str);
                tL_user2.first_name = M04;
                fc7Var6.G = M04;
                fc7Var6.n2 = new ad0(0, tL_user2);
            }
            fc7Var = fc7Var6;
            fc7Var2 = fc7Var5;
            i3 = i2;
            while (true) {
                yd2VarArr = this.r;
                if (i3 < yd2VarArr.length) {
                    return;
                }
                int i7 = i4;
                yd2VarArr[i3] = new m3c(this, context2, i5, k0cVar2, context, i7);
                this.r[i3].setDelegate(new hm8(this, (byte) 26));
                yd2 yd2Var = this.r[i3];
                yd2Var.i6 = (i7 == 2 || i7 == 4) ? 1 : i2;
                yd2Var.setFullyDraw(true);
                if (i7 == 0) {
                    this.r[i3].N6 = new xd2();
                }
                fc7 fc7Var7 = i3 == 0 ? fc7Var : fc7Var2;
                if (fc7Var7 != null) {
                    this.r[i3].K3(fc7Var7, null, false, false, false);
                    addView(this.r[i3], o6f.o(-1, -2));
                }
                i3++;
                context2 = context;
                k0cVar2 = k0cVar;
                i4 = i7;
            }
        }
        fc7Var = null;
        i2 = 0;
        i3 = i2;
        while (true) {
            yd2VarArr = this.r;
            if (i3 < yd2VarArr.length) {
            }
            i3++;
            context2 = context;
            k0cVar2 = k0cVar;
            i4 = i7;
        }
    }

    private Drawable getCompactBackground() {
        int v0 = p0c.v0(null, p0c.oa, false);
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
        if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof cp7)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            if (drawable instanceof hf0) {
                this.a = ((hf0) drawable).b(canvas, this);
                return;
            } else {
                drawable.draw(canvas);
                return;
            }
        }
        if (!(drawable instanceof BitmapDrawable)) {
            hkb.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        bitmapDrawable.setFilterBitmap(true);
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            canvas.save();
            float f = 2.0f / bm.p;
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x036a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        o3c o3cVar;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        char c;
        RectF[] rectFArr;
        float f4;
        float f5;
        float f6;
        float l;
        o3c o3cVar2;
        RectF rectF4;
        RectF[] rectFArr2;
        char c2;
        int i3;
        n3c n3cVar;
        o3c o3cVar3;
        float f7;
        n3c n3cVar2;
        float f8;
        RectF rectF5;
        float f9;
        float f10;
        float f11;
        Canvas canvas2 = canvas;
        if (this.G == null || !canvas2.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
            return;
        }
        o3c o3cVar4 = this.G;
        RectF rectF6 = o3cVar4.i;
        RectF rectF7 = o3cVar4.h;
        RectF rectF8 = o3cVar4.g;
        RectF rectF9 = o3cVar4.f;
        float f12 = o3cVar4.b;
        boolean z = false;
        int i4 = 0;
        while (true) {
            yd2[] yd2VarArr = o3cVar4.q.r;
            if (i4 >= yd2VarArr.length) {
                invalidate();
                return;
            }
            yd2 yd2Var = yd2VarArr[i4];
            n3c n3cVar3 = o3cVar4.d[i4];
            n3c n3cVar4 = o3cVar4.e[i4];
            if (yd2Var != null && n3cVar3 != null) {
                RectF[] rectFArr3 = n3cVar3.b;
                if (yd2Var.getMessageObject() != null && yd2Var.Q1(z) != null) {
                    fe2 transitionParams = yd2Var.getTransitionParams();
                    i = z;
                    if (transitionParams.L0 || transitionParams.H0 || transitionParams.L1 != 1.0f) {
                        transitionParams.e();
                    }
                    n3cVar4.a(yd2Var);
                    RectF[] rectFArr4 = n3cVar4.b;
                    float f13 = (n3cVar4.h + n3cVar4.j) - (n3cVar3.h + n3cVar3.j);
                    float f14 = (n3cVar4.i + n3cVar4.k) - (n3cVar3.i + n3cVar3.k);
                    rectF9.set(rectFArr3[i]);
                    rectF9.offset(n3cVar3.h, n3cVar3.i);
                    rectF8.set(rectFArr4[i]);
                    rectF8.offset(n3cVar4.h, n3cVar4.i);
                    i2 = i4;
                    if (n3cVar3.l) {
                        f2 = 0.06f;
                    } else {
                        rectF9.set(rectF8);
                        f2 = 0.06f;
                        rectF9.offset(-f13, -f14);
                        rectF9.inset(rectF9.width() * 0.06f, 0.0f);
                    }
                    if (!n3cVar4.l) {
                        rectF8.set(rectF9);
                        rectF8.offset(f13, f14);
                        rectF8.inset(rectF8.width() * f2, 0.0f);
                    }
                    o3c.j(f12, rectF7, rectF9, rectF8);
                    rectF6.set(rectF7);
                    if (n3cVar3.l) {
                        f3 = f14;
                        o3cVar4.c(canvas2, n3cVar3.a[i], rectFArr3[i], n3cVar4.l ? 1.0f - o3c.l(f12, 0.4f, 0.8f) : 1.0f - f12);
                    } else {
                        f3 = f14;
                    }
                    if (n3cVar4.l) {
                        o3cVar4.c(canvas2, n3cVar4.a[i], rectFArr4[i], n3cVar3.l ? o3c.l(f12, 0.0f, 0.5f) : f12);
                    }
                    if (n3cVar3.l) {
                        c = 7;
                        o3cVar4.c(canvas2, n3cVar3.a[7], rectFArr3[i], 1.0f - o3c.l(f12, 0.0f, 0.35f));
                    } else {
                        c = 7;
                    }
                    if (n3cVar4.l) {
                        rectFArr = rectFArr4;
                        o3cVar4.c(canvas2, n3cVar4.a[c], rectFArr4[i], o3c.l(f12, 0.65f, 1.0f));
                    } else {
                        rectFArr = rectFArr4;
                    }
                    int i5 = (!n3cVar3.l || rectFArr3[1].isEmpty()) ? i : 1;
                    int i6 = (!n3cVar4.l || rectFArr[1].isEmpty()) ? i : 1;
                    if (i5 != 0) {
                        float l2 = o3c.l(f12, 0.0f, 0.6f);
                        rectF9.set(rectFArr3[1]);
                        rectF9.offset(n3cVar3.h, n3cVar3.i);
                        o3c.k(rectF8, n3cVar4, rectF9);
                        o3c.i(rectF8, n3cVar3);
                        o3c.j(l2, rectF7, rectF9, rectF8);
                        rectF7.left = bm.V1(rectF9.left, rectF8.left, f12);
                        f4 = 1.0f;
                        o3cVar4.c(canvas2, n3cVar3.a[1], rectFArr3[1], 1.0f - l2);
                    } else {
                        f4 = 1.0f;
                    }
                    if (i6 != 0) {
                        float l3 = o3c.l(f12, 0.25f, f4);
                        rectF8.set(rectFArr[1]);
                        rectF8.offset(n3cVar4.h, n3cVar4.i);
                        o3c.k(rectF9, n3cVar3, rectF8);
                        o3c.i(rectF9, n3cVar4);
                        o3c.j(l3, rectF7, rectF9, rectF8);
                        rectF7.left = bm.V1(rectF9.left, rectF8.left, f12);
                        o3cVar4.c(canvas2, n3cVar4.a[1], rectFArr[1], l3);
                    }
                    a73 a73Var = a73.j;
                    if (n3cVar4.l) {
                        f6 = 0.0f;
                        l = o3c.l(f12, 0.0f, 0.6f);
                        f5 = 1.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        l = o3c.l(f12, 0.4f, 1.0f);
                    }
                    float interpolation = a73Var.getInterpolation(l);
                    float interpolation2 = a73Var.getInterpolation(n3cVar4.l ? o3c.l(f12, 0.3f, f5) : o3c.l(f12, f6, 0.7f));
                    RectF rectF10 = rectFArr3[2];
                    RectF rectF11 = rectFArr[2];
                    if (rectF10.isEmpty() || rectF11.isEmpty()) {
                        o3cVar2 = o3cVar4;
                        rectF4 = rectF10;
                        rectFArr2 = rectFArr3;
                        c2 = 2;
                    } else {
                        c2 = 2;
                        StaticLayout staticLayout = n3cVar3.e;
                        if (staticLayout == null || n3cVar4.e == null) {
                            o3cVar2 = o3cVar4;
                            rectF4 = rectF10;
                            rectFArr2 = rectFArr3;
                        } else {
                            CharSequence text = staticLayout.getText();
                            CharSequence text2 = n3cVar4.e.getText();
                            o3cVar2 = o3cVar4;
                            rectF4 = rectF10;
                            i3 = i;
                            while (i3 < text.length() && i3 < text2.length()) {
                                rectFArr2 = rectFArr3;
                                if (text.charAt(i3) != text2.charAt(i3)) {
                                    break;
                                }
                                i3++;
                                rectFArr3 = rectFArr2;
                            }
                            rectFArr2 = rectFArr3;
                            while (i3 > 0 && Character.isWhitespace(text.charAt(i3 - 1))) {
                                i3--;
                            }
                            if (i3 > 0) {
                                n3cVar3.b(i3);
                                n3cVar4.b(i3);
                                float f15 = n3cVar3.g;
                                float f16 = n3cVar3.f;
                                if (f15 > f16) {
                                    float f17 = n3cVar4.g;
                                    float f18 = n3cVar4.f;
                                    if (f17 > f18) {
                                        float V1 = bm.V1(n3cVar3.h + f16, n3cVar4.h + f18, f12);
                                        float V12 = bm.V1(rectF4.centerY() + n3cVar3.i, rectF11.centerY() + n3cVar4.i, interpolation);
                                        float V13 = bm.V1(n3cVar3.g - n3cVar3.f, n3cVar4.g - n3cVar4.f, f12);
                                        rectF = rectF7;
                                        rectF2 = rectF8;
                                        f7 = interpolation;
                                        o3c o3cVar5 = o3cVar2;
                                        o3cVar5.d(canvas, n3cVar3, V1, V12, V13, 1.0f - o3c.l(f12, 0.45f, 0.8f), 1.0f - o3c.l(f12, 0.0f, 0.35f));
                                        n3cVar = n3cVar3;
                                        o3cVar5.d(canvas, n3cVar4, V1, V12, V13, o3c.l(f12, 0.2f, 0.55f), o3c.l(f12, 0.55f, 0.95f));
                                        o3cVar3 = o3cVar5;
                                        n3cVar2 = n3cVar4;
                                        rectF3 = rectF9;
                                        f8 = f13;
                                        o3c.a(canvas, n3cVar.a[4], n3cVar.h, n3cVar.i, 1.0f - o3c.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        if (!rectFArr[4].isEmpty()) {
                                            float l4 = o3c.l(f12, 0.4f, 1.0f);
                                            o3c.a(canvas, n3cVar2.a[4], n3cVar2.h, n3cVar2.i, l4, bm.V1(0.5f, 1.0f, l4), rectFArr[4].centerX(), rectFArr[4].centerY());
                                        }
                                        rectF5 = rectFArr2[3];
                                        RectF rectF12 = rectFArr[3];
                                        if (!rectF5.isEmpty() || rectF12.isEmpty()) {
                                            o3c.a(canvas, n3cVar.a[3], n3cVar.h, n3cVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                                            float f19 = f12;
                                            o3c.a(canvas, n3cVar2.a[3], n3cVar2.h, n3cVar2.i, f19, 1.0f, 0.0f, 0.0f);
                                            f9 = f19;
                                        } else {
                                            float V14 = bm.V1(n3cVar.h + rectF5.left, n3cVar2.h + rectF12.left, interpolation2);
                                            float V15 = bm.V1(rectF5.centerY() + n3cVar.i, rectF12.centerY() + n3cVar2.i, f7);
                                            float V16 = bm.V1(rectF5.width(), rectF12.width(), interpolation2);
                                            o3c.f(canvas, n3cVar.a[3], V14, V15, rectF5.left, rectF5.centerY(), V16 / rectF5.width(), 1.0f - o3c.l(f12, 0.44f, 0.58f));
                                            o3c.f(canvas, n3cVar2.a[3], V14, V15, rectF12.left, rectF12.centerY(), V16 / rectF12.width(), o3c.l(f12, 0.36f, 0.5f));
                                            f9 = f12;
                                        }
                                        float f20 = f3;
                                        float f21 = f8;
                                        o3c.h(canvas, n3cVar, 8, f21, f20, f9);
                                        o3c.g(canvas, n3cVar2, 8, f21, f20, f9);
                                        float f22 = f9;
                                        float f23 = f8 * f22;
                                        float f24 = f3 * f22;
                                        o3c o3cVar6 = o3cVar3;
                                        o3cVar6.b(canvas, n3cVar, n3cVar.h + f23, n3cVar.i + f24, 1.0f - o3c.l(f22, 0.0f, 0.35f));
                                        float f25 = 1.0f - f22;
                                        float f26 = f8 * f25;
                                        float f27 = f3 * f25;
                                        o3cVar6.b(canvas, n3cVar2, n3cVar2.h - f26, n3cVar2.i - f27, o3c.l(f22, 0.65f, 1.0f));
                                        o3cVar = o3cVar6;
                                        o3c.a(canvas, n3cVar.a[5], n3cVar.h + f23, n3cVar.i + f24, 1.0f - o3c.l(f22, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                                        o3c.a(canvas, n3cVar2.a[5], n3cVar2.h - f26, n3cVar2.i - f27, o3c.l(f22, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        RectF rectF13 = rectFArr2[6];
                                        RectF rectF14 = rectFArr[6];
                                        if (n3cVar.l || !n3cVar2.l || rectF13.isEmpty() || rectF14.isEmpty()) {
                                            if (n3cVar.l) {
                                                o3c.a(canvas, n3cVar.a[6], n3cVar.h, n3cVar.i, 1.0f - o3c.l(f22, 0.0f, 0.25f), 1.0f, 0.0f, 0.0f);
                                                f10 = f3;
                                                f11 = f8;
                                            } else {
                                                f10 = f3;
                                                f11 = f8;
                                                o3c.h(canvas, n3cVar, 6, f11, f10, f22);
                                            }
                                            if (n3cVar2.l) {
                                                o3c.a(canvas, n3cVar2.a[6], n3cVar2.h, n3cVar2.i, o3c.l(f22, 0.75f, 1.0f), 1.0f, 0.0f, 0.0f);
                                                f = f22;
                                            } else {
                                                f = f22;
                                                o3c.g(canvas, n3cVar2, 6, f11, f10, f);
                                            }
                                        } else {
                                            float f28 = rectF13.right;
                                            RectF rectF15 = rectFArr2[i];
                                            float f29 = f28 - rectF15.right;
                                            float f30 = rectF13.bottom - rectF15.bottom;
                                            float f31 = rectF14.right;
                                            RectF rectF16 = rectFArr[i];
                                            float f32 = f31 - rectF16.right;
                                            float f33 = rectF14.bottom - rectF16.bottom;
                                            float V17 = bm.V1(f29, f32, f22) + rectF6.right;
                                            float V18 = bm.V1(f30, f33, f22) + rectF6.bottom;
                                            o3c.a(canvas, n3cVar.a[6], V17 - rectF13.right, V18 - rectF13.bottom, f25, 1.0f, 0.0f, 0.0f);
                                            o3c.a(canvas, n3cVar2.a[6], V17 - rectF14.right, V18 - rectF14.bottom, f22, 1.0f, 0.0f, 0.0f);
                                            f = f22;
                                        }
                                        i4 = i2 + 1;
                                        canvas2 = canvas;
                                        f12 = f;
                                        z = i;
                                        rectF9 = rectF3;
                                        rectF7 = rectF;
                                        rectF8 = rectF2;
                                        o3cVar4 = o3cVar;
                                    }
                                }
                            }
                            n3cVar = n3cVar3;
                            rectF = rectF7;
                            rectF2 = rectF8;
                            o3cVar3 = o3cVar2;
                            f7 = interpolation;
                            rectF3 = rectF9;
                            n3cVar2 = n3cVar4;
                            f8 = f13;
                            o3c.a(canvas, n3cVar.a[c2], n3cVar.h, n3cVar.i, 1.0f - o3c.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                            o3c.a(canvas, n3cVar2.a[c2], n3cVar2.h, n3cVar2.i, o3c.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                            o3c.a(canvas, n3cVar.a[4], n3cVar.h, n3cVar.i, 1.0f - o3c.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                            if (!rectFArr[4].isEmpty()) {
                            }
                            rectF5 = rectFArr2[3];
                            RectF rectF122 = rectFArr[3];
                            if (rectF5.isEmpty()) {
                            }
                            o3c.a(canvas, n3cVar.a[3], n3cVar.h, n3cVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                            float f192 = f12;
                            o3c.a(canvas, n3cVar2.a[3], n3cVar2.h, n3cVar2.i, f192, 1.0f, 0.0f, 0.0f);
                            f9 = f192;
                            float f202 = f3;
                            float f212 = f8;
                            o3c.h(canvas, n3cVar, 8, f212, f202, f9);
                            o3c.g(canvas, n3cVar2, 8, f212, f202, f9);
                            float f222 = f9;
                            float f232 = f8 * f222;
                            float f242 = f3 * f222;
                            o3c o3cVar62 = o3cVar3;
                            o3cVar62.b(canvas, n3cVar, n3cVar.h + f232, n3cVar.i + f242, 1.0f - o3c.l(f222, 0.0f, 0.35f));
                            float f252 = 1.0f - f222;
                            float f262 = f8 * f252;
                            float f272 = f3 * f252;
                            o3cVar62.b(canvas, n3cVar2, n3cVar2.h - f262, n3cVar2.i - f272, o3c.l(f222, 0.65f, 1.0f));
                            o3cVar = o3cVar62;
                            o3c.a(canvas, n3cVar.a[5], n3cVar.h + f232, n3cVar.i + f242, 1.0f - o3c.l(f222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                            o3c.a(canvas, n3cVar2.a[5], n3cVar2.h - f262, n3cVar2.i - f272, o3c.l(f222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                            RectF rectF132 = rectFArr2[6];
                            RectF rectF142 = rectFArr[6];
                            if (n3cVar.l) {
                            }
                            if (n3cVar.l) {
                            }
                            if (n3cVar2.l) {
                            }
                            i4 = i2 + 1;
                            canvas2 = canvas;
                            f12 = f;
                            z = i;
                            rectF9 = rectF3;
                            rectF7 = rectF;
                            rectF8 = rectF2;
                            o3cVar4 = o3cVar;
                        }
                    }
                    i3 = i;
                    if (i3 > 0) {
                    }
                    n3cVar = n3cVar3;
                    rectF = rectF7;
                    rectF2 = rectF8;
                    o3cVar3 = o3cVar2;
                    f7 = interpolation;
                    rectF3 = rectF9;
                    n3cVar2 = n3cVar4;
                    f8 = f13;
                    o3c.a(canvas, n3cVar.a[c2], n3cVar.h, n3cVar.i, 1.0f - o3c.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                    o3c.a(canvas, n3cVar2.a[c2], n3cVar2.h, n3cVar2.i, o3c.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                    o3c.a(canvas, n3cVar.a[4], n3cVar.h, n3cVar.i, 1.0f - o3c.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                    if (!rectFArr[4].isEmpty()) {
                    }
                    rectF5 = rectFArr2[3];
                    RectF rectF1222 = rectFArr[3];
                    if (rectF5.isEmpty()) {
                    }
                    o3c.a(canvas, n3cVar.a[3], n3cVar.h, n3cVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                    float f1922 = f12;
                    o3c.a(canvas, n3cVar2.a[3], n3cVar2.h, n3cVar2.i, f1922, 1.0f, 0.0f, 0.0f);
                    f9 = f1922;
                    float f2022 = f3;
                    float f2122 = f8;
                    o3c.h(canvas, n3cVar, 8, f2122, f2022, f9);
                    o3c.g(canvas, n3cVar2, 8, f2122, f2022, f9);
                    float f2222 = f9;
                    float f2322 = f8 * f2222;
                    float f2422 = f3 * f2222;
                    o3c o3cVar622 = o3cVar3;
                    o3cVar622.b(canvas, n3cVar, n3cVar.h + f2322, n3cVar.i + f2422, 1.0f - o3c.l(f2222, 0.0f, 0.35f));
                    float f2522 = 1.0f - f2222;
                    float f2622 = f8 * f2522;
                    float f2722 = f3 * f2522;
                    o3cVar622.b(canvas, n3cVar2, n3cVar2.h - f2622, n3cVar2.i - f2722, o3c.l(f2222, 0.65f, 1.0f));
                    o3cVar = o3cVar622;
                    o3c.a(canvas, n3cVar.a[5], n3cVar.h + f2322, n3cVar.i + f2422, 1.0f - o3c.l(f2222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                    o3c.a(canvas, n3cVar2.a[5], n3cVar2.h - f2622, n3cVar2.i - f2722, o3c.l(f2222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                    RectF rectF1322 = rectFArr2[6];
                    RectF rectF1422 = rectFArr[6];
                    if (n3cVar.l) {
                    }
                    if (n3cVar.l) {
                    }
                    if (n3cVar2.l) {
                    }
                    i4 = i2 + 1;
                    canvas2 = canvas;
                    f12 = f;
                    z = i;
                    rectF9 = rectF3;
                    rectF7 = rectF;
                    rectF8 = rectF2;
                    o3cVar4 = o3cVar;
                }
            }
            o3cVar = o3cVar4;
            rectF = rectF7;
            rectF2 = rectF8;
            rectF3 = rectF9;
            f = f12;
            i = z;
            i2 = i4;
            i4 = i2 + 1;
            canvas2 = canvas;
            f12 = f;
            z = i;
            rectF9 = rectF3;
            rectF7 = rectF;
            rectF8 = rectF2;
            o3cVar4 = o3cVar;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public yd2[] getCells() {
        return this.r;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            yd2[] yd2VarArr = this.r;
            if (i >= yd2VarArr.length) {
                return;
            }
            yd2VarArr[i].invalidate();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.H;
        if (drawable instanceof aa2) {
            ((aa2) drawable).f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gf0 gf0Var = this.a;
        if (gf0Var != null) {
            gf0Var.dispose();
            this.a = null;
        }
        gf0 gf0Var2 = this.b;
        if (gf0Var2 != null) {
            gf0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.H;
        if (drawable instanceof aa2) {
            ((aa2) drawable).g(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.H;
        if (drawable == null) {
            drawable = p0c.r0();
        }
        if (p0c.d != null) {
            invalidate();
        }
        boolean z = this.H == null && hqa.B0;
        if (z) {
            drawable = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            this.h = (this.c == null || this.n) ? false : true;
            this.n = false;
        }
        Drawable drawable2 = this.c;
        gn gnVar = this.J;
        if (drawable != drawable2 && drawable != null) {
            if (p0c.f1() || this.I || this.h) {
                this.d = this.c;
                this.b = this.a;
            } else {
                gf0 gf0Var = this.a;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    this.a = null;
                }
            }
            this.c = drawable;
            gnVar.f(true, 0.0f);
        }
        boolean z2 = (this.G == null || this.c == null) ? false : true;
        if (z2) {
            b(canvas, this.c, xw7.d4);
            Drawable drawable3 = this.d;
            if (drawable3 != null) {
                this.G.e(canvas, drawable3);
            }
        }
        boolean z3 = this.I;
        tr5 tr5Var = this.w;
        float f = (z3 || this.h) ? gnVar.f(false, 1.0f) : tr5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2 && !z2) {
            Drawable drawable4 = i == 0 ? this.d : this.c;
            if (drawable4 != null) {
                int i2 = (i != 1 || this.d == null || (tr5Var == null && !this.I)) ? 255 : (int) (255.0f * f);
                if (i2 > 0) {
                    b(canvas, drawable4, i2);
                    if (i == 0 && this.d != null && f >= 1.0f) {
                        gf0 gf0Var2 = this.b;
                        if (gf0Var2 != null) {
                            gf0Var2.dispose();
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
        if ((getParent() instanceof bi9) && ((bi9) getParent()).h1()) {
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
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        if ((this.H instanceof aa2) && isAttachedToWindow()) {
            ((aa2) this.H).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        o3c o3cVar = this.G;
        if (o3cVar != null) {
            o3cVar.b = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.H || drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }

    public p3c(Context context, tr5 tr5Var, int i) {
        this(context, tr5Var, i, 0L, null);
    }
}
