// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kq6 extends FrameLayout implements tie {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public jq6 P;
    public final int Q;
    public final qeb R;
    public boolean S;
    public final iq6 a;
    public final hua b;
    public final hua c;
    public final wie d;
    public final sd0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public kq6(int i, int i2, wie wieVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = b6f.w0;
        byte b = 0;
        this.R = new qeb(null, false);
        this.d = wieVar;
        this.L = aje.u0(aje.s6, wieVar);
        this.M = aje.u0(aje.h6, wieVar);
        this.N = i2;
        this.e = new sd0((wie) null);
        iq6 iq6Var = new iq6(this, context, wieVar);
        this.a = iq6Var;
        iq6Var.setRoundRadius(nm.M(23.0f));
        boolean z2 = ki6.a0;
        addView(iq6Var, nqh.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTextSize(17);
        huaVar.setTypeface(nm.o());
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z3 = ki6.a0;
        addView(huaVar, nqh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        yv7.i(huaVar);
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(14);
        huaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z4 = ki6.a0;
        addView(huaVar2, nqh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = aje.Ei;
            wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, -1);
            yje M = cke.M(i3);
            imageView.setBackground(d0);
            cke.j(imageView, d0, null, M, wieVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            cke.s(imageView, aje.Di, wieVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, nqh.e(60, 64, (ki6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new hq6(this, b));
            imageView.setContentDescription(ki6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = aje.s6;
        wie wieVar = this.d;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.h6, wieVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        hua huaVar = this.c;
        if (huaVar != null) {
            int textColor = huaVar.getTextColor();
            if (textColor == this.L) {
                huaVar.setTextColor(u0);
            } else if (textColor == this.M) {
                huaVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        hua huaVar = this.c;
        hua huaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            huaVar2.l("", false);
            huaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.N;
        if (imageView != null) {
            boolean b2 = this.P.b(this, false);
            imageView.setVisibility(b2 ? 0 : 4);
            boolean z2 = ki6.a0;
            huaVar2.setLayoutParams(nqh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? b2 ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ki6.a0 ? b + 68 : b2 ? 46 : 28, 0.0f));
            boolean z3 = ki6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? b2 ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = b2 ? 46 : 28;
            }
            huaVar.setLayoutParams(nqh.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = ki6.a0;
                huaVar2.setLayoutParams(nqh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, ki6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = ki6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                huaVar.setLayoutParams(nqh.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
            }
        }
        this.J = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x018f, code lost:
    
        if (r15.equals(r10) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0069, code lost:
    
        if (r15.equals(r14.x) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i) {
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        n0d n0dVar;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof qzc;
            iq6 iq6Var = this.a;
            hua huaVar = this.b;
            sd0 sd0Var = this.e;
            boolean z2 = true;
            hua huaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof tub) {
                    tub tubVar = (tub) tLObject;
                    TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = gj7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = tubVar.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    sd0Var.o(tubVar);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        huaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = tubVar.title;
                        }
                        this.x = str;
                        huaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        huaVar2.setTextColor(i3);
                        huaVar2.l(this.w, false);
                    } else {
                        huaVar2.setTextColor(i3);
                        if (tubVar.participants_count != 0) {
                            if (!pe2.T(tubVar) || tubVar.megagroup) {
                                huaVar2.l(ki6.G(tubVar.participants_count, "Members", new Object[0]), false);
                            } else {
                                huaVar2.l(ki6.G(tubVar.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (tubVar.has_geo) {
                            huaVar2.l(ki6.M0(2131748281, null), false);
                        } else if (pe2.t0(tubVar)) {
                            huaVar2.l(ki6.M0(2131748277, null), false);
                        } else {
                            huaVar2.l(ki6.M0(2131748280, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    iq6Var.g(tubVar, sd0Var);
                    return;
                }
                return;
            }
            qzc qzcVar = (qzc) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = gj7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    n0d n0dVar2 = qzcVar.status;
                    if ((n0dVar2 != null ? n0dVar2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = n6f.r(qzcVar);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            sd0Var.p(qzcVar);
            n0d n0dVar3 = qzcVar.status;
            if (n0dVar3 != null) {
                this.y = n0dVar3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                huaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = n6f.r(qzcVar);
                }
                this.x = str2;
                huaVar.l(h50.f(huaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                huaVar2.setTextColor(this.L);
                huaVar2.l(this.w, false);
            } else {
                String q = fj3.q(qzcVar);
                if (qzcVar.bot) {
                    huaVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        huaVar2.l(q, false);
                    } else if (qzcVar.bot_chat_history || this.I) {
                        huaVar2.l(ki6.M0(2131752889, null), false);
                    } else {
                        huaVar2.l(ki6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = qzcVar.id;
                    int i5 = this.Q;
                    if (j == b6f.h(i5).e() || (((n0dVar = qzcVar.status) != null && n0dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || gj7.w1(i5).f0.containsKey(Long.valueOf(qzcVar.id)))) {
                        huaVar2.setTextColor(this.M);
                        huaVar2.l(ki6.M0(2131747391, null), false);
                    } else {
                        huaVar2.setTextColor(this.L);
                        huaVar2.l(ki6.d0(i5, qzcVar, null, null), false);
                    }
                } else {
                    huaVar2.l(q, false);
                    huaVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            iq6Var.g(qzcVar, sd0Var);
        }
    }

    public cg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public qeb getStoryAvatarParams() {
        return this.R;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof qzc) {
            return ((qzc) tLObject).id;
        }
        return 0L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J) {
            int i = this.O;
            if (i >= 0) {
                aje.i0.setColor(aje.u0(i, this.d));
            }
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? aje.i0 : aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCustomImageVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    public void setCustomRightImage(int i) {
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(this.h, aje.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, nqh.e(52, 64, (ki6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(jq6 jq6Var) {
        this.P = jq6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        hua huaVar = this.b;
        cke.q(huaVar);
        huaVar.setTextColor(i);
    }

    @Override // tie
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
