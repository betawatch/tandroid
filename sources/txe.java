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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class txe extends LinearLayout {
    public int H;
    public final x7b I;
    public sxe J;
    public Drawable K;
    public boolean L;
    public final un M;
    public of0 a;
    public of0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final nb2[] r;
    public final Drawable s;
    public final hm5 w;
    public final int x;
    public e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public txe(Context context, hm5 hm5Var, int i, long j, ave aveVar) {
        super(context);
        String M0;
        String sb;
        String str;
        int i2;
        n57 n57Var;
        n57 n57Var2;
        int i3;
        nb2[] nb2VarArr;
        Context context2 = context;
        int i4 = i;
        this.r = new nb2[2];
        this.H = -1;
        this.I = new x7b(this, (byte) 19);
        this.M = new un(this, 0L, 350L, q33.h);
        this.x = i4;
        int i5 = yhf.w0;
        this.w = hm5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        ave aveVar2 = aveVar;
        this.s = eve.X0(context2, R.drawable.greydivider_bottom, eve.u0(eve.V6, aveVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i4 == 3) {
            boolean z = j < 0;
            lgc lgcVar = new lgc();
            lgcVar.message = md6.M0(z ? 2131752366 : 2131743102, null);
            bgc bgcVar = new bgc();
            lgcVar.reply_to = bgcVar;
            bgcVar.flags |= 1;
            if (j == 0) {
                bgcVar.reply_to_peer_id = new umc();
                lgcVar.reply_to.reply_to_peer_id.user_id = yhf.h(yhf.w0).e();
            } else {
                bgcVar.reply_to_peer_id = new qmc();
                lgcVar.reply_to.reply_to_peer_id.channel_id = -j;
            }
            lgc lgcVar2 = new lgc();
            lgcVar.replyMessage = lgcVar2;
            lgcVar2.media = new nec();
            a9c a9cVar = lgcVar.replyMessage;
            if (j == 0) {
                a9cVar.from_id = new umc();
                lgcVar.replyMessage.from_id.user_id = yhf.h(yhf.w0).e();
                lgcVar.replyMessage.peer_id = new umc();
                lgcVar.replyMessage.peer_id.user_id = yhf.h(yhf.w0).e();
            } else {
                a9cVar.from_id = new qmc();
                a9c a9cVar2 = lgcVar.replyMessage;
                long j2 = -j;
                a9cVar2.from_id.channel_id = j2;
                a9cVar2.peer_id = new qmc();
                lgcVar.replyMessage.peer_id.channel_id = j2;
            }
            lgcVar.replyMessage.message = md6.M0(z ? 2131752363 : 2131743099, null);
            ifc ifcVar = new ifc();
            lgcVar.media = ifcVar;
            ifcVar.webpage = new hdd();
            xcd xcdVar = lgcVar.media.webpage;
            xcdVar.embed_url = "https://telegram.org/";
            xcdVar.flags |= 2;
            xcdVar.site_name = md6.M0(R.string.AppName, null);
            xcd xcdVar2 = lgcVar.media.webpage;
            xcdVar2.flags |= 4;
            xcdVar2.title = md6.M0(z ? 2131752364 : 2131743100, null);
            xcd xcdVar3 = lgcVar.media.webpage;
            xcdVar3.flags |= 8;
            xcdVar3.description = md6.M0(z ? 2131752365 : 2131743101, null);
            lgcVar.date = currentTimeMillis - 3540;
            lgcVar.dialog_id = 1L;
            lgcVar.flags = jq7.h4;
            if (j == 0) {
                umc umcVar = new umc();
                lgcVar.from_id = umcVar;
                umcVar.user_id = yhf.h(yhf.w0).e();
            } else {
                qmc qmcVar = new qmc();
                lgcVar.from_id = qmcVar;
                qmcVar.channel_id = -j;
            }
            lgcVar.id = 1;
            lgcVar.out = false;
            if (j == 0) {
                umc umcVar2 = new umc();
                lgcVar.peer_id = umcVar2;
                umcVar2.user_id = 0L;
            } else {
                qmc qmcVar2 = new qmc();
                lgcVar.peer_id = qmcVar2;
                qmcVar2.channel_id = -j;
            }
            n57 n57Var3 = new n57(yhf.w0, lgcVar, true, false);
            n57Var3.w1 = true;
            n57Var3.m2 = true;
            n57Var3.S1 = false;
            n57Var3.T = 1L;
            n57Var2 = n57Var3;
        } else if (i4 == 2) {
            lgc lgcVar3 = new lgc();
            lgcVar3.message = md6.M0(2131751276, null);
            lgcVar3.date = currentTimeMillis - 3540;
            lgcVar3.dialog_id = 1L;
            lgcVar3.flags = jq7.h4;
            umc umcVar3 = new umc();
            lgcVar3.from_id = umcVar3;
            umcVar3.user_id = yhf.h(yhf.w0).e();
            lgcVar3.id = 1;
            lgcVar3.media = new nec();
            lgcVar3.out = false;
            umc umcVar4 = new umc();
            lgcVar3.peer_id = umcVar4;
            umcVar4.user_id = 0L;
            n57Var2 = new n57(yhf.w0, lgcVar3, true, false);
            n57Var2.S1 = false;
            n57Var2.T = 1L;
            n57Var2.G = md6.M0(2131751274, null);
            n57Var2.n2 = context2.getDrawable(R.drawable.dino_pic);
            n57Var2.e1 = 5;
            n57Var2.f1 = 0L;
        } else {
            lgc lgcVar4 = new lgc();
            if (i4 == 0) {
                M0 = md6.M0(2131750523, null);
                lgcVar4.message = M0;
            } else {
                M0 = md6.M0(2131747855, null);
                lgcVar4.message = M0;
            }
            int indexOf = M0.indexOf("👋");
            if (indexOf >= 0) {
                fdc fdcVar = new fdc();
                fdcVar.offset = indexOf;
                fdcVar.length = 2;
                fdcVar.document_id = 5386654653003864312L;
                lgcVar4.entities.add(fdcVar);
            }
            int i6 = currentTimeMillis - 3540;
            lgcVar4.date = i6;
            lgcVar4.dialog_id = 1L;
            lgcVar4.flags = jq7.h4;
            umc umcVar5 = new umc();
            lgcVar4.from_id = umcVar5;
            umcVar5.user_id = yhf.h(yhf.w0).e();
            lgcVar4.id = 1;
            lgcVar4.media = new nec();
            lgcVar4.out = true;
            umc umcVar6 = new umc();
            lgcVar4.peer_id = umcVar6;
            umcVar6.user_id = 0L;
            n57 n57Var4 = new n57(yhf.w0, lgcVar4, true, false);
            lgc lgcVar5 = new lgc();
            if (i4 == 0) {
                sb = md6.M0(2131750525, null);
                lgcVar5.message = sb;
            } else {
                String M02 = md6.M0(2131747857, null);
                StringBuilder sb2 = new StringBuilder(M02);
                int indexOf2 = M02.indexOf(42);
                int lastIndexOf = M02.lastIndexOf(42);
                if (indexOf2 != -1 && lastIndexOf != -1) {
                    sb2.replace(lastIndexOf, lastIndexOf + 1, "");
                    sb2.replace(indexOf2, indexOf2 + 1, "");
                    udc udcVar = new udc();
                    udcVar.offset = indexOf2;
                    udcVar.length = (lastIndexOf - indexOf2) - 1;
                    udcVar.url = "https://telegram.org";
                    lgcVar5.entities.add(udcVar);
                }
                sb = sb2.toString();
                lgcVar5.message = sb;
            }
            int indexOf3 = sb.indexOf("😎");
            if (indexOf3 >= 0) {
                fdc fdcVar2 = new fdc();
                fdcVar2.offset = indexOf3;
                fdcVar2.length = 2;
                fdcVar2.document_id = 5373141891321699086L;
                lgcVar5.entities.add(fdcVar2);
            }
            lgcVar5.date = currentTimeMillis - 2640;
            lgcVar5.dialog_id = 1L;
            lgcVar5.flags = jq7.h4;
            umc umcVar7 = new umc();
            lgcVar5.from_id = umcVar7;
            umcVar7.user_id = yhf.h(yhf.w0).e();
            lgcVar5.id = 1;
            lgcVar5.media = new nec();
            lgcVar5.out = true;
            umc umcVar8 = new umc();
            lgcVar5.peer_id = umcVar8;
            umcVar8.user_id = 0L;
            n57 n57Var5 = new n57(yhf.w0, lgcVar5, true, false);
            n57Var5.S1 = false;
            n57Var5.e1 = 5;
            n57Var5.f1 = 0L;
            n57Var5.T = 1L;
            lgc lgcVar6 = new lgc();
            if (i4 == 0) {
                lgcVar6.message = md6.M0(2131750526, null);
            } else {
                lgcVar6.message = md6.M0(2131747858, null);
            }
            lgcVar6.date = i6;
            lgcVar6.dialog_id = 1L;
            lgcVar6.flags = jq7.n4;
            lgcVar6.from_id = new umc();
            lgcVar6.id = 1;
            bgc bgcVar2 = new bgc();
            lgcVar6.reply_to = bgcVar2;
            bgcVar2.flags |= 16;
            bgcVar2.reply_to_msg_id = 5;
            lgcVar6.media = new nec();
            lgcVar6.out = false;
            umc umcVar9 = new umc();
            lgcVar6.peer_id = umcVar9;
            umcVar9.user_id = yhf.h(yhf.w0).e();
            n57 n57Var6 = new n57(yhf.w0, lgcVar6, true, false);
            if (i4 == 0) {
                str = null;
            } else {
                str = null;
                n57Var6.D0 = md6.M0(2131747856, null);
            }
            n57Var6.T = 1L;
            n57Var6.S1 = false;
            n57Var6.C = n57Var4;
            if (i4 == 0) {
                n57Var6.G = md6.M0(2131752133, str);
                n57Var6.n2 = context2.getDrawable(R.drawable.widget_avatar_8);
            }
            if (i4 == 4) {
                iad iadVar = new iad();
                String M03 = md6.M0(2131749037, str);
                iadVar.first_name = M03;
                n57Var6.G = M03;
                i2 = 0;
                n57Var6.n2 = new md0(0, iadVar);
            } else {
                i2 = 0;
            }
            n57Var = n57Var6;
            n57Var2 = n57Var5;
            i3 = i2;
            while (true) {
                nb2VarArr = this.r;
                if (i3 < nb2VarArr.length) {
                    return;
                }
                int i7 = i4;
                nb2VarArr[i3] = new qxe(this, context2, i5, aveVar2, context, i7);
                this.r[i3].setDelegate(new dk8(this, (byte) 27));
                nb2 nb2Var = this.r[i3];
                nb2Var.l6 = (i7 == 2 || i7 == 4) ? 1 : i2;
                nb2Var.setFullyDraw(true);
                if (i7 == 0) {
                    this.r[i3].Q6 = new mb2();
                }
                n57 n57Var7 = i3 == 0 ? n57Var : n57Var2;
                if (n57Var7 != null) {
                    this.r[i3].O3(n57Var7, null, false, false, false);
                    addView(this.r[i3], f2i.o(-1, -2));
                }
                i3++;
                context2 = context;
                aveVar2 = aveVar;
                i4 = i7;
            }
        }
        n57Var = null;
        i2 = 0;
        i3 = i2;
        while (true) {
            nb2VarArr = this.r;
            if (i3 < nb2VarArr.length) {
            }
            i3++;
            context2 = context;
            aveVar2 = aveVar;
            i4 = i7;
        }
    }

    private Drawable getCompactBackground() {
        int v0 = eve.v0(null, eve.oa, false);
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
        if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof gi7)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            if (drawable instanceof pf0) {
                this.a = ((pf0) drawable).b(canvas, this);
                return;
            } else {
                drawable.draw(canvas);
                return;
            }
        }
        if (!(drawable instanceof BitmapDrawable)) {
            s5b.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        bitmapDrawable.setFilterBitmap(true);
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            canvas.save();
            float f = 2.0f / pm.p;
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
        sxe sxeVar;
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
        sxe sxeVar2;
        RectF rectF4;
        RectF[] rectFArr2;
        char c2;
        int i3;
        rxe rxeVar;
        sxe sxeVar3;
        float f7;
        rxe rxeVar2;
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
        sxe sxeVar4 = this.J;
        RectF rectF6 = sxeVar4.i;
        RectF rectF7 = sxeVar4.h;
        RectF rectF8 = sxeVar4.g;
        RectF rectF9 = sxeVar4.f;
        float f12 = sxeVar4.b;
        boolean z = false;
        int i4 = 0;
        while (true) {
            nb2[] nb2VarArr = sxeVar4.q.r;
            if (i4 >= nb2VarArr.length) {
                invalidate();
                return;
            }
            nb2 nb2Var = nb2VarArr[i4];
            rxe rxeVar3 = sxeVar4.d[i4];
            rxe rxeVar4 = sxeVar4.e[i4];
            if (nb2Var != null && rxeVar3 != null) {
                RectF[] rectFArr3 = rxeVar3.b;
                if (nb2Var.getMessageObject() != null && nb2Var.U1(z) != null) {
                    tb2 transitionParams = nb2Var.getTransitionParams();
                    i = z;
                    if (transitionParams.L0 || transitionParams.H0 || transitionParams.N1 != 1.0f) {
                        transitionParams.e();
                    }
                    rxeVar4.a(nb2Var);
                    RectF[] rectFArr4 = rxeVar4.b;
                    float f13 = (rxeVar4.h + rxeVar4.j) - (rxeVar3.h + rxeVar3.j);
                    float f14 = (rxeVar4.i + rxeVar4.k) - (rxeVar3.i + rxeVar3.k);
                    rectF9.set(rectFArr3[i]);
                    rectF9.offset(rxeVar3.h, rxeVar3.i);
                    rectF8.set(rectFArr4[i]);
                    rectF8.offset(rxeVar4.h, rxeVar4.i);
                    i2 = i4;
                    if (rxeVar3.l) {
                        f2 = 0.06f;
                    } else {
                        rectF9.set(rectF8);
                        f2 = 0.06f;
                        rectF9.offset(-f13, -f14);
                        rectF9.inset(rectF9.width() * 0.06f, 0.0f);
                    }
                    if (!rxeVar4.l) {
                        rectF8.set(rectF9);
                        rectF8.offset(f13, f14);
                        rectF8.inset(rectF8.width() * f2, 0.0f);
                    }
                    sxe.j(f12, rectF7, rectF9, rectF8);
                    rectF6.set(rectF7);
                    if (rxeVar3.l) {
                        f3 = f14;
                        sxeVar4.c(canvas2, rxeVar3.a[i], rectFArr3[i], rxeVar4.l ? 1.0f - sxe.l(f12, 0.4f, 0.8f) : 1.0f - f12);
                    } else {
                        f3 = f14;
                    }
                    if (rxeVar4.l) {
                        sxeVar4.c(canvas2, rxeVar4.a[i], rectFArr4[i], rxeVar3.l ? sxe.l(f12, 0.0f, 0.5f) : f12);
                    }
                    if (rxeVar3.l) {
                        c = 7;
                        sxeVar4.c(canvas2, rxeVar3.a[7], rectFArr3[i], 1.0f - sxe.l(f12, 0.0f, 0.35f));
                    } else {
                        c = 7;
                    }
                    if (rxeVar4.l) {
                        rectFArr = rectFArr4;
                        sxeVar4.c(canvas2, rxeVar4.a[c], rectFArr4[i], sxe.l(f12, 0.65f, 1.0f));
                    } else {
                        rectFArr = rectFArr4;
                    }
                    int i5 = (!rxeVar3.l || rectFArr3[1].isEmpty()) ? i : 1;
                    int i6 = (!rxeVar4.l || rectFArr[1].isEmpty()) ? i : 1;
                    if (i5 != 0) {
                        float l2 = sxe.l(f12, 0.0f, 0.6f);
                        rectF9.set(rectFArr3[1]);
                        rectF9.offset(rxeVar3.h, rxeVar3.i);
                        sxe.k(rectF8, rxeVar4, rectF9);
                        sxe.i(rectF8, rxeVar3);
                        sxe.j(l2, rectF7, rectF9, rectF8);
                        rectF7.left = pm.V1(rectF9.left, rectF8.left, f12);
                        f4 = 1.0f;
                        sxeVar4.c(canvas2, rxeVar3.a[1], rectFArr3[1], 1.0f - l2);
                    } else {
                        f4 = 1.0f;
                    }
                    if (i6 != 0) {
                        float l3 = sxe.l(f12, 0.25f, f4);
                        rectF8.set(rectFArr[1]);
                        rectF8.offset(rxeVar4.h, rxeVar4.i);
                        sxe.k(rectF9, rxeVar3, rectF8);
                        sxe.i(rectF9, rxeVar4);
                        sxe.j(l3, rectF7, rectF9, rectF8);
                        rectF7.left = pm.V1(rectF9.left, rectF8.left, f12);
                        sxeVar4.c(canvas2, rxeVar4.a[1], rectFArr[1], l3);
                    }
                    q33 q33Var = q33.j;
                    if (rxeVar4.l) {
                        f6 = 0.0f;
                        l = sxe.l(f12, 0.0f, 0.6f);
                        f5 = 1.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        l = sxe.l(f12, 0.4f, 1.0f);
                    }
                    float interpolation = q33Var.getInterpolation(l);
                    float interpolation2 = q33Var.getInterpolation(rxeVar4.l ? sxe.l(f12, 0.3f, f5) : sxe.l(f12, f6, 0.7f));
                    RectF rectF10 = rectFArr3[2];
                    RectF rectF11 = rectFArr[2];
                    if (rectF10.isEmpty() || rectF11.isEmpty()) {
                        sxeVar2 = sxeVar4;
                        rectF4 = rectF10;
                        rectFArr2 = rectFArr3;
                        c2 = 2;
                    } else {
                        c2 = 2;
                        Layout layout = rxeVar3.e;
                        if (layout == null || rxeVar4.e == null) {
                            sxeVar2 = sxeVar4;
                            rectF4 = rectF10;
                            rectFArr2 = rectFArr3;
                        } else {
                            CharSequence text = layout.getText();
                            CharSequence text2 = rxeVar4.e.getText();
                            sxeVar2 = sxeVar4;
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
                                rxeVar3.b(i3);
                                rxeVar4.b(i3);
                                float f15 = rxeVar3.g;
                                float f16 = rxeVar3.f;
                                if (f15 > f16) {
                                    float f17 = rxeVar4.g;
                                    float f18 = rxeVar4.f;
                                    if (f17 > f18) {
                                        float V1 = pm.V1(rxeVar3.h + f16, rxeVar4.h + f18, f12);
                                        float V12 = pm.V1(rectF4.centerY() + rxeVar3.i, rectF11.centerY() + rxeVar4.i, interpolation);
                                        float V13 = pm.V1(rxeVar3.g - rxeVar3.f, rxeVar4.g - rxeVar4.f, f12);
                                        rectF = rectF7;
                                        rectF2 = rectF8;
                                        f7 = interpolation;
                                        sxe sxeVar5 = sxeVar2;
                                        sxeVar5.d(canvas, rxeVar3, V1, V12, V13, 1.0f - sxe.l(f12, 0.45f, 0.8f), 1.0f - sxe.l(f12, 0.0f, 0.35f));
                                        rxeVar = rxeVar3;
                                        sxeVar5.d(canvas, rxeVar4, V1, V12, V13, sxe.l(f12, 0.2f, 0.55f), sxe.l(f12, 0.55f, 0.95f));
                                        sxeVar3 = sxeVar5;
                                        rxeVar2 = rxeVar4;
                                        rectF3 = rectF9;
                                        f8 = f13;
                                        sxe.a(canvas, rxeVar.a[4], rxeVar.h, rxeVar.i, 1.0f - sxe.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        if (!rectFArr[4].isEmpty()) {
                                            float l4 = sxe.l(f12, 0.4f, 1.0f);
                                            sxe.a(canvas, rxeVar2.a[4], rxeVar2.h, rxeVar2.i, l4, pm.V1(0.5f, 1.0f, l4), rectFArr[4].centerX(), rectFArr[4].centerY());
                                        }
                                        rectF5 = rectFArr2[3];
                                        RectF rectF12 = rectFArr[3];
                                        if (!rectF5.isEmpty() || rectF12.isEmpty()) {
                                            sxe.a(canvas, rxeVar.a[3], rxeVar.h, rxeVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                                            float f19 = f12;
                                            sxe.a(canvas, rxeVar2.a[3], rxeVar2.h, rxeVar2.i, f19, 1.0f, 0.0f, 0.0f);
                                            f9 = f19;
                                        } else {
                                            float V14 = pm.V1(rxeVar.h + rectF5.left, rxeVar2.h + rectF12.left, interpolation2);
                                            float V15 = pm.V1(rectF5.centerY() + rxeVar.i, rectF12.centerY() + rxeVar2.i, f7);
                                            float V16 = pm.V1(rectF5.width(), rectF12.width(), interpolation2);
                                            sxe.f(canvas, rxeVar.a[3], V14, V15, rectF5.left, rectF5.centerY(), V16 / rectF5.width(), 1.0f - sxe.l(f12, 0.44f, 0.58f));
                                            sxe.f(canvas, rxeVar2.a[3], V14, V15, rectF12.left, rectF12.centerY(), V16 / rectF12.width(), sxe.l(f12, 0.36f, 0.5f));
                                            f9 = f12;
                                        }
                                        float f20 = f3;
                                        float f21 = f8;
                                        sxe.h(canvas, rxeVar, 8, f21, f20, f9);
                                        sxe.g(canvas, rxeVar2, 8, f21, f20, f9);
                                        float f22 = f9;
                                        float f23 = f8 * f22;
                                        float f24 = f3 * f22;
                                        sxe sxeVar6 = sxeVar3;
                                        sxeVar6.b(canvas, rxeVar, rxeVar.h + f23, rxeVar.i + f24, 1.0f - sxe.l(f22, 0.0f, 0.35f));
                                        float f25 = 1.0f - f22;
                                        float f26 = f8 * f25;
                                        float f27 = f3 * f25;
                                        sxeVar6.b(canvas, rxeVar2, rxeVar2.h - f26, rxeVar2.i - f27, sxe.l(f22, 0.65f, 1.0f));
                                        sxeVar = sxeVar6;
                                        sxe.a(canvas, rxeVar.a[5], rxeVar.h + f23, rxeVar.i + f24, 1.0f - sxe.l(f22, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                                        sxe.a(canvas, rxeVar2.a[5], rxeVar2.h - f26, rxeVar2.i - f27, sxe.l(f22, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        RectF rectF13 = rectFArr2[6];
                                        RectF rectF14 = rectFArr[6];
                                        if (rxeVar.l || !rxeVar2.l || rectF13.isEmpty() || rectF14.isEmpty()) {
                                            if (rxeVar.l) {
                                                sxe.a(canvas, rxeVar.a[6], rxeVar.h, rxeVar.i, 1.0f - sxe.l(f22, 0.0f, 0.25f), 1.0f, 0.0f, 0.0f);
                                                f10 = f3;
                                                f11 = f8;
                                            } else {
                                                f10 = f3;
                                                f11 = f8;
                                                sxe.h(canvas, rxeVar, 6, f11, f10, f22);
                                            }
                                            if (rxeVar2.l) {
                                                sxe.a(canvas, rxeVar2.a[6], rxeVar2.h, rxeVar2.i, sxe.l(f22, 0.75f, 1.0f), 1.0f, 0.0f, 0.0f);
                                                f = f22;
                                            } else {
                                                f = f22;
                                                sxe.g(canvas, rxeVar2, 6, f11, f10, f);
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
                                            float V17 = pm.V1(f29, f32, f22) + rectF6.right;
                                            float V18 = pm.V1(f30, f33, f22) + rectF6.bottom;
                                            sxe.a(canvas, rxeVar.a[6], V17 - rectF13.right, V18 - rectF13.bottom, f25, 1.0f, 0.0f, 0.0f);
                                            sxe.a(canvas, rxeVar2.a[6], V17 - rectF14.right, V18 - rectF14.bottom, f22, 1.0f, 0.0f, 0.0f);
                                            f = f22;
                                        }
                                        i4 = i2 + 1;
                                        canvas2 = canvas;
                                        f12 = f;
                                        z = i;
                                        rectF9 = rectF3;
                                        rectF7 = rectF;
                                        rectF8 = rectF2;
                                        sxeVar4 = sxeVar;
                                    }
                                }
                            }
                            rxeVar = rxeVar3;
                            rectF = rectF7;
                            rectF2 = rectF8;
                            sxeVar3 = sxeVar2;
                            f7 = interpolation;
                            rectF3 = rectF9;
                            rxeVar2 = rxeVar4;
                            f8 = f13;
                            sxe.a(canvas, rxeVar.a[c2], rxeVar.h, rxeVar.i, 1.0f - sxe.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                            sxe.a(canvas, rxeVar2.a[c2], rxeVar2.h, rxeVar2.i, sxe.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                            sxe.a(canvas, rxeVar.a[4], rxeVar.h, rxeVar.i, 1.0f - sxe.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                            if (!rectFArr[4].isEmpty()) {
                            }
                            rectF5 = rectFArr2[3];
                            RectF rectF122 = rectFArr[3];
                            if (rectF5.isEmpty()) {
                            }
                            sxe.a(canvas, rxeVar.a[3], rxeVar.h, rxeVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                            float f192 = f12;
                            sxe.a(canvas, rxeVar2.a[3], rxeVar2.h, rxeVar2.i, f192, 1.0f, 0.0f, 0.0f);
                            f9 = f192;
                            float f202 = f3;
                            float f212 = f8;
                            sxe.h(canvas, rxeVar, 8, f212, f202, f9);
                            sxe.g(canvas, rxeVar2, 8, f212, f202, f9);
                            float f222 = f9;
                            float f232 = f8 * f222;
                            float f242 = f3 * f222;
                            sxe sxeVar62 = sxeVar3;
                            sxeVar62.b(canvas, rxeVar, rxeVar.h + f232, rxeVar.i + f242, 1.0f - sxe.l(f222, 0.0f, 0.35f));
                            float f252 = 1.0f - f222;
                            float f262 = f8 * f252;
                            float f272 = f3 * f252;
                            sxeVar62.b(canvas, rxeVar2, rxeVar2.h - f262, rxeVar2.i - f272, sxe.l(f222, 0.65f, 1.0f));
                            sxeVar = sxeVar62;
                            sxe.a(canvas, rxeVar.a[5], rxeVar.h + f232, rxeVar.i + f242, 1.0f - sxe.l(f222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                            sxe.a(canvas, rxeVar2.a[5], rxeVar2.h - f262, rxeVar2.i - f272, sxe.l(f222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                            RectF rectF132 = rectFArr2[6];
                            RectF rectF142 = rectFArr[6];
                            if (rxeVar.l) {
                            }
                            if (rxeVar.l) {
                            }
                            if (rxeVar2.l) {
                            }
                            i4 = i2 + 1;
                            canvas2 = canvas;
                            f12 = f;
                            z = i;
                            rectF9 = rectF3;
                            rectF7 = rectF;
                            rectF8 = rectF2;
                            sxeVar4 = sxeVar;
                        }
                    }
                    i3 = i;
                    if (i3 > 0) {
                    }
                    rxeVar = rxeVar3;
                    rectF = rectF7;
                    rectF2 = rectF8;
                    sxeVar3 = sxeVar2;
                    f7 = interpolation;
                    rectF3 = rectF9;
                    rxeVar2 = rxeVar4;
                    f8 = f13;
                    sxe.a(canvas, rxeVar.a[c2], rxeVar.h, rxeVar.i, 1.0f - sxe.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                    sxe.a(canvas, rxeVar2.a[c2], rxeVar2.h, rxeVar2.i, sxe.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                    sxe.a(canvas, rxeVar.a[4], rxeVar.h, rxeVar.i, 1.0f - sxe.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                    if (!rectFArr[4].isEmpty()) {
                    }
                    rectF5 = rectFArr2[3];
                    RectF rectF1222 = rectFArr[3];
                    if (rectF5.isEmpty()) {
                    }
                    sxe.a(canvas, rxeVar.a[3], rxeVar.h, rxeVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                    float f1922 = f12;
                    sxe.a(canvas, rxeVar2.a[3], rxeVar2.h, rxeVar2.i, f1922, 1.0f, 0.0f, 0.0f);
                    f9 = f1922;
                    float f2022 = f3;
                    float f2122 = f8;
                    sxe.h(canvas, rxeVar, 8, f2122, f2022, f9);
                    sxe.g(canvas, rxeVar2, 8, f2122, f2022, f9);
                    float f2222 = f9;
                    float f2322 = f8 * f2222;
                    float f2422 = f3 * f2222;
                    sxe sxeVar622 = sxeVar3;
                    sxeVar622.b(canvas, rxeVar, rxeVar.h + f2322, rxeVar.i + f2422, 1.0f - sxe.l(f2222, 0.0f, 0.35f));
                    float f2522 = 1.0f - f2222;
                    float f2622 = f8 * f2522;
                    float f2722 = f3 * f2522;
                    sxeVar622.b(canvas, rxeVar2, rxeVar2.h - f2622, rxeVar2.i - f2722, sxe.l(f2222, 0.65f, 1.0f));
                    sxeVar = sxeVar622;
                    sxe.a(canvas, rxeVar.a[5], rxeVar.h + f2322, rxeVar.i + f2422, 1.0f - sxe.l(f2222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                    sxe.a(canvas, rxeVar2.a[5], rxeVar2.h - f2622, rxeVar2.i - f2722, sxe.l(f2222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                    RectF rectF1322 = rectFArr2[6];
                    RectF rectF1422 = rectFArr[6];
                    if (rxeVar.l) {
                    }
                    if (rxeVar.l) {
                    }
                    if (rxeVar2.l) {
                    }
                    i4 = i2 + 1;
                    canvas2 = canvas;
                    f12 = f;
                    z = i;
                    rectF9 = rectF3;
                    rectF7 = rectF;
                    rectF8 = rectF2;
                    sxeVar4 = sxeVar;
                }
            }
            sxeVar = sxeVar4;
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
            sxeVar4 = sxeVar;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public nb2[] getCells() {
        return this.r;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            nb2[] nb2VarArr = this.r;
            if (i >= nb2VarArr.length) {
                return;
            }
            nb2VarArr[i].invalidate();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof y72) {
            ((y72) drawable).f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        of0 of0Var = this.a;
        if (of0Var != null) {
            of0Var.dispose();
            this.a = null;
        }
        of0 of0Var2 = this.b;
        if (of0Var2 != null) {
            of0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof y72) {
            ((y72) drawable).g(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.K;
        if (drawable == null) {
            drawable = eve.r0();
        }
        if (eve.d != null) {
            invalidate();
        }
        boolean z = this.K == null && yda.B0;
        if (z) {
            drawable = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            this.h = (this.c == null || this.n) ? false : true;
            this.n = false;
        }
        Drawable drawable2 = this.c;
        un unVar = this.M;
        if (drawable != drawable2 && drawable != null) {
            if (eve.g1() || this.L || this.h) {
                this.d = this.c;
                this.b = this.a;
            } else {
                of0 of0Var = this.a;
                if (of0Var != null) {
                    of0Var.dispose();
                    this.a = null;
                }
            }
            this.c = drawable;
            unVar.f(true, 0.0f);
        }
        boolean z2 = (this.J == null || this.c == null) ? false : true;
        if (z2) {
            b(canvas, this.c, jq7.d4);
            Drawable drawable3 = this.d;
            if (drawable3 != null) {
                this.J.e(canvas, drawable3);
            }
        }
        boolean z3 = this.L;
        hm5 hm5Var = this.w;
        float f = (z3 || this.h) ? unVar.f(false, 1.0f) : hm5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2 && !z2) {
            Drawable drawable4 = i == 0 ? this.d : this.c;
            if (drawable4 != null) {
                int i2 = (i != 1 || this.d == null || (hm5Var == null && !this.L)) ? 255 : (int) (255.0f * f);
                if (i2 > 0) {
                    b(canvas, drawable4, i2);
                    if (i == 0 && this.d != null && f >= 1.0f) {
                        of0 of0Var2 = this.b;
                        if (of0Var2 != null) {
                            of0Var2.dispose();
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
        if ((getParent() instanceof a89) && ((a89) getParent()).h1()) {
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
        if ((this.K instanceof y72) && isAttachedToWindow()) {
            ((y72) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        sxe sxeVar = this.J;
        if (sxeVar != null) {
            sxeVar.b = f;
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

    public txe(Context context, hm5 hm5Var, int i) {
        this(context, hm5Var, i, 0L, null);
    }
}
