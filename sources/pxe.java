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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class pxe extends LinearLayout {
    public int H;
    public final ocb I;
    public oxe J;
    public Drawable K;
    public boolean L;
    public final un M;
    public pf0 a;
    public pf0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final hc2[] r;
    public final Drawable s;
    public final fo5 w;
    public final int x;
    public e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04a1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pxe(Context context, fo5 fo5Var, int i, long j, wue wueVar) {
        super(context);
        String M0;
        String sb;
        String str;
        int i2;
        z77 z77Var;
        z77 z77Var2;
        int i3;
        hc2[] hc2VarArr;
        Context context2 = context;
        int i4 = i;
        this.r = new hc2[2];
        this.H = -1;
        this.I = new ocb(this, (byte) 20);
        this.M = new un(this, 0L, 350L, t43.h);
        this.x = i4;
        int i5 = zhf.w0;
        this.w = fo5Var;
        setWillNotDraw(false);
        setOrientation(1);
        setPadding(0, pm.M(11.0f), 0, pm.M(11.0f));
        wue wueVar2 = wueVar;
        this.s = ave.X0(context2, R.drawable.greydivider_bottom, ave.u0(ave.V6, wueVar2));
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (i4 == 3) {
            boolean z = j < 0;
            thc thcVar = new thc();
            thcVar.message = rf6.M0(z ? 2131752366 : 2131743164, null);
            jhc jhcVar = new jhc();
            thcVar.reply_to = jhcVar;
            jhcVar.flags |= 1;
            if (j == 0) {
                jhcVar.reply_to_peer_id = new wnc();
                thcVar.reply_to.reply_to_peer_id.user_id = zhf.h(zhf.w0).e();
            } else {
                jhcVar.reply_to_peer_id = new snc();
                thcVar.reply_to.reply_to_peer_id.channel_id = -j;
            }
            thc thcVar2 = new thc();
            thcVar.replyMessage = thcVar2;
            thcVar2.media = new vfc();
            fac facVar = thcVar.replyMessage;
            if (j == 0) {
                facVar.from_id = new wnc();
                thcVar.replyMessage.from_id.user_id = zhf.h(zhf.w0).e();
                thcVar.replyMessage.peer_id = new wnc();
                thcVar.replyMessage.peer_id.user_id = zhf.h(zhf.w0).e();
            } else {
                facVar.from_id = new snc();
                fac facVar2 = thcVar.replyMessage;
                long j2 = -j;
                facVar2.from_id.channel_id = j2;
                facVar2.peer_id = new snc();
                thcVar.replyMessage.peer_id.channel_id = j2;
            }
            thcVar.replyMessage.message = rf6.M0(z ? 2131752363 : 2131743161, null);
            ogc ogcVar = new ogc();
            thcVar.media = ogcVar;
            ogcVar.webpage = new edd();
            tcd tcdVar = thcVar.media.webpage;
            tcdVar.embed_url = "https://telegram.org/";
            tcdVar.flags |= 2;
            tcdVar.site_name = rf6.M0(R.string.AppName, null);
            tcd tcdVar2 = thcVar.media.webpage;
            tcdVar2.flags |= 4;
            tcdVar2.title = rf6.M0(z ? 2131752364 : 2131743162, null);
            tcd tcdVar3 = thcVar.media.webpage;
            tcdVar3.flags |= 8;
            tcdVar3.description = rf6.M0(z ? 2131752365 : 2131743163, null);
            thcVar.date = currentTimeMillis - 3540;
            thcVar.dialog_id = 1L;
            thcVar.flags = ws7.h4;
            if (j == 0) {
                wnc wncVar = new wnc();
                thcVar.from_id = wncVar;
                wncVar.user_id = zhf.h(zhf.w0).e();
            } else {
                snc sncVar = new snc();
                thcVar.from_id = sncVar;
                sncVar.channel_id = -j;
            }
            thcVar.id = 1;
            thcVar.out = false;
            if (j == 0) {
                wnc wncVar2 = new wnc();
                thcVar.peer_id = wncVar2;
                wncVar2.user_id = 0L;
            } else {
                snc sncVar2 = new snc();
                thcVar.peer_id = sncVar2;
                sncVar2.channel_id = -j;
            }
            z77 z77Var3 = new z77(zhf.w0, thcVar, true, false);
            z77Var3.w1 = true;
            z77Var3.m2 = true;
            z77Var3.S1 = false;
            z77Var3.T = 1L;
            z77Var2 = z77Var3;
        } else if (i4 == 2) {
            thc thcVar3 = new thc();
            thcVar3.message = rf6.M0(2131751276, null);
            thcVar3.date = currentTimeMillis - 3540;
            thcVar3.dialog_id = 1L;
            thcVar3.flags = ws7.h4;
            wnc wncVar3 = new wnc();
            thcVar3.from_id = wncVar3;
            wncVar3.user_id = zhf.h(zhf.w0).e();
            thcVar3.id = 1;
            thcVar3.media = new vfc();
            thcVar3.out = false;
            wnc wncVar4 = new wnc();
            thcVar3.peer_id = wncVar4;
            wncVar4.user_id = 0L;
            z77Var2 = new z77(zhf.w0, thcVar3, true, false);
            z77Var2.S1 = false;
            z77Var2.T = 1L;
            z77Var2.G = rf6.M0(2131751274, null);
            z77Var2.n2 = context2.getDrawable(R.drawable.dino_pic);
            z77Var2.e1 = 5;
            z77Var2.f1 = 0L;
        } else {
            thc thcVar4 = new thc();
            if (i4 == 0) {
                M0 = rf6.M0(2131750523, null);
                thcVar4.message = M0;
            } else {
                M0 = rf6.M0(2131747855, null);
                thcVar4.message = M0;
            }
            int indexOf = M0.indexOf("👋");
            if (indexOf >= 0) {
                nec necVar = new nec();
                necVar.offset = indexOf;
                necVar.length = 2;
                necVar.document_id = 5386654653003864312L;
                thcVar4.entities.add(necVar);
            }
            int i6 = currentTimeMillis - 3540;
            thcVar4.date = i6;
            thcVar4.dialog_id = 1L;
            thcVar4.flags = ws7.h4;
            wnc wncVar5 = new wnc();
            thcVar4.from_id = wncVar5;
            wncVar5.user_id = zhf.h(zhf.w0).e();
            thcVar4.id = 1;
            thcVar4.media = new vfc();
            thcVar4.out = true;
            wnc wncVar6 = new wnc();
            thcVar4.peer_id = wncVar6;
            wncVar6.user_id = 0L;
            z77 z77Var4 = new z77(zhf.w0, thcVar4, true, false);
            thc thcVar5 = new thc();
            if (i4 == 0) {
                sb = rf6.M0(2131750525, null);
                thcVar5.message = sb;
            } else {
                String M02 = rf6.M0(2131747857, null);
                StringBuilder sb2 = new StringBuilder(M02);
                int indexOf2 = M02.indexOf(42);
                int lastIndexOf = M02.lastIndexOf(42);
                if (indexOf2 != -1 && lastIndexOf != -1) {
                    sb2.replace(lastIndexOf, lastIndexOf + 1, "");
                    sb2.replace(indexOf2, indexOf2 + 1, "");
                    bfc bfcVar = new bfc();
                    bfcVar.offset = indexOf2;
                    bfcVar.length = (lastIndexOf - indexOf2) - 1;
                    bfcVar.url = "https://telegram.org";
                    thcVar5.entities.add(bfcVar);
                }
                sb = sb2.toString();
                thcVar5.message = sb;
            }
            int indexOf3 = sb.indexOf("😎");
            if (indexOf3 >= 0) {
                nec necVar2 = new nec();
                necVar2.offset = indexOf3;
                necVar2.length = 2;
                necVar2.document_id = 5373141891321699086L;
                thcVar5.entities.add(necVar2);
            }
            thcVar5.date = currentTimeMillis - 2640;
            thcVar5.dialog_id = 1L;
            thcVar5.flags = ws7.h4;
            wnc wncVar7 = new wnc();
            thcVar5.from_id = wncVar7;
            wncVar7.user_id = zhf.h(zhf.w0).e();
            thcVar5.id = 1;
            thcVar5.media = new vfc();
            thcVar5.out = true;
            wnc wncVar8 = new wnc();
            thcVar5.peer_id = wncVar8;
            wncVar8.user_id = 0L;
            z77 z77Var5 = new z77(zhf.w0, thcVar5, true, false);
            z77Var5.S1 = false;
            z77Var5.e1 = 5;
            z77Var5.f1 = 0L;
            z77Var5.T = 1L;
            thc thcVar6 = new thc();
            if (i4 == 0) {
                thcVar6.message = rf6.M0(2131750526, null);
            } else {
                thcVar6.message = rf6.M0(2131747858, null);
            }
            thcVar6.date = i6;
            thcVar6.dialog_id = 1L;
            thcVar6.flags = ws7.n4;
            thcVar6.from_id = new wnc();
            thcVar6.id = 1;
            jhc jhcVar2 = new jhc();
            thcVar6.reply_to = jhcVar2;
            jhcVar2.flags |= 16;
            jhcVar2.reply_to_msg_id = 5;
            thcVar6.media = new vfc();
            thcVar6.out = false;
            wnc wncVar9 = new wnc();
            thcVar6.peer_id = wncVar9;
            wncVar9.user_id = zhf.h(zhf.w0).e();
            z77 z77Var6 = new z77(zhf.w0, thcVar6, true, false);
            if (i4 == 0) {
                str = null;
            } else {
                str = null;
                z77Var6.D0 = rf6.M0(2131747856, null);
            }
            z77Var6.T = 1L;
            z77Var6.S1 = false;
            z77Var6.C = z77Var4;
            if (i4 == 0) {
                z77Var6.G = rf6.M0(2131752133, str);
                z77Var6.n2 = context2.getDrawable(R.drawable.widget_avatar_8);
            }
            if (i4 == 4) {
                ead eadVar = new ead();
                String M03 = rf6.M0(2131749037, str);
                eadVar.first_name = M03;
                z77Var6.G = M03;
                i2 = 0;
                z77Var6.n2 = new nd0(0, eadVar);
            } else {
                i2 = 0;
            }
            z77Var = z77Var6;
            z77Var2 = z77Var5;
            i3 = i2;
            while (true) {
                hc2VarArr = this.r;
                if (i3 < hc2VarArr.length) {
                    return;
                }
                int i7 = i4;
                hc2VarArr[i3] = new mxe(this, context2, i5, wueVar2, context, i7);
                this.r[i3].setDelegate(new ina((Object) this, (byte) 7));
                hc2 hc2Var = this.r[i3];
                hc2Var.l6 = (i7 == 2 || i7 == 4) ? 1 : i2;
                hc2Var.setFullyDraw(true);
                if (i7 == 0) {
                    this.r[i3].Q6 = new gc2();
                }
                z77 z77Var7 = i3 == 0 ? z77Var : z77Var2;
                if (z77Var7 != null) {
                    this.r[i3].O3(z77Var7, null, false, false, false);
                    addView(this.r[i3], g2i.o(-1, -2));
                }
                i3++;
                context2 = context;
                wueVar2 = wueVar;
                i4 = i7;
            }
        }
        z77Var = null;
        i2 = 0;
        i3 = i2;
        while (true) {
            hc2VarArr = this.r;
            if (i3 < hc2VarArr.length) {
            }
            i3++;
            context2 = context;
            wueVar2 = wueVar;
            i4 = i7;
        }
    }

    private Drawable getCompactBackground() {
        int v0 = ave.v0(null, ave.oa, false);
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
        if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof vk7)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            if (drawable instanceof qf0) {
                this.a = ((qf0) drawable).b(canvas, this);
                return;
            } else {
                drawable.draw(canvas);
                return;
            }
        }
        if (!(drawable instanceof BitmapDrawable)) {
            bbb.j(canvas, drawable, getWidth(), getHeight());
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
        oxe oxeVar;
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
        oxe oxeVar2;
        RectF rectF4;
        RectF[] rectFArr2;
        char c2;
        int i3;
        nxe nxeVar;
        oxe oxeVar3;
        float f7;
        nxe nxeVar2;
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
        oxe oxeVar4 = this.J;
        RectF rectF6 = oxeVar4.i;
        RectF rectF7 = oxeVar4.h;
        RectF rectF8 = oxeVar4.g;
        RectF rectF9 = oxeVar4.f;
        float f12 = oxeVar4.b;
        boolean z = false;
        int i4 = 0;
        while (true) {
            hc2[] hc2VarArr = oxeVar4.q.r;
            if (i4 >= hc2VarArr.length) {
                invalidate();
                return;
            }
            hc2 hc2Var = hc2VarArr[i4];
            nxe nxeVar3 = oxeVar4.d[i4];
            nxe nxeVar4 = oxeVar4.e[i4];
            if (hc2Var != null && nxeVar3 != null) {
                RectF[] rectFArr3 = nxeVar3.b;
                if (hc2Var.getMessageObject() != null && hc2Var.U1(z) != null) {
                    nc2 transitionParams = hc2Var.getTransitionParams();
                    i = z;
                    if (transitionParams.L0 || transitionParams.H0 || transitionParams.N1 != 1.0f) {
                        transitionParams.e();
                    }
                    nxeVar4.a(hc2Var);
                    RectF[] rectFArr4 = nxeVar4.b;
                    float f13 = (nxeVar4.h + nxeVar4.j) - (nxeVar3.h + nxeVar3.j);
                    float f14 = (nxeVar4.i + nxeVar4.k) - (nxeVar3.i + nxeVar3.k);
                    rectF9.set(rectFArr3[i]);
                    rectF9.offset(nxeVar3.h, nxeVar3.i);
                    rectF8.set(rectFArr4[i]);
                    rectF8.offset(nxeVar4.h, nxeVar4.i);
                    i2 = i4;
                    if (nxeVar3.l) {
                        f2 = 0.06f;
                    } else {
                        rectF9.set(rectF8);
                        f2 = 0.06f;
                        rectF9.offset(-f13, -f14);
                        rectF9.inset(rectF9.width() * 0.06f, 0.0f);
                    }
                    if (!nxeVar4.l) {
                        rectF8.set(rectF9);
                        rectF8.offset(f13, f14);
                        rectF8.inset(rectF8.width() * f2, 0.0f);
                    }
                    oxe.j(f12, rectF7, rectF9, rectF8);
                    rectF6.set(rectF7);
                    if (nxeVar3.l) {
                        f3 = f14;
                        oxeVar4.c(canvas2, nxeVar3.a[i], rectFArr3[i], nxeVar4.l ? 1.0f - oxe.l(f12, 0.4f, 0.8f) : 1.0f - f12);
                    } else {
                        f3 = f14;
                    }
                    if (nxeVar4.l) {
                        oxeVar4.c(canvas2, nxeVar4.a[i], rectFArr4[i], nxeVar3.l ? oxe.l(f12, 0.0f, 0.5f) : f12);
                    }
                    if (nxeVar3.l) {
                        c = 7;
                        oxeVar4.c(canvas2, nxeVar3.a[7], rectFArr3[i], 1.0f - oxe.l(f12, 0.0f, 0.35f));
                    } else {
                        c = 7;
                    }
                    if (nxeVar4.l) {
                        rectFArr = rectFArr4;
                        oxeVar4.c(canvas2, nxeVar4.a[c], rectFArr4[i], oxe.l(f12, 0.65f, 1.0f));
                    } else {
                        rectFArr = rectFArr4;
                    }
                    int i5 = (!nxeVar3.l || rectFArr3[1].isEmpty()) ? i : 1;
                    int i6 = (!nxeVar4.l || rectFArr[1].isEmpty()) ? i : 1;
                    if (i5 != 0) {
                        float l2 = oxe.l(f12, 0.0f, 0.6f);
                        rectF9.set(rectFArr3[1]);
                        rectF9.offset(nxeVar3.h, nxeVar3.i);
                        oxe.k(rectF8, nxeVar4, rectF9);
                        oxe.i(rectF8, nxeVar3);
                        oxe.j(l2, rectF7, rectF9, rectF8);
                        rectF7.left = pm.V1(rectF9.left, rectF8.left, f12);
                        f4 = 1.0f;
                        oxeVar4.c(canvas2, nxeVar3.a[1], rectFArr3[1], 1.0f - l2);
                    } else {
                        f4 = 1.0f;
                    }
                    if (i6 != 0) {
                        float l3 = oxe.l(f12, 0.25f, f4);
                        rectF8.set(rectFArr[1]);
                        rectF8.offset(nxeVar4.h, nxeVar4.i);
                        oxe.k(rectF9, nxeVar3, rectF8);
                        oxe.i(rectF9, nxeVar4);
                        oxe.j(l3, rectF7, rectF9, rectF8);
                        rectF7.left = pm.V1(rectF9.left, rectF8.left, f12);
                        oxeVar4.c(canvas2, nxeVar4.a[1], rectFArr[1], l3);
                    }
                    t43 t43Var = t43.j;
                    if (nxeVar4.l) {
                        f6 = 0.0f;
                        l = oxe.l(f12, 0.0f, 0.6f);
                        f5 = 1.0f;
                    } else {
                        f5 = 1.0f;
                        f6 = 0.0f;
                        l = oxe.l(f12, 0.4f, 1.0f);
                    }
                    float interpolation = t43Var.getInterpolation(l);
                    float interpolation2 = t43Var.getInterpolation(nxeVar4.l ? oxe.l(f12, 0.3f, f5) : oxe.l(f12, f6, 0.7f));
                    RectF rectF10 = rectFArr3[2];
                    RectF rectF11 = rectFArr[2];
                    if (rectF10.isEmpty() || rectF11.isEmpty()) {
                        oxeVar2 = oxeVar4;
                        rectF4 = rectF10;
                        rectFArr2 = rectFArr3;
                        c2 = 2;
                    } else {
                        c2 = 2;
                        Layout layout = nxeVar3.e;
                        if (layout == null || nxeVar4.e == null) {
                            oxeVar2 = oxeVar4;
                            rectF4 = rectF10;
                            rectFArr2 = rectFArr3;
                        } else {
                            CharSequence text = layout.getText();
                            CharSequence text2 = nxeVar4.e.getText();
                            oxeVar2 = oxeVar4;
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
                                nxeVar3.b(i3);
                                nxeVar4.b(i3);
                                float f15 = nxeVar3.g;
                                float f16 = nxeVar3.f;
                                if (f15 > f16) {
                                    float f17 = nxeVar4.g;
                                    float f18 = nxeVar4.f;
                                    if (f17 > f18) {
                                        float V1 = pm.V1(nxeVar3.h + f16, nxeVar4.h + f18, f12);
                                        float V12 = pm.V1(rectF4.centerY() + nxeVar3.i, rectF11.centerY() + nxeVar4.i, interpolation);
                                        float V13 = pm.V1(nxeVar3.g - nxeVar3.f, nxeVar4.g - nxeVar4.f, f12);
                                        rectF = rectF7;
                                        rectF2 = rectF8;
                                        f7 = interpolation;
                                        oxe oxeVar5 = oxeVar2;
                                        oxeVar5.d(canvas, nxeVar3, V1, V12, V13, 1.0f - oxe.l(f12, 0.45f, 0.8f), 1.0f - oxe.l(f12, 0.0f, 0.35f));
                                        nxeVar = nxeVar3;
                                        oxeVar5.d(canvas, nxeVar4, V1, V12, V13, oxe.l(f12, 0.2f, 0.55f), oxe.l(f12, 0.55f, 0.95f));
                                        oxeVar3 = oxeVar5;
                                        nxeVar2 = nxeVar4;
                                        rectF3 = rectF9;
                                        f8 = f13;
                                        oxe.a(canvas, nxeVar.a[4], nxeVar.h, nxeVar.i, 1.0f - oxe.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        if (!rectFArr[4].isEmpty()) {
                                            float l4 = oxe.l(f12, 0.4f, 1.0f);
                                            oxe.a(canvas, nxeVar2.a[4], nxeVar2.h, nxeVar2.i, l4, pm.V1(0.5f, 1.0f, l4), rectFArr[4].centerX(), rectFArr[4].centerY());
                                        }
                                        rectF5 = rectFArr2[3];
                                        RectF rectF12 = rectFArr[3];
                                        if (!rectF5.isEmpty() || rectF12.isEmpty()) {
                                            oxe.a(canvas, nxeVar.a[3], nxeVar.h, nxeVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                                            float f19 = f12;
                                            oxe.a(canvas, nxeVar2.a[3], nxeVar2.h, nxeVar2.i, f19, 1.0f, 0.0f, 0.0f);
                                            f9 = f19;
                                        } else {
                                            float V14 = pm.V1(nxeVar.h + rectF5.left, nxeVar2.h + rectF12.left, interpolation2);
                                            float V15 = pm.V1(rectF5.centerY() + nxeVar.i, rectF12.centerY() + nxeVar2.i, f7);
                                            float V16 = pm.V1(rectF5.width(), rectF12.width(), interpolation2);
                                            oxe.f(canvas, nxeVar.a[3], V14, V15, rectF5.left, rectF5.centerY(), V16 / rectF5.width(), 1.0f - oxe.l(f12, 0.44f, 0.58f));
                                            oxe.f(canvas, nxeVar2.a[3], V14, V15, rectF12.left, rectF12.centerY(), V16 / rectF12.width(), oxe.l(f12, 0.36f, 0.5f));
                                            f9 = f12;
                                        }
                                        float f20 = f3;
                                        float f21 = f8;
                                        oxe.h(canvas, nxeVar, 8, f21, f20, f9);
                                        oxe.g(canvas, nxeVar2, 8, f21, f20, f9);
                                        float f22 = f9;
                                        float f23 = f8 * f22;
                                        float f24 = f3 * f22;
                                        oxe oxeVar6 = oxeVar3;
                                        oxeVar6.b(canvas, nxeVar, nxeVar.h + f23, nxeVar.i + f24, 1.0f - oxe.l(f22, 0.0f, 0.35f));
                                        float f25 = 1.0f - f22;
                                        float f26 = f8 * f25;
                                        float f27 = f3 * f25;
                                        oxeVar6.b(canvas, nxeVar2, nxeVar2.h - f26, nxeVar2.i - f27, oxe.l(f22, 0.65f, 1.0f));
                                        oxeVar = oxeVar6;
                                        oxe.a(canvas, nxeVar.a[5], nxeVar.h + f23, nxeVar.i + f24, 1.0f - oxe.l(f22, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                                        oxe.a(canvas, nxeVar2.a[5], nxeVar2.h - f26, nxeVar2.i - f27, oxe.l(f22, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                                        RectF rectF13 = rectFArr2[6];
                                        RectF rectF14 = rectFArr[6];
                                        if (nxeVar.l || !nxeVar2.l || rectF13.isEmpty() || rectF14.isEmpty()) {
                                            if (nxeVar.l) {
                                                oxe.a(canvas, nxeVar.a[6], nxeVar.h, nxeVar.i, 1.0f - oxe.l(f22, 0.0f, 0.25f), 1.0f, 0.0f, 0.0f);
                                                f10 = f3;
                                                f11 = f8;
                                            } else {
                                                f10 = f3;
                                                f11 = f8;
                                                oxe.h(canvas, nxeVar, 6, f11, f10, f22);
                                            }
                                            if (nxeVar2.l) {
                                                oxe.a(canvas, nxeVar2.a[6], nxeVar2.h, nxeVar2.i, oxe.l(f22, 0.75f, 1.0f), 1.0f, 0.0f, 0.0f);
                                                f = f22;
                                            } else {
                                                f = f22;
                                                oxe.g(canvas, nxeVar2, 6, f11, f10, f);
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
                                            oxe.a(canvas, nxeVar.a[6], V17 - rectF13.right, V18 - rectF13.bottom, f25, 1.0f, 0.0f, 0.0f);
                                            oxe.a(canvas, nxeVar2.a[6], V17 - rectF14.right, V18 - rectF14.bottom, f22, 1.0f, 0.0f, 0.0f);
                                            f = f22;
                                        }
                                        i4 = i2 + 1;
                                        canvas2 = canvas;
                                        f12 = f;
                                        z = i;
                                        rectF9 = rectF3;
                                        rectF7 = rectF;
                                        rectF8 = rectF2;
                                        oxeVar4 = oxeVar;
                                    }
                                }
                            }
                            nxeVar = nxeVar3;
                            rectF = rectF7;
                            rectF2 = rectF8;
                            oxeVar3 = oxeVar2;
                            f7 = interpolation;
                            rectF3 = rectF9;
                            nxeVar2 = nxeVar4;
                            f8 = f13;
                            oxe.a(canvas, nxeVar.a[c2], nxeVar.h, nxeVar.i, 1.0f - oxe.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                            oxe.a(canvas, nxeVar2.a[c2], nxeVar2.h, nxeVar2.i, oxe.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                            oxe.a(canvas, nxeVar.a[4], nxeVar.h, nxeVar.i, 1.0f - oxe.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                            if (!rectFArr[4].isEmpty()) {
                            }
                            rectF5 = rectFArr2[3];
                            RectF rectF122 = rectFArr[3];
                            if (rectF5.isEmpty()) {
                            }
                            oxe.a(canvas, nxeVar.a[3], nxeVar.h, nxeVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                            float f192 = f12;
                            oxe.a(canvas, nxeVar2.a[3], nxeVar2.h, nxeVar2.i, f192, 1.0f, 0.0f, 0.0f);
                            f9 = f192;
                            float f202 = f3;
                            float f212 = f8;
                            oxe.h(canvas, nxeVar, 8, f212, f202, f9);
                            oxe.g(canvas, nxeVar2, 8, f212, f202, f9);
                            float f222 = f9;
                            float f232 = f8 * f222;
                            float f242 = f3 * f222;
                            oxe oxeVar62 = oxeVar3;
                            oxeVar62.b(canvas, nxeVar, nxeVar.h + f232, nxeVar.i + f242, 1.0f - oxe.l(f222, 0.0f, 0.35f));
                            float f252 = 1.0f - f222;
                            float f262 = f8 * f252;
                            float f272 = f3 * f252;
                            oxeVar62.b(canvas, nxeVar2, nxeVar2.h - f262, nxeVar2.i - f272, oxe.l(f222, 0.65f, 1.0f));
                            oxeVar = oxeVar62;
                            oxe.a(canvas, nxeVar.a[5], nxeVar.h + f232, nxeVar.i + f242, 1.0f - oxe.l(f222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                            oxe.a(canvas, nxeVar2.a[5], nxeVar2.h - f262, nxeVar2.i - f272, oxe.l(f222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                            RectF rectF132 = rectFArr2[6];
                            RectF rectF142 = rectFArr[6];
                            if (nxeVar.l) {
                            }
                            if (nxeVar.l) {
                            }
                            if (nxeVar2.l) {
                            }
                            i4 = i2 + 1;
                            canvas2 = canvas;
                            f12 = f;
                            z = i;
                            rectF9 = rectF3;
                            rectF7 = rectF;
                            rectF8 = rectF2;
                            oxeVar4 = oxeVar;
                        }
                    }
                    i3 = i;
                    if (i3 > 0) {
                    }
                    nxeVar = nxeVar3;
                    rectF = rectF7;
                    rectF2 = rectF8;
                    oxeVar3 = oxeVar2;
                    f7 = interpolation;
                    rectF3 = rectF9;
                    nxeVar2 = nxeVar4;
                    f8 = f13;
                    oxe.a(canvas, nxeVar.a[c2], nxeVar.h, nxeVar.i, 1.0f - oxe.l(f12, 0.0f, 0.2f), 1.0f, 0.0f, 0.0f);
                    oxe.a(canvas, nxeVar2.a[c2], nxeVar2.h, nxeVar2.i, oxe.l(f12, 0.8f, 1.0f), 1.0f, 0.0f, 0.0f);
                    oxe.a(canvas, nxeVar.a[4], nxeVar.h, nxeVar.i, 1.0f - oxe.l(f12, 0.0f, 0.6f), 1.0f, 0.0f, 0.0f);
                    if (!rectFArr[4].isEmpty()) {
                    }
                    rectF5 = rectFArr2[3];
                    RectF rectF1222 = rectFArr[3];
                    if (rectF5.isEmpty()) {
                    }
                    oxe.a(canvas, nxeVar.a[3], nxeVar.h, nxeVar.i, 1.0f - f12, 1.0f, 0.0f, 0.0f);
                    float f1922 = f12;
                    oxe.a(canvas, nxeVar2.a[3], nxeVar2.h, nxeVar2.i, f1922, 1.0f, 0.0f, 0.0f);
                    f9 = f1922;
                    float f2022 = f3;
                    float f2122 = f8;
                    oxe.h(canvas, nxeVar, 8, f2122, f2022, f9);
                    oxe.g(canvas, nxeVar2, 8, f2122, f2022, f9);
                    float f2222 = f9;
                    float f2322 = f8 * f2222;
                    float f2422 = f3 * f2222;
                    oxe oxeVar622 = oxeVar3;
                    oxeVar622.b(canvas, nxeVar, nxeVar.h + f2322, nxeVar.i + f2422, 1.0f - oxe.l(f2222, 0.0f, 0.35f));
                    float f2522 = 1.0f - f2222;
                    float f2622 = f8 * f2522;
                    float f2722 = f3 * f2522;
                    oxeVar622.b(canvas, nxeVar2, nxeVar2.h - f2622, nxeVar2.i - f2722, oxe.l(f2222, 0.65f, 1.0f));
                    oxeVar = oxeVar622;
                    oxe.a(canvas, nxeVar.a[5], nxeVar.h + f2322, nxeVar.i + f2422, 1.0f - oxe.l(f2222, 0.5f, 0.9f), 1.0f, 0.0f, 0.0f);
                    oxe.a(canvas, nxeVar2.a[5], nxeVar2.h - f2622, nxeVar2.i - f2722, oxe.l(f2222, 0.1f, 0.6f), 1.0f, 0.0f, 0.0f);
                    RectF rectF1322 = rectFArr2[6];
                    RectF rectF1422 = rectFArr[6];
                    if (nxeVar.l) {
                    }
                    if (nxeVar.l) {
                    }
                    if (nxeVar2.l) {
                    }
                    i4 = i2 + 1;
                    canvas2 = canvas;
                    f12 = f;
                    z = i;
                    rectF9 = rectF3;
                    rectF7 = rectF;
                    rectF8 = rectF2;
                    oxeVar4 = oxeVar;
                }
            }
            oxeVar = oxeVar4;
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
            oxeVar4 = oxeVar;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x == 2 || a()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public hc2[] getCells() {
        return this.r;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            hc2[] hc2VarArr = this.r;
            if (i >= hc2VarArr.length) {
                return;
            }
            hc2VarArr[i].invalidate();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof p82) {
            ((p82) drawable).f(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pf0 pf0Var = this.a;
        if (pf0Var != null) {
            pf0Var.dispose();
            this.a = null;
        }
        pf0 pf0Var2 = this.b;
        if (pf0Var2 != null) {
            pf0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof p82) {
            ((p82) drawable).g(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.K;
        if (drawable == null) {
            drawable = ave.r0();
        }
        if (ave.d != null) {
            invalidate();
        }
        boolean z = this.K == null && oia.B0;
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
            if (ave.g1() || this.L || this.h) {
                this.d = this.c;
                this.b = this.a;
            } else {
                pf0 pf0Var = this.a;
                if (pf0Var != null) {
                    pf0Var.dispose();
                    this.a = null;
                }
            }
            this.c = drawable;
            unVar.f(true, 0.0f);
        }
        boolean z2 = (this.J == null || this.c == null) ? false : true;
        if (z2) {
            b(canvas, this.c, ws7.d4);
            Drawable drawable3 = this.d;
            if (drawable3 != null) {
                this.J.e(canvas, drawable3);
            }
        }
        boolean z3 = this.L;
        fo5 fo5Var = this.w;
        float f = (z3 || this.h) ? unVar.f(false, 1.0f) : fo5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2 && !z2) {
            Drawable drawable4 = i == 0 ? this.d : this.c;
            if (drawable4 != null) {
                int i2 = (i != 1 || this.d == null || (fo5Var == null && !this.L)) ? 255 : (int) (255.0f * f);
                if (i2 > 0) {
                    b(canvas, drawable4, i2);
                    if (i == 0 && this.d != null && f >= 1.0f) {
                        pf0 pf0Var2 = this.b;
                        if (pf0Var2 != null) {
                            pf0Var2.dispose();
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
        if ((getParent() instanceof rb9) && ((rb9) getParent()).h1()) {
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
        if ((this.K instanceof p82) && isAttachedToWindow()) {
            ((p82) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        oxe oxeVar = this.J;
        if (oxeVar != null) {
            oxeVar.b = f;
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

    public pxe(Context context, fo5 fo5Var, int i) {
        this(context, fo5Var, i, 0L, null);
    }
}
