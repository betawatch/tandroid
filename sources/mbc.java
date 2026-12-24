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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class mbc extends LinearLayout {
    public int H;
    public final vub I;
    public lbc J;
    public Drawable K;
    public boolean L;
    public final io M;
    public rg0 a;
    public rg0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final eg2[] r;
    public final Drawable s;
    public final hx5 w;
    public final int x;
    public e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mbc(Context context, hx5 hx5Var, int i, long j, h8c h8cVar) {
        super(context);
        String M0;
        String sb;
        String str;
        int i2;
        fi7 fi7Var;
        fi7 fi7Var2;
        int i3;
        eg2[] eg2VarArr;
        Context context2 = context;
        int i4 = i;
        this.r = new eg2[2];
        this.H = -1;
        this.I = new vub(this, (byte) 18);
        this.M = new io(this, 0L, 350L, m93.h);
        this.x = i4;
        int i5 = hwc.w0;
        this.w = hx5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, cn.M(11.0f), 0, cn.M(11.0f));
        h8c h8cVar2 = h8cVar;
        this.s = l8c.X0(context2, R.drawable.greydivider_bottom, l8c.u0(l8c.V6, h8cVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i4 == 3) {
            boolean z = j < 0;
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = xo6.M0(z ? 2131752366 : 2131743197, null);
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 1;
            if (j == 0) {
                tL_messageReplyHeader.reply_to_peer_id = new TLRPC.TL_peerUser();
                tL_message.reply_to.reply_to_peer_id.user_id = hwc.h(hwc.w0).e();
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
                tL_message.replyMessage.from_id.user_id = hwc.h(hwc.w0).e();
                tL_message.replyMessage.peer_id = new TLRPC.TL_peerUser();
                tL_message.replyMessage.peer_id.user_id = hwc.h(hwc.w0).e();
            } else {
                message2.from_id = new TLRPC.TL_peerChannel();
                TLRPC.Message message3 = tL_message.replyMessage;
                long j2 = -j;
                message3.from_id.channel_id = j2;
                message3.peer_id = new TLRPC.TL_peerChannel();
                tL_message.replyMessage.peer_id.channel_id = j2;
            }
            tL_message.replyMessage.message = xo6.M0(z ? 2131752363 : 2131743194, null);
            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
            tL_message.media = tL_messageMediaWebPage;
            tL_messageMediaWebPage.webpage = new TLRPC.TL_webPage();
            TLRPC.WebPage webPage = tL_message.media.webpage;
            webPage.embed_url = "https://telegram.org/";
            webPage.flags |= 2;
            webPage.site_name = xo6.M0(R.string.AppName, null);
            TLRPC.WebPage webPage2 = tL_message.media.webpage;
            webPage2.flags |= 4;
            webPage2.title = xo6.M0(z ? 2131752364 : 2131743195, null);
            TLRPC.WebPage webPage3 = tL_message.media.webpage;
            webPage3.flags |= 8;
            webPage3.description = xo6.M0(z ? 2131752365 : 2131743196, null);
            tL_message.date = currentTimeMillis - 3540;
            tL_message.dialog_id = 1L;
            tL_message.flags = j38.h4;
            if (j == 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = hwc.h(hwc.w0).e();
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
            fi7 fi7Var3 = new fi7(hwc.w0, tL_message, true, false);
            fi7Var3.w1 = true;
            fi7Var3.m2 = true;
            fi7Var3.S1 = false;
            fi7Var3.T = 1L;
            fi7Var2 = fi7Var3;
        } else if (i4 == 2) {
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            tL_message2.message = xo6.M0(2131751276, null);
            tL_message2.date = currentTimeMillis - 3540;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = j38.h4;
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_message2.from_id = tL_peerUser3;
            tL_peerUser3.user_id = hwc.h(hwc.w0).e();
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
            tL_message2.peer_id = tL_peerUser4;
            tL_peerUser4.user_id = 0L;
            fi7Var2 = new fi7(hwc.w0, tL_message2, true, false);
            fi7Var2.S1 = false;
            fi7Var2.T = 1L;
            fi7Var2.G = xo6.M0(2131751274, null);
            fi7Var2.n2 = context2.getDrawable(R.drawable.dino_pic);
            fi7Var2.e1 = 5;
            fi7Var2.f1 = 0L;
        } else {
            TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
            if (i4 == 0) {
                M0 = xo6.M0(2131750523, null);
                tL_message3.message = M0;
            } else {
                M0 = xo6.M0(2131747885, null);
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
            tL_message3.flags = j38.h4;
            TLRPC.TL_peerUser tL_peerUser5 = new TLRPC.TL_peerUser();
            tL_message3.from_id = tL_peerUser5;
            tL_peerUser5.user_id = hwc.h(hwc.w0).e();
            tL_message3.id = 1;
            tL_message3.media = new TLRPC.TL_messageMediaEmpty();
            tL_message3.out = true;
            TLRPC.TL_peerUser tL_peerUser6 = new TLRPC.TL_peerUser();
            tL_message3.peer_id = tL_peerUser6;
            tL_peerUser6.user_id = 0L;
            fi7 fi7Var4 = new fi7(hwc.w0, tL_message3, true, false);
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            if (i4 == 0) {
                sb = xo6.M0(2131750525, null);
                tL_message4.message = sb;
            } else {
                String M02 = xo6.M0(2131747887, null);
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
            tL_message4.flags = j38.h4;
            TLRPC.TL_peerUser tL_peerUser7 = new TLRPC.TL_peerUser();
            tL_message4.from_id = tL_peerUser7;
            tL_peerUser7.user_id = hwc.h(hwc.w0).e();
            tL_message4.id = 1;
            tL_message4.media = new TLRPC.TL_messageMediaEmpty();
            tL_message4.out = true;
            TLRPC.TL_peerUser tL_peerUser8 = new TLRPC.TL_peerUser();
            tL_message4.peer_id = tL_peerUser8;
            tL_peerUser8.user_id = 0L;
            fi7 fi7Var5 = new fi7(hwc.w0, tL_message4, true, false);
            fi7Var5.S1 = false;
            fi7Var5.e1 = 5;
            fi7Var5.f1 = 0L;
            fi7Var5.T = 1L;
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (i4 == 0) {
                tL_message5.message = xo6.M0(2131750526, null);
            } else {
                tL_message5.message = xo6.M0(2131747888, null);
            }
            tL_message5.date = i6;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = j38.n4;
            tL_message5.from_id = new TLRPC.TL_peerUser();
            tL_message5.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message5.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message5.media = new TLRPC.TL_messageMediaEmpty();
            tL_message5.out = false;
            TLRPC.TL_peerUser tL_peerUser9 = new TLRPC.TL_peerUser();
            tL_message5.peer_id = tL_peerUser9;
            tL_peerUser9.user_id = hwc.h(hwc.w0).e();
            fi7 fi7Var6 = new fi7(hwc.w0, tL_message5, true, false);
            if (i4 == 0) {
                str = null;
            } else {
                str = null;
                fi7Var6.D0 = xo6.M0(2131747886, null);
            }
            fi7Var6.T = 1L;
            fi7Var6.S1 = false;
            fi7Var6.C = fi7Var4;
            if (i4 == 0) {
                fi7Var6.G = xo6.M0(2131752133, str);
                fi7Var6.n2 = context2.getDrawable(R.drawable.widget_avatar_8);
            }
            if (i4 == 4) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                String M03 = xo6.M0(2131749034, str);
                tL_user.first_name = M03;
                fi7Var6.G = M03;
                i2 = 0;
                fi7Var6.n2 = new le0(0, tL_user);
            } else {
                i2 = 0;
            }
            fi7Var = fi7Var6;
            fi7Var2 = fi7Var5;
            i3 = i2;
            while (true) {
                eg2VarArr = this.r;
                if (i3 < eg2VarArr.length) {
                    return;
                }
                int i7 = i4;
                eg2VarArr[i3] = new jbc(this, context2, i5, h8cVar2, context, i7);
                this.r[i3].setDelegate(new dw8(this, (byte) 26));
                eg2 eg2Var = this.r[i3];
                eg2Var.l6 = (i7 == 2 || i7 == 4) ? 1 : i2;
                eg2Var.setFullyDraw(true);
                if (i7 == 0) {
                    this.r[i3].Q6 = new dg2();
                }
                fi7 fi7Var7 = i3 == 0 ? fi7Var : fi7Var2;
                if (fi7Var7 != null) {
                    this.r[i3].L3(fi7Var7, null, false, false, false);
                    addView(this.r[i3], mgf.o(-1, -2));
                }
                i3++;
                context2 = context;
                h8cVar2 = h8cVar;
                i4 = i7;
            }
        }
        fi7Var = null;
        i2 = 0;
        i3 = i2;
        while (true) {
            eg2VarArr = this.r;
            if (i3 < eg2VarArr.length) {
            }
            i3++;
            context2 = context;
            h8cVar2 = h8cVar;
            i4 = i7;
        }
    }

    private Drawable getCompactBackground() {
        int v0 = l8c.v0(null, l8c.oa, false);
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
        if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof dv7)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            if (drawable instanceof sg0) {
                this.a = ((sg0) drawable).b(canvas, this);
                return;
            } else {
                drawable.draw(canvas);
                return;
            }
        }
        if (!(drawable instanceof BitmapDrawable)) {
            bsb.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        bitmapDrawable.setFilterBitmap(true);
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            canvas.save();
            float f = 2.0f / cn.p;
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
        lbc lbcVar;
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
        lbc lbcVar2;
        RectF rectF4;
        RectF[] rectFArr2;
        char c2;
        int i3;
        kbc kbcVar;
        lbc lbcVar3;
        float f7;
        kbc kbcVar2;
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
        lbc lbcVar4 = this.J;
        RectF rectF6 = lbcVar4.i;
        RectF rectF7 = lbcVar4.h;
        RectF rectF8 = lbcVar4.g;
        RectF rectF9 = lbcVar4.f;
        float f12 = lbcVar4.b;
        boolean z = false;
        int i4 = 0;
        while (true) {
            eg2[] eg2VarArr = lbcVar4.q.r;
            if (i4 >= eg2VarArr.length) {
                invalidate();
                return;
            }
            eg2 eg2Var = eg2VarArr[i4];
            kbc kbcVar3 = lbcVar4.d[i4];
            kbc kbcVar4 = lbcVar4.e[i4];
            if (eg2Var != null && kbcVar3 != null) {
                RectF[] rectFArr3 = kbcVar3.b;
                if (eg2Var.getMessageObject() != null && eg2Var.R1(z) != null) {
                    lg2 transitionParams = eg2Var.getTransitionParams();
                    i = z;
                    if (transitionParams.L0 || transitionParams.H0 || transitionParams.N1 != 1.0f) {
                        transitionParams.e();
                    }
                    kbcVar4.a(eg2Var);
                    RectF[] rectFArr4 = kbcVar4.b;
                    float f13 = (kbcVar4.h + kbcVar4.j) - (kbcVar3.h + kbcVar3.j);
                    float f14 = (kbcVar4.i + kbcVar4.k) - (kbcVar3.i + kbcVar3.k);
                    rectF9.set(rectFArr3[i]);
                    rectF9.offset(kbcVar3.h, kbcVar3.i);
                    rectF8.set(rectFArr4[i]);
                    rectF8.offset(kbcVar4.h, kbcVar4.i);
                    i2 = i4;
                    if (kbcVar3.l) {
                        f2 = 0.06f;
                    } else {
                        rectF9.set(rectF8);
                        f2 = 0.06f;
                        rectF9.offset(-f13, -f14);
                        rectF9.inset(rectF9.width() * 0.06f, 0.0f);
                    }
                    if (!kbcVar4.l) {
                        rectF8.set(rectF9);
                        rectF8.offset(f13, f14);
                        rectF8.inset(rectF8.width() * f2, 0.0f);
                    }
                    lbc.j(f12, rectF7, rectF9, rectF8);
                    rectF6.set(rectF7);
                    if (kbcVar3.l) {
                        f3 = f14;
                        lbcVar4.c(canvas2, kbcVar3.a[i], rectFArr3[i], kbcVar4.l ? 1.0f - lbc.l(f12, 0.4f, 0.8f) : 1.0f - f12);
                    } else {
                        f3 = f14;
                    }
                    if (kbcVar4.l) {
                        lbcVar4.c(canvas2, kbcVar4.a[i], rectFArr4[i], kbcVar3.l ? lbc.l(f12, 0.0f, 0.5f) : f12);
                    }
                    if (kbcVar3.l) {
                        c = 7;
                        lbcVar4.c(canvas2, kbcVar3.a[7], rectFArr3[i], 1.0f - lbc.l(f12, 0.0f, 0.35f));
                    } else {
                        c = 7;
                    }
                    if (kbcVar4.l) {
                        rectFArr = rectFArr4;
                        lbcVar4.c(canvas2, kbcVar4.a[c], rectFArr4[i], lbc.l(f12, 0.65f, 1.0f));
                    } else {
                        rectFArr = rectFArr4;
                    }
                    int i5 = (!kbcVar3.l || rectFArr3[1].isEmpty()) ? i : 1;
                    int i6 = (!kbcVar4.l || rectFArr[1].isEmpty()) ? i : 1;
                    if (i5 != 0) {
                        float l2 = lbc.l(f12, 0.0f, 0.6f);
                        rectF9.set(rectFArr3[1]);
                        rectF9.offset(kbcVar3.h, kbcVar3.i);
                        lbc.k(rectF8, kbcVar4, rectF9);
                        lbc.i(rectF8, kbcVar3);
                        lbc.j(l2, rectF7, rectF9, rectF8);
                        rectF7.left = cn.V1(rectF9.left, rectF8.left, f12);
                        f4 = 1.0f;
                        lbcVar4.c(canvas2, kbcVar3.a[1], rectFArr3[1], 1.0f - l2);
                    } else {
                        f4 = 1.0f;
                    }
                    if (i6 != 0) {
                        float l3 = lbc.l(f12, 0.25f, f4);
                        rectF8.set(rectFArr[1]);
                        rectF8.offset(kbcVar4.h, kbcVar4.i);
                        lbc.k(rectF9, kbcVar3, rectF8);
                        lbc.i(rectF9, kbcVar4);
                        lbc.j(l3, rectF7, rectF9, rectF8);
                        rectF7.left = cn.V1(rectF9.left, rectF8.left, f12);
                        lbcVar4.c(canvas2, kbcVar4.a[1], rectFArr[1], l3);
                    }
                    m93 m93Var = m93.j;
                    if (kbcVar4.l) {
                        f6 = 0.0f;
                        l = lbc.l(f12, 0.0f, 0.6f);
                        f5 = 1.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        l = lbc.l(f12, 0.4f, 1.0f);
                    }
                    float interpolation = m93Var.getInterpolation(l);
                    float interpolation2 = m93Var.getInterpolation(kbcVar4.l ? lbc.l(f12, 0.3f, f5) : lbc.l(f12, f6, 0.7f));
                    RectF rectF10 = rectFArr3[2];
                    RectF rectF11 = rectFArr[2];
                    if (rectF10.isEmpty() || rectF11.isEmpty()) {
                        lbcVar2 = lbcVar4;
                        rectF4 = rectF10;
                        rectFArr2 = rectFArr3;
                        c2 = 2;
                    } else {
                        c2 = 2;
                        Layout layout = kbcVar3.e;
                        if (layout == null || kbcVar4.e == null) {
                            lbcVar2 = lbcVar4;
                            rectF4 = rectF10;
                            rectFArr2 = rectFArr3;
                        } else {
                            CharSequence text = layout.getText();
                            CharSequence text2 = kbcVar4.e.getText();
                            lbcVar2 = lbcVar4;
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
                                kbcVar3.b(i3);
                                kbcVar4.b(i3);
                                float f15 = kbcVar3.g;
                                float f16 = kbcVar3.f;
                                if (f15 > f16) {
                                    float f17 = kbcVar4.g;
                                    float f18 = kbcVar4.f;
                                    if (f17 > f18) {
                                        float V1 = cn.V1(kbcVar3.h + f16, kbcVar4.h + f18, f12);
                                        float V12 = cn.V1(rectF4.centerY() + kbcVar3.i, rectF11.centerY() + kbcVar4.i, interpolation);
                                        float V13 = cn.V1(kbcVar3.g - kbcVar3.f, kbcVar4.g - kbcVar4.f, f12);
                                        rectF = rectF7;
                                        rectF2 = rectF8;
                                        f7 = interpolation;
                                        lbc lbcVar5 = lbcVar2;
                                        lbcVar5.d(canvas, kbcVar3, V1, V12, V13, 1.0f - lbc.l(f12, 0.45f, 0.8f), 1.0f - lbc.l(f12, 0.0f, 0.35f));
                                        kbcVar = kbcVar3;
                                        lbcVar5.d(canvas, kbcVar4, V1, V12, V13, lbc.l(f12, 0.2f, 0.55f), lbc.l(f12, 0.55f, 0.95f));
                                        lbcVar3 = lbcVar5;
                                        kbcVar2 = kbcVar4;
                                        rectF3 = rectF9;
                                        f8 = f13;
                                        lbc.a(canvas, kbcVar.a[4], kbcVar.h, kbcVar.i, 1.0f - lbc.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        if (!rectFArr[4].isEmpty()) {
                                            float l4 = lbc.l(f12, 0.4f, 1.0f);
                                            lbc.a(canvas, kbcVar2.a[4], kbcVar2.h, kbcVar2.i, l4, cn.V1(0.5f, 1.0f, l4), rectFArr[4].centerX(), rectFArr[4].centerY());
                                        }
                                        rectF5 = rectFArr2[3];
                                        RectF rectF12 = rectFArr[3];
                                        if (!rectF5.isEmpty() || rectF12.isEmpty()) {
                                            lbc.a(canvas, kbcVar.a[3], kbcVar.h, kbcVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                                            float f19 = f12;
                                            lbc.a(canvas, kbcVar2.a[3], kbcVar2.h, kbcVar2.i, f19, 1.0f, 0.0f, 0.0f);
                                            f9 = f19;
                                        } else {
                                            float V14 = cn.V1(kbcVar.h + rectF5.left, kbcVar2.h + rectF12.left, interpolation2);
                                            float V15 = cn.V1(rectF5.centerY() + kbcVar.i, rectF12.centerY() + kbcVar2.i, f7);
                                            float V16 = cn.V1(rectF5.width(), rectF12.width(), interpolation2);
                                            lbc.f(canvas, kbcVar.a[3], V14, V15, rectF5.left, rectF5.centerY(), V16 / rectF5.width(), 1.0f - lbc.l(f12, 0.44f, 0.58f));
                                            lbc.f(canvas, kbcVar2.a[3], V14, V15, rectF12.left, rectF12.centerY(), V16 / rectF12.width(), lbc.l(f12, 0.36f, 0.5f));
                                            f9 = f12;
                                        }
                                        float f20 = f3;
                                        float f21 = f8;
                                        lbc.h(canvas, kbcVar, 8, f21, f20, f9);
                                        lbc.g(canvas, kbcVar2, 8, f21, f20, f9);
                                        float f22 = f9;
                                        float f23 = f8 * f22;
                                        float f24 = f3 * f22;
                                        lbc lbcVar6 = lbcVar3;
                                        lbcVar6.b(canvas, kbcVar, kbcVar.h + f23, kbcVar.i + f24, 1.0f - lbc.l(f22, 0.0f, 0.35f));
                                        float f25 = 1.0f - f22;
                                        float f26 = f8 * f25;
                                        float f27 = f3 * f25;
                                        lbcVar6.b(canvas, kbcVar2, kbcVar2.h - f26, kbcVar2.i - f27, lbc.l(f22, 0.65f, 1.0f));
                                        lbcVar = lbcVar6;
                                        lbc.a(canvas, kbcVar.a[5], kbcVar.h + f23, kbcVar.i + f24, 1.0f - lbc.l(f22, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                                        lbc.a(canvas, kbcVar2.a[5], kbcVar2.h - f26, kbcVar2.i - f27, lbc.l(f22, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        RectF rectF13 = rectFArr2[6];
                                        RectF rectF14 = rectFArr[6];
                                        if (kbcVar.l || !kbcVar2.l || rectF13.isEmpty() || rectF14.isEmpty()) {
                                            if (kbcVar.l) {
                                                lbc.a(canvas, kbcVar.a[6], kbcVar.h, kbcVar.i, 1.0f - lbc.l(f22, 0.0f, 0.25f), 1.0f, 0.0f, 0.0f);
                                                f10 = f3;
                                                f11 = f8;
                                            } else {
                                                f10 = f3;
                                                f11 = f8;
                                                lbc.h(canvas, kbcVar, 6, f11, f10, f22);
                                            }
                                            if (kbcVar2.l) {
                                                lbc.a(canvas, kbcVar2.a[6], kbcVar2.h, kbcVar2.i, lbc.l(f22, 0.75f, 1.0f), 1.0f, 0.0f, 0.0f);
                                                f = f22;
                                            } else {
                                                f = f22;
                                                lbc.g(canvas, kbcVar2, 6, f11, f10, f);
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
                                            float V17 = cn.V1(f29, f32, f22) + rectF6.right;
                                            float V18 = cn.V1(f30, f33, f22) + rectF6.bottom;
                                            lbc.a(canvas, kbcVar.a[6], V17 - rectF13.right, V18 - rectF13.bottom, f25, 1.0f, 0.0f, 0.0f);
                                            lbc.a(canvas, kbcVar2.a[6], V17 - rectF14.right, V18 - rectF14.bottom, f22, 1.0f, 0.0f, 0.0f);
                                            f = f22;
                                        }
                                        i4 = i2 + 1;
                                        canvas2 = canvas;
                                        f12 = f;
                                        z = i;
                                        rectF9 = rectF3;
                                        rectF7 = rectF;
                                        rectF8 = rectF2;
                                        lbcVar4 = lbcVar;
                                    }
                                }
                            }
                            kbcVar = kbcVar3;
                            rectF = rectF7;
                            rectF2 = rectF8;
                            lbcVar3 = lbcVar2;
                            f7 = interpolation;
                            rectF3 = rectF9;
                            kbcVar2 = kbcVar4;
                            f8 = f13;
                            lbc.a(canvas, kbcVar.a[c2], kbcVar.h, kbcVar.i, 1.0f - lbc.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                            lbc.a(canvas, kbcVar2.a[c2], kbcVar2.h, kbcVar2.i, lbc.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                            lbc.a(canvas, kbcVar.a[4], kbcVar.h, kbcVar.i, 1.0f - lbc.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                            if (!rectFArr[4].isEmpty()) {
                            }
                            rectF5 = rectFArr2[3];
                            RectF rectF122 = rectFArr[3];
                            if (rectF5.isEmpty()) {
                            }
                            lbc.a(canvas, kbcVar.a[3], kbcVar.h, kbcVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                            float f192 = f12;
                            lbc.a(canvas, kbcVar2.a[3], kbcVar2.h, kbcVar2.i, f192, 1.0f, 0.0f, 0.0f);
                            f9 = f192;
                            float f202 = f3;
                            float f212 = f8;
                            lbc.h(canvas, kbcVar, 8, f212, f202, f9);
                            lbc.g(canvas, kbcVar2, 8, f212, f202, f9);
                            float f222 = f9;
                            float f232 = f8 * f222;
                            float f242 = f3 * f222;
                            lbc lbcVar62 = lbcVar3;
                            lbcVar62.b(canvas, kbcVar, kbcVar.h + f232, kbcVar.i + f242, 1.0f - lbc.l(f222, 0.0f, 0.35f));
                            float f252 = 1.0f - f222;
                            float f262 = f8 * f252;
                            float f272 = f3 * f252;
                            lbcVar62.b(canvas, kbcVar2, kbcVar2.h - f262, kbcVar2.i - f272, lbc.l(f222, 0.65f, 1.0f));
                            lbcVar = lbcVar62;
                            lbc.a(canvas, kbcVar.a[5], kbcVar.h + f232, kbcVar.i + f242, 1.0f - lbc.l(f222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                            lbc.a(canvas, kbcVar2.a[5], kbcVar2.h - f262, kbcVar2.i - f272, lbc.l(f222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                            RectF rectF132 = rectFArr2[6];
                            RectF rectF142 = rectFArr[6];
                            if (kbcVar.l) {
                            }
                            if (kbcVar.l) {
                            }
                            if (kbcVar2.l) {
                            }
                            i4 = i2 + 1;
                            canvas2 = canvas;
                            f12 = f;
                            z = i;
                            rectF9 = rectF3;
                            rectF7 = rectF;
                            rectF8 = rectF2;
                            lbcVar4 = lbcVar;
                        }
                    }
                    i3 = i;
                    if (i3 > 0) {
                    }
                    kbcVar = kbcVar3;
                    rectF = rectF7;
                    rectF2 = rectF8;
                    lbcVar3 = lbcVar2;
                    f7 = interpolation;
                    rectF3 = rectF9;
                    kbcVar2 = kbcVar4;
                    f8 = f13;
                    lbc.a(canvas, kbcVar.a[c2], kbcVar.h, kbcVar.i, 1.0f - lbc.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                    lbc.a(canvas, kbcVar2.a[c2], kbcVar2.h, kbcVar2.i, lbc.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                    lbc.a(canvas, kbcVar.a[4], kbcVar.h, kbcVar.i, 1.0f - lbc.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                    if (!rectFArr[4].isEmpty()) {
                    }
                    rectF5 = rectFArr2[3];
                    RectF rectF1222 = rectFArr[3];
                    if (rectF5.isEmpty()) {
                    }
                    lbc.a(canvas, kbcVar.a[3], kbcVar.h, kbcVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                    float f1922 = f12;
                    lbc.a(canvas, kbcVar2.a[3], kbcVar2.h, kbcVar2.i, f1922, 1.0f, 0.0f, 0.0f);
                    f9 = f1922;
                    float f2022 = f3;
                    float f2122 = f8;
                    lbc.h(canvas, kbcVar, 8, f2122, f2022, f9);
                    lbc.g(canvas, kbcVar2, 8, f2122, f2022, f9);
                    float f2222 = f9;
                    float f2322 = f8 * f2222;
                    float f2422 = f3 * f2222;
                    lbc lbcVar622 = lbcVar3;
                    lbcVar622.b(canvas, kbcVar, kbcVar.h + f2322, kbcVar.i + f2422, 1.0f - lbc.l(f2222, 0.0f, 0.35f));
                    float f2522 = 1.0f - f2222;
                    float f2622 = f8 * f2522;
                    float f2722 = f3 * f2522;
                    lbcVar622.b(canvas, kbcVar2, kbcVar2.h - f2622, kbcVar2.i - f2722, lbc.l(f2222, 0.65f, 1.0f));
                    lbcVar = lbcVar622;
                    lbc.a(canvas, kbcVar.a[5], kbcVar.h + f2322, kbcVar.i + f2422, 1.0f - lbc.l(f2222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                    lbc.a(canvas, kbcVar2.a[5], kbcVar2.h - f2622, kbcVar2.i - f2722, lbc.l(f2222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                    RectF rectF1322 = rectFArr2[6];
                    RectF rectF1422 = rectFArr[6];
                    if (kbcVar.l) {
                    }
                    if (kbcVar.l) {
                    }
                    if (kbcVar2.l) {
                    }
                    i4 = i2 + 1;
                    canvas2 = canvas;
                    f12 = f;
                    z = i;
                    rectF9 = rectF3;
                    rectF7 = rectF;
                    rectF8 = rectF2;
                    lbcVar4 = lbcVar;
                }
            }
            lbcVar = lbcVar4;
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
            lbcVar4 = lbcVar;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public eg2[] getCells() {
        return this.r;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            eg2[] eg2VarArr = this.r;
            if (i >= eg2VarArr.length) {
                return;
            }
            eg2VarArr[i].invalidate();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof fc2) {
            ((fc2) drawable).f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rg0 rg0Var = this.a;
        if (rg0Var != null) {
            rg0Var.dispose();
            this.a = null;
        }
        rg0 rg0Var2 = this.b;
        if (rg0Var2 != null) {
            rg0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof fc2) {
            ((fc2) drawable).g(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.K;
        if (drawable == null) {
            drawable = l8c.r0();
        }
        if (l8c.d != null) {
            invalidate();
        }
        boolean z = this.K == null && yxa.B0;
        if (z) {
            drawable = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            this.h = (this.c == null || this.n) ? false : true;
            this.n = false;
        }
        Drawable drawable2 = this.c;
        io ioVar = this.M;
        if (drawable != drawable2 && drawable != null) {
            if (l8c.g1() || this.L || this.h) {
                this.d = this.c;
                this.b = this.a;
            } else {
                rg0 rg0Var = this.a;
                if (rg0Var != null) {
                    rg0Var.dispose();
                    this.a = null;
                }
            }
            this.c = drawable;
            ioVar.f(true, 0.0f);
        }
        boolean z2 = (this.J == null || this.c == null) ? false : true;
        if (z2) {
            b(canvas, this.c, j38.d4);
            Drawable drawable3 = this.d;
            if (drawable3 != null) {
                this.J.e(canvas, drawable3);
            }
        }
        boolean z3 = this.L;
        hx5 hx5Var = this.w;
        float f = (z3 || this.h) ? ioVar.f(false, 1.0f) : hx5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2 && !z2) {
            Drawable drawable4 = i == 0 ? this.d : this.c;
            if (drawable4 != null) {
                int i2 = (i != 1 || this.d == null || (hx5Var == null && !this.L)) ? 255 : (int) (255.0f * f);
                if (i2 > 0) {
                    b(canvas, drawable4, i2);
                    if (i == 0 && this.d != null && f >= 1.0f) {
                        rg0 rg0Var2 = this.b;
                        if (rg0Var2 != null) {
                            rg0Var2.dispose();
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
        if ((getParent() instanceof uo9) && ((uo9) getParent()).h1()) {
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
        if ((this.K instanceof fc2) && isAttachedToWindow()) {
            ((fc2) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        lbc lbcVar = this.J;
        if (lbcVar != null) {
            lbcVar.b = f;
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

    public mbc(Context context, hx5 hx5Var, int i) {
        this(context, hx5Var, i, 0L, null);
    }
}
