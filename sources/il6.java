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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class il6 extends FrameLayout implements xue {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public hl6 P;
    public final int Q;
    public final a4b R;
    public boolean S;
    public final ls5 a;
    public final nka b;
    public final nka c;
    public final ave d;
    public final md0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public i0d r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public il6(int i, int i2, ave aveVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = yhf.w0;
        byte b = 0;
        this.R = new a4b(null, false);
        this.d = aveVar;
        this.L = eve.u0(eve.s6, aveVar);
        this.M = eve.u0(eve.h6, aveVar);
        this.N = i2;
        this.e = new md0((ave) null);
        ls5 ls5Var = new ls5(this, context, aveVar, (byte) 1);
        this.a = ls5Var;
        ls5Var.setRoundRadius(pm.M(23.0f));
        boolean z2 = md6.a0;
        addView(ls5Var, f2i.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        fwe.W(nkaVar, eve.A6, aveVar);
        nkaVar.setTextSize(17);
        nkaVar.setTypeface(pm.o());
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z3 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        jq7.i(nkaVar);
        nka nkaVar2 = new nka(context);
        this.c = nkaVar2;
        nkaVar2.setTextSize(14);
        nkaVar2.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z4 = md6.a0;
        addView(nkaVar2, f2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = eve.Ei;
            km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, -1);
            bwe M = fwe.M(i3);
            imageView.setBackground(d0);
            fwe.j(imageView, d0, null, M, aveVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            fwe.s(imageView, eve.Di, aveVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, f2i.e(60, 64, (md6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new gl6(this, b));
            imageView.setContentDescription(md6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = eve.s6;
        ave aveVar = this.d;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.h6, aveVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        nka nkaVar = this.c;
        if (nkaVar != null) {
            int textColor = nkaVar.getTextColor();
            if (textColor == this.L) {
                nkaVar.setTextColor(u0);
            } else if (textColor == this.M) {
                nkaVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        nka nkaVar = this.c;
        nka nkaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            nkaVar2.l("", false);
            nkaVar.l("", false);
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
            boolean z2 = md6.a0;
            nkaVar2.setLayoutParams(f2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? b2 ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, md6.a0 ? b + 68 : b2 ? 46 : 28, 0.0f));
            boolean z3 = md6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? b2 ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = b2 ? 46 : 28;
            }
            nkaVar.setLayoutParams(f2i.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = md6.a0;
                nkaVar2.setLayoutParams(f2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, md6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = md6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                nkaVar.setLayoutParams(f2i.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
        x9d x9dVar;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof w8d;
            ls5 ls5Var = this.a;
            nka nkaVar = this.b;
            md0 md0Var = this.e;
            boolean z2 = true;
            nka nkaVar2 = this.c;
            if (!z) {
                if (tLObject instanceof jlb) {
                    jlb jlbVar = (jlb) tLObject;
                    cob cobVar = jlbVar.photo;
                    TLRPC.FileLocation fileLocation3 = cobVar != null ? cobVar.photo_small : null;
                    if (i != 0) {
                        int i2 = rd7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = jlbVar.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    md0Var.o(jlbVar);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        nkaVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = jlbVar.title;
                        }
                        this.x = str;
                        nkaVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        nkaVar2.setTextColor(i3);
                        nkaVar2.l(this.w, false);
                    } else {
                        nkaVar2.setTextColor(i3);
                        if (jlbVar.participants_count != 0) {
                            if (!lc2.T(jlbVar) || jlbVar.megagroup) {
                                nkaVar2.l(md6.G(jlbVar.participants_count, "Members", new Object[0]), false);
                            } else {
                                nkaVar2.l(md6.G(jlbVar.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (jlbVar.has_geo) {
                            nkaVar2.l(md6.M0(2131748248, null), false);
                        } else if (lc2.t0(jlbVar)) {
                            nkaVar2.l(md6.M0(2131748244, null), false);
                        } else {
                            nkaVar2.l(md6.M0(2131748247, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    ls5Var.h(jlbVar, md0Var);
                    return;
                }
                return;
            }
            w8d w8dVar = (w8d) tLObject;
            u9d u9dVar = w8dVar.photo;
            TLRPC.FileLocation fileLocation4 = u9dVar != null ? u9dVar.photo_small : null;
            if (i != 0) {
                int i4 = rd7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    x9d x9dVar2 = w8dVar.status;
                    if ((x9dVar2 != null ? x9dVar2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = hif.r(w8dVar);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            md0Var.p(w8dVar);
            x9d x9dVar3 = w8dVar.status;
            if (x9dVar3 != null) {
                this.y = x9dVar3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                nkaVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = hif.r(w8dVar);
                }
                this.x = str2;
                nkaVar.l(b50.f(nkaVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                nkaVar2.setTextColor(this.L);
                nkaVar2.l(this.w, false);
            } else {
                String q = pth.q(w8dVar);
                if (w8dVar.bot) {
                    nkaVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        nkaVar2.l(q, false);
                    } else if (w8dVar.bot_chat_history || this.I) {
                        nkaVar2.l(md6.M0(2131752889, null), false);
                    } else {
                        nkaVar2.l(md6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = w8dVar.id;
                    int i5 = this.Q;
                    if (j == yhf.h(i5).e() || (((x9dVar = w8dVar.status) != null && x9dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || rd7.w1(i5).f0.containsKey(Long.valueOf(w8dVar.id)))) {
                        nkaVar2.setTextColor(this.M);
                        nkaVar2.l(md6.M0(2131747358, null), false);
                    } else {
                        nkaVar2.setTextColor(this.L);
                        nkaVar2.l(md6.d0(i5, w8dVar, null, null), false);
                    }
                } else {
                    nkaVar2.l(q, false);
                    nkaVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            ls5Var.h(w8dVar, md0Var);
        }
    }

    public vf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public a4b getStoryAvatarParams() {
        return this.R;
    }

    public i0d getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof w8d) {
            return ((w8d) tLObject).id;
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
                eve.i0.setColor(eve.u0(i, this.d));
            }
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? eve.i0 : eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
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
        fwe.s(this.h, eve.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, f2i.e(52, 64, (md6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(hl6 hl6Var) {
        this.P = hl6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        nka nkaVar = this.b;
        fwe.q(nkaVar);
        nkaVar.setTextColor(i);
    }

    @Override // xue
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
