// default package

import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qi3 extends rg0 {
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public TLRPC.RecentMeUrl e;
    public ImageReceiver f;
    public ad0 h;
    public int n;
    public StaticLayout r;
    public int s;
    public int w;
    public int x;
    public StaticLayout y;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.G) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), eyb.r0);
        } else {
            canvas2 = canvas;
        }
        if (this.r != null) {
            canvas2.save();
            canvas2.translate(this.n, bm.M(13.0f));
            this.r.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            canvas2.save();
            canvas2.translate(this.x, this.w);
            try {
                this.y.draw(canvas2);
            } catch (Exception e) {
                cg4.g(e, true);
            }
            canvas2.restore();
        }
        if (this.E) {
            rg0.r(this.s, bm.M(16.5f), eyb.c1);
            rg0.r(this.s, bm.M(16.5f), eyb.g1);
            eyb.c1.draw(canvas2);
            eyb.g1.draw(canvas2);
        }
        this.f.h(canvas2, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:3|(3:5|(1:7)(1:119)|8)(2:120|(4:122|(1:124)(1:134)|(3:126|(2:128|(1:130)(1:131))|132)|133)(28:135|(3:137|(1:139)(1:141)|140)(2:142|(6:144|(1:146)(1:155)|147|(1:149)(1:154)|150|(1:152)(1:153))(2:156|(3:158|(1:160)(1:162)|161)(1:163)))|10|(1:12)|13|(1:15)(1:118)|16|17|(2:19|(1:21))|22|23|24|25|26|27|28|29|30|31|(3:33|(1:35)(1:103)|36)(3:104|(1:106)(1:108)|107)|37|38|39|40|41|42|43|(4:45|(4:49|(1:51)|52|(2:54|(1:56)))|57|(1:69)(2:63|(2:65|66)(1:68)))(3:(4:75|(2:77|(1:79))|80|(1:82))|83|(1:94)(2:89|(2:91|92)(1:93)))))|9|10|(0)|13|(0)(0)|16|17|(0)|22|23|24|25|26|27|28|29|30|31|(0)(0)|37|38|39|40|41|42|43|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02da, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02db, code lost:
    
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x024d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0255, code lost:
    
        cg4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x024f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0250, code lost:
    
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0252, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0253, code lost:
    
        r7 = r13;
        r6 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02d8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02dd, code lost:
    
        cg4.g(r0, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0359  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        String str;
        String str2;
        int measuredWidth;
        int M;
        int measuredWidth2;
        boolean z2;
        if (!z) {
            return;
        }
        int i5 = this.H;
        ImageReceiver imageReceiver = this.f;
        ad0 ad0Var = this.h;
        TextPaint textPaint = eyb.y0[0];
        TextPaint textPaint2 = eyb.C0[0];
        this.E = false;
        TLRPC.RecentMeUrl recentMeUrl = this.e;
        if (recentMeUrl instanceof TLRPC.TL_recentMeUrlChat) {
            TLRPC.Chat M0 = mj7.s1(i5).M0(Long.valueOf(this.e.chat_id));
            this.E = M0.verified;
            if (ii6.a0) {
                getMeasuredWidth();
                bm.M(bm.C);
                this.n = bm.M(14.0f);
            } else {
                this.n = bm.M(bm.C + 4);
            }
            str2 = M0.title;
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, this.e);
        } else {
            if (!(recentMeUrl instanceof TLRPC.TL_recentMeUrlUser)) {
                if (recentMeUrl instanceof TLRPC.TL_recentMeUrlStickerSet) {
                    if (ii6.a0) {
                        this.n = bm.M(14.0f);
                    } else {
                        this.n = bm.M(bm.C);
                    }
                    String str3 = this.e.set.set.title;
                    ad0Var.j(5L, str3, null, null);
                    str = null;
                    imageReceiver.d0(tt5.b(this.e.set.cover), null, ad0Var, null, this.e, 0);
                    str2 = str3;
                } else {
                    str = null;
                    if (recentMeUrl instanceof TLRPC.TL_recentMeUrlChatInvite) {
                        if (ii6.a0) {
                            this.n = bm.M(14.0f);
                        } else {
                            this.n = bm.M(bm.C);
                        }
                        TLRPC.ChatInvite chatInvite = this.e.chat_invite;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            ad0Var.p(chat);
                            TLRPC.RecentMeUrl recentMeUrl2 = this.e;
                            TLRPC.Chat chat2 = recentMeUrl2.chat_invite.chat;
                            str2 = chat2.title;
                            this.E = chat2.verified;
                            imageReceiver.U(chat2, ad0Var, recentMeUrl2);
                        } else {
                            String str4 = chatInvite.title;
                            ad0Var.j(5L, str4, null, null);
                            imageReceiver.d0(tt5.i(xf4.x(this.e.chat_invite.photo.sizes, 50, false, null, false), this.e.chat_invite.photo), "50_50", ad0Var, null, this.e, 0);
                            str2 = str4;
                        }
                        if (ii6.a0) {
                            getMeasuredWidth();
                            bm.M(bm.C);
                            this.n = bm.M(14.0f);
                        } else {
                            this.n = bm.M(bm.C + 4);
                        }
                    } else if (recentMeUrl instanceof TLRPC.TL_recentMeUrlUnknown) {
                        if (ii6.a0) {
                            this.n = bm.M(14.0f);
                        } else {
                            this.n = bm.M(bm.C);
                        }
                        imageReceiver.d0(null, null, ad0Var, null, this.e, 0);
                        str2 = "Url";
                    } else {
                        imageReceiver.d0(null, null, ad0Var, null, recentMeUrl, 0);
                        str2 = "";
                    }
                }
                String str5 = mj7.s1(i5).P2 + "/" + this.e.url;
                if (TextUtils.isEmpty(str2)) {
                    str2 = ii6.M0(2131749049, str);
                }
                if (ii6.a0) {
                    measuredWidth = getMeasuredWidth() - this.n;
                    M = bm.M(14.0f);
                } else {
                    measuredWidth = getMeasuredWidth() - this.n;
                    M = bm.M(bm.C);
                }
                int i6 = measuredWidth - M;
                if (this.E) {
                    int intrinsicWidth = eyb.c1.getIntrinsicWidth() + bm.M(6.0f);
                    i6 -= intrinsicWidth;
                    if (ii6.a0) {
                        this.n += intrinsicWidth;
                    }
                }
                int max = Math.max(bm.M(12.0f), i6);
                CharSequence ellipsize = TextUtils.ellipsize(str2.replace('\n', ' '), textPaint, max - bm.M(12.0f), TextUtils.TruncateAt.END);
                TextPaint textPaint3 = textPaint2;
                int i7 = max;
                this.r = new StaticLayout(ellipsize, textPaint, max, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                int measuredWidth3 = getMeasuredWidth();
                byte b = bm.C;
                int M2 = measuredWidth3 - bm.M(b + 16);
                if (ii6.a0) {
                    this.x = bm.M(16.0f);
                    measuredWidth2 = getMeasuredWidth() - bm.M(bm.R1() ? 65.0f : 61.0f);
                } else {
                    this.x = bm.M(b);
                    measuredWidth2 = bm.M(bm.R1() ? 13.0f : 9.0f);
                }
                imageReceiver.i0(measuredWidth2, this.F, bm.M(52.0f), bm.M(52.0f));
                int max2 = Math.max(bm.M(12.0f), M2);
                int i8 = max2;
                this.y = new StaticLayout(TextUtils.ellipsize(str5, textPaint3, max2 - bm.M(12.0f), TextUtils.TruncateAt.END), textPaint3, max2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                z2 = ii6.a0;
                StaticLayout staticLayout = this.r;
                if (z2) {
                    if (staticLayout != null && staticLayout.getLineCount() > 0) {
                        float lineRight = this.r.getLineRight(0);
                        if (lineRight == i7) {
                            double ceil = Math.ceil(this.r.getLineWidth(0));
                            double d = i7;
                            if (ceil < d) {
                                this.n = (int) (this.n - (d - ceil));
                            }
                        }
                        if (this.E) {
                            this.s = (int) (this.n + lineRight + bm.M(6.0f));
                        }
                    }
                    StaticLayout staticLayout2 = this.y;
                    if (staticLayout2 == null || staticLayout2.getLineCount() <= 0 || this.y.getLineRight(0) != i8) {
                        return;
                    }
                    double ceil2 = Math.ceil(this.y.getLineWidth(0));
                    double d2 = i8;
                    if (ceil2 < d2) {
                        this.x = (int) (this.x - (d2 - ceil2));
                        return;
                    }
                    return;
                }
                if (staticLayout != null && staticLayout.getLineCount() > 0) {
                    float lineLeft = this.r.getLineLeft(0);
                    double ceil3 = Math.ceil(this.r.getLineWidth(0));
                    if (this.E) {
                        this.s = (int) ((((i7 - ceil3) + this.n) - bm.M(6.0f)) - eyb.c1.getIntrinsicWidth());
                    }
                    if (lineLeft == 0.0f) {
                        double d3 = i7;
                        if (ceil3 < d3) {
                            this.n = (int) ((d3 - ceil3) + this.n);
                        }
                    }
                }
                StaticLayout staticLayout3 = this.y;
                if (staticLayout3 == null || staticLayout3.getLineCount() <= 0 || this.y.getLineLeft(0) != 0.0f) {
                    return;
                }
                double ceil4 = Math.ceil(this.y.getLineWidth(0));
                double d4 = i8;
                if (ceil4 < d4) {
                    this.x = (int) ((d4 - ceil4) + this.x);
                    return;
                }
                return;
            }
            TLRPC.User X1 = mj7.s1(i5).X1(Long.valueOf(this.e.user_id));
            if (ii6.a0) {
                this.n = bm.M(14.0f);
            } else {
                this.n = bm.M(bm.C);
            }
            if (X1 != null) {
                if (X1.bot) {
                    if (ii6.a0) {
                        getMeasuredWidth();
                        bm.M(bm.C);
                        this.n = bm.M(14.0f);
                    } else {
                        this.n = bm.M(bm.C + 4);
                    }
                }
                this.E = X1.verified;
            }
            str2 = tlc.r(X1);
            ad0Var.q(X1);
            imageReceiver.U(X1, ad0Var, this.e);
        }
        str = null;
        String str52 = mj7.s1(i5).P2 + "/" + this.e.url;
        if (TextUtils.isEmpty(str2)) {
        }
        if (ii6.a0) {
        }
        int i62 = measuredWidth - M;
        if (this.E) {
        }
        int max3 = Math.max(bm.M(12.0f), i62);
        CharSequence ellipsize2 = TextUtils.ellipsize(str2.replace('\n', ' '), textPaint, max3 - bm.M(12.0f), TextUtils.TruncateAt.END);
        TextPaint textPaint32 = textPaint2;
        int i72 = max3;
        this.r = new StaticLayout(ellipsize2, textPaint, max3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int measuredWidth32 = getMeasuredWidth();
        byte b2 = bm.C;
        int M22 = measuredWidth32 - bm.M(b2 + 16);
        if (ii6.a0) {
        }
        imageReceiver.i0(measuredWidth2, this.F, bm.M(52.0f), bm.M(52.0f));
        int max22 = Math.max(bm.M(12.0f), M22);
        int i82 = max22;
        this.y = new StaticLayout(TextUtils.ellipsize(str52, textPaint32, max22 - bm.M(12.0f), TextUtils.TruncateAt.END), textPaint32, max22, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        z2 = ii6.a0;
        StaticLayout staticLayout4 = this.r;
        if (z2) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(72.0f));
    }

    public void setDialogSelected(boolean z) {
        if (this.G != z) {
            invalidate();
        }
        this.G = z;
    }

    public void setRecentMeUrl(TLRPC.RecentMeUrl recentMeUrl) {
        this.e = recentMeUrl;
        requestLayout();
    }
}
