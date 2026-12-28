// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ule extends LinearLayout {
    public int H;
    public final ghb I;
    public tle J;
    public Drawable K;
    public boolean L;
    public final sn M;
    public vf0 a;
    public vf0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final od2[] r;
    public final Drawable s;
    public final jr5 w;
    public final int x;
    public e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ule(Context context, jr5 jr5Var, int i, long j, wie wieVar) {
        super(context);
        Context context2;
        String M0;
        String sb;
        String str;
        int i2;
        int i3;
        xa7 xa7Var;
        xa7 xa7Var2;
        int i4 = i;
        this.r = new od2[2];
        this.H = -1;
        this.I = new ghb(this, (byte) 21);
        this.M = new sn(this, 0L, 350L, h63.h);
        this.x = i4;
        int i5 = b6f.w0;
        this.w = jr5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        wie wieVar2 = wieVar;
        this.s = aje.X0(context, R.drawable.greydivider_bottom, aje.u0(aje.V6, wieVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i4 == 3) {
            boolean z = j < 0;
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = ki6.M0(z ? 2131752366 : 2131743200, null);
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 1;
            if (j == 0) {
                tL_messageReplyHeader.reply_to_peer_id = new tic();
                tL_message.reply_to.reply_to_peer_id.user_id = b6f.h(b6f.w0).e();
            } else {
                tL_messageReplyHeader.reply_to_peer_id = new pic();
                tL_message.reply_to.reply_to_peer_id.channel_id = -j;
            }
            TLRPC.Message message = new TLRPC.Message();
            tL_message.replyMessage = message;
            message.media = new TLRPC.TL_messageMediaEmpty();
            TLRPC.Message message2 = tL_message.replyMessage;
            if (j == 0) {
                message2.from_id = new tic();
                tL_message.replyMessage.from_id.user_id = b6f.h(b6f.w0).e();
                tL_message.replyMessage.peer_id = new tic();
                tL_message.replyMessage.peer_id.user_id = b6f.h(b6f.w0).e();
            } else {
                message2.from_id = new pic();
                TLRPC.Message message3 = tL_message.replyMessage;
                long j2 = -j;
                message3.from_id.channel_id = j2;
                message3.peer_id = new pic();
                tL_message.replyMessage.peer_id.channel_id = j2;
            }
            tL_message.replyMessage.message = ki6.M0(z ? 2131752363 : 2131743197, null);
            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
            tL_message.media = tL_messageMediaWebPage;
            tL_messageMediaWebPage.webpage = new k2d();
            j2d j2dVar = tL_message.media.webpage;
            j2dVar.embed_url = "https://telegram.org/";
            j2dVar.flags |= 2;
            j2dVar.site_name = ki6.M0(R.string.AppName, null);
            j2d j2dVar2 = tL_message.media.webpage;
            j2dVar2.flags |= 4;
            j2dVar2.title = ki6.M0(z ? 2131752364 : 2131743198, null);
            j2d j2dVar3 = tL_message.media.webpage;
            j2dVar3.flags |= 8;
            j2dVar3.description = ki6.M0(z ? 2131752365 : 2131743199, null);
            tL_message.date = currentTimeMillis - 3540;
            tL_message.dialog_id = 1L;
            tL_message.flags = yv7.h4;
            if (j == 0) {
                tic ticVar = new tic();
                tL_message.from_id = ticVar;
                ticVar.user_id = b6f.h(b6f.w0).e();
            } else {
                pic picVar = new pic();
                tL_message.from_id = picVar;
                picVar.channel_id = -j;
            }
            tL_message.id = 1;
            tL_message.out = false;
            if (j == 0) {
                tic ticVar2 = new tic();
                tL_message.peer_id = ticVar2;
                ticVar2.user_id = 0L;
            } else {
                pic picVar2 = new pic();
                tL_message.peer_id = picVar2;
                picVar2.channel_id = -j;
            }
            xa7 xa7Var3 = new xa7(b6f.w0, tL_message, true, false);
            xa7Var3.w1 = true;
            xa7Var3.m2 = true;
            xa7Var3.S1 = false;
            xa7Var3.T = 1L;
            context2 = context;
            xa7Var2 = xa7Var3;
            xa7Var = null;
            i3 = 0;
            i2 = 4;
        } else if (i4 == 2) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = ki6.M0(2131751276, null);
            tL_message2.date = currentTimeMillis - 3540;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = yv7.h4;
            tic ticVar3 = new tic();
            tL_message2.from_id = ticVar3;
            ticVar3.user_id = b6f.h(b6f.w0).e();
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            tic ticVar4 = new tic();
            tL_message2.peer_id = ticVar4;
            ticVar4.user_id = 0L;
            xa7Var2 = new xa7(b6f.w0, tL_message2, true, false);
            xa7Var2.S1 = false;
            xa7Var2.T = 1L;
            xa7Var2.G = ki6.M0(2131751274, null);
            context2 = context;
            xa7Var2.n2 = context2.getDrawable(R.drawable.dino_pic);
            xa7Var2.e1 = 5;
            xa7Var2.f1 = 0L;
            i2 = 4;
            xa7Var = null;
            i3 = 0;
        } else {
            context2 = context;
            TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
            if (i4 == 0) {
                M0 = ki6.M0(2131750523, null);
                tL_message3.message = M0;
            } else {
                M0 = ki6.M0(2131747888, null);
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
            tL_message3.flags = yv7.h4;
            tic ticVar5 = new tic();
            tL_message3.from_id = ticVar5;
            ticVar5.user_id = b6f.h(b6f.w0).e();
            tL_message3.id = 1;
            tL_message3.media = new TLRPC.TL_messageMediaEmpty();
            tL_message3.out = true;
            tic ticVar6 = new tic();
            tL_message3.peer_id = ticVar6;
            ticVar6.user_id = 0L;
            xa7 xa7Var4 = new xa7(b6f.w0, tL_message3, true, false);
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            if (i4 == 0) {
                sb = ki6.M0(2131750525, null);
                tL_message4.message = sb;
            } else {
                String M02 = ki6.M0(2131747890, null);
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
            tL_message4.flags = yv7.h4;
            tic ticVar7 = new tic();
            tL_message4.from_id = ticVar7;
            ticVar7.user_id = b6f.h(b6f.w0).e();
            tL_message4.id = 1;
            tL_message4.media = new TLRPC.TL_messageMediaEmpty();
            tL_message4.out = true;
            tic ticVar8 = new tic();
            tL_message4.peer_id = ticVar8;
            ticVar8.user_id = 0L;
            xa7 xa7Var5 = new xa7(b6f.w0, tL_message4, true, false);
            xa7Var5.S1 = false;
            xa7Var5.e1 = 5;
            xa7Var5.f1 = 0L;
            xa7Var5.T = 1L;
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (i4 == 0) {
                tL_message5.message = ki6.M0(2131750526, null);
            } else {
                tL_message5.message = ki6.M0(2131747891, null);
            }
            tL_message5.date = i6;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = yv7.n4;
            tL_message5.from_id = new tic();
            tL_message5.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message5.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message5.media = new TLRPC.TL_messageMediaEmpty();
            tL_message5.out = false;
            tic ticVar9 = new tic();
            tL_message5.peer_id = ticVar9;
            ticVar9.user_id = b6f.h(b6f.w0).e();
            xa7 xa7Var6 = new xa7(b6f.w0, tL_message5, true, false);
            if (i4 == 0) {
                str = null;
            } else {
                str = null;
                xa7Var6.D0 = ki6.M0(2131747889, null);
            }
            xa7Var6.T = 1L;
            xa7Var6.S1 = false;
            xa7Var6.C = xa7Var4;
            if (i4 == 0) {
                xa7Var6.G = ki6.M0(2131752133, str);
                xa7Var6.n2 = context2.getDrawable(R.drawable.widget_avatar_8);
            }
            i2 = 4;
            if (i4 == 4) {
                y0d y0dVar = new y0d();
                String M03 = ki6.M0(2131749037, str);
                y0dVar.first_name = M03;
                xa7Var6.G = M03;
                i3 = 0;
                xa7Var6.n2 = new sd0(0, y0dVar);
            } else {
                i3 = 0;
            }
            xa7Var = xa7Var6;
            xa7Var2 = xa7Var5;
        }
        int i7 = i3;
        while (true) {
            od2[] od2VarArr = this.r;
            if (i7 >= od2VarArr.length) {
                return;
            }
            int i8 = i2;
            int i9 = i4;
            od2VarArr[i7] = new rle(this, context2, i5, wieVar2, context, i9);
            this.r[i7].setDelegate(new x6b((Object) this, (byte) 5));
            od2 od2Var = this.r[i7];
            od2Var.l6 = (i9 == 2 || i9 == i8) ? 1 : i3;
            od2Var.setFullyDraw(true);
            if (i9 == 0) {
                this.r[i7].Q6 = new nd2();
            }
            xa7 xa7Var7 = i7 == 0 ? xa7Var : xa7Var2;
            if (xa7Var7 != null) {
                this.r[i7].M3(xa7Var7, null, false, false, false);
                addView(this.r[i7], nqh.o(-1, -2));
            }
            i7++;
            context2 = context;
            wieVar2 = wieVar;
            i2 = i8;
            i4 = i9;
        }
    }

    private Drawable getCompactBackground() {
        int v0 = aje.v0(null, aje.oa, false);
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
        if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof wn7)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            if (drawable instanceof wf0) {
                this.a = ((wf0) drawable).b(canvas, this);
                return;
            } else {
                drawable.draw(canvas);
                return;
            }
        }
        if (!(drawable instanceof BitmapDrawable)) {
            kgb.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        bitmapDrawable.setFilterBitmap(true);
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            canvas.save();
            float f = 2.0f / nm.p;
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
        tle tleVar;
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
        tle tleVar2;
        RectF rectF4;
        RectF[] rectFArr2;
        char c2;
        int i3;
        sle sleVar;
        tle tleVar3;
        float f7;
        sle sleVar2;
        float f8;
        RectF rectF5;
        float f9;
        float f10;
        float f11;
        Canvas canvas2 = canvas;
        if (this.J == null || !canvas2.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
            return;
        }
        tle tleVar4 = this.J;
        RectF rectF6 = tleVar4.i;
        RectF rectF7 = tleVar4.h;
        RectF rectF8 = tleVar4.g;
        RectF rectF9 = tleVar4.f;
        float f12 = tleVar4.b;
        boolean z = false;
        int i4 = 0;
        while (true) {
            od2[] od2VarArr = tleVar4.q.r;
            if (i4 >= od2VarArr.length) {
                invalidate();
                return;
            }
            od2 od2Var = od2VarArr[i4];
            sle sleVar3 = tleVar4.d[i4];
            sle sleVar4 = tleVar4.e[i4];
            if (od2Var != null && sleVar3 != null) {
                RectF[] rectFArr3 = sleVar3.b;
                if (od2Var.getMessageObject() != null && od2Var.S1(z) != null) {
                    vd2 transitionParams = od2Var.getTransitionParams();
                    i = z;
                    if (transitionParams.L0 || transitionParams.H0 || transitionParams.N1 != 1.0f) {
                        transitionParams.e();
                    }
                    sleVar4.a(od2Var);
                    RectF[] rectFArr4 = sleVar4.b;
                    float f13 = (sleVar4.h + sleVar4.j) - (sleVar3.h + sleVar3.j);
                    float f14 = (sleVar4.i + sleVar4.k) - (sleVar3.i + sleVar3.k);
                    rectF9.set(rectFArr3[i]);
                    rectF9.offset(sleVar3.h, sleVar3.i);
                    rectF8.set(rectFArr4[i]);
                    rectF8.offset(sleVar4.h, sleVar4.i);
                    i2 = i4;
                    if (sleVar3.l) {
                        f2 = 0.06f;
                    } else {
                        rectF9.set(rectF8);
                        f2 = 0.06f;
                        rectF9.offset(-f13, -f14);
                        rectF9.inset(rectF9.width() * 0.06f, 0.0f);
                    }
                    if (!sleVar4.l) {
                        rectF8.set(rectF9);
                        rectF8.offset(f13, f14);
                        rectF8.inset(rectF8.width() * f2, 0.0f);
                    }
                    tle.j(f12, rectF7, rectF9, rectF8);
                    rectF6.set(rectF7);
                    if (sleVar3.l) {
                        f3 = f14;
                        tleVar4.c(canvas2, sleVar3.a[i], rectFArr3[i], sleVar4.l ? 1.0f - tle.l(f12, 0.4f, 0.8f) : 1.0f - f12);
                    } else {
                        f3 = f14;
                    }
                    if (sleVar4.l) {
                        tleVar4.c(canvas2, sleVar4.a[i], rectFArr4[i], sleVar3.l ? tle.l(f12, 0.0f, 0.5f) : f12);
                    }
                    if (sleVar3.l) {
                        c = 7;
                        tleVar4.c(canvas2, sleVar3.a[7], rectFArr3[i], 1.0f - tle.l(f12, 0.0f, 0.35f));
                    } else {
                        c = 7;
                    }
                    if (sleVar4.l) {
                        rectFArr = rectFArr4;
                        tleVar4.c(canvas2, sleVar4.a[c], rectFArr4[i], tle.l(f12, 0.65f, 1.0f));
                    } else {
                        rectFArr = rectFArr4;
                    }
                    int i5 = (!sleVar3.l || rectFArr3[1].isEmpty()) ? i : 1;
                    int i6 = (!sleVar4.l || rectFArr[1].isEmpty()) ? i : 1;
                    if (i5 != 0) {
                        float l2 = tle.l(f12, 0.0f, 0.6f);
                        rectF9.set(rectFArr3[1]);
                        rectF9.offset(sleVar3.h, sleVar3.i);
                        tle.k(rectF8, sleVar4, rectF9);
                        tle.i(rectF8, sleVar3);
                        tle.j(l2, rectF7, rectF9, rectF8);
                        rectF7.left = nm.V1(rectF9.left, rectF8.left, f12);
                        f4 = 1.0f;
                        tleVar4.c(canvas2, sleVar3.a[1], rectFArr3[1], 1.0f - l2);
                    } else {
                        f4 = 1.0f;
                    }
                    if (i6 != 0) {
                        float l3 = tle.l(f12, 0.25f, f4);
                        rectF8.set(rectFArr[1]);
                        rectF8.offset(sleVar4.h, sleVar4.i);
                        tle.k(rectF9, sleVar3, rectF8);
                        tle.i(rectF9, sleVar4);
                        tle.j(l3, rectF7, rectF9, rectF8);
                        rectF7.left = nm.V1(rectF9.left, rectF8.left, f12);
                        tleVar4.c(canvas2, sleVar4.a[1], rectFArr[1], l3);
                    }
                    h63 h63Var = h63.j;
                    if (sleVar4.l) {
                        f6 = 0.0f;
                        l = tle.l(f12, 0.0f, 0.6f);
                        f5 = 1.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        l = tle.l(f12, 0.4f, 1.0f);
                    }
                    float interpolation = h63Var.getInterpolation(l);
                    float interpolation2 = h63Var.getInterpolation(sleVar4.l ? tle.l(f12, 0.3f, f5) : tle.l(f12, f6, 0.7f));
                    RectF rectF10 = rectFArr3[2];
                    RectF rectF11 = rectFArr[2];
                    if (rectF10.isEmpty() || rectF11.isEmpty()) {
                        tleVar2 = tleVar4;
                        rectF4 = rectF10;
                        rectFArr2 = rectFArr3;
                        c2 = 2;
                    } else {
                        c2 = 2;
                        Layout layout = sleVar3.e;
                        if (layout == null || sleVar4.e == null) {
                            tleVar2 = tleVar4;
                            rectF4 = rectF10;
                            rectFArr2 = rectFArr3;
                        } else {
                            CharSequence text = layout.getText();
                            CharSequence text2 = sleVar4.e.getText();
                            tleVar2 = tleVar4;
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
                                sleVar3.b(i3);
                                sleVar4.b(i3);
                                float f15 = sleVar3.g;
                                float f16 = sleVar3.f;
                                if (f15 > f16) {
                                    float f17 = sleVar4.g;
                                    float f18 = sleVar4.f;
                                    if (f17 > f18) {
                                        float V1 = nm.V1(sleVar3.h + f16, sleVar4.h + f18, f12);
                                        float V12 = nm.V1(rectF4.centerY() + sleVar3.i, rectF11.centerY() + sleVar4.i, interpolation);
                                        float V13 = nm.V1(sleVar3.g - sleVar3.f, sleVar4.g - sleVar4.f, f12);
                                        rectF = rectF7;
                                        rectF2 = rectF8;
                                        f7 = interpolation;
                                        tle tleVar5 = tleVar2;
                                        tleVar5.d(canvas, sleVar3, V1, V12, V13, 1.0f - tle.l(f12, 0.45f, 0.8f), 1.0f - tle.l(f12, 0.0f, 0.35f));
                                        sleVar = sleVar3;
                                        tleVar5.d(canvas, sleVar4, V1, V12, V13, tle.l(f12, 0.2f, 0.55f), tle.l(f12, 0.55f, 0.95f));
                                        tleVar3 = tleVar5;
                                        sleVar2 = sleVar4;
                                        rectF3 = rectF9;
                                        f8 = f13;
                                        tle.a(canvas, sleVar.a[4], sleVar.h, sleVar.i, 1.0f - tle.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        if (!rectFArr[4].isEmpty()) {
                                            float l4 = tle.l(f12, 0.4f, 1.0f);
                                            tle.a(canvas, sleVar2.a[4], sleVar2.h, sleVar2.i, l4, nm.V1(0.5f, 1.0f, l4), rectFArr[4].centerX(), rectFArr[4].centerY());
                                        }
                                        rectF5 = rectFArr2[3];
                                        RectF rectF12 = rectFArr[3];
                                        if (!rectF5.isEmpty() || rectF12.isEmpty()) {
                                            tle.a(canvas, sleVar.a[3], sleVar.h, sleVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                                            float f19 = f12;
                                            tle.a(canvas, sleVar2.a[3], sleVar2.h, sleVar2.i, f19, 1.0f, 0.0f, 0.0f);
                                            f9 = f19;
                                        } else {
                                            float V14 = nm.V1(sleVar.h + rectF5.left, sleVar2.h + rectF12.left, interpolation2);
                                            float V15 = nm.V1(rectF5.centerY() + sleVar.i, rectF12.centerY() + sleVar2.i, f7);
                                            float V16 = nm.V1(rectF5.width(), rectF12.width(), interpolation2);
                                            tle.f(canvas, sleVar.a[3], V14, V15, rectF5.left, rectF5.centerY(), V16 / rectF5.width(), 1.0f - tle.l(f12, 0.44f, 0.58f));
                                            tle.f(canvas, sleVar2.a[3], V14, V15, rectF12.left, rectF12.centerY(), V16 / rectF12.width(), tle.l(f12, 0.36f, 0.5f));
                                            f9 = f12;
                                        }
                                        float f20 = f3;
                                        float f21 = f8;
                                        tle.h(canvas, sleVar, 8, f21, f20, f9);
                                        tle.g(canvas, sleVar2, 8, f21, f20, f9);
                                        float f22 = f9;
                                        float f23 = f8 * f22;
                                        float f24 = f3 * f22;
                                        tle tleVar6 = tleVar3;
                                        tleVar6.b(canvas, sleVar, sleVar.h + f23, sleVar.i + f24, 1.0f - tle.l(f22, 0.0f, 0.35f));
                                        float f25 = 1.0f - f22;
                                        float f26 = f8 * f25;
                                        float f27 = f3 * f25;
                                        tleVar6.b(canvas, sleVar2, sleVar2.h - f26, sleVar2.i - f27, tle.l(f22, 0.65f, 1.0f));
                                        tleVar = tleVar6;
                                        tle.a(canvas, sleVar.a[5], sleVar.h + f23, sleVar.i + f24, 1.0f - tle.l(f22, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                                        tle.a(canvas, sleVar2.a[5], sleVar2.h - f26, sleVar2.i - f27, tle.l(f22, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        RectF rectF13 = rectFArr2[6];
                                        RectF rectF14 = rectFArr[6];
                                        if (sleVar.l || !sleVar2.l || rectF13.isEmpty() || rectF14.isEmpty()) {
                                            if (sleVar.l) {
                                                tle.a(canvas, sleVar.a[6], sleVar.h, sleVar.i, 1.0f - tle.l(f22, 0.0f, 0.25f), 1.0f, 0.0f, 0.0f);
                                                f10 = f3;
                                                f11 = f8;
                                            } else {
                                                f10 = f3;
                                                f11 = f8;
                                                tle.h(canvas, sleVar, 6, f11, f10, f22);
                                            }
                                            if (sleVar2.l) {
                                                tle.a(canvas, sleVar2.a[6], sleVar2.h, sleVar2.i, tle.l(f22, 0.75f, 1.0f), 1.0f, 0.0f, 0.0f);
                                                f = f22;
                                            } else {
                                                f = f22;
                                                tle.g(canvas, sleVar2, 6, f11, f10, f);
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
                                            float V17 = nm.V1(f29, f32, f22) + rectF6.right;
                                            float V18 = nm.V1(f30, f33, f22) + rectF6.bottom;
                                            tle.a(canvas, sleVar.a[6], V17 - rectF13.right, V18 - rectF13.bottom, f25, 1.0f, 0.0f, 0.0f);
                                            tle.a(canvas, sleVar2.a[6], V17 - rectF14.right, V18 - rectF14.bottom, f22, 1.0f, 0.0f, 0.0f);
                                            f = f22;
                                        }
                                        i4 = i2 + 1;
                                        canvas2 = canvas;
                                        f12 = f;
                                        z = i;
                                        rectF9 = rectF3;
                                        rectF7 = rectF;
                                        rectF8 = rectF2;
                                        tleVar4 = tleVar;
                                    }
                                }
                            }
                            sleVar = sleVar3;
                            rectF = rectF7;
                            rectF2 = rectF8;
                            tleVar3 = tleVar2;
                            f7 = interpolation;
                            rectF3 = rectF9;
                            sleVar2 = sleVar4;
                            f8 = f13;
                            tle.a(canvas, sleVar.a[c2], sleVar.h, sleVar.i, 1.0f - tle.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                            tle.a(canvas, sleVar2.a[c2], sleVar2.h, sleVar2.i, tle.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                            tle.a(canvas, sleVar.a[4], sleVar.h, sleVar.i, 1.0f - tle.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                            if (!rectFArr[4].isEmpty()) {
                            }
                            rectF5 = rectFArr2[3];
                            RectF rectF122 = rectFArr[3];
                            if (rectF5.isEmpty()) {
                            }
                            tle.a(canvas, sleVar.a[3], sleVar.h, sleVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                            float f192 = f12;
                            tle.a(canvas, sleVar2.a[3], sleVar2.h, sleVar2.i, f192, 1.0f, 0.0f, 0.0f);
                            f9 = f192;
                            float f202 = f3;
                            float f212 = f8;
                            tle.h(canvas, sleVar, 8, f212, f202, f9);
                            tle.g(canvas, sleVar2, 8, f212, f202, f9);
                            float f222 = f9;
                            float f232 = f8 * f222;
                            float f242 = f3 * f222;
                            tle tleVar62 = tleVar3;
                            tleVar62.b(canvas, sleVar, sleVar.h + f232, sleVar.i + f242, 1.0f - tle.l(f222, 0.0f, 0.35f));
                            float f252 = 1.0f - f222;
                            float f262 = f8 * f252;
                            float f272 = f3 * f252;
                            tleVar62.b(canvas, sleVar2, sleVar2.h - f262, sleVar2.i - f272, tle.l(f222, 0.65f, 1.0f));
                            tleVar = tleVar62;
                            tle.a(canvas, sleVar.a[5], sleVar.h + f232, sleVar.i + f242, 1.0f - tle.l(f222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                            tle.a(canvas, sleVar2.a[5], sleVar2.h - f262, sleVar2.i - f272, tle.l(f222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                            RectF rectF132 = rectFArr2[6];
                            RectF rectF142 = rectFArr[6];
                            if (sleVar.l) {
                            }
                            if (sleVar.l) {
                            }
                            if (sleVar2.l) {
                            }
                            i4 = i2 + 1;
                            canvas2 = canvas;
                            f12 = f;
                            z = i;
                            rectF9 = rectF3;
                            rectF7 = rectF;
                            rectF8 = rectF2;
                            tleVar4 = tleVar;
                        }
                    }
                    i3 = i;
                    if (i3 > 0) {
                    }
                    sleVar = sleVar3;
                    rectF = rectF7;
                    rectF2 = rectF8;
                    tleVar3 = tleVar2;
                    f7 = interpolation;
                    rectF3 = rectF9;
                    sleVar2 = sleVar4;
                    f8 = f13;
                    tle.a(canvas, sleVar.a[c2], sleVar.h, sleVar.i, 1.0f - tle.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                    tle.a(canvas, sleVar2.a[c2], sleVar2.h, sleVar2.i, tle.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                    tle.a(canvas, sleVar.a[4], sleVar.h, sleVar.i, 1.0f - tle.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                    if (!rectFArr[4].isEmpty()) {
                    }
                    rectF5 = rectFArr2[3];
                    RectF rectF1222 = rectFArr[3];
                    if (rectF5.isEmpty()) {
                    }
                    tle.a(canvas, sleVar.a[3], sleVar.h, sleVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                    float f1922 = f12;
                    tle.a(canvas, sleVar2.a[3], sleVar2.h, sleVar2.i, f1922, 1.0f, 0.0f, 0.0f);
                    f9 = f1922;
                    float f2022 = f3;
                    float f2122 = f8;
                    tle.h(canvas, sleVar, 8, f2122, f2022, f9);
                    tle.g(canvas, sleVar2, 8, f2122, f2022, f9);
                    float f2222 = f9;
                    float f2322 = f8 * f2222;
                    float f2422 = f3 * f2222;
                    tle tleVar622 = tleVar3;
                    tleVar622.b(canvas, sleVar, sleVar.h + f2322, sleVar.i + f2422, 1.0f - tle.l(f2222, 0.0f, 0.35f));
                    float f2522 = 1.0f - f2222;
                    float f2622 = f8 * f2522;
                    float f2722 = f3 * f2522;
                    tleVar622.b(canvas, sleVar2, sleVar2.h - f2622, sleVar2.i - f2722, tle.l(f2222, 0.65f, 1.0f));
                    tleVar = tleVar622;
                    tle.a(canvas, sleVar.a[5], sleVar.h + f2322, sleVar.i + f2422, 1.0f - tle.l(f2222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                    tle.a(canvas, sleVar2.a[5], sleVar2.h - f2622, sleVar2.i - f2722, tle.l(f2222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                    RectF rectF1322 = rectFArr2[6];
                    RectF rectF1422 = rectFArr[6];
                    if (sleVar.l) {
                    }
                    if (sleVar.l) {
                    }
                    if (sleVar2.l) {
                    }
                    i4 = i2 + 1;
                    canvas2 = canvas;
                    f12 = f;
                    z = i;
                    rectF9 = rectF3;
                    rectF7 = rectF;
                    rectF8 = rectF2;
                    tleVar4 = tleVar;
                }
            }
            tleVar = tleVar4;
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
            tleVar4 = tleVar;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public od2[] getCells() {
        return this.r;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            od2[] od2VarArr = this.r;
            if (i >= od2VarArr.length) {
                return;
            }
            od2VarArr[i].invalidate();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof v92) {
            ((v92) drawable).f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            vf0Var.dispose();
            this.a = null;
        }
        vf0 vf0Var2 = this.b;
        if (vf0Var2 != null) {
            vf0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof v92) {
            ((v92) drawable).g(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.K;
        if (drawable == null) {
            drawable = aje.r0();
        }
        if (aje.d != null) {
            invalidate();
        }
        boolean z = this.K == null && fna.B0;
        if (z) {
            drawable = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            this.h = (this.c == null || this.n) ? false : true;
            this.n = false;
        }
        Drawable drawable2 = this.c;
        sn snVar = this.M;
        if (drawable != drawable2 && drawable != null) {
            if (aje.g1() || this.L || this.h) {
                this.d = this.c;
                this.b = this.a;
            } else {
                vf0 vf0Var = this.a;
                if (vf0Var != null) {
                    vf0Var.dispose();
                    this.a = null;
                }
            }
            this.c = drawable;
            snVar.f(true, 0.0f);
        }
        boolean z2 = (this.J == null || this.c == null) ? false : true;
        if (z2) {
            b(canvas, this.c, yv7.d4);
            Drawable drawable3 = this.d;
            if (drawable3 != null) {
                this.J.e(canvas, drawable3);
            }
        }
        boolean z3 = this.L;
        jr5 jr5Var = this.w;
        float f = (z3 || this.h) ? snVar.f(false, 1.0f) : jr5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2 && !z2) {
            Drawable drawable4 = i == 0 ? this.d : this.c;
            if (drawable4 != null) {
                int i2 = (i != 1 || this.d == null || (jr5Var == null && !this.L)) ? 255 : (int) (255.0f * f);
                if (i2 > 0) {
                    b(canvas, drawable4, i2);
                    if (i == 0 && this.d != null && f >= 1.0f) {
                        vf0 vf0Var2 = this.b;
                        if (vf0Var2 != null) {
                            vf0Var2.dispose();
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
        if ((getParent() instanceof kf9) && ((kf9) getParent()).h1()) {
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
        if ((this.K instanceof v92) && isAttachedToWindow()) {
            ((v92) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        tle tleVar = this.J;
        if (tleVar != null) {
            tleVar.b = f;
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

    public ule(Context context, jr5 jr5Var, int i) {
        this(context, jr5Var, i, 0L, null);
    }
}
